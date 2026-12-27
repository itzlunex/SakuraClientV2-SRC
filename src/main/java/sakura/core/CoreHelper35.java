package sakura.core;

import java.util.function.BooleanSupplier;
import sakura.module.Module;

public final class CoreHelper35 {
   public static final BooleanSupplier field1 = () -> false;

   private CoreHelper35() {
   }

   private static float fn28(float var0) {
      Module[] var1 = Category.fn120();
      float var10000 = var0;
      if (var1 != null) {
         if (Float.isFinite(var0)) {
            float var2 = var0 % 360.0F;
            float var5;
            int var3 = (var5 = var2 - 180.0F) == 0.0F ? 0 : (var5 < 0.0F ? -1 : 1);
            if (var1 != null) {
               if (var3 >= 0) {
                  var2 -= 360.0F;
               }

               if (var1 == null) {
                  return var2;
               }

               float var6;
               var3 = (var6 = var2 - -180.0F) == 0.0F ? 0 : (var6 < 0.0F ? -1 : 1);
            }

            if (var3 < 0) {
               var2 += 360.0F;
            }

            return var2;
         }

         var10000 = 0.0F;
      }

      return var10000;
   }

   public static float fn29(float var0) {
      Module[] var1 = Category.fn120();
      float var10000 = var0;
      if (var1 != null) {
         var10000 = Float.isFinite(var0) ? Math.max(-90.0F, Math.min(90.0F, var0)) : 0.0F;
      }

      return var10000;
   }

   public static float fn30(float var0) {
      return fn28(var0);
   }
}
