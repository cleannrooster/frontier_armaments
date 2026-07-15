package com.cleannrooster.frontierarmaments.mixin.client;

import com.cleannrooster.frontierarmaments.item.FrontierFirearmItem;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/// Makes a charged firearm hold with the crossbow arm pose, so the player visibly aims it.
///
/// 1.21.1: the player renderer is `PlayerRenderer` (the 1.21.9 `AvatarRenderer`/`Avatar` split does not
/// exist), and `getArmPose(AbstractClientPlayer, InteractionHand)` is a private static that takes only
/// the player + hand (the held stack is resolved inside).
@Mixin(PlayerRenderer.class)
public abstract class PlayerRendererMixin {
    @Inject(
            method = "getArmPose(Lnet/minecraft/client/player/AbstractClientPlayer;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/client/model/HumanoidModel$ArmPose;",
            at = @At("HEAD"),
            cancellable = true
    )
    private static void frontierArmaments$getFirearmArmPose(
            final AbstractClientPlayer player, final InteractionHand hand,
            CallbackInfoReturnable<HumanoidModel.ArmPose> cir
    ) {
        ItemStack stack = player.getItemInHand(hand);

        if (stack.getItem() instanceof FrontierFirearmItem
                && CrossbowItem.isCharged(stack)) {
            cir.setReturnValue(HumanoidModel.ArmPose.CROSSBOW_HOLD);
        }
    }
}
