package sakura.util;

import sakura.ui.UiHelper4;

public final class UtilHelper9 {
   private final boolean flag1;
   private final boolean flag2;
   private final boolean flag3;
   private final boolean flag4;
   private final String str1;
   private final String str2;
   private final String str3;
   private final UiHelper4 field1;
   private final double doubleVal1;
   public String str4 = "";
   private static String str5;

   public UtilHelper9(boolean var1, boolean var2, boolean var3, boolean var4, String var5, String var6, String var7, long var8, long var10) {
      this(var1, var2, var3, var4, var5, var6, var7, (double)var8, (double)var10);
   }

   public UtilHelper9(boolean var1, boolean var2, boolean var3, boolean var4, String var5, String var6, String var7, double var8, double var10) {
      this.flag1 = var1;
      this.flag2 = var2;
      this.flag3 = var3;
      this.flag4 = var4;
      this.str1 = var5 == null ? "" : var5;
      this.str2 = var6 == null ? "" : var6;
      this.str3 = var7 == null ? "" : var7;
      this.doubleVal1 = var10;
      this.field1 = new UiHelper4(var8, var10, var3, System.nanoTime());
   }

   public long fn52() {
      return Math.round(this.doubleVal1);
   }

   public long fn53() {
      return Math.round(this.field1.fn6(System.nanoTime()) * 1000.0);
   }

   public boolean fn54() {
      int[] var1 = UtilHelper3_2.fn69();
      boolean var10000 = this.str1.isEmpty();
      if (var1 != null) {
         var10000 = !var10000;
      }

      return var10000;
   }

   public String fn55() {
      int[] var1 = UtilHelper3_2.fn69();
      boolean var10000 = this.str1.isEmpty();
      if (var1 != null) {
         if (var10000) {
            return "";
         }

         if (var1 == null) {
            return this.str2 + str5 + this.str1;
         }

         var10000 = this.str2.isEmpty();
      }

      return var10000 ? this.str1 : this.str2 + str5 + this.str1;
   }

   public float fn56() {
      return this.field1.fn7(System.nanoTime());
   }

   public boolean fn57() {
      return this.flag1;
   }

   public boolean fn58() {
      return this.flag2;
   }

   public boolean fn59() {
      return this.flag3;
   }

   public boolean fn60() {
      return this.flag4;
   }

   public String fn61() {
      return this.str1;
   }

   public String fn62() {
      return this.str2;
   }

   public String fn63() {
      return this.str3;
   }

   public long fn64() {
      return (long)this.field1.fn6(System.nanoTime());
   }

   public long fn65() {
      return this.field1.fn569();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      char[] var10003 = "\u0006(\b".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 68;
      char[] var10002 = var10003;
      int var1 = var10004;
      byte var10;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10 = 68;
         var10006 = var0;
      } else {
         var6 = 68;
         var1 = var10004;
         if (var10004 <= var0) {
            String var9 = new String(var10003).intern();
            byte var4 = -1;
            str5 = var9;
            break label999;
         }

         var10005 = var10003;
         var10 = 68;
         var10006 = var0;
      }

      while (true) {
         var10005[var10006] = (char)(var10005[var10006] ^ var10 ^ switch (var0 % 7) {
            case 0 -> 98;
            case 1 -> 65;
            case 2 -> 108;
            case 3 -> 99;
            case 4 -> 15;
            case 5 -> 78;
            default -> 35;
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
               str5 = var8;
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
