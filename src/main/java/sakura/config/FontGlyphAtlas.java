package sakura.config;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.font.TextLayout;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.util.LinkedHashMap;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1060;
import net.minecraft.class_10799;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import sakura.math.SakuraBootstrap;
import sakura.module.Module;

public final class FontGlyphAtlas {
   private static final FontRenderContext field1 = new FontRenderContext(null, true, true);
   private static final Font[] arr1 = new Font[]{new Font("Dialog", 0, 36), new Font("Dialog", 1, 36)};
   private static final LinkedHashMap<ConfigRecord2, ConfigRecord1> field2 = new LinkedHashMap<>(128, 0.75F, true);
   private static int intVal1;
   private static final LinkedHashMap<String, Float> field3 = new LinkedHashMap<>(128, 0.75F, true);
   private static final LinkedHashMap<String, Float> field4 = new LinkedHashMap<>(128, 0.75F, true);

   public static synchronized float fn2(String var0, float var1, boolean var2) {
      String[] var3 = ConfigHelper1.fn620();
      LinkedHashMap var4 = var2 ? field4 : field3;
      Float var5 = (Float)var4.get(var0);
      Float var10000 = var5;
      if (var3 != null) {
         if (var5 == null) {
            int var10001 = ((var2) ? 1 : 0);
            if (var3 != null) {
               var10001 = var2 ? 1 : 0;
            }

            var10000 = (float)arr1[var10001].getStringBounds(var0, field1).getWidth();
            if (var3 == null) {
               return var10000 * var1 / 34.0F;
            }

            var5 = var10000;
            if (var0.length() <= 512 && var3 != null) {
               if (var4.size() >= 512) {
                  var4.pollFirstEntry();
               }

               var4.put(var0, var5);
            }
         }

         var10000 = var5;
      }

      return var10000 * var1 / 34.0F;
   }

   public static float fn5(class_332 var0, String var1, float var2, float var3, float var4, int var5, boolean var6) {
      ConfigRecord1 var9;
      String[] _op10000 = ConfigHelper1.fn620();
      ConfigRecord2 var8 = new ConfigRecord2(var1, var6);
      var9 = field2.get(var8);
      String[] var7 = _op10000;
      label123:
      if (var9 == null) {
         TextLayout var10 = new TextLayout(var1, arr1[var6 ? 1 : 0], field1);
         int var11 = Math.clamp((long)((int)Math.ceil(var10.getAdvance()) + 10), 1, 4096);
         byte var12 = 56;
         BufferedImage var13 = new BufferedImage(var11, var12, 2);
         Graphics2D var14 = var13.createGraphics();

         try {
            var14.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            var14.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
            var14.setColor(Color.WHITE);
            var10.draw(var14, 5.0F, 39.0F);
         } finally {
            var14.dispose();
         }

         class_1011 var15 = new class_1011(var11, var12, false);
         int[] var16 = ((DataBufferInt)var13.getRaster().getDataBuffer()).getData();
         int var17 = 0;

         while (var17 < var16.length) {
            var15.method_61941(var17 % var11, var17 / var11, var16[var17]);
            var17++;
            if (var7 == null) {
               break label123;
            }

            if (var7 == null) {
               break;
            }
         }

         class_1060 var28 = class_310.method_1551().method_1531();
         class_2960 var18 = SakuraBootstrap.fn91("unicode/line_" + intVal1++);
         var28.method_4616(var18, new class_1043(() -> "Sakura text", var15));
         var9 = new ConfigRecord1(var18, var11, var12);
         field2.put(var8, var9);
         ConfigRecord1 var19 = null;
         if (var7 != null) {
            if (field2.size() <= 160) {
               break label123;
            }

            var19 = field2.remove(field2.keySet().iterator().next());
         }
         var28.method_4615(var19.mcObj1());
      }

      float var27 = var4 / 34.0F;
      var0.method_51448().pushMatrix();

      try {
         var0.method_51448().translate(var2 - 5.0F * var27, var3 - 10.0F * var27);
         var0.method_51448().scale(var27, var27);
         var0.method_25291(class_10799.field_56883, var9.mcObj1(), 0, 0, 0.0F, 0.0F, var9.intVal1(), var9.intVal2(), var9.intVal1(), var9.intVal2(), var5);
      } finally {
         var0.method_51448().popMatrix();
      }

      float var30 = fn2(var1, var4, var6);
      if (Module.fn277() == null) {
         ConfigHelper1.fn4(new String[2]);
      }

      return var30;
   }
}
