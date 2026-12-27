package sakura.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_329;
import net.minecraft.class_332;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sakura.SakuraClient;
import sakura.core.LyricsHud;
import sakura.module.Removals;

@Mixin({class_329.class})
public abstract class MixinC329 {
   @Inject(
      method = {"method_1735"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void fn1(class_332 var1, class_1297 var2, CallbackInfo var3) {
      if (Removals.fn25(SakuraClient.str24)) {
         var3.cancel();
      }
   }

   @Inject(
      method = {"method_1746"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void fn1(class_332 var1, float var2, CallbackInfo var3) {
      if (Removals.fn25(SakuraClient.str11)) {
         var3.cancel();
      }
   }

   @Inject(
      method = {"method_61980"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void fn2(class_332 var1, float var2, CallbackInfo var3) {
      if (Removals.fn25(SakuraClient.str10)) {
         var3.cancel();
      }
   }

   @Inject(
      method = {"method_31977"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void fn1(class_332 var1, class_2960 var2, float var3, CallbackInfo var4) {
      boolean var5 = var2.method_12832().contains(SakuraClient.str25);
      if (Removals.fn25(var5 ? SakuraClient.str12 : SakuraClient.str13)) {
         var4.cancel();
      }
   }

   @Inject(
      method = {"method_1732"},
      at = {@At("HEAD")}
   )
   private void fn1(class_2561 var1, CallbackInfo var2) {
      LyricsHud.fn1(var1);
   }
}
