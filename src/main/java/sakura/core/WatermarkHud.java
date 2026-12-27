package sakura.core;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_640;
import net.minecraft.class_642;
import net.minecraft.class_746;
import sakura.config.ConfigHelper1;
import sakura.event.StringListSetting;
import sakura.module.Module;
import sakura.module.Streamer;
import sakura.net.SubCategory;
import sakura.screen.GuiBlurController;
import sakura.util.UtilHelper3_2;

public class WatermarkHud extends CoreHelper103 {
   private static DateTimeFormatter field1;
   private final StringListSetting field2 = this.fn1(
      new StringListSetting("Elements", List.of("User", "FPS", "Ping", "Server", "Time", "Biome", "Facing", "Memory"), "User", "FPS", "Server")
   );
   private static long longVal1;

   public WatermarkHud() {
      super("Watermark", "A bar displaying the logo, player name, frame rate and server", SubCategory.field1, 0.5F, 0.012F);
   }

   @Override
   public void fn1(class_332 var1, float var2, boolean var3) {
      class_746 var10000 = null;
      class_642 var26 = null;
      int var24 = 0;
      String var27 = null;
      Module[] _op10000 = Category.fn120();
      ArrayList var5 = new ArrayList();
      Module[] var4 = _op10000;
      boolean var21 = this.field2.fn96("User");
      if (var4 != null) {
         if (var21) {
            var5.add(new CoreRecord2(SubCategory.field3, Streamer.fn28(mcObj1.method_1548().method_1676())));
         }

         var21 = this.field2.fn96("FPS");
      }

      if (var4 != null) {
         if (var21) {
            var5.add(new CoreRecord2(SubCategory.field18, mcObj1.method_47599() + " FPS"));
         }

         var21 = this.field2.fn96("Ping");
      }

      if (var4 != null) {
         if (var21) {
            byte var6;
            label153: {
               var6 = 0;
               class_310 var22 = mcObj1;
               if (var4 != null) {
                  if (mcObj1.method_1562() == null) {
                     break label153;
                  }

                  var22 = mcObj1;
               }

               if (var4 != null) {
                  if (var22.field_1724 == null) {
                     break label153;
                  }

                  var22 = mcObj1;
               }

               label131: {
                  class_640 var7 = var22.method_1562().method_2871(mcObj1.field_1724.method_5667());
                  class_640 var23 = var7;
                  if (var4 != null) {
                     if (var7 == null) {
                        var24 = 0;
                        break label131;
                     }

                     var23 = var7;
                  }

                  var24 = var23.method_2959();
               }

               var6 = (byte)var24;
            }

            var5.add(new CoreRecord2(SubCategory.field6, var6 + " ms"));
         }

         var21 = this.field2.fn96("Server");
      }

      if (var4 != null) {
         if (var21) {
            label119: {
               label118: {
                  label155: {
                     class_310 var25 = mcObj1;
                     if (var4 != null) {
                        if (mcObj1.method_1542()) {
                           break label155;
                        }

                        var25 = mcObj1;
                     }

                     var26 = var25.method_1558();
                     if (var4 == null) {
                        break label118;
                     }

                     if (var26 != null) {
                        var26 = mcObj1.method_1558();
                        break label118;
                     }
                  }

                  var27 = "Singleplayer";
                  break label119;
               }

               var27 = var26.field_3761;
            }

            String var14 = var27;
            var5.add(new CoreRecord2(SubCategory.field4, var14));
         }

         var21 = this.field2.fn96("Time");
      }

      if (var4 != null) {
         if (var21) {
            var5.add(new CoreRecord2(SubCategory.field28, LocalTime.now().format(field1)));
         }

         var21 = this.field2.fn96("Biome");
      }

      if (var4 != null) {
         label100:
         if (var21) {
            class_310 var28 = mcObj1;
            if (var4 != null) {
               if (mcObj1.field_1687 == null) {
                  break label100;
               }

               var28 = mcObj1;
            }

            var10000 = var28.field_1724;
            if (var4 != null) {
               if (var28.field_1724 == null) {
                  break label100;
               }

               String var15 = mcObj1.field_1687
                  .method_23753(mcObj1.field_1724.method_24515())
                  .method_40230()
                  .map(var0 -> var0.method_29177().method_12832())
                  .orElse("???");
               var5.add(new CoreRecord2(SubCategory.field4, var15));
            }
         }

         var21 = this.field2.fn96("Facing");
      }

      if (var4 != null) {
         if (var21 && mcObj1.field_1724 != null) {
            var5.add(new CoreRecord2(SubCategory.field15, mcObj1.field_1724.method_5735().method_15434().toUpperCase(Locale.ROOT)));
         }

         var21 = this.field2.fn96("Memory");
      }

      if (var21) {
         Runtime var16 = Runtime.getRuntime();
         long var18 = (var16.totalMemory() - var16.freeMemory()) / 1024L / 1024L;
         var5.add(new CoreRecord2(SubCategory.field24, var18 + " MB"));
      }

      float var17 = 17.0F;
      float var19 = 0.0F;
      int var8 = GuiBlurController.fn44(0.0F);
      fn1(var1, var19, 0.0F, var17, var17);
      ConfigHelper1.fn1(var1, SubCategory.field1, var19 + 3.5F, 3.5F, 10.0F, var8);
      var19 += var17 + 3.0F;
      int var9 = 0;

      while (true) {
         if (var9 < var5.size()) {
            CoreRecord2 var10 = (CoreRecord2)var5.get(var9);
            int var11 = GuiBlurController.fn44(var9 * 0.15F);
            float var12 = ConfigHelper1.fn1(var10.str1(), 7.0F, false);
            float var13 = var12 + 23.0F;
            fn1(var1, var19, 0.0F, var13, var17);
            ConfigHelper1.fn1(var1, var10.field1(), var19 + 6.0F, 4.5F, 8.0F, UtilHelper3_2.fn3(var11, (int)longVal1));
            ConfigHelper1.fn2(var1, var10.str1(), var19 + 17.0F, var17 / 2.0F, 7.0F, -1, false);
            var19 += var13 + 3.0F;
            var9++;
            if (var4 == null) {
               break;
            }

            if (var4 != null) {
               continue;
            }
         }

         this.floatVal6 = var19 - 3.0F;
         this.floatVal7 = var17;
         break;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      long[] IlIIllIlIlIlIIlIlI = null;
      String[] IlIlIIllIIIIIIlllI = null;
      char[] var33 = null;
      String[] var15 = new String[25];
      int var13 = 0;
      String var12 = "<§\f\f }¾0J\u0001À}ìÚ\t-\bÎ\u009e¼ãi;\u0088O\u0004´§á'\t\u0096*öÑ\u0004wÅ¤u\u0004/\u000b|\u0000\u0006\u0014`\u0082\u0094cX\u0006a\u0016\u008aÁZ\u001b\u0003¡ >\u0006\u009eí·§\u0016æ\u0003Ù¸\u0081\u0004/\u001d»>\u0005\u000f\u0099i¦\u0098\u0006öÃÞàèÖ\u0006úõù½4\u0094=\u0083\u0015\u0096[ÜïÛH\u000bÐ¬WäÖ\\\u0012å\u0001¢V\t\u0097\u0081\u0099aÆg\u0019\\×þn©Í\u007f\u0004ÊE\t\u0013\u0007,Ó?¿»\u001eÛ\u0093«C0\u009e}¹,\u008e\u0001\u0083Åè\u0005¦b\\Ù>\u0004!.zX\u0004}{vð\u0004\u0082ó\u0089á\u0003\u0096yâ\u0005\rØ7\u008b¤\u0004ø\nh\u0092";
      int var14 = "<§\f\f }¾0J\u0001À}ìÚ\t-\bÎ\u009e¼ãi;\u0088O\u0004´§á'\t\u0096*öÑ\u0004wÅ¤u\u0004/\u000b|\u0000\u0006\u0014`\u0082\u0094cX\u0006a\u0016\u008aÁZ\u001b\u0003¡ >\u0006\u009eí·§\u0016æ\u0003Ù¸\u0081\u0004/\u001d»>\u0005\u000f\u0099i¦\u0098\u0006öÃÞàèÖ\u0006úõù½4\u0094=\u0083\u0015\u0096[ÜïÛH\u000bÐ¬WäÖ\\\u0012å\u0001¢V\t\u0097\u0081\u0099aÆg\u0019\\×þn©Í\u007f\u0004ÊE\t\u0013\u0007,Ó?¿»\u001eÛ\u0093«C0\u009e}¹,\u008e\u0001\u0083Åè\u0005¦b\\Ù>\u0004!.zX\u0004}{vð\u0004\u0082ó\u0089á\u0003\u0096yâ\u0005\rØ7\u008b¤\u0004ø\nh\u0092"
         .length();
      char var11 = 3;
      int var18 = -1;

      label64:
      while (true) {
         byte var10000 = 77;
         String var10001 = var12.substring(++var18, var18 + var11);
         byte var10002 = -1;

         while (true) {
            label59: {
               char[] var38 = var10001.toCharArray();
               int var10004 = var38.length;
               int var16 = 0;
               int var41 = var10000;
               var33 = var38;
               int var24 = var10004;
               int var47;
               char[] var52;
               int var10006;
               if (var10004 <= 1) {
                  var52 = var38;
                  var47 = var10000;
                  var10006 = var16;
               } else {
                  var41 = var10000;
                  var24 = var10004;
                  if (var10004 <= var16) {
                     break label59;
                  }

                  var52 = var38;
                  var47 = var10000;
                  var10006 = var16;
               }

               while (true) {
                  var52[var10006] = (char)(var52[var10006] ^ var47 ^ switch (var16 % 7) {
                     case 0 -> 120;
                     case 1 -> 73;
                     case 2 -> 6;
                     case 3 -> 113;
                     case 4 -> 118;
                     case 5 -> 35;
                     default -> 50;
                  });
                  var16++;
                  if (var41 == 0) {
                     var10006 = var41;
                     var52 = var33;
                     var47 = var41;
                  } else {
                     if (var24 <= var16) {
                        break;
                     }

                     var52 = var33;
                     var47 = var41;
                     var10006 = var16;
                  }
               }
            }

            String var43 = new String(var33).intern();
            switch (var10002) {
               case 0:
                  var15[var13++] = var43;
                  if ((var18 += var11) >= var14) {
                     IlIlIIllIIIIIIlllI = var15;
                     long var8 = 7865131110698931133L;
                     long var37 = -1276884478813973667L ^ var8;
                     byte var26 = -1;
                     longVal1 = var37;
                     long var0 = 3932032946282210882L;
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "d\u008c%Ý\u0082\u008a{ÁqÜëÚ\u0092Ì\u001e¨";
                     int var5 = "d\u008c%Ý\u0082\u008a{ÁqÜëÚ\u0092Ì\u001e¨".length();
                     int var2 = 0;
                     do {
                        int var27 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var27, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        int var28 = var3++;
                        long var51 = (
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
                        byte var44 = -1;
                        var6[var28] = var51;
                     } while (var2 < var5);

                     IlIIllIlIlIlIIlIlI = var6;
                     field1 = DateTimeFormatter.ofPattern("HH:mm");
                     break label999;
                  }

                  var11 = var12.charAt(var18);
                  break;
               default:
                  var15[var13++] = var43;
                  if ((var18 += var11) < var14) {
                     var11 = var12.charAt(var18);
                     continue label64;
                  }

                  var12 = "0gnú!A\u0003R)v";
                  var14 = "0gnú!A\u0003R)v".length();
                  var11 = 6;
                  var18 = -1;
            }

            var10000 = 100;
            var10001 = var12.substring(++var18, var18 + var11);
            var10002 = 0;
         }
      }
         }
   }
}
