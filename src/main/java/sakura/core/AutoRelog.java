package sakura.core;

import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_412;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_500;
import net.minecraft.class_639;
import net.minecraft.class_642;
import sakura.event.NumberSetting;
import sakura.module.Module;

public final class AutoRelog extends CoreHelper43 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Y Level", -58.0, -60.0, 2.0, 1.0));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Reconnect Delay", 3.0, 1.0, 15.0, 0.5, "s"));
   private class_642 mcObj1;
   private class_437 mcObj2;
   private long longVal1;
   private final CoreHelper18 field3 = new CoreHelper18();

   public AutoRelog() {
      super("Auto relog", "Below the selected Y level, disconnect and reconnect once to the same server");
   }

   public void fn74() {
      Module[] var1 = Category.fn120();
      int var10000 = ((this.fn273()) ? 1 : 0);
      if (var1 != null) {
         if (var10000 == 0) {
            return;
         }

         long var10;
         var10000 = (var10 = this.longVal1 - 0L) == 0L ? 0 : (var10 < 0L ? -1 : 1);
      }

      if (var10000 != 0) {
         label57: {
            class_310 var7 = class_310.method_1551();
            if (var1 != null) {
               if (class_310.method_1551().field_1687 != null) {
                  break label57;
               }

               var7 = class_310.method_1551();
            }

            if (var7.field_1755 == this.mcObj2) {
               if (System.nanoTime() < this.longVal1) {
                  return;
               }

               class_642 var2 = this.mcObj1;
               this.fn121();
               if (var2 != null) {
                  class_412.method_36877(new class_500(new class_442()), class_310.method_1551(), class_639.method_2950(var2.field_3761), var2, false, null);
               }

               if (var1 != null) {
                  return;
               }
            }
         }

         this.fn121();
         if (var1 != null) {
            return;
         }
      }

      class_310 var8 = class_310.method_1551();
      if (var1 != null) {
         if (class_310.method_1551().field_1724 == null) {
            return;
         }

         var8 = class_310.method_1551();
      }

      if (var1 != null) {
         if (var8.field_1687 == null) {
            return;
         }

         var8 = class_310.method_1551();
      }

      double var6 = var8.field_1724.method_23318();
      if (class_310.method_1551().method_1558() != null) {
         AutoRelog var9 = this;
         if (var1 != null) {
            if (!this.field3.fn1(var6, this.field1.fn719())) {
               return;
            }

            this.mcObj1 = class_310.method_1551().method_1558();
            var9 = this;
         }

         long var4 = (long)(var9.field2.fn718() * 1.0E9);
         class_310.method_1551().method_73360(class_2561.method_43470("Reconnecting"));
         this.mcObj2 = class_310.method_1551().field_1755;
         this.longVal1 = System.nanoTime() + var4;
      }
   }

   private void fn121() {
      this.longVal1 = 0L;
      this.mcObj1 = null;
      this.mcObj2 = null;
   }

   @Override
   public void fn73() {
      this.fn121();
      this.field3.fn105();
   }

   @Override
   public void fn76() {
      this.fn121();
   }

   @Override
   public void fn75() {
   }
}
