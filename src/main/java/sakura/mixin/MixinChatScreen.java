package sakura.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sakura.SakuraClient;
import sakura.module.AutoChatter;

@Mixin(
   targets = {"net/minecraft/class_408"},
   remap = false
)
public abstract class MixinChatScreen {
   @Inject(
      method = {"method_44056"},
      at = {@At("HEAD")},
      cancellable = true,
      remap = false
   )
   private void fn1(String var1, boolean var2, CallbackInfo var3) {
      String var4 = SakuraClient.str1;
      if (var1 != null && var1.startsWith(var4)) {
         AutoChatter.fn26(var1.substring(var4.length()));
         var3.cancel();
      }
   }
}
