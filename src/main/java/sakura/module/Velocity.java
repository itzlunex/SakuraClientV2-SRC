package sakura.module;

import net.minecraft.class_243;
import sakura.core.Category;
import sakura.core.CoreHelper23;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;
import sakura.ui.UiHelper3_2;

public final class Velocity extends CoreHelper23 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Horizontal", 0.0, 0.0, 100.0, 5.0, "%"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Vertical", 100.0, 0.0, 100.0, 5.0, "%"));
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Explosions", false));

   public Velocity() {
      super("Velocity", "Scales server-applied velocity changes for your own player", SubCategory.field19);
   }

   public class_243 fn3(class_243 var1, class_243 var2) {
      return this.fn273()
         ? new class_243(
            UiHelper3_2.fn11(var1.field_1352, var2.field_1352, this.field1.fn718()),
            UiHelper3_2.fn11(var1.field_1351, var2.field_1351, this.field2.fn718()),
            UiHelper3_2.fn11(var1.field_1350, var2.field_1350, this.field1.fn718())
         )
         : var2;
   }

   public class_243 fn4(class_243 var1) {
      Module[] var2 = Category.fn120();
      boolean var10000 = this.fn273();
      if (var2 != null) {
         if (!var10000) {
            return var1;
         }

         var10000 = this.field3.fn705();
      }

      return var10000
         ? new class_243(
            UiHelper3_2.fn8(var1.field_1352, this.field1.fn718()),
            UiHelper3_2.fn8(var1.field_1351, this.field2.fn718()),
            UiHelper3_2.fn8(var1.field_1350, this.field1.fn718())
         )
         : var1;
   }
}
