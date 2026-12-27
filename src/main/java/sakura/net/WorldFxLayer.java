package sakura.net;

import java.util.Arrays;
import net.minecraft.class_1921;
import net.minecraft.class_4588;

public final class WorldFxLayer {
   private final class_1921 mcObj1;
   private final boolean flag1;
   private float[] arr1 = new float[12288];
   private float[] arr2 = new float[8192];
   private int[] arr3 = new int[4096];
   private int intVal1;

   public WorldFxLayer(class_1921 var1, boolean var2) {
      this.mcObj1 = var1;
      this.flag1 = var2;
   }

   public void fn652() {
      this.intVal1 = 0;
   }

   private void fn653() {
      int[] var1 = SubCategory.fn639();
      int var10000 = this.intVal1;
      int var10001 = this.arr3.length;
      if (var1 == null) {
         if (this.intVal1 < var10001) {
            return;
         }

         var10000 = this.arr3.length;
         var10001 = 2;
      }

      int var2 = var10000 * var10001;
      this.arr1 = Arrays.copyOf(this.arr1, var2 * 3);
      this.arr2 = Arrays.copyOf(this.arr2, var2 * 2);
      this.arr3 = Arrays.copyOf(this.arr3, var2);
   }

   public void fn2(float var1, float var2, float var3, float var4, float var5, int var6) {
      this.fn653();
      this.arr1[this.intVal1 * 3] = var1;
      this.arr1[this.intVal1 * 3 + 1] = var2;
      this.arr1[this.intVal1 * 3 + 2] = var3;
      this.arr2[this.intVal1 * 2] = var4;
      this.arr2[this.intVal1 * 2 + 1] = var5;
      this.arr3[this.intVal1] = var6;
      this.intVal1++;
   }

   public void fn2(float var1, float var2, float var3, int var4) {
      this.fn653();
      this.arr1[this.intVal1 * 3] = var1;
      this.arr1[this.intVal1 * 3 + 1] = var2;
      this.arr1[this.intVal1 * 3 + 2] = var3;
      this.arr3[this.intVal1] = var4;
      this.intVal1++;
   }

   public void fn654() {
      int[] var1;
      label40: {
         var1 = SubCategory.fn639();
         WorldFxLayer var10000 = this;
         if (var1 == null) {
            if (this.intVal1 >= 4) {
               break label40;
            }

            var10000 = this;
         }

         var10000.intVal1 = 0;
         if (var1 == null) {
            return;
         }
      }

      class_4588 var2 = WorldFxRenderer.mcObj2.method_73477(this.mcObj1);
      int var3 = this.intVal1 - this.intVal1 % 4;
      int var4 = 0;

      WorldFxLayer var5;
      label31: {
         while (var4 < var3) {
            var2.method_22918(WorldFxRenderer.field7, this.arr1[var4 * 3], this.arr1[var4 * 3 + 1], this.arr1[var4 * 3 + 2]);
            if (var1 == null) {
               var5 = this;
               if (var1 != null) {
                  break label31;
               }

               if (this.flag1) {
                  var2.method_22913(this.arr2[var4 * 2], this.arr2[var4 * 2 + 1]);
               }

               var2.method_39415(this.arr3[var4]);
               var4++;
            }

            if (var1 != null) {
               break;
            }
         }

         WorldFxRenderer.mcObj2.method_22994(this.mcObj1);
         var5 = this;
      }

      var5.intVal1 = 0;
   }
}
