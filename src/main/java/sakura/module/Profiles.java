package sakura.module;

import sakura.core.Category;
import sakura.event.EventHelper3;
import sakura.event.EventHelper5;
import sakura.math.SakuraBootstrap;
import sakura.net.SubCategory;

public class Profiles extends ModuleHelper8 {
   public final EventHelper3 field1 = this.fn1(new EventHelper3("Profile", "Default", "Default", "PvP", "Cinematic", "Minimal"));
   public final EventHelper5 field2 = this.fn1(new EventHelper5("Apply Profile", () -> SakuraBootstrap.fn624().fn30(this.field1.fn724())));
   public final EventHelper5 field3 = this.fn1(new EventHelper5("Reset Everything", true, () -> SakuraBootstrap.fn624().fn330()));

   public Profiles() {
      super("Profiles", "Module presets, shared configurations and reset options", Category.field5, SubCategory.field24);
   }

   @Override
   public boolean fn78() {
      return false;
   }
}
