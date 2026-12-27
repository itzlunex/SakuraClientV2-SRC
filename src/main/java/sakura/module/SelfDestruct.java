package sakura.module;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_2464;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_761;
import net.minecraft.class_2338.class_2339;
import org.joml.Quaternionf;
import sakura.config.ConfigHelper1;
import sakura.core.Category;
import sakura.core.CoreHelper104;
import sakura.core.CoreHelper20;
import sakura.event.ColorSetting;
import sakura.event.EventHelper1;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.EventHelper5;
import sakura.event.NumberSetting;
import sakura.math.SakuraBootstrap;
import sakura.net.NetEnum1;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3_2;
import sakura.util.UtilHelper6;

public class SelfDestruct extends ModuleHelper3 {
   public static SelfDestruct field1;
   private final EventHelper1 field2 = this.fn1(new EventHelper1("Detonate Key"));
   private final EventHelper5 field3 = this.fn1(new EventHelper5("Test Now", () -> this.fn9(true)));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Countdown", 3.0, 0.0, 10.0, 1.0, "s"));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Blast Power", 1.4, 0.5, 4.0, 0.1, "x"));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Debris", 60.0, 0.0, 200.0, 5.0));
   private final NumberSetting field7 = this.fn1(new NumberSetting("Sparks", 120.0, 0.0, 400.0, 10.0));
   private final EventHelper2 field8 = this.fn1(new EventHelper2("Real Blocks", true));
   private final EventHelper2 field9 = this.fn1(new EventHelper2("Shockwave", true));
   private final NumberSetting field10 = this.fn1(new NumberSetting("Camera Shake", 0.9, 0.0, 1.5, 0.05));
   private final EventHelper2 field11 = this.fn1(new EventHelper2("Screen Flash", true));
   private final EventHelper2 field12 = this.fn1(new EventHelper2("Sound", true));
   private final EventHelper3 field13 = this.fn1(new EventHelper3("After Blast", "Nothing", "Nothing", "Panic Off", "Panic + Revive"));
   private final NumberSetting field14 = this.fn1(new NumberSetting("Revive After", 4.0, 1.0, 20.0, 1.0, "s"));
   private final ColorSetting field15 = this.fn1(new ColorSetting("Color", -38358, false));
   private final List<CoreHelper20> list1 = new ArrayList<>();
   private final List<CoreHelper104> list2 = new ArrayList<>();
   private final List<double[]> list3 = new ArrayList<>();
   private final List<Module> list4 = new ArrayList<>();
   private final Random field16 = new Random();
   private double doubleVal1 = -1.0;
   private int intVal1;
   private double doubleVal2 = -1.0;
   private double doubleVal3 = -1.0;
   private float floatVal1;
   private static long[] arr1;
   private static Integer[] arr2;

   public SelfDestruct() {
      super("Self Destruct", "A visual self-destruct effect with a countdown and a large explosion", Category.field5, SubCategory.field20);
      field1 = this;
      this.field14.fn1(() -> this.field13.fn98("Panic + Revive"));
   }

   @Override
   public boolean fn78() {
      return true;
   }

   @Override
   public String fn84() {
      return this.doubleVal1 >= 0.0 ? "ARMED" : null;
   }

   @Override
   public void fn76() {
      this.doubleVal1 = -1.0;
      this.doubleVal2 = -1.0;
      this.doubleVal3 = -1.0;
      this.list1.clear();
      this.list2.clear();
      this.list3.clear();
      this.fn122();
   }

   @Override
   public void fn20(int var1) {
      SelfDestruct var3 = null;
      Module[] var2 = Category.fn120();
      int var10000 = this.field2.fn701();
      if (var2 != null) {
         if (var10000 < 0) {
            return;
         }

         var10000 = var1;
      }

      label35: {
         if (var2 != null) {
            if (var10000 != this.field2.fn701()) {
               return;
            }

            var3 = this;
            if (var2 == null) {
               break label35;
            }

            double var4;
            var10000 = (var4 = this.doubleVal1 - 0.0) == 0.0 ? 0 : (var4 < 0.0 ? -1 : 1);
         }

         if (var10000 >= 0) {
            this.doubleVal1 = -1.0;
            if (var2 != null) {
               return;
            }
         }

         var3 = this;
      }

      var3.fn9(false);
   }

   private void fn9(boolean var1) {
      SelfDestruct var10000;
      label30: {
         Module[] var2 = Category.fn120();
         if (var2 != null) {
            if (mcObj1.field_1724 == null) {
               return;
            }

            this.doubleVal1 = UtilHelper1.fn19();
            var10000 = this;
            if (var2 == null) {
               break label30;
            }

            this.intVal1 = -1;
         }

         if (!var1) {
            var10000 = this;
            if (var2 == null) {
               break label30;
            }

            if (this.field4.fn719() != 0) {
               return;
            }
         }

         var10000 = this;
      }

      var10000.fn74();
   }

   @Override
   public void fn75() {
      Module[] var1;
      double var2;
      int var5;
      Module[] var10000 = Category.fn120();
      var2 = UtilHelper1.fn19();
      var1 = var10000;
      double var7;
      var5 = (var7 = this.doubleVal1 - 0.0) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
      label65:
      if (var1 != null) {
         if (var5 >= 0) {
            int var4 = (int)Math.ceil(this.field4.fn719() - (var2 - this.doubleVal1));
            var5 = var4;
            label44:
            if (var1 != null) {
               if (var4 != this.intVal1) {
                  var5 = var4;
                  if (var1 == null) {
                     break label44;
                  }

                  if (var4 > 0) {
                     this.intVal1 = var4;
                     var5 = ((this.field12.fn705()) ? 1 : 0);
                     if (var1 == null) {
                        break label44;
                     }

                     label55:
                     if (var5 != 0) {
                        class_310 var6 = mcObj1;
                        if (var1 != null) {
                           if (mcObj1.field_1687 == null) {
                              break label55;
                           }

                           var6 = mcObj1;
                        }

                        if (var1 != null) {
                           if (var6.field_1724 == null) {
                              break label55;
                           }

                           var6 = mcObj1;
                        }

                        var6.field_1687
                           .method_8486(
                              mcObj1.field_1724.method_23317(),
                              mcObj1.field_1724.method_23318(),
                              mcObj1.field_1724.method_23321(),
                              (class_3414)class_3417.field_15204.comp_349(),
                              class_3419.field_15248,
                              0.8F,
                              1.4F,
                              false
                           );
                     }
                  }
               }

               double var8;
               var5 = (var8 = var2 - this.doubleVal1 - this.field4.fn719()) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
            }

            if (var1 == null) {
               break label65;
            }

            if (var5 >= 0) {
               this.fn74();
            }
         }

         double var9;
         var5 = (var9 = this.doubleVal3 - 0.0) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
      }

      if (var1 != null) {
         if (var5 < 0) {
            return;
         }

         double var10;
         var5 = (var10 = var2 - this.doubleVal3) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
      }

      if (var5 >= 0) {
         this.doubleVal3 = -1.0;
         this.fn122();
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void fn74() {
      int var38 = 0;
      class_2680 var39 = null;
      this.doubleVal1 = -1.0;
      Module[] var10000 = Category.fn120();
      this.doubleVal2 = UtilHelper1.fn19();
      Module[] var1 = var10000;
      this.floatVal1 = 1.0F;
      class_310 var35 = mcObj1;
      if (var1 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var35 = mcObj1;
      }

      if (var1 != null) {
         if (var35.field_1687 == null) {
            return;
         }

         var35 = mcObj1;
      }

      double var2 = var35.field_1724.method_23317();
      double var4 = mcObj1.field_1724.method_23318() + mcObj1.field_1724.method_17682() * 0.4;
      double var6 = mcObj1.field_1724.method_23321();
      float var8 = this.field5.fn718();
      UtilHelper6.fn11(this.field10.fn718() * var8);
      int var36 = ((this.field12.fn705()) ? 1 : 0);
      if (var1 != null) {
         if (var36 != 0) {
            mcObj1.field_1687.method_8486(var2, var4, var6, (class_3414)class_3417.field_15152.comp_349(), class_3419.field_15248, 1.2F, 0.7F, false);
         }

         var36 = ((this.field9.fn705()) ? 1 : 0);
      }

      if (var1 != null) {
         if (var36 != 0) {
            this.list3.add(new double[]{var2, mcObj1.field_1724.method_23318() + 0.1, var6, this.doubleVal2});
         }

         var36 = this.field6.fn719();
      }

      int var9 = var36;
      class_2339 var10 = new class_2339();
      int var11 = 0;
      int var12 = 0;

      label152: {
         label151:
         do {
            int var37 = var11;

            int var17;
            int var18;
            class_2680 var20;
            int var21;
            label148:
            while (true) {
               if (var37 >= var9) {
                  break label151;
               }

               var38 = var12;
               if (var1 == null || var1 == null) {
                  break label152;
               }

               if (var12 >= var9 * 6) {
                  break label151;
               }

               var12++;
               double var13 = this.field16.nextDouble() * Math.PI * 2.0;
               double var15 = this.field16.nextDouble() * 4.0 + 0.5;
               var17 = (int)Math.floor(var2 + Math.cos(var13) * var15);
               var18 = (int)Math.floor(var6 + Math.sin(var13) * var15);
               int var19 = (int)Math.floor(mcObj1.field_1724.method_23318());
               var20 = null;
               var21 = fn4(14966, 3301906860100585390L);
               int var22 = 1;

               while (true) {
                  if (var22 < -3) {
                     break label148;
                  }

                  var10.method_10103(var17, var19 + var22 - 1, var18);
                  class_2680 var23 = mcObj1.field_1687.method_8320(var10);
                  if (var1 != null) {
                     var37 = ((var23.method_26216()) ? 1 : 0);
                     if (var1 == null) {
                        continue label148;
                     }

                     if (var37 != 0) {
                        var39 = mcObj1.field_1687.method_8320(var10.method_10084());
                        if (var1 == null) {
                           break;
                        }

                        if (var39.method_26215()) {
                           var39 = var23;
                           break;
                        }
                     }

                     var22--;
                  }
               }

               var20 = var39;
               var21 = class_761.method_23794(mcObj1.field_1687, var10.method_10084());
               break;
            }

            CoreHelper20 var33;
            class_2680 var10001;
            label128: {
               var33 = new CoreHelper20();
               var33.doubleVal1 = var17 + 0.5;
               var33.doubleVal3 = var18 + 0.5;
               var33.doubleVal2 = mcObj1.field_1724.method_23318() + 0.2;
               double var34 = var33.doubleVal1 - var2;
               double var25 = var33.doubleVal3 - var6;
               double var27 = Math.max(0.4, Math.hypot(var34, var25));
               double var29 = (5.0 + this.field16.nextDouble() * 6.0) * var8;
               var33.doubleVal4 = var34 / var27 * var29;
               var33.doubleVal6 = var25 / var27 * var29;
               var33.doubleVal5 = 4.0 + this.field16.nextDouble() * 7.0;
               var33.floatVal2 = 1.6F + this.field16.nextFloat() * 1.2F;
               var33.floatVal3 = 0.45F + this.field16.nextFloat() * 0.4F;
               var33.floatVal5 = (this.field16.nextFloat() - 0.5F) * 12.0F;
               label127:
               if (this.field8.fn705()) {
                  var10001 = var20;
                  if (var1 != null) {
                     if (var20 == null) {
                        break label127;
                     }

                     var10001 = var20;
                  }

                  if (var1 == null) {
                     break label128;
                  }

                  if (var10001.method_26217() == class_2464.field_11458) {
                     var10001 = var20;
                     break label128;
                  }
               }

               var10001 = null;
            }

            var33.mcObj1 = var10001;
            var33.intVal1 = var21;
            var33.intVal2 = UtilHelper3_2.fn1(this.field15.fn722(), -1, this.field16.nextFloat() * 0.4F);
            var33.field1.set(this.field16.nextFloat() - 0.5F, this.field16.nextFloat() - 0.5F, this.field16.nextFloat() - 0.5F).normalize();
            this.list1.add(var33);
            var11++;
         } while (var1 != null);

         var12 = this.field7.fn719();
         var38 = 0;
      }

      int var31 = var38;

      label104:
      while (true) {
         if (var31 < var12) {
            CoreHelper104 var14 = new CoreHelper104();
            if (var1 != null) {
               var14.field1 = var31 % 4 == 0 ? NetEnum2.field3 : NetEnum2.field12;
               var14.doubleVal1 = var2;
               var14.doubleVal2 = var4;
               var14.doubleVal3 = var6;
               double[] var32 = this.fn6(var31, var12);
               double var16 = this.fn6(6.0, 10.0) * var8;
               var14.doubleVal4 = var32[0] * var16;
               var14.doubleVal5 = var32[1] * var16 + 2.0;
               var14.doubleVal6 = var32[2] * var16;
               var14.floatVal2 = 0.7F + this.field16.nextFloat() * 1.1F;
               var14.floatVal3 = 0.18F + this.field16.nextFloat() * 0.22F;
               var14.floatVal5 = (this.field16.nextFloat() - 0.5F) * 12.0F;
               var14.floatVal6 = this.field16.nextFloat();
               this.list2.add(var14);
               var31++;
               if (var1 != null) {
                  continue;
               }
            } else {
               if (var1 == null) {
                  return;
               }

               if (var1 == null) {
                  break;
               }
            }
         }

         while (true) {
            if (this.list1.size() <= Performance.fn118()) {
               break label104;
            }

            this.list1.remove(0);
            if (var1 == null) {
               return;
            }

            if (var1 == null) {
               break label104;
            }
         }
      }

      label172: {
         boolean var40 = this.field13.fn98("Nothing");
         if (var1 != null) {
            if (var40) {
               return;
            }

            this.fn121();
            if (var1 == null) {
               break label172;
            }

            var40 = this.field13.fn98("Panic + Revive");
         }

         if (!var40) {
            return;
         }
      }

      this.doubleVal3 = UtilHelper1.fn19() + this.field14.fn719();
   }

   private double[] fn6(int var1, int var2) {
      double var3 = 1.0 - 2.0 * (var1 + 0.5) / var2;
      double var5 = Math.sqrt(Math.max(0.0, 1.0 - var3 * var3));
      double var7 = var1 * 2.399963;
      return new double[]{Math.cos(var7) * var5, var3 * 0.6 + 0.3, Math.sin(var7) * var5};
   }

   private double fn6(double var1, double var3) {
      return var1 + this.field16.nextDouble() * (var3 - var1);
   }

   private void fn121() {
      Module[] var10000 = Category.fn120();
      this.list4.clear();
      Module[] var1 = var10000;

      for (Module var3 : SakuraBootstrap.fn624().fn328()) {
         label43: {
            Module var4 = var3;
            if (var1 != null) {
               if (var3 == this) {
                  break label43;
               }

               var4 = var3;
            }

            boolean var5 = var4.fn78();
            if (var1 != null) {
               if (!var5) {
                  break label43;
               }

               var5 = var3.fn273();
            }

            if (var1 != null) {
               if (!var5) {
                  break label43;
               }

               this.list4.add(var3);
            }

            var3.fn1(false, false);
         }

         if (var1 == null) {
            break;
         }
      }
   }

   private void fn122() {
      Module[] var10000 = Category.fn120();
      Iterator var2 = this.list4.iterator();
      Module[] var1 = var10000;

      while (true) {
         if (var2.hasNext()) {
            Module var3 = (Module)var2.next();
            var3.fn1(true, false);
            if (var1 == null) {
               break;
            }

            if (var1 != null) {
               continue;
            }
         }

         this.list4.clear();
         break;
      }
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      Iterator var21 = null;
      Iterator var23 = null;
      float var4 = UtilHelper1.fn18();
      double var5 = UtilHelper1.fn19();
      Quaternionf var7 = new Quaternionf();
      Module[] var10000 = Category.fn120();
      Iterator var8 = this.list1.iterator();
      Module[] var3 = var10000;

      while (true) {
         if (var8.hasNext()) {
            var21 = var8;
            if (var3 == null) {
               break;
            }

            label105: {
               CoreHelper20 var9 = (CoreHelper20)var8.next();
               CoreHelper20 var22 = var9;
               if (var3 != null) {
                  if (!var9.fn1(var4, 16.0F, true)) {
                     var8.remove();
                     if (var3 != null) {
                        break label105;
                     }
                  }

                  var22 = var9;
               }

               float var10 = var22.fn345();
               if (var3 != null) {
                  if (var9.mcObj1 != null) {
                     var7.identity().rotateAxis(var9.floatVal4, var9.field1);
                     WorldFxRenderer.fn1(var9.mcObj1, var9.doubleVal1, var9.doubleVal2, var9.doubleVal3, var9.floatVal3, var7, var9.intVal1);
                     if (var3 != null) {
                        if (!(var10 < 0.6F)) {
                           break label105;
                        }

                        WorldFxRenderer.fn2(
                           NetEnum2.field1,
                           var9.doubleVal1,
                           var9.doubleVal2,
                           var9.doubleVal3,
                           var9.floatVal3 * 2.5F,
                           0.0F,
                           UtilHelper3_2.fn2(var9.intVal2, (0.6F - var10) * 0.5F),
                           true
                        );
                     }

                     if (var3 != null) {
                        break label105;
                     }
                  }

                  var7.identity().rotateAxis(var9.floatVal4, var9.field1);
               }

               WorldFxRenderer.fn1(
                  NetEnum1.OCTAHEDRON,
                  var9.doubleVal1,
                  var9.doubleVal2,
                  var9.doubleVal3,
                  var9.floatVal3,
                  var7,
                  UtilHelper3_2.fn2(var9.intVal2, var10 * 0.5F),
                  UtilHelper3_2.fn2(UtilHelper3_2.fn1(var9.intVal2, -1, 0.4F), var10),
                  Math.max(0.03F, var9.floatVal3 * 0.1F)
               );
            }

            if (var3 != null) {
               continue;
            }
         }

         var21 = this.list2.iterator();
         break;
      }

      Iterator var17 = var21;

      while (true) {
         if (var17.hasNext()) {
            var23 = var17;
            if (var3 == null) {
               break;
            }

            label70: {
               CoreHelper104 var18 = (CoreHelper104)var17.next();
               int var24 = ((var18.fn1(var4, 9.0F, true)) ? 1 : 0);
               if (var3 != null) {
                  if (var24 == 0) {
                     var17.remove();
                     if (var3 != null) {
                        break label70;
                     }
                  }

                  var24 = UtilHelper3_2.fn1(this.field15.fn722(), -8090, var18.floatVal6);
               }

               int var11 = var24;
               WorldFxRenderer.fn2(
                  NetEnum2.field1,
                  var18.doubleVal1,
                  var18.doubleVal2,
                  var18.doubleVal3,
                  var18.floatVal3 * 2.4F,
                  0.0F,
                  UtilHelper3_2.fn2(var11, var18.fn345() * 0.5F),
                  true
               );
               WorldFxRenderer.fn2(
                  var18.field1,
                  var18.doubleVal1,
                  var18.doubleVal2,
                  var18.doubleVal3,
                  var18.floatVal3,
                  var18.floatVal4,
                  UtilHelper3_2.fn2(UtilHelper3_2.fn1(var11, -1, 0.4F), var18.fn345()),
                  true
               );
            }

            if (var3 != null) {
               continue;
            }
         }

         var23 = this.list3.iterator();
         break;
      }

      Iterator var19 = var23;

      while (var19.hasNext()) {
         label108: {
            double[] var20 = (double[])var19.next();
            float var12 = (float)((var5 - var20[3]) / 0.8);
            float var25 = var12;
            float var10001 = 1.0F;
            if (var3 != null) {
               if (var12 >= 1.0F) {
                  var19.remove();
                  if (var3 != null) {
                     break label108;
                  }
               }

               var25 = 1.0F;
               var10001 = var12;
            }

            float var13 = var25 - var10001;
            float var14 = (0.5F + var12 * 9.0F) * this.field5.fn718();
            int var15 = this.field15.fn722();
            WorldFxRenderer.fn1(var20[0], var20[1] + 0.06, var20[2], var14, 0.6F, UtilHelper3_2.fn2(var15, var13 * 0.7F), NetEnum2.field1, 0.0F);
            WorldFxRenderer.fn1(
               var20[0], var20[1] + 0.061, var20[2], var14, 0.15F, UtilHelper3_2.fn2(UtilHelper3_2.fn1(var15, -1, 0.5F), var13), NetEnum2.field2, 0.0F
            );
            float var26 = var12;
            var10001 = 0.35F;
            if (var3 != null) {
               if (!(var12 < 0.35F)) {
                  break label108;
               }

               var26 = 1.0F;
               var10001 = var12 / 0.35F;
            }

            float var16 = var26 - var10001;
            WorldFxRenderer.fn2(
               NetEnum2.field1,
               var20[0],
               var20[1] + 1.0,
               var20[2],
               (2.0F + var12 * 10.0F) * this.field5.fn718(),
               0.0F,
               UtilHelper3_2.fn2(UtilHelper3_2.fn1(-3904, var15, var12), var16 * 0.8F),
               true
            );
         }

         if (var3 == null) {
            break;
         }
      }
   }

   @Override
   public void fn1(class_332 var1, float var2) {
      SelfDestruct var17 = null;
      Module[] var3;
      float var4;
      float var5;
      int var16;
      Module[] var10000 = Category.fn120();
      var4 = var1.method_51421();
      var3 = var10000;
      var5 = var1.method_51443();
      double var6 = UtilHelper1.fn19();
      double var18;
      var16 = (var18 = this.doubleVal1 - 0.0) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
      label36:
      if (var3 != null) {
         if (var16 >= 0) {
            float var8 = (float)(this.field4.fn719() - (var6 - this.doubleVal1));
            float var9 = var8 - (float)Math.floor(var8);
            float var10 = 1.0F - var9;
            int var11 = fn4(25378, 3411337707599650551L);
            float var12 = var5 * (0.12F + 0.08F * var10);
            ConfigHelper1.fn2(var1, 0.0F, 0.0F, var4, var12, 0.0F, UtilHelper3_2.fn2(var11, 0.5F * var10), 0);
            ConfigHelper1.fn2(var1, 0.0F, var5 - var12, var4, var12, 0.0F, 0, UtilHelper3_2.fn2(var11, 0.5F * var10));
            ConfigHelper1.fn1(var1, 0.0F, 0.0F, var4 * 0.2F, var5, 0.0F, UtilHelper3_2.fn2(var11, 0.5F * var10), 0);
            ConfigHelper1.fn1(var1, var4 * 0.8F, 0.0F, var4 * 0.2F, var5, 0.0F, 0, UtilHelper3_2.fn2(var11, 0.5F * var10));
            int var13 = (int)Math.ceil(var8);
            var16 = var13;
            if (var3 == null) {
               break label36;
            }

            if (var13 > 0) {
               float var14 = 3.0F + var10 * 1.5F;
               String var15 = String.valueOf(var13);
               var1.method_51448().pushMatrix();
               var1.method_51448().translate(var4 / 2.0F, var5 * 0.32F);
               var1.method_51448().scale(var14, var14);
               ConfigHelper1.fn3(var1, var15, 0.6F, 0.6F, 12.0F, -1073741824, true);
               ConfigHelper1.fn3(var1, var15, 0.0F, 0.0F, 12.0F, UtilHelper3_2.fn1(-1, var11, var10), true);
               var1.method_51448().popMatrix();
               ConfigHelper1.fn3(var1, "SELF DESTRUCT", var4 / 2.0F, var5 * 0.44F, 9.0F, var11, true);
            }
         }

         var16 = ((this.field11.fn705()) ? 1 : 0);
      }

      label39: {
         if (var3 != null) {
            if (var16 == 0) {
               return;
            }

            var17 = this;
            if (var3 == null) {
               break label39;
            }

            float var19;
            var16 = (var19 = this.floatVal1 - 0.01F) == 0.0F ? 0 : (var19 < 0.0F ? -1 : 1);
         }

         if (var16 <= 0) {
            return;
         }

         var17 = this;
      }

      var17.floatVal1 = this.floatVal1 * (float)Math.exp(-4.5 * UtilHelper1.fn18());
      ConfigHelper1.fn1(var1, 0.0F, 0.0F, var4, var5, 0.0F, UtilHelper3_2.fn2(-2848, Math.min(1.0F, this.floatVal1)));
   }

   static {
      label999: {
      long var0 = 5846771250873197455L;
      long[] var6 = new long[9];
      int var3 = 0;
      String var4 = "ôÊGv©Áô©d\u0088w\u008bÇôo\u009e\u0089\u0016\u0086#\u0080\"h'§tû\u0007!À\"n\u0094é\u008fþÅ\u0098\u0005¾\u0095\u0007î§rã\rXv1\u007f\u0001\u008d\u0002ó;";
      int var5 = "ôÊGv©Áô©d\u0088w\u008bÇôo\u009e\u0089\u0016\u0086#\u0080\"h'§tû\u0007!À\"n\u0094é\u008fþÅ\u0098\u0005¾\u0095\u0007î§rã\rXv1\u007f\u0001\u008d\u0002ó;"
         .length();
      int var2 = 0;
      label44:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
         long var10002 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var13 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var13;
                  if (var2 >= var5) {
                     arr1 = var6;
                     arr2 = new Integer[9];
                     break label999;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label44;
                  }

                  var4 = "µÃIÕH2¼é[eßö&\u000bäÑ";
                  var5 = "µÃIÕH2¼é[eßö&\u000bäÑ".length();
                  var2 = 0;
            }

            int var10 = var2;
            var2 += 8;
            var7 = var4.substring(var10, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
            var10002 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var10003 = 0;
         }
      }
         }
   }

   private static int fn4(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15824;
      if (arr2[var3] == null) {
         arr2[var3] = (int)(arr1[var3] ^ var1);
      }

      return arr2[var3];
   }
}
