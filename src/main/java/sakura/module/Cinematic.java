package sakura.module;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Random;
import net.minecraft.class_310;
import net.minecraft.class_332;
import sakura.config.ConfigHelper1;
import sakura.core.Category;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3_2;
import sakura.util.UtilHelper5;

public class Cinematic extends ModuleHelper43 {
   public static Cinematic field1;
   private final EventHelper2 field2 = this.fn1(new EventHelper2("Letterbox", true));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Bar Size", 0.11, 0.03, 0.25, 0.01));
   private final EventHelper2 field4 = this.fn1(new EventHelper2("Vignette", true));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Vignette Strength", 0.5, 0.1, 1.0, 0.05));
   private final EventHelper2 field6 = this.fn1(new EventHelper2("Film Grain", true));
   private final NumberSetting field7 = this.fn1(new NumberSetting("Grain Amount", 0.35, 0.05, 1.0, 0.05));
   private final EventHelper2 field8 = this.fn1(new EventHelper2("Thirds Grid", false));
   private final EventHelper2 field9 = this.fn1(new EventHelper2("Camcorder", false));
   private final EventHelper2 field10 = this.fn1(new EventHelper2("Hide Client HUD", true));
   private final EventHelper2 field11 = this.fn1(new EventHelper2("Color Tint", false));
   private final ColorSetting field12 = this.fn1(new ColorSetting("Tint", 587176540, false));
   private final UtilHelper5 field13 = new UtilHelper5(0.0F, 5.0F);
   private double doubleVal1;
   private final Random field14 = new Random();
   private static long[] arr1;
   private static Integer[] arr2;

   public Cinematic() {
      super("Cinematic", "Cinematic bars, vignette, film grain and recording overlay, including in F1 mode", Category.field4, SubCategory.field32);
      field1 = this;
      this.field3.fn1(this.field2::fn705);
      this.field5.fn1(this.field4::fn705);
      this.field7.fn1(this.field6::fn705);
      this.field12.fn1(this.field11::fn705);
   }

   @Override
   public boolean fn127() {
      return false;
   }

   @Override
   public void fn73() {
      this.doubleVal1 = UtilHelper1.fn19();
      this.field13.fn6(0.0F);
   }

   public static void fn1(class_332 var0, boolean var1) {
      Module[] var2 = Category.fn120();
      Cinematic var10000 = field1;
      if (var2 != null) {
         if (field1 == null) {
            return;
         }

         var10000 = field1;
      }

      if (var10000.fn273()) {
         class_310 var3 = mcObj1;
         if (var2 != null) {
            if (mcObj1.field_1724 == null) {
               return;
            }

            var3 = mcObj1;
         }

         if (var3.field_1690.field_1842 == var1) {
            field1.fn1(var0);
         }
      }
   }

   public static boolean fn81() {
      Module[] var0 = Category.fn120();
      Cinematic var10000 = field1;
      if (var0 != null) {
         if (field1 == null) {
            return false;
         }

         var10000 = field1;
      }

      boolean var1 = var10000.fn273();
      if (var0 != null) {
         if (!var1) {
            return false;
         }

         var1 = field1.field10.fn705();
      }

      return var0 == null ? var1 : var1;
   }

   private void fn1(class_332 var1) {
      float var33 = 0.0F;
      float var3 = var1.method_51421();
      float var4 = var1.method_51443();
      float var5 = ConfigHelper1.floatVal1;
      Module[] var10000 = Category.fn120();
      ConfigHelper1.floatVal1 = 1.0F;
      Module[] var2 = var10000;
      int var32 = ((this.field11.fn705()) ? 1 : 0);
      if (var2 != null) {
         if (var32 != 0) {
            ConfigHelper1.fn1(var1, 0.0F, 0.0F, var3, var4, 0.0F, this.field12.fn722());
         }

         var32 = ((this.field4.fn705()) ? 1 : 0);
      }

      if (var2 != null) {
         if (var32 != 0) {
            float var6 = this.field5.fn718();
            float var7 = var4 * 0.35F;
            float var8 = var3 * 0.28F;
            int var9 = fn4(1853, 5312967583036970862L);
            ConfigHelper1.fn2(var1, 0.0F, 0.0F, var3, var7, 0.0F, UtilHelper3_2.fn2(var9, var6 * 0.75F), 0);
            ConfigHelper1.fn2(var1, 0.0F, var4 - var7, var3, var7, 0.0F, 0, UtilHelper3_2.fn2(var9, var6 * 0.75F));
            ConfigHelper1.fn1(var1, 0.0F, 0.0F, var8, var4, 0.0F, UtilHelper3_2.fn2(var9, var6 * 0.85F), 0);
            ConfigHelper1.fn1(var1, var3 - var8, 0.0F, var8, var4, 0.0F, 0, UtilHelper3_2.fn2(var9, var6 * 0.85F));
         }

         var32 = ((this.field6.fn705()) ? 1 : 0);
      }

      label76: {
         label82: {
            if (var2 != null) {
               if (var32 == 0) {
                  break label82;
               }

               this.field14.setSeed(UtilHelper1.fn17() * 31L);
               var32 = Math.round(700.0F * this.field7.fn718());
            }

            int var20 = var32;
            int var22 = 0;

            while (var22 < var20) {
               float var25 = this.field14.nextFloat() * var3;
               float var27 = this.field14.nextFloat() * var4;
               var33 = 0.5F + this.field14.nextFloat() * 0.8F;
               if (var2 == null) {
                  break label76;
               }

               float var10 = var33;
               int var34 = ((this.field14.nextBoolean()) ? 1 : 0);
               if (var2 != null) {
                  var34 = var34 != 0 ? -1 : -16777216;
               }

               int var11 = var34;
               ConfigHelper1.fn1(var1, var25, var27, var10, var10, 0.0F, UtilHelper3_2.fn3(var11, 18 + this.field14.nextInt(40)));
               var22++;
               if (var2 == null) {
                  break;
               }
            }
         }

         var33 = 0.0F;
      }

      float var21 = var33;
      boolean var35 = this.field2.fn705();
      if (var2 != null) {
         if (var35) {
            var21 = var4 * this.field3.fn718() * UtilHelper5.fn7(this.field13.fn5(1.0F));
            ConfigHelper1.fn1(var1, 0.0F, 0.0F, var3, var21, 0.0F, -16777216);
            ConfigHelper1.fn1(var1, 0.0F, var4 - var21, var3, var21, 0.0F, -16777216);
         }

         var35 = this.field8.fn705();
      }

      if (var2 != null) {
         if (var35) {
            int var23 = 1090519039;
            float var28 = var4 - var21 * 2.0F;
            ConfigHelper1.fn1(var1, var3 / 3.0F, var21, 0.6F, var28, 0.0F, var23);
            ConfigHelper1.fn1(var1, var3 * 2.0F / 3.0F, var21, 0.6F, var28, 0.0F, var23);
            ConfigHelper1.fn1(var1, 0.0F, var21 + var28 / 3.0F, var3, 0.6F, 0.0F, var23);
            ConfigHelper1.fn1(var1, 0.0F, var21 + var28 * 2.0F / 3.0F, var3, 0.6F, 0.0F, var23);
         }

         var35 = this.field9.fn705();
      }

      if (var35) {
         float var24 = 14.0F;
         float var26 = var21 + var24;
         float var29 = var4 - var21 - var24;
         int var30 = fn4(15382, 1808072355446795331L);
         float var31 = 18.0F;
         float var12 = 1.2F;
         ConfigHelper1.fn1(var1, var24, var26, var31, var12, 0.0F, var30);
         ConfigHelper1.fn1(var1, var24, var26, var12, var31, 0.0F, var30);
         ConfigHelper1.fn1(var1, var3 - var24 - var31, var26, var31, var12, 0.0F, var30);
         ConfigHelper1.fn1(var1, var3 - var24 - var12, var26, var12, var31, 0.0F, var30);
         ConfigHelper1.fn1(var1, var24, var29 - var12, var31, var12, 0.0F, var30);
         ConfigHelper1.fn1(var1, var24, var29 - var31, var12, var31, 0.0F, var30);
         ConfigHelper1.fn1(var1, var3 - var24 - var31, var29 - var12, var31, var12, 0.0F, var30);
         ConfigHelper1.fn1(var1, var3 - var24 - var12, var29 - var31, var12, var31, 0.0F, var30);
         double var13 = UtilHelper1.fn19() - this.doubleVal1;
         double var36 = var13 % 1.0;
         if (var2 != null) {
            if (var36 < 0.6) {
               ConfigHelper1.fn3(var1, var24 + 12.0F, var26 + 14.0F, 3.2F, -53184);
            }

            ConfigHelper1.fn2(var1, "REC", var24 + 19.0F, var26 + 14.0F, 7.5F, var30, true);
            var36 = var13;
         }

         long var15 = (long)var36;
         String var17 = String.format(Locale.ROOT, "%02d:%02d:%02d", var15 / 3600L, var15 / 60L % 60L, var15 % 60L);
         ConfigHelper1.fn4(var1, var17, var3 - var24 - 8.0F, var26 + 14.0F, 7.5F, var30, true);
         ConfigHelper1.fn2(var1, "SAKURA CAM  ·  4K 60", var24 + 8.0F, var29 - 12.0F, 6.0F, -1325400065, false);
         ConfigHelper1.fn4(
            var1, LocalDate.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy")), var3 - var24 - 8.0F, var29 - 12.0F, 6.0F, -1325400065, false
         );
         float var18 = var3 - var24 - 26.0F;
         float var19 = var26 + 24.0F;
         ConfigHelper1.fn1(var1, var18, var19, 18.0F, 8.0F, 1.5F, 0.8F, var30);
         ConfigHelper1.fn1(var1, var18 + 18.5F, var19 + 2.5F, 1.5F, 3.0F, 0.5F, var30);
         ConfigHelper1.fn1(var1, var18 + 1.5F, var19 + 1.5F, 12.0F, 5.0F, 1.0F, -427950168);
      }

      ConfigHelper1.floatVal1 = var5;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      long[] IlIIllIlIIllIllIIl = null;
      String[] IlIllllIlIllIllllI = null;
      char[] var46 = null;
      String[] var21 = new String[17];
      int var19 = 0;
      String var18 = "á\u0086OßD¿qâ\u0014\u0014%ûúÍè;\u0003\u0093\rY§±JcÈ\bé× \u000e\u000e\u008cy¡£ð\u0083\u0099³vÙA\u0081À\u0004ûXÄY\t\u0082\u001e\u001e\u0080Ï±÷&ö\f\u001f\u0015&\u0095%ßü\u0086\bn\u008f \u0011\u001f\u008e\u0013\u0099NíÎ\u0016\u0092S`ã\u009a\u0094ÉÔÑ\t:îý\u0002âÁM_n\n\u0092ð\u009fÙ\u0097øÕ¹\u0004\u0013\u000fG\"Æ\u0007Òc¨\u001a\u0000bß\r@j9\n:þ®\u0094Ö\u001c6y\u0002\u0007\bûí\u008fõÝ`¼§\nV\u0089\u0086¾\u0081|âö}å\u0003lPÝP½rù\r3\u0000h\u0010\u0005m¯* Á0\u0094Ò½G\u0094¼q»ºÃ|¾x%·n3Y\u0085Ä§m=\u0085L:©2ûë`YP\u0017\u001dðL.¬\u0006\u008a©X_\u001fé  ïÿs/*Ï|/T\u008a\r\u0086\u0006\u0010¿7\u001b";
      int var20 = "á\u0086OßD¿qâ\u0014\u0014%ûúÍè;\u0003\u0093\rY§±JcÈ\bé× \u000e\u000e\u008cy¡£ð\u0083\u0099³vÙA\u0081À\u0004ûXÄY\t\u0082\u001e\u001e\u0080Ï±÷&ö\f\u001f\u0015&\u0095%ßü\u0086\bn\u008f \u0011\u001f\u008e\u0013\u0099NíÎ\u0016\u0092S`ã\u009a\u0094ÉÔÑ\t:îý\u0002âÁM_n\n\u0092ð\u009fÙ\u0097øÕ¹\u0004\u0013\u000fG\"Æ\u0007Òc¨\u001a\u0000bß\r@j9\n:þ®\u0094Ö\u001c6y\u0002\u0007\bûí\u008fõÝ`¼§\nV\u0089\u0086¾\u0081|âö}å\u0003lPÝP½rù\r3\u0000h\u0010\u0005m¯* Á0\u0094Ò½G\u0094¼q»ºÃ|¾x%·n3Y\u0085Ä§m=\u0085L:©2ûë`YP\u0017\u001dðL.¬\u0006\u008a©X_\u001fé  ïÿs/*Ï|/T\u008a\r\u0086\u0006\u0010¿7\u001b"
         .length();
      char var17 = '\b';
      int var26 = -1;

      label88:
      while (true) {
         byte var10000 = 22;
         String var10001 = var18.substring(++var26, var26 + var17);
         byte var10002 = -1;

         while (true) {
            label83: {
               char[] var54 = var10001.toCharArray();
               int var10004 = var54.length;
               int var22 = 0;
               int var57 = var10000;
               var46 = var54;
               int var34 = var10004;
               int var66;
               char[] var74;
               int var10006;
               if (var10004 <= 1) {
                  var74 = var54;
                  var66 = var10000;
                  var10006 = var22;
               } else {
                  var57 = var10000;
                  var34 = var10004;
                  if (var10004 <= var22) {
                     break label83;
                  }

                  var74 = var54;
                  var66 = var10000;
                  var10006 = var22;
               }

               while (true) {
                  var74[var10006] = (char)(var74[var10006] ^ var66 ^ switch (var22 % 7) {
                     case 0 -> 39;
                     case 1 -> 77;
                     case 2 -> 59;
                     case 3 -> 31;
                     case 4 -> 113;
                     case 5 -> 62;
                     default -> 64;
                  });
                  var22++;
                  if (var57 == 0) {
                     var10006 = var57;
                     var74 = var46;
                     var66 = var57;
                  } else {
                     if (var34 <= var22) {
                        break;
                     }

                     var74 = var46;
                     var66 = var57;
                     var10006 = var22;
                  }
               }
            }

            String var59 = new String(var46).intern();
            switch (var10002) {
               case 0:
                  var21[var19++] = var59;
                  if ((var26 += var17) >= var20) {
                     IlIllllIlIllIllllI = var21;

                     long var8 = 5303543979349579021L;
                     long[] var14 = new long[11];
                     int var11 = 0;
                     String var12 = "öÌ§ôiìOf¸@1MßÅ¶û:9üÇ\u0082c»¿\"\u0097î|÷¨Æ±\u001f\u008b\u0001sÇ\u007fcT\u000fY9·¶Þ\u0082c¸-s°nÉg\u0016VbÍ¥=\u0098W\u0018\u000bÁ+\u0095 :\u0082Ô";
                     int var13 = "öÌ§ôiìOf¸@1MßÅ¶û:9üÇ\u0082c»¿\"\u0097î|÷¨Æ±\u001f\u008b\u0001sÇ\u007fcT\u000fY9·¶Þ\u0082c¸-s°nÉg\u0016VbÍ¥=\u0098W\u0018\u000bÁ+\u0095 :\u0082Ô"
                        .length();
                     int var10 = 0;
                     label62:
                     while (true) {
                        int var36 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var36, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var28 = var14;
                        int var37 = var11++;
                        long var50 = (var15[0] & 255L) << 56
                           | (var15[1] & 255L) << 48
                           | (var15[2] & 255L) << 40
                           | (var15[3] & 255L) << 32
                           | (var15[4] & 255L) << 24
                           | (var15[5] & 255L) << 16
                           | (var15[6] & 255L) << 8
                           | var15[7] & 255L;
                        byte var60 = -1;

                        while (true) {
                           long var71 = var50 ^ var8;
                           switch (var60) {
                              case 0:
                                 var28[var37] = var71;
                                 if (var10 >= var13) {
                                    arr1 = var14;
                                    arr2 = new Integer[11];
                                    long var0 = 2193932502059898985L;
                                    long[] var6 = new long[4];
                                    int var3 = 0;
                                    String var4 = "An7A\bß!\u0018i\u0017±\u0089§\u0096°ÿ";
                                    int var5 = "An7A\bß!\u0018i\u0017±\u0089§\u0096°ÿ".length();
                                    int var2 = 0;
                                    label52:
                                    while (true) {
                                       int var39 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var39, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       long[] var29 = var6;
                                       int var40 = var3++;
                                       long var52 = (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L;
                                       byte var62 = -1;

                                       while (true) {
                                          var71 = var52 ^ var0;
                                          switch (var62) {
                                             case 0:
                                                var29[var40] = var71;
                                                if (var2 >= var5) {
                                                   IlIIllIlIIllIllIIl = var6;

                                                   break label999;
                                                }
                                                break;
                                             default:
                                                var29[var40] = var71;
                                                if (var2 < var5) {
                                                   continue label52;
                                                }

                                                var4 = "UÓ9\u001bâ\bk»~µ¼?×¿øÆ";
                                                var5 = "UÓ9\u001bâ\bk»~µ¼?×¿øÆ".length();
                                                var2 = 0;
                                          }

                                          int var41 = var2;
                                          var2 += 8;
                                          var7 = var4.substring(var41, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                          var29 = var6;
                                          var40 = var3++;
                                          var52 = (var7[0] & 255L) << 56
                                             | (var7[1] & 255L) << 48
                                             | (var7[2] & 255L) << 40
                                             | (var7[3] & 255L) << 32
                                             | (var7[4] & 255L) << 24
                                             | (var7[5] & 255L) << 16
                                             | (var7[6] & 255L) << 8
                                             | var7[7] & 255L;
                                          var62 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var28[var37] = var71;
                                 if (var10 < var13) {
                                    continue label62;
                                 }

                                 var12 = "\u0086ò!³\u0016öD\u0084y}×z_\t\u0019$";
                                 var13 = "\u0086ò!³\u0016öD\u0084y}×z_\t\u0019$".length();
                                 var10 = 0;
                           }

                           int var38 = var10;
                           var10 += 8;
                           var15 = var12.substring(var38, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var28 = var14;
                           var37 = var11++;
                           var50 = (var15[0] & 255L) << 56
                              | (var15[1] & 255L) << 48
                              | (var15[2] & 255L) << 40
                              | (var15[3] & 255L) << 32
                              | (var15[4] & 255L) << 24
                              | (var15[5] & 255L) << 16
                              | (var15[6] & 255L) << 8
                              | var15[7] & 255L;
                           var60 = 0;
                        }
                     }
                  }

                  var17 = var18.charAt(var26);
                  break;
               default:
                  var21[var19++] = var59;
                  if ((var26 += var17) < var20) {
                     var17 = var18.charAt(var26);
                     continue label88;
                  }

                  var18 = "e\u0094\u0007ð\u0015OÇ\u0090(È(\t ~N\u0094³ñ=D»";
                  var20 = "e\u0094\u0007ð\u0015OÇ\u0090(È(\t ~N\u0094³ñ=D»".length();
                  var17 = 11;
                  var26 = -1;
            }

            var10000 = 39;
            var10001 = var18.substring(++var26, var26 + var17);
            var10002 = 0;
         }
      }
         }
   }

   private static int fn4(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 4182;
      if (arr2[var3] == null) {
         arr2[var3] = (int)(arr1[var3] ^ var1);
      }

      return arr2[var3];
   }
}
