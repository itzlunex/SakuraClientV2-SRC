package sakura.hud;

import java.io.IOException;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.SecureDirectoryStream;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public final class HudHelper1 implements AutoCloseable {
   public final Path field1;
   public final List<DirectoryStream<Path>> list1;
   public SecureDirectoryStream<Path> field2;
   public final SafeFileStore field3;
   private static String str1;

   public HudHelper1(SafeFileStore var1, Path var2, boolean var3) throws IOException {
      this.field3 = var1;
      this.list1 = new ArrayList<>();
      this.field1 = var1.fn6(var2).getParent();
      if (var3) {
         var1.fn7(this.field1);
      } else {
         try {
            if (!Files.isDirectory(this.field1, LinkOption.NOFOLLOW_LINKS)) {
               throw new NoSuchFileException(this.field1.toString());
            }
         } catch (IOException var12) {
            throw fn4(var12);
         }

         var1.fn8(this.field1);
      }

      try {
         DirectoryStream var4 = Files.newDirectoryStream(var1.field1.getParent());
         this.list1.add(var4);
         if (var4 instanceof SecureDirectoryStream var5) {
            this.field2 = var5.newDirectoryStream(var1.field1.getFileName(), LinkOption.NOFOLLOW_LINKS);
            this.list1.add(this.field2);
            Path var6 = var1.field1.relativize(this.field1);
            if (!var6.toString().isEmpty()) {
               for (Path var8 : var6) {
                  SecureDirectoryStream var9 = this.field2.newDirectoryStream(var8, LinkOption.NOFOLLOW_LINKS);
                  this.list1.add(var9);
                  this.field2 = var9;
               }
            }
         } else {
            var1.fn8(this.field1);
         }
      } catch (RuntimeException | IOException var11) {
         try {
            this.close();
         } catch (IOException var10) {
            var11.addSuppressed(var10);
         }

         throw var11;
      }
   }

   @Override
   public void close() throws IOException {
      IOException var1 = null;
      int var2 = this.list1.size() - 1;

      while (true) {
         label30: {
            IOException var3;
            try {
               if (var2 < 0) {
                  break;
               }

               try {
                  this.list1.get(var2).close();
                  break label30;
               } catch (IOException var5) {
                  var3 = var5;
               }
            } catch (RuntimeException var6) {
               throw fn4(var6);
            }

            var1 = var3;
         }

         var2--;
      }

      try {
         if (var1 != null) {
            throw var1;
         }
      } catch (IOException var4) {
         throw fn4(var4);
      }
   }

   public BasicFileAttributes fn3(Path var1) throws IOException {
      try {
         if (this.field2 == null) {
            return Files.readAttributes(this.field1.resolve(var1), BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
         }
      } catch (IOException var2) {
         throw fn4(var2);
      }

      return this.field2.getFileAttributeView(var1, BasicFileAttributeView.class, LinkOption.NOFOLLOW_LINKS).readAttributes();
   }

   public void fn1(Path param1, boolean param2) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: aload 1
      // 02: invokevirtual sakura/hud/HudHelper1.fn3 (Ljava/nio/file/Path;)Ljava/nio/file/attribute/BasicFileAttributes;
      // 05: astore 3
      // 06: aload 3
      // 07: invokeinterface java/nio/file/attribute/BasicFileAttributes.isRegularFile ()Z 1
      // 0c: ifeq 1f
      // 0f: aload 3
      // 10: invokeinterface java/nio/file/attribute/BasicFileAttributes.isSymbolicLink ()Z 1
      // 15: ifeq 2e
      // 18: goto 1f
      // 1b: invokestatic sakura/hud/HudHelper1.fn4 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1e: athrow
      // 1f: new java/io/IOException
      // 22: dup
      // 23: getstatic sakura/hud/HudHelper1.str1 Ljava/lang/String;
      // 26: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 29: athrow
      // 2a: invokestatic sakura/hud/HudHelper1.fn4 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2d: athrow
      // 2e: goto 3c
      // 31: astore 3
      // 32: iload 2
      // 33: ifne 3c
      // 36: aload 3
      // 37: athrow
      // 38: invokestatic sakura/hud/HudHelper1.fn4 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3b: athrow
      // 3c: return
   }

   public SeekableByteChannel fn1(Path var1, Set<? extends OpenOption> var2, FileAttribute<?>... var3) throws IOException {
      try {
         if (this.field2 == null) {
            return Files.newByteChannel(this.field1.resolve(var1), var2, var3);
         }
      } catch (IOException var4) {
         throw fn4(var4);
      }

      return this.field2.newByteChannel(var1, var2, var3);
   }

   public void fn4(Path param1) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/hud/SafeFileStore.fn13 ()I
      // 03: istore 2
      // 04: aload 0
      // 05: getfield sakura/hud/HudHelper1.field2 Ljava/nio/file/SecureDirectoryStream;
      // 08: iload 2
      // 09: ifeq 44
      // 0c: ifnonnull 39
      // 0f: goto 16
      // 12: invokestatic sakura/hud/HudHelper1.fn4 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 15: athrow
      // 16: aload 0
      // 17: getfield sakura/hud/HudHelper1.field3 Lsakura/hud/SafeFileStore;
      // 1a: aload 0
      // 1b: getfield sakura/hud/HudHelper1.field1 Ljava/nio/file/Path;
      // 1e: invokevirtual sakura/hud/SafeFileStore.fn8 (Ljava/nio/file/Path;)V
      // 21: aload 0
      // 22: getfield sakura/hud/HudHelper1.field1 Ljava/nio/file/Path;
      // 25: aload 1
      // 26: invokeinterface java/nio/file/Path.resolve (Ljava/nio/file/Path;)Ljava/nio/file/Path; 2
      // 2b: invokestatic java/nio/file/Files.delete (Ljava/nio/file/Path;)V
      // 2e: iload 2
      // 2f: ifne 4a
      // 32: goto 39
      // 35: invokestatic sakura/hud/HudHelper1.fn4 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 38: athrow
      // 39: aload 0
      // 3a: getfield sakura/hud/HudHelper1.field2 Ljava/nio/file/SecureDirectoryStream;
      // 3d: goto 44
      // 40: invokestatic sakura/hud/HudHelper1.fn4 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 43: athrow
      // 44: aload 1
      // 45: invokeinterface java/nio/file/SecureDirectoryStream.deleteFile (Ljava/lang/Object;)V 2
      // 4a: return
   }

   public void fn1(Path param1, HudHelper1 param2, Path param3) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic sakura/hud/SafeFileStore.fn13 ()I
      // 03: istore 4
      // 05: aload 0
      // 06: iload 4
      // 08: ifeq 64
      // 0b: getfield sakura/hud/HudHelper1.field2 Ljava/nio/file/SecureDirectoryStream;
      // 0e: ifnull 4d
      // 11: goto 18
      // 14: invokestatic sakura/hud/HudHelper1.fn4 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 17: athrow
      // 18: aload 2
      // 19: iload 4
      // 1b: ifeq 64
      // 1e: goto 25
      // 21: invokestatic sakura/hud/HudHelper1.fn4 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 24: athrow
      // 25: getfield sakura/hud/HudHelper1.field2 Ljava/nio/file/SecureDirectoryStream;
      // 28: ifnull 4d
      // 2b: goto 32
      // 2e: invokestatic sakura/hud/HudHelper1.fn4 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 31: athrow
      // 32: aload 0
      // 33: getfield sakura/hud/HudHelper1.field2 Ljava/nio/file/SecureDirectoryStream;
      // 36: aload 1
      // 37: aload 2
      // 38: getfield sakura/hud/HudHelper1.field2 Ljava/nio/file/SecureDirectoryStream;
      // 3b: aload 3
      // 3c: invokeinterface java/nio/file/SecureDirectoryStream.move (Ljava/lang/Object;Ljava/nio/file/SecureDirectoryStream;Ljava/lang/Object;)V 4
      // 41: iload 4
      // 43: ifne b2
      // 46: goto 4d
      // 49: invokestatic sakura/hud/HudHelper1.fn4 (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 4c: athrow
      // 4d: aload 0
      // 4e: getfield sakura/hud/HudHelper1.field3 Lsakura/hud/SafeFileStore;
      // 51: aload 0
      // 52: getfield sakura/hud/HudHelper1.field1 Ljava/nio/file/Path;
      // 55: invokevirtual sakura/hud/SafeFileStore.fn8 (Ljava/nio/file/Path;)V
      // 58: aload 0
      // 59: getfield sakura/hud/HudHelper1.field3 Lsakura/hud/SafeFileStore;
      // 5c: aload 2
      // 5d: getfield sakura/hud/HudHelper1.field1 Ljava/nio/file/Path;
      // 60: invokevirtual sakura/hud/SafeFileStore.fn8 (Ljava/nio/file/Path;)V
      // 63: aload 0
      // 64: getfield sakura/hud/HudHelper1.field1 Ljava/nio/file/Path;
      // 67: aload 1
      // 68: invokeinterface java/nio/file/Path.resolve (Ljava/nio/file/Path;)Ljava/nio/file/Path; 2
      // 6d: aload 2
      // 6e: getfield sakura/hud/HudHelper1.field1 Ljava/nio/file/Path;
      // 71: aload 3
      // 72: invokeinterface java/nio/file/Path.resolve (Ljava/nio/file/Path;)Ljava/nio/file/Path; 2
      // 77: bipush 2
      // 78: anewarray 207
      // 7b: dup
      // 7c: bipush 0
      // 7d: getstatic java/nio/file/StandardCopyOption.ATOMIC_MOVE Ljava/nio/file/StandardCopyOption;
      // 80: aastore
      // 81: dup
      // 82: bipush 1
      // 83: getstatic java/nio/file/StandardCopyOption.REPLACE_EXISTING Ljava/nio/file/StandardCopyOption;
      // 86: aastore
      // 87: invokestatic java/nio/file/Files.move (Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;
      // 8a: pop
      // 8b: goto b2
      // 8e: astore 5
      // 90: aload 0
      // 91: getfield sakura/hud/HudHelper1.field1 Ljava/nio/file/Path;
      // 94: aload 1
      // 95: invokeinterface java/nio/file/Path.resolve (Ljava/nio/file/Path;)Ljava/nio/file/Path; 2
      // 9a: aload 2
      // 9b: getfield sakura/hud/HudHelper1.field1 Ljava/nio/file/Path;
      // 9e: aload 3
      // 9f: invokeinterface java/nio/file/Path.resolve (Ljava/nio/file/Path;)Ljava/nio/file/Path; 2
      // a4: bipush 1
      // a5: anewarray 207
      // a8: dup
      // a9: bipush 0
      // aa: getstatic java/nio/file/StandardCopyOption.REPLACE_EXISTING Ljava/nio/file/StandardCopyOption;
      // ad: aastore
      // ae: invokestatic java/nio/file/Files.move (Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;
      // b1: pop
      // b2: return
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException fn4(Throwable var0) throws T {
      throw (T)var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      labelStatic: {
      char[] var10003 = "wt$\u0014\u001eo\u000e_o$\fL=\bWt.\u0004Yh\u0019Yn!\u0002P=\rQv-\u001e\u001e|\u0019]:;\u0018Nm\u0004Jn-\t".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 70;
      char[] var10002 = var10003;
      int var1 = var10004;
      byte var10;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10 = 70;
         var10006 = var0;
      } else {
         var6 = 70;
         var1 = var10004;
         if (var10004 <= var0) {
            String var9 = new String(var10003).intern();
            byte var4 = -1;
            str1 = var9;
            break labelStatic;
         }

         var10005 = var10003;
         var10 = 70;
         var10006 = var0;
      }

      while (true) {
         var10005[var10006] = (char)(var10005[var10006] ^ var10 ^ switch (var0 % 7) {
            case 0 -> 126;
            case 1 -> 92;
            case 2 -> 14;
            case 3 -> 43;
            case 4 -> 120;
            case 5 -> 91;
            default -> 45;
         });
         var0++;
         if (var6 == 0) {
            var10006 = var6;
            var10005 = var10002;
            var10 = var6;
         } else {
            if (var1 <= var0) {
               String var8 = new String(var10002).intern();
               byte var3 = -1;
               str1 = var8;
               break labelStatic;
            }

            var10005 = var10002;
            var10 = var6;
            var10006 = var0;
         }
      }
      }
   }
}
