package sakura.util;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.loader.api.FabricLoader;
import sakura.math.SakuraBootstrap;

public final class VulkanModCompat {
   private static final Set<String> set1 = ConcurrentHashMap.newKeySet();
   private static Boolean field1;

   private VulkanModCompat() {
   }

   public static boolean fn66() {
      int[] var10000 = UtilHelper3_2.fn69();
      Boolean var1 = field1;
      int[] var0 = var10000;
      Boolean var11 = var1;
      if (var0 != null) {
         if (var1 == null) {
            byte var2 = 0;

            try {
               var2 = (byte)((FabricLoader.getInstance().isModLoaded("vulkanmod")) ? 1 : 0);
            } catch (Throwable var8) {
               var2 = 0;
            }

            byte var12 = var2;
            if (var0 != null) {
               if (var2 == 0) {
                  String[] var3 = new String[]{"net.vulkanmod.vulkan.Vulkan", "net.vulkanmod.Initializer", "net.vulkanmod.render.engine.VkCommandEncoder"};
                  int var4 = var3.length;
                  int var5 = 0;

                  while (true) {
                     if (var0 == null) {
                        return (var5 != 0);
                     }

                     if (var5 >= var4) {
                        break;
                     }

                     String var6 = var3[var5];

                     try {
                        Class.forName(var6, false, VulkanModCompat.class.getClassLoader());
                        var2 = 1;
                        break;
                     } catch (Throwable var9) {
                        var5++;
                        if (var0 == null) {
                           break;
                        }
                     }
                  }
               }

               field1 = var2 != 0;
               var12 = var2;
            }

            return var12 != 0;
         }

         var11 = var1;
      }

      return var11;
   }

   public static boolean fn67() {
      int[] var0 = UtilHelper3_2.fn69();
      boolean var10000 = fn66();
      if (var0 != null) {
         var10000 = !var10000;
      }

      return var10000;
   }

   public static void fn3(String var0, String var1) {
      if (set1.add(var0)) {
         SakuraBootstrap.field1.warn(var1);
      }
   }

   public static void fn68() {
      field1 = null;
      set1.clear();
   }

   private static Throwable fn8(Throwable var0) {
      return var0;
   }
}
