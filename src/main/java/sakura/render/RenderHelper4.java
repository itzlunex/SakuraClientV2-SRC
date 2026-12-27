package sakura.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_4587;
import net.minecraft.class_9801;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;
import sakura.module.Module;
import sakura.module.ModuleHelper85;

public final class RenderHelper4 {
   private static GpuBuffer field1;
   private GpuTextureView field2;
   private GpuTextureView field3;
   private RenderPipeline field4;
   private RenderHelper13 field5;
   private Matrix4f field6;
   private String str1;
   private GpuTextureView field7;
   private class_12137 mcObj1;
   private static final long longVal1;

   public static void fn666() {
      Module[] var0 = LyricsRenderEngine.fn693();
      GpuBuffer var10000 = field1;
      if (var0 == null) {
         if (field1 == null) {
            return;
         }

         var10000 = field1;
      }

      var10000.close();
      field1 = null;
   }

   public static RenderHelper4 fn667() {
      return new RenderHelper4();
   }

   public RenderHelper4 fn1(class_276 var1) {
      return this.fn1(var1.method_71639(), var1.method_71640());
   }

   public RenderHelper4 fn1(GpuTextureView var1, GpuTextureView var2) {
      this.field2 = var1;
      this.field3 = var2;
      return this;
   }

   public RenderHelper4 fn1(RenderPipeline var1) {
      this.field4 = var1;
      return this;
   }

   public RenderHelper4 fn1(RenderHelper13 var1, class_4587 var2) {
      this.field5 = var1;
      this.field6 = new Matrix4f(RenderSystem.getModelViewStack()).mul(var2.method_23760().method_23761());
      return this;
   }

   public RenderHelper4 fn1(String var1, GpuTextureView var2, class_12137 var3) {
      this.str1 = var1;
      this.field7 = var2;
      this.mcObj1 = var3;
      return this;
   }

   public void fn668() {
      this.field5.fn697();
      int var2 = this.field5.fn700();
      if (var2 == 0) {
         return;
      }
      class_287 var3 = class_289.method_1348().method_60827(this.field4.getVertexFormatMode(), this.field4.getVertexFormat());
      this.field5.fn1(var3, true);
      CommandEncoder var4 = RenderSystem.getDevice().createCommandEncoder();
      if (field1 == null) {
         field1 = RenderSystem.getDevice().createBuffer(() -> "Sakura MeshData", 136, longVal1);
      }
      try (MemoryStack var5 = MemoryStack.stackPush();
           class_9801 var6 = var3.method_60800()) {
         ByteBuffer var7 = var5.malloc(128);
         ModuleHelper85.field1.get(0, var7);
         this.field6.get(64, var7);
         var4.writeToBuffer(field1.slice(), var7);
         GpuBuffer var8 = this.field4.getVertexFormat().uploadImmediateVertexBuffer(var6.method_60818());
         try (RenderPass var9 = var4.createRenderPass(() -> "Sakura RenderPass", this.field2, OptionalInt.empty(), this.field3, OptionalDouble.empty())) {
            var9.setPipeline(this.field4);
            var9.setUniform("MeshData", field1);
            var9.bindTexture(this.str1, this.field7, this.mcObj1);
            var9.setVertexBuffer(0, var8);
            var9.draw(0, var2);
         }
      }
   }

   private static Throwable fn23(Throwable var0) {
      return var0;
   }

   static {
      long var0 = 1508054853078180709L;
      long var10002 = 1508054853078180837L ^ var0;
      byte var10001 = -1;
      longVal1 = var10002;
   }
}
