package sakura.core;

import net.minecraft.class_332;
import org.lwjgl.glfw.GLFW;
import sakura.config.ConfigHelper1;
import sakura.event.EventHelper2;
import sakura.math.SakuraBootstrap;
import sakura.module.Module;
import sakura.net.SubCategory;

public class KeystrokesHud extends CoreHelper53 {
   private final EventHelper2 field1 = this.fn1(new EventHelper2("Show Mouse", true));
   private final EventHelper2 field2 = this.fn1(new EventHelper2("Show Space", true));

   public KeystrokesHud() {
      super("Keystrokes", "Display movement keys, Space and mouse buttons", SubCategory.field10, 0.0F, 0.35F);
   }

   @Override
   public void fn1(class_332 var1, float var2, boolean var3) {
      boolean var23 = false;
      float var20;
      KeystrokesHud var22;
      label53: {
         float var5 = 24.0F;
         Module[] var10000 = Category.fn120();
         float var6 = 3.0F;
         Module[] var4 = var10000;
         float var7 = var5 * 3.0F + var6 * 2.0F;
         var20 = 0.0F;
         boolean var9 = this.fn11(mcObj1.field_1690.field_1894.method_1434());
         boolean var10 = this.fn11(mcObj1.field_1690.field_1881.method_1434());
         boolean var11 = this.fn11(mcObj1.field_1690.field_1913.method_1434());
         boolean var12 = this.fn11(mcObj1.field_1690.field_1849.method_1434());
         boolean var13 = this.fn11(mcObj1.field_1690.field_1903.method_1434());
         this.fn1(var1, var5 + var6, var20, var5, var5, "W", var9);
         var20 += var5 + var6;
         this.fn1(var1, 0.0F, var20, var5, var5, "A", var11);
         this.fn1(var1, var5 + var6, var20, var5, var5, "S", var10);
         this.fn1(var1, (var5 + var6) * 2.0F, var20, var5, var5, "D", var12);
         var20 += var5 + var6;
         boolean var21 = this.field2.fn705();
         if (var4 != null) {
            if (var21) {
               this.fn1(var1, 0.0F, var20, var7, 15.0F, "___", var13);
               var20 += 15.0F + var6;
            }

            var22 = this;
            if (var4 == null) {
               break label53;
            }

            var21 = this.field1.fn705();
         }

         if (var21) {
            long var14;
            var14 = mcObj1.method_22683().method_4490();
            var23 = var3;
            label37:
            if (var4 != null) {
               if (!var3) {
                  var23 = ((GLFW.glfwGetMouseButton(var14, 0)) != 0);
                  if (var4 == null) {
                     break label37;
                  }

                  if (!var23) {
                     var23 = (0 != 0);
                     break label37;
                  }
               }

               var23 = (1 != 0);
            }

            int var16 = ((var23) ? 1 : 0);
            int var24 = GLFW.glfwGetMouseButton(var14, 1);
            if (var4 != null) {
               var24 = var24 == 1 ? 1 : 0;
            }

            int var17 = var24;
            float var18 = (var7 - var6) / 2.0F;
            this.fn1(var1, 0.0F, var20, var18, 14.0F, "LMB", (var16 != 0));
            this.fn1(var1, var18 + var6, var20, var18, 14.0F, "RMB", (var17 != 0));
            var20 += 14.0F;
         }

         this.floatVal6 = var7;
         var22 = this;
      }

      var22.floatVal7 = var20;
   }

   private boolean fn11(boolean var1) {
      return var1;
   }

   private void fn1(class_332 var1, float var2, float var3, float var4, float var5, String var6, boolean var7) {
      Module[] var8 = Category.fn120();
      if (var8 != null) {
         if (var7) {
            int var9 = SakuraBootstrap.fn625().fn49(var2 * 0.01F);
            int var10 = SakuraBootstrap.fn625().fn49(var2 * 0.01F + 0.5F);
            ConfigHelper1.fn1(var1, var2, var3, var4, var5, 5.0F, var9, var10);
            ConfigHelper1.fn3(var1, var6, var2 + var4 / 2.0F, var3 + var5 / 2.0F, 7.0F, -15461353, true);
            if (var8 != null) {
               return;
            }
         }

         ConfigHelper1.fn1(var1, var2, var3, var4, var5, 5.0F, -14540249);
         ConfigHelper1.fn1(var1, var2, var3, var4, var5, 5.0F, 0.8F, -14277076);
      }

      ConfigHelper1.fn3(var1, var6, var2 + var4 / 2.0F, var3 + var5 / 2.0F, 7.0F, -5855570, false);
   }
}
