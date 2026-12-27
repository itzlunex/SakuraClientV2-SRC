package sakura.core;

import net.minecraft.class_310;
import net.minecraft.class_408;
import sakura.module.Module;

public final class CoreHelper91 implements Runnable {
   private static String str1;

   @Override
   public void run() {
      Module[] var10000 = Category.fn120();
      class_310 var2 = class_310.method_1551();
      Module[] var1 = var10000;
      class_310 var3 = var2;
      if (var1 != null) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.execute(() -> var2.method_1507(new class_408(str1, false)));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      char[] var10003 = "\u0007G{|H,\u0011\u0005WodI1\u001dEG}7".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 25;
      char[] var10002 = var10003;
      int var1 = var10004;
      byte var10;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10 = 25;
         var10006 = var0;
      } else {
         var6 = 25;
         var1 = var10004;
         if (var10004 <= var0) {
            String var9 = new String(var10003).intern();
            byte var4 = -1;
            str1 = var9;
            break label999;
         }

         var10005 = var10003;
         var10 = 25;
         var10006 = var0;
      }

      while (true) {
         var10005[var10006] = (char)(var10005[var10006] ^ var10 ^ switch (var0 % 7) {
            case 0 -> 49;
            case 1 -> 45;
            case 2 -> 3;
            case 3 -> 14;
            case 4 -> 36;
            case 5 -> 71;
            default -> 105;
         });
         var0++;
         if (var6 == 0) {
            var10006 = var6;
            var10005 = var10002;
            var10 = var6;
         } else {
            if (var1 <= var0) {
               String var8 = new String(var10002).intern();
               byte var3 = -1;
               str1 = var8;
               break label999;
            }

            var10005 = var10002;
            var10 = var6;
            var10006 = var0;
         }
      }
         }
   }
}
