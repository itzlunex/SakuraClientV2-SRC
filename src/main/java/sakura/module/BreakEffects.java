package sakura.module;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3620;
import org.joml.Quaternionf;
import sakura.core.Category;
import sakura.core.CoreHelper104;
import sakura.core.CoreHelper26;
import sakura.core.CoreRecord1;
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

public class BreakEffects extends ModuleHelper30 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Style", "Shards", "Shards", "Sparkles", "Both"));
   private final EventHelper3 field2 = this.fn1(new EventHelper3("Colors", "Block", "Block", "Theme"));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Count", 12.0, 2.0, 40.0, 1.0));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Size", 0.2, 0.05, 0.6, 0.01));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Lifetime", 1.0, 0.3, 3.0, 0.1, "s"));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Gravity", 0.6, 0.0, 3.0, 0.05));
   private final EventHelper2 field7 = this.fn1(new EventHelper2("Outline Pulse", true));
   private final EventHelper2 field8 = this.fn1(new EventHelper2("Glow", true));
   private final ColorSetting field9 = this.fn1(new ColorSetting("Color", -4608513, true));
   private final List<CoreHelper26> list1 = new ArrayList<>();
   private final List<CoreRecord1> list2 = new ArrayList<>();
   private final Random field10 = new Random();

   public BreakEffects() {
      super("Break Effects", "Fragments and outlines when breaking blocks", Category.field1, SubCategory.field24);
   }

   @Override
   public void fn76() {
      this.list1.clear();
      this.list2.clear();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void fn3(class_2338 var1, class_2680 var2) {
      Module[] var3 = Category.fn120();
      if (this.fn273() && mcObj1.field_1687 != null) {
         int var4;
         int var10000;
         var4 = this.field9.fn50(this.field10.nextFloat());
         var10000 = ((this.field2.fn98("Block")) ? 1 : 0);
         label105:
         if (var3 != null) {
            if (var10000 != 0) {
               var10000 = ((UtilHelper3.fn28()) ? 1 : 0);
               if (var3 == null) {
                  break label105;
               }

               label111:
               if (var10000 == 0) {
                  class_3620 var5 = var2.method_26205(mcObj1.field_1687, var1);
                  class_3620 var14 = var5;
                  if (var3 != null) {
                     if (var5 == null) {
                        break label111;
                     }

                     var14 = var5;
                  }

                  var10000 = var14.field_16011;
                  if (var3 == null) {
                     break label105;
                  }

                  if (var14.field_16011 != 0) {
                     var4 = UtilHelper3_2.fn3(0xFF000000 | var5.field_16011, 0.15F);
                  }
               }
            }

            var10000 = ((this.field7.fn705()) ? 1 : 0);
         }

         if (var3 != null) {
            if (var10000 != 0) {
               this.list2.add(new CoreRecord1(var1.method_10062(), var4, UtilHelper1.fn19()));
            }

            var10000 = 0;
         }

         int var13 = var10000;

         while (var13 < this.field3.fn719()) {
            CoreHelper26 var6 = new CoreHelper26();
            if (var3 != null) {
               int var10001;
               var10001 = ((this.field1.fn98("Shards")) ? 1 : 0);
               label76:
               if (var3 != null) {
                  label81:
                  if (var10001 == 0) {
                     label126: {
                        var10001 = ((this.field1.fn98("Both")) ? 1 : 0);
                        if (var3 != null) {
                           if (var10001 == 0) {
                              break label126;
                           }

                           var10001 = var13 % 2;
                        }

                        if (var3 == null) {
                           break label76;
                        }

                        if (var10001 == 0) {
                           break label81;
                        }
                     }

                     var10001 = 0;
                     break label76;
                  }

                  var10001 = 1;
               }

               label71: {
                  label127: {
                     var6.flag1 = (var10001 != 0);
                     ((CoreHelper104)var6).field1 = var13 % 3 == 0 ? NetEnum2.field3 : NetEnum2.field12;
                     var6.doubleVal1 = var1.method_10263() + 0.5 + (this.field10.nextDouble() - 0.5) * 0.7;
                     var6.doubleVal2 = var1.method_10264() + 0.5 + (this.field10.nextDouble() - 0.5) * 0.7;
                     var6.doubleVal3 = var1.method_10260() + 0.5 + (this.field10.nextDouble() - 0.5) * 0.7;
                     double var7 = var6.doubleVal1 - (var1.method_10263() + 0.5);
                     double var9 = var6.doubleVal3 - (var1.method_10260() + 0.5);
                     double var11 = 1.5 + this.field10.nextDouble() * 2.5;
                     var6.doubleVal4 = var7 * var11 * 2.2 + (this.field10.nextDouble() - 0.5);
                     var6.doubleVal6 = var9 * var11 * 2.2 + (this.field10.nextDouble() - 0.5);
                     var6.doubleVal5 = 1.5 + this.field10.nextDouble() * 2.5;
                     var6.floatVal2 = this.field5.fn718() * (0.7F + this.field10.nextFloat() * 0.6F);
                     var6.floatVal3 = this.field4.fn718() * (0.5F + this.field10.nextFloat() * 0.9F);
                     var6.floatVal4 = this.field10.nextFloat() * 6.28F;
                     var6.floatVal5 = (this.field10.nextFloat() - 0.5F) * 12.0F;
                     var6.floatVal6 = this.field10.nextFloat();
                     var10001 = ((this.field2.fn98("Block")) ? 1 : 0);
                     if (var3 != null) {
                        if (var10001 == 0) {
                           break label127;
                        }

                        var10001 = ((UtilHelper3.fn28()) ? 1 : 0);
                     }

                     if (var3 == null) {
                        break label71;
                     }

                     if (var10001 == 0) {
                        var10001 = UtilHelper3_2.fn1(var4, -1, this.field10.nextFloat() * 0.3F);
                        break label71;
                     }
                  }

                  var10001 = 0;
               }

               var6.intVal1 = var10001;
               var6.field1.set(this.field10.nextFloat() - 0.5F, this.field10.nextFloat() - 0.5F, this.field10.nextFloat() - 0.5F).normalize();
               this.list1.add(var6);
               var13++;
               if (var3 == null) {
                  break;
               }
            } else {
               if (var3 == null) {
                  return;
               }
               break;
            }
         }

         while (this.list1.size() > Performance.fn118()) {
            this.list1.remove(0);
            if (var3 == null) {
               return;
            }
         }
      }
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      Module[] var3;
      float var4;
      boolean var20;
      label96: {
         label99: {
            Module[] var10000 = Category.fn120();
            var4 = UtilHelper1.fn18();
            var3 = var10000;
            var20 = this.field8.fn705();
            if (var3 != null) {
               if (!var20) {
                  break label99;
               }

               var20 = Performance.fn81();
            }

            if (var3 == null) {
               break label96;
            }

            if (var20) {
               var20 = (1 != 0);
               break label96;
            }
         }

         var20 = (0 != 0);
      }

      boolean var5 = (var20 );
      double var6 = UtilHelper1.fn19();
      Iterator var8 = this.list2.iterator();

      while (var8.hasNext()) {
         label81: {
            CoreRecord1 var9 = (CoreRecord1)var8.next();
            float var10 = (float)((var6 - var9.doubleVal1()) / 0.5);
            float var21 = var10;
            float var10001 = 1.0F;
            if (var3 != null) {
               if (var10 >= 1.0F) {
                  var8.remove();
                  if (var3 != null) {
                     break label81;
                  }
               }

               var21 = 1.0F;
               var10001 = var10;
            }

            float var11 = var21 - var10001;
            double var12 = 0.02 + var10 * 0.12;
            class_2338 var14 = var9.mcObj1();
            int var15 = var9.intVal1();
            WorldFxRenderer.fn1(
               var14.method_10263() - var12,
               var14.method_10264() - var12,
               var14.method_10260() - var12,
               var14.method_10263() + 1 + var12,
               var14.method_10264() + 1 + var12,
               var14.method_10260() + 1 + var12,
               UtilHelper3_2.fn2(var15, var11 * 0.18F),
               UtilHelper3_2.fn2(var15, var11 * 0.12F),
               UtilHelper3_2.fn2(UtilHelper3_2.fn1(var15, -1, 0.4F), var11),
               0.03F
            );
         }

         if (var3 == null) {
            break;
         }
      }

      Quaternionf var16 = new Quaternionf();
      Iterator var17 = this.list1.iterator();

      while (var17.hasNext()) {
         label102: {
            CoreHelper26 var18 = (CoreHelper26)var17.next();
            CoreHelper26 var22 = var18;
            if (var3 != null) {
               if (!var18.fn1(var4, this.field6.fn718() * 9.8F * 0.5F, true)) {
                  var17.remove();
                  if (var3 != null) {
                     break label102;
                  }
               }

               var22 = var18;
            }

            float var19 = var22.fn345();
            var20 = (var18.intVal1 != 0);
            if (var3 != null) {
               var20 = ((var18.intVal1 != 0 ? var18.intVal1 : this.field9.fn50(var18.floatVal6)) != 0);
            }

            int var13 = ((var20) ? 1 : 0);
            boolean var24 = var18.flag1;
            if (var3 != null) {
               if (var18.flag1) {
                  var16.identity().rotateAxis(var18.floatVal4, var18.field1);
                  if (var3 != null) {
                     if (var5) {
                        WorldFxRenderer.fn2(
                           NetEnum2.field1,
                           var18.doubleVal1,
                           var18.doubleVal2,
                           var18.doubleVal3,
                           var18.floatVal3 * 2.4F,
                           0.0F,
                           UtilHelper3_2.fn2(var13, var19 * 0.28F),
                           true
                        );
                     }

                     WorldFxRenderer.fn1(
                        NetEnum1.OCTAHEDRON,
                        var18.doubleVal1,
                        var18.doubleVal2,
                        var18.doubleVal3,
                        var18.floatVal3,
                        var16,
                        UtilHelper3_2.fn2(var13, var19 * 0.35F),
                        UtilHelper3_2.fn2(UtilHelper3_2.fn1(var13, -1, 0.45F), var19),
                        Math.max(0.02F, var18.floatVal3 * 0.12F)
                     );
                  }

                  if (var3 != null) {
                     break label102;
                  }
               }

               var24 = var5;
            }

            if (var24) {
               WorldFxRenderer.fn2(
                  NetEnum2.field1,
                  var18.doubleVal1,
                  var18.doubleVal2,
                  var18.doubleVal3,
                  var18.floatVal3 * 2.2F,
                  0.0F,
                  UtilHelper3_2.fn2(var13, var19 * 0.35F),
                  true
               );
            }

            WorldFxRenderer.fn2(
               ((CoreHelper104)var18).field1, var18.doubleVal1, var18.doubleVal2, var18.doubleVal3, var18.floatVal3, var18.floatVal4, UtilHelper3_2.fn2(var13, var19), true
            );
         }

         if (var3 == null) {
            break;
         }
      }
   }
}
