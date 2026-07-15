package com.cleannrooster.frontierarmaments.item;

import com.cleannrooster.frontierarmaments.FrontierArmaments;
import com.cleannrooster.frontierarmaments.FrontierAttributes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemAttributeModifiers;

/// Per-set armor stats. Slot order is helmet, chestplate, leggings, boots. Full-set totals are the
/// design target; knockback / movement / custom-attribute bonuses are given as full-set values and
/// split evenly across the four pieces.
public enum FrontierArmorTier {
    //         armor            toughness        kb    ench dura repair               move   reload itemUse heal absorb
    PEASANT(new int[]{2, 5, 4, 3}, new int[]{0, 0, 0, 0}, 0.00, 14, 15, Items.IRON_INGOT, 0.00, 0.00, 0.00, 0.00, 0.00),
    BATTLEMAGE(new int[]{3, 7, 5, 3}, new int[]{1, 2, 2, 1}, 0.00, 22, 28, Items.DIAMOND, 0.00, 0.00, 0.00, 0.00, 0.00),
    BATTLEMAGE_NETHERITE(new int[]{3, 8, 6, 3}, new int[]{2, 3, 3, 2}, 0.20, 22, 37, Items.NETHERITE_INGOT, 0.00, 0.00, 0.00, 0.00, 0.00),
    TEMPLAR(new int[]{3, 8, 6, 3}, new int[]{1, 2, 2, 1}, 0.10, 10, 33, Items.DIAMOND, 0.00, 0.00, 0.00, 0.00, 0.00),
    TEMPLAR_NETHERITE(new int[]{3, 8, 6, 3}, new int[]{2, 3, 3, 2}, 0.40, 10, 37, Items.NETHERITE_INGOT, 0.00, 0.00, 0.00, 0.00, 0.00),
    PRIMALIST(new int[]{3, 7, 5, 3}, new int[]{1, 2, 2, 1}, 0.00, 14, 33, Items.DIAMOND, 0.10, 0.00, 0.00, 0.00, 0.00),
    PRIMALIST_NETHERITE(new int[]{3, 8, 6, 3}, new int[]{2, 3, 3, 2}, 0.20, 14, 37, Items.NETHERITE_INGOT, 0.10, 0.00, 0.00, 0.00, 0.00),
    ARTILLERIST(new int[]{3, 7, 5, 3}, new int[]{2, 2, 2, 2}, 0.10, 10, 35, Items.DIAMOND, 0.00, 0.15, 0.00, 0.00, 0.00),
    ARTILLERIST_NETHERITE(new int[]{3, 8, 6, 3}, new int[]{3, 3, 3, 3}, 0.40, 10, 37, Items.NETHERITE_INGOT, 0.00, 0.15, 0.00, 0.00, 0.00),
    THIEF(new int[]{2, 6, 5, 3}, new int[]{1, 1, 1, 1}, 0.00, 18, 22, Items.LEATHER, 0.00, 0.00, 0.50, 0.00, 0.00),
    JUGGERNAUT(new int[]{4, 8, 7, 3}, new int[]{4, 4, 4, 4}, 0.60, 6, 42, Items.IRON_INGOT, -0.12, 0.00, 0.00, 0.00, 0.00),
    SANGUINE(new int[]{2, 5, 4, 3}, new int[]{0, 0, 0, 0}, 0.00, 15, 33, Items.DIAMOND, 0.00, 0.00, 0.00, 0.20, 0.00),
    KINTSUGI(new int[]{3, 8, 6, 3}, new int[]{2, 2, 2, 2}, 0.00, 10, 33, Items.DIAMOND, 0.00, 0.00, 0.00, 0.00, 8.00);

    private final int[] armor;
    private final int[] toughness;
    private final double knockbackResistance;
    private final int enchantability;
    private final int durabilityFactor;
    private final Item repairItem;
    private final double movementSpeed;
    private final double reload;
    private final double itemUse;
    private final double healing;
    private final double absorption;

    FrontierArmorTier(int[] armor, int[] toughness, double knockbackResistance, int enchantability,
                      int durabilityFactor, Item repairItem, double movementSpeed, double reload, double itemUse,
                      double healing, double absorption) {
        this.armor = armor;
        this.toughness = toughness;
        this.knockbackResistance = knockbackResistance;
        this.enchantability = enchantability;
        this.durabilityFactor = durabilityFactor;
        this.repairItem = repairItem;
        this.movementSpeed = movementSpeed;
        this.reload = reload;
        this.itemUse = itemUse;
        this.healing = healing;
        this.absorption = absorption;
    }

    public int enchantability() {
        return this.enchantability;
    }

    public int durabilityFactor() {
        return this.durabilityFactor;
    }

    public Item repairItem() {
        return this.repairItem;
    }

    public ItemAttributeModifiers buildModifiers(String itemName, EquipmentSlot slot) {
        int i = switch (slot) {
            case HEAD -> 0;
            case CHEST -> 1;
            case LEGS -> 2;
            default -> 3;
        };
        EquipmentSlotGroup group = EquipmentSlotGroup.bySlot(slot);
        ItemAttributeModifiers.Builder b = ItemAttributeModifiers.builder();

        b.add(Attributes.ARMOR, mod("armor." + itemName, this.armor[i], AttributeModifier.Operation.ADD_VALUE), group);
        if (this.toughness[i] > 0)
            b.add(Attributes.ARMOR_TOUGHNESS, mod("toughness." + itemName, this.toughness[i], AttributeModifier.Operation.ADD_VALUE), group);
        if (this.knockbackResistance != 0)
            b.add(Attributes.KNOCKBACK_RESISTANCE, mod("kb." + itemName, this.knockbackResistance / 4.0, AttributeModifier.Operation.ADD_VALUE), group);
        if (this.movementSpeed != 0)
            b.add(Attributes.MOVEMENT_SPEED, mod("move." + itemName, this.movementSpeed / 4.0, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL), group);
        if (this.reload != 0)
            b.add(FrontierAttributes.reloadSpeed(), mod("reload." + itemName, this.reload / 4.0, AttributeModifier.Operation.ADD_VALUE), group);
        if (this.itemUse != 0)
            b.add(FrontierAttributes.itemUseMovement(), mod("item_use." + itemName, this.itemUse / 4.0, AttributeModifier.Operation.ADD_VALUE), group);
        if (this.healing != 0)
            b.add(FrontierAttributes.healingReceived(), mod("healing." + itemName, this.healing / 4.0, AttributeModifier.Operation.ADD_VALUE), group);
        if (this.absorption != 0)
            b.add(Attributes.MAX_ABSORPTION, mod("absorption." + itemName, this.absorption / 4.0, AttributeModifier.Operation.ADD_VALUE), group);

        return b.build();
    }

    private static AttributeModifier mod(String path, double amount, AttributeModifier.Operation op) {
        return new AttributeModifier(ResourceLocation.fromNamespaceAndPath(FrontierArmaments.MOD_ID, path), amount, op);
    }
}
