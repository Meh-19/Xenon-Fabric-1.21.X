package net.meh.xenon.entity.renderer.layer;

import net.meh.xenon.entity.custom.GrizzlyBearEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.RotationAxis;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

/**
 * Renders honeycomb or salmon in the bear's bottom_jaw bone.
 *
 * The poseStack is already transformed to the bone's world-space position
 * when renderForBone is called. We only need to offset relative to the pivot.
 *
 * bottom_jaw pivot in Blockbench: (-4, 13, -33)
 * The jaw hinge is near the back of the mouth, so items need to be pushed
 * forward (negative Z in model space).
 */
public class GrizzlyBearItemLayer extends GeoRenderLayer<GrizzlyBearEntity> {

    private static final String BONE_NAME = "bottom_jaw";

    public GrizzlyBearItemLayer(GeoRenderer<GrizzlyBearEntity> renderer) {
        super(renderer);
    }

    @Override
    public void renderForBone(MatrixStack poseStack, GrizzlyBearEntity entity, GeoBone bone,
                              net.minecraft.client.render.RenderLayer renderType,
                              VertexConsumerProvider bufferSource,
                              net.minecraft.client.render.VertexConsumer buffer,
                              float partialTick, int packedLight, int packedOverlay) {

        if (!BONE_NAME.equals(bone.getName())) return;

        int itemType = entity.getMouthItemType();
        if (itemType == GrizzlyBearEntity.MOUTH_NONE) return;

        ItemStack stack = switch (itemType) {
            case GrizzlyBearEntity.MOUTH_HONEYCOMB -> new ItemStack(Items.HONEYCOMB);
            case GrizzlyBearEntity.MOUTH_SALMON    -> new ItemStack(Items.SALMON);
            default -> ItemStack.EMPTY;
        };
        if (stack.isEmpty()) return;

        poseStack.push();

        // ── Position relative to bottom_jaw bone pivot ──
        // GeckoLib bone space: Y is up, Z is forward (out of mouth)
        // Translate values are in block units (divide Blockbench pixels by 16)
        //
        // Tweak these if the item is in the wrong spot:
        //   First value:  + moves right, - moves left
        //   Second value: + moves up,    - moves down
        //   Third value:  + moves back,  - moves forward (out of mouth)
        poseStack.translate(0.0, 0.828125F, -2);

        // Lay the item flat so it sticks out horizontally
        poseStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90));
        poseStack.scale(1.0F, 1.0F, 1.0F);

        MinecraftClient.getInstance().getItemRenderer().renderItem(
                stack, ModelTransformationMode.GROUND,
                packedLight, OverlayTexture.DEFAULT_UV,
                poseStack, bufferSource, entity.getWorld(), entity.getId());

        poseStack.pop();
    }
}