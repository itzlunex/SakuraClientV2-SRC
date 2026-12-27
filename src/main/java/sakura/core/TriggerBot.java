package sakura.core;

import java.util.ArrayDeque;
import net.minecraft.class_1297;
import net.minecraft.class_2596;
import net.minecraft.class_2602;
import net.minecraft.class_310;
import net.minecraft.class_634;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.net.SubCategory;

public final class TriggerBot extends CoreHelper57 {
   public static volatile TriggerBot field1;
   public static final ThreadLocal<Boolean> field2 = ThreadLocal.withInitial(() -> Boolean.FALSE);
   private final NumberSetting field3 = this.fn1(new NumberSetting("Range", 4.0, 3.0, 6.0, 0.1));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Delay", 180.0, 50.0, 500.0, 10.0, "ms"));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Players", true));
   private final EventHelper2 field6 = this.fn1(new EventHelper2("Mobs", true));
   private final EventHelper2 field7 = this.fn1(new EventHelper2("Invisible", false));
   private final ArrayDeque<CoreRecord4> field8 = new ArrayDeque<>();

   public TriggerBot() {
      super("Backtrack", "Delays target position updates for a short backtrack window", SubCategory.field19);
   }

   public static boolean fn1(class_634 var0, class_2596<class_2602> var1, int var2) {
      class_634 var10000 = null;
      Module[] _op10000 = Category.fn120();
      TriggerBot var4 = field1;
      Module[] var3 = _op10000;
      if (var4 != null) {
         boolean var6 = mcObj1.method_18854();
         if (var3 == null) {
            return var6;
         }

         if (var6 && mcObj1.field_1687 != null) {
            if (var3 != null) {
               if (var0 != mcObj1.method_1562()) {
                  return false;
               }
            }

            boolean var11 = field2.get();
            if (var3 == null) {
               return var11;
            }

            if (!var11) {
               class_1297 var5 = mcObj1.field_1687.method_8469(var2);
               class_1297 var8 = var5;
               if (var3 != null) {
                  if (var5 == null) {
                     return false;
                  }

                  var8 = var5;
               }

               if (var3 != null) {
                  if (var8 == mcObj1.field_1724) {
                     return false;
                  }

                  var8 = var5;
               }

               boolean var9 = CoreHelper76.fn1(var8, var4.field5.fn705(), var4.field6.fn705(), var4.field7.fn705(), false, var4.field3.fn718());
               if (var3 != null) {
                  if (!var9) {
                     boolean var10 = var4.field8.isEmpty();
                     if (var3 != null) {
                        if (!var10) {
                           boolean var12 = var4.field8.stream().anyMatch(var1x -> var1x.mcObj3() == var5);
                           if (var3 == null) {
                              return var12;
                           }

                           if (var12) {
                              var4.fn10(true);
                           }
                        }

                        var10 = false;
                     }

                     return var10;
                  }

                  var4.field8.addLast(new CoreRecord4(var1, System.nanoTime() + (long)(var4.field4.fn718() * 1000000.0), var0, var5));
                  var9 = true;
               }

               return var9;
            }
         }
      }

      return false;
   }

   private void fn10(boolean var1) {
      Module[] var2 = Category.fn120();
      if (!this.field8.isEmpty()) {
         long var3 = System.nanoTime();
         field2.set(true);

         try {
            while (!this.field8.isEmpty()) {
               label84: {
                  int var10000 = ((var1) ? 1 : 0);
                  if (var2 != null) {
                     if (var1) {
                        break label84;
                     }

                     long var10;
                     var10000 = (var10 = var3 - this.field8.getFirst().longVal1() - 0L) == 0L ? 0 : (var10 < 0L ? -1 : 1);
                  }

                  if (var10000 < 0) {
                     break;
                  }
               }

               label93: {
                  CoreRecord4 var5 = this.field8.removeFirst();
                  class_310 var9 = mcObj1;
                  if (var2 != null) {
                     if (mcObj1.field_1687 == null) {
                        break label93;
                     }

                     var9 = mcObj1;
                  }

                  if (var2 != null) {
                     if (var9.method_1562() != var5.mcObj2()) {
                        break label93;
                     }

                     var9 = mcObj1;
                  }

                  if (var9.field_1687.method_8469(var5.mcObj3().method_5628()) == var5.mcObj3()) {
                     var5.mcObj1().method_65081(var5.mcObj2());
                  }
               }

               if (var2 == null) {
                  break;
               }
            }
         } finally {
            field2.remove();
         }
      }
   }

   @Override
   public void fn75() {
      this.fn10(false);
   }

   @Override
   public void fn73() {
      this.field8.clear();
      field1 = this;
   }

   @Override
   public void fn76() {
      Module[] var1 = Category.fn120();
      TriggerBot var10000 = field1;
      if (var1 != null) {
         if (field1 == this) {
            field1 = null;
         }

         var10000 = this;
      }

      var10000.fn10(true);
   }

   public void fn316() {
      this.field8.clear();
   }
}
