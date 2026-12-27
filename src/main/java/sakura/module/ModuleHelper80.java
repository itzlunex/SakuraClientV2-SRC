package sakura.module;

import sakura.screen.ClassicClickGuiScreen;
import sakura.screen.ClickGuiScreen;
import sakura.util.UtilHelper5;

public final class ModuleHelper80 {
   public final UtilHelper5 field1;
   public final ClickGuiScreen field2;
   public float floatVal1;
   public float floatVal2;
   public float floatVal3;

   public ModuleHelper80(ClickGuiScreen var1) {
      this.field2 = var1;
      this.field1 = new UtilHelper5(0.0F, 16.0F);
   }

   public float fn432() {
      this.floatVal1 = Math.max(0.0F, Math.min(Math.max(0.0F, this.floatVal2 - this.floatVal3), this.floatVal1));
      return this.field2.fn1(this.field1, this.floatVal1);
   }

   public void fn433() {
      this.floatVal1 = 0.0F;
      this.field1.fn6(0.0F);
   }

   public void fn11(float var1, float var2) {
      int var3 = ClassicClickGuiScreen.fn366();
      float var4;
      int var10000 = (var4 = var1 - this.floatVal1) == 0.0F ? 0 : (var4 < 0.0F ? -1 : 1);
      if (var3 != 0) {
         if (var10000 < 0) {
            this.floatVal1 = var1;
            if (var3 != 0) {
               return;
            }
         }

         float var5;
         var10000 = (var5 = var2 - (this.floatVal1 + this.floatVal3)) == 0.0F ? 0 : (var5 < 0.0F ? -1 : 1);
      }

      if (var10000 > 0) {
         this.floatVal1 = var2 - this.floatVal3;
      }
   }
}
