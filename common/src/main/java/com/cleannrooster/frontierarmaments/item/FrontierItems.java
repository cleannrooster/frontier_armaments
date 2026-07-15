package com.cleannrooster.frontierarmaments.item;

import com.cleannrooster.frontierarmaments.FrontierArmaments;
import com.cleannrooster.frontierarmaments.client.model.ForgemaceModel;
import com.cleannrooster.frontierarmaments.client.model.PistolModel;
import com.cleannrooster.frontierarmaments.client.model.RifleModel;
import dev.architectury.registry.CreativeTabRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tiers;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

/// Registration for all Frontier Armaments items, armor, and the creative tab.
///
/// In GeckoLib there is no separate renderer registration for `GeoItem`s — an item that implements
/// `GeoItem` advertises its renderer directly (see [FrontierGeoItem] / [FrontierGeoArmorItem]), so
/// registering the item here IS registering its renderer. Weapon items additionally need an
/// `assets/frontier_armaments/items/<id>.json` model referencing the GeckoLib special renderer.
///
/// 1.21.1: tools use vanilla [Tiers]; armor uses a placeholder base [ArmorMaterials] (its vanilla
/// texture layer is unused — GeckoLib renders the 3D model) with per-tier stats supplied via the
/// item's attribute component from [FrontierArmorTier].
public final class FrontierItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(FrontierArmaments.MOD_ID, Registries.ITEM);
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(FrontierArmaments.MOD_ID, Registries.CREATIVE_MODE_TAB);

    /// Everything registered, in order, for the creative tab.
    private static final List<RegistrySupplier<? extends Item>> TAB_ENTRIES = new ArrayList<>();

    // ---------------------------------------------------------------- Weapons / tools (GeoItem)
    // The model resolves the per-tier texture from the item's registry id, so the tier is encoded
    // in the id (e.g. "netherite_pistol" -> netherite texture).
    // Forge hammers: sword attack stats + pickaxe mining at the tier (see forgeHammer()).
    public static final RegistrySupplier<FrontierGeoItem> FORGEMACE = forgeHammer("forgemace", Tiers.GOLD, false);
    public static final RegistrySupplier<FrontierGeoItem> IRON_FORGEMACE = forgeHammer("iron_forgemace", Tiers.IRON, false);
    public static final RegistrySupplier<FrontierGeoItem> DIAMOND_FORGEMACE = forgeHammer("diamond_forgemace", Tiers.DIAMOND, false);
    public static final RegistrySupplier<FrontierGeoItem> NETHERITE_FORGEMACE = forgeHammer("netherite_forgemace", Tiers.NETHERITE, true);

    public static final RegistrySupplier<Pistol> PISTOL = itemPistol("pistol", 0);
    public static final RegistrySupplier<Pistol> DIAMOND_PISTOL = itemPistol("diamond_pistol", 1);
    public static final RegistrySupplier<Pistol> NETHERITE_PISTOL = itemPistol("netherite_pistol", 2);

    public static final RegistrySupplier<Firecannon> RIFLE = itemFirecannon("rifle", 0);
    public static final RegistrySupplier<Firecannon> NETHERITE_RIFLE = itemFirecannon("netherite_rifle", 1);

    // ---------------------------------------------------------------- Armor sets (GeoArmorItem)
    // All four pieces of a set share the same FrontierArmorSet; the renderer draws only the slot's
    // bones. Registered in a static block to keep this compact.
    static {
    armorSet("battlemage", FrontierArmorSet.BATTLEMAGE, FrontierArmorTier.BATTLEMAGE);
    armorSet("netherite_battlemage", FrontierArmorSet.BATTLEMAGE_NETHERITE, FrontierArmorTier.BATTLEMAGE_NETHERITE);

    armorSet("templar", FrontierArmorSet.TEMPLAR, FrontierArmorTier.TEMPLAR);
        armorSet("netherite_templar", FrontierArmorSet.TEMPLAR_NETHERITE, FrontierArmorTier.TEMPLAR_NETHERITE);
        armorSet("primalist", FrontierArmorSet.PRIMALIST, FrontierArmorTier.PRIMALIST);
        armorSet("netherite_primalist", FrontierArmorSet.PRIMALIST_NETHERITE, FrontierArmorTier.PRIMALIST_NETHERITE);
        armorSet("artillerist", FrontierArmorSet.ARTILLERIST, FrontierArmorTier.ARTILLERIST);
        armorSet("netherite_artillerist", FrontierArmorSet.ARTILLERIST_NETHERITE, FrontierArmorTier.ARTILLERIST_NETHERITE);
        armorSet("peasant", FrontierArmorSet.PEASANT, FrontierArmorTier.PEASANT);
        armorSet("juggernaut", FrontierArmorSet.JUGGERNAUT, FrontierArmorTier.JUGGERNAUT);
        armorSet("thief", FrontierArmorSet.THIEF, FrontierArmorTier.THIEF);
    armorSet("sanguine", FrontierArmorSet.SANGUINE, FrontierArmorTier.SANGUINE);
    armorSet("kintsugi", FrontierArmorSet.KINTSUGI, FrontierArmorTier.KINTSUGI);
    }

    // ---------------------------------------------------------------- Creative tab
    // Built with just title + icon; items are added via CreativeTabRegistry.appendStack in init().
    public static final RegistrySupplier<CreativeModeTab> TAB = TABS.register("frontier_armaments", () ->
            CreativeTabRegistry.create(
                    Component.translatable("itemGroup.frontier_armaments"),
                    () -> new ItemStack(FORGEMACE.get())));

    private FrontierItems() {
    }

    /// Called from the common initializer on both loaders.
    public static void init() {
        ITEMS.register();
        TABS.register();
        CreativeTabRegistry.appendStack(TAB,
                TAB_ENTRIES.stream().map(entry -> (Supplier<ItemStack>) () -> new ItemStack(entry.get())));
    }

    // ---------------------------------------------------------------- helpers
    /// Forge hammer: mines like a pickaxe of the given tier (via [PickaxeItem]) but hits with sword-parity
    /// attack stats (attack damage bonus +3.0, attack speed -2.4) supplied through the item's attribute
    /// component. Durability, enchantability and repair come from the [Tiers] tier automatically
    /// (TieredItem). In 1.21.1 tools already spend 1 durability per attack, so no WEAPON component (a
    /// 1.21.5+ concept) is needed to match a sword.
    private static RegistrySupplier<FrontierGeoItem> forgeHammer(String name, Tiers tier, boolean fireResistant) {
        RegistrySupplier<FrontierGeoItem> supplier = ITEMS.register(name, () -> {
            Item.Properties properties = new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(tier, 3.0F, -2.4F));
            if (fireResistant) {
                properties.fireResistant();
            }
            return new FrontierGeoItem(tier, properties, ForgemaceModel::new);
        });
        TAB_ENTRIES.add(supplier);

        return supplier;
    }

    private static RegistrySupplier<Firecannon> itemFirecannon(String name, int tier) {
        RegistrySupplier<Firecannon> supplier =
                ITEMS.register(name, () -> new Firecannon(new Item.Properties().stacksTo(1), RifleModel::new, tier));
        TAB_ENTRIES.add(supplier);

        return supplier;
    }

    private static RegistrySupplier<Pistol> itemPistol(String name, int tier) {
        RegistrySupplier<Pistol> supplier =
                ITEMS.register(name, () -> new Pistol(new Item.Properties().stacksTo(1), PistolModel::new, tier));
        TAB_ENTRIES.add(supplier);

        return supplier;
    }

    private static void armorSet(String prefix, FrontierArmorSet set, FrontierArmorTier tier) {
        armorPiece(prefix + "_helmet", set, tier, ArmorItem.Type.HELMET);
        armorPiece(prefix + "_chestplate", set, tier, ArmorItem.Type.CHESTPLATE);
        armorPiece(prefix + "_leggings", set, tier, ArmorItem.Type.LEGGINGS);
        armorPiece(prefix + "_boots", set, tier, ArmorItem.Type.BOOTS);
    }

    private static void armorPiece(String name, FrontierArmorSet set, FrontierArmorTier tier, ArmorItem.Type type) {
        EquipmentSlot slot = type.getSlot();
        RegistrySupplier<FrontierGeoArmorItem> supplier = ITEMS.register(name, () -> {
            // The tier's buildModifiers supplies ALL armor attributes (defense/toughness/kb + custom
            // stats); ArmorItem does not overwrite them. IRON is a placeholder base material (its slot
            // is what matters); enchantability and repair are overridden per-tier in FrontierGeoArmorItem.
            Item.Properties properties = new Item.Properties()
                    .durability(type.getDurability(tier.durabilityFactor()))
                    .attributes(tier.buildModifiers(name, slot));
            return new FrontierGeoArmorItem(ArmorMaterials.IRON, type, properties, set,
                    tier.enchantability(), tier.repairItem());
        });
        TAB_ENTRIES.add(supplier);
    }
}
