package sakura.ui;

import java.util.Optional;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3966;
import net.minecraft.class_746;
import sakura.core.BreachSwap;
import sakura.core.CoreHelper76;
import sakura.core.CoreHelper95;
import sakura.core.Criticals;
import sakura.core.SilentHitboxes;
import sakura.core.TriggerAim;
import sakura.math.SakuraBootstrap;
import sakura.module.ComboStrafeTargetStrafeBase;
import sakura.module.Freecam;
import sakura.module.Module;

public final class CombatTargetTracker {
   private static class_1297 mcObj1;
   private static class_1297 mcObj2;
   private static boolean flag1;
   private static boolean flag2;
   private static boolean flag3;
   private static boolean flag4;
   private static class_746 mcObj3;
   private static class_746 mcObj4;
   private static class_1937 mcObj5;
   private static int intVal1;
   private static int intVal2;
   private static int intVal3;
   private static int intVal4;
   private static class_746 mcObj6;
   private static boolean flag5;
   private static boolean flag6;
   private static float floatVal1;
   private static float floatVal2;
   private static boolean flag7;
   private static String[] arr1;
   private static final long[] arr2;
   private static final Integer[] arr3;

   public static void fn586() {
      int var3 = 0;
      String[] var10000 = fn603();
      class_746 var1 = class_310.method_1551().field_1724;
      String[] var0 = var10000;
      class_746 var2 = var1;
      if (var0 != null) {
         if (var1 == null) {
            return;
         }

         mcObj6 = var1;
         intVal4 = var1.field_6012;
         var2 = var1;
      }

      label34: {
         label43: {
            var3 = ((var2.method_24828()) ? 1 : 0);
            if (var0 != null) {
               if (var3 != 0) {
                  break label43;
               }

               double var4;
               var3 = (var4 = var1.field_6017 - 0.0) == 0.0 ? 0 : (var4 < 0.0 ? -1 : 1);
            }

            if (var0 != null) {
               if (var3 <= 0) {
                  break label43;
               }

               double var5;
               var3 = (var5 = var1.method_18798().field_1351 - 0.0) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
            }

            if (var0 == null) {
               break label34;
            }

            if (var3 < 0) {
               var3 = 1;
               break label34;
            }
         }

         var3 = 0;
      }

      flag5 = (var3 != 0);
      flag6 = var1.method_5624();
      floatVal1 = var1.method_36454();
      floatVal2 = var1.method_36455();
   }

   private static boolean fn587() {
      String[] var0 = fn603();
      if (mcObj6 == class_310.method_1551().field_1724) {
         boolean var10000 = flag5;
         if (var0 != null) {
            if (!flag5) {
               return false;
            }

            var10000 = flag6;
         }

         if (var0 == null) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      }

      return false;
   }

   public static Module fn86(String var0) {
      String[] var1 = fn603();
      CoreHelper95 var10000 = SakuraBootstrap.fn624();
      if (var1 != null) {
         if (var10000 == null) {
            return null;
         }

         var10000 = SakuraBootstrap.fn624();
      }

      for (Module var3 : var10000.fn328()) {
         if (var1 == null) {
            return var3;
         }

         if (var3.fn269().equals(var0)) {
            return var3;
         }

         if (var1 == null) {
            break;
         }
      }

      return null;
   }

   public static boolean fn87(String var0) {
      String[] var10000 = fn603();
      Module var2 = fn86(var0);
      String[] var1 = var10000;
      Module var3 = var2;
      if (var1 != null) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.fn273();
      return var1 == null ? var4 : var4;
   }

   public static boolean fn588() {
      return fn87("Kill Aura");
   }

   public static boolean fn589() {
      return flag3 && mcObj2 != null;
   }

   public static boolean fn590() {
      String[] var10000 = fn603();
      Module var1 = fn86("Silent Aim");
      String[] var0 = var10000;
      boolean var3 = fn589();
      if (var0 != null) {
         if (!var3) {
            Module var4 = var1;
            if (var0 != null) {
               if (!(var1 instanceof TriggerAim)) {
                  return false;
               }

               var4 = var1;
            }

            TriggerAim var2 = (TriggerAim)var4;
            TriggerAim var5 = var2;
            if (var0 != null) {
               if (!var2.fn81()) {
                  return false;
               }

               var5 = var2;
            }

            if (var5.fn263() == null) {
               return false;
            }
         }

         var3 = true;
      }

      return var3;
   }

   public static boolean fn591() {
      String[] var0 = fn603();
      boolean var10000 = Freecam.fn255();
      if (var0 != null) {
         if (!var10000) {
            var10000 = UiHelper2.fn568();
            if (var0 == null) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public static boolean fn592() {
      String[] var10000 = fn603();
      Module var1 = fn86("Silent Aim");
      String[] var0 = var10000;
      boolean var3 = Freecam.fn255();
      if (var0 != null) {
         if (!var3) {
            boolean var6 = fn589();
            if (var0 == null) {
               return var6;
            }

            if (!var6) {
               boolean var7 = fn588();
               if (var0 == null) {
                  return var7;
               }

               if (!var7) {
                  Module var4 = var1;
                  if (var0 != null) {
                     if (!(var1 instanceof TriggerAim)) {
                        return false;
                     }

                     var4 = var1;
                  }

                  TriggerAim var2 = (TriggerAim)var4;
                  TriggerAim var5 = var2;
                  if (var0 != null) {
                     if (!var2.fn81()) {
                        return false;
                     }

                     var5 = var2;
                  }

                  if (var5.fn263() == null) {
                     return false;
                  }
               }
            }
         }

         var3 = true;
      }

      return var3;
   }

   public static boolean fn593() {
      return flag7;
   }

   public static void fn594() {
      if (flag7) {
         fn595();
      }
   }

   private static void fn595() {
      String[] var10000 = fn603();
      flag7 = false;
      String[] var0 = var10000;
      mcObj2 = null;
      flag2 = false;
      mcObj4 = null;
      mcObj5 = null;
      boolean var1 = flag3;
      if (var0 != null) {
         if (flag3) {
            UiHelper2.fn567();
         }

         var1 = false;
      }

      flag3 = var1;
   }

   public static void fn596() {
      if (flag2) {
         fn595();
      }
   }

   public static void fn597() {
      mcObj1 = null;
      flag1 = false;
      fn595();
      mcObj3 = null;
      intVal1 = fn18(11199, 4638864485014166403L);
      mcObj6 = null;
      intVal4 = fn18(8035, 5334213274282291036L);
   }

   public static void fn10(class_1297 var0) {
      String[] var1 = fn603();
      class_1297 var10000 = mcObj1;
      if (var1 != null) {
         if (mcObj1 != null) {
            return;
         }

         var10000 = var0;
      }

      mcObj1 = var10000;
   }

   public static void fn1(class_1297 var0, boolean var1) {
      class_1297 var10000;
      String[] var2 = fn603();
      var10000 = mcObj1;
      label18:
      if (var2 != null) {
         if (mcObj1 != null) {
            var10000 = mcObj1;
            if (var2 == null) {
               break label18;
            }

            if (mcObj1 != var0) {
               return;
            }
         }

         var10000 = var0;
      }

      mcObj1 = var10000;
      flag1 |= var1;
   }

   public static void fn18(float var0, float var1) {
      String[] var2 = fn603();
      if (!Freecam.fn255()) {
         class_746 var3 = class_310.method_1551().field_1724;
         class_746 var10000 = var3;
         if (var2 != null) {
            if (var3 == null) {
               return;
            }

            var3.method_36456(var3.method_36454() + class_3532.method_15393(var0 - var3.method_36454()));
            var10000 = var3;
         }

         var10000.method_36457(class_3532.method_15363(var1, -90.0F, 90.0F));
      }
   }

   public static boolean fn598() {
      String[] var10000 = fn603();
      class_746 var1 = class_310.method_1551().field_1724;
      String[] var0 = var10000;
      class_746 var2 = var1;
      if (var0 != null) {
         if (var1 == null) {
            return true;
         }

         var2 = mcObj3;
      }

      if (var2 == var1) {
         if (var0 == null) {
            return (intVal1 != 0);
         }

         if (intVal1 == var1.field_6012) {
            return false;
         }
      }

      return true;
   }

   private static void fn1(class_1297 var0, boolean var1, boolean var2) {
      String[] var3;
      class_310 var4;
      class_1297 var6;
      String[] var10000 = fn603();
      var4 = class_310.method_1551();
      var3 = var10000;
      var6 = mcObj2;
      label31:
      if (var3 != null) {
         if (mcObj2 != null) {
            var6 = mcObj2;
            if (var3 == null) {
               break label31;
            }

            if (mcObj2 != var0) {
               return;
            }
         }

         var6 = mcObj2;
      }

      boolean var5 = var6 == null;
      mcObj2 = var0;
      mcObj4 = var4.field_1724;
      mcObj5 = var4.field_1687;
      boolean var7 = var5;
      if (var3 != null) {
         if (var5) {
            intVal2 = mcObj4.field_6012;
            intVal3 = intVal2 + 1;
         }

         flag2 |= var1;
         var7 = flag3 | var2;
      }

      flag3 = var7;
   }

   public static boolean fn2(class_1657 var0, class_1297 var1) {
      boolean var10 = false;
      boolean var7 = false;
      boolean var9 = false;
      String[] var10000 = fn603();
      class_310 var3 = class_310.method_1551();
      String[] var2 = var10000;
      if (var0 != var3.field_1724) {
         return true;
      } else {
         var7 = flag7;
         label141:
         if (var2 != null) {
            if (flag7) {
               var7 = flag4;
               if (var2 == null) {
                  break label141;
               }

               if (!flag4) {
                  return false;
               }
            }

            var7 = Freecam.fn255();
         }

         if (var2 != null) {
            if (!var7) {
               boolean var12 = fn598();
               if (var2 == null) {
                  return var12;
               }

               label121:
               if (var12 && var3.field_1755 == null) {
                  label130: {
                     class_1297 var8 = mcObj2;
                     if (var2 != null) {
                        if (mcObj2 == null) {
                           break label130;
                        }

                        var8 = mcObj2;
                     }

                     if (var8 != var1) {
                        break label121;
                     }
                  }

                  Module var6;
                  label111: {
                     if (!flag4) {
                        var6 = fn86("Breach Swap");
                        var9 = var6 instanceof BreachSwap;
                        if (var2 == null) {
                           break label111;
                        }

                        if (var9) {
                           BreachSwap var4 = (BreachSwap)var6;
                           var9 = var4.fn7(var1);
                           if (var2 == null) {
                              break label111;
                           }

                           if (var9) {
                              fn1(var1, false, false);
                              flag7 = true;
                              return false;
                           }
                        }
                     }

                     var6 = fn86("Criticals");
                     var9 = var6 instanceof Criticals;
                  }

                  if (var2 != null) {
                     if (var9) {
                        Criticals var5 = (Criticals)var6;
                        boolean var13 = var5.fn273();
                        if (var2 == null) {
                           return var13;
                        }

                        if (var13) {
                           boolean var14 = var1 instanceof class_1309;
                           if (var2 == null) {
                              return var14;
                           }

                           if (var14) {
                              boolean var15 = var5.fn280();
                              if (var2 == null) {
                                 return var15;
                              }

                              label82:
                              if (var15) {
                                 var10 = var5.fn281();
                                 label97:
                                 if (var2 != null) {
                                    if (var10) {
                                       var10 = fn587();
                                       if (var2 == null) {
                                          break label97;
                                       }

                                       if (var10) {
                                          break label82;
                                       }
                                    }

                                    var10 = var5.fn279();
                                 }

                                 if (var2 != null) {
                                    if (!var10) {
                                       boolean var11 = var0.method_24828();
                                       if (var2 != null) {
                                          if (var11) {
                                             return true;
                                          }

                                          fn1(var1, true, false);
                                          var11 = false;
                                       }

                                       return var11;
                                    }

                                    fn1(var1, true, false);
                                    var10 = var0.method_24828();
                                 }

                                 if (var2 != null) {
                                    if (!var10) {
                                       var0.method_5728(false);
                                    }

                                    var10 = false;
                                 }

                                 return var10;
                              }
                           }
                        }
                     }

                     var9 = true;
                  }

                  return var9;
               }
            }

            var7 = false;
         }

         return var7;
      }
   }

   public static void fn11(class_1297 var0) {
      String[] var1;
      label45: {
         int var6;
         label46: {
            String[] var10000 = fn603();
            class_746 var2 = class_310.method_1551().field_1724;
            var1 = var10000;
            Object var5 = var2;
            if (var1 != null) {
               if (var2 == null) {
                  break label45;
               }

               mcObj3 = var2;
               var6 = var2.field_6012;
               if (var1 == null) {
                  break label46;
               }

               intVal1 = var2.field_6012;
               var5 = mcObj2;
            }

            if (var5 != var0) {
               break label45;
            }

            var6 = ((flag2) ? 1 : 0);
         }

         if (var1 != null) {
            if (var6 == 0) {
               break label45;
            }

            var6 = ((flag4) ? 1 : 0);
         }

         if (var6 == 0) {
            fn595();
         }
      }

      Module var4 = fn86("Breach Swap");
      Module var7 = var4;
      if (var1 != null) {
         if (!(var4 instanceof BreachSwap)) {
            return;
         }

         var7 = var4;
      }

      BreachSwap var3 = (BreachSwap)var7;
      var3.fn74();
   }

   public static boolean fn599() {
      class_1297 var8 = null;
      String[] var10000 = fn603();
      class_310 var1 = class_310.method_1551();
      String[] var0 = var10000;
      class_310 var5 = var1;
      if (var0 != null) {
         if (var1.field_1724 == null) {
            return false;
         }

         var5 = var1;
      }

      if (var0 != null) {
         if (var5.field_1687 == null) {
            return false;
         }

         var5 = var1;
      }

      if (var0 != null) {
         if (var5.field_1755 != null) {
            return false;
         }

         var5 = var1;
      }

      boolean var6 = var5.field_1765 instanceof class_3966;
      if (var0 == null) {
         return var6;
      } else if (!var6) {
         label33: {
            Module var3 = fn86("Silent Hitboxes");
            boolean var7 = var3 instanceof SilentHitboxes;
            if (var0 != null) {
               if (var7) {
                  SilentHitboxes var2 = (SilentHitboxes)var3;
                  class_1297 var4 = var2.fn263();
                  var8 = var4;
                  if (var0 == null) {
                     break label33;
                  }

                  if (var4 != null) {
                     var8 = var4;
                     break label33;
                  }
               }

               var7 = false;
            }

            return var7;
         }

         fn1(var8, false, true);
         return true;
      } else {
         return false;
      }
   }

   public static boolean fn600() {
      String[] var10000 = fn603();
      class_746 var1 = class_310.method_1551().field_1724;
      String[] var0 = var10000;
      class_746 var4 = var1;
      if (var0 != null) {
         if (var1 == null) {
            return false;
         }

         var4 = var1;
      }

      boolean var5 = var4.method_24828();
      if (var0 != null) {
         if (var5) {
            return false;
         }

         var5 = flag2;
      }

      if (var0 != null) {
         if (!var5) {
            Module var3 = fn86("Criticals");
            Module var6 = var3;
            if (var0 != null) {
               if (!(var3 instanceof Criticals)) {
                  return false;
               }

               var6 = var3;
            }

            Criticals var2 = (Criticals)var6;
            Criticals var7 = var2;
            if (var0 != null) {
               if (!var2.fn81()) {
                  return false;
               }

               var7 = var2;
            }

            if (var7.fn263() == null) {
               return false;
            }
         }

         var5 = true;
      }

      return var5;
   }

   private static boolean fn12(class_1297 var0) {
      String[] var10000 = fn603();
      class_310 var2 = class_310.method_1551();
      String[] var1 = var10000;
      class_1297 var3 = var0;
      if (var1 != null) {
         if (var0 == null) {
            return false;
         }

         var3 = var0;
      }

      int var4 = ((var3.method_5805()) ? 1 : 0);
      if (var1 != null) {
         if (var4 == 0) {
            return false;
         }

         var4 = ((var0.method_31481()) ? 1 : 0);
      }

      if (var1 != null) {
         if (var4 != 0) {
            return false;
         }

         var4 = ((var2.field_1724.method_6057(var0)) ? 1 : 0);
      }

      if (var1 != null) {
         if (var4 == 0) {
            return false;
         }

         double var5;
         var4 = (var5 = CoreHelper76.fn1(var2.field_1724, var0) - var2.field_1724.method_55755()) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
      }

      if (var1 == null) {
         return (var4 != 0);
      } else {
         return (var4 <= 0);
      }
   }

   private static boolean fn13(class_1297 var0) {
      class_746 var2 = class_310.method_1551().field_1724;
      class_243 var3 = var2.method_33571();
      String[] var10000 = fn603();
      class_243 var4 = var3.method_1019(var2.method_5828(1.0F).method_1021(var2.method_55755()));
      Optional var5 = var0.method_5829().method_992(var3, var4);
      String[] var1 = var10000;
      int var6 = ((var5.isPresent()) ? 1 : 0);
      if (var1 != null) {
         if (var6 == 0) {
            return false;
         }

         double var7;
         var6 = (
                  var7 = var3.method_1025((class_243)var5.get())
                     - (var3.method_1025(var2.method_5745(var2.method_55755(), 1.0F, false).method_17784()) + 1.0E-6)
               )
               == 0.0
            ? 0
            : (var7 < 0.0 ? -1 : 1);
      }

      if (var1 == null) {
         return (var6 != 0);
      } else {
         return (var6 <= 0);
      }
   }

   public static void fn601() {
      boolean var14 = false;
      class_310 var16 = null;
      label170: {
         label189: {
            String[] var10000 = fn603();
            class_310 var1 = class_310.method_1551();
            String[] var0 = var10000;
            label167:
            if (!Freecam.fn255()) {
               class_310 var11 = var1;
               if (var0 != null) {
                  if (var1.field_1724 == null) {
                     break label167;
                  }

                  var11 = var1;
               }

               if (var0 != null) {
                  if (var11.field_1687 == null) {
                     break label167;
                  }

                  var11 = var1;
               }

               if (var0 != null) {
                  if (var11.field_1755 != null) {
                     break label167;
                  }

                  var11 = var1;
               }

               if (!var11.method_1569()) {
                  break label167;
               }

               String[] var2 = new String[]{"Target Strafe", "Combo Strafe"};
               int var3 = var2.length;
               int var4 = 0;

               label173: {
                  while (var4 < var3) {
                     String var5 = var2[var4];
                     Module var7 = fn86(var5);
                     if (var0 != null) {
                        var14 = var7 instanceof ComboStrafeTargetStrafeBase;
                        if (var0 == null) {
                           break label173;
                        }

                        if (var14) {
                           ComboStrafeTargetStrafeBase var6 = (ComboStrafeTargetStrafeBase)var7;
                           var6.fn283();
                        }

                        var4++;
                     }

                     if (var0 == null) {
                        break;
                     }
                  }

                  if (mcObj2 == null) {
                     return;
                  }

                  if (mcObj4 != var1.field_1724 || mcObj5 != var1.field_1687) {
                     break label170;
                  }

                  var14 = (var1.field_1724.field_6012 - intVal2 != 0);
               }

               if (var0 != null) {
                  if (((var14 ? 1 : 0)) > 60) {
                     break label170;
                  }

                  var14 = fn12(mcObj2);
               }

               if (var0 != null) {
                  if (!var14) {
                     break label170;
                  }

                  var14 = flag2;
               }

               label95:
               if (var0 != null) {
                  if (var14) {
                     var14 = fn87("Criticals");
                     if (var0 == null) {
                        break label95;
                     }

                     if (!var14) {
                        break label170;
                     }
                  }

                  var14 = flag3;
               }

               label88:
               if (var0 != null) {
                  if (var14) {
                     var14 = fn87("Silent Hitboxes");
                     if (var0 == null) {
                        break label88;
                     }

                     if (!var14) {
                        break label170;
                     }
                  }

                  var14 = flag2;
               }

               label110:
               if (var0 != null) {
                  if (var14) {
                     Module var10 = fn86("Criticals");
                     var14 = var10 instanceof Criticals;
                     label113:
                     if (var0 != null) {
                        label123: {
                           if (var14) {
                              Criticals var8 = (Criticals)var10;
                              var14 = var8.fn279();
                              if (var0 == null) {
                                 break label113;
                              }

                              if (!var14) {
                                 if (var0 != null) {
                                    if (var1.field_1724.method_24828()) {
                                       break label189;
                                    }

                                    var16 = var1;
                                    if (var0 == null) {
                                       break label123;
                                    }
                                 }

                                 if (var1.field_1692 != mcObj2) {
                                    break label189;
                                 }
                              }
                           }

                           var16 = var1;
                        }

                        var14 = var16.field_1724.method_24828();
                     }

                     if (var0 == null) {
                        break label110;
                     }

                     if (!var14) {
                        var1.field_1724.method_5728(false);
                     }
                  }

                  var14 = flag3;
               }

               if (!var14) {
                  return;
               }

               UiHelper2.fn566();
               float[] var9 = CoreHelper76.fn1(var1.field_1724, mcObj2, true);
               fn18(var9[0], var9[1]);
               if (var0 != null) {
                  return;
               }
            }

            fn597();
            return;
         }

         fn595();
         return;
      }

      fn595();
   }

   public static void fn29(double var0) {
      String[] var2 = fn603();
      byte var10000 = (byte)((fn589()) ? 1 : 0);
      if (var2 != null) {
         label35:
         if (var10000 != 0) {
            class_310 var3 = class_310.method_1551();
            class_746 var11 = var3.field_1724;
            if (var2 != null) {
               if (var3.field_1724 == null) {
                  break label35;
               }

               var11 = var3.field_1724;
            }

            float[] var4 = CoreHelper76.fn1(var11, mcObj2, true);
            fn18(var4[0], var4[1]);
         }

         var10000 = 2;
      }

      String[] var12 = new String[var10000];
      var12[0] = "Target Strafe";
      var12[1] = "Combo Strafe";
      String[] var9 = var12;
      int var10 = var9.length;
      int var5 = 0;

      while (var5 < var10) {
         String var6 = var9[var5];
         Module var8 = fn86(var6);
         if (var2 != null) {
            if (var8 instanceof ComboStrafeTargetStrafeBase var7) {
               var7.fn2(var0);
            }

            var5++;
         }

         if (var2 == null) {
            break;
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void fn602() {
      int var36 = 0;
      label594: {
         label595: {
            String[] var10000 = fn603();
            class_310 var1 = class_310.method_1551();
            String[] var0 = var10000;
            label549:
            if (!Freecam.fn255()) {
               class_310 var25 = var1;
               if (var0 != null) {
                  if (var1.field_1724 == null) {
                     break label549;
                  }

                  var25 = var1;
               }

               if (var0 != null) {
                  if (var25.field_1687 == null) {
                     break label549;
                  }

                  var25 = var1;
               }

               if (var0 != null) {
                  if (var25.field_1755 != null) {
                     break label549;
                  }

                  var25 = var1;
               }

               if (var25.method_1569()) {
                  class_1297 var2 = mcObj1;
                  int var3 = ((flag1) ? 1 : 0);
                  mcObj1 = null;
                  int var26 = 0;
                  if (var0 != null) {
                     flag1 = false;
                     var26 = mcObj2 != null ? 1 : 0;
                  }

                  int var4;
                  label530: {
                     label580: {
                        var4 = var26;
                        int var27 = var4;
                        if (var0 != null) {
                           if (var4 == 0) {
                              label500:
                              if (var0 != null) {
                                 label521:
                                 if (var2 == null) {
                                    Module var15 = fn86("Criticals");
                                    Module var31 = var15;
                                    if (var0 != null) {
                                       if (!(var15 instanceof Criticals)) {
                                          break label521;
                                       }

                                       var31 = var15;
                                    }

                                    Criticals var12 = (Criticals)var31;
                                    boolean var32 = var12.fn81();
                                    if (var0 != null) {
                                       if (!var32) {
                                          break label521;
                                       }

                                       var32 = var12.fn281();
                                    }

                                    if (var0 != null) {
                                       if (!var32) {
                                          break label521;
                                       }

                                       var32 = fn587();
                                    }

                                    if (var0 != null) {
                                       if (!var32) {
                                          break label521;
                                       }

                                       if (var0 == null) {
                                          break label500;
                                       }

                                       var32 = var1.field_1692 instanceof class_1657;
                                    }

                                    if (var32) {
                                       var2 = var12.fn263();
                                    }
                                 }
                              }

                              if (var0 == null) {
                                 break label530;
                              }

                              if (var2 == null && var1.field_1690.field_1886.method_1434()) {
                                 Module var16 = fn86("Silent Aim");
                                 Module var33 = var16;
                                 if (var0 != null) {
                                    if (!(var16 instanceof TriggerAim)) {
                                       break label580;
                                    }

                                    var33 = var16;
                                 }

                                 TriggerAim var13 = (TriggerAim)var33;
                                 int var34 = ((var13.fn81()) ? 1 : 0);
                                 if (var0 != null) {
                                    if (var34 == 0) {
                                       break label580;
                                    }

                                    if (var0 == null) {
                                       break label530;
                                    }

                                    float var37;
                                    var34 = (var37 = var1.field_1724.method_7261(0.0F) - 1.0F) == 0.0F ? 0 : (var37 < 0.0F ? -1 : 1);
                                 }

                                 if (var34 >= 0) {
                                    var2 = var13.fn263();
                                 }
                              }
                              break label580;
                           }

                           var27 = ((flag7) ? 1 : 0);
                        }

                        label481:
                        if (var0 != null) {
                           if (var27 != 0) {
                              Module var6 = fn86("Breach Swap");
                              if (var0 == null) {
                                 return;
                              }

                              if (!(var6 instanceof BreachSwap var5)) {
                                 break label595;
                              }

                              var27 = ((var5.fn81()) ? 1 : 0);
                              if (var0 == null) {
                                 break label481;
                              }

                              if (var27 == 0) {
                                 break label595;
                              }
                           }

                           var27 = ((flag2) ? 1 : 0);
                        }

                        label472:
                        if (var0 != null) {
                           if (var27 != 0) {
                              var27 = ((fn87("Criticals")) ? 1 : 0);
                              if (var0 == null) {
                                 break label472;
                              }

                              if (var27 == 0) {
                                 break label594;
                              }
                           }

                           var27 = ((flag3) ? 1 : 0);
                        }

                        label418:
                        if (var0 != null) {
                           if (var27 != 0) {
                              var27 = ((fn87("Silent Hitboxes")) ? 1 : 0);
                              if (var0 == null) {
                                 break label418;
                              }

                              if (var27 == 0) {
                                 break label594;
                              }
                           }

                           var27 = var1.field_1724.field_6012;
                        }

                        if (var0 != null) {
                           if (var27 < intVal3) {
                              return;
                           }

                           var2 = mcObj2;
                           var27 = 1;
                        }

                        if (var0 != null) {
                           var3 = var27;
                           if (mcObj6 != var1.field_1724) {
                              return;
                           }

                           var27 = intVal4;
                        }

                        if (var0 != null) {
                           if (var27 < intVal2 + 1) {
                              return;
                           }

                           var27 = ((flag3) ? 1 : 0);
                        }

                        label380:
                        if (var0 != null) {
                           if (var27 != 0) {
                              double var38;
                              var27 = (var38 = Math.abs(class_3532.method_15393(floatVal1 - var1.field_1724.method_36454())) - 0.1) == 0.0
                                 ? 0
                                 : (var38 < 0.0 ? -1 : 1);
                              if (var0 != null) {
                                 if (var27 > 0) {
                                    return;
                                 }

                                 double var39;
                                 var27 = (var39 = Math.abs(floatVal2 - var1.field_1724.method_36455()) - 0.1) == 0.0 ? 0 : (var39 < 0.0 ? -1 : 1);
                              }

                              if (var0 == null) {
                                 break label380;
                              }

                              if (var27 > 0) {
                                 return;
                              }
                           }

                           var27 = ((flag2) ? 1 : 0);
                        }

                        if (var27 != 0) {
                           Module var14 = fn86("Criticals");
                           Module var28 = var14;
                           if (var0 != null) {
                              if (!(var14 instanceof Criticals)) {
                                 return;
                              }

                              var28 = var14;
                           }

                           Criticals var11 = (Criticals)var28;
                           boolean var29 = var11.fn281();
                           if (var0 != null) {
                              if (!var29) {
                                 return;
                              }

                              var29 = fn587();
                           }

                           if (!var29) {
                              return;
                           }
                        }
                     }

                  }

                  label435:
                  if (var2 != null) {
                     int var35 = ((fn598()) ? 1 : 0);
                     if (var0 != null) {
                        if (var35 == 0) {
                           break label435;
                        }

                        var35 = ((var1.field_1724.method_6115()) ? 1 : 0);
                     }

                     if (var0 != null) {
                        if (var35 != 0) {
                           break label435;
                        }

                        var35 = ((fn12(var2)) ? 1 : 0);
                     }

                     if (var0 != null) {
                        if (var35 == 0) {
                           break label435;
                        }

                        var35 = ((fn13(var2)) ? 1 : 0);
                     }

                     if (var0 != null) {
                        if (var35 == 0) {
                           break label435;
                        }

                        var35 = var3;
                     }

                     label453:
                     if (var0 != null) {
                        if (var35 != 0) {
                           float var40;
                           var35 = (var40 = var1.field_1724.method_7261(0.0F) - 1.0F) == 0.0F ? 0 : (var40 < 0.0F ? -1 : 1);
                           if (var0 == null) {
                              break label453;
                           }

                           if (var35 < 0) {
                              break label435;
                           }
                        }

                        var35 = var4;
                     }

                     flag4 = (var35 != 0);
                     boolean var9 = false /* VF: Semaphore variable */;

                     label445: {
                        try {
                           var9 = true;
                           var1.field_1761.method_2918(var1.field_1724, var2);
                           if (var0 == null) {
                              var9 = false;
                              break label435;
                           }

                           if (mcObj3 == var1.field_1724) {
                              var36 = intVal1;
                              if (var0 == null) {
                                 var9 = false;
                                 break label445;
                              }

                              if (intVal1 == mcObj3.field_6012) {
                                 mcObj3.method_6104(class_1268.field_5808);
                                 var36 = var4;
                                 if (var0 == null) {
                                    var9 = false;
                                    break label445;
                                 }

                                 if (var4 != 0) {
                                    fn595();
                                    var9 = false;
                                 } else {
                                    var9 = false;
                                 }
                              } else {
                                 var9 = false;
                              }
                           } else {
                              var9 = false;
                           }
                        } finally {
                           if (var9) {
                              flag4 = false;
                           }
                        }

                        var36 = 0;
                     }

                     flag4 = (var36 != 0);
                  }

                  if (var0 != null) {
                     return;
                  }
               }
            }

            fn597();
            return;
         }

         fn595();
         return;
      }

      fn595();
   }

   static {
      long var0 = 582450072564099501L;
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = "©Çò¨¢þf±\u0014øÔú\u0014ä².¨\u0097\u009fqÃQ\u0086ñ";
      int var5 = "©Çò¨¢þf±\u0014øÔú\u0014ä².¨\u0097\u009fqÃQ\u0086ñ".length();
      int var2 = 0;
      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var10001 = var3++;
         long var10004 = (
               (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L
            )
            ^ var0;
         byte var10003 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      arr2 = var6;
      arr3 = new Integer[3];
      arr1 = new String[0];
      intVal1 = Integer.MIN_VALUE;
      intVal4 = Integer.MIN_VALUE;
   }

   public static void fn3(String[] var0) {
      arr1 = var0;
   }

   public static String[] fn603() {
      return arr1;
   }

   private static int fn18(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28733;
      if (arr3[var3] == null) {
         arr3[var3] = (int)(arr2[var3] ^ var1);
      }

      return arr3[var3];
   }
}
