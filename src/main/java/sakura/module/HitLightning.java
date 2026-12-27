package sakura.module;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_310;
import sakura.core.Category;
import sakura.core.CoreHelper104;
import sakura.core.CoreHelper79;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3_2;

public class HitLightning extends ModuleHelper23 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Source", "Hand", "Hand", "Sky", "Both"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Branches", 2.0, 0.0, 6.0, 1.0));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Jaggedness", 0.35, 0.05, 1.0, 0.05));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Width", 1.0, 0.3, 3.0, 0.05, "x"));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Duration", 0.3, 0.1, 1.2, 0.05, "s"));
   private final EventHelper2 field6 = this.fn1(new EventHelper2("Flicker", true));
   private final NumberSetting field7 = this.fn1(new NumberSetting("Chain Jumps", 2.0, 0.0, 5.0, 1.0));
   private final NumberSetting field8 = this.fn1(new NumberSetting("Chain Range", 5.0, 2.0, 10.0, 0.5, " b"));
   private final EventHelper2 field9 = this.fn1(new EventHelper2("Impact Sparks", true));
   private final ColorSetting field10 = this.fn1(new ColorSetting("Color", -7350017, false));
   private final List<CoreHelper79> list1 = new ArrayList<>();
   private final List<CoreHelper104> list2 = new ArrayList<>();
   private final List<double[]> list3 = new ArrayList<>();
   private final Random field11 = new Random();

   public HitLightning() {
      super("Hit Lightning", "Electric arcs and lightning on impact", Category.field1, SubCategory.field19);
      this.field8.fn1(() -> {
         Module[] var1 = Category.fn120();
         int var10000 = this.field7.fn719();
         if (var1 != null) {
            var10000 = var10000 > 0 ? 1 : 0;
         }

         return var10000 != 0;
      });
   }

   @Override
   public String fn84() {
      return this.field1.fn724();
   }

   @Override
   public void fn76() {
      this.list1.clear();
      this.list2.clear();
      this.list3.clear();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void fn3(class_1297 var1) {
      Module[] var2 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var2 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      if (var10000.field_1687 != null) {
         double var3 = UtilHelper1.fn19();
         int var14 = ((this.field1.fn98("Sky")) ? 1 : 0);
         if (var2 != null) {
            if (var14 == 0) {
               CoreHelper79 var5 = new CoreHelper79();
               var5.mcObj1 = mcObj1.field_1724;
               var5.mcObj2 = var1;
               var5.doubleVal1 = var3;
               var5.longVal1 = this.field11.nextLong();
               this.list1.add(var5);
            }

            var14 = ((this.field1.fn98("Hand")) ? 1 : 0);
         }

         if (var2 != null) {
            if (var14 == 0) {
               CoreHelper79 var12 = new CoreHelper79();
               var12.mcObj2 = var1;
               var12.flag1 = true;
               var12.doubleVal1 = var3;
               var12.longVal1 = this.field11.nextLong();
               var12.mcObj3 = new class_243(
                  var1.method_23317() + (this.field11.nextDouble() - 0.5) * 4.0,
                  var1.method_23318() + 16.0,
                  var1.method_23321() + (this.field11.nextDouble() - 0.5) * 4.0
               );
               this.list1.add(var12);
            }

            var14 = this.field7.fn719();
         }

         int var13 = var14;
         int var15 = var13;
         if (var2 != null) {
            if (var13 > 0) {
               double var6 = this.field8.fn724();
               List var8 = mcObj1.field_1687.method_8390(class_1309.class, var1.method_5829().method_1014(var6), var1x -> {
                  Module[] var2x = Category.fn120();
                  class_1309 var10000x = var1x;
                  if (var2x != null) {
                     if (var1x == var1) {
                        return false;
                     }

                     var10000x = var1x;
                  }

                  if (var2x != null) {
                     if (var10000x == mcObj1.field_1724) {
                        return false;
                     }

                     var10000x = var1x;
                  }

                  boolean var3x = var10000x.method_5805();
                  return var2x == null ? var3x : var3x;
               });
               var8.sort(Comparator.comparingDouble((class_1297 var1x) -> var1x.method_5858(var1)));
               class_1297 var9 = var1;
               int var10 = 0;

               while (var10 < Math.min(var13, var8.size())) {
                  CoreHelper79 var11 = new CoreHelper79();
                  var11.mcObj1 = var9;
                  var11.mcObj2 = (class_1297)var8.get(var10);
                  var11.doubleVal1 = var3;
                  var11.doubleVal2 = 0.06 * (var10 + 1);
                  var11.longVal1 = this.field11.nextLong();
                  this.list1.add(var11);
                  var9 = (class_1297)var8.get(var10);
                  var10++;
                  if (var2 == null) {
                     return;
                  }

                  if (var2 == null) {
                     break;
                  }
               }
            }

            var15 = this.list1.size();
         }

         while (var15 > 40) {
            this.list1.remove(0);
            if (var2 == null) {
               break;
            }

            var15 = this.list1.size();
         }
      }
   }

   private class_243 fn24(float var1) {
      class_243 var2 = mcObj1.field_1724.method_5836(var1);
      class_243 var3 = mcObj1.field_1724.method_5828(var1);
      double var4 = Math.toRadians(mcObj1.field_1724.method_5705(var1));
      double var6 = -Math.cos(var4);
      double var8 = -Math.sin(var4);
      return var2.method_1019(var3.method_1021(0.5)).method_1031(var6 * 0.3, -0.35, var8 * 0.3);
   }

   private static class_243 fn3(class_1297 var0, float var1) {
      class_243 var2 = var0.method_30950(var1);
      return var2.method_1031(0.0, var0.method_17682() * 0.55, 0.0);
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      class_243 var29 = null;
      boolean var30 = false;
      Iterator var24 = null;
      CoreHelper79 var27 = null;
      float var32 = 0.0F;
      Module[] var10000 = Category.fn120();
      double var4 = UtilHelper1.fn19();
      float var6 = this.field5.fn718();
      Module[] var3 = var10000;
      int var7 = this.field10.fn50(0.0F);
      Iterator var8 = this.list1.iterator();

      while (true) {
         if (var8.hasNext()) {
            var24 = var8;
            if (var3 == null) {
               break;
            }

            label147: {
               CoreHelper79 var9 = (CoreHelper79)var8.next();
               double var10 = var4 - var9.doubleVal1 - var9.doubleVal2;
               double var25 = var10;
               double var10001 = 0.0;
               if (var3 != null) {
                  if (var10 < 0.0) {
                     break label147;
                  }

                  var25 = var10;
                  var10001 = var6;
               }

               float var12;
               class_243 var13;
               class_243 var14;
               label148: {
                  label149: {
                     var12 = (float)(var25 / var10001);
                     float var34;
                     int var26 = (var34 = var12 - 1.0F) == 0.0F ? 0 : (var34 < 0.0F ? -1 : 1);
                     if (var3 != null) {
                        if (var26 >= 0) {
                           var8.remove();
                           if (var3 != null) {
                              break label147;
                           }
                        }

                        var27 = var9;
                        if (var3 == null) {
                           break label149;
                        }

                        var26 = ((var9.flag1) ? 1 : 0);
                     }

                     if (var26 != 0) {
                        var13 = var9.mcObj3;
                        var14 = var9.mcObj2.method_30950(var2).method_1031(0.0, var9.mcObj2.method_17682(), 0.0);
                        if (var3 != null) {
                           break label148;
                        }
                     }

                     var27 = var9;
                  }

                  label123: {
                     class_1297 var28 = var27.mcObj1;
                     if (var3 != null) {
                        if (var27.mcObj1 == mcObj1.field_1724) {
                           var29 = this.fn24(var2);
                           break label123;
                        }

                        var28 = var9.mcObj1;
                     }

                     var29 = fn3(var28, var2);
                  }

                  var13 = var29;
                  var14 = fn3(var9.mcObj2, var2);
               }

               var30 = var9.flag2;
               label117:
               if (var3 != null) {
                  if (!var9.flag2) {
                     var9.flag2 = true;
                     var30 = this.field9.fn705();
                     if (var3 == null) {
                        break label117;
                     }

                     if (var30) {
                        this.fn2(var14);
                        class_243 var15 = var9.mcObj2.method_30950(var2);
                        this.list3.add(new double[]{var15.field_1352, var15.field_1351, var15.field_1350, var4});
                     }
                  }

                  var30 = this.field6.fn705();
               }

               long var23 = var30 ? var9.longVal1 + (long)(var4 * 20.0) : var9.longVal1;
               float var31 = 1.0F;
               float var33 = var12;
               if (var3 != null) {
                  var31 = 1.0F - var12;
                  var33 = this.field6.fn705() ? 0.65F + 0.35F * new Random(var23).nextFloat() : 1.0F;
               }

               float var17 = var31 * var33;
               this.fn1(var13, var14, var23, var17, var7, var9.flag1 ? 1.6F : 1.0F);
            }

            if (var3 != null) {
               continue;
            }
         }

         var24 = this.list3.iterator();
         break;
      }

      Iterator var18 = var24;

      while (true) {
         if (var18.hasNext()) {
            label96: {
               double[] var19 = (double[])var18.next();
               float var11 = (float)((var4 - var19[3]) / 0.6);
               if (var3 != null) {
                  var32 = var11;
                  if (var3 == null) {
                     break;
                  }

                  if (var11 >= 1.0F) {
                     var18.remove();
                     if (var3 != null) {
                        break label96;
                     }
                  }

                  WorldFxRenderer.fn1(
                     var19[0], var19[1] + 0.04, var19[2], 0.3F + var11 * 1.6F, 0.3F, UtilHelper3_2.fn2(var7, (1.0F - var11) * 0.8F), NetEnum2.field1, 0.0F
                  );
               }

               WorldFxRenderer.fn3(NetEnum2.field1, var19[0], var19[1] + 0.03, var19[2], 1.8F, 0.0F, UtilHelper3_2.fn2(var7, (1.0F - var11) * 0.5F), true);
            }

            if (var3 != null) {
               continue;
            }
         }

         var32 = UtilHelper1.fn18();
         break;
      }

      float var20 = var32;
      Iterator var21 = this.list2.iterator();

      while (var21.hasNext()) {
         label81: {
            CoreHelper104 var22;
            label80: {
               var22 = (CoreHelper104)var21.next();
               if (var3 != null) {
                  if (var22.fn1(var20, 6.0F, true)) {
                     break label80;
                  }

                  var21.remove();
               }

               if (var3 != null) {
                  break label81;
               }
            }

            WorldFxRenderer.fn2(
               NetEnum2.field12,
               var22.doubleVal1,
               var22.doubleVal2,
               var22.doubleVal3,
               var22.floatVal3,
               var22.floatVal4,
               UtilHelper3_2.fn2(UtilHelper3_2.fn1(var7, -1, 0.5F), var22.fn345()),
               true
            );
         }

         if (var3 == null) {
            break;
         }
      }
   }

   private void fn2(class_243 var1) {
      Module[] var10000 = Category.fn120();
      int var3 = 0;
      Module[] var2 = var10000;

      while (var3 < 14) {
         CoreHelper104 var4 = new CoreHelper104();
         var4.doubleVal1 = var1.field_1352;
         var4.doubleVal2 = var1.field_1351;
         var4.doubleVal3 = var1.field_1350;
         double var5 = this.field11.nextDouble() * Math.PI * 2.0;
         double var7 = (this.field11.nextDouble() - 0.3) * Math.PI * 0.8;
         double var9 = 3.0 + this.field11.nextDouble() * 4.0;
         var4.doubleVal4 = Math.cos(var5) * Math.cos(var7) * var9;
         var4.doubleVal5 = Math.sin(var7) * var9 + 1.5;
         var4.doubleVal6 = Math.sin(var5) * Math.cos(var7) * var9;
         var4.floatVal2 = 0.3F + this.field11.nextFloat() * 0.4F;
         var4.floatVal3 = 0.12F + this.field11.nextFloat() * 0.1F;
         var4.floatVal5 = (this.field11.nextFloat() - 0.5F) * 12.0F;
         this.list2.add(var4);
         var3++;
         if (var2 == null) {
            return;
         }

         if (var2 == null) {
            break;
         }
      }

      while (this.list2.size() > 300) {
         this.list2.remove(0);
         if (var2 == null) {
            return;
         }
      }
   }

   private void fn1(class_243 var1, class_243 var2, long var3, float var5, int var6, float var7) {
      Random var9 = new Random(var3);
      List var10 = fn1(var1, var2, var9, this.field3.fn724());
      Module[] var10000 = Category.fn120();
      this.fn1(var10, var5, var6, var7);
      int var11 = this.field2.fn719();
      int var12 = 0;
      Module[] var8 = var10000;

      while (var12 < var11) {
         int var13 = 2 + var9.nextInt(Math.max(1, var10.size() - 5));
         class_243 var14 = (class_243)var10.get(var13);
         class_243 var15 = var2.method_1020(var1);
         double var16 = var15.method_1033() * (0.2 + var9.nextDouble() * 0.25);
         class_243 var18 = new class_243(var9.nextDouble() - 0.5, var9.nextDouble() - 0.5, var9.nextDouble() - 0.5).method_1029();
         class_243 var19 = var14.method_1019(var15.method_1029().method_1021(var16 * 0.6).method_1019(var18.method_1021(var16)));
         this.fn1(fn1(var14, var19, var9, this.field3.fn724() * 1.2), var5 * 0.7F, var6, var7 * 0.55F);
         var12++;
         if (var8 == null) {
            break;
         }
      }
   }

   private static List<class_243> fn1(class_243 var0, class_243 var1, Random var2, double var3) {
      byte var6 = 17;
      Module[] var10000 = Category.fn120();
      class_243[] var7 = new class_243[var6];
      var7[0] = var0;
      var7[var6 - 1] = var1;
      double var8 = var0.method_1022(var1);
      Module[] var5 = var10000;
      int var10 = var6 - 1;

      while (var10 > 1) {
         double var11 = var8 * var3 * 0.5 * var10 / (var6 - 1);
         int var13 = var10 / 2;

         while (true) {
            if (var13 < var6 - 1) {
               class_243 var14 = var7[var13 - var10 / 2].method_1019(var7[var13 + var10 / 2]).method_1021(0.5);
               var7[var13] = var14.method_1031(
                  (var2.nextDouble() - 0.5) * var11 * 2.0, (var2.nextDouble() - 0.5) * var11 * 2.0, (var2.nextDouble() - 0.5) * var11 * 2.0
               );
               var13 += var10;
               if (var5 == null) {
                  break;
               }

               if (var5 != null) {
                  continue;
               }
            }

            var10 /= 2;
            break;
         }

         if (var5 == null) {
            break;
         }
      }

      return List.of(var7);
   }

   private void fn1(List<class_243> var1, float var2, int var3, float var4) {
      int var6 = var1.size();
      Module[] var10000 = Category.fn120();
      double[] var7 = new double[var6];
      double[] var8 = new double[var6];
      double[] var9 = new double[var6];
      float[] var10 = new float[var6];
      float[] var11 = new float[var6];
      int[] var12 = new int[var6];
      int[] var13 = new int[var6];
      Module[] var5 = var10000;
      float var14 = this.field4.fn718() * var4;
      int var15 = 0;

      while (true) {
         if (var15 < var6) {
            class_243 var16 = (class_243)var1.get(var15);
            var7[var15] = var16.field_1352;
            var8[var15] = var16.field_1351;
            var9[var15] = var16.field_1350;
            var10[var15] = 0.35F * var14;
            var11[var15] = 0.07F * var14;
            var12[var15] = UtilHelper3_2.fn2(var3, var2 * 0.6F);
            var13[var15] = UtilHelper3_2.fn2(UtilHelper3_2.fn1(var3, -1, 0.8F), var2);
            var15++;
            if (var5 == null) {
               break;
            }

            if (var5 != null) {
               continue;
            }
         }

         WorldFxRenderer.fn1(var7, var8, var9, var6, var10, var12, NetEnum2.field1);
         WorldFxRenderer.fn1(var7, var8, var9, var6, var11, var13, NetEnum2.field2);
         break;
      }
   }
}
