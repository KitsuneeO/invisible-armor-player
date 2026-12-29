package dev.kitsunee.invisiblearmor.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kitsunee.invisiblearmor.InvisibleArmorPlayerClient;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Skips the armor layer for the local player while Invisible Armor Player is enabled.
 * Other players, armor stands, mobs and every server-side effect stay untouched.
 *
 * <p>1.21.9+ layout: armor layers submit render nodes and player render states are called
 * {@code AvatarRenderState}.</p>
 */
@Mixin(HumanoidArmorLayer.class)
public abstract class HumanoidArmorLayerMixin {
    @Inject(
            method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/HumanoidRenderState;FF)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void invisiblearmorplayer$hideLocalPlayerArmor(
            PoseStack poseStack,
            SubmitNodeCollector collector,
            int light,
            HumanoidRenderState state,
            float limbAngle,
            float limbDistance,
            CallbackInfo ci
    ) {
        if (state instanceof AvatarRenderState avatar
                && InvisibleArmorPlayerClient.shouldHideArmor(avatar.id)) {
            ci.cancel();
        }
    }
}
