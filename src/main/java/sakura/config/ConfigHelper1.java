package sakura.config;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.class_10799;
import net.minecraft.class_11231;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_7532;
import net.minecraft.class_8030;
import net.minecraft.class_8685;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.joml.Matrix3x2f;
import org.joml.Vector2f;
import sakura.core.CoreHelper19;
import sakura.net.NetEnum2;
import sakura.net.NetHelper1_2;
import sakura.net.SubCategory;
import sakura.util.UtilHelper3_2;

public final class ConfigHelper1 {
   private static final class_310 mcObj1;
   public static float floatVal1;
   public static boolean flag1;
   private static final float[] arr1;
   private static int intVal1;
   private static String[] arr2 = new String[0];
   private static final long[] arr3;
   private static final Integer[] arr4;

   private ConfigHelper1() {
   }

   public static void fn48(float var0) {
      arr1[intVal1++] = floatVal1;
      floatVal1 *= var0;
   }

   public static void fn619() {
      floatVal1 = arr1[--intVal1];
   }

   private static int fn60(int var0) {
      String[] var1 = fn620();
      float var3;
      int var10000 = (var3 = floatVal1 - 0.999F) == 0.0F ? 0 : (var3 < 0.0F ? -1 : 1);
      if (var1 != null) {
         if (var10000 >= 0) {
            return var0;
         }

         var10000 = var0;
      }

      return UtilHelper3_2.fn2(var10000, floatVal1);
   }

   public static void fn1(class_332 var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      int var7 = fn60(var6);
      fn1(var0, NetHelper1_2.field1, var1, var2, var3, var4, var5, 0.0F, var7, var7, var7, var7);
   }

   public static void fn1(class_332 var0, float var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      int var8 = fn60(var6);
      int var9 = fn60(var7);
      fn1(var0, NetHelper1_2.field1, var1, var2, var3, var4, var5, 0.0F, var8, var9, var9, var8);
   }

   public static void fn2(class_332 var0, float var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      int var8 = fn60(var6);
      int var9 = fn60(var7);
      fn1(var0, NetHelper1_2.field1, var1, var2, var3, var4, var5, 0.0F, var8, var8, var9, var9);
   }

   public static void fn1(class_332 var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      int var8 = fn60(var7);
      fn1(var0, NetHelper1_2.field2, var1, var2, var3, var4, var5, var6, var8, var8, var8, var8);
   }

   public static void fn1(class_332 var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      int var9 = fn60(var7);
      int var10 = fn60(var8);
      fn1(var0, NetHelper1_2.field2, var1, var2, var3, var4, var5, var6, var9, var10, var10, var9);
   }

   public static void fn2(class_332 var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      int var8 = fn60(var7);
      fn1(var0, NetHelper1_2.field3, var1, var2, var3, var4, var5, var6, var8, var8, var8, var8);
   }

   public static void fn3(class_332 var0, float var1, float var2, float var3, int var4) {
      fn1(var0, var1 - var3, var2 - var3, var3 * 2.0F, var3 * 2.0F, var3, var4);
   }

   private static void fn1(
      class_332 var0, RenderPipeline var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, int var10, int var11
   ) {
      String[] var12 = fn620();
      float var13;
      int var10000 = (var13 = var4 - 0.0F) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1);
      if (var12 != null) {
         if (var10000 <= 0) {
            return;
         }

         float var14;
         var10000 = (var14 = var5 - 0.0F) == 0.0F ? 0 : (var14 < 0.0F ? -1 : 1);
      }

      if (var12 != null) {
         if (var10000 <= 0) {
            return;
         }

         var10000 = (var8 | var9 | var10 | var11) >>> 24;
      }

      if (var10000 != 0) {
         fn_submitGuiElement(
            var0,
            GlassTextureRenderState.fn1(
               var1, new Matrix3x2f(var0.method_51448()), var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, fn_scissorPeek(var0)
            )
         );
      }
   }

   public static void fn1(class_332 var0, SubCategory var1, float var2, float var3, float var4, int var5) {
      String[] var6 = fn620();
      if (var1 == SubCategory.field41) {
         CoreHelper19.fn2(var0, var2, var3, var4, var5);
         if (var6 != null) {
            return;
         }
      }

      class_11231 var7 = class_11231.method_70900(mcObj1.method_1531().method_4619(NetHelper1_2.mcObj2).method_71659(), NetHelper1_2.fn650());
      fn1(var0, class_10799.field_56883, var7, var2, var3, var2 + var4, var3 + var4, var1.fn634(), var1.fn635(), var1.fn636(), var1.fn637(), fn60(var5));
   }

   public static void fn1(class_332 var0, NetEnum2 var1, float var2, float var3, float var4, int var5, boolean var6) {
      class_11231 var7 = class_11231.method_70900(mcObj1.method_1531().method_4619(NetHelper1_2.mcObj1).method_71659(), NetHelper1_2.fn650());
      fn1(
         var0,
         var6 ? NetHelper1_2.field4 : class_10799.field_56883,
         var7,
         var2,
         var3,
         var2 + var4,
         var3 + var4,
         var1.fn640(),
         var1.fn641(),
         var1.fn642(),
         var1.fn643(),
         fn60(var5)
      );
   }

   private static void fn1(
      class_332 var0,
      RenderPipeline var1,
      class_11231 var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      int var11
   ) {
      String[] var12 = fn620();
      int var10000 = var11 >>> 24;
      if (var12 != null) {
         if (var10000 == 0) {
            return;
         }

         var10000 = 8;
      }

      float[] var15 = new float[var10000];
      var15[0] = var3;
      var15[1] = var4;
      var15[2] = var5;
      var15[3] = var6;
      var15[4] = var7;
      var15[5] = var8;
      var15[6] = var9;
      var15[7] = var10;
      float[] var13 = var15;
      GlassQuadRenderState var14 = GlassQuadRenderState.fn1(
         var1, var2, new Matrix3x2f(var0.method_51448()), var13, new int[]{var11}, 1, fn_scissorPeek(var0)
      );
      if (var14 != null) {
         fn_submitGuiElement(var0, var14);
      }
   }

   public static void fn1(class_332 var0, class_8685 var1, float var2, float var3, float var4) {
      var0.method_51448().pushMatrix();
      var0.method_51448().translate(var2, var3);
      float var5 = var4 / 16.0F;
      var0.method_51448().scale(var5, var5);
      class_7532.method_44443(var0, var1, 0, 0, 16, fn60(-1));
      var0.method_51448().popMatrix();
   }

   public static void fn1(class_332 var0, class_1799 var1, float var2, float var3, float var4, boolean var5) {
      var0.method_51448().pushMatrix();
      String[] var10000 = fn620();
      var0.method_51448().translate(var2, var3);
      float var7 = var4 / 16.0F;
      var0.method_51448().scale(var7, var7);
      var0.method_51427(var1, 0, 0);
      String[] var6 = var10000;
      if (var6 != null) {
         if (var5) {
            var0.method_51431(mcObj1.field_1772, var1, 0, 0);
         }

         var0.method_51448().popMatrix();
      }
   }

   public static float fn2(class_332 var0, String var1, float var2, float var3, float var4, int var5) {
      return fn1(var0, var1, var2, var3, var4, var5, false);
   }

   public static float fn3(class_332 var0, String var1, float var2, float var3, float var4, int var5) {
      return fn1(var0, var1, var2, var3, var4, var5, true);
   }

   public static float fn1(class_332 var0, String var1, float var2, float var3, float var4, int var5, boolean var6) {
      ConfigHelper3 var35 = null;
      String[] var7 = fn620();
      String var10000 = var1;
      if (var7 != null) {
         if (var1 == null) {
            return 0.0F;
         }

         var10000 = var1;
      }

      int var34 = ((var10000.isEmpty()) ? 1 : 0);
      if (var7 != null) {
         if (var34 != 0) {
            return 0.0F;
         }

         var5 = fn60(var5);
         var34 = var5 >>> 24;
      }

      if (var7 != null) {
         if (var34 == 0) {
            return fn1(var1, var4, var6);
         }

         var34 = ((fn89(var1)) ? 1 : 0);
      }

      if (var7 != null) {
         if (var34 != 0) {
            return FontGlyphAtlas.fn5(var0, var1, var2, var3, var4, var5, var6);
         }

         var34 = ((flag1) ? 1 : 0);
      }

      if (var34 != 0) {
         float var31 = var4 / 8.5F;
         var0.method_51448().pushMatrix();
         var0.method_51448().translate(var2, var3 + var4 * 0.12F);
         var0.method_51448().scale(var31, var31);
         var0.method_51433(mcObj1.field_1772, var1, 0, 0, var5, false);
         var0.method_51448().popMatrix();
         return fn1(var1, var4, var6);
      } else {
         Matrix3x2f var8 = new Matrix3x2f(var0.method_51448());
         float var9 = (float)Math.sqrt(var8.m00() * var8.m00() + var8.m01() * var8.m01());
         float var10 = mcObj1.method_22683().method_4495();
         float var11 = var10 * var9;
         int var12 = Math.max(5, Math.round(var4 * var11));
         ConfigHelper3 var13 = GlassFontRenderer.fn4(var12, var6);
         float var14 = 1.0F / var11;
         Vector2f var15 = var8.transformPosition(var2, var3, new Vector2f());
         float var16 = (Math.round(var15.x * var10) - var15.x * var10) / var11;
         float var17 = (Math.round(var15.y * var10) - var15.y * var10) / var11;
         float var18 = var2 + var16;
         float var19 = var3 + var17;
         int var20 = var1.length();
         float[] var21 = new float[var20 * 8];
         int[] var22 = new int[var20];
         int var23 = 0;
         float var24 = 0.0F;
         int var25 = 0;

         while (true) {
            if (var25 < var20) {
               char var26 = var1.charAt(var25);
               var35 = var13;
               if (var7 == null) {
                  break;
               }

               ConfigHelper2 var27 = var13.fn61(var26);
               if (var7 != null) {
                  if (var27 != null) {
                     if (var26 != ' ') {
                        float var28 = var18 + (Math.round(var24) - var13.intVal2) * var14;
                        float var29 = var19 - var13.intVal2 * var14;
                        int var30 = var23 * 8;
                        var21[var30] = var28;
                        var21[var30 + 1] = var29;
                        var21[var30 + 2] = var28 + var27.intVal1 * var14;
                        var21[var30 + 3] = var29 + var27.intVal2 * var14;
                        var21[var30 + 4] = var27.floatVal1;
                        var21[var30 + 5] = var27.floatVal2;
                        var21[var30 + 6] = var27.floatVal3;
                        var21[var30 + 7] = var27.floatVal4;
                        var22[var23] = var5;
                        var23++;
                     }

                     var24 += var27.floatVal5;
                  }

                  var25++;
               }

               if (var7 != null) {
                  continue;
               }
            }

            var35 = var13;
            break;
         }

         class_11231 var32 = class_11231.method_70900(var35.mcObj2.method_71659(), NetHelper1_2.fn650());
         GlassQuadRenderState var33 = GlassQuadRenderState.fn1(class_10799.field_56883, var32, var8, var21, var22, var23, fn_scissorPeek(var0));
         if (var33 != null) {
            fn_submitGuiElement(var0, var33);
         }

         return var24 * var14;
      }
   }

   public static float fn2(class_332 var0, String var1, float var2, float var3, float var4, int var5, boolean var6) {
      return fn1(var0, var1, var2, var3 - fn2(var4, var6) - fn3(var4, var6) / 2.0F, var4, var5, var6);
   }

   public static float fn3(class_332 var0, String var1, float var2, float var3, float var4, int var5, boolean var6) {
      float var7 = fn1(var1, var4, var6);
      return fn2(var0, var1, var2 - var7 / 2.0F, var3, var4, var5, var6);
   }

   public static float fn4(class_332 var0, String var1, float var2, float var3, float var4, int var5, boolean var6) {
      float var7 = fn1(var1, var4, var6);
      return fn2(var0, var1, var2 - var7, var3, var4, var5, var6);
   }

   public static float fn1(String var0, float var1, boolean var2) {
      String[] var3 = fn620();
      String var10000 = var0;
      if (var3 != null) {
         if (var0 == null) {
            return 0.0F;
         }

         var10000 = var0;
      }

      int var4 = ((var10000.isEmpty()) ? 1 : 0);
      if (var3 != null) {
         if (var4 != 0) {
            return 0.0F;
         }

         var4 = ((fn89(var0)) ? 1 : 0);
      }

      if (var3 != null) {
         if (var4 != 0) {
            return FontGlyphAtlas.fn2(var0, var1, var2);
         }

         var4 = ((flag1) ? 1 : 0);
      }

      if (var3 != null) {
         if (var4 == 0) {
            return GlassFontRenderer.fn3(var0, var1, var2);
         }

         var4 = mcObj1.field_1772.method_1727(var0);
      }

      return var4 * var1 / 8.5F;
   }

   public static float fn2(float var0, boolean var1) {
      return flag1 ? var0 * 0.12F : GlassFontRenderer.fn4(var0, var1);
   }

   public static float fn3(float var0, boolean var1) {
      return flag1 ? var0 * 7.0F / 8.5F : GlassFontRenderer.fn5(var0, var1);
   }

   private static Field fld_59826;
   private static Field fld_44659;
   private static Method mtd_70863;
   private static Method mtd_70919;

   private static class_8030 fn_scissorPeek(class_332 ctx) {
      try {
         if (fld_44659 == null) {
            fld_44659 = class_332.class.getDeclaredField("field_44659");
            fld_44659.setAccessible(true);
         }
         Object stack = fld_44659.get(ctx);
         if (mtd_70863 == null) {
            mtd_70863 = stack.getClass().getDeclaredMethod("method_70863");
            mtd_70863.setAccessible(true);
         }
         return (class_8030)mtd_70863.invoke(stack);
      } catch (ReflectiveOperationException e) {
         throw new RuntimeException(e);
      }
   }

   private static void fn_submitGuiElement(class_332 ctx, Object state) {
      try {
         if (fld_59826 == null) {
            fld_59826 = class_332.class.getDeclaredField("field_59826");
            fld_59826.setAccessible(true);
         }
         Object guiState = fld_59826.get(ctx);
         if (mtd_70919 == null) {
            for (Method m : guiState.getClass().getDeclaredMethods()) {
               if (m.getName().equals("method_70919") && m.getParameterCount() == 1) {
                  m.setAccessible(true);
                  mtd_70919 = m;
                  break;
               }
            }
         }
         mtd_70919.invoke(guiState, state);
      } catch (ReflectiveOperationException e) {
         throw new RuntimeException(e);
      }
   }

   private static boolean fn89(String var0) {
      for (int var2 = 0; var2 < var0.length(); var2++) {
         int var3 = var0.charAt(var2);
         if (var3 > 126 && "ąćęłńóśźżĄĆĘŁŃÓŚŹŻäöüÄÖÜßéèêàçñ°•·×…←→↑↓♥★✓∞".indexOf(var3) < 0) {
            return true;
         }
      }
      return false;
   }

   public static String fn1(String var0, float var1, float var2, boolean var3) {
      String[] var4 = fn620();
      String var10000 = var0;
      if (var4 != null) {
         if (fn1(var0, var2, var3) <= var1) {
            return var0;
         }

         var10000 = "...";
      }

      String var5 = var10000;
      int var6 = var0.length() - 1;

      while (true) {
         if (var6 > 0) {
            var10000 = var0;
            if (var4 == null) {
               break;
            }

            label38: {
               label48: {
                  int var10001 = var6;
                  if (var4 != null) {
                     if (Character.isLowSurrogate(var0.charAt(var6))) {
                        break label48;
                     }

                     var10000 = var0;
                     var10001 = 0;
                  }

                  String var7 = var10000.substring(var10001, var6) + var5;
                  if (var4 == null) {
                     break label38;
                  }

                  if (fn1(var7, var2, var3) <= var1) {
                     return var7;
                  }
               }

               var6--;
            }

            if (var4 != null) {
               continue;
            }
         }

         var10000 = var5;
         break;
      }

      return var10000;
   }

   public static void fn3(class_332 var0, float var1, float var2, float var3, float var4) {
      var0.method_44379((int)Math.floor(var1), (int)Math.floor(var2), (int)Math.ceil(var1 + var3), (int)Math.ceil(var2 + var4));
   }

   public static void fn9(class_332 var0) {
      var0.method_44380();
   }

   public static boolean fn1(double var0, double var2, float var4, float var5, float var6, float var7) {
      String[] var8 = fn620();
      double var9;
      int var10000 = (var9 = var0 - var4) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
      if (var8 != null) {
         if (var10000 < 0) {
            return false;
         }

         double var10;
         var10000 = (var10 = var0 - (var4 + var6)) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
      }

      if (var8 != null) {
         if (var10000 >= 0) {
            return false;
         }

         double var11;
         var10000 = (var11 = var2 - var5) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
      }

      if (var8 != null) {
         if (var10000 < 0) {
            return false;
         }

         double var12;
         var10000 = (var12 = var2 - (var5 + var7)) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
      }

      if (var8 == null) {
         return (var10000 != 0);
      } else {
         return (var10000 < 0);
      }
   }

   static {
      long var0 = 4719380278874704118L;
      long[] var6 = new long[12];
      int var3 = 0;
      String var4 = "\u0094M^S\u001f'ËK£[$Í\u008e\u008d\u0081\u001b2@>ú\u0092X\u009cÏ^\u001f\u001a\f¸G`ÈÁÆw\u009e~\u001d\u0007\u0017ø\u001a¨â\u000ew\u0018øX³Ê_?QÊW\u0098çÓMÒtÇ\u009d\f\t\u0086Yhc*&\u0085õxS\u0098Z³Õ";
      int var5 = "\u0094M^S\u001f'ËK£[$Í\u008e\u008d\u0081\u001b2@>ú\u0092X\u009cÏ^\u001f\u001a\f¸G`ÈÁÆw\u009e~\u001d\u0007\u0017ø\u001a¨â\u000ew\u0018øX³Ê_?QÊW\u0098çÓMÒtÇ\u009d\f\t\u0086Yhc*&\u0085õxS\u0098Z³Õ"
         .length();
      int var2 = 0;
      label40:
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
            long var13 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var13;
                  if (var2 >= var5) {
                     arr3 = var6;
                     arr4 = new Integer[12];
                     mcObj1 = class_310.method_1551();
                     floatVal1 = 1.0F;
                     flag1 = false;
                     arr1 = new float[fn19(210, 3013050744300064587L)];
                     break label40;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label40;
                  }

                  var4 = "÷\u0010tÁZàÆ(¿\u0004WYÉc¡)";
                  var5 = "÷\u0010tÁZàÆ(¿\u0004WYÉc¡)".length();
                  var2 = 0;
            }

            int var10 = var2;
            var2 += 8;
            var7 = var4.substring(var10, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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

   public static void fn4(String[] var0) {
      arr2 = var0;
   }

   public static String[] fn620() {
      return arr2;
   }

   private static int fn19(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20382;
      if (arr4[var3] == null) {
         arr4[var3] = (int)(arr3[var3] ^ var1);
      }

      return arr4[var3];
   }
}
