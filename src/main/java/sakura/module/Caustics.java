package sakura.module;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_310;
import net.minecraft.class_3486;
import net.minecraft.class_3610;
import net.minecraft.class_2338.class_2339;
import sakura.core.Category;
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

public class Caustics extends ModuleHelper72 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Pattern", "Web", "Web", "Ripples", "Cells", "Sparkle"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Radius", 10.0, 4.0, 24.0, 1.0));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Scale", 1.0, 0.4, 3.0, 0.05, "x"));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Flow Speed", 1.0, 0.0, 4.0, 0.1, "x"));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Brightness", 0.7, 0.1, 1.5, 0.05));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Density", 0.5, 0.1, 1.0, 0.05));
   private final EventHelper2 field7 = this.fn1(new EventHelper2("On Surface", true));
   private final EventHelper2 field8 = this.fn1(new EventHelper2("Sea Floor Glow", false));
   private final EventHelper3 field9 = this.fn1(new EventHelper3("Colors", "Aqua", "Aqua", "Theme", "Tropical", "Custom"));
   private final ColorSetting field10 = this.fn1(new ColorSetting("Color", -6295297, false));
   private double[] arr1 = new double[0];
   private int intVal1;
   private int intVal2 = Integer.MIN_VALUE;
   private int intVal3;
   private int intVal4;
   private int intVal5;
   private long longVal1 = -1L;

   public Caustics() {
      super("Caustics", "Shimmering light caustics on water surfaces", Category.field2, SubCategory.field29);
      this.field10.fn1(() -> this.field9.fn98("Custom"));
   }

   @Override
   public String fn84() {
      return this.field1.fn724();
   }

   @Override
   public void fn76() {
      this.intVal2 = Integer.MIN_VALUE;
      this.intVal1 = 0;
   }

   private void fn17(int var1) {
      Module[] var2;
      int var3;
      int var4;
      int var5;
      int var20;
      label148: {
         int var10001;
         var3 = mcObj1.field_1724.method_31477();
         Module[] var10000 = Category.fn120();
         var4 = mcObj1.field_1724.method_31478();
         var5 = mcObj1.field_1724.method_31479();
         var2 = var10000;
         long var6 = mcObj1.field_1687.method_75260();
         var20 = var3;
         var10001 = this.intVal2;
         label147:
         if (var2 != null) {
            if (var3 == this.intVal2) {
               var20 = var4;
               var10001 = this.intVal3;
               if (var2 == null) {
                  break label147;
               }

               if (var4 == this.intVal3) {
                  var20 = var5;
                  var10001 = this.intVal4;
                  if (var2 == null) {
                     break label147;
                  }

                  if (var5 == this.intVal4) {
                     var20 = var1;
                     var10001 = this.intVal5;
                     if (var2 == null) {
                        break label147;
                     }

                     if (var1 == this.intVal5) {
                        long var27;
                        var20 = (var27 = var6 - this.longVal1 - 15L) == 0L ? 0 : (var27 < 0L ? -1 : 1);
                        if (var2 == null) {
                           break label148;
                        }

                        if (var20 < 0) {
                           return;
                        }
                     }
                  }
               }
            }

            this.intVal2 = var3;
            this.intVal3 = var4;
            this.intVal4 = var5;
            this.intVal5 = var1;
            this.longVal1 = var6;
            var20 = 2 * var1 + 1;
            var10001 = 2 * var1 + 1;
         }

         var20 *= var10001;
      }

      int var8 = var20;
      Caustics var21 = this;
      if (var2 != null) {
         if (this.arr1.length < var8 * 4) {
            this.arr1 = new double[var8 * 4];
         }

         var21 = this;
      }

      var21.intVal1 = 0;
      class_2339 var9 = new class_2339();
      int var10 = -var1;

      do {
         var20 = var10;
         int var25 = var1;

         label125:
         while (true) {
            if (var20 > var25) {
               return;
            }

            int var11 = -var1;

            while (true) {
               if (var11 > var1) {
                  break label125;
               }

               var20 = var10 * var10 + var11 * var11;
               var25 = var1 * var1;
               if (var2 == null) {
                  break;
               }

               label83:
               if (var20 <= var25) {
                  double var12 = Double.NaN;
                  double var14 = Double.NaN;
                  int var16 = var4 + 3;

                  while (true) {
                     label117:
                     if (var16 >= var4 - 8) {
                        var9.method_10103(var3 + var10, var16, var5 + var11);
                        class_3610 var17 = mcObj1.field_1687.method_8316(var9);
                        var20 = ((var17.method_15767(class_3486.field_15517)) ? 1 : 0);
                        if (var2 == null) {
                           break;
                        }

                        label156: {
                           if (var2 != null) {
                              if (var20 != 0) {
                                 var20 = ((Double.isNaN(var12)) ? 1 : 0);
                                 if (var2 != null) {
                                    if (var20 == 0) {
                                       break label156;
                                    }

                                    var20 = ((mcObj1.field_1687.method_8316(var9.method_10084()).method_15767(class_3486.field_15517)) ? 1 : 0);
                                 }

                                 if (var2 != null) {
                                    if (var20 != 0) {
                                       break label156;
                                    }

                                    var20 = var16;
                                 }

                                 var12 = var20 + var17.method_15763(mcObj1.field_1687, var9);
                                 if (var2 != null) {
                                    break label156;
                                 }
                              }

                              var20 = ((Double.isNaN(var12)) ? 1 : 0);
                           }

                           if (var2 != null) {
                              if (var20 != 0) {
                                 break label156;
                              }

                              var20 = ((mcObj1.field_1687.method_8320(var9).method_26216()) ? 1 : 0);
                           }

                           if (var2 != null) {
                              if (var20 == 0) {
                                 break label156;
                              }

                              var20 = var16;
                           }

                           var14 = var20 + 1.02;
                           if (var2 != null) {
                              break label117;
                           }
                        }

                        var16--;
                        if (var2 != null) {
                           continue;
                        }
                     }

                     var20 = ((Double.isNaN(var12)) ? 1 : 0);
                     break;
                  }

                  if (var2 != null) {
                     if (var20 != 0) {
                        break label83;
                     }

                     var20 = this.intVal1 * 4;
                  }

                  var16 = var20;
                  this.arr1[var16] = var3 + var10 + 0.5;
                  this.arr1[var16 + 1] = var12 + 0.02;
                  this.arr1[var16 + 2] = var5 + var11 + 0.5;
                  var25 = var16 + 3;
                  double var10002 = var14;
                  if (var2 != null) {
                     var10002 = Double.isNaN(var14) ? var12 - 2.0 : var14;
                  }

                  this.arr1[var25] = var10002;
                  this.intVal1++;
               }

               var11++;
               if (var2 == null) {
                  break label125;
               }
            }
         }

         var10++;
      } while (var2 != null);
   }

   private int fn19(float var1) {
      Module[] var2 = Category.fn120();
      int var10000 = ((UtilHelper3.fn28()) ? 1 : 0);
      if (var2 != null) {
         if (var10000 == 0) {
            String var3 = this.field9.fn724();
            byte var4 = -1;
            var10000 = var3.hashCode();
            label51:
            if (var2 != null) {
               switch (var10000) {
                  case 80774569:
                     var10000 = ((var3.equals("Theme")) ? 1 : 0);
                     if (var2 == null) {
                        break label51;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var4 = 0;
                     if (var2 != null) {
                        break;
                     }
                  case 1747881028:
                     var10000 = ((var3.equals("Tropical")) ? 1 : 0);
                     if (var2 == null) {
                        break label51;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var4 = 1;
                     if (var2 != null) {
                        break;
                     }
                  case 2029746065:
                     var10000 = ((var3.equals("Custom")) ? 1 : 0);
                     if (var2 == null) {
                        break label51;
                     }

                     if (var10000 != 0) {
                        var4 = 2;
                     }
               }

               var10000 = var4;
            }

            if (var2 != null) {
               switch (var10000) {
                  case 0:
                     return UtilHelper3_2.fn1(SakuraBootstrap.fn625().fn648(), SakuraBootstrap.fn625().fn649(), var1);
                  case 1:
                     return UtilHelper3_2.fn1(-12714032, -12743681, var1);
                  case 2:
                     return this.field10.fn722();
                  default:
                     var10000 = -3146753;
               }
            }

            return UtilHelper3_2.fn1(var10000, -9449217, var1);
         }

         var10000 = UtilHelper3.fn4(var1);
      }

      return var10000;
   }

   private float fn5(double var1, double var3, double var5) {
      double var32 = 0.0;
      Module[] var7;
      double var8;
      double var10;
      double var12;
      int var30;
      var8 = this.field3.fn718();
      var10 = var1 / var8;
      var12 = var3 / var8;
      Module[] var10000 = Category.fn120();
      String var14 = this.field1.fn724();
      byte var15 = -1;
      var7 = var10000;
      var30 = var14.hashCode();
      label61:
      if (var7 != null) {
         switch (var30) {
            case -1421170653:
               var30 = ((var14.equals("Ripples")) ? 1 : 0);
               if (var7 == null) {
                  break label61;
               }

               if (var30 == 0) {
                  break;
               }

               var15 = 0;
               if (var7 != null) {
                  break;
               }
            case 64992049:
               var30 = ((var14.equals("Cells")) ? 1 : 0);
               if (var7 == null) {
                  break label61;
               }

               if (var30 == 0) {
                  break;
               }

               var15 = 1;
               if (var7 != null) {
                  break;
               }
            case -347056906:
               var30 = ((var14.equals("Sparkle")) ? 1 : 0);
               if (var7 == null) {
                  break label61;
               }

               if (var30 != 0) {
                  var15 = 2;
               }
         }

         var30 = var15;
      }

      switch (var30) {
         case 0:
            double var16 = Math.hypot(var1 - this.intVal2, var3 - this.intVal4);
            return (float)(0.5 + 0.5 * Math.sin(var16 * 1.5 / var8 - var5 * 3.0));
         case 1:
            double var18 = Math.sin(var10 * 1.3 + var5) * Math.cos(var12 * 1.3 - var5 * 0.8);
            return (float)Math.pow(Math.max(0.0, var18), 2.0);
         case 2:
            double var20 = Math.sin(var10 * 3.1 + var5 * 2.0) + Math.sin(var12 * 2.7 - var5 * 1.6) + Math.sin((var10 + var12) * 2.3 + var5);
            return (float)Math.pow(Math.max(0.0, var20 / 3.0 + 0.3), 4.0);
         default:
            label41: {
               label40: {
                  double var22 = Math.sin(var10 * 1.1 + var5 * 1.3) + Math.sin(var12 * 1.1 - var5);
                  double var24 = Math.sin((var10 + var12) * 0.8 + var5 * 0.7) + Math.sin((var10 - var12) * 0.9 - var5 * 0.9);
                  double var33;
                  var30 = (var33 = Math.abs(var22) - 0.35) == 0.0 ? 0 : (var33 < 0.0 ? -1 : 1);
                  if (var7 != null) {
                     if (var30 < 0) {
                        break label40;
                     }

                     var32 = Math.abs(var24);
                     if (var7 == null) {
                        break label41;
                     }

                     double var34;
                     var30 = (var34 = var32 - 0.35) == 0.0 ? 0 : (var34 < 0.0 ? -1 : 1);
                  }

                  if (var30 >= 0) {
                     var32 = 0.0;
                     break label41;
                  }
               }

               var32 = 1.0;
            }

            double var26 = var32;
            double var28 = 0.3 * (0.5 + 0.5 * Math.sin(var10 * 2.0 + var12 * 2.0 + var5 * 2.0));
            return (float)Math.min(1.0, var26 * (0.6 + var28) + var28 * 0.3);
      }
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      Caustics var31 = null;
      float var30 = 0.0F;
      Module[] var3 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var3 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      if (var10000.field_1687 != null) {
         int var4 = this.field2.fn719();
         this.fn17(var4);
         double var5 = mcObj1.field_1724.method_23317();
         double var7 = mcObj1.field_1724.method_23321();
         double var9 = UtilHelper1.fn19() * this.field4.fn718();
         float var11 = this.field5.fn718();
         float var12 = 1.0F - this.field6.fn718();
         float var13 = 0.9F * this.field3.fn718();
         int var14 = 0;

         while (var14 < this.intVal1) {
            int var15 = var14 * 4;
            double var16 = this.arr1[var15];
            double var18 = this.arr1[var15 + 1];
            double var20 = this.arr1[var15 + 2];
            double var22 = Math.hypot(var16 - var5, var20 - var7);
            float var24 = (float)Math.max(0.0, 1.0 - var22 / (var4 + 1));
            label73:
            if (var3 != null) {
               label71:
               if (!(var24 < 0.03F)) {
                  float var25 = this.fn5(var16, var20, var9);
                  float var29 = var25;
                  float var10001 = var12;
                  if (var3 != null) {
                     if (var25 <= var12) {
                        var25 = 0.0F;
                     }

                     var29 = var25 * var11;
                     var10001 = var24;
                  }

                  int var27;
                  float var26 = var29 * var10001;
                  var27 = this.fn19((float)((var18 - mcObj1.field_1724.method_23318() + 4.0) / 8.0));
                  var30 = ((this.field7.fn705()) ? 1.0F : 0.0F);
                  label67:
                  if (var3 != null) {
                     if (var30 != 0) {
                        float var32;
                        var30 = (var32 = var26 - 0.02F) == 0.0F ? 0 : (var32 < 0.0F ? -1 : 1);
                        if (var3 == null) {
                           break label67;
                        }

                        if (var30 > 0) {
                           WorldFxRenderer.fn3(
                              this.field1.fn98("Sparkle") ? NetEnum2.field12 : NetEnum2.field1,
                              var16,
                              var18,
                              var20,
                              var13 * (0.6F + var25),
                              (float)var9,
                              UtilHelper3_2.fn2(UtilHelper3_2.fn1(var27, -1, var25 * 0.4F), var26),
                              true
                           );
                        }
                     }

                     var30 = ((this.field8.fn705()) ? 1.0F : 0.0F);
                  }

                  label88: {
                     if (var3 != null) {
                        if (var30 == 0) {
                           break label71;
                        }

                        var31 = this;
                        if (var3 == null) {
                           break label88;
                        }

                        var30 = ((Double.isNaN(this.arr1[var15 + 3])) ? 1.0F : 0.0F);
                     }

                     if (var30 != 0) {
                        break label71;
                     }

                     var31 = this;
                  }

                  float var28 = var31.fn5(var16 + 0.5, var20 + 0.5, var9 * 0.7) * var11 * var24 * 0.5F;
                  if (var3 == null) {
                     break label73;
                  }

                  if (var28 > 0.02F) {
                     WorldFxRenderer.fn3(NetEnum2.field1, var16, this.arr1[var15 + 3], var20, var13 * 1.4F, 0.0F, UtilHelper3_2.fn2(var27, var28), true);
                  }
               }

               var14++;
            }

            if (var3 == null) {
               break;
            }
         }
      }
   }
}
