package sakura.util;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_746;

public final class UtilHelper2 {
   private static final class_310 mcObj1 = class_310.method_1551();
   private static final List<Consumer<class_1309>> list1 = new ArrayList<>();
   private static class_1309 mcObj2;
   private static long longVal1;
   private static boolean flag1;
   private static int intVal1;
   private static int intVal2;
   private static long longVal2 = System.currentTimeMillis();
   private static boolean flag2;
   private static int intVal3;
   private static long longVal3;
   private static double doubleVal1;

   private UtilHelper2() {
   }

   public static void fn1(Consumer<class_1309> var0) {
      list1.add(var0);
   }

   public static void fn1(class_1297 var0) {
      int[] var1 = UtilHelper3_2.fn69();
      class_1297 var10000 = var0;
      if (var1 != null) {
         if (!(var0 instanceof class_1309)) {
            return;
         }

         var10000 = var0;
      }

      class_1309 var2 = (class_1309)var10000;
      class_1309 var5 = var2;
      if (var1 != null) {
         if (!var2.method_5805()) {
            return;
         }

         var5 = var2;
      }

      if (var1 != null) {
         if (var5 != mcObj2) {
            flag1 = false;
         }

         var5 = var2;
      }

      mcObj2 = var5;
      long var3 = System.currentTimeMillis();
      longVal1 = var3;
      class_746 var6 = mcObj1.field_1724;
      if (var1 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var6 = mcObj1.field_1724;
      }

      doubleVal1 = Math.sqrt(var6.method_5858(var0));
      long var8;
      int var7 = (var8 = var3 - longVal3 - 4000L) == 0L ? 0 : (var8 < 0L ? -1 : 1);
      if (var1 != null) {
         var7 = var7 < 0 ? intVal3 + 1 : 1;
      }

      intVal3 = var7;
      longVal3 = var3;
   }

   public static void fn21() {
      boolean var12 = false;
      float var8 = 0.0F;
      int var9 = 0;
      int[] var0;
      long var1;
      label145: {
         int[] var10000 = UtilHelper3_2.fn69();
         var1 = System.currentTimeMillis();
         var0 = var10000;
         class_1309 var7 = mcObj2;
         if (var0 != null) {
            if (mcObj2 == null) {
               break label145;
            }

            var7 = mcObj2;
         }

         var8 = ((var7.method_29504()) ? 1.0F : 0.0F);
         label125:
         if (var0 != null) {
            if (var8 == 0) {
               float var14;
               var8 = (var14 = mcObj2.method_6032() - 0.0F) == 0.0F ? 0 : (var14 < 0.0F ? -1 : 1);
               if (var0 == null) {
                  break label125;
               }

               if (var8 > 0) {
                  var8 = 0;
                  break label125;
               }
            }

            var8 = 1;
         }

         label137: {
            int var3 = (int)(var8);
            var9 = var3;
            label116:
            if (var0 != null) {
               if (var3 != 0) {
                  var9 = ((flag1) ? 1 : 0);
                  if (var0 == null) {
                     break label116;
                  }

                  if (!flag1) {
                     long var15;
                     var9 = (var15 = var1 - longVal1 - 4000L) == 0L ? 0 : (var15 < 0L ? -1 : 1);
                     if (var0 == null) {
                        break label116;
                     }

                     if (var9 < 0) {
                        label108: {
                           flag1 = true;
                           int var10 = ((mcObj2 instanceof class_1657) ? 1 : 0);
                           if (var0 != null) {
                              if (var10 == 0) {
                                 break label108;
                              }

                              var10 = intVal1 + 1;
                           }

                           intVal1 = var10;
                        }

                        for (Consumer var5 : list1) {
                           var5.accept(mcObj2);
                           if (var0 == null) {
                              break label137;
                           }

                           if (var0 == null) {
                              break;
                           }
                        }
                     }
                  }
               }

               long var16;
               var9 = (var16 = var1 - longVal1 - 20000L) == 0L ? 0 : (var16 < 0L ? -1 : 1);
            }

            if (var0 != null) {
               if (var9 > 0) {
                  break label137;
               }

               var9 = ((mcObj2.method_31481()) ? 1 : 0);
            }

            if (var0 != null) {
               if (var9 == 0) {
                  break label145;
               }

               long var17;
               var9 = (var17 = var1 - longVal1 - 2000L) == 0L ? 0 : (var17 < 0L ? -1 : 1);
            }

            if (var9 <= 0) {
               break label145;
            }
         }

         mcObj2 = null;
      }

      label146: {
         class_746 var11 = mcObj1.field_1724;
         if (var0 != null) {
            if (mcObj1.field_1724 == null) {
               break label146;
            }

            var11 = mcObj1.field_1724;
         }

         boolean var6 = var11.method_29504();
         var12 = var6;
         label72:
         if (var0 != null) {
            if (var6) {
               var12 = flag2;
               if (var0 == null) {
                  break label72;
               }

               if (!flag2) {
                  intVal2++;
               }
            }

            var12 = var6;
         }

         flag2 = var12;
      }

      int var13 = intVal3;
      if (var0 != null) {
         if (intVal3 <= 0) {
            return;
         }

         long var18;
         var13 = (var18 = var1 - longVal3 - 5000L) == 0L ? 0 : (var18 < 0L ? -1 : 1);
      }

      if (var0 != null) {
         if (var13 <= 0) {
            return;
         }

         var13 = 0;
      }

      intVal3 = var13;
   }

   public static class_1309 fn1(boolean var0, long var1, boolean var3) {
      return fn1(var0, var1, var3, 48.0);
   }

   public static class_1309 fn1(boolean var0, long var1, boolean var3, double var4) {
      int[] var6 = UtilHelper3_2.fn69();
      if (mcObj1.field_1724 == null) {
         return null;
      } else {
         class_1309 var9;
         label61: {
            label60:
            if (var0) {
               class_1297 var8 = mcObj1.field_1692;
               class_1297 var10000 = var8;
               if (var6 != null) {
                  if (!(var8 instanceof class_1309)) {
                     break label60;
                  }

                  var10000 = var8;
               }

               class_1309 var7 = (class_1309)var10000;
               var9 = var7;
               if (var6 == null) {
                  break label61;
               }

               if (fn1(var7, var3)) {
                  return var7;
               }
            }

            var9 = mcObj2;
         }

         if (var6 != null) {
            if (var9 == null) {
               return null;
            }

            var9 = mcObj2;
         }

         int var10 = ((fn1(var9, var3)) ? 1 : 0);
         if (var6 != null) {
            if (var10 == 0) {
               return null;
            }

            long var12;
            var10 = (var12 = System.currentTimeMillis() - longVal1 - var1) == 0L ? 0 : (var12 < 0L ? -1 : 1);
         }

         if (var6 != null) {
            if (var10 >= 0) {
               return null;
            }

            if (var6 == null) {
               return mcObj2;
            }

            double var13;
            var10 = (var13 = mcObj2.method_5858(mcObj1.field_1724) - var4 * var4) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
         }

         return var10 < 0 ? mcObj2 : null;
      }
   }

   private static boolean fn1(class_1309 var0, boolean var1) {
      int[] var2;
      class_1309 var3;
      label43: {
         var2 = UtilHelper3_2.fn69();
         boolean var10000 = var0.method_5805();
         if (var2 != null) {
            if (!var10000) {
               return false;
            }

            var3 = var0;
            if (var2 == null) {
               break label43;
            }

            var10000 = var0.method_31481();
         }

         if (var10000) {
            return false;
         }

         var3 = var0;
      }

      if (var3 != mcObj1.field_1724) {
         if (var2 == null) {
            return var1;
         }

         if (!var1) {
            return true;
         }

         boolean var4 = var0 instanceof class_1657;
         if (var2 == null) {
            return var4;
         }

         if (var4) {
            return true;
         }
      }

      return false;
   }

   public static void fn22() {
      intVal1 = 0;
      intVal2 = 0;
      longVal2 = System.currentTimeMillis();
      mcObj2 = null;
      intVal3 = 0;
      doubleVal1 = 0.0;
   }

   public static int fn23() {
      return intVal1;
   }

   public static int fn24() {
      return intVal2;
   }

   public static long fn25() {
      return System.currentTimeMillis() - longVal2;
   }

   public static int fn26() {
      return intVal3;
   }

   public static boolean fn1(class_1297 var0, long var1) {
      int[] var3 = UtilHelper3_2.fn69();
      class_1297 var10000 = var0;
      if (var3 != null) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      if (var10000 == mcObj2) {
         long var5;
         int var4 = (var5 = System.currentTimeMillis() - longVal1 - var1) == 0L ? 0 : (var5 < 0L ? -1 : 1);
         if (var3 == null) {
            return (var4 != 0);
         }

         if (var4 < 0) {
            return true;
         }
      }

      return false;
   }

   public static double fn27() {
      return doubleVal1;
   }
}
