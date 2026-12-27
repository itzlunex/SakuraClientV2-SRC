package sakura.mixin;

import net.minecraft.class_638.class_5271;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sakura.module.World;

@Mixin({class_5271.class})
public abstract class MixinC5271 {
   @Inject(
      method = {"method_217"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void fn2(CallbackInfoReturnable<Long> var1) {
      Long var2 = World.fn302();
      if (var2 != null) {
         var1.setReturnValue(var2);
      }
   }
}
