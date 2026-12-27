package sakura.core;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.hud.SakuraPaths;
import sakura.module.Module;
import sakura.net.SubCategory;
import sakura.util.LyricsLookupService;
import sakura.util.SystemMediaBridge;

public class LyricsHud extends CoreHelper63 {
   private static volatile String str1;
   private static volatile long longVal1;
   private static volatile String str2;
   private static volatile long longVal2;
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Source", "Auto", "Auto", "System", "Game", "File"));
   private final LyricsLookupService field2 = new LyricsLookupService();
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Lyrics", false));
   private final EventHelper2 field4 = this.fn1(new EventHelper2("Equalizer", true));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Progress Bar", true));
   private final EventHelper2 field6 = this.fn1(new EventHelper2("Show When Idle", true));
   private final NumberSetting field7 = this.fn1(new NumberSetting("Hide After", 30.0, 0.0, 120.0, 1.0, "s"));
   private final EventHelper2 field8 = this.fn1(new EventHelper2("Allow System Media", false));
   private final EventHelper2 field9 = this.fn1(new EventHelper2("Allow Other Media Sessions", false));
   private String str3;
   private String str4 = "";
   private float floatVal1 = -1.0F;
   private boolean flag1;
   private String str5;
   private long longVal3;
   private int intVal1;

   public static void fn1(class_2561 param0) {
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
      // 05: aload 1
      // 06: ifnull 1c
      // 09: ifnonnull 1b
      // 0c: goto 13
      // 0f: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 12: athrow
      // 13: aconst_null
      // 14: goto 21
      // 17: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1a: athrow
      // 1b: aload 0
      // 1c: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 21: putstatic sakura/core/LyricsHud.str1 Ljava/lang/String;
      // 24: invokestatic java/lang/System.currentTimeMillis ()J
      // 27: putstatic sakura/core/LyricsHud.longVal1 J
      // 2a: return
   }

   public static void fn1(class_2960 param0) {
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
      // 05: aload 1
      // 06: ifnull 14
      // 09: ifnull 5b
      // 0c: goto 13
      // 0f: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 12: athrow
      // 13: aload 0
      // 14: invokevirtual net/minecraft/class_2960.method_12832 ()Ljava/lang/String;
      // 17: astore 2
      // 18: aload 2
      // 19: aload 1
      // 1a: ifnull 52
      // 1d: ldc "music"
      // 1f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 22: ifne 47
      // 25: goto 2c
      // 28: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2b: athrow
      // 2c: aload 2
      // 2d: aload 1
      // 2e: ifnull 52
      // 31: goto 38
      // 34: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 37: athrow
      // 38: ldc "music."
      // 3a: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 3d: ifeq 5b
      // 40: goto 47
      // 43: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 46: athrow
      // 47: aload 2
      // 48: invokestatic sakura/core/LyricsHud.fn21 (Ljava/lang/String;)Ljava/lang/String;
      // 4b: goto 52
      // 4e: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 51: athrow
      // 52: putstatic sakura/core/LyricsHud.str2 Ljava/lang/String;
      // 55: invokestatic java/lang/System.currentTimeMillis ()J
      // 58: putstatic sakura/core/LyricsHud.longVal2 J
      // 5b: return
   }

   private static String fn21(String param0) {
      String var2 = param0.startsWith("music.") ? param0.substring(6) : param0;
      String[] var3 = var2.replace('_', ' ').split("\\.");
      StringBuilder var4 = new StringBuilder();
      for (String var8 : var3) {
         if (!var8.isEmpty()) {
            if (!var4.isEmpty()) {
               var4.append(' ');
            }
            var4.append(Character.toUpperCase(var8.charAt(0))).append(var8.substring(1));
         }
      }
      return var4.isEmpty() ? "Music" : var4.toString();
   }

   private static String fn22(String param0) {
      if (param0 == null || param0.isEmpty()) {
         return "System";
      }
      String var2 = param0.toLowerCase(java.util.Locale.ROOT);
      if (var2.contains("spotify")) return "Spotify";
      if (var2.contains("chrome")) return "Chrome";
      if (var2.contains("msedge") || var2.contains("edge") || var2.contains("edgegdi")) return "Edge";
      if (var2.contains("firefox")) return "Firefox";
      if (var2.contains("opera")) return "Opera";
      if (var2.contains("brave")) return "Brave";
      if (var2.contains("vivaldi")) return "Vivaldi";
      if (var2.contains("netflix")) return "Netflix";
      if (var2.contains("vlc")) return "VLC";
      if (var2.contains("foobar")) return "foobar2000";
      if (var2.contains("applemusic") || var2.contains("apple music")) return "Apple Music";
      if (var2.contains("itunes")) return "iTunes";
      if (var2.contains("deezer")) return "Deezer";
      if (var2.contains("tidal")) return "TIDAL";
      if (var2.contains("youtubemusic") || var2.contains("ytmusic")) return "YT Music";
      if (var2.contains("youtube")) return "YouTube";
      if (var2.contains("groove") || var2.contains("zune") || var2.contains("mediaplayer")) return "Media Player";
      if (var2.contains("wmplayer") || var2.contains("windows media")) return "WMP";
      if (var2.contains("winamp")) return "Winamp";
      if (var2.contains("aimp")) return "AIMP";
      String var6 = param0.replaceAll("(?<=[a-z])(?=[A-Z])", " ").replace('-', ' ').replace('.', ' ').trim();
      return var6.isEmpty() ? "System" : var6;
   }

   public LyricsHud() {
      super("Now Playing", "Current media from supported system apps, the game or a text file", SubCategory.field21, 0.0F, 0.3F);
   }

   @Override
   public void fn73() {
      this.fn135();
      SystemMediaBridge.fn40();
   }

   @Override
   public void fn76() {
      this.field2.fn33();
      SystemMediaBridge.fn2(false);
      SystemMediaBridge.fn41();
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
      // 003: aload 0
      // 004: invokevirtual sakura/core/LyricsHud.fn135 ()V
      // 007: astore 1
      // 008: invokestatic sakura/util/SystemMediaBridge.fn42 ()V
      // 00b: aload 0
      // 00c: aload 1
      // 00d: ifnull 094
      // 010: getfield sakura/core/LyricsHud.field3 Lsakura/event/EventHelper2;
      // 013: invokevirtual sakura/event/EventHelper2.fn705 ()Z
      // 016: ifeq 08c
      // 019: goto 020
      // 01c: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 01f: athrow
      // 020: aload 0
      // 021: aload 1
      // 022: ifnull 094
      // 025: goto 02c
      // 028: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 02b: athrow
      // 02c: getfield sakura/core/LyricsHud.field8 Lsakura/event/EventHelper2;
      // 02f: invokevirtual sakura/event/EventHelper2.fn705 ()Z
      // 032: ifeq 08c
      // 035: goto 03c
      // 038: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 03b: athrow
      // 03c: aload 0
      // 03d: aload 1
      // 03e: ifnull 082
      // 041: goto 048
      // 044: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 047: athrow
      // 048: getfield sakura/core/LyricsHud.field1 Lsakura/event/EventHelper3;
      // 04b: ldc_w "Auto"
      // 04e: invokevirtual sakura/event/EventHelper3.fn98 (Ljava/lang/String;)Z
      // 051: ifne 07a
      // 054: goto 05b
      // 057: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 05a: athrow
      // 05b: aload 0
      // 05c: aload 1
      // 05d: ifnull 094
      // 060: goto 067
      // 063: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 066: athrow
      // 067: getfield sakura/core/LyricsHud.field1 Lsakura/event/EventHelper3;
      // 06a: ldc_w "System"
      // 06d: invokevirtual sakura/event/EventHelper3.fn98 (Ljava/lang/String;)Z
      // 070: ifeq 08c
      // 073: goto 07a
      // 076: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 079: athrow
      // 07a: aload 0
      // 07b: goto 082
      // 07e: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 081: athrow
      // 082: getfield sakura/core/LyricsHud.field2 Lsakura/util/LyricsLookupService;
      // 085: invokevirtual sakura/util/LyricsLookupService.fn34 ()V
      // 088: aload 1
      // 089: ifnonnull 09a
      // 08c: aload 0
      // 08d: goto 094
      // 090: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 093: athrow
      // 094: getfield sakura/core/LyricsHud.field2 Lsakura/util/LyricsLookupService;
      // 097: invokevirtual sakura/util/LyricsLookupService.fn33 ()V
      // 09a: getstatic sakura/core/LyricsHud.mcObj1 Lnet/minecraft/class_310;
      // 09d: aload 1
      // 09e: ifnull 0b8
      // 0a1: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0a4: ifnull 11f
      // 0a7: goto 0ae
      // 0aa: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0ad: athrow
      // 0ae: getstatic sakura/core/LyricsHud.mcObj1 Lnet/minecraft/class_310;
      // 0b1: goto 0b8
      // 0b4: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0b7: athrow
      // 0b8: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0bb: ifnull 11f
      // 0be: aload 0
      // 0bf: aload 1
      // 0c0: ifnull 0e9
      // 0c3: goto 0ca
      // 0c6: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0c9: athrow
      // 0ca: dup
      // 0cb: getfield sakura/core/LyricsHud.intVal1 I
      // 0ce: bipush 1
      // 0cf: iadd
      // 0d0: dup_x1
      // 0d1: putfield sakura/core/LyricsHud.intVal1 I
      // 0d4: bipush 10
      // 0d6: irem
      // 0d7: ifne 0ec
      // 0da: goto 0e1
      // 0dd: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0e0: athrow
      // 0e1: aload 0
      // 0e2: goto 0e9
      // 0e5: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0e8: athrow
      // 0e9: invokevirtual sakura/core/LyricsHud.fn136 ()V
      // 0ec: invokestatic java/lang/System.currentTimeMillis ()J
      // 0ef: lstore 2
      // 0f0: aload 1
      // 0f1: ifnull 114
      // 0f4: lload 2
      // 0f5: aload 0
      // 0f6: getfield sakura/core/LyricsHud.longVal3 J
      // 0f9: lsub
      // 0fa: ldc2_w 2000
      // 0fd: lcmp
      // 0fe: ifle 11b
      // 101: goto 108
      // 104: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 107: athrow
      // 108: aload 0
      // 109: lload 2
      // 10a: putfield sakura/core/LyricsHud.longVal3 J
      // 10d: goto 114
      // 110: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 113: athrow
      // 114: aload 0
      // 115: invokestatic sakura/core/LyricsHud.fn137 ()Ljava/lang/String;
      // 118: putfield sakura/core/LyricsHud.str5 Ljava/lang/String;
      // 11b: aload 1
      // 11c: ifnonnull 12b
      // 11f: aload 0
      // 120: bipush 0
      // 121: putfield sakura/core/LyricsHud.flag1 Z
      // 124: goto 12b
      // 127: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 12a: athrow
      // 12b: return
   }

   private void fn135() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 03: aload 0
      // 04: getfield sakura/core/LyricsHud.field9 Lsakura/event/EventHelper2;
      // 07: invokevirtual sakura/event/EventHelper2.fn705 ()Z
      // 0a: invokestatic sakura/util/SystemMediaBridge.fn3 (Z)V
      // 0d: astore 1
      // 0e: aload 0
      // 0f: getfield sakura/core/LyricsHud.field8 Lsakura/event/EventHelper2;
      // 12: invokevirtual sakura/event/EventHelper2.fn705 ()Z
      // 15: aload 1
      // 16: ifnull 34
      // 19: ifeq 65
      // 1c: goto 23
      // 1f: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 22: athrow
      // 23: aload 0
      // 24: getfield sakura/core/LyricsHud.field1 Lsakura/event/EventHelper3;
      // 27: ldc_w "Game"
      // 2a: invokevirtual sakura/event/EventHelper3.fn98 (Ljava/lang/String;)Z
      // 2d: goto 34
      // 30: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 33: athrow
      // 34: aload 1
      // 35: ifnull 53
      // 38: ifne 65
      // 3b: goto 42
      // 3e: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 41: athrow
      // 42: aload 0
      // 43: getfield sakura/core/LyricsHud.field1 Lsakura/event/EventHelper3;
      // 46: ldc_w "File"
      // 49: invokevirtual sakura/event/EventHelper3.fn98 (Ljava/lang/String;)Z
      // 4c: goto 53
      // 4f: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 52: athrow
      // 53: aload 1
      // 54: ifnull 62
      // 57: ifne 65
      // 5a: goto 61
      // 5d: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 60: athrow
      // 61: bipush 1
      // 62: goto 66
      // 65: bipush 0
      // 66: invokestatic sakura/util/SystemMediaBridge.fn2 (Z)V
      // 69: return
   }

   private void fn136() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 2
      // 002: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 005: ldc2_w 1.7976931348623157E308
      // 008: dstore 3
      // 009: astore 1
      // 00a: getstatic sakura/core/LyricsHud.mcObj1 Lnet/minecraft/class_310;
      // 00d: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 010: invokevirtual net/minecraft/class_638.method_72019 ()Ljava/util/Set;
      // 013: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 018: astore 5
      // 01a: aload 5
      // 01c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 021: ifeq 0c5
      // 024: aload 5
      // 026: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 02b: checkcast net/minecraft/class_2586
      // 02e: astore 6
      // 030: aload 1
      // 031: ifnull 0cc
      // 034: aload 6
      // 036: aload 1
      // 037: ifnull 057
      // 03a: goto 041
      // 03d: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 040: athrow
      // 041: instanceof net/minecraft/class_2619
      // 044: ifeq 0c1
      // 047: goto 04e
      // 04a: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 04d: athrow
      // 04e: aload 6
      // 050: goto 057
      // 053: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 056: athrow
      // 057: checkcast net/minecraft/class_2619
      // 05a: astore 7
      // 05c: aload 7
      // 05e: invokevirtual net/minecraft/class_2619.method_60784 ()Lnet/minecraft/class_9794;
      // 061: invokevirtual net/minecraft/class_9794.method_60754 ()Z
      // 064: aload 1
      // 065: ifnull 08c
      // 068: ifeq 0c1
      // 06b: goto 072
      // 06e: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 071: athrow
      // 072: aload 7
      // 074: aload 1
      // 075: ifnull 091
      // 078: goto 07f
      // 07b: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 07e: athrow
      // 07f: invokevirtual net/minecraft/class_2619.method_54079 ()Lnet/minecraft/class_1799;
      // 082: invokevirtual net/minecraft/class_1799.method_7960 ()Z
      // 085: goto 08c
      // 088: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 08b: athrow
      // 08c: ifne 0c1
      // 08f: aload 6
      // 091: invokevirtual net/minecraft/class_2586.method_11016 ()Lnet/minecraft/class_2338;
      // 094: getstatic sakura/core/LyricsHud.mcObj1 Lnet/minecraft/class_310;
      // 097: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 09a: invokevirtual net/minecraft/class_746.method_24515 ()Lnet/minecraft/class_2338;
      // 09d: invokevirtual net/minecraft/class_2338.method_10262 (Lnet/minecraft/class_2382;)D
      // 0a0: dstore 8
      // 0a2: dload 8
      // 0a4: aload 1
      // 0a5: ifnull 0bd
      // 0a8: dload 3
      // 0a9: dcmpg
      // 0aa: ifge 0c1
      // 0ad: goto 0b4
      // 0b0: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0b3: athrow
      // 0b4: dload 8
      // 0b6: goto 0bd
      // 0b9: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0bc: athrow
      // 0bd: dstore 3
      // 0be: aload 7
      // 0c0: astore 2
      // 0c1: aload 1
      // 0c2: ifnonnull 01a
      // 0c5: goto 0cc
      // 0c8: astore 5
      // 0ca: aconst_null
      // 0cb: astore 2
      // 0cc: aload 2
      // 0cd: aload 1
      // 0ce: ifnull 0f3
      // 0d1: ifnonnull 0eb
      // 0d4: goto 0db
      // 0d7: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0da: athrow
      // 0db: aload 0
      // 0dc: bipush 0
      // 0dd: putfield sakura/core/LyricsHud.flag1 Z
      // 0e0: aload 1
      // 0e1: ifnonnull 1c2
      // 0e4: goto 0eb
      // 0e7: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0ea: athrow
      // 0eb: aload 2
      // 0ec: goto 0f3
      // 0ef: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0f2: athrow
      // 0f3: invokevirtual net/minecraft/class_2619.method_60784 ()Lnet/minecraft/class_9794;
      // 0f6: invokevirtual net/minecraft/class_9794.method_60759 ()Lnet/minecraft/class_9793;
      // 0f9: astore 5
      // 0fb: aload 0
      // 0fc: aload 5
      // 0fe: aload 1
      // 0ff: ifnull 121
      // 102: ifnonnull 11f
      // 105: goto 10c
      // 108: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 10b: athrow
      // 10c: aload 2
      // 10d: invokevirtual net/minecraft/class_2619.method_54079 ()Lnet/minecraft/class_1799;
      // 110: invokevirtual net/minecraft/class_1799.method_7964 ()Lnet/minecraft/class_2561;
      // 113: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 118: goto 129
      // 11b: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 11e: athrow
      // 11f: aload 5
      // 121: invokevirtual net/minecraft/class_9793.comp_2836 ()Lnet/minecraft/class_2561;
      // 124: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 129: putfield sakura/core/LyricsHud.str3 Ljava/lang/String;
      // 12c: aload 2
      // 12d: invokevirtual net/minecraft/class_2619.method_60784 ()Lnet/minecraft/class_9794;
      // 130: invokevirtual net/minecraft/class_9794.method_60761 ()J
      // 133: lstore 6
      // 135: aload 5
      // 137: aload 1
      // 138: ifnull 14f
      // 13b: ifnonnull 14d
      // 13e: goto 145
      // 141: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 144: athrow
      // 145: bipush 0
      // 146: goto 152
      // 149: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 14c: athrow
      // 14d: aload 5
      // 14f: invokevirtual net/minecraft/class_9793.method_60750 ()I
      // 152: istore 8
      // 154: aload 1
      // 155: ifnull 1b0
      // 158: iload 8
      // 15a: ifle 1a2
      // 15d: goto 164
      // 160: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 163: athrow
      // 164: aload 0
      // 165: fconst_0
      // 166: fconst_1
      // 167: lload 6
      // 169: l2f
      // 16a: iload 8
      // 16c: i2f
      // 16d: fdiv
      // 16e: invokestatic java/lang/Math.min (FF)F
      // 171: invokestatic java/lang/Math.max (FF)F
      // 174: putfield sakura/core/LyricsHud.floatVal1 F
      // 177: aload 0
      // 178: lload 6
      // 17a: ldc2_w 20
      // 17d: ldiv
      // 17e: invokestatic sakura/core/LyricsHud.fn2 (J)Ljava/lang/String;
      // 181: iload 8
      // 183: i2l
      // 184: ldc2_w 20
      // 187: ldiv
      // 188: invokestatic sakura/core/LyricsHud.fn2 (J)Ljava/lang/String;
      // 18b: ldc_w " / "
      // 18e: swap
      // 18f: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 194: putfield sakura/core/LyricsHud.str4 Ljava/lang/String;
      // 197: aload 1
      // 198: ifnonnull 1bd
      // 19b: goto 1a2
      // 19e: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1a1: athrow
      // 1a2: aload 0
      // 1a3: ldc_w -1.0
      // 1a6: putfield sakura/core/LyricsHud.floatVal1 F
      // 1a9: goto 1b0
      // 1ac: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1af: athrow
      // 1b0: aload 0
      // 1b1: lload 6
      // 1b3: ldc2_w 20
      // 1b6: ldiv
      // 1b7: invokestatic sakura/core/LyricsHud.fn2 (J)Ljava/lang/String;
      // 1ba: putfield sakura/core/LyricsHud.str4 Ljava/lang/String;
      // 1bd: aload 0
      // 1be: bipush 1
      // 1bf: putfield sakura/core/LyricsHud.flag1 Z
      // 1c2: return
   }

   private static String fn2(long var0) {
      return String.format(Locale.ROOT, "%d:%02d", var0 / 60L, var0 % 60L);
   }

   private static String fn137() {
      Module[] var0 = Category.fn120();

      try {
         Path var1 = FabricLoader.getInstance().getConfigDir().resolve("sakura-nowplaying.txt");
         if (!Files.isRegularFile(var1)) {
            return null;
         } else {
            String var2 = new String(SakuraPaths.field2.fn1(var1, 8192), StandardCharsets.UTF_8).trim();

            int var10000;
            label70: {
               try {
                  var10000 = ((var2.isEmpty()) ? 1 : 0);
                  if (var0 == null) {
                     break label70;
                  }

                  if (var10000 != 0) {
                     return null;
                  }
               } catch (Exception var7) {
                  throw fn7(var7);
               }

               var10000 = var2.indexOf(10);
            }

            int var3 = var10000;

            label59: {
               label58: {
                  try {
                     var10000 = var3;
                     if (var0 == null) {
                        break label59;
                     }

                     if (var3 < 0) {
                        break label58;
                     }
                  } catch (Exception var6) {
                     throw fn7(var6);
                  }

                  var2 = var2.substring(0, var3).trim();
               }

               try {
                  if (var0 == null) {
                     return var2;
                  }

                  var10000 = var2.length();
               } catch (Exception var5) {
                  throw fn7(var5);
               }
            }

            try {
               if (var10000 > 120) {
                  return var2.substring(0, 120).trim();
               }
            } catch (Exception var4) {
               throw fn7(var4);
            }

            return var2;
         }
      } catch (Exception var8) {
         return null;
      }
   }

   @Override
   public void fn1(class_332 param1, float param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 5
      // 003: aconst_null
      // 004: astore 6
      // 006: ldc_w -1.0
      // 009: fstore 7
      // 00b: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 00e: bipush 0
      // 00f: istore 8
      // 011: astore 4
      // 013: invokestatic java/lang/System.currentTimeMillis ()J
      // 016: lstore 9
      // 018: aload 0
      // 019: getfield sakura/core/LyricsHud.field7 Lsakura/event/NumberSetting;
      // 01c: invokevirtual sakura/event/NumberSetting.fn719 ()I
      // 01f: aload 4
      // 021: ifnull 03f
      // 024: ifgt 038
      // 027: goto 02e
      // 02a: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 02d: athrow
      // 02e: ldc2_w 9223372036854775807
      // 031: goto 044
      // 034: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 037: athrow
      // 038: aload 0
      // 039: getfield sakura/core/LyricsHud.field7 Lsakura/event/NumberSetting;
      // 03c: invokevirtual sakura/event/NumberSetting.fn719 ()I
      // 03f: i2l
      // 040: ldc2_w 1000
      // 043: lmul
      // 044: lstore 11
      // 046: aload 0
      // 047: getfield sakura/core/LyricsHud.field1 Lsakura/event/EventHelper3;
      // 04a: ldc_w "Game"
      // 04d: invokevirtual sakura/event/EventHelper3.fn98 (Ljava/lang/String;)Z
      // 050: aload 4
      // 052: ifnull 070
      // 055: ifne 083
      // 058: goto 05f
      // 05b: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 05e: athrow
      // 05f: aload 0
      // 060: getfield sakura/core/LyricsHud.field1 Lsakura/event/EventHelper3;
      // 063: ldc_w "File"
      // 066: invokevirtual sakura/event/EventHelper3.fn98 (Ljava/lang/String;)Z
      // 069: goto 070
      // 06c: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 06f: athrow
      // 070: aload 4
      // 072: ifnull 080
      // 075: ifne 083
      // 078: goto 07f
      // 07b: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 07e: athrow
      // 07f: bipush 1
      // 080: goto 084
      // 083: bipush 0
      // 084: istore 13
      // 086: aload 0
      // 087: getfield sakura/core/LyricsHud.field1 Lsakura/event/EventHelper3;
      // 08a: ldc_w "System"
      // 08d: invokevirtual sakura/event/EventHelper3.fn98 (Ljava/lang/String;)Z
      // 090: aload 4
      // 092: ifnull 0b0
      // 095: ifne 0c3
      // 098: goto 09f
      // 09b: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 09e: athrow
      // 09f: aload 0
      // 0a0: getfield sakura/core/LyricsHud.field1 Lsakura/event/EventHelper3;
      // 0a3: ldc_w "File"
      // 0a6: invokevirtual sakura/event/EventHelper3.fn98 (Ljava/lang/String;)Z
      // 0a9: goto 0b0
      // 0ac: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0af: athrow
      // 0b0: aload 4
      // 0b2: ifnull 0c0
      // 0b5: ifne 0c3
      // 0b8: goto 0bf
      // 0bb: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0be: athrow
      // 0bf: bipush 1
      // 0c0: goto 0c4
      // 0c3: bipush 0
      // 0c4: istore 14
      // 0c6: aload 0
      // 0c7: getfield sakura/core/LyricsHud.field1 Lsakura/event/EventHelper3;
      // 0ca: ldc_w "System"
      // 0cd: invokevirtual sakura/event/EventHelper3.fn98 (Ljava/lang/String;)Z
      // 0d0: aload 4
      // 0d2: ifnull 0f0
      // 0d5: ifne 103
      // 0d8: goto 0df
      // 0db: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0de: athrow
      // 0df: aload 0
      // 0e0: getfield sakura/core/LyricsHud.field1 Lsakura/event/EventHelper3;
      // 0e3: ldc_w "Game"
      // 0e6: invokevirtual sakura/event/EventHelper3.fn98 (Ljava/lang/String;)Z
      // 0e9: goto 0f0
      // 0ec: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0ef: athrow
      // 0f0: aload 4
      // 0f2: ifnull 100
      // 0f5: ifne 103
      // 0f8: goto 0ff
      // 0fb: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0fe: athrow
      // 0ff: bipush 1
      // 100: goto 104
      // 103: bipush 0
      // 104: istore 15
      // 106: iload 3
      // 107: ifeq 11f
      // 10a: ldc_w "Artist - Song title"
      // 10d: astore 5
      // 10f: ldc_w "Spotify · 1:23 / 3:45"
      // 112: astore 6
      // 114: ldc_w 0.4
      // 117: fstore 7
      // 119: bipush 1
      // 11a: istore 8
      // 11c: goto 3b8
      // 11f: invokestatic sakura/util/SystemMediaBridge.fn38 ()Lsakura/util/UtilHelper9;
      // 122: astore 16
      // 124: iload 13
      // 126: aload 4
      // 128: ifnull 1dd
      // 12b: ifeq 1db
      // 12e: goto 135
      // 131: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 134: athrow
      // 135: aload 16
      // 137: invokevirtual sakura/util/UtilHelper9.fn54 ()Z
      // 13a: aload 4
      // 13c: ifnull 1dd
      // 13f: goto 146
      // 142: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 145: athrow
      // 146: ifeq 1db
      // 149: goto 150
      // 14c: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 14f: athrow
      // 150: aload 16
      // 152: invokevirtual sakura/util/UtilHelper9.fn55 ()Ljava/lang/String;
      // 155: astore 5
      // 157: aload 16
      // 159: invokevirtual sakura/util/UtilHelper9.fn63 ()Ljava/lang/String;
      // 15c: invokestatic sakura/core/LyricsHud.fn22 (Ljava/lang/String;)Ljava/lang/String;
      // 15f: astore 17
      // 161: aload 16
      // 163: invokevirtual sakura/util/UtilHelper9.fn59 ()Z
      // 166: aload 4
      // 168: ifnull 1bb
      // 16b: ifeq 1b6
      // 16e: goto 175
      // 171: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 174: athrow
      // 175: bipush 1
      // 176: istore 8
      // 178: aload 16
      // 17a: invokevirtual sakura/util/UtilHelper9.fn65 ()J
      // 17d: lconst_0
      // 17e: lcmp
      // 17f: ifle 1a8
      // 182: aload 17
      // 184: aload 16
      // 186: invokevirtual sakura/util/UtilHelper9.fn64 ()J
      // 189: invokestatic sakura/core/LyricsHud.fn2 (J)Ljava/lang/String;
      // 18c: aload 16
      // 18e: invokevirtual sakura/util/UtilHelper9.fn65 ()J
      // 191: invokestatic sakura/core/LyricsHud.fn2 (J)Ljava/lang/String;
      // 194: ldc " · "
      // 196: dup_x2
      // 197: pop
      // 198: ldc_w " / "
      // 19b: swap
      // 19c: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001" ]
      // 1a1: goto 1aa
      // 1a4: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1a7: athrow
      // 1a8: aload 17
      // 1aa: astore 6
      // 1ac: aload 16
      // 1ae: invokevirtual sakura/util/UtilHelper9.fn56 ()F
      // 1b1: fstore 7
      // 1b3: goto 1d8
      // 1b6: aload 16
      // 1b8: invokevirtual sakura/util/UtilHelper9.fn60 ()Z
      // 1bb: ifeq 1d4
      // 1be: aload 17
      // 1c0: ldc_w " · Paused"
      // 1c3: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 1c8: astore 6
      // 1ca: aload 16
      // 1cc: invokevirtual sakura/util/UtilHelper9.fn56 ()F
      // 1cf: fstore 7
      // 1d1: goto 1d8
      // 1d4: aload 17
      // 1d6: astore 6
      // 1d8: goto 1e5
      // 1db: iload 13
      // 1dd: ifeq 1e5
      // 1e0: invokestatic sakura/util/SystemMediaBridge.fn39 ()Ljava/lang/String;
      // 1e3: astore 6
      // 1e5: aload 5
      // 1e7: aload 4
      // 1e9: ifnull 27b
      // 1ec: ifnonnull 279
      // 1ef: goto 1f6
      // 1f2: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1f5: athrow
      // 1f6: iload 14
      // 1f8: aload 4
      // 1fa: ifnull 225
      // 1fd: goto 204
      // 200: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 203: athrow
      // 204: ifeq 279
      // 207: goto 20e
      // 20a: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 20d: athrow
      // 20e: aload 0
      // 20f: aload 4
      // 211: ifnull 229
      // 214: goto 21b
      // 217: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 21a: athrow
      // 21b: getfield sakura/core/LyricsHud.flag1 Z
      // 21e: goto 225
      // 221: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 224: athrow
      // 225: ifeq 279
      // 228: aload 0
      // 229: getfield sakura/core/LyricsHud.str3 Ljava/lang/String;
      // 22c: aload 4
      // 22e: ifnull 27b
      // 231: ifnull 279
      // 234: goto 23b
      // 237: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 23a: athrow
      // 23b: aload 0
      // 23c: getfield sakura/core/LyricsHud.str3 Ljava/lang/String;
      // 23f: astore 5
      // 241: aload 0
      // 242: getfield sakura/core/LyricsHud.str4 Ljava/lang/String;
      // 245: aload 4
      // 247: ifnull 265
      // 24a: invokevirtual java/lang/String.isEmpty ()Z
      // 24d: ifeq 261
      // 250: goto 257
      // 253: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 256: athrow
      // 257: ldc_w "Jukebox"
      // 25a: goto 26e
      // 25d: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 260: athrow
      // 261: aload 0
      // 262: getfield sakura/core/LyricsHud.str4 Ljava/lang/String;
      // 265: ldc_w "Jukebox · "
      // 268: swap
      // 269: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 26e: astore 6
      // 270: aload 0
      // 271: getfield sakura/core/LyricsHud.floatVal1 F
      // 274: fstore 7
      // 276: bipush 1
      // 277: istore 8
      // 279: aload 5
      // 27b: aload 4
      // 27d: ifnull 2f9
      // 280: ifnonnull 2f7
      // 283: goto 28a
      // 286: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 289: athrow
      // 28a: iload 14
      // 28c: ifeq 2f7
      // 28f: goto 296
      // 292: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 295: athrow
      // 296: getstatic sakura/core/LyricsHud.str1 Ljava/lang/String;
      // 299: aload 4
      // 29b: ifnull 2f9
      // 29e: goto 2a5
      // 2a1: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2a4: athrow
      // 2a5: ifnull 2f7
      // 2a8: goto 2af
      // 2ab: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2ae: athrow
      // 2af: getstatic sakura/core/LyricsHud.str1 Ljava/lang/String;
      // 2b2: aload 4
      // 2b4: ifnull 2f9
      // 2b7: goto 2be
      // 2ba: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2bd: athrow
      // 2be: invokevirtual java/lang/String.isEmpty ()Z
      // 2c1: ifne 2f7
      // 2c4: goto 2cb
      // 2c7: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2ca: athrow
      // 2cb: lload 9
      // 2cd: getstatic sakura/core/LyricsHud.longVal1 J
      // 2d0: lsub
      // 2d1: lload 11
      // 2d3: lcmp
      // 2d4: aload 4
      // 2d6: ifnull 2f5
      // 2d9: goto 2e0
      // 2dc: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2df: athrow
      // 2e0: ifge 2f7
      // 2e3: goto 2ea
      // 2e6: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2e9: athrow
      // 2ea: getstatic sakura/core/LyricsHud.str1 Ljava/lang/String;
      // 2ed: astore 5
      // 2ef: ldc_w "Jukebox"
      // 2f2: astore 6
      // 2f4: bipush 1
      // 2f5: istore 8
      // 2f7: aload 5
      // 2f9: aload 4
      // 2fb: ifnull 358
      // 2fe: ifnonnull 356
      // 301: goto 308
      // 304: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 307: athrow
      // 308: iload 15
      // 30a: ifeq 356
      // 30d: goto 314
      // 310: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 313: athrow
      // 314: aload 0
      // 315: getfield sakura/core/LyricsHud.str5 Ljava/lang/String;
      // 318: aload 4
      // 31a: ifnull 358
      // 31d: goto 324
      // 320: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 323: athrow
      // 324: ifnull 356
      // 327: goto 32e
      // 32a: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 32d: athrow
      // 32e: aload 0
      // 32f: getfield sakura/core/LyricsHud.str5 Ljava/lang/String;
      // 332: aload 4
      // 334: ifnull 358
      // 337: goto 33e
      // 33a: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 33d: athrow
      // 33e: invokevirtual java/lang/String.isEmpty ()Z
      // 341: ifne 356
      // 344: goto 34b
      // 347: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 34a: athrow
      // 34b: aload 0
      // 34c: getfield sakura/core/LyricsHud.str5 Ljava/lang/String;
      // 34f: astore 5
      // 351: ldc_w "File"
      // 354: astore 6
      // 356: aload 5
      // 358: aload 4
      // 35a: ifnull 3ba
      // 35d: ifnonnull 3b8
      // 360: goto 367
      // 363: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 366: athrow
      // 367: iload 14
      // 369: ifeq 3b8
      // 36c: goto 373
      // 36f: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 372: athrow
      // 373: getstatic sakura/core/LyricsHud.str2 Ljava/lang/String;
      // 376: aload 4
      // 378: ifnull 3ba
      // 37b: goto 382
      // 37e: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 381: athrow
      // 382: ifnull 3b8
      // 385: goto 38c
      // 388: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 38b: athrow
      // 38c: lload 9
      // 38e: getstatic sakura/core/LyricsHud.longVal2 J
      // 391: lsub
      // 392: lload 11
      // 394: lcmp
      // 395: aload 4
      // 397: ifnull 3b6
      // 39a: goto 3a1
      // 39d: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3a0: athrow
      // 3a1: ifge 3b8
      // 3a4: goto 3ab
      // 3a7: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3aa: athrow
      // 3ab: getstatic sakura/core/LyricsHud.str2 Ljava/lang/String;
      // 3ae: astore 5
      // 3b0: ldc_w "Game music"
      // 3b3: astore 6
      // 3b5: bipush 1
      // 3b6: istore 8
      // 3b8: aload 5
      // 3ba: ifnull 3c5
      // 3bd: bipush 1
      // 3be: goto 3c6
      // 3c1: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3c4: athrow
      // 3c5: bipush 0
      // 3c6: istore 16
      // 3c8: iload 16
      // 3ca: aload 4
      // 3cc: ifnull 3e7
      // 3cf: ifne 428
      // 3d2: goto 3d9
      // 3d5: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3d8: athrow
      // 3d9: aload 0
      // 3da: getfield sakura/core/LyricsHud.field6 Lsakura/event/EventHelper2;
      // 3dd: invokevirtual sakura/event/EventHelper2.fn705 ()Z
      // 3e0: goto 3e7
      // 3e3: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3e6: athrow
      // 3e7: aload 4
      // 3e9: ifnull 3f7
      // 3ec: ifne 40d
      // 3ef: goto 3f6
      // 3f2: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3f5: athrow
      // 3f6: iload 3
      // 3f7: ifne 40d
      // 3fa: aload 0
      // 3fb: ldc_w 120.0
      // 3fe: putfield sakura/core/LyricsHud.floatVal6 F
      // 401: aload 0
      // 402: ldc_w 20.0
      // 405: putfield sakura/core/LyricsHud.floatVal7 F
      // 408: return
      // 409: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 40c: athrow
      // 40d: ldc_w "Nothing is playing"
      // 410: astore 5
      // 412: aload 6
      // 414: aload 4
      // 416: ifnull 426
      // 419: ifnonnull 428
      // 41c: goto 423
      // 41f: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 422: athrow
      // 423: ldc_w "Play music in a supported app"
      // 426: astore 6
      // 428: ldc_w 172.0
      // 42b: fstore 17
      // 42d: iload 16
      // 42f: aload 4
      // 431: ifnull 44c
      // 434: ifeq 479
      // 437: goto 43e
      // 43a: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 43d: athrow
      // 43e: aload 0
      // 43f: getfield sakura/core/LyricsHud.field5 Lsakura/event/EventHelper2;
      // 442: invokevirtual sakura/event/EventHelper2.fn705 ()Z
      // 445: goto 44c
      // 448: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 44b: athrow
      // 44c: aload 4
      // 44e: ifnull 466
      // 451: ifeq 479
      // 454: goto 45b
      // 457: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 45a: athrow
      // 45b: fload 7
      // 45d: fconst_0
      // 45e: fcmpl
      // 45f: goto 466
      // 462: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 465: athrow
      // 466: aload 4
      // 468: ifnull 476
      // 46b: iflt 479
      // 46e: goto 475
      // 471: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 474: athrow
      // 475: bipush 1
      // 476: goto 47a
      // 479: bipush 0
      // 47a: istore 18
      // 47c: iload 16
      // 47e: aload 4
      // 480: ifnull 49f
      // 483: ifeq 4b2
      // 486: goto 48d
      // 489: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 48c: athrow
      // 48d: aload 5
      // 48f: invokestatic sakura/util/SystemMediaBridge.fn38 ()Lsakura/util/UtilHelper9;
      // 492: invokevirtual sakura/util/UtilHelper9.fn55 ()Ljava/lang/String;
      // 495: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 498: goto 49f
      // 49b: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 49e: athrow
      // 49f: aload 4
      // 4a1: ifnull 4af
      // 4a4: ifeq 4b2
      // 4a7: goto 4ae
      // 4aa: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 4ad: athrow
      // 4ae: bipush 1
      // 4af: goto 4b3
      // 4b2: bipush 0
      // 4b3: istore 19
      // 4b5: iload 19
      // 4b7: aload 4
      // 4b9: ifnull 4d4
      // 4bc: ifeq 504
      // 4bf: goto 4c6
      // 4c2: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 4c5: athrow
      // 4c6: aload 0
      // 4c7: getfield sakura/core/LyricsHud.field3 Lsakura/event/EventHelper2;
      // 4ca: invokevirtual sakura/event/EventHelper2.fn705 ()Z
      // 4cd: goto 4d4
      // 4d0: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 4d3: athrow
      // 4d4: aload 4
      // 4d6: ifnull 4f1
      // 4d9: ifeq 504
      // 4dc: goto 4e3
      // 4df: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 4e2: athrow
      // 4e3: aload 0
      // 4e4: getfield sakura/core/LyricsHud.field2 Lsakura/util/LyricsLookupService;
      // 4e7: invokevirtual sakura/util/LyricsLookupService.fn35 ()Z
      // 4ea: goto 4f1
      // 4ed: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 4f0: athrow
      // 4f1: aload 4
      // 4f3: ifnull 501
      // 4f6: ifeq 504
      // 4f9: goto 500
      // 4fc: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 4ff: athrow
      // 500: bipush 1
      // 501: goto 505
      // 504: bipush 0
      // 505: istore 20
      // 507: iload 20
      // 509: aload 4
      // 50b: ifnull 51a
      // 50e: ifeq 51d
      // 511: goto 518
      // 514: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 517: athrow
      // 518: bipush 19
      // 51a: goto 51e
      // 51d: bipush 0
      // 51e: bipush 44
      // 520: iadd
      // 521: iload 18
      // 523: aload 4
      // 525: ifnull 534
      // 528: ifeq 537
      // 52b: goto 532
      // 52e: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 531: athrow
      // 532: bipush 8
      // 534: goto 538
      // 537: bipush 4
      // 538: iadd
      // 539: i2f
      // 53a: fstore 21
      // 53c: aload 1
      // 53d: fconst_0
      // 53e: fconst_0
      // 53f: fload 17
      // 541: fload 21
      // 543: invokestatic sakura/core/LyricsHud.fn1 (Lnet/minecraft/class_332;FFFF)V
      // 546: aload 1
      // 547: getstatic sakura/net/SubCategory.field21 Lsakura/net/SubCategory;
      // 54a: ldc_w "Now Playing"
      // 54d: fconst_0
      // 54e: fconst_0
      // 54f: fload 17
      // 551: invokestatic sakura/core/LyricsHud.fn1 (Lnet/minecraft/class_332;Lsakura/net/SubCategory;Ljava/lang/String;FFF)F
      // 554: pop
      // 555: aload 0
      // 556: getfield sakura/core/LyricsHud.field4 Lsakura/event/EventHelper2;
      // 559: invokevirtual sakura/event/EventHelper2.fn705 ()Z
      // 55c: aload 4
      // 55e: ifnull 583
      // 561: ifeq 581
      // 564: goto 56b
      // 567: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 56a: athrow
      // 56b: aload 1
      // 56c: fload 17
      // 56e: ldc_w 34.0
      // 571: fsub
      // 572: ldc_w 10.5
      // 575: iload 8
      // 577: invokestatic sakura/core/LyricsHud.fn1 (Lnet/minecraft/class_332;FFZ)V
      // 57a: goto 581
      // 57d: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 580: athrow
      // 581: iload 19
      // 583: aload 4
      // 585: ifnull 5a6
      // 588: ifeq 5b3
      // 58b: goto 592
      // 58e: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 591: athrow
      // 592: aload 1
      // 593: ldc_w 6.0
      // 596: ldc_w 21.0
      // 599: ldc_w 20.0
      // 59c: invokestatic sakura/util/MediaArtworkLoader.fn1 (Lnet/minecraft/class_332;FFF)Z
      // 59f: goto 5a6
      // 5a2: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 5a5: athrow
      // 5a6: ifeq 5b3
      // 5a9: ldc_w 25.0
      // 5ac: goto 5b4
      // 5af: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 5b2: athrow
      // 5b3: fconst_0
      // 5b4: fstore 22
      // 5b6: iload 20
      // 5b8: ifeq 5da
      // 5bb: aload 0
      // 5bc: getfield sakura/core/LyricsHud.field2 Lsakura/util/LyricsLookupService;
      // 5bf: aload 1
      // 5c0: fconst_0
      // 5c1: ldc_w 42.0
      // 5c4: fload 17
      // 5c6: ldc_w 17.0
      // 5c9: fconst_0
      // 5ca: invokestatic sakura/screen/GuiBlurController.fn44 (F)I
      // 5cd: bipush 0
      // 5ce: bipush 1
      // 5cf: bipush 1
      // 5d0: invokevirtual sakura/util/LyricsLookupService.fn1 (Lnet/minecraft/class_332;FFFFIIZZ)V
      // 5d3: goto 5da
      // 5d6: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 5d9: athrow
      // 5da: aload 1
      // 5db: aload 5
      // 5dd: fload 17
      // 5df: ldc_w 12.0
      // 5e2: fsub
      // 5e3: fload 22
      // 5e5: fsub
      // 5e6: ldc_w 7.5
      // 5e9: bipush 1
      // 5ea: invokestatic sakura/config/ConfigHelper1.fn1 (Ljava/lang/String;FFZ)Ljava/lang/String;
      // 5ed: ldc_w 6.0
      // 5f0: fload 22
      // 5f2: fadd
      // 5f3: ldc_w 23.0
      // 5f6: ldc_w 7.5
      // 5f9: iload 16
      // 5fb: aload 4
      // 5fd: ifnull 60b
      // 600: ifeq 60e
      // 603: goto 60a
      // 606: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 609: athrow
      // 60a: bipush -1
      // 60b: goto 611
      // 60e: ldc_w -5855570
      // 611: bipush 1
      // 612: invokestatic sakura/config/ConfigHelper1.fn1 (Lnet/minecraft/class_332;Ljava/lang/String;FFFIZ)F
      // 615: pop
      // 616: aload 1
      // 617: aload 6
      // 619: fload 17
      // 61b: ldc_w 12.0
      // 61e: fsub
      // 61f: fload 22
      // 621: fsub
      // 622: ldc_w 6.0
      // 625: bipush 0
      // 626: invokestatic sakura/config/ConfigHelper1.fn1 (Ljava/lang/String;FFZ)Ljava/lang/String;
      // 629: ldc_w 6.0
      // 62c: fload 22
      // 62e: fadd
      // 62f: ldc_w 33.0
      // 632: ldc_w 6.0
      // 635: iload 16
      // 637: aload 4
      // 639: ifnull 651
      // 63c: ifeq 654
      // 63f: goto 646
      // 642: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 645: athrow
      // 646: fconst_0
      // 647: invokestatic sakura/screen/GuiBlurController.fn44 (F)I
      // 64a: goto 651
      // 64d: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 650: athrow
      // 651: goto 657
      // 654: ldc_w -9803150
      // 657: bipush 0
      // 658: invokestatic sakura/config/ConfigHelper1.fn1 (Lnet/minecraft/class_332;Ljava/lang/String;FFFIZ)F
      // 65b: pop
      // 65c: aload 4
      // 65e: ifnull 6b7
      // 661: iload 18
      // 663: ifeq 6ab
      // 666: goto 66d
      // 669: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 66c: athrow
      // 66d: fload 17
      // 66f: ldc_w 12.0
      // 672: fsub
      // 673: fstore 23
      // 675: aload 1
      // 676: ldc_w 6.0
      // 679: fload 21
      // 67b: ldc_w 6.0
      // 67e: fsub
      // 67f: fload 23
      // 681: fconst_2
      // 682: fconst_1
      // 683: ldc_w 822083583
      // 686: invokestatic sakura/config/ConfigHelper1.fn1 (Lnet/minecraft/class_332;FFFFFI)V
      // 689: aload 1
      // 68a: ldc_w 6.0
      // 68d: fload 21
      // 68f: ldc_w 6.0
      // 692: fsub
      // 693: fconst_2
      // 694: fload 23
      // 696: fload 7
      // 698: fmul
      // 699: invokestatic java/lang/Math.max (FF)F
      // 69c: fconst_2
      // 69d: fconst_1
      // 69e: fconst_0
      // 69f: invokestatic sakura/screen/GuiBlurController.fn44 (F)I
      // 6a2: ldc_w 0.5
      // 6a5: invokestatic sakura/screen/GuiBlurController.fn44 (F)I
      // 6a8: invokestatic sakura/config/ConfigHelper1.fn1 (Lnet/minecraft/class_332;FFFFFII)V
      // 6ab: aload 0
      // 6ac: fload 17
      // 6ae: putfield sakura/core/LyricsHud.floatVal6 F
      // 6b1: aload 0
      // 6b2: fload 21
      // 6b4: putfield sakura/core/LyricsHud.floatVal7 F
      // 6b7: return
   }

   private static void fn1(class_332 param0, float param1, float param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/core/Category.fn120 ()[Lsakura/module/Module;
      // 03: invokestatic sakura/util/UtilHelper1.fn19 ()D
      // 06: dstore 5
      // 08: fconst_0
      // 09: invokestatic sakura/screen/GuiBlurController.fn44 (F)I
      // 0c: istore 7
      // 0e: astore 4
      // 10: bipush 0
      // 11: istore 8
      // 13: iload 8
      // 15: bipush 4
      // 16: if_icmpge 8e
      // 19: iload 3
      // 1a: ifne 25
      // 1d: fconst_2
      // 1e: goto 42
      // 21: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 24: athrow
      // 25: ldc_w 2.5
      // 28: ldc_w 5.5
      // 2b: dload 5
      // 2d: ldc2_w 4.2
      // 30: dmul
      // 31: iload 8
      // 33: i2d
      // 34: ldc2_w 1.1
      // 37: dmul
      // 38: dadd
      // 39: invokestatic java/lang/Math.sin (D)D
      // 3c: invokestatic java/lang/Math.abs (D)D
      // 3f: d2f
      // 40: fmul
      // 41: fadd
      // 42: fstore 9
      // 44: iload 3
      // 45: aload 4
      // 47: ifnull 63
      // 4a: ifeq 66
      // 4d: goto 54
      // 50: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 53: athrow
      // 54: iload 7
      // 56: sipush 224
      // 59: invokestatic sakura/util/UtilHelper3_2.fn3 (II)I
      // 5c: goto 63
      // 5f: invokestatic sakura/core/LyricsHud.fn7 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 62: athrow
      // 63: goto 69
      // 66: ldc_w -11184802
      // 69: istore 10
      // 6b: aload 0
      // 6c: fload 1
      // 6d: iload 8
      // 6f: i2f
      // 70: ldc_w 4.0
      // 73: fmul
      // 74: fadd
      // 75: fload 2
      // 76: fload 9
      // 78: fconst_2
      // 79: fdiv
      // 7a: fsub
      // 7b: ldc_w 2.2
      // 7e: fload 9
      // 80: fconst_1
      // 81: iload 10
      // 83: invokestatic sakura/config/ConfigHelper1.fn1 (Lnet/minecraft/class_332;FFFFFI)V
      // 86: iinc 8 1
      // 89: aload 4
      // 8b: ifnonnull 13
      // 8e: return
   }

   private static Exception fn7(Exception var0) {
      return var0;
   }
}
