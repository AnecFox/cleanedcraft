package com.anecfox.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.frog.Frog;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static com.anecfox.GenderUtilities.TAG_MALE;

@Mixin(Frog.class)
public abstract class FrogBreedMixin {

    @Inject(method = "spawnChildFromBreeding", at = @At("HEAD"), cancellable = true)
    private void onlyFemaleLaysEggs(ServerLevel level, Animal partner, CallbackInfo ci) {
        var frog = (Frog) (Object) this;

        if (!(partner instanceof Frog partnerFrog)) {
            ci.cancel();
            return;
        }

        if (frog.entityTags().contains(TAG_MALE)) {
            partnerFrog.spawnChildFromBreeding(level, frog);
            ci.cancel();
        }
    }
}
