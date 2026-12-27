package sakura.screen;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
import org.lwjgl.nanovg.NVGPaint;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import sakura.module.ModuleRecord1;
import sakura.module.ModuleRecord5;

public final class NvgTextureHelper {
   private static long longVal1;
   private static LinkedHashMap<ModuleRecord1, ModuleRecord5> field1;
   private static String str1;

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static void fn1(long var0, String var2, String var3, float var4, float var5, float var6, float var7, int var8, boolean var9) {
      long var38 = 0;
      int var10 = ClassicClickGuiScreen.fn366();
      int var10000 = ((var2.isEmpty()) ? 1 : 0);
      if (var10 != 0) {
         if (var10000 != 0) {
            return;
         }

         float var45;
         var10000 = (var45 = var7 - 0.0F) == 0.0F ? 0 : (var45 < 0.0F ? -1 : 1);
      }

      label310: {
         label315: {
            if (var10 != 0) {
               if (var10000 <= 0) {
                  return;
               }

               var38 = longVal1;
               if (var10 == 0) {
                  break label315;
               }

               long var46;
               var10000 = (var46 = longVal1 - var0) == 0L ? 0 : (var46 < 0L ? -1 : 1);
            }

            if (var10000 == 0) {
               break label310;
            }

            var38 = var0;
         }

         longVal1 = var38;
         field1.clear();
      }

      ModuleRecord5 var12;
      label294: {
         ModuleRecord1 var11 = new ModuleRecord1(var2, var3, Math.round(var4 * 3.0F), Math.round(var7 * 3.0F));
         var12 = field1.get(var11);
         label293:
         if (var12 == null) {
            Font var13;
            label291: {
               var13 = new Font(var3, 0, Math.max(1, var11.intVal1()));
               Font var39 = var13;
               if (var10 != 0) {
                  if (var13.canDisplayUpTo(var2) < 0) {
                     break label291;
                  }

                  var39 = new Font(str1, 0, var11.intVal1());
               }

               var13 = var39;
            }

            Graphics2D var14 = new BufferedImage(1, 1, 2).createGraphics();
            FontMetrics var15 = var14.getFontMetrics(var13);
            int var16 = Math.clamp((long)(var15.stringWidth(var2) + 6), 2, Math.min(4096, Math.max(2, var11.intVal2())));
            int var17 = var15.getHeight() + 6;
            if (var10 != 0) {
               if (var15.stringWidth(var2) > var16 - 4) {
                  int var18 = var2.length();

                  while (var18 > 0) {
                     var10000 = var15.stringWidth(var2.substring(0, var18) + "…");
                     if (var10 == 0) {
                        break label294;
                     }

                     if (var10 != 0) {
                        if (var10000 <= var16 - 4) {
                           break;
                        }

                        var10000 = var2.offsetByCodePoints(var18, -1);
                     }

                     var18 = var10000;
                     if (var10 == 0) {
                        break;
                     }
                  }

                  var2 = var2.substring(0, var18) + "…";
               }

               var14.dispose();
            }

            BufferedImage var36 = new BufferedImage(var16, var17, 2);
            Graphics2D var19 = var36.createGraphics();
            var19.setFont(var13);
            var19.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            var19.setColor(Color.WHITE);
            var19.drawString(var2, 2, 3 + var15.getAscent());
            var19.dispose();
            ByteBuffer var20 = MemoryUtil.memAlloc(var16 * var17 * 4).order(ByteOrder.BIG_ENDIAN);

            int var21;
            try {
               int var22 = 0;

               label263: {
                  while (var22 < var17) {
                     var10000 = 0;
                     if (var10 == 0) {
                        break label263;
                     }

                     int var23 = 0;

                     while (true) {
                        if (var23 < var16) {
                           var20.putInt(-256 | var36.getRGB(var23, var22) >>> 24);
                           var23++;
                           if (var10 == 0) {
                              break;
                           }

                           if (var10 != 0) {
                              continue;
                           }
                        }

                        var22++;
                        break;
                     }

                     if (var10 == 0) {
                        break;
                     }
                  }

                  var20.flip();
                  var10000 = NanoVG.nvgCreateImageRGBA(var0, var16, var17, 0, var20);
               }

               var21 = var10000;
            } finally {
               MemoryUtil.memFree(var20);
            }

            var10000 = var21;
            if (var10 != 0) {
               if (var21 <= 0) {
                  return;
               }

               if (var10 == 0) {
                  break label293;
               }

               var10000 = field1.size();
            }

            if (var10000 >= 128) {
               ModuleRecord5 var37 = field1.remove(field1.keySet().iterator().next());
               NanoVG.nvgDeleteImage(var0, var37.intVal1());
            }

            var12 = new ModuleRecord5(var21, var16 / 3.0F, var17 / 3.0F);
            field1.put(var11, var12);
         }

         var10000 = ((var9) ? 1 : 0);
      }

      if (var10000 != 0) {
         var5 -= var12.floatVal1();
      }

      var6 -= var12.floatVal2() / 2.0F;
      MemoryStack var34 = MemoryStack.stackPush();

      try {
         NVGPaint var35 = NVGPaint.calloc(var34);
         NanoVG.nvgImagePattern(var0, var5, var6, var12.floatVal1(), var12.floatVal2(), 0.0F, var12.intVal1(), (var8 >>> 24) / 255.0F, var35);
         var35.innerColor().r((var8 >> 16 & 0xFF) / 255.0F).g((var8 >> 8 & 0xFF) / 255.0F).b((var8 & 0xFF) / 255.0F);
         NanoVG.nvgBeginPath(var0);
         NanoVG.nvgRect(var0, var5, var6, var12.floatVal1(), var12.floatVal2());
         NanoVG.nvgFillPaint(var0, var35);
         NanoVG.nvgFill(var0);
      } catch (Throwable var31) {
         MemoryStack var43 = var34;
         if (var10 != 0) {
            if (var34 == null) {
               throw var31;
            }

            try {
               var43 = var34;
            } catch (Throwable var30) {
               var31.addSuppressed(var30);
               throw var31;
            }
         }

         try {
            var43.close();
         } catch (Throwable var29) {
            var31.addSuppressed(var29);
         }

         throw var31;
      }

      MemoryStack var44 = var34;
      if (var10 != 0) {
         if (var34 == null) {
            return;
         }

         var44 = var34;
      }

      var44.close();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      long[] IllIlIlIIlIlIllllI = null;
      char[] var10003 = "cB0\u001c\fv".toCharArray();
      int var10004 = var10003.length;
      int var8 = 0;
      byte var34 = 7;
      char[] var10002 = var10003;
      int var19 = var10004;
      char[] var42;
      byte var50;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var42 = var10003;
         var10005 = var8;
         char var10008 = var10003[var8];
         var10007 = 7;
         var10006 = var10008;
         switch (var8 % 7) {
            case 0:
               var50 = 32;
               break;
            case 1:
               var50 = 44;
               break;
            case 2:
               var50 = 86;
               break;
            case 3:
               var50 = 119;
               break;
            case 4:
               var50 = 100;
               break;
            case 5:
               var50 = 22;
               break;
            default:
               var50 = 74;
         }
      } else {
         var34 = 7;
         var19 = var10004;
         if (var10004 <= var8) {
            String var39 = new String(var10003).intern();
            int var25 = -1;
            str1 = var39;
            long var9 = 5567258109467254868L;
            long[] var14 = new long[12];
            int var11 = 0;
            String var12 = "%\b\u001bôÓ²?¡«`éBÐêÊ\t¢Wf»Ýjá5æ£¥'zÖê\u0092xd\u0084\\\u0089Ô\u009b9\u0016\u0085í\u0093ú';-[û\t\b/qÔÄ$:íøüº»å<{¥±$ÅUl|\u00adÊb&\u0016\u009b\u0012";
            int var13 = "%\b\u001bôÓ²?¡«`éBÐêÊ\t¢Wf»Ýjá5æ£¥'zÖê\u0092xd\u0084\\\u0089Ô\u009b9\u0016\u0085í\u0093ú';-[û\t\b/qÔÄ$:íøüº»å<{¥±$ÅUl|\u00adÊb&\u0016\u009b\u0012"
               .length();
            int var10 = 0;
            label71:
            while (true) {
               var25 = var10;
               var10 += 8;
               byte[] var16 = var12.substring(var25, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               long[] var18 = var14;
               var25 = var11++;
               long var32 = (var16[0] & 255L) << 56
                  | (var16[1] & 255L) << 48
                  | (var16[2] & 255L) << 40
                  | (var16[3] & 255L) << 32
                  | (var16[4] & 255L) << 24
                  | (var16[5] & 255L) << 16
                  | (var16[6] & 255L) << 8
                  | var16[7] & 255L;
               byte var40 = -1;

               while (true) {
                  long var48 = var32 ^ var9;
                  switch (var40) {
                     case 0:
                        var18[var25] = var48;
                        if (var10 >= var13) {
                           IllIlIlIIlIlIllllI = var14;
                           field1 = new LinkedHashMap<>(128, 0.75F, true);
                           break label999;
                        }
                        break;
                     default:
                        var18[var25] = var48;
                        if (var10 < var13) {
                           continue label71;
                        }

                        var12 = "F\u0014lØÔ(ÛP\u0088\u008dKê-}lø";
                        var13 = "F\u0014lØÔ(ÛP\u0088\u008dKê-}lø".length();
                        var10 = 0;
                  }

                  int var28 = var10;
                  var10 += 8;
                  var16 = var12.substring(var28, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  var18 = var14;
                  var25 = var11++;
                  var32 = (var16[0] & 255L) << 56
                     | (var16[1] & 255L) << 48
                     | (var16[2] & 255L) << 40
                     | (var16[3] & 255L) << 32
                     | (var16[4] & 255L) << 24
                     | (var16[5] & 255L) << 16
                     | (var16[6] & 255L) << 8
                     | var16[7] & 255L;
                  var40 = 0;
               }
            }
         }

         var42 = var10003;
         var10005 = var8;
         char var51 = var10003[var8];
         var10007 = 7;
         var10006 = var51;
         switch (var8 % 7) {
            case 0:
               var50 = 32;
               break;
            case 1:
               var50 = 44;
               break;
            case 2:
               var50 = 86;
               break;
            case 3:
               var50 = 119;
               break;
            case 4:
               var50 = 100;
               break;
            case 5:
               var50 = 22;
               break;
            default:
               var50 = 74;
         }
      }

      while (true) {
         var42[var10005] = (char)(var10006 ^ var10007 ^ var50);
         var8++;
         if (var34 == 0) {
            var42 = var10002;
            var10005 = var34;
            char var53 = var10002[var34];
            var10007 = var34;
            var10006 = var53;
            switch (var8 % 7) {
               case 0:
                  var50 = 32;
                  break;
               case 1:
                  var50 = 44;
                  break;
               case 2:
                  var50 = 86;
                  break;
               case 3:
                  var50 = 119;
                  break;
               case 4:
                  var50 = 100;
                  break;
               case 5:
                  var50 = 22;
                  break;
               default:
                  var50 = 74;
            }
         } else {
            if (var19 <= var8) {
               String var36 = new String(var10002).intern();
               int var21 = -1;
               str1 = var36;
               long var0 = 5567258109467254868L;
               long[] var6 = new long[12];
               int var3 = 0;
               String var4 = "%\b\u001bôÓ²?¡«`éBÐêÊ\t¢Wf»Ýjá5æ£¥'zÖê\u0092xd\u0084\\\u0089Ô\u009b9\u0016\u0085í\u0093ú';-[û\t\b/qÔÄ$:íøüº»å<{¥±$ÅUl|\u00adÊb&\u0016\u009b\u0012";
               int var5 = "%\b\u001bôÓ²?¡«`éBÐêÊ\t¢Wf»Ýjá5æ£¥'zÖê\u0092xd\u0084\\\u0089Ô\u009b9\u0016\u0085í\u0093ú';-[û\t\b/qÔÄ$:íøüº»å<{¥±$ÅUl|\u00adÊb&\u0016\u009b\u0012"
                  .length();
               int var2 = 0;
               label37:
               while (true) {
                  var21 = var2;
                  var2 += 8;
                  byte[] var7 = var4.substring(var21, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  long[] var10000 = var6;
                  var21 = var3++;
                  long var30 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  byte var37 = -1;

                  while (true) {
                     long var46 = var30 ^ var0;
                     switch (var37) {
                        case 0:
                           var10000[var21] = var46;
                           if (var2 >= var5) {
                              IllIlIlIIlIlIllllI = var6;
                              field1 = new LinkedHashMap<>(128, 0.75F, true);
                              break label999;
                           }
                           break;
                        default:
                           var10000[var21] = var46;
                           if (var2 < var5) {
                              continue label37;
                           }

                           var4 = "F\u0014lØÔ(ÛP\u0088\u008dKê-}lø";
                           var5 = "F\u0014lØÔ(ÛP\u0088\u008dKê-}lø".length();
                           var2 = 0;
                     }

                     int var24 = var2;
                     var2 += 8;
                     var7 = var4.substring(var24, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                     var10000 = var6;
                     var21 = var3++;
                     var30 = (var7[0] & 255L) << 56
                        | (var7[1] & 255L) << 48
                        | (var7[2] & 255L) << 40
                        | (var7[3] & 255L) << 32
                        | (var7[4] & 255L) << 24
                        | (var7[5] & 255L) << 16
                        | (var7[6] & 255L) << 8
                        | var7[7] & 255L;
                     var37 = 0;
                  }
               }
            }

            var42 = var10002;
            var10005 = var8;
            char var52 = var10002[var8];
            var10007 = var34;
            var10006 = var52;
            switch (var8 % 7) {
               case 0:
                  var50 = 32;
                  break;
               case 1:
                  var50 = 44;
                  break;
               case 2:
                  var50 = 86;
                  break;
               case 3:
                  var50 = 119;
                  break;
               case 4:
                  var50 = 100;
                  break;
               case 5:
                  var50 = 22;
                  break;
               default:
                  var50 = 74;
            }
         }
      }
         }
   }

   private static Throwable fn15(Throwable var0) {
      return var0;
   }
}
