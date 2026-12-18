package net.elementaldescent.entity.mobs.levels;

import com.mojang.serialization.Codec;
import net.elementaldescent.ElementalDescent;
import net.elementaldescent.entity.player.PlayerStats;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class MobAttachments {
    public static final AttachmentType<Integer> MOB_LEVEL = AttachmentRegistry.create(
            Identifier.fromNamespaceAndPath(ElementalDescent.MOD_ID, "mob_level"),
            builder -> builder
                    .persistent(Codec.INT)
                    .syncWith(ByteBufCodecs.VAR_INT, AttachmentSyncPredicate.all())
    );

    public static void registerMobAttachments() {
        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if (!(entity instanceof Mob mob)) return;
            if (mob.hasAttached(MOB_LEVEL)) return;

            for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND}) {
                if (mob.getItemBySlot(slot).is(ItemTags.SPEARS)) {
                    mob.setItemSlot(slot, ItemStack.EMPTY);
                }
            }

            Integer fixed = MobLevels.getFixedLevel(mob.getType());
            if (fixed != null) {
                mob.setAttached(MobAttachments.MOB_LEVEL, fixed);
                return;
            }

            int reference = MobLevels.getReferenceLevel(world, mob, 64);
            if (reference == 0) reference = 1;

            // Gate monsters get their level from the gate before they're added, so they never reach this point.
            MobLevels.applyLevel(mob, MobLevels.roll(reference, world.getRandom()));
        });
    }
}
