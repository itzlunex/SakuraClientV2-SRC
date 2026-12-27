package sakura.core;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_332;
import sakura.config.ConfigHelper1;
import sakura.event.EventHelper3;
import sakura.event.StringListSetting;
import sakura.module.Module;
import sakura.net.SubCategory;
import sakura.util.UtilHelper2;

public class ClockHud extends CoreHelper10 {
   private static DateTimeFormatter field1;
   private static DateTimeFormatter field2;
   private final StringListSetting field3 = this.fn1(new StringListSetting("Elements", List.of("Time", "Date", "Session", "FPS"), "Time", "Session"));
   private final EventHelper3 field4 = this.fn1(new EventHelper3("Format", "24h", "24h", "12h"));
   private static final long longVal1;

   public ClockHud() {
      super("Clock", "Time, date, session duration and frame rate", SubCategory.field18, 0.0F, 0.012F);
   }

   @Override
   public void fn1(class_332 var1, float var2, boolean var3) {
      float var18 = 0.0F;
      Module[] var10000 = Category.fn120();
      ArrayList var5 = new ArrayList();
      Module[] var4 = var10000;
      boolean var17 = this.field3.fn96("Time");
      if (var4 != null) {
         if (var17) {
            String var6 = this.field4.fn98("12h") ? LocalTime.now().format(field2) : LocalTime.now().format(field1);
            var5.add(new String[]{"Time", var6});
         }

         var17 = this.field3.fn96("Date");
      }

      if (var4 != null) {
         if (var17) {
            var5.add(new String[]{"Date", LocalDate.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))});
         }

         var17 = this.field3.fn96("Session");
      }

      if (var4 != null) {
         if (var17) {
            long var12 = UtilHelper2.fn25() / 1000L;
            String var8 = var12 >= 3600L
               ? String.format(Locale.ROOT, "%d:%02d:%02d", var12 / 3600L, var12 / 60L % 60L, var12 % 60L)
               : String.format(Locale.ROOT, "%02d:%02d", var12 / 60L, var12 % 60L);
            var5.add(new String[]{"Session", var8});
         }

         var17 = this.field3.fn96("FPS");
      }

      if (var4 != null) {
         if (var17) {
            var5.add(new String[]{"FPS", String.valueOf(mcObj1.method_47599())});
         }

         var17 = var5.isEmpty();
      }

      if (var4 != null && var17) {
         var5.add(new String[]{"Time", "--:--:--"});
      }

      float var13 = 110.0F;
      Iterator var7 = var5.iterator();

      while (true) {
         if (var7.hasNext()) {
            String[] var15 = (String[])var7.next();
            var18 = Math.max(var13, ConfigHelper1.fn1(var15[0], 6.5F, true) + ConfigHelper1.fn1(var15[1], 6.5F, false) + 22.0F);
            if (var4 == null) {
               break;
            }

            var13 = var18;
            if (var4 != null) {
               continue;
            }
         }

         var18 = 11.0F;
         break;
      }

      float var14 = var18;
      float var16 = var5.size() * var14 + 6.0F;
      fn1(var1, 0.0F, 0.0F, var13, var16);
      float var9 = 3.0F;
      Iterator var10 = var5.iterator();

      while (true) {
         if (var10.hasNext()) {
            String[] var11 = (String[])var10.next();
            ConfigHelper1.fn2(var1, var11[0], 7.0F, var9 + var14 / 2.0F, 6.5F, (int)longVal1, true);
            ConfigHelper1.fn4(var1, var11[1], var13 - 7.0F, var9 + var14 / 2.0F, 6.5F, -1, false);
            var9 += var14;
            if (var4 == null) {
               break;
            }

            if (var4 != null) {
               continue;
            }
         }

         this.floatVal6 = var13;
         this.floatVal7 = var16;
         break;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      long[] IlIIllIlIlIlIIlIlI = null;
      String[] IlIlIIllIIIIIIlllI = null;
      char[] var36 = null;
      String[] var15 = new String[22];
      int var13 = 0;
      String var12 = "\u008d\u008b\u008e¡Ä\b\u0081aM\u0088\u008e\u0001Þµ\u0090íê>\u008e°Âb#zÝ\u0092û¬ø¶Ù\u000eA\u009aª½å\u0013\u00ad %\u0098©\u0004\u008cA¥ñ\u0003I\u0086¹\u0004g\u0081Øé\n½ªý\u0001à?UPd©\u0005!\rìÒ\u008d\t~8ð¤©\u008c¬\u0007&\u0004\u0018ù<ï\u0003^F8\u0004!É\u001bé\bgKè\u0014Hù`Ê\u0003ß@ª\b.|2R¯e\u0092\u0087\u0003Û»\u0088\nÜwH\u0017àÍ{\u0092³¢\u0007\u0091hôF\u0013o\u009c\u0006·Î\u0086Çt\u0099\u0007ßÿ=´*1»\u0003Ò?Ê\u0003HWX";
      int var14 = "\u008d\u008b\u008e¡Ä\b\u0081aM\u0088\u008e\u0001Þµ\u0090íê>\u008e°Âb#zÝ\u0092û¬ø¶Ù\u000eA\u009aª½å\u0013\u00ad %\u0098©\u0004\u008cA¥ñ\u0003I\u0086¹\u0004g\u0081Øé\n½ªý\u0001à?UPd©\u0005!\rìÒ\u008d\t~8ð¤©\u008c¬\u0007&\u0004\u0018ù<ï\u0003^F8\u0004!É\u001bé\bgKè\u0014Hù`Ê\u0003ß@ª\b.|2R¯e\u0092\u0087\u0003Û»\u0088\nÜwH\u0017àÍ{\u0092³¢\u0007\u0091hôF\u0013o\u009c\u0006·Î\u0086Çt\u0099\u0007ßÿ=´*1»\u0003Ò?Ê\u0003HWX"
         .length();
      char var11 = '+';
      int var19 = -1;

      label73:
      while (true) {
         byte var10000 = 50;
         String var10001 = var12.substring(++var19, var19 + var11);
         byte var10002 = -1;

         while (true) {
            label68: {
               char[] var43 = var10001.toCharArray();
               int var10004 = var43.length;
               int var16 = 0;
               int var46 = var10000;
               var36 = var43;
               int var26 = var10004;
               int var53;
               char[] var59;
               int var10006;
               if (var10004 <= 1) {
                  var59 = var43;
                  var53 = var10000;
                  var10006 = var16;
               } else {
                  var46 = var10000;
                  var26 = var10004;
                  if (var10004 <= var16) {
                     break label68;
                  }

                  var59 = var43;
                  var53 = var10000;
                  var10006 = var16;
               }

               while (true) {
                  var59[var10006] = (char)(var59[var10006] ^ var53 ^ switch (var16 % 7) {
                     case 0 -> 125;
                     case 1 -> 28;
                     case 2 -> 87;
                     case 3 -> 6;
                     case 4 -> 103;
                     case 5 -> 97;
                     default -> 76;
                  });
                  var16++;
                  if (var46 == 0) {
                     var10006 = var46;
                     var59 = var36;
                     var53 = var46;
                  } else {
                     if (var26 <= var16) {
                        break;
                     }

                     var59 = var36;
                     var53 = var46;
                     var10006 = var16;
                  }
               }
            }

            String var48 = new String(var36).intern();
            switch (var10002) {
               case 0:
                  var15[var13++] = var48;
                  if ((var19 += var11) >= var14) {
                     IlIlIIllIIIIIIlllI = var15;
                     long var8 = 8430418534774585902L;
                     long var40 = 7842188470649691264L ^ var8;
                     byte var28 = -1;
                     longVal1 = var40;
                     long var0 = 403100421691688052L;
                     long[] var6 = new long[5];
                     int var3 = 0;
                     String var4 = "X¢\u0086ï\u0092t\u0010\u00ad\u0012_~\u0095\u0005v\u008dZLÕ\u0099O\u0014¢Í\u0080";
                     int var5 = "X¢\u0086ï\u0092t\u0010\u00ad\u0012_~\u0095\u0005v\u008dZLÕ\u0099O\u0014¢Í\u0080".length();
                     int var2 = 0;
                     label47:
                     while (true) {
                        int var29 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var29, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var21 = var6;
                        int var30 = var3++;
                        long var41 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var49 = -1;

                        while (true) {
                           long var58 = var41 ^ var0;
                           switch (var49) {
                              case 0:
                                 var21[var30] = var58;
                                 if (var2 >= var5) {
                                    IlIIllIlIlIlIIlIlI = var6;
                                    field1 = DateTimeFormatter.ofPattern("HH:mm:ss");
                                    field2 = DateTimeFormatter.ofPattern("hh:mm:ss a", Locale.ROOT);
                                    break label73;
                                 }
                                 break;
                              default:
                                 var21[var30] = var58;
                                 if (var2 < var5) {
                                    continue label47;
                                 }

                                 var4 = "\u0004Q\u009b_úWð§$³Öe\u001a±\fá";
                                 var5 = "\u0004Q\u009b_úWð§$³Öe\u001a±\fá".length();
                                 var2 = 0;
                           }

                           int var31 = var2;
                           var2 += 8;
                           var7 = var4.substring(var31, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var21 = var6;
                           var30 = var3++;
                           var41 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var49 = 0;
                        }
                     }
                  }

                  var11 = var12.charAt(var19);
                  break;
               default:
                  var15[var13++] = var48;
                  if ((var19 += var11) < var14) {
                     var11 = var12.charAt(var19);
                     continue label73;
                  }

                  var12 = "5\\÷Ñ,:eJæîø\u0010\bÈùA\rç ë\u0007";
                  var14 = "5\\÷Ñ,:eJæîø\u0010\bÈùA\rç ë\u0007".length();
                  var11 = '\f';
                  var19 = -1;
            }

            var10000 = 16;
            var10001 = var12.substring(++var19, var19 + var11);
            var10002 = 0;
         }
      }
   }
}
