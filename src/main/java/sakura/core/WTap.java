package sakura.core;

import net.minecraft.class_1297;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3675;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;
import org.lwjgl.glfw.GLFW;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.net.SubCategory;

public final class WTap extends CoreHelper55 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Release", 120.0, 50.0, 500.0, 10.0, "ms"));
   private final EventHelper2 field2 = this.fn1(new EventHelper2("Only Sprinting", true));
   private long longVal1;
   private boolean flag1;

   public WTap() {
      super("W-Tap", "Resets your sprint with a short forward-key release", SubCategory.field19);
   }

   @Override
   public void fn3(class_1297 var1) {
      boolean var10000 = false;
      Module[] var2 = Category.fn120();
      if (CoreHelper76.fn293() != null && CoreHelper76.fn292().field_1690 != null) {
         class_304 var3;
         label34: {
            var10000 = this.field2.fn705();
            label28:
            if (var2 != null) {
               if (var10000) {
                  var10000 = CoreHelper76.fn293().method_5624();
                  if (var2 == null) {
                     break label28;
                  }

                  if (!var10000) {
                     return;
                  }
               }

               var3 = CoreHelper76.fn292().field_1690.field_1894;
               if (var2 == null) {
                  break label34;
               }

               var10000 = var3.method_1434();
            }

            if (!var10000) {
               return;
            }

            var3 = CoreHelper76.fn292().field_1690.field_1894;
         }

         var3.method_23481(false);
         this.flag1 = true;
         this.longVal1 = System.currentTimeMillis() + (long)this.field1.fn718();
      }
   }

   @Override
   public void fn75() {
      Module[] var1 = Category.fn120();
      int var10000 = ((this.flag1) ? 1 : 0);
      if (var1 != null) {
         if (!this.flag1) {
            return;
         }

         long var2;
         var10000 = (var2 = System.currentTimeMillis() - this.longVal1) == 0L ? 0 : (var2 < 0L ? -1 : 1);
      }

      if (var10000 >= 0) {
         if (CoreHelper76.fn292().field_1690 != null) {
            this.fn74();
         }

         this.flag1 = false;
      }
   }

   private void fn74() {
      class_304 var9 = null;
      Module[] var10000 = Category.fn120();
      class_310 var2 = CoreHelper76.fn292();
      class_304 var3 = var2.field_1690.field_1894;
      Module[] var1 = var10000;
      class_310 var7 = var2;
      if (var1 != null) {
         if (var2.field_1755 != null) {
            return;
         }

         var7 = var2;
      }

      label76: {
         boolean var8 = var7.method_1569();
         if (var1 != null) {
            if (!var8) {
               return;
            }

            var9 = var3;
            if (var1 == null) {
               break label76;
            }

            var8 = var3.method_1415();
         }

         if (var8) {
            return;
         }

         var9 = var3;
      }

      class_306 var5;
      int var6;
      label78: {
         String var4 = var9.method_1428();
         var5 = class_3675.method_15981(var4);
         var6 = var5.method_1444();
         int var10 = ((var4.startsWith("key.mouse.")) ? 1 : 0);
         if (var1 != null) {
            if (var10 == 0) {
               break label78;
            }

            var10 = var6;
         }

         if (var1 != null) {
            if (var10 < 0) {
               break label78;
            }

            var10 = var6;
         }

         if (var10 <= 7) {
            int var10001 = GLFW.glfwGetMouseButton(var2.method_22683().method_4490(), var6);
            if (var1 != null) {
               var10001 = var10001 == 1 ? 1 : 0;
            }

            var3.method_23481(var10001 != 0);
            if (var1 != null) {
               return;
            }
         }
      }

      if (var5.method_1442() == class_307.field_1668) {
         int var11 = var6;
         short var12 = 32;
         if (var1 != null) {
            if (var6 < 32) {
               return;
            }

            var11 = var6;
            var12 = 348;
         }

         if (var11 <= var12) {
            var3.method_23481(class_3675.method_15987(var2.method_22683(), var6));
         }
      }
   }

   @Override
   public void fn76() {
      Module[] var1 = Category.fn120();
      WTap var10000 = this;
      if (var1 != null) {
         if (this.flag1 && CoreHelper76.fn292().field_1690 != null) {
            this.fn74();
         }

         var10000 = this;
      }

      var10000.flag1 = false;
   }
}
