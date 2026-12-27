package sakura.module;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_638;
import sakura.core.Category;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.math.SakuraBootstrap;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3;
import sakura.util.UtilHelper3_2;
import sakura.util.UtilHelper5;

public class Aurora extends ModuleHelper66 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Colors", "Theme", "Theme", "Classic", "Custom"));
   private final ColorSetting field2 = this.fn1(new ColorSetting("Primary", -5157377, false));
   private final ColorSetting field3 = this.fn1(new ColorSetting("Secondary", -9748993, false));
   private final EventHelper2 field4 = this.fn1(new EventHelper2("Replace Sky", true));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Intensity", 1.0, 0.1, 2.0, 0.05));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Height", 0.9, 0.3, 1.6, 0.05));
   private final NumberSetting field7 = this.fn1(new NumberSetting("Density", 3.0, 1.0, 8.0, 1.0));
   private final NumberSetting field8 = this.fn1(new NumberSetting("Speed", 1.0, 0.0, 4.0, 0.1));
   private final EventHelper2 field9 = this.fn1(new EventHelper2("Night Only", false));
   private final UtilHelper5 field10 = new UtilHelper5(1.0F, 1.5F);

   public Aurora() {
      super("Aurora", "Aurora across the sky using the theme color or rainbow colors", Category.field2, SubCategory.field30);
      this.field2.fn1(() -> this.field1.fn98("Custom"));
      this.field3.fn1(() -> this.field1.fn98("Custom"));
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      int var35 = 0;
      UtilHelper5 var36 = null;
      int var38 = 0;
      Module[] var3 = Category.fn120();
      if (!CustomSky.fn92()) {
         class_638 var10000 = mcObj1.field_1687;
         if (var3 != null) {
            if (mcObj1.field_1687 == null) {
               return;
            }

            var10000 = mcObj1.field_1687;
         }

         label156: {
            label167: {
               long var4 = Math.floorMod(var10000.method_8532(), 24000L);
               long var45;
               var35 = (var45 = var4 - 12600L) == 0L ? 0 : (var45 < 0L ? -1 : 1);
               if (var3 != null) {
                  if (var35 <= 0) {
                     break label167;
                  }

                  long var46;
                  var35 = (var46 = var4 - 23400L) == 0L ? 0 : (var46 < 0L ? -1 : 1);
               }

               if (var3 == null) {
                  break label156;
               }

               if (var35 < 0) {
                  var35 = 1;
                  break label156;
               }
            }

            var35 = 0;
         }

         float var43;
         label145: {
            label144: {
               int var6 = var35;
               var36 = this.field10;
               int var10001 = ((this.field9.fn705()) ? 1 : 0);
               if (var3 != null) {
                  if (var10001 == 0) {
                     break label144;
                  }

                  var10001 = var6;
               }

               if (var10001 == 0) {
                  var43 = 0.0F;
                  break label145;
               }
            }

            var43 = 1.0F;
         }

         float var7 = var36.fn5(var43);
         float var47;
         int var37 = (var47 = var7 - 0.01F) == 0.0F ? 0 : (var47 < 0.0F ? -1 : 1);
         if (var3 != null) {
            if (var37 < 0) {
               return;
            }

            var37 = ((UtilHelper3.fn28()) ? 1 : 0);
         }

         int var8;
         var8 = var37;
         String var11 = this.field1.fn724();
         byte var12 = -1;
         var38 = (byte)((byte)(var11.hashCode()));
         label122:
         if (var3 != null) {
            switch (var38) {
               case -1776693134:
                  var38 = (byte)((var11.equals("Classic")) ? 1 : 0);
                  if (var3 == null) {
                     break label122;
                  }

                  if (var38 == 0) {
                     break;
                  }

                  var12 = 0;
                  if (var3 != null) {
                     break;
                  }
               case 2029746065:
                  var38 = (byte)((var11.equals("Custom")) ? 1 : 0);
                  if (var3 == null) {
                     break label122;
                  }

                  if (var38 != 0) {
                     var12 = 1;
                  }
            }

            var38 = var12;
         }

         int var9;
         int var10;
         label116: {
            if (var3 != null) {
               switch (var38) {
                  case 0:
                     var9 = -11665504;
                     var10 = -5216513;
                     if (var3 != null) {
                        break label116;
                     }
                  case 1:
                     var9 = this.field2.fn722();
                     var10 = this.field3.fn722();
                     if (var3 != null) {
                        break label116;
                     }
                  default:
                     var38 = (byte)((byte)(SakuraBootstrap.fn625().fn648()));
               }
            }

            var9 = var38;
            var10 = SakuraBootstrap.fn625().fn649();
         }

         int var39 = var8;
         if (var3 != null) {
            if (var8 != 0) {
               var9 = UtilHelper3.fn4(0.0F);
               var10 = UtilHelper3.fn4(0.5F);
            }

            var9 = fn18(var9);
            var39 = fn18(var10);
         }

         var10 = var39;
         float var28 = mcObj1.field_1773.method_32796();
         float var29 = Math.min(260.0F, var28 * 0.75F);
         float var13 = UtilHelper1.fn20() * this.field8.fn718();
         float var14 = var29 * 0.035F;
         float var15 = var29 * this.field6.fn718();
         byte var40 = (byte)((this.field4.fn705()) ? 1 : 0);
         if (var3 != null) {
            if (var40 != 0) {
               int var16 = UtilHelper3_2.fn3(UtilHelper3_2.fn1(-16579830, UtilHelper3_2.fn4(var9, 0.85F), 0.25F), Math.round(245.0F * var7));
               int var17 = UtilHelper3_2.fn3(328716, Math.round(250.0F * var7));
               WorldFxRenderer.fn1(var29 + 8.0F, -var29 * 0.25F, var15 + 10.0F, var16, var17);
            }

            var40 = 96;
         }

         byte var30 = var40;
         int[] var31 = new int[var30 + 1];
         int[] var18 = new int[var30 + 1];
         float var19 = Math.min(1.0F, this.field5.fn718()) * var7;
         int var20 = 0;

         while (var20 <= var30) {
            double var21 = (double)var20 / var30 * Math.PI * 2.0;
            float var23 = 0.8F + 0.2F * (float)Math.sin(var21 * 5.0 - var13 * 0.6);
            if (var3 == null) {
               return;
            }

            int var24;
            int var25;
            label105: {
               label104: {
                  int var41 = var8;
                  if (var3 != null) {
                     if (var8 == 0) {
                        break label104;
                     }

                     var41 = var20;
                  }

                  float var26 = (float)var41 / var30 * 2.0F;
                  var24 = fn18(UtilHelper3.fn2(var26, 255));
                  var25 = fn18(UtilHelper3.fn2(var26 + 0.28F, 255));
                  if (var3 != null) {
                     break label105;
                  }
               }

               float var34 = (float)(0.5 + 0.5 * Math.sin(var21 * 2.0 + var13 * 0.15));
               var24 = UtilHelper3_2.fn1(var9, var10, var34 * 0.6F);
               var25 = UtilHelper3_2.fn1(var24, var10, 0.5F);
            }

            var31[var20] = UtilHelper3_2.fn3(UtilHelper3_2.fn3(var24, 0.12F), Math.round(255.0F * var19 * var23));
            var18[var20] = UtilHelper3_2.fn3(var25, Math.round(235.0F * var19 * var23));
            var20++;
            if (var3 == null) {
               break;
            }
         }

         float var32 = this.field7.fn718();
         WorldFxRenderer.fn1(var29, var14, var15, var30, var32, var13 * 0.004F, 0.02F, var31, var18, var13);
         float var42 = this.field5.fn718();
         var43 = 1.0F;
         if (var3 != null) {
            if (!(var42 > 1.0F)) {
               return;
            }

            var42 = this.field5.fn718();
            var43 = 1.0F;
         }

         float var33 = var42 - var43;
         int var22 = 0;

         while (var22 <= var30) {
            var31[var22] = UtilHelper3_2.fn2(var31[var22], var33);
            var18[var22] = UtilHelper3_2.fn2(var18[var22], var33);
            var22++;
            if (var3 == null) {
               return;
            }

            if (var3 == null) {
               break;
            }
         }

         WorldFxRenderer.fn1(var29 - 2.0F, var14, var15, var30, var32 * 1.37F, 0.37F - var13 * 0.003F, 0.03F, var31, var18, var13 * 1.3F);
      }
   }

   private static int fn18(int var0) {
      float[] var2;
      float var5;
      label14: {
         Module[] var10000 = Category.fn120();
         var2 = UtilHelper3_2.fn15(var0);
         Module[] var1 = var10000;
         var5 = var2[1];
         float var10001 = 0.08F;
         if (var1 != null) {
            if (var5 < 0.08F) {
               var5 = var2[1];
               break label14;
            }

            var5 = 0.78F;
            var10001 = Math.min(1.0F, var2[1] * 1.6F);
         }

         var5 = Math.max(var5, var10001);
      }

      float var3 = var5;
      return UtilHelper3_2.fn1(var2[0], var3, 1.0F, 255);
   }
}
