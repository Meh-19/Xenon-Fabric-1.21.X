package net.meh.xenon.mixin;

import net.meh.xenon.entity.custom.GrizzlyBearEntity;
import net.minecraft.entity.ai.goal.FleeEntityGoal;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.EvokerEntity;
import net.minecraft.entity.mob.PillagerEntity;
import net.minecraft.entity.mob.VindicatorEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({PillagerEntity.class, VindicatorEntity.class, EvokerEntity.class})
public abstract class IllagerFleeGrizzlyMixin {

    @Inject(method = "initGoals", at = @At("TAIL"))
    private void xenon$addBearFleeGoal(CallbackInfo ci) {
        HostileEntity self = (HostileEntity)(Object) this;
        ((MobEntityAccessor) self).getGoalSelector().add(3, new FleeEntityGoal<>(
                self,
                GrizzlyBearEntity.class,
                bear -> bear instanceof GrizzlyBearEntity b && b.isRoaring(),
                12.0F, 1.0, 1.5,
                bear -> bear instanceof GrizzlyBearEntity b && b.isRoaring()
        ));
    }
}