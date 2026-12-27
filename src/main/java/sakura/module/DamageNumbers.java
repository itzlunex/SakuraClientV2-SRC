package sakura.module;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_310;
import net.minecraft.class_332;
import sakura.config.ConfigHelper1;
import sakura.core.Category;
import sakura.core.CoreHelper89;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper2;
import sakura.util.UtilHelper5;
import sakura.util.UtilHelper7;

public class DamageNumbers extends ModuleHelper7 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Style", "Pop", "Pop", "Float", "Bounce"));
   private final EventHelper2 field2 = this.fn1(new EventHelper2("Only My Hits", true));
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Show As Hearts", false));
   private final EventHelper2 field4 = this.fn1(new EventHelper2("Show Healing", false));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Background", false));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Scale", 1.0, 0.4, 2.5, 0.05, "x"));
   private final NumberSetting field7 = this.fn1(new NumberSetting("Duration", 1.1, 0.4, 3.0, 0.1, "s"));
   private final NumberSetting field8 = this.fn1(new NumberSetting("Big Hit From", 6.0, 1.0, 20.0, 0.5));
   private final NumberSetting field9 = this.fn1(new NumberSetting("Range", 24.0, 4.0, 64.0, 1.0));
   private final ColorSetting field10 = this.fn1(new ColorSetting("Color", -1, true));
   private final ColorSetting field11 = this.fn1(new ColorSetting("Big Hit Color", -42386, false));
   private final List<CoreHelper89> list1 = new ArrayList<>();
   private Map<Integer, Float> map1 = new HashMap<>();
   private final Random field12 = new Random();

   public DamageNumbers() {
      super("Damage Numbers", "Floating damage numbers above the target", Category.field1, SubCategory.field19);
   }

   @Override
   public void fn76() {
      this.list1.clear();
      this.map1.clear();
   }

   @Override
   public void fn75() {
      DamageNumbers var13 = null;
      DamageNumbers var14 = null;
      float var12 = 0.0F;
      Module[] var1 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var1 != null) {
         if (mcObj1.field_1687 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      if (var10000.field_1724 != null) {
         double var2 = this.field9.fn718();
         HashMap var4 = new HashMap();
         class_238 var5 = mcObj1.field_1724.method_5829().method_1014(var2);

         for (class_1309 var7 : mcObj1.field_1687.method_8390(class_1309.class, var5, var0 -> var0 != mcObj1.field_1724)) {
            float var8 = var7.method_6032() + var7.method_6067();
            var4.put(var7.method_5628(), var8);
            Float var9 = this.map1.get(var7.method_5628());
            if (var1 == null) {
               return;
            }

            label102: {
               Float var11 = var9;
               if (var1 != null) {
                  if (var9 == null) {
                     break label102;
                  }

                  var11 = var9;
               }

               float var10;
               label81: {
                  label103: {
                     var10 = var11 - var8;
                     float var15;
                     var12 = (var15 = var10 - 0.05F) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
                     label79:
                     if (var1 != null) {
                        if (var12 > 0) {
                           var13 = this;
                           if (var1 == null) {
                              break label81;
                           }

                           if (!this.field2.fn705()) {
                              break label103;
                           }

                           var12 = ((UtilHelper2.fn1(var7, 1500L)) ? 1.0F : 0.0F);
                           if (var1 == null) {
                              break label79;
                           }

                           if (var12 != 0) {
                              break label103;
                           }
                        }

                        float var16;
                        var12 = (var16 = var10 - -0.05F) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
                     }

                     if (var1 != null) {
                        if (var12 >= 0) {
                           break label102;
                        }

                        var12 = ((this.field4.fn705()) ? 1.0F : 0.0F);
                     }

                     if (var1 != null) {
                        if (var12 == 0) {
                           break label102;
                        }

                        var12 = ((var7.method_5805()) ? 1.0F : 0.0F);
                     }

                     label105: {
                        if (var1 != null) {
                           if (var12 == 0) {
                              break label102;
                           }

                           var14 = this;
                           if (var1 == null) {
                              break label105;
                           }

                           var12 = ((this.field2.fn705()) ? 1.0F : 0.0F);
                        }

                        if (var12 != 0 && !UtilHelper2.fn1(var7, 6000L)) {
                           break label102;
                        }

                        var14 = this;
                     }

                     var14.fn1(var7, -var10, true);
                     if (var1 != null) {
                        break label102;
                     }
                  }

                  var13 = this;
               }

               var13.fn1(var7, var10, false);
            }

            if (var1 == null) {
               break;
            }
         }

         this.map1 = var4;
      }
   }

   private void fn1(class_1309 var1, float var2, boolean var3) {
      CoreHelper89 var5 = new CoreHelper89();
      var5.doubleVal1 = var1.method_23317() + (this.field12.nextDouble() - 0.5) * var1.method_17681() * 0.8;
      var5.doubleVal2 = var1.method_23318() + var1.method_17682() * 0.8;
      Module[] var10000 = Category.fn120();
      var5.doubleVal3 = var1.method_23321() + (this.field12.nextDouble() - 0.5) * var1.method_17681() * 0.8;
      double var6 = this.field12.nextDouble() * Math.PI * 2.0;
      var5.floatVal1 = (float)Math.cos(var6) * 0.6F;
      var5.floatVal2 = (float)Math.sin(var6) * 0.6F;
      Module[] var4 = var10000;
      var5.floatVal3 = var2;
      var5.flag1 = var3;
      var5.floatVal5 = this.field12.nextFloat();
      this.list1.add(var5);

      while (this.list1.size() > 60) {
         this.list1.remove(0);
         if (var4 == null) {
            break;
         }
      }
   }

   private String fn1(float var1, boolean var2) {
      Module[] var3 = Category.fn120();
      int var10000 = ((this.field3.fn705()) ? 1 : 0);
      if (var3 != null) {
         if (var10000 != 0) {
            String var7 = null;
            label45: {
               float var5 = var1 / 2.0F;
               float var9;
               var10000 = (var9 = Math.abs(var5 - Math.round(var5)) - 0.05F) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
               if (var3 != null) {
                  if (var10000 >= 0) {
                     var7 = String.format(Locale.ROOT, "%.1f", var5);
                     break label45;
                  }

                  var10000 = Math.round(var5);
               }

               var7 = String.valueOf(var10000);
            }

            String var4 = var7 + " ♥";
            if (var3 != null) {
               return var2 ? "+" + var4 : var4;
            }
         }

         float var10;
         var10000 = (var10 = var1 - 10.0F) == 0.0F ? 0 : (var10 < 0.0F ? -1 : 1);
      }

      String var8 = null;
      label35: {
         label34:
         if (var3 != null) {
            if (var10000 < 0) {
               float var11;
               var10000 = (var11 = Math.abs(var1 - Math.round(var1)) - 0.05F) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
               if (var3 == null) {
                  break label34;
               }

               if (var10000 >= 0) {
                  var8 = String.format(Locale.ROOT, "%.1f", var1);
                  break label35;
               }
            }

            var10000 = Math.round(var1);
         }

         var8 = String.valueOf(var10000);
      }

      String var12 = var8;
      return var2 ? "+" + var12 : var12;
   }

   @Override
   public void fn1(class_332 var1, float var2) {
      float var26 = 0.0F;
      int var27 = 0;
      float var28 = 0.0F;
      float var31 = 0.0F;
      int var32 = 0;
      Module[] var10000 = Category.fn120();
      float var4 = UtilHelper1.fn18();
      Module[] var3 = var10000;
      float var5 = this.field7.fn718();
      Iterator var6 = this.list1.iterator();

      while (var6.hasNext()) {
         label137: {
            CoreHelper89 var7;
            float var8;
            label121: {
               var7 = (CoreHelper89)var6.next();
               var7.floatVal4 += var4;
               var8 = var7.floatVal4 / var5;
               if (var3 != null) {
                  if (!(var8 >= 1.0F)) {
                     break label121;
                  }

                  var6.remove();
               }

               if (var3 != null) {
                  break label137;
               }
            }

            double var9;
            double var11;
            double var13;
            float var15;
            var9 = var7.doubleVal1;
            var11 = var7.doubleVal2;
            var13 = var7.doubleVal3;
            var15 = 1.0F;
            String var16 = this.field1.fn724();
            byte var17 = -1;
            var27 = (byte)((byte)(var16.hashCode()));
            label104:
            if (var3 != null) {
               switch (var27) {
                  case 67973692:
                     var27 = (byte)((var16.equals("Float")) ? 1 : 0);
                     if (var3 == null) {
                        break label104;
                     }

                     if (var27 == 0) {
                        break;
                     }

                     var17 = 0;
                     if (var3 != null) {
                        break;
                     }
                  case 1995629224:
                     var27 = (byte)((var16.equals("Bounce")) ? 1 : 0);
                     if (var3 == null) {
                        break label104;
                     }

                     if (var27 != 0) {
                        var17 = 1;
                     }
               }

               var27 = var17;
            }

            switch (var27) {
               case 0:
                  var11 += UtilHelper5.fn7(var8) * 0.9;
                  if (var3 != null) {
                     break;
                  }
               case 1:
                  var9 += var7.floatVal1 * var8;
                  var13 += var7.floatVal2 * var8;
                  var11 += Math.sin(Math.min(1.0F, var8 * 1.3F) * Math.PI) * 0.7 - var8 * 0.3;
                  if (var3 != null) {
                     break;
                  }
               default:
                  var11 += UtilHelper5.fn7(var8) * 0.45;
                  var15 = 1.0F + 0.7F * (1.0F - UtilHelper5.fn7(Math.min(1.0F, var8 / 0.18F)));
            }

            float[] var25 = UtilHelper7.fn1(var9, var11, var13);
            if (var25 != null) {
               label92: {
                  label134: {
                     var26 = Math.max(0.45F, Math.min(1.5F, 7.0F / Math.max(0.5F, var25[2])));
                     var28 = ((var7.flag1) ? 1.0F : 0.0F);
                     if (var3 != null) {
                        if (var7.flag1) {
                           break label134;
                        }

                        float var34;
                        var28 = (var34 = var7.floatVal3 - this.field8.fn718()) == 0.0F ? 0 : (var34 < 0.0F ? -1 : 1);
                     }

                     if (var3 == null) {
                        break label92;
                     }

                     if (var28 >= 0) {
                        var28 = 1;
                        break label92;
                     }
                  }

                  var28 = 0;
               }

               int var18 = (int)(var28);
               float var29 = this.field6.fn718() * var26;
               float var10001 = var15;
               if (var3 != null) {
                  var29 *= var15;
                  var10001 = var18 != 0 ? 1.3F : 1.0F;
               }

               float var19;
               label80: {
                  var19 = var29 * var10001;
                  float var30 = var8;
                  var10001 = 0.6F;
                  if (var3 != null) {
                     if (!(var8 > 0.6F)) {
                        var31 = 1.0F;
                        break label80;
                     }

                     var30 = 1.0F;
                     var10001 = (var8 - 0.6F) / 0.4F;
                  }

                  var31 = var30 - var10001;
               }

               float var20;
               label74: {
                  var20 = var31;
                  var32 = ((var7.flag1) ? 1 : 0);
                  if (var3 != null) {
                     if (var7.flag1) {
                        var32 = -8519768;
                        break label74;
                     }

                     var32 = var18;
                  }

                  if (var3 != null) {
                     var32 = var32 != 0 ? this.field11.fn50(var7.floatVal5) : this.field10.fn50(var7.floatVal5);
                  }
               }

               int var21;
               String var22;
               float var23;
               label68: {
                  var21 = var32;
                  var22 = this.fn1(var7.floatVal3, var7.flag1);
                  var1.method_51448().pushMatrix();
                  var1.method_51448().translate(var25[0], var25[1]);
                  var1.method_51448().scale(var19, var19);
                  ConfigHelper1.fn48(var20);
                  var23 = 9.0F;
                  if (this.field5.fn705()) {
                     float var24 = ConfigHelper1.fn1(var22, var23, true) + 10.0F;
                     ConfigHelper1.fn1(var1, -var24 / 2.0F, -7.5F, var24, 15.0F, 5.0F, -1341124588);
                     if (var3 != null) {
                        break label68;
                     }
                  }

                  ConfigHelper1.fn3(var1, var22, 0.7F, 0.7F, var23, -1879048192, true);
               }

               ConfigHelper1.fn3(var1, var22, 0.0F, 0.0F, var23, var21, true);
               ConfigHelper1.fn619();
               var1.method_51448().popMatrix();
            }
         }

         if (var3 == null) {
            break;
         }
      }
   }
}
