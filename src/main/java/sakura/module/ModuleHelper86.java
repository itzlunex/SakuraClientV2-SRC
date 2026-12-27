package sakura.module;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import sakura.screen.ClassicClickGuiScreen;
import sakura.screen.TexturePackProject;

public final class ModuleHelper86 {
   public int intVal1;
   public int intVal2;
   public int intVal3;
   public final List<ModuleHelper77> list1 = new ArrayList<>();
   private static String str1;
   private static long longVal1;

   public ModuleHelper86(int var1, int var2, int[] var3) {
      this.intVal1 = var1;
      this.intVal2 = var2;
      this.list1.add(new ModuleHelper77(str1, var3));
   }

   public ModuleHelper77 fn458() {
      return this.list1.get(this.intVal3);
   }

   public ModuleHelper86 fn459() {
      ModuleHelper86 var5 = null;
      ModuleHelper86 var2 = new ModuleHelper86(this.intVal1, this.intVal2, null);
      int var10000 = ClassicClickGuiScreen.fn365();
      var2.list1.clear();
      int var1 = var10000;
      var2.intVal3 = this.intVal3;
      Iterator var3 = this.list1.iterator();

      while (true) {
         if (var3.hasNext()) {
            ModuleHelper77 var4 = (ModuleHelper77)var3.next();
            var5 = var2;
            if (var1 != 0) {
               break;
            }

            var2.list1.add(var4.fn425());
            if (var1 == 0) {
               continue;
            }
         }

         var5 = var2;
         break;
      }

      return var5;
   }

   public int[] fn460() {
      int var10000 = ClassicClickGuiScreen.fn365();
      int[] var2 = new int[this.intVal1 * this.intVal2];
      int var1 = var10000;

      label33:
      for (ModuleHelper77 var4 : this.list1) {
         label38: {
            byte var6 = (byte)((var4.flag1) ? 1 : 0);
            if (var1 == 0) {
               if (!var4.flag1) {
                  break label38;
               }

               var6 = 0;
            }

            int var5 = var6;

            while (var5 < var2.length) {
               var2[var5] = TexturePackProject.fn6(var2[var5], var4.arr1[var5], var4.intVal1);
               var5++;
               if (var1 != 0) {
                  continue label33;
               }

               if (var1 != 0) {
                  break;
               }
            }
         }

         if (var1 != 0) {
            break;
         }
      }

      return var2;
   }

   public int fn461() {
      return this.intVal1 * this.intVal2 * 4 * this.list1.size() + this.list1.size() * (int)longVal1;
   }

   public void fn49(int var1) {
      int var10000 = ClassicClickGuiScreen.fn365();
      Iterator var3 = this.list1.iterator();
      int var2 = var10000;

      while (true) {
         if (var3.hasNext()) {
            ModuleHelper77 var4 = (ModuleHelper77)var3.next();
            var4.arr1 = TexturePackProject.fn1(var4.arr1, this.intVal1, this.intVal2, var1, var1);
            if (var2 != 0) {
               break;
            }

            if (var2 == 0) {
               continue;
            }
         }

         this.intVal1 = this.intVal2 = var1;
         break;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      char[] var10003 = "\f\u001c\u00100".toCharArray();
      int var10004 = var10003.length;
      int var2 = 0;
      byte var13 = 40;
      char[] var10002 = var10003;
      int var4 = var10004;
      char[] var17;
      byte var21;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var17 = var10003;
         var10005 = var2;
         char var10008 = var10003[var2];
         var10007 = 40;
         var10006 = var10008;
         switch (var2 % 7) {
            case 0:
               var21 = 102;
               break;
            case 1:
               var21 = 85;
               break;
            case 2:
               var21 = 75;
               break;
            case 3:
               var21 = 125;
               break;
            case 4:
               var21 = 112;
               break;
            case 5:
               var21 = 94;
               break;
            default:
               var21 = 15;
         }
      } else {
         var13 = 40;
         var4 = var10004;
         if (var10004 <= var2) {
            String var16 = new String(var10003).intern();
            byte var8 = -1;
            str1 = var16;
            long var3 = 4179753274797102691L;
            long var12 = 5193536388977301027L ^ var3;
            var8 = -1;
            longVal1 = var12;
            break label999;
         }

         var17 = var10003;
         var10005 = var2;
         char var22 = var10003[var2];
         var10007 = 40;
         var10006 = var22;
         switch (var2 % 7) {
            case 0:
               var21 = 102;
               break;
            case 1:
               var21 = 85;
               break;
            case 2:
               var21 = 75;
               break;
            case 3:
               var21 = 125;
               break;
            case 4:
               var21 = 112;
               break;
            case 5:
               var21 = 94;
               break;
            default:
               var21 = 15;
         }
      }

      while (true) {
         var17[var10005] = (char)(var10006 ^ var10007 ^ var21);
         var2++;
         if (var13 == 0) {
            var17 = var10002;
            var10005 = var13;
            char var24 = var10002[var13];
            var10007 = var13;
            var10006 = var24;
            switch (var2 % 7) {
               case 0:
                  var21 = 102;
                  break;
               case 1:
                  var21 = 85;
                  break;
               case 2:
                  var21 = 75;
                  break;
               case 3:
                  var21 = 125;
                  break;
               case 4:
                  var21 = 112;
                  break;
               case 5:
                  var21 = 94;
                  break;
               default:
                  var21 = 15;
            }
         } else {
            if (var4 <= var2) {
               String var15 = new String(var10002).intern();
               byte var6 = -1;
               str1 = var15;
               long var0 = 4179753274797102691L;
               long var11 = 5193536388977301027L ^ var0;
               var6 = -1;
               longVal1 = var11;
               break label999;
            }

            var17 = var10002;
            var10005 = var2;
            char var23 = var10002[var2];
            var10007 = var13;
            var10006 = var23;
            switch (var2 % 7) {
               case 0:
                  var21 = 102;
                  break;
               case 1:
                  var21 = 85;
                  break;
               case 2:
                  var21 = 75;
                  break;
               case 3:
                  var21 = 125;
                  break;
               case 4:
                  var21 = 112;
                  break;
               case 5:
                  var21 = 94;
                  break;
               default:
                  var21 = 15;
            }
         }
      }
         }
   }
}
