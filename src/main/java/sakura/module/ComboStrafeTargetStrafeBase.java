package sakura.module;

import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_310;
import net.minecraft.class_746;
import sakura.core.Category;
import sakura.core.CoreHelper16;
import sakura.core.CoreHelper76;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;
import sakura.ui.CombatTargetTracker;
import sakura.ui.UiHelper6;

public class ComboStrafeTargetStrafeBase extends CoreHelper16 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Distance", 2.4, 1.0, 4.0, 0.1));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Range", 6.0, 2.0, 8.0, 0.1));
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Aim Assist", false));
   private class_1297 mcObj1;
   private int intVal1 = 1;
   private int intVal2;
   private class_1937 mcObj2;

   public ComboStrafeTargetStrafeBase() {
      this("Target Strafe", "Circles a player with normal movement input and optional independent aim");
   }

   public ComboStrafeTargetStrafeBase(String var1, String var2) {
      super(var1, var2, SubCategory.field19);
   }

   public int fn282() {
      return this.intVal1;
   }

   public void fn283() {
      Module[] var1 = Category.fn120();
      ComboStrafeTargetStrafeBase var10000 = this;
      if (var1 != null) {
         label54:
         if (this.fn273()) {
            class_310 var2 = class_310.method_1551();
            if (var1 != null) {
               if (class_310.method_1551().field_1724 == null) {
                  break label54;
               }

               var2 = class_310.method_1551();
            }

            if (var1 != null) {
               if (var2.field_1687 == null) {
                  break label54;
               }

               var2 = class_310.method_1551();
            }

            if (var1 != null) {
               if (var2.field_1755 != null) {
                  break label54;
               }

               var2 = class_310.method_1551();
            }

            if (var2.method_1569()) {
               var10000 = this;
               if (var1 != null) {
                  if (this.mcObj2 != class_310.method_1551().field_1687) {
                     this.mcObj2 = class_310.method_1551().field_1687;
                     this.intVal2 = 0;
                     this.intVal1 = 1;
                  }

                  var10000 = this;
               }

               var10000.mcObj1 = CoreHelper76.fn1(this.field2.fn718(), 360.0F, true, false, false, true, false);
               int var4 = ((class_310.method_1551().field_1724.field_5976) ? 1 : 0);
               if (var1 != null) {
                  if (!class_310.method_1551().field_1724.field_5976) {
                     return;
                  }

                  var4 = class_310.method_1551().field_1724.field_6012 - this.intVal2;
               }

               if (var4 <= 5) {
                  return;
               }

               this.intVal1 = -this.intVal1;
               this.intVal2 = class_310.method_1551().field_1724.field_6012;
               if (var1 != null) {
                  return;
               }
            }
         }

         var10000 = this;
      }

      var10000.mcObj1 = null;
   }

   public float[] fn284() {
      class_746 var6 = null;
      Module[] var1 = Category.fn120();
      ComboStrafeTargetStrafeBase var10000 = this;
      if (var1 != null) {
         if (!this.fn273()) {
            return null;
         }

         var10000 = this;
      }

      class_1297 var4 = var10000.mcObj1;
      if (var1 != null) {
         if (var10000.mcObj1 == null) {
            return null;
         }

         var4 = this.mcObj1;
      }

      if (CoreHelper76.fn1(var4, true, false, false, true, this.field2.fn718())) {
         class_746 var2 = class_310.method_1551().field_1724;
         boolean var5 = var2.method_5799();
         if (var1 != null) {
            if (var5) {
               return null;
            }

            var5 = var2.method_6101();
         }

         label75: {
            if (var1 != null) {
               if (var5) {
                  return null;
               }

               var6 = var2;
               if (var1 == null) {
                  break label75;
               }

               var5 = var2.method_5765();
            }

            if (var5) {
               return null;
            }
         }

         double[] var3 = UiHelper6.fn1(
            this.mcObj1.method_23317() - var2.method_23317(), this.mcObj1.method_23321() - var2.method_23321(), this.field1.fn718(), this.fn282()
         );
         byte var7 = (byte)((var2.method_24828()) ? 1 : 0);
         if (var1 != null) {
            if (var7 == 0) {
               return UiHelper6.fn4(var3[0], var3[1], var2.method_36454());
            }

            var7 = (byte)(class_310.method_1551().field_1687
               .method_8320(class_2338.method_49637(var2.method_23317() + var3[0] * 0.6, var2.method_23318() - 0.5, var2.method_23321() + var3[1] * 0.6))
               .method_26215() ? 1 : 0);
         }

         if (var1 != null) {
            if (var7 == 0) {
               return UiHelper6.fn4(var3[0], var3[1], var2.method_36454());
            }

            var7 = 2;
         }

         float[] var8 = new float[var7];
         var8[0] = 0.0F;
         var8[1] = 0.0F;
         return var8;
      } else {
         return null;
      }
   }

   public void fn2(double var1) {
      Module[] var3;
      ComboStrafeTargetStrafeBase var5;
      label52: {
         var3 = Category.fn120();
         boolean var10000 = this.fn273();
         if (var3 != null) {
            if (!var10000) {
               return;
            }

            var5 = this;
            if (var3 == null) {
               break label52;
            }

            var10000 = this.field3.fn705();
         }

         if (!var10000) {
            return;
         }

         var5 = this;
      }

      if (var5.mcObj1 != null) {
         class_310 var6 = class_310.method_1551();
         if (var3 != null) {
            if (class_310.method_1551().field_1724 == null) {
               return;
            }

            var6 = class_310.method_1551();
         }

         if (var3 != null) {
            if (var6.field_1755 != null) {
               return;
            }

            var6 = class_310.method_1551();
         }

         boolean var7 = var6.method_1569();
         if (var3 != null) {
            if (!var7) {
               return;
            }

            var7 = CombatTargetTracker.fn592();
         }

         if (!var7) {
            float[] var4 = CoreHelper76.fn1(class_310.method_1551().field_1724, this.mcObj1, true);
            CoreHelper76.fn2(class_310.method_1551().field_1724, var4[0], var4[1], (float)Math.min(1.0, var1 * 12.0));
         }
      }
   }

   @Override
   public void fn76() {
      this.mcObj1 = null;
   }
}
