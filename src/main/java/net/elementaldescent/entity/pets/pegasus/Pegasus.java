package net.elementaldescent.entity.pets.pegasus;

import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.util.GeckoLibUtil;
import net.elementaldescent.entity.pets.FlyingMount;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.level.Level;

/// Rideable pegasus. Taming, saddling and flying controls are in FlyingMount.
public class Pegasus extends FlyingMount {
    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("animation.pegasus.idle");
    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("animation.pegasus.walk");
    private static final RawAnimation RUN  = RawAnimation.begin().thenLoop("animation.pegasus.run");
    private static final RawAnimation FLY  = RawAnimation.begin().thenLoop("animation.pegasus.fly");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public Pegasus(EntityType<? extends AbstractHorse> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createMountAttributes(40, 0.32, 0.07);
    }

    // ---------- Animations ----------
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>("movement", 5, state -> {
            if (!this.onGround()) return state.setAndContinue(FLY);
            if (state.isMoving()) return state.setAndContinue(this.getDeltaMovement().horizontalDistanceSqr() > 0.03 ? RUN : WALK);
            return state.setAndContinue(IDLE);
        }));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() { return cache; }
}
