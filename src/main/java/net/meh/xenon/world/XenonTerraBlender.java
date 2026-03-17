package net.meh.xenon.world;

import terrablender.api.Regions;
import terrablender.api.TerraBlenderApi;

public class XenonTerraBlender implements TerraBlenderApi {

    @Override
    public void onTerraBlenderInitialized() {
        Regions.register(new XenonOverworldRegion());
    }
}