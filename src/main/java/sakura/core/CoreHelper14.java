package sakura.core;

import net.minecraft.class_310;
import net.minecraft.class_634;
import sakura.module.Module;

public final class CoreHelper14 {
   private CoreHelper14() {
   }

   public static void fn18(String var0) {
      Module[] var1 = Category.fn120();

      try {
         class_634 var2 = class_310.method_1551().method_1562();
         class_634 var10000 = var2;
         if (var1 != null) {
            if (var2 == null) {
               return;
            }

            var10000 = var2;
         }

         var10000.method_45729(var0);
      } catch (Throwable var3) {
      }
   }

   private static Throwable fn9(Throwable var0) {
      return var0;
   }
}
