package sakura.core;

import java.util.Locale;
import net.minecraft.class_332;
import sakura.config.ConfigHelper1;
import sakura.event.EventHelper2;
import sakura.module.Module;
import sakura.net.SubCategory;
import sakura.screen.GuiBlurController;
import sakura.util.UtilHelper2;
import sakura.util.UtilHelper5;

public class ComboHud extends CoreHelper39 {
   private final EventHelper2 field1 = this.fn1(new EventHelper2("Show Distance", true));
   private final UtilHelper5 field2 = new UtilHelper5(0.0F, 10.0F);
   private final UtilHelper5 field3 = new UtilHelper5(0.0F, 8.0F);
   private int intVal1;
   private static String[] arr1;
   private static String[] arr2;

   public ComboHud() {
      super("Combo", "Hit combos and attack distance", SubCategory.field19, 1.0F, 0.55F);
   }

   @Override
   public void fn1(class_332 var1, float var2, boolean var3) {
      UtilHelper5 var17 = null;
      float var18 = 0.0F;
      float var20 = 0.0F;
      float var21 = 0.0F;
      Module[] var4 = Category.fn120();
      int var10000 = ((var3) ? 1 : 0);
      if (var4 != null) {
         var10000 = var3 ? 7 : UtilHelper2.fn26();
      }

      int var5;
      label96: {
         label97: {
            var5 = var10000;
            var10000 = var5;
            if (var4 != null) {
               if (var5 != this.intVal1) {
                  this.intVal1 = var5;
                  this.field2.fn6(0.0F);
               }

               var17 = this.field2;
               if (var4 == null) {
                  break label97;
               }

               this.field2.fn5(1.0F);
               var10000 = ((var3) ? 1 : 0);
            }

            if (var10000 != 0) {
               var18 = 1.0F;
               break label96;
            }

            var17 = this.field3;
         }

         var18 = var17.fn5(var5 > 0 ? 1.0F : 0.0F);
      }

      float var6;
      float var10001;
      label80: {
         label79: {
            var6 = var18;
            var10000 = ((var3) ? 1 : 0);
            if (var4 != null) {
               if (var3) {
                  break label79;
               }

               var20 = var6;
               var10001 = 0.02F;
               if (var4 == null) {
                  break label80;
               }

               float var24;
               var10000 = (var24 = var6 - 0.02F) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1);
            }

            if (var10000 < 0) {
               this.floatVal6 = 60.0F;
               this.floatVal7 = 20.0F;
               if (var4 != null) {
                  return;
               }
            }
         }

         var20 = 1.0F;
         var10001 = 0.25F * (1.0F - UtilHelper5.fn7(this.field2.fn29()));
      }

      float var7;
      String var8;
      String var10;
      String var11;
      float var23;
      label66: {
         var7 = var20 + var10001;
         var8 = var5 + "x";
         float var9 = ConfigHelper1.fn1(var8, 20.0F, true);
         var10 = fn4(-19597, -3584);
         var11 = this.field1.fn705() ? String.format(Locale.ROOT, "%.1f blocks", var3 ? 3.2 : UtilHelper2.fn27()) : null;
         var21 = var9 + 24.0F;
         var10001 = ConfigHelper1.fn1(var10, 6.5F, true);
         String var10002 = var11;
         if (var4 != null) {
            if (var11 == null) {
               var23 = 0.0F;
               break label66;
            }

            var10002 = var11;
         }

         var23 = ConfigHelper1.fn1(var10002, 6.5F, false);
      }

      float var12 = Math.max(var21, Math.max(var10001, var23) + 24.0F);
      float var13 = var11 == null ? 52.0F : 64.0F;
      this.floatVal6 = var12;
      this.floatVal7 = var13;
      var1.method_51448().pushMatrix();
      var1.method_51448().translate(var12 / 2.0F, var13 / 2.0F);
      var1.method_51448().scale(var7, var7);
      var1.method_51448().translate(-var12 / 2.0F, -var13 / 2.0F);
      ConfigHelper1.fn48(var6);
      fn1(var1, 0.0F, 0.0F, var12, var13);
      int var14 = GuiBlurController.fn44(0.0F);
      int var15 = GuiBlurController.fn44(0.5F);
      ConfigHelper1.fn3(var1, var8, var12 / 2.0F, 20.0F, 20.0F, -1, true);
      ConfigHelper1.fn1(var1, 12.0F, 32.0F, var12 - 24.0F, 2.0F, 1.0F, var14, var15);
      ConfigHelper1.fn3(var1, var10, var12 / 2.0F, 41.0F, 6.5F, -5855570, true);
      if (var4 != null) {
         if (var11 != null) {
            ConfigHelper1.fn3(var1, var11, var12 / 2.0F, 53.0F, 6.5F, -1, false);
         }

         ConfigHelper1.fn619();
      }

      var1.method_51448().popMatrix();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      long[] IlIlIlIlIIlllllIlI = null;
      char[] var30 = null;
      String[] var13 = new String[5];
      int var11 = 0;
      String var10 = "Ü·U\u0007&\u0005Ç\u008f\u0016\u0004J\u001ed_1\u009e\u009c\u0097u\u000fÃ4ËÙ<\u0096\u0019\u0099û\u001bÇõZ\u008cëT÷\u0099\u008d#\u0082`";
      int var12 = "Ü·U\u0007&\u0005Ç\u008f\u0016\u0004J\u001ed_1\u009e\u009c\u0097u\u000fÃ4ËÙ<\u0096\u0019\u0099û\u001bÇõZ\u008cëT÷\u0099\u008d#\u0082`"
         .length();
      char var9 = 5;
      int var16 = -1;

      label61:
      while (true) {
         byte var10000 = 93;
         String var10001 = var10.substring(++var16, var16 + var9);
         byte var10002 = -1;

         while (true) {
            label56: {
               char[] var34 = var10001.toCharArray();
               int var10004 = var34.length;
               int var14 = 0;
               int var37 = var10000;
               var30 = var34;
               int var22 = var10004;
               int var43;
               char[] var48;
               int var10006;
               if (var10004 <= 1) {
                  var48 = var34;
                  var43 = var10000;
                  var10006 = var14;
               } else {
                  var37 = var10000;
                  var22 = var10004;
                  if (var10004 <= var14) {
                     break label56;
                  }

                  var48 = var34;
                  var43 = var10000;
                  var10006 = var14;
               }

               while (true) {
                  var48[var10006] = (char)(var48[var10006] ^ var43 ^ switch (var14 % 7) {
                     case 0 -> 64;
                     case 1 -> 22;
                     case 2 -> 118;
                     case 3 -> 37;
                     case 4 -> 27;
                     case 5 -> 93;
                     default -> 17;
                  });
                  var14++;
                  if (var37 == 0) {
                     var10006 = var37;
                     var48 = var30;
                     var43 = var37;
                  } else {
                     if (var22 <= var14) {
                        break;
                     }

                     var48 = var30;
                     var43 = var37;
                     var10006 = var14;
                  }
               }
            }

            String var39 = new String(var30).intern();
            switch (var10002) {
               case 0:
                  var13[var11++] = var39;
                  if ((var16 += var9) >= var12) {
                     arr1 = var13;
                     arr2 = new String[5];
                     long var0 = 7316752667526376041L;
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "²\u007f\u009f÷}udÁ<ù@ööË\u0095\u0007";
                     int var5 = "²\u007f\u009f÷}udÁ<ù@ööË\u0095\u0007".length();
                     int var2 = 0;
                     do {
                        int var24 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var24, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        int var25 = var3++;
                        long var47 = (
                              (var7[0] & 255L) << 56
                                 | (var7[1] & 255L) << 48
                                 | (var7[2] & 255L) << 40
                                 | (var7[3] & 255L) << 32
                                 | (var7[4] & 255L) << 24
                                 | (var7[5] & 255L) << 16
                                 | (var7[6] & 255L) << 8
                                 | var7[7] & 255L
                           )
                           ^ var0;
                        byte var40 = -1;
                        var6[var25] = var47;
                     } while (var2 < var5);

                     IlIlIlIlIIlllllIlI = var6;
                     break label61;
                  }

                  var9 = var10.charAt(var16);
                  break;
               default:
                  var13[var11++] = var39;
                  if ((var16 += var9) < var12) {
                     var9 = var10.charAt(var16);
                     continue label61;
                  }

                  var10 = ".jFjg1\u009bÁ\u0088âÇ\rþ}º\u0017m\u008bßh²Bhþ\u007f";
                  var12 = ".jFjg1\u009bÁ\u0088âÇ\rþ}º\u0017m\u008bßh²Bhþ\u007f".length();
                  var9 = 11;
                  var16 = -1;
            }

            var10000 = 97;
            var10001 = var10.substring(++var16, var16 + var9);
            var10002 = 0;
         }
      }
   }

   private static String fn4(int var0, int var1) {
      int var2 = (var0 ^ -19598) & 65535;
      if (arr2[var2] == null) {
         char[] var3 = arr1[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 43;
            case 1 -> 165;
            case 2 -> 216;
            case 3 -> 58;
            case 4 -> 229;
            case 5 -> 204;
            case 6 -> 78;
            case 7 -> 71;
            case 8 -> 220;
            case 9 -> 84;
            case 10 -> 160;
            case 11 -> 23;
            case 12 -> 174;
            case 13 -> 186;
            case 14 -> 70;
            case 15 -> 41;
            case 16 -> 24;
            case 17 -> 201;
            case 18 -> 191;
            case 19 -> 8;
            case 20 -> 74;
            case 21 -> 20;
            case 22 -> 96;
            case 23 -> 128;
            case 24 -> 202;
            case 25 -> 100;
            case 26 -> 63;
            case 27 -> 12;
            case 28 -> 94;
            case 29 -> 207;
            case 30 -> 85;
            case 31 -> 194;
            case 32 -> 156;
            case 33 -> 250;
            case 34 -> 36;
            case 35 -> 210;
            case 36 -> 242;
            case 37 -> 251;
            case 38 -> 5;
            case 39 -> 45;
            case 40 -> 4;
            case 41 -> 196;
            case 42 -> 101;
            case 43 -> 235;
            case 44 -> 255;
            case 45 -> 140;
            case 46 -> 109;
            case 47 -> 199;
            case 48 -> 52;
            case 49 -> 195;
            case 50 -> 136;
            case 51 -> 146;
            case 52 -> 51;
            case 53 -> 143;
            case 54 -> 245;
            case 55 -> 211;
            case 56 -> 46;
            case 57 -> 241;
            case 58 -> 7;
            case 59 -> 144;
            case 60 -> 21;
            case 61 -> 22;
            case 62 -> 159;
            case 63 -> 82;
            case 64 -> 9;
            case 65 -> 223;
            case 66 -> 133;
            case 67 -> 91;
            case 68 -> 198;
            case 69 -> 131;
            case 70 -> 248;
            case 71 -> 44;
            case 72 -> 215;
            case 73 -> 200;
            case 74 -> 213;
            case 75 -> 117;
            case 76 -> 234;
            case 77 -> 155;
            case 78 -> 76;
            case 79 -> 243;
            case 80 -> 3;
            case 81 -> 92;
            case 82 -> 147;
            case 83 -> 56;
            case 84 -> 30;
            case 85 -> 233;
            case 86 -> 72;
            case 87 -> 157;
            case 88 -> 105;
            case 89 -> 80;
            case 90 -> 252;
            case 91 -> 14;
            case 92 -> 172;
            case 93 -> 112;
            case 94 -> 139;
            case 95 -> 73;
            case 96 -> 111;
            case 97 -> 75;
            case 98 -> 187;
            case 99 -> 231;
            case 100 -> 124;
            case 101 -> 134;
            case 102 -> 47;
            case 103 -> 179;
            case 104 -> 208;
            case 105 -> 65;
            case 106 -> 142;
            case 107 -> 39;
            case 108 -> 1;
            case 109 -> 27;
            case 110 -> 108;
            case 111 -> 205;
            case 112 -> 15;
            case 113 -> 164;
            case 114 -> 184;
            case 115 -> 148;
            case 116 -> 253;
            case 117 -> 240;
            case 118 -> 168;
            case 119 -> 0;
            case 120 -> 26;
            case 121 -> 106;
            case 122 -> 176;
            case 123 -> 38;
            case 124 -> 170;
            case 125 -> 48;
            case 126 -> 123;
            case 127 -> 218;
            case 128 -> 125;
            case 129 -> 89;
            case 130 -> 171;
            case 131 -> 192;
            case 132 -> 230;
            case 133 -> 42;
            case 134 -> 68;
            case 135 -> 190;
            case 136 -> 25;
            case 137 -> 69;
            case 138 -> 66;
            case 139 -> 67;
            case 140 -> 181;
            case 141 -> 33;
            case 142 -> 97;
            case 143 -> 177;
            case 144 -> 64;
            case 145 -> 254;
            case 146 -> 83;
            case 147 -> 130;
            case 148 -> 247;
            case 149 -> 238;
            case 150 -> 2;
            case 151 -> 99;
            case 152 -> 237;
            case 153 -> 98;
            case 154 -> 86;
            case 155 -> 104;
            case 156 -> 162;
            case 157 -> 55;
            case 158 -> 137;
            case 159 -> 182;
            case 160 -> 17;
            case 161 -> 115;
            case 162 -> 180;
            case 163 -> 53;
            case 164 -> 185;
            case 165 -> 135;
            case 166 -> 225;
            case 167 -> 232;
            case 168 -> 35;
            case 169 -> 77;
            case 170 -> 18;
            case 171 -> 127;
            case 172 -> 16;
            case 173 -> 118;
            case 174 -> 122;
            case 175 -> 178;
            case 176 -> 49;
            case 177 -> 169;
            case 178 -> 197;
            case 179 -> 228;
            case 180 -> 50;
            case 181 -> 79;
            case 182 -> 193;
            case 183 -> 153;
            case 184 -> 11;
            case 185 -> 206;
            case 186 -> 209;
            case 187 -> 29;
            case 188 -> 110;
            case 189 -> 226;
            case 190 -> 244;
            case 191 -> 163;
            case 192 -> 214;
            case 193 -> 13;
            case 194 -> 222;
            case 195 -> 150;
            case 196 -> 126;
            case 197 -> 121;
            case 198 -> 175;
            case 199 -> 173;
            case 200 -> 62;
            case 201 -> 114;
            case 202 -> 113;
            case 203 -> 167;
            case 204 -> 189;
            case 205 -> 236;
            case 206 -> 138;
            case 207 -> 32;
            case 208 -> 120;
            case 209 -> 149;
            case 210 -> 151;
            case 211 -> 249;
            case 212 -> 154;
            case 213 -> 239;
            case 214 -> 107;
            case 215 -> 28;
            case 216 -> 88;
            case 217 -> 203;
            case 218 -> 103;
            case 219 -> 102;
            case 220 -> 132;
            case 221 -> 224;
            case 222 -> 221;
            case 223 -> 37;
            case 224 -> 57;
            case 225 -> 6;
            case 226 -> 116;
            case 227 -> 59;
            case 228 -> 129;
            case 229 -> 119;
            case 230 -> 19;
            case 231 -> 87;
            case 232 -> 60;
            case 233 -> 10;
            case 234 -> 246;
            case 235 -> 54;
            case 236 -> 212;
            case 237 -> 93;
            case 238 -> 34;
            case 239 -> 141;
            case 240 -> 61;
            case 241 -> 161;
            case 242 -> 219;
            case 243 -> 227;
            case 244 -> 145;
            case 245 -> 90;
            case 246 -> 217;
            case 247 -> 81;
            case 248 -> 31;
            case 249 -> 166;
            case 250 -> 95;
            case 251 -> 152;
            case 252 -> 188;
            case 253 -> 183;
            case 254 -> 40;
            default -> 158;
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
}
