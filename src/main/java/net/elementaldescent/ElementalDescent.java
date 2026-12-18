package net.elementaldescent;

import net.elementaldescent.achievements.ElementalDescentAchievements;
import net.elementaldescent.block.ElementalDescentBlocks;
import net.elementaldescent.entity.ElementalDescentEntities;
import net.elementaldescent.entity.player.PlayerAttachments;
import net.elementaldescent.item.ElementalDescentItems;
import net.elementaldescent.item.item_groups.ElementalDescentItemGroups;
import net.elementaldescent.misc.ArmorOverrides;
import net.elementaldescent.mixin.RangedAttributeAccessor;
import net.elementaldescent.world.gen.chunk_generator.LayeredEndChunkGenerator;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.ai.attributes.Attributes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ElementalDescent implements ModInitializer {
	public static final String MOD_ID = "elemental-descent";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);


	@Override
	public void onInitialize() {
		((RangedAttributeAccessor) Attributes.ARMOR.value()).elementaldescent$setMaxValue(40.0);
		ElementalDescentItems.registerElementalDescentItems();
		ElementalDescentBlocks.registerElementalDescentBlocks();
		ElementalDescentItemGroups.registerElementalDescentItemGroups();
		PlayerAttachments.registerPlayerAttachments();
		ElementalDescentAchievements.registerElementalDescentAchievements();
		ElementalDescentEntities.registerElementalDescentEntities();
		net.elementaldescent.entity.mobs.levels.MobAttachments.registerMobAttachments();
		net.elementaldescent.entity.boss.world.WorldBossEvents.register();
		net.elementaldescent.entity.meteor.MeteorCommand.register();
		net.elementaldescent.gate.GateManager.register();
		net.elementaldescent.talent.TalentManager.register();
		net.elementaldescent.entity.player.PlayerLeveling.register();
		net.elementaldescent.movement.MovementServer.register();
		net.elementaldescent.mastery.MasteryManager.register();
		net.elementaldescent.guild.ClaimProtection.register();
		net.elementaldescent.guild.ClaimCommand.register();
		net.elementaldescent.guild.GuildCommand.register();
		net.elementaldescent.guild.Territory.register();
		net.elementaldescent.guild.GuildNetwork.register();
		net.elementaldescent.guild.GuildPerks.register();
		net.elementaldescent.warp.WarpBlocks.registerBlocks();
		net.elementaldescent.warp.WarpNetwork.register();

		LayeredEndChunkGenerator.registerGenerator();
		ArmorOverrides.init();

		LOGGER.info("Hello Fabric world!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
