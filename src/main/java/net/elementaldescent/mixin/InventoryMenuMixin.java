package net.elementaldescent.mixin;

import net.elementaldescent.item.item_classes.glove_item.GloveContainer;
import net.elementaldescent.item.item_classes.glove_item.GloveItem;
import net.elementaldescent.item.item_classes.glove_item.GloveSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(InventoryMenu.class)
public abstract class InventoryMenuMixin extends AbstractContainerMenu {
    @Unique
    private static final int GLOVE_INDEX = 46;

    protected InventoryMenuMixin(MenuType<?> type, int id) { super(type, id); }

    // check the constructor's parameters in your mappings
    @Inject(method = "<init>", at = @At("TAIL"))
    private void elementaldescent$addGloveSlot(Inventory inventory, boolean active, Player owner, CallbackInfo ci) {
        this.addSlot(new GloveSlot(new GloveContainer(owner), 0, 77, 44));
    }

    @Inject(method = "quickMoveStack", at = @At("HEAD"), cancellable = true)
    private void elementaldescent$shiftClickGloves(Player player, int slotIndex, CallbackInfoReturnable<ItemStack> cir) {
        Slot slot = this.slots.get(slotIndex);
        if (!slot.hasItem()) return;
        ItemStack original = slot.getItem();

        if (slotIndex == GLOVE_INDEX) {                       // glove slot -> inventory
            ItemStack copy = original.copy();
            if (!this.moveItemStackTo(copy, 9, 45, false)) { cir.setReturnValue(ItemStack.EMPTY); return; }
            slot.setByPlayer(copy);                       // whatever is left (empty if it all moved)
            cir.setReturnValue(original.copy());
        } else if (original.getItem() instanceof GloveItem && !this.slots.get(GLOVE_INDEX).hasItem()) {
            slot.setByPlayer(original.copyWithCount(original.getCount() - 1));
            this.slots.get(GLOVE_INDEX).setByPlayer(original.copyWithCount(1));
            cir.setReturnValue(original.copyWithCount(1));
        }
    }
}