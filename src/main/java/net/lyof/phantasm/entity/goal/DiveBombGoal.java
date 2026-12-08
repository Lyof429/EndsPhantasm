package net.lyof.phantasm.entity.goal;

import net.lyof.phantasm.entity.custom.CrystieEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class DiveBombGoal extends Goal {
    public CrystieEntity self;

    public DiveBombGoal(CrystieEntity entity) {
        this.self = entity;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    @Override
    public boolean canContinueToUse() {
        return /*self.getMoveControl().isMoving() && */self.getTarget() != null && self.getTarget().isAlive();
    }

    @Override
    public boolean canUse() {
        return self.getTarget() != null && !self.getMoveControl().hasWanted();
    }

    @Override
    public void start() {
        LivingEntity livingentity = self.getTarget();
        Vec3 vec3d = livingentity.getEyePosition();
        self.getMoveControl().setWantedPosition(vec3d.x, vec3d.y, vec3d.z, 2);
    }

    @Override
    public void tick() {
        LivingEntity livingentity = self.getTarget();
        if (self.getBoundingBox().intersects(livingentity.getBoundingBox())) {
            self.doHurtTarget(livingentity);
        } else {
            double d0 = self.distanceTo(livingentity);
            if (d0 < 32) {
                Vec3 vec3d = livingentity.getEyePosition();
                self.getMoveControl().setWantedPosition(vec3d.x, vec3d.y, vec3d.z, 2);
            }
        }
    }
}
