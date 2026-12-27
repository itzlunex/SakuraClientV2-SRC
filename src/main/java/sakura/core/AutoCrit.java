package sakura.core;

import net.minecraft.class_1297;
import net.minecraft.class_1802;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.net.SubCategory;

public final class AutoCrit extends CoreHelper82 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Range", 4.0, 3.0, 6.0, 0.1));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Min Fall", 0.5, 0.0, 5.0, 0.1));
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Players", true));
   private final EventHelper2 field4 = this.fn1(new EventHelper2("Mobs", true));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Invisible", false));
   private final EventHelper2 field6 = this.fn1(new EventHelper2("Visible Only", true));
   private final EventHelper2 field7 = this.fn1(new EventHelper2("Auto Switch", true));
   private final CoreHelper73 field8 = new CoreHelper73();

   public AutoCrit() {
      super("Auto Mace", "Attacks with a mace while falling", SubCategory.field19);
   }

   @Override
   public void fn76() {
      this.field8.fn287();
   }

   @Override
   public void fn75() {
      Module[] var10000 = Category.fn120();
      this.field8.fn286();
      Module[] var1 = var10000;
      if (CoreHelper76.fn293() != null && CoreHelper76.fn294() != null) {
         double var6;
         int var4 = (var6 = CoreHelper76.fn293().field_6017 - this.field2.fn718()) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
         if (var1 != null) {
            if (var4 < 0) {
               return;
            }

            var4 = ((CoreHelper76.fn5(class_1802.field_49814)) ? 1 : 0);
         }

         label61: {
            if (var1 != null) {
               if (var4 != 0) {
                  break label61;
               }

               var4 = ((this.field7.fn705()) ? 1 : 0);
            }

            if (var1 != null) {
               if (var4 == 0) {
                  return;
               }

               var4 = CoreHelper76.fn3(class_1802.field_49814);
            }

            if (var4 < 0) {
               return;
            }
         }

         class_1297 var2 = CoreHelper76.fn1(
            this.field1.fn718(), 180.0F, this.field3.fn705(), this.field4.fn705(), this.field5.fn705(), this.field6.fn705(), false
         );
         if (var2 != null) {
            boolean var5 = CoreHelper76.fn1(CoreHelper76.fn293(), 0.9F);
            if (var1 != null) {
               if (!var5) {
                  return;
               }

               var5 = CoreHelper76.fn5(class_1802.field_49814);
            }

            label32: {
               if (var1 != null) {
                  if (var5) {
                     break label32;
                  }

                  var5 = this.field8.fn2(class_1802.field_49814);
               }

               if (!var5) {
                  return;
               }
            }

            float[] var3 = CoreHelper76.fn1(CoreHelper76.fn293(), var2, true);
            CoreHelper76.fn2(CoreHelper76.fn293(), var3[0], var3[1], 0.6F);
            CoreHelper76.fn5(var2);
         }
      }
   }
}
