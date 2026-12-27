package sakura.render;

import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Set;
import sakura.math.SakuraBootstrap;
import sakura.module.Module;
import sakura.world.WorldHelper2;

public final class LyricsFontManager {
   private static String[] arr1;
   private static Set<String> set1;

   private static Set<String> fn695() {
      GraphicsEnvironment var0 = GraphicsEnvironment.getLocalGraphicsEnvironment();

      for (String var4 : arr1) {
         try (InputStream var5 = LyricsFontManager.class
               .getResourceAsStream(("/assets/skiddon-debug-v2/lyrics/fonts/" + var4 + ".ttf").replaceFirst("^/assets/[^/]+/", "/assets/sakura/"))) {
            if (var5 != null) {
               var0.registerFont(Font.createFont(0, var5));
            }
         } catch (Exception var10) {
            SakuraBootstrap.field1.warn("Bundled font " + var4 + " unavailable", var10);
         }
      }

      return Set.copyOf(Arrays.asList(var0.getAvailableFontFamilyNames()));
   }

   public static boolean fn95(String var0) {
      Module[] var1 = LyricsRenderEngine.fn693();
      boolean var10000 = WorldHelper2.fn16(var0);
      if (var1 == null) {
         if (var10000) {
            return true;
         }

         var10000 = var0.contains("Black");
      }

      if (var1 == null) {
         if (!var10000) {
            var10000 = var0.contains("ExtraBold");
            if (var1 != null) {
               return var10000;
            }

            if (!var10000) {
               var10000 = var0.equals("Impact");
               if (var1 != null) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = var0.equals("Anton");
                  if (var1 != null) {
                     return var10000;
                  }

                  if (!var10000) {
                     var10000 = var0.equals("Bebas Neue");
                     if (var1 != null) {
                        return var10000;
                     }

                     if (!var10000) {
                        var10000 = var0.equals("Bangers");
                        if (var1 != null) {
                           return var10000;
                        }

                        if (!var10000) {
                           return false;
                        }
                     }
                  }
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   private LyricsFontManager() {
   }

   public static String fn1(RenderEnum4 var0) {
      Module[] var1 = LyricsRenderEngine.fn693();
      if (var0 == RenderEnum4.field1) {
         return "Inter";
      } else {
         boolean var10000 = set1.contains(var0.str1);
         if (var1 == null) {
            if (var10000) {
               return var0.str1;
            }

            var10000 = set1.contains("Segoe UI");
         }

         return var10000 ? "Segoe UI" : "SansSerif";
      }
   }

   static {
      label999: {
      long var1 = 535670226429500292L;
      long[] var0 = new long[17];
      int var4 = 0;
      String var5 = "\u0014¨\u008a¥\u009b\u0015[\u008e\u0013ÌÑp\u009b\u0015[\u0088LÉF\u001e\u009b\u0015[\u008a©\u008d\u0017>\u009b\u0015[\u0091n:Rõ\u009b\u0015[\u008cSQqÕ\u009b\u0015[\u0096ö~?+\u009b\u0015[\u008dôò K\u009b\u0015[\u0082\u001eE¦\u009c\u009b\u0015[\u0083á\u0089\u001b¡\u009b\u0015[\u0090,\u009b´ó\u009b\u0015[\u0094m\u0099|;\u009b\u0015[\u008b`ì\u001aÛ\u009b\u0015[\u0089\u0003Ô\u001bá\u009b\u0015[\u0092\u001f>\u001b\u0018\u009b\u0015[\u0095";
      int var6 = "\u0014¨\u008a¥\u009b\u0015[\u008e\u0013ÌÑp\u009b\u0015[\u0088LÉF\u001e\u009b\u0015[\u008a©\u008d\u0017>\u009b\u0015[\u0091n:Rõ\u009b\u0015[\u008cSQqÕ\u009b\u0015[\u0096ö~?+\u009b\u0015[\u008dôò K\u009b\u0015[\u0082\u001eE¦\u009c\u009b\u0015[\u0083á\u0089\u001b¡\u009b\u0015[\u0090,\u009b´ó\u009b\u0015[\u0094m\u0099|;\u009b\u0015[\u008b`ì\u001aÛ\u009b\u0015[\u0089\u0003Ô\u001bá\u009b\u0015[\u0092\u001f>\u001b\u0018\u009b\u0015[\u0095"
         .length();
      int var3 = 0;
      label91:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var0;
         var10001 = var4++;
         long var10002 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var27 = var10002 ^ var1;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var27;
                  if (var3 >= var6) {
                     String[] var22 = new String[(int)var0[13]];
                     var22[0] = "AbrilFatface-Regular";
                     var22[1] = "Anton-Regular";
                     var22[2] = "ArchivoBlack-Regular";
                     var22[3] = "Audiowide-Regular";
                     var22[4] = "Bangers-Regular";
                     var22[5] = "BebasNeue-Regular";
                     var22[(int)var0[7]] = "Bungee-Regular";
                     var22[(int)var0[8]] = "Creepster-Regular";
                     var22[(int)var0[4]] = "GreatVibes-Regular";
                     var22[(int)var0[6]] = "Lobster-Regular";
                     var22[(int)var0[0]] = "LuckiestGuy-Regular";
                     var22[(int)var0[16]] = "Monoton-Regular";
                     var22[(int)var0[1]] = "Montserrat-ExtraBold";
                     var22[(int)var0[12]] = "Pacifico-Regular";
                     var22[(int)var0[2]] = "PermanentMarker-Regular";
                     var22[(int)var0[11]] = "Poppins-Bold";
                     var22[(int)var0[10]] = "PressStart2P-Regular";
                     var22[(int)var0[14]] = "RockSalt-Regular";
                     var22[(int)var0[5]] = "RubikGlitch-Regular";
                     var22[(int)var0[15]] = "SedgwickAveDisplay-Regular";
                     var22[(int)var0[9]] = "SpecialElite-Regular";
                     var22[(int)var0[3]] = "UnifrakturMaguntia-Book";
                     arr1 = var22;
                     set1 = fn695();

                     try (InputStream var15 = LyricsFontManager.class
                           .getResourceAsStream("/assets/skiddon-debug-v2/clarity/fonts/Inter-Regular.ttf".replaceFirst("^/assets/[^/]+/", "/assets/sakura/"))) {
                        if (var15 != null) {
                           GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(Font.createFont(0, var15));
                        }
                     } catch (Exception var20) {
                        SakuraBootstrap.field1.warn("Bundled Inter font unavailable", var20);
                     }

                     break label999;
                  }
                  break;
               default:
                  var10000[var10001] = var27;
                  if (var3 < var6) {
                     continue label91;
                  }

                  var5 = "?\u0011lª\u009b\u0015[\u0097{\u0097¢O\u009b\u0015[\u008f";
                  var6 = "?\u0011lª\u009b\u0015[\u0097{\u0097¢O\u009b\u0015[\u008f".length();
                  var3 = 0;
            }

            int var24 = var3;
            var3 += 8;
            var7 = var5.substring(var24, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var0;
            var10001 = var4++;
            var10002 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var10003 = 0;
         }
      }
         }
   }

   private static Throwable fn25(Throwable var0) {
      return var0;
   }
}
