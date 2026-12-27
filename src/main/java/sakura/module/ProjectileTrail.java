package sakura.module;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_1676;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import sakura.core.Category;
import sakura.core.CoreHelper65;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3_2;

public class ProjectileTrail extends ModuleHelper1 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Length", 0.6, 0.2, 2.0, 0.1, "s"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Width", 0.25, 0.05, 1.0, 0.05));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Max Trails", 30.0, 5.0, 60.0, 1.0));
   private final EventHelper2 field4 = this.fn1(new EventHelper2("Glow", true));
   private final ColorSetting field5 = this.fn1(new ColorSetting("Color", -4608513, true));
   private final Map<Integer, Deque<CoreHelper65>> map1 = new LinkedHashMap<>();

   public ProjectileTrail() {
      super("Projectile Trail", "Trails behind arrows and projectiles", Category.field1, SubCategory.field26);
   }

   @Override
   public void fn76() {
      this.map1.clear();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      int var42 = 0;
      int var45 = 0;
      Module[] var3 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var3 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      if (var10000.field_1687 != null) {
         double var4 = UtilHelper1.fn19();
         float var6 = this.field1.fn718();
         double var7 = mcObj1.field_1724.method_23317();
         double var9 = mcObj1.field_1724.method_23318();
         double var11 = mcObj1.field_1724.method_23321();
         double var13 = 96.0;
         List var15 = mcObj1.field_1687
            .method_8390(class_1676.class, new class_238(var7 - var13, var9 - var13, var11 - var13, var7 + var13, var9 + var13, var11 + var13), var0 -> {
               Module[] var1x = Category.fn120();
               boolean var10000x = var0.method_31481();
               if (var1x != null) {
                  var10000x = !var10000x;
               }

               return var10000x;
            });
         Iterator var16 = var15.iterator();

         label170:
         while (true) {
            int var38 = ((var16.hasNext()) ? 1 : 0);

            class_1676 var17 = null;
            Deque<CoreHelper65> var18;
            while (true) {
               if (var38 == 0) {
                  Iterator var10000_it = this.map1.entrySet().iterator();
                  if (var3 != null) {
                     var16 = var10000_it;

                     while (var16.hasNext()) {
                        label121: {
                           label183: {
                              Entry var19 = (Entry)var16.next();
                              class_1297 var20 = mcObj1.field_1687.method_8469((Integer)var19.getKey());
                              Deque var21 = (Deque)var19.getValue();
                              class_1297 var40 = var20;
                              if (var3 != null) {
                                 if (var20 == null) {
                                    break label183;
                                 }

                                 var40 = var20;
                              }

                              label184: {
                                 boolean var41 = var40.method_31481();
                                 if (var3 != null) {
                                    if (var41) {
                                       break label183;
                                    }

                                    var41 = var21.isEmpty();
                                 }

                                 while (true) {
                                    if (var41) {
                                       var42 = ((var21.isEmpty()) ? 1 : 0);
                                       break label184;
                                    }

                                    double var46;
                                    var42 = (var46 = var4 - ((CoreHelper65)var21.peekFirst()).doubleVal4 - var6) == 0.0 ? 0 : (var46 < 0.0 ? -1 : 1);
                                    if (var3 == null || var3 == null) {
                                       break label184;
                                    }

                                    if (var42 <= 0) {
                                       break;
                                    }

                                    var21.pollFirst();
                                    if (var3 == null) {
                                       break;
                                    }

                                    var41 = var21.isEmpty();
                                 }

                                 var42 = ((var21.isEmpty()) ? 1 : 0);
                              }

                              if (var3 != null) {
                                 if (var42 != 0) {
                                    var16.remove();
                                    if (var3 != null) {
                                       break label121;
                                    }
                                 }

                                 var42 = var21.size();
                              }

                              if (var42 < 2) {
                                 break label121;
                              }

                              ArrayList var22 = new ArrayList(var21);
                              int var23 = var22.size();
                              double[] var24 = new double[var23];
                              double[] var25 = new double[var23];
                              double[] var26 = new double[var23];
                              float[] var27 = new float[var23];
                              int[] var28 = new int[var23];
                              int var29 = this.field5.fn50((Integer)var19.getKey() % 8 * 0.2F);
                              int var30 = 0;

                              label91: {
                                 while (var30 < var23) {
                                    CoreHelper65 var31 = (CoreHelper65)var22.get(var30);
                                    var24[var30] = var31.doubleVal1;
                                    var25[var30] = var31.doubleVal2;
                                    var26[var30] = var31.doubleVal3;
                                    float var32 = (float)var30 / (var23 - 1);
                                    var27[var30] = this.field2.fn718() * (0.15F + 0.85F * var32);
                                    var28[var30] = UtilHelper3_2.fn2(var29, var32 * var32);
                                    var30++;
                                    if (var3 == null) {
                                       break label91;
                                    }

                                    if (var3 == null) {
                                       break;
                                    }
                                 }

                                 WorldFxRenderer.fn1(var24, var25, var26, var23, var27, var28, NetEnum2.field1);
                              }

                              label81: {
                                 if (var3 != null) {
                                    if (!this.field4.fn705()) {
                                       break label81;
                                    }
                                 }

                                 CoreHelper65 var37 = (CoreHelper65)var22.get(var23 - 1);
                                 WorldFxRenderer.fn2(
                                    NetEnum2.field1,
                                    var37.doubleVal1,
                                    var37.doubleVal2,
                                    var37.doubleVal3,
                                    this.field2.fn718() * 3.0F,
                                    0.0F,
                                    UtilHelper3_2.fn2(var29, 0.5F),
                                    true
                                 );
                              }

                              if (var3 != null) {
                                 break label121;
                              }
                           }

                           var16.remove();
                        }

                        if (var3 == null) {
                           break;
                        }
                     }

                     return;
                  }
               } else {
                  var17 = (class_1676)var16.next();
               }

               var18 = this.map1.get(var17.method_5628());
               if (var18 != null && var3 != null) {
                  break;
               }

               var38 = this.map1.size();
               if (var3 != null) {
                  if (var38 >= Math.max(1, this.field3.fn719())) {
                     continue label170;
                  }

                  double var47;
                  var38 = (var47 = var17.method_18798().method_1027() - 0.001) == 0.0 ? 0 : (var47 < 0.0 ? -1 : 1);
               }

               if (var3 != null) {
                  if (var38 < 0) {
                     continue label170;
                  }

                  var18 = new ArrayDeque<>();
                  this.map1.put(var17.method_5628(), var18);
                  break;
               }
            }

            label187: {
               class_243 var34 = var17.method_30950(var2);
               CoreHelper65 var35 = (CoreHelper65)var18.peekLast();
               CoreHelper65 var44 = var35;
               if (var3 != null) {
                  if (var35 != null) {
                     double var48;
                     var45 = (
                              var48 = (var34.field_1352 - var35.doubleVal1) * (var34.field_1352 - var35.doubleVal1)
                                 + (var34.field_1351 - var35.doubleVal2) * (var34.field_1351 - var35.doubleVal2)
                                 + (var34.field_1350 - var35.doubleVal3) * (var34.field_1350 - var35.doubleVal3)
                                 - 0.0025
                           )
                           == 0.0
                        ? 0
                        : (var48 < 0.0 ? -1 : 1);
                     if (var3 == null) {
                        break label187;
                     }

                     if (var45 <= 0) {
                        var45 = var18.size();
                        break label187;
                     }

                     var44 = new CoreHelper65();
                  } else {
                     var44 = new CoreHelper65();
                  }
               }

               CoreHelper65 var36 = var44;
               var36.doubleVal1 = var34.field_1352;
               var36.doubleVal2 = var34.field_1351;
               var36.doubleVal3 = var34.field_1350;
               var36.doubleVal4 = var4;
               var18.addLast(var36);
               var45 = var18.size();
            }

            while (var45 > 40) {
               var18.pollFirst();
               if (var3 == null) {
                  continue label170;
               }

               if (var3 == null) {
                  break;
               }

               var45 = var18.size();
            }

            if (var3 == null) {
               break;
            }
         }
      }
   }
}
