package sakura.module;

import net.minecraft.class_243;
import sakura.core.Category;
import sakura.core.CoreHelper64;
import sakura.core.CoreHelper76;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;

public final class AntiWeb extends CoreHelper64 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Mode", "Motion", "Motion", "Jump"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Speed", 4.0, 1.0, 4.0, 0.1));
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Only Moving", true));

   public AntiWeb() {
      super("Anti Web", "Adjusts cobweb drag at its source instead of multiplying already-cleared velocity", SubCategory.field19);
   }

   private boolean fn325() {
      Module[] var1 = Category.fn120();
      boolean var10000 = this.field3.fn705();
      if (var1 != null) {
         if (var10000) {
            var10000 = mcObj1.field_1690.field_1894.method_1434();
            if (var1 == null) {
               return var10000;
            }

            if (!var10000) {
               var10000 = mcObj1.field_1690.field_1881.method_1434();
               if (var1 == null) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = mcObj1.field_1690.field_1913.method_1434();
                  if (var1 == null) {
                     return var10000;
                  }

                  if (!var10000) {
                     var10000 = mcObj1.field_1690.field_1849.method_1434();
                     if (var1 == null) {
                        return var10000;
                     }

                     if (!var10000) {
                        return false;
                     }
                  }
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public boolean fn326() {
      Module[] var1 = Category.fn120();
      int var10000 = ((this.fn273()) ? 1 : 0);
      if (var1 != null) {
         if (var10000 == 0) {
            return false;
         }

         var10000 = ((this.fn325()) ? 1 : 0);
      }

      if (var1 != null) {
         if (var10000 == 0) {
            return false;
         }

         var10000 = ((this.field1.fn724().equals("Motion")) ? 1 : 0);
      }

      if (var1 != null) {
         if (var10000 == 0) {
            return false;
         }

         double var2;
         var10000 = (var2 = this.field2.fn718() - 3.99) == 0.0 ? 0 : (var2 < 0.0 ? -1 : 1);
      }

      if (var1 == null) {
         return (var10000 != 0);
      } else {
         return (var10000 >= 0);
      }
   }

   public class_243 fn8(class_243 var1) {
      Module[] var2 = Category.fn120();
      boolean var10000 = this.fn273();
      if (var2 != null) {
         if (!var10000) {
            return var1;
         }

         var10000 = this.fn325();
      }

      if (var2 != null) {
         if (!var10000) {
            return var1;
         }

         var10000 = this.field1.fn724().equals("Motion");
      }

      return var10000
         ? new class_243(Math.min(1.0, var1.field_1352 * this.field2.fn718()), var1.field_1351, Math.min(1.0, var1.field_1350 * this.field2.fn718()))
         : new class_243(var1.field_1352, Math.max(var1.field_1351, 0.15), var1.field_1350);
   }

   public boolean fn327() {
      Module[] var1 = Category.fn120();
      boolean var10000 = this.fn273();
      if (var1 != null) {
         if (!var10000) {
            return false;
         }

         var10000 = this.field1.fn724().equals("Jump");
      }

      if (var1 != null) {
         if (!var10000) {
            return false;
         }

         var10000 = this.fn325();
      }

      if (var1 != null) {
         if (!var10000) {
            return false;
         }

         var10000 = CoreHelper76.fn297();
      }

      return var1 == null ? var10000 : var10000;
   }
}
