package net.elementaldescent.item.armor_materials;

import net.elementaldescent.ElementalDescent;
import net.elementaldescent.tags.ElementalDescentTags;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

import java.util.Map;

public class SilverMaterialKey {
    public static final int SILVER_BASE_DURABILITY = 15;

    public static final ResourceKey<EquipmentAsset> SILVER_ARMOR_MATERIAL_KEY = ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(ElementalDescent.MOD_ID, "silver"));
    public static final ArmorMaterial SILVER_ARMOR_MATERIAL = new ArmorMaterial(
            SILVER_BASE_DURABILITY,
            Map.of(
                    ArmorType.HELMET, 3,
                    ArmorType.CHESTPLATE, 8,
                    ArmorType.LEGGINGS, 6,
                    ArmorType.BOOTS, 3
            ),
            5,
            SoundEvents.ARMOR_EQUIP_NETHERITE,
            0.0f,
            0.0f,
            ElementalDescentTags.Items.SILVER_TOOL_MATERIALS,
            SILVER_ARMOR_MATERIAL_KEY
    );
}
