package sakura.module;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1538;
import net.minecraft.class_1657;
import sakura.core.Category;
import sakura.core.CoreHelper104;
import sakura.core.CoreHelper54;
import sakura.core.CoreHelper86;
import sakura.core.CoreRecord7;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.event.StringListSetting;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper2;
import sakura.util.UtilHelper3_2;
import sakura.util.UtilHelper5;

public class KillEffects extends ModuleHelper55 {
   private final StringListSetting field1 = this.fn1(
      new StringListSetting("Effects", List.of("Beam", "Souls", "Burst", "Rings", "Fireworks", "Lightning"), "Beam", "Souls", "Burst")
   );
   private final NumberSetting field2 = this.fn1(new NumberSetting("Duration", 1.6, 0.5, 4.0, 0.1, "s"));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Beam Width", 0.45, 0.1, 1.5, 0.05));
   private final EventHelper2 field4 = this.fn1(new EventHelper2("Players Only", false));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Souls", 4.0, 0.0, 8.0, 1.0));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Burst Count", 28.0, 0.0, 60.0, 2.0));
   private final NumberSetting field7 = this.fn1(new NumberSetting("Max Distance", 64.0, 16.0, 128.0, 4.0));
   private final ColorSetting field8 = this.fn1(new ColorSetting("Color", -4608513, true));
   private final List<CoreHelper54> list1 = new ArrayList<>();
   private final List<CoreHelper104> list2 = new ArrayList<>();
   private final List<CoreHelper86> list3 = new ArrayList<>();
   private final Random field9 = new Random();

   public KillEffects() {
      super("Kill Effects", "Visual effects when a target is defeated", Category.field1, SubCategory.field20);
      UtilHelper2.fn1(this::fn5);
   }

   private void fn5(class_1309 var1) {
      Module[] var2 = Category.fn120();
      boolean var10000 = this.fn273();
      if (var2 != null) {
         if (!var10000) {
            return;
         }

         var10000 = this.field4.fn705();
      }

      label107: {
         if (var2 != null) {
            if (!var10000) {
               break label107;
            }

            var10000 = var1 instanceof class_1657;
         }

         if (!var10000) {
            return;
         }
      }

      label99: {
         net.minecraft.class_1297 var17 = mcObj1.field_1724;
         if (var2 != null) {
            if (mcObj1.field_1724 == null) {
               break label99;
            }

            var17 = var1;
         }

         if (var17.method_5858(mcObj1.field_1724) > this.field7.fn718() * this.field7.fn718()) {
            return;
         }
      }

      CoreHelper54 var3 = new CoreHelper54();
      var3.doubleVal1 = var1.method_23317();
      var3.doubleVal2 = var1.method_23318();
      var3.doubleVal3 = var1.method_23321();
      var3.floatVal1 = var1.method_17682();
      var10000 = this.field1.fn96("Souls");
      if (var2 != null) {
         label89: {
            if (var10000) {
               int var4 = 0;

               while (var4 < this.field5.fn719()) {
                  var3.list1
                     .add(
                        new CoreRecord7(
                           (this.field9.nextDouble() - 0.5) * 0.9, (this.field9.nextDouble() - 0.5) * 0.9, var4 * 0.12F, this.field9.nextFloat() * 6.0F
                        )
                     );
                  var4++;
                  if (var2 == null) {
                     break label89;
                  }

                  if (var2 == null) {
                     break;
                  }
               }
            }

            this.list1.add(var3);
         }

         var10000 = this.field1.fn96("Burst");
      }

      label75: {
         label118: {
            if (var2 != null) {
               if (var10000) {
                  int var12 = 0;

                  while (var12 < this.field6.fn719()) {
                     CoreHelper104 var5 = new CoreHelper104();
                     if (var2 == null) {
                        break label118;
                     }

                     var5.field1 = var12 % 3 == 0 ? NetEnum2.field3 : NetEnum2.field12;
                     var5.doubleVal1 = var3.doubleVal1;
                     var5.doubleVal2 = var3.doubleVal2 + var3.floatVal1 * 0.5;
                     var5.doubleVal3 = var3.doubleVal3;
                     double var6 = this.field9.nextDouble() * Math.PI * 2.0;
                     double var8 = (this.field9.nextDouble() - 0.3) * Math.PI * 0.6;
                     double var10 = 2.5 + this.field9.nextDouble() * 3.5;
                     var5.doubleVal4 = Math.cos(var6) * Math.cos(var8) * var10;
                     var5.doubleVal5 = Math.sin(var8) * var10 + 1.5;
                     var5.doubleVal6 = Math.sin(var6) * Math.cos(var8) * var10;
                     var5.floatVal2 = 0.8F + this.field9.nextFloat() * 0.7F;
                     var5.floatVal3 = 0.18F + this.field9.nextFloat() * 0.2F;
                     var5.floatVal5 = (this.field9.nextFloat() - 0.5F) * 10.0F;
                     var5.floatVal6 = this.field9.nextFloat();
                     this.list2.add(var5);
                     var12++;
                     if (var2 == null) {
                        break;
                     }
                  }
               }

               var10000 = this.field1.fn96("Fireworks");
            }

            if (var2 == null) {
               break label75;
            }

            if (var10000) {
               int var13 = 0;

               while (var13 < 3) {
                  CoreHelper86 var15 = new CoreHelper86();
                  var15.doubleVal1 = var3.doubleVal1;
                  var15.doubleVal2 = var3.doubleVal2 + var3.floatVal1 * 0.5;
                  var15.doubleVal3 = var3.doubleVal3;
                  double var16 = this.field9.nextDouble() * Math.PI * 2.0;
                  var15.doubleVal4 = Math.cos(var16) * 1.2;
                  var15.doubleVal5 = Math.sin(var16) * 1.2;
                  var15.floatVal2 = 0.45F + var13 * 0.18F + this.field9.nextFloat() * 0.1F;
                  var15.floatVal3 = var13 * 0.33F;
                  this.list3.add(var15);
                  var13++;
                  if (var2 == null) {
                     return;
                  }

                  if (var2 == null) {
                     break;
                  }
               }
            }
         }

         var10000 = this.field1.fn96("Lightning");
      }

      if (var10000 && mcObj1.field_1687 != null) {
         class_1538 var14 = new class_1538(class_1299.field_6112, mcObj1.field_1687);
         var14.method_29498(true);
         var14.method_24203(var3.doubleVal1, var3.doubleVal2, var3.doubleVal3);
         mcObj1.field_1687.method_53875(var14);
      }
   }

   @Override
   public void fn76() {
      this.list1.clear();
      this.list2.clear();
      this.list3.clear();
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      Iterator var17 = null;
      float var4 = UtilHelper1.fn18();
      Module[] var10000 = Category.fn120();
      float var5 = this.field2.fn718();
      Iterator var6 = this.list1.iterator();
      Module[] var3 = var10000;

      label106:
      while (true) {
         if (var6.hasNext()) {
            var17 = var6;
            if (var3 == null) {
               break;
            }

            label111: {
               CoreHelper54 var7 = (CoreHelper54)var6.next();
               var7.floatVal2 += var4;
               float var8 = var7.floatVal2 / var5;
               float var22;
               int var18 = (var22 = var8 - 1.0F) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
               if (var3 != null) {
                  if (var18 >= 0) {
                     var6.remove();
                     if (var3 != null) {
                        break label111;
                     }
                  }

                  var18 = ((this.field1.fn96("Beam")) ? 1 : 0);
               }

               label99: {
                  label112: {
                     if (var3 != null) {
                        if (var18 != 0) {
                           this.fn1(var7, var8);
                        }

                        if (var3 == null) {
                           break label112;
                        }

                        var18 = ((this.field1.fn96("Rings")) ? 1 : 0);
                     }

                     if (var18 == 0) {
                        break label99;
                     }
                  }

                  this.fn2(var7, var8);
               }

               for (CoreRecord7 var10 : var7.list1) {
                  this.fn1(var7, var10, var8);
                  if (var3 == null) {
                     continue label106;
                  }

                  if (var3 == null) {
                     break;
                  }
               }
            }

            if (var3 != null) {
               continue;
            }
         }

         var17 = this.list3.iterator();
         break;
      }

      Iterator var11 = var17;

      while (true) {
         if (var11.hasNext()) {
            CoreHelper86 var12 = (CoreHelper86)var11.next();
            var12.floatVal1 += var4;
            var12.doubleVal1 = var12.doubleVal1 + var12.doubleVal4 * var4;
            var12.doubleVal3 = var12.doubleVal3 + var12.doubleVal5 * var4;
            var12.doubleVal2 = var12.doubleVal2 + (11.0F - var12.floatVal1 * 6.0F) * var4;
            if (var3 == null) {
               break;
            }

            label67: {
               int var14 = this.field8.fn50(var12.floatVal3);
               if (var3 != null) {
                  if (var12.floatVal1 >= var12.floatVal2) {
                     this.fn1(var12);
                     var11.remove();
                     if (var3 != null) {
                        break label67;
                     }
                  }

                  WorldFxRenderer.fn2(NetEnum2.field1, var12.doubleVal1, var12.doubleVal2, var12.doubleVal3, 0.7F, 0.0F, UtilHelper3_2.fn2(var14, 0.6F), true);
               }

               WorldFxRenderer.fn2(NetEnum2.field2, var12.doubleVal1, var12.doubleVal2, var12.doubleVal3, 0.22F, 0.0F, UtilHelper3_2.fn1(var14, -1, 0.6F), true);
            }

            if (var3 != null) {
               continue;
            }
         }
         break;
      }

      Iterator var13 = this.list2.iterator();

      while (var13.hasNext()) {
         label53: {
            CoreHelper104 var15 = (CoreHelper104)var13.next();
            int var21 = ((var15.fn1(var4, 4.0F, false)) ? 1 : 0);
            if (var3 != null) {
               if (var21 == 0) {
                  var13.remove();
                  if (var3 != null) {
                     break label53;
                  }
               }

               var21 = UtilHelper3_2.fn2(UtilHelper3_2.fn1(this.field8.fn50(var15.floatVal6), -1, 0.3F), var15.fn345());
            }

            int var16 = var21;
            WorldFxRenderer.fn2(var15.field1, var15.doubleVal1, var15.doubleVal2, var15.doubleVal3, var15.floatVal3, var15.floatVal4, var16, true);
         }

         if (var3 == null) {
            break;
         }
      }
   }

   private void fn1(CoreHelper54 var1, float var2) {
      float var4 = UtilHelper5.fn7(Math.min(1.0F, var2 / 0.12F));
      Module[] _op10000 = Category.fn120();
      float var5 = 1.0F - Math.max(0.0F, (var2 - 0.25F) / 0.75F);
      float var6 = var4 * var5;
      double var7 = this.field3.fn724() * (0.35 + 0.65 * var5);
      double var9 = var1.doubleVal2 + 60.0;
      int var11 = this.field8.fn50(0.0F);
      int var12 = UtilHelper3_2.fn1(var11, -1, 0.6F);
      Module[] var3 = _op10000;
      int var13 = 0;

      while (var13 < 2) {
         double var14 = var13 * Math.PI / 2.0 + UtilHelper1.fn20() * 0.5;
         double var16 = Math.cos(var14) * var7;
         double var18 = Math.sin(var14) * var7;
         int var20 = UtilHelper3_2.fn2(var11, var6 * 0.9F);
         int var21 = UtilHelper3_2.fn3(var11, 0);
         WorldFxRenderer.fn1(
            var1.doubleVal1 - var16,
            var1.doubleVal2,
            var1.doubleVal3 - var18,
            var20,
            var1.doubleVal1 + var16,
            var1.doubleVal2,
            var1.doubleVal3 + var18,
            var20,
            var1.doubleVal1 + var16,
            var9,
            var1.doubleVal3 + var18,
            var21,
            var1.doubleVal1 - var16,
            var9,
            var1.doubleVal3 - var18,
            var21,
            true
         );
         double var22 = var16 * 0.3;
         double var24 = var18 * 0.3;
         int var26 = UtilHelper3_2.fn2(var12, var6);
         WorldFxRenderer.fn1(
            var1.doubleVal1 - var22,
            var1.doubleVal2,
            var1.doubleVal3 - var24,
            var26,
            var1.doubleVal1 + var22,
            var1.doubleVal2,
            var1.doubleVal3 + var24,
            var26,
            var1.doubleVal1 + var22,
            var9,
            var1.doubleVal3 + var24,
            UtilHelper3_2.fn3(var12, 0),
            var1.doubleVal1 - var22,
            var9,
            var1.doubleVal3 - var24,
            UtilHelper3_2.fn3(var12, 0),
            true
         );
         var13++;
         if (var3 == null) {
            break;
         }
      }

      float var27 = UtilHelper5.fn7(var2 * 1.4F);
      WorldFxRenderer.fn3(
         NetEnum2.field10,
         var1.doubleVal1,
         var1.doubleVal2 + 0.03,
         var1.doubleVal3,
         0.5F + var27 * 4.5F,
         var2 * 3.0F,
         UtilHelper3_2.fn2(var11, (1.0F - var2) * 0.9F),
         true
      );
      WorldFxRenderer.fn3(NetEnum2.field1, var1.doubleVal1, var1.doubleVal2 + 0.02, var1.doubleVal3, 2.5F, 0.0F, UtilHelper3_2.fn2(var11, var6 * 0.5F), true);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void fn1(CoreHelper86 var1) {
      Module[] _op10000 = Category.fn120();
      byte var3 = 34;
      Module[] var2 = _op10000;
      int var4 = 0;

      while (var4 < var3) {
         CoreHelper104 var5 = new CoreHelper104();
         if (var2 != null) {
            var5.field1 = var4 % 4 == 0 ? NetEnum2.field3 : NetEnum2.field12;
            var5.doubleVal1 = var1.doubleVal1;
            var5.doubleVal2 = var1.doubleVal2;
            var5.doubleVal3 = var1.doubleVal3;
            double var6 = 1.0 - 2.0 * (var4 + 0.5) / var3;
            double var8 = Math.sqrt(1.0 - var6 * var6);
            double var10 = var4 * 2.399963;
            double var12 = 5.0 + this.field9.nextDouble() * 1.5;
            var5.doubleVal4 = Math.cos(var10) * var8 * var12;
            var5.doubleVal5 = var6 * var12 + 1.0;
            var5.doubleVal6 = Math.sin(var10) * var8 * var12;
            var5.floatVal2 = 1.0F + this.field9.nextFloat() * 0.6F;
            var5.floatVal3 = 0.2F + this.field9.nextFloat() * 0.15F;
            var5.floatVal5 = (this.field9.nextFloat() - 0.5F) * 8.0F;
            var5.floatVal6 = var1.floatVal3 + this.field9.nextFloat() * 0.15F;
            this.list2.add(var5);
            var4++;
            if (var2 != null) {
               continue;
            }
         } else if (var2 == null) {
            return;
         }
         break;
      }

      while (this.list2.size() > Performance.fn118()) {
         this.list2.remove(0);
         if (var2 == null) {
            return;
         }
      }
   }

   private void fn2(CoreHelper54 var1, float var2) {
      Module[] _op10000 = Category.fn120();
      int var4 = 0;
      Module[] var3 = _op10000;

      while (var4 < 4) {
         float var5 = Math.min(1.0F, Math.max(0.0F, var2 * 1.3F - var4 * 0.12F));
         if (var3 != null) {
            label23:
            if (!(var5 <= 0.0F)) {
               float var11 = var5;
               float var10001 = 1.0F;
               if (var3 != null) {
                  if (var5 >= 1.0F) {
                     break label23;
                  }

                  var11 = Math.min(1.0F, var5 / 0.12F);
                  var10001 = 1.0F - var5;
               }

               float var6 = var11 * var10001;
               double var7 = var1.doubleVal2 + 0.05 + UtilHelper5.fn7(var5) * (var1.floatVal1 + 1.6);
               float var9 = 0.35F + var5 * 1.1F;
               int var10 = this.field8.fn50(var4 * 0.25F);
               WorldFxRenderer.fn1(var1.doubleVal1, var7, var1.doubleVal3, var9, 0.35F, UtilHelper3_2.fn2(var10, var6 * 0.6F), NetEnum2.field1, 0.0F);
               WorldFxRenderer.fn1(
                  var1.doubleVal1,
                  var7 + 0.001,
                  var1.doubleVal3,
                  var9,
                  0.12F,
                  UtilHelper3_2.fn2(UtilHelper3_2.fn1(var10, -1, 0.5F), var6),
                  NetEnum2.field2,
                  0.0F
               );
            }

            var4++;
         }

         if (var3 == null) {
            break;
         }
      }
   }

   private void fn1(CoreHelper54 var1, CoreRecord7 var2, float var3) {
      float var5;
      float var18;
      float var10001;
      label24: {
         Module[] _op10000 = Category.fn120();
         var5 = Math.max(0.0F, (var3 * this.field2.fn718() - var2.floatVal1()) / (this.field2.fn718() * 0.9F));
         Module[] var4 = _op10000;
         float var19;
         int var17 = (var19 = var5 - 0.0F) == 0.0F ? 0 : (var19 < 0.0F ? -1 : 1);
         if (var4 != null) {
            if (var17 <= 0) {
               return;
            }

            var18 = var5;
            var10001 = 1.0F;
            if (var4 == null) {
               break label24;
            }

            float var20;
            var17 = (var20 = var5 - 1.0F) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
         }

         if (var17 >= 0) {
            return;
         }

         var18 = UtilHelper5.fn7(var5);
         var10001 = 3.2F;
      }

      float var6 = var18 * var10001;
      float var7 = Math.min(1.0F, var5 / 0.15F) * (1.0F - var5);
      double var8 = Math.sin(var5 * 9.0F + var2.floatVal2()) * 0.25;
      double var10 = var1.doubleVal1 + var2.doubleVal1() + var8;
      double var12 = var1.doubleVal2 + var1.floatVal1 * 0.4 + var6;
      double var14 = var1.doubleVal3 + var2.doubleVal2();
      int var16 = UtilHelper3_2.fn1(this.field8.fn50(var2.floatVal2()), -1, 0.5F);
      WorldFxRenderer.fn2(NetEnum2.field1, var10, var12, var14, 0.9F, 0.0F, UtilHelper3_2.fn2(this.field8.fn50(var2.floatVal2()), var7 * 0.5F), true);
      WorldFxRenderer.fn2(NetEnum2.field11, var10, var12, var14, 0.55F, (float)var8 * 0.6F, UtilHelper3_2.fn2(var16, var7), true);
   }
}
