package sakura.module;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1542;
import sakura.core.Category;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;

public class ItemGlow extends ModuleHelper41 {
   private final EventHelper2 field1 = this.fn1(new EventHelper2("Box", true));
   private final EventHelper2 field2 = this.fn1(new EventHelper2("Glow", true));
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Rarity Colors", true));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Range", 48.0, 8.0, 96.0, 2.0));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Opacity", 0.7, 0.05, 1.0, 0.05));
   private final ColorSetting field6 = this.fn1(new ColorSetting("Color", -4608513, true));
   private int intVal1;

   public ItemGlow() {
      super("Item Glow", "Glow around visible dropped items", Category.field1, SubCategory.field24);
   }

   @Override
   public String fn84() {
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
      // 05: getfield sakura/module/ItemGlow.intVal1 I
      // 08: aload 1
      // 09: ifnull 21
      // 0c: ifle 2b
      // 0f: goto 16
      // 12: invokestatic sakura/module/ItemGlow.fn2 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 15: athrow
      // 16: aload 0
      // 17: getfield sakura/module/ItemGlow.intVal1 I
      // 1a: goto 21
      // 1d: invokestatic sakura/module/ItemGlow.fn2 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 20: athrow
      // 21: ldc " seen"
      // 23: invokedynamic makeConcatWithConstants (ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 28: goto 2c
      // 2b: aconst_null
      // 2c: areturn
      return null;
   }

   @Override
   public void fn76() {
      this.intVal1 = 0;
   }

   @Override
   public void fn1(WorldRenderContext param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 003: astore 3
      // 004: getstatic sakura/module/ItemGlow.mcObj1 Lnet/minecraft/class_310;
      // 007: aload 3
      // 008: ifnull 022
      // 00b: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 00e: ifnull 1ec
      // 011: goto 018
      // 014: invokestatic sakura/module/ItemGlow.fn2 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 017: athrow
      // 018: getstatic sakura/module/ItemGlow.mcObj1 Lnet/minecraft/class_310;
      // 01b: goto 022
      // 01e: invokestatic sakura/module/ItemGlow.fn2 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 021: athrow
      // 022: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 025: ifnull 1ec
      // 028: aload 0
      // 029: getfield sakura/module/ItemGlow.field4 Lsakura/event/NumberSetting;
      // 02c: invokevirtual sakura/event/NumberSetting.fn718 ()F
      // 02f: aload 0
      // 030: getfield sakura/module/ItemGlow.field4 Lsakura/event/NumberSetting;
      // 033: invokevirtual sakura/event/NumberSetting.fn718 ()F
      // 036: fmul
      // 037: f2d
      // 038: dstore 4
      // 03a: getstatic sakura/module/ItemGlow.mcObj1 Lnet/minecraft/class_310;
      // 03d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 040: invokevirtual net/minecraft/class_746.method_23317 ()D
      // 043: dstore 6
      // 045: getstatic sakura/module/ItemGlow.mcObj1 Lnet/minecraft/class_310;
      // 048: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 04b: invokevirtual net/minecraft/class_746.method_23318 ()D
      // 04e: dstore 8
      // 050: getstatic sakura/module/ItemGlow.mcObj1 Lnet/minecraft/class_310;
      // 053: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 056: invokevirtual net/minecraft/class_746.method_23321 ()D
      // 059: dstore 10
      // 05b: aload 0
      // 05c: getfield sakura/module/ItemGlow.field4 Lsakura/event/NumberSetting;
      // 05f: invokevirtual sakura/event/NumberSetting.fn718 ()F
      // 062: f2d
      // 063: dstore 12
      // 065: getstatic sakura/module/ItemGlow.mcObj1 Lnet/minecraft/class_310;
      // 068: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 06b: ldc net/minecraft/class_1542
      // 06d: new net/minecraft/class_238
      // 070: dup
      // 071: dload 6
      // 073: dload 12
      // 075: dsub
      // 076: dload 8
      // 078: dload 12
      // 07a: dsub
      // 07b: dload 10
      // 07d: dload 12
      // 07f: dsub
      // 080: dload 6
      // 082: dload 12
      // 084: dadd
      // 085: dload 8
      // 087: dload 12
      // 089: dadd
      // 08a: dload 10
      // 08c: dload 12
      // 08e: dadd
      // 08f: invokespecial net/minecraft/class_238.<init> (DDDDDD)V
      // 092: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, sakura/module/ItemGlow.fn1 (Lnet/minecraft/class_1542;)Z, (Lnet/minecraft/class_1542;)Z ]
      // 097: invokevirtual net/minecraft/class_638.method_8390 (Ljava/lang/Class;Lnet/minecraft/class_238;Ljava/util/function/Predicate;)Ljava/util/List;
      // 09a: astore 14
      // 09c: invokestatic sakura/util/UtilHelper1.fn20 ()F
      // 09f: fstore 15
      // 0a1: aload 0
      // 0a2: getfield sakura/module/ItemGlow.field5 Lsakura/event/NumberSetting;
      // 0a5: invokevirtual sakura/event/NumberSetting.fn718 ()F
      // 0a8: fstore 16
      // 0aa: bipush 0
      // 0ab: istore 17
      // 0ad: aload 14
      // 0af: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0b4: astore 18
      // 0b6: aload 18
      // 0b8: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0bd: ifeq 1e6
      // 0c0: aload 18
      // 0c2: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0c7: checkcast net/minecraft/class_1542
      // 0ca: astore 19
      // 0cc: aload 3
      // 0cd: ifnull 1ec
      // 0d0: aload 19
      // 0d2: getstatic sakura/module/ItemGlow.mcObj1 Lnet/minecraft/class_310;
      // 0d5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0d8: invokevirtual net/minecraft/class_1542.method_5858 (Lnet/minecraft/class_1297;)D
      // 0db: aload 3
      // 0dc: ifnull 0ff
      // 0df: goto 0e6
      // 0e2: invokestatic sakura/module/ItemGlow.fn2 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0e5: athrow
      // 0e6: dload 4
      // 0e8: dcmpl
      // 0e9: ifgt 1e2
      // 0ec: goto 0f3
      // 0ef: invokestatic sakura/module/ItemGlow.fn2 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0f2: athrow
      // 0f3: aload 19
      // 0f5: invokevirtual net/minecraft/class_1542.method_23317 ()D
      // 0f8: goto 0ff
      // 0fb: invokestatic sakura/module/ItemGlow.fn2 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0fe: athrow
      // 0ff: dstore 20
      // 101: aload 19
      // 103: invokevirtual net/minecraft/class_1542.method_23318 ()D
      // 106: dstore 22
      // 108: aload 19
      // 10a: invokevirtual net/minecraft/class_1542.method_23321 ()D
      // 10d: dstore 24
      // 10f: dload 22
      // 111: ldc2_w 0.25
      // 114: dadd
      // 115: fload 15
      // 117: f2d
      // 118: ldc2_w 2.5
      // 11b: dmul
      // 11c: iload 17
      // 11e: i2d
      // 11f: dadd
      // 120: invokestatic java/lang/Math.sin (D)D
      // 123: ldc2_w 0.05
      // 126: dmul
      // 127: dadd
      // 128: dstore 26
      // 12a: aload 0
      // 12b: aload 19
      // 12d: iload 17
      // 12f: i2f
      // 130: ldc 0.2
      // 132: fmul
      // 133: invokevirtual sakura/module/ItemGlow.fn1 (Lnet/minecraft/class_1542;F)I
      // 136: istore 28
      // 138: aload 0
      // 139: getfield sakura/module/ItemGlow.field2 Lsakura/event/EventHelper2;
      // 13c: invokevirtual sakura/event/EventHelper2.fn705 ()Z
      // 13f: aload 3
      // 140: ifnull 18b
      // 143: ifeq 184
      // 146: goto 14d
      // 149: invokestatic sakura/module/ItemGlow.fn2 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 14c: athrow
      // 14d: ldc 0.8
      // 14f: ldc 0.2
      // 151: fload 15
      // 153: ldc 3.0
      // 155: fmul
      // 156: f2d
      // 157: iload 17
      // 159: i2d
      // 15a: ldc2_w 1.7
      // 15d: dmul
      // 15e: dadd
      // 15f: invokestatic java/lang/Math.sin (D)D
      // 162: d2f
      // 163: fmul
      // 164: fadd
      // 165: fstore 29
      // 167: getstatic sakura/net/NetEnum2.field1 Lsakura/net/NetEnum2;
      // 16a: dload 20
      // 16c: dload 26
      // 16e: dload 24
      // 170: ldc 0.9
      // 172: fload 29
      // 174: fmul
      // 175: fconst_0
      // 176: iload 28
      // 178: fload 16
      // 17a: ldc 0.55
      // 17c: fmul
      // 17d: invokestatic sakura/util/UtilHelper3_2.fn2 (IF)I
      // 180: bipush 1
      // 181: invokestatic sakura/net/WorldFxRenderer.fn2 (Lsakura/net/NetEnum2;DDDFFIZ)V
      // 184: aload 0
      // 185: getfield sakura/module/ItemGlow.field1 Lsakura/event/EventHelper2;
      // 188: invokevirtual sakura/event/EventHelper2.fn705 ()Z
      // 18b: ifeq 1df
      // 18e: dload 20
      // 190: ldc2_w 0.2
      // 193: dsub
      // 194: dload 22
      // 196: dload 24
      // 198: ldc2_w 0.2
      // 19b: dsub
      // 19c: dload 20
      // 19e: ldc2_w 0.2
      // 1a1: dadd
      // 1a2: dload 22
      // 1a4: ldc2_w 0.45
      // 1a7: dadd
      // 1a8: dload 24
      // 1aa: ldc2_w 0.2
      // 1ad: dadd
      // 1ae: iload 28
      // 1b0: fload 16
      // 1b2: ldc_w 0.4
      // 1b5: fmul
      // 1b6: invokestatic sakura/util/UtilHelper3_2.fn2 (IF)I
      // 1b9: iload 28
      // 1bb: fload 16
      // 1bd: ldc_w 0.3
      // 1c0: fmul
      // 1c1: invokestatic sakura/util/UtilHelper3_2.fn2 (IF)I
      // 1c4: iload 28
      // 1c6: bipush -1
      // 1c7: ldc_w 0.4
      // 1ca: invokestatic sakura/util/UtilHelper3_2.fn1 (IIF)I
      // 1cd: fload 16
      // 1cf: invokestatic sakura/util/UtilHelper3_2.fn2 (IF)I
      // 1d2: ldc_w 0.02
      // 1d5: invokestatic sakura/net/WorldFxRenderer.fn1 (DDDDDDIIIF)V
      // 1d8: goto 1df
      // 1db: invokestatic sakura/module/ItemGlow.fn2 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 1de: athrow
      // 1df: iinc 17 1
      // 1e2: aload 3
      // 1e3: ifnonnull 0b6
      // 1e6: aload 0
      // 1e7: iload 17
      // 1e9: putfield sakura/module/ItemGlow.intVal1 I
      // 1ec: return
   }

   private int fn1(class_1542 param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 03: astore 3
      // 04: aload 0
      // 05: getfield sakura/module/ItemGlow.field3 Lsakura/event/EventHelper2;
      // 08: invokevirtual sakura/event/EventHelper2.fn705 ()Z
      // 0b: aload 3
      // 0c: ifnull 5c
      // 0f: ifeq 54
      // 12: goto 19
      // 15: invokestatic sakura/module/ItemGlow.fn2 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 18: athrow
      // 19: invokestatic sakura/util/UtilHelper3.fn28 ()Z
      // 1c: aload 3
      // 1d: ifnull 5c
      // 20: goto 27
      // 23: invokestatic sakura/module/ItemGlow.fn2 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 26: athrow
      // 27: ifne 54
      // 2a: goto 31
      // 2d: invokestatic sakura/module/ItemGlow.fn2 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 30: athrow
      // 31: aload 1
      // 32: invokevirtual net/minecraft/class_1542.method_6983 ()Lnet/minecraft/class_1799;
      // 35: invokevirtual net/minecraft/class_1799.method_7932 ()Lnet/minecraft/class_1814;
      // 38: invokevirtual net/minecraft/class_1814.method_58413 ()Lnet/minecraft/class_124;
      // 3b: invokevirtual net/minecraft/class_124.method_532 ()Ljava/lang/Integer;
      // 3e: astore 4
      // 40: aload 4
      // 42: ifnull 4f
      // 45: ldc_w -16777216
      // 48: aload 4
      // 4a: invokevirtual java/lang/Integer.intValue ()I
      // 4d: ior
      // 4e: ireturn
      // 4f: goto 54
      // 52: astore 4
      // 54: aload 0
      // 55: getfield sakura/module/ItemGlow.field6 Lsakura/event/ColorSetting;
      // 58: fload 2
      // 59: invokevirtual sakura/event/ColorSetting.fn50 (F)I
      // 5c: ireturn
      return 0;
   }

   private static RuntimeException fn2(RuntimeException var0) {
      return var0;
   }
}
