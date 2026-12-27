package sakura.ui;

import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import sakura.module.Freecam;

public final class UiHelper2 {
   private static class_746 mcObj1;
   private static boolean flag1;
   private static boolean flag2;
   private static final UiHelper5 field1 = new UiHelper5();
   private static float floatVal1;
   private static float floatVal2;

   public static void fn565() {
      String[] var0 = CombatTargetTracker.fn603();
      boolean var10000 = flag1;
      if (var0 != null) {
         label17:
         if (flag1) {
            class_746 var1 = mcObj1;
            if (var0 != null) {
               if (mcObj1 != class_310.method_1551().field_1724) {
                  break label17;
               }

               mcObj1.method_36456(floatVal1);
               var1 = mcObj1;
            }

            var1.method_36457(floatVal2);
         }

         flag2 = false;
         var10000 = false;
      }

      flag1 = var10000;
      mcObj1 = null;
   }

   public static void fn566() {
      String[] var0;
      class_746 var1;
      class_746 var2;
      label26: {
         String[] _op10000 = CombatTargetTracker.fn603();
         var1 = class_310.method_1551().field_1724;
         var0 = _op10000;
         if (flag1) {
            var2 = mcObj1;
            if (var0 == null) {
               break label26;
            }

            if (mcObj1 == var1) {
               flag2 = false;
               if (var0 != null) {
                  return;
               }
            }
         }

         var2 = var1;
      }

      if (var0 != null) {
         if (var2 == null) {
            return;
         }

         mcObj1 = var1;
         floatVal1 = var1.method_36454();
         var2 = var1;
      }

      floatVal2 = var2.method_36455();
      flag1 = true;
      flag2 = false;
      field1.fn576();
   }

   public static void fn567() {
      String[] var0 = CombatTargetTracker.fn603();
      boolean var10000 = flag1;
      if (var0 != null) {
         if (flag1 && mcObj1 == class_310.method_1551().field_1724) {
            flag2 = true;
            if (var0 != null) {
               return;
            }
         }

         flag1 = false;
         var10000 = false;
      }

      flag2 = var10000;
      mcObj1 = null;
   }

   public static void fn25(double var0) {
      String[] var2 = CombatTargetTracker.fn603();
      if (flag1) {
         if (mcObj1 != class_310.method_1551().field_1724) {
            flag1 = false;
            flag2 = false;
            mcObj1 = null;
         } else if (flag2) {
            double[] var3 = field1.fn1(mcObj1.method_36454(), mcObj1.method_36455(), floatVal1, floatVal2, 360.0, 50.0, var0);
            mcObj1.method_36456((float)var3[0]);
            mcObj1.method_36457((float)var3[1]);
            double var4;
            int var10000 = (var4 = Math.abs(UiHelper5.fn28(floatVal1 - mcObj1.method_36454())) - 0.03) == 0.0 ? 0 : (var4 < 0.0 ? -1 : 1);
            if (var2 != null) {
               if (var10000 >= 0) {
                  return;
               }

               double var5;
               var10000 = (var5 = Math.abs(floatVal2 - mcObj1.method_36455()) - 0.03) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
            }

            if (var2 != null) {
               if (var10000 >= 0) {
                  return;
               }

               mcObj1.method_36456(mcObj1.method_36454() + class_3532.method_15393(floatVal1 - mcObj1.method_36454()));
               mcObj1.method_36457(floatVal2);
               flag1 = false;
               var10000 = 0;
            }

            flag2 = (var10000 != 0);
            mcObj1 = null;
         }
      }
   }

   public static boolean fn568() {
      return flag1 && mcObj1 == class_310.method_1551().field_1724;
   }

   public static void fn2(class_746 var0, double var1, double var3) {
      class_746 var6 = null;
      String[] var5 = CombatTargetTracker.fn603();
      boolean var10000 = Freecam.fn2(var1, var3);
      if (var5 != null) {
         if (var10000) {
            return;
         }

         var10000 = flag1;
      }

      label21: {
         if (var10000) {
            var6 = mcObj1;
            if (var5 == null) {
               break label21;
            }

            if (mcObj1 == var0) {
               floatVal1 += (float)var1 * 0.15F;
               floatVal2 = class_3532.method_15363(floatVal2 + (float)var3 * 0.15F, -90.0F, 90.0F);
               if (var5 != null) {
                  return;
               }
            }
         }

         var6 = var0;
      }

      var6.method_5872(var1, var3);
   }

   public static float fn5(class_1297 var0, float var1) {
      class_746 var10000 = null;
      float var4;
      label18: {
         label17: {
            String[] var2 = CombatTargetTracker.fn603();
            if (flag1) {
               var10000 = mcObj1;
               if (var2 == null) {
                  break label17;
               }

               if (mcObj1 == var0) {
                  var4 = floatVal1;
                  break label18;
               }
            }

            var4 = var0.method_5705(var1);
            break label18;
         }

         var4 = var10000.method_5705(var1);
      }

      float var3 = var4;
      return Freecam.fn25(var3);
   }

   public static float fn6(class_1297 var0, float var1) {
      class_746 var10000 = null;
      float var4;
      label18: {
         label17: {
            String[] var2 = CombatTargetTracker.fn603();
            if (flag1) {
               var10000 = mcObj1;
               if (var2 == null) {
                  break label17;
               }

               if (mcObj1 == var0) {
                  var4 = floatVal2;
                  break label18;
               }
            }

            var4 = var0.method_5695(var1);
            break label18;
         }

         var4 = var10000.method_5695(var1);
      }

      float var3 = var4;
      return Freecam.fn26(var3);
   }

   public static boolean fn7(class_1297 var0, float var1) {
      class_746 var10000 = null;
      String[] _op10000 = CombatTargetTracker.fn603();
      class_746 var3 = class_310.method_1551().field_1724;
      String[] var2 = _op10000;
      if (var2 != null) {
         if (var3 == null) {
            return false;
         }
      }

      class_243 var4 = var0.method_5829().method_1005().method_1020(var3.method_33571()).method_1029();
      float var5 = flag1 ? floatVal1 : var3.method_36454();
      float var6 = flag1 ? floatVal2 : var3.method_36455();
      double var7 = Math.toRadians(var5);
      double var9 = Math.toRadians(var6);
      class_243 var11 = new class_243(-Math.sin(var7) * Math.cos(var9), -Math.sin(var9), Math.cos(var7) * Math.cos(var9));
      double var12 = Math.toDegrees(Math.acos(Math.max(-1.0, Math.min(1.0, var11.method_1026(var4)))));
      double var16;
      int var15 = (var16 = var12 - var1 / 2.0F) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
      if (var2 != null) {
         var15 = var15 <= 0 ? 1 : 0;
      }

      return (var15 != 0);
   }
}
