package sakura.module;
import net.minecraft.class_310;

import java.util.List;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_2828.class_2829;
import sakura.core.Category;
import sakura.core.CoreHelper80;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;

public final class TPAura extends Module {
   private static final double doubleVal1 = 8.0;
   public static class_243 mcObj1;
   public final NumberSetting field1 = this.fn1(new NumberSetting("Range", 20.0, 4.0, 50.0, 0.5));
   public final NumberSetting field2 = this.fn1(new NumberSetting("Max Height", 6.0, 1.0, 30.0, 0.5));
   public final NumberSetting field3 = this.fn1(new NumberSetting("Max Climb", 12.0, 2.0, 40.0, 1.0));
   public final NumberSetting field4 = this.fn1(new NumberSetting("Distance", 1.8, 0.8, 3.0, 0.1));
   public final NumberSetting field5 = this.fn1(new NumberSetting("CPS", 10.0, 1.0, 20.0, 1.0));
   public final NumberSetting field6 = this.fn1(new NumberSetting("Attack Charge", 0.95, 0.2, 1.0, 0.05));
   public final EventHelper2 field7 = this.fn1(new EventHelper2("Over Walls", true));
   public final EventHelper2 field8 = this.fn1(new EventHelper2("Through Walls", true));
   public final EventHelper2 field9 = this.fn1(new EventHelper2("Players", true));
   public final EventHelper2 field10 = this.fn1(new EventHelper2("Mobs", false));
   public final EventHelper2 field11 = this.fn1(new EventHelper2("Weapons Only", true));
   public final EventHelper2 field12 = this.fn1(new EventHelper2("Hold Attack", false));
   public final EventHelper2 field13 = this.fn1(new EventHelper2("1.8 Hits", false));
   public final EventHelper3 field14 = this.fn1(new EventHelper3("Position", "Around", "Front", "Behind", "Around"));
   private final CoreHelper80 field15 = this.fn1(new CoreHelper80());
   private Object field16;
   private int intVal1;
   private int intVal2;
   private String str1 = "Ready";
   public long longVal1;
   public static TPAura field17;
   public boolean flag1;
   public boolean flag2;
   private static final double doubleVal2 = 5.0;

   public TPAura() {
      super("TP Aura", "Approach a target, attack and return.", Category.field6, SubCategory.field19);
      this.field3.fn1(this.field7::fn705);
      this.field5.fn1(this.field13::fn705);
      this.field6.fn1(() -> {
         Module[] var1 = Category.fn120();

         try {
            boolean var10000 = this.field13.fn705();
            if (var1 == null) {
               return var10000;
            }

            if (!var10000) {
               return true;
            }
         } catch (MatchException var2) {
            throw fn2(var2);
         }

         return false;
      });
      field17 = this;
   }

   @Override
   public void fn73() {
      this.field16 = class_310.method_1551().field_1687;
      this.intVal1 = 0;
      this.str1 = "Ready";
   }

   @Override
   public void fn76() {
      this.field16 = null;
      mcObj1 = null;
   }

   private boolean fn140() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 003: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 006: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 009: astore 2
      // 00a: astore 1
      // 00b: aload 2
      // 00c: invokevirtual net/minecraft/class_746.method_6115 ()Z
      // 00f: aload 1
      // 010: ifnull 069
      // 013: ifne 068
      // 016: goto 01d
      // 019: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 01c: athrow
      // 01d: aload 2
      // 01e: invokevirtual net/minecraft/class_746.method_5765 ()Z
      // 021: aload 1
      // 022: ifnull 069
      // 025: goto 02c
      // 028: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 02b: athrow
      // 02c: ifne 068
      // 02f: goto 036
      // 032: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 035: athrow
      // 036: aload 2
      // 037: invokevirtual net/minecraft/class_746.method_7325 ()Z
      // 03a: aload 1
      // 03b: ifnull 069
      // 03e: goto 045
      // 041: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 044: athrow
      // 045: ifne 068
      // 048: goto 04f
      // 04b: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04e: athrow
      // 04f: aload 2
      // 050: invokevirtual net/minecraft/class_746.method_29504 ()Z
      // 053: aload 1
      // 054: ifnull 077
      // 057: goto 05e
      // 05a: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 05d: athrow
      // 05e: ifeq 06a
      // 061: goto 068
      // 064: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 067: athrow
      // 068: bipush 0
      // 069: ireturn
      // 06a: aload 0
      // 06b: getfield sakura/module/TPAura.field12 Lsakura/event/EventHelper2;
      // 06e: invokevirtual sakura/event/EventHelper2.fn724 ()Ljava/lang/Object;
      // 071: checkcast java/lang/Boolean
      // 074: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 077: aload 1
      // 078: ifnull 0b9
      // 07b: ifeq 0ac
      // 07e: goto 085
      // 081: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 084: athrow
      // 085: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 088: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 08b: getfield net/minecraft/class_315.field_1886 Lnet/minecraft/class_304;
      // 08e: invokevirtual net/minecraft/class_304.method_1434 ()Z
      // 091: aload 1
      // 092: ifnull 0b9
      // 095: goto 09c
      // 098: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09b: athrow
      // 09c: ifne 0ac
      // 09f: goto 0a6
      // 0a2: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a5: athrow
      // 0a6: bipush 0
      // 0a7: ireturn
      // 0a8: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ab: athrow
      // 0ac: aload 0
      // 0ad: getfield sakura/module/TPAura.field11 Lsakura/event/EventHelper2;
      // 0b0: invokevirtual sakura/event/EventHelper2.fn724 ()Ljava/lang/Object;
      // 0b3: checkcast java/lang/Boolean
      // 0b6: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0b9: aload 1
      // 0ba: ifnull 0c8
      // 0bd: ifne 0c9
      // 0c0: goto 0c7
      // 0c3: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c6: athrow
      // 0c7: bipush 1
      // 0c8: ireturn
      // 0c9: aload 2
      // 0ca: invokevirtual net/minecraft/class_746.method_6047 ()Lnet/minecraft/class_1799;
      // 0cd: astore 3
      // 0ce: aload 3
      // 0cf: getstatic net/minecraft/class_3489.field_42611 Lnet/minecraft/class_6862;
      // 0d2: invokevirtual net/minecraft/class_1799.method_31573 (Lnet/minecraft/class_6862;)Z
      // 0d5: aload 1
      // 0d6: ifnull 11c
      // 0d9: ifne 11b
      // 0dc: goto 0e3
      // 0df: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e2: athrow
      // 0e3: aload 3
      // 0e4: getstatic net/minecraft/class_3489.field_42612 Lnet/minecraft/class_6862;
      // 0e7: invokevirtual net/minecraft/class_1799.method_31573 (Lnet/minecraft/class_6862;)Z
      // 0ea: aload 1
      // 0eb: ifnull 11c
      // 0ee: goto 0f5
      // 0f1: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f4: athrow
      // 0f5: ifne 11b
      // 0f8: goto 0ff
      // 0fb: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0fe: athrow
      // 0ff: aload 3
      // 100: getstatic net/minecraft/class_1802.field_49814 Lnet/minecraft/class_1792;
      // 103: invokevirtual net/minecraft/class_1799.method_31574 (Lnet/minecraft/class_1792;)Z
      // 106: aload 1
      // 107: ifnull 11c
      // 10a: goto 111
      // 10d: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 110: athrow
      // 111: ifeq 11f
      // 114: goto 11b
      // 117: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 11a: athrow
      // 11b: bipush 1
      // 11c: goto 120
      // 11f: bipush 0
      // 120: ireturn
      return false;
   }

   private boolean fn2(class_1309 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 003: astore 2
      // 004: aload 1
      // 005: aload 2
      // 006: ifnull 021
      // 009: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 00c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 00f: if_acmpeq 096
      // 012: goto 019
      // 015: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 018: athrow
      // 019: aload 1
      // 01a: goto 021
      // 01d: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 020: athrow
      // 021: invokevirtual net/minecraft/class_1309.method_5805 ()Z
      // 024: aload 2
      // 025: ifnull 097
      // 028: ifeq 096
      // 02b: goto 032
      // 02e: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 031: athrow
      // 032: aload 1
      // 033: invokevirtual net/minecraft/class_1309.method_31481 ()Z
      // 036: aload 2
      // 037: ifnull 097
      // 03a: goto 041
      // 03d: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 040: athrow
      // 041: ifne 096
      // 044: goto 04b
      // 047: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04a: athrow
      // 04b: aload 1
      // 04c: invokevirtual net/minecraft/class_1309.method_7325 ()Z
      // 04f: aload 2
      // 050: ifnull 097
      // 053: goto 05a
      // 056: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 059: athrow
      // 05a: ifne 096
      // 05d: goto 064
      // 060: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 063: athrow
      // 064: aload 1
      // 065: invokevirtual net/minecraft/class_1309.method_5655 ()Z
      // 068: aload 2
      // 069: ifnull 097
      // 06c: goto 073
      // 06f: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 072: athrow
      // 073: ifne 096
      // 076: goto 07d
      // 079: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 07c: athrow
      // 07d: aload 1
      // 07e: invokevirtual net/minecraft/class_1309.method_5767 ()Z
      // 081: aload 2
      // 082: ifnull 09c
      // 085: goto 08c
      // 088: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08b: athrow
      // 08c: ifeq 098
      // 08f: goto 096
      // 092: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 095: athrow
      // 096: bipush 0
      // 097: ireturn
      // 098: aload 1
      // 099: instanceof net/minecraft/class_1657
      // 09c: aload 2
      // 09d: ifnull 0c7
      // 0a0: ifeq 0b3
      // 0a3: goto 0aa
      // 0a6: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a9: athrow
      // 0aa: aload 1
      // 0ab: checkcast net/minecraft/class_1657
      // 0ae: astore 3
      // 0af: aload 2
      // 0b0: ifnonnull 0ca
      // 0b3: aload 0
      // 0b4: getfield sakura/module/TPAura.field10 Lsakura/event/EventHelper2;
      // 0b7: invokevirtual sakura/event/EventHelper2.fn724 ()Ljava/lang/Object;
      // 0ba: checkcast java/lang/Boolean
      // 0bd: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0c0: goto 0c7
      // 0c3: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c6: athrow
      // 0c7: goto 168
      // 0ca: aload 0
      // 0cb: getfield sakura/module/TPAura.field9 Lsakura/event/EventHelper2;
      // 0ce: invokevirtual sakura/event/EventHelper2.fn724 ()Ljava/lang/Object;
      // 0d1: checkcast java/lang/Boolean
      // 0d4: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0d7: aload 2
      // 0d8: ifnull 0f0
      // 0db: ifeq 167
      // 0de: goto 0e5
      // 0e1: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e4: athrow
      // 0e5: aload 3
      // 0e6: invokevirtual net/minecraft/class_1657.method_68878 ()Z
      // 0e9: goto 0f0
      // 0ec: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ef: athrow
      // 0f0: aload 2
      // 0f1: ifnull 115
      // 0f4: ifne 167
      // 0f7: goto 0fe
      // 0fa: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0fd: athrow
      // 0fe: aload 0
      // 0ff: getfield sakura/module/TPAura.field15 Lsakura/core/CoreHelper80;
      // 102: aload 3
      // 103: invokevirtual net/minecraft/class_1657.method_5477 ()Lnet/minecraft/class_2561;
      // 106: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 10b: invokevirtual sakura/core/CoreHelper80.fn96 (Ljava/lang/String;)Z
      // 10e: goto 115
      // 111: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 114: athrow
      // 115: aload 2
      // 116: ifnull 136
      // 119: ifne 167
      // 11c: goto 123
      // 11f: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 122: athrow
      // 123: aload 3
      // 124: invokevirtual net/minecraft/class_1657.method_5752 ()Ljava/util/Set;
      // 127: ldc_w "friend"
      // 12a: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 12f: goto 136
      // 132: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 135: athrow
      // 136: aload 2
      // 137: ifnull 155
      // 13a: ifne 167
      // 13d: goto 144
      // 140: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 143: athrow
      // 144: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 147: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 14a: aload 3
      // 14b: invokevirtual net/minecraft/class_746.method_7256 (Lnet/minecraft/class_1657;)Z
      // 14e: goto 155
      // 151: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 154: athrow
      // 155: aload 2
      // 156: ifnull 164
      // 159: ifeq 167
      // 15c: goto 163
      // 15f: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 162: athrow
      // 163: bipush 1
      // 164: goto 168
      // 167: bipush 0
      // 168: ireturn
      return false;
   }

   private List<class_243> fn1(class_1309[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 003: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 006: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 009: astore 3
      // 00a: astore 2
      // 00b: aload 3
      // 00c: invokevirtual net/minecraft/class_746.method_73189 ()Lnet/minecraft/class_243;
      // 00f: astore 4
      // 011: new java/util/ArrayList
      // 014: dup
      // 015: invokespecial java/util/ArrayList.<init> ()V
      // 018: astore 5
      // 01a: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 01d: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 020: invokevirtual net/minecraft/class_638.method_18112 ()Ljava/lang/Iterable;
      // 023: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 028: astore 6
      // 02a: aload 6
      // 02c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 031: ifeq 0f5
      // 034: aload 6
      // 036: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 03b: checkcast net/minecraft/class_1297
      // 03e: astore 7
      // 040: aload 7
      // 042: aload 2
      // 043: ifnull 060
      // 046: instanceof net/minecraft/class_1309
      // 049: aload 2
      // 04a: ifnull 112
      // 04d: goto 054
      // 050: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 053: athrow
      // 054: ifeq 0f1
      // 057: goto 05e
      // 05a: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 05d: athrow
      // 05e: aload 7
      // 060: checkcast net/minecraft/class_1309
      // 063: astore 8
      // 065: aload 0
      // 066: aload 8
      // 068: invokevirtual sakura/module/TPAura.fn2 (Lnet/minecraft/class_1309;)Z
      // 06b: aload 2
      // 06c: ifnull 0a2
      // 06f: ifeq 0f1
      // 072: goto 079
      // 075: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 078: athrow
      // 079: aload 8
      // 07b: aload 3
      // 07c: invokevirtual net/minecraft/class_1309.method_5858 (Lnet/minecraft/class_1297;)D
      // 07f: aload 0
      // 080: getfield sakura/module/TPAura.field1 Lsakura/event/NumberSetting;
      // 083: invokevirtual sakura/event/NumberSetting.fn724 ()Ljava/lang/Object;
      // 086: checkcast java/lang/Double
      // 089: invokevirtual java/lang/Double.doubleValue ()D
      // 08c: aload 0
      // 08d: getfield sakura/module/TPAura.field1 Lsakura/event/NumberSetting;
      // 090: invokevirtual sakura/event/NumberSetting.fn724 ()Ljava/lang/Object;
      // 093: checkcast java/lang/Double
      // 096: invokevirtual java/lang/Double.doubleValue ()D
      // 099: dmul
      // 09a: dcmpg
      // 09b: goto 0a2
      // 09e: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a1: athrow
      // 0a2: aload 2
      // 0a3: ifnull 0d2
      // 0a6: ifgt 0f1
      // 0a9: goto 0b0
      // 0ac: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0af: athrow
      // 0b0: aload 8
      // 0b2: invokevirtual net/minecraft/class_1309.method_23318 ()D
      // 0b5: aload 3
      // 0b6: invokevirtual net/minecraft/class_746.method_23318 ()D
      // 0b9: dsub
      // 0ba: invokestatic java/lang/Math.abs (D)D
      // 0bd: aload 0
      // 0be: getfield sakura/module/TPAura.field2 Lsakura/event/NumberSetting;
      // 0c1: invokevirtual sakura/event/NumberSetting.fn724 ()Ljava/lang/Object;
      // 0c4: checkcast java/lang/Double
      // 0c7: invokevirtual java/lang/Double.doubleValue ()D
      // 0ca: dcmpg
      // 0cb: goto 0d2
      // 0ce: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d1: athrow
      // 0d2: aload 2
      // 0d3: ifnull 0f0
      // 0d6: ifgt 0f1
      // 0d9: goto 0e0
      // 0dc: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0df: athrow
      // 0e0: aload 5
      // 0e2: aload 8
      // 0e4: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0e9: goto 0f0
      // 0ec: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ef: athrow
      // 0f0: pop
      // 0f1: aload 2
      // 0f2: ifnonnull 02a
      // 0f5: aload 5
      // 0f7: aload 3
      // 0f8: invokedynamic compare (Lnet/minecraft/class_746;)Ljava/util/Comparator; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)I, sakura/module/TPAura.fn1 (Lnet/minecraft/class_746;Lnet/minecraft/class_1309;Lnet/minecraft/class_1309;)I, (Lnet/minecraft/class_1309;Lnet/minecraft/class_1309;)I ]
      // 0fd: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // 102: aload 5
      // 104: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 109: astore 6
      // 10b: aload 6
      // 10d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 112: ifeq 20b
      // 115: aload 6
      // 117: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 11c: checkcast net/minecraft/class_1309
      // 11f: astore 7
      // 121: aload 0
      // 122: aload 7
      // 124: aload 4
      // 126: invokevirtual sakura/module/TPAura.fn1 (Lnet/minecraft/class_1309;Lnet/minecraft/class_243;)Ljava/util/List;
      // 129: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 12e: astore 8
      // 130: aload 8
      // 132: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 137: ifeq 17e
      // 13a: aload 8
      // 13c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 141: checkcast net/minecraft/class_243
      // 144: astore 9
      // 146: aload 0
      // 147: aload 4
      // 149: aload 9
      // 14b: invokevirtual sakura/module/TPAura.fn1 (Lnet/minecraft/class_243;Lnet/minecraft/class_243;)Ljava/util/List;
      // 14e: astore 10
      // 150: aload 10
      // 152: aload 2
      // 153: ifnull 185
      // 156: aload 2
      // 157: ifnull 179
      // 15a: goto 161
      // 15d: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 160: athrow
      // 161: ifnull 17a
      // 164: goto 16b
      // 167: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 16a: athrow
      // 16b: aload 1
      // 16c: bipush 0
      // 16d: aload 7
      // 16f: aastore
      // 170: aload 10
      // 172: goto 179
      // 175: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 178: athrow
      // 179: areturn
      // 17a: aload 2
      // 17b: ifnonnull 130
      // 17e: aload 0
      // 17f: getfield sakura/module/TPAura.field8 Lsakura/event/EventHelper2;
      // 182: invokevirtual sakura/event/EventHelper2.fn724 ()Ljava/lang/Object;
      // 185: checkcast java/lang/Boolean
      // 188: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 18b: aload 2
      // 18c: ifnull 19a
      // 18f: ifeq 207
      // 192: goto 199
      // 195: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 198: athrow
      // 199: bipush 0
      // 19a: istore 8
      // 19c: aload 0
      // 19d: aload 7
      // 19f: aload 4
      // 1a1: invokevirtual sakura/module/TPAura.fn2 (Lnet/minecraft/class_1309;Lnet/minecraft/class_243;)Ljava/util/List;
      // 1a4: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1a9: astore 9
      // 1ab: aload 9
      // 1ad: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1b2: ifeq 207
      // 1b5: aload 9
      // 1b7: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1bc: checkcast net/minecraft/class_243
      // 1bf: astore 10
      // 1c1: iinc 8 1
      // 1c4: iload 8
      // 1c6: aload 2
      // 1c7: ifnull 112
      // 1ca: bipush 48
      // 1cc: if_icmple 1da
      // 1cf: aload 2
      // 1d0: ifnonnull 207
      // 1d3: goto 1da
      // 1d6: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1d9: athrow
      // 1da: aload 0
      // 1db: aload 4
      // 1dd: aload 10
      // 1df: invokevirtual sakura/module/TPAura.fn1 (Lnet/minecraft/class_243;Lnet/minecraft/class_243;)Ljava/util/List;
      // 1e2: astore 11
      // 1e4: aload 11
      // 1e6: aload 2
      // 1e7: ifnull 202
      // 1ea: ifnull 203
      // 1ed: goto 1f4
      // 1f0: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1f3: athrow
      // 1f4: aload 1
      // 1f5: bipush 0
      // 1f6: aload 7
      // 1f8: aastore
      // 1f9: aload 11
      // 1fb: goto 202
      // 1fe: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 201: athrow
      // 202: areturn
      // 203: aload 2
      // 204: ifnonnull 1ab
      // 207: aload 2
      // 208: ifnonnull 10b
      // 20b: aconst_null
      // 20c: areturn
      return null;
   }

   private List<class_243> fn1(class_1309 param1, class_243 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: invokevirtual net/minecraft/class_1309.method_73189 ()Lnet/minecraft/class_243;
      // 004: astore 4
      // 006: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 009: aload 2
      // 00a: getfield net/minecraft/class_243.field_1350 D
      // 00d: aload 4
      // 00f: getfield net/minecraft/class_243.field_1350 D
      // 012: dsub
      // 013: aload 2
      // 014: getfield net/minecraft/class_243.field_1352 D
      // 017: aload 4
      // 019: getfield net/minecraft/class_243.field_1352 D
      // 01c: dsub
      // 01d: invokestatic java/lang/Math.atan2 (DD)D
      // 020: invokestatic java/lang/Math.toDegrees (D)D
      // 023: dstore 5
      // 025: astore 3
      // 026: aload 0
      // 027: getfield sakura/module/TPAura.field14 Lsakura/event/EventHelper3;
      // 02a: invokevirtual sakura/event/EventHelper3.fn724 ()Ljava/lang/Object;
      // 02d: checkcast java/lang/String
      // 030: invokestatic sakura/core/CoreEnum1.valueOf (Ljava/lang/String;)Lsakura/core/CoreEnum1;
      // 033: invokevirtual sakura/core/CoreEnum1.ordinal ()I
      // 036: tableswitch 26 0 2 40 45 57
      // 050: new java/lang/MatchException
      // 053: dup
      // 054: aconst_null
      // 055: aconst_null
      // 056: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 059: athrow
      // 05a: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 05d: athrow
      // 05e: dload 5
      // 060: goto 081
      // 063: aload 1
      // 064: invokevirtual net/minecraft/class_1309.method_5791 ()F
      // 067: f2d
      // 068: ldc2_w 90.0
      // 06b: dsub
      // 06c: goto 081
      // 06f: dload 5
      // 071: ldc2_w 90.0
      // 074: aload 0
      // 075: getfield sakura/module/TPAura.intVal2 I
      // 078: bipush 4
      // 079: irem
      // 07a: i2d
      // 07b: dmul
      // 07c: dadd
      // 07d: ldc2_w 45.0
      // 080: dadd
      // 081: dstore 7
      // 083: new java/util/ArrayList
      // 086: dup
      // 087: invokespecial java/util/ArrayList.<init> ()V
      // 08a: astore 9
      // 08c: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 08f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 092: invokevirtual net/minecraft/class_746.method_5829 ()Lnet/minecraft/class_238;
      // 095: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 098: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 09b: invokevirtual net/minecraft/class_746.method_73189 ()Lnet/minecraft/class_243;
      // 09e: ldc2_w -1.0
      // 0a1: invokevirtual net/minecraft/class_243.method_1021 (D)Lnet/minecraft/class_243;
      // 0a4: invokevirtual net/minecraft/class_238.method_997 (Lnet/minecraft/class_243;)Lnet/minecraft/class_238;
      // 0a7: astore 10
      // 0a9: bipush 0
      // 0aa: istore 11
      // 0ac: iload 11
      // 0ae: bipush 8
      // 0b0: if_icmpge 161
      // 0b3: dload 7
      // 0b5: iload 11
      // 0b7: bipush 2
      // 0b8: irem
      // 0b9: aload 3
      // 0ba: ifnull 0c8
      // 0bd: ifne 0cb
      // 0c0: goto 0c7
      // 0c3: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c6: athrow
      // 0c7: bipush 1
      // 0c8: goto 0cc
      // 0cb: bipush -1
      // 0cc: i2d
      // 0cd: ldc2_w 45.0
      // 0d0: dmul
      // 0d1: iload 11
      // 0d3: bipush 1
      // 0d4: iadd
      // 0d5: bipush 2
      // 0d6: idiv
      // 0d7: i2d
      // 0d8: dmul
      // 0d9: dadd
      // 0da: invokestatic java/lang/Math.toRadians (D)D
      // 0dd: dstore 12
      // 0df: new net/minecraft/class_243
      // 0e2: dup
      // 0e3: aload 4
      // 0e5: getfield net/minecraft/class_243.field_1352 D
      // 0e8: dload 12
      // 0ea: invokestatic java/lang/Math.cos (D)D
      // 0ed: aload 0
      // 0ee: getfield sakura/module/TPAura.field4 Lsakura/event/NumberSetting;
      // 0f1: invokevirtual sakura/event/NumberSetting.fn724 ()Ljava/lang/Object;
      // 0f4: checkcast java/lang/Double
      // 0f7: invokevirtual java/lang/Double.doubleValue ()D
      // 0fa: dmul
      // 0fb: dadd
      // 0fc: aload 4
      // 0fe: getfield net/minecraft/class_243.field_1351 D
      // 101: aload 4
      // 103: getfield net/minecraft/class_243.field_1350 D
      // 106: dload 12
      // 108: invokestatic java/lang/Math.sin (D)D
      // 10b: aload 0
      // 10c: getfield sakura/module/TPAura.field4 Lsakura/event/NumberSetting;
      // 10f: invokevirtual sakura/event/NumberSetting.fn724 ()Ljava/lang/Object;
      // 112: checkcast java/lang/Double
      // 115: invokevirtual java/lang/Double.doubleValue ()D
      // 118: dmul
      // 119: dadd
      // 11a: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 11d: astore 14
      // 11f: aload 3
      // 120: ifnull 15d
      // 123: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 126: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 129: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 12c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 12f: aload 10
      // 131: aload 14
      // 133: invokevirtual net/minecraft/class_238.method_997 (Lnet/minecraft/class_243;)Lnet/minecraft/class_238;
      // 136: ldc2_w 0.02
      // 139: invokevirtual net/minecraft/class_238.method_1011 (D)Lnet/minecraft/class_238;
      // 13c: invokevirtual net/minecraft/class_638.method_8587 (Lnet/minecraft/class_1297;Lnet/minecraft/class_238;)Z
      // 13f: ifeq 15a
      // 142: goto 149
      // 145: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 148: athrow
      // 149: aload 9
      // 14b: aload 14
      // 14d: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 152: pop
      // 153: goto 15a
      // 156: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 159: athrow
      // 15a: iinc 11 1
      // 15d: aload 3
      // 15e: ifnonnull 0ac
      // 161: aload 9
      // 163: areturn
      return null;
   }

   private List<class_243> fn2(class_1309 param1, class_243 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: invokevirtual net/minecraft/class_1309.method_73189 ()Lnet/minecraft/class_243;
      // 004: astore 4
      // 006: aload 1
      // 007: invokevirtual net/minecraft/class_1309.method_5829 ()Lnet/minecraft/class_238;
      // 00a: astore 5
      // 00c: aload 2
      // 00d: getfield net/minecraft/class_243.field_1350 D
      // 010: aload 4
      // 012: getfield net/minecraft/class_243.field_1350 D
      // 015: dsub
      // 016: aload 2
      // 017: getfield net/minecraft/class_243.field_1352 D
      // 01a: aload 4
      // 01c: getfield net/minecraft/class_243.field_1352 D
      // 01f: dsub
      // 020: invokestatic java/lang/Math.atan2 (DD)D
      // 023: invokestatic java/lang/Math.toDegrees (D)D
      // 026: dstore 6
      // 028: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 02b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 02e: invokevirtual net/minecraft/class_746.method_5829 ()Lnet/minecraft/class_238;
      // 031: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 034: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 037: invokevirtual net/minecraft/class_746.method_73189 ()Lnet/minecraft/class_243;
      // 03a: ldc2_w -1.0
      // 03d: invokevirtual net/minecraft/class_243.method_1021 (D)Lnet/minecraft/class_243;
      // 040: invokevirtual net/minecraft/class_238.method_997 (Lnet/minecraft/class_243;)Lnet/minecraft/class_238;
      // 043: astore 8
      // 045: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 048: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 04b: invokevirtual net/minecraft/class_746.method_5751 ()F
      // 04e: f2d
      // 04f: dstore 9
      // 051: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 054: new java/util/ArrayList
      // 057: dup
      // 058: invokespecial java/util/ArrayList.<init> ()V
      // 05b: astore 11
      // 05d: bipush 5
      // 05e: newarray 7
      // 060: dup
      // 061: bipush 0
      // 062: ldc2_w 1.2
      // 065: dastore
      // 066: dup
      // 067: bipush 1
      // 068: ldc2_w 2.0
      // 06b: dastore
      // 06c: dup
      // 06d: bipush 2
      // 06e: ldc2_w 2.8
      // 071: dastore
      // 072: dup
      // 073: bipush 3
      // 074: ldc2_w 3.6
      // 077: dastore
      // 078: dup
      // 079: bipush 4
      // 07a: ldc2_w 4.3
      // 07d: dastore
      // 07e: astore 12
      // 080: bipush 7
      // 082: newarray 10
      // 084: dup
      // 085: bipush 0
      // 086: bipush 0
      // 087: iastore
      // 088: dup
      // 089: bipush 1
      // 08a: bipush 1
      // 08b: iastore
      // 08c: dup
      // 08d: bipush 2
      // 08e: bipush -1
      // 08f: iastore
      // 090: dup
      // 091: bipush 3
      // 092: bipush 2
      // 093: iastore
      // 094: dup
      // 095: bipush 4
      // 096: bipush -2
      // 098: iastore
      // 099: dup
      // 09a: bipush 5
      // 09b: bipush 3
      // 09c: iastore
      // 09d: dup
      // 09e: bipush 6
      // 0a0: bipush -3
      // 0a2: iastore
      // 0a3: astore 13
      // 0a5: aload 12
      // 0a7: astore 14
      // 0a9: aload 14
      // 0ab: arraylength
      // 0ac: istore 15
      // 0ae: bipush 0
      // 0af: istore 16
      // 0b1: astore 3
      // 0b2: iload 16
      // 0b4: iload 15
      // 0b6: if_icmpge 1c0
      // 0b9: aload 14
      // 0bb: iload 16
      // 0bd: daload
      // 0be: dstore 17
      // 0c0: aload 13
      // 0c2: astore 19
      // 0c4: aload 19
      // 0c6: arraylength
      // 0c7: istore 20
      // 0c9: bipush 0
      // 0ca: istore 21
      // 0cc: iload 21
      // 0ce: iload 20
      // 0d0: if_icmpge 1b9
      // 0d3: aload 19
      // 0d5: iload 21
      // 0d7: iaload
      // 0d8: istore 22
      // 0da: bipush 0
      // 0db: aload 3
      // 0dc: ifnull 0b4
      // 0df: istore 23
      // 0e1: iload 23
      // 0e3: bipush 16
      // 0e5: if_icmpge 1b2
      // 0e8: dload 6
      // 0ea: aload 3
      // 0eb: ifnull 0be
      // 0ee: iload 23
      // 0f0: bipush 2
      // 0f1: irem
      // 0f2: aload 3
      // 0f3: ifnull 101
      // 0f6: ifne 104
      // 0f9: goto 100
      // 0fc: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ff: athrow
      // 100: bipush 1
      // 101: goto 105
      // 104: bipush -1
      // 105: i2d
      // 106: ldc2_w 22.5
      // 109: dmul
      // 10a: iload 23
      // 10c: bipush 1
      // 10d: iadd
      // 10e: bipush 2
      // 10f: idiv
      // 110: i2d
      // 111: dmul
      // 112: dadd
      // 113: invokestatic java/lang/Math.toRadians (D)D
      // 116: dstore 24
      // 118: new net/minecraft/class_243
      // 11b: dup
      // 11c: aload 4
      // 11e: getfield net/minecraft/class_243.field_1352 D
      // 121: dload 24
      // 123: invokestatic java/lang/Math.cos (D)D
      // 126: dload 17
      // 128: dmul
      // 129: dadd
      // 12a: aload 4
      // 12c: getfield net/minecraft/class_243.field_1351 D
      // 12f: invokestatic java/lang/Math.floor (D)D
      // 132: iload 22
      // 134: i2d
      // 135: dadd
      // 136: aload 4
      // 138: getfield net/minecraft/class_243.field_1350 D
      // 13b: dload 24
      // 13d: invokestatic java/lang/Math.sin (D)D
      // 140: dload 17
      // 142: dmul
      // 143: dadd
      // 144: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 147: astore 26
      // 149: aload 3
      // 14a: ifnull 1ae
      // 14d: aload 5
      // 14f: aload 26
      // 151: dconst_0
      // 152: dload 9
      // 154: dconst_0
      // 155: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 158: invokevirtual net/minecraft/class_238.method_49271 (Lnet/minecraft/class_243;)D
      // 15b: ldc2_w 25.0
      // 15e: dcmpl
      // 15f: ifgt 1ab
      // 162: goto 169
      // 165: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 168: athrow
      // 169: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 16c: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 16f: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 172: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 175: aload 8
      // 177: aload 26
      // 179: invokevirtual net/minecraft/class_238.method_997 (Lnet/minecraft/class_243;)Lnet/minecraft/class_238;
      // 17c: ldc2_w 0.02
      // 17f: invokevirtual net/minecraft/class_238.method_1011 (D)Lnet/minecraft/class_238;
      // 182: invokevirtual net/minecraft/class_638.method_8587 (Lnet/minecraft/class_1297;Lnet/minecraft/class_238;)Z
      // 185: aload 3
      // 186: ifnull 1aa
      // 189: goto 190
      // 18c: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 18f: athrow
      // 190: ifeq 1ab
      // 193: goto 19a
      // 196: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 199: athrow
      // 19a: aload 11
      // 19c: aload 26
      // 19e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1a3: goto 1aa
      // 1a6: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1a9: athrow
      // 1aa: pop
      // 1ab: iinc 23 1
      // 1ae: aload 3
      // 1af: ifnonnull 0e1
      // 1b2: iinc 21 1
      // 1b5: aload 3
      // 1b6: ifnonnull 0cc
      // 1b9: iinc 16 1
      // 1bc: aload 3
      // 1bd: ifnonnull 0b2
      // 1c0: aload 11
      // 1c2: areturn
      return null;
   }

   private List<class_243> fn1(class_243 param1, class_243 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 03: aload 0
      // 04: aload 1
      // 05: aload 2
      // 06: invokevirtual sakura/module/TPAura.fn2 (Lnet/minecraft/class_243;Lnet/minecraft/class_243;)Ljava/util/List;
      // 09: astore 4
      // 0b: astore 3
      // 0c: aload 4
      // 0e: aload 3
      // 0f: ifnull 2a
      // 12: ifnull 23
      // 15: goto 1c
      // 18: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1b: athrow
      // 1c: aload 4
      // 1e: areturn
      // 1f: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 22: athrow
      // 23: aload 0
      // 24: getfield sakura/module/TPAura.field7 Lsakura/event/EventHelper2;
      // 27: invokevirtual sakura/event/EventHelper2.fn724 ()Ljava/lang/Object;
      // 2a: checkcast java/lang/Boolean
      // 2d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 30: ifne 39
      // 33: aconst_null
      // 34: areturn
      // 35: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 38: athrow
      // 39: aload 1
      // 3a: getfield net/minecraft/class_243.field_1351 D
      // 3d: aload 2
      // 3e: getfield net/minecraft/class_243.field_1351 D
      // 41: invokestatic java/lang/Math.max (DD)D
      // 44: dstore 5
      // 46: bipush 1
      // 47: istore 7
      // 49: iload 7
      // 4b: aload 0
      // 4c: getfield sakura/module/TPAura.field3 Lsakura/event/NumberSetting;
      // 4f: invokevirtual sakura/event/NumberSetting.fn719 ()I
      // 52: if_icmpgt fe
      // 55: new net/minecraft/class_243
      // 58: dup
      // 59: aload 1
      // 5a: getfield net/minecraft/class_243.field_1352 D
      // 5d: dload 5
      // 5f: iload 7
      // 61: i2d
      // 62: dadd
      // 63: aload 1
      // 64: getfield net/minecraft/class_243.field_1350 D
      // 67: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 6a: astore 8
      // 6c: new net/minecraft/class_243
      // 6f: dup
      // 70: aload 2
      // 71: getfield net/minecraft/class_243.field_1352 D
      // 74: dload 5
      // 76: iload 7
      // 78: i2d
      // 79: dadd
      // 7a: aload 2
      // 7b: getfield net/minecraft/class_243.field_1350 D
      // 7e: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 81: astore 9
      // 83: aload 0
      // 84: aload 1
      // 85: aload 8
      // 87: invokevirtual sakura/module/TPAura.fn2 (Lnet/minecraft/class_243;Lnet/minecraft/class_243;)Ljava/util/List;
      // 8a: astore 10
      // 8c: aload 10
      // 8e: aload 3
      // 8f: ifnull aa
      // 92: ifnonnull a2
      // 95: goto 9c
      // 98: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 9b: athrow
      // 9c: aconst_null
      // 9d: areturn
      // 9e: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // a1: athrow
      // a2: aload 0
      // a3: aload 8
      // a5: aload 9
      // a7: invokevirtual sakura/module/TPAura.fn2 (Lnet/minecraft/class_243;Lnet/minecraft/class_243;)Ljava/util/List;
      // aa: astore 11
      // ac: aload 3
      // ad: ifnull fa
      // b0: aload 11
      // b2: ifnull f7
      // b5: goto bc
      // b8: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // bb: athrow
      // bc: aload 0
      // bd: aload 9
      // bf: aload 2
      // c0: invokevirtual sakura/module/TPAura.fn2 (Lnet/minecraft/class_243;Lnet/minecraft/class_243;)Ljava/util/List;
      // c3: astore 12
      // c5: aload 3
      // c6: ifnull fa
      // c9: aload 12
      // cb: ifnull f7
      // ce: goto d5
      // d1: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // d4: athrow
      // d5: new java/util/ArrayList
      // d8: dup
      // d9: aload 10
      // db: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // de: astore 13
      // e0: aload 13
      // e2: aload 11
      // e4: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // e9: pop
      // ea: aload 13
      // ec: aload 12
      // ee: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // f3: pop
      // f4: aload 13
      // f6: areturn
      // f7: iinc 7 1
      // fa: aload 3
      // fb: ifnonnull 49
      // fe: aconst_null
      // ff: areturn
      return null;
   }

   private List<class_243> fn2(class_243 param1, class_243 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 03: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 06: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 09: astore 4
      // 0b: astore 3
      // 0c: aload 4
      // 0e: invokevirtual net/minecraft/class_746.method_5829 ()Lnet/minecraft/class_238;
      // 11: aload 4
      // 13: invokevirtual net/minecraft/class_746.method_73189 ()Lnet/minecraft/class_243;
      // 16: ldc2_w -1.0
      // 19: invokevirtual net/minecraft/class_243.method_1021 (D)Lnet/minecraft/class_243;
      // 1c: invokevirtual net/minecraft/class_238.method_997 (Lnet/minecraft/class_243;)Lnet/minecraft/class_238;
      // 1f: astore 5
      // 21: aload 1
      // 22: aload 2
      // 23: invokevirtual net/minecraft/class_243.method_1022 (Lnet/minecraft/class_243;)D
      // 26: dstore 6
      // 28: dload 6
      // 2a: aload 3
      // 2b: ifnull 4b
      // 2e: ldc2_w 0.001
      // 31: dcmpg
      // 32: ifge 48
      // 35: goto 3c
      // 38: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3b: athrow
      // 3c: new java/util/ArrayList
      // 3f: dup
      // 40: invokespecial java/util/ArrayList.<init> ()V
      // 43: areturn
      // 44: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 47: athrow
      // 48: ldc2_w 0.4
      // 4b: dstore 8
      // 4d: dload 8
      // 4f: dload 6
      // 51: ldc2_w 0.2
      // 54: dadd
      // 55: dcmpg
      // 56: ifge a1
      // 59: aload 1
      // 5a: aload 2
      // 5b: dconst_1
      // 5c: dload 8
      // 5e: dload 6
      // 60: ddiv
      // 61: invokestatic java/lang/Math.min (DD)D
      // 64: invokevirtual net/minecraft/class_243.method_35590 (Lnet/minecraft/class_243;D)Lnet/minecraft/class_243;
      // 67: astore 10
      // 69: aload 3
      // 6a: ifnull 9d
      // 6d: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 70: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 73: aload 4
      // 75: aload 5
      // 77: aload 10
      // 79: invokevirtual net/minecraft/class_238.method_997 (Lnet/minecraft/class_243;)Lnet/minecraft/class_238;
      // 7c: ldc2_w 0.02
      // 7f: invokevirtual net/minecraft/class_238.method_1011 (D)Lnet/minecraft/class_238;
      // 82: invokevirtual net/minecraft/class_638.method_8587 (Lnet/minecraft/class_1297;Lnet/minecraft/class_238;)Z
      // 85: ifne 95
      // 88: goto 8f
      // 8b: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 8e: athrow
      // 8f: aconst_null
      // 90: areturn
      // 91: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 94: athrow
      // 95: dload 8
      // 97: ldc2_w 0.4
      // 9a: dadd
      // 9b: dstore 8
      // 9d: aload 3
      // 9e: ifnonnull 4d
      // a1: new java/util/ArrayList
      // a4: dup
      // a5: invokespecial java/util/ArrayList.<init> ()V
      // a8: astore 8
      // aa: dload 6
      // ac: ldc2_w 8.0
      // af: ddiv
      // b0: invokestatic java/lang/Math.ceil (D)D
      // b3: d2i
      // b4: istore 9
      // b6: bipush 1
      // b7: istore 10
      // b9: iload 10
      // bb: iload 9
      // bd: if_icmpgt e6
      // c0: aload 8
      // c2: aload 3
      // c3: ifnull e8
      // c6: aload 1
      // c7: aload 2
      // c8: iload 10
      // ca: i2d
      // cb: iload 9
      // cd: i2d
      // ce: ddiv
      // cf: invokevirtual net/minecraft/class_243.method_35590 (Lnet/minecraft/class_243;D)Lnet/minecraft/class_243;
      // d2: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // d7: pop
      // d8: iinc 10 1
      // db: aload 3
      // dc: ifnonnull b9
      // df: goto e6
      // e2: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // e5: athrow
      // e6: aload 8
      // e8: areturn
      return null;
   }

   private void fn3(class_243 var1) {
      class_310.method_1551().field_1724.field_3944.method_52787(new class_2829(var1.field_1352, var1.field_1351, var1.field_1350, true, false));
   }

   @Override
   public void fn75() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 003: astore 1
      // 004: aload 0
      // 005: invokevirtual sakura/module/TPAura.fn273 ()Z
      // 008: ifeq 041
      // 00b: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 00e: aload 1
      // 00f: ifnull 030
      // 012: goto 019
      // 015: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 018: athrow
      // 019: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 01c: ifnull 041
      // 01f: goto 026
      // 022: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 025: athrow
      // 026: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 029: goto 030
      // 02c: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 02f: athrow
      // 030: aload 1
      // 031: ifnull 049
      // 034: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 037: ifnull 046
      // 03a: goto 041
      // 03d: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 040: athrow
      // 041: return
      // 042: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 045: athrow
      // 046: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 049: aload 1
      // 04a: ifnull 064
      // 04d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 050: ifnull 366
      // 053: goto 05a
      // 056: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 059: athrow
      // 05a: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 05d: goto 064
      // 060: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 063: athrow
      // 064: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 067: aload 1
      // 068: ifnull 08b
      // 06b: ifnull 366
      // 06e: goto 075
      // 071: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 074: athrow
      // 075: aload 0
      // 076: aload 1
      // 077: ifnull 0ab
      // 07a: goto 081
      // 07d: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 080: athrow
      // 081: getfield sakura/module/TPAura.field16 Ljava/lang/Object;
      // 084: goto 08b
      // 087: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08a: athrow
      // 08b: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 08e: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 091: if_acmpeq 0aa
      // 094: aload 0
      // 095: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 098: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 09b: putfield sakura/module/TPAura.field16 Ljava/lang/Object;
      // 09e: aload 0
      // 09f: bipush 0
      // 0a0: putfield sakura/module/TPAura.intVal1 I
      // 0a3: goto 0aa
      // 0a6: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a9: athrow
      // 0aa: aload 0
      // 0ab: aload 1
      // 0ac: ifnull 0c4
      // 0af: invokevirtual sakura/module/TPAura.fn140 ()Z
      // 0b2: ifne 0ce
      // 0b5: goto 0bc
      // 0b8: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0bb: athrow
      // 0bc: aload 0
      // 0bd: goto 0c4
      // 0c0: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c3: athrow
      // 0c4: ldc_w "Waiting"
      // 0c7: putfield sakura/module/TPAura.str1 Ljava/lang/String;
      // 0ca: aload 1
      // 0cb: ifnonnull 366
      // 0ce: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 0d1: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0d4: astore 2
      // 0d5: aload 0
      // 0d6: getfield sakura/module/TPAura.field13 Lsakura/event/EventHelper2;
      // 0d9: invokevirtual sakura/event/EventHelper2.fn724 ()Ljava/lang/Object;
      // 0dc: checkcast java/lang/Boolean
      // 0df: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0e2: aload 1
      // 0e3: ifnull 11f
      // 0e6: ifeq 109
      // 0e9: goto 0f0
      // 0ec: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ef: athrow
      // 0f0: aload 2
      // 0f1: getfield net/minecraft/class_746.field_6012 I
      // 0f4: aload 0
      // 0f5: getfield sakura/module/TPAura.intVal1 I
      // 0f8: if_icmplt 358
      // 0fb: goto 102
      // 0fe: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 101: athrow
      // 102: goto 12d
      // 105: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 108: athrow
      // 109: aload 2
      // 10a: ldc_w 0.5
      // 10d: invokevirtual net/minecraft/class_746.method_7261 (F)F
      // 110: f2d
      // 111: aload 0
      // 112: getfield sakura/module/TPAura.field6 Lsakura/event/NumberSetting;
      // 115: invokevirtual sakura/event/NumberSetting.fn724 ()Ljava/lang/Object;
      // 118: checkcast java/lang/Double
      // 11b: invokevirtual java/lang/Double.doubleValue ()D
      // 11e: dcmpg
      // 11f: aload 1
      // 120: ifnull 12e
      // 123: iflt 358
      // 126: goto 12d
      // 129: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 12c: athrow
      // 12d: bipush 1
      // 12e: anewarray 362
      // 131: astore 3
      // 132: aload 0
      // 133: aload 3
      // 134: invokevirtual sakura/module/TPAura.fn1 ([Lnet/minecraft/class_1309;)Ljava/util/List;
      // 137: astore 4
      // 139: aload 4
      // 13b: aload 1
      // 13c: ifnull 14b
      // 13f: ifnull 346
      // 142: goto 149
      // 145: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 148: athrow
      // 149: aload 4
      // 14b: invokeinterface java/util/List.isEmpty ()Z 1
      // 150: ifne 346
      // 153: aload 3
      // 154: bipush 0
      // 155: aaload
      // 156: astore 5
      // 158: aload 2
      // 159: invokevirtual net/minecraft/class_746.method_73189 ()Lnet/minecraft/class_243;
      // 15c: astore 6
      // 15e: aload 0
      // 15f: aload 4
      // 161: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 166: aload 6
      // 168: aload 5
      // 16a: invokedynamic test (Lnet/minecraft/class_243;Lnet/minecraft/class_1309;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, sakura/module/TPAura.fn1 (Lnet/minecraft/class_243;Lnet/minecraft/class_1309;Lnet/minecraft/class_243;)Z, (Lnet/minecraft/class_243;)Z ]
      // 16f: invokeinterface java/util/stream/Stream.anyMatch (Ljava/util/function/Predicate;)Z 2
      // 174: putfield sakura/module/TPAura.flag1 Z
      // 177: aload 4
      // 179: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 17e: checkcast net/minecraft/class_243
      // 181: dconst_0
      // 182: aload 2
      // 183: invokevirtual net/minecraft/class_746.method_5751 ()F
      // 186: f2d
      // 187: dconst_0
      // 188: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 18b: astore 7
      // 18d: aload 0
      // 18e: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 191: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 194: new net/minecraft/class_3959
      // 197: dup
      // 198: aload 7
      // 19a: aload 5
      // 19c: invokevirtual net/minecraft/class_1309.method_5829 ()Lnet/minecraft/class_238;
      // 19f: invokevirtual net/minecraft/class_238.method_1005 ()Lnet/minecraft/class_243;
      // 1a2: getstatic net/minecraft/class_3959$class_3960.field_17558 Lnet/minecraft/class_3959$class_3960;
      // 1a5: getstatic net/minecraft/class_3959$class_242.field_1348 Lnet/minecraft/class_3959$class_242;
      // 1a8: aload 2
      // 1a9: invokespecial net/minecraft/class_3959.<init> (Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_3959$class_3960;Lnet/minecraft/class_3959$class_242;Lnet/minecraft/class_1297;)V
      // 1ac: invokevirtual net/minecraft/class_638.method_17742 (Lnet/minecraft/class_3959;)Lnet/minecraft/class_3965;
      // 1af: invokevirtual net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 1b2: getstatic net/minecraft/class_239$class_240.field_1333 Lnet/minecraft/class_239$class_240;
      // 1b5: if_acmpeq 1c0
      // 1b8: bipush 1
      // 1b9: goto 1c1
      // 1bc: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1bf: athrow
      // 1c0: bipush 0
      // 1c1: putfield sakura/module/TPAura.flag2 Z
      // 1c4: aload 4
      // 1c6: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1cb: astore 8
      // 1cd: aload 8
      // 1cf: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1d4: ifeq 1f8
      // 1d7: aload 8
      // 1d9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1de: checkcast net/minecraft/class_243
      // 1e1: astore 9
      // 1e3: aload 0
      // 1e4: aload 9
      // 1e6: invokevirtual sakura/module/TPAura.fn3 (Lnet/minecraft/class_243;)V
      // 1e9: aload 1
      // 1ea: ifnull 218
      // 1ed: aload 1
      // 1ee: ifnonnull 1cd
      // 1f1: goto 1f8
      // 1f4: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1f7: athrow
      // 1f8: aload 4
      // 1fa: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 1ff: checkcast net/minecraft/class_243
      // 202: putstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_243;
      // 205: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 208: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 20b: aload 2
      // 20c: aload 5
      // 20e: invokevirtual net/minecraft/class_636.method_2918 (Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;)V
      // 211: aload 2
      // 212: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 215: invokevirtual net/minecraft/class_746.method_6104 (Lnet/minecraft/class_1268;)V
      // 218: bipush 1
      // 219: istore 8
      // 21b: aconst_null
      // 21c: putstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_243;
      // 21f: aload 4
      // 221: invokeinterface java/util/List.size ()I 1
      // 226: bipush 2
      // 227: isub
      // 228: istore 9
      // 22a: iload 9
      // 22c: iflt 251
      // 22f: aload 0
      // 230: aload 4
      // 232: iload 9
      // 234: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 239: checkcast net/minecraft/class_243
      // 23c: invokevirtual sakura/module/TPAura.fn3 (Lnet/minecraft/class_243;)V
      // 23f: iinc 9 -1
      // 242: aload 1
      // 243: ifnull 278
      // 246: aload 1
      // 247: ifnonnull 22a
      // 24a: goto 251
      // 24d: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 250: athrow
      // 251: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 254: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 257: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 25a: new net/minecraft/class_2828$class_2829
      // 25d: dup
      // 25e: aload 6
      // 260: getfield net/minecraft/class_243.field_1352 D
      // 263: aload 6
      // 265: getfield net/minecraft/class_243.field_1351 D
      // 268: aload 6
      // 26a: getfield net/minecraft/class_243.field_1350 D
      // 26d: aload 2
      // 26e: invokevirtual net/minecraft/class_746.method_24828 ()Z
      // 271: bipush 0
      // 272: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 275: invokevirtual net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 278: goto 2dd
      // 27b: astore 10
      // 27d: aconst_null
      // 27e: putstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_243;
      // 281: aload 4
      // 283: invokeinterface java/util/List.size ()I 1
      // 288: bipush 2
      // 289: isub
      // 28a: istore 11
      // 28c: iload 11
      // 28e: iflt 2b3
      // 291: aload 0
      // 292: aload 4
      // 294: iload 11
      // 296: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 29b: checkcast net/minecraft/class_243
      // 29e: invokevirtual sakura/module/TPAura.fn3 (Lnet/minecraft/class_243;)V
      // 2a1: iinc 11 -1
      // 2a4: aload 1
      // 2a5: ifnull 2da
      // 2a8: aload 1
      // 2a9: ifnonnull 28c
      // 2ac: goto 2b3
      // 2af: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2b2: athrow
      // 2b3: getstatic sakura/module/TPAura.mcObj1 Lnet/minecraft/class_310;
      // 2b6: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2b9: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 2bc: new net/minecraft/class_2828$class_2829
      // 2bf: dup
      // 2c0: aload 6
      // 2c2: getfield net/minecraft/class_243.field_1352 D
      // 2c5: aload 6
      // 2c7: getfield net/minecraft/class_243.field_1351 D
      // 2ca: aload 6
      // 2cc: getfield net/minecraft/class_243.field_1350 D
      // 2cf: aload 2
      // 2d0: invokevirtual net/minecraft/class_746.method_24828 ()Z
      // 2d3: bipush 0
      // 2d4: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 2d7: invokevirtual net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 2da: aload 10
      // 2dc: athrow
      // 2dd: iload 8
      // 2df: ifeq 318
      // 2e2: aload 0
      // 2e3: dup
      // 2e4: getfield sakura/module/TPAura.longVal1 J
      // 2e7: lconst_1
      // 2e8: ladd
      // 2e9: putfield sakura/module/TPAura.longVal1 J
      // 2ec: aload 0
      // 2ed: dup
      // 2ee: getfield sakura/module/TPAura.intVal2 I
      // 2f1: bipush 1
      // 2f2: iadd
      // 2f3: putfield sakura/module/TPAura.intVal2 I
      // 2f6: aload 0
      // 2f7: aload 5
      // 2f9: invokevirtual net/minecraft/class_1309.method_5477 ()Lnet/minecraft/class_2561;
      // 2fc: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 301: ldc_w "Hit "
      // 304: swap
      // 305: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 30a: putfield sakura/module/TPAura.str1 Ljava/lang/String;
      // 30d: aload 1
      // 30e: ifnonnull 326
      // 311: goto 318
      // 314: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 317: athrow
      // 318: aload 0
      // 319: ldc_w "Hit blocked"
      // 31c: putfield sakura/module/TPAura.str1 Ljava/lang/String;
      // 31f: goto 326
      // 322: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 325: athrow
      // 326: aload 0
      // 327: aload 2
      // 328: getfield net/minecraft/class_746.field_6012 I
      // 32b: bipush 1
      // 32c: ldc_w 20.0
      // 32f: aload 0
      // 330: getfield sakura/module/TPAura.field5 Lsakura/event/NumberSetting;
      // 333: invokevirtual sakura/event/NumberSetting.fn719 ()I
      // 336: i2f
      // 337: fdiv
      // 338: invokestatic java/lang/Math.round (F)I
      // 33b: invokestatic java/lang/Math.max (II)I
      // 33e: iadd
      // 33f: putfield sakura/module/TPAura.intVal1 I
      // 342: aload 1
      // 343: ifnonnull 354
      // 346: aload 0
      // 347: ldc_w "No enemy you can get to"
      // 34a: putfield sakura/module/TPAura.str1 Ljava/lang/String;
      // 34d: goto 354
      // 350: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 353: athrow
      // 354: aload 1
      // 355: ifnonnull 366
      // 358: aload 0
      // 359: ldc_w "Charging attack"
      // 35c: putfield sakura/module/TPAura.str1 Ljava/lang/String;
      // 35f: goto 366
      // 362: invokestatic sakura/module/TPAura.fn2 (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 365: athrow
      // 366: return
   }

   @Override
   public String fn84() {
      return this.str1;
   }

   private static MatchException fn2(MatchException var0) {
      return var0;
   }
}
