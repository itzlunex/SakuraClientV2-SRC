package sakura.hud;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.AclEntry;
import java.nio.file.attribute.AclEntryPermission;
import java.nio.file.attribute.AclEntryType;
import java.nio.file.attribute.AclFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.PosixFileAttributeView;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

public final class SafeFileStore {
   public final Path field1;
   private static final Set<PosixFilePermission> set1 = PosixFilePermissions.fromString("rwx------");
   private static final Set<PosixFilePermission> set2 = PosixFilePermissions.fromString("rw-------");
   private static int intVal1;
   private static final long longVal1;

   public SafeFileStore(Path var1) {
      this.field1 = var1.toAbsolutePath().normalize();
   }

   public Path fn12() {
      return this.field1;
   }

   public Path fn6(Path var1) throws IOException {
      Path var2 = var1.toAbsolutePath().normalize();
      if (var2.startsWith(this.field1) && !var2.equals(this.field1)) {
         return var2;
      } else {
         throw new IOException("Configuration path is outside its root");
      }
   }

   public synchronized void fn7(Path var1) throws IOException {
      Path var2 = var1.toAbsolutePath().normalize();
      if (!var2.startsWith(this.field1)) {
         throw new IOException("Directory is outside its root");
      } else {
         Path var3 = this.field1.getParent();
         if (var3 != null && Files.isDirectory(var3)) {
            Path var4 = this.field1;

            while (true) {
               if (Files.exists(var4, LinkOption.NOFOLLOW_LINKS)) {
                  BasicFileAttributes var5 = Files.readAttributes(var4, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
                  if (!var5.isDirectory() || var5.isSymbolicLink()) {
                     throw new IOException("Configuration directory links are not supported");
                  }
               } else {
                  try {
                     Files.createDirectory(var4, PosixFilePermissions.asFileAttribute(set1));
                  } catch (UnsupportedOperationException var7) {
                     Files.createDirectory(var4);
                  } catch (FileAlreadyExistsException var8) {
                     if (Files.isSymbolicLink(var4) || !Files.isDirectory(var4, LinkOption.NOFOLLOW_LINKS)) {
                        throw var8;
                     }
                  }
               }

               if (!var4.equals(this.field1)) {
                  fn1(var4, set1);
               }

               if (var4.equals(var2)) {
                  return;
               }

               Path var9 = this.field1.relativize(var2);
               int var6 = this.field1.relativize(var4).toString().isEmpty() ? 0 : this.field1.relativize(var4).getNameCount();
               var4 = var4.resolve(var9.getName(var6));
            }
         } else {
            throw new IOException("Missing configuration parent");
         }
      }
   }

   private static void fn1(Path var0, Set<PosixFilePermission> var1) throws IOException {
      try {
         Files.getFileAttributeView(var0, PosixFileAttributeView.class, LinkOption.NOFOLLOW_LINKS).setPermissions(var1);
      } catch (NullPointerException | UnsupportedOperationException var5) {
         AclFileAttributeView var3 = Files.getFileAttributeView(var0, AclFileAttributeView.class, LinkOption.NOFOLLOW_LINKS);
         if (var3 != null) {
            AclEntry var4 = AclEntry.newBuilder()
               .setType(AclEntryType.ALLOW)
               .setPrincipal(var3.getOwner())
               .setPermissions(EnumSet.allOf(AclEntryPermission.class))
               .build();
            var3.setAcl(List.of(var4));
         }
      }
   }

   public void fn8(Path var1) throws IOException {
      Path var2 = this.field1;
      if (!Files.isSymbolicLink(var2) && Files.isDirectory(var2, LinkOption.NOFOLLOW_LINKS)) {
         Path var3 = this.field1.relativize(var1);
         if (!var3.toString().isEmpty()) {
            for (Path var5 : var3) {
               var2 = var2.resolve(var5);
               if (Files.isSymbolicLink(var2) || !Files.isDirectory(var2, LinkOption.NOFOLLOW_LINKS)) {
                  throw new IOException("Configuration directory links are not supported");
               }
            }
         }
      } else {
         throw new IOException("Invalid configuration root");
      }
   }

   public byte[] fn1(Path var1, int var2) throws IOException {
      Path var3 = this.fn6(var1);

      byte[] var9;
      try (HudHelper1 var4 = new HudHelper1(this, var3, false)) {
         var4.fn1(var3.getFileName(), false);

         try (SeekableByteChannel var5 = var4.fn1(var3.getFileName(), Set.of(StandardOpenOption.READ, LinkOption.NOFOLLOW_LINKS))) {
            if (var5.size() > var2) {
               throw new IOException("Configuration exceeds its size limit");
            }

            ByteArrayOutputStream var6 = new ByteArrayOutputStream();
            ByteBuffer var7 = ByteBuffer.allocate(Math.min((int)longVal1, var2 + 1));

            int var8;
            while ((var8 = var5.read(var7)) != -1) {
               if (var6.size() + var8 > var2) {
                  throw new IOException("Configuration exceeds its size limit");
               }

               var6.write(var7.array(), 0, var8);
               var7.clear();
            }

            var9 = var6.toByteArray();
         }
      }

      return var9;
   }

   public void fn1(Path param1, byte[] param2, int param3) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/hud/SafeFileStore.fn13 ()I
      // 003: istore 4
      // 005: aload 2
      // 006: arraylength
      // 007: iload 3
      // 008: if_icmple 01a
      // 00b: new java/io/IOException
      // 00e: dup
      // 00f: ldc_w "Configuration exceeds its size limit"
      // 012: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 015: athrow
      // 016: invokestatic sakura/hud/SafeFileStore.fn3 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 019: athrow
      // 01a: aload 0
      // 01b: aload 1
      // 01c: invokevirtual sakura/hud/SafeFileStore.fn6 (Ljava/nio/file/Path;)Ljava/nio/file/Path;
      // 01f: astore 5
      // 021: new sakura/hud/HudHelper1
      // 024: dup
      // 025: aload 0
      // 026: aload 5
      // 028: bipush 1
      // 029: invokespecial sakura/hud/HudHelper1.<init> (Lsakura/hud/SafeFileStore;Ljava/nio/file/Path;Z)V
      // 02c: astore 6
      // 02e: aload 6
      // 030: aload 5
      // 032: invokeinterface java/nio/file/Path.getFileName ()Ljava/nio/file/Path; 1
      // 037: bipush 1
      // 038: invokevirtual sakura/hud/HudHelper1.fn1 (Ljava/nio/file/Path;Z)V
      // 03b: invokestatic java/util/UUID.randomUUID ()Ljava/util/UUID;
      // 03e: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 041: ldc_w ".sakura-"
      // 044: swap
      // 045: ldc_w ".tmp"
      // 048: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 04d: bipush 0
      // 04e: anewarray 134
      // 051: invokestatic java/nio/file/Path.of (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
      // 054: astore 7
      // 056: bipush 0
      // 057: istore 8
      // 059: getstatic java/nio/file/StandardOpenOption.WRITE Ljava/nio/file/StandardOpenOption;
      // 05c: getstatic java/nio/file/StandardOpenOption.CREATE_NEW Ljava/nio/file/StandardOpenOption;
      // 05f: getstatic java/nio/file/LinkOption.NOFOLLOW_LINKS Ljava/nio/file/LinkOption;
      // 062: invokestatic java/util/Set.of (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Set;
      // 065: astore 9
      // 067: aload 6
      // 069: getfield sakura/hud/HudHelper1.field1 Ljava/nio/file/Path;
      // 06c: invokestatic java/nio/file/Files.getFileStore (Ljava/nio/file/Path;)Ljava/nio/file/FileStore;
      // 06f: ldc_w "posix"
      // 072: invokevirtual java/nio/file/FileStore.supportsFileAttributeView (Ljava/lang/String;)Z
      // 075: iload 4
      // 077: ifeq 099
      // 07a: ifeq 098
      // 07d: goto 084
      // 080: invokestatic sakura/hud/SafeFileStore.fn3 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 083: athrow
      // 084: bipush 1
      // 085: anewarray 107
      // 088: dup
      // 089: bipush 0
      // 08a: getstatic sakura/hud/SafeFileStore.set2 Ljava/util/Set;
      // 08d: invokestatic java/nio/file/attribute/PosixFilePermissions.asFileAttribute (Ljava/util/Set;)Ljava/nio/file/attribute/FileAttribute;
      // 090: aastore
      // 091: goto 09c
      // 094: invokestatic sakura/hud/SafeFileStore.fn3 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 097: athrow
      // 098: bipush 0
      // 099: anewarray 107
      // 09c: astore 10
      // 09e: aload 6
      // 0a0: aload 7
      // 0a2: aload 9
      // 0a4: aload 10
      // 0a6: invokevirtual sakura/hud/HudHelper1.fn1 (Ljava/nio/file/Path;Ljava/util/Set;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/channels/SeekableByteChannel;
      // 0a9: astore 11
      // 0ab: bipush 1
      // 0ac: istore 8
      // 0ae: aload 2
      // 0af: invokestatic java/nio/ByteBuffer.wrap ([B)Ljava/nio/ByteBuffer;
      // 0b2: astore 12
      // 0b4: aload 12
      // 0b6: invokevirtual java/nio/ByteBuffer.hasRemaining ()Z
      // 0b9: ifeq 0dd
      // 0bc: aload 11
      // 0be: aload 12
      // 0c0: invokeinterface java/nio/channels/SeekableByteChannel.write (Ljava/nio/ByteBuffer;)I 2
      // 0c5: pop
      // 0c6: iload 4
      // 0c8: ifeq 0fe
      // 0cb: iload 4
      // 0cd: ifne 0b4
      // 0d0: goto 0d7
      // 0d3: invokestatic sakura/hud/SafeFileStore.fn3 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d6: athrow
      // 0d7: bipush 1
      // 0d8: newarray 10
      // 0da: invokestatic sakura/module/Module.fn2 ([I)V
      // 0dd: aload 11
      // 0df: iload 4
      // 0e1: ifeq 100
      // 0e4: instanceof java/nio/channels/FileChannel
      // 0e7: ifeq 0fe
      // 0ea: goto 0f1
      // 0ed: invokestatic sakura/hud/SafeFileStore.fn3 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f0: athrow
      // 0f1: aload 11
      // 0f3: checkcast java/nio/channels/FileChannel
      // 0f6: astore 13
      // 0f8: aload 13
      // 0fa: bipush 1
      // 0fb: invokevirtual java/nio/channels/FileChannel.force (Z)V
      // 0fe: aload 11
      // 100: iload 4
      // 102: ifeq 111
      // 105: ifnull 142
      // 108: goto 10f
      // 10b: invokestatic sakura/hud/SafeFileStore.fn3 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 10e: athrow
      // 10f: aload 11
      // 111: invokeinterface java/nio/channels/SeekableByteChannel.close ()V 1
      // 116: goto 142
      // 119: astore 12
      // 11b: aload 11
      // 11d: iload 4
      // 11f: ifeq 12e
      // 122: ifnull 13f
      // 125: goto 12c
      // 128: invokestatic sakura/hud/SafeFileStore.fn3 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 12b: athrow
      // 12c: aload 11
      // 12e: invokeinterface java/nio/channels/SeekableByteChannel.close ()V 1
      // 133: goto 13f
      // 136: astore 13
      // 138: aload 12
      // 13a: aload 13
      // 13c: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 13f: aload 12
      // 141: athrow
      // 142: aload 6
      // 144: aload 5
      // 146: invokeinterface java/nio/file/Path.getFileName ()Ljava/nio/file/Path; 1
      // 14b: bipush 1
      // 14c: invokevirtual sakura/hud/HudHelper1.fn1 (Ljava/nio/file/Path;Z)V
      // 14f: aload 6
      // 151: aload 7
      // 153: aload 6
      // 155: aload 5
      // 157: invokeinterface java/nio/file/Path.getFileName ()Ljava/nio/file/Path; 1
      // 15c: invokevirtual sakura/hud/HudHelper1.fn1 (Ljava/nio/file/Path;Lsakura/hud/HudHelper1;Ljava/nio/file/Path;)V
      // 15f: bipush 0
      // 160: istore 8
      // 162: aload 5
      // 164: getstatic sakura/hud/SafeFileStore.set2 Ljava/util/Set;
      // 167: invokestatic sakura/hud/SafeFileStore.fn1 (Ljava/nio/file/Path;Ljava/util/Set;)V
      // 16a: iload 4
      // 16c: ifeq 19f
      // 16f: iload 8
      // 171: ifeq 19a
      // 174: aload 6
      // 176: aload 7
      // 178: invokevirtual sakura/hud/HudHelper1.fn4 (Ljava/nio/file/Path;)V
      // 17b: goto 19a
      // 17e: invokestatic sakura/hud/SafeFileStore.fn3 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 181: athrow
      // 182: astore 14
      // 184: iload 8
      // 186: ifeq 197
      // 189: aload 6
      // 18b: aload 7
      // 18d: invokevirtual sakura/hud/HudHelper1.fn4 (Ljava/nio/file/Path;)V
      // 190: goto 197
      // 193: invokestatic sakura/hud/SafeFileStore.fn3 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 196: athrow
      // 197: aload 14
      // 199: athrow
      // 19a: aload 6
      // 19c: invokevirtual sakura/hud/HudHelper1.close ()V
      // 19f: goto 1b8
      // 1a2: astore 7
      // 1a4: aload 6
      // 1a6: invokevirtual sakura/hud/HudHelper1.close ()V
      // 1a9: goto 1b5
      // 1ac: astore 8
      // 1ae: aload 7
      // 1b0: aload 8
      // 1b2: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 1b5: aload 7
      // 1b7: athrow
      // 1b8: return
   }

   public void fn9(Path var1) throws IOException {
      Path var2 = this.fn6(var1);

      try (HudHelper1 var3 = new HudHelper1(this, var2, false)) {
         var3.fn1(var2.getFileName(), false);
         var3.fn4(var2.getFileName());
      }
   }

   public void fn1(Path var1, Path var2) throws IOException {
      Path var3 = this.fn6(var1);
      Path var4 = this.fn6(var2);

      try (
         HudHelper1 var5 = new HudHelper1(this, var3, false);
         HudHelper1 var6 = new HudHelper1(this, var4, true);
      ) {
         var5.fn1(var3.getFileName(), false);

         try {
            var6.fn3(var4.getFileName());
            throw new FileAlreadyExistsException(var4.toString());
         } catch (NoSuchFileException var11) {
            var5.fn1(var3.getFileName(), var6, var4.getFileName());
         }
      }
   }

   public boolean fn10(Path var1) throws IOException {
      Path var2 = this.fn6(var1);

      try {
         boolean var4;
         try (HudHelper1 var3 = new HudHelper1(this, var2, false)) {
            var3.fn1(var2.getFileName(), false);
            var4 = true;
         }

         return var4;
      } catch (NoSuchFileException var8) {
         return false;
      }
   }

   public List<String> fn1(Path param1, String param2) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic sakura/hud/SafeFileStore.fn13 ()I
      // 003: aload 0
      // 004: aload 1
      // 005: invokevirtual sakura/hud/SafeFileStore.fn7 (Ljava/nio/file/Path;)V
      // 008: new java/util/ArrayList
      // 00b: dup
      // 00c: invokespecial java/util/ArrayList.<init> ()V
      // 00f: astore 4
      // 011: new sakura/hud/HudHelper1
      // 014: dup
      // 015: aload 0
      // 016: aload 1
      // 017: ldc_w ".listing"
      // 01a: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 01f: bipush 0
      // 020: invokespecial sakura/hud/HudHelper1.<init> (Lsakura/hud/SafeFileStore;Ljava/nio/file/Path;Z)V
      // 023: astore 5
      // 025: istore 3
      // 026: aload 5
      // 028: getfield sakura/hud/HudHelper1.field2 Ljava/nio/file/SecureDirectoryStream;
      // 02b: astore 6
      // 02d: aconst_null
      // 02e: astore 7
      // 030: aload 6
      // 032: iload 3
      // 033: ifeq 050
      // 036: ifnonnull 056
      // 039: goto 040
      // 03c: invokestatic sakura/hud/SafeFileStore.fn3 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03f: athrow
      // 040: aload 0
      // 041: aload 1
      // 042: invokevirtual sakura/hud/SafeFileStore.fn8 (Ljava/nio/file/Path;)V
      // 045: aload 1
      // 046: invokestatic java/nio/file/Files.newDirectoryStream (Ljava/nio/file/Path;)Ljava/nio/file/DirectoryStream;
      // 049: goto 050
      // 04c: invokestatic sakura/hud/SafeFileStore.fn3 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04f: athrow
      // 050: astore 7
      // 052: aload 7
      // 054: astore 6
      // 056: aload 6
      // 058: invokeinterface java/nio/file/DirectoryStream.iterator ()Ljava/util/Iterator; 1
      // 05d: astore 8
      // 05f: aload 8
      // 061: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 066: ifeq 0c2
      // 069: aload 8
      // 06b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 070: checkcast java/nio/file/Path
      // 073: astore 9
      // 075: aload 9
      // 077: invokeinterface java/nio/file/Path.getFileName ()Ljava/nio/file/Path; 1
      // 07c: astore 10
      // 07e: iload 3
      // 07f: ifeq 0fd
      // 082: aload 10
      // 084: invokeinterface java/nio/file/Path.toString ()Ljava/lang/String; 1
      // 089: aload 2
      // 08a: invokevirtual java/lang/String.matches (Ljava/lang/String;)Z
      // 08d: iload 3
      // 08e: ifeq 0b8
      // 091: goto 098
      // 094: invokestatic sakura/hud/SafeFileStore.fn3 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 097: athrow
      // 098: ifeq 0be
      // 09b: goto 0a2
      // 09e: invokestatic sakura/hud/SafeFileStore.fn3 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a1: athrow
      // 0a2: aload 5
      // 0a4: aload 10
      // 0a6: bipush 0
      // 0a7: invokevirtual sakura/hud/HudHelper1.fn1 (Ljava/nio/file/Path;Z)V
      // 0aa: aload 4
      // 0ac: aload 10
      // 0ae: invokeinterface java/nio/file/Path.toString ()Ljava/lang/String; 1
      // 0b3: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0b8: pop
      // 0b9: goto 0be
      // 0bc: astore 11
      // 0be: iload 3
      // 0bf: ifne 05f
      // 0c2: aload 7
      // 0c4: iload 3
      // 0c5: ifeq 0d4
      // 0c8: ifnull 0f8
      // 0cb: goto 0d2
      // 0ce: invokestatic sakura/hud/SafeFileStore.fn3 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d1: athrow
      // 0d2: aload 7
      // 0d4: invokeinterface java/nio/file/DirectoryStream.close ()V 1
      // 0d9: goto 0f8
      // 0dc: astore 12
      // 0de: aload 7
      // 0e0: iload 3
      // 0e1: ifeq 0f0
      // 0e4: ifnull 0f5
      // 0e7: goto 0ee
      // 0ea: invokestatic sakura/hud/SafeFileStore.fn3 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ed: athrow
      // 0ee: aload 7
      // 0f0: invokeinterface java/nio/file/DirectoryStream.close ()V 1
      // 0f5: aload 12
      // 0f7: athrow
      // 0f8: aload 5
      // 0fa: invokevirtual sakura/hud/HudHelper1.close ()V
      // 0fd: goto 116
      // 100: astore 6
      // 102: aload 5
      // 104: invokevirtual sakura/hud/HudHelper1.close ()V
      // 107: goto 113
      // 10a: astore 7
      // 10c: aload 6
      // 10e: aload 7
      // 110: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 113: aload 6
      // 115: athrow
      // 116: aload 4
      // 118: invokestatic sakura/module/Module.fn277 ()[I
      // 11b: ifnonnull 12c
      // 11e: iinc 3 1
      // 121: iload 3
      // 122: invokestatic sakura/hud/SafeFileStore.fn2 (I)V
      // 125: goto 12c
      // 128: invokestatic sakura/hud/SafeFileStore.fn3 (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 12b: athrow
      // 12c: areturn
      return null;
   }

   static {
      long var0 = 7051626964542899889L;
      long var10002 = -222912277456263503L ^ var0;
      byte var10001 = -1;
      longVal1 = var10002;
   }

   public static void fn2(int var0) {
      intVal1 = var0;
   }

   public static int fn13() {
      return intVal1;
   }

   public static int fn14() {
      int var0 = fn13();
      return var0 == 0 ? 97 : 0;
   }

   private static Throwable fn3(Throwable var0) {
      return var0;
   }
}
