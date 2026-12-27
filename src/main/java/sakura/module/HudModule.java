package sakura.module;

import net.minecraft.class_332;
import sakura.config.ConfigHelper1;
import sakura.core.Category;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.math.SakuraBootstrap;
import sakura.net.SubCategory;
import sakura.screen.GuiBlurController;
import sakura.util.UtilHelper3_2;

public abstract class HudModule extends Module {
   public static final float floatVal1 = 6.0F;
   public static final int intVal1 = -401403114;
   public final EventHelper3 field1 = this.fn1(new EventHelper3("Panel style", "Global", "Global", "Dock", "Classic"));
   private float floatVal2;
   private float floatVal3;
   private final float floatVal4;
   private final float floatVal5;
   public float floatVal6 = 80.0F;
   public float floatVal7 = 20.0F;
   private final NumberSetting field2 = this.fn1(new NumberSetting("Scale", 1.0, 0.5, 2.0, 0.05, "x"));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Opacity", 1.0, 0.15, 1.0, 0.05));

   public HudModule(String var1, String var2, SubCategory var3, float var4, float var5) {
      super(var1, var2, Category.field4, var3);
      this.floatVal2 = var4;
      this.floatVal3 = var5;
      this.floatVal4 = var4;
      this.floatVal5 = var5;
   }

   public float fn123() {
      return this.floatVal2;
   }

   public float fn124() {
      return this.floatVal3;
   }

   public void fn2(float var1, float var2) {
      Module[] var3 = Category.fn120();
      float var10001 = var1;
      if (var3 != null) {
         var10001 = Float.isFinite(var1) ? Math.clamp(var1, 0.0F, 1.0F) : this.floatVal4;
      }

      this.floatVal2 = var10001;
      var10001 = var2;
      if (var3 != null) {
         var10001 = Float.isFinite(var2) ? Math.clamp(var2, 0.0F, 1.0F) : this.floatVal5;
      }

      this.floatVal3 = var10001;
      SakuraBootstrap.fn628();
   }

   public void fn125() {
      this.fn2(this.floatVal4, this.floatVal5);
   }

   @Override
   public void fn126() {
      super.fn126();
      this.fn125();
   }

   @Override
   public boolean fn127() {
      return false;
   }

   public float fn128() {
      return SakuraBootstrap.fn626().field9.fn718() * this.field2.fn718();
   }

   public float fn87() {
      return this.field3.fn718();
   }

   public float fn129() {
      return this.floatVal6 * this.fn128();
   }

   public float fn130() {
      return this.floatVal7 * this.fn128();
   }

   public float fn131() {
      return this.floatVal2 * Math.max(0.0F, mcObj1.method_22683().method_4486() - this.fn129());
   }

   public float fn132() {
      return this.floatVal3 * Math.max(0.0F, mcObj1.method_22683().method_4502() - this.fn130());
   }

   public void fn3(float var1, float var2) {
      float var3 = Math.max(1.0F, mcObj1.method_22683().method_4486() - this.fn129());
      float var4 = Math.max(1.0F, mcObj1.method_22683().method_4502() - this.fn130());
      this.fn2(var1 / var3, var2 / var4);
   }

   public boolean fn81() {
      Module[] var1 = Category.fn120();
      float var2;
      int var10000 = (var2 = this.floatVal2 - 0.55F) == 0.0F ? 0 : (var2 < 0.0F ? -1 : 1);
      if (var1 != null) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   @Override
   public void fn1(class_332 var1, float var2) {
      this.fn2(var1, var2, false);
   }

   public void fn2(class_332 var1, float var2, boolean var3) {
      boolean var11 = false;
      float var5 = this.fn128();
      Module[] var10000 = Category.fn120();
      var1.method_51448().pushMatrix();
      var1.method_51448().translate(this.fn131(), this.fn132());
      Module[] var4 = var10000;
      var1.method_51448().scale(var5, var5);
      float var6 = var3 ? 1.0F : this.field3.fn718();
      ConfigHelper1.fn48(var6);
      boolean var7 = GuiBlurController.flag1;

      try {
         var11 = this.field1.fn98("Dock");
         label59:
         if (var4 != null) {
            label64:
            if (!var11) {
               label81: {
                  var11 = this.field1.fn98("Global");
                  if (var4 != null) {
                     if (!var11) {
                        break label81;
                     }

                     var11 = SakuraBootstrap.fn626().field18.fn705();
                  }

                  if (var4 == null) {
                     break label59;
                  }

                  if (var11) {
                     break label64;
                  }
               }

               var11 = false;
               break label59;
            }

            var11 = true;
         }

         GuiBlurController.flag1 = var11;
         this.fn1(var1, var2, var3);
      } finally {
         GuiBlurController.flag1 = var7;
         ConfigHelper1.fn619();
         var1.method_51448().popMatrix();
      }
   }

   public abstract void fn1(class_332 var1, float var2, boolean var3);

   public static void fn1(class_332 var0, float var1, float var2, float var3, float var4) {
      GuiBlurController.fn4(var0, var1, var2, var3, var4, 0.0F);
   }

   public static float fn1(class_332 var0, SubCategory var1, String var2, float var3, float var4, float var5) {
      int var6 = GuiBlurController.fn44(0.0F);
      ConfigHelper1.fn1(var0, var3 + 5.0F, var4 + 4.0F, 12.0F, 12.0F, 3.5F, UtilHelper3_2.fn3(var6, 48));
      ConfigHelper1.fn1(var0, var1, var3 + 7.5F, var4 + 6.5F, 7.0F, var6);
      ConfigHelper1.fn2(var0, var2, var3 + 21.0F, var4 + 10.0F, 7.2F, -1, true);
      ConfigHelper1.fn1(var0, var3 + 5.0F, var4 + 19.5F, var5 - 10.0F, 0.7F, 0.0F, 352321535);
      return 21.0F;
   }
}
