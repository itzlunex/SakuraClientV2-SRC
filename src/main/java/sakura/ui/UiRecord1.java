package sakura.ui;

public record UiRecord1(int intVal1, int intVal2, int intVal3, int intVal4, Runnable field1) {
   public boolean fn9(double var1, double var3) {
      String[] var5 = CombatTargetTracker.fn603();
      double var6;
      int var10000 = (var6 = var1 - this.intVal1) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
      if (var5 != null) {
         if (var10000 < 0) {
            return false;
         }

         double var7;
         var10000 = (var7 = var1 - (this.intVal1 + this.intVal3)) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
      }

      if (var5 != null) {
         if (var10000 >= 0) {
            return false;
         }

         double var8;
         var10000 = (var8 = var3 - this.intVal2) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
      }

      if (var5 != null) {
         if (var10000 < 0) {
            return false;
         }

         double var9;
         var10000 = (var9 = var3 - (this.intVal2 + this.intVal4)) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
      }

      if (var5 == null) {
         return (var10000 != 0);
      } else {
         return (var10000 < 0);
      }
   }
}
