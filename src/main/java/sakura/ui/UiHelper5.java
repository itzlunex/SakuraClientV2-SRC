package sakura.ui;

public final class UiHelper5 {
   private double doubleVal1;
   private double doubleVal2;

   public void fn576() {
      this.doubleVal1 = 0.0;
      this.doubleVal2 = 0.0;
   }

   public static double fn28(double var0) {
      return var0 - 360.0 * Math.floor((var0 + 180.0) / 360.0);
   }

   public double[] fn1(double var1, double var3, double var5, double var7, double var9, double var11, double var13) {
      String[] var15;
      double var18;
      double var20;
      double var22;
      double var24;
      int var28;
      var13 = Math.max(0.0, Math.min(0.05, var13));
      var9 = Math.max(1.0, var9);
      String[] var10000 = CombatTargetTracker.fn603();
      double var16 = var9 / (0.012 + Math.max(0.0, Math.min(100.0, var11)) * 0.0035);
      var18 = fn28(var5 - var1);
      var15 = var10000;
      var20 = Math.max(-90.0, Math.min(90.0, var7)) - var3;
      this.doubleVal1 = fn3(this.doubleVal1, var18, var9, var16, var13);
      this.doubleVal2 = fn3(this.doubleVal2, var20, var9, var16, var13);
      var22 = this.doubleVal1 * var13;
      var24 = this.doubleVal2 * var13;
      double var30;
      var28 = (var30 = Math.abs(var22) - Math.abs(var18)) == 0.0 ? 0 : (var30 < 0.0 ? -1 : 1);
      label47:
      if (var15 != null) {
         if (var28 > 0) {
            double var31;
            var28 = (var31 = Math.signum(var22) - Math.signum(var18)) == 0.0 ? 0 : (var31 < 0.0 ? -1 : 1);
            if (var15 == null) {
               break label47;
            }

            if (var28 == 0) {
               var22 = var18;
               this.doubleVal1 = 0.0;
            }
         }

         double var32;
         var28 = (var32 = Math.abs(var24) - Math.abs(var20)) == 0.0 ? 0 : (var32 < 0.0 ? -1 : 1);
      }

      label40:
      if (var15 != null) {
         if (var28 > 0) {
            double var33;
            var28 = (var33 = Math.signum(var24) - Math.signum(var20)) == 0.0 ? 0 : (var33 < 0.0 ? -1 : 1);
            if (var15 == null) {
               break label40;
            }

            if (var28 == 0) {
               var24 = var20;
               this.doubleVal2 = 0.0;
            }
         }

         double var34;
         var28 = (var34 = Math.abs(var18) - 0.025) == 0.0 ? 0 : (var34 < 0.0 ? -1 : 1);
      }

      if (var15 != null) {
         if (var28 < 0) {
            var22 = 0.0;
            this.doubleVal1 = 0.0;
         }

         double var35;
         var28 = (var35 = Math.abs(var20) - 0.025) == 0.0 ? 0 : (var35 < 0.0 ? -1 : 1);
      }

      if (var15 != null) {
         if (var28 < 0) {
            var24 = 0.0;
            this.doubleVal2 = 0.0;
         }

         var28 = 2;
      }

      double[] var29 = new double[var28];
      var29[0] = var1 + var22;
      var29[1] = Math.max(-90.0, Math.min(90.0, var3 + var24));
      return var29;
   }

   private static double fn3(double var0, double var2, double var4, double var6, double var8) {
      double var10 = Math.copySign(Math.min(var4, Math.sqrt(2.0 * var6 * Math.abs(var2))), var2);
      return var0 + Math.max(-var6 * var8, Math.min(var6 * var8, var10 - var0));
   }
}
