package sakura.module;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_638;
import sakura.core.Category;
import sakura.core.CoreRecord3;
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

public class JumpCircles extends ModuleHelper22 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Style", "Neon", "Neon", "Double", "Ripple", "Soft", "Sparkle"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Size", 1.25, 0.3, 3.0, 0.05));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Thickness", 1.3, 0.3, 3.0, 0.1));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Lifetime", 1.2, 0.3, 3.0, 0.1, "s"));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Other Players", true));
   private final ColorSetting field6 = this.fn1(new ColorSetting("Color", -4608513, true));
   private final List<CoreRecord3> list1 = new ArrayList<>();
   private final Map<Integer, Boolean> map1 = new HashMap<>();

   public JumpCircles() {
      super("Jump Circles", "Neon circles on the ground when jumping", Category.field1, SubCategory.field27);
   }

   @Override
   public void fn76() {
      this.list1.clear();
      this.map1.clear();
   }

   @Override
   public void fn75() {
      boolean var7 = false;
      Module[] var1 = Category.fn120();
      class_638 var10000 = mcObj1.field_1687;
      if (var1 != null) {
         if (mcObj1.field_1687 == null) {
            return;
         }

         var10000 = mcObj1.field_1687;
      }

      for (class_1657 var3 : var10000.method_18456()) {
         if (var1 == null) {
            return;
         }

         label104: {
            label89: {
               class_1657 var6 = var3;
               if (var1 != null) {
                  if (var3 != mcObj1.field_1724) {
                     var7 = this.field5.fn705();
                     if (var1 != null) {
                        if (!(var7 )) {
                           break label104;
                        }

                        double var11;
                        var7 = (((var11 = var3.method_5858(mcObj1.field_1724) - 4096.0) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1)) != 0);
                     }

                     if (var1 == null) {
                        break label89;
                     }

                     if (((var7 ? 1 : 0)) > 0) {
                        break label104;
                     }
                  }

                  var6 = var3;
               }

               var7 = var6.method_24828();
            }

            int var4 = ((var7) ? 1 : 0);
            Boolean var5 = this.map1.put(var3.method_5628(), Boolean.valueOf(var4 != 0));
            Boolean var8 = var5;
            if (var1 != null) {
               if (var5 == null) {
                  break label104;
               }

               var8 = var5;
            }

            int var9 = ((((var8) ? 1 : 0)));
            if (var1 != null) {
               if (var9 == 0) {
                  break label104;
               }

               var9 = var4;
            }

            if (var1 != null) {
               if (var9 != 0) {
                  break label104;
               }

               double var12;
               var9 = (var12 = var3.method_18798().field_1351 - 0.1) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
            }

            if (var1 != null) {
               if (var9 <= 0) {
                  break label104;
               }

               var9 = ((var3.method_7325()) ? 1 : 0);
            }

            if (var1 != null && var9 == 0) {
               this.list1.add(new CoreRecord3(var3.method_23317(), var3.method_23318(), var3.method_23321(), UtilHelper1.fn19()));
            }
         }

         if (var1 == null) {
            break;
         }
      }

      Map var10 = this.map1;
      if (var1 != null) {
         if (this.map1.size() <= 256) {
            return;
         }

         var10 = this.map1;
      }

      var10.clear();
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      int var28 = 0;
      double var4 = UtilHelper1.fn19();
      Module[] var10000 = Category.fn120();
      float var6 = this.field4.fn718();
      float var7 = this.field3.fn718();
      Module[] var3 = var10000;
      Iterator var8 = this.list1.iterator();

      label134:
      while (true) {
         int var26 = ((var8.hasNext()) ? 1 : 0);

         label132:
         while (var26 != 0) {
            label152: {
               CoreRecord3 var9 = (CoreRecord3)var8.next();
               float var10 = (float)((var4 - var9.doubleVal4()) / var6);
               float var27 = var10;
               if (var3 != null) {
                  if (var10 >= 1.0F) {
                     var8.remove();
                     if (var3 != null) {
                        break label152;
                     }
                  }

                  var27 = UtilHelper5.fn7(var10);
               }

               float var11;
               float var12;
               float var13;
               int var14;
               double var15;
               var11 = var27;
               var12 = 1.0F - UtilHelper5.fn8(var10);
               var13 = this.field2.fn718() * (0.25F + 0.75F * var11);
               var14 = this.field6.fn50(var10 * 0.4F);
               var15 = var9.doubleVal2() + 0.03;
               String var17 = this.field1.fn724();
               byte var18 = -1;
               var28 = (byte)((byte)(var17.hashCode()));
               label105:
               if (var3 != null) {
                  switch (var28) {
                     case 2582602:
                        var28 = (byte)((var17.equals("Soft")) ? 1 : 0);
                        if (var3 == null) {
                           break label105;
                        }

                        if (var28 == 0) {
                           break;
                        }

                        var18 = 0;
                        if (var3 != null) {
                           break;
                        }
                     case 2052876273:
                        var28 = (byte)((var17.equals("Double")) ? 1 : 0);
                        if (var3 == null) {
                           break label105;
                        }

                        if (var28 == 0) {
                           break;
                        }

                        var18 = 1;
                        if (var3 != null) {
                           break;
                        }
                     case -1846959536:
                        var28 = (byte)((var17.equals("Ripple")) ? 1 : 0);
                        if (var3 == null) {
                           break label105;
                        }

                        if (var28 == 0) {
                           break;
                        }

                        var18 = 2;
                        if (var3 != null) {
                           break;
                        }
                     case -347056906:
                        var28 = (byte)((var17.equals("Sparkle")) ? 1 : 0);
                        if (var3 == null) {
                           break label105;
                        }

                        if (var28 != 0) {
                           var18 = 3;
                        }
                  }

                  var28 = var18;
               }

               switch (var28) {
                  case 0:
                     WorldFxRenderer.fn3(
                        NetEnum2.field10, var9.doubleVal1(), var15, var9.doubleVal3(), var13 * 2.6F, var10 * 3.0F, UtilHelper3_2.fn2(var14, var12), true
                     );
                     if (var3 != null) {
                        break label152;
                     }
                  case 1:
                     this.fn1(var9, var15, var13, var7, var14, var12);
                     float var19 = Math.max(0.0F, (var10 - 0.15F) / 0.85F);
                     float var29 = var19;
                     float var10001 = 0.0F;
                     if (var3 != null) {
                        if (!(var19 > 0.0F)) {
                           break label152;
                        }

                        var29 = this.field2.fn718();
                        var10001 = 0.15F + 0.55F * UtilHelper5.fn7(var19);
                     }

                     float var20 = var29 * var10001;
                     this.fn1(var9, var15 + 0.002, var20, var7 * 0.8F, this.field6.fn50(0.5F), 1.0F - UtilHelper5.fn8(var19));
                     if (var3 != null) {
                        break label152;
                     }
                  case 2:
                     int var23 = 0;

                     while (var23 < 3) {
                        float var21 = (var10 - var23 * 0.16F) / (1.0F - var23 * 0.16F);
                        if (var3 != null) {
                           float var32;
                           var26 = (var32 = var21 - 0.0F) == 0.0F ? 0 : (var32 < 0.0F ? -1 : 1);
                           if (var3 == null) {
                              continue label132;
                           }

                           label86:
                           if (var26 > 0) {
                              float var30 = var21;
                              float var31 = 1.0F;
                              if (var3 != null) {
                                 if (var21 >= 1.0F) {
                                    break label86;
                                 }

                                 var30 = this.field2.fn718() * (0.15F + 0.85F * UtilHelper5.fn7(var21));
                                 var31 = 1.0F - var23 * 0.12F;
                              }

                              float var22 = var30 * var31;
                              this.fn1(
                                 var9,
                                 var15 + var23 * 0.001,
                                 var22,
                                 var7 * (1.0F - var23 * 0.2F),
                                 this.field6.fn50(var10 * 0.4F + var23 * 0.2F),
                                 1.0F - UtilHelper5.fn8(var21)
                              );
                           }

                           var23++;
                        }

                        if (var3 == null) {
                           break;
                        }
                     }

                     if (var3 != null) {
                        break label152;
                     }
                  case 3:
                     this.fn1(var9, var15, var13, var7, var14, var12);
                     int var24 = 0;

                     while (var24 < 8) {
                        double var25 = var10 * 2.0F + var24 * Math.PI / 4.0;
                        WorldFxRenderer.fn2(
                           NetEnum2.field12,
                           var9.doubleVal1() + Math.cos(var25) * var13,
                           var15 + 0.1 + var11 * 0.25,
                           var9.doubleVal3() + Math.sin(var25) * var13,
                           0.28F * var12,
                           0.0F,
                           UtilHelper3_2.fn2(UtilHelper3_2.fn1(var14, -1, 0.4F), var12),
                           true
                        );
                        var24++;
                        if (var3 == null) {
                           break label152;
                        }

                        if (var3 == null) {
                           break;
                        }
                     }

                     if (var3 != null) {
                        break label152;
                     }
               }

               this.fn1(var9, var15, var13, var7, var14, var12);
            }

            if (var3 == null) {
               return;
            }
            continue label134;
         }

         return;
      }
   }

   private void fn1(CoreRecord3 var1, double var2, float var4, float var5, int var6, float var7) {
      WorldFxRenderer.fn1(var1.doubleVal1(), var2, var1.doubleVal3(), var4, 0.55F * var5, UtilHelper3_2.fn2(var6, var7 * 0.65F), NetEnum2.field1, 0.0F);
      WorldFxRenderer.fn1(
         var1.doubleVal1(),
         var2 + 0.001,
         var1.doubleVal3(),
         var4,
         0.2F * var5,
         UtilHelper3_2.fn2(UtilHelper3_2.fn1(var6, -1, 0.6F), var7),
         NetEnum2.field2,
         0.0F
      );
   }
}
