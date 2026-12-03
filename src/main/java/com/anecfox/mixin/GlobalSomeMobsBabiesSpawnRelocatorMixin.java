package com.anecfox.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.animal.sniffer.Sniffer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Set;

import static com.anecfox.GenderUtilities.TAG_FEMALE;

@Mixin(ServerLevel.class)
public class GlobalSomeMobsBabiesSpawnRelocatorMixin {

    @Unique
    private static final Set<EntityType<?>> AGEABLE_MOBS_FOR_THIS = Set.of(
            EntityTypes.VILLAGER,
            EntityTypes.CAMEL,
            EntityTypes.HOGLIN
    );

    @Inject(method = "addEntity", at = @At("HEAD"))
    private void relocateBabiesToMotherOnSpawn(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        ServerLevel level = (ServerLevel) (Object) this;

        if (entity instanceof AgeableMob baby && baby.isBaby()
                && AGEABLE_MOBS_FOR_THIS.contains(baby.getType())) {
            var searchArea = baby.getBoundingBox().inflate(4.0D);
            Class<? extends AgeableMob> type = baby.getClass();

            level.getEntitiesOfClass(type, searchArea).stream()
                    .filter(parent -> !parent.isBaby() && parent.entityTags().contains(TAG_FEMALE))
                    .findFirst()
                    .ifPresent(parent -> {
                        baby.setPos(parent.getX(), parent.getY(), parent.getZ());
                        baby.setYRot(parent.getYRot());
                        baby.setXRot(parent.getXRot());
                    });
        } else if (entity instanceof ItemEntity itemEntity) {
            if (itemEntity.getItem().is(Items.SNIFFER_EGG)) {
                level.getEntitiesOfClass(Sniffer.class, itemEntity.getBoundingBox().inflate(4.0D)).stream()
                        .filter(parent -> !parent.isBaby() && parent.entityTags().contains(TAG_FEMALE))
                        .findFirst()
                        .ifPresent(parent -> {
                            itemEntity.setPos(parent.getX(), parent.getY(), parent.getZ());
                            itemEntity.setDeltaMovement(0, itemEntity.getDeltaMovement().y, 0);
                        });
            }
        }
    }
}
