package sakura.ui;

public final class UiHelper6 {
   private static final long longVal1;

   private UiHelper6() {
   }

   public static double[] fn1(double var0, double var2, double var4, int var6) {
      String[] var10000 = CombatTargetTracker.fn603();
      double var8 = Math.hypot(var0, var2);
      String[] var7 = var10000;
      double var18 = var8;
      double var10001 = 1.0E-6;
      if (var7 != null) {
         if (var8 < 1.0E-6) {
            return new double[]{0.0, 0.0};
         }

         var18 = -0.7;
         var10001 = Math.min(0.7, (var8 - var4) * 0.8);
      }

      double var10 = Math.max(var18, var10001);
      double var12 = var0 / var8 * var10 - var2 / var8 * var6;
      double var14 = var2 / var8 * var10 + var0 / var8 * var6;
      double var16 = Math.hypot(var12, var14);
      return new double[]{var12 / Math.max(1.0, var16), var14 / Math.max(1.0, var16)};
   }

   public static int[] fn17(float var0, float var1) {
      int var10000;
      String[] var2 = CombatTargetTracker.fn603();
      var10000 = ((Float.isFinite(var0)) ? 1 : 0);
      label38:
      if (var2 != null) {
         if (var10000 != 0) {
            var10000 = ((Float.isFinite(var1)) ? 1 : 0);
            if (var2 == null) {
               break label38;
            }

            if (var10000 != 0) {
               double var7;
               var10000 = (var7 = Math.hypot(var0, var1) - 1.0E-4) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
               if (var2 == null) {
                  break label38;
               }

               if (var10000 >= 0) {
                  int var3 = Math.floorMod((int)Math.round(Math.atan2(var0, var1) / (Math.PI / 4)), (int)longVal1);
                  var10000 = var3;
                  if (var2 != null) {
                     switch (var3) {
                        case 0:
                           return new int[]{0, 1};
                        case 1:
                           return new int[]{1, 1};
                        case 2:
                           return new int[]{1, 0};
                        case 3:
                           return new int[]{1, -1};
                        case 4:
                           return new int[]{0, -1};
                        case 5:
                           return new int[]{-1, -1};
                        case 6:
                           return new int[]{-1, 0};
                        default:
                           var10000 = 2;
                     }
                  }

                  int[] var5 = new int[var10000];
                  var5[0] = -1;
                  var5[1] = 1;
                  return var5;
               }
            }
         }

         var10000 = 2;
      }

      int[] var6 = new int[var10000];
      var6[0] = 0;
      var6[1] = 0;
      return var6;
   }

   public static float[] fn4(double var0, double var2, float var4) {
      double var5 = Math.toRadians(var4);
      return new float[]{(float)(var0 * Math.cos(var5) + var2 * Math.sin(var5)), (float)(-var0 * Math.sin(var5) + var2 * Math.cos(var5))};
   }

   static {
      long var0 = 3349541075458760335L;
      long var10002 = -4326528744873484665L ^ var0;
      byte var10001 = -1;
      longVal1 = var10002;
   }
}
