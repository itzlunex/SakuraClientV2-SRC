package sakura.module;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_243;
import sakura.core.Category;
import sakura.core.CoreHelper8;
import sakura.event.ColorSetting;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3_2;

public class Rain extends ModuleHelper49 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Mode", "Rain", "Rain", "Snow", "Storm"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Count", 150.0, 20.0, 600.0, 10.0));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Radius", 22.0, 8.0, 48.0, 1.0));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Speed", 1.0, 0.2, 3.0, 0.1));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Streak Length", 0.7, 0.3, 2.0, 0.1));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Opacity", 0.55, 0.05, 1.0, 0.05));
   private final ColorSetting field7;
   private final List<CoreHelper8> list1;
   private final Random field8;
   public static Rain field9;
   public final NumberSetting field10;
   public final NumberSetting field11;
   public final NumberSetting field12;
   public final NumberSetting field13;
   public final NumberSetting field14;
   private static final long longVal1;

   public boolean fn81() {
      Module[] var1 = Category.fn120();
      boolean var10000 = this.fn273();
      if (var1 != null) {
         if (!var10000) {
            return false;
         }

         var10000 = this.field1.fn98("Snow");
      }

      return var1 == null ? var10000 : !var10000;
   }

   public float fn87() {
      return this.field2.fn718() * (this.field1.fn98("Storm") ? 1.6F : 1.0F);
   }

   public float fn114() {
      return this.field3.fn718();
   }

   public float fn115() {
      return this.field4.fn718();
   }

   public float fn116() {
      return this.field5.fn718();
   }

   public float fn117() {
      return this.field6.fn718();
   }

   public int fn118() {
      return this.field7.fn50(0.0F);
   }

   public Rain() {
      super("Rain", "Wind-driven rain, wet reflections and puddle ripples", Category.field2, SubCategory.field29);
      this.field7 = this.fn1(new ColorSetting("Color", (int)longVal1, false));
      this.list1 = new ArrayList<>();
      this.field8 = new Random();
      this.field10 = this.fn1(new NumberSetting("Wind", 0.24, -1.0, 1.0, 0.02));
      this.field11 = this.fn1(new NumberSetting("Wet reflection", 0.87, 0.0, 1.0, 0.01));
      this.field12 = this.fn1(new NumberSetting("Puddles", 0.65, 0.0, 1.0, 0.05));
      this.field13 = this.fn1(new NumberSetting("Ripples", 0.55, 0.0, 1.0, 0.05));
      this.field14 = this.fn1(new NumberSetting("Reflection steps", 18.0, 6.0, 36.0, 2.0));
      field9 = this;
      this.field10.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field1.fn98("Snow");
         if (var1 != null) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.field5.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field1.fn98("Snow");
         if (var1 != null) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.field11.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field1.fn98("Snow");
         if (var1 != null) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.field12.fn1(() -> {
         Module[] var1 = Category.fn120();
         int var10000 = ((this.field1.fn98("Snow")) ? 1 : 0);
         if (var1 != null) {
            if (var10000 != 0) {
               return false;
            }

            float var2;
            var10000 = (var2 = this.field11.fn718() - 0.0F) == 0.0F ? 0 : (var2 < 0.0F ? -1 : 1);
         }

         if (var1 == null) {
            return var10000 != 0;
         } else {
            return var10000 > 0;
         }
      });
      this.field13.fn1(() -> {
         Module[] var1 = Category.fn120();
         int var10000 = ((this.field1.fn98("Snow")) ? 1 : 0);
         if (var1 != null) {
            if (var10000 != 0) {
               return false;
            }

            float var2;
            var10000 = (var2 = this.field11.fn718() - 0.0F) == 0.0F ? 0 : (var2 < 0.0F ? -1 : 1);
         }

         if (var1 == null) {
            return var10000 != 0;
         } else {
            return var10000 > 0;
         }
      });
      this.field14.fn1(() -> {
         Module[] var1 = Category.fn120();
         int var10000 = ((this.field1.fn98("Snow")) ? 1 : 0);
         if (var1 != null) {
            if (var10000 != 0) {
               return false;
            }

            float var2;
            var10000 = (var2 = this.field11.fn718() - 0.0F) == 0.0F ? 0 : (var2 < 0.0F ? -1 : 1);
         }

         if (var1 == null) {
            return var10000 != 0;
         } else {
            return var10000 > 0;
         }
      });
   }

   @Override
   public String fn84() {
      return this.field1.fn724();
   }

   @Override
   public void fn76() {
      this.list1.clear();
   }

   private void fn1(CoreHelper8 var1, class_243 var2, boolean var3) {
      CoreHelper8 var11;
      double var12;
      label14: {
         Module[] var10000 = Category.fn120();
         double var5 = this.field3.fn718();
         Module[] var4 = var10000;
         double var7 = this.field8.nextDouble() * Math.PI * 2.0;
         double var9 = Math.sqrt(this.field8.nextDouble()) * var5;
         var1.doubleVal1 = var2.field_1352 + Math.cos(var7) * var9;
         var11 = var1;
         var12 = var2.field_1350 + Math.sin(var7) * var9;
         if (var4 != null) {
            var1.doubleVal3 = var12;
            var11 = var1;
            if (var3) {
               var12 = var2.field_1351 - 2.0 + this.field8.nextDouble() * 14.0;
               break label14;
            }

            var12 = var2.field_1351 + 10.0;
         }

         var12 += this.field8.nextDouble() * 4.0;
      }

      var11.doubleVal2 = var12;
      var1.floatVal1 = this.field8.nextFloat();
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      Module[] var3 = Category.fn120();
      if (mcObj1.field_1724 != null && this.field1.fn98("Snow")) {
         class_243 var4 = mcObj1.field_1724.method_30950(var2);
         int var5 = Math.min(this.field2.fn719(), Performance.fn118());

         label59:
         while (true) {
            if (this.list1.size() < var5) {
               CoreHelper8 var6 = new CoreHelper8();
               this.fn1(var6, var4, true);
               this.list1.add(var6);
               if (var3 == null) {
                  break;
               }

               if (var3 != null) {
                  continue;
               }
            }

            while (true) {
               if (this.list1.size() <= var5) {
                  break label59;
               }

               this.list1.remove(this.list1.size() - 1);
               if (var3 == null) {
                  return;
               }

               if (var3 == null) {
                  break label59;
               }
            }
         }

         float var23 = UtilHelper1.fn18();
         float var7 = UtilHelper1.fn20();
         double var8 = this.field4.fn724();
         double var10 = this.field3.fn718();
         double var12 = var10 * 1.2;
         float var14 = this.field6.fn718();
         int var15 = this.field7.fn50(0.0F);

         for (CoreHelper8 var17 : this.list1) {
            label68: {
               double var18 = var17.doubleVal1 - var4.field_1352;
               double var20 = var17.doubleVal3 - var4.field_1350;
               double var24;
               int var10000 = (var24 = var18 * var18 + var20 * var20 - var12 * var12) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
               if (var3 != null) {
                  if (var10000 > 0) {
                     this.fn1(var17, var4, false);
                     if (var3 != null) {
                        break label68;
                     }
                  }

                  var17.doubleVal2 = var17.doubleVal2 - (0.9 + var17.floatVal1 * 0.7) * var8 * var23;
                  var17.doubleVal1 = var17.doubleVal1 + Math.sin(var7 * 1.3 + var17.floatVal1 * 20.0F) * 0.7 * var23;
                  var17.doubleVal3 = var17.doubleVal3 + Math.cos(var7 * 1.1 + var17.floatVal1 * 17.0F) * 0.7 * var23;
                  double var25;
                  var10000 = (var25 = var17.doubleVal2 - (var4.field_1351 - 2.0)) == 0.0 ? 0 : (var25 < 0.0 ? -1 : 1);
               }

               if (var3 != null) {
                  if (var10000 < 0) {
                     this.fn1(var17, var4, false);
                     if (var3 != null) {
                        break label68;
                     }
                  }

                  var10000 = UtilHelper3_2.fn2(UtilHelper3_2.fn1(var15, -1, 0.55F), var14);
               }

               int var22 = var10000;
               WorldFxRenderer.fn1(
                  NetEnum2.field7, var17.doubleVal1, var17.doubleVal2, var17.doubleVal3, 0.14F, var17.floatVal1 * 6.0F + var7 * 0.6F, var22, false
               );
            }

            if (var3 == null) {
               break;
            }
         }
      }
   }

   static {
      long var0 = 5058772571385897074L;
      long var10002 = -8121241376216082261L ^ var0;
      byte var10001 = -1;
      longVal1 = var10002;
   }
}
