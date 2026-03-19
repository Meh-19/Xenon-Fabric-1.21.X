package net.meh.xenon.entity.model;

import net.meh.xenon.Xenon;
import net.meh.xenon.entity.custom.GrizzlyBearEntity;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class GrizzlyBearModel extends DefaultedEntityGeoModel<GrizzlyBearEntity> {

    public GrizzlyBearModel() {
        super(Identifier.of(Xenon.MOD_ID, "grizzly_bear"));
    }

    /**
     * Called AFTER GeckoLib processes animations — bone state set here sticks.
     *
     * IMPORTANT — face overlays in Blockbench:
     * getBone() only finds GROUPS (bones), not raw cubes.
     * Each face overlay MUST be a GROUP containing its cube:
     *   face_angry (group)
     *     └─ face_angry_cube (cube)
     *   face_passive (group)
     *     └─ face_passive_cube (cube)
     *   face_sleeping (group)
     *     └─ face_sleeping_cube (cube)
     *
     * In Blockbench: right-click each face cube → "Create Group",
     * name the group face_angry / face_passive / face_sleeping,
     * and drag the cube into that group. Parent all three groups to
     * the head bone. The cube names inside don't matter.
     */
    @Override
    public void setCustomAnimations(GrizzlyBearEntity entity, long instanceId,
                                    AnimationState<GrizzlyBearEntity> animState) {
        super.setCustomAnimations(entity, instanceId, animState);

        // ── Face overlay bone toggling ──
        // Using scale 0/1 instead of setHidden — more reliable across GeckoLib versions.
        // Each face overlay must be a GROUP (bone) in Blockbench, parented to head.
        int faceState = entity.getFaceState();

        GeoBone faceAngry = getAnimationProcessor().getBone("face_angry");
        GeoBone facePassive = getAnimationProcessor().getBone("face_passive");
        GeoBone faceSleeping = getAnimationProcessor().getBone("face_sleeping");

        if (faceAngry != null) {
            float s = (faceState == GrizzlyBearEntity.FACE_ANGRY) ? 1.0F : 0.0F;
            faceAngry.setScaleX(s);
            faceAngry.setScaleY(s);
            faceAngry.setScaleZ(s);
        }
        if (facePassive != null) {
            float s = (faceState == GrizzlyBearEntity.FACE_PASSIVE) ? 1.0F : 0.0F;
            facePassive.setScaleX(s);
            facePassive.setScaleY(s);
            facePassive.setScaleZ(s);
        }
        if (faceSleeping != null) {
            float s = (faceState == GrizzlyBearEntity.FACE_SLEEPING) ? 1.0F : 0.0F;
            faceSleeping.setScaleX(s);
            faceSleeping.setScaleY(s);
            faceSleeping.setScaleZ(s);
        }

        // ── Fishing: tilt head down to look into the water ──
        if (entity.isFishing() && !entity.isCarrying()) {
            GeoBone head = getAnimationProcessor().getBone("head");
            if (head != null) {
                head.setRotX(25.0F * ((float) Math.PI / 180F));
                head.setRotY(0);
            }
        }
    }
}