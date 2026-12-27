package sakura.core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_1309;
import net.minecraft.class_332;
import sakura.config.ConfigHelper1;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.net.SubCategory;
import sakura.screen.GuiBlurController;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper2;
import sakura.util.UtilHelper5;

public class KillBannerHud extends CoreHelper1 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Duration", 1.5, 0.5, 4.0, 0.1, "s"));
   private final EventHelper2 field2 = this.fn1(new EventHelper2("Show Name", true));
   private final List<CoreHelper75> list1 = new ArrayList<>();
   private static final long longVal1;

   public KillBannerHud() {
      super("Kill Banner", "A large banner when a target is defeated", SubCategory.field20, 0.5F, 0.35F);
      UtilHelper2.fn1(this::fn5);
   }

   private void fn5(class_1309 var1) {
      Module[] var2 = Category.fn120();
      if (this.fn273()) {
         CoreHelper75 var3 = new CoreHelper75();
         var3.str1 = var1.method_5477().getString();
         var3.doubleVal1 = UtilHelper1.fn19();
         this.list1.add(var3);

         while (this.list1.size() > 3) {
            this.list1.remove(0);
            if (var2 == null) {
               break;
            }
         }
      }
   }

   @Override
   public void fn1(class_332 var1, float var2, boolean var3) {
      Module[] var4;
      double var5;
      float var7;
      ArrayList var8;
      label89: {
         Module[] var10000 = Category.fn120();
         var5 = UtilHelper1.fn19();
         var7 = this.field1.fn718();
         var4 = var10000;
         var8 = new ArrayList();
         if (var3) {
            CoreHelper75 var9 = new CoreHelper75();
            var9.str1 = "Steve";
            var9.doubleVal1 = var5;
            var8.add(var9);
            if (var4 != null) {
               break label89;
            }
         }

         Iterator var23 = this.list1.iterator();

         while (var23.hasNext()) {
            CoreHelper75 var10 = (CoreHelper75)var23.next();
            double var31;
            int var29 = (var31 = var5 - var10.doubleVal1 - (var7 + 0.4)) == 0.0 ? 0 : (var31 < 0.0 ? -1 : 1);
            label77:
            if (var4 != null) {
               if (var29 > 0) {
                  var23.remove();
                  if (var4 != null) {
                     break label77;
                  }
               }

               var8.add(var10);
            }

            if (var4 == null) {
               break;
            }
         }
      }

      float var24 = 120.0F;

      for (CoreHelper75 var11 : (Iterable<CoreHelper75>)var8) {
         String var12 = this.field2.fn705() ? var11.str1 : "ELIMINATED";
         var24 = Math.max(var24, ConfigHelper1.fn1(var12, 16.0F, true) + 48.0F);
         if (var4 == null) {
            break;
         }
      }

      float var26 = 0.0F;
      Iterator var27 = var8.iterator();

      while (true) {
         if (var27.hasNext()) {
            CoreHelper75 var28 = (CoreHelper75)var27.next();
            if (var4 == null) {
               break;
            }

            label93: {
               double var13 = var3 ? var7 * 0.3 : var5 - var28.doubleVal1;
               float var15 = UtilHelper5.fn9(Math.min(1.0F, (float)(var13 / 0.25)));
               float var16 = var13 > var7 ? Math.max(0.0F, 1.0F - (float)((var13 - var7) / 0.4)) : 1.0F;
               float var17 = Math.min(var15, var16);
               float var30 = var17;
               float var10001 = 0.02F;
               if (var4 != null) {
                  if (var17 < 0.02F) {
                     break label93;
                  }

                  var30 = 0.7F;
                  var10001 = 0.3F * var15;
               }

               float var18 = var30 + var10001;
               String var19 = this.field2.fn705() ? var28.str1 : "Target";
               float var20 = 44.0F;
               var1.method_51448().pushMatrix();
               var1.method_51448().translate(var24 / 2.0F, var26 + var20 / 2.0F);
               var1.method_51448().scale(var18, var18);
               var1.method_51448().translate(-var24 / 2.0F, -(var26 + var20 / 2.0F));
               ConfigHelper1.fn48(var17 * this.fn87());
               fn1(var1, (var24 - var24 * 0.9F) / 2.0F, var26, var24 * 0.9F, var20);
               int var21 = GuiBlurController.fn44(0.0F);
               int var22 = GuiBlurController.fn44(0.5F);
               ConfigHelper1.fn3(var1, var19, var24 / 2.0F, var26 + 16.0F, 16.0F, -1, true);
               ConfigHelper1.fn1(var1, var24 / 2.0F - 30.0F, var26 + 28.0F, 60.0F, 2.0F, 1.0F, var21, var22);
               ConfigHelper1.fn3(var1, "ELIMINATED", var24 / 2.0F, var26 + 37.0F, 7.0F, (int)longVal1, true);
               ConfigHelper1.fn619();
               var1.method_51448().popMatrix();
               var26 += var20 * var17 + 4.0F;
            }

            if (var4 != null) {
               continue;
            }
         }

         this.floatVal6 = var24;
         this.floatVal7 = Math.max(48.0F, var26);
         break;
      }
   }

   static {
      long var0 = 2067180549192378264L;
      long var10002 = -4259505425292738250L ^ var0;
      byte var10001 = -1;
      longVal1 = var10002;
   }
}
