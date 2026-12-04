package com.eabkystudios.atcrmod.entity.client.Necromancer;

import com.eabkystudios.atcrmod.entity.custom.NecromancerEntity;
import com.geckolib.renderer.GeoEntityRenderer;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.EntityType;

public class NecromancerRenderer<R extends EntityRenderState & GeoRenderState> extends GeoEntityRenderer<NecromancerEntity, R> {
    public NecromancerRenderer(EntityRendererProvider.Context context) {
        super(context, new NecromancerModel());
    }
}
