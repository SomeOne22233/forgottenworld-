package com.forgottenworld.mod.entity;

import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.player.PlayerEntity;

import java.util.EnumSet;

public class WatcherStareGoal extends Goal {

    private final WatcherEntity watcher;
    private PlayerEntity target;
    private int stareTicks;

    public WatcherStareGoal(WatcherEntity watcher) {
        this.watcher = watcher;
        this.setControls(EnumSet.of(Control.MOVE, Control.LOOK));
    }

    @Override
    public boolean canStart() {
        target = watcher.getWorld().getClosestPlayer(watcher, 20);
        return target != null && watcher.squaredDistanceTo(target) > 9;
    }

    @Override
    public void start() {
        stareTicks = 0;
        watcher.getNavigation().stop();
    }

    @Override
    public void tick() {
        // Look at the player but freeze movement
        watcher.getLookControl().lookAt(target, 30.0f, 30.0f);
        stareTicks++;
    }

    @Override
    public boolean shouldContinue() {
        return target != null && watcher.squaredDistanceTo(target) > 9 && stareTicks < 40;
    }

    @Override
    public void stop() {
        target = null;
    }
}
