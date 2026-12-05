package com.github.telvarost.directorytexturepacks;

import net.glasslauncher.mods.gcapi3.api.*;

public class Config {

    @ConfigRoot(value = "config", visibleName = "DirectoryTexturePacks")
    public static ConfigFields config = new ConfigFields();

    public static class ConfigFields {

        @ConfigEntry(
                name = "Test Field (clientside)",
                description = "Does nothing"
        )
        public Boolean testField = false;
    }
}
