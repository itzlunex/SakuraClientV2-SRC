package sakura.mixin;

import net.minecraft.class_1306;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_759;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sakura.module.Animations;

@Mixin({class_759.class})
public abstract class MixinC759 {
   @Inject(
      method = {"method_65816"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void fn1(float var1, class_4587 var2, int var3, class_1306 var4, CallbackInfo var5) {
      if (Animations.fn88() && Animations.field1.fn1(var2, var4, var1)) {
         var5.cancel();
      }
   }

   @ModifyVariable(
      method = {"method_3224"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private float fn15(float var1) {
      return Animations.fn88() && Animations.field1.field4.fn705() ? 0.0F : var1;
   }

   @Inject(
      method = {"method_3224"},
      at = {@At("TAIL")}
   )
   private void fn1(class_4587 var1, class_1306 var2, float var3, CallbackInfo var4) {
      class_310 var5 = class_310.method_1551();
      if (Animations.fn88() && var5.field_1724 != null) {
         Animations.field1.fn1(var1, var2, var2 == var5.field_1724.method_6068());
      }
   }
}
