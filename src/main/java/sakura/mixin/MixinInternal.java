package sakura.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sakura.core.CoreHelper95;
import sakura.module.AutoChatter;

@Mixin(
   value = {CoreHelper95.class},
   remap = false
)
public abstract class MixinInternal {
   @Inject(
      method = {"<init>"},
      at = {@At("RETURN")},
      remap = false
   )
   private void fn3(CallbackInfo var1) {
      ((CoreHelper95)(Object)this).fn4(new AutoChatter());
   }
}
