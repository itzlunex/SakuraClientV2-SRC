package sakura.screen;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import net.minecraft.class_1011;
import net.minecraft.class_7764;
import net.minecraft.class_7771;
import net.minecraft.class_8684;
import sakura.math.SakuraBootstrap;
import sakura.module.ModuleHelper86;

public final class TexturePackStorage {
   private static volatile Map<String, ModuleHelper86> map1 = fn543();

   private static Map<String, ModuleHelper86> fn543() {
      Path var0 = TexturePackProject.fn442().resolve("active.bin");

      try {
         if (Files.exists(var0)) {
            return Map.copyOf(TexturePackProject.fn13(var0).map1);
         }
      } catch (Exception var2) {
         SakuraBootstrap.field1.warn("Skipping damaged TxT pack", var2);
      }

      return Map.of();
   }

   public static void fn8(TexturePackProject param0) throws Exception {
      Path var2 = TexturePackProject.fn442().resolve("active.bin");
      if (param0 == null) {
         Files.deleteIfExists(var2);
         map1 = Map.of();
      } else {
         TexturePackProject.fn1(var2, param0.fn446());
         map1 = Map.copyOf(param0.map1);
      }
   }

   public static class_8684 fn1(class_8684 var0) {
      return (var1, var2) -> {
         int var10000 = ClassicClickGuiScreen.fn366();
         ModuleHelper86 var4 = map1.get(var1.toString());
         int var3 = var10000;
         if (var4 == null) {
            return var0.loadSprite(var1, var2);
         } else {
            class_1011 var5 = new class_1011(var4.intVal1, var4.intVal2, false);
            int[] var6 = var4.fn460();
            int var7 = 0;

            while (var7 < var6.length) {
               var5.method_61941(var7 % var4.intVal1, var7 / var4.intVal1, var6[var7]);
               var7++;
               if (var3 == 0) {
                  break;
               }
            }

            return new class_7764(var1, new class_7771(var4.intVal1, var4.intVal2), var5);
         }
      };
   }

   private static Exception fn13(Exception var0) {
      return var0;
   }
}
