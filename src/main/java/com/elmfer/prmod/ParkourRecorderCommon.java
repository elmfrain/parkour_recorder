package com.elmfer.prmod;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ParkourRecorderCommon {
    // This logger is used to write text to the console and the log file.
    // It is considered best practice to use your mod id as the logger's name.
    // That way, it's clear which mod wrote info, warnings, and errors.
    public static final Logger LOGGER = LoggerFactory.getLogger("prmod");
    public static final String VERSION = /*$ mod_version*/ "0.1.0";
    public static final String MINECRAFT = /*$ minecraft*/ "26.4.1";

    public static void init() {
        LOGGER.info("Hello Parkour Recorder!");
    }
}
