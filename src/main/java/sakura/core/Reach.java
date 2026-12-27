package sakura.core;

import net.minecraft.class_1657;
import net.minecraft.class_5134;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.net.SubCategory;

public final class Reach extends CoreHelper56 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Entity Range", 4.5, 3.0, 6.0, 0.1));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Block Range", 5.0, 3.0, 6.0, 0.1));
   private final CoreHelper41 field3 = new CoreHelper41();
   private final CoreHelper41 field4 = new CoreHelper41();

   public Reach() {
      super("Reach", "Extends entity and block interaction range", SubCategory.field19);
   }

   @Override
   public void fn73() {
      this.fn75();
   }

   @Override
   public void fn75() {
      Module[] var10000 = Category.fn120();
      class_1657 var2 = CoreHelper76.fn293();
      Module[] var1 = var10000;
      if (var1 != null) {
         if (var2 == null) {
            this.fn74();
            return;
         }

         this.field3.fn1(var2.method_5996(class_5134.field_47759), this.field1.fn718());
         this.field4.fn1(var2.method_5996(class_5134.field_47758), this.field2.fn718());
      }
   }

   public void fn74() {
      this.field3.fn259();
      this.field4.fn259();
   }

   @Override
   public void fn76() {
      this.fn74();
   }
}
