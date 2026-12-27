package sakura.module;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.GpuBuffer.MappedView;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import net.minecraft.class_11278;
import net.minecraft.class_276;
import net.minecraft.class_279;
import net.minecraft.class_283;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_9920;
import net.minecraft.class_9962;
import net.minecraft.class_11287.class_11295;
import net.minecraft.class_9962.class_9966;
import net.minecraft.class_9962.class_9967;
import net.minecraft.class_9962.class_9968;
import org.joml.Vector4f;
import sakura.core.Category;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.EventHelper6;
import sakura.event.NumberSetting;
import sakura.math.SakuraBootstrap;
import sakura.mixin.IC279Accessor;
import sakura.mixin.IC283Accessor;
import sakura.net.SubCategory;
import sakura.util.UtilHelper1;
import sakura.util.VulkanModCompat;

public class Shaders extends ModuleHelper27 {
   public static Shaders field1;
   private static class_11278 mcObj1;
   private final EventHelper3 field2 = this.fn1(
      new EventHelper3("Preset", "Custom", "Custom", "Cinematic", "Vaporwave", "Retro CRT", "Dream", "Noir", "Comic", "Thermal")
   );
   private final NumberSetting field3 = this.fn1(new NumberSetting("Master Mix", 1.0, 0.0, 1.0, 0.05));
   private final EventHelper2 field4 = this.fn1(new EventHelper2("Animate", true));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Exposure", 1.0, 0.0, 3.0, 0.05, "x"));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Brightness", 1.0, 0.0, 2.0, 0.05, "x"));
   private final NumberSetting field7 = this.fn1(new NumberSetting("Contrast", 1.0, 0.0, 3.0, 0.05, "x"));
   private final NumberSetting field8 = this.fn1(new NumberSetting("Contrast Pivot", 0.5, 0.0, 1.0, 0.05));
   private final NumberSetting field9 = this.fn1(new NumberSetting("Gamma", 1.0, 0.2, 3.0, 0.05));
   private final NumberSetting field10 = this.fn1(new NumberSetting("Saturation", 1.0, 0.0, 3.0, 0.05, "x"));
   private final NumberSetting field11 = this.fn1(new NumberSetting("Vibrance", 0.0, -1.0, 1.0, 0.05));
   private final NumberSetting field12 = this.fn1(new NumberSetting("Temperature", 0.0, -1.0, 1.0, 0.05));
   private final NumberSetting field13 = this.fn1(new NumberSetting("Tint (G/M)", 0.0, -1.0, 1.0, 0.05));
   private final NumberSetting field14 = this.fn1(new NumberSetting("Hue Shift", 0.0, 0.0, 360.0, 1.0, "°"));
   private final NumberSetting field15 = this.fn1(new NumberSetting("Color Tint", 0.0, 0.0, 1.0, 0.05));
   private final ColorSetting field16 = this.fn1(new ColorSetting("Tint Color", -39220, false));
   private final EventHelper2 field17 = this.fn1(new EventHelper2("Duotone", false));
   private final ColorSetting field18 = this.fn1(new ColorSetting("Duotone Shadows", -15070418, false));
   private final ColorSetting field19 = this.fn1(new ColorSetting("Duotone Highlights", -15503, false));
   private final NumberSetting field20 = this.fn1(new NumberSetting("Duotone Amount", 0.8, 0.0, 1.0, 0.05));
   private final NumberSetting field21 = this.fn1(new NumberSetting("Vignette", 0.0, 0.0, 1.0, 0.05));
   private final NumberSetting field22 = this.fn1(new NumberSetting("Vignette Roundness", 0.5, 0.0, 1.0, 0.05));
   private final NumberSetting field23 = this.fn1(new NumberSetting("Vignette Softness", 0.6, 0.05, 1.5, 0.05));
   private final NumberSetting field24 = this.fn1(new NumberSetting("Chromatic Aberration", 0.0, 0.0, 1.0, 0.05));
   private final NumberSetting field25 = this.fn1(new NumberSetting("Lens Distortion", 0.0, -1.0, 1.0, 0.05));
   private final NumberSetting field26 = this.fn1(new NumberSetting("Pixelate", 0.0, 0.0, 1.0, 0.02));
   private final NumberSetting field27 = this.fn1(new NumberSetting("Sharpen", 0.0, 0.0, 3.0, 0.05));
   private final NumberSetting field28 = this.fn1(new NumberSetting("Film Grain", 0.0, 0.0, 1.0, 0.02));
   private final NumberSetting field29 = this.fn1(new NumberSetting("Scanlines", 0.0, 0.0, 1.0, 0.05));
   private final NumberSetting field30 = this.fn1(new NumberSetting("Scanline Count", 800.0, 100.0, 2000.0, 10.0));
   private final NumberSetting field31 = this.fn1(new NumberSetting("Bloom", 0.0, 0.0, 2.0, 0.05));
   private final NumberSetting field32 = this.fn1(new NumberSetting("Bloom Threshold", 0.6, 0.0, 1.0, 0.05));
   private final NumberSetting field33 = this.fn1(new NumberSetting("Bloom Radius", 1.5, 0.5, 4.0, 0.1, "px"));
   private final NumberSetting field34 = this.fn1(new NumberSetting("Wave", 0.0, 0.0, 1.0, 0.05));
   private final NumberSetting field35 = this.fn1(new NumberSetting("Wave Frequency", 12.0, 1.0, 40.0, 1.0));
   private final NumberSetting field36 = this.fn1(new NumberSetting("Wave Speed", 1.0, 0.0, 5.0, 0.1, "x"));
   private final NumberSetting field37 = this.fn1(new NumberSetting("Posterize", 0.0, 0.0, 1.0, 0.05));
   private final NumberSetting field38 = this.fn1(new NumberSetting("Invert", 0.0, 0.0, 1.0, 0.05));
   private class_279 mcObj2;
   private GpuBuffer field39;
   private boolean flag1;
   private String str1 = "Custom";
   private static String[] arr1;
   private static String[] arr2;
   private static long longVal1;

   public Shaders() {
      super("Shaders", "Configurable post-processing for tone, color, lens effects, grain, glow and styles", Category.field2, SubCategory.field40);
      field1 = this;
      this.field16.fn1(() -> {
         Module[] var1 = Category.fn120();
         float var2;
         int var10000 = (var2 = this.field15.fn718() - 0.001F) == 0.0F ? 0 : (var2 < 0.0F ? -1 : 1);
         if (var1 != null) {
            var10000 = var10000 > 0 ? 1 : 0;
         }

         return var10000 != 0;
      });
      this.field18.fn1(this.field17::fn705);
      this.field19.fn1(this.field17::fn705);
      this.field20.fn1(this.field17::fn705);
      this.field22.fn1(() -> {
         Module[] var1 = Category.fn120();
         float var2;
         int var10000 = (var2 = this.field21.fn718() - 0.001F) == 0.0F ? 0 : (var2 < 0.0F ? -1 : 1);
         if (var1 != null) {
            var10000 = var10000 > 0 ? 1 : 0;
         }

         return var10000 != 0;
      });
      this.field23.fn1(() -> {
         Module[] var1 = Category.fn120();
         float var2;
         int var10000 = (var2 = this.field21.fn718() - 0.001F) == 0.0F ? 0 : (var2 < 0.0F ? -1 : 1);
         if (var1 != null) {
            var10000 = var10000 > 0 ? 1 : 0;
         }

         return var10000 != 0;
      });
      this.field32.fn1(() -> {
         Module[] var1 = Category.fn120();
         float var2;
         int var10000 = (var2 = this.field31.fn718() - 0.001F) == 0.0F ? 0 : (var2 < 0.0F ? -1 : 1);
         if (var1 != null) {
            var10000 = var10000 > 0 ? 1 : 0;
         }

         return var10000 != 0;
      });
      this.field33.fn1(() -> {
         Module[] var1 = Category.fn120();
         float var2;
         int var10000 = (var2 = this.field31.fn718() - 0.001F) == 0.0F ? 0 : (var2 < 0.0F ? -1 : 1);
         if (var1 != null) {
            var10000 = var10000 > 0 ? 1 : 0;
         }

         return var10000 != 0;
      });
      this.field35.fn1(() -> {
         Module[] var1 = Category.fn120();
         float var2;
         int var10000 = (var2 = this.field34.fn718() - 0.001F) == 0.0F ? 0 : (var2 < 0.0F ? -1 : 1);
         if (var1 != null) {
            var10000 = var10000 > 0 ? 1 : 0;
         }

         return var10000 != 0;
      });
      this.field36.fn1(() -> {
         Module[] var1 = Category.fn120();
         float var2;
         int var10000 = (var2 = this.field34.fn718() - 0.001F) == 0.0F ? 0 : (var2 < 0.0F ? -1 : 1);
         if (var1 != null) {
            var10000 = var10000 > 0 ? 1 : 0;
         }

         return var10000 != 0;
      });
      this.field30.fn1(() -> {
         Module[] var1 = Category.fn120();
         float var2;
         int var10000 = (var2 = this.field29.fn718() - 0.001F) == 0.0F ? 0 : (var2 < 0.0F ? -1 : 1);
         if (var1 != null) {
            var10000 = var10000 > 0 ? 1 : 0;
         }

         return var10000 != 0;
      });
   }

   @Override
   public String fn84() {
      return this.field2.fn724();
   }

   @Override
   public void fn76() {
   }

   @Override
   public void fn73() {
      this.flag1 = false;
   }

   public static void fn2(class_310 var0, class_9920 var1) {
      Module[] var10000 = Category.fn120();
      Shaders var3 = field1;
      Module[] var2 = var10000;
      Shaders var6 = var3;
      if (var2 != null) {
         if (var3 == null) {
            return;
         }

         var6 = var3;
      }

      boolean var7 = var6.fn273();
      if (var2 != null) {
         if (!var7) {
            return;
         }

         var7 = var3.flag1;
      }

      if (!var7 && var0.field_1687 != null) {
         if (!VulkanModCompat.fn67()) {
            VulkanModCompat.fn3(
               "shaders-vulkan",
               "[Sakura] Shaders are unavailable with VulkanMod because its renderer does not support the custom post-effect pipeline. Other modules remain available."
            );
            if (var2 != null) {
               return;
            }
         }

         try {
            class_276 var4 = var0.method_1522();
            if (var4 != null && var1 != null) {
               int var8 = var4.field_1482;
               if (var2 != null) {
                  if (var4.field_1482 <= 0) {
                     return;
                  }

                  var8 = var4.field_1481;
               }

               if (var8 > 0) {
                  var3.fn312();
                  var3.fn2(var0);
                  Shaders var9 = var3;
                  if (var2 != null) {
                     if (var3.mcObj2 == null) {
                        return;
                     }

                     var9 = var3;
                  }

                  if (var2 != null) {
                     if (var9.field39 == null) {
                        return;
                     }

                     var3.fn7(var4.field_1482, var4.field_1481);
                     var9 = var3;
                  }

                  var9.mcObj2.method_1258(var4, var1);
                  return;
               }
            }

            return;
         } catch (Throwable var5) {
            SakuraBootstrap.field1.error("Sakura Shaders rendering error; skipping frame", var5);
            var3.flag1 = true;
         }
      }
   }

   private void fn2(class_310 var1) {
      Module[] var2 = Category.fn120();
      Shaders var10000 = this;
      if (var2 != null) {
         if (this.mcObj2 != null) {
            return;
         }

         var10000 = this;
      }

      if (!var10000.flag1) {
         try {
            label73: {
               class_11278 var13 = mcObj1;
               if (var2 != null) {
                  if (mcObj1 != null) {
                     break label73;
                  }

                  var13 = new class_11278("sakura_shaders", 0.1F, 1000.0F, false);
               }

               mcObj1 = var13;
            }

            ArrayList var3 = new ArrayList(12);
            int var4 = 0;

            while (var4 < 12) {
               var3.add(new class_11295(new Vector4f(0.0F)));
               var4++;
               if (var2 == null) {
                  return;
               }

               if (var2 == null) {
                  break;
               }
            }

            class_9962 var12 = fn1(var3);
            class_279 var5 = class_279.method_1256(var12, var1.method_1531(), Set.of(class_279.field_53104), SakuraBootstrap.fn91("sakura_shaders"), mcObj1);
            GpuBuffer var6 = RenderSystem.getDevice().createBuffer(() -> "sakura ShaderConfig", 130, longVal1);

            for (class_283 var8 : ((IC279Accessor)var5).IllIIIlIllIlIlllII()) {
               Map var9 = ((IC283Accessor)var8).IllllllIlIIllIIlII();
               GpuBuffer var10 = (GpuBuffer)var9.get("ShaderConfig");
               if (var2 == null) {
                  return;
               }

               label53: {
                  GpuBuffer var14 = var10;
                  if (var2 != null) {
                     if (var10 == null) {
                        break label53;
                     }

                     var9.put("ShaderConfig", var6);
                     var14 = var10;
                  }

                  var14.close();
               }

               if (var2 == null) {
                  break;
               }
            }

            this.mcObj2 = var5;
            this.field39 = var6;
         } catch (Throwable var11) {
            SakuraBootstrap.field1.error("Sakura Shaders initialization error; module disabled", var11);
            this.flag1 = true;
         }
      }
   }

   private static class_9962 fn1(List var0) {
      class_2960 var1 = class_279.field_53104;
      class_2960 var2 = SakuraBootstrap.fn91(fn8(27693, -12424));
      class_9967 var3 = new class_9967(
         class_2960.method_60656("core/screenquad"),
         SakuraBootstrap.fn91("post/sakura_shaders"),
         List.of(new class_9968("In", var1, false, false)),
         var2,
         Map.of("ShaderConfig", var0)
      );
      class_9967 var4 = new class_9967(
         class_2960.method_60656("core/screenquad"),
         SakuraBootstrap.fn91("post/sakura_copy"),
         List.of(new class_9968("In", var2, false, false)),
         var1,
         Map.of()
      );
      Map var5 = Map.of(var2, new class_9966(Optional.empty(), Optional.empty(), false, 0));
      return new class_9962(var5, List.of(var3, var4));
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void fn7(int var1, int var2) {
      Module[] var3 = Category.fn120();
      Shaders var10000 = this;
      if (var3 != null) {
         if (this.field39 == null) {
            return;
         }

         var10000 = this;
      }

      float var4 = var10000.field4.fn705() ? (float)(UtilHelper1.fn19() % 3600.0) : 0.0F;
      float var5 = (float)Math.toRadians(this.field14.fn718());
      float[] var6 = fn27(this.field16.fn722());
      float[] var7 = fn27(this.field18.fn722());
      float[] var8 = fn27(this.field19.fn722());
      CommandEncoder var9 = RenderSystem.getDevice().createCommandEncoder();
      MappedView var10 = var9.mapBuffer(this.field39, false, true);

      try {
         Std140Builder var11 = Std140Builder.intoBuffer(var10.data());
         var11.putVec4(this.field5.fn718(), this.field6.fn718(), this.field7.fn718(), this.field8.fn718());
         var11.putVec4(this.field9.fn718(), this.field10.fn718(), this.field11.fn718(), this.field12.fn718());
         var11.putVec4(this.field13.fn718(), var5, this.field15.fn718(), this.field21.fn718());
         var11.putVec4(this.field22.fn718(), this.field23.fn718(), this.field24.fn718(), this.field25.fn718());
         var11.putVec4(this.field26.fn718(), this.field27.fn718(), this.field28.fn718(), this.field29.fn718());
         var11.putVec4(this.field30.fn718(), this.field31.fn718(), this.field32.fn718(), this.field33.fn718());
         var11.putVec4(this.field34.fn718(), this.field35.fn718(), this.field36.fn718(), this.field37.fn718());
         Std140Builder var17 = var11;
         float var10001 = this.field38.fn718();
         float var10002 = this.field3.fn718();
         float var10003 = this.field20.fn718();
         float var10004 = var4;
         if (var3 != null) {
            var11.putVec4(var10001, var10002, var10003, var4);
            var17 = var11;
            var10001 = var6[0];
            var10002 = var6[1];
            var10003 = var6[2];
            var10004 = this.field17.fn705() ? 1.0F : 0.0F;
         }

         var17.putVec4(var10001, var10002, var10003, var10004);
         var11.putVec4(var7[0], var7[1], var7[2], 0.0F);
         var11.putVec4(var8[0], var8[1], var8[2], 0.0F);
         var11.putVec4(var1, var2, 0.0F, 0.0F);
      } catch (Throwable var15) {
         MappedView var16 = var10;
         if (var3 != null) {
            if (var10 == null) {
               throw var15;
            }

            try {
               var16 = var10;
            } catch (Throwable var14) {
               var15.addSuppressed(var14);
               throw var15;
            }
         }

         try {
            var16.close();
         } catch (Throwable var13) {
            var15.addSuppressed(var13);
         }

         throw var15;
      }

      MappedView var18 = var10;
      if (var3 != null) {
         if (var10 == null) {
            return;
         }

         var18 = var10;
      }

      var18.close();
   }

   private static float[] fn27(int var0) {
      return new float[]{(var0 >> 16 & 0xFF) / 255.0F, (var0 >> 8 & 0xFF) / 255.0F, (var0 & 0xFF) / 255.0F};
   }

   private void fn312() {
      int var7 = 0;
      Module[] var1;
      String var6;
      label106: {
         Module[] var10000 = Category.fn120();
         String var2 = this.field2.fn724();
         var1 = var10000;
         boolean var5 = var2.equals(this.str1);
         if (var1 != null) {
            if (var5) {
               return;
            }

            this.str1 = var2;
            var6 = var2;
            if (var1 == null) {
               break label106;
            }

            var5 = var2.equals("Custom");
         }

         if (var5) {
            return;
         }

         this.fn313();
         var6 = var2;
      }

      String var3 = var6;
      byte var4 = -1;
      var7 = (byte)((byte)(var3.hashCode()));
      label62:
      if (var1 != null) {
         switch (var7) {
            case -692503587:
               var7 = (byte)((var3.equals("Cinematic")) ? 1 : 0);
               if (var1 == null) {
                  break label62;
               }

               if (var7 == 0) {
                  break;
               }

               var4 = 0;
               if (var1 != null) {
                  break;
               }
            case 334573217:
               var7 = (byte)((var3.equals("Vaporwave")) ? 1 : 0);
               if (var1 == null) {
                  break label62;
               }

               if (var7 == 0) {
                  break;
               }

               var4 = 1;
               if (var1 != null) {
                  break;
               }
            case 986273059:
               var7 = (byte)((var3.equals("Retro CRT")) ? 1 : 0);
               if (var1 == null) {
                  break label62;
               }

               if (var7 == 0) {
                  break;
               }

               var4 = 2;
               if (var1 != null) {
                  break;
               }
            case 66295779:
               var7 = (byte)((var3.equals("Dream")) ? 1 : 0);
               if (var1 == null) {
                  break label62;
               }

               if (var7 == 0) {
                  break;
               }

               var4 = 3;
               if (var1 != null) {
                  break;
               }
            case 2433738:
               var7 = (byte)((var3.equals("Noir")) ? 1 : 0);
               if (var1 == null) {
                  break label62;
               }

               if (var7 == 0) {
                  break;
               }

               var4 = 4;
               if (var1 != null) {
                  break;
               }
            case 65290811:
               var7 = (byte)((var3.equals("Comic")) ? 1 : 0);
               if (var1 == null) {
                  break label62;
               }

               if (var7 == 0) {
                  break;
               }

               var4 = 5;
               if (var1 != null) {
                  break;
               }
            case 315109239:
               var7 = (byte)((var3.equals("Thermal")) ? 1 : 0);
               if (var1 == null) {
                  break label62;
               }

               if (var7 != 0) {
                  var4 = 6;
               }
         }

         var7 = var4;
      }

      switch (var7) {
         case 0:
            this.field7.fn4(1.15);
            this.field10.fn4(0.95);
            this.field12.fn4(0.1);
            this.field13.fn4(-0.04);
            this.field21.fn4(0.4);
            this.field31.fn4(0.3);
            this.field32.fn4(0.7);
            if (var1 != null) {
               break;
            }
         case 1:
            this.field17.fn4(true);
            this.field18.fn4(-14022070);
            this.field19.fn4(-16718337);
            this.field20.fn4(0.6);
            this.field10.fn4(1.3);
            this.field14.fn4(300.0);
            this.field31.fn4(0.45);
            this.field32.fn4(0.55);
            this.field21.fn4(0.25);
            if (var1 != null) {
               break;
            }
         case 2:
            this.field29.fn4(0.5);
            this.field30.fn4(600.0);
            this.field24.fn4(0.25);
            this.field25.fn4(0.15);
            this.field21.fn4(0.5);
            this.field7.fn4(1.1);
            this.field26.fn4(0.12);
            if (var1 != null) {
               break;
            }
         case 3:
            this.field31.fn4(0.8);
            this.field32.fn4(0.45);
            this.field33.fn4(2.2);
            this.field10.fn4(1.15);
            this.field6.fn4(1.05);
            this.field21.fn4(0.3);
            this.field28.fn4(0.05);
            if (var1 != null) {
               break;
            }
         case 4:
            this.field10.fn4(0.0);
            this.field7.fn4(1.4);
            this.field21.fn4(0.6);
            this.field28.fn4(0.15);
            if (var1 != null) {
               break;
            }
         case 5:
            this.field37.fn4(0.6);
            this.field10.fn4(1.4);
            this.field27.fn4(1.2);
            this.field7.fn4(1.2);
            if (var1 != null) {
               break;
            }
         case 6:
            this.field17.fn4(true);
            this.field18.fn4(-16774566);
            this.field19.fn4(-50432);
            this.field20.fn4(1.0);
            this.field10.fn4(1.2);
            this.field7.fn4(1.15);
      }
   }

   private void fn313() {
      Module[] var10000 = Category.fn120();
      Iterator var2 = this.fn272().iterator();
      Module[] var1 = var10000;

      while (var2.hasNext()) {
         label44: {
            EventHelper6 var3 = (EventHelper6)var2.next();
            EventHelper6 var4 = var3;
            Shaders var10001 = this;
            if (var1 != null) {
               if (var3 == this.field2) {
                  break label44;
               }

               var4 = var3;
               var10001 = this;
            }

            label45: {
               if (var1 != null) {
                  if (var4 == var10001.field3) {
                     break label44;
                  }

                  var4 = var3;
                  if (var1 == null) {
                     break label45;
                  }

                  var10001 = this;
               }

               if (var4 == var10001.field4) {
                  break label44;
               }

               var4 = var3;
            }

            var4.fn704();
         }

         if (var1 == null) {
            break;
         }
      }
   }

   private static Throwable fn10(Throwable var0) {
      return var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      long[] IlIIlllIllIIlIlIII = null;
      char[] var36 = null;
      String[] var15 = new String[72];
      int var13 = 0;
      String var12 = "Ü\u0015y&\u0094´zùE\u001c\u0002×A\u0005-ß\f\u000b_\ns^¥NV¤ i@\u0080\u0004à7×c\u0004´ùê{\u0002uf\u000fÕ.\u0019Ç´\u009bÏQ<fr·\u009b×#\u00076\u0001}\u009aqù<\u0013ê¤PÏB\u0087]'Ì\u0090\u008e\u000b\u0018\u0003Þ>óð¾R:q\u0002gðÖ\u0091\u0082×\u000evðø\u0019õqH³ù{\u0090\u0091ªNBÇÌe»\u001e<¶_i\u001e\u0018{\u008c+!Ùùwó@Ï·OÇò$&k\u0011UU¶\u0089\u0000¡´\u0095ÂF$ ª êNj4µaåX\u0099ú\bÉ\u009fÑ\u000f<\u0015úè6PÑÄ\u000fÁëú\\ß\u0095\u0004|\u00adaè\u000f»7\n¬(Ø\u0012Õwãä¾½W©\n{\u0019(cì9KË\u0086I\u0011h-ö\"JdJ²ÌÌ\u007f¼îíã2Æ\u0002ý\u0085\u0096ÇC©\u0097wqêîox\f-w3Õ\u0083¦¡øë½`¢¶,\u0080£\u008fð-?C\\!xh|×\u0011Ñ%4\u0085±°Wì¿©\u0017'J3\r/\"äK«\u001e`uà¢\u0085Î±í([ï¹\fs\u0088ÒxYÙzû\u009e\u0099ado\u0002\f¥3 \u00967}9BrF¤\u009abÎ©À$v\u0012sÀ\u009e¢cÔ!:\u0006\u001cºÔR\u0095\u0084\u0080ý\u000eP+ñ\u0092\u0017\u0096\u0087\u0085>®\u0096Ð\u0001ÎúºR{64\u0014»\u0002c\u008f\u0012LÖr]Ú\u008bXO\u008er7Yý*Ó\u0097ªå\u000e-YÓ¾t\u009aSÌéå\u0091î_Ù\t\"ò\u0001Ò\u0094\u0005\u0098%Õ\n\u0081v\u0080SéOàJ¡ª\u0006é*eG¤\u0088\u0012ç\u009a_Q|IÖ\u000b\u0004,\u000bÓqÈ\tjÞö\b\u0011\u0018\u0000\u008fa®\u0007\\\u000eÁ }O\u0004\u0085q(L¯i£ñ\u0006\t\u0083@(Ä^¥ú4Ð\u0005;I\u0002\nÕ\u0007uö\u0015d|&\u009d.;>5R¨\u0007·_å³\u0010$o\u0080P Kû¾NóÈs:@Ó©\u007fÇþAn}ueyÇ8E^Ü\u0098l\u0087Üu\u000fáY\u0097<\u000b)\u0092;=\u0015\u0082.òîÕ\u000f\u0006\u0082¥s!;\u000e\u008a2Q¤ñ\u0011\u0089e\u000eÜ¼ç;®\nÑñ\u000eÃ¸²`\u0080\u0004EOF´\b9ÐÙ\u0081\u000e\u0095QÕ\t\u008eB=ÇÑúÙ\u0011L\u0013\u001fæ\u0095I¼d53µ>\u001a\u0095.\u00867Ê\u0002>÷\bíÕøá´Pg\u0092\u000e\u00869\u0088ëJ@x\u0088Ó\u009b\u009cW\u0088û\u000bk\u0016ÞÖ\u0004!\u0096Íµ1¥\b©öÎYM\u000bª_\u0005UÂì\u001eD\nÏâ\u009aª\u0005]\u0015\u0095-\b\u000eÓ'\fq\u008fc,ó\u0006\u0002l\u0012àF\tué\u008ak±ÖØxt\tÕ\u0088Ö\u00075\u000bÙ¶\u001b\fÅ\u0087à\\Næý.¥!Ó\u0093\t\u0084||\u0000ù\u0002Ü\u000eì\u0007\"\u0011DA×kl\u000e\u0010P¡\b£b-nr\u0084å_§ú\nÐp\u008d\u009a³,!U66\u0006È¬&w\u0012p\u0010\u0093S\u007f1§XáÜ[ï|äVù\u0014\u009b\u000eú\b\u0094\u0084pèæWÎVN\u0005\u0094Ä\f,QÝ\u0086é½\tE;L\u0000>\tîÕ\u00986§\u0099þ¶\u0019\bXt\u0096;¥geó\tÇÖÑ\u00818O\u0019\u000e]\u0014xëVÚáO6l\u0000éã\u0001\u0087ÂêZ\u0015ÂM\u0085\u0007Úã\u0003Ð2wB\u0005\u0081u\u0099^í\f@\u0094m±8c+\u0088F5øë\tT\u0086æÆ33\u0019±\u0003\n\u0099·\u0083k\u0089#Ä\u0082*Ã4\u0006y\u0092º\\\u001a)ü6Çjª Q¹\u0001} \u0002ÎeP×\u0091r\t\u009d\n8¼Álù)Ï=º\u0096±\f6»Ùé\u0096Ý3i§\u00adà0\u0006â7J\u008dùû\u0005ï\u0003»&®\u0007Ì¯:÷Ð\u009dC\n¬FØ]éæËY³\u0001\u0006\u0086x\u0088\r\u0019Á";
      int var14 = "Ü\u0015y&\u0094´zùE\u001c\u0002×A\u0005-ß\f\u000b_\ns^¥NV¤ i@\u0080\u0004à7×c\u0004´ùê{\u0002uf\u000fÕ.\u0019Ç´\u009bÏQ<fr·\u009b×#\u00076\u0001}\u009aqù<\u0013ê¤PÏB\u0087]'Ì\u0090\u008e\u000b\u0018\u0003Þ>óð¾R:q\u0002gðÖ\u0091\u0082×\u000evðø\u0019õqH³ù{\u0090\u0091ªNBÇÌe»\u001e<¶_i\u001e\u0018{\u008c+!Ùùwó@Ï·OÇò$&k\u0011UU¶\u0089\u0000¡´\u0095ÂF$ ª êNj4µaåX\u0099ú\bÉ\u009fÑ\u000f<\u0015úè6PÑÄ\u000fÁëú\\ß\u0095\u0004|\u00adaè\u000f»7\n¬(Ø\u0012Õwãä¾½W©\n{\u0019(cì9KË\u0086I\u0011h-ö\"JdJ²ÌÌ\u007f¼îíã2Æ\u0002ý\u0085\u0096ÇC©\u0097wqêîox\f-w3Õ\u0083¦¡øë½`¢¶,\u0080£\u008fð-?C\\!xh|×\u0011Ñ%4\u0085±°Wì¿©\u0017'J3\r/\"äK«\u001e`uà¢\u0085Î±í([ï¹\fs\u0088ÒxYÙzû\u009e\u0099ado\u0002\f¥3 \u00967}9BrF¤\u009abÎ©À$v\u0012sÀ\u009e¢cÔ!:\u0006\u001cºÔR\u0095\u0084\u0080ý\u000eP+ñ\u0092\u0017\u0096\u0087\u0085>®\u0096Ð\u0001ÎúºR{64\u0014»\u0002c\u008f\u0012LÖr]Ú\u008bXO\u008er7Yý*Ó\u0097ªå\u000e-YÓ¾t\u009aSÌéå\u0091î_Ù\t\"ò\u0001Ò\u0094\u0005\u0098%Õ\n\u0081v\u0080SéOàJ¡ª\u0006é*eG¤\u0088\u0012ç\u009a_Q|IÖ\u000b\u0004,\u000bÓqÈ\tjÞö\b\u0011\u0018\u0000\u008fa®\u0007\\\u000eÁ }O\u0004\u0085q(L¯i£ñ\u0006\t\u0083@(Ä^¥ú4Ð\u0005;I\u0002\nÕ\u0007uö\u0015d|&\u009d.;>5R¨\u0007·_å³\u0010$o\u0080P Kû¾NóÈs:@Ó©\u007fÇþAn}ueyÇ8E^Ü\u0098l\u0087Üu\u000fáY\u0097<\u000b)\u0092;=\u0015\u0082.òîÕ\u000f\u0006\u0082¥s!;\u000e\u008a2Q¤ñ\u0011\u0089e\u000eÜ¼ç;®\nÑñ\u000eÃ¸²`\u0080\u0004EOF´\b9ÐÙ\u0081\u000e\u0095QÕ\t\u008eB=ÇÑúÙ\u0011L\u0013\u001fæ\u0095I¼d53µ>\u001a\u0095.\u00867Ê\u0002>÷\bíÕøá´Pg\u0092\u000e\u00869\u0088ëJ@x\u0088Ó\u009b\u009cW\u0088û\u000bk\u0016ÞÖ\u0004!\u0096Íµ1¥\b©öÎYM\u000bª_\u0005UÂì\u001eD\nÏâ\u009aª\u0005]\u0015\u0095-\b\u000eÓ'\fq\u008fc,ó\u0006\u0002l\u0012àF\tué\u008ak±ÖØxt\tÕ\u0088Ö\u00075\u000bÙ¶\u001b\fÅ\u0087à\\Næý.¥!Ó\u0093\t\u0084||\u0000ù\u0002Ü\u000eì\u0007\"\u0011DA×kl\u000e\u0010P¡\b£b-nr\u0084å_§ú\nÐp\u008d\u009a³,!U66\u0006È¬&w\u0012p\u0010\u0093S\u007f1§XáÜ[ï|äVù\u0014\u009b\u000eú\b\u0094\u0084pèæWÎVN\u0005\u0094Ä\f,QÝ\u0086é½\tE;L\u0000>\tîÕ\u00986§\u0099þ¶\u0019\bXt\u0096;¥geó\tÇÖÑ\u00818O\u0019\u000e]\u0014xëVÚáO6l\u0000éã\u0001\u0087ÂêZ\u0015ÂM\u0085\u0007Úã\u0003Ð2wB\u0005\u0081u\u0099^í\f@\u0094m±8c+\u0088F5øë\tT\u0086æÆ33\u0019±\u0003\n\u0099·\u0083k\u0089#Ä\u0082*Ã4\u0006y\u0092º\\\u001a)ü6Çjª Q¹\u0001} \u0002ÎeP×\u0091r\t\u009d\n8¼Álù)Ï=º\u0096±\f6»Ùé\u0096Ý3i§\u00adà0\u0006â7J\u008dùû\u0005ï\u0003»&®\u0007Ì¯:÷Ð\u009dC\n¬FØ]éæËY³\u0001\u0006\u0086x\u0088\r\u0019Á"
         .length();
      char var11 = '\n';
      int var19 = -1;

      label70:
      while (true) {
         byte var10000 = 57;
         String var10001 = var12.substring(++var19, var19 + var11);
         byte var10002 = -1;

         while (true) {
            label65: {
               char[] var43 = var10001.toCharArray();
               int var10004 = var43.length;
               int var16 = 0;
               int var46 = var10000;
               var36 = var43;
               int var26 = var10004;
               int var53;
               char[] var59;
               int var10006;
               if (var10004 <= 1) {
                  var59 = var43;
                  var53 = var10000;
                  var10006 = var16;
               } else {
                  var46 = var10000;
                  var26 = var10004;
                  if (var10004 <= var16) {
                     break label65;
                  }

                  var59 = var43;
                  var53 = var10000;
                  var10006 = var16;
               }

               while (true) {
                  var59[var10006] = (char)(var59[var10006] ^ var53 ^ switch (var16 % 7) {
                     case 0 -> 122;
                     case 1 -> 108;
                     case 2 -> 81;
                     case 3 -> 62;
                     case 4 -> 78;
                     case 5 -> 46;
                     default -> 105;
                  });
                  var16++;
                  if (var46 == 0) {
                     var10006 = var46;
                     var59 = var36;
                     var53 = var46;
                  } else {
                     if (var26 <= var16) {
                        break;
                     }

                     var59 = var36;
                     var53 = var46;
                     var10006 = var16;
                  }
               }
            }

            String var48 = new String(var36).intern();
            switch (var10002) {
               case 0:
                  var15[var13++] = var48;
                  if ((var19 += var11) >= var14) {
                     arr1 = var15;
                     arr2 = new String[72];
                     long var2 = 1466896496445100651L;
                     long[] var8 = new long[18];
                     int var5 = 0;
                     String var6 = "!5À¦ñó\u008d(C\u0088*=<cbso\u0005#G\u008dmµÝV\u00ad\u00964\tû\u001b\u008b\u001aW¦çóÀèfa\"ö\u0003hñÿO¹ñª\u000eP\u0013Ø\u0088ªi¥Q1±ÄÃÞê\u0014\n\u00ad(´ü%\u0016éÆ\u009aä±´·fÿ\u0007Ò[\u008c\u009cú&MÄ\u001di>\u009aõv¸¿n)JÇð\u0083íhä\u0097>ÐMÙj/\u001f\u0015Ò\u001fMè\u0003\u000bîo\u001aÿ";
                     int var7 = "!5À¦ñó\u008d(C\u0088*=<cbso\u0005#G\u008dmµÝV\u00ad\u00964\tû\u001b\u008b\u001aW¦çóÀèfa\"ö\u0003hñÿO¹ñª\u000eP\u0013Ø\u0088ªi¥Q1±ÄÃÞê\u0014\n\u00ad(´ü%\u0016éÆ\u009aä±´·fÿ\u0007Ò[\u008c\u009cú&MÄ\u001di>\u009aõv¸¿n)JÇð\u0083íhä\u0097>ÐMÙj/\u001f\u0015Ò\u001fMè\u0003\u000bîo\u001aÿ"
                        .length();
                     int var4 = 0;
                     label44:
                     while (true) {
                        int var28 = var4;
                        var4 += 8;
                        byte[] var9 = var6.substring(var28, var4).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var21 = var8;
                        int var29 = var5++;
                        long var40 = (var9[0] & 255L) << 56
                           | (var9[1] & 255L) << 48
                           | (var9[2] & 255L) << 40
                           | (var9[3] & 255L) << 32
                           | (var9[4] & 255L) << 24
                           | (var9[5] & 255L) << 16
                           | (var9[6] & 255L) << 8
                           | var9[7] & 255L;
                        byte var49 = -1;

                        while (true) {
                           long var58 = var40 ^ var2;
                           switch (var49) {
                              case 0:
                                 var21[var29] = var58;
                                 if (var4 >= var7) {
                                    IlIIlllIllIIlIlIII = var8;

                                    long var0 = 7890843463985827331L;
                                    long var42 = 7890843463985827523L ^ var0;
                                    byte var31 = -1;
                                    longVal1 = var42;
                                    break label999;
                                 }
                                 break;
                              default:
                                 var21[var29] = var58;
                                 if (var4 < var7) {
                                    continue label44;
                                 }

                                 var6 = "\u0003|drD\u000f\u0001\\º\u0099§\u0081I$ï\u001e";
                                 var7 = "\u0003|drD\u000f\u0001\\º\u0099§\u0081I$ï\u001e".length();
                                 var4 = 0;
                           }

                           int var30 = var4;
                           var4 += 8;
                           var9 = var6.substring(var30, var4).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var21 = var8;
                           var29 = var5++;
                           var40 = (var9[0] & 255L) << 56
                              | (var9[1] & 255L) << 48
                              | (var9[2] & 255L) << 40
                              | (var9[3] & 255L) << 32
                              | (var9[4] & 255L) << 24
                              | (var9[5] & 255L) << 16
                              | (var9[6] & 255L) << 8
                              | var9[7] & 255L;
                           var49 = 0;
                        }
                     }
                  }

                  var11 = var12.charAt(var19);
                  break;
               default:
                  var15[var13++] = var48;
                  if ((var19 += var11) < var14) {
                     var11 = var12.charAt(var19);
                     continue label70;
                  }

                  var12 = "\u0096E\u009e\u0006\u0080zª\u0005\u0096ù\u0004¦O";
                  var14 = "\u0096E\u009e\u0006\u0080zª\u0005\u0096ù\u0004¦O".length();
                  var11 = 7;
                  var19 = -1;
            }

            var10000 = 66;
            var10001 = var12.substring(++var19, var19 + var11);
            var10002 = 0;
         }
      }
         }
   }

   private static String fn8(int var0, int var1) {
      int var2 = (var0 ^ 27688) & 65535;
      if (arr2[var2] == null) {
         char[] var3 = arr1[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 248;
            case 1 -> 107;
            case 2 -> 165;
            case 3 -> 215;
            case 4 -> 184;
            case 5 -> 145;
            case 6 -> 83;
            case 7 -> 241;
            case 8 -> 94;
            case 9 -> 202;
            case 10 -> 166;
            case 11 -> 42;
            case 12 -> 88;
            case 13 -> 85;
            case 14 -> 62;
            case 15 -> 170;
            case 16 -> 112;
            case 17 -> 126;
            case 18 -> 179;
            case 19 -> 57;
            case 20 -> 46;
            case 21 -> 243;
            case 22 -> 38;
            case 23 -> 0;
            case 24 -> 172;
            case 25 -> 90;
            case 26 -> 159;
            case 27 -> 61;
            case 28 -> 186;
            case 29 -> 53;
            case 30 -> 199;
            case 31 -> 229;
            case 32 -> 77;
            case 33 -> 47;
            case 34 -> 101;
            case 35 -> 181;
            case 36 -> 121;
            case 37 -> 131;
            case 38 -> 115;
            case 39 -> 221;
            case 40 -> 39;
            case 41 -> 4;
            case 42 -> 162;
            case 43 -> 238;
            case 44 -> 252;
            case 45 -> 212;
            case 46 -> 58;
            case 47 -> 216;
            case 48 -> 98;
            case 49 -> 43;
            case 50 -> 13;
            case 51 -> 2;
            case 52 -> 5;
            case 53 -> 99;
            case 54 -> 82;
            case 55 -> 167;
            case 56 -> 95;
            case 57 -> 72;
            case 58 -> 103;
            case 59 -> 205;
            case 60 -> 192;
            case 61 -> 29;
            case 62 -> 74;
            case 63 -> 120;
            case 64 -> 127;
            case 65 -> 123;
            case 66 -> 132;
            case 67 -> 56;
            case 68 -> 161;
            case 69 -> 27;
            case 70 -> 173;
            case 71 -> 67;
            case 72 -> 45;
            case 73 -> 214;
            case 74 -> 21;
            case 75 -> 71;
            case 76 -> 253;
            case 77 -> 226;
            case 78 -> 185;
            case 79 -> 89;
            case 80 -> 168;
            case 81 -> 117;
            case 82 -> 189;
            case 83 -> 17;
            case 84 -> 128;
            case 85 -> 249;
            case 86 -> 247;
            case 87 -> 222;
            case 88 -> 3;
            case 89 -> 151;
            case 90 -> 237;
            case 91 -> 11;
            case 92 -> 6;
            case 93 -> 231;
            case 94 -> 146;
            case 95 -> 87;
            case 96 -> 149;
            case 97 -> 41;
            case 98 -> 183;
            case 99 -> 255;
            case 100 -> 111;
            case 101 -> 93;
            case 102 -> 148;
            case 103 -> 152;
            case 104 -> 157;
            case 105 -> 33;
            case 106 -> 91;
            case 107 -> 164;
            case 108 -> 182;
            case 109 -> 239;
            case 110 -> 129;
            case 111 -> 210;
            case 112 -> 156;
            case 113 -> 175;
            case 114 -> 10;
            case 115 -> 20;
            case 116 -> 193;
            case 117 -> 69;
            case 118 -> 26;
            case 119 -> 203;
            case 120 -> 251;
            case 121 -> 68;
            case 122 -> 84;
            case 123 -> 65;
            case 124 -> 100;
            case 125 -> 196;
            case 126 -> 155;
            case 127 -> 133;
            case 128 -> 134;
            case 129 -> 200;
            case 130 -> 22;
            case 131 -> 8;
            case 132 -> 207;
            case 133 -> 113;
            case 134 -> 63;
            case 135 -> 81;
            case 136 -> 174;
            case 137 -> 60;
            case 138 -> 54;
            case 139 -> 25;
            case 140 -> 80;
            case 141 -> 104;
            case 142 -> 79;
            case 143 -> 219;
            case 144 -> 236;
            case 145 -> 230;
            case 146 -> 12;
            case 147 -> 240;
            case 148 -> 109;
            case 149 -> 125;
            case 150 -> 96;
            case 151 -> 50;
            case 152 -> 178;
            case 153 -> 66;
            case 154 -> 180;
            case 155 -> 44;
            case 156 -> 176;
            case 157 -> 36;
            case 158 -> 233;
            case 159 -> 136;
            case 160 -> 201;
            case 161 -> 213;
            case 162 -> 235;
            case 163 -> 24;
            case 164 -> 225;
            case 165 -> 34;
            case 166 -> 108;
            case 167 -> 190;
            case 168 -> 75;
            case 169 -> 242;
            case 170 -> 209;
            case 171 -> 160;
            case 172 -> 140;
            case 173 -> 18;
            case 174 -> 158;
            case 175 -> 197;
            case 176 -> 64;
            case 177 -> 119;
            case 178 -> 153;
            case 179 -> 142;
            case 180 -> 224;
            case 181 -> 139;
            case 182 -> 7;
            case 183 -> 73;
            case 184 -> 35;
            case 185 -> 116;
            case 186 -> 76;
            case 187 -> 110;
            case 188 -> 105;
            case 189 -> 218;
            case 190 -> 23;
            case 191 -> 114;
            case 192 -> 78;
            case 193 -> 220;
            case 194 -> 52;
            case 195 -> 135;
            case 196 -> 9;
            case 197 -> 227;
            case 198 -> 150;
            case 199 -> 31;
            case 200 -> 246;
            case 201 -> 86;
            case 202 -> 51;
            case 203 -> 204;
            case 204 -> 122;
            case 205 -> 144;
            case 206 -> 59;
            case 207 -> 250;
            case 208 -> 92;
            case 209 -> 195;
            case 210 -> 223;
            case 211 -> 137;
            case 212 -> 97;
            case 213 -> 40;
            case 214 -> 198;
            case 215 -> 188;
            case 216 -> 171;
            case 217 -> 208;
            case 218 -> 169;
            case 219 -> 48;
            case 220 -> 1;
            case 221 -> 14;
            case 222 -> 217;
            case 223 -> 15;
            case 224 -> 187;
            case 225 -> 163;
            case 226 -> 124;
            case 227 -> 106;
            case 228 -> 191;
            case 229 -> 37;
            case 230 -> 254;
            case 231 -> 194;
            case 232 -> 70;
            case 233 -> 206;
            case 234 -> 32;
            case 235 -> 141;
            case 236 -> 30;
            case 237 -> 130;
            case 238 -> 55;
            case 239 -> 228;
            case 240 -> 154;
            case 241 -> 232;
            case 242 -> 143;
            case 243 -> 16;
            case 244 -> 234;
            case 245 -> 28;
            case 246 -> 245;
            case 247 -> 244;
            case 248 -> 211;
            case 249 -> 102;
            case 250 -> 147;
            case 251 -> 118;
            case 252 -> 138;
            case 253 -> 49;
            case 254 -> 19;
            default -> 177;
         };
         int var5 = (var1 & 0xFF) - var4;
         if (var5 < 0) {
            var5 += 256;
         }

         int var6 = ((var1 & 65535) >>> 8) - var4;
         if (var6 < 0) {
            var6 += 256;
         }

         for (int var7 = 0; var7 < var3.length; var7++) {
            int var8 = var7 % 2;
            char var10002 = var3[var7];
            if (var8 == 0) {
               var3[var7] = (char)(var10002 ^ var5);
               var5 = ((var5 >>> 3 | var5 << 5) ^ var3[var7]) & 0xFF;
            } else {
               var3[var7] = (char)(var10002 ^ var6);
               var6 = ((var6 >>> 3 | var6 << 5) ^ var3[var7]) & 0xFF;
            }
         }

         arr2[var2] = new String(var3).intern();
      }

      return arr2[var2];
   }
}
