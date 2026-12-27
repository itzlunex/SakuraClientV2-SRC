package sakura.util;

import sakura.config.ConfigHelper1;

public final class LyricLine {
   public final long longVal1;
   public long[] arr1;
   public long longVal2;
   public float floatVal1;
   public final String str1;
   public final String[] arr2;
   public final float[] arr3;
   public final float[] arr4;
   public float floatVal2;
   public float floatVal3;
   public float floatVal4;
   private static String str2;

   public long fn1(long var1) {
      int[] var3 = UtilHelper3_2.fn69();
      long var10000 = this.longVal2;
      long var10001 = 0L;
      if (var3 != null) {
         if (this.longVal2 > 0L) {
            return this.longVal2;
         }

         var10000 = var1;
         var10001 = 1L;
      }

      return Math.clamp(var10000, var10001, Math.min(8500L, Math.max(1800L, this.arr2.length * 650L + 650L)));
   }

   public int fn15() {
      return this.arr2.length;
   }

   public String fn3(int var1) {
      return this.arr2[var1];
   }

   public float fn4(int var1) {
      return var1 == 0 ? this.floatVal1 : this.arr3[var1 - 1];
   }

   public float fn5(int var1) {
      return this.arr3[var1];
   }

   public LyricLine(long var1, String var3) {
      this.longVal1 = var1;
      this.str1 = var3.isBlank() ? "…" : var3.strip().replaceAll(str2, " ");
      this.arr2 = this.str1.split(" ");
      this.arr3 = new float[this.arr2.length];
      this.arr4 = (float[])this.arr3.clone();
      float var4 = 0.0F;

      for (int var5 = 0; var5 < this.arr2.length; var5++) {
         String var6 = this.arr2[var5];
         var4 += (float)Math.max(1L, LyricsLookupService.field3.matcher(var6).results().count()) + 0.12F * var6.length();
         this.arr3[var5] = var4;
      }

      for (int var7 = 0; var7 < this.arr3.length; var7++) {
         this.arr3[var7] = this.arr3[var7] / var4;
      }
   }

   public void fn1(float var1) {
      int[] var2 = UtilHelper3_2.fn69();
      float var5;
      int var10000 = (var5 = var1 - this.floatVal4) == 0.0F ? 0 : (var5 < 0.0F ? -1 : 1);
      if (var2 != null) {
         if (var10000 == 0) {
            return;
         }

         this.floatVal4 = var1;
         this.floatVal2 = Math.min(8.0F, 8.0F * var1 / Math.max(1.0F, ConfigHelper1.fn1(this.str1, 8.0F, true)));
         this.floatVal3 = ConfigHelper1.fn1(this.str1, this.floatVal2, true);
         var10000 = 0;
      }

      int var3 = var10000;
      int var4 = 0;

      while (var4 < this.arr2.length) {
         int var10001 = this.arr2[var4].length();
         int var10002 = var4;
         if (var2 != null) {
            var10002 = var4 == 0 ? 0 : 1;
         }

         var3 += var10001 + var10002;
         this.arr4[var4] = ConfigHelper1.fn1(this.str1.substring(0, var3), this.floatVal2, true);
         var4++;
         if (var2 == null) {
            break;
         }
      }
   }

   public float fn2(float var1) {
      float var6 = 0.0F;
      int[] var10000 = UtilHelper3_2.fn69();
      float var3 = this.floatVal1;
      int[] var2 = var10000;
      float var4 = 0.0F;
      int var5 = 0;

      while (true) {
         if (var5 < this.arr3.length) {
            var6 = var1;
            if (var2 == null) {
               break;
            }

            if (var2 != null) {
               if (var1 <= this.arr3[var5]) {
                  return var4 + (this.arr4[var5] - var4) * Math.max(0.0F, (var1 - var3) / (this.arr3[var5] - var3));
               }

               var3 = this.arr3[var5];
               var6 = this.arr4[var5];
            }

            var4 = var6;
            var5++;
            if (var2 != null) {
               continue;
            }
         }

         var6 = this.floatVal3;
         break;
      }

      return var6;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      long[] IllIlIlIIlIlIllllI = null;
      char[] var10003 = "M:Z".toCharArray();
      int var10004 = var10003.length;
      int var8 = 0;
      byte var34 = 90;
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
         var10007 = 90;
         var10006 = var10008;
         switch (var8 % 7) {
            case 0:
               var50 = 75;
               break;
            case 1:
               var50 = 19;
               break;
            case 2:
               var50 = 43;
               break;
            case 3:
               var50 = 32;
               break;
            case 4:
               var50 = 48;
               break;
            case 5:
               var50 = 48;
               break;
            default:
               var50 = 25;
         }
      } else {
         var34 = 90;
         var19 = var10004;
         if (var10004 <= var8) {
            String var39 = new String(var10003).intern();
            int var25 = -1;
            str2 = var39;
            long var9 = 6076354561234952470L;
            long[] var14 = new long[4];
            int var11 = 0;
            String var12 = "I_fë°\u001d;®f,·:âõ\u0091ï";
            int var13 = "I_fë°\u001d;®f,·:âõ\u0091ï".length();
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

                           break label999;
                        }
                        break;
                     default:
                        var18[var25] = var48;
                        if (var10 < var13) {
                           continue label71;
                        }

                        var12 = "9\u0012ö¤#ð\u0089yjËû_\u009c\u001aGì";
                        var13 = "9\u0012ö¤#ð\u0089yjËû_\u009c\u001aGì".length();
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
         var10007 = 90;
         var10006 = var51;
         switch (var8 % 7) {
            case 0:
               var50 = 75;
               break;
            case 1:
               var50 = 19;
               break;
            case 2:
               var50 = 43;
               break;
            case 3:
               var50 = 32;
               break;
            case 4:
               var50 = 48;
               break;
            case 5:
               var50 = 48;
               break;
            default:
               var50 = 25;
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
                  var50 = 75;
                  break;
               case 1:
                  var50 = 19;
                  break;
               case 2:
                  var50 = 43;
                  break;
               case 3:
                  var50 = 32;
                  break;
               case 4:
                  var50 = 48;
                  break;
               case 5:
                  var50 = 48;
                  break;
               default:
                  var50 = 25;
            }
         } else {
            if (var19 <= var8) {
               String var36 = new String(var10002).intern();
               int var21 = -1;
               str2 = var36;
               long var0 = 6076354561234952470L;
               long[] var6 = new long[4];
               int var3 = 0;
               String var4 = "I_fë°\u001d;®f,·:âõ\u0091ï";
               int var5 = "I_fë°\u001d;®f,·:âõ\u0091ï".length();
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

                              break label999;
                           }
                           break;
                        default:
                           var10000[var21] = var46;
                           if (var2 < var5) {
                              continue label37;
                           }

                           var4 = "9\u0012ö¤#ð\u0089yjËû_\u009c\u001aGì";
                           var5 = "9\u0012ö¤#ð\u0089yjËû_\u009c\u001aGì".length();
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
                  var50 = 75;
                  break;
               case 1:
                  var50 = 19;
                  break;
               case 2:
                  var50 = 43;
                  break;
               case 3:
                  var50 = 32;
                  break;
               case 4:
                  var50 = 48;
                  break;
               case 5:
                  var50 = 48;
                  break;
               default:
                  var50 = 25;
            }
         }
      }
         }
   }
}
