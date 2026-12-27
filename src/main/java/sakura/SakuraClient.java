package sakura;

import java.nio.file.Path;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.class_2960;
import net.minecraft.class_3264;
import net.minecraft.class_3300;
import sakura.math.SakuraBootstrap;
import sakura.screen.BackgroundWorker;
import sakura.screen.ClassicClickGuiScreen;
import sakura.ui.ProfileSyncManager;

public final class SakuraClient implements ClientModInitializer {
   private static boolean flag1;
   private static boolean flag2;
   public static final String str1 = "/sakura-custommsg ";
   public static final String str2 = "Anti Web";
   public static final String str3 = "BunnyHop";
   public static final String str4 = "Combo Strafe";
   public static final String str5 = "FOV Kick";
   public static final String str6 = "Fire Overlay";
   public static final String str7 = "Hurt Cam";
   public static final String str8 = "Kill Aura";
   public static final String str9 = "Low Fire";
   public static final String str10 = "Nausea";
   public static final String str11 = "Portal Overlay";
   public static final String str12 = "Powder Snow";
   public static final String str13 = "Pumpkin Blur";
   public static final String str14 = "Sakura Color Grading: skipping frame after a rendering error";
   public static final String str15 = "Sakura Shaders: skipping frame after a rendering error";
   public static final String str16 = "Silent Aim";
   public static final String str17 = "Silent Auto Totem";
   public static final String str18 = "Speed";
   public static final String str19 = "Target Strafe";
   public static final String str20 = "Totem Animation";
   public static final String str21 = "Underwater Overlay";
   public static final String str22 = "Velocity";
   public static final String str23 = "View Bob";
   public static final String str24 = "Vignette";
   public static final String str25 = "powder_snow";

   public void onInitializeClient() {
      synchronized (SakuraClient.class) {
         if (!flag1) {
            try {
               IntegrityCheck.fn2((Path)((ModContainer)FabricLoader.getInstance().getModContainer("sakura").orElseThrow()).getOrigin().getPaths().getFirst());
               this.fn6();
               ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0 -> BackgroundWorker.fn431());
               flag1 = true;
            } catch (LinkageError | Exception var4) {
               throw new IllegalStateException("Sakura startup failed. Install one intact Fabric 1.21.11 build and matching Fabric API.", var4);
            }
         }
      }
   }

   private void fn6() {
      ConfigMigrator.fn5();
      SakuraBootstrap.fn627();
      ProfileSyncManager.fn572();
      ResourceManagerHelper.get(class_3264.field_14188).registerReloadListener(new SimpleSynchronousResourceReloadListener() {
         public class_2960 getFabricId() {
            return class_2960.method_60655("sakura", "glass");
         }

         public void method_14491(class_3300 var1) {
            ClassicClickGuiScreen.fn348();
         }
      });
   }

   public static void fn1(boolean var0) {
      flag2 = var0;
   }

   public static boolean fn7() {
      return flag2;
   }

   public static boolean fn8() {
      boolean var0 = fn7();
      return !var0;
   }

   static {
      if (!fn7()) {
         fn1(true);
      }
   }
}
