package com.anecfox.mixin;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.*;

import static com.anecfox.BannedContent.BANNED_ITEMS;

@Mixin(CreativeModeTab.class)
public class CreativeMenuTransformerMixin {

    @Inject(method = "getDisplayItems", at = @At("RETURN"), cancellable = true)
    private void onGetDisplayItems(CallbackInfoReturnable<Collection<ItemStack>> cir) {
        Collection<ItemStack> originalItems = cir.getReturnValue();
        List<ItemStack> modifiedItems = new ArrayList<>(originalItems);

        modifiedItems.removeIf(stack -> {
            if (BANNED_ITEMS.contains(stack.getItem())) return true;
            if (!stack.is(Items.POTION)) return false;

            PotionContents potionContents = stack.get(DataComponents.POTION_CONTENTS);
            assert potionContents != null;
            return !potionContents.is(Potions.WATER);
        });
        cir.setReturnValue(modifiedItems);
    }
}
