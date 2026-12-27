package sakura.module;

import sakura.core.Category;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;
import sakura.util.UtilHelper5;

public class FullBright extends ModuleHelper6 {
   public static FullBright field1;
   public final EventHelper3 field2 = this.fn1(new EventHelper3("Mode", "Gamma", "Gamma", "Night Vision"));
   public final NumberSetting field3 = this.fn1(new NumberSetting("Strength", 1.0, 0.1, 1.0, 0.05));
   public final EventHelper2 field4 = this.fn1(new EventHelper2("Smooth Fade", true));
   private final UtilHelper5 field5 = new UtilHelper5(0.0F, 5.0F);

   public FullBright() {
      super("Full Bright", "Bright visibility without torches", Category.field2, SubCategory.field28);
      field1 = this;
   }

   @Override
   public String fn84() {
      return this.field2.fn724();
   }

   public static boolean fn335() {
      Module[] var0 = Category.fn120();
      FullBright var10000 = field1;
      if (var0 != null) {
         if (field1 == null) {
            return false;
         }

         var10000 = field1;
      }

      int var1 = ((var10000.field2.fn98("Gamma")) ? 1 : 0);
      if (var0 != null) {
         if (var1 == 0) {
            return false;
         }

         float var2;
         var1 = (var2 = fn337() - 0.001F) == 0.0F ? 0 : (var2 < 0.0F ? -1 : 1);
      }

      if (var0 == null) {
         return (var1 != 0);
      } else {
         return (var1 > 0);
      }
   }

   public static boolean fn336() {
      Module[] var0 = Category.fn120();
      FullBright var10000 = field1;
      if (var0 != null) {
         if (field1 == null) {
            return false;
         }

         var10000 = field1;
      }

      int var1 = ((var10000.field2.fn98("Night Vision")) ? 1 : 0);
      if (var0 != null) {
         if (var1 == 0) {
            return false;
         }

         float var2;
         var1 = (var2 = fn337() - 0.001F) == 0.0F ? 0 : (var2 < 0.0F ? -1 : 1);
      }

      if (var0 == null) {
         return (var1 != 0);
      } else {
         return (var1 > 0);
      }
   }

   public static float fn337() {
      Module[] var0 = Category.fn120();
      FullBright var10000 = field1;
      if (var0 != null) {
         if (field1 == null) {
            return 0.0F;
         }

         var10000 = field1;
      }

      float var1 = var10000.fn273() ? 1.0F : 0.0F;
      var10000 = field1;
      if (var0 != null) {
         if (!field1.field4.fn705()) {
            field1.field5.fn6(var1);
            if (var0 != null) {
               return field1.field3.fn718() * var1;
            }
         }

         var10000 = field1;
      }

      float var2 = var10000.field5.fn5(var1);
      return field1.field3.fn718() * var2;
   }
}
