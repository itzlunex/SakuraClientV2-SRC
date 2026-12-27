package sakura.core;

import net.minecraft.class_1268;
import net.minecraft.class_1802;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.net.SubCategory;

public final class FastEXP extends CoreHelper9 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Delay", 50.0, 0.0, 500.0, 10.0, "ms"));
   private final EventHelper2 field2 = this.fn1(new EventHelper2("Auto Switch", true));
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Hold Use Key", true));
   private long longVal1;
   private final CoreHelper73 field4 = new CoreHelper73();

   public FastEXP() {
      super("Fast EXP", "Throws experience bottles rapidly", SubCategory.field19);
   }

   @Override
   public void fn76() {
      this.field4.fn287();
      this.longVal1 = 0L;
   }

   @Override
   public void fn75() {
      boolean var4 = false;
      Module[] var1 = Category.fn120();
      FastEXP var10000 = this;
      if (var1 != null) {
         this.field4.fn286();
         if (CoreHelper76.fn293() == null) {
            return;
         }

         var10000 = this;
      }

      var4 = var10000.field3.fn705();
      label46:
      if (var1 != null) {
         if (var4) {
            var4 = CoreHelper76.fn292().field_1690.field_1904.method_1434();
            if (var1 == null) {
               break label46;
            }

            if (!var4) {
               return;
            }
         }

         var4 = CoreHelper76.fn5(class_1802.field_8287);
      }

      label36:
      if (var1 != null) {
         if (!var4) {
            var4 = this.field2.fn705();
            if (var1 == null) {
               break label36;
            }

            if (var4) {
               this.field4.fn2(class_1802.field_8287);
            }
         }

         var4 = CoreHelper76.fn5(class_1802.field_8287);
      }

      if (var4) {
         long var2 = System.currentTimeMillis();
         long var6;
         int var5 = (var6 = var2 - this.longVal1 - (long)this.field1.fn718()) == 0L ? 0 : (var6 < 0L ? -1 : 1);
         if (var1 != null) {
            if (var5 < 0) {
               return;
            }

            CoreHelper76.fn1(class_1268.field_5808);
         }

         this.longVal1 = var2;
      }
   }
}
