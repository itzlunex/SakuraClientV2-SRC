package sakura.net;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_757;
import net.minecraft.class_4597.class_4598;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import sakura.module.Module;
import sakura.util.VulkanModCompat;

public final class WorldFxRenderer {
   private static class_310 mcObj1;
   private static WorldFxLayer field1;
   private static WorldFxLayer field2;
   private static WorldFxLayer field3;
   private static WorldFxLayer field4;
   private static WorldFxLayer field5;
   private static WorldFxLayer field6;
   public static class_4598 mcObj2;
   public static Matrix4f field7;
   private static double doubleVal1;
   private static double doubleVal2;
   private static double doubleVal3;
   private static Vector3f field8;
   private static Vector3f field9;
   private static Vector3f field10;
   private static class_4184 mcObj3;
   private static class_4587 mcObj4;
   private static List<NetRecord2> list1;
   private static float[][] arr1;
   private static int[][] arr2;
   private static int[][] arr3;
   private static float[][] arr4;
   private static int[][] arr5;
   private static int[][] arr6;
   private static float[][] arr7;
   private static int[][] arr8;
   private static int[][] arr9;
   private static WorldFxLayer field11;
   private static WorldFxLayer field12;
   private static long[] arr10;
   private static Integer[] arr11;

   private WorldFxRenderer() {
   }

   public static void fn3(WorldRenderContext var0) {
      class_4184 var9 = null;
      class_4598 var12 = null;
      field1.fn652();
      field2.fn652();
      int[] var10000 = SubCategory.fn639();
      field3.fn652();
      field4.fn652();
      field5.fn652();
      field6.fn652();
      field11.fn652();
      int[] var1 = var10000;
      field12.fn652();
      list1.clear();
      mcObj2 = null;
      WorldRenderContext var7 = var0;
      if (var1 == null) {
         if (var0 == null) {
            return;
         }

         var7 = var0;
      }

      if (var7.matrices() != null) {
         try {
            label53: {
               class_757 var8 = mcObj1.field_1773;
               if (var1 == null) {
                  if (mcObj1.field_1773 == null) {
                     var9 = null;
                     break label53;
                  }

                  var8 = mcObj1.field_1773;
               }

               var9 = var8.method_19418();
            }

            mcObj3 = var9;
            class_4184 var10 = mcObj3;
            if (var1 == null) {
               if (mcObj3 == null) {
                  return;
               }

               var10 = mcObj3;
            }

            label46: {
               class_243 var2 = var10.method_71156();
               doubleVal1 = var2.field_1352;
               doubleVal2 = var2.field_1351;
               doubleVal3 = var2.field_1350;
               Quaternionf var3 = new Quaternionf(mcObj3.method_23767());
               var3.transform(field8.set(1.0F, 0.0F, 0.0F));
               var3.transform(field9.set(0.0F, 1.0F, 0.0F));
               var3.transform(field10.set(0.0F, 0.0F, -1.0F));
               field7 = new Matrix4f(var0.matrices().method_23760().method_23761());
               mcObj4 = var0.matrices();
               class_4597 var5 = var0.consumers();
               class_4597 var11 = var5;
               if (var1 == null) {
                  if (!(var5 instanceof class_4598)) {
                     var12 = null;
                     break label46;
                  }

                  var11 = var5;
               }

               class_4598 var4 = (class_4598)var11;
               var12 = var4;
            }

            mcObj2 = var12;
         } catch (Throwable var6) {
            VulkanModCompat.fn3("worldfx-begin", "[Sakura] WorldFx: skipping frame after initialization error: " + var6);
            mcObj2 = null;
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void fn655() {
      int[] var0 = SubCategory.fn639();
      if (mcObj2 == null) {
         list1.clear();
         if (var0 == null) {
            return;
         }
      }

      boolean var9 = false /* VF: Semaphore variable */;

      List var10000;
      label138: {
         label118: {
            try {
               var9 = true;
               var10000 = list1;
               if (var0 != null) {
                  var9 = false;
                  break label138;
               }

               if (!list1.isEmpty() && mcObj4 != null) {
                  Iterator var1 = list1.iterator();

                  while (true) {
                     if (var1.hasNext()) {
                        NetRecord2 var2 = (NetRecord2)var1.next();
                        mcObj4.method_22903();
                        mcObj4.method_22904(var2.doubleVal1() - doubleVal1, var2.doubleVal2() - doubleVal2, var2.doubleVal3() - doubleVal3);
                        if (var0 != null) {
                           break;
                        }

                        if (var0 == null) {
                           if (var2.field1() != null) {
                              mcObj4.method_22907(var2.field1());
                           }

                           mcObj4.method_22905(var2.floatVal1(), var2.floatVal1(), var2.floatVal1());
                           mcObj4.method_46416(-0.5F, -0.5F, -0.5F);

                           try {
                              mcObj1.method_1541().method_3353(var2.mcObj1(), mcObj4, mcObj2, var2.intVal1(), class_4608.field_21444);
                           } catch (RuntimeException var11) {
                           }
                        }

                        mcObj4.method_22909();
                        if (var0 == null) {
                           continue;
                        }
                     }

                     try {
                        mcObj2.method_22993();
                     } catch (Throwable var10) {
                        VulkanModCompat.fn3("worldfx-draw", "[Sakura] WorldFx: skipping block rendering after backend error: " + var10);
                     }
                     break;
                  }
               }

               fn1(field1);
               fn1(field2);
               fn1(field6);
               fn1(field4);
               fn1(field5);
               fn1(field3);
               fn1(field12);
               fn1(field11);
               var9 = false;
            } catch (Throwable var12) {
               VulkanModCompat.fn3("worldfx-end", "[Sakura] WorldFx: skipping frame after rendering error: " + var12);
               var9 = false;
               break label118;
            } finally {
               if (var9) {
                  list1.clear();
               }
            }

            var10000 = list1;
            break label138;
         }

         list1.clear();
         return;
      }

      var10000.clear();
   }

   private static void fn1(WorldFxLayer var0) {
      try {
         var0.fn654();
      } catch (Throwable var4) {
         try {
            var0.fn652();
         } catch (Throwable var3) {
         }

         VulkanModCompat.fn3("worldfx-flush", "[Sakura] WorldFx: skipping batch after backend error: " + var4);
      }
   }

   public static class_4184 fn656() {
      return mcObj3;
   }

   public static class_243 fn657() {
      return new class_243(doubleVal1, doubleVal2, doubleVal3);
   }

   public static double fn12(double var0, double var2, double var4) {
      double var6 = var0 - doubleVal1;
      double var8 = var2 - doubleVal2;
      double var10 = var4 - doubleVal3;
      return var6 * var6 + var8 * var8 + var10 * var10;
   }

   public static void fn1(NetEnum2 var0, double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      float var25;
      label30: {
         int[] var11 = SubCategory.fn639();
         int var10000 = var9 >>> 24;
         if (var11 == null) {
            if (var10000 == 0) {
               return;
            }

            var25 = var7;
            if (var11 != null) {
               break label30;
            }

            float var26;
            var10000 = (var26 = var7 - 0.0F) == 0.0F ? 0 : (var26 < 0.0F ? -1 : 1);
         }

         if (var10000 <= 0) {
            return;
         }

         var25 = (float)(var1 - doubleVal1);
      }

      float var12 = var25;
      float var13 = (float)(var3 - doubleVal2);
      float var14 = (float)(var5 - doubleVal3);
      float var15 = var7 * 0.5F;
      float var16 = (float)Math.cos(var8) * var15;
      float var17 = (float)Math.sin(var8) * var15;
      float var18 = field8.x * var16 + field9.x * var17;
      float var19 = field8.y * var16 + field9.y * var17;
      float var20 = field8.z * var16 + field9.z * var17;
      float var21 = -field8.x * var17 + field9.x * var16;
      float var22 = -field8.y * var17 + field9.y * var16;
      float var23 = -field8.z * var17 + field9.z * var16;
      WorldFxLayer var24 = field12;
      var24.fn2(var12 - var18 - var21, var13 - var19 - var22, var14 - var20 - var23, var0.fn640(), var0.fn643(), var9);
      var24.fn2(var12 + var18 - var21, var13 + var19 - var22, var14 + var20 - var23, var0.fn642(), var0.fn643(), var9);
      var24.fn2(var12 + var18 + var21, var13 + var19 + var22, var14 + var20 + var23, var0.fn642(), var0.fn641(), var9);
      var24.fn2(var12 - var18 + var21, var13 - var19 + var22, var14 - var20 + var23, var0.fn640(), var0.fn641(), var9);
   }

   public static void fn2(NetEnum2 var0, double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      float var25;
      label37: {
         int[] var11 = SubCategory.fn639();
         int var10000 = var9 >>> 24;
         if (var11 == null) {
            if (var10000 == 0) {
               return;
            }

            var25 = var7;
            if (var11 != null) {
               break label37;
            }

            float var26;
            var10000 = (var26 = var7 - 0.0F) == 0.0F ? 0 : (var26 < 0.0F ? -1 : 1);
         }

         if (var10000 <= 0) {
            return;
         }

         var25 = (float)(var1 - doubleVal1);
      }

      float var12 = var25;
      float var13 = (float)(var3 - doubleVal2);
      float var14 = (float)(var5 - doubleVal3);
      float var15 = var7 * 0.5F;
      float var16 = (float)Math.cos(var8) * var15;
      float var17 = (float)Math.sin(var8) * var15;
      float var18 = field8.x * var16 + field9.x * var17;
      float var19 = field8.y * var16 + field9.y * var17;
      float var20 = field8.z * var16 + field9.z * var17;
      float var21 = -field8.x * var17 + field9.x * var16;
      float var22 = -field8.y * var17 + field9.y * var16;
      float var23 = -field8.z * var17 + field9.z * var16;
      WorldFxLayer var24 = var10 ? field3 : field4;
      var24.fn2(var12 - var18 - var21, var13 - var19 - var22, var14 - var20 - var23, var0.fn640(), var0.fn643(), var9);
      var24.fn2(var12 + var18 - var21, var13 + var19 - var22, var14 + var20 - var23, var0.fn642(), var0.fn643(), var9);
      var24.fn2(var12 + var18 + var21, var13 + var19 + var22, var14 + var20 + var23, var0.fn642(), var0.fn641(), var9);
      var24.fn2(var12 - var18 + var21, var13 - var19 + var22, var14 - var20 + var23, var0.fn640(), var0.fn641(), var9);
   }

   public static void fn3(NetEnum2 var0, double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      float var19;
      label37: {
         int[] var11 = SubCategory.fn639();
         int var10000 = var9 >>> 24;
         if (var11 == null) {
            if (var10000 == 0) {
               return;
            }

            var19 = var7;
            if (var11 != null) {
               break label37;
            }

            float var20;
            var10000 = (var20 = var7 - 0.0F) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
         }

         if (var10000 <= 0) {
            return;
         }

         var19 = (float)(var1 - doubleVal1);
      }

      float var12 = var19;
      float var13 = (float)(var3 - doubleVal2);
      float var14 = (float)(var5 - doubleVal3);
      float var15 = var7 * 0.5F;
      float var16 = (float)Math.cos(var8) * var15;
      float var17 = (float)Math.sin(var8) * var15;
      WorldFxLayer var18 = var10 ? field3 : field4;
      var18.fn2(var12 - var16 + var17, var13, var14 - var17 - var16, var0.fn640(), var0.fn641(), var9);
      var18.fn2(var12 + var16 + var17, var13, var14 + var17 - var16, var0.fn642(), var0.fn641(), var9);
      var18.fn2(var12 + var16 - var17, var13, var14 + var17 + var16, var0.fn642(), var0.fn643(), var9);
      var18.fn2(var12 - var16 - var17, var13, var14 - var17 + var16, var0.fn640(), var0.fn643(), var9);
   }

   public static void fn1(
      NetEnum2 var0,
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      int var25,
      boolean var26
   ) {
      int[] var27 = SubCategory.fn639();
      int var10000 = var25 >>> 24;
      if (var27 == null) {
         if (var10000 == 0) {
            return;
         }

         var10000 = ((var26) ? 1 : 0);
      }

      WorldFxLayer var28 = var10000 != 0 ? field3 : field4;
      var28.fn2((float)(var1 - doubleVal1), (float)(var3 - doubleVal2), (float)(var5 - doubleVal3), var0.fn640(), var0.fn641(), var25);
      var28.fn2((float)(var7 - doubleVal1), (float)(var9 - doubleVal2), (float)(var11 - doubleVal3), var0.fn642(), var0.fn641(), var25);
      var28.fn2((float)(var13 - doubleVal1), (float)(var15 - doubleVal2), (float)(var17 - doubleVal3), var0.fn642(), var0.fn643(), var25);
      var28.fn2((float)(var19 - doubleVal1), (float)(var21 - doubleVal2), (float)(var23 - doubleVal3), var0.fn640(), var0.fn643(), var25);
   }

   public static void fn1(double[] var0, double[] var1, double[] var2, int var3, float[] var4, int[] var5, NetEnum2 var6) {
      int[] var7 = SubCategory.fn639();
      if (var3 >= 2) {
         float var8 = (var6.fn641() + var6.fn643()) * 0.5F;
         float var9 = var6.fn640();
         float var10 = var6.fn642();
         float[] var11 = new float[var3];
         float[] var12 = new float[var3];
         float[] var13 = new float[var3];
         int var14 = 0;

         int var45;
         label50: {
            while (var14 < var3) {
               int var15 = Math.max(0, var14 - 1);
               int var16 = Math.min(var3 - 1, var14 + 1);
               double var17 = var0[var16] - var0[var15];
               double var19 = var1[var16] - var1[var15];
               double var21 = var2[var16] - var2[var15];
               double var23 = var0[var14] - doubleVal1;
               double var25 = var1[var14] - doubleVal2;
               double var27 = var2[var14] - doubleVal3;
               double var29 = var19 * var27 - var21 * var25;
               double var31 = var21 * var23 - var17 * var27;
               double var33 = var17 * var25 - var19 * var23;
               double var35 = Math.sqrt(var29 * var29 + var31 * var31 + var33 * var33);
               double var10000 = var35;
               double var10001 = 1.0E-7;
               if (var7 == null) {
                  double var46;
                  var45 = (var46 = var35 - 1.0E-7) == 0.0 ? 0 : (var46 < 0.0 ? -1 : 1);
                  if (var7 != null) {
                     break label50;
                  }

                  if (var45 < 0) {
                     var29 = field8.x;
                     var31 = field8.y;
                     var33 = field8.z;
                     var35 = 1.0;
                  }

                  var10000 = var4[var14] * 0.5;
                  var10001 = var35;
               }

               double var37 = var10000 / var10001;
               var11[var14] = (float)(var29 * var37);
               var12[var14] = (float)(var31 * var37);
               var13[var14] = (float)(var33 * var37);
               var14++;
               if (var7 != null) {
                  break;
               }
            }

            var45 = 0;
         }

         var14 = var45;

         while (var14 < var3 - 1) {
            int var40 = var5[var14];
            int var41 = var5[var14 + 1];
            if (var7 == null) {
               if ((var40 | var41) >>> 24 != 0) {
                  float var42 = (float)(var0[var14] - doubleVal1);
                  float var18 = (float)(var1[var14] - doubleVal2);
                  float var43 = (float)(var2[var14] - doubleVal3);
                  float var20 = (float)(var0[var14 + 1] - doubleVal1);
                  float var44 = (float)(var1[var14 + 1] - doubleVal2);
                  float var22 = (float)(var2[var14 + 1] - doubleVal3);
                  field3.fn2(var42 - var11[var14], var18 - var12[var14], var43 - var13[var14], var9, var8, var40);
                  field3.fn2(var42 + var11[var14], var18 + var12[var14], var43 + var13[var14], var10, var8, var40);
                  field3.fn2(var20 + var11[var14 + 1], var44 + var12[var14 + 1], var22 + var13[var14 + 1], var10, var8, var41);
                  field3.fn2(var20 - var11[var14 + 1], var44 - var12[var14 + 1], var22 - var13[var14 + 1], var9, var8, var41);
               }

               var14++;
            }

            if (var7 != null) {
               break;
            }
         }
      }
   }

   public static void fn2(double var0, double var2, double var4, int var6) {
      field11.fn2((float)(var0 - doubleVal1), (float)(var2 - doubleVal2), (float)(var4 - doubleVal3), var6);
   }

   public static void fn1(double var0, double var2, double var4, double var6, double var8, double var10, float var12, int var13) {
      int[] var14 = SubCategory.fn639();
      if (var13 >>> 24 != 0) {
         double var15 = var6 - var0;
         double var17 = var8 - var2;
         double var19 = var10 - var4;
         double var21 = (var0 + var6) * 0.5 - doubleVal1;
         double var23 = (var2 + var8) * 0.5 - doubleVal2;
         double var25 = (var4 + var10) * 0.5 - doubleVal3;
         double var27 = var17 * var25 - var19 * var23;
         double var29 = var19 * var21 - var15 * var25;
         double var31 = var15 * var23 - var17 * var21;
         double var33 = Math.sqrt(var27 * var27 + var29 * var29 + var31 * var31);
         double var10000 = var33;
         double var10001 = 1.0E-7;
         if (var14 == null) {
            if (var33 < 1.0E-7) {
               return;
            }

            var10000 = var12 * 0.5;
            var10001 = var33;
         }

         double var35 = var10000 / var10001;
         float var37 = (float)(var27 * var35);
         float var38 = (float)(var29 * var35);
         float var39 = (float)(var31 * var35);
         NetEnum2 var40 = NetEnum2.field2;
         float var41 = (var40.fn641() + var40.fn643()) * 0.5F;
         float var42 = (float)(var0 - doubleVal1);
         float var43 = (float)(var2 - doubleVal2);
         float var44 = (float)(var4 - doubleVal3);
         float var45 = (float)(var6 - doubleVal1);
         float var46 = (float)(var8 - doubleVal2);
         float var47 = (float)(var10 - doubleVal3);
         field11.fn2(var42 - var37, var43 - var38, var44 - var39, var13);
         field11.fn2(var42 + var37, var43 + var38, var44 + var39, var13);
         field11.fn2(var45 + var37, var46 + var38, var47 + var39, var13);
         field11.fn2(var45 - var37, var46 - var38, var47 - var39, var13);
      }
   }

   public static void fn2(double var0, double var2, double var4, double var6, double var8, double var10, float var12, int var13) {
      int[] var14 = SubCategory.fn639();
      if (var13 >>> 24 != 0) {
         double var15 = var6 - var0;
         double var17 = var8 - var2;
         double var19 = var10 - var4;
         double var21 = (var0 + var6) * 0.5 - doubleVal1;
         double var23 = (var2 + var8) * 0.5 - doubleVal2;
         double var25 = (var4 + var10) * 0.5 - doubleVal3;
         double var27 = var17 * var25 - var19 * var23;
         double var29 = var19 * var21 - var15 * var25;
         double var31 = var15 * var23 - var17 * var21;
         double var33 = Math.sqrt(var27 * var27 + var29 * var29 + var31 * var31);
         double var10000 = var33;
         double var10001 = 1.0E-7;
         if (var14 == null) {
            if (var33 < 1.0E-7) {
               return;
            }

            var10000 = var12 * 0.5;
            var10001 = var33;
         }

         double var35 = var10000 / var10001;
         float var37 = (float)(var27 * var35);
         float var38 = (float)(var29 * var35);
         float var39 = (float)(var31 * var35);
         NetEnum2 var40 = NetEnum2.field2;
         float var41 = (var40.fn641() + var40.fn643()) * 0.5F;
         float var42 = (float)(var0 - doubleVal1);
         float var43 = (float)(var2 - doubleVal2);
         float var44 = (float)(var4 - doubleVal3);
         float var45 = (float)(var6 - doubleVal1);
         float var46 = (float)(var8 - doubleVal2);
         float var47 = (float)(var10 - doubleVal3);
         field3.fn2(var42 - var37, var43 - var38, var44 - var39, var40.fn640(), var41, var13);
         field3.fn2(var42 + var37, var43 + var38, var44 + var39, var40.fn642(), var41, var13);
         field3.fn2(var45 + var37, var46 + var38, var47 + var39, var40.fn642(), var41, var13);
         field3.fn2(var45 - var37, var46 - var38, var47 - var39, var40.fn640(), var41, var13);
      }
   }

   public static void fn1(double var0, double var2, double var4, float var6, float var7, int var8, NetEnum2 var9, float var10) {
      int[] var11 = SubCategory.fn639();
      int var10000 = var8 >>> 24;
      if (var11 == null) {
         if (var10000 == 0) {
            return;
         }

         float var28;
         var10000 = (var28 = var6 - 0.0F) == 0.0F ? 0 : (var28 < 0.0F ? -1 : 1);
      }

      if (var11 == null) {
         if (var10000 <= 0) {
            return;
         }

         var10000 = 72;
      }

      int var12 = var10000;
      float var13 = (var9.fn641() + var9.fn643()) * 0.5F;
      float var14 = Math.max(0.001F, var6 - var7 * 0.5F);
      float var15 = var6 + var7 * 0.5F;
      float var16 = (float)(var2 - doubleVal2);
      int var17 = 0;

      while (var17 < var12) {
         double var18 = var10 + var17 * Math.PI * 2.0 / var12;
         double var20 = var10 + (var17 + 1) * Math.PI * 2.0 / var12;
         float var22 = (float)Math.cos(var18);
         float var23 = (float)Math.sin(var18);
         float var24 = (float)Math.cos(var20);
         float var25 = (float)Math.sin(var20);
         float var26 = (float)(var0 - doubleVal1);
         float var27 = (float)(var4 - doubleVal3);
         field3.fn2(var26 + var22 * var14, var16, var27 + var23 * var14, var9.fn640(), var13, var8);
         field3.fn2(var26 + var22 * var15, var16, var27 + var23 * var15, var9.fn642(), var13, var8);
         field3.fn2(var26 + var24 * var15, var16, var27 + var25 * var15, var9.fn642(), var13, var8);
         field3.fn2(var26 + var24 * var14, var16, var27 + var25 * var14, var9.fn640(), var13, var8);
         var17++;
         if (var11 != null) {
            break;
         }
      }
   }

   public static void fn1(double var0, double var2, double var4, double var6, double var8, double var10, int var12, int var13, int var14, float var15) {
      int[] var16;
      label21: {
         int[] var10000 = SubCategory.fn639();
         int var17 = NetHelper1.fn8(var13, 0.35F);
         var16 = var10000;
         fn1(var0, var8, var4, var12, var6, var8, var4, var12, var6, var8, var10, var12, var0, var8, var10, var12, false);
         fn1(var0, var2, var4, var17, var6, var2, var4, var17, var6, var8, var4, var13, var0, var8, var4, var13, false);
         fn1(var0, var2, var10, var17, var6, var2, var10, var17, var6, var8, var10, var13, var0, var8, var10, var13, false);
         fn1(var0, var2, var4, var17, var0, var2, var10, var17, var0, var8, var10, var13, var0, var8, var4, var13, false);
         fn1(var6, var2, var4, var17, var6, var2, var10, var17, var6, var8, var10, var13, var6, var8, var4, var13, false);
         int var19 = var14 >>> 24;
         if (var16 == null) {
            if (var19 == 0) {
               break label21;
            }

            var19 = NetHelper1.fn8(var14, 0.4F);
         }

         int var18 = var19;
         fn2(var0, var8, var4, var6, var8, var4, var15, var14);
         fn2(var6, var8, var4, var6, var8, var10, var15, var14);
         fn2(var6, var8, var10, var0, var8, var10, var15, var14);
         fn2(var0, var8, var10, var0, var8, var4, var15, var14);
         fn2(var0, var2, var4, var0, var8, var4, var15, var18);
         fn2(var6, var2, var4, var6, var8, var4, var15, var18);
         fn2(var6, var2, var10, var6, var8, var10, var15, var18);
         fn2(var0, var2, var10, var0, var8, var10, var15, var18);
      }

      if (var16 != null) {
         Module.fn2(new int[2]);
      }
   }

   public static void fn1(NetEnum1 var0, double var1, double var3, double var5, float var7, Quaternionf var8, int var9, int var10, float var11) {
      int[][] var25 = null;
      int[] var12 = SubCategory.fn639();

      float[][] var13 = switch (var0) {
         case OCTAHEDRON -> arr1;
         case TETRAHEDRON -> arr4;
         case CUBE -> arr7;
      };

      int[][] var14 = switch (var0) {
         case OCTAHEDRON -> arr2;
         case TETRAHEDRON -> arr5;
         case CUBE -> arr8;
      };

      int[][] var15 = switch (var0) {
         case OCTAHEDRON -> arr3;
         case TETRAHEDRON -> arr6;
         case CUBE -> arr9;
      };
      float var16 = var7 * (var0 == NetEnum1.OCTAHEDRON ? 0.5F : 0.45F);
      double[] var17 = new double[var13.length];
      double[] var18 = new double[var13.length];
      double[] var19 = new double[var13.length];
      Vector3f var20 = new Vector3f();
      int var21 = 0;

      int var22;
      label81: {
         label80:
         while (true) {
            if (var21 < var13.length) {
               var8.transform(var20.set(var13[var21][0] * var16, var13[var21][1] * var16, var13[var21][2] * var16));
               var17[var21] = var1 + var20.x;
               var18[var21] = var3 + var20.y;
               var19[var21] = var5 + var20.z;
               var21++;
               if (var12 != null) {
                  break;
               }

               if (var12 == null) {
                  continue;
               }
            }

            if (var9 >>> 24 != 0) {
               var25 = var14;
               var22 = var14.length;
               int var23 = 0;

               while (var23 < var22) {
                  int[] var24 = var25[var23];
                  fn1(
                     var17[var24[0]],
                     var18[var24[0]],
                     var19[var24[0]],
                     var9,
                     var17[var24[1]],
                     var18[var24[1]],
                     var19[var24[1]],
                     var9,
                     var17[var24[2]],
                     var18[var24[2]],
                     var19[var24[2]],
                     var9,
                     var17[var24[3]],
                     var18[var24[3]],
                     var19[var24[3]],
                     var9,
                     false
                  );
                  var23++;
                  if (var12 != null) {
                     break label81;
                  }

                  if (var12 != null) {
                     break label80;
                  }
               }
            }
            break;
         }

         var25 = var15;
         var22 = var15.length;
      }

      int var26 = 0;

      while (var26 < var22) {
         int[] var27 = var25[var26];
         fn2(var17[var27[0]], var18[var27[0]], var19[var27[0]], var17[var27[1]], var18[var27[1]], var19[var27[1]], var11, var10);
         var26++;
         if (var12 != null) {
            break;
         }
      }

      if (Module.fn277() == null) {
         SubCategory.fn3(new int[3]);
      }
   }

   public static void fn1(class_2680 var0, double var1, double var3, double var5, float var7, Quaternionf var8, int var9) {
      if (var0 != null && !(var7 <= 0.01F)) {
         list1.add(new NetRecord2(var0, var1, var3, var5, var7, var8 == null ? null : new Quaternionf(var8), var9));
      }
   }

   public static void fn1(
      double var0,
      double var2,
      double var4,
      int var6,
      double var7,
      double var9,
      double var11,
      int var13,
      double var14,
      double var16,
      double var18,
      int var20,
      double var21,
      double var23,
      double var25,
      int var27,
      boolean var28
   ) {
      int[] var29 = SubCategory.fn639();
      int var10000 = (var6 | var13 | var20 | var27) >>> 24;
      if (var29 == null) {
         if (var10000 == 0) {
            return;
         }

         var10000 = ((var28) ? 1 : 0);
      }

      WorldFxLayer var30 = var10000 != 0 ? field5 : field6;
      var30.fn2((float)(var0 - doubleVal1), (float)(var2 - doubleVal2), (float)(var4 - doubleVal3), var6);
      var30.fn2((float)(var7 - doubleVal1), (float)(var9 - doubleVal2), (float)(var11 - doubleVal3), var13);
      var30.fn2((float)(var14 - doubleVal1), (float)(var16 - doubleVal2), (float)(var18 - doubleVal3), var20);
      var30.fn2((float)(var21 - doubleVal1), (float)(var23 - doubleVal2), (float)(var25 - doubleVal3), var27);
   }

   public static void fn1(float var0, float var1, float var2, int var3, int var4) {
      int[] var10000 = SubCategory.fn639();
      byte var6 = 48;
      int var7 = 0;
      int[] var5 = var10000;

      while (var7 < var6) {
         double var8 = var7 * Math.PI * 2.0 / var6;
         double var10 = (var7 + 1) * Math.PI * 2.0 / var6;
         float var12 = (float)Math.cos(var8) * var0;
         float var13 = (float)Math.sin(var8) * var0;
         float var14 = (float)Math.cos(var10) * var0;
         float var15 = (float)Math.sin(var10) * var0;
         field1.fn2(var12, var1, var13, var3);
         field1.fn2(var14, var1, var15, var3);
         field1.fn2(var14, var2, var15, var4);
         field1.fn2(var12, var2, var13, var4);
         field1.fn2(var12, var2, var13, var4);
         field1.fn2(var14, var2, var15, var4);
         field1.fn2(0.0F, var2 + var0 * 0.2F, 0.0F, var4);
         field1.fn2(0.0F, var2 + var0 * 0.2F, 0.0F, var4);
         var7++;
         if (var5 != null) {
            break;
         }
      }
   }

   public static void fn1(float var0, float[] var1, int[] var2) {
      byte var4 = 48;
      int[] var10000 = SubCategory.fn639();
      int var5 = var1.length - 1;
      int var6 = 0;
      int[] var3 = var10000;

      while (var6 < var4) {
         double var7 = var6 * Math.PI * 2.0 / var4;
         double var9 = (var6 + 1) * Math.PI * 2.0 / var4;
         float var11 = (float)Math.cos(var7) * var0;
         float var12 = (float)Math.sin(var7) * var0;
         float var13 = (float)Math.cos(var9) * var0;
         float var14 = (float)Math.sin(var9) * var0;
         int var15 = 0;

         while (true) {
            if (var15 < var5) {
               field1.fn2(var11, var1[var15], var12, var2[var15]);
               field1.fn2(var13, var1[var15], var14, var2[var15]);
               field1.fn2(var13, var1[var15 + 1], var14, var2[var15 + 1]);
               field1.fn2(var11, var1[var15 + 1], var12, var2[var15 + 1]);
               var15++;
               if (var3 != null) {
                  break;
               }

               if (var3 == null) {
                  continue;
               }
            }

            field1.fn2(var11, var1[var5], var12, var2[var5]);
            field1.fn2(var13, var1[var5], var14, var2[var5]);
            field1.fn2(0.0F, var1[var5] + var0 * 0.25F, 0.0F, var2[var5]);
            field1.fn2(0.0F, var1[var5] + var0 * 0.25F, 0.0F, var2[var5]);
            var6++;
            break;
         }

         if (var3 != null) {
            break;
         }
      }
   }

   public static void fn1(float var0, float var1, float var2, int var3, float var4, float var5, float var6, int[] var7, int[] var8, float var9) {
      int[] var10000 = SubCategory.fn639();
      int var11 = 0;
      int[] var10 = var10000;

      while (var11 < var3) {
         double var12 = var11 * Math.PI * 2.0 / var3;
         double var14 = (var11 + 1) * Math.PI * 2.0 / var3;
         float var16 = (float)Math.cos(var12) * var0;
         float var17 = (float)Math.sin(var12) * var0;
         float var18 = (float)Math.cos(var14) * var0;
         float var19 = (float)Math.sin(var14) * var0;
         float var20 = (float)var11 / var3 * var4 + var5;
         float var21 = (float)(var11 + 1) / var3 * var4 + var5;
         float var22 = (float)Math.sin(var12 * 3.0 + var9 * 0.35) * var6;
         float var23 = (float)Math.sin(var14 * 3.0 + var9 * 0.35) * var6;
         field2.fn2(var16, var1, var17, var20, 1.0F, var7[var11]);
         field2.fn2(var18, var1, var19, var21, 1.0F, var7[var11 + 1]);
         field2.fn2(var18, var2, var19, var21 + var23, 0.0F, var8[var11 + 1]);
         field2.fn2(var16, var2, var17, var20 + var22, 0.0F, var8[var11]);
         var11++;
         if (var10 != null) {
            break;
         }
      }
   }

   static {
      label999: {
      long var0 = 3503802096199527553L;
      long[] var6 = new long[19];
      int var3 = 0;
      String var4 = ">Ó\u00822\u008e\u008a¡Ò¸¯Áæò\u00126¶÷÷\u0085\u0019ûíÊ\u0083¶vÕ\u00136Yê\u001d\u001e\u0085â\u0000\u0099'ìctEmøÙþQ\u008fº\u009aP)¯É½ö\u0018Óq\u0088\u00ad\u0086 ö\u009e\u0098å)Û +\u0006\u008ctg»\u000f\u0001!]·ùÓØ\u0098öw*K'\u0096U!'Ñ\b®\u00ad-°'ud\u0083Ù\u001fê\u0097Ì¨\u001e\u0082IhD\u001d\u001aÜßmO\u001e<ç\u0002\u0096«\u009câ\u009f}Èô×Ö´";
      int var5 = ">Ó\u00822\u008e\u008a¡Ò¸¯Áæò\u00126¶÷÷\u0085\u0019ûíÊ\u0083¶vÕ\u00136Yê\u001d\u001e\u0085â\u0000\u0099'ìctEmøÙþQ\u008fº\u009aP)¯É½ö\u0018Óq\u0088\u00ad\u0086 ö\u009e\u0098å)Û +\u0006\u008ctg»\u000f\u0001!]·ùÓØ\u0098öw*K'\u0096U!'Ñ\b®\u00ad-°'ud\u0083Ù\u001fê\u0097Ì¨\u001e\u0082IhD\u001d\u001aÜßmO\u001e<ç\u0002\u0096«\u009câ\u009f}Èô×Ö´"
         .length();
      int var2 = 0;
      label44:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
         long var10002 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var15 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var15;
                  if (var2 >= var5) {
                     arr10 = var6;
                     arr11 = new Integer[19];
                     mcObj1 = class_310.method_1551();
                     field1 = new WorldFxLayer(NetHelper1_2.mcObj8, false);
                     field2 = new WorldFxLayer(NetHelper1_2.mcObj6, true);
                     field3 = new WorldFxLayer(NetHelper1_2.mcObj3, true);
                     field4 = new WorldFxLayer(NetHelper1_2.mcObj4, true);
                     field5 = new WorldFxLayer(NetHelper1_2.mcObj7, false);
                     field6 = new WorldFxLayer(NetHelper1_2.mcObj8, false);
                     field7 = new Matrix4f();
                     field8 = new Vector3f();
                     field9 = new Vector3f();
                     field10 = new Vector3f();
                     list1 = new ArrayList<>();
                     float[][] var9 = new float[fn22(9636, 1384826969011066290L)][];
                     var9[0] = new float[]{-1.0F, -1.0F, -1.0F};
                     var9[1] = new float[]{1.0F, -1.0F, -1.0F};
                     var9[2] = new float[]{1.0F, 1.0F, -1.0F};
                     var9[3] = new float[]{-1.0F, 1.0F, -1.0F};
                     var9[4] = new float[]{-1.0F, -1.0F, 1.0F};
                     var9[5] = new float[]{1.0F, -1.0F, 1.0F};
                     var9[6] = new float[]{1.0F, 1.0F, 1.0F};
                     var9[7] = new float[]{-1.0F, 1.0F, 1.0F};
                     arr1 = var9;
                     arr2 = new int[][]{{0, 1, 2, 3}, {4, 5, 6, 7}, {0, 1, 5, 4}, {2, 3, 7, 6}, {1, 2, 6, 5}, {0, 3, 7, 4}};
                     arr3 = new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 0}, {4, 5}, {5, 6}, {6, 7}, {7, 4}, {0, 4}, {1, 5}, {2, 6}, {3, 7}};
                     arr4 = new float[][]{{1.0F, 1.0F, 1.0F}, {1.0F, -1.0F, -1.0F}, {-1.0F, 1.0F, -1.0F}, {-1.0F, -1.0F, 1.0F}};
                     arr5 = new int[][]{{0, 1, 2, 2}, {0, 1, 3, 3}, {0, 2, 3, 3}, {1, 2, 3, 3}};
                     int[][] var10 = new int[fn22(27191, 7460145548133128753L)][];
                     var10[0] = new int[]{0, 1};
                     var10[1] = new int[]{0, 2};
                     var10[2] = new int[]{0, 3};
                     var10[3] = new int[]{1, 2};
                     var10[4] = new int[]{1, 3};
                     var10[5] = new int[]{2, 3};
                     arr6 = var10;
                     arr7 = new float[][]{
                        {1.0F, 0.0F, 0.0F}, {-1.0F, 0.0F, 0.0F}, {0.0F, 1.3F, 0.0F}, {0.0F, -1.3F, 0.0F}, {0.0F, 0.0F, 1.0F}, {0.0F, 0.0F, -1.0F}
                     };
                     arr8 = new int[][]{{2, 0, 4, 4}, {2, 4, 1, 1}, {2, 1, 5, 5}, {2, 5, 0, 0}, {3, 0, 4, 4}, {3, 4, 1, 1}, {3, 1, 5, 5}, {3, 5, 0, 0}};
                     arr9 = new int[][]{{2, 0}, {2, 1}, {2, 4}, {2, 5}, {3, 0}, {3, 1}, {3, 4}, {3, 5}, {0, 4}, {4, 1}, {1, 5}, {5, 0}};
                     field11 = new WorldFxLayer(NetHelper1_2.mcObj9, false);
                     field12 = new WorldFxLayer(NetHelper1_2.mcObj10, true);
                     break label999;
                  }
                  break;
               default:
                  var10000[var10001] = var15;
                  if (var2 < var5) {
                     continue label44;
                  }

                  var4 = "bÆænÀtù;½\u008f*êU\u0005Tw";
                  var5 = "bÆænÀtù;½\u008f*êU\u0005Tw".length();
                  var2 = 0;
            }

            int var12 = var2;
            var2 += 8;
            var7 = var4.substring(var12, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
            var10002 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var10003 = 0;
         }
      }
         }
   }

   private static Throwable fn22(Throwable var0) {
      return var0;
   }

   private static int fn22(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12295;
      if (arr11[var3] == null) {
         arr11[var3] = (int)(arr10[var3] ^ var1);
      }

      return arr11[var3];
   }
}
