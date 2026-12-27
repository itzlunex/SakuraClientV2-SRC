package sakura.core;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import net.minecraft.class_332;
import sakura.config.ConfigHelper1;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.math.SakuraBootstrap;
import sakura.module.Module;
import sakura.net.SubCategory;
import sakura.screen.GuiBlurController;
import sakura.util.UtilHelper3_2;

public class ArrayListHud extends CoreHelper67 {
   private final EventHelper2 field1 = this.fn1(new EventHelper2("Show Suffix", true));
   private final EventHelper2 field2 = this.fn1(new EventHelper2("Icons", true));
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Accent Bar", false));
   private final EventHelper3 field4 = this.fn1(new EventHelper3("Sort", "Wide First", "Wide First", "A to Z"));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Max Count", 0.0, 0.0, 40.0, 1.0));

   public ArrayListHud() {
      super("Module List", "A list of enabled modules", SubCategory.field5, 0.0F, 0.075F);
   }

   private String fn2(Module var1) {
      Module[] var2;
      String var4;
      label25: {
         var2 = Category.fn120();
         Object var10000 = this;
         if (var2 != null) {
            if (!this.field1.fn705()) {
               var4 = null;
               break label25;
            }

            var10000 = var1;
         }

         var4 = ((Module)var10000).fn84();
      }

      String var3 = var4;
      var4 = var3;
      if (var2 != null) {
         if (var3 == null) {
            return var1.fn269();
         }

         var4 = var1.fn269();
      }

      return var4 + " " + var3;
   }

   @Override
   public void fn1(class_332 var1, float var2, boolean var3) {
      String var33 = null;
      float var23 = 0.0F;
      int var29 = 0;
      int var31 = 0;
      ArrayList<Module> var5 = new ArrayList<>();
      Module[] var10000 = Category.fn120();
      Iterator var6 = SakuraBootstrap.fn624().fn328().iterator();
      Module[] var4 = var10000;

      while (var6.hasNext()) {
         label160: {
            Module var7 = (Module)var6.next();
            if (var4 != null) {
               if (!var7.fn127()) {
                  break label160;
               }
            }

            float var8 = var7.field4.fn5(var7.fn273() ? 1.0F : 0.0F);
            if (var4 != null && var8 > 0.01F) {
               var5.add(var7);
            }
         }

         if (var4 == null) {
            break;
         }
      }

      label137: {
         label136: {
            var23 = 7.0F;
            if (var4 != null) {
               if (!this.field4.fn98("A to Z")) {
                  break label136;
               }

               var5.sort(Comparator.comparing(this::fn2));
            }

            if (var4 != null) {
               break label137;
            }
         }

         float finalVar23 = var23;
         var5.sort(Comparator.comparingDouble(var2x -> -ConfigHelper1.fn1(this.fn2(var2x), finalVar23, false)));
      }

      int var24 = this.field5.fn719();
      var29 = var24;
      label128:
      if (var4 != null) {
         if (var24 > 0) {
            var29 = var5.size();
            if (var4 == null) {
               break label128;
            }

            if (var29 > var24) {
               var5 = new ArrayList(var5.subList(0, var24));
            }
         }

         var29 = ((this.fn81()) ? 1 : 0);
      }

      int var25 = var29;
      float var9 = 14.0F;
      float var10 = 0.0F;
      Iterator var11 = var5.iterator();

      while (true) {
         if (var11.hasNext()) {
            Module var12 = (Module)var11.next();
            var10 = Math.max(var10, this.fn1(var12, var23));
            if (var4 == null) {
               break;
            }

            if (var4 != null) {
               continue;
            }
         }

         byte var30 = (byte)((var5.isEmpty()) ? 1 : 0);
         if (var4 != null) {
            if (var30 == 0) {
               break;
            }

            var30 = (byte)((var3) ? 1 : 0);
         }

         var10 = var30 != 0 ? 70.0F : 0.0F;
         break;
      }

      float var26 = 0.0F;
      int var27 = 0;
      Iterator var13 = var5.iterator();

      while (true) {
         if (var13.hasNext()) {
            Module var14 = (Module)var13.next();
            float var15 = var14.field4.fn29();
            float var16 = this.fn1(var14, var23);
            float var17 = (1.0F - var15) * (var16 + 10.0F);
            var31 = var25;
            if (var4 == null) {
               break;
            }

            float var18;
            int var19;
            float var20;
            label101: {
               var18 = var25 != 0 ? var10 - var16 + var17 : -var17;
               ConfigHelper1.floatVal1 = var15 * this.fn87();
               GuiBlurController.fn4(var1, var18, var26, var16, var9 - 2.0F, 4.0F);
               var19 = GuiBlurController.fn44(var27 * 0.08F);
               var20 = var18 + 5.0F;
               if (var4 != null) {
                  if (!this.field2.fn705()) {
                     break label101;
                  }

                  ConfigHelper1.fn1(var1, var14.fn271(), var18 + 4.5F, var26 + 2.5F, 7.0F, var19);
               }

               var20 += 10.0F;
            }

            float var21;
            label95: {
               var21 = ConfigHelper1.fn2(var1, var14.fn269(), var20, var26 + (var9 - 2.0F) / 2.0F, var23, -1, false);
               if (var4 != null) {
                  if (!this.field1.fn705()) {
                     var33 = null;
                     break label95;
                  }
               }

               var33 = var14.fn84();
            }

            String var22 = var33;
            if (var22 != null) {
               ConfigHelper1.fn2(var1, var22, var20 + var21 + 3.0F, var26 + (var9 - 2.0F) / 2.0F, var23, -9803150, false);
            }

            if (this.field3.fn705()) {
               ConfigHelper1.fn1(var1, var25 != 0 ? var18 + var16 - 2.0F : var18, var26 + 2.0F, 2.0F, var9 - 6.0F, 1.0F, var19);
            }

            ConfigHelper1.floatVal1 = 1.0F;
            var26 += var9 * Math.min(1.0F, var15 * 1.3F);
            var27++;
            if (var4 != null) {
               continue;
            }
         }

         var31 = ((var5.isEmpty()) ? 1 : 0);
         break;
      }

      label82: {
         if (var4 != null) {
            if (var31 == 0) {
               break label82;
            }

            var31 = ((var3) ? 1 : 0);
         }

         if (var31 != 0) {
            GuiBlurController.fn4(var1, 0.0F, 0.0F, var10, var9 - 2.0F, 4.0F);
            ConfigHelper1.fn2(var1, "Module List", 5.0F, (var9 - 2.0F) / 2.0F, var23, UtilHelper3_2.fn3(-1, 153), false);
            var26 = var9;
         }
      }

      this.floatVal6 = Math.max(20.0F, var10);
      this.floatVal7 = Math.max(var9, var26);
   }

   private float fn1(Module var1, float var2) {
      Module[] var3;
      String var6;
      label26: {
         var3 = Category.fn120();
         Object var10000 = this;
         if (var3 != null) {
            if (!this.field1.fn705()) {
               var6 = null;
               break label26;
            }

            var10000 = var1;
         }

         var6 = ((Module)var10000).fn84();
      }

      String var4 = var6;
      float var7 = ConfigHelper1.fn1(var1.fn269(), var2, false) + 10.0F;
      int var10001 = ((this.field2.fn705()) ? 1 : 0);
      if (var3 != null) {
         var10001 = var10001 != 0 ? 10 : 0;
      }

      float var5 = var7 + var10001;
      if (var4 != null) {
         var5 += ConfigHelper1.fn1(var4, var2, false) + 3.0F;
      }

      return var5;
   }
}
