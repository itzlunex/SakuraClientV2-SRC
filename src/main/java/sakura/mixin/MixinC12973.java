package sakura.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sakura.core.Hitboxes;

@Mixin({class_1297.class})
public abstract class MixinC12973 {
   @Inject(
      method = {"method_5871"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void fn7(CallbackInfoReturnable<Float> var1) {
      Hitboxes var2 = Hitboxes.field1;
      class_1297 var3 = (class_1297)(Object)this;
      if (var2 != null && var3.method_73183() == class_310.method_1551().field_1687 && var2.fn2(var3)) {
         var1.setReturnValue(var1.getReturnValueF() + (float)var2.fn77());
      }
   }
}
