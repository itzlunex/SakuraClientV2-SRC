package sakura.core;

import net.minecraft.class_1297;
import net.minecraft.class_310;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.net.SubCategory;

public final class AutoClicker extends CoreHelper40 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("CPS", 12.0, 1.0, 20.0, 1.0));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Cooldown", 0.9, 0.5, 1.0, 0.05));
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Only On Target", true));
   private final EventHelper2 field4 = this.fn1(new EventHelper2("Weapon Only", true));
   private long longVal1;

   public AutoClicker() {
      super("Auto Clicker", "Clicks at a steady rate while attack is held", SubCategory.field19);
   }

   @Override
   public void fn75() {
      class_1297 var6 = null;
      Module[] var1 = Category.fn120();
      if (CoreHelper76.fn293() != null) {
         class_310 var10000 = CoreHelper76.fn292();
         if (var1 != null) {
            if (var10000.field_1761 == null) {
               return;
            }

            var10000 = CoreHelper76.fn292();
         }

         boolean var5 = var10000.field_1690.field_1886.method_1434();
         if (var1 != null) {
            if (!var5) {
               return;
            }

            var5 = this.field4.fn705();
         }

         label55:
         if (var1 != null) {
            if (var5) {
               var5 = CoreHelper76.fn2(CoreHelper76.fn293().method_6047());
               if (var1 == null) {
                  break label55;
               }

               if (!var5) {
                  return;
               }
            }

            var5 = CoreHelper76.fn1(CoreHelper76.fn293(), this.field2.fn718());
         }

         if (var5) {
            long var2 = System.currentTimeMillis();
            if (var2 - this.longVal1 >= (long)(1000.0 / Math.max(1.0, (double)this.field1.fn718()))) {
               class_1297 var4;
               label44: {
                  var4 = CoreHelper76.fn292().field_1692;
                  if (this.field3.fn705()) {
                     var6 = var4;
                     if (var1 == null) {
                        break label44;
                     }

                     if (var4 == null) {
                        return;
                     }
                  }

                  var6 = var4;
               }

               label36: {
                  label35: {
                     if (var1 != null) {
                        if (var6 == null) {
                           break label35;
                        }

                        var6 = var4;
                     }

                     CoreHelper76.fn5(var6);
                     if (var1 != null) {
                        break label36;
                     }
                  }

                  CoreHelper76.fn295();
               }

               this.longVal1 = var2;
            }
         }
      }
   }
}
