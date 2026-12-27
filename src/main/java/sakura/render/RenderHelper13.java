package sakura.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import it.unimi.dsi.fastutil.floats.FloatArrayList;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.awt.Color;
import net.minecraft.class_243;
import net.minecraft.class_287;
import net.minecraft.class_310;
import net.minecraft.class_4588;
import sakura.module.Module;

public final class RenderHelper13 {
   public final RenderPipeline field1;
   private final FloatArrayList field2 = new FloatArrayList();
   private final IntArrayList field3 = new IntArrayList();
   private final IntArrayList field4 = new IntArrayList();
   private double doubleVal1;
   private double doubleVal2;
   private double doubleVal3;
   private float floatVal1;
   private float floatVal2;
   private float floatVal3;
   private float floatVal4;
   private float floatVal5;
   private int intVal1;
   private boolean flag1;

   public RenderHelper13(RenderPipeline var1) {
      this.field1 = var1;
   }

   public void fn696() {
      class_243 var1 = class_310.method_1551().field_1773.method_19418().method_71156();
      this.fn14(var1.field_1352, var1.field_1351, var1.field_1350);
   }

   public void fn14(double var1, double var3, double var5) {
      this.doubleVal1 = var1;
      this.doubleVal2 = var3;
      this.doubleVal3 = var5;
      this.field2.clear();
      this.field3.clear();
      this.field4.clear();
      this.flag1 = true;
   }

   public void fn697() {
      this.flag1 = false;
   }

   public boolean fn698() {
      return this.flag1;
   }

   public void fn28(int var1, int var2) {
   }

   public RenderHelper13 fn15(double var1, double var3, double var5) {
      this.floatVal1 = (float)(var1 - this.doubleVal1);
      this.floatVal2 = (float)(var3 - this.doubleVal2);
      this.floatVal3 = (float)(var5 - this.doubleVal3);
      return this;
   }

   public RenderHelper13 fn10(double var1, double var3) {
      this.floatVal4 = (float)var1;
      this.floatVal5 = (float)var3;
      return this;
   }

   public RenderHelper13 fn1(Color var1) {
      this.intVal1 = var1.getRGB();
      return this;
   }

   public int fn699() {
      this.field2.add(this.floatVal1);
      this.field2.add(this.floatVal2);
      this.field2.add(this.floatVal3);
      this.field2.add(this.floatVal4);
      this.field2.add(this.floatVal5);
      this.field3.add(this.intVal1);
      return this.field3.size() - 1;
   }

   public void fn8(int var1, int var2, int var3) {
      this.field4.add(var1);
      this.field4.add(var2);
      this.field4.add(var3);
   }

   public void fn6(int var1, int var2, int var3, int var4) {
      this.fn8(var1, var2, var3);
      this.fn8(var3, var4, var1);
   }

   public int fn700() {
      return this.field4.size();
   }

   public void fn1(class_287 var1, boolean var2) {
      Module[] var10000 = LyricsRenderEngine.fn693();
      int var4 = 0;
      Module[] var3 = var10000;

      while (var4 < this.field4.size()) {
         int var5 = this.field4.getInt(var4);
         class_4588 var6 = var1.method_22912(this.field2.getFloat(var5 * 5), this.field2.getFloat(var5 * 5 + 1), this.field2.getFloat(var5 * 5 + 2));
         if (var3 == null) {
            if (var2) {
               var6.method_22913(this.field2.getFloat(var5 * 5 + 3), this.field2.getFloat(var5 * 5 + 4));
            }

            var6.method_39415(this.field3.getInt(var5));
            var4++;
         }

         if (var3 != null) {
            break;
         }
      }
   }
}
