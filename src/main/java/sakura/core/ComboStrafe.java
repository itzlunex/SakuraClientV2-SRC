package sakura.core;

import sakura.event.NumberSetting;
import sakura.module.Module;

public final class ComboStrafe extends CoreHelper71 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Switch Every", 6.0, 2.0, 20.0, 1.0, "ticks"));

   public ComboStrafe() {
      super("Combo Strafe", "Alternates left and right around a player while holding distance");
   }

   @Override
   public int fn282() {
      Module[] var1 = Category.fn120();
      int var10000 = super.fn282();
      int var10001 = Module.mcObj1.field_1724.field_6012 / Math.max(2, Math.round(this.field1.fn718())) % 2;
      if (var1 != null) {
         var10001 = var10001 == 0 ? 1 : -1;
      }

      return var10000 * var10001;
   }
}
