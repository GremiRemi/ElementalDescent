package net.elementaldescent.item.item_classes.glove_item;

import net.elementaldescent.entity.player.PlayerAttachments;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class GloveHelper {
    public static ItemStack get(Player p) {
        return p.getAttachedOrCreate(PlayerAttachments.GLOVES);
    }

    /** Equips the stack, returns what was previously worn. */
    public static ItemStack equip(Player p, ItemStack newGloves) {
        ItemStack old = get(p);
        if (old.getItem() instanceof GloveItem g) g.removeBonuses(p);

        p.setAttached(PlayerAttachments.GLOVES, newGloves);
        if (newGloves.getItem() instanceof GloveItem g) g.applyBonuses(p);
        return old;
    }

    public static ItemStack unequip(Player p) {
        return equip(p, ItemStack.EMPTY);
    }

    public static boolean canEquip(ItemStack stack) {
        return stack.isEmpty() || stack.getItem() instanceof GloveItem;
    }
}