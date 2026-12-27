package sakura.screen;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import sakura.module.ModuleHelper86;
import sakura.module.ModuleRecord3;

public final class TexturePackEditor {
   public ScreenEnum2 field1;
   public TexturePackProject field2;
   public final Map<String, ModuleHelper86> map1;
   public final List<Integer> list1;
   public final List<Integer> list2;
   public final Map<String, List<Integer>> map2;
   public final LinkedHashSet<String> field3;
   public String str1;
   public int intVal1;
   public int intVal2;
   public int intVal3;
   public int intVal4;
   public int intVal5;
   public boolean flag1;
   public boolean flag2;
   public boolean flag3;
   public int intVal6;
   public int intVal7;
   public int intVal8;
   public int intVal9;
   public int intVal10;
   public int intVal11;
   public int intVal12;
   public int intVal13;
   public int[] arr1;
   public int[] arr2;
   public int intVal14;
   public int intVal15;
   public long longVal1;
   public boolean flag4;
   public final Deque<ModuleRecord3> field4;
   public final Deque<ModuleRecord3> field5;
   private static final long longVal2;

   public TexturePackEditor() {
      this.field1 = ScreenEnum2.field1;
      this.field2 = new TexturePackProject();
      this.map1 = new HashMap<>();
      this.list1 = new ArrayList<>();
      this.list2 = new ArrayList<>();
      this.map2 = new LinkedHashMap<>();
      this.field3 = new LinkedHashSet<>();
      this.str1 = "";
      this.intVal1 = -1081170;
      this.intVal2 = -11521465;
      this.intVal3 = 1;
      this.intVal4 = 255;
      this.intVal5 = 32;
      this.field4 = new ArrayDeque<>();
      this.field5 = new ArrayDeque<>();
   }

   public ModuleHelper86 fn43(String var1) {
      return this.field2.map1.getOrDefault(var1, this.map1.get(var1));
   }

   public ModuleHelper86 fn416() {
      return this.fn43(this.str1);
   }

   public void fn44(String var1) {
      this.str1 = var1;
      this.field3.clear();
      this.flag3 = false;
      this.arr2 = null;
      this.longVal1++;
   }

   public void fn1(TexturePackProject var1) {
      this.field2 = var1;
      this.field4.clear();
      this.field5.clear();
      this.flag4 = false;
      this.fn44(this.str1);
   }

   public void fn44(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/screen/ClassicClickGuiScreen.fn366 ()I
      // 03: istore 2
      // 04: aload 0
      // 05: iload 2
      // 06: ifeq 27
      // 09: getfield sakura/screen/TexturePackEditor.intVal1 I
      // 0c: iload 1
      // 0d: if_icmpeq 2b
      // 10: goto 17
      // 13: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 16: athrow
      // 17: aload 0
      // 18: aload 0
      // 19: getfield sakura/screen/TexturePackEditor.intVal1 I
      // 1c: putfield sakura/screen/TexturePackEditor.intVal2 I
      // 1f: aload 0
      // 20: goto 27
      // 23: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 26: athrow
      // 27: iload 1
      // 28: putfield sakura/screen/TexturePackEditor.intVal1 I
      // 2b: return
   }

   public void fn417() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/screen/ClassicClickGuiScreen.fn365 ()I
      // 03: aload 0
      // 04: getfield sakura/screen/TexturePackEditor.list1 Ljava/util/List;
      // 07: aload 0
      // 08: getfield sakura/screen/TexturePackEditor.intVal1 I
      // 0b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 13: pop
      // 14: aload 0
      // 15: getfield sakura/screen/TexturePackEditor.list1 Ljava/util/List;
      // 18: aload 0
      // 19: getfield sakura/screen/TexturePackEditor.intVal1 I
      // 1c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f: invokeinterface java/util/List.addFirst (Ljava/lang/Object;)V 2
      // 24: istore 1
      // 25: aload 0
      // 26: getfield sakura/screen/TexturePackEditor.list1 Ljava/util/List;
      // 29: iload 1
      // 2a: ifne 4e
      // 2d: invokeinterface java/util/List.size ()I 1
      // 32: bipush 14
      // 34: if_icmple 4f
      // 37: goto 3e
      // 3a: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 3d: athrow
      // 3e: aload 0
      // 3f: getfield sakura/screen/TexturePackEditor.list1 Ljava/util/List;
      // 42: invokeinterface java/util/List.removeLast ()Ljava/lang/Object; 1
      // 47: goto 4e
      // 4a: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 4d: athrow
      // 4e: pop
      // 4f: return
   }

   public ModuleRecord3 fn1(String param1, Collection<String> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/screen/ClassicClickGuiScreen.fn366 ()I
      // 03: new java/util/LinkedHashMap
      // 06: dup
      // 07: invokespecial java/util/LinkedHashMap.<init> ()V
      // 0a: astore 4
      // 0c: istore 3
      // 0d: bipush 0
      // 0e: istore 5
      // 10: aload 2
      // 11: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 16: astore 6
      // 18: aload 6
      // 1a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1f: ifeq 8f
      // 22: aload 6
      // 24: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 29: checkcast java/lang/String
      // 2c: astore 7
      // 2e: aload 0
      // 2f: getfield sakura/screen/TexturePackEditor.field2 Lsakura/screen/TexturePackProject;
      // 32: getfield sakura/screen/TexturePackProject.map1 Ljava/util/Map;
      // 35: aload 7
      // 37: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 3c: checkcast sakura/module/ModuleHelper86
      // 3f: astore 8
      // 41: aload 4
      // 43: aload 7
      // 45: aload 8
      // 47: iload 3
      // 48: ifeq 5f
      // 4b: ifnonnull 5d
      // 4e: goto 55
      // 51: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 54: athrow
      // 55: aconst_null
      // 56: goto 62
      // 59: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 5c: athrow
      // 5d: aload 8
      // 5f: invokevirtual sakura/module/ModuleHelper86.fn459 ()Lsakura/module/ModuleHelper86;
      // 62: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 67: pop
      // 68: iload 5
      // 6a: aload 8
      // 6c: iload 3
      // 6d: ifeq 85
      // 70: ifnonnull 83
      // 73: goto 7a
      // 76: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 79: athrow
      // 7a: bipush 64
      // 7c: goto 88
      // 7f: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 82: athrow
      // 83: aload 8
      // 85: invokevirtual sakura/module/ModuleHelper86.fn461 ()I
      // 88: iadd
      // 89: istore 5
      // 8b: iload 3
      // 8c: ifne 18
      // 8f: new sakura/module/ModuleRecord3
      // 92: dup
      // 93: aload 1
      // 94: aload 4
      // 96: iload 5
      // 98: invokespecial sakura/module/ModuleRecord3.<init> (Ljava/lang/String;Ljava/util/Map;I)V
      // 9b: areturn
      return null;
   }

   public void fn418() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/screen/ClassicClickGuiScreen.fn365 ()I
      // 03: lconst_0
      // 04: lstore 2
      // 05: istore 1
      // 06: aload 0
      // 07: getfield sakura/screen/TexturePackEditor.field4 Ljava/util/Deque;
      // 0a: aload 0
      // 0b: getfield sakura/screen/TexturePackEditor.field5 Ljava/util/Deque;
      // 0e: invokestatic java/util/List.of (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
      // 11: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 16: astore 4
      // 18: aload 4
      // 1a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1f: ifeq 66
      // 22: aload 4
      // 24: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 29: checkcast java/util/Deque
      // 2c: astore 5
      // 2e: aload 5
      // 30: iload 1
      // 31: ifne b9
      // 34: invokeinterface java/util/Deque.iterator ()Ljava/util/Iterator; 1
      // 39: astore 6
      // 3b: aload 6
      // 3d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 42: ifeq 62
      // 45: aload 6
      // 47: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 4c: checkcast sakura/module/ModuleRecord3
      // 4f: astore 7
      // 51: lload 2
      // 52: aload 7
      // 54: getfield sakura/module/ModuleRecord3.intVal1 I
      // 57: i2l
      // 58: ladd
      // 59: lstore 2
      // 5a: iload 1
      // 5b: ifne 18
      // 5e: iload 1
      // 5f: ifeq 3b
      // 62: iload 1
      // 63: ifeq 18
      // 66: lload 2
      // 67: aload 0
      // 68: getfield sakura/screen/TexturePackEditor.intVal5 I
      // 6b: i2l
      // 6c: getstatic sakura/screen/TexturePackEditor.longVal2 J
      // 6f: lmul
      // 70: lcmp
      // 71: ifgt a3
      // 74: aload 0
      // 75: getfield sakura/screen/TexturePackEditor.field4 Ljava/util/Deque;
      // 78: invokeinterface java/util/Deque.size ()I 1
      // 7d: aload 0
      // 7e: getfield sakura/screen/TexturePackEditor.field5 Ljava/util/Deque;
      // 81: invokeinterface java/util/Deque.size ()I 1
      // 86: iadd
      // 87: sipush 512
      // 8a: iload 1
      // 8b: ifne c7
      // 8e: iload 1
      // 8f: ifne c7
      // 92: goto 99
      // 95: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 98: athrow
      // 99: if_icmple f0
      // 9c: goto a3
      // 9f: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // a2: athrow
      // a3: aload 0
      // a4: iload 1
      // a5: ifne d6
      // a8: goto af
      // ab: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // ae: athrow
      // af: getfield sakura/screen/TexturePackEditor.field4 Ljava/util/Deque;
      // b2: goto b9
      // b5: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // b8: athrow
      // b9: invokeinterface java/util/Deque.size ()I 1
      // be: aload 0
      // bf: getfield sakura/screen/TexturePackEditor.field5 Ljava/util/Deque;
      // c2: invokeinterface java/util/Deque.size ()I 1
      // c7: if_icmplt d5
      // ca: aload 0
      // cb: getfield sakura/screen/TexturePackEditor.field4 Ljava/util/Deque;
      // ce: goto d9
      // d1: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // d4: athrow
      // d5: aload 0
      // d6: getfield sakura/screen/TexturePackEditor.field5 Ljava/util/Deque;
      // d9: astore 4
      // db: lload 2
      // dc: aload 4
      // de: invokeinterface java/util/Deque.removeLast ()Ljava/lang/Object; 1
      // e3: checkcast sakura/module/ModuleRecord3
      // e6: getfield sakura/module/ModuleRecord3.intVal1 I
      // e9: i2l
      // ea: lsub
      // eb: lstore 2
      // ec: iload 1
      // ed: ifeq 66
      // f0: return
   }

   public void fn13(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/screen/ClassicClickGuiScreen.fn365 ()I
      // 03: istore 2
      // 04: iload 1
      // 05: ifeq 13
      // 08: aload 0
      // 09: getfield sakura/screen/TexturePackEditor.field4 Ljava/util/Deque;
      // 0c: goto 17
      // 0f: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 12: athrow
      // 13: aload 0
      // 14: getfield sakura/screen/TexturePackEditor.field5 Ljava/util/Deque;
      // 17: astore 3
      // 18: iload 1
      // 19: ifeq 27
      // 1c: aload 0
      // 1d: getfield sakura/screen/TexturePackEditor.field5 Ljava/util/Deque;
      // 20: goto 2b
      // 23: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 26: athrow
      // 27: aload 0
      // 28: getfield sakura/screen/TexturePackEditor.field4 Ljava/util/Deque;
      // 2b: astore 4
      // 2d: aload 3
      // 2e: iload 2
      // 2f: ifne 4c
      // 32: invokeinterface java/util/Deque.isEmpty ()Z 1
      // 37: ifeq 46
      // 3a: goto 41
      // 3d: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 40: athrow
      // 41: return
      // 42: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 45: athrow
      // 46: aload 3
      // 47: invokeinterface java/util/Deque.pop ()Ljava/lang/Object; 1
      // 4c: checkcast sakura/module/ModuleRecord3
      // 4f: astore 5
      // 51: aload 4
      // 53: aload 0
      // 54: aload 5
      // 56: getfield sakura/module/ModuleRecord3.str1 Ljava/lang/String;
      // 59: aload 5
      // 5b: getfield sakura/module/ModuleRecord3.map1 Ljava/util/Map;
      // 5e: invokeinterface java/util/Map.keySet ()Ljava/util/Set; 1
      // 63: invokevirtual sakura/screen/TexturePackEditor.fn1 (Ljava/lang/String;Ljava/util/Collection;)Lsakura/module/ModuleRecord3;
      // 66: invokeinterface java/util/Deque.push (Ljava/lang/Object;)V 2
      // 6b: aload 5
      // 6d: getfield sakura/module/ModuleRecord3.map1 Ljava/util/Map;
      // 70: aload 0
      // 71: invokedynamic accept (Lsakura/screen/TexturePackEditor;)Ljava/util/function/BiConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)V, sakura/screen/TexturePackEditor.fn1 (Ljava/lang/String;Lsakura/module/ModuleHelper86;)V, (Ljava/lang/String;Lsakura/module/ModuleHelper86;)V ]
      // 76: invokeinterface java/util/Map.forEach (Ljava/util/function/BiConsumer;)V 2
      // 7b: aload 0
      // 7c: aload 5
      // 7e: getfield sakura/module/ModuleRecord3.str1 Ljava/lang/String;
      // 81: invokevirtual sakura/screen/TexturePackEditor.fn44 (Ljava/lang/String;)V
      // 84: aload 0
      // 85: dup
      // 86: getfield sakura/screen/TexturePackEditor.longVal1 J
      // 89: lconst_1
      // 8a: ladd
      // 8b: putfield sakura/screen/TexturePackEditor.longVal1 J
      // 8e: aload 0
      // 8f: bipush 1
      // 90: putfield sakura/screen/TexturePackEditor.flag4 Z
      // 93: aload 0
      // 94: invokevirtual sakura/screen/TexturePackEditor.fn418 ()V
      // 97: return
   }

   public void fn419() {
      LinkedHashSet var1 = new LinkedHashSet<>(this.field3);
      var1.add(this.str1);
      this.field4.push(this.fn1(this.str1, var1));
      this.field5.clear();
      this.fn418();
   }

   public ModuleHelper86 fn420() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/screen/ClassicClickGuiScreen.fn366 ()I
      // 03: istore 1
      // 04: aload 0
      // 05: iload 1
      // 06: ifeq 2a
      // 09: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 0c: ifnonnull 25
      // 0f: goto 16
      // 12: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 15: athrow
      // 16: new java/lang/IllegalStateException
      // 19: dup
      // 1a: ldc_w "Still loading this texture"
      // 1d: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 20: athrow
      // 21: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 24: athrow
      // 25: aload 0
      // 26: invokevirtual sakura/screen/TexturePackEditor.fn419 ()V
      // 29: aload 0
      // 2a: iload 1
      // 2b: ifeq 67
      // 2e: getfield sakura/screen/TexturePackEditor.field2 Lsakura/screen/TexturePackProject;
      // 31: getfield sakura/screen/TexturePackProject.map1 Ljava/util/Map;
      // 34: aload 0
      // 35: getfield sakura/screen/TexturePackEditor.str1 Ljava/lang/String;
      // 38: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 3d: ifne 66
      // 40: goto 47
      // 43: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 46: athrow
      // 47: aload 0
      // 48: getfield sakura/screen/TexturePackEditor.field2 Lsakura/screen/TexturePackProject;
      // 4b: getfield sakura/screen/TexturePackProject.map1 Ljava/util/Map;
      // 4e: aload 0
      // 4f: getfield sakura/screen/TexturePackEditor.str1 Ljava/lang/String;
      // 52: aload 0
      // 53: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 56: invokevirtual sakura/module/ModuleHelper86.fn459 ()Lsakura/module/ModuleHelper86;
      // 59: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 5e: pop
      // 5f: goto 66
      // 62: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 65: athrow
      // 66: aload 0
      // 67: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 6a: areturn
      return null;
   }

   public void fn421() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/screen/ClassicClickGuiScreen.fn365 ()I
      // 03: aload 0
      // 04: getfield sakura/screen/TexturePackEditor.field3 Ljava/util/LinkedHashSet;
      // 07: invokevirtual java/util/LinkedHashSet.iterator ()Ljava/util/Iterator;
      // 0a: astore 2
      // 0b: istore 1
      // 0c: aload 2
      // 0d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 12: ifeq 60
      // 15: aload 2
      // 16: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1b: checkcast java/lang/String
      // 1e: astore 3
      // 1f: aload 3
      // 20: iload 1
      // 21: ifne 5b
      // 24: aload 0
      // 25: getfield sakura/screen/TexturePackEditor.str1 Ljava/lang/String;
      // 28: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 2b: iload 1
      // 2c: ifne 72
      // 2f: goto 36
      // 32: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 35: athrow
      // 36: ifne 5c
      // 39: goto 40
      // 3c: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 3f: athrow
      // 40: aload 0
      // 41: getfield sakura/screen/TexturePackEditor.field2 Lsakura/screen/TexturePackProject;
      // 44: getfield sakura/screen/TexturePackProject.map1 Ljava/util/Map;
      // 47: aload 3
      // 48: aload 0
      // 49: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 4c: invokevirtual sakura/module/ModuleHelper86.fn459 ()Lsakura/module/ModuleHelper86;
      // 4f: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 54: goto 5b
      // 57: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 5a: athrow
      // 5b: pop
      // 5c: iload 1
      // 5d: ifeq 0c
      // 60: aload 0
      // 61: iload 1
      // 62: ifne a9
      // 65: getfield sakura/screen/TexturePackEditor.field2 Lsakura/screen/TexturePackProject;
      // 68: invokevirtual sakura/screen/TexturePackProject.fn445 ()I
      // 6b: goto 72
      // 6e: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 71: athrow
      // 72: ldc_w 8388608
      // 75: if_icmpgt 9c
      // 78: aload 0
      // 79: iload 1
      // 7a: ifne c2
      // 7d: goto 84
      // 80: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 83: athrow
      // 84: getfield sakura/screen/TexturePackEditor.field2 Lsakura/screen/TexturePackProject;
      // 87: getfield sakura/screen/TexturePackProject.map1 Ljava/util/Map;
      // 8a: invokeinterface java/util/Map.size ()I 1
      // 8f: sipush 256
      // 92: if_icmple bc
      // 95: goto 9c
      // 98: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 9b: athrow
      // 9c: aload 0
      // 9d: bipush 1
      // 9e: invokevirtual sakura/screen/TexturePackEditor.fn13 (Z)V
      // a1: aload 0
      // a2: goto a9
      // a5: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // a8: athrow
      // a9: getfield sakura/screen/TexturePackEditor.field5 Ljava/util/Deque;
      // ac: invokeinterface java/util/Deque.clear ()V 1
      // b1: new java/lang/IllegalStateException
      // b4: dup
      // b5: ldc_w "Pack limit reached. Start another pack."
      // b8: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // bb: athrow
      // bc: aload 0
      // bd: bipush 1
      // be: putfield sakura/screen/TexturePackEditor.flag4 Z
      // c1: aload 0
      // c2: dup
      // c3: getfield sakura/screen/TexturePackEditor.longVal1 J
      // c6: lconst_1
      // c7: ladd
      // c8: putfield sakura/screen/TexturePackEditor.longVal1 J
      // cb: return
   }

   public void fn422() {
      this.fn419();
      int var10000 = ClassicClickGuiScreen.fn365();
      this.field2.map1.remove(this.str1);
      int var1 = var10000;
      Iterator var2 = this.field3.iterator();

      while (true) {
         if (var2.hasNext()) {
            String var3 = (String)var2.next();

            try {
               this.field2.map1.remove(var3);
               if (var1 != 0) {
                  break;
               }

               if (var1 == 0) {
                  continue;
               }
            } catch (IllegalStateException var4) {
               throw fn1(var4);
            }
         }

         this.flag3 = false;
         this.flag4 = true;
         this.longVal1++;
         break;
      }
   }

   public void fn4(String param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/screen/ClassicClickGuiScreen.fn366 ()I
      // 003: istore 3
      // 004: aload 0
      // 005: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 008: iload 3
      // 009: ifeq 01b
      // 00c: ifnonnull 017
      // 00f: goto 016
      // 012: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 015: athrow
      // 016: return
      // 017: aload 0
      // 018: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 01b: astore 4
      // 01d: aload 4
      // 01f: invokevirtual sakura/module/ModuleHelper86.fn458 ()Lsakura/module/ModuleHelper77;
      // 022: astore 5
      // 024: aload 4
      // 026: getfield sakura/module/ModuleHelper86.intVal3 I
      // 029: istore 6
      // 02b: aload 1
      // 02c: ldc_w "New"
      // 02f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 032: iload 3
      // 033: ifeq 06d
      // 036: ifne 05c
      // 039: goto 040
      // 03c: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 03f: athrow
      // 040: aload 1
      // 041: ldc_w "Clone"
      // 044: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 047: iload 3
      // 048: ifeq 093
      // 04b: goto 052
      // 04e: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 051: athrow
      // 052: ifeq 08c
      // 055: goto 05c
      // 058: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 05b: athrow
      // 05c: aload 4
      // 05e: getfield sakura/module/ModuleHelper86.list1 Ljava/util/List;
      // 061: invokeinterface java/util/List.size ()I 1
      // 066: goto 06d
      // 069: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 06c: athrow
      // 06d: iload 3
      // 06e: ifeq 093
      // 071: bipush 24
      // 073: if_icmplt 08c
      // 076: goto 07d
      // 079: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 07c: athrow
      // 07d: new java/lang/IllegalStateException
      // 080: dup
      // 081: ldc_w "Layer limit reached"
      // 084: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 087: athrow
      // 088: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 08b: athrow
      // 08c: aload 1
      // 08d: ldc_w "Merge"
      // 090: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 093: iload 3
      // 094: ifeq 0bf
      // 097: ifne 0bd
      // 09a: goto 0a1
      // 09d: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0a0: athrow
      // 0a1: aload 1
      // 0a2: ldc_w "Down"
      // 0a5: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0a8: iload 3
      // 0a9: ifeq 0db
      // 0ac: goto 0b3
      // 0af: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0b2: athrow
      // 0b3: ifeq 0cd
      // 0b6: goto 0bd
      // 0b9: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0bc: athrow
      // 0bd: iload 6
      // 0bf: iload 3
      // 0c0: ifeq 0db
      // 0c3: ifeq 148
      // 0c6: goto 0cd
      // 0c9: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0cc: athrow
      // 0cd: aload 1
      // 0ce: ldc_w "Up"
      // 0d1: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0d4: goto 0db
      // 0d7: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0da: athrow
      // 0db: iload 3
      // 0dc: ifeq 11a
      // 0df: ifeq 10c
      // 0e2: goto 0e9
      // 0e5: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0e8: athrow
      // 0e9: iload 6
      // 0eb: iload 3
      // 0ec: ifeq 11a
      // 0ef: goto 0f6
      // 0f2: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0f5: athrow
      // 0f6: aload 4
      // 0f8: getfield sakura/module/ModuleHelper86.list1 Ljava/util/List;
      // 0fb: invokeinterface java/util/List.size ()I 1
      // 100: bipush 1
      // 101: isub
      // 102: if_icmpeq 148
      // 105: goto 10c
      // 108: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 10b: athrow
      // 10c: aload 1
      // 10d: ldc_w "Delete"
      // 110: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 113: goto 11a
      // 116: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 119: athrow
      // 11a: iload 3
      // 11b: ifeq 152
      // 11e: ifeq 14d
      // 121: goto 128
      // 124: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 127: athrow
      // 128: aload 4
      // 12a: getfield sakura/module/ModuleHelper86.list1 Ljava/util/List;
      // 12d: invokeinterface java/util/List.size ()I 1
      // 132: iload 3
      // 133: ifeq 152
      // 136: goto 13d
      // 139: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 13c: athrow
      // 13d: bipush 1
      // 13e: if_icmpne 14d
      // 141: goto 148
      // 144: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 147: athrow
      // 148: return
      // 149: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 14c: athrow
      // 14d: aload 5
      // 14f: getfield sakura/module/ModuleHelper77.flag2 Z
      // 152: iload 3
      // 153: ifeq 1ab
      // 156: ifeq 199
      // 159: goto 160
      // 15c: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 15f: athrow
      // 160: ldc_w "Lock"
      // 163: ldc_w "New"
      // 166: ldc_w "Clone"
      // 169: ldc_w "Eye"
      // 16c: invokestatic java/util/List.of (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
      // 16f: aload 1
      // 170: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 175: iload 3
      // 176: ifeq 1ab
      // 179: goto 180
      // 17c: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 17f: athrow
      // 180: ifne 199
      // 183: goto 18a
      // 186: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 189: athrow
      // 18a: new java/lang/IllegalStateException
      // 18d: dup
      // 18e: ldc_w "Unlock this layer first"
      // 191: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 194: athrow
      // 195: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 198: athrow
      // 199: aload 1
      // 19a: iload 3
      // 19b: ifeq 237
      // 19e: ldc_w "Merge"
      // 1a1: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1a4: goto 1ab
      // 1a7: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1aa: athrow
      // 1ab: ifeq 229
      // 1ae: aload 4
      // 1b0: getfield sakura/module/ModuleHelper86.list1 Ljava/util/List;
      // 1b3: iload 6
      // 1b5: bipush 1
      // 1b6: isub
      // 1b7: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1bc: checkcast sakura/module/ModuleHelper77
      // 1bf: getfield sakura/module/ModuleHelper77.flag2 Z
      // 1c2: iload 3
      // 1c3: ifeq 1f2
      // 1c6: goto 1cd
      // 1c9: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1cc: athrow
      // 1cd: ifne 21a
      // 1d0: goto 1d7
      // 1d3: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1d6: athrow
      // 1d7: aload 4
      // 1d9: getfield sakura/module/ModuleHelper86.list1 Ljava/util/List;
      // 1dc: iload 6
      // 1de: bipush 1
      // 1df: isub
      // 1e0: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1e5: checkcast sakura/module/ModuleHelper77
      // 1e8: getfield sakura/module/ModuleHelper77.flag1 Z
      // 1eb: goto 1f2
      // 1ee: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1f1: athrow
      // 1f2: iload 3
      // 1f3: ifeq 217
      // 1f6: ifeq 21a
      // 1f9: goto 200
      // 1fc: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1ff: athrow
      // 200: aload 5
      // 202: iload 3
      // 203: ifeq 234
      // 206: goto 20d
      // 209: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 20c: athrow
      // 20d: getfield sakura/module/ModuleHelper77.flag1 Z
      // 210: goto 217
      // 213: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 216: athrow
      // 217: ifne 229
      // 21a: new java/lang/IllegalStateException
      // 21d: dup
      // 21e: ldc_w "Show and unlock both layers"
      // 221: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 224: athrow
      // 225: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 228: athrow
      // 229: aload 0
      // 22a: invokevirtual sakura/screen/TexturePackEditor.fn420 ()Lsakura/module/ModuleHelper86;
      // 22d: astore 4
      // 22f: aload 4
      // 231: invokevirtual sakura/module/ModuleHelper86.fn458 ()Lsakura/module/ModuleHelper77;
      // 234: astore 5
      // 236: aload 1
      // 237: astore 7
      // 239: bipush -1
      // 23a: istore 8
      // 23c: aload 7
      // 23e: invokevirtual java/lang/String.hashCode ()I
      // 241: iload 3
      // 242: ifeq 40e
      // 245: lookupswitch 455 10 2747 167 70161 311 78208 95 2136258 203 2373963 275 2420395 348 65203517 131 74232856 422 397447147 385 2043376075 239
      // 2a0: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2a3: athrow
      // 2a4: aload 7
      // 2a6: ldc_w "New"
      // 2a9: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 2ac: iload 3
      // 2ad: ifeq 40e
      // 2b0: goto 2b7
      // 2b3: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2b6: athrow
      // 2b7: ifeq 40c
      // 2ba: goto 2c1
      // 2bd: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2c0: athrow
      // 2c1: bipush 0
      // 2c2: istore 8
      // 2c4: iload 3
      // 2c5: ifne 40c
      // 2c8: aload 7
      // 2ca: ldc_w "Clone"
      // 2cd: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 2d0: iload 3
      // 2d1: ifeq 40e
      // 2d4: goto 2db
      // 2d7: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2da: athrow
      // 2db: ifeq 40c
      // 2de: goto 2e5
      // 2e1: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2e4: athrow
      // 2e5: bipush 1
      // 2e6: istore 8
      // 2e8: iload 3
      // 2e9: ifne 40c
      // 2ec: aload 7
      // 2ee: ldc_w "Up"
      // 2f1: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 2f4: iload 3
      // 2f5: ifeq 40e
      // 2f8: goto 2ff
      // 2fb: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2fe: athrow
      // 2ff: ifeq 40c
      // 302: goto 309
      // 305: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 308: athrow
      // 309: bipush 2
      // 30a: istore 8
      // 30c: iload 3
      // 30d: ifne 40c
      // 310: aload 7
      // 312: ldc_w "Down"
      // 315: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 318: iload 3
      // 319: ifeq 40e
      // 31c: goto 323
      // 31f: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 322: athrow
      // 323: ifeq 40c
      // 326: goto 32d
      // 329: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 32c: athrow
      // 32d: bipush 3
      // 32e: istore 8
      // 330: iload 3
      // 331: ifne 40c
      // 334: aload 7
      // 336: ldc_w "Delete"
      // 339: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 33c: iload 3
      // 33d: ifeq 40e
      // 340: goto 347
      // 343: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 346: athrow
      // 347: ifeq 40c
      // 34a: goto 351
      // 34d: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 350: athrow
      // 351: bipush 4
      // 352: istore 8
      // 354: iload 3
      // 355: ifne 40c
      // 358: aload 7
      // 35a: ldc_w "Lock"
      // 35d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 360: iload 3
      // 361: ifeq 40e
      // 364: goto 36b
      // 367: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 36a: athrow
      // 36b: ifeq 40c
      // 36e: goto 375
      // 371: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 374: athrow
      // 375: bipush 5
      // 376: istore 8
      // 378: iload 3
      // 379: ifne 40c
      // 37c: aload 7
      // 37e: ldc_w "Eye"
      // 381: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 384: iload 3
      // 385: ifeq 40e
      // 388: goto 38f
      // 38b: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 38e: athrow
      // 38f: ifeq 40c
      // 392: goto 399
      // 395: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 398: athrow
      // 399: bipush 6
      // 39b: istore 8
      // 39d: iload 3
      // 39e: ifne 40c
      // 3a1: aload 7
      // 3a3: ldc_w "Name"
      // 3a6: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 3a9: iload 3
      // 3aa: ifeq 40e
      // 3ad: goto 3b4
      // 3b0: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 3b3: athrow
      // 3b4: ifeq 40c
      // 3b7: goto 3be
      // 3ba: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 3bd: athrow
      // 3be: bipush 7
      // 3c0: istore 8
      // 3c2: iload 3
      // 3c3: ifne 40c
      // 3c6: aload 7
      // 3c8: ldc_w "Opacity"
      // 3cb: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 3ce: iload 3
      // 3cf: ifeq 40e
      // 3d2: goto 3d9
      // 3d5: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 3d8: athrow
      // 3d9: ifeq 40c
      // 3dc: goto 3e3
      // 3df: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 3e2: athrow
      // 3e3: bipush 8
      // 3e5: istore 8
      // 3e7: iload 3
      // 3e8: ifne 40c
      // 3eb: aload 7
      // 3ed: ldc_w "Merge"
      // 3f0: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 3f3: iload 3
      // 3f4: ifeq 40e
      // 3f7: goto 3fe
      // 3fa: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 3fd: athrow
      // 3fe: ifeq 40c
      // 401: goto 408
      // 404: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 407: athrow
      // 408: bipush 9
      // 40a: istore 8
      // 40c: iload 8
      // 40e: iload 3
      // 40f: ifeq 45a
      // 412: tableswitch 504 0 9 58 58 164 164 226 263 303 343 360 380
      // 448: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 44b: athrow
      // 44c: aload 1
      // 44d: ldc_w "New"
      // 450: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 453: goto 45a
      // 456: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 459: athrow
      // 45a: ifeq 48d
      // 45d: new sakura/module/ModuleHelper77
      // 460: dup
      // 461: aload 4
      // 463: getfield sakura/module/ModuleHelper86.list1 Ljava/util/List;
      // 466: invokeinterface java/util/List.size ()I 1
      // 46b: bipush 1
      // 46c: iadd
      // 46d: ldc_w "Layer "
      // 470: swap
      // 471: invokedynamic makeConcatWithConstants (Ljava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 476: aload 4
      // 478: getfield sakura/module/ModuleHelper86.intVal1 I
      // 47b: aload 4
      // 47d: getfield sakura/module/ModuleHelper86.intVal2 I
      // 480: imul
      // 481: newarray 10
      // 483: invokespecial sakura/module/ModuleHelper77.<init> (Ljava/lang/String;[I)V
      // 486: goto 492
      // 489: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 48c: athrow
      // 48d: aload 5
      // 48f: invokevirtual sakura/module/ModuleHelper77.fn425 ()Lsakura/module/ModuleHelper77;
      // 492: astore 9
      // 494: aload 9
      // 496: bipush 0
      // 497: putfield sakura/module/ModuleHelper77.flag2 Z
      // 49a: aload 4
      // 49c: getfield sakura/module/ModuleHelper86.list1 Ljava/util/List;
      // 49f: aload 4
      // 4a1: dup
      // 4a2: getfield sakura/module/ModuleHelper86.intVal3 I
      // 4a5: bipush 1
      // 4a6: iadd
      // 4a7: dup_x1
      // 4a8: putfield sakura/module/ModuleHelper86.intVal3 I
      // 4ab: aload 9
      // 4ad: invokeinterface java/util/List.add (ILjava/lang/Object;)V 3
      // 4b2: iload 3
      // 4b3: ifne 60a
      // 4b6: aload 4
      // 4b8: dup
      // 4b9: getfield sakura/module/ModuleHelper86.intVal3 I
      // 4bc: aload 1
      // 4bd: ldc_w "Up"
      // 4c0: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 4c3: iload 3
      // 4c4: ifeq 4d9
      // 4c7: goto 4ce
      // 4ca: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 4cd: athrow
      // 4ce: ifeq 4dc
      // 4d1: goto 4d8
      // 4d4: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 4d7: athrow
      // 4d8: bipush 1
      // 4d9: goto 4dd
      // 4dc: bipush -1
      // 4dd: iadd
      // 4de: putfield sakura/module/ModuleHelper86.intVal3 I
      // 4e1: aload 4
      // 4e3: getfield sakura/module/ModuleHelper86.list1 Ljava/util/List;
      // 4e6: iload 6
      // 4e8: aload 4
      // 4ea: getfield sakura/module/ModuleHelper86.intVal3 I
      // 4ed: invokestatic java/util/Collections.swap (Ljava/util/List;II)V
      // 4f0: iload 3
      // 4f1: ifne 60a
      // 4f4: aload 4
      // 4f6: getfield sakura/module/ModuleHelper86.list1 Ljava/util/List;
      // 4f9: iload 6
      // 4fb: invokeinterface java/util/List.remove (I)Ljava/lang/Object; 2
      // 500: pop
      // 501: aload 4
      // 503: bipush 0
      // 504: iload 6
      // 506: bipush 1
      // 507: isub
      // 508: invokestatic java/lang/Math.max (II)I
      // 50b: putfield sakura/module/ModuleHelper86.intVal3 I
      // 50e: iload 3
      // 50f: ifne 60a
      // 512: goto 519
      // 515: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 518: athrow
      // 519: aload 5
      // 51b: aload 5
      // 51d: getfield sakura/module/ModuleHelper77.flag2 Z
      // 520: iload 3
      // 521: ifeq 536
      // 524: goto 52b
      // 527: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 52a: athrow
      // 52b: ifne 539
      // 52e: goto 535
      // 531: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 534: athrow
      // 535: bipush 1
      // 536: goto 53a
      // 539: bipush 0
      // 53a: putfield sakura/module/ModuleHelper77.flag2 Z
      // 53d: iload 3
      // 53e: ifne 60a
      // 541: aload 5
      // 543: aload 5
      // 545: getfield sakura/module/ModuleHelper77.flag1 Z
      // 548: iload 3
      // 549: ifeq 55e
      // 54c: goto 553
      // 54f: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 552: athrow
      // 553: ifne 561
      // 556: goto 55d
      // 559: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 55c: athrow
      // 55d: bipush 1
      // 55e: goto 562
      // 561: bipush 0
      // 562: putfield sakura/module/ModuleHelper77.flag1 Z
      // 565: iload 3
      // 566: ifne 60a
      // 569: aload 5
      // 56b: aload 2
      // 56c: putfield sakura/module/ModuleHelper77.str1 Ljava/lang/String;
      // 56f: iload 3
      // 570: ifne 60a
      // 573: goto 57a
      // 576: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 579: athrow
      // 57a: aload 5
      // 57c: aload 2
      // 57d: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
      // 580: putfield sakura/module/ModuleHelper77.intVal1 I
      // 583: iload 3
      // 584: ifne 60a
      // 587: goto 58e
      // 58a: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 58d: athrow
      // 58e: aload 4
      // 590: getfield sakura/module/ModuleHelper86.list1 Ljava/util/List;
      // 593: iload 6
      // 595: bipush 1
      // 596: isub
      // 597: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 59c: checkcast sakura/module/ModuleHelper77
      // 59f: astore 9
      // 5a1: bipush 0
      // 5a2: istore 10
      // 5a4: iload 10
      // 5a6: aload 5
      // 5a8: getfield sakura/module/ModuleHelper77.arr1 [I
      // 5ab: arraylength
      // 5ac: if_icmpge 5ea
      // 5af: aload 9
      // 5b1: getfield sakura/module/ModuleHelper77.arr1 [I
      // 5b4: iload 10
      // 5b6: bipush 0
      // 5b7: aload 9
      // 5b9: getfield sakura/module/ModuleHelper77.arr1 [I
      // 5bc: iload 10
      // 5be: iaload
      // 5bf: aload 9
      // 5c1: getfield sakura/module/ModuleHelper77.intVal1 I
      // 5c4: invokestatic sakura/screen/TexturePackProject.fn6 (III)I
      // 5c7: aload 5
      // 5c9: getfield sakura/module/ModuleHelper77.arr1 [I
      // 5cc: iload 10
      // 5ce: iaload
      // 5cf: aload 5
      // 5d1: getfield sakura/module/ModuleHelper77.intVal1 I
      // 5d4: invokestatic sakura/screen/TexturePackProject.fn6 (III)I
      // 5d7: iastore
      // 5d8: iinc 10 1
      // 5db: iload 3
      // 5dc: ifeq 5ff
      // 5df: iload 3
      // 5e0: ifne 5a4
      // 5e3: goto 5ea
      // 5e6: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 5e9: athrow
      // 5ea: aload 9
      // 5ec: sipush 255
      // 5ef: putfield sakura/module/ModuleHelper77.intVal1 I
      // 5f2: aload 4
      // 5f4: getfield sakura/module/ModuleHelper86.list1 Ljava/util/List;
      // 5f7: iload 6
      // 5f9: invokeinterface java/util/List.remove (I)Ljava/lang/Object; 2
      // 5fe: pop
      // 5ff: aload 4
      // 601: dup
      // 602: getfield sakura/module/ModuleHelper86.intVal3 I
      // 605: bipush 1
      // 606: isub
      // 607: putfield sakura/module/ModuleHelper86.intVal3 I
      // 60a: aload 0
      // 60b: invokevirtual sakura/screen/TexturePackEditor.fn421 ()V
      // 60e: return
   }

   public void fn2(String param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/screen/ClassicClickGuiScreen.fn366 ()I
      // 003: istore 3
      // 004: aload 0
      // 005: invokevirtual sakura/screen/TexturePackEditor.fn423 ()Z
      // 008: iload 3
      // 009: ifeq 01e
      // 00c: ifne 017
      // 00f: goto 016
      // 012: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 015: athrow
      // 016: return
      // 017: aload 1
      // 018: ldc_w "Resize"
      // 01b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 01e: iload 3
      // 01f: ifeq 070
      // 022: ifne 048
      // 025: goto 02c
      // 028: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 02b: athrow
      // 02c: aload 1
      // 02d: ldc_w "Rotate"
      // 030: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 033: iload 3
      // 034: ifeq 070
      // 037: goto 03e
      // 03a: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 03d: athrow
      // 03e: ifeq 082
      // 041: goto 048
      // 044: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 047: athrow
      // 048: aload 0
      // 049: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 04c: iload 3
      // 04d: ifeq 086
      // 050: goto 057
      // 053: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 056: athrow
      // 057: getfield sakura/module/ModuleHelper86.list1 Ljava/util/List;
      // 05a: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 05f: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, sakura/screen/TexturePackEditor.fn1 (Lsakura/module/ModuleHelper77;)Z, (Lsakura/module/ModuleHelper77;)Z ]
      // 064: invokeinterface java/util/stream/Stream.anyMatch (Ljava/util/function/Predicate;)Z 2
      // 069: goto 070
      // 06c: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 06f: athrow
      // 070: ifeq 082
      // 073: new java/lang/IllegalStateException
      // 076: dup
      // 077: ldc_w "Unlock layers before resizing"
      // 07a: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 07d: athrow
      // 07e: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 081: athrow
      // 082: aload 0
      // 083: invokevirtual sakura/screen/TexturePackEditor.fn420 ()Lsakura/module/ModuleHelper86;
      // 086: astore 4
      // 088: aload 4
      // 08a: getfield sakura/module/ModuleHelper86.intVal1 I
      // 08d: istore 5
      // 08f: aload 4
      // 091: getfield sakura/module/ModuleHelper86.intVal2 I
      // 094: istore 6
      // 096: aload 1
      // 097: ldc_w "Resize"
      // 09a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 09d: iload 3
      // 09e: ifeq 0ca
      // 0a1: ifeq 0bc
      // 0a4: goto 0ab
      // 0a7: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0aa: athrow
      // 0ab: aload 4
      // 0ad: iload 2
      // 0ae: invokevirtual sakura/module/ModuleHelper86.fn49 (I)V
      // 0b1: iload 3
      // 0b2: ifne 272
      // 0b5: goto 0bc
      // 0b8: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0bb: athrow
      // 0bc: aload 1
      // 0bd: ldc_w "Clear"
      // 0c0: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0c3: goto 0ca
      // 0c6: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0c9: athrow
      // 0ca: iload 3
      // 0cb: ifeq 0fd
      // 0ce: ifeq 0ef
      // 0d1: goto 0d8
      // 0d4: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0d7: athrow
      // 0d8: aload 4
      // 0da: invokevirtual sakura/module/ModuleHelper86.fn458 ()Lsakura/module/ModuleHelper77;
      // 0dd: getfield sakura/module/ModuleHelper77.arr1 [I
      // 0e0: bipush 0
      // 0e1: invokestatic java/util/Arrays.fill ([II)V
      // 0e4: iload 3
      // 0e5: ifne 272
      // 0e8: goto 0ef
      // 0eb: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0ee: athrow
      // 0ef: aload 1
      // 0f0: ldc_w "Rotate"
      // 0f3: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0f6: goto 0fd
      // 0f9: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0fc: athrow
      // 0fd: ifeq 10c
      // 100: aload 4
      // 102: getfield sakura/module/ModuleHelper86.list1 Ljava/util/List;
      // 105: goto 114
      // 108: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 10b: athrow
      // 10c: aload 4
      // 10e: invokevirtual sakura/module/ModuleHelper86.fn458 ()Lsakura/module/ModuleHelper77;
      // 111: invokestatic java/util/List.of (Ljava/lang/Object;)Ljava/util/List;
      // 114: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 119: astore 7
      // 11b: aload 7
      // 11d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 122: ifeq 253
      // 125: aload 7
      // 127: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 12c: checkcast sakura/module/ModuleHelper77
      // 12f: astore 8
      // 131: aload 8
      // 133: getfield sakura/module/ModuleHelper77.arr1 [I
      // 136: invokevirtual [I.clone ()Ljava/lang/Object;
      // 139: checkcast [I
      // 13c: astore 9
      // 13e: bipush 0
      // 13f: iload 3
      // 140: ifeq 25a
      // 143: istore 10
      // 145: iload 10
      // 147: iload 6
      // 149: if_icmpge 248
      // 14c: bipush 0
      // 14d: iload 3
      // 14e: ifeq 122
      // 151: istore 11
      // 153: iload 11
      // 155: iload 5
      // 157: if_icmpge 241
      // 15a: aload 1
      // 15b: astore 13
      // 15d: bipush -1
      // 15e: istore 14
      // 160: aload 13
      // 162: invokevirtual java/lang/String.hashCode ()I
      // 165: iload 3
      // 166: ifeq 147
      // 169: iload 3
      // 16a: ifeq 1d2
      // 16d: lookupswitch 99 2 2107017605 31 2107017606 67
      // 188: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 18b: athrow
      // 18c: aload 13
      // 18e: ldc_w "Flip X"
      // 191: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 194: iload 3
      // 195: ifeq 1d2
      // 198: goto 19f
      // 19b: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 19e: athrow
      // 19f: ifeq 1d0
      // 1a2: goto 1a9
      // 1a5: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1a8: athrow
      // 1a9: bipush 0
      // 1aa: istore 14
      // 1ac: iload 3
      // 1ad: ifne 1d0
      // 1b0: aload 13
      // 1b2: ldc_w "Flip Y"
      // 1b5: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1b8: iload 3
      // 1b9: ifeq 1d2
      // 1bc: goto 1c3
      // 1bf: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1c2: athrow
      // 1c3: ifeq 1d0
      // 1c6: goto 1cd
      // 1c9: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1cc: athrow
      // 1cd: bipush 1
      // 1ce: istore 14
      // 1d0: iload 14
      // 1d2: iload 3
      // 1d3: ifeq 222
      // 1d6: lookupswitch 66 2 0 30 1 50
      // 1f0: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1f3: athrow
      // 1f4: iload 10
      // 1f6: iload 5
      // 1f8: imul
      // 1f9: iload 5
      // 1fb: iadd
      // 1fc: bipush 1
      // 1fd: isub
      // 1fe: iload 11
      // 200: isub
      // 201: goto 225
      // 204: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 207: athrow
      // 208: iload 6
      // 20a: bipush 1
      // 20b: isub
      // 20c: iload 10
      // 20e: isub
      // 20f: iload 5
      // 211: imul
      // 212: iload 11
      // 214: iadd
      // 215: goto 225
      // 218: iload 11
      // 21a: iload 6
      // 21c: imul
      // 21d: iload 6
      // 21f: iadd
      // 220: bipush 1
      // 221: isub
      // 222: iload 10
      // 224: isub
      // 225: istore 12
      // 227: aload 9
      // 229: iload 12
      // 22b: aload 8
      // 22d: getfield sakura/module/ModuleHelper77.arr1 [I
      // 230: iload 10
      // 232: iload 5
      // 234: imul
      // 235: iload 11
      // 237: iadd
      // 238: iaload
      // 239: iastore
      // 23a: iinc 11 1
      // 23d: iload 3
      // 23e: ifne 153
      // 241: iinc 10 1
      // 244: iload 3
      // 245: ifne 145
      // 248: aload 8
      // 24a: aload 9
      // 24c: putfield sakura/module/ModuleHelper77.arr1 [I
      // 24f: iload 3
      // 250: ifne 11b
      // 253: aload 1
      // 254: ldc_w "Rotate"
      // 257: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 25a: ifeq 272
      // 25d: aload 4
      // 25f: iload 6
      // 261: putfield sakura/module/ModuleHelper86.intVal1 I
      // 264: aload 4
      // 266: iload 5
      // 268: putfield sakura/module/ModuleHelper86.intVal2 I
      // 26b: goto 272
      // 26e: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 271: athrow
      // 272: aload 0
      // 273: bipush 0
      // 274: putfield sakura/screen/TexturePackEditor.flag3 Z
      // 277: aload 0
      // 278: invokevirtual sakura/screen/TexturePackEditor.fn421 ()V
      // 27b: return
   }

   public boolean fn423() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/screen/ClassicClickGuiScreen.fn365 ()I
      // 03: istore 1
      // 04: aload 0
      // 05: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 08: iload 1
      // 09: ifne 20
      // 0c: ifnonnull 1c
      // 0f: goto 16
      // 12: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 15: athrow
      // 16: bipush 0
      // 17: ireturn
      // 18: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1b: athrow
      // 1c: aload 0
      // 1d: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 20: invokevirtual sakura/module/ModuleHelper86.fn458 ()Lsakura/module/ModuleHelper77;
      // 23: getfield sakura/module/ModuleHelper77.flag2 Z
      // 26: iload 1
      // 27: ifne 45
      // 2a: ifne 53
      // 2d: goto 34
      // 30: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 33: athrow
      // 34: aload 0
      // 35: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 38: invokevirtual sakura/module/ModuleHelper86.fn458 ()Lsakura/module/ModuleHelper77;
      // 3b: getfield sakura/module/ModuleHelper77.flag1 Z
      // 3e: goto 45
      // 41: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 44: athrow
      // 45: iload 1
      // 46: ifne 63
      // 49: ifne 62
      // 4c: goto 53
      // 4f: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 52: athrow
      // 53: new java/lang/IllegalStateException
      // 56: dup
      // 57: ldc_w "Show and unlock this layer first"
      // 5a: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 5d: athrow
      // 5e: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 61: athrow
      // 62: bipush 1
      // 63: ireturn
      return false;
   }

   public boolean fn11(int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/screen/ClassicClickGuiScreen.fn365 ()I
      // 03: istore 3
      // 04: iload 1
      // 05: iload 3
      // 06: ifne 14
      // 09: iflt da
      // 0c: goto 13
      // 0f: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 12: athrow
      // 13: iload 2
      // 14: iload 3
      // 15: ifne 23
      // 18: iflt da
      // 1b: goto 22
      // 1e: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 21: athrow
      // 22: iload 1
      // 23: aload 0
      // 24: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 27: getfield sakura/module/ModuleHelper86.intVal1 I
      // 2a: iload 3
      // 2b: ifne 52
      // 2e: if_icmpge da
      // 31: goto 38
      // 34: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 37: athrow
      // 38: iload 2
      // 39: iload 3
      // 3a: ifne 60
      // 3d: goto 44
      // 40: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 43: athrow
      // 44: aload 0
      // 45: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 48: getfield sakura/module/ModuleHelper86.intVal2 I
      // 4b: goto 52
      // 4e: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 51: athrow
      // 52: if_icmpge da
      // 55: aload 0
      // 56: getfield sakura/screen/TexturePackEditor.flag3 Z
      // 59: goto 60
      // 5c: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 5f: athrow
      // 60: iload 3
      // 61: ifne d7
      // 64: ifeq d6
      // 67: goto 6e
      // 6a: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 6d: athrow
      // 6e: iload 1
      // 6f: aload 0
      // 70: getfield sakura/screen/TexturePackEditor.intVal6 I
      // 73: iload 3
      // 74: ifne 94
      // 77: goto 7e
      // 7a: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 7d: athrow
      // 7e: if_icmplt da
      // 81: goto 88
      // 84: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 87: athrow
      // 88: iload 1
      // 89: aload 0
      // 8a: getfield sakura/screen/TexturePackEditor.intVal8 I
      // 8d: goto 94
      // 90: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 93: athrow
      // 94: iload 3
      // 95: ifne ae
      // 98: if_icmpgt da
      // 9b: goto a2
      // 9e: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // a1: athrow
      // a2: iload 2
      // a3: aload 0
      // a4: getfield sakura/screen/TexturePackEditor.intVal7 I
      // a7: goto ae
      // aa: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // ad: athrow
      // ae: iload 3
      // af: ifne d3
      // b2: if_icmplt da
      // b5: goto bc
      // b8: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // bb: athrow
      // bc: iload 2
      // bd: iload 3
      // be: ifne d7
      // c1: goto c8
      // c4: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // c7: athrow
      // c8: aload 0
      // c9: getfield sakura/screen/TexturePackEditor.intVal9 I
      // cc: goto d3
      // cf: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // d2: athrow
      // d3: if_icmpgt da
      // d6: bipush 1
      // d7: goto db
      // da: bipush 0
      // db: ireturn
      return false;
   }

   public void fn424() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/screen/ClassicClickGuiScreen.fn366 ()I
      // 003: istore 1
      // 004: aload 0
      // 005: iload 1
      // 006: ifeq 01c
      // 009: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 00c: ifnonnull 01b
      // 00f: goto 016
      // 012: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 015: athrow
      // 016: return
      // 017: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 01a: athrow
      // 01b: aload 0
      // 01c: getfield sakura/screen/TexturePackEditor.flag3 Z
      // 01f: iload 1
      // 020: ifeq 038
      // 023: ifeq 03b
      // 026: goto 02d
      // 029: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 02c: athrow
      // 02d: aload 0
      // 02e: getfield sakura/screen/TexturePackEditor.intVal6 I
      // 031: goto 038
      // 034: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 037: athrow
      // 038: goto 03c
      // 03b: bipush 0
      // 03c: istore 2
      // 03d: aload 0
      // 03e: getfield sakura/screen/TexturePackEditor.flag3 Z
      // 041: iload 1
      // 042: ifeq 05a
      // 045: ifeq 05d
      // 048: goto 04f
      // 04b: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 04e: athrow
      // 04f: aload 0
      // 050: getfield sakura/screen/TexturePackEditor.intVal7 I
      // 053: goto 05a
      // 056: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 059: athrow
      // 05a: goto 05e
      // 05d: bipush 0
      // 05e: istore 3
      // 05f: aload 0
      // 060: aload 0
      // 061: iload 1
      // 062: ifeq 085
      // 065: getfield sakura/screen/TexturePackEditor.flag3 Z
      // 068: ifeq 084
      // 06b: goto 072
      // 06e: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 071: athrow
      // 072: aload 0
      // 073: getfield sakura/screen/TexturePackEditor.intVal8 I
      // 076: aload 0
      // 077: getfield sakura/screen/TexturePackEditor.intVal6 I
      // 07a: isub
      // 07b: bipush 1
      // 07c: iadd
      // 07d: goto 08b
      // 080: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 083: athrow
      // 084: aload 0
      // 085: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 088: getfield sakura/module/ModuleHelper86.intVal1 I
      // 08b: putfield sakura/screen/TexturePackEditor.intVal14 I
      // 08e: aload 0
      // 08f: aload 0
      // 090: iload 1
      // 091: ifeq 0b4
      // 094: getfield sakura/screen/TexturePackEditor.flag3 Z
      // 097: ifeq 0b3
      // 09a: goto 0a1
      // 09d: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0a0: athrow
      // 0a1: aload 0
      // 0a2: getfield sakura/screen/TexturePackEditor.intVal9 I
      // 0a5: aload 0
      // 0a6: getfield sakura/screen/TexturePackEditor.intVal7 I
      // 0a9: isub
      // 0aa: bipush 1
      // 0ab: iadd
      // 0ac: goto 0ba
      // 0af: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0b2: athrow
      // 0b3: aload 0
      // 0b4: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 0b7: getfield sakura/module/ModuleHelper86.intVal2 I
      // 0ba: putfield sakura/screen/TexturePackEditor.intVal15 I
      // 0bd: aload 0
      // 0be: aload 0
      // 0bf: getfield sakura/screen/TexturePackEditor.intVal14 I
      // 0c2: aload 0
      // 0c3: getfield sakura/screen/TexturePackEditor.intVal15 I
      // 0c6: imul
      // 0c7: newarray 10
      // 0c9: putfield sakura/screen/TexturePackEditor.arr1 [I
      // 0cc: bipush 0
      // 0cd: istore 4
      // 0cf: iload 4
      // 0d1: aload 0
      // 0d2: getfield sakura/screen/TexturePackEditor.intVal15 I
      // 0d5: if_icmpge 109
      // 0d8: aload 0
      // 0d9: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 0dc: invokevirtual sakura/module/ModuleHelper86.fn458 ()Lsakura/module/ModuleHelper77;
      // 0df: getfield sakura/module/ModuleHelper77.arr1 [I
      // 0e2: iload 3
      // 0e3: iload 4
      // 0e5: iadd
      // 0e6: aload 0
      // 0e7: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 0ea: getfield sakura/module/ModuleHelper86.intVal1 I
      // 0ed: imul
      // 0ee: iload 2
      // 0ef: iadd
      // 0f0: aload 0
      // 0f1: getfield sakura/screen/TexturePackEditor.arr1 [I
      // 0f4: iload 4
      // 0f6: aload 0
      // 0f7: getfield sakura/screen/TexturePackEditor.intVal14 I
      // 0fa: imul
      // 0fb: aload 0
      // 0fc: getfield sakura/screen/TexturePackEditor.intVal14 I
      // 0ff: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 102: iinc 4 1
      // 105: iload 1
      // 106: ifne 0cf
      // 109: return
   }

   public void fn12(int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/screen/ClassicClickGuiScreen.fn366 ()I
      // 03: istore 3
      // 04: aload 0
      // 05: iload 3
      // 06: ifeq 1e
      // 09: getfield sakura/screen/TexturePackEditor.arr1 [I
      // 0c: ifnull 2f
      // 0f: goto 16
      // 12: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 15: athrow
      // 16: aload 0
      // 17: goto 1e
      // 1a: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1d: athrow
      // 1e: iload 3
      // 1f: ifeq 45
      // 22: invokevirtual sakura/screen/TexturePackEditor.fn423 ()Z
      // 25: ifne 34
      // 28: goto 2f
      // 2b: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2e: athrow
      // 2f: return
      // 30: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 33: athrow
      // 34: aload 0
      // 35: invokevirtual sakura/screen/TexturePackEditor.fn420 ()Lsakura/module/ModuleHelper86;
      // 38: pop
      // 39: aload 0
      // 3a: bipush 0
      // 3b: putfield sakura/screen/TexturePackEditor.flag3 Z
      // 3e: aload 0
      // 3f: iload 1
      // 40: iload 2
      // 41: invokevirtual sakura/screen/TexturePackEditor.fn13 (II)V
      // 44: aload 0
      // 45: invokevirtual sakura/screen/TexturePackEditor.fn421 ()V
      // 48: return
   }

   public void fn13(int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/screen/ClassicClickGuiScreen.fn366 ()I
      // 03: aload 0
      // 04: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 07: astore 4
      // 09: bipush 0
      // 0a: istore 5
      // 0c: istore 3
      // 0d: iload 5
      // 0f: aload 0
      // 10: getfield sakura/screen/TexturePackEditor.intVal15 I
      // 13: if_icmpge 91
      // 16: bipush 0
      // 17: istore 6
      // 19: iload 6
      // 1b: aload 0
      // 1c: getfield sakura/screen/TexturePackEditor.intVal14 I
      // 1f: if_icmpge 8a
      // 22: aload 0
      // 23: iload 1
      // 24: iload 6
      // 26: iadd
      // 27: iload 2
      // 28: iload 5
      // 2a: iadd
      // 2b: invokevirtual sakura/screen/TexturePackEditor.fn11 (II)Z
      // 2e: iload 3
      // 2f: ifeq 0f
      // 32: iload 3
      // 33: ifeq 56
      // 36: ifeq 83
      // 39: goto 40
      // 3c: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 3f: athrow
      // 40: iload 2
      // 41: iload 5
      // 43: iadd
      // 44: aload 4
      // 46: getfield sakura/module/ModuleHelper86.intVal1 I
      // 49: imul
      // 4a: iload 1
      // 4b: iadd
      // 4c: iload 6
      // 4e: iadd
      // 4f: goto 56
      // 52: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 55: athrow
      // 56: istore 7
      // 58: aload 4
      // 5a: invokevirtual sakura/module/ModuleHelper86.fn458 ()Lsakura/module/ModuleHelper77;
      // 5d: getfield sakura/module/ModuleHelper77.arr1 [I
      // 60: iload 7
      // 62: aload 4
      // 64: invokevirtual sakura/module/ModuleHelper86.fn458 ()Lsakura/module/ModuleHelper77;
      // 67: getfield sakura/module/ModuleHelper77.arr1 [I
      // 6a: iload 7
      // 6c: iaload
      // 6d: aload 0
      // 6e: getfield sakura/screen/TexturePackEditor.arr1 [I
      // 71: iload 5
      // 73: aload 0
      // 74: getfield sakura/screen/TexturePackEditor.intVal14 I
      // 77: imul
      // 78: iload 6
      // 7a: iadd
      // 7b: iaload
      // 7c: sipush 255
      // 7f: invokestatic sakura/screen/TexturePackProject.fn6 (III)I
      // 82: iastore
      // 83: iinc 6 1
      // 86: iload 3
      // 87: ifne 19
      // 8a: iinc 5 1
      // 8d: iload 3
      // 8e: ifne 0d
      // 91: return
   }

   public void fn14(int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/screen/ClassicClickGuiScreen.fn366 ()I
      // 003: istore 3
      // 004: aload 0
      // 005: iload 3
      // 006: ifeq 01e
      // 009: iload 1
      // 00a: iload 2
      // 00b: invokevirtual sakura/screen/TexturePackEditor.fn11 (II)Z
      // 00e: ifne 01d
      // 011: goto 018
      // 014: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 017: athrow
      // 018: return
      // 019: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 01c: athrow
      // 01d: aload 0
      // 01e: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 021: astore 4
      // 023: iload 1
      // 024: iload 2
      // 025: aload 4
      // 027: getfield sakura/module/ModuleHelper86.intVal1 I
      // 02a: imul
      // 02b: iadd
      // 02c: istore 5
      // 02e: aload 4
      // 030: invokevirtual sakura/module/ModuleHelper86.fn458 ()Lsakura/module/ModuleHelper77;
      // 033: getfield sakura/module/ModuleHelper77.arr1 [I
      // 036: astore 6
      // 038: aload 0
      // 039: getfield sakura/screen/TexturePackEditor.arr2 [I
      // 03c: iload 5
      // 03e: iaload
      // 03f: istore 7
      // 041: aload 0
      // 042: getfield sakura/screen/TexturePackEditor.field1 Lsakura/screen/ScreenEnum2;
      // 045: getstatic sakura/screen/ScreenEnum2.field2 Lsakura/screen/ScreenEnum2;
      // 048: iload 3
      // 049: ifeq 090
      // 04c: if_acmpne 082
      // 04f: goto 056
      // 052: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 055: athrow
      // 056: aload 6
      // 058: iload 5
      // 05a: iload 7
      // 05c: ldc_w 16777215
      // 05f: iand
      // 060: iload 7
      // 062: bipush 24
      // 064: iushr
      // 065: sipush 255
      // 068: aload 0
      // 069: getfield sakura/screen/TexturePackEditor.intVal4 I
      // 06c: isub
      // 06d: imul
      // 06e: sipush 255
      // 071: idiv
      // 072: bipush 24
      // 074: ishl
      // 075: ior
      // 076: iastore
      // 077: iload 3
      // 078: ifne 141
      // 07b: goto 082
      // 07e: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 081: athrow
      // 082: aload 0
      // 083: getfield sakura/screen/TexturePackEditor.field1 Lsakura/screen/ScreenEnum2;
      // 086: getstatic sakura/screen/ScreenEnum2.field11 Lsakura/screen/ScreenEnum2;
      // 089: goto 090
      // 08c: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 08f: athrow
      // 090: iload 3
      // 091: ifeq 0c8
      // 094: if_acmpeq 0ba
      // 097: goto 09e
      // 09a: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 09d: athrow
      // 09e: aload 0
      // 09f: getfield sakura/screen/TexturePackEditor.field1 Lsakura/screen/ScreenEnum2;
      // 0a2: getstatic sakura/screen/ScreenEnum2.field12 Lsakura/screen/ScreenEnum2;
      // 0a5: iload 3
      // 0a6: ifeq 0c8
      // 0a9: goto 0b0
      // 0ac: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0af: athrow
      // 0b0: if_acmpne 128
      // 0b3: goto 0ba
      // 0b6: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0b9: athrow
      // 0ba: aload 0
      // 0bb: getfield sakura/screen/TexturePackEditor.field1 Lsakura/screen/ScreenEnum2;
      // 0be: getstatic sakura/screen/ScreenEnum2.field11 Lsakura/screen/ScreenEnum2;
      // 0c1: goto 0c8
      // 0c4: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0c7: athrow
      // 0c8: if_acmpne 0d3
      // 0cb: bipush 1
      // 0cc: goto 0d4
      // 0cf: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0d2: athrow
      // 0d3: bipush -1
      // 0d4: aload 0
      // 0d5: getfield sakura/screen/TexturePackEditor.intVal4 I
      // 0d8: imul
      // 0d9: bipush 10
      // 0db: idiv
      // 0dc: istore 8
      // 0de: aload 6
      // 0e0: iload 5
      // 0e2: iload 7
      // 0e4: ldc_w -16777216
      // 0e7: iand
      // 0e8: iastore
      // 0e9: bipush 0
      // 0ea: istore 9
      // 0ec: iload 9
      // 0ee: bipush 24
      // 0f0: if_icmpge 124
      // 0f3: aload 6
      // 0f5: iload 5
      // 0f7: dup2
      // 0f8: iaload
      // 0f9: iload 7
      // 0fb: iload 9
      // 0fd: ishr
      // 0fe: sipush 255
      // 101: iand
      // 102: iload 8
      // 104: iadd
      // 105: i2l
      // 106: bipush 0
      // 107: sipush 255
      // 10a: invokestatic java/lang/Math.clamp (JII)I
      // 10d: iload 9
      // 10f: ishl
      // 110: ior
      // 111: iastore
      // 112: iinc 9 8
      // 115: iload 3
      // 116: ifeq 141
      // 119: iload 3
      // 11a: ifne 0ec
      // 11d: goto 124
      // 120: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 123: athrow
      // 124: iload 3
      // 125: ifne 141
      // 128: aload 6
      // 12a: iload 5
      // 12c: iload 7
      // 12e: aload 0
      // 12f: getfield sakura/screen/TexturePackEditor.intVal1 I
      // 132: aload 0
      // 133: getfield sakura/screen/TexturePackEditor.intVal4 I
      // 136: invokestatic sakura/screen/TexturePackProject.fn6 (III)I
      // 139: iastore
      // 13a: goto 141
      // 13d: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 140: athrow
      // 141: return
   }

   public void fn15(int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/screen/ClassicClickGuiScreen.fn366 ()I
      // 03: bipush 0
      // 04: istore 4
      // 06: istore 3
      // 07: iload 4
      // 09: aload 0
      // 0a: getfield sakura/screen/TexturePackEditor.intVal3 I
      // 0d: if_icmpge ed
      // 10: bipush 0
      // 11: istore 5
      // 13: iload 5
      // 15: aload 0
      // 16: getfield sakura/screen/TexturePackEditor.intVal3 I
      // 19: if_icmpge e6
      // 1c: iload 1
      // 1d: iload 4
      // 1f: iadd
      // 20: aload 0
      // 21: getfield sakura/screen/TexturePackEditor.intVal3 I
      // 24: bipush 2
      // 25: idiv
      // 26: isub
      // 27: istore 6
      // 29: iload 2
      // 2a: iload 5
      // 2c: iadd
      // 2d: aload 0
      // 2e: getfield sakura/screen/TexturePackEditor.intVal3 I
      // 31: bipush 2
      // 32: idiv
      // 33: isub
      // 34: istore 7
      // 36: aload 0
      // 37: iload 6
      // 39: iload 7
      // 3b: invokevirtual sakura/screen/TexturePackEditor.fn14 (II)V
      // 3e: aload 0
      // 3f: getfield sakura/screen/TexturePackEditor.flag1 Z
      // 42: iload 3
      // 43: ifeq 09
      // 46: iload 3
      // 47: ifeq 71
      // 4a: ifeq 6d
      // 4d: goto 54
      // 50: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 53: athrow
      // 54: aload 0
      // 55: aload 0
      // 56: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 59: getfield sakura/module/ModuleHelper86.intVal1 I
      // 5c: iload 6
      // 5e: isub
      // 5f: bipush 1
      // 60: isub
      // 61: iload 7
      // 63: invokevirtual sakura/screen/TexturePackEditor.fn14 (II)V
      // 66: goto 6d
      // 69: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 6c: athrow
      // 6d: aload 0
      // 6e: getfield sakura/screen/TexturePackEditor.flag2 Z
      // 71: iload 3
      // 72: ifeq 9c
      // 75: ifeq 98
      // 78: goto 7f
      // 7b: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 7e: athrow
      // 7f: aload 0
      // 80: iload 6
      // 82: aload 0
      // 83: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 86: getfield sakura/module/ModuleHelper86.intVal2 I
      // 89: iload 7
      // 8b: isub
      // 8c: bipush 1
      // 8d: isub
      // 8e: invokevirtual sakura/screen/TexturePackEditor.fn14 (II)V
      // 91: goto 98
      // 94: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 97: athrow
      // 98: aload 0
      // 99: getfield sakura/screen/TexturePackEditor.flag1 Z
      // 9c: iload 3
      // 9d: ifeq c0
      // a0: ifeq df
      // a3: goto aa
      // a6: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // a9: athrow
      // aa: aload 0
      // ab: iload 3
      // ac: ifeq c4
      // af: goto b6
      // b2: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // b5: athrow
      // b6: getfield sakura/screen/TexturePackEditor.flag2 Z
      // b9: goto c0
      // bc: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // bf: athrow
      // c0: ifeq df
      // c3: aload 0
      // c4: aload 0
      // c5: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // c8: getfield sakura/module/ModuleHelper86.intVal1 I
      // cb: iload 6
      // cd: isub
      // ce: bipush 1
      // cf: isub
      // d0: aload 0
      // d1: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // d4: getfield sakura/module/ModuleHelper86.intVal2 I
      // d7: iload 7
      // d9: isub
      // da: bipush 1
      // db: isub
      // dc: invokevirtual sakura/screen/TexturePackEditor.fn14 (II)V
      // df: iinc 5 1
      // e2: iload 3
      // e3: ifne 13
      // e6: iinc 4 1
      // e9: iload 3
      // ea: ifne 07
      // ed: return
   }

   public void fn4(int var1, int var2, int var3, int var4) {
      int var10000 = ClassicClickGuiScreen.fn365();
      int var6 = Math.max(1, Math.max(Math.abs(var1 - var3), Math.abs(var2 - var4)));
      int var5 = var10000;
      int var7 = 0;

      while (var7 <= var6) {
         this.fn15(var1 + Math.round((float)(var3 - var1) * var7 / var6), var2 + Math.round((float)(var4 - var2) * var7 / var6));
         var7++;
         if (var5 != 0) {
            break;
         }
      }
   }

   public void fn2(int param1, int param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 004: getfield sakura/module/ModuleHelper86.intVal1 I
      // 007: istore 5
      // 009: invokestatic sakura/screen/ClassicClickGuiScreen.fn365 ()I
      // 00c: iload 2
      // 00d: iload 5
      // 00f: imul
      // 010: iload 1
      // 011: iadd
      // 012: istore 6
      // 014: aload 0
      // 015: getfield sakura/screen/TexturePackEditor.arr2 [I
      // 018: iload 6
      // 01a: iaload
      // 01b: istore 7
      // 01d: istore 4
      // 01f: iload 3
      // 020: iload 4
      // 022: ifne 030
      // 025: ifeq 072
      // 028: goto 02f
      // 02b: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 02e: athrow
      // 02f: bipush 0
      // 030: istore 8
      // 032: iload 8
      // 034: aload 0
      // 035: getfield sakura/screen/TexturePackEditor.arr2 [I
      // 038: arraylength
      // 039: if_icmpge 071
      // 03c: aload 0
      // 03d: iload 4
      // 03f: ifne 05c
      // 042: getfield sakura/screen/TexturePackEditor.arr2 [I
      // 045: iload 8
      // 047: iaload
      // 048: iload 7
      // 04a: if_icmpne 069
      // 04d: goto 054
      // 050: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 053: athrow
      // 054: aload 0
      // 055: goto 05c
      // 058: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 05b: athrow
      // 05c: iload 8
      // 05e: iload 5
      // 060: irem
      // 061: iload 8
      // 063: iload 5
      // 065: idiv
      // 066: invokevirtual sakura/screen/TexturePackEditor.fn14 (II)V
      // 069: iinc 8 1
      // 06c: iload 4
      // 06e: ifeq 032
      // 071: return
      // 072: new java/util/BitSet
      // 075: dup
      // 076: invokespecial java/util/BitSet.<init> ()V
      // 079: astore 8
      // 07b: new java/util/ArrayDeque
      // 07e: dup
      // 07f: invokespecial java/util/ArrayDeque.<init> ()V
      // 082: astore 9
      // 084: aload 9
      // 086: iload 6
      // 088: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 08b: invokevirtual java/util/ArrayDeque.add (Ljava/lang/Object;)Z
      // 08e: pop
      // 08f: aload 9
      // 091: invokevirtual java/util/ArrayDeque.isEmpty ()Z
      // 094: ifne 1a6
      // 097: aload 9
      // 099: invokevirtual java/util/ArrayDeque.pop ()Ljava/lang/Object;
      // 09c: checkcast java/lang/Integer
      // 09f: invokevirtual java/lang/Integer.intValue ()I
      // 0a2: istore 10
      // 0a4: aload 8
      // 0a6: iload 10
      // 0a8: invokevirtual java/util/BitSet.get (I)Z
      // 0ab: iload 4
      // 0ad: ifne 0c1
      // 0b0: ifne 08f
      // 0b3: goto 0ba
      // 0b6: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0b9: athrow
      // 0ba: aload 0
      // 0bb: getfield sakura/screen/TexturePackEditor.arr2 [I
      // 0be: iload 10
      // 0c0: iaload
      // 0c1: iload 4
      // 0c3: ifne 0e0
      // 0c6: iload 7
      // 0c8: if_icmpne 08f
      // 0cb: goto 0d2
      // 0ce: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0d1: athrow
      // 0d2: aload 0
      // 0d3: iload 10
      // 0d5: iload 5
      // 0d7: irem
      // 0d8: iload 10
      // 0da: iload 5
      // 0dc: idiv
      // 0dd: invokevirtual sakura/screen/TexturePackEditor.fn11 (II)Z
      // 0e0: iload 4
      // 0e2: ifne 10c
      // 0e5: ifne 0f2
      // 0e8: goto 0ef
      // 0eb: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0ee: athrow
      // 0ef: goto 08f
      // 0f2: aload 8
      // 0f4: iload 10
      // 0f6: invokevirtual java/util/BitSet.set (I)V
      // 0f9: aload 0
      // 0fa: iload 10
      // 0fc: iload 5
      // 0fe: irem
      // 0ff: iload 10
      // 101: iload 5
      // 103: idiv
      // 104: invokevirtual sakura/screen/TexturePackEditor.fn14 (II)V
      // 107: iload 10
      // 109: iload 5
      // 10b: irem
      // 10c: iload 4
      // 10e: ifne 133
      // 111: ifle 12e
      // 114: goto 11b
      // 117: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 11a: athrow
      // 11b: aload 9
      // 11d: iload 10
      // 11f: bipush 1
      // 120: isub
      // 121: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 124: invokevirtual java/util/ArrayDeque.push (Ljava/lang/Object;)V
      // 127: goto 12e
      // 12a: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 12d: athrow
      // 12e: iload 10
      // 130: iload 5
      // 132: irem
      // 133: iload 5
      // 135: bipush 1
      // 136: isub
      // 137: iload 4
      // 139: ifne 15d
      // 13c: if_icmpge 159
      // 13f: goto 146
      // 142: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 145: athrow
      // 146: aload 9
      // 148: iload 10
      // 14a: bipush 1
      // 14b: iadd
      // 14c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14f: invokevirtual java/util/ArrayDeque.push (Ljava/lang/Object;)V
      // 152: goto 159
      // 155: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 158: athrow
      // 159: iload 10
      // 15b: iload 5
      // 15d: iload 4
      // 15f: ifne 18a
      // 162: if_icmplt 180
      // 165: goto 16c
      // 168: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 16b: athrow
      // 16c: aload 9
      // 16e: iload 10
      // 170: iload 5
      // 172: isub
      // 173: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 176: invokevirtual java/util/ArrayDeque.push (Ljava/lang/Object;)V
      // 179: goto 180
      // 17c: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 17f: athrow
      // 180: iload 10
      // 182: iload 5
      // 184: iadd
      // 185: aload 0
      // 186: getfield sakura/screen/TexturePackEditor.arr2 [I
      // 189: arraylength
      // 18a: if_icmpge 1a1
      // 18d: aload 9
      // 18f: iload 10
      // 191: iload 5
      // 193: iadd
      // 194: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 197: invokevirtual java/util/ArrayDeque.push (Ljava/lang/Object;)V
      // 19a: goto 1a1
      // 19d: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1a0: athrow
      // 1a1: iload 4
      // 1a3: ifeq 08f
      // 1a6: return
   }

   public void fn16(int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/screen/ClassicClickGuiScreen.fn365 ()I
      // 003: aload 0
      // 004: aload 0
      // 005: iload 1
      // 006: dup_x1
      // 007: putfield sakura/screen/TexturePackEditor.intVal12 I
      // 00a: putfield sakura/screen/TexturePackEditor.intVal10 I
      // 00d: istore 3
      // 00e: aload 0
      // 00f: aload 0
      // 010: iload 2
      // 011: dup_x1
      // 012: putfield sakura/screen/TexturePackEditor.intVal13 I
      // 015: putfield sakura/screen/TexturePackEditor.intVal11 I
      // 018: aload 0
      // 019: getfield sakura/screen/TexturePackEditor.field1 Lsakura/screen/ScreenEnum2;
      // 01c: getstatic sakura/screen/ScreenEnum2.field4 Lsakura/screen/ScreenEnum2;
      // 01f: iload 3
      // 020: ifne 05f
      // 023: if_acmpne 04d
      // 026: goto 02d
      // 029: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 02c: athrow
      // 02d: aload 0
      // 02e: aload 0
      // 02f: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 032: invokevirtual sakura/module/ModuleHelper86.fn460 ()[I
      // 035: iload 2
      // 036: aload 0
      // 037: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 03a: getfield sakura/module/ModuleHelper86.intVal1 I
      // 03d: imul
      // 03e: iload 1
      // 03f: iadd
      // 040: iaload
      // 041: invokevirtual sakura/screen/TexturePackEditor.fn44 (I)V
      // 044: aload 0
      // 045: invokevirtual sakura/screen/TexturePackEditor.fn417 ()V
      // 048: return
      // 049: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 04c: athrow
      // 04d: aload 0
      // 04e: iload 3
      // 04f: ifne 081
      // 052: getfield sakura/screen/TexturePackEditor.field1 Lsakura/screen/ScreenEnum2;
      // 055: getstatic sakura/screen/ScreenEnum2.field8 Lsakura/screen/ScreenEnum2;
      // 058: goto 05f
      // 05b: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 05e: athrow
      // 05f: if_acmpne 080
      // 062: aload 0
      // 063: bipush 1
      // 064: putfield sakura/screen/TexturePackEditor.flag3 Z
      // 067: aload 0
      // 068: aload 0
      // 069: iload 1
      // 06a: dup_x1
      // 06b: putfield sakura/screen/TexturePackEditor.intVal8 I
      // 06e: putfield sakura/screen/TexturePackEditor.intVal6 I
      // 071: aload 0
      // 072: aload 0
      // 073: iload 2
      // 074: dup_x1
      // 075: putfield sakura/screen/TexturePackEditor.intVal9 I
      // 078: putfield sakura/screen/TexturePackEditor.intVal7 I
      // 07b: return
      // 07c: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 07f: athrow
      // 080: aload 0
      // 081: iload 3
      // 082: ifne 098
      // 085: invokevirtual sakura/screen/TexturePackEditor.fn423 ()Z
      // 088: ifne 097
      // 08b: goto 092
      // 08e: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 091: athrow
      // 092: return
      // 093: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 096: athrow
      // 097: aload 0
      // 098: getfield sakura/screen/TexturePackEditor.field1 Lsakura/screen/ScreenEnum2;
      // 09b: getstatic sakura/screen/ScreenEnum2.field9 Lsakura/screen/ScreenEnum2;
      // 09e: iload 3
      // 09f: ifne 0e6
      // 0a2: if_acmpne 0d4
      // 0a5: goto 0ac
      // 0a8: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0ab: athrow
      // 0ac: aload 0
      // 0ad: iload 3
      // 0ae: ifne 0d5
      // 0b1: goto 0b8
      // 0b4: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0b7: athrow
      // 0b8: getfield sakura/screen/TexturePackEditor.flag3 Z
      // 0bb: ifne 0d4
      // 0be: goto 0c5
      // 0c1: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0c4: athrow
      // 0c5: new java/lang/IllegalStateException
      // 0c8: dup
      // 0c9: ldc_w "Select pixels first"
      // 0cc: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 0cf: athrow
      // 0d0: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0d3: athrow
      // 0d4: aload 0
      // 0d5: iload 3
      // 0d6: ifne 10a
      // 0d9: getfield sakura/screen/TexturePackEditor.field1 Lsakura/screen/ScreenEnum2;
      // 0dc: getstatic sakura/screen/ScreenEnum2.field9 Lsakura/screen/ScreenEnum2;
      // 0df: goto 0e6
      // 0e2: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0e5: athrow
      // 0e6: if_acmpeq 109
      // 0e9: aload 0
      // 0ea: iload 3
      // 0eb: ifne 10a
      // 0ee: goto 0f5
      // 0f1: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0f4: athrow
      // 0f5: iload 1
      // 0f6: iload 2
      // 0f7: invokevirtual sakura/screen/TexturePackEditor.fn11 (II)Z
      // 0fa: ifne 109
      // 0fd: goto 104
      // 100: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 103: athrow
      // 104: return
      // 105: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 108: athrow
      // 109: aload 0
      // 10a: invokevirtual sakura/screen/TexturePackEditor.fn420 ()Lsakura/module/ModuleHelper86;
      // 10d: astore 4
      // 10f: aload 0
      // 110: aload 4
      // 112: invokevirtual sakura/module/ModuleHelper86.fn458 ()Lsakura/module/ModuleHelper77;
      // 115: getfield sakura/module/ModuleHelper77.arr1 [I
      // 118: invokevirtual [I.clone ()Ljava/lang/Object;
      // 11b: checkcast [I
      // 11e: putfield sakura/screen/TexturePackEditor.arr2 [I
      // 121: aload 0
      // 122: getfield sakura/screen/TexturePackEditor.field1 Lsakura/screen/ScreenEnum2;
      // 125: getstatic sakura/screen/ScreenEnum2.field9 Lsakura/screen/ScreenEnum2;
      // 128: iload 3
      // 129: ifne 19f
      // 12c: if_acmpne 198
      // 12f: goto 136
      // 132: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 135: athrow
      // 136: aload 0
      // 137: invokevirtual sakura/screen/TexturePackEditor.fn424 ()V
      // 13a: aload 0
      // 13b: getfield sakura/screen/TexturePackEditor.intVal7 I
      // 13e: istore 5
      // 140: iload 5
      // 142: aload 0
      // 143: getfield sakura/screen/TexturePackEditor.intVal9 I
      // 146: if_icmpgt 17f
      // 149: aload 0
      // 14a: getfield sakura/screen/TexturePackEditor.arr2 [I
      // 14d: iload 5
      // 14f: aload 4
      // 151: getfield sakura/module/ModuleHelper86.intVal1 I
      // 154: imul
      // 155: aload 0
      // 156: getfield sakura/screen/TexturePackEditor.intVal6 I
      // 159: iadd
      // 15a: iload 5
      // 15c: aload 4
      // 15e: getfield sakura/module/ModuleHelper86.intVal1 I
      // 161: imul
      // 162: aload 0
      // 163: getfield sakura/screen/TexturePackEditor.intVal8 I
      // 166: iadd
      // 167: bipush 1
      // 168: iadd
      // 169: bipush 0
      // 16a: invokestatic java/util/Arrays.fill ([IIII)V
      // 16d: iinc 5 1
      // 170: iload 3
      // 171: ifne 193
      // 174: iload 3
      // 175: ifeq 140
      // 178: goto 17f
      // 17b: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 17e: athrow
      // 17f: aload 0
      // 180: iload 1
      // 181: aload 0
      // 182: getfield sakura/screen/TexturePackEditor.intVal6 I
      // 185: isub
      // 186: putfield sakura/screen/TexturePackEditor.intVal10 I
      // 189: aload 0
      // 18a: iload 2
      // 18b: aload 0
      // 18c: getfield sakura/screen/TexturePackEditor.intVal7 I
      // 18f: isub
      // 190: putfield sakura/screen/TexturePackEditor.intVal11 I
      // 193: aload 0
      // 194: bipush 0
      // 195: putfield sakura/screen/TexturePackEditor.flag3 Z
      // 198: aload 0
      // 199: getfield sakura/screen/TexturePackEditor.field1 Lsakura/screen/ScreenEnum2;
      // 19c: getstatic sakura/screen/ScreenEnum2.field9 Lsakura/screen/ScreenEnum2;
      // 19f: iload 3
      // 1a0: ifne 1e6
      // 1a3: if_acmpeq 1d4
      // 1a6: goto 1ad
      // 1a9: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1ac: athrow
      // 1ad: aload 0
      // 1ae: getfield sakura/screen/TexturePackEditor.field1 Lsakura/screen/ScreenEnum2;
      // 1b1: getstatic sakura/screen/ScreenEnum2.field2 Lsakura/screen/ScreenEnum2;
      // 1b4: iload 3
      // 1b5: ifne 1e6
      // 1b8: goto 1bf
      // 1bb: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1be: athrow
      // 1bf: if_acmpeq 1d4
      // 1c2: goto 1c9
      // 1c5: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1c8: athrow
      // 1c9: aload 0
      // 1ca: invokevirtual sakura/screen/TexturePackEditor.fn417 ()V
      // 1cd: goto 1d4
      // 1d0: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1d3: athrow
      // 1d4: aload 0
      // 1d5: iload 3
      // 1d6: ifne 20d
      // 1d9: getfield sakura/screen/TexturePackEditor.field1 Lsakura/screen/ScreenEnum2;
      // 1dc: getstatic sakura/screen/ScreenEnum2.field3 Lsakura/screen/ScreenEnum2;
      // 1df: goto 1e6
      // 1e2: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1e5: athrow
      // 1e6: if_acmpeq 205
      // 1e9: aload 0
      // 1ea: iload 3
      // 1eb: ifne 23a
      // 1ee: goto 1f5
      // 1f1: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1f4: athrow
      // 1f5: getfield sakura/screen/TexturePackEditor.field1 Lsakura/screen/ScreenEnum2;
      // 1f8: getstatic sakura/screen/ScreenEnum2.field10 Lsakura/screen/ScreenEnum2;
      // 1fb: if_acmpne 232
      // 1fe: goto 205
      // 201: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 204: athrow
      // 205: aload 0
      // 206: goto 20d
      // 209: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 20c: athrow
      // 20d: iload 1
      // 20e: iload 2
      // 20f: aload 0
      // 210: getfield sakura/screen/TexturePackEditor.field1 Lsakura/screen/ScreenEnum2;
      // 213: getstatic sakura/screen/ScreenEnum2.field10 Lsakura/screen/ScreenEnum2;
      // 216: if_acmpne 221
      // 219: bipush 1
      // 21a: goto 222
      // 21d: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 220: athrow
      // 221: bipush 0
      // 222: invokevirtual sakura/screen/TexturePackEditor.fn2 (IIZ)V
      // 225: aload 0
      // 226: invokevirtual sakura/screen/TexturePackEditor.fn421 ()V
      // 229: aload 0
      // 22a: aconst_null
      // 22b: putfield sakura/screen/TexturePackEditor.arr2 [I
      // 22e: iload 3
      // 22f: ifeq 23f
      // 232: aload 0
      // 233: goto 23a
      // 236: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 239: athrow
      // 23a: iload 1
      // 23b: iload 2
      // 23c: invokevirtual sakura/screen/TexturePackEditor.fn17 (II)V
      // 23f: return
   }

   public void fn17(int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/screen/ClassicClickGuiScreen.fn365 ()I
      // 003: istore 3
      // 004: aload 0
      // 005: iload 3
      // 006: ifne 04f
      // 009: getfield sakura/screen/TexturePackEditor.field1 Lsakura/screen/ScreenEnum2;
      // 00c: getstatic sakura/screen/ScreenEnum2.field8 Lsakura/screen/ScreenEnum2;
      // 00f: if_acmpne 04e
      // 012: goto 019
      // 015: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 018: athrow
      // 019: aload 0
      // 01a: aload 0
      // 01b: getfield sakura/screen/TexturePackEditor.intVal10 I
      // 01e: iload 1
      // 01f: invokestatic java/lang/Math.min (II)I
      // 022: putfield sakura/screen/TexturePackEditor.intVal6 I
      // 025: aload 0
      // 026: aload 0
      // 027: getfield sakura/screen/TexturePackEditor.intVal10 I
      // 02a: iload 1
      // 02b: invokestatic java/lang/Math.max (II)I
      // 02e: putfield sakura/screen/TexturePackEditor.intVal8 I
      // 031: aload 0
      // 032: aload 0
      // 033: getfield sakura/screen/TexturePackEditor.intVal11 I
      // 036: iload 2
      // 037: invokestatic java/lang/Math.min (II)I
      // 03a: putfield sakura/screen/TexturePackEditor.intVal7 I
      // 03d: aload 0
      // 03e: aload 0
      // 03f: getfield sakura/screen/TexturePackEditor.intVal11 I
      // 042: iload 2
      // 043: invokestatic java/lang/Math.max (II)I
      // 046: putfield sakura/screen/TexturePackEditor.intVal9 I
      // 049: return
      // 04a: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 04d: athrow
      // 04e: aload 0
      // 04f: iload 3
      // 050: ifne 066
      // 053: getfield sakura/screen/TexturePackEditor.arr2 [I
      // 056: ifnonnull 065
      // 059: goto 060
      // 05c: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 05f: athrow
      // 060: return
      // 061: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 064: athrow
      // 065: aload 0
      // 066: getfield sakura/screen/TexturePackEditor.intVal10 I
      // 069: istore 4
      // 06b: aload 0
      // 06c: getfield sakura/screen/TexturePackEditor.intVal11 I
      // 06f: istore 5
      // 071: aload 0
      // 072: iload 3
      // 073: ifne 0e2
      // 076: getfield sakura/screen/TexturePackEditor.field1 Lsakura/screen/ScreenEnum2;
      // 079: getstatic sakura/screen/ScreenEnum2.field9 Lsakura/screen/ScreenEnum2;
      // 07c: if_acmpeq 0da
      // 07f: goto 086
      // 082: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 085: athrow
      // 086: aload 0
      // 087: iload 3
      // 088: ifne 0e2
      // 08b: goto 092
      // 08e: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 091: athrow
      // 092: getfield sakura/screen/TexturePackEditor.field1 Lsakura/screen/ScreenEnum2;
      // 095: getstatic sakura/screen/ScreenEnum2.field5 Lsakura/screen/ScreenEnum2;
      // 098: if_acmpeq 0da
      // 09b: goto 0a2
      // 09e: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0a1: athrow
      // 0a2: aload 0
      // 0a3: iload 3
      // 0a4: ifne 0e2
      // 0a7: goto 0ae
      // 0aa: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0ad: athrow
      // 0ae: getfield sakura/screen/TexturePackEditor.field1 Lsakura/screen/ScreenEnum2;
      // 0b1: getstatic sakura/screen/ScreenEnum2.field6 Lsakura/screen/ScreenEnum2;
      // 0b4: if_acmpeq 0da
      // 0b7: goto 0be
      // 0ba: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0bd: athrow
      // 0be: aload 0
      // 0bf: getfield sakura/screen/TexturePackEditor.field1 Lsakura/screen/ScreenEnum2;
      // 0c2: iload 3
      // 0c3: ifne 104
      // 0c6: goto 0cd
      // 0c9: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0cc: athrow
      // 0cd: getstatic sakura/screen/ScreenEnum2.field7 Lsakura/screen/ScreenEnum2;
      // 0d0: if_acmpne 0f5
      // 0d3: goto 0da
      // 0d6: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0d9: athrow
      // 0da: aload 0
      // 0db: goto 0e2
      // 0de: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0e1: athrow
      // 0e2: invokevirtual sakura/screen/TexturePackEditor.fn416 ()Lsakura/module/ModuleHelper86;
      // 0e5: invokevirtual sakura/module/ModuleHelper86.fn458 ()Lsakura/module/ModuleHelper77;
      // 0e8: aload 0
      // 0e9: getfield sakura/screen/TexturePackEditor.arr2 [I
      // 0ec: invokevirtual [I.clone ()Ljava/lang/Object;
      // 0ef: checkcast [I
      // 0f2: putfield sakura/module/ModuleHelper77.arr1 [I
      // 0f5: aload 0
      // 0f6: iload 3
      // 0f7: ifne 216
      // 0fa: getfield sakura/screen/TexturePackEditor.field1 Lsakura/screen/ScreenEnum2;
      // 0fd: goto 104
      // 100: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 103: athrow
      // 104: invokevirtual sakura/screen/ScreenEnum2.ordinal ()I
      // 107: tableswitch 263 4 8 56 77 128 263 33
      // 128: aload 0
      // 129: iload 1
      // 12a: iload 4
      // 12c: isub
      // 12d: iload 2
      // 12e: iload 5
      // 130: isub
      // 131: invokevirtual sakura/screen/TexturePackEditor.fn13 (II)V
      // 134: iload 3
      // 135: ifeq 223
      // 138: goto 13f
      // 13b: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 13e: athrow
      // 13f: aload 0
      // 140: iload 4
      // 142: iload 5
      // 144: iload 1
      // 145: iload 2
      // 146: invokevirtual sakura/screen/TexturePackEditor.fn4 (IIII)V
      // 149: iload 3
      // 14a: ifeq 223
      // 14d: goto 154
      // 150: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 153: athrow
      // 154: aload 0
      // 155: iload 4
      // 157: iload 5
      // 159: iload 1
      // 15a: iload 5
      // 15c: invokevirtual sakura/screen/TexturePackEditor.fn4 (IIII)V
      // 15f: aload 0
      // 160: iload 1
      // 161: iload 5
      // 163: iload 1
      // 164: iload 2
      // 165: invokevirtual sakura/screen/TexturePackEditor.fn4 (IIII)V
      // 168: aload 0
      // 169: iload 1
      // 16a: iload 2
      // 16b: iload 4
      // 16d: iload 2
      // 16e: invokevirtual sakura/screen/TexturePackEditor.fn4 (IIII)V
      // 171: aload 0
      // 172: iload 4
      // 174: iload 2
      // 175: iload 4
      // 177: iload 5
      // 179: invokevirtual sakura/screen/TexturePackEditor.fn4 (IIII)V
      // 17c: iload 3
      // 17d: ifeq 223
      // 180: goto 187
      // 183: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 186: athrow
      // 187: iload 1
      // 188: iload 4
      // 18a: isub
      // 18b: i2d
      // 18c: ldc2_w 0.5
      // 18f: dmul
      // 190: dstore 6
      // 192: iload 2
      // 193: iload 5
      // 195: isub
      // 196: i2d
      // 197: ldc2_w 0.5
      // 19a: dmul
      // 19b: dstore 8
      // 19d: ldc2_w 8.0
      // 1a0: dload 6
      // 1a2: invokestatic java/lang/Math.abs (D)D
      // 1a5: dload 8
      // 1a7: invokestatic java/lang/Math.abs (D)D
      // 1aa: invokestatic java/lang/Math.max (DD)D
      // 1ad: dmul
      // 1ae: d2i
      // 1af: bipush 8
      // 1b1: iadd
      // 1b2: istore 10
      // 1b4: bipush 0
      // 1b5: istore 11
      // 1b7: iload 11
      // 1b9: iload 10
      // 1bb: if_icmpge 20a
      // 1be: aload 0
      // 1bf: iload 4
      // 1c1: i2d
      // 1c2: dload 6
      // 1c4: dconst_1
      // 1c5: ldc2_w 6.283185307179586
      // 1c8: iload 11
      // 1ca: i2d
      // 1cb: dmul
      // 1cc: iload 10
      // 1ce: i2d
      // 1cf: ddiv
      // 1d0: invokestatic java/lang/Math.cos (D)D
      // 1d3: dadd
      // 1d4: dmul
      // 1d5: dadd
      // 1d6: invokestatic java/lang/Math.round (D)J
      // 1d9: l2i
      // 1da: iload 5
      // 1dc: i2d
      // 1dd: dload 8
      // 1df: dconst_1
      // 1e0: ldc2_w 6.283185307179586
      // 1e3: iload 11
      // 1e5: i2d
      // 1e6: dmul
      // 1e7: iload 10
      // 1e9: i2d
      // 1ea: ddiv
      // 1eb: invokestatic java/lang/Math.sin (D)D
      // 1ee: dadd
      // 1ef: dmul
      // 1f0: dadd
      // 1f1: invokestatic java/lang/Math.round (D)J
      // 1f4: l2i
      // 1f5: invokevirtual sakura/screen/TexturePackEditor.fn15 (II)V
      // 1f8: iinc 11 1
      // 1fb: iload 3
      // 1fc: ifne 231
      // 1ff: iload 3
      // 200: ifeq 1b7
      // 203: goto 20a
      // 206: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 209: athrow
      // 20a: iload 3
      // 20b: ifeq 223
      // 20e: aload 0
      // 20f: goto 216
      // 212: invokestatic sakura/screen/TexturePackEditor.fn1 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 215: athrow
      // 216: aload 0
      // 217: getfield sakura/screen/TexturePackEditor.intVal12 I
      // 21a: aload 0
      // 21b: getfield sakura/screen/TexturePackEditor.intVal13 I
      // 21e: iload 1
      // 21f: iload 2
      // 220: invokevirtual sakura/screen/TexturePackEditor.fn4 (IIII)V
      // 223: aload 0
      // 224: iload 1
      // 225: putfield sakura/screen/TexturePackEditor.intVal12 I
      // 228: aload 0
      // 229: iload 2
      // 22a: putfield sakura/screen/TexturePackEditor.intVal13 I
      // 22d: aload 0
      // 22e: invokevirtual sakura/screen/TexturePackEditor.fn421 ()V
      // 231: return
   }

   private static IllegalStateException fn1(IllegalStateException var0) {
      return var0;
   }

   static {
      long var0 = 2120250947813394168L;
      long var10002 = 2120250947812345592L ^ var0;
      byte var10001 = -1;
      longVal2 = var10002;
   }
}
