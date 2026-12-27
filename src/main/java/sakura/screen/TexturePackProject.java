package sakura.screen;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.fabricmc.loader.api.FabricLoader;
import sakura.module.ModuleHelper77;
import sakura.module.ModuleHelper86;

public final class TexturePackProject {
   public static final ExecutorService field1 = Executors.newSingleThreadExecutor(Thread.ofPlatform().daemon().name("Sakura texture IO").factory());
   public static final int intVal1 = 8388608;
   public UUID field2 = UUID.randomUUID();
   public long longVal1 = System.currentTimeMillis();
   public String str1 = "Untitled";
   public String str2 = "Player";
   public final Map<String, ModuleHelper86> map1 = new LinkedHashMap<>();
   private static final long longVal2;

   public static Path fn442() {
      return FabricLoader.getInstance().getConfigDir().resolve("sakura/txt");
   }

   public static int fn6(int var0, int var1, int var2) {
      int var10000 = ClassicClickGuiScreen.fn366();
      int var4 = (var1 >>> 24) * var2 / 255;
      int var3 = var10000;
      int var5 = (var0 >>> 24) * (255 - var4) / 255;
      int var6 = var4 + var5;
      var10000 = var6;
      if (var3 != 0) {
         if (var6 == 0) {
            return 0;
         }

         var10000 = var6 << 24;
      }

      int var7 = var10000;
      int var8 = 0;
      while (true) {
         if (var8 <= 16) {
            var10000 = var7 | ((var0 >>> var8 & 0xFF) * var5 + (var1 >>> var8 & 0xFF) * var4) / var6 << var8;
            if (var3 == 0) {
               break;
            }

            var7 = var10000;
            var8 += 8;
            if (var3 != 0) {
               continue;
            }
         }

         var10000 = var7;
         break;
      }

      return var10000;
   }

   public static int[] fn1(int[] var0, int var1, int var2, int var3, int var4) {
      int var10000 = ClassicClickGuiScreen.fn366();
      int[] var6 = new int[var3 * var4];
      int var7 = 0;
      int var5 = var10000;

      while (var7 < var4) {
         int var8 = 0;

         while (true) {
            if (var8 < var3) {
               var6[var7 * var3 + var8] = var0[var7 * var2 / var4 * var1 + var8 * var1 / var3];
               var8++;
               if (var5 == 0) {
                  break;
               }

               if (var5 != 0) {
                  continue;
               }
            }

            var7++;
            break;
         }

         if (var5 == 0) {
            break;
         }
      }

      return var6;
   }

   public TexturePackProject fn443() {
      TexturePackProject var1 = new TexturePackProject();
      var1.field2 = this.field2;
      var1.str1 = this.str1;
      var1.str2 = this.str2;
      var1.longVal1 = this.longVal1;
      this.map1.forEach((var1x, var2) -> var1.map1.put(var1x, var2.fn459()));
      return var1;
   }

   public int fn444() {
      int var10000 = ClassicClickGuiScreen.fn366();
      int var2 = 34 + this.str1.length() + this.str2.length();
      int var1 = var10000;
      Iterator var3 = this.map1.entrySet().iterator();

      label29:
      while (true) {
         if (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            ModuleHelper86 var5 = (ModuleHelper86)var4.getValue();
            var10000 = var2 + 8 + ((String)var4.getKey()).length();
            if (var1 == 0) {
               break;
            }

            var2 = var10000;

            for (ModuleHelper77 var7 : var5.list1) {
               var2 += 4 + var7.str1.length() + 4 * var7.arr1.length;
               if (var1 == 0) {
                  continue label29;
               }

               if (var1 == 0) {
                  break;
               }
            }

            if (var1 != 0) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   public int fn445() {
      int var10000 = ClassicClickGuiScreen.fn366();
      int var2 = 160;
      int var1 = var10000;
      Iterator var3 = this.map1.values().iterator();

      while (true) {
         if (var3.hasNext()) {
            ModuleHelper86 var4 = (ModuleHelper86)var3.next();
            var10000 = var2 + var4.fn461() + 192;
            if (var1 == 0) {
               break;
            }

            var2 = var10000;
            if (var1 != 0) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   public static boolean fn45(String var0) {
      return var0.matches("[a-z0-9_.-]+:block/[a-z0-9_./-]+") && !var0.contains("..") && !var0.contains("//") && var0.length() <= 160;
   }

   public static String fn46(String var0) {
      return var0.replaceAll("[^A-Za-z0-9 _.-]", "").strip();
   }

   public static void fn14(boolean var0) throws IOException {
      if (!var0) {
         throw new IOException("Invalid or oversized texture pack");
      }
   }

   public static String fn2(DataInputStream var0, int var1) throws IOException {
      int var2 = var0.readUnsignedShort();
      fn14(var2 > 0 && var2 <= var1);
      byte[] var3 = var0.readNBytes(var2);
      fn14(var3.length == var2);
      return new String(var3, StandardCharsets.US_ASCII);
   }

   public static String fn2(DataInputStream var0) throws IOException {
      String var1 = fn2(var0, 48);
      fn14(fn46(var1).equals(var1));
      return var1;
   }

   public static TexturePackProject fn3(byte[] var0) throws IOException {
      fn14(var0.length <= 8388608);
      DataInputStream var1 = new DataInputStream(new ByteArrayInputStream(var0));
      fn14(var1.readInt() == 1397441281);
      TexturePackProject var2 = new TexturePackProject();
      var2.field2 = new UUID(var1.readLong(), var1.readLong());
      var2.longVal1 = var1.readLong();
      fn14(var2.longVal1 > 0L && var2.longVal1 < longVal2);
      var2.str1 = fn2(var1);
      var2.str2 = fn2(var1);
      int var3 = var1.readUnsignedShort();
      fn14(var3 <= 256);

      for (int var4 = 0; var4 < var3; var4++) {
         String var5 = fn2(var1, 160);
         fn14(fn45(var5) && !var2.map1.containsKey(var5));
         int var6 = var1.readUnsignedShort();
         int var7 = var1.readUnsignedShort();
         int var8 = var1.readUnsignedByte();
         int var9 = var1.readUnsignedByte();
         fn14(var6 > 0 && var7 > 0 && var6 <= 256 && var7 <= 256 && var8 > 0 && var8 <= 24 && var9 < var8);
         ModuleHelper86 var10 = new ModuleHelper86(var6, var7, null);
         var10.list1.clear();
         var10.intVal3 = var9;

         for (int var11 = 0; var11 < var8; var11++) {
            ModuleHelper77 var12 = new ModuleHelper77(fn2(var1), new int[var6 * var7]);
            var12.intVal1 = var1.readUnsignedByte();
            int var13 = var1.readUnsignedByte();
            fn14(var13 <= 3);
            var12.flag1 = (var13 & 1) != 0;
            var12.flag2 = (var13 & 2) != 0;

            for (int var14 = 0; var14 < var12.arr1.length; var14++) {
               var12.arr1[var14] = var1.readInt();
            }

            var10.list1.add(var12);
         }

         var2.map1.put(var5, var10);
      }

      fn14(var1.available() == 0);
      return var2;
   }

   public byte[] fn446() throws IOException {
      int var1;
      int var10000;
      label86: {
         label85: {
            var1 = ClassicClickGuiScreen.fn365();
            var10000 = this.fn445();
            int var10001 = 8488608;
            if (var1 == 0) {
               if (var10000 > 8488608) {
                  break label85;
               }

               var10000 = this.map1.size();
               if (var1 != 0) {
                  break label86;
               }

               var10001 = 256;
            }

            if (var10000 <= var10001) {
               var10000 = 1;
               break label86;
            }
         }

         var10000 = 0;
      }

      fn14(var10000 != 0);
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();
      DataOutputStream var3 = new DataOutputStream(var2);
      var3.writeInt(1397441281);
      var3.writeLong(this.field2.getMostSignificantBits());
      var3.writeLong(this.field2.getLeastSignificantBits());
      var3.writeLong(this.longVal1);
      var3.writeUTF(this.str1);
      var3.writeUTF(this.str2);
      var3.writeShort(this.map1.size());

      label74:
      for (Entry var5 : this.map1.entrySet()) {
         var3.writeUTF((String)var5.getKey());
         ModuleHelper86 var6 = (ModuleHelper86)var5.getValue();
         var3.writeShort(var6.intVal1);
         var3.writeShort(var6.intVal2);
         var3.writeByte(var6.list1.size());
         DataOutputStream var14 = var3;
         int var15 = var6.intVal3;

         label72:
         while (true) {
            var14.writeByte(var15);

            label69:
            for (ModuleHelper77 var8 : var6.list1) {
               var3.writeUTF(var8.str1);
               var3.writeByte(var8.intVal1);
               var14 = var3;
               var15 = ((var8.flag1) ? 1 : 0);
               if (var1 != 0) {
                  continue label72;
               }

               if (var1 == 0) {
                  var15 = var8.flag1 ? 1 : 0;
               }

               int var10002 = ((var8.flag2) ? 1 : 0);
               if (var1 == 0) {
                  var10002 = var8.flag2 ? 2 : 0;
               }

               var3.writeByte(var15 | var10002);
               int[] var9 = var8.arr1;
               int var10 = var9.length;
               int var11 = 0;

               while (true) {
                  if (var11 < var10) {
                     int var12 = var9[var11];
                     var3.writeInt(var12);
                     var11++;
                     if (var1 != 0) {
                        break;
                     }

                     if (var1 == 0) {
                        continue;
                     }
                  }

                  if (var1 != 0) {
                     break label69;
                  }
                  break;
               }
            }

            if (var1 != 0) {
               break label74;
            }
            break;
         }
      }

      byte[] var13 = var2.toByteArray();
      fn3(var13);
      return var13;
   }

   public static void fn1(Path var0, byte[] var1) throws IOException {
      Files.createDirectories(var0.getParent());
      Path var2 = Files.createTempFile(var0.getParent(), "save-", ".tmp");

      try {
         Files.write(var2, var1);

         try {
            Files.move(var2, var0, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException var7) {
            Files.move(var2, var0, StandardCopyOption.REPLACE_EXISTING);
         }
      } finally {
         Files.deleteIfExists(var2);
      }
   }

   public Path fn447() {
      return fn442().resolve(this.field2 + ".skc");
   }

   public static TexturePackProject fn13(Path var0) throws IOException {
      TexturePackProject var2;
      try (InputStream var1 = Files.newInputStream(var0)) {
         var2 = fn3(var1.readNBytes(8388609));
      }

      return var2;
   }

   public void fn448() throws IOException {
      fn1(this.fn447(), this.fn446());
   }

   static {
      long var0 = 1211728488706585777L;
      long var10002 = 1211731189766843569L ^ var0;
      byte var10001 = -1;
      longVal2 = var10002;
   }

   private static Throwable fn14(Throwable var0) {
      return var0;
   }
}
