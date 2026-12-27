package sakura.core;

import net.minecraft.class_1268;
import net.minecraft.class_1511;
import net.minecraft.class_1802;
import net.minecraft.class_3965;
import net.minecraft.class_239.class_240;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.net.SubCategory;

public final class CrystalAura extends CoreHelper90 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Range", 4.5, 2.0, 6.0, 0.1));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Delay", 50.0, 0.0, 500.0, 10.0, "ms"));
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Attack Crystals", true));
   private final EventHelper2 field4 = this.fn1(new EventHelper2("Place Crystals", true));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Only Obsidian", true));
   private long longVal1;
   private final CoreHelper73 field6 = new CoreHelper73();

   public CrystalAura() {
      super("Crystal Optimizer", "Attacks and places end crystals without delay", SubCategory.field19);
   }

   @Override
   public void fn76() {
      this.field6.fn287();
      this.longVal1 = 0L;
   }

   @Override
   public void fn75() {
      Module[] var10000 = Category.fn120();
      this.field6.fn286();
      Module[] var1 = var10000;
      if (CoreHelper76.fn293() != null) {
         long var2 = System.currentTimeMillis();
         long var12;
         int var6 = (var12 = var2 - this.longVal1 - (long)this.field2.fn718()) == 0L ? 0 : (var12 < 0L ? -1 : 1);
         if (var1 != null) {
            if (var6 < 0) {
               return;
            }

            var6 = ((this.field3.fn705()) ? 1 : 0);
         }

         if (var1 != null) {
            if (var6 != 0) {
               class_1511 var4 = CoreHelper76.fn4(this.field1.fn718());
               if (var4 != null) {
                  CoreHelper76.fn5(var4);
                  this.longVal1 = var2;
                  return;
               }
            }

            var6 = ((this.field4.fn705()) ? 1 : 0);
         }

         if (var6 != 0) {
            class_3965 var5 = CoreHelper76.fn298();
            class_3965 var8 = var5;
            if (var1 != null) {
               if (var5 == null) {
                  return;
               }

               var8 = var5;
            }

            if (var8.method_17783() == class_240.field_1332) {
               label53: {
                  boolean var9 = this.field5.fn705();
                  if (var1 != null) {
                     if (!var9) {
                        break label53;
                     }

                     var9 = CoreHelper76.fn9(var5.method_17777());
                  }

                  if (!var9) {
                     return;
                  }
               }

               if (CoreHelper76.fn292().field_1761 != null) {
                  label44: {
                     label43: {
                        boolean var10 = CoreHelper76.fn5(class_1802.field_8301);
                        if (var1 != null) {
                           if (var10) {
                              break label43;
                           }

                           if (var1 == null) {
                              break label44;
                           }

                           var10 = this.field6.fn2(class_1802.field_8301);
                        }

                        if (!var10) {
                           return;
                        }
                     }

                     CoreHelper76.fn292().field_1761.method_2896(CoreHelper76.fn292().field_1724, class_1268.field_5808, var5);
                  }

                  this.longVal1 = var2;
               }
            }
         }
      }
   }
}
