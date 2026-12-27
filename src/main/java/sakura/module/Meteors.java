package sakura.module;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_243;
import net.minecraft.class_638;
import sakura.core.Category;
import sakura.core.CoreHelper68;
import sakura.event.ColorSetting;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3_2;

public class Meteors extends ModuleHelper63 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Count", 12.0, 2.0, 60.0, 1.0));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Speed", 1.0, 0.2, 3.0, 0.1));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Tail", 3.0, 0.5, 8.0, 0.5));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Size", 0.35, 0.1, 1.0, 0.05));
   private final EventHelper3 field5 = this.fn1(new EventHelper3("Visibility", "Night Only", "Always", "Night Only", "Day Only"));
   private final ColorSetting field6 = this.fn1(new ColorSetting("Color", -4608513, true));
   private final List<CoreHelper68> list1 = new ArrayList<>();
   private final Random field7 = new Random();

   public Meteors() {
      super("Meteors", "Meteors streaking across the sky", Category.field2, SubCategory.field25);
   }

   @Override
   public void fn76() {
      this.list1.clear();
   }

   private boolean fn81() {
      int var8 = 0;
      Module[] var10000 = Category.fn120();
      String var2 = this.field5.fn724();
      Module[] var1 = var10000;
      boolean var6 = var2.equalsIgnoreCase("Always");
      if (var1 != null) {
         label56:
         if (!var6) {
            class_638 var7 = mcObj1.field_1687;
            if (var1 != null) {
               if (mcObj1.field_1687 == null) {
                  break label56;
               }

               var7 = mcObj1.field_1687;
            }

            label46: {
               label63: {
                  long var3 = var7.method_8532() % 24000L;
                  long var10;
                  var8 = (var10 = var3 - 12600L) == 0L ? 0 : (var10 < 0L ? -1 : 1);
                  if (var1 != null) {
                     if (var8 < 0) {
                        break label63;
                     }

                     long var11;
                     var8 = (var11 = var3 - 23400L) == 0L ? 0 : (var11 < 0L ? -1 : 1);
                  }

                  if (var1 == null) {
                     break label46;
                  }

                  if (var8 <= 0) {
                     var8 = 1;
                     break label46;
                  }
               }

               var8 = 0;
            }

            int var5 = var8;
            int var9 = ((var2.equalsIgnoreCase("Night Only")) ? 1 : 0);
            if (var1 != null) {
               if (var9 != 0) {
                  return (var5 != 0);
               }

               var9 = var5;
            }

            if (var1 != null) {
               var9 = var9 == 0 ? 1 : 0;
            }

            return (var9 != 0);
         }

         var6 = true;
      }

      return var6;
   }

   private void fn1(CoreHelper68 var1, class_243 var2) {
      double var3 = this.field7.nextDouble() * Math.PI * 2.0;
      double var5 = 18.0 + this.field7.nextDouble() * 20.0;
      var1.doubleVal1 = var2.field_1352 + Math.cos(var3) * var5;
      var1.doubleVal3 = var2.field_1350 + Math.sin(var3) * var5;
      var1.doubleVal2 = var2.field_1351 + 14.0 + this.field7.nextDouble() * 14.0;
      double var7 = this.field7.nextDouble() * Math.PI * 2.0;
      double var9 = 2.0 + this.field7.nextDouble() * 2.5;
      var1.doubleVal4 = Math.cos(var7) * var9;
      var1.doubleVal6 = Math.sin(var7) * var9;
      var1.doubleVal5 = -(5.0 + this.field7.nextDouble() * 3.0);
      var1.floatVal1 = 0.0F;
      var1.floatVal2 = 2.5F + this.field7.nextFloat() * 2.0F;
      var1.floatVal3 = this.field7.nextFloat();
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      boolean var10000 = false;
      Meteors var21;
      label92: {
         label93: {
            Module[] var3 = Category.fn120();
            if (mcObj1.field_1724 != null) {
               var10000 = this.fn81();
               if (var3 == null) {
                  break label93;
               }

               if (var10000) {
                  class_243 var4 = mcObj1.field_1724.method_30950(var2);
                  int var5 = Math.min(this.field1.fn719(), 60);

                  label82: {
                     while (this.list1.size() < var5) {
                        CoreHelper68 var6 = new CoreHelper68();
                        this.fn1(var6, var4);
                        var6.floatVal1 = this.field7.nextFloat() * var6.floatVal2;
                        var6.doubleVal1 = var6.doubleVal1 + var6.doubleVal4 * var6.floatVal1 * 0.5;
                        var6.doubleVal2 = var6.doubleVal2 + var6.doubleVal5 * var6.floatVal1 * 0.5;
                        var6.doubleVal3 = var6.doubleVal3 + var6.doubleVal6 * var6.floatVal1 * 0.5;
                        this.list1.add(var6);
                        if (var3 == null) {
                           break label82;
                        }

                        if (var3 == null) {
                           break;
                        }
                     }

                     while (this.list1.size() > var5) {
                        this.list1.remove(this.list1.size() - 1);
                        if (var3 == null) {
                           return;
                        }

                        if (var3 == null) {
                           break;
                        }
                     }
                  }

                  float var19 = UtilHelper1.fn18();
                  double var7 = this.field2.fn724();
                  double var9 = 2500.0;

                  for (CoreHelper68 var12 : this.list1) {
                     var12.floatVal1 += var19;
                     var12.doubleVal1 = var12.doubleVal1 + var12.doubleVal4 * var7 * var19;
                     var12.doubleVal2 = var12.doubleVal2 + var12.doubleVal5 * var7 * var19;
                     var12.doubleVal3 = var12.doubleVal3 + var12.doubleVal6 * var7 * var19;
                     double var13 = var12.doubleVal1 - var4.field_1352;
                     double var15 = var12.doubleVal2 - var4.field_1351;
                     double var17 = var12.doubleVal3 - var4.field_1350;
                     if (var3 == null) {
                        return;
                     }

                     label63: {
                        label98: {
                           float var22;
                           int var20 = (var22 = var12.floatVal1 - var12.floatVal2) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
                           if (var3 != null) {
                              if (var20 >= 0) {
                                 break label98;
                              }

                              double var23;
                              var20 = (var23 = var15 - -8.0) == 0.0 ? 0 : (var23 < 0.0 ? -1 : 1);
                           }

                           if (var3 != null) {
                              if (var20 < 0) {
                                 break label98;
                              }

                              double var24;
                              var20 = (var24 = var13 * var13 + var15 * var15 + var17 * var17 - var9) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
                           }

                           if (var20 <= 0) {
                              this.fn1(var12);
                              if (var3 != null) {
                                 break label63;
                              }
                           }
                        }

                        this.fn1(var12, var4);
                     }

                     if (var3 == null) {
                        break;
                     }
                  }

                  if (var3 != null) {
                     return;
                  }
               }
            }

            var21 = this;
            if (var3 == null) {
               break label92;
            }

            var10000 = this.fn81();
         }

         if (var10000) {
            return;
         }

         var21 = this;
      }

      var21.list1.clear();
   }

   private void fn1(CoreHelper68 var1) {
      byte var3 = 7;
      double var4 = 0.09 * this.field3.fn718();
      double[] var6 = new double[var3];
      double[] var7 = new double[var3];
      double[] var8 = new double[var3];
      float[] var9 = new float[var3];
      int[] var10 = new int[var3];
      int var11 = this.field6.fn50(var1.floatVal3);
      Module[] var10000 = Category.fn120();
      int var12 = UtilHelper3_2.fn1(var11, -1, 0.65F);
      float var13 = this.field4.fn718();
      int var14 = 0;
      Module[] var2 = var10000;

      while (true) {
         if (var14 < var3) {
            int var15 = var3 - 1 - var14;
            var6[var14] = var1.doubleVal1 - var1.doubleVal4 * var15 * var4;
            var7[var14] = var1.doubleVal2 - var1.doubleVal5 * var15 * var4;
            var8[var14] = var1.doubleVal3 - var1.doubleVal6 * var15 * var4;
            float var16 = 1.0F - (float)var15 / var3;
            float var17 = (float)Math.pow(var16, 0.8);
            var9[var14] = var13 * 2.2F * (0.15F + 0.85F * var17);
            var10[var14] = UtilHelper3_2.fn2(var11, 0.75F * var16);
            var14++;
            if (var2 == null) {
               break;
            }

            if (var2 != null) {
               continue;
            }
         }

         WorldFxRenderer.fn1(var6, var7, var8, var3, var9, var10, NetEnum2.field1);
         WorldFxRenderer.fn2(NetEnum2.field1, var1.doubleVal1, var1.doubleVal2, var1.doubleVal3, var13 * 3.0F, 0.0F, UtilHelper3_2.fn2(var11, 0.6F), true);
         WorldFxRenderer.fn2(NetEnum2.field2, var1.doubleVal1, var1.doubleVal2, var1.doubleVal3, var13 * 1.1F, 0.0F, var12, true);
         break;
      }
   }
}
