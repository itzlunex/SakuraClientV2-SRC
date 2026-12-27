package sakura.module;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import sakura.core.Category;
import sakura.core.CoreHelper7;
import sakura.core.CoreRecord6;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3_2;

public class Footsteps extends ModuleHelper10 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Style", "Prints", "Prints", "Dots", "Stars", "Hearts", "Petals"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Size", 0.4, 0.1, 1.2, 0.01));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Spacing", 0.6, 0.25, 1.5, 0.05));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Lifetime", 3.5, 0.5, 10.0, 0.5, "s"));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Other Players", false));
   private final EventHelper2 field6 = this.fn1(new EventHelper2("Glow", true));
   private final ColorSetting field7 = this.fn1(new ColorSetting("Color", -4608513, true));
   private final Deque<CoreRecord6> field8 = new ArrayDeque<>();
   private final Map<Integer, CoreHelper7> map1 = new HashMap<>();

   public Footsteps() {
      super("Footsteps", "Glowing footprints on the ground", Category.field1, SubCategory.field26);
   }

   @Override
   public String fn84() {
      return this.field1.fn724();
   }

   @Override
   public void fn76() {
      this.field8.clear();
      this.map1.clear();
   }

   @Override
   public void fn75() {
      double var26 = 0.0;
      Module[] var1 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var1 != null) {
         if (mcObj1.field_1687 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      if (var1 != null) {
         if (var10000.field_1724 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      for (class_1657 var3 : var10000.field_1687.method_18456()) {
         if (var1 == null) {
            return;
         }

         label156: {
            label136:
            if (var1 != null) {
               if (var3 != mcObj1.field_1724) {
                  int var22 = ((this.field5.fn705()) ? 1 : 0);
                  if (var1 != null) {
                     if (var22 == 0) {
                        break label156;
                     }

                     if (var1 == null) {
                        break label136;
                     }

                     double var30;
                     var22 = (var30 = var3.method_5858(mcObj1.field_1724) - 2304.0) == 0.0 ? 0 : (var30 < 0.0 ? -1 : 1);
                  }

                  if (var22 > 0) {
                     break label156;
                  }
               }

            }

            CoreHelper7 var4 = this.map1.computeIfAbsent(var3.method_5628(), var1x -> {
               CoreHelper7 var2 = new CoreHelper7();
               var2.doubleVal1 = var3.method_23317();
               var2.doubleVal2 = var3.method_23321();
               return var2;
            });
            if (var1 != null) {
               label99:
               if (var3.method_24828()) {
                  boolean var23 = var3.method_7325();
                  if (var1 != null) {
                     if (var23) {
                        break label99;
                     }

                     var23 = var3.method_5767();
                  }

                  label159: {
                     if (var1 != null) {
                        if (var23) {
                           break label99;
                        }

                        if (var1 == null) {
                           break label159;
                        }

                        var23 = var3.method_5799();
                     }

                     if (var23) {
                        break label99;
                     }
                  }

                  label161: {
                     double var7;
                     double var9;
                     double var10001;
                     label162: {
                        double var5 = var3.method_23317() - var4.doubleVal1;
                        var7 = var3.method_23321() - var4.doubleVal2;
                        var9 = Math.sqrt(var5 * var5 + var7 * var7);
                        double var31;
                        int var25 = (var31 = var9 - this.field3.fn718()) == 0.0 ? 0 : (var31 < 0.0 ? -1 : 1);
                        if (var1 != null) {
                           if (var25 < 0) {
                              break label161;
                           }

                           var26 = var9;
                           var10001 = 4.0;
                           if (var1 == null) {
                              break label162;
                           }

                           double var32;
                           var25 = (var32 = var9 - 4.0) == 0.0 ? 0 : (var32 < 0.0 ? -1 : 1);
                        }

                        if (var25 > 0) {
                           var4.doubleVal1 = var3.method_23317();
                           var4.doubleVal2 = var3.method_23321();
                           if (var1 != null) {
                              break label161;
                           }
                        }

                        var26 = var5;
                        var10001 = var9;
                     }

                     double var11 = var26 / var10001;
                     double var13 = var7 / var9;
                     float var15 = (float)Math.atan2(var11, -var13);
                     int var27 = ((var4.flag1) ? 1 : 0);
                     if (var1 != null) {
                        var27 = var4.flag1 ? 1 : -1;
                     }

                     double var16 = var27 * 0.14 * this.field2.fn718() / 0.4;
                     boolean var29 = var4.flag1;
                     if (var1 != null) {
                        var29 = !var4.flag1;
                     }

                     var4.flag1 = var29;
                     double var18 = UtilHelper1.fn19();
                     this.field8
                        .addLast(
                           new CoreRecord6(
                              var3.method_23317() - var13 * var16,
                              var3.method_23318() + 0.015,
                              var3.method_23321() + var11 * var16,
                              var15,
                              var18,
                              (float)(var18 * 0.15 % 1.0)
                           )
                        );
                     var4.doubleVal1 = var3.method_23317();
                     var4.doubleVal2 = var3.method_23321();
                  }

                  if (var1 != null) {
                     break label156;
                  }
               }

               var4.doubleVal1 = var3.method_23317();
            }

            var4.doubleVal2 = var3.method_23321();
         }

         if (var1 == null) {
            break;
         }
      }

      int var20 = Math.min(600, Performance.fn118());

      while (this.field8.size() > var20) {
         this.field8.pollFirst();
         if (var1 == null) {
            return;
         }

         if (var1 == null) {
            break;
         }
      }

      Map var28 = this.map1;
      if (var1 != null) {
         if (this.map1.size() <= 128) {
            return;
         }

         var28 = this.map1;
      }

      var28.clear();
   }

   private NetEnum2 fn138() {
      int var4;
      Module[] var10000 = Category.fn120();
      String var2 = this.field1.fn724();
      Module[] var1 = var10000;
      byte var3 = -1;
      var4 = var2.hashCode();
      label51:
      if (var1 != null) {
         switch (var4) {
            case 2136170:
               var4 = ((var2.equals("Dots")) ? 1 : 0);
               if (var1 == null) {
                  break label51;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 0;
               if (var1 != null) {
                  break;
               }
            case 80204865:
               var4 = ((var2.equals("Stars")) ? 1 : 0);
               if (var1 == null) {
                  break label51;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 1;
               if (var1 != null) {
                  break;
               }
            case -2137389811:
               var4 = ((var2.equals("Hearts")) ? 1 : 0);
               if (var1 == null) {
                  break label51;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 2;
               if (var1 != null) {
                  break;
               }
            case -1907807159:
               var4 = ((var2.equals("Petals")) ? 1 : 0);
               if (var1 == null) {
                  break label51;
               }

               if (var4 != 0) {
                  var3 = 3;
               }
         }

         var4 = var3;
      }
      return switch (var4) {
         case 0 -> NetEnum2.field2;
         case 1 -> NetEnum2.field3;
         case 2 -> NetEnum2.field4;
         case 3 -> NetEnum2.field8;
         default -> NetEnum2.field18;
      };
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      Module[] var3;
      double var4;
      float var6;
      NetEnum2 var7;
      float var9;
      boolean var16;
      label57: {
         label61: {
            Module[] var10000 = Category.fn120();
            var4 = UtilHelper1.fn19();
            var6 = this.field4.fn718();
            var3 = var10000;
            var7 = this.fn138();
            boolean var8 = var7 == NetEnum2.field18;
            var9 = this.field2.fn718() * (var8 ? 1.0F : 0.6F);
            var16 = this.field6.fn705();
            if (var3 != null) {
               if (!var16) {
                  break label61;
               }

               var16 = Performance.fn81();
            }

            if (var3 == null) {
               break label57;
            }

            if (var16) {
               var16 = true;
               break label57;
            }
         }

         var16 = false;
      }

      boolean var10 = var16;
      Iterator var11 = this.field8.iterator();

      while (var11.hasNext()) {
         label63: {
            CoreRecord6 var12 = (CoreRecord6)var11.next();
            float var13 = (float)((var4 - var12.doubleVal4()) / var6);
            float var17 = var13;
            float var10001 = 1.0F;
            if (var3 != null) {
               if (var13 >= 1.0F) {
                  var11.remove();
                  if (var3 != null) {
                     break label63;
                  }
               }

               var17 = Math.min(1.0F, var13 / 0.05F);
               var10001 = 1.0F - var13 * var13;
            }

            float var14 = var17 * var10001;
            int var15 = this.field7.fn50(var12.floatVal2());
            if (var10) {
               WorldFxRenderer.fn3(
                  NetEnum2.field1,
                  var12.doubleVal1(),
                  var12.doubleVal2() - 0.002,
                  var12.doubleVal3(),
                  var9 * 1.8F,
                  0.0F,
                  UtilHelper3_2.fn2(var15, var14 * 0.3F),
                  true
               );
            }

            WorldFxRenderer.fn3(
               var7,
               var12.doubleVal1(),
               var12.doubleVal2(),
               var12.doubleVal3(),
               var9,
               var12.floatVal1(),
               UtilHelper3_2.fn2(UtilHelper3_2.fn1(var15, -1, 0.25F), var14 * 0.85F),
               true
            );
         }

         if (var3 == null) {
            break;
         }
      }
   }
}
