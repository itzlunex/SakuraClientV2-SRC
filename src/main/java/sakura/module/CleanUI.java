package sakura.module;

import sakura.core.Category;
import sakura.net.SubCategory;

public class CleanUI extends ModuleHelper74 {
   public static CleanUI field1;

   public CleanUI() {
      super("Clean UI", "Hide the HUD for clean screenshots", Category.field5, SubCategory.field2);
      field1 = this;
   }

   @Override
   public boolean fn127() {
      return false;
   }

   public static boolean fn81() {
      Module[] var0 = Category.fn120();
      CleanUI var10000 = field1;
      if (var0 != null) {
         if (field1 == null) {
            return false;
         }

         var10000 = field1;
      }

      boolean var1 = var10000.fn273();
      return var0 == null ? var1 : var1;
   }
}
