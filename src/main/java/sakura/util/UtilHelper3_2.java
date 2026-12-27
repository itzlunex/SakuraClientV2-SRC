package sakura.util;

import java.awt.Color;

public final class UtilHelper3_2 {
   private static int[] arr1 = new int[0];

   private UtilHelper3_2() {
   }

   public static int fn10(int var0) {
      return var0 >>> 24;
   }

   public static int fn11(int var0) {
      return var0 >> 16 & 0xFF;
   }

   public static int fn12(int var0) {
      return var0 >> 8 & 0xFF;
   }

   public static int fn13(int var0) {
      return var0 & 0xFF;
   }

   public static int fn1(int var0, int var1, int var2, int var3) {
      return fn14(var0) << 24 | fn14(var1) << 16 | fn14(var2) << 8 | fn14(var3);
   }

   private static int fn14(int var0) {
      return Math.max(0, Math.min(255, var0));
   }

   public static int fn3(int var0, int var1) {
      return fn14(var1) << 24 | var0 & 16777215;
   }

   public static int fn2(int var0, float var1) {
      return fn3(var0, Math.round(fn10(var0) * Math.max(0.0F, Math.min(1.0F, var1))));
   }

   public static int fn1(int var0, int var1, float var2) {
      float var3 = Math.max(0.0F, Math.min(1.0F, var2));
      int var4 = fn2(fn10(var0), fn10(var1), var3);
      int var5 = fn2(fn11(var0), fn11(var1), var3);
      int var6 = fn2(fn12(var0), fn12(var1), var3);
      int var7 = fn2(fn13(var0), fn13(var1), var3);
      return fn1(var4, var5, var6, var7);
   }

   private static int fn2(int var0, int var1, float var2) {
      return Math.round(var0 + (var1 - var0) * var2);
   }

   public static int fn3(int var0, float var1) {
      return fn1(var0, fn3(16777215, fn10(var0)), var1);
   }

   public static int fn4(int var0, float var1) {
      return fn1(var0, fn3(0, fn10(var0)), var1);
   }

   public static int fn1(float var0, float var1, float var2, int var3) {
      int var4 = Color.HSBtoRGB(var0, var1, var2);
      return fn3(var4, var3);
   }

   public static float[] fn15(int var0) {
      return Color.RGBtoHSB(fn11(var0), fn12(var0), fn13(var0), null);
   }

   public static int fn1(float var0, float var1) {
      float var2 = (float)((System.currentTimeMillis() / 1000.0 * var1 * 0.1 + var0) % 1.0);
      return fn1(var2, 0.55F, 1.0F, 255);
   }

   public static int fn5(int var0, float var1) {
      int[] var10000 = fn69();
      float[] var3 = fn15(var0);
      int[] var2 = var10000;
      float var5 = var3[1];
      float var10001 = 0.05F;
      if (var2 != null) {
         if (var5 < 0.05F) {
            return var0;
         }

         var5 = var3[0] + var1;
         var10001 = 1.0F;
      }

      float var4 = var5 % var10001;
      float var7;
      int var6 = (var7 = var4 - 0.0F) == 0.0F ? 0 : (var7 < 0.0F ? -1 : 1);
      if (var2 != null) {
         if (var6 < 0) {
            var4++;
         }

         var6 = fn1(var4, var3[1], var3[2], fn10(var0));
      }

      return var6;
   }

   public static int fn6(int var0, float var1) {
      return fn1(fn10(var0), Math.round(fn11(var0) * var1), Math.round(fn12(var0) * var1), Math.round(fn13(var0) * var1));
   }

   public static void fn1(int[] var0) {
      arr1 = var0;
   }

   public static int[] fn69() {
      return arr1;
   }
}
