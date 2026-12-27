package sakura.net;

import java.util.Iterator;
import java.util.List;
import sakura.module.ClickGUI;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3;
import sakura.util.UtilHelper3_2;

public final class ThemeManager {
   public static int intVal1;
   public static int intVal2;
   public static int intVal3;
   public static int intVal4;
   public static int intVal5;
   public static int intVal6;
   public static int intVal7;
   public static int intVal8;
   public static int intVal9;
   public static final int intVal10 = -1;
   public static int intVal11;
   public static int intVal12;
   public static int intVal13;
   public static List<NetRecord1> list1;
   private final ClickGUI field1;

   public ThemeManager(ClickGUI var1) {
      this.field1 = var1;
   }

   public static String[] fn646() {
      int[] var10000 = SubCategory.fn639();
      String[] var1 = new String[list1.size() + 1];
      int var2 = 0;
      int[] var0 = var10000;

      while (true) {
         if (var2 < list1.size()) {
            var1[var2] = list1.get(var2).str1();
            var2++;
            if (var0 != null) {
               break;
            }

            if (var0 == null) {
               continue;
            }
         }

         var1[list1.size()] = "Custom";
         break;
      }

      return var1;
   }

   private NetRecord1 fn647() {
      NetRecord1 var5 = null;
      int[] var10000 = SubCategory.fn639();
      String var2 = this.field1.field1.fn724();
      int[] var1 = var10000;
      Iterator var3 = list1.iterator();

      while (true) {
         if (var3.hasNext()) {
            NetRecord1 var4 = (NetRecord1)var3.next();
            var5 = var4;
            if (var1 != null) {
               break;
            }

            if (var4.str1().equals(var2)) {
               var5 = var4;
               break;
            }

            if (var1 == null) {
               continue;
            }
         }

         return null;
      }

      return var5;
   }

   public int fn648() {
      int[] var1 = SubCategory.fn639();
      int var10000 = ((UtilHelper3.fn28()) ? 1 : 0);
      if (var1 == null) {
         if (var10000 == 0) {
            NetRecord1 var2 = this.fn647();
            Object var3 = var2;
            if (var1 == null) {
               if (var2 != null) {
                  return var2.intVal1();
               }

               var3 = this.field1.field3.fn724();
            }

            return (Integer)var3;
         }

         var10000 = UtilHelper3.fn4(0.0F);
      }

      return var10000;
   }

   public int fn649() {
      int[] var1 = SubCategory.fn639();
      int var10000 = ((UtilHelper3.fn28()) ? 1 : 0);
      if (var1 == null) {
         if (var10000 == 0) {
            NetRecord1 var2 = this.fn647();
            Object var3 = var2;
            if (var1 == null) {
               if (var2 != null) {
                  return var2.intVal2();
               }

               var3 = this.field1.field4.fn724();
            }

            return (Integer)var3;
         }

         var10000 = UtilHelper3.fn4(0.5F);
      }

      return var10000;
   }

   public int fn49(float var1) {
      int[] var2;
      ClickGUI var7;
      label32: {
         var2 = SubCategory.fn639();
         boolean var10000 = UtilHelper3.fn28();
         if (var2 == null) {
            if (var10000) {
               return UtilHelper3.fn4(var1);
            }

            var7 = this.field1;
            if (var2 != null) {
               break label32;
            }

            var10000 = this.field1.field5.fn98("Static");
         }

         if (var10000) {
            return this.fn648();
         }

         var7 = this.field1;
      }

      float var3 = var7.field6.fn718();
      double var4 = (UtilHelper1.fn19() * var3 * 0.25 + var1) % 1.0;
      double var8 = var4;
      double var10001 = 0.0;
      if (var2 == null) {
         if (var4 < 0.0) {
            var4++;
         }

         var8 = 0.5;
         var10001 = 0.5 * Math.cos(var4 * Math.PI * 2.0);
      }

      float var6 = (float)(var8 - var10001);
      return UtilHelper3_2.fn1(this.fn648(), this.fn649(), var6);
   }

   static {
      label999: {
      long var1 = 2558382325277448506L;
      long[] var0 = new long[48];
      int var4 = 0;
      String var5 = "\u0083HÒc\u0081ÌÙ3\u008c\u0099\u0010r~39°\u0086\u0092n \u0081ÌÙ1PIg{~3dT\u0087pèZ~ã\u0012 ®¿ÆJ~°&\u008fäËDþ~êÿ\u0016]D\u0080]~ìù\u001f¿áÖ\u0080\u00933&Å¾f\u0006T~¦¥Å°,¡ÉtÝÈ.7ÈÁw~3¤¶Þ\u0016Â1\u0081ÌÙ7\u008cÖ9»~æó\n§ö\u0017\u0099~ØÍ-{z\u0099î\u0081ÌÙ0Üþ@ \u0081ÌÙ2\nü.k~FÖ\u0010\u0000½7z~¦³H.\u001dë:\u0081ÌÙ4\fºp%~\u0018öq+NIK~j\u007f\u0094y\u0093Ñ%~3\u008bh\u0014Øm\u009e\u0081ÌÙ=ÇQß\u0084~\u007fSÅå{-\u0086~BW¬\u0002\u0002¯\u009b~t&@Ò Ã\u009c~3p\u0012Nêg|~ñ,Å\u001e\u0013E\u0002~F¡ÅéO=´\u0081ÌÙ6\u0007V´¿\u0081ÌÙ<7ý\u0005Ç~³kÅýZ\u00011~¶,ÅµsT8~3³²å[\u0094°~ãjQ\u0019\u008cQi~//Å#$êÓ~>+ÈÅ½\u008fW~@&êÄ?=\u0015~ÖÃ$óËM\u008f~3EÔ¦tf\t~L\u000fÅ\u0019\u0010íç~ÔÁ!\u008c2\"\u008f~3iæ:Y\"â~3äÊ[\u0081õ÷~utÅ";
      int var6 = "\u0083HÒc\u0081ÌÙ3\u008c\u0099\u0010r~39°\u0086\u0092n \u0081ÌÙ1PIg{~3dT\u0087pèZ~ã\u0012 ®¿ÆJ~°&\u008fäËDþ~êÿ\u0016]D\u0080]~ìù\u001f¿áÖ\u0080\u00933&Å¾f\u0006T~¦¥Å°,¡ÉtÝÈ.7ÈÁw~3¤¶Þ\u0016Â1\u0081ÌÙ7\u008cÖ9»~æó\n§ö\u0017\u0099~ØÍ-{z\u0099î\u0081ÌÙ0Üþ@ \u0081ÌÙ2\nü.k~FÖ\u0010\u0000½7z~¦³H.\u001dë:\u0081ÌÙ4\fºp%~\u0018öq+NIK~j\u007f\u0094y\u0093Ñ%~3\u008bh\u0014Øm\u009e\u0081ÌÙ=ÇQß\u0084~\u007fSÅå{-\u0086~BW¬\u0002\u0002¯\u009b~t&@Ò Ã\u009c~3p\u0012Nêg|~ñ,Å\u001e\u0013E\u0002~F¡ÅéO=´\u0081ÌÙ6\u0007V´¿\u0081ÌÙ<7ý\u0005Ç~³kÅýZ\u00011~¶,ÅµsT8~3³²å[\u0094°~ãjQ\u0019\u008cQi~//Å#$êÓ~>+ÈÅ½\u008fW~@&êÄ?=\u0015~ÖÃ$óËM\u008f~3EÔ¦tf\t~L\u000fÅ\u0019\u0010íç~ÔÁ!\u008c2\"\u008f~3iæ:Y\"â~3äÊ[\u0081õ÷~utÅ"
         .length();
      int var3 = 0;
      label44:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var0;
         var10001 = var4++;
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
            long var14 = var10002 ^ var1;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var14;
                  if (var3 >= var6) {
                     intVal2 = (int)var0[14];
                     intVal3 = (int)var0[42];
                     intVal5 = (int)var0[7];
                     intVal11 = (int)var0[21];
                     intVal8 = (int)var0[6];
                     intVal9 = (int)var0[8];
                     intVal1 = (int)var0[10];
                     intVal6 = (int)var0[46];
                     intVal12 = (int)var0[18];
                     intVal7 = (int)var0[13];
                     intVal4 = (int)var0[39];
                     intVal13 = (int)var0[18];
                     NetRecord1[] var9 = new NetRecord1[(int)var0[19]];
                     var9[0] = new NetRecord1("Lavender", (int)var0[45], (int)var0[29]);
                     var9[1] = new NetRecord1("Sakura", (int)var0[43], (int)var0[47]);
                     var9[2] = new NetRecord1("Sunset", (int)var0[3], (int)var0[34]);
                     var9[3] = new NetRecord1("Mint", (int)var0[38], (int)var0[4]);
                     var9[4] = new NetRecord1("Ocean", (int)var0[41], (int)var0[9]);
                     var9[5] = new NetRecord1("Crimson", (int)var0[11], (int)var0[20]);
                     var9[(int)var0[31]] = new NetRecord1("Aurora", (int)var0[5], (int)var0[24]);
                     var9[(int)var0[23]] = new NetRecord1("Mono", (int)var0[37], (int)var0[25]);
                     var9[(int)var0[16]] = new NetRecord1("Neon", (int)var0[28], (int)var0[44]);
                     var9[(int)var0[0]] = new NetRecord1("Gold", (int)var0[1], (int)var0[27]);
                     var9[(int)var0[15]] = new NetRecord1("Forest", (int)var0[26], (int)var0[35]);
                     var9[(int)var0[2]] = new NetRecord1("Ice", (int)var0[36], (int)var0[32]);
                     var9[(int)var0[30]] = new NetRecord1("Vapor", (int)var0[40], (int)var0[33]);
                     var9[(int)var0[12]] = new NetRecord1("Blood", (int)var0[22], (int)var0[17]);
                     list1 = List.of(var9);
                     break label999;
                  }
                  break;
               default:
                  var10000[var10001] = var14;
                  if (var3 < var6) {
                     continue label44;
                  }

                  var5 = "\u0012\u0004\u0017\u0097~îû\u001d{©(ð~3¶\u0094";
                  var6 = "\u0012\u0004\u0017\u0097~îû\u001d{©(ð~3¶\u0094".length();
                  var3 = 0;
            }

            int var11 = var3;
            var3 += 8;
            var7 = var5.substring(var11, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var0;
            var10001 = var4++;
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
}
