package com.anecfox.mixin;

import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.wolf.Wolf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static com.anecfox.GenderUtilities.TAG_FEMALE;
import static com.anecfox.GenderUtilities.TAG_MALE;

@Mixin(Wolf.class)
public class WolfBreedMixin {

    @Inject(method = "canMate", at = @At("HEAD"), cancellable = true)
    private void checkAnimalTagCompatibility(Animal partner, CallbackInfoReturnable<Boolean> cir) {
        var thisWolf = (Wolf) (Object) this;

        boolean isThisWolfMale = thisWolf.entityTags().contains(TAG_MALE);
        boolean isThisWolfFemale = thisWolf.entityTags().contains(TAG_FEMALE);

        boolean isPartnerMale = partner.entityTags().contains(TAG_MALE);
        boolean isPartnerFemale = partner.entityTags().contains(TAG_FEMALE);

        if ((isThisWolfMale && isPartnerMale) || (isThisWolfFemale && isPartnerFemale)) {
            cir.setReturnValue(false);
        }
    }
}
