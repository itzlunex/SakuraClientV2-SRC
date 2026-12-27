package sakura.module;

import net.minecraft.class_315;

import net.minecraft.class_3675;
import sakura.core.Category;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper5;

public class Zoom extends ModuleHelper64 {
   public static Zoom field1;
   private final EventHelper3 field2 = this.fn1(new EventHelper3("Mode", "Hold", "Hold", "Toggle"));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Zoom", 3.0, 1.5, 10.0, 0.1, "x"));
   private final EventHelper2 field4 = this.fn1(new EventHelper2("Scroll Adjust", true));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Smooth", true));
   private final EventHelper2 field6 = this.fn1(new EventHelper2("Cinematic Camera", false));
   private final UtilHelper5 field7 = new UtilHelper5(1.0F, 12.0F);
   private long longVal1;
   private float floatVal1;
   private float floatVal2;
   private boolean flag1;
   private static final long longVal2;
   private static final long longVal3;

   public Zoom() {
      super("Zoom", "Camera zoom with a keybind; hold the key in Hold mode", Category.field5, SubCategory.field9);
      this.longVal1 = longVal3;
      this.floatVal1 = 1.0F;
      this.floatVal2 = -1.0F;
      field1 = this;
   }

   @Override
   public boolean fn127() {
      return false;
   }

   @Override
   public void fn274() {
      Module[] var1 = Category.fn120();
      boolean var10001 = this.fn273();
      if (var1 != null) {
         var10001 = !var10001;
      }

      this.fn1(var10001, false);
   }

   @Override
   public String fn84() {
      return this.field3.fn717();
   }

   @Override
   public void fn73() {
      this.floatVal2 = -1.0F;
      this.fn288();
   }

   private void fn288() {
      class_315 var2 = null;
      Module[] var1;
      boolean var10000;
      var1 = Category.fn120();
      var10000 = this.flag1;
      label36:
      if (var1 != null) {
         if (this.flag1) {
            var10000 = this.field6.fn705();
            if (var1 == null) {
               break label36;
            }

            if (!var10000) {
               this.fn76();
            }
         }

         var10000 = this.field6.fn705();
      }

      label39: {
         if (var1 != null) {
            if (!var10000) {
               return;
            }

            var2 = mcObj1.field_1690;
            if (var1 == null) {
               break label39;
            }

            var10000 = mcObj1.field_1690.field_1914;
         }

         if (var10000) {
            return;
         }

         var2 = mcObj1.field_1690;
      }

      var2.field_1914 = true;
      this.flag1 = true;
   }

   @Override
   public void fn76() {
      Module[] var1 = Category.fn120();
      Zoom var10000 = this;
      if (var1 != null) {
         if (!this.flag1) {
            return;
         }

         mcObj1.field_1690.field_1914 = false;
         var10000 = this;
      }

      var10000.flag1 = false;
   }

   @Override
   public void fn75() {
      Module[] var10000 = Category.fn120();
      this.fn288();
      Module[] var1 = var10000;
      int var2 = ((this.field4.fn705()) ? 1 : 0);
      if (var1 != null) {
         if (var2 == 0) {
            this.floatVal2 = -1.0F;
         }

         var2 = ((this.field2.fn98("Hold")) ? 1 : 0);
      }

      if (var1 != null) {
         if (var2 == 0) {
            return;
         }

         var2 = this.fn275();
      }

      if (var2 >= 0 && mcObj1.field_1755 == null) {
         Zoom var3 = this;
         if (var1 != null) {
            if (this.fn275() <= (int)longVal2 && class_3675.method_15987(mcObj1.method_22683(), this.fn275())) {
               return;
            }

            var3 = this;
         }

         var3.fn1(false, false);
      }
   }

   public static float fn289() {
      float var5 = 0.0F;
      Module[] var10000 = Category.fn120();
      Zoom var1 = field1;
      Module[] var0 = var10000;
      Zoom var3 = var1;
      if (var0 != null) {
         if (var1 == null) {
            return 1.0F;
         }

         var3 = var1;
      }

      if (var0 != null) {
         label36:
         if (var3.longVal1 != UtilHelper1.fn17()) {
            label43: {
               var1.longVal1 = UtilHelper1.fn17();
               int var4 = ((var1.fn273()) ? 1 : 0);
               if (var0 != null) {
                  if (var4 == 0) {
                     var5 = 1.0F;
                     break label43;
                  }

                  var5 = var1.floatVal2;
                  if (var0 == null) {
                     break label43;
                  }

                  float var7;
                  var4 = (var7 = var1.floatVal2 - 0.0F) == 0.0F ? 0 : (var7 < 0.0F ? -1 : 1);
               }

               var5 = var4 > 0 ? var1.floatVal2 : var1.field3.fn718();
            }

            float var2 = var5;
            Zoom var6 = var1;
            if (var0 != null) {
               if (var1.field5.fn705()) {
                  var1.floatVal1 = var1.field7.fn5(var2);
                  if (var0 != null) {
                     break label36;
                  }
               }

               var1.field7.fn6(var2);
               var6 = var1;
            }

            var6.floatVal1 = var2;
         }

         var3 = var1;
      }

      return var3.floatVal1;
   }

   public static boolean fn3(double var0) {
      float var8 = 0.0F;
      Module[] var10000 = Category.fn120();
      Zoom var3 = field1;
      Module[] var2 = var10000;
      Zoom var5 = var3;
      if (var2 != null) {
         if (var3 == null) {
            return false;
         }

         var5 = var3;
      }

      boolean var6 = var5.fn273();
      if (var2 == null) {
         return var6;
      } else {
         if (var6) {
            boolean var10 = var3.field4.fn705();
            if (var2 == null) {
               return var10;
            }

            if (var10) {
               double var9;
               int var11 = (var9 = var0 - 0.0) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
               if (var2 == null) {
                  return (var11 != 0);
               }

               if (var11 != 0) {
                  label30: {
                     Zoom var7 = var3;
                     if (var2 != null) {
                        if (var3.floatVal2 > 0.0F) {
                           var8 = var3.floatVal2;
                           break label30;
                        }

                        var7 = var3;
                     }

                     var8 = var7.field3.fn718();
                  }

                  float var4 = var8;
                  var3.floatVal2 = Math.max(1.2F, Math.min(30.0F, var4 * (var0 > 0.0 ? 1.15F : 0.86956525F)));
                  return true;
               }
            }
         }

         return false;
      }
   }

   static {
      long var2 = 3559506813168585932L;
      long var10002 = -4660748136799597168L ^ var2;
      byte var10001 = -1;
      longVal2 = var10002;
      long var0 = 3135073310222238072L;
      var10002 = -3135073310222238073L ^ var0;
      var10001 = -1;
      longVal3 = var10002;
   }
}
