package sakura.mixin;

import net.minecraft.class_2626;
import net.minecraft.class_2637;
import net.minecraft.class_2672;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sakura.core.StorageEspScanner;

@Mixin(
   value = {class_634.class},
   remap = false
)
public class MixinC6344 {
   @Inject(
      method = {"method_11128"},
      at = {@At("RETURN")}
   )
   private void fn1(class_2672 var1, CallbackInfo var2) {
      StorageEspScanner.fn5(var1.method_11523(), var1.method_11524());
   }

   @Inject(
      method = {"method_11136"},
      at = {@At("RETURN")}
   )
   private void fn1(class_2626 var1, CallbackInfo var2) {
      StorageEspScanner.fn4(var1.method_11309(), var1.method_11308());
   }

   @Inject(
      method = {"method_11100"},
      at = {@At("RETURN")}
   )
   private void fn1(class_2637 var1, CallbackInfo var2) {
      var1.method_30621(StorageEspScanner::fn4);
   }
}
