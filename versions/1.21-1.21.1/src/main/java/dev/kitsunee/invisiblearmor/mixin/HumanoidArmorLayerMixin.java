package dev.kitsunee.invisiblearmor.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kitsunee.invisiblearmor.InvisibleArmorPlayerClient;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Skips the armor layer for the local player while Invisible Armor Player is enabled.
 * Other players, armor stands, mobs and every server-side effect stay untouched.
 *
 * <p>1.21 - 1.21.1 layout: armor layers render an entity directly.</p>
 */
@Mixin(HumanoidArmorLayer.class)
public abstract class HumanoidArmorLayerMixin {
    @Inject(
            method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void invisiblearmorplayer$hideLocalPlayerArmor(
            PoseStack poseStack,
            MultiBufferSource bufferSource,
            int packedLight,
            LivingEntity entity,
            float limbSwing,
            float limbSwingAmount,
            float partialTick,
            float ageInTicks,
            float netHeadYaw,
            float headPitch,
            CallbackInfo ci
    ) {
        if (entity instanceof Player player
                && InvisibleArmorPlayerClient.shouldHideArmor(player.getId())) {
            ci.cancel();
        }
    }
}
