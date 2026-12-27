package sakura.module;

import sakura.core.Category;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;

public class AspectRatio extends ModuleHelper26 {
   public static AspectRatio field1;
   public final NumberSetting field2 = this.fn1(new NumberSetting("Ratio", 1.33, 0.5, 3.0, 0.01));

   public AspectRatio() {
      super("Aspect Ratio", "Adjust the rendered aspect ratio for a stretched view", Category.field3, SubCategory.field15);
      field1 = this;
   }

   @Override
   public String fn84() {
      return this.field2.fn717();
   }

   public static float fn31(float var0) {
      Module[] var1 = Category.fn120();
      AspectRatio var10000 = field1;
      if (var1 != null) {
         if (field1 == null) {
            return var0;
         }

         var10000 = field1;
      }

      if (var1 == null) {
         return var10000.field2.fn718();
      } else {
         return var10000.fn273() ? field1.field2.fn718() : var0;
      }
   }
}
