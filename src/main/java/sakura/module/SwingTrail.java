package sakura.module;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_746;
import sakura.core.Category;
import sakura.core.CoreHelper66;
import sakura.event.ColorSetting;
import sakura.event.NumberSetting;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3_2;

public class SwingTrail extends ModuleHelper71 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Arc", 180.0, 60.0, 270.0, 5.0, "°"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Size", 1.3, 0.5, 2.5, 0.05));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Duration", 0.35, 0.1, 1.0, 0.05, "s"));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Width", 0.3, 0.05, 1.0, 0.05));
   private final ColorSetting field5 = this.fn1(new ColorSetting("Color", -1, true));
   private final List<CoreHelper66> list1 = new ArrayList<>();
   private static final long[] arr1;
   private static final Integer[] arr2;

   public SwingTrail() {
      super("Swing Trail", "Crescent-shaped slash effects on attack", Category.field1, SubCategory.field19);
   }

   @Override
   public void fn3(class_1297 var1) {
      Module[] var2 = Category.fn120();
      class_746 var10000 = mcObj1.field_1724;
      if (var2 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1.field_1724;
      }

      class_243 var3 = var10000.method_5828(1.0F);
      double var4 = var3.field_1352;
      double var6 = var3.field_1351;
      double var8 = var3.field_1350;
      double var10 = Math.max(1.0E-6, Math.sqrt(var4 * var4 + var6 * var6 + var8 * var8));
      var4 /= var10;
      var6 /= var10;
      var8 /= var10;
      double var12 = mcObj1.field_1724.method_23317();
      double var14 = mcObj1.field_1724.method_23318() + mcObj1.field_1724.method_5751() - 0.25;
      double var16 = mcObj1.field_1724.method_23321();
      double var18 = var12 + var4 * 1.6;
      double var20 = var14 + var6 * 1.6;
      double var22 = var16 + var8 * 1.6;
      double var24 = -var8;
      double var26 = 0.0;
      double var30 = Math.max(1.0E-6, Math.sqrt(var24 * var24 + var4 * var4));
      var24 /= var30;
      double var28 = var4 / var30;
      double var32 = var26 * var8 - var28 * var6;
      double var34 = var28 * var4 - var24 * var8;
      double var36 = var24 * var6 - var26 * var4;
      double var38 = Math.max(1.0E-6, Math.sqrt(var32 * var32 + var34 * var34 + var36 * var36));
      var32 /= var38;
      var34 /= var38;
      var36 /= var38;
      int var40 = fn4(11957, 8906699929607655492L);
      double var41 = Math.toRadians(this.field1.fn718());
      double var43 = this.field2.fn718();
      CoreHelper66 var45 = new CoreHelper66();
      var45.arr1 = new double[var40];
      var45.arr2 = new double[var40];
      var45.arr3 = new double[var40];
      int var46 = 0;

      label23: {
         while (var46 < var40) {
            double var47 = -var41 / 2.0 + var41 * var46 / (var40 - 1);
            double var49 = Math.abs(var47) / var41 * 0.9;
            var45.arr1[var46] = var18 + (var32 * Math.cos(var47) + var24 * Math.sin(var47)) * var43 + var4 * var49;
            var45.arr2[var46] = var20 + (var34 * Math.cos(var47) + var26 * Math.sin(var47)) * var43 + var6 * var49;
            var45.arr3[var46] = var22 + (var36 * Math.cos(var47) + var28 * Math.sin(var47)) * var43 + var8 * var49;
            var46++;
            if (var2 == null) {
               break label23;
            }

            if (var2 == null) {
               break;
            }
         }

         this.list1.add(var45);
      }

      while (this.list1.size() > 8) {
         this.list1.remove(0);
         if (var2 == null) {
            break;
         }
      }
   }

   @Override
   public void fn76() {
      this.list1.clear();
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      float var4 = UtilHelper1.fn18();
      Module[] var10000 = Category.fn120();
      float var5 = Math.max(0.05F, this.field3.fn718());
      Module[] var3 = var10000;
      Iterator var6 = this.list1.iterator();

      while (var6.hasNext()) {
         label59: {
            CoreHelper66 var7 = (CoreHelper66)var6.next();
            var7.floatVal1 += var4;
            float var8 = var7.floatVal1 / var5;
            float var24;
            int var23 = (var24 = var8 - 1.0F) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1);
            if (var3 != null) {
               if (var23 >= 0) {
                  var6.remove();
                  if (var3 != null) {
                     break label59;
                  }
               }

               var23 = var7.arr1.length;
            }

            int var9 = var23;
            float[] var10 = new float[var9];
            int[] var11 = new int[var9];
            int var12 = this.field5.fn50(0.0F);
            int var13 = UtilHelper3_2.fn1(var12, -1, 0.65F);
            float var14 = 1.0F - var8 * var8;
            int var15 = 0;

            label43: {
               while (var15 < var9) {
                  float var16 = (float)var15 / (var9 - 1);
                  float var17 = (float)Math.sin(var16 * Math.PI);
                  var10[var15] = this.field4.fn718() * (0.2F + 0.8F * var17);
                  var11[var15] = UtilHelper3_2.fn2(var12, var14 * (0.25F + 0.75F * var17));
                  var15++;
                  if (var3 == null) {
                     break label43;
                  }

                  if (var3 == null) {
                     break;
                  }
               }

               WorldFxRenderer.fn1(var7.arr1, var7.arr2, var7.arr3, var9, var10, var11, NetEnum2.field1);
            }

            float[] var20 = new float[var9];
            int[] var21 = new int[var9];
            int var22 = 0;

            while (var22 < var9) {
               float var18 = (float)var22 / (var9 - 1);
               float var19 = (float)Math.sin(var18 * Math.PI);
               var20[var22] = var10[var22] * 0.35F;
               var21[var22] = UtilHelper3_2.fn2(var13, var14 * var19);
               var22++;
               if (var3 == null) {
                  break label59;
               }

               if (var3 == null) {
                  break;
               }
            }

            WorldFxRenderer.fn1(var7.arr1, var7.arr2, var7.arr3, var9, var20, var21, NetEnum2.field2);
         }

         if (var3 == null) {
            break;
         }
      }
   }

   static {
      long var0 = 1588659111068523847L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "¶nw¬\u0012ÙHÔÚ×¼#\u0011/\u008d\u000f";
      int var5 = "¶nw¬\u0012ÙHÔÚ×¼#\u0011/\u008d\u000f".length();
      int var2 = 0;
      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var10001 = var3++;
         long var10004 = (
               (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L
            )
            ^ var0;
         byte var10003 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      arr1 = var6;
      arr2 = new Integer[2];
   }

   private static int fn4(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32496;
      if (arr2[var3] == null) {
         arr2[var3] = (int)(arr1[var3] ^ var1);
      }

      return arr2[var3];
   }
}
