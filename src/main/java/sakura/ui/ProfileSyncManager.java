package sakura.ui;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.class_310;
import sakura.core.BunnyHop;
import sakura.core.ComboStrafe;
import sakura.core.CoreHelper95;
import sakura.core.Criticals;
import sakura.core.PearlWindCharge;
import sakura.core.SilentHitboxes;
import sakura.core.StorageEspScanner;
import sakura.core.TriggerAim;
import sakura.event.EventHelper5;
import sakura.math.SakuraBootstrap;
import sakura.module.ComboStrafeTargetStrafeBase;
import sakura.module.Module;
import sakura.module.ModuleHelper76;
import sakura.module.SilentAutoTotem;
import sakura.module.Speed;
import sakura.module.Velocity;

public final class ProfileSyncManager {
   public static final ExecutorService field1 = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "sakura-config-io");
      var1.setDaemon(true);
      return var1;
   });
   private static long longVal1;
   private static boolean flag1;

   public static void fn3(CoreHelper95 var0) {
      StorageEspScanner.fn1(var0);
      String[] var10000 = CombatTargetTracker.fn603();
      var0.fn4(new Velocity());
      String[] var1 = var10000;
      var0.fn4(new Speed());
      var0.fn4(new SilentAutoTotem());
      var0.fn4(new ComboStrafeTargetStrafeBase());
      var0.fn4(new BunnyHop());
      var0.fn4(new Criticals());
      var0.fn4(new SilentHitboxes());
      var0.fn4(new ComboStrafe());

      for (Module var3 : var0.fn328()) {
         label19: {
            Module var4 = var3;
            if (var1 != null) {
               if (!var3.fn269().equals("Profiles")) {
                  break label19;
               }

               var4 = var3;
            }

            var4.fn272().add(0, new EventHelper5("Open Config Manager", ProfileSyncManager::fn573));
         }

         if (var1 == null) {
            break;
         }
      }
   }

   public static void fn572() {
      String[] var0 = CombatTargetTracker.fn603();
      boolean var10000 = flag1;
      if (var0 != null) {
         if (flag1) {
            return;
         }

         var10000 = true;
      }

      flag1 = var10000;
      field1.execute(ConfigSerializer::fn583);
      SakuraBootstrap.field1.info("Sakura English/config/aim update initialized");
   }

   public static void fn573() {
      class_310 var0 = class_310.method_1551();
      var0.method_1507(new ModuleHelper76(var0.field_1755));
   }

   public static void fn574() {
      Module var6 = null;
      String[] var10000 = CombatTargetTracker.fn603();
      StorageEspScanner.fn260();
      String[] var0 = var10000;
      if (SakuraBootstrap.fn624() != null) {
         Module var2 = CombatTargetTracker.fn86("Silent Auto Totem");
         boolean var5 = var2 instanceof SilentAutoTotem;
         if (var0 != null) {
            if (var5) {
               SilentAutoTotem var1 = (SilentAutoTotem)var2;
               var1.fn112();
            }

            var2 = CombatTargetTracker.fn86("Pearl Wind Charge");
            var5 = var2 instanceof PearlWindCharge;
         }

         label45: {
            label46: {
               if (var0 != null) {
                  if (var5) {
                     PearlWindCharge var3 = (PearlWindCharge)var2;
                     var3.fn121();
                  }

                  var2 = CombatTargetTracker.fn86("Silent Aim");
                  var6 = var2;
                  if (var0 == null) {
                     break label46;
                  }

                  var5 = var2 instanceof TriggerAim;
               }

               if (!var5) {
                  break label45;
               }

               var6 = var2;
            }

            TriggerAim var4 = (TriggerAim)var6;
            TriggerAim var7 = var4;
            if (var0 != null) {
               if (!var4.fn273()) {
                  break label45;
               }

               var7 = var4;
            }

            var7.fn74();
         }

         CombatTargetTracker.fn601();
      }
   }

   public static void fn575() {
      Module var9 = null;
      String[] var10000 = CombatTargetTracker.fn603();
      long var1 = System.nanoTime();
      String[] var0 = var10000;
      double var3 = longVal1 == 0L ? 0.016666666666666666 : Math.min(0.05, (var1 - longVal1) / 1.0E9);
      longVal1 = var1;
      UiHelper2.fn25(var3);
      if (SakuraBootstrap.fn624() != null) {
         label29: {
            label35: {
               Module var6 = CombatTargetTracker.fn86("Silent Auto Totem");
               boolean var8 = var6 instanceof SilentAutoTotem;
               if (var0 != null) {
                  if (var8) {
                     SilentAutoTotem var5 = (SilentAutoTotem)var6;
                     var5.fn113();
                  }

                  var6 = CombatTargetTracker.fn86("Silent Aim");
                  var9 = var6;
                  if (var0 == null) {
                     break label35;
                  }

                  var8 = var6 instanceof TriggerAim;
               }

               if (!var8) {
                  break label29;
               }

               var9 = var6;
            }

            TriggerAim var7 = (TriggerAim)var9;
            var7.fn5(var3);
         }

         CombatTargetTracker.fn29(var3);
      }
   }
}
