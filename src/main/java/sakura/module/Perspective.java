package sakura.module;
import net.minecraft.class_310;

import net.minecraft.class_5498;
import sakura.core.Category;
import sakura.event.EventHelper3;
import sakura.net.SubCategory;

public class Perspective extends ModuleHelper57 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Mode", "Back", "Back", "Front"));
   private class_5498 mcObj1;
   private String str1;

   public Perspective() {
      super("Perspective", "A keybind for third-person perspective", Category.field3, SubCategory.field32);
   }

   @Override
   public String fn84() {
      return this.field1.fn724();
   }

   @Override
   public void fn73() {
      if (class_310.method_1551().field_1690 != null) {
         this.mcObj1 = class_310.method_1551().field_1690.method_31044();
         this.str1 = null;
         this.fn75();
      }
   }

   @Override
   public void fn75() {
      Module[] var1 = Category.fn120();
      if (class_310.method_1551().field_1690 != null) {
         label33: {
            Perspective var10000 = this;
            if (var1 != null) {
               if (this.mcObj1 != null) {
                  break label33;
               }

               var10000 = this;
            }

            var10000.mcObj1 = class_310.method_1551().field_1690.method_31044();
         }

         boolean var2 = Freecam.fn255();
         if (var1 != null) {
            if (var2) {
               return;
            }

            var2 = this.field1.fn724().equals(this.str1);
         }

         if (!var2) {
            class_310.method_1551().field_1690.method_31043(this.field1.fn98("Front") ? class_5498.field_26666 : class_5498.field_26665);
            this.str1 = this.field1.fn724();
         }
      }
   }

   @Override
   public void fn76() {
      Perspective var10000;
      label15: {
         Module[] var1 = Category.fn120();
         if (class_310.method_1551().field_1690 != null) {
            var10000 = this;
            if (var1 == null) {
               break label15;
            }

            if (this.mcObj1 != null) {
               class_310.method_1551().field_1690.method_31043(this.mcObj1);
            }
         }

         this.str1 = null;
         var10000 = this;
      }

      var10000.mcObj1 = null;
   }
}
