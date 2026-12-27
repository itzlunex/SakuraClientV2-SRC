package sakura.mixin;

import net.minecraft.class_8684;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sakura.screen.TexturePackStorage;

@Mixin({class_8684.class})
public interface IC8684Accessor {
   @Inject(
      method = {"create"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void fn4(CallbackInfoReturnable<class_8684> var0) {
      var0.setReturnValue(TexturePackStorage.fn1((class_8684)var0.getReturnValue()));
   }
}
