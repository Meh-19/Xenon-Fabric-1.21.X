package net.meh.xenon.entity.renderer;

import net.meh.xenon.entity.custom.TurkeyEntity;
import net.meh.xenon.entity.model.TurkeyModel;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class TurkeyRenderer extends GeoEntityRenderer<TurkeyEntity> {

    public TurkeyRenderer(EntityRendererFactory.Context ctx) {
        super(ctx, new TurkeyModel());
        this.shadowRadius = 0.3F;
    }

    @Override
    public void render(TurkeyEntity entity, float entityYaw, float partialTick,
                       MatrixStack poseStack, VertexConsumerProvider bufferSource, int packedLight) {

        if (entity.isBaby()) {
            // Shrink the whole model to half size
            poseStack.scale(0.6F, 0.6F, 0.6F);

            this.getGeoModel().getBone("head").ifPresent(bone -> {
                bone.setScaleX(1.5F);
                bone.setScaleY(1.5F);
                bone.setScaleZ(1.5F);
            });
        }

        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }
}