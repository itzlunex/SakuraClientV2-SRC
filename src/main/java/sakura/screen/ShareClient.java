package sakura.screen;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.HexFormat;

public final class ShareClient {
   public static String str1;

   public static boolean fn31(String var0) {
      return var0.matches("SKC_[A-Za-z0-9]{10}");
   }

   public static String fn32(String var0) {
      int var10000 = ClassicClickGuiScreen.fn366();
      URI var2 = URI.create(var0);
      int var1 = var10000;
      String var3 = var2.getHost();
      if (var1 != 0) {
         if (var3 == null) {
            throw new IllegalArgumentException("Use HTTPS or local loopback");
         }

         var3 = var2.getUserInfo();
      }

      if (var1 != 0) {
         if (var3 != null) {
            throw new IllegalArgumentException("Use HTTPS or local loopback");
         }

         var3 = var2.getFragment();
      }

      if (var1 != 0) {
         if (var3 != null) {
            throw new IllegalArgumentException("Use HTTPS or local loopback");
         }

         var3 = var2.getQuery();
      }

      if (var1 != 0) {
         if (var3 != null) {
            throw new IllegalArgumentException("Use HTTPS or local loopback");
         }

         var3 = "https";
      }

      String var10001 = var2.getScheme();
      if (var1 != 0) {
         if (!var3.equals(var10001)) {
            boolean var4 = "http".equals(var2.getScheme());
            if (var1 != 0) {
               if (!var4) {
                  throw new IllegalArgumentException("Use HTTPS or local loopback");
               }

               String var5 = var2.getHost();
               if (var1 == 0) {
                  return var5.replaceFirst("127.0.0.1", "");
               }

               var4 = var5.equals("127.0.0.1");
            }

            if (!var4) {
               throw new IllegalArgumentException("Use HTTPS or local loopback");
            }
         }

         var3 = var0;
         var10001 = "/+$";
      }

      return var3.replaceFirst(var10001, "");
   }

   public static String fn2(byte[] var0) throws Exception {
      return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(var0));
   }

   public static String fn33(String var0) throws Exception {
      int var10000 = ClassicClickGuiScreen.fn365();
      Path var2 = TexturePackProject.fn442().resolve("owner-" + fn2(var0.getBytes(StandardCharsets.UTF_8)));
      int var1 = var10000;
      Path var5 = var2;
      if (var1 == 0) {
         if (!Files.exists(var2)) {
            byte[] var3 = new byte[32];
            new SecureRandom().nextBytes(var3);
            TexturePackProject.fn1(var2, var3);
         }

         var5 = var2;
      }

      byte[] var4 = Files.readAllBytes(var5);
      var10000 = var4.length;
      if (var1 == 0) {
         var10000 = var10000 == 32 ? 1 : 0;
      }

      TexturePackProject.fn14(var10000 != 0);
      return HexFormat.of().formatHex(var4);
   }

   public static byte[] fn1(String param0, String param1, String param2, byte[] param3) throws Exception {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/screen/ClassicClickGuiScreen.fn365 ()I
      // 003: aload 0
      // 004: invokestatic sakura/screen/ShareClient.fn32 (Ljava/lang/String;)Ljava/lang/String;
      // 007: astore 5
      // 009: istore 4
      // 00b: aload 1
      // 00c: ldc "POST"
      // 00e: iload 4
      // 010: ifne 04b
      // 013: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 016: ifne 048
      // 019: goto 020
      // 01c: invokestatic sakura/screen/ShareClient.fn11 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 01f: athrow
      // 020: aload 2
      // 021: iload 4
      // 023: ifne 04a
      // 026: goto 02d
      // 029: invokestatic sakura/screen/ShareClient.fn11 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 02c: athrow
      // 02d: invokestatic sakura/screen/ShareClient.fn31 (Ljava/lang/String;)Z
      // 030: ifne 048
      // 033: goto 03a
      // 036: invokestatic sakura/screen/ShareClient.fn11 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 039: athrow
      // 03a: new java/io/IOException
      // 03d: dup
      // 03e: ldc "Expected SKC_ and ten letters or digits"
      // 040: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 043: athrow
      // 044: invokestatic sakura/screen/ShareClient.fn11 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 047: athrow
      // 048: aload 5
      // 04a: aload 1
      // 04b: iload 4
      // 04d: ifne 069
      // 050: ldc "POST"
      // 052: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 055: ifeq 068
      // 058: goto 05f
      // 05b: invokestatic sakura/screen/ShareClient.fn11 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 05e: athrow
      // 05f: ldc ""
      // 061: goto 06e
      // 064: invokestatic sakura/screen/ShareClient.fn11 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 067: athrow
      // 068: aload 2
      // 069: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "/\u0001" ]
      // 06e: ldc "/packs"
      // 070: swap
      // 071: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 076: invokestatic java/net/URI.create (Ljava/lang/String;)Ljava/net/URI;
      // 079: invokestatic java/net/http/HttpRequest.newBuilder (Ljava/net/URI;)Ljava/net/http/HttpRequest$Builder;
      // 07c: ldc2_w 25
      // 07f: invokestatic java/time/Duration.ofSeconds (J)Ljava/time/Duration;
      // 082: invokeinterface java/net/http/HttpRequest$Builder.timeout (Ljava/time/Duration;)Ljava/net/http/HttpRequest$Builder; 2
      // 087: astore 6
      // 089: aload 1
      // 08a: ldc "GET"
      // 08c: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 08f: ifne 0b0
      // 092: aload 6
      // 094: ldc "Authorization"
      // 096: aload 5
      // 098: invokestatic sakura/screen/ShareClient.fn33 (Ljava/lang/String;)Ljava/lang/String;
      // 09b: ldc "Bearer "
      // 09d: swap
      // 09e: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 0a3: invokeinterface java/net/http/HttpRequest$Builder.header (Ljava/lang/String;Ljava/lang/String;)Ljava/net/http/HttpRequest$Builder; 3
      // 0a8: pop
      // 0a9: goto 0b0
      // 0ac: invokestatic sakura/screen/ShareClient.fn11 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0af: athrow
      // 0b0: invokestatic java/net/http/HttpClient.newBuilder ()Ljava/net/http/HttpClient$Builder;
      // 0b3: ldc2_w 5
      // 0b6: invokestatic java/time/Duration.ofSeconds (J)Ljava/time/Duration;
      // 0b9: invokeinterface java/net/http/HttpClient$Builder.connectTimeout (Ljava/time/Duration;)Ljava/net/http/HttpClient$Builder; 2
      // 0be: invokeinterface java/net/http/HttpClient$Builder.build ()Ljava/net/http/HttpClient; 1
      // 0c3: astore 7
      // 0c5: aload 7
      // 0c7: aload 6
      // 0c9: aload 1
      // 0ca: aload 3
      // 0cb: iload 4
      // 0cd: ifne 0e5
      // 0d0: ifnonnull 0e4
      // 0d3: goto 0da
      // 0d6: invokestatic sakura/screen/ShareClient.fn11 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d9: athrow
      // 0da: invokestatic java/net/http/HttpRequest$BodyPublishers.noBody ()Ljava/net/http/HttpRequest$BodyPublisher;
      // 0dd: goto 0e8
      // 0e0: invokestatic sakura/screen/ShareClient.fn11 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e3: athrow
      // 0e4: aload 3
      // 0e5: invokestatic java/net/http/HttpRequest$BodyPublishers.ofByteArray ([B)Ljava/net/http/HttpRequest$BodyPublisher;
      // 0e8: invokeinterface java/net/http/HttpRequest$Builder.method (Ljava/lang/String;Ljava/net/http/HttpRequest$BodyPublisher;)Ljava/net/http/HttpRequest$Builder; 3
      // 0ed: invokeinterface java/net/http/HttpRequest$Builder.build ()Ljava/net/http/HttpRequest; 1
      // 0f2: invokestatic java/net/http/HttpResponse$BodyHandlers.ofInputStream ()Ljava/net/http/HttpResponse$BodyHandler;
      // 0f5: invokevirtual java/net/http/HttpClient.send (Ljava/net/http/HttpRequest;Ljava/net/http/HttpResponse$BodyHandler;)Ljava/net/http/HttpResponse;
      // 0f8: astore 8
      // 0fa: aload 8
      // 0fc: invokeinterface java/net/http/HttpResponse.body ()Ljava/lang/Object; 1
      // 101: checkcast java/io/InputStream
      // 104: astore 9
      // 106: aload 8
      // 108: invokeinterface java/net/http/HttpResponse.statusCode ()I 1
      // 10d: bipush 100
      // 10f: idiv
      // 110: bipush 2
      // 111: if_icmpeq 130
      // 114: new java/io/IOException
      // 117: dup
      // 118: aload 8
      // 11a: invokeinterface java/net/http/HttpResponse.statusCode ()I 1
      // 11f: ldc_w "Sharing service returned "
      // 122: swap
      // 123: invokedynamic makeConcatWithConstants (Ljava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 128: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 12b: athrow
      // 12c: invokestatic sakura/screen/ShareClient.fn11 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 12f: athrow
      // 130: aload 9
      // 132: ldc_w 8388609
      // 135: invokevirtual java/io/InputStream.readNBytes (I)[B
      // 138: astore 10
      // 13a: aload 10
      // 13c: arraylength
      // 13d: iload 4
      // 13f: ifne 157
      // 142: ldc_w 8388608
      // 145: if_icmpgt 15a
      // 148: goto 14f
      // 14b: invokestatic sakura/screen/ShareClient.fn11 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 14e: athrow
      // 14f: bipush 1
      // 150: goto 157
      // 153: invokestatic sakura/screen/ShareClient.fn11 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 156: athrow
      // 157: goto 15b
      // 15a: bipush 0
      // 15b: invokestatic sakura/screen/TexturePackProject.fn14 (Z)V
      // 15e: aload 1
      // 15f: ldc_w "DELETE"
      // 162: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 165: ifne 1af
      // 168: aload 3
      // 169: iload 4
      // 16b: ifne 181
      // 16e: goto 175
      // 171: invokestatic sakura/screen/ShareClient.fn11 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 174: athrow
      // 175: ifnonnull 184
      // 178: goto 17f
      // 17b: invokestatic sakura/screen/ShareClient.fn11 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 17e: athrow
      // 17f: aload 10
      // 181: goto 185
      // 184: aload 3
      // 185: invokestatic sakura/screen/ShareClient.fn2 ([B)Ljava/lang/String;
      // 188: aload 8
      // 18a: invokeinterface java/net/http/HttpResponse.headers ()Ljava/net/http/HttpHeaders; 1
      // 18f: ldc_w "X-Pack-SHA256"
      // 192: invokevirtual java/net/http/HttpHeaders.firstValue (Ljava/lang/String;)Ljava/util/Optional;
      // 195: ldc ""
      // 197: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // 19a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 19d: ifne 1af
      // 1a0: new java/io/IOException
      // 1a3: dup
      // 1a4: ldc_w "Integrity check failed"
      // 1a7: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 1aa: athrow
      // 1ab: invokestatic sakura/screen/ShareClient.fn11 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1ae: athrow
      // 1af: aload 10
      // 1b1: astore 11
      // 1b3: aload 9
      // 1b5: iload 4
      // 1b7: ifne 1c6
      // 1ba: ifnull 1c9
      // 1bd: goto 1c4
      // 1c0: invokestatic sakura/screen/ShareClient.fn11 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1c3: athrow
      // 1c4: aload 9
      // 1c6: invokevirtual java/io/InputStream.close ()V
      // 1c9: aload 7
      // 1cb: iload 4
      // 1cd: ifne 1dc
      // 1d0: ifnull 1df
      // 1d3: goto 1da
      // 1d6: invokestatic sakura/screen/ShareClient.fn11 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1d9: athrow
      // 1da: aload 7
      // 1dc: invokevirtual java/net/http/HttpClient.close ()V
      // 1df: aload 11
      // 1e1: areturn
      // 1e2: astore 10
      // 1e4: aload 9
      // 1e6: iload 4
      // 1e8: ifne 1f7
      // 1eb: ifnull 206
      // 1ee: goto 1f5
      // 1f1: invokestatic sakura/screen/ShareClient.fn11 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1f4: athrow
      // 1f5: aload 9
      // 1f7: invokevirtual java/io/InputStream.close ()V
      // 1fa: goto 206
      // 1fd: astore 11
      // 1ff: aload 10
      // 201: aload 11
      // 203: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 206: aload 10
      // 208: athrow
      // 209: astore 8
      // 20b: aload 7
      // 20d: iload 4
      // 20f: ifne 21e
      // 212: ifnull 22d
      // 215: goto 21c
      // 218: invokestatic sakura/screen/ShareClient.fn11 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 21b: athrow
      // 21c: aload 7
      // 21e: invokevirtual java/net/http/HttpClient.close ()V
      // 221: goto 22d
      // 224: astore 9
      // 226: aload 8
      // 228: aload 9
      // 22a: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 22d: aload 8
      // 22f: athrow
      // 230: astore 7
      // 232: new java/io/IOException
      // 235: dup
      // 236: ldc_w "Server offline. Check Settings or start the sharing service."
      // 239: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 23c: athrow
      return null;
   }

   private static Throwable fn11(Throwable var0) {
      return var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      long[] IlIIlIlIllIlIIIIlI = null;
      String[] IlllIIllIIIlllIlIl = null;
      long[] IllllllIlIlIIlIlll = null;
      char[] var43 = null;
      String[] var21 = new String[21];
      int var19 = 0;
      String var18 = "·Sø-\u0004K\u008a\u007fn\u0015]í½\u0082\u00074ãdm«Bä¸ËË\u0097¯hÏ1L\u0007\u00ad\u0082Ê\u0089r¹]\r¤\\\u0090×[é\u0018q*Q\u0083\u0006\u0007<VJ\u0086Cù\u0097\u0087¸[ô\u0018-¹Õ£ºÛ®Eæ[ê×\u001b\u0002®æ\u0010æ;p (\u0083\u001b9ö¨Ryñ2¸êª¤Y¶^\u009d\u00017m×÷\u0014²°p\u0082\u0005ºîAâÑ\u0003Z\u0083·\u0007XÓgt´õ.\u0019\u0014\u0097ÝPïm\u008f7à ÆÛ¸ñ/øYë\u0013ô»2Ç\u0086¤\u0004äz\u0092\b\u0013ëÄ\u0000P\u0000ÊLs\u0089U³b[\u0012§Î4H\u009c\rÓÞ`Ýé\u0099\u0087l<Ë\u0016\u009cÝ\u0016\u0015\u009e± Û\u009aÈ\u0002Í\u009d9\u008fx¦´\u0012ñ²\u008dBÁÔ\u0006\u007fÆhÅì%\u0006L¸b^í\u001a'øs\u0085ÉÝ±\u0080±\u0010\u008aØ[S1¦\u0085ú\u0086³¤³dPÊ*\u0094ïK^\u009c¾p\u0005c¼úS§è\u001bé\u008e YånøZ{6\u008cà\u0006\u001d\u0092È¶ÏËAc¿w\u0010D?\u009b\u0006\u0011,\u008e-\u0087ì";
      int var20 = "·Sø-\u0004K\u008a\u007fn\u0015]í½\u0082\u00074ãdm«Bä¸ËË\u0097¯hÏ1L\u0007\u00ad\u0082Ê\u0089r¹]\r¤\\\u0090×[é\u0018q*Q\u0083\u0006\u0007<VJ\u0086Cù\u0097\u0087¸[ô\u0018-¹Õ£ºÛ®Eæ[ê×\u001b\u0002®æ\u0010æ;p (\u0083\u001b9ö¨Ryñ2¸êª¤Y¶^\u009d\u00017m×÷\u0014²°p\u0082\u0005ºîAâÑ\u0003Z\u0083·\u0007XÓgt´õ.\u0019\u0014\u0097ÝPïm\u008f7à ÆÛ¸ñ/øYë\u0013ô»2Ç\u0086¤\u0004äz\u0092\b\u0013ëÄ\u0000P\u0000ÊLs\u0089U³b[\u0012§Î4H\u009c\rÓÞ`Ýé\u0099\u0087l<Ë\u0016\u009cÝ\u0016\u0015\u009e± Û\u009aÈ\u0002Í\u009d9\u008fx¦´\u0012ñ²\u008dBÁÔ\u0006\u007fÆhÅì%\u0006L¸b^í\u001a'øs\u0085ÉÝ±\u0080±\u0010\u008aØ[S1¦\u0085ú\u0086³¤³dPÊ*\u0094ïK^\u009c¾p\u0005c¼úS§è\u001bé\u008e YånøZ{6\u008cà\u0006\u001d\u0092È¶ÏËAc¿w\u0010D?\u009b\u0006\u0011,\u008e-\u0087ì"
         .length();
      char var17 = 4;
      int var25 = -1;

      label79:
      while (true) {
         byte var10000 = 92;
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
                     case 0 -> 38;
                     case 1 -> 122;
                     case 2 -> 20;
                     case 3 -> 45;
                     case 4 -> 37;
                     case 5 -> 71;
                     default -> 34;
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
                     IlllIIllIIIlllIlIl = var21;
                     str1 = "http://127.0.0.1:8765";
                     long var8 = 2769898849354320215L;
                     long[] var14 = new long[5];
                     int var11 = 0;
                     String var12 = "Êv\u0004ßj^Ì¦»ìY¤\u009f?Á\u0094ðÏ\u0084ñ-7B\u008f";
                     int var13 = "Êv\u0004ßj^Ì¦»ìY¤\u009f?Á\u0094ðÏ\u0084ñ-7B\u008f".length();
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
                                    IllllllIlIlIIlIlll = var14;

                                    long var0 = 5803778533584760441L;
                                    long[] var6 = new long[2];
                                    int var3 = 0;
                                    String var4 = "TL3\u0096TùV\u008dR\u0098ý\u009d\u0014º\u001cl";
                                    int var5 = "TL3\u0096TùV\u008dR\u0098ý\u009d\u0014º\u001cl".length();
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

                                    IlIIlIlIllIlIIIIlI = var6;

                                    break label999;
                                 }
                                 break;
                              default:
                                 var27[var35] = var65;
                                 if (var10 < var13) {
                                    continue label53;
                                 }

                                 var12 = "v;¬P\u008d\u0096(y\u007f\u0087L2O]\u0000\u000e";
                                 var13 = "v;¬P\u008d\u0096(y\u007f\u0087L2O]\u0000\u000e".length();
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

                  var18 = "6ès\t<\u0014ü1R\u008aAÑ\u009a";
                  var20 = "6ès\t<\u0014ü1R\u008aAÑ\u009a".length();
                  var17 = 3;
                  var25 = -1;
            }

            var10000 = 103;
            var10001 = var18.substring(++var25, var25 + var17);
            var10002 = 0;
         }
      }
         }
   }
}
