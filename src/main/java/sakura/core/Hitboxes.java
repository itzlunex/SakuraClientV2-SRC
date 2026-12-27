package sakura.core;

import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.net.SubCategory;

public final class Hitboxes extends CoreHelper3 {
   public static volatile Hitboxes field1;
   private final NumberSetting field2 = this.fn1(new NumberSetting("Expand", 0.35, 0.0, 1.0, 0.05));
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Players", true));
   private final EventHelper2 field4 = this.fn1(new EventHelper2("Mobs", true));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Invisible", false));

   public Hitboxes() {
      super("Hitboxes", "Visually expands entity hitboxes", SubCategory.field19);
   }

   @Override
   public void fn73() {
      field1 = this;
   }

   @Override
   public void fn76() {
      if (field1 == this) {
         field1 = null;
      }
   }

   public double fn77() {
      return this.field2.fn718();
   }

   public boolean fn2(class_1297 var1) {
      Module[] var2 = Category.fn120();
      int var10000 = ((this.fn273()) ? 1 : 0);
      if (var2 != null) {
         if (var10000 != 0 && var1 != null) {
            class_310 var3;
            label136: {
               var3 = CoreHelper76.fn292();
               net.minecraft.class_1297 var5 = var3.field_1724;
               if (var2 != null) {
                  if (var3.field_1724 == null) {
                     return false;
                  }

                  var5 = var1;
               }

               if (var2 != null) {
                  if (var5 == var3.field_1724) {
                     return false;
                  }

                  var5 = var1;
               }

               boolean var6 = var5.method_5805();
               if (var2 == null) {
                  return var6;
               }

               if (var6) {
                  var10000 = ((var1.method_31481()) ? 1 : 0);
                  if (var2 == null) {
                     break label136;
                  }

                  if (var10000 == 0) {
                     var10000 = ((this.field5.fn705()) ? 1 : 0);
                     break label136;
                  }
               }

               return false;
            }

            label87:
            if (var2 != null) {
               if (var10000 == 0) {
                  var10000 = ((var1.method_5767()) ? 1 : 0);
                  if (var2 == null) {
                     break label87;
                  }

                  if (var10000 != 0) {
                     return false;
                  }
               }

               var10000 = ((var1 instanceof class_1657) ? 1 : 0);
            }

            label78: {
               label119: {
                  if (var2 != null) {
                     if (var10000 != 0) {
                        class_1657 var4 = (class_1657)var1;
                        boolean var8 = this.field3.fn705();
                        if (var2 == null) {
                           return var8;
                        }

                        if (!var8) {
                           return false;
                        }

                        var10000 = ((var4.method_7325()) ? 1 : 0);
                        if (var2 == null) {
                           break label78;
                        }

                        if (var10000 != 0) {
                           return false;
                        }
                        break label119;
                     }

                     var10000 = ((var1 instanceof class_1309) ? 1 : 0);
                  }

                  if (var2 != null) {
                     if (var10000 == 0) {
                        return false;
                     }

                     var10000 = ((this.field4.fn705()) ? 1 : 0);
                  }

                  if (var2 == null) {
                     break label78;
                  }

                  if (var10000 == 0) {
                     return false;
                  }
               }

               double var9;
               var10000 = (var9 = var1.method_5858(var3.field_1724) - 2304.0) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
            }

            if (var2 != null) {
               var10000 = var10000 <= 0 ? 1 : 0;
            }

            return (var10000 != 0);
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }
}
