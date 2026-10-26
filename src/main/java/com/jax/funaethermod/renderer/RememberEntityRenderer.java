package com.jax.funaethermod.renderer;

import com.jax.funaethermod.FunAetherMod;
import com.jax.funaethermod.client.model.RememberEntityModel;
import com.jax.funaethermod.entity.RememberEntity;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class RememberEntityRenderer extends MobRenderer<RememberEntity, RememberEntityModel<RememberEntity>> {

    private static final ResourceLocation TEXTURE =
            new ResourceLocation(FunAetherMod.MODID, "textures/entity/remember_texture.png");

    public RememberEntityRenderer(EntityRendererProvider.Context context) {
        super(context,
                new RememberEntityModel<>(context.bakeLayer(RememberEntityModel.LAYER_LOCATION)),
                0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(RememberEntity entity) {
        return TEXTURE;
    }
}