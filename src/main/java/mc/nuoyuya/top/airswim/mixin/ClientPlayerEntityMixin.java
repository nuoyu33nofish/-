package mc.nuoyuya.top.airswim.mixin;

import mc.nuoyuya.top.airswim.AirswimConfig;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class ClientPlayerEntityMixin {

    @Inject(method = "isSwimming", at = @At("HEAD"), cancellable = true)
    private void onIsSwimming(CallbackInfoReturnable<Boolean> cir) {
        if (AirswimConfig.isSwimming()) {
            cir.setReturnValue(true);
            cir.cancel();
        }
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void onTick(CallbackInfo ci) {
        if (AirswimConfig.isSwimming()) {
            Entity entity = (Entity) (Object) this;
            entity.setSwimming(true);
        }
    }
}