package sakura.module;

import net.minecraft.class_1109;
import net.minecraft.class_1297;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_746;
import sakura.config.ConfigHelper1;
import sakura.core.Category;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3_2;
import sakura.util.UtilHelper5;

public class HitMarker extends ModuleHelper40 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Style", "Cross", "Cross", "Circle", "Brackets", "Dot"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Size", 5.0, 2.0, 14.0, 0.5));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Thickness", 1.3, 0.5, 4.0, 0.1));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Duration", 0.35, 0.1, 1.5, 0.05, "s"));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Crit Highlight", true));
   private final ColorSetting field6 = this.fn1(new ColorSetting("Color", -1, false));
   private final ColorSetting field7 = this.fn1(new ColorSetting("Crit Color", -42386, false));
   private final EventHelper3 field8 = this.fn1(new EventHelper3("Sound", "None", "None", "Click", "Ding", "Pop", "XP", "Chime", "Hat"));
   private final NumberSetting field9 = this.fn1(new NumberSetting("Volume", 0.6, 0.05, 1.0, 0.05));
   private final NumberSetting field10 = this.fn1(new NumberSetting("Pitch", 1.0, 0.5, 2.0, 0.05));
   private double doubleVal1 = -10.0;
   private boolean flag1;

   public HitMarker() {
      super("Hit Marker", "Crosshair hit markers and hit sounds", Category.field4, SubCategory.field6);
      this.field7.fn1(this.field5::fn705);
      this.field9.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field8.fn98("None");
         if (var1 != null) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.field10.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field8.fn98("None");
         if (var1 != null) {
            var10000 = !var10000;
         }

         return var10000;
      });
   }

   @Override
   public boolean fn127() {
      return false;
   }

   @Override
   public void fn3(class_1297 var1) {
      Module[] var2;
      int var9;
      label129: {
         label132: {
            Module[] _op10000 = Category.fn120();
            this.doubleVal1 = UtilHelper1.fn19();
            var2 = _op10000;
            class_746 var10001 = mcObj1.field_1724;
            if (var2 != null) {
               if (mcObj1.field_1724 == null) {
                  break label132;
               }

               var10001 = mcObj1.field_1724;
            }

            double var10;
            var9 = (var10 = var10001.field_6017 - 0.0) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
            if (var2 != null) {
               if (var9 <= 0) {
                  break label132;
               }

               var9 = ((mcObj1.field_1724.method_24828()) ? 1 : 0);
            }

            if (var2 != null) {
               if (var9 != 0) {
                  break label132;
               }

               var9 = ((mcObj1.field_1724.method_6101()) ? 1 : 0);
            }

            if (var2 != null) {
               if (var9 != 0) {
                  break label132;
               }

               var9 = ((mcObj1.field_1724.method_5799()) ? 1 : 0);
            }

            if (var2 != null) {
               if (var9 != 0) {
                  break label132;
               }

               var9 = ((mcObj1.field_1724.method_5765()) ? 1 : 0);
            }

            if (var2 == null) {
               break label129;
            }

            if (var9 == 0) {
               var9 = 1;
               break label129;
            }
         }

         var9 = 0;
      }

      int var7;
      this.flag1 = (var9 != 0);
      String var4 = this.field8.fn724();
      byte var5 = -1;
      var7 = var4.hashCode();
      label98:
      if (var2 != null) {
         switch (var7) {
            case 65197416:
               var7 = ((var4.equals("Click")) ? 1 : 0);
               if (var2 == null) {
                  break label98;
               }

               if (var7 == 0) {
                  break;
               }

               var5 = 0;
               if (var2 != null) {
                  break;
               }
            case 2130206:
               var7 = ((var4.equals("Ding")) ? 1 : 0);
               if (var2 == null) {
                  break label98;
               }

               if (var7 == 0) {
                  break;
               }

               var5 = 1;
               if (var2 != null) {
                  break;
               }
            case 80433:
               var7 = ((var4.equals("Pop")) ? 1 : 0);
               if (var2 == null) {
                  break label98;
               }

               if (var7 == 0) {
                  break;
               }

               var5 = 2;
               if (var2 != null) {
                  break;
               }
            case 2808:
               var7 = ((var4.equals("XP")) ? 1 : 0);
               if (var2 == null) {
                  break label98;
               }

               if (var7 == 0) {
                  break;
               }

               var5 = 3;
               if (var2 != null) {
                  break;
               }
            case 65078556:
               var7 = ((var4.equals("Chime")) ? 1 : 0);
               if (var2 == null) {
                  break label98;
               }

               if (var7 == 0) {
                  break;
               }

               var5 = 4;
               if (var2 != null) {
                  break;
               }
            case 72315:
               var7 = ((var4.equals("Hat")) ? 1 : 0);
               if (var2 == null) {
                  break label98;
               }

               if (var7 != 0) {
                  var5 = 5;
               }
         }

         var7 = var5;
      }
      class_3414 var3 = switch (var7) {
         case 0 -> (class_3414)class_3417.field_15015.comp_349();
         case 1 -> (class_3414)class_3417.field_14793.comp_349();
         case 2 -> class_3417.field_15197;
         case 3 -> class_3417.field_14627;
         case 4 -> class_3417.field_26980;
         case 5 -> (class_3414)class_3417.field_15204.comp_349();
         default -> null;
      };
      if (var3 != null) {
         float var6 = this.field10.fn718() * (this.flag1 ? 1.2F : 1.0F);
         mcObj1.method_1483().method_4873(class_1109.method_4757(var3, var6, this.field9.fn718()));
      }
   }

   @Override
   public void fn1(class_332 var1, float var2) {
      HitMarker var10000 = null;
      int var27 = 0;
      int var28 = 0;
      Module[] _op10000 = Category.fn120();
      float var4 = (float)((UtilHelper1.fn19() - this.doubleVal1) / this.field4.fn718());
      Module[] var3 = _op10000;
      float var29;
      int var25 = (var29 = var4 - 0.0F) == 0.0F ? 0 : (var29 < 0.0F ? -1 : 1);
      if (var3 != null) {
         if (var25 < 0) {
            return;
         }

         float var30;
         var25 = (var30 = var4 - 1.0F) == 0.0F ? 0 : (var30 < 0.0F ? -1 : 1);
      }

      if (var3 != null) {
         if (var25 >= 0) {
            return;
         }

         var25 = ((mcObj1.field_1690.method_31044().method_31035()) ? 1 : 0);
      }

      if (var25 == 0) {
         float var5;
         float var6;
         float var7;
         float var8;
         label128: {
            var5 = 1.0F - UtilHelper5.fn8(var4);
            var6 = 1.0F + 0.5F * UtilHelper5.fn7(var4);
            var7 = mcObj1.method_22683().method_4486() / 2.0F;
            var8 = mcObj1.method_22683().method_4502() / 2.0F;
            var10000 = this;
            label127:
            if (var3 != null) {
               if (this.flag1) {
                  var10000 = this;
                  if (var3 == null) {
                     break label127;
                  }

                  if (this.field5.fn705()) {
                     var27 = this.field7.fn722();
                     break label128;
                  }
               }

               var10000 = this;
            }

            var27 = var10000.field6.fn722();
         }

         int var9;
         float var10;
         float var11;
         var9 = UtilHelper3_2.fn2(var27, var5);
         var10 = this.field2.fn718() * (this.flag1 ? 1.25F : 1.0F);
         var11 = this.field3.fn718();
         String var12 = this.field1.fn724();
         byte var13 = -1;
         var28 = (byte)((byte)(var12.hashCode()));
         label104:
         if (var3 != null) {
            switch (var28) {
               case 2018617584:
                  var28 = (byte)((var12.equals("Circle")) ? 1 : 0);
                  if (var3 == null) {
                     break label104;
                  }

                  if (var28 == 0) {
                     break;
                  }

                  var13 = 0;
                  if (var3 != null) {
                     break;
                  }
               case 29314283:
                  var28 = (byte)((var12.equals("Brackets")) ? 1 : 0);
                  if (var3 == null) {
                     break label104;
                  }

                  if (var28 == 0) {
                     break;
                  }

                  var13 = 1;
                  if (var3 != null) {
                     break;
                  }
               case 68905:
                  var28 = (byte)((var12.equals("Dot")) ? 1 : 0);
                  if (var3 == null) {
                     break label104;
                  }

                  if (var28 != 0) {
                     var13 = 2;
                  }
            }

            var28 = var13;
         }

         switch (var28) {
            case 0:
               float var14 = var10 * 3.2F * var6;
               ConfigHelper1.fn1(var1, NetEnum2.field10, var7 - var14 / 2.0F, var8 - var14 / 2.0F, var14, var9, false);
               if (var3 != null) {
                  return;
               }
            case 1:
               float var15 = var10 * 0.9F * var6;
               float var16 = var10 * 0.8F;
               byte var17 = -1;

               while (var17 <= 1) {
                  if (var3 == null) {
                     return;
                  }

                  byte var18 = -1;

                  label90: {
                     while (var18 <= 1) {
                        float var19 = var7 + var17 * var15;
                        float var20 = var8 + var18 * var15;
                        if (var3 == null) {
                           break label90;
                        }

                        ConfigHelper1.fn1(var1, var17 > 0 ? var19 - var16 : var19, var20 - var11 / 2.0F, var16, var11, var11 / 2.0F, var9);
                        float var10001 = var19;
                        float var10002 = var11 / 2.0F;
                        if (var3 != null) {
                           var10001 = var19 - var10002;
                           var10002 = var18 > 0 ? var20 - var16 : var20;
                        }

                        ConfigHelper1.fn1(var1, var10001, var10002, var11, var16, var11 / 2.0F, var9);
                        var18 += 2;
                        if (var3 == null) {
                           break;
                        }
                     }

                     var17 += 2;
                  }

                  if (var3 == null) {
                     break;
                  }
               }

               if (var3 != null) {
                  return;
               }
            case 2:
               float var21 = var10 * 0.45F * (2.0F - var6);
               ConfigHelper1.fn3(var1, var7, var8, var21 + 1.0F, UtilHelper3_2.fn2(-16777216, var5 * 0.5F));
               ConfigHelper1.fn3(var1, var7, var8, var21, var9);
               if (var3 != null) {
                  return;
               }
         }

         float var22 = var10 * 0.55F * var6;
         float var23 = var10;
         int var24 = 0;

         while (var24 < 4) {
            var1.method_51448().pushMatrix();
            var1.method_51448().translate(var7, var8);
            var1.method_51448().rotate((float)((Math.PI / 4) + var24 * Math.PI / 2.0));
            ConfigHelper1.fn1(
               var1, var22 - 0.5F, -var11 / 2.0F - 0.5F, var23 + 1.0F, var11 + 1.0F, (var11 + 1.0F) / 2.0F, UtilHelper3_2.fn2(-16777216, var5 * 0.45F)
            );
            ConfigHelper1.fn1(var1, var22, -var11 / 2.0F, var23, var11, var11 / 2.0F, var9);
            var1.method_51448().popMatrix();
            var24++;
            if (var3 == null) {
               break;
            }
         }
      }
   }
}
