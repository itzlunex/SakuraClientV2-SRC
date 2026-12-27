package sakura.mixin;

import net.minecraft.class_304;
import net.minecraft.class_3675.class_306;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(
   value = {class_304.class},
   remap = false
)
public interface IC304Accessor {
   @Accessor("field_1655")
   class_306 IlllIIIIllllIIllll();
}
