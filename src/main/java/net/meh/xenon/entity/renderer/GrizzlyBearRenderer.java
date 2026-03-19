package net.meh.xenon.entity.renderer;

import net.meh.xenon.Xenon;
import net.meh.xenon.entity.custom.GrizzlyBearEntity;
import net.meh.xenon.entity.model.GrizzlyBearModel;
import net.meh.xenon.entity.renderer.layer.GrizzlyBearItemLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

/**
 * Animated honey texture matching your .png.mcmeta:
 *   {"animation":{"interpolate":false,"frametime":3,"frames":[{"index":0,"time":10},1,2,3,4]}}
 *
 * Frame schedule:
 *   Frame 0 → 10 ticks
 *   Frame 1 → 3 ticks
 *   Frame 2 → 3 ticks
 *   Frame 3 → 3 ticks
 *   Frame 4 → 3 ticks
 *   Total cycle: 22 ticks
 *
 * Split your grizzly_bear_honey.png into 5 separate files:
 *   textures/entity/grizzly_bear_honey_0.png
 *   textures/entity/grizzly_bear_honey_1.png
 *   textures/entity/grizzly_bear_honey_2.png
 *   textures/entity/grizzly_bear_honey_3.png
 *   textures/entity/grizzly_bear_honey_4.png
 *
 * Each file should be a single frame (same dimensions as grizzly_bear.png).
 * You can delete the original stacked grizzly_bear_honey.png and its .mcmeta.
 */
public class GrizzlyBearRenderer extends GeoEntityRenderer<GrizzlyBearEntity> {

    private static final Identifier TEXTURE_DEFAULT =
            Identifier.of(Xenon.MOD_ID, "textures/entity/grizzly_bear.png");

    // ── 5 frame textures ──
    private static final int FRAME_COUNT = 5;
    private static final Identifier[] HONEY_FRAMES = new Identifier[FRAME_COUNT];
    static {
        for (int i = 0; i < FRAME_COUNT; i++) {
            HONEY_FRAMES[i] = Identifier.of(Xenon.MOD_ID,
                    "textures/entity/grizzly_bear_honey_" + i + ".png");
        }
    }

    // ── Frame schedule matching mcmeta exactly ──
    // Each entry = which frame index to show for that tick in the cycle.
    // Frame 0 for 10 ticks, frame 1 for 3, frame 2 for 3, frame 3 for 3, frame 4 for 3
    // Total = 22 ticks per cycle.
    private static final int[] FRAME_SCHEDULE;
    private static final int CYCLE_LENGTH;
    static {
        int[][] timing = {
                {0, 10},  // frame 0, 10 ticks
                {1, 3},   // frame 1, 3 ticks
                {2, 3},   // frame 2, 3 ticks
                {3, 3},   // frame 3, 3 ticks
                {4, 3},   // frame 4, 3 ticks
        };

        int total = 0;
        for (int[] entry : timing) total += entry[1];
        CYCLE_LENGTH = total;

        FRAME_SCHEDULE = new int[CYCLE_LENGTH];
        int idx = 0;
        for (int[] entry : timing) {
            int frameIndex = entry[0];
            int duration = entry[1];
            for (int t = 0; t < duration; t++) {
                FRAME_SCHEDULE[idx++] = frameIndex;
            }
        }
    }

    public GrizzlyBearRenderer(EntityRendererFactory.Context ctx) {
        super(ctx, new GrizzlyBearModel());
        this.shadowRadius = 0.7F;
        addRenderLayer(new GrizzlyBearItemLayer(this));
    }

    @Override
    public Identifier getTextureLocation(GrizzlyBearEntity entity) {
        if (!entity.isHoneyDistracted()) {
            return TEXTURE_DEFAULT;
        }

        // Look up which frame to show based on world time
        long tick = entity.getWorld().getTime();
        int tickInCycle = (int)(tick % CYCLE_LENGTH);
        int frameIndex = FRAME_SCHEDULE[tickInCycle];
        return HONEY_FRAMES[frameIndex];
    }

    @Override
    public void render(GrizzlyBearEntity entity, float entityYaw, float partialTick,
                       MatrixStack poseStack, VertexConsumerProvider bufferSource, int packedLight) {

        if (entity.isBaby()) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
            this.getGeoModel().getBone("head").ifPresent(bone -> {
                bone.setScaleX(1.6F);
                bone.setScaleY(1.6F);
                bone.setScaleZ(1.6F);
            });
        }

        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }
}