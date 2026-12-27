package sakura.world;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import sakura.module.Module;

public final class WorldHelper2 {
   public static Map<String, String> map1;
   private static Set<String> set1;

   private WorldHelper2() {
   }

   public static String[] fn1(String[] var0) {
      ArrayList<String> var5 = null;
      String[] _op10000 = WorldHelper1.fn70();
      ArrayList<String> var2 = new ArrayList<>(Arrays.asList(var0));
      String[] var1 = _op10000;
      Iterator var3 = map1.values().iterator();

      while (true) {
         if (var3.hasNext()) {
            String var4 = (String)var3.next();
            var5 = var2;
            if (var1 != null) {
               break;
            }

            if (var1 == null && !var2.contains(var4)) {
               var2.add(var4);
            }

            if (var1 == null) {
               continue;
            }
         }

         var5 = var2;
         break;
      }

      String[] var10000 = var5.toArray(new String[0]);
      if (Module.fn277() == null) {
         WorldHelper1.fn2(new String[5]);
      }

      return var10000;
   }

   public static boolean fn16(String var0) {
      String[] var1 = WorldHelper1.fn70();
      if (var0 != null) {
         boolean var10000 = set1.contains(var0);
         if (var1 != null) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      char[] var35 = null;
      String[] var8 = new String[48];
      int var12 = 0;
      String var11 = "1e\u0011q8BX!u\u0018c1F\u0007\n4b\u001aw)q\u001c\u0011u\f\t2e\u001b\u007f2P\u001c\u0017u\u000b4b\u001aw)\u0007#\u001ar\u001ae\u0013!e\u001d\u007f6`\u0019\u001ad\u001c~pu\u0010\u0014e\u0013w/\u000f>\u007f\u0011y)H\u001b^B\u001aq(K\u0014\u0001\u0017&~\u0016p/F\u001e\u0007e\r[<@\u0000\u001dd\u0016wpe\u001a\u001c{\u00061e\u0011q8B\u0007?\u007f\u001de)B\u0007\f?e\u001c}4B\u0006\u000708c$\u00075b\u001e})R\u0007\u0014 u\u001bq*N\u0016\u00180>`8\u00071\u001ac\u000fz<^\u001a u\u001bq*N\u0016\u0018Q\ts\u0019N\u0006\u0003|\u001eopu\u0010\u0014e\u0013w/\u00142r\r\u007f1a\u0014\u0007v\u001eu8\n'\u0016w\nz<U\t!\u007f\u001c}}t\u0014\u001fd\f2r\r\u007f1a\u0014\u0007v\u001eu8\b!\u007f\u001c}\u000eF\u0019\u0007\u00124b\u001aw)q\u001c\u0011u\f;\u000fB\u0012\u0006|\u001ed\u0007>\u007f\u0011y)H\u001b\u0017#u\r{<I\u0010\u001dd2w/L\u0010\u0001=-s:R\u0019\u0012b\u00061e\u0011q8B\b#q\u001c\u007f;N\u0016\u001c\u000f?\u007f\u001de)B\u0007^B\u001aq(K\u0014\u0001\u0010#u\r{<I\u0010\u001dd_[<U\u001e\u0016b\t=u\u0010x\u0011N\u001b\u0016c\u000e#b\u001ae.\u0007&\u0007q\rb}\u0015%\u0010!\u007f\u001c}\u000eF\u0019\u0007=-s:R\u0019\u0012b\u00112e\u001b\u007f2P\u001c\u0017uRD8@\u0000\u001fq\r\u000b?e\u001c}4B\u0006\u0007W\no\u0013?e\u001c}4B\u0006\u0007W\nopu\u0010\u0014e\u0013w/\u00110b\u001as-T\u0001\u0016bRD8@\u0000\u001fq\r\u00064|\u0016b>O\u0010#q\u001c\u007f;N\u0016\u001c=-s:R\u0019\u0012b\t0b\u001as-T\u0001\u0016b\r `\u001au4F\u0019SU\u0013\u007f)B\t2e\u001b\u007f2P\u001c\u0017u\t0b\u001as-T\u0001\u0016b\u0012&~\u0016p/F\u001e\u0007e\r[<@\u0000\u001dd\u0016w\u0014 `\u001au4F\u00196|\u0016b8\n'\u0016w\nz<U\u0014#b\u001ae.t\u0001\u0012b\u000b$\r\n'\u0016w\nz<U\f!e\u001d\u007f6\u00072\u001fy\u000bu5\u000f#u\r{<I\u0010\u001dd2w/L\u0010\u0001\n#y\u0007s1u\u0010\u0007b\u0010\u0007?\u007f\u001de)B\u0007\b#q\u001c\u007f;N\u0016\u001c\n'i\u000fs*U\u001c\u0007u\r";
      int var13 = "1e\u0011q8BX!u\u0018c1F\u0007\n4b\u001aw)q\u001c\u0011u\f\t2e\u001b\u007f2P\u001c\u0017u\u000b4b\u001aw)\u0007#\u001ar\u001ae\u0013!e\u001d\u007f6`\u0019\u001ad\u001c~pu\u0010\u0014e\u0013w/\u000f>\u007f\u0011y)H\u001b^B\u001aq(K\u0014\u0001\u0017&~\u0016p/F\u001e\u0007e\r[<@\u0000\u001dd\u0016wpe\u001a\u001c{\u00061e\u0011q8B\u0007?\u007f\u001de)B\u0007\f?e\u001c}4B\u0006\u000708c$\u00075b\u001e})R\u0007\u0014 u\u001bq*N\u0016\u00180>`8\u00071\u001ac\u000fz<^\u001a u\u001bq*N\u0016\u0018Q\ts\u0019N\u0006\u0003|\u001eopu\u0010\u0014e\u0013w/\u00142r\r\u007f1a\u0014\u0007v\u001eu8\n'\u0016w\nz<U\t!\u007f\u001c}}t\u0014\u001fd\f2r\r\u007f1a\u0014\u0007v\u001eu8\b!\u007f\u001c}\u000eF\u0019\u0007\u00124b\u001aw)q\u001c\u0011u\f;\u000fB\u0012\u0006|\u001ed\u0007>\u007f\u0011y)H\u001b\u0017#u\r{<I\u0010\u001dd2w/L\u0010\u0001=-s:R\u0019\u0012b\u00061e\u0011q8B\b#q\u001c\u007f;N\u0016\u001c\u000f?\u007f\u001de)B\u0007^B\u001aq(K\u0014\u0001\u0010#u\r{<I\u0010\u001dd_[<U\u001e\u0016b\t=u\u0010x\u0011N\u001b\u0016c\u000e#b\u001ae.\u0007&\u0007q\rb}\u0015%\u0010!\u007f\u001c}\u000eF\u0019\u0007=-s:R\u0019\u0012b\u00112e\u001b\u007f2P\u001c\u0017uRD8@\u0000\u001fq\r\u000b?e\u001c}4B\u0006\u0007W\no\u0013?e\u001c}4B\u0006\u0007W\nopu\u0010\u0014e\u0013w/\u00110b\u001as-T\u0001\u0016bRD8@\u0000\u001fq\r\u00064|\u0016b>O\u0010#q\u001c\u007f;N\u0016\u001c=-s:R\u0019\u0012b\t0b\u001as-T\u0001\u0016b\r `\u001au4F\u0019SU\u0013\u007f)B\t2e\u001b\u007f2P\u001c\u0017u\t0b\u001as-T\u0001\u0016b\u0012&~\u0016p/F\u001e\u0007e\r[<@\u0000\u001dd\u0016w\u0014 `\u001au4F\u00196|\u0016b8\n'\u0016w\nz<U\u0014#b\u001ae.t\u0001\u0012b\u000b$\r\n'\u0016w\nz<U\f!e\u001d\u007f6\u00072\u001fy\u000bu5\u000f#u\r{<I\u0010\u001dd2w/L\u0010\u0001\n#y\u0007s1u\u0010\u0007b\u0010\u0007?\u007f\u001de)B\u0007\b#q\u001c\u007f;N\u0016\u001c\n'i\u000fs*U\u001c\u0007u\r"
         .length();
      char var10 = 14;
      int var18 = -1;

      label71:
      while (true) {
         byte var10000 = 13;
         String var10001 = var11.substring(++var18, var18 + var10);
         byte var10002 = -1;

         while (true) {
            label66: {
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
                     break label66;
                  }

                  var57 = var41;
                  var51 = var10000;
                  var10006 = var14;
               }

               while (true) {
                  var57[var10006] = (char)(var57[var10006] ^ var51 ^ switch (var14 % 7) {
                     case 0 -> 126;
                     case 1 -> 29;
                     case 2 -> 114;
                     case 3 -> 27;
                     case 4 -> 80;
                     case 5 -> 42;
                     default -> 120;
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
                  var8[var12++] = var46;
                  if ((var18 += var10) >= var13) {
                     long var1 = 7011566141616653228L;
                     long[] var0 = new long[11];
                     int var4 = 0;
                     String var5 = "ê$¯\u00adÆ7\u0083¦´D/\u008cÆ7\u0083¼ÊëC\u0087Æ7\u0083¡z\u0016ñSÆ7\u0083«:\u0080=cÆ7\u0083ªåýÐ\u008fÆ7\u0083¥û\u008dr\u0085Æ7\u0083§T\u001dÝóÆ7\u0083¢ØQ¤ÃÆ7\u0083£";
                     int var6 = "ê$¯\u00adÆ7\u0083¦´D/\u008cÆ7\u0083¼ÊëC\u0087Æ7\u0083¡z\u0016ñSÆ7\u0083«:\u0080=cÆ7\u0083ªåýÐ\u008fÆ7\u0083¥û\u008dr\u0085Æ7\u0083§T\u001dÝóÆ7\u0083¢ØQ¤ÃÆ7\u0083£"
                        .length();
                     int var3 = 0;
                     label45:
                     while (true) {
                        int var28 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var28, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var20 = var0;
                        int var29 = var4++;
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
                           long var56 = var39 ^ var1;
                           switch (var47) {
                              case 0:
                                 var20[var29] = var56;
                                 if (var3 >= var6) {
                                    String[] var21 = new String[(int)var0[1]];
                                    var21[0] = var8[44];
                                    var21[1] = var8[3];
                                    var21[2] = var8[8];
                                    var21[3] = var8[23];
                                    var21[4] = var8[14];
                                    var21[5] = var8[11];
                                    var21[(int)var0[4]] = var8[25];
                                    var21[(int)var0[3]] = var8[34];
                                    var21[(int)var0[10]] = var8[37];
                                    var21[(int)var0[5]] = var8[47];
                                    var21[(int)var0[0]] = var8[35];
                                    var21[(int)var0[6]] = var8[18];
                                    var21[(int)var0[9]] = var8[36];
                                    var21[(int)var0[2]] = var8[9];
                                    var21[(int)var0[7]] = var8[20];
                                    var21[(int)var0[8]] = var8[40];
                                    set1 = Set.of(var21);
                                    LinkedHashMap var15 = new LinkedHashMap();
                                    var15.put(var8[21], var8[32]);
                                    var15.put(var8[1], var8[17]);
                                    var15.put(var8[43], var8[22]);
                                    var15.put(var8[41], var8[19]);
                                    var15.put(var8[16], var8[26]);
                                    var15.put(var8[46], var8[12]);
                                    var15.put(var8[42], var8[39]);
                                    var15.put(var8[45], var8[38]);
                                    var15.put(var8[10], var8[6]);
                                    var15.put(var8[15], var8[13]);
                                    var15.put(var8[2], var8[27]);
                                    var15.put(var8[24], var8[5]);
                                    var15.put(var8[33], var8[30]);
                                    var15.put(var8[28], var8[29]);
                                    var15.put(var8[7], var8[0]);
                                    var15.put(var8[31], var8[4]);
                                    map1 = Collections.unmodifiableMap(var15);
                                    break label999;
                                 }
                                 break;
                              default:
                                 var20[var29] = var56;
                                 if (var3 < var6) {
                                    continue label45;
                                 }

                                 var5 = "e\u001f\u0019\u0080Æ7\u0083 ü\u001c'ÏÆ7\u0083¤";
                                 var6 = "e\u001f\u0019\u0080Æ7\u0083 ü\u001c'ÏÆ7\u0083¤".length();
                                 var3 = 0;
                           }

                           int var30 = var3;
                           var3 += 8;
                           var7 = var5.substring(var30, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var20 = var0;
                           var29 = var4++;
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

                  var10 = var11.charAt(var18);
                  break;
               default:
                  var8[var12++] = var46;
                  if ((var18 += var10) < var13) {
                     var10 = var11.charAt(var18);
                     continue label71;
                  }

                  var11 = "B\u0014h\u0006M8wl\rD\u0004{\tGqEd\u0012o\u0001H4";
                  var13 = "B\u0014h\u0006M8wl\rD\u0004{\tGqEd\u0012o\u0001H4".length();
                  var10 = '\b';
                  var18 = -1;
            }

            var10000 = 123;
            var10001 = var11.substring(++var18, var18 + var10);
            var10002 = 0;
         }
      }
         }
   }
}
