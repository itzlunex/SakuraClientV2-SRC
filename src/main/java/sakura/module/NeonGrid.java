package sakura.module;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_746;
import net.minecraft.class_2338.class_2339;
import sakura.core.Category;
import sakura.core.CoreRecord13;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.EventHelper4;
import sakura.event.NumberSetting;
import sakura.math.SakuraBootstrap;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3;
import sakura.util.UtilHelper3_2;

public class NeonGrid extends ModuleHelper60 {
   public static NeonGrid field1;
   private final EventHelper3 field2 = this.fn1(
      new EventHelper3(
         "Style",
         "Grid",
         "Grid",
         "Dots",
         "Grid + Dots",
         "Tiles",
         "Plasma",
         "Hex",
         "Circuit",
         "Rings",
         "Radar",
         "Synthwave",
         "Contour",
         "Network",
         "Waveform",
         "Voronoi",
         "Ripple Field"
      )
   );
   private final EventHelper4 field3 = this.fn1(new EventHelper4("Area"));
   private final NumberSetting field4 = this.field3.fn8(new NumberSetting("Radius", 9.0, 3.0, 24.0, 1.0));
   private final EventHelper3 field5 = this.field3.fn8(new EventHelper3("Shape", "Circle", "Circle", "Square", "Diamond"));
   private final NumberSetting field6 = this.field3.fn8(new NumberSetting("Cell Size", 1.0, 1.0, 4.0, 1.0, " b"));
   private final EventHelper3 field7 = this.field3.fn8(new EventHelper3("Height", "Terrain", "Terrain", "Flat", "Floating"));
   private final NumberSetting field8 = this.field3.fn8(new NumberSetting("Float Height", 0.4, 0.05, 3.0, 0.05));
   private final EventHelper4 field9 = this.fn1(new EventHelper4("Motion"));
   private final EventHelper2 field10 = this.field9.fn8(new EventHelper2("Pulse Waves", true));
   private final NumberSetting field11 = this.field9.fn8(new NumberSetting("Pulse Every", 1.6, 0.4, 6.0, 0.1, "s"));
   private final NumberSetting field12 = this.field9.fn8(new NumberSetting("Pulse Speed", 9.0, 2.0, 30.0, 1.0, " b/s"));
   private final EventHelper2 field13 = this.field9.fn8(new EventHelper2("Scan Line", false));
   private final EventHelper2 field14 = this.field9.fn8(new EventHelper2("Breathing", false));
   private final EventHelper2 field15 = this.field9.fn8(new EventHelper2("Flicker", false));
   private final EventHelper2 field16 = this.field9.fn8(new EventHelper2("Footstep Ripples", true));
   private final EventHelper2 field17 = this.field9.fn8(new EventHelper2("Hit Ripples", true));
   private final NumberSetting field18 = this.field9.fn8(new NumberSetting("Spin Speed", 1.0, 0.0, 5.0, 0.1, "x"));
   private final NumberSetting field19 = this.field9.fn8(new NumberSetting("Wave Height", 0.6, 0.0, 3.0, 0.05));
   private final EventHelper2 field20 = this.field9.fn8(new EventHelper2("Retro Sun", true));
   private final EventHelper4 field21 = this.fn1(new EventHelper4("Colors"));
   private final EventHelper3 field22 = this.field21
      .fn8(
         new EventHelper3(
            "Palette",
            "Synthwave",
            "Synthwave",
            "Theme",
            "Matrix",
            "Ocean",
            "Sunset",
            "Toxic",
            "Cyber",
            "Infrared",
            "Aurora",
            "Vapor",
            "Rainbow Flow",
            "Custom"
         )
      );
   private final EventHelper3 field23 = this.field21.fn8(new EventHelper3("Gradient By", "Distance", "Distance", "Angle", "Height"));
   private final ColorSetting field24 = this.field21.fn8(new ColorSetting("Color", -49680, false));
   private final ColorSetting field25 = this.field21.fn8(new ColorSetting("Far Color", -12716545, false));
   private final NumberSetting field26 = this.field21.fn8(new NumberSetting("Line Width", 0.045, 0.01, 0.15, 0.005));
   private final NumberSetting field27 = this.field21.fn8(new NumberSetting("Brightness", 0.8, 0.1, 1.0, 0.05));
   private final EventHelper2 field28 = this.field21.fn8(new EventHelper2("Glow Nodes", false));
   private final EventHelper2 field29 = this.field21.fn8(new EventHelper2("Glow Under Feet", true));
   private final EventHelper2 field30 = this.field21.fn8(new EventHelper2("Distance Fade", true));
   private final EventHelper4 field31 = this.fn1(new EventHelper4("Extra"));
   private final EventHelper2 field32 = this.field31.fn8(new EventHelper2("Light Beams", false));
   private final NumberSetting field33 = this.field31.fn8(new NumberSetting("Beam Height", 2.5, 0.5, 8.0, 0.5, " b"));
   private final EventHelper2 field34 = this.field31.fn8(new EventHelper2("React To Blocks", true));
   private final NumberSetting field35 = this.field31.fn8(new NumberSetting("Contour Step", 1.0, 1.0, 6.0, 1.0, " b"));
   private final NumberSetting field36 = this.field31.fn8(new NumberSetting("Node Density", 0.14, 0.03, 0.5, 0.01));
   private static int intVal1;
   private int[] arr1 = new int[0];
   private int intVal2 = -1;
   private int intVal3;
   private int intVal4;
   private int intVal5;
   private long longVal1 = -1L;
   private double doubleVal1;
   private double doubleVal2 = Double.NaN;
   private double doubleVal3;
   private final List<CoreRecord13> list1 = new ArrayList<>();
   private static long[] arr2;
   private static Integer[] arr3;

   public NeonGrid() {
      super("Neon Grid", "Neon ground effects with 15 styles, projected waves, beams and block reactions", Category.field2, SubCategory.field38);
      field1 = this;
      this.field24.fn1(() -> this.field22.fn98("Custom"));
      this.field25.fn1(() -> this.field22.fn98("Custom"));
      this.field8.fn1(() -> this.field7.fn98("Floating"));
      this.field11.fn1(this.field10::fn705);
      this.field12.fn1(this.field10::fn705);
      this.field18.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field2.fn98("Rings");
         if (var1 != null) {
            if (!var10000) {
               var10000 = this.field2.fn98("Radar");
               if (var1 == null) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = this.field2.fn98("Hex");
                  if (var1 == null) {
                     return var10000;
                  }

                  if (!var10000) {
                     var10000 = this.field2.fn98("Circuit");
                     if (var1 == null) {
                        return var10000;
                     }

                     if (!var10000) {
                        return false;
                     }
                  }
               }
            }

            var10000 = true;
         }

         return var10000;
      });
      this.field19.fn1(() -> this.field2.fn98("Synthwave"));
      this.field20.fn1(() -> this.field2.fn98("Synthwave"));
      this.field33.fn1(this.field32::fn705);
      this.field35.fn1(() -> this.field2.fn98("Contour"));
      this.field36.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field2.fn98("Network");
         if (var1 != null) {
            if (!var10000) {
               var10000 = this.field2.fn98("Voronoi");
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
   }

   @Override
   public String fn84() {
      return this.field2.fn724();
   }

   @Override
   public void fn76() {
      this.list1.clear();
      this.intVal2 = -1;
   }

   @Override
   public void fn75() {
      NeonGrid var8 = null;
      Module[] var1 = Category.fn120();
      class_746 var10000 = mcObj1.field_1724;
      if (var1 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1.field_1724;
      }

      double var4;
      double var2 = var10000.method_23317();
      var4 = mcObj1.field_1724.method_23321();
      var8 = this;
      label44:
      if (var1 != null) {
         if (!Double.isNaN(this.doubleVal2) && mcObj1.field_1724.method_24828()) {
            double var6 = Math.hypot(var2 - this.doubleVal2, var4 - this.doubleVal3);
            double var10;
            int var9 = (var10 = var6 - 3.0) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
            if (var1 != null) {
               if (var9 < 0) {
                  this.doubleVal1 += var6;
               }

               var8 = this;
               if (var1 == null) {
                  break label44;
               }

               var9 = ((this.field16.fn705()) ? 1 : 0);
            }

            if (var9 != 0) {
               var8 = this;
               if (var1 == null) {
                  break label44;
               }

               if (this.doubleVal1 > 1.3) {
                  this.doubleVal1 = 0.0;
                  this.list1.add(new CoreRecord13(var2, var4, UtilHelper1.fn19(), 0.6F));
               }
            }
         }

         this.doubleVal2 = var2;
         var8 = this;
      }

      var8.doubleVal3 = var4;

      while (this.list1.size() > 24) {
         this.list1.remove(0);
         if (var1 == null) {
            break;
         }
      }
   }

   @Override
   public void fn3(class_1297 var1) {
      Module[] var2 = Category.fn120();
      if (var2 != null && this.field17.fn705()) {
         this.list1.add(new CoreRecord13(var1.method_23317(), var1.method_23321(), UtilHelper1.fn19(), 1.2F));
      }
   }

   public static void fn1(double var0, double var2, float var4) {
      Module[] var5 = Category.fn120();
      NeonGrid var10000 = field1;
      if (var5 != null) {
         if (field1 == null) {
            return;
         }

         var10000 = field1;
      }

      boolean var6 = var10000.fn273();
      if (var5 != null) {
         if (!var6) {
            return;
         }

         var6 = field1.field34.fn705();
      }

      if (var5 != null) {
         if (!var6) {
            return;
         }

         field1.list1.add(new CoreRecord13(var0, var2, UtilHelper1.fn19(), var4));
      }

      while (field1.list1.size() > 24) {
         field1.list1.remove(0);
         if (var5 == null) {
            break;
         }
      }
   }

   private void fn17(int var1) {
      NeonGrid var20 = null;
      Module[] var2;
      int var3;
      int var4;
      int var5;
      int var16;
      label121: {
         int var10001;
         var3 = mcObj1.field_1724.method_31477();
         Module[] _op10000 = Category.fn120();
         var4 = mcObj1.field_1724.method_31478();
         var2 = _op10000;
         var5 = mcObj1.field_1724.method_31479();
         long var6 = mcObj1.field_1687.method_75260();
         var16 = var1;
         var10001 = this.intVal2;
         label120:
         if (var2 != null) {
            if (var1 == this.intVal2) {
               var16 = var3;
               var10001 = this.intVal3;
               if (var2 == null) {
                  break label120;
               }

               if (var3 == this.intVal3) {
                  var16 = var4;
                  var10001 = this.intVal4;
                  if (var2 == null) {
                     break label120;
                  }

                  if (var4 == this.intVal4) {
                     var16 = var5;
                     var10001 = this.intVal5;
                     if (var2 == null) {
                        break label120;
                     }

                     if (var5 == this.intVal5) {
                        long var23;
                        var16 = (var23 = var6 - this.longVal1 - 10L) == 0L ? 0 : (var23 < 0L ? -1 : 1);
                        if (var2 == null) {
                           break label121;
                        }

                        if (var16 < 0) {
                           return;
                        }
                     }
                  }
               }
            }

            this.intVal2 = var1;
            this.intVal3 = var3;
            this.intVal4 = var4;
            this.intVal5 = var5;
            this.longVal1 = var6;
            var16 = 2 * var1;
            var10001 = 1;
         }

         var16 += var10001;
      }

      int var8;
      label101: {
         var8 = var16;
         NeonGrid var17 = this;
         if (var2 != null) {
            if (this.arr1.length == var8 * var8) {
               break label101;
            }

            var17 = this;
         }

         var17.arr1 = new int[var8 * var8];
      }

      class_2339 var9 = new class_2339();
      int var10 = -var1;

      do {
         var16 = var10;
         int var22 = var1;

         label92:
         while (true) {
            if (var16 > var22) {
               return;
            }

            int var11 = -var1;

            while (true) {
               var16 = var11;

               int var12;
               label87: {
                  label86:
                  while (true) {
                     if (var16 > var1) {
                        break label92;
                     }

                     var12 = Integer.MIN_VALUE;
                     var16 = var10 * var10 + var11 * var11;
                     if (var2 != null) {
                        var22 = (var1 + 2) * (var1 + 2);
                        if (var2 == null) {
                           continue label92;
                        }

                        if (var16 > var22) {
                           var20 = this;
                           if (var2 == null) {
                              break label87;
                           }

                           if (this.field5.fn98("Circle")) {
                              break;
                           }
                        }

                        var16 = 3;
                     }

                     int var13 = var16;

                     while (true) {
                        if (var13 < -5) {
                           break label86;
                        }

                        var9.method_10103(var3 + var10, var4 + var13 - 1, var5 + var11);
                        class_2680 var14 = mcObj1.field_1687.method_8320(var9);
                        if (var2 != null) {
                           var16 = ((var14.method_26216()) ? 1 : 0);
                           if (var2 == null) {
                              break;
                           }

                           label77:
                           if (var16 != 0) {
                              var16 = ((mcObj1.field_1687.method_8320(var9.method_10084()).method_26220(mcObj1.field_1687, var9.method_10084()).method_1110()) ? 1 : 0);
                              if (var2 != null) {
                                 if (var16 == 0) {
                                    break label77;
                                 }

                                 var16 = var4 + var13;
                              }

                              var12 = var16;
                              if (var2 != null) {
                                 break label86;
                              }
                           }

                           var13--;
                        }

                        if (var2 == null) {
                           break label86;
                        }
                     }
                  }

                  var20 = this;
               }

               var20.arr1[(var10 + var1) * var8 + var11 + var1] = var12;
               var11++;
               if (var2 == null) {
                  break label92;
               }
            }
         }

         var10++;
      } while (var2 != null);
   }

   private int fn2(int var1, int var2, int var3) {
      Module[] var4 = Category.fn120();
      int var10000 = var1;
      int var10001 = -var3;
      if (var4 != null) {
         if (var1 < var10001) {
            return Integer.MIN_VALUE;
         }

         var10000 = var1;
         var10001 = var3;
      }

      if (var4 != null) {
         if (var10000 > var10001) {
            return Integer.MIN_VALUE;
         }

         var10000 = var2;
         var10001 = -var3;
      }

      if (var4 != null) {
         if (var10000 < var10001) {
            return Integer.MIN_VALUE;
         }

         var10000 = var2;
         if (var4 == null) {
            return var2;
         }

         var10001 = var3;
      }

      return var10000 <= var10001 ? this.arr1[(var1 + var3) * (2 * var3 + 1) + var2 + var3] : Integer.MIN_VALUE;
   }

   private double fn1(double var1, double var3, int var5, double var6) {
      Module[] var8 = Category.fn120();
      int var10000 = ((this.field7.fn98("Flat")) ? 1 : 0);
      if (var8 != null) {
         if (var10000 != 0) {
            return var6;
         }

         var10000 = this.fn2((int)Math.floor(var1) - this.intVal3, (int)Math.floor(var3) - this.intVal5, var5);
      }

      int var9 = var10000;
      var10000 = var9;
      if (var8 != null) {
         if (var9 == Integer.MIN_VALUE) {
            return Double.NaN;
         }

         var10000 = var9;
      }

      double var11 = var10000;
      NeonGrid var10001 = this;
      if (var8 != null) {
         if (!this.field7.fn98("Floating")) {
            return var11 + 0.015;
         }

         var10001 = this;
      }

      return var11 + var10001.field8.fn718();
   }

   private boolean fn2(double var1, double var3, float var5) {
      Module[] var6;
      int var9;
      String var7 = this.field5.fn724();
      Module[] _op10000 = Category.fn120();
      byte var8 = -1;
      var6 = _op10000;
      var9 = var7.hashCode();
      label63:
      if (var6 != null) {
         switch (var9) {
            case -1810807491:
               var9 = ((var7.equals("Square")) ? 1 : 0);
               if (var6 == null) {
                  break label63;
               }

               if (var9 == 0) {
                  break;
               }

               var8 = 0;
               if (var6 != null) {
                  break;
               }
            case -975259340:
               var9 = ((var7.equals("Diamond")) ? 1 : 0);
               if (var6 == null) {
                  break label63;
               }

               if (var9 != 0) {
                  var8 = 1;
               }
         }

         var9 = var8;
      }

      if (var6 != null) {
         switch (var9) {
            case 0:
               double var12;
               var9 = (var12 = Math.abs(var1) - var5) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
               if (var6 != null) {
                  if (var9 <= 0) {
                     double var13;
                     var9 = (var13 = Math.abs(var3) - var5) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
                     if (var6 == null) {
                        return (var9 != 0);
                     }

                     if (var9 <= 0) {
                        return true;
                     }
                  }

                  var9 = 0;
               }

               return (var9 != 0);
            case 1:
               double var11;
               var9 = (var11 = Math.abs(var1) + Math.abs(var3) - var5) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
               if (var6 != null) {
                  var9 = var9 <= 0 ? 1 : 0;
               }

               return (var9 != 0);
            default:
               double var10;
               var9 = (var10 = var1 * var1 + var3 * var3 - var5 * var5) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
         }
      }

      if (var6 != null) {
         var9 = var9 <= 0 ? 1 : 0;
      }

      return (var9 != 0);
   }

   private float fn3(double var1, double var3, float var5) {
      int var11;
      String var9 = this.field5.fn724();
      Module[] _op10000 = Category.fn120();
      byte var10 = -1;
      Module[] var6 = _op10000;
      var11 = var9.hashCode();
      label33:
      if (var6 != null) {
         switch (var11) {
            case -1810807491:
               var11 = ((var9.equals("Square")) ? 1 : 0);
               if (var6 == null) {
                  break label33;
               }

               if (var11 == 0) {
                  break;
               }

               var10 = 0;
               if (var6 != null) {
                  break;
               }
            case -975259340:
               var11 = ((var9.equals("Diamond")) ? 1 : 0);
               if (var6 == null) {
                  break label33;
               }

               if (var11 != 0) {
                  var10 = 1;
               }
         }

         var11 = var10;
      }
      double var7 = switch (var11) {
         case 0 -> Math.max(Math.abs(var1), Math.abs(var3));
         case 1 -> Math.abs(var1) + Math.abs(var3);
         default -> Math.sqrt(var1 * var1 + var3 * var3);
      };
      return (float)Math.min(1.0, var7 / var5);
   }

   private int fn1(float var1, double var2, double var4, double var6, double var8) {
      Module[] var10;
      String var12;
      byte var13;
      int var14;
      Module[] _op10000 = Category.fn120();
      var12 = this.field23.fn724();
      var13 = -1;
      var10 = _op10000;
      var14 = var12.hashCode();
      label163:
      if (var10 != null) {
         switch (var14) {
            case 63408307:
               var14 = ((var12.equals("Angle")) ? 1 : 0);
               if (var10 == null) {
                  break label163;
               }

               if (var14 == 0) {
                  break;
               }

               var13 = 0;
               if (var10 != null) {
                  break;
               }
            case -2137162425:
               var14 = ((var12.equals("Height")) ? 1 : 0);
               if (var10 == null) {
                  break label163;
               }

               if (var14 != 0) {
                  var13 = 1;
               }
         }

         var14 = var13;
      }
      float var11 = switch (var14) {
         case 0 -> (float)(Math.atan2(var4, var2) / (Math.PI * 2) + 0.5);
         case 1 -> (float)Math.max(0.0, Math.min(1.0, (var6 - var8 + 3.0) / 6.0));
         default -> var1;
      };
      var14 = ((UtilHelper3.fn28()) ? 1 : 0);
      if (var10 != null) {
         if (var14 != 0) {
            return UtilHelper3.fn4(var11 * 1.5F);
         }

         var12 = this.field22.fn724();
         var13 = -1;
         var14 = var12.hashCode();
      }

      label148:
      if (var10 != null) {
         switch (var14) {
            case 80774569:
               var14 = ((var12.equals("Theme")) ? 1 : 0);
               if (var10 == null) {
                  break label148;
               }

               if (var14 == 0) {
                  break;
               }

               var13 = 0;
               if (var10 != null) {
                  break;
               }
            case -1997372447:
               var14 = ((var12.equals("Matrix")) ? 1 : 0);
               if (var10 == null) {
                  break label148;
               }

               if (var14 == 0) {
                  break;
               }

               var13 = 1;
               if (var10 != null) {
                  break;
               }
            case 76007646:
               var14 = ((var12.equals("Ocean")) ? 1 : 0);
               if (var10 == null) {
                  break label148;
               }

               if (var14 == 0) {
                  break;
               }

               var13 = 2;
               if (var10 != null) {
                  break;
               }
            case -1807305034:
               var14 = ((var12.equals("Sunset")) ? 1 : 0);
               if (var10 == null) {
                  break label148;
               }

               if (var14 == 0) {
                  break;
               }

               var13 = 3;
               if (var10 != null) {
                  break;
               }
            case 81001239:
               var14 = ((var12.equals("Toxic")) ? 1 : 0);
               if (var10 == null) {
                  break label148;
               }

               if (var14 == 0) {
                  break;
               }

               var13 = 4;
               if (var10 != null) {
                  break;
               }
            case 65578041:
               var14 = ((var12.equals("Cyber")) ? 1 : 0);
               if (var10 == null) {
                  break label148;
               }

               if (var14 == 0) {
                  break;
               }

               var13 = 5;
               if (var10 != null) {
                  break;
               }
            case 245749985:
               var14 = ((var12.equals("Infrared")) ? 1 : 0);
               if (var10 == null) {
                  break label148;
               }

               if (var14 == 0) {
                  break;
               }

               var13 = 6;
               if (var10 != null) {
                  break;
               }
            case 1972453248:
               var14 = ((var12.equals("Aurora")) ? 1 : 0);
               if (var10 == null) {
                  break label148;
               }

               if (var14 == 0) {
                  break;
               }

               var13 = 7;
               if (var10 != null) {
                  break;
               }
            case 82423720:
               var14 = ((var12.equals("Vapor")) ? 1 : 0);
               if (var10 == null) {
                  break label148;
               }

               if (var14 == 0) {
                  break;
               }

               var13 = 8;
               if (var10 != null) {
                  break;
               }
            case 1242677656:
               var14 = ((var12.equals("Rainbow Flow")) ? 1 : 0);
               if (var10 == null) {
                  break label148;
               }

               if (var14 == 0) {
                  break;
               }

               var13 = 9;
               if (var10 != null) {
                  break;
               }
            case 2029746065:
               var14 = ((var12.equals("Custom")) ? 1 : 0);
               if (var10 == null) {
                  break label148;
               }

               if (var14 != 0) {
                  var13 = 10;
               }
         }

         var14 = var13;
      }

      if (var10 != null) {
         switch (var14) {
            case 0:
               return UtilHelper3_2.fn1(SakuraBootstrap.fn625().fn648(), SakuraBootstrap.fn625().fn649(), var11);
            case 1:
               return UtilHelper3_2.fn1(-6422608, -14708934, var11);
            case 2:
               return UtilHelper3_2.fn1(-12716545, -13673473, var11);
            case 3:
               return UtilHelper3_2.fn1(-19620, -49798, var11);
            case 4:
               return UtilHelper3_2.fn1(-2818243, -12714102, var11);
            case 5:
               return UtilHelper3_2.fn1(-16718337, -65368, var11);
            case 6:
               float var18;
               var14 = (var18 = var11 - 0.5F) == 0.0F ? 0 : (var18 < 0.0F ? -1 : 1);
               if (var10 != null) {
                  var14 = var14 < 0 ? UtilHelper3_2.fn1(-12976128, -49920, var11 * 2.0F) : UtilHelper3_2.fn1(-49920, -3936, (var11 - 0.5F) * 2.0F);
               }

               return var14;
            case 7:
               return UtilHelper3_2.fn1(-10682470, -5215233, var11);
            case 8:
               return UtilHelper3_2.fn1(-36906, -9443329, var11);
            case 9:
               return UtilHelper3_2.fn1((float)((var11 * 0.8 + UtilHelper1.fn19() * 0.1) % 1.0), 0.75F, 1.0F, 255);
            case 10:
               return UtilHelper3_2.fn1(this.field24.fn50(0.0F), this.field25.fn50(0.5F), var11);
            default:
               var14 = -49680;
         }
      }

      return UtilHelper3_2.fn1(var14, -12716545, var11);
   }

   private static float fn3(int var0, int var1, int var2) {
      int var3 = var0 * 73856093 ^ var1 * 19349663 ^ var2 * 83492791;
      var3 ^= var3 >>> 13;
      var3 *= 1540483477;
      var3 ^= var3 >>> 15;
      return (var3 & 65535) / 65535.0F;
   }

   private float fn1(double var1, double var3, double var5, double var7, float var9, double var10, double var12, double var14) {
      float var39 = 0.0F;
      Module[] var16;
      float var22;
      float var23;
      float var24;
      NeonGrid var37;
      label87: {
         double var17 = var1 - var5;
         Module[] _op10000 = Category.fn120();
         double var19 = var3 - var7;
         float var21 = this.fn3(var17, var19, var9);
         var16 = _op10000;
         var22 = this.field30.fn705() ? (float)Math.pow(1.0F - var21, 1.3) : 1.0F - var21 * 0.3F;
         var23 = 0.0F;
         var24 = (float)Math.sqrt(var17 * var17 + var19 * var19);
         boolean var36 = this.field10.fn705();
         if (var16 != null) {
            if (var36) {
               float var25 = (float)(var10 % this.field11.fn718() * this.field12.fn718());
               var23 += Math.max(0.0F, 1.0F - Math.abs(var24 - var25) / 1.3F) * 1.4F;
            }

            var37 = this;
            if (var16 == null) {
               break label87;
            }

            var36 = this.field13.fn705();
         }

         if (var36) {
            double var33 = var17 * var12 + var19 * var14;
            double var27 = var10 * 6.0 % (2.0F * var9) - var9;
            var23 += (float)Math.max(0.0, 1.0 - Math.abs(var33 - var27) / 0.9) * 1.6F;
         }

         var37 = this;
      }

      Iterator var34 = var37.list1.iterator();

      while (true) {
         if (var34.hasNext()) {
            label71: {
               CoreRecord13 var26 = (CoreRecord13)var34.next();
               double var35 = var10 - var26.doubleVal3();
               double var38 = var35;
               double var10001 = 1.6;
               if (var16 != null) {
                  double var42;
                  var39 = (var42 = var35 - 1.6) == 0.0 ? 0 : (var42 < 0.0 ? -1 : 1);
                  if (var16 == null) {
                     break;
                  }

                  if (var39 > 0) {
                     break label71;
                  }

                  var38 = var1 - var26.doubleVal1();
                  var10001 = var3 - var26.doubleVal2();
               }

               double var29 = Math.hypot(var38, var10001);
               double var31 = var35 * 7.0;
               var23 += (float)(Math.max(0.0, 1.0 - Math.abs(var29 - var31) / 0.9) * (1.0 - var35 / 1.6) * 1.6 * var26.floatVal1());
            }

            if (var16 != null) {
               continue;
            }
         }

         var39 = ((this.field29.fn705()) ? 1.0F : 0.0F);
         break;
      }

      if (var16 != null) {
         if (var39 != 0) {
            var23 += Math.max(0.0F, 1.0F - var24 / 1.8F);
         }

         var39 = ((this.field14.fn705()) ? 1.0F : 0.0F);
      }

      if (var16 != null) {
         if (var39 != 0) {
            var22 *= 0.7F + 0.3F * (float)Math.sin(var10 * 1.6);
         }

         var39 = ((this.field15.fn705()) ? 1.0F : 0.0F);
      }

      if (var16 != null) {
         if (var39 == 0) {
            return var22 * this.field27.fn718() * (1.0F + var23);
         }

         float var40 = fn3((int)Math.floor(var1), (int)Math.floor(var3), (int)(var10 * 12.0));
         if (var16 == null) {
            return var40 * 0.04F;
         }

         float var43;
         var39 = (var43 = var40 - 0.04F) == 0.0F ? 0 : (var43 < 0.0F ? -1 : 1);
      }

      if (var39 < 0) {
         var22 *= 0.2F;
      }

      return var22 * this.field27.fn718() * (1.0F + var23);
   }

   private int fn7(int var1, float var2) {
      float var3 = Math.max(0.0F, var2 - this.field27.fn718());
      return UtilHelper3_2.fn2(UtilHelper3_2.fn1(var1, -1, Math.min(0.6F, var3 * 0.3F)), Math.min(1.0F, var2));
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      int var21 = 0;
      Module[] var3 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var3 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      if (var10000.field_1687 != null) {
         int var4;
         double var5;
         double var7;
         double var9;
         double var11;
         double var15;
         double var17;
         var4 = this.field4.fn719();
         this.fn17(var4);
         var5 = mcObj1.field_1724.method_30950(var2).field_1352;
         var7 = mcObj1.field_1724.method_30950(var2).field_1350;
         var9 = Math.floor(mcObj1.field_1724.method_23318() + 0.01) + 0.015;
         var11 = UtilHelper1.fn19();
         double var13 = Math.toRadians(mcObj1.field_1724.method_36454());
         var15 = -Math.sin(var13);
         var17 = Math.cos(var13);
         this.list1.removeIf(var2x -> {
            Module[] var3x = Category.fn120();
            double var4x;
            int var10000x = (var4x = var11 - var2x.doubleVal3() - 1.7) == 0.0 ? 0 : (var4x < 0.0 ? -1 : 1);
            if (var3x != null) {
               var10000x = var10000x > 0 ? 1 : 0;
            }

            return var10000x != 0;
         });
         String var19 = this.field2.fn724();
         byte var20 = -1;
         var21 = (byte)((byte)(var19.hashCode()));
         label83:
         if (var3 != null) {
            switch (var21) {
               case 72443:
                  var21 = (byte)((var19.equals("Hex")) ? 1 : 0);
                  if (var3 == null) {
                     break label83;
                  }

                  if (var21 == 0) {
                     break;
                  }

                  var20 = 0;
                  if (var3 != null) {
                     break;
                  }
               case 78965795:
                  var21 = (byte)((var19.equals("Rings")) ? 1 : 0);
                  if (var3 == null) {
                     break label83;
                  }

                  if (var21 == 0) {
                     break;
                  }

                  var20 = 1;
                  if (var3 != null) {
                     break;
                  }
               case 78717670:
                  var21 = (byte)((var19.equals("Radar")) ? 1 : 0);
                  if (var3 == null) {
                     break label83;
                  }

                  if (var21 == 0) {
                     break;
                  }

                  var20 = 2;
                  if (var3 != null) {
                     break;
                  }
               case -1301352427:
                  var21 = (byte)((var19.equals("Synthwave")) ? 1 : 0);
                  if (var3 == null) {
                     break label83;
                  }

                  if (var21 == 0) {
                     break;
                  }

                  var20 = 3;
                  if (var3 != null) {
                     break;
                  }
               case -1678773574:
                  var21 = (byte)((var19.equals("Contour")) ? 1 : 0);
                  if (var3 == null) {
                     break label83;
                  }

                  if (var21 == 0) {
                     break;
                  }

                  var20 = 4;
                  if (var3 != null) {
                     break;
                  }
               case -786828786:
                  var21 = (byte)((var19.equals("Network")) ? 1 : 0);
                  if (var3 == null) {
                     break label83;
                  }

                  if (var21 == 0) {
                     break;
                  }

                  var20 = 5;
                  if (var3 != null) {
                     break;
                  }
               case 668852061:
                  var21 = (byte)((var19.equals("Waveform")) ? 1 : 0);
                  if (var3 == null) {
                     break label83;
                  }

                  if (var21 == 0) {
                     break;
                  }

                  var20 = 6;
                  if (var3 != null) {
                     break;
                  }
               case -1992528846:
                  var21 = (byte)((var19.equals("Voronoi")) ? 1 : 0);
                  if (var3 == null) {
                     break label83;
                  }

                  if (var21 == 0) {
                     break;
                  }

                  var20 = 7;
                  if (var3 != null) {
                     break;
                  }
               case 859925258:
                  var21 = (byte)((var19.equals("Ripple Field")) ? 1 : 0);
                  if (var3 == null) {
                     break label83;
                  }

                  if (var21 != 0) {
                     var20 = 8;
                  }
            }

            var21 = var20;
         }

         switch (var21) {
            case 0:
               this.fn8(var4, var5, var7, var9, var11, var15, var17);
               if (var3 != null) {
                  break;
               }
            case 1:
               this.fn1(var4, var5, var7, var9, var11, var15, var17, false);
               if (var3 != null) {
                  break;
               }
            case 2:
               this.fn1(var4, var5, var7, var9, var11, var15, var17, true);
               if (var3 != null) {
                  break;
               }
            case 3:
               this.fn9(var4, var5, var7, var9, var11, var15, var17);
               if (var3 != null) {
                  break;
               }
            case 4:
               this.fn1(var4, var5, var7, var9, var11, var15, var17);
               if (var3 != null) {
                  break;
               }
            case 5:
               this.fn2(var4, var5, var7, var9, var11, var15, var17);
               if (var3 != null) {
                  break;
               }
            case 6:
               this.fn3(var4, var5, var7, var9, var11, var15, var17);
               if (var3 != null) {
                  break;
               }
            case 7:
               this.fn4(var4, var5, var7, var9, var11, var15, var17);
               if (var3 != null) {
                  break;
               }
            case 8:
               this.fn5(var4, var5, var7, var9, var11, var15, var17);
               if (var3 != null) {
                  break;
               }
            default:
               this.fn7(var4, var5, var7, var9, var11, var15, var17);
         }

         NeonGrid var22 = this;
         if (var3 != null) {
            if (!this.field32.fn705()) {
               return;
            }

            var22 = this;
         }

         var22.fn6(var4, var5, var7, var9, var11, var15, var17);
      }
   }

   private void fn1(int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      int var34 = 0;
      Module[] _op10000 = Category.fn120();
      float var15 = this.field26.fn718();
      int var16 = this.field35.fn719();
      int var17 = -var1;
      Module[] var14 = _op10000;

      label76:
      while (true) {
         int var33 = var17;

         label74:
         while (var33 <= var1) {
            int var18 = -var1;

            while (var18 <= var1) {
               int var19 = this.intVal3 + var17;
               int var20 = this.intVal5 + var18;
               double var21 = var19 + 0.5 - var2;
               double var23 = var20 + 0.5 - var4;
               label68:
               if (var14 != null) {
                  var33 = ((this.fn2(var21, var23, (float)var1)) ? 1 : 0);
                  if (var14 == null) {
                     continue label74;
                  }

                  if (var33 != 0) {
                     int var25 = this.fn2(var17, var18, var1);
                     if (var14 == null) {
                        break label68;
                     }

                     if (var25 != Integer.MIN_VALUE) {
                        int var26 = Math.floorDiv(var25, var16);
                        float var27 = this.fn1(var19 + 0.5, var20 + 0.5, var2, var4, (float)var1, var8, var10, var12);
                        if (var14 == null) {
                           break label68;
                        }

                        if (!(var27 < 0.02F)) {
                           double var28;
                           int var30;
                           var28 = var25 + 0.02;
                           var30 = this.fn7(this.fn1(this.fn3(var21, var23, (float)var1), var21, var23, var25, var6), var27);
                           int var31 = this.fn2(var17, var18 + 1, var1);
                           var34 = var31;
                           label58:
                           if (var14 != null) {
                              if (var31 != Integer.MIN_VALUE) {
                                 var34 = Math.floorDiv(var31, var16);
                                 if (var14 == null) {
                                    break label58;
                                 }

                                 if (var34 != var26) {
                                    WorldFxRenderer.fn2(
                                       var19, Math.max(var28, var31 + 0.02), var20 + 1, var19 + 1, Math.max(var28, var31 + 0.02), var20 + 1, var15, var30
                                    );
                                 }
                              }

                              var34 = this.fn2(var17 + 1, var18, var1);
                           }

                           int var32 = var34;
                           if (var14 == null) {
                              break label68;
                           }

                           label51:
                           if (var32 != Integer.MIN_VALUE) {
                              int var35 = Math.floorDiv(var32, var16);
                              int var10001 = var26;
                              if (var14 != null) {
                                 if (var35 == var26) {
                                    break label51;
                                 }

                                 var35 = var19;
                                 var10001 = 1;
                              }

                              WorldFxRenderer.fn2(
                                 var35 + var10001, Math.max(var28, var32 + 0.02), var20, var19 + 1, Math.max(var28, var32 + 0.02), var20 + 1, var15, var30
                              );
                           }
                        }
                     }
                  }

                  var18++;
               }

               if (var14 == null) {
                  break;
               }
            }

            var17++;
            if (var14 == null) {
               return;
            }
            continue label76;
         }

         return;
      }
   }

   private void fn2(int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      float var15 = this.field26.fn718();
      Module[] var10000 = Category.fn120();
      float var16 = this.field36.fn718();
      int var17 = -var1;
      Module[] var14 = var10000;

      label126:
      while (true) {
         int var39 = var17;

         label124:
         while (var39 <= var1) {
            int var18 = -var1;

            label121:
            while (true) {
               int var40 = var18;

               label119:
               while (true) {
                  if (var40 > var1) {
                     break label121;
                  }

                  float var45;
                  var39 = (var45 = fn3(this.intVal3 + var17, this.intVal5 + var18, 11) - var16) == 0.0F ? 0 : (var45 < 0.0F ? -1 : 1);
                  if (var14 == null) {
                     continue label124;
                  }

                  label116: {
                     label132: {
                        if (var14 != null) {
                           if (var39 >= 0) {
                              break label132;
                           }

                           var39 = this.intVal3 + var17;
                        }

                        int var19 = var39;
                        int var20 = this.intVal5 + var18;
                        double var21 = var19 + 0.5 - var2;
                        double var23 = var20 + 0.5 - var4;
                        if (var14 == null) {
                           break label116;
                        }

                        if (this.fn2(var21, var23, (float)var1)) {
                           double var25 = this.fn1(var19 + 0.5, var20 + 0.5, var1, var6);
                           if (var14 == null) {
                              break label116;
                           }

                           if (!Double.isNaN(var25)) {
                              float var27 = this.fn1(var19 + 0.5, var20 + 0.5, var2, var4, (float)var1, var8, var10, var12);
                              if (var14 == null) {
                                 break label116;
                              }

                              if (!(var27 < 0.02F)) {
                                 int var28 = this.fn7(this.fn1(this.fn3(var21, var23, (float)var1), var21, var23, var25, var6), var27);
                                 WorldFxRenderer.fn3(NetEnum2.field1, var19 + 0.5, var25 + 0.01, var20 + 0.5, 0.6F, 0.0F, UtilHelper3_2.fn2(var28, 0.5F), true);
                                 WorldFxRenderer.fn3(NetEnum2.field2, var19 + 0.5, var25 + 0.02, var20 + 0.5, 0.22F, 0.0F, var28, true);
                                 int[][] var29 = new int[][]{{3, 0}, {0, 3}, {2, 2}};
                                 int var30 = var29.length;
                                 int var31 = 0;

                                 label103:
                                 do {
                                    int var41 = var31;
                                    int var10001 = var30;

                                    label99:
                                    while (true) {
                                       if (var41 >= var10001) {
                                          break label103;
                                       }

                                       int[] var32 = var29[var31];
                                       var40 = 1;
                                       if (var14 == null) {
                                          continue label119;
                                       }

                                       int var33 = 1;

                                       while (true) {
                                          if (var33 > 4) {
                                             break label99;
                                          }

                                          int var34 = var17 + var32[0] * var33;
                                          int var35 = var18 + var32[1] * var33;
                                          if (var14 == null) {
                                             continue label103;
                                          }

                                          var41 = var34;
                                          var10001 = var1;
                                          if (var14 == null) {
                                             break;
                                          }

                                          if (var34 > var1) {
                                             break label99;
                                          }

                                          label136: {
                                             label137: {
                                                int var42 = var35;
                                                var10001 = var1;
                                                if (var14 != null) {
                                                   if (var35 > var1 && var14 != null) {
                                                      break label99;
                                                   }

                                                   if (var14 == null) {
                                                      break label137;
                                                   }

                                                   var42 = this.intVal3 + var34;
                                                   var10001 = this.intVal5 + var35;
                                                }

                                                if (!(fn3(var42, var10001, 11) < var16)) {
                                                   break label136;
                                                }
                                             }

                                             double var36 = this.fn1(this.intVal3 + var34 + 0.5, this.intVal5 + var35 + 0.5, var1, var6);
                                             if (var14 == null) {
                                                continue label103;
                                             }

                                             if (Double.isNaN(var36)) {
                                                break label99;
                                             }

                                             float var38 = (float)Math.max(
                                                0.0, 1.0 - Math.abs((fn3(var19, var20, var34 + var35) + var8 * 0.6) % 1.0 - 0.5) * 8.0
                                             );
                                             WorldFxRenderer.fn2(
                                                var19 + 0.5,
                                                var25 + 0.01,
                                                var20 + 0.5,
                                                this.intVal3 + var34 + 0.5,
                                                var36 + 0.01,
                                                this.intVal5 + var35 + 0.5,
                                                var15 * 0.7F,
                                                this.fn7(UtilHelper3_2.fn1(var28, -1, var38 * 0.7F), Math.min(1.0F, var27 * 0.6F + var38))
                                             );
                                             if (var14 != null) {
                                                break label99;
                                             }
                                          }

                                          var33++;
                                          if (var14 == null) {
                                             break label99;
                                          }
                                       }
                                    }

                                    var31++;
                                 } while (var14 != null);
                              }
                           }
                        }
                     }

                     var18++;
                  }

                  if (var14 == null) {
                     break label121;
                  }
                  break;
               }
            }

            var17++;
            if (var14 == null) {
               return;
            }
            continue label126;
         }

         return;
      }
   }

   private void fn3(int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      int var15 = Math.max(24, var1 * 6);
      Module[] _op10000 = Category.fn120();
      float var16 = this.field26.fn718();
      Module[] var14 = _op10000;
      double var17 = var6;
      int var19 = 0;

      label39:
      while (true) {
         int var46 = var19;

         label37:
         while (var46 < var15) {
            double var20 = var19 * Math.PI * 2.0 / var15;
            double var22 = Math.cos(var20);
            double var24 = Math.sin(var20);
            float var26 = 0.5F
               + 0.5F * (float)(Math.sin(var20 * 5.0 + var8 * 3.0) * 0.5 + Math.sin(var20 * 11.0 - var8 * 4.0) * 0.3 + Math.sin(var8 * 6.0 + var19) * 0.2);
            double var27 = var1 * (0.2 + 0.8 * var26);
            int var29 = Math.max(4, (int)var27);
            double[] var30 = new double[var29 + 1];
            double[] var31 = new double[var29 + 1];
            double[] var32 = new double[var29 + 1];
            float[] var33 = new float[var29 + 1];
            int[] var34 = new int[var29 + 1];
            int var35 = 0;

            while (var35 <= var29) {
               double var36;
               double var38;
               double var40;
               double var42;
               label31: {
                  var36 = var27 * var35 / var29;
                  var38 = var2 + var22 * var36;
                  var40 = var4 + var24 * var36;
                  var42 = this.fn1(var38, var40, var1, var17);
                  double var47 = var42;
                  if (var14 != null) {
                     var46 = ((Double.isNaN(var42)) ? 1 : 0);
                     if (var14 == null) {
                        continue label37;
                     }

                     if (var46 == 0) {
                        break label31;
                     }

                     var47 = var17;
                  }

                  var42 = var47;
               }

               float var44 = this.fn1(var38, var40, var2, var4, (float)var1, var8, var10, var12);
               float var45 = (float)(var36 / var1);
               var30[var35] = var38;
               var31[var35] = var42 + 0.02;
               var32[var35] = var40;
               var33[var35] = var16 * (1.2F - var45);
               var34[var35] = this.fn7(this.fn1(var45, var22, var24, var42, var17), var44 * (0.5F + var26));
               var35++;
               if (var14 == null) {
                  break;
               }
            }

            WorldFxRenderer.fn1(var30, var31, var32, var29 + 1, var33, var34, NetEnum2.field2);
            var19++;
            if (var14 == null) {
               return;
            }
            continue label39;
         }

         return;
      }
   }

   private void fn4(int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      int var33 = 0;
      Module[] _op10000 = Category.fn120();
      float var15 = this.field26.fn718();
      Module[] var14 = _op10000;
      int var16 = -var1;

      label84:
      while (true) {
         int var32 = var16;

         label82:
         while (var32 <= var1) {
            int var17 = -var1;

            while (var17 <= var1) {
               int var18 = this.intVal3 + var16;
               int var19 = this.intVal5 + var17;
               double var20 = var18 + 0.5 - var2;
               double var22 = var19 + 0.5 - var4;
               label76:
               if (var14 != null) {
                  var32 = ((this.fn2(var20, var22, (float)var1)) ? 1 : 0);
                  if (var14 == null) {
                     continue label82;
                  }

                  if (var32 != 0) {
                     double var24 = this.fn1(var18 + 0.5, var19 + 0.5, var1, var6);
                     if (var14 == null) {
                        break label76;
                     }

                     if (!Double.isNaN(var24)) {
                        int var26 = this.fn4(var18, var19, var1);
                        int var27 = this.fn4(var18, var19 + 1, var1);
                        int var28 = this.fn4(var18 + 1, var19, var1);
                        float var29 = this.fn1(var18 + 0.5, var19 + 0.5, var2, var4, (float)var1, var8, var10, var12);
                        if (var14 == null) {
                           break label76;
                        }

                        label69:
                        if (!(var29 < 0.02F)) {
                           int var31;
                           label92: {
                              float var30 = var26 % 97 / 97.0F;
                              var31 = this.fn7(this.fn1(var30, var20, var22, var24, var6), var29);
                              var33 = var27;
                              int var10001 = var26;
                              if (var14 != null) {
                                 if (var27 != var26) {
                                    WorldFxRenderer.fn2(var18, var24 + 0.02, var19 + 1, var18 + 1, var24 + 0.02, var19 + 1, var15, var31);
                                 }

                                 var33 = var28;
                                 if (var14 == null) {
                                    break label92;
                                 }

                                 var10001 = var26;
                              }

                              if (var33 != var10001) {
                                 WorldFxRenderer.fn2(var18 + 1, var24 + 0.02, var19, var18 + 1, var24 + 0.02, var19 + 1, var15, var31);
                              }

                              var33 = ((this.field28.fn705()) ? 1 : 0);
                           }

                           if (var14 != null) {
                              if (var33 == 0) {
                                 break label69;
                              }

                              var33 = var26;
                           }

                           if (var14 != null) {
                              if (var33 != this.fn5(var18, var19, var1)) {
                                 break label69;
                              }

                              float var34;
                              var33 = (var34 = var29 - 0.3F) == 0.0F ? 0 : (var34 < 0.0F ? -1 : 1);
                           }

                           if (var33 > 0) {
                              WorldFxRenderer.fn3(NetEnum2.field1, var18 + 0.5, var24 + 0.03, var19 + 0.5, 0.5F, 0.0F, UtilHelper3_2.fn2(var31, 0.5F), true);
                           }
                        }
                     }
                  }

                  var17++;
               }

               if (var14 == null) {
                  break;
               }
            }

            var16++;
            if (var14 == null) {
               return;
            }
            continue label84;
         }

         return;
      }
   }

   private int fn4(int var1, int var2, int var3) {
      int var5 = 0;
      double var6 = 1.0E18;
      int var8 = Math.max(3, (int)(1.0 / this.field36.fn718()));
      Module[] _op10000 = Category.fn120();
      int var9 = Math.floorDiv(var1, var8);
      int var10 = Math.floorDiv(var2, var8);
      Module[] var4 = _op10000;
      int var11 = -1;

      label42:
      while (true) {
         int var21 = var11;

         label39:
         while (var21 <= 1) {
            if (var4 == null) {
               return -1;
            }

            int var12 = -1;

            while (var12 <= 1) {
               int var13 = var9 + var11;
               int var14 = var10 + var12;
               double var15 = (var13 + fn3(var13, var14, 1)) * var8;
               double var17 = (var14 + fn3(var13, var14, 2)) * var8;
               double var19 = (var1 - var15) * (var1 - var15) + (var2 - var17) * (var2 - var17);
               if (var4 != null) {
                  double var23;
                  var21 = (var23 = var19 - var6) == 0.0 ? 0 : (var23 < 0.0 ? -1 : 1);
                  if (var4 == null) {
                     continue label39;
                  }

                  if (var21 < 0) {
                     var6 = var19;
                     var5 = var13 * 73856093 ^ var14 * 19349663;
                  }

                  var12++;
               }

               if (var4 == null) {
                  break;
               }
            }

            var11++;
            if (var4 != null) {
               continue label42;
            }
            break;
         }

         return var5;
      }
   }

   private int fn5(int var1, int var2, int var3) {
      return this.fn4(var1, var2, var3);
   }

   private void fn5(int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      Module[] _op10000 = Category.fn120();
      byte var15 = 5;
      float var16 = this.field26.fn718();
      int var17 = 0;
      Module[] var14 = _op10000;

      label49:
      while (true) {
         int var39 = var17;

         label47:
         while (var39 < var15) {
            double var18 = (var8 * 0.4 + (double)var17 / var15) % 1.0;
            double var20 = var18 * var1;
            if (var14 != null) {
               if (!(var20 < 0.5)) {
                  int var22 = (int)Math.max(24.0, var20 * 8.0);
                  float var23 = (float)Math.sin(var18 * Math.PI);
                  double[] var24 = new double[var22 + 1];
                  double[] var25 = new double[var22 + 1];
                  double[] var26 = new double[var22 + 1];
                  float[] var27 = new float[var22 + 1];
                  int[] var28 = new int[var22 + 1];
                  int var29 = 0;

                  while (var29 <= var22) {
                     double var30;
                     double var32;
                     double var34;
                     double var36;
                     label37: {
                        var30 = var29 * Math.PI * 2.0 / var22;
                        var32 = var2 + Math.cos(var30) * var20;
                        var34 = var4 + Math.sin(var30) * var20;
                        var36 = this.fn1(var32, var34, var1, var6);
                        double var40 = var36;
                        if (var14 != null) {
                           var39 = ((Double.isNaN(var36)) ? 1 : 0);
                           if (var14 == null) {
                              continue label47;
                           }

                           if (var39 == 0) {
                              break label37;
                           }

                           var40 = var6;
                        }

                        var36 = var40;
                     }

                     float var38 = this.fn1(var32, var34, var2, var4, (float)var1, var8, var10, var12) * var23;
                     var24[var29] = var32;
                     var25[var29] = var36 + 0.02;
                     var26[var29] = var34;
                     var27[var29] = var16;
                     var28[var29] = this.fn7(this.fn1((float)var18, Math.cos(var30), Math.sin(var30), var36, var6), var38);
                     var29++;
                     if (var14 == null) {
                        break;
                     }
                  }

                  WorldFxRenderer.fn1(var24, var25, var26, var22 + 1, var27, var28, NetEnum2.field2);
               }

               var17++;
            }

            if (var14 == null) {
               return;
            }
            continue label49;
         }

         return;
      }
   }

   private void fn6(int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      boolean var32 = false;
      byte var15 = 2;
      Module[] _op10000 = Category.fn120();
      float var16 = this.field33.fn718();
      Module[] var14 = _op10000;
      int var17 = -var1;

      while (var17 <= var1) {
         int var18 = -var1;

         while (true) {
            if (var18 <= var1) {
               int var19 = this.intVal3 + var17;
               int var20 = this.intVal5 + var18;
               double var21 = var19 + 0.5 - var2;
               double var23 = var20 + 0.5 - var4;
               var32 = this.fn2(var21, var23, (float)var1);
               if (var14 == null) {
                  break;
               }

               label38:
               if (var14 != null) {
                  if (var32) {
                     double var25 = this.fn1(var19 + 0.5, var20 + 0.5, var1, var6);
                     var32 = Double.isNaN(var25);
                     if (var14 == null) {
                        break label38;
                     }

                     if (!var32) {
                        float var27 = this.fn1(var19 + 0.5, var20 + 0.5, var2, var4, (float)var1, var8, var10, var12);
                        float var28 = var27 - this.field27.fn718();
                        float var33;
                        var32 = (((var33 = var28 - 0.35F) == 0.0F ? 0 : (var33 < 0.0F ? -1 : 1)) != 0);
                        if (var14 == null) {
                           break label38;
                        }

                        if (((var32 ? 1 : 0)) >= 0) {
                           int var29 = this.fn7(this.fn1(this.fn3(var21, var23, (float)var1), var21, var23, var25, var6), var27);
                           double var30 = var25 + var16 * Math.min(1.5F, var28);
                           WorldFxRenderer.fn1(
                              var19 + 0.4,
                              var25,
                              var20 + 0.5,
                              UtilHelper3_2.fn2(var29, 0.6F),
                              var19 + 0.6,
                              var25,
                              var20 + 0.5,
                              UtilHelper3_2.fn2(var29, 0.6F),
                              var19 + 0.6,
                              var30,
                              var20 + 0.5,
                              UtilHelper3_2.fn3(var29, 0),
                              var19 + 0.4,
                              var30,
                              var20 + 0.5,
                              UtilHelper3_2.fn3(var29, 0),
                              true
                           );
                           WorldFxRenderer.fn1(
                              var19 + 0.5,
                              var25,
                              var20 + 0.4,
                              UtilHelper3_2.fn2(var29, 0.6F),
                              var19 + 0.5,
                              var25,
                              var20 + 0.6,
                              UtilHelper3_2.fn2(var29, 0.6F),
                              var19 + 0.5,
                              var30,
                              var20 + 0.6,
                              UtilHelper3_2.fn3(var29, 0),
                              var19 + 0.5,
                              var30,
                              var20 + 0.4,
                              UtilHelper3_2.fn3(var29, 0),
                              true
                           );
                        }
                     }
                  }

                  var32 = (var18 + var15 != 0);
               }

               var18 = ((var32) ? 1 : 0);
               if (var14 != null) {
                  continue;
               }
            }

            var32 = (var17 + var15 != 0);
            break;
         }

         var17 = ((var32) ? 1 : 0);
         if (var14 == null) {
            break;
         }
      }
   }

   private void fn7(int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      sakura.net.NetEnum2 var61 = null;
      double var59 = 0.0;
      Module[] var14;
      int var15;
      float var16;
      String var17;
      int var48;
      Module[] _op10000 = Category.fn120();
      var15 = this.field6.fn719();
      var14 = _op10000;
      var16 = this.field26.fn718();
      var17 = this.field2.fn724();
      var48 = (byte)((var17.equals("Grid")) ? 1 : 0);
      label299:
      if (var14 != null) {
         if (var48 == 0) {
            var48 = (byte)((var17.equals("Grid + Dots")) ? 1 : 0);
            if (var14 == null) {
               break label299;
            }

            if (var48 == 0) {
               var48 = 0;
               break label299;
            }
         }

         var48 = 1;
      }

      byte var18;
      var18 = (byte)var48;
      var48 = (byte)((var17.equals("Dots")) ? 1 : 0);
      label291:
      if (var14 != null) {
         if (var48 == 0) {
            var48 = (byte)((var17.equals("Grid + Dots")) ? 1 : 0);
            if (var14 == null) {
               break label291;
            }

            if (var48 == 0) {
               var48 = (byte)0;
               break label291;
            }
         }

         var48 = (byte)1;
      }

      int var19 = var48;
      int var20 = -var1;

      label282:
      while (true) {
         var48 = (byte)((byte)(var20));

         label280:
         while (var48 <= var1) {
            int var21 = -var1;

            while (var21 <= var1) {
               int var22 = this.intVal3 + var20;
               int var23 = this.intVal5 + var21;
               double var24 = var22 + 0.5 - var2;
               double var26 = var23 + 0.5 - var4;
               label274:
               if (var14 != null) {
                  var48 = (byte)((this.fn2(var24, var26, (float)var1)) ? 1 : 0);
                  if (var14 == null) {
                     continue label280;
                  }

                  if (var48 != 0) {
                     double var28 = this.fn1(var22 + 0.5, var23 + 0.5, var1, var6);
                     if (var14 == null) {
                        break label274;
                     }

                     if (!Double.isNaN(var28)) {
                        float var30 = this.fn3(var24, var26, (float)var1);
                        float var31 = this.fn1(var22 + 0.5, var23 + 0.5, var2, var4, (float)var1, var8, var10, var12);
                        if (var14 == null) {
                           break label274;
                        }

                        label267:
                        if (!(var31 < 0.02F)) {
                           int var32 = this.fn7(this.fn1(var30, var24, var26, var28, var6), var31);
                           var48 = (byte)((byte)(Math.floorMod(var23, var15)));
                           if (var14 != null) {
                              var48 = (byte)((byte)(var48 == 0 ? 1 : 0));
                           }

                           int var33 = var48;
                           var48 = (byte)((byte)(Math.floorMod(var22, var15)));
                           if (var14 != null) {
                              var48 = (byte)((byte)(var48 == 0 ? 1 : 0));
                           }

                           int var34;
                           var34 = var48;
                           byte var36 = -1;
                           var48 = (byte)((byte)(var17.hashCode()));
                           label249:
                           if (var14 != null) {
                              switch (var48) {
                                 case 80810853:
                                    var48 = (byte)((var17.equals("Tiles")) ? 1 : 0);
                                    if (var14 == null) {
                                       break label249;
                                    }

                                    if (var48 == 0) {
                                       break;
                                    }

                                    var36 = 0;
                                    if (var14 != null) {
                                       break;
                                    }
                                 case -1901891230:
                                    var48 = (byte)((var17.equals("Plasma")) ? 1 : 0);
                                    if (var14 == null) {
                                       break label249;
                                    }

                                    if (var48 == 0) {
                                       break;
                                    }

                                    var36 = 1;
                                    if (var14 != null) {
                                       break;
                                    }
                                 case -1847355447:
                                    var48 = (byte)((var17.equals("Circuit")) ? 1 : 0);
                                    if (var14 == null) {
                                       break label249;
                                    }

                                    if (var48 != 0) {
                                       var36 = 2;
                                    }
                              }

                              var48 = var36;
                           }

                           if (var14 != null) {
                              switch (var48) {
                                 case 0:
                                    var48 = (byte)((byte)(var33));
                                    if (var14 != null) {
                                       if (var33 == 0) {
                                          break label267;
                                       }

                                       var48 = (byte)((byte)(var34));
                                    }

                                    if (var14 != null) {
                                       if (var48 == 0) {
                                          break label267;
                                       }

                                       var48 = (byte)((byte)(var15));
                                    }

                                    float var37 = var48 * 0.46F;
                                    double var38 = var22 + var15 / 2.0;
                                    double var40 = var23 + var15 / 2.0;
                                    WorldFxRenderer.fn1(
                                       var38 - var37,
                                       var28 - 0.01,
                                       var40 - var37,
                                       var38 + var37,
                                       var28,
                                       var40 + var37,
                                       UtilHelper3_2.fn2(var32, 0.35F),
                                       0,
                                       var32,
                                       var16
                                    );
                                    if (var14 != null) {
                                       break label267;
                                    }
                                 case 1:
                                    label237: {
                                       double var46 = var8 * 1.3;
                                       float var39 = (float)(
                                          (
                                                   Math.sin(var22 * 0.35 + var46)
                                                      + Math.sin(var23 * 0.31 - var46 * 0.8)
                                                      + Math.sin((var22 + var23) * 0.22 + var46 * 1.4)
                                                )
                                                / 6.0
                                             + 0.5
                                       );
                                       var48 = (byte)((UtilHelper3.fn28()) ? 1 : 0);
                                       if (var14 != null) {
                                          if (var48 != 0) {
                                             var48 = (byte)((byte)(UtilHelper3.fn4(var39 * 2.0F)));
                                             break label237;
                                          }

                                          var48 = (byte)((byte)(this.fn1(0.0F, 0.0, 0.0, var28, var6)));
                                       }

                                       var48 = (byte)((byte)(UtilHelper3_2.fn1(var48, this.fn1(1.0F, 0.0, 0.0, var28, var6), var39)));
                                    }

                                    int var47 = var48;
                                    int var41 = UtilHelper3_2.fn2(var47, Math.min(1.0F, var31) * 0.45F);
                                    WorldFxRenderer.fn1(
                                       var22 + 0.04,
                                       var28,
                                       var23 + 0.04,
                                       var41,
                                       var22 + 0.96,
                                       var28,
                                       var23 + 0.04,
                                       var41,
                                       var22 + 0.96,
                                       var28,
                                       var23 + 0.96,
                                       var41,
                                       var22 + 0.04,
                                       var28,
                                       var23 + 0.96,
                                       var41,
                                       true
                                    );
                                    if (var14 != null) {
                                       break label267;
                                    }
                                 case 2:
                                    this.fn1(var22, var23, var28, var20, var21, var1, var32, var31, var8, var16, var6);
                                    if (var14 != null) {
                                       break label267;
                                    }
                              }

                              var48 = var18;
                           }

                           label183:
                           if (var14 != null) {
                              if (var48 != 0) {
                                 var48 = (byte)((byte)(var33));
                                 if (var14 != null) {
                                    if (var33 != 0) {
                                       WorldFxRenderer.fn2(var22, var28, var23, var22 + 1, var28, var23, var16, var32);
                                    }

                                    var48 = (byte)((byte)(var34));
                                 }

                                 label213: {
                                    if (var14 != null) {
                                       if (var48 == 0) {
                                          break label213;
                                       }

                                       var48 = (byte)((byte)(var22));
                                    }

                                    WorldFxRenderer.fn2(var48, var28, var23, var22, var28, var23 + 1, var16, var32);
                                 }

                                 label207: {
                                    label312: {
                                       double var42 = this.fn1(var22 + 0.5, var23 + 1.5, var1, var6);
                                       var48 = (byte)((byte)(Math.floorMod(var23 + 1, var15)));
                                       if (var14 != null) {
                                          if (var48 != 0) {
                                             break label312;
                                          }

                                          var48 = (byte)((Double.isNaN(var42)) ? 1 : 0);
                                       }

                                       if (var14 != null) {
                                          if (var48 == 0) {
                                             var59 = Math.abs(var42 - var28);
                                             if (var14 == null) {
                                                break label207;
                                             }

                                             if (!(var59 > 0.01)) {
                                                break label312;
                                             }
                                          }

                                          var48 = (byte)((byte)(var22));
                                       }

                                       WorldFxRenderer.fn2(var48, var28, var23 + 1, var22 + 1, var28, var23 + 1, var16, var32);
                                    }

                                    var59 = this.fn1(var22 + 1.5, var23 + 0.5, var1, var6);
                                 }

                                 double var44 = var59;
                                 var48 = (byte)((byte)(Math.floorMod(var22 + 1, var15)));
                                 if (var14 == null) {
                                    break label183;
                                 }

                                 label191:
                                 if (var48 == 0) {
                                    var48 = (byte)((Double.isNaN(var44)) ? 1 : 0);
                                    if (var14 != null) {
                                       if (var48 == 0) {
                                          double var63;
                                          var48 = (byte)((byte)((var63 = Math.abs(var44 - var28) - 0.01) == 0.0 ? 0 : (var63 < 0.0 ? -1 : 1)));
                                          if (var14 == null) {
                                             break label183;
                                          }

                                          if (var48 <= 0) {
                                             break label191;
                                          }
                                       }

                                       var48 = (byte)((byte)(var22 + 1));
                                    }

                                    WorldFxRenderer.fn2(var48, var28, var23, var22 + 1, var28, var23 + 1, var16, var32);
                                 }
                              }

                              var48 = (byte)((byte)(var33));
                           }

                           if (var14 != null) {
                              if (var48 == 0) {
                                 break label267;
                              }

                              var48 = (byte)((byte)(var34));
                           }

                           if (var14 != null) {
                              if (var48 == 0) {
                                 break label267;
                              }

                              var48 = var19;
                           }

                           label168:
                           if (var14 != null) {
                              if (var48 == 0) {
                                 var48 = (byte)((this.field28.fn705()) ? 1 : 0);
                                 if (var14 != null) {
                                    if (var48 == 0) {
                                       break label267;
                                    }

                                    float var64;
                                    var48 = (byte)((byte)((var64 = var31 - 0.3F) == 0.0F ? 0 : (var64 < 0.0F ? -1 : 1)));
                                 }

                                 if (var14 == null) {
                                    break label168;
                                 }

                                 if (var48 <= 0) {
                                    break label267;
                                 }
                              }

                              var48 = var19;
                           }

                           int var62;
                           double var10001;
                           double var10002;
                           double var10003;
                           float var10004;
                           label154: {
                              var61 = var48 != 0 ? NetEnum2.field2 : NetEnum2.field1;
                              var10001 = var22;
                              var10002 = var28 + 0.002;
                              var10003 = var23;
                              var10004 = var19 != 0 ? 0.18F : 0.6F;
                              var62 = var19;
                              if (var14 != null) {
                                 if (var19 != 0) {
                                    var62 = var32;
                                    break label154;
                                 }

                                 var62 = var32;
                              }

                              var62 = UtilHelper3_2.fn2(var62, 0.5F);
                           }

                           WorldFxRenderer.fn3(var61, var10001, var10002, var10003, var10004, 0.0F, var62, true);
                        }
                     }
                  }

                  var21++;
               }

               if (var14 == null) {
                  break;
               }
            }

            var20++;
            if (var14 == null) {
               return;
            }
            continue label282;
         }

         return;
      }
   }

   private void fn1(int var1, int var2, double var3, int var5, int var6, int var7, int var8, float var9, double var10, float var12, double var13) {
      Module[] _op10000 = Category.fn120();
      float var16 = fn3(var1, var2, 1);
      Module[] var15 = _op10000;
      float var17 = fn3(var1, var2, 2);
      double var18 = var10 * 0.8 * Math.max(0.1, (double)this.field18.fn718());
      float var23;
      int var22 = (var23 = var16 - 0.38F) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
      if (var15 != null) {
         if (var22 < 0) {
            float var20 = (float)Math.max(0.0, 1.0 - Math.abs((fn3(var1, var2, 3) + var18) % 1.0 - 0.5) * 7.0);
            WorldFxRenderer.fn2(
               var1 + 0.5,
               var3,
               var2 + 0.5,
               var1 + 1.5,
               var3,
               var2 + 0.5,
               var12,
               this.fn7(UtilHelper3_2.fn1(var8, -1, var20 * 0.6F), Math.min(1.0F, var9 + var20))
            );
         }

         float var24;
         var22 = (var24 = var17 - 0.38F) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1);
      }

      if (var15 != null) {
         if (var22 < 0) {
            float var21 = (float)Math.max(0.0, 1.0 - Math.abs((fn3(var1, var2, 4) + var18) % 1.0 - 0.5) * 7.0);
            WorldFxRenderer.fn2(
               var1 + 0.5,
               var3,
               var2 + 0.5,
               var1 + 0.5,
               var3,
               var2 + 1.5,
               var12,
               this.fn7(UtilHelper3_2.fn1(var8, -1, var21 * 0.6F), Math.min(1.0F, var9 + var21))
            );
         }

         float var25;
         var22 = (var25 = fn3(var1, var2, 5) - 0.1F) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
      }

      if (var22 < 0) {
         WorldFxRenderer.fn3(NetEnum2.field10, var1 + 0.5, var3 + 0.002, var2 + 0.5, 0.38F, 0.0F, var8, true);
         WorldFxRenderer.fn3(NetEnum2.field2, var1 + 0.5, var3 + 0.003, var2 + 0.5, 0.16F, 0.0F, var8, true);
      }
   }

   private void fn8(int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      double var15 = 0.62 * this.field6.fn719();
      double var17 = Math.sqrt(3.0) * var15;
      double var19 = 1.5 * var15;
      float var21 = this.field26.fn718();
      int var22 = (int)Math.ceil(var1 / var19) + 1;
      int var23 = (int)Math.floor(var4 / var19);
      Module[] _op10000 = Category.fn120();
      double var24 = var8 * 0.05 * this.field18.fn718();
      Module[] var14 = _op10000;
      int var26 = var23 - var22;

      label82:
      while (true) {
         int var52 = var26;

         label80:
         while (var52 <= var23 + var22) {
            double var27 = var26 * var19;
            double var29 = (var26 & 1) == 0 ? 0.0 : var17 / 2.0;
            int var31 = (int)Math.floor((var2 - var29) / var17);
            int var32 = var31 - var22;

            while (var32 <= var31 + var22) {
               double var33 = var32 * var17 + var29;
               double var35 = var33 - var2;
               double var37 = var27 - var4;
               label74:
               if (var14 != null) {
                  var52 = ((this.fn2(var35, var37, (float)var1)) ? 1 : 0);
                  if (var14 == null) {
                     continue label80;
                  }

                  if (var52 != 0) {
                     double var39 = this.fn1(var33, var27, var1, var6);
                     if (var14 == null) {
                        break label74;
                     }

                     if (!Double.isNaN(var39)) {
                        float var41 = this.fn1(var33, var27, var2, var4, (float)var1, var8, var10, var12);
                        if (var14 == null) {
                           break label74;
                        }

                        label67:
                        if (!(var41 < 0.02F)) {
                           int var42 = this.fn7(this.fn1(this.fn3(var35, var37, (float)var1), var35, var37, var39, var6), var41);
                           double var43 = fn3(var32, var26, 7) < 0.08F ? 0.5 + 0.5 * Math.sin(var8 * 3.0 + var32) : 0.0;
                           int var45 = 0;

                           while (true) {
                              if (var45 < 6) {
                                 double var46 = (Math.PI / 6) + var45 * Math.PI / 3.0 + var24;
                                 double var48 = var46 + (Math.PI / 3);
                                 double var50 = var15 * 0.96;
                                 WorldFxRenderer.fn2(
                                    var33 + Math.cos(var46) * var50,
                                    var39,
                                    var27 + Math.sin(var46) * var50,
                                    var33 + Math.cos(var48) * var50,
                                    var39,
                                    var27 + Math.sin(var48) * var50,
                                    var21,
                                    var42
                                 );
                                 var45++;
                                 if (var14 == null) {
                                    break;
                                 }

                                 if (var14 != null) {
                                    continue;
                                 }
                              }

                              double var54;
                              int var53 = (var54 = var43 - 0.0) == 0.0 ? 0 : (var54 < 0.0 ? -1 : 1);
                              if (var14 != null) {
                                 if (var53 > 0) {
                                    break;
                                 }

                                 var53 = ((this.field28.fn705()) ? 1 : 0);
                              }

                              if (var53 == 0) {
                                 break label67;
                              }
                              break;
                           }

                           WorldFxRenderer.fn3(
                              NetEnum2.field1,
                              var33,
                              var39 + 0.002,
                              var27,
                              (float)(var15 * 1.6),
                              0.0F,
                              UtilHelper3_2.fn2(var42, (float)(0.25 + var43 * 0.5)),
                              true
                           );
                        }
                     }
                  }

                  var32++;
               }

               if (var14 == null) {
                  break;
               }
            }

            var26++;
            if (var14 == null) {
               return;
            }
            continue label82;
         }

         return;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void fn1(int var1, double var2, double var4, double var6, double var8, double var10, double var12, boolean var14) {
      boolean var53 = false;
      Module[] var15;
      float var16;
      double var51;
      label135: {
         Module[] _op10000 = Category.fn120();
         var16 = this.field26.fn718();
         int var17 = this.field6.fn719();
         var15 = _op10000;
         int var50 = ((var14) ? 1 : 0);
         if (var15 != null) {
            if (!var14) {
               var51 = 1.5 * var17;
               break label135;
            }

            var50 = 3 * var17;
         }

         var51 = var50;
      }

      double var18 = var51;
      double var20 = var18;

      label128:
      while (true) {
         double var58;
         int var52 = (var58 = var20 - var1) == 0.0 ? 0 : (var58 < 0.0 ? -1 : 1);

         label125:
         while (var52 <= 0) {
            int var22 = (int)Math.max(24.0, var20 * 10.0);
            var53 = var14;
            if (var15 == null) {
               break label128;
            }

            if (var14) {
               var51 = 0.0;
            } else {
               var51 = var8 * 0.4 * this.field18.fn718();
               int var10001 = (int)(var20 / var18) % 2;
               if (var15 != null) {
                  var10001 = var10001 == 0 ? 1 : -1;
               }

               var51 *= var10001;
            }

            double var23 = var51;
            int var25 = 0;

            while (var25 < var22) {
               var52 = ((var14) ? 1 : 0);
               if (var15 == null) {
                  continue label125;
               }

               label119: {
                  label141: {
                     label117: {
                        if (var15 != null) {
                           if (var14) {
                              break label117;
                           }

                           var52 = var25 % 6;
                        }

                        if (var52 == 5) {
                           break label141;
                        }
                     }

                     double var26 = var23 + var25 * Math.PI * 2.0 / var22;
                     double var28 = var23 + (var25 + 1) * Math.PI * 2.0 / var22;
                     double var30 = var2 + Math.cos(var26) * var20;
                     double var32 = var4 + Math.sin(var26) * var20;
                     double var34 = var2 + Math.cos(var28) * var20;
                     double var36 = var4 + Math.sin(var28) * var20;
                     double var38 = this.fn1(var30, var32, var1, var6);
                     double var40 = this.fn1(var34, var36, var1, var6);
                     if (var15 == null) {
                        break label119;
                     }

                     if (!Double.isNaN(var38) && !Double.isNaN(var40)) {
                        float var42 = this.fn1(var30, var32, var2, var4, (float)(var1 + 1), var8, var10, var12);
                        int var43 = this.fn7(this.fn1((float)(var20 / var1), var30 - var2, var32 - var4, var38, var6), var42);
                        WorldFxRenderer.fn2(var30, var38, var32, var34, var40, var36, var16, var43);
                     }
                  }

                  var25++;
               }

               if (var15 == null) {
                  break;
               }
            }

            var20 += var18;
            if (var15 != null) {
               continue label128;
            }
            break;
         }

         var53 = var14;
         break;
      }

      if (var15 != null) {
         if (!var53) {
            return;
         }

         var53 = ((this.fn7(this.fn1(0.5F, 1.0, 0.0, var6, var6), this.field27.fn718() * 0.6F)) != 0);
      }

      int var44 = ((var53) ? 1 : 0);
      WorldFxRenderer.fn2(var2 - var1, var6, var4, var2 + var1, var6, var4, var16 * 0.8F, var44);
      WorldFxRenderer.fn2(var2, var6, var4 - var1, var2, var6, var4 + var1, var16 * 0.8F, var44);
      double var21 = var8 * 1.6 * Math.max(0.1, (double)this.field18.fn718());
      int var45 = 0;

      double var24;
      double var57;
      double var10002;
      while (true) {
         if (var45 < 18) {
            var24 = var21 - var45 * 0.045;
            float var46 = 1.0F - var45 / 18.0F;
            int var27 = this.fn7(this.fn1(0.2F, Math.cos(var24), Math.sin(var24), var6, var6), this.field27.fn718() * var46 * 1.3F);
            var51 = var2;
            var57 = var6 + 0.01;
            var10002 = var4;
            if (var15 == null) {
               break;
            }

            WorldFxRenderer.fn2(
               var2, var57, var4, var2 + Math.cos(var24) * var1, var6 + 0.01, var4 + Math.sin(var24) * var1, var16 * (var45 == 0 ? 2.2F : 1.2F), var27
            );
            var45++;
            if (var15 != null) {
               continue;
            }

            var45 = 0;
         } else {
            var45 = 0;
         }

         if (var45 >= 9) {
            return;
         }

         var24 = fn3(var45, 3, 9) * Math.PI * 2.0;
         var51 = 0.25;
         var57 = fn3(var45, 5, 11);
         var10002 = 0.7;
         break;
      }

      while (true) {
         double var47 = (var51 + var57 * var10002) * var1;
         double var48 = ((var21 - var24) % (Math.PI * 2) + (Math.PI * 2)) % (Math.PI * 2);
         float var49 = (float)Math.max(0.0, 1.0 - var48 / 2.5);
         if (var15 != null) {
            if (var49 > 0.02F) {
               int var31 = this.fn7(this.fn1(0.1F, 1.0, 0.0, var6, var6), var49 * 1.5F);
               WorldFxRenderer.fn3(NetEnum2.field1, var2 + Math.cos(var24) * var47, var6 + 0.012, var4 + Math.sin(var24) * var47, 0.9F, 0.0F, var31, true);
            }

            var45++;
         }

         if (var15 == null || var45 >= 9) {
            return;
         }

         var24 = fn3(var45, 3, 9) * Math.PI * 2.0;
         var51 = 0.25;
         var57 = fn3(var45, 5, 11);
         var10002 = 0.7;
      }
   }

   private void fn9(int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      boolean var35 = false;
      float var15 = this.field26.fn718();
      Module[] var10000 = Category.fn120();
      int var16 = this.field6.fn719();
      double var17 = this.field19.fn718();
      int var19 = (int)Math.floor(var2);
      int var20 = (int)Math.floor(var4);
      Module[] var14 = var10000;
      int var21 = -var1;

      label75:
      while (true) {
         int var34 = var21;

         label80: {
            label71:
            while (true) {
               if (var34 <= var1) {
                  var35 = (-var1 != 0);
                  if (var14 == null) {
                     break;
                  }

                  int var22 = ((var35) ? 1 : 0);

                  while (var22 <= var1) {
                     int var23 = var19 + var21;
                     int var24 = var20 + var22;
                     double var25 = var23 - var2;
                     double var27 = var24 - var4;
                     label63:
                     if (var14 != null) {
                        var34 = ((this.fn2(var25, var27, (float)var1)) ? 1 : 0);
                        if (var14 == null) {
                           continue label71;
                        }

                        if (var34 != 0) {
                           double var29 = fn1((double)var23, (double)var24, var2, var4, var1, var6, var8, var17);
                           float var31 = this.fn3(var25, var27, (float)var1);
                           float var32 = this.fn1((double)var23, (double)var24, var2, var4, (float)var1, var8, var10, var12);
                           if (var14 == null) {
                              break label63;
                           }

                           label58:
                           if (!(var32 < 0.02F)) {
                              int var33 = this.fn7(this.fn1(var31, var25, var27, var29, var6), var32);
                              int var36 = Math.floorMod(var24, var16);
                              if (var14 != null) {
                                 if (var36 == 0) {
                                    WorldFxRenderer.fn2(
                                       var23,
                                       var29,
                                       var24,
                                       var23 + 1,
                                       fn1((double)(var23 + 1), (double)var24, var2, var4, var1, var6, var8, var17),
                                       var24,
                                       var15,
                                       var33
                                    );
                                 }

                                 var36 = Math.floorMod(var23, var16);
                              }

                              if (var14 != null) {
                                 if (var36 != 0) {
                                    break label58;
                                 }

                                 var36 = var23;
                              }

                              WorldFxRenderer.fn2(
                                 var36,
                                 var29,
                                 var24,
                                 var23,
                                 fn1((double)var23, (double)(var24 + 1), var2, var4, var1, var6, var8, var17),
                                 var24 + 1,
                                 var15,
                                 var33
                              );
                           }
                        }

                        var22++;
                     }

                     if (var14 == null) {
                        break;
                     }
                  }

                  var21++;
                  if (var14 != null) {
                     continue label75;
                  }
               }

               if (var14 == null) {
                  break label80;
               }

               var35 = this.field20.fn705();
               break;
            }

            if (!(var35 )) {
               break;
            }
         }

         this.fn2(var2, var6, var4, var10, var12);
         break;
      }
   }

   private static double fn1(double var0, double var2, double var4, double var6, int var8, double var9, double var11, double var13) {
      double var15 = Math.hypot(var0 - var4, var2 - var6) / var8;
      double var17 = Math.sin(var0 * 0.55 + var11 * 1.2) * Math.cos(var2 * 0.45 - var11 * 0.9) * 0.5 + 0.5;
      return var9 + var13 * var17 * Math.pow(var15, 1.6);
   }

   private void fn2(double var1, double var3, double var5, double var7, double var9) {
      double var12 = 70.0;
      double var14 = var1;
      double var16 = var5 - var12;
      double var18 = var3 + 14.0;
      double var20 = var1 - var1;
      double var22 = var16 - var5;
      double var24 = Math.hypot(var20, var22);
      Module[] _op10000 = Category.fn120();
      double var26 = -var22 / var24;
      Module[] var11 = _op10000;
      double var28 = var20 / var24;
      double var30 = 16.0;
      int var50 = ((UtilHelper3.fn28()) ? 1 : 0);
      if (var11 != null) {
         var50 = var50 != 0 ? UtilHelper3.fn4(0.0F) : -8090;
      }

      int var32 = var50;
      int var51 = ((UtilHelper3.fn28()) ? 1 : 0);
      if (var11 != null) {
         var51 = var51 != 0 ? UtilHelper3.fn4(0.3F) : -49766;
      }

      int var33 = var51;
      WorldFxRenderer.fn2(NetEnum2.field1, var1, var18, var16, (float)(var30 * 3.2), 0.0F, UtilHelper3_2.fn2(var33, 0.35F), true);
      int var34 = fn4(32626, 8489581203961869425L);
      int var35 = 0;

      while (var35 < var34) {
         label37: {
            double var36 = (double)var35 / var34;
            double var38 = (double)(var35 + 1) / var34;
            double var40 = var30 - var36 * 2.0 * var30;
            double var42 = var30 - var38 * 2.0 * var30;
            double var52 = var36;
            double var10001 = 0.5;
            if (var11 != null) {
               if (var36 > 0.5 && var35 % 3 == 0) {
                  break label37;
               }

               var52 = 0.0;
               var10001 = var30 * var30 - var40 * var40;
            }

            double var44 = Math.sqrt(Math.max(var52, var10001));
            double var46 = Math.sqrt(Math.max(0.0, var30 * var30 - var42 * var42));
            int var48 = UtilHelper3_2.fn1(var32, var33, (float)var36);
            int var49 = UtilHelper3_2.fn1(var32, var33, (float)var38);
            WorldFxRenderer.fn1(
               var14 - var26 * var44,
               var18 + var40,
               var16 - var28 * var44,
               var48,
               var14 + var26 * var44,
               var18 + var40,
               var16 + var28 * var44,
               var48,
               var14 + var26 * var46,
               var18 + var42,
               var16 + var28 * var46,
               var49,
               var14 - var26 * var46,
               var18 + var42,
               var16 - var28 * var46,
               var49,
               true
            );
         }

         var35++;
         if (var11 == null) {
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      long[] IlIIllIlIIllIllIIl = null;
      String[] IlIllllIlIllIllllI = null;
      char[] var43 = null;
      String[] var21 = new String[109];
      int var19 = 0;
      String var18 = "½(iÚ®Þ\u0087\u0005¾Î÷ø\u001d\t<\u0093à6,\u0087`\u0011´\fg¸\u0006\u001d©eÎ\u0002-\u0093m«\u0005\u001foÃÌ\u009b\u0007\nz4\u008b\u009b\u0096\u001b\u0006Õò\u001aå,Ê\u0005e\u0012p\u0086Ò\f\u0012¶\u009c\t\u0010¤PcN§¼1\u00062Z\u008aÊØ:\u0005àEÇ\u0017\u0084\u0006ë\u0095ª¥³\u0096\tY ßp\t!\u0010#\n\n}{dV§0\u0002Vpü\u0006Ú\u0099P%Öê\u0003Éù\u009b\u000bÞ©â0ìI\u0087d°³\u0001\u0006h°ê\u001b\u008f^\u00061\u0002åÆ\u0081E\u0006ÿV#\u000e¸:\u000b\u0087\u0097]s`Y0bæÿ>\u0004\u009ew§R\t¯ß\u0086u=@SÂ\u0019\tò«©çïê\u008e\u0000\u00ad\u0005©fBÇ\u000b\u0007ü\u0083]~\u00ad£¸\u0006ÕØy\u009d\u0012.\u0005\u001fDÊ\u0080\u0084\fÿW\u0085C\t\u000f1¬% ¡¤\u0004vc\u0093\u001d\fÊ\u0094ª\u008f\bàb\u009f*\u0083D\u0092\b\u0018p'\u0017×|vE\u0007Ë\u009c\u00058ÀgÎ\u0007\u008bG³æp°\u0003\u0005¯c\u0018f\u009c\u0005±¬õ©Ù\u000b3¦;¥L}/©\u0085\u0016h\u0005\u0083¾å1\u001d\fÑmBcÏë\u001aÓÒ+\u001a\u0017\u0005k\u0088\u001a\u001a\u0000\u0004Öîù\u0005\u000bô\u00ad34\u00ad±\u008dnÆM\\\bês\ro0A|Ë\nÀ¶à¤\u007faF¿3Ö\u000bgt¼\u008f@zëkøÚÉ\u0006aC'~8\u0081\u0004_\u0097{\u0086\u0006çÉO¾\u008a\"\u000bA\u0010Ø\u008f9sÄJ\u001dþu\u0005'¬\u0003\u0090µ\u0006\u0080oÇú\u001e}\u000b»×Ù·Ü±Q\u000e\u0013AÙ\u0006\td¡\u00115Ë\u0007ÈFl\f\u0090fz\u0006\u0001÷âðC~\u0004-\u001bÑß\u0007º\u0019\u0089ü²\u001a\u0004\u0004¿\u0011`V\u000f3\u000f\u0084bæiÐjÏ\u0016\u0098è\u009bV\u0003\u0005ô©y0ú\u0005t¦Ö\u00932\u0004\u008d.ì´\u0006,ïI| ì\u0005KÖ\u0084Ð\u000f\u0005Êw\u008bôb\u000b\u008cyÌ^²\u0002ðF~ë\u0017\u0007\u000bÑV¨ØJ\u009a\u0010¤\u0081îïcy¶©\u0014\u0082æwâ^Kr\u0006\u0080U£-\u0017P\u0005¬M¨kN\tP\u0011Ö®Tmeâ¦\u0007¼_¡ëYÙo\tf\u0090\u000fZÃ®\u0097rø\u0005±Æ4ôR\u0005½?eý¿\u0006\u0006AËê£}\fÆT2\u0080/Ö\u001et7].r\u0007:Ù/¬?t¬\b*4?/^ËýV\u000b\u00005U×Á}°\u001e¾à£\u0005'©¼r\u007f\u0004\u009aÅp`\u0006U\u0018\n¸.a\b\"\u0091ÙÊ¿\u001d}÷\u000f²\u000b\rÞL\u001da4Á\u0087øÅTñ;\bý\u0083\"\u0088ÀU\u0092þ\rÙ3\u001f\u007fÐq\u0096äÖ\u0088¶´ô\fôøm\u0002ðQ}©ÉE8J\u0005MH<ï&\u0006Ð\u0005\u009a=RN\n1ß\u0016ó\u000eê.\u0088Þ\nNâT/\u0004\bNõ!ÜS\r¦&4gb¾ØäËT8L°z\rT4fý3\u0000\u001a\u0098\u0004\"r\u0089v(#ãÕ=¿g'£©PÕt®\n\u009e¬{\u0080\u0014E\u0087\u008bÑ÷Y$\u0080\"5\u0092ë$L\u0094 \r\u009c\\\nPkQÒÇ\u0087\u0011\u001fîã\u0006\u001f\r!¯;\u0095\u0007§û\u009cèIüb\b\u0014äø5¦\u0088â>\u0007\u0014Sµø¤@\u0015\u0003È »\tD°D\u001d\f$'gç\bv\u0015\u009e£BØ2ø\u0007îÜp\u009aÔä§\u0007\u008dp\u0087\u000e\u009de÷\bÞñÿ'Ìz\u0015\u0085\u0005\u0099\u008a\u000e\u0093\u009a\tOy%$ \u0003¢\u0083W\u0005áã\u0015t\u007f\u00021/";
      int var20 = "½(iÚ®Þ\u0087\u0005¾Î÷ø\u001d\t<\u0093à6,\u0087`\u0011´\fg¸\u0006\u001d©eÎ\u0002-\u0093m«\u0005\u001foÃÌ\u009b\u0007\nz4\u008b\u009b\u0096\u001b\u0006Õò\u001aå,Ê\u0005e\u0012p\u0086Ò\f\u0012¶\u009c\t\u0010¤PcN§¼1\u00062Z\u008aÊØ:\u0005àEÇ\u0017\u0084\u0006ë\u0095ª¥³\u0096\tY ßp\t!\u0010#\n\n}{dV§0\u0002Vpü\u0006Ú\u0099P%Öê\u0003Éù\u009b\u000bÞ©â0ìI\u0087d°³\u0001\u0006h°ê\u001b\u008f^\u00061\u0002åÆ\u0081E\u0006ÿV#\u000e¸:\u000b\u0087\u0097]s`Y0bæÿ>\u0004\u009ew§R\t¯ß\u0086u=@SÂ\u0019\tò«©çïê\u008e\u0000\u00ad\u0005©fBÇ\u000b\u0007ü\u0083]~\u00ad£¸\u0006ÕØy\u009d\u0012.\u0005\u001fDÊ\u0080\u0084\fÿW\u0085C\t\u000f1¬% ¡¤\u0004vc\u0093\u001d\fÊ\u0094ª\u008f\bàb\u009f*\u0083D\u0092\b\u0018p'\u0017×|vE\u0007Ë\u009c\u00058ÀgÎ\u0007\u008bG³æp°\u0003\u0005¯c\u0018f\u009c\u0005±¬õ©Ù\u000b3¦;¥L}/©\u0085\u0016h\u0005\u0083¾å1\u001d\fÑmBcÏë\u001aÓÒ+\u001a\u0017\u0005k\u0088\u001a\u001a\u0000\u0004Öîù\u0005\u000bô\u00ad34\u00ad±\u008dnÆM\\\bês\ro0A|Ë\nÀ¶à¤\u007faF¿3Ö\u000bgt¼\u008f@zëkøÚÉ\u0006aC'~8\u0081\u0004_\u0097{\u0086\u0006çÉO¾\u008a\"\u000bA\u0010Ø\u008f9sÄJ\u001dþu\u0005'¬\u0003\u0090µ\u0006\u0080oÇú\u001e}\u000b»×Ù·Ü±Q\u000e\u0013AÙ\u0006\td¡\u00115Ë\u0007ÈFl\f\u0090fz\u0006\u0001÷âðC~\u0004-\u001bÑß\u0007º\u0019\u0089ü²\u001a\u0004\u0004¿\u0011`V\u000f3\u000f\u0084bæiÐjÏ\u0016\u0098è\u009bV\u0003\u0005ô©y0ú\u0005t¦Ö\u00932\u0004\u008d.ì´\u0006,ïI| ì\u0005KÖ\u0084Ð\u000f\u0005Êw\u008bôb\u000b\u008cyÌ^²\u0002ðF~ë\u0017\u0007\u000bÑV¨ØJ\u009a\u0010¤\u0081îïcy¶©\u0014\u0082æwâ^Kr\u0006\u0080U£-\u0017P\u0005¬M¨kN\tP\u0011Ö®Tmeâ¦\u0007¼_¡ëYÙo\tf\u0090\u000fZÃ®\u0097rø\u0005±Æ4ôR\u0005½?eý¿\u0006\u0006AËê£}\fÆT2\u0080/Ö\u001et7].r\u0007:Ù/¬?t¬\b*4?/^ËýV\u000b\u00005U×Á}°\u001e¾à£\u0005'©¼r\u007f\u0004\u009aÅp`\u0006U\u0018\n¸.a\b\"\u0091ÙÊ¿\u001d}÷\u000f²\u000b\rÞL\u001da4Á\u0087øÅTñ;\bý\u0083\"\u0088ÀU\u0092þ\rÙ3\u001f\u007fÐq\u0096äÖ\u0088¶´ô\fôøm\u0002ðQ}©ÉE8J\u0005MH<ï&\u0006Ð\u0005\u009a=RN\n1ß\u0016ó\u000eê.\u0088Þ\nNâT/\u0004\bNõ!ÜS\r¦&4gb¾ØäËT8L°z\rT4fý3\u0000\u001a\u0098\u0004\"r\u0089v(#ãÕ=¿g'£©PÕt®\n\u009e¬{\u0080\u0014E\u0087\u008bÑ÷Y$\u0080\"5\u0092ë$L\u0094 \r\u009c\\\nPkQÒÇ\u0087\u0011\u001fîã\u0006\u001f\r!¯;\u0095\u0007§û\u009cèIüb\b\u0014äø5¦\u0088â>\u0007\u0014Sµø¤@\u0015\u0003È »\tD°D\u001d\f$'gç\bv\u0015\u009e£BØ2ø\u0007îÜp\u009aÔä§\u0007\u008dp\u0087\u000e\u009de÷\bÞñÿ'Ìz\u0015\u0085\u0005\u0099\u008a\u000e\u0093\u009a\tOy%$ \u0003¢\u0083W\u0005áã\u0015t\u007f\u00021/"
         .length();
      char var17 = 7;
      int var25 = -1;

      label79:
      while (true) {
         byte var10000 = 53;
         String var10001 = var18.substring(++var25, var25 + var17);
         byte var10002 = -1;

         while (true) {
            label74: {
               char[] var49 = var10001.toCharArray();
               int var10004 = var49.length;
               int var22 = 0;
               int var52 = var10000;
               var43 = var49;
               int var32 = var10004;
               int var60;
               char[] var67;
               int var10006;
               if (var10004 <= 1) {
                  var67 = var49;
                  var60 = var10000;
                  var10006 = var22;
               } else {
                  var52 = var10000;
                  var32 = var10004;
                  if (var10004 <= var22) {
                     break label74;
                  }

                  var67 = var49;
                  var60 = var10000;
                  var10006 = var22;
               }

               while (true) {
                  var67[var10006] = (char)(var67[var10006] ^ var60 ^ switch (var22 % 7) {
                     case 0 -> 121;
                     case 1 -> 126;
                     case 2 -> 39;
                     case 3 -> 117;
                     case 4 -> 56;
                     case 5 -> 55;
                     default -> 54;
                  });
                  var22++;
                  if (var52 == 0) {
                     var10006 = var52;
                     var67 = var43;
                     var60 = var52;
                  } else {
                     if (var32 <= var22) {
                        break;
                     }

                     var67 = var43;
                     var60 = var52;
                     var10006 = var22;
                  }
               }
            }

            String var54 = new String(var43).intern();
            switch (var10002) {
               case 0:
                  var21[var19++] = var54;
                  if ((var25 += var17) >= var20) {
                     IlIllllIlIllIllllI = var21;

                     long var8 = 6566820538884200835L;
                     long[] var14 = new long[58];
                     int var11 = 0;
                     String var12 = "ñG\u00ad.8\u009bÇ9®\u009aÓõ¼4ÉÐ\u0003WÚ#Ö\u007fÏJõGaKI\u0013N<ó\u0086VmÂ\u0014mê(´ÞúfèÜh\u0094\u00812\\lóâ\u0093]\u0096v\u009fI\u00977\u0014{6Ái2X\u00adë*%J\u009e\u008f9F\u0092W³ò$W\u0010\u000360\u0092\u008dñõ].a\u008fGåècm\tá\\rn\u00988³Oà\u0005+\u000bz\u0080hè\u000f\u0093\u001dÁt,\u0019ÿ-ÄgÛûÐ«º;\u0087eªj¯ìHÒ2TjÂÿ6ã\u0081uÓ6\u000e\u0096ù\f=õèý\u0011>É¤º\u0000æèÝ)\u0012\u00adÔ\u0093c]/\u009a.dÃ²\u000b\u0012ô.\u0017\u0012?i\u008e^9\u0014î)D{\u0088`\u009eém4g)\u0081âÄga)\u008f\u0000ß#PQÅ£\u0087ú\u001ay\u0084M\rèé\u0086×Úi\u0017\u0092Ï\u0099¸tÈmGòuw\u0015SW³{ñ¶i`\u00130\u008b\u001d\"6~½Q6k¤w\u0001\u0082ë×Ë0µÌ½¿\u0006Á0º¥«$3\u0002.i\u0098=¤ãÈÞ¨\u0001\u001fÚÞ\u0083\u0006\u0087ã\u0018ÑÂíW\u008a\u000e\u0087B\u00187Í\u0090é;\u0096Í\u001c\u0019ö\u0089Y¡/7\u009dP3\u0087SG\u0099\u0006ëµpÐ\u0094¢ØÔ\u0003ÅA1Zx\u0085?bÀ¹A;ßcé\u001c\u009dQJNJ\u009d\\\u0099°ÒW\u00987¿®ñ¼\u0003V\u0095î«Å¤\u0083ÖÝK\u009fDcÙ\u0089\u0097\\¦ð$~!c*þ\u0000D\u0004\u000b\u009eÍ\\b\u0099Ù\u0001\u0004\u0014W\r\u000eÉ\u0080¼û_\u008dHè³\u008d\u0095\u0081µý\u000fD\nßÐÓ#ø\u008cPþ";
                     int var13 = "ñG\u00ad.8\u009bÇ9®\u009aÓõ¼4ÉÐ\u0003WÚ#Ö\u007fÏJõGaKI\u0013N<ó\u0086VmÂ\u0014mê(´ÞúfèÜh\u0094\u00812\\lóâ\u0093]\u0096v\u009fI\u00977\u0014{6Ái2X\u00adë*%J\u009e\u008f9F\u0092W³ò$W\u0010\u000360\u0092\u008dñõ].a\u008fGåècm\tá\\rn\u00988³Oà\u0005+\u000bz\u0080hè\u000f\u0093\u001dÁt,\u0019ÿ-ÄgÛûÐ«º;\u0087eªj¯ìHÒ2TjÂÿ6ã\u0081uÓ6\u000e\u0096ù\f=õèý\u0011>É¤º\u0000æèÝ)\u0012\u00adÔ\u0093c]/\u009a.dÃ²\u000b\u0012ô.\u0017\u0012?i\u008e^9\u0014î)D{\u0088`\u009eém4g)\u0081âÄga)\u008f\u0000ß#PQÅ£\u0087ú\u001ay\u0084M\rèé\u0086×Úi\u0017\u0092Ï\u0099¸tÈmGòuw\u0015SW³{ñ¶i`\u00130\u008b\u001d\"6~½Q6k¤w\u0001\u0082ë×Ë0µÌ½¿\u0006Á0º¥«$3\u0002.i\u0098=¤ãÈÞ¨\u0001\u001fÚÞ\u0083\u0006\u0087ã\u0018ÑÂíW\u008a\u000e\u0087B\u00187Í\u0090é;\u0096Í\u001c\u0019ö\u0089Y¡/7\u009dP3\u0087SG\u0099\u0006ëµpÐ\u0094¢ØÔ\u0003ÅA1Zx\u0085?bÀ¹A;ßcé\u001c\u009dQJNJ\u009d\\\u0099°ÒW\u00987¿®ñ¼\u0003V\u0095î«Å¤\u0083ÖÝK\u009fDcÙ\u0089\u0097\\¦ð$~!c*þ\u0000D\u0004\u000b\u009eÍ\\b\u0099Ù\u0001\u0004\u0014W\r\u000eÉ\u0080¼û_\u008dHè³\u008d\u0095\u0081µý\u000fD\nßÐÓ#ø\u008cPþ"
                        .length();
                     int var10 = 0;
                     label53:
                     while (true) {
                        int var34 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var34, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var27 = var14;
                        int var35 = var11++;
                        long var47 = (var15[0] & 255L) << 56
                           | (var15[1] & 255L) << 48
                           | (var15[2] & 255L) << 40
                           | (var15[3] & 255L) << 32
                           | (var15[4] & 255L) << 24
                           | (var15[5] & 255L) << 16
                           | (var15[6] & 255L) << 8
                           | var15[7] & 255L;
                        byte var55 = -1;

                        while (true) {
                           long var65 = var47 ^ var8;
                           switch (var55) {
                              case 0:
                                 var27[var35] = var65;
                                 if (var10 >= var13) {
                                    arr2 = var14;
                                    arr3 = new Integer[58];
                                    intVal1 = Integer.MIN_VALUE;
                                    long var0 = 980953520435616906L;
                                    long[] var6 = new long[2];
                                    int var3 = 0;
                                    String var4 = "\u0010\u0015*»O_ì@\u009båt«\u0004'\u009c×";
                                    int var5 = "\u0010\u0015*»O_ì@\u009båt«\u0004'\u009c×".length();
                                    int var2 = 0;
                                    do {
                                       int var37 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var37, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       int var38 = var3++;
                                       var65 = (
                                             (var7[0] & 255L) << 56
                                                | (var7[1] & 255L) << 48
                                                | (var7[2] & 255L) << 40
                                                | (var7[3] & 255L) << 32
                                                | (var7[4] & 255L) << 24
                                                | (var7[5] & 255L) << 16
                                                | (var7[6] & 255L) << 8
                                                | var7[7] & 255L
                                          )
                                          ^ var0;
                                       byte var57 = -1;
                                       var6[var38] = var65;
                                    } while (var2 < var5);

                                    IlIIllIlIIllIllIIl = var6;

                                    break label999;
                                 }
                                 break;
                              default:
                                 var27[var35] = var65;
                                 if (var10 < var13) {
                                    continue label53;
                                 }

                                 var12 = "\u000e:V\u0080\u0000ÏI\u0096~î£k\u00915ÙÏ";
                                 var13 = "\u000e:V\u0080\u0000ÏI\u0096~î£k\u00915ÙÏ".length();
                                 var10 = 0;
                           }

                           int var36 = var10;
                           var10 += 8;
                           var15 = var12.substring(var36, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var27 = var14;
                           var35 = var11++;
                           var47 = (var15[0] & 255L) << 56
                              | (var15[1] & 255L) << 48
                              | (var15[2] & 255L) << 40
                              | (var15[3] & 255L) << 32
                              | (var15[4] & 255L) << 24
                              | (var15[5] & 255L) << 16
                              | (var15[6] & 255L) << 8
                              | var15[7] & 255L;
                           var55 = 0;
                        }
                     }
                  }

                  var17 = var18.charAt(var25);
                  break;
               default:
                  var21[var19++] = var54;
                  if ((var25 += var17) < var20) {
                     var17 = var18.charAt(var25);
                     continue label79;
                  }

                  var18 = "\u0091?\u000b5±¶\n Ë\u0087\u009aî¿ù";
                  var20 = "\u0091?\u000b5±¶\n Ë\u0087\u009aî¿ù".length();
                  var17 = 2;
                  var25 = -1;
            }

            var10000 = 98;
            var10001 = var18.substring(++var25, var25 + var17);
            var10002 = 0;
         }
      }
         }
   }

   private static int fn4(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2823;
      if (arr3[var3] == null) {
         arr3[var3] = (int)(arr2[var3] ^ var1);
      }

      return arr3[var3];
   }
}
