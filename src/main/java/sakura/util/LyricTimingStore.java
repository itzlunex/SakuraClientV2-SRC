package sakura.util;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;
import sakura.hud.SakuraPaths;
import sakura.math.SakuraBootstrap;

public final class LyricTimingStore {
   private static JsonObject field1;
   private static String str1;

   private static JsonObject fn36() {
      try {
         Path var0 = SakuraPaths.field1.resolve("sakura-lyric-timing.json");
         if (SakuraPaths.field2.fn10(var0)) {
            byte[] var1 = SakuraPaths.field2.fn1(var0, 262144);
            return JsonParser.parseString(new String(var1, StandardCharsets.UTF_8)).getAsJsonObject();
         }
      } catch (Exception var2) {
         SakuraBootstrap.field1.warn("Could not read lyric timing adjustments", var2);
      }

      return new JsonObject();
   }

   public static String fn4(UtilRecord1 var0) {
      try {
         String var1 = var0.str1() + "\n" + var0.str2() + "\n" + var0.str3() + "\n" + var0.longVal1();
         return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(var1.getBytes(StandardCharsets.UTF_8)));
      } catch (Exception var2) {
         throw new IllegalStateException(var2);
      }
   }

   public static int fn13(String param0) {
      if (param0 == null || !field1.has(param0)) {
         return 0;
      }
      try {
         return Math.clamp((long)field1.get(param0).getAsInt(), -30000, 30000);
      } catch (Exception var2) {
         return 0;
      }
   }

   public static int fn1(String param0, int param1) {
      int var3 = param1 == 0 ? 0 : Math.clamp((long)(fn13(param0) + param1), -30000, 30000);
      if (var3 == 0) {
         field1.remove(param0);
      } else {
         field1.addProperty(param0, Integer.valueOf(var3));
      }
      try {
         SakuraPaths.field2.fn1(SakuraPaths.field1.resolve("sakura-lyric-timing.json"), field1.toString().getBytes(StandardCharsets.UTF_8), 262144);
      } catch (Exception var4) {
         SakuraBootstrap.field1.warn("Could not save lyric timing adjustment", var4);
      }
      return var3;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      String[] IlllIIllIIIlllIlIl = null;
      long[] IllllllIlIlIIlIlll = null;
      char[] var33 = null;
      String[] var13 = new String[6];
      int var11 = 0;
      String var10 = "\u0012÷-ó\u009aË;Yà¡\u0016 ¤\u0006t!º¿?u\u007f7Ñ\u008c\u0007\u008f>\u0090\u009e\u0002a{'áÅ{c\u009b¢\u008c\u001e0x»\u0005%tÈ|])ßuæÔç\u0014äg°\u0016ýô\u00816/fìREîM&\u001f×¤!`êó\u0017ßYG%\u008cõ\bmE\u000bÜ1\u0086\\ë\u0005eE\u0080Rû|A'7Dï\u0016%f";
      int var12 = "\u0012÷-ó\u009aË;Yà¡\u0016 ¤\u0006t!º¿?u\u007f7Ñ\u008c\u0007\u008f>\u0090\u009e\u0002a{'áÅ{c\u009b¢\u008c\u001e0x»\u0005%tÈ|])ßuæÔç\u0014äg°\u0016ýô\u00816/fìREîM&\u001f×¤!`êó\u0017ßYG%\u008cõ\bmE\u000bÜ1\u0086\\ë\u0005eE\u0080Rû|A'7Dï\u0016%f"
         .length();
      char var9 = 24;
      int var17 = -1;

      label70:
      while (true) {
         byte var10000 = 108;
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
                     case 0 -> 100;
                     case 1 -> 20;
                     case 2 -> 116;
                     case 3 -> 86;
                     case 4 -> 36;
                     case 5 -> 36;
                     default -> 28;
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
                     IlllIIllIIIlllIlIl = var13;
                     str1 = "sakura-lyric-timing.json";
                     long var0 = 8522356630574421653L;
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "r\u0019\u009e\u0094Ì*9\u0095òUÐí\u0095\n¥\u0083e\u0099ñ¢î.K¢\rcÝ\r¾$\"I";
                     int var5 = "r\u0019\u009e\u0094Ì*9\u0095òUÐí\u0095\n¥\u0083e\u0099ñ¢î.K¢\rcÝ\r¾$\"I".length();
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
                                    IllllllIlIlIIlIlll = var6;

                                    field1 = fn36();
                                    break label999;
                                 }
                                 break;
                              default:
                                 var19[var27] = var54;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "qát\u0002¢¤\u00adD\u001d\u0014\u0001¼\u0096à\"ì";
                                 var5 = "qát\u0002¢¤\u00adD\u001d\u0014\u0001¼\u0096à\"ì".length();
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

                  var10 = "röí\u001fN\u009am¿æ±\u001aîé\u0013\u0011OÚ¾ÿ\u0099«f\u0087j\u0018\u0000e£m\u0087ÔTvÁ\u0088þÉu÷\u0082Ó¨-±ëb(¾£";
                  var12 = "röí\u001fN\u009am¿æ±\u001aîé\u0013\u0011OÚ¾ÿ\u0099«f\u0087j\u0018\u0000e£m\u0087ÔTvÁ\u0088þÉu÷\u0082Ó¨-±ëb(¾£".length();
                  var9 = 24;
                  var17 = -1;
            }

            var10000 = 40;
            var10001 = var10.substring(++var17, var17 + var9);
            var10002 = 0;
         }
      }
         }
   }

   private static Exception fn6(Exception var0) {
      return var0;
   }
}
