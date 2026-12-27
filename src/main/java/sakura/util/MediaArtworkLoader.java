package sakura.util;

import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_10799;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import sakura.math.SakuraBootstrap;

public final class MediaArtworkLoader {
   private static final class_2960 mcObj1 = SakuraBootstrap.fn91("media/cover");
   private static volatile String str1 = "";
   private static volatile int[] arr1;
   private static int[] arr2;

   public static void fn1(String param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/util/UtilHelper3_2.fn69 ()[I
      // 003: astore 2
      // 004: aload 0
      // 005: getstatic sakura/util/MediaArtworkLoader.str1 Ljava/lang/String;
      // 008: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 00b: aload 2
      // 00c: ifnull 02c
      // 00f: ifne 028
      // 012: goto 019
      // 015: invokestatic sakura/util/MediaArtworkLoader.fn4 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 018: athrow
      // 019: aload 0
      // 01a: putstatic sakura/util/MediaArtworkLoader.str1 Ljava/lang/String;
      // 01d: aconst_null
      // 01e: putstatic sakura/util/MediaArtworkLoader.arr1 [I
      // 021: goto 028
      // 024: invokestatic sakura/util/MediaArtworkLoader.fn4 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 027: athrow
      // 028: aload 1
      // 029: invokevirtual java/lang/String.isEmpty ()Z
      // 02c: aload 2
      // 02d: ifnull 047
      // 030: ifne 065
      // 033: goto 03a
      // 036: invokestatic sakura/util/MediaArtworkLoader.fn4 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 039: athrow
      // 03a: aload 1
      // 03b: ldc "=same"
      // 03d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 040: goto 047
      // 043: invokestatic sakura/util/MediaArtworkLoader.fn4 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 046: athrow
      // 047: aload 2
      // 048: ifnull 060
      // 04b: ifne 065
      // 04e: goto 055
      // 051: invokestatic sakura/util/MediaArtworkLoader.fn4 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 054: athrow
      // 055: aload 1
      // 056: invokevirtual java/lang/String.length ()I
      // 059: goto 060
      // 05c: invokestatic sakura/util/MediaArtworkLoader.fn4 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 05f: athrow
      // 060: ldc 2800000
      // 062: if_icmple 06a
      // 065: return
      // 066: invokestatic sakura/util/MediaArtworkLoader.fn4 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 069: athrow
      // 06a: new java/io/ByteArrayInputStream
      // 06d: dup
      // 06e: invokestatic java/util/Base64.getDecoder ()Ljava/util/Base64$Decoder;
      // 071: aload 1
      // 072: invokevirtual java/util/Base64$Decoder.decode (Ljava/lang/String;)[B
      // 075: invokespecial java/io/ByteArrayInputStream.<init> ([B)V
      // 078: invokestatic javax/imageio/ImageIO.createImageInputStream (Ljava/lang/Object;)Ljavax/imageio/stream/ImageInputStream;
      // 07b: astore 3
      // 07c: aload 3
      // 07d: invokestatic javax/imageio/ImageIO.getImageReaders (Ljava/lang/Object;)Ljava/util/Iterator;
      // 080: astore 4
      // 082: aload 4
      // 084: aload 2
      // 085: ifnull 0b4
      // 088: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 08d: ifne 0ad
      // 090: goto 097
      // 093: invokestatic sakura/util/MediaArtworkLoader.fn4 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 096: athrow
      // 097: aload 3
      // 098: aload 2
      // 099: ifnull 0a7
      // 09c: ifnull 0ac
      // 09f: goto 0a6
      // 0a2: invokestatic sakura/util/MediaArtworkLoader.fn4 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a5: athrow
      // 0a6: aload 3
      // 0a7: invokeinterface javax/imageio/stream/ImageInputStream.close ()V 1
      // 0ac: return
      // 0ad: aload 4
      // 0af: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0b4: checkcast javax/imageio/ImageReader
      // 0b7: astore 5
      // 0b9: aload 5
      // 0bb: aload 3
      // 0bc: invokevirtual javax/imageio/ImageReader.setInput (Ljava/lang/Object;)V
      // 0bf: aload 5
      // 0c1: aload 2
      // 0c2: ifnull 0f6
      // 0c5: bipush 0
      // 0c6: invokevirtual javax/imageio/ImageReader.getWidth (I)I
      // 0c9: sipush 4096
      // 0cc: if_icmpgt 0f4
      // 0cf: goto 0d6
      // 0d2: invokestatic sakura/util/MediaArtworkLoader.fn4 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d5: athrow
      // 0d6: aload 5
      // 0d8: bipush 0
      // 0d9: aload 2
      // 0da: ifnull 10b
      // 0dd: goto 0e4
      // 0e0: invokestatic sakura/util/MediaArtworkLoader.fn4 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e3: athrow
      // 0e4: invokevirtual javax/imageio/ImageReader.getHeight (I)I
      // 0e7: sipush 4096
      // 0ea: if_icmple 108
      // 0ed: goto 0f4
      // 0f0: invokestatic sakura/util/MediaArtworkLoader.fn4 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f3: athrow
      // 0f4: aload 5
      // 0f6: invokevirtual javax/imageio/ImageReader.dispose ()V
      // 0f9: aload 3
      // 0fa: aload 2
      // 0fb: ifnull 102
      // 0fe: ifnull 107
      // 101: aload 3
      // 102: invokeinterface javax/imageio/stream/ImageInputStream.close ()V 1
      // 107: return
      // 108: aload 5
      // 10a: bipush 0
      // 10b: invokevirtual javax/imageio/ImageReader.read (I)Ljava/awt/image/BufferedImage;
      // 10e: astore 6
      // 110: aload 5
      // 112: invokevirtual javax/imageio/ImageReader.dispose ()V
      // 115: goto 122
      // 118: astore 7
      // 11a: aload 5
      // 11c: invokevirtual javax/imageio/ImageReader.dispose ()V
      // 11f: aload 7
      // 121: athrow
      // 122: aload 6
      // 124: invokevirtual java/awt/image/BufferedImage.getWidth ()I
      // 127: aload 6
      // 129: invokevirtual java/awt/image/BufferedImage.getHeight ()I
      // 12c: invokestatic java/lang/Math.min (II)I
      // 12f: istore 7
      // 131: aload 6
      // 133: invokevirtual java/awt/image/BufferedImage.getWidth ()I
      // 136: iload 7
      // 138: isub
      // 139: bipush 2
      // 13a: idiv
      // 13b: istore 8
      // 13d: aload 6
      // 13f: invokevirtual java/awt/image/BufferedImage.getHeight ()I
      // 142: iload 7
      // 144: isub
      // 145: bipush 2
      // 146: idiv
      // 147: istore 9
      // 149: new java/awt/image/BufferedImage
      // 14c: dup
      // 14d: sipush 128
      // 150: sipush 128
      // 153: bipush 2
      // 154: invokespecial java/awt/image/BufferedImage.<init> (III)V
      // 157: astore 10
      // 159: aload 10
      // 15b: invokevirtual java/awt/image/BufferedImage.createGraphics ()Ljava/awt/Graphics2D;
      // 15e: astore 11
      // 160: aload 11
      // 162: getstatic java/awt/RenderingHints.KEY_INTERPOLATION Ljava/awt/RenderingHints$Key;
      // 165: getstatic java/awt/RenderingHints.VALUE_INTERPOLATION_BICUBIC Ljava/lang/Object;
      // 168: invokevirtual java/awt/Graphics2D.setRenderingHint (Ljava/awt/RenderingHints$Key;Ljava/lang/Object;)V
      // 16b: aload 11
      // 16d: aload 6
      // 16f: bipush 0
      // 170: bipush 0
      // 171: sipush 128
      // 174: sipush 128
      // 177: iload 8
      // 179: iload 9
      // 17b: iload 8
      // 17d: iload 7
      // 17f: iadd
      // 180: iload 9
      // 182: iload 7
      // 184: iadd
      // 185: aconst_null
      // 186: invokevirtual java/awt/Graphics2D.drawImage (Ljava/awt/Image;IIIIIIIILjava/awt/image/ImageObserver;)Z
      // 189: pop
      // 18a: aload 11
      // 18c: invokevirtual java/awt/Graphics2D.dispose ()V
      // 18f: aload 10
      // 191: bipush 0
      // 192: bipush 0
      // 193: sipush 128
      // 196: sipush 128
      // 199: aconst_null
      // 19a: bipush 0
      // 19b: sipush 128
      // 19e: invokevirtual java/awt/image/BufferedImage.getRGB (IIII[III)[I
      // 1a1: astore 12
      // 1a3: bipush 0
      // 1a4: istore 13
      // 1a6: iload 13
      // 1a8: aload 12
      // 1aa: arraylength
      // 1ab: if_icmpge 20a
      // 1ae: ldc2_w 64.0
      // 1b1: iload 13
      // 1b3: sipush 128
      // 1b6: irem
      // 1b7: i2d
      // 1b8: ldc2_w 63.5
      // 1bb: dsub
      // 1bc: iload 13
      // 1be: sipush 128
      // 1c1: idiv
      // 1c2: i2d
      // 1c3: ldc2_w 63.5
      // 1c6: dsub
      // 1c7: invokestatic java/lang/Math.hypot (DD)D
      // 1ca: dsub
      // 1cb: ldc2_w 0.55
      // 1ce: dmul
      // 1cf: ldc2_w 0.5
      // 1d2: dadd
      // 1d3: dconst_0
      // 1d4: dconst_1
      // 1d5: invokestatic java/lang/Math.clamp (DDD)D
      // 1d8: dstore 14
      // 1da: aload 12
      // 1dc: iload 13
      // 1de: aload 12
      // 1e0: iload 13
      // 1e2: iaload
      // 1e3: ldc 16777215
      // 1e5: iand
      // 1e6: dload 14
      // 1e8: aload 12
      // 1ea: iload 13
      // 1ec: iaload
      // 1ed: bipush 24
      // 1ef: iushr
      // 1f0: i2d
      // 1f1: dmul
      // 1f2: d2i
      // 1f3: bipush 24
      // 1f5: ishl
      // 1f6: ior
      // 1f7: iastore
      // 1f8: iinc 13 1
      // 1fb: aload 2
      // 1fc: ifnull 220
      // 1ff: aload 2
      // 200: ifnonnull 1a6
      // 203: goto 20a
      // 206: invokestatic sakura/util/MediaArtworkLoader.fn4 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 209: athrow
      // 20a: getstatic sakura/util/MediaArtworkLoader.str1 Ljava/lang/String;
      // 20d: aload 0
      // 20e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 211: ifeq 220
      // 214: aload 12
      // 216: putstatic sakura/util/MediaArtworkLoader.arr1 [I
      // 219: goto 220
      // 21c: invokestatic sakura/util/MediaArtworkLoader.fn4 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 21f: athrow
      // 220: aload 3
      // 221: aload 2
      // 222: ifnull 230
      // 225: ifnull 25e
      // 228: goto 22f
      // 22b: invokestatic sakura/util/MediaArtworkLoader.fn4 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 22e: athrow
      // 22f: aload 3
      // 230: invokeinterface javax/imageio/stream/ImageInputStream.close ()V 1
      // 235: goto 25e
      // 238: astore 4
      // 23a: aload 3
      // 23b: aload 2
      // 23c: ifnull 24a
      // 23f: ifnull 25b
      // 242: goto 249
      // 245: invokestatic sakura/util/MediaArtworkLoader.fn4 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 248: athrow
      // 249: aload 3
      // 24a: invokeinterface javax/imageio/stream/ImageInputStream.close ()V 1
      // 24f: goto 25b
      // 252: astore 5
      // 254: aload 4
      // 256: aload 5
      // 258: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 25b: aload 4
      // 25d: athrow
      // 25e: goto 266
      // 261: astore 3
      // 262: aconst_null
      // 263: putstatic sakura/util/MediaArtworkLoader.arr1 [I
      // 266: return
   }

   public static boolean fn1(class_332 var0, float var1, float var2, float var3) {
      int[] var10000 = UtilHelper3_2.fn69();
      UtilHelper9 var5 = SystemMediaBridge.fn38();
      int[] var4 = var10000;
      int[] var6 = arr1;
      boolean var12 = var5.fn54();
      if (var4 != null) {
         if (var12 && var6 != null) {
            boolean var13 = str1.equals(var5.fn61() + "|" + var5.fn62());
            if (var4 == null) {
               return var13;
            }

            if (var13) {
               if (arr2 != var6) {
                  class_1011 var7 = new class_1011(128, 128, false);
                  int var8 = 0;

                  label78: {
                     while (var8 < var6.length) {
                        var7.method_61941(var8 % 128, var8 / 128, var6[var8]);
                        var8++;
                        if (var4 == null) {
                           break label78;
                        }

                        if (var4 == null) {
                           break;
                        }
                     }

                     class_310.method_1551().method_1531().method_4616(mcObj1, new class_1043(() -> "Sakura artwork", var7));
                  }

                  arr2 = var6;
               }

               var0.method_51448().pushMatrix();

               try {
                  var0.method_51448().translate(var1, var2);
                  var0.method_51448().scale(var3 / 128.0F, var3 / 128.0F);
                  var0.method_25290(class_10799.field_56883, mcObj1, 0, 0, 0.0F, 0.0F, 128, 128, 128, 128);
               } finally {
                  var0.method_51448().popMatrix();
               }

               return true;
            }
         }

         var12 = false;
      }

      return var12;
   }

   private static Throwable fn4(Throwable var0) {
      return var0;
   }
}
