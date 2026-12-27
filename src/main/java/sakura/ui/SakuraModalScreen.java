package sakura.ui;

import java.util.Iterator;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_364;
import net.minecraft.class_437;
import sakura.config.ConfigHelper1;
import sakura.math.SakuraBootstrap;
import sakura.screen.ClassicClickGuiScreen;
import sakura.screen.ClickGuiScreen;

public abstract class SakuraModalScreen extends ClickGuiScreen {
   public final class_437 mcObj1;
   public int intVal1;
   public int intVal2;
   public int intVal3;
   public int intVal4;
   private float floatVal1 = 1.0F;
   private static String str1;

   public SakuraModalScreen(class_437 var1) {
      this.mcObj1 = var1;
      ClickGuiScreen.fn35(str1);
   }

   public final void fn1(class_332 var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.intVal1 = Math.round(var2 + 42.0F);
      this.intVal2 = Math.round(var3);
      this.intVal3 = Math.round(var4 - 42.0F);
      this.intVal4 = Math.round(var5);
      this.floatVal1 = var8;
      var1.method_71048();
      this.fn1(var1, (int)var6, (int)var7, 0.0F);
      var1.method_71048();
   }

   public abstract void fn1(class_332 var1, int var2, int var3, float var4);

   public abstract boolean fn1(class_11909 var1, boolean var2);

   public float fn47(float var1) {
      return var1 * SakuraBootstrap.fn626().field10.fn718();
   }

   public int fn580() {
      return SakuraBootstrap.fn625().fn648();
   }

   public void fn1(class_342 var1, int var2, int var3, int var4, class_332 var5, int var6, int var7) {
      var1.method_46421(var2);
      var1.method_46419(var3);
      var1.method_25358(Math.max(20, var4));
      var1.method_25394(var5, var6, var7, 0.0F);
   }

   public boolean fn2(class_11909 var1, boolean var2) {
      boolean var10 = false;
      boolean var4 = false;
      String[] var10000 = CombatTargetTracker.fn603();
      Iterator var5 = this.method_25396().iterator();
      String[] var3 = var10000;

      while (true) {
         if (var5.hasNext()) {
            label37: {
               class_364 var6 = (class_364)var5.next();
               class_364 var9 = var6;
               if (var3 != null) {
                  var10 = var6 instanceof class_342;
                  if (var3 == null) {
                     break;
                  }

                  if (!var10) {
                     break label37;
                  }

                  var9 = var6;
               }

               class_342 var7 = (class_342)var9;
               boolean var8 = var7.method_25405(var1.comp_4798(), var1.comp_4799());
               var7.method_25365(var8);
               boolean var11 = var8;
               if (var3 != null) {
                  if (!var8) {
                     break label37;
                  }

                  var7.method_25402(var1, var2);
                  var11 = true;
               }

               var4 = var11;
            }

            if (var3 != null) {
               continue;
            }
         }

         var10 = var4;
         break;
      }

      return var10;
   }

   @Override
   public boolean method_25402(class_11909 var1, boolean var2) {
      String[] var3;
      double var4;
      double var6;
      int var9;
      String[] var10000 = CombatTargetTracker.fn603();
      var4 = (var1.comp_4798() - this.field_22789 / 2.0) / this.floatVal1 + this.field_22789 / 2.0;
      var6 = (var1.comp_4799() - this.field_22790 / 2.0) / this.floatVal1 + this.field_22790 / 2.0;
      var3 = var10000;
      double var12;
      var9 = (var12 = var4 - this.intVal1) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
      label83:
      if (var3 != null) {
         if (var9 < 0) {
            double var13;
            var9 = (var13 = var4 - (this.intVal1 - 42)) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
            if (var3 == null) {
               break label83;
            }

            if (var9 >= 0) {
               double var14;
               var9 = (var14 = var6 - this.intVal2) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
               if (var3 == null) {
                  break label83;
               }

               if (var9 >= 0) {
                  double var15;
                  var9 = (var15 = var6 - (this.intVal2 + this.intVal4)) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
                  if (var3 == null) {
                     break label83;
                  }

                  if (var9 < 0) {
                     boolean var8;
                     class_437 var11;
                     label48: {
                        label86: {
                           var8 = super.method_25402(var1, var2);
                           class_437 var10001 = this.mcObj1;
                           if (var3 != null) {
                              if (this.mcObj1 instanceof SakuraModalScreen) {
                                 var11 = new ClassicClickGuiScreen();
                                 break label48;
                              }

                              var11 = this;
                              if (var3 == null) {
                                 break label86;
                              }

                              var10001 = this.mcObj1;
                           }

                           if (var10001 == null) {
                              var11 = new ClassicClickGuiScreen();
                              break label48;
                           }

                           var11 = this;
                        }

                        var11 = this.mcObj1;
                     }

                     this.field_22787.method_1507(var11);
                     return var8;
                  }
               }
            }
         }

         double var16;
         var9 = (var16 = var4 - this.intVal1) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
      }

      if (var3 != null) {
         if (var9 < 0) {
            return super.method_25402(var1, var2);
         }

         double var17;
         var9 = (var17 = var4 - (this.intVal1 + this.intVal3 - 16)) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
      }

      if (var3 != null) {
         if (var9 >= 0) {
            return super.method_25402(var1, var2);
         }

         double var18;
         var9 = (var18 = var6 - this.intVal2) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
      }

      if (var3 != null) {
         if (var9 < 0) {
            return super.method_25402(var1, var2);
         }

         double var19;
         var9 = (var19 = var6 - (this.intVal2 + this.intVal4 - 16)) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
      }

      if (var3 == null) {
         return (var9 != 0);
      } else {
         return var9 < 0 ? this.fn1(new class_11909(var4, var6, var1.comp_4800()), var2) : super.method_25402(var1, var2);
      }
   }

   @Override
   public boolean method_25404(class_11908 var1) {
      boolean var7 = false;
      String[] var2 = CombatTargetTracker.fn603();
      int var10000 = var1.comp_4795();
      if (var2 != null) {
         if (var10000 != 256) {
            Iterator var3 = this.method_25396().iterator();

            while (true) {
               if (var3.hasNext()) {
                  label54: {
                     class_364 var4 = (class_364)var3.next();
                     class_364 var6 = var4;
                     if (var2 != null) {
                        var7 = var4 instanceof class_342;
                        if (var2 == null) {
                           break;
                        }

                        if (!var7) {
                           break label54;
                        }

                        var6 = var4;
                     }

                     class_342 var5 = (class_342)var6;
                     boolean var8 = var5.method_25370();
                     if (var2 != null) {
                        if (!var8) {
                           break label54;
                        }

                        var8 = var5.method_25404(var1);
                     }

                     if (var2 == null) {
                        return var8;
                     }

                     if (var8) {
                        return true;
                     }
                  }

                  if (var2 != null) {
                     continue;
                  }
               }

               var7 = true;
               break;
            }

            return var7;
         }

         this.method_25419();
         var10000 = 1;
      }

      return (var10000 != 0);
   }

   @Override
   public boolean method_25400(class_11905 var1) {
      boolean var7 = false;
      String[] var10000 = CombatTargetTracker.fn603();
      Iterator var3 = this.method_25396().iterator();
      String[] var2 = var10000;

      while (true) {
         if (var3.hasNext()) {
            label39: {
               class_364 var4 = (class_364)var3.next();
               class_364 var6 = var4;
               if (var2 != null) {
                  var7 = var4 instanceof class_342;
                  if (var2 == null) {
                     break;
                  }

                  if (!var7) {
                     break label39;
                  }

                  var6 = var4;
               }

               class_342 var5 = (class_342)var6;
               boolean var8 = var5.method_25370();
               if (var2 == null) {
                  return var8;
               }

               if (var8) {
                  return var5.method_25400(var1);
               }
            }

            if (var2 != null) {
               continue;
            }
         }

         var7 = true;
         break;
      }

      return var7;
   }

   @Override
   public void method_25419() {
      this.field_22787.method_1507(this.mcObj1);
   }

   @Override
   public boolean method_25421() {
      return false;
   }

   public void fn1(class_332 var1, String var2, String var3) {
      ConfigHelper1.fn1(var1, var2, (float)(this.intVal1 + 14), (float)(this.intVal2 + 12), 10.5F, -1, true);
      ConfigHelper1.fn1(var1, var3, (float)(this.intVal1 + 14), (float)(this.intVal2 + 26), 6.0F, -9803150, false);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      long[] IlIlIlIlIIlllllIlI = null;
      char[] var10003 = "\u001c\u0004\u0001'/(R\u0013\u0017\u0014".toCharArray();
      int var10004 = var10003.length;
      int var8 = 0;
      byte var34 = 85;
      char[] var10002 = var10003;
      int var19 = var10004;
      char[] var42;
      byte var50;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var42 = var10003;
         var10005 = var8;
         char var10008 = var10003[var8];
         var10007 = 85;
         var10006 = var10008;
         switch (var8 % 7) {
            case 0:
               var50 = 40;
               break;
            case 1:
               var50 = 33;
               break;
            case 2:
               var50 = 36;
               break;
            case 3:
               var50 = 23;
               break;
            case 4:
               var50 = 27;
               break;
            case 5:
               var50 = 15;
               break;
            default:
               var50 = 102;
         }
      } else {
         var34 = 85;
         var19 = var10004;
         if (var10004 <= var8) {
            String var39 = new String(var10003).intern();
            int var25 = -1;
            str1 = var39;
            long var9 = 6551998600177401456L;
            long[] var14 = new long[10];
            int var11 = 0;
            String var12 = "Tò\u008c\u0004çÀj\u000eq^]ò B]m ¿·\u0090\u0087\u0007ú\\1\u0081-\u0001á\u0089üì\u008dÕXþ±|j\u0000O¦y»\u007f³þOîÆ\u008dîßw\u0087¡/1\r\u007f\u0014xï\u008f";
            int var13 = "Tò\u008c\u0004çÀj\u000eq^]ò B]m ¿·\u0090\u0087\u0007ú\\1\u0081-\u0001á\u0089üì\u008dÕXþ±|j\u0000O¦y»\u007f³þOîÆ\u008dîßw\u0087¡/1\r\u007f\u0014xï\u008f"
               .length();
            int var10 = 0;
            label71:
            while (true) {
               var25 = var10;
               var10 += 8;
               byte[] var16 = var12.substring(var25, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               long[] var18 = var14;
               var25 = var11++;
               long var32 = (var16[0] & 255L) << 56
                  | (var16[1] & 255L) << 48
                  | (var16[2] & 255L) << 40
                  | (var16[3] & 255L) << 32
                  | (var16[4] & 255L) << 24
                  | (var16[5] & 255L) << 16
                  | (var16[6] & 255L) << 8
                  | var16[7] & 255L;
               byte var40 = -1;

               while (true) {
                  long var48 = var32 ^ var9;
                  switch (var40) {
                     case 0:
                        var18[var25] = var48;
                        if (var10 >= var13) {
                           IlIlIlIlIIlllllIlI = var14;
                           break label999;
                        }
                        break;
                     default:
                        var18[var25] = var48;
                        if (var10 < var13) {
                           continue label71;
                        }

                        var12 = "gÞÙNÑt\u0083\u007fûJ\u0087\u0098X®+\u001b";
                        var13 = "gÞÙNÑt\u0083\u007fûJ\u0087\u0098X®+\u001b".length();
                        var10 = 0;
                  }

                  int var28 = var10;
                  var10 += 8;
                  var16 = var12.substring(var28, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  var18 = var14;
                  var25 = var11++;
                  var32 = (var16[0] & 255L) << 56
                     | (var16[1] & 255L) << 48
                     | (var16[2] & 255L) << 40
                     | (var16[3] & 255L) << 32
                     | (var16[4] & 255L) << 24
                     | (var16[5] & 255L) << 16
                     | (var16[6] & 255L) << 8
                     | var16[7] & 255L;
                  var40 = 0;
               }
            }
         }

         var42 = var10003;
         var10005 = var8;
         char var51 = var10003[var8];
         var10007 = 85;
         var10006 = var51;
         switch (var8 % 7) {
            case 0:
               var50 = 40;
               break;
            case 1:
               var50 = 33;
               break;
            case 2:
               var50 = 36;
               break;
            case 3:
               var50 = 23;
               break;
            case 4:
               var50 = 27;
               break;
            case 5:
               var50 = 15;
               break;
            default:
               var50 = 102;
         }
      }

      while (true) {
         var42[var10005] = (char)(var10006 ^ var10007 ^ var50);
         var8++;
         if (var34 == 0) {
            var42 = var10002;
            var10005 = var34;
            char var53 = var10002[var34];
            var10007 = var34;
            var10006 = var53;
            switch (var8 % 7) {
               case 0:
                  var50 = 40;
                  break;
               case 1:
                  var50 = 33;
                  break;
               case 2:
                  var50 = 36;
                  break;
               case 3:
                  var50 = 23;
                  break;
               case 4:
                  var50 = 27;
                  break;
               case 5:
                  var50 = 15;
                  break;
               default:
                  var50 = 102;
            }
         } else {
            if (var19 <= var8) {
               String var36 = new String(var10002).intern();
               int var21 = -1;
               str1 = var36;
               long var0 = 6551998600177401456L;
               long[] var6 = new long[10];
               int var3 = 0;
               String var4 = "Tò\u008c\u0004çÀj\u000eq^]ò B]m ¿·\u0090\u0087\u0007ú\\1\u0081-\u0001á\u0089üì\u008dÕXþ±|j\u0000O¦y»\u007f³þOîÆ\u008dîßw\u0087¡/1\r\u007f\u0014xï\u008f";
               int var5 = "Tò\u008c\u0004çÀj\u000eq^]ò B]m ¿·\u0090\u0087\u0007ú\\1\u0081-\u0001á\u0089üì\u008dÕXþ±|j\u0000O¦y»\u007f³þOîÆ\u008dîßw\u0087¡/1\r\u007f\u0014xï\u008f"
                  .length();
               int var2 = 0;
               label37:
               while (true) {
                  var21 = var2;
                  var2 += 8;
                  byte[] var7 = var4.substring(var21, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  long[] var10000 = var6;
                  var21 = var3++;
                  long var30 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  byte var37 = -1;

                  while (true) {
                     long var46 = var30 ^ var0;
                     switch (var37) {
                        case 0:
                           var10000[var21] = var46;
                           if (var2 >= var5) {
                              IlIlIlIlIIlllllIlI = var6;
                              break label999;
                           }
                           break;
                        default:
                           var10000[var21] = var46;
                           if (var2 < var5) {
                              continue label37;
                           }

                           var4 = "gÞÙNÑt\u0083\u007fûJ\u0087\u0098X®+\u001b";
                           var5 = "gÞÙNÑt\u0083\u007fûJ\u0087\u0098X®+\u001b".length();
                           var2 = 0;
                     }

                     int var24 = var2;
                     var2 += 8;
                     var7 = var4.substring(var24, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                     var10000 = var6;
                     var21 = var3++;
                     var30 = (var7[0] & 255L) << 56
                        | (var7[1] & 255L) << 48
                        | (var7[2] & 255L) << 40
                        | (var7[3] & 255L) << 32
                        | (var7[4] & 255L) << 24
                        | (var7[5] & 255L) << 16
                        | (var7[6] & 255L) << 8
                        | var7[7] & 255L;
                     var37 = 0;
                  }
               }
            }

            var42 = var10002;
            var10005 = var8;
            char var52 = var10002[var8];
            var10007 = var34;
            var10006 = var52;
            switch (var8 % 7) {
               case 0:
                  var50 = 40;
                  break;
               case 1:
                  var50 = 33;
                  break;
               case 2:
                  var50 = 36;
                  break;
               case 3:
                  var50 = 23;
                  break;
               case 4:
                  var50 = 27;
                  break;
               case 5:
                  var50 = 15;
                  break;
               default:
                  var50 = 102;
            }
         }
      }
         }
   }
}
