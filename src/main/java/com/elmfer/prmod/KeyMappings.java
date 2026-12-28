package com.elmfer.prmod;

import com.mojang.blaze3d.platform.InputConstants;

//? if fabric
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;

public class KeyMappings {
    public static final KeyMapping.Category MOD_KEYMAPPING_CATEGORY = KeyMapping.Category.register(ParkourRecorder.id("category"));

    private static KeyMappings singleton;

    public KeyMapping keyRecord;
    public KeyMapping keyPlay;
    public KeyMapping keyOverride;
    public KeyMapping keyShowMenu;
    
    private boolean registered = false;

    private KeyMappings() {
        createKeybinds();
    }

    public void registerKeymaps() {
        if(registered) {
            ParkourRecorder.LOGGER.warn("Keymappings are being registered more than once!");
            return;
        }
        
        //? if fabric
        registerKeymapsFabric();
        
        //? if forge
        //registerKeymapsForge();
        
        //? if neoforge
        //registerKeymapsNeoforge();
        
        registered = true;
    }

    public static KeyMappings get() {
        if (singleton == null)
            singleton = new KeyMappings();

        return singleton;
    }

    private void createKeybinds() {
        keyRecord = new KeyMapping("key.record", InputConstants.KEY_R, MOD_KEYMAPPING_CATEGORY);
        keyPlay = new KeyMapping("key.play", InputConstants.KEY_P, MOD_KEYMAPPING_CATEGORY);
        keyOverride = new KeyMapping("key.override", InputConstants.Type.MOUSE, InputConstants.MOUSE_BUTTON_4, MOD_KEYMAPPING_CATEGORY);
        keyShowMenu = new KeyMapping("key.mainMenu", InputConstants.KEY_M, MOD_KEYMAPPING_CATEGORY);
    }
    
    //? if fabric {
    private void registerKeymapsFabric() {
        KeyMappingHelper.registerKeyMapping(keyRecord);
        KeyMappingHelper.registerKeyMapping(keyPlay);
        KeyMappingHelper.registerKeyMapping(keyOverride);
        KeyMappingHelper.registerKeyMapping(keyShowMenu);
    }
    //?}
    
    //? if forge {
    /*private void registerKeymapsForge() {
        
    }
    *///?}
    
    //? if neoforge {
    /*private void registerKeymapsNeoforge() {
        
    }
    *///?}
}
