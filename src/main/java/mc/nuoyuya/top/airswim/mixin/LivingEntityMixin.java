package mc.nuoyuya.top.airswim.mixin;

import mc.nuoyuya.top.airswim.AirswimConfig;
import mc.nuoyuya.top.airswim.AirSwimHandler;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {

    @Inject(method = "tick", at = @At("TAIL"))
    private void onTick(CallbackInfo ci) {
        if ((Object) this instanceof PlayerEntity player) {
            AirSwimHandler.handleAirSwim(player);
        }
    }
}