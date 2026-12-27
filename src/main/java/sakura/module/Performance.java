package sakura.module;

import sakura.core.Category;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;

public class Performance extends ModuleHelper14 {
   public static Performance field1;
   public final NumberSetting field2 = this.fn1(new NumberSetting("Max Particles", 600.0, 100.0, 2000.0, 50.0));
   public final NumberSetting field3 = this.fn1(new NumberSetting("Target FPS", 60.0, 20.0, 240.0, 5.0));
   public final EventHelper2 field4 = this.fn1(new EventHelper2("Low FPS Mode", true));
   public final EventHelper2 field5 = this.fn1(new EventHelper2("Disable Glow", false));
   private boolean flag1;

   public Performance() {
      super("Performance", "Limit particles and automatically reduce effects at low frame rates", Category.field5, SubCategory.field7);
      field1 = this;
   }

   @Override
   public boolean fn127() {
      return true;
   }

   @Override
   public String fn84() {
      return this.flag1 ? "Low FPS" : null;
   }

   @Override
   public void fn75() {
      boolean var6 = false;
      Module[] var1 = Category.fn120();
      Performance var10000 = this;
      if (var1 != null) {
         label56:
         if (this.fn273()) {
            int var4 = ((this.field4.fn705()) ? 1 : 0);
            if (var1 != null) {
               if (var4 == 0) {
                  break label56;
               }

               var4 = mcObj1.method_47599();
            }

            int var2 = var4;
            int var5 = var2;
            if (var1 != null) {
               if (var2 <= 0) {
                  return;
               }

               var5 = this.field3.fn719();
            }

            int var3;
            var3 = var5;
            var6 = this.flag1;
            label40:
            if (var1 != null) {
               if (!this.flag1) {
                  var6 = (var2 != 0);
                  if (var1 == null) {
                     break label40;
                  }

                  if (var2 < var3 - 5) {
                     this.flag1 = true;
                     if (var1 != null) {
                        return;
                     }
                  }
               }

               var6 = this.flag1;
            }

            if (var1 != null) {
               if (!var6) {
                  return;
               }

               var6 = (var2 != 0);
            }

            if (((var6 ? 1 : 0)) > var3 + 5) {
               this.flag1 = false;
            }

            return;
         }

         var10000 = this;
      }

      var10000.flag1 = false;
   }

   @Override
   public void fn76() {
      this.flag1 = false;
   }

   public static int fn118() {
      Module[] var0 = Category.fn120();
      Performance var10000 = field1;
      if (var0 != null) {
         if (field1 == null) {
            return 100000;
         }

         var10000 = field1;
      }

      byte var2 = (byte)((var10000.fn273()) ? 1 : 0);
      if (var0 == null) {
         return var2;
      } else if (var2 != 0) {
         int var1 = field1.field2.fn719();
         int var3 = ((field1.flag1) ? 1 : 0);
         if (var0 != null) {
            if (field1.flag1) {
               byte var4 = (byte)((field1.field4.fn705()) ? 1 : 0);
               if (var0 == null) {
                  return var4;
               }

               if (var4 != 0) {
                  var1 = Math.min(var1, 250);
               }
            }

            var3 = var1;
         }

         return var3;
      } else {
         return 100000;
      }
   }

   public static boolean fn81() {
      Module[] var0 = Category.fn120();
      Performance var10000 = field1;
      if (var0 != null) {
         if (field1 == null) {
            return true;
         }

         var10000 = field1;
      }

      boolean var1 = var10000.fn273();
      if (var0 == null) {
         return var1;
      } else if (var1) {
         boolean var2 = field1.field5.fn705();
         if (var0 != null) {
            if (var2) {
               return false;
            }

            var2 = field1.flag1;
         }

         if (var0 != null) {
            if (var2) {
               boolean var3 = field1.field4.fn705();
               if (var0 == null) {
                  return var3;
               }

               if (var3) {
                  return false;
               }
            }

            var2 = true;
         }

         return var2;
      } else {
         return true;
      }
   }
}
