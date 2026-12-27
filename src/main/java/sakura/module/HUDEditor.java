package sakura.module;

import net.minecraft.class_310;
import sakura.core.Category;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;
import sakura.screen.HudEditorScreen;

public class HUDEditor extends ModuleHelper65 {
   public static HUDEditor field1;
   public final NumberSetting field2 = this.fn1(new NumberSetting("Snap Size", 4.0, 0.0, 12.0, 1.0, "px"));
   public final EventHelper2 field3 = this.fn1(new EventHelper2("Show Names", true));

   public HUDEditor() {
      super("HUD Editor", "Arrange HUD elements; assign a keybind for quick access", Category.field5, SubCategory.field15);
      field1 = this;
   }

   @Override
   public boolean fn127() {
      return false;
   }

   @Override
   public void fn274() {
      Module[] var1 = Category.fn120();
      boolean var10001 = this.fn273();
      if (var1 != null) {
         var10001 = !var10001;
      }

      this.fn1(var10001, false);
   }

   @Override
   public void fn73() {
      label23: {
         Module[] var1 = Category.fn120();
         class_310 var10000 = mcObj1;
         if (var1 != null) {
            if (mcObj1.field_1729 == null) {
               break label23;
            }

            var10000 = mcObj1;
         }

         if (var1 != null) {
            if (var10000.field_1690 == null) {
               break label23;
            }

            var10000 = mcObj1;
         }

         var10000.method_1507(new HudEditorScreen(null));
      }

      this.fn1(false, false);
   }

   public static float fn87() {
      Module[] var0 = Category.fn120();
      HUDEditor var10000 = field1;
      if (var0 != null) {
         if (field1 == null) {
            return 4.0F;
         }

         var10000 = field1;
      }

      return var10000.field2.fn718();
   }

   public static boolean fn81() {
      Module[] var0 = Category.fn120();
      HUDEditor var10000 = field1;
      if (var0 != null) {
         if (field1 == null) {
            return true;
         }

         var10000 = field1;
      }

      boolean var1 = var10000.field3.fn705();
      return var0 == null ? var1 : var1;
   }
}
