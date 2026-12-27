package sakura.ui;

public final class UiHelper3 {
   private UiEnum3 field1;
   private long longVal1;
   private long longVal2;
   private long longVal3;
   private long longVal4;
   private long longVal5;
   private long longVal6;
   private long longVal7;
   private static String str1;

   public UiHelper3() {
      this.field1 = UiEnum3.field1;
   }

   public UiEnum3 fn548() {
      return this.field1;
   }

   public boolean fn549() {
      try {
         if (this.field1 != UiEnum3.field1) {
            return true;
         }
      } catch (IllegalStateException var1) {
         throw fn2(var1);
      }

      return false;
   }

   private void fn1(UiEnum3 var1, long var2, long var4) {
      this.field1 = var1;
      this.longVal1 = var2;
      this.longVal2 = var2 + Math.max(100000000L, var4);
   }

   public void fn1(long param1, long param3, long param5, long param7, long param9, long param11) {
      if (this.fn549()) {
         throw new IllegalStateException(str1);
      }
      this.longVal3 = param3;
      this.longVal4 = param5;
      this.longVal5 = param7;
      this.longVal6 = param9;
      this.longVal7 = param11;
      this.fn1(UiEnum3.field2, param1, param3);
   }

   public double fn5(long var1) {
      long var3 = Math.max(1L, this.longVal2 - this.longVal1);
      return Math.max(0.0, Math.min(1.0, (double)(var1 - this.longVal1) / var3));
   }

   public UiEnum2 fn2(long param1, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/ui/CombatTargetTracker.fn603 ()[Ljava/lang/String;
      // 003: astore 4
      // 005: aload 0
      // 006: aload 4
      // 008: ifnull 047
      // 00b: getfield sakura/ui/UiHelper3.field1 Lsakura/ui/UiEnum3;
      // 00e: getstatic sakura/ui/UiEnum3.field6 Lsakura/ui/UiEnum3;
      // 011: if_acmpne 046
      // 014: goto 01b
      // 017: invokestatic sakura/ui/UiHelper3.fn2 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 01a: athrow
      // 01b: iload 3
      // 01c: aload 4
      // 01e: ifnull 04a
      // 021: goto 028
      // 024: invokestatic sakura/ui/UiHelper3.fn2 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 027: athrow
      // 028: ifeq 046
      // 02b: goto 032
      // 02e: invokestatic sakura/ui/UiHelper3.fn2 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 031: athrow
      // 032: aload 0
      // 033: getstatic sakura/ui/UiEnum3.field7 Lsakura/ui/UiEnum3;
      // 036: lload 1
      // 037: aload 0
      // 038: getfield sakura/ui/UiHelper3.longVal7 J
      // 03b: invokevirtual sakura/ui/UiHelper3.fn1 (Lsakura/ui/UiEnum3;JJ)V
      // 03e: getstatic sakura/ui/UiEnum2.field1 Lsakura/ui/UiEnum2;
      // 041: areturn
      // 042: invokestatic sakura/ui/UiHelper3.fn2 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 045: athrow
      // 046: aload 0
      // 047: invokevirtual sakura/ui/UiHelper3.fn549 ()Z
      // 04a: aload 4
      // 04c: ifnull 066
      // 04f: ifeq 075
      // 052: goto 059
      // 055: invokestatic sakura/ui/UiHelper3.fn2 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 058: athrow
      // 059: lload 1
      // 05a: aload 0
      // 05b: getfield sakura/ui/UiHelper3.longVal2 J
      // 05e: lcmp
      // 05f: goto 066
      // 062: invokestatic sakura/ui/UiHelper3.fn2 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 065: athrow
      // 066: aload 4
      // 068: ifnull 090
      // 06b: ifge 07d
      // 06e: goto 075
      // 071: invokestatic sakura/ui/UiHelper3.fn2 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 074: athrow
      // 075: getstatic sakura/ui/UiEnum2.field1 Lsakura/ui/UiEnum2;
      // 078: areturn
      // 079: invokestatic sakura/ui/UiHelper3.fn2 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 07c: athrow
      // 07d: aload 0
      // 07e: aload 4
      // 080: ifnull 0b9
      // 083: getfield sakura/ui/UiHelper3.field1 Lsakura/ui/UiEnum3;
      // 086: invokevirtual sakura/ui/UiEnum3.ordinal ()I
      // 089: goto 090
      // 08c: invokestatic sakura/ui/UiHelper3.fn2 (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 08f: athrow
      // 090: tableswitch 131 1 6 40 58 76 94 111 121
      // 0b8: aload 0
      // 0b9: getstatic sakura/ui/UiEnum3.field3 Lsakura/ui/UiEnum3;
      // 0bc: lload 1
      // 0bd: aload 0
      // 0be: getfield sakura/ui/UiHelper3.longVal4 J
      // 0c1: invokevirtual sakura/ui/UiHelper3.fn1 (Lsakura/ui/UiEnum3;JJ)V
      // 0c4: getstatic sakura/ui/UiEnum2.field2 Lsakura/ui/UiEnum2;
      // 0c7: goto 116
      // 0ca: aload 0
      // 0cb: getstatic sakura/ui/UiEnum3.field4 Lsakura/ui/UiEnum3;
      // 0ce: lload 1
      // 0cf: aload 0
      // 0d0: getfield sakura/ui/UiHelper3.longVal5 J
      // 0d3: invokevirtual sakura/ui/UiHelper3.fn1 (Lsakura/ui/UiEnum3;JJ)V
      // 0d6: getstatic sakura/ui/UiEnum2.field3 Lsakura/ui/UiEnum2;
      // 0d9: goto 116
      // 0dc: aload 0
      // 0dd: getstatic sakura/ui/UiEnum3.field5 Lsakura/ui/UiEnum3;
      // 0e0: lload 1
      // 0e1: aload 0
      // 0e2: getfield sakura/ui/UiHelper3.longVal6 J
      // 0e5: invokevirtual sakura/ui/UiHelper3.fn1 (Lsakura/ui/UiEnum3;JJ)V
      // 0e8: getstatic sakura/ui/UiEnum2.field4 Lsakura/ui/UiEnum2;
      // 0eb: goto 116
      // 0ee: aload 0
      // 0ef: getstatic sakura/ui/UiEnum3.field6 Lsakura/ui/UiEnum3;
      // 0f2: lload 1
      // 0f3: ldc2_w 2000000000
      // 0f6: invokevirtual sakura/ui/UiHelper3.fn1 (Lsakura/ui/UiEnum3;JJ)V
      // 0f9: getstatic sakura/ui/UiEnum2.field5 Lsakura/ui/UiEnum2;
      // 0fc: goto 116
      // 0ff: aload 0
      // 100: invokevirtual sakura/ui/UiHelper3.fn550 ()V
      // 103: getstatic sakura/ui/UiEnum2.field7 Lsakura/ui/UiEnum2;
      // 106: goto 116
      // 109: aload 0
      // 10a: invokevirtual sakura/ui/UiHelper3.fn550 ()V
      // 10d: getstatic sakura/ui/UiEnum2.field6 Lsakura/ui/UiEnum2;
      // 110: goto 116
      // 113: getstatic sakura/ui/UiEnum2.field1 Lsakura/ui/UiEnum2;
      // 116: areturn
      return null;
   }

   public void fn550() {
      this.field1 = UiEnum3.field1;
      this.longVal1 = this.longVal2 = 0L;
   }

   private static IllegalStateException fn2(IllegalStateException var0) {
      return var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      long[] IllIlIlIIlIlIllllI = null;
      char[] var10003 = "\u0003#+\u0016aoVb=,\u001dnbA%".toCharArray();
      int var10004 = var10003.length;
      int var8 = 0;
      byte var25 = 99;
      char[] var10002 = var10003;
      int var16 = var10004;
      char[] var31;
      byte var37;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var31 = var10003;
         var10005 = var8;
         char var10008 = var10003[var8];
         var10007 = 99;
         var10006 = var10008;
         switch (var8 % 7) {
            case 0:
               var37 = 33;
               break;
            case 1:
               var37 = 44;
               break;
            case 2:
               var37 = 58;
               break;
            case 3:
               var37 = 16;
               break;
            case 4:
               var37 = 99;
               break;
            case 5:
               var37 = 104;
               break;
            default:
               var37 = 76;
         }
      } else {
         var25 = 99;
         var16 = var10004;
         if (var10004 <= var8) {
            String var29 = new String(var10003).intern();
            int var21 = -1;
            str1 = var29;
            long var9 = 1230992987107396992L;
            long[] var14 = new long[2];
            int var11 = 0;
            String var12 = ",*ÚY\u0004\u009b\u008dã\u001eÉüð\u008akt¯";
            int var13 = ",*ÚY\u0004\u009b\u008dã\u001eÉüð\u008akt¯".length();
            int var10 = 0;
            do {
               var21 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var21, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               var21 = var11++;
               long var35 = (
                     (var15[0] & 255L) << 56
                        | (var15[1] & 255L) << 48
                        | (var15[2] & 255L) << 40
                        | (var15[3] & 255L) << 32
                        | (var15[4] & 255L) << 24
                        | (var15[5] & 255L) << 16
                        | (var15[6] & 255L) << 8
                        | var15[7] & 255L
                  )
                  ^ var9;
               byte var30 = -1;
               var14[var21] = var35;
            } while (var10 < var13);

            IllIlIlIIlIlIllllI = var14;

            break label999;
         }

         var31 = var10003;
         var10005 = var8;
         char var38 = var10003[var8];
         var10007 = 99;
         var10006 = var38;
         switch (var8 % 7) {
            case 0:
               var37 = 33;
               break;
            case 1:
               var37 = 44;
               break;
            case 2:
               var37 = 58;
               break;
            case 3:
               var37 = 16;
               break;
            case 4:
               var37 = 99;
               break;
            case 5:
               var37 = 104;
               break;
            default:
               var37 = 76;
         }
      }

      while (true) {
         var31[var10005] = (char)(var10006 ^ var10007 ^ var37);
         var8++;
         if (var25 == 0) {
            var31 = var10002;
            var10005 = var25;
            char var40 = var10002[var25];
            var10007 = var25;
            var10006 = var40;
            switch (var8 % 7) {
               case 0:
                  var37 = 33;
                  break;
               case 1:
                  var37 = 44;
                  break;
               case 2:
                  var37 = 58;
                  break;
               case 3:
                  var37 = 16;
                  break;
               case 4:
                  var37 = 99;
                  break;
               case 5:
                  var37 = 104;
                  break;
               default:
                  var37 = 76;
            }
         } else {
            if (var16 <= var8) {
               String var27 = new String(var10002).intern();
               int var18 = -1;
               str1 = var27;
               long var0 = 1230992987107396992L;
               long[] var6 = new long[2];
               int var3 = 0;
               String var4 = ",*ÚY\u0004\u009b\u008dã\u001eÉüð\u008akt¯";
               int var5 = ",*ÚY\u0004\u009b\u008dã\u001eÉüð\u008akt¯".length();
               int var2 = 0;
               do {
                  var18 = var2;
                  var2 += 8;
                  byte[] var7 = var4.substring(var18, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  var18 = var3++;
                  long var34 = (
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
                  byte var28 = -1;
                  var6[var18] = var34;
               } while (var2 < var5);

               IllIlIlIIlIlIllllI = var6;

               break label999;
            }

            var31 = var10002;
            var10005 = var8;
            char var39 = var10002[var8];
            var10007 = var25;
            var10006 = var39;
            switch (var8 % 7) {
               case 0:
                  var37 = 33;
                  break;
               case 1:
                  var37 = 44;
                  break;
               case 2:
                  var37 = 58;
                  break;
               case 3:
                  var37 = 16;
                  break;
               case 4:
                  var37 = 99;
                  break;
               case 5:
                  var37 = 104;
                  break;
               default:
                  var37 = 76;
            }
         }
      }
         }
   }
}
