package sakura.core;

import net.minecraft.class_310;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.function.Consumer;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_332;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.EventHelper5;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.module.Streamer;
import sakura.net.SubCategory;
import sakura.util.LyricsLookupService;
import sakura.util.SystemMediaBridge;
import sakura.util.UtilHelper2;
import sakura.util.UtilHelper5;

public class ScoreboardHud extends CoreHelper98 {
   public static ScoreboardHud field1;
   private static final DateTimeFormatter field2 = DateTimeFormatter.ofPattern("HH:mm");
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Show Clock", true));
   private final EventHelper2 field4 = this.fn1(new EventHelper2("Show FPS", true));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Combat Info", true));
   private final EventHelper2 field6 = this.fn1(new EventHelper2("Module Toggles", true));
   private final EventHelper2 field7 = this.fn1(new EventHelper2("Kills", true));
   private final NumberSetting field8 = this.fn1(new NumberSetting("Event Time", 2.5, 1.0, 6.0, 0.5, "s"));
   private static final Deque<CoreRecord12> field9 = new ArrayDeque<>();
   private CoreRecord12 field10;
   private double doubleVal1;
   private final UtilHelper5 field11 = new UtilHelper5(80.0F, 13.0F);
   private final UtilHelper5 field12 = new UtilHelper5(18.0F, 13.0F);
   private final UtilHelper5 field13 = new UtilHelper5(1.0F, 10.0F);
   private class_1309 mcObj1;
   private final LyricsLookupService field14 = new LyricsLookupService();
   private final EventHelper2 field15 = this.fn1(new EventHelper2("Show Lyrics", false));
   private final EventHelper2 field16 = this.fn1(new EventHelper2("Word Sync", true));
   private final NumberSetting field17 = this.fn1(new NumberSetting("Lyric Offset", 0.0, -5000.0, 5000.0, 25.0, "ms"));
   private final EventHelper2 field18 = this.fn1(new EventHelper2("Lyrics only", false));
   private final EventHelper3 field19 = this.fn1(new EventHelper3("Lyrics Style", "Theme", "Theme", "Bright", "Soft"));
   private long longVal1 = -1L;
   private int intVal1 = -2;
   private String str1;

   public ScoreboardHud() {
      super("Dynamic Island", "A compact top bar with a clock, combat information and animated notifications", SubCategory.field5, 0.5F, 0.14F);
      field1 = this;
      this.fn1(new EventHelper5("This song earlier 250ms", () -> this.field14.fn6(250)));
      this.fn1(new EventHelper5("This song later 250ms", () -> this.field14.fn6(-250)));
      this.fn1(new EventHelper5("Reset song timing", () -> this.field14.fn6(0)));
      UtilHelper2.fn1((Consumer<class_1309>)(var1 -> {
         String var6;
         label25: {
            net.minecraft.class_1297 var5 = null;
            label28: {
               Module[] var2 = Category.fn120();
               boolean var10000 = this.field7.fn705();
               if (var2 != null) {
                  if (!var10000) {
                     return;
                  }

                  var5 = var1;
                  if (var2 == null) {
                     break label28;
                  }

                  var10000 = var1 instanceof class_1657;
               }

               if (var10000) {
                  class_1657 var4 = (class_1657)var1;
                  var6 = Streamer.fn28(var4.method_5477().getString());
                  break label25;
               }

               var5 = var1;
            }

            var6 = var5.method_5477().getString();
         }

         String var3 = var6;
         fn1(SubCategory.field20, "Kill", var3);
      }));
   }

   public static void fn1(SubCategory var0, String var1, String var2) {
      Module[] var3 = Category.fn120();
      ScoreboardHud var10000 = field1;
      if (var3 != null) {
         if (field1 == null) {
            return;
         }

         var10000 = field1;
      }

      if (var10000.fn273()) {
         field9.addLast(new CoreRecord12(var0, var1, var2));

         while (field9.size() > 5) {
            field9.pollFirst();
            if (var3 == null) {
               break;
            }
         }
      }
   }

   public static void fn1(Module var0) {
      ScoreboardHud var3 = null;
      Module[] var1 = Category.fn120();
      ScoreboardHud var10000 = field1;
      if (var1 != null) {
         if (field1 == null) {
            return;
         }

         var10000 = field1;
      }

      label46: {
         boolean var2 = var10000.fn273();
         if (var1 != null) {
            if (!var2) {
               return;
            }

            var3 = field1;
            if (var1 == null) {
               break label46;
            }

            var2 = field1.field6.fn705();
         }

         if (!var2) {
            return;
         }

         Module var3_m = var0;
      }

      if (var1 != null) {
         if (var0 == (Object)field1) {
            return;
         }
      }

      fn1(var0.fn271(), var0.fn269(), var0.fn273() ? "Enabled" : "Disabled");
   }

   public static void fn74() {
      Module[] var10000 = Category.fn120();
      field9.clear();
      Module[] var0 = var10000;
      ScoreboardHud var1 = field1;
      if (var0 != null) {
         if (field1 == null) {
            return;
         }

         field1.field10 = null;
         field1.mcObj1 = null;
         var1 = field1;
      }

      var1.field14.fn33();
   }

   @Override
   public void fn75() {
      label16: {
         boolean var2 = this.field15.fn705();
         Module[] var10000 = Category.fn120();
         SystemMediaBridge.fn5(var2);
         Module[] var1 = var10000;
         if (var1 != null) {
            if (!var2) {
               break label16;
            }

            this.field14.fn34();
         }

         if (var1 != null) {
            return;
         }
      }

      this.field14.fn33();
   }

   @Override
   public void fn76() {
      SystemMediaBridge.fn5(false);
      this.field14.fn33();
      this.mcObj1 = null;
      field9.clear();
      this.field10 = null;
   }

   @Override
   public void fn1(class_332 param1, float param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:552)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1057)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.insertSemaphore(FinallyProcessor.java:350)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:99)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 000: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 003: invokestatic sakura/util/UtilHelper1.fn19 ()D
      // 006: dstore 5
      // 008: astore 4
      // 00a: aload 0
      // 00b: getfield sakura/core/ScoreboardHud.field10 Lsakura/core/CoreRecord12;
      // 00e: aload 4
      // 010: ifnull 037
      // 013: ifnull 02e
      // 016: dload 5
      // 018: aload 0
      // 019: getfield sakura/core/ScoreboardHud.doubleVal1 D
      // 01c: dsub
      // 01d: aload 0
      // 01e: getfield sakura/core/ScoreboardHud.field8 Lsakura/event/NumberSetting;
      // 021: invokevirtual sakura/event/NumberSetting.fn718 ()F
      // 024: f2d
      // 025: dcmpl
      // 026: ifle 02e
      // 029: aload 0
      // 02a: aconst_null
      // 02b: putfield sakura/core/ScoreboardHud.field10 Lsakura/core/CoreRecord12;
      // 02e: aload 0
      // 02f: aload 4
      // 031: ifnull 060
      // 034: getfield sakura/core/ScoreboardHud.field10 Lsakura/core/CoreRecord12;
      // 037: ifnonnull 05f
      // 03a: getstatic sakura/core/ScoreboardHud.field9 Ljava/util/Deque;
      // 03d: invokeinterface java/util/Deque.isEmpty ()Z 1
      // 042: aload 4
      // 044: ifnull 066
      // 047: ifne 05f
      // 04a: aload 0
      // 04b: getstatic sakura/core/ScoreboardHud.field9 Ljava/util/Deque;
      // 04e: invokeinterface java/util/Deque.pollFirst ()Ljava/lang/Object; 1
      // 053: checkcast sakura/core/CoreRecord12
      // 056: putfield sakura/core/ScoreboardHud.field10 Lsakura/core/CoreRecord12;
      // 059: aload 0
      // 05a: dload 5
      // 05c: putfield sakura/core/ScoreboardHud.doubleVal1 D
      // 05f: aload 0
      // 060: getfield sakura/core/ScoreboardHud.field5 Lsakura/event/EventHelper2;
      // 063: invokevirtual sakura/event/EventHelper2.fn705 ()Z
      // 066: aload 4
      // 068: ifnull 06f
      // 06b: ifeq 082
      // 06e: iload 3
      // 06f: aload 4
      // 071: ifnull 078
      // 074: ifne 082
      // 077: bipush 0
      // 078: ldc2_w 3000
      // 07b: bipush 0
      // 07c: invokestatic sakura/util/UtilHelper2.fn1 (ZJZ)Lnet/minecraft/class_1309;
      // 07f: goto 083
      // 082: aconst_null
      // 083: astore 7
      // 085: aload 4
      // 087: ifnull 0b4
      // 08a: aload 7
      // 08c: aload 0
      // 08d: getfield sakura/core/ScoreboardHud.mcObj1 Lnet/minecraft/class_1309;
      // 090: if_acmpeq 0ae
      // 093: aload 7
      // 095: ifnull 0ae
      // 098: aload 0
      // 099: getfield sakura/core/ScoreboardHud.field13 Lsakura/util/UtilHelper5;
      // 09c: aload 7
      // 09e: invokevirtual net/minecraft/class_1309.method_6032 ()F
      // 0a1: fconst_1
      // 0a2: aload 7
      // 0a4: invokevirtual net/minecraft/class_1309.method_6063 ()F
      // 0a7: invokestatic java/lang/Math.max (FF)F
      // 0aa: fdiv
      // 0ab: invokevirtual sakura/util/UtilHelper5.fn6 (F)V
      // 0ae: aload 0
      // 0af: aload 7
      // 0b1: putfield sakura/core/ScoreboardHud.mcObj1 Lnet/minecraft/class_1309;
      // 0b4: aload 0
      // 0b5: getfield sakura/core/ScoreboardHud.field15 Lsakura/event/EventHelper2;
      // 0b8: invokevirtual sakura/event/EventHelper2.fn705 ()Z
      // 0bb: aload 4
      // 0bd: ifnull 0ca
      // 0c0: ifeq 0d6
      // 0c3: aload 0
      // 0c4: getfield sakura/core/ScoreboardHud.field14 Lsakura/util/LyricsLookupService;
      // 0c7: invokevirtual sakura/util/LyricsLookupService.fn35 ()Z
      // 0ca: aload 4
      // 0cc: ifnull 0d3
      // 0cf: ifeq 0d6
      // 0d2: bipush 1
      // 0d3: goto 0d7
      // 0d6: bipush 0
      // 0d7: istore 8
      // 0d9: iload 8
      // 0db: ifeq 0e4
      // 0de: ldc_w ""
      // 0e1: goto 0e8
      // 0e4: aload 0
      // 0e5: invokevirtual sakura/core/ScoreboardHud.fn139 ()Ljava/lang/String;
      // 0e8: astore 9
      // 0ea: aload 0
      // 0eb: getfield sakura/core/ScoreboardHud.field10 Lsakura/core/CoreRecord12;
      // 0ee: aload 4
      // 0f0: ifnull 0fa
      // 0f3: ifnull 133
      // 0f6: aload 0
      // 0f7: getfield sakura/core/ScoreboardHud.field10 Lsakura/core/CoreRecord12;
      // 0fa: invokevirtual sakura/core/CoreRecord12.str1 ()Ljava/lang/String;
      // 0fd: ldc_w 7.2
      // 100: bipush 1
      // 101: invokestatic sakura/config/ConfigHelper1.fn1 (Ljava/lang/String;FZ)F
      // 104: aload 0
      // 105: getfield sakura/core/ScoreboardHud.field10 Lsakura/core/CoreRecord12;
      // 108: invokevirtual sakura/core/CoreRecord12.str2 ()Ljava/lang/String;
      // 10b: ldc_w 6.0
      // 10e: bipush 0
      // 10f: invokestatic sakura/config/ConfigHelper1.fn1 (Ljava/lang/String;FZ)F
      // 112: invokestatic java/lang/Math.max (FF)F
      // 115: fstore 12
      // 117: ldc_w 120.0
      // 11a: ldc_w 40.0
      // 11d: fload 12
      // 11f: fadd
      // 120: ldc_w 14.0
      // 123: fadd
      // 124: invokestatic java/lang/Math.max (FF)F
      // 127: fstore 10
      // 129: ldc_w 30.0
      // 12c: fstore 11
      // 12e: aload 4
      // 130: ifnonnull 1b0
      // 133: aload 7
      // 135: ifnull 163
      // 138: ldc_w 136.0
      // 13b: ldc_w 40.0
      // 13e: aload 7
      // 140: invokevirtual net/minecraft/class_1309.method_5477 ()Lnet/minecraft/class_2561;
      // 143: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 148: ldc_w 7.2
      // 14b: bipush 1
      // 14c: invokestatic sakura/config/ConfigHelper1.fn1 (Ljava/lang/String;FZ)F
      // 14f: fadd
      // 150: ldc_w 40.0
      // 153: fadd
      // 154: invokestatic java/lang/Math.max (FF)F
      // 157: fstore 10
      // 159: ldc_w 30.0
      // 15c: fstore 11
      // 15e: aload 4
      // 160: ifnonnull 1b0
      // 163: iload 8
      // 165: ifeq 19d
      // 168: ldc_w 244.0
      // 16b: getstatic sakura/core/ScoreboardHud.mcObj1 Lnet/minecraft/class_310;
      // 16e: invokevirtual net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 171: invokevirtual net/minecraft/class_1041.method_4486 ()I
      // 174: i2f
      // 175: aload 0
      // 176: invokevirtual sakura/core/ScoreboardHud.fn128 ()F
      // 179: fdiv
      // 17a: ldc_w 4.0
      // 17d: fsub
      // 17e: invokestatic java/lang/Math.min (FF)F
      // 181: fstore 10
      // 183: aload 0
      // 184: getfield sakura/core/ScoreboardHud.field18 Lsakura/event/EventHelper2;
      // 187: invokevirtual sakura/event/EventHelper2.fn705 ()Z
      // 18a: ifeq 193
      // 18d: ldc_w 23.0
      // 190: goto 196
      // 193: ldc_w 42.0
      // 196: fstore 11
      // 198: aload 4
      // 19a: ifnonnull 1b0
      // 19d: aload 9
      // 19f: ldc_w 6.6
      // 1a2: bipush 1
      // 1a3: invokestatic sakura/config/ConfigHelper1.fn1 (Ljava/lang/String;FZ)F
      // 1a6: ldc_w 28.0
      // 1a9: fadd
      // 1aa: fstore 10
      // 1ac: ldc 18.0
      // 1ae: fstore 11
      // 1b0: aload 0
      // 1b1: getfield sakura/core/ScoreboardHud.field11 Lsakura/util/UtilHelper5;
      // 1b4: fload 10
      // 1b6: invokevirtual sakura/util/UtilHelper5.fn5 (F)F
      // 1b9: fstore 12
      // 1bb: aload 0
      // 1bc: getfield sakura/core/ScoreboardHud.field12 Lsakura/util/UtilHelper5;
      // 1bf: fload 11
      // 1c1: invokevirtual sakura/util/UtilHelper5.fn5 (F)F
      // 1c4: fstore 13
      // 1c6: aload 0
      // 1c7: fload 10
      // 1c9: fload 12
      // 1cb: invokestatic java/lang/Math.max (FF)F
      // 1ce: putfield sakura/core/ScoreboardHud.floatVal6 F
      // 1d1: aload 0
      // 1d2: fload 11
      // 1d4: fload 13
      // 1d6: invokestatic java/lang/Math.max (FF)F
      // 1d9: putfield sakura/core/ScoreboardHud.floatVal7 F
      // 1dc: aload 0
      // 1dd: getfield sakura/core/ScoreboardHud.floatVal6 F
      // 1e0: fload 12
      // 1e2: fsub
      // 1e3: fconst_2
      // 1e4: fdiv
      // 1e5: fstore 14
      // 1e7: fconst_0
      // 1e8: fstore 15
      // 1ea: fconst_0
      // 1eb: invokestatic sakura/screen/GuiBlurController.fn44 (F)I
      // 1ee: istore 16
      // 1f0: aload 1
      // 1f1: fload 14
      // 1f3: fload 15
      // 1f5: fload 12
      // 1f7: fload 13
      // 1f9: fload 13
      // 1fb: fconst_2
      // 1fc: fdiv
      // 1fd: invokestatic sakura/screen/GuiBlurController.fn4 (Lnet/minecraft/class_332;FFFFF)V
      // 200: fconst_1
      // 201: fload 12
      // 203: fload 10
      // 205: fsub
      // 206: invokestatic java/lang/Math.abs (F)F
      // 209: fload 13
      // 20b: fload 11
      // 20d: fsub
      // 20e: invokestatic java/lang/Math.abs (F)F
      // 211: fadd
      // 212: ldc 18.0
      // 214: fdiv
      // 215: fsub
      // 216: invokestatic sakura/util/UtilHelper5.fn10 (F)F
      // 219: fstore 17
      // 21b: fload 17
      // 21d: aload 4
      // 21f: ifnull 22b
      // 222: ldc_w 0.05
      // 225: fcmpg
      // 226: iflt 5a6
      // 229: fload 17
      // 22b: aload 4
      // 22d: ifnull 240
      // 230: invokestatic sakura/config/ConfigHelper1.fn48 (F)V
      // 233: aload 0
      // 234: getfield sakura/core/ScoreboardHud.field10 Lsakura/core/CoreRecord12;
      // 237: ifnull 351
      // 23a: fload 14
      // 23c: ldc_w 6.0
      // 23f: fadd
      // 240: fstore 18
      // 242: fload 15
      // 244: fload 13
      // 246: fconst_2
      // 247: fdiv
      // 248: fadd
      // 249: fstore 19
      // 24b: dconst_1
      // 24c: dload 5
      // 24e: aload 0
      // 24f: getfield sakura/core/ScoreboardHud.doubleVal1 D
      // 252: dsub
      // 253: ldc2_w 0.25
      // 256: ddiv
      // 257: invokestatic java/lang/Math.min (DD)D
      // 25a: d2f
      // 25b: fstore 20
      // 25d: aload 1
      // 25e: getstatic sakura/net/NetEnum2.field1 Lsakura/net/NetEnum2;
      // 261: fload 18
      // 263: ldc_w 4.0
      // 266: fsub
      // 267: fload 19
      // 269: ldc 13.0
      // 26b: fsub
      // 26c: ldc_w 26.0
      // 26f: iload 16
      // 271: ldc_w 110.0
      // 274: fload 20
      // 276: fmul
      // 277: invokestatic java/lang/Math.round (F)I
      // 27a: invokestatic sakura/util/UtilHelper3_2.fn3 (II)I
      // 27d: bipush 1
      // 27e: invokestatic sakura/config/ConfigHelper1.fn1 (Lnet/minecraft/class_332;Lsakura/net/NetEnum2;FFFIZ)V
      // 281: aload 1
      // 282: fload 18
      // 284: ldc_w 9.0
      // 287: fadd
      // 288: fload 19
      // 28a: ldc_w 9.0
      // 28d: iload 16
      // 28f: bipush 64
      // 291: invokestatic sakura/util/UtilHelper3_2.fn3 (II)I
      // 294: invokestatic sakura/config/ConfigHelper1.fn3 (Lnet/minecraft/class_332;FFFI)V
      // 297: aload 1
      // 298: aload 0
      // 299: getfield sakura/core/ScoreboardHud.field10 Lsakura/core/CoreRecord12;
      // 29c: invokevirtual sakura/core/CoreRecord12.field1 ()Lsakura/net/SubCategory;
      // 29f: fload 18
      // 2a1: ldc_w 4.5
      // 2a4: fadd
      // 2a5: fload 19
      // 2a7: ldc_w 4.5
      // 2aa: fsub
      // 2ab: ldc_w 9.0
      // 2ae: iload 16
      // 2b0: invokestatic sakura/config/ConfigHelper1.fn1 (Lnet/minecraft/class_332;Lsakura/net/SubCategory;FFFI)V
      // 2b3: aload 1
      // 2b4: aload 0
      // 2b5: getfield sakura/core/ScoreboardHud.field10 Lsakura/core/CoreRecord12;
      // 2b8: invokevirtual sakura/core/CoreRecord12.str1 ()Ljava/lang/String;
      // 2bb: fload 12
      // 2bd: ldc_w 44.0
      // 2c0: fsub
      // 2c1: ldc_w 7.2
      // 2c4: bipush 1
      // 2c5: invokestatic sakura/config/ConfigHelper1.fn1 (Ljava/lang/String;FFZ)Ljava/lang/String;
      // 2c8: fload 18
      // 2ca: ldc_w 24.0
      // 2cd: fadd
      // 2ce: fload 19
      // 2d0: ldc_w 9.0
      // 2d3: fsub
      // 2d4: ldc_w 7.2
      // 2d7: bipush -1
      // 2d8: bipush 1
      // 2d9: invokestatic sakura/config/ConfigHelper1.fn1 (Lnet/minecraft/class_332;Ljava/lang/String;FFFIZ)F
      // 2dc: pop
      // 2dd: aload 1
      // 2de: aload 0
      // 2df: getfield sakura/core/ScoreboardHud.field10 Lsakura/core/CoreRecord12;
      // 2e2: invokevirtual sakura/core/CoreRecord12.str2 ()Ljava/lang/String;
      // 2e5: fload 12
      // 2e7: ldc_w 44.0
      // 2ea: fsub
      // 2eb: ldc_w 6.0
      // 2ee: bipush 0
      // 2ef: invokestatic sakura/config/ConfigHelper1.fn1 (Ljava/lang/String;FFZ)Ljava/lang/String;
      // 2f2: fload 18
      // 2f4: ldc_w 24.0
      // 2f7: fadd
      // 2f8: fload 19
      // 2fa: ldc_w 1.5
      // 2fd: fadd
      // 2fe: ldc_w 6.0
      // 301: ldc_w -5855570
      // 304: bipush 0
      // 305: invokestatic sakura/config/ConfigHelper1.fn1 (Lnet/minecraft/class_332;Ljava/lang/String;FFFIZ)F
      // 308: pop
      // 309: fconst_1
      // 30a: dload 5
      // 30c: aload 0
      // 30d: getfield sakura/core/ScoreboardHud.doubleVal1 D
      // 310: dsub
      // 311: aload 0
      // 312: getfield sakura/core/ScoreboardHud.field8 Lsakura/event/NumberSetting;
      // 315: invokevirtual sakura/event/NumberSetting.fn718 ()F
      // 318: f2d
      // 319: ddiv
      // 31a: d2f
      // 31b: fsub
      // 31c: fstore 21
      // 31e: aload 1
      // 31f: fload 14
      // 321: fload 13
      // 323: fconst_2
      // 324: fdiv
      // 325: fadd
      // 326: fload 15
      // 328: fload 13
      // 32a: fadd
      // 32b: ldc_w 2.2
      // 32e: fsub
      // 32f: fload 12
      // 331: fload 13
      // 333: fsub
      // 334: fconst_0
      // 335: fload 21
      // 337: invokestatic java/lang/Math.max (FF)F
      // 33a: fmul
      // 33b: ldc_w 1.2
      // 33e: ldc_w 0.6
      // 341: iload 16
      // 343: sipush 144
      // 346: invokestatic sakura/util/UtilHelper3_2.fn3 (II)I
      // 349: invokestatic sakura/config/ConfigHelper1.fn1 (Lnet/minecraft/class_332;FFFFFI)V
      // 34c: aload 4
      // 34e: ifnonnull 598
      // 351: aload 7
      // 353: ifnull 4bf
      // 356: fload 15
      // 358: fload 13
      // 35a: fconst_2
      // 35b: fdiv
      // 35c: fadd
      // 35d: fstore 18
      // 35f: aload 4
      // 361: ifnull 3a1
      // 364: aload 7
      // 366: instanceof net/minecraft/class_742
      // 369: ifeq 38f
      // 36c: aload 7
      // 36e: checkcast net/minecraft/class_742
      // 371: astore 19
      // 373: aload 1
      // 374: aload 19
      // 376: invokevirtual net/minecraft/class_742.method_52814 ()Lnet/minecraft/class_8685;
      // 379: fload 14
      // 37b: ldc_w 6.0
      // 37e: fadd
      // 37f: fload 18
      // 381: ldc_w 9.0
      // 384: fsub
      // 385: ldc 18.0
      // 387: invokestatic sakura/config/ConfigHelper1.fn1 (Lnet/minecraft/class_332;Lnet/minecraft/class_8685;FFF)V
      // 38a: aload 4
      // 38c: ifnonnull 3ba
      // 38f: aload 1
      // 390: fload 14
      // 392: ldc_w 15.0
      // 395: fadd
      // 396: fload 18
      // 398: ldc_w 9.0
      // 39b: ldc_w -14540249
      // 39e: invokestatic sakura/config/ConfigHelper1.fn3 (Lnet/minecraft/class_332;FFFI)V
      // 3a1: aload 1
      // 3a2: getstatic sakura/net/SubCategory.field20 Lsakura/net/SubCategory;
      // 3a5: fload 14
      // 3a7: ldc_w 10.5
      // 3aa: fadd
      // 3ab: fload 18
      // 3ad: ldc_w 4.5
      // 3b0: fsub
      // 3b1: ldc_w 9.0
      // 3b4: ldc_w -5855570
      // 3b7: invokestatic sakura/config/ConfigHelper1.fn1 (Lnet/minecraft/class_332;Lsakura/net/SubCategory;FFFI)V
      // 3ba: aload 7
      // 3bc: aload 4
      // 3be: ifnull 3e0
      // 3c1: instanceof net/minecraft/class_1657
      // 3c4: ifeq 3de
      // 3c7: aload 7
      // 3c9: checkcast net/minecraft/class_1657
      // 3cc: astore 20
      // 3ce: aload 20
      // 3d0: invokevirtual net/minecraft/class_1657.method_5477 ()Lnet/minecraft/class_2561;
      // 3d3: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 3d8: invokestatic sakura/module/Streamer.fn28 (Ljava/lang/String;)Ljava/lang/String;
      // 3db: goto 3e8
      // 3de: aload 7
      // 3e0: invokevirtual net/minecraft/class_1309.method_5477 ()Lnet/minecraft/class_2561;
      // 3e3: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 3e8: astore 19
      // 3ea: fconst_0
      // 3eb: fconst_1
      // 3ec: aload 7
      // 3ee: invokevirtual net/minecraft/class_1309.method_6032 ()F
      // 3f1: fconst_1
      // 3f2: aload 7
      // 3f4: invokevirtual net/minecraft/class_1309.method_6063 ()F
      // 3f7: invokestatic java/lang/Math.max (FF)F
      // 3fa: fdiv
      // 3fb: invokestatic java/lang/Math.min (FF)F
      // 3fe: invokestatic java/lang/Math.max (FF)F
      // 401: fstore 20
      // 403: aload 0
      // 404: getfield sakura/core/ScoreboardHud.field13 Lsakura/util/UtilHelper5;
      // 407: fload 20
      // 409: invokevirtual sakura/util/UtilHelper5.fn5 (F)F
      // 40c: fstore 21
      // 40e: aload 1
      // 40f: aload 19
      // 411: fload 12
      // 413: ldc 80.0
      // 415: fsub
      // 416: ldc_w 7.2
      // 419: bipush 1
      // 41a: invokestatic sakura/config/ConfigHelper1.fn1 (Ljava/lang/String;FFZ)Ljava/lang/String;
      // 41d: fload 14
      // 41f: ldc_w 30.0
      // 422: fadd
      // 423: fload 18
      // 425: ldc_w 9.0
      // 428: fsub
      // 429: ldc_w 7.2
      // 42c: bipush -1
      // 42d: bipush 1
      // 42e: invokestatic sakura/config/ConfigHelper1.fn1 (Lnet/minecraft/class_332;Ljava/lang/String;FFFIZ)F
      // 431: pop
      // 432: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 435: ldc_w "%.1f"
      // 438: bipush 1
      // 439: anewarray 276
      // 43c: dup
      // 43d: bipush 0
      // 43e: aload 7
      // 440: invokevirtual net/minecraft/class_1309.method_6032 ()F
      // 443: aload 7
      // 445: invokevirtual net/minecraft/class_1309.method_6067 ()F
      // 448: fadd
      // 449: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 44c: aastore
      // 44d: invokestatic java/lang/String.format (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 450: astore 22
      // 452: aload 1
      // 453: aload 22
      // 455: fload 14
      // 457: fload 12
      // 459: fadd
      // 45a: ldc_w 12.0
      // 45d: fsub
      // 45e: fload 18
      // 460: ldc_w 4.5
      // 463: fsub
      // 464: ldc_w 6.6
      // 467: bipush -1
      // 468: bipush 1
      // 469: invokestatic sakura/config/ConfigHelper1.fn4 (Lnet/minecraft/class_332;Ljava/lang/String;FFFIZ)F
      // 46c: pop
      // 46d: fload 14
      // 46f: ldc_w 30.0
      // 472: fadd
      // 473: fstore 23
      // 475: fload 12
      // 477: ldc_w 42.0
      // 47a: fsub
      // 47b: fstore 24
      // 47d: aload 1
      // 47e: fload 23
      // 480: fload 18
      // 482: ldc_w 3.0
      // 485: fadd
      // 486: fload 24
      // 488: ldc_w 3.0
      // 48b: ldc_w 1.5
      // 48e: ldc_w 822083583
      // 491: invokestatic sakura/config/ConfigHelper1.fn1 (Lnet/minecraft/class_332;FFFFFI)V
      // 494: aload 1
      // 495: fload 23
      // 497: fload 18
      // 499: ldc_w 3.0
      // 49c: fadd
      // 49d: ldc_w 3.0
      // 4a0: fload 24
      // 4a2: fload 21
      // 4a4: fmul
      // 4a5: invokestatic java/lang/Math.max (FF)F
      // 4a8: ldc_w 3.0
      // 4ab: ldc_w 1.5
      // 4ae: fconst_0
      // 4af: invokestatic sakura/screen/GuiBlurController.fn44 (F)I
      // 4b2: ldc 0.5
      // 4b4: invokestatic sakura/screen/GuiBlurController.fn44 (F)I
      // 4b7: invokestatic sakura/config/ConfigHelper1.fn1 (Lnet/minecraft/class_332;FFFFFII)V
      // 4ba: aload 4
      // 4bc: ifnonnull 598
      // 4bf: iload 8
      // 4c1: aload 4
      // 4c3: ifnull 4d2
      // 4c6: ifeq 564
      // 4c9: aload 0
      // 4ca: getfield sakura/core/ScoreboardHud.field19 Lsakura/event/EventHelper3;
      // 4cd: ldc "Bright"
      // 4cf: invokevirtual sakura/event/EventHelper3.fn98 (Ljava/lang/String;)Z
      // 4d2: aload 4
      // 4d4: ifnull 4e7
      // 4d7: ifeq 4de
      // 4da: bipush -1
      // 4db: goto 4f3
      // 4de: aload 0
      // 4df: getfield sakura/core/ScoreboardHud.field19 Lsakura/event/EventHelper3;
      // 4e2: ldc "Soft"
      // 4e4: invokevirtual sakura/event/EventHelper3.fn98 (Ljava/lang/String;)Z
      // 4e7: ifeq 4ef
      // 4ea: ldc 0.5
      // 4ec: goto 4f0
      // 4ef: fconst_0
      // 4f0: invokestatic sakura/screen/GuiBlurController.fn44 (F)I
      // 4f3: istore 18
      // 4f5: aload 1
      // 4f6: fload 14
      // 4f8: ldc_w 5.0
      // 4fb: fadd
      // 4fc: fload 15
      // 4fe: fload 13
      // 500: ldc_w 19.0
      // 503: fsub
      // 504: fconst_2
      // 505: fdiv
      // 506: fadd
      // 507: ldc_w 19.0
      // 50a: invokestatic sakura/util/MediaArtworkLoader.fn1 (Lnet/minecraft/class_332;FFF)Z
      // 50d: istore 19
      // 50f: aload 4
      // 511: ifnull 55f
      // 514: iload 19
      // 516: ifne 532
      // 519: aload 1
      // 51a: getstatic sakura/net/SubCategory.field1 Lsakura/net/SubCategory;
      // 51d: fload 14
      // 51f: ldc_w 6.0
      // 522: fadd
      // 523: fload 13
      // 525: fconst_2
      // 526: fdiv
      // 527: ldc_w 5.0
      // 52a: fsub
      // 52b: ldc 10.0
      // 52d: iload 16
      // 52f: invokestatic sakura/config/ConfigHelper1.fn1 (Lnet/minecraft/class_332;Lsakura/net/SubCategory;FFFI)V
      // 532: aload 0
      // 533: getfield sakura/core/ScoreboardHud.field14 Lsakura/util/LyricsLookupService;
      // 536: aload 1
      // 537: fload 14
      // 539: ldc 10.0
      // 53b: fadd
      // 53c: fload 15
      // 53e: fload 12
      // 540: ldc 10.0
      // 542: fsub
      // 543: fload 13
      // 545: iload 18
      // 547: aload 0
      // 548: getfield sakura/core/ScoreboardHud.field17 Lsakura/event/NumberSetting;
      // 54b: invokevirtual sakura/event/NumberSetting.fn719 ()I
      // 54e: aload 0
      // 54f: getfield sakura/core/ScoreboardHud.field16 Lsakura/event/EventHelper2;
      // 552: invokevirtual sakura/event/EventHelper2.fn705 ()Z
      // 555: aload 0
      // 556: getfield sakura/core/ScoreboardHud.field18 Lsakura/event/EventHelper2;
      // 559: invokevirtual sakura/event/EventHelper2.fn705 ()Z
      // 55c: invokevirtual sakura/util/LyricsLookupService.fn1 (Lnet/minecraft/class_332;FFFFIIZZ)V
      // 55f: aload 4
      // 561: ifnonnull 598
      // 564: fload 15
      // 566: fload 13
      // 568: fconst_2
      // 569: fdiv
      // 56a: fadd
      // 56b: fstore 18
      // 56d: aload 1
      // 56e: getstatic sakura/net/SubCategory.field1 Lsakura/net/SubCategory;
      // 571: fload 14
      // 573: ldc_w 4.5
      // 576: fadd
      // 577: fload 18
      // 579: ldc_w 5.5
      // 57c: fsub
      // 57d: ldc_w 11.0
      // 580: iload 16
      // 582: invokestatic sakura/config/ConfigHelper1.fn1 (Lnet/minecraft/class_332;Lsakura/net/SubCategory;FFFI)V
      // 585: aload 1
      // 586: aload 9
      // 588: fload 14
      // 58a: ldc 18.0
      // 58c: fadd
      // 58d: fload 18
      // 58f: ldc_w 6.6
      // 592: bipush -1
      // 593: bipush 1
      // 594: invokestatic sakura/config/ConfigHelper1.fn2 (Lnet/minecraft/class_332;Ljava/lang/String;FFFIZ)F
      // 597: pop
      // 598: invokestatic sakura/config/ConfigHelper1.fn619 ()V
      // 59b: goto 5a6
      // 59e: astore 25
      // 5a0: invokestatic sakura/config/ConfigHelper1.fn619 ()V
      // 5a3: aload 25
      // 5a5: athrow
      // 5a6: return
   }

   private String fn139() {
      ScoreboardHud var6 = null;
      ScoreboardHud var8 = null;
      Module[] var1 = Category.fn120();
      long var2 = this.field3.fn705() ? System.currentTimeMillis() / 60000L : -1L;
      int var10000 = ((this.field4.fn705()) ? 1 : 0);
      if (var1 != null) {
         var10000 = var10000 != 0 ? class_310.method_1551().method_47599() : -1;
      }

      int var4 = var10000;
      if (var1 != null) {
         label68: {
            if (var2 == this.longVal1 && var4 == this.intVal1) {
               var6 = this;
               if (var1 == null) {
                  break label68;
               }

               if (this.str1 != null) {
                  return this.str1;
               }
            }

            this.longVal1 = var2;
            var6 = this;
         }

         var6.intVal1 = var4;
      }

      StringBuilder var5;
      label74: {
         var5 = new StringBuilder();
         boolean var7 = this.field3.fn705();
         if (var1 != null) {
            if (var7) {
               var5.append(LocalTime.now().format(field2));
            }

            var8 = this;
            if (var1 == null) {
               break label74;
            }

            var7 = this.field4.fn705();
         }

         if (var7 && var1 != null) {
            if (!var5.isEmpty()) {
               var5.append("  ·  ");
            }

            var5.append(class_310.method_1551().method_47599()).append(" fps");
         }

         var8 = this;
      }

      StringBuilder var10001 = var5;
      if (var1 != null) {
         if (var5.isEmpty()) {
            return var8.str1 = "Sakura";
         }

         var10001 = var5;
      }

      return var8.str1 = var10001.toString();
   }
}
