package sakura.ui;

public final class PearlChargeState {
   private UiEnum4 field1;
   private int intVal1;
   private long longVal1;
   private long longVal2;
   private long longVal3;

   public PearlChargeState() {
      this.field1 = UiEnum4.field1;
   }

   public UiEnum4 fn577() {
      return this.field1;
   }

   public boolean fn578() {
      try {
         if (this.field1 != UiEnum4.field1) {
            return true;
         }
      } catch (IllegalStateException var1) {
         throw fn3(var1);
      }

      return false;
   }

   public void fn1(long param1, long param3) {
      if (this.fn578()) {
         throw new IllegalStateException("Already running");
      }
      this.field1 = UiEnum4.field2;
      this.longVal3 = Math.max(50000000L, param3);
      this.longVal2 = param1 + 5000000000L;
   }

   public UiEnum1 fn1(long param1, int param3, boolean param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/ui/CombatTargetTracker.fn603 ()[Ljava/lang/String;
      // 003: astore 5
      // 005: aload 0
      // 006: invokevirtual sakura/ui/PearlChargeState.fn578 ()Z
      // 009: aload 5
      // 00b: ifnull 026
      // 00e: ifne 020
      // 011: goto 018
      // 014: invokestatic sakura/ui/PearlChargeState.fn3 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 017: athrow
      // 018: getstatic sakura/ui/UiEnum1.field1 Lsakura/ui/UiEnum1;
      // 01b: areturn
      // 01c: invokestatic sakura/ui/PearlChargeState.fn3 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 01f: athrow
      // 020: lload 1
      // 021: aload 0
      // 022: getfield sakura/ui/PearlChargeState.longVal2 J
      // 025: lcmp
      // 026: aload 5
      // 028: ifnull 054
      // 02b: iflt 041
      // 02e: goto 035
      // 031: invokestatic sakura/ui/PearlChargeState.fn3 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 034: athrow
      // 035: aload 0
      // 036: invokevirtual sakura/ui/PearlChargeState.fn579 ()V
      // 039: getstatic sakura/ui/UiEnum1.field7 Lsakura/ui/UiEnum1;
      // 03c: areturn
      // 03d: invokestatic sakura/ui/PearlChargeState.fn3 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 040: athrow
      // 041: aload 0
      // 042: aload 5
      // 044: ifnull 08f
      // 047: getfield sakura/ui/PearlChargeState.field1 Lsakura/ui/UiEnum4;
      // 04a: invokevirtual sakura/ui/UiEnum4.ordinal ()I
      // 04d: goto 054
      // 050: invokestatic sakura/ui/PearlChargeState.fn3 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 053: athrow
      // 054: tableswitch 248 1 7 44 71 248 126 165 248 220
      // 080: aload 0
      // 081: getstatic sakura/ui/UiEnum4.field3 Lsakura/ui/UiEnum4;
      // 084: putfield sakura/ui/PearlChargeState.field1 Lsakura/ui/UiEnum4;
      // 087: aload 0
      // 088: goto 08f
      // 08b: invokestatic sakura/ui/PearlChargeState.fn3 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 08e: athrow
      // 08f: iload 3
      // 090: bipush 1
      // 091: iadd
      // 092: putfield sakura/ui/PearlChargeState.intVal1 I
      // 095: getstatic sakura/ui/UiEnum1.field2 Lsakura/ui/UiEnum1;
      // 098: goto 14f
      // 09b: iload 3
      // 09c: aload 5
      // 09e: ifnull 0b8
      // 0a1: aload 0
      // 0a2: getfield sakura/ui/PearlChargeState.intVal1 I
      // 0a5: if_icmplt 0cc
      // 0a8: goto 0af
      // 0ab: invokestatic sakura/ui/PearlChargeState.fn3 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0ae: athrow
      // 0af: iload 4
      // 0b1: goto 0b8
      // 0b4: invokestatic sakura/ui/PearlChargeState.fn3 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0b7: athrow
      // 0b8: ifeq 0cc
      // 0bb: aload 0
      // 0bc: getstatic sakura/ui/UiEnum4.field4 Lsakura/ui/UiEnum4;
      // 0bf: putfield sakura/ui/PearlChargeState.field1 Lsakura/ui/UiEnum4;
      // 0c2: getstatic sakura/ui/UiEnum1.field3 Lsakura/ui/UiEnum1;
      // 0c5: goto 14f
      // 0c8: invokestatic sakura/ui/PearlChargeState.fn3 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0cb: athrow
      // 0cc: getstatic sakura/ui/UiEnum1.field1 Lsakura/ui/UiEnum1;
      // 0cf: goto 14f
      // 0d2: lload 1
      // 0d3: aload 0
      // 0d4: getfield sakura/ui/PearlChargeState.longVal1 J
      // 0d7: lcmp
      // 0d8: ifge 0e5
      // 0db: getstatic sakura/ui/UiEnum1.field1 Lsakura/ui/UiEnum1;
      // 0de: goto 14f
      // 0e1: invokestatic sakura/ui/PearlChargeState.fn3 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0e4: athrow
      // 0e5: aload 0
      // 0e6: getstatic sakura/ui/UiEnum4.field6 Lsakura/ui/UiEnum4;
      // 0e9: putfield sakura/ui/PearlChargeState.field1 Lsakura/ui/UiEnum4;
      // 0ec: aload 0
      // 0ed: iload 3
      // 0ee: bipush 1
      // 0ef: iadd
      // 0f0: putfield sakura/ui/PearlChargeState.intVal1 I
      // 0f3: getstatic sakura/ui/UiEnum1.field4 Lsakura/ui/UiEnum1;
      // 0f6: goto 14f
      // 0f9: iload 3
      // 0fa: aload 5
      // 0fc: ifnull 116
      // 0ff: aload 0
      // 100: getfield sakura/ui/PearlChargeState.intVal1 I
      // 103: if_icmplt 12a
      // 106: goto 10d
      // 109: invokestatic sakura/ui/PearlChargeState.fn3 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 10c: athrow
      // 10d: iload 4
      // 10f: goto 116
      // 112: invokestatic sakura/ui/PearlChargeState.fn3 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 115: athrow
      // 116: ifeq 12a
      // 119: aload 0
      // 11a: getstatic sakura/ui/UiEnum4.field7 Lsakura/ui/UiEnum4;
      // 11d: putfield sakura/ui/PearlChargeState.field1 Lsakura/ui/UiEnum4;
      // 120: getstatic sakura/ui/UiEnum1.field5 Lsakura/ui/UiEnum1;
      // 123: goto 14f
      // 126: invokestatic sakura/ui/PearlChargeState.fn3 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 129: athrow
      // 12a: getstatic sakura/ui/UiEnum1.field1 Lsakura/ui/UiEnum1;
      // 12d: goto 14f
      // 130: iload 3
      // 131: aload 0
      // 132: getfield sakura/ui/PearlChargeState.intVal1 I
      // 135: if_icmpge 142
      // 138: getstatic sakura/ui/UiEnum1.field1 Lsakura/ui/UiEnum1;
      // 13b: goto 14f
      // 13e: invokestatic sakura/ui/PearlChargeState.fn3 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 141: athrow
      // 142: aload 0
      // 143: invokevirtual sakura/ui/PearlChargeState.fn579 ()V
      // 146: getstatic sakura/ui/UiEnum1.field6 Lsakura/ui/UiEnum1;
      // 149: goto 14f
      // 14c: getstatic sakura/ui/UiEnum1.field1 Lsakura/ui/UiEnum1;
      // 14f: areturn
      return UiEnum1.field1;
   }

   public void fn1(boolean param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/ui/CombatTargetTracker.fn603 ()[Ljava/lang/String;
      // 03: astore 4
      // 05: aload 0
      // 06: getfield sakura/ui/PearlChargeState.field1 Lsakura/ui/UiEnum4;
      // 09: getstatic sakura/ui/UiEnum4.field4 Lsakura/ui/UiEnum4;
      // 0c: if_acmpeq 1d
      // 0f: new java/lang/IllegalStateException
      // 12: dup
      // 13: ldc "No pearl use pending"
      // 15: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 18: athrow
      // 19: invokestatic sakura/ui/PearlChargeState.fn3 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1c: athrow
      // 1d: iload 1
      // 1e: ifne 31
      // 21: aload 0
      // 22: invokevirtual sakura/ui/PearlChargeState.fn579 ()V
      // 25: aload 4
      // 27: ifnonnull 49
      // 2a: goto 31
      // 2d: invokestatic sakura/ui/PearlChargeState.fn3 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 30: athrow
      // 31: aload 0
      // 32: getstatic sakura/ui/UiEnum4.field5 Lsakura/ui/UiEnum4;
      // 35: putfield sakura/ui/PearlChargeState.field1 Lsakura/ui/UiEnum4;
      // 38: aload 0
      // 39: lload 2
      // 3a: aload 0
      // 3b: getfield sakura/ui/PearlChargeState.longVal3 J
      // 3e: ladd
      // 3f: putfield sakura/ui/PearlChargeState.longVal1 J
      // 42: goto 49
      // 45: invokestatic sakura/ui/PearlChargeState.fn3 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 48: athrow
      // 49: return
   }

   public void fn1(boolean param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/ui/CombatTargetTracker.fn603 ()[Ljava/lang/String;
      // 03: astore 3
      // 04: aload 0
      // 05: getfield sakura/ui/PearlChargeState.field1 Lsakura/ui/UiEnum4;
      // 08: getstatic sakura/ui/UiEnum4.field7 Lsakura/ui/UiEnum4;
      // 0b: if_acmpeq 1c
      // 0e: new java/lang/IllegalStateException
      // 11: dup
      // 12: ldc "No charge use pending"
      // 14: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 17: athrow
      // 18: invokestatic sakura/ui/PearlChargeState.fn3 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1b: athrow
      // 1c: iload 1
      // 1d: ifne 2f
      // 20: aload 0
      // 21: invokevirtual sakura/ui/PearlChargeState.fn579 ()V
      // 24: aload 3
      // 25: ifnonnull 44
      // 28: goto 2f
      // 2b: invokestatic sakura/ui/PearlChargeState.fn3 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2e: athrow
      // 2f: aload 0
      // 30: getstatic sakura/ui/UiEnum4.field8 Lsakura/ui/UiEnum4;
      // 33: putfield sakura/ui/PearlChargeState.field1 Lsakura/ui/UiEnum4;
      // 36: aload 0
      // 37: iload 2
      // 38: bipush 1
      // 39: iadd
      // 3a: putfield sakura/ui/PearlChargeState.intVal1 I
      // 3d: goto 44
      // 40: invokestatic sakura/ui/PearlChargeState.fn3 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 43: athrow
      // 44: return
   }

   public void fn579() {
      this.field1 = UiEnum4.field1;
   }

   private static IllegalStateException fn3(IllegalStateException var0) {
      return var0;
   }
}
