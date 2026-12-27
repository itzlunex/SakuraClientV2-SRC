package sakura.screen;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_10868;
import net.minecraft.class_276;
import org.lwjgl.BufferUtils;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.nanovg.NanoVGGL3;
import org.lwjgl.opengl.GL32C;
import sakura.module.ModuleRecord2;

public final class GlassBlurRenderer {
   public static GlassBlurRenderer field1;
   private final GlShaderProgram field2 = new GlShaderProgram();
   private final int[] arr1 = new int[5];
   private final int[] arr2 = new int[6];
   private final ByteBuffer[] arr3 = new ByteBuffer[3];
   private final ByteBuffer field3 = BufferUtils.createByteBuffer(9216);
   private final Map<String, Integer> map1 = new HashMap<>();
   private int intVal1;
   private int intVal2;
   private int intVal3;
   private int intVal4;
   private int intVal5;
   private int intVal6;
   private int intVal7;
   private int intVal8;
   private int intVal9;
   private int intVal10;
   private int intVal11;
   private int intVal12;
   private int intVal13;
   private int intVal14;
   private long longVal1;
   private float floatVal1;
   private long longVal2;
   private boolean flag1;
   public static volatile boolean flag2;
   private static long[] arr4;
   private static Integer[] arr5;

   private static byte[] fn70(String param0) {
      try (java.io.InputStream var2 = GlassBlurRenderer.class.getResourceAsStream("/assets/sakura/glass/" + param0)) {
         return java.util.Objects.requireNonNull(var2, param0).readAllBytes();
      } catch (java.io.IOException var2) {
         throw new java.io.UncheckedIOException(var2);
      }
   }

   private int fn4(int var1, String var2) {
      int var10000 = ClassicClickGuiScreen.fn366();
      int var4 = GL32C.glCreateShader(var1);
      int var3 = var10000;
      GL32C.glShaderSource(var4, new String(fn70(var2), StandardCharsets.UTF_8));
      GL32C.glCompileShader(var4);
      var10000 = GL32C.glGetShaderi(var4, 35713);
      if (var3 != 0) {
         if (var10000 == 0) {
            throw new IllegalStateException(GL32C.glGetShaderInfoLog(var4));
         }

         var10000 = var4;
      }

      return var10000;
   }

   private int fn71(String var1) {
      int var3 = GL32C.glCreateProgram();
      int var4 = this.fn4(35633, "quad.vert");
      int var5 = this.fn4(35632, var1);
      int var10000 = ClassicClickGuiScreen.fn365();
      GL32C.glAttachShader(var3, var4);
      GL32C.glAttachShader(var3, var5);
      GL32C.glLinkProgram(var3);
      int var2 = var10000;
      GL32C.glDeleteShader(var4);
      GL32C.glDeleteShader(var5);
      var10000 = GL32C.glGetProgrami(var3, 35714);
      if (var2 == 0) {
         if (var10000 == 0) {
            throw new IllegalStateException(GL32C.glGetProgramInfoLog(var3));
         }

         var10000 = var3;
      }

      return var10000;
   }

   private void fn544() {
      this.intVal4 = this.fn71("glass.frag");
      this.intVal5 = this.fn71("kawase.frag");
      String[] var2 = "bounds uHueProtection uDesaturate light opacity uResolution uRect uRadius uBevel uThickness uRefraction uBlur uDispersion uReflection uTint uTintStrength uShadow shade uLightDir uSceneTex uBlurTex"
         .split(" ");
      int var3 = var2.length;
      int var10000 = ClassicClickGuiScreen.fn365();
      int var4 = 0;
      int var1 = var10000;

      while (true) {
         if (var4 < var3) {
            String var5 = var2[var4];
            this.map1.put(var5, GL32C.glGetUniformLocation(this.intVal4, var5));
            var4++;
            if (var1 != 0) {
               break;
            }

            if (var1 == 0) {
               continue;
            }
         }

         this.intVal6 = GL32C.glGetUniformLocation(this.intVal5, "source");
         this.intVal7 = GL32C.glGetUniformLocation(this.intVal5, "up");
         this.intVal8 = GL32C.glGetUniformLocation(this.intVal5, "bounds");
         break;
      }

      var10000 = this.intVal3;
      if (var1 == 0) {
         if (this.intVal3 != 0) {
            return;
         }

         this.intVal3 = GL32C.glGenVertexArrays();
         GL32C.glGenFramebuffers(this.arr2);
         GL32C.glGenTextures(this.arr1);
         this.longVal2 = NanoVGGL3.nvgCreate(1);
         long var11;
         var10000 = (var11 = this.longVal2 - 0L) == 0L ? 0 : (var11 < 0L ? -1 : 1);
      }

      if (var1 == 0) {
         if (var10000 == 0) {
            throw new IllegalStateException("NanoVG GL3");
         }

         var10000 = 0;
      }

      int var6 = var10000;

      while (var6 < 2) {
         byte[] var7 = fn70(var6 == 0 ? "poppins.ttf" : "poppins_medium.ttf");
         this.arr3[var6] = BufferUtils.createByteBuffer(var7.length).put(var7).flip();
         var10000 = NanoVG.nvgCreateFontMem(this.longVal2, var6 == 0 ? "body" : "medium", this.arr3[var6], false);
         if (var1 == 0) {
            if (var10000 < 0) {
               throw new IllegalStateException("Poppins");
            }

            var10000 = var6;
         }

         label72: {
            if (var10000 == 1) {
               byte[] var8 = fn70("inter.ttf");
               this.arr3[2] = BufferUtils.createByteBuffer(var8.length).put(var8).flip();
               if (var1 != 0) {
                  break label72;
               }

               if (NanoVG.nvgCreateFontMem(this.longVal2, "unicode", this.arr3[2], false) >= 0) {
                  NanoVG.nvgAddFallbackFont(this.longVal2, "body", "unicode");
                  NanoVG.nvgAddFallbackFont(this.longVal2, "medium", "unicode");
               }
            }

            var6++;
         }

         if (var1 != 0) {
            break;
         }
      }
   }

   private void fn24(int var1, int var2) {
      GL32C.glBindFramebuffer(36160, this.arr2[var1]);
      GL32C.glFramebufferTexture2D(36160, 36064, 3553, var2, 0);
      if (GL32C.glCheckFramebufferStatus(36160) != 36053) {
         throw new IllegalStateException("Glass attachment " + var1);
      }
   }

   private void fn25(int var1, int var2) {
      GL32C.glBindFramebuffer(36009, this.arr2[var2]);
      GL32C.glViewport(0, 0, this.intVal1 >> var2, this.intVal2 >> var2);
      GL32C.glBindTexture(fn17(30586, 2313137976239465142L), this.arr1[var1]);
      GL32C.glDrawArrays(5, 0, 4);
   }

   public void fn1(class_276 var1, float var2, int var3) {
      int var4;
      int var9;
      var9 = ClassicClickGuiScreen.fn365();
      this.field2.fn428();
      var4 = var9;
      var9 = ((flag2) ? 1 : 0);
      label191:
      if (var4 == 0) {
         if (flag2) {
            flag2 = false;
            var9 = this.intVal4;
            if (var4 != 0) {
               break label191;
            }

            if (this.intVal4 != 0) {
               GL32C.glDeleteProgram(this.intVal4);
               GL32C.glDeleteProgram(this.intVal5);
               this.intVal4 = 0;
            }
         }

         var9 = this.intVal4;
      }

      if (var4 == 0) {
         if (var9 == 0) {
            this.fn544();
         }

         this.floatVal1 = var2;
         GL32C.glBindVertexArray(this.intVal3);
         GL32C.glActiveTexture(fn17(10384, 2942692150260923718L));
         var9 = this.intVal1;
      }

      label183: {
         int var10001;
         label182: {
            label194: {
               if (var4 == 0) {
                  if (var9 == var1.field_1482) {
                     var9 = this.intVal2;
                     var10001 = var1.field_1481;
                     if (var4 != 0) {
                        break label182;
                     }

                     if (this.intVal2 == var1.field_1481) {
                        break label194;
                     }
                  }

                  this.intVal1 = var1.field_1482;
                  this.intVal2 = var1.field_1481;
                  var9 = 0;
               }

               int var5 = var9;

               while (var5 < 5) {
                  GL32C.glBindTexture(3553, this.arr1[var5]);
                  GL32C.glTexImage2D(3553, 0, 32856, this.intVal1 >> var5, this.intVal2 >> var5, 0, 6408, 5121, 0L);
                  GL32C.glTexParameteri(3553, 10241, 9729);
                  GL32C.glTexParameteri(3553, 10240, 9729);
                  GL32C.glTexParameteri(3553, 10242, 33071);
                  GL32C.glTexParameteri(3553, 10243, 33071);
                  this.fn24(var5, this.arr1[var5]);
                  var5++;
                  if (var4 != 0) {
                     break label183;
                  }

                  if (var4 != 0) {
                     break;
                  }
               }

               this.intVal9 = 0;
            }

            this.fn24(5, ((class_10868)var1.method_30277()).method_68427());
            GL32C.glBindFramebuffer(36009, this.arr2[0]);
            GL32C.glBlitFramebuffer(0, 0, this.intVal1, this.intVal2, 0, 0, this.intVal1, this.intVal2, 16384, 9728);
            GL32C.glUseProgram(this.intVal5);
            GL32C.glUniform1i(this.intVal6, 0);
            var9 = this.intVal7;
            var10001 = 0;
         }

         GL32C.glUniform1i(var9, var10001);
         GL32C.glUniform4f(this.intVal8, 0.0F, 0.0F, 1.0F, 1.0F);
      }

      int var6 = 0;

      while (true) {
         if (var6 < var3) {
            this.fn25(var6, var6 + 1);
            var6++;
            if (var4 != 0) {
               break;
            }

            if (var4 == 0) {
               continue;
            }
         }

         GL32C.glUniform1i(this.intVal7, 1);
         break;
      }

      var6 = var3;

      label151: {
         while (true) {
            if (var6 > 1) {
               this.fn25(var6, var6 - 1);
               var6--;
               if (var4 != 0) {
                  break;
               }

               if (var4 == 0) {
                  continue;
               }
            }

            var9 = this.intVal12;
            if (var4 != 0) {
               break label151;
            }

            if (this.intVal12 == 0) {
               this.intVal12 = GL32C.glGenBuffers();
               GL32C.glBindBuffer(35051, this.intVal12);
               GL32C.glBufferData(35051, this.field3.capacity(), 35041);
            }
            break;
         }

         long var16;
         var9 = (var16 = this.longVal1 - 0L) == 0L ? 0 : (var16 < 0L ? -1 : 1);
      }

      if (var4 == 0) {
         int var15;
         label137: {
            label136:
            if (var9 != 0) {
               label134: {
                  label133: {
                     var6 = GL32C.glClientWaitSync(this.longVal1, 0, 0L);
                     var9 = var6;
                     var15 = 37146;
                     if (var4 == 0) {
                        if (var6 != 37146) {
                           var9 = var6;
                           var15 = 37148;
                           if (var4 != 0) {
                              break label134;
                           }

                           if (var6 != 37148) {
                              break label133;
                           }
                        }

                        var9 = 35051;
                        var15 = this.intVal12;
                     }

                     GL32C.glBindBuffer(var9, var15);
                     GL32C.glGetBufferSubData(35051, 0L, this.field3);
                     this.intVal10 = this.intVal13;
                     this.intVal11 = this.intVal14;
                     GL32C.glDeleteSync(this.longVal1);
                     this.longVal1 = 0L;
                     if (var4 == 0) {
                        break label136;
                     }
                  }

                  var9 = var6;
                  var15 = 37149;
               }

               if (var4 != 0) {
                  break label137;
               }

               if (var9 == var15) {
                  GL32C.glDeleteSync(this.longVal1);
                  this.longVal1 = 0L;
               }
            }

            var9 = this.intVal9++;
            var15 = 12;
         }

         var9 %= var15;
      }

      label118:
      if (var4 == 0) {
         if (var9 == 0) {
            long var17;
            var9 = (var17 = this.longVal1 - 0L) == 0L ? 0 : (var17 < 0L ? -1 : 1);
            if (var4 != 0) {
               break label118;
            }

            if (var9 == 0) {
               this.intVal13 = Math.min(64, this.intVal1 >> 4);
               this.intVal14 = Math.min(36, this.intVal2 >> 4);
               GL32C.glBindFramebuffer(36008, this.arr2[1]);
               GL32C.glBindFramebuffer(36009, this.arr2[4]);
               GL32C.glBlitFramebuffer(0, 0, this.intVal1 >> 1, this.intVal2 >> 1, 0, 0, this.intVal13, this.intVal14, 16384, 9729);
               GL32C.glBindFramebuffer(36008, this.arr2[4]);
               GL32C.glBindBuffer(35051, this.intVal12);
               GL32C.glReadPixels(0, 0, this.intVal13, this.intVal14, 6408, 5121, 0L);
               this.longVal1 = GL32C.glFenceSync(37143, 0);
            }
         }

         GL32C.glBindBuffer(35051, 0);
         GL32C.glBindFramebuffer(36160, this.arr2[5]);
         GL32C.glViewport(0, 0, this.intVal1, this.intVal2);
         GL32C.glEnable(fn17(8863, 6952802602575918922L));
         GL32C.glBlendFuncSeparate(770, 771, 1, 771);
         GL32C.glUseProgram(this.intVal4);
         GL32C.glUniform2f(this.map1.get("uResolution"), this.intVal1, this.intVal2);
         GL32C.glBindTexture(fn17(30586, 2313137976239465142L), this.arr1[0]);
         GL32C.glUniform1i(this.map1.get("uSceneTex"), 0);
         GL32C.glActiveTexture(fn17(4385, 8974541835258709206L));
         GL32C.glBindTexture(3553, this.arr1[1]);
         GL32C.glUniform1i(this.map1.get("uBlurTex"), 1);
         var9 = fn17(614, 2063561299729012613L);
      }

      GL32C.glActiveTexture(var9);
   }

   public boolean fn1(float var1, float var2, float var3, float var4, boolean var5) {
      int var6 = ClassicClickGuiScreen.fn365();
      int var10000 = this.intVal10;
      if (var6 == 0) {
         if (this.intVal10 != 0) {
            if (var6 != 0) {
               return (this.intVal11 != 0);
            }

            if (this.intVal11 != 0) {
               float var7 = 0.0F;
               int var8 = 0;

               while (true) {
                  if (var8 < 5) {
                     var10000 = 0;
                     if (var6 != 0) {
                        break;
                     }

                     int var9 = 0;

                     label57: {
                        while (var9 < 3) {
                           int var10 = Math.clamp(
                              (long)((int)((var1 + var3 * (var8 + 0.5) / 5.0) * this.floatVal1 * this.intVal10 / this.intVal1)), 0, this.intVal10 - 1
                           );
                           int var11 = Math.clamp(
                              (long)(this.intVal11 - 1 - (int)((var2 + var4 * (var9 + 0.5) / 3.0) * this.floatVal1 * this.intVal11 / this.intVal2)),
                              0,
                              this.intVal11 - 1
                           );
                           int var12 = 4 * (var11 * this.intVal10 + var10);
                           var7 += 0.213F * (this.field3.get(var12) & 255)
                              + 0.715F * (this.field3.get(var12 + 1) & 255)
                              + 0.072F * (this.field3.get(var12 + 2) & 255);
                           var9++;
                           if (var6 != 0) {
                              break label57;
                           }

                           if (var6 != 0) {
                              break;
                           }
                        }

                        var8++;
                     }

                     if (var6 == 0) {
                        continue;
                     }
                  }

                  double var14;
                  var10000 = (var14 = var7 / 3825.0F - (var5 ? 0.48 : 0.64)) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
                  break;
               }

               if (var6 == 0) {
                  var10000 = var10000 > 0 ? 1 : 0;
               }

               return (var10000 != 0);
            }
         }

         var10000 = ((var5) ? 1 : 0);
      }

      return (var10000 != 0);
   }

   private void fn1(String var1, float var2) {
      GL32C.glUniform1f(this.map1.get(var1), var2);
   }

   public void fn1(float var1, float var2, float var3, float var4, ModuleRecord2 var5, boolean var6) {
      int var10000 = ClassicClickGuiScreen.fn366();
      var1 *= this.floatVal1;
      var3 *= this.floatVal1;
      var4 *= this.floatVal1;
      int var7 = var10000;
      var2 = this.intVal2 - var2 * this.floatVal1 - var4;
      float var8 = 3.0F * var5.floatVal2() * this.floatVal1;
      GL32C.glUniform4f(
         this.map1.get("bounds"),
         (var1 - var8) / this.intVal1,
         (var2 - var8) / this.intVal2,
         (var3 + 2.0F * var8) / this.intVal1,
         (var4 + 2.0F * var8) / this.intVal2
      );
      GL32C.glUniform4f(this.map1.get("uRect"), var1, var2, var3, var4);
      this.fn1("uRadius", Math.min(Math.min(var3, var4) / 2.0F, var5.floatVal1() * this.floatVal1));
      this.fn1("uBevel", var5.floatVal2() * this.floatVal1);
      this.fn1("uThickness", var5.floatVal3() * this.floatVal1);
      this.fn1("uRefraction", var5.floatVal4());
      this.fn1("uBlur", var5.floatVal5());
      this.fn1("uDispersion", var5.floatVal6());
      this.fn1("uReflection", var5.floatVal7());
      this.fn1("uTintStrength", var5.floatVal8());
      this.fn1("uHueProtection", var5.floatVal10());
      this.fn1("uDesaturate", var5.floatVal9());
      GlassBlurRenderer var15 = this;
      String var10001 = "uShadow";
      float var10002 = var5.floatVal11();
      if (var7 != 0) {
         this.fn1("uShadow", var10002);
         var15 = this;
         var10001 = "light";
         var10002 = var6 ? 1.0F : 0.0F;
      }

      var15.fn1(var10001, var10002);
      this.fn1("opacity", var5.floatVal14());
      int var9 = var5.intVal1();
      int var10 = var5.intVal2();
      GL32C.glUniform4f(this.map1.get("uTint"), (var9 >> 16 & 0xFF) / 255.0F, (var9 >> 8 & 0xFF) / 255.0F, (var9 & 0xFF) / 255.0F, (var9 >>> 24) / 255.0F);
      GL32C.glUniform3f(this.map1.get("shade"), (var10 >> 16 & 0xFF) / 255.0F, (var10 >> 8 & 0xFF) / 255.0F, (var10 & 0xFF) / 255.0F);
      GL32C.glUniform2f(this.map1.get("uLightDir"), var5.floatVal12(), var5.floatVal13());
      GL32C.glDrawArrays(5, 0, 4);
   }

   public long fn545() {
      NanoVG.nvgBeginFrame(this.longVal2, this.intVal1 / this.floatVal1, this.intVal2 / this.floatVal1, this.floatVal1);
      this.flag1 = true;
      return this.longVal2;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void fn546() {
      int var1 = ClassicClickGuiScreen.fn365();
      boolean var4 = false /* VF: Semaphore variable */;

      GlassBlurRenderer var10000;
      label38: {
         try {
            var4 = true;
            var10000 = this;
            if (var1 != 0) {
               var4 = false;
               break label38;
            }

            if (this.flag1) {
               NanoVG.nvgEndFrame(this.longVal2);
               var4 = false;
            } else {
               var4 = false;
            }
         } finally {
            if (var4) {
               this.flag1 = false;
               this.field2.fn429();
            }
         }

         this.flag1 = false;
         var10000 = this;
      }

      var10000.field2.fn429();
   }

   static {
      label999: {
      long var0 = 8203797811613264341L;
      long[] var6 = new long[56];
      int var3 = 0;
      String var4 = "Ä\u001e\\\t\u0015aÌ\u001d4J?\u008e=y\bfyÂìñ\u009e\u0017\u009a§ïrDèvÂÛÒÕC¼\u008e_È¼\u0004\u0005»\r¸\u000f:ÜÛ¥\u000eV\u0097åOí\nî\u0012§l@Â:\u0090Ê\u008c\u001a¦©=´¡¿0Ml¤7×Tè\u000b\u0018Ëä\u0015)\u0015\u0015}~ë1mþ\u008dj(¿$\u0016\u0095m²¢{\u0089jÃ\u0095a\u0016è=ZJ8\u0002ã\u001e%\u0093NìYLýö\u008a}\u0006k\u009b¿\t?¤\nÒï·\bé¦¡R£-÷BÎz\u009eé,Æâ/)Âk4ûa\u00802VF¿ø¾\u0090É`Úp\"eòµ\u0007[¯â'w\u0018íÚ7b\u0003\u0013Q\u0091q³B\u0099F\u0099\"þÅ¡\u008bAr®¼\u001a§î\u00ad¹]éÃ{fÆ0\u0084·\u0013\u0098\u0088àÁ÷%ÀÃëÐ´\u009be\u00125øiS\u0010ó¿t\u0093~\u0099\u007fñ3yw#] Éh¸ª\u008fÓ\u0010\fõwñö¡I×äÁ\u001dTñ\u008f\u001c\u0011ä\u009exzË\u009d\u0094Î\u008b\u0097\u008d#øKIt>!Ìò\u001b\u0085ùÝ\"þû$U§\u0003£L\u008a\u0010÷\u00adkÑüç\u0089s<mÆ\u0082Awð\u009aà\u0098o>îyiè²à#ú\u0089W§xt´ïu\u008fll\u0005°«n\u009bJn\u0001x·A°¦¯\u0002DI~$4\u0089ß!\u001cµ \u0000Þ\f¨\u0003\u001c\u0012\u0019Jn\u0087\u0000j\"ÕÅ§\u0015}5B«§\u0089ô\u0090S\b\u008b\u0000q±\fJ|²Àºx÷t?VuN-¾lj{I";
      int var5 = "Ä\u001e\\\t\u0015aÌ\u001d4J?\u008e=y\bfyÂìñ\u009e\u0017\u009a§ïrDèvÂÛÒÕC¼\u008e_È¼\u0004\u0005»\r¸\u000f:ÜÛ¥\u000eV\u0097åOí\nî\u0012§l@Â:\u0090Ê\u008c\u001a¦©=´¡¿0Ml¤7×Tè\u000b\u0018Ëä\u0015)\u0015\u0015}~ë1mþ\u008dj(¿$\u0016\u0095m²¢{\u0089jÃ\u0095a\u0016è=ZJ8\u0002ã\u001e%\u0093NìYLýö\u008a}\u0006k\u009b¿\t?¤\nÒï·\bé¦¡R£-÷BÎz\u009eé,Æâ/)Âk4ûa\u00802VF¿ø¾\u0090É`Úp\"eòµ\u0007[¯â'w\u0018íÚ7b\u0003\u0013Q\u0091q³B\u0099F\u0099\"þÅ¡\u008bAr®¼\u001a§î\u00ad¹]éÃ{fÆ0\u0084·\u0013\u0098\u0088àÁ÷%ÀÃëÐ´\u009be\u00125øiS\u0010ó¿t\u0093~\u0099\u007fñ3yw#] Éh¸ª\u008fÓ\u0010\fõwñö¡I×äÁ\u001dTñ\u008f\u001c\u0011ä\u009exzË\u009d\u0094Î\u008b\u0097\u008d#øKIt>!Ìò\u001b\u0085ùÝ\"þû$U§\u0003£L\u008a\u0010÷\u00adkÑüç\u0089s<mÆ\u0082Awð\u009aà\u0098o>îyiè²à#ú\u0089W§xt´ïu\u008fll\u0005°«n\u009bJn\u0001x·A°¦¯\u0002DI~$4\u0089ß!\u001cµ \u0000Þ\f¨\u0003\u001c\u0012\u0019Jn\u0087\u0000j\"ÕÅ§\u0015}5B«§\u0089ô\u0090S\b\u008b\u0000q±\fJ|²Àºx÷t?VuN-¾lj{I"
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
            long var13 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var13;
                  if (var2 >= var5) {
                     arr4 = var6;
                     arr5 = new Integer[56];
                     field1 = new GlassBlurRenderer();
                     break label999;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label44;
                  }

                  var4 = "\u0091µÞ¯ÿ\u001c·õL¯\u0086¯\f<Á\u008a";
                  var5 = "\u0091µÞ¯ÿ\u001c·õL¯\u0086¯\f<Á\u008a".length();
                  var2 = 0;
            }

            int var10 = var2;
            var2 += 8;
            var7 = var4.substring(var10, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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

   private static Throwable fn19(Throwable var0) {
      return var0;
   }

   private static int fn17(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21988;
      if (arr5[var3] == null) {
         arr5[var3] = (int)(arr4[var3] ^ var1);
      }

      return arr5[var3];
   }
}
