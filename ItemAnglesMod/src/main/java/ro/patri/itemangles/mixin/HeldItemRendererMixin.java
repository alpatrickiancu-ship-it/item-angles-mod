package ro.patri.itemangles.mixin;

import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ro.patri.itemangles.ItemAnglesClient;
import ro.patri.itemangles.TransformSettings;

@Mixin(HeldItemRenderer.class)
public abstract class HeldItemRendererMixin {
    @Inject(method = "renderFirstPersonItem", at = @At("HEAD"))
    private void itemangles$pushTransform(AbstractClientPlayerEntity player, float tickDelta, float pitch, Hand hand,
                                          float swingProgress, ItemStack item, float equipProgress, MatrixStack matrices,
                                          VertexConsumerProvider vertexConsumers, int light, CallbackInfo ci) {
        TransformSettings settings = ItemAnglesClient.settingsForOffHand(hand == Hand.OFF_HAND);
        matrices.push();
        matrices.translate(settings.translateX, settings.translateY, settings.translateZ);
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(settings.rotateX));
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(settings.rotateY));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(settings.rotateZ));
        matrices.scale(settings.scale, settings.scale, settings.scale);
    }

    @Inject(method = "renderFirstPersonItem", at = @At("TAIL"))
    private void itemangles$popTransform(AbstractClientPlayerEntity player, float tickDelta, float pitch, Hand hand,
                                         float swingProgress, ItemStack item, float equipProgress, MatrixStack matrices,
                                         VertexConsumerProvider vertexConsumers, int light, CallbackInfo ci) {
        matrices.pop();
    }
}
