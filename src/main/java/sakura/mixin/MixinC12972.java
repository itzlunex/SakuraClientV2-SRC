package sakura.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_2246;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sakura.SakuraClient;
import sakura.module.AntiWeb;
import sakura.ui.CombatTargetTracker;

@Mixin(
   value = {class_1297.class},
   remap = false
)
public abstract class MixinC12972 {
   @Inject(
      method = {"method_5844"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void fn1(class_2680 var1, class_243 var2, CallbackInfo var3) {
      if ((Object)this == class_310.method_1551().field_1724
         && var1.method_27852(class_2246.field_10343)
         && CombatTargetTracker.fn86(SakuraClient.str2) instanceof AntiWeb var4
         && var4.fn326()) {
         var3.cancel();
      }
   }

   @ModifyVariable(
      method = {"method_5844"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private class_243 fn1(class_243 var1, class_2680 var2, class_243 var3) {
      return (Object)this == class_310.method_1551().field_1724
            && var2.method_27852(class_2246.field_10343)
            && CombatTargetTracker.fn86(SakuraClient.str2) instanceof AntiWeb var4
         ? var4.fn8(var1)
         : var1;
   }
}
