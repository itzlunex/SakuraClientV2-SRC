package sakura.render;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_12137;

public final class RenderHelper7 extends class_1043 {
   private final class_12137 mcObj1 = RenderSystem.getSamplerCache()
      .method_75293(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, false);

   public RenderHelper7(String var1, class_1011 var2) {
      super(() -> var1, var2);
   }

   public class_12137 method_75484() {
      return this.mcObj1;
   }
}
