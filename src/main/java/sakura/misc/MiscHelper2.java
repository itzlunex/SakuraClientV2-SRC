package sakura.misc;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.HexFormat;

public final class MiscHelper2 {
   public static final String str1 = "sakura-fabric-1.21.11-bundle";
   public static final String str2 = "https://sakura-client-updates.sakura-releases-6767.workers.dev/";
   public static final int intVal1 = 33554432;
   private static volatile MiscRecord2 field1;

   public static byte[] fn5(String param0, int param1) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: bipush 0
      // 001: istore 2
      // 002: iload 2
      // 003: bipush 6
      // 005: if_icmpge 14a
      // 008: aload 0
      // 009: invokestatic java/net/URI.create (Ljava/lang/String;)Ljava/net/URI;
      // 00c: invokevirtual java/net/URI.toURL ()Ljava/net/URL;
      // 00f: astore 3
      // 010: aload 0
      // 011: ldc "https://sakura-client-updates.sakura-releases-6767.workers.dev/"
      // 013: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 016: ifeq 029
      // 019: aload 3
      // 01a: invokevirtual java/net/URL.getProtocol ()Ljava/lang/String;
      // 01d: ldc "https"
      // 01f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 022: ifne 034
      // 025: goto 029
      // 028: athrow
      // 029: new java/io/IOException
      // 02c: dup
      // 02d: ldc "Unexpected asset host"
      // 02f: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 032: athrow
      // 033: athrow
      // 034: aload 3
      // 035: invokevirtual java/net/URL.openConnection ()Ljava/net/URLConnection;
      // 038: checkcast java/net/HttpURLConnection
      // 03b: astore 4
      // 03d: aload 4
      // 03f: sipush 6000
      // 042: invokevirtual java/net/HttpURLConnection.setConnectTimeout (I)V
      // 045: aload 4
      // 047: sipush 12000
      // 04a: invokevirtual java/net/HttpURLConnection.setReadTimeout (I)V
      // 04d: aload 4
      // 04f: bipush 0
      // 050: invokevirtual java/net/HttpURLConnection.setUseCaches (Z)V
      // 053: aload 4
      // 055: bipush 0
      // 056: invokevirtual java/net/HttpURLConnection.setInstanceFollowRedirects (Z)V
      // 059: aload 4
      // 05b: invokevirtual java/net/HttpURLConnection.getResponseCode ()I
      // 05e: istore 5
      // 060: sipush 301
      // 063: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 066: sipush 302
      // 069: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 06c: sipush 303
      // 06f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 072: sipush 307
      // 075: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 078: sipush 308
      // 07b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07e: invokestatic java/util/Set.of (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Set;
      // 081: iload 5
      // 083: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 086: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 08b: ifeq 0a8
      // 08e: aload 3
      // 08f: invokevirtual java/net/URL.toURI ()Ljava/net/URI;
      // 092: aload 4
      // 094: ldc "Location"
      // 096: invokevirtual java/net/HttpURLConnection.getHeaderField (Ljava/lang/String;)Ljava/lang/String;
      // 099: invokevirtual java/net/URI.resolve (Ljava/lang/String;)Ljava/net/URI;
      // 09c: invokevirtual java/net/URI.toString ()Ljava/lang/String;
      // 09f: astore 0
      // 0a0: aload 4
      // 0a2: invokevirtual java/net/HttpURLConnection.disconnect ()V
      // 0a5: goto 144
      // 0a8: iload 5
      // 0aa: sipush 200
      // 0ad: if_icmpeq 0c0
      // 0b0: new java/io/IOException
      // 0b3: dup
      // 0b4: iload 5
      // 0b6: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "Release service returned HTTP \u0001" ]
      // 0bb: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 0be: athrow
      // 0bf: athrow
      // 0c0: aload 4
      // 0c2: invokevirtual java/net/HttpURLConnection.getContentLengthLong ()J
      // 0c5: iload 1
      // 0c6: i2l
      // 0c7: lcmp
      // 0c8: ifle 0d6
      // 0cb: new java/io/IOException
      // 0ce: dup
      // 0cf: ldc "Asset exceeds size limit"
      // 0d1: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 0d4: athrow
      // 0d5: athrow
      // 0d6: aload 4
      // 0d8: invokevirtual java/net/HttpURLConnection.getInputStream ()Ljava/io/InputStream;
      // 0db: astore 6
      // 0dd: aload 6
      // 0df: iload 1
      // 0e0: bipush 1
      // 0e1: iadd
      // 0e2: invokevirtual java/io/InputStream.readNBytes (I)[B
      // 0e5: astore 7
      // 0e7: aload 7
      // 0e9: arraylength
      // 0ea: iload 1
      // 0eb: if_icmple 0f9
      // 0ee: new java/io/IOException
      // 0f1: dup
      // 0f2: ldc "Oversized asset"
      // 0f4: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 0f7: athrow
      // 0f8: athrow
      // 0f9: aload 7
      // 0fb: astore 8
      // 0fd: aload 6
      // 0ff: ifnull 10b
      // 102: aload 6
      // 104: invokevirtual java/io/InputStream.close ()V
      // 107: goto 10b
      // 10a: athrow
      // 10b: aload 4
      // 10d: invokevirtual java/net/HttpURLConnection.disconnect ()V
      // 110: aload 8
      // 112: areturn
      // 113: astore 7
      // 115: aload 6
      // 117: ifnull 12b
      // 11a: aload 6
      // 11c: invokevirtual java/io/InputStream.close ()V
      // 11f: goto 12b
      // 122: astore 8
      // 124: aload 7
      // 126: aload 8
      // 128: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 12b: aload 7
      // 12d: athrow
      // 12e: astore 5
      // 130: new java/io/IOException
      // 133: dup
      // 134: ldc "Invalid redirect"
      // 136: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 139: athrow
      // 13a: astore 9
      // 13c: aload 4
      // 13e: invokevirtual java/net/HttpURLConnection.disconnect ()V
      // 141: aload 9
      // 143: athrow
      // 144: iinc 2 1
      // 147: goto 002
      // 14a: new java/io/IOException
      // 14d: dup
      // 14e: ldc "Too many redirects"
      // 150: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 153: athrow
      return null;
   }

   public static String fn6(byte[] var0) throws Exception {
      return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(var0));
   }

   public static PublicKey fn611() throws Exception {
      InputStream var0 = MiscHelper2.class.getResourceAsStream("release.der");

      PublicKey var1;
      try {
         var1 = KeyFactory.getInstance("Ed25519").generatePublic(new X509EncodedKeySpec(var0.readAllBytes()));
      } catch (Throwable var5) {
         if (var0 != null) {
            try {
               var0.close();
            } catch (Throwable var3) {
               var5.addSuppressed(var3);
            }
         }

         throw var5;
      }

      try {
         if (var0 != null) {
            var0.close();
         }

         return var1;
      } catch (Throwable var4) {
         throw var4;
      }
   }

   public static MiscRecord1 fn1(byte[] param0, PublicKey param1) throws Exception {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: arraylength
      // 02: bipush 64
      // 04: if_icmple 13
      // 07: aload 0
      // 08: arraylength
      // 09: sipush 512
      // 0c: if_icmple 1e
      // 0f: goto 13
      // 12: athrow
      // 13: new java/security/SignatureException
      // 16: dup
      // 17: ldc "Invalid release header"
      // 19: invokespecial java/security/SignatureException.<init> (Ljava/lang/String;)V
      // 1c: athrow
      // 1d: athrow
      // 1e: ldc "Ed25519"
      // 20: invokestatic java/security/Signature.getInstance (Ljava/lang/String;)Ljava/security/Signature;
      // 23: astore 2
      // 24: aload 2
      // 25: aload 1
      // 26: invokevirtual java/security/Signature.initVerify (Ljava/security/PublicKey;)V
      // 29: aload 2
      // 2a: aload 0
      // 2b: bipush 64
      // 2d: aload 0
      // 2e: arraylength
      // 2f: bipush 64
      // 31: isub
      // 32: invokevirtual java/security/Signature.update ([BII)V
      // 35: aload 2
      // 36: aload 0
      // 37: bipush 0
      // 38: bipush 64
      // 3a: invokevirtual java/security/Signature.verify ([BII)Z
      // 3d: ifne 4b
      // 40: new java/security/SignatureException
      // 43: dup
      // 44: ldc "Release signature rejected"
      // 46: invokespecial java/security/SignatureException.<init> (Ljava/lang/String;)V
      // 49: athrow
      // 4a: athrow
      // 4b: new java/lang/String
      // 4e: dup
      // 4f: aload 0
      // 50: bipush 64
      // 52: aload 0
      // 53: arraylength
      // 54: bipush 64
      // 56: isub
      // 57: getstatic java/nio/charset/StandardCharsets.US_ASCII Ljava/nio/charset/Charset;
      // 5a: invokespecial java/lang/String.<init> ([BIILjava/nio/charset/Charset;)V
      // 5d: astore 3
      // 5e: aload 3
      // 5f: ldc_w " "
      // 62: bipush -1
      // 63: invokevirtual java/lang/String.split (Ljava/lang/String;I)[Ljava/lang/String;
      // 66: astore 4
      // 68: aload 4
      // 6a: arraylength
      // 6b: bipush 3
      // 6c: if_icmpne a1
      // 6f: ldc "sakura-fabric-1.21.11-bundle"
      // 71: aload 4
      // 73: bipush 0
      // 74: aaload
      // 75: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 78: ifeq a1
      // 7b: goto 7f
      // 7e: athrow
      // 7f: aload 4
      // 81: bipush 1
      // 82: aaload
      // 83: ldc_w "[1-9][0-9]{0,14}"
      // 86: invokevirtual java/lang/String.matches (Ljava/lang/String;)Z
      // 89: ifeq a1
      // 8c: goto 90
      // 8f: athrow
      // 90: aload 4
      // 92: bipush 2
      // 93: aaload
      // 94: ldc_w "[a-f0-9]{64}"
      // 97: invokevirtual java/lang/String.matches (Ljava/lang/String;)Z
      // 9a: ifne ad
      // 9d: goto a1
      // a0: athrow
      // a1: new java/security/SignatureException
      // a4: dup
      // a5: ldc_w "Incompatible release"
      // a8: invokespecial java/security/SignatureException.<init> (Ljava/lang/String;)V
      // ab: athrow
      // ac: athrow
      // ad: new sakura/misc/MiscRecord1
      // b0: dup
      // b1: aload 4
      // b3: bipush 1
      // b4: aaload
      // b5: invokestatic java/lang/Long.parseLong (Ljava/lang/String;)J
      // b8: aload 4
      // ba: bipush 2
      // bb: aaload
      // bc: invokespecial sakura/misc/MiscRecord1.<init> (JLjava/lang/String;)V
      // bf: areturn
      return null;
   }

   public static void fn2(Path var0, byte[] var1) throws Exception {
      Path var2 = Files.createTempFile(var0.getParent(), "sakura-", ".tmp");

      try {
         Files.write(var2, var1);
         Files.move(var2, var0, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
      } finally {
         Files.deleteIfExists(var2);
      }
   }

   public static void fn1(Path param0, MiscRecord1 param1) throws Exception {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokeinterface java/nio/file/Path.getFileName ()Ljava/nio/file/Path; 1
      // 06: invokeinterface java/nio/file/Path.toString ()Ljava/lang/String; 1
      // 0b: aload 1
      // 0c: invokevirtual sakura/misc/MiscRecord1.fn606 ()Ljava/lang/String;
      // 0f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 12: ifeq 39
      // 15: aload 0
      // 16: invokestatic java/nio/file/Files.size (Ljava/nio/file/Path;)J
      // 19: ldc2_w 33554432
      // 1c: lcmp
      // 1d: ifgt 39
      // 20: goto 24
      // 23: athrow
      // 24: aload 0
      // 25: invokestatic java/nio/file/Files.readAllBytes (Ljava/nio/file/Path;)[B
      // 28: invokestatic sakura/misc/MiscHelper2.fn6 ([B)Ljava/lang/String;
      // 2b: aload 1
      // 2c: invokevirtual sakura/misc/MiscRecord1.fn608 ()Ljava/lang/String;
      // 2f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 32: ifne 45
      // 35: goto 39
      // 38: athrow
      // 39: new java/lang/SecurityException
      // 3c: dup
      // 3d: ldc_w "Runtime digest mismatch"
      // 40: invokespecial java/lang/SecurityException.<init> (Ljava/lang/String;)V
      // 43: athrow
      // 44: athrow
      // 45: return
   }

   public static void fn1(Path param0, long param1, MiscApi1 param3) throws Exception {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 3
      // 01: ldc_w "https://sakura-client-updates.sakura-releases-6767.workers.dev/release.bin"
      // 04: sipush 512
      // 07: invokeinterface sakura/misc/MiscApi1.fn4 (Ljava/lang/String;I)[B 3
      // 0c: astore 4
      // 0e: aload 4
      // 10: invokestatic sakura/misc/MiscHelper2.fn611 ()Ljava/security/PublicKey;
      // 13: invokestatic sakura/misc/MiscHelper2.fn1 ([BLjava/security/PublicKey;)Lsakura/misc/MiscRecord1;
      // 16: astore 5
      // 18: aload 5
      // 1a: invokevirtual sakura/misc/MiscRecord1.fn607 ()J
      // 1d: lload 1
      // 1e: lcmp
      // 1f: ifgt 2d
      // 22: getstatic java/lang/System.out Ljava/io/PrintStream;
      // 25: ldc_w "[Sakura] No newer signed build"
      // 28: invokevirtual java/io/PrintStream.println (Ljava/lang/String;)V
      // 2b: return
      // 2c: athrow
      // 2d: aload 0
      // 2e: ldc_w "sakura-releases/downloads"
      // 31: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 36: astore 6
      // 38: aload 6
      // 3a: bipush 0
      // 3b: anewarray 300
      // 3e: invokestatic java/nio/file/Files.createDirectories (Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;
      // 41: pop
      // 42: aload 6
      // 44: aload 5
      // 46: invokevirtual sakura/misc/MiscRecord1.fn606 ()Ljava/lang/String;
      // 49: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 4e: astore 7
      // 50: aload 3
      // 51: ldc_w "https://sakura-client-updates.sakura-releases-6767.workers.dev/Sakura-Loader.jar"
      // 54: ldc 33554432
      // 56: invokeinterface sakura/misc/MiscApi1.fn4 (Ljava/lang/String;I)[B 3
      // 5b: astore 8
      // 5d: aload 8
      // 5f: arraylength
      // 60: ldc 33554432
      // 62: if_icmpgt 79
      // 65: aload 8
      // 67: invokestatic sakura/misc/MiscHelper2.fn6 ([B)Ljava/lang/String;
      // 6a: aload 5
      // 6c: invokevirtual sakura/misc/MiscRecord1.fn608 ()Ljava/lang/String;
      // 6f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 72: ifne 85
      // 75: goto 79
      // 78: athrow
      // 79: new java/lang/SecurityException
      // 7c: dup
      // 7d: ldc_w "Runtime digest mismatch"
      // 80: invokespecial java/lang/SecurityException.<init> (Ljava/lang/String;)V
      // 83: athrow
      // 84: athrow
      // 85: aload 7
      // 87: aload 8
      // 89: invokestatic sakura/misc/MiscHelper2.fn2 (Ljava/nio/file/Path;[B)V
      // 8c: aload 7
      // 8e: aload 5
      // 90: invokestatic sakura/misc/MiscHelper2.fn1 (Ljava/nio/file/Path;Lsakura/misc/MiscRecord1;)V
      // 93: aload 6
      // 95: aload 5
      // 97: invokevirtual sakura/misc/MiscRecord1.fn606 ()Ljava/lang/String;
      // 9a: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001.sig" ]
      // 9f: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // a4: aload 4
      // a6: invokestatic sakura/misc/MiscHelper2.fn2 (Ljava/nio/file/Path;[B)V
      // a9: new sakura/misc/MiscRecord2
      // ac: dup
      // ad: aload 7
      // af: aload 5
      // b1: invokespecial sakura/misc/MiscRecord2.<init> (Ljava/nio/file/Path;Lsakura/misc/MiscRecord1;)V
      // b4: putstatic sakura/misc/MiscHelper2.field1 Lsakura/misc/MiscRecord2;
      // b7: getstatic java/lang/System.out Ljava/io/PrintStream;
      // ba: aload 5
      // bc: invokevirtual sakura/misc/MiscRecord1.fn607 ()J
      // bf: invokedynamic makeConcatWithConstants (J)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "[Sakura] Verified build \u0001; installing on normal game shutdown" ]
      // c4: invokevirtual java/io/PrintStream.println (Ljava/lang/String;)V
      // c7: return
   }

   public static void fn15(Path param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic sakura/misc/MiscHelper2.field1 Lsakura/misc/MiscRecord2;
      // 03: astore 1
      // 04: aload 1
      // 05: ifnonnull 0a
      // 08: return
      // 09: athrow
      // 0a: aconst_null
      // 0b: putstatic sakura/misc/MiscHelper2.field1 Lsakura/misc/MiscRecord2;
      // 0e: aload 0
      // 0f: bipush 1
      // 10: anewarray 416
      // 13: dup
      // 14: bipush 0
      // 15: getstatic java/nio/file/LinkOption.NOFOLLOW_LINKS Ljava/nio/file/LinkOption;
      // 18: aastore
      // 19: invokestatic java/nio/file/Files.isRegularFile (Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
      // 1c: ifeq 33
      // 1f: aload 0
      // 20: invokeinterface java/nio/file/Path.getFileName ()Ljava/nio/file/Path; 1
      // 25: invokeinterface java/nio/file/Path.toString ()Ljava/lang/String; 1
      // 2a: ldc_w "Sakura-Loader.jar"
      // 2d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 30: ifne 3f
      // 33: new java/io/IOException
      // 36: dup
      // 37: ldc_w "Unexpected installation path"
      // 3a: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 3d: athrow
      // 3e: athrow
      // 3f: aload 1
      // 40: invokevirtual sakura/misc/MiscRecord2.fn609 ()Ljava/nio/file/Path;
      // 43: invokestatic java/nio/file/Files.readAllBytes (Ljava/nio/file/Path;)[B
      // 46: astore 2
      // 47: aload 2
      // 48: invokestatic sakura/misc/MiscHelper2.fn6 ([B)Ljava/lang/String;
      // 4b: aload 1
      // 4c: invokevirtual sakura/misc/MiscRecord2.fn610 ()Lsakura/misc/MiscRecord1;
      // 4f: invokevirtual sakura/misc/MiscRecord1.fn608 ()Ljava/lang/String;
      // 52: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 55: ifne 64
      // 58: new java/lang/SecurityException
      // 5b: dup
      // 5c: ldc_w "Staged update changed"
      // 5f: invokespecial java/lang/SecurityException.<init> (Ljava/lang/String;)V
      // 62: athrow
      // 63: athrow
      // 64: aload 0
      // 65: invokestatic java/nio/file/Files.readAllBytes (Ljava/nio/file/Path;)[B
      // 68: astore 3
      // 69: ldc_w sakura/misc/MiscHelper1
      // 6c: invokevirtual java/lang/Class.getProtectionDomain ()Ljava/security/ProtectionDomain;
      // 6f: invokevirtual java/security/ProtectionDomain.getCodeSource ()Ljava/security/CodeSource;
      // 72: astore 4
      // 74: aload 4
      // 76: ifnull 8f
      // 79: aload 0
      // 7a: aload 4
      // 7c: invokevirtual java/security/CodeSource.getLocation ()Ljava/net/URL;
      // 7f: invokevirtual java/net/URL.toURI ()Ljava/net/URI;
      // 82: invokestatic java/nio/file/Path.of (Ljava/net/URI;)Ljava/nio/file/Path;
      // 85: invokestatic java/nio/file/Files.isSameFile (Ljava/nio/file/Path;Ljava/nio/file/Path;)Z
      // 88: ifne 9b
      // 8b: goto 8f
      // 8e: athrow
      // 8f: new java/io/IOException
      // 92: dup
      // 93: ldc_w "Running loader does not match install path"
      // 96: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 99: athrow
      // 9a: athrow
      // 9b: aload 1
      // 9c: invokevirtual sakura/misc/MiscRecord2.fn609 ()Ljava/nio/file/Path;
      // 9f: ldc_w "previous.jar.bak"
      // a2: invokeinterface java/nio/file/Path.resolveSibling (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // a7: aload 3
      // a8: invokestatic sakura/misc/MiscHelper2.fn2 (Ljava/nio/file/Path;[B)V
      // ab: aload 0
      // ac: aload 2
      // ad: invokestatic sakura/misc/MiscHelper2.fn2 (Ljava/nio/file/Path;[B)V
      // b0: getstatic java/lang/System.out Ljava/io/PrintStream;
      // b3: aload 1
      // b4: invokevirtual sakura/misc/MiscRecord2.fn610 ()Lsakura/misc/MiscRecord1;
      // b7: invokevirtual sakura/misc/MiscRecord1.fn607 ()J
      // ba: invokedynamic makeConcatWithConstants (J)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "[Sakura] Installed verified build \u0001 for next launch" ]
      // bf: invokevirtual java/io/PrintStream.println (Ljava/lang/String;)V
      // c2: goto dc
      // c5: astore 2
      // c6: getstatic java/lang/System.err Ljava/io/PrintStream;
      // c9: aload 2
      // ca: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // cd: aload 1
      // ce: invokevirtual sakura/misc/MiscRecord2.fn609 ()Ljava/nio/file/Path;
      // d1: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // d4: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "[Sakura] Automatic replacement failed: \u0001; verified download path \u0001" ]
      // d9: invokevirtual java/io/PrintStream.println (Ljava/lang/String;)V
      // dc: return
   }
}
