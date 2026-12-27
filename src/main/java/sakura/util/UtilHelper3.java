package sakura.util;

import sakura.module.Rainbow;

public final class UtilHelper3 {
   private static final long longVal1;

   private UtilHelper3() {
   }

   public static boolean fn28() {
      return Rainbow.fn141();
   }

   public static float fn3(float var0) {
      int[] var1;
      Rainbow var2;
      double var10;
      label36: {
         int[] var10000 = UtilHelper3_2.fn69();
         var2 = Rainbow.field1;
         var1 = var10000;
         Rainbow var9 = var2;
         if (var1 != null) {
            if (var2 == null) {
               var10 = 1.0;
               break label36;
            }

            var9 = var2;
         }

         var10 = var9.field2.fn718();
      }

      double var3;
      label30: {
         var3 = var10;
         Rainbow var11 = var2;
         if (var1 != null) {
            if (var2 == null) {
               var10 = 0.35;
               break label30;
            }

            var11 = var2;
         }

         var10 = var11.field3.fn718();
      }

      double var5 = var10;
      double var7 = (UtilHelper1.fn19() * var3 * 0.1 + var0 * var5) % 1.0;
      var10 = var7;
      double var10001 = 0.0;
      if (var1 != null) {
         if (!(var7 < 0.0)) {
            return (float)var7;
         }

         var10 = var7;
         var10001 = 1.0;
      }

      return (float)(var10 + var10001);
   }

   public static int fn4(float var0) {
      return fn1(var0, (int)longVal1);
   }

   public static int fn1(float var0, int var1) {
      int[] var2;
      Rainbow var3;
      float var7;
      label25: {
         int[] var10000 = UtilHelper3_2.fn69();
         var3 = Rainbow.field1;
         var2 = var10000;
         Rainbow var6 = var3;
         if (var2 != null) {
            if (var3 == null) {
               var7 = 0.7F;
               break label25;
            }

            var6 = var3;
         }

         var7 = var6.field4.fn718();
      }

      float var4;
      label19: {
         var4 = var7;
         Rainbow var8 = var3;
         if (var2 != null) {
            if (var3 == null) {
               var7 = 1.0F;
               break label19;
            }

            var8 = var3;
         }

         var7 = var8.field5.fn718();
      }

      float var5 = var7;
      return UtilHelper3_2.fn1(fn3(var0), var4, var5, var1);
   }

   public static int fn2(float var0, int var1) {
      int[] var2;
      Rainbow var3;
      float var8;
      label36: {
         int[] var10000 = UtilHelper3_2.fn69();
         var3 = Rainbow.field1;
         var2 = var10000;
         Rainbow var7 = var3;
         if (var2 != null) {
            if (var3 == null) {
               var8 = 0.7F;
               break label36;
            }

            var7 = var3;
         }

         var8 = var7.field4.fn718();
      }

      float var4;
      label30: {
         var4 = var8;
         Rainbow var9 = var3;
         if (var2 != null) {
            if (var3 == null) {
               var8 = 1.0F;
               break label30;
            }

            var9 = var3;
         }

         var8 = var9.field5.fn718();
      }

      float var5 = var8;
      float var6 = (fn3(0.0F) + var0) % 1.0F;
      var8 = var6;
      float var10001 = 0.0F;
      if (var2 != null) {
         if (!(var6 < 0.0F)) {
            return UtilHelper3_2.fn1(var6, var4, var5, var1);
         }

         var8 = var6;
         var10001 = 1.0F;
      }

      return UtilHelper3_2.fn1(var8 + var10001, var4, var5, var1);
   }

   public static int fn1(int var0, float var1) {
      int[] var2 = UtilHelper3_2.fn69();
      int var10000 = ((fn28()) ? 1 : 0);
      if (var2 != null) {
         if (var10000 == 0) {
            return var0;
         }

         var10000 = var0;
      }

      float[] var3 = UtilHelper3_2.fn15(var10000);
      float var9;
      var10000 = (var9 = var3[1] - 0.08F) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
      if (var2 != null) {
         if (var10000 >= 0) {
            float var7;
            float var8;
            label25: {
               Rainbow var4 = Rainbow.field1;
               var7 = var3[1];
               Rainbow var10001 = var4;
               if (var2 != null) {
                  if (var4 == null) {
                     var8 = 0.7F;
                     break label25;
                  }

                  var10001 = var4;
               }

               var8 = var10001.field4.fn718();
            }

            float var5 = Math.max(var7, var8);
            return UtilHelper3_2.fn1(fn3(var1), var5, var3[2], UtilHelper3_2.fn10(var0));
         }

         var10000 = var0;
      }

      return var10000;
   }

   public static int fn1(int var0, float var1, float var2) {
      int[] var3 = UtilHelper3_2.fn69();
      int var10000 = ((fn28()) ? 1 : 0);
      if (var3 != null) {
         if (var10000 == 0) {
            return var0;
         }

         var10000 = var0;
      }

      return UtilHelper3_2.fn1(var10000, fn1(var1, UtilHelper3_2.fn10(var0)), var2);
   }

   static {
      long var0 = 6541431311388675642L;
      long var10002 = -7162999638617715003L ^ var0;
      byte var10001 = -1;
      longVal1 = var10002;
   }
}
