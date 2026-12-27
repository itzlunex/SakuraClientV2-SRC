package sakura.core;

import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_746;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.net.SubCategory;
import sakura.ui.CombatTargetTracker;

public final class Criticals extends CoreHelper29 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Mode", "Normal", "Normal", "Silent"));
   private final EventHelper2 field2 = this.fn1(new EventHelper2("Repeating", false));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Range", 3.0, 1.0, 3.0, 0.1));

   public Criticals() {
      super("Criticals", "Normal times airborne hits during descent. Silent waits for a natural fall.", SubCategory.field19);
   }

   @Override
   public void fn76() {
      CombatTargetTracker.fn596();
   }

   public boolean fn81() {
      Module[] var1 = Category.fn120();
      boolean var10000 = this.fn273();
      if (var1 != null) {
         if (!var10000) {
            return false;
         }

         var10000 = this.field2.fn705();
      }

      return var1 == null ? var10000 : var10000;
   }

   public boolean fn279() {
      return this.field1.fn724().equals("Silent");
   }

   public boolean fn280() {
      Module[] var10000 = Category.fn120();
      class_746 var2 = mcObj1.field_1724;
      Module[] var1 = var10000;
      class_746 var3 = var2;
      if (var1 != null) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.method_5799();
      if (var1 != null) {
         if (var4) {
            return false;
         }

         var4 = var2.method_5869();
      }

      if (var1 != null) {
         if (var4) {
            return false;
         }

         var4 = var2.method_6101();
      }

      if (var1 != null) {
         if (var4) {
            return false;
         }

         var4 = var2.method_5765();
      }

      if (var1 != null) {
         if (var4) {
            return false;
         }

         var4 = var2.method_6128();
      }

      if (var1 != null) {
         if (var4) {
            return false;
         }

         var4 = var2.method_6059(class_1294.field_5919);
      }

      return var1 == null ? var4 : !var4;
   }

   public boolean fn281() {
      Module[] var10000 = Category.fn120();
      class_746 var2 = mcObj1.field_1724;
      Module[] var1 = var10000;
      int var3 = ((this.fn280()) ? 1 : 0);
      if (var1 != null) {
         if (var3 == 0) {
            return false;
         }

         var3 = ((var2.method_24828()) ? 1 : 0);
      }

      if (var1 != null) {
         if (var3 != 0) {
            return false;
         }

         double var4;
         var3 = (var4 = var2.field_6017 - 0.0) == 0.0 ? 0 : (var4 < 0.0 ? -1 : 1);
      }

      if (var1 != null) {
         if (var3 <= 0) {
            return false;
         }

         double var5;
         var3 = (var5 = var2.method_18798().field_1351 - 0.0) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
      }

      if (var1 != null) {
         if (var3 >= 0) {
            return false;
         }

         var3 = ((var2.method_5624()) ? 1 : 0);
      }

      if (var1 != null) {
         if (var3 != 0) {
            return false;
         }

         float var6;
         var3 = (var6 = var2.method_7261(0.0F) - 0.9F) == 0.0F ? 0 : (var6 < 0.0F ? -1 : 1);
      }

      if (var1 == null) {
         return (var3 != 0);
      } else {
         return (var3 > 0);
      }
   }

   public class_1297 fn263() {
      Module[] var10000 = Category.fn120();
      class_1297 var2 = mcObj1.field_1692;
      Module[] var1 = var10000;
      boolean var3 = this.fn81();
      if (var1 != null) {
         if (!var3) {
            return null;
         }

         var3 = var2 instanceof class_1657;
      }

      if (var1 != null) {
         if (!var3) {
            return null;
         }

         if (var1 == null) {
            return var2;
         }

         var3 = CoreHelper76.fn1(var2, true, false, false, true, Math.min((double)this.field3.fn718(), mcObj1.field_1724.method_55755()));
      }

      return var3 ? var2 : null;
   }
}
