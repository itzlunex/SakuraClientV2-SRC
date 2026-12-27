package sakura.mixin;

import net.minecraft.class_310;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
import sakura.SakuraClient;
import sakura.core.CoreHelper95;
import sakura.math.SakuraBootstrap;
import sakura.module.AntiAim;
import sakura.module.Module;

@Mixin(
   value = {class_746.class},
   remap = false
)
public abstract class MixinC7462 {
   @Unique
   private boolean flag1;
   @Unique
   private float floatVal1;
   @Unique
   private float floatVal2;

   @Unique
   private boolean fn71() {
      class_310 var1 = class_310.method_1551();
      AntiAim var2 = AntiAim.fn318();
      if (var2 != null
         && var2.fn273()
         && var1.field_1724 == (Object)this
         && var1.field_1687 != null
         && var1.field_1755 == null
         && !var1.field_1690.field_1886.method_1434()
         && !var1.field_1690.field_1904.method_1434()
         && !var1.field_1724.method_6115()) {
         CoreHelper95 var3 = SakuraBootstrap.fn624();
         if (var3 != null) {
            for (Module var5 : var3.fn328()) {
               if (var5.fn273() && (var5.fn269().equals(SakuraClient.str16) || var5.fn269().equals(SakuraClient.str8))) {
                  return false;
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @Inject(
      method = {"method_3136"},
      at = {@At("HEAD")}
   )
   private void fn8(CallbackInfo var1) {
      this.flag1 = this.fn71();
      if (this.flag1) {
         class_746 var2 = (class_746)(Object)this;
         AntiAim var3 = AntiAim.fn318();
         this.floatVal1 = var3.fn34(var2.method_36454());
         this.floatVal2 = var3.fn35(var2.method_36455());
      }
   }

   @Redirect(
      method = {"method_3136"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_36454()F"
      )
   )
   private float fn1(class_746 var1) {
      return this.flag1 ? this.floatVal1 : var1.method_36454();
   }

   @Redirect(
      method = {"method_3136"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_36455()F"
      )
   )
   private float fn2(class_746 var1) {
      return this.flag1 ? this.floatVal2 : var1.method_36455();
   }

   @Inject(
      method = {"method_3136"},
      at = {@At("RETURN")}
   )
   private void fn9(CallbackInfo var1) {
      this.flag1 = false;
   }

   @ModifyArgs(
      method = {"method_5773"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2828$class_2831;<init>(FFZZ)V"
      )
   )
   private void fn1(Args var1) {
      if (this.fn71()) {
         AntiAim var2 = AntiAim.fn318();
         var1.set(0, var2.fn34((Float)var1.get(0)));
         var1.set(1, var2.fn35((Float)var1.get(1)));
      }
   }
}
