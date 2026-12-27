package sakura.core;

import net.minecraft.class_2338;
import net.minecraft.class_310;
import net.minecraft.class_638;
import sakura.module.Module;
import sakura.net.NetEnum2;

public class CoreHelper104 {
   public NetEnum2 field1;
   public double doubleVal1;
   public double doubleVal2;
   public double doubleVal3;
   public double doubleVal4;
   public double doubleVal5;
   public double doubleVal6;
   public float floatVal1;
   public float floatVal2;
   public float floatVal3;
   public float floatVal4;
   public float floatVal5;
   public float floatVal6;

   public boolean fn1(float var1, float var2, boolean var3) {
      Module[] var10000 = Category.fn120();
      this.floatVal1 += var1;
      Module[] var4 = var10000;
      CoreHelper104 var15 = this;
      if (var4 != null) {
         if (this.floatVal1 >= this.floatVal2) {
            return false;
         }

         var15 = this;
      }

      var15.doubleVal5 -= var2 * var1;
      double var5 = Math.pow(0.35, var1);
      this.doubleVal4 *= var5;
      this.doubleVal6 *= var5;
      this.doubleVal5 = this.doubleVal5 * Math.pow(0.8, var1);
      double var7 = this.doubleVal1 + this.doubleVal4 * var1;
      double var9 = this.doubleVal2 + this.doubleVal5 * var1;
      double var11 = this.doubleVal3 + this.doubleVal6 * var1;
      boolean var16 = var3;
      if (var4 != null) {
         label40:
         if (var3) {
            class_638 var17 = class_310.method_1551().field_1687;
            if (var4 != null) {
               if (var17 == null) {
                  break label40;
               }

               var17 = class_310.method_1551().field_1687;
            }

            class_638 var13 = var17;
            class_2338 var14 = class_2338.method_49637(var7, var9, var11);
            boolean var19 = var13.method_8320(var14).method_26220(var13, var14).method_1110();
            if (var4 == null) {
               return var19;
            }

            label33:
            if (!var19) {
               double var18 = this.doubleVal5;
               if (var4 != null) {
                  if (this.doubleVal5 < 0.0) {
                     var9 = this.doubleVal2;
                     this.doubleVal5 = -this.doubleVal5 * 0.35;
                     this.doubleVal4 *= 0.7;
                     this.doubleVal6 *= 0.7;
                     this.floatVal5 *= 0.6F;
                     if (var4 != null) {
                        break label33;
                     }
                  }

                  var7 = this.doubleVal1;
                  var18 = this.doubleVal3;
               }

               var11 = var18;
               this.doubleVal4 = -this.doubleVal4 * 0.3;
               this.doubleVal6 = -this.doubleVal6 * 0.3;
            }
         }

         this.doubleVal1 = var7;
         this.doubleVal2 = var9;
         this.doubleVal3 = var11;
         this.floatVal4 = this.floatVal4 + this.floatVal5 * var1;
         var16 = true;
      }

      return var16;
   }

   public float fn345() {
      float var3;
      float var6;
      label14: {
         Module[] var10000 = Category.fn120();
         float var2 = this.floatVal1 / this.floatVal2;
         Module[] var1 = var10000;
         var3 = Math.min(1.0F, var2 / 0.08F);
         var6 = var2;
         float var10001 = 0.55F;
         if (var1 != null) {
            if (!(var2 > 0.55F)) {
               var6 = 1.0F;
               break label14;
            }

            var6 = 1.0F;
            var10001 = (var2 - 0.55F) / 0.45F;
         }

         var6 -= var10001;
      }

      float var4 = var6;
      return Math.max(0.0F, var3 * var4);
   }
}
