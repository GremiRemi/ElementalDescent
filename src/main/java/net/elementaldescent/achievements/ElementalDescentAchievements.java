package net.elementaldescent.achievements;

import net.elementaldescent.achievements.vanilla.DiamondArmor;
import net.elementaldescent.achievements.vanilla.NetheriteArmor;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerPlayer;

public class ElementalDescentAchievements {
    public static void registerElementalDescentAchievements() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (server.getTickCount() % 20 != 0) return;

            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                NetheriteArmor.checkNetheriteSet(player);
                DiamondArmor.checkDiamondSet(player);
            }
        });
    }
}
