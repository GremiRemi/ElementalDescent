package net.elementaldescent.item.item_classes.glove_item;

import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class GloveContainer implements Container {
    private final Player owner;

    public GloveContainer(Player owner) { this.owner = owner; }

    @Override public int getContainerSize() { return 1; }
    @Override public boolean isEmpty() { return GloveHelper.get(owner).isEmpty(); }
    @Override public ItemStack getItem(int slot) { return GloveHelper.get(owner); }

    @Override
    public ItemStack removeItem(int slot, int amount) {
        ItemStack old = GloveHelper.get(owner).copy();
        if (!owner.level().isClientSide()) GloveHelper.unequip(owner);
        return old;
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        return removeItem(slot, 1);
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        if (!owner.level().isClientSide()) GloveHelper.equip(owner, stack.copy());
    }

    @Override public int getMaxStackSize() { return 1; }
    @Override public void setChanged() {}
    @Override public boolean stillValid(Player p) { return true; }
    @Override public void clearContent() { if (!owner.level().isClientSide()) GloveHelper.unequip(owner); }
}