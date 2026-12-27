package sakura.module;

import net.minecraft.class_5636;
import org.joml.Vector4f;
import sakura.core.Category;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.EventHelper4;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3_2;

public class World extends ModuleHelper17 {
   public static World field1;
   private final EventHelper4 field2 = this.fn1(new EventHelper4("Time"));
   private final EventHelper2 field3 = this.field2.fn8(new EventHelper2("Custom Time", true));
   private final NumberSetting field4 = this.field2.fn8(new NumberSetting("Time Value", 13800.0, 0.0, 24000.0, 100.0));
   private final EventHelper4 field5 = this.fn1(new EventHelper4("Weather"));
   private final EventHelper3 field6 = this.field5.fn8(new EventHelper3("Weather Mode", "Clear", "Server", "Clear", "Rain", "Thunder"));
   private final EventHelper4 field7 = this.fn1(new EventHelper4("Fog"));
   private final EventHelper2 field8 = this.field7.fn8(new EventHelper2("Enable", true));
   private final EventHelper3 field9 = this.field7.fn8(new EventHelper3("Shade", "Color", "Color", "Vanilla"));
   private final ColorSetting field10 = this.field7.fn8(new ColorSetting("Fog Color", -7570471, true));
   private final EventHelper2 field11 = this.field7.fn8(new EventHelper2("Rainbow Fog", false));
   private final NumberSetting field12 = this.field7.fn8(new NumberSetting("Density", 35.0, 0.0, 100.0, 1.0, "%"));
   private final NumberSetting field13 = this.field7.fn8(new NumberSetting("Falloff", 10.0, 0.0, 100.0, 1.0, "%"));
   private final EventHelper4 field14 = this.fn1(new EventHelper4("Fluid Fog"));
   private final EventHelper2 field15 = this.field14.fn8(new EventHelper2("Enable Fluid", false));
   private final ColorSetting field16 = this.field14.fn8(new ColorSetting("Water Color", -12743681, false));
   private final NumberSetting field17 = this.field14.fn8(new NumberSetting("Water Distance", 1.5, 0.3, 4.0, 0.1, "x"));
   private final ColorSetting field18 = this.field14.fn8(new ColorSetting("Lava Color", -38400, false));
   private final NumberSetting field19 = this.field14.fn8(new NumberSetting("Lava Distance", 1.0, 0.3, 4.0, 0.1, "x"));

   public World() {
      super("World", "Client-side time, weather and fog", Category.field2, SubCategory.field29);
      field1 = this;
   }

   public static boolean fn301() {
      Module[] var0 = Category.fn120();
      World var10000 = field1;
      if (var0 != null) {
         if (field1 == null) {
            return false;
         }

         var10000 = field1;
      }

      boolean var1 = var10000.fn273();
      return var0 == null ? var1 : var1;
   }

   public static Long fn302() {
      Module[] var0 = Category.fn120();
      int var10000 = (byte)((fn301()) ? 1 : 0);
      if (var0 != null) {
         if (var10000 == 0) {
            return null;
         }

         var10000 = (byte)((field1.field3.fn705()) ? 1 : 0);
      }

      if (var0 == null) {
         return (long)var10000;
      } else {
         return var10000 != 0 ? (long)field1.field4.fn719() : null;
      }
   }

   public static Float fn303() {
      Module[] var0 = Category.fn120();
      if (!fn301()) {
         return null;
      } else {
         int var10000;
         String var1 = field1.field6.fn724();
         byte var2 = -1;
         var10000 = var1.hashCode();
         label44:
         if (var0 != null) {
            switch (var10000) {
               case 65193517:
                  var10000 = ((var1.equals("Clear")) ? 1 : 0);
                  if (var0 == null) {
                     break label44;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var2 = 0;
                  if (var0 != null) {
                     break;
                  }
               case 2539444:
                  var10000 = ((var1.equals("Rain")) ? 1 : 0);
                  if (var0 == null) {
                     break label44;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var2 = 1;
                  if (var0 != null) {
                     break;
                  }
               case 329757892:
                  var10000 = ((var1.equals("Thunder")) ? 1 : 0);
                  if (var0 == null) {
                     break label44;
                  }

                  if (var10000 != 0) {
                     var2 = 2;
                  }
            }

            var10000 = var2;
         }
         return switch (var10000) {
            case 0 -> 0.0F;
            case 1, 2 -> 1.0F;
            default -> null;
         };
      }
   }

   public static Float fn304() {
      Module[] var0 = Category.fn120();
      if (!fn301()) {
         return null;
      } else {
         int var10000;
         String var1 = field1.field6.fn724();
         byte var2 = -1;
         var10000 = var1.hashCode();
         label44:
         if (var0 != null) {
            switch (var10000) {
               case 65193517:
                  var10000 = ((var1.equals("Clear")) ? 1 : 0);
                  if (var0 == null) {
                     break label44;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var2 = 0;
                  if (var0 != null) {
                     break;
                  }
               case 2539444:
                  var10000 = ((var1.equals("Rain")) ? 1 : 0);
                  if (var0 == null) {
                     break label44;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var2 = 1;
                  if (var0 != null) {
                     break;
                  }
               case 329757892:
                  var10000 = ((var1.equals("Thunder")) ? 1 : 0);
                  if (var0 == null) {
                     break label44;
                  }

                  if (var10000 != 0) {
                     var2 = 2;
                  }
            }

            var10000 = var2;
         }
         return switch (var10000) {
            case 0, 1 -> 0.0F;
            case 2 -> 1.0F;
            default -> null;
         };
      }
   }

   public static void fn1(Vector4f var0, class_5636 var1) {
      World var11 = null;
      float var12 = 0.0F;
      Module[] var2 = Category.fn120();
      if (fn301()) {
         World var3 = field1;
         class_5636 var10000 = var1;
         class_5636 var10001 = class_5636.field_27886;
         if (var2 != null) {
            label81:
            if (var1 == class_5636.field_27886) {
               int var8 = ((var3.field15.fn705()) ? 1 : 0);
               if (var2 != null) {
                  if (var8 == 0) {
                     break label81;
                  }

                  var8 = var3.field16.fn722();
               }

               int var4 = var8;
               var0.set(UtilHelper3_2.fn11(var4) / 255.0F, UtilHelper3_2.fn12(var4) / 255.0F, UtilHelper3_2.fn13(var4) / 255.0F, var0.w);
               if (var2 != null) {
                  return;
               }
            }

            var10000 = var1;
            var10001 = class_5636.field_27885;
         }

         if (var2 != null) {
            label69:
            if (var10000 == var10001) {
               int var9 = ((var3.field15.fn705()) ? 1 : 0);
               if (var2 != null) {
                  if (var9 == 0) {
                     break label69;
                  }

                  var9 = var3.field18.fn722();
               }

               int var6 = var9;
               var0.set(UtilHelper3_2.fn11(var6) / 255.0F, UtilHelper3_2.fn12(var6) / 255.0F, UtilHelper3_2.fn13(var6) / 255.0F, var0.w);
               if (var2 != null) {
                  return;
               }
            }

            var10000 = var1;
            var10001 = class_5636.field_27888;
         }

         label60: {
            if (var2 != null) {
               if (var10000 == var10001) {
                  break label60;
               }

               var10000 = var1;
               var10001 = class_5636.field_60563;
            }

            if (var10000 != var10001) {
               return;
            }
         }

         boolean var10 = var3.field8.fn705();
         if (var2 != null) {
            if (!var10) {
               return;
            }

            var10 = var3.field9.fn98("Color");
         }

         label47: {
            label91: {
               if (var2 != null) {
                  if (!var10) {
                     return;
                  }

                  var11 = var3;
                  if (var2 == null) {
                     break label91;
                  }

                  var10 = var3.field11.fn705();
               }

               if (var10) {
                  var12 = UtilHelper3_2.fn1((float)(UtilHelper1.fn19() * 0.05 % 1.0), 0.55F, 1.0F, 255);
                  break label47;
               }

               var11 = var3;
            }

            var12 = var11.field10.fn722();
         }

         int var7 = (int)(var12);
         float var5 = 0.45F + var3.field12.fn718() / 100.0F * 0.55F;
         var0.set(
            var0.x + (UtilHelper3_2.fn11(var7) / 255.0F - var0.x) * var5,
            var0.y + (UtilHelper3_2.fn12(var7) / 255.0F - var0.y) * var5,
            var0.z + (UtilHelper3_2.fn13(var7) / 255.0F - var0.z) * var5,
            var0.w
         );
      }
   }

   public static boolean fn1(float[] var0, class_5636 var1) {
      Module[] var2 = Category.fn120();
      boolean var10000 = fn301();
      if (var2 != null) {
         if (var10000) {
            World var3 = field1;
            class_5636 var7 = var1;
            class_5636 var10001 = class_5636.field_27886;
            if (var2 != null) {
               if (var1 == class_5636.field_27886) {
                  var10000 = var3.field15.fn705();
                  if (var2 == null) {
                     return var10000;
                  }

                  if (var10000) {
                     var0[0] *= var3.field17.fn718();
                     var0[1] *= var3.field17.fn718();
                     return true;
                  }
               }

               var7 = var1;
               var10001 = class_5636.field_27885;
            }

            if (var2 != null) {
               if (var7 == var10001) {
                  var10000 = var3.field15.fn705();
                  if (var2 == null) {
                     return var10000;
                  }

                  if (var10000) {
                     var0[0] *= var3.field19.fn718();
                     var0[1] *= var3.field19.fn718();
                     return true;
                  }
               }

               var7 = var1;
               var10001 = class_5636.field_27888;
            }

            label41: {
               if (var2 != null) {
                  if (var7 == var10001) {
                     break label41;
                  }

                  var7 = var1;
                  var10001 = class_5636.field_60563;
               }

               if (var7 != var10001) {
                  return false;
               }
            }

            World var10 = var3;
            if (var2 != null) {
               if (!var3.field8.fn705()) {
                  return false;
               }

               var10 = var3;
            }

            float var4 = var10.field12.fn718() / 100.0F;
            float var5 = var0[3] * (1.0F - var4 * 0.82F);
            float var6 = var5 * (var3.field13.fn718() / 100.0F) * (1.0F - var4 * 0.5F);
            var0[0] = Math.min(var0[0], var6);
            var0[1] = Math.min(var0[1], var5);
            return true;
         }

         var10000 = false;
      }

      return var10000;
   }
}
