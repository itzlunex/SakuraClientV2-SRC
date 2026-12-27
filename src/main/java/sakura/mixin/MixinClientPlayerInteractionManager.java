package sakura.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sakura.core.CoreHelper14;
import sakura.module.AutoChatter;

@Mixin(
   targets = {"net/minecraft/class_636"},
   remap = false
)
public abstract class MixinClientPlayerInteractionManager {
   private static long longVal1;

   @Inject(
      method = {"method_2918"},
      at = {@At("HEAD")},
      remap = false
   )
   private void fn1(class_1657 var1, class_1297 var2, CallbackInfo var3) {
      if (var1 instanceof class_746 && var2 instanceof class_1657 && !(var2 instanceof class_746)) {
         AutoChatter var4 = AutoChatter.fn264();
         if (var4 != null && var4.fn268() && var4.fn265()) {
            long var5 = System.currentTimeMillis();
            if (var5 - longVal1 >= var4.fn267()) {
               String var7 = var4.fn266();
               if (var7 != null && !var7.trim().isEmpty()) {
                  CoreHelper14.fn18(var7);
                  longVal1 = var5;
               }
            }
         }
      }
   }
}
