package net.elementaldescent.misc;

import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemAttributeModifiers;

public class ArmorOverrides {
    private static final String[] SLOT_NAMES = {"helmet", "chestplate", "leggings", "boots"};
    private static final EquipmentSlotGroup[] SLOTS = {
            EquipmentSlotGroup.HEAD, EquipmentSlotGroup.CHEST, EquipmentSlotGroup.LEGS, EquipmentSlotGroup.FEET};

    public static void init() {
        DefaultItemComponentEvents.MODIFY.register(ctx -> {
            set(ctx, new Item[]{Items.LEATHER_HELMET, Items.LEATHER_CHESTPLATE, Items.LEATHER_LEGGINGS, Items.LEATHER_BOOTS},
                    new int[]{1, 2, 2, 1}, 0f, 0f);
            set(ctx, new Item[]{Items.GOLDEN_HELMET, Items.GOLDEN_CHESTPLATE, Items.GOLDEN_LEGGINGS, Items.GOLDEN_BOOTS},
                    new int[]{2, 4, 3, 1}, 0f, 0f);
            set(ctx, new Item[]{Items.COPPER_HELMET, Items.COPPER_CHESTPLATE, Items.COPPER_LEGGINGS, Items.COPPER_BOOTS},
                    new int[]{2, 3, 3, 1}, 0f, 0f);
            set(ctx, new Item[]{Items.CHAINMAIL_HELMET, Items.CHAINMAIL_CHESTPLATE, Items.CHAINMAIL_LEGGINGS, Items.CHAINMAIL_BOOTS},
                    new int[]{2, 4, 4, 1}, 0f, 0f);
            set(ctx, new Item[]{Items.IRON_HELMET, Items.IRON_CHESTPLATE, Items.IRON_LEGGINGS, Items.IRON_BOOTS},
                    new int[]{2, 6, 4, 1}, 0f, 0f);
            set(ctx, new Item[]{Items.DIAMOND_HELMET, Items.DIAMOND_CHESTPLATE, Items.DIAMOND_LEGGINGS, Items.DIAMOND_BOOTS},
                    new int[]{3, 7, 5, 2}, 0f, 0f);
            set(ctx, new Item[]{Items.NETHERITE_HELMET, Items.NETHERITE_CHESTPLATE, Items.NETHERITE_LEGGINGS, Items.NETHERITE_BOOTS},
                    new int[]{3, 7, 5, 2}, 3f, 0.1f);
        });
    }

    private static void set(DefaultItemComponentEvents.ModifyContext ctx, Item[] items, int[] armor,
                            float toughness, float knockbackResistance) {
        for (int i = 0; i < 4; i++) {
            final int idx = i;
            ctx.modify(items[i], builder -> {
                Identifier id = Identifier.withDefaultNamespace("armor." + SLOT_NAMES[idx]);
                ItemAttributeModifiers.Builder b = ItemAttributeModifiers.builder()
                        .add(Attributes.ARMOR,
                                new AttributeModifier(id, armor[idx], AttributeModifier.Operation.ADD_VALUE), SLOTS[idx]);
                if (toughness > 0)
                    b.add(Attributes.ARMOR_TOUGHNESS,
                            new AttributeModifier(id, toughness, AttributeModifier.Operation.ADD_VALUE), SLOTS[idx]);
                if (knockbackResistance > 0)
                    b.add(Attributes.KNOCKBACK_RESISTANCE,
                            new AttributeModifier(id, knockbackResistance, AttributeModifier.Operation.ADD_VALUE), SLOTS[idx]);
                builder.set(DataComponents.ATTRIBUTE_MODIFIERS, b.build());
            });
        }
    }
}