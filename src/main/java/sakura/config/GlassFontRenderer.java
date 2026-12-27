package sakura.config;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_310;
import sakura.math.SakuraBootstrap;

public final class GlassFontRenderer {
   private static final String str1;
   private static final Map<Integer, ConfigHelper3> map1;
   private static final Map<Integer, float[]> map2;
   private static String str2;
   private static int intVal1;
   private static final Font[] arr1;
   private static final Font[] arr2;
   private static final String[] arr3;
   private static final String[] arr4;
   private static final long[] arr5;
   private static final Integer[] arr6;

   private GlassFontRenderer() {
   }

   public static void fn90(String var0) {
      String[] var1 = ConfigHelper1.fn620();
      String var10000 = var0;
      if (var1 != null) {
         if (var0.equals(str2)) {
            return;
         }

         var10000 = var0;
      }

      str2 = var10000;
      fn623();
   }

   public static String fn622() {
      return str2;
   }

   public static void fn623() {
      class_310 var1 = class_310.method_1551();
      String[] var10000 = ConfigHelper1.fn620();
      Iterator var2 = map1.values().iterator();
      String[] var0 = var10000;

      while (true) {
         if (var2.hasNext()) {
            ConfigHelper3 var3 = (ConfigHelper3)var2.next();
            var1.method_1531().method_4615(var3.mcObj1);
            if (var0 == null) {
               break;
            }

            if (var0 != null) {
               continue;
            }
         }

         map1.clear();
         map2.clear();
         intVal1++;
         break;
      }
   }

   private static Font fn3(int param0, boolean param1) {
      if ("Inter".equals(str2) || "Poppins".equals(str2)) {
         boolean var3 = "Poppins".equals(str2);
         Font[] var4 = var3 ? arr2 : arr1;
         int var5 = param1 ? 1 : 0;
         if (var4[var5] == null) {
            try (java.io.InputStream var6 = GlassFontRenderer.class.getResourceAsStream(
               "/assets/sakura/glass/" + (var3 ? "poppins" : "inter") + (param1 ? "_medium" : "") + ".ttf"
            )) {
               var4[var5] = Font.createFont(0, var6);
            } catch (Exception var6) {
               SakuraBootstrap.field1.error("HUD font unavailable, using vanilla text", (Throwable)var6);
               ConfigHelper1.flag1 = true;
               var4[var5] = new Font("SansSerif", var5, 16);
            }
         }

         return var4[var5].deriveFont((float)param0);
      }

      Font var3 = new Font(str2, param1 ? 1 : 0, param0);
      if (param1 && "Segoe UI".equals(str2)) {
         Font var4 = new Font("Segoe UI Semibold", 0, param0);
         if (var4.getFamily().startsWith("Segoe UI")) {
            var3 = var4;
         }
      }

      return var3;
   }

   private static Graphics2D fn1(BufferedImage var0) {
      Graphics2D var1 = var0.createGraphics();
      var1.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
      var1.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      var1.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
      var1.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
      return var1;
   }

   private static float[] fn17(boolean var0) {
      String[] var1 = ConfigHelper1.fn620();
      int var10001 = ((var0) ? 1 : 0);
      if (var1 != null) {
         var10001 = var0 ? 1 : 0;
      }

      return map2.computeIfAbsent(var10001, var1x -> {
         Font var3 = fn3(64, var0);
         String[] var10000 = ConfigHelper1.fn620();
         BufferedImage var4 = new BufferedImage(1, 1, 2);
         Graphics2D var5 = fn1(var4);
         String[] var2 = var10000;
         FontRenderContext var6 = var5.getFontRenderContext();
         FontMetrics var7 = var5.getFontMetrics(var3);
         float[] var8 = new float[str1.length() + 2];
         int var9 = 0;

         while (true) {
            if (var9 < str1.length()) {
               var8[var9] = (float)var3.getStringBounds(String.valueOf(str1.charAt(var9)), var6).getWidth();
               var9++;
               if (var2 == null) {
                  break;
               }

               if (var2 != null) {
                  continue;
               }
            }

            var8[str1.length()] = var7.getAscent();
            var8[str1.length() + 1] = (float)var3.createGlyphVector(var6, "H").getVisualBounds().getHeight();
            var5.dispose();
            break;
         }

         return var8;
      });
   }

   public static ConfigHelper3 fn4(int var0, boolean var1) {
      String[] var2 = ConfigHelper1.fn620();
      int var10000 = var0 * 2;
      int var10001 = ((var1) ? 1 : 0);
      if (var2 != null) {
         var10001 = var1 ? 1 : 0;
      }

      int var3 = var10000 + var10001;
      ConfigHelper3 var4 = map1.get(var3);
      ConfigHelper3 var6 = var4;
      if (var2 != null) {
         if (var4 != null) {
            return var4;
         }

         var6 = fn5(var0, (var1 ));
      }

      ConfigHelper3 var5 = var6;
      map1.put(var3, var5);
      return var5;
   }

   private static ConfigHelper3 fn5(int var0, boolean var1) {
      int var34 = 0;
      Font var3 = fn3(var0, var1);
      BufferedImage var4 = new BufferedImage(1, 1, 2);
      Graphics2D var5 = fn1(var4);
      FontMetrics var6 = var5.getFontMetrics(var3);
      String[] var10000 = ConfigHelper1.fn620();
      FontRenderContext var7 = var5.getFontRenderContext();
      int var8 = 2 + var0 / 10;
      String[] var2 = var10000;
      int var9 = var6.getAscent() + var6.getDescent() + var8 * 2;
      int var33 = var0;
      if (var2 != null) {
         var33 = var0 > 48 ? 2048 : 1024;
      }

      int var10 = var33;
      int[] var11 = new int[str1.length()];
      float[] var12 = new float[str1.length()];
      int[] var13 = new int[str1.length()];
      int[] var14 = new int[str1.length()];
      int var15 = 0;
      int var16 = 0;
      int var17 = 0;

      int var10001;
      while (true) {
         if (var17 < str1.length()) {
            var12[var17] = (float)var3.getStringBounds(String.valueOf(str1.charAt(var17)), var7).getWidth();
            var11[var17] = (int)Math.ceil(var12[var17]) + var8 * 2 + 2;
            var34 = var15 + var11[var17];
            var10001 = var10;
            if (var2 == null) {
               break;
            }

            if (var2 != null) {
               if (var34 > var10) {
                  var15 = 0;
                  var16 += var9;
               }

               var13[var17] = var15;
               var14[var17] = var16;
               var34 = var15;
               var10001 = var11[var17];
            }

            var15 = var34 + var10001;
            var17++;
            if (var2 != null) {
               continue;
            }
         }

         var17 = var10;
         var34 = var16;
         var10001 = var9;
         break;
      }

      int var18 = var34 + var10001;
      float var19 = (float)var3.createGlyphVector(var7, "H").getVisualBounds().getHeight();
      var5.dispose();
      BufferedImage var20 = new BufferedImage(var10, var18, 2);
      Graphics2D var21 = fn1(var20);
      var21.setFont(var3);
      var21.setColor(Color.WHITE);
      int var22 = 0;

      while (true) {
         if (var22 < str1.length()) {
            var21.drawString(String.valueOf(str1.charAt(var22)), var13[var22] + var8, var14[var22] + var8 + var6.getAscent());
            var22++;
            if (var2 == null) {
               break;
            }

            if (var2 != null) {
               continue;
            }
         }

         var21.dispose();
         break;
      }

      class_1011 var29 = new class_1011(var10, var18, false);
      int var23 = 0;

      while (var23 < var18) {
         int var24 = 0;

         while (true) {
            if (var24 < var17) {
               int var25 = var20.getRGB(var24, var23) >>> 24;
               var29.method_61941(var24, var23, var25 << 24 | 16777215);
               var24++;
               if (var2 == null) {
                  break;
               }

               if (var2 != null) {
                  continue;
               }
            }

            var23++;
            break;
         }

         if (var2 == null) {
            break;
         }
      }

      ConfigHelper3 var30 = new ConfigHelper3();
      var30.intVal1 = var0;
      var30.intVal2 = var8;
      var30.floatVal1 = var6.getAscent();
      var30.floatVal3 = var19;
      var30.floatVal2 = var6.getAscent() - var19;
      String var26 = var1 ? "_b" : "";
      int var28 = intVal1;
      var30.mcObj1 = SakuraBootstrap.fn91("dynamic/font_" + var28 + "_" + var0 + var26);
      var30.mcObj2 = new class_1043(() -> "Sakura font " + var0, var29);
      class_310.method_1551().method_1531().method_4616(var30.mcObj1, var30.mcObj2);
      int var31 = 0;

      while (true) {
         if (var31 < str1.length()) {
            ConfigHelper2 var32 = new ConfigHelper2();
            var32.floatVal1 = (float)var13[var31] / var17;
            var32.floatVal2 = (float)var14[var31] / var18;
            var32.floatVal3 = (float)(var13[var31] + var11[var31]) / var17;
            var32.floatVal4 = (float)(var14[var31] + var9) / var18;
            var32.intVal1 = var11[var31];
            var32.intVal2 = var9;
            var32.floatVal5 = var12[var31];
            var30.map1.put(Integer.valueOf(str1.charAt(var31)), var32);
            var31++;
            if (var2 == null) {
               break;
            }

            if (var2 != null) {
               continue;
            }
         }

         var30.field1 = var30.map1.get(63);
         break;
      }

      return var30;
   }

   public static float fn3(String var0, float var1, boolean var2) {
      float var8 = 0.0F;
      float[] var4 = fn17(var2);
      String[] var10000 = ConfigHelper1.fn620();
      float var5 = 0.0F;
      String[] var3 = var10000;
      int var6 = 0;

      while (true) {
         if (var6 < var0.length()) {
            int var7 = str1.indexOf(var0.charAt(var6));
            var8 = var5;
            if (var3 == null) {
               break;
            }

            var5 += var7 >= 0 ? var4[var7] : var4[str1.indexOf(63)];
            var6++;
            if (var3 != null) {
               continue;
            }
         }

         var8 = var5 * var1 / 64.0F;
         break;
      }

      return var8;
   }

   public static float fn4(float var0, boolean var1) {
      float[] var2 = fn17(var1);
      return (var2[str1.length()] - var2[str1.length() + 1]) * var0 / 64.0F;
   }

   public static float fn5(float var0, boolean var1) {
      return fn17(var1)[str1.length() + 1] * var0 / 64.0F;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      char[] var35 = null;
      String[] var13 = new String[17];
      int var11 = 0;
      String var10 = "Å#\u009eXñ\u0013k§+ñª$\u0095\u0015\u009c3\u008aSÅ?ô\u009cß\u0098\u0086Ç\u0098´®\u0093Ó\u0093\u0004pD\t\u0090,å° R©D@(ùU\u009a~\u0015¸\u0090O¾Æ\u0096\u008e;\u000b\u0018o\u0086e\u001dÛ\u0098<àp¥\u0091«G&\u0082²\u007fuûØ\u0010\rã(-\u00073éìÄf´\r\b(wûC}öÅ\u001d\u0007j\u009cÇj\u0003a¡\u0004\u0080:/Ð\u0005åz\b\u0082e\u0007Ñ\u001d\u0094Zigì\u0002Å^\u0005°©\u0086ø´\f ²æeD*bÀ(|øà\u0011\u0019°Ý»¹é]þ[L!1¸r\u0092#\u0014\u0007,\u009eô|Ò.\u0085";
      int var12 = "Å#\u009eXñ\u0013k§+ñª$\u0095\u0015\u009c3\u008aSÅ?ô\u009cß\u0098\u0086Ç\u0098´®\u0093Ó\u0093\u0004pD\t\u0090,å° R©D@(ùU\u009a~\u0015¸\u0090O¾Æ\u0096\u008e;\u000b\u0018o\u0086e\u001dÛ\u0098<àp¥\u0091«G&\u0082²\u007fuûØ\u0010\rã(-\u00073éìÄf´\r\b(wûC}öÅ\u001d\u0007j\u009cÇj\u0003a¡\u0004\u0080:/Ð\u0005åz\b\u0082e\u0007Ñ\u001d\u0094Zigì\u0002Å^\u0005°©\u0086ø´\f ²æeD*bÀ(|øà\u0011\u0019°Ý»¹é]þ[L!1¸r\u0092#\u0014\u0007,\u009eô|Ò.\u0085"
         .length();
      char var9 = '\r';
      int var19 = -1;

      label80:
      while (true) {
         byte var10000 = 122;
         String var10001 = var10.substring(++var19, var19 + var9);
         byte var10002 = -1;

         while (true) {
            label75: {
               char[] var41 = var10001.toCharArray();
               int var10004 = var41.length;
               int var14 = 0;
               int var44 = var10000;
               var35 = var41;
               int var26 = var10004;
               int var51;
               char[] var57;
               int var10006;
               if (var10004 <= 1) {
                  var57 = var41;
                  var51 = var10000;
                  var10006 = var14;
               } else {
                  var44 = var10000;
                  var26 = var10004;
                  if (var10004 <= var14) {
                     break label75;
                  }

                  var57 = var41;
                  var51 = var10000;
                  var10006 = var14;
               }

               while (true) {
                  var57[var10006] = (char)(var57[var10006] ^ var51 ^ switch (var14 % 7) {
                     case 0 -> 95;
                     case 1 -> 58;
                     case 2 -> 126;
                     case 3 -> 121;
                     case 4 -> 22;
                     case 5 -> 38;
                     default -> 1;
                  });
                  var14++;
                  if (var44 == 0) {
                     var10006 = var44;
                     var57 = var35;
                     var51 = var44;
                  } else {
                     if (var26 <= var14) {
                        break;
                     }

                     var57 = var35;
                     var51 = var44;
                     var10006 = var14;
                  }
               }
            }

            String var46 = new String(var35).intern();
            switch (var10002) {
               case 0:
                  var13[var11++] = var46;
                  if ((var19 += var9) >= var12) {
                     arr3 = var13;
                     arr4 = new String[17];
                     long var0 = 2902581563460727586L;
                     long[] var6 = new long[13];
                     int var3 = 0;
                     String var4 = "*rßîÅ:+i»Ì{ÙÏ«vb\nÊ½í|x\u008e\"v+¼\t±\u001f\u0096\u001aTx.á\u0081,Ç¬!\u008fè.cÈ\u0013¹\u001cCµ.épYA»0\u0019\u0093¯½\u0084¡~\u0006#\u0093¸iÐ8ÁB\u0011¶\b\u0011Tþ\u000fÌ¢\u0091B\u009cdÊ";
                     int var5 = "*rßîÅ:+i»Ì{ÙÏ«vb\nÊ½í|x\u008e\"v+¼\t±\u001f\u0096\u001aTx.á\u0081,Ç¬!\u008fè.cÈ\u0013¹\u001cCµ.épYA»0\u0019\u0093¯½\u0084¡~\u0006#\u0093¸iÐ8ÁB\u0011¶\b\u0011Tþ\u000fÌ¢\u0091B\u009cdÊ"
                        .length();
                     int var2 = 0;
                     label54:
                     while (true) {
                        int var28 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var28, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var21 = var6;
                        int var29 = var3++;
                        long var39 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var47 = -1;

                        while (true) {
                           long var56 = var39 ^ var0;
                           switch (var47) {
                              case 0:
                                 var21[var29] = var56;
                                 if (var2 >= var5) {
                                    arr5 = var6;
                                    arr6 = new Integer[13];
                                    arr1 = new Font[2];
                                    arr2 = new Font[2];
                                    StringBuilder var15 = new StringBuilder();

                                    for (int var16 = fn21(25534, 6622614505921012538L); var16 < 127; var16 = (char)(var16 + 1)) {
                                       var15.append((char)var16);
                                    }

                                    var15.append("ąćęłńóśźżĄĆĘŁŃÓŚŹŻäöüÄÖÜßéèêàçñ°•·×…←→↑↓♥★✓∞");
                                    str1 = var15.toString();
                                    map1 = new HashMap<>();
                                    map2 = new HashMap<>();
                                    str2 = fn26(-32539, -13676);
                                    break label80;
                                 }
                                 break;
                              default:
                                 var21[var29] = var56;
                                 if (var2 < var5) {
                                    continue label54;
                                 }

                                 var4 = "\u0092îU\u0086\u0088\u0093I° \u0005¼É4\u0018/ä";
                                 var5 = "\u0092îU\u0086\u0088\u0093I° \u0005¼É4\u0018/ä".length();
                                 var2 = 0;
                           }

                           int var30 = var2;
                           var2 += 8;
                           var7 = var4.substring(var30, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var21 = var6;
                           var29 = var3++;
                           var39 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var47 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var19);
                  break;
               default:
                  var13[var11++] = var46;
                  if ((var19 += var9) < var12) {
                     var9 = var10.charAt(var19);
                     continue label80;
                  }

                  var10 = "6[\u009dc\u0014WM\u008c,ŏĘŐĈĽaţǐƪĮĎĐǟĉJǚƜƟh\u0088Úöd[ñ\u008cküsEf\u00ad\u2068=ï\u20cb⇊ℌ⇤↛⛃⛄➩⊩";
                  var12 = "6[\u009dc\u0014WM\u008c,ŏĘŐĈĽaţǐƪĮĎĐǟĉJǚƜƟh\u0088Úöd[ñ\u008cküsEf\u00ad\u2068=ï\u20cb⇊ℌ⇤↛⛃⛄➩⊩".length();
                  var9 = '\b';
                  var19 = -1;
            }

            var10000 = 127;
            var10001 = var10.substring(++var19, var19 + var9);
            var10002 = 0;
         }
      }
   }

   private static Throwable fn21(Throwable var0) {
      return var0;
   }

   private static String fn26(int var0, int var1) {
      int var2 = (var0 ^ -32534) & 65535;
      if (arr4[var2] == null) {
         char[] var3 = arr3[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 127;
            case 1 -> 20;
            case 2 -> 72;
            case 3 -> 227;
            case 4 -> 245;
            case 5 -> 179;
            case 6 -> 158;
            case 7 -> 80;
            case 8 -> 243;
            case 9 -> 137;
            case 10 -> 28;
            case 11 -> 221;
            case 12 -> 231;
            case 13 -> 61;
            case 14 -> 133;
            case 15 -> 130;
            case 16 -> 76;
            case 17 -> 26;
            case 18 -> 63;
            case 19 -> 253;
            case 20 -> 27;
            case 21 -> 52;
            case 22 -> 79;
            case 23 -> 153;
            case 24 -> 60;
            case 25 -> 104;
            case 26 -> 161;
            case 27 -> 169;
            case 28 -> 33;
            case 29 -> 101;
            case 30 -> 155;
            case 31 -> 51;
            case 32 -> 162;
            case 33 -> 4;
            case 34 -> 126;
            case 35 -> 138;
            case 36 -> 90;
            case 37 -> 89;
            case 38 -> 7;
            case 39 -> 167;
            case 40 -> 196;
            case 41 -> 114;
            case 42 -> 9;
            case 43 -> 199;
            case 44 -> 78;
            case 45 -> 48;
            case 46 -> 0;
            case 47 -> 171;
            case 48 -> 188;
            case 49 -> 183;
            case 50 -> 8;
            case 51 -> 34;
            case 52 -> 62;
            case 53 -> 164;
            case 54 -> 192;
            case 55 -> 207;
            case 56 -> 139;
            case 57 -> 124;
            case 58 -> 96;
            case 59 -> 98;
            case 60 -> 92;
            case 61 -> 110;
            case 62 -> 225;
            case 63 -> 172;
            case 64 -> 10;
            case 65 -> 175;
            case 66 -> 211;
            case 67 -> 59;
            case 68 -> 198;
            case 69 -> 173;
            case 70 -> 248;
            case 71 -> 242;
            case 72 -> 146;
            case 73 -> 219;
            case 74 -> 49;
            case 75 -> 54;
            case 76 -> 38;
            case 77 -> 223;
            case 78 -> 120;
            case 79 -> 82;
            case 80 -> 93;
            case 81 -> 193;
            case 82 -> 136;
            case 83 -> 224;
            case 84 -> 83;
            case 85 -> 2;
            case 86 -> 73;
            case 87 -> 195;
            case 88 -> 185;
            case 89 -> 109;
            case 90 -> 99;
            case 91 -> 152;
            case 92 -> 129;
            case 93 -> 106;
            case 94 -> 105;
            case 95 -> 178;
            case 96 -> 53;
            case 97 -> 186;
            case 98 -> 19;
            case 99 -> 229;
            case 100 -> 156;
            case 101 -> 40;
            case 102 -> 25;
            case 103 -> 181;
            case 104 -> 97;
            case 105 -> 65;
            case 106 -> 233;
            case 107 -> 150;
            case 108 -> 220;
            case 109 -> 56;
            case 110 -> 255;
            case 111 -> 69;
            case 112 -> 30;
            case 113 -> 141;
            case 114 -> 206;
            case 115 -> 116;
            case 116 -> 84;
            case 117 -> 18;
            case 118 -> 107;
            case 119 -> 128;
            case 120 -> 46;
            case 121 -> 5;
            case 122 -> 14;
            case 123 -> 232;
            case 124 -> 86;
            case 125 -> 204;
            case 126 -> 144;
            case 127 -> 218;
            case 128 -> 113;
            case 129 -> 121;
            case 130 -> 203;
            case 131 -> 81;
            case 132 -> 230;
            case 133 -> 140;
            case 134 -> 134;
            case 135 -> 217;
            case 136 -> 47;
            case 137 -> 117;
            case 138 -> 163;
            case 139 -> 87;
            case 140 -> 21;
            case 141 -> 102;
            case 142 -> 191;
            case 143 -> 112;
            case 144 -> 39;
            case 145 -> 201;
            case 146 -> 252;
            case 147 -> 32;
            case 148 -> 132;
            case 149 -> 91;
            case 150 -> 24;
            case 151 -> 123;
            case 152 -> 74;
            case 153 -> 168;
            case 154 -> 240;
            case 155 -> 205;
            case 156 -> 64;
            case 157 -> 57;
            case 158 -> 202;
            case 159 -> 213;
            case 160 -> 165;
            case 161 -> 115;
            case 162 -> 249;
            case 163 -> 13;
            case 164 -> 70;
            case 165 -> 88;
            case 166 -> 241;
            case 167 -> 58;
            case 168 -> 250;
            case 169 -> 41;
            case 170 -> 44;
            case 171 -> 216;
            case 172 -> 190;
            case 173 -> 208;
            case 174 -> 35;
            case 175 -> 43;
            case 176 -> 176;
            case 177 -> 103;
            case 178 -> 36;
            case 179 -> 237;
            case 180 -> 174;
            case 181 -> 95;
            case 182 -> 177;
            case 183 -> 42;
            case 184 -> 145;
            case 185 -> 85;
            case 186 -> 182;
            case 187 -> 151;
            case 188 -> 149;
            case 189 -> 71;
            case 190 -> 194;
            case 191 -> 12;
            case 192 -> 135;
            case 193 -> 55;
            case 194 -> 11;
            case 195 -> 125;
            case 196 -> 131;
            case 197 -> 148;
            case 198 -> 246;
            case 199 -> 75;
            case 200 -> 160;
            case 201 -> 68;
            case 202 -> 108;
            case 203 -> 1;
            case 204 -> 189;
            case 205 -> 3;
            case 206 -> 119;
            case 207 -> 17;
            case 208 -> 200;
            case 209 -> 15;
            case 210 -> 209;
            case 211 -> 22;
            case 212 -> 154;
            case 213 -> 50;
            case 214 -> 67;
            case 215 -> 166;
            case 216 -> 180;
            case 217 -> 197;
            case 218 -> 212;
            case 219 -> 16;
            case 220 -> 184;
            case 221 -> 170;
            case 222 -> 247;
            case 223 -> 228;
            case 224 -> 210;
            case 225 -> 6;
            case 226 -> 94;
            case 227 -> 226;
            case 228 -> 244;
            case 229 -> 236;
            case 230 -> 66;
            case 231 -> 77;
            case 232 -> 214;
            case 233 -> 215;
            case 234 -> 45;
            case 235 -> 222;
            case 236 -> 29;
            case 237 -> 187;
            case 238 -> 234;
            case 239 -> 238;
            case 240 -> 147;
            case 241 -> 142;
            case 242 -> 111;
            case 243 -> 118;
            case 244 -> 235;
            case 245 -> 122;
            case 246 -> 254;
            case 247 -> 157;
            case 248 -> 143;
            case 249 -> 239;
            case 250 -> 100;
            case 251 -> 31;
            case 252 -> 159;
            case 253 -> 251;
            case 254 -> 23;
            default -> 37;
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

         arr4[var2] = new String(var3).intern();
      }

      return arr4[var2];
   }

   private static int fn21(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 140;
      if (arr6[var3] == null) {
         arr6[var3] = (int)(arr5[var3] ^ var1);
      }

      return arr6[var3];
   }
}
