package sakura.mixin;

import net.minecraft.class_10042;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sakura.module.AntiAim;
import sakura.module.ESP;

@Mixin({class_922.class})
public abstract class MixinC9222 {
   @Inject(
      method = {"method_62355(Lnet/minecraft/class_1309;Lnet/minecraft/class_10042;F)V"},
      at = {@At("RETURN")}
   )
   private void fn1(class_1309 var1, class_10042 var2, float var3, CallbackInfo var4) {
      if (var1 == class_310.method_1551().field_1724) {
         AntiAim var6 = AntiAim.fn318();
         if (var6 != null && var6.fn319()) {
            var2.field_53446 = var6.fn5(var1.method_36454(), var3);
            var2.field_53447 = 0.0F;
            var2.field_53448 = var6.fn35(var2.field_53448);
         }
      } else if (var1 instanceof class_1657 var5) {
         int var7 = ESP.fn2(var5);
         if (var7 != 0) {
            var2.field_61821 = var7;
         }
      }
   }
}
