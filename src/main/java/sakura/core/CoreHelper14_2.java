package sakura.core;

import sakura.module.Module;

public final class CoreHelper14_2 {
   private static final int intVal1 = 1;
   private static final int intVal2 = 2;
   private static final int intVal3 = 4;
   private static final int intVal4 = 8;

   private CoreHelper14_2() {
   }

   public static boolean fn1(int var0, int var1, int var2) {
      Module[] var3 = Category.fn120();
      int var10000 = Math.abs(var0);
      int var10001 = var2;
      if (var3 != null) {
         if (var10000 > var2) {
            return false;
         }

         var10000 = Math.abs(var1);
         if (var3 == null) {
            return (var10000 != 0);
         }

         var10001 = var2;
      }

      return var10000 <= var10001;
   }

   public static int fn3(int var0, int var1, int var2, int var3) {
      Module[] var4;
      byte var5;
      int var6;
      int var10001;
      Module[] var10000 = Category.fn120();
      var5 = 0;
      var4 = var10000;
      var6 = var1 - var2;
      var10001 = var3;
      label81:
      if (var4 != null) {
         if (var6 <= var3) {
            var6 = var1 + var2;
            var10001 = 1;
            if (var4 == null) {
               break label81;
            }

            if (var6 >= 1) {
               var6 = Math.abs(var0);
               var10001 = var3 + var2;
               if (var4 == null) {
                  break label81;
               }

               if (var6 <= var10001) {
                  var5 |= 2;
               }
            }
         }

         var6 = var1 + var2;
         var10001 = -var3;
      }

      label71:
      if (var4 != null) {
         if (var6 >= var10001) {
            var6 = var1 - var2;
            var10001 = -1;
            if (var4 == null) {
               break label71;
            }

            if (var6 <= -1) {
               var6 = Math.abs(var0);
               var10001 = var3 + var2;
               if (var4 == null) {
                  break label71;
               }

               if (var6 <= var10001) {
                  var5 |= 1;
               }
            }
         }

         var6 = var0 - var2;
         var10001 = var3;
      }

      label60:
      if (var4 != null) {
         if (var6 <= var10001) {
            var6 = var0 + var2;
            var10001 = 1;
            if (var4 == null) {
               break label60;
            }

            if (var6 >= 1) {
               var6 = Math.abs(var1);
               var10001 = var3 + var2;
               if (var4 == null) {
                  break label60;
               }

               if (var6 <= var10001) {
                  var5 |= 4;
               }
            }
         }

         var6 = var0 + var2;
         if (var4 == null) {
            return var6;
         }

         var10001 = -var3;
      }

      if (var6 >= var10001) {
         var6 = var0 - var2;
         if (var4 == null) {
            return var6;
         }

         if (var6 <= -1) {
            var6 = Math.abs(var1);
            if (var4 == null) {
               return var6;
            }

            if (var6 <= var3 + var2) {
               var5 |= 8;
            }
         }
      }

      return var5;
   }

   public static boolean fn1(boolean var0, boolean var1, int var2, int var3, int var4) {
      Module[] var5 = Category.fn120();
      int var10000 = ((var0) ? 1 : 0);
      if (var5 != null) {
         if (var0) {
            return false;
         }

         var10000 = ((var1) ? 1 : 0);
      }

      if (var5 != null) {
         if (var10000 != 0) {
            return false;
         }

         var10000 = var2;
      }

      int var10001 = var3;
      if (var5 != null) {
         if (var10000 < var3) {
            return false;
         }

         var10000 = Integer.bitCount(var4);
         if (var5 == null) {
            return (var10000 != 0);
         }

         var10001 = 3;
      }

      return var10000 >= var10001;
   }
}
