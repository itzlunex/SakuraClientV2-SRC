package sakura.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import java.nio.ByteBuffer;
import net.minecraft.class_4184;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_758;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sakura.module.CustomSky;
import sakura.module.Rainbow;
import sakura.module.World;
import sakura.util.UtilHelper3;
import sakura.util.UtilHelper3_2;

@Mixin({class_758.class})
public abstract class MixinC758 {
   @Inject(
      method = {"method_62185"},
      at = {@At("RETURN")}
   )
   private void fn1(class_4184 var1, float var2, class_638 var3, int var4, float var5, CallbackInfoReturnable<Vector4f> var6) {
      World.fn1((Vector4f)var6.getReturnValue(), var1.method_19334());
      if (var1.method_19334() == class_5636.field_27888) {
         CustomSky.fn1((Vector4f)var6.getReturnValue());
      }

      if (Rainbow.fn142()) {
         Vector4f var7 = (Vector4f)var6.getReturnValue();
         int var8 = UtilHelper3.fn4(0.0F);
         float var9 = Rainbow.field1.field7.fn718() * 0.8F;
         var7.set(
            var7.x + (UtilHelper3_2.fn11(var8) / 255.0F - var7.x) * var9,
            var7.y + (UtilHelper3_2.fn12(var8) / 255.0F - var7.y) * var9,
            var7.z + (UtilHelper3_2.fn13(var8) / 255.0F - var7.z) * var9,
            var7.w
         );
      }
   }

   @WrapOperation(
      method = {"method_3211(Lnet/minecraft/class_4184;ILnet/minecraft/class_9779;FLnet/minecraft/class_638;)Lorg/joml/Vector4f;"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_758;method_71110(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"
      )}
   )
   private void fn1(
      class_758 var1,
      ByteBuffer var2,
      int var3,
      Vector4f var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      Operation<Void> var11,
      @Local(argsOnly = true) class_4184 var12
   ) {
      float[] var13 = new float[]{var5, var6, var7, var8, var9, var10};
      World.fn1(var13, var12.method_19334());
      var11.call(new Object[]{var1, var2, var3, var4, var13[0], var13[1], var13[2], var13[3], var13[4], var13[5]});
   }
}
