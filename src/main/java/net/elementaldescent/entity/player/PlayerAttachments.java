package net.elementaldescent.entity.player;

import net.elementaldescent.ElementalDescent;
import net.elementaldescent.item.item_classes.glove_item.GloveHelper;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.item.ItemStack;

public class PlayerAttachments {
    public static final AttachmentType<PlayerStats> STATS = AttachmentRegistry.create(
            Identifier.fromNamespaceAndPath(ElementalDescent.MOD_ID, "stats"),
            builder -> builder
                    .initializer(() -> PlayerStats.DEFAULT)
                    .persistent(PlayerStats.CODEC)      // saved to disk
                    .copyOnDeath()                      // survives respawn
                    .syncWith(PlayerStats.PACKET_CODEC, AttachmentSyncPredicate.all()) // clients need it to render nametags
    );

    public static final AttachmentType<PlayerResources> RESOURCES = AttachmentRegistry.create(
            Identifier.fromNamespaceAndPath(ElementalDescent.MOD_ID, "resources"),
            builder -> builder
                    .initializer(() -> PlayerResources.DEFAULT)
                    .persistent(PlayerResources.CODEC)
                    .copyOnDeath()
                    .syncWith(PlayerResources.PACKET_CODEC, AttachmentSyncPredicate.targetOnly())
    );

    public static final AttachmentType<ItemStack> GLOVES = AttachmentRegistry.create(
            Identifier.fromNamespaceAndPath(ElementalDescent.MOD_ID, "gloves"),
            builder -> builder
                    .initializer(() -> ItemStack.EMPTY)
                    .persistent(ItemStack.OPTIONAL_CODEC)
                    .syncWith(ItemStack.OPTIONAL_STREAM_CODEC, AttachmentSyncPredicate.all())
    );

    public static void registerPlayerAttachments() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (server.getTickCount() % 20 != 0) return;

            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                PlayerResources r = PlayerResources.get(player);
                if (r.mana() >= r.maxMana() && r.stamina() >= r.maxStamina()) continue; // nothing to do

                PlayerResources.set(player, r
                        .withMana(r.mana() + r.manaRegen())
                        .withStamina(r.stamina() + r.staminaRegen()));
            }
        });

        ServerLivingEntityEvents.ALLOW_DEATH.register((entity, source, amount) -> {
            if (entity instanceof ServerPlayer p) {
                ItemStack gloves = GloveHelper.unequip(p);
                if (!gloves.isEmpty()) p.drop(gloves, true, false);
            }
            return true;
        });

        ServerLivingEntityEvents.AFTER_DAMAGE.register((entity, source, baseDamage, damageTaken, blocked) -> {
            if (!(entity instanceof ServerPlayer player) || blocked) return;
            if (source.is(DamageTypeTags.BYPASSES_ARMOR)) return;   // fall damage, void, etc.

            ItemStack glove = GloveHelper.get(player);
            if (glove.isEmpty()) return;

            ItemStack worn = glove.copy();
            int amount = Math.max(1, (int) (damageTaken / 4f));
            worn.hurtAndBreak(amount, player.level(), player, item -> {});   // check signature

            if (worn.isEmpty()) {
                GloveHelper.unequip(player);                      // it broke: remove the armor bonus
            } else {
                player.setAttached(PlayerAttachments.GLOVES, worn);
            }
        });
    }


}