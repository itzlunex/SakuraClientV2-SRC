package sakura.core;

import sakura.module.Module;

public final class CoreHelper28_2 {
   private static long[] arr1;
   private static Integer[] arr2;

   private CoreHelper28_2() {
   }

   public static double[] fn1(double var0, double var2, double var4, double var6, int var8, double var9) {
      Module[] var11 = Category.fn120();
      int var10000 = ((Double.isFinite(var0)) ? 1 : 0);
      if (var11 != null) {
         if (var10000 == 0) {
            return null;
         }

         var10000 = ((Double.isFinite(var2)) ? 1 : 0);
      }

      if (var11 != null) {
         if (var10000 == 0) {
            return null;
         }

         var10000 = ((Double.isFinite(var4)) ? 1 : 0);
      }

      if (var11 != null) {
         if (var10000 == 0) {
            return null;
         }

         double var24;
         var10000 = (var24 = var4 - 0.05) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
      }

      if (var11 != null) {
         if (var10000 <= 0) {
            return null;
         }

         var10000 = var8;
      }

      if (var10000 >= 1) {
         double var12 = Math.hypot(var0, var2);
         double var22 = var12;
         double var10001 = 1.0E-8;
         if (var11 != null) {
            if (var12 < 1.0E-8) {
               return null;
            }

            var22 = Math.tan(Math.toRadians(Math.max(30.0, Math.min(150.0, var6))) * 0.5) * Math.max(0.5, Math.min(4.0, var9));
            var10001 = var8;
         }

         double var14 = var22 / var10001;
         double var16 = -var2 / var12;
         double var18 = var0 / var12;
         double var20 = 0.1;
         double[] var23 = new double[fn7(675, 6103867672171207796L)];
         var23[0] = var16 * var20 * var14;
         var23[1] = var18 * var20 * var14;
         var23[2] = var20;
         var23[3] = -var16 * var20 * var14;
         var23[4] = -var18 * var20 * var14;
         var23[5] = var20;
         var23[6] = var0 - var16 * var4 * var14;
         var23[7] = var2 - var18 * var4 * var14;
         var23[8] = var4;
         var23[9] = var0 + var16 * var4 * var14;
         var23[10] = var2 + var18 * var4 * var14;
         var23[11] = var4;
         return var23;
      } else {
         return null;
      }
   }

   static {
      label999: {
      long var0 = 8853832269713181680L;
      long[] var6 = new long[7];
      int var3 = 0;
      String var4 = "Ðt¢\u008cÊäW\u0088Z\f7\u0019\u001eÕ¾Þ´\u0088Ô\u0089³^£]¿'\u0095ù\u0087Q,ëòaE]Rò\u008fÄ";
      int var5 = "Ðt¢\u008cÊäW\u0088Z\f7\u0019\u001eÕ¾Þ´\u0088Ô\u0089³^£]¿'\u0095ù\u0087Q,ëòaE]Rò\u008fÄ".length();
      int var2 = 0;
      label20:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
         long var10002 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var13 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var13;
                  if (var2 >= var5) {
                     arr1 = var6;
                     arr2 = new Integer[7];
                     break label999;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "Ûzã²c»\u0088\u007f\u000e\t\n\u00994\u0083I\u008f";
                  var5 = "Ûzã²c»\u0088\u007f\u000e\t\n\u00994\u0083I\u008f".length();
                  var2 = 0;
            }

            int var10 = var2;
            var2 += 8;
            var7 = var4.substring(var10, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
            var10002 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var10003 = 0;
         }
      }
         }
   }

   private static int fn7(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24279;
      if (arr2[var3] == null) {
         arr2[var3] = (int)(arr1[var3] ^ var1);
      }

      return arr2[var3];
   }
}
