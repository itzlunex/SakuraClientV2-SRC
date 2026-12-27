package sakura.render;

import java.util.function.BiPredicate;
import net.minecraft.class_243;
import sakura.module.Module;

public final class RenderHelper1_2 {
   private RenderHelper1_2() {
   }

   public static class_243 fn1(int var0, int var1, int var2, int var3, BiPredicate<Integer, Integer> var4) {
      int var6 = var0;
      int var7 = var1;
      Module[] var10000 = LyricsRenderEngine.fn693();
      double var8 = (double)var0 + 0.5;
      Module[] var5 = var10000;
      double var10 = (double)var1 + 0.5;
      byte var19 = (byte)((var4.test(var0, var1)) ? 1 : 0);
      if (var5 == null) {
         if (var19 == 0) {
            return null;
         }

         var19 = 0;
      }

      int var12 = var19;

      while (true) {
         if (var12 < 4) {
            int var13 = fn1(var6, var7, -1, 0, var3, var4);
            int var14 = fn1(var6, var7, 1, 0, var3, var4);
            int var15 = fn1(var6, var7, 0, -1, var3, var4);
            int var16 = fn1(var6, var7, 0, 1, var3, var4);
            int var20 = var13;
            if (var5 == null) {
               if (var13 < 0) {
                  break;
               }

               var20 = var14;
            }

            if (var5 == null) {
               if (var20 < 0) {
                  break;
               }

               var20 = var15;
            }

            if (var5 == null) {
               if (var20 < 0) {
                  break;
               }

               var20 = var16;
            }

            if (var5 == null) {
               if (var20 < 0) {
                  break;
               }

               var20 = var13 + var14;
            }

            label94: {
               byte var10001 = 8;
               if (var5 == null) {
                  if (var20 < 8) {
                     break;
                  }

                  var20 = var15 + var16;
                  if (var5 != null) {
                     break label94;
                  }

                  var10001 = 8;
               }

               if (var20 < var10001) {
                  break;
               }

               var8 = (double)var6 + (double)(var14 - var13) * 0.5 + 0.5;
               var10 = (double)var7 + (double)(var16 - var15) * 0.5 + 0.5;
               var20 = (int)Math.floor(var8);
            }

            int var17 = var20;
            int var18 = (int)Math.floor(var10);
            int var21 = ((var4.test(var17, var18)) ? 1 : 0);
            if (var5 == null) {
               if (var21 == 0) {
                  return null;
               }

               var21 = var17;
            }

            label56:
            if (var5 == null) {
               if (var21 == var6) {
                  var21 = var18;
                  if (var5 != null) {
                     break label56;
                  }

                  if (var18 == var7) {
                     return new class_243(var8, (double)(var2 + 1), var10);
                  }
               }

               var6 = var17;
               var21 = var18;
            }

            var7 = var21;
            var12++;
            if (var5 == null) {
               continue;
            }
         }

         return new class_243(var8, (double)(var2 + 1), var10);
      }

      return null;
   }

   private static int fn1(int var0, int var1, int var2, int var3, int var4, BiPredicate<Integer, Integer> var5) {
      int var8 = 0;
      Module[] var10000 = LyricsRenderEngine.fn693();
      int var7 = 1;
      Module[] var6 = var10000;

      while (true) {
         if (var7 <= var4) {
            var8 = ((var5.test(var0 + var2 * var7, var1 + var3 * var7)) ? 1 : 0);
            if (var6 != null) {
               break;
            }

            if (var6 != null) {
               return var8;
            }

            if (var8 == 0) {
               return var7 - 1;
            }

            var7++;
            if (var6 == null) {
               continue;
            }
         }

         var8 = -1;
         break;
      }

      return var8;
   }
}
