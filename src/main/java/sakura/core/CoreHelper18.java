package sakura.core;

import sakura.module.Module;

public final class CoreHelper18 {
   private boolean flag1 = true;
   private static final long longVal1;

   public boolean fn1(double var1, int var3) {
      Module[] var4 = Category.fn120();
      int var10000 = ((Double.isFinite(var1)) ? 1 : 0);
      if (var4 != null) {
         if (var10000 != 0) {
            if (var4 == null) {
               return (var3 != 0);
            }

            if (var3 >= (int)longVal1) {
               if (var4 == null) {
                  return (var3 != 0);
               }

               if (var3 <= 2) {
                  double var6;
                  var10000 = (var6 = var1 - (var3 + 1)) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
                  if (var4 != null) {
                     if (var10000 >= 0) {
                        this.flag1 = true;
                     }

                     var10000 = ((this.flag1) ? 1 : 0);
                  }

                  if (var4 != null) {
                     if (var10000 != 0) {
                        double var7;
                        var10000 = (var7 = var1 - var3) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
                        if (var4 == null) {
                           return (var10000 != 0);
                        }

                        if (var10000 < 0) {
                           this.flag1 = false;
                           return true;
                        }
                     }

                     var10000 = 0;
                  }

                  return (var10000 != 0);
               }
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   public void fn105() {
      this.flag1 = true;
   }

   static {
      long var0 = 5951098894340488581L;
      long var10002 = -3266940541331471807L ^ var0;
      byte var10001 = -1;
      longVal1 = var10002;
   }
}
