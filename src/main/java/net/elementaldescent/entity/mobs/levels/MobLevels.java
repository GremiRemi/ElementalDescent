package net.elementaldescent.entity.mobs.levels;

import net.elementaldescent.ElementalDescent;
import net.elementaldescent.entity.player.PlayerStats;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MobLevels {
    /// Players stop at this level; mobs (gate monsters especially) can go past it.
    public static final int MAX_PLAYER_LEVEL = 100;
    /// Extra max health per level, as a fraction of the mob's base: 0.005 = +50% per 100 levels.
    public static final double HEALTH_PER_LEVEL = 0.005;

    private record Bucket(int weight, int minOffset, int maxOffset) {}

    private static final List<Bucket> BUCKETS = List.of(
            new Bucket(60, -15, -10),  // 60%: level 35-40 for a level 50 player
            new Bucket(30,   0,   5),  // 30%: 50-55
            new Bucket(10,  15,  20)   // 10%: 65-70
    );

    public static int roll(int playerLevel, RandomSource random) {
        int total = BUCKETS.stream().mapToInt(Bucket::weight).sum();
        int pick = random.nextInt(total);

        for (Bucket b : BUCKETS) {
            if (pick < b.weight()) {
                int offset = b.minOffset() + random.nextInt(b.maxOffset() - b.minOffset() + 1);
                return Math.max(1, playerLevel + offset);
            }
            pick -= b.weight();
        }
        return Math.max(1, playerLevel);
    }

    public static int getReferenceLevel(ServerLevel world, Mob mob, double range) {
        double rangeSq =  range * range;
        int highest = 0;

        for (ServerPlayer player : world.players()) {
            if (player.isSpectator()) continue;
            if (player.distanceToSqr(mob) > rangeSq) continue;

            highest = Math.max(highest, PlayerStats.get(player).level());
        }

        return highest;
    }

    /// Gives a mob its level: the number shown before its name, plus extra max health.
    /// Calling it again replaces the old level's health bonus instead of stacking it.
    public static void applyLevel(Mob mob, int level) {
        mob.setAttached(MobAttachments.MOB_LEVEL, level);
        AttributeInstance health = mob.getAttribute(Attributes.MAX_HEALTH);
        if (health != null) {
            health.addOrReplacePermanentModifier(new AttributeModifier(
                    ElementalDescent.id("level_health"), level * HEALTH_PER_LEVEL,
                    AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
            mob.setHealth(mob.getMaxHealth());
        }
    }

    private static final Map<EntityType<?>, Integer> FIXED_LEVELS = new HashMap<>();

    public static void init() {

    }

    public static Integer getFixedLevel(EntityType<?> type) {
        return FIXED_LEVELS.get(type);
    }
}
