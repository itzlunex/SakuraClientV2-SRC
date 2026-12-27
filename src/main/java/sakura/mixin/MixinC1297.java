package sakura.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import sakura.SakuraClient;
import sakura.module.Velocity;
import sakura.ui.CombatTargetTracker;

@Mixin(
   value = {class_1297.class},
   remap = false
)
public abstract class MixinC1297 {
   @ModifyVariable(
      method = {"method_5750"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private class_243 fn1(class_243 var1) {
      class_746 var2 = class_310.method_1551().field_1724;
      return (Object)this == var2 && var2 != null && CombatTargetTracker.fn86(SakuraClient.str22) instanceof Velocity var3 ? var3.fn3(var2.method_18798(), var1) : var1;
   }
}
