package sakura.module;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_3486;
import net.minecraft.class_3610;
import net.minecraft.class_2338.class_2339;
import sakura.core.Category;
import sakura.core.CoreHelper104;
import sakura.core.CoreHelper24;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3;
import sakura.util.UtilHelper3_2;

public class WaterFX extends ModuleHelper37 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Ripple Style", "Rings", "Rings", "Glow", "Both"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Ripple Rate", 1.0, 0.2, 4.0, 0.1, "x"));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Ripple Size", 1.4, 0.5, 4.0, 0.1));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Ripple Life", 1.2, 0.4, 3.0, 0.1, "s"));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Splash On Enter", true));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Splash Drops", 24.0, 4.0, 80.0, 2.0));
   private final EventHelper2 field7 = this.fn1(new EventHelper2("Swim Wake", true));
   private final EventHelper2 field8 = this.fn1(new EventHelper2("Drips", true));
   private final EventHelper2 field9 = this.fn1(new EventHelper2("Rain Ripples", true));
   private final EventHelper2 field10 = this.fn1(new EventHelper2("Other Players", true));
   private final ColorSetting field11 = this.fn1(new ColorSetting("Color", -6301441, false));
   private final List<CoreHelper24> list1 = new ArrayList<>();
   private final List<CoreHelper104> list2 = new ArrayList<>();
   private final Map<Integer, double[]> map1 = new HashMap<>();
   private final Map<Integer, Boolean> map2 = new HashMap<>();
   private final Random field12 = new Random();
   private double doubleVal1;

   public WaterFX() {
      super("Water FX", "Water ripples, splashes and swimming wakes", Category.field1, SubCategory.field29);
      this.field6.fn1(this.field5::fn705);
   }

   @Override
   public void fn76() {
      this.list1.clear();
      this.list2.clear();
      this.map1.clear();
      this.map2.clear();
   }

   private double fn10(double var1, double var3, double var5) {
      Module[] var7 = Category.fn120();
      if (mcObj1.field_1687 == null) {
         return Double.NaN;
      } else {
         class_2339 var8 = new class_2339();
         int var9 = (int)Math.ceil(var3) + 1;
         int var10 = var9;

         while (var10 >= (int)Math.floor(var3) - 2) {
            var8.method_10103((int)Math.floor(var1), var10, (int)Math.floor(var5));
            class_3610 var11 = mcObj1.field_1687.method_8316(var8);
            if (var7 != null) {
               if (var11.method_15767(class_3486.field_15517)) {
                  return var10 + var11.method_15763(mcObj1.field_1687, var8);
               }

               var10--;
            }

            if (var7 == null) {
               break;
            }
         }

         return Double.NaN;
      }
   }

   @Override
   public void fn75() {
      WaterFX var24 = null;
      java.util.List var26 = null;
      Boolean var21 = null;
      float var23 = 0.0F;
      float var25 = 0.0F;
      Module[] var1 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var1 != null) {
         if (mcObj1.field_1687 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      if (var1 != null) {
         if (var10000.field_1724 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      Iterator var2 = var10000.field_1687.method_18456().iterator();

      label170: {
         label171: {
            label153:
            while (true) {
               if (var2.hasNext()) {
                  class_1657 var3 = (class_1657)var2.next();
                  if (var1 == null) {
                     break;
                  }

                  label174: {
                     label147: {
                        if (var1 != null) {
                           if (var3 != mcObj1.field_1724) {
                              var21 = this.field10.fn705();
                              if (var1 != null) {
                                 if (!(var21 )) {
                                    break label174;
                                 }

                                 double var27;
                                 var21 = ((var27 = var3.method_5858(mcObj1.field_1724) - 2304.0) == 0.0 ? 0 : (var27 < 0.0 ? -1 : 1)) > 0;
                              }

                              if (var1 == null) {
                                 break label147;
                              }

                              if (var21) {
                                 break label174;
                              }
                           }
                        }

                        var21 = this.map2.getOrDefault(var3.method_5628(), false);
                     }

                     int var4 = ((((var21) ? 1 : 0)));
                     byte var5 = (byte)((var3.method_5799()) ? 1 : 0);
                     this.map2.put(var3.method_5628(), Boolean.valueOf(var5 != 0));
                     double var6 = this.fn10(var3.method_23317(), var3.method_23318() + 0.2, var3.method_23321());
                     int var22 = ((Double.isNaN(var6)) ? 1 : 0);
                     if (var1 != null) {
                        if (var22 != 0) {
                           var6 = var3.method_23318();
                        }

                        var22 = var5;
                     }

                     label137:
                     if (var1 != null) {
                        if (var22 != var4) {
                           var22 = ((this.field5.fn705()) ? 1 : 0);
                           if (var1 == null) {
                              break label137;
                           }

                           if (var22 != 0) {
                              double var28;
                              var22 = (var28 = Math.abs(var3.method_18798().field_1351) - 0.05) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1);
                              if (var1 == null) {
                                 break label137;
                              }

                              if (var22 > 0) {
                                 this.fn2(
                                    var3.method_23317(), var6, var3.method_23321(), (float)Math.min(2.0, Math.abs(var3.method_18798().field_1351) * 4.0 + 0.5)
                                 );
                                 this.fn1(var3.method_23317(), var6, var3.method_23321(), 1.5F);
                              }
                           }
                        }

                        var22 = var5;
                     }

                     label106:
                     if (var22 != 0) {
                        double[] var8 = this.map1.computeIfAbsent(var3.method_5628(), var1x -> new double[]{var3.method_23317(), var3.method_23321(), 0.0});
                        double var9 = Math.hypot(var3.method_23317() - var8[0], var3.method_23321() - var8[1]);
                        var8[2] += var9;
                        var8[0] = var3.method_23317();
                        var8[1] = var3.method_23321();
                        double var11 = 0.5 / this.field2.fn718();
                        double var29;
                        var23 = (var29 = var8[2] - var11) == 0.0 ? 0 : (var29 < 0.0 ? -1 : 1);
                        label126:
                        if (var1 != null) {
                           if (var23 >= 0) {
                              var8[2] = 0.0;
                              this.fn1(var3.method_23317(), var6, var3.method_23321(), 0.7F + (float)Math.min(1.5, var9 * 4.0));
                              var23 = ((this.field7.fn705()) ? 1.0F : 0.0F);
                              if (var1 == null) {
                                 break label126;
                              }

                              if (var23 != 0) {
                                 double var30;
                                 var23 = (var30 = var9 - 0.02) == 0.0 ? 0 : (var30 < 0.0 ? -1 : 1);
                                 if (var1 == null) {
                                    break label126;
                                 }

                                 if (var23 > 0) {
                                    double var13 = Math.atan2(var3.method_23321() - var8[1] + 1.0E-9, var3.method_23317() - var8[0] + 1.0E-9);
                                    this.fn1(var3.method_23317() - Math.cos(var13) * 0.4, var6, var3.method_23321() - Math.sin(var13) * 0.4, 0.5F);
                                 }
                              }
                           }

                           var23 = ((this.field8.fn705()) ? 1.0F : 0.0F);
                        }

                        label176: {
                           if (var1 != null) {
                              if (var23 == 0) {
                                 break label106;
                              }

                              var24 = this;
                              if (var1 == null) {
                                 break label176;
                              }

                              float var31;
                              var23 = (var31 = this.field12.nextFloat() - 0.15F) == 0.0F ? 0 : (var31 < 0.0F ? -1 : 1);
                           }

                           if (var23 >= 0) {
                              break label106;
                           }

                           var24 = this;
                        }

                        var24.fn4(var3.method_23317() + (this.field12.nextDouble() - 0.5), var6 + 0.6, var3.method_23321() + (this.field12.nextDouble() - 0.5));
                     }
                  }

                  if (var1 != null) {
                     continue;
                  }
               }

               var25 = ((this.field9.fn705()) ? 1.0F : 0.0F);
               if (var1 == null) {
                  break label171;
               }

               if (var25 != 0) {
                  float var32;
                  var25 = (var32 = mcObj1.field_1687.method_8430(1.0F) - 0.1F) == 0.0F ? 0 : (var32 < 0.0F ? -1 : 1);
                  if (var1 == null) {
                     break label171;
                  }

                  if (var25 > 0) {
                     this.doubleVal1 += 0.05;
                     int var15 = (int)(mcObj1.field_1687.method_8430(1.0F) * 3.0F);
                     int var16 = 0;

                     while (var16 < var15) {
                        double var17 = mcObj1.field_1724.method_23317() + (this.field12.nextDouble() - 0.5) * 12.0;
                        double var18 = mcObj1.field_1724.method_23321() + (this.field12.nextDouble() - 0.5) * 12.0;
                        double var19 = this.fn10(var17, mcObj1.field_1724.method_23318() + 3.0, var18);
                        if (var1 != null) {
                           var25 = ((Double.isNaN(var19)) ? 1.0F : 0.0F);
                           if (var1 == null) {
                              break label171;
                           }

                           if (var25 == 0) {
                              this.fn1(var17, var19, var18, 0.4F);
                           }

                           var16++;
                        }

                        if (var1 == null) {
                           break label153;
                        }
                     }
                  }
               }
               break;
            }

            if (var1 == null) {
               break label170;
            }

            var25 = this.map1.size();
         }

         if (var25 <= 64) {
            return;
         }
      }

      this.map1.clear();
   }

   private void fn1(double var1, double var3, double var5, float var7) {
      CoreHelper24 var9 = new CoreHelper24();
      var9.doubleVal1 = var1;
      var9.doubleVal2 = var3 + 0.02;
      Module[] var10000 = Category.fn120();
      var9.doubleVal3 = var5;
      var9.doubleVal4 = UtilHelper1.fn19();
      Module[] var8 = var10000;
      var9.floatVal1 = this.field3.fn718() * var7;
      var9.floatVal2 = var7;
      this.list1.add(var9);

      while (this.list1.size() > Math.min(200, Performance.fn118())) {
         this.list1.remove(0);
         if (var8 == null) {
            break;
         }
      }
   }

   private void fn2(double var1, double var3, double var5, float var7) {
      Module[] var10000 = Category.fn120();
      int var9 = (int)(this.field6.fn719() * Math.min(2.0F, var7));
      int var10 = 0;
      Module[] var8 = var10000;

      while (var10 < var9) {
         CoreHelper104 var11 = new CoreHelper104();
         var11.field1 = NetEnum2.field2;
         var11.doubleVal1 = var1 + (this.field12.nextDouble() - 0.5) * 0.4;
         var11.doubleVal2 = var3;
         var11.doubleVal3 = var5 + (this.field12.nextDouble() - 0.5) * 0.4;
         double var12 = this.field12.nextDouble() * Math.PI * 2.0;
         double var14 = (1.0 + this.field12.nextDouble() * 2.5) * var7;
         var11.doubleVal4 = Math.cos(var12) * var14;
         var11.doubleVal6 = Math.sin(var12) * var14;
         var11.doubleVal5 = 2.5 + this.field12.nextDouble() * 3.0 * var7;
         var11.floatVal2 = 0.5F + this.field12.nextFloat() * 0.5F;
         var11.floatVal3 = 0.06F + this.field12.nextFloat() * 0.08F;
         var11.floatVal6 = (float)var3;
         this.list2.add(var11);
         var10++;
         if (var8 == null) {
            return;
         }

         if (var8 == null) {
            break;
         }
      }

      while (this.list2.size() > Math.min(400, Performance.fn118())) {
         this.list2.remove(0);
         if (var8 == null) {
            return;
         }
      }
   }

   private void fn4(double var1, double var3, double var5) {
      CoreHelper104 var7 = new CoreHelper104();
      var7.field1 = NetEnum2.field2;
      var7.doubleVal1 = var1;
      var7.doubleVal2 = var3;
      var7.doubleVal3 = var5;
      var7.doubleVal5 = 1.0 + this.field12.nextDouble();
      var7.floatVal2 = 0.7F;
      var7.floatVal3 = 0.05F + this.field12.nextFloat() * 0.05F;
      var7.floatVal6 = 0.0F;
      this.list2.add(var7);
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      double var26 = 0.0;
      int var21 = 0;
      int var22 = 0;
      float var23 = 0.0F;
      byte var24 = 0;
      Module[] var10000 = Category.fn120();
      double var4 = UtilHelper1.fn19();
      Module[] var3 = var10000;
      float var6 = this.field4.fn718();
      int var20 = ((UtilHelper3.fn28()) ? 1 : 0);
      if (var3 != null) {
         var20 = var20 != 0 ? UtilHelper3.fn4(0.0F) : this.field11.fn722();
      }

      int var7;
      var7 = var20;
      var21 = ((this.field1.fn98("Glow")) ? 1 : 0);
      label128:
      if (var3 != null) {
         if (var21 == 0) {
            var21 = ((this.field1.fn98("Both")) ? 1 : 0);
            if (var3 == null) {
               break label128;
            }

            if (var21 == 0) {
               var21 = 0;
               break label128;
            }
         }

         var21 = 1;
      }

      byte var8;
      var8 = (byte)((byte)(var21));
      var22 = ((this.field1.fn98("Rings")) ? 1 : 0);
      label120:
      if (var3 != null) {
         if (var22 == 0) {
            var22 = ((this.field1.fn98("Both")) ? 1 : 0);
            if (var3 == null) {
               break label120;
            }

            if (var22 == 0) {
               var22 = 0;
               break label120;
            }
         }

         var22 = 1;
      }

      byte var9 = (byte)((byte)(var22));
      Iterator var10 = this.list1.iterator();

      while (true) {
         if (var10.hasNext()) {
            CoreHelper24 var11 = (CoreHelper24)var10.next();
            float var12 = (float)((var4 - var11.doubleVal4) / var6);
            var23 = var12;
            if (var3 == null) {
               break;
            }

            label133: {
               float var10001 = 1.0F;
               if (var3 != null) {
                  if (var12 >= 1.0F) {
                     var10.remove();
                     if (var3 != null) {
                        break label133;
                     }
                  }

                  var23 = 0.1F;
                  var10001 = var12 * var11.floatVal1;
               }

               float var13;
               float var14;
               var13 = var23 + var10001;
               var14 = (1.0F - var12) * (1.0F - var12);
               var24 = var9;
               label104:
               if (var3 != null) {
                  if (var9 != 0) {
                     WorldFxRenderer.fn1(
                        var11.doubleVal1,
                        var11.doubleVal2,
                        var11.doubleVal3,
                        var13,
                        0.06F + 0.02F * var11.floatVal2,
                        UtilHelper3_2.fn2(UtilHelper3_2.fn1(var7, -1, 0.4F), var14 * 0.8F),
                        NetEnum2.field2,
                        0.0F
                     );
                     float var28;
                     var24 = (byte)((byte)((var28 = var12 - 0.6F) == 0.0F ? 0 : (var28 < 0.0F ? -1 : 1)));
                     if (var3 == null) {
                        break label104;
                     }

                     if (var24 < 0) {
                        WorldFxRenderer.fn1(
                           var11.doubleVal1,
                           var11.doubleVal2,
                           var11.doubleVal3,
                           var13 * 0.6F,
                           0.04F,
                           UtilHelper3_2.fn2(var7, var14 * 0.5F),
                           NetEnum2.field2,
                           0.0F
                        );
                     }
                  }

                  var24 = var8;
               }

               if (var24 != 0) {
                  WorldFxRenderer.fn3(
                     NetEnum2.field10, var11.doubleVal1, var11.doubleVal2, var11.doubleVal3, var13 * 2.2F, 0.0F, UtilHelper3_2.fn2(var7, var14 * 0.4F), true
                  );
               }
            }

            if (var3 != null) {
               continue;
            }
         }

         var23 = UtilHelper1.fn18();
         break;
      }

      float var16 = var23;
      Iterator var17 = this.list2.iterator();

      while (var17.hasNext()) {
         label135: {
            CoreHelper104 var18;
            label84: {
               var18 = (CoreHelper104)var17.next();
               int var25 = ((var18.fn1(var16, 9.0F, false)) ? 1 : 0);
               if (var3 != null) {
                  if (var25 == 0) {
                     var17.remove();
                     if (var3 != null) {
                        break label135;
                     }
                  }

                  var26 = var18.doubleVal5;
                  if (var3 == null) {
                     break label84;
                  }

                  double var29;
                  var25 = (var29 = var18.doubleVal5 - 0.0) == 0.0 ? 0 : (var29 < 0.0 ? -1 : 1);
               }

               var26 = var25 < 0 ? this.fn10(var18.doubleVal1, var18.doubleVal2 + 1.0, var18.doubleVal3) : Double.NaN;
            }

            label74: {
               double var19 = var26;
               int var27 = ((Double.isNaN(var19)) ? 1 : 0);
               if (var3 != null) {
                  if (var27 != 0) {
                     break label74;
                  }

                  double var30;
                  var27 = (var30 = var18.doubleVal2 - (var19 + 0.05)) == 0.0 ? 0 : (var30 < 0.0 ? -1 : 1);
               }

               if (var27 <= 0) {
                  this.fn1(var18.doubleVal1, var19, var18.doubleVal3, 0.3F);
                  var17.remove();
                  if (var3 != null) {
                     break label135;
                  }
               }
            }

            WorldFxRenderer.fn2(
               NetEnum2.field2,
               var18.doubleVal1,
               var18.doubleVal2,
               var18.doubleVal3,
               var18.floatVal3,
               0.0F,
               UtilHelper3_2.fn2(UtilHelper3_2.fn1(var7, -1, 0.5F), var18.fn345()),
               true
            );
         }

         if (var3 == null) {
            break;
         }
      }
   }
}
