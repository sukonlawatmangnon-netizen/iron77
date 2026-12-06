package com.herogolem.client.render;

import com.herogolem.entity.HeroGolemEntity;
import com.herogolem.registry.ModRegistry;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

/** Vanilla iron golem silhouette + normal iron golem speed, with our own two texture sets. */
public class HeroGolemRenderer extends MobRenderer<HeroGolemEntity, HeroGolemModel> {
    private static final ResourceLocation BASE = ModRegistry.loc("textures/entity/hero_golem.png");
    private static final ResourceLocation ASCENDED = ModRegistry.loc("textures/entity/hero_golem_ascended.png");

    public HeroGolemRenderer(EntityRendererProvider.Context context) {
        super(context, new HeroGolemModel(context.bakeLayer(ModelLayers.IRON_GOLEM)), 0.7F);
    }

    @Override
    public ResourceLocation getTextureLocation(HeroGolemEntity entity) {
        return entity.isAscended() ? ASCENDED : BASE;
    }
}
