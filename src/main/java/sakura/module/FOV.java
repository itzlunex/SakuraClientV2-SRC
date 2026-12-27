package sakura.module;

import net.minecraft.class_310;
import sakura.core.Category;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;

public final class FOV extends Module {
   private static FOV field1;
   private final NumberSetting field2 = this.fn1(new NumberSetting("Degrees", 120.0, 120.0, 150.0, 1.0));
   private long longVal1;
   private float floatVal1;

   public FOV() {
      super("FOV+", "Widen your view without stretching your hand. Start at 120 degrees.", Category.field1, SubCategory.field2);
      field1 = this;
   }

   public static float fn37(float var0) {
      Module[] var10000 = Category.fn120();
      FOV var2 = field1;
      Module[] var1 = var10000;
      FOV var8 = var2;
      if (var1 != null) {
         label47:
         if (var2 != null) {
            class_310 var9 = mcObj1;
            if (var1 != null) {
               if (mcObj1.field_1724 == null) {
                  break label47;
               }

               var9 = mcObj1;
            }

            if (var9.field_1687 != null && Float.isFinite(var0)) {
               long var3 = System.nanoTime();
               float var5 = Math.clamp((float)(var3 - var2.longVal1) * 1.0E-9F, 0.0F, 0.05F);
               var2.longVal1 = var3;
               float var10001 = var2.floatVal1;
               int var10002 = ((var2.fn273()) ? 1 : 0);
               if (var1 != null) {
                  var10002 = var10002 != 0 ? 1 : -1;
               }

               var2.floatVal1 = Math.clamp(var10001 + var10002 * var5 * 5.0F, 0.0F, 1.0F);
               float var11;
               int var10 = (var11 = var2.floatVal1 - 0.0F) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
               if (var1 != null) {
                  if (var10 == 0) {
                     return var0;
                  }

                  var10 = (Integer)mcObj1.field_1690.method_41808().method_41753();
               }

               float var6 = var10;
               float var7 = var2.floatVal1 * var2.floatVal1 * (3.0F - 2.0F * var2.floatVal1);
               return Math.min(175.0F, var0 * (1.0F + var7 * (var2.field2.fn718() / Math.max(1.0F, var6) - 1.0F)));
            }
         }

         var8 = var2;
      }

      if (var1 != null) {
         if (var8 == null) {
            return var0;
         }

         var8 = var2;
      }

      var8.floatVal1 = 0.0F;
      return var0;
   }
}
