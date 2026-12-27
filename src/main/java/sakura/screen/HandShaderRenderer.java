package sakura.screen;

import com.mojang.blaze3d.textures.GpuTexture;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import net.minecraft.class_10868;
import net.minecraft.class_276;
import net.minecraft.class_310;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL32C;
import org.lwjgl.opengl.GL33C;
import sakura.math.SakuraBootstrap;
import sakura.module.HandAura;

public final class HandShaderRenderer {
   private static int intVal1;
   private static int intVal2;
   private static int intVal3;
   private static GlShaderProgram field1;
   private static boolean flag1;
   private static String[] arr1;
   private static String[] arr2;
   private static long[] arr3;
   private static Integer[] arr4;

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static int fn1(int var0, String var1) throws Exception {
      int var10000 = ClassicClickGuiScreen.fn365();
      int var3 = GL32C.glCreateShader(var0);
      int var2 = var10000;
      InputStream var4 = HandShaderRenderer.class.getResourceAsStream("/assets/sakura/" + var1);

      int var5;
      try {
         GL32C.glShaderSource(var3, new String(var4.readAllBytes(), StandardCharsets.UTF_8));
         GL32C.glCompileShader(var3);
         var10000 = GL32C.glGetShaderi(var3, 35713);
         if (var2 == 0) {
            if (var10000 == 0) {
               throw new IllegalStateException(GL32C.glGetShaderInfoLog(var3));
            }

            var10000 = var3;
         }

         var5 = var10000;
      } catch (Throwable var9) {
         InputStream var10 = var4;
         if (var2 == 0) {
            if (var4 == null) {
               throw var9;
            }

            try {
               var10 = var4;
            } catch (Throwable var8) {
               var9.addSuppressed(var8);
               throw var9;
            }
         }

         try {
            var10.close();
         } catch (Throwable var7) {
            var9.addSuppressed(var7);
         }

         throw var9;
      }

      InputStream var12 = var4;
      if (var2 == 0) {
         if (var4 == null) {
            return var5;
         }

         var12 = var4;
      }

      var12.close();
      return var5;
   }

   private static void fn430() throws Exception {
      int var10000 = ClassicClickGuiScreen.fn366();
      int var1 = fn1(35633, "hand.vert");
      int var2 = fn1(35632, "hand.frag");
      intVal1 = GL32C.glCreateProgram();
      GL32C.glAttachShader(intVal1, var1);
      GL32C.glAttachShader(intVal1, var2);
      int var0 = var10000;
      GL32C.glLinkProgram(intVal1);
      GL32C.glDeleteShader(var1);
      GL32C.glDeleteShader(var2);
      var10000 = GL32C.glGetProgrami(intVal1, 35714);
      if (var0 != 0) {
         if (var10000 == 0) {
            throw new IllegalStateException(GL32C.glGetProgramInfoLog(intVal1));
         }

         intVal2 = GL32C.glGenVertexArrays();
         var10000 = GL32C.glGenFramebuffers();
      }

      intVal3 = var10000;
   }

   private static void fn3(String var0, int var1) {
      GL32C.glUniform3f(GL32C.glGetUniformLocation(intVal1, var0), (var1 >> 16 & 0xFF) / 255.0F, (var1 >> 8 & 0xFF) / 255.0F, (var1 & 0xFF) / 255.0F);
   }

   public static void fn4(class_310 var0) {
      int var10000 = ClassicClickGuiScreen.fn365();
      HandAura var2 = HandAura.field1;
      int var1 = var10000;
      if (!flag1) {
         HandAura var13 = var2;
         if (var1 == 0) {
            if (var2 == null) {
               return;
            }

            var13 = var2;
         }

         if (var13.fn81()) {
            class_276 var3 = var0.method_1522();
            GpuTexture var6 = var3.method_30277();
            GpuTexture var14 = var6;
            if (var1 == 0) {
               if (!(var6 instanceof class_10868)) {
                  return;
               }

               var14 = var6;
            }

            class_10868 var4 = (class_10868)var14;
            var6 = var3.method_30278();
            GpuTexture var15 = var6;
            if (var1 == 0) {
               if (!(var6 instanceof class_10868)) {
                  return;
               }

               var15 = var6;
            }

            class_10868 var5 = (class_10868)var15;
            if (var1 == 0) {
               field1.fn428();

               try {
                  var10000 = intVal1;
                  if (var1 == 0) {
                     if (intVal1 == 0) {
                        fn430();
                     }

                     GL32C.glBindFramebuffer(36160, intVal3);
                     GL32C.glFramebufferTexture2D(36160, 36064, 3553, var4.method_68427(), 0);
                     var10000 = GL32C.glCheckFramebufferStatus(36160);
                  }

                  int var10001 = 36053;
                  if (var1 == 0) {
                     if (var10000 != 36053) {
                        throw new IllegalStateException("Incomplete hand framebuffer");
                     }

                     GL32C.glViewport(0, 0, var3.field_1482, var3.field_1481);
                     GL32C.glBindVertexArray(intVal2);
                     GL32C.glUseProgram(intVal1);
                     GL32C.glActiveTexture(fn11(17140, 5521043842958700852L));
                     var10000 = 3553;
                     var10001 = var5.method_68427();
                  }

                  GL32C.glBindTexture(var10000, var10001);
                  byte var17 = (byte)((GL.getCapabilities().OpenGL33) ? 1 : 0);
                  if (var1 == 0) {
                     if (var17 != 0) {
                        GL33C.glBindSampler(0, 0);
                     }

                     GL32C.glDisable(2884);
                     GL32C.glDisable(2929);
                     GL32C.glDisable(3089);
                     GL32C.glDisable(2960);
                     GL32C.glDepthMask(false);
                     GL32C.glEnable(3042);
                     GL32C.glBlendEquation(32774);
                     GL32C.glBlendFuncSeparate(770, 1, 0, 1);
                     fn3(fn19(5706, 443), var2.fn6(false));
                     fn3("high", var2.fn6(true));
                     GL32C.glUniform3f(
                        GL32C.glGetUniformLocation(intVal1, "glow"), var2.field2.fn718() * var3.field_1481 / 900.0F, var2.fn87(), var2.field4.fn718()
                     );
                     var17 = 4;
                  }

                  GL32C.glDrawArrays(var17, 0, 3);
               } catch (Exception var10) {
                  flag1 = true;
                  SakuraBootstrap.field1.error("Hand Aura render failed", var10);
               } finally {
                  field1.fn429();
               }

               return;
            }

            return;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      char[] var33 = null;
      String[] var13 = new String[8];
      int var11 = 0;
      String var10 = "\u000e×FXÂf\u0005\tÆ´2Ü6ÆÅ\u0004\u009d¬i\u009f\t\u0090Ç'M\u001b3\n¼ô\u0004\t\u0019\u001d\u0093\u0017O\nøôî3kmß\u008fXÂ]\u0012}ÐxÜ8\\Áºµ\u0003ÏSQ";
      int var12 = "\u000e×FXÂf\u0005\tÆ´2Ü6ÆÅ\u0004\u009d¬i\u009f\t\u0090Ç'M\u001b3\n¼ô\u0004\t\u0019\u001d\u0093\u0017O\nøôî3kmß\u008fXÂ]\u0012}ÐxÜ8\\Áºµ\u0003ÏSQ"
         .length();
      char var9 = 15;
      int var17 = -1;

      label70:
      while (true) {
         byte var10000 = 33;
         String var10001 = var10.substring(++var17, var17 + var9);
         byte var10002 = -1;

         while (true) {
            label65: {
               char[] var39 = var10001.toCharArray();
               int var10004 = var39.length;
               int var14 = 0;
               int var42 = var10000;
               var33 = var39;
               int var24 = var10004;
               int var49;
               char[] var55;
               int var10006;
               if (var10004 <= 1) {
                  var55 = var39;
                  var49 = var10000;
                  var10006 = var14;
               } else {
                  var42 = var10000;
                  var24 = var10004;
                  if (var10004 <= var14) {
                     break label65;
                  }

                  var55 = var39;
                  var49 = var10000;
                  var10006 = var14;
               }

               while (true) {
                  var55[var10006] = (char)(var55[var10006] ^ var49 ^ switch (var14 % 7) {
                     case 0 -> 81;
                     case 1 -> 4;
                     case 2 -> 17;
                     case 3 -> 25;
                     case 4 -> 85;
                     case 5 -> 34;
                     default -> 72;
                  });
                  var14++;
                  if (var42 == 0) {
                     var10006 = var42;
                     var55 = var33;
                     var49 = var42;
                  } else {
                     if (var24 <= var14) {
                        break;
                     }

                     var55 = var33;
                     var49 = var42;
                     var10006 = var14;
                  }
               }
            }

            String var44 = new String(var33).intern();
            switch (var10002) {
               case 0:
                  var13[var11++] = var44;
                  if ((var17 += var9) >= var12) {
                     arr1 = var13;
                     arr2 = new String[8];
                     long var0 = 3402342190754977117L;
                     long[] var6 = new long[22];
                     int var3 = 0;
                     String var4 = "6Í£ê>bwø?O<\u000fG\u0016\u0001Ù>E\u009bÞ2¸\u0095\b%Ao ke$\u0011\u0097JËaâ¡ÈÚb1K\u0004\u0081\bà\u0011t\b45bS\u001e\u0016wÐòïm\u0000ç®ø4|\u0012ª\u0013q,\u008fçsÑG$Ò!cÌ\u008dã#z0ÆA®nî\u0091\u0013\u0005ÕF\u000eÂM\u0090\u001e\u008cqÅÊ·¢Òjám©Qà\nò¬îë\u008cü²zC=Úî\u0093\u009a\u0098\u0018°E\u009d6{ÕEÉ4Ç~¯\u0096¿£ñ N\u008d\t\u0088²E\u008a¬¯à©";
                     int var5 = "6Í£ê>bwø?O<\u000fG\u0016\u0001Ù>E\u009bÞ2¸\u0095\b%Ao ke$\u0011\u0097JËaâ¡ÈÚb1K\u0004\u0081\bà\u0011t\b45bS\u001e\u0016wÐòïm\u0000ç®ø4|\u0012ª\u0013q,\u008fçsÑG$Ò!cÌ\u008dã#z0ÆA®nî\u0091\u0013\u0005ÕF\u000eÂM\u0090\u001e\u008cqÅÊ·¢Òjám©Qà\nò¬îë\u008cü²zC=Úî\u0093\u009a\u0098\u0018°E\u009d6{ÕEÉ4Ç~¯\u0096¿£ñ N\u008d\t\u0088²E\u008a¬¯à©"
                        .length();
                     int var2 = 0;
                     label44:
                     while (true) {
                        int var26 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var26, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        int var27 = var3++;
                        long var37 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var45 = -1;

                        while (true) {
                           long var54 = var37 ^ var0;
                           switch (var45) {
                              case 0:
                                 var19[var27] = var54;
                                 if (var2 >= var5) {
                                    arr3 = var6;
                                    arr4 = new Integer[22];
                                    field1 = new GlShaderProgram();
                                    break label999;
                                 }
                                 break;
                              default:
                                 var19[var27] = var54;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "\u0099L\u0019\u0002p+\u0019\u0017wúä\u0088\b\u008e\u0005\u0001";
                                 var5 = "\u0099L\u0019\u0002p+\u0019\u0017wúä\u0088\b\u008e\u0005\u0001".length();
                                 var2 = 0;
                           }

                           int var28 = var2;
                           var2 += 8;
                           var7 = var4.substring(var28, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var27 = var3++;
                           var37 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var45 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var44;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "5\u0088 \u0097ØKV\u0081ª\u001bÞRÕ)\u0099àK$Ç%\u008dDÃWrRÍ³3\u0010\u009a\u0083Ô5\u0088(þ";
                  var12 = "5\u0088 \u0097ØKV\u0081ª\u001bÞRÕ)\u0099àK$Ç%\u008dDÃWrRÍ³3\u0010\u009a\u0083Ô5\u0088(þ".length();
                  var9 = '\t';
                  var17 = -1;
            }

            var10000 = 48;
            var10001 = var10.substring(++var17, var17 + var9);
            var10002 = 0;
         }
      }
         }
   }

   private static Throwable fn13(Throwable var0) {
      return var0;
   }

   private static String fn19(int var0, int var1) {
      int var2 = (var0 ^ 5711) & 65535;
      if (arr2[var2] == null) {
         char[] var3 = arr1[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 226;
            case 1 -> 248;
            case 2 -> 221;
            case 3 -> 44;
            case 4 -> 4;
            case 5 -> 251;
            case 6 -> 150;
            case 7 -> 41;
            case 8 -> 114;
            case 9 -> 68;
            case 10 -> 155;
            case 11 -> 21;
            case 12 -> 138;
            case 13 -> 139;
            case 14 -> 36;
            case 15 -> 164;
            case 16 -> 165;
            case 17 -> 38;
            case 18 -> 100;
            case 19 -> 91;
            case 20 -> 152;
            case 21 -> 237;
            case 22 -> 88;
            case 23 -> 77;
            case 24 -> 160;
            case 25 -> 218;
            case 26 -> 116;
            case 27 -> 217;
            case 28 -> 74;
            case 29 -> 235;
            case 30 -> 35;
            case 31 -> 31;
            case 32 -> 104;
            case 33 -> 154;
            case 34 -> 129;
            case 35 -> 1;
            case 36 -> 34;
            case 37 -> 136;
            case 38 -> 105;
            case 39 -> 158;
            case 40 -> 56;
            case 41 -> 168;
            case 42 -> 242;
            case 43 -> 5;
            case 44 -> 134;
            case 45 -> 196;
            case 46 -> 207;
            case 47 -> 170;
            case 48 -> 250;
            case 49 -> 20;
            case 50 -> 66;
            case 51 -> 249;
            case 52 -> 62;
            case 53 -> 148;
            case 54 -> 71;
            case 55 -> 84;
            case 56 -> 75;
            case 57 -> 90;
            case 58 -> 159;
            case 59 -> 115;
            case 60 -> 6;
            case 61 -> 92;
            case 62 -> 191;
            case 63 -> 11;
            case 64 -> 231;
            case 65 -> 98;
            case 66 -> 225;
            case 67 -> 65;
            case 68 -> 157;
            case 69 -> 252;
            case 70 -> 144;
            case 71 -> 85;
            case 72 -> 206;
            case 73 -> 212;
            case 74 -> 18;
            case 75 -> 83;
            case 76 -> 223;
            case 77 -> 95;
            case 78 -> 126;
            case 79 -> 151;
            case 80 -> 82;
            case 81 -> 70;
            case 82 -> 183;
            case 83 -> 37;
            case 84 -> 220;
            case 85 -> 194;
            case 86 -> 89;
            case 87 -> 178;
            case 88 -> 7;
            case 89 -> 214;
            case 90 -> 53;
            case 91 -> 106;
            case 92 -> 219;
            case 93 -> 213;
            case 94 -> 146;
            case 95 -> 111;
            case 96 -> 141;
            case 97 -> 97;
            case 98 -> 210;
            case 99 -> 192;
            case 100 -> 179;
            case 101 -> 169;
            case 102 -> 125;
            case 103 -> 69;
            case 104 -> 96;
            case 105 -> 79;
            case 106 -> 86;
            case 107 -> 211;
            case 108 -> 27;
            case 109 -> 43;
            case 110 -> 99;
            case 111 -> 177;
            case 112 -> 236;
            case 113 -> 182;
            case 114 -> 78;
            case 115 -> 209;
            case 116 -> 81;
            case 117 -> 120;
            case 118 -> 227;
            case 119 -> 190;
            case 120 -> 108;
            case 121 -> 133;
            case 122 -> 172;
            case 123 -> 131;
            case 124 -> 40;
            case 125 -> 253;
            case 126 -> 243;
            case 127 -> 200;
            case 128 -> 187;
            case 129 -> 161;
            case 130 -> 25;
            case 131 -> 147;
            case 132 -> 26;
            case 133 -> 123;
            case 134 -> 110;
            case 135 -> 3;
            case 136 -> 119;
            case 137 -> 230;
            case 138 -> 142;
            case 139 -> 12;
            case 140 -> 163;
            case 141 -> 203;
            case 142 -> 143;
            case 143 -> 127;
            case 144 -> 215;
            case 145 -> 195;
            case 146 -> 140;
            case 147 -> 173;
            case 148 -> 63;
            case 149 -> 113;
            case 150 -> 49;
            case 151 -> 33;
            case 152 -> 229;
            case 153 -> 238;
            case 154 -> 132;
            case 155 -> 24;
            case 156 -> 117;
            case 157 -> 228;
            case 158 -> 130;
            case 159 -> 17;
            case 160 -> 50;
            case 161 -> 80;
            case 162 -> 224;
            case 163 -> 208;
            case 164 -> 30;
            case 165 -> 8;
            case 166 -> 233;
            case 167 -> 16;
            case 168 -> 72;
            case 169 -> 193;
            case 170 -> 254;
            case 171 -> 52;
            case 172 -> 46;
            case 173 -> 189;
            case 174 -> 0;
            case 175 -> 199;
            case 176 -> 93;
            case 177 -> 76;
            case 178 -> 180;
            case 179 -> 128;
            case 180 -> 145;
            case 181 -> 162;
            case 182 -> 102;
            case 183 -> 137;
            case 184 -> 171;
            case 185 -> 107;
            case 186 -> 57;
            case 187 -> 202;
            case 188 -> 61;
            case 189 -> 174;
            case 190 -> 153;
            case 191 -> 232;
            case 192 -> 101;
            case 193 -> 186;
            case 194 -> 184;
            case 195 -> 176;
            case 196 -> 216;
            case 197 -> 2;
            case 198 -> 122;
            case 199 -> 22;
            case 200 -> 94;
            case 201 -> 205;
            case 202 -> 73;
            case 203 -> 14;
            case 204 -> 197;
            case 205 -> 10;
            case 206 -> 240;
            case 207 -> 13;
            case 208 -> 109;
            case 209 -> 167;
            case 210 -> 204;
            case 211 -> 67;
            case 212 -> 54;
            case 213 -> 239;
            case 214 -> 47;
            case 215 -> 244;
            case 216 -> 39;
            case 217 -> 15;
            case 218 -> 28;
            case 219 -> 241;
            case 220 -> 188;
            case 221 -> 185;
            case 222 -> 222;
            case 223 -> 149;
            case 224 -> 103;
            case 225 -> 121;
            case 226 -> 166;
            case 227 -> 23;
            case 228 -> 29;
            case 229 -> 45;
            case 230 -> 198;
            case 231 -> 51;
            case 232 -> 48;
            case 233 -> 135;
            case 234 -> 59;
            case 235 -> 60;
            case 236 -> 156;
            case 237 -> 255;
            case 238 -> 181;
            case 239 -> 247;
            case 240 -> 19;
            case 241 -> 234;
            case 242 -> 112;
            case 243 -> 32;
            case 244 -> 124;
            case 245 -> 64;
            case 246 -> 118;
            case 247 -> 201;
            case 248 -> 9;
            case 249 -> 87;
            case 250 -> 246;
            case 251 -> 175;
            case 252 -> 55;
            case 253 -> 42;
            case 254 -> 245;
            default -> 58;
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

   private static int fn11(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29651;
      if (arr4[var3] == null) {
         arr4[var3] = (int)(arr3[var3] ^ var1);
      }

      return arr4[var3];
   }
}
