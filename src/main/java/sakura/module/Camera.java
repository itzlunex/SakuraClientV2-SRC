package sakura.module;

import sakura.core.Category;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;

public class Camera extends ModuleHelper33 {
   public static Camera field1;
   public final NumberSetting field2 = this.fn1(new NumberSetting("Distance", 4.0, 1.0, 20.0, 0.5));

   public Camera() {
      super("Camera", "Third-person camera distance", Category.field3, SubCategory.field32);
      field1 = this;
   }

   public static float fn20(float var0) {
      Module[] var1 = Category.fn120();
      Camera var10000 = field1;
      if (var1 != null) {
         if (field1 == null) {
            return var0;
         }

         var10000 = field1;
      }

      if (var1 == null) {
         return var10000.field2.fn718() * (var0 / 4.0F);
      } else {
         return var10000.fn273() ? field1.field2.fn718() * (var0 / 4.0F) : var0;
      }
   }
}
