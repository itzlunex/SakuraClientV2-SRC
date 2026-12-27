package sakura.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_310;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sakura.ui.CombatTargetTracker;

@Mixin(
   value = {class_636.class},
   remap = false
)
public class MixinC636 {
   @Inject(
      method = {"method_2918"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void fn2(class_1657 var1, class_1297 var2, CallbackInfo var3) {
      if (!CombatTargetTracker.fn2(var1, var2)) {
         var3.cancel();
      }
   }

   @Inject(
      method = {"method_2918"},
      at = {@At("RETURN")}
   )
   private void fn3(class_1657 var1, class_1297 var2, CallbackInfo var3) {
      if (var1 == class_310.method_1551().field_1724) {
         CombatTargetTracker.fn11(var2);
      }
   }

   @Inject(
      method = {"method_2910", "method_2902"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void fn1(class_2338 var1, class_2350 var2, CallbackInfoReturnable<Boolean> var3) {
      if (CombatTargetTracker.fn591()) {
         var3.setReturnValue(false);
      }
   }

   @Inject(
      method = {"method_2899"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void fn1(class_2338 var1, CallbackInfoReturnable<Boolean> var2) {
      if (CombatTargetTracker.fn591()) {
         var2.setReturnValue(false);
      }
   }
}
