package sakura.module;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_310;
import sakura.core.Category;
import sakura.core.CoreHelper15;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper2;
import sakura.util.UtilHelper3_2;

public class BodyAura extends ModuleHelper34 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Mode", "Orbit", "Orbit", "Helix", "Rings", "Flames", "Electric", "Galaxy"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Intensity", 1.0, 0.2, 3.0, 0.1, "x"));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Speed", 1.0, 0.1, 4.0, 0.1, "x"));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Size", 1.0, 0.3, 3.0, 0.05, "x"));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Radius", 0.8, 0.3, 2.0, 0.05));
   private final EventHelper3 field6 = this.fn1(new EventHelper3("Show", "Always", "Always", "Moving", "Standing", "Combat"));
   private final EventHelper2 field7 = this.fn1(new EventHelper2("Combo Boost", true));
   private final EventHelper2 field8 = this.fn1(new EventHelper2("Other Players", false));
   private final EventHelper2 field9 = this.fn1(new EventHelper2("Show In First Person", false));
   private final ColorSetting field10 = this.fn1(new ColorSetting("Color", -4608513, true));
   private final ColorSetting field11 = this.fn1(new ColorSetting("Second Color", -9447681, false));
   private final List<CoreHelper15> list1 = new ArrayList<>();
   private final Random field12 = new Random();
   private double doubleVal1;
   private final List<double[]> list2 = new ArrayList<>();

   public BodyAura() {
      super("Body Aura", "Character auras with orbits, helices, flames, lightning and galaxies", Category.field1, SubCategory.field25);
   }

   @Override
   public String fn84() {
      return this.field1.fn724();
   }

   @Override
   public void fn76() {
      this.list1.clear();
      this.list2.clear();
   }

   private boolean fn3(class_1657 var1) {
      Module[] var2;
      double var3;
      int var7;
      var3 = Math.hypot(var1.method_18798().field_1352, var1.method_18798().field_1350);
      Module[] var10000 = Category.fn120();
      String var5 = this.field6.fn724();
      var2 = var10000;
      byte var6 = -1;
      var7 = var5.hashCode();
      label76:
      if (var2 != null) {
         switch (var7) {
            case -1984392082:
               var7 = ((var5.equals("Moving")) ? 1 : 0);
               if (var2 == null) {
                  break label76;
               }

               if (var7 == 0) {
                  break;
               }

               var6 = 0;
               if (var2 != null) {
                  break;
               }
            case 1377280108:
               var7 = ((var5.equals("Standing")) ? 1 : 0);
               if (var2 == null) {
                  break label76;
               }

               if (var7 == 0) {
                  break;
               }

               var6 = 1;
               if (var2 != null) {
                  break;
               }
            case 2024008468:
               var7 = ((var5.equals("Combat")) ? 1 : 0);
               if (var2 == null) {
                  break label76;
               }

               if (var7 != 0) {
                  var6 = 2;
               }
         }

         var7 = var6;
      }

      if (var2 != null) {
         switch (var7) {
            case 0:
               double var9;
               var7 = (var9 = var3 - 0.03) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
               break;
            case 1:
               double var10;
               var7 = (var10 = var3 - 0.03) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
               if (var2 != null) {
                  var7 = var7 <= 0 ? 1 : 0;
               }

               return (var7 != 0);
            case 2:
               Object var8 = var1;
               if (var2 != null) {
                  if (var1 != mcObj1.field_1724) {
                     return false;
                  }

                  if (var2 == null) {
                     return false;
                  }

                  var8 = UtilHelper2.fn1(false, 4000L, false);
               }

               if (var8 != null) {
                  return true;
               }

               return false;
            default:
               return true;
         }
      }

      if (var2 != null) {
         var7 = var7 > 0 ? 1 : 0;
      }

      return (var7 != 0);
   }

   private int fn19(float var1) {
      return UtilHelper3_2.fn1(this.field10.fn50(var1), this.field11.fn50(var1 + 0.5F), 0.5F + 0.5F * (float)Math.sin(var1 * Math.PI * 2.0));
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      BodyAura var9 = null;
      boolean var8 = false;
      Module[] var3 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var3 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      if (var10000.field_1687 != null) {
         label114: {
            label108: {
               label109: {
                  float var4 = this.field7.fn705() ? 1.0F + Math.min(8, UtilHelper2.fn26()) * 0.18F : 1.0F;
                  var8 = this.field9.fn705();
                  if (var3 != null) {
                     if (!var8) {
                        var8 = mcObj1.field_1690.method_31044().method_31034();
                        if (var3 == null) {
                           break label108;
                        }

                        if (var8) {
                           break label109;
                        }
                     }

                     var8 = this.fn3(mcObj1.field_1724);
                  }

                  if (var3 == null) {
                     break label108;
                  }

                  if (var8) {
                     this.fn1(mcObj1.field_1724, var2, var4, 0.0F);
                  }
               }

               var9 = this;
               if (var3 == null) {
                  break label114;
               }

               var8 = this.field8.fn705();
            }

            if (var8) {
               int var5 = 0;

               for (class_1657 var7 : mcObj1.field_1687.method_18456()) {
                  if (var3 == null) {
                     return;
                  }

                  label112: {
                     class_1657 var10 = var7;
                     if (var3 != null) {
                        if (var7 == mcObj1.field_1724) {
                           break label112;
                        }

                        var10 = var7;
                     }

                     int var11 = ((var10.method_5767()) ? 1 : 0);
                     if (var3 != null) {
                        if (var11 != 0) {
                           break label112;
                        }

                        double var12;
                        var11 = (var12 = var7.method_5858(mcObj1.field_1724) - 1600.0) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
                     }

                     if (var3 != null) {
                        if (var11 > 0) {
                           break label112;
                        }

                        var11 = ((this.fn3(var7)) ? 1 : 0);
                     }

                     if (var3 != null) {
                        if (var11 == 0) {
                           break label112;
                        }

                        this.fn1(var7, var2, 1.0F, (var5 + 1) * 0.31F);
                        var11 = ++var5;
                     }

                     if (var11 >= 8 && var3 != null) {
                        break;
                     }
                  }

                  if (var3 == null) {
                     break;
                  }
               }
            }

            var9 = this;
         }

         var9.fn74();
      }
   }

   private void fn1(class_1657 var1, float var2, float var3, float var4) {
      List<double[]> var78 = null;
      Module[] var5;
      class_243 var6;
      float var7;
      float var8;
      float var9;
      float var10;
      float var11;
      byte var12;
      int var76;
      var6 = var1.method_30950(var2);
      Module[] var10000 = Category.fn120();
      var7 = var1.method_17682();
      var5 = var10000;
      var8 = UtilHelper1.fn20() * this.field3.fn718() + var4 * 10.0F;
      var9 = this.field4.fn718();
      var10 = this.field5.fn718();
      var11 = this.field2.fn718() * var3;
      var12 = (byte)((Performance.fn81()) ? 1 : 0);
      String var13 = this.field1.fn724();
      byte var14 = -1;
      var76 = var13.hashCode();
      label272:
      if (var5 != null) {
         switch (var76) {
            case 69609566:
               var76 = ((var13.equals("Helix")) ? 1 : 0);
               if (var5 == null) {
                  break label272;
               }

               if (var76 == 0) {
                  break;
               }

               var14 = 0;
               if (var5 != null) {
                  break;
               }
            case 78965795:
               var76 = ((var13.equals("Rings")) ? 1 : 0);
               if (var5 == null) {
                  break label272;
               }

               if (var76 == 0) {
                  break;
               }

               var14 = 1;
               if (var5 != null) {
                  break;
               }
            case 2106778560:
               var76 = ((var13.equals("Flames")) ? 1 : 0);
               if (var5 == null) {
                  break label272;
               }

               if (var76 == 0) {
                  break;
               }

               var14 = 2;
               if (var5 != null) {
                  break;
               }
            case 47520061:
               var76 = ((var13.equals("Electric")) ? 1 : 0);
               if (var5 == null) {
                  break label272;
               }

               if (var76 == 0) {
                  break;
               }

               var14 = 3;
               if (var5 != null) {
                  break;
               }
            case 2125565744:
               var76 = ((var13.equals("Galaxy")) ? 1 : 0);
               if (var5 == null) {
                  break label272;
               }

               if (var76 != 0) {
                  var14 = 4;
               }
         }

         var76 = var14;
      }

      if (var5 != null) {
         label280: {
            label281: {
               label282: {
                  switch (var76) {
                     case 0:
                        int var15 = Math.round(22.0F * Math.min(2.0F, var11));
                        int var16 = 0;

                        while (var16 < 2) {
                           double[] var17 = new double[var15];
                           double[] var18 = new double[var15];
                           double[] var19 = new double[var15];
                           float[] var20 = new float[var15];
                           int[] var21 = new int[var15];
                           if (var5 == null) {
                              return;
                           }

                           int var22 = 0;

                           label213: {
                              while (var22 < var15) {
                                 float var23 = (float)var22 / (var15 - 1);
                                 double var24 = var8 * 3.0F + var23 * 9.0F + var16 * Math.PI;
                                 var17[var22] = var6.field_1352 + Math.cos(var24) * var10 * 0.75;
                                 var18[var22] = var6.field_1351 + var23 * var7 * 1.1;
                                 var19[var22] = var6.field_1350 + Math.sin(var24) * var10 * 0.75;
                                 var20[var22] = 0.12F * var9;
                                 var21[var22] = UtilHelper3_2.fn2(this.fn19(var23 + var16 * 0.5F), 0.85F * (float)Math.sin(var23 * Math.PI));
                                 var22++;
                                 if (var5 == null) {
                                    break label213;
                                 }

                                 if (var5 == null) {
                                    break;
                                 }
                              }

                              WorldFxRenderer.fn1(var17, var18, var19, var15, var20, var21, NetEnum2.field2);
                           }

                           label217:
                           if (var5 != null) {
                              if (var12 != 0) {
                                 byte var62 = 0;

                                 while (var62 < var15) {
                                    WorldFxRenderer.fn2(
                                       NetEnum2.field1,
                                       var17[var62],
                                       var18[var62],
                                       var19[var62],
                                       0.35F * var9,
                                       0.0F,
                                       UtilHelper3_2.fn2(var21[var62], 0.4F),
                                       true
                                    );
                                    var62 = (byte)(var62 + 3);
                                    if (var5 == null) {
                                       break label217;
                                    }

                                    if (var5 == null) {
                                       break;
                                    }
                                 }
                              }

                              var16++;
                           }

                           if (var5 == null) {
                              break;
                           }
                        }

                        if (var5 != null) {
                           return;
                        }
                     case 1:
                        int var45 = Math.max(1, Math.round(3.0F * var11));
                        int var46 = 0;

                        while (var46 < var45) {
                           float var48 = (float)((var8 * 0.45 + (double)var46 / var45) % 1.0);
                           float var51 = (float)Math.sin(var48 * Math.PI);
                           float var53 = var10 * (0.8F + 0.25F * (float)Math.sin(var48 * Math.PI));
                           int var58 = this.fn19(var48);
                           double var63 = var6.field_1351 + var48 * var7 * 1.15;
                           WorldFxRenderer.fn1(
                              var6.field_1352, var63, var6.field_1350, var53, 0.35F * var9, UtilHelper3_2.fn2(var58, var51 * 0.55F), NetEnum2.field1, var8
                           );
                           WorldFxRenderer.fn1(
                              var6.field_1352,
                              var63 + 0.001,
                              var6.field_1350,
                              var53,
                              0.1F * var9,
                              UtilHelper3_2.fn2(UtilHelper3_2.fn1(var58, -1, 0.5F), var51),
                              NetEnum2.field2,
                              var8
                           );
                           var46++;
                           if (var5 == null) {
                              return;
                           }

                           if (var5 == null) {
                              break;
                           }
                        }

                        if (var5 != null) {
                           return;
                        }
                     case 2:
                        break;
                     case 3:
                        break label282;
                     case 4:
                        break label281;
                     default:
                        break label280;
                  }

                  int var47 = Math.round(var11 * 6.0F);
                  int var49 = 0;

                  while (var49 < var47) {
                     if (var5 == null) {
                        return;
                     }

                     if (!(this.field12.nextFloat() > 0.6F)) {
                        CoreHelper15 var52 = new CoreHelper15();
                        double var54 = this.field12.nextDouble() * Math.PI * 2.0;
                        double var64 = var10 * (0.3 + this.field12.nextDouble() * 0.5);
                        var52.doubleVal1 = var6.field_1352 + Math.cos(var54) * var64;
                        var52.doubleVal2 = var6.field_1351 + this.field12.nextDouble() * 0.2;
                        var52.doubleVal3 = var6.field_1350 + Math.sin(var54) * var64;
                        var52.doubleVal4 = -Math.cos(var54) * 0.2;
                        var52.doubleVal6 = -Math.sin(var54) * 0.2;
                        var52.doubleVal5 = 1.6 + this.field12.nextDouble() * 1.6 * this.field3.fn718();
                        var52.floatVal2 = 0.5F + this.field12.nextFloat() * 0.5F;
                        var52.floatVal3 = (0.5F + this.field12.nextFloat() * 0.45F) * var9;
                        var52.floatVal6 = this.field12.nextFloat();
                        this.list1.add(var52);
                     }

                     var49++;
                     if (var5 == null) {
                        break;
                     }
                  }

                  if (var5 != null) {
                     return;
                  }
               }

               label180: {
                  label290: {
                     double var50 = UtilHelper1.fn19();
                     double var81;
                     var76 = (var81 = var50 - this.doubleVal1 - 0.06) == 0.0 ? 0 : (var81 < 0.0 ? -1 : 1);
                     if (var5 != null) {
                        if (var76 <= 0) {
                           var78 = this.list2;
                           if (var5 == null) {
                              break label180;
                           }

                           if (!this.list2.isEmpty()) {
                              break label290;
                           }
                        }

                        this.doubleVal1 = var50;
                        this.list2.clear();
                        var76 = Math.max(1, Math.round(7.0F * var11));
                     }

                     int var55 = var76;
                     int var59 = 0;

                     while (var59 < var55) {
                        double var65 = this.field12.nextDouble() * Math.PI * 2.0;
                        double var67 = this.field12.nextDouble() * var7;
                        double var26 = var65 + (this.field12.nextDouble() - 0.5) * 1.6;
                        double var28 = var67 + (this.field12.nextDouble() - 0.5) * 0.9;
                        double var30 = var10 * (0.55 + this.field12.nextDouble() * 0.3);
                        this.list2
                           .add(
                              new double[]{
                                 Math.cos(var65) * var30,
                                 var67,
                                 Math.sin(var65) * var30,
                                 Math.cos(var26) * var30,
                                 var28,
                                 Math.sin(var26) * var30,
                                 this.field12.nextDouble()
                              }
                           );
                        var59++;
                        if (var5 == null) {
                           return;
                        }

                        if (var5 == null) {
                           break;
                        }
                     }
                  }

                  var78 = this.list2;
               }

               for (double[] var60 : var78) {
                  fn1(
                     var6.field_1352 + var60[0],
                     var6.field_1351 + var60[1],
                     var6.field_1350 + var60[2],
                     var6.field_1352 + var60[3],
                     var6.field_1351 + var60[4],
                     var6.field_1350 + var60[5],
                     this.fn19((float)var60[6]),
                     var9,
                     (var12 != 0)
                  );
                  if (var5 == null) {
                     return;
                  }

                  if (var5 == null) {
                     break;
                  }
               }

               if (var5 != null) {
                  return;
               }
            }

            int var57;
            double var61;
            label154: {
               var57 = Math.round(60.0F * Math.min(2.5F, var11));
               var61 = var6.field_1351 + var7 * 0.5;
               if (var5 != null) {
                  if (var12 == 0) {
                     break label154;
                  }

                  WorldFxRenderer.fn2(
                     NetEnum2.field1, var6.field_1352, var61, var6.field_1350, 1.2F * var9, 0.0F, UtilHelper3_2.fn2(this.fn19(0.0F), 0.35F), true
                  );
                  WorldFxRenderer.fn1(
                     var6.field_1352,
                     var61,
                     var6.field_1350,
                     var10 * 0.9F,
                     var10 * 0.9F,
                     UtilHelper3_2.fn2(this.fn19(0.3F), 0.22F),
                     NetEnum2.field1,
                     var8 * 0.3F
                  );
               }

               WorldFxRenderer.fn1(
                  var6.field_1352,
                  var61 + 0.001,
                  var6.field_1350,
                  var10 * 1.05F,
                  0.05F * var9,
                  UtilHelper3_2.fn2(this.fn19(0.6F), 0.5F),
                  NetEnum2.field2,
                  var8 * 0.3F
               );
            }

            Random var66 = new Random(1234L);
            int var68 = 0;

            while (var68 < var57) {
               double var25 = var10 * (0.45 + var66.nextDouble() * 0.9);
               double var27 = 1.6 / Math.sqrt(var25);
               double var29 = var66.nextDouble() * Math.PI * 2.0 + var8 * var27;
               double var31 = Math.sin(var29) * var25 * 0.18;
               float var33 = (float)((var25 / var10 - 0.45) / 0.9);
               int var34 = this.fn19(var33);
               if (var5 == null) {
                  return;
               }

               NetEnum2 var79 = var68 % 7 == 0 ? NetEnum2.field12 : NetEnum2.field2;
               double var10001 = var6.field_1352 + Math.cos(var29) * var25;
               double var10002 = var61 + var31 + (var66.nextDouble() - 0.5) * 0.06;
               double var10003 = var6.field_1350 + Math.sin(var29) * var25;
               float var10004 = 0.1F + var66.nextFloat() * 0.09F;
               float var10005 = var9;
               if (var5 != null) {
                  var10004 *= var9;
                  var10005 = var68 % 7 == 0 ? 2.0F : 1.0F;
               }

               WorldFxRenderer.fn2(
                  var79, var10001, var10002, var10003, var10004 * var10005, (float)var29, UtilHelper3_2.fn2(UtilHelper3_2.fn1(var34, -1, 0.3F), 0.9F), true
               );
               var68++;
               if (var5 == null) {
                  break;
               }
            }

            if (var5 != null) {
               return;
            }
         }

         var76 = Math.max(2, Math.round(6.0F * var11));
      }

      int var69 = var76;
      int var70 = 0;

      while (var70 < var69) {
         float var71 = (float)var70 / var69;
         double var72 = var8 * 2.0F + var71 * Math.PI * 2.0;
         double var73 = var6.field_1351 + var7 * (0.15 + 0.7 * (var70 * 0.37 % 1.0)) + Math.sin(var8 * 1.5 + var70) * 0.08;
         double var74 = var6.field_1352 + Math.cos(var72) * var10;
         double var75 = var6.field_1350 + Math.sin(var72) * var10;
         int var35 = this.fn19(var71);
         byte var80 = var12;
         if (var5 != null) {
            if (var12 != 0) {
               WorldFxRenderer.fn2(NetEnum2.field1, var74, var73, var75, 0.45F * var9, 0.0F, UtilHelper3_2.fn2(var35, 0.45F), true);
            }

            WorldFxRenderer.fn2(NetEnum2.field2, var74, var73, var75, 0.16F * var9, 0.0F, UtilHelper3_2.fn1(var35, -1, 0.5F), true);
            var80 = 6;
         }

         byte var36 = var80;
         double[] var37 = new double[var36];
         double[] var38 = new double[var36];
         double[] var39 = new double[var36];
         float[] var40 = new float[var36];
         int[] var41 = new int[var36];
         int var42 = 0;

         label121: {
            while (var42 < var36) {
               double var43 = var72 - var42 * 0.09;
               var37[var42] = var6.field_1352 + Math.cos(var43) * var10;
               var38[var42] = var73;
               var39[var42] = var6.field_1350 + Math.sin(var43) * var10;
               var40[var42] = 0.1F * var9 * (1.0F - (float)var42 / var36);
               var41[var42] = UtilHelper3_2.fn2(var35, 0.6F * (1.0F - (float)var42 / var36));
               var42++;
               if (var5 == null) {
                  break label121;
               }

               if (var5 == null) {
                  break;
               }
            }

            WorldFxRenderer.fn1(var37, var38, var39, var36, var40, var41, NetEnum2.field1);
            var70++;
         }

         if (var5 == null) {
            break;
         }
      }
   }

   public static void fn1(double var0, double var2, double var4, double var6, double var8, double var10, int var12, float var13, boolean var14) {
      int var34 = 0;
      byte var16 = 4;
      int var17 = (1 << var16) + 1;
      double[] var18 = new double[var17];
      Module[] var10000 = Category.fn120();
      double[] var19 = new double[var17];
      double[] var20 = new double[var17];
      var18[0] = var0;
      var19[0] = var2;
      var20[0] = var4;
      var18[var17 - 1] = var6;
      var19[var17 - 1] = var8;
      var20[var17 - 1] = var10;
      Random var21 = new Random();
      Module[] var15 = var10000;
      double var22 = Math.sqrt((var6 - var0) * (var6 - var0) + (var8 - var2) * (var8 - var2) + (var10 - var4) * (var10 - var4));
      int var24 = var17 - 1;

      while (true) {
         if (var24 > 1) {
            double var25 = var22 * 0.18 * var24 / (var17 - 1);
            var34 = var24 / 2;
            if (var15 == null) {
               break;
            }

            int var27 = var34;

            label45: {
               while (var27 < var17 - 1) {
                  int var28 = var27 - var24 / 2;
                  int var29 = var27 + var24 / 2;
                  var18[var27] = (var18[var28] + var18[var29]) / 2.0 + (var21.nextDouble() - 0.5) * var25 * 2.0;
                  var19[var27] = (var19[var28] + var19[var29]) / 2.0 + (var21.nextDouble() - 0.5) * var25 * 2.0;
                  var20[var27] = (var20[var28] + var20[var29]) / 2.0 + (var21.nextDouble() - 0.5) * var25 * 2.0;
                  var27 += var24;
                  if (var15 == null) {
                     break label45;
                  }

                  if (var15 == null) {
                     break;
                  }
               }

               var24 /= 2;
            }

            if (var15 != null) {
               continue;
            }
         }

         var34 = var17;
         break;
      }

      float[] var30 = new float[var34];
      float[] var31 = new float[var17];
      int[] var26 = new int[var17];
      int[] var32 = new int[var17];
      int var33 = 0;

      while (true) {
         if (var33 < var17) {
            var30[var33] = 0.24F * var13;
            var31[var33] = 0.055F * var13;
            var26[var33] = UtilHelper3_2.fn2(var12, 0.55F);
            var32[var33] = UtilHelper3_2.fn1(var12, -1, 0.75F);
            var33++;
            if (var15 == null) {
               break;
            }

            if (var15 != null) {
               continue;
            }
         }

         if (var14) {
            WorldFxRenderer.fn1(var18, var19, var20, var17, var30, var26, NetEnum2.field1);
         }

         WorldFxRenderer.fn1(var18, var19, var20, var17, var31, var32, NetEnum2.field2);
         break;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void fn74() {
      float var10 = 0.0F;
      Module[] var10000 = Category.fn120();
      float var2 = UtilHelper1.fn18();
      Module[] var1 = var10000;
      Iterator var3 = this.list1.iterator();

      while (true) {
         label40:
         if (var3.hasNext()) {
            label46: {
               CoreHelper15 var4 = (CoreHelper15)var3.next();
               CoreHelper15 var9 = var4;
               if (var1 != null) {
                  var10 = ((var4.fn1(var2, -1.5F, false)) ? 1.0F : 0.0F);
                  if (var1 == null) {
                     break label40;
                  }

                  if (var10 == 0) {
                     var3.remove();
                     if (var1 != null) {
                        if (var1 != null) {
                           continue;
                        }
                        break label46;
                     }

                     var9 = var4;
                  } else {
                     var9 = var4;
                  }
               }

               float var5 = var9.floatVal1 / var4.floatVal2;
               float var6 = (1.0F - var5) * Math.min(1.0F, var5 * 6.0F);
               int var7 = UtilHelper3_2.fn1(this.field11.fn50(var4.floatVal6), this.field10.fn50(var4.floatVal6), var5);
               float var8 = var4.floatVal3 * (1.0F - var5 * 0.6F);
               WorldFxRenderer.fn2(NetEnum2.field1, var4.doubleVal1, var4.doubleVal2, var4.doubleVal3, var8, 0.0F, UtilHelper3_2.fn2(var7, var6 * 0.8F), true);
               WorldFxRenderer.fn2(
                  NetEnum2.field2,
                  var4.doubleVal1,
                  var4.doubleVal2,
                  var4.doubleVal3,
                  var8 * 0.35F,
                  0.0F,
                  UtilHelper3_2.fn2(UtilHelper3_2.fn1(var7, -1, 0.6F), var6),
                  true
               );
               if (var1 != null) {
                  continue;
               }
            }

            var10 = this.list1.size();
         } else {
            var10 = this.list1.size();
         }

         while (var10 > Math.min(500, Performance.fn118())) {
            this.list1.remove(0);
            if (var1 == null) {
               return;
            }

            var10 = this.list1.size();
         }

         return;
      }
   }
}
