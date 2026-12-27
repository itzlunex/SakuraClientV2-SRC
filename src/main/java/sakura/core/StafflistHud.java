package sakura.core;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_332;
import net.minecraft.class_634;
import net.minecraft.class_640;
import sakura.config.ConfigHelper1;
import sakura.module.Module;
import sakura.net.SubCategory;

public final class StafflistHud extends CoreHelper34 {
   private static final List<String> list1 = List.of(
      "ArchivePedro", "Owen1212055", "W1zox_", "ItsZDeath", "FluffyMaster07", "Bautiedgar", "Pastagamer08", "Munkerlich", "LzouZMp5"
   );

   public StafflistHud() {
      super("Stafflist", "Shows online players from your watchlist", SubCategory.field41, 0.8F, 0.2F);
      this.floatVal6 = 130.0F;
      this.floatVal7 = 38.0F;
   }

   @Override
   public Category fn144() {
      return Category.field7;
   }

   @Override
   public void fn1(class_332 var1, float var2, boolean var3) {
      Module[] var4;
      ArrayList var6;
      float var13;
      label52: {
         Module[] var10000 = Category.fn120();
         class_634 var5 = mcObj1.method_1562();
         var4 = var10000;
         var6 = new ArrayList();
         label47:
         if (var4 != null) {
            if (var5 != null) {
               for (String var8 : list1) {
                  class_640 var9 = var5.method_73471(var8);
                  if (var4 == null) {
                     break label47;
                  }

                  if (var9 != null) {
                     var6.add(var9);
                  }

                  if (var4 == null) {
                     break;
                  }
               }
            }

            this.floatVal6 = 130.0F;
            this.floatVal7 = 24 + Math.max(1, var6.size()) * 14;
            fn1(var1, 0.0F, 0.0F, this.floatVal6, this.floatVal7);
            var13 = fn1(var1, SubCategory.field41, "Sus perms:", 0.0F, 0.0F, this.floatVal6);
            if (var4 == null) {
               break label52;
            }
         }

         if (var6.isEmpty()) {
            ConfigHelper1.fn2(var1, "No watched players online", 7.0F, 30.0F, 6.5F, -4342339, false);
            if (var4 != null) {
               return;
            }
         }

         var13 = 24.0F;
      }

      float var10 = var13;

      for (class_640 var12 : (Iterable<class_640>)var6) {
         ConfigHelper1.fn1(var1, var12.method_52810(), 7.0F, var10, 10.0F);
         ConfigHelper1.fn2(var1, var12.method_2966().name(), 22.0F, var10 + 5.0F, 7.2F, -1, false);
         var10 += 14.0F;
         if (var4 == null) {
            break;
         }
      }
   }
}
