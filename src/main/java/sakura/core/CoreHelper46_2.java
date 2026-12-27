package sakura.core;

import net.minecraft.class_238;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import sakura.module.Module;
import sakura.net.WorldFxRenderer;

public final class CoreHelper46_2 {
   private CoreHelper46_2() {
   }

   public static void fn1(class_238 var0, int var1, int var2, boolean var3, boolean var4) {
      int var6 = var1 & 16777215;
      Module[] var10000 = Category.fn120();
      int var7 = Math.min(255, var2) << 24 | var6;
      Module[] var5 = var10000;
      int var10006 = ((var3) ? 1 : 0);
      if (var5 != null) {
         var10006 = var3 ? var7 : 0;
      }

      int var10007 = ((var3) ? 1 : 0);
      if (var5 != null) {
         var10007 = var3 ? var7 : 0;
      }

      int var10008 = ((var4) ? 1 : 0);
      if (var5 != null) {
         var10008 = var4 ? 0xFF000000 | var6 : 0;
      }

      WorldFxRenderer.fn1(
         var0.field_1323, var0.field_1322, var0.field_1321, var0.field_1320, var0.field_1325, var0.field_1324, var10006, var10007, var10008, 0.025F
      );
   }

   public static void fn1(double var0, double var2, double var4, double var6, double var8, double var10, int var12) {
      Module[] var10000 = Category.fn120();
      class_4184 var14 = WorldFxRenderer.fn656();
      Module[] var13 = var10000;
      class_4184 var29 = var14;
      if (var13 != null) {
         if (var14 == null) {
            return;
         }

         var29 = var14;
      }

      Quaternionf var15 = var29.method_23767();
      Vector3f var16 = new Vector3f(1.0F, 0.0F, 0.0F).rotate(var15);
      Vector3f var17 = new Vector3f(0.0F, 1.0F, 0.0F).rotate(var15);
      Vector3f var18 = new Vector3f(0.0F, 0.0F, -1.0F).rotate(var15);
      double var19 = var6 - var0;
      double var21 = var8 - var2;
      double var23 = var10 - var4;
      class_310 var25 = class_310.method_1551();
      double[] var26 = CoreHelper28_2.fn1(
         var19 * var16.x + var21 * var16.y + var23 * var16.z,
         var19 * var17.x + var21 * var17.y + var23 * var17.z,
         var19 * var18.x + var21 * var18.y + var23 * var18.z,
         ((Integer)var25.field_1690.method_41808().method_41753()).intValue(),
         var25.method_22683().method_4506(),
         1.5
      );
      double[] var30 = var26;
      if (var13 != null) {
         if (var26 == null) {
            return;
         }

         var30 = new double[12];
      }

      double[] var27 = var30;
      int var28 = 0;

      label25: {
         while (var28 < 12) {
            var27[var28] = var0 + var16.x * var26[var28] + var17.x * var26[var28 + 1] + var18.x * var26[var28 + 2];
            var27[var28 + 1] = var2 + var16.y * var26[var28] + var17.y * var26[var28 + 1] + var18.y * var26[var28 + 2];
            var27[var28 + 2] = var4 + var16.z * var26[var28] + var17.z * var26[var28 + 1] + var18.z * var26[var28 + 2];
            var28 = (byte)(var28 + 3);
            if (var13 == null) {
               break label25;
            }

            if (var13 == null) {
               break;
            }
         }

         var28 = 0xFF000000 | var12 & 16777215;
      }

      WorldFxRenderer.fn1(
         var27[0],
         var27[1],
         var27[2],
         var28,
         var27[3],
         var27[4],
         var27[5],
         var28,
         var27[6],
         var27[7],
         var27[8],
         var28,
         var27[9],
         var27[10],
         var27[11],
         var28,
         false
      );
   }
}
