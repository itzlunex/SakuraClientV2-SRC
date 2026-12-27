package sakura.util;

import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import sakura.module.AspectRatio;

public final class UtilHelper7 {
   private static final class_310 mcObj1 = class_310.method_1551();
   public static float floatVal1 = 70.0F;

   private UtilHelper7() {
   }

   public static float[] fn1(double var0, double var2, double var4) {
      int[] var10000 = UtilHelper3_2.fn69();
      class_4184 var7 = mcObj1.field_1773.method_19418();
      int[] var6 = var10000;
      class_4184 var17 = var7;
      if (var6 != null) {
         if (var7 == null) {
            return null;
         }

         var17 = var7;
      }

      class_243 var8 = var17.method_71156();
      Vector3f var9 = new Vector3f((float)(var0 - var8.field_1352), (float)(var2 - var8.field_1351), (float)(var4 - var8.field_1350));
      float var10 = var9.length();
      new Quaternionf(var7.method_23767()).conjugate().transform(var9);
      float var19;
      int var18 = (var19 = var9.z - -0.05F) == 0.0F ? 0 : (var19 < 0.0F ? -1 : 1);
      if (var6 != null) {
         if (var18 > 0) {
            return null;
         }

         var18 = mcObj1.method_22683().method_4486();
      }

      float var11 = var18;
      float var12 = mcObj1.method_22683().method_4502();
      float var13 = AspectRatio.fn31((float)mcObj1.method_22683().method_4489() / Math.max(1, mcObj1.method_22683().method_4506()));
      float var14 = (float)(1.0 / Math.tan(Math.toRadians(floatVal1) / 2.0));
      float var15 = var9.x * var14 / var13 / -var9.z;
      float var16 = var9.y * var14 / -var9.z;
      return new float[]{(var15 + 1.0F) * 0.5F * var11, (1.0F - var16) * 0.5F * var12, var10};
   }
}
