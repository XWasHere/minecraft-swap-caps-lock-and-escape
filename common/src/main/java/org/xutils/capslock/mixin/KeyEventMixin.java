package org.xutils.capslock.mixin;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.sdl.SDLKeycode;
import org.lwjgl.sdl.SDLScancode;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.xutils.capslock.Mod;

@Mixin(KeyEvent.class)
abstract class KeyEventMixin {
    @Mutable @Final @Shadow private @InputConstants.Value int key;
    @Mutable @Final @Shadow private int keycode;

    @Inject(method = "<init>", at = @At("TAIL"))
    private void transformKey(int key, int keycode, int modifiers, CallbackInfo ci) {
        if (Mod.enabled) {
            if (key == SDLScancode.SDL_SCANCODE_ESCAPE) {
                this.key = SDLScancode.SDL_SCANCODE_CAPSLOCK;
                this.keycode = SDLKeycode.SDLK_CAPSLOCK;
            } else if (key == SDLScancode.SDL_SCANCODE_CAPSLOCK) {
                this.key = SDLScancode.SDL_SCANCODE_ESCAPE;
                this.keycode = SDLKeycode.SDLK_ESCAPE;
            }
        }
    }
}
