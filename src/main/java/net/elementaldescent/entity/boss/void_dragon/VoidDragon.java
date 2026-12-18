package net.elementaldescent.entity.boss.void_dragon;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.animation.object.PlayState;
import com.geckolib.util.GeckoLibUtil;
import net.elementaldescent.block.custom.MountEggBlocks;
import net.elementaldescent.ElementalDescent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.UUID;

public class VoidDragon extends Monster implements GeoEntity {
    // Names must match the animation names exported from Blockbench exactly
    private static final RawAnimation FLY        = RawAnimation.begin().thenLoop("animation.void_dragon.fly");
    private static final RawAnimation TAKE_OFF   = RawAnimation.begin().thenPlay("animation.void_dragon.take_off");
    private static final RawAnimation SWIPE_L    = RawAnimation.begin().thenPlay("animation.void_dragon.swipe_left");
    private static final RawAnimation SWIPE_R    = RawAnimation.begin().thenPlay("animation.void_dragon.swipe_right");
    private static final RawAnimation STOMP      = RawAnimation.begin().thenPlay("animation.void_dragon.stomp");
    private static final RawAnimation TAIL_SLAM  = RawAnimation.begin().thenPlay("animation.void_dragon.tail_slam");
    private static final RawAnimation BEAM_C       = RawAnimation.begin().thenPlay("animation.void_dragon.beam_center");
    private static final RawAnimation BEAM_L       = RawAnimation.begin().thenPlay("animation.void_dragon.beam_left");
    private static final RawAnimation BEAM_R       = RawAnimation.begin().thenPlay("animation.void_dragon.beam_right");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final ServerBossEvent bossBar = new ServerBossEvent(
            UUID.randomUUID(), Component.literal("Void Dragon"), BossEvent.BossBarColor.PURPLE, BossEvent.BossBarOverlay.PROGRESS);

    public VoidDragon(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.moveControl = new FlyingMoveControl(this, 10, false);
        this.xpReward = 500;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 400)
                .add(Attributes.ATTACK_DAMAGE, 15)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FLYING_SPEED, 0.6)
                .add(Attributes.FOLLOW_RANGE, 64)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        FlyingPathNavigation nav = new FlyingPathNavigation(this, level);
        nav.setCanOpenDoors(false);
        return nav;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.2, true));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomFlyingGoal(this, 1.0));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 32f));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    // ---------- Animations ----------
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        // Controller 1: the looping movement animation (5 = blend ticks between animations)
        controllers.add(new AnimationController<>("movement", 5,
                state -> state.setAndContinue(FLY)));

        // Controller 2: one-shot attacks, started from server code with triggerAnim(...)
        controllers.add(new AnimationController<>("attack", 0, state -> PlayState.STOP)
                .triggerableAnim("swipe_left", SWIPE_L)
                .triggerableAnim("swipe_right", SWIPE_R)
                .triggerableAnim("stomp", STOMP)
                .triggerableAnim("tail_slam", TAIL_SLAM)
                .triggerableAnim("beam_center", BEAM_C)
                .triggerableAnim("beam_left", BEAM_L)
                .triggerableAnim("beam_right", BEAM_R)
                .triggerableAnim("take_off", TAKE_OFF));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() { return cache; }

    // When the melee goal hits, play a random attack animation
    @Override
    public boolean doHurtTarget(ServerLevel level, Entity target) {
        String[] attacks = {"swipe_left", "swipe_right", "stomp", "tail_slam"};
        triggerAnim("attack", attacks[this.random.nextInt(attacks.length)]);
        return super.doHurtTarget(level, target);
    }

    // ---------- Boss bar ----------
    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        bossBar.setProgress(getHealth() / getMaxHealth());
    }
    @Override public void startSeenByPlayer(ServerPlayer p) { super.startSeenByPlayer(p); bossBar.addPlayer(p); }
    @Override public void stopSeenByPlayer(ServerPlayer p)  { super.stopSeenByPlayer(p);  bossBar.removePlayer(p); }

    @Override
    public boolean causeFallDamage(double d, float m, DamageSource s) { return false; }

    // Always drops the egg for its mount
    @Override
    protected void dropCustomDeathLoot(ServerLevel level, DamageSource source, boolean recentlyHit) {
        super.dropCustomDeathLoot(level, source, recentlyHit);
        this.spawnAtLocation(level, MountEggBlocks.VOID_EGG);
    }
}
