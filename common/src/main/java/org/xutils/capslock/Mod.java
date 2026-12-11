package org.xutils.capslock;

import net.minecraft.client.Minecraft;

import java.io.File;
import java.io.IOException;

public final class Mod {
    public static File configPath;
    public static boolean enabled;

    public static final String MOD_ID = "swap-caps-lock-and-escape";

    public static void init() {
        configPath = new File(Minecraft.getInstance().gameDirectory, "config/swap_caps_lock_and_escape_enabled");
        enabled = configPath.exists();
    }

    public static void setEnabled(boolean value) {
        enabled = value;

        // i am WAY too lazy to make a config file for this :broken_heart:
        try {
            if (enabled) {
                configPath.createNewFile();
            } else {
                configPath.delete();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
