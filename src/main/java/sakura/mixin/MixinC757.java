package sakura.mixin;

import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import net.minecraft.class_9920;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sakura.SakuraClient;
import sakura.math.SakuraBootstrap;
import sakura.module.AspectRatio;
import sakura.module.ColorGrading;
import sakura.module.FOV;
import sakura.module.ModuleHelper76;
import sakura.module.ModuleHelper88;
import sakura.module.Removals;
import sakura.module.Shaders;
import sakura.module.Zoom;
import sakura.screen.ClassicClickGuiScreen;
import sakura.screen.HandShaderRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper6;
import sakura.util.UtilHelper7;

@Mixin({class_757.class})
public abstract class MixinC757 {
   @Shadow
   @Final
   private class_310 field_4015;
   @Shadow
   @Final
   private class_9920 field_53066;

   @Inject(
      method = {"method_3192"},
      at = {@At("TAIL")}
   )
   private void fn1(class_9779 var1, boolean var2, CallbackInfo var3) {
      if (this.field_4015.field_1755 instanceof ClassicClickGuiScreen var4 && this.field_4015.method_18506() == null) {
         var4.fn351();
      }

      if (this.field_4015.field_1755 instanceof ModuleHelper76 var6 && this.field_4015.method_18506() == null) {
         var6.fn393();
      }

      if (this.field_4015.field_1755 instanceof ModuleHelper88 var7 && this.field_4015.method_18506() == null) {
         var7.fn468();
      }
   }

   @Inject(
      method = {"method_3192"},
      at = {@At("HEAD")}
   )
   private void fn2(class_9779 var1, boolean var2, CallbackInfo var3) {
      UtilHelper1.fn16();
   }

   @Inject(
      method = {"method_3192"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_761;method_3254()V",
         shift = Shift.AFTER
      )}
   )
   private void fn3(class_9779 var1, boolean var2, CallbackInfo var3) {
      try {
         ColorGrading.fn1(this.field_4015, this.field_53066);
      } catch (Throwable var6) {
         SakuraBootstrap.field1.error(SakuraClient.str14, var6);
      }

      try {
         Shaders.fn2(this.field_4015, this.field_53066);
      } catch (Throwable var5) {
         SakuraBootstrap.field1.error(SakuraClient.str15, var5);
      }
   }

   @Inject(
      method = {"method_3198"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void fn1(class_4587 var1, float var2, CallbackInfo var3) {
      UtilHelper6.fn1(var1);
      if (Removals.fn25(SakuraClient.str7)) {
         var3.cancel();
      }
   }

   @Inject(
      method = {"method_3186"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void fn2(class_4587 var1, float var2, CallbackInfo var3) {
      if (Removals.fn25(SakuraClient.str23)) {
         var3.cancel();
      }
   }

   @Inject(
      method = {"method_3196"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void fn1(class_4184 var1, float var2, boolean var3, CallbackInfoReturnable<Float> var4) {
      if (var3) {
         var4.setReturnValue(FOV.fn37((Float)var4.getReturnValue()));
         float var5 = Zoom.fn289();
         if (var5 != 1.0F) {
            var4.setReturnValue((Float)var4.getReturnValue() / var5);
         }

         UtilHelper7.floatVal1 = (Float)var4.getReturnValue();
      }
   }

   @ModifyArg(
      method = {"method_3199"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_742;method_3118(ZF)F"
      ),
      index = 1
   )
   private float fn13(float var1) {
      return Removals.fn25(SakuraClient.str5) ? 0.0F : var1;
   }

   @ModifyArg(
      method = {"method_22973"},
      at = @At(
         value = "INVOKE",
         target = "Lorg/joml/Matrix4f;perspective(FFFF)Lorg/joml/Matrix4f;"
      ),
      index = 1
   )
   private float fn14(float var1) {
      return AspectRatio.fn31(var1);
   }

   @Inject(
      method = {"method_3172"},
      at = {@At("RETURN")}
   )
   private void fn1(float var1, boolean var2, Matrix4f var3, CallbackInfo var4) {
      HandShaderRenderer.fn4(this.field_4015);
   }
}
