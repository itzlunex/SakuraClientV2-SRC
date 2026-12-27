package sakura.module;

import net.minecraft.class_310;
import net.minecraft.class_746;
import sakura.core.Category;
import sakura.core.CoreHelper51;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;
import sakura.ui.UiHelper3_2;

public final class Speed extends CoreHelper51 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Multiplier", 1.5, 1.0, 5.0, 0.05, "x"));

   public Speed() {
      super("Speed", "Multiplies ordinary land and air movement acceleration without changing game tick rate", SubCategory.field19);
   }

   public float fn33(float var1) {
      Module[] var10000 = Category.fn120();
      class_746 var3 = mcObj1.field_1724;
      Module[] var2 = var10000;
      if (this.fn273() && var3 != null) {
         class_310 var4 = mcObj1;
         if (var2 != null) {
            if (mcObj1.field_1687 == null) {
               return var1;
            }

            var4 = mcObj1;
         }

         if (var2 != null) {
            if (var4.field_1755 != null) {
               return var1;
            }

            var4 = mcObj1;
         }

         boolean var5 = var4.method_1569();
         if (var2 != null) {
            if (!var5) {
               return var1;
            }

            var5 = var3.method_5799();
         }

         if (var2 != null) {
            if (var5) {
               return var1;
            }

            var5 = var3.method_6101();
         }

         if (var2 != null) {
            if (var5) {
               return var1;
            }

            var5 = var3.method_5765();
         }

         if (var2 != null) {
            if (var5) {
               return var1;
            }

            var5 = var3.method_6128();
         }

         if (var2 != null) {
            if (var5) {
               return var1;
            }

            var5 = var3.method_31549().field_7479;
         }

         if (!var5) {
            return UiHelper3_2.fn2(var1, this.field1.fn718());
         }
      }

      return var1;
   }
}
