package net.elementaldescent.achievements.vanilla;

import net.elementaldescent.item.custom_items.CustomWeapons;
import net.elementaldescent.item.item_classes.glove_item.GloveHelper;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;

public class DiamondArmor {
    public static void checkDiamondSet(ServerPlayer player) {
        if (player.getItemBySlot(EquipmentSlot.HEAD).is(Items.DIAMOND_HELMET)) { grant(player); }
        if (player.getItemBySlot(EquipmentSlot.CHEST).is(Items.DIAMOND_CHESTPLATE)) { grant(player); }
        if (player.getItemBySlot(EquipmentSlot.LEGS).is(Items.DIAMOND_LEGGINGS)) { grant(player); }
        if (player.getItemBySlot(EquipmentSlot.FEET).is(Items.DIAMOND_BOOTS)) { grant(player); }
        if (GloveHelper.get(player).is(CustomWeapons.DIAMOND_GLOVES)) { grant(player); }
    }

    private static void grant(ServerPlayer player) {
        AdvancementHolder adv = player.level().getServer().getAdvancements()
                .get(Identifier.withDefaultNamespace("story/shiny_gear"));
        if (adv != null) player.getAdvancements().award(adv, "diamond_set");
    }
}
