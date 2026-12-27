package sakura.core;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_1937;
import net.minecraft.class_332;
import net.minecraft.class_638;
import net.minecraft.class_746;
import sakura.config.ConfigHelper1;
import sakura.event.StringListSetting;
import sakura.module.Module;
import sakura.net.SubCategory;

public class CoordinatesHud extends CoreHelper31 {
   private final StringListSetting field1 = this.fn1(new StringListSetting("Elements", List.of("XYZ", "Nether", "Speed"), "XYZ", "Nether", "Speed"));
   private double doubleVal1;
   private double doubleVal2;
   private long longVal1;
   private double doubleVal3;
   private static final long longVal2;

   public CoordinatesHud() {
      super("Coordinates", "Coordinates, Nether conversion and movement speed", SubCategory.field4, 0.0F, 0.97F);
   }

   @Override
   public void fn75() {
      Module[] var1 = Category.fn120();
      if (mcObj1.field_1724 != null) {
         long var2 = System.currentTimeMillis();
         double var4 = mcObj1.field_1724.method_23317() - this.doubleVal1;
         double var6 = mcObj1.field_1724.method_23321() - this.doubleVal2;
         CoordinatesHud var10000 = this;
         if (var1 != null) {
            if (this.longVal1 > 0L) {
               double var8 = Math.sqrt(var4 * var4 + var6 * var6) * 20.0;
               this.doubleVal3 = this.doubleVal3 * 0.7 + var8 * 0.3;
            }

            this.doubleVal1 = mcObj1.field_1724.method_23317();
            this.doubleVal2 = mcObj1.field_1724.method_23321();
            var10000 = this;
         }

         var10000.longVal1 = var2;
      }
   }

   @Override
   public void fn1(class_332 var1, float var2, boolean var3) {
      boolean var34 = false;
      ArrayList var36 = null;
      float var37 = 0.0F;
      Module[] var4;
      double var28;
      label123: {
         var4 = Category.fn120();
         class_746 var10000 = mcObj1.field_1724;
         if (var4 != null) {
            if (mcObj1.field_1724 == null) {
               var28 = 0.0;
               break label123;
            }

            var10000 = mcObj1.field_1724;
         }

         var28 = var10000.method_23317();
      }

      double var5;
      label117: {
         var5 = var28;
         class_746 var29 = mcObj1.field_1724;
         if (var4 != null) {
            if (mcObj1.field_1724 == null) {
               var28 = 0.0;
               break label117;
            }

            var29 = mcObj1.field_1724;
         }

         var28 = var29.method_23318();
      }

      double var7;
      label111: {
         var7 = var28;
         class_746 var31 = mcObj1.field_1724;
         if (var4 != null) {
            if (mcObj1.field_1724 == null) {
               var28 = 0.0;
               break label111;
            }

            var31 = mcObj1.field_1724;
         }

         var28 = var31.method_23321();
      }

      double var9;
      label105: {
         label104: {
            var9 = var28;
            class_638 var33 = mcObj1.field_1687;
            if (var4 != null) {
               if (mcObj1.field_1687 == null) {
                  break label104;
               }

               var33 = mcObj1.field_1687;
            }

            if (var33.method_27983() == class_1937.field_25180) {
               var34 = true;
               break label105;
            }
         }

         var34 = false;
      }

      boolean var11 = var34;
      double var12 = var11 ? 8.0 : 0.125;
      ArrayList var14 = new ArrayList();
      boolean var35 = this.field1.fn96("XYZ");
      if (var4 != null) {
         if (var35) {
            var14.add(new String[]{"XYZ", String.format(Locale.ROOT, "%.0f  %.0f  %.0f", var5, var7, var9)});
         }

         var35 = this.field1.fn96("Nether");
      }

      if (var4 != null) {
         if (var35) {
            var14.add(new String[]{var11 ? "Overworld" : "Nether", String.format(Locale.ROOT, "%.0f  %.0f", var5 * var12, var9 * var12)});
         }

         var35 = this.field1.fn96("Speed");
      }

      label126: {
         if (var4 != null) {
            if (var35) {
               var14.add(new String[]{"Speed", String.format(Locale.ROOT, "%.1f b/s", this.doubleVal3)});
            }

            var36 = var14;
            if (var4 == null) {
               break label126;
            }

            var35 = var14.isEmpty();
         }

         if (var35) {
            var14.add(new String[]{"XYZ", String.format(Locale.ROOT, "%.0f  %.0f  %.0f", var5, var7, var9)});
         }

         var36 = var14;
      }

      String[][] var15 = ((List<String[]>)var36).toArray(new String[0][]);
      float var16 = 110.0F;
      String[][] var17 = var15;
      int var18 = var15.length;
      int var19 = 0;

      while (true) {
         if (var19 < var18) {
            String[] var20 = var17[var19];
            var37 = Math.max(var16, ConfigHelper1.fn1(var20[0], 6.5F, true) + ConfigHelper1.fn1(var20[1], 6.5F, false) + 22.0F);
            if (var4 == null) {
               break;
            }

            var16 = var37;
            var19++;
            if (var4 != null) {
               continue;
            }
         }

         var37 = 11.0F;
         break;
      }

      float var24 = var37;
      float var25 = var15.length * var24 + 6.0F;
      fn1(var1, 0.0F, 0.0F, var16, var25);
      float var26 = 3.0F;
      String[][] var27 = var15;
      int var21 = var15.length;
      int var22 = 0;

      while (true) {
         if (var22 < var21) {
            String[] var23 = var27[var22];
            ConfigHelper1.fn2(var1, var23[0], 7.0F, var26 + var24 / 2.0F, 6.5F, (int)longVal2, true);
            ConfigHelper1.fn4(var1, var23[1], var16 - 7.0F, var26 + var24 / 2.0F, 6.5F, -1, false);
            var26 += var24;
            var22++;
            if (var4 == null) {
               break;
            }

            if (var4 != null) {
               continue;
            }
         }

         this.floatVal6 = var16;
         this.floatVal7 = var25;
         break;
      }
   }

   static {
      long var0 = 1493624407089649740L;
      long var10002 = -5220650619709669662L ^ var0;
      byte var10001 = -1;
      longVal2 = var10002;
   }
}
