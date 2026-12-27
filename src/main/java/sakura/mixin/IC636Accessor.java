package sakura.mixin;

import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(
   value = {class_636.class},
   remap = false
)
public interface IC636Accessor {
   @Invoker(
      value = "method_2911",
      remap = false
   )
   void IllllIIIlllIIIlIll();
}
