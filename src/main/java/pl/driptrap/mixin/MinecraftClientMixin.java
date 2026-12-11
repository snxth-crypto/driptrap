package pl.driptrap.mixin;

import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.driptrap.DripTrapClient;

@Mixin(MinecraftClient.class)
public class MinecraftClientMixin {
    // Blokuje zwykle prawe klikniecie, gdy mod przejmuje sterowanie
    @Inject(method = "doItemUse", at = @At("HEAD"), cancellable = true)
    private void driptrap$cancelUse(CallbackInfo ci) {
        if (DripTrapClient.isActive((MinecraftClient) (Object) this)) {
            ci.cancel();
        }
    }
}
