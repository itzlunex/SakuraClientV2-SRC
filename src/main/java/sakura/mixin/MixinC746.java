package sakura.mixin;

import net.minecraft.class_310;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sakura.ui.CombatTargetTracker;

@Mixin(
   value = {class_746.class},
   remap = false
)
public class MixinC746 {
   @Inject(
      method = {"method_3136"},
      at = {@At("HEAD")}
   )
   private void fn1(CallbackInfo var1) {
      class_746 var2 = class_310.method_1551().field_1724;
      if (var2 != null && CombatTargetTracker.fn600()) {
         var2.method_5728(false);
      }
   }

   @Inject(
      method = {"method_3136"},
      at = {@At("RETURN")}
   )
   private void fn2(CallbackInfo var1) {
      CombatTargetTracker.fn586();
   }
}
