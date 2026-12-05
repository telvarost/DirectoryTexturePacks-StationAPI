package com.github.telvarost.directorytexturepacks;

import java.awt.image.BufferedImage;
import java.io.*;
import javax.imageio.ImageIO;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resource.pack.TexturePack;
import org.lwjgl.opengl.GL11;

@Environment(EnvType.CLIENT)
public class DirectoryTexturePack extends TexturePack {
    private int iconId = -1;
    private BufferedImage icon;
    private File file;

    public DirectoryTexturePack(File file) {
        this.name = file.getName();
        this.file = file;
    }

    private String trim(String line) {
        if (line != null && line.length() > 34) {
            line = line.substring(0, 34);
        }

        return line;
    }

    public void load(Minecraft minecraft) {

        try {
            File packDescription = new File(this.file, "pack.txt");
            File packIcon = new File(this.file, "pack.png");

            if (packDescription.exists()) {
                try {
                    FileInputStream streamPackDescription = new FileInputStream(packDescription);
                    BufferedReader bufferedPackDescription = new BufferedReader(new InputStreamReader(streamPackDescription));
                    this.descriptionLine1 = this.trim(bufferedPackDescription.readLine());
                    this.descriptionLine2 = this.trim(bufferedPackDescription.readLine());
                    bufferedPackDescription.close();
                    streamPackDescription.close();
                } catch(Exception var20){
                }
            }

            if (packIcon.exists()) {
                try {
                    FileInputStream streamPackIcon = new FileInputStream(packIcon);
                    this.icon = ImageIO.read(streamPackIcon);
                    streamPackIcon.close();
                } catch (Exception var19) {
                }
            }

        } catch (Exception var21) {
            var21.printStackTrace();
        }
    }

    public void unload(Minecraft minecraft) {
        if (this.icon != null) {
            minecraft.textureManager.delete(this.iconId);
        }

        this.close();
    }

    public void bindIcon(Minecraft minecraft) {
        if (this.icon != null && this.iconId < 0) {
            this.iconId = minecraft.textureManager.load(this.icon);
        }

        if (this.icon != null) {
            minecraft.textureManager.bindTexture(this.iconId);
        } else {
            GL11.glBindTexture(3553, minecraft.textureManager.getTextureId("/gui/unknown_pack.png"));
        }

    }

    public void open() {
        /* Do nothing */
    }

    public void close() {
        /* Do nothing */
    }

    public InputStream getResource(String path) {
        try {
            File resourceFile = new File(this.file, path.substring(1));
            if (resourceFile.exists()) {
                FileInputStream streamResourceFile = new FileInputStream(resourceFile);
                return streamResourceFile;
            }
        } catch (Exception var3) {
        }

        return TexturePack.class.getResourceAsStream(path);
    }
}

