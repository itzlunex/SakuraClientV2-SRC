package sakura.core;

import net.minecraft.class_1799;
import net.minecraft.class_332;
import sakura.config.ConfigHelper1;
import sakura.module.Module;
import sakura.net.SubCategory;

public class InventoryHud extends CoreHelper37 {
   public InventoryHud() {
      super("Inventory", "Inventory preview", SubCategory.field24, 0.0F, 0.55F);
   }

   @Override
   public void fn1(class_332 var1, float var2, boolean var3) {
      float var5 = 15.0F;
      float var6 = 1.5F;
      Module[] var10000 = Category.fn120();
      float var7 = 9.0F * var5 + 8.0F * var6 + 12.0F;
      float var8 = 23.0F + 3.0F * var5 + 2.0F * var6 + 6.0F;
      Module[] var4 = var10000;
      fn1(var1, 0.0F, 0.0F, var7, var8);
      fn1(var1, SubCategory.field24, "Inventory", 0.0F, 0.0F, var7);
      int var9 = 0;

      while (true) {
         if (var9 < 3) {
            if (var4 == null) {
               break;
            }

            int var10 = 0;

            label41: {
               while (var10 < 9) {
                  float var11 = 6.0F + var10 * (var5 + var6);
                  float var12 = 23.0F + var9 * (var5 + var6);
                  ConfigHelper1.fn1(var1, var11, var12, var5, var5, 3.0F, 385875967);
                  if (var4 == null) {
                     break label41;
                  }

                  label37:
                  if (var4 != null) {
                     if (mcObj1.field_1724 != null) {
                        class_1799 var13 = mcObj1.field_1724.method_31548().method_5438(9 + var9 * 9 + var10);
                        if (var4 == null) {
                           break label37;
                        }

                        if (!var13.method_7960()) {
                           ConfigHelper1.fn1(var1, var13, var11 + 1.5F, var12 + 1.5F, 12.0F, true);
                        }
                     }

                     var10++;
                  }

                  if (var4 == null) {
                     break;
                  }
               }

               var9++;
            }

            if (var4 != null) {
               continue;
            }
         }

         this.floatVal6 = var7;
         this.floatVal7 = var8;
         break;
      }
   }
}
