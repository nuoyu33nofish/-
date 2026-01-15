package mc.nuoyuya.top.airswim.mixin;

import mc.nuoyuya.top.airswim.AirswimConfig;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public class PlayerEntityMixin {

    @Inject(method = "isSwimming", at = @At("HEAD"), cancellable = true)
    private void onIsSwimming(CallbackInfoReturnable<Boolean> cir) {
        if (AirswimConfig.isSwimming()) {
            cir.setReturnValue(true);
            cir.cancel();
        }
    }

    // 移除 getPose 方法，因为它在 Entity 类中
}