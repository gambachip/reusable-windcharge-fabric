package com.example.mixin;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.WindChargeItem;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WindChargeItem.class)
public class WindChargeItemMixin {

    @Inject(method = "use", at = @At("RETURN"), cancellable = true)
    private void makeReusable(World world, PlayerEntity user, Hand hand, CallbackInfoReturnable<TypedActionResult<ItemStack>> cir) {
        TypedActionResult<ItemStack> result = cir.getReturnValue();
        if (result.getResult().isAccepted()) {
            ItemStack stack = user.getStackInHand(hand);
            cir.setReturnValue(TypedActionResult.success(stack, world.isClient()));
        }
    }
}
