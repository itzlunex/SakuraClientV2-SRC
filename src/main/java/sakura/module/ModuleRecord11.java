package sakura.module;

import sakura.screen.ClassicClickGuiScreen;

public record ModuleRecord11(float floatVal1, float floatVal2, float floatVal3, float floatVal4, float floatVal5, float floatVal6, ModuleApi4 field1) {
   public boolean fn15(float var1, float var2) {
      int var3 = ClassicClickGuiScreen.fn366();
      float var4;
      int var10000 = (var4 = var1 - this.floatVal1) == 0.0F ? 0 : (var4 < 0.0F ? -1 : 1);
      if (var3 != 0) {
         if (var10000 < 0) {
            return false;
         }

         float var5;
         var10000 = (var5 = var1 - (this.floatVal1 + this.floatVal3)) == 0.0F ? 0 : (var5 < 0.0F ? -1 : 1);
      }

      if (var3 != 0) {
         if (var10000 >= 0) {
            return false;
         }

         float var6;
         var10000 = (var6 = var2 - this.floatVal2) == 0.0F ? 0 : (var6 < 0.0F ? -1 : 1);
      }

      if (var3 != 0) {
         if (var10000 < 0) {
            return false;
         }

         float var7;
         var10000 = (var7 = var2 - (this.floatVal2 + this.floatVal4)) == 0.0F ? 0 : (var7 < 0.0F ? -1 : 1);
      }

      if (var3 != 0) {
         if (var10000 >= 0) {
            return false;
         }

         float var8;
         var10000 = (var8 = var2 - this.floatVal5) == 0.0F ? 0 : (var8 < 0.0F ? -1 : 1);
      }

      if (var3 != 0) {
         if (var10000 < 0) {
            return false;
         }

         float var9;
         var10000 = (var9 = var2 - this.floatVal6) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
      }

      if (var3 == 0) {
         return (var10000 != 0);
      } else {
         return (var10000 < 0);
      }
   }
}
