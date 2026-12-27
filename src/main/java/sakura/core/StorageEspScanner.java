package sakura.core;

import net.minecraft.class_2338;
import net.minecraft.class_2680;
import sakura.math.SakuraBootstrap;
import sakura.module.Freecam;
import sakura.module.Module;
import sakura.ui.CombatTargetTracker;

public final class StorageEspScanner {
   public static void fn1(CoreHelper95 var0) {
      var0.fn4(new StorageESP());
      var0.fn4(new SusChunkFinder());
      var0.fn4(new AutoRelog());
      var0.fn4(new Freecam());
      var0.fn4(new StafflistHud());
      var0.fn4(new Home());
   }

   public static void fn260() {
      Module[] var0 = Category.fn120();
      CoreHelper95 var10000 = SakuraBootstrap.fn624();
      if (var0 != null) {
         if (var10000 == null) {
            return;
         }

         var10000 = SakuraBootstrap.fn624();
      }

      for (Module var2 : var10000.fn328()) {
         label67: {
            boolean var7 = var2 instanceof ChunkEspBase;
            if (var0 != null) {
               if (var7) {
                  ChunkEspBase var3 = (ChunkEspBase)var2;
                  var3.fn344();
                  if (var0 != null) {
                     break label67;
                  }
               }

               var7 = var2 instanceof AutoRelog;
            }

            if (var0 != null) {
               if (var7) {
                  AutoRelog var4 = (AutoRelog)var2;
                  var4.fn74();
                  if (var0 != null) {
                     break label67;
                  }
               }

               var7 = var2 instanceof Home;
            }

            label68: {
               if (var0 != null) {
                  if (var7) {
                     Home var5 = (Home)var2;
                     var5.fn74();
                     if (var0 != null) {
                        break label67;
                     }
                  }

                  Module var8 = var2;
                  if (var0 == null) {
                     break label68;
                  }

                  var7 = var2 instanceof Freecam;
               }

               if (!var7) {
                  break label67;
               }

               Freecam var6 = (Freecam)var2;
               var6.fn256();
               break label67;
            }

            Freecam var6 = (Freecam)var2;
            var6.fn256();
         }

         if (var0 == null) {
            break;
         }
      }
   }

   public static void fn5(int var0, int var1) {
      String[] var3 = new String[]{"Storage ESP", "Sus chunk finder"};
      Module[] var10000 = Category.fn120();
      int var4 = var3.length;
      int var5 = 0;
      Module[] var2 = var10000;

      while (var5 < var4) {
         String var6 = var3[var5];
         Module var8 = CombatTargetTracker.fn86(var6);
         if (var2 != null) {
            if (var8 instanceof ChunkEspBase var7) {
               var7.fn9(var0, var1);
            }

            var5++;
         }

         if (var2 == null) {
            break;
         }
      }
   }

   public static void fn4(class_2338 var0, class_2680 var1) {
      String[] var3 = new String[]{"Storage ESP", "Sus chunk finder"};
      Module[] var10000 = Category.fn120();
      int var4 = var3.length;
      Module[] var2 = var10000;
      int var5 = 0;

      while (var5 < var4) {
         String var6 = var3[var5];
         Module var7 = CombatTargetTracker.fn86(var6);
         label23:
         if (var2 != null) {
            if (var7 instanceof ChunkEspBase var8) {
               if (var2 == null) {
                  break label23;
               }

               if (var7.fn273()) {
                  var8.fn3(var0, var1);
               }
            }

            var5++;
         }

         if (var2 == null) {
            break;
         }
      }
   }
}
