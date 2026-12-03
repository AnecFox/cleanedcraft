package com.anecfox.mixin;

import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.npc.villager.Villager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static com.anecfox.GenderUtilities.TAG_FEMALE;
import static com.anecfox.GenderUtilities.TAG_MALE;

@Mixin(AgeableMob.class)
public class ScaleAgeableMobsByGenderMixin {

    @Unique
    private static final double MALE_ANIMAL_SCALE = 1.1D;

    @Unique
    private static final double FEMALE_VILLAGER_SCALE = 0.94D;

    @Inject(method = "aiStep", at = @At("HEAD"))
    private void scaleMobsAfterSpawn(CallbackInfo ci) {
        var ageableMob = (AgeableMob) (Object) this;

        if (ageableMob instanceof Animal animal) {
            AttributeInstance scaleAttribute = animal.getAttribute(Attributes.SCALE);

            if (scaleAttribute != null && animal.entityTags().contains(TAG_MALE)) {
                if (scaleAttribute.getBaseValue() != MALE_ANIMAL_SCALE) {
                    scaleAttribute.setBaseValue(MALE_ANIMAL_SCALE);
                }
            }
        } else if (ageableMob instanceof Villager villager) {
            AttributeInstance scaleAttribute = villager.getAttribute(Attributes.SCALE);

            if (scaleAttribute != null && villager.entityTags().contains(TAG_FEMALE)) {
                if (scaleAttribute.getBaseValue() != FEMALE_VILLAGER_SCALE) {
                    scaleAttribute.setBaseValue(FEMALE_VILLAGER_SCALE);
                }
            }
        }
    }
}
