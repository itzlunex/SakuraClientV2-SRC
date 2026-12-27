package sakura.core;
import net.minecraft.class_310;

import java.util.Iterator;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_268;
import net.minecraft.class_746;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.module.CombatModule;
import sakura.module.Module;
import sakura.net.SubCategory;

public abstract class AuraBase extends CombatModule {
   public CoreHelper80 field1 = this.fn1(new CoreHelper80());
   public NumberSetting field2 = this.fn1("Range", 8.0, 2.0, 32.0, 0.5);
   public NumberSetting field3 = this.fn1("Delay (ms)", 500.0, 100.0, 2000.0, 50.0);
   public EventHelper2 field4 = this.fn1("Ignore teammates", true);
   public EventHelper2 field5 = this.fn1("Ignore friends", true);
   public long longVal1;
   public class_746 mcObj1;
   private static final long longVal2;

   public AuraBase(String var1, String var2) {
      super(var1, var2, Category.field6, SubCategory.field19);
   }

   public boolean fn3(class_1657 var1) {
      Module[] var2 = Category.fn120();
      boolean var10000 = var1.method_5722(fn305());
      if (var2 != null) {
         if (var10000) {
            var10000 = this.field4.fn705();
            if (var2 == null) {
               return var10000;
            }

            if (var10000) {
               return true;
            }
         }

         var10000 = this.field5.fn705();
      }

      if (var2 != null) {
         if (!var10000) {
            return false;
         }

         var10000 = this.field1.fn96(var1.method_5477().getString());
      }

      if (var2 == null) {
         return var10000;
      } else if (var10000) {
         return true;
      } else {
         var10000 = var1.method_5752().contains("friend");
         if (var2 == null) {
            return var10000;
         } else if (var10000) {
            return true;
         } else {
            class_268 var3 = var1.method_5781();
            if (var2 != null) {
               if (var3 == null) {
                  return false;
               }

               var3 = var1.method_5781();
            }

            var10000 = var3.method_1197().equalsIgnoreCase("friends");
            return var2 == null ? var10000 : var10000;
         }
      }
   }

   public class_1657 fn8(boolean var1) {
      class_1657 var10 = null;
      Module[] var2 = Category.fn120();
      int var10000 = ((fn308()) ? 1 : 0);
      if (var2 != null) {
         if (var10000 == 0) {
            return null;
         }

         var10000 = CombatModule.field2.fn273() ? 1 : 0;
      }

      if (var2 != null) {
         if (var10000 != 0) {
            return null;
         }

         long var13;
         var10000 = (var13 = System.nanoTime() - this.longVal1 - this.field3.fn719() * longVal2) == 0L ? 0 : (var13 < 0L ? -1 : 1);
      }

      if (var10000 >= 0) {
         class_1657 var3 = null;
         double var4 = Double.MAX_VALUE;
         Iterator var6 = class_310.method_1551().field_1687.method_18456().iterator();

         while (true) {
            if (var6.hasNext()) {
               class_1657 var7 = (class_1657)var6.next();
               var10 = var7;
               if (var2 == null) {
                  break;
               }

               label107: {
                  if (var2 != null) {
                     if (var7 == fn305()) {
                        break label107;
                     }

                     var10 = var7;
                  }

                  var10000 = ((var10.method_5805()) ? 1 : 0);
                  if (var2 != null) {
                     if (var10000 == 0) {
                        break label107;
                     }

                     var10000 = ((var7.method_7325()) ? 1 : 0);
                  }

                  if (var2 != null) {
                     if (var10000 != 0) {
                        break label107;
                     }

                     var10000 = ((var7.method_68878()) ? 1 : 0);
                  }

                  if (var2 != null) {
                     if (var10000 != 0) {
                        break label107;
                     }

                     var10000 = ((this.fn3(var7)) ? 1 : 0);
                  }

                  if (var2 != null) {
                     if (var10000 != 0) {
                        break label107;
                     }

                     float var14;
                     var10000 = (var14 = var7.method_5739(fn305()) - this.field2.fn718()) == 0.0F ? 0 : (var14 < 0.0F ? -1 : 1);
                  }

                  if (var2 != null) {
                     if (var10000 > 0) {
                        break label107;
                     }

                     var10000 = ((var1) ? 1 : 0);
                  }

                  double var8 = var10000 != 0 ? var7.method_6032() : var7.method_5858(fn305());
                  double var12 = var8;
                  if (var2 != null) {
                     if (!(var8 < var4)) {
                        break label107;
                     }

                     var12 = var8;
                  }

                  var4 = var12;
                  var3 = var7;
               }

               if (var2 != null) {
                  continue;
               }
            }

            var10 = var3;
            break;
         }

         if (var2 != null) {
            if (var10 != null) {
               this.longVal1 = System.nanoTime();
            }

            var10 = var3;
         }

         return var10;
      } else {
         return null;
      }
   }

   public boolean fn5(class_243 var1) {
      Module[] var2 = Category.fn120();
      boolean var10000 = class_310.method_1551().field_1687.method_8621().method_11952(class_2338.method_49638(var1));
      if (var2 != null) {
         if (!var10000) {
            return false;
         }

         var10000 = class_310.method_1551().field_1687.method_8587(fn305(), fn305().method_5829().method_997(var1.method_1020(fn305().method_73189())));
      }

      return var2 == null ? var10000 : var10000;
   }

   @Override
   public void fn76() {
      this.mcObj1 = null;
      this.longVal1 = 0L;
   }

   static {
      long var0 = 5019841276960355685L;
      long var10002 = 5019841276961355557L ^ var0;
      byte var10001 = -1;
      longVal2 = var10002;
   }
}
