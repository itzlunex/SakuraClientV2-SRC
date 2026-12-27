package sakura.screen;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import sakura.config.ConfigHelper1;
import sakura.math.SakuraBootstrap;
import sakura.module.HUDEditor;
import sakura.module.HudModule;
import sakura.module.Module;
import sakura.net.SubCategory;
import sakura.util.UtilHelper3_2;

public class HudEditorScreen extends class_437 {
   private final class_437 mcObj1;
   private HudModule field1;
   private float floatVal1;
   private float floatVal2;
   private boolean flag1;
   private boolean flag2;

   public HudEditorScreen(class_437 var1) {
      super(class_2561.method_43470("HUD Editor"));
      this.mcObj1 = var1;
   }

   public HudEditorScreen() {
      this(null);
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25420(class_332 var1, int var2, int var3, float var4) {
      var1.method_25296(0, 0, this.field_22789, this.field_22790, 1073741824, 1610612736);
   }

   private List<HudModule> fn449() {
      ArrayList var2 = new ArrayList();
      int var10000 = ClassicClickGuiScreen.fn365();
      Iterator var3 = SakuraBootstrap.fn624().fn328().iterator();
      int var1 = var10000;

      while (var3.hasNext()) {
         label35: {
            Module var4 = (Module)var3.next();
            Module var6 = var4;
            if (var1 == 0) {
               if (!(var4 instanceof HudModule)) {
                  break label35;
               }

               var6 = var4;
            }

            HudModule var5 = (HudModule)var6;
            if (var1 == 0 && var5.fn273()) {
               var2.add(var5);
            }
         }

         if (var1 != 0) {
            break;
         }
      }

      return var2;
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      int var5;
      float var6;
      int var7;
      HudEditorScreen var20;
      int var10000 = ClassicClickGuiScreen.fn365();
      var6 = this.field_22787.method_61966().method_60637(true);
      var5 = var10000;
      var7 = GuiBlurController.fn44(0.0F);
      var20 = this;
      label60:
      if (var5 == 0) {
         if (this.field1 != null) {
            boolean var21 = this.flag1;
            if (var5 == 0) {
               if (this.flag1) {
                  ConfigHelper1.fn1(var1, this.field_22789 / 2.0F - 0.5F, 0.0F, 1.0F, this.field_22790, 0.0F, UtilHelper3_2.fn3(var7, 144));
               }

               var20 = this;
               if (var5 != 0) {
                  break label60;
               }

               var21 = this.flag2;
            }

            if (var21) {
               ConfigHelper1.fn1(var1, 0.0F, this.field_22790 / 2.0F - 0.5F, this.field_22789, 1.0F, 0.0F, UtilHelper3_2.fn3(var7, 144));
            }
         }

         var20 = this;
      }

      for (HudModule var9 : var20.fn449()) {
         var9.fn2(var1, var6, true);
         float var10 = var9.fn131();
         float var11 = var9.fn132();
         float var12 = var9.fn129();
         float var13 = var9.fn130();
         byte var14 = (byte)((ConfigHelper1.fn1(var2, var3, var10, var11, var12, var13)) ? 1 : 0);
         int var22;
         if (var9 == this.field1) {
            var22 = var7;
         } else {
            var22 = var14;
            if (var5 == 0) {
               var22 = var14 != 0 ? UtilHelper3_2.fn3(var7, 176) : 1090519039;
            }
         }

         label46: {
            int var15 = var22;
            ConfigHelper1.fn1(var1, var10 - 2.0F, var11 - 2.0F, var12 + 4.0F, var13 + 4.0F, 5.0F, 1.0F, var15);
            byte var23 = var14;
            if (var5 == 0) {
               if (var14 == 0 && var9 != this.field1) {
                  break label46;
               }

               var23 = (byte)((HUDEditor.fn81()) ? 1 : 0);
            }

            if (var23 != 0) {
               ConfigHelper1.fn1(var1, var9.fn269(), var10, var11 - 10.0F, 6.5F, -1, true);
            }
         }

         if (var5 != 0) {
            break;
         }
      }

      String var16 = "Drag elements with the mouse  •  ESC - back";
      float var17 = ConfigHelper1.fn1(var16, 7.0F, false) + 26.0F;
      float var18 = this.field_22789 / 2.0F - var17 / 2.0F;
      float var19 = this.field_22790 - 26;
      GuiBlurController.fn4(var1, var18, var19, var17, 16.0F, 6.0F);
      ConfigHelper1.fn1(var1, SubCategory.field15, var18 + 6.0F, var19 + 4.0F, 8.0F, var7);
      ConfigHelper1.fn2(var1, var16, var18 + 19.0F, var19 + 8.0F, 7.0F, -5855570, false);
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      boolean var7 = false;
      List var4 = this.fn449();
      int var10000 = ClassicClickGuiScreen.fn365();
      int var5 = var4.size() - 1;
      int var3 = var10000;

      while (true) {
         if (var5 >= 0) {
            HudModule var6 = (HudModule)var4.get(var5);
            if (var3 == 0) {
               var7 = ConfigHelper1.fn1(var1.comp_4798(), var1.comp_4799(), var6.fn131(), var6.fn132(), var6.fn129(), var6.fn130());
               if (var3 != 0) {
                  break;
               }

               if (var7) {
                  this.field1 = var6;
                  this.floatVal1 = (float)var1.comp_4798() - var6.fn131();
                  this.floatVal2 = (float)var1.comp_4799() - var6.fn132();
                  return true;
               }

               var5--;
            }

            if (var3 == 0) {
               continue;
            }
         }

         var7 = super.method_25402(var1, var2);
         break;
      }

      return var7;
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      int var6 = ClassicClickGuiScreen.fn365();
      if (this.field1 == null) {
         return false;
      } else {
         float var7;
         float var8;
         float var9;
         float var10;
         float var11;
         int var10001;
         label60: {
            label64: {
               var7 = (float)var1.comp_4798() - this.floatVal1;
               var8 = (float)var1.comp_4799() - this.floatVal2;
               var9 = this.field1.fn129();
               var10 = this.field1.fn130();
               var11 = HUDEditor.fn87();
               float var15;
               var10001 = (var15 = var11 - 0.0F) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
               if (var6 == 0) {
                  if (var10001 <= 0) {
                     break label64;
                  }

                  float var16;
                  var10001 = (var16 = Math.abs(var7 + var9 / 2.0F - this.field_22789 / 2.0F) - var11) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
               }

               if (var6 != 0) {
                  break label60;
               }

               if (var10001 < 0) {
                  var10001 = 1;
                  break label60;
               }
            }

            var10001 = 0;
         }

         label49: {
            label65: {
               this.flag1 = (var10001 != 0);
               float var17;
               var10001 = (var17 = var11 - 0.0F) == 0.0F ? 0 : (var17 < 0.0F ? -1 : 1);
               if (var6 == 0) {
                  if (var10001 <= 0) {
                     break label65;
                  }

                  float var18;
                  var10001 = (var18 = Math.abs(var8 + var10 / 2.0F - this.field_22790 / 2.0F) - var11) == 0.0F ? 0 : (var18 < 0.0F ? -1 : 1);
               }

               if (var6 != 0) {
                  break label49;
               }

               if (var10001 < 0) {
                  var10001 = 1;
                  break label49;
               }
            }

            var10001 = 0;
         }

         this.flag2 = (var10001 != 0);
         boolean var10000 = this.flag1;
         if (var6 == 0) {
            if (this.flag1) {
               var7 = this.field_22789 / 2.0F - var9 / 2.0F;
            }

            var10000 = this.flag2;
         }

         if (var6 == 0) {
            if (var10000) {
               var8 = this.field_22790 / 2.0F - var10 / 2.0F;
            }

            var7 = Math.max(0.0F, Math.min(this.field_22789 - var9, var7));
            var8 = Math.max(0.0F, Math.min(this.field_22790 - var10, var8));
            this.field1.fn3(var7, var8);
            var10000 = true;
         }

         return var10000;
      }
   }

   public boolean method_25406(class_11909 var1) {
      this.field1 = null;
      this.flag1 = this.flag2 = false;
      return super.method_25406(var1);
   }

   public void method_25419() {
      SakuraBootstrap.fn629();
      this.field_22787.method_1507(this.mcObj1);
   }
}
