package sakura.hud;

import java.io.IOException;
import java.io.InputStream;
import java.util.Set;

public final class HudHelper3 {
   private static final Set set1 = Set.of("/sakurabridge/now-playing.js", "/sakurabridge/now-playing.ps1", "/sakurabridge/now-playing-all.ps1");

   private HudHelper3() {
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static byte[] fn2(String var0) throws IOException {
      int var1 = SafeFileStore.fn14();
      if (!set1.contains(var0)) {
         throw new IOException("Unknown bundled media code");
      } else {
         InputStream var2 = HudHelper3.class.getResourceAsStream(var0);

         byte[] var4;
         try {
            InputStream var8 = var2;
            if (var1 == 0) {
               if (var2 == null) {
                  throw new IOException("Missing bundled media code: " + var0);
               }

               var8 = var2;
            }

            byte[] var3 = var8.readNBytes(32769);
            byte[] var9 = var3;
            if (var1 == 0) {
               if (var3.length > 32768) {
                  throw new IOException("Bundled media code is too large");
               }

               var9 = var3;
            }

            var4 = var9;
         } catch (Throwable var7) {
            InputStream var10000 = var2;
            if (var1 == 0) {
               if (var2 == null) {
                  throw var7;
               }

               try {
                  var10000 = var2;
               } catch (Throwable var6) {
                  var7.addSuppressed(var6);
                  throw var7;
               }
            }

            try {
               var10000.close();
            } catch (Throwable var5) {
               var7.addSuppressed(var5);
            }

            throw var7;
         }

         InputStream var10 = var2;
         if (var1 == 0) {
            if (var2 == null) {
               return var4;
            }

            var10 = var2;
         }

         var10.close();
         return var4;
      }
   }

   private static Throwable fn1(Throwable var0) {
      return var0;
   }
}
