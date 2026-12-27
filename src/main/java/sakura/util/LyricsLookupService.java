package sakura.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_746;
import sakura.config.ConfigHelper1;

public final class LyricsLookupService {
   public static final Pattern field1 = Pattern.compile("^\\[(\\d{1,2}):(\\d{2})(?:[.:](\\d{1,3}))?\\](.*)$");
   public static final Pattern field2 = Pattern.compile(
      "(?i)[\\[(][^\\])]*(?:prod|official|audio|video|lyric|visuali[sz]er|free dl|download|remaster)[^\\])]*[\\])]"
   );
   public static final Pattern field3 = Pattern.compile("(?iu)[aeiouyà-öø-ÿ]+");
   public static final Pattern field4 = Pattern.compile("(?i)\\[offset\\s*:\\s*([+-]?\\d{1,7})\\s*\\]");
   public static final Pattern field5 = Pattern.compile("<(\\d{1,3}):(\\d{2})(?:[.:](\\d{1,3}))?>");
   public static final List<LyricLine> list1 = List.of(new LyricLine(0L, "No lyrics found"));
   public static final List<LyricLine> list2 = List.of(new LyricLine(0L, "…"));
   public static final Map<UtilRecord1, CompletableFuture<List<LyricLine>>> map1 = new LinkedHashMap<UtilRecord1, CompletableFuture<List<LyricLine>>>(
      64, 0.75F, true
   ) {
      private static final long longVal1;

      @Override
      public boolean removeEldestEntry(Entry<UtilRecord1, CompletableFuture<List<LyricLine>>> var1) {
         int[] var2 = UtilHelper3_2.fn69();
         int var10000 = this.size();
         if (var2 != null) {
            var10000 = var10000 > (int)longVal1 ? 1 : 0;
         }

         return (var10000 != 0);
      }

      static {
         long var0 = 4632817238105200423L;
         long var10002 = 1080499514714953255L ^ var0;
         byte var10001 = -1;
         longVal1 = var10002;
      }
   };
   private UtilHelper9 field6;
   private CompletableFuture<List<LyricLine>> field7;
   private List<LyricLine> list3 = list2;
   private int intVal1 = -1;
   private String str1;
   private String str2;
   public long longVal1;
   public long longVal2;

   public static String fn4(String var0) {
      return field2.matcher(Normalizer.normalize(var0, Form.NFKC)).replaceAll("").strip().replaceAll("\\s+", " ");
   }

   public static long fn1(Matcher var0) {
      int[] var10000 = UtilHelper3_2.fn69();
      String var2 = var0.group(3);
      int[] var1 = var10000;
      long var3 = Long.parseLong(var0.group(1)) * 60000L + Long.parseLong(var0.group(2)) * 1000L;
      String var10001 = var2;
      if (var1 != null) {
         if (var2 == null) {
            return var3 + 0;
         }

         var10001 = (var2 + "000").substring(0, 3);
      }

      return var3 + Integer.parseInt(var10001);
   }

   public static List<LyricLine> fn5(String var0) {
      boolean var34 = false;
      java.util.List var33 = null;
      Object var36 = null;
      int[] var1;
      TreeMap var2;
      long var31;
      label236: {
         int[] var10000 = UtilHelper3_2.fn69();
         var2 = new TreeMap();
         var1 = var10000;
         Matcher var3 = field4.matcher(var0);
         Matcher var30 = var3;
         if (var1 != null) {
            if (!var3.find()) {
               var31 = 0L;
               break label236;
            }

            var30 = var3;
         }

         var31 = -Long.parseLong(var30.group(1));
      }

      long var4 = var31;
      String[] var6 = var0.replace("\ufeff", "").split("\\R");
      int var7 = var6.length;
      int var8 = 0;

      label229:
      while (true) {
         int var32 = var8;

         label226:
         while (true) {
            int var10001 = var7;

            label223:
            while (true) {
               if (var32 >= var10001) {
                  break label226;
               }

               String var9 = var6[var8];
               var33 = new ArrayList();
               if (var1 == null) {
                  break label229;
               }

               java.util.List<Long> var10 = var33;
               String var11 = var9.strip();
               int var12 = 0;

               label174: {
                  while (var12 < 64) {
                     Matcher var13 = field1.matcher(var11);
                     var34 = var13.matches();
                     if (var1 == null) {
                        break label174;
                     }

                     if (var1 != null) {
                        if (!var34 && var1 != null) {
                           break;
                        }

                        var10.add(fn1(var13));
                     }

                     var11 = var13.group(4).stripLeading();
                     var12++;
                     if (var1 == null) {
                        break;
                     }
                  }

                  var34 = var10.isEmpty();
               }

               if (!var34) {
                  Matcher var28 = field5.matcher(var11);
                  ArrayList var29 = new ArrayList();

                  while (var28.find()) {
                     var29.add(fn1(var28) - (Long)var10.getFirst());
                     if (var1 == null) {
                        break label223;
                     }

                     if (var1 == null) {
                        break;
                     }
                  }

                  String var14 = var28.replaceAll("").strip();

                  for (long var16 : var10) {
                     long var18 = Math.max(0L, var16 + var4);
                     var32 = ((var14.isBlank()) ? 1 : 0);
                     if (var1 == null) {
                        continue label226;
                     }

                     label246: {
                        label206: {
                           if (var1 != null) {
                              if (var32 == 0) {
                                 break label206;
                              }

                              var32 = ((var2.containsKey(var18)) ? 1 : 0);
                           }

                           if (var32 != 0) {
                              break label246;
                           }
                        }

                        LyricLine var20 = new LyricLine(var18, var14);
                        label200:
                        if (var1 != null) {
                           if (var29.size() >= var20.arr2.length) {
                              if (var1 == null) {
                                 break label200;
                              }

                              if (!var29.isEmpty()) {
                                 long var41;
                                 int var35 = (var41 = (Long)var29.getFirst() - -100L) == 0L ? 0 : (var41 < 0L ? -1 : 1);
                                 if (var1 != null) {
                                    var35 = var35 >= 0 ? 1 : 0;
                                 }

                                 int var21 = var35;
                                 int var22 = 1;

                                 while (var22 < var29.size()) {
                                    var32 = var21;
                                    long var42;
                                    var10001 = (var42 = (Long)var29.get(var22) - (Long)var29.get(var22 - 1)) == 0L ? 0 : (var42 < 0L ? -1 : 1);
                                    if (var1 == null) {
                                       continue label223;
                                    }

                                    if (var1 != null) {
                                       var10001 = var10001 > 0 ? 1 : 0;
                                    }

                                    var21 &= var10001;
                                    var22++;
                                    if (var1 == null) {
                                       break;
                                    }
                                 }

                                 if (var21 != 0) {
                                    var20.arr1 = ((java.util.List<Long>)var29).stream().mapToLong(Long::longValue).toArray();
                                 }
                              }
                           }

                           var2.put(var18, var20);
                        }
                     }

                     if (var1 == null) {
                        break;
                     }
                  }
               }

               var8++;
               break;
            }

            if (var1 != null) {
               continue label229;
            }
            break;
         }

         var33 = List.copyOf(var2.values());
         break;
      }

      java.util.List var23 = var33;
      var7 = 0;

      while (true) {
         if (var7 < var23.size()) {
            var36 = var23;
            if (var1 == null) {
               break;
            }

            LyricLine var25 = (LyricLine)var23.get(var7);
            label107:
            if (var1 != null) {
               label143:
               if (var25.arr1 != null) {
                  long var26 = var7 + 1 < var23.size() ? ((LyricLine)var23.get(var7 + 1)).longVal1 - var25.longVal1 : 0L;
                  int var37 = var25.arr1.length;
                  if (var1 != null) {
                     if (var37 > var25.arr2.length) {
                        label136: {
                           var31 = var26;
                           long var40 = 0L;
                           if (var1 != null) {
                              if (var26 <= 0L) {
                                 var31 = var25.arr1[var25.arr2.length];
                                 break label136;
                              }

                              var31 = var26;
                              var40 = var25.arr1[var25.arr2.length];
                           }

                           var31 = Math.min(var31, var40);
                        }

                        var26 = var31;
                     }

                     long var43;
                     var37 = (var43 = var26 - 0L) == 0L ? 0 : (var43 < 0L ? -1 : 1);
                  }

                  if (var1 != null) {
                     if (var37 <= 0) {
                        break label143;
                     }

                     long var44;
                     var37 = (var44 = var26 - 30000L) == 0L ? 0 : (var44 < 0L ? -1 : 1);
                  }

                  if (var1 != null) {
                     if (var37 > 0) {
                        break label143;
                     }

                     long var45;
                     var37 = (var45 = var25.arr1[var25.arr2.length - 1] - var26) == 0L ? 0 : (var45 < 0L ? -1 : 1);
                  }

                  if (var1 != null) {
                     if (var37 >= 0) {
                        break label143;
                     }

                     var25.longVal2 = var26;
                     var25.floatVal1 = fn12((float)var25.arr1[0] / (float)var26);
                     var37 = 0;
                  }

                  int var27 = var37;

                  while (var27 < var25.arr2.length - 1) {
                     var25.arr3[var27] = (float)var25.arr1[var27 + 1] / (float)var26;
                     var27++;
                     if (var1 == null) {
                        break label107;
                     }

                     if (var1 == null) {
                        break;
                     }
                  }
               }

               var7++;
            }

            if (var1 != null) {
               continue;
            }
         }

         var36 = var23;
         break;
      }

      return (List<LyricLine>)var36;
   }

   public static float fn12(float var0) {
      return Math.clamp(var0, 0.0F, 1.0F);
   }

   public static String fn6(String var0) {
      return Normalizer.normalize(fn4(var0), Form.NFKD).toLowerCase(Locale.ROOT).replaceAll("\\p{M}", "").replaceAll("[^\\p{L}\\p{N}]+", " ").strip();
   }

   public static String fn7(String var0) {
      int[] var10000 = UtilHelper3_2.fn69();
      Matcher var2 = Pattern.compile("(?i)\\b(sped up|slowed|nightcore|remix|acoustic|live|instrumental|radio edit|extended|demo|reverb|karaoke)\\b")
         .matcher(var0);
      int[] var1 = var10000;
      Matcher var3 = var2;
      if (var1 != null) {
         if (!var2.find()) {
            return "";
         }

         var3 = var2;
      }

      return var3.group().toLowerCase(Locale.ROOT);
   }

   public static boolean fn2(String var0, String var1) {
      int[] var2 = UtilHelper3_2.fn69();
      boolean var10000 = var0.isEmpty();
      if (var2 != null) {
         if (var10000) {
            return false;
         }

         var10000 = var1.isEmpty();
      }

      if (var2 != null) {
         if (var10000) {
            return false;
         }

         var10000 = (" " + var0 + " ").contains(" " + var1 + " ");
      }

      if (var2 != null) {
         if (!var10000) {
            var10000 = (" " + var1 + " ").contains(" " + var0 + " ");
            if (var2 == null) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public static String fn8(String var0) {
      return URLEncoder.encode(var0, StandardCharsets.UTF_8).replace("+", "%20");
   }

   public static String fn1(JsonObject var0, String var1) {
      int[] var2 = UtilHelper3_2.fn69();
      boolean var10000 = var0.has(var1);
      if (var2 != null) {
         if (!var10000) {
            return "";
         }

         JsonElement var3 = var0.get(var1);
         if (var2 == null) {
            return var3.getAsString();
         }

         var10000 = var3.isJsonPrimitive();
      }

      return var10000 ? var0.get(var1).getAsString() : "";
   }

   public static List<LyricLine> fn1(String var0, long var1) {
      long var12 = 0;
      ArrayList var13 = null;
      int[] var10000 = UtilHelper3_2.fn69();
      List var4 = var0.lines().map(String::strip).filter(var0x -> {
         int[] var1x = UtilHelper3_2.fn69();
         boolean var10000x = var0x.isBlank();
         if (var1x != null) {
            var10000x = !var10000x;
         }

         return var10000x;
      }).limit(500L).toList();
      int[] var3 = var10000;
      List var10 = var4;
      if (var3 != null) {
         if (!var4.isEmpty()) {
            ArrayList var5;
            label32: {
               var5 = new ArrayList();
               long var11 = var1;
               long var10001 = 0L;
               if (var3 != null) {
                  if (var1 <= 0L) {
                     var12 = 5000L;
                     break label32;
                  }

                  var11 = 1L;
                  var10001 = var1 * 1000L / var4.size();
               }

               var12 = Math.max(var11, var10001);
            }

            long var6 = var12;
            int var8 = 0;

            while (true) {
               if (var8 < var4.size()) {
                  LyricLine var9 = new LyricLine(var8 * var6, (String)var4.get(var8));
                  var9.longVal2 = var6;
                  var13 = var5;
                  if (var3 == null) {
                     break;
                  }

                  var5.add(var9);
                  var8++;
                  if (var3 != null) {
                     continue;
                  }
               }

               var13 = var5;
               break;
            }

            return var13;
         }

         var10 = list1;
      }

      return var10;
   }

   public static List<LyricLine> fn1(UtilRecord1 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/util/UtilHelper3_2.fn69 ()[I
      // 003: astore 1
      // 004: aload 0
      // 005: getfield sakura/util/UtilRecord1.str1 Ljava/lang/String;
      // 008: invokestatic sakura/util/LyricsLookupService.fn8 (Ljava/lang/String;)Ljava/lang/String;
      // 00b: aload 0
      // 00c: getfield sakura/util/UtilRecord1.str2 Ljava/lang/String;
      // 00f: aload 1
      // 010: ifnull 030
      // 013: invokevirtual java/lang/String.isBlank ()Z
      // 016: ifeq 029
      // 019: goto 020
      // 01c: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 01f: athrow
      // 020: ldc ""
      // 022: goto 039
      // 025: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 028: athrow
      // 029: aload 0
      // 02a: getfield sakura/util/UtilRecord1.str2 Ljava/lang/String;
      // 02d: invokestatic sakura/util/LyricsLookupService.fn8 (Ljava/lang/String;)Ljava/lang/String;
      // 030: ldc_w "&artist_name="
      // 033: swap
      // 034: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 039: astore 38
      // 03b: astore 39
      // 03d: ldc_w "track_name="
      // 040: aload 39
      // 042: aload 38
      // 044: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 049: astore 2
      // 04a: aload 0
      // 04b: getfield sakura/util/UtilRecord1.str2 Ljava/lang/String;
      // 04e: ldc_w "(?i)\\s*(?:,|;| & | feat\\.? | ft\\.? | x )\\s*"
      // 051: bipush 2
      // 052: invokevirtual java/lang/String.split (Ljava/lang/String;I)[Ljava/lang/String;
      // 055: bipush 0
      // 056: aaload
      // 057: invokevirtual java/lang/String.strip ()Ljava/lang/String;
      // 05a: astore 3
      // 05b: aload 0
      // 05c: getfield sakura/util/UtilRecord1.str1 Ljava/lang/String;
      // 05f: ldc_w "(?i)\\s*[\\[(](?:feat\\.?|ft\\.?|with|featuring)\\s+[^\\])]*[\\])]"
      // 062: ldc ""
      // 064: invokevirtual java/lang/String.replaceAll (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 067: invokevirtual java/lang/String.strip ()Ljava/lang/String;
      // 06a: astore 4
      // 06c: aload 4
      // 06e: aload 3
      // 06f: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 \u0001" ]
      // 074: invokestatic sakura/util/LyricsLookupService.fn8 (Ljava/lang/String;)Ljava/lang/String;
      // 077: ldc_w "search?q="
      // 07a: swap
      // 07b: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 080: astore 5
      // 082: new java/util/LinkedHashSet
      // 085: dup
      // 086: invokespecial java/util/LinkedHashSet.<init> ()V
      // 089: astore 6
      // 08b: aload 6
      // 08d: aload 2
      // 08e: aload 0
      // 08f: getfield sakura/util/UtilRecord1.str3 Ljava/lang/String;
      // 092: invokestatic sakura/util/LyricsLookupService.fn8 (Ljava/lang/String;)Ljava/lang/String;
      // 095: aload 0
      // 096: getfield sakura/util/UtilRecord1.longVal1 J
      // 099: lstore 40
      // 09b: astore 42
      // 09d: astore 43
      // 09f: ldc_w "get?"
      // 0a2: aload 43
      // 0a4: ldc_w "&album_name="
      // 0a7: aload 42
      // 0a9: ldc_w "&duration="
      // 0ac: lload 40
      // 0ae: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001\u0001" ]
      // 0b3: invokevirtual java/util/LinkedHashSet.add (Ljava/lang/Object;)Z
      // 0b6: pop
      // 0b7: aload 6
      // 0b9: aload 0
      // 0ba: getfield sakura/util/UtilRecord1.str1 Ljava/lang/String;
      // 0bd: aload 0
      // 0be: getfield sakura/util/UtilRecord1.str2 Ljava/lang/String;
      // 0c1: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 \u0001" ]
      // 0c6: invokestatic sakura/util/LyricsLookupService.fn8 (Ljava/lang/String;)Ljava/lang/String;
      // 0c9: ldc_w "search?q="
      // 0cc: swap
      // 0cd: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 0d2: invokevirtual java/util/LinkedHashSet.add (Ljava/lang/Object;)Z
      // 0d5: pop
      // 0d6: aload 6
      // 0d8: aload 2
      // 0d9: ldc_w "search?"
      // 0dc: swap
      // 0dd: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 0e2: invokevirtual java/util/LinkedHashSet.add (Ljava/lang/Object;)Z
      // 0e5: pop
      // 0e6: aload 6
      // 0e8: aload 5
      // 0ea: invokevirtual java/util/LinkedHashSet.add (Ljava/lang/Object;)Z
      // 0ed: pop
      // 0ee: aload 3
      // 0ef: aload 1
      // 0f0: ifnull 120
      // 0f3: invokevirtual java/lang/String.isBlank ()Z
      // 0f6: ifne 11b
      // 0f9: goto 100
      // 0fc: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ff: athrow
      // 100: aload 6
      // 102: aload 4
      // 104: invokestatic sakura/util/LyricsLookupService.fn8 (Ljava/lang/String;)Ljava/lang/String;
      // 107: ldc_w "search?track_name="
      // 10a: swap
      // 10b: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 110: invokevirtual java/util/LinkedHashSet.add (Ljava/lang/Object;)Z
      // 113: pop
      // 114: goto 11b
      // 117: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 11a: athrow
      // 11b: aload 4
      // 11d: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/String;)Ljava/lang/String;
      // 120: astore 7
      // 122: aload 3
      // 123: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/String;)Ljava/lang/String;
      // 126: astore 8
      // 128: ldc2_w -Infinity
      // 12b: dstore 9
      // 12d: bipush 0
      // 12e: istore 11
      // 130: getstatic sakura/util/LyricsLookupService.list1 Ljava/util/List;
      // 133: astore 12
      // 135: aload 6
      // 137: invokevirtual java/util/LinkedHashSet.iterator ()Ljava/util/Iterator;
      // 13a: astore 13
      // 13c: aload 13
      // 13e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 143: ifeq 803
      // 146: aload 13
      // 148: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 14d: checkcast java/lang/String
      // 150: astore 14
      // 152: aload 14
      // 154: ldc_w "https://lrclib.net/api/"
      // 157: swap
      // 158: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 15d: invokestatic java/net/URI.create (Ljava/lang/String;)Ljava/net/URI;
      // 160: invokestatic java/net/http/HttpRequest.newBuilder (Ljava/net/URI;)Ljava/net/http/HttpRequest$Builder;
      // 163: ldc_w "User-Agent"
      // 166: ldc_w "SakuraClient/1.3.1 (Minecraft music HUD)"
      // 169: invokeinterface java/net/http/HttpRequest$Builder.header (Ljava/lang/String;Ljava/lang/String;)Ljava/net/http/HttpRequest$Builder; 3
      // 16e: ldc2_w 6
      // 171: invokestatic java/time/Duration.ofSeconds (J)Ljava/time/Duration;
      // 174: invokeinterface java/net/http/HttpRequest$Builder.timeout (Ljava/time/Duration;)Ljava/net/http/HttpRequest$Builder; 2
      // 179: invokeinterface java/net/http/HttpRequest$Builder.build ()Ljava/net/http/HttpRequest; 1
      // 17e: astore 15
      // 180: getstatic sakura/util/UtilHelper8.field1 Ljava/net/http/HttpClient;
      // 183: aload 15
      // 185: invokestatic java/net/http/HttpResponse$BodyHandlers.ofInputStream ()Ljava/net/http/HttpResponse$BodyHandler;
      // 188: invokevirtual java/net/http/HttpClient.send (Ljava/net/http/HttpRequest;Ljava/net/http/HttpResponse$BodyHandler;)Ljava/net/http/HttpResponse;
      // 18b: astore 16
      // 18d: aload 16
      // 18f: invokeinterface java/net/http/HttpResponse.body ()Ljava/lang/Object; 1
      // 194: checkcast java/io/InputStream
      // 197: astore 17
      // 199: aload 16
      // 19b: invokeinterface java/net/http/HttpResponse.statusCode ()I 1
      // 1a0: sipush 200
      // 1a3: if_icmpne 7b1
      // 1a6: new java/lang/String
      // 1a9: dup
      // 1aa: aload 17
      // 1ac: ldc_w 1048576
      // 1af: invokevirtual java/io/InputStream.readNBytes (I)[B
      // 1b2: getstatic java/nio/charset/StandardCharsets.UTF_8 Ljava/nio/charset/Charset;
      // 1b5: invokespecial java/lang/String.<init> ([BLjava/nio/charset/Charset;)V
      // 1b8: invokestatic com/google/gson/JsonParser.parseString (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 1bb: astore 18
      // 1bd: new com/google/gson/JsonArray
      // 1c0: dup
      // 1c1: invokespecial com/google/gson/JsonArray.<init> ()V
      // 1c4: astore 19
      // 1c6: aload 18
      // 1c8: aload 1
      // 1c9: ifnull 1e2
      // 1cc: invokevirtual com/google/gson/JsonElement.isJsonArray ()Z
      // 1cf: ifeq 1eb
      // 1d2: goto 1d9
      // 1d5: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1d8: athrow
      // 1d9: aload 18
      // 1db: goto 1e2
      // 1de: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1e1: athrow
      // 1e2: invokevirtual com/google/gson/JsonElement.getAsJsonArray ()Lcom/google/gson/JsonArray;
      // 1e5: astore 19
      // 1e7: aload 1
      // 1e8: ifnonnull 1f9
      // 1eb: aload 19
      // 1ed: aload 18
      // 1ef: invokevirtual com/google/gson/JsonArray.add (Lcom/google/gson/JsonElement;)V
      // 1f2: goto 1f9
      // 1f5: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1f8: athrow
      // 1f9: aload 19
      // 1fb: invokevirtual com/google/gson/JsonArray.iterator ()Ljava/util/Iterator;
      // 1fe: astore 20
      // 200: aload 20
      // 202: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 207: ifeq 727
      // 20a: aload 20
      // 20c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 211: checkcast com/google/gson/JsonElement
      // 214: astore 21
      // 216: aload 21
      // 218: aload 1
      // 219: ifnull 236
      // 21c: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 21f: aload 1
      // 220: ifnull 729
      // 223: goto 22a
      // 226: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 229: athrow
      // 22a: ifeq 723
      // 22d: goto 234
      // 230: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 233: athrow
      // 234: aload 21
      // 236: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 239: astore 22
      // 23b: aload 22
      // 23d: ldc_w "trackName"
      // 240: invokestatic sakura/util/LyricsLookupService.fn1 (Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;
      // 243: invokestatic sakura/util/LyricsLookupService.fn4 (Ljava/lang/String;)Ljava/lang/String;
      // 246: astore 23
      // 248: aload 22
      // 24a: ldc_w "artistName"
      // 24d: invokestatic sakura/util/LyricsLookupService.fn1 (Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;
      // 250: invokestatic sakura/util/LyricsLookupService.fn4 (Ljava/lang/String;)Ljava/lang/String;
      // 253: astore 24
      // 255: aload 7
      // 257: astore 25
      // 259: aload 23
      // 25b: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/String;)Ljava/lang/String;
      // 25e: astore 26
      // 260: aload 26
      // 262: aload 25
      // 264: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 267: istore 27
      // 269: aload 0
      // 26a: getfield sakura/util/UtilRecord1.str1 Ljava/lang/String;
      // 26d: invokestatic sakura/util/LyricsLookupService.fn7 (Ljava/lang/String;)Ljava/lang/String;
      // 270: aload 22
      // 272: ldc_w "trackName"
      // 275: invokestatic sakura/util/LyricsLookupService.fn1 (Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;
      // 278: invokestatic sakura/util/LyricsLookupService.fn7 (Ljava/lang/String;)Ljava/lang/String;
      // 27b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 27e: aload 1
      // 27f: ifnull 28e
      // 282: ifeq 723
      // 285: goto 28c
      // 288: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 28b: athrow
      // 28c: iload 27
      // 28e: aload 1
      // 28f: ifnull 2f4
      // 292: ifne 2db
      // 295: goto 29c
      // 298: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 29b: athrow
      // 29c: aload 25
      // 29e: aload 26
      // 2a0: invokestatic sakura/util/LyricsLookupService.fn2 (Ljava/lang/String;Ljava/lang/String;)Z
      // 2a3: aload 1
      // 2a4: ifnull 2cc
      // 2a7: goto 2ae
      // 2aa: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2ad: athrow
      // 2ae: ifeq 723
      // 2b1: goto 2b8
      // 2b4: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2b7: athrow
      // 2b8: aload 26
      // 2ba: invokevirtual java/lang/String.length ()I
      // 2bd: aload 25
      // 2bf: invokevirtual java/lang/String.length ()I
      // 2c2: invokestatic java/lang/Math.min (II)I
      // 2c5: goto 2cc
      // 2c8: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2cb: athrow
      // 2cc: aload 1
      // 2cd: ifnull 2f4
      // 2d0: bipush 4
      // 2d1: if_icmplt 723
      // 2d4: goto 2db
      // 2d7: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2da: athrow
      // 2db: aload 0
      // 2dc: getfield sakura/util/UtilRecord1.str2 Ljava/lang/String;
      // 2df: aload 1
      // 2e0: ifnull 349
      // 2e3: goto 2ea
      // 2e6: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2e9: athrow
      // 2ea: invokevirtual java/lang/String.isBlank ()Z
      // 2ed: goto 2f4
      // 2f0: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2f3: athrow
      // 2f4: ifne 33a
      // 2f7: aload 24
      // 2f9: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/String;)Ljava/lang/String;
      // 2fc: aload 1
      // 2fd: ifnull 349
      // 300: goto 307
      // 303: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 306: athrow
      // 307: aload 0
      // 308: getfield sakura/util/UtilRecord1.str2 Ljava/lang/String;
      // 30b: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/String;)Ljava/lang/String;
      // 30e: invokestatic sakura/util/LyricsLookupService.fn2 (Ljava/lang/String;Ljava/lang/String;)Z
      // 311: ifne 33a
      // 314: goto 31b
      // 317: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 31a: athrow
      // 31b: aload 24
      // 31d: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/String;)Ljava/lang/String;
      // 320: aload 1
      // 321: ifnull 349
      // 324: goto 32b
      // 327: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 32a: athrow
      // 32b: aload 8
      // 32d: invokestatic sakura/util/LyricsLookupService.fn2 (Ljava/lang/String;Ljava/lang/String;)Z
      // 330: ifeq 723
      // 333: goto 33a
      // 336: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 339: athrow
      // 33a: aload 22
      // 33c: ldc_w "syncedLyrics"
      // 33f: invokestatic sakura/util/LyricsLookupService.fn1 (Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;
      // 342: goto 349
      // 345: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 348: athrow
      // 349: invokestatic sakura/util/LyricsLookupService.fn5 (Ljava/lang/String;)Ljava/util/List;
      // 34c: astore 28
      // 34e: aload 24
      // 350: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/String;)Ljava/lang/String;
      // 353: aload 0
      // 354: getfield sakura/util/UtilRecord1.str2 Ljava/lang/String;
      // 357: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/String;)Ljava/lang/String;
      // 35a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 35d: aload 1
      // 35e: ifnull 388
      // 361: ifne 387
      // 364: goto 36b
      // 367: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 36a: athrow
      // 36b: aload 0
      // 36c: getfield sakura/util/UtilRecord1.str2 Ljava/lang/String;
      // 36f: invokevirtual java/lang/String.isBlank ()Z
      // 372: aload 1
      // 373: ifnull 388
      // 376: goto 37d
      // 379: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 37c: athrow
      // 37d: ifeq 38b
      // 380: goto 387
      // 383: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 386: athrow
      // 387: bipush 1
      // 388: goto 38c
      // 38b: bipush 0
      // 38c: istore 29
      // 38e: iload 27
      // 390: aload 1
      // 391: ifnull 3a0
      // 394: ifeq 3a3
      // 397: goto 39e
      // 39a: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 39d: athrow
      // 39e: bipush 12
      // 3a0: goto 3a4
      // 3a3: bipush 1
      // 3a4: iload 29
      // 3a6: aload 1
      // 3a7: ifnull 3b6
      // 3aa: ifeq 3b9
      // 3ad: goto 3b4
      // 3b0: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3b3: athrow
      // 3b4: bipush 10
      // 3b6: goto 3ba
      // 3b9: bipush 0
      // 3ba: iadd
      // 3bb: aload 22
      // 3bd: ldc_w "albumName"
      // 3c0: invokestatic sakura/util/LyricsLookupService.fn1 (Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;
      // 3c3: aload 0
      // 3c4: getfield sakura/util/UtilRecord1.str3 Ljava/lang/String;
      // 3c7: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 3ca: aload 1
      // 3cb: ifnull 3d9
      // 3ce: ifeq 3dc
      // 3d1: goto 3d8
      // 3d4: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3d7: athrow
      // 3d8: bipush 2
      // 3d9: goto 3dd
      // 3dc: bipush 0
      // 3dd: iadd
      // 3de: aload 28
      // 3e0: invokeinterface java/util/List.isEmpty ()Z 1
      // 3e5: aload 1
      // 3e6: ifnull 3f4
      // 3e9: ifeq 3f7
      // 3ec: goto 3f3
      // 3ef: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3f2: athrow
      // 3f3: bipush 0
      // 3f4: goto 3f9
      // 3f7: bipush 10
      // 3f9: iadd
      // 3fa: i2d
      // 3fb: dstore 30
      // 3fd: dconst_0
      // 3fe: dstore 32
      // 400: aload 0
      // 401: getfield sakura/util/UtilRecord1.longVal1 J
      // 404: lconst_0
      // 405: lcmp
      // 406: aload 1
      // 407: ifnull 423
      // 40a: ifle 4b8
      // 40d: goto 414
      // 410: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 413: athrow
      // 414: aload 22
      // 416: ldc_w "duration"
      // 419: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 41c: goto 423
      // 41f: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 422: athrow
      // 423: aload 1
      // 424: ifnull 44e
      // 427: ifeq 46f
      // 42a: goto 431
      // 42d: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 430: athrow
      // 431: aload 22
      // 433: ldc_w "duration"
      // 436: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 439: aload 1
      // 43a: ifnull 460
      // 43d: goto 444
      // 440: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 443: athrow
      // 444: invokevirtual com/google/gson/JsonElement.isJsonPrimitive ()Z
      // 447: goto 44e
      // 44a: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 44d: athrow
      // 44e: ifeq 46f
      // 451: aload 22
      // 453: ldc_w "duration"
      // 456: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 459: goto 460
      // 45c: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 45f: athrow
      // 460: invokevirtual com/google/gson/JsonElement.getAsDouble ()D
      // 463: aload 0
      // 464: getfield sakura/util/UtilRecord1.longVal1 J
      // 467: l2d
      // 468: dsub
      // 469: invokestatic java/lang/Math.abs (D)D
      // 46c: goto 472
      // 46f: ldc2_w 6.0
      // 472: dstore 32
      // 474: dload 32
      // 476: ldc2_w 8.0
      // 479: aload 0
      // 47a: getfield sakura/util/UtilRecord1.longVal1 J
      // 47d: l2d
      // 47e: ldc2_w 0.04
      // 481: dmul
      // 482: invokestatic java/lang/Math.max (DD)D
      // 485: aload 1
      // 486: ifnull 4b5
      // 489: dcmpl
      // 48a: ifle 49f
      // 48d: goto 494
      // 490: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 493: athrow
      // 494: aload 1
      // 495: ifnonnull 200
      // 498: goto 49f
      // 49b: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 49e: athrow
      // 49f: dload 30
      // 4a1: ldc2_w 22.0
      // 4a4: dconst_0
      // 4a5: dload 32
      // 4a7: ldc2_w 0.55
      // 4aa: dsub
      // 4ab: invokestatic java/lang/Math.max (DD)D
      // 4ae: ldc2_w 2.1
      // 4b1: dmul
      // 4b2: invokestatic java/lang/Math.min (DD)D
      // 4b5: dsub
      // 4b6: dstore 30
      // 4b8: dconst_0
      // 4b9: dstore 34
      // 4bb: aload 28
      // 4bd: invokeinterface java/util/List.size ()I 1
      // 4c2: bipush 1
      // 4c3: isub
      // 4c4: istore 36
      // 4c6: iload 36
      // 4c8: iflt 521
      // 4cb: aload 28
      // 4cd: iload 36
      // 4cf: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 4d4: checkcast sakura/util/LyricLine
      // 4d7: getfield sakura/util/LyricLine.str1 Ljava/lang/String;
      // 4da: aload 1
      // 4db: ifnull 502
      // 4de: ldc_w "…"
      // 4e1: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 4e4: aload 1
      // 4e5: ifnull 207
      // 4e8: goto 4ef
      // 4eb: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4ee: athrow
      // 4ef: ifne 513
      // 4f2: aload 28
      // 4f4: iload 36
      // 4f6: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 4fb: goto 502
      // 4fe: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 501: athrow
      // 502: checkcast sakura/util/LyricLine
      // 505: getfield sakura/util/LyricLine.longVal1 J
      // 508: l2d
      // 509: ldc2_w 1000.0
      // 50c: ddiv
      // 50d: dstore 34
      // 50f: aload 1
      // 510: ifnonnull 521
      // 513: iinc 36 -1
      // 516: aload 1
      // 517: ifnonnull 4c6
      // 51a: goto 521
      // 51d: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 520: athrow
      // 521: aload 0
      // 522: getfield sakura/util/UtilRecord1.longVal1 J
      // 525: l2d
      // 526: dload 34
      // 528: dsub
      // 529: dstore 36
      // 52b: aload 0
      // 52c: getfield sakura/util/UtilRecord1.longVal1 J
      // 52f: lconst_0
      // 530: lcmp
      // 531: aload 1
      // 532: ifnull 590
      // 535: ifle 589
      // 538: goto 53f
      // 53b: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 53e: athrow
      // 53f: dload 34
      // 541: dconst_0
      // 542: dcmpl
      // 543: aload 1
      // 544: ifnull 590
      // 547: goto 54e
      // 54a: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 54d: athrow
      // 54e: ifle 589
      // 551: goto 558
      // 554: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 557: athrow
      // 558: dload 30
      // 55a: ldc2_w 9.0
      // 55d: dconst_0
      // 55e: dload 36
      // 560: ldc2_w 10.0
      // 563: dsub
      // 564: invokestatic java/lang/Math.max (DD)D
      // 567: ldc2_w 0.32
      // 56a: dmul
      // 56b: invokestatic java/lang/Math.min (DD)D
      // 56e: dsub
      // 56f: dstore 30
      // 571: dload 30
      // 573: ldc2_w 20.0
      // 576: dconst_0
      // 577: dload 36
      // 579: dneg
      // 57a: dconst_1
      // 57b: dsub
      // 57c: invokestatic java/lang/Math.max (DD)D
      // 57f: ldc2_w 2.0
      // 582: dmul
      // 583: invokestatic java/lang/Math.min (DD)D
      // 586: dsub
      // 587: dstore 30
      // 589: aload 28
      // 58b: invokeinterface java/util/List.size ()I 1
      // 590: bipush 1
      // 591: aload 1
      // 592: ifnull 5de
      // 595: if_icmple 5cb
      // 598: goto 59f
      // 59b: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 59e: athrow
      // 59f: aload 28
      // 5a1: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 5a6: checkcast sakura/util/LyricLine
      // 5a9: getfield sakura/util/LyricLine.longVal2 J
      // 5ac: lconst_0
      // 5ad: lcmp
      // 5ae: aload 1
      // 5af: ifnull 5d2
      // 5b2: goto 5b9
      // 5b5: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5b8: athrow
      // 5b9: ifle 5cb
      // 5bc: goto 5c3
      // 5bf: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5c2: athrow
      // 5c3: dload 30
      // 5c5: ldc2_w 2.0
      // 5c8: dadd
      // 5c9: dstore 30
      // 5cb: aload 28
      // 5cd: invokeinterface java/util/List.size ()I 1
      // 5d2: aload 1
      // 5d3: ifnull 5f0
      // 5d6: bipush 1
      // 5d7: goto 5de
      // 5da: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5dd: athrow
      // 5de: if_icmpne 5e9
      // 5e1: dload 30
      // 5e3: ldc2_w 12.0
      // 5e6: dsub
      // 5e7: dstore 30
      // 5e9: aload 28
      // 5eb: invokeinterface java/util/List.isEmpty ()Z 1
      // 5f0: aload 1
      // 5f1: ifnull 60b
      // 5f4: ifeq 606
      // 5f7: goto 5fe
      // 5fa: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5fd: athrow
      // 5fe: dload 30
      // 600: ldc2_w 100.0
      // 603: dsub
      // 604: dstore 30
      // 606: dload 30
      // 608: dload 9
      // 60a: dcmpl
      // 60b: aload 1
      // 60c: ifnull 627
      // 60f: ifle 723
      // 612: goto 619
      // 615: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 618: athrow
      // 619: aload 28
      // 61b: invokeinterface java/util/List.isEmpty ()Z 1
      // 620: goto 627
      // 623: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 626: athrow
      // 627: aload 1
      // 628: ifnull 66e
      // 62b: ifeq 655
      // 62e: goto 635
      // 631: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 634: athrow
      // 635: aload 22
      // 637: ldc_w "plainLyrics"
      // 63a: invokestatic sakura/util/LyricsLookupService.fn1 (Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;
      // 63d: invokevirtual java/lang/String.isBlank ()Z
      // 640: aload 1
      // 641: ifnull 66e
      // 644: goto 64b
      // 647: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 64a: athrow
      // 64b: ifne 723
      // 64e: goto 655
      // 651: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 654: athrow
      // 655: aload 28
      // 657: aload 1
      // 658: ifnull 687
      // 65b: goto 662
      // 65e: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 661: athrow
      // 662: invokeinterface java/util/List.isEmpty ()Z 1
      // 667: goto 66e
      // 66a: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 66d: athrow
      // 66e: ifeq 68a
      // 671: aload 22
      // 673: ldc_w "plainLyrics"
      // 676: invokestatic sakura/util/LyricsLookupService.fn1 (Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;
      // 679: aload 0
      // 67a: getfield sakura/util/UtilRecord1.longVal1 J
      // 67d: invokestatic sakura/util/LyricsLookupService.fn1 (Ljava/lang/String;J)Ljava/util/List;
      // 680: goto 687
      // 683: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 686: athrow
      // 687: goto 68c
      // 68a: aload 28
      // 68c: astore 12
      // 68e: dload 30
      // 690: dstore 9
      // 692: iload 27
      // 694: aload 1
      // 695: ifnull 6a4
      // 698: ifeq 720
      // 69b: goto 6a2
      // 69e: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6a1: athrow
      // 6a2: iload 29
      // 6a4: aload 1
      // 6a5: ifnull 6bf
      // 6a8: ifeq 720
      // 6ab: goto 6b2
      // 6ae: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6b1: athrow
      // 6b2: dload 32
      // 6b4: ldc2_w 2.0
      // 6b7: dcmpg
      // 6b8: goto 6bf
      // 6bb: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6be: athrow
      // 6bf: aload 1
      // 6c0: ifnull 6d8
      // 6c3: ifgt 720
      // 6c6: goto 6cd
      // 6c9: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6cc: athrow
      // 6cd: dload 34
      // 6cf: dconst_0
      // 6d0: dcmpl
      // 6d1: goto 6d8
      // 6d4: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6d7: athrow
      // 6d8: aload 1
      // 6d9: ifnull 6f3
      // 6dc: ifle 720
      // 6df: goto 6e6
      // 6e2: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6e5: athrow
      // 6e6: dload 36
      // 6e8: ldc2_w -1.0
      // 6eb: dcmpl
      // 6ec: goto 6f3
      // 6ef: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6f2: athrow
      // 6f3: aload 1
      // 6f4: ifnull 70e
      // 6f7: iflt 720
      // 6fa: goto 701
      // 6fd: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 700: athrow
      // 701: dload 36
      // 703: ldc2_w 12.0
      // 706: dcmpg
      // 707: goto 70e
      // 70a: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 70d: athrow
      // 70e: aload 1
      // 70f: ifnull 71d
      // 712: ifgt 720
      // 715: goto 71c
      // 718: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 71b: athrow
      // 71c: bipush 1
      // 71d: goto 721
      // 720: bipush 0
      // 721: istore 11
      // 723: aload 1
      // 724: ifnonnull 200
      // 727: iload 11
      // 729: aload 1
      // 72a: ifnull 746
      // 72d: ifeq 7b1
      // 730: goto 737
      // 733: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 736: athrow
      // 737: aload 14
      // 739: ldc_w "get"
      // 73c: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 73f: goto 746
      // 742: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 745: athrow
      // 746: aload 1
      // 747: ifnull 762
      // 74a: ifeq 795
      // 74d: goto 754
      // 750: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 753: athrow
      // 754: aload 12
      // 756: invokeinterface java/util/List.size ()I 1
      // 75b: goto 762
      // 75e: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 761: athrow
      // 762: aload 1
      // 763: ifnull 792
      // 766: bipush 1
      // 767: if_icmple 7b1
      // 76a: goto 771
      // 76d: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 770: athrow
      // 771: aload 12
      // 773: aload 1
      // 774: ifnull 797
      // 777: goto 77e
      // 77a: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 77d: athrow
      // 77e: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 783: checkcast sakura/util/LyricLine
      // 786: getfield sakura/util/LyricLine.longVal2 J
      // 789: lconst_0
      // 78a: lcmp
      // 78b: goto 792
      // 78e: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 791: athrow
      // 792: ifle 7b1
      // 795: aload 12
      // 797: astore 20
      // 799: aload 17
      // 79b: aload 1
      // 79c: ifnull 7ab
      // 79f: ifnull 7ae
      // 7a2: goto 7a9
      // 7a5: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 7a8: athrow
      // 7a9: aload 17
      // 7ab: invokevirtual java/io/InputStream.close ()V
      // 7ae: aload 20
      // 7b0: areturn
      // 7b1: aload 17
      // 7b3: aload 1
      // 7b4: ifnull 7c3
      // 7b7: ifnull 7ef
      // 7ba: goto 7c1
      // 7bd: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 7c0: athrow
      // 7c1: aload 17
      // 7c3: invokevirtual java/io/InputStream.close ()V
      // 7c6: goto 7ef
      // 7c9: astore 18
      // 7cb: aload 17
      // 7cd: aload 1
      // 7ce: ifnull 7dd
      // 7d1: ifnull 7ec
      // 7d4: goto 7db
      // 7d7: invokestatic sakura/util/LyricsLookupService.fn6 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 7da: athrow
      // 7db: aload 17
      // 7dd: invokevirtual java/io/InputStream.close ()V
      // 7e0: goto 7ec
      // 7e3: astore 19
      // 7e5: aload 18
      // 7e7: aload 19
      // 7e9: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 7ec: aload 18
      // 7ee: athrow
      // 7ef: goto 7ff
      // 7f2: astore 15
      // 7f4: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 7f7: invokevirtual java/lang/Thread.interrupt ()V
      // 7fa: goto 803
      // 7fd: astore 15
      // 7ff: aload 1
      // 800: ifnonnull 13c
      // 803: aload 12
      // 805: areturn
      return list1;
   }

   public void fn6(int var1) {
      int[] var2 = UtilHelper3_2.fn69();
      String var10000 = this.str2;
      if (var2 != null) {
         if (this.str2 == null) {
            return;
         }

         var10000 = this.str2;
      }

      int var3 = LyricTimingStore.fn1(var10000, var1);
      class_310 var4 = class_310.method_1551();
      class_746 var5 = var4.field_1724;
      if (var2 != null) {
         if (var4.field_1724 == null) {
            return;
         }

         var5 = var4.field_1724;
      }

      String var6;
      int var10001;
      label24: {
         var10001 = Math.abs(var3);
         int var10002 = var3;
         if (var2 != null) {
            if (var3 < 0) {
               var6 = "later";
               break label24;
            }

            var10002 = var3;
         }

         var6 = var10002 > 0 ? "earlier" : "";
      }

      var5.method_7353(class_2561.method_43470("Song timing: " + var10001 + " ms " + var6), true);
   }

   public List<LyricLine> fn31() {
      int[] var1 = UtilHelper3_2.fn69();
      LyricsLookupService var10000 = this;
      if (var1 != null) {
         if (this.field6 == null) {
            return List.of();
         }

         var10000 = this;
      }

      if (var1 == null) {
         return var10000.list3;
      } else if (var10000.list3 != list1) {
         var10000 = this;
         if (var1 != null) {
            if (this.list3 == list2) {
               return List.of();
            }

            var10000 = this;
         }

         return var10000.list3;
      } else {
         return List.of();
      }
   }

   public long fn32() {
      int[] var1 = UtilHelper3_2.fn69();
      LyricsLookupService var10000 = this;
      if (var1 != null) {
         if (this.field6 == null) {
            return 0L;
         }

         var10000 = this;
      }

      return var10000.fn7(0);
   }

   private long fn7(int var1) {
      return this.field6.fn53() + var1 + LyricTimingStore.fn13(this.str2);
   }

   public void fn33() {
      this.field6 = null;
      this.str2 = null;
      this.field7 = null;
      this.list3 = list2;
      this.intVal1 = -1;
      this.str1 = null;
   }

   public void fn34() {
      String var8 = null;
      LyricsLookupService var6;
      label87: {
         SystemMediaBridge.fn42();
         int[] var10000 = UtilHelper3_2.fn69();
         UtilHelper9 var2 = SystemMediaBridge.fn38();
         int[] var1 = var10000;
         UtilHelper9 var5 = var2;
         if (var1 != null) {
            if (!var2.fn54()) {
               this.fn33();
               this.str1 = SystemMediaBridge.fn39();
               if (var1 != null) {
                  return;
               }
            }

            var6 = this;
            if (var1 == null) {
               break label87;
            }

            var5 = this.field6;
         }

         if (var5 != var2) {
            label69: {
               label84: {
                  label67: {
                     UtilHelper9 var7 = this.field6;
                     if (var1 != null) {
                        if (this.field6 != null) {
                           var8 = this.field6.fn61();
                           if (var1 == null) {
                              break label67;
                           }

                           if (var8.equals(var2.fn61())) {
                              var8 = this.field6.fn62();
                              if (var1 == null) {
                                 break label67;
                              }

                              if (var8.equals(var2.fn62())) {
                                 var8 = this.field6.str4;
                                 if (var1 == null) {
                                    break label67;
                                 }

                                 if (this.field6.str4.equals(var2.str4)) {
                                    var6 = this;
                                    if (var1 == null) {
                                       break label69;
                                    }

                                    if (Math.abs(this.field6.fn65() - var2.fn65()) <= 2L) {
                                       break label84;
                                    }
                                 }
                              }
                           }
                        }

                        this.fn33();
                        var7 = var2;
                     }

                     var8 = fn4(var7.fn62());
                  }

                  CompletableFuture var10 = null;
                  label48: {
                     String var3 = var8;
                     UtilRecord1 var4 = new UtilRecord1(fn4(var2.fn61()), var3.equalsIgnoreCase("unknown artist") ? "" : var3, var2.str4, var2.fn52());
                     this.str2 = LyricTimingStore.fn4(var4);
                     if (var1 != null) {
                        if (var4.str1().isBlank()) {
                           var10 = CompletableFuture.completedFuture(list1);
                           break label48;
                        }

                        var10 = map1.computeIfAbsent(
                           var4, var0 -> CompletableFuture.<List<LyricLine>>supplyAsync(() -> fn1(var0)).exceptionally(var0x -> list1)
                        );
                     }

                     var10 = var10;
                  }

                  this.field7 = var10;
               }

               var6 = this;
            }

            var6.field6 = var2;
         }

         var6 = this;
      }

      var6.list3 = this.field7.getNow(list2);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public LyricLine fn8(int var1) {
      LyricsLookupService var15 = null;
      long var17 = 0;
      int var18 = 0;
      List<LyricLine> var10 = null;
      int var14 = 0;
      int[] var2 = UtilHelper3_2.fn69();
      LyricsLookupService var10000 = this;
      if (var2 != null) {
         if (this.field6 == null) {
            return null;
         }

         var10000 = this;
      }

      label156: {
         label157: {
            var10 = var10000.list3;
            List var10001 = list2;
            if (var2 != null) {
               if (var10000.list3 == list2) {
                  return null;
               }

               var10 = this.list3;
               if (var2 == null) {
                  break label157;
               }

               var10001 = list1;
            }

            if (var10 == var10001) {
               return null;
            }

            var10000 = this;
            if (var2 == null) {
               break label156;
            }

            var10 = this.list3;
         }

         if (var10.size() < 2) {
            return null;
         }

         var10000 = this;
      }

      long var3 = var10000.fn7(var1);

      label159: {
         label160: {
            label128:
            while (true) {
               int var12;
               if (this.intVal1 + 1 < this.list3.size()) {
                  long var20;
                  var12 = (var20 = this.list3.get(this.intVal1 + 1).longVal1 - var3) == 0L ? 0 : (var20 < 0L ? -1 : 1);
                  if (var2 != null && var2 != null) {
                     if (var12 <= 0) {
                        this.intVal1++;
                        if (var2 != null) {
                           continue;
                        }
                     }

                     var12 = this.intVal1;
                  }
               } else {
                  var12 = this.intVal1;
               }

               while (var12 >= 0) {
                  var10000 = this;
                  if (var2 != null) {
                     var14 = this.intVal1;
                     if (var2 == null) {
                        break label160;
                     }

                     if (this.intVal1 < this.list3.size()) {
                        long var21;
                        var14 = (var21 = this.list3.get(this.intVal1).longVal1 - var3) == 0L ? 0 : (var21 < 0L ? -1 : 1);
                        if (var2 == null) {
                           break label160;
                        }

                        if (var14 <= 0) {
                           break label128;
                        }
                     }

                     var10000 = this;
                  }

                  var10000.intVal1--;
                  if (var2 == null) {
                     break label128;
                  }

                  var12 = this.intVal1;
               }

               var15 = this;
               if (var2 == null) {
                  break label159;
               }

               var14 = this.intVal1;
               break label160;
            }

            var15 = this;
            if (var2 == null) {
               break label159;
            }

            var14 = this.intVal1;
         }

         if (var14 < 0) {
            return null;
         }

      }

      LyricLine var5;
      label94: {
         var5 = this.list3.get(this.intVal1);
         this.longVal1 = var3 - var5.longVal1;
         var10000 = this;
         if (var2 != null) {
            if (this.intVal1 + 1 < this.list3.size()) {
               var17 = this.list3.get(this.intVal1 + 1).longVal1;
               break label94;
            }

            var10000 = this;
         }

         var17 = var10000.field6.fn65() * 1000L;
      }

      long var6 = var17 - var5.longVal1;
      this.longVal2 = var5.fn1(var6);
      long var22;
      var18 = (var22 = var5.longVal2 - 0L) == 0L ? 0 : (var22 < 0L ? -1 : 1);
      label86:
      if (var2 != null) {
         if (var18 == 0) {
            long[] var8 = LrcParser.fn1(this.list3, this.intVal1);
            var18 = var8.length;
            if (var2 == null) {
               break label86;
            }

            if (var18 == var5.arr3.length + 1) {
               this.longVal2 = Math.max(1L, var8[var8.length - 1] - var5.longVal1);
               int var9 = 0;

               while (var9 < var5.arr3.length) {
                  var5.arr3[var9] = (float)(var8[var9 + 1] - var5.longVal1) / (float)this.longVal2;
                  var9++;
                  if (var2 == null) {
                     return null;
                  }

                  if (var2 == null) {
                     break;
                  }
               }
            }
         }

         long var23;
         var18 = (var23 = this.longVal1 - Math.max(8500L, this.longVal2)) == 0L ? 0 : (var23 < 0L ? -1 : 1);
      }

      if (var2 != null) {
         if (var18 > 0) {
            return null;
         }

         if (var2 == null) {
            return var5;
         }

         var18 = ((var5.str1.equals("…")) ? 1 : 0);
      }

      return var18 == 0 ? var5 : null;
   }

   public boolean fn35() {
      int[] var1 = UtilHelper3_2.fn69();
      LyricsLookupService var10000 = this;
      if (var1 != null) {
         if (this.field6 != null) {
            return true;
         }

         var10000 = this;
      }

      String var2 = var10000.str1;
      if (var1 != null) {
         if (var10000.str1 == null) {
            return false;
         }

         var2 = this.str1;
      }

      boolean var3 = var2.startsWith("Allow");
      return var1 == null ? var3 : var3;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void fn1(class_332 var1, float var2, float var3, float var4, float var5, int var6, int var7, boolean var8, boolean var9) {
      long var45 = 0;
      int var42 = 0;
      boolean var46 = false;
      float var11 = var2 + var4 / 2.0F;
      float var12 = var3 + var5 / 2.0F;
      int[] var10000 = UtilHelper3_2.fn69();
      float var13 = var4 - 36.0F;
      int[] var10 = var10000;
      LyricsLookupService var39 = this;
      if (var10 != null) {
         if (this.field6 == null) {
            ConfigHelper1.fn3(var1, "Allow music access in macOS System Settings", var11, var12 - 5.0F, 6.0F, -1, true);
            ConfigHelper1.fn3(var1, "Privacy & Security > Automation", var11, var12 + 5.0F, 6.0F, -1, false);
            if (var10 != null) {
               return;
            }
         }

         var39 = this;
      }

      long var14 = var39.fn7(var7);

      label376: {
         label377: {
            label363:
            while (true) {
               int var40;
               if (this.intVal1 + 1 < this.list3.size()) {
                  long var47;
                  var40 = (var47 = this.list3.get(this.intVal1 + 1).longVal1 - var14) == 0L ? 0 : (var47 < 0L ? -1 : 1);
                  if (var10 != null && var10 != null) {
                     if (var40 <= 0) {
                        this.intVal1++;
                        if (var10 != null) {
                           continue;
                        }
                     }

                     var40 = this.intVal1;
                  }
               } else {
                  var40 = this.intVal1;
               }

               while (var40 >= 0) {
                  LyricsLookupService var41 = this;
                  if (var10 != null) {
                     var42 = this.intVal1;
                     if (var10 == null) {
                        break label377;
                     }

                     if (this.intVal1 < this.list3.size()) {
                        long var48;
                        var42 = (var48 = this.list3.get(this.intVal1).longVal1 - var14) == 0L ? 0 : (var48 < 0L ? -1 : 1);
                        if (var10 == null) {
                           break label377;
                        }

                        if (var42 <= 0) {
                           break label363;
                        }
                     }

                     var41 = this;
                  }

                  var41.intVal1--;
                  if (var10 == null) {
                     break label363;
                  }

                  var40 = this.intVal1;
               }

               if (var10 == null) {
                  break label376;
               }

               var42 = this.intVal1;
               break label377;
            }

            if (var10 == null) {
               break label376;
            }

            var42 = this.intVal1;
         }

         if (var42 < 0) {
            ConfigHelper1.fn3(var1, "…", var11, var12, 8.0F, var6, true);
            if (var10 != null) {
               return;
            }
         }

      }

      LyricLine var16;
      long var17;
      label325: {
         var16 = this.list3.get(this.intVal1);
         var17 = var14 - var16.longVal1;
         if (var10 != null) {
            if (this.intVal1 + 1 >= this.list3.size()) {
               var45 = Math.max(1000L, this.field6.fn65() * 1000L - var16.longVal1);
               break label325;
            }

         }

         var45 = this.list3.get(this.intVal1 + 1).longVal1 - var16.longVal1;
      }

      long var19;
      float var21;
      var19 = var45;
      var21 = Math.min(1.0F, (float)var17 / 220.0F);
      var12 += 2.0F * (1.0F - var21);
      var46 = var9;
      label318:
      if (var10 != null) {
         if (!var9) {
            var46 = (this.intVal1 != 0);
            if (var10 != null) {
               if (this.intVal1 > 0) {
                  fn1(var1, this.list3.get(this.intVal1 - 1), var11, var12 - 11.0F, var13);
               }

               var46 = (this.intVal1 + 1 != 0);
            }

            if (var10 == null) {
               break label318;
            }

            if (((var46 ? 1 : 0)) < this.list3.size()) {
               fn1(var1, this.list3.get(this.intVal1 + 1), var11, var12 + 11.0F, var13);
            }
         }

         long var49;
         var46 = (((var49 = var17 - Math.max(8500L, var16.longVal2)) == 0L ? 0 : (var49 < 0L ? -1 : 1)) != 0);
      }

      label310: {
         if (var10 != null) {
            if (((var46 ? 1 : 0)) <= 0) {
               break label310;
            }

            var46 = ((this.list3.size()) != 0);
         }

         if (((var46 ? 1 : 0)) > 1) {
            ConfigHelper1.fn3(var1, "…", var11, var12, 7.0F, var6, true);
            if (var10 != null) {
               return;
            }
         }
      }

      var16.fn1(var13);
      ConfigHelper1.fn48(0.45F + 0.55F * var21);
      boolean var27 = false /* VF: Semaphore variable */;

      try {
         var27 = true;
         int var10005 = ((var8) ? 1 : 0);
         if (var10 != null) {
            var10005 = var8 ? -3093544 : var6;
         }

         ConfigHelper1.fn3(var1, var16.str1, var11, var12, var16.floatVal2, var10005, true);
         if (var10 == null) {
            var27 = false;
            return;
         }

         if (var8) {
            float var22 = var16.fn2((float)var17 / (float)var16.fn1(var19));
            if (var10 == null) {
               var27 = false;
               return;
            }

            if (var22 > 0.0F) {
               ConfigHelper1.fn3(var1, var11 - var16.floatVal3 / 2.0F, var12 - 6.0F, var22, 12.0F);

               try {
                  ConfigHelper1.fn3(var1, var16.str1, var11, var12, var16.floatVal2, var6, true);
               } finally {
                  ConfigHelper1.fn9(var1);
               }

               var27 = false;
            } else {
               var27 = false;
            }
         } else {
            var27 = false;
         }
      } finally {
         if (var27) {
            ConfigHelper1.fn619();
         }
      }

      ConfigHelper1.fn619();
   }

   public static void fn1(class_332 var0, LyricLine var1, float var2, float var3, float var4) {
      var1.fn1(var4);
      ConfigHelper1.fn3(var0, var1.str1, var2, var3, Math.min(6.0F, var1.floatVal2), -1828716545, false);
   }

   private static Throwable fn6(Throwable var0) {
      return var0;
   }
}
