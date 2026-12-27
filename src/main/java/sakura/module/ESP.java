package sakura.module;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import sakura.core.Category;
import sakura.event.ColorSetting;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;

public final class ESP extends Module {
   private static ESP field1;
   private final EventHelper3 field2 = this.fn1(new EventHelper3("Mode", "Glow", "Glow", "Skeleton", "Box", "Highlight"));
   private final ColorSetting field3 = this.fn1(new ColorSetting("Color", -30769, false));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Thickness", 0.025, 0.005, 0.12, 0.005));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Fill Opacity", 0.25, 0.05, 1.0, 0.05));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Range", 96.0, 8.0, 256.0, 1.0));
   private static final int[][] arr1 = new int[][]{{0, 1, 3, 2}, {4, 6, 7, 5}, {0, 4, 5, 1}, {2, 3, 7, 6}, {0, 2, 6, 4}, {1, 5, 7, 3}};

   public ESP() {
      super("ESP", "Show other players through terrain.", Category.field1, SubCategory.field2);
      this.field5.fn1(() -> this.field2.fn98("Highlight"));
      this.field4.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field2.fn98("Glow");
         if (var1 != null) {
            var10000 = !var10000;
         }

         return var10000;
      });
   }

   @Override
   public void fn73() {
      field1 = this;
   }

   @Override
   public void fn76() {
      if (field1 == this) {
         field1 = null;
      }
   }

   @Override
   public String fn84() {
      return this.field2.fn724();
   }

   private boolean fn1(class_1657 var1) {
      Module[] var10000 = Category.fn120();
      double var3 = this.field6.fn718();
      Module[] var2 = var10000;
      net.minecraft.class_1297 var5 = mcObj1.field_1724;
      if (var2 != null) {
         if (mcObj1.field_1724 == null) {
            return false;
         }

         var5 = var1;
      }

      if (var2 != null) {
         if (var5 == mcObj1.field_1724) {
            return false;
         }

         var5 = var1;
      }

      int var6 = var5.method_7325() ? 1 : 0;
      if (var2 != null) {
         if (var6 != 0) {
            return false;
         }

         var6 = ((var1.method_5805()) ? 1 : 0);
      }

      if (var2 != null) {
         if (var6 == 0) {
            return false;
         }

         double var7;
         var6 = (var7 = var1.method_5858(mcObj1.field_1724) - var3 * var3) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
      }

      if (var2 == null) {
         return (var6 != 0);
      } else {
         return (var6 <= 0);
      }
   }

   public static int fn2(class_1657 var0) {
      Module[] var10000 = Category.fn120();
      ESP var2 = field1;
      Module[] var1 = var10000;
      ESP var3 = var2;
      if (var1 != null) {
         if (var2 == null) {
            return 0;
         }

         var3 = var2;
      }

      byte var4 = (byte)((var3.field2.fn98("Glow")) ? 1 : 0);
      if (var1 != null) {
         if (var4 == 0) {
            return 0;
         }

         var4 = (byte)((var2.fn1(var0)) ? 1 : 0);
      }

      if (var1 == null) {
         return var4;
      } else {
         return var4 != 0 ? var2.field3.fn50(0.0F) | 0xFF000000 : 0;
      }
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      Module[] var3 = Category.fn120();
      if (this.fn273() && mcObj1.field_1687 != null) {
         int var10000 = ((this.field2.fn98("Glow")) ? 1 : 0);
         if (var3 != null) {
            if (var10000 != 0) {
               return;
            }

            var10000 = this.field3.fn50(0.0F) | 0xFF000000;
         }

         int var4 = var10000;

         for (class_1657 var6 : mcObj1.field_1687.method_18456()) {
            if (this.fn1(var6)) {
               label31: {
                  class_243 var7 = var6.method_30950(var2);
                  ESP var8 = this;
                  if (var3 != null) {
                     if (this.field2.fn98("Skeleton")) {
                        this.fn1(var6, var7, var2, var4);
                        if (var3 != null) {
                           break label31;
                        }
                     }

                     var8 = this;
                  }

                  var8.fn1(var7, var6.method_17681() * 0.5, var6.method_17682(), var4);
               }

               if (var3 == null) {
                  break;
               }
            }
         }
      }
   }

   private void fn1(class_243 var1, double var2, double var4, int var6) {
      int var29 = 0;
      Module[] var10000 = Category.fn120();
      double var8 = var1.field_1352 - var2;
      double var10 = var1.field_1351;
      double var12 = var1.field_1350 - var2;
      int var14 = 0;
      Module[] var7 = var10000;

      label91:
      while (true) {
         int var28 = var14;

         label88:
         while (var28 < 8) {
            double var15 = var8 + (var14 & 1) * 2 * var2;
            double var17 = var10 + (var14 >> 1 & 1) * var4;
            double var19 = var12 + (var14 >> 2 & 1) * 2 * var2;
            var29 = 1;
            if (var7 == null) {
               break label91;
            }

            int var21 = 1;

            while (var21 <= 4) {
               var28 = var14 & var21;
               if (var7 == null) {
                  continue label88;
               }

               if (var7 != null) {
                  if (var28 == 0) {
                     WorldFxRenderer.fn1(
                        var15,
                        var17,
                        var19,
                        var15 + (var21 == 1 ? 2.0 * var2 : 0.0),
                        var17 + (var21 == 2 ? var4 : 0.0),
                        var19 + (var21 == 4 ? 2.0 * var2 : 0.0),
                        this.field4.fn718(),
                        var6
                     );
                  }

                  var28 = var21 * 2;
               }

               var21 = var28;
               if (var7 == null) {
                  break;
               }
            }

            var14++;
            if (var7 != null) {
               continue label91;
            }
            break;
         }

         var29 = ((this.field2.fn98("Highlight")) ? 1 : 0);
         break;
      }

      if (var7 != null) {
         if (var29 == 0) {
            return;
         }

         var29 = var6 & 16777215 | Math.round(this.field5.fn718() * 255.0F) << 24;
      }

      var14 = var29;
      int[][] var24 = arr1;
      int var16 = var24.length;
      int var25 = 0;

      while (var25 < var16) {
         int[] var18 = var24[var25];
         int[] var26 = var18;
         int var20 = var18.length;
         int var27 = 0;

         label60: {
            while (var27 < var20) {
               int var22 = var26[var27];
               WorldFxRenderer.fn2(var8 + (var22 & 1) * 2 * var2, var10 + (var22 >> 1 & 1) * var4, var12 + (var22 >> 2 & 1) * 2 * var2, var14);
               var27++;
               if (var7 == null) {
                  break label60;
               }

               if (var7 == null) {
                  break;
               }
            }

            var25++;
         }

         if (var7 == null) {
            break;
         }
      }
   }

   private void fn1(class_1657 var1, class_243 var2, float var3, int var4) {
      double var6 = Math.toRadians(var1.field_6283);
      double var8 = Math.cos(var6);
      double var10 = Math.sin(var6);
      Module[] var10000 = Category.fn120();
      double var12 = var2.field_1352;
      Module[] var5 = var10000;
      double var14 = var2.field_1351;
      double var16 = var2.field_1350;
      double var18 = var1.method_17682();
      double var20 = Math.cos(0.6662 * var1.field_42108.method_48572(var3)) * Math.min(1.0F, var1.field_42108.method_48570(var3)) * 0.38;
      double var22 = var1.method_5715() ? 0.18 : 0.0;
      float var24 = this.field4.fn718();
      double var25 = var12 - var10 * var22;
      double var27 = var16 + var8 * var22;
      WorldFxRenderer.fn1(var12, var14 + var18 * 0.46, var16, var25, var14 + var18 * 0.76, var27, var24, var4);
      WorldFxRenderer.fn1(var25, var14 + var18 * 0.76, var27, var25, var14 + var18 * 0.97, var27, var24, var4);

      for (int var32 : new int[]{-1, 1}) {
         double var33 = var25 + var32 * 0.23 * var8;
         double var35 = var27 + var32 * 0.23 * var10;
         double var37 = var12 + var32 * 0.11 * var8;
         double var39 = var16 + var32 * 0.11 * var10;
         WorldFxRenderer.fn1(var25, var14 + var18 * 0.76, var27, var33, var14 + var18 * 0.76, var35, var24, var4);
         WorldFxRenderer.fn1(
            var33,
            var14 + var18 * 0.76,
            var35,
            var33 + var10 * var20 * var32,
            var14 + var18 * 0.43 + Math.abs(var20) * 0.3,
            var35 - var8 * var20 * var32,
            var24,
            var4
         );
         WorldFxRenderer.fn1(var12, var14 + var18 * 0.46, var16, var37, var14 + var18 * 0.46, var39, var24, var4);
         WorldFxRenderer.fn1(
            var37,
            var14 + var18 * 0.46,
            var39,
            var37 - var10 * var20 * var32,
            var14 + 0.035 + Math.abs(var20) * 0.22,
            var39 + var8 * var20 * var32,
            var24,
            var4
         );
         if (var5 == null) {
            break;
         }
      }
   }
}
