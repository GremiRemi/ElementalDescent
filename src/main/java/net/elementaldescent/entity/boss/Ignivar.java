package net.elementaldescent.entity.boss;

import net.minecraft.world.BossEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class Ignivar extends ElementalGuardian {

    public Ignivar(EntityType<? extends Ignivar> type, Level level) {
        super(type, level);
    }

    @Override
    protected BossEvent.BossBarColor barColor() {
        return BossEvent.BossBarColor.RED;
    }
}