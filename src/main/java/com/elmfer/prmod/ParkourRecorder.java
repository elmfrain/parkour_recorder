package com.elmfer.prmod;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.minecraft.resources.Identifier;

public class ParkourRecorder {
    public static final String MOD_NAME = "Parkour Recorder";
    public static final String MOD_ID = "prmod";
    
    // This logger is used to write text to the console and the log file.
    // It is considered best practice to use your mod id as the logger's name.
    // That way, it's clear which mod wrote info, warnings, and errors.
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);
    public static final String VERSION = /*$ mod_version*/"2.0.0";

    public static void init() {
        KeyMappings.get().registerKeymaps();
    }
    
    public static Identifier id(String resourcePath) {
        return Identifier.fromNamespaceAndPath(MOD_ID, resourcePath);
    }
}
