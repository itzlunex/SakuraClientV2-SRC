package sakura.core;

import net.minecraft.class_1657;
import net.minecraft.class_1792;
import sakura.module.CombatModule;
import sakura.module.Module;

public final class CoreHelper73 {
   private class_1657 mcObj1;
   private int intVal1;
   private int intVal2;

   public void fn286() {
      CoreHelper73 var2;
      label30: {
         Module[] var1 = Category.fn120();
         class_1657 var10000 = this.mcObj1;
         if (var1 != null) {
            if (this.mcObj1 == null) {
               return;
            }

            var2 = this;
            if (var1 == null) {
               break label30;
            }

            var10000 = this.mcObj1;
         }

         if (var10000 == CoreHelper76.fn293()) {
            var2 = this;
            if (var1 == null) {
               break label30;
            }

            if (this.mcObj1.method_31548().method_67532() == this.intVal2) {
               return;
            }
         }

         var2 = this;
      }

      var2.mcObj1 = null;
   }

   public boolean fn2(class_1792 var1) {
      Module[] var10000 = Category.fn120();
      this.fn286();
      Module[] var2 = var10000;
      class_1657 var3 = CoreHelper76.fn293();
      class_1657 var5 = var3;
      if (var2 != null) {
         if (var3 == null) {
            return false;
         }

         var5 = var3;
      }

      int var4 = var5.method_31548().method_67532();
      boolean var6 = CoreHelper76.fn4(var1);
      if (var2 != null) {
         if (var6) {
            CoreHelper73 var7 = this;
            if (var2 != null) {
               if (this.mcObj1 == null) {
                  this.intVal1 = var4;
               }

               this.mcObj1 = var3;
               var7 = this;
            }

            var7.intVal2 = var3.method_31548().method_67532();
            return true;
         }

         var6 = false;
      }

      return var6;
   }

   public void fn287() {
      Module[] var10000 = Category.fn120();
      this.fn286();
      Module[] var1 = var10000;
      CoreHelper73 var2 = this;
      if (var1 != null) {
         if (this.mcObj1 == null) {
            return;
         }

         this.mcObj1 = null;
         var2 = this;
      }

      CombatModule.fn26(var2.intVal1);
   }
}
