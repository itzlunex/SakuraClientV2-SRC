package sakura.mixin;

import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sakura.module.Freecam;
import sakura.ui.CombatTargetTracker;
import sakura.ui.ProfileSyncManager;

@Mixin(
   value = {class_310.class},
   remap = false
)
public class MixinC310 {
   private boolean flag1;

   @Inject(
      method = {"method_1574"},
      at = {@At("HEAD")}
   )
   private void fn5(CallbackInfo var1) {
      ProfileSyncManager.fn574();
   }

   @Inject(
      method = {"method_1508"},
      at = {@At("HEAD")}
   )
   private void fn6(CallbackInfo var1) {
      CombatTargetTracker.fn602();
   }

   @Inject(
      method = {"method_1536"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void fn3(CallbackInfoReturnable<Boolean> var1) {
      class_310 var2 = class_310.method_1551();
      if (!CombatTargetTracker.fn598() || CombatTargetTracker.fn591() && var2.field_1765 instanceof class_3965 || CombatTargetTracker.fn599()) {
         var1.setReturnValue(false);
      } else if (var2.field_1724 != null && var2.field_1765 instanceof class_3966 var3 && !CombatTargetTracker.fn2(var2.field_1724, var3.method_17782())) {
         var1.setReturnValue(false);
      }
   }

   @Inject(
      method = {"method_1583"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void fn7(CallbackInfo var1) {
      if (Freecam.fn255()) {
         var1.cancel();
      }
   }

   @Inject(
      method = {"method_1590"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void fn1(boolean var1, CallbackInfo var2) {
      boolean var3 = CombatTargetTracker.fn591();
      if (var3) {
         class_636 var4 = class_310.method_1551().field_1761;
         if (!this.flag1 && var4 != null) {
            var4.method_2925();
         }

         var2.cancel();
      }

      this.flag1 = var3;
   }
}
