package sakura.core;

import java.util.Iterator;
import java.util.Optional;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_310;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.net.SubCategory;
import sakura.ui.UiHelper2;

public final class SilentHitboxes extends CoreHelper74 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Margin", 0.25, 0.05, 1.0, 0.05));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Range", 3.0, 1.0, 3.0, 0.1));

   public SilentHitboxes() {
      super("Silent Hitboxes", "Redirects a near-miss into a real hitbox through normal rotation updates and a separate camera view", SubCategory.field19);
   }

   public class_1297 fn263() {
      class_1297 var12 = null;
      class_1297 var14 = null;
      Module[] var1 = Category.fn120();
      if (this.fn273()) {
         class_310 var10000 = mcObj1;
         if (var1 != null) {
            if (mcObj1.field_1724 == null) {
               return null;
            }

            var10000 = mcObj1;
         }

         if (var10000.field_1687 != null) {
            class_1297 var2 = null;
            double var3 = Double.MAX_VALUE;
            class_243 var5 = mcObj1.field_1724.method_33571();
            class_243 var6 = mcObj1.field_1724.method_5828(1.0F).method_1021(Math.min((double)this.field2.fn718(), mcObj1.field_1724.method_55755()));
            Iterator var7 = mcObj1.field_1687.method_18112().iterator();

            while (true) {
               if (var7.hasNext()) {
                  class_1297 var8 = (class_1297)var7.next();
                  var12 = var8;
                  if (var1 == null) {
                     break;
                  }

                  label64: {
                     label65: {
                        boolean var13 = CoreHelper76.fn1(
                           var8, true, false, false, true, Math.min((double)this.field2.fn718(), mcObj1.field_1724.method_55755())
                        );
                        if (var1 != null) {
                           if (!var13) {
                              break label64;
                           }

                           var14 = var8;
                           if (var1 == null) {
                              break label65;
                           }

                           var13 = UiHelper2.fn7(var8, 90.0F);
                        }

                        if (!var13) {
                           break label64;
                        }

                        var14 = var8;
                     }

                     Optional var9 = var14.method_5829().method_1014(this.field1.fn718()).method_992(var5, var5.method_1019(var6));
                     label35:
                     if (var9.isPresent()) {
                        double var10 = var5.method_1025((class_243)var9.get());
                        double var15 = var10;
                        if (var1 != null) {
                           if (!(var10 < var3)) {
                              break label35;
                           }

                           var15 = var10;
                        }

                        var3 = var15;
                        var2 = var8;
                     }
                  }

                  if (var1 != null) {
                     continue;
                  }
               }

               var12 = var2;
               break;
            }

            return var12;
         }
      }

      return null;
   }
}
