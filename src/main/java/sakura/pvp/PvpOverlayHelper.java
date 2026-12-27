package sakura.pvp;

import net.minecraft.class_332;
import sakura.config.ConfigHelper1;

public final class PvpOverlayHelper {
   public static void fn1(class_332 var0, float var1, float var2, float var3, int var4) {
      int var5 = PvpHelper1.fn3();
      float var12;
      int var10000 = (var12 = var3 - 0.0F) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
      if (var5 != 0) {
         if (var10000 <= 0) {
            return;
         }

         var10000 = var4 >>> 24;
      }

      if (var10000 != 0) {
         float var6 = var3 / 128.0F;
         int var7 = var4 & 0xFF000000 | 16777215;
         ConfigHelper1.fn1(var0, var1 + 10.0F * var6, var2 + 10.0F * var6, 108.0F * var6, 108.0F * var6, 54.0F * var6, 5.0F * var6, var7);
         ConfigHelper1.fn1(var0, var1 + 41.0F * var6, var2 + 41.0F * var6, 46.0F * var6, 46.0F * var6, 23.0F * var6, 5.0F * var6, var7);

         for (int[] var11 : new int[][]{{36, 28, 12, 4}, {82, 30, 4, 11}, {21, 69, 10, 4}, {94, 78, 4, 10}, {53, 99, 12, 4}}) {
            ConfigHelper1.fn1(var0, var1 + var11[0] * var6, var2 + var11[1] * var6, var11[2] * var6, var11[3] * var6, 2.0F * var6, var7);
            if (var5 == 0) {
               break;
            }
         }
      }
   }
}
