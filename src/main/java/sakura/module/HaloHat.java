package sakura.module;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_638;
import sakura.core.Category;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3_2;

public class HaloHat extends ModuleHelper19 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Mode", "China Hat", "China Hat", "Halo", "Both", "Crown", "Ring Stack", "Orbit"));
   private final EventHelper3 field2 = this.fn1(new EventHelper3("Shading", "Solid", "Solid", "Gradient"));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Size", 0.72, 0.3, 1.5, 0.02));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Cone Height", 0.3, 0.05, 0.8, 0.05));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Gap", 0.35, 0.0, 1.2, 0.02));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Spin", 0.3, 0.0, 4.0, 0.05, "x"));
   private final EventHelper2 field7 = this.fn1(new EventHelper2("Bob", true));
   private final EventHelper2 field8 = this.fn1(new EventHelper2("Glow", true));
   private final NumberSetting field9 = this.fn1(new NumberSetting("Opacity", 0.9, 0.1, 1.0, 0.05));
   private final EventHelper2 field10 = this.fn1(new EventHelper2("Other Players", true));
   private final ColorSetting field11 = this.fn1(new ColorSetting("Color", -4608513, true));
   private static long[] arr1;
   private static Integer[] arr2;

   public HaloHat() {
      super("Halo Hat", "A hat, halo, crown or orbit above your head", Category.field1, SubCategory.field28);
      this.field4.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field1.fn98("China Hat");
         if (var1 != null) {
            if (!var10000) {
               var10000 = this.field1.fn98("Both");
               if (var1 == null) {
                  return var10000;
               }

               if (!var10000) {
                  return false;
               }
            }

            var10000 = true;
         }

         return var10000;
      });
      this.field5.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field1.fn98("China Hat");
         if (var1 != null) {
            var10000 = !var10000;
         }

         return var10000;
      });
   }

   @Override
   public String fn84() {
      return this.field1.fn724();
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      int var20 = 0;
      Module[] var3 = Category.fn120();
      class_638 var10000 = mcObj1.field_1687;
      if (var3 != null) {
         if (mcObj1.field_1687 == null) {
            return;
         }

         var10000 = mcObj1.field_1687;
      }

      for (class_1657 var5 : var10000.method_18456()) {
         label167: {
            net.minecraft.class_1657 var17 = null;
            label153: {
               label152:
               if (var5 == mcObj1.field_1724) {
                  if (mcObj1.field_1690.method_31044().method_31034()) {
                     break label167;
                  }

                  GlassPlayer var14 = GlassPlayer.field1;
                  if (var3 != null) {
                     if (GlassPlayer.field1 == null) {
                        break label152;
                     }

                     var14 = GlassPlayer.field1;
                  }

                  boolean var15 = var14.fn273();
                  if (var3 != null) {
                     if (!var15) {
                        break label152;
                     }

                     var15 = GlassPlayer.field1.field7.fn705();
                  }

                  if (!var15) {
                     break label167;
                  }
               } else {
                  int var16 = ((this.field10.fn705()) ? 1 : 0);
                  if (var3 != null) {
                     if (var16 == 0) {
                        break label167;
                     }

                     var16 = ((var5.method_5767()) ? 1 : 0);
                  }

                  if (var3 != null) {
                     if (var16 != 0) {
                        break label167;
                     }

                     double var22;
                     var16 = (var22 = var5.method_5858(mcObj1.field_1724) - 4096.0) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
                  }

                  if (var16 > 0) {
                     break label167;
                  }
               }

               var17 = var5;
            }

            class_243 var6 = var17.method_30950(var2);
            double var18 = var6.field_1351;
            double var10001 = var5.method_17682();
            if (var3 != null) {
               var18 += var10001;
               var10001 = var5.method_18276() ? 0.0 : 0.02;
            }

            double var7 = var18 + var10001;
            double var19 = var7;
            var10001 = this.field5.fn718();
            if (var3 != null) {
               var19 = var7 + var10001;
               var10001 = this.field7.fn705() ? Math.sin(UtilHelper1.fn19() * 2.2) * 0.04 : 0.0;
            }

            double var9;
            var9 = var19 + var10001;
            String var11 = this.field1.fn724();
            byte var12 = -1;
            var20 = (byte)((byte)(var11.hashCode()));
            label129:
            if (var3 != null) {
               switch (var20) {
                  case 2241628:
                     var20 = (byte)((var11.equals("Halo")) ? 1 : 0);
                     if (var3 == null) {
                        break label129;
                     }

                     if (var20 == 0) {
                        break;
                     }

                     var12 = 0;
                     if (var3 != null) {
                        break;
                     }
                  case 2076577:
                     var20 = (byte)((var11.equals("Both")) ? 1 : 0);
                     if (var3 == null) {
                        break label129;
                     }

                     if (var20 == 0) {
                        break;
                     }

                     var12 = 1;
                     if (var3 != null) {
                        break;
                     }
                  case 65382551:
                     var20 = (byte)((var11.equals("Crown")) ? 1 : 0);
                     if (var3 == null) {
                        break label129;
                     }

                     if (var20 == 0) {
                        break;
                     }

                     var12 = 2;
                     if (var3 != null) {
                        break;
                     }
                  case 912115864:
                     var20 = (byte)((var11.equals("Ring Stack")) ? 1 : 0);
                     if (var3 == null) {
                        break label129;
                     }

                     if (var20 == 0) {
                        break;
                     }

                     var12 = 3;
                     if (var3 != null) {
                        break;
                     }
                  case 76451882:
                     var20 = (byte)((var11.equals("Orbit")) ? 1 : 0);
                     if (var3 == null) {
                        break label129;
                     }

                     if (var20 != 0) {
                        var12 = 4;
                     }
               }

               var20 = var12;
            }

            switch (var20) {
               case 0:
                  this.fn7(var6.field_1352, var9, var6.field_1350);
                  if (var3 != null) {
                     break label167;
                  }
               case 1:
                  this.fn4(var6.field_1352, var7, var6.field_1350);
                  this.fn7(var6.field_1352, var9, var6.field_1350);
                  if (var3 != null) {
                     break label167;
                  }
               case 2:
                  this.fn8(var6.field_1352, var7 + 0.02, var6.field_1350);
                  if (var3 != null) {
                     break label167;
                  }
               case 3:
                  int var13 = 0;

                  while (var13 < 3) {
                     this.fn7(var6.field_1352, var7 + this.field5.fn718() * 0.4 + var13 * 0.14, var6.field_1350);
                     var13++;
                     if (var3 == null) {
                        break label167;
                     }

                     if (var3 == null) {
                        break;
                     }
                  }

                  if (var3 != null) {
                     break label167;
                  }
               case 4:
                  this.fn9(var6.field_1352, var7 + this.field5.fn718() * 0.5, var6.field_1350);
                  if (var3 != null) {
                     break label167;
                  }
            }

            this.fn4(var6.field_1352, var7, var6.field_1350);
         }

         if (var3 == null) {
            break;
         }
      }
   }

   private void fn4(double var1, double var3, double var5) {
      byte var8 = 48;
      double var9 = this.field3.fn724();
      double var11 = var3 + this.field4.fn724();
      float var13 = this.field9.fn718();
      byte var14 = (byte)((this.field2.fn98("Solid")) ? 1 : 0);
      Module[] var10000 = Category.fn120();
      float var15 = UtilHelper1.fn20() * this.field6.fn718();
      Module[] var7 = var10000;
      int var16 = this.field11.fn50(0.0F);
      int var17 = 0;

      while (var17 < var8) {
         double var18 = (double)var17 / var8 * Math.PI * 2.0 + var15;
         double var20 = (double)(var17 + 1) / var8 * Math.PI * 2.0 + var15;
         int var36 = var14;
         if (var7 != null) {
            var36 = var14 != 0 ? var16 : this.field11.fn50((float)var17 / var8);
         }

         int var22 = var36;
         int var37 = var14;
         if (var7 != null) {
            var37 = var14 != 0 ? var16 : this.field11.fn50((float)(var17 + 1) / var8);
         }

         int var23 = var37;
         double var24 = var1 + Math.cos(var18) * var9;
         double var26 = var5 + Math.sin(var18) * var9;
         double var28 = var1 + Math.cos(var20) * var9;
         double var30 = var5 + Math.sin(var20) * var9;
         float var32 = 0.85F + 0.15F * (float)Math.cos(var18 - 0.8);
         int var33 = UtilHelper3_2.fn2(UtilHelper3_2.fn3(var22, 0.18F), var13);
         int var34 = UtilHelper3_2.fn2(UtilHelper3_2.fn4(var22, 0.22F * (1.0F - var32) + 0.08F), var13);
         int var35 = UtilHelper3_2.fn2(UtilHelper3_2.fn4(var23, 0.22F * (1.0F - var32) + 0.08F), var13);
         WorldFxRenderer.fn1(var1, var11, var5, var33, var24, var3, var26, var34, var28, var3, var30, var35, var1, var11, var5, var33, false);
         var17++;
         if (var7 == null) {
            break;
         }
      }
   }

   private void fn7(double var1, double var3, double var5) {
      float var8 = this.field3.fn718() * 0.55F;
      Module[] var10000 = Category.fn120();
      int var9 = this.field11.fn50(0.0F);
      Module[] var7 = var10000;
      if (var7 != null) {
         if (this.field8.fn705()) {
            WorldFxRenderer.fn1(
               var1, var3, var5, var8, 0.45F, UtilHelper3_2.fn2(var9, 0.6F * this.field9.fn718()), NetEnum2.field1, UtilHelper1.fn20() * this.field6.fn718()
            );
         }

         WorldFxRenderer.fn1(
            var1,
            var3,
            var5,
            var8,
            0.14F,
            UtilHelper3_2.fn2(UtilHelper3_2.fn1(var9, -1, 0.55F), this.field9.fn718()),
            NetEnum2.field2,
            UtilHelper1.fn20() * this.field6.fn718()
         );
      }
   }

   private void fn8(double var1, double var3, double var5) {
      Module[] var10001 = Category.fn120();
      float var8 = this.field3.fn718() * 0.5F;
      float var9 = this.field9.fn718();
      Module[] var7 = var10001;
      int var10 = this.field11.fn50(0.0F);
      int var11 = UtilHelper3_2.fn1(var10, -1, 0.5F);
      int var12 = fn4(13820, 8734120412192170488L);
      float var13 = UtilHelper1.fn20() * this.field6.fn718();
      WorldFxRenderer.fn1(var1, var3, var5, var8, 0.1F, UtilHelper3_2.fn2(var10, var9), NetEnum2.field2, 0.0F);
      int var14 = 0;

      while (var14 < var12) {
         double var15 = var13 + var14 * Math.PI * 2.0 / var12;
         double var17 = var1 + Math.cos(var15) * var8;
         double var19 = var5 + Math.sin(var15) * var8;
         double var21 = (var14 % 2 == 0 ? 0.28 : 0.16) * this.field3.fn718();
         double var23 = var1 + Math.cos(var15 - 0.18) * var8;
         double var25 = var5 + Math.sin(var15 - 0.18) * var8;
         double var27 = var1 + Math.cos(var15 + 0.18) * var8;
         double var29 = var5 + Math.sin(var15 + 0.18) * var8;
         int var31 = UtilHelper3_2.fn2(var10, var9);
         WorldFxRenderer.fn1(
            var23,
            var3,
            var25,
            var31,
            var27,
            var3,
            var29,
            var31,
            var17,
            var3 + var21,
            var19,
            UtilHelper3_2.fn2(var11, var9),
            var17,
            var3 + var21,
            var19,
            UtilHelper3_2.fn2(var11, var9),
            false
         );
         if (var7 != null) {
            if (var14 % 2 == 0 && this.field8.fn705()) {
               WorldFxRenderer.fn2(NetEnum2.field12, var17, var3 + var21, var19, 0.14F * this.field3.fn718(), 0.0F, UtilHelper3_2.fn2(var11, var9), true);
            }

            var14++;
         }

         if (var7 == null) {
            break;
         }
      }
   }

   private void fn9(double var1, double var3, double var5) {
      Module[] var10000 = Category.fn120();
      float var8 = this.field3.fn718() * 0.6F;
      Module[] var7 = var10000;
      float var9 = this.field9.fn718();
      float var10 = UtilHelper1.fn20() * this.field6.fn718();
      byte var11 = 5;
      int var12 = 0;

      while (var12 < var11) {
         double var13 = var10 + var12 * Math.PI * 2.0 / var11;
         double var15 = var1 + Math.cos(var13) * var8;
         double var17 = var5 + Math.sin(var13) * var8 * 0.4;
         double var19 = var3 + Math.sin(var13) * var8 * 0.35;
         int var21 = this.field11.fn50((float)var12 / var11 * 0.5F);
         if (var7 != null) {
            if (this.field8.fn705()) {
               WorldFxRenderer.fn2(NetEnum2.field1, var15, var19, var17, 0.3F * this.field3.fn718(), 0.0F, UtilHelper3_2.fn2(var21, var9 * 0.5F), true);
            }

            WorldFxRenderer.fn2(
               NetEnum2.field2, var15, var19, var17, 0.13F * this.field3.fn718(), 0.0F, UtilHelper3_2.fn2(UtilHelper3_2.fn1(var21, -1, 0.4F), var9), true
            );
            var12++;
         }

         if (var7 == null) {
            break;
         }
      }
   }

   static {
      label999: {
      long var0 = 2294087071456645552L;
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "¡RòÊÑ?\u007f{\u0094®Öq#Î°@";
      int var5 = "¡RòÊÑ?\u007f{\u0094®Öq#Î°@".length();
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
                     arr2 = new Integer[4];
                     break label999;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label44;
                  }

                  var4 = "\u0010\u0015\u0017\u0018È\u0014èiA3q\u009b\u0005¼òk";
                  var5 = "\u0010\u0015\u0017\u0018È\u0014èiA3q\u009b\u0005¼òk".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21509;
      if (arr2[var3] == null) {
         arr2[var3] = (int)(arr1[var3] ^ var1);
      }

      return arr2[var3];
   }
}
