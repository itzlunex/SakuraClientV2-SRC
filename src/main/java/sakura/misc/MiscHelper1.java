package sakura.misc;

import java.nio.file.Path;
import java.util.List;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.api.entrypoint.EntrypointContainer;
import net.minecraft.class_310;

public final class MiscHelper1 implements ClientModInitializer {
   public void onInitializeClient() {
      FabricLoader var1 = FabricLoader.getInstance();
      List var2 = var1.getEntrypointContainers("sakura_runtime", ClientModInitializer.class).stream().filter(MiscHelper1::lambda$onInitializeClient$0).toList();

      try {
         if (var2.size() != 1) {
            throw new IllegalStateException("Expected one Sakura runtime");
         }
      } catch (IllegalStateException var4) {
         throw var4;
      }

      ((ClientModInitializer)((EntrypointContainer)var2.getFirst()).getEntrypoint()).onInitializeClient();
      new MiscHelper4().onInitializeClient();
      Path var3 = (Path)((ModContainer)var1.getModContainer("sakura").orElseThrow()).getOrigin().getPaths().getFirst();
      ClientLifecycleEvents.CLIENT_STOPPING.register(var1x -> lambda$onInitializeClient$1(var3, var1x));
      Thread.ofPlatform().daemon().name("Sakura release check").start(() -> lambda$onInitializeClient$2(var1));
   }

   private static void lambda$onInitializeClient$2(FabricLoader var0) {
      try {
         MiscHelper2.fn1(var0.getGameDir(), 5L, MiscHelper2::fn5);
      } catch (Exception var2) {
         System.err.println("[Sakura] Release check unavailable: " + var2.getMessage());
      }
   }

   private static void lambda$onInitializeClient$1(Path var0, class_310 var1) {
      MiscHelper2.fn15(var0);
   }

   private static boolean lambda$onInitializeClient$0(EntrypointContainer var0) {
      return var0.getProvider().getMetadata().getId().equals("sakura");
   }
}
