package sakura.module;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_243;
import net.minecraft.class_638;
import sakura.core.Category;
import sakura.core.CoreHelper59;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.math.SakuraBootstrap;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3;
import sakura.util.UtilHelper3_2;
import sakura.util.UtilHelper5;

public class Constellations extends ModuleHelper56 {
   private static final double[][][] arr1 = new double[][][]{
      {{-0.9, -0.3}, {-0.3, 0.4}, {0.3, -0.2}, {0.9, 0.5}},
      {{-0.8, -0.5}, {-0.4, 0.3}, {0.0, -0.4}, {0.4, 0.3}, {0.8, -0.5}},
      {{0.0, 0.8}, {-0.7, 0.2}, {-0.4, -0.7}, {0.4, -0.7}, {0.7, 0.2}},
      {{-0.6, 0.1}, {0.0, 0.7}, {0.6, 0.1}, {0.35, -0.6}, {-0.35, -0.6}},
      {{-0.8, 0.0}, {-0.2, 0.5}, {0.2, -0.1}, {0.6, 0.6}, {0.9, -0.4}},
      {{-0.7, -0.6}, {-0.7, 0.6}, {0.1, 0.2}, {0.7, 0.6}, {0.7, -0.6}},
      {{-0.5, 0.7}, {0.0, 0.0}, {0.5, 0.7}, {0.0, -0.8}}
   };
   private static final int[][][] arr2 = new int[][][]{
      {{0, 1}, {1, 2}, {2, 3}},
      {{0, 1}, {1, 2}, {2, 3}, {3, 4}},
      {{0, 1}, {1, 2}, {2, 3}, {3, 4}, {4, 0}},
      {{0, 1}, {1, 2}, {2, 3}, {3, 4}, {4, 0}},
      {{0, 1}, {1, 2}, {2, 3}, {3, 4}},
      {{0, 1}, {1, 2}, {2, 3}, {3, 4}},
      {{0, 1}, {2, 1}, {1, 3}}
   };
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Colors", "Starlight", "Starlight", "Theme", "Custom", "Rainbow"));
   private final ColorSetting field2 = this.fn1(new ColorSetting("Color", -4204289, false));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Constellations", 8.0, 1.0, 20.0, 1.0));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Size", 1.3, 0.4, 2.5, 0.05, "x"));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Star Size", 1.3, 0.3, 3.0, 0.05, "x"));
   private final EventHelper2 field6 = this.fn1(new EventHelper2("Connect Lines", true));
   private final NumberSetting field7 = this.fn1(new NumberSetting("Line Opacity", 0.55, 0.05, 1.0, 0.05));
   private final EventHelper2 field8 = this.fn1(new EventHelper2("Twinkle", true));
   private final EventHelper2 field9 = this.fn1(new EventHelper2("Background Stars", true));
   private final NumberSetting field10 = this.fn1(new NumberSetting("Background Count", 400.0, 50.0, 1500.0, 50.0));
   private final EventHelper2 field11 = this.fn1(new EventHelper2("Rotate", true));
   private final NumberSetting field12 = this.fn1(new NumberSetting("Brightness", 1.0, 0.2, 1.5, 0.05));
   private final EventHelper2 field13 = this.fn1(new EventHelper2("Shooting Stars", true));
   private final NumberSetting field14 = this.fn1(new NumberSetting("Shooting Rate", 12.0, 1.0, 60.0, 1.0));
   private final EventHelper3 field15 = this.fn1(new EventHelper3("Visibility", "Night Only", "Always", "Night Only"));
   private float[] arr3;
   private float[] arr4;
   private float[] arr5;
   private float[] arr6;
   private float[] arr7;
   private int[] arr8;
   private int intVal1 = -1;
   private float[] arr9;
   private float[] arr10;
   private int intVal2 = -1;
   private final List<CoreHelper59> list1 = new ArrayList<>();
   private final Random field16 = new Random();
   private double doubleVal1;
   private final UtilHelper5 field17 = new UtilHelper5(0.0F, 1.5F);

   public Constellations() {
      super("Constellations", "Constellations and shooting stars in the night sky", Category.field2, SubCategory.field8);
      this.field2.fn1(() -> this.field1.fn98("Custom"));
      this.field10.fn1(this.field9::fn705);
      this.field7.fn1(this.field6::fn705);
      this.field14.fn1(this.field13::fn705);
   }

   @Override
   public void fn76() {
      this.list1.clear();
   }

   private void fn17(int var1) {
      Random var3 = new Random(12648430L);
      this.arr3 = new float[var1];
      this.arr4 = new float[var1];
      Module[] var10000 = Category.fn120();
      this.arr5 = new float[var1];
      Module[] var2 = var10000;
      this.arr6 = new float[var1];
      this.arr7 = new float[var1];
      this.arr8 = new int[var1];
      int var4 = 0;

      while (true) {
         if (var4 < var1) {
            double var5 = 0.2 + var3.nextDouble() * 0.75;
            double var7 = Math.sqrt(1.0 - var5 * var5);
            double var9 = var3.nextDouble() * Math.PI * 2.0;
            this.arr3[var4] = (float)(Math.cos(var9) * var7);
            this.arr4[var4] = (float)var5;
            this.arr5[var4] = (float)(Math.sin(var9) * var7);
            this.arr6[var4] = var3.nextFloat() * 6.28F;
            this.arr7[var4] = 0.7F + var3.nextFloat() * 0.6F;
            this.arr8[var4] = var3.nextInt(arr1.length);
            var4++;
            if (var2 == null) {
               break;
            }

            if (var2 != null) {
               continue;
            }
         }

         this.intVal1 = var1;
         break;
      }
   }

   private void fn23(int var1) {
      Module[] var10000 = Category.fn120();
      Random var3 = new Random(388818L);
      this.arr9 = new float[var1 * 3];
      this.arr10 = new float[var1];
      Module[] var2 = var10000;
      int var4 = 0;

      while (true) {
         if (var4 < var1) {
            double var5 = var3.nextDouble() * 2.0 - 1.0;
            double var7 = Math.sqrt(1.0 - var5 * var5);
            double var9 = var3.nextDouble() * Math.PI * 2.0;
            this.arr9[var4 * 3] = (float)(Math.cos(var9) * var7);
            this.arr9[var4 * 3 + 1] = (float)var5;
            this.arr9[var4 * 3 + 2] = (float)(Math.sin(var9) * var7);
            this.arr10[var4] = var3.nextFloat() * 6.28F;
            var4++;
            if (var2 == null) {
               break;
            }

            if (var2 != null) {
               continue;
            }
         }

         this.intVal2 = var1;
         break;
      }
   }

   private int fn19(float var1) {
      Module[] var2;
      int var10000;
      var2 = Category.fn120();
      var10000 = ((UtilHelper3.fn28()) ? 1 : 0);
      label60:
      if (var2 != null) {
         if (var10000 == 0) {
            var10000 = ((this.field1.fn98("Rainbow")) ? 1 : 0);
            if (var2 == null) {
               break label60;
            }

            if (var10000 == 0) {
               String var3 = this.field1.fn724();
               byte var4 = -1;
               var10000 = var3.hashCode();
               label52:
               if (var2 != null) {
                  switch (var10000) {
                     case 80774569:
                        var10000 = ((var3.equals("Theme")) ? 1 : 0);
                        if (var2 == null) {
                           break label52;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var4 = 0;
                        if (var2 != null) {
                           break;
                        }
                     case 2029746065:
                        var10000 = ((var3.equals("Custom")) ? 1 : 0);
                        if (var2 == null) {
                           break label52;
                        }

                        if (var10000 != 0) {
                           var4 = 1;
                        }
                  }

                  var10000 = var4;
               }

               if (var2 != null) {
                  switch (var10000) {
                     case 0:
                        return UtilHelper3_2.fn1(SakuraBootstrap.fn625().fn648(), SakuraBootstrap.fn625().fn649(), var1);
                     case 1:
                        return this.field2.fn722();
                     default:
                        var10000 = -1379585;
                  }
               }

               return UtilHelper3_2.fn1(var10000, -6504193, var1);
            }
         }

         var10000 = ((UtilHelper3.fn28()) ? 1 : 0);
      }

      if (var2 != null) {
         var10000 = var10000 != 0 ? UtilHelper3.fn4(var1) : UtilHelper3_2.fn1((var1 + UtilHelper1.fn20() * 0.05F) % 1.0F, 0.6F, 1.0F, 255);
      }

      return var10000;
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      int var34 = 0;
      UtilHelper5 var35 = null;
      float var38 = 0.0F;
      float var39 = 0.0F;
      Module[] var3 = Category.fn120();
      class_638 var10000 = mcObj1.field_1687;
      if (var3 != null) {
         if (mcObj1.field_1687 == null) {
            return;
         }

         var10000 = mcObj1.field_1687;
      }

      long var4;
      label138: {
         label147: {
            var4 = Math.floorMod(var10000.method_8532(), 24000L);
            long var41;
            var34 = (var41 = var4 - 12600L) == 0L ? 0 : (var41 < 0L ? -1 : 1);
            if (var3 != null) {
               if (var34 <= 0) {
                  break label147;
               }

               long var42;
               var34 = (var42 = var4 - 23400L) == 0L ? 0 : (var42 < 0L ? -1 : 1);
            }

            if (var3 == null) {
               break label138;
            }

            if (var34 < 0) {
               var34 = 1;
               break label138;
            }
         }

         var34 = 0;
      }

      float var40;
      label127: {
         label126: {
            int var6 = var34;
            var35 = this.field17;
            int var10001 = ((this.field15.fn98("Always")) ? 1 : 0);
            if (var3 != null) {
               if (var10001 != 0) {
                  break label126;
               }

               var10001 = var6;
            }

            if (var10001 == 0) {
               var40 = 0.0F;
               break label127;
            }
         }

         var40 = 1.0F;
      }

      float var7 = var35.fn5(var40);
      float var36 = var7;
      if (var3 != null) {
         if (var7 < 0.01F) {
            return;
         }

         var36 = mcObj1.field_1773.method_32796();
      }

      double var9;
      class_243 var11;
      float var12;
      float var15;
      float var16;
      float var17;
      int var18;
      label112: {
         float var8 = var36;
         var9 = Math.min(var8 * 0.9, 240.0);
         var11 = WorldFxRenderer.fn657();
         var12 = UtilHelper1.fn20();
         double var13 = this.field11.fn705() ? var4 / 24000.0 * Math.PI * 2.0 : 0.5;
         var15 = (float)Math.cos(var13);
         var16 = (float)Math.sin(var13);
         var17 = this.field12.fn718() * var7;
         int var37 = ((this.field9.fn705()) ? 1 : 0);
         if (var3 != null) {
            if (var37 != 0) {
               var18 = this.field10.fn719();
               if (var18 != this.intVal2) {
                  this.fn23(var18);
               }

               float var19 = (float)var9 * 0.009F * this.field5.fn718();
               int var20 = 0;

               while (var20 < var18) {
                  float var21 = this.arr9[var20 * 3];
                  float var22 = this.arr9[var20 * 3 + 1];
                  float var23 = this.arr9[var20 * 3 + 2];
                  float var24 = var22 * var15 - var23 * var16;
                  float var25 = var22 * var16 + var23 * var15;
                  if (var3 != null) {
                     float var43;
                     var38 = (var43 = var24 - 0.0F) == 0.0F ? 0 : (var43 < 0.0F ? -1 : 1);
                     if (var3 == null) {
                        break label112;
                     }

                     if (var38 >= 0) {
                        float var26 = this.field8.fn705() ? 0.5F + 0.5F * (float)Math.sin(var12 * 2.0F + this.arr10[var20]) : 1.0F;
                        WorldFxRenderer.fn2(
                           NetEnum2.field2,
                           var11.field_1352 + var21 * var9,
                           var11.field_1351 + var24 * var9,
                           var11.field_1350 + var25 * var9,
                           var19,
                           0.0F,
                           UtilHelper3_2.fn2(-1379585, var17 * var26 * 0.85F),
                           true
                        );
                     }

                     var20++;
                  }

                  if (var3 == null) {
                     break;
                  }
               }
            }

            var37 = this.field3.fn719();
         }

         var18 = var37;
         var38 = var18;
      }

      if (var3 != null) {
         if (var38 != this.intVal1) {
            this.fn17(var18);
         }

         var38 = 0;
      }

      int var27 = (int)(var38);

      label94: {
         while (var27 < var18) {
            float var29 = this.arr3[var27];
            float var30 = this.arr4[var27];
            float var31 = this.arr5[var27];
            float var32 = var30 * var15 - var31 * var16;
            float var33 = var30 * var16 + var31 * var15;
            if (var3 != null) {
               float var44;
               var39 = (var44 = var32 - 0.02F) == 0.0F ? 0 : (var44 < 0.0F ? -1 : 1);
               if (var3 == null) {
                  break label94;
               }

               if (var39 >= 0) {
                  this.fn1(var11, var9, var29, var32, var33, this.arr8[var27], this.arr6[var27], this.arr7[var27], var12, var17, var27);
               }

               var27++;
            }

            if (var3 == null) {
               break;
            }
         }

         var39 = ((this.field13.fn705()) ? 1.0F : 0.0F);
      }

      if (var39 != 0) {
         label81: {
            double var28 = UtilHelper1.fn19();
            if (var3 != null) {
               if (!(var28 >= this.doubleVal1)) {
                  break label81;
               }

               this.doubleVal1 = var28 + 60.0 / this.field14.fn718() * (0.4 + this.field16.nextDouble());
            }

            this.fn74();
         }

         this.fn1(var11, var9, var17);
      }
   }

   private void fn1(class_243 var1, double var2, float var4, float var5, float var6, int var7, float var8, float var9, float var10, float var11, int var12) {
      float var39 = 0.0F;
      float[] var14 = fn2(var4, var5, var6);
      float[] var15 = new float[]{0.0F, 1.0F, 0.0F};
      float[] var16 = fn2(fn2(var14, var15));
      float[] var17 = fn2(var16, var14);
      double var18 = 0.16 * this.field4.fn718() * var9;
      double var20 = Math.cos(var8);
      Module[] var10000 = Category.fn120();
      double var22 = Math.sin(var8);
      double[][] var24 = arr1[var7];
      double[][] var25 = new double[var24.length][3];
      Module[] var13 = var10000;
      int var26 = 0;

      label53: {
         label52:
         while (true) {
            if (var26 < var24.length) {
               double var27 = var24[var26][0] * var20 - var24[var26][1] * var22;
               double var29 = var24[var26][0] * var22 + var24[var26][1] * var20;
               double var31 = var14[0] + (var16[0] * var27 + var17[0] * var29) * var18;
               double var33 = var14[1] + (var16[1] * var27 + var17[1] * var29) * var18;
               double var35 = var14[2] + (var16[2] * var27 + var17[2] * var29) * var18;
               double var37 = Math.sqrt(var31 * var31 + var33 * var33 + var35 * var35);
               var25[var26][0] = var1.field_1352 + var31 / var37 * var2;
               var25[var26][1] = var1.field_1351 + var33 / var37 * var2;
               var25[var26][2] = var1.field_1350 + var35 / var37 * var2;
               var26++;
               if (var13 == null) {
                  break;
               }

               if (var13 != null) {
                  continue;
               }
            }

            Constellations var46 = this;
            if (var13 != null) {
               if (!this.field6.fn705()) {
                  break;
               }

               var46 = this;
            }

            var39 = var46.field7.fn718() * var11;
            int[][] var40 = arr2[var7];
            int var28 = var40.length;
            int var43 = 0;

            while (true) {
               if (var43 >= var28) {
                  break label52;
               }

               int[] var30 = var40[var43];
               int var45 = UtilHelper3_2.fn2(this.fn19(0.3F), var39 * 0.7F);
               WorldFxRenderer.fn1(
                  new double[]{var25[var30[0]][0], var25[var30[1]][0]},
                  new double[]{var25[var30[0]][1], var25[var30[1]][1]},
                  new double[]{var25[var30[0]][2], var25[var30[1]][2]},
                  2,
                  new float[]{(float)(var2 * 0.0045), (float)(var2 * 0.0045)},
                  new int[]{var45, var45},
                  NetEnum2.field1
               );
               var43++;
               if (var13 == null) {
                  break label53;
               }

               if (var13 == null) {
                  break label52;
               }
            }
         }

         var39 = (float)var2 * 0.017F * this.field5.fn718();
      }

      int var41 = 0;

      while (var41 < var25.length) {
         float var42 = this.field8.fn705() ? 0.6F + 0.4F * (float)Math.sin(var10 * 2.5 + var12 + var41) : 1.0F;
         int var44 = this.fn19((float)var41 / var25.length);
         WorldFxRenderer.fn2(
            NetEnum2.field1, var25[var41][0], var25[var41][1], var25[var41][2], var39 * 2.4F, 0.0F, UtilHelper3_2.fn2(var44, var11 * var42 * 0.7F), true
         );
         WorldFxRenderer.fn2(
            NetEnum2.field12,
            var25[var41][0],
            var25[var41][1],
            var25[var41][2],
            var39,
            var10 * 0.3F,
            UtilHelper3_2.fn2(UtilHelper3_2.fn1(var44, -1, 0.5F), var11 * var42),
            true
         );
         var41++;
         if (var13 == null) {
            break;
         }
      }
   }

   private void fn74() {
      CoreHelper59 var2 = new CoreHelper59();
      double var3 = 0.25 + this.field16.nextDouble() * 0.6;
      double var5 = Math.sqrt(1.0 - var3 * var3);
      double var7 = this.field16.nextDouble() * Math.PI * 2.0;
      var2.doubleVal1 = Math.cos(var7) * var5;
      var2.doubleVal2 = var3;
      var2.doubleVal3 = Math.sin(var7) * var5;
      Module[] var10000 = Category.fn120();
      double var9 = this.field16.nextDouble() * Math.PI * 2.0;
      double[] var11 = fn1(fn1(new double[]{var2.doubleVal1, var2.doubleVal2, var2.doubleVal3}, new double[]{0.0, 1.0, 0.0}));
      double[] var12 = fn1(new double[]{var11[0], var11[1], var11[2]}, new double[]{var2.doubleVal1, var2.doubleVal2, var2.doubleVal3});
      Module[] var1 = var10000;
      double var13 = 1.6 + this.field16.nextDouble();
      var2.doubleVal4 = (var11[0] * Math.cos(var9) + var12[0] * Math.sin(var9)) * var13;
      var2.doubleVal5 = (var11[1] * Math.cos(var9) + var12[1] * Math.sin(var9)) * var13;
      var2.doubleVal6 = (var11[2] * Math.cos(var9) + var12[2] * Math.sin(var9)) * var13;
      var2.doubleVal7 = UtilHelper1.fn19();
      var2.doubleVal8 = 0.6 + this.field16.nextDouble() * 0.5;
      var2.intVal1 = this.fn19(this.field16.nextFloat());
      this.list1.add(var2);

      while (this.list1.size() > 20) {
         this.list1.remove(0);
         if (var1 == null) {
            break;
         }
      }
   }

   private void fn1(class_243 var1, double var2, float var4) {
      Module[] var10000 = Category.fn120();
      double var6 = UtilHelper1.fn19();
      Iterator var8 = this.list1.iterator();
      Module[] var5 = var10000;

      while (var8.hasNext()) {
         label45: {
            CoreHelper59 var9 = (CoreHelper59)var8.next();
            double var10 = var6 - var9.doubleVal7;
            float var12 = (float)(var10 / var9.doubleVal8);
            float var33 = var12;
            if (var5 != null) {
               if (var12 >= 1.0F) {
                  var8.remove();
                  if (var5 != null) {
                     break label45;
                  }
               }

               var33 = (float)Math.sin(var12 * Math.PI);
            }

            float var13 = var33;
            byte var14 = 8;
            double[] var15 = new double[var14];
            double[] var16 = new double[var14];
            double[] var17 = new double[var14];
            float[] var18 = new float[var14];
            int[] var19 = new int[var14];
            int var20 = 0;

            label29: {
               while (var20 < var14) {
                  double var21 = var10 - var20 * 0.03;
                  double var23 = var9.doubleVal1 + var9.doubleVal4 * var21;
                  double var25 = var9.doubleVal2 + var9.doubleVal5 * var21;
                  double var27 = var9.doubleVal3 + var9.doubleVal6 * var21;
                  double var29 = Math.sqrt(var23 * var23 + var25 * var25 + var27 * var27);
                  var15[var20] = var1.field_1352 + var23 / var29 * var2;
                  var16[var20] = var1.field_1351 + var25 / var29 * var2;
                  var17[var20] = var1.field_1350 + var27 / var29 * var2;
                  float var31 = 1.0F - (float)var20 / var14;
                  var18[var20] = (float)(var2 * 0.004 * var31);
                  var19[var20] = UtilHelper3_2.fn2(UtilHelper3_2.fn1(var9.intVal1, -1, var31 * 0.5F), var13 * var31 * var4);
                  var20++;
                  if (var5 == null) {
                     break label29;
                  }

                  if (var5 == null) {
                     break;
                  }
               }

               WorldFxRenderer.fn1(var15, var16, var17, var14, var18, var19, NetEnum2.field1);
            }

            double var32 = var1.field_1352 + var9.doubleVal1 * var2;
            double var22 = var1.field_1351 + var9.doubleVal2 * var2;
            double var24 = var1.field_1350 + var9.doubleVal3 * var2;
            WorldFxRenderer.fn2(
               NetEnum2.field12,
               var32
                  + var9.doubleVal4
                     * var10
                     / Math.sqrt(var9.doubleVal1 * var9.doubleVal1 + var9.doubleVal2 * var9.doubleVal2 + var9.doubleVal3 * var9.doubleVal3)
                     * var2,
               var22,
               var24,
               (float)(var2 * 0.008),
               0.0F,
               UtilHelper3_2.fn2(-1, var13 * var4),
               true
            );
         }

         if (var5 == null) {
            break;
         }
      }
   }

   private static float[] fn2(float... var0) {
      Module[] var10000 = Category.fn120();
      float var2 = (float)Math.sqrt(var0[0] * var0[0] + var0[1] * var0[1] + var0[2] * var0[2]);
      Module[] var1 = var10000;
      float var5;
      int var3 = (var5 = var2 - 1.0E-6F) == 0.0F ? 0 : (var5 < 0.0F ? -1 : 1);
      if (var1 != null) {
         if (var3 < 0) {
            return new float[]{0.0F, 1.0F, 0.0F};
         }

         var3 = 3;
      }

      float[] var4 = new float[var3];
      var4[0] = var0[0] / var2;
      var4[1] = var0[1] / var2;
      var4[2] = var0[2] / var2;
      return var4;
   }

   private static double[] fn1(double[] var0) {
      Module[] var10000 = Category.fn120();
      double var2 = Math.sqrt(var0[0] * var0[0] + var0[1] * var0[1] + var0[2] * var0[2]);
      Module[] var1 = var10000;
      double var6;
      int var4 = (var6 = var2 - 1.0E-9) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
      if (var1 != null) {
         if (var4 < 0) {
            return new double[]{0.0, 1.0, 0.0};
         }

         var4 = 3;
      }

      double[] var5 = new double[var4];
      var5[0] = var0[0] / var2;
      var5[1] = var0[1] / var2;
      var5[2] = var0[2] / var2;
      return var5;
   }

   private static float[] fn2(float[] var0, float[] var1) {
      return new float[]{var0[1] * var1[2] - var0[2] * var1[1], var0[2] * var1[0] - var0[0] * var1[2], var0[0] * var1[1] - var0[1] * var1[0]};
   }

   private static double[] fn1(double[] var0, double[] var1) {
      return new double[]{var0[1] * var1[2] - var0[2] * var1[1], var0[2] * var1[0] - var0[0] * var1[2], var0[0] * var1[1] - var0[1] * var1[0]};
   }
}
