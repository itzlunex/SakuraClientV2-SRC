package sakura.util;

public class UtilHelper5 {
   private float floatVal1;
   private float floatVal2;
   private final float floatVal3;

   public UtilHelper5(float var1, float var2) {
      this.floatVal1 = var1;
      this.floatVal2 = var1;
      this.floatVal3 = var2;
   }

   public float fn5(float var1) {
      this.floatVal2 = var1;
      float var3 = UtilHelper1.fn18();
      int[] var10000 = UtilHelper3_2.fn69();
      this.floatVal1 = this.floatVal1 + (var1 - this.floatVal1) * (1.0F - (float)Math.exp(-this.floatVal3 * var3));
      int[] var2 = var10000;
      float var4 = Math.abs(var1 - this.floatVal1);
      if (var2 != null) {
         if (var4 < 5.0E-4F) {
            this.floatVal1 = var1;
         }

         var4 = this.floatVal1;
      }

      return var4;
   }

   public float fn29() {
      return this.floatVal1;
   }

   public void fn6(float var1) {
      this.floatVal1 = var1;
      this.floatVal2 = var1;
   }

   public static float fn7(float var0) {
      var0 = fn10(var0);
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   public static float fn8(float var0) {
      var0 = fn10(var0);
      return (float)(-(Math.cos(Math.PI * var0) - 1.0) / 2.0);
   }

   public static float fn9(float var0) {
      var0 = fn10(var0);
      float var1 = 1.70158F;
      float var2 = var1 + 1.0F;
      float var3 = var0 - 1.0F;
      return 1.0F + var2 * var3 * var3 * var3 + var1 * var3 * var3;
   }

   public static float fn10(float var0) {
      return Math.max(0.0F, Math.min(1.0F, var0));
   }
}
