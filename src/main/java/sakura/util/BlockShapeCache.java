package sakura.util;

import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2350.class_2351;
import sakura.module.Module;

public final class BlockShapeCache {
   public final int intVal1;
   public final int intVal2;
   public final double[] arr1;
   public final double[] arr2;
   public final double[] arr3;
   private final double[] arr4;
   private final double[] arr5;
   private final double[] arr6;
   private final double[] arr7;
   private final double[] arr8;
   private int[] arr9;
   private int[] arr10;
   private double[] arr11;
   private boolean[] arr12;
   private int intVal3;
   private double doubleVal1;
   private boolean flag1;
   public double doubleVal2 = 9.8;
   public double doubleVal3 = 0.02;
   public double doubleVal4;
   public int intVal4;
   public double doubleVal5;
   public double doubleVal6;
   public double doubleVal7;
   public double doubleVal8;
   public boolean flag2;
   public boolean flag3;
   public double doubleVal9;
   public double doubleVal10;
   public double doubleVal11;
   public double doubleVal12;
   public double doubleVal13;
   public double doubleVal14;
   public double doubleVal15;
   public double doubleVal16;
   public double doubleVal17;
   public double doubleVal18;

   public BlockShapeCache(int var1, int var2, double var3, double var5, double[] var7) {
      int var16 = 0;
      int[] var10000 = UtilHelper3_2.fn69();
      this.doubleVal4 = 0.8;
      this.intVal4 = 5;
      this.flag2 = true;
      this.flag3 = true;
      this.doubleVal17 = 0.16;
      this.doubleVal18 = 0.45;
      int[] var8 = var10000;
      this.intVal1 = var1;
      this.intVal2 = var2;
      int var9 = var1 * var2;
      this.arr1 = new double[var9];
      this.arr2 = new double[var9];
      this.arr3 = new double[var9];
      this.arr4 = new double[var9];
      this.arr5 = new double[var9];
      this.arr6 = new double[var9];
      this.arr7 = new double[var9];
      this.arr8 = new double[var9];
      int var10 = 0;

      while (true) {
         if (var10 < var1) {
            var16 = 0;
            if (var8 == null) {
               break;
            }

            int var11 = 0;

            label98: {
               while (var11 < var2) {
                  int var12 = this.fn2(var10, var11);
                  this.arr7[var12] = ((double)var10 / (var1 - 1) - 0.5) * var3 * (1.0 + var5 * var11 / (var2 - 1));
                  this.arr8[var12] = (double)var11 / (var2 - 1) * var7[var10];
                  var11++;
                  if (var8 == null) {
                     break label98;
                  }

                  if (var8 == null) {
                     Module.fn2(new int[5]);
                     break;
                  }
               }

               var10++;
            }

            if (var8 != null) {
               continue;
            }
         }

         var10 = var9 * 8;
         this.arr9 = new int[var10];
         this.arr10 = new int[var10];
         this.arr11 = new double[var10];
         this.arr12 = new boolean[var10];
         var16 = 0;
         break;
      }

      int var14 = var16;

      label82:
      while (true) {
         int var17 = var14;
         int var10001 = var1;

         label80:
         while (var17 < var10001) {
            int var15 = 0;

            while (var15 < var2) {
               var17 = var14 + 1;
               var10001 = var1;
               if (var8 == null) {
                  continue label80;
               }

               if (var8 != null) {
                  if (var17 < var1) {
                     this.fn1(this.fn2(var14, var15), this.fn2(var14 + 1, var15), false);
                  }

                  var17 = var15 + 1;
                  var10001 = var2;
               }

               if (var8 != null) {
                  if (var17 < var10001) {
                     this.fn1(this.fn2(var14, var15), this.fn2(var14, var15 + 1), false);
                  }

                  var17 = var14 + 1;
                  var10001 = var1;
               }

               label71:
               if (var8 != null) {
                  if (var17 < var10001) {
                     var17 = var15 + 1;
                     var10001 = var2;
                     if (var8 == null) {
                        break label71;
                     }

                     if (var17 < var2) {
                        this.fn1(this.fn2(var14, var15), this.fn2(var14 + 1, var15 + 1), false);
                        this.fn1(this.fn2(var14 + 1, var15), this.fn2(var14, var15 + 1), false);
                     }
                  }

                  var17 = var14 + 2;
                  var10001 = var1;
               }

               if (var8 != null) {
                  if (var17 < var10001) {
                     this.fn1(this.fn2(var14, var15), this.fn2(var14 + 2, var15), true);
                  }

                  var17 = var15 + 2;
                  var10001 = var2;
               }

               if (var17 < var10001) {
                  this.fn1(this.fn2(var14, var15), this.fn2(var14, var15 + 2), true);
               }

               var15++;
               if (var8 == null) {
                  break;
               }
            }

            var14++;
            if (var8 == null) {
               return;
            }
            continue label82;
         }

         return;
      }
   }

   public int fn2(int var1, int var2) {
      return var2 * this.intVal1 + var1;
   }

   private void fn1(int var1, int var2, boolean var3) {
      this.arr9[this.intVal3] = var1;
      this.arr10[this.intVal3] = var2;
      double var4 = this.arr7[var1] - this.arr7[var2];
      double var6 = this.arr8[var1] - this.arr8[var2];
      this.arr11[this.intVal3] = Math.sqrt(var4 * var4 + var6 * var6);
      this.arr12[this.intVal3] = var3;
      this.intVal3++;
   }

   public void fn2(double var1, double var3, double var5) {
      int[] var10000 = UtilHelper3_2.fn69();
      int var8 = 0;
      int[] var7 = var10000;

      while (true) {
         if (var8 < this.arr1.length) {
            this.arr1[var8] = this.arr4[var8] = var1 + this.doubleVal15 * this.arr7[var8] + this.doubleVal13 * (this.doubleVal17 + 0.05);
            this.arr2[var8] = this.arr5[var8] = var3 - this.arr8[var8];
            this.arr3[var8] = this.arr6[var8] = var5 + this.doubleVal16 * this.arr7[var8] + this.doubleVal14 * (this.doubleVal17 + 0.05);
            var8++;
            if (var7 == null) {
               break;
            }

            if (var7 != null) {
               continue;
            }
         }

         this.flag1 = true;
         break;
      }
   }

   public boolean fn48() {
      return this.flag1;
   }

   public void fn1(double var1, double var3, double var5, double var7, double var9) {
      boolean var23 = false;
      int[] var11 = UtilHelper3_2.fn69();
      BlockShapeCache var10000 = this;
      if (var11 != null) {
         if (!this.flag1) {
            this.fn2(var3, var5, var7);
         }

         var10000 = this;
      }

      double var12 = var10000.arr1[this.fn2(this.intVal1 / 2, 0)] - var3;
      double var14 = this.arr3[this.fn2(this.intVal1 / 2, 0)] - var7;
      double var16 = this.arr2[this.fn2(this.intVal1 / 2, 0)] - var5;
      double var21 = var12 * var12 + var16 * var16 + var14 * var14;
      if (var11 != null) {
         if (var21 > 25.0) {
            this.fn2(var3, var5, var7);
         }

         this.doubleVal1 = Math.min(this.doubleVal1 + var1, 0.1);
         var21 = 0.011111111111111112;
      }

      double var18 = var21;

      while (this.doubleVal1 >= var18) {
         this.doubleVal1 -= var18;
         this.fn1(var18, var9);
         this.fn3(var3, var5, var7);
         int var20 = 0;

         label69: {
            while (true) {
               if (var20 < this.intVal4) {
                  this.fn49();
                  var10000 = this;
                  if (var11 != null) {
                     var23 = this.flag3;
                     if (var11 == null) {
                        break;
                     }

                     if (this.flag3) {
                        this.fn50();
                     }

                     var10000 = this;
                  }

                  var10000.fn3(var3, var5, var7);
                  var20++;
                  if (var11 != null) {
                     continue;
                  }
               }

               var10000 = this;
               if (var11 == null) {
                  break label69;
               }

               var23 = this.flag2;
               break;
            }

            if (!var23) {
               continue;
            }

            var10000 = this;
         }

         var10000.fn51();
         if (var11 == null) {
            break;
         }
      }

      if (Module.fn277() == null) {
         UtilHelper3_2.fn1(new int[1]);
      }
   }

   private void fn1(double var1, double var3) {
      double var22 = 0.0;
      double var24 = 0.0;
      int[] var10000 = UtilHelper3_2.fn69();
      double var6 = 1.0 - this.doubleVal3;
      int[] var5 = var10000;
      double var8 = var1 * var1;
      int var10 = this.intVal1;

      while (var10 < this.arr1.length) {
         double var11;
         double var13;
         double var15;
         label31: {
            var11 = (this.arr1[var10] - this.arr4[var10]) * var6;
            var13 = (this.arr2[var10] - this.arr5[var10]) * var6;
            var15 = (this.arr3[var10] - this.arr6[var10]) * var6;
            this.arr4[var10] = this.arr1[var10];
            this.arr5[var10] = this.arr2[var10];
            this.arr6[var10] = this.arr3[var10];
            double var21 = this.doubleVal8;
            double var10001 = 0.0;
            if (var5 != null) {
               if (this.doubleVal8 == 0.0) {
                  var22 = 0.0;
                  break label31;
               }

               var21 = this.doubleVal8;
               var10001 = Math.sin(var3 * 2.1 + this.arr1[var10] * 1.7 + this.arr2[var10] * 0.9)
                  + 0.6 * Math.sin(var3 * 3.7 + this.arr3[var10] * 2.3 - this.arr2[var10] * 1.3);
            }

            var22 = var21 * var10001;
         }

         double var17;
         label25: {
            var17 = var22;
            double var23 = this.doubleVal8;
            double var25 = 0.0;
            if (var5 != null) {
               if (this.doubleVal8 == 0.0) {
                  var24 = 0.0;
                  break label25;
               }

               var23 = this.doubleVal8 * 0.6;
               var25 = Math.sin(var3 * 2.9 + this.arr3[var10] * 1.1 + this.arr1[var10] * 0.7);
            }

            var24 = var23 * var25;
         }

         double var19 = var24;
         this.arr1[var10] = this.arr1[var10] + (var11 + (this.doubleVal5 + var17) * var8);
         this.arr2[var10] = this.arr2[var10] + (var13 + (this.doubleVal6 - this.doubleVal2 + var19) * var8);
         this.arr3[var10] = this.arr3[var10] + (var15 + (this.doubleVal7 + var17 * 0.7) * var8);
         var10++;
         if (var5 == null) {
            break;
         }
      }
   }

   private void fn3(double var1, double var3, double var5) {
      int[] var10000 = UtilHelper3_2.fn69();
      int var8 = 0;
      int[] var7 = var10000;

      while (var8 < this.intVal1) {
         int var9 = this.fn2(var8, 0);
         this.arr1[var9] = this.arr4[var9] = var1 + this.doubleVal15 * this.arr7[var9];
         this.arr2[var9] = this.arr5[var9] = var3;
         this.arr3[var9] = this.arr6[var9] = var5 + this.doubleVal16 * this.arr7[var9];
         var8++;
         if (var7 == null) {
            break;
         }
      }
   }

   private void fn49() {
      int var23 = 0;
      double var2 = Math.max(0.05, Math.min(1.0, this.doubleVal4));
      int[] var10000 = UtilHelper3_2.fn69();
      int var4 = 0;
      int[] var1 = var10000;

      while (var4 < this.intVal3) {
         int var5 = this.arr9[var4];
         int var6 = this.arr10[var4];
         double var7 = this.arr1[var6] - this.arr1[var5];
         double var9 = this.arr2[var6] - this.arr2[var5];
         double var11 = this.arr3[var6] - this.arr3[var5];
         double var13 = Math.sqrt(var7 * var7 + var9 * var9 + var11 * var11);
         if (var1 != null) {
            label53:
            if (!(var13 < 1.0E-9)) {
               double var15 = this.arr12[var4] ? var2 * 0.5 : 1.0;
               double var17 = (var13 - this.arr11[var4]) / var13 * 0.5 * var15;
               int var21 = var5;
               if (var1 != null) {
                  var21 = var5 < this.intVal1 ? 1 : 0;
               }

               int var19 = var21;
               int var22 = var6;
               if (var1 != null) {
                  var22 = var6 < this.intVal1 ? 1 : 0;
               }

               int var20;
               var20 = var22;
               var23 = var19;
               label60:
               if (var1 != null) {
                  if (var19 != 0) {
                     var23 = var20;
                     if (var1 == null) {
                        break label60;
                     }

                     if (var20 != 0) {
                        break label53;
                     }
                  }

                  var23 = var19;
               }

               if (var1 != null) {
                  if (var23 != 0) {
                     var17 *= 2.0;
                     this.arr1[var6] = this.arr1[var6] - var7 * var17;
                     this.arr2[var6] = this.arr2[var6] - var9 * var17;
                     this.arr3[var6] = this.arr3[var6] - var11 * var17;
                     if (var1 != null) {
                        break label53;
                     }
                  }

                  var23 = var20;
               }

               if (var23 != 0) {
                  var17 *= 2.0;
                  this.arr1[var5] = this.arr1[var5] + var7 * var17;
                  this.arr2[var5] = this.arr2[var5] + var9 * var17;
                  this.arr3[var5] = this.arr3[var5] + var11 * var17;
                  if (var1 != null) {
                     break label53;
                  }
               }

               this.arr1[var5] = this.arr1[var5] + var7 * var17;
               this.arr2[var5] = this.arr2[var5] + var9 * var17;
               this.arr3[var5] = this.arr3[var5] + var11 * var17;
               this.arr1[var6] = this.arr1[var6] - var7 * var17;
               this.arr2[var6] = this.arr2[var6] - var9 * var17;
               this.arr3[var6] = this.arr3[var6] - var11 * var17;
            }

            var4++;
         }

         if (var1 == null) {
            break;
         }
      }
   }

   private void fn50() {
      int[] var10000 = UtilHelper3_2.fn69();
      int var2 = this.intVal1;
      int[] var1 = var10000;

      while (var2 < this.arr1.length) {
         double var3 = this.arr1[var2] - this.doubleVal9;
         double var5 = this.arr3[var2] - this.doubleVal11;
         double var7 = this.arr2[var2] - this.doubleVal10;
         label28:
         if (var1 != null) {
            if (!(var7 < -0.05)) {
               double var9 = var3 * this.doubleVal15 + var5 * this.doubleVal16;
               if (var1 == null) {
                  break label28;
               }

               if (!(Math.abs(var9) > this.doubleVal18)) {
                  double var11 = var3 * this.doubleVal13 + var5 * this.doubleVal14;
                  if (var1 == null) {
                     break label28;
                  }

                  if (var11 < this.doubleVal17) {
                     double var13 = this.doubleVal17 - var11;
                     this.arr1[var2] = this.arr1[var2] + this.doubleVal13 * var13;
                     this.arr3[var2] = this.arr3[var2] + this.doubleVal14 * var13;
                  }
               }
            }

            var2++;
         }

         if (var1 == null) {
            break;
         }
      }
   }

   private void fn51() {
      int[] var10000 = UtilHelper3_2.fn69();
      class_310 var2 = class_310.method_1551();
      int[] var1 = var10000;
      if (var2.field_1687 != null) {
         class_2339 var3 = new class_2339();
         int var4 = this.intVal1;

         while (var4 < this.arr1.length) {
            var3.method_10102(Math.floor(this.arr1[var4]), Math.floor(this.arr2[var4]), Math.floor(this.arr3[var4]));
            class_2680 var5 = var2.field_1687.method_8320(var3);
            label32:
            if (var1 != null) {
               if (!var5.method_26215()) {
                  class_265 var6 = var5.method_26220(var2.field_1687, var3);
                  if (var1 == null) {
                     break label32;
                  }

                  if (!var6.method_1110()) {
                     double var7 = var3.method_10264() + var6.method_1105(class_2351.field_11052) + 0.02;
                     if (var1 == null) {
                        break label32;
                     }

                     if (this.arr2[var4] < var7 && var7 - this.arr2[var4] < 0.6) {
                        this.arr2[var4] = var7;
                        this.arr4[var4] = this.arr1[var4] + (this.arr4[var4] - this.arr1[var4]) * 0.5;
                        this.arr6[var4] = this.arr3[var4] + (this.arr6[var4] - this.arr3[var4]) * 0.5;
                        this.arr5[var4] = this.arr2[var4];
                     }
                  }
               }

               var4++;
            }

            if (var1 == null) {
               break;
            }
         }
      }
   }
}
