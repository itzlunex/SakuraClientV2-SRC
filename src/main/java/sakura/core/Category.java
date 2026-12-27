package sakura.core;

import sakura.module.Module;
import sakura.net.SubCategory;

public enum Category {
   field1("Render", SubCategory.field2),
   field2("World", SubCategory.field4),
   field3("Player", SubCategory.field3),
   field4("Interface", SubCategory.field5),
   field5("Client", SubCategory.field7),
   field6("PVP", SubCategory.field19),
   field7("Donutsmp", SubCategory.field41);

   public static final Category field8;
   public final String str1;
   public final SubCategory field9;
   private static Module[] arr1;
   private static final long[] arr2 = null;
   private static final Integer[] arr3 = null;

   private Category(String var3, SubCategory var4) {
      this.str1 = var3;
      this.field9 = var4;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      arr1 = new Module[3];
      field8 = field6;
   }
   public static void fn1(Module[] var0) {
      arr1 = var0;
   }

   public static Module[] fn120() {
      return arr1;
   }

   private static int fn6(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15880;
      if (arr3[var3] == null) {
         arr3[var3] = (int)(arr2[var3] ^ var1);
      }

      return arr3[var3];
   }
}
