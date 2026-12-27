package sakura.module;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_243;
import sakura.core.Category;
import sakura.core.CoreHelper88;
import sakura.event.ColorSetting;
import sakura.event.NumberSetting;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3_2;

public class Clouds extends ModuleHelper54 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Count", 40.0, 5.0, 150.0, 5.0));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Height", 130.0, 100.0, 220.0, 5.0));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Size", 18.0, 6.0, 40.0, 1.0));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Speed", 1.0, 0.1, 4.0, 0.1));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Opacity", 0.5, 0.05, 1.0, 0.05));
   private final ColorSetting field6 = this.fn1(new ColorSetting("Color", -1, false));
   private final List<CoreHelper88> list1 = new ArrayList<>();
   private final Random field7 = new Random();
   private static final long longVal1;

   public Clouds() {
      super("Clouds", "Soft drifting clouds above you", Category.field2, SubCategory.field29);
   }

   @Override
   public void fn76() {
      this.list1.clear();
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      Module[] var3 = Category.fn120();
      if (mcObj1.field_1724 != null) {
         class_243 var4 = new class_243(mcObj1.field_1724.method_23317(), 0.0, mcObj1.field_1724.method_23321());
         int var5 = Math.min(this.field1.fn719(), (int)longVal1);

         label48:
         while (true) {
            if (this.list1.size() < var5) {
               CoreHelper88 var6 = new CoreHelper88();
               double var7 = this.field7.nextDouble() * Math.PI * 2.0;
               double var9 = Math.sqrt(this.field7.nextDouble()) * 90.0;
               var6.doubleVal1 = var4.field_1352 + Math.cos(var7) * var9;
               var6.doubleVal2 = var4.field_1350 + Math.sin(var7) * var9;
               var6.floatVal1 = this.field7.nextFloat();
               var6.floatVal2 = 0.6F + this.field7.nextFloat() * 0.8F;
               this.list1.add(var6);
               if (var3 == null) {
                  break;
               }

               if (var3 != null) {
                  continue;
               }
            }

            while (true) {
               if (this.list1.size() <= var5) {
                  break label48;
               }

               this.list1.remove(this.list1.size() - 1);
               if (var3 == null) {
                  return;
               }

               if (var3 == null) {
                  break label48;
               }
            }
         }

         float var25 = UtilHelper1.fn18();
         float var26 = UtilHelper1.fn20();
         double var8 = this.field4.fn724() * 1.4;
         double var10 = this.field2.fn718();
         float var12 = this.field5.fn718();
         int var13 = this.field6.fn50(0.0F);

         for (CoreHelper88 var15 : this.list1) {
            label30: {
               var15.doubleVal1 = var15.doubleVal1 + (var8 + Math.sin(var26 * 0.2 + var15.floatVal1 * 9.0F) * 0.5) * var25;
               var15.doubleVal2 = var15.doubleVal2 + Math.cos(var26 * 0.15 + var15.floatVal1 * 7.0F) * 0.4 * var25;
               double var16 = var15.doubleVal1 - var4.field_1352;
               double var18 = var15.doubleVal2 - var4.field_1350;
               double var20 = Math.sqrt(var16 * var16 + var18 * var18);
               double var10000 = var20;
               double var10001 = 110.0;
               if (var3 != null) {
                  if (var20 > 110.0) {
                     var15.doubleVal1 = var4.field_1352 - var16 / var20 * 100.0;
                     var15.doubleVal2 = var4.field_1350 - var18 / var20 * 100.0;
                     if (var3 != null) {
                        break label30;
                     }
                  }

                  var10000 = 0.0;
                  var10001 = 1.0 - Math.max(0.0, var20 - 70.0) / 40.0;
               }

               float var22 = (float)Math.max(var10000, var10001);
               float var23 = this.field3.fn718() * var15.floatVal2;
               int var24 = UtilHelper3_2.fn2(var13, var12 * var22);
               WorldFxRenderer.fn2(
                  NetEnum2.field13,
                  var15.doubleVal1,
                  var10 + Math.sin(var26 * 0.3 + var15.floatVal1 * 12.0F) * 0.8,
                  var15.doubleVal2,
                  var23,
                  0.0F,
                  var24,
                  false
               );
               WorldFxRenderer.fn2(
                  NetEnum2.field13,
                  var15.doubleVal1 + var23 * 0.3,
                  var10 + var23 * 0.08,
                  var15.doubleVal2 + var23 * 0.12,
                  var23 * 0.65F,
                  0.0F,
                  UtilHelper3_2.fn2(var13, var12 * var22 * 0.8F),
                  false
               );
            }

            if (var3 == null) {
               break;
            }
         }
      }
   }

   static {
      long var0 = 889103799182032894L;
      long var10002 = 3614575751848918888L ^ var0;
      byte var10001 = -1;
      longVal1 = var10002;
   }
}
