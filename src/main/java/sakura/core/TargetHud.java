package sakura.core;
import net.minecraft.class_310;

import java.util.Locale;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_332;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_742;
import sakura.config.ConfigHelper1;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.screen.GuiBlurController;
import sakura.util.UtilHelper2;
import sakura.util.UtilHelper3_2;
import sakura.util.UtilHelper5;

public class TargetHud extends CoreHelper30 {
   private final EventHelper2 field1 = this.fn1(new EventHelper2("Show Items", true));
   private final EventHelper2 field2 = this.fn1(new EventHelper2("Hurt Particles", true));
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Show Details", true));
   private final EventHelper2 field4 = this.fn1(new EventHelper2("Players Only", false));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Timeout", 3.5, 1.0, 10.0, 0.5, "s"));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Range", 48.0, 8.0, 96.0, 1.0));
   private final UtilHelper5 field7 = new UtilHelper5(0.0F, 10.0F);
   private final UtilHelper5 field8 = new UtilHelper5(1.0F, 8.0F);
   private final UtilHelper5 field9 = new UtilHelper5(1.0F, 2.5F);
   private class_1309 mcObj1;
   private static long[] arr1;
   private static Integer[] arr2;

   public TargetHud() {
      super("Target HUD", "Target information card with a health bar", SubCategory.field17, 0.5F, 0.68F);
   }

   @Override
   public void fn1(class_332 var1, float var2, boolean var3) {
      float var44 = 0.0F;
      float var46 = 0.0F;
      int var53 = 0;
      Module[] var10000 = Category.fn120();
      net.minecraft.class_1309 var5 = UtilHelper2.fn1(true, (long)(this.field5.fn718() * 1000.0F), this.field4.fn705(), this.field6.fn718());
      Module[] var4 = var10000;
      if (var4 != null) {
         if (var5 == null && var3) {
            var5 = class_310.method_1551().field_1724;
         }
      }

      label180: {
         if (var4 != null) {
            if (var5 == null) {
               break label180;
            }
         }

         if (var5 != this.mcObj1) {
            this.field8.fn6(var5.method_6032() / Math.max(1.0F, var5.method_6063()));
            this.field9.fn6(this.field8.fn29());
         }

         this.mcObj1 = (class_1309)var5;
      }

      float var6 = this.field7.fn5(var5 != null ? 1.0F : 0.0F);
      this.floatVal6 = 132.0F;
      this.floatVal7 = 48.0F;
      if (this.mcObj1 != null && !(var6 < 0.01F)) {
         class_1309 var7;
         float var8;
         label166: {
            var7 = this.mcObj1;
            var8 = this.floatVal6;
            float var9 = this.floatVal7;
            var1.method_51448().pushMatrix();
            float var10 = 0.85F + 0.15F * UtilHelper5.fn9(var6);
            var1.method_51448().translate(var8 / 2.0F, var9 / 2.0F);
            var1.method_51448().scale(var10, var10);
            var1.method_51448().translate(-var8 / 2.0F, -var9 / 2.0F);
            ConfigHelper1.floatVal1 = var6 * this.fn87();
            fn1(var1, 0.0F, 0.0F, var8, var9);
            int var43 = var7.field_6235;
            if (var4 != null) {
               if (var7.field_6235 <= 0) {
                  var44 = 0.0F;
                  break label166;
               }

               var43 = var7.field_6235;
            }

            var44 = var43 / 10.0F;
         }

         float var11;
         float var12;
         float var13;
         float var15;
         float var16;
         float var17;
         float var18;
         float var19;
         label160: {
            var11 = var44;
            var12 = var7.method_6032();
            var13 = Math.max(1.0F, var7.method_6063());
            float var14 = Math.max(0.0F, Math.min(1.0F, var12 / var13));
            var15 = this.field8.fn5(var14);
            var16 = this.field9.fn5(var14);
            var17 = 30.0F;
            var18 = 7.0F;
            var19 = 7.0F;
            float var45 = var11;
            float var10001 = 0.0F;
            if (var4 != null) {
               if (!(var11 > 0.0F)) {
                  var46 = 0.0F;
                  break label160;
               }

               var45 = (float)Math.sin(var11 * 30.0F) * var11;
               var10001 = 1.2F;
            }

            var46 = var45 * var10001;
         }

         float var20;
         label154: {
            var20 = var46;
            if (var4 != null) {
               if (var7 instanceof class_742 var21) {
                  ConfigHelper1.fn1(var1, var21.method_52814(), var18 + var20, var19, var17);
                  if (var4 != null) {
                     break label154;
                  }
               }

               ConfigHelper1.fn1(var1, var18, var19, var17, var17, 6.0F, -14540249);
            }

            ConfigHelper1.fn1(var1, SubCategory.field20, var18 + 7.0F, var19 + 7.0F, 16.0F, -5855570);
         }

         float var47 = var11;
         float var55 = 0.0F;
         if (var4 != null) {
            label145:
            if (var11 > 0.0F) {
               class_332 var48 = var1;
               if (var4 != null) {
                  ConfigHelper1.fn1(var1, var18 + var20, var19, var17, var17, 3.0F, UtilHelper3_2.fn3(16724032, (int)(120.0F * var11)));
                  if (!this.field2.fn705()) {
                     break label145;
                  }

                  var48 = var1;
               }

               ConfigHelper1.fn1(var48, NetEnum2.field1, var18 - 8.0F, var19 - 8.0F, var17 + 16.0F, UtilHelper3_2.fn3(16724821, (int)(150.0F * var11)), true);
            }

            var47 = var18 + var17;
            var55 = 7.0F;
         }

         float var38 = var47 + var55;
         ConfigHelper1.fn1(var1, ConfigHelper1.fn1(var7.method_5477().getString(), var8 - var38 - 32.0F, 8.0F, true), var38, 6.5F, 8.0F, -1, true);
         String var22 = String.format(Locale.ROOT, "%.1f", var12 + var7.method_6067());
         float var23 = ConfigHelper1.fn1(var22, 7.0F, true);
         ConfigHelper1.fn1(var1, SubCategory.field17, var8 - 9.0F - var23 - 9.0F, 8.0F, 7.0F, -42386);
         ConfigHelper1.fn1(var1, var22, var8 - 7.0F - var23, 7.0F, 7.0F, -1, true);
         float var25 = 20.0F;
         float var26 = var8 - var38 - 7.0F;
         float var27 = 5.0F;
         ConfigHelper1.fn1(var1, var38, var25, var26, var27, 2.5F, -14540249);
         ConfigHelper1.fn1(var1, var38, var25, var26 * Math.max(var16, var15), var27, 2.5F, UtilHelper3_2.fn3(-1, 64));
         int var28 = GuiBlurController.fn44(0.0F);
         int var29 = GuiBlurController.fn44(0.5F);
         ConfigHelper1.fn1(var1, var38, var25, Math.max(var27, var26 * var15), var27, 2.5F, var28, var29);
         float var30 = Math.min(1.0F, var7.method_6067() / var13);
         float var56;
         int var49 = (var56 = var30 - 0.0F) == 0.0F ? 0 : (var56 < 0.0F ? -1 : 1);
         if (var4 != null) {
            if (var49 > 0) {
               ConfigHelper1.fn1(var1, var38, var25, Math.max(var27, var26 * var30), var27, 2.5F, -855652022);
            }

            var49 = ((this.field3.fn705()) ? 1 : 0);
         }

         if (var4 != null) {
            label133:
            if (var49 != 0) {
               if (var4 != null) {
                  if (class_310.method_1551().field_1724 == null) {
                     break label133;
                  }
               }

               String var31;
               label126: {
                  label125: {
                     if (var4 != null) {
                        if (!(var7 instanceof class_1657)) {
                           break label125;
                        }
                     }

                     label120:
                     if (var7 != class_310.method_1551().field_1724) {
                        class_634 var51 = class_310.method_1551().method_1562();
                        if (var4 != null) {
                           if (var51 == null) {
                              break label120;
                           }

                           var51 = class_310.method_1551().method_1562();
                        }

                        label113: {
                           class_640 var32 = var51.method_2871(var7.method_5667());
                           class_640 var52 = var32;
                           if (var4 != null) {
                              if (var32 == null) {
                                 var53 = 0;
                                 break label113;
                              }

                              var52 = var32;
                           }

                           var53 = var52.method_2959();
                        }

                        int var33 = var53;
                        var31 = String.format(Locale.ROOT, "%.1fm   %dms", class_310.method_1551().field_1724.method_5739(var7), var33);
                        if (var4 != null) {
                           break label126;
                        }
                     }
                  }

                  var31 = String.format(Locale.ROOT, "%.1fm", class_310.method_1551().field_1724.method_5739(var7));
               }

               ConfigHelper1.fn1(var1, var31, var38, 25.5F, 6.0F, -5855570, false);
            }

            var49 = ((this.field1.fn705()) ? 1 : 0);
         }

         label103: {
            if (var49 != 0) {
               float var39 = var38;
               float var40 = 32.0F;
               class_1304[] var54 = new class_1304[fn5(24897, 5793399580864831792L)];
               var54[0] = class_1304.field_6173;
               var54[1] = class_1304.field_6171;
               var54[2] = class_1304.field_6169;
               var54[3] = class_1304.field_6174;
               var54[4] = class_1304.field_6172;
               var54[5] = class_1304.field_6166;
               class_1304[] var41 = var54;
               int var34 = var41.length;
               int var35 = 0;

               while (var35 < var34) {
                  class_1304 var36 = var41[var35];
                  class_1799 var37 = var7.method_6118(var36);
                  ConfigHelper1.fn1(var1, var39, var40, 13.0F, 13.0F, 3.0F, 352321535);
                  if (var4 == null) {
                     break label103;
                  }

                  if (var4 != null) {
                     if (!var37.method_7960()) {
                        ConfigHelper1.fn1(var1, var37, var39 + 1.0F, var40 + 1.0F, 11.0F, false);
                     }

                     var39 += 15.0F;
                     var35++;
                  }

                  if (var4 == null) {
                     break;
                  }
               }
            }

            ConfigHelper1.floatVal1 = 1.0F;
         }

         var1.method_51448().popMatrix();
      }
   }

   static {
      label999: {
      long var0 = 8027063414842060160L;
      long[] var6 = new long[11];
      int var3 = 0;
      String var4 = "a\u0017\u001d\r\\\u007f=\u001a\f=P[»é/\u0099ö]\u00adV\u0088É®ñLòv9ó¸\u0088³½D(Ôh/\u0097\u009dú\u008cÉ\nu¹\u0010VÖûÏ3Èª8³\u0013\u000b\u0089¯Ñu\u009d\u00adM0$?±\u0013\u0006°";
      int var5 = "a\u0017\u001d\r\\\u007f=\u001a\f=P[»é/\u0099ö]\u00adV\u0088É®ñLòv9ó¸\u0088³½D(Ôh/\u0097\u009dú\u008cÉ\nu¹\u0010VÖûÏ3Èª8³\u0013\u000b\u0089¯Ñu\u009d\u00adM0$?±\u0013\u0006°"
         .length();
      int var2 = 0;
      label44:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
         long var10002 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var13 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var13;
                  if (var2 >= var5) {
                     arr1 = var6;
                     arr2 = new Integer[11];
                     break label999;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label44;
                  }

                  var4 = "\u0010b\\:Üi\u008c¶Ñ{Dä©\u0090\u0094Í";
                  var5 = "\u0010b\\:Üi\u008c¶Ñ{Dä©\u0090\u0094Í".length();
                  var2 = 0;
            }

            int var10 = var2;
            var2 += 8;
            var7 = var4.substring(var10, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
            var10002 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var10003 = 0;
         }
      }
         }
   }

   private static int fn5(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 120;
      if (arr2[var3] == null) {
         arr2[var3] = (int)(arr1[var3] ^ var1);
      }

      return arr2[var3];
   }
}
