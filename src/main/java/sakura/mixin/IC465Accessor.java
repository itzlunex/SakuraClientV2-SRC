package sakura.mixin;

import net.minecraft.class_1735;
import net.minecraft.class_465;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(
   value = {class_465.class},
   remap = false
)
public interface IC465Accessor {
   @Accessor("field_2787")
   void IlIIIIIIIIlllllIIl(class_1735 var1);

   @Accessor("field_2776")
   int IlllllIIlllIIllIll();

   @Accessor("field_2800")
   int IlIIIllllllllIIIII();
}
