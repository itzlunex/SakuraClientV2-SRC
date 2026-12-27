package sakura.mixin;

import net.minecraft.class_4588;
import net.minecraft.class_918;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import sakura.module.GlintColor;

@Mixin(
   value = {class_918.class},
   remap = false
)
public abstract class MixinC918 {
   @ModifyArg(
      method = {"method_23181", "method_71138"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4720;method_24037(Lnet/minecraft/class_4588;Lnet/minecraft/class_4588;)Lnet/minecraft/class_4588;"
      ),
      index = 0,
      require = 1
   )
   private static class_4588 fn1(class_4588 var0) {
      class_4588 var1 = GlintColor.fn2(var0);
      return var1 == null ? var0 : var1;
   }
}
