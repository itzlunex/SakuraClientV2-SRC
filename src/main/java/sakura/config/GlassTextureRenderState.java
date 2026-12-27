package sakura.config;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_4588;
import net.minecraft.class_8030;
import org.joml.Matrix3x2f;
import org.joml.Vector2f;
import org.jspecify.annotations.Nullable;
import sakura.module.Module;
import sakura.net.NetHelper1_2;

public record GlassTextureRenderState(
   RenderPipeline field1,
   Matrix3x2f field2,
   float floatVal1,
   float floatVal2,
   float floatVal3,
   float floatVal4,
   float floatVal5,
   float floatVal6,
   int intVal1,
   int intVal2,
   int intVal3,
   int intVal4,
   class_8030 mcObj1,
   class_8030 mcObj2
) implements class_11244 {
   private static final long[] arr1;
   private static final Integer[] arr2;

   public static GlassTextureRenderState fn1(
      RenderPipeline var0,
      Matrix3x2f var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      int var8,
      int var9,
      int var10,
      int var11,
      @Nullable class_8030 var12
   ) {
      String[] var10000 = ConfigHelper1.fn620();
      float var14 = fn1(var0, var7);
      String[] var13 = var10000;
      class_8030 var15 = new class_8030(
            (int)Math.floor(var2 - var14), (int)Math.floor(var3 - var14), (int)Math.ceil(var4 + var14 * 2.0F) + 1, (int)Math.ceil(var5 + var14 * 2.0F) + 1
         )
         .method_71523(var1);
      class_8030 var17 = var12;
      if (var13 != null) {
         var17 = var12 != null ? var12.method_49701(var15) : var15;
      }

      class_8030 var16 = var17;
      return new GlassTextureRenderState(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var16);
   }

   private static float fn1(RenderPipeline var0, float var1) {
      return (var0 == NetHelper1_2.field3 ? var1 : 0.0F) + 1.5F;
   }

   public void method_70917(class_4588 var1) {
      float var3 = fn1(this.field1, this.floatVal6);
      float var4 = this.floatVal3 / 2.0F;
      String[] var10002 = ConfigHelper1.fn620();
      float var5 = this.floatVal4 / 2.0F;
      float var6 = this.floatVal1 + var4;
      String[] var2 = var10002;
      float var7 = this.floatVal2 + var5;
      float var8 = Math.max(0.0F, Math.min(this.floatVal5, Math.min(var4, var5)));
      float var9 = var8 + 4096.0F * Math.round(Math.max(0.0F, this.floatVal6) * 2.0F);
      int var10 = Math.min(fn20(2770, 2297262932935857098L), Math.round(var4 * 4.0F));
      int var11 = Math.min(32767, Math.round(var5 * 4.0F));
      this.fn1(var1, this.floatVal1 - var3, this.floatVal2 - var3, var6, var7, var9, var10, var11, this.intVal1);
      this.fn1(var1, this.floatVal1 - var3, this.floatVal2 + this.floatVal4 + var3, var6, var7, var9, var10, var11, this.intVal4);
      this.fn1(var1, this.floatVal1 + this.floatVal3 + var3, this.floatVal2 + this.floatVal4 + var3, var6, var7, var9, var10, var11, this.intVal3);
      this.fn1(var1, this.floatVal1 + this.floatVal3 + var3, this.floatVal2 - var3, var6, var7, var9, var10, var11, this.intVal2);
      if (var2 == null) {
         Module.fn2(new int[5]);
      }
   }

   private void fn1(class_4588 var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8, int var9) {
      Vector2f var10 = this.field2.transformPosition(var2, var3, new Vector2f());
      var1.method_22912(var10.x, var10.y, var6).method_39415(var9).method_22913(var2 - var4, var3 - var5).method_22921(var7, var8);
   }

   public class_11231 comp_4056() {
      return class_11231.method_70899();
   }

   public RenderPipeline comp_4055() {
      return this.field1;
   }

   public class_8030 comp_4069() {
      return this.mcObj1;
   }

   public class_8030 comp_4274() {
      return this.mcObj2;
   }

   static {
      long var0 = 3359127373626788611L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "½(`áñ¢}oK:ñ§Õ\u0000ç6";
      int var5 = "½(`áñ¢}oK:ñ§Õ\u0000ç6".length();
      int var2 = 0;
      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var10001 = var3++;
         long var10004 = (
               (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L
            )
            ^ var0;
         byte var10003 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      arr1 = var6;
      arr2 = new Integer[2];
   }

   private static int fn20(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22809;
      if (arr2[var3] == null) {
         arr2[var3] = (int)(arr1[var3] ^ var1);
      }

      return arr2[var3];
   }
}
