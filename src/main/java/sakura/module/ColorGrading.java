package sakura.module;

import java.util.Iterator;
import java.util.Locale;
import net.minecraft.class_279;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_9920;
import net.minecraft.class_9960;
import sakura.core.Category;
import sakura.event.EventHelper3;
import sakura.math.SakuraBootstrap;
import sakura.net.SubCategory;
import sakura.util.VulkanModCompat;

public class ColorGrading extends ModuleHelper51 {
   public static ColorGrading field1;
   private final EventHelper3 field2 = this.fn1(new EventHelper3("Preset", "Vibrant", "Vibrant", "Cinematic", "Warm", "Cold", "Noir", "Dreamy", "Sunset"));
   private final EventHelper3 field3 = this.fn1(new EventHelper3("Visibility", "Always", "Always", "Night Only", "Day Only"));

   public ColorGrading() {
      super("Color Grading", "Color filters including Vibrant, Cinematic and Noir", Category.field2, SubCategory.field11);
      field1 = this;
   }

   @Override
   public String fn84() {
      return this.field2.fn724();
   }

   public void fn24(String var1) {
      Module[] var10000 = Category.fn120();
      Iterator var3 = this.field2.fn707().iterator();
      Module[] var2 = var10000;

      while (true) {
         if (var3.hasNext()) {
            String var4 = (String)var3.next();
            if (var2 == null) {
               break;
            }

            if (var4.equalsIgnoreCase(var1)) {
               this.field2.fn4(var4);
               break;
            }

            if (var2 != null) {
               continue;
            }
         }

         return;
      }
   }

   public static void fn1(class_310 var0, class_9920 var1) {
      Module[] var10000 = Category.fn120();
      ColorGrading var3 = field1;
      Module[] var2 = var10000;
      ColorGrading var6 = var3;
      if (var2 != null) {
         if (var3 == null) {
            return;
         }

         var6 = var3;
      }

      boolean var7 = var6.fn273();
      if (var2 != null) {
         if (!var7) {
            return;
         }

         var7 = fn1(var3, var0);
      }

      if (var2 != null) {
         if (!var7) {
            return;
         }

         var7 = VulkanModCompat.fn67();
      }

      if (!var7) {
         VulkanModCompat.fn3(
            "grading-vulkan",
            "[Sakura] Color Grading is unavailable with VulkanMod because its renderer does not support custom post-effect targets. Other modules remain available."
         );
         if (var2 != null) {
            return;
         }
      }

      if (var0.method_1522() != null && var1 != null) {
         try {
            class_279 var4 = var0.method_62887()
               .method_62941(SakuraBootstrap.fn91("grading_" + var3.field2.fn724().toLowerCase(Locale.ROOT)), class_9960.field_53902);
            class_279 var8 = var4;
            if (var2 != null) {
               if (var4 == null) {
                  return;
               }

               var8 = var4;
            }

            var8.method_1258(var0.method_1522(), var1);
         } catch (Throwable var5) {
            VulkanModCompat.fn3("grading-error", "[Sakura] Color Grading error; effect skipped: " + var5);
            SakuraBootstrap.field1.debug("Color Grading application error", var5);
         }
      }
   }

   private static boolean fn1(ColorGrading var0, class_310 var1) {
      int var9 = 0;
      Module[] var10000 = Category.fn120();
      String var3 = var0.field3.fn724();
      Module[] var2 = var10000;
      boolean var7 = var3.equalsIgnoreCase("Always");
      if (var2 != null) {
         label56:
         if (!var7) {
            class_638 var8 = var1.field_1687;
            if (var2 != null) {
               if (var1.field_1687 == null) {
                  break label56;
               }

               var8 = var1.field_1687;
            }

            label46: {
               label63: {
                  long var4 = var8.method_8532() % 24000L;
                  long var11;
                  var9 = (var11 = var4 - 12600L) == 0L ? 0 : (var11 < 0L ? -1 : 1);
                  if (var2 != null) {
                     if (var9 < 0) {
                        break label63;
                     }

                     long var12;
                     var9 = (var12 = var4 - 23400L) == 0L ? 0 : (var12 < 0L ? -1 : 1);
                  }

                  if (var2 == null) {
                     break label46;
                  }

                  if (var9 <= 0) {
                     var9 = 1;
                     break label46;
                  }
               }

               var9 = 0;
            }

            int var6 = var9;
            int var10 = ((var3.equalsIgnoreCase("Night Only")) ? 1 : 0);
            if (var2 != null) {
               if (var10 != 0) {
                  return (var6 != 0);
               }

               var10 = var6;
            }

            if (var2 != null) {
               var10 = var10 == 0 ? 1 : 0;
            }

            return (var10 != 0);
         }

         var7 = true;
      }

      return var7;
   }

   private static Throwable fn10(Throwable var0) {
      return var0;
   }
}
