package sakura.screen;

import com.mojang.blaze3d.textures.GpuTexture;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.function.IntBinaryOperator;
import net.minecraft.class_10042;
import net.minecraft.class_10055;
import net.minecraft.class_10868;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_5636;
import net.minecraft.class_591;
import net.minecraft.class_746;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2902.class_2903;
import org.joml.Matrix4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL32C;
import sakura.math.SakuraBootstrap;
import sakura.module.CustomSky;
import sakura.module.GlassPlayer;
import sakura.module.Rain;

public final class RoseShaderRenderer {
   private static GlShaderProgram field1;
   private static Matrix4f field2;
   private static Matrix4f field3;
   private static Matrix4f[] arr1;
   private static float[] arr2;
   private static int intVal1;
   private static int intVal2;
   private static int intVal3;
   private static int intVal4;
   private static int intVal5;
   private static int intVal6;
   private static int intVal7;
   private static int intVal8;
   private static int intVal9;
   private static int intVal10;
   private static int intVal11;
   private static boolean flag1;
   private static boolean flag2;
   private static boolean flag3;
   public static boolean flag4;
   private static int intVal12;
   private static FloatBuffer field4;
   private static class_2339 mcObj1;
   private static WeakReference<class_1937> field5;
   private static long longVal1;
   private static int intVal13;
   private static int intVal14;
   private static int intVal15;
   private static class_243 mcObj2;
   private static long longVal2;
   private static float floatVal1;
   private static Map<String, Integer> map1;
   private static Map<String, Integer> map2;
   private static Map<String, Integer> map3;
   public static float[] arr3;
   private static float[] arr4;
   private static int[] arr5;
   private static int[] arr6;
   private static int[] arr7;
   private static int intVal16;
   private static int intVal17;
   private static int intVal18;
   private static int intVal19;
   private static long longVal3;
   private static boolean flag5;
   private static WeakReference<class_1937> field6;
   private static String[] arr8;
   private static String[] arr9;
   private static long[] arr10;
   private static Integer[] arr11;

   private static String fn47(String param0) {
      try (InputStream var2 = RoseShaderRenderer.class.getResourceAsStream("/assets/sakura/rose/" + param0)) {
         return new String(var2.readAllBytes(), StandardCharsets.UTF_8);
      } catch (IOException var2) {
         throw new IllegalStateException(param0, var2);
      }
   }

   private static int fn2(int var0, String var1) {
      int var3 = GL32C.glCreateShader(var0);
      GL32C.glShaderSource(var3, "#version 150 core\n" + var1);
      int var10000 = ClassicClickGuiScreen.fn366();
      GL32C.glCompileShader(var3);
      int var2 = var10000;
      var10000 = GL32C.glGetShaderi(var3, 35713);
      if (var2 != 0) {
         if (var10000 == 0) {
            throw new IllegalStateException(GL32C.glGetShaderInfoLog(var3));
         }

         var10000 = var3;
      }

      return var10000;
   }

   private static int fn48(String var0) {
      int var2 = GL32C.glCreateProgram();
      int var3 = fn2(fn15(4708, 224046387601371201L), fn47(var0 + ".vert"));
      int var4 = fn2(35632, fn47("shared.glsl") + "\n" + fn47(var0 + ".frag"));
      GL32C.glAttachShader(var2, var3);
      GL32C.glAttachShader(var2, var4);
      GL32C.glLinkProgram(var2);
      int var10000 = ClassicClickGuiScreen.fn366();
      GL32C.glDeleteShader(var3);
      int var1 = var10000;
      GL32C.glDeleteShader(var4);
      var10000 = GL32C.glGetProgrami(var2, 35714);
      if (var1 != 0) {
         if (var10000 == 0) {
            throw new IllegalStateException(var0 + " " + GL32C.glGetProgramInfoLog(var2));
         }

         var10000 = var2;
      }

      return var10000;
   }

   private static int fn20(int var0, int var1) {
      int var2 = GL32C.glGenTextures();
      GL32C.glBindTexture(fn15(3232, 2998975007606206169L), var2);
      GL32C.glTexParameteri(3553, 10240, var0);
      GL32C.glTexParameteri(3553, 10241, var0);
      GL32C.glTexParameteri(3553, 10242, var1);
      GL32C.glTexParameteri(3553, 10243, var1);
      return var2;
   }

   private static void fn454() {
      map1.clear();
      map2.clear();
      map3.clear();
      intVal1 = fn48(fn22(11465, -11862));
      int var10002 = ClassicClickGuiScreen.fn365();
      intVal2 = fn48("crystal");
      intVal3 = fn48("rain");
      intVal5 = GL32C.glGenFramebuffers();
      int var0 = var10002;
      intVal6 = GL32C.glGenFramebuffers();
      intVal4 = GL32C.glGenVertexArrays();
      GL32C.glActiveTexture(fn15(18012, 7664607777643832396L));
      intVal7 = fn20(9729, 33071);
      intVal8 = fn20(9729, 10497);
      ByteBuffer var1 = BufferUtils.createByteBuffer(262144);
      Random var2 = new Random(56117L);

      while (true) {
         if (var1.hasRemaining()) {
            var1.putInt(var2.nextInt());
            if (var0 != 0) {
               break;
            }

            if (var0 == 0) {
               continue;
            }
         }

         GL32C.glTexImage2D(3553, 0, 32856, 256, 256, 0, 6408, 5121, var1.flip());
         intVal12 = fn20(9728, 33071);
         GL32C.glTexImage2D(3553, 0, 33326, 100, 100, 0, 6403, 5126, 0L);
         longVal1 = 0L;
         break;
      }
   }

   public static void fn2(class_4184 var0, Matrix4f var1, Matrix4f var2) {
      int var10000 = ClassicClickGuiScreen.fn366();
      class_310 var4 = class_310.method_1551();
      int var3 = var10000;
      intVal11 = 0;
      flag1 = false;
      flag2 = false;
      flag4 = false;
      if (!flag3) {
         class_310 var12 = var4;
         if (var3 != 0) {
            if (var4.field_1687 == null) {
               return;
            }

            var12 = var4;
         }

         if (var3 != 0) {
            if (var12.field_1724 == null) {
               return;
            }

            var12 = var4;
         }

         int var13 = ((var12.method_1522().method_30277() instanceof class_10868) ? 1 : 0);
         if (var3 != 0) {
            if (var13 == 0) {
               return;
            }

            var13 = ((var4.method_1522().method_30278() instanceof class_10868) ? 1 : 0);
         }

         if (var13 != 0) {
            boolean var5;
            label254: {
               label277: {
                  var5 = var0.method_19334() == class_5636.field_27888;
                  var13 = ((var5) ? 1 : 0);
                  if (var3 != 0) {
                     if (!var5) {
                        break label277;
                     }

                     var13 = ((CustomSky.fn92()) ? 1 : 0);
                  }

                  if (var3 == 0) {
                     break label254;
                  }

                  if (var13 != 0) {
                     var13 = ((true) ? 1 : 0);
                     break label254;
                  }
               }

               var13 = ((false) ? 1 : 0);
            }

            label243: {
               flag4 = (var13 != 0);
               label242:
               if (var5) {
                  Rain var15 = Rain.field9;
                  if (var3 != 0) {
                     if (Rain.field9 == null) {
                        break label242;
                     }

                     var15 = Rain.field9;
                  }

                  var13 = ((var15.fn81()) ? 1 : 0);
                  if (var3 == 0) {
                     break label243;
                  }

                  if (var13 != 0) {
                     var13 = ((true) ? 1 : 0);
                     break label243;
                  }
               }

               var13 = ((false) ? 1 : 0);
            }

            label231: {
               label279: {
                  flag2 = (var13 != 0);
                  GlassPlayer var17 = GlassPlayer.field1;
                  if (var3 != 0) {
                     if (GlassPlayer.field1 == null) {
                        break label279;
                     }

                     var17 = GlassPlayer.field1;
                  }

                  var13 = ((var17.fn273()) ? 1 : 0);
                  if (var3 != 0) {
                     if (var13 == 0) {
                        break label279;
                     }

                     var13 = ((var4.field_1690.method_31044().method_31034()) ? 1 : 0);
                  }

                  if (var3 == 0) {
                     break label231;
                  }

                  if (var13 == 0) {
                     var13 = ((true) ? 1 : 0);
                     break label231;
                  }
               }

               var13 = ((false) ? 1 : 0);
            }

            flag1 = (var13 != 0);
            var13 = ((flag4) ? 1 : 0);
            label215:
            if (var3 != 0) {
               if (!flag4) {
                  var13 = ((flag2) ? 1 : 0);
                  if (var3 == 0) {
                     break label215;
                  }

                  if (!flag2) {
                     var13 = ((flag1) ? 1 : 0);
                     if (var3 == 0) {
                        break label215;
                     }

                     if (!flag1) {
                        return;
                     }
                  }
               }

               var13 = intVal4;
            }

            if (var13 == 0) {
               field1.fn428();

               try {
                  fn454();
               } catch (Throwable var10) {
                  fn16(var10);
               } finally {
                  field1.fn429();
               }
            }

            field2.set(var2).mul(var1);
            field3.set(field2).invert();
            mcObj2 = var0.method_71156();
            floatVal1 = (float)(System.nanoTime() - longVal2) * 1.0E-9F;
         }
      }
   }

   public static boolean fn1(class_10055 var0, class_591 var1, class_4587 var2) {
      int var10000 = ClassicClickGuiScreen.fn366();
      class_310 var4 = class_310.method_1551();
      int var3 = var10000;
      int var5 = ((flag1) ? 1 : 0);
      if (var3 != 0) {
         if (flag1) {
            if (var3 == 0) {
               return var0.field_53333;
            }

            if (!var0.field_53333 && var4.field_1724 != null) {
               if (var3 == 0) {
                  return (var0.field_53528 != 0);
               }

               if (var0.field_53528 == var4.field_1724.method_5628()) {
                  var1.method_62110(var0);
                  intVal11 = 0;
                  var1.method_63512()
                     .method_35745(
                        var2,
                        (var0x, var1x, var2x, var3x) -> {
                           int var4x = ClassicClickGuiScreen.fn366();
                           int var10000x = intVal11;
                           if (var4x != 0) {
                              if (intVal11 >= arr1.length) {
                                 return;
                              }

                              var10000x = var1x.lastIndexOf(47);
                           }

                           if (var4x != 0) {
                              if (var10000x > 0) {
                                 return;
                              }

                              var10000x = ((var1x.contains("hat")) ? 1 : 0);
                           }

                           if (var4x != 0) {
                              if (var10000x != 0) {
                                 return;
                              }

                              var10000x = ((var1x.contains("cape")) ? 1 : 0);
                           }

                           if (var10000x == 0) {
                              float var5x = (var3x.field_3648 - var3x.field_3645) / 32.0F;
                              float var6x = (var3x.field_3647 - var3x.field_3644) / 32.0F;
                              float var7 = (var3x.field_3646 - var3x.field_3643) / 32.0F;
                              float var9;
                              var10000x = (var9 = var5x - 0.0F) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
                              if (var4x != 0) {
                                 if (var10000x <= 0) {
                                    return;
                                 }

                                 float var10;
                                 var10000x = (var10 = var6x - 0.0F) == 0.0F ? 0 : (var10 < 0.0F ? -1 : 1);
                              }

                              if (var4x != 0) {
                                 if (var10000x <= 0) {
                                    return;
                                 }

                                 float var11;
                                 var10000x = (var11 = var7 - 0.0F) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
                              }

                              if (var10000x > 0) {
                                 arr1[intVal11++]
                                    .set(var0x.method_23761())
                                    .translate(
                                       (var3x.field_3648 + var3x.field_3645) / 32.0F,
                                       (var3x.field_3647 + var3x.field_3644) / 32.0F,
                                       (var3x.field_3646 + var3x.field_3643) / 32.0F
                                    )
                                    .scale(var5x, var6x, var7);
                              }
                           }
                        }
                     );
                  var5 = intVal11;
                  if (var3 != 0) {
                     var5 = intVal11 >= 6 ? 1 : 0;
                  }

                  return (var5 != 0);
               }
            }
         }

         var5 = 0;
      }

      return (var5 != 0);
   }

   public static boolean fn1(class_10042 var0) {
      class_10042 var5 = null;
      int var10000 = ClassicClickGuiScreen.fn365();
      class_310 var2 = class_310.method_1551();
      int var1 = var10000;
      var10000 = ((flag1) ? 1 : 0);
      if (var1 == 0) {
         if (!flag1) {
            return false;
         }

         var10000 = intVal11;
      }

      label73: {
         if (var1 == 0) {
            if (var10000 < 6) {
               return false;
            }

            var5 = var0;
            if (var1 != 0) {
               break label73;
            }

            var10000 = ((var0 instanceof class_10055) ? 1 : 0);
         }

         if (var10000 == 0) {
            return false;
         }

         var5 = var0;
      }

      class_10055 var3 = (class_10055)var5;
      class_746 var6 = var2.field_1724;
      if (var1 == 0) {
         if (var2.field_1724 == null) {
            return false;
         }

         var6 = var2.field_1724;
      }

      var10000 = var6.method_5628();
      if (var1 == 0) {
         if (var10000 != var3.field_53528) {
            return false;
         }

         var10000 = ((GlassPlayer.field1.field7.fn705()) ? 1 : 0);
      }

      if (var1 != 0) {
         return (var10000 != 0);
      } else {
         return (var10000 == 0);
      }
   }

   private static void fn16(Throwable var0) {
      flag3 = true;
      flag2 = false;
      flag1 = false;
      flag4 = false;
      SakuraBootstrap.field1.error("Rose renderer disabled for this session", var0);
   }

   private static int fn3(int var0, String var1) {
      int var2;
      Map var5;
      label31: {
         var2 = ClassicClickGuiScreen.fn366();
         int var10000 = var0;
         int var10001 = intVal1;
         if (var2 != 0) {
            if (var0 == intVal1) {
               var5 = map1;
               break label31;
            }

            var10000 = var0;
            var10001 = intVal2;
         }

         var5 = var10000 == var10001 ? map2 : map3;
      }

      Map var3 = var5;
      Integer var4 = (Integer)var3.get(var1);
      Integer var6 = var4;
      if (var2 != 0) {
         if (var4 == null) {
            var4 = GL32C.glGetUniformLocation(var0, var1);
            var3.put(var1, var4);
         }

         var6 = var4;
      }

      return var6;
   }

   private static void fn1(int var0, String var1, Matrix4f var2) {
      GL32C.glUniformMatrix4fv(fn3(var0, var1), false, var2.get(arr2));
   }

   private static void fn1(int var0, String var1, int var2) {
      GL32C.glUniform3f(fn3(var0, var1), (var2 >>> 16 & 0xFF) / 255.0F, (var2 >>> 8 & 0xFF) / 255.0F, (var2 & 0xFF) / 255.0F);
   }

   private static void fn21(int var0, int var1) {
      GL32C.glActiveTexture(33984 + var0);
      GL32C.glBindTexture(3553, var1);
   }

   private static void fn2(int var0, String var1, int var2) {
      GL32C.glUniform3f(fn3(var0, var1), (var2 >> 16 & 0xFF) / 255.0F, (var2 >> 8 & 0xFF) / 255.0F, (var2 & 0xFF) / 255.0F);
   }

   private static void fn48(int var0) {
      GL32C.glUseProgram(var0);
      GL32C.glUniform1i(fn3(var0, "scene"), 0);
      int var10000 = ClassicClickGuiScreen.fn365();
      GL32C.glUniform1i(fn3(var0, "depthMap"), 1);
      GL32C.glUniform1i(fn3(var0, "grain"), 2);
      GL32C.glUniform2f(fn3(var0, "res"), intVal9, intVal10);
      GL32C.glUniform1f(fn3(var0, "time"), floatVal1);
      GL32C.glUniform3f(fn3(var0, "eye"), (float)mcObj2.field_1352, (float)mcObj2.field_1351, (float)mcObj2.field_1350);
      int var1 = var10000;
      fn1(var0, "VP", field2);
      fn1(var0, "invVP", field3);
      CustomSky var2 = CustomSky.field1;
      GL32C.glUniform4f(
         fn3(var0, "effects"),
         var2.fn93() ? 1.0F : 0.0F,
         var2.fn94() ? (float)Math.floorMod(class_310.method_1551().field_1687.method_8532(), 24000L) * 2.617994E-4F : 0.0F,
         var2.fn95() ? 1.0F : 0.0F,
         var2.fn96() ? 1.0F : 0.0F
      );
      fn2(var0, "zenith", var2.fn19(0));
      fn2(var0, "horizon", var2.fn19(1));
      fn2(var0, "shine", var2.fn19(2));
      var10000 = fn3(var0, "classicRose");
      int var10001 = (("Rose Veil".equals(var2.fn84())) ? 1 : 0);
      if (var1 == 0) {
         var10001 = var10001 != 0 ? 1 : 0;
      }

      GL32C.glUniform1i(var10000, var10001);
      var10000 = fn3(var0, "sky");
      float var6 = flag4 ? var2.field17.fn718() : 0.0F;
      float var10002 = var2.field16.fn718();
      if (var1 == 0) {
         GL32C.glUniform4f(var10000, var6, var10002, var2.fn89(), var2.fn90());
         var10000 = fn3(var0, "dust");
         var6 = var2.field18.fn718();
         var10002 = var2.fn91() ? 1.0F : 0.0F;
      }

      GL32C.glUniform2f(var10000, var6, var10002);
      Rain var3 = Rain.field9;
      GL32C.glUniform4f(fn3(var0, "wet"), flag2 ? 1.0F : 0.0F, var3.field11.fn718(), var3.field12.fn718(), var3.field13.fn718());
      GL32C.glUniform1i(fn3(var0, "steps"), var3.field14.fn719());
   }

   private static void fn455() {
      if (GL32C.glCheckFramebufferStatus(36160) != 36053) {
         throw new IllegalStateException("Unsupported world framebuffer");
      }
   }

   private static void fn5(class_310 var0) {
      int var1;
      int var2;
      int var3;
      long var4;
      int var6;
      int var7;
      int var11;
      var11 = ClassicClickGuiScreen.fn365();
      var2 = (int)Math.floor(mcObj2.field_1352) - 50;
      var3 = (int)Math.floor(mcObj2.field_1350) - 50;
      var1 = var11;
      var4 = System.nanoTime();
      var6 = field5.get() != var0.field_1687 ? 1 : 0;
      var7 = Math.max(var0.field_1687.method_31607(), (int)Math.floor(mcObj2.field_1351) - 11);
      var11 = var6;
      label111:
      if (var1 == 0) {
         if (var6 == 0) {
            long var14;
            var11 = (var14 = longVal1 - 0L) == 0L ? 0 : (var14 < 0L ? -1 : 1);
            if (var1 != 0) {
               break label111;
            }

            if (var11 != 0) {
               var11 = var7;
               if (var1 != 0) {
                  break label111;
               }

               if (var7 >= intVal15) {
                  long var15;
                  var11 = (var15 = var4 - longVal1 - 150000000L) == 0L ? 0 : (var15 < 0L ? -1 : 1);
                  if (var1 != 0) {
                     break label111;
                  }

                  if (var11 < 0) {
                     var11 = 0;
                     break label111;
                  }
               }
            }
         }

         var11 = 1;
      }

      int var8 = var11;
      var11 = var8;
      if (var1 == 0) {
         if (var8 != 0) {
            intVal15 = var7;
         }

         var11 = var2 - intVal13;
      }

      int var9;
      int var10;
      var9 = var11;
      var10 = var3 - intVal14;
      var11 = var8;
      label95:
      if (var1 == 0) {
         if (var8 == 0) {
            var11 = var9;
            if (var1 != 0) {
               break label95;
            }

            if (var9 == 0) {
               var11 = var10;
               if (var1 != 0) {
                  break label95;
               }

               if (var10 == 0) {
                  return;
               }
            }
         }

         var11 = var6;
      }

      if (var1 == 0) {
         if (var11 != 0) {
            field5 = new WeakReference<>(var0.field_1687);
         }

         var11 = var8;
      }

      if (var1 == 0) {
         if (var11 != 0) {
            longVal1 = var4;
         }

         fn1(var2, var3, var9, var10, (var8 != 0), (var1x, var2x) -> fn1(var0.field_1687, var1x, var2x));
         intVal13 = var2;
         intVal14 = var3;
         field4.clear();
         field4.put(arr3);
         GL32C.glBindTexture(fn15(3232, 2998975007606206169L), intVal12);
         var11 = 3553;
      }

      GL32C.glTexSubImage2D(var11, 0, 0, 0, 100, 100, 6403, 5126, field4.flip());
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Irreducible bytecode has more than 5 nodes in sequence and was not entirely decomposed
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void fn1(int var0, int var1, int var2, int var3, boolean var4, IntBinaryOperator var5) {
      int var10000 = ClassicClickGuiScreen.fn366();
      int var7 = Math.clamp((long)(-var2), 0, 100);
      int var8 = Math.clamp((long)(100 - var2), 0, 100);
      int var6 = var10000;
      int var9 = 0;

      while (var9 < 100) {
         label104: {
            int var10 = var9 * 100;
            int var11 = var9 + var3;
            int var12 = 0;
            var10000 = ((var4) ? 1 : 0);
            int var10001;
            if (var6 != 0) {
               if (!var4) {
                  var10000 = var11;
                  if (var6 != 0) {
                     if (var11 >= 0) {
                        var10000 = var11;
                        var10001 = 100;
                        if (var6 != 0) {
                           if (var11 < 100) {
                              var10000 = var8;
                              var10001 = var7;
                              if (var6 != 0) {
                                 if (var8 > var7) {
                                    while (true) {
                                       if (var12 < var7) {
                                          arr4[var10 + var12] = var5.applyAsInt(var0 + var12, var1 + var9);
                                          var12++;
                                          if (var6 == 0) {
                                             break;
                                          }

                                          if (var6 != 0) {
                                             continue;
                                          }
                                       }

                                       System.arraycopy(arr3, var11 * 100 + var7 + var2, arr4, var10 + var7, var8 - var7);
                                       break;
                                    }

                                    var12 = var8;
                                 }

                                 var10000 = var12;
                                 var10001 = 100;
                              }
                           } else {
                              var10000 = var12;
                              var10001 = 100;
                           }
                        }
                     } else {
                        var10000 = var12;
                        var10001 = 100;
                     }
                  } else {
                     var10001 = 100;
                  }
               } else {
                  var10000 = var12;
                  var10001 = 100;
               }
            } else {
               var10001 = 100;
            }

            while (var10000 < var10001) {
               arr4[var10 + var12] = var5.applyAsInt(var0 + var12, var1 + var9);
               var12++;
               if (var6 == 0) {
                  break label104;
               }

               if (var6 == 0) {
                  break;
               }

               var10000 = var12;
               var10001 = 100;
            }

            var9++;
         }

         if (var6 == 0) {
            break;
         }
      }

      float[] var13 = arr3;
      arr3 = arr4;
      arr4 = var13;
   }

   private static boolean fn1(class_1937 var0, int var1, int var2, int var3) {
      int var10000 = ClassicClickGuiScreen.fn365();
      class_2680 var5 = var0.method_8320(mcObj1.method_10103(var1, var2, var3));
      int var4 = var10000;
      boolean var6 = var5.method_26216();
      if (var4 == 0) {
         if (!var6) {
            return false;
         }

         var6 = var5.method_27852(class_2246.field_10499);
      }

      return var4 != 0 ? var6 : !var6;
   }

   private static boolean fn1(class_1937 var0) {
      int var2;
      int var3;
      int var4;
      long var5;
      label72: {
         WeakReference var9;
         label75: {
            int var10000 = ClassicClickGuiScreen.fn365();
            var2 = (int)Math.floor(mcObj2.field_1352);
            var3 = (int)Math.floor(mcObj2.field_1351);
            int var1 = var10000;
            var4 = (int)Math.floor(mcObj2.field_1350);
            var5 = System.nanoTime();
            Object var9_o = field6.get();
            class_1937 var10001 = var0;
            if (var1 == 0) {
               label59:
               if (var9_o == var0) {
                  int var8 = var2;
                  int var10 = intVal17;
                  if (var1 == 0) {
                     if (var2 != intVal17) {
                        break label59;
                     }

                     var8 = var3;
                     var10 = intVal18;
                  }

                  label78: {
                     if (var1 == 0) {
                        if (var8 != var10) {
                           break label59;
                        }

                        var8 = var4;
                        if (var1 != 0) {
                           break label78;
                        }

                        var10 = intVal19;
                     }

                     if (var8 != var10) {
                        break label59;
                     }

                     long var11;
                     var8 = (var11 = var5 - longVal3 - 50000000L) == 0L ? 0 : (var11 < 0L ? -1 : 1);
                  }

                  if (var1 != 0) {
                     return (var8 != 0);
                  }

                  if (var8 < 0) {
                     return flag5;
                  }
               }

               var9 = field6;
               if (var1 != 0) {
                  break label75;
               }

               var9_o = field6.get();
               var10001 = var0;
            }

            if (var9_o == var10001) {
               break label72;
            }

            var9 = new WeakReference<>(var0);
         }

         field6 = var9;
      }

      intVal17 = var2;
      intVal18 = var3;
      intVal19 = var4;
      longVal3 = var5;
      return flag5 = fn2(var0, var2, var3, var4);
   }

   private static boolean fn2(class_1937 var0, int var1, int var2, int var3) {
      int var10000 = ClassicClickGuiScreen.fn365();
      int var5 = Math.min(var2 + 15, var0.method_8624(class_2903.field_13202, var1, var3));
      int var6 = var2 + 1;
      int var4 = var10000;

      while (true) {
         if (var6 < var5) {
            var10000 = ((fn1(var0, var1, var6, var3)) ? 1 : 0);
            if (var4 != 0 || var4 != 0) {
               break;
            }

            if (var10000 == 0) {
               var6++;
               if (var4 == 0) {
                  continue;
               }
            }
         }

         var10000 = var6;
         break;
      }

      int var10001 = var5;
      if (var4 == 0) {
         if (var10000 >= var5) {
            return false;
         }

         var10000 = intVal16 + 1;
         var10001 = intVal16 + 1;
      }

      intVal16 = var10001;
      if (var4 == 0) {
         if (var10000 == 0) {
            Arrays.fill(arr6, 0);
            intVal16 = 1;
         }

         var10000 = 16912;
      }

      int var7 = var10000;
      arr5[0] = var7;
      arr6[var7] = intVal16;
      int var8 = 1;
      int var9 = 0;

      label139:
      while (true) {
         var10000 = var9;
         var10001 = var8;

         label133:
         while (var10000 < var10001) {
            int var10 = arr5[var9];
            int[] var11 = arr7;
            int var12 = var11.length;
            if (var4 != 0) {
               return false;
            }

            for (int var13 = 0; var13 < var12; var13++) {
               int var14 = var11[var13];
               int var15 = var10 + var14;
               var10000 = arr6[var15];
               var10001 = intVal16;
               if (var4 != 0) {
                  continue label133;
               }

               if (var4 == 0) {
                  if (var10000 == intVal16) {
                     break;
                  }

                  arr6[var15] = intVal16;
                  var10000 = var15 & 31;
                  var10001 = 16;
               }

               int var16 = var10000 - var10001;
               int var17 = (var15 >> 5 & 31) - 16;
               int var18 = (var15 >> 10) - 16;
               var10000 = ((fn1(var0, var1 + var16, var2 + var17, var3 + var18)) ? 1 : 0);
               if (var4 == 0) {
                  if (var10000 != 0) {
                     break;
                  }

                  var10000 = Math.abs(var16);
               }

               if (var4 != 0) {
                  return (var10000 != 0);
               }

               if (var10000 >= 15) {
                  return false;
               }

               var10000 = Math.abs(var17);
               if (var4 != 0) {
                  return (var10000 != 0);
               }

               if (var10000 >= 15) {
                  return false;
               }

               var10000 = Math.abs(var18);
               if (var4 != 0) {
                  return (var10000 != 0);
               }

               if (var10000 >= 15) {
                  return false;
               }

               if (var4 != 0) {
                  return (var8 != 0);
               }

               if (var8 == arr5.length) {
                  return false;
               }

               arr5[var8++] = var15;
               break;
            }

            var9++;
            if (var4 == 0) {
               continue label139;
            }

            return true;
         }

         return true;
      }
   }

   private static int fn1(class_1937 var0, int var1, int var2) {
      int var10000 = ClassicClickGuiScreen.fn366();
      int var4 = var0.method_8624(class_2903.field_13202, var1, var2);
      int var3 = var10000;

      while (true) {
         if (var4 > intVal15) {
            var10000 = ((fn1(var0, var1, var4 - 1, var2)) ? 1 : 0);
            if (var3 == 0) {
               break;
            }

            if (var3 == 0) {
               return var10000;
            }

            if (var10000 != 0) {
               return var4;
            }

            var4--;
            if (var3 != 0) {
               continue;
            }
         }

         var10000 = var4;
         break;
      }

      return var10000;
   }

   public static void fn456() {
      int var0 = ClassicClickGuiScreen.fn366();
      int var10000 = ((flag3) ? 1 : 0);
      if (var0 != 0) {
         if (flag3) {
            return;
         }

         var10000 = ((flag4) ? 1 : 0);
      }

      label64:
      if (var0 != 0) {
         if (var10000 == 0) {
            var10000 = ((flag2) ? 1 : 0);
            if (var0 == 0) {
               break label64;
            }

            if (!flag2) {
               return;
            }
         }

         var10000 = intVal11;
      }

      int var1 = var10000;
      boolean var2 = flag1;

      try {
         intVal11 = 0;
         fn457();
         flag4 = false;
         flag2 = false;
      } finally {
         intVal11 = var1;
         flag1 = var2;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void fn457() {
      boolean var34 = false;
      int var10000 = ClassicClickGuiScreen.fn365();
      flag1 = false;
      int var0 = var10000;
      var10000 = ((flag3) ? 1 : 0);
      if (var0 == 0) {
         if (flag3) {
            return;
         }

         var10000 = ((flag4) ? 1 : 0);
      }

      label413: {
         if (var0 == 0) {
            if (var10000 != 0) {
               break label413;
            }

            var10000 = ((flag2) ? 1 : 0);
         }

         if (var0 == 0) {
            if (var10000 != 0) {
               break label413;
            }

            var10000 = intVal11;
         }

         if (var10000 < 6) {
            return;
         }
      }

      class_310 var1 = class_310.method_1551();
      class_276 var2 = var1.method_1522();
      GpuTexture var5 = var2.method_30277();
      GpuTexture var30 = var5;
      if (var0 == 0) {
         if (!(var5 instanceof class_10868)) {
            return;
         }

         var30 = var5;
      }

      class_10868 var3 = (class_10868)var30;
      var5 = var2.method_30278();
      GpuTexture var31 = var5;
      if (var0 == 0) {
         if (!(var5 instanceof class_10868)) {
            return;
         }

         var31 = var5;
      }

      class_10868 var4 = (class_10868)var31;
      field1.fn428();
      int var17 = GL32C.glGetInteger(fn15(9030, 8584349844301234522L));
      boolean var13 = false /* VF: Semaphore variable */;

      label434: {
         label379: {
            try {
               int var37;
               label306: {
                  label305: {
                     var13 = true;
                     GL32C.glBindVertexArray(intVal4);
                     GL32C.glActiveTexture(33984);
                     var10000 = intVal9;
                     var37 = var2.field_1482;
                     if (var0 == 0) {
                        if (intVal9 == var2.field_1482) {
                           var10000 = intVal10;
                           var37 = var2.field_1481;
                           if (var0 != 0) {
                              break label306;
                           }

                           if (intVal10 == var2.field_1481) {
                              break label305;
                           }
                        }

                        intVal9 = var2.field_1482;
                        intVal10 = var2.field_1481;
                        GL32C.glBindTexture(fn15(5029, 4839843632592744919L), intVal7);
                        GL32C.glTexImage2D(3553, 0, 32856, intVal9, intVal10, 0, 6408, 5121, 0L);
                        GL32C.glBindFramebuffer(36160, intVal5);
                        var10000 = 36160;
                        var37 = 36064;
                     }

                     GL32C.glFramebufferTexture2D(var10000, var37, 3553, intVal7, 0);
                     fn455();
                  }

                  GL32C.glBindFramebuffer(36160, intVal6);
                  GL32C.glFramebufferTexture2D(36160, 36064, 3553, var3.method_68427(), 0);
                  GL32C.glFramebufferTexture2D(36160, 36096, 3553, var4.method_68427(), 0);
                  fn455();
                  var10000 = 0;
                  var37 = 0;
               }

               label320: {
                  label416: {
                     GL32C.glViewport(var10000, var37, intVal9, intVal10);
                     var34 = flag4;
                     label318:
                     if (var0 == 0) {
                        if (!flag4) {
                           var34 = flag2;
                           if (var0 != 0) {
                              break label318;
                           }

                           if (!flag2) {
                              break label416;
                           }
                        }

                        var34 = fn1(var1.field_1687);
                     }

                     if (var0 != 0) {
                        break label320;
                     }

                     if (var34) {
                        var34 = (1 != 0);
                        break label320;
                     }
                  }

                  var34 = (0 != 0);
               }

               byte var6;
               var6 = (byte)((var34) ? 1 : 0);
               var10000 = ((flag2) ? 1 : 0);
               label327:
               if (var0 == 0) {
                  if (flag2) {
                     var10000 = var6;
                     if (var0 != 0) {
                        break label327;
                     }

                     if (var6 == 0) {
                        fn21(3, intVal12);
                        fn5(var1);
                     }
                  }

                  fn21(2, intVal8);
                  fn21(1, var4.method_68427());
                  fn21(0, var3.method_68427());
                  GL32C.glBindFramebuffer(fn15(24025, 8342070120486354898L), intVal5);
                  var10000 = ((flag4) ? 1 : 0);
               }

               label339: {
                  label418: {
                     if (var0 == 0) {
                        if (var10000 == 0) {
                           var10000 = ((flag2) ? 1 : 0);
                           if (var0 != 0) {
                              break label339;
                           }

                           if (!flag2) {
                              break label418;
                           }
                        }

                        fn48(intVal1);
                        var10000 = fn3(intVal1, "indoors");
                     }

                     var37 = var6;
                     if (var0 == 0) {
                        var37 = var6 != 0 ? 1 : 0;
                     }

                     GL32C.glUniform1i(var10000, var37);
                     GL32C.glUniform1i(fn3(intVal1, "shelter"), 3);
                     GL32C.glUniform2f(fn3(intVal1, "gridBase"), intVal13, intVal14);
                     GL32C.glDrawArrays(4, 0, 3);
                     GL32C.glBindFramebuffer(fn15(11806, 6162794413619563548L), intVal5);
                     GL32C.glBindFramebuffer(36009, intVal6);
                  }

                  GL32C.glBlitFramebuffer(0, 0, intVal9, intVal10, 0, 0, intVal9, intVal10, 16384, 9728);
                  GL32C.glBindFramebuffer(36160, intVal6);
                  fn21(1, 0);
                  fn21(0, intVal7);
                  GL32C.glEnable(fn15(25936, 1006590438963054368L));
                  GL32C.glDepthFunc(515);
                  var10000 = intVal11;
               }

               if (var0 == 0) {
                  label354:
                  if (var10000 >= 6) {
                     int var7 = intVal2;
                     fn48(var7);
                     GlassPlayer var8 = GlassPlayer.field1;
                     GL32C.glUniform4f(fn3(var7, "optics"), var8.field2.fn718(), var8.field3.fn718(), var8.field4.fn718(), var8.field6.fn718());
                     fn1(var7, "tint", var8.field5.fn50(0.0F));
                     GL32C.glDepthMask(true);
                     int var9 = 0;

                     while (var9 < intVal11) {
                        fn1(var7, "model", arr1[var9]);
                        GL32C.glDrawArrays(4, 0, 36);
                        var9++;
                        if (var0 != 0) {
                           break label354;
                        }

                        if (var0 != 0) {
                           break;
                        }
                     }

                     GL32C.glDepthMask(false);
                  }

                  var10000 = var6;
               }

               if (var0 != 0) {
                  var13 = false;
                  break label434;
               }

               label375:
               if (var10000 == 0) {
                  label422: {
                     var10000 = ((flag2) ? 1 : 0);
                     if (var0 == 0) {
                        if (flag2) {
                           break label422;
                        }

                        var10000 = ((flag4) ? 1 : 0);
                     }

                     if (var0 != 0) {
                        var13 = false;
                        break label434;
                     }

                     if (var10000 == 0) {
                        var13 = false;
                        break label375;
                     }
                  }

                  Rain var18 = Rain.field9;
                  int var19 = intVal3;
                  fn48(var19);
                  GL32C.glUniform4f(fn3(var19, "fall"), var18.fn114(), var18.fn115(), var18.field10.fn718(), var18.fn116());
                  fn1(var19, "dropColor", var18.fn118());
                  GL32C.glUniform1f(fn3(var19, "alpha"), var18.fn117());
                  GL32C.glEnable(fn15(19088, 2191535116269103290L));
                  GL32C.glBlendFuncSeparate(770, 771, 1, 771);
                  var10000 = ((flag2) ? 1 : 0);
                  if (var0 == 0) {
                     if (flag2) {
                        GL32C.glDepthMask(false);
                        GL32C.glUniform1i(fn3(var19, "shelter"), 3);
                        GL32C.glUniform2f(fn3(var19, "gridBase"), intVal13, intVal14);
                        GL32C.glUniform1i(fn3(var19, "mote"), 0);
                        GL32C.glDrawArraysInstanced(4, 0, 6, (int)(var18.fn87() * 26.0F));
                     }

                     var10000 = ((flag4) ? 1 : 0);
                  }

                  if (var0 != 0) {
                     var13 = false;
                     break label434;
                  }

                  if (var10000 != 0) {
                     GL32C.glUniform1i(fn3(var19, "mote"), 1);
                     GL32C.glDrawArraysInstanced(4, 0, 6, (int)(CustomSky.field1.field18.fn718() * 480.0F));
                     var13 = false;
                  } else {
                     var13 = false;
                  }
               } else {
                  var13 = false;
               }
            } catch (Throwable var14) {
               fn16(var14);
               var13 = false;
               break label379;
            } finally {
               if (var13) {
                  GL32C.glDepthFunc(var17);
                  field1.fn429();
                  intVal11 = 0;
               }
            }

            GL32C.glDepthFunc(var17);
            field1.fn429();
            var10000 = 0;
            break label434;
         }

         GL32C.glDepthFunc(var17);
         field1.fn429();
         intVal11 = 0;
         return;
      }

      intVal11 = var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      long[] IlIIlIlIllIlIIIIlI = null;
      char[] var47 = null;
      String[] var21 = new String[43];
      int var19 = 0;
      String var18 = "Då\u0019ÖX\u000730\nÒ_\u0000o\u0004FÙ$%\u0004fó,î\u0005{¿\u008d\u0003²\u0005ëØ;\u00ad \u0005\u0089'2Q¤\u001d\u0099àÄõ\u00add{\u00998\u0011¦\u0093:æµ\u0093\u0095\u008cd¶\u0098\u009e\u009a\nÐQÖ:\u001b\u0005»¿\u0082\u0002µ\u0007Âò\u0003\u00ad¿4Ù\u0003b\u0091Ú\bý¼\\\u0015Ådc\u0001\t\u0085pL}\u0010Ï\u009a\ra\u0004ô\u009aq\\\u0004\u0012*FR\u0006Ý\u009b6[\u0007-\u0007XÌ\u0006éº0\u001e\u000b¡\u008b3Y\u0016\u0002úÖyY\u009d\u0004Ø\u008cÔI\b\u0002oÙ\u008ae©\n\u0004\u0004´ú¸C\u0014\u0007\u007f\"îdÅétò^\u0017«ç\u0010ö\u009c\u0000ã¿?\b+MüÎÁ!\u009e\u0015\u0004Z°\u0084Î\u0005§×÷¤\n\u0005\u001e÷ÌÊà\u0006ç\u0010Ü\u009d\u0014î\u0005ècT¦:\u0003M¥~\u0007\u0089Xåû-³\u0006\u000bE²½ûÑz\u009b@²\u0018\u008e\u0012\u008d\u0087è\u0005ÿ\u0084R£I\u009d\u0007Ì\"\u0013\u0016¾^Þ\u00034<²\u0002\u008a>\u0007ÏOzk2\u0083\u008e\u00036ï¬\t \u0015\u0004zå¡\"Ø@\u0004&÷yà\u0005uFq\u0010ò\u0003\u0006¬ß\u0007\u007fâìjx¸X";
      int var20 = "Då\u0019ÖX\u000730\nÒ_\u0000o\u0004FÙ$%\u0004fó,î\u0005{¿\u008d\u0003²\u0005ëØ;\u00ad \u0005\u0089'2Q¤\u001d\u0099àÄõ\u00add{\u00998\u0011¦\u0093:æµ\u0093\u0095\u008cd¶\u0098\u009e\u009a\nÐQÖ:\u001b\u0005»¿\u0082\u0002µ\u0007Âò\u0003\u00ad¿4Ù\u0003b\u0091Ú\bý¼\\\u0015Ådc\u0001\t\u0085pL}\u0010Ï\u009a\ra\u0004ô\u009aq\\\u0004\u0012*FR\u0006Ý\u009b6[\u0007-\u0007XÌ\u0006éº0\u001e\u000b¡\u008b3Y\u0016\u0002úÖyY\u009d\u0004Ø\u008cÔI\b\u0002oÙ\u008ae©\n\u0004\u0004´ú¸C\u0014\u0007\u007f\"îdÅétò^\u0017«ç\u0010ö\u009c\u0000ã¿?\b+MüÎÁ!\u009e\u0015\u0004Z°\u0084Î\u0005§×÷¤\n\u0005\u001e÷ÌÊà\u0006ç\u0010Ü\u009d\u0014î\u0005ècT¦:\u0003M¥~\u0007\u0089Xåû-³\u0006\u000bE²½ûÑz\u009b@²\u0018\u008e\u0012\u008d\u0087è\u0005ÿ\u0084R£I\u009d\u0007Ì\"\u0013\u0016¾^Þ\u00034<²\u0002\u008a>\u0007ÏOzk2\u0083\u008e\u00036ï¬\t \u0015\u0004zå¡\"Ø@\u0004&÷yà\u0005uFq\u0010ò\u0003\u0006¬ß\u0007\u007fâìjx¸X"
         .length();
      char var17 = 5;
      int var27 = -1;

      label99:
      while (true) {
         byte var10000 = 80;
         String var10001 = var18.substring(++var27, var27 + var17);
         byte var10002 = -1;

         while (true) {
            label94: {
               char[] var55 = var10001.toCharArray();
               int var10004 = var55.length;
               int var22 = 0;
               int var58 = var10000;
               var47 = var55;
               int var35 = var10004;
               int var67;
               char[] var75;
               int var10006;
               if (var10004 <= 1) {
                  var75 = var55;
                  var67 = var10000;
                  var10006 = var22;
               } else {
                  var58 = var10000;
                  var35 = var10004;
                  if (var10004 <= var22) {
                     break label94;
                  }

                  var75 = var55;
                  var67 = var10000;
                  var10006 = var22;
               }

               while (true) {
                  var75[var10006] = (char)(var75[var10006] ^ var67 ^ switch (var22 % 7) {
                     case 0 -> 10;
                     case 1 -> 115;
                     case 2 -> 96;
                     case 3 -> 11;
                     case 4 -> 14;
                     case 5 -> 74;
                     default -> 68;
                  });
                  var22++;
                  if (var58 == 0) {
                     var10006 = var58;
                     var75 = var47;
                     var67 = var58;
                  } else {
                     if (var35 <= var22) {
                        break;
                     }

                     var75 = var47;
                     var67 = var58;
                     var10006 = var22;
                  }
               }
            }

            String var60 = new String(var47).intern();
            switch (var10002) {
               case 0:
                  var21[var19++] = var60;
                  if ((var27 += var17) >= var20) {
                     arr8 = var21;
                     arr9 = new String[43];
                     long var8 = 3474470461454411744L;
                     long[] var14 = new long[80];
                     int var11 = 0;
                     String var12 = "½«F\u0086¬¯MZ!\u0088Ï\u0081ã[\u0093\u0006)dFÉ§\u0013Ä/0\u008eç<\u0012\u0017\u0018\u0087ß&qòE\u00967Ju6\u001f:Ãë¸{\u0080t\u0085\u0083´1MÏÍÍ^Zã\u009e.µÅ\u007fù\u001aëäÖÀ¾µÂ¾h'\u0093\u0016'\u0091y\u0093\u001aØûÜZ_\b4G¨Tá´\u001e\u0086)o\u0082NÜ¡B\u0089S5N,§²¢÷ú·¹g0<;\u0087>çn\u0090ºÙ\u000f\u008cCçÕ\u0018NeæNQÇËOûH»§\u0019lÔZÏ\u0013ôfó\"y5\u0097\u0012ÔC^\u0095§ÈÓ9ÔÔB)®\u0005\"Õg;ÃÙSø\u007fo÷\u0005\u0087G£\u001c\u0090»9\u001a¾S\u0090D¸\u009d©\u0094æÝûõÚ\u0089:ì)él7®¿\fa\u0081\u0019\u0003t+ÚÆ\f÷¾Ë\u0003xOEµuÍ\u0093ßâæ\u0014#ä!nê\u0091Ç\u0098\u0004û<\u0089²:ü\"±%×¸\u001c\u000euþ\u0016\u0003Öfx¾zé!´Ü»Gl×G\u001aaÇïXy^\u0004V°]=øù^¦H\nÅ\f\u0093\u0091\rÿ@ë\u0000ZÃ\u0096\rðº^6pqÅÿQ¦ÿöúh\u0002ºÁ\u0082Îá^±øßVhÏ1\u0081Ê\u0004?-·ÙêEP\u0096ë\u0084\u001f`+llñÒ\u007f\u008cÇ!Y\u0012M7®©4|Ò\u00adÎ½:8=\u0091ùµ¦\u009dë\u0003Õâ\u001d'T%zh±go;D*à?\u000e=ëgåòbÄefg\b\u0019\u0086\u0088ÞÁ\u0092¨U\u0093N\u0089\u0001\u008d\u000e\u0091(bï/ê\u0096æô7^\n\u0096\u001aþÉE\u0094#t!+Wh\u00ad×Ø\u001d¦-ÀknT\u009bw\u0011&\u008d]æ\u0012Mã\u0013tZªïh* Þ\u001aBk0Õ\u0017@2\fþ'¨\u0007\u000bwô¾\u0002\u008a\u001e¤\róÒÒo\u008fº\u001cL.ÍQ\u0016Ì³\u009bÖ®©z\u0014\u008a¯ãÝ\fßZO)!k±K\\%\u0087\u0082é\u0081w\u0000\u0097þe\u000b\u0093#RO¿\u0016}å\f\rc\fZ\u001fCÁÁ\u008a[±\u0089äÐ\u008a!\u0089\u0084\u0005\u007fd\u0093³\u008a\u0082à\u0012þd\u0018Ø\u007fìG\u0091´\u0010\u0086\u0014ÃÊ'\u000b'~ñ·7\u0084Ø\nÞ\u0092Ö\u0015]Ã\u0087\bI\rÍa{\u0013Æ";
                     int var13 = "½«F\u0086¬¯MZ!\u0088Ï\u0081ã[\u0093\u0006)dFÉ§\u0013Ä/0\u008eç<\u0012\u0017\u0018\u0087ß&qòE\u00967Ju6\u001f:Ãë¸{\u0080t\u0085\u0083´1MÏÍÍ^Zã\u009e.µÅ\u007fù\u001aëäÖÀ¾µÂ¾h'\u0093\u0016'\u0091y\u0093\u001aØûÜZ_\b4G¨Tá´\u001e\u0086)o\u0082NÜ¡B\u0089S5N,§²¢÷ú·¹g0<;\u0087>çn\u0090ºÙ\u000f\u008cCçÕ\u0018NeæNQÇËOûH»§\u0019lÔZÏ\u0013ôfó\"y5\u0097\u0012ÔC^\u0095§ÈÓ9ÔÔB)®\u0005\"Õg;ÃÙSø\u007fo÷\u0005\u0087G£\u001c\u0090»9\u001a¾S\u0090D¸\u009d©\u0094æÝûõÚ\u0089:ì)él7®¿\fa\u0081\u0019\u0003t+ÚÆ\f÷¾Ë\u0003xOEµuÍ\u0093ßâæ\u0014#ä!nê\u0091Ç\u0098\u0004û<\u0089²:ü\"±%×¸\u001c\u000euþ\u0016\u0003Öfx¾zé!´Ü»Gl×G\u001aaÇïXy^\u0004V°]=øù^¦H\nÅ\f\u0093\u0091\rÿ@ë\u0000ZÃ\u0096\rðº^6pqÅÿQ¦ÿöúh\u0002ºÁ\u0082Îá^±øßVhÏ1\u0081Ê\u0004?-·ÙêEP\u0096ë\u0084\u001f`+llñÒ\u007f\u008cÇ!Y\u0012M7®©4|Ò\u00adÎ½:8=\u0091ùµ¦\u009dë\u0003Õâ\u001d'T%zh±go;D*à?\u000e=ëgåòbÄefg\b\u0019\u0086\u0088ÞÁ\u0092¨U\u0093N\u0089\u0001\u008d\u000e\u0091(bï/ê\u0096æô7^\n\u0096\u001aþÉE\u0094#t!+Wh\u00ad×Ø\u001d¦-ÀknT\u009bw\u0011&\u008d]æ\u0012Mã\u0013tZªïh* Þ\u001aBk0Õ\u0017@2\fþ'¨\u0007\u000bwô¾\u0002\u008a\u001e¤\róÒÒo\u008fº\u001cL.ÍQ\u0016Ì³\u009bÖ®©z\u0014\u008a¯ãÝ\fßZO)!k±K\\%\u0087\u0082é\u0081w\u0000\u0097þe\u000b\u0093#RO¿\u0016}å\f\rc\fZ\u001fCÁÁ\u008a[±\u0089äÐ\u008a!\u0089\u0084\u0005\u007fd\u0093³\u008a\u0082à\u0012þd\u0018Ø\u007fìG\u0091´\u0010\u0086\u0014ÃÊ'\u000b'~ñ·7\u0084Ø\nÞ\u0092Ö\u0015]Ã\u0087\bI\rÍa{\u0013Æ"
                        .length();
                     int var10 = 0;
                     label73:
                     while (true) {
                        int var37 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var37, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var29 = var14;
                        int var38 = var11++;
                        long var51 = (var15[0] & 255L) << 56
                           | (var15[1] & 255L) << 48
                           | (var15[2] & 255L) << 40
                           | (var15[3] & 255L) << 32
                           | (var15[4] & 255L) << 24
                           | (var15[5] & 255L) << 16
                           | (var15[6] & 255L) << 8
                           | var15[7] & 255L;
                        byte var61 = -1;

                        while (true) {
                           long var72 = var51 ^ var8;
                           switch (var61) {
                              case 0:
                                 var29[var38] = var72;
                                 if (var10 >= var13) {
                                    arr10 = var14;
                                    arr11 = new Integer[80];
                                    long var0 = 2762897853604645304L;
                                    long[] var6 = new long[4];
                                    int var3 = 0;
                                    String var4 = "R\u0015B$Âì\u001dó?ëR0!þÒÄ";
                                    int var5 = "R\u0015B$Âì\u001dó?ëR0!þÒÄ".length();
                                    int var2 = 0;
                                    label63:
                                    while (true) {
                                       int var40 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var40, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       long[] var30 = var6;
                                       int var41 = var3++;
                                       long var53 = (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L;
                                       byte var63 = -1;

                                       while (true) {
                                          var72 = var53 ^ var0;
                                          switch (var63) {
                                             case 0:
                                                var30[var41] = var72;
                                                if (var2 >= var5) {
                                                   IlIIlIlIllIlIIIIlI = var6;

                                                   field1 = new GlShaderProgram();
                                                   field2 = new Matrix4f();
                                                   field3 = new Matrix4f();
                                                   arr1 = new Matrix4f[fn15(5231, 4384367629583578643L)];
                                                   arr2 = new float[16];
                                                   field4 = BufferUtils.createFloatBuffer(10000);
                                                   mcObj1 = new class_2339();
                                                   field5 = new WeakReference<>(null);
                                                   longVal2 = System.nanoTime();
                                                   map1 = new HashMap<>();
                                                   map2 = new HashMap<>();
                                                   map3 = new HashMap<>();
                                                   arr3 = new float[fn15(21280, 5813659386004091189L)];
                                                   arr4 = new float[10000];
                                                   arr5 = new int[4096];
                                                   arr6 = new int[32768];
                                                   arr7 = new int[]{1, -1, 32, -32, 1024, -1024};
                                                   field6 = new WeakReference<>(null);

                                                   for (int var23 = 0; var23 < arr1.length; var23++) {
                                                      arr1[var23] = new Matrix4f();
                                                   }

                                                   break label999;
                                                }
                                                break;
                                             default:
                                                var30[var41] = var72;
                                                if (var2 < var5) {
                                                   continue label63;
                                                }

                                                var4 = "Ll.½\u0089x¬z<ç\r\"\u009dÝ¥Â";
                                                var5 = "Ll.½\u0089x¬z<ç\r\"\u009dÝ¥Â".length();
                                                var2 = 0;
                                          }

                                          int var42 = var2;
                                          var2 += 8;
                                          var7 = var4.substring(var42, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                          var30 = var6;
                                          var41 = var3++;
                                          var53 = (var7[0] & 255L) << 56
                                             | (var7[1] & 255L) << 48
                                             | (var7[2] & 255L) << 40
                                             | (var7[3] & 255L) << 32
                                             | (var7[4] & 255L) << 24
                                             | (var7[5] & 255L) << 16
                                             | (var7[6] & 255L) << 8
                                             | var7[7] & 255L;
                                          var63 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var29[var38] = var72;
                                 if (var10 < var13) {
                                    continue label73;
                                 }

                                 var12 = "\u000e»-îÓ\u009f\u0011ÿ¸Ó\u008f\n¹q\u0089\u008f";
                                 var13 = "\u000e»-îÓ\u009f\u0011ÿ¸Ó\u008f\n¹q\u0089\u008f".length();
                                 var10 = 0;
                           }

                           int var39 = var10;
                           var10 += 8;
                           var15 = var12.substring(var39, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var29 = var14;
                           var38 = var11++;
                           var51 = (var15[0] & 255L) << 56
                              | (var15[1] & 255L) << 48
                              | (var15[2] & 255L) << 40
                              | (var15[3] & 255L) << 32
                              | (var15[4] & 255L) << 24
                              | (var15[5] & 255L) << 16
                              | (var15[6] & 255L) << 8
                              | var15[7] & 255L;
                           var61 = 0;
                        }
                     }
                  }

                  var17 = var18.charAt(var27);
                  break;
               default:
                  var21[var19++] = var60;
                  if ((var27 += var17) < var20) {
                     var17 = var18.charAt(var27);
                     continue label99;
                  }

                  var18 = "\bã\u009c){b|\u008a\u000eaéU\u008f\u0011=CÊÿó\"gU)ÒÜWÅð`¡ìâ&áø\u0012GÆp\u0007ã³òÍ6Á\u001c";
                  var20 = "\bã\u009c){b|\u008a\u000eaéU\u008f\u0011=CÊÿó\"gU)ÒÜWÅð`¡ìâ&áø\u0012GÆp\u0007ã³òÍ6Á\u001c".length();
                  var17 = '\'';
                  var27 = -1;
            }

            var10000 = 92;
            var10001 = var18.substring(++var27, var27 + var17);
            var10002 = 0;
         }
      }
         }
   }

   private static Throwable fn17(Throwable var0) {
      return var0;
   }

   private static String fn22(int var0, int var1) {
      int var2 = (var0 ^ 11499) & 65535;
      if (arr9[var2] == null) {
         char[] var3 = arr8[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 208;
            case 1 -> 14;
            case 2 -> 156;
            case 3 -> 230;
            case 4 -> 182;
            case 5 -> 219;
            case 6 -> 233;
            case 7 -> 67;
            case 8 -> 28;
            case 9 -> 170;
            case 10 -> 97;
            case 11 -> 96;
            case 12 -> 191;
            case 13 -> 73;
            case 14 -> 150;
            case 15 -> 178;
            case 16 -> 227;
            case 17 -> 240;
            case 18 -> 2;
            case 19 -> 94;
            case 20 -> 184;
            case 21 -> 7;
            case 22 -> 95;
            case 23 -> 98;
            case 24 -> 9;
            case 25 -> 225;
            case 26 -> 17;
            case 27 -> 217;
            case 28 -> 53;
            case 29 -> 183;
            case 30 -> 112;
            case 31 -> 132;
            case 32 -> 113;
            case 33 -> 213;
            case 34 -> 54;
            case 35 -> 152;
            case 36 -> 129;
            case 37 -> 36;
            case 38 -> 189;
            case 39 -> 241;
            case 40 -> 33;
            case 41 -> 57;
            case 42 -> 1;
            case 43 -> 181;
            case 44 -> 226;
            case 45 -> 49;
            case 46 -> 58;
            case 47 -> 123;
            case 48 -> 87;
            case 49 -> 41;
            case 50 -> 242;
            case 51 -> 55;
            case 52 -> 164;
            case 53 -> 162;
            case 54 -> 160;
            case 55 -> 215;
            case 56 -> 138;
            case 57 -> 173;
            case 58 -> 171;
            case 59 -> 158;
            case 60 -> 197;
            case 61 -> 120;
            case 62 -> 34;
            case 63 -> 236;
            case 64 -> 64;
            case 65 -> 70;
            case 66 -> 61;
            case 67 -> 133;
            case 68 -> 18;
            case 69 -> 46;
            case 70 -> 43;
            case 71 -> 128;
            case 72 -> 76;
            case 73 -> 3;
            case 74 -> 140;
            case 75 -> 194;
            case 76 -> 188;
            case 77 -> 228;
            case 78 -> 220;
            case 79 -> 212;
            case 80 -> 89;
            case 81 -> 104;
            case 82 -> 48;
            case 83 -> 166;
            case 84 -> 193;
            case 85 -> 231;
            case 86 -> 154;
            case 87 -> 107;
            case 88 -> 63;
            case 89 -> 237;
            case 90 -> 137;
            case 91 -> 32;
            case 92 -> 16;
            case 93 -> 153;
            case 94 -> 172;
            case 95 -> 124;
            case 96 -> 88;
            case 97 -> 255;
            case 98 -> 99;
            case 99 -> 165;
            case 100 -> 175;
            case 101 -> 244;
            case 102 -> 235;
            case 103 -> 134;
            case 104 -> 209;
            case 105 -> 127;
            case 106 -> 68;
            case 107 -> 246;
            case 108 -> 40;
            case 109 -> 38;
            case 110 -> 26;
            case 111 -> 19;
            case 112 -> 20;
            case 113 -> 22;
            case 114 -> 31;
            case 115 -> 80;
            case 116 -> 239;
            case 117 -> 116;
            case 118 -> 207;
            case 119 -> 247;
            case 120 -> 179;
            case 121 -> 42;
            case 122 -> 11;
            case 123 -> 176;
            case 124 -> 218;
            case 125 -> 65;
            case 126 -> 12;
            case 127 -> 221;
            case 128 -> 151;
            case 129 -> 60;
            case 130 -> 101;
            case 131 -> 161;
            case 132 -> 238;
            case 133 -> 119;
            case 134 -> 224;
            case 135 -> 168;
            case 136 -> 143;
            case 137 -> 198;
            case 138 -> 144;
            case 139 -> 254;
            case 140 -> 10;
            case 141 -> 66;
            case 142 -> 115;
            case 143 -> 117;
            case 144 -> 206;
            case 145 -> 93;
            case 146 -> 249;
            case 147 -> 253;
            case 148 -> 187;
            case 149 -> 200;
            case 150 -> 25;
            case 151 -> 35;
            case 152 -> 92;
            case 153 -> 163;
            case 154 -> 82;
            case 155 -> 243;
            case 156 -> 142;
            case 157 -> 81;
            case 158 -> 121;
            case 159 -> 30;
            case 160 -> 149;
            case 161 -> 251;
            case 162 -> 125;
            case 163 -> 210;
            case 164 -> 146;
            case 165 -> 21;
            case 166 -> 23;
            case 167 -> 105;
            case 168 -> 39;
            case 169 -> 211;
            case 170 -> 103;
            case 171 -> 232;
            case 172 -> 139;
            case 173 -> 83;
            case 174 -> 205;
            case 175 -> 155;
            case 176 -> 118;
            case 177 -> 44;
            case 178 -> 169;
            case 179 -> 5;
            case 180 -> 50;
            case 181 -> 130;
            case 182 -> 229;
            case 183 -> 13;
            case 184 -> 85;
            case 185 -> 56;
            case 186 -> 52;
            case 187 -> 131;
            case 188 -> 84;
            case 189 -> 71;
            case 190 -> 214;
            case 191 -> 201;
            case 192 -> 252;
            case 193 -> 69;
            case 194 -> 136;
            case 195 -> 62;
            case 196 -> 174;
            case 197 -> 78;
            case 198 -> 126;
            case 199 -> 190;
            case 200 -> 59;
            case 201 -> 106;
            case 202 -> 109;
            case 203 -> 74;
            case 204 -> 72;
            case 205 -> 248;
            case 206 -> 159;
            case 207 -> 192;
            case 208 -> 86;
            case 209 -> 135;
            case 210 -> 90;
            case 211 -> 91;
            case 212 -> 4;
            case 213 -> 202;
            case 214 -> 24;
            case 215 -> 6;
            case 216 -> 216;
            case 217 -> 102;
            case 218 -> 234;
            case 219 -> 199;
            case 220 -> 180;
            case 221 -> 157;
            case 222 -> 250;
            case 223 -> 177;
            case 224 -> 29;
            case 225 -> 223;
            case 226 -> 195;
            case 227 -> 110;
            case 228 -> 75;
            case 229 -> 47;
            case 230 -> 45;
            case 231 -> 245;
            case 232 -> 114;
            case 233 -> 167;
            case 234 -> 147;
            case 235 -> 79;
            case 236 -> 27;
            case 237 -> 145;
            case 238 -> 222;
            case 239 -> 111;
            case 240 -> 148;
            case 241 -> 186;
            case 242 -> 51;
            case 243 -> 37;
            case 244 -> 203;
            case 245 -> 108;
            case 246 -> 122;
            case 247 -> 204;
            case 248 -> 141;
            case 249 -> 100;
            case 250 -> 196;
            case 251 -> 77;
            case 252 -> 15;
            case 253 -> 8;
            case 254 -> 185;
            default -> 0;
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

         arr9[var2] = new String(var3).intern();
      }

      return arr9[var2];
   }

   private static int fn15(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25138;
      if (arr11[var3] == null) {
         arr11[var3] = (int)(arr10[var3] ^ var1);
      }

      return arr11[var3];
   }
}
