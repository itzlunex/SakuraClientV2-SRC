package sakura.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.class_10042;
import net.minecraft.class_10055;
import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_583;
import net.minecraft.class_591;
import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import sakura.screen.RoseShaderRenderer;

@Mixin({class_922.class})
public abstract class MixinC922 {
   @Shadow
   public class_583<?> field_4737;

   @ModifyExpressionValue(
      method = {"method_4054(Lnet/minecraft/class_10042;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_922;method_24302(Lnet/minecraft/class_10042;ZZZ)Lnet/minecraft/class_1921;"
      )}
   )
   private class_1921 fn1(class_1921 var1, @Local(argsOnly = true) class_10042 var2, @Local(argsOnly = true) class_4587 var3) {
      return var1 != null && var2 instanceof class_10055 var4 && this.field_4737 instanceof class_591 var5 && RoseShaderRenderer.fn1(var4, var5, var3)
         ? null
         : var1;
   }

   @ModifyExpressionValue(
      method = {"method_4054(Lnet/minecraft/class_10042;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_922;method_62483(Lnet/minecraft/class_10042;)Z"
      )}
   )
   private boolean fn1(boolean var1, @Local(argsOnly = true) class_10042 var2) {
      return var1 && !RoseShaderRenderer.fn1(var2);
   }
}
