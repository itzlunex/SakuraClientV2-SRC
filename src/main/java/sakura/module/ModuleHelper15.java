package sakura.module;

import sakura.core.Category;
import sakura.net.SubCategory;

public abstract class ModuleHelper15 extends Module {
   private static final Category field1;
   private static final String str1;

   public ModuleHelper15(String var1, String var2, SubCategory var3) {
      super(var1, var2, field1, var3);
   }

   private static Category fn104() {
      try {
         return Category.valueOf(str1);
      } catch (IllegalArgumentException var1) {
         return Category.field5;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] c = "P\u000fX".toCharArray();
      int[] k = {117, 44, 125, 110, 19, 113, 50};
      for (int i = 0; i < c.length; i++) {
         c[i] = (char)(c[i] ^ 117 ^ k[i % 7]);
      }
      str1 = new String(c).intern();
      field1 = fn104();
   }
}
