package malilib.mixin.render;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.resources.Locale;

@Mixin(Locale.class)
public abstract class LocaleMixin
{
    @Shadow private boolean unicode;

    @Inject(method = "checkUnicode", at = @At("RETURN"))
    private void disableAutoUnicode(CallbackInfo ci)
    {
        this.unicode = false;
    }
}
