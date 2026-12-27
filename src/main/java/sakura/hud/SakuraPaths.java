package sakura.hud;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;
import sakura.ui.ConfigCodec;

public final class SakuraPaths {
   public static final Path field1 = FabricLoader.getInstance().getConfigDir().toAbsolutePath().normalize();
   public static final SafeFileStore field2 = new SafeFileStore(field1);

   public static JsonObject fn5(Path var0) throws IOException {
      return ConfigCodec.fn5(field2.fn1(var0, 1048576));
   }

   public static void fn2(Path var0, JsonObject var1) throws IOException {
      ConfigCodec.fn5(var1);
      byte[] var2 = new GsonBuilder().setPrettyPrinting().create().toJson(var1).getBytes(StandardCharsets.UTF_8);
      field2.fn1(var0, var2, 1048576);
   }
}
