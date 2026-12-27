package sakura.core;

import net.minecraft.class_1297;
import net.minecraft.class_1657;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.net.SubCategory;
import sakura.ui.CombatTargetTracker;

public final class AutoAttack extends CoreHelper85 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Range", 3.5, 3.0, 6.0, 0.1));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Delay", 60.0, 0.0, 500.0, 5.0, "ms"));
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Respect Cooldown", true));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Cooldown", 0.9, 0.5, 1.0, 0.05));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Players", true));
   private final EventHelper2 field6 = this.fn1(new EventHelper2("Mobs", true));
   private final EventHelper2 field7 = this.fn1(new EventHelper2("Invisible", false));
   private final EventHelper2 field8 = this.fn1(new EventHelper2("Visible Only", true));
   private final EventHelper2 field9 = this.fn1(new EventHelper2("Weapon Only", true));
   private long longVal1;

   public AutoAttack() {
      super("Triggerbot", "Attacks the entity under your crosshair when the attack cooldown is ready", SubCategory.field19);
      this.field4.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field3.fn705();
         if (var1 != null) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.field2.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field3.fn705();
         if (var1 != null) {
            var10000 = !var10000;
         }

         return var10000;
      });
   }

   @Override
   public void fn75() {
      Module[] var1 = Category.fn120();
      class_1657 var10000_p = CoreHelper76.fn293();
      if (var1 != null) {
         if (var10000_p == null) {
            return;
         }
      }

      class_1297 var2 = CoreHelper76.fn292().field_1692;
      if (var1 != null) {
         if (var2 == null) {
            return;
         }
      }

      boolean var6 = CoreHelper76.fn1(
         var2, this.field5.fn705(), this.field6.fn705(), this.field7.fn705(), this.field8.fn705(), this.field1.fn718()
      );
      if (var1 != null) {
         if (!var6) {
            return;
         }

         var6 = this.field9.fn705();
      }

      label52:
      if (var1 != null) {
         if (var6) {
            var6 = CoreHelper76.fn2(CoreHelper76.fn293().method_6047());
            if (var1 == null) {
               break label52;
            }

            if (!var6) {
               return;
            }
         }

         var6 = this.field3.fn705();
      }

      label43: {
         if (var1 != null) {
            if (var6) {
               if (!(CoreHelper76.fn293().method_7261(0.0F) >= 1.0F)) {
                  return;
               }
               break label43;
            }

            var6 = CoreHelper76.fn1(CoreHelper76.fn293(), this.field4.fn718());
         }

         if (!var6) {
            return;
         }
      }

      long var3 = System.currentTimeMillis();
      if (var1 != null) {
         if (!this.field3.fn705() && var3 - this.longVal1 < (long)this.field2.fn718()) {
            return;
         }

         CombatTargetTracker.fn1((class_1297)var2, this.field3.fn705());
      }

      this.longVal1 = var3;
   }
}
