package com.cleannrooster.frontierarmaments.item;

import com.cleannrooster.frontierarmaments.FrontierArmaments;
import com.cleannrooster.frontierarmaments.client.model.ForgemaceModel;
import com.cleannrooster.frontierarmaments.client.model.FrontierItemGeoModel;
import com.cleannrooster.frontierarmaments.client.model.MortarModel;
import com.cleannrooster.frontierarmaments.client.model.PistolModel;
import com.cleannrooster.frontierarmaments.client.model.RifleModel;
import com.cleannrooster.frontierarmaments.client.model.TrapModel;
import com.cleannrooster.frontierarmaments.client.model.WhisperingIceModel;
import dev.architectury.registry.CreativeTabRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.ArmorType;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

/// Registration for all Frontier Armaments items, armor, and the creative tab.
///
/// In GeckoLib 5 there is no separate renderer registration — an item that implements `GeoItem`
/// advertises its renderer through `createGeoRenderer` (see [FrontierGeoItem] / [FrontierGeoArmorItem]),
/// so registering the item here IS registering its renderer. Weapon items additionally need an
/// `assets/frontier_armaments/items/<id>.json` model that uses the `geckolib:geckolib` special type
/// for the renderer to be invoked (generated resources).
///
/// NOTE: item tiers and armor materials here are render-ready placeholders (e.g. armor uses vanilla
/// `ArmorMaterials`). Swap in the real materials/stats when porting the gameplay logic.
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
    // Forge hammers: sword attack stats + pickaxe mining at the tier's material (see forgeHammer()).
    public static final RegistrySupplier<FrontierGeoItem> FORGEMACE = forgeHammer("forgemace", ToolMaterial.GOLD, false);
    public static final RegistrySupplier<FrontierGeoItem> IRON_FORGEMACE = forgeHammer("iron_forgemace", ToolMaterial.IRON, false);
    public static final RegistrySupplier<FrontierGeoItem> DIAMOND_FORGEMACE = forgeHammer("diamond_forgemace", ToolMaterial.DIAMOND, false);
    public static final RegistrySupplier<FrontierGeoItem> NETHERITE_FORGEMACE = forgeHammer("netherite_forgemace", ToolMaterial.NETHERITE, true);
    //public static final RegistrySupplier<FrontierGeoItem> RUBY_FORGEMACE = item("ruby_forgemace", ForgemaceModel::new);

    public static final RegistrySupplier<Pistol> PISTOL = itemPistol("pistol", 0);
    public static final RegistrySupplier<Pistol> DIAMOND_PISTOL = itemPistol("diamond_pistol", 1);
    public static final RegistrySupplier<Pistol> NETHERITE_PISTOL = itemPistol("netherite_pistol", 2);
  //  public static final RegistrySupplier<FrontierGeoItem> RUBY_PISTOL = item("ruby_pistol", PistolModel::new);

    public static final RegistrySupplier<Firecannon> RIFLE = itemFirecannon("rifle", 0);
    public static final RegistrySupplier<Firecannon> NETHERITE_RIFLE = itemFirecannon("netherite_firecannon", 1);
    //public static final RegistrySupplier<FrontierGeoItem> RUBY_RIFLE = item("ruby_rifle", RifleModel::new);

    // The firecannon: blaze rod / blaze powder crossbow-firearm (renders like the rifle).
   // public static final RegistrySupplier<Firecannon> FIRECANNON = itemFirecannon("firecannon");

/*
    public static final RegistrySupplier<FrontierGeoItem> MORTAR = item("mortar", MortarModel::new);
    public static final RegistrySupplier<FrontierGeoItem> TRAP = item("trap", TrapModel::new);
*/
  /*  public static final RegistrySupplier<FrontierGeoItem> WHISPERING_ICE = item("whispering_ice", WhisperingIceModel::new);
*/
    // ---------------------------------------------------------------- Armor sets (GeoArmorItem)
    // All four pieces of a set share the same FrontierArmorSet; the renderer draws only the slot's
    // bones. Materials are placeholders. Registered in a static block to keep this compact.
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

/*    armorSet("sanguine_fire", FrontierArmorSet.SANGUINE_FIRE, FrontierArmorTier.SANGUINE);
        armorSet("sanguine_frost", FrontierArmorSet.SANGUINE_FROST, FrontierArmorTier.SANGUINE);
        armorSet("sanguine_arcane", FrontierArmorSet.SANGUINE_ARCANE, FrontierArmorTier.SANGUINE);*/
     /*   armorSet("abberrath", FrontierArmorSet.ABBERRATH, ArmorMaterials.DIAMOND);
        armorSet("despot", FrontierArmorSet.DESPOT, ArmorMaterials.NETHERITE);
        armorSet("foxshade", FrontierArmorSet.FOXSHADE, ArmorMaterials.DIAMOND);*/
    }

    // ---------------------------------------------------------------- Creative tab
    // Built with just title + icon; items are added via CreativeTabRegistry.appendStack in init().
    // We deliberately avoid the vanilla CreativeModeTab.Output#accept API here — resolving its
    // overloads drags in a class that isn't on the loom-no-remap common compile classpath.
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
    /// Forge hammer: statwise identical to a sword of the given material (attack damage bonus +3.0,
    /// attack speed -2.4) but mines like a pickaxe of that tier. Built with the pickaxe helper — which
    /// supplies the pickaxe TOOL component plus the sword-identical attack attributes (both helpers use
    /// the same `attackDamageBonus + f` / `speed = g` formula), along with durability, repairability
    /// and enchantability from the material. The WEAPON component is overridden to 1 durability per
    /// attack to match a sword exactly (the pickaxe helper would otherwise cost 2). The hammer is never
    /// added to `#minecraft:enchantable/sharp_weapon`, so it cannot roll Sharpness; the enchantable tag
    /// data files instead list it under the pickaxe-style mining/durability categories.
    private static RegistrySupplier<FrontierGeoItem> forgeHammer(String name, ToolMaterial material, boolean fireResistant) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(FrontierArmaments.MOD_ID, name));
        RegistrySupplier<FrontierGeoItem> supplier = ITEMS.register(name, () -> {
            Item.Properties properties = new Item.Properties()
                    .setId(key)
                    .pickaxe(material, 3.0F, -2.4F)
                    .component(DataComponents.WEAPON, new Weapon(1));
            if (fireResistant) {
                properties.fireResistant();
            }
            return new FrontierGeoItem(properties, ForgemaceModel::new);
        });
        TAB_ENTRIES.add(supplier);

        return supplier;
    }

    private static RegistrySupplier<FrontierGeoItem> item(String name, Supplier<FrontierItemGeoModel> model) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(FrontierArmaments.MOD_ID, name));
        RegistrySupplier<FrontierGeoItem> supplier =
                ITEMS.register(name, () -> new FrontierGeoItem(new Item.Properties().setId(key), model));
        TAB_ENTRIES.add(supplier);

        return supplier;
    }
    private static RegistrySupplier<FrontierFirearmItem> itemFirearm(String name, Supplier<FrontierItemGeoModel> model) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(FrontierArmaments.MOD_ID, name));
        RegistrySupplier<FrontierFirearmItem> supplier =
                ITEMS.register(name, () -> new FrontierFirearmItem(new Item.Properties().setId(key), model));
        TAB_ENTRIES.add(supplier);

        return supplier;
    }

    private static RegistrySupplier<Firecannon> itemFirecannon(String name, int tier) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(FrontierArmaments.MOD_ID, name));
        RegistrySupplier<Firecannon> supplier =
                ITEMS.register(name, () -> new Firecannon(new Item.Properties().setId(key).stacksTo(1), RifleModel::new, tier));
        TAB_ENTRIES.add(supplier);

        return supplier;
    }

    private static RegistrySupplier<Pistol> itemPistol(String name, int tier) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(FrontierArmaments.MOD_ID, name));
        RegistrySupplier<Pistol> supplier =
                ITEMS.register(name, () -> new Pistol(new Item.Properties().setId(key).stacksTo(1), PistolModel::new, tier));
        TAB_ENTRIES.add(supplier);

        return supplier;
    }
    private static void armorSet(String prefix, FrontierArmorSet set, FrontierArmorTier tier) {
        armorPiece(prefix + "_helmet", set, tier, ArmorType.HELMET);
        armorPiece(prefix + "_chestplate", set, tier, ArmorType.CHESTPLATE);
        armorPiece(prefix + "_leggings", set, tier, ArmorType.LEGGINGS);
        armorPiece(prefix + "_boots", set, tier, ArmorType.BOOTS);
    }

    private static void armorPiece(String name, FrontierArmorSet set, FrontierArmorTier tier, ArmorType type) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(FrontierArmaments.MOD_ID, name));
        EquipmentSlot slot = type.getSlot();
        RegistrySupplier<FrontierGeoArmorItem> supplier = ITEMS.register(name, () -> {
            // humanoidArmor gives the Equippable + asset (so GeckoLib still renders); we override the
            // durability/enchantability/repair and replace the attribute modifiers with the tier's.
            Item.Properties properties = new Item.Properties()
                    .setId(key)
                    .humanoidArmor(ArmorMaterials.IRON, type)
                    .durability(type.getDurability(tier.durabilityFactor()))
                    .enchantable(tier.enchantability())
                    .repairable(tier.repairItem())
                    .attributes(tier.buildModifiers(name, slot));
            return new FrontierGeoArmorItem(properties, set);
        });
        TAB_ENTRIES.add(supplier);
    }
}
