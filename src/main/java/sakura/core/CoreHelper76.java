package sakura.core;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1511;
import net.minecraft.class_1657;
import net.minecraft.class_1743;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1835;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_9362;
import sakura.module.CombatModule;
import sakura.module.Freecam;
import sakura.module.Module;
import sakura.ui.CombatTargetTracker;

public final class CoreHelper76 {
   private static final long longVal1;

   private CoreHelper76() {
   }

   public static class_310 fn292() {
      return class_310.method_1551();
   }

   public static class_1657 fn293() {
      return class_310.method_1551().field_1724;
   }

   public static class_1937 fn294() {
      return class_310.method_1551().field_1687;
   }

   public static boolean fn1(class_1297 var0, boolean var1, boolean var2, boolean var3, boolean var4, double var5) {
      boolean var13 = false;
      Module[] var10000 = Category.fn120();
      class_310 var8 = fn292();
      Module[] var7 = var10000;
      if (var0 != null) {
         net.minecraft.class_1297 var10 = var8.field_1724;
         if (var7 != null) {
            if (var8.field_1724 == null) {
               return false;
            }

            var10 = var0;
         }

         if (var7 != null) {
            if (var10 == var8.field_1724) {
               return false;
            }

            var10 = var0;
         }

         boolean var11 = var10.method_5805();
         if (var7 == null) {
            return var11;
         }

         if (var11) {
            boolean var16 = var0.method_31481();
            if (var7 == null) {
               return var16;
            }

            if (!var16) {
               label101: {
                  label129: {
                     boolean var12 = var0 instanceof class_1657;
                     if (var7 != null) {
                        if (var12) {
                           class_1657 var9 = (class_1657)var0;
                           if (var7 == null) {
                              return var1;
                           }

                           if (!var1) {
                              return false;
                           }

                           var13 = var9.method_7325();
                           if (var7 == null) {
                              break label101;
                           }

                           if (var13) {
                              return false;
                           }
                           break label129;
                        }

                        var12 = var0 instanceof class_1309;
                     }

                     if (var7 == null) {
                        return var12;
                     }

                     if (!var12) {
                        return false;
                     }

                     var13 = var2;
                     if (var7 == null) {
                        break label101;
                     }

                     if (!var2) {
                        return false;
                     }
                  }

                  var13 = var3;
               }

               label73:
               if (var7 != null) {
                  if (!var13) {
                     var13 = var0.method_5767();
                     if (var7 == null) {
                        break label73;
                     }

                     if (var13) {
                        return false;
                     }
                  }

                  double var15;
                  var13 = (((var15 = fn1(var8.field_1724, var0) - var5) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1)) != 0);
               }

               if (var7 != null) {
                  if (((var13 ? 1 : 0)) > 0) {
                     return false;
                  }

                  var13 = var4;
               }

               if (var7 == null) {
                  return var13;
               }

               if (!var13) {
                  return true;
               }

               boolean var17 = var8.field_1724.method_6057(var0);
               if (var7 == null) {
                  return var17;
               }

               if (var17) {
                  return true;
               }

               return false;
            }
         }
      }

      return false;
   }

   public static double fn1(class_1657 var0, class_1297 var1) {
      class_243 var2 = var0.method_33571();
      class_238 var3 = var1.method_5829();
      double var4 = Math.max(var3.field_1323 - var2.field_1352, Math.max(0.0, var2.field_1352 - var3.field_1320));
      double var6 = Math.max(var3.field_1322 - var2.field_1351, Math.max(0.0, var2.field_1351 - var3.field_1325));
      double var8 = Math.max(var3.field_1321 - var2.field_1350, Math.max(0.0, var2.field_1350 - var3.field_1324));
      return Math.sqrt(var4 * var4 + var6 * var6 + var8 * var8);
   }

   public static boolean fn4(class_1297 var0, float var1) {
      Module[] var2 = Category.fn120();
      float var12;
      int var10000 = (var12 = var1 - 359.0F) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
      if (var2 != null) {
         if (var10000 < 0) {
            class_1657 var3 = fn293();
            net.minecraft.class_1297 var9 = var3;
            if (var2 != null) {
               if (var3 == null) {
                  return false;
               }

               var9 = var0;
            }

            class_243 var4 = var9.method_5829().method_1005().method_1020(var3.method_33571());
            double var10 = var4.method_1027();
            if (var2 != null) {
               if (var10 < 1.0E-6) {
                  return true;
               }

               var10 = var3.method_5828(1.0F).method_1029().method_1026(var4.method_1029());
            }

            double var5 = var10;
            double var7 = Math.toDegrees(Math.acos(class_3532.method_15350(var5, -1.0, 1.0)));
            double var13;
            var10000 = (var13 = var7 - var1 * 0.5F) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
            if (var2 != null) {
               var10000 = var10000 <= 0 ? 1 : 0;
            }

            return (var10000 != 0);
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public static class_1297 fn1(double var0, float var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7) {
      boolean var22 = false;
      class_1297 var19 = null;
      class_1297 var21 = null;
      Module[] var10000 = Category.fn120();
      class_310 var9 = fn292();
      Module[] var8 = var10000;
      class_310 var18 = var9;
      if (var8 != null) {
         if (var9.field_1724 == null) {
            return null;
         }

         var18 = var9;
      }

      if (var18.field_1687 != null) {
         class_1297 var10 = null;
         double var11 = Double.MAX_VALUE;
         Iterator var13 = var9.field_1687.method_18112().iterator();

         while (true) {
            if (var13.hasNext()) {
               class_1297 var14 = (class_1297)var13.next();
               var19 = var14;
               if (var8 == null) {
                  break;
               }

               label78: {
                  double var22d = 0.0;
                  boolean var20 = fn1(var14, var3, var4, var5, var6, var0);
                  if (var8 != null) {
                     if (!var20) {
                        break label78;
                     }

                     var20 = fn4(var14, var2);
                  }

                  if (var8 != null) {
                     if (!var20) {
                        break label78;
                     }

                     var20 = var7;
                  }

                  label57: {
                     label56: {
                        label55: {
                           if (var8 != null) {
                              if (!var20) {
                                 break label55;
                              }

                              var21 = var14;
                              if (var8 == null) {
                                 break label56;
                              }

                              var20 = var14 instanceof class_1309;
                           }

                           if (var20) {
                              var21 = var14;
                              break label56;
                           }
                        }

                        var22d = fn1(var9.field_1724, var14);
                        break label57;
                     }

                     class_1309 var17 = (class_1309)var21;
                     var22d = var17.method_6032() + fn1(var9.field_1724, var14) * 0.01;
                  }

                  double var15 = var22d;
                  double var23 = var15;
                  if (var8 != null) {
                     if (!(var15 < var11)) {
                        break label78;
                     }

                     var23 = var15;
                  }

                  var11 = var23;
                  var10 = var14;
               }

               if (var8 != null) {
                  continue;
               }
            }

            var19 = var10;
            break;
         }

         return var19;
      } else {
         return null;
      }
   }

   public static List<class_1297> fn1(double var0, float var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, int var8) {
      boolean var17 = false;
      Module[] var10000 = Category.fn120();
      class_310 var10 = fn292();
      Module[] var9 = var10000;
      ArrayList var11 = new ArrayList();
      class_310 var15 = var10;
      if (var9 != null) {
         if (var10.field_1724 == null) {
            return var11;
         }

         var15 = var10;
      }

      class_638 var16 = var15.field_1687;
      if (var9 != null) {
         if (var15.field_1687 == null) {
            return var11;
         }

         var16 = var10.field_1687;
      }

      Iterator var12 = var16.method_18112().iterator();

      while (true) {
         if (var12.hasNext()) {
            class_1297 var13 = (class_1297)var12.next();
            var17 = fn1(var13, var3, var4, var5, var6, var0);
            if (var9 == null) {
               break;
            }

            label68: {
               if (var9 != null) {
                  if (!var17) {
                     break label68;
                  }

                  var17 = fn4(var13, var2);
               }

               if (var9 != null && var17) {
                  var11.add(var13);
               }
            }

            if (var9 != null) {
               continue;
            }
         }

         var17 = var7;
         break;
      }

      Comparator<class_1297> var14 = var17 ? Comparator.comparingDouble((class_1297 var0x) -> {
         Module[] var1 = Category.fn120();
         class_1297 var10000x = var0x;
         if (var1 != null) {
            if (!(var0x instanceof class_1309)) {
               return Double.MAX_VALUE;
            }

            var10000x = var0x;
         }

         class_1309 var2x = (class_1309)var10000x;
         return var2x.method_6032();
      }) : Comparator.comparingDouble((class_1297 var1) -> fn1(var10.field_1724, var1));
      var11.sort(var14);
      Object var18 = var11;
      if (var9 != null) {
         var18 = var11.size() > var8 ? var11.subList(0, var8) : var11;
      }

      return (List<class_1297>)var18;
   }

   public static float[] fn1(class_1657 var0, class_1297 var1, boolean var2) {
      class_243 var3 = var2 ? var1.method_33571() : var1.method_5829().method_1005();
      class_243 var4 = var0.method_33571();
      double var5 = var3.field_1352 - var4.field_1352;
      double var7 = var3.field_1351 - var4.field_1351;
      double var9 = var3.field_1350 - var4.field_1350;
      float var11 = (float)Math.toDegrees(Math.atan2(var9, var5)) - 90.0F;
      float var12 = (float)(-Math.toDegrees(Math.atan2(var7, Math.sqrt(var5 * var5 + var9 * var9))));
      return new float[]{class_3532.method_15393(var11), class_3532.method_15363(var12, -90.0F, 90.0F)};
   }

   public static void fn2(class_1657 var0, float var1, float var2, float var3) {
      float var4 = class_3532.method_15363(var3, 0.0F, 1.0F);
      var0.method_36456(var0.method_36454() + class_3532.method_15393(var1 - var0.method_36454()) * var4);
      var0.method_36457(var0.method_36455() + (var2 - var0.method_36455()) * var4);
   }

   public static void fn4(float var0, float var1) {
      CombatTargetTracker.fn18(var0, var1);
   }

   public static boolean fn1(class_1657 var0, float var1) {
      Module[] var2 = Category.fn120();
      float var3;
      int var10000 = (var3 = var0.method_7261(0.5F) - var1) == 0.0F ? 0 : (var3 < 0.0F ? -1 : 1);
      if (var2 != null) {
         var10000 = var10000 >= 0 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   public static void fn5(class_1297 var0) {
      CombatTargetTracker.fn10(var0);
   }

   public static void fn295() {
      Module[] var10000 = Category.fn120();
      class_310 var1 = fn292();
      Module[] var0 = var10000;
      class_310 var2 = var1;
      if (var0 != null) {
         if (var1.field_1724 == null) {
            return;
         }

         var2 = var1;
      }

      if (var0 != null) {
         if (var2.field_1755 != null) {
            return;
         }

         var2 = var1;
      }

      var2.field_1724.method_6104(class_1268.field_5808);
   }

   public static int fn3(class_1792 var0) {
      int var4 = 0;
      Module[] var10000 = Category.fn120();
      class_1657 var2 = fn293();
      Module[] var1 = var10000;
      if (var2 == null) {
         return -1;
      } else {
         int var3 = 0;

         while (true) {
            if (var3 < (int)longVal1) {
               var4 = ((var2.method_31548().method_5438(var3).method_31574(var0)) ? 1 : 0);
               if (var1 == null) {
                  break;
               }

               if (var1 == null) {
                  return var4;
               }

               if (var4 != 0) {
                  return var3;
               }

               var3++;
               if (var1 != null) {
                  continue;
               }
            }

            var4 = -1;
            break;
         }

         return var4;
      }
   }

   public static boolean fn4(class_1792 var0) {
      Module[] var10000 = Category.fn120();
      class_310 var2 = fn292();
      Module[] var1 = var10000;
      class_310 var4 = var2;
      if (var1 != null) {
         if (var2.field_1755 != null) {
            return false;
         }

         var4 = var2;
      }

      if (var4.field_1724 != null) {
         int var3 = fn3(var0);
         int var5 = var3;
         if (var1 != null) {
            if (var3 < 0) {
               return false;
            }

            CombatModule.fn26(var3);
            var5 = 1;
         }

         return (var5 != 0);
      } else {
         return false;
      }
   }

   public static boolean fn5(class_1792 var0) {
      Module[] var10000 = Category.fn120();
      class_1657 var2 = fn293();
      Module[] var1 = var10000;
      class_1657 var3 = var2;
      if (var1 != null) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.method_6047().method_31574(var0);
      return var1 == null ? var4 : var4;
   }

   public static boolean fn296() {
      Module[] var10000 = Category.fn120();
      class_1657 var1 = fn293();
      Module[] var0 = var10000;
      class_1657 var2 = var1;
      if (var0 != null) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      boolean var3 = var2.method_6047().method_7909() instanceof class_1743;
      return var0 == null ? var3 : var3;
   }

   public static boolean fn2(class_1799 var0) {
      Module[] var1 = Category.fn120();
      class_1799 var10000 = var0;
      if (var1 != null) {
         if (var0 == null) {
            return false;
         }

         var10000 = var0;
      }

      boolean var3 = var10000.method_7960();
      if (var1 == null) {
         return var3;
      } else if (!var3) {
         class_1792 var2 = var0.method_7909();
         boolean var4 = var2 instanceof class_1743;
         if (var1 != null) {
            if (!var4) {
               boolean var5 = var2 instanceof class_1835;
               if (var1 == null) {
                  return var5;
               }

               if (!var5) {
                  boolean var6 = var2 instanceof class_9362;
                  if (var1 == null) {
                     return var6;
                  }

                  if (!var6) {
                     boolean var7 = var0.method_31573(class_3489.field_42611);
                     if (var1 == null) {
                        return var7;
                     }

                     if (!var7) {
                        boolean var8 = var0.method_31573(class_3489.field_63257);
                        if (var1 == null) {
                           return var8;
                        }

                        if (!var8) {
                           boolean var9 = var0.method_31574(class_1802.field_49814);
                           if (var1 == null) {
                              return var9;
                           }

                           if (!var9) {
                              boolean var10 = var0.method_31574(class_1802.field_8547);
                              if (var1 == null) {
                                 return var10;
                              }

                              if (!var10) {
                                 return false;
                              }
                           }
                        }
                     }
                  }
               }
            }

            var4 = true;
         }

         return var4;
      } else {
         return false;
      }
   }

   public static boolean fn297() {
      Module[] var10000 = Category.fn120();
      class_1657 var1 = fn293();
      Module[] var0 = var10000;
      class_1937 var2 = fn294();
      if (var1 != null && var2 != null) {
         class_2338 var3 = var1.method_24515();
         boolean var4 = var2.method_8320(var3).method_27852(class_2246.field_10343);
         if (var0 != null) {
            if (!var4) {
               boolean var5 = var2.method_8320(var3.method_10084()).method_27852(class_2246.field_10343);
               if (var0 == null) {
                  return var5;
               }

               if (!var5) {
                  return false;
               }
            }

            var4 = true;
         }

         return var4;
      } else {
         return false;
      }
   }

   public static class_1511 fn4(double var0) {
      Module[] var10000 = Category.fn120();
      class_310 var3 = fn292();
      Module[] var2 = var10000;
      class_310 var12 = var3;
      if (var2 != null) {
         if (var3.field_1724 == null) {
            return null;
         }

         var12 = var3;
      }

      if (var12.field_1687 != null) {
         class_1511 var4 = null;
         double var5 = var0;

         for (class_1297 var8 : var3.field_1687.method_18112()) {
            label34: {
               class_1297 var13 = var8;
               if (var2 != null) {
                  if (!(var8 instanceof class_1511)) {
                     break label34;
                  }

                  var13 = var8;
               }

               class_1511 var9 = (class_1511)var13;
               label29:
               if (var9.method_5805()) {
                  double var10 = fn1(var3.field_1724, var9);
                  double var14 = var10;
                  if (var2 != null) {
                     if (!(var10 <= var5)) {
                        break label29;
                     }

                     var14 = var10;
                  }

                  var5 = var14;
                  var4 = var9;
               }
            }

            if (var2 == null) {
               break;
            }
         }

         return var4;
      } else {
         return null;
      }
   }

   public static boolean fn1(class_1268 var0) {
      Module[] var10000 = Category.fn120();
      class_310 var2 = fn292();
      Module[] var1 = var10000;
      if (!Freecam.fn255()) {
         class_310 var3 = var2;
         if (var1 != null) {
            if (var2.field_1724 == null) {
               return false;
            }

            var3 = var2;
         }

         if (var1 != null) {
            if (var3.field_1761 == null) {
               return false;
            }

            var3 = var2;
         }

         if (var1 == null) {
            return var3.field_1761.method_2919(var2.field_1724, var0).method_23665();
         }

         if (var3.field_1755 == null) {
            return var2.field_1761.method_2919(var2.field_1724, var0).method_23665();
         }
      }

      return false;
   }

   public static class_3965 fn298() {
      Module[] var10000 = Category.fn120();
      class_310 var1 = fn292();
      class_239 var3 = var1.field_1765;
      Module[] var0 = var10000;
      class_239 var4 = var3;
      if (var0 != null) {
         if (!(var3 instanceof class_3965)) {
            return null;
         }

         var4 = var3;
      }

      return (class_3965)var4;
   }

   public static boolean fn9(class_2338 var0) {
      Module[] var10000 = Category.fn120();
      class_1937 var2 = fn294();
      Module[] var1 = var10000;
      class_1937 var4 = var2;
      if (var1 != null) {
         if (var2 == null) {
            return false;
         }

         var4 = var2;
      }

      class_2680 var3 = var4.method_8320(var0);
      boolean var5 = var3.method_27852(class_2246.field_10540);
      if (var1 != null) {
         if (!var5) {
            boolean var6 = var3.method_27852(class_2246.field_9987);
            if (var1 == null) {
               return var6;
            }

            if (!var6) {
               return false;
            }
         }

         var5 = true;
      }

      return var5;
   }

   static {
      long var0 = 4522209433805025247L;
      long var10002 = -3875203919166672938L ^ var0;
      byte var10001 = -1;
      longVal1 = var10002;
   }
}
