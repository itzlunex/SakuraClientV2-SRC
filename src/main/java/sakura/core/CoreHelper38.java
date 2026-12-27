package sakura.core;

import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2769;
import net.minecraft.class_7923;
import sakura.module.Module;

public final class CoreHelper38 {
   private static final Map<class_2248, String> map1 = new IdentityHashMap<>();

   public static String fn3(class_2680 var0) {
      return map1.computeIfAbsent(var0.method_26204(), var0x -> class_7923.field_41175.method_10221(var0x).method_12832());
   }

   public static int fn1(class_2680 var0, String var1, int var2) {
      int var9 = 0;
      Module[] var10000 = Category.fn120();
      Iterator var4 = var0.method_11656().entrySet().iterator();
      Module[] var3 = var10000;

      label35: {
         while (true) {
            if (var4.hasNext()) {
               label39: {
                  Entry var5 = (Entry)var4.next();
                  Object var8 = ((class_2769)var5.getKey()).method_11899();
                  if (var3 != null) {
                     var9 = ((var8.equals(var1)) ? 1 : 0);
                     if (var3 == null) {
                        break;
                     }

                     if (var9 == 0) {
                        break label39;
                     }

                     var8 = var5.getValue();
                  }

                  Object var7 = var8;
                  var10000 = (Module[])var7;
                  if (var3 == null) {
                     break label35;
                  }

                  if (var7 instanceof Integer) {
                     var10000 = (Module[])var7;
                     break label35;
                  }
               }

               if (var3 != null) {
                  continue;
               }
            }

            var9 = var2;
            break;
         }

         return var9;
      }

      Integer var6 = 0;
      return var6;
   }

   public static boolean fn1(class_2680 var0, String var1) {
      boolean var5 = false;
      Module[] var10000 = Category.fn120();
      Iterator var3 = var0.method_11656().entrySet().iterator();
      Module[] var2 = var10000;

      while (true) {
         if (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            var5 = ((class_2769)var4.getKey()).method_11899().equals(var1);
            if (var2 == null) {
               break;
            }

            if (var2 == null) {
               return var5;
            }

            if (var5) {
               return Boolean.TRUE.equals(var4.getValue());
            }

            if (var2 != null) {
               continue;
            }
         }

         var5 = false;
         break;
      }

      return var5;
   }

   public static int fn2(class_2680 var0, String var1, int var2) {
      int var10 = 0;
      int var12 = 0;
      Module[] var10000 = Category.fn120();
      Iterator var4 = var0.method_28501().iterator();
      Module[] var3 = var10000;

      class_2769 var5;
      while (true) {
         if (var4.hasNext()) {
            var5 = (class_2769)var4.next();
            var10 = ((var5.method_11899().equals(var1)) ? 1 : 0);
            if (var3 == null) {
               return var10;
            }

            if (var3 == null) {
               break;
            }

            if (var10 != 0) {
               var10 = -1;
               break;
            }

            if (var3 != null) {
               continue;
            }
         }

         return var2;
      }

      int var6 = var10;
      Iterator var7 = var5.method_11898().iterator();

      while (true) {
         if (var7.hasNext()) {
            label31: {
               Comparable var8 = (Comparable)var7.next();
               Comparable var11 = var8;
               if (var3 != null) {
                  var12 = ((var8 instanceof Integer) ? 1 : 0);
                  if (var3 == null) {
                     break;
                  }

                  if (var12 == 0) {
                     break label31;
                  }

                  var11 = var8;
               }

               Integer var9 = (Integer)var11;
               var6 = Math.max(var6, var9);
            }

            if (var3 != null) {
               continue;
            }
         }

         var12 = var6;
         break;
      }

      return var12;
   }

   public static class_2338 fn2(class_2338 var0, int var1, int var2, int var3) {
      return new class_2338(var0.method_10263() + var1, var0.method_10264() + var2, var0.method_10260() + var3);
   }
}
