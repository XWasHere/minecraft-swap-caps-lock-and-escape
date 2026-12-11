package org.xutils.capslock.mixin;

import net.minecraft.client.Options;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.client.gui.screens.options.controls.ControlsScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.xutils.capslock.Mod;

import java.util.List;

@Mixin(ControlsScreen.class)
abstract class ControlsScreenMixin extends OptionsSubScreen {
    public ControlsScreenMixin(Screen lastScreen, Options options, Component title) {
        super(lastScreen, options, title);
    }

    @Inject(method = "addOptions", at = @At("TAIL"))
    private void addEnableToggle(CallbackInfo ci) {
        if (this.list == null)
            return;

        this.list.addSmall(List.of(Button.builder(message(), (button) -> {
            Mod.setEnabled(!Mod.enabled);
            button.setMessage(message());
        }).build()));
    }

    private Component message() {
        return Component.literal(Mod.enabled ? "Swap CL and ESC: ON" : "Swap CL and ESC: OFF");
    }
}
