package sakura.core;

import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_640;
import sakura.config.ConfigHelper1;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.net.SubCategory;
import sakura.screen.GuiBlurController;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3_2;

public class FpsGraphHud extends CoreHelper102 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Graph", "Bars", "Bars", "Line", "Area"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("History", 60.0, 20.0, 120.0, 5.0));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Sample Every", 0.1, 0.05, 0.5, 0.05, "s"));
   private final EventHelper2 field4 = this.fn1(new EventHelper2("FPS", true));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Memory", true));
   private final EventHelper2 field6 = this.fn1(new EventHelper2("Ping", true));
   private final EventHelper2 field7 = this.fn1(new EventHelper2("Min/Avg", true));
   private int[] arr1 = new int[60];
   private int intVal1;
   private int intVal2;
   private double doubleVal1;
   private static long[] arr2;
   private static Integer[] arr3;

   public FpsGraphHud() {
      super("Stats Graph", "Graphs for frame rate, memory usage and latency", SubCategory.field18, 0.0F, 0.42F);
   }

   @Override
   public String fn84() {
      return mcObj1.method_47599() + " fps";
   }

   private void fn74() {
      Module[] var10000 = Category.fn120();
      int var2 = this.field2.fn719();
      Module[] var1 = var10000;
      int[] var3 = this.arr1;
      if (var1 != null) {
         if (this.arr1.length != var2) {
            this.arr1 = new int[var2];
            this.intVal1 = this.intVal2 = 0;
         }

         var3 = this.arr1;
      }

      var3[this.intVal1] = mcObj1.method_47599();
      this.intVal1 = (this.intVal1 + 1) % var2;
      this.intVal2 = Math.min(this.intVal2 + 1, var2);
   }

   private int fn18(int var1) {
      int var2 = this.arr1.length;
      return this.arr1[(this.intVal1 - this.intVal2 + var1 + var2 * 2) % var2];
   }

   @Override
   public void fn1(class_332 var1, float var2, boolean var3) {
      Module[] var4;
      int var49;
      Module[] var10000 = Category.fn120();
      double var5 = UtilHelper1.fn19();
      var4 = var10000;
      var49 = ((var3) ? 1 : 0);
      label262:
      if (var4 != null) {
         if (!var3) {
            double var61;
            var49 = (var61 = var5 - this.doubleVal1 - this.field3.fn718()) == 0.0 ? 0 : (var61 < 0.0 ? -1 : 1);
            if (var4 == null) {
               break label262;
            }

            if (var49 >= 0) {
               this.doubleVal1 = var5;
               this.fn74();
            }
         }

         var49 = ((var3) ? 1 : 0);
      }

      label255:
      if (var4 != null) {
         if (var49 != 0) {
            var49 = this.intVal2;
            if (var4 == null) {
               break label255;
            }

            label251:
            if (this.intVal2 == 0) {
               int var7 = 0;

               while (var7 < this.arr1.length) {
                  this.arr1[var7] = 60 + (int)(Math.sin(var7 * 0.4) * 25.0);
                  var7++;
                  if (var4 == null) {
                     break label251;
                  }

                  if (var4 == null) {
                     break;
                  }
               }

               this.intVal2 = this.arr1.length;
            }
         }

         var49 = ((var3) ? 1 : 0);
      }

      if (var4 != null) {
         var49 = var49 != 0 ? 71 : mcObj1.method_47599();
      }

      int var31 = var49;
      int var8 = 9999;
      int var9 = 1;
      int var10 = 0;
      int var11 = 0;

      label236: {
         while (true) {
            if (var11 < this.intVal2) {
               int var12 = this.fn18(var11);
               var8 = Math.min(var8, var12);
               var9 = Math.max(var9, var12);
               var10 += var12;
               var11++;
               if (var4 == null) {
                  break;
               }

               if (var4 != null) {
                  continue;
               }
            }

            var49 = this.intVal2;
            if (var4 == null) {
               break label236;
            }

            if (this.intVal2 == 0) {
               var8 = 0;
               var9 = 60;
            }
            break;
         }

         var49 = this.intVal2;
      }

      if (var4 != null) {
         var49 = var49 > 0 ? var10 / this.intVal2 : 0;
      }

      var11 = var49;
      float var33 = Math.max(60.0F, var9 * 1.1F);
      int var13 = GuiBlurController.fn44(0.0F);
      float var14 = 148.0F;
      var49 = fn5(5237, 1418908296769918922L);
      int var10001 = ((this.field4.fn705()) ? 1 : 0);
      if (var4 != null) {
         var10001 = var10001 != 0 ? 34 : 0;
      }

      var49 += var10001;
      var10001 = ((this.field5.fn705()) ? 1 : 0);
      if (var4 != null) {
         var10001 = var10001 != 0 ? 10 : 0;
      }

      var49 += var10001;
      var10001 = ((this.field6.fn705()) ? 1 : 0);
      if (var4 != null) {
         var10001 = var10001 != 0 ? 13 : 0;
      }

      float var15 = var49 + var10001;
      fn1(var1, 0.0F, 0.0F, var14, var15);
      ConfigHelper1.fn1(var1, 5.0F, 4.0F, 12.0F, 12.0F, 3.5F, UtilHelper3_2.fn3(var13, 48));
      ConfigHelper1.fn1(var1, SubCategory.field18, 7.5F, 6.5F, 7.0F, var13);
      ConfigHelper1.fn2(var1, "Performance", 21.0F, 10.0F, 7.0F, -1, true);
      ConfigHelper1.fn4(var1, var31 + " fps", var14 - 7.0F, 10.0F, 7.5F, fn21(var31), true);
      float var16 = 20.0F;
      var49 = ((this.field4.fn705()) ? 1 : 0);
      if (var4 != null) {
         if (var49 != 0) {
            float var17 = 6.0F;
            float var18 = var14 - 12.0F;
            float var19 = var16;
            float var20 = 26.0F;
            ConfigHelper1.fn1(var1, var17, var16, var18, var20, 3.0F, 805306368);
            int[] var21 = new int[]{30, 60};
            int var22 = var21.length;
            int var23 = 0;

            while (true) {
               if (var23 < var22) {
                  int var24 = var21[var23];
                  if (var4 != null) {
                     float var62;
                     var49 = (var62 = var24 - var33) == 0.0F ? 0 : (var62 < 0.0F ? -1 : 1);
                     if (var4 == null) {
                        break;
                     }

                     if (var49 < 0) {
                        float var25 = var19 + var20 - var20 * var24 / var33;
                        ConfigHelper1.fn1(var1, var17, var25, var18, 0.5F, 0.0F, 419430399);
                     }

                     var23++;
                  }

                  if (var4 != null) {
                     continue;
                  }
               }

               var49 = this.intVal2;
               break;
            }

            int var38 = var49;
            var49 = var38;
            label204:
            if (var4 != null) {
               if (var38 > 1) {
                  float var39 = var18 / (var38 - 1);
                  var23 = 0;

                  while (var23 < var38) {
                     int var43 = this.fn18(var23);
                     float var45 = var20 * Math.min(1.0F, var43 / var33);
                     float var26 = var17 + var23 * var39;
                     int var27 = fn21(var43);
                     String var28 = this.field1.fn724();
                     byte var29 = -1;
                     var49 = var28.hashCode();
                     if (var4 == null) {
                        break label204;
                     }

                     label197:
                     if (var4 != null) {
                        switch (var49) {
                           case 2368532:
                              var49 = ((var28.equals("Line")) ? 1 : 0);
                              if (var4 == null) {
                                 break label197;
                              }

                              if (var49 == 0) {
                                 break;
                              }

                              var29 = 0;
                              if (var4 != null) {
                                 break;
                              }
                           case 2049197:
                              var49 = ((var28.equals("Area")) ? 1 : 0);
                              if (var4 == null) {
                                 break label197;
                              }

                              if (var49 != 0) {
                                 var29 = 1;
                              }
                        }

                        var49 = var29;
                     }

                     label183: {
                        label182: {
                           label272: {
                              if (var4 != null) {
                                 switch (var49) {
                                    case 0:
                                       var49 = var23;
                                       break;
                                    case 1:
                                       break label272;
                                    default:
                                       break label182;
                                 }
                              }

                              if (var49 <= 0) {
                                 break label183;
                              }

                              float var30 = var20 * Math.min(1.0F, this.fn18(var23 - 1) / var33);
                              this.fn1(var1, var17 + (var23 - 1) * var39, var19 + var20 - var30, var26, var19 + var20 - var45, var27);
                              if (var4 != null) {
                                 break label183;
                              }
                           }

                           ConfigHelper1.fn2(
                              var1,
                              var26 - var39 / 2.0F,
                              var19 + var20 - var45,
                              Math.max(0.6F, var39),
                              var45,
                              0.0F,
                              UtilHelper3_2.fn2(var27, 0.6F),
                              UtilHelper3_2.fn2(var27, 0.05F)
                           );
                           if (var4 != null) {
                              break label183;
                           }
                        }

                        ConfigHelper1.fn1(
                           var1, var26 - var39 / 2.6F, var19 + var20 - var45, Math.max(0.8F, var39 * 0.7F), var45, 0.4F, UtilHelper3_2.fn2(var27, 0.9F)
                        );
                     }

                     var23++;
                     if (var4 == null) {
                        break;
                     }
                  }
               }

               var49 = ((this.field7.fn705()) ? 1 : 0);
            }

            if (var49 != 0) {
               var10001 = var8;
               if (var4 != null) {
                  var10001 = var8 == 9999 ? 0 : var8;
               }

               ConfigHelper1.fn1(var1, "min " + var10001, var17 + 1.0F, var19 + 1.0F, 4.8F, -9803150, false);
               ConfigHelper1.fn4(var1, "avg " + var11, var17 + var18 - 1.0F, var19 + 3.5F, 4.8F, -9803150, false);
            }

            var16 += var20 + 4.0F;
         }

         var49 = ((this.field5.fn705()) ? 1 : 0);
      }

      if (var4 != null) {
         if (var49 != 0) {
            long var36;
            long var37;
            float var40;
            float var42;
            float var44;
            float var46;
            float var47;
            label154: {
               Runtime var34 = Runtime.getRuntime();
               var36 = (var34.totalMemory() - var34.freeMemory()) / 1048576L;
               var37 = var34.maxMemory() / 1048576L;
               var40 = var37 > 0L ? Math.min(1.0F, (float)var36 / (float)var37) : 0.0F;
               ConfigHelper1.fn2(var1, "RAM", 6.0F, var16 + 4.0F, 5.4F, -5855570, false);
               var42 = 26.0F;
               var44 = var14 - 26.0F - 44.0F;
               var46 = var16 + 1.5F;
               var47 = 4.5F;
               ConfigHelper1.fn1(var1, var42, var46, var44, var47, var47 / 2.0F, -14540249);
               float var63;
               var49 = (var63 = var40 - 0.85F) == 0.0F ? 0 : (var63 < 0.0F ? -1 : 1);
               if (var4 != null) {
                  if (var49 > 0) {
                     var49 = -42406;
                     break label154;
                  }

                  float var64;
                  var49 = (var64 = var40 - 0.6F) == 0.0F ? 0 : (var64 < 0.0F ? -1 : 1);
               }

               if (var4 != null) {
                  var49 = var49 > 0 ? -8090 : -8519768;
               }
            }

            int var48 = var49;
            ConfigHelper1.fn1(var1, var42, var46, Math.max(var47, var44 * var40), var47, var47 / 2.0F, var48);
            ConfigHelper1.fn4(var1, var36 + " / " + var37 + "M", var14 - 7.0F, var16 + 4.0F, 5.0F, -9803150, false);
            var16 += 10.0F;
         }

         this.floatVal6 = var14;
         this.floatVal7 = var15;
         var49 = ((this.field6.fn705()) ? 1 : 0);
      }

      if (var4 != null) {
         if (var49 == 0) {
            return;
         }

         var49 = this.fn118();
      }

      int var35 = var49;
      if (var35 >= 0) {
         ConfigHelper1.fn4(var1, "Ping   " + var35 + " ms", var14 - 7.0F, var16 + 5.0F, 7.5F, fn21(var31), false);
      }
   }

   private int fn118() {
      Module[] var1 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var1 != null) {
         if (mcObj1.method_1562() == null) {
            return -1;
         }

         var10000 = mcObj1;
      }

      if (var1 != null) {
         if (var10000.field_1724 == null) {
            return -1;
         }

         var10000 = mcObj1;
      }

      class_640 var2 = var10000.method_1562().method_2871(mcObj1.field_1724.method_5667());
      class_640 var3 = var2;
      if (var1 != null) {
         if (var2 == null) {
            return -1;
         }

         var3 = var2;
      }

      return var3.method_2959();
   }

   private static int fn21(int var0) {
      Module[] var1 = Category.fn120();
      int var10000 = var0;
      byte var10001 = 55;
      if (var1 != null) {
         if (var0 >= 55) {
            return -8519768;
         }

         var10000 = var0;
         if (var1 == null) {
            return var0;
         }

         var10001 = 30;
      }

      return var10000 >= var10001 ? -8090 : -42406;
   }

   private void fn1(class_332 var1, float var2, float var3, float var4, float var5, int var6) {
      Module[] var10000 = Category.fn120();
      byte var8 = 6;
      int var9 = 0;
      Module[] var7 = var10000;

      while (var9 <= var8) {
         float var10 = (float)var9 / var8;
         ConfigHelper1.fn3(var1, var2 + (var4 - var2) * var10, var3 + (var5 - var3) * var10, 0.8F, var6);
         var9++;
         if (var7 == null) {
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      long[] IlIIllIlllIIllIIlI = null;
      String[] IlIlIIllIIIIIIlllI = null;
      char[] var43 = null;
      String[] var21 = new String[24];
      int var19 = 0;
      String var18 = "µ\u00ad\"k/eN\u008ee\u000by¹:usìË\u0013/]Ä§ÃNè|¥o\u009cLÁ÷\u0017k÷¢I\u0011\u008b\u0097´S0£z(\u0097þÓ§0Ñ\u0004¸\u009d\u0083m\u0004\u001d{áë\u0006\u001bÿ\u0006¹\u008d\u0014\u0004ØJÝ1\f\u008d¯\t(rÆ\u0012:\u0019#\t+\u0005\u008ebóà¤\u0004\u0016)\u001aæ\u0004RÐò#\u0004\u008bh6Ì\u0003´\\~\u0003R4ó\u000b\rò\u00150c\u0004«¸²·\u0093\u0004ÌJyô\u000b\u00161\u0006il-ÿ\u0096X\u0010-\u0007_)3æ\u001a¯Ú\u0007E\rÎ*Ä!\u000b\u0003\u0017eÓ\u0003ªÕî\u0004\u0097\u0087\u0012M\u0004ò\u0090\u0019Ó";
      int var20 = "µ\u00ad\"k/eN\u008ee\u000by¹:usìË\u0013/]Ä§ÃNè|¥o\u009cLÁ÷\u0017k÷¢I\u0011\u008b\u0097´S0£z(\u0097þÓ§0Ñ\u0004¸\u009d\u0083m\u0004\u001d{áë\u0006\u001bÿ\u0006¹\u008d\u0014\u0004ØJÝ1\f\u008d¯\t(rÆ\u0012:\u0019#\t+\u0005\u008ebóà¤\u0004\u0016)\u001aæ\u0004RÐò#\u0004\u008bh6Ì\u0003´\\~\u0003R4ó\u000b\rò\u00150c\u0004«¸²·\u0093\u0004ÌJyô\u000b\u00161\u0006il-ÿ\u0096X\u0010-\u0007_)3æ\u001a¯Ú\u0007E\rÎ*Ä!\u000b\u0003\u0017eÓ\u0003ªÕî\u0004\u0097\u0087\u0012M\u0004ò\u0090\u0019Ó"
         .length();
      char var17 = 4;
      int var25 = -1;

      label79:
      while (true) {
         byte var10000 = 6;
         String var10001 = var18.substring(++var25, var25 + var17);
         byte var10002 = -1;

         while (true) {
            label74: {
               char[] var49 = var10001.toCharArray();
               int var10004 = var49.length;
               int var22 = 0;
               int var52 = var10000;
               var43 = var49;
               int var32 = var10004;
               int var60;
               char[] var67;
               int var10006;
               if (var10004 <= 1) {
                  var67 = var49;
                  var60 = var10000;
                  var10006 = var22;
               } else {
                  var52 = var10000;
                  var32 = var10004;
                  if (var10004 <= var22) {
                     break label74;
                  }

                  var67 = var49;
                  var60 = var10000;
                  var10006 = var22;
               }

               while (true) {
                  var67[var10006] = (char)(var67[var10006] ^ var60 ^ switch (var22 % 7) {
                     case 0 -> 67;
                     case 1 -> 97;
                     case 2 -> 66;
                     case 3 -> 10;
                     case 4 -> 113;
                     case 5 -> 95;
                     default -> 117;
                  });
                  var22++;
                  if (var52 == 0) {
                     var10006 = var52;
                     var67 = var43;
                     var60 = var52;
                  } else {
                     if (var32 <= var22) {
                        break;
                     }

                     var67 = var43;
                     var60 = var52;
                     var10006 = var22;
                  }
               }
            }

            String var54 = new String(var43).intern();
            switch (var10002) {
               case 0:
                  var21[var19++] = var54;
                  if ((var25 += var17) >= var20) {
                     IlIlIIllIIIIIIlllI = var21;
                     long var8 = 5642339307036389364L;
                     long[] var14 = new long[26];
                     int var11 = 0;
                     String var12 = "^FyÛ\rh\u009b\u008aL«\u001c\u0015üf½\u000f{ Õ¨ ©ø6H\u001c\u0085ÆJØ©+=ò\u008fÎ¢\u0093\u0015ÖÌM©Ý;\u0012å³s>\u0090©Õ\u0091 ¬x\u000b¾\u000føä¡\u0088(\bÌ\u0014\u009ctwYý\u0088T\u001c~HÜ\u008c\u0096%\u0010í½«ÍHJ{ú¿r\u000fYÁ\u008e\u0017Y¸$§\u0019p® \u001b¾£\u0016½:\u0010!þõG\u0086±\tÌ¯LFÙZ(Á·üü¨\u0081ÿKÔÛ\u0087\u0011Cä<nø<\u0093êT+\u0013\u009a-\u001aÝi\u001bÃ,¡CÊ:\u0015\u0087\u009b\u0091ß¬J±9;\b9\f`éoMCý\u00869h\u008a\u0014ègùv\u000b\u0006";
                     int var13 = "^FyÛ\rh\u009b\u008aL«\u001c\u0015üf½\u000f{ Õ¨ ©ø6H\u001c\u0085ÆJØ©+=ò\u008fÎ¢\u0093\u0015ÖÌM©Ý;\u0012å³s>\u0090©Õ\u0091 ¬x\u000b¾\u000føä¡\u0088(\bÌ\u0014\u009ctwYý\u0088T\u001c~HÜ\u008c\u0096%\u0010í½«ÍHJ{ú¿r\u000fYÁ\u008e\u0017Y¸$§\u0019p® \u001b¾£\u0016½:\u0010!þõG\u0086±\tÌ¯LFÙZ(Á·üü¨\u0081ÿKÔÛ\u0087\u0011Cä<nø<\u0093êT+\u0013\u009a-\u001aÝi\u001bÃ,¡CÊ:\u0015\u0087\u009b\u0091ß¬J±9;\b9\f`éoMCý\u00869h\u008a\u0014ègùv\u000b\u0006"
                        .length();
                     int var10 = 0;
                     label53:
                     while (true) {
                        int var34 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var34, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var27 = var14;
                        int var35 = var11++;
                        long var47 = (var15[0] & 255L) << 56
                           | (var15[1] & 255L) << 48
                           | (var15[2] & 255L) << 40
                           | (var15[3] & 255L) << 32
                           | (var15[4] & 255L) << 24
                           | (var15[5] & 255L) << 16
                           | (var15[6] & 255L) << 8
                           | var15[7] & 255L;
                        byte var55 = -1;

                        while (true) {
                           long var65 = var47 ^ var8;
                           switch (var55) {
                              case 0:
                                 var27[var35] = var65;
                                 if (var10 >= var13) {
                                    arr2 = var14;
                                    arr3 = new Integer[26];
                                    long var0 = 1679484675996321332L;
                                    long[] var6 = new long[2];
                                    int var3 = 0;
                                    String var4 = "\u0007&+¹ô\u001e7è's1#¨÷JÌ";
                                    int var5 = "\u0007&+¹ô\u001e7è's1#¨÷JÌ".length();
                                    int var2 = 0;
                                    do {
                                       int var37 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var37, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       int var38 = var3++;
                                       var65 = (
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
                                       byte var57 = -1;
                                       var6[var38] = var65;
                                    } while (var2 < var5);

                                    IlIIllIlllIIllIIlI = var6;
                                    break label999;
                                 }
                                 break;
                              default:
                                 var27[var35] = var65;
                                 if (var10 < var13) {
                                    continue label53;
                                 }

                                 var12 = "öÈø\u001f\u0014 \u008b\u001f\u0085øD\u0086\u0097óø*";
                                 var13 = "öÈø\u001f\u0014 \u008b\u001f\u0085øD\u0086\u0097óø*".length();
                                 var10 = 0;
                           }

                           int var36 = var10;
                           var10 += 8;
                           var15 = var12.substring(var36, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var27 = var14;
                           var35 = var11++;
                           var47 = (var15[0] & 255L) << 56
                              | (var15[1] & 255L) << 48
                              | (var15[2] & 255L) << 40
                              | (var15[3] & 255L) << 32
                              | (var15[4] & 255L) << 24
                              | (var15[5] & 255L) << 16
                              | (var15[6] & 255L) << 8
                              | var15[7] & 255L;
                           var55 = 0;
                        }
                     }
                  }

                  var17 = var18.charAt(var25);
                  break;
               default:
                  var21[var19++] = var54;
                  if ((var25 += var17) < var20) {
                     var17 = var18.charAt(var25);
                     continue label79;
                  }

                  var18 = "í\u001d\u0011\u008e\u0007\u0018\u0003É¤ Ðf";
                  var20 = "í\u001d\u0011\u008e\u0007\u0018\u0003É¤ Ðf".length();
                  var17 = 4;
                  var25 = -1;
            }

            var10000 = 125;
            var10001 = var18.substring(++var25, var25 + var17);
            var10002 = 0;
         }
      }
         }
   }

   private static int fn5(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 17318;
      if (arr3[var3] == null) {
         arr3[var3] = (int)(arr2[var3] ^ var1);
      }

      return arr3[var3];
   }
}
