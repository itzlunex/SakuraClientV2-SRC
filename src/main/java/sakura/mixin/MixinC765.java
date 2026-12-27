package sakura.mixin;

import net.minecraft.class_765;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import sakura.module.FullBright;

@Mixin({class_765.class})
public abstract class MixinC765 {
   @ModifyArg(
      method = {"method_3313"},
      at = @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putFloat(F)Lcom/mojang/blaze3d/buffers/Std140Builder;",
         ordinal = 3
      )
   )
   private float fn17(float var1) {
      return FullBright.fn336() ? Math.max(var1, FullBright.fn337()) : var1;
   }

   @ModifyArg(
      method = {"method_3313"},
      at = @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putFloat(F)Lcom/mojang/blaze3d/buffers/Std140Builder;",
         ordinal = 6
      )
   )
   private float fn18(float var1) {
      return FullBright.fn335() ? Math.max(var1, 12.0F * FullBright.fn337()) : var1;
   }
}
