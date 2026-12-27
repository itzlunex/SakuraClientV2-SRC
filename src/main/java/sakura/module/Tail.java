package sakura.module;

import java.util.HashMap;
import java.util.Map;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import sakura.core.Category;
import sakura.core.CoreHelper52;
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

public class Tail extends ModuleHelper47 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Style", "Cat", "Cat", "Fox", "Dragon", "Devil", "Mermaid", "Ribbon"));
   private final EventHelper4 field2 = this.fn1(new EventHelper4("Shape"));
   private final NumberSetting field3 = this.field2.fn8(new NumberSetting("Length", 1.1, 0.4, 2.5, 0.05, "x"));
   private final NumberSetting field4 = this.field2.fn8(new NumberSetting("Thickness", 1.0, 0.3, 2.5, 0.05, "x"));
   private final NumberSetting field5 = this.field2.fn8(new NumberSetting("Segments", 14.0, 6.0, 24.0, 1.0));
   private final NumberSetting field6 = this.field2.fn8(new NumberSetting("Droop", 0.7, -0.3, 1.6, 0.05));
   private final NumberSetting field7 = this.field2.fn8(new NumberSetting("Tip Curl", 0.2, -0.6, 0.8, 0.05));
   private final NumberSetting field8 = this.field2.fn8(new NumberSetting("Height", 0.0, -0.4, 0.4, 0.02));
   private final EventHelper4 field9 = this.fn1(new EventHelper4("Physics"));
   private final NumberSetting field10 = this.field9.fn8(new NumberSetting("Stiffness", 1.0, 0.2, 3.0, 0.05, "x"));
   private final NumberSetting field11 = this.field9.fn8(new NumberSetting("Damping", 0.7, 0.3, 0.98, 0.02));
   private final NumberSetting field12 = this.field9.fn8(new NumberSetting("Wag Speed", 1.0, 0.0, 4.0, 0.1, "x"));
   private final NumberSetting field13 = this.field9.fn8(new NumberSetting("Wag Amount", 0.4, 0.0, 1.5, 0.05));
   private final EventHelper2 field14 = this.field9.fn8(new EventHelper2("Wag When Moving", true));
   private final EventHelper2 field15 = this.field9.fn8(new EventHelper2("Bounce On Land", true));
   private final EventHelper4 field16 = this.fn1(new EventHelper4("Look"));
   private final EventHelper3 field17 = this.field16.fn8(new EventHelper3("Palette", "Style", "Style", "Theme", "Custom"));
   private final ColorSetting field18 = this.field16.fn8(new ColorSetting("Color", -4608513, false));
   private final ColorSetting field19 = this.field16.fn8(new ColorSetting("Tip Color", -1, false));
   private final EventHelper3 field20 = this.field16.fn8(new EventHelper3("Material", "Solid", "Solid", "Neon", "Glow"));
   private final NumberSetting field21 = this.field16.fn8(new NumberSetting("Opacity", 1.0, 0.1, 1.0, 0.05));
   private final EventHelper2 field22 = this.field16.fn8(new EventHelper2("Details", true));
   private final EventHelper2 field23 = this.fn1(new EventHelper2("Other Players", true));
   private final EventHelper2 field24 = this.fn1(new EventHelper2("Show In First Person", false));
   private final Map<Integer, CoreHelper52> map1 = new HashMap<>();

   public Tail() {
      super("Tail", "Animated tails with physics: cat, fox, dragon, devil, mermaid and ribbon", Category.field1, SubCategory.field26);
      this.field18.fn1(() -> this.field17.fn98("Custom"));
      this.field19.fn1(() -> this.field17.fn98("Custom"));
   }

   @Override
   public String fn84() {
      return this.field1.fn724();
   }

   @Override
   public void fn76() {
      this.map1.clear();
   }

   private int[] fn85() {
      EventHelper3 var4 = null;
      Module[] var1 = Category.fn120();
      int var10000 = ((UtilHelper3.fn28()) ? 1 : 0);
      if (var1 != null) {
         if (var10000 != 0) {
            return new int[]{UtilHelper3.fn4(0.0F), UtilHelper3.fn4(0.4F)};
         }

         var10000 = ((this.field17.fn98("Theme")) ? 1 : 0);
      }

      label94: {
         if (var1 != null) {
            if (var10000 != 0) {
               return new int[]{SakuraBootstrap.fn625().fn648(), SakuraBootstrap.fn625().fn649()};
            }

            var4 = this.field17;
            if (var1 == null) {
               break label94;
            }

            var10000 = ((this.field17.fn98("Custom")) ? 1 : 0);
         }

         if (var10000 != 0) {
            return new int[]{this.field18.fn50(0.0F), this.field19.fn50(0.5F)};
         }
      }

      String var2 = this.field1.fn724();
      byte var3 = -1;
      var10000 = var2.hashCode();
      label83:
      if (var1 != null) {
         switch (var10000) {
            case 70831:
               var10000 = ((var2.equals("Fox")) ? 1 : 0);
               if (var1 == null) {
                  break label83;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 0;
               if (var1 != null) {
                  break;
               }
            case 2055055923:
               var10000 = ((var2.equals("Dragon")) ? 1 : 0);
               if (var1 == null) {
                  break label83;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 1;
               if (var1 != null) {
                  break;
               }
            case 65925080:
               var10000 = ((var2.equals("Devil")) ? 1 : 0);
               if (var1 == null) {
                  break label83;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 2;
               if (var1 != null) {
                  break;
               }
            case -1676491159:
               var10000 = ((var2.equals("Mermaid")) ? 1 : 0);
               if (var1 == null) {
                  break label83;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 3;
               if (var1 != null) {
                  break;
               }
            case -1847389962:
               var10000 = ((var2.equals("Ribbon")) ? 1 : 0);
               if (var1 == null) {
                  break label83;
               }

               if (var10000 != 0) {
                  var3 = 4;
               }
         }

         var10000 = var3;
      }

      if (var1 != null) {
         switch (var10000) {
            case 0:
               return new int[]{-2069974, -724760};
            case 1:
               return new int[]{-13730490, -6553750};
            case 2:
               return new int[]{-12972520, -50614};
            case 3:
               return new int[]{-13654332, -6491905};
            case 4:
               return new int[]{-4608513, -1};
            default:
               var10000 = 2;
         }
      }

      int[] var6 = new int[var10000];
      var6[0] = -11911096;
      var6[1] = -1186064;
      return var6;
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      boolean var11 = false;
      Module[] var3 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var3 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      if (var10000.field_1687 != null) {
         double var4;
         float var6;
         label87: {
            label86: {
               label97: {
                  var4 = UtilHelper1.fn19();
                  var6 = Math.min(0.05F, UtilHelper1.fn18());
                  boolean var7 = mcObj1.field_1690.method_31044().method_31034();
                  var11 = var7;
                  if (var3 != null) {
                     if (!var7) {
                        break label97;
                     }

                     var11 = this.field24.fn705();
                  }

                  if (var3 == null) {
                     break label87;
                  }

                  if (!var11) {
                     break label86;
                  }
               }

               this.fn1(mcObj1.field_1724, var2, var6, var4, true);
            }

            var11 = this.field23.fn705();
         }

         if (var3 != null) {
            if (var11) {
               int var8 = 0;

               for (class_1657 var10 : mcObj1.field_1687.method_18456()) {
                  if (var3 == null) {
                     return;
                  }

                  label100: {
                     class_1657 var12 = var10;
                     if (var3 != null) {
                        if (var10 == mcObj1.field_1724) {
                           break label100;
                        }

                        var12 = var10;
                     }

                     int var13 = ((var12.method_5767()) ? 1 : 0);
                     if (var3 != null) {
                        if (var13 != 0) {
                           break label100;
                        }

                        var13 = ((var10.method_5805()) ? 1 : 0);
                     }

                     if (var3 != null) {
                        if (var13 == 0) {
                           break label100;
                        }

                        double var14;
                        var13 = (var14 = var10.method_5858(mcObj1.field_1724) - 2304.0) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
                     }

                     if (var3 != null) {
                        if (var13 > 0) {
                           break label100;
                        }

                        this.fn1(var10, var2, var6, var4, true);
                        var13 = ++var8;
                     }

                     if (var13 >= 10 && var3 != null) {
                        break;
                     }
                  }

                  if (var3 == null) {
                     break;
                  }
               }
            }

            this.map1.values().removeIf(var2x -> {
               Module[] var3x = Category.fn120();
               double var4x;
               int var10000x = (var4x = var4 - var2x.doubleVal1 - 3.0) == 0.0 ? 0 : (var4x < 0.0 ? -1 : 1);
               if (var3x != null) {
                  var10000x = var10000x > 0 ? 1 : 0;
               }

               return var10000x != 0;
            });
         }
      }
   }

   private void fn1(class_1657 var1, float var2, float var3, double var4, boolean var6) {
      double var85 = 0.0;
      boolean var84 = false;
      Module[] var7;
      int var8;
      CoreHelper52 var9;
      CoreHelper52 var82;
      label120: {
         Module[] var10000 = Category.fn120();
         var8 = this.field5.fn719();
         var9 = this.map1.get(var1.method_5628());
         var7 = var10000;
         label112:
         if (var7 != null) {
            if (var9 != null) {
               var82 = var9;
               if (var7 == null) {
                  break label120;
               }

               if (var9.arr1.length == var8 + 1) {
                  break label112;
               }
            }

            var9 = new CoreHelper52();
            var9.arr1 = new double[var8 + 1][3];
            var9.arr2 = new double[var8 + 1][3];
            this.map1.put(var1.method_5628(), var9);
         }

         var82 = var9;
      }

      var82.doubleVal1 = var4;
      float var10 = class_3532.method_17821(var2, var1.field_6220, var1.field_6283);
      double var11 = Math.toRadians(var10);
      double var13 = Math.sin(var11);
      double var15 = -Math.cos(var11);
      double var17 = -Math.cos(var11);
      double var19 = -Math.sin(var11);
      class_243 var21 = var1.method_30950(var2);
      boolean var22 = var1.method_18276();
      double var23 = var21.field_1351 + var1.method_17682() * (var22 ? 0.32 : 0.42) + this.field8.fn718();
      double var25 = 0.16 + (var22 ? 0.14 : 0.0);
      class_243 var27 = var1.method_18798();
      double var28 = Math.hypot(var27.field_1352, var27.field_1350);
      boolean var30 = var1.method_24828();
      if (var7 != null) {
         label100: {
            if (this.field15.fn705()) {
               var82 = var9;
               if (var7 == null) {
                  break label100;
               }

               if (!var9.flag1 && var30) {
                  var9.doubleVal2 = 1.0;
               }
            }

            var9.flag1 = var30;
            var82 = var9;
         }

         var82.doubleVal2 = var9.doubleVal2 * Math.exp(-6.0F * var3);
      }

      double var31 = var21.field_1352 + var13 * var25;
      double var33 = var21.field_1350 + var15 * var25;
      var9.arr1[0][0] = var31;
      var9.arr1[0][1] = var23;
      var9.arr1[0][2] = var33;
      double var35 = this.field3.fn718() * (this.field1.fn98("Ribbon") ? 0.11 : 0.13);
      double var37 = this.field13.fn718() * (this.field14.fn705() ? 1.0 + Math.min(1.5, var28 * 3.0) : 1.0);
      double var39 = var4 * (1.5 + this.field12.fn718());
      double var41 = this.field10.fn718() * 60.0F;
      double var43 = this.field11.fn718();
      int var45 = 1;

      while (true) {
         if (var45 <= var8) {
            double var46 = (double)var45 / var8;
            double var48 = 0.5;
            double var50 = -var48 * (1.0 - var46)
               + this.field6.fn718() * var46
               + this.field7.fn718() * var46 * var46
               - var9.doubleVal2 * 0.7 * var46
               - Math.min(0.7, var28 * 3.0) * var46;
            double var52 = Math.sin(var39 - var45 * 0.5) * var37 * var46 + var9.doubleVal2 * 0.0;
            double var54 = var13 * Math.cos(var50) + var17 * var52;
            double var56 = var15 * Math.cos(var50) + var19 * var52;
            double var58 = -Math.sin(var50);
            double var60 = Math.sqrt(var54 * var54 + var58 * var58 + var56 * var56);
            double var62 = var9.arr1[var45 - 1][0] + var54 / var60 * var35;
            double var64 = var9.arr1[var45 - 1][1] + var58 / var60 * var35;
            double var66 = var9.arr1[var45 - 1][2] + var56 / var60 * var35;
            double[] var68 = var9.arr1[var45];
            double[] var69 = var9.arr2[var45];
            double var86;
            var84 = (((var86 = var68[0] - 0.0) == 0.0 ? 0 : (var86 < 0.0 ? -1 : 1)) != 0);
            if (var7 == null) {
               break;
            }

            double var10001;
            label118: {
               label87:
               if (var7 != null) {
                  if (!var84) {
                     double var87;
                     var84 = (((var87 = var68[1] - 0.0) == 0.0 ? 0 : (var87 < 0.0 ? -1 : 1)) != 0);
                     if (var7 == null) {
                        break label87;
                     }

                     if (!var84) {
                        double var88;
                        var84 = (((var88 = var68[2] - 0.0) == 0.0 ? 0 : (var88 < 0.0 ? -1 : 1)) != 0);
                        if (var7 == null) {
                           break label87;
                        }

                        if (!var84) {
                           var68[0] = var62;
                           var68[1] = var64;
                           var68[2] = var66;
                        }
                     }
                  }

                  var85 = Math.abs(var68[0] - var31);
                  var10001 = 20.0;
                  if (var7 == null) {
                     break label118;
                  }

                  double var89;
                  var84 = (((var89 = var85 - 20.0) == 0.0 ? 0 : (var89 < 0.0 ? -1 : 1)) != 0);
               }

               if (((var84 ? 1 : 0)) > 0) {
                  var68[0] = var62;
                  var68[1] = var64;
                  var68[2] = var66;
                  var69[0] = var69[1] = var69[2] = 0.0;
               }

               var69[0] += (var62 - var68[0]) * var41 * var3;
               var69[1] += (var64 - var68[1]) * var41 * var3;
               var69[2] += (var66 - var68[2]) * var41 * var3;
               var85 = 1.0 - var43;
               var10001 = var3 * 60.0F;
            }

            double var70 = Math.pow(var85, var10001);
            var69[0] *= var70;
            var69[1] *= var70;
            var69[2] *= var70;
            var68[0] += var69[0] * var3;
            var68[1] += var69[1] * var3;
            var68[2] += var69[2] * var3;
            double var72 = var68[0] - var9.arr1[var45 - 1][0];
            double var74 = var68[1] - var9.arr1[var45 - 1][1];
            double var76 = var68[2] - var9.arr1[var45 - 1][2];
            double var78 = Math.sqrt(var72 * var72 + var74 * var74 + var76 * var76);
            if (var7 != null) {
               if (var78 > 1.0E-6) {
                  double var80 = var35 / var78;
                  var68[0] = var9.arr1[var45 - 1][0] + var72 * var80;
                  var68[1] = var9.arr1[var45 - 1][1] + var74 * var80;
                  var68[2] = var9.arr1[var45 - 1][2] + var76 * var80;
               }

               var45++;
            }

            if (var7 != null) {
               continue;
            }
         }

         var84 = var6;
         break;
      }

      if (var84) {
         this.fn1(var9, var8);
      }
   }

   private void fn1(CoreHelper52 var1, int var2) {
      double[] var60 = null;
      int var83 = 0;
      float[] var85 = null;
      int var86 = 0;
      int var89 = 0;
      Module[] var10000 = Category.fn120();
      int[] var4 = this.fn85();
      float var5 = this.field21.fn718();
      int var6 = var2 + 1;
      double[] var7 = new double[var6];
      double[] var8 = new double[var6];
      double[] var9 = new double[var6];
      float[] var10 = new float[var6];
      int[] var11 = new int[var6];
      Module[] var3 = var10000;
      float var12 = this.field4.fn718();
      String var13 = this.field1.fn724();
      int var14 = 0;

      while (true) {
         if (var14 <= var2) {
            float var15 = (float)var14 / var2;
            var7[var14] = var1.arr1[var14][0];
            var8[var14] = var1.arr1[var14][1];
            var9[var14] = var1.arr1[var14][2];
            byte var18 = -1;
            int var79 = var13.hashCode();
            if (var3 == null) {
               break;
            }

            label304:
            if (var3 != null) {
               switch (var79) {
                  case 67510:
                     var79 = ((var13.equals("Cat")) ? 1 : 0);
                     if (var3 == null) {
                        break label304;
                     }

                     if (var79 == 0) {
                        break;
                     }

                     var18 = 0;
                     if (var3 != null) {
                        break;
                     }
                  case 70831:
                     var79 = ((var13.equals("Fox")) ? 1 : 0);
                     if (var3 == null) {
                        break label304;
                     }

                     if (var79 == 0) {
                        break;
                     }

                     var18 = 1;
                     if (var3 != null) {
                        break;
                     }
                  case 2055055923:
                     var79 = ((var13.equals("Dragon")) ? 1 : 0);
                     if (var3 == null) {
                        break label304;
                     }

                     if (var79 == 0) {
                        break;
                     }

                     var18 = 2;
                     if (var3 != null) {
                        break;
                     }
                  case 65925080:
                     var79 = ((var13.equals("Devil")) ? 1 : 0);
                     if (var3 == null) {
                        break label304;
                     }

                     if (var79 == 0) {
                        break;
                     }

                     var18 = 3;
                     if (var3 != null) {
                        break;
                     }
                  case -1676491159:
                     var79 = ((var13.equals("Mermaid")) ? 1 : 0);
                     if (var3 == null) {
                        break label304;
                     }

                     if (var79 != 0) {
                        var18 = 4;
                     }
               }

               var79 = var18;
            }

            float var80 = switch (var79) {
               case 0, 1 -> 0.7F + 0.5F * (float)Math.sin(var15 * Math.PI * 0.6);
               case 2 -> 1.0F - 0.85F * var15;
               case 3 -> {
                  float var81 = 0.5F * (1.0F - var15);
                  float var10001 = var15;
                  if (var3 != null) {
                     var10001 = var15 > 0.82F ? 1.6F : 0.0F;
                  }

                  yield var81 + var10001;
               }
               case 4 -> 0.5F + 0.3F * var15;
               default -> 1.0F - 0.8F * var15;
            };

            int var82;
            int var91;
            float var94;
            label294: {
               float var16 = var80;
               var10[var14] = 0.15F * var12 * Math.max(0.05F, var16);
               var82 = var4[0];
               var91 = var4[1];
               int var10002 = ((var13.equals("Fox")) ? 1 : 0);
               if (var3 != null) {
                  if (var10002 == 0) {
                     var94 = var15;
                     break label294;
                  }

                  var94 = var15;
                  if (var3 == null) {
                     break label294;
                  }

                  float var96;
                  var10002 = (var96 = var15 - 0.7F) == 0.0F ? 0 : (var96 < 0.0F ? -1 : 1);
               }

               var94 = var10002 > 0 ? 1.0F : 0.0F;
            }

            int var17 = UtilHelper3_2.fn1(var82, var91, var94);
            var11[var14] = UtilHelper3_2.fn2(var17, var5);
            var14++;
            if (var3 != null) {
               continue;
            }
         }

         var14 = ((this.field20.fn98("Neon")) ? 1 : 0);
         this.field20.fn98("Glow");
         break;
      }

      var83 = ((var13.equals("Cat")) ? 1 : 0);
      label283:
      if (var3 != null) {
         if (var83 == 0) {
            var83 = ((var13.equals("Fox")) ? 1 : 0);
            if (var3 == null) {
               break label283;
            }

            if (var83 == 0) {
               var83 = 0;
               break label283;
            }
         }

         var83 = 1;
      }

      byte var56 = (byte)((byte)(var83));
      int var84 = var56;
      if (var3 != null) {
         label264:
         if (var56 != 0) {
            float[] var57 = new float[var6];
            int[] var61 = new int[var6];
            int var19 = 0;

            while (var19 < var6) {
               var57[var19] = var10[var19] * 3.2F;
               var61[var19] = UtilHelper3_2.fn2(var11[var19], var5 * 0.5F);
               var19++;
               if (var3 == null) {
                  break label264;
               }

               if (var3 == null) {
                  break;
               }
            }

            WorldFxRenderer.fn1(var7, var8, var9, var6, var57, var61, NetEnum2.field1);
         }

         var84 = ((this.field20.fn98("Solid")) ? 1 : 0);
      }

      label260: {
         label343: {
            if (var3 != null) {
               if (var84 != 0) {
                  WorldFxRenderer.fn1(var7, var8, var9, var6, var10, var11, NetEnum2.field2);
                  if (var3 != null) {
                     break label343;
                  }
               }

               var84 = var6;
            }

            float[] var58 = new float[var84];
            int var62 = 0;

            while (true) {
               if (var62 < var6) {
                  var85 = var58;
                  if (var3 == null) {
                     break;
                  }

                  var58[var62] = var10[var62] * (var14 != 0 ? 2.2F : 3.0F);
                  var62++;
                  if (var3 != null) {
                     continue;
                  }
               }

               WorldFxRenderer.fn1(var7, var8, var9, var6, var58, var11, NetEnum2.field1);
               var86 = var14;
               if (var3 == null) {
                  break label260;
               }

               if (var14 == 0) {
                  break label343;
               }

               var85 = new float[var6];
               break;
            }

            float[] var63 = var85;
            int[] var67 = new int[var6];
            int var20 = 0;

            while (var20 < var6) {
               var63[var20] = var10[var20] * 0.5F;
               var67[var20] = UtilHelper3_2.fn2(UtilHelper3_2.fn1(var11[var20], -1, 0.6F), var5);
               var20++;
               if (var3 == null) {
                  break label343;
               }

               if (var3 == null) {
                  break;
               }
            }

            WorldFxRenderer.fn1(var7, var8, var9, var6, var63, var67, NetEnum2.field2);
         }

         var86 = ((this.field22.fn705()) ? 1 : 0);
      }

      if (var3 != null) {
         if (var86 == 0) {
            return;
         }

         var86 = 1;
      }

      int var59 = var86;

      while (var59 < var2) {
         double var64 = var1.arr1[var59 + 1][0] - var1.arr1[var59 - 1][0];
         double var70 = var1.arr1[var59 + 1][1] - var1.arr1[var59 - 1][1];
         double var22 = var1.arr1[var59 + 1][2] - var1.arr1[var59 - 1][2];
         double var24 = Math.sqrt(var64 * var64 + var70 * var70 + var22 * var22);
         if (var3 == null) {
            return;
         }

         label216:
         if (var3 != null) {
            if (!(var24 < 1.0E-6)) {
               var64 /= var24;
               var70 /= var24;
               var22 /= var24;
               double var26 = var22;
               double var28 = 0.0;
               double var30 = -var64;
               double var32 = Math.hypot(var22, var30);
               double var87 = var32;
               double var92 = 1.0E-6;
               if (var3 != null) {
                  if (var32 > 1.0E-6) {
                     var26 = var22 / var32;
                     var30 /= var32;
                  }

                  var87 = var70 * var30;
                  var92 = var22 * var28;
               }

               double var34 = var87 - var92;
               double var36 = var22 * var26 - var64 * var30;
               double var38 = var64 * var28 - var70 * var26;
               float var40 = (float)var59 / var2;
               int var41 = UtilHelper3_2.fn2(UtilHelper3_2.fn1(var4[0], var4[1], var40), var5);
               double var42 = var10[var59] * 3.2;
               byte var45 = -1;
               int var88 = var13.hashCode();
               if (var3 != null) {
                  switch (var88) {
                     case 2055055923:
                        var88 = ((var13.equals("Dragon")) ? 1 : 0);
                        if (var3 == null) {
                           break;
                        }

                        if (var88 != 0) {
                           var45 = 0;
                        }
                     default:
                        var88 = var45;
                  }
               }

               switch (var88) {
                  case 0:
                     double var46 = var42 * 1.4 * (1.0F - var40);
                     WorldFxRenderer.fn2(
                        var1.arr1[var59][0],
                        var1.arr1[var59][1],
                        var1.arr1[var59][2],
                        var1.arr1[var59][0] + var34 * var46,
                        var1.arr1[var59][1] + var36 * var46,
                        var1.arr1[var59][2] + var38 * var46,
                        (float)(var10[var59] * 0.8),
                        UtilHelper3_2.fn2(UtilHelper3_2.fn1(var4[1], -1, 0.3F), var5)
                     );
                     if (var3 == null) {
                        break label216;
                     }

                     if (var59 % 2 == 0) {
                        WorldFxRenderer.fn2(
                           NetEnum2.field14,
                           var1.arr1[var59][0] + var34 * var42 * 0.3,
                           var1.arr1[var59][1] + var36 * var42 * 0.3,
                           var1.arr1[var59][2] + var38 * var42 * 0.3,
                           (float)(var42 * 1.1),
                           0.0F,
                           UtilHelper3_2.fn2(var41, var5 * 0.6F),
                           false
                        );
                     }
               }
            }

            var59++;
         }

         if (var3 == null) {
            break;
         }
      }

      double var27;
      int var39;
      double var69;
      double var72;
      double var74;
      double var75;
      var60 = var1.arr1[var2];
      double[] var66 = var1.arr1[var2 - 1];
      double var68 = var60[0] - var66[0];
      double var21 = var60[1] - var66[1];
      double var23 = var60[2] - var66[2];
      double var25 = Math.max(1.0E-6, Math.sqrt(var68 * var68 + var21 * var21 + var23 * var23));
      var69 = var68 / var25;
      var72 = var21 / var25;
      var74 = var23 / var25;
      double var29 = -var69;
      double var31 = Math.max(1.0E-6, Math.hypot(var74, var29));
      var27 = var74 / var31;
      var75 = var29 / var31;
      double var33 = var72 * var75;
      double var35 = var74 * var27 - var69 * var75;
      double var37 = -var72 * var27;
      var39 = UtilHelper3_2.fn2(var4[1], var5);
      byte var76 = -1;
      var89 = (byte)((byte)(var13.hashCode()));
      label176:
      if (var3 != null) {
         switch (var89) {
            case 65925080:
               var89 = (byte)((var13.equals("Devil")) ? 1 : 0);
               if (var3 == null) {
                  break label176;
               }

               if (var89 == 0) {
                  break;
               }

               var76 = 0;
               if (var3 != null) {
                  break;
               }
            case -1676491159:
               var89 = (byte)((var13.equals("Mermaid")) ? 1 : 0);
               if (var3 == null) {
                  break label176;
               }

               if (var89 == 0) {
                  break;
               }

               var76 = 1;
               if (var3 != null) {
                  break;
               }
            case 70831:
               var89 = (byte)((var13.equals("Fox")) ? 1 : 0);
               if (var3 == null) {
                  break label176;
               }

               if (var89 == 0) {
                  break;
               }

               var76 = 2;
               if (var3 != null) {
                  break;
               }
            case 67510:
               var89 = (byte)((var13.equals("Cat")) ? 1 : 0);
               if (var3 == null) {
                  break label176;
               }

               if (var89 != 0) {
                  var76 = 3;
               }
         }

         var89 = var76;
      }

      switch (var89) {
         case 0:
            double var77 = this.field4.fn718() * 0.2;
            double var44 = var60[0] + var69 * var77 * 1.6;
            double var78 = var60[1] + var72 * var77 * 1.6;
            double var48 = var60[2] + var74 * var77 * 1.6;
            WorldFxRenderer.fn1(
               var44,
               var78,
               var48,
               var39,
               var60[0] + var27 * var77,
               var60[1],
               var60[2] + var75 * var77,
               var39,
               var60[0] - var69 * var77 * 0.5,
               var60[1] - var72 * var77 * 0.5,
               var60[2] - var74 * var77 * 0.5,
               var39,
               var60[0] - var27 * var77,
               var60[1],
               var60[2] - var75 * var77,
               var39,
               false
            );
            if (var3 != null) {
               break;
            }
         case 1:
            double var50 = this.field4.fn718() * 0.45;
            int var52 = UtilHelper3_2.fn2(var4[1], var5 * 0.6F);
            int var53 = 0;

            while (var53 < 2) {
               if (var3 == null) {
                  return;
               }

               double var54 = var53 == 0 ? 1.0 : -1.0;
               WorldFxRenderer.fn1(
                  var60[0],
                  var60[1],
                  var60[2],
                  UtilHelper3_2.fn2(var4[0], var5),
                  var60[0] + (var69 * 0.5 + var27 * var54) * var50,
                  var60[1] + var72 * 0.5 * var50 + 0.02,
                  var60[2] + (var74 * 0.5 + var75 * var54) * var50,
                  var52,
                  var60[0] + (var69 - var27 * var54 * 0.3) * var50,
                  var60[1] + (var72 - 0.6) * var50,
                  var60[2] + (var74 - var75 * var54 * 0.3) * var50,
                  var52,
                  var60[0] + var69 * var50 * 0.3,
                  var60[1] + var72 * var50 * 0.3 - var50 * 0.4,
                  var60[2] + var74 * var50 * 0.3,
                  UtilHelper3_2.fn2(var4[0], var5),
                  true
               );
               var53++;
               if (var3 == null) {
                  break;
               }
            }

            if (var3 != null) {
               break;
            }
         case 2:
         case 3:
            NetEnum2 var90 = NetEnum2.field1;
            double var93 = var60[0];
            double var95 = var60[1];
            double var10003 = var60[2];
            float var10004 = (float)(this.field4.fn718() * 0.35);
            int var10006 = ((var13.equals("Fox")) ? 1 : 0);
            if (var3 != null) {
               var10006 = var10006 != 0 ? -1 : var4[1];
            }

            WorldFxRenderer.fn2(var90, var93, var95, var10003, var10004, 0.0F, UtilHelper3_2.fn2(var10006, var5 * 0.6F), true);
      }
   }
}
