package sakura.module;

import net.minecraft.class_4588;
import sakura.core.Category;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;
import sakura.net.WorldFxVertexConsumer;

public class GlintColor extends ModuleHelper11 {
   public static GlintColor field1;
   private final ColorSetting field2;
   private final NumberSetting field3;
   private final EventHelper2 field4;
   private static final long longVal1;

   public GlintColor() {
      super("Glint Color", "Custom enchantment glint color for items", Category.field1, SubCategory.field8);
      this.field2 = this.fn1(new ColorSetting("Color", (int)longVal1, true));
      this.field3 = this.fn1(new NumberSetting("Strength", 1.0, 0.0, 1.0, 0.05));
      this.field4 = this.fn1(new EventHelper2("Fullbright", true));
      field1 = this;
   }

   public static class_4588 fn2(class_4588 var0) {
      GlintColor var10000 = null;
      Module[] _op10000 = Category.fn120();
      GlintColor var2 = field1;
      Module[] var1 = _op10000;

      label35: {
         try {
            var10000 = var2;
            if (var1 == null) {
               break label35;
            }

            if (var2 == null) {
               return null;
            }
         } catch (RuntimeException var6) {
            throw fn2(var6);
         }

         var10000 = var2;
      }

      try {
         if (!var10000.fn273() || var0 == null) {
            return null;
         }
      } catch (RuntimeException var5) {
         throw fn2(var5);
      }

      try {
         return new WorldFxVertexConsumer(var0, var2.field2.fn50(0.0F), var2.field3.fn718(), var2.field4.fn705());
      } catch (RuntimeException var4) {
         return var0;
      }
   }

   private static RuntimeException fn2(RuntimeException var0) {
      return var0;
   }

   static {
      long var0 = 1612038391538617939L;
      long var10002 = 2226066348356846508L ^ var0;
      byte var10001 = -1;
      longVal1 = var10002;
   }
}
