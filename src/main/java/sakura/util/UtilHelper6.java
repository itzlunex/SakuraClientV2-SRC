package sakura.util;

import net.minecraft.class_4587;
import net.minecraft.class_7833;

public final class UtilHelper6 {
   private static float floatVal1;
   private static long longVal1;

   private UtilHelper6() {
   }

   public static void fn11(float var0) {
      floatVal1 = Math.min(1.5F, floatVal1 + var0);
   }

   public static void fn1(class_4587 var0) {
      label26: {
         int[] var1;
         float var5;
         label29: {
            var1 = UtilHelper3_2.fn69();
            long var6;
            int var10000 = (var6 = longVal1 - UtilHelper1.fn17()) == 0L ? 0 : (var6 < 0L ? -1 : 1);
            if (var1 != null) {
               if (var10000 != 0) {
                  longVal1 = UtilHelper1.fn17();
                  floatVal1 = floatVal1 * (float)Math.exp(-5.5 * UtilHelper1.fn18());
               }

               var5 = floatVal1;
               if (var1 == null) {
                  break label29;
               }

               float var7;
               var10000 = (var7 = floatVal1 - 0.002F) == 0.0F ? 0 : (var7 < 0.0F ? -1 : 1);
            }

            if (var10000 >= 0) {
               break label26;
            }

            var5 = 0.0F;
         }

         floatVal1 = var5;
         if (var1 != null) {
            return;
         }
      }

      double var2 = UtilHelper1.fn19();
      float var4 = floatVal1;
      var0.method_46416((float)Math.sin(var2 * 47.0) * 0.035F * var4, (float)Math.sin(var2 * 53.0 + 1.0) * 0.035F * var4, 0.0F);
      var0.method_22907(class_7833.field_40718.rotationDegrees((float)Math.sin(var2 * 41.0) * 1.4F * var4));
   }

   static {
      long var2 = 5245783728826724908L;
      long var10002 = -5245783728826724909L ^ var2;
      byte var10001 = -1;
      long var0 = var10002;
      longVal1 = var0;
   }
}
