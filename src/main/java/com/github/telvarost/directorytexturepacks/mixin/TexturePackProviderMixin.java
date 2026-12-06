package com.github.telvarost.directorytexturepacks.mixin;

import com.github.telvarost.directorytexturepacks.DirectoryTexturePack;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resource.pack.TexturePack;
import net.minecraft.client.resource.pack.ZippedTexturePack;
import net.modificationstation.stationapi.api.resource.ResourceType;
import net.modificationstation.stationapi.impl.resource.*;
import net.modificationstation.stationapi.mixin.resourceloader.client.ZipTexturePackAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Consumer;

@Mixin(TexturePackProvider.class)
public abstract class TexturePackProviderMixin implements ResourcePackProvider {

    @Inject(
            method = "register",
            at = @At("HEAD"),
            cancellable = true
    )
    public void register(Consumer<ResourcePackProfile> profileAdder, CallbackInfo ci) {
        //noinspection deprecation
        TexturePack texturePack = ((Minecraft) FabricLoader.getInstance().getGameInstance()).texturePacks.selected;
        if (texturePack instanceof ZippedTexturePack zipTexturePack) {
            String fileName = ((ZipTexturePackAccessor) zipTexturePack).getZip().getName();
            ResourcePackProfile resourcePackProfile = ResourcePackProfile.create(
                    "file/" + fileName,
                    /*Text.literal(string)*/fileName,
                    true,
                    name -> new ZippedTexturePackResourcePack(zipTexturePack, false),
                    ResourceType.CLIENT_RESOURCES,
                    ResourcePackProfile.InsertionPosition.TOP,
                    ResourcePackSource.NONE
            );
            if (resourcePackProfile != null) profileAdder.accept(resourcePackProfile);
        } else if (texturePack instanceof DirectoryTexturePack directoryTexturePack) {
            String fileName = directoryTexturePack.file.getName();
            ResourcePackProfile resourcePackProfile = ResourcePackProfile.create(
                    "file/" + fileName,
                    /*Text.literal(string)*/fileName,
                    true,
                    name -> new DirectoryResourcePack(directoryTexturePack.file.getName(), directoryTexturePack.file.toPath(), false),
                    ResourceType.CLIENT_RESOURCES,
                    ResourcePackProfile.InsertionPosition.TOP,
                    ResourcePackSource.NONE
            );
            if (resourcePackProfile != null) profileAdder.accept(resourcePackProfile);
        }
        ci.cancel();
    }
}
