package sakura.config;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_4588;
import net.minecraft.class_8030;
import org.joml.Matrix3x2f;
import org.jspecify.annotations.Nullable;

public record GlassQuadRenderState(
   RenderPipeline field1, class_11231 mcObj1, Matrix3x2f field2, float[] arr1, int[] arr2, int intVal1, class_8030 mcObj2, class_8030 mcObj3
) implements class_11244 {
   public static final int intVal2 = 8;

   @Nullable
   public static GlassQuadRenderState fn1(RenderPipeline var0, class_11231 var1, Matrix3x2f var2, float[] var3, int[] var4, int var5, @Nullable class_8030 var6) {
      String[] var7 = ConfigHelper1.fn620();
      if (var5 <= 0) {
         return null;
      } else {
         float var8 = Float.MAX_VALUE;
         float var9 = Float.MAX_VALUE;
         float var10 = -Float.MAX_VALUE;
         float var11 = -Float.MAX_VALUE;
         int var12 = 0;

         while (var12 < var5) {
            int var13 = var12 * 8;
            var8 = Math.min(var8, var3[var13]);
            var9 = Math.min(var9, var3[var13 + 1]);
            var10 = Math.max(var10, var3[var13 + 2]);
            var11 = Math.max(var11, var3[var13 + 3]);
            var12++;
            if (var7 == null) {
               break;
            }
         }

         class_8030 var14 = new class_8030((int)Math.floor(var8), (int)Math.floor(var9), (int)Math.ceil(var10 - var8) + 1, (int)Math.ceil(var11 - var9) + 1)
            .method_71523(var2);
         class_8030 var10000 = var6;
         if (var7 != null) {
            var10000 = var6 != null ? var6.method_49701(var14) : var14;
         }

         class_8030 var15 = var10000;
         return new GlassQuadRenderState(var0, var1, var2, var3, var4, var5, var6, var15);
      }
   }

   public void method_70917(class_4588 var1) {
      String[] var10000 = ConfigHelper1.fn620();
      int var3 = 0;
      String[] var2 = var10000;

      while (var3 < this.intVal1) {
         int var4 = var3 * 8;
         float var5 = this.arr1[var4];
         float var6 = this.arr1[var4 + 1];
         float var7 = this.arr1[var4 + 2];
         float var8 = this.arr1[var4 + 3];
         float var9 = this.arr1[var4 + 4];
         float var10 = this.arr1[var4 + 5];
         float var11 = this.arr1[var4 + 6];
         float var12 = this.arr1[var4 + 7];
         int var13 = this.arr2[var3];
         var1.method_70815(this.field2, var5, var6).method_22913(var9, var10).method_39415(var13);
         var1.method_70815(this.field2, var5, var8).method_22913(var9, var12).method_39415(var13);
         var1.method_70815(this.field2, var7, var8).method_22913(var11, var12).method_39415(var13);
         var1.method_70815(this.field2, var7, var6).method_22913(var11, var10).method_39415(var13);
         var3++;
         if (var2 == null) {
            break;
         }
      }
   }

   public RenderPipeline comp_4055() {
      return this.field1;
   }

   public class_11231 comp_4056() {
      return this.mcObj1;
   }

   public class_8030 comp_4069() {
      return this.mcObj2;
   }

   public class_8030 comp_4274() {
      return this.mcObj3;
   }
}
