package net.meh.xenon.entity.model;

import net.meh.xenon.Xenon;
import net.meh.xenon.entity.custom.TurkeyEntity;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class TurkeyModel extends DefaultedEntityGeoModel<TurkeyEntity> {

    // DefaultedEntityGeoModel automatically resolves:
    //   geo:      assets/xenon/geo/entity/turkey.geo.json
    //   texture:  assets/xenon/textures/entity/turkey.png
    //   anims:    assets/xenon/animations/entity/turkey.animation.json

    public TurkeyModel() {
        super(Identifier.of(Xenon.MOD_ID, "turkey"));
    }
}