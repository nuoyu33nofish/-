package mc.nuoyuya.top.airswim.mixin;

import mc.nuoyuya.top.airswim.AirswimConfig;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class NoGravityMixin {

    @Inject(method = "tick", at = @At("HEAD"))
    private void onTick(CallbackInfo ci) {
        if ((Object) this instanceof PlayerEntity player && AirswimConfig.isSwimming()) {
            // 在空中游泳时禁用重力
            player.setNoGravity(true);
        }
    }

    @Inject(method = "getPose", at = @At("HEAD"), cancellable = true)
    private void onGetPose(CallbackInfoReturnable<EntityPose> cir) {
        if ((Object) this instanceof PlayerEntity player && AirswimConfig.isSwimming()) {
            cir.setReturnValue(EntityPose.SWIMMING);
            cir.cancel();
        }
    }
}