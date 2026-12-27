package sakura.module;

import net.minecraft.class_1306;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_7833;
import sakura.core.Category;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.EventHelper4;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;

public class Animations extends ModuleHelper68 {
   public static Animations field1;
   public final EventHelper3 field2 = this.fn1(
      new EventHelper3("Swing Animation", "Smooth", "Vanilla", "Smooth", "Spin", "Stab", "Exhibition", "Slide", "Push", "Swank")
   );
   public final NumberSetting field3 = this.fn1(new NumberSetting("Duration Factor", 1.4, 0.5, 4.0, 0.05, "x"));
   public final EventHelper2 field4 = this.fn1(new EventHelper2("No Equip Bob", false));
   private final EventHelper4 field5 = this.fn1(new EventHelper4("Main Hand"));
   private final NumberSetting field6 = this.field5.fn8(new NumberSetting("Offset X", 0.0, -1.0, 1.0, 0.01));
   private final NumberSetting field7 = this.field5.fn8(new NumberSetting("Offset Y", 0.0, -1.0, 1.0, 0.01));
   private final NumberSetting field8 = this.field5.fn8(new NumberSetting("Offset Z", 0.0, -1.0, 1.0, 0.01));
   private final NumberSetting field9 = this.field5.fn8(new NumberSetting("Scale", 1.0, 0.3, 2.0, 0.01));
   private final NumberSetting field10 = this.field5.fn8(new NumberSetting("Rotate X", 0.0, -180.0, 180.0, 1.0, "°"));
   private final NumberSetting field11 = this.field5.fn8(new NumberSetting("Rotate Y", 0.0, -180.0, 180.0, 1.0, "°"));
   private final NumberSetting field12 = this.field5.fn8(new NumberSetting("Rotate Z", 0.0, -180.0, 180.0, 1.0, "°"));
   private final EventHelper4 field13 = this.fn1(new EventHelper4("Off Hand"));
   private final NumberSetting field14 = this.field13.fn8(new NumberSetting("Offset X", 0.0, -1.0, 1.0, 0.01));
   private final NumberSetting field15 = this.field13.fn8(new NumberSetting("Offset Y", 0.0, -1.0, 1.0, 0.01));
   private final NumberSetting field16 = this.field13.fn8(new NumberSetting("Offset Z", 0.0, -1.0, 1.0, 0.01));
   private final NumberSetting field17 = this.field13.fn8(new NumberSetting("Scale", 1.0, 0.3, 2.0, 0.01));
   private final NumberSetting field18 = this.field13.fn8(new NumberSetting("Rotate X", 0.0, -180.0, 180.0, 1.0, "°"));
   private final NumberSetting field19 = this.field13.fn8(new NumberSetting("Rotate Y", 0.0, -180.0, 180.0, 1.0, "°"));
   private final NumberSetting field20 = this.field13.fn8(new NumberSetting("Rotate Z", 0.0, -180.0, 180.0, 1.0, "°"));

   public Animations() {
      super("Animations", "Swing animations and hand positioning", Category.field3, SubCategory.field31);
      field1 = this;
   }

   @Override
   public String fn84() {
      return this.field2.fn724();
   }

   public static boolean fn88() {
      Module[] var0 = Category.fn120();
      Animations var10000 = field1;
      if (var0 != null) {
         if (field1 == null) {
            return false;
         }

         var10000 = field1;
      }

      boolean var1 = var10000.fn273();
      return var0 == null ? var1 : var1;
   }

   public boolean fn1(class_4587 var1, class_1306 var2, float var3) {
      Module[] var4 = Category.fn120();
      int var10000 = ((this.field2.fn98("Vanilla")) ? 1 : 0);
      if (var4 != null) {
         if (var10000 == 0) {
            int var5;
            float var6;
            float var7;
            float var8;
            var5 = var2 == class_1306.field_6183 ? 1 : -1;
            var6 = class_3532.method_15374(var3 * var3 * (float) Math.PI);
            var7 = class_3532.method_15374(class_3532.method_15355(var3) * (float) Math.PI);
            var8 = class_3532.method_15374(var3 * (float) Math.PI);
            String var9 = this.field2.fn724();
            byte var10 = -1;
            var10000 = var9.hashCode();
            label105:
            if (var4 != null) {
               switch (var10000) {
                  case -1814666802:
                     var10000 = ((var9.equals("Smooth")) ? 1 : 0);
                     if (var4 == null) {
                        break label105;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var10 = 0;
                     if (var4 != null) {
                        break;
                     }
                  case 2583650:
                     var10000 = ((var9.equals("Spin")) ? 1 : 0);
                     if (var4 == null) {
                        break label105;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var10 = 1;
                     if (var4 != null) {
                        break;
                     }
                  case 2587234:
                     var10000 = ((var9.equals("Stab")) ? 1 : 0);
                     if (var4 == null) {
                        break label105;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var10 = 2;
                     if (var4 != null) {
                        break;
                     }
                  case -352259601:
                     var10000 = ((var9.equals("Exhibition")) ? 1 : 0);
                     if (var4 == null) {
                        break label105;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var10 = 3;
                     if (var4 != null) {
                        break;
                     }
                  case 79973777:
                     var10000 = ((var9.equals("Slide")) ? 1 : 0);
                     if (var4 == null) {
                        break label105;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var10 = 4;
                     if (var4 != null) {
                        break;
                     }
                  case 2499386:
                     var10000 = ((var9.equals("Push")) ? 1 : 0);
                     if (var4 == null) {
                        break label105;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var10 = 5;
                     if (var4 != null) {
                        break;
                     }
                  case 80294106:
                     var10000 = ((var9.equals("Swank")) ? 1 : 0);
                     if (var4 == null) {
                        break label105;
                     }

                     if (var10000 != 0) {
                        var10 = 6;
                     }
               }

               var10000 = var10;
            }

            if (var4 != null) {
               label64: {
                  switch (var10000) {
                     case 0:
                        var1.method_46416(var5 * -0.18F * var7, 0.08F * var7, -0.16F * var8);
                        var1.method_22907(class_7833.field_40716.rotationDegrees(var5 * (45.0F - 25.0F * var6)));
                        var1.method_22907(class_7833.field_40718.rotationDegrees(var5 * var7 * -14.0F));
                        var1.method_22907(class_7833.field_40714.rotationDegrees(var7 * -55.0F));
                        var1.method_22907(class_7833.field_40716.rotationDegrees(var5 * -45.0F));
                        if (var4 != null) {
                           break;
                        }
                     case 1:
                        var1.method_46416(0.0F, 0.06F * var7, -0.12F * var7);
                        var1.method_22907(class_7833.field_40714.rotationDegrees(-var3 * 360.0F));
                        if (var4 != null) {
                           break;
                        }
                     case 2:
                        var1.method_46416(var5 * -0.05F * var7, 0.05F * var7, -0.45F * var7);
                        var1.method_22907(class_7833.field_40714.rotationDegrees(-12.0F * var7));
                        if (var4 != null) {
                           break;
                        }
                     case 3:
                        var1.method_46416(0.0F, -0.12F * var7, 0.05F * var7);
                        var1.method_22907(class_7833.field_40716.rotationDegrees(var5 * 45.0F));
                        var1.method_22907(class_7833.field_40718.rotationDegrees(var5 * var7 * -30.0F));
                        var1.method_22907(class_7833.field_40714.rotationDegrees(var7 * -70.0F));
                        var1.method_22907(class_7833.field_40716.rotationDegrees(var5 * -45.0F));
                        if (var4 != null) {
                           break;
                        }
                     case 4:
                        var1.method_46416(var5 * -0.42F * var7, 0.0F, -0.05F * var7);
                        var1.method_22907(class_7833.field_40716.rotationDegrees(var5 * 45.0F));
                        var1.method_22907(class_7833.field_40718.rotationDegrees(var5 * var7 * -45.0F));
                        var1.method_22907(class_7833.field_40716.rotationDegrees(var5 * -45.0F));
                        if (var4 != null) {
                           break;
                        }
                     case 5:
                        var1.method_46416(0.0F, 0.05F * var7, -0.32F * var7);
                        var1.method_22907(class_7833.field_40714.rotationDegrees(-85.0F * var7));
                        if (var4 != null) {
                           break;
                        }
                     case 6:
                        var1.method_46416(var5 * -0.3F * var7, 0.12F * var7, -0.1F * var8);
                        var1.method_22907(class_7833.field_40716.rotationDegrees(var5 * (45.0F + var6 * -35.0F)));
                        var1.method_22907(class_7833.field_40718.rotationDegrees(var5 * var7 * -65.0F));
                        var1.method_22907(class_7833.field_40714.rotationDegrees(var7 * -25.0F));
                        var1.method_22907(class_7833.field_40716.rotationDegrees(var5 * -45.0F));
                        if (var4 == null) {
                           break label64;
                        }
                        break;
                     default:
                        break label64;
                  }

                  return true;
               }

               var10000 = 0;
            }

            return (var10000 != 0);
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   public void fn1(class_4587 var1, class_1306 var2, boolean var3) {
      Module[] var4 = Category.fn120();
      int var5 = var2 == class_1306.field_6183 ? 1 : -1;
      if (var4 != null) {
         if (var3) {
            var1.method_46416(var5 * this.field6.fn718(), this.field7.fn718(), this.field8.fn718());
            fn1(var1, var5, this.field10.fn718(), this.field11.fn718(), this.field12.fn718());
            float var6 = this.field9.fn718();
            var1.method_22905(var6, var6, var6);
            if (var4 != null) {
               return;
            }
         }

         var1.method_46416(var5 * this.field14.fn718(), this.field15.fn718(), this.field16.fn718());
         fn1(var1, var5, this.field18.fn718(), this.field19.fn718(), this.field20.fn718());
      }

      float var7 = this.field17.fn718();
      var1.method_22905(var7, var7, var7);
   }

   private static void fn1(class_4587 var0, int var1, float var2, float var3, float var4) {
      Module[] var5 = Category.fn120();
      float var6;
      int var10000 = (var6 = var2 - 0.0F) == 0.0F ? 0 : (var6 < 0.0F ? -1 : 1);
      if (var5 != null) {
         if (var10000 != 0) {
            var0.method_22907(class_7833.field_40714.rotationDegrees(var2));
         }

         float var7;
         var10000 = (var7 = var3 - 0.0F) == 0.0F ? 0 : (var7 < 0.0F ? -1 : 1);
      }

      if (var5 != null) {
         if (var10000 != 0) {
            var0.method_22907(class_7833.field_40716.rotationDegrees(var1 * var3));
         }

         float var8;
         var10000 = (var8 = var4 - 0.0F) == 0.0F ? 0 : (var8 < 0.0F ? -1 : 1);
      }

      if (var10000 != 0) {
         var0.method_22907(class_7833.field_40718.rotationDegrees(var1 * var4));
      }
   }
}
