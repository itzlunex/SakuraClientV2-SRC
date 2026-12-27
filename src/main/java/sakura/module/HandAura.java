package sakura.module;

import net.minecraft.class_310;
import sakura.core.Category;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;
import sakura.screen.GuiBlurController;

public final class HandAura extends Module {
   public static HandAura field1;
   public final NumberSetting field2 = this.fn1(new NumberSetting("Glow size", 10.0, 2.0, 36.0, 1.0));
   public final NumberSetting field3 = this.fn1(new NumberSetting("Intensity", 1.0, 0.0, 3.0, 0.05));
   public final NumberSetting field4 = this.fn1(new NumberSetting("Softness", 0.6, 0.05, 1.0, 0.05));
   public final EventHelper3 field5 = this.fn1(new EventHelper3("Color mode", "Follow theme", "Follow theme", "Custom", "Gradient from theme"));
   public final ColorSetting field6 = this.fn1(new ColorSetting("Custom color", -27734, false));
   public final EventHelper3 field7 = this.fn1(new EventHelper3("Animation", "Static", "Static", "Pulse", "Breathe"));
   public final NumberSetting field8 = this.fn1(new NumberSetting("Speed", 1.0, 0.1, 4.0, 0.1));
   public final EventHelper2 field9 = this.fn1(new EventHelper2("Only when holding item", false));

   public HandAura() {
      super("Hand Aura", "Trace the edge of your hand and held item with a soft light.", Category.field1, SubCategory.field2);
      field1 = this;
      this.field6.fn1(() -> this.field5.fn98("Custom"));
   }

   public boolean fn81() {
      Module[] var1 = Category.fn120();
      if (this.fn273()) {
         class_310 var10000 = mcObj1;
         if (var1 != null) {
            if (mcObj1.field_1724 == null) {
               return false;
            }

            var10000 = mcObj1;
         }

         if (var10000.field_1687 != null) {
            boolean var2 = this.field9.fn705();
            if (var1 == null) {
               return var2;
            }

            if (!var2) {
               return true;
            }

            boolean var3 = mcObj1.field_1724.method_6047().method_7960();
            if (var1 == null) {
               return var3;
            }

            if (!var3) {
               return true;
            }

            boolean var4 = mcObj1.field_1724.method_6079().method_7960();
            if (var1 == null) {
               return var4;
            }

            if (!var4) {
               return true;
            }
         }
      }

      return false;
   }

   public int fn6(boolean var1) {
      Module[] var2 = Category.fn120();
      boolean var10000 = this.field5.fn98("Custom");
      if (var2 != null) {
         if (var10000) {
            return this.field6.fn722();
         }

         var10000 = var1;
      }

      if (var2 != null) {
         if (!var10000) {
            return GuiBlurController.fn44(0.0F);
         }

         var10000 = this.field5.fn98("Gradient from theme");
      }

      return var10000 ? GuiBlurController.fn44(0.5F) : GuiBlurController.fn44(0.0F);
   }

   public float fn87() {
      Module[] var10000 = Category.fn120();
      double var2 = System.nanoTime() * 1.0E-9 * this.field8.fn718();
      Module[] var1 = var10000;
      float var4 = this.field3.fn718();
      float var10001;
      if (this.field7.fn98("Static")) {
         var10001 = 1.0F;
      } else {
         int var10004 = ((this.field7.fn98("Pulse")) ? 1 : 0);
         if (var1 != null) {
            var10004 = var10004 != 0 ? 6 : 2;
         }

         var10001 = 0.75F + 0.25F * (float)Math.sin(var2 * var10004);
      }

      return var4 * var10001;
   }
}
