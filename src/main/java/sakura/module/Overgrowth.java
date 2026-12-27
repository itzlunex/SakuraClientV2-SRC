package sakura.module;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_2350;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;
import sakura.core.Category;
import sakura.core.CoreHelper5;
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

public class Overgrowth extends ModuleHelper29 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Type", "Mixed", "Mixed", "Vines", "Moss", "Spores", "Flowers", "Fungi"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Radius", 9.0, 4.0, 20.0, 1.0));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Amount", 40.0, 5.0, 160.0, 5.0));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Size", 1.0, 0.4, 2.5, 0.05, "x"));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Lifetime", 8.0, 2.0, 30.0, 1.0, "s"));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Grow Time", 1.0, 0.2, 4.0, 0.1, "s"));
   private final EventHelper2 field7 = this.fn1(new EventHelper2("Sway", true));
   private final EventHelper2 field8 = this.fn1(new EventHelper2("Glow", true));
   private final EventHelper2 field9 = this.fn1(new EventHelper2("Brighter At Night", true));
   private final EventHelper3 field10 = this.fn1(new EventHelper3("Colors", "Jungle", "Jungle", "Enchanted", "Autumn", "Coral", "Theme", "Custom"));
   private final ColorSetting field11 = this.fn1(new ColorSetting("Color", -9778354, false));
   private final ColorSetting field12 = this.fn1(new ColorSetting("Accent", -4587654, false));
   private static class_2350[] arr1;
   private int[] arr2 = new int[0];
   private int intVal1;
   private int intVal2 = Integer.MIN_VALUE;
   private int intVal3;
   private int intVal4;
   private int intVal5;
   private long longVal1 = -1L;
   private final List list1 = new ArrayList();
   private final Random field13 = new Random();
   private static long[] arr3;
   private static Integer[] arr4;

   public Overgrowth() {
      super("Overgrowth", "Vines, moss and flowers grow around you", Category.field2, SubCategory.field28);
      this.field11.fn1(() -> this.field10.fn98("Custom"));
      this.field12.fn1(() -> this.field10.fn98("Custom"));
   }

   @Override
   public String fn84() {
      return this.field1.fn724();
   }

   @Override
   public void fn76() {
      this.intVal2 = Integer.MIN_VALUE;
      this.intVal1 = 0;
      this.list1.clear();
   }

   private void fn17(int var1) {
      Module[] var2;
      int var3;
      int var4;
      int var5;
      int var17;
      Module[] var10000 = Category.fn120();
      var3 = mcObj1.field_1724.method_31477();
      var2 = var10000;
      var4 = mcObj1.field_1724.method_31478();
      var5 = mcObj1.field_1724.method_31479();
      long var6 = mcObj1.field_1687.method_75260();
      var17 = var3;
      label142:
      if (var2 != null) {
         if (var3 == this.intVal2) {
            var17 = var4;
            if (var2 == null) {
               break label142;
            }

            if (var4 == this.intVal3) {
               var17 = var5;
               if (var2 == null) {
                  break label142;
               }

               if (var5 == this.intVal4) {
                  var17 = var1;
                  if (var2 == null) {
                     break label142;
                  }

                  if (var1 == this.intVal5) {
                     long var24;
                     var17 = (var24 = var6 - this.longVal1 - 20L) == 0L ? 0 : (var24 < 0L ? -1 : 1);
                     if (var2 == null) {
                        break label142;
                     }

                     if (var17 < 0) {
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
         var17 = fn4(4439, 708547717579705104L);
      }

      int var8 = var17;
      var17 = this.arr2.length;
      int var10001 = var8 * 4;
      if (var2 != null) {
         if (var17 < var10001) {
            this.arr2 = new int[var8 * 4];
         }

         this.intVal1 = 0;
         var17 = var1;
         var10001 = 6;
      }

      int var9 = Math.min(var17, var10001);
      class_2339 var10 = new class_2339();
      class_2339 var11 = new class_2339();
      int var12 = -var1;

      do {
         var17 = var12;
         var10001 = var1;

         label121:
         while (true) {
            if (var17 > var10001) {
               return;
            }

            int var13 = -var1;

            while (true) {
               var17 = var13;

               label116:
               while (true) {
                  if (var17 > var1) {
                     break label121;
                  }

                  var17 = var12 * var12 + var13 * var13;
                  if (var2 != null) {
                     var10001 = var1 * var1;
                     if (var2 == null) {
                        continue label121;
                     }

                     if (var17 > var10001) {
                        break;
                     }

                     var17 = -var9;
                  }

                  int var14 = var17;

                  while (true) {
                     if (var14 > var9) {
                        break label116;
                     }

                     var10.method_10103(var3 + var12, var4 + var14, var5 + var13);
                     if (var2 != null) {
                        var17 = ((mcObj1.field_1687.method_8320(var10).method_26216()) ? 1 : 0);
                        if (var2 == null) {
                           break;
                        }

                        if (var17 != 0) {
                           int var21 = mcObj1.field_1687
                              .method_8320(var11.method_10101(var10).method_10098(class_2350.field_11036))
                              .method_26220(mcObj1.field_1687, var11)
                              .method_1110() ? 1 : 0;
                           if (var2 != null) {
                              if (var21 != 0) {
                                 this.fn2(var12, var14, var13, 0);
                              }

                              var21 = ((mcObj1.field_1687.method_8320(var11.method_10101(var10).method_10098(class_2350.field_11033)).method_26216()) ? 1 : 0);
                           }

                           if (var2 != null) {
                              if (var21 == 0) {
                                 this.fn2(var12, var14, var13, 1);
                              }

                              var21 = 0;
                           }

                           int var15 = var21;

                           label107: {
                              while (var15 < 4) {
                                 class_2350 var16 = arr1[var15];
                                 if (var2 != null) {
                                    var21 = ((mcObj1.field_1687.method_8320(var11.method_10101(var10).method_10098(var16)).method_26216()) ? 1 : 0);
                                    if (var2 == null) {
                                       break label107;
                                    }

                                    if (var21 == 0) {
                                       this.fn2(var12, var14, var13, 2 + var15);
                                    }

                                    var15++;
                                 }

                                 if (var2 == null) {
                                    break;
                                 }
                              }

                              var21 = this.intVal1;
                           }

                           if (var21 >= var8 - 6) {
                              return;
                           }
                        }

                        var14++;
                     }

                     if (var2 == null) {
                        break label116;
                     }
                  }
               }

               var13++;
               if (var2 == null) {
                  break label121;
               }
            }
         }

         var12++;
      } while (var2 != null);
   }

   private void fn2(int var1, int var2, int var3, int var4) {
      int var5 = this.intVal1 * 4;
      this.arr2[var5] = var1;
      this.arr2[var5 + 1] = var2;
      this.arr2[var5 + 2] = var3;
      this.arr2[var5 + 3] = var4;
      this.intVal1++;
   }

   private int[] fn85() {
      Module[] var1 = Category.fn120();
      int var10000 = ((UtilHelper3.fn28()) ? 1 : 0);
      if (var1 != null) {
         if (var10000 == 0) {
            String var2 = this.field10.fn724();
            byte var3 = -1;
            var10000 = var2.hashCode();
            label69:
            if (var1 != null) {
               switch (var10000) {
                  case -985741672:
                     var10000 = ((var2.equals("Enchanted")) ? 1 : 0);
                     if (var1 == null) {
                        break label69;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var3 = 0;
                     if (var1 != null) {
                        break;
                     }
                  case 1972518454:
                     var10000 = ((var2.equals("Autumn")) ? 1 : 0);
                     if (var1 == null) {
                        break label69;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var3 = 1;
                     if (var1 != null) {
                        break;
                     }
                  case 65295377:
                     var10000 = ((var2.equals("Coral")) ? 1 : 0);
                     if (var1 == null) {
                        break label69;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var3 = 2;
                     if (var1 != null) {
                        break;
                     }
                  case 80774569:
                     var10000 = ((var2.equals("Theme")) ? 1 : 0);
                     if (var1 == null) {
                        break label69;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var3 = 3;
                     if (var1 != null) {
                        break;
                     }
                  case 2029746065:
                     var10000 = ((var2.equals("Custom")) ? 1 : 0);
                     if (var1 == null) {
                        break label69;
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
                     return new int[]{-11613274, -6525953};
                  case 1:
                     return new int[]{-3904982, -14006};
                  case 2:
                     return new int[]{-36966, -9443329};
                  case 3:
                     return new int[]{SakuraBootstrap.fn625().fn648(), SakuraBootstrap.fn625().fn649()};
                  case 4:
                     return new int[]{this.field11.fn722(), this.field12.fn722()};
                  default:
                     var10000 = 2;
               }
            }

            int[] var6 = new int[var10000];
            var6[0] = -12605362;
            var6[1] = -4587654;
            return var6;
         }

         var10000 = 2;
      }

      int[] var4 = new int[var10000];
      var4[0] = UtilHelper3.fn4(0.0F);
      var4[1] = UtilHelper3.fn4(0.3F);
      return var4;
   }

   private int fn18(int var1) {
      Module[] var2 = Category.fn120();
      int var10000 = ((this.field1.fn98("Mixed")) ? 1 : 0);
      if (var2 != null) {
         if (var10000 == 0) {
            String var3 = this.field1.fn724();
            byte var4 = -1;
            var10000 = var3.hashCode();
            label76:
            if (var2 != null) {
               switch (var10000) {
                  case 82659817:
                     var10000 = ((var3.equals("Vines")) ? 1 : 0);
                     if (var2 == null) {
                        break label76;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var4 = 0;
                     if (var2 != null) {
                        break;
                     }
                  case 2404258:
                     var10000 = ((var3.equals("Moss")) ? 1 : 0);
                     if (var2 == null) {
                        break label76;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var4 = 1;
                     if (var2 != null) {
                        break;
                     }
                  case -1811893810:
                     var10000 = ((var3.equals("Spores")) ? 1 : 0);
                     if (var2 == null) {
                        break label76;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var4 = 2;
                     if (var2 != null) {
                        break;
                     }
                  case 898853208:
                     var10000 = ((var3.equals("Flowers")) ? 1 : 0);
                     if (var2 == null) {
                        break label76;
                     }

                     if (var10000 != 0) {
                        var4 = 3;
                     }
               }

               var10000 = var4;
            }

            if (var2 != null) {
               switch (var10000) {
                  case 0:
                     var10000 = 0;
                     break;
                  case 1:
                     var10000 = 1;
                     break;
                  case 2:
                     var10000 = 2;
                     break;
                  case 3:
                     var10000 = 3;
                     break;
                  default:
                     var10000 = 4;
               }
            }

            return var10000;
         }

         var10000 = var1;
      }

      if (var2 != null) {
         switch (var10000) {
            case 0:
               float var7;
               var10000 = (var7 = this.field13.nextFloat() - 0.5F) == 0.0F ? 0 : (var7 < 0.0F ? -1 : 1);
               if (var2 != null) {
                  var10000 = var10000 < 0 ? 3 : 1;
               }

               return var10000;
            case 1:
               return 0;
            default:
               float var6;
               var10000 = (var6 = this.field13.nextFloat() - 0.5F) == 0.0F ? 0 : (var6 < 0.0F ? -1 : 1);
         }
      }

      if (var2 != null) {
         var10000 = var10000 < 0 ? 1 : 2;
      }

      return var10000;
   }

   @Override
   public void fn75() {
      int var11 = 0;
      Module[] var1 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var1 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      if (var10000.field_1687 != null) {
         this.fn17(this.field2.fn719());
         int var2 = Math.min(this.field3.fn719(), Math.min(200, Performance.fn118() / 2));
         int var3 = 0;

         while (this.list1.size() < var2) {
            int var10 = this.intVal1;
            if (var1 != null) {
               if (this.intVal1 <= 0) {
                  break;
               }

               var10 = var3;
            }

            byte var10001 = 20;
            if (var1 != null) {
               if (var10 >= 20) {
                  break;
               }

               var3++;
               var10 = this.field13.nextInt(this.intVal1);
               var10001 = 4;
            }

            label91: {
               int var4;
               int var5;
               int var6;
               var4 = var10 * var10001;
               var5 = this.arr2[var4 + 3];
               var6 = this.fn18(var5);
               var11 = var5;
               label77:
               if (var1 != null) {
                  if (var5 == 1) {
                     var11 = var6;
                     if (var1 == null) {
                        break label77;
                     }

                     if (var6 != 0) {
                        break label91;
                     }
                  }

                  var11 = var5;
               }

               label68: {
                  if (var1 != null) {
                     if (var11 != 0) {
                        break label68;
                     }

                     var11 = var6;
                  }

                  if (var11 == 0) {
                     break label91;
                  }
               }

               CoreHelper5 var7;
               int[] var8;
               int var12;
               double var13;
               label60: {
                  var7 = new CoreHelper5();
                  var8 = this.fn85();
                  var7.doubleVal1 = this.intVal2 + this.arr2[var4] + 0.5 + (this.field13.nextDouble() - 0.5) * 0.5;
                  var12 = this.intVal3 + this.arr2[var4 + 1];
                  int var10002 = var5;
                  if (var1 != null) {
                     if (var5 == 0) {
                        var13 = 1.0;
                        break label60;
                     }

                     var10002 = var5;
                  }

                  var13 = var10002 == 1 ? 0.0 : 0.2 + this.field13.nextDouble() * 0.6;
               }

               var7.doubleVal2 = var12 + var13;
               var7.doubleVal3 = this.intVal4 + this.arr2[var4 + 2] + 0.5 + (this.field13.nextDouble() - 0.5) * 0.5;
               if (var1 != null) {
                  if (var5 >= 2) {
                     class_2350 var9 = arr1[var5 - 2];
                     var7.doubleVal1 = this.intVal2 + this.arr2[var4] + 0.5 + var9.method_10148() * 0.55;
                     var7.doubleVal3 = this.intVal4 + this.arr2[var4 + 2] + 0.5 + var9.method_10165() * 0.55;
                  }

                  var7.intVal1 = var5;
                  var7.intVal2 = var6;
                  var7.doubleVal4 = UtilHelper1.fn19();
                  var7.floatVal1 = this.field13.nextFloat() * 6.28F;
                  var7.floatVal2 = 0.7F + this.field13.nextFloat() * 0.6F;
                  var7.intVal3 = UtilHelper3_2.fn1(var8[0], var8[1], this.field13.nextFloat());
                  this.list1.add(var7);
               }
            }

            if (var1 == null) {
               break;
            }
         }
      }
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      float var20 = 0.0F;
      float var23 = 0.0F;
      Module[] var3 = Category.fn120();
      if (mcObj1.field_1724 != null) {
         double var4 = UtilHelper1.fn19();
         float var6 = this.field5.fn718();
         float var7 = this.field6.fn718();
         float var8 = this.field4.fn718();
         float var9 = 1.0F;
         Overgrowth var10000 = this;
         if (var3 != null) {
            label81:
            if (this.field9.fn705()) {
               class_638 var18 = mcObj1.field_1687;
               if (var3 != null) {
                  if (mcObj1.field_1687 == null) {
                     break label81;
                  }

                  var18 = mcObj1.field_1687;
               }

               label74: {
                  label73: {
                     long var10 = Math.floorMod(var18.method_8532(), 24000L);
                     long var26;
                     int var19 = (var26 = var10 - 12600L) == 0L ? 0 : (var26 < 0L ? -1 : 1);
                     if (var3 != null) {
                        if (var19 <= 0) {
                           break label73;
                        }

                        long var27;
                        var19 = (var27 = var10 - 23400L) == 0L ? 0 : (var27 < 0L ? -1 : 1);
                     }

                     if (var19 < 0) {
                        var20 = 1.6F;
                        break label74;
                     }
                  }

                  var20 = 1.0F;
               }

               var9 = var20;
            }

            var10000 = this;
         }

         Iterator var17 = var10000.list1.iterator();

         while (var17.hasNext()) {
            label91: {
               CoreHelper5 var11 = (CoreHelper5)var17.next();
               float var12 = (float)(var4 - var11.doubleVal4);
               float var21 = var12;
               float var10001 = var6;
               if (var3 != null) {
                  if (var12 > var6) {
                     var17.remove();
                     if (var3 != null) {
                        break label91;
                     }
                  }

                  var21 = 1.0F;
                  var10001 = var12 / var7;
               }

               float var13;
               label53: {
                  var13 = Math.min(var21, var10001);
                  float var22 = var12;
                  var10001 = var6 - 1.0F;
                  if (var3 != null) {
                     if (!(var12 > var10001)) {
                        var23 = 1.0F;
                        break label53;
                     }

                     var22 = var6;
                     var10001 = var12;
                  }

                  var23 = var22 - var10001;
               }

               float var14 = var23;
               float var15 = UtilHelper5.fn9(var13) * var14 * var8 * var11.floatVal2;
               float var28;
               int var24 = (var28 = var15 - 0.02F) == 0.0F ? 0 : (var28 < 0.0F ? -1 : 1);
               if (var3 != null) {
                  if (var24 <= 0) {
                     break label91;
                  }

                  var24 = ((this.field7.fn705()) ? 1 : 0);
               }

               float var16 = var24 != 0 ? (float)Math.sin(var4 * 1.4 + var11.floatVal1) * 0.12F : 0.0F;
               this.fn1(var11, var15, var16, var4, var9);
            }

            if (var3 == null) {
               break;
            }
         }
      }
   }

   private void fn1(CoreHelper5 var1, float var2, float var3, double var4, float var6) {
      Module[] var10000 = Category.fn120();
      int var8 = var1.intVal3;
      Module[] var7 = var10000;
      int var9 = UtilHelper3_2.fn1(var8, -1, 0.4F);
      int var44 = var1.intVal2;
      if (var7 != null) {
         label137: {
            label138: {
               switch (var1.intVal2) {
                  case 0:
                     byte var10 = 8;
                     double var11 = 1.2 * var2;
                     double[] var13 = new double[var10];
                     double[] var14 = new double[var10];
                     double[] var15 = new double[var10];
                     float[] var16 = new float[var10];
                     int[] var17 = new int[var10];
                     int var18 = 0;

                     label123: {
                        while (var18 < var10) {
                           double var19 = (double)var18 / (var10 - 1);
                           var13[var18] = var1.doubleVal1 + Math.sin(var4 * 1.2 + var1.floatVal1 + var19 * 3.0) * 0.08 * var19 * var2;
                           var14[var18] = var1.doubleVal2 - var19 * var11;
                           var15[var18] = var1.doubleVal3 + Math.cos(var4 * 1.0 + var1.floatVal1 + var19 * 3.0) * 0.08 * var19 * var2;
                           var16[var18] = (float)(0.04 * var2 * (1.0 - var19 * 0.4));
                           var17[var18] = UtilHelper3_2.fn2(UtilHelper3_2.fn1(var8, -13739484, (float)var19), 0.9F);
                           var18++;
                           if (var7 == null) {
                              break label123;
                           }

                           if (var7 == null) {
                              break;
                           }
                        }

                        WorldFxRenderer.fn1(var13, var14, var15, var10, var16, var17, NetEnum2.field2);
                     }

                     byte var29 = 1;

                     while (var29 < var10) {
                        WorldFxRenderer.fn2(
                           NetEnum2.field8,
                           var13[var29],
                           var14[var29],
                           var15[var29],
                           0.14F * var2,
                           var1.floatVal1 + var29,
                           UtilHelper3_2.fn2(var9, 0.85F),
                           false
                        );
                        var29 = (byte)(var29 + 2);
                        if (var7 == null) {
                           return;
                        }

                        if (var7 == null) {
                           break;
                        }
                     }

                     if (var7 != null) {
                        return;
                     }
                  case 1:
                  default:
                     int var30 = 0;

                     while (var30 < 5) {
                        double var34 = var1.doubleVal1 + (fn1(var30, var1) - 0.5) * 0.5 * var2;
                        double var21 = var1.doubleVal2 + (fn1(var30 + 3, var1) - 0.5) * 0.3 * var2;
                        double var23 = var1.doubleVal3 + (fn1(var30 + 7, var1) - 0.5) * 0.5 * var2;
                        if (var7 == null) {
                           return;
                        }

                        NetEnum2 var45 = var1.intVal1 == 0 ? NetEnum2.field8 : NetEnum2.field1;
                        float var10004 = 0.14F * var2;
                        float var10005 = var1.floatVal1 + var30;
                        int var10006 = UtilHelper3_2.fn2(UtilHelper3_2.fn1(var8, var9, var30 % 2), 0.7F);
                        int var10007 = var1.intVal1;
                        if (var7 != null) {
                           var10007 = var1.intVal1 != 0 ? 1 : 0;
                        }

                        WorldFxRenderer.fn2(var45, var34, var21, var23, var10004, var10005, var10006, (var10007 != 0));
                        var30++;
                        if (var7 == null) {
                           break;
                        }
                     }

                     if (var7 != null) {
                        return;
                     }
                  case 2:
                     break;
                  case 3:
                     break label138;
                  case 4:
                     break label137;
               }

               int var31 = 0;

               while (var31 < 4) {
                  double var35 = var1.floatVal1 + var31 * 1.57 + var4 * 0.6;
                  double var38 = 0.15 * var2;
                  double var41 = var1.doubleVal1 + Math.cos(var35) * var38;
                  double var25 = var1.doubleVal2 + 0.15 * var2 + Math.sin(var4 * 1.5 + var31) * 0.1 * var2;
                  double var27 = var1.doubleVal3 + Math.sin(var35) * var38;
                  WorldFxRenderer.fn2(NetEnum2.field1, var41, var25, var27, 0.16F * var2 * var6, 0.0F, UtilHelper3_2.fn2(var8, 0.5F), true);
                  WorldFxRenderer.fn2(NetEnum2.field2, var41, var25, var27, 0.06F * var2, 0.0F, UtilHelper3_2.fn2(var9, 0.9F), true);
                  var31++;
                  if (var7 == null) {
                     return;
                  }

                  if (var7 == null) {
                     break;
                  }
               }

               if (var7 != null) {
                  return;
               }
            }

            int var32 = 0;

            while (true) {
               if (var32 < 5) {
                  double var36 = var32 * Math.PI * 2.0 / 5.0 + var3;
                  double var39 = var1.doubleVal1 + Math.cos(var36) * 0.12 * var2;
                  double var42 = var1.doubleVal3 + Math.sin(var36) * 0.12 * var2;
                  WorldFxRenderer.fn3(NetEnum2.field8, var39, var1.doubleVal2 + 0.02, var42, 0.2F * var2, (float)var36, UtilHelper3_2.fn2(var8, 0.95F), false);
                  var32++;
                  if (var7 == null) {
                     break;
                  }

                  if (var7 != null) {
                     continue;
                  }
               }

               WorldFxRenderer.fn3(
                  NetEnum2.field2, var1.doubleVal1, var1.doubleVal2 + 0.03, var1.doubleVal3, 0.12F * var2, 0.0F, UtilHelper3_2.fn2(var9, 1.0F), true
               );
               break;
            }

            if (var7 != null) {
               if (!this.field8.fn705()) {
                  return;
               }

               WorldFxRenderer.fn3(
                  NetEnum2.field1,
                  var1.doubleVal1,
                  var1.doubleVal2 + 0.01,
                  var1.doubleVal3,
                  0.5F * var2 * var6,
                  0.0F,
                  UtilHelper3_2.fn2(var8, 0.25F * var6),
                  true
               );
            }

            if (var7 != null) {
               return;
            }
         }

         var44 = 0;
      }

      int var33 = var44;

      while (var33 < 3) {
         double var37 = var1.doubleVal1 + (fn1(var33, var1) - 0.5) * 0.3 * var2;
         double var40 = var1.doubleVal3 + (fn1(var33 + 5, var1) - 0.5) * 0.3 * var2;
         double var43 = (0.2 + fn1(var33 + 9, var1) * 0.2) * var2;
         WorldFxRenderer.fn2(var37, var1.doubleVal2, var40, var37, var1.doubleVal2 + var43, var40, (float)(0.03 * var2), UtilHelper3_2.fn2(-1516352, 0.9F));
         WorldFxRenderer.fn2(NetEnum2.field5, var37, var1.doubleVal2 + var43, var40, 0.18F * var2, 0.0F, UtilHelper3_2.fn2(var8, 0.95F), false);
         if (var7 != null) {
            if (this.field8.fn705()) {
               WorldFxRenderer.fn2(NetEnum2.field1, var37, var1.doubleVal2 + var43, var40, 0.3F * var2 * var6, 0.0F, UtilHelper3_2.fn2(var8, 0.3F * var6), true);
            }

            var33++;
         }

         if (var7 == null) {
            break;
         }
      }
   }

   private static float fn1(int var0, CoreHelper5 var1) {
      int var2 = (int)(var1.floatVal1 * 1000.0F) * 73856093 ^ var0 * 19349663;
      var2 ^= var2 >>> 13;
      var2 *= 1540483477;
      return ((var2 ^ var2 >>> 15) & 65535) / 65535.0F;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      long[] IlIIllIlIIllIllIIl = null;
      String[] IlIllllIlIllIllllI = null;
      char[] var46 = null;
      String[] var21 = new String[37];
      int var19 = 0;
      String var18 = "ý¶|H\n\u0081E§\r@.b÷%[\u0006gº¥\u00969¦\tã\u0000è$¥\u0088wÛP\u000446\u008aI\u0004×^n2\u0004îä'À\u0006kaaìDË\u0005ªZ\u009d\u0005º\u0007àG©\u0011È\b-\tdÊVý¾u`\u0011\r\u0005ÖÐÉ\u0098°\u0005\u0010¼¶D\u0006\u0004~êØ\u0013\t5£|ÐûÐÈ¥\u0018\b\u0094\u0012e\fhà\u0014D\u0005âá³[À\u0005ÿ¯\u0010\u0092´\u0005ð¤\u0013\u0018(\u0006ûJ-\u0093S\u001c\u0006ê-uî)+\u0007\u0082ûå\u0086Aú\u001c\u0004ÈñÚ \u00064P\u008aÊ9\u000f\u0005ã\u0080q\u009cd\u00068V>\u0019\u0012\f\u0005u»f9Å\u0006\u00adi\u008cþDð\u0011\u009e¶äâªbÛ½\r\u009e\u009e\u0080¦ÓMÉ\u0002\u0006ird\u008f\u0001\u0085\u0005ïN[\u0087¡\u0006ßÈ¥\u001cÏÿ\u0005.\u001bc-¦\u0006ým¬/\u001cÕ\u0006]µ©ÕÈ4";
      int var20 = "ý¶|H\n\u0081E§\r@.b÷%[\u0006gº¥\u00969¦\tã\u0000è$¥\u0088wÛP\u000446\u008aI\u0004×^n2\u0004îä'À\u0006kaaìDË\u0005ªZ\u009d\u0005º\u0007àG©\u0011È\b-\tdÊVý¾u`\u0011\r\u0005ÖÐÉ\u0098°\u0005\u0010¼¶D\u0006\u0004~êØ\u0013\t5£|ÐûÐÈ¥\u0018\b\u0094\u0012e\fhà\u0014D\u0005âá³[À\u0005ÿ¯\u0010\u0092´\u0005ð¤\u0013\u0018(\u0006ûJ-\u0093S\u001c\u0006ê-uî)+\u0007\u0082ûå\u0086Aú\u001c\u0004ÈñÚ \u00064P\u008aÊ9\u000f\u0005ã\u0080q\u009cd\u00068V>\u0019\u0012\f\u0005u»f9Å\u0006\u00adi\u008cþDð\u0011\u009e¶äâªbÛ½\r\u009e\u009e\u0080¦ÓMÉ\u0002\u0006ird\u008f\u0001\u0085\u0005ïN[\u0087¡\u0006ßÈ¥\u001cÏÿ\u0005.\u001bc-¦\u0006ým¬/\u001cÕ\u0006]µ©ÕÈ4"
         .length();
      char var17 = 4;
      int var26 = -1;

      label88:
      while (true) {
         int var10000 = 86;
         String var10001 = var18.substring(++var26, var26 + var17);
         byte var10002 = -1;

         while (true) {
            label83: {
               char[] var54 = var10001.toCharArray();
               int var10004 = var54.length;
               int var22 = 0;
               int var57 = var10000;
               var46 = var54;
               int var34 = var10004;
               int var66;
               char[] var74;
               int var10006;
               if (var10004 <= 1) {
                  var74 = var54;
                  var66 = var10000;
                  var10006 = var22;
               } else {
                  var57 = var10000;
                  var34 = var10004;
                  if (var10004 <= var22) {
                     break label83;
                  }

                  var74 = var54;
                  var66 = var10000;
                  var10006 = var22;
               }

               while (true) {
                  var74[var10006] = (char)(var74[var10006] ^ var66 ^ switch (var22 % 7) {
                     case 0 -> 39;
                     case 1 -> 77;
                     case 2 -> 44;
                     case 3 -> 90;
                     case 4 -> 3;
                     case 5 -> 22;
                     default -> 114;
                  });
                  var22++;
                  if (var57 == 0) {
                     var10006 = var57;
                     var74 = var46;
                     var66 = var57;
                  } else {
                     if (var34 <= var22) {
                        break;
                     }

                     var74 = var46;
                     var66 = var57;
                     var10006 = var22;
                  }
               }
            }

            String var59 = new String(var46).intern();
            switch (var10002) {
               case 0:
                  var21[var19++] = var59;
                  if ((var26 += var17) >= var20) {
                     IlIllllIlIllIllllI = var21;

                     long var8 = 5096125537997149650L;
                     long[] var14 = new long[28];
                     int var11 = 0;
                     String var12 = "8Í\u0007\u009e\u0097õkÎ±Ò·\u0082\u00139\u0085¸²#ëWÐÝ\\vU`2¯\u0003ÝNÂ|/'ÑUqÌ\u0010ù\u0081-\u0005\u000bMq\bi©ç×\fôUH>$`3~\u009c\rÄì\u0080£Î=\u0080(Rø7èBªK\u0012=ì\u0085í{#´ó.}\u0082¥\nF\u0000\u0013\u000fe\u0094m10[É3ø$\u0095ÊÐbê_åí\u0013ì\u009f\u00ad\u001e«³)\u0097ÀþõÊêöºº\u0085ðt\u00ad©¢\u0019Òz\u0095#È\u0007\u0088w$_\u001b\u0081)\u0096Þª\r\u000f+\u0013\u0004ºÅ£½\u0018Ôj)xú(À2¯\u0097To ÕâÄÙÕ;\u0083Í1rQYç{`\u001d\u009dÐ®\u0091ét\u0082eAý\n\u0088\nî\u0084";
                     int var13 = "8Í\u0007\u009e\u0097õkÎ±Ò·\u0082\u00139\u0085¸²#ëWÐÝ\\vU`2¯\u0003ÝNÂ|/'ÑUqÌ\u0010ù\u0081-\u0005\u000bMq\bi©ç×\fôUH>$`3~\u009c\rÄì\u0080£Î=\u0080(Rø7èBªK\u0012=ì\u0085í{#´ó.}\u0082¥\nF\u0000\u0013\u000fe\u0094m10[É3ø$\u0095ÊÐbê_åí\u0013ì\u009f\u00ad\u001e«³)\u0097ÀþõÊêöºº\u0085ðt\u00ad©¢\u0019Òz\u0095#È\u0007\u0088w$_\u001b\u0081)\u0096Þª\r\u000f+\u0013\u0004ºÅ£½\u0018Ôj)xú(À2¯\u0097To ÕâÄÙÕ;\u0083Í1rQYç{`\u001d\u009dÐ®\u0091ét\u0082eAý\n\u0088\nî\u0084"
                        .length();
                     int var10 = 0;
                     label62:
                     while (true) {
                        int var36 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var36, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var28 = var14;
                        int var37 = var11++;
                        long var50 = (var15[0] & 255L) << 56
                           | (var15[1] & 255L) << 48
                           | (var15[2] & 255L) << 40
                           | (var15[3] & 255L) << 32
                           | (var15[4] & 255L) << 24
                           | (var15[5] & 255L) << 16
                           | (var15[6] & 255L) << 8
                           | var15[7] & 255L;
                        byte var60 = -1;

                        while (true) {
                           long var71 = var50 ^ var8;
                           switch (var60) {
                              case 0:
                                 var28[var37] = var71;
                                 if (var10 >= var13) {
                                    arr3 = var14;
                                    arr4 = new Integer[28];
                                    long var0 = 573116582488244687L;
                                    long[] var6 = new long[5];
                                    int var3 = 0;
                                    String var4 = "y\u008e{¹\u008eúî\fI\u0010\u0001¯Å\u0019Xg\f@vî\u008dHp\u0090";
                                    int var5 = "y\u008e{¹\u008eúî\fI\u0010\u0001¯Å\u0019Xg\f@vî\u008dHp\u0090".length();
                                    int var2 = 0;
                                    label52:
                                    while (true) {
                                       int var39 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var39, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       long[] var29 = var6;
                                       int var40 = var3++;
                                       long var52 = (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L;
                                       byte var62 = -1;

                                       while (true) {
                                          var71 = var52 ^ var0;
                                          switch (var62) {
                                             case 0:
                                                var29[var40] = var71;
                                                if (var2 >= var5) {
                                                   IlIIllIlIIllIllIIl = var6;

                                                   arr1 = new class_2350[]{
                                                      class_2350.field_11043, class_2350.field_11034, class_2350.field_11035, class_2350.field_11039
                                                   };
                                                   break label999;
                                                }
                                                break;
                                             default:
                                                var29[var40] = var71;
                                                if (var2 < var5) {
                                                   continue label52;
                                                }

                                                var4 = "\u000b½Í)\u0002?)\u008cì0\u000bB·iD¨";
                                                var5 = "\u000b½Í)\u0002?)\u008cì0\u000bB·iD¨".length();
                                                var2 = 0;
                                          }

                                          int var41 = var2;
                                          var2 += 8;
                                          var7 = var4.substring(var41, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                          var29 = var6;
                                          var40 = var3++;
                                          var52 = (var7[0] & 255L) << 56
                                             | (var7[1] & 255L) << 48
                                             | (var7[2] & 255L) << 40
                                             | (var7[3] & 255L) << 32
                                             | (var7[4] & 255L) << 24
                                             | (var7[5] & 255L) << 16
                                             | (var7[6] & 255L) << 8
                                             | var7[7] & 255L;
                                          var62 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var28[var37] = var71;
                                 if (var10 < var13) {
                                    continue label62;
                                 }

                                 var12 = "¾FIï~P\u0011#\u0095KgiÀ.Òg";
                                 var13 = "¾FIï~P\u0011#\u0095KgiÀ.Òg".length();
                                 var10 = 0;
                           }

                           int var38 = var10;
                           var10 += 8;
                           var15 = var12.substring(var38, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var28 = var14;
                           var37 = var11++;
                           var50 = (var15[0] & 255L) << 56
                              | (var15[1] & 255L) << 48
                              | (var15[2] & 255L) << 40
                              | (var15[3] & 255L) << 32
                              | (var15[4] & 255L) << 24
                              | (var15[5] & 255L) << 16
                              | (var15[6] & 255L) << 8
                              | var15[7] & 255L;
                           var60 = 0;
                        }
                     }
                  }

                  var17 = var18.charAt(var26);
                  break;
               default:
                  var21[var19++] = var59;
                  if ((var26 += var17) < var20) {
                     var17 = var18.charAt(var26);
                     continue label88;
                  }

                  var18 = "yÒXÅ\u0010M`Å\t\u008en'¡ñµó½\u0088¹\u0097\u008f±\u0005¯dhx\u0019\u0005\u0095s.ì9}\fpO\u0093\u0006\u008fÄ\"*h\u001a";
                  var20 = "yÒXÅ\u0010M`Å\t\u008en'¡ñµó½\u0088¹\u0097\u008f±\u0005¯dhx\u0019\u0005\u0095s.ì9}\fpO\u0093\u0006\u008fÄ\"*h\u001a".length();
                  var17 = '\'';
                  var26 = -1;
            }

            var10000 = 97;
            var10001 = var18.substring(++var26, var26 + var17);
            var10002 = 0;
         }
      }
         }
   }

   private static int fn4(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6724;
      if (arr4[var3] == null) {
         arr4[var3] = (int)(arr3[var3] ^ var1);
      }

      return arr4[var3];
   }
}
