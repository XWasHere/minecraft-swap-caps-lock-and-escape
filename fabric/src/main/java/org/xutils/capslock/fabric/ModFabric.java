package org.xutils.capslock.fabric;

import net.fabricmc.api.ClientModInitializer;
import org.xutils.capslock.Mod;

public final class ModFabric implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Mod.init();
    }
}
