package sakura.module;

import net.minecraft.class_10185;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_5498;
import net.minecraft.class_746;
import sakura.core.Category;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;
import sakura.ui.CombatTargetTracker;
import sakura.ui.UiHelper2;

public final class Freecam extends ModuleHelper2 {
   private static Freecam field1;
   private final NumberSetting field2 = this.fn1(new NumberSetting("Speed", 1.0, 0.1, 10.0, 0.1));
   private class_746 mcObj1;
   private class_1937 mcObj2;
   private class_5498 mcObj3;
   private double doubleVal1;
   private double doubleVal2;
   private double doubleVal3;
   private double doubleVal4;
   private double doubleVal5;
   private double doubleVal6;
   private float floatVal1;
   private float floatVal2;

   public Freecam() {
      super("Freecam", "Move the camera freely while your player stays in place", Category.field1, SubCategory.field2);
      field1 = this;
   }

   public static boolean fn255() {
      Module[] var0 = Category.fn120();
      Freecam var10000 = field1;
      if (var0 != null) {
         if (field1 == null) {
            return false;
         }

         var10000 = field1;
      }

      if (var0 != null) {
         if (!var10000.fn273()) {
            return false;
         }

         var10000 = field1;
      }

      class_746 var1 = var10000.mcObj1;
      if (var0 != null) {
         if (var10000.mcObj1 == null) {
            return false;
         }

         if (var0 == null) {
            return field1.mcObj2 == class_310.method_1551().field_1687;
         }

         var1 = field1.mcObj1;
      }

      return var1 != class_310.method_1551().field_1724 ? false : field1.mcObj2 == class_310.method_1551().field_1687;
   }

   @Override
   public void fn73() {
      Module[] var1 = Category.fn120();
      class_310 var10000 = class_310.method_1551();
      if (var1 != null) {
         if (class_310.method_1551().field_1724 == null) {
            return;
         }

         var10000 = class_310.method_1551();
      }

      if (var10000.field_1687 != null) {
         UiHelper2.fn565();
         CombatTargetTracker.fn597();
         this.mcObj1 = class_310.method_1551().field_1724;
         this.mcObj2 = class_310.method_1551().field_1687;
         class_243 var2 = this.mcObj1.method_33571();
         this.doubleVal1 = this.doubleVal4 = var2.field_1352;
         this.doubleVal2 = this.doubleVal5 = var2.field_1351;
         this.doubleVal3 = this.doubleVal6 = var2.field_1350;
         this.floatVal1 = this.mcObj1.method_36454();
         this.floatVal2 = this.mcObj1.method_36455();
         this.mcObj3 = class_310.method_1551().field_1690.method_31044();
         class_310.method_1551().field_1690.method_31043(class_5498.field_26664);
      }
   }

   @Override
   public void fn76() {
      Module[] var1 = Category.fn120();
      Freecam var10000 = this;
      if (var1 != null) {
         if (this.mcObj3 != null) {
            class_310.method_1551().field_1690.method_31043(this.mcObj3);
         }

         this.mcObj1 = null;
         this.mcObj2 = null;
         var10000 = this;
      }

      var10000.mcObj3 = null;
   }

   public void fn256() {
      Module[] var1 = Category.fn120();
      Freecam var10000 = this;
      if (var1 != null) {
         if (!this.fn273()) {
            return;
         }

         var10000 = this;
      }

      label26:
      if (var1 != null) {
         if (var10000.mcObj1 != null) {
            var10000 = this;
            if (var1 == null) {
               break label26;
            }

            if (this.mcObj1 == class_310.method_1551().field_1724) {
               var10000 = this;
               if (var1 == null) {
                  break label26;
               }

               if (this.mcObj2 == class_310.method_1551().field_1687) {
                  return;
               }
            }
         }

         var10000 = this;
      }

      var10000.fn1(false, false);
   }

   public static void fn1(class_10185 var0) {
      Module[] var1 = Category.fn120();
      if (var1 != null) {
         if (!fn255()) {
            return;
         }

         field1.doubleVal4 = field1.doubleVal1;
         field1.doubleVal5 = field1.doubleVal2;
         field1.doubleVal6 = field1.doubleVal3;
      }

      class_310 var10000 = class_310.method_1551();
      if (var1 != null) {
         if (class_310.method_1551().field_1755 != null) {
            return;
         }

         var10000 = class_310.method_1551();
      }

      int var14 = ((var10000.method_1569()) ? 1 : 0);
      if (var1 != null) {
         if (var14 == 0) {
            return;
         }

         var14 = ((var0.comp_3159()) ? 1 : 0);
      }

      if (var1 != null) {
         var14 = var14 != 0 ? 1 : 0;
      }

      int var10001 = ((var0.comp_3160()) ? 1 : 0);
      if (var1 != null) {
         var10001 = var10001 != 0 ? 1 : 0;
      }

      double var2 = var14 - var10001;
      int var15 = ((var0.comp_3161()) ? 1 : 0);
      if (var1 != null) {
         var15 = var15 != 0 ? 1 : 0;
      }

      var10001 = ((var0.comp_3162()) ? 1 : 0);
      if (var1 != null) {
         var10001 = var10001 != 0 ? 1 : 0;
      }

      double var4 = var15 - var10001;
      int var16 = ((var0.comp_3163()) ? 1 : 0);
      if (var1 != null) {
         var16 = var16 != 0 ? 1 : 0;
      }

      var10001 = ((var0.comp_3164()) ? 1 : 0);
      if (var1 != null) {
         var10001 = var10001 != 0 ? 1 : 0;
      }

      double var6 = var16 - var10001;
      double var8 = Math.sqrt(var2 * var2 + var4 * var4 + var6 * var6);
      float var17 = field1.field2.fn718();
      var10001 = ((var0.comp_3165()) ? 1 : 0);
      if (var1 != null) {
         var10001 = var10001 != 0 ? 2 : 1;
      }

      double var10 = var17 * var10001;
      double var18 = var8;
      if (var1 != null) {
         if (!(var8 > 0.0)) {
            return;
         }

         var18 = Math.toRadians(field1.floatVal1);
      }

      double var12 = var18;
      field1.doubleVal1 = field1.doubleVal1 + (-Math.sin(var12) * var2 + Math.cos(var12) * var4) * var10 / var8;
      field1.doubleVal3 = field1.doubleVal3 + (Math.cos(var12) * var2 + Math.sin(var12) * var4) * var10 / var8;
      field1.doubleVal2 += var6 * var10 / var8;
   }

   public static boolean fn2(double var0, double var2) {
      Module[] var4 = Category.fn120();
      boolean var10000 = fn255();
      if (var4 != null) {
         if (!var10000) {
            return false;
         }

         field1.floatVal1 = (float)(field1.floatVal1 + var0 * 0.15);
         field1.floatVal2 = class_3532.method_15363((float)(field1.floatVal2 + var2 * 0.15), -90.0F, 90.0F);
         var10000 = true;
      }

      return var10000;
   }

   public static float fn25(float var0) {
      return fn255() ? field1.floatVal1 : var0;
   }

   public static float fn26(float var0) {
      return fn255() ? field1.floatVal2 : var0;
   }

   public static class_243 fn27(float var0) {
      double var1 = Math.max(0.0F, Math.min(1.0F, var0));
      return new class_243(
         field1.doubleVal4 + (field1.doubleVal1 - field1.doubleVal4) * var1,
         field1.doubleVal5 + (field1.doubleVal2 - field1.doubleVal5) * var1,
         field1.doubleVal6 + (field1.doubleVal3 - field1.doubleVal6) * var1
      );
   }
}
