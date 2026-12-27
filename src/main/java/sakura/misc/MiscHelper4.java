package sakura.misc;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.class_310;

public final class MiscHelper4 implements ClientModInitializer {
   private final MiscHelper3 field1 = new MiscHelper3();

   public void onInitializeClient() {
      ClientLifecycleEvents.CLIENT_STOPPING.register(this::lambda$onInitializeClient$0);
      ClientLifecycleEvents.CLIENT_STARTED.register(this::lambda$onInitializeClient$1);
   }

   private void fn618() {
      try {
         Optional var1 = FabricLoader.getInstance().getModContainer("sakura");
         if (var1.isEmpty()) {
            return;
         }

         List var2 = ((ModContainer)var1.get()).getOrigin().getPaths();
         if (var2.size() != 1) {
            return;
         }

         MiscRecord3 var3 = this.field1.fn1(((Path)var2.getFirst()).toRealPath(), MiscHelper4.class.getClassLoader());
         System.out.println("[Sakura Preload] " + var3);
      } catch (LinkageError | Exception var4) {
         this.field1.close();
         System.err.println("[Sakura Preload] Disabled: " + var4);
      }
   }

   private void lambda$onInitializeClient$1(class_310 var1) {
      this.fn618();
   }

   private void lambda$onInitializeClient$0(class_310 var1) {
      this.field1.close();
   }
}
