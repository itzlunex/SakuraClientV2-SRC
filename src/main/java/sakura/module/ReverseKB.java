package sakura.module;
import net.minecraft.class_310;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2743;
import net.minecraft.class_746;
import net.minecraft.class_8143;
import sakura.core.Category;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;

public final class ReverseKB extends Module {
   public static ReverseKB field1;
   private final NumberSetting field2 = this.fn1(new NumberSetting("Angle", 90.0, 1.0, 180.0, 1.0));
   private final EventHelper3 field3 = this.fn1(new EventHelper3("Side", "Left", "Left", "Right", "Random"));
   private final EventHelper2 field4 = this.fn1(new EventHelper2("Only from players", true));
   private class_746 mcObj1;
   private int intVal1;

   public ReverseKB() {
      super("Reverse KB", "Turn horizontal knockback from a direct hit. At 180 degrees the push reverses.", Category.field6, SubCategory.field19);
      field1 = this;
      this.field3.fn1(() -> {
         Module[] var1 = Category.fn120();
         int var10000 = this.field2.fn719();
         if (var1 != null) {
            var10000 = var10000 != 180 ? 1 : 0;
         }

         return var10000 != 0;
      });
   }

   @Override
   public void fn76() {
      this.mcObj1 = null;
   }

   @Override
   public void fn75() {
      ReverseKB var2;
      label30: {
         Module[] var1 = Category.fn120();
         class_746 var10000 = this.mcObj1;
         if (var1 != null) {
            if (this.mcObj1 == null) {
               return;
            }

            var2 = this;
            if (var1 == null) {
               break label30;
            }

            var10000 = this.mcObj1;
         }

         if (var10000 == class_310.method_1551().field_1724) {
            var2 = this;
            if (var1 == null) {
               break label30;
            }

            if (this.mcObj1.field_6012 - this.intVal1 <= 1) {
               return;
            }
         }

         var2 = this;
      }

      var2.mcObj1 = null;
   }

   public void fn2(class_8143 var1) {
      Module[] var10000 = Category.fn120();
      class_746 var3 = class_310.method_1551().field_1724;
      Module[] var2 = var10000;
      if (this.fn273() && var3 != null && class_310.method_1551().field_1687 != null) {
         class_8143 var6 = var1;
         if (var2 != null) {
            if (var1.comp_1267() != var3.method_5628()) {
               return;
            }

            this.mcObj1 = null;
            var6 = var1;
         }

         class_1282 var4 = var6.method_49071(class_310.method_1551().field_1687);
         class_1297 var5 = var4.method_5529();
         class_1297 var7 = var5;
         if (var2 != null) {
            if (var5 == var3) {
               return;
            }

            var7 = var5;
         }

         if (var2 != null) {
            if (!(var7 instanceof class_1309)) {
               return;
            }

            var7 = var4.method_5526();
         }

         if (var7 == var5) {
            ReverseKB var8 = this;
            if (var2 != null) {
               if (this.field4.fn705() && !(var5 instanceof class_1657)) {
                  return;
               }

               this.mcObj1 = var3;
               var8 = this;
            }

            var8.intVal1 = var3.field_6012;
         }
      }
   }

   public class_243 fn1(class_243 var1, class_2743 var2) {
      int var13 = 0;
      int var15 = 0;
      boolean var17 = false;
      EventHelper3 var16 = null;
      Module[] var10000 = Category.fn120();
      class_746 var4 = class_310.method_1551().field_1724;
      Module[] var3 = var10000;
      if (this.fn273()) {
         class_746 var12 = var4;
         if (var3 != null) {
            if (var4 == null) {
               return var1;
            }

            var12 = var4;
         }

         if (var12 == this.mcObj1) {
            label104: {
               label88: {
                  var13 = var2.method_11818();
                  int var10001 = var4.method_5628();
                  if (var3 != null) {
                     if (var13 != var10001) {
                        return var1;
                     }

                     this.mcObj1 = null;
                     var13 = var4.field_6012 - this.intVal1;
                     if (var3 == null) {
                        break label88;
                     }

                     var10001 = 1;
                  }

                  if (var13 > var10001) {
                     return var1;
                  }

                  if (var3 == null) {
                     return var1;
                  }

                  var13 = ((Double.isFinite(var1.field_1352)) ? 1 : 0);
               }

               if (var13 != 0) {
                  var15 = ((Double.isFinite(var1.field_1350)) ? 1 : 0);
                  if (var3 == null) {
                     break label104;
                  }

                  if (var15 != 0) {
                     var15 = this.field2.fn719();
                     break label104;
                  }
               }

               return var1;
            }

            label51: {
               String var19;
               label90: {
                  if (var3 != null) {
                     if (var15 == 180) {
                        return new class_243(-var1.field_1352, var1.field_1351, -var1.field_1350);
                     }

                     var16 = this.field3;
                     var19 = "Random";
                     if (var3 == null) {
                        break label90;
                     }

                     var15 = ((this.field3.fn98("Random")) ? 1 : 0);
                  }

                  if (var15 != 0) {
                     var17 = ThreadLocalRandom.current().nextBoolean();
                     break label51;
                  }

                  var16 = this.field3;
                  var19 = "Left";
               }

               var17 = var16.fn98(var19);
            }

            boolean var5 = var17;
            double var18 = Math.toRadians(this.field2.fn719());
            int var20 = var5 ? 1 : 0;
            if (var3 != null) {
               var20 = var5 ? -1 : 1;
            }

            double var6 = var18 * var20;
            double var8 = Math.sin(var6);
            double var10 = Math.cos(var6);
            return new class_243(var10 * var1.field_1352 - var8 * var1.field_1350, var1.field_1351, var8 * var1.field_1352 + var10 * var1.field_1350);
         }
      }

      return var1;
   }
}
