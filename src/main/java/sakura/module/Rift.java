package sakura.module;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_243;
import net.minecraft.class_746;
import sakura.core.Category;
import sakura.core.CoreHelper104;
import sakura.core.CoreHelper61;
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

public class Rift extends ModuleHelper21 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Style", "Portal", "Portal", "Vortex", "Crack", "Star Gate", "Tear"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Count", 4.0, 1.0, 12.0, 1.0));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Size", 1.6, 0.5, 5.0, 0.1));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Spawn Range", 20.0, 8.0, 60.0, 2.0, " b"));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Min Height", 2.0, -4.0, 20.0, 1.0, " b"));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Max Height", 10.0, 0.0, 40.0, 1.0, " b"));
   private final NumberSetting field7 = this.fn1(new NumberSetting("Spin", 1.0, 0.0, 4.0, 0.1, "x"));
   private final NumberSetting field8 = this.fn1(new NumberSetting("Drift", 0.3, 0.0, 2.0, 0.05));
   private final EventHelper2 field9 = this.fn1(new EventHelper2("Particles", true));
   private final EventHelper2 field10 = this.fn1(new EventHelper2("Glow", true));
   private final EventHelper3 field11 = this.fn1(new EventHelper3("Colors", "Void", "Void", "Theme", "Ender", "Fire", "Custom"));
   private final ColorSetting field12 = this.fn1(new ColorSetting("Color", -5215233, false));
   private final ColorSetting field13 = this.fn1(new ColorSetting("Core Color", -14020785, false));
   private final List<CoreHelper61> list1 = new ArrayList<>();
   private final List<CoreHelper104> list2 = new ArrayList<>();
   private final Random field14 = new Random();

   public Rift() {
      super("Rift", "Dimensional rifts floating in the air", Category.field2, SubCategory.field25);
      this.field12.fn1(() -> this.field11.fn98("Custom"));
      this.field13.fn1(() -> this.field11.fn98("Custom"));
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

   private int[] fn85() {
      Module[] var1 = Category.fn120();
      int var10000 = ((UtilHelper3.fn28()) ? 1 : 0);
      if (var1 != null) {
         if (var10000 == 0) {
            String var2 = this.field11.fn724();
            byte var3 = -1;
            var10000 = var2.hashCode();
            label60:
            if (var1 != null) {
               switch (var10000) {
                  case 80774569:
                     var10000 = ((var2.equals("Theme")) ? 1 : 0);
                     if (var1 == null) {
                        break label60;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var3 = 0;
                     if (var1 != null) {
                        break;
                     }
                  case 67099304:
                     var10000 = ((var2.equals("Ender")) ? 1 : 0);
                     if (var1 == null) {
                        break label60;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var3 = 1;
                     if (var1 != null) {
                        break;
                     }
                  case 2189910:
                     var10000 = ((var2.equals("Fire")) ? 1 : 0);
                     if (var1 == null) {
                        break label60;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var3 = 2;
                     if (var1 != null) {
                        break;
                     }
                  case 2029746065:
                     var10000 = ((var2.equals("Custom")) ? 1 : 0);
                     if (var1 == null) {
                        break label60;
                     }

                     if (var10000 != 0) {
                        var3 = 3;
                     }
               }

               var10000 = var3;
            }

            if (var1 != null) {
               switch (var10000) {
                  case 0:
                     return new int[]{SakuraBootstrap.fn625().fn648(), UtilHelper3_2.fn4(SakuraBootstrap.fn625().fn649(), 0.6F)};
                  case 1:
                     return new int[]{-12714040, -15848924};
                  case 2:
                     return new int[]{-20422, -10873856};
                  case 3:
                     return new int[]{this.field12.fn722(), this.field13.fn722()};
                  default:
                     var10000 = 2;
               }
            }

            int[] var6 = new int[var10000];
            var6[0] = -5215233;
            var6[1] = -14020785;
            return var6;
         }

         var10000 = 2;
      }

      int[] var4 = new int[var10000];
      var4[0] = UtilHelper3.fn4(0.0F);
      var4[1] = UtilHelper3.fn4(0.5F);
      return var4;
   }

   private CoreHelper61 fn6(class_243 var1) {
      CoreHelper61 var3 = new CoreHelper61();
      Module[] var10000 = Category.fn120();
      double var4 = this.field14.nextDouble() * Math.PI * 2.0;
      double var6 = this.field4.fn718() * (0.4 + this.field14.nextDouble() * 0.6);
      double var8 = var1.field_1351 + this.field5.fn718() + this.field14.nextDouble() * Math.max(0.1, (double)(this.field6.fn718() - this.field5.fn718()));
      var3.mcObj1 = new class_243(var1.field_1352 + Math.cos(var4) * var6, var8, var1.field_1350 + Math.sin(var4) * var6);
      double var10 = this.field14.nextDouble() * Math.PI * 2.0;
      Module[] var2 = var10000;
      var3.mcObj2 = new class_243(Math.cos(var10), (this.field14.nextDouble() - 0.5) * 0.3, Math.sin(var10)).method_1021(this.field8.fn718() * 0.3);
      CoreHelper61 var12 = var3;
      float var10001 = this.field14.nextFloat() * 6.28F;
      if (var2 != null) {
         var3.floatVal1 = var10001;
         var12 = var3;
         var10001 = this.field14.nextBoolean() ? 1.0F : -1.0F;
      }

      var12.floatVal2 = var10001;
      var3.intVal1 = this.field14.nextInt(3);
      var3.doubleVal1 = UtilHelper1.fn19();
      return var3;
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      Module[] var3 = Category.fn120();
      class_746 var10000 = mcObj1.field_1724;
      if (var3 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1.field_1724;
      }

      class_243 var4 = var10000.method_30950(var2);
      float var5 = Math.min(0.05F, UtilHelper1.fn18());
      int var6 = this.field2.fn719();

      label68:
      while (true) {
         if (this.list1.size() < var6) {
            this.list1.add(this.fn6(var4));
            if (var3 == null) {
               break;
            }

            if (var3 != null) {
               continue;
            }
         }

         while (true) {
            if (this.list1.size() <= var6) {
               break label68;
            }

            this.list1.remove(this.list1.size() - 1);
            if (var3 == null) {
               return;
            }

            if (var3 == null) {
               break label68;
            }
         }
      }

      float var7 = UtilHelper1.fn20();
      int[] var8 = this.fn85();
      double var9 = this.field4.fn718() * 1.8;

      for (CoreHelper61 var12 : this.list1) {
         var12.mcObj1 = var12.mcObj1.method_1019(var12.mcObj2.method_1021(var5));
         var12.floatVal1 = var12.floatVal1 + var5 * this.field7.fn718() * var12.floatVal2;
         double var13 = var12.mcObj1.method_1022(var4);
         if (var3 == null) {
            return;
         }

         if (var13 > var9) {
            CoreHelper61 var15 = this.fn6(var4);
            var12.mcObj1 = var15.mcObj1;
            var12.mcObj2 = var15.mcObj2;
            var12.field1.fn6(0.0F);
            var12.doubleVal1 = UtilHelper1.fn19();
         }

         float var19 = var12.field1.fn5(1.0F);
         this.fn1(var12, var19, var7, var8, var5, var4);
         if (var3 == null) {
            break;
         }
      }

      float var16 = UtilHelper1.fn18();
      Iterator var17 = this.list2.iterator();

      while (var17.hasNext()) {
         label39: {
            CoreHelper104 var18 = (CoreHelper104)var17.next();
            int var20 = ((var18.fn1(var16, 0.0F, false)) ? 1 : 0);
            if (var3 != null) {
               if (var20 == 0) {
                  var17.remove();
                  if (var3 != null) {
                     break label39;
                  }
               }

               var20 = UtilHelper3_2.fn2(UtilHelper3_2.fn1(var8[0], -1, 0.4F), var18.fn345());
            }

            int var14 = var20;
            WorldFxRenderer.fn2(NetEnum2.field12, var18.doubleVal1, var18.doubleVal2, var18.doubleVal3, var18.floatVal3, var18.floatVal4, var14, true);
         }

         if (var3 == null) {
            break;
         }
      }
   }

   private void fn1(double var1, double var3, double var5, double var7, double var9, float var11, int var12, int var13, float var14, float var15) {
      Module[] var10000 = Category.fn120();
      byte var17 = 28;
      Module[] var16 = var10000;
      int var18 = UtilHelper3_2.fn2(var12, var14 * var15);
      int var19 = UtilHelper3_2.fn2(var13, 0.5F * var15);
      int var20 = 0;

      while (var20 < var17) {
         double var21 = var20 * Math.PI * 2.0 / var17;
         double var23 = (var20 + 1) * Math.PI * 2.0 / var17;
         double var25 = var7 * Math.cos(var21) * var11;
         double var27 = Math.sin(var21) * var11;
         double var29 = var9 * Math.cos(var21) * var11;
         double var31 = var7 * Math.cos(var23) * var11;
         double var33 = Math.sin(var23) * var11;
         double var35 = var9 * Math.cos(var23) * var11;
         WorldFxRenderer.fn1(
            var1,
            var3,
            var5,
            var18,
            var1 + var25,
            var3 + var27,
            var5 + var29,
            var19,
            var1 + var31,
            var3 + var33,
            var5 + var35,
            var19,
            var1,
            var3,
            var5,
            var18,
            true
         );
         var20++;
         if (var16 == null) {
            break;
         }
      }
   }

   private void fn1(CoreHelper61 var1, float var2, float var3, int[] var4, float var5, class_243 var6) {
      int var66 = 0;
      int var67 = 0;
      double var8 = var1.mcObj1.field_1352;
      double var10 = var1.mcObj1.field_1351;
      double var12 = var1.mcObj1.field_1350;
      float var14 = this.field3.fn718() * var2;
      Module[] var10000 = Category.fn120();
      class_243 var15 = WorldFxRenderer.fn657();
      double var16 = var8 - var15.field_1352;
      double var18 = var12 - var15.field_1350;
      double var20 = Math.max(1.0E-6, Math.hypot(var16, var18));
      double var22 = -var18 / var20;
      double var24 = var16 / var20;
      int var26 = var4[0];
      int var27 = var4[1];
      int var28 = UtilHelper3_2.fn1(var26, -1, 0.5F);
      String var29 = this.field1.fn724();
      Module[] var7 = var10000;
      if (this.field10.fn705()) {
         WorldFxRenderer.fn2(NetEnum2.field1, var8, var10, var12, var14 * 3.2F, 0.0F, UtilHelper3_2.fn2(var26, 0.35F * var2), true);
      }

      byte var31 = -1;
      var66 = (byte)((byte)(var29.hashCode()));
      label172:
      if (var7 != null) {
         switch (var66) {
            case -1726838578:
               var66 = (byte)((var29.equals("Vortex")) ? 1 : 0);
               if (var7 == null) {
                  break label172;
               }

               if (var66 == 0) {
                  break;
               }

               var31 = 0;
               if (var7 != null) {
                  break;
               }
            case 65368474:
               var66 = (byte)((var29.equals("Crack")) ? 1 : 0);
               if (var7 == null) {
                  break label172;
               }

               if (var66 == 0) {
                  break;
               }

               var31 = 1;
               if (var7 != null) {
                  break;
               }
            case 2602626:
               var66 = (byte)((var29.equals("Tear")) ? 1 : 0);
               if (var7 == null) {
                  break label172;
               }

               if (var66 == 0) {
                  break;
               }

               var31 = 2;
               if (var7 != null) {
                  break;
               }
            case -203297319:
               var66 = (byte)((var29.equals("Star Gate")) ? 1 : 0);
               if (var7 == null) {
                  break label172;
               }

               if (var66 != 0) {
                  var31 = 3;
               }
         }

         var66 = var31;
      }

      label148: {
         label147: {
            label179: {
               label180: {
                  label181: {
                     if (var7 != null) {
                        switch (var66) {
                           case 0:
                              var66 = 0;
                              break;
                           case 1:
                           case 2:
                              break label181;
                           case 3:
                              break label180;
                           default:
                              break label179;
                        }
                     }

                     int var32 = var66;

                     while (var32 < 3) {
                        byte var33 = 30;
                        double[] var34 = new double[var33];
                        double[] var35 = new double[var33];
                        double[] var36 = new double[var33];
                        float[] var37 = new float[var33];
                        int[] var38 = new int[var33];
                        var67 = 0;
                        if (var7 == null) {
                           break label148;
                        }

                        int var39 = 0;

                        label132: {
                           while (var39 < var33) {
                              double var40 = (double)var39 / (var33 - 1);
                              double var42 = var1.floatVal1 + var40 * Math.PI * 5.0 + var32 * Math.PI * 2.0 / 3.0;
                              double var44 = var14 * (1.0 - var40);
                              var34[var39] = var8 + Math.cos(var42) * var22 * var44;
                              var35[var39] = var10 + Math.sin(var42) * var44;
                              var36[var39] = var12 + Math.cos(var42) * var24 * var44;
                              var37[var39] = 0.06F * (1.0F - (float)var40);
                              var38[var39] = UtilHelper3_2.fn2(UtilHelper3_2.fn1(var26, var28, (float)var40), var2);
                              var39++;
                              if (var7 == null) {
                                 break label132;
                              }

                              if (var7 == null) {
                                 break;
                              }
                           }

                           WorldFxRenderer.fn1(var34, var35, var36, var33, var37, var38, NetEnum2.field1);
                           var32++;
                        }

                        if (var7 == null) {
                           break;
                        }
                     }

                     if (var7 != null) {
                        break label147;
                     }
                  }

                  byte var52 = 14;
                  double[] var53 = new double[var52];
                  double[] var55 = new double[var52];
                  double[] var56 = new double[var52];
                  float[] var57 = new float[var52];
                  int[] var58 = new int[var52];
                  Random var59 = new Random(var1.hashCode());
                  int var60 = 0;

                  label116: {
                     while (var60 < var52) {
                        double var62 = (double)var60 / (var52 - 1);
                        double var65 = (var59.nextDouble() - 0.5) * var14 * 0.3;
                        var53[var60] = var8 + var22 * var65;
                        var55[var60] = var10 + (var62 - 0.5) * var14 * 2.4;
                        var56[var60] = var12 + var24 * var65;
                        var57[var60] = (float)(0.14 * var14 * Math.sin(var62 * Math.PI));
                        var58[var60] = UtilHelper3_2.fn2(var28, var2);
                        var60++;
                        if (var7 == null) {
                           break label116;
                        }

                        if (var7 == null) {
                           break;
                        }
                     }

                     WorldFxRenderer.fn1(var53, var55, var56, var52, var57, var58, NetEnum2.field1);
                  }

                  float[] var61 = new float[var52];
                  int var63 = 0;

                  label105: {
                     while (var63 < var52) {
                        var61[var63] = var57[var63] * 0.3F;
                        var63++;
                        if (var7 == null) {
                           break label105;
                        }

                        if (var7 == null) {
                           break;
                        }
                     }

                     WorldFxRenderer.fn1(var53, var55, var56, var52, var61, var58, NetEnum2.field2);
                  }

                  if (var7 != null) {
                     break label147;
                  }
               }

               this.fn1(var8, var10, var12, var22, var24, var14, var27, var26, 0.8F, var2);
               int var64 = 0;

               while (var64 < 12) {
                  double var41 = var1.floatVal1 + var64 * Math.PI / 6.0;
                  double var43 = var14 * 1.05;
                  double var45 = var8 + Math.cos(var41) * var22 * var43;
                  double var47 = var10 + Math.sin(var41) * var43;
                  double var49 = var12 + Math.cos(var41) * var24 * var43;
                  var67 = var64 % 3;
                  if (var7 == null) {
                     break label148;
                  }

                  WorldFxRenderer.fn2(
                     var67 == 0 ? NetEnum2.field14 : NetEnum2.field2,
                     var45,
                     var47,
                     var49,
                     0.18F * this.field3.fn718(),
                     (float)var41,
                     UtilHelper3_2.fn2(var28, var2),
                     true
                  );
                  var64++;
                  if (var7 == null) {
                     break;
                  }
               }

               WorldFxRenderer.fn2(NetEnum2.field6, var8, var10, var12, var14 * 1.6F, var1.floatVal1, UtilHelper3_2.fn2(var26, 0.6F * var2), true);
               if (var7 != null) {
                  break label147;
               }
            }

            this.fn1(var8, var10, var12, var22, var24, var14, var27, var26, 0.6F, var2);
            WorldFxRenderer.fn2(NetEnum2.field6, var8, var10, var12, var14 * 2.0F, var1.floatVal1, UtilHelper3_2.fn2(var26, 0.7F * var2), true);
            WorldFxRenderer.fn2(NetEnum2.field1, var8, var10, var12, var14 * 0.8F, 0.0F, UtilHelper3_2.fn2(var28, 0.5F * var2), true);
         }

         var67 = ((this.field9.fn705()) ? 1 : 0);
      }

      if (var7 != null) {
         if (var67 == 0) {
            return;
         }

         float var68;
         var67 = (var68 = this.field14.nextFloat() - 6.0F * var5) == 0.0F ? 0 : (var68 < 0.0F ? -1 : 1);
      }

      if (var67 < 0) {
         CoreHelper104 var30 = new CoreHelper104();
         double var51 = this.field14.nextDouble() * Math.PI * 2.0;
         double var54 = var14 * (1.4 + this.field14.nextDouble());
         var30.doubleVal1 = var8 + Math.cos(var51) * var22 * var54;
         var30.doubleVal2 = var10 + Math.sin(var51) * var54;
         var30.doubleVal3 = var12 + Math.cos(var51) * var24 * var54;
         var30.doubleVal4 = (var8 - var30.doubleVal1) * 1.5;
         var30.doubleVal5 = (var10 - var30.doubleVal2) * 1.5;
         var30.doubleVal6 = (var12 - var30.doubleVal3) * 1.5;
         var30.floatVal2 = 0.8F;
         var30.floatVal3 = 0.12F * this.field3.fn718();
         var30.floatVal6 = this.field14.nextFloat();
         this.list2.add(var30);

         while (this.list2.size() > 300) {
            this.list2.remove(0);
            if (var7 == null) {
               break;
            }
         }
      }
   }
}
