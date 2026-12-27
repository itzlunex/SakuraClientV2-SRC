package sakura.mixin;

import net.minecraft.class_1113;
import net.minecraft.class_1144;
import net.minecraft.class_1140.class_11518;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sakura.core.LyricsHud;

@Mixin({class_1144.class})
public abstract class MixinC1144 {
   @Inject(
      method = {"method_4873(Lnet/minecraft/class_1113;)Lnet/minecraft/class_1140$class_11518;"},
      at = {@At("HEAD")}
   )
   private void fn1(class_1113 var1, CallbackInfoReturnable<class_11518> var2) {
      LyricsHud.fn1(var1.method_4775());
   }

   @Inject(
      method = {"method_4872(Lnet/minecraft/class_1113;I)V"},
      at = {@At("HEAD")}
   )
   private void fn1(class_1113 var1, int var2, CallbackInfo var3) {
      LyricsHud.fn1(var1.method_4775());
   }
}
