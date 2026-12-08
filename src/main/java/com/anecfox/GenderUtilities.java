package com.anecfox;

import net.minecraft.world.entity.AgeableMob;

public class GenderUtilities {

    public static final String TAG_MALE = "male";
    public static final String TAG_FEMALE = "female";

    public static String getRandomGenderForMob(AgeableMob mob) {
        return mob.getRandom().nextBoolean() ? TAG_MALE : TAG_FEMALE;
    }

    public static boolean containsGenderTag(String entityTags) {
        return entityTags.contains(TAG_MALE) || entityTags.contains(TAG_FEMALE);
    }
}
