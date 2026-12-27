package sakura.screen;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import sakura.ui.ProfileSyncManager;

public final class BackgroundWorker {
   private static void fn1(ExecutorService param0) {
      param0.shutdown();
      try {
         if (!param0.awaitTermination(2L, TimeUnit.SECONDS)) {
            param0.shutdownNow();
            if (!param0.awaitTermination(500L, TimeUnit.MILLISECONDS)) {
               System.err.println("Sakura worker did not stop in time");
            }
         }
      } catch (InterruptedException var2) {
         param0.shutdownNow();
         Thread.currentThread().interrupt();
      }
   }

   public static void fn431() {
      try {
         fn1(ProfileSyncManager.field1);
      } finally {
         fn1(TexturePackProject.field1);
      }

      System.out.println("Sakura IO stopped " + ProfileSyncManager.field1.isTerminated() + " " + TexturePackProject.field1.isTerminated());
   }

   private static InterruptedException fn1(InterruptedException var0) {
      return var0;
   }
}
