package sakura.core;

import java.util.Locale;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_638;
import net.minecraft.class_746;
import sakura.config.ConfigHelper1;
import sakura.event.EventHelper2;
import sakura.module.Module;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.screen.GuiBlurController;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3_2;

public class DeathPointHud extends CoreHelper4 {
   private final EventHelper2 field1 = this.fn1(new EventHelper2("Show Beam", true));
   private final EventHelper2 field2 = this.fn1(new EventHelper2("Clear Point", false));
   private boolean flag1;
   private double doubleVal1;
   private double doubleVal2;
   private double doubleVal3;
   private String str1 = "";
   private boolean flag2;

   public DeathPointHud() {
      super("Death Point", "Mark the location of your last death", SubCategory.field20, 0.0F, 0.8F);
   }

   @Override
   public void fn75() {
      DeathPointHud var5 = null;
      Module[] var1;
      label49: {
         var1 = Category.fn120();
         EventHelper2 var10000 = this.field2;
         if (var1 != null) {
            if (!this.field2.fn705()) {
               break label49;
            }

            var10000 = this.field2;
         }

         var10000.fn4(false);
         this.flag1 = false;
      }

      class_310 var3 = mcObj1;
      if (var1 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var3 = mcObj1;
      }

      if (var1 != null) {
         if (var3.field_1687 == null) {
            return;
         }

         var3 = mcObj1;
      }

      boolean var2;
      label32: {
         label31: {
            var2 = var3.field_1724.method_29504();
            boolean var4 = var2;
            if (var1 != null) {
               if (!var2) {
                  break label31;
               }

               var5 = this;
               if (var1 == null) {
                  break label32;
               }

               var4 = this.flag2;
            }

            if (!var4) {
               this.flag1 = true;
               this.doubleVal1 = mcObj1.field_1724.method_23317();
               this.doubleVal2 = mcObj1.field_1724.method_23318();
               this.doubleVal3 = mcObj1.field_1724.method_23321();
               this.str1 = mcObj1.field_1687.method_27983().method_29177().toString();
            }
         }

         var5 = this;
      }

      var5.flag2 = var2;
   }

   private boolean fn279() {
      Module[] var1 = Category.fn120();
      if (this.flag1) {
         class_638 var10000 = mcObj1.field_1687;
         if (var1 != null) {
            if (mcObj1.field_1687 == null) {
               return false;
            }

            var10000 = mcObj1.field_1687;
         }

         boolean var2 = var10000.method_27983().method_29177().toString().equals(this.str1);
         if (var1 == null) {
            return var2;
         }

         if (var2) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      Module[] var3 = Category.fn120();
      boolean var10000 = this.fn273();
      if (var3 != null) {
         if (!var10000) {
            return;
         }

         var10000 = this.field1.fn705();
      }

      if (var3 != null) {
         if (!var10000) {
            return;
         }

         var10000 = this.fn279();
      }

      if (var10000) {
         class_746 var8 = mcObj1.field_1724;
         if (var3 != null) {
            if (mcObj1.field_1724 == null) {
               return;
            }

            var8 = mcObj1.field_1724;
         }

         if (!(var8.method_5649(this.doubleVal1, this.doubleVal2, this.doubleVal3) < 9.0)) {
            float var4 = UtilHelper1.fn20();
            int var5 = GuiBlurController.fn44(0.3F);
            WorldFxRenderer.fn2(
               this.doubleVal1, this.doubleVal2, this.doubleVal3, this.doubleVal1, this.doubleVal2 + 40.0, this.doubleVal3, 0.3F, UtilHelper3_2.fn2(var5, 0.5F)
            );
            WorldFxRenderer.fn3(
               NetEnum2.field10, this.doubleVal1, this.doubleVal2 + 0.05, this.doubleVal3, 2.2F, var4 * 0.8F, UtilHelper3_2.fn2(var5, 0.8F), true
            );
            double var6 = Math.sin(var4 * 2.0F) * 0.25;
            WorldFxRenderer.fn2(
               NetEnum2.field1, this.doubleVal1, this.doubleVal2 + 1.6 + var6, this.doubleVal3, 2.4F, 0.0F, UtilHelper3_2.fn2(var5, 0.4F), true
            );
            WorldFxRenderer.fn2(
               NetEnum2.field11,
               this.doubleVal1,
               this.doubleVal2 + 1.6 + var6,
               this.doubleVal3,
               0.9F,
               (float)Math.sin(var4) * 0.1F,
               UtilHelper3_2.fn2(UtilHelper3_2.fn1(var5, -1, 0.5F), 0.95F),
               true
            );
         }
      }
   }

   @Override
   public void fn1(class_332 var1, float var2, boolean var3) {
      DeathPointHud var13 = null;
      String var14 = null;
      Module[] var4;
      boolean var10000;
      var4 = Category.fn120();
      var10000 = this.flag1;
      label77:
      if (var4 != null) {
         if (!this.flag1) {
            var10000 = var3;
            if (var4 == null) {
               break label77;
            }

            if (!var3) {
               this.floatVal6 = 80.0F;
               this.floatVal7 = 18.0F;
               if (var4 != null) {
                  return;
               }
            }
         }

         var10000 = var3;
      }

      String var5;
      String var6;
      label81: {
         label66:
         if (var4 != null) {
            if (!var10000) {
               var10000 = this.fn279();
               if (var4 == null) {
                  break label66;
               }

               label62:
               if (var10000) {
                  class_746 var11 = mcObj1.field_1724;
                  if (var4 != null) {
                     if (mcObj1.field_1724 == null) {
                        break label62;
                     }

                     var11 = mcObj1.field_1724;
                  }

                  double var7 = Math.sqrt(var11.method_5649(this.doubleVal1, this.doubleVal2, this.doubleVal3));
                  var5 = var7 >= 1000.0 ? String.format(Locale.ROOT, "%.1fkm", var7 / 1000.0) : String.format(Locale.ROOT, "%.0fm", var7);
                  var6 = String.format(Locale.ROOT, "%.0f  %.0f  %.0f", this.doubleVal1, this.doubleVal2, this.doubleVal3);
                  if (var4 != null) {
                     break label81;
                  }
               }
            }

            var10000 = var3;
         }

         label52: {
            label83: {
               var5 = var10000 ? "123m" : "?";
               var10000 = var3;
               if (var4 != null) {
                  if (var3) {
                     var14 = "100  64  -200";
                     break label52;
                  }

                  var13 = this;
                  if (var4 == null) {
                     break label83;
                  }

                  var10000 = this.str1.isEmpty();
               }

               if (var10000) {
                  var14 = "another dimension";
                  break label52;
               }

               var13 = this;
            }

            var14 = var13.str1;
         }

         var6 = var14;
      }

      float var10 = Math.max(
         110.0F, Math.max(ConfigHelper1.fn1("Death", 6.5F, true) + ConfigHelper1.fn1(var5, 6.5F, false), ConfigHelper1.fn1(var6, 6.5F, false)) + 26.0F
      );
      float var8 = 11.0F;
      float var9 = var8 * 2.0F + 6.0F;
      fn1(var1, 0.0F, 0.0F, var10, var9);
      ConfigHelper1.fn1(var1, SubCategory.field20, 6.0F, 5.0F, 8.0F, GuiBlurController.fn44(0.0F));
      ConfigHelper1.fn2(var1, "Death", 18.0F, 3.0F + var8 / 2.0F, 6.5F, -5855570, true);
      ConfigHelper1.fn4(var1, var5, var10 - 7.0F, 3.0F + var8 / 2.0F, 6.5F, -1, true);
      ConfigHelper1.fn2(var1, var6, 7.0F, 3.0F + var8 + var8 / 2.0F, 6.5F, -5855570, false);
      this.floatVal6 = var10;
      this.floatVal7 = var9;
   }
}
