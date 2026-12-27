package sakura.module;
import net.minecraft.class_310;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_243;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_638;
import net.minecraft.class_746;
import sakura.core.Category;
import sakura.core.CoreHelper104;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.EventHelper4;
import sakura.event.NumberSetting;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3_2;
import sakura.util.UtilHelper6;

public class FlightFX extends ModuleHelper20 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Active When", "Fast", "Elytra", "Falling", "Fast"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Min Speed", 12.0, 4.0, 60.0, 1.0, " b/s"));
   private final EventHelper4 field3 = this.fn1(new EventHelper4("Contrails"));
   private final EventHelper2 field4 = this.field3.fn8(new EventHelper2("Enabled", true));
   private final NumberSetting field5 = this.field3.fn8(new NumberSetting("Length", 1.2, 0.2, 4.0, 0.1, "s"));
   private final NumberSetting field6 = this.field3.fn8(new NumberSetting("Width", 0.25, 0.05, 1.0, 0.01));
   private final NumberSetting field7 = this.field3.fn8(new NumberSetting("Spread", 0.7, 0.2, 2.0, 0.05, " b"));
   private final EventHelper3 field8 = this.field3.fn8(new EventHelper3("Style", "Vapor", "Vapor", "Neon", "Rainbow"));
   private final ColorSetting field9 = this.field3.fn8(new ColorSetting("Color", -1510657, false));
   private final EventHelper4 field10 = this.fn1(new EventHelper4("Speed Rings"));
   private final EventHelper2 field11 = this.field10.fn8(new EventHelper2("Enabled", true));
   private final NumberSetting field12 = this.field10.fn8(new NumberSetting("Every", 6.0, 2.0, 30.0, 1.0, " b"));
   private final NumberSetting field13 = this.field10.fn8(new NumberSetting("Size", 1.4, 0.5, 4.0, 0.1));
   private final ColorSetting field14 = this.field10.fn8(new ColorSetting("Color", -4608513, true));
   private final EventHelper4 field15 = this.fn1(new EventHelper4("Sonic Boom"));
   private final EventHelper2 field16 = this.field15.fn8(new EventHelper2("Enabled", true));
   private final NumberSetting field17 = this.field15.fn8(new NumberSetting("At Speed", 30.0, 10.0, 80.0, 1.0, " b/s"));
   private final EventHelper2 field18 = this.field15.fn8(new EventHelper2("Sound", true));
   private final NumberSetting field19 = this.field15.fn8(new NumberSetting("Camera Shake", 0.4, 0.0, 1.0, 0.05));
   private final EventHelper4 field20 = this.fn1(new EventHelper4("Wind"));
   private final EventHelper2 field21 = this.field20.fn8(new EventHelper2("Wind Streaks", true));
   private final NumberSetting field22 = this.field20.fn8(new NumberSetting("Amount", 1.0, 0.1, 4.0, 0.1, "x"));
   private final EventHelper4 field23 = this.fn1(new EventHelper4("Landing"));
   private final EventHelper2 field24 = this.field23.fn8(new EventHelper2("Impact", true));
   private final NumberSetting field25 = this.field23.fn8(new NumberSetting("Min Fall", 6.0, 2.0, 40.0, 1.0, " b"));
   private final NumberSetting field26 = this.field23.fn8(new NumberSetting("Camera Shake", 0.35, 0.0, 1.0, 0.05));
   private final Deque<double[]> field27 = new ArrayDeque<>();
   private final Deque<double[]> field28 = new ArrayDeque<>();
   private final List<double[]> list1 = new ArrayList<>();
   private final List<double[]> list2 = new ArrayList<>();
   private final List<CoreHelper104> list3 = new ArrayList<>();
   private final List<double[]> list4 = new ArrayList<>();
   private final Random field29 = new Random();
   private double doubleVal1;
   private boolean flag1;
   private boolean flag2 = true;
   private float floatVal1;
   private class_243 mcObj1;

   public FlightFX() {
      super("Flight FX", "Flight trails, speed rings, sonic booms and landing effects", Category.field1, SubCategory.field26);
      this.field9.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field8.fn98("Rainbow");
         if (var1 != null) {
            var10000 = !var10000;
         }

         return var10000;
      });
   }

   @Override
   public void fn76() {
      this.field27.clear();
      this.field28.clear();
      this.list1.clear();
      this.list2.clear();
      this.list3.clear();
      this.list4.clear();
      this.mcObj1 = null;
   }

   @Override
   public void fn75() {
      Module[] var1 = Category.fn120();
      class_746 var10000 = class_310.method_1551().field_1724;
      if (var1 != null) {
         if (class_310.method_1551().field_1724 == null) {
            return;
         }

         var10000 = class_310.method_1551().field_1724;
      }

      byte var2 = (byte)((var10000.method_24828()) ? 1 : 0);
      int var3 = var2;
      if (var1 != null) {
         if (var2 == 0) {
            this.floatVal1 = (float)class_310.method_1551().field_1724.field_6017;
         }

         var3 = ((this.flag2) ? 1 : 0);
      }

      label47:
      if (var1 != null) {
         if (var3 == 0) {
            var3 = var2;
            if (var1 == null) {
               break label47;
            }

            if (var2 != 0) {
               var3 = ((this.field24.fn705()) ? 1 : 0);
               if (var1 == null) {
                  break label47;
               }

               if (var3 != 0) {
                  float var4;
                  var3 = (var4 = this.floatVal1 - this.field25.fn718()) == 0.0F ? 0 : (var4 < 0.0F ? -1 : 1);
                  if (var1 == null) {
                     break label47;
                  }

                  if (var3 >= 0) {
                     var3 = this.list4
                        .add(
                           new double[]{
                              class_310.method_1551().field_1724.method_23317(),
                              class_310.method_1551().field_1724.method_23318(),
                              class_310.method_1551().field_1724.method_23321(),
                              UtilHelper1.fn19(),
                              Math.min(3.0F, this.floatVal1 / 10.0F)
                           }
                        ) ? 1 : 0;
                     if (var1 == null) {
                        break label47;
                     }

                     UtilHelper6.fn11(this.field26.fn718() * Math.min(1.5F, this.floatVal1 / 15.0F));
                     if (class_310.method_1551().field_1687 != null) {
                        class_310.method_1551().field_1687
                           .method_8486(
                              class_310.method_1551().field_1724.method_23317(),
                              class_310.method_1551().field_1724.method_23318(),
                              class_310.method_1551().field_1724.method_23321(),
                              class_3417.field_14928,
                              class_3419.field_15248,
                              0.8F,
                              0.6F,
                              false
                           );
                     }
                  }
               }
            }
         }

         var3 = var2;
      }

      if (var3 != 0) {
         this.floatVal1 = 0.0F;
      }

      this.flag2 = (var2 != 0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      FlightFX var44 = null;
      int var46 = 0;
      int var40 = 0;
      int var41 = 0;
      Module[] var3 = Category.fn120();
      if (class_310.method_1551().field_1724 != null) {
         double var4;
         float var6;
         class_243 var7;
         class_243 var39;
         label240: {
            var4 = UtilHelper1.fn19();
            var6 = Math.min(0.05F, UtilHelper1.fn18());
            var7 = class_310.method_1551().field_1724.method_30950(var2);
            var39 = this.mcObj1;
            if (var3 != null) {
               if (this.mcObj1 == null) {
                  var39 = class_243.field_1353;
                  break label240;
               }

               var39 = var7.method_1020(this.mcObj1);
            }

            var39 = var39.method_1021(1.0 / Math.max(0.001, (double)var6));
         }

         class_243 var8;
         double var9;
         var8 = var39;
         this.mcObj1 = var7;
         var9 = var8.method_1033();
         String var12 = this.field1.fn724();
         byte var13 = -1;
         var40 = (byte)((byte)(var12.hashCode()));
         label225:
         if (var3 != null) {
            switch (var40) {
               case 2078871505:
                  var40 = (byte)((var12.equals("Elytra")) ? 1 : 0);
                  if (var3 == null) {
                     break label225;
                  }

                  if (var40 == 0) {
                     break;
                  }

                  var13 = 0;
                  if (var3 != null) {
                     break;
                  }
               case 580837991:
                  var40 = (byte)((var12.equals("Falling")) ? 1 : 0);
                  if (var3 == null) {
                     break label225;
                  }

                  if (var40 != 0) {
                     var13 = 1;
                  }
            }

            var40 = var13;
         }

         label247: {
            if (var3 != null) {
               switch (var40) {
                  case 0:
                     var40 = ((class_310.method_1551().field_1724.method_6128()) ? 1 : 0);
                     break label247;
                  case 1:
                     var40 = ((class_310.method_1551().field_1724.method_24828()) ? 1 : 0);
                     if (var3 == null) {
                        break label247;
                     }

                     if (var40 == 0) {
                        double var49;
                        var40 = (byte)((byte)((var49 = var8.field_1351 - -this.field2.fn718() * 0.6) == 0.0 ? 0 : (var49 < 0.0 ? -1 : 1)));
                        if (var3 == null) {
                           break label247;
                        }

                        if (var40 < 0) {
                           var40 = 1;
                           break label247;
                        }
                     }

                     var40 = 0;
                     break label247;
                  default:
                     double var48;
                     var40 = (byte)((byte)((var48 = var9 - this.field2.fn718()) == 0.0 ? 0 : (var48 < 0.0 ? -1 : 1)));
               }
            }

            label215:
            if (var3 != null) {
               if (var40 < 0) {
                  var40 = ((class_310.method_1551().field_1724.method_6128()) ? 1 : 0);
                  if (var3 == null) {
                     break label215;
                  }

                  if (var40 == 0) {
                     var40 = 0;
                     break label215;
                  }
               }

               var40 = 1;
            }
         }

         label200: {
            label249: {
               int var11 = var40;
               var41 = var11;
               if (var3 != null) {
                  if (var11 == 0) {
                     break label249;
                  }

                  double var50;
                  var41 = (var50 = var9 - 2.0) == 0.0 ? 0 : (var50 < 0.0 ? -1 : 1);
               }

               if (var3 != null) {
                  if (var41 <= 0) {
                     break label249;
                  }

                  double var51;
                  var41 = (var51 = var9 - 400.0) == 0.0 ? 0 : (var51 < 0.0 ? -1 : 1);
               }

               if (var3 == null) {
                  break label200;
               }

               if (var41 < 0) {
                  var41 = 1;
                  break label200;
               }
            }

            var41 = 0;
         }

         int var33 = var41;
         float var34 = class_310.method_1551().field_1724.method_17682();
         double var14 = Math.toRadians(class_310.method_1551().field_1724.method_36454());
         double var16 = -Math.cos(var14);
         double var18 = -Math.sin(var14);
         int var42 = ((this.field4.fn705()) ? 1 : 0);
         if (var3 != null) {
            if (var42 != 0) {
               if (var33 != 0) {
                  double var20 = this.field7.fn718();
                  double var22 = var7.field_1351 + var34 * 0.55;
                  this.field27.addLast(new double[]{var7.field_1352 + var16 * var20, var22, var7.field_1350 + var18 * var20, var4});
                  this.field28.addLast(new double[]{var7.field_1352 - var16 * var20, var22, var7.field_1350 - var18 * var20, var4});
               }

               this.fn1(this.field27, var4);
               this.fn1(this.field28, var4);
               this.fn1(this.field27, var4, 0.0F);
               this.fn1(this.field28, var4, 0.5F);
            }

            var42 = ((this.field11.fn705()) ? 1 : 0);
         }

         label182:
         if (var3 != null) {
            if (var42 != 0) {
               var42 = var33;
               if (var3 == null) {
                  break label182;
               }

               if (var33 != 0) {
                  this.doubleVal1 += var9 * var6;
                  double var52;
                  var42 = (var52 = this.doubleVal1 - this.field12.fn718()) == 0.0 ? 0 : (var52 < 0.0 ? -1 : 1);
                  if (var3 == null) {
                     break label182;
                  }

                  if (var42 >= 0) {
                     this.doubleVal1 = 0.0;
                     class_243 var35 = var8.method_1029();
                     this.list1
                        .add(
                           new double[]{
                              var7.field_1352 + var35.field_1352 * 2.0,
                              var7.field_1351 + var34 * 0.5 + var35.field_1351 * 2.0,
                              var7.field_1350 + var35.field_1350 * 2.0,
                              var35.field_1352,
                              var35.field_1351,
                              var35.field_1350,
                              var4
                           }
                        );
                  }
               }
            }

            this.fn5(var4);
            var42 = ((this.field16.fn705()) ? 1 : 0);
         }

         label251: {
            label171:
            if (var3 != null) {
               label169:
               if (var42 != 0) {
                  var42 = ((this.flag1) ? 1 : 0);
                  label167:
                  if (var3 != null) {
                     if (!this.flag1) {
                        double var53;
                        var42 = (var53 = var9 - this.field17.fn718()) == 0.0 ? 0 : (var53 < 0.0 ? -1 : 1);
                        if (var3 == null) {
                           break label167;
                        }

                        if (var42 >= 0) {
                           this.flag1 = true;
                           class_243 var36 = var8.method_1029();
                           this.list2
                              .add(
                                 new double[]{
                                    var7.field_1352, var7.field_1351 + var34 * 0.5, var7.field_1350, var36.field_1352, var36.field_1351, var36.field_1350, var4
                                 }
                              );
                           UtilHelper6.fn11(this.field19.fn718());
                           label160:
                           if (this.field18.fn705()) {
                              class_638 var43 = class_310.method_1551().field_1687;
                              if (var3 != null) {
                                 if (class_310.method_1551().field_1687 == null) {
                                    break label160;
                                 }

                                 var43 = class_310.method_1551().field_1687;
                              }

                              var43.method_8486(
                                 var7.field_1352,
                                 var7.field_1351,
                                 var7.field_1350,
                                 (class_3414)class_3417.field_15152.comp_349(),
                                 class_3419.field_15248,
                                 0.5F,
                                 1.8F,
                                 false
                              );
                           }

                           if (var3 != null) {
                              break label169;
                           }
                        }
                     }

                     double var54;
                     var42 = (var54 = var9 - this.field17.fn718() * 0.8) == 0.0 ? 0 : (var54 < 0.0 ? -1 : 1);
                  }

                  if (var3 == null) {
                     break label171;
                  }

                  if (var42 < 0) {
                     this.flag1 = false;
                  }
               }

               this.fn6(var4);
               var44 = this;
               if (var3 == null) {
                  break label251;
               }

               var42 = ((this.field21.fn705()) ? 1 : 0);
            }

            label146: {
               if (var42 != 0 && var33 != 0) {
                  double var37 = 30.0F * this.field22.fn718() * var6 * Math.min(3.0, var9 / this.field2.fn718());
                  int var45 = (int)var37;
                  double var55;
                  int var10001 = (var55 = this.field29.nextDouble() - (var37 - (int)var37)) == 0.0 ? 0 : (var55 < 0.0 ? -1 : 1);
                  if (var3 != null) {
                     var10001 = var10001 < 0 ? 1 : 0;
                  }

                  int var38 = var45 + var10001;
                  class_243 var23 = var8.method_1029();
                  int var24 = 0;

                  label142:
                  while (true) {
                     label140:
                     if (var24 < var38) {
                        CoreHelper104 var25 = new CoreHelper104();
                        double var26 = this.field29.nextDouble() * Math.PI * 2.0;
                        double var28 = 1.0 + this.field29.nextDouble() * 2.5;
                        if (var3 != null) {
                           double var56;
                           var46 = (var56 = Math.abs(var23.field_1351) - 0.9) == 0.0 ? 0 : (var56 < 0.0 ? -1 : 1);
                           if (var3 == null) {
                              break label140;
                           }

                           var39 = var46 > 0 ? new class_243(1.0, 0.0, 0.0) : var23.method_1036(new class_243(0.0, 1.0, 0.0)).method_1029();
                        } else {
                           var39 = var23.method_1029();
                        }

                        class_243 var30 = var39;
                        class_243 var31 = var30.method_1036(var23).method_1029();
                        class_243 var32 = var7.method_1031(0.0, var34 * 0.5, 0.0)
                           .method_1019(var23.method_1021(6.0))
                           .method_1019(var30.method_1021(Math.cos(var26) * var28))
                           .method_1019(var31.method_1021(Math.sin(var26) * var28));
                        var25.doubleVal1 = var32.field_1352;
                        var25.doubleVal2 = var32.field_1351;
                        var25.doubleVal3 = var32.field_1350;
                        var25.floatVal2 = 0.5F;
                        var25.floatVal3 = 0.05F;
                        var25.floatVal6 = (float)var26;
                        var25.doubleVal4 = var23.field_1352;
                        var25.doubleVal5 = var23.field_1351;
                        var25.doubleVal6 = var23.field_1350;
                        this.list3.add(var25);
                        var24++;
                        if (var3 != null) {
                           continue;
                        }

                        var46 = this.list3.size();
                     } else {
                        var46 = this.list3.size();
                     }

                     while (true) {
                        if (var46 <= Math.min(300, Performance.fn118())) {
                           break label142;
                        }

                        this.list3.remove(0);
                        if (var3 == null) {
                           break label146;
                        }

                        if (var3 == null) {
                           break label142;
                        }

                        var46 = this.list3.size();
                     }
                  }
               }

               this.fn1(var6, var9);
            }

            var44 = this;
         }

         var44.fn7(var4);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void fn1(Deque<double[]> var1, double var2) {
      Module[] var4 = Category.fn120();

      while (true) {
         int var10000;
         if (!var1.isEmpty()) {
            double var5;
            var10000 = (var5 = var2 - ((double[])var1.peekFirst())[3] - this.field5.fn718()) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
            if (var4 != null && var4 != null) {
               if (var10000 > 0) {
                  var1.pollFirst();
                  if (var4 != null) {
                     continue;
                  }
               }

               var10000 = var1.size();
            }
         } else {
            var10000 = var1.size();
         }

         while (var10000 > 240) {
            var1.pollFirst();
            if (var4 == null) {
               return;
            }

            var10000 = var1.size();
         }

         return;
      }
   }

   private void fn1(Deque<double[]> var1, double var2, float var4) {
      int var24 = 0;
      Module[] var10000 = Category.fn120();
      int var6 = var1.size();
      Module[] var5 = var10000;
      int var23 = var6;
      if (var5 != null) {
         if (var6 < 2) {
            return;
         }

         var23 = var6;
      }

      double[] var7 = new double[var23];
      double[] var8 = new double[var6];
      double[] var9 = new double[var6];
      float[] var10 = new float[var6];
      int[] var11 = new int[var6];
      int var12 = 0;
      float var13 = this.field5.fn718();

      label85: {
         for (double[] var15 : var1) {
            float var16 = (float)((var2 - var15[3]) / var13);
            float var17 = 1.0F - var16;
            var7[var12] = var15[0];
            var8[var12] = var15[1];
            var9[var12] = var15[2];
            var10[var12] = this.field6.fn718() * (0.4F + var16 * 1.6F);
            String var19 = this.field8.fn724();
            byte var20 = -1;
            var24 = (byte)((byte)(var19.hashCode()));
            if (var5 == null) {
               break label85;
            }

            label81:
            if (var5 != null) {
               switch (var24) {
                  case -1656737386:
                     var24 = (byte)((var19.equals("Rainbow")) ? 1 : 0);
                     if (var5 == null) {
                        break label81;
                     }

                     if (var24 == 0) {
                        break;
                     }

                     var20 = 0;
                     if (var5 != null) {
                        break;
                     }
                  case 2424310:
                     var24 = (byte)((var19.equals("Neon")) ? 1 : 0);
                     if (var5 == null) {
                        break label81;
                     }

                     if (var24 != 0) {
                        var20 = 1;
                     }
               }

               var24 = var20;
            }

            if (var5 != null) {
               switch (var24) {
                  case 0:
                     var24 = (byte)((byte)(UtilHelper3_2.fn1((float)((var16 + var4 + var2 * 0.2) % 1.0), 0.7F, 1.0F, 255)));
                     break;
                  case 1:
                     var24 = (byte)((byte)(this.field9.fn50(var16)));
                     break;
                  default:
                     var24 = (byte)((byte)(this.field9.fn50(var16)));
               }
            }

            int var18 = var24;
            float var10003 = var17;
            float var10004 = var17;
            if (var5 != null) {
               var10003 = var17 * var17;
               var10004 = this.field8.fn98("Vapor") ? 0.55F : 0.85F;
            }

            var11[var12] = UtilHelper3_2.fn2(var18, var10003 * var10004);
            var12++;
            if (var5 == null) {
               break;
            }
         }

         WorldFxRenderer.fn1(var7, var8, var9, var6, var10, var11, NetEnum2.field1);
         var24 = (byte)((this.field8.fn98("Vapor")) ? 1 : 0);
      }

      if (var5 != null) {
         if (var24 != 0) {
            return;
         }

         var24 = (byte)((byte)(var6));
      }

      float[] var21 = new float[var24];
      int var22 = 0;

      while (var22 < var6) {
         var21[var22] = var10[var22] * 0.25F;
         var22++;
         if (var5 == null) {
            return;
         }

         if (var5 == null) {
            break;
         }
      }

      WorldFxRenderer.fn1(var7, var8, var9, var6, var21, var11, NetEnum2.field2);
   }

   private void fn1(double var1, double var3, double var5, double var7, double var9, double var11, float var13, float var14, int var15, int var16) {
      Module[] var10000 = Category.fn120();
      class_243 var18 = new class_243(var7, var9, var11);
      Module[] var17 = var10000;
      class_243 var19 = Math.abs(var9) > 0.9 ? new class_243(1.0, 0.0, 0.0) : var18.method_1036(new class_243(0.0, 1.0, 0.0)).method_1029();
      class_243 var20 = var19.method_1036(var18).method_1029();
      double[] var21 = new double[var16 + 1];
      double[] var22 = new double[var16 + 1];
      double[] var23 = new double[var16 + 1];
      float[] var24 = new float[var16 + 1];
      int[] var25 = new int[var16 + 1];
      int var26 = 0;

      while (true) {
         if (var26 <= var16) {
            double var27 = var26 * Math.PI * 2.0 / var16;
            var21[var26] = var1 + (var19.field_1352 * Math.cos(var27) + var20.field_1352 * Math.sin(var27)) * var13;
            var22[var26] = var3 + (var19.field_1351 * Math.cos(var27) + var20.field_1351 * Math.sin(var27)) * var13;
            var23[var26] = var5 + (var19.field_1350 * Math.cos(var27) + var20.field_1350 * Math.sin(var27)) * var13;
            var24[var26] = var14;
            var25[var26] = var15;
            var26++;
            if (var17 == null) {
               break;
            }

            if (var17 != null) {
               continue;
            }
         }

         WorldFxRenderer.fn1(var21, var22, var23, var16 + 1, var24, var25, NetEnum2.field1);
         break;
      }
   }

   private void fn5(double var1) {
      float var11 = 0.0F;
      float var12 = 0.0F;
      Module[] var10000 = Category.fn120();
      Iterator var4 = this.list1.iterator();
      Module[] var3 = var10000;

      while (var4.hasNext()) {
         label34: {
            double[] var5;
            float var6;
            label33: {
               float var10001;
               label42: {
                  var5 = (double[])var4.next();
                  var6 = (float)((var1 - var5[6]) / 0.9);
                  float var13;
                  int var10 = (var13 = var6 - 1.0F) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1);
                  if (var3 != null) {
                     if (var10 >= 0) {
                        var4.remove();
                        if (var3 != null) {
                           break label34;
                        }
                     }

                     var11 = var6;
                     var10001 = 0.15F;
                     if (var3 == null) {
                        break label42;
                     }

                     float var14;
                     var10 = (var14 = var6 - 0.15F) == 0.0F ? 0 : (var14 < 0.0F ? -1 : 1);
                  }

                  if (var10 < 0) {
                     var12 = var6 / 0.15F;
                     break label33;
                  }

                  var11 = 1.0F;
                  var10001 = (var6 - 0.15F) / 0.85F;
               }

               var12 = var11 - var10001;
            }

            float var7 = var12;
            int var8 = this.field14.fn50(var6);
            float var9 = this.field13.fn718() * (1.0F + var6 * 0.5F);
            this.fn1(var5[0], var5[1], var5[2], var5[3], var5[4], var5[5], var9, 0.35F, UtilHelper3_2.fn2(var8, var7 * 0.6F), 40);
            this.fn1(var5[0], var5[1], var5[2], var5[3], var5[4], var5[5], var9, 0.08F, UtilHelper3_2.fn2(UtilHelper3_2.fn1(var8, -1, 0.5F), var7), 40);
         }

         if (var3 == null) {
            break;
         }
      }
   }

   private void fn6(double var1) {
      Module[] var10000 = Category.fn120();
      Iterator var4 = this.list2.iterator();
      Module[] var3 = var10000;

      while (var4.hasNext()) {
         label43: {
            double[] var5 = (double[])var4.next();
            float var6 = (float)((var1 - var5[6]) / 0.7);
            float var13 = var6;
            float var10001 = 1.0F;
            if (var3 != null) {
               if (var6 >= 1.0F) {
                  var4.remove();
                  if (var3 != null) {
                     break label43;
                  }
               }

               var13 = 1.0F;
               var10001 = var6;
            }

            float var7 = var13 - var10001;
            int var8 = 0;

            while (var8 < 3) {
               float var9 = Math.max(0.0F, var6 - var8 * 0.08F);
               float var10 = 0.5F + var9 * 6.0F;
               double var11 = -var9 * 3.0F * (var8 + 1) * 0.5;
               this.fn1(
                  var5[0] + var5[3] * var11,
                  var5[1] + var5[4] * var11,
                  var5[2] + var5[5] * var11,
                  var5[3],
                  var5[4],
                  var5[5],
                  var10,
                  0.6F - var8 * 0.15F,
                  UtilHelper3_2.fn2(-1379073, var7 * (0.7F - var8 * 0.2F)),
                  48
               );
               var8++;
               if (var3 == null) {
                  break label43;
               }

               if (var3 == null) {
                  break;
               }
            }

            WorldFxRenderer.fn2(NetEnum2.field1, var5[0], var5[1], var5[2], 6.0F * (1.0F - var6) + 1.0F, 0.0F, UtilHelper3_2.fn2(-1, var7 * 0.6F), true);
         }

         if (var3 == null) {
            break;
         }
      }
   }

   private void fn1(float var1, double var2) {
      Module[] var10000 = Category.fn120();
      Iterator var5 = this.list3.iterator();
      double var6 = Math.min(3.0, var2 * 0.06);
      Module[] var4 = var10000;

      while (var5.hasNext()) {
         label21: {
            CoreHelper104 var8 = (CoreHelper104)var5.next();
            var8.floatVal1 += var1;
            float var13 = var8.floatVal1;
            float var10001 = var8.floatVal2;
            if (var4 != null) {
               if (var8.floatVal1 >= var8.floatVal2) {
                  var5.remove();
                  if (var4 != null) {
                     break label21;
                  }
               }

               var13 = (float)Math.sin(var8.floatVal1 / var8.floatVal2 * Math.PI);
               var10001 = 0.6F;
            }

            float var9 = var13 * var10001;
            double[] var10 = new double[]{var8.doubleVal1 - var8.doubleVal4 * var6, var8.doubleVal1};
            double[] var11 = new double[]{var8.doubleVal2 - var8.doubleVal5 * var6, var8.doubleVal2};
            double[] var12 = new double[]{var8.doubleVal3 - var8.doubleVal6 * var6, var8.doubleVal3};
            WorldFxRenderer.fn1(var10, var11, var12, 2, new float[]{0.005F, 0.04F}, new int[]{16777215, UtilHelper3_2.fn2(-1, var9)}, NetEnum2.field2);
         }

         if (var4 == null) {
            break;
         }
      }
   }

   private void fn7(double var1) {
      Module[] var10000 = Category.fn120();
      Iterator var4 = this.list4.iterator();
      Module[] var3 = var10000;

      label35:
      while (var4.hasNext()) {
         label40: {
            double[] var5 = (double[])var4.next();
            float var6 = (float)((var1 - var5[3]) / 0.8);
            float var15 = var6;
            if (var3 != null) {
               if (var6 >= 1.0F) {
                  var4.remove();
                  if (var3 != null) {
                     break label40;
                  }
               }

               var15 = (float)var5[4];
            }

            float var7 = var15;
            float var8 = 1.0F - var6;
            int var9 = this.field14.fn50(var6);
            WorldFxRenderer.fn1(
               var5[0], var5[1] + 0.05, var5[2], (0.5F + var6 * 4.0F) * (0.7F + var7 * 0.4F), 0.5F, UtilHelper3_2.fn2(var9, var8 * 0.7F), NetEnum2.field1, 0.0F
            );
            WorldFxRenderer.fn1(
               var5[0],
               var5[1] + 0.051,
               var5[2],
               (0.5F + var6 * 4.0F) * (0.7F + var7 * 0.4F),
               0.12F,
               UtilHelper3_2.fn2(UtilHelper3_2.fn1(var9, -1, 0.5F), var8),
               NetEnum2.field2,
               0.0F
            );
            int var10 = 0;

            while (var10 < 10) {
               double var11 = var10 * Math.PI / 5.0;
               double var13 = 0.4 + var6 * 2.5 * (0.7 + var7 * 0.3);
               WorldFxRenderer.fn2(
                  NetEnum2.field1,
                  var5[0] + Math.cos(var11) * var13,
                  var5[1] + 0.2 + var6 * 0.4,
                  var5[2] + Math.sin(var11) * var13,
                  0.8F + var6,
                  0.0F,
                  UtilHelper3_2.fn2(-4673376, var8 * 0.4F),
                  false
               );
               var10++;
               if (var3 == null) {
                  continue label35;
               }

               if (var3 == null) {
                  break;
               }
            }
         }

         if (var3 == null) {
            break;
         }
      }
   }
}
