package sakura.core;

import java.util.Locale;
import net.minecraft.class_332;
import net.minecraft.class_746;
import sakura.config.ConfigHelper1;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.net.SubCategory;
import sakura.screen.GuiBlurController;
import sakura.util.UtilHelper3_2;
import sakura.util.UtilHelper5;

public class SpeedometerHud extends CoreHelper69 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Style", "Dial", "Dial", "Bar", "Minimal"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Max Scale", 20.0, 5.0, 60.0, 1.0, " b/s"));
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Show Vertical", false));
   private final EventHelper2 field4 = this.fn1(new EventHelper2("Peak Marker", true));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Color By Speed", true));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Smoothing", 0.5, 0.0, 0.95, 0.05));
   private final UtilHelper5 field7 = new UtilHelper5(0.0F, 12.0F);
   private double doubleVal1 = Double.NaN;
   private double doubleVal2;
   private double doubleVal3;
   private float floatVal1;
   private float floatVal2;
   private float floatVal3;
   private double doubleVal4;
   private static long[] arr1;
   private static Integer[] arr2;

   public SpeedometerHud() {
      super("Speedometer", "A speedometer with dial and bar styles", SubCategory.field18, 0.85F, 0.62F);
   }

   @Override
   public String fn84() {
      return String.format(Locale.ROOT, "%.1f b/s", this.floatVal1);
   }

   @Override
   public void fn75() {
      SpeedometerHud var12 = null;
      boolean var11 = false;
      Module[] var1 = Category.fn120();
      class_746 var10000 = mcObj1.field_1724;
      if (var1 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1.field_1724;
      }

      label40: {
         double var2 = var10000.method_23317();
         double var4 = mcObj1.field_1724.method_23318();
         double var6 = mcObj1.field_1724.method_23321();
         var11 = Double.isNaN(this.doubleVal1);
         label30:
         if (var1 != null) {
            if (!var11) {
               float var8 = (float)(Math.hypot(var2 - this.doubleVal1, var6 - this.doubleVal3) * 20.0);
               float var9 = (float)((var4 - this.doubleVal2) * 20.0);
               float var10 = this.field6.fn718();
               this.floatVal1 = this.floatVal1 * var10 + var8 * (1.0F - var10);
               this.floatVal2 = this.floatVal2 * var10 + var9 * (1.0F - var10);
               float var13;
               var11 = (((var13 = this.floatVal1 - this.floatVal3) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1)) != 0);
               if (var1 == null) {
                  break label30;
               }

               if (((var11 ? 1 : 0)) > 0) {
                  this.floatVal3 = this.floatVal1;
                  this.doubleVal4 = System.currentTimeMillis();
               }
            }

            this.doubleVal1 = var2;
            this.doubleVal2 = var4;
            var12 = this;
            if (var1 == null) {
               break label40;
            }

            this.doubleVal3 = var6;
            double var14;
            var11 = (((var14 = System.currentTimeMillis() - this.doubleVal4 - 4000.0) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1)) != 0);
         }

         if (((var11 ? 1 : 0)) <= 0) {
            return;
         }

         var12 = this;
      }

      var12.floatVal3 = this.floatVal1;
   }

   private int fn19(float var1) {
      Module[] var2 = Category.fn120();
      int var10000 = ((this.field5.fn705()) ? 1 : 0);
      if (var2 != null) {
         if (var10000 == 0) {
            return GuiBlurController.fn44(0.0F);
         }

         float var4;
         var10000 = (var4 = var1 - 0.5F) == 0.0F ? 0 : (var4 < 0.0F ? -1 : 1);
      }

      if (var2 != null) {
         if (var10000 < 0) {
            return UtilHelper3_2.fn1(-8519768, -8090, var1 * 2.0F);
         }

         var10000 = -8090;
      }

      return UtilHelper3_2.fn1(var10000, -42406, (var1 - 0.5F) * 2.0F);
   }

   @Override
   public void fn1(class_332 var1, float var2, boolean var3) {
      SpeedometerHud var42 = null;
      SpeedometerHud var46 = null;
      Module[] var4;
      float var6;
      float var7;
      int var8;
      String var9;
      int var10000;
      var4 = Category.fn120();
      float var5 = this.field7.fn5(var3 ? this.field2.fn718() * 0.4F : this.floatVal1);
      var6 = this.field2.fn718();
      var7 = Math.min(1.0F, var5 / var6);
      var8 = this.fn19(var7);
      var9 = String.format(Locale.ROOT, "%.1f", var5);
      String var10 = this.field1.fn724();
      byte var11 = -1;
      var10000 = var10.hashCode();
      label130:
      if (var4 != null) {
         switch (var10000) {
            case -1565776511:
               var10000 = ((var10.equals("Minimal")) ? 1 : 0);
               if (var4 == null) {
                  break label130;
               }

               if (var10000 == 0) {
                  break;
               }

               var11 = 0;
               if (var4 != null) {
                  break;
               }
            case 66547:
               var10000 = ((var10.equals("Bar")) ? 1 : 0);
               if (var4 == null) {
                  break label130;
               }

               if (var10000 != 0) {
                  var11 = 1;
               }
         }

         var10000 = var11;
      }

      switch (var10000) {
         case 0:
            float var12 = ConfigHelper1.fn1(var9, 11.0F, true) + ConfigHelper1.fn1(" b/s", 6.0F, false) + 16.0F;
            fn1(var1, 0.0F, 0.0F, var12, 18.0F);
            ConfigHelper1.fn3(var1, 9.0F, 9.0F, 3.0F, var8);
            float var13 = ConfigHelper1.fn2(var1, var9, 15.0F, 9.0F, 11.0F, -1, true);
            ConfigHelper1.fn2(var1, "b/s", 15.0F + var13 + 2.0F, 9.0F, 6.0F, -5855570, false);
            this.floatVal6 = var12;
            this.floatVal7 = 18.0F;
            if (var4 != null) {
               break;
            }
         case 1:
            float var15;
            float var14 = 96.0F;
            var15 = 30.0F;
            fn1(var1, 0.0F, 0.0F, var14, var15);
            ConfigHelper1.fn1(var1, SubCategory.field18, 6.0F, 6.0F, 8.0F, var8);
            ConfigHelper1.fn1(var1, "SPEED", 18.0F, 6.5F, 5.6F, -5855570, true);
            ConfigHelper1.fn4(var1, var9 + " b/s", var14 - 7.0F, 9.5F, 7.0F, -1, true);
            float var16 = 7.0F;
            float var17 = 19.0F;
            float var18 = var14 - 14.0F;
            float var19 = 5.0F;
            ConfigHelper1.fn1(var1, var16, var17, var18, var19, var19 / 2.0F, -14540249);
            ConfigHelper1.fn1(var1, var16, var17, Math.max(var19, var18 * var7), var19, var19 / 2.0F, var8, UtilHelper3_2.fn1(var8, -1, 0.4F));
            var42 = this;
            label113:
            if (var4 != null) {
               if (this.field4.fn705()) {
                  var42 = this;
                  if (var4 == null) {
                     break label113;
                  }

                  if (this.floatVal3 > 0.1F) {
                     float var20 = Math.min(1.0F, this.floatVal3 / var6);
                     ConfigHelper1.fn1(var1, var16 + var18 * var20 - 0.7F, var17 - 1.0F, 1.4F, var19 + 2.0F, 0.0F, -1);
                  }
               }

               this.floatVal6 = var14;
               var42 = this;
            }

            var42.floatVal7 = var15;
            if (var4 != null) {
               break;
            }
         default:
            float var37 = 62.0F;
            float var21 = 52.0F;
            fn1(var1, 0.0F, 0.0F, var37, var21);
            float var22 = var37 / 2.0F;
            float var23 = 34.0F;
            float var24 = 22.0F;
            double var25 = Math.toRadians(210.0);
            double var27 = Math.toRadians(-30.0);
            int var29 = fn5(26914, 531766029456398437L);
            int var30 = 0;

            while (var30 <= var29) {
               float var31 = (float)var30 / var29;
               double var32 = var25 + (var27 - var25) * var31;
               if (var4 == null) {
                  return;
               }

               float var34 = var30 % 5 == 0 ? var24 : var24 - 1.5F;
               float var47;
               var10000 = (var47 = var31 - var7) == 0.0F ? 0 : (var47 < 0.0F ? -1 : 1);
               if (var4 != null) {
                  var10000 = var10000 <= 0 ? 1 : 0;
               }

               int var35 = var10000;
               var10000 = var35;
               if (var4 != null) {
                  var10000 = var35 != 0 ? this.fn19(var31) : -14013904;
               }

               int var36 = var10000;
               float var10001 = var22 + (float)Math.cos(var32) * var34;
               float var10002 = var23;
               float var10003 = (float)Math.sin(var32) * var34;
               if (var4 != null) {
                  var10002 = var23 - var10003;
                  var10003 = var35 != 0 ? 1.3F : 0.9F;
               }

               ConfigHelper1.fn3(var1, var10001, var10002, var10003, var36);
               var30++;
               if (var4 == null) {
                  break;
               }
            }

            label137: {
               double var38 = var25 + (var27 - var25) * var7;
               float var39 = var22 + (float)Math.cos(var38) * (var24 - 4.0F);
               float var33 = var23 - (float)Math.sin(var38) * (var24 - 4.0F);
               ConfigHelper1.fn1(var1, var22 - 1.4F, var23 - 1.4F, 2.8F, 2.8F, 1.4F, var8);
               this.fn1(var1, var22, var23, var39, var33, var8);
               var10000 = ((this.field4.fn705()) ? 1 : 0);
               label88:
               if (var4 != null) {
                  if (var10000 != 0) {
                     float var48;
                     var10000 = (var48 = this.floatVal3 - 0.1F) == 0.0F ? 0 : (var48 < 0.0F ? -1 : 1);
                     if (var4 == null) {
                        break label88;
                     }

                     if (var10000 > 0) {
                        double var40 = var25 + (var27 - var25) * Math.min(1.0F, this.floatVal3 / var6);
                        ConfigHelper1.fn3(var1, var22 + (float)Math.cos(var40) * var24, var23 - (float)Math.sin(var40) * var24, 1.4F, -1);
                     }
                  }

                  ConfigHelper1.fn3(var1, var9, var22, var23 - 6.0F, 8.5F, -1, true);
                  ConfigHelper1.fn3(var1, "b/s", var22, var23 + 3.0F, 5.0F, -9803150, false);
                  var46 = this;
                  if (var4 == null) {
                     break label137;
                  }

                  var10000 = ((this.field3.fn705()) ? 1 : 0);
               }

               if (var10000 != 0) {
                  String var41 = String.format(Locale.ROOT, "%+.1f", this.floatVal2);
                  float var49;
                  int var10005 = (var49 = this.floatVal2 - 0.0F) == 0.0F ? 0 : (var49 < 0.0F ? -1 : 1);
                  if (var4 != null) {
                     var10005 = var10005 >= 0 ? -8519768 : -30070;
                  }

                  ConfigHelper1.fn3(var1, var41, var22, 11.0F, 5.4F, var10005, false);
               }

               this.floatVal6 = var37;
               var46 = this;
            }

            var46.floatVal7 = var21;
      }
   }

   private void fn1(class_332 var1, float var2, float var3, float var4, float var5, int var6) {
      Module[] var10000 = Category.fn120();
      byte var8 = 10;
      Module[] var7 = var10000;
      int var9 = 0;

      while (var9 <= var8) {
         float var10 = (float)var9 / var8;
         ConfigHelper1.fn3(var1, var2 + (var4 - var2) * var10, var3 + (var5 - var3) * var10, 1.5F - var10 * 0.6F, var6);
         var9++;
         if (var7 == null) {
            break;
         }
      }
   }

   static {
      label999: {
      long var0 = 762644747662760323L;
      long[] var6 = new long[13];
      int var3 = 0;
      String var4 = "ÌkP\u0018óëÒÙ\u009dÃÍ|(Ë\bX\u0092\u000bê- \u0099\u0094ÊU0Ï<¨\u0013\u0085ë\r\u0087\u0080\u0087\u0093\u001fÁÎ÷\u009e7¸\u009cpíÆ\u009cÇç¥¾\u0005ý3F\u0003QE®MMAN\u0016/\u0093X\u009bn9+±{)\u0084\u0098r\u0007á0\u000b\u0088MUog";
      int var5 = "ÌkP\u0018óëÒÙ\u009dÃÍ|(Ë\bX\u0092\u000bê- \u0099\u0094ÊU0Ï<¨\u0013\u0085ë\r\u0087\u0080\u0087\u0093\u001fÁÎ÷\u009e7¸\u009cpíÆ\u009cÇç¥¾\u0005ý3F\u0003QE®MMAN\u0016/\u0093X\u009bn9+±{)\u0084\u0098r\u0007á0\u000b\u0088MUog"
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
                     arr2 = new Integer[13];
                     break label999;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label44;
                  }

                  var4 = "×Y\u0095\u0004\u0007\u0010\u0097Q°H1\\V¡ê«";
                  var5 = "×Y\u0095\u0004\u0007\u0010\u0097Q°H1\\V¡ê«".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12611;
      if (arr2[var3] == null) {
         arr2[var3] = (int)(arr1[var3] ^ var1);
      }

      return arr2[var3];
   }
}
