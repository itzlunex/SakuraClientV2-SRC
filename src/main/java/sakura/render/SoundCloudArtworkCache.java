package sakura.render;

import java.awt.image.BufferedImage;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Supplier;
import net.minecraft.class_1011;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import sakura.module.Module;

public final class SoundCloudArtworkCache implements AutoCloseable {
   private static final AtomicLong field1 = new AtomicLong();
   private static long longVal1;
   private final Map<String, RenderRecord2> map1 = new LinkedHashMap<>(64, 0.75F, true);
   private final Queue<RenderRecord1> field2 = new ArrayDeque<>();
   private final int intVal1;
   private final Set<String> set1 = ConcurrentHashMap.newKeySet();
   private final Queue<RenderRecord3> field3 = new ConcurrentLinkedQueue<>();
   private final ExecutorService field4 = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1x = new Thread(var0, "SoundCloud typography");
      var1x.setDaemon(true);
      return var1x;
   });
   private volatile boolean flag1;

   public static void fn664() {
      longVal1++;
   }

   public SoundCloudArtworkCache() {
      this(160);
   }

   public SoundCloudArtworkCache(int var1) {
      this.intVal1 = Math.max(16, var1);
   }

   public boolean fn3(RenderRecord2 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/render/LyricsRenderEngine.fn693 ()[Lsakura/module/Module;
      // 03: astore 2
      // 04: aload 1
      // 05: ifnull 2b
      // 08: aload 0
      // 09: getfield sakura/render/SoundCloudArtworkCache.map1 Ljava/util/Map;
      // 0c: aload 1
      // 0d: invokeinterface java/util/Map.containsValue (Ljava/lang/Object;)Z 2
      // 12: aload 2
      // 13: ifnonnull 28
      // 16: goto 1d
      // 19: invokestatic sakura/render/SoundCloudArtworkCache.fn7 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 1c: athrow
      // 1d: ifeq 2b
      // 20: goto 27
      // 23: invokestatic sakura/render/SoundCloudArtworkCache.fn7 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 26: athrow
      // 27: bipush 1
      // 28: goto 2c
      // 2b: bipush 0
      // 2c: ireturn
      return false;
   }

   public RenderRecord2 fn1(String param1, Supplier<BufferedImage> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/render/LyricsRenderEngine.fn693 ()[Lsakura/module/Module;
      // 03: aload 1
      // 04: astore 4
      // 06: aload 0
      // 07: getfield sakura/render/SoundCloudArtworkCache.map1 Ljava/util/Map;
      // 0a: aload 4
      // 0c: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 11: checkcast sakura/render/RenderRecord2
      // 14: astore 5
      // 16: astore 3
      // 17: aload 5
      // 19: aload 3
      // 1a: ifnonnull 29
      // 1d: ifnull 2a
      // 20: goto 27
      // 23: invokestatic sakura/render/SoundCloudArtworkCache.fn7 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 26: athrow
      // 27: aload 5
      // 29: areturn
      // 2a: aload 0
      // 2b: getfield sakura/render/SoundCloudArtworkCache.set1 Ljava/util/Set;
      // 2e: invokeinterface java/util/Set.size ()I 1
      // 33: aload 3
      // 34: ifnonnull 60
      // 37: bipush 32
      // 39: if_icmpge 76
      // 3c: goto 43
      // 3f: invokestatic sakura/render/SoundCloudArtworkCache.fn7 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 42: athrow
      // 43: aload 0
      // 44: aload 3
      // 45: ifnonnull 64
      // 48: goto 4f
      // 4b: invokestatic sakura/render/SoundCloudArtworkCache.fn7 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 4e: athrow
      // 4f: getfield sakura/render/SoundCloudArtworkCache.set1 Ljava/util/Set;
      // 52: aload 4
      // 54: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 59: goto 60
      // 5c: invokestatic sakura/render/SoundCloudArtworkCache.fn7 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 5f: athrow
      // 60: ifeq 76
      // 63: aload 0
      // 64: getfield sakura/render/SoundCloudArtworkCache.field4 Ljava/util/concurrent/ExecutorService;
      // 67: aload 0
      // 68: aload 2
      // 69: aload 4
      // 6b: invokedynamic run (Lsakura/render/SoundCloudArtworkCache;Ljava/util/function/Supplier;Ljava/lang/String;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, sakura/render/SoundCloudArtworkCache.fn1 (Ljava/util/function/Supplier;Ljava/lang/String;)V, ()V ]
      // 70: invokeinterface java/util/concurrent/ExecutorService.submit (Ljava/lang/Runnable;)Ljava/util/concurrent/Future; 2
      // 75: pop
      // 76: aconst_null
      // 77: areturn
      return null;
   }

   public RenderRecord2 fn2(String param1, Supplier<BufferedImage> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/render/LyricsRenderEngine.fn693 ()[Lsakura/module/Module;
      // 03: aload 0
      // 04: getfield sakura/render/SoundCloudArtworkCache.map1 Ljava/util/Map;
      // 07: aload 1
      // 08: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0d: checkcast sakura/render/RenderRecord2
      // 10: astore 4
      // 12: astore 3
      // 13: aload 4
      // 15: aload 3
      // 16: ifnonnull 92
      // 19: ifnonnull 90
      // 1c: goto 23
      // 1f: invokestatic sakura/render/SoundCloudArtworkCache.fn7 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 22: athrow
      // 23: aload 0
      // 24: aload 3
      // 25: ifnonnull 49
      // 28: goto 2f
      // 2b: invokestatic sakura/render/SoundCloudArtworkCache.fn7 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 2e: athrow
      // 2f: getfield sakura/render/SoundCloudArtworkCache.flag1 Z
      // 32: ifne 90
      // 35: goto 3c
      // 38: invokestatic sakura/render/SoundCloudArtworkCache.fn7 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 3b: athrow
      // 3c: aload 2
      // 3d: invokeinterface java/util/function/Supplier.get ()Ljava/lang/Object; 1
      // 42: goto 49
      // 45: invokestatic sakura/render/SoundCloudArtworkCache.fn7 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 48: athrow
      // 49: checkcast java/awt/image/BufferedImage
      // 4c: astore 5
      // 4e: aload 5
      // 50: aload 3
      // 51: ifnonnull 60
      // 54: ifnull 8e
      // 57: goto 5e
      // 5a: invokestatic sakura/render/SoundCloudArtworkCache.fn7 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 5d: athrow
      // 5e: aload 5
      // 60: invokevirtual java/awt/image/BufferedImage.getWidth ()I
      // 63: aload 3
      // 64: ifnonnull 7d
      // 67: ifle 8e
      // 6a: goto 71
      // 6d: invokestatic sakura/render/SoundCloudArtworkCache.fn7 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 70: athrow
      // 71: aload 5
      // 73: invokevirtual java/awt/image/BufferedImage.getHeight ()I
      // 76: goto 7d
      // 79: invokestatic sakura/render/SoundCloudArtworkCache.fn7 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 7c: athrow
      // 7d: ifle 8e
      // 80: aload 0
      // 81: aload 1
      // 82: aload 5
      // 84: invokevirtual sakura/render/SoundCloudArtworkCache.fn1 (Ljava/lang/String;Ljava/awt/image/BufferedImage;)Lsakura/render/RenderRecord2;
      // 87: goto 8f
      // 8a: invokestatic sakura/render/SoundCloudArtworkCache.fn7 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 8d: athrow
      // 8e: aconst_null
      // 8f: areturn
      // 90: aload 4
      // 92: areturn
      return null;
   }

   public void fn665() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/render/LyricsRenderEngine.fn693 ()[Lsakura/module/Module;
      // 03: astore 1
      // 04: aload 0
      // 05: getfield sakura/render/SoundCloudArtworkCache.field2 Ljava/util/Queue;
      // 08: invokeinterface java/util/Queue.isEmpty ()Z 1
      // 0d: ifne 63
      // 10: getstatic sakura/render/SoundCloudArtworkCache.longVal1 J
      // 13: aload 0
      // 14: getfield sakura/render/SoundCloudArtworkCache.field2 Ljava/util/Queue;
      // 17: invokeinterface java/util/Queue.peek ()Ljava/lang/Object; 1
      // 1c: checkcast sakura/render/RenderRecord1
      // 1f: invokevirtual sakura/render/RenderRecord1.longVal1 ()J
      // 22: lsub
      // 23: aload 1
      // 24: ifnonnull 66
      // 27: aload 1
      // 28: ifnonnull 66
      // 2b: goto 32
      // 2e: invokestatic sakura/render/SoundCloudArtworkCache.fn7 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 31: athrow
      // 32: ldc2_w 2
      // 35: lcmp
      // 36: ifle 63
      // 39: goto 40
      // 3c: invokestatic sakura/render/SoundCloudArtworkCache.fn7 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 3f: athrow
      // 40: invokestatic net/minecraft/class_310.method_1551 ()Lnet/minecraft/class_310;
      // 43: invokevirtual net/minecraft/class_310.method_1531 ()Lnet/minecraft/class_1060;
      // 46: aload 0
      // 47: getfield sakura/render/SoundCloudArtworkCache.field2 Ljava/util/Queue;
      // 4a: invokeinterface java/util/Queue.remove ()Ljava/lang/Object; 1
      // 4f: checkcast sakura/render/RenderRecord1
      // 52: invokevirtual sakura/render/RenderRecord1.mcObj1 ()Lnet/minecraft/class_2960;
      // 55: invokevirtual net/minecraft/class_1060.method_4615 (Lnet/minecraft/class_2960;)V
      // 58: aload 1
      // 59: ifnull 04
      // 5c: goto 63
      // 5f: invokestatic sakura/render/SoundCloudArtworkCache.fn7 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 62: athrow
      // 63: ldc2_w 2000000
      // 66: lstore 2
      // 67: bipush 0
      // 68: istore 4
      // 6a: iload 4
      // 6c: bipush 3
      // 6d: if_icmpge de
      // 70: lload 2
      // 71: lconst_0
      // 72: lcmp
      // 73: ifle de
      // 76: aload 0
      // 77: getfield sakura/render/SoundCloudArtworkCache.field3 Ljava/util/Queue;
      // 7a: invokeinterface java/util/Queue.poll ()Ljava/lang/Object; 1
      // 7f: checkcast sakura/render/RenderRecord3
      // 82: astore 5
      // 84: aload 1
      // 85: ifnonnull da
      // 88: aload 5
      // 8a: ifnonnull 9f
      // 8d: goto 94
      // 90: invokestatic sakura/render/SoundCloudArtworkCache.fn7 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 93: athrow
      // 94: aload 1
      // 95: ifnull de
      // 98: goto 9f
      // 9b: invokestatic sakura/render/SoundCloudArtworkCache.fn7 (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 9e: athrow
      // 9f: aload 0
      // a0: aload 5
      // a2: invokevirtual sakura/render/RenderRecord3.str1 ()Ljava/lang/String;
      // a5: aload 5
      // a7: invokevirtual sakura/render/RenderRecord3.intVal1 ()I
      // aa: aload 5
      // ac: invokevirtual sakura/render/RenderRecord3.intVal2 ()I
      // af: aload 5
      // b1: invokevirtual sakura/render/RenderRecord3.arr1 ()[I
      // b4: invokevirtual sakura/render/SoundCloudArtworkCache.fn2 (Ljava/lang/String;II[I)Lsakura/render/RenderRecord2;
      // b7: pop
      // b8: aload 0
      // b9: getfield sakura/render/SoundCloudArtworkCache.set1 Ljava/util/Set;
      // bc: aload 5
      // be: invokevirtual sakura/render/RenderRecord3.str1 ()Ljava/lang/String;
      // c1: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // c6: pop
      // c7: lload 2
      // c8: aload 5
      // ca: invokevirtual sakura/render/RenderRecord3.intVal1 ()I
      // cd: i2l
      // ce: aload 5
      // d0: invokevirtual sakura/render/RenderRecord3.intVal2 ()I
      // d3: i2l
      // d4: lmul
      // d5: lsub
      // d6: lstore 2
      // d7: iinc 4 1
      // da: aload 1
      // db: ifnull 6a
      // de: return
   }

   private RenderRecord2 fn1(String var1, BufferedImage var2) {
      return this.fn2(var1, var2.getWidth(), var2.getHeight(), var2.getRGB(0, 0, var2.getWidth(), var2.getHeight(), null, 0, var2.getWidth()));
   }

   private RenderRecord2 fn2(String var1, int var2, int var3, int[] var4) {
      RenderRecord2 var16 = null;
      class_1011 var6 = new class_1011(var2, var3, false);
      Module[] var10000 = LyricsRenderEngine.fn693();
      int var7 = 0;
      Module[] var5 = var10000;
      int var8 = 0;

      while (var7 < var3) {
         int var9 = 0;

         while (true) {
            if (var9 < var2) {
               try {
                  var6.method_61941(var9, var7, var4[var8++]);
                  var9++;
                  if (var5 != null) {
                     break;
                  }

                  if (var5 == null) {
                     continue;
                  }
               } catch (RuntimeException var14) {
                  throw fn7(var14);
               }
            }

            var7++;
            break;
         }

         if (var5 != null) {
            break;
         }
      }

      class_2960 var15 = class_2960.method_60655("skiddon-debug", "cached/" + field1.getAndIncrement());
      RenderHelper7 var10 = new RenderHelper7("SoundCloud cached asset", var6);
      class_310.method_1551().method_1531().method_4616(var15, var10);
      RenderRecord2 var11 = new RenderRecord2(var15, var2, var3);
      this.map1.put(var1, var11);

      while (true) {
         if (this.map1.size() > this.intVal1) {
            Iterator var12 = this.map1.entrySet().iterator();
            var16 = (RenderRecord2)((Entry)var12.next()).getValue();
            if (var5 != null) {
               break;
            }

            RenderRecord2 var13 = var16;
            var12.remove();
            this.field2.add(new RenderRecord1(var13.mcObj1(), longVal1));
            if (var5 == null) {
               continue;
            }
         }

         var16 = var11;
         break;
      }

      return var16;
   }

   @Override
   public void close() {
      Module[] var10000 = LyricsRenderEngine.fn693();
      this.flag1 = true;
      this.field4.shutdownNow();
      this.field3.clear();
      this.set1.clear();
      Iterator var2 = this.map1.values().iterator();
      Module[] var1 = var10000;

      while (true) {
         if (var2.hasNext()) {
            RenderRecord2 var3 = (RenderRecord2)var2.next();

            try {
               class_310.method_1551().method_1531().method_4615(var3.mcObj1());
               if (var1 != null) {
                  break;
               }

               if (var1 == null) {
                  continue;
               }
            } catch (RuntimeException var5) {
               throw fn7(var5);
            }
         }

         var2 = this.field2.iterator();
         break;
      }

      while (true) {
         if (var2.hasNext()) {
            RenderRecord1 var6 = (RenderRecord1)var2.next();

            try {
               class_310.method_1551().method_1531().method_4615(var6.mcObj1());
               if (var1 != null) {
                  break;
               }

               if (var1 == null) {
                  continue;
               }
            } catch (RuntimeException var4) {
               throw fn7(var4);
            }
         }

         this.field2.clear();
         this.map1.clear();
         break;
      }
   }

   private static RuntimeException fn7(RuntimeException var0) {
      return var0;
   }
}
