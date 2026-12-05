package com.github.telvarost.directorytexturepacks.events;

import net.glasslauncher.mods.gcapi3.api.PreConfigSavedListener;
import net.glasslauncher.mods.gcapi3.impl.GlassYamlFile;
import net.mine_diver.unsafeevents.listener.EventListener;

@EventListener
public class ConfigListener implements PreConfigSavedListener {

    @Override
    public void onPreConfigSaved(int source, GlassYamlFile oldValues, GlassYamlFile newValues)
    {
//        if(FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT){
//            Minecraft minecraft = (Minecraft)FabricLoader.getInstance().getGameInstance();
//            if (null != minecraft) {
//                ConfigurationSection musicJsonObject = newValues.getConfigurationSection("MUSIC_CONFIG");
//                if (null != musicJsonObject) {
//                    Random rand = new Random();
//                    if (musicJsonObject.getBoolean("disableBackgroundMusic", false)) {
//                        SoundSystem soundSystem = ((SoundManagerAccessor)minecraft.soundManager).getSoundSystem();
//                        if (null != soundSystem && soundSystem.playing("BgMusic")) {
//                            soundSystem.stop("BgMusic");
//                        }
//                    } else {
//                        ((SoundManagerAccessor)minecraft.soundManager).setMusicCountdown( rand.nextInt(musicJsonObject.getInt("musicCoundownRandomIntervalMax", 12000))
//                                                                                        + musicJsonObject.getInt("musicCoundownRandomIntervalMin", 12000) );
//                    }
//                }
//            }
//        }
    }
}
