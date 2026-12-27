package sakura.mixin;

import java.util.Optional;
import net.minecraft.class_243;
import net.minecraft.class_2664;
import net.minecraft.class_310;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import sakura.SakuraClient;
import sakura.module.Velocity;
import sakura.ui.CombatTargetTracker;

@Mixin(
   value = {class_634.class},
   remap = false
)
public class MixinC634 {
   @Redirect(
      method = {"method_11124"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2664;comp_2884()Ljava/util/Optional;"
      )
   )
   private Optional<class_243> fn1(class_2664 var1) {
      Optional<class_243> var2 = var1.comp_2884();
      return class_310.method_1551().field_1724 != null && CombatTargetTracker.fn86(SakuraClient.str22) instanceof Velocity var3 ? var2.map(var3::fn4) : var2;
   }
}
