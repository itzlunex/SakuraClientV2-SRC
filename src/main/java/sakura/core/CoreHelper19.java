package sakura.core;

import net.minecraft.class_2960;
import net.minecraft.class_332;
import sakura.pvp.PvpOverlayHelper;

public final class CoreHelper19 {
   private static class_2960 mcObj1;

   private CoreHelper19() {
   }

   public static void fn2(class_332 var0, float var1, float var2, float var3, int var4) {
      PvpOverlayHelper.fn1(var0, var1, var2, var3, var4);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      String[] var0 = new String[2];
      int var4 = 0;
      String var3 = " 2\u0013LW\u0011\u0016'6\u0000MP\u0002\u0002 |\u001fLL_\u0003<=\rM\u000b\u0000\t4";
      int var5 = " 2\u0013LW\u0011\u0016'6\u0000MP\u0002\u0002 |\u001fLL_\u0003<=\rM\u000b\u0000\t4".length();
      char var2 = 6;
      int var1 = -1;

      while (true) {
         char[] var10002;
         label39: {
            char[] var10003 = var3.substring(++var1, var1 + var2).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 122;
            var10002 = var10003;
            int var8 = var10004;
            byte var16;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var16 = 122;
               var10006 = var6;
            } else {
               var13 = 122;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label39;
               }

               var10005 = var10003;
               var16 = 122;
               var10006 = var6;
            }

            while (true) {
               var10005[var10006] = (char)(var10005[var10006] ^ var16 ^ switch (var6 % 7) {
                  case 0 -> 41;
                  case 1 -> 41;
                  case 2 -> 2;
                  case 3 -> 67;
                  case 4 -> 95;
                  case 5 -> 10;
                  default -> 29;
               });
               var6++;
               if (var13 == 0) {
                  var10006 = var13;
                  var10005 = var10002;
                  var16 = var13;
               } else {
                  if (var8 <= var6) {
                     break;
                  }

                  var10005 = var10002;
                  var16 = var13;
                  var10006 = var6;
               }
            }
         }

         String var15 = new String(var10002).intern();
         byte var10 = -1;
         var0[var4++] = var15;
         if ((var1 += var2) >= var5) {
            mcObj1 = class_2960.method_60655(var0[0], var0[1]);
            break label999;
         }

         var2 = var3.charAt(var1);
      }
         }
   }
}
