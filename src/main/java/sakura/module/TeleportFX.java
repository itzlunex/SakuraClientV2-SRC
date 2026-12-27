package sakura.module;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_310;
import sakura.core.Category;
import sakura.core.CoreRecord5;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3_2;
import sakura.util.UtilHelper5;

public class TeleportFX extends ModuleHelper62 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Style", "Swirl", "Swirl", "Beam", "Both"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Duration", 1.3, 0.4, 3.0, 0.1, "s"));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Size", 1.0, 0.4, 2.5, 0.05, "x"));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Min Distance", 4.5, 2.0, 30.0, 0.5, " b"));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Self", true));
   private final EventHelper2 field6 = this.fn1(new EventHelper2("Others", true));
   private final ColorSetting field7 = this.fn1(new ColorSetting("Color", -4608513, true));
   private final ColorSetting field8 = this.fn1(new ColorSetting("Second Color", -9447681, false));
   private final List<CoreRecord5> list1 = new ArrayList<>();
   private final Map<Integer, class_243> map1 = new HashMap<>();

   public TeleportFX() {
      super("Teleport FX", "Portal effects when teleporting with an ender pearl or command", Category.field1, SubCategory.field25);
   }

   @Override
   public void fn76() {
      this.list1.clear();
      this.map1.clear();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void fn75() {
      double var14 = 0.0;
      Module[] var1 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var1 != null) {
         if (mcObj1.field_1687 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      if (var10000.field_1724 != null) {
         HashMap var2 = new HashMap();
         double var3 = this.field4.fn718();
         Iterator var5 = mcObj1.field_1687.method_18456().iterator();

         while (true) {
            if (var5.hasNext()) {
               class_1657 var6 = (class_1657)var5.next();
               if (var1 == null) {
                  if (var1 == null) {
                     return;
                  }
                  break;
               }

               label108: {
                  int var7 = var6 == mcObj1.field_1724 ? 1 : 0;
                  int var12 = var7;
                  if (var1 != null) {
                     if (var7 != 0) {
                        var12 = ((this.field5.fn705()) ? 1 : 0);
                        if (var1 != null) {
                           if (var12 == 0) {
                              break label108;
                           }

                           var12 = var7;
                        }
                     } else {
                        var12 = var7;
                     }
                  }

                  label109: {
                     if (var1 != null) {
                        if (var12 != 0) {
                           break label109;
                        }

                        var12 = ((this.field6.fn705()) ? 1 : 0);
                     }

                     if (var1 != null) {
                        if (var12 == 0) {
                           break label108;
                        }

                        double var15;
                        var12 = (var15 = var6.method_5858(mcObj1.field_1724) - 9216.0) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
                     }

                     if (var12 > 0) {
                        break label108;
                     }
                  }

                  class_243 var8 = new class_243(var6.method_23317(), var6.method_23318(), var6.method_23321());
                  class_243 var9 = this.map1.get(var6.method_5628());
                  var2.put(var6.method_5628(), var8);
                  label63:
                  if (var9 != null) {
                     int var13 = ((var6.method_5765()) ? 1 : 0);
                     if (var1 != null) {
                        if (var13 != 0) {
                           break label63;
                        }

                        double var16;
                        var13 = (var16 = var9.method_1025(var8) - var3 * var3) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
                     }

                     label110: {
                        if (var1 != null) {
                           if (var13 <= 0) {
                              break label63;
                           }

                           var14 = var9.method_1025(var8);
                           if (var1 == null) {
                              break label110;
                           }

                           double var17;
                           var13 = (var17 = var14 - 262144.0) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
                        }

                        if (var13 >= 0) {
                           break label63;
                        }

                        var14 = UtilHelper1.fn19();
                     }

                     double var10 = var14;
                     this.list1.add(new CoreRecord5(var9.field_1352, var9.field_1351, var9.field_1350, var6.method_17682(), false, var10));
                     this.list1.add(new CoreRecord5(var8.field_1352, var8.field_1351, var8.field_1350, var6.method_17682(), true, var10 + 0.08));
                  }
               }

               if (var1 != null) {
                  continue;
               }
            }

            this.map1.clear();
            this.map1.putAll(var2);
            break;
         }

         while (this.list1.size() > 20) {
            this.list1.remove(0);
            if (var1 == null) {
               break;
            }
         }
      }
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      float var45 = 0.0F;
      boolean var42 = false;
      Module[] var10000 = Category.fn120();
      double var4 = UtilHelper1.fn19();
      float var6 = this.field2.fn718();
      float var7 = this.field3.fn718();
      Module[] var3 = var10000;
      boolean var38 = this.field1.fn98("Beam");
      if (var3 != null) {
         var38 = !var38;
      }

      boolean var8 = var38;
      boolean var39 = this.field1.fn98("Swirl");
      if (var3 != null) {
         var39 = !var39;
      }

      boolean var9 = var39;
      Iterator var10 = this.list1.iterator();

      label135:
      while (var10.hasNext()) {
         label140: {
            CoreRecord5 var11 = (CoreRecord5)var10.next();
            float var12 = (float)((var4 - var11.doubleVal4()) / var6);
            float var47;
            int var40 = (var47 = var12 - 0.0F) == 0.0F ? 0 : (var47 < 0.0F ? -1 : 1);
            if (var3 != null) {
               if (var40 < 0) {
                  break label140;
               }

               float var48;
               var40 = (var48 = var12 - 1.0F) == 0.0F ? 0 : (var48 < 0.0F ? -1 : 1);
            }

            if (var3 != null) {
               if (var40 >= 0) {
                  var10.remove();
                  if (var3 != null) {
                     break label140;
                  }
               }

               var40 = ((var11.flag1()) ? 1 : 0);
            }

            float var13 = var40 != 0 ? UtilHelper5.fn7(Math.min(1.0F, var12 * 2.5F)) : 1.0F - UtilHelper5.fn8(var12);
            float var14 = var11.flag1() ? 1.0F - var12 * var12 : 1.0F - var12;
            int var15 = this.field7.fn50(0.0F);
            int var16 = this.field8.fn50(0.5F);
            float var41 = (float)var4 * 5.0F;
            int var10001 = ((var11.flag1()) ? 1 : 0);

            label119: {
               label118:
               while (true) {
                  if (var3 != null) {
                     var10001 = var10001 != 0 ? -1 : 1;
                  }

                  float var17 = var41 * var10001;
                  var42 = var8;
                  if (var3 == null) {
                     break label119;
                  }

                  if (!var8) {
                     break;
                  }

                  WorldFxRenderer.fn3(
                     NetEnum2.field6,
                     var11.doubleVal1(),
                     var11.doubleVal2() + 0.04,
                     var11.doubleVal3(),
                     2.6F * var7 * (0.3F + 0.7F * var13),
                     var17,
                     UtilHelper3_2.fn2(var15, var14 * 0.9F),
                     true
                  );
                  WorldFxRenderer.fn3(
                     NetEnum2.field1,
                     var11.doubleVal1(),
                     var11.doubleVal2() + 0.03,
                     var11.doubleVal3(),
                     3.2F * var7 * var13,
                     0.0F,
                     UtilHelper3_2.fn2(var16, var14 * 0.5F),
                     true
                  );
                  int var18 = 0;

                  while (true) {
                     if (var18 < 4) {
                        float var19 = var18 / 3.0F;
                        double var20 = var11.doubleVal2() + 0.1 + var19 * var11.floatVal1() * 1.1;
                        float var22 = var7 * (0.9F - 0.35F * var19) * (0.25F + 0.75F * var13);
                        int var23 = UtilHelper3_2.fn1(var15, var16, var19);
                        WorldFxRenderer.fn1(
                           var11.doubleVal1(),
                           var20,
                           var11.doubleVal3(),
                           var22,
                           0.3F * var7,
                           UtilHelper3_2.fn2(var23, var14 * 0.55F),
                           NetEnum2.field1,
                           var17 + var18
                        );
                        WorldFxRenderer.fn1(
                           var11.doubleVal1(),
                           var20 + 0.001,
                           var11.doubleVal3(),
                           var22,
                           0.09F * var7,
                           UtilHelper3_2.fn2(UtilHelper3_2.fn1(var23, -1, 0.5F), var14),
                           NetEnum2.field2,
                           var17 + var18
                        );
                        var18++;
                        if (var3 == null) {
                           break;
                        }

                        if (var3 != null) {
                           continue;
                        }
                     }

                     var18 = 0;
                     break;
                  }

                  while (true) {
                     if (var18 >= 24) {
                        break label118;
                     }

                     float var31;
                     double var32;
                     label105: {
                        var31 = var18 / 24.0F;
                        var32 = var31 * Math.PI * 6.0 + var17 * 0.6;
                        var41 = var7;
                        float var44 = 1.3F;
                        if (var3 != null) {
                           var41 = var7 * 1.3F;
                           var10001 = ((var11.flag1()) ? 1 : 0);
                           if (var3 == null) {
                              break;
                           }

                           if (var10001 != 0) {
                              var45 = UtilHelper5.fn7(var12);
                              break label105;
                           }

                           var44 = 1.0F;
                        }

                        var45 = var44 - UtilHelper5.fn7(var12);
                     }

                     float var34 = var41 * var45 * (0.4F + 0.6F * var31);
                     double var36 = var11.doubleVal2() + var31 * var11.floatVal1() * 1.2;
                     WorldFxRenderer.fn2(
                        NetEnum2.field12,
                        var11.doubleVal1() + Math.cos(var32) * var34,
                        var36,
                        var11.doubleVal3() + Math.sin(var32) * var34,
                        0.16F * var7,
                        (float)var32,
                        UtilHelper3_2.fn2(UtilHelper3_2.fn1(var15, -1, 0.3F), var14 * 0.9F),
                        true
                     );
                     var18++;
                     if (var3 == null) {
                        break label118;
                     }
                  }
               }

               var42 = var9;
            }

            if (var42) {
               double var43 = 0.45;
               float var46 = var7;
               if (var3 != null) {
                  var43 = 0.45 * var7;
                  var46 = var11.flag1() ? 1.0F - var12 : var13;
               }

               double var30 = var43 * var46;
               double var33 = var11.doubleVal2() + 6.0F * var7;
               int var35 = 0;

               while (var35 < 2) {
                  double var37 = var35 * Math.PI / 2.0 + var4;
                  double var25 = Math.cos(var37) * var30;
                  double var27 = Math.sin(var37) * var30;
                  int var29 = UtilHelper3_2.fn2(var15, var14 * 0.9F);
                  WorldFxRenderer.fn1(
                     var11.doubleVal1() - var25,
                     var11.doubleVal2(),
                     var11.doubleVal3() - var27,
                     var29,
                     var11.doubleVal1() + var25,
                     var11.doubleVal2(),
                     var11.doubleVal3() + var27,
                     var29,
                     var11.doubleVal1() + var25,
                     var33,
                     var11.doubleVal3() + var27,
                     UtilHelper3_2.fn3(var16, 0),
                     var11.doubleVal1() - var25,
                     var33,
                     var11.doubleVal3() - var27,
                     UtilHelper3_2.fn3(var16, 0),
                     true
                  );
                  var35++;
                  if (var3 == null) {
                     continue label135;
                  }

                  if (var3 == null) {
                     break;
                  }
               }
            }
         }

         if (var3 == null) {
            break;
         }
      }
   }
}
