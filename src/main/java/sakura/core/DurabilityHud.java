package sakura.core;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import net.minecraft.class_1304;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_332;
import net.minecraft.class_1304.class_1305;
import sakura.config.ConfigHelper1;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.net.SubCategory;
import sakura.util.UtilHelper3_2;

public class DurabilityHud extends CoreHelper32 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Warn Below", 30.0, 5.0, 100.0, 5.0, "%"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Max Rows", 5.0, 1.0, 9.0, 1.0));
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Show Bar", true));

   public DurabilityHud() {
      super("Durability", "Monitor equipment durability before it breaks", SubCategory.field23, 1.0F, 0.68F);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void fn1(class_332 var1, float var2, boolean var3) {
      Module[] var4;
      ArrayList var5;
      int var30;
      label200: {
         Module[] var10000 = Category.fn120();
         var5 = new ArrayList();
         var4 = var10000;
         if (mcObj1.field_1724 != null) {
            var30 = ((var3) ? 1 : 0);
            if (var4 != null) {
               if (!var3) {
                  float var6 = this.field1.fn718() / 100.0F;
                  ArrayList var7 = new ArrayList();
                  var7.addAll(mcObj1.field_1724.method_31548().method_67533());
                  class_1304[] var8 = class_1304.values();
                  int var9 = var8.length;
                  int var10 = 0;

                  label173: {
                     while (var10 < var9) {
                        class_1304 var11 = var8[var10];
                        if (var4 == null) {
                           break label173;
                        }

                        if (var4 != null) {
                           if (var11.method_5925() == class_1305.field_6178) {
                              var7.add(mcObj1.field_1724.method_6118(var11));
                           }

                           var10++;
                        }

                        if (var4 == null) {
                           break;
                        }
                     }

                     var7.add(mcObj1.field_1724.method_6079());
                  }

                  Iterator var19 = var7.iterator();

                  while (true) {
                     if (var19.hasNext()) {
                        class_1799 var22 = (class_1799)var19.next();
                        var30 = ((var22.method_7960()) ? 1 : 0);
                        if (var4 == null) {
                           break;
                        }

                        label190: {
                           if (var4 != null) {
                              if (var30 != 0) {
                                 break label190;
                              }

                              var30 = ((var22.method_7963()) ? 1 : 0);
                           }

                           if (var4 != null) {
                              if (var30 == 0) {
                                 break label190;
                              }

                              var30 = var22.method_7936();
                           }

                           if (var30 > 1) {
                              float var25 = 1.0F - (float)var22.method_7919() / var22.method_7936();
                              float var34;
                              var30 = (var34 = var25 - var6) == 0.0F ? 0 : (var34 < 0.0F ? -1 : 1);
                              if (var4 != null) {
                                 if (var30 < 0) {
                                    var5.add(new CoreRecord11(var22, var25));
                                 }
                              }
                           }
                        }

                        if (var4 != null) {
                           continue;
                        }
                     }

                     var5.sort(Comparator.comparingDouble(CoreRecord11::floatVal1));
                     var30 = var5.size();
                     break;
                  }

                  while (var30 > this.field2.fn719()) {
                     var5.remove(var5.size() - 1);
                     if (var4 == null) {
                        var30 = ((var5.isEmpty()) ? 1 : 0);
                        break label200;
                     }

                     if (var4 == null) {
                        break;
                     }

                     var30 = var5.size();
                  }
               }

               var30 = ((var3) ? 1 : 0);
            }
         } else {
            var30 = ((var3) ? 1 : 0);
         }

         label122:
         if (var4 != null) {
            if (var30 != 0) {
               var30 = ((var5.isEmpty()) ? 1 : 0);
               if (var4 == null) {
                  break label122;
               }

               if (var30 != 0) {
                  class_1799 var15 = new class_1799(class_1802.field_8377);
                  var15.method_7974((int)(var15.method_7936() * 0.88));
                  class_1799 var17 = new class_1799(class_1802.field_22028);
                  var17.method_7974((int)(var17.method_7936() * 0.55));
                  var5.add(new CoreRecord11(var15, 0.12F));
                  var5.add(new CoreRecord11(var17, 0.45F));
               }
            }

            var30 = ((var5.isEmpty()) ? 1 : 0);
         }
      }

      if (var30 != 0) {
         this.floatVal6 = 90.0F;
         this.floatVal7 = 20.0F;
         if (var4 != null) {
            return;
         }
      }

      float var16 = 15.0F;
      float var18 = 132.0F;

      for (CoreRecord11 var23 : (Iterable<CoreRecord11>)var5) {
         String var26 = var23.mcObj1().method_7964().getString();
         String var28 = String.format(Locale.ROOT, "%d%%", Math.round(var23.floatVal1() * 100.0F));
         var18 = Math.max(var18, ConfigHelper1.fn1(var26, 6.5F, false) + ConfigHelper1.fn1(var28, 6.5F, true) + 48.0F);
         if (var4 == null) {
            return;
         }

         if (var4 == null) {
            break;
         }
      }

      float var21 = 23.0F + var5.size() * var16 + 3.0F;
      fn1(var1, 0.0F, 0.0F, var18, var21);
      fn1(var1, SubCategory.field23, "Durability", 0.0F, 0.0F, var18);
      float var24 = 23.0F;

      label100: {
         for (CoreRecord11 var29 : (Iterable<CoreRecord11>)var5) {
            float var12 = var24 + var16 / 2.0F;
            ConfigHelper1.fn1(var1, var29.mcObj1(), 5.0F, var12 - 5.0F, 10.0F, false);
            if (var4 == null) {
               break label100;
            }

            String var10001 = ConfigHelper1.fn1(var29.mcObj1().method_7964().getString(), var18 - 62.0F, 6.5F, false);
            int var10004 = ((this.field3.fn705()) ? 1 : 0);
            if (var4 != null) {
               var10004 = var10004 != 0 ? 2 : 0;
            }

            ConfigHelper1.fn2(var1, var10001, 18.0F, var12 - var10004, 6.5F, -1, false);
            String var13 = String.format(Locale.ROOT, "%d%%", Math.round(var29.floatVal1() * 100.0F));
            float var10002 = var18 - 7.0F;
            var10004 = ((this.field3.fn705()) ? 1 : 0);
            if (var4 != null) {
               var10004 = var10004 != 0 ? 2 : 0;
            }

            float var10003 = var12 - var10004;
            float var35;
            int var10005 = (var35 = var29.floatVal1() - 0.12F) == 0.0F ? 0 : (var35 < 0.0F ? -1 : 1);
            if (var4 != null) {
               var10005 = var10005 < 0 ? -42406 : -5855570;
            }

            ConfigHelper1.fn4(var1, var13, var10002, var10003, 6.5F, var10005, true);
            if (var4 != null) {
               if (this.field3.fn705()) {
                  float var14 = var18 - 25.0F;
                  ConfigHelper1.fn1(var1, 18.0F, var12 + 3.5F, var14, 2.0F, 1.0F, -14540249);
                  ConfigHelper1.fn1(
                     var1, 18.0F, var12 + 3.5F, Math.max(2.0F, var14 * var29.floatVal1()), 2.0F, 1.0F, UtilHelper3_2.fn1(-42406, -8519768, var29.floatVal1())
                  );
               }

               var24 += var16;
            }

            if (var4 == null) {
               break;
            }
         }

         this.floatVal6 = var18;
      }

      this.floatVal7 = var21;
   }
}
