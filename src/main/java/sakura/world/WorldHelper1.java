package sakura.world;

import java.awt.Shape;
import java.awt.geom.PathIterator;
import java.util.List;
import sakura.module.Module;

public final class WorldHelper1 {
   private static String[] arr1;
   private static final long[] arr2;
   private static final Integer[] arr3;

   private WorldHelper1() {
   }

   public static void fn1(Shape var0, List<Float> var1) {
      PathIterator var3 = var0.getPathIterator(null, 1.5);
      float[] var4 = new float[fn3(23899, 1641593188273479562L)];
      String[] var10000 = fn70();
      float var5 = 0.0F;
      String[] var2 = var10000;
      float var6 = 0.0F;
      float var7 = 0.0F;
      float var8 = 0.0F;

      while (!var3.isDone()) {
         int var10 = var1.size();
         if (var2 == null) {
            if (var10 >= 32768) {
               break;
            }

            var10 = var3.currentSegment(var4);
         }

         label50: {
            int var9 = var10;
            int var11 = var9;
            if (var2 == null) {
               if (var9 == 0) {
                  var5 = var7 = var4[0];
                  var6 = var8 = var4[1];
                  if (var2 == null) {
                     break label50;
                  }

                  Module.fn2(new int[4]);
               }

               var11 = var9;
            }

            byte var10001 = 1;
            if (var2 == null) {
               if (var11 == 1) {
                  fn1(var1, var5, var6, var4[0], var4[1]);
                  var5 = var4[0];
                  var6 = var4[1];
                  if (var2 == null) {
                     break label50;
                  }
               }

               var11 = var9;
               var10001 = 4;
            }

            if (var11 == var10001) {
               fn1(var1, var5, var6, var7, var8);
               var5 = var7;
               var6 = var8;
            }
         }

         var3.next();
         if (var2 != null) {
            break;
         }
      }
   }

   private static void fn1(List<Float> var0, float var1, float var2, float var3, float var4) {
      String[] var5 = fn70();
      if (var5 == null && !(Math.abs(var1 - var3) + Math.abs(var2 - var4) < 0.05)) {
         var0.add(var1);
         var0.add(var2);
         var0.add(var3);
         var0.add(var4);
      }
   }

   public static float[] fn1(List<Float> var0, int var1, int var2) {
      float[] var6 = null;
      String[] var10000 = fn70();
      float[] var4 = new float[var0.size()];
      String[] var3 = var10000;
      int var5 = 0;

      while (true) {
         if (var5 < var4.length) {
            var6 = var4;
            if (var3 != null) {
               break;
            }

            float var10002 = (Float)var0.get(var5);
            int var10003 = var5 % 2;
            if (var3 == null) {
               var10003 = var10003 == 0 ? var1 : var2;
            }

            var4[var5] = var10002 / var10003;
            var5++;
            if (var3 == null) {
               continue;
            }
         }

         var6 = var4;
         break;
      }

      return var6;
   }

   public static void fn2(String[] var0) {
      arr1 = var0;
   }

   public static String[] fn70() {
      return arr1;
   }

   static {
      long var0 = 4925854888353389389L;
      long[] var6 = new long[2];
      int var3 = 0;
      fn2(null);
      String var4 = "à\u0002Ë\u0088\u0097Ñ\u0004Áä¦\u0005\u0012 Õ\u0096\u0091";
      int var5 = "à\u0002Ë\u0088\u0097Ñ\u0004Áä¦\u0005\u0012 Õ\u0096\u0091".length();
      int var2 = 0;
      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var10001 = var3++;
         long var10004 = (
               (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L
            )
            ^ var0;
         byte var10003 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      arr2 = var6;
      arr3 = new Integer[2];
   }

   private static int fn3(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 721;
      if (arr3[var3] == null) {
         arr3[var3] = (int)(arr2[var3] ^ var1);
      }

      return arr3[var3];
   }
}
