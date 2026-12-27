package sakura.mixin;

import net.minecraft.class_12076;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_9975;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sakura.module.Rainbow;
import sakura.util.UtilHelper3;

@Mixin({class_9975.class})
public abstract class MixinC9975 {
   @Inject(
      method = {"method_74926"},
      at = {@At("TAIL")}
   )
   private void fn1(class_638 var1, float var2, class_4184 var3, class_12076 var4, CallbackInfo var5) {
      if (Rainbow.fn142()) {
         float var6 = Rainbow.field1.field7.fn718();
         var4.field_63097 = UtilHelper3.fn1(var4.field_63097, 0.0F, var6);
         var4.field_63095 = UtilHelper3.fn1(var4.field_63095, 0.5F, var6);
      }
   }
}
