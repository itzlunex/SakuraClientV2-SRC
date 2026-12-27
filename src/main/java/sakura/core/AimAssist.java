package sakura.core;

import net.minecraft.class_1297;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.net.SubCategory;
import sakura.ui.CombatTargetTracker;

public final class AimAssist extends CoreHelper72 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Range", 3.5, 3.0, 6.0, 0.1));
   private final NumberSetting field2 = this.fn1(new NumberSetting("FOV", 90.0, 30.0, 180.0, 5.0, "°"));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Speed", 4.0, 1.0, 10.0, 0.5));
   private final EventHelper3 field4 = this.fn1(new EventHelper3("Mode", "On Attack", "On Attack", "Always"));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Players", true));
   private final EventHelper2 field6 = this.fn1(new EventHelper2("Mobs", true));
   private final EventHelper2 field7 = this.fn1(new EventHelper2("Invisible", false));
   private final EventHelper2 field8 = this.fn1(new EventHelper2("Visible Only", true));
   private final EventHelper2 field9 = this.fn1(new EventHelper2("Vertical", true));

   public AimAssist() {
      super("Aim Assist", "Smoothly guides your aim toward the closest target", SubCategory.field19);
   }

   @Override
   public void fn75() {
      boolean var6 = false;
      Module[] var1 = Category.fn120();
      if (!CombatTargetTracker.fn592() && CoreHelper76.fn293() != null) {
         Object var10000 = CoreHelper76.fn294();
         if (var1 != null) {
            if (var10000 == null) {
               return;
            }

            var10000 = this.field4.fn724();
         }

         var6 = ((String)var10000).equals("Always");
         label33:
         if (var1 != null) {
            if (!var6) {
               var6 = CoreHelper76.fn292().field_1690.field_1886.method_1434();
               if (var1 == null) {
                  break label33;
               }

               if (!var6) {
                  var6 = false;
                  break label33;
               }
            }

            var6 = true;
         }

         boolean var2 = var6;
         if (var2) {
            class_1297 var3 = CoreHelper76.fn1(
               this.field1.fn718(), this.field2.fn718(), this.field5.fn705(), this.field6.fn705(), this.field7.fn705(), this.field8.fn705(), false
            );
            if (var3 != null) {
               float[] var4 = CoreHelper76.fn1(CoreHelper76.fn293(), var3, true);
               float var5 = 0.05F + this.field3.fn718() * 0.04F;
               CoreHelper76.fn2(CoreHelper76.fn293(), var4[0], this.field9.fn705() ? var4[1] : CoreHelper76.fn293().method_36455(), var5);
            }
         }
      }
   }
}
