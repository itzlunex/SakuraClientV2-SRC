package sakura.core;
import net.minecraft.class_310;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_2902.class_2903;
import sakura.event.ColorSetting;
import sakura.module.Module;

public final class SusChunkFinder extends CoreHelper17<CoreHelper47> {
   private static final int intVal1 = 4;
   private static final int intVal2 = 10;
   private static final int intVal3 = 32;
   private static final int intVal4 = 40;
   private final ColorSetting field1 = this.fn1(new ColorSetting("Chunk Color", -65536, false));
   private final Set<Long> set1 = new HashSet<>();
   private final Set<Long> set2 = new HashSet<>();
   private Iterator<Long> field2 = Collections.emptyIterator();
   private SusChunkAnalyzer field3;

   public SusChunkFinder() {
      super("Sus chunk finder", "Highlights chunks using surrounding growth and simulation-distance evidence", false);
   }

   @Override
   public int fn118() {
      return class_310.method_1551().field_1690.method_38521() + 3;
   }

   @Override
   public CoreHelper47 fn134() {
      return this.fn133();
   }

   public CoreHelper47 fn133() {
      this.field3 = new SusChunkAnalyzer(class_310.method_1551().field_1687);
      return new CoreHelper47();
   }

   @Override
   public boolean fn2(class_2680 var1) {
      return SusChunkAnalyzer.fn1(var1) != null;
   }

   public void fn1(CoreHelper47 var1, class_2338 var2, class_2680 var3) {
      Module[] _op10000 = Category.fn120();
      CombatModeEnum var5 = SusChunkAnalyzer.fn1(var3);
      Module[] var4 = _op10000;
      CombatModeEnum var8 = var5;
      if (var4 != null) {
         if (var5 == CombatModeEnum.field17) {
            Boolean var6 = this.field3.fn83();
            label32:
            if (var6 != null) {
               label30: {
                  boolean var7 = CoreHelper38.fn3(var3).equals("open_eyeblossom");
                  if (var4 != null) {
                     if (var7 != var6) {
                        break label30;
                     }

                     var1.intVal3++;
                  }

                  if (var4 != null) {
                     break label32;
                  }
               }

               var1.intVal2++;
            }

            if (var4 != null) {
               return;
            }
         }

         var8 = var5;
      }

      if (var8 != null && this.field3.fn1(var2, var3, var5)) {
         var1.intVal1++;
      }
   }

   @Override
   public boolean fn81() {
      return true;
   }

   public void fn1(CoreHelper47 var1, class_2818 var2, int var3, int var4) {
      int var5 = (var2.method_12004().field_9181 << 4) + var3;
      int var6 = (var2.method_12004().field_9180 << 4) + var4;
      int var7 = var2.method_12032(class_2903.field_13197).method_12603(var3, var4);
      class_2338 var8 = new class_2338(var5, var7, var6);
      if (this.field3.fn1(var8, true, true)) {
         var1.intVal1++;
      }
   }

   public void fn1(long var1, CoreHelper47 var3) {
      Module[] var4;
      CoreHelper47 var10000;
      var4 = Category.fn120();
      var10000 = var3;
      label25:
      if (var4 != null) {
         if (var3.intVal2 >= 3) {
            var10000 = var3;
            if (var4 == null) {
               break label25;
            }

            if (var3.intVal3 == 0) {
               var3.intVal1 = var3.intVal1 + var3.intVal2;
            }
         }

         var10000 = this.map1.get(var1);
      }

      CoreHelper47 var5 = var10000;
      if (var4 != null) {
         if (var5 != null) {
            var3.intVal1 = Math.max(var3.intVal1, var5.intVal1);
         }

         super.fn1(var1, var3);
      }
   }

   @Override
   public void fn74() {
      this.set1.clear();
      this.set2.clear();
      this.field2 = Collections.emptyIterator();
      this.field3 = null;
   }

   @Override
   public void fn3(class_2338 var1, class_2680 var2) {
      super.fn3(var1, var2);
      Module[] _op10000 = Category.fn120();
      class_634 var4 = class_310.method_1551().method_1562();
      Module[] var3 = _op10000;
      if (CoreHelper38.fn3(var2).equals("kelp")) {
         class_634 var8 = var4;
         if (var3 != null) {
            if (var4 == null) {
               return;
            }

            var8 = var4;
         }

         String var9 = var8.method_52790();
         if (var3 != null) {
            if (var9 == null) {
               return;
            }

            var9 = var4.method_52790();
         }

         int var10 = ((var9.contains("DonutFolia")) ? 1 : 0);
         if (var3 != null) {
            if (var10 == 0) {
               return;
            }

            var10 = CoreHelper38.fn1(var2, "age", 0);
         }

         if (var3 != null) {
            if (var10 <= 0) {
               return;
            }

            var10 = CoreHelper38.fn1(var2, "age", 25);
         }

         if (var3 != null) {
            if (var10 >= 25) {
               return;
            }

            var10 = ((CoreHelper38.fn3(class_310.method_1551().field_1687.method_8320(CoreHelper38.fn2(var1, 0, 1, 0))).equals("water")) ? 1 : 0);
         }

         if (var3 != null) {
            if (var10 == 0) {
               return;
            }

            var10 = ((this.set2.add(var1.method_10063())) ? 1 : 0);
         }

         if (var3 != null) {
            if (var10 == 0) {
               return;
            }

            var10 = var1.method_10263() >> 4;
         }

         long var5 = class_1923.method_8331(var10, var1.method_10260() >> 4);
         CoreHelper47 var7 = this.map1.computeIfAbsent(var5, var0 -> new CoreHelper47());
         var7.intVal1 = Math.max(1, var7.intVal1);
      }
   }

   @Override
   public void fn121() {
      Iterator<Long> var10000 = null;
      boolean var17 = false;
      Module[] _op10000 = Category.fn120();
      this.set1.retainAll(this.map1.keySet());
      Module[] var1 = _op10000;
      byte var15 = (byte)((this.field2.hasNext()) ? 1 : 0);
      if (var1 != null) {
         if (var15 == 0) {
            this.field2 = new ArrayList<>(this.map1.keySet()).iterator();
         }

         var15 = 0;
      }

      int var2 = var15;

      while (var2 < 32) {
         if (var1 != null) {
            if (!this.field2.hasNext()) {
               break;
            }
         }

         long var3 = this.field2.next();
         int var5 = class_1923.method_8325(var3);
         int var6 = class_1923.method_8332(var3);
         int var7 = 0;
         int var8 = 0;
         boolean var9 = false;
         Iterator var10 = this.map1.entrySet().iterator();

         while (true) {
            if (var10.hasNext()) {
               Entry var11 = (Entry)var10.next();
               int var12 = class_1923.method_8325((Long)var11.getKey()) - var5;
               int var13 = class_1923.method_8332((Long)var11.getKey()) - var6;
               CoreHelper47 var14 = (CoreHelper47)var11.getValue();
               var17 = (var14.intVal1 != 0);
               if (var1 == null) {
                  break;
               }

               label77: {
                  if (var1 != null) {
                     if (var14.intVal1 <= 0) {
                        break label77;
                     }

                     var9 |= CoreHelper14_2.fn1(var12, var13, 4);
                     var17 = CoreHelper14_2.fn1(var12, var13, 10);
                  }

                  if (var1 != null) {
                     if (var17 ) {
                        var7 += var14.intVal1;
                     }

                     var17 = ((var8 | CoreHelper14_2.fn3(var12, var13, 4, 10)) != 0);
                  }

                  var8 = ((var17) ? 1 : 0);
               }

               if (var1 != null) {
                  continue;
               }
            }

            var17 = CoreHelper14_2.fn1(var9, false, var7, 40, var8);
            break;
         }

         label53:
         if (var1 != null) {
            if (var17 ) {
               this.set1.add(var3);
               if (var1 != null) {
                  break label53;
               }
            }

            this.set1.remove(var3);
         }

         var2++;
         if (var1 == null) {
            break;
         }
      }
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      Module[] _op10000 = Category.fn120();
      Iterator var4 = this.set1.iterator();
      Module[] var3 = _op10000;

      while (var4.hasNext()) {
         label35: {
            long var5 = (Long)var4.next();
            int var7 = class_1923.method_8325(var5);
            int var8 = class_1923.method_8332(var5);
            class_638 var11 = class_310.method_1551().field_1687;
            if (var3 != null) {
               if (class_310.method_1551().field_1687 == null) {
                  break label35;
               }

               var11 = class_310.method_1551().field_1687;
            }

            int var12 = ((var11.method_8393(var7, var8)) ? 1 : 0);
            if (var3 != null) {
               if (var12 == 0) {
                  break label35;
               }

               var12 = var7 << 4;
            }

            int var9 = var12;
            int var10 = var8 << 4;
            CoreHelper46_2.fn1(new class_238(var9, 63.0, var10, var9 + 16, 63.05, var10 + 16), this.field1.fn722(), 100, true, true);
         }

         if (var3 == null) {
            break;
         }
      }
   }

   @Override
   public String fn84() {
      return this.set1.size() + " chunks";
   }
}
