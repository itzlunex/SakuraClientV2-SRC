package sakura.mixin;

import net.minecraft.class_1309;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sakura.module.Animations;

@Mixin({class_1309.class})
public abstract class MixinC1309 {
   @Inject(
      method = {"method_6028"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void fn5(CallbackInfoReturnable<Integer> var1) {
      if (Animations.fn88() && (Object)this == class_310.method_1551().field_1724) {
         var1.setReturnValue(Math.max(1, Math.round(((Integer)var1.getReturnValue()).intValue() * Animations.field1.field3.fn718())));
      }
   }
}
