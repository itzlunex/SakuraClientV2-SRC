package sakura.module;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_332;
import sakura.screen.ClassicClickGuiScreen;
import sakura.screen.ClickGuiScreen;

public abstract class ModuleHelper78 {
   public float floatVal1;
   public float floatVal2;
   public float floatVal3;
   public float floatVal4;
   public final List<ModuleRecord11> list1;
   public final ModuleHelper78 field1;
   public final ClickGuiScreen field2;

   protected ModuleHelper78(ClickGuiScreen var1) {
      this.field2 = var1;
      this.list1 = new ArrayList<>();
      this.field1 = this.field2.field11;
   }

   public abstract void fn8(class_332 var1);

   public void fn6(float var1, float var2, float var3, float var4) {
      this.floatVal1 = var1;
      this.floatVal2 = var2;
      this.floatVal3 = var3;
      this.floatVal4 = var4;
   }

   public boolean fn10(float var1, float var2) {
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

      if (var3 == 0) {
         return (var10000 != 0);
      } else {
         return (var10000 < 0);
      }
   }
}
