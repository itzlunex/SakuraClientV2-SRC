package sakura.mixin;

import net.minecraft.class_243;
import net.minecraft.class_2743;
import net.minecraft.class_634;
import net.minecraft.class_8143;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sakura.module.CombatModule;
import sakura.module.ReverseKB;

@Mixin(
   value = {class_634.class},
   remap = false
)
public abstract class MixinC6342 {
   @Inject(
      method = {"method_49034"},
      at = {@At("TAIL")}
   )
   private void fn1(class_8143 var1, CallbackInfo var2) {
      CombatModule.fn1(var1);
      if (ReverseKB.field1 != null) {
         ReverseKB.field1.fn2(var1);
      }
   }

   @Redirect(
      method = {"method_11132"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2743;method_73085()Lnet/minecraft/class_243;"
      )
   )
   private class_243 fn1(class_2743 var1) {
      class_243 var2 = var1.method_73085();
      return ReverseKB.field1 == null ? var2 : ReverseKB.field1.fn1(var2, var1);
   }
}
