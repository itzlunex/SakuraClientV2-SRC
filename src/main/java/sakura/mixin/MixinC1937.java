package sakura.mixin;

import net.minecraft.class_1937;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sakura.module.World;

@Mixin({class_1937.class})
public abstract class MixinC1937 {
   @Inject(
      method = {"method_8430"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void fn1(float var1, CallbackInfoReturnable<Float> var2) {
      if ((Object)this instanceof class_638) {
         Float var3 = World.fn303();
         if (var3 != null) {
            var2.setReturnValue(var3);
         }
      }
   }

   @Inject(
      method = {"method_8478"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void fn2(float var1, CallbackInfoReturnable<Float> var2) {
      if ((Object)this instanceof class_638) {
         Float var3 = World.fn304();
         if (var3 != null) {
            var2.setReturnValue(var3);
         }
      }
   }
}
