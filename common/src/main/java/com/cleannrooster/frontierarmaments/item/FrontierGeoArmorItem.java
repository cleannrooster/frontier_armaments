package com.cleannrooster.frontierarmaments.item;

import com.cleannrooster.frontierarmaments.client.model.FrontierArmorGeoModel;
import com.cleannrooster.frontierarmaments.client.renderer.FrontierGeoArmorRenderer;
import com.cleannrooster.frontierarmaments.client.renderer.FrontierLeggingsRenderer;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.function.Consumer;

/// Base class for all GeckoLib-animated armor pieces in Frontier Armaments.
///
/// GeckoLib 5 renders custom armor by hooking the vanilla `HumanoidArmorLayer` and mapping the model's
/// `armorHead`/`armorBody`/`armorLeftArm`/... bones onto the wearer's humanoid model. As with items,
/// the renderer is advertised through [#createGeoRenderer] — here via
/// [GeoRenderProvider#getGeoArmorRenderer] — rather than registered client-side.
///
/// One instance backs a single armor piece (a helmet, chestplate, etc.); all four pieces of a set are
/// created with the same [FrontierArmorSet], and the renderer draws only the bones for the piece's slot.
///
/// Registration requirements (done where items are registered, not here):
///   - the item must carry an `EQUIPPABLE` data component so it is wearable; GeckoLib's armor layer
///     replaces the vanilla flat-texture rendering with the 3D model for that slot.
///   - the inventory sprite still comes from a normal `items/<id>.json` + 2D icon texture.
/// 1.21.1: extends ArmorItem (1.21.1 has no Equippable data component — armor must subclass ArmorItem to
/// be wearable). All armor attributes (defense/toughness/kb plus the set's custom stats) are supplied via
/// the item's attribute component from [FrontierArmorTier#buildModifiers]; the ArmorItem constructor does
/// not overwrite them. The base [ArmorMaterial] is a placeholder (its vanilla texture layer is unused —
/// GeckoLib renders the model) and only its slot/type matter; enchantability and repair are overridden
/// per-tier below.
public class FrontierGeoArmorItem extends ArmorItem implements GeoItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final FrontierArmorSet armorSet;
    private final int enchantmentValue;
    private final Item repairItem;

    public FrontierGeoArmorItem(Holder<ArmorMaterial> material, ArmorItem.Type type, Properties properties,
                                FrontierArmorSet armorSet, int enchantmentValue, Item repairItem) {
        super(material, type, properties);
        this.armorSet = armorSet;
        this.enchantmentValue = enchantmentValue;
        this.repairItem = repairItem;
    }

    @Override
    public int getEnchantmentValue() {
        return this.enchantmentValue;
    }

    @Override
    public boolean isValidRepairItem(ItemStack stack, ItemStack repair) {
        return repair.is(this.repairItem) || super.isValidRepairItem(stack, repair);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        // No controllers — armor renders statically. Add an AnimationController here to animate a set.
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    @Override
    public void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
        // Invoked lazily on the client only; safe to reference the client-only renderer here.
        consumer.accept(new GeoRenderProvider() {
            private FrontierGeoArmorRenderer renderer;
            private FrontierLeggingsRenderer leggingsRenderer;

            // GeckoLib 4 signature: the wearer + slot + vanilla humanoid model are passed in, and the
            // return is the HumanoidModel (a GeoArmorRenderer IS a HumanoidModel) that replaces it.
            @Override
            public <T extends LivingEntity> HumanoidModel<?> getGeoArmorRenderer(T entity, ItemStack itemStack,
                    EquipmentSlot equipmentSlot, HumanoidModel<T> original) {
                if (equipmentSlot == EquipmentSlot.LEGS) {
                    if (this.leggingsRenderer == null) {
                        this.leggingsRenderer = new FrontierLeggingsRenderer(
                                new FrontierArmorGeoModel(FrontierGeoArmorItem.this.armorSet.geoKey(),
                                        FrontierGeoArmorItem.this.armorSet.texturePath()));
                    }
                    return this.leggingsRenderer;
                }
                if (this.renderer == null) {
                    this.renderer = new FrontierGeoArmorRenderer(
                            new FrontierArmorGeoModel(FrontierGeoArmorItem.this.armorSet.geoKey(),
                                    FrontierGeoArmorItem.this.armorSet.texturePath()));
                }
                return this.renderer;
            }
        });
    }
}
