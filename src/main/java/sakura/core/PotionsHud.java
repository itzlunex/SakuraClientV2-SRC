package sakura.core;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_10799;
import net.minecraft.class_1291;
import net.minecraft.class_1292;
import net.minecraft.class_1293;
import net.minecraft.class_329;
import net.minecraft.class_332;
import net.minecraft.class_638;
import sakura.config.ConfigHelper1;
import sakura.event.EventHelper2;
import sakura.module.Module;
import sakura.net.SubCategory;

public class PotionsHud extends CoreHelper22 {
   private static final String[] arr1 = new String[]{"", "", " II", " III", " IV", " V", " VI", " VII", " VIII", " IX", " X"};
   private final EventHelper2 field1 = this.fn1(new EventHelper2("Show Duration", true));
   private final EventHelper2 field2 = this.fn1(new EventHelper2("Show Level", true));

   public PotionsHud() {
      super("Potions", "Active potion effects", SubCategory.field22, 1.0F, 0.075F);
   }

   @Override
   public void fn1(class_332 var1, float var2, boolean var3) {
      String var21 = null;
      Module[] var4;
      java.util.List var5;
      label102: {
         var4 = Category.fn120();
         var5 = mcObj1.field_1724 == null ? List.of() : new ArrayList(mcObj1.field_1724.method_6026());
         boolean var10000 = var5.isEmpty();
         if (var4 != null) {
            if (!var10000) {
               break label102;
            }

            var10000 = var3;
         }

         if (!var10000) {
            this.floatVal6 = 118.0F;
            this.floatVal7 = 23.0F;
            if (var4 != null) {
               return;
            }
         }
      }

      float var6;
      float var7;
      float var8;
      ArrayList var9;
      float var20;
      label93: {
         var6 = 13.0F;
         var7 = 6.8F;
         var8 = 118.0F;
         var9 = new ArrayList();
         class_638 var19 = mcObj1.field_1687;
         if (var4 != null) {
            if (mcObj1.field_1687 == null) {
               var20 = 20.0F;
               break label93;
            }

            var19 = mcObj1.field_1687;
         }

         var20 = var19.method_54719().method_54748();
      }

      float var10 = var20;

      label108: {
         for (class_1293 var12 : (Iterable<class_1293>)var5) {
            if (var4 == null) {
               break label108;
            }

            String var22;
            label82: {
               var21 = ((class_1291)var12.method_5579().comp_349()).method_5560().getString();
               int var10001 = ((this.field2.fn705()) ? 1 : 0);
               if (var4 != null) {
                  if (var10001 == 0) {
                     var22 = "";
                     break label82;
                  }

                  var10001 = var12.method_5578() + 1;
               }

               var22 = fn22(var10001);
            }

            String var13 = var21 + var22;
            String var14 = this.field1.fn705() ? class_1292.method_5577(var12, 1.0F, var10).getString() : "";
            var9.add(new String[]{var13, var14});
            var8 = Math.max(var8, ConfigHelper1.fn1(var13, var7, false) + ConfigHelper1.fn1(var14, var7, false) + 42.0F);
            if (var4 == null) {
               break;
            }
         }

         if (var4 != null && var5.isEmpty()) {
            var9.add(new String[]{"Night Vision", "3:00"});
         }
      }

      float var15 = 23.0F + var9.size() * var6 + 3.0F;
      fn1(var1, 0.0F, 0.0F, var8, var15);
      fn1(var1, SubCategory.field22, "Potions", 0.0F, 0.0F, var8);
      float var16 = 23.0F;
      int var17 = 0;

      label64: {
         while (var17 < var9.size()) {
            float var18 = var16 + var6 / 2.0F;
            if (var4 == null) {
               break label64;
            }

            label60: {
               label59: {
                  if (var4 != null) {
                     if (var17 >= var5.size()) {
                        break label59;
                     }

                     var1.method_51448().pushMatrix();
                     var1.method_51448().translate(6.0F, var18 - 4.5F);
                     var1.method_52706(class_10799.field_56883, class_329.method_71644(((class_1293)var5.get(var17)).method_5579()), 0, 0, 9, 9);
                     var1.method_51448().popMatrix();
                  }

                  if (var4 != null) {
                     break label60;
                  }
               }

               ConfigHelper1.fn1(var1, SubCategory.field22, 6.0F, var18 - 4.5F, 9.0F, -5855570);
            }

            ConfigHelper1.fn2(var1, ((String[])var9.get(var17))[0], 19.0F, var18, var7, -1, false);
            ConfigHelper1.fn4(var1, ((String[])var9.get(var17))[1], var8 - 7.0F, var18, var7, -5855570, false);
            var16 += var6;
            var17++;
            if (var4 == null) {
               break;
            }
         }

         this.floatVal6 = var8;
      }

      this.floatVal7 = var15;
   }

   private static String fn22(int var0) {
      Module[] var1 = Category.fn120();
      int var10000 = var0;
      if (var1 != null) {
         if (var0 >= 0) {
            if (var1 == null) {
               return " " + var0;
            }

            if (var0 < arr1.length) {
               return arr1[var0];
            }
         }

         var10000 = var0;
      }

      return " " + var10000;
   }
}
