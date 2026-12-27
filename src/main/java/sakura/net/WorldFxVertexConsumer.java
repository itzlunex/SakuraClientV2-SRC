package sakura.net;

import net.minecraft.class_4588;

public final class WorldFxVertexConsumer implements class_4588 {
   private final class_4588 mcObj1;
   private final float floatVal1;
   private final float floatVal2;
   private final float floatVal3;
   private final boolean flag1;

   public WorldFxVertexConsumer(class_4588 var1, int var2, float var3, boolean var4) {
      this.mcObj1 = var1;
      float var5 = Math.max(0.0F, Math.min(1.0F, var3));
      this.floatVal1 = 1.0F - var5 + var5 * ((var2 >> 16 & 0xFF) / 255.0F);
      this.floatVal2 = 1.0F - var5 + var5 * ((var2 >> 8 & 0xFF) / 255.0F);
      this.floatVal3 = 1.0F - var5 + var5 * ((var2 & 0xFF) / 255.0F);
      this.flag1 = var4;
   }

   public class_4588 method_22912(float var1, float var2, float var3) {
      this.mcObj1.method_22912(var1, var2, var3);
      return this;
   }

   public class_4588 method_1336(int var1, int var2, int var3, int var4) {
      this.mcObj1
         .method_1336(
            Math.min(255, (int)(var1 * this.floatVal1)), Math.min(255, (int)(var2 * this.floatVal2)), Math.min(255, (int)(var3 * this.floatVal3)), var4
         );
      return this;
   }

   public class_4588 method_39415(int var1) {
      int var2 = var1 >>> 24 & 0xFF;
      int var3 = Math.min(255, (int)((var1 >> 16 & 0xFF) * this.floatVal1));
      int var4 = Math.min(255, (int)((var1 >> 8 & 0xFF) * this.floatVal2));
      int var5 = Math.min(255, (int)((var1 & 0xFF) * this.floatVal3));
      this.mcObj1.method_39415(var2 << 24 | var3 << 16 | var4 << 8 | var5);
      return this;
   }

   public class_4588 method_22913(float var1, float var2) {
      this.mcObj1.method_22913(var1, var2);
      return this;
   }

   public class_4588 method_60796(int var1, int var2) {
      this.mcObj1.method_60796(var1, var2);
      return this;
   }

   public class_4588 method_22921(int var1, int var2) {
      int[] var3 = SubCategory.fn639();
      if (var3 == null) {
         if (this.flag1) {
            this.mcObj1.method_22921(Math.max(var1, 240), Math.max(var2, 240));
            if (var3 == null) {
               return this;
            }
         }

         this.mcObj1.method_22921(var1, var2);
      }

      return this;
   }

   public class_4588 method_22914(float var1, float var2, float var3) {
      this.mcObj1.method_22914(var1, var2, var3);
      return this;
   }

   public class_4588 method_75298(float var1) {
      this.mcObj1.method_75298(var1);
      return this;
   }
}
