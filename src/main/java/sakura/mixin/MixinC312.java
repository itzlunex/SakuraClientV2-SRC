package sakura.mixin;

import net.minecraft.class_312;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import sakura.ui.UiHelper2;

@Mixin(
   value = {class_312.class},
   remap = false
)
public class MixinC312 {
   @Redirect(
      method = {"method_1606"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_5872(DD)V"
      )
   )
   private void fn1(class_746 var1, double var2, double var4) {
      UiHelper2.fn2(var1, var2, var4);
   }
}
