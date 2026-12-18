package net.elementaldescent.entity.pets.pheonix;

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

/// Rideable phoenix (fire immune, set in ElementalDescentEntities). Taming, saddling and flying controls are in FlyingMount.
public class Pheonix extends FlyingMount {
    private static final RawAnimation IDLE  = RawAnimation.begin().thenLoop("animation.phoenix.idle");
    private static final RawAnimation WALK  = RawAnimation.begin().thenLoop("animation.phoenix.walk");
    private static final RawAnimation FLY   = RawAnimation.begin().thenLoop("animation.phoenix.fly");
    private static final RawAnimation GLIDE = RawAnimation.begin().thenLoop("animation.phoenix.glide");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public Pheonix(EntityType<? extends AbstractHorse> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createMountAttributes(40, 0.3, 0.07);
    }

    // ---------- Animations ----------
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        // Walk/idle on the ground, glide while descending, flap otherwise
        controllers.add(new AnimationController<>("movement", 5, state -> {
            if (this.onGround()) return state.setAndContinue(state.isMoving() ? WALK : IDLE);
            return state.setAndContinue(this.getDeltaMovement().y < -0.02 ? GLIDE : FLY);
        }));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() { return cache; }
}
