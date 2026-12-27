package sakura.core;

import net.minecraft.class_1324;
import sakura.module.Module;

public final class CoreHelper41 {
   private class_1324 mcObj1;
   private double doubleVal1;
   private double doubleVal2;

   public CoreHelper41() {
   }

   public void fn1(class_1324 var1, double var2) {
      int var5 = 0;
      label51: {
         class_1324 var6;
         label53: {
            label54: {
               Module[] var4;
               label55: {
                  var4 = Category.fn120();
                  var6 = this.mcObj1;
                  if (var4 != null) {
                     if (this.mcObj1 != var1) {
                        this.fn259();
                        if (var4 != null) {
                           if (var1 == null) {
                              return;
                           }

                           this.mcObj1 = var1;
                           this.doubleVal1 = var1.method_6201();
                        }

                        if (var4 != null) {
                           break label55;
                        }
                     }

                     var6 = var1;
                  }

                  if (var4 != null) {
                     if (var6 == null) {
                        return;
                     }

                     var6 = var1;
                  }

                  var5 = Double.compare(var6.method_6201(), this.doubleVal2);
                  if (var4 == null) {
                     break label54;
                  }

                  if (var5 != 0) {
                     this.doubleVal1 = var1.method_6201();
                  }
               }

               var6 = var1;
               if (var4 == null) {
                  break label53;
               }

               var5 = Double.compare(var1.method_6201(), var2);
            }

            if (var5 == 0) {
               break label51;
            }

            var6 = var1;
         }

         var6.method_6192(var2);
      }

      this.doubleVal2 = var1.method_6201();
   }

   public void fn259() {
      CoreHelper41 var10000;
      Module[] var1 = Category.fn120();
      var10000 = this;
      label17:
      if (var1 != null) {
         if (this.mcObj1 != null) {
            var10000 = this;
            if (var1 == null) {
               break label17;
            }

            if (Double.compare(this.mcObj1.method_6201(), this.doubleVal2) == 0) {
               this.mcObj1.method_6192(this.doubleVal1);
            }
         }

         var10000 = this;
      }

      var10000.mcObj1 = null;
   }
}
