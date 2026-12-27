package sakura.module;

import java.util.Arrays;
import java.util.function.BooleanSupplier;
import sakura.core.Category;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.EventHelper5;
import sakura.event.EventHelper6;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;
import sakura.render.LyricsRenderEngine;
import sakura.render.RenderEnum1;
import sakura.render.RenderEnum2;
import sakura.render.RenderEnum3;
import sakura.render.RenderEnum4;
import sakura.render.RenderEnum4_2;
import sakura.render.RenderHelper4;
import sakura.util.LyricsLookupService;
import sakura.util.SystemMediaBridge;

public final class SkyLyrics extends Module {
   public static SkyLyrics field1;
   public final LyricsLookupService field2 = new LyricsLookupService();
   public final LyricsRenderEngine field3;
   public final EventHelper2 field4 = this.fn1(new EventHelper2("Show with F1", true));
   public final EventHelper2 field5 = this.fn1(new EventHelper2("Spawn from camera", true));
   public final EventHelper2 field6 = this.fn1(new EventHelper2("Follow theme", false));
   public final EventHelper3 field7 = this.fn1(
      new EventHelper3("Placement", "SpawnAhead", Arrays.stream(RenderEnum4_2.values()).map(Enum::name).toArray(String[]::new))
   );
   public final EventHelper3 field8 = this.fn1(
      new EventHelper3("World anchor", "ArenaCenter", Arrays.stream(RenderEnum3.values()).map(Enum::name).toArray(String[]::new))
   );
   public final NumberSetting field9 = this.fn1(new NumberSetting("Arena search radius", 128.0, 16.0, 192.0, 1.0));
   public final NumberSetting field10 = this.fn1(new NumberSetting("Center x", 0.0, -3.0E7, 3.0E7, 1.0));
   public final NumberSetting field11 = this.fn1(new NumberSetting("Center ground y", 64.0, -64.0, 1000.0, 1.0));
   public final NumberSetting field12 = this.fn1(new NumberSetting("Center z", 0.0, -3.0E7, 3.0E7, 1.0));
   public final NumberSetting field13 = this.fn1(new NumberSetting("Sky elevation", 22.0, 5.0, 75.0, 0.01));
   public final NumberSetting field14 = this.fn1(new NumberSetting("Height", 3.793, 2.0, 100.0, 0.001));
   public final NumberSetting field15 = this.fn1(new NumberSetting("Distance", 12.101, 8.0, 160.0, 0.001));
   public final NumberSetting field16 = this.fn1(new NumberSetting("World scale", 0.2, 0.05, 5.0, 0.01));
   public final EventHelper2 field17 = this.fn1(new EventHelper2("Follow heading", false));
   public final EventHelper2 field18 = this.fn1(new EventHelper2("Respect terrain", false));
   public final EventHelper3 field19 = this.fn1(new EventHelper3("Style", "Soft", Arrays.stream(RenderEnum2.values()).map(Enum::name).toArray(String[]::new)));
   public final EventHelper3 field20 = this.fn1(
      new EventHelper3("Font", "field16", Arrays.stream(RenderEnum4.values()).map(Enum::name).toArray(String[]::new))
   );
   public final ColorSetting field21 = this.fn1(new ColorSetting("Text color", -3703297, false));
   public final NumberSetting field22 = this.fn1(new NumberSetting("Curvature", 0.55, 0.0, 1.0, 0.01));
   public final NumberSetting field23 = this.fn1(new NumberSetting("Text depth", 0.26, 0.0, 0.6, 0.01));
   public final EventHelper2 field24 = this.fn1(new EventHelper2("Gradient", true));
   public final ColorSetting field25 = this.fn1(new ColorSetting("Deep purple", -8700000, false));
   public final ColorSetting field26 = this.fn1(new ColorSetting("Violet", -6467875, false));
   public final ColorSetting field27 = this.fn1(new ColorSetting("Magenta", -2070785, false));
   public final NumberSetting field28 = this.fn1(new NumberSetting("Glow strength", 0.85, 0.0, 2.0, 0.01));
   public final EventHelper2 field29 = this.fn1(new EventHelper2("Background panel", false));
   public final ColorSetting field30 = this.fn1(new ColorSetting("Panel color", 925506365, false));
   public final EventHelper2 field31 = this.fn1(new EventHelper2("Line transition", true));
   public final NumberSetting field32;
   public final EventHelper2 field33;
   public final NumberSetting field34;
   public final NumberSetting field35;
   public final NumberSetting field36;
   public final NumberSetting field37;
   public final NumberSetting field38;
   public final EventHelper2 field39;
   public final EventHelper2 field40;
   public final NumberSetting field41;
   public final NumberSetting field42;
   public final NumberSetting field43;
   public final NumberSetting field44;
   public final EventHelper2 field45;
   public final EventHelper3 field46;
   public final NumberSetting field47;
   public final NumberSetting field48;
   public final NumberSetting field49;
   public final NumberSetting field50;
   public final EventHelper2 field51;
   public final NumberSetting field52;
   public final NumberSetting field53;
   public final NumberSetting field54;
   public final EventHelper2 field55;
   private static long[] arr1;
   private static Integer[] arr2;

   public SkyLyrics() {
      super("Sky Lyrics", "World lyrics with LRCLIB track lookup", Category.field1, SubCategory.field21);
      Module[] var10000 = Category.fn120();
      this.field32 = this.fn1(new NumberSetting("Animation speed", 1.0, 0.1, 3.0, 0.01));
      this.field33 = this.fn1(new EventHelper2("Floating particles", false));
      this.field34 = this.fn1(new NumberSetting("Spawn lifetime", 5.0, 1.0, 12.0, 0.01));
      this.field35 = this.fn1(new NumberSetting("Spawn count", 2.0, 1.0, 8.0, 1.0));
      this.field36 = this.fn1(new NumberSetting("Spawn spread", 0.22, 0.0, 0.6, 0.01));
      this.field37 = this.fn1(new NumberSetting("Spawn scale", 3.0, 0.5, 6.0, 0.01));
      this.field38 = this.fn1(new NumberSetting("Lyric offset ms", 0.0, -5000.0, 5000.0, 1.0));
      this.field39 = this.fn1(new EventHelper2("Respawn out of view", true));
      this.field40 = this.fn1(new EventHelper2("Adaptive movement", true));
      this.field41 = this.fn1(new NumberSetting("Adaptive lead time", 1.8, 0.0, 5.0, 0.01));
      this.field42 = this.fn1(new NumberSetting("Adaptive max distance", 90.0, 16.0, 200.0, 0.01));
      this.field43 = this.fn1(new NumberSetting("Adaptive path follow", 0.7, 0.0, 1.0, 0.01));
      this.field44 = this.fn1(new NumberSetting("Flight word lead ms", 0.0, 0.0, 1500.0, 1.0));
      this.field45 = this.fn1(new EventHelper2("Word by word", true));
      this.field46 = this.fn1(new EventHelper3("Word layout", "Scattered", Arrays.stream(RenderEnum1.values()).map(Enum::name).toArray(String[]::new)));
      this.field47 = this.fn1(new NumberSetting("Word lifetime", 3.2, 1.0, 10.0, 0.01));
      this.field48 = this.fn1(new NumberSetting("Word spread", 1.0, 0.3, 2.0, 0.01));
      this.field49 = this.fn1(new NumberSetting("Word tilt", 9.0, 0.0, 35.0, 0.01));
      this.field50 = this.fn1(new NumberSetting("Word size variation", 0.35, 0.0, 1.0, 0.01));
      Module[] var1 = var10000;
      this.field51 = this.fn1(new EventHelper2("Uppercase", false));
      this.field52 = this.fn1(new NumberSetting("Upcoming word opacity", 0.12, 0.0, 0.6, 0.01));
      this.field53 = this.fn1(new NumberSetting("Word pop", 1.0, 0.0, 2.0, 0.01));
      this.field54 = this.fn1(new NumberSetting("Word pop ms", 260.0, 60.0, 800.0, 1.0));
      this.field55 = this.fn1(new EventHelper2("Highlight sung word", true));
      field1 = this;
      this.field3 = new LyricsRenderEngine(this);
      this.field8.fn1(() -> this.field7.fn98("World"));
      this.field9.fn1(() -> {
         Module[] var1x = Category.fn120();
         boolean var10000x = this.field7.fn98("World");
         if (var1x != null) {
            if (!var10000x) {
               return false;
            }

            var10000x = this.field8.fn98("ArenaCenter");
         }

         return var1x == null ? var10000x : var10000x;
      });
      EventHelper6[] var2 = new EventHelper6[]{this.field10, this.field11, this.field12};
      int var3 = var2.length;
      int var4 = 0;

      while (true) {
         if (var4 < var3) {
            EventHelper6 var5 = var2[var4];
            var5.fn1((BooleanSupplier)(() -> {
               Module[] var1x = Category.fn120();
               boolean var10000x = this.field7.fn98("World");
               if (var1x != null) {
                  if (!var10000x) {
                     return false;
                  }

                  var10000x = this.field8.fn98("Manual");
               }

               return var1x == null ? var10000x : var10000x;
            }));
            var4++;
            if (var1 == null) {
               break;
            }

            if (var1 != null) {
               continue;
            }
         }

         this.field13.fn1(() -> this.field7.fn98("Skybox"));
         this.field30.fn1(this.field29::fn705);
         EventHelper6[] var8 = new EventHelper6[fn4(8318, 2170818477323372821L)];
         var8[0] = this.field46;
         var8[1] = this.field44;
         var8[2] = this.field47;
         var8[3] = this.field48;
         var8[4] = this.field49;
         var8[5] = this.field50;
         var8[6] = this.field51;
         var8[7] = this.field52;
         var8[8] = this.field53;
         var8[9] = this.field54;
         var8[10] = this.field55;
         var2 = var8;
         var3 = var2.length;
         break;
      }

      var4 = 0;

      while (true) {
         if (var4 < var3) {
            EventHelper6 var7 = var2[var4];
            var7.fn1(this.field45::fn705);
            var4++;
            if (var1 == null) {
               break;
            }

            if (var1 != null) {
               continue;
            }
         }

         this.fn1(new EventHelper5("Reposition", this.field3::fn684));
         this.fn1(new EventHelper5("Use my position", () -> {
            if (mcObj1.field_1724 != null) {
               this.field10.fn1(mcObj1.field_1724.method_23317());
               this.field11.fn1(mcObj1.field_1724.method_23318());
               this.field12.fn1(mcObj1.field_1724.method_23321());
               this.field8.fn4("Manual");
               this.field3.fn684();
            }
         }));
         this.fn1(new EventHelper5("This song earlier 250ms", () -> this.field2.fn6(250)));
         this.fn1(new EventHelper5("This song later 250ms", () -> this.field2.fn6(-250)));
         this.fn1(new EventHelper5("Reset timing", () -> this.field2.fn6(0)));
         break;
      }

      if (Module.fn277() == null) {
         Category.fn1(new Module[3]);
      }
   }

   @Override
   public void fn75() {
      if (mcObj1.field_1687 != null) {
         SystemMediaBridge.fn4(true);
         this.field2.fn34();
         this.field3.fn687();
      }
   }

   @Override
   public void fn76() {
      fn74();
   }

   public static void fn74() {
      Module[] var10000 = Category.fn120();
      SystemMediaBridge.fn4(false);
      Module[] var0 = var10000;
      SkyLyrics var1 = field1;
      if (var0 != null) {
         if (field1 == null) {
            return;
         }

         field1.field2.fn33();
         var1 = field1;
      }

      var1.field3.fn692();
      RenderHelper4.fn666();
   }

   @Override
   public String fn84() {
      return this.field7.fn724();
   }

   static {
      label999: {
      long var0 = 3026299164965452191L;
      long[] var6 = new long[13];
      int var3 = 0;
      String var4 = "i\u0003\u0094\t\u0003GªzÝ®ª³ç\u0018Óù¾\u001aR\u0000÷\\õ\u0005YoJ\u007f#ep\u0081Ên~\u001a\u001b$#;ÒU©[c>\u0092Ä\\\nÅ©u\u001aäsLPÔGÍºTè.\u0004û\u0018\u001dÿ3_×7Ó\\êÞc.ì&A»K\u0010¾\u001c";
      int var5 = "i\u0003\u0094\t\u0003GªzÝ®ª³ç\u0018Óù¾\u001aR\u0000÷\\õ\u0005YoJ\u007f#ep\u0081Ên~\u001a\u001b$#;ÒU©[c>\u0092Ä\\\nÅ©u\u001aäsLPÔGÍºTè.\u0004û\u0018\u001dÿ3_×7Ó\\êÞc.ì&A»K\u0010¾\u001c"
         .length();
      int var2 = 0;
      label44:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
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
            long var13 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var13;
                  if (var2 >= var5) {
                     arr1 = var6;
                     arr2 = new Integer[13];
                     break label999;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label44;
                  }

                  var4 = "\u0011¡`Ú\tkdn ¿ä\"\u0018 ~Ù";
                  var5 = "\u0011¡`Ú\tkdn ¿ä\"\u0018 ~Ù".length();
                  var2 = 0;
            }

            int var10 = var2;
            var2 += 8;
            var7 = var4.substring(var10, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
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

   private static int fn4(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26984;
      if (arr2[var3] == null) {
         arr2[var3] = (int)(arr1[var3] ^ var1);
      }

      return arr2[var3];
   }
}
