package sakura.core;

import net.minecraft.class_1657;

import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.net.SubCategory;

public final class InstantShield extends CoreHelper11 {
   private final EventHelper2 field1 = this.fn1(new EventHelper2("Auto Switch", true));
   private final EventHelper2 field2 = this.fn1(new EventHelper2("Offhand Only", false));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Delay", 0.0, 0.0, 250.0, 10.0, "ms"));
   private long longVal1;
   private final CoreHelper73 field4 = new CoreHelper73();

   public InstantShield() {
      super("Instant Shield", "Starts blocking with a shield immediately", SubCategory.field19);
   }

   @Override
   public void fn76() {
      this.field4.fn287();
      this.longVal1 = 0L;
   }

   @Override
   public void fn75() {
      class_1657 var11 = null;
      boolean var12 = false;
      boolean var13 = false;
      Module[] var10000 = Category.fn120();
      this.field4.fn286();
      Module[] var1 = var10000;
      if (CoreHelper76.fn293() != null) {
         class_310 var9 = CoreHelper76.fn292();
         if (var1 != null) {
            if (var9.field_1761 == null) {
               return;
            }

            var9 = CoreHelper76.fn292();
         }

         label98: {
            boolean var10 = var9.field_1690.field_1904.method_1434();
            if (var1 != null) {
               if (!var10) {
                  return;
               }

               var11 = CoreHelper76.fn293();
               if (var1 == null) {
                  break label98;
               }

               var10 = var11.method_6039();
            }

            if (var10) {
               return;
            }

            var11 = CoreHelper76.fn293();
         }

         class_1799 var3;
         class_1799 var2 = var11.method_6047();
         var3 = CoreHelper76.fn293().method_6079();
         var12 = var2.method_31574(class_1802.field_8255);
         label76:
         if (var1 != null) {
            if (!var12) {
               var12 = var3.method_31574(class_1802.field_8255);
               if (var1 == null) {
                  break label76;
               }

               if (!var12) {
                  var12 = false;
                  break label76;
               }
            }

            var12 = true;
         }

         boolean var4 = var12;
         var13 = var4;
         label67:
         if (var1 != null) {
            if (!var4) {
               var13 = this.field2.fn705();
               if (var1 == null) {
                  break label67;
               }

               if (!var13) {
                  var13 = this.field1.fn705();
                  if (var1 == null) {
                     break label67;
                  }

                  if (var13) {
                     var4 = this.field4.fn2(class_1802.field_8255);
                     var2 = CoreHelper76.fn293().method_6047();
                     var3 = CoreHelper76.fn293().method_6079();
                  }
               }
            }

            var13 = var4;
         }

         if (var1 != null) {
            if (!var13) {
               return;
            }

            var13 = var3.method_31574(class_1802.field_8255);
         }

         class_1268 var5 = var13 ? class_1268.field_5810 : class_1268.field_5808;
         if (!this.field2.fn705() || var5 == class_1268.field_5810) {
            long var6 = System.currentTimeMillis();
            long var15;
            int var14 = (var15 = var6 - this.longVal1 - (long)this.field3.fn718()) == 0L ? 0 : (var15 < 0L ? -1 : 1);
            if (var1 != null) {
               if (var14 < 0) {
                  return;
               }

               CoreHelper76.fn1(var5);
            }

            this.longVal1 = var6;
         }
      }
   }
}
