package sakura.util;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class LrcParser {
   private static final Pattern field1;
   private static final Pattern field2;
   private static final long[] arr1 = new long[0];
   private static List<LyricLine> list1;
   private static LyricLine field3;
   private static LyricLine field4;
   private static int intVal1 = -1;
   private static long[] arr2 = arr1;

   private LrcParser() {
   }

   public static String[] fn10(String var0) {
      int[] var1;
      String var3;
      label25: {
         var1 = UtilHelper3_2.fn69();
         var3 = var0;
         if (var1 != null) {
            if (var0 == null) {
               var3 = "";
               break label25;
            }

            var3 = var0;
         }

         var3 = var3.trim();
      }

      String var2 = var3;
      byte var4 = (byte)((var2.isEmpty()) ? 1 : 0);
      if (var1 != null) {
         if (var4 == 0) {
            return field1.split(var2);
         }

         var4 = 0;
      }

      return new String[var4];
   }

   private static double fn11(String var0) {
      int var6 = 0;
      int[] var10000 = UtilHelper3_2.fn69();
      Matcher var2 = field2.matcher(var0);
      int[] var1 = var10000;
      int var3 = 0;

      while (var2.find()) {
         var3++;
         if (var1 == null) {
            break;
         }
      }

      int var4 = 0;
      int var5 = 0;

      while (true) {
         if (var5 < var0.length()) {
            var6 = ((Character.isLetterOrDigit(var0.charAt(var5))) ? 1 : 0);
            if (var1 == null) {
               break;
            }

            if (var6 != 0) {
               var4++;
            }

            var5++;
            if (var1 != null) {
               continue;
            }
         }

         var6 = var4;
         break;
      }

      if (var1 != null) {
         if (var6 == 0) {
            return 0.25;
         }

         var6 = Math.max(1, var3);
      }

      return var6 + 0.35;
   }

   private static int fn12(String var0) {
      int[] var10000 = UtilHelper3_2.fn69();
      Matcher var2 = field2.matcher(var0);
      int[] var1 = var10000;
      int var3 = 0;

      while (var2.find()) {
         var3++;
         if (var1 == null) {
            break;
         }
      }

      return Math.max(1, var3);
   }

   public static long[] fn1(List<LyricLine> var0, int var1) {
      int[] var2 = UtilHelper3_2.fn69();
      if (var0 != null) {
         int var10000 = var1;
         if (var2 != null) {
            if (var1 < 0) {
               return arr1;
            }

            var10000 = var1;
         }

         if (var10000 < var0.size()) {
            LyricLine var3 = (LyricLine)var0.get(var1);
            LyricLine var4 = var1 + 1 < var0.size() ? (LyricLine)var0.get(var1 + 1) : null;
            List var6 = var0;
            if (var2 != null) {
               label32:
               if (var0 == list1 && var1 == intVal1) {
                  LyricLine var7 = var3;
                  LyricLine var10001 = field3;
                  if (var2 != null) {
                     if (var3 != field3) {
                        break label32;
                     }

                     var7 = var4;
                     var10001 = field4;
                  }

                  if (var7 == var10001) {
                     return arr2;
                  }
               }

               var6 = var0;
            }

            long[] var5 = fn2(var6, var1);
            list1 = var0;
            intVal1 = var1;
            field3 = var3;
            field4 = var4;
            arr2 = var5;
            return var5;
         }
      }

      return arr1;
   }

   private static long[] fn2(List<LyricLine> var0, int var1) {
      long var29 = 0;
      long var31 = 0;
      long var32 = 0;
      int[] var2 = UtilHelper3_2.fn69();
      if (var0 != null) {
         int var10000 = var1;
         if (var2 != null) {
            if (var1 < 0) {
               return arr1;
            }

            var10000 = var1;
         }

         if (var10000 < var0.size()) {
            LyricLine var3;
            String[] var4;
            int var5;
            label127: {
               var3 = (LyricLine)var0.get(var1);
               var4 = fn10(var3.str1);
               var5 = var4.length;
               var10000 = var5;
               if (var2 != null) {
                  if (var5 == 0) {
                     return arr1;
                  }

                  var29 = var3.longVal1;
                  if (var2 == null) {
                     break label127;
                  }

                  long var35;
                  var10000 = (var35 = var3.longVal1 - 0L) == 0L ? 0 : (var35 < 0L ? -1 : 1);
               }

               if (var10000 < 0) {
                  return arr1;
               }

               var29 = var3.longVal1;
            }

            long var6;
            label103: {
               long var10001;
               label102: {
                  label101: {
                     var6 = var29;
                     var10000 = var1 + 1;
                     if (var2 != null) {
                        if (var10000 >= var0.size()) {
                           break label101;
                        }

                        var31 = ((LyricLine)var0.get(var1 + 1)).longVal1;
                        var10001 = var6;
                        if (var2 == null) {
                           break label102;
                        }

                        long var36;
                        var10000 = (var36 = var31 - var6) == 0L ? 0 : (var36 < 0L ? -1 : 1);
                     }

                     if (var10000 > 0) {
                        var32 = ((LyricLine)var0.get(var1 + 1)).longVal1;
                        break label103;
                     }
                  }

                  var31 = var6 + var5 * 420L;
                  var10001 = 900L;
               }

               var32 = var31 + var10001;
            }

            long var10;
            long[] var12;
            label90: {
               label130: {
                  long var8 = var32;
                  var10 = Math.max(250L, var8 - var6);
                  var12 = new long[var5 + 1];
                  long[] var13 = var3.arr1;
                  long[] var33 = var13;
                  if (var2 != null) {
                     if (var13 == null) {
                        break label130;
                     }

                     var33 = var13;
                  }

                  var10000 = var33.length;
                  if (var2 == null) {
                     break label90;
                  }

                  if (var10000 >= var5) {
                     int var14 = 0;

                     while (var14 < var5) {
                        var12[var14] = Math.max(var6, var6 + var13[var14]);
                        var14++;
                        if (var2 == null) {
                           break;
                        }
                     }

                     long var23 = Math.min(900L, Math.max(250L, var8 - var12[var5 - 1]));
                     var12[var5] = Math.min(var8, var12[var5 - 1] + var23);
                     return var12;
                  }
               }

               var10000 = var5;
            }

            double[] var24 = new double[var10000];
            double var15 = 0.0;
            int var17 = 0;

            while (true) {
               if (var17 < var5) {
                  var24[var17] = fn11(var4[var17]);
                  var15 += var24[var17];
                  var17++;
                  if (var2 == null) {
                     break;
                  }

                  if (var2 != null) {
                     continue;
                  }
               }

               var17 = 0;
               break;
            }

            for (String var21 : var4) {
               var17 += fn12(var21);
               if (var2 == null) {
                  break;
               }
            }

            double var25 = Math.min(var10 * 0.92, var17 * 195.0 + var5 * 45.0);
            var25 = Math.max(Math.min(var10 * 0.92, var5 * 120.0), var25);
            double var27 = 0.0;
            int var22 = 0;

            while (true) {
               if (var22 < var5) {
                  var12[var22] = var6 + Math.round(var25 * var27 / var15);
                  var27 += var24[var22];
                  var22++;
                  if (var2 == null) {
                     break;
                  }

                  if (var2 != null) {
                     continue;
                  }
               }

               var12[var5] = var6 + Math.round(var25) + 180L;
               break;
            }

            return var12;
         }
      }

      return arr1;
   }

   public static double[] fn1(long[] var0, long var1, double var3) {
      double[] var9 = null;
      int[] var10000 = UtilHelper3_2.fn69();
      int var6 = Math.max(0, var0.length - 1);
      double[] var7 = new double[var6];
      int var8 = 0;
      int[] var5 = var10000;

      while (true) {
         if (var8 < var6) {
            var9 = var7;
            if (var5 == null) {
               break;
            }

            var7[var8] = Math.max(0.0, Math.min(1.0, (var1 - var0[var8]) / Math.max(1.0, var3)));
            var8++;
            if (var5 != null) {
               continue;
            }
         }

         var9 = var7;
         break;
      }

      return var9;
   }

   public static int fn1(long[] var0, long var1) {
      int var7 = 0;
      int[] var10000 = UtilHelper3_2.fn69();
      int var4 = var0.length - 1;
      int[] var3 = var10000;
      int var6 = var4;
      if (var3 != null) {
         if (var4 > 0) {
            long var8;
            int var11 = (var8 = var1 - var0[0]) == 0L ? 0 : (var8 < 0L ? -1 : 1);
            if (var3 == null) {
               return var11;
            }

            if (var11 >= 0) {
               long var9;
               int var12 = (var9 = var1 - var0[var4]) == 0L ? 0 : (var9 < 0L ? -1 : 1);
               if (var3 == null) {
                  return var12;
               }

               if (var12 < 0) {
                  int var5 = var4 - 1;

                  while (true) {
                     if (var5 >= 0) {
                        long var10;
                        var7 = (var10 = var1 - var0[var5]) == 0L ? 0 : (var10 < 0L ? -1 : 1);
                        if (var3 == null) {
                           break;
                        }

                        if (var3 == null) {
                           return var7;
                        }

                        if (var7 >= 0) {
                           return var5;
                        }

                        var5--;
                        if (var3 != null) {
                           continue;
                        }
                     }

                     var7 = -1;
                     break;
                  }

                  return var7;
               }
            }
         }

         var6 = -1;
      }

      return var6;
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      field1 = Pattern.compile("\\s+");
      field2 = Pattern.compile("[aeiouyAEIOUY\\u00C0-\\u00FF\\u0400-\\u04FF]+");
   }
}
