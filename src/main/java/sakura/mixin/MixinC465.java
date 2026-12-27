package sakura.mixin;

import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_465;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sakura.SakuraClient;
import sakura.module.SilentAutoTotem;
import sakura.ui.CombatTargetTracker;

@Mixin(
   value = {class_465.class},
   remap = false
)
public class MixinC465 {
   private static void fn72() {
      if (CombatTargetTracker.fn86(SakuraClient.str17) instanceof SilentAutoTotem var0) {
         var0.fn111();
      }
   }

   @Inject(
      method = {"method_25404"},
      at = {@At("HEAD")}
   )
   private void fn1(class_11908 var1, CallbackInfoReturnable<Boolean> var2) {
      fn72();
   }

   @Inject(
      method = {"method_25402"},
      at = {@At("HEAD")}
   )
   private void fn1(class_11909 var1, boolean var2, CallbackInfoReturnable<Boolean> var3) {
      fn72();
   }
}
