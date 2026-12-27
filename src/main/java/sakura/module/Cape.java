package sakura.module;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1304;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_742;
import net.minecraft.class_746;
import sakura.core.Category;
import sakura.core.CoreHelper104;
import sakura.core.CoreHelper6;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.EventHelper4;
import sakura.event.NumberSetting;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.BlockShapeCache;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3;
import sakura.util.UtilHelper3_2;

public class Cape extends ModuleHelper52 {
   public static Cape field1;
   private final EventHelper4 field2 = this.fn1(new EventHelper4("Shape"));
   private final NumberSetting field3 = this.field2.fn8(new NumberSetting("Length", 1.0, 0.4, 2.2, 0.05));
   private final NumberSetting field4 = this.field2.fn8(new NumberSetting("Width", 0.6, 0.3, 1.2, 0.05));
   private final NumberSetting field5 = this.field2.fn8(new NumberSetting("Flare", 0.25, 0.0, 1.5, 0.05));
   private final EventHelper3 field6 = this.field2
      .fn8(new EventHelper3("Bottom Edge", "Straight", "Straight", "Pointed", "Swallowtail", "Rounded", "Tattered"));
   private final EventHelper3 field7 = this.field2.fn8(new EventHelper3("Quality", "Medium", "Low", "Medium", "High"));
   private final EventHelper4 field8 = this.fn1(new EventHelper4("Physics"));
   private final NumberSetting field9 = this.field8.fn8(new NumberSetting("Gravity", 1.0, 0.0, 3.0, 0.05, "x"));
   private final NumberSetting field10 = this.field8.fn8(new NumberSetting("Stiffness", 0.6, 0.05, 1.0, 0.05));
   private final NumberSetting field11 = this.field8.fn8(new NumberSetting("Air Drag", 0.025, 0.002, 0.12, 0.002));
   private final NumberSetting field12 = this.field8.fn8(new NumberSetting("Wind", 0.8, 0.0, 12.0, 0.1));
   private final NumberSetting field13 = this.field8.fn8(new NumberSetting("Wind Direction", 0.0, 0.0, 359.0, 1.0, "°"));
   private final NumberSetting field14 = this.field8.fn8(new NumberSetting("Turbulence", 1.5, 0.0, 10.0, 0.1));
   private final NumberSetting field15 = this.field8.fn8(new NumberSetting("Motion Flow", 1.0, 0.0, 4.0, 0.05, "x"));
   private final EventHelper2 field16 = this.field8.fn8(new EventHelper2("Body Collision", true));
   private final EventHelper2 field17 = this.field8.fn8(new EventHelper2("Ground Collision", true));
   private final EventHelper4 field18 = this.fn1(new EventHelper4("Look"));
   private final EventHelper3 field19 = this.field18.fn8(new EventHelper3("Material", "Cloth", "Cloth", "Glass", "Neon", "Hologram", "Wireframe"));
   private final EventHelper3 field20 = this.field18
      .fn8(new EventHelper3("Pattern", "Gradient", "Solid", "Gradient", "Stripes", "Checker", "Split", "Aurora", "Galaxy", "Flame", "Rainbow"));
   private final ColorSetting field21 = this.field18.fn8(new ColorSetting("Color", -4608513, true));
   private final ColorSetting field22 = this.field18.fn8(new ColorSetting("Second Color", -14016689, false));
   private final NumberSetting field23 = this.field18.fn8(new NumberSetting("Opacity", 0.95, 0.1, 1.0, 0.05));
   private final EventHelper2 field24 = this.field18.fn8(new EventHelper2("Shading", true));
   private final EventHelper2 field25 = this.field18.fn8(new EventHelper2("Edge Glow", false));
   private final EventHelper3 field26 = this.field18
      .fn8(new EventHelper3("Emblem", "Star", "None", "Star", "Heart", "Moon", "Crystal", "Swirl", "Ghost", "Butterfly", "Snowflake", "Sparkle"));
   private final NumberSetting field27 = this.field18.fn8(new NumberSetting("Emblem Size", 0.3, 0.1, 0.6, 0.01));
   private final EventHelper2 field28 = this.field18.fn8(new EventHelper2("Emblem Glow", true));
   private final EventHelper4 field29 = this.fn1(new EventHelper4("Extras"));
   private final EventHelper2 field30 = this.field29.fn8(new EventHelper2("Particles", false));
   private final EventHelper3 field31 = this.field29.fn8(new EventHelper3("Particle", "Sparkles", "Sparkles", "Stars", "Hearts", "Petals", "Snow"));
   private final EventHelper2 field32 = this.field29.fn8(new EventHelper2("Other Players", true));
   private final EventHelper2 field33 = this.field29.fn8(new EventHelper2("Hide With Elytra", true));
   private final EventHelper2 field34 = this.field29.fn8(new EventHelper2("Hide Vanilla Cape", true));
   private final Map<Integer, CoreHelper6> map1 = new HashMap<>();
   private final List<CoreHelper104> list1 = new ArrayList<>();
   private final Random field35 = new Random();

   public Cape() {
      super("Cape", "A customizable cape with cloth physics and wind", Category.field1, SubCategory.field26);
      field1 = this;
      this.field22.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field20.fn98("Solid");
         if (var1 != null) {
            if (var10000) {
               return false;
            }

            var10000 = this.field20.fn98("Rainbow");
         }

         if (var1 != null) {
            if (var10000) {
               return false;
            }

            var10000 = this.field20.fn98("Flame");
         }

         return var1 == null ? var10000 : !var10000;
      });
      this.field27.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field26.fn98("None");
         if (var1 != null) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.field28.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field26.fn98("None");
         if (var1 != null) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.field31.fn1(this.field30::fn705);
      this.field13.fn1(() -> {
         Module[] var1 = Category.fn120();
         float var2;
         int var10000 = (var2 = this.field12.fn718() - 0.0F) == 0.0F ? 0 : (var2 < 0.0F ? -1 : 1);
         if (var1 != null) {
            var10000 = var10000 > 0 ? 1 : 0;
         }

         return var10000 != 0;
      });
   }

   @Override
   public String fn84() {
      return this.field19.fn724();
   }

   @Override
   public void fn76() {
      this.map1.clear();
      this.list1.clear();
   }

   public static boolean fn33(int var0) {
      Module[] var10000 = Category.fn120();
      Cape var2 = field1;
      Module[] var1 = var10000;
      Cape var3 = var2;
      if (var1 != null) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.fn273();
      if (var1 != null) {
         if (!var4) {
            return false;
         }

         var4 = var2.field34.fn705();
      }

      if (var4 && mcObj1.field_1724 != null) {
         int var5 = var0;
         if (var1 != null) {
            if (var0 != mcObj1.field_1724.method_5628()) {
               byte var6 = (byte)((var2.field32.fn705()) ? 1 : 0);
               if (var1 == null) {
                  return var6 != 0;
               }

               if (var6 == 0) {
                  return false;
               }
            }

            var5 = 1;
         }

         return (var5 != 0);
      } else {
         return false;
      }
   }

   private String fn332() {
      return this.field3.fn724() + "|" + this.field4.fn724() + "|" + this.field5.fn724() + "|" + this.field6.fn724() + "|" + this.field7.fn724();
   }

   private BlockShapeCache fn333() {
      Module[] var1;
      int var10000;
      label95: {
         var1 = Category.fn120();
         var10000 = ((this.field7.fn98("Low")) ? 1 : 0);
         if (var1 != null) {
            if (var10000 != 0) {
               var10000 = 6;
               break label95;
            }

            var10000 = ((this.field7.fn98("High")) ? 1 : 0);
         }

         if (var1 != null) {
            var10000 = var10000 != 0 ? 11 : 8;
         }
      }

      int var2;
      label89: {
         var2 = var10000;
         var10000 = ((this.field7.fn98("Low")) ? 1 : 0);
         if (var1 != null) {
            if (var10000 != 0) {
               var10000 = 9;
               break label89;
            }

            var10000 = ((this.field7.fn98("High")) ? 1 : 0);
         }

         if (var1 != null) {
            var10000 = var10000 != 0 ? 17 : 12;
         }
      }

      int var3 = var10000;
      double[] var4 = new double[var2];
      double var5 = this.field3.fn724();
      Random var7 = new Random(42L);
      int var8 = 0;

      while (var8 < var2) {
         double var11;
         double var9 = (double)var8 / (var2 - 1);
         var11 = Math.abs(2.0 * var9 - 1.0);
         String var15 = this.field6.fn724();
         int var16 = -1;
         var10000 = var15.hashCode();
         label79:
         if (var1 != null) {
            switch (var10000) {
               case 1264047631:
                  var10000 = ((var15.equals("Pointed")) ? 1 : 0);
                  if (var1 == null) {
                     break label79;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var16 = 0;
                  if (var1 != null) {
                     break;
                  }
               case -360409835:
                  var10000 = ((var15.equals("Swallowtail")) ? 1 : 0);
                  if (var1 == null) {
                     break label79;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var16 = 1;
                  if (var1 != null) {
                     break;
                  }
               case -1244845427:
                  var10000 = ((var15.equals("Rounded")) ? 1 : 0);
                  if (var1 == null) {
                     break label79;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var16 = 2;
                  if (var1 != null) {
                     break;
                  }
               case -308044455:
                  var10000 = ((var15.equals("Tattered")) ? 1 : 0);
                  if (var1 == null) {
                     break label79;
                  }

                  if (var10000 != 0) {
                     var16 = 3;
                  }
            }

            var10000 = var16;
         }
         double var13 = switch (var10000) {
            case 0 -> 0.72 + 0.28 * (1.0 - var11);
            case 1 -> 1.0 - 0.3 * (1.0 - var11);
            case 2 -> 0.78 + 0.22 * Math.sqrt(Math.max(0.0, 1.0 - var11 * var11));
            case 3 -> 0.74 + 0.26 * var7.nextDouble();
            default -> 1.0;
         };
         var4[var8] = var5 * var13;
         var8++;
         if (var1 == null) {
            break;
         }
      }

      return new BlockShapeCache(var2, var3, this.field4.fn724(), this.field5.fn724(), var4);
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      Module[] var3 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var3 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      if (var10000.field_1687 != null) {
         double var4 = UtilHelper1.fn19();
         String var6 = this.fn332();
         class_746 var10001 = mcObj1.field_1724;
         boolean var10005 = mcObj1.field_1690.method_31044().method_31034();
         if (var3 != null) {
            var10005 = !var10005;
         }

         this.fn1(var10001, var2, var4, var6, var10005, 0.0F);
         Cape var12 = this;
         if (var3 != null) {
            if (this.field32.fn705()) {
               int var7 = 0;

               for (class_742 var9 : mcObj1.field_1687.method_18456()) {
                  if (var3 == null) {
                     return;
                  }

                  label105: {
                     class_742 var13 = var9;
                     if (var3 != null) {
                        if (var9 == mcObj1.field_1724) {
                           break label105;
                        }

                        var13 = var9;
                     }

                     int var14 = ((var13.method_5767()) ? 1 : 0);
                     if (var3 != null) {
                        if (var14 != 0) {
                           break label105;
                        }

                        var14 = ((var9.method_5805()) ? 1 : 0);
                     }

                     if (var3 != null) {
                        if (var14 == 0) {
                           break label105;
                        }

                        double var15;
                        var14 = (var15 = var9.method_5858(mcObj1.field_1724) - 2304.0) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
                     }

                     if (var3 != null) {
                        if (var14 > 0) {
                           break label105;
                        }

                        this.fn1(var9, var2, var4, var6, true, (var7 + 1) * 0.37F);
                        var14 = ++var7;
                     }

                     if (var14 >= 12 && var3 != null) {
                        break;
                     }
                  }

                  if (var3 == null) {
                     break;
                  }
               }
            }

            var12 = this;
         }

         Iterator var10 = var12.map1.entrySet().iterator();

         while (var10.hasNext()) {
            Entry var11 = (Entry)var10.next();
            if (var3 == null) {
               return;
            }

            if (var4 - ((CoreHelper6)var11.getValue()).doubleVal1 > 3.0) {
               var10.remove();
            }

            if (var3 == null) {
               break;
            }
         }

         this.fn334();
      }
   }

   private void fn1(class_1657 var1, float var2, double var3, String var5, boolean var6, float var7) {
      Module[] var8;
      var8 = Category.fn120();
      label54:
      if (var8 != null) {
         if (this.field33.fn705()) {
            net.minecraft.class_1799 var10000 = var1.method_6118(class_1304.field_6174);
            if (var8 == null) {
               break label54;
            }

            if (var10000.method_31574(class_1802.field_8833)) {
               return;
            }
         }
      }

      CoreHelper6 var9 = this.map1.get(var1.method_5628());
      if (var8 != null && (var9 == null || var8 != null && !var5.equals(var9.str1))) {
         var9 = new CoreHelper6();
         var9.field1 = this.fn333();
         var9.str1 = var5;
         var9.floatVal1 = var7;
         this.map1.put(var1.method_5628(), var9);
      }

      var9.doubleVal1 = var3;
      BlockShapeCache var10 = var9.field1;
      float var11 = class_3532.method_17821(var2, var1.field_6220, var1.field_6283);
      double var12 = Math.toRadians(var11);
      double var14 = Math.sin(var12);
      double var16 = -Math.cos(var12);
      double var18 = -Math.cos(var12);
      double var20 = -Math.sin(var12);
      class_243 var22 = var1.method_30950(var2);
      boolean var23 = var1.method_18276();
      double var24 = var22.field_1351 + var1.method_17682() * (var23 ? 0.8 : 0.84);
      double var26 = var23 ? 0.3 : 0.16;
      var10.doubleVal13 = var14;
      var10.doubleVal14 = var16;
      var10.doubleVal15 = var18;
      var10.doubleVal16 = var20;
      var10.doubleVal9 = var22.field_1352;
      var10.doubleVal10 = var22.field_1351;
      var10.doubleVal11 = var22.field_1350;
      var10.doubleVal12 = var1.method_17682();
      var10.doubleVal17 = var26;
      var10.doubleVal2 = 9.8 * this.field9.fn724();
      var10.doubleVal4 = this.field10.fn724();
      var10.doubleVal3 = this.field11.fn724();
      int var10001 = ((this.field7.fn98("High")) ? 1 : 0);
      if (var8 != null) {
         var10001 = var10001 != 0 ? 8 : 6;
      }

      var10.intVal4 = var10001;
      var10.doubleVal8 = this.field14.fn724();
      var10.flag3 = this.field16.fn705();
      var10.flag2 = this.field17.fn705();
      double var28 = Math.toRadians(this.field13.fn724());
      class_243 var30 = var1.method_18798();
      double var31 = this.field15.fn724() * 26.0;
      var10.doubleVal5 = Math.sin(var28) * this.field12.fn724() - var30.field_1352 * var31;
      var10.doubleVal7 = -Math.cos(var28) * this.field12.fn724() - var30.field_1350 * var31;
      var10.doubleVal6 = Math.max(0.0, -var30.field_1351) * var31 * 0.12;
      var10.fn1(UtilHelper1.fn18(), var22.field_1352 + var14 * var26, var24, var22.field_1350 + var16 * var26, var3 + var9.floatVal1 * 10.0F);
      if (var6) {
         this.fn1(var10, var9.floatVal1, var14, var16, Math.hypot(var30.field_1352, var30.field_1350) * 20.0);
      }
   }

   private int fn1(int var1, int var2, BlockShapeCache var3, float var4, float var5) {
      Module[] var6;
      float var7;
      float var8;
      int var9;
      int var10;
      int var16;
      Module[] var10000 = Category.fn120();
      var7 = (float)var1 / (var3.intVal1 - 1);
      var8 = (float)var2 / (var3.intVal2 - 1);
      var9 = this.field21.fn50(var5);
      var6 = var10000;
      var10 = this.field22.fn50(var5 + 0.5F);
      String var11 = this.field20.fn724();
      byte var12 = -1;
      var16 = var11.hashCode();
      label132:
      if (var6 != null) {
         switch (var16) {
            case 80066187:
               var16 = ((var11.equals("Solid")) ? 1 : 0);
               if (var6 == null) {
                  break label132;
               }

               if (var16 == 0) {
                  break;
               }

               var12 = 0;
               if (var6 != null) {
                  break;
               }
            case -217103962:
               var16 = ((var11.equals("Stripes")) ? 1 : 0);
               if (var6 == null) {
                  break label132;
               }

               if (var16 == 0) {
                  break;
               }

               var12 = 1;
               if (var6 != null) {
                  break;
               }
            case -1888000107:
               var16 = ((var11.equals("Checker")) ? 1 : 0);
               if (var6 == null) {
                  break label132;
               }

               if (var16 == 0) {
                  break;
               }

               var12 = 2;
               if (var6 != null) {
                  break;
               }
            case 80095994:
               var16 = ((var11.equals("Split")) ? 1 : 0);
               if (var6 == null) {
                  break label132;
               }

               if (var16 == 0) {
                  break;
               }

               var12 = 3;
               if (var6 != null) {
                  break;
               }
            case 1972453248:
               var16 = ((var11.equals("Aurora")) ? 1 : 0);
               if (var6 == null) {
                  break label132;
               }

               if (var16 == 0) {
                  break;
               }

               var12 = 4;
               if (var6 != null) {
                  break;
               }
            case 2125565744:
               var16 = ((var11.equals("Galaxy")) ? 1 : 0);
               if (var6 == null) {
                  break label132;
               }

               if (var16 == 0) {
                  break;
               }

               var12 = 5;
               if (var6 != null) {
                  break;
               }
            case 67960595:
               var16 = ((var11.equals("Flame")) ? 1 : 0);
               if (var6 == null) {
                  break label132;
               }

               if (var16 == 0) {
                  break;
               }

               var12 = 6;
               if (var6 != null) {
                  break;
               }
            case -1656737386:
               var16 = ((var11.equals("Rainbow")) ? 1 : 0);
               if (var6 == null) {
                  break label132;
               }

               if (var16 != 0) {
                  var12 = 7;
               }
         }

         var16 = var12;
      }

      if (var6 != null) {
         switch (var16) {
            case 0:
               return var9;
            case 1:
               var16 = var2 / 2 % 2;
               if (var6 != null) {
                  var16 = var16 == 0 ? var9 : var10;
               }

               return var16;
            case 2:
               var16 = (var1 + var2) % 2;
               if (var6 != null) {
                  var16 = var16 == 0 ? var9 : var10;
               }

               return var16;
            case 3:
               float var20;
               var16 = (var20 = var7 - 0.5F) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
               if (var6 != null) {
                  var16 = var16 < 0 ? var9 : var10;
               }

               return var16;
            case 4:
               return UtilHelper3_2.fn1(var9, var10, 0.5F + 0.5F * (float)Math.sin(var7 * 6.0F + var4 * 1.5F + var8 * 3.0F));
            case 5:
               return UtilHelper3_2.fn1(UtilHelper3_2.fn4(var9, 0.72F), UtilHelper3_2.fn4(var10, 0.3F), var8);
            case 6:
               float var13 = var8 + 0.12F * (float)Math.sin(var4 * 9.0F + var1 * 1.3F) - 0.08F;
               var16 = ((UtilHelper3.fn28()) ? 1 : 0);
               if (var6 != null) {
                  var16 = var16 != 0 ? UtilHelper3.fn4(var8) : -15814;
               }

               int var14 = var16;
               var16 = ((UtilHelper3.fn28()) ? 1 : 0);
               if (var6 != null) {
                  var16 = var16 != 0 ? UtilHelper3_2.fn4(UtilHelper3.fn4(var8 + 0.3F), 0.5F) : -8777964;
               }

               int var15 = var16;
               return UtilHelper3_2.fn1(var15, var14, Math.max(0.0F, Math.min(1.0F, var13)));
            case 7:
               var16 = ((UtilHelper3.fn28()) ? 1 : 0);
               if (var6 != null) {
                  var16 = var16 != 0
                     ? UtilHelper3.fn4(var8 * 2.0F + var7 * 0.3F)
                     : UtilHelper3_2.fn1((float)((var8 * 0.8 + var7 * 0.15 + var4 * 0.12) % 1.0), 0.7F, 1.0F, 255);
               }

               return var16;
            default:
               var16 = var9;
         }
      }

      return UtilHelper3_2.fn1(var16, var10, var8);
   }

   private void fn1(BlockShapeCache var1, float var2, double var3, double var5, double var7) {
      Module[] var9;
      float var10;
      int var11;
      int var12;
      String var13;
      float var14;
      byte var15;
      int var83;
      var10 = UtilHelper1.fn20();
      Module[] var10000 = Category.fn120();
      var11 = var1.intVal1;
      var9 = var10000;
      var12 = var1.intVal2;
      var13 = this.field19.fn724();
      var14 = this.field23.fn718();
      var15 = (byte)((var13.equals("Hologram")) ? 1 : 0);
      byte var18 = -1;
      var83 = var13.hashCode();
      label374:
      if (var9 != null) {
         switch (var83) {
            case 68884316:
               var83 = ((var13.equals("Glass")) ? 1 : 0);
               if (var9 == null) {
                  break label374;
               }

               if (var83 == 0) {
                  break;
               }

               var18 = 0;
               if (var9 != null) {
                  break;
               }
            case 2424310:
               var83 = ((var13.equals("Neon")) ? 1 : 0);
               if (var9 == null) {
                  break label374;
               }

               if (var83 == 0) {
                  break;
               }

               var18 = 1;
               if (var9 != null) {
                  break;
               }
            case -440373695:
               var83 = ((var13.equals("Hologram")) ? 1 : 0);
               if (var9 == null) {
                  break label374;
               }

               if (var83 == 0) {
                  break;
               }

               var18 = 2;
               if (var9 != null) {
                  break;
               }
            case 1062183912:
               var83 = ((var13.equals("Wireframe")) ? 1 : 0);
               if (var9 == null) {
                  break label374;
               }

               if (var83 != 0) {
                  var18 = 3;
               }
         }

         var83 = var18;
      }
      float var16 = switch (var83) {
         case 0 -> var14 * 0.45F;
         case 1 -> var14 * 0.22F;
         case 2 -> var14 * 0.55F;
         case 3 -> 0.0F;
         default -> var14;
      };
      float[] var17 = new float[var11 * var12];
      double var54 = 0.35;
      double var20 = 0.85;
      double var22 = 0.4;
      int var24 = 0;

      label349:
      while (true) {
         var83 = var24;

         label346:
         while (var83 < var12) {
            var83 = 0;
            if (var9 == null) {
               break label349;
            }

            int var25 = 0;

            while (var25 < var11) {
               int var26 = var1.fn2(var25, var24);
               int var27 = var1.fn2(Math.max(0, var25 - 1), var24);
               int var28 = var1.fn2(Math.min(var11 - 1, var25 + 1), var24);
               int var29 = var1.fn2(var25, Math.max(0, var24 - 1));
               int var30 = var1.fn2(var25, Math.min(var12 - 1, var24 + 1));
               double var31 = var1.arr1[var28] - var1.arr1[var27];
               double var33 = var1.arr2[var28] - var1.arr2[var27];
               double var35 = var1.arr3[var28] - var1.arr3[var27];
               double var37 = var1.arr1[var30] - var1.arr1[var29];
               double var39 = var1.arr2[var30] - var1.arr2[var29];
               double var41 = var1.arr3[var30] - var1.arr3[var29];
               double var43 = var33 * var41 - var35 * var39;
               double var45 = var35 * var37 - var31 * var41;
               double var47 = var31 * var39 - var33 * var37;
               double var49 = Math.sqrt(var43 * var43 + var45 * var45 + var47 * var47);
               float var51 = 1.0F;
               if (var9 != null) {
                  double var92;
                  var83 = (var92 = var49 - 1.0E-9) == 0.0 ? 0 : (var92 < 0.0 ? -1 : 1);
                  if (var9 == null) {
                     continue label346;
                  }

                  if (var83 > 0 && this.field24.fn705()) {
                     double var52 = Math.abs((var43 * var54 + var45 * var20 + var47 * var22) / var49);
                     var51 = (float)(0.5 + 0.5 * var52);
                  }

                  var51 *= 0.82F + 0.18F * Math.min(1.0F, var24 / 2.0F);
                  var17[var26] = var51;
                  var25++;
               }

               if (var9 == null) {
                  break;
               }
            }

            var24++;
            if (var9 != null) {
               continue label349;
            }
            break;
         }

         float var93;
         var83 = (var93 = var16 - 0.01F) == 0.0F ? 0 : (var93 < 0.0F ? -1 : 1);
         break;
      }

      label326:
      if (var9 != null) {
         if (var83 > 0) {
            var24 = 0;

            label322:
            do {
               var83 = var24;

               label319:
               while (true) {
                  if (var83 >= var12 - 1) {
                     break label322;
                  }

                  var83 = 0;
                  if (var9 == null) {
                     break label326;
                  }

                  int var55 = 0;

                  while (true) {
                     if (var55 >= var11 - 1) {
                        break label319;
                     }

                     int var60 = this.fn1(var55, var24, var1, var10, var2);
                     float var65 = var16;
                     var83 = var15;
                     if (var9 == null) {
                        break;
                     }

                     if (var9 != null) {
                        if (var15 != 0) {
                           var65 = var16 * (0.55F + 0.45F * (float)Math.sin(var24 * 1.9F - var10 * 7.0F));
                        }

                        var83 = var1.fn2(var55, var24);
                     }

                     int var70 = var83;
                     int var74 = var1.fn2(var55 + 1, var24);
                     int var77 = var1.fn2(var55 + 1, var24 + 1);
                     int var81 = var1.fn2(var55, var24 + 1);
                     WorldFxRenderer.fn1(
                        var1.arr1[var70],
                        var1.arr2[var70],
                        var1.arr3[var70],
                        fn3(var60, var17[var70], var65),
                        var1.arr1[var74],
                        var1.arr2[var74],
                        var1.arr3[var74],
                        fn3(var60, var17[var74], var65),
                        var1.arr1[var77],
                        var1.arr2[var77],
                        var1.arr3[var77],
                        fn3(var60, var17[var77], var65),
                        var1.arr1[var81],
                        var1.arr2[var81],
                        var1.arr3[var81],
                        fn3(var60, var17[var81], var65),
                        (var15 != 0)
                     );
                     var55++;
                     if (var9 == null) {
                        break label319;
                     }
                  }
               }

               var24++;
            } while (var9 != null);
         }

         var24 = UtilHelper3_2.fn1(this.field21.fn50(var2), -1, 0.35F);
         var83 = ((var13.equals("Wireframe")) ? 1 : 0);
      }

      label300:
      if (var9 != null) {
         if (var83 != 0) {
            float var56 = 0.025F;
            int var61 = UtilHelper3_2.fn2(var24, var14);
            int var66 = 0;

            label296:
            do {
               var83 = var66;
               int var10001 = var12;

               label293:
               while (true) {
                  if (var83 >= var10001) {
                     break label296;
                  }

                  var83 = 0;
                  if (var9 == null) {
                     break label300;
                  }

                  int var71 = 0;

                  while (true) {
                     if (var71 >= var11) {
                        break label293;
                     }

                     int var75 = var1.fn2(var71, var66);
                     var83 = var71 + 1;
                     var10001 = var11;
                     if (var9 == null) {
                        break;
                     }

                     label288: {
                        label390: {
                           if (var9 != null) {
                              if (var83 < var11) {
                                 int var78 = var1.fn2(var71 + 1, var66);
                                 WorldFxRenderer.fn2(
                                    var1.arr1[var75], var1.arr2[var75], var1.arr3[var75], var1.arr1[var78], var1.arr2[var78], var1.arr3[var78], var56, var61
                                 );
                              }

                              var83 = var66 + 1;
                              if (var9 == null) {
                                 break label390;
                              }

                              var10001 = var12;
                           }

                           if (var83 >= var10001) {
                              break label288;
                           }

                           var83 = var1.fn2(var71, var66 + 1);
                        }

                        int var79 = var83;
                        WorldFxRenderer.fn2(
                           var1.arr1[var75], var1.arr2[var75], var1.arr3[var75], var1.arr1[var79], var1.arr2[var79], var1.arr3[var79], var56, var61
                        );
                     }

                     var71++;
                     if (var9 == null) {
                        break label293;
                     }
                  }
               }

               var66++;
            } while (var9 != null);
         }

         var83 = ((this.field25.fn705()) ? 1 : 0);
      }

      label263: {
         label392: {
            label261: {
               label393: {
                  label259: {
                     label394: {
                        label257:
                        if (var9 != null) {
                           if (var83 == 0) {
                              var83 = ((var13.equals("Neon")) ? 1 : 0);
                              if (var9 == null) {
                                 break label257;
                              }

                              if (var83 == 0) {
                                 var83 = ((var13.equals("Hologram")) ? 1 : 0);
                                 if (var9 == null) {
                                    break label259;
                                 }

                                 if (var83 == 0) {
                                    break label394;
                                 }
                              }
                           }

                           var83 = UtilHelper3_2.fn2(var24, var14);
                        }

                        int var57 = var83;
                        float var62 = var13.equals("Neon") ? 0.06F : 0.04F;
                        int var67 = 0;

                        label239: {
                           while (var67 < var11 - 1) {
                              fn1(var1, var1.fn2(var67, var12 - 1), var1.fn2(var67 + 1, var12 - 1), var62, var57);
                              fn1(var1, var1.fn2(var67, 0), var1.fn2(var67 + 1, 0), var62, var57);
                              var67++;
                              if (var9 == null) {
                                 break label239;
                              }

                              if (var9 == null) {
                                 break;
                              }
                           }

                           var67 = 0;
                        }

                        while (var67 < var12 - 1) {
                           fn1(var1, var1.fn2(0, var67), var1.fn2(0, var67 + 1), var62, var57);
                           fn1(var1, var1.fn2(var11 - 1, var67), var1.fn2(var11 - 1, var67 + 1), var62, var57);
                           var67++;
                           if (var9 == null) {
                              break label393;
                           }

                           if (var9 == null) {
                              break;
                           }
                        }
                     }

                     var83 = ((this.field20.fn98("Galaxy")) ? 1 : 0);
                  }

                  if (var9 == null) {
                     break label261;
                  }

                  if (var83 != 0) {
                     Random var58 = new Random(7L);
                     int var63 = 0;

                     while (var63 < var11 * var12 / 3) {
                        int var68 = var58.nextInt(var11);
                        int var72 = 1 + var58.nextInt(var12 - 1);
                        int var76 = var1.fn2(var68, var72);
                        float var80 = 0.5F + 0.5F * (float)Math.sin(var10 * (2.0F + var58.nextFloat() * 3.0F) + var63);
                        WorldFxRenderer.fn2(
                           NetEnum2.field2,
                           var1.arr1[var76] + var3 * 0.015,
                           var1.arr2[var76],
                           var1.arr3[var76] + var5 * 0.015,
                           0.05F + var58.nextFloat() * 0.04F,
                           0.0F,
                           UtilHelper3_2.fn2(-1, var80 * var14),
                           true
                        );
                        var63++;
                        if (var9 == null) {
                           break label392;
                        }

                        if (var9 == null) {
                           break;
                        }
                     }
                  }
               }

               var83 = ((this.field26.fn98("None")) ? 1 : 0);
            }

            if (var9 == null) {
               break label263;
            }

            if (var83 == 0) {
               this.fn1(var1, var2, var3, var5, var14);
            }
         }

         var83 = ((this.field30.fn705()) ? 1 : 0);
      }

      if (var9 != null) {
         if (var83 == 0) {
            return;
         }

         double var94;
         var83 = (var94 = var7 - 2.5) == 0.0 ? 0 : (var94 < 0.0 ? -1 : 1);
      }

      if (var9 != null) {
         if (var83 <= 0) {
            return;
         }

         var83 = ((Performance.fn81()) ? 1 : 0);
      }

      if (var9 != null) {
         if (var83 == 0) {
            return;
         }

         float var95;
         var83 = (var95 = this.field35.nextFloat() - 0.35F) == 0.0F ? 0 : (var95 < 0.0F ? -1 : 1);
      }

      if (var9 != null) {
         if (var83 >= 0) {
            return;
         }

         var83 = var1.fn2(this.field35.nextInt(var11), var12 - 1);
      }

      int var59;
      CoreHelper104 var64;
      int var90;
      var59 = var83;
      var64 = new CoreHelper104();
      String var69 = this.field31.fn724();
      byte var73 = -1;
      var90 = var69.hashCode();
      label171:
      if (var9 != null) {
         switch (var90) {
            case 80204865:
               var90 = ((var69.equals("Stars")) ? 1 : 0);
               if (var9 == null) {
                  break label171;
               }

               if (var90 == 0) {
                  break;
               }

               var73 = 0;
               if (var9 != null) {
                  break;
               }
            case -2137389811:
               var90 = ((var69.equals("Hearts")) ? 1 : 0);
               if (var9 == null) {
                  break label171;
               }

               if (var90 == 0) {
                  break;
               }

               var73 = 1;
               if (var9 != null) {
                  break;
               }
            case -1907807159:
               var90 = ((var69.equals("Petals")) ? 1 : 0);
               if (var9 == null) {
                  break label171;
               }

               if (var90 == 0) {
                  break;
               }

               var73 = 2;
               if (var9 != null) {
                  break;
               }
            case 2581923:
               var90 = ((var69.equals("Snow")) ? 1 : 0);
               if (var9 == null) {
                  break label171;
               }

               if (var90 != 0) {
                  var73 = 3;
               }
         }

         var90 = var73;
      }
      var64.field1 = switch (var90) {
         case 0 -> NetEnum2.field3;
         case 1 -> NetEnum2.field4;
         case 2 -> NetEnum2.field8;
         case 3 -> NetEnum2.field7;
         default -> NetEnum2.field12;
      };
      var64.doubleVal1 = var1.arr1[var59];
      var64.doubleVal2 = var1.arr2[var59];
      var64.doubleVal3 = var1.arr3[var59];
      var64.doubleVal4 = (this.field35.nextDouble() - 0.5) * 0.4;
      var64.doubleVal5 = 0.2 + this.field35.nextDouble() * 0.3;
      var64.doubleVal6 = (this.field35.nextDouble() - 0.5) * 0.4;
      var64.floatVal2 = 0.7F + this.field35.nextFloat() * 0.6F;
      var64.floatVal3 = 0.1F + this.field35.nextFloat() * 0.08F;
      var64.floatVal5 = (this.field35.nextFloat() - 0.5F) * 6.0F;
      var64.floatVal6 = this.field35.nextFloat();
      this.list1.add(var64);

      while (this.list1.size() > 200) {
         this.list1.remove(0);
         if (var9 == null) {
            break;
         }
      }
   }

   private static int fn3(int var0, float var1, float var2) {
      int var3 = Math.round(UtilHelper3_2.fn11(var0) * var1);
      int var4 = Math.round(UtilHelper3_2.fn12(var0) * var1);
      int var5 = Math.round(UtilHelper3_2.fn13(var0) * var1);
      return UtilHelper3_2.fn1(Math.round(UtilHelper3_2.fn10(var0) * var2), var3, var4, var5);
   }

   private static void fn1(BlockShapeCache var0, int var1, int var2, float var3, int var4) {
      WorldFxRenderer.fn2(var0.arr1[var1], var0.arr2[var1], var0.arr3[var1], var0.arr1[var2], var0.arr2[var2], var0.arr3[var2], var3, var4);
   }

   private void fn1(BlockShapeCache var1, float var2, double var3, double var5, float var7) {
      double var72 = 0.0;
      double var70 = 0.0;
      Module[] var8;
      int var67;
      String var10 = this.field26.fn724();
      Module[] var10000 = Category.fn120();
      int var11 = -1;
      var8 = var10000;
      var67 = var10.hashCode();
      label134:
      if (var8 != null) {
         switch (var67) {
            case 69599270:
               var67 = ((var10.equals("Heart")) ? 1 : 0);
               if (var8 == null) {
                  break label134;
               }

               if (var67 == 0) {
                  break;
               }

               var11 = 0;
               if (var8 != null) {
                  break;
               }
            case 2404129:
               var67 = ((var10.equals("Moon")) ? 1 : 0);
               if (var8 == null) {
                  break label134;
               }

               if (var67 == 0) {
                  break;
               }

               var11 = 1;
               if (var8 != null) {
                  break;
               }
            case -1582753002:
               var67 = ((var10.equals("Crystal")) ? 1 : 0);
               if (var8 == null) {
                  break label134;
               }

               if (var67 == 0) {
                  break;
               }

               var11 = 2;
               if (var8 != null) {
                  break;
               }
            case 80301919:
               var67 = ((var10.equals("Swirl")) ? 1 : 0);
               if (var8 == null) {
                  break label134;
               }

               if (var67 == 0) {
                  break;
               }

               var11 = 3;
               if (var8 != null) {
                  break;
               }
            case 68778607:
               var67 = ((var10.equals("Ghost")) ? 1 : 0);
               if (var8 == null) {
                  break label134;
               }

               if (var67 == 0) {
                  break;
               }

               var11 = 4;
               if (var8 != null) {
                  break;
               }
            case 2006435411:
               var67 = ((var10.equals("Butterfly")) ? 1 : 0);
               if (var8 == null) {
                  break label134;
               }

               if (var67 == 0) {
                  break;
               }

               var11 = 5;
               if (var8 != null) {
                  break;
               }
            case 1973786418:
               var67 = ((var10.equals("Snowflake")) ? 1 : 0);
               if (var8 == null) {
                  break label134;
               }

               if (var67 == 0) {
                  break;
               }

               var11 = 6;
               if (var8 != null) {
                  break;
               }
            case -347056906:
               var67 = ((var10.equals("Sparkle")) ? 1 : 0);
               if (var8 == null) {
                  break label134;
               }

               if (var67 != 0) {
                  var11 = 7;
               }
         }

         var67 = var11;
      }
      NetEnum2 var9;
      int var12;
      double var17;
      double var19;
      double var21;
      double var23;
      double var25;
      double var27;
      double var29;
      double var31;
      double var10001;
      label145: {
         var9 = switch (var67) {
            case 0 -> NetEnum2.field4;
            case 1 -> NetEnum2.field5;
            case 2 -> NetEnum2.field14;
            case 3 -> NetEnum2.field6;
            case 4 -> NetEnum2.field11;
            case 5 -> NetEnum2.field15;
            case 6 -> NetEnum2.field7;
            case 7 -> NetEnum2.field12;
            default -> NetEnum2.field3;
         };
         int var59 = var1.intVal1 / 2;
         var11 = Math.max(1, Math.round((var1.intVal2 - 1) * 0.32F));
         var12 = var1.fn2(var59, var11);
         int var13 = var1.fn2(var59 - 1, var11);
         int var14 = var1.fn2(Math.min(var1.intVal1 - 1, var59 + 1), var11);
         int var15 = var1.fn2(var59, var11 - 1);
         int var16 = var1.fn2(var59, var11 + 1);
         var17 = var1.arr1[var14] - var1.arr1[var13];
         var19 = var1.arr2[var14] - var1.arr2[var13];
         var21 = var1.arr3[var14] - var1.arr3[var13];
         var23 = var1.arr1[var16] - var1.arr1[var15];
         var25 = var1.arr2[var16] - var1.arr2[var15];
         var27 = var1.arr3[var16] - var1.arr3[var15];
         var29 = Math.sqrt(var17 * var17 + var19 * var19 + var21 * var21);
         var31 = Math.sqrt(var23 * var23 + var25 * var25 + var27 * var27);
         double var74;
         var67 = (var74 = var29 - 1.0E-6) == 0.0 ? 0 : (var74 < 0.0 ? -1 : 1);
         if (var8 != null) {
            if (var67 < 0) {
               return;
            }

            var70 = var31;
            var10001 = 1.0E-6;
            if (var8 == null) {
               break label145;
            }

            double var75;
            var67 = (var75 = var31 - 1.0E-6) == 0.0 ? 0 : (var75 < 0.0 ? -1 : 1);
         }

         if (var67 < 0) {
            return;
         }

         var70 = this.field27.fn724();
         var10001 = 2.0;
      }

      double var35;
      double var37;
      double var39;
      double var41;
      label77: {
         double var33 = var70 / var10001;
         var17 = var17 / var29 * var33;
         var19 = var19 / var29 * var33;
         var21 = var21 / var29 * var33;
         var23 = var23 / var31 * var33;
         var25 = var25 / var31 * var33;
         var27 = var27 / var31 * var33;
         var35 = var19 * var27 - var21 * var25;
         var37 = var21 * var23 - var17 * var27;
         var39 = var17 * var25 - var19 * var23;
         var41 = Math.sqrt(var35 * var35 + var37 * var37 + var39 * var39);
         double var76;
         var67 = (var76 = var41 - 1.0E-9) == 0.0 ? 0 : (var76 < 0.0 ? -1 : 1);
         if (var8 != null) {
            if (var67 < 0) {
               return;
            }

            var72 = var35 * var3 + var39 * var5;
            if (var8 == null) {
               break label77;
            }

            double var77;
            var67 = (var77 = var72 - 0.0) == 0.0 ? 0 : (var77 < 0.0 ? -1 : 1);
         }

         var72 = var67 >= 0 ? 1.0 : -1.0;
      }

      double var51;
      double var53;
      double var55;
      int var57;
      label68: {
         double var43 = var72;
         double var45 = var35 / var41 * 0.012 * var43;
         double var47 = var37 / var41 * 0.012 * var43;
         double var49 = var39 / var41 * 0.012 * var43;
         var51 = var1.arr1[var12] + var45 + var23 * 0.4;
         var53 = var1.arr2[var12] + var47 + var25 * 0.4;
         var55 = var1.arr3[var12] + var49 + var27 * 0.4;
         var57 = UtilHelper3_2.fn2(UtilHelper3_2.fn1(this.field22.fn50(var2), -1, 0.55F), var7);
         var67 = ((this.field28.fn705()) ? 1 : 0);
         if (var8 != null) {
            if (var67 == 0) {
               break label68;
            }

            var67 = UtilHelper3_2.fn2(this.field21.fn50(var2), var7 * 0.6F);
         }

         int var58 = var67;
         WorldFxRenderer.fn1(
            NetEnum2.field1,
            var51 - var17 * 2.0 - var23 * 2.0,
            var53 - var19 * 2.0 - var25 * 2.0,
            var55 - var21 * 2.0 - var27 * 2.0,
            var51 + var17 * 2.0 - var23 * 2.0,
            var53 + var19 * 2.0 - var25 * 2.0,
            var55 + var21 * 2.0 - var27 * 2.0,
            var51 + var17 * 2.0 + var23 * 2.0,
            var53 + var19 * 2.0 + var25 * 2.0,
            var55 + var21 * 2.0 + var27 * 2.0,
            var51 - var17 * 2.0 + var23 * 2.0,
            var53 - var19 * 2.0 + var25 * 2.0,
            var55 - var21 * 2.0 + var27 * 2.0,
            var58,
            true
         );
      }

      WorldFxRenderer.fn1(
         var9,
         var51 - var17 - var23,
         var53 - var19 - var25,
         var55 - var21 - var27,
         var51 + var17 - var23,
         var53 + var19 - var25,
         var55 + var21 - var27,
         var51 + var17 + var23,
         var53 + var19 + var25,
         var55 + var21 + var27,
         var51 - var17 + var23,
         var53 - var19 + var25,
         var55 - var21 + var27,
         var57,
         this.field28.fn705()
      );
   }

   private void fn334() {
      Module[] var10000 = Category.fn120();
      float var2 = UtilHelper1.fn18();
      Iterator var3 = this.list1.iterator();
      Module[] var1 = var10000;

      while (var3.hasNext()) {
         label21: {
            CoreHelper104 var4 = (CoreHelper104)var3.next();
            int var6 = ((var4.fn1(var2, 0.6F, false)) ? 1 : 0);
            if (var1 != null) {
               if (var6 == 0) {
                  var3.remove();
                  if (var1 != null) {
                     break label21;
                  }
               }

               var6 = UtilHelper3_2.fn2(UtilHelper3_2.fn1(this.field21.fn50(var4.floatVal6), -1, 0.3F), var4.fn345());
            }

            int var5 = var6;
            WorldFxRenderer.fn2(var4.field1, var4.doubleVal1, var4.doubleVal2, var4.doubleVal3, var4.floatVal3, var4.floatVal4, var5, true);
         }

         if (var1 == null) {
            break;
         }
      }
   }
}
