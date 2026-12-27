package sakura.module;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_310;
import net.minecraft.class_746;
import org.joml.Quaternionf;
import sakura.core.Category;
import sakura.core.CoreHelper104;
import sakura.core.CoreHelper45;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.NetEnum1;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3;
import sakura.util.UtilHelper3_2;
import sakura.util.UtilHelper5;

public class InteractFX extends ModuleHelper61 {
   public static InteractFX field1;
   private final EventHelper3 field2 = this.fn1(new EventHelper3("Style", "Ring", "Ring", "Burst", "Rune", "Ripple", "Cube"));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Size", 1.0, 0.3, 3.0, 0.05, "x"));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Duration", 0.6, 0.2, 2.0, 0.05, "s"));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Sparks", 10.0, 0.0, 40.0, 1.0));
   private final EventHelper2 field6 = this.fn1(new EventHelper2("Highlight Containers", true));
   private final EventHelper2 field7 = this.fn1(new EventHelper2("On Block Place", true));
   private final ColorSetting field8 = this.fn1(new ColorSetting("Color", -4608513, true));
   private final ColorSetting field9 = this.fn1(new ColorSetting("Container Color", -11430, false));
   private final List<CoreHelper45> list1 = new ArrayList<>();
   private final List<CoreHelper104> list2 = new ArrayList<>();
   private final Random field10 = new Random();

   public InteractFX() {
      super("Interact FX", "Flashes and rings when interacting with blocks and containers", Category.field1, SubCategory.field31);
      field1 = this;
      this.field9.fn1(this.field6::fn705);
   }

   @Override
   public String fn84() {
      return this.field2.fn724();
   }

   @Override
   public void fn76() {
      this.list1.clear();
      this.list2.clear();
   }

   public static void fn1(class_2338 var0, class_2350 var1, boolean var2, boolean var3) {
      Module[] var4 = Category.fn120();
      InteractFX var10000 = field1;
      if (var4 != null) {
         if (field1 == null) {
            return;
         }

         var10000 = field1;
      }

      boolean var5 = var10000.fn273();
      if (var4 != null) {
         if (!var5) {
            return;
         }

         var5 = var3;
      }

      label28: {
         label27: {
            if (var4 != null) {
               if (!var5) {
                  break label27;
               }

               var10000 = field1;
               if (var4 == null) {
                  break label28;
               }

               var5 = field1.field7.fn705();
            }

            if (!var5) {
               return;
            }
         }

         var10000 = field1;
      }

      var10000.fn1(var0, var1, var2);
   }

   private void fn1(class_2338 var1, class_2350 var2, boolean var3) {
      Module[] var4 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var4 != null) {
         if (mcObj1.field_1687 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      class_746 var20 = var10000.field_1724;
      if (var4 != null) {
         if (var10000.field_1724 == null) {
            return;
         }

         var20 = mcObj1.field_1724;
      }

      if (!(var20.method_5649(var1.method_10263() + 0.5, var1.method_10264() + 0.5, var1.method_10260() + 0.5) > 1600.0)) {
         CoreHelper45 var5 = new CoreHelper45();
         class_2350 var21 = var2;
         if (var4 != null) {
            var21 = var2 == null ? class_2350.field_11036 : var2;
         }

         boolean var10001;
         label82: {
            label99: {
               class_2350 var6 = var21;
               var5.doubleVal4 = var6.method_10148();
               var5.doubleVal5 = var6.method_10164();
               var5.doubleVal6 = var6.method_10165();
               var5.doubleVal1 = var1.method_10263() + 0.5 + var5.doubleVal4 * 0.52;
               var5.doubleVal2 = var1.method_10264() + 0.5 + var5.doubleVal5 * 0.52;
               var5.doubleVal3 = var1.method_10260() + 0.5 + var5.doubleVal6 * 0.52;
               var5.doubleVal7 = UtilHelper1.fn19();
               var10001 = var3;
               if (var4 != null) {
                  if (!var3) {
                     break label99;
                  }

                  var10001 = this.field6.fn705();
               }

               if (var4 == null) {
                  break label82;
               }

               if (var10001) {
                  var10001 = true;
                  break label82;
               }
            }

            var10001 = false;
         }

         var5.flag1 = var10001;
         var5.intVal1 = this.field10.nextInt(1000);
         this.list1.add(var5);

         label69: {
            while (true) {
               if (this.list1.size() > 30) {
                  this.list1.remove(0);
                  if (var4 == null) {
                     break;
                  }

                  if (var4 != null) {
                     continue;
                  }
               }

               if (var4 == null) {
                  break label69;
               }

               if (var5.flag1) {
                  this.field9.fn722();
                  if (var4 != null) {
                     break label69;
                  }
               }
               break;
            }

            this.field8.fn722();
         }

         int var7 = this.field5.fn719();
         double[] var8 = fn6(var5.doubleVal4, var5.doubleVal5, var5.doubleVal6);
         double[] var9 = fn1(var5.doubleVal4, var5.doubleVal5, var5.doubleVal6, var8[0], var8[1], var8[2]);
         int var10 = 0;

         while (var10 < var7) {
            CoreHelper104 var11 = new CoreHelper104();
            var11.field1 = NetEnum2.field12;
            var11.doubleVal1 = var5.doubleVal1;
            var11.doubleVal2 = var5.doubleVal2;
            var11.doubleVal3 = var5.doubleVal3;
            double var12 = this.field10.nextDouble() * Math.PI * 2.0;
            double var14 = (1.5 + this.field10.nextDouble() * 2.0) * this.field3.fn718();
            double var16 = Math.cos(var12) * var14;
            double var18 = Math.sin(var12) * var14;
            var11.doubleVal4 = var8[0] * var16 + var9[0] * var18 + var5.doubleVal4 * 1.5;
            var11.doubleVal5 = var8[1] * var16 + var9[1] * var18 + var5.doubleVal5 * 1.5 + 0.5;
            var11.doubleVal6 = var8[2] * var16 + var9[2] * var18 + var5.doubleVal6 * 1.5;
            var11.floatVal2 = 0.4F + this.field10.nextFloat() * 0.5F;
            var11.floatVal3 = (0.1F + this.field10.nextFloat() * 0.1F) * this.field3.fn718();
            var11.floatVal5 = (this.field10.nextFloat() - 0.5F) * 10.0F;
            var11.floatVal6 = this.field10.nextFloat();
            this.list2.add(var11);
            var10++;
            if (var4 == null) {
               return;
            }

            if (var4 == null) {
               break;
            }
         }

         while (this.list2.size() > Math.min(300, Performance.fn118())) {
            this.list2.remove(0);
            if (var4 == null) {
               break;
            }
         }
      }
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      float var38 = 0.0F;
      int var40 = 0;
      Module[] var10000 = Category.fn120();
      double var4 = UtilHelper1.fn19();
      Module[] var3 = var10000;
      float var6 = this.field4.fn718();
      Iterator var7 = this.list1.iterator();

      label171:
      while (true) {
         int var37 = ((var7.hasNext()) ? 1 : 0);

         label168:
         while (var37 != 0) {
            CoreHelper45 var8 = (CoreHelper45)var7.next();
            float var9 = (float)((var4 - var8.doubleVal7) / var6);
            var38 = var9;
            if (var3 == null) {
               break label171;
            }

            label190: {
               float var42;
               int var39 = (var42 = var9 - 1.0F) == 0.0F ? 0 : (var42 < 0.0F ? -1 : 1);
               if (var3 != null) {
                  if (var39 >= 0) {
                     var7.remove();
                     if (var3 != null) {
                        break label190;
                     }
                  }

                  var39 = ((var8.flag1) ? 1 : 0);
               }

               label158: {
                  if (var3 != null) {
                     if (var39 != 0) {
                        var39 = this.field9.fn722();
                        break label158;
                     }

                     var39 = ((UtilHelper3.fn28()) ? 1 : 0);
                  }

                  if (var3 != null) {
                     var39 = var39 != 0 ? UtilHelper3.fn4(var8.intVal1 * 0.01F) : this.field8.fn722();
                  }
               }

               int var10;
               float var11;
               double[] var12;
               double[] var13;
               float var14;
               var10 = var39;
               var11 = 1.0F - var9;
               var12 = fn6(var8.doubleVal4, var8.doubleVal5, var8.doubleVal6);
               var13 = fn1(var8.doubleVal4, var8.doubleVal5, var8.doubleVal6, var12[0], var12[1], var12[2]);
               var14 = this.field3.fn718() * (var8.flag1 ? 1.2F : 1.0F);
               String var15 = this.field2.fn724();
               byte var16 = -1;
               var40 = (byte)((byte)(var15.hashCode()));
               label134:
               if (var3 != null) {
                  switch (var40) {
                     case 64551168:
                        var40 = (byte)((var15.equals("Burst")) ? 1 : 0);
                        if (var3 == null) {
                           break label134;
                        }

                        if (var40 == 0) {
                           break;
                        }

                        var16 = 0;
                        if (var3 != null) {
                           break;
                        }
                     case 2558810:
                        var40 = (byte)((var15.equals("Rune")) ? 1 : 0);
                        if (var3 == null) {
                           break label134;
                        }

                        if (var40 == 0) {
                           break;
                        }

                        var16 = 1;
                        if (var3 != null) {
                           break;
                        }
                     case -1846959536:
                        var40 = (byte)((var15.equals("Ripple")) ? 1 : 0);
                        if (var3 == null) {
                           break label134;
                        }

                        if (var40 == 0) {
                           break;
                        }

                        var16 = 2;
                        if (var3 != null) {
                           break;
                        }
                     case 2111573:
                        var40 = (byte)((var15.equals("Cube")) ? 1 : 0);
                        if (var3 == null) {
                           break label134;
                        }

                        if (var40 != 0) {
                           var16 = 3;
                        }
                  }

                  var40 = var16;
               }

               label126: {
                  switch (var40) {
                     case 0:
                        float var17 = (0.1F + UtilHelper5.fn7(var9) * 0.6F) * var14;
                        this.fn1(var8, var12, var13, var17, 0.08F * var14, UtilHelper3_2.fn2(UtilHelper3_2.fn1(var10, -1, 0.4F), var11), 20);
                        if (var3 != null) {
                           break label190;
                        }
                     case 1:
                        float var18 = var9 * 3.0F;
                        float var19 = 0.35F * var14;
                        this.fn1(var8, var12, var13, var19, 0.04F * var14, UtilHelper3_2.fn2(var10, var11 * 0.8F), 24);
                        int var20 = 0;

                        while (var20 < 6) {
                           double var21 = var18 + var20 * Math.PI / 3.0;
                           double var23 = var8.doubleVal1 + (var12[0] * Math.cos(var21) + var13[0] * Math.sin(var21)) * var19;
                           double var25 = var8.doubleVal2 + (var12[1] * Math.cos(var21) + var13[1] * Math.sin(var21)) * var19;
                           double var27 = var8.doubleVal3 + (var12[2] * Math.cos(var21) + var13[2] * Math.sin(var21)) * var19;
                           WorldFxRenderer.fn2(NetEnum2.field14, var23, var25, var27, 0.14F * var14, (float)var21, UtilHelper3_2.fn2(var10, var11), true);
                           var20++;
                           if (var3 == null) {
                              break label190;
                           }

                           if (var3 == null) {
                              break;
                           }
                        }

                        if (var3 != null) {
                           break label190;
                        }
                     case 2:
                        int var33 = 0;

                        while (var33 < 3) {
                           float var35 = var9 - var33 * 0.18F;
                           if (var3 != null) {
                              float var43;
                              var37 = (var43 = var35 - 0.0F) == 0.0F ? 0 : (var43 < 0.0F ? -1 : 1);
                              if (var3 == null) {
                                 continue label168;
                              }

                              if (var37 > 0 && !(var35 >= 1.0F)) {
                                 this.fn1(var8, var12, var13, (0.1F + var35 * 0.7F) * var14, 0.05F * var14, UtilHelper3_2.fn2(var10, (1.0F - var35) * 0.8F), 24);
                              }

                              var33++;
                           }

                           if (var3 == null) {
                              break;
                           }
                        }

                        if (var3 != null) {
                           break label190;
                        }
                     case 3:
                        break;
                     default:
                        break label126;
                  }

                  Quaternionf var34 = new Quaternionf().rotateY(var9 * 4.0F).rotateX(var9 * 3.0F);
                  float var36 = (0.3F + var9 * 0.3F) * var14;
                  WorldFxRenderer.fn1(
                     NetEnum1.OCTAHEDRON,
                     var8.doubleVal1,
                     var8.doubleVal2,
                     var8.doubleVal3,
                     var36,
                     var34,
                     UtilHelper3_2.fn2(var10, var11 * 0.3F),
                     UtilHelper3_2.fn2(UtilHelper3_2.fn1(var10, -1, 0.5F), var11),
                     0.02F
                  );
                  if (var3 != null) {
                     break label190;
                  }
               }

               float var22 = (0.15F + UtilHelper5.fn7(var9) * 0.55F) * var14;
               WorldFxRenderer.fn2(
                  NetEnum2.field1, var8.doubleVal1, var8.doubleVal2, var8.doubleVal3, var22 * 2.4F, 0.0F, UtilHelper3_2.fn2(var10, var11 * 0.4F), true
               );
               this.fn1(var8, var12, var13, var22, 0.05F * var14, UtilHelper3_2.fn2(var10, var11 * 0.7F), 28);
               this.fn1(var8, var12, var13, var22, 0.015F * var14, UtilHelper3_2.fn2(UtilHelper3_2.fn1(var10, -1, 0.6F), var11), 28);
            }

            if (var3 != null) {
               continue label171;
            }
            break;
         }

         var38 = UtilHelper1.fn18();
         break;
      }

      float var29 = var38;
      Iterator var30 = this.list2.iterator();

      while (var30.hasNext()) {
         label84: {
            CoreHelper104 var31 = (CoreHelper104)var30.next();
            int var41 = ((var31.fn1(var29, 5.0F, false)) ? 1 : 0);
            if (var3 != null) {
               if (var41 == 0) {
                  var30.remove();
                  if (var3 != null) {
                     break label84;
                  }
               }

               var41 = UtilHelper3_2.fn1(this.field8.fn722(), -1, 0.4F);
            }

            int var32 = var41;
            WorldFxRenderer.fn2(
               var31.field1,
               var31.doubleVal1,
               var31.doubleVal2,
               var31.doubleVal3,
               var31.floatVal3,
               var31.floatVal4,
               UtilHelper3_2.fn2(var32, var31.fn345()),
               true
            );
         }

         if (var3 == null) {
            break;
         }
      }
   }

   private void fn1(CoreHelper45 var1, double[] var2, double[] var3, float var4, float var5, int var6, int var7) {
      double[] var9 = new double[var7 + 1];
      Module[] var10000 = Category.fn120();
      double[] var10 = new double[var7 + 1];
      double[] var11 = new double[var7 + 1];
      float[] var12 = new float[var7 + 1];
      int[] var13 = new int[var7 + 1];
      int var14 = 0;
      Module[] var8 = var10000;

      while (true) {
         if (var14 <= var7) {
            double var15 = var14 * Math.PI * 2.0 / var7;
            double var17 = Math.cos(var15) * var4;
            double var19 = Math.sin(var15) * var4;
            var9[var14] = var1.doubleVal1 + var2[0] * var17 + var3[0] * var19;
            var10[var14] = var1.doubleVal2 + var2[1] * var17 + var3[1] * var19;
            var11[var14] = var1.doubleVal3 + var2[2] * var17 + var3[2] * var19;
            var12[var14] = var5;
            var13[var14] = var6;
            var14++;
            if (var8 == null) {
               break;
            }

            if (var8 != null) {
               continue;
            }
         }

         WorldFxRenderer.fn1(var9, var10, var11, var7 + 1, var12, var13, NetEnum2.field1);
         break;
      }
   }

   private static double[] fn6(double var0, double var2, double var4) {
      Module[] var6 = Category.fn120();
      double var10000 = Math.abs(var2);
      double var10001 = 0.9;
      if (var6 != null) {
         if (var10000 > 0.9) {
            return new double[]{1.0, 0.0, 0.0};
         }

         var10000 = var4;
         var10001 = var0;
      }

      double var7 = Math.hypot(var10000, var10001);
      return new double[]{-var4 / var7, 0.0, var0 / var7};
   }

   private static double[] fn1(double var0, double var2, double var4, double var6, double var8, double var10) {
      return new double[]{var2 * var10 - var4 * var8, var4 * var6 - var0 * var10, var0 * var8 - var2 * var6};
   }
}
