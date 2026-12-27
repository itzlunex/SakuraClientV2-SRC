package sakura.module;
import net.minecraft.class_310;

import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_638;
import net.minecraft.class_746;
import sakura.core.Category;
import sakura.event.EventHelper3;
import sakura.net.SubCategory;

public final class Ghosthitbox extends CombatModule {
   public final EventHelper3 field1 = this.fn1("Side", new String[]{"Left", "Right"});
   public class_1657 mcObj1;
   public class_746 mcObj2;
   private static final long longVal1;

   public Ghosthitbox() {
      super(
         "Ghosthitbox", "Step three blocks sideways after a melee hit if the path is clear. The first hit still counts.", Category.field8, SubCategory.field23
      );
   }

   @Override
   public void fn76() {
      this.mcObj1 = null;
      this.mcObj2 = null;
   }

   @Override
   public void fn75() {
      boolean var22 = false;
      class_746 var20 = null;
      Module[] var1 = Category.fn120();
      class_1657 var10000 = this.mcObj1;
      if (var1 != null) {
         if (this.mcObj1 == null) {
            return;
         }

         var10000 = this.mcObj1;
      }

      class_1657 var2 = var10000;
      class_746 var3 = this.mcObj2;
      this.mcObj1 = null;
      this.mcObj2 = null;
      if (var3 == fn305()) {
         boolean var19 = fn308();
         if (var1 != null) {
            if (!var19) {
               return;
            }

            var19 = var3.method_5765();
         }

         if (var1 != null) {
            if (var19) {
               return;
            }

            var19 = var2.method_31481();
         }

         label92: {
            if (var1 != null) {
               if (var19) {
                  return;
               }

               var20 = var3;
               if (var1 == null) {
                  break label92;
               }

               var19 = var3.method_24828();
            }

            if (!var19) {
               return;
            }

            var20 = var3;
         }

         double var4 = Math.toRadians(var20.method_36454());
         double var6 = this.field1.fn98("Left") ? 1.0 : -1.0;
         double var8 = var6 * Math.cos(var4);
         double var10 = var6 * Math.sin(var4);
         double var12 = Math.hypot(var8, var10);
         if (!(var12 < 0.001)) {
            class_243 var14 = new class_243(3.0 * var8 / var12, 0.0, 3.0 * var10 / var12);
            class_243 var15 = var3.method_73189().method_1019(var14);
            class_638 var16 = class_310.method_1551().field_1687;
            byte var21 = (byte)((var16.method_8621().method_11952(class_2338.method_49638(var15))) ? 1 : 0);
            if (var1 != null) {
               if (var21 == 0) {
                  return;
               }

               var21 = 1;
            }

            int var17 = var21;

            label53: {
               while (var17 <= (int)longVal1) {
                  class_238 var18 = var3.method_5829().method_997(var14.method_1021(var17 / 12.0));
                  if (var1 != null) {
                     var22 = var16.method_8587(var3, var18);
                     if (var1 == null) {
                        break label53;
                     }

                     if (!var22) {
                        return;
                     }

                     var17++;
                  }

                  if (var1 == null) {
                     break;
                  }
               }

               var22 = var16.method_8587(var3, var3.method_5829().method_997(var14.method_1031(0.0, -0.1, 0.0)));
            }

            if (!var22) {
               var3.method_33574(var15);
            }
         }
      }
   }

   static {
      long var0 = 9184029606412533805L;
      long var10002 = -3764398137840254943L ^ var0;
      byte var10001 = -1;
      longVal1 = var10002;
   }
}
