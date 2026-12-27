package sakura.module;

import net.minecraft.class_310;
import sakura.core.Category;
import sakura.net.SubCategory;

public class Streamer extends ModuleHelper35 {
   public static Streamer field1;

   public Streamer() {
      super("Streamer", "Hide your name in the HUD by displaying 'Player'", Category.field5, SubCategory.field2);
      field1 = this;
   }

   public static boolean fn81() {
      Module[] var0 = Category.fn120();
      Streamer var10000 = field1;
      if (var0 != null) {
         if (field1 == null) {
            return false;
         }

         var10000 = field1;
      }

      boolean var1 = var10000.fn273();
      return var0 == null ? var1 : var1;
   }

   public static String fn28(String var0) {
      Module[] var1 = Category.fn120();
      if (fn81()) {
         if (var1 == null) {
            return var0;
         }

         if (var0 != null) {
            class_310 var2 = class_310.method_1551();
            if (var2.method_1548() != null) {
               if (var1 == null) {
                  return var0;
               }

               if (var0.equals(var2.method_1548().method_1676())) {
                  return "Player";
               }
            }

            return var0;
         }
      }

      return var0;
   }
}
