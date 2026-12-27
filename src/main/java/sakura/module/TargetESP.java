package sakura.module;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import sakura.core.Category;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.EventHelper4;
import sakura.event.NumberSetting;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper2;
import sakura.util.UtilHelper3_2;
import sakura.util.UtilHelper5;

public class TargetESP extends ModuleHelper16 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Mode", "Circle", "Ghosts", "Souls", "Circle", "Marker"));
   private final EventHelper2 field2 = this.fn1(new EventHelper2("On Look", true));
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Players Only", false));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Timeout", 3.5, 1.0, 10.0, 0.5, "s"));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Range", 48.0, 8.0, 96.0, 1.0));
   private final EventHelper4 field6 = this.fn1(new EventHelper4("Ghosts"));
   private final EventHelper3 field7 = this.field6
      .fn8(new EventHelper3("Ghost Mode", "Triple Helix", "Orbit", "Double Helix", "Triple Helix", "Spiral", "Chaos"));
   private final NumberSetting field8 = this.field6.fn8(new NumberSetting("Count", 3.0, 1.0, 8.0, 1.0));
   private final NumberSetting field9 = this.field6.fn8(new NumberSetting("Length", 22.0, 4.0, 48.0, 1.0));
   private final NumberSetting field10 = this.field6.fn8(new NumberSetting("Speed", 22.0, 2.0, 60.0, 1.0));
   private final NumberSetting field11 = this.field6.fn8(new NumberSetting("Size", 0.3, 0.1, 1.2, 0.05));
   private final NumberSetting field12 = this.field6.fn8(new NumberSetting("Radius", 0.9, 0.3, 2.0, 0.05));
   private final EventHelper4 field13 = this.fn1(new EventHelper4("Circle"));
   private final NumberSetting field14 = this.field13.fn8(new NumberSetting("Ring radius", 0.8, 0.2, 3.0, 0.05));
   private final NumberSetting field15 = this.field13.fn8(new NumberSetting("Thickness", 0.025, 0.005, 0.12, 0.005));
   private final NumberSetting field16 = this.field13.fn8(new NumberSetting("Circle Speed", 1.0, 0.2, 3.0, 0.1));
   private final NumberSetting field17 = this.field13.fn8(new NumberSetting("Band Height", 0.45, 0.1, 1.2, 0.05));
   private final EventHelper4 field18 = this.fn1(new EventHelper4("Marker"));
   private final EventHelper3 field19 = this.field18.fn8(new EventHelper3("Sprite", "Crystal", "Crystal", "Star", "Heart", "Sparkle", "Moon", "Ghost"));
   private final NumberSetting field20 = this.field18.fn8(new NumberSetting("Marker Size", 0.8, 0.2, 2.0, 0.05));
   private final NumberSetting field21 = this.field18.fn8(new NumberSetting("Spin", 1.0, 0.0, 5.0, 0.1));
   private final ColorSetting field22 = this.fn1(new ColorSetting("Color", -4608513, true));
   private final EventHelper2 field23 = this.fn1(new EventHelper2("Hurt Flash", true));
   private final UtilHelper5 field24 = new UtilHelper5(0.0F, 8.0F);
   private class_1309 mcObj1;

   @Override
   public void fn76() {
      this.mcObj1 = null;
      this.field24.fn6(0.0F);
   }

   public TargetESP() {
      super("Target ESP", "Animated target ring, ghosts and markers", Category.field1, SubCategory.field6);
      this.field6.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field1.fn98("Ghosts");
         if (var1 != null) {
            if (!var10000) {
               var10000 = this.field1.fn98("Souls");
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
      this.field13.fn1(() -> this.field1.fn98("Circle"));
      this.field18.fn1(() -> this.field1.fn98("Marker"));
   }

   @Override
   public String fn84() {
      return this.field1.fn724();
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      boolean var15 = false;
      class_1309 var14 = null;
      float var16 = 0.0F;
      int var17 = 0;
      Module[] var10000 = Category.fn120();
      class_1309 var4 = UtilHelper2.fn1(this.field2.fn705(), (long)(this.field4.fn718() * 1000.0F), this.field3.fn705(), this.field5.fn718());
      Module[] var3 = var10000;
      if (var4 != null) {
         this.mcObj1 = var4;
      }

      float var5 = this.field24.fn5(var4 != null ? 1.0F : 0.0F);
      if (this.mcObj1 != null) {
         label100: {
            float var18;
            int var13 = (var18 = var5 - 0.01F) == 0.0F ? 0 : (var18 < 0.0F ? -1 : 1);
            if (var3 != null) {
               if (var13 < 0) {
                  return;
               }

               var14 = this.mcObj1;
               if (var3 == null) {
                  break label100;
               }

               var13 = ((this.mcObj1.method_31481()) ? 1 : 0);
            }

            if (var13 != 0) {
               return;
            }

            var14 = this.mcObj1;
         }

         class_243 var6;
         float var7;
         float var8;
         int var15_i;
         label80: {
            label79: {
               label102: {
                  var6 = var14.method_30950(var2);
                  var7 = this.mcObj1.method_17681();
                  var8 = this.mcObj1.method_17682();
                  var15_i = this.field23.fn705() ? 1 : 0;
                  if (var3 != null) {
                     if (var15_i == 0) {
                        break label102;
                     }

                     var15_i = this.mcObj1.field_6235;
                  }

                  if (var3 == null) {
                     break label79;
                  }

                  if (var15_i > 0) {
                     var15_i = this.mcObj1.field_6235;
                     break label79;
                  }
               }

               var16 = 0.0F;
               break label80;
            }

            var16 = var15_i / 10.0F;
         }

         float var9;
         float var10;
         var9 = var16;
         var10 = UtilHelper1.fn20();
         String var11 = this.field1.fn724();
         byte var12 = -1;
         var17 = (byte)((byte)(var11.hashCode()));
         label54:
         if (var3 != null) {
            switch (var17) {
               case 80074944:
                  var17 = (byte)((var11.equals("Souls")) ? 1 : 0);
                  if (var3 == null) {
                     break label54;
                  }

                  if (var17 == 0) {
                     break;
                  }

                  var12 = 0;
                  if (var3 != null) {
                     break;
                  }
               case 2018617584:
                  var17 = (byte)((var11.equals("Circle")) ? 1 : 0);
                  if (var3 == null) {
                     break label54;
                  }

                  if (var17 == 0) {
                     break;
                  }

                  var12 = 1;
                  if (var3 != null) {
                     break;
                  }
               case -1997438886:
                  var17 = (byte)((var11.equals("Marker")) ? 1 : 0);
                  if (var3 == null) {
                     break label54;
                  }

                  if (var17 != 0) {
                     var12 = 2;
                  }
            }

            var17 = var12;
         }

         switch (var17) {
            case 0:
               this.fn2(var6, var7, var8, var5, var9, var10);
               if (var3 != null) {
                  break;
               }
            case 1:
               this.fn3(var6, var7, var8, var5, var9, var10);
               if (var3 != null) {
                  break;
               }
            case 2:
               this.fn1(var6, var8, var5, var9, var10);
               if (var3 != null) {
                  break;
               }
            default:
               this.fn1(var6, var7, var8, var5, var9, var10);
         }
      }
   }

   private int fn2(float var1, float var2, float var3) {
      Module[] var10000 = Category.fn120();
      int var5 = this.field22.fn50(var1);
      Module[] var4 = var10000;
      float var7;
      int var6 = (var7 = var3 - 0.0F) == 0.0F ? 0 : (var7 < 0.0F ? -1 : 1);
      if (var4 != null) {
         if (var6 > 0) {
            var5 = UtilHelper3_2.fn1(var5, -46502, var3 * 0.8F);
         }

         var6 = UtilHelper3_2.fn2(var5, var2);
      }

      return var6;
   }

   private double[] fn1(int var1, int var2, double var3, float var5, float var6, float var7) {
      Module[] var8;
      double var9;
      double var11;
      int var32;
      var9 = this.field12.fn724() * Math.max(0.6, var5 * 1.1);
      var11 = (double)var1 / var2 * Math.PI * 2.0;
      Module[] var10000 = Category.fn120();
      String var13 = this.field7.fn724();
      var8 = var10000;
      int var14 = -1;
      var32 = var13.hashCode();
      label56:
      if (var8 != null) {
         switch (var32) {
            case 76451882:
               var32 = ((var13.equals("Orbit")) ? 1 : 0);
               if (var8 == null) {
                  break label56;
               }

               if (var32 == 0) {
                  break;
               }

               var14 = 0;
               if (var8 != null) {
                  break;
               }
            case -290313361:
               var32 = ((var13.equals("Double Helix")) ? 1 : 0);
               if (var8 == null) {
                  break label56;
               }

               if (var32 == 0) {
                  break;
               }

               var14 = 1;
               if (var8 != null) {
                  break;
               }
            case -1812072687:
               var32 = ((var13.equals("Spiral")) ? 1 : 0);
               if (var8 == null) {
                  break label56;
               }

               if (var32 == 0) {
                  break;
               }

               var14 = 2;
               if (var8 != null) {
                  break;
               }
            case 65070944:
               var32 = ((var13.equals("Chaos")) ? 1 : 0);
               if (var8 == null) {
                  break label56;
               }

               if (var32 != 0) {
                  var14 = 3;
               }
         }

         var32 = var14;
      }

      if (var8 != null) {
         switch (var32) {
            case 0:
               var32 = 3;
               break;
            case 1:
               double var30 = (0.5 + 0.5 * Math.sin(var3 * 0.35 + var1 * Math.PI)) * var6 - var6 * 0.5;
               return new double[]{Math.cos(var3 + var11) * var9, var30, Math.sin(var3 + var11) * var9};
            case 2:
               double var29 = ((var3 * 0.08 + (double)var1 / var2) % 1.0 + 1.0) % 1.0;
               return new double[]{Math.cos(var3 * 1.4 + var11) * var9, var29 * var6 * 1.15 - var6 * 0.55, Math.sin(var3 * 1.4 + var11) * var9};
            case 3:
               return new double[]{
                  Math.sin(var3 * 1.3 + var1 * 2.1) * var9, Math.sin(var3 * 0.9 + var1 * 1.7) * var6 * 0.45, Math.cos(var3 * 1.1 + var1 * 1.3) * var9
               };
            default:
               double var15 = var11 + var7 * 0.15;
               double var17 = Math.toRadians(55.0);
               double var19 = Math.cos(var3) * var9;
               double var21 = Math.sin(var3) * var9;
               double var23 = var21 * Math.sin(var17);
               var21 *= Math.cos(var17);
               double var25 = var19 * Math.cos(var15) - var21 * Math.sin(var15);
               double var27 = var19 * Math.sin(var15) + var21 * Math.cos(var15);
               return new double[]{var25, var23 * (var6 / 1.8), var27};
         }
      }

      double[] var33 = new double[var32];
      var33[0] = Math.cos(var3 + var11) * var9;
      var33[1] = Math.sin(var3 * 0.7 + var1 * 1.3) * var6 * 0.3;
      var33[2] = Math.sin(var3 + var11) * var9;
      return var33;
   }

   private void fn1(class_243 var1, float var2, float var3, float var4, float var5, float var6) {
      int var8 = this.field8.fn719();
      int var9 = Math.max(4, this.field9.fn719() * 2);
      double var10 = this.field10.fn724() * 0.2;
      double var12 = 0.03;
      float var14 = this.field11.fn718();
      double var15 = var1.field_1351 + var3 * 0.55;
      Module[] var10000 = Category.fn120();
      double[] var17 = new double[var9];
      Module[] var7 = var10000;
      double[] var18 = new double[var9];
      double[] var19 = new double[var9];
      float[] var20 = new float[var9];
      float[] var21 = new float[var9];
      int[] var22 = new int[var9];
      int[] var23 = new int[var9];
      int var24 = 0;

      while (var24 < var8) {
         double var34;
         double var35;
         label35: {
            var34 = var6 * var10;
            int var10001 = ((this.field7.fn98("Triple Helix")) ? 1 : 0);
            if (var7 != null) {
               if (var10001 == 0) {
                  var35 = 0.0;
                  break label35;
               }

               var10001 = var24;
            }

            var35 = var10001 * 1.9;
         }

         double var25 = var34 + var35;
         int var27 = 0;

         while (true) {
            if (var27 < var9) {
               int var28 = var9 - 1 - var27;
               float var29 = 1.0F - (float)var28 / var9;
               double[] var30 = this.fn1(var24, var8, var25 - var28 * var12, var2, var3, var6);
               var17[var27] = var1.field_1352 + var30[0];
               var18[var27] = var15 + var30[1];
               var19[var27] = var1.field_1350 + var30[2];
               float var31 = (float)Math.pow(var29, 0.85);
               int var32 = this.fn2(var24 * 0.25F + var28 * 0.01F, 1.0F, var5);
               var20[var27] = var14 * 2.4F * (0.15F + 0.85F * var31);
               var21[var27] = var14 * 0.9F * (0.1F + 0.9F * var31);
               var22[var27] = UtilHelper3_2.fn2(var32, var4 * 0.8F * var29);
               var23[var27] = UtilHelper3_2.fn2(UtilHelper3_2.fn1(var32, -1, 0.6F), var4 * var29);
               var27++;
               if (var7 == null) {
                  break;
               }

               if (var7 != null) {
                  continue;
               }
            }

            WorldFxRenderer.fn1(var17, var18, var19, var9, var20, var22, NetEnum2.field1);
            WorldFxRenderer.fn1(var17, var18, var19, var9, var21, var23, NetEnum2.field2);
            var27 = this.fn2(var24 * 0.25F, 1.0F, var5);
            WorldFxRenderer.fn2(
               NetEnum2.field1, var17[var9 - 1], var18[var9 - 1], var19[var9 - 1], var14 * 3.2F, 0.0F, UtilHelper3_2.fn2(var27, var4 * 0.75F), true
            );
            WorldFxRenderer.fn2(
               NetEnum2.field2,
               var17[var9 - 1],
               var18[var9 - 1],
               var19[var9 - 1],
               var14 * 1.3F,
               0.0F,
               UtilHelper3_2.fn2(UtilHelper3_2.fn1(var27, -1, 0.7F), var4),
               true
            );
            var24++;
            break;
         }

         if (var7 == null) {
            break;
         }
      }
   }

   private void fn2(class_243 var1, float var2, float var3, float var4, float var5, float var6) {
      Module[] var10000 = Category.fn120();
      int var8 = this.field8.fn719();
      Module[] var7 = var10000;
      double var9 = this.field12.fn724() * Math.max(0.7, var2 * 1.2);
      float var11 = this.field11.fn718() * 1.1F;
      double var12 = this.field10.fn724() * 0.05;
      int var14 = 0;

      while (var14 < var8) {
         double var15 = var6 * var12 + (double)var14 / var8 * Math.PI * 2.0;
         int var17 = 6;

         while (true) {
            if (var17 >= 1) {
               double var18 = var15 - var17 * 0.09;
               double var20 = var1.field_1351 + var3 * 0.6 + Math.sin(var18 * 2.3 + var14) * var3 * 0.25;
               WorldFxRenderer.fn2(
                  NetEnum2.field1,
                  var1.field_1352 + Math.cos(var18) * var9,
                  var20,
                  var1.field_1350 + Math.sin(var18) * var9,
                  var11 * (1.0F - var17 / 8.0F) * 0.8F,
                  0.0F,
                  this.fn2(var14 * 0.3F, var4 * (1.0F - var17 / 7.0F) * 0.45F, var5),
                  true
               );
               var17--;
               if (var7 == null) {
                  break;
               }

               if (var7 != null) {
                  continue;
               }
            }

            double var22 = var1.field_1351 + var3 * 0.6 + Math.sin(var15 * 2.3 + var14) * var3 * 0.25;
            float var19 = (float)Math.sin(var6 * 3.0F + var14) * 0.15F;
            int var23 = UtilHelper3_2.fn1(this.fn2(var14 * 0.3F, var4, var5), UtilHelper3_2.fn2(-1, var4), 0.45F);
            WorldFxRenderer.fn2(
               NetEnum2.field11, var1.field_1352 + Math.cos(var15) * var9, var22, var1.field_1350 + Math.sin(var15) * var9, var11, var19, var23, true
            );
            var14++;
            if (var7 == null) {
               return;
            }
            break;
         }
      }
   }

   private void fn3(class_243 var1, float var2, float var3, float var4, float var5, float var6) {
      double var8 = this.field14.fn718();
      double var10 = var6 * this.field16.fn724() * 2.0;
      double var12 = 0.5 - 0.5 * Math.cos(var10);
      Module[] var10000 = Category.fn120();
      double var14 = var1.field_1351 + var12 * var3;
      double var16 = -Math.tanh(Math.sin(var10) * 4.0);
      double var18 = this.field17.fn724() * (0.35 + 0.65 * Math.abs(Math.sin(var10)));
      byte var20 = 64;
      Module[] var7 = var10000;
      int var21 = 0;

      while (var21 < var20) {
         double var22 = (double)var21 / var20 * Math.PI * 2.0;
         double var24 = (double)(var21 + 1) / var20 * Math.PI * 2.0;
         double var26 = var1.field_1352 + Math.cos(var22) * var8;
         double var28 = var1.field_1350 + Math.sin(var22) * var8;
         double var30 = var1.field_1352 + Math.cos(var24) * var8;
         double var32 = var1.field_1350 + Math.sin(var24) * var8;
         int var34 = this.fn2((float)var21 / var20, var4 * 0.85F, var5);
         int var35 = this.fn2((float)(var21 + 1) / var20, var4 * 0.85F, var5);
         int var36 = UtilHelper3_2.fn3(var34, 0);
         int var37 = UtilHelper3_2.fn3(var35, 0);
         WorldFxRenderer.fn1(var26, var14, var28, var30, var14, var32, this.field15.fn718(), var34);
         int var38 = 1;

         while (true) {
            if (var38 <= 6) {
               double var39 = var14 + var18 * var16 * var38 / 6.0;
               WorldFxRenderer.fn1(var26, var39, var28, var30, var39, var32, (float)(var18 / 10.0), UtilHelper3_2.fn2(var35, (7 - var38) * 0.035F));
               var38++;
               if (var7 == null) {
                  break;
               }

               if (var7 != null) {
                  continue;
               }
            }

            var21++;
            break;
         }

         if (var7 == null) {
            break;
         }
      }
   }

   private void fn1(class_243 var1, float var2, float var3, float var4, float var5) {
      int var14;
      Module[] var10000 = Category.fn120();
      String var8 = this.field19.fn724();
      Module[] var6 = var10000;
      byte var9 = -1;
      var14 = var8.hashCode();
      label60:
      if (var6 != null) {
         switch (var14) {
            case 2587250:
               var14 = ((var8.equals("Star")) ? 1 : 0);
               if (var6 == null) {
                  break label60;
               }

               if (var14 == 0) {
                  break;
               }

               var9 = 0;
               if (var6 != null) {
                  break;
               }
            case 69599270:
               var14 = ((var8.equals("Heart")) ? 1 : 0);
               if (var6 == null) {
                  break label60;
               }

               if (var14 == 0) {
                  break;
               }

               var9 = 1;
               if (var6 != null) {
                  break;
               }
            case -347056906:
               var14 = ((var8.equals("Sparkle")) ? 1 : 0);
               if (var6 == null) {
                  break label60;
               }

               if (var14 == 0) {
                  break;
               }

               var9 = 2;
               if (var6 != null) {
                  break;
               }
            case 2404129:
               var14 = ((var8.equals("Moon")) ? 1 : 0);
               if (var6 == null) {
                  break label60;
               }

               if (var14 == 0) {
                  break;
               }

               var9 = 3;
               if (var6 != null) {
                  break;
               }
            case 68778607:
               var14 = ((var8.equals("Ghost")) ? 1 : 0);
               if (var6 == null) {
                  break label60;
               }

               if (var14 != 0) {
                  var9 = 4;
               }
         }

         var14 = var9;
      }
      NetEnum2 var7 = switch (var14) {
         case 0 -> NetEnum2.field3;
         case 1 -> NetEnum2.field4;
         case 2 -> NetEnum2.field12;
         case 3 -> NetEnum2.field5;
         case 4 -> NetEnum2.field11;
         default -> NetEnum2.field14;
      };
      float var12 = this.field20.fn718() * (1.0F + var4 * 0.35F);
      double var13 = var1.field_1351 + var2 * 0.5;
      float var11 = var5 * this.field21.fn718() * 1.5F;
      WorldFxRenderer.fn2(NetEnum2.field1, var1.field_1352, var13, var1.field_1350, var12 * 2.2F, 0.0F, this.fn2(0.5F, var3 * 0.45F, var4), true);
      WorldFxRenderer.fn2(var7, var1.field_1352, var13, var1.field_1350, var12, var11, this.fn2(0.0F, var3, var4), true);
   }
}
