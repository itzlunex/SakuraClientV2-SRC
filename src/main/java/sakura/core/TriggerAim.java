package sakura.core;

import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.module.Freecam;
import sakura.module.Module;
import sakura.net.SubCategory;
import sakura.ui.CombatTargetTracker;
import sakura.ui.UiHelper2;

public final class TriggerAim extends CoreHelper12 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Range", 3.0, 3.0, 6.0, 0.1));
   private final NumberSetting field2 = this.fn1(new NumberSetting("FOV", 120.0, 30.0, 180.0, 5.0, "°"));
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Players", true));
   private final EventHelper2 field4 = this.fn1(new EventHelper2("Mobs", true));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Invisible", false));
   private final EventHelper2 field6 = this.fn1(new EventHelper2("Visible Only", true));
   private final EventHelper2 field7 = this.fn1(new EventHelper2("Weapon Only", false));
   private class_1297 mcObj1;
   private class_1937 mcObj2;

   public TriggerAim() {
      super("Silent Aim", "Aim through normal player updates while retaining a separate camera view", SubCategory.field19);
   }

   public boolean fn81() {
      Module[] var1 = Category.fn120();
      boolean var10000 = this.fn273();
      if (var1 != null) {
         if (!var10000) {
            return false;
         }

         var10000 = Freecam.fn255();
      }

      if (var1 != null) {
         if (var10000) {
            return false;
         }

         var10000 = CombatTargetTracker.fn589();
      }

      if (!var10000) {
         class_310 var2 = class_310.method_1551();
         if (var1 != null) {
            if (class_310.method_1551().field_1724 == null) {
               return false;
            }

            var2 = class_310.method_1551();
         }

         if (var1 != null) {
            if (var2.field_1687 == null) {
               return false;
            }

            var2 = class_310.method_1551();
         }

         if (var2.field_1755 == null) {
            var10000 = CombatTargetTracker.fn588();
            if (var1 != null) {
               if (var10000) {
                  return false;
               }

               var10000 = this.field7.fn705();
            }

            label43:
            if (var1 != null) {
               if (var10000) {
                  var10000 = CoreHelper76.fn2(class_310.method_1551().field_1724.method_6047());
                  if (var1 == null) {
                     break label43;
                  }

                  if (!var10000) {
                     return false;
                  }
               }

               var10000 = class_310.method_1551().field_1724.method_6115();
            }

            if (var1 == null) {
               return var10000;
            }

            if (!var10000) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean fn7(class_1297 var1) {
      return CoreHelper76.fn1(
         var1,
         this.field3.fn705(),
         this.field4.fn705(),
         this.field5.fn705(),
         this.field6.fn705(),
         Math.min((double)this.field1.fn718(), class_310.method_1551().field_1724.method_55755())
      );
   }

   public void fn74() {
      Module[] var1 = Category.fn120();
      TriggerAim var10000 = this;
      if (var1 != null) {
         if (!this.fn81()) {
            this.fn122();
            if (var1 != null) {
               return;
            }
         }

         var10000 = this;
      }

      if (var1 != null) {
         if (var10000.mcObj2 != class_310.method_1551().field_1687) {
            this.fn122();
            this.mcObj2 = class_310.method_1551().field_1687;
         }

         var10000 = this;
      }

      label75: {
         label86: {
            if (var1 != null) {
               if (var10000.mcObj1 != null) {
                  var10000 = this;
                  if (var1 == null) {
                     break label75;
                  }

                  if (this.fn7(this.mcObj1)) {
                     break label86;
                  }
               }

               var10000 = this;
            }

            var10000.mcObj1 = null;
            double var2 = Double.MAX_VALUE;

            for (class_1297 var5 : class_310.method_1551().field_1687.method_18112()) {
               var10000 = this;
               if (var1 == null) {
                  break label75;
               }

               label63: {
                  boolean var9 = this.fn7(var5);
                  if (var1 != null) {
                     if (!var9) {
                        break label63;
                     }

                     var9 = UiHelper2.fn7(var5, this.field2.fn718());
                  }

                  label58:
                  if (var9) {
                     double var6 = CoreHelper76.fn1(class_310.method_1551().field_1724, var5);
                     double var10 = var6;
                     if (var1 != null) {
                        if (!(var6 < var2)) {
                           break label58;
                        }

                        var10 = var6;
                     }

                     var2 = var10;
                     this.mcObj1 = var5;
                  }
               }

               if (var1 == null) {
                  break;
               }
            }
         }

         var10000 = this;
      }

      if (var1 != null) {
         if (var10000.mcObj1 == null) {
            UiHelper2.fn567();
            if (var1 != null) {
               return;
            }
         }

         UiHelper2.fn566();
         var10000 = this;
      }

      var10000.fn121();
   }

   public void fn5(double var1) {
      Module[] var3 = Category.fn120();
      TriggerAim var10000 = this;
      if (var3 != null) {
         if (!this.fn81()) {
            return;
         }

         var10000 = this;
      }

      if (var3 != null) {
         if (var10000.mcObj1 == null) {
            return;
         }

         var10000 = this;
      }

      var10000.fn121();
   }

   private void fn121() {
      float[] var1 = CoreHelper76.fn1(class_310.method_1551().field_1724, this.mcObj1, true);
      CombatTargetTracker.fn18(var1[0], var1[1]);
   }

   public class_1297 fn263() {
      return this.mcObj1;
   }

   private void fn122() {
      this.mcObj1 = null;
      this.mcObj2 = null;
      UiHelper2.fn567();
   }

   @Override
   public void fn75() {
   }

   @Override
   public void fn76() {
      this.fn122();
   }

   @Override
   public void fn73() {
      this.fn122();
   }
}
