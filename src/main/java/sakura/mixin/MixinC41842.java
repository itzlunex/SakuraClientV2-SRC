package sakura.mixin;

import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import sakura.module.Camera;

@Mixin({class_4184.class})
public abstract class MixinC41842 {
   @ModifyArg(
      method = {"method_19321"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4184;method_19318(F)F"
      )
   )
   private float fn16(float var1) {
      return Camera.fn20(var1);
   }
}
