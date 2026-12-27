package sakura.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.class_332;
import sakura.config.ConfigHelper1;
import sakura.event.EventHelper2;
import sakura.math.SakuraBootstrap;
import sakura.module.ClickGUI;
import sakura.module.Module;
import sakura.net.SubCategory;
import sakura.screen.GuiBlurController;
import sakura.util.KeyNameHelper;
import sakura.util.UtilHelper3_2;
import sakura.util.UtilHelper5;

public class HotkeysHud extends CoreHelper49 {
   private final Map<String, UtilHelper5> map1 = new HashMap<>();
   private final EventHelper2 field1 = this.fn1(new EventHelper2("Warn Conflicts", true));

   @Override
   public void fn76() {
      this.map1.clear();
      super.fn76();
   }

   public HotkeysHud() {
      super("Hotkeys", "A panel showing module keybinds", SubCategory.field10, 0.5F, 0.075F);
   }

   @Override
   public void fn1(class_332 var1, float var2, boolean var3) {
      int var25 = 0;
      Module[] var10000 = Category.fn120();
      ArrayList<Module> var5 = new ArrayList<>();
      Module[] var4 = var10000;

      for (Module var7 : SakuraBootstrap.fn624().fn328()) {
         label84: {
            int var23 = var7.fn275();
            if (var4 != null) {
               if (var23 < 0) {
                  break label84;
               }

               var23 = ((var7.fn78()) ? 1 : 0);
            }

            if (var4 != null && var23 != 0) {
               var5.add(var7);
            }
         }

         if (var4 == null) {
            break;
         }
      }

      float var16 = 118.0F;
      float var17 = 12.0F;
      float var8 = 6.8F;

      for (Module var10 : var5) {
         var16 = Math.max(var16, ConfigHelper1.fn1(var10.fn269(), var8, false) + ConfigHelper1.fn1(KeyNameHelper.fn9(var10.fn275()), 6.0F, false) + 40.0F);
         if (var4 == null) {
            break;
         }
      }

      int var18 = var5.size() + 1;
      float var19 = 23.0F + var18 * var17 + 3.0F;
      fn1(var1, 0.0F, 0.0F, var16, var19);
      fn1(var1, SubCategory.field10, "Hotkeys", 0.0F, 0.0F, var16);
      HashMap<Integer, Integer> var11 = new HashMap<>();
      Iterator var12 = var5.iterator();

      label54: {
         label53: {
            while (true) {
               if (var12.hasNext()) {
                  Module var13 = (Module)var12.next();
                  var11.put(var13.fn275(), var11.getOrDefault(var13.fn275(), 0) + 1);
                  if (var4 == null) {
                     break;
                  }

                  if (var4 != null) {
                     continue;
                  }
               }

               ClickGUI var10000_c = SakuraBootstrap.fn626();
               if (var4 == null) {
                  break label53;
               }

               if (var10000_c.fn275() < 0) {
                  var25 = 344;
                  break label54;
               }
               break;
            }

         }

         var25 = SakuraBootstrap.fn626().fn275();
      }

      int var20 = var25;
      var11.put(var20, var11.getOrDefault(var20, 0) + 1);
      float var21 = 23.0F;
      this.fn1(var1, "Click GUI", KeyNameHelper.fn9(var20), false, this.fn1(var11, var20), var21, var16, var17, var8, true);
      var21 += var17;
      Iterator var14 = var5.iterator();

      while (true) {
         if (var14.hasNext()) {
            Module var15 = (Module)var14.next();
            this.fn1(var1, var15.fn269(), KeyNameHelper.fn9(var15.fn275()), var15.fn273(), this.fn1(var11, var15.fn275()), var21, var16, var17, var8, false);
            var21 += var17;
            if (var4 == null) {
               break;
            }

            if (var4 != null) {
               continue;
            }
         }

         this.floatVal6 = var16;
         this.floatVal7 = var19;
         break;
      }
   }

   private boolean fn1(Map<Integer, Integer> var1, int var2) {
      Module[] var3 = Category.fn120();
      int var10000 = ((this.field1.fn705()) ? 1 : 0);
      if (var3 != null) {
         if (var10000 == 0) {
            return false;
         }

         var10000 = var1.getOrDefault(var2, 0);
      }

      if (var3 == null) {
         return (var10000 != 0);
      } else {
         return (var10000 > 1);
      }
   }

   private void fn1(class_332 var1, String var2, String var3, boolean var4, boolean var5, float var6, float var7, float var8, float var9, boolean var10) {
      Module[] var11;
      float var12;
      float var13;
      int var14;
      int var18;
      label99: {
         var11 = Category.fn120();
         var12 = this.map1.computeIfAbsent(var2, var0 -> new UtilHelper5(0.0F, 14.0F)).fn5(var4 ? 1.0F : 0.0F);
         var13 = var6 + var8 / 2.0F;
         var14 = GuiBlurController.fn44(0.0F);
         var18 = ((var5) ? 1 : 0);
         if (var11 != null) {
            if (var5) {
               var18 = -42406;
               break label99;
            }

            var18 = ((var10) ? 1 : 0);
         }

         if (var11 != null) {
            if (var18 != 0) {
               var18 = UtilHelper3_2.fn3(var14, 180);
               break label99;
            }

            var18 = ((var4) ? 1 : 0);
         }

         if (var11 != null) {
            if (var18 != 0) {
               var18 = var14;
               break label99;
            }

            var18 = var14;
         }

         var18 = UtilHelper3_2.fn3(var18, 180);
      }

      String var10001;
      int var10005;
      label78: {
         int var15 = var18;
         ConfigHelper1.fn1(var1, SubCategory.field12, 6.0F, var13 - 3.0F, 6.0F, var15);
         var10001 = var5 ? "! " + var2 : var2;
         var10005 = ((var5) ? 1 : 0);
         if (var11 != null) {
            if (var5) {
               var10005 = -30070;
               break label78;
            }

            var10005 = ((var10) ? 1 : 0);
         }

         if (var11 != null) {
            var10005 = var10005 == 0 ? UtilHelper3_2.fn1(-5855570, var14, var12) : -1;
         }
      }

      float var16;
      label100: {
         ConfigHelper1.fn2(var1, var10001, 15.0F, var13, var9, var10005, false);
         var16 = ConfigHelper1.fn1(var3, 6.0F, false) + 8.0F;
         var18 = ((var5) ? 1 : 0);
         if (var11 != null) {
            if (var5) {
               var18 = UtilHelper3_2.fn3(-42406, 64);
               break label100;
            }

            var18 = ((var4) ? 1 : 0);
         }

         if (var11 != null) {
            if (var18 != 0) {
               var18 = UtilHelper3_2.fn3(var14, (int)(32.0F + var12 * 64.0F));
               break label100;
            }

            var18 = var14;
         }

         var18 = UtilHelper3_2.fn3(var18, (int)(32.0F + var12 * 64.0F));
      }

      float var10002;
      label61: {
         int var17 = var18;
         ConfigHelper1.fn1(var1, var7 - 6.0F - var16, var13 - 4.5F, var16, 9.0F, 4.5F, var17);
         var10002 = var7 - 6.0F - var16 / 2.0F;
         var10005 = ((var5) ? 1 : 0);
         if (var11 != null) {
            if (var5) {
               var10005 = -30070;
               break label61;
            }

            var10005 = ((var4) ? 1 : 0);
         }

         if (var11 != null) {
            var10005 = var10005 != 0 ? var14 : -5855570;
         }
      }

      ConfigHelper1.fn3(var1, var3, var10002, var13, 6.0F, var10005, false);
   }
}
