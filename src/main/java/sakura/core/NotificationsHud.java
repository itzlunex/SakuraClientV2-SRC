package sakura.core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_746;
import sakura.config.ConfigHelper1;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.net.SubCategory;
import sakura.screen.GuiBlurController;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3_2;
import sakura.util.UtilHelper5;

public class NotificationsHud extends CoreHelper48 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Duration", 2.2, 0.5, 6.0, 0.1, "s"));
   private final EventHelper2 field2 = this.fn1(new EventHelper2("Show Suffix", true));
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Sound", false));
   private final List<CoreHelper58> list1 = new ArrayList<>();

   public NotificationsHud() {
      super("Notifications", "Notifications when modules are toggled", SubCategory.field13, 0.5F, 0.3F);
   }

   public void fn1(Module var1) {
      Module[] var2 = Category.fn120();
      if (var1 != this) {
         CoreHelper58 var3;
         String var4;
         label40: {
            var3 = new CoreHelper58();
            var3.str1 = var1.fn269();
            Object var10001 = this;
            if (var2 != null) {
               if (!this.field2.fn705()) {
                  var4 = null;
                  break label40;
               }

               var10001 = var1;
            }

            var4 = ((Module)var10001).fn84();
         }

         var3.str2 = var4;
         var3.flag1 = var1.fn273();
         var3.doubleVal1 = UtilHelper1.fn19();
         this.list1.add(var3);

         while (this.list1.size() > 6) {
            this.list1.remove(0);
            if (var2 == null) {
               return;
            }

            if (var2 == null) {
               break;
            }
         }

         if (this.field3.fn705()) {
            class_746 var10000 = mcObj1.field_1724;
            if (var2 != null) {
               if (mcObj1.field_1724 == null) {
                  return;
               }

               var10000 = mcObj1.field_1724;
            }

            var10000.method_5783((class_3414)class_3417.field_15015.comp_349(), 0.5F, 1.6F);
         }
      }
   }

   @Override
   public void fn1(class_332 var1, float var2, boolean var3) {
      int var21 = 0;
      ArrayList var23 = null;
      Module[] var10000 = Category.fn120();
      double var5 = UtilHelper1.fn19();
      Module[] var4 = var10000;
      float var7 = 17.0F;
      float var8 = 90.0F;
      float var9 = 0.0F;
      Iterator var10 = this.list1.iterator();
      ArrayList var11 = new ArrayList();

      label98: {
         while (true) {
            if (var10.hasNext()) {
               CoreHelper58 var12 = (CoreHelper58)var10.next();
               double var24;
               var21 = (var24 = var5 - var12.doubleVal1 - this.field1.fn724()) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
               if (var4 == null) {
                  break;
               }

               if (var4 != null) {
                  var21 = var21 < 0 ? 1 : 0;
               }

               int var13 = var21;
               float var14 = var12.field1.fn5(var13 != 0 ? 1.0F : 0.0F);
               label82:
               if (var4 != null) {
                  if (var13 == 0) {
                     float var25;
                     int var22 = (var25 = var14 - 0.02F) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
                     if (var4 == null) {
                        break label82;
                     }

                     if (var22 < 0) {
                        var10.remove();
                        if (var4 != null) {
                           break label82;
                        }
                     }
                  }

                  var11.add(var12);
               }

               if (var4 != null) {
                  continue;
               }
            }

            var23 = var11;
            if (var4 == null) {
               break label98;
            }

            var21 = ((var11.isEmpty()) ? 1 : 0);
            break;
         }

         if (var21 != 0 && var3) {
            this.fn1(var1, "Target ESP", "Ghosts", true, 1.0F, 0.0F, 0.0F);
            this.floatVal6 = Math.max(var8, this.fn1("Target ESP", "Ghosts", true));
            this.floatVal7 = var7;
            if (var4 != null) {
               return;
            }
         }

         var23 = var11;
      }

      for (CoreHelper58 var18 : (Iterable<CoreHelper58>)var23) {
         var8 = Math.max(var8, this.fn1(var18.str1, var18.str2, var18.flag1));
         if (var4 == null || var4 == null) {
            break;
         }
      }

      label60: {
         for (CoreHelper58 var19 : (Iterable<CoreHelper58>)var11) {
            float var20 = var19.field1.fn29();
            float var15 = var19.field2.fn5(var9);
            float var16 = this.fn1(var19.str1, var19.str2, var19.flag1);
            this.fn1(var1, var19.str1, var19.str2, var19.flag1, var20, (var8 - var16) / 2.0F, var15);
            var9 += var7 * var20;
            if (var4 == null) {
               break label60;
            }

            if (var4 == null) {
               break;
            }
         }

         this.floatVal6 = var8;
      }

      this.floatVal7 = Math.max(var7, var9);
   }

   private float fn1(String var1, String var2, boolean var3) {
      float var4 = ConfigHelper1.fn1(var3 ? "Enabled" : "Disabled", 7.0F, true) + ConfigHelper1.fn1(var1, 7.0F, false) + 30.0F;
      if (var2 != null) {
         var4 += ConfigHelper1.fn1(var2, 7.0F, false) + 3.0F;
      }

      return var4;
   }

   private void fn1(class_332 var1, String var2, String var3, boolean var4, float var5, float var6, float var7) {
      ConfigHelper1.floatVal1 = var5 * this.fn87();
      float var9 = this.fn1(var2, var3, (var4 ));
      Module[] var10000 = Category.fn120();
      float var10 = (1.0F - UtilHelper5.fn7(var5)) * 8.0F;
      Module[] var8 = var10000;
      float var11 = 15.0F;
      fn1(var1, var6, var7 - var10, var9, var11);
      int var16 = ((var4) ? 1 : 0);
      if (var8 != null) {
         var16 = var4 ? GuiBlurController.fn44(0.0F) : -38022;
      }

      int var12 = var16;
      ConfigHelper1.fn3(var1, var6 + 9.0F, var7 - var10 + var11 / 2.0F, 4.5F, UtilHelper3_2.fn3(var12, 56));
      ConfigHelper1.fn1(var1, var4 ? SubCategory.field13 : SubCategory.field14, var6 + 6.0F, var7 - var10 + var11 / 2.0F - 3.0F, 6.0F, var12);
      String var13 = var4 ? "Enabled" : "Disabled";
      float var14 = ConfigHelper1.fn2(var1, var13, var6 + 17.0F, var7 - var10 + var11 / 2.0F, 7.0F, var12, true);
      float var15 = ConfigHelper1.fn2(var1, var2, var6 + 20.0F + var14, var7 - var10 + var11 / 2.0F, 7.0F, -1, false);
      if (var8 != null) {
         if (var3 != null) {
            ConfigHelper1.fn2(var1, var3, var6 + 23.0F + var14 + var15, var7 - var10 + var11 / 2.0F, 7.0F, -9803150, false);
         }

         ConfigHelper1.floatVal1 = 1.0F;
      }
   }
}
