package net.elementaldescent.item.item_classes.weapons;

import net.elementaldescent.ElementalDescent;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Weapon;

import static net.elementaldescent.item.ElementalDescentItems.registerItem;

public class WeaponHelper {
    private static final Identifier REACH_ID =
            Identifier.fromNamespaceAndPath(ElementalDescent.MOD_ID, "weapon_reach");

    public static Item registerWeapon(String name, float damage, float speed, float reach,
                                      int durability, TagKey<Item> repairTag) {
        return registerItem(name, props -> {
            ItemAttributeModifiers.Builder attrs = ItemAttributeModifiers.builder()
                    .add(Attributes.ATTACK_DAMAGE,
                            new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, damage - 1.0, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_SPEED,
                            new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, speed - 4.0, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND);

            if (reach != 0f) {
                attrs.add(Attributes.ENTITY_INTERACTION_RANGE,
                        new AttributeModifier(REACH_ID, reach, AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND);
            }

            return new Item(props
                    .durability(durability)
                    .repairable(repairTag)
                    .attributes(attrs.build())
                    .component(DataComponents.WEAPON, new Weapon(1)));
        });
    }
}
