package sakura.core;

import java.util.Locale;
import net.minecraft.class_332;
import net.minecraft.class_746;
import sakura.config.ConfigHelper1;
import sakura.event.EventHelper2;
import sakura.module.Module;
import sakura.net.SubCategory;
import sakura.screen.GuiBlurController;

public class CompassHud extends CoreHelper101 {
   private static String[] arr1;
   private final EventHelper2 field1 = this.fn1(new EventHelper2("Show Degrees", true));
   private static long[] arr2;
   private static Integer[] arr3;

   public CompassHud() {
      super("Compass", "A compass bar with cardinal directions", SubCategory.field15, 0.5F, 0.075F);
   }

   @Override
   public void fn1(class_332 var1, float var2, boolean var3) {
      CompassHud var20 = null;
      float var18 = 0.0F;
      Module[] var4;
      float var5;
      float var6;
      float var17;
      label69: {
         Module[] var10000 = Category.fn120();
         var5 = 170.0F;
         var4 = var10000;
         var6 = 30.0F;
         class_746 var16 = mcObj1.field_1724;
         if (var4 != null) {
            if (mcObj1.field_1724 == null) {
               var17 = 0.0F;
               break label69;
            }

            var16 = mcObj1.field_1724;
         }

         var17 = var16.method_36454();
      }

      float var7 = var17;
      float var8 = (var7 % 360.0F + 360.0F) % 360.0F;
      fn1(var1, 0.0F, 0.0F, var5, var6);
      float var9 = var5 / 2.0F;
      float var10 = (var5 - 16.0F) / 120.0F;
      int var11 = fn5(18031, 9176348770680962240L);

      label72: {
         while (true) {
            if (var11 <= 75) {
               float var12 = var9 + var11 * var10;
               float var21;
               var18 = (var21 = var12 - 6.0F) == 0.0F ? 0 : (var21 < 0.0F ? -1 : 1);
               if (var4 == null) {
                  break;
               }

               label41:
               if (var4 != null) {
                  if (var18 >= 0) {
                     float var22;
                     var18 = (var22 = var12 - (var5 - 6.0F)) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
                     if (var4 == null) {
                        break label41;
                     }

                     label52:
                     if (var18 <= 0) {
                        float var13 = var8 + var11;
                        float var14 = (var13 % 360.0F + 360.0F) % 360.0F;
                        int var19 = var11 % 45;
                        if (var4 != null) {
                           if (var19 == 0) {
                              int var15 = Math.round(var14 / 45.0F) % 8;
                              ConfigHelper1.fn3(var1, arr1[var15], var12, 10.0F, 8.0F, -1, true);
                              ConfigHelper1.fn1(var1, var12 - 0.5F, 15.0F, 1.0F, 5.0F, 0.0F, -5855570);
                              if (var4 != null) {
                                 break label52;
                              }
                           }

                           var19 = var11 % 15;
                        }

                        if (var19 == 0) {
                           ConfigHelper1.fn1(var1, var12 - 0.5F, 16.0F, 1.0F, 4.0F, 0.0F, -9803150);
                           if (var4 != null) {
                              break label52;
                           }
                        }

                        ConfigHelper1.fn1(var1, var12 - 0.5F, 17.0F, 1.0F, 3.0F, 0.0F, -12961214);
                     }
                  }

                  var18 = (byte)(var11 + 5);
               }

               var11 = (int)(var18);
               if (var4 != null) {
                  continue;
               }
            }

            ConfigHelper1.fn1(var1, var9 - 0.75F, 2.0F, 1.5F, 5.0F, 0.0F, GuiBlurController.fn44(0.0F));
            var20 = this;
            if (var4 == null) {
               break label72;
            }

            var18 = ((this.field1.fn705()) ? 1.0F : 0.0F);
            break;
         }

         if (var18 != 0) {
            ConfigHelper1.fn3(var1, String.format(Locale.ROOT, "%03d", Math.round(var8)), var9, 26.0F, 7.0F, -5855570, false);
         }

         this.floatVal6 = var5;
         var20 = this;
      }

      var20.floatVal7 = var6;
   }

   static {
      label999: {
      long var0 = 3737722590862925399L;
      long[] var6 = new long[12];
      int var3 = 0;
      String var4 = "È/îûÄ)A°\u0004\u000eô¶V³\u0006cÏÝeN¨\u00adm÷ÀÒN&õ.]\"ÐS?\u0086\u0012ñv!\u00071Õ\u0082±c³(\u009d\u0080\u0087)?\u009c\u0000l\u0003e$\u001b^²:\u0002÷-|\u0098\u0002\u0016ÎI\u0080ÞçÚ\u0087tÌ*";
      int var5 = "È/îûÄ)A°\u0004\u000eô¶V³\u0006cÏÝeN¨\u00adm÷ÀÒN&õ.]\"ÐS?\u0086\u0012ñv!\u00071Õ\u0082±c³(\u009d\u0080\u0087)?\u009c\u0000l\u0003e$\u001b^²:\u0002÷-|\u0098\u0002\u0016ÎI\u0080ÞçÚ\u0087tÌ*"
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
                     arr2 = var6;
                     arr3 = new Integer[12];
                     arr1 = new String[]{"S", "SW", "W", "NW", "N", "NE", "E", "SE"};
                     break label999;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label44;
                  }

                  var4 = "ê)«òÔÐ\u0094\u0090\u008eo³jüÞûN";
                  var5 = "ê)«òÔÐ\u0094\u0090\u008eo³jüÞûN".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15020;
      if (arr3[var3] == null) {
         arr3[var3] = (int)(arr2[var3] ^ var1);
      }

      return arr3[var3];
   }
}
