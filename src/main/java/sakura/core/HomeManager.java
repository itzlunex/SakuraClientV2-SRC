package sakura.core;

import sakura.module.Module;

public final class HomeManager {
   private Object field1;
   private int intVal1;
   private long longVal1;
   private boolean flag1;
   private static final long longVal2;
   private static final long longVal3;

   public String fn1(Object var1, int var2, long var3) {
      Module[] var10000 = Category.fn120();
      this.fn262();
      Module[] var5 = var10000;
      if (var1 != null) {
         int var6 = var2;
         int var10001 = 1;
         if (var5 != null) {
            if (var2 < 1) {
               return null;
            }

            var6 = var2;
            if (var5 == null) {
               return "delhome " + var2;
            }

            var10001 = (int)longVal2;
         }

         if (var6 <= var10001) {
            this.field1 = var1;
            this.intVal1 = var2;
            this.longVal1 = var3 + longVal3;
            this.flag1 = true;
            return "delhome " + this.intVal1;
         }
      }

      return null;
   }

   public String fn1(Object var1, long var2) {
      Module[] var4 = Category.fn120();
      Object var10000 = this;
      if (var4 != null) {
         if (!this.flag1) {
            return null;
         }

         var10000 = var1;
      }

      if (var10000 != this.field1) {
         this.fn262();
         return null;
      } else {
         long var7;
         int var6 = (var7 = var2 - this.longVal1 - 0L) == 0L ? 0 : (var7 < 0L ? -1 : 1);
         if (var4 != null) {
            if (var6 < 0) {
               return null;
            }

            var6 = this.intVal1;
         }

         String var5 = "sethome " + var6;
         this.fn262();
         return var5;
      }
   }

   public boolean fn261() {
      return this.flag1;
   }

   public void fn262() {
      this.flag1 = false;
      this.field1 = null;
      this.longVal1 = 0L;
   }

   static {
      long var2 = 3664479366501121402L;
      long var10002 = 1013610355815628064L ^ var2;
      byte var10001 = -1;
      longVal2 = var10002;
      long var0 = 3446012974658178806L;
      var10002 = 3446012974696639478L ^ var0;
      var10001 = -1;
      longVal3 = var10002;
   }
}
