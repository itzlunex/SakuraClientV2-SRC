package sakura.core;

import net.minecraft.class_746;

import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2828.class_2830;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.module.Module;

public final class BehindAura extends AuraBase {
   public EventHelper3 field1 = this.fn1("Target", new String[]{"Closest", "Lowest health"});
   public NumberSetting field2 = this.fn1("Behind distance", 1.5, 0.75, 4.0, 0.25);
   public EventHelper2 field3 = this.fn1("Face target", true);

   public BehindAura() {
      super("BehindAura", "Move behind an eligible player when the destination is clear.");
   }

   @Override
   public void fn75() {
      class_746 var6 = null;
      Module[] var10000 = Category.fn120();
      class_1657 var2 = this.fn8(this.field1.fn98("Lowest health"));
      Module[] var1 = var10000;
      class_1657 var4 = var2;
      if (var1 != null) {
         if (var2 == null) {
            return;
         }

         var4 = var2;
      }

      class_243 var3;
      label34: {
         var3 = var4.method_73189().method_1020(class_243.method_1030(0.0F, var2.method_36454()).method_1021(this.field2.fn718()));
         boolean var5 = this.fn5(var3);
         if (var1 != null) {
            if (!var5) {
               return;
            }

            var6 = fn305();
            if (var1 == null) {
               break label34;
            }

            var6.method_33574(var3);
            var5 = this.field3.fn705();
         }

         if (var5) {
            fn305().method_36456(var2.method_36454());
            fn305().method_36457(0.0F);
         }

         var6 = fn305();
      }

      var6.field_3944.method_52787(new class_2830(var3, fn305().method_36454(), fn305().method_36455(), false, false));
   }
}
