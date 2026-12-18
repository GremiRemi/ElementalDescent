package net.elementaldescent.achievements.vanilla;

import net.elementaldescent.item.custom_items.CustomWeapons;
import net.elementaldescent.item.item_classes.glove_item.GloveHelper;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;

public class NetheriteArmor {
    public static void checkNetheriteSet(ServerPlayer player) {
        if (!player.getItemBySlot(EquipmentSlot.HEAD).is(Items.NETHERITE_HELMET)) return;
        if (!player.getItemBySlot(EquipmentSlot.CHEST).is(Items.NETHERITE_CHESTPLATE)) return;
        if (!player.getItemBySlot(EquipmentSlot.LEGS).is(Items.NETHERITE_LEGGINGS)) return;
        if (!player.getItemBySlot(EquipmentSlot.FEET).is(Items.NETHERITE_BOOTS)) return;
        if (!GloveHelper.get(player).is(CustomWeapons.NETHERITE_GLOVES)) return;

        AdvancementHolder adv = player.level().getServer().getAdvancements()
                .get(Identifier.withDefaultNamespace("nether/netherite_armor"));
        if (adv != null) player.getAdvancements().award(adv, "netherite_set");
    }
}
