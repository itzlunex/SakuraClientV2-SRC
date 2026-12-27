package sakura.module;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;
import sakura.hud.SakuraPaths;
import sakura.math.SakuraBootstrap;
import sakura.screen.ClassicClickGuiScreen;

public final class ModuleHelper84 {
   public static Path field1;
   public static Gson field2;
   public static ModuleRecord10[] arr1;
   private static float[] arr2;
   @SerializedName("paletteVersion")
   private int intVal1 = 3;
   @SerializedName("custom")
   private ModuleRecord10 field3;
   @SerializedName("customStrength")
   private float floatVal1;
   @SerializedName("theme")
   public int intVal2;
   @SerializedName("accent")
   public int intVal3;
   @SerializedName("tint")
   public int intVal4;
   @SerializedName("position")
   public int intVal5;
   @SerializedName("passes")
   public int intVal6;
   @SerializedName("strength")
   public float floatVal2;
   @SerializedName("blur")
   public float floatVal3;
   @SerializedName("bend")
   public float floatVal4;
   @SerializedName("rim")
   public float floatVal5;
   @SerializedName("depth")
   public float floatVal6;
   @SerializedName("radius")
   public float floatVal7;
   @SerializedName("scale")
   public float floatVal8;
   @SerializedName("dock")
   public float floatVal9;
   @SerializedName("offset")
   public float floatVal10;
   @SerializedName("speed")
   public float floatVal11;
   @SerializedName("font")
   public float floatVal12;
   @SerializedName("bevel")
   public float floatVal13;
   @SerializedName("dispersion")
   public float floatVal14;
   @SerializedName("shadow")
   public float floatVal15;
   @SerializedName("descriptions")
   public boolean flag1;
   @SerializedName("hoverClicks")
   public boolean flag2;
   @SerializedName("weather")
   public boolean flag3;
   private static long[] arr3;
   private static Integer[] arr4;

   public ModuleHelper84() {
      this.field3 = arr1[6];
      this.floatVal1 = arr2[6];
      this.intVal3 = arr1[0].intVal2();
      this.intVal4 = arr1[0].intVal1();
      this.intVal6 = 3;
      this.floatVal2 = arr2[0];
      this.floatVal3 = arr1[0].floatVal4();
      this.floatVal4 = arr1[0].floatVal3();
      this.floatVal5 = arr1[0].floatVal1();
      this.floatVal6 = arr1[0].floatVal2();
      this.floatVal7 = 16.0F;
      this.floatVal8 = 1.0F;
      this.floatVal9 = 1.0F;
      this.floatVal10 = 18.0F;
      this.floatVal11 = 1.0F;
      this.floatVal12 = 12.0F;
      this.floatVal13 = 6.0F;
      this.floatVal14 = 0.033F;
      this.floatVal15 = 0.27F;
      this.flag2 = true;
      this.flag3 = true;
   }

   public static boolean fn2(int var0, boolean var1) {
      int var2 = ClassicClickGuiScreen.fn366();
      int var10000 = var0;
      if (var2 != 0) {
         switch (var0) {
            case 1:
            case 2:
               var10000 = 0;
               break;
            case 3:
               var10000 = 1;
               break;
            default:
               var10000 = ((var1) ? 1 : 0);
         }
      }

      return (var10000 != 0);
   }

   public float fn45(int var1) {
      return var1 == 6 ? this.floatVal1 : arr2[var1];
   }

   private void fn450() {
      int var1 = ClassicClickGuiScreen.fn365();
      ModuleHelper84 var10000 = this;
      if (var1 == 0) {
         if (this.intVal2 != 6) {
            return;
         }

         this.field3 = new ModuleRecord10(
            "Custom",
            this.intVal4,
            this.intVal3,
            arr1[6].intVal3(),
            arr1[6].intVal4(),
            arr1[6].intVal5(),
            this.floatVal5,
            this.floatVal6,
            this.floatVal4,
            this.floatVal3
         );
         var10000 = this;
      }

      var10000.floatVal1 = this.floatVal2;
   }

   public ModuleRecord10 fn46(int var1) {
      return var1 == 6 ? this.field3 : arr1[var1];
   }

   public void fn47(int var1) {
      ModuleRecord10 var5;
      label14: {
         int var10000 = ClassicClickGuiScreen.fn366();
         this.fn450();
         int var2 = var10000;
         ModuleHelper84 var4 = this;
         if (var2 != 0) {
            this.intVal2 = var1;
            if (var1 != 6) {
               var5 = arr1[var1];
               break label14;
            }

            var4 = this;
         }

         var5 = var4.field3;
      }

      ModuleRecord10 var3 = var5;
      this.intVal3 = var3.intVal2();
      this.intVal4 = var3.intVal1();
      this.floatVal5 = var3.floatVal1();
      this.floatVal6 = var3.floatVal2();
      this.floatVal4 = var3.floatVal3();
      this.floatVal3 = var3.floatVal4();
      this.floatVal2 = this.fn45(var1);
   }

   public static ModuleHelper84 fn451() {
      try {
         com.google.gson.JsonObject var0 = com.google.gson.JsonParser.parseString(java.nio.file.Files.readString(field1)).getAsJsonObject();
         ModuleHelper84 var1 = field2.fromJson(var0, ModuleHelper84.class);
         if (var1 == null) {
            return new ModuleHelper84();
         }
         var1.intVal2 = Math.clamp((long)var1.intVal2, 0, 6);
         var1.intVal5 = Math.clamp((long)var1.intVal5, 0, 2);
         var1.intVal6 = Math.clamp((long)var1.intVal6, 2, 4);
         if (var1.intVal1 < 3) {
            if (var1.intVal2 == 3) {
               if (var1.intVal4 == -8066305) {
                  var1.intVal4 = arr1[3].intVal1();
               }
               if (var1.floatVal3 == 0.94F) {
                  var1.floatVal3 = arr1[3].floatVal4();
               }
               if (var1.floatVal2 == 0.54F) {
                  var1.floatVal2 = arr2[3];
               }
            } else if (var1.intVal2 == 5) {
               if (var1.floatVal3 == 0.28F) {
                  var1.floatVal3 = arr1[5].floatVal4();
               }
               if (var1.floatVal2 == 0.055F) {
                  var1.floatVal2 = arr2[5];
               }
            }
            var1.intVal1 = 3;
         }
         var1.intVal3 |= -16777216;
         if (var1.field3 == null) {
            var1.field3 = arr1[6];
         }
         ModuleRecord10 var2 = var1.field3;
         var1.field3 = new ModuleRecord10(
            "Custom",
            var2.intVal1(),
            var2.intVal2() | -16777216,
            arr1[6].intVal3(),
            arr1[6].intVal4(),
            arr1[6].intVal5(),
            fn5(var2.floatVal1(), 0.0F, 1.5F),
            fn5(var2.floatVal2(), 2.0F, 20.0F),
            fn5(var2.floatVal3(), 0.0F, 2.0F),
            fn5(var2.floatVal4(), 0.0F, 1.0F)
         );
         var1.floatVal1 = fn5(var1.floatVal1, 0.035F, 0.68F);
         var1.floatVal8 = fn5(var1.floatVal8, 0.65F, 1.65F);
         var1.floatVal9 = fn5(var1.floatVal9, 0.7F, 1.35F);
         var1.floatVal10 = fn5(var1.floatVal10, 4.0F, 70.0F);
         var1.floatVal12 = fn5(var1.floatVal12, 10.0F, 14.0F);
         var1.floatVal11 = fn5(var1.floatVal11, 0.4F, 2.0F);
         var1.floatVal7 = fn5(var1.floatVal7, 6.0F, 24.0F);
         var1.floatVal2 = fn5(var1.floatVal2, 0.035F, 0.68F);
         var1.floatVal3 = fn5(var1.floatVal3, 0.0F, 1.0F);
         var1.floatVal4 = fn5(var1.floatVal4, 0.0F, 2.0F);
         var1.floatVal5 = fn5(var1.floatVal5, 0.0F, 1.5F);
         var1.floatVal6 = fn5(var1.floatVal6, 2.0F, 20.0F);
         var1.floatVal13 = fn5(var1.floatVal13, 2.0F, 12.0F);
         var1.floatVal14 = fn5(var1.floatVal14, 0.0F, 0.06F);
         var1.floatVal15 = fn5(var1.floatVal15, 0.0F, 0.5F);
         return var1;
      } catch (Exception var0) {
         return new ModuleHelper84();
      }
   }

   public static float fn5(float var0, float var1, float var2) {
      return Float.isFinite(var0) ? Math.clamp(var0, var1, var2) : var1;
   }

   public void fn452() {
      this.fn450();

      try {
         SakuraPaths.field2.fn1(field1, field2.toJson(this).getBytes(StandardCharsets.UTF_8), 1048576);
      } catch (Exception var2) {
         SakuraBootstrap.field1.warn("Saving appearance", var2);
      }
   }

   public static int fn3(int var0, int var1, float var2) {
      int var10000 = ClassicClickGuiScreen.fn365();
      int var4 = 0;
      int var5 = 0;
      int var3 = var10000;

      while (true) {
         if (var5 < 32) {
            var10000 = var4 | Math.round((var0 >>> var5 & 0xFF) * (1.0F - var2) + (var1 >>> var5 & 0xFF) * var2) << var5;
            if (var3 != 0) {
               break;
            }

            var4 = var10000;
            var5 += 8;
            if (var3 == 0) {
               continue;
            }
         }

         var10000 = var4;
         break;
      }

      return var10000;
   }

   static {
      label999: {
      long var0 = 8105049651636942393L;
      long[] var6 = new long[55];
      int var3 = 0;
      String var4 = "\r\u0097Ö¤»±qò«å3\u008e±Ïdp¨±³\u001bdOï\u0004\u0019q_Y$a\f¼;ÌÂìµ\u0018·ÿ\u009a\u0015ÂSn-h¾y§Ö\u0093äêÃyV2\u0086\u0010ô\u00ad{|Ú¸ñ\u0000ª{>T¥uE\u008fï-/ÓÝ4\u000f¨\u009cltÍ©Y\u0013mg/!H+Ð]ï¿´ÅÁ~ø?ø¦èïBÑêÈËñ\u0081æ²&\u0099|Þ\u0091¾\u0080ÆÝ¯ \u009e\u0088j-\u0097\u0090ß·àÎ:¥Ô\u0096é7½)é\u0007 n0©5&\u0012äSÓ½-6&Ë\n\u0093Ð5ç»\u001cE\u0082ØM\n¼°¨\u00938%¦ï.)¢ø÷}\\\u0090³´\u0000õêì\u008b\u0098w(\u0083\u001f&\u009c\u00075\u0003p\u00ad\u0018E³\u0090ð=÷\u008cþ\u0010\u007fáV²®&óËËj>\nØóè\u0084¨Îê¶o¸¥Yô\u0097\u001cËóÌµüVÁ\u001c2]\u0095oçZ<\u007f*Ëj@\u001bûe\u009e=Vp\u0092O\u0013\n\u0081P|5\u0018¶rc®\u0085#Í$Ä\u0000ÈÌð°êð@W\u0081zB`\u00adð)4¬l<È:\"E²°Zûì\u0012Bp²·*Z\u0095\bO¨\u0019&T\u008e\u0091Âu;L\u0012\u0098ð,@Ýóáí\u000fàkôç\u0004`áO¿uâ\u0093;\u0001%¦.ÄîÜ:\u0080\u0099f\nP\u0092\u0003\u007f\u0092üz\u009d=RÜJ¶\u0012}°}Á×â.\u007f\u0016\u009a\u008cNÅùu\u0088\u0097a{ð²Ðnã7áo\u008d\u0091Fá";
      int var5 = "\r\u0097Ö¤»±qò«å3\u008e±Ïdp¨±³\u001bdOï\u0004\u0019q_Y$a\f¼;ÌÂìµ\u0018·ÿ\u009a\u0015ÂSn-h¾y§Ö\u0093äêÃyV2\u0086\u0010ô\u00ad{|Ú¸ñ\u0000ª{>T¥uE\u008fï-/ÓÝ4\u000f¨\u009cltÍ©Y\u0013mg/!H+Ð]ï¿´ÅÁ~ø?ø¦èïBÑêÈËñ\u0081æ²&\u0099|Þ\u0091¾\u0080ÆÝ¯ \u009e\u0088j-\u0097\u0090ß·àÎ:¥Ô\u0096é7½)é\u0007 n0©5&\u0012äSÓ½-6&Ë\n\u0093Ð5ç»\u001cE\u0082ØM\n¼°¨\u00938%¦ï.)¢ø÷}\\\u0090³´\u0000õêì\u008b\u0098w(\u0083\u001f&\u009c\u00075\u0003p\u00ad\u0018E³\u0090ð=÷\u008cþ\u0010\u007fáV²®&óËËj>\nØóè\u0084¨Îê¶o¸¥Yô\u0097\u001cËóÌµüVÁ\u001c2]\u0095oçZ<\u007f*Ëj@\u001bûe\u009e=Vp\u0092O\u0013\n\u0081P|5\u0018¶rc®\u0085#Í$Ä\u0000ÈÌð°êð@W\u0081zB`\u00adð)4¬l<È:\"E²°Zûì\u0012Bp²·*Z\u0095\bO¨\u0019&T\u008e\u0091Âu;L\u0012\u0098ð,@Ýóáí\u000fàkôç\u0004`áO¿uâ\u0093;\u0001%¦.ÄîÜ:\u0080\u0099f\nP\u0092\u0003\u007f\u0092üz\u009d=RÜJ¶\u0012}°}Á×â.\u007f\u0016\u009a\u008cNÅùu\u0088\u0097a{ð²Ðnã7áo\u008d\u0091Fá"
         .length();
      int var2 = 0;
      label44:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
         long var10002 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var14 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var14;
                  if (var2 >= var5) {
                     arr3 = var6;
                     arr4 = new Integer[55];
                     field1 = FabricLoader.getInstance().getConfigDir().resolve("sakura-glass.json");
                     field2 = new GsonBuilder().setPrettyPrinting().create();
                     ModuleRecord10[] var9 = new ModuleRecord10[fn14(27288, 2821315213386592542L)];
                     var9[0] = new ModuleRecord10("Sakura", -30542, -2411928, -13495774, -1796, 3740458, 0.9F, 12.0F, 1.14F, 0.82F);
                     var9[1] = new ModuleRecord10("Midnight", -15719006, -9334785, -15722698, -1248513, 263718, 0.76F, 11.0F, 1.12F, 0.93F);
                     var9[2] = new ModuleRecord10("Monochrome", -13223876, -15724268, -15263974, -1, 0, 0.81F, 10.0F, 1.14F, 0.78F);
                     var9[3] = new ModuleRecord10("Frost", -5964801, -15570734, -16374725, -720897, 1193828, 0.99F, 11.0F, 1.18F, 0.99F);
                     var9[4] = new ModuleRecord10("Amethyst", -4950273, -9162036, -14414018, -330241, 2428473, 0.95F, 12.0F, 1.16F, 0.86F);
                     var9[5] = new ModuleRecord10("Pure Glass", 8421504, -16347765, -16117216, -1, 0, 1.08F, 12.0F, 1.22F, 0.105F);
                     var9[6] = new ModuleRecord10("Custom", -10361686, -16677293, -16177127, -1, 336670, 0.87F, 11.0F, 1.15F, 0.82F);
                     arr1 = var9;
                     arr2 = new float[]{0.58F, 0.66F, 0.58F, 0.67F, 0.56F, 0.035F, 0.53F};
                     break label999;
                  }
                  break;
               default:
                  var10000[var10001] = var14;
                  if (var2 < var5) {
                     continue label44;
                  }

                  var4 = "µr¥çtô\u0097O¿ì-\u0081E\u008c\u008c\u0083";
                  var5 = "µr¥çtô\u0097O¿ì-\u0081E\u008c\u008c\u0083".length();
                  var2 = 0;
            }

            int var11 = var2;
            var2 += 8;
            var7 = var4.substring(var11, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
            var10002 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var10003 = 0;
         }
      }
         }
   }

   private static Exception fn9(Exception var0) {
      return var0;
   }

   private static int fn14(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23444;
      if (arr4[var3] == null) {
         arr4[var3] = (int)(arr3[var3] ^ var1);
      }

      return arr4[var3];
   }
}
