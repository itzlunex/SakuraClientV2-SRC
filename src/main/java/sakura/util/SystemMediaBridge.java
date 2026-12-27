package sakura.util;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;

public final class SystemMediaBridge {
   private static String str1;
   private static boolean flag1;
   private static boolean flag2;
   private static boolean flag3;
   private static volatile UtilHelper9 field1;
   private static volatile String str2;
   private static volatile Thread field2;
   private static volatile Process field3;
   private static volatile int intVal1;
   private static long longVal1;
   private static volatile boolean flag4;
   private static volatile boolean flag5;
   private static int intVal2;
   private static volatile boolean flag6;
   private static volatile boolean flag7;
   private static int intVal3;
   private static ArrayBlockingQueue<String> field4;
   private static String[] arr1;
   private static String[] arr2;
   private static long[] arr3;
   private static Long[] arr4;

   private SystemMediaBridge() {
   }

   private static UtilHelper9 fn37() {
      return new UtilHelper9(flag3, false, false, false, "", "", "", 0L, 0L);
   }

   public static UtilHelper9 fn38() {
      return field1;
   }

   public static String fn39() {
      int[] var0 = UtilHelper3_2.fn69();
      boolean var10000 = flag4;
      if (var0 != null) {
         if (flag4) {
            return str2;
         }

         var10000 = flag6;
      }

      if (var0 != null) {
         if (var10000) {
            return str2;
         }

         var10000 = flag7;
      }

      return !var10000 ? "System media is off: enable Allow System Media" : str2;
   }

   public static synchronized void fn2(boolean var0) {
      int[] var1 = UtilHelper3_2.fn69();
      int var10000 = ((flag4) ? 1 : 0);
      if (var1 != null) {
         if (flag4 == var0) {
            return;
         }

         flag4 = var0;
         var10000 = ((flag4) ? 1 : 0);
      }

      label46:
      if (var1 != null) {
         if (var10000 == 0) {
            var10000 = ((flag6) ? 1 : 0);
            if (var1 == null) {
               break label46;
            }

            if (!flag6) {
               var10000 = ((flag7) ? 1 : 0);
               if (var1 == null) {
                  break label46;
               }

               if (!flag7) {
                  fn46();
                  if (var1 != null) {
                     return;
                  }
               }
            }
         }

         var10000 = intVal1;
      }

      if (var10000 > 0) {
         fn44();
      }
   }

   public static synchronized void fn3(boolean var0) {
      int[] var1 = UtilHelper3_2.fn69();
      int var10000 = ((flag5) ? 1 : 0);
      if (var1 != null) {
         if (flag5 == var0) {
            return;
         }

         flag5 = var0;
         fn46();
         var10000 = ((flag4) ? 1 : 0);
      }

      label41:
      if (var1 != null) {
         if (var10000 == 0) {
            var10000 = ((flag6) ? 1 : 0);
            if (var1 == null) {
               break label41;
            }

            if (!flag6) {
               var10000 = ((flag7) ? 1 : 0);
               if (var1 == null) {
                  break label41;
               }

               if (!flag7) {
                  return;
               }
            }
         }

         var10000 = intVal1;
      }

      if (var10000 > 0) {
         fn44();
      }
   }

   public static synchronized void fn40() {
      intVal1++;
      fn44();
   }

   public static synchronized void fn41() {
      int[] var0 = UtilHelper3_2.fn69();
      int var10000 = intVal1;
      if (var0 != null) {
         if (intVal1 > 0) {
            intVal1--;
         }

         var10000 = intVal1;
      }

      if (var10000 == 0) {
         fn46();
      }
   }

   public static synchronized void fn42() {
      if (intVal1 > 0) {
         fn44();
      }
   }

   public static synchronized void fn43() {
      flag7 = false;
      flag6 = false;
      intVal1 = 0;
      fn46();
   }

   private static void fn44() {
      boolean var10000;
      int[] var0 = UtilHelper3_2.fn69();
      var10000 = flag4;
      label43:
      if (var0 != null) {
         if (!flag4) {
            var10000 = flag6;
            if (var0 == null) {
               break label43;
            }

            if (!flag6) {
               var10000 = flag7;
               if (var0 == null) {
                  break label43;
               }

               if (!flag7) {
                  return;
               }
            }
         }

         var10000 = flag3;
      }

      if (var10000 && field2 == null && System.nanoTime() >= longVal1) {
         Thread var1 = new Thread(SystemMediaBridge::fn47, "sakura-system-media");
         var1.setDaemon(true);
         field2 = var1;
         var1.start();
      }
   }

   private static boolean fn45() {
      int[] var0 = UtilHelper3_2.fn69();
      if (intVal1 > 0) {
         Thread var10000 = field2;
         if (var0 != null) {
            if (field2 != Thread.currentThread()) {
               return false;
            }

            var10000 = Thread.currentThread();
         }

         boolean var1 = var10000.isInterrupted();
         if (var0 == null) {
            return var1;
         }

         if (!var1) {
            return true;
         }
      }

      return false;
   }

   private static void fn46() {
      Thread var1 = field2;
      field2 = null;
      Process var2 = field3;
      int[] var10000 = UtilHelper3_2.fn69();
      field3 = null;
      int[] var0 = var10000;
      if (var0 != null && var2 != null) {
         var2.destroyForcibly();
      }

      label22: {
         Thread var3 = var1;
         if (var0 != null) {
            if (var1 == null) {
               break label22;
            }

            var3 = var1;
         }

         var3.interrupt();
      }

      field1 = fn37();
      longVal1 = 0L;
   }

   public static synchronized void fn4(boolean var0) {
      int[] var1 = UtilHelper3_2.fn69();
      boolean var10000 = flag7;
      if (var1 != null) {
         if (flag7 == var0) {
            return;
         }

         flag7 = var0;
         var10000 = var0;
      }

      if (var1 != null) {
         if (var10000) {
            fn40();
            if (var1 != null) {
               return;
            }
         }

         fn41();
         var10000 = flag4;
      }

      if (var1 != null) {
         if (var10000) {
            return;
         }

         var10000 = flag6;
      }

      if (!var10000) {
         fn46();
      }
   }

   public static synchronized void fn5(boolean var0) {
      int[] var1 = UtilHelper3_2.fn69();
      boolean var10000 = flag6;
      if (var1 != null) {
         if (flag6 == var0) {
            return;
         }

         flag6 = var0;
         var10000 = var0;
      }

      if (var1 != null) {
         if (var10000) {
            fn40();
            if (var1 != null) {
               return;
            }
         }

         fn41();
         var10000 = flag4;
      }

      if (var1 != null) {
         if (var10000) {
            return;
         }

         var10000 = flag7;
      }

      if (!var10000) {
         fn46();
      }
   }

   public static boolean fn14(String var0) {
      int[] var1 = UtilHelper3_2.fn69();
      if (field3 != null) {
         boolean var10000 = var0.matches("next|previous|playpause|seek [0-9]{1,9}");
         if (var1 != null) {
            if (!var10000) {
               return false;
            }

            var10000 = field4.offer(var0);
         }

         if (var1 == null) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   private static void fn47() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/util/UtilHelper3_2.fn69 ()[I
      // 003: aconst_null
      // 004: astore 1
      // 005: astore 0
      // 006: getstatic sakura/util/SystemMediaBridge.flag1 Z
      // 009: aload 0
      // 00a: ifnull 023
      // 00d: ifeq 020
      // 010: goto 017
      // 013: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 016: athrow
      // 017: ldc "/sakurabridge/now-playing.js"
      // 019: goto 031
      // 01c: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 01f: athrow
      // 020: getstatic sakura/util/SystemMediaBridge.flag5 Z
      // 023: ifeq 02f
      // 026: ldc "/sakurabridge/now-playing-all.ps1"
      // 028: goto 031
      // 02b: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 02e: athrow
      // 02f: ldc "/sakurabridge/now-playing.ps1"
      // 031: astore 2
      // 032: new java/lang/String
      // 035: dup
      // 036: aload 2
      // 037: invokestatic sakura/hud/HudHelper3.fn2 (Ljava/lang/String;)[B
      // 03a: getstatic java/nio/charset/StandardCharsets.UTF_8 Ljava/nio/charset/Charset;
      // 03d: invokespecial java/lang/String.<init> ([BLjava/nio/charset/Charset;)V
      // 040: astore 3
      // 041: getstatic sakura/util/SystemMediaBridge.flag1 Z
      // 044: ifeq 071
      // 047: new java/lang/ProcessBuilder
      // 04a: dup
      // 04b: bipush 5
      // 04c: anewarray 100
      // 04f: dup
      // 050: bipush 0
      // 051: ldc "/usr/bin/osascript"
      // 053: aastore
      // 054: dup
      // 055: bipush 1
      // 056: ldc "-l"
      // 058: aastore
      // 059: dup
      // 05a: bipush 2
      // 05b: ldc "JavaScript"
      // 05d: aastore
      // 05e: dup
      // 05f: bipush 3
      // 060: ldc "-e"
      // 062: aastore
      // 063: dup
      // 064: bipush 4
      // 065: aload 3
      // 066: aastore
      // 067: invokespecial java/lang/ProcessBuilder.<init> ([Ljava/lang/String;)V
      // 06a: goto 0a0
      // 06d: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 070: athrow
      // 071: new java/lang/ProcessBuilder
      // 074: dup
      // 075: bipush 5
      // 076: anewarray 100
      // 079: dup
      // 07a: bipush 0
      // 07b: ldc "powershell.exe"
      // 07d: aastore
      // 07e: dup
      // 07f: bipush 1
      // 080: ldc "-NoProfile"
      // 082: aastore
      // 083: dup
      // 084: bipush 2
      // 085: ldc "-NonInteractive"
      // 087: aastore
      // 088: dup
      // 089: bipush 3
      // 08a: ldc "-EncodedCommand"
      // 08c: aastore
      // 08d: dup
      // 08e: bipush 4
      // 08f: invokestatic java/util/Base64.getEncoder ()Ljava/util/Base64$Encoder;
      // 092: aload 3
      // 093: getstatic java/nio/charset/StandardCharsets.UTF_16LE Ljava/nio/charset/Charset;
      // 096: invokevirtual java/lang/String.getBytes (Ljava/nio/charset/Charset;)[B
      // 099: invokevirtual java/util/Base64$Encoder.encodeToString ([B)Ljava/lang/String;
      // 09c: aastore
      // 09d: invokespecial java/lang/ProcessBuilder.<init> ([Ljava/lang/String;)V
      // 0a0: astore 4
      // 0a2: aload 4
      // 0a4: getstatic java/lang/ProcessBuilder$Redirect.DISCARD Ljava/lang/ProcessBuilder$Redirect;
      // 0a7: invokevirtual java/lang/ProcessBuilder.redirectError (Ljava/lang/ProcessBuilder$Redirect;)Ljava/lang/ProcessBuilder;
      // 0aa: invokevirtual java/lang/ProcessBuilder.start ()Ljava/lang/Process;
      // 0ad: astore 1
      // 0ae: ldc sakura/util/SystemMediaBridge
      // 0b0: dup
      // 0b1: astore 5
      // 0b3: monitorenter
      // 0b4: aload 0
      // 0b5: ifnull 129
      // 0b8: invokestatic sakura/util/SystemMediaBridge.fn45 ()Z
      // 0bb: ifne 11c
      // 0be: aload 5
      // 0c0: aload 0
      // 0c1: ifnull 0d7
      // 0c4: goto 0cb
      // 0c7: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ca: athrow
      // 0cb: monitorexit
      // 0cc: aload 1
      // 0cd: ifnull 0d5
      // 0d0: aload 1
      // 0d1: invokevirtual java/lang/Process.destroyForcibly ()Ljava/lang/Process;
      // 0d4: pop
      // 0d5: ldc sakura/util/SystemMediaBridge
      // 0d7: dup
      // 0d8: astore 6
      // 0da: monitorenter
      // 0db: aload 0
      // 0dc: ifnull 110
      // 0df: getstatic sakura/util/SystemMediaBridge.field2 Ljava/lang/Thread;
      // 0e2: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 0e5: if_acmpne 10d
      // 0e8: aconst_null
      // 0e9: putstatic sakura/util/SystemMediaBridge.field2 Ljava/lang/Thread;
      // 0ec: aconst_null
      // 0ed: putstatic sakura/util/SystemMediaBridge.field3 Ljava/lang/Process;
      // 0f0: invokestatic java/lang/System.nanoTime ()J
      // 0f3: lconst_1
      // 0f4: getstatic sakura/util/SystemMediaBridge.intVal3 I
      // 0f7: lshl
      // 0f8: ldc2_w 1000000000
      // 0fb: lmul
      // 0fc: ladd
      // 0fd: putstatic sakura/util/SystemMediaBridge.longVal1 J
      // 100: invokestatic sakura/util/SystemMediaBridge.fn37 ()Lsakura/util/UtilHelper9;
      // 103: putstatic sakura/util/SystemMediaBridge.field1 Lsakura/util/UtilHelper9;
      // 106: goto 10d
      // 109: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 10c: athrow
      // 10d: aload 6
      // 10f: monitorexit
      // 110: goto 11b
      // 113: astore 7
      // 115: aload 6
      // 117: monitorexit
      // 118: aload 7
      // 11a: athrow
      // 11b: return
      // 11c: aload 1
      // 11d: putstatic sakura/util/SystemMediaBridge.field3 Ljava/lang/Process;
      // 120: getstatic sakura/util/SystemMediaBridge.field4 Ljava/util/concurrent/ArrayBlockingQueue;
      // 123: invokevirtual java/util/concurrent/ArrayBlockingQueue.clear ()V
      // 126: aload 5
      // 128: monitorexit
      // 129: goto 134
      // 12c: astore 8
      // 12e: aload 5
      // 130: monitorexit
      // 131: aload 8
      // 133: athrow
      // 134: aload 1
      // 135: getstatic java/nio/charset/StandardCharsets.UTF_8 Ljava/nio/charset/Charset;
      // 138: invokevirtual java/lang/Process.inputReader (Ljava/nio/charset/Charset;)Ljava/io/BufferedReader;
      // 13b: astore 5
      // 13d: aload 1
      // 13e: getstatic java/nio/charset/StandardCharsets.UTF_8 Ljava/nio/charset/Charset;
      // 141: invokevirtual java/lang/Process.outputWriter (Ljava/nio/charset/Charset;)Ljava/io/BufferedWriter;
      // 144: astore 6
      // 146: invokestatic sakura/util/SystemMediaBridge.fn45 ()Z
      // 149: ifeq 286
      // 14c: getstatic sakura/util/SystemMediaBridge.field4 Ljava/util/concurrent/ArrayBlockingQueue;
      // 14f: invokevirtual java/util/concurrent/ArrayBlockingQueue.poll ()Ljava/lang/Object;
      // 152: checkcast java/lang/String
      // 155: astore 7
      // 157: aload 0
      // 158: ifnull 29b
      // 15b: aload 0
      // 15c: ifnull 1a3
      // 15f: goto 166
      // 162: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 165: athrow
      // 166: aload 7
      // 168: ifnull 196
      // 16b: goto 172
      // 16e: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 171: athrow
      // 172: aload 6
      // 174: aload 7
      // 176: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\n" ]
      // 17b: invokevirtual java/io/BufferedWriter.write (Ljava/lang/String;)V
      // 17e: sipush 14114
      // 181: aload 6
      // 183: invokevirtual java/io/BufferedWriter.flush ()V
      // 186: ldc2_w 6072142841260784299
      // 189: invokestatic sakura/util/SystemMediaBridge.fn2 (IJ)J
      // 18c: invokestatic java/lang/Thread.sleep (J)V
      // 18f: goto 196
      // 192: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 195: athrow
      // 196: aload 6
      // 198: ldc_w "poll\n"
      // 19b: invokevirtual java/io/BufferedWriter.write (Ljava/lang/String;)V
      // 19e: aload 6
      // 1a0: invokevirtual java/io/BufferedWriter.flush ()V
      // 1a3: invokestatic java/lang/System.nanoTime ()J
      // 1a6: ldc2_w 9000000000
      // 1a9: ladd
      // 1aa: lstore 8
      // 1ac: aload 5
      // 1ae: invokevirtual java/io/BufferedReader.ready ()Z
      // 1b1: ifne 1fd
      // 1b4: aload 1
      // 1b5: invokevirtual java/lang/Process.isAlive ()Z
      // 1b8: aload 0
      // 1b9: ifnull 20d
      // 1bc: aload 0
      // 1bd: ifnull 20d
      // 1c0: goto 1c7
      // 1c3: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1c6: athrow
      // 1c7: ifeq 1fd
      // 1ca: goto 1d1
      // 1cd: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1d0: athrow
      // 1d1: invokestatic java/lang/System.nanoTime ()J
      // 1d4: lload 8
      // 1d6: lcmp
      // 1d7: aload 0
      // 1d8: ifnull 20d
      // 1db: goto 1e2
      // 1de: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1e1: athrow
      // 1e2: ifge 1fd
      // 1e5: goto 1ec
      // 1e8: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1eb: athrow
      // 1ec: ldc2_w 25
      // 1ef: invokestatic java/lang/Thread.sleep (J)V
      // 1f2: aload 0
      // 1f3: ifnonnull 1ac
      // 1f6: goto 1fd
      // 1f9: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1fc: athrow
      // 1fd: aload 5
      // 1ff: aload 0
      // 200: ifnull 221
      // 203: invokevirtual java/io/BufferedReader.ready ()Z
      // 206: goto 20d
      // 209: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 20c: athrow
      // 20d: ifne 21f
      // 210: new java/io/IOException
      // 213: dup
      // 214: ldc_w "Media timeout"
      // 217: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 21a: athrow
      // 21b: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 21e: athrow
      // 21f: aload 5
      // 221: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
      // 224: astore 10
      // 226: aload 10
      // 228: aload 0
      // 229: ifnull 238
      // 22c: ifnull 24c
      // 22f: goto 236
      // 232: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 235: athrow
      // 236: aload 10
      // 238: invokevirtual java/lang/String.length ()I
      // 23b: aload 0
      // 23c: ifnull 25e
      // 23f: ldc_w 2900000
      // 242: if_icmple 25b
      // 245: goto 24c
      // 248: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 24b: athrow
      // 24c: new java/io/IOException
      // 24f: dup
      // 250: ldc_w "Invalid media response"
      // 253: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 256: athrow
      // 257: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 25a: athrow
      // 25b: invokestatic sakura/util/SystemMediaBridge.fn45 ()Z
      // 25e: aload 0
      // 25f: ifnull 279
      // 262: ifeq 27c
      // 265: goto 26c
      // 268: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 26b: athrow
      // 26c: aload 10
      // 26e: invokestatic sakura/util/SystemMediaBridge.fn15 (Ljava/lang/String;)V
      // 271: bipush 0
      // 272: goto 279
      // 275: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 278: athrow
      // 279: putstatic sakura/util/SystemMediaBridge.intVal3 I
      // 27c: ldc2_w 640
      // 27f: invokestatic java/lang/Thread.sleep (J)V
      // 282: aload 0
      // 283: ifnonnull 146
      // 286: aload 6
      // 288: aload 0
      // 289: ifnull 298
      // 28c: ifnull 29b
      // 28f: goto 296
      // 292: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 295: athrow
      // 296: aload 6
      // 298: invokevirtual java/io/BufferedWriter.close ()V
      // 29b: aload 5
      // 29d: aload 0
      // 29e: ifnull 2ad
      // 2a1: ifnull 2b0
      // 2a4: goto 2ab
      // 2a7: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2aa: athrow
      // 2ab: aload 5
      // 2ad: invokevirtual java/io/BufferedReader.close ()V
      // 2b0: aload 1
      // 2b1: aload 0
      // 2b2: ifnull 2ca
      // 2b5: ifnull 2cb
      // 2b8: goto 2bf
      // 2bb: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2be: athrow
      // 2bf: aload 1
      // 2c0: invokevirtual java/lang/Process.destroyForcibly ()Ljava/lang/Process;
      // 2c3: goto 2ca
      // 2c6: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2c9: athrow
      // 2ca: pop
      // 2cb: ldc sakura/util/SystemMediaBridge
      // 2cd: dup
      // 2ce: astore 7
      // 2d0: monitorenter
      // 2d1: aload 0
      // 2d2: ifnull 306
      // 2d5: getstatic sakura/util/SystemMediaBridge.field2 Ljava/lang/Thread;
      // 2d8: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 2db: if_acmpne 303
      // 2de: aconst_null
      // 2df: putstatic sakura/util/SystemMediaBridge.field2 Ljava/lang/Thread;
      // 2e2: aconst_null
      // 2e3: putstatic sakura/util/SystemMediaBridge.field3 Ljava/lang/Process;
      // 2e6: invokestatic java/lang/System.nanoTime ()J
      // 2e9: lconst_1
      // 2ea: getstatic sakura/util/SystemMediaBridge.intVal3 I
      // 2ed: lshl
      // 2ee: ldc2_w 1000000000
      // 2f1: lmul
      // 2f2: ladd
      // 2f3: putstatic sakura/util/SystemMediaBridge.longVal1 J
      // 2f6: invokestatic sakura/util/SystemMediaBridge.fn37 ()Lsakura/util/UtilHelper9;
      // 2f9: putstatic sakura/util/SystemMediaBridge.field1 Lsakura/util/UtilHelper9;
      // 2fc: goto 303
      // 2ff: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 302: athrow
      // 303: aload 7
      // 305: monitorexit
      // 306: goto 311
      // 309: astore 11
      // 30b: aload 7
      // 30d: monitorexit
      // 30e: aload 11
      // 310: athrow
      // 311: return
      // 312: astore 7
      // 314: aload 6
      // 316: aload 0
      // 317: ifnull 326
      // 31a: ifnull 335
      // 31d: goto 324
      // 320: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 323: athrow
      // 324: aload 6
      // 326: invokevirtual java/io/BufferedWriter.close ()V
      // 329: goto 335
      // 32c: astore 8
      // 32e: aload 7
      // 330: aload 8
      // 332: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 335: aload 7
      // 337: athrow
      // 338: astore 6
      // 33a: aload 5
      // 33c: aload 0
      // 33d: ifnull 34c
      // 340: ifnull 35b
      // 343: goto 34a
      // 346: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 349: athrow
      // 34a: aload 5
      // 34c: invokevirtual java/io/BufferedReader.close ()V
      // 34f: goto 35b
      // 352: astore 7
      // 354: aload 6
      // 356: aload 7
      // 358: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 35b: aload 6
      // 35d: athrow
      // 35e: astore 2
      // 35f: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 362: invokevirtual java/lang/Thread.interrupt ()V
      // 365: goto 3ec
      // 368: astore 2
      // 369: invokestatic sakura/util/SystemMediaBridge.fn45 ()Z
      // 36c: aload 0
      // 36d: ifnull 391
      // 370: ifeq 3ec
      // 373: goto 37a
      // 376: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 379: athrow
      // 37a: ldc_w "Media connection unavailable"
      // 37d: putstatic sakura/util/SystemMediaBridge.str2 Ljava/lang/String;
      // 380: bipush 6
      // 382: getstatic sakura/util/SystemMediaBridge.intVal3 I
      // 385: bipush 1
      // 386: iadd
      // 387: invokestatic java/lang/Math.min (II)I
      // 38a: goto 391
      // 38d: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 390: athrow
      // 391: putstatic sakura/util/SystemMediaBridge.intVal3 I
      // 394: aload 1
      // 395: aload 0
      // 396: ifnull 3a7
      // 399: ifnull 3a8
      // 39c: aload 1
      // 39d: invokevirtual java/lang/Process.destroyForcibly ()Ljava/lang/Process;
      // 3a0: goto 3a7
      // 3a3: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3a6: athrow
      // 3a7: pop
      // 3a8: ldc sakura/util/SystemMediaBridge
      // 3aa: dup
      // 3ab: astore 3
      // 3ac: monitorenter
      // 3ad: aload 0
      // 3ae: ifnull 3e1
      // 3b1: getstatic sakura/util/SystemMediaBridge.field2 Ljava/lang/Thread;
      // 3b4: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 3b7: if_acmpne 3df
      // 3ba: aconst_null
      // 3bb: putstatic sakura/util/SystemMediaBridge.field2 Ljava/lang/Thread;
      // 3be: aconst_null
      // 3bf: putstatic sakura/util/SystemMediaBridge.field3 Ljava/lang/Process;
      // 3c2: invokestatic java/lang/System.nanoTime ()J
      // 3c5: lconst_1
      // 3c6: getstatic sakura/util/SystemMediaBridge.intVal3 I
      // 3c9: lshl
      // 3ca: ldc2_w 1000000000
      // 3cd: lmul
      // 3ce: ladd
      // 3cf: putstatic sakura/util/SystemMediaBridge.longVal1 J
      // 3d2: invokestatic sakura/util/SystemMediaBridge.fn37 ()Lsakura/util/UtilHelper9;
      // 3d5: putstatic sakura/util/SystemMediaBridge.field1 Lsakura/util/UtilHelper9;
      // 3d8: goto 3df
      // 3db: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3de: athrow
      // 3df: aload 3
      // 3e0: monitorexit
      // 3e1: goto 3eb
      // 3e4: astore 12
      // 3e6: aload 3
      // 3e7: monitorexit
      // 3e8: aload 12
      // 3ea: athrow
      // 3eb: return
      // 3ec: aload 1
      // 3ed: aload 0
      // 3ee: ifnull 406
      // 3f1: ifnull 407
      // 3f4: goto 3fb
      // 3f7: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3fa: athrow
      // 3fb: aload 1
      // 3fc: invokevirtual java/lang/Process.destroyForcibly ()Ljava/lang/Process;
      // 3ff: goto 406
      // 402: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 405: athrow
      // 406: pop
      // 407: ldc sakura/util/SystemMediaBridge
      // 409: dup
      // 40a: astore 2
      // 40b: monitorenter
      // 40c: aload 0
      // 40d: ifnull 440
      // 410: getstatic sakura/util/SystemMediaBridge.field2 Ljava/lang/Thread;
      // 413: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 416: if_acmpne 43e
      // 419: aconst_null
      // 41a: putstatic sakura/util/SystemMediaBridge.field2 Ljava/lang/Thread;
      // 41d: aconst_null
      // 41e: putstatic sakura/util/SystemMediaBridge.field3 Ljava/lang/Process;
      // 421: invokestatic java/lang/System.nanoTime ()J
      // 424: lconst_1
      // 425: getstatic sakura/util/SystemMediaBridge.intVal3 I
      // 428: lshl
      // 429: ldc2_w 1000000000
      // 42c: lmul
      // 42d: ladd
      // 42e: putstatic sakura/util/SystemMediaBridge.longVal1 J
      // 431: invokestatic sakura/util/SystemMediaBridge.fn37 ()Lsakura/util/UtilHelper9;
      // 434: putstatic sakura/util/SystemMediaBridge.field1 Lsakura/util/UtilHelper9;
      // 437: goto 43e
      // 43a: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 43d: athrow
      // 43e: aload 2
      // 43f: monitorexit
      // 440: goto 44a
      // 443: astore 13
      // 445: aload 2
      // 446: monitorexit
      // 447: aload 13
      // 449: athrow
      // 44a: goto 4b3
      // 44d: astore 14
      // 44f: aload 1
      // 450: aload 0
      // 451: ifnull 469
      // 454: ifnull 46a
      // 457: goto 45e
      // 45a: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 45d: athrow
      // 45e: aload 1
      // 45f: invokevirtual java/lang/Process.destroyForcibly ()Ljava/lang/Process;
      // 462: goto 469
      // 465: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 468: athrow
      // 469: pop
      // 46a: ldc sakura/util/SystemMediaBridge
      // 46c: dup
      // 46d: astore 15
      // 46f: monitorenter
      // 470: aload 0
      // 471: ifnull 4a5
      // 474: getstatic sakura/util/SystemMediaBridge.field2 Ljava/lang/Thread;
      // 477: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 47a: if_acmpne 4a2
      // 47d: aconst_null
      // 47e: putstatic sakura/util/SystemMediaBridge.field2 Ljava/lang/Thread;
      // 481: aconst_null
      // 482: putstatic sakura/util/SystemMediaBridge.field3 Ljava/lang/Process;
      // 485: invokestatic java/lang/System.nanoTime ()J
      // 488: lconst_1
      // 489: getstatic sakura/util/SystemMediaBridge.intVal3 I
      // 48c: lshl
      // 48d: ldc2_w 1000000000
      // 490: lmul
      // 491: ladd
      // 492: putstatic sakura/util/SystemMediaBridge.longVal1 J
      // 495: invokestatic sakura/util/SystemMediaBridge.fn37 ()Lsakura/util/UtilHelper9;
      // 498: putstatic sakura/util/SystemMediaBridge.field1 Lsakura/util/UtilHelper9;
      // 49b: goto 4a2
      // 49e: invokestatic sakura/util/SystemMediaBridge.fn7 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4a1: athrow
      // 4a2: aload 15
      // 4a4: monitorexit
      // 4a5: goto 4b0
      // 4a8: astore 16
      // 4aa: aload 15
      // 4ac: monitorexit
      // 4ad: aload 16
      // 4af: athrow
      // 4b0: aload 14
      // 4b2: athrow
      // 4b3: return
   }

   private static void fn15(String var0) {
      com.google.gson.JsonElement var22 = null;
      String var18 = null;
      boolean var14 = false;
      double var16 = 0.0;
      double var17 = 0.0;
      int[] var1 = UtilHelper3_2.fn69();

      try {
         JsonObject var2;
         String var3;
         int var10000;
         var2 = JsonParser.parseString(var0).getAsJsonObject();
         var3 = fn2(var2, "status").toLowerCase(Locale.ROOT);
         var10000 = (byte)((var3.equals("playing")) ? 1 : 0);
         label208:
         if (var1 != null) {
            if (var10000 == 0) {
               var10000 = (byte)((var3.equals("4")) ? 1 : 0);
               if (var1 == null) {
                  break label208;
               }

               if (var10000 == 0) {
                  var10000 = 0;
                  break label208;
               }
            }

            var10000 = 1;
         }

         byte var4;
         var4 = (byte)var10000;
         var14 = var3.equals("paused");
         label199:
         if (var1 != null) {
            if (!var14) {
               var14 = var3.equals("5");
               if (var1 == null) {
                  break label199;
               }

               if (!var14) {
                  var14 = false;
                  break label199;
               }
            }

            var14 = true;
         }

         boolean var5;
         label191: {
            double var10001;
            label190: {
               label189: {
                  var5 = var14;
                  double var6 = fn3(var2, "sampledAt");
                  var10000 = var4;
                  if (var1 != null) {
                     if (var4 == 0) {
                        break label189;
                     }

                     var16 = var6;
                     var10001 = 0.0;
                     if (var1 == null) {
                        break label190;
                     }

                     double var24;
                     var10000 = (byte)((byte)((var24 = var6 - 0.0) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1)));
                  }

                  if (var10000 > 0) {
                     var16 = (System.currentTimeMillis() - var6) / 1000.0;
                     var10001 = 0.0;
                     break label190;
                  }
               }

               var17 = 0.0;
               break label191;
            }

            var17 = Math.clamp(var16, var10001, 3.0);
         }

         UtilHelper9 var10;
         String var23;
         label173: {
            label172: {
               label171: {
                  double var8 = var17;
                  var10 = new UtilHelper9(
                     true,
                     var4 != 0 || var5,
                     (var4 != 0),
                     var5,
                     fn2(var2, "title"),
                     fn2(var2, "artist"),
                     fn2(var2, "app"),
                     fn3(var2, "pos") + var8,
                     fn3(var2, "end")
                  );
                  var10.str4 = fn2(var2, "album");
                  var18 = var10.fn61() + "|" + var10.fn62();
                  boolean var21 = var2.has("artwork");
                  if (var1 != null) {
                     if (!var21) {
                        break label171;
                     }

                     var22 = var2.get("artwork");
                     if (var1 == null) {
                        break label172;
                     }

                     var21 = var22.isJsonPrimitive();
                  }

                  if (var21) {
                     var22 = var2.get("artwork");
                     break label172;
                  }
               }

               var23 = "";
               break label173;
            }

            var23 = var22.getAsString();
         }

         MediaArtworkLoader.fn1(var18, var23);
         field1 = var10;
         byte var12 = -1;
         var10000 = (byte)((byte)(var3.hashCode()));
         label135:
         if (var1 != null) {
            switch (var10000) {
               case -493563858:
                  var10000 = (byte)((var3.equals("playing")) ? 1 : 0);
                  if (var1 == null) {
                     break label135;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var12 = 0;
                  if (var1 != null) {
                     break;
                  }
               case 52:
                  var10000 = (byte)((var3.equals("4")) ? 1 : 0);
                  if (var1 == null) {
                     break label135;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var12 = 1;
                  if (var1 != null) {
                     break;
                  }
               case -995321554:
                  var10000 = (byte)((var3.equals("paused")) ? 1 : 0);
                  if (var1 == null) {
                     break label135;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var12 = 2;
                  if (var1 != null) {
                     break;
                  }
               case 53:
                  var10000 = (byte)((var3.equals("5")) ? 1 : 0);
                  if (var1 == null) {
                     break label135;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var12 = 3;
                  if (var1 != null) {
                     break;
                  }
               case -1335395429:
                  var10000 = (byte)((var3.equals("denied")) ? 1 : 0);
                  if (var1 == null) {
                     break label135;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var12 = 4;
                  if (var1 != null) {
                     break;
                  }
               case 96784904:
                  var10000 = (byte)((var3.equals("error")) ? 1 : 0);
                  if (var1 == null) {
                     break label135;
                  }

                  if (var10000 != 0) {
                     var12 = 5;
                  }
            }

            var10000 = var12;
         }
         str2 = switch (var10000) {
            case 0, 1 -> "Playing";
            case 2, 3 -> "Paused";
            case 4 -> "Allow music access in macOS System Settings > Privacy & Security > Automation";
            case 5 -> "Could not read macOS media";
            default -> "Start music in Spotify or Apple Music";
         };
      } catch (RuntimeException var13) {
         field1 = fn37();
         str2 = fn1(-32686, 10443);
      }
   }

   private static String fn2(JsonObject var0, String var1) {
      com.google.gson.JsonElement var5 = null;
      int[] var2 = UtilHelper3_2.fn69();

      try {
         String var6;
         label35: {
            label34: {
               label33: {
                  boolean var10000 = var0.has(var1);
                  if (var2 != null) {
                     if (!var10000) {
                        break label33;
                     }

                     var5 = var0.get(var1);
                     if (var2 == null) {
                        break label34;
                     }

                     var10000 = var5.isJsonNull();
                  }

                  if (!var10000) {
                     var5 = var0.get(var1);
                     break label34;
                  }
               }

               var6 = "";
               break label35;
            }

            var6 = var5.getAsString();
         }

         String var3 = var6;
         return var3.substring(0, Math.min(512, var3.length()));
      } catch (RuntimeException var4) {
         return "";
      }
   }

   private static double fn3(JsonObject var0, String var1) {
      int[] var2 = UtilHelper3_2.fn69();

      try {
         double var3 = var0.get(var1).getAsDouble();
         double var10000 = var3;
         if (var2 != null) {
            var10000 = Double.isFinite(var3) ? Math.max(0.0, var3) : 0.0;
         }

         return var10000;
      } catch (RuntimeException var5) {
         return 0.0;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      long[] IllllllIlIlIIlIlll = null;
      char[] var46 = null;
      String[] var21 = new String[45];
      int var19 = 0;
      String var18 = "\u0083Ûa2º'·P²ÖT\u00963ë\u0004B6pñ\u0091q\u0085®IáØ\u000f\u0007w\u001e5\\\u0018\u0011ÈW\u0092\u0096TÁ×Ýê\nè!,Ã±o\u0007_b\u0097[*Ro\u0001q¥£ÿº\u001fuÄ\u0014\u0094%Ð#6¸Åð¶ç\u0090\u0007¿¬Q¿¶Ú\u0007\u000f\nõ8QÂ\u0087\u0087^RÓm\u009cÊ\u0005R\rÉQ&ëDß\u0089\u0094\u008e,\u001f0Ó\u001c\u0094\u0012\u008d\u00831Ò03O\u0015Nk²3ád\u0001;c\u001b\u0081mÉ\u0013}èHn\u0013Ò\u0003³9\u000b[HwÐ\u001fY\u0092z\u008eÀ\u0014#Cä\u0007,\r!X\tõ:\u0007\u0096½RNg7÷\u001a+\u009a¤Ü\"\u009cúú bý\u0004$\u0015Ë\u000f£#\u007fþQ©C\u000e©A\u0006Ug>³pÉ\u0003©ß\t\u0003º3e\u0005mÁ ·æ\u0007wæ\u0086\u009d\u0015êk.%éq~_\u009e:\\.°\u0004\u0096\"Î1\u0095Ë\u0091\u0094d ¶fál\u0014\u0000{ª\u000fÏ\u000ef¥>Ë¥Ä\u00ad\u0006\u009au0\u00069(\n\u0097>\u0018\u008aá¹Os\u008dÁ#Sû¿<\u0086Ö\u0001UI\u0091è²¿V\u009fX¹Fï/àD\u0015\\\u0002$Ì\u001el§\u0081\u0083]ää\u001d\u008a\u0090e\u0005\u009d\u00121>1\u001f\u001fÉ¨¥\u00909YéË\u001f^YÇ\u008cº\u0015j\u0002 %T-ML\u0099S\u009c\u0019\b\u000e\u001e¬cç*$\u008e³Ò[þt}(\u0098®¨¹.\rA\u0001¥·\u001bf5\u0005òÅîM\u0097\u0006«\u009eá\u008c\u008b.\u0012´ø°×-b>.\u0084\u0096H8¡\u0011ylüÜ\u0002ª3\u001c¦þàÈ-«'\tóùG\u0015£>ñJu\u0087NÒîàÑ»xó(Þ\u0003_Åy\u0003íÎ\u001f\t\u000fï\u000e¡dé1\u0097\u0092\u0016|ô\u0006=\u001dE\u001eîn\u0003\bÉNeÔÅJ`2Ú\u008f¿\u000eªuÃ(\u009ay?uÆ\u0094v\u001f\u009bw\u000fì¡å¼~\u009cãwÜÙ¥\u000b\u0014Õ\u0081\u0006=\u0089DÞ¹\u0094\u0007\u0095\u00ad2Lkwv\u0006\u0099e\u0095\u00982å\u0002,ÂM²yÌÀ\u0006|\fü\u001a²\\;#\u0018hAîóéÌOß\u000f!#/þ[\u0097\u001e'\u0080\u0095Ac\u0099\u0005á|¦ÝÏIz\u0095*\u0012ÕIÒ$\u001eÑå\u008c\u0080\u0002y\u0085òÄ*èZï¼\u0098&\u0084á\u0006\u0083¼¥ºçE\u0007a\u0085\u008a\u009aÍ~h\u0006\u0010\u0098\u001bÒ¬¼\u0007ü\u0017¬ð\u0016\u0016Ò\u0016Â\u0002Ñãç\u009eA\u0095\u0085lu$áØ!rô\u0096å\u0004ud%ª0\u0092ïb'ã\u0097çßã\u0096Ü ÝÌp®\rø\u0005\u0000\u0002¦w\u007fU\u0083\u0091J¶é[ªÄÅÎ\n« \r¢X§i=Ã\u0019";
      int var20 = "\u0083Ûa2º'·P²ÖT\u00963ë\u0004B6pñ\u0091q\u0085®IáØ\u000f\u0007w\u001e5\\\u0018\u0011ÈW\u0092\u0096TÁ×Ýê\nè!,Ã±o\u0007_b\u0097[*Ro\u0001q¥£ÿº\u001fuÄ\u0014\u0094%Ð#6¸Åð¶ç\u0090\u0007¿¬Q¿¶Ú\u0007\u000f\nõ8QÂ\u0087\u0087^RÓm\u009cÊ\u0005R\rÉQ&ëDß\u0089\u0094\u008e,\u001f0Ó\u001c\u0094\u0012\u008d\u00831Ò03O\u0015Nk²3ád\u0001;c\u001b\u0081mÉ\u0013}èHn\u0013Ò\u0003³9\u000b[HwÐ\u001fY\u0092z\u008eÀ\u0014#Cä\u0007,\r!X\tõ:\u0007\u0096½RNg7÷\u001a+\u009a¤Ü\"\u009cúú bý\u0004$\u0015Ë\u000f£#\u007fþQ©C\u000e©A\u0006Ug>³pÉ\u0003©ß\t\u0003º3e\u0005mÁ ·æ\u0007wæ\u0086\u009d\u0015êk.%éq~_\u009e:\\.°\u0004\u0096\"Î1\u0095Ë\u0091\u0094d ¶fál\u0014\u0000{ª\u000fÏ\u000ef¥>Ë¥Ä\u00ad\u0006\u009au0\u00069(\n\u0097>\u0018\u008aá¹Os\u008dÁ#Sû¿<\u0086Ö\u0001UI\u0091è²¿V\u009fX¹Fï/àD\u0015\\\u0002$Ì\u001el§\u0081\u0083]ää\u001d\u008a\u0090e\u0005\u009d\u00121>1\u001f\u001fÉ¨¥\u00909YéË\u001f^YÇ\u008cº\u0015j\u0002 %T-ML\u0099S\u009c\u0019\b\u000e\u001e¬cç*$\u008e³Ò[þt}(\u0098®¨¹.\rA\u0001¥·\u001bf5\u0005òÅîM\u0097\u0006«\u009eá\u008c\u008b.\u0012´ø°×-b>.\u0084\u0096H8¡\u0011ylüÜ\u0002ª3\u001c¦þàÈ-«'\tóùG\u0015£>ñJu\u0087NÒîàÑ»xó(Þ\u0003_Åy\u0003íÎ\u001f\t\u000fï\u000e¡dé1\u0097\u0092\u0016|ô\u0006=\u001dE\u001eîn\u0003\bÉNeÔÅJ`2Ú\u008f¿\u000eªuÃ(\u009ay?uÆ\u0094v\u001f\u009bw\u000fì¡å¼~\u009cãwÜÙ¥\u000b\u0014Õ\u0081\u0006=\u0089DÞ¹\u0094\u0007\u0095\u00ad2Lkwv\u0006\u0099e\u0095\u00982å\u0002,ÂM²yÌÀ\u0006|\fü\u001a²\\;#\u0018hAîóéÌOß\u000f!#/þ[\u0097\u001e'\u0080\u0095Ac\u0099\u0005á|¦ÝÏIz\u0095*\u0012ÕIÒ$\u001eÑå\u008c\u0080\u0002y\u0085òÄ*èZï¼\u0098&\u0084á\u0006\u0083¼¥ºçE\u0007a\u0085\u008a\u009aÍ~h\u0006\u0010\u0098\u001bÒ¬¼\u0007ü\u0017¬ð\u0016\u0016Ò\u0016Â\u0002Ñãç\u009eA\u0095\u0085lu$áØ!rô\u0096å\u0004ud%ª0\u0092ïb'ã\u0097çßã\u0096Ü ÝÌp®\rø\u0005\u0000\u0002¦w\u007fU\u0083\u0091J¶é[ªÄÅÎ\n« \r¢X§i=Ã\u0019"
         .length();
      char var17 = 5;
      int var26 = -1;

      label107:
      while (true) {
         int var10000 = 118;
         String var10001 = var18.substring(++var26, var26 + var17);
         byte var10002 = -1;

         while (true) {
            label102: {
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
                     break label102;
                  }

                  var74 = var54;
                  var66 = var10000;
                  var10006 = var22;
               }

               while (true) {
                  var74[var10006] = (char)(var74[var10006] ^ var66 ^ switch (var22 % 7) {
                     case 0 -> 24;
                     case 1 -> 84;
                     case 2 -> 36;
                     case 3 -> 83;
                     case 4 -> 53;
                     case 5 -> 20;
                     default -> 38;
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
                     arr1 = var21;
                     arr2 = new String[45];
                     long var8 = 1034888859403729163L;
                     long[] var14 = new long[5];
                     int var11 = 0;
                     String var12 = "\u001e}¸\u0086\u0085Þ[Â1\u008fsV¢ôdAMD\u009c\nTü\u0080;";
                     int var13 = "\u001e}¸\u0086\u0085Þ[Â1\u008fsV¢ôdAMD\u009c\nTü\u0080;".length();
                     int var10 = 0;
                     label81:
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
                                    IllllllIlIlIIlIlll = var14;

                                    intVal2 = 65536;
                                    long var0 = 8527034738027293763L;
                                    long[] var6 = new long[6];
                                    int var3 = 0;
                                    String var4 = "=äï²9\u008c¶\\\u001fWÝ\fCº1ò`P¨óÓfÔQ\u001c\u0088OP³Xê\u001d";
                                    int var5 = "=äï²9\u008c¶\\\u001fWÝ\fCº1ò`P¨óÓfÔQ\u001c\u0088OP³Xê\u001d".length();
                                    int var2 = 0;
                                    label71:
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
                                                   arr3 = var6;
                                                   arr4 = new Long[6];
                                                   str1 = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
                                                   flag1 = str1.contains("mac");
                                                   flag2 = str1.startsWith("windows");
                                                   flag3 = flag1 || flag2;
                                                   field1 = fn37();
                                                   str2 = flag3 ? "Start music in Spotify or Apple Music" : "System media unavailable on this OS";
                                                   field4 = new ArrayBlockingQueue<>(8);
                                                   break label999;
                                                }
                                                break;
                                             default:
                                                var29[var40] = var71;
                                                if (var2 < var5) {
                                                   continue label71;
                                                }

                                                var4 = "\"è\u008fs\u0014)\u0002º\"\u0012\u0089T\u0095OÖ~";
                                                var5 = "\"è\u008fs\u0014)\u0002º\"\u0012\u0089T\u0095OÖ~".length();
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
                                    continue label81;
                                 }

                                 var12 = "pb\u0080´Ê\u0002Ta¶IÒÂÃEÔ\u0013";
                                 var13 = "pb\u0080´Ê\u0002Ta¶IÒÂÃEÔ\u0013".length();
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
                     continue label107;
                  }

                  var18 = "U®Ð@g}\u0005\u0099¿Ý\u000f6";
                  var20 = "U®Ð@g}\u0005\u0099¿Ý\u000f6".length();
                  var17 = 6;
                  var26 = -1;
            }

            var10000 = 89;
            var10001 = var18.substring(++var26, var26 + var17);
            var10002 = 0;
         }
      }
         }
   }

   private static Throwable fn7(Throwable var0) {
      return var0;
   }

   private static String fn1(int var0, int var1) {
      int var2 = (var0 ^ -32689) & 65535;
      if (arr2[var2] == null) {
         char[] var3 = arr1[var2].toCharArray();

         short var4 = switch (var3[0] & 0xFF) {
            case 0 -> 233;
            case 1 -> 209;
            case 2 -> 92;
            case 3 -> 116;
            case 4 -> 156;
            case 5 -> 17;
            case 6 -> 127;
            case 7 -> 150;
            case 8 -> 28;
            case 9 -> 98;
            case 10 -> 110;
            case 11 -> 157;
            case 12 -> 227;
            case 13 -> 163;
            case 14 -> 203;
            case 15 -> 210;
            case 16 -> 193;
            case 17 -> 95;
            case 18 -> 112;
            case 19 -> 252;
            case 20 -> 22;
            case 21 -> 32;
            case 22 -> 62;
            case 23 -> 208;
            case 24 -> 3;
            case 25 -> 187;
            case 26 -> 35;
            case 27 -> 48;
            case 28 -> 115;
            case 29 -> 9;
            case 30 -> 153;
            case 31 -> 191;
            case 32 -> 216;
            case 33 -> 99;
            case 34 -> 136;
            case 35 -> 33;
            case 36 -> 190;
            case 37 -> 63;
            case 38 -> 144;
            case 39 -> 36;
            case 40 -> 100;
            case 41 -> 103;
            case 42 -> 186;
            case 43 -> 2;
            case 44 -> 145;
            case 45 -> 120;
            case 46 -> 211;
            case 47 -> 195;
            case 48 -> 240;
            case 49 -> 142;
            case 50 -> 228;
            case 51 -> 224;
            case 52 -> 132;
            case 53 -> 101;
            case 54 -> 0;
            case 55 -> 96;
            case 56 -> 151;
            case 57 -> 43;
            case 58 -> 143;
            case 59 -> 121;
            case 60 -> 206;
            case 61 -> 159;
            case 62 -> 146;
            case 63 -> 50;
            case 64 -> 199;
            case 65 -> 64;
            case 66 -> 128;
            case 67 -> 179;
            case 68 -> 57;
            case 69 -> 106;
            case 70 -> 56;
            case 71 -> 55;
            case 72 -> 205;
            case 73 -> 114;
            case 74 -> 173;
            case 75 -> 185;
            case 76 -> 30;
            case 77 -> 154;
            case 78 -> 66;
            case 79 -> 59;
            case 80 -> 111;
            case 81 -> 245;
            case 82 -> 75;
            case 83 -> 135;
            case 84 -> 71;
            case 85 -> 182;
            case 86 -> 13;
            case 87 -> 125;
            case 88 -> 213;
            case 89 -> 124;
            case 90 -> 184;
            case 91 -> 244;
            case 92 -> 141;
            case 93 -> 8;
            case 94 -> 168;
            case 95 -> 175;
            case 96 -> 160;
            case 97 -> 189;
            case 98 -> 220;
            case 99 -> 51;
            case 100 -> 60;
            case 101 -> 217;
            case 102 -> 243;
            case 103 -> 134;
            case 104 -> 176;
            case 105 -> 197;
            case 106 -> 68;
            case 107 -> 61;
            case 108 -> 67;
            case 109 -> 40;
            case 110 -> 78;
            case 111 -> 6;
            case 112 -> 26;
            case 113 -> 223;
            case 114 -> 177;
            case 115 -> 79;
            case 116 -> 37;
            case 117 -> 192;
            case 118 -> 76;
            case 119 -> 54;
            case 120 -> 242;
            case 121 -> 147;
            case 122 -> 138;
            case 123 -> 29;
            case 124 -> 194;
            case 125 -> 45;
            case 126 -> 226;
            case 127 -> 25;
            case 128 -> 239;
            case 129 -> 86;
            case 130 -> 247;
            case 131 -> 152;
            case 132 -> 44;
            case 133 -> 108;
            case 134 -> 123;
            case 135 -> 167;
            case 136 -> 14;
            case 137 -> 137;
            case 138 -> 219;
            case 139 -> 74;
            case 140 -> 12;
            case 141 -> 126;
            case 142 -> 83;
            case 143 -> 70;
            case 144 -> 139;
            case 145 -> 172;
            case 146 -> 202;
            case 147 -> 181;
            case 148 -> 104;
            case 149 -> 249;
            case 150 -> 130;
            case 151 -> 149;
            case 152 -> 218;
            case 153 -> 207;
            case 154 -> 53;
            case 155 -> 58;
            case 156 -> 49;
            case 157 -> 196;
            case 158 -> 38;
            case 159 -> 15;
            case 160 -> 171;
            case 161 -> 94;
            case 162 -> 201;
            case 163 -> 46;
            case 164 -> 42;
            case 165 -> 158;
            case 166 -> 69;
            case 167 -> 131;
            case 168 -> 5;
            case 169 -> 87;
            case 170 -> 212;
            case 171 -> 41;
            case 172 -> 253;
            case 173 -> 52;
            case 174 -> 65;
            case 175 -> 89;
            case 176 -> 229;
            case 177 -> 155;
            case 178 -> 188;
            case 179 -> 235;
            case 180 -> 82;
            case 181 -> 198;
            case 182 -> 118;
            case 183 -> 254;
            case 184 -> 31;
            case 185 -> 10;
            case 186 -> 174;
            case 187 -> 19;
            case 188 -> 170;
            case 189 -> 91;
            case 190 -> 165;
            case 191 -> 1;
            case 192 -> 215;
            case 193 -> 97;
            case 194 -> 148;
            case 195 -> 7;
            case 196 -> 105;
            case 197 -> 241;
            case 198 -> 85;
            case 199 -> 11;
            case 200 -> 166;
            case 201 -> 225;
            case 202 -> 230;
            case 203 -> 90;
            case 204 -> 204;
            case 205 -> 73;
            case 206 -> 237;
            case 207 -> 222;
            case 208 -> 250;
            case 209 -> 72;
            case 210 -> 164;
            case 211 -> 109;
            case 212 -> 113;
            case 213 -> 231;
            case 214 -> 102;
            case 215 -> 234;
            case 216 -> 47;
            case 217 -> 27;
            case 218 -> 236;
            case 219 -> 183;
            case 220 -> 16;
            case 221 -> 246;
            case 222 -> 34;
            case 223 -> 21;
            case 224 -> 23;
            case 225 -> 232;
            case 226 -> 178;
            case 227 -> 251;
            case 228 -> 162;
            case 229 -> 24;
            case 230 -> 80;
            case 231 -> 133;
            case 232 -> 122;
            case 233 -> 169;
            case 234 -> 84;
            case 235 -> 20;
            case 236 -> 180;
            case 237 -> 4;
            case 238 -> 39;
            case 239 -> 119;
            case 240 -> 161;
            case 241 -> 200;
            case 242 -> 18;
            case 243 -> 140;
            case 244 -> 93;
            case 245 -> 238;
            case 246 -> 129;
            case 247 -> 77;
            case 248 -> 255;
            case 249 -> 88;
            case 250 -> 107;
            case 251 -> 248;
            case 252 -> 214;
            case 253 -> 221;
            case 254 -> 117;
            default -> 81;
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

   private static long fn2(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 3468) & 32767;
      if (arr4[var3] == null) {
         arr4[var3] = arr3[var3] ^ var1;
      }

      return arr4[var3];
   }
}
