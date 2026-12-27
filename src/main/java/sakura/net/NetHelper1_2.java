package sakura.net;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import net.minecraft.class_10799;
import net.minecraft.class_12137;
import net.minecraft.class_12247;
import net.minecraft.class_1921;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import java.lang.reflect.Method;
import sakura.math.SakuraBootstrap;

public final class NetHelper1_2 {
   public static final class_2960 mcObj1;
   public static final class_2960 mcObj2;
   public static final RenderPipeline field1;
   public static final RenderPipeline field2;
   public static final RenderPipeline field3;
   public static final RenderPipeline field4;
   public static final RenderPipeline field5;
   public static final RenderPipeline field6;
   public static final RenderPipeline field7;
   public static final RenderPipeline field8;
   public static final class_1921 mcObj3;
   public static final class_1921 mcObj4;
   public static final class_2960 mcObj5;
   public static final class_1921 mcObj6;
   public static final class_1921 mcObj7;
   public static final class_1921 mcObj8;
   public static final class_1921 mcObj9;
   public static final class_1921 mcObj10;

   private NetHelper1_2() {
   }

   public static class_12137 fn650() {
      return RenderSystem.getSamplerCache().method_75293(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, false);
   }

   public static class_12137 fn651() {
      return RenderSystem.getSamplerCache().method_75293(AddressMode.REPEAT, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, false);
   }

   private static Snippet fn_snippet(String name) {
      try {
         java.lang.reflect.Field f = class_10799.class.getDeclaredField(name);
         f.setAccessible(true);
         return (Snippet)f.get(null);
      } catch (ReflectiveOperationException e) {
         throw new RuntimeException(e);
      }
   }

   private static RenderPipeline fn8(String var0, String var1) {
      Builder var2 = RenderPipeline.builder(new Snippet[]{fn_snippet("field_60125")})
         .withLocation(SakuraBootstrap.fn91("pipeline/" + var0))
         .withVertexShader(SakuraBootstrap.fn91("core/rrect"))
         .withFragmentShader(SakuraBootstrap.fn91("core/rrect"))
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(class_290.field_20888, class_5596.field_27382)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST);
      if (var1 != null) {
         var2.withShaderDefine(var1);
      }

      return var2.build();
   }

   private static RenderPipeline fn1(String var0, BlendFunction var1) {
      return RenderPipeline.builder(new Snippet[]{fn_snippet("field_60125")})
         .withLocation(SakuraBootstrap.fn91("pipeline/" + var0))
         .withVertexShader("core/position_tex_color")
         .withFragmentShader("core/position_tex_color")
         .withSampler("Sampler0")
         .withBlend(var1)
         .withVertexFormat(class_290.field_1575, class_5596.field_27382)
         .withCull(false)
         .withDepthWrite(false)
         .withDepthTestFunction(var0.startsWith("overlay_") ? DepthTestFunction.NO_DEPTH_TEST : DepthTestFunction.LEQUAL_DEPTH_TEST)
         .build();
   }

   private static RenderPipeline fn2(String var0, BlendFunction var1) {
      return RenderPipeline.builder(new Snippet[]{fn_snippet("field_60125")})
         .withLocation(SakuraBootstrap.fn91("pipeline/" + var0))
         .withVertexShader("core/position_color")
         .withFragmentShader("core/position_color")
         .withBlend(var1)
         .withVertexFormat(class_290.field_1576, class_5596.field_27382)
         .withCull(false)
         .withDepthWrite(false)
         .withDepthTestFunction(var0.startsWith("overlay_") ? DepthTestFunction.NO_DEPTH_TEST : DepthTestFunction.LEQUAL_DEPTH_TEST)
         .build();
   }

   static {
      long var1 = 6529345236394390267L;
      long[] var0 = new long[2];
      int var4 = 0;
      String var5 = ";¤õ¨\u0007,2ûi\u0018®\u0018\u0007,2û";
      int var6 = ";¤õ¨\u0007,2ûi\u0018®\u0018\u0007,2û".length();
      int var3 = 0;
      do {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var10001 = var4++;
         long var10004 = (
               (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L
            )
            ^ var1;
         byte var10003 = -1;
         var0[var10001] = var10004;
      } while (var3 < var6);

      mcObj1 = SakuraBootstrap.fn91("textures/fx/atlas.png");
      mcObj2 = SakuraBootstrap.fn91("textures/gui/icons.png");
      field1 = fn8("gui_rrect", null);
      field2 = fn8("gui_rrect_outline", "OUTLINE");
      field3 = fn8("gui_shadow", "SHADOW");
      field4 = RenderPipeline.builder(new Snippet[]{fn_snippet("field_56864")})
         .withLocation(SakuraBootstrap.fn91("pipeline/gui_tex_add"))
         .withBlend(BlendFunction.LIGHTNING)
         .build();
      field5 = fn1("world_tex_add", BlendFunction.LIGHTNING);
      field6 = fn1("world_tex_soft", BlendFunction.TRANSLUCENT);
      field7 = fn2("world_color_add", BlendFunction.LIGHTNING);
      field8 = fn2("world_color_soft", BlendFunction.TRANSLUCENT);
      mcObj3 = fn_renderLayer(
         "sakura_fx_add",
         class_12247.method_75927(field5).method_76560("Sampler0", mcObj1, NetHelper1_2::fn650).method_75937().method_75929((int)var0[1]).method_75938()
      );
      mcObj4 = fn_renderLayer(
         "sakura_fx_soft",
         class_12247.method_75927(field6).method_76560("Sampler0", mcObj1, NetHelper1_2::fn650).method_75937().method_75929((int)var0[0]).method_75938()
      );
      mcObj5 = SakuraBootstrap.fn91("textures/fx/aurora.png");
      mcObj6 = fn_renderLayer(
         "sakura_aurora",
         class_12247.method_75927(field5).method_76560("Sampler0", mcObj5, NetHelper1_2::fn651).method_75937().method_75929((int)var0[0]).method_75938()
      );
      mcObj7 = fn_renderLayer("sakura_color_add", class_12247.method_75927(field7).method_75937().method_75929((int)var0[0]).method_75938());
      mcObj8 = fn_renderLayer("sakura_color_soft", class_12247.method_75927(field8).method_75937().method_75929((int)var0[0]).method_75938());
      mcObj9 = fn_renderLayer(
         "sakura_overlay", class_12247.method_75927(fn2("overlay_ring", BlendFunction.TRANSLUCENT)).method_75937().method_75929((int)var0[0]).method_75938()
      );
      mcObj10 = fn_renderLayer(
         "sakura_flakes",
         class_12247.method_75927(fn1("overlay_flakes", BlendFunction.TRANSLUCENT))
            .method_76560("Sampler0", mcObj1, NetHelper1_2::fn650)
            .method_75937()
            .method_75929((int)var0[0])
            .method_75938()
      );
   }

   private static class_1921 fn_renderLayer(String name, class_12247 setup) {
      try {
         Method m = class_1921.class.getDeclaredMethod("method_75940", String.class, class_12247.class);
         m.setAccessible(true);
         return (class_1921)m.invoke(null, name, setup);
      } catch (ReflectiveOperationException e) {
         throw new RuntimeException(e);
      }
   }
}
