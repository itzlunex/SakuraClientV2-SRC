package sakura;

import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.file.Path;
import sakura.hud.SakuraPaths;
import sakura.math.SakuraBootstrap;

public final class ConfigMigrator {
   private static void fn4() {
      Path var0 = SakuraPaths.field1.resolve("nyxvisuals.json");
      Path var1 = SakuraPaths.field1.resolve("sakura.json");
      try {
         if (!SakuraPaths.field2.fn10(var1) && SakuraPaths.field2.fn10(var0)) {
            fn1(var1, fn1(var0));
         }
      } catch (Exception var2) {
         SakuraBootstrap.field1.warn("Could not migrate the legacy configuration", var2);
      }
   }

   public static void fn5() {
      fn4();
   }

   private static JsonObject fn1(Path var0) throws IOException {
      return SakuraPaths.fn5(var0);
   }

   private static void fn1(Path var0, JsonObject var1) throws IOException {
      SakuraPaths.fn2(var0, var1);
   }

   private static Exception fn3(Exception var0) {
      return var0;
   }
}
