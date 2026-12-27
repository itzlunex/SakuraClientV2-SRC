package sakura.ui;

import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_342;
import sakura.config.ConfigHelper1;
import sakura.math.SakuraBootstrap;
import sakura.module.Module;
import sakura.util.UtilHelper3_2;

public final class SakuraTextField extends class_342 {
   private final String str1;
   private int intVal1;

   public SakuraTextField(class_327 var1, int var2, int var3, int var4, int var5, class_2561 var6) {
      super(var1, var2, var3, var4, var5, var6);
      this.str1 = var6.getString();
      this.method_1858(false);
   }

   public void method_48579(class_332 var1, int var2, int var3, float var4) {
      String var10000_s = null;
      byte var29 = 0;
      int var30 = 0;
      String[] _op10000 = CombatTargetTracker.fn603();
      var1.method_71048();
      String[] var5 = _op10000;
      int var6 = this.method_46426();
      int var7 = this.method_46427();
      int var8 = this.method_25368();
      int var9 = this.method_25364();
      byte var10 = (byte)((this.method_25370()) ? 1 : 0);
      int var11 = SakuraBootstrap.fn625().fn648();
      float var10001 = var6;
      float var10002 = var7;
      float var10003 = var8;
      float var10004 = var9;
      float var10005 = 6.0F * SakuraBootstrap.fn626().field10.fn718();
      int var10006 = var10;
      if (var5 != null) {
         var10006 = var10 != 0 ? -14013904 : -14540249;
      }

      ConfigHelper1.fn1(var1, var10001, var10002, var10003, var10004, var10005, var10006);
      if (var10 != 0) {
         ConfigHelper1.fn1(
            var1, (float)var6, (float)var7, (float)var8, (float)var9, 6.0F * SakuraBootstrap.fn626().field10.fn718(), 0.8F, UtilHelper3_2.fn3(var11, 160)
         );
      }

      String var12 = this.method_1882();
      int var13 = this.method_1881();
      this.intVal1 = Math.max(0, var13 - 120);

      while (true) {
         if (this.intVal1 < var13) {
            var10000_s = var12.substring(this.intVal1, var13);
            if (var5 == null || var5 == null) {
               break;
            }

            if (ConfigHelper1.fn1(var10000_s, 6.6F, false) > var8 - 16) {
               this.intVal1++;
               if (var5 != null) {
                  continue;
               }
            }
         }

         var10000_s = var12.substring(this.intVal1, Math.min(var12.length(), this.intVal1 + 200));
         break;
      }

      String var22;
      label86: {
         label85: {
            var22 = var10000_s;
            var22 = ConfigHelper1.fn1(var22, var8 - 14, 6.6F, false);
            byte var27 = (byte)((var12.isEmpty()) ? 1 : 0);
            if (var5 != null) {
               if (var27 == 0) {
                  break label85;
               }

               var27 = var10;
            }

            if (var27 == 0) {
               var10000_s = this.str1;
               break label86;
            }
         }

         var10000_s = var22;
      }

      String var15;
      label77: {
         label102: {
            var15 = var10000_s;
            var29 = (byte)((var12.isEmpty()) ? 1 : 0);
            if (var5 != null) {
               if (var29 == 0) {
                  break label102;
               }

               var29 = var10;
            }

            if (var5 == null) {
               break label77;
            }

            if (var29 == 0) {
               var29 = (byte)((byte)(-9803150));
               break label77;
            }
         }

         var29 = -1;
      }

      int var16 = var29;
      ConfigHelper1.fn2(var1, var15, var6 + 7, var7 + var9 / 2.0F, 6.6F, var16, false);
      String var17 = this.method_1866();
      var30 = ((var17.isEmpty()) ? 1 : 0);
      label66:
      if (var5 != null) {
         if (var30 == 0) {
            int var18 = var12.lastIndexOf(var17, Math.max(0, var13));
            int var19 = var18 + var17.length();
            var18 = Math.max(this.intVal1, var18);
            var19 = Math.min(this.intVal1 + var22.length(), var19);
            var30 = var19;
            if (var5 == null) {
               break label66;
            }

            if (var19 > var18) {
               float var20 = ConfigHelper1.fn1(var12.substring(this.intVal1, var18), 6.6F, false);
               float var21 = ConfigHelper1.fn1(var12.substring(this.intVal1, var19), 6.6F, false);
               ConfigHelper1.fn1(var1, var6 + 7 + var20, var7 + 4, var21 - var20, var9 - 8, 1.0F, UtilHelper3_2.fn3(var11, 70));
            }
         }

         var30 = var10;
      }

      label59: {
         if (var5 != null) {
            if (var30 == 0) {
               break label59;
            }

            long var31;
            var30 = (var31 = System.nanoTime() / 500000000L % 2L - 0L) == 0L ? 0 : (var31 < 0L ? -1 : 1);
         }

         if (var30 == 0) {
            float var24 = ConfigHelper1.fn1(var12.substring(this.intVal1, var13), 6.6F, false);
            ConfigHelper1.fn1(var1, var6 + 7 + var24, var7 + 5, 0.8F, var9 - 10, 0.0F, var11);
         }
      }

      if (Module.fn277() == null) {
         CombatTargetTracker.fn3(new String[5]);
      }
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      float var8 = 0.0F;
      String[] var3 = CombatTargetTracker.fn603();
      SakuraTextField var10000 = this;
      if (var3 != null) {
         if (!this.method_25405(var1.comp_4798(), var1.comp_4799())) {
            return false;
         }

         this.method_25365(true);
         var10000 = this;
      }

      String var4 = var10000.method_1882();
      double var5 = var1.comp_4798() - this.method_46426() - 7.0;
      int var7 = this.intVal1;

      while (true) {
         if (var7 < Math.min(var4.length(), this.intVal1 + 200)) {
            double var9;
            var8 = (var9 = ConfigHelper1.fn1(var4.substring(this.intVal1, var7 + 1), 6.6F, false) - var5) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
            if (var3 == null || var3 == null) {
               break;
            }

            if (var8 < 0) {
               var7++;
               if (var3 != null) {
                  continue;
               }
            }
         }

         this.method_1883(var7, false);
         var8 = 1;
         break;
      }

      return (var8 != 0);
   }
}
