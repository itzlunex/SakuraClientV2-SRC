package sakura.module;

import java.util.List;
import sakura.core.Category;
import sakura.event.StringListSetting;
import sakura.net.SubCategory;

public class Removals extends ModuleHelper59 {
   public static Removals field1;
   public final StringListSetting field2 = this.fn1(
      new StringListSetting(
         "Removals",
         List.of(
            "Hurt Cam",
            "Fire Overlay",
            "Pumpkin Blur",
            "Portal Overlay",
            "Nausea",
            "Vignette",
            "Underwater Overlay",
            "Powder Snow",
            "Totem Animation",
            "Boss Bar",
            "Scoreboard",
            "Crosshair",
            "View Bob",
            "FOV Kick",
            "Low Fire"
         ),
         "Hurt Cam",
         "Fire Overlay",
         "Pumpkin Blur",
         "Vignette"
      )
   );

   public Removals() {
      super("Removals", "Hide overlays such as damage shake, fire, pumpkins and vignette", Category.field3, SubCategory.field14);
      field1 = this;
   }

   public static boolean fn25(String var0) {
      Module[] var1 = Category.fn120();
      Removals var10000 = field1;
      if (var1 != null) {
         if (field1 == null) {
            return false;
         }

         var10000 = field1;
      }

      boolean var2 = var10000.fn273();
      if (var1 != null) {
         if (!var2) {
            return false;
         }

         var2 = field1.field2.fn96(var0);
      }

      return var1 == null ? var2 : var2;
   }
}
