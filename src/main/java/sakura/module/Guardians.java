package sakura.module;
import net.minecraft.class_310;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_2246;
import net.minecraft.class_243;
import org.joml.Quaternionf;
import sakura.core.Category;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.EventHelper4;
import sakura.event.NumberSetting;
import sakura.net.NetEnum1;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper2;
import sakura.util.UtilHelper3;
import sakura.util.UtilHelper3_2;

public class Guardians extends ModuleHelper48 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Shape", "Crystals", "Crystals", "Cubes", "Real Blocks", "Orbs", "Blades", "Runes", "Shields"));
   private final EventHelper3 field2 = this.fn1(new EventHelper3("Formation", "Ring", "Ring", "Sphere", "Helix", "Tilted", "Pairs"));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Count", 5.0, 1.0, 12.0, 1.0));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Radius", 1.3, 0.6, 4.0, 0.1));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Height", 1.0, 0.0, 2.5, 0.05));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Size", 0.35, 0.1, 1.2, 0.01));
   private final NumberSetting field7 = this.fn1(new NumberSetting("Orbit Speed", 1.0, 0.0, 5.0, 0.1, "x"));
   private final NumberSetting field8 = this.fn1(new NumberSetting("Spin Speed", 1.5, 0.0, 6.0, 0.1, "x"));
   private final NumberSetting field9 = this.fn1(new NumberSetting("Bob", 0.12, 0.0, 0.6, 0.02));
   private final EventHelper4 field10 = this.fn1(new EventHelper4("Combat"));
   private final EventHelper2 field11 = this.field10.fn8(new EventHelper2("Strike On Hit", true));
   private final EventHelper2 field12 = this.field10.fn8(new EventHelper2("Faster With Combo", true));
   private final NumberSetting field13 = this.field10.fn8(new NumberSetting("Strike Range", 5.0, 2.0, 12.0, 0.5, " b"));
   private final EventHelper4 field14 = this.fn1(new EventHelper4("Look"));
   private final EventHelper2 field15 = this.field14.fn8(new EventHelper2("Glow", true));
   private final EventHelper2 field16 = this.field14.fn8(new EventHelper2("Trails", false));
   private final EventHelper2 field17 = this.field14.fn8(new EventHelper2("Connect Lines", false));
   private final NumberSetting field18 = this.field14.fn8(new NumberSetting("Opacity", 1.0, 0.1, 1.0, 0.05));
   private final ColorSetting field19 = this.field14.fn8(new ColorSetting("Color", -4608513, true));
   private final ColorSetting field20 = this.field14.fn8(new ColorSetting("Second Color", -9447681, false));
   private double doubleVal1;
   private double doubleVal2 = -10.0;
   private class_1297 mcObj1;
   private final double[] arr1 = new double[16];
   private final double[] arr2 = new double[16];
   private final double[] arr3 = new double[16];

   public Guardians() {
      super("Guardians", "Orbiting guardians that react to combat", Category.field1, SubCategory.field23);
      this.field13.fn1(this.field11::fn705);
      this.field20.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field19.fn721();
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
   public void fn76() {
      this.doubleVal2 = -10.0;
      this.mcObj1 = null;
   }

   @Override
   public void fn3(class_1297 var1) {
      Module[] var2 = Category.fn120();
      if (this.field11.fn705()) {
         net.minecraft.class_1297 var10000 = class_310.method_1551().field_1724;
         if (var2 != null) {
            if (class_310.method_1551().field_1724 == null) {
               return;
            }

            var10000 = var1;
         }

         if (var10000.method_5858(class_310.method_1551().field_1724) < this.field13.fn718() * this.field13.fn718()) {
            this.mcObj1 = var1;
            this.doubleVal2 = UtilHelper1.fn19();
         }
      }
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      ColorSetting var52 = null;
      Module[] var3 = Category.fn120();
      if (class_310.method_1551().field_1724 != null) {
         double var6;
         class_243 var8;
         int var9;
         float var10;
         int var48;
         label197: {
            label203: {
               float var4 = Math.min(0.05F, UtilHelper1.fn18());
               float var5 = this.field12.fn705() ? 1.0F + Math.min(8, UtilHelper2.fn26()) * 0.2F : 1.0F;
               this.doubleVal1 = this.doubleVal1 + var4 * this.field7.fn718() * var5;
               var6 = UtilHelper1.fn19();
               var8 = class_310.method_1551().field_1724.method_30950(var2).method_1031(0.0, this.field5.fn718(), 0.0);
               var9 = this.field3.fn719();
               var10 = this.field18.fn718();
               class_1297 var10000 = this.mcObj1;
               if (var3 != null) {
                  if (this.mcObj1 == null) {
                     break label203;
                  }

                  var10000 = this.mcObj1;
               }

               var48 = ((var10000.method_5805()) ? 1 : 0);
               if (var3 != null) {
                  if (var48 == 0) {
                     break label203;
                  }

                  double var56;
                  var48 = (var56 = var6 - this.doubleVal2 - 0.5) == 0.0 ? 0 : (var56 < 0.0 ? -1 : 1);
               }

               if (var3 == null) {
                  break label197;
               }

               if (var48 < 0) {
                  var48 = 1;
                  break label197;
               }
            }

            var48 = 0;
         }

         int var11 = var48;
         class_243 var12 = var11 != 0 ? this.mcObj1.method_30950(var2).method_1031(0.0, this.mcObj1.method_17682() * 0.6, 0.0) : null;
         float var13 = var11 != 0 ? (float)((var6 - this.doubleVal2) / 0.5) : 0.0F;
         float var14 = var11 != 0 ? (float)Math.sin(var13 * Math.PI) : 0.0F;
         int var15 = -1;
         int var16 = 0;

         label180: {
            while (var16 < var9) {
               double var17 = this.doubleVal1 + var16 * Math.PI * 2.0 / var9;
               double var19 = this.field4.fn718();
               String var27 = this.field2.fn724();
               byte var28 = -1;
               var48 = var27.hashCode();
               if (var3 == null) {
                  break label180;
               }

               label176:
               if (var3 != null) {
                  switch (var48) {
                     case -1812114451:
                        var48 = ((var27.equals("Sphere")) ? 1 : 0);
                        if (var3 == null) {
                           break label176;
                        }

                        if (var48 == 0) {
                           break;
                        }

                        var28 = 0;
                        if (var3 != null) {
                           break;
                        }
                     case 69609566:
                        var48 = ((var27.equals("Helix")) ? 1 : 0);
                        if (var3 == null) {
                           break label176;
                        }

                        if (var48 == 0) {
                           break;
                        }

                        var28 = 1;
                        if (var3 != null) {
                           break;
                        }
                     case -1789816772:
                        var48 = ((var27.equals("Tilted")) ? 1 : 0);
                        if (var3 == null) {
                           break label176;
                        }

                        if (var48 == 0) {
                           break;
                        }

                        var28 = 2;
                        if (var3 != null) {
                           break;
                        }
                     case 76875961:
                        var48 = ((var27.equals("Pairs")) ? 1 : 0);
                        if (var3 == null) {
                           break label176;
                        }

                        if (var48 != 0) {
                           var28 = 3;
                        }
                  }

                  var48 = var28;
               }

               double var21;
               double var23;
               double var25;
               switch (var48) {
                  case 0:
                     double var29 = 1.0 - 2.0 * (var16 + 0.5) / var9;
                     double var31 = Math.sqrt(Math.max(0.0, 1.0 - var29 * var29));
                     double var33 = var17 * 1.3 + var16;
                     var21 = Math.cos(var33) * var31 * var19;
                     var25 = Math.sin(var33) * var31 * var19;
                     var23 = var29 * var19;
                     if (var3 != null) {
                        break;
                     }
                  case 1:
                     double var35 = (double)var16 / var9;
                     var21 = Math.cos(var17) * var19;
                     var25 = Math.sin(var17) * var19;
                     var23 = (var35 - 0.5) * var19 * 2.2;
                     if (var3 != null) {
                        break;
                     }
                  case 2:
                     var21 = Math.cos(var17) * var19;
                     var25 = Math.sin(var17) * var19 * 0.5;
                     var23 = Math.sin(var17) * var19 * 0.7;
                     if (var3 != null) {
                        break;
                     }
                  case 3:
                     double var37 = var16 % 2 == 0 ? 1.0 : -1.0;
                     double var39 = this.doubleVal1 + var16 / 2 * Math.PI * 2.0 / Math.max(1, var9 / 2);
                     var21 = Math.cos(var39) * var19;
                     var25 = Math.sin(var39) * var19;
                     var23 = var37 * 0.25 * var19;
                     if (var3 != null) {
                        break;
                     }
                  default:
                     var21 = Math.cos(var17) * var19;
                     var25 = Math.sin(var17) * var19;
                     var23 = Math.sin(var6 * 2.0 + var16) * this.field9.fn718();
               }

               double var41;
               double var42;
               double var43;
               label144: {
                  float var10001;
                  label143: {
                     label208: {
                        var41 = var8.field_1352 + var21;
                        var42 = var8.field_1351 + var23;
                        var43 = var8.field_1350 + var25;
                        var48 = var11;
                        if (var3 != null) {
                           label138:
                           if (var11 != 0) {
                              class_243 var51 = var12;
                              if (var3 != null) {
                                 if (var12 == null) {
                                    break label138;
                                 }

                                 var51 = var12;
                              }

                              double var44 = var51.field_1352 - var41;
                              double var46 = var12.field_1351 - var42;
                              double var47 = var12.field_1350 - var43;
                              var41 += var44 * var14 * 0.9;
                              var42 += var46 * var14 * 0.9;
                              var43 += var47 * var14 * 0.9;
                           }

                           var52 = this.field19;
                           if (var3 == null) {
                              break label208;
                           }

                           var48 = ((this.field19.fn721()) ? 1 : 0);
                        }

                        if (var48 == 0) {
                           var52 = this.field19;
                           var10001 = 0.0F;
                           if (var3 == null) {
                              break label143;
                           }

                           if (this.field19.fn50(0.0F) != this.field20.fn50(0.0F)) {
                              var48 = UtilHelper3_2.fn1(this.field19.fn50(0.0F), this.field20.fn50(0.5F), 0.5F + 0.5F * (float)Math.sin(var17));
                              break label144;
                           }
                        }

                        var52 = this.field19;
                     }

                     var10001 = (float)var16 / var9 * 0.5F;
                  }

                  var48 = var52.fn50(var10001);
               }

               int var45;
               label121: {
                  var45 = var48;
                  var48 = ((UtilHelper3.fn28()) ? 1 : 0);
                  if (var3 != null) {
                     if (var48 == 0) {
                        break label121;
                     }

                     var48 = UtilHelper3.fn4((float)var16 / var9);
                  }

                  var45 = var48;
               }

               float var34 = this.field6.fn718() * (1.0F + var14 * 0.3F);
               this.fn1(var41, var42, var43, var34, var45, var10, var6, var16);
               var48 = ((this.field17.fn705()) ? 1 : 0);
               label115:
               if (var3 != null) {
                  if (var48 != 0) {
                     var48 = var15;
                     if (var3 == null) {
                        break label115;
                     }

                     if (var15 >= 0) {
                        WorldFxRenderer.fn2(
                           this.arr1[var15], this.arr2[var15], this.arr3[var15], var41, var42, var43, 0.02F, UtilHelper3_2.fn2(var45, var10 * 0.4F)
                        );
                     }
                  }

                  this.arr1[var16] = var41;
                  this.arr2[var16] = var42;
                  this.arr3[var16] = var43;
                  var48 = var16;
               }

               var15 = var48;
               var16++;
               if (var3 == null) {
                  break;
               }
            }

            var48 = ((this.field17.fn705()) ? 1 : 0);
         }

         if (var3 != null) {
            if (var48 == 0) {
               return;
            }

            var48 = var9;
         }

         if (var48 > 2) {
            WorldFxRenderer.fn2(
               this.arr1[var9 - 1],
               this.arr2[var9 - 1],
               this.arr3[var9 - 1],
               this.arr1[0],
               this.arr2[0],
               this.arr3[0],
               0.02F,
               UtilHelper3_2.fn2(this.field19.fn50(0.0F), var10 * 0.4F)
            );
         }
      }
   }

   private void fn1(double var1, double var3, double var5, float var7, int var8, float var9, double var10, int var12) {
      int var20 = 0;
      Module[] var10000 = Category.fn120();
      int var14 = UtilHelper3_2.fn1(var8, -1, 0.5F);
      Module[] var13 = var10000;
      float var15 = (float)var10 * this.field8.fn718();
      if (this.field15.fn705()) {
         WorldFxRenderer.fn2(NetEnum2.field1, var1, var3, var5, var7 * 2.6F, 0.0F, UtilHelper3_2.fn2(var8, var9 * 0.4F), true);
      }

      Quaternionf var16;
      var16 = new Quaternionf();
      String var17 = this.field1.fn724();
      byte var18 = -1;
      var20 = (byte)((byte)(var17.hashCode()));
      label79:
      if (var13 != null) {
         switch (var20) {
            case 65458878:
               var20 = (byte)((var17.equals("Cubes")) ? 1 : 0);
               if (var13 == null) {
                  break label79;
               }

               if (var20 == 0) {
                  break;
               }

               var18 = 0;
               if (var13 != null) {
                  break;
               }
            case 649396808:
               var20 = (byte)((var17.equals("Real Blocks")) ? 1 : 0);
               if (var13 == null) {
                  break label79;
               }

               if (var20 == 0) {
                  break;
               }

               var18 = 1;
               if (var13 != null) {
                  break;
               }
            case 2466196:
               var20 = (byte)((var17.equals("Orbs")) ? 1 : 0);
               if (var13 == null) {
                  break label79;
               }

               if (var20 == 0) {
                  break;
               }

               var18 = 2;
               if (var13 != null) {
                  break;
               }
            case 1992253307:
               var20 = (byte)((var17.equals("Blades")) ? 1 : 0);
               if (var13 == null) {
                  break label79;
               }

               if (var20 == 0) {
                  break;
               }

               var18 = 3;
               if (var13 != null) {
                  break;
               }
            case 79323225:
               var20 = (byte)((var17.equals("Runes")) ? 1 : 0);
               if (var13 == null) {
                  break label79;
               }

               if (var20 == 0) {
                  break;
               }

               var18 = 4;
               if (var13 != null) {
                  break;
               }
            case -569088502:
               var20 = (byte)((var17.equals("Shields")) ? 1 : 0);
               if (var13 == null) {
                  break label79;
               }

               if (var20 != 0) {
                  var18 = 5;
               }
         }

         var20 = var18;
      }

      switch (var20) {
         case 0:
            var16.rotateY(var15 + var12).rotateX(var15 * 0.6F);
            WorldFxRenderer.fn1(
               NetEnum1.OCTAHEDRON,
               var1,
               var3,
               var5,
               var7 * 1.3F,
               var16,
               UtilHelper3_2.fn2(var8, var9 * 0.35F),
               UtilHelper3_2.fn2(var14, var9),
               Math.max(0.02F, var7 * 0.1F)
            );
            if (var13 != null) {
               break;
            }
         case 1:
            var16.rotateY(var15 + var12).rotateX(var15 * 0.5F);
            WorldFxRenderer.fn1(class_2246.field_27159.method_9564(), var1, var3, var5, var7 * 1.2F, var16, 15728880);
            if (var13 != null) {
               break;
            }
         case 2:
            WorldFxRenderer.fn2(NetEnum2.field2, var1, var3, var5, var7 * 1.3F, 0.0F, UtilHelper3_2.fn2(var14, var9), true);
            if (var13 != null) {
               break;
            }
         case 3:
            var16.rotateY(var15 * 2.0F + var12);
            WorldFxRenderer.fn1(
               NetEnum1.CUBE,
               var1,
               var3,
               var5,
               var7 * 1.6F,
               var16,
               UtilHelper3_2.fn2(var8, var9 * 0.3F),
               UtilHelper3_2.fn2(var14, var9),
               Math.max(0.02F, var7 * 0.08F)
            );
            if (var13 != null) {
               break;
            }
         case 4:
            NetEnum2[] var19 = new NetEnum2[]{NetEnum2.field3, NetEnum2.field14, NetEnum2.field6, NetEnum2.field5, NetEnum2.field12};
            WorldFxRenderer.fn2(var19[var12 % var19.length], var1, var3, var5, var7 * 1.6F, var15 * 0.4F, UtilHelper3_2.fn2(var14, var9), true);
            if (var13 != null) {
               break;
            }
         case 5:
            WorldFxRenderer.fn2(NetEnum2.field10, var1, var3, var5, var7 * 2.0F, var15 * 0.3F, UtilHelper3_2.fn2(var8, var9 * 0.8F), true);
            WorldFxRenderer.fn2(NetEnum2.field2, var1, var3, var5, var7 * 0.5F, 0.0F, UtilHelper3_2.fn2(var14, var9), true);
            if (var13 != null) {
               break;
            }
         default:
            var16.rotateY(var15 + var12 * 0.7F).rotateZ(0.4F);
            WorldFxRenderer.fn1(
               NetEnum1.CUBE,
               var1,
               var3,
               var5,
               var7 * 1.4F,
               var16,
               UtilHelper3_2.fn2(var8, var9 * 0.4F),
               UtilHelper3_2.fn2(var14, var9),
               Math.max(0.02F, var7 * 0.09F)
            );
      }
   }
}
