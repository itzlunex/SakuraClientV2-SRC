package sakura.ui;

public final class UiHelper4 {
   private final double doubleVal1;
   private final double doubleVal2;
   private final boolean flag1;
   private final long longVal1;

   public UiHelper4(double var1, double var3, boolean var5, long var6) {
      this.doubleVal1 = fn27(var1);
      this.doubleVal2 = fn27(var3);
      this.flag1 = var5;
      this.longVal1 = var6;
   }

   private static double fn27(double var0) {
      return Double.isFinite(var0) ? Math.max(0.0, var0) : 0.0;
   }

   public double fn6(long var1) {
      String[] var3 = CombatTargetTracker.fn603();
      double var4 = this.doubleVal1 + (this.flag1 ? Math.max(0.0, (var1 - this.longVal1) / 1.0E9) : 0.0);
      double var10000 = this.doubleVal2;
      double var10001 = 0.0;
      if (var3 != null) {
         if (!(this.doubleVal2 > 0.0)) {
            return var4;
         }

         var10000 = this.doubleVal2;
         var10001 = var4;
      }

      return Math.min(var10000, var10001);
   }

   public float fn7(long var1) {
      String[] var3 = CombatTargetTracker.fn603();
      double var10000 = this.doubleVal2;
      double var10001 = 0.0;
      if (var3 != null) {
         if (!(this.doubleVal2 > 0.0)) {
            return -1.0F;
         }

         var10000 = 1.0;
         var10001 = this.fn6(var1) / this.doubleVal2;
      }

      return (float)Math.min(var10000, var10001);
   }

   public long fn569() {
      return (long)this.doubleVal2;
   }
}
