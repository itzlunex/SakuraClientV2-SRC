package sakura.mixin;

import net.minecraft.class_10264;
import net.minecraft.class_1297;
import net.minecraft.class_2684;
import net.minecraft.class_2777;
import net.minecraft.class_310;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sakura.core.TriggerBot;

@Mixin(
   value = {class_634.class},
   remap = false
)
public abstract class MixinC6343 {
   @Inject(
      method = {"method_11086"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void fn1(class_2777 var1, CallbackInfo var2) {
      if (TriggerBot.fn1((class_634)(Object)this, var1, var1.comp_3237())) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"method_64553"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void fn1(class_10264 var1, CallbackInfo var2) {
      if (TriggerBot.fn1((class_634)(Object)this, var1, var1.comp_3223())) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"method_11155"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void fn1(class_2684 var1, CallbackInfo var2) {
      if (TriggerBot.field1 != null && var1.method_22826()) {
         class_310 var3 = class_310.method_1551();
         if (var3.method_18854() && var3.field_1687 != null) {
            class_1297 var4 = var1.method_11645(var3.field_1687);
            if (var4 != null && TriggerBot.fn1((class_634)(Object)this, var1, var4.method_5628())) {
               var2.cancel();
            }
         }
      }
   }
}
