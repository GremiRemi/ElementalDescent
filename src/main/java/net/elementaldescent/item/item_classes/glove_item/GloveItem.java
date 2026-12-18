package net.elementaldescent.item.item_classes.glove_item;

import net.elementaldescent.ElementalDescent;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class GloveItem extends Item {
    private static final Identifier MOD_ID_BONUS =
            Identifier.fromNamespaceAndPath(ElementalDescent.MOD_ID, "glove_bonus");

    private final double armor;

    public GloveItem(Properties props, double armor, int durability) {
        super(props.durability(durability));
        this.armor = armor;
    }

    public void applyBonuses(Player player) {
        AttributeInstance a = player.getAttribute(Attributes.ARMOR);
        if (a != null) {
            a.addOrReplacePermanentModifier(new AttributeModifier(
                    MOD_ID_BONUS, armor, AttributeModifier.Operation.ADD_VALUE));
        }
    }

    public void removeBonuses(Player player) {
        AttributeInstance a = player.getAttribute(Attributes.ARMOR);
        if (a != null) a.removeModifier(MOD_ID_BONUS);
    }

    // Right-click to equip, swapping with whatever is already worn
    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level.isClientSide()) return InteractionResult.SUCCESS;

        ItemStack held = player.getItemInHand(hand);
        ItemStack previous = GloveHelper.equip(player, held.copyWithCount(1));
        held.shrink(1);

        if (!previous.isEmpty()) {
            if (held.isEmpty()) player.setItemInHand(hand, previous);
            else player.getInventory().placeItemBackInInventory(previous);
        }
        return InteractionResult.SUCCESS;
    }
}