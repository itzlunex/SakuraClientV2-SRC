package sakura.module;

import sakura.config.ConfigHelper1;
import sakura.config.GlassFontRenderer;
import sakura.core.Category;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.EventHelper4;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;
import sakura.net.ThemeManager;

public class ClickGUI extends ModuleHelper25 {
   public final EventHelper3 field1 = this.fn1(new EventHelper3("Theme", "Lavender", ThemeManager.fn646()));
   public final EventHelper4 field2 = this.fn1(new EventHelper4("Custom Colors"));
   public final ColorSetting field3 = this.field2.fn8(new ColorSetting("Primary", -4608513, false));
   public final ColorSetting field4 = this.field2.fn8(new ColorSetting("Secondary", -9447681, false));
   public final EventHelper3 field5 = this.fn1(new EventHelper3("Accent", "Gradient", "Gradient", "Static"));
   public final NumberSetting field6 = this.fn1(new NumberSetting("Gradient Speed", 1.0, 0.0, 5.0, 0.1));
   public final EventHelper3 field7 = this.fn1(
      new EventHelper3("HUD Font", "Poppins", "Poppins", "Inter", "Segoe UI", "Arial", "Verdana", "Tahoma", "Minecraft")
   );
   public final NumberSetting field8 = this.fn1(new NumberSetting("Menu Scale", 1.0, 0.6, 1.6, 0.05, "x"));
   public final NumberSetting field9 = this.fn1(new NumberSetting("HUD Scale", 1.0, 0.6, 1.6, 0.05, "x"));
   public final NumberSetting field10 = this.fn1(new NumberSetting("Roundness", 1.0, 0.0, 2.0, 0.05, "x"));
   public final NumberSetting field11 = this.fn1(new NumberSetting("Opacity", 0.96, 0.6, 1.0, 0.01));
   public final EventHelper2 field12 = this.fn1(new EventHelper2("Background Blur", true));
   public final EventHelper2 field13 = this.fn1(new EventHelper2("Animations", true));
   public final EventHelper2 field14 = this.fn1(new EventHelper2("Click Sounds", false));
   public final EventHelper2 field15 = this.fn1(new EventHelper2("Show Hints", true));
   public final EventHelper3 field16 = this.fn1(new EventHelper3("Sort Modules", "Default", "Default", "A to Z", "Enabled First"));
   public final NumberSetting field17 = this.fn1(new NumberSetting("Auto Save", 2.0, 0.5, 10.0, 0.5, "s"));
   public final EventHelper2 field18 = this.fn1(new EventHelper2("Follow dock style", true));
   public final NumberSetting field19 = this.fn1(new NumberSetting("Tooltip delay", 1.75, 1.5, 2.0, 0.05, "s"));

   public ClickGUI() {
      super("Click GUI", "Menu theme, font, scale and appearance. Open with Right Shift", Category.field5, SubCategory.field11);
      this.field2.fn1(() -> this.field1.fn98("Custom"));
      this.field6.fn1(() -> this.field5.fn98("Gradient"));
   }

   @Override
   public boolean fn78() {
      return false;
   }

   public void fn74() {
      Module[] var1 = Category.fn120();
      Object var10000 = this.field7;
      if (var1 != null) {
         ConfigHelper1.flag1 = this.field7.fn98("Minecraft");
         if (ConfigHelper1.flag1) {
            return;
         }

         var10000 = this.field7.fn724();
      }

      GlassFontRenderer.fn90((String)var10000);
   }
}
