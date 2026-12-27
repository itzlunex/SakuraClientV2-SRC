package sakura.mixin;

import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sakura.module.CombatModule;

@Mixin({class_310.class})
public abstract class MixinC3102 {
   @Inject(
      method = {"method_1583"},
      at = {@At("HEAD")},
      cancellable = true,
      remap = false
   )
   private void fn12(CallbackInfo var1) {
      if (CombatModule.fn311()) {
         var1.cancel();
      }
   }
}
