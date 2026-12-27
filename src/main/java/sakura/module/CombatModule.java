package sakura.module;

import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2535;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_8143;
import net.minecraft.class_2828.class_2831;
import sakura.core.AutoAttack;
import sakura.core.AutoClicker;
import sakura.core.AutoCrit;
import sakura.core.BehindAura;
import sakura.core.BreachSwap;
import sakura.core.Category;
import sakura.core.CoreHelper95;
import sakura.core.CrystalAura;
import sakura.core.FastEXP;
import sakura.core.InstantShield;
import sakura.core.KillAura;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.mixin.IC636Accessor;
import sakura.net.SubCategory;

public abstract class CombatModule extends Module {
   public static AutoAnchor field1;
   public static Blink field2;
   public static CombatModule field3;
   public int intVal1 = -1;
   public class_746 mcObj1;
   private static Ghosthitbox field4;
   public static OneTickCombo field5;
   private static String str1;

   public static void fn2(CoreHelper95 var0) {
      var0.fn4(field1 = new AutoAnchor());
      var0.fn4(new AutoLunge());
      var0.fn4(field2 = new Blink());
      var0.fn4(new Surround());
      var0.fn4(new BehindAura());
      var0.fn4(field4 = new Ghosthitbox());
      var0.fn4(field5 = new OneTickCombo());
   }

   public CombatModule(String var1, String var2, Category var3, SubCategory var4) {
      super(var1, var2, var3, var4);
   }

   public NumberSetting fn1(String var1, double var2, double var4, double var6, double var8) {
      return this.fn1(new NumberSetting(var1, var2, var4, var6, var8));
   }

   public EventHelper2 fn1(String var1, boolean var2) {
      return this.fn1(new EventHelper2(var1, var2));
   }

   public EventHelper3 fn1(String var1, String... var2) {
      return this.fn1(new EventHelper3(var1, var2[0], var2));
   }

   public static class_746 fn305() {
      return class_310.method_1551().field_1724;
   }

   public static int fn306() {
      return fn305().method_31548().method_67532();
   }

   public static class_1799 fn25(int var0) {
      return fn305().method_31548().method_5438(var0);
   }

   public static int fn6(class_1792 var0) {
      int var3 = 0;
      Module[] var10000 = Category.fn120();
      int var2 = 0;
      Module[] var1 = var10000;

      while (true) {
         if (var2 < 9) {
            var3 = ((fn25(var2).method_31574(var0)) ? 1 : 0);
            if (var1 == null) {
               break;
            }

            if (var1 == null) {
               return var3;
            }

            if (var3 != 0) {
               return var2;
            }

            var2++;
            if (var1 != null) {
               continue;
            }
         }

         var3 = -1;
         break;
      }

      return var3;
   }

   public static void fn26(int var0) {
      Module[] var1 = Category.fn120();
      int var10000 = var0;
      if (var1 != null) {
         if (var0 < 0) {
            return;
         }

         var10000 = var0;
      }

      if (var10000 <= 8 && fn305() != null) {
         if (var0 != fn306()) {
            fn305().method_31548().method_61496(var0);
         }

         if (class_310.method_1551().field_1761 != null && fn305().field_3944.method_48296().method_10758()) {
            ((IC636Accessor)class_310.method_1551().field_1761).IllllIIIlllIIIlIll();
         }
      }
   }

   public static boolean fn3(Module var0) {
      Module[] var1 = Category.fn120();
      boolean var10000 = var0 instanceof Ghosthitbox;
      if (var1 != null) {
         if (!var10000) {
            var10000 = var0 instanceof OneTickCombo;
            if (var1 == null) {
               return var10000;
            }

            if (!var10000) {
               var10000 = var0 instanceof AutoClicker;
               if (var1 == null) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = var0 instanceof SelfDestruct;
                  if (var1 == null) {
                     return var10000;
                  }

                  if (!var10000) {
                     var10000 = var0 instanceof AutoAnchor;
                     if (var1 == null) {
                        return var10000;
                     }

                     if (!var10000) {
                        var10000 = var0 instanceof AutoLunge;
                        if (var1 == null) {
                           return var10000;
                        }

                        if (!var10000) {
                           var10000 = var0 instanceof Surround;
                           if (var1 == null) {
                              return var10000;
                           }

                           if (!var10000) {
                              var10000 = var0 instanceof AutoCrit;
                              if (var1 == null) {
                                 return var10000;
                              }

                              if (!var10000) {
                                 var10000 = var0 instanceof InstantShield;
                                 if (var1 == null) {
                                    return var10000;
                                 }

                                 if (!var10000) {
                                    var10000 = var0 instanceof CrystalAura;
                                    if (var1 == null) {
                                       return var10000;
                                    }

                                    if (!var10000) {
                                       var10000 = var0 instanceof FastEXP;
                                       if (var1 == null) {
                                          return var10000;
                                       }

                                       if (!var10000) {
                                          var10000 = var0 instanceof BreachSwap;
                                          if (var1 == null) {
                                             return var10000;
                                          }

                                          if (!var10000) {
                                             var10000 = var0 instanceof KillAura;
                                             if (var1 == null) {
                                                return var10000;
                                             }

                                             if (!var10000) {
                                                var10000 = var0 instanceof AutoAttack;
                                                if (var1 == null) {
                                                   return var10000;
                                                }

                                                if (!var10000) {
                                                   return false;
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public static void fn7(class_243 var0) {
      class_243 var1 = var0.method_1020(fn305().method_33571());
      fn305()
         .field_3944
         .method_52787(
            new class_2831(
               (float)Math.toDegrees(Math.atan2(-var1.field_1352, var1.field_1350)),
               (float)(-Math.toDegrees(Math.atan2(var1.field_1351, var1.method_37267()))),
               fn305().method_24828(),
               fn305().field_5976
            )
         );
   }

   public static void fn307() {
      fn305().field_3944.method_52787(new class_2831(fn305().method_36454(), fn305().method_36455(), fn305().method_24828(), fn305().field_5976));
   }

   public static boolean fn1(class_3965 param0, boolean param1) {
      if (!fn305().method_56093(param0.method_17777(), 0.0)) {
         return false;
      }
      if (param1) {
         fn7(param0.method_17784());
      }
      try {
         boolean var4 = class_310.method_1551().field_1761.method_2896(fn305(), net.minecraft.class_1268.field_5808, param0).method_23665();
         if (var4) {
            fn305().method_6104(net.minecraft.class_1268.field_5808);
         }
         return var4;
      } finally {
         if (param1) {
            fn307();
         }
      }
   }

   public static class_2680 fn10(class_2338 var0) {
      return class_310.method_1551().field_1687.method_8320(var0);
   }

   public static class_3965 fn1(class_2338 var0, class_2350 var1) {
      return new class_3965(var0.method_46558().method_43206(var1, 0.5), var1, var0, false);
   }

   public static boolean fn308() {
      Module[] var0 = Category.fn120();
      class_746 var10000 = fn305();
      if (var0 != null) {
         if (var10000 == null) {
            return false;
         }

         var10000 = fn305();
      }

      if (var10000.method_5805()) {
         class_310 var1 = class_310.method_1551();
         if (var0 != null) {
            if (class_310.method_1551().field_1687 == null) {
               return false;
            }

            var1 = class_310.method_1551();
         }

         if (var0 != null) {
            if (var1.field_1761 == null) {
               return false;
            }

            var1 = class_310.method_1551();
         }

         if (var1.field_1755 == null) {
            return true;
         }
      }

      return false;
   }

   public void fn27(String var1) {
      label13: {
         Module[] var2 = Category.fn120();
         class_746 var10000 = fn305();
         if (var2 != null) {
            if (var10000 == null) {
               break label13;
            }

            var10000 = fn305();
         }

         var10000.method_7353(class_2561.method_43470(this.fn269() + str1 + var1), true);
      }

      this.fn1(false, true);
   }

   public boolean fn309() {
      Module[] var1;
      CombatModule var10000;
      var1 = Category.fn120();
      var10000 = field3;
      label27:
      if (var1 != null) {
         if (field3 != null) {
            var10000 = field3;
            if (var1 == null) {
               break label27;
            }

            if (field3 != this) {
               return false;
            }
         }

         field3 = this;
         var10000 = this;
      }

      if (var1 != null) {
         if (var10000.mcObj1 == fn305()) {
            return true;
         }

         this.mcObj1 = fn305();
         var10000 = this;
      }

      var10000.intVal1 = fn306();
      return true;
   }

   public void fn310() {
      CombatModule var10000;
      Module[] var1 = Category.fn120();
      var10000 = field3;
      label27:
      if (var1 != null) {
         if (field3 == this) {
            field3 = null;
            var10000 = this;
            if (var1 == null) {
               break label27;
            }

            if (this.mcObj1 != null) {
               var10000 = this;
               if (var1 == null) {
                  break label27;
               }

               if (this.mcObj1 == fn305()) {
                  var10000 = this;
                  if (var1 == null) {
                     break label27;
                  }

                  if (this.mcObj1.field_3944.method_48296().method_10758()) {
                     fn26(this.intVal1);
                  }
               }
            }
         }

         this.mcObj1 = null;
         var10000 = this;
      }

      var10000.intVal1 = -1;
   }

   @Override
   public void fn76() {
      this.fn310();
   }

   public static boolean fn311() {
      Module[] var0 = Category.fn120();
      AutoAnchor var10000 = field1;
      if (var0 != null) {
         if (field1 == null) {
            return false;
         }

         var10000 = field1;
      }

      boolean var1 = var10000.fn273();
      if (var0 != null) {
         if (!var1) {
            return false;
         }

         var1 = fn308();
      }

      if (var0 != null) {
         if (!var1) {
            return false;
         }

         var1 = class_310.method_1551().method_1569();
      }

      if (var0 != null) {
         if (!var1) {
            return false;
         }

         var1 = class_310.method_1551().field_1690.field_1904.method_1434();
      }

      return var0 == null ? var1 : var1;
   }

   public static boolean fn2(class_2535 var0, class_2596<?> var1) {
      Module[] var2;
      label41: {
         var2 = Category.fn120();
         OneTickCombo var10000 = field5;
         if (var2 != null) {
            if (field5 == null) {
               break label41;
            }

            var10000 = field5;
         }

         boolean var3 = var10000.fn1(var0, var1);
         if (var2 == null) {
            return var3;
         }

         if (var3) {
            return true;
         }
      }

      Blink var4 = field2;
      if (var2 != null) {
         if (field2 == null) {
            return false;
         }

         var4 = field2;
      }

      boolean var5 = var4.fn1(var0, var1);
      return var2 == null ? var5 : var5;
   }

   public static void fn1(class_8143 var0) {
      class_8143 var6 = null;
      Module[] var1 = Category.fn120();
      Ghosthitbox var10000 = field4;
      if (var1 != null) {
         if (field4 == null) {
            return;
         }

         var10000 = field4;
      }

      int var5 = ((var10000.fn273()) ? 1 : 0);
      if (var1 != null) {
         if (var5 == 0) {
            return;
         }

         var5 = ((fn308()) ? 1 : 0);
      }

      label59: {
         if (var1 != null) {
            if (var5 == 0) {
               return;
            }

            var6 = var0;
            if (var1 == null) {
               break label59;
            }

            var5 = var0.comp_1267();
         }

         if (var5 != fn305().method_5628()) {
            return;
         }

         var6 = var0;
      }

      class_1282 var2 = var6.method_49071(class_310.method_1551().field_1687);
      class_1297 var4 = var2.method_5529();
      class_1297 var7 = var4;
      if (var1 != null) {
         if (!(var4 instanceof class_1657)) {
            return;
         }

         var7 = var4;
      }

      class_1657 var3 = (class_1657)var7;
      Object var8 = var3;
      Object var10001 = fn305();
      if (var1 != null) {
         if (var3 == var10001) {
            return;
         }

         var8 = var2.method_5526();
         var10001 = var3;
      }

      if (var8 == var10001) {
         field4.mcObj1 = var3;
         field4.mcObj2 = fn305();
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      labelStatic: {
      long[] IllIlIlIIlIlllIIII = null;
      char[] var10003 = "\u0004⁽M".toCharArray();
      int var10004 = var10003.length;
      int var8 = 0;
      byte var25 = 108;
      char[] var10002 = var10003;
      int var16 = var10004;
      char[] var31;
      byte var37;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var31 = var10003;
         var10005 = var8;
         char var10008 = var10003[var8];
         var10007 = 108;
         var10006 = var10008;
         switch (var8 % 7) {
            case 0:
               var37 = 72;
               break;
            case 1:
               var37 = 51;
               break;
            case 2:
               var37 = 1;
               break;
            case 3:
               var37 = 55;
               break;
            case 4:
               var37 = 113;
               break;
            case 5:
               var37 = 101;
               break;
            default:
               var37 = 54;
         }
      } else {
         var25 = 108;
         var16 = var10004;
         if (var10004 <= var8) {
            String var29 = new String(var10003).intern();
            int var21 = -1;
            str1 = var29;
            long var9 = 176772944272534896L;
            long[] var14 = new long[2];
            int var11 = 0;
            String var12 = "\u0013?4À ºG7G\fc\u0097K¥\"á";
            int var13 = "\u0013?4À ºG7G\fc\u0097K¥\"á".length();
            int var10 = 0;
            do {
               var21 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var21, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               var21 = var11++;
               long var35 = (
                     (var15[0] & 255L) << 56
                        | (var15[1] & 255L) << 48
                        | (var15[2] & 255L) << 40
                        | (var15[3] & 255L) << 32
                        | (var15[4] & 255L) << 24
                        | (var15[5] & 255L) << 16
                        | (var15[6] & 255L) << 8
                        | var15[7] & 255L
                  )
                  ^ var9;
               byte var30 = -1;
               var14[var21] = var35;
            } while (var10 < var13);

            IllIlIlIIlIlllIIII = var14;
            break labelStatic;
         }

         var31 = var10003;
         var10005 = var8;
         char var38 = var10003[var8];
         var10007 = 108;
         var10006 = var38;
         switch (var8 % 7) {
            case 0:
               var37 = 72;
               break;
            case 1:
               var37 = 51;
               break;
            case 2:
               var37 = 1;
               break;
            case 3:
               var37 = 55;
               break;
            case 4:
               var37 = 113;
               break;
            case 5:
               var37 = 101;
               break;
            default:
               var37 = 54;
         }
      }

      while (true) {
         var31[var10005] = (char)(var10006 ^ var10007 ^ var37);
         var8++;
         if (var25 == 0) {
            var31 = var10002;
            var10005 = var25;
            char var40 = var10002[var25];
            var10007 = var25;
            var10006 = var40;
            switch (var8 % 7) {
               case 0:
                  var37 = 72;
                  break;
               case 1:
                  var37 = 51;
                  break;
               case 2:
                  var37 = 1;
                  break;
               case 3:
                  var37 = 55;
                  break;
               case 4:
                  var37 = 113;
                  break;
               case 5:
                  var37 = 101;
                  break;
               default:
                  var37 = 54;
            }
         } else {
            if (var16 <= var8) {
               String var27 = new String(var10002).intern();
               int var18 = -1;
               str1 = var27;
               long var0 = 176772944272534896L;
               long[] var6 = new long[2];
               int var3 = 0;
               String var4 = "\u0013?4À ºG7G\fc\u0097K¥\"á";
               int var5 = "\u0013?4À ºG7G\fc\u0097K¥\"á".length();
               int var2 = 0;
               do {
                  var18 = var2;
                  var2 += 8;
                  byte[] var7 = var4.substring(var18, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  var18 = var3++;
                  long var34 = (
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
                  byte var28 = -1;
                  var6[var18] = var34;
               } while (var2 < var5);

               IllIlIlIIlIlllIIII = var6;
               break labelStatic;
            }

            var31 = var10002;
            var10005 = var8;
            char var39 = var10002[var8];
            var10007 = var25;
            var10006 = var39;
            switch (var8 % 7) {
               case 0:
                  var37 = 72;
                  break;
               case 1:
                  var37 = 51;
                  break;
               case 2:
                  var37 = 1;
                  break;
               case 3:
                  var37 = 55;
                  break;
               case 4:
                  var37 = 113;
                  break;
               case 5:
                  var37 = 101;
                  break;
               default:
                  var37 = 54;
            }
         }
      }
      }
   }
}
