package sakura.hud;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.nio.file.Path;
import java.util.UUID;
import net.fabricmc.loader.api.FabricLoader;
import sakura.core.CoreHelper95;
import sakura.math.SakuraBootstrap;

public class HudHelper2 {
   private static final Gson field1 = new GsonBuilder().setPrettyPrinting().create();
   private final CoreHelper95 field2;
   private final Path field3 = FabricLoader.getInstance().getConfigDir().resolve("sakura.json");

   public HudHelper2(CoreHelper95 var1) {
      this.field2 = var1;
   }

   public void fn9() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/hud/SafeFileStore.fn14 ()I
      // 003: istore 1
      // 004: aload 0
      // 005: getfield sakura/hud/HudHelper2.field3 Ljava/nio/file/Path;
      // 008: iload 1
      // 009: ifne 039
      // 00c: bipush 1
      // 00d: anewarray 56
      // 010: dup
      // 011: bipush 0
      // 012: getstatic java/nio/file/LinkOption.NOFOLLOW_LINKS Ljava/nio/file/LinkOption;
      // 015: aastore
      // 016: invokestatic java/nio/file/Files.exists (Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
      // 019: ifne 035
      // 01c: goto 023
      // 01f: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 022: athrow
      // 023: aload 0
      // 024: getfield sakura/hud/HudHelper2.field2 Lsakura/core/CoreHelper95;
      // 027: invokevirtual sakura/core/CoreHelper95.fn329 ()V
      // 02a: iload 1
      // 02b: ifeq 4cf
      // 02e: goto 035
      // 031: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 034: athrow
      // 035: aload 0
      // 036: getfield sakura/hud/HudHelper2.field3 Ljava/nio/file/Path;
      // 039: invokestatic sakura/hud/SakuraPaths.fn5 (Ljava/nio/file/Path;)Lcom/google/gson/JsonObject;
      // 03c: astore 2
      // 03d: aload 2
      // 03e: ldc "modules"
      // 040: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 043: iload 1
      // 044: ifne 06c
      // 047: ifeq 07f
      // 04a: goto 051
      // 04d: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 050: athrow
      // 051: aload 2
      // 052: ldc "modules"
      // 054: iload 1
      // 055: ifne 079
      // 058: goto 05f
      // 05b: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 05e: athrow
      // 05f: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 062: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 065: goto 06c
      // 068: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 06b: athrow
      // 06c: ifeq 07f
      // 06f: aload 2
      // 070: ldc "modules"
      // 072: goto 079
      // 075: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 078: athrow
      // 079: invokevirtual com/google/gson/JsonObject.getAsJsonObject (Ljava/lang/String;)Lcom/google/gson/JsonObject;
      // 07c: goto 086
      // 07f: new com/google/gson/JsonObject
      // 082: dup
      // 083: invokespecial com/google/gson/JsonObject.<init> ()V
      // 086: astore 3
      // 087: aload 2
      // 088: ldc "sakuraTypography"
      // 08a: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 08d: iload 1
      // 08e: ifne 09c
      // 091: ifne 09f
      // 094: goto 09b
      // 097: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 09a: athrow
      // 09b: bipush 1
      // 09c: goto 0a0
      // 09f: bipush 0
      // 0a0: istore 4
      // 0a2: aload 0
      // 0a3: getfield sakura/hud/HudHelper2.field2 Lsakura/core/CoreHelper95;
      // 0a6: invokevirtual sakura/core/CoreHelper95.fn328 ()Ljava/util/List;
      // 0a9: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0ae: astore 5
      // 0b0: aload 5
      // 0b2: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0b7: ifeq 3de
      // 0ba: aload 5
      // 0bc: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0c1: checkcast sakura/module/Module
      // 0c4: astore 6
      // 0c6: aload 3
      // 0c7: aload 6
      // 0c9: invokevirtual sakura/module/Module.fn269 ()Ljava/lang/String;
      // 0cc: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 0cf: iload 1
      // 0d0: ifne 3e4
      // 0d3: iload 1
      // 0d4: ifne 106
      // 0d7: goto 0de
      // 0da: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0dd: athrow
      // 0de: ifeq 3da
      // 0e1: goto 0e8
      // 0e4: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0e7: athrow
      // 0e8: aload 3
      // 0e9: aload 6
      // 0eb: invokevirtual sakura/module/Module.fn269 ()Ljava/lang/String;
      // 0ee: iload 1
      // 0ef: ifne 116
      // 0f2: goto 0f9
      // 0f5: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0f8: athrow
      // 0f9: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 0fc: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 0ff: goto 106
      // 102: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 105: athrow
      // 106: ifeq 3da
      // 109: aload 3
      // 10a: aload 6
      // 10c: invokevirtual sakura/module/Module.fn269 ()Ljava/lang/String;
      // 10f: goto 116
      // 112: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 115: athrow
      // 116: invokevirtual com/google/gson/JsonObject.getAsJsonObject (Ljava/lang/String;)Lcom/google/gson/JsonObject;
      // 119: astore 7
      // 11b: aload 7
      // 11d: ldc "settings"
      // 11f: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 122: iload 1
      // 123: ifne 14c
      // 126: ifeq 160
      // 129: goto 130
      // 12c: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 12f: athrow
      // 130: aload 7
      // 132: ldc "settings"
      // 134: iload 1
      // 135: ifne 15a
      // 138: goto 13f
      // 13b: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 13e: athrow
      // 13f: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 142: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 145: goto 14c
      // 148: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 14b: athrow
      // 14c: ifeq 160
      // 14f: aload 7
      // 151: ldc "settings"
      // 153: goto 15a
      // 156: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 159: athrow
      // 15a: invokevirtual com/google/gson/JsonObject.getAsJsonObject (Ljava/lang/String;)Lcom/google/gson/JsonObject;
      // 15d: goto 167
      // 160: new com/google/gson/JsonObject
      // 163: dup
      // 164: invokespecial com/google/gson/JsonObject.<init> ()V
      // 167: astore 8
      // 169: aload 6
      // 16b: instanceof sakura/module/ClickGUI
      // 16e: iload 1
      // 16f: ifne 1cb
      // 172: ifeq 1c9
      // 175: goto 17c
      // 178: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 17b: athrow
      // 17c: aload 8
      // 17e: ldc "HUD Font"
      // 180: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 183: iload 1
      // 184: ifne 1cb
      // 187: goto 18e
      // 18a: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 18d: athrow
      // 18e: ifne 1c9
      // 191: goto 198
      // 194: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 197: athrow
      // 198: aload 8
      // 19a: ldc "Font"
      // 19c: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 19f: iload 1
      // 1a0: ifne 1cb
      // 1a3: goto 1aa
      // 1a6: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1a9: athrow
      // 1aa: ifeq 1c9
      // 1ad: goto 1b4
      // 1b0: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1b3: athrow
      // 1b4: aload 8
      // 1b6: ldc "HUD Font"
      // 1b8: aload 8
      // 1ba: ldc "Font"
      // 1bc: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 1bf: invokevirtual com/google/gson/JsonObject.add (Ljava/lang/String;Lcom/google/gson/JsonElement;)V
      // 1c2: goto 1c9
      // 1c5: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1c8: athrow
      // 1c9: iload 4
      // 1cb: iload 1
      // 1cc: ifne 1f0
      // 1cf: ifeq 25e
      // 1d2: goto 1d9
      // 1d5: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1d8: athrow
      // 1d9: aload 6
      // 1db: iload 1
      // 1dc: ifne 260
      // 1df: goto 1e6
      // 1e2: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1e5: athrow
      // 1e6: instanceof sakura/module/ClickGUI
      // 1e9: goto 1f0
      // 1ec: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1ef: athrow
      // 1f0: ifeq 25e
      // 1f3: aload 8
      // 1f5: ldc "HUD Font"
      // 1f7: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 1fa: iload 1
      // 1fb: ifne 220
      // 1fe: goto 205
      // 201: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 204: athrow
      // 205: ifeq 25e
      // 208: goto 20f
      // 20b: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 20e: athrow
      // 20f: aload 8
      // 211: ldc "HUD Font"
      // 213: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 216: invokevirtual com/google/gson/JsonElement.isJsonPrimitive ()Z
      // 219: goto 220
      // 21c: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 21f: athrow
      // 220: iload 1
      // 221: ifne 24b
      // 224: ifeq 25e
      // 227: goto 22e
      // 22a: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 22d: athrow
      // 22e: ldc "Inter"
      // 230: ldc "Segoe UI"
      // 232: invokestatic java/util/Set.of (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Set;
      // 235: aload 8
      // 237: ldc "HUD Font"
      // 239: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 23c: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 23f: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 244: goto 24b
      // 247: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 24a: athrow
      // 24b: ifeq 25e
      // 24e: aload 8
      // 250: ldc "HUD Font"
      // 252: ldc "Poppins"
      // 254: invokevirtual com/google/gson/JsonObject.addProperty (Ljava/lang/String;Ljava/lang/String;)V
      // 257: goto 25e
      // 25a: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 25d: athrow
      // 25e: aload 6
      // 260: invokevirtual sakura/module/Module.fn272 ()Ljava/util/List;
      // 263: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 268: astore 9
      // 26a: aload 9
      // 26c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 271: ifeq 2cf
      // 274: aload 9
      // 276: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 27b: checkcast sakura/event/EventHelper6
      // 27e: astore 10
      // 280: iload 1
      // 281: ifne 2b2
      // 284: aload 8
      // 286: aload 10
      // 288: invokevirtual sakura/event/EventHelper6.fn723 ()Ljava/lang/String;
      // 28b: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 28e: iload 1
      // 28f: ifne 2d6
      // 292: goto 299
      // 295: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 298: athrow
      // 299: ifeq 2cb
      // 29c: goto 2a3
      // 29f: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2a2: athrow
      // 2a3: aload 10
      // 2a5: aload 8
      // 2a7: aload 10
      // 2a9: invokevirtual sakura/event/EventHelper6.fn723 ()Ljava/lang/String;
      // 2ac: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 2af: invokestatic sakura/ui/ConfigSerializer.fn1 (Lsakura/event/EventHelper6;Lcom/google/gson/JsonElement;)V
      // 2b2: goto 2cb
      // 2b5: astore 11
      // 2b7: getstatic sakura/math/SakuraBootstrap.field1 Lorg/slf4j/Logger;
      // 2ba: ldc "Skipping invalid setting {}/{}"
      // 2bc: aload 6
      // 2be: invokevirtual sakura/module/Module.fn269 ()Ljava/lang/String;
      // 2c1: aload 10
      // 2c3: invokevirtual sakura/event/EventHelper6.fn723 ()Ljava/lang/String;
      // 2c6: invokeinterface org/slf4j/Logger.warn (Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V 4
      // 2cb: iload 1
      // 2cc: ifeq 26a
      // 2cf: aload 7
      // 2d1: ldc "key"
      // 2d3: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 2d6: iload 1
      // 2d7: ifne 301
      // 2da: ifeq 2fa
      // 2dd: goto 2e4
      // 2e0: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2e3: athrow
      // 2e4: aload 6
      // 2e6: aload 7
      // 2e8: ldc "key"
      // 2ea: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 2ed: invokevirtual com/google/gson/JsonElement.getAsInt ()I
      // 2f0: invokevirtual sakura/module/Module.fn24 (I)V
      // 2f3: goto 2fa
      // 2f6: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2f9: athrow
      // 2fa: aload 7
      // 2fc: ldc "favourite"
      // 2fe: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 301: iload 1
      // 302: ifne 32a
      // 305: ifeq 325
      // 308: goto 30f
      // 30b: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 30e: athrow
      // 30f: aload 6
      // 311: aload 7
      // 313: ldc "favourite"
      // 315: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 318: invokevirtual com/google/gson/JsonElement.getAsBoolean ()Z
      // 31b: invokevirtual sakura/module/Module.fn7 (Z)V
      // 31e: goto 325
      // 321: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 324: athrow
      // 325: aload 6
      // 327: instanceof sakura/module/HudModule
      // 32a: iload 1
      // 32b: ifne 3c0
      // 32e: ifeq 3b9
      // 331: goto 338
      // 334: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 337: athrow
      // 338: aload 6
      // 33a: checkcast sakura/module/HudModule
      // 33d: astore 9
      // 33f: aload 7
      // 341: ldc "pos"
      // 343: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 346: iload 1
      // 347: ifne 3c0
      // 34a: ifeq 3b9
      // 34d: goto 354
      // 350: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 353: athrow
      // 354: aload 7
      // 356: ldc "pos"
      // 358: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 35b: astore 10
      // 35d: aload 10
      // 35f: invokevirtual com/google/gson/JsonElement.isJsonArray ()Z
      // 362: iload 1
      // 363: ifne 3c0
      // 366: ifeq 3b9
      // 369: goto 370
      // 36c: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 36f: athrow
      // 370: aload 10
      // 372: invokevirtual com/google/gson/JsonElement.getAsJsonArray ()Lcom/google/gson/JsonArray;
      // 375: invokevirtual com/google/gson/JsonArray.size ()I
      // 378: iload 1
      // 379: ifne 3c0
      // 37c: goto 383
      // 37f: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 382: athrow
      // 383: bipush 2
      // 384: if_icmplt 3b9
      // 387: goto 38e
      // 38a: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 38d: athrow
      // 38e: aload 9
      // 390: aload 10
      // 392: invokevirtual com/google/gson/JsonElement.getAsJsonArray ()Lcom/google/gson/JsonArray;
      // 395: bipush 0
      // 396: invokevirtual com/google/gson/JsonArray.get (I)Lcom/google/gson/JsonElement;
      // 399: invokevirtual com/google/gson/JsonElement.getAsFloat ()F
      // 39c: aload 10
      // 39e: invokevirtual com/google/gson/JsonElement.getAsJsonArray ()Lcom/google/gson/JsonArray;
      // 3a1: bipush 1
      // 3a2: invokevirtual com/google/gson/JsonArray.get (I)Lcom/google/gson/JsonElement;
      // 3a5: invokevirtual com/google/gson/JsonElement.getAsFloat ()F
      // 3a8: invokevirtual sakura/module/HudModule.fn2 (FF)V
      // 3ab: goto 3b9
      // 3ae: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3b1: athrow
      // 3b2: astore 11
      // 3b4: aload 9
      // 3b6: invokevirtual sakura/module/HudModule.fn125 ()V
      // 3b9: aload 7
      // 3bb: ldc "enabled"
      // 3bd: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 3c0: ifeq 3da
      // 3c3: aload 6
      // 3c5: aload 7
      // 3c7: ldc "enabled"
      // 3c9: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 3cc: invokevirtual com/google/gson/JsonElement.getAsBoolean ()Z
      // 3cf: bipush 0
      // 3d0: invokevirtual sakura/module/Module.fn1 (ZZ)V
      // 3d3: goto 3da
      // 3d6: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3d9: athrow
      // 3da: iload 1
      // 3db: ifeq 0b0
      // 3de: aload 2
      // 3df: ldc "window"
      // 3e1: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 3e4: iload 1
      // 3e5: ifne 40d
      // 3e8: ifeq 4b4
      // 3eb: goto 3f2
      // 3ee: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3f1: athrow
      // 3f2: aload 2
      // 3f3: ldc "window"
      // 3f5: iload 1
      // 3f6: ifne 41a
      // 3f9: goto 400
      // 3fc: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3ff: athrow
      // 400: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 403: invokevirtual com/google/gson/JsonElement.isJsonArray ()Z
      // 406: goto 40d
      // 409: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 40c: athrow
      // 40d: ifeq 4b4
      // 410: aload 2
      // 411: ldc "window"
      // 413: goto 41a
      // 416: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 419: athrow
      // 41a: invokevirtual com/google/gson/JsonObject.getAsJsonArray (Ljava/lang/String;)Lcom/google/gson/JsonArray;
      // 41d: astore 5
      // 41f: aload 5
      // 421: invokevirtual com/google/gson/JsonArray.size ()I
      // 424: bipush 2
      // 425: iload 1
      // 426: ifne 495
      // 429: if_icmplt 484
      // 42c: goto 433
      // 42f: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 432: athrow
      // 433: aload 5
      // 435: bipush 0
      // 436: invokevirtual com/google/gson/JsonArray.get (I)Lcom/google/gson/JsonElement;
      // 439: invokevirtual com/google/gson/JsonElement.getAsFloat ()F
      // 43c: fstore 6
      // 43e: aload 5
      // 440: bipush 1
      // 441: invokevirtual com/google/gson/JsonArray.get (I)Lcom/google/gson/JsonElement;
      // 444: invokevirtual com/google/gson/JsonElement.getAsFloat ()F
      // 447: fstore 7
      // 449: fload 6
      // 44b: invokestatic java/lang/Float.isNaN (F)Z
      // 44e: iload 1
      // 44f: ifne 494
      // 452: ifne 484
      // 455: goto 45c
      // 458: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 45b: athrow
      // 45c: fload 7
      // 45e: invokestatic java/lang/Float.isNaN (F)Z
      // 461: iload 1
      // 462: ifne 494
      // 465: goto 46c
      // 468: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 46b: athrow
      // 46c: ifne 484
      // 46f: goto 476
      // 472: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 475: athrow
      // 476: fload 6
      // 478: fload 7
      // 47a: invokestatic sakura/screen/ClickGuiScreen.fn8 (FF)V
      // 47d: goto 484
      // 480: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 483: athrow
      // 484: aload 5
      // 486: iload 1
      // 487: ifne 4a5
      // 48a: invokevirtual com/google/gson/JsonArray.size ()I
      // 48d: goto 494
      // 490: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 493: athrow
      // 494: bipush 4
      // 495: if_icmplt 4b4
      // 498: aload 5
      // 49a: bipush 2
      // 49b: invokevirtual com/google/gson/JsonArray.get (I)Lcom/google/gson/JsonElement;
      // 49e: goto 4a5
      // 4a1: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 4a4: athrow
      // 4a5: invokevirtual com/google/gson/JsonElement.getAsFloat ()F
      // 4a8: aload 5
      // 4aa: bipush 3
      // 4ab: invokevirtual com/google/gson/JsonArray.get (I)Lcom/google/gson/JsonElement;
      // 4ae: invokevirtual com/google/gson/JsonElement.getAsFloat ()F
      // 4b1: invokestatic sakura/screen/ClickGuiScreen.fn9 (FF)V
      // 4b4: goto 4cf
      // 4b7: astore 2
      // 4b8: getstatic sakura/math/SakuraBootstrap.field1 Lorg/slf4j/Logger;
      // 4bb: ldc_w "Could not load the configuration; using defaults"
      // 4be: aload 2
      // 4bf: invokeinterface org/slf4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
      // 4c4: aload 0
      // 4c5: invokevirtual sakura/hud/HudHelper2.fn10 ()V
      // 4c8: aload 0
      // 4c9: getfield sakura/hud/HudHelper2.field2 Lsakura/core/CoreHelper95;
      // 4cc: invokevirtual sakura/core/CoreHelper95.fn329 ()V
      // 4cf: return
   }

   private void fn10() {
      try {
         Path var1 = this.field3.resolveSibling("sakura-invalid-" + UUID.randomUUID() + ".json.bak");
         SakuraPaths.field2.fn1(this.field3, var1);
         SakuraBootstrap.field1.warn("Invalid configuration backed up to {}", var1.getFileName());
      } catch (IOException var2) {
         SakuraBootstrap.field1.warn("Could not back up the invalid configuration", var2);
      }
   }

   public void fn11() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/hud/SafeFileStore.fn13 ()I
      // 003: new com/google/gson/JsonObject
      // 006: dup
      // 007: invokespecial com/google/gson/JsonObject.<init> ()V
      // 00a: astore 2
      // 00b: istore 1
      // 00c: aload 2
      // 00d: ldc "sakuraTypography"
      // 00f: bipush 2
      // 010: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 013: invokevirtual com/google/gson/JsonObject.addProperty (Ljava/lang/String;Ljava/lang/Number;)V
      // 016: new com/google/gson/JsonObject
      // 019: dup
      // 01a: invokespecial com/google/gson/JsonObject.<init> ()V
      // 01d: astore 3
      // 01e: aload 0
      // 01f: getfield sakura/hud/HudHelper2.field2 Lsakura/core/CoreHelper95;
      // 022: invokevirtual sakura/core/CoreHelper95.fn328 ()Ljava/util/List;
      // 025: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 02a: astore 4
      // 02c: aload 4
      // 02e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 033: ifeq 12a
      // 036: aload 4
      // 038: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 03d: checkcast sakura/module/Module
      // 040: astore 5
      // 042: new com/google/gson/JsonObject
      // 045: dup
      // 046: invokespecial com/google/gson/JsonObject.<init> ()V
      // 049: astore 6
      // 04b: aload 6
      // 04d: ldc "enabled"
      // 04f: aload 5
      // 051: invokevirtual sakura/module/Module.fn273 ()Z
      // 054: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 057: invokevirtual com/google/gson/JsonObject.addProperty (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 05a: aload 6
      // 05c: ldc "key"
      // 05e: aload 5
      // 060: invokevirtual sakura/module/Module.fn275 ()I
      // 063: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 066: invokevirtual com/google/gson/JsonObject.addProperty (Ljava/lang/String;Ljava/lang/Number;)V
      // 069: aload 6
      // 06b: iload 1
      // 06c: ifeq 0d0
      // 06f: ldc "favourite"
      // 071: aload 5
      // 073: invokevirtual sakura/module/Module.fn276 ()Z
      // 076: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 079: invokevirtual com/google/gson/JsonObject.addProperty (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 07c: iload 1
      // 07d: ifeq 131
      // 080: goto 087
      // 083: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 086: athrow
      // 087: aload 5
      // 089: instanceof sakura/module/HudModule
      // 08c: ifeq 0c9
      // 08f: goto 096
      // 092: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 095: athrow
      // 096: aload 5
      // 098: checkcast sakura/module/HudModule
      // 09b: astore 7
      // 09d: new com/google/gson/JsonArray
      // 0a0: dup
      // 0a1: invokespecial com/google/gson/JsonArray.<init> ()V
      // 0a4: astore 8
      // 0a6: aload 8
      // 0a8: aload 7
      // 0aa: invokevirtual sakura/module/HudModule.fn123 ()F
      // 0ad: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0b0: invokevirtual com/google/gson/JsonArray.add (Ljava/lang/Number;)V
      // 0b3: aload 8
      // 0b5: aload 7
      // 0b7: invokevirtual sakura/module/HudModule.fn124 ()F
      // 0ba: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0bd: invokevirtual com/google/gson/JsonArray.add (Ljava/lang/Number;)V
      // 0c0: aload 6
      // 0c2: ldc "pos"
      // 0c4: aload 8
      // 0c6: invokevirtual com/google/gson/JsonObject.add (Ljava/lang/String;Lcom/google/gson/JsonElement;)V
      // 0c9: new com/google/gson/JsonObject
      // 0cc: dup
      // 0cd: invokespecial com/google/gson/JsonObject.<init> ()V
      // 0d0: astore 7
      // 0d2: aload 5
      // 0d4: invokevirtual sakura/module/Module.fn272 ()Ljava/util/List;
      // 0d7: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0dc: astore 8
      // 0de: aload 8
      // 0e0: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0e5: ifeq 112
      // 0e8: aload 8
      // 0ea: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0ef: checkcast sakura/event/EventHelper6
      // 0f2: astore 9
      // 0f4: aload 7
      // 0f6: aload 9
      // 0f8: invokevirtual sakura/event/EventHelper6.fn723 ()Ljava/lang/String;
      // 0fb: aload 9
      // 0fd: invokevirtual sakura/event/EventHelper6.fn145 ()Lcom/google/gson/JsonElement;
      // 100: invokevirtual com/google/gson/JsonObject.add (Ljava/lang/String;Lcom/google/gson/JsonElement;)V
      // 103: iload 1
      // 104: ifeq 126
      // 107: iload 1
      // 108: ifne 0de
      // 10b: goto 112
      // 10e: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 111: athrow
      // 112: aload 6
      // 114: ldc "settings"
      // 116: aload 7
      // 118: invokevirtual com/google/gson/JsonObject.add (Ljava/lang/String;Lcom/google/gson/JsonElement;)V
      // 11b: aload 3
      // 11c: aload 5
      // 11e: invokevirtual sakura/module/Module.fn269 ()Ljava/lang/String;
      // 121: aload 6
      // 123: invokevirtual com/google/gson/JsonObject.add (Ljava/lang/String;Lcom/google/gson/JsonElement;)V
      // 126: iload 1
      // 127: ifne 02c
      // 12a: aload 2
      // 12b: ldc "modules"
      // 12d: aload 3
      // 12e: invokevirtual com/google/gson/JsonObject.add (Ljava/lang/String;Lcom/google/gson/JsonElement;)V
      // 131: invokestatic sakura/screen/ClickGuiScreen.fn367 ()[F
      // 134: astore 4
      // 136: iload 1
      // 137: ifeq 1aa
      // 13a: aload 4
      // 13c: bipush 0
      // 13d: faload
      // 13e: invokestatic java/lang/Float.isNaN (F)Z
      // 141: ifne 1a2
      // 144: goto 14b
      // 147: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 14a: athrow
      // 14b: aload 4
      // 14d: bipush 1
      // 14e: faload
      // 14f: invokestatic java/lang/Float.isNaN (F)Z
      // 152: ifne 1a2
      // 155: goto 15c
      // 158: invokestatic sakura/hud/HudHelper2.fn5 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 15b: athrow
      // 15c: new com/google/gson/JsonArray
      // 15f: dup
      // 160: invokespecial com/google/gson/JsonArray.<init> ()V
      // 163: astore 5
      // 165: aload 5
      // 167: aload 4
      // 169: bipush 0
      // 16a: faload
      // 16b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 16e: invokevirtual com/google/gson/JsonArray.add (Ljava/lang/Number;)V
      // 171: aload 5
      // 173: aload 4
      // 175: bipush 1
      // 176: faload
      // 177: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 17a: invokevirtual com/google/gson/JsonArray.add (Ljava/lang/Number;)V
      // 17d: invokestatic sakura/screen/ClickGuiScreen.fn368 ()[F
      // 180: astore 6
      // 182: aload 5
      // 184: aload 6
      // 186: bipush 0
      // 187: faload
      // 188: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 18b: invokevirtual com/google/gson/JsonArray.add (Ljava/lang/Number;)V
      // 18e: aload 5
      // 190: aload 6
      // 192: bipush 1
      // 193: faload
      // 194: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 197: invokevirtual com/google/gson/JsonArray.add (Ljava/lang/Number;)V
      // 19a: aload 2
      // 19b: ldc "window"
      // 19d: aload 5
      // 19f: invokevirtual com/google/gson/JsonObject.add (Ljava/lang/String;Lcom/google/gson/JsonElement;)V
      // 1a2: aload 0
      // 1a3: getfield sakura/hud/HudHelper2.field3 Ljava/nio/file/Path;
      // 1a6: aload 2
      // 1a7: invokestatic sakura/hud/SakuraPaths.fn2 (Ljava/nio/file/Path;Lcom/google/gson/JsonObject;)V
      // 1aa: goto 1bc
      // 1ad: astore 5
      // 1af: getstatic sakura/math/SakuraBootstrap.field1 Lorg/slf4j/Logger;
      // 1b2: ldc_w "Could not save the configuration"
      // 1b5: aload 5
      // 1b7: invokeinterface org/slf4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
      // 1bc: return
   }

   private static Exception fn5(Exception var0) {
      return var0;
   }
}
