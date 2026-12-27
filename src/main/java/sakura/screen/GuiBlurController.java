package sakura.screen;

import net.minecraft.class_332;
import sakura.module.ModuleHelper84;
import sakura.module.ModuleRecord2;

public final class GuiBlurController {
   public static boolean flag1;
   private static ModuleHelper84 field1;
   private static boolean flag2;
   private static boolean flag3;
   private static boolean flag4;
   private static GlassBlurRenderer field2;
   private static ModuleRecord2[] arr1;
   private static String str1;
   private static long[] arr2;
   private static Integer[] arr3;

   public static void fn426() {
      flag2 = true;
   }

   public static void fn427() {
      boolean var2 = false;
      int var10000 = ClassicClickGuiScreen.fn366();
      flag2 = false;
      int var0 = var10000;

      label20: {
         try {
            var2 = flag3;
            if (var0 == 0) {
               break label20;
            }

            if (!flag3) {
               return;
            }
         } catch (RuntimeException var1) {
            throw fn4(var1);
         }

         var2 = false;
      }

      flag3 = var2;
      field2.fn546();
   }

   private static boolean fn3(class_332 param0, float param1, float param2, float param3, float param4, float param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/screen/ClassicClickGuiScreen.fn365 ()I
      // 003: istore 6
      // 005: getstatic sakura/screen/GuiBlurController.flag2 Z
      // 008: iload 6
      // 00a: ifne 064
      // 00d: ifeq 063
      // 010: goto 017
      // 013: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 016: athrow
      // 017: getstatic sakura/screen/GuiBlurController.flag4 Z
      // 01a: iload 6
      // 01c: ifne 064
      // 01f: goto 026
      // 022: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 025: athrow
      // 026: ifne 063
      // 029: goto 030
      // 02c: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 02f: athrow
      // 030: fload 3
      // 031: fconst_0
      // 032: fcmpg
      // 033: iload 6
      // 035: ifne 064
      // 038: goto 03f
      // 03b: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 03e: athrow
      // 03f: ifle 063
      // 042: goto 049
      // 045: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 048: athrow
      // 049: fload 4
      // 04b: fconst_0
      // 04c: fcmpg
      // 04d: iload 6
      // 04f: ifne 064
      // 052: goto 059
      // 055: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 058: athrow
      // 059: ifgt 065
      // 05c: goto 063
      // 05f: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 062: athrow
      // 063: bipush 0
      // 064: ireturn
      // 065: invokestatic net/minecraft/class_310.method_1551 ()Lnet/minecraft/class_310;
      // 068: astore 7
      // 06a: aload 7
      // 06c: invokevirtual net/minecraft/class_310.method_1522 ()Lnet/minecraft/class_276;
      // 06f: astore 8
      // 071: aload 0
      // 072: invokevirtual net/minecraft/class_332.method_51448 ()Lorg/joml/Matrix3x2fStack;
      // 075: astore 9
      // 077: getstatic sakura/screen/GuiBlurController.flag3 Z
      // 07a: iload 6
      // 07c: ifne 08a
      // 07f: ifne 0ab
      // 082: goto 089
      // 085: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 088: athrow
      // 089: bipush 1
      // 08a: putstatic sakura/screen/GuiBlurController.flag3 Z
      // 08d: getstatic sakura/screen/GuiBlurController.field2 Lsakura/screen/GlassBlurRenderer;
      // 090: aload 8
      // 092: aload 8
      // 094: getfield net/minecraft/class_276.field_1482 I
      // 097: i2f
      // 098: aload 7
      // 09a: invokevirtual net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 09d: invokevirtual net/minecraft/class_1041.method_4486 ()I
      // 0a0: i2f
      // 0a1: fdiv
      // 0a2: getstatic sakura/screen/GuiBlurController.field1 Lsakura/module/ModuleHelper84;
      // 0a5: getfield sakura/module/ModuleHelper84.intVal6 I
      // 0a8: invokevirtual sakura/screen/GlassBlurRenderer.fn1 (Lnet/minecraft/class_276;FI)V
      // 0ab: aload 9
      // 0ad: invokevirtual org/joml/Matrix3x2fStack.m00 ()F
      // 0b0: fstore 10
      // 0b2: fload 5
      // 0b4: fload 10
      // 0b6: fmul
      // 0b7: invokestatic java/lang/Math.round (F)I
      // 0ba: i2l
      // 0bb: bipush 0
      // 0bc: bipush 63
      // 0be: invokestatic java/lang/Math.clamp (JII)I
      // 0c1: istore 11
      // 0c3: getstatic sakura/screen/GuiBlurController.field1 Lsakura/module/ModuleHelper84;
      // 0c6: astore 12
      // 0c8: getstatic sakura/screen/GuiBlurController.arr1 [Lsakura/module/ModuleRecord2;
      // 0cb: iload 11
      // 0cd: aaload
      // 0ce: astore 13
      // 0d0: getstatic sakura/config/ConfigHelper1.floatVal1 F
      // 0d3: fstore 14
      // 0d5: aload 13
      // 0d7: iload 6
      // 0d9: ifne 0e8
      // 0dc: ifnull 24d
      // 0df: goto 0e6
      // 0e2: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0e5: athrow
      // 0e6: aload 13
      // 0e8: invokevirtual sakura/module/ModuleRecord2.floatVal14 ()F
      // 0eb: fload 14
      // 0ed: fcmpl
      // 0ee: iload 6
      // 0f0: ifne 109
      // 0f3: ifne 24d
      // 0f6: goto 0fd
      // 0f9: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0fc: athrow
      // 0fd: aload 13
      // 0ff: invokevirtual sakura/module/ModuleRecord2.intVal1 ()I
      // 102: goto 109
      // 105: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 108: athrow
      // 109: iload 6
      // 10b: ifne 12f
      // 10e: aload 12
      // 110: getfield sakura/module/ModuleHelper84.intVal4 I
      // 113: if_icmpne 24d
      // 116: goto 11d
      // 119: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 11c: athrow
      // 11d: aload 13
      // 11f: invokevirtual sakura/module/ModuleRecord2.floatVal8 ()F
      // 122: aload 12
      // 124: getfield sakura/module/ModuleHelper84.floatVal2 F
      // 127: fcmpl
      // 128: goto 12f
      // 12b: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 12e: athrow
      // 12f: iload 6
      // 131: ifne 150
      // 134: ifne 24d
      // 137: goto 13e
      // 13a: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 13d: athrow
      // 13e: aload 13
      // 140: invokevirtual sakura/module/ModuleRecord2.floatVal2 ()F
      // 143: aload 12
      // 145: getfield sakura/module/ModuleHelper84.floatVal13 F
      // 148: fcmpl
      // 149: goto 150
      // 14c: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 14f: athrow
      // 150: iload 6
      // 152: ifne 171
      // 155: ifne 24d
      // 158: goto 15f
      // 15b: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 15e: athrow
      // 15f: aload 13
      // 161: invokevirtual sakura/module/ModuleRecord2.floatVal5 ()F
      // 164: aload 12
      // 166: getfield sakura/module/ModuleHelper84.floatVal3 F
      // 169: fcmpl
      // 16a: goto 171
      // 16d: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 170: athrow
      // 171: iload 6
      // 173: ifne 192
      // 176: ifne 24d
      // 179: goto 180
      // 17c: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 17f: athrow
      // 180: aload 13
      // 182: invokevirtual sakura/module/ModuleRecord2.floatVal4 ()F
      // 185: aload 12
      // 187: getfield sakura/module/ModuleHelper84.floatVal4 F
      // 18a: fcmpl
      // 18b: goto 192
      // 18e: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 191: athrow
      // 192: iload 6
      // 194: ifne 1b3
      // 197: ifne 24d
      // 19a: goto 1a1
      // 19d: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 1a0: athrow
      // 1a1: aload 13
      // 1a3: invokevirtual sakura/module/ModuleRecord2.floatVal7 ()F
      // 1a6: aload 12
      // 1a8: getfield sakura/module/ModuleHelper84.floatVal5 F
      // 1ab: fcmpl
      // 1ac: goto 1b3
      // 1af: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 1b2: athrow
      // 1b3: iload 6
      // 1b5: ifne 1d4
      // 1b8: ifne 24d
      // 1bb: goto 1c2
      // 1be: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 1c1: athrow
      // 1c2: aload 13
      // 1c4: invokevirtual sakura/module/ModuleRecord2.floatVal11 ()F
      // 1c7: aload 12
      // 1c9: getfield sakura/module/ModuleHelper84.floatVal15 F
      // 1cc: fcmpl
      // 1cd: goto 1d4
      // 1d0: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 1d3: athrow
      // 1d4: iload 6
      // 1d6: ifne 1f5
      // 1d9: ifne 24d
      // 1dc: goto 1e3
      // 1df: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 1e2: athrow
      // 1e3: aload 13
      // 1e5: invokevirtual sakura/module/ModuleRecord2.floatVal3 ()F
      // 1e8: aload 12
      // 1ea: getfield sakura/module/ModuleHelper84.floatVal6 F
      // 1ed: fcmpl
      // 1ee: goto 1f5
      // 1f1: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 1f4: athrow
      // 1f5: iload 6
      // 1f7: ifne 216
      // 1fa: ifne 24d
      // 1fd: goto 204
      // 200: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 203: athrow
      // 204: aload 13
      // 206: invokevirtual sakura/module/ModuleRecord2.floatVal6 ()F
      // 209: aload 12
      // 20b: getfield sakura/module/ModuleHelper84.floatVal14 F
      // 20e: fcmpl
      // 20f: goto 216
      // 212: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 215: athrow
      // 216: iload 6
      // 218: ifne 231
      // 21b: ifne 24d
      // 21e: goto 225
      // 221: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 224: athrow
      // 225: aload 13
      // 227: invokevirtual sakura/module/ModuleRecord2.intVal2 ()I
      // 22a: goto 231
      // 22d: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 230: athrow
      // 231: iload 6
      // 233: ifne 2fb
      // 236: aload 12
      // 238: aload 12
      // 23a: getfield sakura/module/ModuleHelper84.intVal2 I
      // 23d: invokevirtual sakura/module/ModuleHelper84.fn46 (I)Lsakura/module/ModuleRecord10;
      // 240: invokevirtual sakura/module/ModuleRecord10.intVal5 ()I
      // 243: if_icmpeq 2ce
      // 246: goto 24d
      // 249: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 24c: athrow
      // 24d: getstatic sakura/screen/GuiBlurController.arr1 [Lsakura/module/ModuleRecord2;
      // 250: iload 11
      // 252: new sakura/module/ModuleRecord2
      // 255: dup
      // 256: iload 11
      // 258: i2f
      // 259: aload 12
      // 25b: getfield sakura/module/ModuleHelper84.floatVal13 F
      // 25e: aload 12
      // 260: getfield sakura/module/ModuleHelper84.floatVal6 F
      // 263: aload 12
      // 265: getfield sakura/module/ModuleHelper84.floatVal4 F
      // 268: aload 12
      // 26a: getfield sakura/module/ModuleHelper84.floatVal3 F
      // 26d: aload 12
      // 26f: getfield sakura/module/ModuleHelper84.floatVal14 F
      // 272: aload 12
      // 274: getfield sakura/module/ModuleHelper84.floatVal5 F
      // 277: aload 12
      // 279: getfield sakura/module/ModuleHelper84.intVal4 I
      // 27c: aload 12
      // 27e: getfield sakura/module/ModuleHelper84.floatVal2 F
      // 281: aload 12
      // 283: getfield sakura/module/ModuleHelper84.intVal2 I
      // 286: bipush 2
      // 287: if_icmpne 299
      // 28a: goto 291
      // 28d: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 290: athrow
      // 291: fconst_1
      // 292: goto 29a
      // 295: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 298: athrow
      // 299: fconst_0
      // 29a: aload 12
      // 29c: getfield sakura/module/ModuleHelper84.intVal2 I
      // 29f: ifeq 2ab
      // 2a2: aload 12
      // 2a4: getfield sakura/module/ModuleHelper84.intVal2 I
      // 2a7: bipush 4
      // 2a8: if_icmpne 2af
      // 2ab: fconst_1
      // 2ac: goto 2b0
      // 2af: fconst_0
      // 2b0: aload 12
      // 2b2: getfield sakura/module/ModuleHelper84.floatVal15 F
      // 2b5: aload 12
      // 2b7: aload 12
      // 2b9: getfield sakura/module/ModuleHelper84.intVal2 I
      // 2bc: invokevirtual sakura/module/ModuleHelper84.fn46 (I)Lsakura/module/ModuleRecord10;
      // 2bf: invokevirtual sakura/module/ModuleRecord10.intVal5 ()I
      // 2c2: ldc -1.0
      // 2c4: fconst_1
      // 2c5: fload 14
      // 2c7: invokespecial sakura/module/ModuleRecord2.<init> (FFFFFFFIFFFFIFFF)V
      // 2ca: dup
      // 2cb: astore 13
      // 2cd: aastore
      // 2ce: getstatic sakura/screen/GuiBlurController.field2 Lsakura/screen/GlassBlurRenderer;
      // 2d1: fload 1
      // 2d2: fload 10
      // 2d4: fmul
      // 2d5: aload 9
      // 2d7: invokevirtual org/joml/Matrix3x2fStack.m20 ()F
      // 2da: fadd
      // 2db: fload 2
      // 2dc: aload 9
      // 2de: invokevirtual org/joml/Matrix3x2fStack.m11 ()F
      // 2e1: fmul
      // 2e2: aload 9
      // 2e4: invokevirtual org/joml/Matrix3x2fStack.m21 ()F
      // 2e7: fadd
      // 2e8: fload 3
      // 2e9: fload 10
      // 2eb: fmul
      // 2ec: fload 4
      // 2ee: aload 9
      // 2f0: invokevirtual org/joml/Matrix3x2fStack.m11 ()F
      // 2f3: fmul
      // 2f4: aload 13
      // 2f6: bipush 0
      // 2f7: invokevirtual sakura/screen/GlassBlurRenderer.fn1 (FFFFLsakura/module/ModuleRecord2;Z)V
      // 2fa: bipush 1
      // 2fb: ireturn
      // 2fc: astore 7
      // 2fe: bipush 1
      // 2ff: putstatic sakura/screen/GuiBlurController.flag4 Z
      // 302: invokestatic sakura/screen/GuiBlurController.fn427 ()V
      // 305: getstatic sakura/math/SakuraBootstrap.field1 Lorg/slf4j/Logger;
      // 308: getstatic sakura/screen/GuiBlurController.str1 Ljava/lang/String;
      // 30b: aload 7
      // 30d: invokeinterface org/slf4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
      // 312: bipush 0
      // 313: ireturn
      return false;
   }

   public static void fn1(ModuleHelper84 param0) {
      if (field1 != param0) {
         java.util.Arrays.fill(arr1, null);
      }
      field1 = param0;
   }

   private static int fn18(int var0, int var1) {
      return var0 & 16777215 | var1 << 24;
   }

   public static int fn44(float var0) {
      float var1 = 0.5F - 0.5F * (float)Math.cos(var0 * 6.283185);
      return ModuleHelper84.fn3(field1.intVal3, -1, 0.38F + 0.33F * var1);
   }

   public static void fn4(class_332 param0, float param1, float param2, float param3, float param4, float param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/screen/ClassicClickGuiScreen.fn365 ()I
      // 003: istore 6
      // 005: getstatic sakura/screen/GuiBlurController.flag1 Z
      // 008: ifne 03f
      // 00b: aload 0
      // 00c: fload 1
      // 00d: fload 2
      // 00e: fload 3
      // 00f: fload 4
      // 011: fload 5
      // 013: iload 6
      // 015: ifne 034
      // 018: goto 01f
      // 01b: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 01e: athrow
      // 01f: fconst_0
      // 020: fcmpl
      // 021: ifle 037
      // 024: goto 02b
      // 027: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 02a: athrow
      // 02b: fload 5
      // 02d: goto 034
      // 030: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 033: athrow
      // 034: goto 039
      // 037: ldc 6.0
      // 039: ldc -401403114
      // 03b: invokestatic sakura/config/ConfigHelper1.fn1 (Lnet/minecraft/class_332;FFFFFI)V
      // 03e: return
      // 03f: getstatic sakura/screen/GuiBlurController.field1 Lsakura/module/ModuleHelper84;
      // 042: astore 7
      // 044: fload 4
      // 046: ldc 0.5
      // 048: fmul
      // 049: fload 5
      // 04b: fconst_0
      // 04c: iload 6
      // 04e: ifne 06d
      // 051: fcmpl
      // 052: ifle 065
      // 055: goto 05c
      // 058: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 05b: athrow
      // 05c: fload 5
      // 05e: goto 06e
      // 061: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 064: athrow
      // 065: aload 7
      // 067: getfield sakura/module/ModuleHelper84.floatVal7 F
      // 06a: ldc_w 0.43
      // 06d: fmul
      // 06e: invokestatic java/lang/Math.min (FF)F
      // 071: fstore 8
      // 073: aload 0
      // 074: fload 1
      // 075: fload 2
      // 076: fload 3
      // 077: fload 4
      // 079: fload 8
      // 07b: invokestatic sakura/screen/GuiBlurController.fn3 (Lnet/minecraft/class_332;FFFFF)Z
      // 07e: iload 6
      // 080: ifne 0a4
      // 083: ifeq 08e
      // 086: goto 08d
      // 089: invokestatic sakura/screen/GuiBlurController.fn4 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 08c: athrow
      // 08d: return
      // 08e: ldc_w -16052969
      // 091: aload 7
      // 093: aload 7
      // 095: getfield sakura/module/ModuleHelper84.intVal2 I
      // 098: invokevirtual sakura/module/ModuleHelper84.fn46 (I)Lsakura/module/ModuleRecord10;
      // 09b: invokevirtual sakura/module/ModuleRecord10.intVal3 ()I
      // 09e: ldc_w 0.45
      // 0a1: invokestatic sakura/module/ModuleHelper84.fn3 (IIF)I
      // 0a4: istore 9
      // 0a6: iload 9
      // 0a8: aload 7
      // 0aa: getfield sakura/module/ModuleHelper84.intVal4 I
      // 0ad: ldc_w -16777216
      // 0b0: ior
      // 0b1: ldc_w 0.045
      // 0b4: ldc_w 0.27
      // 0b7: aload 7
      // 0b9: getfield sakura/module/ModuleHelper84.floatVal2 F
      // 0bc: fmul
      // 0bd: fadd
      // 0be: invokestatic sakura/module/ModuleHelper84.fn3 (IIF)I
      // 0c1: istore 10
      // 0c3: sipush 142
      // 0c6: ldc_w 90.0
      // 0c9: aload 7
      // 0cb: getfield sakura/module/ModuleHelper84.floatVal2 F
      // 0ce: fmul
      // 0cf: f2i
      // 0d0: iadd
      // 0d1: istore 11
      // 0d3: aload 0
      // 0d4: fload 1
      // 0d5: fload 2
      // 0d6: fconst_1
      // 0d7: fadd
      // 0d8: fload 3
      // 0d9: fload 4
      // 0db: fload 8
      // 0dd: ldc 6.0
      // 0df: bipush 0
      // 0e0: ldc_w 255.0
      // 0e3: aload 7
      // 0e5: getfield sakura/module/ModuleHelper84.floatVal15 F
      // 0e8: fmul
      // 0e9: f2i
      // 0ea: invokestatic sakura/screen/GuiBlurController.fn18 (II)I
      // 0ed: invokestatic sakura/config/ConfigHelper1.fn2 (Lnet/minecraft/class_332;FFFFFFI)V
      // 0f0: aload 0
      // 0f1: fload 1
      // 0f2: fload 2
      // 0f3: fload 3
      // 0f4: fload 4
      // 0f6: fload 8
      // 0f8: iload 10
      // 0fa: iload 11
      // 0fc: invokestatic sakura/screen/GuiBlurController.fn18 (II)I
      // 0ff: iload 9
      // 101: iload 11
      // 103: bipush 24
      // 105: iadd
      // 106: invokestatic sakura/screen/GuiBlurController.fn18 (II)I
      // 109: invokestatic sakura/config/ConfigHelper1.fn2 (Lnet/minecraft/class_332;FFFFFII)V
      // 10c: aload 0
      // 10d: fload 1
      // 10e: fload 2
      // 10f: fload 3
      // 110: fload 4
      // 112: fload 8
      // 114: ldc_w 0.78
      // 117: ldc 0.5
      // 119: invokestatic sakura/screen/GuiBlurController.fn44 (F)I
      // 11c: ldc_w 104.0
      // 11f: aload 7
      // 121: getfield sakura/module/ModuleHelper84.floatVal5 F
      // 124: fmul
      // 125: f2i
      // 126: invokestatic sakura/screen/GuiBlurController.fn18 (II)I
      // 129: fconst_0
      // 12a: invokestatic sakura/screen/GuiBlurController.fn44 (F)I
      // 12d: ldc_w 44.0
      // 130: aload 7
      // 132: getfield sakura/module/ModuleHelper84.floatVal5 F
      // 135: fmul
      // 136: f2i
      // 137: invokestatic sakura/screen/GuiBlurController.fn18 (II)I
      // 13a: invokestatic sakura/config/ConfigHelper1.fn1 (Lnet/minecraft/class_332;FFFFFFII)V
      // 13d: return
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      char[] var10003 = "4/^t\u007fM'\u0017\u001eh;m\f\"\u001d\u0013v1y".toCharArray();
      int var10004 = var10003.length;
      int var8 = 0;
      byte var34 = 83;
      char[] var10002 = var10003;
      int var19 = var10004;
      char[] var42;
      byte var50;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var42 = var10003;
         var10005 = var8;
         char var10008 = var10003[var8];
         var10007 = 83;
         var10006 = var10008;
         switch (var8 % 7) {
            case 0:
               var50 = 47;
               break;
            case 1:
               var50 = 41;
               break;
            case 2:
               var50 = 73;
               break;
            case 3:
               var50 = 7;
               break;
            case 4:
               var50 = 78;
               break;
            case 5:
               var50 = 127;
               break;
            default:
               var50 = 23;
         }
      } else {
         var34 = 83;
         var19 = var10004;
         if (var10004 <= var8) {
            String var39 = new String(var10003).intern();
            int var25 = -1;
            str1 = var39;
            long var9 = 8451597730583482446L;
            long[] var14 = new long[9];
            int var11 = 0;
            String var12 = "\u009fÔ¯ñL\u0080%8ð\ngó¥¬âÜ\"'üÛê\u000e\u0019Z\rsx`¼PK¤êÐ4.f±qÆ\u0087+ÜÞ\u008eC]ã\u001cê\b\u0083*\u001afñ";
            int var13 = "\u009fÔ¯ñL\u0080%8ð\ngó¥¬âÜ\"'üÛê\u000e\u0019Z\rsx`¼PK¤êÐ4.f±qÆ\u0087+ÜÞ\u008eC]ã\u001cê\b\u0083*\u001afñ".length();
            int var10 = 0;
            label71:
            while (true) {
               var25 = var10;
               var10 += 8;
               byte[] var16 = var12.substring(var25, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               long[] var18 = var14;
               var25 = var11++;
               long var32 = (var16[0] & 255L) << 56
                  | (var16[1] & 255L) << 48
                  | (var16[2] & 255L) << 40
                  | (var16[3] & 255L) << 32
                  | (var16[4] & 255L) << 24
                  | (var16[5] & 255L) << 16
                  | (var16[6] & 255L) << 8
                  | var16[7] & 255L;
               byte var40 = -1;

               while (true) {
                  long var48 = var32 ^ var9;
                  switch (var40) {
                     case 0:
                        var18[var25] = var48;
                        if (var10 >= var13) {
                           arr2 = var14;
                           arr3 = new Integer[9];
                           flag1 = true;
                           field1 = ModuleHelper84.fn451();
                           field2 = GlassBlurRenderer.field1;
                           arr1 = new ModuleRecord2[fn9(26224, 2126163731288894814L)];
                           break label999;
                        }
                        break;
                     default:
                        var18[var25] = var48;
                        if (var10 < var13) {
                           continue label71;
                        }

                        var12 = "¬é\u0019!\u0092&=P`Kc\u0001'Ø\u0095Î";
                        var13 = "¬é\u0019!\u0092&=P`Kc\u0001'Ø\u0095Î".length();
                        var10 = 0;
                  }

                  int var28 = var10;
                  var10 += 8;
                  var16 = var12.substring(var28, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  var18 = var14;
                  var25 = var11++;
                  var32 = (var16[0] & 255L) << 56
                     | (var16[1] & 255L) << 48
                     | (var16[2] & 255L) << 40
                     | (var16[3] & 255L) << 32
                     | (var16[4] & 255L) << 24
                     | (var16[5] & 255L) << 16
                     | (var16[6] & 255L) << 8
                     | var16[7] & 255L;
                  var40 = 0;
               }
            }
         }

         var42 = var10003;
         var10005 = var8;
         char var51 = var10003[var8];
         var10007 = 83;
         var10006 = var51;
         switch (var8 % 7) {
            case 0:
               var50 = 47;
               break;
            case 1:
               var50 = 41;
               break;
            case 2:
               var50 = 73;
               break;
            case 3:
               var50 = 7;
               break;
            case 4:
               var50 = 78;
               break;
            case 5:
               var50 = 127;
               break;
            default:
               var50 = 23;
         }
      }

      while (true) {
         var42[var10005] = (char)(var10006 ^ var10007 ^ var50);
         var8++;
         if (var34 == 0) {
            var42 = var10002;
            var10005 = var34;
            char var53 = var10002[var34];
            var10007 = var34;
            var10006 = var53;
            switch (var8 % 7) {
               case 0:
                  var50 = 47;
                  break;
               case 1:
                  var50 = 41;
                  break;
               case 2:
                  var50 = 73;
                  break;
               case 3:
                  var50 = 7;
                  break;
               case 4:
                  var50 = 78;
                  break;
               case 5:
                  var50 = 127;
                  break;
               default:
                  var50 = 23;
            }
         } else {
            if (var19 <= var8) {
               String var36 = new String(var10002).intern();
               int var21 = -1;
               str1 = var36;
               long var0 = 8451597730583482446L;
               long[] var6 = new long[9];
               int var3 = 0;
               String var4 = "\u009fÔ¯ñL\u0080%8ð\ngó¥¬âÜ\"'üÛê\u000e\u0019Z\rsx`¼PK¤êÐ4.f±qÆ\u0087+ÜÞ\u008eC]ã\u001cê\b\u0083*\u001afñ";
               int var5 = "\u009fÔ¯ñL\u0080%8ð\ngó¥¬âÜ\"'üÛê\u000e\u0019Z\rsx`¼PK¤êÐ4.f±qÆ\u0087+ÜÞ\u008eC]ã\u001cê\b\u0083*\u001afñ".length();
               int var2 = 0;
               label37:
               while (true) {
                  var21 = var2;
                  var2 += 8;
                  byte[] var7 = var4.substring(var21, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  long[] var10000 = var6;
                  var21 = var3++;
                  long var30 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  byte var37 = -1;

                  while (true) {
                     long var46 = var30 ^ var0;
                     switch (var37) {
                        case 0:
                           var10000[var21] = var46;
                           if (var2 >= var5) {
                              arr2 = var6;
                              arr3 = new Integer[9];
                              flag1 = true;
                              field1 = ModuleHelper84.fn451();
                              field2 = GlassBlurRenderer.field1;
                              arr1 = new ModuleRecord2[fn9(26224, 2126163731288894814L)];
                              break label999;
                           }
                           break;
                        default:
                           var10000[var21] = var46;
                           if (var2 < var5) {
                              continue label37;
                           }

                           var4 = "¬é\u0019!\u0092&=P`Kc\u0001'Ø\u0095Î";
                           var5 = "¬é\u0019!\u0092&=P`Kc\u0001'Ø\u0095Î".length();
                           var2 = 0;
                     }

                     int var24 = var2;
                     var2 += 8;
                     var7 = var4.substring(var24, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                     var10000 = var6;
                     var21 = var3++;
                     var30 = (var7[0] & 255L) << 56
                        | (var7[1] & 255L) << 48
                        | (var7[2] & 255L) << 40
                        | (var7[3] & 255L) << 32
                        | (var7[4] & 255L) << 24
                        | (var7[5] & 255L) << 16
                        | (var7[6] & 255L) << 8
                        | var7[7] & 255L;
                     var37 = 0;
                  }
               }
            }

            var42 = var10002;
            var10005 = var8;
            char var52 = var10002[var8];
            var10007 = var34;
            var10006 = var52;
            switch (var8 % 7) {
               case 0:
                  var50 = 47;
                  break;
               case 1:
                  var50 = 41;
                  break;
               case 2:
                  var50 = 73;
                  break;
               case 3:
                  var50 = 7;
                  break;
               case 4:
                  var50 = 78;
                  break;
               case 5:
                  var50 = 127;
                  break;
               default:
                  var50 = 23;
            }
         }
      }
         }
   }

   private static RuntimeException fn4(RuntimeException var0) {
      return var0;
   }

   private static int fn9(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19241;
      if (arr3[var3] == null) {
         arr3[var3] = (int)(arr2[var3] ^ var1);
      }

      return arr3[var3];
   }
}
