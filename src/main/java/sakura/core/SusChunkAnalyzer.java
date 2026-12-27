package sakura.core;

import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_638;
import sakura.module.Module;

public final class SusChunkAnalyzer {
   private final class_638 mcObj1;
   private final boolean flag1;

   public SusChunkAnalyzer(class_638 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 03: aload 0
      // 04: invokespecial java/lang/Object.<init> ()V
      // 07: astore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: putfield sakura/core/SusChunkAnalyzer.mcObj1 Lnet/minecraft/class_638;
      // 0d: invokestatic net/minecraft/class_310.method_1551 ()Lnet/minecraft/class_310;
      // 10: invokevirtual net/minecraft/class_310.method_1562 ()Lnet/minecraft/class_634;
      // 13: astore 3
      // 14: aload 0
      // 15: aload 3
      // 16: aload 2
      // 17: ifnull 25
      // 1a: ifnull 58
      // 1d: goto 24
      // 20: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 23: athrow
      // 24: aload 3
      // 25: invokevirtual net/minecraft/class_634.method_52790 ()Ljava/lang/String;
      // 28: aload 2
      // 29: ifnull 41
      // 2c: ifnull 58
      // 2f: goto 36
      // 32: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 35: athrow
      // 36: aload 3
      // 37: invokevirtual net/minecraft/class_634.method_52790 ()Ljava/lang/String;
      // 3a: goto 41
      // 3d: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 40: athrow
      // 41: ldc "DonutFolia"
      // 43: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 46: aload 2
      // 47: ifnull 55
      // 4a: ifeq 58
      // 4d: goto 54
      // 50: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 53: athrow
      // 54: bipush 1
      // 55: goto 59
      // 58: bipush 0
      // 59: putfield sakura/core/SusChunkAnalyzer.flag1 Z
      // 5c: return
      this.mcObj1 = param1;
      net.minecraft.class_634 var3 = net.minecraft.class_310.method_1551().method_1562();
      this.flag1 = var3 != null && var3.method_52790() != null && var3.method_52790().contains("DonutFolia");
   }

   public static CombatModeEnum fn1(class_2680 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 003: aload 0
      // 004: invokestatic sakura/core/CoreHelper38.fn3 (Lnet/minecraft/class_2680;)Ljava/lang/String;
      // 007: astore 2
      // 008: astore 1
      // 009: aload 2
      // 00a: ldc "kelp"
      // 00c: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 00f: aload 1
      // 010: ifnull 02b
      // 013: ifeq 025
      // 016: goto 01d
      // 019: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 01c: athrow
      // 01d: getstatic sakura/core/CombatModeEnum.field1 Lsakura/core/CombatModeEnum;
      // 020: areturn
      // 021: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 024: athrow
      // 025: aload 2
      // 026: ldc "cave_vines"
      // 028: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 02b: aload 1
      // 02c: ifnull 047
      // 02f: ifeq 041
      // 032: goto 039
      // 035: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 038: athrow
      // 039: getstatic sakura/core/CombatModeEnum.field2 Lsakura/core/CombatModeEnum;
      // 03c: areturn
      // 03d: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 040: athrow
      // 041: aload 2
      // 042: ldc "weeping_vines"
      // 044: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 047: aload 1
      // 048: ifnull 063
      // 04b: ifeq 05d
      // 04e: goto 055
      // 051: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 054: athrow
      // 055: getstatic sakura/core/CombatModeEnum.field3 Lsakura/core/CombatModeEnum;
      // 058: areturn
      // 059: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 05c: athrow
      // 05d: aload 2
      // 05e: ldc "bamboo"
      // 060: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 063: aload 1
      // 064: ifnull 07f
      // 067: ifeq 079
      // 06a: goto 071
      // 06d: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 070: athrow
      // 071: getstatic sakura/core/CombatModeEnum.field4 Lsakura/core/CombatModeEnum;
      // 074: areturn
      // 075: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 078: athrow
      // 079: aload 2
      // 07a: ldc "sugar_cane"
      // 07c: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 07f: aload 1
      // 080: ifnull 09b
      // 083: ifeq 095
      // 086: goto 08d
      // 089: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08c: athrow
      // 08d: getstatic sakura/core/CombatModeEnum.field5 Lsakura/core/CombatModeEnum;
      // 090: areturn
      // 091: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 094: athrow
      // 095: aload 2
      // 096: ldc "cactus"
      // 098: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 09b: aload 1
      // 09c: ifnull 0b7
      // 09f: ifeq 0b1
      // 0a2: goto 0a9
      // 0a5: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a8: athrow
      // 0a9: getstatic sakura/core/CombatModeEnum.field6 Lsakura/core/CombatModeEnum;
      // 0ac: areturn
      // 0ad: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b0: athrow
      // 0b1: aload 2
      // 0b2: ldc "cocoa"
      // 0b4: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0b7: aload 1
      // 0b8: ifnull 0d3
      // 0bb: ifeq 0cd
      // 0be: goto 0c5
      // 0c1: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c4: athrow
      // 0c5: getstatic sakura/core/CombatModeEnum.field7 Lsakura/core/CombatModeEnum;
      // 0c8: areturn
      // 0c9: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0cc: athrow
      // 0cd: aload 2
      // 0ce: ldc "sweet_berry_bush"
      // 0d0: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0d3: aload 1
      // 0d4: ifnull 0ef
      // 0d7: ifeq 0e9
      // 0da: goto 0e1
      // 0dd: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e0: athrow
      // 0e1: getstatic sakura/core/CombatModeEnum.field8 Lsakura/core/CombatModeEnum;
      // 0e4: areturn
      // 0e5: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e8: athrow
      // 0e9: aload 2
      // 0ea: ldc "nether_wart"
      // 0ec: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0ef: aload 1
      // 0f0: ifnull 10c
      // 0f3: ifeq 105
      // 0f6: goto 0fd
      // 0f9: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0fc: athrow
      // 0fd: getstatic sakura/core/CombatModeEnum.field9 Lsakura/core/CombatModeEnum;
      // 100: areturn
      // 101: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 104: athrow
      // 105: aload 0
      // 106: invokevirtual net/minecraft/class_2680.method_26204 ()Lnet/minecraft/class_2248;
      // 109: instanceof net/minecraft/class_2302
      // 10c: aload 1
      // 10d: ifnull 128
      // 110: ifeq 122
      // 113: goto 11a
      // 116: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 119: athrow
      // 11a: getstatic sakura/core/CombatModeEnum.field10 Lsakura/core/CombatModeEnum;
      // 11d: areturn
      // 11e: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 121: athrow
      // 122: aload 2
      // 123: ldc "melon_stem"
      // 125: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 128: aload 1
      // 129: ifnull 143
      // 12c: ifne 151
      // 12f: goto 136
      // 132: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 135: athrow
      // 136: aload 2
      // 137: ldc "pumpkin_stem"
      // 139: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 13c: goto 143
      // 13f: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 142: athrow
      // 143: aload 1
      // 144: ifnull 15f
      // 147: ifeq 159
      // 14a: goto 151
      // 14d: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 150: athrow
      // 151: getstatic sakura/core/CombatModeEnum.field11 Lsakura/core/CombatModeEnum;
      // 154: areturn
      // 155: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 158: athrow
      // 159: aload 2
      // 15a: ldc "budding_amethyst"
      // 15c: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 15f: aload 1
      // 160: ifnull 17a
      // 163: ifne 188
      // 166: goto 16d
      // 169: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 16c: athrow
      // 16d: aload 2
      // 16e: ldc "_amethyst_bud"
      // 170: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
      // 173: goto 17a
      // 176: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 179: athrow
      // 17a: aload 1
      // 17b: ifnull 196
      // 17e: ifeq 190
      // 181: goto 188
      // 184: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 187: athrow
      // 188: getstatic sakura/core/CombatModeEnum.field12 Lsakura/core/CombatModeEnum;
      // 18b: areturn
      // 18c: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 18f: athrow
      // 190: aload 2
      // 191: ldc "vine"
      // 193: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 196: aload 1
      // 197: ifnull 1b3
      // 19a: ifeq 1ac
      // 19d: goto 1a4
      // 1a0: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1a3: athrow
      // 1a4: getstatic sakura/core/CombatModeEnum.field13 Lsakura/core/CombatModeEnum;
      // 1a7: areturn
      // 1a8: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1ab: athrow
      // 1ac: aload 0
      // 1ad: invokevirtual net/minecraft/class_2680.method_26204 ()Lnet/minecraft/class_2248;
      // 1b0: instanceof net/minecraft/class_2397
      // 1b3: aload 1
      // 1b4: ifnull 1cf
      // 1b7: ifeq 1c9
      // 1ba: goto 1c1
      // 1bd: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c0: athrow
      // 1c1: getstatic sakura/core/CombatModeEnum.field14 Lsakura/core/CombatModeEnum;
      // 1c4: areturn
      // 1c5: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c8: athrow
      // 1c9: aload 2
      // 1ca: ldc "dirt"
      // 1cc: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1cf: aload 1
      // 1d0: ifnull 1ea
      // 1d3: ifne 213
      // 1d6: goto 1dd
      // 1d9: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1dc: athrow
      // 1dd: aload 2
      // 1de: ldc "grass_block"
      // 1e0: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1e3: goto 1ea
      // 1e6: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1e9: athrow
      // 1ea: aload 1
      // 1eb: ifnull 205
      // 1ee: ifne 213
      // 1f1: goto 1f8
      // 1f4: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1f7: athrow
      // 1f8: aload 2
      // 1f9: ldc "mycelium"
      // 1fb: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1fe: goto 205
      // 201: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 204: athrow
      // 205: aload 1
      // 206: ifnull 221
      // 209: ifeq 21b
      // 20c: goto 213
      // 20f: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 212: athrow
      // 213: getstatic sakura/core/CombatModeEnum.field15 Lsakura/core/CombatModeEnum;
      // 216: areturn
      // 217: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 21a: athrow
      // 21b: aload 2
      // 21c: ldc "mangrove_propagule"
      // 21e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 221: aload 1
      // 222: ifnull 23d
      // 225: ifeq 237
      // 228: goto 22f
      // 22b: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 22e: athrow
      // 22f: getstatic sakura/core/CombatModeEnum.field16 Lsakura/core/CombatModeEnum;
      // 232: areturn
      // 233: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 236: athrow
      // 237: aload 2
      // 238: ldc "eyeblossom"
      // 23a: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
      // 23d: ifeq 24a
      // 240: getstatic sakura/core/CombatModeEnum.field17 Lsakura/core/CombatModeEnum;
      // 243: goto 24b
      // 246: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 249: athrow
      // 24a: aconst_null
      // 24b: areturn
      return null;
   }

   private class_2680 fn1(class_2338 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 03: astore 2
      // 04: aload 0
      // 05: getfield sakura/core/SusChunkAnalyzer.mcObj1 Lnet/minecraft/class_638;
      // 08: aload 1
      // 09: invokevirtual net/minecraft/class_2338.method_10264 ()I
      // 0c: invokevirtual net/minecraft/class_638.method_31601 (I)Z
      // 0f: aload 2
      // 10: ifnull 42
      // 13: ifne 57
      // 16: goto 1d
      // 19: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c: athrow
      // 1d: aload 0
      // 1e: getfield sakura/core/SusChunkAnalyzer.mcObj1 Lnet/minecraft/class_638;
      // 21: aload 1
      // 22: aload 2
      // 23: ifnull 51
      // 26: goto 2d
      // 29: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2c: athrow
      // 2d: invokevirtual net/minecraft/class_2338.method_10263 ()I
      // 30: bipush 4
      // 31: ishr
      // 32: aload 1
      // 33: invokevirtual net/minecraft/class_2338.method_10260 ()I
      // 36: bipush 4
      // 37: ishr
      // 38: invokevirtual net/minecraft/class_638.method_8393 (II)Z
      // 3b: goto 42
      // 3e: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 41: athrow
      // 42: ifeq 57
      // 45: aload 0
      // 46: getfield sakura/core/SusChunkAnalyzer.mcObj1 Lnet/minecraft/class_638;
      // 49: aload 1
      // 4a: goto 51
      // 4d: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 50: athrow
      // 51: invokevirtual net/minecraft/class_638.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 54: goto 58
      // 57: aconst_null
      // 58: areturn
      return null;
   }

   private boolean fn2(class_2338 var1) {
      class_2680 var6 = null;
      Module[] var10000 = Category.fn120();
      class_2680 var3 = this.fn1(var1);
      Module[] var2 = var10000;

      label33: {
         try {
            var6 = var3;
            if (var2 == null) {
               break label33;
            }

            if (var3 == null) {
               return false;
            }
         } catch (MatchException var5) {
            throw fn1(var5);
         }

         var6 = var3;
      }

      try {
         boolean var7 = var6.method_26215();
         if (var2 == null) {
            return var7;
         }

         if (var7) {
            return true;
         }
      } catch (MatchException var4) {
         throw fn1(var4);
      }

      return false;
   }

   private boolean fn3(class_2338 var1) {
      class_2680 var6 = null;
      Module[] var10000 = Category.fn120();
      class_2680 var3 = this.fn1(var1);
      Module[] var2 = var10000;

      label33: {
         try {
            var6 = var3;
            if (var2 == null) {
               break label33;
            }

            if (var3 == null) {
               return false;
            }
         } catch (MatchException var5) {
            throw fn1(var5);
         }

         var6 = var3;
      }

      try {
         boolean var7 = CoreHelper38.fn3(var6).equals("water");
         if (var2 == null) {
            return var7;
         }

         if (var7) {
            return true;
         }
      } catch (MatchException var4) {
         throw fn1(var4);
      }

      return false;
   }

   private int fn1(class_2338 param1, class_2680 param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 03: bipush 1
      // 04: istore 5
      // 06: astore 4
      // 08: iload 5
      // 0a: iload 3
      // 0b: if_icmpge 55
      // 0e: aload 0
      // 0f: aload 1
      // 10: bipush 0
      // 11: iload 5
      // 13: ineg
      // 14: bipush 0
      // 15: invokestatic sakura/core/CoreHelper38.fn2 (Lnet/minecraft/class_2338;III)Lnet/minecraft/class_2338;
      // 18: invokevirtual sakura/core/SusChunkAnalyzer.fn1 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 1b: astore 6
      // 1d: aload 6
      // 1f: aload 4
      // 21: ifnull 30
      // 24: ifnull 55
      // 27: goto 2e
      // 2a: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2d: athrow
      // 2e: aload 6
      // 30: invokevirtual net/minecraft/class_2680.method_26204 ()Lnet/minecraft/class_2248;
      // 33: aload 2
      // 34: invokevirtual net/minecraft/class_2680.method_26204 ()Lnet/minecraft/class_2248;
      // 37: if_acmpeq 46
      // 3a: aload 4
      // 3c: ifnonnull 55
      // 3f: goto 46
      // 42: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 45: athrow
      // 46: iinc 5 1
      // 49: aload 4
      // 4b: ifnonnull 08
      // 4e: goto 55
      // 51: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 54: athrow
      // 55: iload 5
      // 57: ireturn
      return 0;
   }

   private boolean fn4(class_2338 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 03: astore 2
      // 04: aload 0
      // 05: getfield sakura/core/SusChunkAnalyzer.mcObj1 Lnet/minecraft/class_638;
      // 08: aload 1
      // 09: invokevirtual net/minecraft/class_638.method_22339 (Lnet/minecraft/class_2338;)I
      // 0c: aload 2
      // 0d: ifnull 24
      // 10: bipush 9
      // 12: if_icmplt 27
      // 15: goto 1c
      // 18: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1b: athrow
      // 1c: bipush 1
      // 1d: goto 24
      // 20: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 23: athrow
      // 24: goto 28
      // 27: bipush 0
      // 28: ireturn
      return false;
   }

   public boolean fn1(class_2338 param1, class_2680 param2, CombatModeEnum param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 003: aload 1
      // 004: bipush 0
      // 005: bipush 1
      // 006: bipush 0
      // 007: invokestatic sakura/core/CoreHelper38.fn2 (Lnet/minecraft/class_2338;III)Lnet/minecraft/class_2338;
      // 00a: astore 5
      // 00c: astore 4
      // 00e: aload 2
      // 00f: ldc "age"
      // 011: bipush 0
      // 012: invokestatic sakura/core/CoreHelper38.fn1 (Lnet/minecraft/class_2680;Ljava/lang/String;I)I
      // 015: istore 6
      // 017: aload 3
      // 018: invokevirtual sakura/core/CombatModeEnum.ordinal ()I
      // 01b: tableswitch 81 0 16 95 208 298 362 484 547 639 669 727 757 821 879 888 1038 1104 1113 1172
      // 06c: new java/lang/MatchException
      // 06f: dup
      // 070: aconst_null
      // 071: aconst_null
      // 072: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 075: athrow
      // 076: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 079: athrow
      // 07a: aload 0
      // 07b: aload 5
      // 07d: invokevirtual sakura/core/SusChunkAnalyzer.fn3 (Lnet/minecraft/class_2338;)Z
      // 080: aload 4
      // 082: ifnull 0e8
      // 085: ifeq 0e7
      // 088: goto 08f
      // 08b: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08e: athrow
      // 08f: aload 0
      // 090: getfield sakura/core/SusChunkAnalyzer.flag1 Z
      // 093: aload 4
      // 095: ifnull 0ce
      // 098: goto 09f
      // 09b: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09e: athrow
      // 09f: ifeq 0cc
      // 0a2: goto 0a9
      // 0a5: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a8: athrow
      // 0a9: aload 0
      // 0aa: aload 1
      // 0ab: invokevirtual sakura/core/SusChunkAnalyzer.fn5 (Lnet/minecraft/class_2338;)I
      // 0ae: aload 4
      // 0b0: ifnull 0e8
      // 0b3: goto 0ba
      // 0b6: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b9: athrow
      // 0ba: bipush 3
      // 0bb: if_icmpge 0e7
      // 0be: goto 0c5
      // 0c1: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c4: athrow
      // 0c5: goto 0df
      // 0c8: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0cb: athrow
      // 0cc: iload 6
      // 0ce: aload 4
      // 0d0: ifnull 0e8
      // 0d3: bipush 25
      // 0d5: if_icmpge 0e7
      // 0d8: goto 0df
      // 0db: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0de: athrow
      // 0df: bipush 1
      // 0e0: goto 4b0
      // 0e3: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e6: athrow
      // 0e7: bipush 0
      // 0e8: goto 4b0
      // 0eb: aload 0
      // 0ec: getfield sakura/core/SusChunkAnalyzer.flag1 Z
      // 0ef: aload 4
      // 0f1: ifnull 142
      // 0f4: ifne 141
      // 0f7: goto 0fe
      // 0fa: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0fd: athrow
      // 0fe: iload 6
      // 100: aload 4
      // 102: ifnull 142
      // 105: goto 10c
      // 108: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 10b: athrow
      // 10c: bipush 25
      // 10e: if_icmpge 141
      // 111: goto 118
      // 114: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 117: athrow
      // 118: aload 0
      // 119: aload 1
      // 11a: bipush 0
      // 11b: bipush -1
      // 11c: bipush 0
      // 11d: invokestatic sakura/core/CoreHelper38.fn2 (Lnet/minecraft/class_2338;III)Lnet/minecraft/class_2338;
      // 120: invokevirtual sakura/core/SusChunkAnalyzer.fn2 (Lnet/minecraft/class_2338;)Z
      // 123: aload 4
      // 125: ifnull 142
      // 128: goto 12f
      // 12b: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 12e: athrow
      // 12f: ifeq 141
      // 132: goto 139
      // 135: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 138: athrow
      // 139: bipush 1
      // 13a: goto 4b0
      // 13d: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 140: athrow
      // 141: bipush 0
      // 142: goto 4b0
      // 145: iload 6
      // 147: aload 4
      // 149: ifnull 182
      // 14c: bipush 25
      // 14e: if_icmpge 181
      // 151: goto 158
      // 154: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 157: athrow
      // 158: aload 0
      // 159: aload 1
      // 15a: bipush 0
      // 15b: bipush -1
      // 15c: bipush 0
      // 15d: invokestatic sakura/core/CoreHelper38.fn2 (Lnet/minecraft/class_2338;III)Lnet/minecraft/class_2338;
      // 160: invokevirtual sakura/core/SusChunkAnalyzer.fn2 (Lnet/minecraft/class_2338;)Z
      // 163: aload 4
      // 165: ifnull 182
      // 168: goto 16f
      // 16b: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 16e: athrow
      // 16f: ifeq 181
      // 172: goto 179
      // 175: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 178: athrow
      // 179: bipush 1
      // 17a: goto 4b0
      // 17d: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 180: athrow
      // 181: bipush 0
      // 182: goto 4b0
      // 185: aload 2
      // 186: ldc "stage"
      // 188: bipush 0
      // 189: invokestatic sakura/core/CoreHelper38.fn1 (Lnet/minecraft/class_2680;Ljava/lang/String;I)I
      // 18c: aload 4
      // 18e: ifnull 1fc
      // 191: ifne 1fb
      // 194: goto 19b
      // 197: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 19a: athrow
      // 19b: aload 0
      // 19c: aload 5
      // 19e: invokevirtual sakura/core/SusChunkAnalyzer.fn2 (Lnet/minecraft/class_2338;)Z
      // 1a1: aload 4
      // 1a3: ifnull 1fc
      // 1a6: goto 1ad
      // 1a9: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1ac: athrow
      // 1ad: ifeq 1fb
      // 1b0: goto 1b7
      // 1b3: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1b6: athrow
      // 1b7: aload 0
      // 1b8: aload 1
      // 1b9: aload 2
      // 1ba: bipush 16
      // 1bc: invokevirtual sakura/core/SusChunkAnalyzer.fn1 (Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;I)I
      // 1bf: aload 4
      // 1c1: ifnull 1fc
      // 1c4: goto 1cb
      // 1c7: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1ca: athrow
      // 1cb: bipush 16
      // 1cd: if_icmpge 1fb
      // 1d0: goto 1d7
      // 1d3: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1d6: athrow
      // 1d7: aload 0
      // 1d8: aload 5
      // 1da: invokevirtual sakura/core/SusChunkAnalyzer.fn4 (Lnet/minecraft/class_2338;)Z
      // 1dd: aload 4
      // 1df: ifnull 1fc
      // 1e2: goto 1e9
      // 1e5: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1e8: athrow
      // 1e9: ifeq 1fb
      // 1ec: goto 1f3
      // 1ef: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1f2: athrow
      // 1f3: bipush 1
      // 1f4: goto 4b0
      // 1f7: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1fa: athrow
      // 1fb: bipush 0
      // 1fc: goto 4b0
      // 1ff: aload 0
      // 200: aload 5
      // 202: invokevirtual sakura/core/SusChunkAnalyzer.fn2 (Lnet/minecraft/class_2338;)Z
      // 205: aload 4
      // 207: ifnull 23b
      // 20a: ifeq 23a
      // 20d: goto 214
      // 210: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 213: athrow
      // 214: aload 0
      // 215: aload 1
      // 216: aload 2
      // 217: bipush 3
      // 218: invokevirtual sakura/core/SusChunkAnalyzer.fn1 (Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;I)I
      // 21b: aload 4
      // 21d: ifnull 23b
      // 220: goto 227
      // 223: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 226: athrow
      // 227: bipush 3
      // 228: if_icmpge 23a
      // 22b: goto 232
      // 22e: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 231: athrow
      // 232: bipush 1
      // 233: goto 4b0
      // 236: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 239: athrow
      // 23a: bipush 0
      // 23b: goto 4b0
      // 23e: aload 0
      // 23f: aload 5
      // 241: invokevirtual sakura/core/SusChunkAnalyzer.fn2 (Lnet/minecraft/class_2338;)Z
      // 244: aload 4
      // 246: ifnull 297
      // 249: ifeq 296
      // 24c: goto 253
      // 24f: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 252: athrow
      // 253: iload 6
      // 255: aload 4
      // 257: ifnull 293
      // 25a: goto 261
      // 25d: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 260: athrow
      // 261: bipush 15
      // 263: if_icmplt 28b
      // 266: goto 26d
      // 269: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 26c: athrow
      // 26d: aload 0
      // 26e: aload 1
      // 26f: aload 2
      // 270: bipush 3
      // 271: invokevirtual sakura/core/SusChunkAnalyzer.fn1 (Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;I)I
      // 274: aload 4
      // 276: ifnull 297
      // 279: goto 280
      // 27c: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 27f: athrow
      // 280: bipush 3
      // 281: if_icmpge 296
      // 284: goto 28b
      // 287: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 28a: athrow
      // 28b: bipush 1
      // 28c: goto 293
      // 28f: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 292: athrow
      // 293: goto 4b0
      // 296: bipush 0
      // 297: goto 4b0
      // 29a: iload 6
      // 29c: aload 4
      // 29e: ifnull 2b5
      // 2a1: bipush 2
      // 2a2: if_icmpge 2b4
      // 2a5: goto 2ac
      // 2a8: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2ab: athrow
      // 2ac: bipush 1
      // 2ad: goto 4b0
      // 2b0: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2b3: athrow
      // 2b4: bipush 0
      // 2b5: goto 4b0
      // 2b8: iload 6
      // 2ba: aload 4
      // 2bc: ifnull 2ef
      // 2bf: bipush 3
      // 2c0: if_icmpge 2ee
      // 2c3: goto 2ca
      // 2c6: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2c9: athrow
      // 2ca: aload 0
      // 2cb: aload 5
      // 2cd: invokevirtual sakura/core/SusChunkAnalyzer.fn4 (Lnet/minecraft/class_2338;)Z
      // 2d0: aload 4
      // 2d2: ifnull 2ef
      // 2d5: goto 2dc
      // 2d8: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2db: athrow
      // 2dc: ifeq 2ee
      // 2df: goto 2e6
      // 2e2: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2e5: athrow
      // 2e6: bipush 1
      // 2e7: goto 4b0
      // 2ea: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2ed: athrow
      // 2ee: bipush 0
      // 2ef: goto 4b0
      // 2f2: iload 6
      // 2f4: aload 4
      // 2f6: ifnull 30d
      // 2f9: bipush 3
      // 2fa: if_icmpge 30c
      // 2fd: goto 304
      // 300: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 303: athrow
      // 304: bipush 1
      // 305: goto 4b0
      // 308: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 30b: athrow
      // 30c: bipush 0
      // 30d: goto 4b0
      // 310: iload 6
      // 312: aload 4
      // 314: ifnull 34d
      // 317: aload 2
      // 318: ldc "age"
      // 31a: bipush 7
      // 31c: invokestatic sakura/core/CoreHelper38.fn2 (Lnet/minecraft/class_2680;Ljava/lang/String;I)I
      // 31f: if_icmpge 34c
      // 322: goto 329
      // 325: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 328: athrow
      // 329: aload 0
      // 32a: aload 1
      // 32b: invokevirtual sakura/core/SusChunkAnalyzer.fn4 (Lnet/minecraft/class_2338;)Z
      // 32e: aload 4
      // 330: ifnull 34d
      // 333: goto 33a
      // 336: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 339: athrow
      // 33a: ifeq 34c
      // 33d: goto 344
      // 340: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 343: athrow
      // 344: bipush 1
      // 345: goto 4b0
      // 348: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 34b: athrow
      // 34c: bipush 0
      // 34d: goto 4b0
      // 350: iload 6
      // 352: aload 4
      // 354: ifnull 387
      // 357: bipush 7
      // 359: if_icmpge 386
      // 35c: goto 363
      // 35f: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 362: athrow
      // 363: aload 0
      // 364: aload 1
      // 365: invokevirtual sakura/core/SusChunkAnalyzer.fn4 (Lnet/minecraft/class_2338;)Z
      // 368: aload 4
      // 36a: ifnull 387
      // 36d: goto 374
      // 370: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 373: athrow
      // 374: ifeq 386
      // 377: goto 37e
      // 37a: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 37d: athrow
      // 37e: bipush 1
      // 37f: goto 4b0
      // 382: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 385: athrow
      // 386: bipush 0
      // 387: goto 4b0
      // 38a: aload 0
      // 38b: aload 1
      // 38c: aload 2
      // 38d: invokevirtual sakura/core/SusChunkAnalyzer.fn1 (Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Z
      // 390: goto 4b0
      // 393: aload 0
      // 394: aload 1
      // 395: bipush 0
      // 396: bipush -1
      // 397: bipush 0
      // 398: invokestatic sakura/core/CoreHelper38.fn2 (Lnet/minecraft/class_2338;III)Lnet/minecraft/class_2338;
      // 39b: invokevirtual sakura/core/SusChunkAnalyzer.fn2 (Lnet/minecraft/class_2338;)Z
      // 39e: aload 4
      // 3a0: ifnull 426
      // 3a3: ifeq 425
      // 3a6: goto 3ad
      // 3a9: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3ac: athrow
      // 3ad: aload 2
      // 3ae: ldc_w "north"
      // 3b1: invokestatic sakura/core/CoreHelper38.fn1 (Lnet/minecraft/class_2680;Ljava/lang/String;)Z
      // 3b4: aload 4
      // 3b6: ifnull 422
      // 3b9: goto 3c0
      // 3bc: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3bf: athrow
      // 3c0: ifne 421
      // 3c3: goto 3ca
      // 3c6: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3c9: athrow
      // 3ca: aload 2
      // 3cb: ldc_w "south"
      // 3ce: invokestatic sakura/core/CoreHelper38.fn1 (Lnet/minecraft/class_2680;Ljava/lang/String;)Z
      // 3d1: aload 4
      // 3d3: ifnull 422
      // 3d6: goto 3dd
      // 3d9: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3dc: athrow
      // 3dd: ifne 421
      // 3e0: goto 3e7
      // 3e3: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3e6: athrow
      // 3e7: aload 2
      // 3e8: ldc_w "east"
      // 3eb: invokestatic sakura/core/CoreHelper38.fn1 (Lnet/minecraft/class_2680;Ljava/lang/String;)Z
      // 3ee: aload 4
      // 3f0: ifnull 422
      // 3f3: goto 3fa
      // 3f6: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3f9: athrow
      // 3fa: ifne 421
      // 3fd: goto 404
      // 400: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 403: athrow
      // 404: aload 2
      // 405: ldc_w "west"
      // 408: invokestatic sakura/core/CoreHelper38.fn1 (Lnet/minecraft/class_2680;Ljava/lang/String;)Z
      // 40b: aload 4
      // 40d: ifnull 426
      // 410: goto 417
      // 413: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 416: athrow
      // 417: ifeq 425
      // 41a: goto 421
      // 41d: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 420: athrow
      // 421: bipush 1
      // 422: goto 4b0
      // 425: bipush 0
      // 426: goto 4b0
      // 429: aload 2
      // 42a: ldc_w "distance"
      // 42d: bipush 0
      // 42e: invokestatic sakura/core/CoreHelper38.fn1 (Lnet/minecraft/class_2680;Ljava/lang/String;I)I
      // 431: aload 4
      // 433: ifnull 468
      // 436: bipush 7
      // 438: if_icmpne 467
      // 43b: goto 442
      // 43e: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 441: athrow
      // 442: aload 2
      // 443: ldc_w "persistent"
      // 446: invokestatic sakura/core/CoreHelper38.fn1 (Lnet/minecraft/class_2680;Ljava/lang/String;)Z
      // 449: aload 4
      // 44b: ifnull 468
      // 44e: goto 455
      // 451: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 454: athrow
      // 455: ifne 467
      // 458: goto 45f
      // 45b: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 45e: athrow
      // 45f: bipush 1
      // 460: goto 4b0
      // 463: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 466: athrow
      // 467: bipush 0
      // 468: goto 4b0
      // 46b: aload 0
      // 46c: aload 1
      // 46d: aload 2
      // 46e: invokevirtual sakura/core/SusChunkAnalyzer.fn2 (Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Z
      // 471: goto 4b0
      // 474: aload 2
      // 475: ldc_w "hanging"
      // 478: invokestatic sakura/core/CoreHelper38.fn1 (Lnet/minecraft/class_2680;Ljava/lang/String;)Z
      // 47b: aload 4
      // 47d: ifnull 4ac
      // 480: ifeq 4ab
      // 483: goto 48a
      // 486: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 489: athrow
      // 48a: iload 6
      // 48c: aload 4
      // 48e: ifnull 4ac
      // 491: goto 498
      // 494: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 497: athrow
      // 498: bipush 4
      // 499: if_icmpge 4ab
      // 49c: goto 4a3
      // 49f: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4a2: athrow
      // 4a3: bipush 1
      // 4a4: goto 4b0
      // 4a7: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4aa: athrow
      // 4ab: bipush 0
      // 4ac: goto 4b0
      // 4af: bipush 0
      // 4b0: ireturn
      return false;
   }

   private int fn5(class_2338 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 03: bipush 1
      // 04: istore 3
      // 05: astore 2
      // 06: iload 3
      // 07: bipush 3
      // 08: if_icmpge 50
      // 0b: aload 0
      // 0c: aload 1
      // 0d: bipush 0
      // 0e: iload 3
      // 0f: ineg
      // 10: bipush 0
      // 11: invokestatic sakura/core/CoreHelper38.fn2 (Lnet/minecraft/class_2338;III)Lnet/minecraft/class_2338;
      // 14: invokevirtual sakura/core/SusChunkAnalyzer.fn1 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 17: astore 4
      // 19: aload 4
      // 1b: aload 2
      // 1c: ifnull 2b
      // 1f: ifnull 50
      // 22: goto 29
      // 25: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 28: athrow
      // 29: aload 4
      // 2b: invokestatic sakura/core/CoreHelper38.fn3 (Lnet/minecraft/class_2680;)Ljava/lang/String;
      // 2e: ldc_w "kelp_plant"
      // 31: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 34: ifne 42
      // 37: aload 2
      // 38: ifnonnull 50
      // 3b: goto 42
      // 3e: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 41: athrow
      // 42: iinc 3 1
      // 45: aload 2
      // 46: ifnonnull 06
      // 49: goto 50
      // 4c: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4f: athrow
      // 50: iload 3
      // 51: ireturn
      return 0;
   }

   private boolean fn1(class_2338 param1, class_2680 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 003: astore 3
      // 004: aload 0
      // 005: getfield sakura/core/SusChunkAnalyzer.flag1 Z
      // 008: aload 3
      // 009: ifnull 038
      // 00c: ifeq 024
      // 00f: goto 016
      // 012: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 015: athrow
      // 016: aload 2
      // 017: invokestatic sakura/core/CoreHelper38.fn3 (Lnet/minecraft/class_2680;)Ljava/lang/String;
      // 01a: ldc "_amethyst_bud"
      // 01c: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
      // 01f: ireturn
      // 020: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 023: athrow
      // 024: aload 2
      // 025: aload 3
      // 026: ifnull 0f1
      // 029: invokestatic sakura/core/CoreHelper38.fn3 (Lnet/minecraft/class_2680;)Ljava/lang/String;
      // 02c: ldc "budding_amethyst"
      // 02e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 031: goto 038
      // 034: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 037: athrow
      // 038: ifeq 0f0
      // 03b: invokestatic net/minecraft/class_2350.values ()[Lnet/minecraft/class_2350;
      // 03e: astore 4
      // 040: aload 4
      // 042: arraylength
      // 043: istore 5
      // 045: bipush 0
      // 046: istore 6
      // 048: iload 6
      // 04a: iload 5
      // 04c: if_icmpge 0ee
      // 04f: aload 4
      // 051: iload 6
      // 053: aaload
      // 054: astore 7
      // 056: aload 1
      // 057: aload 7
      // 059: invokevirtual net/minecraft/class_2350.method_10148 ()I
      // 05c: aload 7
      // 05e: invokevirtual net/minecraft/class_2350.method_10164 ()I
      // 061: aload 7
      // 063: invokevirtual net/minecraft/class_2350.method_10165 ()I
      // 066: invokestatic sakura/core/CoreHelper38.fn2 (Lnet/minecraft/class_2338;III)Lnet/minecraft/class_2338;
      // 069: astore 8
      // 06b: aload 0
      // 06c: aload 8
      // 06e: invokevirtual sakura/core/SusChunkAnalyzer.fn1 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 071: astore 9
      // 073: aload 9
      // 075: aload 3
      // 076: ifnull 097
      // 079: ifnonnull 08e
      // 07c: goto 083
      // 07f: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 082: athrow
      // 083: aload 3
      // 084: ifnonnull 0e7
      // 087: goto 08e
      // 08a: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08d: athrow
      // 08e: aload 9
      // 090: goto 097
      // 093: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 096: athrow
      // 097: invokevirtual net/minecraft/class_2680.method_26215 ()Z
      // 09a: aload 3
      // 09b: ifnull 0e6
      // 09e: ifne 0e5
      // 0a1: goto 0a8
      // 0a4: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a7: athrow
      // 0a8: aload 9
      // 0aa: invokestatic sakura/core/CoreHelper38.fn3 (Lnet/minecraft/class_2680;)Ljava/lang/String;
      // 0ad: ldc "water"
      // 0af: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0b2: aload 3
      // 0b3: ifnull 0d7
      // 0b6: goto 0bd
      // 0b9: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0bc: athrow
      // 0bd: ifeq 0e7
      // 0c0: goto 0c7
      // 0c3: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c6: athrow
      // 0c7: aload 9
      // 0c9: ldc_w "level"
      // 0cc: bipush -1
      // 0cd: invokestatic sakura/core/CoreHelper38.fn1 (Lnet/minecraft/class_2680;Ljava/lang/String;I)I
      // 0d0: goto 0d7
      // 0d3: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d6: athrow
      // 0d7: aload 3
      // 0d8: ifnull 0e6
      // 0db: ifne 0e7
      // 0de: goto 0e5
      // 0e1: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e4: athrow
      // 0e5: bipush 1
      // 0e6: ireturn
      // 0e7: iinc 6 1
      // 0ea: aload 3
      // 0eb: ifnonnull 048
      // 0ee: bipush 0
      // 0ef: ireturn
      // 0f0: aload 2
      // 0f1: invokevirtual net/minecraft/class_2680.method_11656 ()Ljava/util/Map;
      // 0f4: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 0f9: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 0fe: astore 4
      // 100: aload 4
      // 102: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 107: ifeq 1c5
      // 10a: aload 4
      // 10c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 111: checkcast java/util/Map$Entry
      // 114: astore 5
      // 116: aload 5
      // 118: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 11d: checkcast net/minecraft/class_2769
      // 120: invokevirtual net/minecraft/class_2769.method_11899 ()Ljava/lang/String;
      // 123: aload 3
      // 124: ifnull 150
      // 127: ldc_w "facing"
      // 12a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 12d: aload 3
      // 12e: ifnull 1c6
      // 131: goto 138
      // 134: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 137: athrow
      // 138: ifeq 1c1
      // 13b: goto 142
      // 13e: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 141: athrow
      // 142: aload 5
      // 144: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 149: goto 150
      // 14c: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 14f: athrow
      // 150: astore 7
      // 152: aload 7
      // 154: aload 3
      // 155: ifnull 16e
      // 158: instanceof net/minecraft/class_2350
      // 15b: ifeq 1c1
      // 15e: goto 165
      // 161: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 164: athrow
      // 165: aload 7
      // 167: goto 16e
      // 16a: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 16d: athrow
      // 16e: checkcast net/minecraft/class_2350
      // 171: astore 6
      // 173: aload 1
      // 174: aload 6
      // 176: invokevirtual net/minecraft/class_2350.method_10148 ()I
      // 179: ineg
      // 17a: aload 6
      // 17c: invokevirtual net/minecraft/class_2350.method_10164 ()I
      // 17f: ineg
      // 180: aload 6
      // 182: invokevirtual net/minecraft/class_2350.method_10165 ()I
      // 185: ineg
      // 186: invokestatic sakura/core/CoreHelper38.fn2 (Lnet/minecraft/class_2338;III)Lnet/minecraft/class_2338;
      // 189: astore 7
      // 18b: aload 0
      // 18c: aload 7
      // 18e: invokevirtual sakura/core/SusChunkAnalyzer.fn1 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 191: astore 8
      // 193: aload 8
      // 195: aload 3
      // 196: ifnull 1a5
      // 199: ifnull 1bf
      // 19c: goto 1a3
      // 19f: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1a2: athrow
      // 1a3: aload 8
      // 1a5: invokestatic sakura/core/CoreHelper38.fn3 (Lnet/minecraft/class_2680;)Ljava/lang/String;
      // 1a8: ldc "budding_amethyst"
      // 1aa: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1ad: aload 3
      // 1ae: ifnull 1bc
      // 1b1: ifeq 1bf
      // 1b4: goto 1bb
      // 1b7: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1ba: athrow
      // 1bb: bipush 1
      // 1bc: goto 1c0
      // 1bf: bipush 0
      // 1c0: ireturn
      // 1c1: aload 3
      // 1c2: ifnonnull 100
      // 1c5: bipush 0
      // 1c6: ireturn
      return false;
   }

   private boolean fn2(class_2338 param1, class_2680 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 003: aload 1
      // 004: bipush 0
      // 005: bipush 1
      // 006: bipush 0
      // 007: invokestatic sakura/core/CoreHelper38.fn2 (Lnet/minecraft/class_2338;III)Lnet/minecraft/class_2338;
      // 00a: astore 4
      // 00c: astore 3
      // 00d: aload 0
      // 00e: aload 4
      // 010: invokevirtual sakura/core/SusChunkAnalyzer.fn1 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 013: astore 5
      // 015: aload 5
      // 017: aload 3
      // 018: ifnull 02d
      // 01b: ifnonnull 02b
      // 01e: goto 025
      // 021: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 024: athrow
      // 025: bipush 0
      // 026: ireturn
      // 027: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 02a: athrow
      // 02b: aload 5
      // 02d: invokevirtual net/minecraft/class_2680.method_26216 ()Z
      // 030: aload 3
      // 031: ifnull 078
      // 034: ifne 077
      // 037: goto 03e
      // 03a: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03d: athrow
      // 03e: aload 0
      // 03f: aload 4
      // 041: invokevirtual sakura/core/SusChunkAnalyzer.fn3 (Lnet/minecraft/class_2338;)Z
      // 044: aload 3
      // 045: ifnull 069
      // 048: goto 04f
      // 04b: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04e: athrow
      // 04f: ifeq 07b
      // 052: goto 059
      // 055: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 058: athrow
      // 059: aload 5
      // 05b: ldc_w "level"
      // 05e: bipush -1
      // 05f: invokestatic sakura/core/CoreHelper38.fn1 (Lnet/minecraft/class_2680;Ljava/lang/String;I)I
      // 062: goto 069
      // 065: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 068: athrow
      // 069: aload 3
      // 06a: ifnull 078
      // 06d: ifne 07b
      // 070: goto 077
      // 073: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 076: athrow
      // 077: bipush 1
      // 078: goto 07c
      // 07b: bipush 0
      // 07c: istore 6
      // 07e: aload 2
      // 07f: invokestatic sakura/core/CoreHelper38.fn3 (Lnet/minecraft/class_2680;)Ljava/lang/String;
      // 082: ldc "dirt"
      // 084: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 087: aload 3
      // 088: ifnull 09e
      // 08b: ifne 09c
      // 08e: goto 095
      // 091: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 094: athrow
      // 095: iload 6
      // 097: ireturn
      // 098: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09b: athrow
      // 09c: iload 6
      // 09e: aload 3
      // 09f: ifnull 1ab
      // 0a2: ifne 1aa
      // 0a5: goto 0ac
      // 0a8: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ab: athrow
      // 0ac: aload 0
      // 0ad: aload 4
      // 0af: invokevirtual sakura/core/SusChunkAnalyzer.fn3 (Lnet/minecraft/class_2338;)Z
      // 0b2: aload 3
      // 0b3: ifnull 1ab
      // 0b6: goto 0bd
      // 0b9: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0bc: athrow
      // 0bd: ifne 1aa
      // 0c0: goto 0c7
      // 0c3: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c6: athrow
      // 0c7: aload 0
      // 0c8: aload 4
      // 0ca: invokevirtual sakura/core/SusChunkAnalyzer.fn4 (Lnet/minecraft/class_2338;)Z
      // 0cd: aload 3
      // 0ce: ifnull 1ab
      // 0d1: goto 0d8
      // 0d4: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d7: athrow
      // 0d8: ifeq 1aa
      // 0db: goto 0e2
      // 0de: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e1: athrow
      // 0e2: bipush -1
      // 0e3: istore 7
      // 0e5: iload 7
      // 0e7: bipush 1
      // 0e8: if_icmpgt 1aa
      // 0eb: bipush -1
      // 0ec: aload 3
      // 0ed: ifnull 1ab
      // 0f0: istore 8
      // 0f2: iload 8
      // 0f4: bipush 1
      // 0f5: if_icmpgt 1a3
      // 0f8: bipush -1
      // 0f9: aload 3
      // 0fa: ifnull 0e7
      // 0fd: istore 9
      // 0ff: iload 9
      // 101: bipush 3
      // 102: if_icmpgt 19c
      // 105: aload 1
      // 106: iload 7
      // 108: iload 9
      // 10a: iload 8
      // 10c: invokestatic sakura/core/CoreHelper38.fn2 (Lnet/minecraft/class_2338;III)Lnet/minecraft/class_2338;
      // 10f: astore 10
      // 111: aload 0
      // 112: aload 10
      // 114: invokevirtual sakura/core/SusChunkAnalyzer.fn1 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 117: astore 11
      // 119: aload 3
      // 11a: ifnull 19f
      // 11d: aload 3
      // 11e: ifnull 198
      // 121: goto 128
      // 124: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 127: athrow
      // 128: aload 11
      // 12a: ifnull 195
      // 12d: goto 134
      // 130: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 133: athrow
      // 134: aload 11
      // 136: invokestatic sakura/core/CoreHelper38.fn3 (Lnet/minecraft/class_2680;)Ljava/lang/String;
      // 139: ldc "grass_block"
      // 13b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 13e: aload 3
      // 13f: ifnull 185
      // 142: goto 149
      // 145: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 148: athrow
      // 149: ifne 172
      // 14c: goto 153
      // 14f: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 152: athrow
      // 153: aload 11
      // 155: invokestatic sakura/core/CoreHelper38.fn3 (Lnet/minecraft/class_2680;)Ljava/lang/String;
      // 158: ldc "mycelium"
      // 15a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 15d: aload 3
      // 15e: ifnull 185
      // 161: goto 168
      // 164: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 167: athrow
      // 168: ifeq 195
      // 16b: goto 172
      // 16e: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 171: athrow
      // 172: aload 0
      // 173: aload 10
      // 175: bipush 0
      // 176: bipush 1
      // 177: bipush 0
      // 178: invokestatic sakura/core/CoreHelper38.fn2 (Lnet/minecraft/class_2338;III)Lnet/minecraft/class_2338;
      // 17b: invokevirtual sakura/core/SusChunkAnalyzer.fn2 (Lnet/minecraft/class_2338;)Z
      // 17e: goto 185
      // 181: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 184: athrow
      // 185: aload 3
      // 186: ifnull 194
      // 189: ifeq 195
      // 18c: goto 193
      // 18f: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 192: athrow
      // 193: bipush 1
      // 194: ireturn
      // 195: iinc 9 1
      // 198: aload 3
      // 199: ifnonnull 0ff
      // 19c: iinc 8 1
      // 19f: aload 3
      // 1a0: ifnonnull 0f2
      // 1a3: iinc 7 1
      // 1a6: aload 3
      // 1a7: ifnonnull 0e5
      // 1aa: bipush 0
      // 1ab: ireturn
      return false;
   }

   public Boolean fn83() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 03: astore 1
      // 04: aload 0
      // 05: getfield sakura/core/SusChunkAnalyzer.mcObj1 Lnet/minecraft/class_638;
      // 08: aload 1
      // 09: ifnull 27
      // 0c: invokevirtual net/minecraft/class_638.method_27983 ()Lnet/minecraft/class_5321;
      // 0f: getstatic net/minecraft/class_1937.field_25179 Lnet/minecraft/class_5321;
      // 12: if_acmpne c8
      // 15: goto 1c
      // 18: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1b: athrow
      // 1c: aload 0
      // 1d: getfield sakura/core/SusChunkAnalyzer.mcObj1 Lnet/minecraft/class_638;
      // 20: goto 27
      // 23: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 26: athrow
      // 27: invokevirtual net/minecraft/class_638.method_8597 ()Lnet/minecraft/class_2874;
      // 2a: invokevirtual net/minecraft/class_2874.comp_5219 ()Z
      // 2d: aload 1
      // 2e: ifnull 4f
      // 31: ifne c8
      // 34: goto 3b
      // 37: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: aload 0
      // 3c: getfield sakura/core/SusChunkAnalyzer.mcObj1 Lnet/minecraft/class_638;
      // 3f: invokevirtual net/minecraft/class_638.method_8532 ()J
      // 42: sipush 24000
      // 45: invokestatic java/lang/Math.floorMod (JI)I
      // 48: goto 4f
      // 4b: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4e: athrow
      // 4f: i2l
      // 50: lstore 2
      // 51: lload 2
      // 52: ldc2_w 12600
      // 55: lcmp
      // 56: aload 1
      // 57: ifnull 70
      // 5a: iflt 82
      // 5d: goto 64
      // 60: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 63: athrow
      // 64: lload 2
      // 65: ldc2_w 23401
      // 68: lcmp
      // 69: goto 70
      // 6c: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6f: athrow
      // 70: aload 1
      // 71: ifnull 7f
      // 74: ifge 82
      // 77: goto 7e
      // 7a: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 7d: athrow
      // 7e: bipush 1
      // 7f: goto 83
      // 82: bipush 0
      // 83: istore 4
      // 85: lload 2
      // 86: iload 4
      // 88: aload 1
      // 89: ifnull 99
      // 8c: ifeq 9c
      // 8f: goto 96
      // 92: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 95: athrow
      // 96: sipush 12600
      // 99: goto 9f
      // 9c: sipush 23401
      // 9f: i2l
      // a0: lsub
      // a1: sipush 24000
      // a4: invokestatic java/lang/Math.floorMod (JI)I
      // a7: i2l
      // a8: lstore 5
      // aa: lload 5
      // ac: ldc2_w 4000
      // af: lcmp
      // b0: aload 1
      // b1: ifnull c0
      // b4: iflt c6
      // b7: goto be
      // ba: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // bd: athrow
      // be: iload 4
      // c0: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // c3: goto c7
      // c6: aconst_null
      // c7: areturn
      // c8: aconst_null
      // c9: areturn
      return null;
   }

   public boolean fn1(class_2338 param1, boolean param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: bipush 0
      // 002: bipush -1
      // 003: bipush 0
      // 004: invokestatic sakura/core/CoreHelper38.fn2 (Lnet/minecraft/class_2338;III)Lnet/minecraft/class_2338;
      // 007: astore 5
      // 009: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 00c: aload 0
      // 00d: aload 5
      // 00f: invokevirtual sakura/core/SusChunkAnalyzer.fn1 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 012: astore 6
      // 014: astore 4
      // 016: aload 6
      // 018: aload 4
      // 01a: ifnull 03a
      // 01d: ifnonnull 02d
      // 020: goto 027
      // 023: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 026: athrow
      // 027: bipush 0
      // 028: ireturn
      // 029: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 02c: athrow
      // 02d: aload 0
      // 02e: getfield sakura/core/SusChunkAnalyzer.mcObj1 Lnet/minecraft/class_638;
      // 031: aload 1
      // 032: invokevirtual net/minecraft/class_638.method_23753 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_6880;
      // 035: invokeinterface net/minecraft/class_6880.comp_349 ()Ljava/lang/Object; 1
      // 03a: checkcast net/minecraft/class_1959
      // 03d: astore 7
      // 03f: aload 0
      // 040: getfield sakura/core/SusChunkAnalyzer.mcObj1 Lnet/minecraft/class_638;
      // 043: invokevirtual net/minecraft/class_638.method_8615 ()I
      // 046: istore 8
      // 048: iload 2
      // 049: aload 4
      // 04b: ifnull 064
      // 04e: ifeq 0da
      // 051: goto 058
      // 054: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 057: athrow
      // 058: aload 0
      // 059: aload 1
      // 05a: invokevirtual sakura/core/SusChunkAnalyzer.fn2 (Lnet/minecraft/class_2338;)Z
      // 05d: goto 064
      // 060: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 063: athrow
      // 064: aload 4
      // 066: ifnull 07f
      // 069: ifeq 0da
      // 06c: goto 073
      // 06f: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 072: athrow
      // 073: aload 6
      // 075: invokevirtual net/minecraft/class_2680.method_26216 ()Z
      // 078: goto 07f
      // 07b: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 07e: athrow
      // 07f: aload 4
      // 081: ifnull 099
      // 084: ifeq 0da
      // 087: goto 08e
      // 08a: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08d: athrow
      // 08e: aload 0
      // 08f: getfield sakura/core/SusChunkAnalyzer.flag1 Z
      // 092: goto 099
      // 095: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 098: athrow
      // 099: aload 4
      // 09b: ifnull 0ba
      // 09e: ifeq 0bd
      // 0a1: goto 0a8
      // 0a4: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a7: athrow
      // 0a8: aload 6
      // 0aa: invokestatic sakura/core/CoreHelper38.fn3 (Lnet/minecraft/class_2680;)Ljava/lang/String;
      // 0ad: ldc_w "powder_snow"
      // 0b0: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0b3: goto 0ba
      // 0b6: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b9: athrow
      // 0ba: ifne 0da
      // 0bd: aload 7
      // 0bf: aload 1
      // 0c0: iload 8
      // 0c2: invokevirtual net/minecraft/class_1959.method_48162 (Lnet/minecraft/class_2338;I)Lnet/minecraft/class_1959$class_1963;
      // 0c5: getstatic net/minecraft/class_1959$class_1963.field_9383 Lnet/minecraft/class_1959$class_1963;
      // 0c8: if_acmpne 0da
      // 0cb: goto 0d2
      // 0ce: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d1: athrow
      // 0d2: bipush 1
      // 0d3: goto 0db
      // 0d6: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d9: athrow
      // 0da: bipush 0
      // 0db: istore 9
      // 0dd: iload 3
      // 0de: aload 4
      // 0e0: ifnull 0fa
      // 0e3: ifeq 14b
      // 0e6: goto 0ed
      // 0e9: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ec: athrow
      // 0ed: aload 0
      // 0ee: aload 5
      // 0f0: invokevirtual sakura/core/SusChunkAnalyzer.fn3 (Lnet/minecraft/class_2338;)Z
      // 0f3: goto 0fa
      // 0f6: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f9: athrow
      // 0fa: aload 4
      // 0fc: ifnull 119
      // 0ff: ifeq 14b
      // 102: goto 109
      // 105: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 108: athrow
      // 109: aload 6
      // 10b: ldc_w "level"
      // 10e: bipush -1
      // 10f: invokestatic sakura/core/CoreHelper38.fn1 (Lnet/minecraft/class_2680;Ljava/lang/String;I)I
      // 112: goto 119
      // 115: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 118: athrow
      // 119: aload 4
      // 11b: ifnull 138
      // 11e: ifne 14b
      // 121: goto 128
      // 124: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 127: athrow
      // 128: aload 7
      // 12a: aload 5
      // 12c: iload 8
      // 12e: invokevirtual net/minecraft/class_1959.method_39927 (Lnet/minecraft/class_2338;I)Z
      // 131: goto 138
      // 134: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 137: athrow
      // 138: aload 4
      // 13a: ifnull 148
      // 13d: ifne 14b
      // 140: goto 147
      // 143: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 146: athrow
      // 147: bipush 1
      // 148: goto 14c
      // 14b: bipush 0
      // 14c: istore 10
      // 14e: iload 10
      // 150: aload 4
      // 152: ifnull 21b
      // 155: ifeq 219
      // 158: goto 15f
      // 15b: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 15e: athrow
      // 15f: bipush 0
      // 160: istore 11
      // 162: bipush 4
      // 163: anewarray 410
      // 166: dup
      // 167: bipush 0
      // 168: bipush 2
      // 169: newarray 10
      // 16b: dup
      // 16c: bipush 0
      // 16d: bipush 1
      // 16e: iastore
      // 16f: dup
      // 170: bipush 1
      // 171: bipush 0
      // 172: iastore
      // 173: aastore
      // 174: dup
      // 175: bipush 1
      // 176: bipush 2
      // 177: newarray 10
      // 179: dup
      // 17a: bipush 0
      // 17b: bipush -1
      // 17c: iastore
      // 17d: dup
      // 17e: bipush 1
      // 17f: bipush 0
      // 180: iastore
      // 181: aastore
      // 182: dup
      // 183: bipush 2
      // 184: bipush 2
      // 185: newarray 10
      // 187: dup
      // 188: bipush 0
      // 189: bipush 0
      // 18a: iastore
      // 18b: dup
      // 18c: bipush 1
      // 18d: bipush 1
      // 18e: iastore
      // 18f: aastore
      // 190: dup
      // 191: bipush 3
      // 192: bipush 2
      // 193: newarray 10
      // 195: dup
      // 196: bipush 0
      // 197: bipush 0
      // 198: iastore
      // 199: dup
      // 19a: bipush 1
      // 19b: bipush -1
      // 19c: iastore
      // 19d: aastore
      // 19e: astore 12
      // 1a0: aload 12
      // 1a2: arraylength
      // 1a3: istore 13
      // 1a5: bipush 0
      // 1a6: istore 14
      // 1a8: iload 14
      // 1aa: iload 13
      // 1ac: if_icmpge 215
      // 1af: aload 12
      // 1b1: iload 14
      // 1b3: aaload
      // 1b4: astore 15
      // 1b6: aload 5
      // 1b8: aload 15
      // 1ba: bipush 0
      // 1bb: iaload
      // 1bc: bipush 0
      // 1bd: aload 15
      // 1bf: bipush 1
      // 1c0: iaload
      // 1c1: invokestatic sakura/core/CoreHelper38.fn2 (Lnet/minecraft/class_2338;III)Lnet/minecraft/class_2338;
      // 1c4: astore 16
      // 1c6: aload 0
      // 1c7: aload 16
      // 1c9: invokevirtual sakura/core/SusChunkAnalyzer.fn1 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 1cc: astore 17
      // 1ce: aload 4
      // 1d0: ifnull 219
      // 1d3: aload 17
      // 1d5: aload 4
      // 1d7: ifnull 1f3
      // 1da: goto 1e1
      // 1dd: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1e0: athrow
      // 1e1: ifnonnull 1f1
      // 1e4: goto 1eb
      // 1e7: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1ea: athrow
      // 1eb: bipush 0
      // 1ec: ireturn
      // 1ed: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1f0: athrow
      // 1f1: aload 17
      // 1f3: invokestatic sakura/core/CoreHelper38.fn3 (Lnet/minecraft/class_2680;)Ljava/lang/String;
      // 1f6: ldc "water"
      // 1f8: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1fb: aload 4
      // 1fd: ifnull 20b
      // 200: ifne 20d
      // 203: goto 20a
      // 206: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 209: athrow
      // 20a: bipush 1
      // 20b: istore 11
      // 20d: iinc 14 1
      // 210: aload 4
      // 212: ifnonnull 1a8
      // 215: iload 11
      // 217: istore 10
      // 219: iload 9
      // 21b: aload 4
      // 21d: ifnull 24e
      // 220: ifne 242
      // 223: goto 22a
      // 226: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 229: athrow
      // 22a: iload 10
      // 22c: aload 4
      // 22e: ifnull 24e
      // 231: goto 238
      // 234: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 237: athrow
      // 238: ifeq 261
      // 23b: goto 242
      // 23e: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 241: athrow
      // 242: aload 0
      // 243: aload 1
      // 244: invokevirtual sakura/core/SusChunkAnalyzer.fn6 (Lnet/minecraft/class_2338;)Z
      // 247: goto 24e
      // 24a: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 24d: athrow
      // 24e: aload 4
      // 250: ifnull 25e
      // 253: ifeq 261
      // 256: goto 25d
      // 259: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 25c: athrow
      // 25d: bipush 1
      // 25e: goto 262
      // 261: bipush 0
      // 262: ireturn
      return false;
   }

   private boolean fn6(class_2338 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 03: bipush -5
      // 05: istore 3
      // 06: astore 2
      // 07: iload 3
      // 08: bipush 5
      // 09: if_icmpgt a8
      // 0c: bipush -5
      // 0e: aload 2
      // 0f: ifnull a9
      // 12: istore 4
      // 14: iload 4
      // 16: bipush 5
      // 17: if_icmpgt a1
      // 1a: bipush -5
      // 1c: aload 2
      // 1d: ifnull 08
      // 20: istore 5
      // 22: iload 5
      // 24: bipush 5
      // 25: if_icmpgt 9a
      // 28: iload 3
      // 29: invokestatic java/lang/Math.abs (I)I
      // 2c: iload 4
      // 2e: invokestatic java/lang/Math.abs (I)I
      // 31: iadd
      // 32: iload 5
      // 34: invokestatic java/lang/Math.abs (I)I
      // 37: iadd
      // 38: istore 6
      // 3a: aload 2
      // 3b: ifnull 96
      // 3e: iload 6
      // 40: bipush 5
      // 41: aload 2
      // 42: ifnull 17
      // 45: goto 4c
      // 48: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4b: athrow
      // 4c: if_icmpgt 93
      // 4f: aload 1
      // 50: iload 3
      // 51: iload 4
      // 53: iload 5
      // 55: invokestatic sakura/core/CoreHelper38.fn2 (Lnet/minecraft/class_2338;III)Lnet/minecraft/class_2338;
      // 58: astore 7
      // 5a: aload 0
      // 5b: aload 7
      // 5d: invokevirtual sakura/core/SusChunkAnalyzer.fn1 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 60: astore 8
      // 62: aload 8
      // 64: aload 2
      // 65: ifnull 74
      // 68: ifnull 8a
      // 6b: goto 72
      // 6e: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 71: athrow
      // 72: aload 8
      // 74: invokevirtual net/minecraft/class_2680.method_26213 ()I
      // 77: iload 6
      // 79: isub
      // 7a: aload 2
      // 7b: ifnull 92
      // 7e: bipush 10
      // 80: if_icmplt 93
      // 83: goto 8a
      // 86: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 89: athrow
      // 8a: bipush 0
      // 8b: goto 92
      // 8e: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 91: athrow
      // 92: ireturn
      // 93: iinc 5 1
      // 96: aload 2
      // 97: ifnonnull 22
      // 9a: iinc 4 1
      // 9d: aload 2
      // 9e: ifnonnull 14
      // a1: iinc 3 1
      // a4: aload 2
      // a5: ifnonnull 07
      // a8: bipush 1
      // a9: ireturn
      return false;
   }

   private boolean fn7(class_2338 var1) {
      class_2680 var6 = null;
      Module[] var10000 = Category.fn120();
      class_2680 var3 = this.fn1(var1);
      Module[] var2 = var10000;

      label33: {
         try {
            var6 = var3;
            if (var2 == null) {
               break label33;
            }

            if (var3 == null) {
               return false;
            }
         } catch (MatchException var5) {
            throw fn1(var5);
         }

         var6 = var3;
      }

      try {
         boolean var7 = var6.method_26220(this.mcObj1, var1).method_1110();
         if (var2 == null) {
            return var7;
         }

         if (var7) {
            return true;
         }
      } catch (MatchException var4) {
         throw fn1(var4);
      }

      return false;
   }

   private boolean fn1(class_2338 param1, int param2, int param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 003: bipush 0
      // 004: istore 6
      // 006: astore 5
      // 008: iload 6
      // 00a: iload 4
      // 00c: if_icmpge 0cc
      // 00f: aload 1
      // 010: iload 2
      // 011: iload 6
      // 013: imul
      // 014: bipush 0
      // 015: iload 3
      // 016: iload 6
      // 018: imul
      // 019: invokestatic sakura/core/CoreHelper38.fn2 (Lnet/minecraft/class_2338;III)Lnet/minecraft/class_2338;
      // 01c: astore 7
      // 01e: aload 0
      // 01f: aload 7
      // 021: invokevirtual sakura/core/SusChunkAnalyzer.fn7 (Lnet/minecraft/class_2338;)Z
      // 024: aload 5
      // 026: ifnull 0cd
      // 029: aload 5
      // 02b: ifnull 046
      // 02e: goto 035
      // 031: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 034: athrow
      // 035: ifne 045
      // 038: goto 03f
      // 03b: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03e: athrow
      // 03f: bipush 0
      // 040: ireturn
      // 041: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 044: athrow
      // 045: bipush 2
      // 046: newarray 10
      // 048: dup
      // 049: bipush 0
      // 04a: bipush -1
      // 04b: iastore
      // 04c: dup
      // 04d: bipush 1
      // 04e: bipush 1
      // 04f: iastore
      // 050: astore 8
      // 052: aload 8
      // 054: arraylength
      // 055: istore 9
      // 057: bipush 0
      // 058: istore 10
      // 05a: iload 10
      // 05c: iload 9
      // 05e: if_icmpge 0c4
      // 061: aload 8
      // 063: iload 10
      // 065: iaload
      // 066: istore 11
      // 068: aload 7
      // 06a: iload 3
      // 06b: iload 11
      // 06d: imul
      // 06e: bipush 0
      // 06f: iload 2
      // 070: iload 11
      // 072: imul
      // 073: invokestatic sakura/core/CoreHelper38.fn2 (Lnet/minecraft/class_2338;III)Lnet/minecraft/class_2338;
      // 076: astore 12
      // 078: aload 0
      // 079: aload 12
      // 07b: invokevirtual sakura/core/SusChunkAnalyzer.fn1 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 07e: astore 13
      // 080: aload 5
      // 082: ifnull 0c7
      // 085: aload 13
      // 087: aload 5
      // 089: ifnull 09f
      // 08c: goto 093
      // 08f: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 092: athrow
      // 093: ifnull 0ba
      // 096: goto 09d
      // 099: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09c: athrow
      // 09d: aload 13
      // 09f: aload 0
      // 0a0: getfield sakura/core/SusChunkAnalyzer.mcObj1 Lnet/minecraft/class_638;
      // 0a3: aload 7
      // 0a5: invokevirtual net/minecraft/class_2680.method_26220 (Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Lnet/minecraft/class_265;
      // 0a8: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 0ab: aload 5
      // 0ad: ifnull 0bb
      // 0b0: ifeq 0bc
      // 0b3: goto 0ba
      // 0b6: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b9: athrow
      // 0ba: bipush 0
      // 0bb: ireturn
      // 0bc: iinc 10 1
      // 0bf: aload 5
      // 0c1: ifnonnull 05a
      // 0c4: iinc 6 1
      // 0c7: aload 5
      // 0c9: ifnonnull 008
      // 0cc: bipush 2
      // 0cd: newarray 10
      // 0cf: dup
      // 0d0: bipush 0
      // 0d1: bipush -1
      // 0d2: iastore
      // 0d3: dup
      // 0d4: bipush 1
      // 0d5: iload 4
      // 0d7: iastore
      // 0d8: astore 6
      // 0da: aload 6
      // 0dc: arraylength
      // 0dd: istore 7
      // 0df: bipush 0
      // 0e0: istore 8
      // 0e2: iload 8
      // 0e4: iload 7
      // 0e6: if_icmpge 144
      // 0e9: aload 6
      // 0eb: iload 8
      // 0ed: iaload
      // 0ee: aload 5
      // 0f0: ifnull 145
      // 0f3: istore 9
      // 0f5: aload 1
      // 0f6: iload 2
      // 0f7: iload 9
      // 0f9: imul
      // 0fa: bipush 0
      // 0fb: iload 3
      // 0fc: iload 9
      // 0fe: imul
      // 0ff: invokestatic sakura/core/CoreHelper38.fn2 (Lnet/minecraft/class_2338;III)Lnet/minecraft/class_2338;
      // 102: astore 10
      // 104: aload 0
      // 105: aload 10
      // 107: invokevirtual sakura/core/SusChunkAnalyzer.fn1 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 10a: astore 11
      // 10c: aload 11
      // 10e: aload 5
      // 110: ifnull 11f
      // 113: ifnull 13a
      // 116: goto 11d
      // 119: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 11c: athrow
      // 11d: aload 11
      // 11f: aload 0
      // 120: getfield sakura/core/SusChunkAnalyzer.mcObj1 Lnet/minecraft/class_638;
      // 123: aload 10
      // 125: invokevirtual net/minecraft/class_2680.method_26220 (Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Lnet/minecraft/class_265;
      // 128: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 12b: aload 5
      // 12d: ifnull 13b
      // 130: ifeq 13c
      // 133: goto 13a
      // 136: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 139: athrow
      // 13a: bipush 0
      // 13b: ireturn
      // 13c: iinc 8 1
      // 13f: aload 5
      // 141: ifnonnull 0e2
      // 144: bipush 1
      // 145: ireturn
      return false;
   }

   public boolean fn8(class_2338 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 003: astore 2
      // 004: aload 0
      // 005: aload 1
      // 006: invokevirtual sakura/core/SusChunkAnalyzer.fn7 (Lnet/minecraft/class_2338;)Z
      // 009: aload 2
      // 00a: ifnull 018
      // 00d: ifeq 019
      // 010: goto 017
      // 013: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 016: athrow
      // 017: bipush 0
      // 018: ireturn
      // 019: aload 1
      // 01a: bipush 0
      // 01b: bipush 1
      // 01c: bipush 0
      // 01d: invokestatic sakura/core/CoreHelper38.fn2 (Lnet/minecraft/class_2338;III)Lnet/minecraft/class_2338;
      // 020: astore 3
      // 021: aload 1
      // 022: bipush 0
      // 023: bipush 2
      // 024: bipush 0
      // 025: invokestatic sakura/core/CoreHelper38.fn2 (Lnet/minecraft/class_2338;III)Lnet/minecraft/class_2338;
      // 028: astore 4
      // 02a: aload 0
      // 02b: aload 3
      // 02c: invokevirtual sakura/core/SusChunkAnalyzer.fn7 (Lnet/minecraft/class_2338;)Z
      // 02f: aload 2
      // 030: ifnull 059
      // 033: ifeq 058
      // 036: goto 03d
      // 039: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03c: athrow
      // 03d: aload 0
      // 03e: aload 4
      // 040: invokevirtual sakura/core/SusChunkAnalyzer.fn7 (Lnet/minecraft/class_2338;)Z
      // 043: aload 2
      // 044: ifnull 05b
      // 047: goto 04e
      // 04a: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04d: athrow
      // 04e: ifne 05a
      // 051: goto 058
      // 054: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 057: athrow
      // 058: bipush 0
      // 059: ireturn
      // 05a: bipush 3
      // 05b: anewarray 410
      // 05e: dup
      // 05f: bipush 0
      // 060: bipush 3
      // 061: newarray 10
      // 063: dup
      // 064: bipush 0
      // 065: bipush 1
      // 066: iastore
      // 067: dup
      // 068: bipush 1
      // 069: bipush 0
      // 06a: iastore
      // 06b: dup
      // 06c: bipush 2
      // 06d: bipush 1
      // 06e: iastore
      // 06f: aastore
      // 070: dup
      // 071: bipush 1
      // 072: bipush 3
      // 073: newarray 10
      // 075: dup
      // 076: bipush 0
      // 077: bipush 1
      // 078: iastore
      // 079: dup
      // 07a: bipush 1
      // 07b: bipush 0
      // 07c: iastore
      // 07d: dup
      // 07e: bipush 2
      // 07f: bipush 3
      // 080: iastore
      // 081: aastore
      // 082: dup
      // 083: bipush 2
      // 084: bipush 3
      // 085: newarray 10
      // 087: dup
      // 088: bipush 0
      // 089: bipush 0
      // 08a: iastore
      // 08b: dup
      // 08c: bipush 1
      // 08d: bipush 1
      // 08e: iastore
      // 08f: dup
      // 090: bipush 2
      // 091: bipush 3
      // 092: iastore
      // 093: aastore
      // 094: astore 5
      // 096: aload 5
      // 098: arraylength
      // 099: istore 6
      // 09b: bipush 0
      // 09c: istore 7
      // 09e: iload 7
      // 0a0: iload 6
      // 0a2: if_icmpge 16e
      // 0a5: aload 5
      // 0a7: iload 7
      // 0a9: aaload
      // 0aa: astore 8
      // 0ac: aload 8
      // 0ae: bipush 0
      // 0af: iaload
      // 0b0: istore 9
      // 0b2: aload 8
      // 0b4: bipush 1
      // 0b5: iaload
      // 0b6: istore 10
      // 0b8: aload 8
      // 0ba: bipush 2
      // 0bb: iaload
      // 0bc: istore 11
      // 0be: aload 2
      // 0bf: ifnull 16a
      // 0c2: aload 0
      // 0c3: aload 3
      // 0c4: iload 9
      // 0c6: iload 10
      // 0c8: iload 11
      // 0ca: invokevirtual sakura/core/SusChunkAnalyzer.fn1 (Lnet/minecraft/class_2338;III)Z
      // 0cd: aload 2
      // 0ce: ifnull 16f
      // 0d1: goto 0d8
      // 0d4: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d7: athrow
      // 0d8: ifeq 167
      // 0db: goto 0e2
      // 0de: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e1: athrow
      // 0e2: aload 0
      // 0e3: aload 4
      // 0e5: iload 9
      // 0e7: iload 10
      // 0e9: iload 11
      // 0eb: invokevirtual sakura/core/SusChunkAnalyzer.fn1 (Lnet/minecraft/class_2338;III)Z
      // 0ee: aload 2
      // 0ef: ifnull 104
      // 0f2: goto 0f9
      // 0f5: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f8: athrow
      // 0f9: ifeq 167
      // 0fc: goto 103
      // 0ff: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 102: athrow
      // 103: bipush 3
      // 104: istore 12
      // 106: iload 12
      // 108: aload 0
      // 109: getfield sakura/core/SusChunkAnalyzer.mcObj1 Lnet/minecraft/class_638;
      // 10c: invokevirtual net/minecraft/class_638.method_31605 ()I
      // 10f: if_icmpge 14b
      // 112: aload 0
      // 113: aload 1
      // 114: bipush 0
      // 115: iload 12
      // 117: bipush 0
      // 118: invokestatic sakura/core/CoreHelper38.fn2 (Lnet/minecraft/class_2338;III)Lnet/minecraft/class_2338;
      // 11b: iload 9
      // 11d: iload 10
      // 11f: iload 11
      // 121: invokevirtual sakura/core/SusChunkAnalyzer.fn1 (Lnet/minecraft/class_2338;III)Z
      // 124: aload 2
      // 125: ifnull 157
      // 128: aload 2
      // 129: ifnull 157
      // 12c: goto 133
      // 12f: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 132: athrow
      // 133: ifeq 14b
      // 136: goto 13d
      // 139: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 13c: athrow
      // 13d: iinc 12 1
      // 140: aload 2
      // 141: ifnonnull 106
      // 144: goto 14b
      // 147: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 14a: athrow
      // 14b: aload 0
      // 14c: aload 1
      // 14d: bipush 0
      // 14e: iload 12
      // 150: bipush 0
      // 151: invokestatic sakura/core/CoreHelper38.fn2 (Lnet/minecraft/class_2338;III)Lnet/minecraft/class_2338;
      // 154: invokevirtual sakura/core/SusChunkAnalyzer.fn7 (Lnet/minecraft/class_2338;)Z
      // 157: aload 2
      // 158: ifnull 166
      // 15b: ifeq 167
      // 15e: goto 165
      // 161: invokestatic sakura/core/SusChunkAnalyzer.fn1 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 164: athrow
      // 165: bipush 1
      // 166: ireturn
      // 167: iinc 7 1
      // 16a: aload 2
      // 16b: ifnonnull 09e
      // 16e: bipush 0
      // 16f: ireturn
      return false;
   }

   private static MatchException fn1(MatchException var0) {
      return var0;
   }
}
