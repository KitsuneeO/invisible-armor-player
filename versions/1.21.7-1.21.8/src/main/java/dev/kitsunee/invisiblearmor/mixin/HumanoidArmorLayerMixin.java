package dev.kitsunee.invisiblearmor.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kitsunee.invisiblearmor.InvisibleArmorPlayerClient;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.entity.state.PlayerRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Skips the armor layer for the local player while Invisible Armor Player is enabled.
 * Other players, armor stands, mobs and every server-side effect stay untouched.
 *
 * <p>1.21.2 - 1.21.8 layout: armor layers receive a HumanoidRenderState; players use
 * {@code PlayerRenderState}.</p>
 */
@Mixin(HumanoidArmorLayer.class)
public abstract class HumanoidArmorLayerMixin {
    @Inject(
            method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/client/renderer/entity/state/HumanoidRenderState;FF)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void invisiblearmorplayer$hideLocalPlayerArmor(
            PoseStack poseStack,
            MultiBufferSource bufferSource,
            int packedLight,
            HumanoidRenderState state,
            float limbSwing,
            float limbSwingAmount,
            CallbackInfo ci
    ) {
        if (state instanceof PlayerRenderState playerState
                && InvisibleArmorPlayerClient.shouldHideArmor(playerState.id)) {
            ci.cancel();
        }
    }
}
