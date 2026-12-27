package sakura.mixin;

import net.minecraft.class_761;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import sakura.module.Rainbow;
import sakura.util.UtilHelper3;

@Mixin({class_761.class})
public abstract class MixinC761 {
   @ModifyArg(
      method = {"method_22710"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_761;method_62204(Lnet/minecraft/class_9909;Lnet/minecraft/class_4063;Lnet/minecraft/class_243;JFIF)V"
      ),
      index = 5
   )
   private int fn16(int var1) {
      return !Rainbow.fn143() ? var1 : UtilHelper3.fn1(var1, 0.25F, 0.55F);
   }
}
