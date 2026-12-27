package sakura.mixin;

import net.minecraft.class_757;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sakura.ui.ProfileSyncManager;

@Mixin(
   value = {class_757.class},
   remap = false
)
public class MixinC7572 {
   @Inject(
      method = {"method_3192"},
      at = {@At("HEAD")}
   )
   private void fn4(class_9779 var1, boolean var2, CallbackInfo var3) {
      ProfileSyncManager.fn575();
   }
}
