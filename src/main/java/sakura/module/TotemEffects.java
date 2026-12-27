package sakura.module;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_332;
import net.minecraft.class_746;
import sakura.config.ConfigHelper1;
import sakura.core.Category;
import sakura.core.CoreHelper104;
import sakura.core.CoreHelper93;
import sakura.core.ScoreboardHud;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.event.StringListSetting;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3_2;
import sakura.util.UtilHelper5;
import sakura.util.UtilHelper7;

public class TotemEffects extends ModuleHelper67 {
   public static TotemEffects field1;
   private final StringListSetting field2 = this.fn1(
      new StringListSetting("Effects", List.of("Rings", "Shockwave", "Burst", "Counter"), "Rings", "Shockwave", "Burst", "Counter")
   );
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Self", true));
   private final EventHelper2 field4 = this.fn1(new EventHelper2("Others", true));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Duration", 1.4, 0.5, 3.0, 0.1, "s"));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Scale", 1.0, 0.4, 2.0, 0.05, "x"));
   private final EventHelper2 field7 = this.fn1(new EventHelper2("Island Notify", true));
   private final ColorSetting field8 = this.fn1(new ColorSetting("Color", -11430, false));
   private final ColorSetting field9 = this.fn1(new ColorSetting("Second Color", -8519768, false));
   private final List<CoreHelper93> list1 = new ArrayList<>();
   private final List<CoreHelper104> list2 = new ArrayList<>();
   private final Map<UUID, Integer> map1 = new HashMap<>();
   private final Random field10 = new Random();

   public TotemEffects() {
      super("Totem Effects", "Totem activation effects and counter", Category.field1, SubCategory.field23);
      field1 = this;
   }

   @Override
   public void fn76() {
      this.list1.clear();
      this.list2.clear();
   }

   public static void fn8(class_1297 var0) {
      Module[] var1 = Category.fn120();
      TotemEffects var10000 = field1;
      if (var1 != null) {
         if (field1 == null) {
            return;
         }

         var10000 = field1;
      }

      if (var1 != null) {
         if (!var10000.fn273()) {
            return;
         }

         var10000 = field1;
      }

      var10000.fn9(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void fn9(class_1297 var1) {
      String var19 = null;
      class_1297 var18 = null;
      Module[] var2;
      int var3;
      int var10000;
      var2 = Category.fn120();
      var3 = var1 == mcObj1.field_1724 ? 1 : 0;
      var10000 = var3;
      label125:
      if (var2 != null) {
         if (var3 != 0) {
            var10000 = ((this.field3.fn705()) ? 1 : 0);
            if (var2 == null) {
               break label125;
            }

            if (var10000 == 0) {
               return;
            }
         }

         var10000 = var3;
      }

      label116:
      if (var2 != null) {
         if (var10000 == 0) {
            var10000 = ((this.field4.fn705()) ? 1 : 0);
            if (var2 == null) {
               break label116;
            }

            if (var10000 == 0) {
               return;
            }
         }

         var10000 = this.map1.merge(var1.method_5667(), 1, Integer::sum);
      }

      int var4;
      label107: {
         var4 = var10000;
         Map var16 = this.map1;
         if (var2 != null) {
            if (this.map1.size() <= 256) {
               break label107;
            }

            var16 = this.map1;
         }

         var16.clear();
      }

      CoreHelper93 var5 = new CoreHelper93();
      var5.mcObj1 = var1;
      var5.doubleVal1 = var1.method_23317();
      var5.doubleVal2 = var1.method_23318();
      var5.doubleVal3 = var1.method_23321();
      var5.floatVal1 = var1.method_17682();
      var5.intVal1 = var4;
      this.list1.add(var5);
      boolean var17 = this.field2.fn96("Burst");
      if (var2 != null) {
         if (var17) {
            int var6 = 0;

            label98:
            while (true) {
               if (var6 < 36) {
                  CoreHelper104 var7 = new CoreHelper104();
                  if (var2 != null) {
                     var7.field1 = var6 % 2 == 0 ? NetEnum2.field12 : NetEnum2.field3;
                     var7.doubleVal1 = var5.doubleVal1;
                     var7.doubleVal2 = var5.doubleVal2 + var5.floatVal1 * 0.55;
                     var7.doubleVal3 = var5.doubleVal3;
                     double var8 = this.field10.nextDouble() * Math.PI * 2.0;
                     double var10 = (this.field10.nextDouble() - 0.2) * Math.PI * 0.7;
                     double var12 = (3.0 + this.field10.nextDouble() * 3.0) * this.field6.fn718();
                     var7.doubleVal4 = Math.cos(var8) * Math.cos(var10) * var12;
                     var7.doubleVal5 = Math.sin(var10) * var12 + 2.0;
                     var7.doubleVal6 = Math.sin(var8) * Math.cos(var10) * var12;
                     var7.floatVal2 = 0.9F + this.field10.nextFloat() * 0.7F;
                     var7.floatVal3 = (0.16F + this.field10.nextFloat() * 0.18F) * this.field6.fn718();
                     var7.floatVal5 = (this.field10.nextFloat() - 0.5F) * 10.0F;
                     var7.floatVal6 = this.field10.nextFloat();
                     this.list2.add(var7);
                     var6++;
                     if (var2 != null) {
                        continue;
                     }
                  } else {
                     if (var2 == null) {
                        return;
                     }

                     if (var2 == null) {
                        break;
                     }
                  }
               }

               while (true) {
                  if (this.list2.size() <= Performance.fn118()) {
                     break label98;
                  }

                  this.list2.remove(0);
                  if (var2 == null) {
                     return;
                  }

                  if (var2 == null) {
                     break label98;
                  }
               }
            }
         }

         var17 = this.field7.fn705();
      }

      label74: {
         label133: {
            if (var2 != null) {
               if (!var17) {
                  return;
               }

               var18 = var1;
               if (var2 == null) {
                  break label133;
               }

               var17 = var1 instanceof class_1657;
            }

            if (var17) {
               class_1657 var15 = (class_1657)var1;
               var19 = Streamer.fn28(var15.method_5477().getString());
               break label74;
            }

            var18 = var1;
         }

         var19 = var18.method_5477().getString();
      }

      String var20;
      String var10001;
      label60: {
         String var14 = var19;
         var10001 = var3 != 0 ? "Your totem activated!" : var14;
         int var10002 = var4;
         if (var2 != null) {
            if (var4 <= 1) {
               var20 = "";
               break label60;
            }

            var10002 = var4;
         }

         var20 = " (" + var10002 + ")";
      }

      ScoreboardHud.fn1(SubCategory.field23, var10001, "Used a totem" + var20);
   }

   private int fn36(float var1) {
      float var2 = (float)(0.5 + 0.5 * Math.sin(var1 * Math.PI * 2.0));
      return UtilHelper3_2.fn1(this.field8.fn50(var1), this.field9.fn50(var1 + 0.5F), var2);
   }

   @Override
   public void fn75() {
      Module[] var1 = Category.fn120();
      class_746 var10000 = mcObj1.field_1724;
      if (var1 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1.field_1724;
      }

      if (var1 != null && var10000.method_29504()) {
         this.map1.remove(mcObj1.field_1724.method_5667());
      }
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      Iterator var23 = null;
      float var25 = 0.0F;
      Module[] var10000 = Category.fn120();
      float var4 = UtilHelper1.fn18();
      float var5 = this.field5.fn718();
      float var6 = this.field6.fn718();
      Iterator var7 = this.list1.iterator();
      Module[] var3 = var10000;

      while (true) {
         if (var7.hasNext()) {
            var23 = var7;
            if (var3 == null) {
               break;
            }

            label123: {
               CoreHelper93 var8;
               float var9;
               label112: {
                  var8 = (CoreHelper93)var7.next();
                  var8.floatVal2 += var4;
                  var9 = var8.floatVal2 / var5;
                  if (var3 != null) {
                     if (!(var9 >= 1.0F)) {
                        break label112;
                     }

                     var7.remove();
                  }

                  if (var3 != null) {
                     break label123;
                  }
               }

               label106: {
                  label124: {
                     class_1297 var24 = var8.mcObj1;
                     if (var3 != null) {
                        if (var8.mcObj1 == null) {
                           break label124;
                        }

                        var24 = var8.mcObj1;
                     }

                     var25 = ((var24.method_31481()) ? 1.0F : 0.0F);
                     if (var3 == null) {
                        break label106;
                     }

                     if (var25 == 0) {
                        var8.doubleVal1 = var8.mcObj1.method_30950(var2).field_1352;
                        var8.doubleVal2 = var8.mcObj1.method_30950(var2).field_1351;
                        var8.doubleVal3 = var8.mcObj1.method_30950(var2).field_1350;
                     }
                  }

                  var25 = ((this.field2.fn96("Rings")) ? 1.0F : 0.0F);
               }

               label96:
               if (var3 != null) {
                  if (var25 != 0) {
                     int var10 = 0;

                     while (var10 < 3) {
                        float var11 = Math.min(1.0F, Math.max(0.0F, var9 * 1.4F - var10 * 0.18F));
                        if (var3 != null) {
                           float var30;
                           var25 = (var30 = var11 - 0.0F) == 0.0F ? 0 : (var30 < 0.0F ? -1 : 1);
                           if (var3 == null) {
                              break label96;
                           }

                           label85:
                           if (var25 > 0) {
                              float var26 = var11;
                              float var10001 = 1.0F;
                              if (var3 != null) {
                                 if (var11 >= 1.0F) {
                                    break label85;
                                 }

                                 var26 = Math.min(1.0F, var11 / 0.15F);
                                 var10001 = 1.0F - var11;
                              }

                              float var12 = var26 * var10001;
                              double var13 = var8.doubleVal2 + 0.1 + UtilHelper5.fn7(var11) * var8.floatVal1 * 1.3;
                              float var15 = (0.45F + 0.35F * (float)Math.sin(var11 * Math.PI)) * var6;
                              int var16 = this.fn36(var10 * 0.33F + var9);
                              WorldFxRenderer.fn1(
                                 var8.doubleVal1, var13, var8.doubleVal3, var15, 0.4F * var6, UtilHelper3_2.fn2(var16, var12 * 0.6F), NetEnum2.field1, 0.0F
                              );
                              WorldFxRenderer.fn1(
                                 var8.doubleVal1,
                                 var13 + 0.001,
                                 var8.doubleVal3,
                                 var15,
                                 0.14F * var6,
                                 UtilHelper3_2.fn2(UtilHelper3_2.fn1(var16, -1, 0.5F), var12),
                                 NetEnum2.field2,
                                 0.0F
                              );
                           }

                           var10++;
                        }

                        if (var3 == null) {
                           break;
                        }
                     }
                  }

                  var25 = ((this.field2.fn96("Shockwave")) ? 1.0F : 0.0F);
               }

               label71:
               if (var25 != 0) {
                  float var19 = Math.min(1.0F, var9 * 1.8F);
                  float var27 = var19;
                  float var29 = 1.0F;
                  if (var3 != null) {
                     if (!(var19 < 1.0F)) {
                        break label71;
                     }

                     var27 = 1.0F;
                     var29 = var19;
                  }

                  float var21 = var27 - var29;
                  int var22 = this.fn36(0.2F);
                  WorldFxRenderer.fn1(
                     var8.doubleVal1,
                     var8.doubleVal2 + 0.03,
                     var8.doubleVal3,
                     (0.3F + UtilHelper5.fn7(var19) * 3.2F) * var6,
                     0.5F * var6,
                     UtilHelper3_2.fn2(var22, var21 * 0.7F),
                     NetEnum2.field1,
                     0.0F
                  );
                  WorldFxRenderer.fn3(
                     NetEnum2.field1,
                     var8.doubleVal1,
                     var8.doubleVal2 + 0.02,
                     var8.doubleVal3,
                     3.0F * var6,
                     0.0F,
                     UtilHelper3_2.fn2(var22, var21 * 0.35F),
                     true
                  );
               }
            }

            if (var3 != null) {
               continue;
            }
         }

         var23 = this.list2.iterator();
         break;
      }

      Iterator var17 = var23;

      while (var17.hasNext()) {
         label57: {
            CoreHelper104 var18 = (CoreHelper104)var17.next();
            int var28 = ((var18.fn1(var4, 3.5F, false)) ? 1 : 0);
            if (var3 != null) {
               if (var28 == 0) {
                  var17.remove();
                  if (var3 != null) {
                     break label57;
                  }
               }

               var28 = UtilHelper3_2.fn2(UtilHelper3_2.fn1(this.fn36(var18.floatVal6), -1, 0.25F), var18.fn345());
            }

            int var20 = var28;
            WorldFxRenderer.fn2(var18.field1, var18.doubleVal1, var18.doubleVal2, var18.doubleVal3, var18.floatVal3, var18.floatVal4, var20, true);
         }

         if (var3 == null) {
            break;
         }
      }
   }

   @Override
   public void fn1(class_332 var1, float var2) {
      float var15 = 0.0F;
      String var17 = null;
      Module[] var3 = Category.fn120();
      TotemEffects var10000 = this;
      if (var3 != null) {
         if (!this.field2.fn96("Counter")) {
            return;
         }

         var10000 = this;
      }

      for (CoreHelper93 var5 : var10000.list1) {
         label49: {
            CoreHelper93 var13 = var5;
            if (var3 != null) {
               if (var5.mcObj1 == mcObj1.field_1724 && mcObj1.field_1690.method_31044().method_31034()) {
                  break label49;
               }

               var13 = var5;
            }

            float var6 = var13.floatVal2 / this.field5.fn718();
            float[] var7 = UtilHelper7.fn1(var5.doubleVal1, var5.doubleVal2 + var5.floatVal1 + 0.5 + UtilHelper5.fn7(var6) * 0.4, var5.doubleVal3);
            if (var7 != null) {
               float var8;
               label41: {
                  var8 = Math.max(0.5F, Math.min(1.4F, 8.0F / Math.max(0.5F, var7[2])))
                     * (1.0F + 0.4F * (1.0F - UtilHelper5.fn7(Math.min(1.0F, var6 / 0.15F))));
                  float var14 = var6;
                  float var10001 = 0.65F;
                  if (var3 != null) {
                     if (!(var6 > 0.65F)) {
                        var15 = 1.0F;
                        break label41;
                     }

                     var14 = 1.0F;
                     var10001 = (var6 - 0.65F) / 0.35F;
                  }

                  var15 = var14 - var10001;
               }

               float var9;
               label35: {
                  var9 = var15;
                  int var16 = var5.intVal1;
                  if (var3 != null) {
                     if (var5.intVal1 <= 1) {
                        var17 = "";
                        break label35;
                     }

                     var16 = var5.intVal1;
                  }

                  var17 = " x" + var16;
               }

               String var10 = "TOTEM" + var17;
               var1.method_51448().pushMatrix();
               var1.method_51448().translate(var7[0], var7[1]);
               var1.method_51448().scale(var8, var8);
               ConfigHelper1.fn48(var9);
               float var11 = ConfigHelper1.fn1(var10, 8.0F, true) + 14.0F;
               int var12 = this.fn36(var6);
               ConfigHelper1.fn1(var1, -var11 / 2.0F, -7.5F, var11, 15.0F, 7.5F, -1072689132);
               ConfigHelper1.fn1(var1, -var11 / 2.0F, -7.5F, var11, 15.0F, 7.5F, 0.8F, UtilHelper3_2.fn3(var12, 160));
               ConfigHelper1.fn3(var1, var10, 0.0F, 0.0F, 8.0F, var12, true);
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
