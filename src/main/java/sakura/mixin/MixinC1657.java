package sakura.mixin;

import net.minecraft.class_1657;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sakura.SakuraClient;
import sakura.module.Speed;
import sakura.ui.CombatTargetTracker;

@Mixin(
   value = {class_1657.class},
   remap = false
)
public class MixinC1657 {
   @Inject(
      method = {"method_6029()F", "method_49484()F"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void fn6(CallbackInfoReturnable<Float> var1) {
      if ((Object)this == class_310.method_1551().field_1724 && CombatTargetTracker.fn86(SakuraClient.str18) instanceof Speed var2) {
         float var5 = (Float)var1.getReturnValue();
         float var4 = var2.fn33(var5);
         if (Float.floatToIntBits(var4) != Float.floatToIntBits(var5)) {
            var1.setReturnValue(var4);
         }
      }
   }
}
