package com.github.telvarost.directorytexturepacks.mixin;

import com.google.common.collect.Sets;
import net.modificationstation.stationapi.api.resource.ResourceType;
import net.modificationstation.stationapi.api.util.Namespace;
import net.modificationstation.stationapi.impl.resource.DirectoryResourcePack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

import static net.modificationstation.stationapi.api.StationAPI.LOGGER;

@Mixin(DirectoryResourcePack.class)
public class DirectoryResourcePackMixin {

    @Shadow
    @Final
    private Path root;

    @Inject(
            method = "getNamespaces",
            at = @At("HEAD"),
            cancellable = true
    )
    public void getNamespaces(ResourceType type, CallbackInfoReturnable<Set<Namespace>> cir) {
        HashSet<Namespace> set = Sets.newHashSet();
        Path path = this.root.resolve(type.getDirectory());
        set.add(Namespace.MINECRAFT);
        try (DirectoryStream<Path> directoryStream2 = Files.newDirectoryStream(path)){
            for (Path path2 : directoryStream2) {
                String string = path2.getFileName().toString();
                if (string.equals(string.toLowerCase(Locale.ROOT))) {
                    set.add(Namespace.of(string));
                    continue;
                }
                LOGGER.warn("Ignored non-lowercase namespace: {} in {}", string, this.root);
            }
        } catch (NoSuchFileException ignored) {
        } catch (IOException iOException) {
            LOGGER.error("Failed to list path {}", path, iOException);
        }
        cir.setReturnValue(set);
        cir.cancel();
    }
}
