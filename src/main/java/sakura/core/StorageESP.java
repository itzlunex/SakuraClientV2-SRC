package sakura.core;
import net.minecraft.class_310;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.net.WorldFxRenderer;

public final class StorageESP extends CoreHelper78 {
   private final Map<String, CoreRecord10> map1;
   private final NumberSetting field1;
   private final EventHelper3 field2;
   private final EventHelper2 field3;

   public StorageESP() {
      super("Storage ESP", "Highlights selected storage blocks in loaded chunks");
      Module[] var10000 = Category.fn120();
      this.map1 = new LinkedHashMap<>();
      this.field1 = this.fn1(new NumberSetting("Opacity", 55.0, 0.0, 255.0, 1.0));
      this.field2 = this.fn1(new EventHelper3("Shape", "Both", "Both", "Lines", "Sides"));
      this.field3 = this.fn1(new EventHelper2("Tracers", false));
      this.fn1("chest", "Chests", -24576);
      Module[] var1 = var10000;
      this.fn1("trapped_chest", "Trapped Chests", -256);
      this.fn1("ender_chest", "Ender Chests", -8257281);
      this.fn1("barrel", "Barrels", -18734);
      this.fn1("spawner", "Spawners", -65536);
      this.fn1("shulker_box", "Shulker Boxes", -11534176);

      for (String var3 : List.of(
         "trial_spawner",
         "vault",
         "furnace",
         "blast_furnace",
         "smoker",
         "hopper",
         "dispenser",
         "dropper",
         "chiseled_bookshelf",
         "brewing_stand",
         "crafter",
         "decorated_pot"
      )) {
         this.fn1(var3, fn28(var3), -6908266);
         if (var1 == null) {
            break;
         }
      }
   }

   private static String fn28(String var0) {
      StringBuilder var7 = null;
      Module[] var10000 = Category.fn120();
      StringBuilder var2 = new StringBuilder();
      Module[] var1 = var10000;
      String[] var3 = var0.split("_");
      int var4 = var3.length;
      int var5 = 0;

      while (true) {
         if (var5 < var4) {
            String var6 = var3[var5];
            var7 = var2;
            if (var1 == null) {
               break;
            }

            if (var1 != null) {
               if (!var2.isEmpty()) {
                  var2.append(' ');
               }

               var2.append(Character.toUpperCase(var6.charAt(0))).append(var6.substring(1));
            }

            var5++;
            if (var1 != null) {
               continue;
            }
         }

         var7 = var2;
         break;
      }

      return var7.toString();
   }

   private void fn1(String var1, String var2, int var3) {
      this.map1.put(var1, new CoreRecord10(this.fn1(new EventHelper2(var2, true)), this.fn1(new ColorSetting(var2 + " Color", var3, false))));
   }

   private CoreRecord10 fn4(class_2680 var1) {
      Module[] var10000 = Category.fn120();
      String var3 = CoreHelper38.fn3(var1);
      Module[] var2 = var10000;
      String var10001 = var3;
      if (var2 != null) {
         var10001 = var3.endsWith("_shulker_box") ? "shulker_box" : var3;
      }

      return this.map1.get(var10001);
   }

   public Map<class_2338, Integer> fn299() {
      return new LinkedHashMap<>();
   }

   @Override
   public boolean fn2(class_2680 var1) {
      Module[] var10000 = Category.fn120();
      CoreRecord10 var3 = this.fn4(var1);
      Module[] var2 = var10000;
      CoreRecord10 var4 = var3;
      if (var2 != null) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      boolean var5 = var4.field1().fn705();
      return var2 == null ? var5 : var5;
   }

   public void fn1(Map<class_2338, Integer> var1, class_2338 var2, class_2680 var3) {
      Module[] var10000 = Category.fn120();
      CoreRecord10 var5 = this.fn4(var3);
      Module[] var4 = var10000;
      if (var4 != null && var5 != null) {
         var1.put(var2, var5.field2().fn722());
      }
   }

   @Override
   public void fn3(class_2338 var1, class_2680 var2) {
      Module[] var10000 = Category.fn120();
      super.fn3(var1, var2);
      Module[] var3 = var10000;
      Map var4 = super.map1.get(class_1923.method_8331(var1.method_10263() >> 4, var1.method_10260() >> 4));
      if (var3 != null) {
         if (var4 == null) {
            return;
         }

         var4.remove(var1);
      }

      StorageESP var5 = this;
      if (var3 != null) {
         if (!this.fn2(var2)) {
            return;
         }

         var5 = this;
      }

      var5.fn1(var4, var1.method_10062(), var2);
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      class_238 var18 = null;
      Module[] var3 = Category.fn120();
      if (class_310.method_1551().field_1687 != null) {
         class_243 var4 = WorldFxRenderer.fn657();
         int var5 = 0;
         Iterator var6 = this.map1.values().iterator();

         label76:
         do {
            int var10000 = ((var6.hasNext()) ? 1 : 0);

            while (var10000 != 0) {
               Map var7 = (Map)var6.next();
               Iterator var8 = var7.entrySet().iterator();

               while (true) {
                  if (!var8.hasNext()) {
                     continue label76;
                  }

                  Entry var9 = (Entry)var8.next();
                  var10000 = var5++;
                  if (var3 == null) {
                     break;
                  }

                  if (var10000 >= 12000) {
                     return;
                  }

                  label68: {
                     class_2338 var10 = (class_2338)var9.getKey();
                     class_2680 var11 = class_310.method_1551().field_1687.method_8320(var10);
                     CoreRecord10 var12 = this.fn4(var11);
                     CoreRecord10 var16 = var12;
                     if (var3 != null) {
                        if (var12 == null) {
                           break label68;
                        }

                        var16 = var12;
                     }

                     if (var16.field1().fn705()) {
                        label61: {
                           class_265 var13 = var11.method_26218(class_310.method_1551().field_1687, var10);
                           class_265 var17 = var13;
                           if (var3 != null) {
                              if (var13.method_1110()) {
                                 var18 = new class_238(var10);
                                 break label61;
                              }

                              var17 = var13;
                           }

                           var18 = var17.method_1107().method_996(var10);
                        }

                        class_238 var14 = var18;
                        int var15 = var12.field2().fn722();
                        int var10002 = this.field1.fn719();
                        boolean var10003 = this.field2.fn98("Lines");
                        if (var3 != null) {
                           var10003 = !var10003;
                        }

                        boolean var10004 = this.field2.fn98("Sides");
                        if (var3 != null) {
                           var10004 = !var10004;
                        }

                        CoreHelper46_2.fn1(var14, var15, var10002, var10003, var10004);
                        if (this.field3.fn705()) {
                           CoreHelper46_2.fn1(
                              var4.field_1352,
                              var4.field_1351,
                              var4.field_1350,
                              var10.method_10263() + 0.5,
                              var10.method_10264() + 0.5,
                              var10.method_10260() + 0.5,
                              var15
                           );
                        }
                     }
                  }

                  if (var3 == null) {
                     continue label76;
                  }
               }
            }
            break;
         } while (var3 != null);
      }
   }

   public void fn2(Map<class_2338, Integer> var1, class_2338 var2, class_2680 var3) {
      this.fn1(var1, var2, var3);
   }

   @Override
   public Map<class_2338, Integer> fn134() {
      return this.fn299();
   }
}
