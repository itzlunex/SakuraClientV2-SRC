package sakura.pvp;

import com.google.gson.JsonObject;
import java.io.IOException;

public final class PvpHelper2 {
   private static final String str1 = "S2:";
   private static final String str2 = "S3:";
   private static byte[] arr1;
   private static long[] arr2;
   private static Integer[] arr3;

   public static String fn1(JsonObject param0) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/pvp/PvpHelper1.fn2 ()I
      // 03: aload 0
      // 04: invokestatic sakura/ui/ConfigCodec.fn5 (Lcom/google/gson/JsonObject;)V
      // 07: new com/google/gson/Gson
      // 0a: dup
      // 0b: invokespecial com/google/gson/Gson.<init> ()V
      // 0e: aload 0
      // 0f: invokevirtual com/google/gson/Gson.toJson (Lcom/google/gson/JsonElement;)Ljava/lang/String;
      // 12: getstatic java/nio/charset/StandardCharsets.UTF_8 Ljava/nio/charset/Charset;
      // 15: invokevirtual java/lang/String.getBytes (Ljava/nio/charset/Charset;)[B
      // 18: astore 2
      // 19: istore 1
      // 1a: aload 2
      // 1b: arraylength
      // 1c: ldc 1048576
      // 1e: if_icmple 2f
      // 21: new java/io/IOException
      // 24: dup
      // 25: ldc "Config too large"
      // 27: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 2a: athrow
      // 2b: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2e: athrow
      // 2f: aload 0
      // 30: invokestatic sakura/ui/ConfigCodec.fn7 (Lcom/google/gson/JsonObject;)Ljava/lang/String;
      // 33: astore 3
      // 34: aload 2
      // 35: ldc "S2:"
      // 37: invokestatic sakura/pvp/PvpHelper2.fn1 ([BLjava/lang/String;)Ljava/lang/String;
      // 3a: astore 4
      // 3c: aload 0
      // 3d: getstatic sakura/pvp/PvpHelper2.arr1 [B
      // 40: invokestatic sakura/pvp/PvpHelper3.fn1 (Lcom/google/gson/JsonObject;[B)[B
      // 43: astore 5
      // 45: aload 5
      // 47: ldc "S3:"
      // 49: invokestatic sakura/pvp/PvpHelper2.fn1 ([BLjava/lang/String;)Ljava/lang/String;
      // 4c: astore 6
      // 4e: aload 6
      // 50: iload 1
      // 51: ifne 6f
      // 54: invokevirtual java/lang/String.length ()I
      // 57: aload 4
      // 59: invokevirtual java/lang/String.length ()I
      // 5c: if_icmpge 72
      // 5f: goto 66
      // 62: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 65: athrow
      // 66: aload 6
      // 68: goto 6f
      // 6b: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 6e: athrow
      // 6f: goto 74
      // 72: aload 4
      // 74: astore 7
      // 76: aload 7
      // 78: iload 1
      // 79: ifne 96
      // 7c: invokevirtual java/lang/String.length ()I
      // 7f: aload 3
      // 80: invokevirtual java/lang/String.length ()I
      // 83: if_icmpge 99
      // 86: goto 8d
      // 89: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 8c: athrow
      // 8d: aload 7
      // 8f: goto 96
      // 92: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 95: athrow
      // 96: goto 9a
      // 99: aload 3
      // 9a: iload 1
      // 9b: ifeq ab
      // 9e: bipush 1
      // 9f: newarray 10
      // a1: invokestatic sakura/module/Module.fn2 ([I)V
      // a4: goto ab
      // a7: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // aa: athrow
      // ab: areturn
      return null;
   }

   private static String fn1(byte[] param0, String param1) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/pvp/PvpHelper1.fn2 ()I
      // 03: new java/util/zip/Deflater
      // 06: dup
      // 07: bipush 9
      // 09: invokespecial java/util/zip/Deflater.<init> (I)V
      // 0c: astore 3
      // 0d: istore 2
      // 0e: aload 3
      // 0f: getstatic sakura/pvp/PvpHelper2.arr1 [B
      // 12: invokevirtual java/util/zip/Deflater.setDictionary ([B)V
      // 15: sipush 13734
      // 18: aload 3
      // 19: aload 0
      // 1a: invokevirtual java/util/zip/Deflater.setInput ([B)V
      // 1d: ldc2_w 5436702448499633332
      // 20: aload 3
      // 21: invokevirtual java/util/zip/Deflater.finish ()V
      // 24: new java/io/ByteArrayOutputStream
      // 27: dup
      // 28: invokespecial java/io/ByteArrayOutputStream.<init> ()V
      // 2b: astore 4
      // 2d: invokestatic sakura/pvp/PvpHelper2.fn1 (IJ)I
      // 30: newarray 8
      // 32: astore 5
      // 34: aload 3
      // 35: invokevirtual java/util/zip/Deflater.finished ()Z
      // 38: ifne 7d
      // 3b: aload 3
      // 3c: aload 5
      // 3e: invokevirtual java/util/zip/Deflater.deflate ([B)I
      // 41: istore 6
      // 43: iload 2
      // 44: ifne 79
      // 47: iload 6
      // 49: ifne 6f
      // 4c: goto 53
      // 4f: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 52: athrow
      // 53: aload 3
      // 54: invokevirtual java/util/zip/Deflater.finished ()Z
      // 57: ifne 6f
      // 5a: goto 61
      // 5d: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 60: athrow
      // 61: new java/io/IOException
      // 64: dup
      // 65: ldc "Compression stalled"
      // 67: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 6a: athrow
      // 6b: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 6e: athrow
      // 6f: aload 4
      // 71: aload 5
      // 73: bipush 0
      // 74: iload 6
      // 76: invokevirtual java/io/ByteArrayOutputStream.write ([BII)V
      // 79: iload 2
      // 7a: ifeq 34
      // 7d: aload 1
      // 7e: invokestatic java/util/Base64.getUrlEncoder ()Ljava/util/Base64$Encoder;
      // 81: invokevirtual java/util/Base64$Encoder.withoutPadding ()Ljava/util/Base64$Encoder;
      // 84: aload 4
      // 86: invokevirtual java/io/ByteArrayOutputStream.toByteArray ()[B
      // 89: invokevirtual java/util/Base64$Encoder.encodeToString ([B)Ljava/lang/String;
      // 8c: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 91: astore 6
      // 93: aload 3
      // 94: invokevirtual java/util/zip/Deflater.end ()V
      // 97: aload 6
      // 99: areturn
      // 9a: astore 7
      // 9c: aload 3
      // 9d: invokevirtual java/util/zip/Deflater.end ()V
      // a0: aload 7
      // a2: athrow
      return null;
   }

   public static JsonObject fn1(String param0) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/pvp/PvpHelper1.fn3 ()I
      // 003: istore 1
      // 004: aload 0
      // 005: iload 1
      // 006: ifeq 014
      // 009: ifnull 027
      // 00c: goto 013
      // 00f: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 012: athrow
      // 013: aload 0
      // 014: invokevirtual java/lang/String.length ()I
      // 017: iload 1
      // 018: ifeq 040
      // 01b: ldc 1500000
      // 01d: if_icmple 035
      // 020: goto 027
      // 023: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 026: athrow
      // 027: new java/io/IOException
      // 02a: dup
      // 02b: ldc "Invalid config code length"
      // 02d: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 030: athrow
      // 031: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 034: athrow
      // 035: aload 0
      // 036: invokevirtual java/lang/String.strip ()Ljava/lang/String;
      // 039: astore 0
      // 03a: aload 0
      // 03b: ldc "S3:"
      // 03d: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 040: istore 2
      // 041: iload 2
      // 042: iload 1
      // 043: ifeq 068
      // 046: ifne 074
      // 049: goto 050
      // 04c: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 04f: athrow
      // 050: aload 0
      // 051: ldc "S2:"
      // 053: iload 1
      // 054: ifeq 077
      // 057: goto 05e
      // 05a: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 05d: athrow
      // 05e: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 061: goto 068
      // 064: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 067: athrow
      // 068: ifne 074
      // 06b: aload 0
      // 06c: invokestatic sakura/ui/ConfigCodec.fn83 (Ljava/lang/String;)Lcom/google/gson/JsonObject;
      // 06f: areturn
      // 070: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 073: athrow
      // 074: aload 0
      // 075: ldc "S2:"
      // 077: invokevirtual java/lang/String.length ()I
      // 07a: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 07d: astore 3
      // 07e: aload 3
      // 07f: invokevirtual java/lang/String.isEmpty ()Z
      // 082: iload 1
      // 083: ifeq 09d
      // 086: ifne 0a0
      // 089: goto 090
      // 08c: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 08f: athrow
      // 090: aload 3
      // 091: ldc "[A-Za-z0-9_-]+"
      // 093: invokevirtual java/lang/String.matches (Ljava/lang/String;)Z
      // 096: goto 09d
      // 099: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 09c: athrow
      // 09d: ifne 0ae
      // 0a0: new java/io/IOException
      // 0a3: dup
      // 0a4: ldc "Invalid compact config code"
      // 0a6: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 0a9: athrow
      // 0aa: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0ad: athrow
      // 0ae: new java/util/zip/Inflater
      // 0b1: dup
      // 0b2: invokespecial java/util/zip/Inflater.<init> ()V
      // 0b5: astore 4
      // 0b7: aload 4
      // 0b9: invokestatic java/util/Base64.getUrlDecoder ()Ljava/util/Base64$Decoder;
      // 0bc: aload 3
      // 0bd: invokevirtual java/util/Base64$Decoder.decode (Ljava/lang/String;)[B
      // 0c0: invokevirtual java/util/zip/Inflater.setInput ([B)V
      // 0c3: sipush 26103
      // 0c6: new java/io/ByteArrayOutputStream
      // 0c9: dup
      // 0ca: invokespecial java/io/ByteArrayOutputStream.<init> ()V
      // 0cd: astore 5
      // 0cf: ldc2_w 6289852187896741090
      // 0d2: invokestatic sakura/pvp/PvpHelper2.fn1 (IJ)I
      // 0d5: newarray 8
      // 0d7: astore 6
      // 0d9: aload 4
      // 0db: invokevirtual java/util/zip/Inflater.finished ()Z
      // 0de: ifne 18e
      // 0e1: aload 4
      // 0e3: aload 6
      // 0e5: invokevirtual java/util/zip/Inflater.inflate ([B)I
      // 0e8: istore 7
      // 0ea: iload 7
      // 0ec: iload 1
      // 0ed: ifeq 193
      // 0f0: iload 1
      // 0f1: ifeq 14c
      // 0f4: goto 0fb
      // 0f7: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0fa: athrow
      // 0fb: ifle 140
      // 0fe: goto 105
      // 101: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 104: athrow
      // 105: aload 5
      // 107: iload 1
      // 108: ifeq 134
      // 10b: goto 112
      // 10e: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 111: athrow
      // 112: invokevirtual java/io/ByteArrayOutputStream.size ()I
      // 115: iload 7
      // 117: iadd
      // 118: ldc 1048576
      // 11a: if_icmple 132
      // 11d: goto 124
      // 120: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 123: athrow
      // 124: new java/io/IOException
      // 127: dup
      // 128: ldc "Config too large"
      // 12a: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 12d: athrow
      // 12e: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 131: athrow
      // 132: aload 5
      // 134: aload 6
      // 136: bipush 0
      // 137: iload 7
      // 139: invokevirtual java/io/ByteArrayOutputStream.write ([BII)V
      // 13c: iload 1
      // 13d: ifne 18a
      // 140: aload 4
      // 142: invokevirtual java/util/zip/Inflater.needsDictionary ()Z
      // 145: goto 14c
      // 148: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 14b: athrow
      // 14c: iload 1
      // 14d: ifeq 179
      // 150: ifeq 16d
      // 153: goto 15a
      // 156: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 159: athrow
      // 15a: aload 4
      // 15c: getstatic sakura/pvp/PvpHelper2.arr1 [B
      // 15f: invokevirtual java/util/zip/Inflater.setDictionary ([B)V
      // 162: iload 1
      // 163: ifne 18a
      // 166: goto 16d
      // 169: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 16c: athrow
      // 16d: aload 4
      // 16f: invokevirtual java/util/zip/Inflater.finished ()Z
      // 172: goto 179
      // 175: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 178: athrow
      // 179: ifne 18a
      // 17c: new java/io/IOException
      // 17f: dup
      // 180: ldc "Truncated or invalid compact config"
      // 182: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 185: athrow
      // 186: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 189: athrow
      // 18a: iload 1
      // 18b: ifne 0d9
      // 18e: aload 4
      // 190: invokevirtual java/util/zip/Inflater.getRemaining ()I
      // 193: ifeq 1a4
      // 196: new java/io/IOException
      // 199: dup
      // 19a: ldc "Trailing config data"
      // 19c: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 19f: athrow
      // 1a0: invokestatic sakura/pvp/PvpHelper2.fn1 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1a3: athrow
      // 1a4: aload 5
      // 1a6: invokevirtual java/io/ByteArrayOutputStream.toByteArray ()[B
      // 1a9: astore 7
      // 1ab: iload 2
      // 1ac: ifeq 1cd
      // 1af: aload 7
      // 1b1: getstatic sakura/pvp/PvpHelper2.arr1 [B
      // 1b4: invokestatic sakura/pvp/PvpHelper3.fn1 ([B[B)Lcom/google/gson/JsonObject;
      // 1b7: astore 8
      // 1b9: new com/google/gson/Gson
      // 1bc: dup
      // 1bd: invokespecial com/google/gson/Gson.<init> ()V
      // 1c0: aload 8
      // 1c2: invokevirtual com/google/gson/Gson.toJson (Lcom/google/gson/JsonElement;)Ljava/lang/String;
      // 1c5: getstatic java/nio/charset/StandardCharsets.UTF_8 Ljava/nio/charset/Charset;
      // 1c8: invokevirtual java/lang/String.getBytes (Ljava/nio/charset/Charset;)[B
      // 1cb: astore 7
      // 1cd: aload 7
      // 1cf: invokestatic sakura/ui/ConfigCodec.fn5 ([B)Lcom/google/gson/JsonObject;
      // 1d2: astore 8
      // 1d4: aload 4
      // 1d6: invokevirtual java/util/zip/Inflater.end ()V
      // 1d9: aload 8
      // 1db: areturn
      // 1dc: astore 5
      // 1de: new java/io/IOException
      // 1e1: dup
      // 1e2: ldc "Invalid compact config code"
      // 1e4: aload 5
      // 1e6: invokespecial java/io/IOException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 1e9: athrow
      // 1ea: astore 9
      // 1ec: aload 4
      // 1ee: invokevirtual java/util/zip/Inflater.end ()V
      // 1f1: aload 9
      // 1f3: athrow
      return null;
   }

   static {
      label999: {
      long var0 = 1899152116466768423L;
      long[] var6 = new long[6];
      int var3 = 0;
      String var4 = "J|Ô\u0096W{ª\u00adÇ\u0017\u0004Í\u0089 -¥\u009cøÐhÜ?æ\u0093\u0088\rE\u0093é\u001fl\u000b";
      int var5 = "J|Ô\u0096W{ª\u00adÇ\u0017\u0004Í\u0089 -¥\u009cøÐhÜ?æ\u0093\u0088\rE\u0093é\u001fl\u000b".length();
      int var2 = 0;
      label45:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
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
            long var13 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var13;
                  if (var2 >= var5) {
                     arr2 = var6;
                     arr3 = new Integer[6];
                     arr1 = PvpHelper1.fn1();
                     break label999;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label45;
                  }

                  var4 = "=Â°Ã )=±×ÖÎÌÉ\"¶Å";
                  var5 = "=Â°Ã )=±×ÖÎÌÉ\"¶Å".length();
                  var2 = 0;
            }

            int var10 = var2;
            var2 += 8;
            var7 = var4.substring(var10, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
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

   private static Exception fn1(Exception var0) {
      return var0;
   }

   private static int fn1(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6416;
      if (arr3[var3] == null) {
         arr3[var3] = (int)(arr2[var3] ^ var1);
      }

      return arr3[var3];
   }
}
