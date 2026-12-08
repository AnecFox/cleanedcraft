package com.anecfox.mixin;

import net.minecraft.world.entity.monster.piglin.AbstractPiglin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractPiglin.class)
public class AbstractPiglinImmuneMixin {

    @Inject(method = "isImmuneToZombification", at = @At("RETURN"), cancellable = true)
    private void setImmuneToZombification(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(true);
    }
}
