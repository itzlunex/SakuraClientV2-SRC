package sakura.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_2663;
import net.minecraft.class_310;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sakura.module.TotemEffects;

@Mixin({class_634.class})
public abstract class MixinC6345 {
   @Inject(
      method = {"method_11148"},
      at = {@At("TAIL")}
   )
   private void fn1(class_2663 var1, CallbackInfo var2) {
      class_310 var3 = class_310.method_1551();
      if (var1.method_11470() == 35 && var3.field_1687 != null) {
         class_1297 var4 = var1.method_11469(var3.field_1687);
         if (var4 != null) {
            TotemEffects.fn8(var4);
         }
      }
   }
}
