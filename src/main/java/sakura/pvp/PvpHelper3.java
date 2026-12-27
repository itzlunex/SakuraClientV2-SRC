package sakura.pvp;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class PvpHelper3 {
   private static int intVal1;
   private static int intVal2;

   public static byte[] fn1(JsonObject param0, byte[] param1) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: new java/io/ByteArrayOutputStream
      // 03: dup
      // 04: invokespecial java/io/ByteArrayOutputStream.<init> ()V
      // 07: astore 3
      // 08: new java/io/DataOutputStream
      // 0b: dup
      // 0c: aload 3
      // 0d: invokespecial java/io/DataOutputStream.<init> (Ljava/io/OutputStream;)V
      // 10: astore 4
      // 12: aload 1
      // 13: invokestatic sakura/pvp/PvpHelper3.fn1 ([B)Ljava/util/List;
      // 16: astore 5
      // 18: invokestatic sakura/pvp/PvpHelper1.fn2 ()I
      // 1b: new java/util/HashMap
      // 1e: dup
      // 1f: invokespecial java/util/HashMap.<init> ()V
      // 22: astore 6
      // 24: bipush 0
      // 25: istore 7
      // 27: istore 2
      // 28: iload 7
      // 2a: aload 5
      // 2c: invokeinterface java/util/List.size ()I 1
      // 31: if_icmpge 5f
      // 34: aload 6
      // 36: aload 5
      // 38: iload 7
      // 3a: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 3f: checkcast java/lang/String
      // 42: iload 7
      // 44: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 47: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 4c: pop
      // 4d: iinc 7 1
      // 50: iload 2
      // 51: ifne 68
      // 54: iload 2
      // 55: ifeq 28
      // 58: goto 5f
      // 5b: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 5e: athrow
      // 5f: aload 0
      // 60: aload 4
      // 62: aload 6
      // 64: bipush 0
      // 65: invokestatic sakura/pvp/PvpHelper3.fn1 (Lcom/google/gson/JsonElement;Ljava/io/DataOutputStream;Ljava/util/Map;I)V
      // 68: aload 3
      // 69: iload 2
      // 6a: ifne 8b
      // 6d: invokevirtual java/io/ByteArrayOutputStream.size ()I
      // 70: ldc 1048576
      // 72: if_icmple 8a
      // 75: goto 7c
      // 78: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 7b: athrow
      // 7c: new java/io/IOException
      // 7f: dup
      // 80: ldc "Binary config too large"
      // 82: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 85: athrow
      // 86: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 89: athrow
      // 8a: aload 3
      // 8b: invokevirtual java/io/ByteArrayOutputStream.toByteArray ()[B
      // 8e: invokestatic sakura/module/Module.fn277 ()[I
      // 91: ifnonnull a2
      // 94: iinc 2 1
      // 97: iload 2
      // 98: invokestatic sakura/pvp/PvpHelper1.fn1 (I)V
      // 9b: goto a2
      // 9e: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // a1: athrow
      // a2: areturn
      return null;
   }

   public static JsonObject fn1(byte[] param0, byte[] param1) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/pvp/PvpHelper1.fn3 ()I
      // 03: new java/io/DataInputStream
      // 06: dup
      // 07: new java/io/ByteArrayInputStream
      // 0a: dup
      // 0b: aload 0
      // 0c: invokespecial java/io/ByteArrayInputStream.<init> ([B)V
      // 0f: invokespecial java/io/DataInputStream.<init> (Ljava/io/InputStream;)V
      // 12: astore 3
      // 13: aload 3
      // 14: aload 1
      // 15: invokestatic sakura/pvp/PvpHelper3.fn1 ([B)Ljava/util/List;
      // 18: bipush 0
      // 19: invokestatic sakura/pvp/PvpHelper3.fn1 (Ljava/io/DataInputStream;Ljava/util/List;I)Lcom/google/gson/JsonElement;
      // 1c: astore 4
      // 1e: istore 2
      // 1f: aload 3
      // 20: invokevirtual java/io/DataInputStream.available ()I
      // 23: iload 2
      // 24: ifeq 48
      // 27: ifne 51
      // 2a: goto 31
      // 2d: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 30: athrow
      // 31: aload 4
      // 33: iload 2
      // 34: ifeq 4d
      // 37: goto 3e
      // 3a: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3d: athrow
      // 3e: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 41: goto 48
      // 44: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 47: athrow
      // 48: ifeq 51
      // 4b: aload 4
      // 4d: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 50: areturn
      // 51: new java/io/IOException
      // 54: dup
      // 55: ldc "Invalid binary config root"
      // 57: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 5a: athrow
      return null;
   }

   private static List<String> fn1(byte[] var0) {
      ArrayList var9 = null;
      int var10000 = PvpHelper1.fn2();
      String[] var2 = (String[])new Gson().fromJson(new String(var0, StandardCharsets.UTF_8), String[].class);
      ArrayList var3 = new ArrayList(var2.length);
      String[] var4 = var2;
      int var5 = var2.length;
      int var6 = 0;
      int var1 = var10000;

      while (true) {
         if (var6 < var5) {
            String var7 = var4[var6];

            try {
               var9 = var3;
               if (var1 != 0) {
                  break;
               }

               var3.add(var7);
               var6++;
               if (var1 == 0) {
                  continue;
               }
            } catch (NumberFormatException var8) {
               throw fn2(var8);
            }
         }

         var9 = var3;
         break;
      }

      return var9;
   }

   private static void fn1(DataOutputStream var0, long var1) throws IOException {
      int var3 = PvpHelper1.fn2();

      while (true) {
         if ((var1 & -128L) != 0L) {
            var0.writeByte((int)var1 & 127 | 128);
            var1 >>>= 7;

            try {
               if (var3 != 0) {
                  break;
               }

               if (var3 == 0) {
                  continue;
               }
            } catch (RuntimeException var4) {
               throw fn2(var4);
            }
         }

         var0.writeByte((int)var1);
         break;
      }
   }

   private static long fn1(DataInputStream param0) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/pvp/PvpHelper1.fn3 ()I
      // 03: lconst_0
      // 04: lstore 2
      // 05: bipush 0
      // 06: istore 4
      // 08: istore 1
      // 09: iload 4
      // 0b: bipush 64
      // 0d: if_icmpge 7e
      // 10: aload 0
      // 11: invokevirtual java/io/DataInputStream.readUnsignedByte ()I
      // 14: istore 5
      // 16: iload 4
      // 18: bipush 63
      // 1a: iload 1
      // 1b: ifeq 6d
      // 1e: if_icmpne 51
      // 21: goto 28
      // 24: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 27: athrow
      // 28: iload 5
      // 2a: sipush 254
      // 2d: iand
      // 2e: iload 1
      // 2f: ifeq 6e
      // 32: goto 39
      // 35: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 38: athrow
      // 39: ifeq 51
      // 3c: goto 43
      // 3f: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 42: athrow
      // 43: new java/io/IOException
      // 46: dup
      // 47: ldc "Invalid varint"
      // 49: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 4c: athrow
      // 4d: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 50: athrow
      // 51: lload 2
      // 52: iload 5
      // 54: bipush 127
      // 56: iand
      // 57: i2l
      // 58: iload 4
      // 5a: lshl
      // 5b: lor
      // 5c: lstore 2
      // 5d: iload 1
      // 5e: ifeq 7a
      // 61: iload 5
      // 63: sipush 128
      // 66: goto 6d
      // 69: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 6c: athrow
      // 6d: iand
      // 6e: ifne 77
      // 71: lload 2
      // 72: lreturn
      // 73: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 76: athrow
      // 77: iinc 4 7
      // 7a: iload 1
      // 7b: ifne 09
      // 7e: new java/io/IOException
      // 81: dup
      // 82: ldc "Invalid varint"
      // 84: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 87: athrow
      return 0L;
   }

   private static int fn1(DataInputStream param0, int param1) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/pvp/PvpHelper1.fn3 ()I
      // 03: aload 0
      // 04: invokestatic sakura/pvp/PvpHelper3.fn1 (Ljava/io/DataInputStream;)J
      // 07: lstore 3
      // 08: istore 2
      // 09: lload 3
      // 0a: lconst_0
      // 0b: lcmp
      // 0c: iload 2
      // 0d: ifeq 25
      // 10: iflt 3d
      // 13: goto 1a
      // 16: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 19: athrow
      // 1a: lload 3
      // 1b: iload 1
      // 1c: i2l
      // 1d: lcmp
      // 1e: goto 25
      // 21: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 24: athrow
      // 25: iload 2
      // 26: ifeq 3c
      // 29: ifgt 3d
      // 2c: goto 33
      // 2f: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 32: athrow
      // 33: lload 3
      // 34: l2i
      // 35: goto 3c
      // 38: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3b: athrow
      // 3c: ireturn
      // 3d: new java/io/IOException
      // 40: dup
      // 41: ldc "Invalid length"
      // 43: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 46: athrow
      return 0;
   }

   private static void fn1(String param0, DataOutputStream param1, Map<String, Integer> param2) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/pvp/PvpHelper1.fn3 ()I
      // 03: aload 2
      // 04: aload 0
      // 05: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0a: checkcast java/lang/Integer
      // 0d: astore 4
      // 0f: istore 3
      // 10: iload 3
      // 11: ifeq 35
      // 14: aload 4
      // 16: ifnull 36
      // 19: goto 20
      // 1c: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1f: athrow
      // 20: aload 1
      // 21: aload 4
      // 23: invokevirtual java/lang/Integer.intValue ()I
      // 26: i2l
      // 27: ldc2_w 2
      // 2a: lmul
      // 2b: invokestatic sakura/pvp/PvpHelper3.fn1 (Ljava/io/DataOutputStream;J)V
      // 2e: goto 35
      // 31: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 34: athrow
      // 35: return
      // 36: aload 0
      // 37: getstatic java/nio/charset/StandardCharsets.UTF_8 Ljava/nio/charset/Charset;
      // 3a: invokevirtual java/lang/String.getBytes (Ljava/nio/charset/Charset;)[B
      // 3d: astore 5
      // 3f: aload 1
      // 40: aload 5
      // 42: arraylength
      // 43: i2l
      // 44: ldc2_w 2
      // 47: lmul
      // 48: lconst_1
      // 49: ladd
      // 4a: invokestatic sakura/pvp/PvpHelper3.fn1 (Ljava/io/DataOutputStream;J)V
      // 4d: aload 1
      // 4e: aload 5
      // 50: invokevirtual java/io/DataOutputStream.write ([B)V
      // 53: aload 2
      // 54: aload 0
      // 55: aload 2
      // 56: invokeinterface java/util/Map.size ()I 1
      // 5b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5e: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 63: pop
      // 64: return
   }

   private static String fn1(DataInputStream param0, List<String> param1) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/pvp/PvpHelper1.fn3 ()I
      // 03: aload 0
      // 04: invokestatic sakura/pvp/PvpHelper3.fn1 (Ljava/io/DataInputStream;)J
      // 07: lstore 3
      // 08: istore 2
      // 09: lload 3
      // 0a: lconst_0
      // 0b: lcmp
      // 0c: iload 2
      // 0d: ifeq 38
      // 10: ifge 28
      // 13: goto 1a
      // 16: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 19: athrow
      // 1a: new java/io/IOException
      // 1d: dup
      // 1e: ldc "Invalid text token"
      // 20: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 23: athrow
      // 24: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 27: athrow
      // 28: lload 3
      // 29: lconst_1
      // 2a: land
      // 2b: iload 2
      // 2c: ifeq 6b
      // 2f: lconst_0
      // 30: lcmp
      // 31: goto 38
      // 34: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 37: athrow
      // 38: ifne 68
      // 3b: lload 3
      // 3c: bipush 1
      // 3d: lushr
      // 3e: lstore 5
      // 40: lload 5
      // 42: aload 1
      // 43: invokeinterface java/util/List.size ()I 1
      // 48: i2l
      // 49: lcmp
      // 4a: iflt 5b
      // 4d: new java/io/IOException
      // 50: dup
      // 51: ldc "Invalid string reference"
      // 53: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 56: athrow
      // 57: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 5a: athrow
      // 5b: aload 1
      // 5c: lload 5
      // 5e: l2i
      // 5f: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 64: checkcast java/lang/String
      // 67: areturn
      // 68: lload 3
      // 69: bipush 1
      // 6a: lushr
      // 6b: lstore 5
      // 6d: lload 5
      // 6f: ldc2_w 1048576
      // 72: lcmp
      // 73: iload 2
      // 74: ifeq 90
      // 77: ifgt 93
      // 7a: goto 81
      // 7d: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 80: athrow
      // 81: lload 5
      // 83: aload 0
      // 84: invokevirtual java/io/DataInputStream.available ()I
      // 87: i2l
      // 88: lcmp
      // 89: goto 90
      // 8c: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 8f: athrow
      // 90: ifle a1
      // 93: new java/io/IOException
      // 96: dup
      // 97: ldc "Invalid text length"
      // 99: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 9c: athrow
      // 9d: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // a0: athrow
      // a1: getstatic java/nio/charset/StandardCharsets.UTF_8 Ljava/nio/charset/Charset;
      // a4: invokevirtual java/nio/charset/Charset.newDecoder ()Ljava/nio/charset/CharsetDecoder;
      // a7: getstatic java/nio/charset/CodingErrorAction.REPORT Ljava/nio/charset/CodingErrorAction;
      // aa: invokevirtual java/nio/charset/CharsetDecoder.onMalformedInput (Ljava/nio/charset/CodingErrorAction;)Ljava/nio/charset/CharsetDecoder;
      // ad: aload 0
      // ae: lload 5
      // b0: l2i
      // b1: invokevirtual java/io/DataInputStream.readNBytes (I)[B
      // b4: invokestatic java/nio/ByteBuffer.wrap ([B)Ljava/nio/ByteBuffer;
      // b7: invokevirtual java/nio/charset/CharsetDecoder.decode (Ljava/nio/ByteBuffer;)Ljava/nio/CharBuffer;
      // ba: invokevirtual java/nio/CharBuffer.toString ()Ljava/lang/String;
      // bd: astore 7
      // bf: aload 1
      // c0: aload 7
      // c2: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // c7: pop
      // c8: aload 7
      // ca: areturn
      // cb: astore 7
      // cd: new java/io/IOException
      // d0: dup
      // d1: ldc "Invalid UTF-8"
      // d3: aload 7
      // d5: invokespecial java/io/IOException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // d8: athrow
      return null;
   }

   private static void fn1(JsonElement param0, DataOutputStream param1, Map<String, Integer> param2, int param3) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/pvp/PvpHelper1.fn3 ()I
      // 003: istore 4
      // 005: iload 3
      // 006: iload 4
      // 008: ifeq 029
      // 00b: bipush 16
      // 00d: if_icmple 025
      // 010: goto 017
      // 013: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 016: athrow
      // 017: new java/io/IOException
      // 01a: dup
      // 01b: ldc "Config too deep"
      // 01d: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 020: athrow
      // 021: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 024: athrow
      // 025: aload 0
      // 026: invokevirtual com/google/gson/JsonElement.isJsonNull ()Z
      // 029: iload 4
      // 02b: ifeq 054
      // 02e: ifeq 049
      // 031: goto 038
      // 034: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 037: athrow
      // 038: aload 1
      // 039: bipush 0
      // 03a: invokevirtual java/io/DataOutputStream.writeByte (I)V
      // 03d: iload 4
      // 03f: ifne 219
      // 042: goto 049
      // 045: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 048: athrow
      // 049: aload 0
      // 04a: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 04d: goto 054
      // 050: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 053: athrow
      // 054: iload 4
      // 056: ifeq 0e8
      // 059: ifeq 0d1
      // 05c: goto 063
      // 05f: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 062: athrow
      // 063: aload 0
      // 064: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 067: astore 5
      // 069: aload 1
      // 06a: bipush 5
      // 06b: invokevirtual java/io/DataOutputStream.writeByte (I)V
      // 06e: aload 1
      // 06f: aload 5
      // 071: invokevirtual com/google/gson/JsonObject.size ()I
      // 074: i2l
      // 075: invokestatic sakura/pvp/PvpHelper3.fn1 (Ljava/io/DataOutputStream;J)V
      // 078: aload 5
      // 07a: invokevirtual com/google/gson/JsonObject.entrySet ()Ljava/util/Set;
      // 07d: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 082: astore 6
      // 084: aload 6
      // 086: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 08b: ifeq 0cc
      // 08e: aload 6
      // 090: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 095: checkcast java/util/Map$Entry
      // 098: astore 7
      // 09a: aload 7
      // 09c: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 0a1: checkcast java/lang/String
      // 0a4: aload 1
      // 0a5: aload 2
      // 0a6: invokestatic sakura/pvp/PvpHelper3.fn1 (Ljava/lang/String;Ljava/io/DataOutputStream;Ljava/util/Map;)V
      // 0a9: aload 7
      // 0ab: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 0b0: checkcast com/google/gson/JsonElement
      // 0b3: aload 1
      // 0b4: aload 2
      // 0b5: iload 3
      // 0b6: bipush 1
      // 0b7: iadd
      // 0b8: invokestatic sakura/pvp/PvpHelper3.fn1 (Lcom/google/gson/JsonElement;Ljava/io/DataOutputStream;Ljava/util/Map;I)V
      // 0bb: iload 4
      // 0bd: ifeq 219
      // 0c0: iload 4
      // 0c2: ifne 084
      // 0c5: goto 0cc
      // 0c8: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0cb: athrow
      // 0cc: iload 4
      // 0ce: ifne 219
      // 0d1: aload 0
      // 0d2: iload 4
      // 0d4: ifeq 146
      // 0d7: goto 0de
      // 0da: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0dd: athrow
      // 0de: invokevirtual com/google/gson/JsonElement.isJsonArray ()Z
      // 0e1: goto 0e8
      // 0e4: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0e7: athrow
      // 0e8: ifeq 13e
      // 0eb: aload 0
      // 0ec: invokevirtual com/google/gson/JsonElement.getAsJsonArray ()Lcom/google/gson/JsonArray;
      // 0ef: astore 5
      // 0f1: aload 1
      // 0f2: bipush 6
      // 0f4: invokevirtual java/io/DataOutputStream.writeByte (I)V
      // 0f7: aload 1
      // 0f8: aload 5
      // 0fa: invokevirtual com/google/gson/JsonArray.size ()I
      // 0fd: i2l
      // 0fe: invokestatic sakura/pvp/PvpHelper3.fn1 (Ljava/io/DataOutputStream;J)V
      // 101: aload 5
      // 103: invokevirtual com/google/gson/JsonArray.iterator ()Ljava/util/Iterator;
      // 106: astore 6
      // 108: aload 6
      // 10a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 10f: ifeq 139
      // 112: aload 6
      // 114: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 119: checkcast com/google/gson/JsonElement
      // 11c: astore 7
      // 11e: aload 7
      // 120: aload 1
      // 121: aload 2
      // 122: iload 3
      // 123: bipush 1
      // 124: iadd
      // 125: invokestatic sakura/pvp/PvpHelper3.fn1 (Lcom/google/gson/JsonElement;Ljava/io/DataOutputStream;Ljava/util/Map;I)V
      // 128: iload 4
      // 12a: ifeq 219
      // 12d: iload 4
      // 12f: ifne 108
      // 132: goto 139
      // 135: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 138: athrow
      // 139: iload 4
      // 13b: ifne 219
      // 13e: aload 0
      // 13f: goto 146
      // 142: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 145: athrow
      // 146: invokevirtual com/google/gson/JsonElement.getAsJsonPrimitive ()Lcom/google/gson/JsonPrimitive;
      // 149: astore 5
      // 14b: aload 5
      // 14d: invokevirtual com/google/gson/JsonPrimitive.isBoolean ()Z
      // 150: iload 4
      // 152: ifeq 1a0
      // 155: ifeq 188
      // 158: goto 15f
      // 15b: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 15e: athrow
      // 15f: aload 1
      // 160: aload 5
      // 162: invokevirtual com/google/gson/JsonPrimitive.getAsBoolean ()Z
      // 165: iload 4
      // 167: ifeq 17c
      // 16a: goto 171
      // 16d: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 170: athrow
      // 171: ifeq 17f
      // 174: goto 17b
      // 177: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 17a: athrow
      // 17b: bipush 2
      // 17c: goto 180
      // 17f: bipush 1
      // 180: invokevirtual java/io/DataOutputStream.writeByte (I)V
      // 183: iload 4
      // 185: ifne 219
      // 188: aload 5
      // 18a: iload 4
      // 18c: ifeq 1c7
      // 18f: goto 196
      // 192: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 195: athrow
      // 196: invokevirtual com/google/gson/JsonPrimitive.isString ()Z
      // 199: goto 1a0
      // 19c: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 19f: athrow
      // 1a0: ifeq 1be
      // 1a3: aload 1
      // 1a4: bipush 3
      // 1a5: invokevirtual java/io/DataOutputStream.writeByte (I)V
      // 1a8: aload 5
      // 1aa: invokevirtual com/google/gson/JsonPrimitive.getAsString ()Ljava/lang/String;
      // 1ad: aload 1
      // 1ae: aload 2
      // 1af: invokestatic sakura/pvp/PvpHelper3.fn1 (Ljava/lang/String;Ljava/io/DataOutputStream;Ljava/util/Map;)V
      // 1b2: iload 4
      // 1b4: ifne 219
      // 1b7: goto 1be
      // 1ba: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1bd: athrow
      // 1be: aload 5
      // 1c0: goto 1c7
      // 1c3: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1c6: athrow
      // 1c7: invokevirtual com/google/gson/JsonPrimitive.getAsString ()Ljava/lang/String;
      // 1ca: astore 6
      // 1cc: aload 6
      // 1ce: invokestatic java/lang/Long.parseLong (Ljava/lang/String;)J
      // 1d1: lstore 7
      // 1d3: iload 4
      // 1d5: ifeq 207
      // 1d8: lload 7
      // 1da: invokestatic java/lang/Long.toString (J)Ljava/lang/String;
      // 1dd: aload 6
      // 1df: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1e2: ifeq 208
      // 1e5: goto 1ec
      // 1e8: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1eb: athrow
      // 1ec: aload 1
      // 1ed: bipush 7
      // 1ef: invokevirtual java/io/DataOutputStream.writeByte (I)V
      // 1f2: aload 1
      // 1f3: lload 7
      // 1f5: bipush 1
      // 1f6: lshl
      // 1f7: lload 7
      // 1f9: bipush 63
      // 1fb: lshr
      // 1fc: lxor
      // 1fd: invokestatic sakura/pvp/PvpHelper3.fn1 (Ljava/io/DataOutputStream;J)V
      // 200: goto 207
      // 203: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 206: athrow
      // 207: return
      // 208: goto 20d
      // 20b: astore 7
      // 20d: aload 1
      // 20e: bipush 4
      // 20f: invokevirtual java/io/DataOutputStream.writeByte (I)V
      // 212: aload 6
      // 214: aload 1
      // 215: aload 2
      // 216: invokestatic sakura/pvp/PvpHelper3.fn1 (Ljava/lang/String;Ljava/io/DataOutputStream;Ljava/util/Map;)V
      // 219: return
   }

   private static JsonElement fn1(DataInputStream param0, List<String> param1, int param2) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/pvp/PvpHelper1.fn2 ()I
      // 003: istore 3
      // 004: iload 2
      // 005: iload 3
      // 006: ifne 027
      // 009: bipush 16
      // 00b: if_icmple 023
      // 00e: goto 015
      // 011: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 014: athrow
      // 015: new java/io/IOException
      // 018: dup
      // 019: ldc "Config too deep"
      // 01b: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 01e: athrow
      // 01f: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 022: athrow
      // 023: aload 0
      // 024: invokevirtual java/io/DataInputStream.readUnsignedByte ()I
      // 027: tableswitch 413 0 7 45 55 73 91 110 151 289 380
      // 054: getstatic com/google/gson/JsonNull.INSTANCE Lcom/google/gson/JsonNull;
      // 057: astore 4
      // 059: aload 4
      // 05b: goto 1cf
      // 05e: new com/google/gson/JsonPrimitive
      // 061: dup
      // 062: bipush 0
      // 063: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 066: invokespecial com/google/gson/JsonPrimitive.<init> (Ljava/lang/Boolean;)V
      // 069: astore 4
      // 06b: aload 4
      // 06d: goto 1cf
      // 070: new com/google/gson/JsonPrimitive
      // 073: dup
      // 074: bipush 1
      // 075: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 078: invokespecial com/google/gson/JsonPrimitive.<init> (Ljava/lang/Boolean;)V
      // 07b: astore 4
      // 07d: aload 4
      // 07f: goto 1cf
      // 082: new com/google/gson/JsonPrimitive
      // 085: dup
      // 086: aload 0
      // 087: aload 1
      // 088: invokestatic sakura/pvp/PvpHelper3.fn1 (Ljava/io/DataInputStream;Ljava/util/List;)Ljava/lang/String;
      // 08b: invokespecial com/google/gson/JsonPrimitive.<init> (Ljava/lang/String;)V
      // 08e: astore 4
      // 090: aload 4
      // 092: goto 1cf
      // 095: new com/google/gson/JsonPrimitive
      // 098: dup
      // 099: new java/math/BigDecimal
      // 09c: dup
      // 09d: aload 0
      // 09e: aload 1
      // 09f: invokestatic sakura/pvp/PvpHelper3.fn1 (Ljava/io/DataInputStream;Ljava/util/List;)Ljava/lang/String;
      // 0a2: invokespecial java/math/BigDecimal.<init> (Ljava/lang/String;)V
      // 0a5: invokespecial com/google/gson/JsonPrimitive.<init> (Ljava/lang/Number;)V
      // 0a8: astore 4
      // 0aa: aload 4
      // 0ac: goto 1cf
      // 0af: astore 5
      // 0b1: new java/io/IOException
      // 0b4: dup
      // 0b5: ldc_w "Invalid number"
      // 0b8: aload 5
      // 0ba: invokespecial java/io/IOException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0bd: athrow
      // 0be: aload 0
      // 0bf: ldc 1048576
      // 0c1: invokestatic sakura/pvp/PvpHelper3.fn1 (Ljava/io/DataInputStream;I)I
      // 0c4: istore 5
      // 0c6: iload 5
      // 0c8: aload 0
      // 0c9: invokevirtual java/io/DataInputStream.available ()I
      // 0cc: bipush 2
      // 0cd: idiv
      // 0ce: if_icmple 0e0
      // 0d1: new java/io/IOException
      // 0d4: dup
      // 0d5: ldc_w "Invalid object size"
      // 0d8: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 0db: athrow
      // 0dc: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0df: athrow
      // 0e0: new com/google/gson/JsonObject
      // 0e3: dup
      // 0e4: invokespecial com/google/gson/JsonObject.<init> ()V
      // 0e7: astore 6
      // 0e9: bipush 0
      // 0ea: istore 7
      // 0ec: iload 7
      // 0ee: iload 5
      // 0f0: if_icmpge 13f
      // 0f3: aload 0
      // 0f4: aload 1
      // 0f5: invokestatic sakura/pvp/PvpHelper3.fn1 (Ljava/io/DataInputStream;Ljava/util/List;)Ljava/lang/String;
      // 0f8: astore 8
      // 0fa: aload 6
      // 0fc: iload 3
      // 0fd: ifne 141
      // 100: aload 8
      // 102: iload 3
      // 103: ifne 12d
      // 106: goto 10d
      // 109: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 10c: athrow
      // 10d: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 110: ifeq 129
      // 113: goto 11a
      // 116: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 119: athrow
      // 11a: new java/io/IOException
      // 11d: dup
      // 11e: ldc_w "Duplicate key"
      // 121: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 124: athrow
      // 125: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 128: athrow
      // 129: aload 6
      // 12b: aload 8
      // 12d: aload 0
      // 12e: aload 1
      // 12f: iload 2
      // 130: bipush 1
      // 131: iadd
      // 132: invokestatic sakura/pvp/PvpHelper3.fn1 (Ljava/io/DataInputStream;Ljava/util/List;I)Lcom/google/gson/JsonElement;
      // 135: invokevirtual com/google/gson/JsonObject.add (Ljava/lang/String;Lcom/google/gson/JsonElement;)V
      // 138: iinc 7 1
      // 13b: iload 3
      // 13c: ifeq 0ec
      // 13f: aload 6
      // 141: astore 4
      // 143: aload 4
      // 145: goto 1cf
      // 148: aload 0
      // 149: ldc 1048576
      // 14b: invokestatic sakura/pvp/PvpHelper3.fn1 (Ljava/io/DataInputStream;I)I
      // 14e: istore 5
      // 150: iload 5
      // 152: aload 0
      // 153: invokevirtual java/io/DataInputStream.available ()I
      // 156: if_icmple 168
      // 159: new java/io/IOException
      // 15c: dup
      // 15d: ldc_w "Invalid array size"
      // 160: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 163: athrow
      // 164: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 167: athrow
      // 168: new com/google/gson/JsonArray
      // 16b: dup
      // 16c: invokespecial com/google/gson/JsonArray.<init> ()V
      // 16f: astore 6
      // 171: bipush 0
      // 172: istore 7
      // 174: iload 7
      // 176: iload 5
      // 178: if_icmpge 19a
      // 17b: aload 6
      // 17d: iload 3
      // 17e: ifne 19c
      // 181: aload 0
      // 182: aload 1
      // 183: iload 2
      // 184: bipush 1
      // 185: iadd
      // 186: invokestatic sakura/pvp/PvpHelper3.fn1 (Ljava/io/DataInputStream;Ljava/util/List;I)Lcom/google/gson/JsonElement;
      // 189: invokevirtual com/google/gson/JsonArray.add (Lcom/google/gson/JsonElement;)V
      // 18c: iinc 7 1
      // 18f: iload 3
      // 190: ifeq 174
      // 193: goto 19a
      // 196: invokestatic sakura/pvp/PvpHelper3.fn2 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 199: athrow
      // 19a: aload 6
      // 19c: astore 4
      // 19e: aload 4
      // 1a0: goto 1cf
      // 1a3: aload 0
      // 1a4: invokestatic sakura/pvp/PvpHelper3.fn1 (Ljava/io/DataInputStream;)J
      // 1a7: lstore 5
      // 1a9: new com/google/gson/JsonPrimitive
      // 1ac: dup
      // 1ad: lload 5
      // 1af: bipush 1
      // 1b0: lushr
      // 1b1: lload 5
      // 1b3: lconst_1
      // 1b4: land
      // 1b5: lneg
      // 1b6: lxor
      // 1b7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ba: invokespecial com/google/gson/JsonPrimitive.<init> (Ljava/lang/Number;)V
      // 1bd: astore 4
      // 1bf: aload 4
      // 1c1: goto 1cf
      // 1c4: new java/io/IOException
      // 1c7: dup
      // 1c8: ldc_w "Invalid value tag"
      // 1cb: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 1ce: athrow
      // 1cf: areturn
      return null;
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException fn2(Throwable var0) throws T {
      throw (T)var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      long[] IlIIlIlIllIlIIIIlI = null;
      String[] IlllIIllIIIlllIlIl = null;
      long[] IllllllIlIlIIlIlll = null;
      char[] var46 = null;
      String[] var21 = new String[16];
      int var19 = 0;
      String var18 = "\u001fÚ\u001dEnøGª\u0098ì\u0001=ñô\u000e\u0099\u0092ÍLtÙ\u0004\u008eè|\u000b²Gi\u000f!\u0005\u0089\u0098âª7{[\u0012\u0015½\u00975\u009a\u0012i4Ó\u0098·C|Ýð\u0005ýä\u008eþ%d+q\u0012\u008aú¯A8x\u008dºÛþ%{\u0087îjºBã\r\u001e1=8jWÇ_³s\u0013\u0084 \u0013OÕ\u0017¤/Äo-\u009c\u000b§3ÄÔfåi\u0007\u0015\u000e\u000e;?y*\u007fÏZ\u0091æ$á¢\u0003\u0017\u009bùÿÆ7\u0098õ÷\u0003wX=²Ìx$rú¹n«6Ú\u000elMs·£¦þa\u00ad\u0085æ\u0007\u007f\f\rE¼üü\u0091i\u0018\u0087ÝÂÅ\u0000³\u001a=´Y\u0088æAV\u009d¶\u0016JþìäP_©VÈtÛ;tÄ\u0001w\u0013¦u*°\u0088F\u009b}\u0019\u0006}d\u008c\u0015\u0001Ûfp6\u000f*CèPÎ³²Xëv\u00031U¤Â";
      int var20 = "\u001fÚ\u001dEnøGª\u0098ì\u0001=ñô\u000e\u0099\u0092ÍLtÙ\u0004\u008eè|\u000b²Gi\u000f!\u0005\u0089\u0098âª7{[\u0012\u0015½\u00975\u009a\u0012i4Ó\u0098·C|Ýð\u0005ýä\u008eþ%d+q\u0012\u008aú¯A8x\u008dºÛþ%{\u0087îjºBã\r\u001e1=8jWÇ_³s\u0013\u0084 \u0013OÕ\u0017¤/Äo-\u009c\u000b§3ÄÔfåi\u0007\u0015\u000e\u000e;?y*\u007fÏZ\u0091æ$á¢\u0003\u0017\u009bùÿÆ7\u0098õ÷\u0003wX=²Ìx$rú¹n«6Ú\u000elMs·£¦þa\u00ad\u0085æ\u0007\u007f\f\rE¼üü\u0091i\u0018\u0087ÝÂÅ\u0000³\u001a=´Y\u0088æAV\u009d¶\u0016JþìäP_©VÈtÛ;tÄ\u0001w\u0013¦u*°\u0088F\u009b}\u0019\u0006}d\u008c\u0015\u0001Ûfp6\u000f*CèPÎ³²Xëv\u00031U¤Â"
         .length();
      char var17 = 14;
      int var26 = -1;

      label88:
      while (true) {
         byte var10000 = 115;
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
                     case 0 -> 100;
                     case 1 -> 5;
                     case 2 -> 121;
                     case 3 -> 97;
                     case 4 -> 43;
                     case 5 -> 69;
                     default -> 119;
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
                     IlllIIllIIIlllIlIl = var21;
                     long var8 = 1533414161064256785L;
                     long[] var14 = new long[17];
                     int var11 = 0;
                     String var12 = "ñ|\u009fÕ Y\u008c\u0081\u0013p¼å\u000bÅ!¨Ò´@I\u000570Õ(\u009b|\u0085òÛz\u000f8\u0017Á=4¤\u008dL`\">/r<$\u0095\u0087><\u0004ùô^ü\u0091»¡^\u008a\u0002u\u008a\u0091QæÚlQ \u008a.bü®\bÌ¾\u0094\u0096/·ÜÉûÞq\u001au`6\u0003ó\u0099\u009aìtªT¼¾\u000f|\r*\u007fnâouÿâ\u0007V\u001f\u0090²¢Â";
                     int var13 = "ñ|\u009fÕ Y\u008c\u0081\u0013p¼å\u000bÅ!¨Ò´@I\u000570Õ(\u009b|\u0085òÛz\u000f8\u0017Á=4¤\u008dL`\">/r<$\u0095\u0087><\u0004ùô^ü\u0091»¡^\u008a\u0002u\u008a\u0091QæÚlQ \u008a.bü®\bÌ¾\u0094\u0096/·ÜÉûÞq\u001au`6\u0003ó\u0099\u009aìtªT¼¾\u000f|\r*\u007fnâouÿâ\u0007V\u001f\u0090²¢Â"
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
                                    IllllllIlIlIIlIlll = var14;

                                    intVal2 = 16;
                                    intVal1 = 1048576;
                                    long var0 = 3816108595702160325L;
                                    long[] var6 = new long[4];
                                    int var3 = 0;
                                    String var4 = "[î0¥ÿ\u0018\u0095p\u009fgd\t³×S8";
                                    int var5 = "[î0¥ÿ\u0018\u0095p\u009fgd\t³×S8".length();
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
                                                   IlIIlIlIllIlIIIIlI = var6;

                                                   break label999;
                                                }
                                                break;
                                             default:
                                                var29[var40] = var71;
                                                if (var2 < var5) {
                                                   continue label52;
                                                }

                                                var4 = "söûu\u0092\u0088\u0093\u0096i¸\u001cC¤\u000f.ó";
                                                var5 = "söûu\u0092\u0088\u0093\u0096i¸\u001cC¤\u000f.ó".length();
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

                                 var12 = "ü¢ \u0087ß\u008d\u0092ò\u000e-åvÆá¬ ";
                                 var13 = "ü¢ \u0087ß\u008d\u0092ò\u000e-åvÆá¬ ".length();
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

                  var18 = "mp:yã\u0016\u009f\u001eò\u0007?¨~\u0088ÊËE\u0018óÒé-\u0099\u009cÐO\u001e8\u0019älÙ¶]\u0016D\u001eM\tC\u0014/";
                  var20 = "mp:yã\u0016\u009f\u001eò\u0007?¨~\u0088ÊËE\u0018óÒé-\u0099\u009cÐO\u001e8\u0019älÙ¶]\u0016D\u001eM\tC\u0014/".length();
                  var17 = 17;
                  var26 = -1;
            }

            var10000 = 50;
            var10001 = var18.substring(++var26, var26 + var17);
            var10002 = 0;
         }
      }
         }
   }
}
