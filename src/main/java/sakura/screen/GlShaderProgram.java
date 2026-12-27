package sakura.screen;

import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL33C;

public final class GlShaderProgram {
   private final int[] arr1 = new int[4];
   private final int[] arr2 = new int[4];
   private final int[] arr3 = new int[4];
   private final int[] arr4 = new int[]{3042, 2929, 3089, 2884, 2960, 36281};
   private final boolean[] arr5 = new boolean[this.arr4.length];
   private final int[] arr6 = new int[]{
      36006, 36010, 35725, 34229, 34964, 34016, 32969, 32968, 32971, 32970, 32777, 34877, 2930, 2885, 2886, 35368, 35053, 35055
   };
   private final int[] arr7 = new int[this.arr6.length];
   private final int[] arr8 = new int[]{3333, 3330, 3332, 3331, 3317, 3314, 3316, 3315};
   private final int[] arr9 = new int[this.arr8.length];
   private int intVal1;
   private long longVal1;
   private long longVal2;
   private boolean flag1;
   private final int[] arr10 = new int[4];
   private final int[] arr11 = new int[4];
   private int intVal2;
   private int intVal3;
   private int intVal4;
   private final int[] arr12 = new int[]{2962, 2967, 2963, 2964, 2965, 2966, 34816, 36003, 36004, 34817, 34818, 34819};
   private final int[] arr13 = new int[12];
   private static long[] arr14;
   private static Integer[] arr15;

   public void fn428() {
      int var6 = 0;
      int var10000 = ClassicClickGuiScreen.fn365();
      GL33C.glGetIntegerv(3088, this.arr10);
      GL33C.glGetIntegerv(3107, this.arr11);
      int var1 = var10000;
      this.intVal2 = GL33C.glGetInteger(2932);
      int var2 = 0;

      while (true) {
         if (var2 < 12) {
            this.arr13[var2] = GL33C.glGetInteger(this.arr12[var2]);
            var2++;
            if (var1 != 0) {
               break;
            }

            if (var1 == 0) {
               continue;
            }
         }

         this.intVal3 = GL33C.glGetInteger(2968);
         this.intVal4 = GL33C.glGetInteger(36005);
         GL33C.glColorMask(true, true, true, true);
         GL33C.glGetIntegerv(fn10(4203, 4180152495675132519L), this.arr1);
         break;
      }

      var2 = 0;

      while (true) {
         if (var2 < this.arr7.length) {
            this.arr7[var2] = GL33C.glGetInteger(this.arr6[var2]);
            var2++;
            if (var1 != 0) {
               break;
            }

            if (var1 == 0) {
               continue;
            }
         }

         var2 = 0;
         break;
      }

      while (true) {
         if (var2 < this.arr4.length) {
            this.arr5[var2] = GL33C.glIsEnabled(this.arr4[var2]);
            GL33C.glDisable(this.arr4[var2]);
            var2++;
            if (var1 != 0) {
               break;
            }

            if (var1 == 0) {
               continue;
            }
         }

         var2 = 0;
         break;
      }

      int var10001;
      while (true) {
         if (var2 < this.arr8.length) {
            this.arr9[var2] = GL33C.glGetInteger(this.arr8[var2]);
            var10000 = this.arr8[var2];
            var10001 = var2 % 4;
            if (var1 != 0) {
               break;
            }

            if (var1 == 0) {
               var10001 = var10001 == 0 ? 1 : 0;
            }

            GL33C.glPixelStorei(var10000, var10001);
            var2++;
            if (var1 == 0) {
               continue;
            }
         }

         this.intVal1 = GL33C.glGetIntegeri(35368, 0);
         this.longVal1 = GL33C.glGetInteger64i(35369, 0);
         this.longVal2 = GL33C.glGetInteger64i(35370, 0);
         GL33C.glBindBuffer(35051, 0);
         var10000 = 35052;
         var10001 = 0;
         break;
      }

      GL33C.glBindBuffer(var10000, var10001);
      this.flag1 = GL.getCapabilities().OpenGL33;
      var2 = 3;

      while (true) {
         if (var2 >= 0) {
            GL33C.glActiveTexture(33984 + var2);
            this.arr2[var2] = GL33C.glGetInteger(32873);
            if (var1 == 0) {
               var6 = this.flag1 ? 1 : 0;
               if (var1 != 0) {
                  break;
               }

               if (this.flag1) {
                  this.arr3[var2] = GL33C.glGetInteger(35097);
                  GL33C.glBindSampler(var2, 0);
               }

               var2--;
            }

            if (var1 == 0) {
               continue;
            }
         }

         GL33C.glDepthMask(false);
         var6 = 32774;
         break;
      }

      GL33C.glBlendEquation(var6);
   }

   public void fn429() {
      int var10000 = ClassicClickGuiScreen.fn366();
      GL33C.glScissor(this.arr10[0], this.arr10[1], this.arr10[2], this.arr10[3]);
      int var1 = var10000;
      GL33C.glDepthFunc(this.intVal2);
      var10000 = this.arr11[0];
      if (var1 != 0) {
         var10000 = var10000 != 0 ? 1 : 0;
      }

      int var10001 = this.arr11[1];
      if (var1 != 0) {
         var10001 = var10001 != 0 ? 1 : 0;
      }

      int var10002 = this.arr11[2];
      if (var1 != 0) {
         var10002 = var10002 != 0 ? 1 : 0;
      }

      int var10003 = this.arr11[3];
      if (var1 != 0) {
         var10003 = var10003 != 0 ? 1 : 0;
      }

      GL33C.glColorMask((var10000 != 0), (var10001 != 0), (var10002 != 0), (var10003 != 0));
      int var2 = 0;

      while (true) {
         if (var2 < 12) {
            var10000 = var2;
            if (var1 == 0) {
               break;
            }

            if (var1 != 0) {
               var10000 = var2 == 0 ? 1028 : 1029;
            }

            int var3 = var10000;
            GL33C.glStencilFuncSeparate(var3, this.arr13[var2], this.arr13[var2 + 1], this.arr13[var2 + 2]);
            GL33C.glStencilOpSeparate(var3, this.arr13[var2 + 3], this.arr13[var2 + 4], this.arr13[var2 + 5]);
            var2 += 6;
            if (var1 != 0) {
               continue;
            }
         }

         GL33C.glStencilMaskSeparate(1028, this.intVal3);
         GL33C.glStencilMaskSeparate(1029, this.intVal4);
         GL33C.glBindFramebuffer(36009, this.arr7[0]);
         GL33C.glBindFramebuffer(36008, this.arr7[1]);
         GL33C.glViewport(this.arr1[0], this.arr1[1], this.arr1[2], this.arr1[3]);
         GL33C.glUseProgram(this.arr7[2]);
         GL33C.glBindVertexArray(this.arr7[3]);
         GL33C.glBindBuffer(fn10(1556, 9184723142855777329L), this.arr7[4]);
         var10000 = 0;
         break;
      }

      var2 = var10000;

      while (true) {
         if (var2 < 4) {
            GL33C.glActiveTexture(33984 + var2);
            GL33C.glBindTexture(3553, this.arr2[var2]);
            if (var1 != 0) {
               var10000 = ((this.flag1) ? 1 : 0);
               if (var1 == 0) {
                  break;
               }

               if (this.flag1) {
                  GL33C.glBindSampler(var2, this.arr3[var2]);
               }

               var2++;
            }

            if (var1 != 0) {
               continue;
            }
         }

         GL33C.glActiveTexture(this.arr7[5]);
         GL33C.glBlendFuncSeparate(this.arr7[6], this.arr7[7], this.arr7[8], this.arr7[9]);
         GL33C.glBlendEquationSeparate(this.arr7[10], this.arr7[11]);
         var10000 = this.arr7[12];
         break;
      }

      if (var1 != 0) {
         var10000 = var10000 != 0 ? 1 : 0;
      }

      label117: {
         GL33C.glDepthMask(var10000 != 0);
         GL33C.glCullFace(this.arr7[13]);
         GL33C.glFrontFace(this.arr7[14]);
         var10000 = this.intVal1;
         label116:
         if (var1 != 0) {
            if (this.intVal1 != 0) {
               long var11;
               var10000 = (var11 = this.longVal2 - 0L) == 0L ? 0 : (var11 < 0L ? -1 : 1);
               if (var1 == 0) {
                  break label116;
               }

               if (var10000 > 0) {
                  GL33C.glBindBufferRange(35345, 0, this.intVal1, this.longVal1, this.longVal2);
                  if (var1 != 0) {
                     break label117;
                  }
               }
            }

            var10000 = 35345;
         }

         GL33C.glBindBufferBase(var10000, 0, this.intVal1);
      }

      GL33C.glBindBuffer(35345, this.arr7[15]);
      GL33C.glBindBuffer(35051, this.arr7[16]);
      GL33C.glBindBuffer(35052, this.arr7[17]);
      var2 = 0;

      while (true) {
         if (var2 < this.arr8.length) {
            GL33C.glPixelStorei(this.arr8[var2], this.arr9[var2]);
            var2++;
            if (var1 == 0) {
               break;
            }

            if (var1 != 0) {
               continue;
            }
         }

         var2 = 0;
         break;
      }

      while (var2 < this.arr4.length) {
         label94: {
            var10000 = ((this.arr5[var2]) ? 1 : 0);
            if (var1 != 0) {
               if (var10000 != 0) {
                  GL33C.glEnable(this.arr4[var2]);
                  if (var1 != 0) {
                     break label94;
                  }
               }

               var10000 = this.arr4[var2];
            }

            GL33C.glDisable(var10000);
         }

         var2++;
         if (var1 == 0) {
            break;
         }
      }
   }

   static {
      label999: {
      long var0 = 1438873065034849920L;
      long[] var6 = new long[97];
      int var3 = 0;
      String var4 = "{B·1§>[&¯m\u0097\u001ctØÁ\u00193¡\u0001£\u007f*\u000e\u009e=\u009a\u0081(®è»vÛ\u009a[J\tOðøEXüµ\u0087(\u008b÷%jV\u0018\u0091\u0001\u0086ªèyÑ3\u0014\u0007f\u0018´\u009eXÇ\u0088\n-\t?ÿ\u0011\t\u001e\u0011\u001euÚoY\u0090\u009e;(~=ÞÜ\t9à9ä8)óë¼Xñ\u009dqÀ«\n\u0097bæEy\u0088q§\u0081÷½%}º¹²C±¤¿Ø\u00aduð±¦ä.ÔÐa<'æû»@k«ý]0å²°Ð5å\u001cÓ`\u0090\u0099\u0010Ôw\u0012Ch\u009d³T\f\u0082;ú\"/È\u0003\u0006ÿñ\u0017æ\f\u008d*Í(ssÓI¤\u0018(Ñ3\u0004~\u0092\u0095\u0016\u0013Á9*\u0016!¯\u0089u·\u009d3\u0080±\u0005\u008bh\u0095ýê_E½Ù\u0011\u000b¾\u0004\u0017úb§È8Kê\n¯[s`|\u0013\u0098Î2·Ñ\"\u0017Ë*IVcF\u000e\u001aÿ2°;\u0092Mj\u0080Á4hà\u000b\u008cN\ráË \u0084ÒÕj\u009e\u008cÍ\u008bã\u009fg¢;²iôè\u0002)fÃoºà±\u001fú±\n\u008dÉJ(Î\f@âäa\u008e_ß1ÈÀvÆÌ\u0015:\u009a\u0006\u0085½\u0092ØØ[7Ð\u0010\u0090ÖNËa|\u000fàBÿÞqÈlh§!\u009bHZñ\u0080.\u00ad=é¥W(Ãnt\u0097ñ¹º\u0003ù9ÍèC\u0019\bf¤Å\u009dR<9T\u0099=)Þi\u001aEÿÚè#¢ü}J#\u0099úíÏ\u0097¥\"\u0004+$\\çÝ=ïÆ\u009aP\u009etÄ»NE\u0091ÌJ4E\u0081Ýï§\u0087þ3Êe(äEÞ£ñJØ²×ÓKÊ¨\u0085\u0080\r\u0095ÀÞ\u0092ûO\u0014\u0080'GT\u008bâ3ªa\u0086¨¼6+N\u001c¥5\u009f,,u\u0088F\u009aïÌ@ñEc²ë\u0015S)þÞ\u00046L}Iüã¤\u0090G87\u0002Ä\u0016\u008dÒEx¨\u0017>>õ6´,lÖ7\u0011º\n\u0005\u0014/\u0014\"ÓÔG\u001fNM8\u008fÏ\fTTôÝÒ\u0093³\u0085SÒ<0\u0081ÂÜ\u008d=Éz¶âQùg\u001fNT\u0094h\u008dk\u0099ÕÈ\rsÈ£!K\u0080å\u0098jå3ÌØ¢RÛ^bjË{ª©í\u0001, \u0085ïÖYá]\u001b\u001dz3³75>ÙXÎ_nÆø\u0004§ »U¤\u001b½ ñ+\u009ab\u008aæ\u001e\u0081\u008bí2b¡êò:°\nd¼Iìj%I\u0099û\u0098â³Ï1ËYt°\u000fd\u0016Y¶Õ9¾Õ½æ1ü*%<\u0003Ë\\»yY9\u0019\u0081t»Å4¯\u0012J<ã·B\u0019Õ\u008dº\u0006Zãâ\u000f\u009eÖÁ\u009eÿLÈSá^H\u0098×Ö]\u009b\u0002\u000b\u0099¨ã\u0092¥Î`\u0082%\u007fÇ§Û";
      int var5 = "{B·1§>[&¯m\u0097\u001ctØÁ\u00193¡\u0001£\u007f*\u000e\u009e=\u009a\u0081(®è»vÛ\u009a[J\tOðøEXüµ\u0087(\u008b÷%jV\u0018\u0091\u0001\u0086ªèyÑ3\u0014\u0007f\u0018´\u009eXÇ\u0088\n-\t?ÿ\u0011\t\u001e\u0011\u001euÚoY\u0090\u009e;(~=ÞÜ\t9à9ä8)óë¼Xñ\u009dqÀ«\n\u0097bæEy\u0088q§\u0081÷½%}º¹²C±¤¿Ø\u00aduð±¦ä.ÔÐa<'æû»@k«ý]0å²°Ð5å\u001cÓ`\u0090\u0099\u0010Ôw\u0012Ch\u009d³T\f\u0082;ú\"/È\u0003\u0006ÿñ\u0017æ\f\u008d*Í(ssÓI¤\u0018(Ñ3\u0004~\u0092\u0095\u0016\u0013Á9*\u0016!¯\u0089u·\u009d3\u0080±\u0005\u008bh\u0095ýê_E½Ù\u0011\u000b¾\u0004\u0017úb§È8Kê\n¯[s`|\u0013\u0098Î2·Ñ\"\u0017Ë*IVcF\u000e\u001aÿ2°;\u0092Mj\u0080Á4hà\u000b\u008cN\ráË \u0084ÒÕj\u009e\u008cÍ\u008bã\u009fg¢;²iôè\u0002)fÃoºà±\u001fú±\n\u008dÉJ(Î\f@âäa\u008e_ß1ÈÀvÆÌ\u0015:\u009a\u0006\u0085½\u0092ØØ[7Ð\u0010\u0090ÖNËa|\u000fàBÿÞqÈlh§!\u009bHZñ\u0080.\u00ad=é¥W(Ãnt\u0097ñ¹º\u0003ù9ÍèC\u0019\bf¤Å\u009dR<9T\u0099=)Þi\u001aEÿÚè#¢ü}J#\u0099úíÏ\u0097¥\"\u0004+$\\çÝ=ïÆ\u009aP\u009etÄ»NE\u0091ÌJ4E\u0081Ýï§\u0087þ3Êe(äEÞ£ñJØ²×ÓKÊ¨\u0085\u0080\r\u0095ÀÞ\u0092ûO\u0014\u0080'GT\u008bâ3ªa\u0086¨¼6+N\u001c¥5\u009f,,u\u0088F\u009aïÌ@ñEc²ë\u0015S)þÞ\u00046L}Iüã¤\u0090G87\u0002Ä\u0016\u008dÒEx¨\u0017>>õ6´,lÖ7\u0011º\n\u0005\u0014/\u0014\"ÓÔG\u001fNM8\u008fÏ\fTTôÝÒ\u0093³\u0085SÒ<0\u0081ÂÜ\u008d=Éz¶âQùg\u001fNT\u0094h\u008dk\u0099ÕÈ\rsÈ£!K\u0080å\u0098jå3ÌØ¢RÛ^bjË{ª©í\u0001, \u0085ïÖYá]\u001b\u001dz3³75>ÙXÎ_nÆø\u0004§ »U¤\u001b½ ñ+\u009ab\u008aæ\u001e\u0081\u008bí2b¡êò:°\nd¼Iìj%I\u0099û\u0098â³Ï1ËYt°\u000fd\u0016Y¶Õ9¾Õ½æ1ü*%<\u0003Ë\\»yY9\u0019\u0081t»Å4¯\u0012J<ã·B\u0019Õ\u008dº\u0006Zãâ\u000f\u009eÖÁ\u009eÿLÈSá^H\u0098×Ö]\u009b\u0002\u000b\u0099¨ã\u0092¥Î`\u0082%\u007fÇ§Û"
         .length();
      int var2 = 0;
      label20:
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
                     arr14 = var6;
                     arr15 = new Integer[97];
                     break label999;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "£Î«÷\u001bzVÛ\u0098\u001aêä»8%ð";
                  var5 = "£Î«÷\u001bzVÛ\u0098\u001aêä»8%ð".length();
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

   private static int fn10(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23063;
      if (arr15[var3] == null) {
         arr15[var3] = (int)(arr14[var3] ^ var1);
      }

      return arr15[var3];
   }
}
