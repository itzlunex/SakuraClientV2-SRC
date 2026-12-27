package sakura.core;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeSet;
import net.minecraft.class_638;
import net.minecraft.class_742;
import sakura.event.StringListSetting;
import sakura.module.CombatModule;
import sakura.module.Module;

public final class CoreHelper80 extends StringListSetting {
   private static String str1;
   private static long longVal1;

   public CoreHelper80() {
      super(str1, List.of());
   }

   @Override
   public List<String> fn315() {
      Module[] var10000 = Category.fn120();
      TreeSet var2 = new TreeSet<>(this.fn724());
      Module[] var1 = var10000;
      class_638 var5 = Module.mcObj1.field_1687;
      if (var1 != null) {
         if (Module.mcObj1.field_1687 == null) {
            return List.copyOf(var2);
         }

         var5 = Module.mcObj1.field_1687;
      }

      for (class_742 var4 : var5.method_18456()) {
         if (var4 != CombatModule.fn305()) {
            var2.add(var4.method_5477().getString());
         }

         if (var1 == null) {
            break;
         }
      }

      return List.copyOf(var2);
   }

   @Override
   public JsonElement fn145() {
      JsonArray var5 = null;
      JsonArray var2 = new JsonArray();
      Module[] var10000 = Category.fn120();
      Iterator var3 = this.fn724().iterator();
      Module[] var1 = var10000;

      while (true) {
         if (var3.hasNext()) {
            String var4 = (String)var3.next();
            var5 = var2;
            if (var1 == null) {
               break;
            }

            var2.add(var4);
            if (var1 != null) {
               continue;
            }
         }

         var5 = var2;
         break;
      }

      return var5;
   }

   @Override
   public void fn1(JsonElement var1) {
      Module[] var10000 = Category.fn120();
      LinkedHashSet var3 = new LinkedHashSet();
      Module[] var2 = var10000;
      if (var2 != null) {
         if (var1.isJsonArray()) {
            for (JsonElement var5 : var1.getAsJsonArray()) {
               if (var2 == null) {
                  return;
               }

               label45: {
                  int var6 = ((var5.isJsonPrimitive()) ? 1 : 0);
                  if (var2 != null) {
                     if (var6 == 0) {
                        break label45;
                     }

                     var6 = var5.getAsString().length();
                  }

                  if (var2 != null && var6 <= (int)longVal1) {
                     var3.add(var5.getAsString());
                  }
               }

               if (var2 == null) {
                  break;
               }
            }
         }

         this.fn4(var3);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      labelStatic: {
      char[] var10003 = "\u0015DV\u000f=\u0003z".toCharArray();
      int var10004 = var10003.length;
      int var2 = 0;
      byte var13 = 69;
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
         var10007 = 69;
         var10006 = var10008;
         switch (var2 % 7) {
            case 0:
               var21 = 22;
               break;
            case 1:
               var21 = 115;
               break;
            case 2:
               var21 = 122;
               break;
            case 3:
               var21 = 47;
               break;
            case 4:
               var21 = 22;
               break;
            case 5:
               var21 = 34;
               break;
            default:
               var21 = 76;
         }
      } else {
         var13 = 69;
         var4 = var10004;
         if (var10004 <= var2) {
            String var16 = new String(var10003).intern();
            byte var8 = -1;
            str1 = var16;
            long var3 = 3914831526270693932L;
            long var12 = 453342938032599660L ^ var3;
            var8 = -1;
            longVal1 = var12;
            break labelStatic;
         }

         var17 = var10003;
         var10005 = var2;
         char var22 = var10003[var2];
         var10007 = 69;
         var10006 = var22;
         switch (var2 % 7) {
            case 0:
               var21 = 22;
               break;
            case 1:
               var21 = 115;
               break;
            case 2:
               var21 = 122;
               break;
            case 3:
               var21 = 47;
               break;
            case 4:
               var21 = 22;
               break;
            case 5:
               var21 = 34;
               break;
            default:
               var21 = 76;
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
                  var21 = 22;
                  break;
               case 1:
                  var21 = 115;
                  break;
               case 2:
                  var21 = 122;
                  break;
               case 3:
                  var21 = 47;
                  break;
               case 4:
                  var21 = 22;
                  break;
               case 5:
                  var21 = 34;
                  break;
               default:
                  var21 = 76;
            }
         } else {
            if (var4 <= var2) {
               String var15 = new String(var10002).intern();
               byte var6 = -1;
               str1 = var15;
               long var0 = 3914831526270693932L;
               long var11 = 453342938032599660L ^ var0;
               var6 = -1;
               longVal1 = var11;
               break labelStatic;
            }

            var17 = var10002;
            var10005 = var2;
            char var23 = var10002[var2];
            var10007 = var13;
            var10006 = var23;
            switch (var2 % 7) {
               case 0:
                  var21 = 22;
                  break;
               case 1:
                  var21 = 115;
                  break;
               case 2:
                  var21 = 122;
                  break;
               case 3:
                  var21 = 47;
                  break;
               case 4:
                  var21 = 22;
                  break;
               case 5:
                  var21 = 34;
                  break;
               default:
                  var21 = 76;
            }
         }
      }
      }
   }
}
