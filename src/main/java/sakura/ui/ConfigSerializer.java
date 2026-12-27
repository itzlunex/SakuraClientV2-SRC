package sakura.ui;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import sakura.event.EventHelper6;
import sakura.hud.SakuraPaths;
import sakura.math.SakuraBootstrap;
import sakura.module.Module;

public final class ConfigSerializer {
   public static final Path field1 = SakuraPaths.field1.resolve("sakura-profiles");
   private static volatile JsonObject field2 = new JsonObject();

   public static JsonObject fn581() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/ui/CombatTargetTracker.fn603 ()[Ljava/lang/String;
      // 003: new com/google/gson/JsonObject
      // 006: dup
      // 007: invokespecial com/google/gson/JsonObject.<init> ()V
      // 00a: astore 1
      // 00b: astore 0
      // 00c: aload 1
      // 00d: ldc "version"
      // 00f: bipush 1
      // 010: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 013: invokevirtual com/google/gson/JsonObject.addProperty (Ljava/lang/String;Ljava/lang/Number;)V
      // 016: new com/google/gson/JsonObject
      // 019: dup
      // 01a: invokespecial com/google/gson/JsonObject.<init> ()V
      // 01d: astore 2
      // 01e: getstatic sakura/ui/ConfigSerializer.field2 Lcom/google/gson/JsonObject;
      // 021: ldc "modules"
      // 023: aload 0
      // 024: ifnull 040
      // 027: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 02a: ifeq 046
      // 02d: goto 034
      // 030: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 033: athrow
      // 034: getstatic sakura/ui/ConfigSerializer.field2 Lcom/google/gson/JsonObject;
      // 037: ldc "modules"
      // 039: goto 040
      // 03c: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 03f: athrow
      // 040: invokevirtual com/google/gson/JsonObject.getAsJsonObject (Ljava/lang/String;)Lcom/google/gson/JsonObject;
      // 043: goto 04d
      // 046: new com/google/gson/JsonObject
      // 049: dup
      // 04a: invokespecial com/google/gson/JsonObject.<init> ()V
      // 04d: astore 3
      // 04e: aload 3
      // 04f: invokevirtual com/google/gson/JsonObject.entrySet ()Ljava/util/Set;
      // 052: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 057: astore 4
      // 059: aload 4
      // 05b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 060: ifeq 0b0
      // 063: aload 4
      // 065: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 06a: checkcast java/util/Map$Entry
      // 06d: astore 5
      // 06f: aload 5
      // 071: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 076: checkcast java/lang/String
      // 079: invokestatic sakura/ui/ConfigCodec.fn81 (Ljava/lang/String;)Z
      // 07c: aload 0
      // 07d: ifnull 0c4
      // 080: ifne 0ac
      // 083: goto 08a
      // 086: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 089: athrow
      // 08a: aload 2
      // 08b: aload 5
      // 08d: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 092: checkcast java/lang/String
      // 095: aload 5
      // 097: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 09c: checkcast com/google/gson/JsonElement
      // 09f: invokestatic sakura/ui/ConfigSerializer.fn2 (Lcom/google/gson/JsonElement;)Lcom/google/gson/JsonElement;
      // 0a2: invokevirtual com/google/gson/JsonObject.add (Ljava/lang/String;Lcom/google/gson/JsonElement;)V
      // 0a5: goto 0ac
      // 0a8: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0ab: athrow
      // 0ac: aload 0
      // 0ad: ifnonnull 059
      // 0b0: invokestatic sakura/math/SakuraBootstrap.fn624 ()Lsakura/core/CoreHelper95;
      // 0b3: invokevirtual sakura/core/CoreHelper95.fn328 ()Ljava/util/List;
      // 0b6: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0bb: astore 4
      // 0bd: aload 4
      // 0bf: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0c4: ifeq 273
      // 0c7: aload 4
      // 0c9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0ce: checkcast sakura/module/Module
      // 0d1: astore 5
      // 0d3: aload 2
      // 0d4: aload 5
      // 0d6: invokevirtual sakura/module/Module.fn269 ()Ljava/lang/String;
      // 0d9: aload 0
      // 0da: ifnull 276
      // 0dd: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 0e0: aload 0
      // 0e1: ifnull 113
      // 0e4: goto 0eb
      // 0e7: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0ea: athrow
      // 0eb: ifeq 129
      // 0ee: goto 0f5
      // 0f1: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0f4: athrow
      // 0f5: aload 2
      // 0f6: aload 5
      // 0f8: invokevirtual sakura/module/Module.fn269 ()Ljava/lang/String;
      // 0fb: aload 0
      // 0fc: ifnull 123
      // 0ff: goto 106
      // 102: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 105: athrow
      // 106: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 109: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 10c: goto 113
      // 10f: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 112: athrow
      // 113: ifeq 129
      // 116: aload 2
      // 117: aload 5
      // 119: invokevirtual sakura/module/Module.fn269 ()Ljava/lang/String;
      // 11c: goto 123
      // 11f: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 122: athrow
      // 123: invokevirtual com/google/gson/JsonObject.getAsJsonObject (Ljava/lang/String;)Lcom/google/gson/JsonObject;
      // 126: goto 130
      // 129: new com/google/gson/JsonObject
      // 12c: dup
      // 12d: invokespecial com/google/gson/JsonObject.<init> ()V
      // 130: astore 6
      // 132: aload 6
      // 134: ldc "enabled"
      // 136: aload 5
      // 138: invokevirtual sakura/module/Module.fn273 ()Z
      // 13b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 13e: invokevirtual com/google/gson/JsonObject.addProperty (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 141: aload 6
      // 143: ldc "key"
      // 145: aload 5
      // 147: invokevirtual sakura/module/Module.fn275 ()I
      // 14a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14d: invokevirtual com/google/gson/JsonObject.addProperty (Ljava/lang/String;Ljava/lang/Number;)V
      // 150: aload 6
      // 152: ldc "favourite"
      // 154: aload 5
      // 156: invokevirtual sakura/module/Module.fn276 ()Z
      // 159: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 15c: invokevirtual com/google/gson/JsonObject.addProperty (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 15f: aload 5
      // 161: instanceof sakura/module/HudModule
      // 164: aload 0
      // 165: ifnull 1ac
      // 168: ifeq 1a5
      // 16b: goto 172
      // 16e: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 171: athrow
      // 172: aload 5
      // 174: checkcast sakura/module/HudModule
      // 177: astore 7
      // 179: new com/google/gson/JsonArray
      // 17c: dup
      // 17d: invokespecial com/google/gson/JsonArray.<init> ()V
      // 180: astore 8
      // 182: aload 8
      // 184: aload 7
      // 186: invokevirtual sakura/module/HudModule.fn123 ()F
      // 189: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 18c: invokevirtual com/google/gson/JsonArray.add (Ljava/lang/Number;)V
      // 18f: aload 8
      // 191: aload 7
      // 193: invokevirtual sakura/module/HudModule.fn124 ()F
      // 196: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 199: invokevirtual com/google/gson/JsonArray.add (Ljava/lang/Number;)V
      // 19c: aload 6
      // 19e: ldc "pos"
      // 1a0: aload 8
      // 1a2: invokevirtual com/google/gson/JsonObject.add (Ljava/lang/String;Lcom/google/gson/JsonElement;)V
      // 1a5: aload 6
      // 1a7: ldc "settings"
      // 1a9: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 1ac: aload 0
      // 1ad: ifnull 1d6
      // 1b0: ifeq 1ea
      // 1b3: goto 1ba
      // 1b6: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1b9: athrow
      // 1ba: aload 6
      // 1bc: ldc "settings"
      // 1be: aload 0
      // 1bf: ifnull 1e4
      // 1c2: goto 1c9
      // 1c5: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1c8: athrow
      // 1c9: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 1cc: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 1cf: goto 1d6
      // 1d2: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1d5: athrow
      // 1d6: ifeq 1ea
      // 1d9: aload 6
      // 1db: ldc "settings"
      // 1dd: goto 1e4
      // 1e0: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1e3: athrow
      // 1e4: invokevirtual com/google/gson/JsonObject.getAsJsonObject (Ljava/lang/String;)Lcom/google/gson/JsonObject;
      // 1e7: goto 1f1
      // 1ea: new com/google/gson/JsonObject
      // 1ed: dup
      // 1ee: invokespecial com/google/gson/JsonObject.<init> ()V
      // 1f1: astore 7
      // 1f3: aload 5
      // 1f5: invokevirtual sakura/module/Module.fn272 ()Ljava/util/List;
      // 1f8: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1fd: astore 8
      // 1ff: aload 8
      // 201: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 206: ifeq 25b
      // 209: aload 8
      // 20b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 210: checkcast sakura/event/EventHelper6
      // 213: astore 9
      // 215: aload 9
      // 217: invokevirtual sakura/event/EventHelper6.fn723 ()Ljava/lang/String;
      // 21a: invokestatic sakura/ui/ConfigCodec.fn81 (Ljava/lang/String;)Z
      // 21d: aload 0
      // 21e: ifnull 0c4
      // 221: aload 0
      // 222: ifnull 23b
      // 225: ifne 257
      // 228: goto 22f
      // 22b: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 22e: athrow
      // 22f: aload 9
      // 231: instanceof sakura/event/EventHelper5
      // 234: goto 23b
      // 237: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 23a: athrow
      // 23b: ifne 257
      // 23e: aload 7
      // 240: aload 9
      // 242: invokevirtual sakura/event/EventHelper6.fn723 ()Ljava/lang/String;
      // 245: aload 9
      // 247: invokevirtual sakura/event/EventHelper6.fn145 ()Lcom/google/gson/JsonElement;
      // 24a: invokestatic sakura/ui/ConfigSerializer.fn2 (Lcom/google/gson/JsonElement;)Lcom/google/gson/JsonElement;
      // 24d: invokevirtual com/google/gson/JsonObject.add (Ljava/lang/String;Lcom/google/gson/JsonElement;)V
      // 250: goto 257
      // 253: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 256: athrow
      // 257: aload 0
      // 258: ifnonnull 1ff
      // 25b: aload 6
      // 25d: ldc "settings"
      // 25f: aload 7
      // 261: invokevirtual com/google/gson/JsonObject.add (Ljava/lang/String;Lcom/google/gson/JsonElement;)V
      // 264: aload 2
      // 265: aload 5
      // 267: invokevirtual sakura/module/Module.fn269 ()Ljava/lang/String;
      // 26a: aload 6
      // 26c: invokevirtual com/google/gson/JsonObject.add (Ljava/lang/String;Lcom/google/gson/JsonElement;)V
      // 26f: aload 0
      // 270: ifnonnull 0bd
      // 273: aload 1
      // 274: ldc "modules"
      // 276: aload 2
      // 277: invokevirtual com/google/gson/JsonObject.add (Ljava/lang/String;Lcom/google/gson/JsonElement;)V
      // 27a: invokestatic sakura/screen/ClickGuiScreen.fn367 ()[F
      // 27d: astore 4
      // 27f: invokestatic sakura/screen/ClickGuiScreen.fn368 ()[F
      // 282: astore 5
      // 284: aload 4
      // 286: bipush 0
      // 287: faload
      // 288: invokestatic java/lang/Float.isFinite (F)Z
      // 28b: aload 0
      // 28c: ifnull 2a7
      // 28f: ifeq 2eb
      // 292: goto 299
      // 295: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 298: athrow
      // 299: aload 4
      // 29b: bipush 1
      // 29c: faload
      // 29d: invokestatic java/lang/Float.isFinite (F)Z
      // 2a0: goto 2a7
      // 2a3: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2a6: athrow
      // 2a7: ifeq 2eb
      // 2aa: new com/google/gson/JsonArray
      // 2ad: dup
      // 2ae: invokespecial com/google/gson/JsonArray.<init> ()V
      // 2b1: astore 6
      // 2b3: aload 6
      // 2b5: aload 4
      // 2b7: bipush 0
      // 2b8: faload
      // 2b9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2bc: invokevirtual com/google/gson/JsonArray.add (Ljava/lang/Number;)V
      // 2bf: aload 6
      // 2c1: aload 4
      // 2c3: bipush 1
      // 2c4: faload
      // 2c5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2c8: invokevirtual com/google/gson/JsonArray.add (Ljava/lang/Number;)V
      // 2cb: aload 6
      // 2cd: aload 5
      // 2cf: bipush 0
      // 2d0: faload
      // 2d1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2d4: invokevirtual com/google/gson/JsonArray.add (Ljava/lang/Number;)V
      // 2d7: aload 6
      // 2d9: aload 5
      // 2db: bipush 1
      // 2dc: faload
      // 2dd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2e0: invokevirtual com/google/gson/JsonArray.add (Ljava/lang/Number;)V
      // 2e3: aload 1
      // 2e4: ldc "window"
      // 2e6: aload 6
      // 2e8: invokevirtual com/google/gson/JsonObject.add (Ljava/lang/String;Lcom/google/gson/JsonElement;)V
      // 2eb: new com/google/gson/Gson
      // 2ee: dup
      // 2ef: invokespecial com/google/gson/Gson.<init> ()V
      // 2f2: aload 1
      // 2f3: invokevirtual com/google/gson/Gson.toJson (Lcom/google/gson/JsonElement;)Ljava/lang/String;
      // 2f6: invokestatic com/google/gson/JsonParser.parseString (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 2f9: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 2fc: areturn
      return null;
   }

   private static JsonElement fn2(JsonElement var0) {
      JsonArray var14 = null;
      String[] var1 = CombatTargetTracker.fn603();

      label88: {
         boolean var10000;
         label81: {
            try {
               var10000 = var0.isJsonObject();
               if (var1 == null) {
                  break label81;
               }

               if (var10000) {
                  break label88;
               }
            } catch (RuntimeException var9) {
               throw fn17(var9);
            }

            try {
               if (var1 == null) {
                  return var0;
               }

               var10000 = var0.isJsonArray();
            } catch (RuntimeException var7) {
               throw fn17(var7);
            }
         }

         try {
            if (!var10000) {
               return var0.deepCopy();
            }
         } catch (RuntimeException var8) {
            throw fn17(var8);
         }

         JsonArray var10 = new JsonArray();
         Iterator var11 = var0.getAsJsonArray().iterator();

         while (true) {
            if (var11.hasNext()) {
               JsonElement var12 = (JsonElement)var11.next();

               try {
                  var14 = var10;
                  if (var1 == null) {
                     break;
                  }

                  var10.add(fn2(var12));
                  if (var1 != null) {
                     continue;
                  }
               } catch (RuntimeException var6) {
                  throw fn17(var6);
               }
            }

            var14 = var10;
            break;
         }

         return var14;
      }

      JsonObject var2 = new JsonObject();

      for (Entry var4 : var0.getAsJsonObject().entrySet()) {
         try {
            if (!ConfigCodec.fn81((String)var4.getKey())) {
               var2.add((String)var4.getKey(), fn2((JsonElement)var4.getValue()));
            }
         } catch (RuntimeException var5) {
            throw fn17(var5);
         }

         if (var1 == null) {
            break;
         }
      }

      return var2;
   }

   public static String fn8(JsonObject param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/ui/CombatTargetTracker.fn603 ()[Ljava/lang/String;
      // 03: bipush 0
      // 04: istore 2
      // 05: bipush 0
      // 06: istore 3
      // 07: astore 1
      // 08: aload 0
      // 09: ldc "modules"
      // 0b: invokevirtual com/google/gson/JsonObject.getAsJsonObject (Ljava/lang/String;)Lcom/google/gson/JsonObject;
      // 0e: invokevirtual com/google/gson/JsonObject.keySet ()Ljava/util/Set;
      // 11: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 16: astore 4
      // 18: aload 4
      // 1a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1f: ifeq 68
      // 22: aload 4
      // 24: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 29: checkcast java/lang/String
      // 2c: astore 5
      // 2e: aload 1
      // 2f: ifnull 56
      // 32: aload 5
      // 34: aload 1
      // 35: ifnull 75
      // 38: goto 3f
      // 3b: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3e: athrow
      // 3f: invokestatic sakura/ui/CombatTargetTracker.fn86 (Ljava/lang/String;)Lsakura/module/Module;
      // 42: ifnull 5a
      // 45: goto 4c
      // 48: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 4b: athrow
      // 4c: iinc 2 1
      // 4f: goto 56
      // 52: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 55: athrow
      // 56: aload 1
      // 57: ifnonnull 64
      // 5a: iinc 3 1
      // 5d: goto 64
      // 60: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 63: athrow
      // 64: aload 1
      // 65: ifnonnull 18
      // 68: iload 2
      // 69: iload 3
      // 6a: ldc " compatible modules; "
      // 6c: swap
      // 6d: ldc_w " unknown modules retained"
      // 70: invokedynamic makeConcatWithConstants (ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 75: areturn
      return null;
   }

   public static void fn9(JsonObject param0) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/ui/CombatTargetTracker.fn603 ()[Ljava/lang/String;
      // 003: aload 0
      // 004: invokestatic sakura/ui/ConfigCodec.fn5 (Lcom/google/gson/JsonObject;)V
      // 007: invokestatic sakura/math/SakuraBootstrap.fn624 ()Lsakura/core/CoreHelper95;
      // 00a: invokevirtual sakura/core/CoreHelper95.fn328 ()Ljava/util/List;
      // 00d: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 012: astore 2
      // 013: astore 1
      // 014: aload 2
      // 015: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 01a: ifeq 0df
      // 01d: aload 2
      // 01e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 023: checkcast sakura/module/Module
      // 026: astore 3
      // 027: aload 0
      // 028: aload 3
      // 029: invokestatic sakura/ui/ConfigSerializer.fn1 (Lcom/google/gson/JsonObject;Lsakura/module/Module;)Lcom/google/gson/JsonObject;
      // 02c: astore 4
      // 02e: aload 4
      // 030: aload 1
      // 031: ifnull 0e2
      // 034: aload 1
      // 035: ifnull 04b
      // 038: goto 03f
      // 03b: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 03e: athrow
      // 03f: ifnull 0db
      // 042: goto 049
      // 045: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 048: athrow
      // 049: aload 4
      // 04b: ldc "settings"
      // 04d: aload 1
      // 04e: ifnull 069
      // 051: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 054: ifeq 0db
      // 057: goto 05e
      // 05a: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 05d: athrow
      // 05e: aload 4
      // 060: ldc "settings"
      // 062: goto 069
      // 065: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 068: athrow
      // 069: invokevirtual com/google/gson/JsonObject.getAsJsonObject (Ljava/lang/String;)Lcom/google/gson/JsonObject;
      // 06c: astore 5
      // 06e: aload 3
      // 06f: invokevirtual sakura/module/Module.fn272 ()Ljava/util/List;
      // 072: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 077: astore 6
      // 079: aload 6
      // 07b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 080: ifeq 0db
      // 083: aload 6
      // 085: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 08a: checkcast sakura/event/EventHelper6
      // 08d: astore 7
      // 08f: aload 5
      // 091: aload 7
      // 093: invokevirtual sakura/event/EventHelper6.fn723 ()Ljava/lang/String;
      // 096: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 099: aload 1
      // 09a: ifnull 01a
      // 09d: aload 1
      // 09e: ifnull 0c2
      // 0a1: ifeq 0d7
      // 0a4: goto 0ab
      // 0a7: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0aa: athrow
      // 0ab: aload 7
      // 0ad: aload 1
      // 0ae: ifnull 0c7
      // 0b1: goto 0b8
      // 0b4: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0b7: athrow
      // 0b8: instanceof sakura/event/EventHelper5
      // 0bb: goto 0c2
      // 0be: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0c1: athrow
      // 0c2: ifne 0d7
      // 0c5: aload 7
      // 0c7: invokevirtual sakura/event/EventHelper6.fn145 ()Lcom/google/gson/JsonElement;
      // 0ca: aload 5
      // 0cc: aload 7
      // 0ce: invokevirtual sakura/event/EventHelper6.fn723 ()Ljava/lang/String;
      // 0d1: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 0d4: invokestatic sakura/ui/ConfigSerializer.fn1 (Lcom/google/gson/JsonElement;Lcom/google/gson/JsonElement;)V
      // 0d7: aload 1
      // 0d8: ifnonnull 079
      // 0db: aload 1
      // 0dc: ifnonnull 014
      // 0df: invokestatic sakura/ui/ConfigSerializer.fn581 ()Lcom/google/gson/JsonObject;
      // 0e2: astore 2
      // 0e3: aload 0
      // 0e4: invokestatic sakura/ui/ConfigSerializer.fn10 (Lcom/google/gson/JsonObject;)V
      // 0e7: aload 0
      // 0e8: invokevirtual com/google/gson/JsonObject.deepCopy ()Lcom/google/gson/JsonObject;
      // 0eb: putstatic sakura/ui/ConfigSerializer.field2 Lcom/google/gson/JsonObject;
      // 0ee: invokestatic sakura/ui/ConfigSerializer.fn584 ()V
      // 0f1: invokestatic sakura/math/SakuraBootstrap.fn628 ()V
      // 0f4: goto 112
      // 0f7: astore 3
      // 0f8: aload 2
      // 0f9: invokestatic sakura/ui/ConfigSerializer.fn10 (Lcom/google/gson/JsonObject;)V
      // 0fc: new java/io/IOException
      // 0ff: dup
      // 100: aload 3
      // 101: invokevirtual java/lang/RuntimeException.getMessage ()Ljava/lang/String;
      // 104: ldc_w "Import was rolled back: "
      // 107: swap
      // 108: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 10d: aload 3
      // 10e: invokespecial java/io/IOException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 111: athrow
      // 112: return
   }

   private static void fn1(JsonElement param0, JsonElement param1) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/ui/CombatTargetTracker.fn603 ()[Ljava/lang/String;
      // 003: astore 2
      // 004: aload 0
      // 005: invokevirtual com/google/gson/JsonElement.isJsonNull ()Z
      // 008: aload 2
      // 009: ifnull 021
      // 00c: ifne 17d
      // 00f: goto 016
      // 012: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 015: athrow
      // 016: aload 0
      // 017: invokevirtual com/google/gson/JsonElement.isJsonPrimitive ()Z
      // 01a: goto 021
      // 01d: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 020: athrow
      // 021: aload 2
      // 022: ifnull 0c8
      // 025: ifeq 0bd
      // 028: goto 02f
      // 02b: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 02e: athrow
      // 02f: aload 1
      // 030: aload 2
      // 031: ifnull 058
      // 034: goto 03b
      // 037: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 03a: athrow
      // 03b: invokevirtual com/google/gson/JsonElement.isJsonPrimitive ()Z
      // 03e: ifne 057
      // 041: goto 048
      // 044: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 047: athrow
      // 048: new java/io/IOException
      // 04b: dup
      // 04c: ldc_w "Setting type mismatch"
      // 04f: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 052: athrow
      // 053: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 056: athrow
      // 057: aload 0
      // 058: invokevirtual com/google/gson/JsonElement.getAsJsonPrimitive ()Lcom/google/gson/JsonPrimitive;
      // 05b: astore 3
      // 05c: aload 1
      // 05d: invokevirtual com/google/gson/JsonElement.getAsJsonPrimitive ()Lcom/google/gson/JsonPrimitive;
      // 060: astore 4
      // 062: aload 3
      // 063: invokevirtual com/google/gson/JsonPrimitive.isBoolean ()Z
      // 066: aload 4
      // 068: invokevirtual com/google/gson/JsonPrimitive.isBoolean ()Z
      // 06b: aload 2
      // 06c: ifnull 089
      // 06f: if_icmpne 0aa
      // 072: goto 079
      // 075: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 078: athrow
      // 079: aload 3
      // 07a: invokevirtual com/google/gson/JsonPrimitive.isNumber ()Z
      // 07d: aload 4
      // 07f: invokevirtual com/google/gson/JsonPrimitive.isNumber ()Z
      // 082: goto 089
      // 085: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 088: athrow
      // 089: aload 2
      // 08a: ifnull 0a7
      // 08d: if_icmpne 0aa
      // 090: goto 097
      // 093: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 096: athrow
      // 097: aload 3
      // 098: invokevirtual com/google/gson/JsonPrimitive.isString ()Z
      // 09b: aload 4
      // 09d: invokevirtual com/google/gson/JsonPrimitive.isString ()Z
      // 0a0: goto 0a7
      // 0a3: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0a6: athrow
      // 0a7: if_icmpeq 0b9
      // 0aa: new java/io/IOException
      // 0ad: dup
      // 0ae: ldc_w "Setting type mismatch"
      // 0b1: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 0b4: athrow
      // 0b5: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0b8: athrow
      // 0b9: aload 2
      // 0ba: ifnonnull 17d
      // 0bd: aload 0
      // 0be: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 0c1: goto 0c8
      // 0c4: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0c7: athrow
      // 0c8: aload 2
      // 0c9: ifnull 102
      // 0cc: ifne 0f3
      // 0cf: goto 0d6
      // 0d2: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0d5: athrow
      // 0d6: aload 1
      // 0d7: invokevirtual com/google/gson/JsonElement.isJsonArray ()Z
      // 0da: ifne 17d
      // 0dd: goto 0e4
      // 0e0: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0e3: athrow
      // 0e4: new java/io/IOException
      // 0e7: dup
      // 0e8: ldc_w "Setting type mismatch"
      // 0eb: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 0ee: athrow
      // 0ef: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0f2: athrow
      // 0f3: aload 1
      // 0f4: aload 2
      // 0f5: ifnull 115
      // 0f8: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 0fb: goto 102
      // 0fe: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 101: athrow
      // 102: ifne 114
      // 105: new java/io/IOException
      // 108: dup
      // 109: ldc_w "Setting type mismatch"
      // 10c: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 10f: athrow
      // 110: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 113: athrow
      // 114: aload 0
      // 115: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 118: invokevirtual com/google/gson/JsonObject.entrySet ()Ljava/util/Set;
      // 11b: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 120: astore 3
      // 121: aload 3
      // 122: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 127: ifeq 17d
      // 12a: aload 3
      // 12b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 130: checkcast java/util/Map$Entry
      // 133: astore 4
      // 135: aload 1
      // 136: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 139: aload 2
      // 13a: ifnull 165
      // 13d: aload 4
      // 13f: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 144: checkcast java/lang/String
      // 147: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 14a: ifeq 179
      // 14d: goto 154
      // 150: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 153: athrow
      // 154: aload 4
      // 156: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 15b: checkcast com/google/gson/JsonElement
      // 15e: goto 165
      // 161: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 164: athrow
      // 165: aload 1
      // 166: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 169: aload 4
      // 16b: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 170: checkcast java/lang/String
      // 173: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 176: invokestatic sakura/ui/ConfigSerializer.fn1 (Lcom/google/gson/JsonElement;Lcom/google/gson/JsonElement;)V
      // 179: aload 2
      // 17a: ifnonnull 121
      // 17d: return
   }

   public static void fn1(EventHelper6 param0, JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/ui/CombatTargetTracker.fn603 ()[Ljava/lang/String;
      // 03: astore 2
      // 04: aload 0
      // 05: instanceof sakura/event/EventHelper4
      // 08: aload 2
      // 09: ifnull bc
      // 0c: ifeq a6
      // 0f: goto 16
      // 12: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 15: athrow
      // 16: aload 0
      // 17: checkcast sakura/event/EventHelper4
      // 1a: astore 3
      // 1b: aload 1
      // 1c: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 1f: aload 2
      // 20: ifnull bc
      // 23: ifeq a6
      // 26: goto 2d
      // 29: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2c: athrow
      // 2d: aload 3
      // 2e: invokevirtual sakura/event/EventHelper4.fn709 ()Ljava/util/List;
      // 31: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 36: astore 5
      // 38: aload 5
      // 3a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3f: ifeq a2
      // 42: aload 5
      // 44: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 49: checkcast sakura/event/EventHelper6
      // 4c: astore 6
      // 4e: aload 2
      // 4f: ifnull f8
      // 52: aload 1
      // 53: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 56: aload 6
      // 58: invokevirtual sakura/event/EventHelper6.fn723 ()Ljava/lang/String;
      // 5b: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 5e: aload 2
      // 5f: ifnull 8a
      // 62: goto 69
      // 65: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 68: athrow
      // 69: ifeq 9e
      // 6c: goto 73
      // 6f: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 72: athrow
      // 73: aload 6
      // 75: aload 2
      // 76: ifnull 8f
      // 79: goto 80
      // 7c: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 7f: athrow
      // 80: instanceof sakura/event/EventHelper5
      // 83: goto 8a
      // 86: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 89: athrow
      // 8a: ifne 9e
      // 8d: aload 6
      // 8f: aload 1
      // 90: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 93: aload 6
      // 95: invokevirtual sakura/event/EventHelper6.fn723 ()Ljava/lang/String;
      // 98: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 9b: invokestatic sakura/ui/ConfigSerializer.fn1 (Lsakura/event/EventHelper6;Lcom/google/gson/JsonElement;)V
      // 9e: aload 2
      // 9f: ifnonnull 38
      // a2: aload 2
      // a3: ifnonnull f8
      // a6: aload 0
      // a7: aload 2
      // a8: ifnull d1
      // ab: goto b2
      // ae: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // b1: athrow
      // b2: instanceof sakura/event/NumberSetting
      // b5: goto bc
      // b8: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // bb: athrow
      // bc: ifeq c9
      // bf: aload 0
      // c0: checkcast sakura/event/NumberSetting
      // c3: astore 4
      // c5: aload 2
      // c6: ifnonnull d8
      // c9: aload 0
      // ca: goto d1
      // cd: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // d0: athrow
      // d1: aload 1
      // d2: invokevirtual sakura/event/EventHelper6.fn1 (Lcom/google/gson/JsonElement;)V
      // d5: goto f8
      // d8: aload 4
      // da: invokevirtual sakura/event/NumberSetting.fn712 ()D
      // dd: aload 4
      // df: invokevirtual sakura/event/NumberSetting.fn713 ()D
      // e2: aload 1
      // e3: invokevirtual com/google/gson/JsonElement.getAsDouble ()D
      // e6: invokestatic java/lang/Math.min (DD)D
      // e9: invokestatic java/lang/Math.max (DD)D
      // ec: dstore 5
      // ee: aload 4
      // f0: dload 5
      // f2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // f5: invokevirtual sakura/event/NumberSetting.fn4 (Ljava/lang/Object;)V
      // f8: return
   }

   private static void fn10(JsonObject param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/ui/CombatTargetTracker.fn597 ()V
      // 003: invokestatic sakura/ui/CombatTargetTracker.fn603 ()[Ljava/lang/String;
      // 006: invokestatic sakura/ui/UiHelper2.fn567 ()V
      // 009: astore 1
      // 00a: invokestatic sakura/math/SakuraBootstrap.fn624 ()Lsakura/core/CoreHelper95;
      // 00d: invokevirtual sakura/core/CoreHelper95.fn328 ()Ljava/util/List;
      // 010: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 015: astore 2
      // 016: aload 2
      // 017: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 01c: ifeq 066
      // 01f: aload 2
      // 020: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 025: checkcast sakura/module/Module
      // 028: astore 3
      // 029: aload 0
      // 02a: aload 3
      // 02b: invokestatic sakura/ui/ConfigSerializer.fn1 (Lcom/google/gson/JsonObject;Lsakura/module/Module;)Lcom/google/gson/JsonObject;
      // 02e: aload 1
      // 02f: ifnull 1e3
      // 032: ifnull 062
      // 035: goto 03c
      // 038: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 03b: athrow
      // 03c: aload 3
      // 03d: aload 1
      // 03e: ifnull 05d
      // 041: goto 048
      // 044: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 047: athrow
      // 048: invokevirtual sakura/module/Module.fn273 ()Z
      // 04b: ifeq 062
      // 04e: goto 055
      // 051: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 054: athrow
      // 055: aload 3
      // 056: goto 05d
      // 059: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 05c: athrow
      // 05d: bipush 0
      // 05e: bipush 0
      // 05f: invokevirtual sakura/module/Module.fn1 (ZZ)V
      // 062: aload 1
      // 063: ifnonnull 016
      // 066: invokestatic sakura/math/SakuraBootstrap.fn624 ()Lsakura/core/CoreHelper95;
      // 069: invokevirtual sakura/core/CoreHelper95.fn328 ()Ljava/util/List;
      // 06c: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 071: astore 2
      // 072: aload 2
      // 073: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 078: ifeq 1e2
      // 07b: aload 2
      // 07c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 081: checkcast sakura/module/Module
      // 084: astore 3
      // 085: aload 0
      // 086: aload 3
      // 087: invokestatic sakura/ui/ConfigSerializer.fn1 (Lcom/google/gson/JsonObject;Lsakura/module/Module;)Lcom/google/gson/JsonObject;
      // 08a: astore 4
      // 08c: aload 4
      // 08e: aload 1
      // 08f: ifnull 1e3
      // 092: aload 1
      // 093: ifnull 0a9
      // 096: goto 09d
      // 099: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 09c: athrow
      // 09d: ifnull 1de
      // 0a0: goto 0a7
      // 0a3: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0a6: athrow
      // 0a7: aload 4
      // 0a9: ldc "settings"
      // 0ab: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 0ae: aload 1
      // 0af: ifnull 13d
      // 0b2: ifeq 136
      // 0b5: goto 0bc
      // 0b8: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0bb: athrow
      // 0bc: aload 4
      // 0be: ldc "settings"
      // 0c0: invokevirtual com/google/gson/JsonObject.getAsJsonObject (Ljava/lang/String;)Lcom/google/gson/JsonObject;
      // 0c3: astore 5
      // 0c5: aload 3
      // 0c6: invokevirtual sakura/module/Module.fn272 ()Ljava/util/List;
      // 0c9: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0ce: astore 6
      // 0d0: aload 6
      // 0d2: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0d7: ifeq 136
      // 0da: aload 6
      // 0dc: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0e1: checkcast sakura/event/EventHelper6
      // 0e4: astore 7
      // 0e6: aload 5
      // 0e8: aload 7
      // 0ea: invokevirtual sakura/event/EventHelper6.fn723 ()Ljava/lang/String;
      // 0ed: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 0f0: aload 1
      // 0f1: ifnull 13d
      // 0f4: aload 1
      // 0f5: ifnull 120
      // 0f8: goto 0ff
      // 0fb: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0fe: athrow
      // 0ff: ifeq 132
      // 102: goto 109
      // 105: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 108: athrow
      // 109: aload 7
      // 10b: aload 1
      // 10c: ifnull 125
      // 10f: goto 116
      // 112: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 115: athrow
      // 116: instanceof sakura/event/EventHelper5
      // 119: goto 120
      // 11c: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 11f: athrow
      // 120: ifne 132
      // 123: aload 7
      // 125: aload 5
      // 127: aload 7
      // 129: invokevirtual sakura/event/EventHelper6.fn723 ()Ljava/lang/String;
      // 12c: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 12f: invokestatic sakura/ui/ConfigSerializer.fn1 (Lsakura/event/EventHelper6;Lcom/google/gson/JsonElement;)V
      // 132: aload 1
      // 133: ifnonnull 0d0
      // 136: aload 4
      // 138: ldc "key"
      // 13a: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 13d: aload 1
      // 13e: ifnull 167
      // 141: ifeq 160
      // 144: goto 14b
      // 147: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 14a: athrow
      // 14b: aload 3
      // 14c: aload 4
      // 14e: ldc "key"
      // 150: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 153: invokevirtual com/google/gson/JsonElement.getAsInt ()I
      // 156: invokevirtual sakura/module/Module.fn24 (I)V
      // 159: goto 160
      // 15c: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 15f: athrow
      // 160: aload 4
      // 162: ldc "favourite"
      // 164: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 167: aload 1
      // 168: ifnull 199
      // 16b: ifeq 18a
      // 16e: goto 175
      // 171: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 174: athrow
      // 175: aload 3
      // 176: aload 4
      // 178: ldc "favourite"
      // 17a: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 17d: invokevirtual com/google/gson/JsonElement.getAsBoolean ()Z
      // 180: invokevirtual sakura/module/Module.fn7 (Z)V
      // 183: goto 18a
      // 186: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 189: athrow
      // 18a: aload 3
      // 18b: aload 1
      // 18c: ifnull 19d
      // 18f: instanceof sakura/module/HudModule
      // 192: goto 199
      // 195: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 198: athrow
      // 199: ifeq 1de
      // 19c: aload 3
      // 19d: checkcast sakura/module/HudModule
      // 1a0: astore 5
      // 1a2: aload 4
      // 1a4: ldc "pos"
      // 1a6: aload 1
      // 1a7: ifnull 1c2
      // 1aa: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 1ad: ifeq 1de
      // 1b0: goto 1b7
      // 1b3: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1b6: athrow
      // 1b7: aload 4
      // 1b9: ldc "pos"
      // 1bb: goto 1c2
      // 1be: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1c1: athrow
      // 1c2: invokevirtual com/google/gson/JsonObject.getAsJsonArray (Ljava/lang/String;)Lcom/google/gson/JsonArray;
      // 1c5: astore 6
      // 1c7: aload 5
      // 1c9: aload 6
      // 1cb: bipush 0
      // 1cc: invokevirtual com/google/gson/JsonArray.get (I)Lcom/google/gson/JsonElement;
      // 1cf: invokevirtual com/google/gson/JsonElement.getAsFloat ()F
      // 1d2: aload 6
      // 1d4: bipush 1
      // 1d5: invokevirtual com/google/gson/JsonArray.get (I)Lcom/google/gson/JsonElement;
      // 1d8: invokevirtual com/google/gson/JsonElement.getAsFloat ()F
      // 1db: invokevirtual sakura/module/HudModule.fn2 (FF)V
      // 1de: aload 1
      // 1df: ifnonnull 072
      // 1e2: aload 0
      // 1e3: ldc "window"
      // 1e5: aload 1
      // 1e6: ifnull 200
      // 1e9: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 1ec: ifeq 244
      // 1ef: goto 1f6
      // 1f2: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1f5: athrow
      // 1f6: aload 0
      // 1f7: ldc "window"
      // 1f9: goto 200
      // 1fc: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1ff: athrow
      // 200: invokevirtual com/google/gson/JsonObject.getAsJsonArray (Ljava/lang/String;)Lcom/google/gson/JsonArray;
      // 203: astore 2
      // 204: aload 2
      // 205: bipush 0
      // 206: invokevirtual com/google/gson/JsonArray.get (I)Lcom/google/gson/JsonElement;
      // 209: invokevirtual com/google/gson/JsonElement.getAsFloat ()F
      // 20c: aload 2
      // 20d: bipush 1
      // 20e: invokevirtual com/google/gson/JsonArray.get (I)Lcom/google/gson/JsonElement;
      // 211: invokevirtual com/google/gson/JsonElement.getAsFloat ()F
      // 214: invokestatic sakura/screen/ClickGuiScreen.fn8 (FF)V
      // 217: aload 2
      // 218: aload 1
      // 219: ifnull 236
      // 21c: invokevirtual com/google/gson/JsonArray.size ()I
      // 21f: bipush 4
      // 220: if_icmpne 244
      // 223: goto 22a
      // 226: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 229: athrow
      // 22a: aload 2
      // 22b: bipush 2
      // 22c: invokevirtual com/google/gson/JsonArray.get (I)Lcom/google/gson/JsonElement;
      // 22f: goto 236
      // 232: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 235: athrow
      // 236: invokevirtual com/google/gson/JsonElement.getAsFloat ()F
      // 239: aload 2
      // 23a: bipush 3
      // 23b: invokevirtual com/google/gson/JsonArray.get (I)Lcom/google/gson/JsonElement;
      // 23e: invokevirtual com/google/gson/JsonElement.getAsFloat ()F
      // 241: invokestatic sakura/screen/ClickGuiScreen.fn9 (FF)V
      // 244: invokestatic sakura/math/SakuraBootstrap.fn624 ()Lsakura/core/CoreHelper95;
      // 247: invokevirtual sakura/core/CoreHelper95.fn328 ()Ljava/util/List;
      // 24a: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 24f: astore 2
      // 250: aload 2
      // 251: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 256: ifeq 29e
      // 259: aload 2
      // 25a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 25f: checkcast sakura/module/Module
      // 262: astore 3
      // 263: aload 0
      // 264: aload 3
      // 265: invokestatic sakura/ui/ConfigSerializer.fn1 (Lcom/google/gson/JsonObject;Lsakura/module/Module;)Lcom/google/gson/JsonObject;
      // 268: astore 4
      // 26a: aload 4
      // 26c: aload 1
      // 26d: ifnull 27c
      // 270: ifnull 29a
      // 273: goto 27a
      // 276: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 279: athrow
      // 27a: aload 4
      // 27c: ldc "enabled"
      // 27e: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 281: ifeq 29a
      // 284: aload 3
      // 285: aload 4
      // 287: ldc "enabled"
      // 289: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 28c: invokevirtual com/google/gson/JsonElement.getAsBoolean ()Z
      // 28f: bipush 0
      // 290: invokevirtual sakura/module/Module.fn1 (ZZ)V
      // 293: goto 29a
      // 296: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 299: athrow
      // 29a: aload 1
      // 29b: ifnonnull 250
      // 29e: return
   }

   public static Path fn84(String param0) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/ui/CombatTargetTracker.fn603 ()[Ljava/lang/String;
      // 03: astore 1
      // 04: aload 0
      // 05: aload 1
      // 06: ifnull 14
      // 09: ifnull 61
      // 0c: goto 13
      // 0f: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 12: athrow
      // 13: aload 0
      // 14: ldc_w "[A-Za-z0-9 _-]{1,64}"
      // 17: invokevirtual java/lang/String.matches (Ljava/lang/String;)Z
      // 1a: ifeq 61
      // 1d: getstatic sakura/ui/ConfigSerializer.field1 Ljava/nio/file/Path;
      // 20: aload 0
      // 21: ldc_w ".json"
      // 24: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 29: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 2e: invokeinterface java/nio/file/Path.normalize ()Ljava/nio/file/Path; 1
      // 33: astore 2
      // 34: aload 2
      // 35: invokeinterface java/nio/file/Path.getParent ()Ljava/nio/file/Path; 1
      // 3a: aload 1
      // 3b: ifnull 60
      // 3e: getstatic sakura/ui/ConfigSerializer.field1 Ljava/nio/file/Path;
      // 41: invokeinterface java/nio/file/Path.equals (Ljava/lang/Object;)Z 2
      // 46: ifne 5f
      // 49: goto 50
      // 4c: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 4f: athrow
      // 50: new java/io/IOException
      // 53: dup
      // 54: ldc_w "Invalid profile path"
      // 57: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 5a: athrow
      // 5b: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 5e: athrow
      // 5f: aload 2
      // 60: areturn
      // 61: new java/io/IOException
      // 64: dup
      // 65: ldc_w "Use 1–64 letters, numbers, spaces, underscores or hyphens"
      // 68: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 6b: athrow
      return null;
   }

   public static void fn5(Path param0, JsonObject param1) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/ui/CombatTargetTracker.fn603 ()[Ljava/lang/String;
      // 03: astore 2
      // 04: aload 0
      // 05: invokeinterface java/nio/file/Path.toAbsolutePath ()Ljava/nio/file/Path; 1
      // 0a: invokeinterface java/nio/file/Path.normalize ()Ljava/nio/file/Path; 1
      // 0f: invokeinterface java/nio/file/Path.getParent ()Ljava/nio/file/Path; 1
      // 14: aload 2
      // 15: ifnull 32
      // 18: getstatic sakura/ui/ConfigSerializer.field1 Ljava/nio/file/Path;
      // 1b: invokeinterface java/nio/file/Path.equals (Ljava/lang/Object;)Z 2
      // 20: ifeq 3a
      // 23: goto 2a
      // 26: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 32
      // 2e: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 31: athrow
      // 32: aload 1
      // 33: invokestatic sakura/hud/SakuraPaths.fn2 (Ljava/nio/file/Path;Lcom/google/gson/JsonObject;)V
      // 36: aload 2
      // 37: ifnonnull 49
      // 3a: new java/io/IOException
      // 3d: dup
      // 3e: ldc_w "Profile is outside its directory"
      // 41: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 44: athrow
      // 45: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 48: athrow
      // 49: return
   }

   public static JsonObject fn14(Path param0) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/ui/CombatTargetTracker.fn603 ()[Ljava/lang/String;
      // 03: aload 0
      // 04: invokeinterface java/nio/file/Path.toAbsolutePath ()Ljava/nio/file/Path; 1
      // 09: invokeinterface java/nio/file/Path.normalize ()Ljava/nio/file/Path; 1
      // 0e: astore 2
      // 0f: astore 1
      // 10: aload 2
      // 11: invokeinterface java/nio/file/Path.getParent ()Ljava/nio/file/Path; 1
      // 16: aload 1
      // 17: ifnull 62
      // 1a: getstatic sakura/ui/ConfigSerializer.field1 Ljava/nio/file/Path;
      // 1d: invokeinterface java/nio/file/Path.equals (Ljava/lang/Object;)Z 2
      // 22: ifne 61
      // 25: goto 2c
      // 28: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2b: athrow
      // 2c: aload 2
      // 2d: aload 1
      // 2e: ifnull 62
      // 31: goto 38
      // 34: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 37: athrow
      // 38: getstatic sakura/hud/SakuraPaths.field1 Ljava/nio/file/Path;
      // 3b: ldc_w "sakura.json"
      // 3e: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 43: invokeinterface java/nio/file/Path.equals (Ljava/lang/Object;)Z 2
      // 48: ifne 61
      // 4b: goto 52
      // 4e: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 51: athrow
      // 52: new java/io/IOException
      // 55: dup
      // 56: ldc_w "Profile is outside its directory"
      // 59: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 5c: athrow
      // 5d: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 60: athrow
      // 61: aload 2
      // 62: invokestatic sakura/hud/SakuraPaths.fn5 (Ljava/nio/file/Path;)Lcom/google/gson/JsonObject;
      // 65: areturn
      return null;
   }

   public static List<String> fn582() throws IOException {
      return SakuraPaths.field2
         .fn1(field1, "[A-Za-z0-9 _-]{1,64}\\.json")
         .stream()
         .map(var0 -> var0.substring(0, var0.length() - 5))
         .sorted(String.CASE_INSENSITIVE_ORDER)
         .toList();
   }

   public static void fn583() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/ui/CombatTargetTracker.fn603 ()[Ljava/lang/String;
      // 03: astore 0
      // 04: getstatic sakura/hud/SakuraPaths.field2 Lsakura/hud/SafeFileStore;
      // 07: getstatic sakura/ui/ConfigSerializer.field1 Ljava/nio/file/Path;
      // 0a: invokevirtual sakura/hud/SafeFileStore.fn7 (Ljava/nio/file/Path;)V
      // 0d: getstatic sakura/hud/SakuraPaths.field1 Ljava/nio/file/Path;
      // 10: ldc_w "sakura.json"
      // 13: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 18: astore 1
      // 19: getstatic sakura/ui/ConfigSerializer.field1 Ljava/nio/file/Path;
      // 1c: ldc_w ".legacy-backup.json"
      // 1f: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 24: astore 2
      // 25: getstatic sakura/hud/SakuraPaths.field2 Lsakura/hud/SafeFileStore;
      // 28: aload 1
      // 29: invokevirtual sakura/hud/SafeFileStore.fn10 (Ljava/nio/file/Path;)Z
      // 2c: aload 0
      // 2d: ifnull 48
      // 30: ifeq 6e
      // 33: goto 3a
      // 36: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 39: athrow
      // 3a: getstatic sakura/hud/SakuraPaths.field2 Lsakura/hud/SafeFileStore;
      // 3d: aload 2
      // 3e: invokevirtual sakura/hud/SafeFileStore.fn10 (Ljava/nio/file/Path;)Z
      // 41: goto 48
      // 44: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 47: athrow
      // 48: ifne 6e
      // 4b: aload 1
      // 4c: invokestatic sakura/ui/ConfigSerializer.fn14 (Ljava/nio/file/Path;)Lcom/google/gson/JsonObject;
      // 4f: astore 3
      // 50: aload 2
      // 51: aload 3
      // 52: invokestatic sakura/ui/ConfigSerializer.fn5 (Ljava/nio/file/Path;Lcom/google/gson/JsonObject;)V
      // 55: aload 3
      // 56: ldc "version"
      // 58: bipush 1
      // 59: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5c: invokevirtual com/google/gson/JsonObject.addProperty (Ljava/lang/String;Ljava/lang/Number;)V
      // 5f: getstatic sakura/ui/ConfigSerializer.field1 Ljava/nio/file/Path;
      // 62: ldc_w "Migrated legacy.json"
      // 65: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 6a: aload 3
      // 6b: invokestatic sakura/ui/ConfigSerializer.fn5 (Ljava/nio/file/Path;Lcom/google/gson/JsonObject;)V
      // 6e: getstatic sakura/ui/ConfigSerializer.field1 Ljava/nio/file/Path;
      // 71: ldc_w ".compatibility-retained.json"
      // 74: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 79: astore 3
      // 7a: getstatic sakura/hud/SakuraPaths.field2 Lsakura/hud/SafeFileStore;
      // 7d: aload 3
      // 7e: invokevirtual sakura/hud/SafeFileStore.fn10 (Ljava/nio/file/Path;)Z
      // 81: ifeq 92
      // 84: aload 3
      // 85: invokestatic sakura/ui/ConfigSerializer.fn14 (Ljava/nio/file/Path;)Lcom/google/gson/JsonObject;
      // 88: putstatic sakura/ui/ConfigSerializer.field2 Lcom/google/gson/JsonObject;
      // 8b: goto 92
      // 8e: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 91: athrow
      // 92: goto a2
      // 95: astore 1
      // 96: getstatic sakura/math/SakuraBootstrap.field1 Lorg/slf4j/Logger;
      // 99: ldc_w "Could not migrate profiles; original files were preserved"
      // 9c: aload 1
      // 9d: invokeinterface org/slf4j/Logger.warn (Ljava/lang/String;Ljava/lang/Throwable;)V 3
      // a2: return
   }

   private static JsonObject fn1(JsonObject param0, Module param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/ui/CombatTargetTracker.fn603 ()[Ljava/lang/String;
      // 03: aload 0
      // 04: ldc "modules"
      // 06: invokevirtual com/google/gson/JsonObject.getAsJsonObject (Ljava/lang/String;)Lcom/google/gson/JsonObject;
      // 09: aload 1
      // 0a: invokevirtual sakura/module/Module.fn269 ()Ljava/lang/String;
      // 0d: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 10: astore 3
      // 11: astore 2
      // 12: aload 3
      // 13: aload 2
      // 14: ifnull 22
      // 17: ifnull 41
      // 1a: goto 21
      // 1d: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 20: athrow
      // 21: aload 3
      // 22: aload 2
      // 23: ifnull 3b
      // 26: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 29: ifeq 41
      // 2c: goto 33
      // 2f: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 32: athrow
      // 33: aload 3
      // 34: goto 3b
      // 37: invokestatic sakura/ui/ConfigSerializer.fn17 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3a: athrow
      // 3b: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 3e: goto 42
      // 41: aconst_null
      // 42: areturn
      return null;
   }

   private static void fn584() {
      JsonObject var0 = fn581();
      ProfileSyncManager.field1.execute(() -> {
         try {
            fn5(field1.resolve(".compatibility-retained.json"), var0);
         } catch (IOException var2) {
            SakuraBootstrap.field1.warn("Could not retain unknown configuration fields", var2);
         }
      });
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException fn17(Throwable var0) throws T {
      throw (T)var0;
   }
}
