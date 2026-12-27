package sakura.module;

import net.minecraft.class_4184;
import net.minecraft.class_4587;
import org.joml.Matrix4f;
import sakura.screen.ClassicClickGuiScreen;

public final class ModuleHelper85 {
   public static final Matrix4f field1 = new Matrix4f();
   public static final Matrix4f field2 = new Matrix4f();

   public static void fn1(class_4184 var0, Matrix4f var1, Matrix4f var2) {
      field2.set(var1);
      field1.set(var2);
   }

   public static void fn453() {
      int var10000 = ClassicClickGuiScreen.fn366();
      SkyLyrics var1 = SkyLyrics.field1;
      int var0 = var10000;
      SkyLyrics var3 = var1;
      if (var0 != 0) {
         if (var1 == null) {
            return;
         }

         var3 = var1;
      }

      if (var3.fn273()) {
         class_4587 var2 = new class_4587();
         var2.method_23760().method_23761().set(field2);
         var1.field3.fn2(var2);
      }
   }
}
