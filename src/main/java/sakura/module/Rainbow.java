package sakura.module;

import sakura.core.Category;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;

public class Rainbow extends ModuleHelper45 {
   public static Rainbow field1;
   public final NumberSetting field2 = this.fn1(new NumberSetting("Speed", 1.0, 0.1, 5.0, 0.1, "x"));
   public final NumberSetting field3 = this.fn1(new NumberSetting("Spread", 0.35, 0.0, 1.0, 0.05));
   public final NumberSetting field4 = this.fn1(new NumberSetting("Saturation", 0.7, 0.2, 1.0, 0.05));
   public final NumberSetting field5 = this.fn1(new NumberSetting("Brightness", 1.0, 0.4, 1.0, 0.05));
   public final EventHelper2 field6 = this.fn1(new EventHelper2("Sky & Fog", true));
   public final NumberSetting field7 = this.fn1(new NumberSetting("Sky Strength", 0.6, 0.1, 1.0, 0.05));
   public final EventHelper2 field8 = this.fn1(new EventHelper2("Clouds", true));

   public Rainbow() {
      super("Rainbow", "Cycle colors across effects, sky, aurora, fog, HUD and menus", Category.field5, SubCategory.field25);
      field1 = this;
      this.field7.fn1(this.field6::fn705);
   }

   public static boolean fn141() {
      Module[] var0 = Category.fn120();
      Rainbow var10000 = field1;
      if (var0 != null) {
         if (field1 == null) {
            return false;
         }

         var10000 = field1;
      }

      boolean var1 = var10000.fn273();
      return var0 == null ? var1 : var1;
   }

   public static boolean fn142() {
      Module[] var0 = Category.fn120();
      boolean var10000 = fn141();
      if (var0 != null) {
         if (!var10000) {
            return false;
         }

         var10000 = field1.field6.fn705();
      }

      return var0 == null ? var10000 : var10000;
   }

   public static boolean fn143() {
      Module[] var0 = Category.fn120();
      boolean var10000 = fn141();
      if (var0 != null) {
         if (!var10000) {
            return false;
         }

         var10000 = field1.field8.fn705();
      }

      return var0 == null ? var10000 : var10000;
   }
}
