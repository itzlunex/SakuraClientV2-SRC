package sakura.module;

import net.minecraft.class_1306;
import net.minecraft.class_1799;
import net.minecraft.class_332;
import net.minecraft.class_746;
import sakura.config.ConfigHelper1;
import sakura.core.Category;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;
import sakura.screen.GuiBlurController;
import sakura.util.UtilHelper3_2;
import sakura.util.UtilHelper5;

public class Hotbar extends ModuleHelper5 {
   public static Hotbar field1;
   private final EventHelper3 field2 = this.fn1(new EventHelper3("Style", "Rounded", "Rounded", "Glass", "Minimal"));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Opacity", 0.85, 0.2, 1.0, 0.05));
   private final EventHelper2 field4 = this.fn1(new EventHelper2("Smooth Selector", true));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Slot Numbers", false));
   private final EventHelper2 field6 = this.fn1(new EventHelper2("Selector Glow", true));
   private final UtilHelper5 field7 = new UtilHelper5(-1.0F, 18.0F);
   private static long[] arr1;
   private static Integer[] arr2;

   public Hotbar() {
      super("Hotbar", "A rounded hotbar with a smooth slot selector", Category.field4, SubCategory.field24);
      field1 = this;
   }

   @Override
   public boolean fn127() {
      return false;
   }

   public static boolean fn81() {
      Module[] var0 = Category.fn120();
      Hotbar var10000 = field1;
      if (var0 != null) {
         if (field1 == null) {
            return false;
         }

         var10000 = field1;
      }

      if (var10000.fn273()) {
         class_746 var1 = mcObj1.field_1724;
         if (var0 != null) {
            if (mcObj1.field_1724 == null) {
               return false;
            }

            var1 = mcObj1.field_1724;
         }

         boolean var2 = var1.method_7325();
         if (var0 == null) {
            return var2;
         }

         if (!var2) {
            return true;
         }
      }

      return false;
   }

   public void fn1(class_332 var1) {
      int var22 = 0;
      float var23 = 0.0F;
      int var28 = 0;
      float var31 = 0.0F;
      int var33 = 0;
      int var34 = 0;
      class_1799 var35 = null;
      Module[] var10000 = Category.fn120();
      class_746 var3 = mcObj1.field_1724;
      Module[] var2 = var10000;
      if (var3 != null) {
         int var5;
         int var6;
         float var7;
         float var8;
         int var9;
         int var10;
         float var11;
         int var12;
         int var13;
         int var4 = var1.method_51421();
         var5 = var1.method_51443();
         var6 = var4 / 2;
         var7 = var6 - 91;
         var8 = var5 - 22;
         var9 = GuiBlurController.fn44(0.0F);
         var10 = GuiBlurController.fn44(0.5F);
         var11 = this.field3.fn718();
         var12 = UtilHelper3_2.fn3(fn4(5896, 252109043491995829L), Math.round(235.0F * var11));
         var13 = UtilHelper3_2.fn3(16777215, Math.round(14.0F * var11));
         String var14 = this.field2.fn724();
         byte var15 = -1;
         var28 = (byte)((byte)(var14.hashCode()));
         label166:
         if (var2 != null) {
            switch (var28) {
               case 68884316:
                  var28 = (byte)((var14.equals("Glass")) ? 1 : 0);
                  if (var2 == null) {
                     break label166;
                  }

                  if (var28 == 0) {
                     break;
                  }

                  var15 = 0;
                  if (var2 != null) {
                     break;
                  }
               case -1565776511:
                  var28 = (byte)((var14.equals("Minimal")) ? 1 : 0);
                  if (var2 == null) {
                     break label166;
                  }

                  if (var28 != 0) {
                     var15 = 1;
                  }
            }

            var28 = var15;
         }

         switch (var28) {
            case 0:
               ConfigHelper1.fn2(var1, var7, var8 + 1.0F, 182.0F, 22.0F, 7.0F, 8.0F, UtilHelper3_2.fn3(0, Math.round(96.0F * var11)));
               ConfigHelper1.fn2(
                  var1,
                  var7,
                  var8,
                  182.0F,
                  22.0F,
                  7.0F,
                  UtilHelper3_2.fn3(2763316, Math.round(200.0F * var11)),
                  UtilHelper3_2.fn3(1052692, Math.round(220.0F * var11))
               );
               ConfigHelper1.fn1(var1, var7, var8, 182.0F, 22.0F, 7.0F, 0.8F, UtilHelper3_2.fn3(var9, 112), UtilHelper3_2.fn3(var10, 112));
            case 1:
               if (var2 != null) {
                  break;
               }
            default:
               ConfigHelper1.fn2(var1, var7, var8 + 1.0F, 182.0F, 22.0F, 7.0F, 8.0F, UtilHelper3_2.fn3(0, Math.round(96.0F * var11)));
               ConfigHelper1.fn1(var1, var7, var8, 182.0F, 22.0F, 7.0F, var12);
               ConfigHelper1.fn1(var1, var7, var8, 182.0F, 22.0F, 7.0F, 0.8F, 385875967);
         }

         label156: {
            label155: {
               label154: {
                  var22 = var3.method_31548().method_67532();
                  var23 = var7 + 1.0F + var22 * 20;
                  float var37;
                  int var29 = (var37 = this.field7.fn29() - 0.0F) == 0.0F ? 0 : (var37 < 0.0F ? -1 : 1);
                  if (var2 != null) {
                     if (var29 < 0) {
                        break label154;
                     }

                     if (var2 == null) {
                        break label155;
                     }

                     var29 = ((this.field4.fn705()) ? 1 : 0);
                  }

                  if (var29 != 0) {
                     break label155;
                  }
               }

               var31 = var23;
               break label156;
            }

            var31 = this.field7.fn5(var23);
         }

         float var16;
         label143: {
            label142: {
               var16 = var31;
               UtilHelper5 var32 = this.field7;
               if (var2 != null) {
                  if (!(this.field7.fn29() < 0.0F)) {
                     var33 = ((this.field4.fn705()) ? 1 : 0);
                     if (var2 == null) {
                        break label143;
                     }

                     if (var33 != 0) {
                        break label142;
                     }
                  }

                  var32 = this.field7;
               }

               var32.fn6(var23);
            }

            var33 = 0;
         }

         int var17 = var33;

         label131: {
            while (var17 < 9) {
               label127: {
                  float var18;
                  label126: {
                     var18 = var7 + 1.0F + var17 * 20;
                     if (var2 != null) {
                        var34 = ((this.field2.fn98("Minimal")) ? 1 : 0);
                        if (var2 == null) {
                           break label131;
                        }

                        if (var34 == 0) {
                           break label126;
                        }

                        ConfigHelper1.fn1(var1, var18 + 1.0F, var8 + 2.0F, 18.0F, 18.0F, 5.0F, UtilHelper3_2.fn3(921106, Math.round(170.0F * var11)));
                     }

                     if (var2 != null) {
                        break label127;
                     }
                  }

                  ConfigHelper1.fn1(var1, var18 + 1.0F, var8 + 2.0F, 18.0F, 18.0F, 5.0F, var13);
               }

               var17++;
               if (var2 == null) {
                  break;
               }
            }

            var34 = ((this.field6.fn705()) ? 1 : 0);
         }

         if (var2 != null) {
            if (var34 != 0) {
               ConfigHelper1.fn2(var1, var16, var8 + 1.0F, 20.0F, 20.0F, 6.0F, 7.0F, UtilHelper3_2.fn3(var9, 112));
            }

            ConfigHelper1.fn2(var1, var16, var8 + 1.0F, 20.0F, 20.0F, 6.0F, UtilHelper3_2.fn3(var9, 72), UtilHelper3_2.fn3(var10, 48));
            ConfigHelper1.fn1(var1, var16, var8 + 1.0F, 20.0F, 20.0F, 6.0F, 1.0F, var9, var10);
            var17 = var5 - 19;
            var34 = 0;
         }

         int var24 = var34;

         label111: {
            while (var24 < 9) {
               class_1799 var19 = var3.method_31548().method_5438(var24);
               int var20 = var6 - 90 + var24 * 20 + 2;
               var35 = var19;
               if (var2 == null) {
                  break label111;
               }

               boolean var36 = var19.method_7960();
               if (var2 != null) {
                  if (!var36) {
                     var1.method_51427(var19, var20, var17);
                     var1.method_51431(mcObj1.field_1772, var19, var20, var17);
                  }

                  var36 = this.field5.fn705();
               }

               if (var36) {
                  String var10001 = String.valueOf(var24 + 1);
                  float var10002 = var7 + 3.0F + var24 * 20;
                  float var10003 = var8 + 2.5F;
                  int var10005 = var24;
                  if (var2 != null) {
                     var10005 = var24 == var22 ? -1 : -9803150;
                  }

                  ConfigHelper1.fn1(var1, var10001, var10002, var10003, 4.6F, var10005, false);
               }

               var24++;
               if (var2 == null) {
                  break;
               }
            }

            var35 = var3.method_6079();
         }

         class_1799 var25 = var35;
         if (!var25.method_7960()) {
            boolean var26 = var3.method_6068() == class_1306.field_6183;
            float var27 = var26 ? var7 - 26.0F : var7 + 182.0F + 4.0F;
            if (!this.field2.fn98("Minimal")) {
               ConfigHelper1.fn2(var1, var27, var8 + 1.0F, 22.0F, 22.0F, 7.0F, 8.0F, UtilHelper3_2.fn3(0, Math.round(96.0F * var11)));
            }

            int var10006 = ((this.field2.fn98("Minimal")) ? 1 : 0);
            if (var2 != null) {
               var10006 = var10006 != 0 ? UtilHelper3_2.fn3(921106, Math.round(170.0F * var11)) : var12;
            }

            ConfigHelper1.fn1(var1, var27, var8, 22.0F, 22.0F, 7.0F, var10006);
            ConfigHelper1.fn1(var1, var27, var8, 22.0F, 22.0F, 7.0F, 0.8F, 385875967);
            int var21 = Math.round(var27) + 3;
            var1.method_51427(var25, var21, var17);
            var1.method_51431(mcObj1.field_1772, var25, var21, var17);
         }
      }
   }

   static {
      label999: {
      long var0 = 7266765046554477752L;
      long[] var6 = new long[20];
      int var3 = 0;
      String var4 = "\u0016\u0080ü\u001e\u0007µSÙ\u0015]ú\f\u00875Ñ«)±Ñ\u0018ì}ùF\u0000\u000fã{Ì\u0015Ê\u001fM\u0018KÝGØÀR=goº\u007fá\u0084\"\u0095\u001blÃþ°I\u0091\u0015¦n5¿?\u0096ß\u0011h\u0017!w\u009b¢»\u000e;A¤Î?\u0005ì<*Ö}\u0010?{d\u0016\u0001\"~@ë\u008d [w\u0015\u0013e=¢ø\u001cÚÞÈ¾\u0013÷¹«ä¦øßj\u0003Í]!\u000b\u0089(¼{ËÍËgM¾\u0012\u00ad+(Á\u0012¾Æà\u0016Ð";
      int var5 = "\u0016\u0080ü\u001e\u0007µSÙ\u0015]ú\f\u00875Ñ«)±Ñ\u0018ì}ùF\u0000\u000fã{Ì\u0015Ê\u001fM\u0018KÝGØÀR=goº\u007fá\u0084\"\u0095\u001blÃþ°I\u0091\u0015¦n5¿?\u0096ß\u0011h\u0017!w\u009b¢»\u000e;A¤Î?\u0005ì<*Ö}\u0010?{d\u0016\u0001\"~@ë\u008d [w\u0015\u0013e=¢ø\u001cÚÞÈ¾\u0013÷¹«ä¦øßj\u0003Í]!\u000b\u0089(¼{ËÍËgM¾\u0012\u00ad+(Á\u0012¾Æà\u0016Ð"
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
                     arr2 = new Integer[20];
                     break label999;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label44;
                  }

                  var4 = "ðð\r|¼ßm¤{>\u0007z¢\u0092\u000e\u00ad";
                  var5 = "ðð\r|¼ßm¤{>\u0007z¢\u0092\u000e\u00ad".length();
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

   private static int fn4(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6078;
      if (arr2[var3] == null) {
         arr2[var3] = (int)(arr1[var3] ^ var1);
      }

      return arr2[var3];
   }
}
