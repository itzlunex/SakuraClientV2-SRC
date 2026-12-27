package sakura.render;

import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_746;
import net.minecraft.class_757;
import sakura.module.Module;
import sakura.module.SkyLyrics;

public final class RenderHelper10 {
   public static boolean fn21(boolean var0) {
      Module[] var1 = LyricsRenderEngine.fn693();
      boolean var10000 = var0;
      if (var1 == null) {
         if (!var0) {
            return false;
         }

         var10000 = SkyLyrics.field1.field4.fn705();
      }

      return var1 != null ? var10000 : !var10000;
   }

   public static class_243 fn3(class_746 var0) {
      Module[] var10000 = LyricsRenderEngine.fn693();
      class_243 var2 = var0.method_73189();
      Module[] var1 = var10000;

      try {
         if (!SkyLyrics.field1.field5.fn705()) {
            return var2;
         } else {
            class_310 var3 = class_310.method_1551();
            class_310 var9 = var3;
            if (var1 == null) {
               if (var3 == null) {
                  return var2;
               }

               var9 = var3;
            }

            class_757 var10 = var9.field_1773;
            if (var1 == null) {
               if (var9.field_1773 == null) {
                  return var2;
               }

               var10 = var3.field_1773;
            }

            class_4184 var4 = var10.method_19418();
            class_4184 var11 = var4;
            if (var1 == null) {
               if (var4 == null) {
                  return var2;
               }

               var11 = var4;
            }

            class_243 var5 = var11.method_71156();
            class_243 var12 = var5;
            if (var1 == null) {
               if (var5 != null) {
                  double var6 = var0.method_23320() - var0.method_23318();
                  return new class_243(var5.field_1352, var5.field_1351 - var6, var5.field_1350);
               }

               var12 = var2;
            }

            return var12;
         }
      } catch (Throwable var8) {
         return var2;
      }
   }

   private static Throwable fn24(Throwable var0) {
      return var0;
   }
}
