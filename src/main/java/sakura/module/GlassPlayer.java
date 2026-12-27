package sakura.module;

import sakura.core.Category;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;

public final class GlassPlayer extends Module {
   public static GlassPlayer field1;
   public final NumberSetting field2 = this.fn1(new NumberSetting("Reflection", 0.82, 0.0, 1.0, 0.01));
   public final NumberSetting field3 = this.fn1(new NumberSetting("Refraction", 0.52, 0.0, 1.0, 0.01));
   public final NumberSetting field4 = this.fn1(new NumberSetting("Tint strength", 0.24, 0.0, 0.95, 0.01));
   public final ColorSetting field5;
   public final NumberSetting field6;
   public final EventHelper2 field7;
   private static final long longVal1;

   public GlassPlayer() {
      super("Glass Player", "Refractive crystal body in third person", Category.field1, SubCategory.field3);
      this.field5 = this.fn1(new ColorSetting("Crystal", (int)longVal1, false));
      this.field6 = this.fn1(new NumberSetting("Bevel", 0.085, 0.01, 0.25, 0.005));
      this.field7 = this.fn1(new EventHelper2("Show equipment", false));
      field1 = this;
   }

   static {
      long var0 = 9162809497507912472L;
      long var10002 = 389840386093154786L ^ var0;
      byte var10001 = -1;
      longVal1 = var10002;
   }
}
