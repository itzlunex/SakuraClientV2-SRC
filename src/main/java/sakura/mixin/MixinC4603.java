package sakura.mixin;

import net.minecraft.class_1058;
import net.minecraft.class_11659;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4603;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sakura.SakuraClient;
import sakura.module.Removals;

@Mixin({class_4603.class})
public abstract class MixinC4603 {
   @Unique
   private static boolean flag1;

   @Inject(
      method = {"method_23070"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void fn1(class_4587 var0, class_4597 var1, class_1058 var2, CallbackInfo var3) {
      if (Removals.fn25(SakuraClient.str6)) {
         var3.cancel();
      } else {
         flag1 = Removals.fn25(SakuraClient.str9);
         if (flag1) {
            var0.method_22903();
            var0.method_46416(0.0F, -0.32F, 0.0F);
         }
      }
   }

   @Inject(
      method = {"method_23070"},
      at = {@At("RETURN")}
   )
   private static void fn2(class_4587 var0, class_4597 var1, class_1058 var2, CallbackInfo var3) {
      if (flag1) {
         flag1 = false;
         var0.method_22909();
      }
   }

   @Inject(
      method = {"method_23069"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void fn1(class_310 var0, class_4587 var1, class_4597 var2, CallbackInfo var3) {
      if (Removals.fn25(SakuraClient.str21)) {
         var3.cancel();
      }
   }

   @Inject(
      method = {"method_70939"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void fn1(class_4587 var1, float var2, class_11659 var3, CallbackInfo var4) {
      if (Removals.fn25(SakuraClient.str20)) {
         var4.cancel();
      }
   }
}
