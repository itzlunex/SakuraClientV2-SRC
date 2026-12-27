package sakura.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sakura.core.CoreHelper95;
import sakura.module.AntiAim;
import sakura.module.ESP;
import sakura.module.TPAura;

@Mixin(
   value = {CoreHelper95.class},
   remap = false
)
public abstract class MixinInternal2 {
   @Inject(
      method = {"<init>"},
      at = {@At("RETURN")}
   )
   private void fn13(CallbackInfo var1) {
      CoreHelper95 var2 = (CoreHelper95)(Object)this;
      var2.fn4(new AntiAim());
      var2.fn4(new ESP());
      var2.fn4(new TPAura());
   }
}
