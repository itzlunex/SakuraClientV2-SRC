package sakura.util;

public final class KeyNameHelper {
   private static String str1;

   private KeyNameHelper() {
   }

   public static String fn9(int param0) {
      if (param0 < 0) {
         return str1 != null ? str1 : "None";
      }
      try {
         String var2 = net.minecraft.class_3675.class_307.field_1668.method_1447(param0).method_27445().getString();
         return var2.length() == 1 ? var2.toUpperCase() : var2;
      } catch (Exception var2) {
         return "#" + param0;
      }
   }

   private static RuntimeException fn1(RuntimeException var0) {
      return var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      char[] var10003 = "C~T\u0011".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 105;
      char[] var10002 = var10003;
      int var1 = var10004;
      byte var10;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10 = 105;
         var10006 = var0;
      } else {
         var6 = 105;
         var1 = var10004;
         if (var10004 <= var0) {
            String var9 = new String(var10003).intern();
            byte var4 = -1;
            str1 = var9;
            break label999;
         }

         var10005 = var10003;
         var10 = 105;
         var10006 = var0;
      }

      while (true) {
         var10005[var10006] = (char)(var10005[var10006] ^ var10 ^ switch (var0 % 7) {
            case 0 -> 100;
            case 1 -> 120;
            case 2 -> 83;
            case 3 -> 29;
            case 4 -> 60;
            case 5 -> 67;
            default -> 44;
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
