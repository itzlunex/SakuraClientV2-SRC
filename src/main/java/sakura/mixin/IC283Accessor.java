package sakura.mixin;

import com.mojang.blaze3d.buffers.GpuBuffer;
import java.util.Map;
import net.minecraft.class_283;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_283.class})
public interface IC283Accessor {
   @Accessor("field_60123")
   Map<String, GpuBuffer> IllllllIlIIllIIlII();
}
