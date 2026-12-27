package sakura.module;

import java.util.Random;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_746;
import sakura.config.ConfigHelper1;
import sakura.core.Category;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper4;
import sakura.event.NumberSetting;
import sakura.math.SakuraBootstrap;
import sakura.net.SubCategory;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3_2;
import sakura.util.UtilHelper5;

public class ScreenEffects extends ModuleHelper39 {
   private final EventHelper4 field1 = this.fn1(new EventHelper4("Edge Glow"));
   private final EventHelper2 field2 = this.field1.fn8(new EventHelper2("Enabled", true));
   private final NumberSetting field3 = this.field1.fn8(new NumberSetting("Size", 0.16, 0.04, 0.4, 0.01));
   private final NumberSetting field4 = this.field1.fn8(new NumberSetting("Strength", 0.3, 0.05, 1.0, 0.05));
   private final EventHelper2 field5 = this.field1.fn8(new EventHelper2("Pulse", true));
   private final ColorSetting field6 = this.field1.fn8(new ColorSetting("Color", -4608513, true));
   private final EventHelper4 field7 = this.fn1(new EventHelper4("Damage Flash"));
   private final EventHelper2 field8 = this.field7.fn8(new EventHelper2("Enabled", true));
   private final NumberSetting field9 = this.field7.fn8(new NumberSetting("Strength", 0.55, 0.1, 1.0, 0.05));
   private final ColorSetting field10 = this.field7.fn8(new ColorSetting("Color", -52408, false));
   private final EventHelper4 field11 = this.fn1(new EventHelper4("Low Health"));
   private final EventHelper2 field12 = this.field11.fn8(new EventHelper2("Enabled", true));
   private final NumberSetting field13 = this.field11.fn8(new NumberSetting("Below HP", 6.0, 1.0, 14.0, 1.0));
   private final EventHelper4 field14 = this.fn1(new EventHelper4("Speed Lines"));
   private final EventHelper2 field15 = this.field14.fn8(new EventHelper2("Enabled", true));
   private final NumberSetting field16 = this.field14.fn8(new NumberSetting("Min Speed", 6.5, 3.0, 20.0, 0.5, " b/s"));
   private final NumberSetting field17 = this.field14.fn8(new NumberSetting("Lines", 28.0, 6.0, 80.0, 1.0));
   private final UtilHelper5 field18 = new UtilHelper5(0.0F, 4.0F);
   private final UtilHelper5 field19 = new UtilHelper5(0.0F, 5.0F);
   private int intVal1;
   private float floatVal1;
   private float[] arr1 = new float[0];
   private float[] arr2 = new float[0];
   private float[] arr3 = new float[0];
   private static final long[] arr4;
   private static final Integer[] arr5;
   private static final long longVal1;

   public ScreenEffects() {
      super("Screen Effects", "Edge glow, damage flashes, low-health warnings and speed lines", Category.field4, SubCategory.field28);
   }

   @Override
   public boolean fn127() {
      return false;
   }

   @Override
   public void fn75() {
      Module[] var1 = Category.fn120();
      class_746 var10000 = mcObj1.field_1724;
      if (var1 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1.field_1724;
      }

      int var2 = var10000.field_6235;
      ScreenEffects var3 = this;
      if (var1 != null) {
         label25:
         if (this.field8.fn705()) {
            int var4 = var2;
            int var10001 = this.intVal1;
            if (var1 != null) {
               if (var2 <= this.intVal1) {
                  break label25;
               }

               var4 = var2;
               var10001 = mcObj1.field_1724.field_6254 - 1;
            }

            if (var4 >= var10001) {
               this.floatVal1 = 1.0F;
               this.field18.fn6(1.0F);
            }
         }

         var3 = this;
      }

      var3.intVal1 = var2;
   }

   @Override
   public void fn1(class_332 var1, float var2) {
      Module[] var3 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var3 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      float var4 = var10000.method_22683().method_4486();
      float var5 = mcObj1.method_22683().method_4502();
      float var6 = UtilHelper1.fn20();
      int var19 = ((this.field2.fn705()) ? 1 : 0);
      if (var3 != null) {
         if (var19 != 0) {
            float var7 = this.field5.fn705() ? 0.75F + 0.25F * (float)Math.sin(var6 * 1.6) : 1.0F;
            float var8 = this.field4.fn718() * var7;
            fn1(var1, var4, var5, this.field3.fn718(), this.field6.fn50(0.0F), this.field6.fn50(0.25F), this.field6.fn50(0.5F), this.field6.fn50(0.75F), var8);
         }

         var19 = ((this.field8.fn705()) ? 1 : 0);
      }

      label57:
      if (var3 != null) {
         if (var19 != 0) {
            this.floatVal1 = this.field18.fn5(0.0F);
            float var20;
            var19 = (var20 = this.floatVal1 - 0.01F) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
            if (var3 == null) {
               break label57;
            }

            if (var19 > 0) {
               int var14 = this.field10.fn722();
               fn1(var1, var4, var5, 0.22F, var14, var14, var14, var14, this.floatVal1 * this.field9.fn718());
            }
         }

         var19 = ((this.field12.fn705()) ? 1 : 0);
      }

      label49:
      if (var3 != null) {
         if (var19 != 0) {
            var19 = ((mcObj1.field_1724.method_5805()) ? 1 : 0);
            if (var3 == null) {
               break label49;
            }

            if (var19 != 0) {
               float var15 = mcObj1.field_1724.method_6032();
               float var21;
               var19 = (var21 = var15 - this.field13.fn718()) == 0.0F ? 0 : (var21 < 0.0F ? -1 : 1);
               if (var3 == null) {
                  break label49;
               }

               if (var19 <= 0) {
                  float var17 = 1.0F - var15 / Math.max(1.0F, this.field13.fn718());
                  float var9 = (float)Math.pow(Math.max(0.0, Math.sin(var6 * (4.0F + var17 * 3.0F))), 4.0);
                  int var10 = fn4(20960, 5425849948368217667L);
                  fn1(var1, var4, var5, 0.18F + 0.08F * var17, var10, var10, var10, var10, (0.18F + 0.35F * var17) * (0.5F + 0.5F * var9));
               }
            }
         }

         var19 = ((this.field15.fn705()) ? 1 : 0);
      }

      if (var19 != 0) {
         double var16 = mcObj1.field_1724.method_23317() - mcObj1.field_1724.field_6014;
         double var18 = mcObj1.field_1724.method_23321() - mcObj1.field_1724.field_5969;
         float var11 = (float)Math.sqrt(var16 * var16 + var18 * var18) * 20.0F;
         float var12 = UtilHelper5.fn10((var11 - this.field16.fn718()) / 4.0F);
         float var13 = this.field19.fn5(var12);
         if (var13 > 0.01F) {
            this.fn1(var1, var4, var5, var13, var6);
         }
      }
   }

   private static void fn1(class_332 var0, float var1, float var2, float var3, int var4, int var5, int var6, int var7, float var8) {
      float var9 = var2 * var3;
      float var10 = var1 * var3 * 0.75F;
      ConfigHelper1.fn2(var0, 0.0F, 0.0F, var1, var9, 0.0F, UtilHelper3_2.fn2(var4, var8), UtilHelper3_2.fn3(var4, 0));
      ConfigHelper1.fn2(var0, 0.0F, var2 - var9, var1, var9, 0.0F, UtilHelper3_2.fn3(var6, 0), UtilHelper3_2.fn2(var6, var8));
      ConfigHelper1.fn1(var0, 0.0F, 0.0F, var10, var2, 0.0F, UtilHelper3_2.fn2(var7, var8), UtilHelper3_2.fn3(var7, 0));
      ConfigHelper1.fn1(var0, var1 - var10, 0.0F, var10, var2, 0.0F, UtilHelper3_2.fn3(var5, 0), UtilHelper3_2.fn2(var5, var8));
   }

   private void fn1(class_332 var1, float var2, float var3, float var4, float var5) {
      Module[] var10000 = Category.fn120();
      int var7 = this.field17.fn719();
      Module[] var6 = var10000;
      if (this.arr1.length != var7) {
         Random var8 = new Random(longVal1);
         this.arr1 = new float[var7];
         this.arr2 = new float[var7];
         this.arr3 = new float[var7];
         int var9 = 0;

         while (var9 < var7) {
            this.arr1[var9] = (float)(var8.nextFloat() * Math.PI * 2.0);
            this.arr2[var9] = var8.nextFloat();
            this.arr3[var9] = 0.5F + var8.nextFloat() * 0.8F;
            var9++;
            if (var6 == null) {
               break;
            }
         }
      }

      float var17 = var2 / 2.0F;
      float var18 = var3 / 2.0F;
      float var10 = (float)Math.sqrt(var17 * var17 + var18 * var18);
      int var11 = UtilHelper3_2.fn1(-1, SakuraBootstrap.fn625().fn648(), 0.35F);
      int var12 = 0;

      while (var12 < var7) {
         float var13 = (this.arr2[var12] + var5 * (1.6F + this.arr3[var12])) % 1.0F;
         float var14 = var10 * (1.05F - var13 * 0.45F);
         float var15 = var10 * 0.22F * this.arr3[var12];
         float var16 = var4 * (float)Math.sin(var13 * Math.PI) * 0.55F;
         if (var6 != null) {
            if (!(var16 < 0.01F)) {
               var1.method_51448().pushMatrix();
               var1.method_51448().translate(var17, var18);
               var1.method_51448().rotate(this.arr1[var12]);
               ConfigHelper1.fn1(var1, var14 - var15, -0.6F, var15, 1.2F, 0.6F, UtilHelper3_2.fn3(var11, 0), UtilHelper3_2.fn2(var11, var16));
               var1.method_51448().popMatrix();
            }

            var12++;
         }

         if (var6 == null) {
            break;
         }
      }
   }

   static {
      long var2 = 8946318955620155642L;
      long[] var8 = new long[3];
      int var5 = 0;
      String var6 = "%ÃR1ãåL\u0085\b\u000f\u0002è\u0095Jí·¢£ÛßhûLý";
      int var7 = "%ÃR1ãåL\u0085\b\u000f\u0002è\u0095Jí·¢£ÛßhûLý".length();
      int var4 = 0;
      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var10001 = var5++;
         long var10004 = (
               (var9[0] & 255L) << 56
                  | (var9[1] & 255L) << 48
                  | (var9[2] & 255L) << 40
                  | (var9[3] & 255L) << 32
                  | (var9[4] & 255L) << 24
                  | (var9[5] & 255L) << 16
                  | (var9[6] & 255L) << 8
                  | var9[7] & 255L
            )
            ^ var2;
         byte var10003 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      arr4 = var8;
      arr5 = new Integer[3];
      long var0 = 898712851219929525L;
      long var10002 = 898712851219929592L ^ var0;
      byte var11 = -1;
      longVal1 = var10002;
   }

   private static int fn4(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30627;
      if (arr5[var3] == null) {
         arr5[var3] = (int)(arr4[var3] ^ var1);
      }

      return arr5[var3];
   }
}
