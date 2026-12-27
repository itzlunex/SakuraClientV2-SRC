package sakura.ui;

public final class UiHelper3_2 {
   private UiHelper3_2() {
   }

   public static double fn26(double var0) {
      String[] var2 = CombatTargetTracker.fn603();
      double var10000 = var0;
      if (var2 != null) {
         var10000 = Double.isFinite(var0) ? Math.max(0.0, Math.min(100.0, var0)) : 100.0;
      }

      return var10000;
   }

   public static double fn11(double var0, double var2, double var4) {
      String[] var10000 = CombatTargetTracker.fn603();
      double var7 = fn26(var4);
      String[] var6 = var10000;
      double var12;
      int var9 = (var12 = var7 - 0.0) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
      if (var6 != null) {
         if (var9 == 0) {
            return var0;
         }

         if (var6 == null) {
            return var7 + 100.0;
         }

         double var13;
         var9 = (var13 = var7 - 100.0) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
      }

      return (var9 == 0) ? var2 : var0 + (var2 - var0) * (var7 / 100.0);
   }

   public static double fn8(double var0, double var2) {
      String[] var10000 = CombatTargetTracker.fn603();
      double var5 = fn26(var2);
      String[] var4 = var10000;
      double var7 = var5;
      double var10001 = 100.0;
      if (var4 != null) {
         if (var5 == 100.0) {
            return var0;
         }

         var7 = var0;
         var10001 = var5 / 100.0;
      }

      return var7 * var10001;
   }

   public static float fn2(float var0, double var1) {
      String[] var3 = CombatTargetTracker.fn603();
      double var10000 = var1;
      if (var3 != null) {
         if (!Double.isFinite(var1)) {
            return var0;
         }

         var10000 = var0 * Math.max(1.0, Math.min(5.0, var1));
      }

      return (float)var10000;
   }
}
