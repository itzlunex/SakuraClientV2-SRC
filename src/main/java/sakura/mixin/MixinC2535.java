package sakura.mixin;

import io.netty.channel.ChannelFutureListener;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sakura.module.CombatModule;

@Mixin({class_2535.class})
public abstract class MixinC2535 {
   @Inject(
      method = {"method_52906"},
      at = {@At("HEAD")},
      cancellable = true,
      remap = false
   )
   private void fn1(class_2596<?> var1, ChannelFutureListener var2, boolean var3, CallbackInfo var4) {
      if (var2 == null && CombatModule.fn2((class_2535)(Object)this, var1)) {
         var4.cancel();
      }
   }
}
