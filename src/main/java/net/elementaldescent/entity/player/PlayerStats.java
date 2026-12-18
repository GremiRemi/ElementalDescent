package net.elementaldescent.entity.player;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.player.Player;

/// @param xp progress toward the next level (resets to 0 on each level up). See {@link PlayerLeveling}.
public record PlayerStats(String rank, int level, int xp) {
    public static final PlayerStats DEFAULT = new PlayerStats("F", 1, 0);

    public static PlayerStats get(Player player) {
        return player.getAttachedOrCreate(PlayerAttachments.STATS);
    }

    public static void set(Player player, PlayerStats stats) {
        player.setAttached(PlayerAttachments.STATS, stats);
    }

    public static void setRank(Player player, String rank) {
        set(player, get(player).withRank(rank));
    }

    public PlayerStats withRank(String rank) {
        return new PlayerStats(rank, this.level, this.xp);
    }

    public static void setLevel(Player player, int level) {
        set(player, get(player).withLevel(level));
    }

    public PlayerStats withLevel(int level) {
        return new PlayerStats(this.rank, level, this.xp);
    }

    public PlayerStats withXp(int xp) {
        return new PlayerStats(this.rank, this.level, xp);
    }

    public static void addLevel(Player player, int level) {
        set(player, get(player).addLevel(level));
    }

    public PlayerStats addLevel(int amount) {
        return new PlayerStats(this.rank, this.level + amount, this.xp);
    }

    public static final Codec<PlayerStats> CODEC = RecordCodecBuilder.create(i -> i.group(
            Codec.STRING.fieldOf("rank").forGetter(PlayerStats::rank),
            Codec.INT.fieldOf("level").forGetter(PlayerStats::level),
            Codec.INT.optionalFieldOf("xp", 0).forGetter(PlayerStats::xp)   // optional: older saves have none
    ).apply(i, PlayerStats::new));

    public static final StreamCodec<ByteBuf, PlayerStats> PACKET_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, PlayerStats::rank,
            ByteBufCodecs.VAR_INT, PlayerStats::level,
            ByteBufCodecs.VAR_INT, PlayerStats::xp,
            PlayerStats::new
    );
}
