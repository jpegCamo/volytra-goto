package dev.volytragoto.mixin;

import com.mojang.blaze3d.platform.FramerateLimitTracker;
import com.mojang.blaze3d.platform.Window;
import dev.volytragoto.modules.VolytraGoto;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(FramerateLimitTracker.class)
public abstract class FramerateLimitTrackerMixin {
    @Redirect(method = "getThrottleReason", at = @At(value = "INVOKE",
        target = "Lcom/mojang/blaze3d/platform/Window;isIconified()Z"))
    private boolean volytragoto$limitWhenMinimized(Window window) {
        // Only hide minimisation from the frame limiter, not from rendering or SDL.
        return window.isIconified() && !VolytraGoto.keepMinimizedFrameRate();
    }
}
