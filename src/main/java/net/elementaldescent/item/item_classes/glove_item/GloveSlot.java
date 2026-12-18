package net.elementaldescent.item.item_classes.glove_item;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class GloveSlot extends Slot {
    public GloveSlot(Container container, int index, int x, int y) {
        super(container, index, x, y);
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return stack.getItem() instanceof GloveItem;
    }

    @Override
    public int getMaxStackSize() {
        return 1;
    }
}