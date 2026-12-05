package com.github.telvarost.directorytexturepacks.mixin;

import com.github.telvarost.directorytexturepacks.DirectoryTexturePack;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resource.pack.TexturePack;
import net.minecraft.client.resource.pack.TexturePacks;
import net.minecraft.client.resource.pack.ZippedTexturePack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Environment(EnvType.CLIENT)
@Mixin(TexturePacks.class)
public abstract class TexturePacksMixin {

	@Shadow
	private Minecraft minecraft;

	@Shadow
	public TexturePack selected;

	@Shadow
	private TexturePack defaultPack;

	@Shadow
	private File dir;

	@Shadow
	private Map availablePacksByKey;

	@Shadow
	private String selectedName;

	@Shadow
	private List availablePacks;

	public TexturePacksMixin(Minecraft minecraft, File gameDir) {
		/* Boilerplate */
	}

	@Inject(
			method = "reload",
			at = @At("HEAD"),
			cancellable = true
	)
	public void directoryTexturePacks_reload(CallbackInfo ci)  {
		ArrayList var1 = new ArrayList();
		this.selected = null;
		var1.add(this.defaultPack);
		if (this.dir.exists() && this.dir.isDirectory()) {
			File[] var2 = this.dir.listFiles();

			for(File var6 : var2) {


				if (var6.isFile() && var6.getName().toLowerCase().endsWith(".zip")) {
					String var7 = var6.getName() + ":" + var6.length() + ":" + var6.lastModified();

					try {
						if (!this.availablePacksByKey.containsKey(var7)) {
							ZippedTexturePack zippedTexturePack = new ZippedTexturePack(var6);
							zippedTexturePack.key = var7;
							this.availablePacksByKey.put(var7, zippedTexturePack);
							((TexturePack)zippedTexturePack).load(this.minecraft);
						}

						TexturePack var12 = (TexturePack)this.availablePacksByKey.get(var7);
						if (var12.name.equals(this.selectedName)) {
							this.selected = var12;
						}

						var1.add(var12);
					} catch (Exception var9) {
						var9.printStackTrace();
					}
				}
				// This is the only new code I am actually adding rn
				else if (var6.isDirectory()) {
					File packIcon = new File(var6, "pack.png");

					if (packIcon.exists()) {
						String var7 = var6.getName() + ":" + var6.length() + ":" + var6.lastModified();

						try {
							if (!this.availablePacksByKey.containsKey(var7)) {
								DirectoryTexturePack unzippedTexturePack = new DirectoryTexturePack(var6);
								unzippedTexturePack.key = var7;
								this.availablePacksByKey.put(var7, unzippedTexturePack);
								((TexturePack)unzippedTexturePack).load(this.minecraft);
							}

							TexturePack var12 = (TexturePack)this.availablePacksByKey.get(var7);
							if (var12.name.equals(this.selectedName)) {
								this.selected = var12;
							}

							var1.add(var12);
						} catch (Exception var9) {
							var9.printStackTrace();
						}
					}
				}
			}
		}

		if (this.selected == null) {
			this.selected = this.defaultPack;
		}

		this.availablePacks.removeAll(var1);

		for(Object var11 : this.availablePacks) {
			TexturePack texturePack = (TexturePack)var11;
			texturePack.unload(this.minecraft);
			this.availablePacksByKey.remove(texturePack.key);
		}

		this.availablePacks = var1;
		ci.cancel();
	}

//	@WrapOperation(
//			method = "reload",
//			at = @At(
//					value = "INVOKE",
//					target = "Ljava/io/File;isFile()Z"
//			),
//			locals = LocalCapture.CAPTURE_FAILHARD
//	)
//	public boolean directoryTexturePacks_reload(File instance, Operation<Boolean> original)  {
//		boolean isFile = original.call(instance);
//
//		if (!isFile) {
//			File packIcon = new File(instance, "pack.png");
//
//			if (packIcon.exists()) {
//				String var7 = instance.getName() + ":" + instance.length() + ":" + instance.lastModified();
//
//				try {
//					if (!this.availablePacksByKey.containsKey(var7)) {
//						UnzippedTexturePack unzippedTexturePack = new UnzippedTexturePack(instance);
//						unzippedTexturePack.key = var7;
//						this.availablePacksByKey.put(var7, unzippedTexturePack);
//						((TexturePack)unzippedTexturePack).load(this.minecraft);
//					}
//
//					TexturePack var12 = (TexturePack)this.availablePacksByKey.get(var7);
//					if (var12.name.equals(this.selectedName)) {
//						this.selected = var12;
//					}
//
//					var1.add(var12);
//				} catch (Exception var9) {
//					var9.printStackTrace();
//				}
//			}
//		}
//
//		return isFile;
//	}
}
