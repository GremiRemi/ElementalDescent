package net.elementaldescent.entity.player;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;

public record PlayerResources(int mana, int maxMana, int manaRegen, int stamina, int maxStamina, int staminaRegen) {
    public static final PlayerResources DEFAULT = new PlayerResources(0, 100, 2, 0, 100, 2);

    public static final Codec<PlayerResources> CODEC = RecordCodecBuilder.create(i -> i.group(
            Codec.INT.fieldOf("mana").forGetter(PlayerResources::mana),
            Codec.INT.fieldOf("max_mana").forGetter(PlayerResources::maxMana),
            Codec.INT.fieldOf("mana_regen").forGetter(PlayerResources::manaRegen),
            Codec.INT.fieldOf("stamina").forGetter(PlayerResources::stamina),
            Codec.INT.fieldOf("max_stamina").forGetter(PlayerResources::maxStamina),
            Codec.INT.fieldOf("stamina_regen").forGetter(PlayerResources::staminaRegen)
    ).apply(i, PlayerResources::new));

    public static final StreamCodec<ByteBuf, PlayerResources> PACKET_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, PlayerResources::mana,
            ByteBufCodecs.VAR_INT, PlayerResources::maxMana,
            ByteBufCodecs.VAR_INT, PlayerResources::manaRegen,
            ByteBufCodecs.VAR_INT, PlayerResources::stamina,
            ByteBufCodecs.VAR_INT, PlayerResources::maxStamina,
            ByteBufCodecs.VAR_INT, PlayerResources::staminaRegen,
            PlayerResources::new
    );

    // Compact constructor clamps everything, so no value can ever be invalid
    public PlayerResources {
        maxMana = Math.max(0, maxMana);
        maxStamina = Math.max(0, maxStamina);
        mana = Mth.clamp(mana, 0, maxMana);
        stamina = Mth.clamp(stamina, 0, maxStamina);
        manaRegen = Math.max(0, manaRegen);
        staminaRegen = Math.max(0, staminaRegen);
    }

    public PlayerResources withMana(int v)         { return new PlayerResources(v, maxMana, manaRegen, stamina, maxStamina, staminaRegen); }
    public PlayerResources withStamina(int v)      { return new PlayerResources(mana, maxMana, manaRegen, v, maxStamina, staminaRegen); }
    public PlayerResources withMaxMana(int v)      { return new PlayerResources(mana, v, manaRegen, stamina, maxStamina, staminaRegen); }
    public PlayerResources withMaxStamina(int v)   { return new PlayerResources(mana, maxMana, manaRegen, stamina, v, staminaRegen); }
    public PlayerResources withManaRegen(int v)    { return new PlayerResources(mana, maxMana, v, stamina, maxStamina, staminaRegen); }
    public PlayerResources withStaminaRegen(int v) { return new PlayerResources(mana, maxMana, manaRegen, stamina, maxStamina, v); }

    public static PlayerResources get(Player p) {
        return p.getAttachedOrCreate(PlayerAttachments.RESOURCES);
    }

    public static void set(Player p, PlayerResources r) {
        p.setAttached(PlayerAttachments.RESOURCES, r);
    }

    public static boolean hasMana(Player p, int cost) {
        return get(p).mana() >= cost;
    }

    public static boolean hasStamina(Player p, int cost) {
        return get(p).stamina() >= cost;
    }

    /** Returns true and deducts if the player can afford it. */
    public static boolean spendMana(Player p, int cost) {
        PlayerResources r = get(p);
        if (!hasMana(p, cost)) return false;
        set(p, r.withMana(r.mana() - cost));
        // Spending mana trains the Elemental mastery (1 XP per mana).
        if (p instanceof net.minecraft.server.level.ServerPlayer sp) {
            net.elementaldescent.mastery.MasteryManager.addXp(sp, net.elementaldescent.mastery.Mastery.ELEMENTAL, cost, true);
        }
        return true;
    }

    public static boolean spendStamina(Player p, int cost) {
        PlayerResources r = get(p);
        if (!hasStamina(p, cost)) return false;
        set(p, r.withStamina(r.stamina() - cost));
        return true;
    }

    public static void addMana(Player p, int amount) {
        PlayerResources r = get(p);
        set(p, r.withMana(r.mana() + amount)); // clamped automatically
    }

    public static void addStamina(Player p, int amount) {
        PlayerResources r = get(p);
        set(p, r.withStamina(r.stamina() + amount));
    }

    public static void setMaxMana(Player p, int max)        { set(p, get(p).withMaxMana(max)); }
    public static void setMaxStamina(Player p, int max)     { set(p, get(p).withMaxStamina(max)); }
    public static void setManaRegen(Player p, int regen)    { set(p, get(p).withManaRegen(regen)); }
    public static void setStaminaRegen(Player p, int regen) { set(p, get(p).withStaminaRegen(regen)); }

}