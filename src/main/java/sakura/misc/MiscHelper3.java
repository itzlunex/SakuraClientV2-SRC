package sakura.misc;

import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileChannel.MapMode;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public final class MiscHelper3 implements AutoCloseable {
   private static final String str1 = "IlIlIlIllIllllIIII/";
   private MappedByteBuffer field1;
   private final List<Class<?>> list1 = new ArrayList<>();

   public MiscRecord3 fn1(Path var1, ClassLoader var2) throws IOException, NoSuchAlgorithmException {
      try {
         if (this.field1 != null) {
            throw new IllegalStateException("Already warmed");
         }
      } catch (Throwable var19) {
         throw var19;
      }

      try (FileChannel var3 = FileChannel.open(var1, StandardOpenOption.READ)) {
         long var4 = var3.size();
         MappedByteBuffer var6 = var3.map(MapMode.READ_ONLY, 0L, var4);
         this.field1 = var6.load();
      }

      int var20 = 0;
      int var21 = 0;
      int var5 = 0;

      try (ZipFile var22 = new ZipFile(var1.toFile())) {
         Enumeration var7 = var22.entries();

         while (var7.hasMoreElements()) {
            String var8 = ((ZipEntry)var7.nextElement()).getName();
            var20++;
            if (!var8.startsWith("sakura/")) {
               try {
                  if (!var8.endsWith(".class")) {
                     continue;
                  }
               } catch (Throwable var17) {
                  throw var17;
               }

               try {
                  if (var8.startsWith("IlIlIlIllIllllIIII/")) {
                     var21++;
                     continue;
                  }
               } catch (Throwable var16) {
                  throw var16;
               }

               String var9 = var8.substring(0, var8.length() - 6).replace('/', '.');

               try {
                  this.list1.add(Class.forName(var9, false, var2));
               } catch (LinkageError | RuntimeException | ClassNotFoundException var14) {
                  Throwable var10 = var14;

                  try {
                     if (++var5 == 1) {
                        System.err.println("[Sakura Preload] Skipping " + var9 + ": " + var10);
                     }
                  } catch (Throwable var13) {
                     throw var13;
                  }
               }
            }
         }
      }

      return new MiscRecord3(this.field1.capacity(), var20, this.list1.size(), var21, var5);
   }

   public boolean fn617() {
      return this.field1 == null && this.list1.isEmpty();
   }

   @Override
   public void close() {
      this.list1.clear();
      this.field1 = null;
   }
}
