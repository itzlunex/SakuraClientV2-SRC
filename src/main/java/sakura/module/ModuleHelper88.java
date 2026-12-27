package sakura.module;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.Callable;
import java.util.function.Consumer;
import java.util.function.Function;
import javax.imageio.ImageIO;
import net.minecraft.class_1087;
import net.minecraft.class_10889;
import net.minecraft.class_1109;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2350;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_276;
import net.minecraft.class_2960;
import net.minecraft.class_3298;
import net.minecraft.class_3300;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_437;
import net.minecraft.class_5819;
import net.minecraft.class_777;
import net.minecraft.class_7923;
import org.lwjgl.nanovg.NVGPaint;
import org.lwjgl.nanovg.NanoVG;
import sakura.math.SakuraBootstrap;
import sakura.screen.BlockTextureAtlas;
import sakura.screen.ClassicClickGuiScreen;
import sakura.screen.GlassBlurRenderer;
import sakura.screen.NvgTextHelper;
import sakura.screen.ScreenEnum2;
import sakura.screen.ShareClient;
import sakura.screen.TexturePackEditor;
import sakura.screen.TexturePackProject;
import sakura.screen.TexturePackStorage;

public final class ModuleHelper88 extends class_437 {
   public final class_437 mcObj1;
   public final TexturePackEditor field1 = new TexturePackEditor();
   public final BlockTextureAtlas field2 = new BlockTextureAtlas();
   public final GlassBlurRenderer field3 = GlassBlurRenderer.field1;
   public final NvgTextHelper field4 = new NvgTextHelper();
   public final ModuleHelper84 field5 = ModuleHelper84.fn451();
   public final NVGPaint field6 = NVGPaint.create();
   public final List<Runnable> list1 = new ArrayList<>();
   public final Map<String, ModuleHelper75> map1 = new LinkedHashMap<>();
   public final Map<String, ModuleHelper86[]> map2 = new HashMap<>();
   public final Set<String> set1 = new HashSet<>();
   public final Map<String, List<String>> map3 = new HashMap<>();
   public final List<ModuleRecord4> list2 = new ArrayList<>();
   public final List<ModuleRecord4> list3 = new ArrayList<>();
   public final Set<String> set2 = new HashSet<>();
   public final Set<String> set3 = new HashSet<>();
   public final Set<String> set4 = new HashSet<>();
   public final List<String> list4 = new ArrayList<>();
   public final Map<String, String> map4 = new HashMap<>();
   public final List<ModuleRecord6> list5 = new ArrayList<>();
   public final List<ModuleRecord7> list6 = new ArrayList<>();
   public final String[] arr1 = new String[]{"All", "Recent", "Stars", "Edited", "Original"};
   public final String[] arr2 = new String[]{"All blocks", "Wood", "Stone", "Plants", "Ores", "Glass", "Color", "Other"};
   public final String[] arr3 = new String[]{"Minecraft", "Daylight", "Night", "Studio", "Flat"};
   public final String[] arr4 = new String[]{"Recent", "Favorites", "Texture", "Wood", "Stone", "Ore", "Leaves", "Metal"};
   public static int[][] arr5;
   public final Properties field7 = new Properties();
   public ModuleRecord4 field8;
   public int intVal1;
   public int intVal2;
   public int intVal3;
   public int intVal4;
   public int intVal5;
   public int intVal6;
   public int intVal7;
   public int intVal8;
   public int intVal9;
   public volatile boolean flag1;
   public boolean flag2;
   public boolean flag3 = true;
   public boolean flag4;
   public boolean flag5;
   public boolean flag6;
   public boolean flag7 = true;
   public boolean flag8;
   public boolean flag9;
   public String str1 = "";
   public String str2 = "";
   public String str3 = "";
   public String str4 = "";
   public String str5 = "Loading textures…";
   public String str6 = "http://127.0.0.1:8765";
   public String str7 = "";
   public String str8 = "";
   public String str9 = "";
   public String str10 = "All";
   public long longVal1;
   public long longVal2 = -1L;
   public long longVal3;
   public long longVal4 = -1L;
   public long longVal5;
   public long longVal6;
   public long longVal7;
   public long longVal8;
   public long longVal9;
   public float floatVal1;
   public float floatVal2;
   public float floatVal3;
   public float floatVal4;
   public float floatVal5;
   public float floatVal6 = 1.0F;
   public float floatVal7;
   public float floatVal8;
   public float floatVal9;
   public float floatVal10;
   public float floatVal11;
   public float floatVal12;
   public float floatVal13;
   public float floatVal14;
   public float floatVal15;
   public float floatVal16;
   public int intVal10;
   public int intVal11;
   public int intVal12;
   public int intVal13;
   public int intVal14;
   public int intVal15;
   public int intVal16;
   public int intVal17;
   public int intVal18;
   public int intVal19;
   public int[] arr6 = new int[0];
   public ModuleHelper86 field9;
   public ModuleHelper86 field10;
   public TexturePackProject field11;
   public long longVal10;
   public Runnable field12;
   public String str11;
   public static int intVal20;
   public static int intVal21;
   public static int intVal22;
   public static int intVal23;
   public static int intVal24;
   public static int intVal25;
   public static int intVal26;
   public static int intVal27;
   public static int intVal28;
   public static int intVal29;
   public long longVal11;
   public long longVal12;
   public long longVal13;
   public boolean flag10;
   public List<Integer> list7 = List.of();
   public Consumer<String> field13;
   public String str12;
   public long longVal14 = -1L;
   public int intVal30;
   public int intVal31;
   private static long[] arr7;
   private static Integer[] arr8;

   public ModuleHelper88(class_437 var1) {
      super(class_2561.method_43470("TxT Maker"));
      this.mcObj1 = var1;
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25420(class_332 var1, int var2, int var3, float var4) {
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      this.fn7((double)var2, (double)var3);
   }

   public void fn7(double var1, double var3) {
      int var10000 = ClassicClickGuiScreen.fn366();
      this.floatVal4 = (float)var1 * (float)this.field_22787.method_1522().field_1482 / (float)this.field_22789 / this.floatVal1 - this.floatVal2;
      int var5 = var10000;
      this.floatVal5 = (float)var3 * (float)this.field_22787.method_1522().field_1481 / (float)this.field_22790 / this.floatVal1 - this.floatVal3;
      ModuleHelper88 var6 = this;
      if (var5 != 0) {
         if (!(this.floatVal9 > 0.0F)) {
            return;
         }

         this.intVal17 = (int)Math.floor((double)((this.floatVal4 - this.floatVal10) / this.floatVal9));
         var6 = this;
      }

      var6.intVal18 = (int)Math.floor((double)((this.floatVal5 - this.floatVal11) / this.floatVal9));
   }

   public void method_25426() {
      boolean var17 = false;
      Object var19 = null;
      int var1 = ClassicClickGuiScreen.fn365();
      ModuleHelper88 var10000 = this;
      if (var1 == 0) {
         if (this.longVal6 != 0L) {
            return;
         }

         this.longVal6 = this.longVal5 = System.nanoTime();
         var10000 = this;
      }

      boolean var10001 = SakuraBootstrap.fn626().field13.fn705();
      if (var1 == 0) {
         var10001 = !var10001;
      }

      var10000.flag8 = var10001;
      this.flag7 = this.field5.flag2;
      this.fn50(this.field1.intVal1);
      this.field1.field2.str2 = this.fn462();

      label148:
      for (Object var16 : class_7923.field_41175) {
         class_2248 var3;
         String var5;
         LinkedHashSet<String> var6;
         label143: {
            label142:
            while (true) {
               var3 = (class_2248)var16;
               if (var1 != 0) {
                  return;
               }

               if (var3.method_9564().method_26215()) {
                  continue label148;
               }

               class_1087 var4 = this.field_22787.method_1541().method_3349(var3.method_9564());
               var5 = var4.method_68511().method_45851().method_45816().toString();
               var6 = new LinkedHashSet();
               Iterator var7 = var4.method_68512(class_5819.method_43049(42L)).iterator();

               while (true) {
                  if (!var7.hasNext()) {
                     break;
                  }

                  class_10889 var8 = (class_10889)var7.next();
                  var17 = false;
                  if (var1 != 0) {
                     break label143;
                  }

                  int var9 = 0;

                  label137:
                  do {
                     int var18 = var9;

                     label134:
                     while (true) {
                        if (var18 >= 7) {
                           break label137;
                        }

                        var16 = var8;
                        if (var1 != 0) {
                           continue label142;
                        }

                        Iterator var10 = var8.method_68509(var9 == 6 ? null : class_2350.values()[var9]).iterator();

                        while (true) {
                           if (!var10.hasNext()) {
                              break label134;
                           }

                           class_777 var11 = (class_777)var10.next();
                           String var12 = BlockTextureAtlas.fn1(var11);
                           var18 = ((TexturePackProject.fn45(var12)) ? 1 : 0);
                           if (var1 != 0) {
                              break;
                           }

                           if (var1 == 0 && var18 != 0) {
                              var6.add(var12);
                           }

                           if (var1 != 0) {
                              break label134;
                           }
                        }
                     }

                     var9++;
                  } while (var1 == 0);

                  if (var1 != 0) {
                     break;
                  }
               }
               break;
            }

            var17 = var6.isEmpty();
         }

         label103: {
            label158: {
               if (var1 == 0) {
                  if (var17) {
                     continue;
                  }

                  var19 = var6;
                  if (var1 != 0) {
                     break label158;
                  }

                  var17 = var6.contains(var5);
               }

               if (var17) {
                  break label103;
               }

               var19 = var6.iterator().next();
            }

            var5 = (String)var19;
         }

         String var13 = var3.method_9518().getString();
         this.list2.add(new ModuleRecord4(var3, var13, class_7923.field_41175.method_10221(var3).toString(), var5, var6));

         for (String var15 : var6) {
            this.map3.computeIfAbsent(var15, var0 -> new ArrayList<>()).add(var13);
            if (var1 != 0) {
               continue label148;
            }

            if (var1 != 0) {
               break;
            }
         }

         if (var1 != 0) {
            break;
         }
      }

      this.list2.sort(Comparator.comparing(ModuleRecord4::str1, String.CASE_INSENSITIVE_ORDER));
      this.fn465();
      this.fn1(this.list2.stream().filter(var0 -> var0.mcObj1() == class_2246.field_9980).findFirst().orElse(this.list2.getFirst()), 0);
      this.fn1((Callable<Runnable>)(() -> {
         int var1x;
         label207: {
            int var10000x = ClassicClickGuiScreen.fn366();
            Path var2 = TexturePackProject.fn442().resolve("editor.properties");
            var1x = var10000x;
            Path var25 = var2;
            Object var10001x = new LinkOption[0];
            if (var1x != 0) {
               if (!Files.exists(var2, (LinkOption[])var10001x)) {
                  break label207;
               }

               var25 = var2;
               var10001x = new OpenOption[0];
            }

            InputStream var3x = Files.newInputStream(var25, (OpenOption[])var10001x);
            Throwable var27 = null;

            try {
               this.field7.load(var3x);
            } catch (Throwable var20) {
               label132: {
                  InputStream var26 = var3x;
                  if (var1x != 0) {
                     if (var3x == null) {
                        throw var20;
                     }

                     try {
                        var26 = var3x;
                     } catch (Throwable var19x) {
                        var27 = var19x;
                        boolean var37 = false;
                        break label132;
                     }
                  }

                  try {
                     var26.close();
                     throw var20;
                  } catch (Throwable var18x) {
                     var27 = var18x;
                     boolean var38 = false;
                  }
               }

               Throwable var5x = var27;
               var20.addSuppressed(var5x);
               throw var20;
            }

            InputStream var28 = var3x;
            if (var1x != 0) {
               if (var3x == null) {
                  break label207;
               }

               var28 = var3x;
            }

            var28.close();
         }

         TexturePackProject var23 = null;
         Path var4x = TexturePackProject.fn442().resolve("active.bin");
         String var24 = "";

         try {
            label190: {
               Path var29 = var4x;
               if (var1x != 0) {
                  if (!Files.exists(var4x)) {
                     break label190;
                  }

                  var29 = var4x;
               }

               var24 = TexturePackProject.fn13(var29).field2.toString();
            }
         } catch (IOException var22) {
         }

         String var6x = var24;
         Path var7x = TexturePackProject.fn442().resolve("recovery.bin");

         try {
            label182: {
               Path var30 = var7x;
               if (var1x != 0) {
                  if (!Files.exists(var7x)) {
                     break label182;
                  }

                  var30 = var7x;
               }

               var23 = TexturePackProject.fn13(var30);
            }
         } catch (IOException var21) {
         }

         int var32;
         label176: {
            label175: {
               label208: {
                  TexturePackProject var31 = var23;
                  if (var1x != 0) {
                     if (var23 == null) {
                        break label208;
                     }

                     var31 = var23;
                  }

                  var32 = ((Files.exists(var31.fn447())) ? 1 : 0);
                  if (var1x == 0) {
                     break label176;
                  }

                  if (var32 == 0) {
                     break label175;
                  }

                  long var41;
                  var32 = (var41 = Files.mismatch(var7x, var23.fn447()) - -1L) == 0L ? 0 : (var41 < 0L ? -1 : 1);
                  if (var1x == 0) {
                     break label176;
                  }

                  if (var32 != 0) {
                     break label175;
                  }
               }

               var32 = 0;
               break label176;
            }

            var32 = 1;
         }

         int var8x;
         TexturePackProject var9x;
         label159: {
            label158: {
               label209: {
                  var8x = var32;
                  var9x = var23;
                  var32 = ((var6x.isEmpty()) ? 1 : 0);
                  if (var1x != 0) {
                     if (var32 != 0) {
                        break label209;
                     }

                     var32 = ((Files.exists(TexturePackProject.fn442().resolve(var6x + ".skc"))) ? 1 : 0);
                  }

                  if (var1x == 0) {
                     break label159;
                  }

                  if (var32 == 0) {
                     break label158;
                  }

                  long var42;
                  var32 = (var42 = Files.mismatch(var4x, TexturePackProject.fn442().resolve(var6x + ".skc")) - -1L) == 0L ? 0 : (var42 < 0L ? -1 : 1);
                  if (var1x == 0) {
                     break label159;
                  }

                  if (var32 != 0) {
                     break label158;
                  }
               }

               var32 = 0;
               break label159;
            }

            var32 = 1;
         }

         int var10x = var32;
         InputStream var12x = ModuleHelper88.class.getResourceAsStream("/assets/sakura/icon.png");
         Throwable var35 = null;

         byte[] var11x;
         try {
            var11x = var12x.readAllBytes();
         } catch (Throwable var17x) {
            label119: {
               InputStream var34 = var12x;
               if (var1x != 0) {
                  if (var12x == null) {
                     throw var17x;
                  }

                  try {
                     var34 = var12x;
                  } catch (Throwable var16x) {
                     var35 = var16x;
                     boolean var39 = false;
                     break label119;
                  }
               }

               try {
                  var34.close();
                  throw var17x;
               } catch (Throwable var15x) {
                  var35 = var15x;
                  boolean var40 = false;
               }
            }

            Throwable var14 = var35;
            var17x.addSuppressed(var14);
            throw var17x;
         }

         InputStream var36 = var12x;
         if (var1x != 0) {
            if (var12x == null) {
               return () -> {
                  int var6xx;
                  label30: {
                     int var10000xx = ClassicClickGuiScreen.fn365();
                     this.str7 = var6x;
                     var6xx = var10000xx;
                     this.flag2 = var10x != 0;
                     this.fn463();
                     if (var6xx == 0) {
                        if (var9x == null) {
                           break label30;
                        }

                        this.fn2(var9x);
                     }

                     this.field1.flag4 = (var8x != 0);
                  }

                  String var8xx;
                  label24: {
                     ByteBuffer var7xx = ByteBuffer.allocateDirect(var11x.length).put(var11x).flip();
                     this.list1.add(() -> {
                        ModuleHelper75 var2xx = new ModuleHelper75();
                        var2xx.intVal1 = NanoVG.nvgCreateImageMem(this.longVal1, 0, var7xx);
                        this.map1.put("#logo", var2xx);
                     });
                     int var10001xx = var8x;
                     if (var6xx == 0) {
                        if (var8x != 0) {
                           var8xx = "Recovered your last session";
                           break label24;
                        }

                        var10001xx = this.list2.size();
                     }

                     var8xx = var10001xx + " blocks  ·  Ready";
                  }

                  this.str5 = var8xx;
               };
            }

            var36 = var12x;
         }

         var36.close();
         return () -> {
            int var6xx;
            label30: {
               int var10000xx = ClassicClickGuiScreen.fn365();
               this.str7 = var6x;
               var6xx = var10000xx;
               this.flag2 = var10x != 0;
               this.fn463();
               if (var6xx == 0) {
                  if (var9x == null) {
                     break label30;
                  }

                  this.fn2(var9x);
               }

               this.field1.flag4 = (var8x != 0);
            }

            String var8xx;
            label24: {
               ByteBuffer var7xx = ByteBuffer.allocateDirect(var11x.length).put(var11x).flip();
               this.list1.add(() -> {
                  ModuleHelper75 var2xx = new ModuleHelper75();
                  var2xx.intVal1 = NanoVG.nvgCreateImageMem(this.longVal1, 0, var7xx);
                  this.map1.put("#logo", var2xx);
               });
               int var10001xx = var8x;
               if (var6xx == 0) {
                  if (var8x != 0) {
                     var8xx = "Recovered your last session";
                     break label24;
                  }

                  var10001xx = this.list2.size();
               }

               var8xx = var10001xx + " blocks  ·  Ready";
            }

            this.str5 = var8xx;
         };
      }));
   }

   public String fn462() {
      int var10000 = ClassicClickGuiScreen.fn366();
      String var2 = TexturePackProject.fn46(this.field_22787.method_1548().method_1676());
      int var1 = var10000;
      String var3 = var2;
      if (var1 != 0) {
         var3 = var2.isEmpty() ? "Player" : var2;
      }

      return var3;
   }

   public void fn463() {
      int var10000 = ClassicClickGuiScreen.fn366();
      this.str6 = this.field7.getProperty("server", this.str6);
      int var1 = var10000;
      Iterator var2 = this.field7.stringPropertyNames().iterator();

      while (true) {
         if (var2.hasNext()) {
            String var3 = (String)var2.next();
            String var4 = this.field7.getProperty(var3);
            boolean var5 = var3.startsWith("block.");
            if (var1 == 0) {
               break;
            }

            if (var1 != 0) {
               if (var5) {
                  this.set2.add(var4);
               }

               var5 = var3.startsWith("fav.");
            }

            if (var1 != 0) {
               if (var5) {
                  this.set3.add(var4);
               }

               var5 = var3.startsWith("import.");
            }

            if (var1 != 0) {
               if (var5) {
                  this.set4.add(var4);
               }

               var5 = var3.startsWith("share.");
            }

            label102: {
               if (var1 != 0) {
                  if (var5) {
                     this.map4.put(var3.substring(6), var4);
                  }

                  if (var1 == 0) {
                     break label102;
                  }

                  var5 = var3.startsWith("palette.");
               }

               if (var5) {
                  this.field1.map2.put(var3.substring(8), this.fn49(var4));
               }
            }

            if (var1 != 0) {
               continue;
            }
         }

         this.list4.addAll(Arrays.asList(this.field7.getProperty("recent", "").split(",")));
         this.field1.list2.addAll(this.fn49(this.field7.getProperty("colors", "")));
         this.field1.list1.addAll(this.fn49(this.field7.getProperty("used", "")));
         break;
      }

      boolean var10001;
      this.field1.intVal5 = Math.clamp((long)Integer.parseInt(this.field7.getProperty("memory", "32")), 8, 128);
      this.flag5 = Boolean.parseBoolean(this.field7.getProperty("auto", "false"));
      this.flag3 = Boolean.parseBoolean(this.field7.getProperty("grid", "true"));
      this.flag7 = Boolean.parseBoolean(this.field7.getProperty("sound", this.flag7 + ""));
      var10001 = this.flag8;
      label74:
      if (var1 != 0) {
         if (!this.flag8) {
            var10001 = Boolean.parseBoolean(this.field7.getProperty("still", "false"));
            if (var1 == 0) {
               break label74;
            }

            if (!var10001) {
               var10001 = false;
               break label74;
            }
         }

         var10001 = true;
      }

      this.flag8 = var10001;
      this.fn465();
   }

   public List<Integer> fn49(String var1) {
      int var10000 = ClassicClickGuiScreen.fn365();
      ArrayList var3 = new ArrayList();
      String[] var4 = var1.split(",");
      int var2 = var10000;
      int var5 = var4.length;
      int var6 = 0;

      while (var6 < var5) {
         String var7 = var4[var6];
         if (var2 == 0) {
            if (!var7.isBlank()) {
               var3.add(Integer.parseInt(var7));
            }

            var6++;
         }

         if (var2 != 0) {
            break;
         }
      }

      return var3;
   }

   public String fn5(List<Integer> var1) {
      return String.join(",", var1.stream().map(Object::toString).toList());
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void fn464() {
      boolean var8 = false;
      int var10000 = ClassicClickGuiScreen.fn365();
      Properties var2 = new Properties();
      int var1 = var10000;
      Iterator var3 = this.field7.stringPropertyNames().iterator();

      label82: {
         while (true) {
            if (var3.hasNext()) {
               String var4 = (String)var3.next();
               if (var1 == 0) {
                  var8 = var4.startsWith("visit.");
                  if (var1 != 0) {
                     break;
                  }

                  if (var8) {
                     var2.put(var4, this.field7.get(var4));
                  }
               }

               if (var1 == 0) {
                  continue;
               }
            }

            var2.setProperty("server", this.str6);
            var2.setProperty("colors", this.fn5(this.field1.list2));
            var2.setProperty("used", this.fn5(this.field1.list1));
            var2.setProperty("recent", String.join(",", this.list4));
            var2.setProperty("memory", this.field1.intVal5 + "");
            var2.setProperty("auto", this.flag5 + "");
            var2.setProperty("grid", this.flag3 + "");
            var2.setProperty("sound", this.flag7 + "");
            var2.setProperty("still", this.flag8 + "");
            var3 = this.set2.iterator();
            var8 = var3.hasNext();
            break;
         }

         while (var8) {
            String var5 = (String)var3.next();
            var2.setProperty("block." + var5, var5);
            if (var1 != 0) {
               break label82;
            }

            if (var1 != 0) {
               break;
            }

            var8 = var3.hasNext();
         }

         var3 = this.set3.iterator();
      }

      while (true) {
         if (var3.hasNext()) {
            String var6 = (String)var3.next();
            var2.setProperty("fav." + var6, var6);
            if (var1 != 0) {
               break;
            }

            if (var1 == 0) {
               continue;
            }
         }

         var3 = this.set4.iterator();
         break;
      }

      while (true) {
         if (var3.hasNext()) {
            String var7 = (String)var3.next();
            var2.setProperty("import." + var7, var7);
            if (var1 != 0) {
               break;
            }

            if (var1 == 0) {
               continue;
            }
         }

         this.map4.forEach((var1x, var2x) -> var2.setProperty("share." + var1x, var2x));
         this.field1.map2.forEach((var2x, var3x) -> var2.setProperty("palette." + var2x, this.fn5((List<Integer>)var3x)));
         TexturePackProject.field1.execute(() -> {
            try {
               ByteArrayOutputStream var2x = new ByteArrayOutputStream();
               var2.store(var2x, "TxT Maker");
               TexturePackProject.fn1(TexturePackProject.fn442().resolve("editor.properties"), var2x.toByteArray());
            } catch (Exception var3x) {
               this.fn10(var3x);
            }
         });
         break;
      }
   }

   public void fn10(Exception var1) {
      this.field_22787.execute(() -> this.str5 = Objects.toString(var1.getMessage(), "Operation failed"));
   }

   public void fn1(Callable<Runnable> var1) {
      int var2 = ClassicClickGuiScreen.fn366();
      ModuleHelper88 var10000 = this;
      if (var2 != 0) {
         if (this.flag6) {
            return;
         }

         var10000 = this;
      }

      var10000.flag6 = true;
      TexturePackProject.field1.execute(() -> {
         try {
            Runnable var2x = (Runnable)var1.call();
            this.field_22787.execute(() -> {
               int var10000x = ClassicClickGuiScreen.fn365();
               this.flag6 = false;
               int var2xx = var10000x;
               ModuleHelper88 var3x = this;
               if (var2xx == 0) {
                  if (this.flag1) {
                     return;
                  }

                  var3x = this;
               }

               var3x.fn1(var2x);
            });
         } catch (Exception var3) {
            this.field_22787.execute(() -> {
               this.flag6 = false;
               this.fn10(var3);
            });
         }
      });
   }

   public void fn1(Runnable var1) {
      try {
         var1.run();
      } catch (Exception var3) {
         this.str5 = Objects.toString(var3.getMessage(), "Action failed");
         this.intVal19 = 0;
      }
   }

   public void fn50(String var1) {
      ModuleHelper88 var4xx = null;
      ModuleHelper88 var4;
      label29: {
         int var2 = ClassicClickGuiScreen.fn365();
         boolean var10000 = TexturePackProject.fn45(var1);
         if (var2 == 0) {
            if (!var10000) {
               return;
            }

            var4 = this;
            if (var2 != 0) {
               break label29;
            }

            var10000 = this.set1.add(var1);
         }

         if (!var10000) {
            return;
         }

         var4 = this;
      }

      class_3300 var3 = var4.field_22787.method_1478();
      TexturePackProject.field1
         .execute(
            () -> {
               int var3x = ClassicClickGuiScreen.fn366();

               label116: {
                  try {
                     if (this.flag1) {
                        return;
                     }
                  } catch (Exception var20) {
                     boolean var10001 = false;
                     break label116;
                  }

                  try {
                     class_2960 var4x = class_2960.method_60654(var1);
                     class_3298 var5 = (class_3298)var3.method_14486(class_2960.method_60655(var4x.method_12836(), "textures/" + var4x.method_12832() + ".png"))
                        .orElseThrow();
                     InputStream var6 = var5.method_14482();

                     try {
                        label122: {
                           BufferedImage var7;
                           int var9;
                           int var21;
                           int var24;
                           label92: {
                              label123: {
                                 var7 = ImageIO.read(var6);
                                 var21 = var7.getWidth();
                                 var9 = var7.getHeight();
                                 var24 = var9;
                                 int var30 = var21;
                                 if (var3x != 0) {
                                    if (var9 <= var21) {
                                       break label123;
                                    }

                                    var24 = var9;
                                    var30 = var21;
                                 }

                                 var24 %= var30;
                                 if (var3x == 0) {
                                    break label92;
                                 }

                                 if (var24 == 0) {
                                    var24 = Math.min(Math.min(128, 4194304 / Math.min(256, var21) / Math.min(256, var21)), var9 / var21);
                                    break label92;
                                 }
                              }

                              var24 = 1;
                           }

                           int var10 = var24;
                           var24 = var10;
                           if (var3x != 0) {
                              var24 = var10 > 1 ? var21 : var9;
                           }

                           int var11 = var24;
                           int var12 = Math.min(256, var21);
                           int var13 = Math.min(256, var11);
                           ModuleHelper86[] var14 = new ModuleHelper86[var10];
                           int var15 = 0;

                           while (var15 < var10) {
                              var14[var15] = new ModuleHelper86(
                                 var12, var13, TexturePackProject.fn1(var7.getRGB(0, var15 * var11, var21, var11, null, 0, var21), var21, var11, var12, var13)
                              );
                              var15++;
                              if (var3x == 0) {
                                 break label122;
                              }

                              if (var3x == 0) {
                                 break;
                              }
                           }

                           this.field_22787.execute(() -> {
                              int var3xx = ClassicClickGuiScreen.fn365();
                              boolean var10000xx = this.flag1;
                              if (var3xx == 0) {
                                 if (this.flag1) {
                                    return;
                                 }

                                 this.fn1(var14);
                                 this.map2.put(var1, var14);
                                 this.field1.map1.put(var1, var14[0]);
                                 var10000xx = this.field2.list2.contains(var1);
                              }

                              label41: {
                                 if (var3xx == 0) {
                                    if (var10000xx) {
                                       this.field2.flag1 = true;
                                    }

                                    var10000xx = this.field1.str1.equals(var1);
                                 }

                                 if (!var10000xx) {
                                    return;
                                 }
                              }

                              this.longVal2 = -1L;
                           });
                        }
                     } catch (Throwable var18) {
                        Throwable var22;
                        label75: {
                           InputStream var10000x = var6;
                           if (var3x != 0) {
                              if (var6 == null) {
                                 throw var18;
                              }

                              try {
                                 var10000x = var6;
                              } catch (Throwable var17) {
                                 var22 = var17;
                                 boolean var28 = false;
                                 break label75;
                              }
                           }

                           try {
                              var10000x.close();
                              throw var18;
                           } catch (Throwable var16) {
                              var22 = var16;
                              boolean var29 = false;
                           }
                        }

                        Throwable var8 = var22;
                        var18.addSuppressed(var8);
                        throw var18;
                     }

                     InputStream var26 = var6;
                     if (var3x != 0) {
                        if (var6 == null) {
                           return;
                        }

                        var26 = var6;
                     }

                     var26.close();
                     return;
                  } catch (Exception var19) {
                     boolean var27 = false;
                  }
               }

               this.field_22787.execute(() -> {
                  if (var1.equals(this.field1.str1)) {
                     this.str5 = "Unavailable sprite  ·  " + var1;
                  }
               });
            }
         );
   }

   public void fn1(ModuleHelper86[] var1) {
      int var10000 = ClassicClickGuiScreen.fn366();
      this.longVal11 = this.longVal11 + (long)var1[0].intVal1 * (long)var1[0].intVal2 * (long)var1.length * 4L;
      int var2 = var10000;
      if (this.longVal11 > 50331648L) {
         HashSet var3 = new HashSet(this.field2.list2);
         var3.add(this.field1.str1);
         int var4 = this.intVal2;

         while (var4 < this.intVal2 + 13) {
            if (var2 != 0) {
               if (var4 >= this.list3.size()) {
                  break;
               }

               var3.add(this.list3.get(var4).str3());
            }

            var4++;
            if (var2 == 0) {
               break;
            }
         }

         Iterator var8 = this.map2.entrySet().iterator();

         while (this.longVal11 > 33554432L) {
            Object var9 = var8;
            if (var2 != 0) {
               if (!var8.hasNext()) {
                  break;
               }

               var9 = var8.next();
            }

            Entry var5 = (Entry)var9;
            String var6 = (String)var5.getKey();
            Object var10 = var3;
            if (var2 != 0) {
               if (var3.contains(var6)) {
                  continue;
               }

               var10 = var5.getValue();
            }

            ModuleHelper86[] var7 = (ModuleHelper86[])var10;
            this.longVal11 = this.longVal11 - (long)var7[0].intVal1 * (long)var7[0].intVal2 * (long)var7.length * 4L;
            this.field1.map1.remove(var6);
            this.set1.remove(var6);
            var8.remove();
            if (var2 == 0) {
               break;
            }
         }
      }
   }

   public int fn51(String var1) {
      int var5 = 0;
      int var10000 = ClassicClickGuiScreen.fn365();
      String[] var3 = new String[]{
         "wood|oak|acacia|plank|spruce|birch|jungle|cherry|log|bamboo|mangrove",
         "stone|slate|brick|granite|diorite|andesite|quartz",
         "leaf|leaves|grass|sapling|flower|vine|fern|moss|tulip",
         "ore|diamond|gold|iron|copper|emerald|netherite",
         "glass|pane|ice",
         "wool|terracotta|concrete|carpet"
      };
      int var2 = var10000;
      int var4 = 0;

      while (true) {
         if (var4 < var3.length) {
            var5 = ((var1.matches(".*(" + var3[var4] + ").*")) ? 1 : 0);
            if (var2 != 0) {
               break;
            }

            if (var2 != 0) {
               return var5;
            }

            if (var5 != 0) {
               return var4 + 1;
            }

            var4++;
            if (var2 == 0) {
               continue;
            }
         }

         var5 = 7;
         break;
      }

      return var5;
   }

   public void fn465() {
      int var10000 = ClassicClickGuiScreen.fn366();
      this.list3.clear();
      int var1 = var10000;
      Iterator var2 = this.list2.iterator();

      while (true) {
         if (var2.hasNext()) {
            ModuleRecord4 var3 = (ModuleRecord4)var2.next();
            if (var1 == 0) {
               break;
            }

            String var5 = null;
            String var9;
            label166: {
               var5 = var3.str1();
               var9 = this.str1;
               String var10002 = ":";
               if (var1 != 0) {
                  if (this.str1.contains(":")) {
                     var9 = var3.str2();
                     break label166;
                  }

                  var9 = var3.str2();
                  var10002 = var3.str2();
               }

               var9 = var9.substring(var10002.indexOf(58) + 1);
            }

            var10000 = (var5 + " " + var9).toLowerCase(Locale.ROOT).contains(this.str1.toLowerCase(Locale.ROOT)) ? 1 : 0;
            if (var1 != 0) {
               if (var10000 == 0) {
                  continue;
               }

               var10000 = this.intVal4;
            }

            label158:
            if (var1 != 0) {
               if (var10000 != 0) {
                  var10000 = this.fn51(var3.str2());
                  if (var1 == 0) {
                     break label158;
                  }

                  if (var10000 != this.intVal4) {
                     continue;
                  }
               }

               var10000 = ((Collections.disjoint(var3.set1(), this.field1.field2.map1.keySet())) ? 1 : 0);
            }

            if (var1 != 0) {
               var10000 = var10000 == 0 ? 1 : 0;
            }

            int var4 = var10000;
            var10000 = this.intVal3;
            byte var10 = 1;
            if (var1 != 0) {
               label148: {
                  if (this.intVal3 == 1) {
                     var10000 = ((this.list4.contains(var3.str2())) ? 1 : 0);
                     if (var1 == 0) {
                        break label148;
                     }

                     if (var10000 == 0) {
                        continue;
                     }
                  }

                  var10000 = this.intVal3;
               }

               var10 = 2;
            }

            if (var1 != 0) {
               label138: {
                  if (var10000 == var10) {
                     var10000 = ((this.set2.contains(var3.str2())) ? 1 : 0);
                     if (var1 == 0) {
                        break label138;
                     }

                     if (var10000 == 0) {
                        continue;
                     }
                  }

                  var10000 = this.intVal3;
               }

               var10 = 3;
            }

            label180: {
               if (var1 != 0) {
                  label127: {
                     if (var10000 == var10) {
                        var10000 = var4;
                        if (var1 == 0) {
                           break label127;
                        }

                        if (var4 == 0) {
                           continue;
                        }
                     }

                     var10000 = this.intVal3;
                  }

                  if (var1 == 0) {
                     break label180;
                  }

                  var10 = 4;
               }

               if (var10000 == var10) {
                  if (var1 == 0) {
                     break label180;
                  }

                  if (var4 != 0) {
                     continue;
                  }
               }

               this.list3.add(var3);
            }

            if (var1 != 0) {
               continue;
            }
         }

         ModuleHelper88 var8 = this;
         if (var1 != 0) {
            if (this.intVal3 == 1) {
               this.list3.sort(Comparator.comparingInt(var1x -> this.list4.indexOf(var1x.str2())));
            }

            var8 = this;
         }

         var8.intVal2 = Math.clamp((long)this.intVal2, 0, Math.max(0, this.list3.size() - 13));
         break;
      }
   }

   public void fn1(ModuleRecord4 var1, int var2) {
      ModuleHelper88 var6 = null;
      this.field8 = var1;
      int var10000 = ClassicClickGuiScreen.fn366();
      this.intVal1 = var2;
      this.field2.fn5((class_2680)var1.mcObj1().method_9595().method_11662().get(var2));
      this.field2.fn441();
      Iterator var4 = this.field2.list2.iterator();
      int var3 = var10000;

      label61: {
         label60: {
            while (true) {
               if (var4.hasNext()) {
                  String var5 = (String)var4.next();
                  this.fn50(var5);
                  if (var3 == 0) {
                     break;
                  }

                  if (var3 != 0) {
                     continue;
                  }
               }

               var6 = this;
               if (var3 == 0) {
                  break label60;
               }

               if (!this.field2.list2.isEmpty()) {
                  String var7 = null;
                  label50: {
                     if (var3 != 0) {
                        if (this.field2.list2.contains(var1.str3())) {
                           var7 = var1.str3();
                           break label50;
                        }

                        var7 = (String)this.field2.list2.getFirst();
                     }

                     var7 = var7;
                  }

                  this.fn52(var7);
                  if (var3 != 0) {
                     break label61;
                  }
               }
               break;
            }

            var6 = this;
         }

         var6.fn52(var1.str3());
      }

      this.list4.remove(var1.str2());
      this.list4.addFirst(var1.str2());
      if (var3 != 0 && this.list4.size() > 32) {
         this.list4.removeLast();
      }
   }

   public void fn52(String var1) {
      int var2 = ClassicClickGuiScreen.fn366();
      ModuleHelper88 var10000 = this;
      if (var2 != 0) {
         if (this.map2.containsKey(var1)) {
            this.field1.map1.put(var1, this.map2.get(var1)[0]);
         }

         this.field1.fn44(var1);
         this.fn50(var1);
         this.floatVal6 = 1.0F;
         this.floatVal7 = this.floatVal8 = 0.0F;
         this.intVal8 = 0;
         this.flag4 = false;
         this.intVal6 = 0;
         var10000 = this;
      }

      var10000.longVal8 = System.nanoTime();
   }

   public void fn2(TexturePackProject var1) {
      int var10000 = ClassicClickGuiScreen.fn366();
      this.field1.fn1(var1);
      this.longVal2 = -1L;
      int var2 = var10000;
      this.str8 = this.map4.getOrDefault(this.fn480(), "");
      this.field7.setProperty("visit." + var1.field2, System.currentTimeMillis() + "");
      this.longVal4 = this.field1.longVal1;
      if (var2 != 0) {
         if (!var1.map1.isEmpty()) {
            String var3 = (String)var1.map1.keySet().iterator().next();
            this.list2.stream().filter(var1x -> var1x.set1().contains(var3)).findFirst().ifPresent(var1x -> this.fn1(var1x, 0));
            this.fn52(var3);
         }

         this.fn465();
         this.str2 = "";
         this.str4 = "";
         this.fn487();
      }
   }

   public void fn2(Runnable var1) {
      TexturePackProject var2 = this.field1.field2.fn443();
      long var3 = this.field1.longVal1;
      this.str5 = "Saving…";
      this.fn464();
      this.fn1((Callable<Runnable>)(() -> {
         TexturePackProject.fn1(TexturePackProject.fn442().resolve("recovery.bin"), var2.fn446());
         var2.fn448();
         return () -> {
            int var5 = ClassicClickGuiScreen.fn365();
            ModuleHelper88 var10000 = this;
            if (var5 == 0) {
               if (this.field1.longVal1 == var3) {
                  label36: {
                     TexturePackEditor var6 = this.field1;
                     if (var5 == 0) {
                        if (this.field1.flag4) {
                           var10000 = this;
                           if (var5 != 0) {
                              break label36;
                           }

                           if (this.str7.equals(var2.field2.toString())) {
                              this.flag2 = true;
                           }
                        }

                        var6 = this.field1;
                     }

                     var6.flag4 = false;
                     var10000 = this;
                  }

                  var10000.longVal4 = var3;
               }

               this.str5 = "Saved " + var2.str1;
               this.longVal8 = System.nanoTime();
               var10000 = this;
            }

            var10000.fn467();
            var1.run();
         };
      }));
   }

   public void fn1(String var1, Runnable var2) {
      this.str11 = var1;
      this.field12 = var2;
      this.fn53("Confirm");
   }

   public void fn3(Runnable var1) {
      label20: {
         int var2 = ClassicClickGuiScreen.fn366();
         ModuleHelper88 var10000 = this;
         if (var2 != 0) {
            if (!this.field1.flag4) {
               break label20;
            }

            var10000 = this;
         }

         var10000.fn1("Save changes before continuing?", (Runnable)(() -> this.fn2(var1)));
         if (var2 != 0) {
            return;
         }
      }

      var1.run();
   }

   public void fn466() {
      this.fn15(this.fn469());
   }

   public void fn15(boolean var1) {
      TexturePackProject var4;
      label27: {
         label26: {
            int var2 = ClassicClickGuiScreen.fn366();
            boolean var10000 = var1;
            if (var2 != 0) {
               if (var1) {
                  break label26;
               }

               var4 = this.field1.field2;
               if (var2 == 0) {
                  break label27;
               }

               var10000 = this.field1.field2.map1.isEmpty();
            }

            if (var10000) {
               this.str5 = "Paint a texture before activating";
               return;
            }
         }

         var4 = this.field1.field2.fn443();
      }

      TexturePackProject var3 = var4;
      this.str5 = "Reloading block atlas…";
      this.fn1((Callable<Runnable>)(() -> {
         int var3x = ClassicClickGuiScreen.fn365();
         boolean var10000x = var1;
         if (var3x == 0) {
            if (!var1) {
               var3.fn448();
            }

            var10000x = var1;
         }

         TexturePackStorage.fn8(var10000x ? null : var3);
         return () -> {
            int var10000xx = ClassicClickGuiScreen.fn366();
            this.flag2 = false;
            int var3xx = var10000xx;
            this.str7 = var1 ? "" : var3.field2.toString();
            if (var3xx != 0) {
               if (!var1) {
                  this.field1.flag4 = false;
                  this.fn487();
               }

               this.field_22787.method_1521().thenRun(() -> this.field_22787.execute(() -> {
                     this.field2.fn5((class_2680)this.field8.mcObj1().method_9595().method_11662().get(this.intVal1));
                     this.field2.flag1 = true;
                     this.str5 = var1 ? "Original textures restored" : "Active in game  ·  " + var3.str1;
                  }));
            }
         };
      }));
   }

   public void method_25393() {
      int var1 = ClassicClickGuiScreen.fn365();
      int var10000 = ((this.flag6) ? 1 : 0);
      if (var1 == 0) {
         if (this.flag6) {
            return;
         }

         var10000 = ((this.field1.flag4) ? 1 : 0);
      }

      if (var1 == 0) {
         if (var10000 == 0) {
            return;
         }

         long var2;
         var10000 = (var2 = this.field1.longVal1 - this.longVal4) == 0L ? 0 : (var2 < 0L ? -1 : 1);
      }

      if (var1 == 0) {
         if (var10000 == 0) {
            return;
         }

         var10000 = this.intVal19;
      }

      if (var1 == 0) {
         if (var10000 != 0) {
            return;
         }

         long var3;
         var10000 = (var3 = System.nanoTime() - this.longVal3 - 1300000000L) == 0L ? 0 : (var3 < 0L ? -1 : 1);
      }

      if (var10000 > 0) {
         this.fn487();
      }
   }

   public static int fn4(int var0, int var1, float var2) {
      return ModuleHelper84.fn3(var0, var1, var2);
   }

   public static int fn23(int var0, int var1) {
      return var0 & 16777215 | var1 << 24;
   }

   public static float fn46(float var0) {
      return Math.clamp(var0, 0.0F, 1.0F);
   }

   public void fn1(String var1, int var2, int var3, int[] var4) {
      int var5;
      ModuleHelper75 var6;
      ModuleHelper75 var13;
      label75: {
         label74: {
            label78: {
               int var10000 = ClassicClickGuiScreen.fn366();
               var6 = this.map1.computeIfAbsent(var1, var0 -> new ModuleHelper75());
               var5 = var10000;
               int var12 = var6.intVal2;
               if (var5 != 0) {
                  if (var6.intVal2 == var2) {
                     var13 = var6;
                     if (var5 == 0) {
                        break label75;
                     }

                     if (var6.intVal3 == var3) {
                        break label74;
                     }
                  }

                  var13 = var6;
                  if (var5 == 0) {
                     break label78;
                  }

                  var12 = var6.intVal1;
               }

               if (var12 != 0) {
                  NanoVG.nvgDeleteImage(this.longVal1, var6.intVal1);
               }

               var6.intVal1 = 0;
               var6.intVal2 = var2;
               var6.intVal3 = var3;
               var13 = var6;
            }

            var13.field1 = ByteBuffer.allocateDirect(var2 * var3 * 4);
         }

         var13 = var6;
      }

      ByteBuffer var7 = var13.field1.clear();
      int[] var8 = var4;
      int var9 = var4.length;
      int var10 = 0;

      while (true) {
         if (var10 < var9) {
            int var11 = var8[var10];
            var7.put((byte)(var11 >> 16)).put((byte)(var11 >> 8)).put((byte)var11).put((byte)(var11 >> 24));
            var10++;
            if (var5 == 0) {
               break;
            }

            if (var5 != 0) {
               continue;
            }
         }

         var7.flip();
         break;
      }

      label50: {
         var13 = var6;
         if (var5 != 0) {
            if (var6.intVal1 != 0) {
               break label50;
            }

            var13 = var6;
         }

         var13.intVal1 = NanoVG.nvgCreateImageRGBA(this.longVal1, var2, var3, 32, var7);
         if (var5 != 0) {
            return;
         }
      }

      NanoVG.nvgUpdateImage(this.longVal1, var6.intVal1, var7);
   }

   public void fn1(String var1, float var2, float var3, float var4, float var5, float var6) {
      int var10000 = ClassicClickGuiScreen.fn365();
      ModuleHelper75 var8 = this.map1.get(var1);
      int var7 = var10000;
      ModuleHelper75 var9 = var8;
      if (var7 == 0) {
         if (var8 == null) {
            return;
         }

         var9 = var8;
      }

      if (var9.intVal1 != 0) {
         NanoVG.nvgImagePattern(this.longVal1, var2, var3, var4, var5, 0.0F, var8.intVal1, 1.0F, this.field6);
         NanoVG.nvgBeginPath(this.longVal1);
         NanoVG.nvgRoundedRect(this.longVal1, var2, var3, var4, var5, var6);
         NanoVG.nvgFillPaint(this.longVal1, this.field6);
         NanoVG.nvgFill(this.longVal1);
      }
   }

   public void fn1(String var1, ModuleHelper86 var2, float var3, float var4, float var5) {
      int var12 = 0;
      int var6 = ClassicClickGuiScreen.fn365();
      if (var2 != null) {
         ModuleHelper88 var10000 = this;
         if (var6 == 0) {
            if (!this.map1.containsKey(var1)) {
               label61: {
                  int var11 = this.map1.size();
                  int var10001 = 155;
                  if (var6 == 0) {
                     if (var11 > 155) {
                        Iterator var7 = this.map1.entrySet().iterator();

                        while (var7.hasNext()) {
                           Entry var8 = (Entry)var7.next();
                           var12 = ((((String)var8.getKey()).startsWith("#")) ? 1 : 0);
                           if (var6 != 0) {
                              break label61;
                           }

                           label54: {
                              if (var6 == 0) {
                                 if (var12 != 0) {
                                    break label54;
                                 }

                                 var12 = ((ModuleHelper75)var8.getValue()).intVal1;
                              }

                              int var9 = var12;
                              var7.remove();
                              this.list1.add(() -> NanoVG.nvgDeleteImage(this.longVal1, var9));
                              if (var6 == 0) {
                                 break;
                              }
                           }

                           if (var6 != 0) {
                              break;
                           }
                        }
                     }

                     var11 = 48;
                     var10001 = var2.intVal1;
                  }

                  var12 = Math.min(var11, var10001);
               }

               int var10 = var12;
               this.fn1(var1, var10, var10, TexturePackProject.fn1(var2.fn460(), var2.intVal1, var2.intVal2, var10, var10));
            }

            var10000 = this;
         }

         var10000.fn1(var1, var3, var4, var5, var5, 4.0F);
      }
   }

   public boolean fn7(float var1, float var2, float var3, float var4) {
      int var5 = ClassicClickGuiScreen.fn365();
      float var6;
      int var10000 = (var6 = this.floatVal4 - var1) == 0.0F ? 0 : (var6 < 0.0F ? -1 : 1);
      if (var5 == 0) {
         if (var10000 < 0) {
            return false;
         }

         float var7;
         var10000 = (var7 = this.floatVal5 - var2) == 0.0F ? 0 : (var7 < 0.0F ? -1 : 1);
      }

      if (var5 == 0) {
         if (var10000 < 0) {
            return false;
         }

         float var8;
         var10000 = (var8 = this.floatVal4 - (var1 + var3)) == 0.0F ? 0 : (var8 < 0.0F ? -1 : 1);
      }

      if (var5 == 0) {
         if (var10000 >= 0) {
            return false;
         }

         float var9;
         var10000 = (var9 = this.floatVal5 - (var2 + var4)) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
      }

      if (var5 != 0) {
         return (var10000 != 0);
      } else {
         return (var10000 < 0);
      }
   }

   public void fn1(float var1, float var2, float var3, float var4, Runnable var5) {
      this.list6.add(new ModuleRecord7(var1, var2, var3, var4, var5));
   }

   public void fn1(float var1, float var2, String var3, float var4, int var5, float var6) {
      this.field4.fn1(var1, var2, var3, var4 * Math.clamp(this.field5.floatVal12 / 12.0F, 0.92F, 1.08F), var5, var6, false);
   }

   public void fn1(float var1, float var2, float var3, String var4, boolean var5, Runnable var6) {
      int var7;
      int var10006;
      label37: {
         int var10000 = ClassicClickGuiScreen.fn365();
         byte var8 = (byte)((this.fn7(var1, var2, var3, 30.0F)) ? 1 : 0);
         var7 = var10000;
         var10006 = ((var5) ? 1 : 0);
         if (var7 == 0) {
            if (var5) {
               var10006 = this.intVal12;
               break label37;
            }

            var10006 = var8;
         }

         if (var7 == 0) {
            var10006 = var10006 != 0 ? this.intVal16 : this.intVal15;
         }
      }

      this.field4.fn1(var1, var2, var3, 30.0F, 7.0F, var10006);
      float var10001 = var1 + Math.min(11.0F, Math.max(5.0F, (var3 - (float)(var4.length() * 7)) / 2.0F));
      float var10002 = var2 + 15.0F;
      int var10005 = ((var5) ? 1 : 0);
      if (var7 == 0) {
         var10005 = var5 ? this.intVal14 : this.intVal10;
      }

      this.fn1(var10001, var10002, var4, 12.0F, var10005, var3 - 9.0F);
      this.fn1(var1, var2, var3, 30.0F, var6);
   }

   public void fn5(int var1, int var2, int var3, int var4) {
      float var5 = Math.clamp(this.field5.floatVal7 * 0.74F, 5.0F, 20.0F);
      this.field4.fn1((float)var1, (float)(var2 + 3), (float)var3, (float)var4, var5, 822083584);
      this.field4.fn1((float)(var1 - 1), (float)(var2 - 1), (float)(var3 + 2), (float)(var4 + 2), var5 + 1.0F, 637534207);
      this.field4.fn1((float)var1, (float)var2, (float)var3, (float)var4, var5, this.intVal13);
   }

   public void fn467() {
      ModuleHelper88 var2 = null;
      int var1 = ClassicClickGuiScreen.fn366();
      int var10000 = ((this.flag7) ? 1 : 0);
      if (var1 != 0) {
         if (!this.flag7) {
            return;
         }

         var10000 = ((this.field5.flag2) ? 1 : 0);
      }

      label42: {
         if (var1 != 0) {
            if (var10000 == 0) {
               return;
            }

            var2 = this;
            if (var1 == 0) {
               break label42;
            }

            long var3;
            var10000 = (var3 = this.longVal5 - this.longVal9 - 50000000L) == 0L ? 0 : (var3 < 0L ? -1 : 1);
         }

         if (var10000 <= 0) {
            return;
         }

         this.longVal9 = this.longVal5;
         var2 = this;
      }

      var2.field_22787.method_1483().method_4873(class_1109.method_4757((class_3414)class_3417.field_15015.comp_349(), 1.7F, 0.045F));
   }

   public float fn3(long var1) {
      return this.flag8 ? 1.0F : 1.0F - (float)Math.pow((double)(1.0F - fn46((float)(this.longVal5 - var1) * this.field5.floatVal11 / 1.6E8F)), 3.0);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void fn468() {
      Throwable var18 = null;
      float var16 = 0.0F;
      int var1;
      long var2;
      ModuleHelper88 var14;
      var2 = this.longVal5;
      int var10000 = ClassicClickGuiScreen.fn366();
      this.longVal5 = System.nanoTime();
      var1 = var10000;
      var14 = this;
      label342:
      if (var1 != 0) {
         if (this.flag9) {
            var14 = this;
            if (var1 == 0) {
               break label342;
            }

            if (this.fn3(this.longVal12) >= 1.0F) {
               this.field_22787.method_1507(this.mcObj1);
               return;
            }
         }

         var14 = this;
      }

      class_276 var4;
      ModuleRecord10 var5;
      label335: {
         var4 = var14.field_22787.method_1522();
         this.floatVal1 = Math.min((float)var4.field_1482 / 1308.0F, (float)var4.field_1481 / 810.0F);
         this.floatVal2 = ((float)var4.field_1482 / this.floatVal1 - 1280.0F) / 2.0F;
         this.floatVal3 = ((float)var4.field_1481 / this.floatVal1 - 780.0F) / 2.0F;
         var5 = this.field5.fn46(this.field5.intVal2);
         this.intVal10 = var5.intVal4();
         this.intVal12 = fn4(this.field5.intVal3, this.intVal10, 0.46F);
         this.intVal14 = fn4(var5.intVal3(), -16316400, 0.68F);
         this.intVal13 = fn23(fn4(var5.intVal3(), -15592930, 0.57F), 231);
         this.intVal15 = fn23(this.intVal10, 20);
         this.intVal16 = fn23(this.intVal12, 75);
         this.intVal11 = fn4(this.intVal14, this.intVal10, 0.68F);
         var14 = this;
         if (var1 != 0) {
            if (this.flag9) {
               var16 = 1.0F - this.fn3(this.longVal12);
               break label335;
            }

            var14 = this;
         }

         var16 = var14.fn3(this.longVal6);
      }

      label329: {
         label328: {
            label355: {
               float var6;
               var6 = var16;
               var14 = this;
               label325:
               if (var1 != 0) {
                  if (this.flag5) {
                     var14 = this;
                     if (var1 == 0) {
                        break label325;
                     }

                     if (!this.flag8) {
                        var14 = this;
                        if (var1 == 0) {
                           break label325;
                        }

                        if (this.longVal5 - this.longVal13 > 1800000000L) {
                           var14 = this;
                           if (var1 == 0) {
                              break label325;
                           }

                           if (this.intVal19 == 0) {
                              var14 = this;
                              if (var1 == 0) {
                                 break label325;
                              }

                              if (this.str2.isEmpty()) {
                                 this.field2.floatVal1 = this.field2.floatVal1 + Math.min(0.04F, (float)(this.longVal5 - var2) * 4.4E-7F);
                                 this.field2.flag1 = true;
                              }
                           }
                        }
                     }
                  }

                  this.list6.clear();

                  label307:
                  try {
                     this.field3.fn1(var4, this.floatVal1, this.field5.intVal6);
                     this.flag10 = this.field3.fn1(this.floatVal2, this.floatVal3, 1280.0F, 780.0F, this.flag10);
                     var14 = this;
                  } catch (Throwable var13) {
                     var18 = var13;
                     boolean var10001 = false;
                     break label355;
                  }
               }

               label307:
               try {
                  var14.field3
                     .fn1(
                        this.floatVal2,
                        this.floatVal3,
                        1280.0F,
                        780.0F,
                        new ModuleRecord2(
                           this.field5.floatVal7,
                           this.field5.floatVal13,
                           this.field5.floatVal6,
                           this.field5.floatVal4,
                           this.field5.floatVal3,
                           this.field5.floatVal14,
                           this.field5.floatVal5,
                           this.field5.intVal4,
                           this.field5.floatVal2,
                           this.field5.intVal2 == 2 ? 1.0F : 0.0F,
                           this.field5.intVal2 != 0 && this.field5.intVal2 != 4 ? 0.0F : 1.0F,
                           this.field5.floatVal15,
                           var5.intVal5(),
                           -1.0F,
                           1.0F,
                           var6
                        ),
                        ModuleHelper84.fn2(this.field5.intVal2, this.flag10)
                     );
                  this.field4.longVal1 = this.longVal1 = this.field3.fn545();
                  NanoVG.nvgTranslate(this.longVal1, this.floatVal2, this.floatVal3 + 12.0F * (1.0F - var6));
                  NanoVG.nvgGlobalAlpha(this.longVal1, var6);
                  this.list1.forEach(Runnable::run);
                  this.list1.clear();
                  this.fn5(17, 14, 1246, 54);
                  this.fn1("#logo", 31.0F, 23.0F, 36.0F, 36.0F, 10.0F);
                  this.fn1(79.0F, 41.0F, "TxT Maker", 19.0F, this.intVal10, 122.0F);
                  this.fn1(211.0F, 26.0F, 56.0F, "New", false, () -> this.fn3((Runnable)(() -> this.fn1("New project", "", var1x -> {
                           TexturePackProject var2x = new TexturePackProject();
                           var2x.str2 = this.fn462();
                           var2x.str1 = this.fn54(var1x);
                           this.fn2(var2x);
                           this.fn2((Runnable)(() -> {
                           }));
                        }))));
                  this.fn1(274.0F, 26.0F, 65.0F, "Open", false, this::fn478);
                  this.fn1(346.0F, 26.0F, 65.0F, "Save", true, this::fn477);
                  this.fn1(418.0F, 26.0F, 69.0F, "Share", false, () -> {
                     int var10000x = ClassicClickGuiScreen.fn365();
                     this.fn53("Share");
                     int var1x = var10000x;
                     String var10001x = this.str8;
                     if (var1x == 0) {
                        var10001x = this.str8.isEmpty() ? "Ready to upload" : "Code links to the last uploaded snapshot";
                     }

                     this.str5 = var10001x;
                  });
                  this.fn1(494.0F, 26.0F, 105.0F, "Import code", false, () -> this.fn1("Import code", "", this::fn55));
                  this.fn1(628.0F, 26.0F, 63.0F, "Undo", false, () -> this.fn16(true));
                  this.fn1(698.0F, 26.0F, 63.0F, "Redo", false, () -> this.fn16(false));
                  var14 = this;
                  label286:
                  if (var1 != 0) {
                     if (!this.str7.isEmpty()) {
                        var14 = this;
                        if (var1 == 0) {
                           break label286;
                        }

                        if (!this.fn469()) {
                           this.fn1(772.0F, 26.0F, 103.0F, "Deactivate", false, () -> this.fn15(true));
                        }
                     }

                     var14 = this;
                  }

                  var14.fn1(883.0F, 26.0F, 135.0F, this.fn469() ? "Deactivate" : "Apply in game", this.fn469(), this::fn466);
                  this.fn1(1026.0F, 26.0F, 86.0F, "Settings", false, () -> this.fn53("Settings"));
                  this.fn1(1178.0F, 26.0F, 70.0F, "Close", false, this::method_25419);
                  this.fn5(17, 81, 228, 650);
                  this.fn5(258, 81, 614, 650);
                  this.fn5(885, 81, 378, 650);
                  this.fn470();
                  this.fn471();
                  this.fn472();
                  this.fn475();
                  this.field4.fn1(18.0F, 740.0F, 1244.0F, 30.0F, 9.0F, fn23(this.intVal14, 215));
                  this.fn1(
                     32.0F,
                     755.0F,
                     this.field1.field2.str1 + (this.field1.flag4 ? "  *" : "") + (this.fn469() ? "   /   Active" : ""),
                     13.0F,
                     this.intVal12,
                     243.0F
                  );
                  this.fn1(285.0F, 755.0F, this.str5, 12.0F, fn4(this.intVal12, this.intVal10, this.fn3(this.longVal8)), 577.0F);
                  this.fn1(
                     887.0F,
                     755.0F,
                     this.field1.field2.map1.size()
                        + " textures    /    "
                        + this.field5.fn46(this.field5.intVal2).str1()
                        + "    /    "
                        + this.field_22787.method_47599()
                        + " FPS",
                     12.0F,
                     this.intVal11,
                     354.0F
                  );
                  boolean var20 = this.str2.isEmpty();
                  if (var1 != 0) {
                     if (!var20) {
                        this.fn485();
                     }

                     var14 = this;
                     if (var1 == 0) {
                        break label329;
                     }

                     var20 = this.flag6;
                  }

                  if (var20) {
                     this.list6.clear();
                     this.field4.fn1(0.0F, 0.0F, 1280.0F, 780.0F, this.field5.floatVal7, 1207959552);
                     this.field4.fn1(414.0F, 358.0F, 452.0F, 64.0F, 14.0F, this.intVal14);
                     this.fn1(433.0F, 384.0F, this.str5, 14.0F, this.intVal10, 418.0F);
                     this.field4
                        .fn1(432.0F + 326.0F * (0.5F + 0.5F * (float)Math.sin((double)this.longVal5 * 6.0E-9)), 407.0F, 90.0F, 3.0F, 1.0F, this.intVal12);
                  }
                  break label328;
               } catch (Throwable var12) {
                  var18 = var12;
                  boolean var22 = false;
                  break label307;
               }
            }

            Throwable var7 = var18;
            this.field3.fn546();
            if (var7 instanceof RuntimeException) throw (RuntimeException)var7;
            if (var7 instanceof Error) throw (Error)var7;
            throw new RuntimeException(var7);
         }

         var14 = this;
      }

      var14.field3.fn546();
   }

   public boolean fn469() {
      int var1 = ClassicClickGuiScreen.fn366();
      boolean var10000 = this.flag2;
      if (var1 != 0) {
         if (this.flag2) {
            return false;
         }

         var10000 = this.str7.equals(this.field1.field2.field2.toString());
      }

      if (var1 != 0) {
         if (!var10000) {
            return false;
         }

         var10000 = this.field1.flag4;
      }

      return var1 == 0 ? var10000 : !var10000;
   }

   public void fn470() {
      float var12 = 0.0F;
      int var19 = 0;
      int var1;
      String var15;
      label155: {
         int var10000 = ClassicClickGuiScreen.fn366();
         this.fn1(32.0F, 106.0F, "Blocks", 17.0F, this.intVal10, 103.0F);
         var1 = var10000;
         this.field4.fn1(228.0F, 106.0F, this.list3.size() + "", 12.0F, this.intVal11, 80.0F, true);
         ModuleHelper88 var10004 = this;
         if (var1 != 0) {
            if (this.str1.isEmpty()) {
               var15 = "Search blocks";
               break label155;
            }

            var10004 = this;
         }

         var15 = var10004.str1;
      }

      String var10005 = this.str4;
      if (var1 != 0) {
         var10005 = this.str4.equals("search") ? " |" : "";
      }

      this.fn1(30.0F, 128.0F, 201.0F, var15 + var10005, this.str4.equals("search"), () -> this.str4 = "search");
      this.fn1(30.0F, 166.0F, 110.0F, this.arr2[this.intVal4], false, () -> {
         this.intVal4 = (this.intVal4 + 1) % this.arr2.length;
         this.intVal2 = 0;
         this.fn465();
      });
      var15 = this.arr1[this.intVal3];
      int var17 = this.intVal3;
      if (var1 != 0) {
         var17 = this.intVal3 != 0 ? 1 : 0;
      }

      this.fn1(146.0F, 166.0F, 85.0F, var15, (var17 != 0), () -> {
         this.intVal3 = (this.intVal3 + 1) % this.arr1.length;
         this.intVal2 = 0;
         this.fn465();
      });
      int var2 = 0;

      ModuleHelper88 var11;
      int var6 = 0;
      label158: {
         int var10001;
         while (true) {
            if (var2 < 13) {
               var6 = this.intVal2 + var2;
               var10001 = this.list3.size();
               if (var1 == 0 || var1 == 0) {
                  break;
               }

               if (var6 < var10001) {
                  ModuleRecord4 var3;
                  int var4;
                  float var10002;
                  label140: {
                     label162: {
                        var3 = this.list3.get(this.intVal2 + var2);
                        var4 = 206 + var2 * 39;
                        var11 = this;
                        if (var1 != 0) {
                           if (this.field8 != var3) {
                              var11 = this;
                              var12 = 26.0F;
                              var10002 = (float)var4;
                              if (var1 == 0) {
                                 break label140;
                              }

                              if (!this.fn7(26.0F, var10002, 208.0F, 37.0F)) {
                                 break label162;
                              }
                           }

                           var11 = this;
                        }

                        int var21;
                        label131: {
                           var10002 = (float)var4;
                           ModuleHelper88 var10006 = this;
                           if (var1 != 0) {
                              if (this.field8 == var3) {
                                 var21 = this.intVal16;
                                 break label131;
                              }

                              var10006 = this;
                           }

                           var21 = var10006.intVal15;
                        }

                        var11.field4.fn1(26.0F, var10002, 208.0F, 37.0F, 8.0F, var21);
                     }

                     this.fn50(var3.str3());
                     this.fn1(var3.str3(), (ModuleHelper86)this.field1.map1.get(var3.str3()), 33.0F, (float)(var4 + 5), 27.0F);
                     var11 = this;
                     var12 = 70.0F;
                     var10002 = (float)(var4 + 18);
                  }

                  label123: {
                     ModuleHelper88 var18 = this;
                     if (var1 != 0) {
                        if (this.field8 == var3) {
                           var19 = this.intVal12;
                           break label123;
                        }

                        var18 = this;
                     }

                     var19 = var18.intVal10;
                  }

                  var11.fn1(var12, var10002, var3.str1(), 12.0F, var19, 125.0F);
                  byte var10 = (byte)((Collections.disjoint(var3.set1(), this.field1.field2.map1.keySet())) ? 1 : 0);
                  if (var1 != 0) {
                     if (var10 == 0) {
                        this.field4.fn1(61.0F, (float)(var4 + 3), 6.0F, 6.0F, 3.0F, this.intVal12);
                     }

                     this.fn1(26.0F, (float)var4, 173.0F, 37.0F, () -> this.fn1(var3, 0));
                     var10 = (byte)((this.set2.contains(var3.str2())) ? 1 : 0);
                  }

                  int var5 = var10;
                  var10002 = (float)(var4 + 19);
                  String var10003 = var5 != 0 ? "*" : "+";
                  int var20 = var5;
                  if (var1 != 0) {
                     var20 = var5 != 0 ? this.intVal12 : this.intVal11;
                  }

                  this.fn1(209.0F, var10002, var10003, 16.0F, var20, 20.0F);
                  this.fn1(200.0F, (float)var4, 33.0F, 37.0F, () -> {
                     fn1(this.set2, var3.str2());
                     this.fn465();
                  });
                  var2++;
                  if (var1 != 0) {
                     continue;
                  }
               }
            }

            var11 = this;
            if (var1 == 0) {
               break label158;
            }

            var6 = this.list3.size();
            var10001 = 13;
            break;
         }

         if (var6 <= var10001) {
            return;
         }

         var11 = this;
      }

      var11.field4.fn1(238.0F, 206.0F + 505.0F * (float)this.intVal2 / (float)this.list3.size(), 2.0F, 6565.0F / (float)this.list3.size(), 1.0F, this.intVal12);
   }

   public static <T> void fn1(Collection<T> var0, T var1) {
      int var2 = ClassicClickGuiScreen.fn366();
      if (var2 != 0 && !var0.remove(var1)) {
         var0.add(var1);
      }
   }

   public void fn16(boolean var1) {
      int var10000 = ClassicClickGuiScreen.fn366();
      this.field1.fn13(var1);
      int var2 = var10000;
      this.fn50(this.field1.str1);
      ModuleHelper88 var4 = this;
      if (var2 != 0) {
         if (!this.field2.list2.contains(this.field1.str1)) {
            String var3 = this.field1.str1;
            this.list2.stream().filter(var1x -> var1x.set1().contains(var3)).findFirst().ifPresent(var1x -> this.fn1(var1x, 0));
            this.fn52(var3);
         }

         this.flag4 = false;
         var4 = this;
      }

      var4.intVal6 = 0;
   }

   public void fn1(ScreenEnum2 var1) {
      this.field1.field1 = var1;
      this.flag4 = false;
      this.longVal2 = -1L;
      this.longVal8 = this.longVal5;
      this.str5 = var1 + " selected";
   }

   public void fn1(int var1, int var2, int var3, String var4, float var5, int var6) {
      this.fn1((float)var1, (float)var2, var4, 11.0F, this.intVal11, (float)var3);
      this.field4.fn1((float)var1, (float)(var2 + 14), (float)var3, 4.0F, 2.0F, this.intVal16);
      this.field4.fn1((float)var1, (float)(var2 + 14), (float)var3 * var5, 4.0F, 2.0F, this.intVal12);
      this.field4.fn1((float)var1 + (float)var3 * var5 - 5.0F, (float)(var2 + 11), 10.0F, 10.0F, 5.0F, this.intVal10);
      this.fn1((float)(var1 - 4), (float)(var2 - 8), (float)(var3 + 8), 34.0F, () -> {
         this.intVal19 = var6;
         this.fn473();
      });
   }

   public void fn471() {
      ModuleHelper88 var19 = null;
      ModuleHelper88 var22 = null;
      ModuleHelper88 var25 = null;
      String var27 = null;
      int var1;
      ModuleHelper86 var18;
      label293: {
         var1 = ClassicClickGuiScreen.fn365();
         ModuleHelper88 var10000 = this;
         if (var1 == 0) {
            if (this.flag4) {
               var18 = (ModuleHelper86)this.field1.map1.get(this.field1.str1);
               break label293;
            }

            var10000 = this;
         }

         var18 = var10000.field1.fn416();
      }

      ModuleHelper86 var2;
      String var28;
      label287: {
         var2 = var18;
         this.fn1(276.0F + 5.0F * (1.0F - this.fn3(this.longVal8)), 109.0F, this.field8.str1(), 18.0F, this.intVal10, 245.0F);
         this.fn1(276.0F, 135.0F, this.field1.str1, 11.0F, this.intVal11, 325.0F);
         ModuleHelper86 var10004 = var2;
         if (var1 == 0) {
            if (var2 == null) {
               var28 = "Size";
               break label287;
            }

            var10004 = var2;
         }

         var28 = var10004.intVal1 + " × " + var2.intVal2;
      }

      this.fn1(548.0F, 96.0F, 98.0F, var28, false, () -> this.fn53("Resolution"));
      this.fn1(653.0F, 96.0F, 115.0F, "Original", this.flag4, () -> {
         int var1x = ClassicClickGuiScreen.fn366();
         boolean var10001x = this.flag4;
         if (var1x != 0) {
            var10001x = !this.flag4;
         }

         this.flag4 = var10001x;
         this.longVal2 = -1L;
      });
      this.fn1(775.0F, 96.0F, 78.0F, "Grid", this.flag3, () -> {
         int var1x = ClassicClickGuiScreen.fn365();
         boolean var10001x = this.flag3;
         if (var1x == 0) {
            var10001x = !this.flag3;
         }

         this.flag3 = var10001x;
      });
      ScreenEnum2[] var3 = ScreenEnum2.values();
      int var4 = var3.length;
      int var5 = 0;

      label280: {
         float var10001;
         float var10002;
         float var10003;
         while (true) {
            if (var5 < var4) {
               ScreenEnum2 var6 = var3[var5];
               var19 = this;
               var10001 = 270.0F;
               var10002 = (float)(162 + var6.ordinal() * 37);
               var10003 = 70.0F;
               var28 = var6.name();
               if (var1 != 0) {
                  break;
               }

               this.fn1(270.0F, var10002, 70.0F, var28, var6 == this.field1.field1, () -> this.fn1(var6));
               var5++;
               if (var1 == 0) {
                  continue;
               }
            }

            this.field4.fn1(346.0F, 160.0F, 490.0F, 450.0F, 8.0F, this.intVal14);
            var18 = var2;
            if (var1 != 0) {
               break label280;
            }

            if (var2 != null) {
               label269: {
                  label268: {
                     label299: {
                        ModuleHelper88 var21 = this;
                        if (var1 == 0) {
                           if (this.longVal2 == this.field1.longVal1) {
                              var22 = this;
                              if (var1 != 0) {
                                 break label269;
                              }

                              if (this.field10 == var2) {
                                 break label299;
                              }
                           }

                           this.field10 = var2;
                           this.longVal2 = this.field1.longVal1;
                           this.field2.flag1 = true;
                           this.arr6 = var2.fn460();
                           var21 = this;
                        }

                        var21.fn1("#art", var2.intVal1, var2.intVal2, this.arr6);
                        LinkedHashSet var8 = new LinkedHashSet();
                        int[] var11 = this.arr6;
                        var5 = var11.length;
                        int var16 = 0;

                        while (var16 < var5) {
                           int var7 = var11[var16];
                           if (var1 != 0) {
                              break label268;
                           }

                           if (var1 == 0) {
                              label252:
                              if (var7 >>> 24 != 0) {
                                 int var23 = ((var8.add(Integer.valueOf(var7))) ? 1 : 0);
                                 if (var1 == 0) {
                                    if (var23 == 0) {
                                       break label252;
                                    }

                                    var23 = var8.size();
                                 }

                                 if (var23 >= 24) {
                                    break;
                                 }
                              }

                              var16++;
                           }

                           if (var1 != 0) {
                              break;
                           }
                        }

                        this.list7 = new ArrayList<>(var8);
                     }

                     this.floatVal9 = Math.min(430.0F / (float)var2.intVal1, 426.0F / (float)var2.intVal2) * this.floatVal6;
                  }

                  var22 = this;
               }

               float var9 = var22.floatVal9 * (float)var2.intVal1;
               float var12 = this.floatVal9 * (float)var2.intVal2;
               this.floatVal10 = 346.0F + (490.0F - var9) / 2.0F + this.floatVal7;
               this.floatVal11 = 160.0F + (450.0F - var12) / 2.0F + this.floatVal8;
               NanoVG.nvgSave(this.longVal1);
               NanoVG.nvgScissor(this.longVal1, 346.0F, 160.0F, 490.0F, 450.0F);
               int var24 = ((this.map1.containsKey("#check")) ? 1 : 0);
               if (var1 == 0) {
                  if (var24 == 0) {
                     int[] var14 = new int[16384];
                     int var17 = 0;

                     while (var17 < var14.length) {
                        var14[var17] = fn4(this.intVal14, this.intVal10, (var17 % 128 + var17 / 128) % 2 == 0 ? 0.13F : 0.22F);
                        var17++;
                        if (var1 != 0) {
                           break;
                        }
                     }

                     this.fn1("#check", 128, 128, var14);
                  }

                  this.fn1("#check", this.floatVal10, this.floatVal11, var9, var12, 0.0F);
                  this.fn1("#art", this.floatVal10, this.floatVal11, var9, var12, 0.0F);
                  var24 = ((this.flag3) ? 1 : 0);
               }

               label304: {
                  label305: {
                     label306: {
                        label218:
                        if (var1 == 0) {
                           if (var24 != 0) {
                              float var30;
                              var24 = (var30 = this.floatVal9 - 6.0F) == 0.0F ? 0 : (var30 < 0.0F ? -1 : 1);
                              if (var1 != 0) {
                                 break label218;
                              }

                              if (var24 >= 0) {
                                 var5 = 1;

                                 label205: {
                                    while (var5 < var2.intVal1) {
                                       this.field4.fn1(this.floatVal10 + (float)var5 * this.floatVal9, this.floatVal11, 0.65F, var12, 0.0F, 1711276032);
                                       var5++;
                                       if (var1 != 0) {
                                          break label205;
                                       }

                                       if (var1 != 0) {
                                          break;
                                       }
                                    }

                                    var5 = 1;
                                 }

                                 while (var5 < var2.intVal2) {
                                    this.field4.fn1(this.floatVal10, this.floatVal11 + (float)var5 * this.floatVal9, var9, 0.65F, 0.0F, 1711276032);
                                    var5++;
                                    if (var1 != 0) {
                                       break label306;
                                    }

                                    if (var1 != 0) {
                                       break;
                                    }
                                 }
                              }
                           }

                           var24 = ((this.field1.flag3) ? 1 : 0);
                        }

                        if (var1 != 0) {
                           break label305;
                        }

                        if (var24 != 0) {
                           var24 = ((this.flag4) ? 1 : 0);
                           if (var1 != 0) {
                              break label305;
                           }

                           if (!this.flag4) {
                              this.fn1(
                                 this.floatVal10 + (float)this.field1.intVal6 * this.floatVal9,
                                 this.floatVal11 + (float)this.field1.intVal7 * this.floatVal9,
                                 (float)(this.field1.intVal8 - this.field1.intVal6 + 1) * this.floatVal9,
                                 (float)(this.field1.intVal9 - this.field1.intVal7 + 1) * this.floatVal9,
                                 this.intVal12
                              );
                           }
                        }
                     }

                     var25 = this;
                     if (var1 != 0) {
                        break label304;
                     }

                     var24 = ((this.fn1(var2)) ? 1 : 0);
                  }

                  if (var24 != 0) {
                     this.fn1(
                        this.floatVal10 + (float)this.intVal17 * this.floatVal9,
                        this.floatVal11 + (float)this.intVal18 * this.floatVal9,
                        this.floatVal9,
                        this.floatVal9,
                        -1
                     );
                  }

                  NanoVG.nvgRestore(this.longVal1);
                  var25 = this;
               }

               label182: {
                  int var26 = ((this.fn1(var2)) ? 1 : 0);
                  if (var1 == 0) {
                     if (var26 == 0) {
                        var27 = "";
                        break label182;
                     }

                     var26 = this.intVal17;
                  }

                  var27 = "X " + var26 + "   Y " + this.intVal18 + "   /   ";
               }

               var25.fn1(614.0F, 141.0F, var27 + Math.round(this.floatVal6 * 100.0F) + "%", 11.0F, this.intVal11, 190.0F);
            }

            this.fn1(280, 631, 112, "Brush   " + this.field1.intVal3 + " px", (float)(this.field1.intVal3 - 1) / 15.0F, 4);
            this.fn1(413, 631, 106, "Opacity   " + Math.round((float)this.field1.intVal4 / 2.55F) + "%", (float)this.field1.intVal4 / 255.0F, 5);
            this.fn1(538.0F, 620.0F, 87.0F, "Mirror X", this.field1.flag1, () -> {
               int var1x = ClassicClickGuiScreen.fn366();
               boolean var10001x = this.field1.flag1;
               if (var1x != 0) {
                  var10001x = !this.field1.flag1;
               }

               this.field1.flag1 = var10001x;
            });
            this.fn1(632.0F, 620.0F, 87.0F, "Mirror Y", this.field1.flag2, () -> {
               int var1x = ClassicClickGuiScreen.fn366();
               boolean var10001x = this.field1.flag2;
               if (var1x != 0) {
                  var10001x = !this.field1.flag2;
               }

               this.field1.flag2 = var10001x;
            });
            var19 = this;
            var10001 = 727.0F;
            var10002 = 620.0F;
            var10003 = 126.0F;
            var28 = "Transform";
            break;
         }

         var19.fn1(var10001, var10002, var10003, var28, false, () -> this.fn53("Transform"));
         this.field4.fn1(276.0F, 666.0F, 577.0F, 1.0F, 0.0F, this.intVal15);
         var18 = this.field1.fn416();
      }

      if (var1 == 0) {
         if (var18 == null) {
            return;
         }

         var18 = this.field1.fn416();
      }

      ModuleHelper77 var10 = var18.fn458();
      this.fn1(279.0F, 697.0F, "Layer " + (this.field1.fn416().intVal3 + 1) + "   /   " + var10.str1, 13.0F, this.intVal10, 203.0F);
      this.fn1(483.0F, 682.0F, 86.0F, var10.flag1 ? "Visible" : "Hidden", var10.flag1, () -> this.field1.fn4("Eye", ""));
      this.fn1(576.0F, 682.0F, 80.0F, var10.flag2 ? "Locked" : "Lock", var10.flag2, () -> this.field1.fn4("Lock", ""));
      this.fn1(663.0F, 682.0F, 92.0F, "+ Layer", false, () -> this.field1.fn4("New", ""));
      this.fn1(762.0F, 682.0F, 91.0F, "Layers", false, () -> this.fn53("Layers"));
   }

   public boolean fn1(ModuleHelper86 var1) {
      int var2 = ClassicClickGuiScreen.fn366();
      int var10000 = ((this.fn7(346.0F, 160.0F, 490.0F, 450.0F)) ? 1 : 0);
      if (var2 != 0) {
         if (var10000 == 0) {
            return false;
         }

         var10000 = this.intVal17;
      }

      if (var2 != 0) {
         if (var10000 < 0) {
            return false;
         }

         var10000 = this.intVal18;
      }

      if (var2 != 0) {
         if (var10000 < 0) {
            return false;
         }

         var10000 = this.intVal17;
      }

      int var10001 = var1.intVal1;
      if (var2 != 0) {
         if (var10000 >= var1.intVal1) {
            return false;
         }

         var10000 = this.intVal18;
         if (var2 == 0) {
            return (this.intVal18 != 0);
         }

         var10001 = var1.intVal2;
      }

      return var10000 < var10001;
   }

   public void fn1(float var1, float var2, float var3, float var4, int var5) {
      this.field4.fn1(var1, var2, var3, 1.4F, 0.0F, var5);
      this.field4.fn1(var1, var2 + var4 - 1.4F, var3, 1.4F, 0.0F, var5);
      this.field4.fn1(var1, var2, 1.4F, var4, 0.0F, var5);
      this.field4.fn1(var1 + var3 - 1.4F, var2, 1.4F, var4, 0.0F, var5);
   }

   public void fn472() {
      BlockTextureAtlas var12 = null;
      int var19 = 0;
      int var10000 = ClassicClickGuiScreen.fn365();
      this.fn1(905.0F, 104.0F, "Preview", 16.0F, this.intVal10, 85.0F);
      int var1 = var10000;
      this.fn1(994.0F, 88.0F, 119.0F, this.arr3[this.field2.intVal3], false, () -> {
         this.field2.intVal3 = (this.field2.intVal3 + 1) % 5;
         this.field2.flag1 = true;
      });
      int var2 = this.field8.mcObj1().method_9595().method_11662().size();
      this.fn1(1120.0F, 88.0F, 122.0F, "State " + (this.intVal1 + 1) + "/" + var2, false, () -> this.fn1(this.field8, (this.intVal1 + 1) % var2));
      this.field4.fn1(905.0F, 122.0F, 332.0F, 207.0F, 10.0F, this.intVal14);
      int var11 = ((this.field2.flag1) ? 1 : 0);
      if (var1 == 0) {
         if (this.field2.flag1) {
            Function var15;
            label153: {
               var12 = this.field2;
               ModuleHelper88 var10001 = this;
               if (var1 == 0) {
                  if (this.flag4) {
                     var15 = this.field1.map1::get;
                     break label153;
                  }

                  var10001 = this;
               }

               var15 = (Function<String, ?>)this.field1::fn43;
            }

            var12.fn1(var15);
            this.fn1("#preview", 480, 300, this.field2.arr1);
         }

         this.fn1("#preview", 905.0F, 122.0F, 332.0F, 207.0F, 9.0F);
         var11 = ((this.field2.list1.isEmpty()) ? 1 : 0);
      }

      if (var1 == 0) {
         if (var11 != 0) {
            this.fn1(932.0F, 220.0F, "No baked geometry for this state", 13.0F, this.intVal11, 280.0F);
         }

         var11 = 0;
      }

      int var3 = var11;
      Iterator var4 = List.of(
            class_2350.field_11036, class_2350.field_11033, class_2350.field_11043, class_2350.field_11035, class_2350.field_11034, class_2350.field_11039
         )
         .iterator();

      while (true) {
         if (var4.hasNext()) {
            class_2350 var5 = (class_2350)var4.next();
            List var6 = this.field2.map1.getOrDefault(var5, List.of());
            String var7 = switch (var5) {
               case field_11036 -> "Top";
               case field_11033 -> "Base";
               default -> var5.name().substring(0, 1);
            };
            int var8;
            label139: {
               var8 = 905 + 46 * var3++;
               if (var1 == 0) {
                  if (!var6.isEmpty()) {
                     break label139;
                  }

                  this.fn1((float)(var8 + 7), 353.0F, var7, 11.0F, this.intVal11, 39.0F);
               }

               if (var1 == 0) {
                  continue;
               }
            }

            float var16;
            boolean var10005;
            var16 = (float)var8;
            var10005 = var6.contains(this.field1.str1);
            label132:
            if (var1 == 0) {
               if (!var10005) {
                  var10005 = Collections.disjoint(var6, this.field1.field3);
                  if (var1 != 0) {
                     break label132;
                  }

                  if (var10005) {
                     var10005 = false;
                     break label132;
                  }
               }

               var10005 = true;
            }

            this.fn1(var16, 338.0F, 43.0F, var7, var10005, () -> this.fn52((String)var6.get((var6.indexOf(this.field1.str1) + 1) % var6.size())));
            if (var1 == 0) {
               continue;
            }
         }

         boolean var21 = this.field1.field3.isEmpty();
         if (var1 == 0) {
            var21 = !var21;
         }

         this.fn1(1182.0F, 338.0F, 55.0F, "All", var21, () -> {
            int var1x = ClassicClickGuiScreen.fn366();
            LinkedHashSet var10000x = this.field1.field3;
            if (var1x != 0) {
               if (this.field1.field3.isEmpty()) {
                  this.field1.field3.addAll(this.field2.list2);
                  if (var1x != 0) {
                     return;
                  }
               }

               var10000x = this.field1.field3;
            }

            var10000x.clear();
         });
         var11 = this.map3.getOrDefault(this.field1.str1, List.of()).size();
         break;
      }

      String var17;
      label119: {
         int var9 = var11;
         int var10004 = ((this.field1.field3.isEmpty()) ? 1 : 0);
         if (var1 == 0) {
            if (var10004 != 0) {
               var17 = "Shared by " + var9 + " block" + (var9 == 1 ? "" : "s");
               break label119;
            }

            var10004 = this.field1.field3.size();
         }

         var17 = "Syncing " + var10004 + " textures";
      }

      ModuleHelper86[] var10;
      label113: {
         byte var22;
         label112: {
            label164: {
               this.fn1(905.0F, 375.0F, 213.0F, var17, false, () -> this.fn53("Textures"));
               var10 = this.map2.get(this.field1.str1);
               ModuleHelper86[] var18 = var10;
               if (var1 == 0) {
                  if (var10 == null) {
                     break label164;
                  }

                  var18 = var10;
               }

               var19 = var18.length;
               var22 = 1;
               if (var1 != 0) {
                  break label112;
               }

               if (var19 > 1) {
                  var19 = this.intVal8;
                  var22 = 1;
                  break label112;
               }
            }

            var17 = "Reset view";
            break label113;
         }

         var17 = "Frame " + (var19 + var22);
      }

      this.fn1(1125.0F, 375.0F, 112.0F, var17, false, () -> {
         int var2x = ClassicClickGuiScreen.fn366();
         if (var2x != 0) {
            label32:
            if (var10 != null) {
               ModuleHelper88 var3x;
               label46: {
                  int var10000x = var10.length;
                  if (var2x != 0) {
                     if (var10000x == 1) {
                        break label32;
                     }

                     this.intVal8 = (this.intVal8 + 1) % var10.length;
                     this.field1.map1.put(this.field1.str1, var10[this.intVal8]);
                     this.longVal2 = -1L;
                     var3x = this;
                     if (var2x == 0) {
                        break label46;
                     }

                     var10000x = ((this.field1.field2.map1.containsKey(this.field1.str1)) ? 1 : 0);
                  }

                  if (var10000x != 0) {
                     this.flag4 = true;
                  }

                  var3x = this;
               }

               var3x.str5 = "Viewing source frame " + (this.intVal8 + 1) + "  /  Restore original to edit this frame";
               return;
            }

            this.field2.fn441();
         }
      });
   }

   public void fn50(int var1) {
      this.field1.fn44(var1);
      float[] var2 = Color.RGBtoHSB(var1 >> 16 & 0xFF, var1 >> 8 & 0xFF, var1 & 0xFF, null);
      this.floatVal14 = var2[0];
      this.floatVal15 = var2[1];
      this.floatVal16 = var2[2];
   }

   public void fn473() {
      ModuleHelper88 var2;
      label57: {
         int var1 = ClassicClickGuiScreen.fn365();
         int var10000 = this.intVal19;
         if (var1 == 0) {
            switch (this.intVal19) {
               case 4:
                  this.field1.intVal3 = 1 + Math.round(15.0F * fn46((this.floatVal4 - 280.0F) / 112.0F));
                  if (var1 == 0) {
                     break;
                  }
               case 5:
                  this.field1.intVal4 = Math.round(255.0F * fn46((this.floatVal4 - 413.0F) / 106.0F));
                  if (var1 == 0) {
                     break;
                  }
               case 6:
                  this.floatVal15 = fn46((this.floatVal4 - 905.0F) / 242.0F);
                  this.floatVal16 = 1.0F - fn46((this.floatVal5 - 452.0F) / 108.0F);
                  if (var1 == 0) {
                     break;
                  }
               case 7:
                  this.floatVal14 = fn46((this.floatVal5 - 452.0F) / 108.0F);
                  if (var1 == 0) {
                     break;
                  }
               case 8:
                  this.field1.intVal1 = fn23(this.field1.intVal1, Math.round(255.0F * fn46((this.floatVal4 - 905.0F) / 270.0F)));
            }

            var2 = this;
            if (var1 != 0) {
               break label57;
            }

            var10000 = this.intVal19;
         }

         if (var10000 != 6) {
            var2 = this;
            if (var1 != 0) {
               break label57;
            }

            if (this.intVal19 != 7) {
               return;
            }
         }

         var2 = this;
      }

      var2.field1.intVal1 = fn23(Color.HSBtoRGB(this.floatVal14, this.floatVal15, this.floatVal16), this.field1.intVal1 >>> 24);
   }

   public List<Integer> fn474() {
      int var1 = ClassicClickGuiScreen.fn366();
      int var10000 = this.intVal5;
      if (var1 != 0) {
         if (this.intVal5 == 0) {
            return this.field1.list1;
         }

         var10000 = this.intVal5;
      }

      byte var10001 = 1;
      if (var1 != 0) {
         if (var10000 == 1) {
            return this.field1.list2;
         }

         var10000 = this.intVal5;
         var10001 = 2;
      }

      if (var1 != 0) {
         if (var10000 == var10001) {
            return this.list7;
         }

         if (var1 == 0) {
            return this.list7;
         }

         var10000 = this.intVal5;
         var10001 = 8;
      }

      return var10000 < var10001
         ? Arrays.stream(arr5[this.intVal5 - 3]).boxed().toList()
         : new ArrayList<List<Integer>>(this.field1.map2.values()).get(this.intVal5 - 8);
   }

   public void fn475() {
      Object var12 = null;
      String var13 = null;
      int var2 = this.field1.intVal1;
      this.fn1(905.0F, 430.0F, "Color", 16.0F, this.intVal10, 88.0F);
      this.fn1(
         984.0F,
         415.0F,
         130.0F,
         String.format("#%08X", Integer.rotateLeft(var2, 8)),
         false,
         () -> this.fn1("HEX  /  RRGGBBAA", String.format("%08X", Integer.rotateLeft(this.field1.intVal1, 8)), var1x -> {
               int var10000x = ClassicClickGuiScreen.fn365();
               var1x = var1x.replace("#", "");
               int var2x = var10000x;
               if (!var1x.matches("[0-9A-Fa-f]{6}([0-9A-Fa-f]{2})?")) {
                  throw new IllegalArgumentException("Expected 6 or 8 hex digits");
               } else {
                  String var10001x = var1x;
                  if (var2x == 0) {
                     var10001x = var1x.length() == 6 ? var1x + "ff" : var1x;
                  }

                  this.fn50(Integer.rotateRight(Integer.parseUnsignedInt(var10001x, 16), 8));
                  this.fn476();
               }
            })
      );
      int var10000 = ClassicClickGuiScreen.fn366();
      this.fn1(
         1121.0F,
         415.0F,
         116.0F,
         "RGB / RGBA",
         false,
         () -> this.fn1(
               "RGB or RGBA", String.join(", ", (var2 >> 16 & 0xFF) + "", (var2 >> 8 & 0xFF) + "", (var2 & 0xFF) + "", (var2 >>> 24) + ""), var1xx -> {
                  int[] var3x;
                  label25: {
                     int var10000x = ClassicClickGuiScreen.fn366();
                     var3x = Arrays.stream(var1xx.split("[, ]+")).mapToInt(Integer::parseInt).toArray();
                     int var2x = var10000x;
                     var10000x = var3x.length;
                     byte var10001x = 3;
                     if (var2x != 0) {
                        if (var10000x == 3) {
                           break label25;
                        }

                        var10000x = var3x.length;
                        var10001x = 4;
                     }

                     if (var10000x != var10001x) {
                        throw new IllegalArgumentException("Use three or four values from 0 to 255");
                     }
                  }

                  this.fn50(new Color(var3x[0], var3x[1], var3x[2], var3x.length == 4 ? var3x[3] : 255).getRGB());
                  this.fn476();
               }
            )
      );
      this.field4.fn1(905.0F, 452.0F, 242.0F, 108.0F, -1, Color.HSBtoRGB(this.floatVal14, 1.0F, 1.0F), false);
      this.field4.fn1(905.0F, 452.0F, 242.0F, 108.0F, 0, -16777216, true);
      this.fn1(901.0F + this.floatVal15 * 242.0F, 448.0F + (1.0F - this.floatVal16) * 108.0F, 8.0F, 8.0F, -16777216);
      this.fn1(902.0F + this.floatVal15 * 242.0F, 449.0F + (1.0F - this.floatVal16) * 108.0F, 6.0F, 6.0F, -1);
      int var3 = 0;
      int var1 = var10000;

      while (true) {
         if (var3 < 6) {
            this.field4
               .fn1(
                  1156.0F,
                  (float)(452 + var3 * 18),
                  19.0F,
                  18.3F,
                  Color.HSBtoRGB((float)var3 / 6.0F, 1.0F, 1.0F),
                  Color.HSBtoRGB((float)(var3 + 1) / 6.0F, 1.0F, 1.0F),
                  true
               );
            var3++;
            if (var1 == 0) {
               break;
            }

            if (var1 != 0) {
               continue;
            }
         }

         this.field4.fn1(1154.0F, 451.0F + this.floatVal14 * 108.0F, 23.0F, 3.0F, 1.0F, -1);
         this.field4.fn1(1186.0F, 452.0F, 51.0F, 50.0F, 6.0F, this.intVal14);
         this.field4.fn1(1186.0F, 452.0F, 51.0F, 50.0F, 6.0F, var2);
         this.field4.fn1(1186.0F, 510.0F, 51.0F, 50.0F, 6.0F, this.field1.intVal2);
         this.fn1(1186.0F, 510.0F, 51.0F, 50.0F, () -> this.fn50(this.field1.intVal2));
         this.field4.fn1(905.0F, 570.0F, 270.0F, 11.0F, 3.0F, this.intVal14);
         this.field4.fn1(905.0F, 570.0F, 270.0F, 11.0F, fn23(var2, 0), fn23(var2, 255), false);
         this.field4.fn1(903.0F + (float)((var2 >>> 24) * 270) / 255.0F, 567.0F, 4.0F, 17.0F, 2.0F, this.intVal10);
         this.fn1(1190.0F, 575.0F, Math.round((float)(var2 >>> 24) / 2.55F) + "%", 11.0F, this.intVal10, 55.0F);
         break;
      }

      var3 = 6;

      while (true) {
         if (var3 <= 8) {
            var12 = this;
            if (var1 == 0) {
               break;
            }

            float var19;
            float var10001;
            float var10002;
            label121: {
               var10001 = var3 == 7 ? 1156.0F : 905.0F;
               var10002 = var3 == 8 ? 565.0F : 452.0F;
               int var10003 = var3;
               byte var10004 = 6;
               if (var1 != 0) {
                  if (var3 == 6) {
                     var19 = 242.0F;
                     break label121;
                  }

                  var10003 = var3;
                  var10004 = 7;
               }

               var19 = var10003 == var10004 ? 19.0F : 270.0F;
            }

            int finalVar3 = var3;
            this.fn1(var10001, var10002, var19, var3 == 8 ? 22.0F : 108.0F, () -> {
               this.field1.intVal2 = this.field1.intVal1;
               this.intVal19 = finalVar3;
               this.fn473();
            });
            var3++;
            if (var1 != 0) {
               continue;
            }
         }

         var12 = this;
         break;
      }

      label110: {
         if (var1 != 0) {
            if (((ModuleHelper88)var12).intVal5 < 8) {
               var13 = this.arr4[this.intVal5];
               break label110;
            }

            var12 = new ArrayList(this.field1.map2.keySet()).get(this.intVal5 - 8);
         }

         var13 = (String)var12;
      }

      String var11 = var13;
      ModuleHelper88 var14 = this;
      float var16 = 905.0F;
      float var18 = 598.0F;
      float var20 = 126.0F;
      String var21 = var11;
      if (var1 != 0) {
         this.fn1(905.0F, 598.0F, 126.0F, var11, false, () -> this.intVal5 = (this.intVal5 + 1) % (8 + this.field1.map2.size()));
         var14 = this;
         var16 = 1038.0F;
         var18 = 598.0F;
         var20 = 93.0F;
         var21 = this.field1.list2.contains(var2) ? "Starred" : "Favorite";
      }

      var14.fn1(var16, var18, var20, var21, this.field1.list2.contains(var2), () -> {
         int var10000x = ClassicClickGuiScreen.fn366();
         fn1(this.field1.list2, Integer.valueOf(var2));
         int var2x = var10000x;
         if (var2x != 0 && this.field1.list2.size() > 24) {
            this.field1.list2.removeFirst();
         }
      });
      this.fn1(1138.0F, 598.0F, 99.0F, "Save set", false, () -> {
         int var10000x = ClassicClickGuiScreen.fn365();
         ArrayList var2x = new ArrayList<>(this.fn474());
         int var1x = var10000x;
         if (var1x == 0) {
            if (var2x.isEmpty()) {
               var2x.add(this.field1.intVal1);
            }

            this.fn1("Save palette", "", var2xx -> {
               this.field1.map2.put(this.fn54(var2xx), var2x);
               this.fn464();
               this.fn476();
            });
         }
      });
      int var4 = 0;
      Iterator var5 = this.fn474().iterator();

      while (true) {
         if (var5.hasNext()) {
            int var6 = (Integer)var5.next();
            int var7 = 905 + var4 % 12 * 28;
            int var8 = 639 + var4 / 12 * 29;
            this.field4.fn1((float)var7, (float)var8, 24.0F, 24.0F, 5.0F, var6);
            var10000 = var6;
            if (var1 == 0) {
               break;
            }

            int var17 = var2;
            if (var1 != 0) {
               if (var6 == var2) {
                  this.fn1((float)var7, (float)var8, 24.0F, 24.0F, this.intVal10);
               }

               this.fn1((float)var7, (float)var8, 24.0F, 24.0F, () -> this.fn50(var6));
               var10000 = ++var4;
               var17 = 24;
            }

            if (var10000 != var17 && var1 != 0) {
               continue;
            }
         }

         var10000 = var4;
         break;
      }

      if (var10000 == 0) {
         this.fn1(906.0F, 655.0F, "Use a color to add it here", 12.0F, this.intVal11, 302.0F);
      }

      this.fn1(905.0F, 710.0F, "Right drag to rotate    /    Middle drag to pan", 11.0F, this.intVal11, 345.0F);
      if (Module.fn277() == null) {
         ClassicClickGuiScreen.fn41(++var1);
      }
   }

   public void fn53(String var1) {
      this.str2 = var1;
      this.longVal7 = this.longVal5;
      this.str4 = "";
      this.intVal19 = 0;
   }

   public void fn476() {
      this.fn53("");
   }

   public void fn1(String var1, String var2, Consumer<String> var3) {
      this.fn53("Input");
      this.str4 = "input";
      this.str3 = var2;
      this.str12 = var1;
      this.field13 = var3;
   }

   public String fn54(String var1) {
      int var10000 = ClassicClickGuiScreen.fn365();
      String var3 = TexturePackProject.fn46(var1);
      int var2 = var10000;
      var10000 = ((var3.equals(var1.strip())) ? 1 : 0);
      if (var2 == 0) {
         if (var10000 == 0) {
            throw new IllegalArgumentException("Use 1–48 letters, digits, spaces, dots, underscores or hyphens");
         }

         var10000 = var3.length();
      }

      if (var2 == 0) {
         if (var10000 > 48) {
            throw new IllegalArgumentException("Use 1–48 letters, digits, spaces, dots, underscores or hyphens");
         }

         if (var2 != 0) {
            return var3;
         }

         var10000 = ((var3.isEmpty()) ? 1 : 0);
      }

      if (var10000 != 0) {
         throw new IllegalArgumentException("Use 1–48 letters, digits, spaces, dots, underscores or hyphens");
      } else {
         return var3;
      }
   }

   public void fn477() {
      int var1 = ClassicClickGuiScreen.fn366();
      ModuleHelper88 var10000 = this;
      if (var1 != 0) {
         if (this.field1.field2.str1.equals("Untitled")) {
            this.fn1("Save project", "", var1x -> {
               this.field1.field2.str1 = this.fn54(var1x);
               this.field1.flag4 = true;
               this.field1.longVal1++;
               this.fn476();
               this.fn2((Runnable)(() -> {
               }));
            });
            if (var1 != 0) {
               return;
            }
         }

         var10000 = this;
      }

      var10000.fn2((Runnable)(() -> {
      }));
   }

   public void fn478() {
      Object var18 = null;
      this.intVal7 = 0;
      this.str5 = "Reading projects…";
      this.fn1(
         (Callable<Runnable>)(() -> {
            int var10000 = ClassicClickGuiScreen.fn366();
            Files.createDirectories(TexturePackProject.fn442());
            int var1 = var10000;
            ArrayList var2 = new ArrayList();
            DirectoryStream<Path> var3 = Files.newDirectoryStream(TexturePackProject.fn442(), "*.skc");
            Throwable var17 = null;

            try {
               for (Path var15 : var3) {
                  label91: {
                     TexturePackProject var6;
                     Object var18_l = null;
                     label90: {
                        label89: {
                           try {
                              var6 = TexturePackProject.fn13(var15);
                              if (var1 == 0) {
                                 return () -> {
                                    this.list5.clear();
                                    this.list5.addAll(var2);
                                    this.fn53("Projects");
                                    this.str5 = var2.size() + " saved projects";
                                 };
                              }

                              var18_l = var6.fn447();
                              if (var1 == 0) {
                                 break label90;
                              }

                              if (var18_l.equals(var15)) {
                                 break label89;
                              }
                           } catch (IOException var13) {
                              boolean var21 = false;
                              break label91;
                           }

                           if (var1 != 0) {
                              continue;
                           }
                        }

                        try {
                           var18_l = var6.map1.values().stream().findFirst().orElse(null);
                        } catch (Exception var12) {
                           boolean var22 = false;
                           break label91;
                        }
                     }

                     try {
                        ModuleHelper86 var7 = (ModuleHelper86)var18_l;
                        ModuleHelper86 var8 = var7 == null
                           ? null
                           : new ModuleHelper86(32, 32, TexturePackProject.fn1(var7.fn460(), var7.intVal1, var7.intVal2, 32, 32));
                        var2.add(
                           new ModuleRecord6(
                              var15,
                              var6.field2.toString(),
                              var6.str1,
                              var6.str2,
                              var6.longVal1,
                              Files.getLastModifiedTime(var15).toMillis(),
                              var6.map1.size(),
                              var8
                           )
                        );
                     } catch (IOException var11) {
                        boolean var23 = false;
                     }
                  }

                  if (var1 == 0) {
                     break;
                  }
               }
            } catch (Throwable var14) {
               label61: {
                  DirectoryStream var16 = var3;
                  if (var1 != 0) {
                     if (var3 == null) {
                        throw var14;
                     }

                     try {
                        var16 = var3;
                     } catch (Throwable var10) {
                        var17 = var10;
                        boolean var10001 = false;
                        break label61;
                     }
                  }

                  try {
                     var16.close();
                     throw var14;
                  } catch (Throwable var9) {
                     var17 = var9;
                     boolean var20 = false;
                  }
               }

               Throwable var5 = var17;
               var14.addSuppressed(var5);
               throw var14;
            }

            DirectoryStream var19 = var3;
            if (var1 != 0) {
               if (var3 == null) {
                  return () -> {
                     this.list5.clear();
                     this.list5.addAll(var2);
                     this.fn53("Projects");
                     this.str5 = var2.size() + " saved projects";
                  };
               }

               var19 = var3;
            }

            var19.close();
            return () -> {
               this.list5.clear();
               this.list5.addAll(var2);
               this.fn53("Projects");
               this.str5 = var2.size() + " saved projects";
            };
         })
      );
   }

   public void fn1(ModuleRecord6 var1, boolean var2) {
      this.fn3((Runnable)(() -> this.fn1((Callable<Runnable>)(() -> {
            int var10000 = ClassicClickGuiScreen.fn365();
            TexturePackProject var4 = TexturePackProject.fn13(var1.field1());
            int var3 = var10000;
            if (var3 == 0) {
               if (!var2) {
                  return () -> {
                     this.fn2(var4);
                     this.fn464();
                     this.str5 = "Opened " + var4.str1;
                  };
               }

               var4.field2 = UUID.randomUUID();
               var4.str1 = var4.str1.substring(0, Math.min(42, var4.str1.length())) + " copy";
               var4.longVal1 = System.currentTimeMillis();
            }

            var4.fn448();
            return () -> {
               this.fn2(var4);
               this.fn464();
               this.str5 = "Opened " + var4.str1;
            };
         }))));
   }

   public String fn4(long var1) {
      return Instant.ofEpochMilli(var1).atZone(ZoneId.systemDefault()).toLocalDate().toString();
   }

   public void fn479() {
      String var3x = null;
      int var5x = 0;
      int var1;
      String var11;
      label79: {
         var1 = ClassicClickGuiScreen.fn366();
         ModuleHelper88 var10004 = this;
         if (var1 != 0) {
            if (this.str9.isEmpty()) {
               var11 = "Search projects";
               break label79;
            }

            var10004 = this;
         }

         var11 = var10004.str9;
      }

      this.fn1(361.0F, 207.0F, 222.0F, var11, this.str4.equals("projects"), () -> this.str4 = "projects");
      List var2 = List.of("All", "Recent", "Imported", "Active", "Favorites");
      this.fn1(593.0F, 207.0F, 136.0F, this.str10, false, () -> {
         this.str10 = (String)var2.get((var2.indexOf(this.str10) + 1) % var2.size());
         this.intVal7 = 0;
      });
      this.fn1(739.0F, 207.0F, 179.0F, List.of("Last modified", "Name", "Created").get(this.intVal9), false, () -> this.intVal9 = (this.intVal9 + 1) % 3);

      Comparator var3 = switch (this.intVal9) {
         case 0 -> Comparator.comparingLong(ModuleRecord6::longVal2).reversed();
         case 1 -> Comparator.comparing(ModuleRecord6::str2);
         default -> Comparator.comparingLong(ModuleRecord6::longVal1).reversed();
      };
      ModuleHelper88 var8 = this;
      if (var1 != 0) {
         if (this.str10.equals("Recent")) {
            var3 = Comparator.<ModuleRecord6>comparingLong(var1x -> Long.parseLong(this.field7.getProperty("visit." + var1x.str1(), "0"))).reversed();
         }

         var8 = this;
      }

      List var4 = var8.list5.stream().filter(var1x -> {
         int var2x = ClassicClickGuiScreen.fn366();
         String var10000 = var1x.str2().toLowerCase(Locale.ROOT);
         if (var2x != 0) {
            if (!var10000.contains(this.str9.toLowerCase(Locale.ROOT))) {
               return false;
            }

            var10000 = this.str10;
         }

         String var3x_l = var10000;
         byte var4x = -1;
         int var5x_l = var3x_l.hashCode();
         label100:
         if (var2x != 0) {
            switch (var5x_l) {
               case -357724380:
                  var5x_l = ((var3x_l.equals("Imported")) ? 1 : 0);
                  if (var2x == 0) {
                     break label100;
                  }

                  if (var5x_l == 0) {
                     break;
                  }

                  var4x = 0;
                  if (var2x != 0) {
                     break;
                  }
               case 218729015:
                  var5x_l = ((var3x_l.equals("Favorites")) ? 1 : 0);
                  if (var2x == 0) {
                     break label100;
                  }

                  if (var5x_l == 0) {
                     break;
                  }

                  var4x = 1;
                  if (var2x != 0) {
                     break;
                  }
               case 1955883814:
                  var5x_l = ((var3x_l.equals("Active")) ? 1 : 0);
                  if (var2x == 0) {
                     break label100;
                  }

                  if (var5x_l == 0) {
                     break;
                  }

                  var4x = 2;
                  if (var2x != 0) {
                     break;
                  }
               case -1851051397:
                  var5x_l = ((var3x_l.equals("Recent")) ? 1 : 0);
                  if (var2x == 0) {
                     break label100;
                  }

                  if (var5x_l != 0) {
                     var4x = 3;
                  }
            }

            var5x_l = var4x;
         }

         if (var2x != 0) {
            switch (var5x_l) {
               case 0:
                  var5x_l = ((this.set4.contains(var1x.str1())) ? 1 : 0);
                  break;
               case 1:
                  if (this.set3.contains(var1x.str1())) {
                     return true;
                  }

                  return false;
               case 2:
                  if (var1x.str1().equals(this.str7)) {
                     return true;
                  }

                  return false;
               case 3:
                  if (this.field7.containsKey("visit." + var1x.str1())) {
                     return true;
                  }

                  return false;
               default:
                  return true;
            }
         }

         return var5x_l != 0;
      }).sorted(var3).toList();
      this.intVal7 = Math.clamp((long)this.intVal7, 0, Math.max(0, var4.size() - 5));
      byte var9 = (byte)((var4.isEmpty()) ? 1 : 0);
      if (var1 != 0) {
         if (var9 != 0) {
            this.fn1(365.0F, 305.0F, "No matching projects", 15.0F, this.intVal11, 470.0F);
         }

         var9 = 0;
      }

      int var5 = var9;

      while (true) {
         if (var5 < 5) {
            var8 = this;
            if (var1 == 0 || var1 == 0) {
               break;
            }

            if (this.intVal7 + var5 < var4.size()) {
               ModuleRecord6 var6 = (ModuleRecord6)var4.get(this.intVal7 + var5);
               int var7 = 251 + var5 * 61;
               this.fn1("p" + var6.str1() + var6.longVal2(), var6.field2(), 361.0F, (float)var7, 47.0F);
               float var10002 = (float)(var7 + 11);
               var11 = var6.str1();
               if (var1 != 0) {
                  var11 = var6.str1().equals(this.str7) ? "   /   Active" : "";
               }

               this.fn1(422.0F, var10002, var6.str2() + var11, 14.0F, this.intVal10, 217.0F);
               this.fn1(
                  422.0F,
                  (float)(var7 + 33),
                  this.fn4(var6.longVal1()) + "   /   " + this.fn4(var6.longVal2()) + "   /   " + var6.intVal1(),
                  11.0F,
                  this.intVal11,
                  242.0F
               );
               this.fn1(656.0F, (float)(var7 + 7), 36.0F, "*", this.set3.contains(var6.str1()), () -> fn1(this.set3, var6.str1()));
               this.fn1(697.0F, (float)(var7 + 7), 62.0F, "Open", false, () -> this.fn1(var6, false));
               this.fn1(764.0F, (float)(var7 + 7), 65.0F, "Copy", false, () -> this.fn1(var6, true));
               this.fn1(834.0F, (float)(var7 + 7), 84.0F, "Delete", false, () -> {
                  int var2x = ClassicClickGuiScreen.fn366();
                  boolean var10000 = var6.str1().equals(this.str7);
                  if (var2x != 0) {
                     if (var10000) {
                        this.str5 = "Deactivate this pack first";
                        return;
                     }

                     var10000 = var6.str1().equals(this.field1.field2.field2.toString());
                  }

                  label37: {
                     label36: {
                        if (var2x != 0) {
                           if (!var10000) {
                              break label36;
                           }

                           if (var2x == 0) {
                              break label37;
                           }

                           var10000 = this.field1.flag4;
                        }

                        if (var10000) {
                           this.str5 = "Save your changes first";
                           return;
                        }
                     }

                  }

                  this.fn1("Delete " + var6.str2() + "?", (Runnable)(() -> this.fn1((Callable<Runnable>)(() -> {
                        Files.deleteIfExists(var6.field1());
                        return () -> {
                           int var2xx = ClassicClickGuiScreen.fn365();
                           if (var2xx == 0) {
                              if (var6.str1().equals(this.field1.field2.field2.toString())) {
                                 TexturePackProject var3xx = new TexturePackProject();
                                 var3xx.str2 = this.fn462();
                                 this.fn2(var3xx);
                              }

                              this.fn478();
                           }
                        };
                     }))));
               });
               var5++;
               if (var1 != 0) {
                  continue;
               }
            }
         }

         this.fn1(362.0F, 592.0F, "Created   /   Modified   /   Texture count", 12.0F, this.intVal11, 319.0F);
         var8 = this;
         break;
      }

      var8.fn1(691.0F, 575.0F, 227.0F, "Rename current project", false, () -> this.fn1("Rename project", this.field1.field2.str1, var1x -> {
            this.field1.field2.str1 = this.fn54(var1x);
            this.field1.flag4 = true;
            this.field1.longVal1++;
            this.fn476();
            this.fn2((Runnable)(() -> {
            }));
         }));
   }

   public void fn55(String var1) {
      int var2 = ClassicClickGuiScreen.fn365();
      if (var2 == 0) {
         if (!ShareClient.fn31(var1)) {
            throw new IllegalArgumentException("Expected SKC_ and ten alphanumeric characters");
         }

         this.str5 = "Downloading pack…";
         this.fn1((Callable<Runnable>)(() -> {
            byte[] var2x = ShareClient.fn1(this.str6, "GET", var1, null);
            TexturePackProject var3 = TexturePackProject.fn3(var2x);
            return () -> {
               this.field11 = var3;
               this.longVal10 = (long)var2x.length;
               this.fn53("Import");
               this.str5 = "Verified download  /  Preview before importing";
            };
         }));
      }
   }

   public String fn480() {
      return this.str6 + "|" + this.field1.field2.field2;
   }

   public void fn481() {
      ModuleHelper88 var6 = null;
      int var10000 = ClassicClickGuiScreen.fn365();
      boolean var2 = this.str2.equals("Share");
      int var1 = var10000;
      TexturePackProject var3 = var2 ? this.field1.field2 : this.field11;
      if (var1 == 0) {
         if (var3 != null) {
            if (var2) {
               this.longVal10 = (long)var3.fn444();
            }

            ModuleHelper86 var4 = (ModuleHelper86)var3.map1.values().stream().findFirst().orElse(null);
            if (var1 == 0) {
               if (var4 != null) {
                  label107: {
                     label106: {
                        ModuleHelper88 var5 = this;
                        if (var1 == 0) {
                           if (this.field9 == var4) {
                              var6 = this;
                              if (var1 != 0) {
                                 break label107;
                              }

                              if (this.longVal14 == this.field1.longVal1) {
                                 break label106;
                              }
                           }

                           this.field9 = var4;
                           this.longVal14 = this.field1.longVal1;
                           var5 = this;
                        }

                        var5.fn1("#thumb", var4.intVal1, var4.intVal2, var4.fn460());
                     }

                     var6 = this;
                  }

                  var6.fn1("#thumb", 365.0F, 221.0F, 117.0F, 117.0F, 12.0F);
               }

               this.fn1(505.0F, 242.0F, var3.str1, 19.0F, this.intVal10, 407.0F);
               this.fn1(505.0F, 274.0F, "By " + var3.str2 + "    /    " + this.fn4(var3.longVal1), 14.0F, this.intVal11, 405.0F);
               this.fn1(505.0F, 309.0F, var3.map1.size() + " textures    /    " + this.longVal10 + " bytes", 13.0F, this.intVal11, 401.0F);
               this.fn1(365.0F, 377.0F, "Server    /    " + this.str6, 13.0F, this.intVal11, 545.0F);
            }

            label94: {
               if (var1 == 0) {
                  if (var2) {
                     String var8;
                     label89: {
                        ModuleHelper88 var10003 = this;
                        if (var1 == 0) {
                           if (this.str8.isEmpty()) {
                              var8 = "Anyone with the code can download this snapshot.";
                              break label89;
                           }

                           var10003 = this;
                        }

                        var8 = var10003.str8;
                     }

                     this.fn1(365.0F, 430.0F, var8, this.str8.isEmpty() ? 15.0F : 25.0F, this.intVal12, 535.0F);
                     ModuleHelper88 var7 = this;
                     if (var1 == 0) {
                        if (this.str8.isEmpty()) {
                           this.fn1(365.0F, 493.0F, 178.0F, "Upload snapshot", true, this::fn482);
                           if (var1 == 0) {
                              break label94;
                           }
                        }

                        this.fn1(365.0F, 493.0F, 153.0F, "Copy code", true, () -> {
                           this.field_22787.field_1774.method_1455(this.str8);
                           this.str5 = "Copied";
                        });
                        var7 = this;
                     }

                     var7.fn1(531.0F, 493.0F, 158.0F, "Revoke code", false, () -> this.fn1("Revoke this share code?", this::fn483));
                     if (var1 == 0) {
                        break label94;
                     }
                  }

                  this.fn1(365.0F, 427.0F, "Import a local copy. Creator names are self-reported.", 14.0F, this.intVal10, 545.0F);
                  this.fn1(365.0F, 493.0F, 155.0F, "Import", true, () -> this.fn3(this::fn484));
               }

               this.fn1(529.0F, 493.0F, 129.0F, "Cancel", false, this::fn476);
            }

            this.fn1(365.0F, 590.0F, this.str5, 12.0F, this.intVal11, 543.0F);
            return;
         }

         this.fn476();
      }
   }

   public void fn482() {
      int var1 = ClassicClickGuiScreen.fn365();
      TexturePackProject var10000 = this.field1.field2;
      if (var1 == 0) {
         if (this.field1.field2.map1.isEmpty()) {
            this.str5 = "Paint a texture first";
            return;
         }

         var10000 = this.field1.field2.fn443();
      }

      TexturePackProject var2 = var10000;
      this.str5 = "Uploading snapshot…";
      this.fn1((Callable<Runnable>)(() -> {
         byte[] var2x = var2.fn446();
         String var3 = new String(ShareClient.fn1(this.str6, "POST", "", var2x), StandardCharsets.US_ASCII).strip();
         TexturePackProject.fn14(ShareClient.fn31(var3));
         return () -> {
            this.str8 = var3;
            this.longVal10 = (long)var2x.length;
            this.map4.put(this.fn480(), var3);
            this.fn464();
            this.fn467();
            this.str5 = "Shared snapshot. Revoke before uploading a new version.";
         };
      }));
   }

   public void fn483() {
      this.str5 = "Revoking…";
      this.fn1((Callable<Runnable>)(() -> {
         ShareClient.fn1(this.str6, "DELETE", this.str8, null);
         return () -> {
            this.str8 = "";
            this.map4.remove(this.fn480());
            this.fn464();
            this.fn53("Share");
            this.str5 = "Code revoked";
         };
      }));
   }

   public void fn484() {
      TexturePackProject var1 = this.field11.fn443();
      var1.field2 = UUID.randomUUID();
      this.fn1((Callable<Runnable>)(() -> {
         var1.fn448();
         return () -> {
            this.set4.add(var1.field2.toString());
            this.fn2(var1);
            this.fn464();
            this.fn467();
            this.str5 = "Imported " + var1.str1 + "  /  Apply in game when ready";
         };
      }));
   }

   public void fn485() {
      ModuleHelper88 var26 = null;
      float var30 = 0.0F;
      int var1;
      String var29;
      label338: {
         this.list6.clear();
         this.field4.fn1(0.0F, 0.0F, 1280.0F, 780.0F, this.field5.floatVal7, -1728053248);
         NanoVG.nvgSave(this.longVal1);
         NanoVG.nvgTranslate(this.longVal1, 0.0F, 9.0F * (1.0F - this.fn3(this.longVal7)));
         int var10000 = ClassicClickGuiScreen.fn366();
         this.field4.fn1(335.0F, 136.0F, 610.0F, 493.0F, 17.0F, this.intVal14);
         var1 = var10000;
         this.fn5(336, 137, 608, 491);
         ModuleHelper88 var10003 = this;
         if (var1 != 0) {
            if (this.str2.equals("Input")) {
               var29 = this.str12;
               break label338;
            }

            var10003 = this;
         }

         var29 = var10003.str2;
      }

      int var24;
      this.fn1(360.0F, 171.0F, var29, 21.0F, this.intVal10, 460.0F);
      this.fn1(847.0F, 155.0F, 73.0F, "Back", false, this::fn476);
      String var2 = this.str2;
      byte var3 = -1;
      var24 = var2.hashCode();
      label332:
      if (var1 != 0) {
         switch (var24) {
            case 70805418:
               var24 = ((var2.equals("Input")) ? 1 : 0);
               if (var1 == 0) {
                  break label332;
               }

               if (var24 == 0) {
                  break;
               }

               var3 = 0;
               if (var1 != 0) {
                  break;
               }
            case -1679196512:
               var24 = ((var2.equals("Confirm")) ? 1 : 0);
               if (var1 == 0) {
                  break label332;
               }

               if (var24 == 0) {
                  break;
               }

               var3 = 1;
               if (var1 != 0) {
                  break;
               }
            case -934052710:
               var24 = ((var2.equals("Projects")) ? 1 : 0);
               if (var1 == 0) {
                  break label332;
               }

               if (var24 == 0) {
                  break;
               }

               var3 = 2;
               if (var1 != 0) {
                  break;
               }
            case -2100928571:
               var24 = ((var2.equals("Import")) ? 1 : 0);
               if (var1 == 0) {
                  break label332;
               }

               if (var24 == 0) {
                  break;
               }

               var3 = 3;
               if (var1 != 0) {
                  break;
               }
            case 79847359:
               var24 = ((var2.equals("Share")) ? 1 : 0);
               if (var1 == 0) {
                  break label332;
               }

               if (var24 == 0) {
                  break;
               }

               var3 = 4;
               if (var1 != 0) {
                  break;
               }
            case 1499275331:
               var24 = ((var2.equals("Settings")) ? 1 : 0);
               if (var1 == 0) {
                  break label332;
               }

               if (var24 == 0) {
                  break;
               }

               var3 = 5;
               if (var1 != 0) {
                  break;
               }
            case -1238332596:
               var24 = ((var2.equals("Transform")) ? 1 : 0);
               if (var1 == 0) {
                  break label332;
               }

               if (var24 == 0) {
                  break;
               }

               var3 = 6;
               if (var1 != 0) {
                  break;
               }
            case 393434316:
               var24 = ((var2.equals("Resolution")) ? 1 : 0);
               if (var1 == 0) {
                  break label332;
               }

               if (var24 == 0) {
                  break;
               }

               var3 = 7;
               if (var1 != 0) {
                  break;
               }
            case -938003752:
               var24 = ((var2.equals("Textures")) ? 1 : 0);
               if (var1 == 0) {
                  break label332;
               }

               if (var24 == 0) {
                  break;
               }

               var3 = 8;
               if (var1 != 0) {
                  break;
               }
            case -2025864862:
               var24 = ((var2.equals("Layers")) ? 1 : 0);
               if (var1 == 0) {
                  break label332;
               }

               if (var24 != 0) {
                  var3 = 9;
               }
         }

         var24 = var3;
      }

      label350: {
         label351: {
            switch (var24) {
               case 0:
                  this.fn1(361.0F, 284.0F, 554.0F, this.str3 + " |", true, () -> this.str4 = "input");
                  this.fn1(361.0F, 357.0F, 164.0F, "Continue", false, () -> this.field13.accept(this.str3.strip()));
                  this.fn1(361.0F, 430.0F, "Enter to confirm    /    Ctrl or Cmd + A to clear    /    Esc to cancel", 12.0F, this.intVal11, 552.0F);
                  this.fn1(361.0F, 503.0F, this.str5, 13.0F, this.intVal12, 544.0F);
                  if (var1 != 0) {
                     break label350;
                  }
               case 1:
                  this.fn1(365.0F, 289.0F, this.str11, 16.0F, this.intVal10, 542.0F);
                  this.fn1(365.0F, 356.0F, 148.0F, "Confirm", true, () -> {
                     this.fn476();
                     this.field12.run();
                  });
                  this.fn1(524.0F, 356.0F, 136.0F, "Cancel", false, this::fn476);
                  if (var1 != 0) {
                     break label350;
                  }
               case 2:
                  this.fn479();
                  if (var1 != 0) {
                     break label350;
                  }
               case 3:
               case 4:
                  this.fn481();
                  if (var1 != 0) {
                     break label350;
                  }
               case 5:
                  this.fn1(362.0F, 225.0F, "Sharing server", 13.0F, this.intVal11, 230.0F);
                  this.fn1(361.0F, 245.0F, 552.0F, this.str6, false, () -> this.fn1("Sharing server", this.str6, var1x -> {
                        this.str6 = ShareClient.fn32(var1x);
                        this.str8 = this.map4.getOrDefault(this.fn480(), "");
                        this.fn464();
                        this.fn53("Settings");
                     }));
                  this.fn1(361.0F, 305.0F, 266.0F, "History   /   " + this.field1.intVal5 + " MiB", false, () -> {
                     int var2x;
                     label17: {
                        int var1x = ClassicClickGuiScreen.fn365();
                        var2x = this.field1.intVal5;
                        short var10002 = 128;
                        if (var1x == 0) {
                           if (this.field1.intVal5 >= 128) {
                              var2x = 8;
                              break label17;
                           }

                           var2x = this.field1.intVal5;
                           var10002 = 2;
                        }

                        var2x *= var10002;
                     }

                     this.field1.intVal5 = var2x;
                     this.field1.fn418();
                  });
                  this.fn1(642.0F, 305.0F, 269.0F, "Reduced motion", this.flag8, () -> {
                     int var1x = ClassicClickGuiScreen.fn365();
                     boolean var10001x = this.flag8;
                     if (var1x == 0) {
                        var10001x = !this.flag8;
                     }

                     this.flag8 = var10001x;
                  });
                  this.fn1(361.0F, 349.0F, 266.0F, "Auto rotate", this.flag5, () -> {
                     int var1x = ClassicClickGuiScreen.fn365();
                     boolean var10001x = this.flag5;
                     if (var1x == 0) {
                        var10001x = !this.flag5;
                     }

                     this.flag5 = var10001x;
                  });
                  this.fn1(642.0F, 349.0F, 269.0F, "Interface sounds", this.flag7, () -> {
                     int var1x = ClassicClickGuiScreen.fn366();
                     boolean var10001x = this.flag7;
                     if (var1x != 0) {
                        var10001x = !this.flag7;
                     }

                     this.flag7 = var10001x;
                  });
                  this.fn1(362.0F, 438.0F, "B pencil    E erase    I pick    F fill    L line    M select    V move", 14.0F, this.intVal10, 545.0F);
                  this.fn1(362.0F, 479.0F, "Ctrl / Cmd + S save, Z undo, Y redo, C copy, V paste, D deselect", 13.0F, this.intVal11, 555.0F);
                  this.fn1(362.0F, 521.0F, "Scroll to zoom. Double-click the preview to center it.", 13.0F, this.intVal11, 545.0F);
                  this.fn1(362.0F, 562.0F, "Local server requires sharing/server.py. Use HTTPS for other players.", 12.0F, this.intVal11, 548.0F);
                  if (var1 != 0) {
                     break label350;
                  }
               case 6:
                  int var4 = 0;

                  label269: {
                     for (String var6 : List.of("Rotate", "Flip X", "Flip Y", "Clear", "Restore original", "Copy", "Paste", "Deselect", "Fit canvas")) {
                        this.fn1((float)(360 + var4 % 3 * 188), (float)(230 + var4 / 3 * 72), 177.0F, var6, false, () -> {
                           int var2x;
                           int var5;
                           var5 = ClassicClickGuiScreen.fn366();
                           this.fn476();
                           var2x = var5;
                           this.flag4 = false;
                           this.longVal2 = -1L;
                           byte var4x = -1;
                           var5 = var6.hashCode();
                           label98:
                           if (var2x != 0) {
                              switch (var5) {
                                 case 501406531:
                                    var5 = ((var6.equals("Restore original")) ? 1 : 0);
                                    if (var2x == 0) {
                                       break label98;
                                    }

                                    if (var5 == 0) {
                                       break;
                                    }

                                    var4x = 0;
                                    if (var2x != 0) {
                                       break;
                                    }
                                 case 2106261:
                                    var5 = ((var6.equals("Copy")) ? 1 : 0);
                                    if (var2x == 0) {
                                       break label98;
                                    }

                                    if (var5 == 0) {
                                       break;
                                    }

                                    var4x = 1;
                                    if (var2x != 0) {
                                       break;
                                    }
                                 case 76885619:
                                    var5 = ((var6.equals("Paste")) ? 1 : 0);
                                    if (var2x == 0) {
                                       break label98;
                                    }

                                    if (var5 == 0) {
                                       break;
                                    }

                                    var4x = 2;
                                    if (var2x != 0) {
                                       break;
                                    }
                                 case 1084522717:
                                    var5 = ((var6.equals("Deselect")) ? 1 : 0);
                                    if (var2x == 0) {
                                       break label98;
                                    }

                                    if (var5 == 0) {
                                       break;
                                    }

                                    var4x = 3;
                                    if (var2x != 0) {
                                       break;
                                    }
                                 case -110057369:
                                    var5 = ((var6.equals("Fit canvas")) ? 1 : 0);
                                    if (var2x == 0) {
                                       break label98;
                                    }

                                    if (var5 != 0) {
                                       var4x = 4;
                                    }
                              }

                              var5 = var4x;
                           }

                           switch (var5) {
                              case 0:
                                 this.fn1("Remove edits from the selected textures?", this.field1::fn422);
                                 if (var2x != 0) {
                                    break;
                                 }
                              case 1:
                                 this.field1.fn424();
                                 if (var2x != 0) {
                                    break;
                                 }
                              case 2:
                                 this.field1.fn12(0, 0);
                                 if (var2x != 0) {
                                    break;
                                 }
                              case 3:
                                 this.field1.flag3 = false;
                                 if (var2x != 0) {
                                    break;
                                 }
                              case 4:
                                 this.floatVal6 = 1.0F;
                                 this.floatVal7 = this.floatVal8 = 0.0F;
                                 if (var2x != 0) {
                                    break;
                                 }
                              default:
                                 this.field1.fn2(var6, 0);
                           }
                        });
                        var4++;
                        if (var1 == 0) {
                           break label269;
                        }

                        if (var1 == 0) {
                           break;
                        }
                     }

                     this.fn1(361.0F, 475.0F, "Rotate affects all layers. Flip and Clear affect the current layer.", 13.0F, this.intVal11, 552.0F);
                  }

                  if (var1 != 0) {
                     break label350;
                  }
               case 7:
                  this.fn1(361.0F, 232.0F, "Nearest-neighbor scaling   /   All layers", 15.0F, this.intVal11, 550.0F);
                  int var11 = 0;

                  for (int var20 : List.of(fn16(15491, 5835831920839904215L), 32, 64, 128, 256)) {
                     this.fn1((float)(361 + var11++ * 111), 297.0F, 100.0F, var20 + " × " + var20, false, () -> {
                        this.field1.fn2("Resize", var20);
                        this.floatVal6 = 1.0F;
                        this.floatVal7 = this.floatVal8 = 0.0F;
                        this.flag4 = false;
                        this.fn476();
                     });
                     if (var1 == 0) {
                        return;
                     }

                     if (var1 == 0) {
                        break;
                     }
                  }

                  if (var1 != 0) {
                     break label350;
                  }
               case 8:
                  break;
               case 9:
                  break label351;
               default:
                  break label350;
            }

            this.fn1(362.0F, 209.0F, "Select an asset or use + to copy future edits across assets.", 13.0F, this.intVal11, 545.0F);
            this.intVal30 = Math.clamp((long)this.intVal30, 0, Math.max(0, this.field2.list2.size() - 4));
            int var12 = 0;

            while (var12 < 4 && var12 + this.intVal30 < this.field2.list2.size()) {
               String var16 = (String)this.field2.list2.get(var12 + this.intVal30);
               this.fn1(362.0F, (float)(237 + var12 * 37), 487.0F, var16, var16.equals(this.field1.str1), () -> this.fn52(var16));
               this.fn1(859.0F, (float)(237 + var12 * 37), 58.0F, "+", this.field1.field3.contains(var16), () -> fn1(this.field1.field3, var16));
               var12++;
               if (var1 == 0) {
                  break;
               }
            }

            List var13 = this.map3.getOrDefault(this.field1.str1, List.of());
            this.fn1(
               362.0F,
               401.0F,
               "Shared faces   /   "
                  + this.field2
                     .map1
                     .entrySet()
                     .stream()
                     .filter(var1x -> ((List)var1x.getValue()).contains(this.field1.str1))
                     .map(var0 -> ((class_2350)var0.getKey()).name())
                     .toList(),
               13.0F,
               this.intVal12,
               550.0F
            );
            this.fn1(362.0F, 434.0F, "Blocks using this asset   /   " + var13.size() + "   (default states)", 13.0F, this.intVal10, 551.0F);
            this.intVal31 = Math.clamp((long)this.intVal31, 0, Math.max(0, var13.size() - 12));
            int var17 = 0;

            while (var17 < 12 && var17 + this.intVal31 < var13.size()) {
               this.fn1((float)(362 + var17 % 3 * 185), (float)(466 + var17 / 3 * 31), (String)var13.get(this.intVal31 + var17), 12.0F, this.intVal11, 180.0F);
               var17++;
               if (var1 == 0) {
                  break;
               }
            }

            if (var1 != 0) {
               break label350;
            }
         }

         ModuleHelper86 var14 = this.field1.fn416();
         if (var1 != 0) {
            if (var14 == null) {
               break label350;
            }

            this.intVal6 = Math.clamp((long)this.intVal6, 0, Math.max(0, var14.list1.size() - 8));
         }

         int var18 = 0;

         label216: {
            while (var18 < 8) {
               var24 = var18 + this.intVal6;
               if (var1 == 0 || var1 == 0) {
                  break label216;
               }

               if (var24 >= var14.list1.size()) {
                  break;
               }

               int var21 = var14.list1.size() - var18 - this.intVal6 - 1;
               ModuleHelper77 var7 = (ModuleHelper77)var14.list1.get(var21);
               float var27 = (float)(213 + var18 * 42);
               String var10004 = var7.str1;
               int var10005 = Math.round((float)var7.intVal1 / 2.55F);
               String var10006 = var7.flag1 ? "" : "   Hidden";
               String var8 = var7.flag2 ? "   Locked" : "";
               String var9 = var10006;
               int var10 = var10005;
               var10004 = var10004 + "   /   " + var10 + "%" + var9 + var8;
               var10005 = var21;
               if (var1 != 0) {
                  var10005 = var21 == var14.intVal3 ? 1 : 0;
               }

               this.fn1(362.0F, var27, 285.0F, var10004, (var10005 != 0), () -> var14.intVal3 = var21);
               var18++;
               if (var1 == 0) {
                  break;
               }
            }

            var24 = 0;
         }

         var18 = var24;

         float var28;
         String var32;
         float var10001;
         label200: {
            for (String var23 : List.of("New", "Clone", "Eye", "Lock", "Up", "Down", "Merge", "Delete", "Name", "Opacity")) {
               var26 = this;
               var10001 = (float)(670 + var18 % 2 * 126);
               var28 = (float)(213 + var18 / 2 * 48);
               var30 = 117.0F;
               var32 = var23;
               if (var1 == 0) {
                  break label200;
               }

               if (var1 != 0) {
                  var32 = var23.equals("Eye") ? "Visibility" : var23;
               }

               this.fn1(var10001, var28, 117.0F, var32, false, () -> {
                  int var3x = ClassicClickGuiScreen.fn366();
                  boolean var10000x = var23.equals("Name");
                  if (var3x != 0) {
                     if (var10000x) {
                        this.fn1("Layer name", var14.fn458().str1, var2xx -> {
                           this.field1.fn4(var23, this.fn54(var2xx));
                           this.fn53("Layers");
                        });
                        if (var3x != 0) {
                           return;
                        }
                     }

                     var10000x = var23.equals("Opacity");
                  }

                  if (var10000x) {
                     this.fn1("Opacity  /  0–100", Math.round((float)var14.fn458().intVal1 / 2.55F) + "", var2xx -> {
                        this.field1.fn4(var23, Math.round((float)Math.clamp((long)Integer.parseInt(var2xx), 0, 100) * 2.55F) + "");
                        this.fn53("Layers");
                     });
                     if (var3x != 0) {
                        return;
                     }
                  }

                  this.field1.fn4(var23, "");
                  this.intVal6 = Math.max(0, this.field1.fn416().list1.size() - 1 - this.field1.fn416().intVal3);
               });
               var18++;
               if (var1 == 0) {
                  break;
               }
            }

            var26 = this;
            var10001 = 670.0F;
            var28 = 478.0F;
            var30 = 240.0F;
            var32 = "Compare with original";
         }

         var26.fn1(var10001, var28, var30, var32, this.flag4, () -> {
            int var1x = ClassicClickGuiScreen.fn365();
            boolean var10001x = this.flag4;
            if (var1x == 0) {
               var10001x = !this.flag4;
            }

            this.flag4 = var10001x;
            this.longVal2 = -1L;
            this.fn476();
         });
         this.fn1(362.0F, 587.0F, this.str5, 12.0F, this.intVal11, 548.0F);
      }

      NanoVG.nvgRestore(this.longVal1);
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      ModuleHelper88 var10 = null;
      ModuleHelper88 var14 = null;
      ModuleHelper86 var11 = null;
      int var3 = ClassicClickGuiScreen.fn366();
      int var10000 = ((this.flag6) ? 1 : 0);
      if (var3 != 0) {
         label254:
         if (!this.flag6) {
            var10000 = ((this.flag9) ? 1 : 0);
            if (var3 != 0) {
               if (this.flag9) {
                  break label254;
               }

               this.fn7(var1.comp_4798(), var1.comp_4799());
               this.floatVal12 = this.floatVal4;
               this.floatVal13 = this.floatVal5;
               this.longVal13 = this.longVal5;
               this.intVal19 = 0;
               var10000 = ((this.str4.equals("input")) ? 1 : 0);
            }

            if (var3 != 0) {
               if (var10000 == 0) {
                  this.str4 = "";
               }

               var10000 = ((this.str2.isEmpty()) ? 1 : 0);
            }

            label243:
            if (var3 != 0) {
               if (var10000 != 0) {
                  var10000 = ((this.fn7(905.0F, 122.0F, 332.0F, 207.0F)) ? 1 : 0);
                  if (var3 != 0) {
                     if (var10000 != 0) {
                        var10000 = ((var2) ? 1 : 0);
                        if (var3 != 0) {
                           if (var2) {
                              this.field2.fn441();
                              return true;
                           }

                           var10000 = var1.method_74245();
                        }

                        byte var17 = 1;
                        if (var3 != 0) {
                           if (var10000 == 1) {
                              this.intVal19 = 2;
                              if (var3 != 0) {
                                 return true;
                              }
                           }

                           var10000 = var1.method_74245();
                           var17 = 2;
                        }

                        if (var10000 == var17) {
                           this.intVal19 = 3;
                           if (var3 != 0) {
                              return true;
                           }
                        }

                        class_777 var7 = this.field2.fn16((this.floatVal4 - 905.0F) / 332.0F, (this.floatVal5 - 122.0F) / 207.0F);
                        if (var3 != 0) {
                           if (var7 == null) {
                              return true;
                           }

                           this.fn52(BlockTextureAtlas.fn1(var7));
                        }

                        this.fn467();
                        return true;
                     }

                     var10000 = ((this.fn7(346.0F, 160.0F, 490.0F, 450.0F)) ? 1 : 0);
                  }

                  if (var3 == 0) {
                     break label243;
                  }

                  if (var10000 != 0) {
                     label213: {
                        label265: {
                           var10000 = var1.method_74245();
                           if (var3 != 0) {
                              if (var10000 == 2) {
                                 this.intVal19 = 9;
                                 return true;
                              }

                              var10 = this;
                              if (var3 == 0) {
                                 break label265;
                              }

                              var10000 = ((this.flag4) ? 1 : 0);
                           }

                           if (var10000 != 0) {
                              var11 = (ModuleHelper86)this.field1.map1.get(this.field1.str1);
                              break label213;
                           }

                           var10 = this;
                        }

                        var11 = var10.field1.fn416();
                     }

                     ModuleHelper86 var4;
                     label286: {
                        var4 = var11;
                        if (var4 != null) {
                           float var18;
                           var10000 = (var18 = this.floatVal9 - 0.0F) == 0.0F ? 0 : (var18 < 0.0F ? -1 : 1);
                           if (var3 == 0) {
                              return (var10000 != 0);
                           }

                           if (var10000 > 0) {
                              var10000 = ((this.fn1(var4)) ? 1 : 0);
                              if (var3 == 0) {
                                 break label286;
                              }

                              if (var10000 != 0) {
                                 var10000 = var1.method_74245();
                                 break label286;
                              }
                           }
                        }

                        return true;
                     }

                     label188: {
                        label187: {
                           if (var10000 != 1) {
                              var14 = this;
                              if (var3 == 0) {
                                 break label188;
                              }

                              if (this.field1.field1 != ScreenEnum2.field4) {
                                 break label187;
                              }
                           }

                           this.fn50(var4.fn460()[this.intVal18 * var4.intVal1 + this.intVal17]);
                           this.field1.fn417();
                           this.fn467();
                           if (var3 != 0) {
                              return true;
                           }
                        }

                        var14 = this;
                     }

                     if (var3 != 0) {
                        if (var14.flag4) {
                           this.str5 = "Turn Original off to edit";
                           if (var3 != 0) {
                              return true;
                           }
                        }

                        var14 = this;
                     }

                     var14.fn1((Runnable)(() -> {
                        this.intVal19 = 1;
                        this.field1.fn16(this.intVal17, this.intVal18);
                        this.longVal3 = this.longVal5;
                     }));
                     return true;
                  }
               }

               var10000 = var1.method_74245();
            }

            if (var3 != 0) {
               if (var10000 == 0) {
                  for (ModuleRecord7 var5 : this.list6) {
                     label228: {
                        ModuleHelper88 var15 = this;
                        ModuleRecord7 var10001 = var5;
                        if (var3 != 0) {
                           byte var19 = (byte)((this.fn7(var5.floatVal1(), var5.floatVal2(), var5.floatVal3(), var5.floatVal4())) ? 1 : 0);
                           if (var3 == 0) {
                              return var19 != 0;
                           }

                           if (var19 == 0) {
                              break label228;
                           }

                           this.fn467();
                           var15 = this;
                           var10001 = var5;
                        }

                        var15.fn1(var10001.field1());
                        if (var3 != 0) {
                           break;
                        }
                     }

                     if (var3 == 0) {
                        break;
                     }
                  }
               }

               var10000 = 1;
            }

            return (var10000 != 0);
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      ModuleHelper88 var11 = null;
      int var10000 = ClassicClickGuiScreen.fn366();
      this.fn7(var1.comp_4798(), var1.comp_4799());
      float var7 = this.floatVal4 - this.floatVal12;
      int var6 = var10000;
      float var8 = this.floatVal5 - this.floatVal13;
      this.floatVal12 = this.floatVal4;
      this.floatVal13 = this.floatVal5;
      this.longVal13 = this.longVal5;
      int var9 = ((this.flag6) ? 1 : 0);
      if (var6 != 0) {
         label41:
         if (!this.flag6) {
            label53: {
               var9 = ((this.flag9) ? 1 : 0);
               if (var6 != 0) {
                  if (this.flag9) {
                     break label41;
                  }

                  var11 = this;
                  if (var6 == 0) {
                     break label53;
                  }

                  var9 = this.intVal19;
               }

               switch (var9) {
                  case 1:
                     this.fn1((Runnable)(() -> {
                        int var10000x = ClassicClickGuiScreen.fn366();
                        ModuleHelper86 var2x = this.field1.fn416();
                        int var1x = var10000x;
                        if (var1x != 0) {
                           if (var2x != null) {
                              this.field1.fn17(Math.clamp((long)this.intVal17, 0, var2x.intVal1 - 1), Math.clamp((long)this.intVal18, 0, var2x.intVal2 - 1));
                           }

                           this.longVal3 = this.longVal5;
                        }
                     }));
                     if (var6 != 0) {
                        return true;
                     }
                  case 2:
                     this.field2.floatVal1 += var7 * 0.013F;
                     this.field2.floatVal2 = Math.clamp(this.field2.floatVal2 + var8 * 0.013F, -1.57F, 1.57F);
                     this.field2.flag1 = true;
                     if (var6 != 0) {
                        return true;
                     }
                  case 3:
                     this.field2.floatVal4 += var7 * 480.0F / 332.0F;
                     this.field2.floatVal5 += var8 * 300.0F / 207.0F;
                     this.field2.flag1 = true;
                     if (var6 != 0) {
                        return true;
                     }
                  case 9:
                     this.floatVal7 += var7;
                     this.floatVal8 += var8;
                     if (var6 != 0) {
                        return true;
                     }
                  case 4:
                  case 5:
                  case 6:
                  case 7:
                  case 8:
                  default:
                     var11 = this;
               }
            }

            var11.fn473();
            return true;
         }

         var9 = 1;
      }

      return (var9 != 0);
   }

   public boolean method_25406(class_11909 var1) {
      int var2 = ClassicClickGuiScreen.fn365();
      int var10000 = this.intVal19;
      if (var2 == 0) {
         if (this.intVal19 == 1) {
            if (var2 != 0) {
               return (this.intVal3 != 0);
            }

            if (this.intVal3 != 0) {
               this.fn465();
            }
         }

         this.intVal19 = 0;
         this.field1.arr2 = null;
         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public boolean method_25401(double var1, double var3, double var5, double var7) {
      int var9 = ClassicClickGuiScreen.fn365();
      int var10000 = ((this.flag6) ? 1 : 0);
      if (var9 == 0) {
         if (!this.flag6) {
            if (var9 != 0) {
               return this.flag9;
            }

            label167:
            if (!this.flag9) {
               double var18;
               var10000 = (var18 = var7 - 0.0) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
               if (var9 == 0) {
                  if (var10000 == 0) {
                     break label167;
                  }

                  this.fn7(var1, var3);
                  double var19;
                  var10000 = (var19 = var7 - 0.0) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
               }

               if (var9 == 0) {
                  var10000 = var10000 > 0 ? -1 : 1;
               }

               int var10;
               var10 = var10000;
               String var11 = this.str2;
               byte var12 = -1;
               var10000 = var11.hashCode();
               label155:
               if (var9 == 0) {
                  switch (var10000) {
                     case -934052710:
                        var10000 = ((var11.equals("Projects")) ? 1 : 0);
                        if (var9 != 0) {
                           break label155;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var12 = 0;
                        if (var9 == 0) {
                           break;
                        }
                     case -938003752:
                        var10000 = ((var11.equals("Textures")) ? 1 : 0);
                        if (var9 != 0) {
                           break label155;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var12 = 1;
                        if (var9 == 0) {
                           break;
                        }
                     case -2025864862:
                        var10000 = ((var11.equals("Layers")) ? 1 : 0);
                        if (var9 != 0) {
                           break label155;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var12 = 2;
                        if (var9 == 0) {
                           break;
                        }
                     case 0:
                        var10000 = ((var11.equals("")) ? 1 : 0);
                        if (var9 != 0) {
                           break label155;
                        }

                        if (var10000 != 0) {
                           var12 = 3;
                        }
                  }

                  var10000 = var12;
               }

               if (var9 == 0) {
                  switch (var10000) {
                     case 0:
                        this.intVal7 += var10;
                        if (var9 == 0) {
                           break;
                        }
                     case 1:
                        ModuleHelper88 var17 = this;
                        if (var9 == 0) {
                           if (this.floatVal5 > 401.0F) {
                              this.intVal31 += var10 * 3;
                              if (var9 == 0) {
                                 break;
                              }
                           }

                           var17 = this;
                        }

                        var17.intVal30 += var10;
                        if (var9 == 0) {
                           break;
                        }
                     case 2:
                        this.intVal6 += var10;
                        if (var9 == 0) {
                           break;
                        }
                     case 3:
                        float var13 = (float)Math.pow(1.16, Math.clamp(var7, -4.0, 4.0));
                        var10000 = ((this.fn7(905.0F, 122.0F, 332.0F, 207.0F)) ? 1 : 0);
                        if (var9 == 0) {
                           if (var10000 != 0) {
                              this.field2.floatVal3 = Math.clamp(this.field2.floatVal3 * var13, 0.25F, 3.8F);
                              this.field2.flag1 = true;
                           }

                           var10000 = ((this.fn7(346.0F, 160.0F, 490.0F, 450.0F)) ? 1 : 0);
                        }

                        if (var9 == 0) {
                           if (var10000 != 0) {
                              float var14 = Math.clamp(this.floatVal6 * var13, 0.35F, 32.0F);
                              this.floatVal7 = this.floatVal7 + (this.floatVal4 - 346.0F - 245.0F - this.floatVal7) * (1.0F - var14 / this.floatVal6);
                              this.floatVal8 = this.floatVal8 + (this.floatVal5 - 160.0F - 225.0F - this.floatVal8) * (1.0F - var14 / this.floatVal6);
                              this.floatVal6 = var14;
                           }

                           float var20;
                           var10000 = (var20 = this.floatVal4 - 247.0F) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
                        }

                        if (var9 != 0) {
                           return (var10000 != 0);
                        }

                        if (var10000 < 0) {
                           this.intVal2 = Math.clamp((long)(this.intVal2 + var10 * 2), 0, Math.max(0, this.list3.size() - 13));
                        }
                  }

                  var10000 = 1;
               }

               return (var10000 != 0);
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public String fn486() {
      int var4;
      var4 = ClassicClickGuiScreen.fn365();
      String var2 = this.str4;
      int var1 = var4;
      byte var3 = -1;
      var4 = var2.hashCode();
      label43:
      if (var1 == 0) {
         switch (var4) {
            case -906336856:
               var4 = ((var2.equals("search")) ? 1 : 0);
               if (var1 != 0) {
                  break label43;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 0;
               if (var1 == 0) {
                  break;
               }
            case -998696838:
               var4 = ((var2.equals("projects")) ? 1 : 0);
               if (var1 != 0) {
                  break label43;
               }

               if (var4 != 0) {
                  var3 = 1;
               }
         }

         var4 = var3;
      }
      return switch (var4) {
         case 0 -> this.str1;
         case 1 -> this.str9;
         default -> this.str3;
      };
   }

   public void fn56(String var1) {
      int var10000 = ClassicClickGuiScreen.fn365();
      var1 = var1.replaceAll("[\\p{Cntrl}]", "");
      int var2 = var10000;
      int var10002 = var1.length();
      int var10003 = ((this.str4.equals("input")) ? 1 : 0);
      if (var2 == 0) {
         var10003 = var10003 != 0 ? 200 : 48;
      }

      var1 = var1.substring(0, Math.min(var10002, var10003));
      String var3 = this.str4;
      int var4 = -1;
      var10000 = var3.hashCode();
      label59:
      if (var2 == 0) {
         switch (var10000) {
            case -906336856:
               var10000 = ((var3.equals("search")) ? 1 : 0);
               if (var2 != 0) {
                  break label59;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 0;
               if (var2 == 0) {
                  break;
               }
            case -998696838:
               var10000 = ((var3.equals("projects")) ? 1 : 0);
               if (var2 != 0) {
                  break label59;
               }

               if (var10000 != 0) {
                  var4 = 1;
               }
         }

         var10000 = var4;
      }

      switch (var10000) {
         case 0:
            this.str1 = var1;
            this.intVal2 = 0;
            this.fn465();
            if (var2 == 0) {
               break;
            }
         case 1:
            this.str9 = var1;
            this.intVal7 = 0;
            if (var2 == 0) {
               break;
            }
         default:
            this.str3 = var1;
      }
   }

   public boolean method_25400(class_11905 var1) {
      int var2 = ClassicClickGuiScreen.fn365();
      boolean var10000 = this.flag6;
      if (var2 == 0) {
         if (!this.flag6) {
            var10000 = this.str4.isEmpty();
            if (var2 != 0) {
               return var10000;
            }

            if (!var10000) {
               var10000 = var1.method_74227();
               if (var2 != 0) {
                  return var10000;
               }

               if (var10000) {
                  this.fn56(this.fn486() + var1.method_74226());
               }
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public boolean method_25404(class_11908 var1) {
      ModuleHelper88 var12 = null;
      ModuleHelper88 var14 = null;
      int var2 = ClassicClickGuiScreen.fn366();
      int var10000 = ((this.flag6) ? 1 : 0);
      if (var2 != 0) {
         label238:
         if (!this.flag6) {
            var10000 = ((this.flag9) ? 1 : 0);
            if (var2 != 0) {
               if (this.flag9) {
                  break label238;
               }

               var10000 = var1.comp_4795();
            }

            int var3 = var10000;
            var10000 = var1.comp_4797() & 10;
            if (var2 != 0) {
               var10000 = var10000 != 0 ? 1 : 0;
            }

            int var4 = var10000;
            var10000 = var3;
            if (var2 != 0) {
               if (var3 == 256) {
                  label245: {
                     boolean var13 = this.str2.isEmpty();
                     if (var2 != 0) {
                        if (!var13) {
                           this.fn476();
                           if (var2 != 0) {
                              return true;
                           }
                        }

                        var14 = this;
                        if (var2 == 0) {
                           break label245;
                        }

                        var13 = this.str4.isEmpty();
                     }

                     if (!var13) {
                        this.str4 = "";
                        if (var2 != 0) {
                           return true;
                        }
                     }

                     var14 = this;
                  }

                  var14.method_25419();
                  return true;
               }

               var10000 = ((this.str4.isEmpty()) ? 1 : 0);
            }

            if (var2 != 0) {
               if (var10000 == 0) {
                  String var5;
                  var5 = this.fn486();
                  var10000 = var4;
                  label207:
                  if (var2 != 0) {
                     if (var4 != 0) {
                        var10000 = var3;
                        if (var2 == 0) {
                           break label207;
                        }

                        if (var3 == 86) {
                           this.fn56(var5 + this.field_22787.field_1774.method_1460());
                           if (var2 != 0) {
                              return true;
                           }
                        }
                     }

                     var10000 = var4;
                  }

                  short var10001;
                  label197: {
                     if (var2 != 0) {
                        if (var10000 != 0) {
                           var10000 = var3;
                           var10001 = 65;
                           if (var2 == 0) {
                              break label197;
                           }

                           if (var3 == 65) {
                              this.fn56("");
                              if (var2 != 0) {
                                 return true;
                              }
                           }
                        }

                        var10000 = var3;
                     }

                     var10001 = 259;
                  }

                  label248: {
                     label249: {
                        if (var2 != 0) {
                           label182: {
                              if (var10000 == var10001) {
                                 var10000 = ((var5.isEmpty()) ? 1 : 0);
                                 if (var2 == 0) {
                                    break label182;
                                 }

                                 if (var10000 == 0) {
                                    this.fn56(var5.substring(0, var5.offsetByCodePoints(var5.length(), -1)));
                                    if (var2 != 0) {
                                       return true;
                                    }
                                 }
                              }

                              var10000 = var3;
                           }

                           if (var2 == 0) {
                              break label249;
                           }

                           var10001 = 257;
                        }

                        if (var10000 != var10001) {
                           if (var2 == 0) {
                              return (var3 != 0);
                           }

                           if (var3 != 335) {
                              return true;
                           }
                        }

                        var12 = this;
                        if (var2 == 0) {
                           break label248;
                        }

                        var10000 = ((this.str4.equals("input")) ? 1 : 0);
                     }

                     if (var10000 != 0) {
                        this.fn1((Runnable)(() -> this.field13.accept(this.str3.strip())));
                        if (var2 != 0) {
                           return true;
                        }
                     }

                     var12 = this;
                  }

                  var12.str4 = "";
                  return true;
               }

               var10000 = ((this.str2.isEmpty()) ? 1 : 0);
            }

            if (var2 != 0) {
               label224:
               if (var10000 != 0) {
                  var10000 = this.intVal19;
                  if (var2 != 0) {
                     if (this.intVal19 != 0) {
                        break label224;
                     }

                     this.fn1((Runnable)(() -> {
                        int var4x = ClassicClickGuiScreen.fn365();
                        int var10000x = var4;
                        if (var4x == 0) {
                           if (var4 != 0) {
                              switch (var3) {
                                 case 69:
                                 case 71:
                                 case 72:
                                 case 73:
                                 case 74:
                                 case 75:
                                 case 76:
                                 case 77:
                                 case 78:
                                 case 80:
                                 case 81:
                                 case 82:
                                 case 84:
                                 case 85:
                                 case 87:
                                 case 88:
                                 default:
                                    break;
                                 case 90:
                                    int var10001x = var1.comp_4797() & 1;
                                    if (var4x == 0) {
                                       var10001x = var10001x == 0 ? 1 : 0;
                                    }

                                    this.fn16(var10001x != 0);
                                    if (var4x == 0) {
                                       break;
                                    }
                                 case 89:
                                    this.fn16(false);
                                    if (var4x == 0) {
                                       break;
                                    }
                                 case 67:
                                    this.field1.fn424();
                                    if (var4x == 0) {
                                       break;
                                    }
                                 case 86:
                                    int var5x = ((this.field1.flag3) ? 1 : 0);
                                    if (var4x == 0) {
                                       var5x = this.field1.flag3 ? this.field1.intVal6 : 0;
                                    }

                                    int var10002 = ((this.field1.flag3) ? 1 : 0);
                                    if (var4x == 0) {
                                       var10002 = this.field1.flag3 ? this.field1.intVal7 : 0;
                                    }

                                    this.field1.fn12(var5x, var10002);
                                    if (var4x == 0) {
                                       break;
                                    }
                                 case 68:
                                    this.field1.flag3 = false;
                                    if (var4x == 0) {
                                       break;
                                    }
                                 case 83:
                                    this.fn477();
                                    if (var4x == 0) {
                                       break;
                                    }
                                 case 79:
                                    this.fn478();
                                    if (var4x == 0) {
                                       break;
                                    }
                                 case 70:
                                    this.str4 = "search";
                              }

                              if (var4x == 0) {
                                 return;
                              }
                           }

                           var10000x = var3;
                        }

                        switch (var10000x) {
                           case 66:
                              this.fn1(ScreenEnum2.field1);
                              if (var4x == 0) {
                                 break;
                              }
                           case 69:
                              this.fn1(ScreenEnum2.field2);
                              if (var4x == 0) {
                                 break;
                              }
                           case 73:
                              this.fn1(ScreenEnum2.field4);
                              if (var4x == 0) {
                                 break;
                              }
                           case 70:
                              this.fn1(ScreenEnum2.field3);
                              if (var4x == 0) {
                                 break;
                              }
                           case 76:
                              this.fn1(ScreenEnum2.field5);
                              if (var4x == 0) {
                                 break;
                              }
                           case 77:
                              this.fn1(ScreenEnum2.field8);
                              if (var4x == 0) {
                                 break;
                              }
                           case 86:
                              this.fn1(ScreenEnum2.field9);
                              if (var4x == 0) {
                                 break;
                              }
                           case 71:
                              boolean var6x = this.flag3;
                              if (var4x == 0) {
                                 var6x = !this.flag3;
                              }

                              this.flag3 = var6x;
                           case 67:
                           case 68:
                           case 72:
                           case 74:
                           case 75:
                           case 78:
                           case 79:
                           case 80:
                           case 81:
                           case 82:
                           case 83:
                           case 84:
                           case 85:
                        }
                     }));
                     var10000 = 1;
                  }

                  return (var10000 != 0);
               }

               var10000 = 1;
            }

            return (var10000 != 0);
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public void method_25419() {
      int var1 = ClassicClickGuiScreen.fn366();
      ModuleHelper88 var10000 = this;
      if (var1 != 0) {
         if (this.flag6) {
            return;
         }

         var10000 = this;
      }

      var10000.fn3((Runnable)(() -> {
         this.longVal12 = this.longVal5;
         this.flag9 = true;
      }));
   }

   public void method_25432() {
      ModuleHelper88 var5 = null;
      int var10000 = ClassicClickGuiScreen.fn366();
      this.flag1 = true;
      int var1 = var10000;
      this.fn464();
      var10000 = ((this.field1.flag4) ? 1 : 0);
      if (var1 != 0) {
         if (this.field1.flag4) {
            this.fn487();
         }

         long var6;
         var10000 = (var6 = this.longVal1 - 0L) == 0L ? 0 : (var6 < 0L ? -1 : 1);
      }

      label66: {
         if (var1 != 0) {
            if (var10000 != 0) {
               this.list1.forEach(Runnable::run);
            }

            var5 = this;
            if (var1 == 0) {
               break label66;
            }

            long var7;
            var10000 = (var7 = this.longVal1 - 0L) == 0L ? 0 : (var7 < 0L ? -1 : 1);
         }

         if (var10000 != 0) {
            for (ModuleHelper75 var3 : this.map1.values()) {
               if (var1 == 0) {
                  return;
               }

               if (var3.intVal1 != 0) {
                  NanoVG.nvgDeleteImage(this.longVal1, var3.intVal1);
               }

               if (var1 == 0) {
                  break;
               }
            }
         }

         this.map1.clear();
         var5 = this;
      }

      var5.method_25432();
   }

   public void fn487() {
      this.longVal4 = this.field1.longVal1;
      TexturePackProject var1 = this.field1.field2.fn443();
      TexturePackProject.field1.execute(() -> {
         try {
            TexturePackProject.fn1(TexturePackProject.fn442().resolve("recovery.bin"), var1.fn446());
         } catch (Exception var3) {
            this.fn10(var3);
         }
      });
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      long[] IlIlIlIlIIlllllIlI = null;
      String[] IlIllllIlIllIllllI = null;
      char[] var46 = null;
      String[] var21 = new String[317];
      int var19 = 0;
      String var18 = "æ\u009f\n\u0017±\u0092²\u009d¿B\nÊ\u0085\u0004ÁË\u0092\f\u0011W1\u0088ly\u0089:\u0089¢\u0088[\u009að{ù\u001a!\u0005ý\u0085¼\u0082\u0005\u00042µ7F\u0006¼\b\u0001\"î@\u0004¬k$ª\u0011 á\u009e«\u0012\u0010\u0087Ð±!q)Ïñ2y[\bz\u0094ªÂ\u0092P\u001e[\u0017Ò&\u001eiú'\u0010Ç\u0096AÏ¦zñ\u00adñ·)¶\u0083Ô\t\u0095\u000b\u009eN\t+\"Þ<\u0013¸\f¡\ré^\n¦>\u0013\f9\u001cÎ©\u0012]@\u008e¢¢É¢\u001a9T¶ï=ÔNîSO\u0005\u0089bHÌdEÂé\r\u001c\f¿©Ù>\u0090rÝ\u0014ÁB7ê@Kmãñ\u0088Ð\u00106\u0091'`9\u000f'\u008cÒ\bë¦æ\u00957\u0091\u0006\u00977·REm\u0006½\u0080Å\u0095z\u0085\u0006+MRÄ,T\u0017Ç\u0081LîOá¡\u0087oû\u00adTâ·\u00ad9×\rÊ¥£.Í\u0006\u0003òÎÉ\u0012J\u0006}ïîVP\u0006\u0003rnN\u0007¢æ\u0091ú§\u009aÖ\u0005`µ¶\u0015ª-Êóîg*¼F\u0097ùc[üûý4-\u0085-Æ\t%V¾¨ávÎ¬\u007f\u0083{É%\u008b©\u0083¡4(@·X\u0002[Ð\u0006Zèq¹È,\u0007Ù\tÖ7\u0014pÖ\bÈl\u0095;Z\u0002\u009c\u0091\u0016Å\u009aäð¸Û\u009eOZ¾éd\u0082XMYÕ1\u0006,í¦\bô\u0016ûá\rk\u0089\u009a\b«ÒMyÖ\u007f,¥\tw´\u009ffG\u0014Êwf\bú.gæ\u0093\u008c\u0084Û\u0006ëØ\u0016\u0092Á\u009e\u0003\u0089Éë\u0004\u000f#¿²CCµ.^¡\u000e\u0087÷jÿ\u0089Üa\u008ehuo\u0084Æðô\u0018n\r|Y_ï=Â\u001c7vA\u008e5¢Ä\u0011òtZMÑ¨þ6\u008f\u0080á\u0084\u0089Þqg:ÛÆ\u0003n\t¶\rÐQ\u0014Æ\tÖ\u008dôÖ9\u0012nQ\u0093\u0007rÕ+\u0095Y|\u20c7\b?{Ü2\u0096ï\u0006\u001f\nçÜïö\u009b\u0012\u008cwË\u0084\u0006#\u0090^¶-Í\u0006£\u0089ó\u009c&\u0085\u0005ò+²P87\u0002\u00812,\u00840\u0010\u0003\u00906Ê\u0012¢YÛ_\u008bYÚ¨\u0094X\u00ad\u0007\u0015K\u0007¦¦ëâÊâ\u0003$~ºÁÚñ5½<LìV\u009eÈûM\u001dÖÚ\u001a\u001a\u0015Èªu¬åtý\fÙæÝ\u001a\u008c Y7ZÀDÐ.\u0006,Ñî³Þº\u0004ä\t33\u0006\u009aÝßY{¤\u0003âáØ\tQ\u0019\u0004,al¯\u0017)\n\u008bú\u009cI]¿ÿ³QX\u001aý±Zf\u008cÄÝÉ\u000e\u0086\u008b¸!|2é#ßáW\u001aÉé\u009bÑÁ\u0005ìj\u009e\u007fA\b¬ß\u008a¦\\}_M\bQ\u0016¿elíf\u009e\u0004\u0013Ê4ô\u0005a\u008d^\u00ad\t\u0005\u0018Þ9\u0006Ç\u0007À6\u0092a-m\u0016\u0004ÅTNâ\u0013×eÍÁßô\n ÓZµä½ÝÉ\u008a\u0080^\u009b\u0004¥\u0092B:\u0003¦:v\u0004r¸\u0086D\n\u001bì\"0ß\u001c\u0007¯\u00adõ\t2Ö|~iÔ\u001d\u009a\u0092\u0006\u008fI\u0086x\tk\u0010g,ÒH8K3>\u0096Âcùéº\u001c_\u0003@\u0083& d¼\u0001|\u008f'°\u0018'¦®Ú\u009cÕ¹Ù\u009e,\t#\u0090X\u0082mÈQ\u0090-Ü\u0001?\u0003\u0006× \u001b2àÁ\u0004\n\"¨_5%\u0097\u009eV5ÑÓ?¦ì\u0094õ\u009c´`Ìmí¼\u0000\u00886\u009f¢¥\u0003{\u0081Sº\u0005\u0092b\fÌc\u0017nõ\u009d\u0012«sa\u009cÊ5\u0012Ã*ùñÓ\u0003Ö÷õG\u008aÃ\u00012Ú\u0001øÝ£P{äãñj°ÏR;\u009açÉ ~\u000b5ÁÒ\u0089\u00ad=ºIØDm\u001dA\u0080\u0003<\r\u001d\u0011\u008d\u0080\u0016r\u008aS`D\u0003\u000b\u0089\u009fîZ[Â<\u009a4ÉZaD7.9¼\u0004\u0017\u0002\u000b[\u0002\u0081^\u0006k\u009db\u0098+x\u0005j\rO,î\fí\u000fÈL\u008a\u0083ò^\u0094Õ\u001b\u0010\tQ®\u0004Úa²¯Ì)\u0010ÞËè¿\u0084\u0011ýV\u0011\u0096vgÎh\f\u009e\bÐÓ¦GmKf\u0092!N\u0013ÐJÀ'ê~¼¤\u001eÃ,\u0099¥÷5´\u0004Ý1ÂâÚ\u0010\u0088\u0089ô\u008a\u008a_Î\"\u000b\u0096\u0002\u0096íë·2ÂÕ\u0019V\u0015~Eô)´\u0099\u00adV\u0095Àã\u0013T\rÑ~Áë\u0098\u0099\u009e\u000e¶KÎRA/ºgùÂ?¶à»\u0005Tçë\u0088l\u0011£¤úy\u0091Dx\u0095(Ù\u008cl~lï\u001a‸\u0005«A7Ï³\u0006´\u0091<\u0091üw\u0004\u0092\t7\u0002\b\u0097f\u0095zË63\u0088\u0013ýaÍ0{³ïf`//sá:¦\u0094ús±\u0011ÂõÒ)\u009b@¶Ú\u0097`µ\u0001Wô!Ù9\u0006Ç%\u0089DÀE\nÙÓþ\\JKbÚ\u0001L\u0002{J\u0017(\u001a\u0096v@JÛ\u0002ÍÁÄê\u0001\u008e\u00ad-6\u0085Mñ\u0013%£\u0006/ s7 ±\u0005S\u00134ÿD\bÂ\u000e\r\u0085ø`3\u0096\u000e\u0085vÂÒ\u0096å\u0098¡3_\u0002¾ôt\u0005\u00ad\u0018É\u009c4\u0006é»·Ð\u0089[\u0004CÔÍÈ\u0004\u009f0 %\u0014í\u00950V©\u0093r~ðî6´Ð©\u0095»\u007f8¸\u0096\nâa\u008cCâÀT½\u0090V\u0006¤\u000b\u0091åÐè\b\u001d\u008b<[R\u0000\u000fa\u0004#(¬V\u0005\u0002¸<\u0088\u008a\u0006ã\u0007-G.¸\u0007î\u001f4øÀ5\u0098\u0007¨Ì\u0099/Û\u0080¬\nPdx\u0090Í§9à¢8\u0007øý\u0001\u001bÆx£\u0015Â\u0087AØòu¬4tí\u0007ê\u000f¼ÁS½,\u0085_\u0091DX£×\u0099îY&\\-Æ>\u001eF\u008e81\u0010²÷4±Ç\u009bQ\u0017ËP®ç¦L\u0083DÉ\u0092¨\fv6ëÅ\u0089\u008crÑRkâDøÌ³luò\u0084ïç\u0096\t×^=\u007f®!\u0094)\r>E[\u009a¼)µ\u001f\u0085G\u0096Í\u001f\t\u009f\u0089fh\u0018%\u0018â4\tµL\u001e?+\u0082²\u0081h\rLãûÌ» 1\u009d¶Ø_\u0018z\u000f\u0082öéÄW\u0093îwO¸1ÃÝc4\u0010oË¬Ï\r\u009c/\u0011\u009b^\u0093z²Ãío\fe%É\u0087K¤E\u0018X¼½â*Ðö~\u0088\u0098Ôäí\u008c\u0093\u0091\u009c5þQL\u0080ití(\u00034\u0082\u0089±Øµ\u0081\u001e[n<\"fd\b\fA\u0011)ä\f¨¾`z\u009fEP\u0086ÀÎ\u0091sE\u0088Ã\u009d\u0090:\u0092¼\u008d $V¤Î³\u0006ãVA\u0089ä\u0017ëT\u001bý\u009evèsI¼\u008d\u0012ãr(qc·Öm\rdã\u009böé&Ú×ù\u008f\u007fÃ BÚzîSÞËúø\u001f\u001dÌóf\u0007¾ÄÉ<ß\u009c\u0080\u000b÷\u00adÄ\u0011~9º ÄEt\u001f#À\u0001;R oô>\u009e\nÁE.wUbyAÞë\u000eÄ\u001dYÝ÷\u0018Õø\f\u0010¼gÖZB.ÆG¦\u00944#Fès\n\u001e¯Mº T\u0095ÅD7\u0010\u009eË½ïe¶\u0090¹\u0084\u008dÇWI)øËù\u0014K^\u000fá¾S·¨Ç\u0095þ<äÚ\u0091òæ¼\u0004pý\u0011\u008d(¿´Ö\u0099Ú¨sà\u000bDâ\u0085\u00ad\u007f}ÜÞ½Ô\u007f<\u001cÊâ\u0088Q¼ã\u0095À\u0016_»\u0010zçÁ\u001dba\b\u0080/\u000fõAó\u009cÓ\rtô \u009eúÔ2aÙ\u001bV\u0005\u0006\u0004ß\u0004;£\u0003Üð´\u0006¹âa@î÷\u0006Úß=nÿ§\u0005\u009cä½êY)End}N\r\u001d\u000fï&<\u0080F\u0090\\\u0096\u0003\u0096ÍC³Ò!S¬+|\u0007\u0015Ò\u008c43nÎÞDi«ã\"\u001f:~pË-§ã\u0083\u0007q>\u0015ê¢\u001b\u0005T¶oò·ïÇtØ±'\u009b\u0013ö¥\t#\u0015 \u000f=ç¦A₉(o\u008e²|\n\u0085°\u0082\u008eÚF\u0086ÿÂ7E\u009d\u0001í\u0081Kë\u000b\u0016\u001b\u0084\fDuÎmN\u0006¦\u0014HÒ\u009d\u001e¯\u0006¹¬r!ý\u00036\u008e.°®¬Ö=Ñ4Êuø\u0019\u0099\u0011\u000b§!§)*ðQ\u009eÅ_×\u00adK\u001f\u000fwNºöÒLÐ_Ãïü(\u009dÎùRoåû\u008d\u0000ê\u0080\tÆÖM\u0083}X´M¡\u0005ø°û\u0082\u0082\t+\u0082Å\fÁ)Þ\u0093w\u000bû\u0011\u000f¦no\u0006\u001d{Ó\u008a\u0004¶'|\u0091\u0003%~¨\u0005úQ]§¬\u0005WÁ\u0098$Ñ\b\u001eèVºQ\u0016Áá\u0006\u0001ïB· ò\u00067d°\u0090Ôí\u0005[6u\u001bN\u0006T\u0005Å)»´\u0006GÐ\u009d½8ç\u000e¹FEÔf%\u0086¹ð\\zÞûx\u000eÉëoÊ\u008c\n\u00936/§Zõ3ý\u0004\r¨0ò>ïÚMm»⁷=9í^÷´®`ÃnBûoß\u000bHF\u0014\u0015U\u0095\u0097P7\b\u0091\u000eâe\u0089èêÀ\u008a)r\u0004P0»³èbdÛO\u0002U\u000f\u0097\"?P÷ë©\u0006Vc\u009cÜW\"\u000f!CwÎ0üMJ«\u0094*Ï¹\u0010O\u0005ü\u0006ò&'\r\u0097aÜ,u\u0082Ã«çB\u0091.þ\u0004\u000fo¢À\u001a]¯\u001cìtÍ\u008d¹\u0080Ã\u001f\rXj\u0091\u0091Ox\u001e\u000b¹²`Qø÷\u000fßf\u009axà(\u009c\u0087OÞé5:ËÝ\u0006÷\rûÀ\u0093W\n\u0099\t\u001cëêØu\u0007\u009f¶\u0006iÞàA\u0092â/ \u0013AE=\u0000PÈ[h\r\u0018\u0007°\u008e\u0085³X\u0012Îñ®âû\\\u0091\u008c_\u000bZ\u0006À\nq¥qÁRºû×é/?=©]\bo«×Ñ\u001c!³$\u0006Pñ=SÁ¦\u0004®=YE\u0005TG°\u0017ó\u0004¡Ô è\u0002\u0084@\b}\u0097ÈD`ñFp\u00040\u0098\u0015¬\b\u009aEhõ\u0000\u0017Ô\u00005äe6\b\u001d*\\[ìi]r<¦óCj\u0002É?=Xh®%à¤êÏ\u00134\u0082Ù÷È¶à#¸\u0018\"Í\u009a¯åM§%ô¼Ð\u000f\u0080\u00070v.\u0080\u0093Õ?\u001bHÚXö\u0098Ô°¨\u0096ÖH{Çö\u009dVÜSHºé\u0088\u008b\u0081\u000e¨\u0006\u0016\u0086~\u008eb»G:ð¼·uT\u0002a7Û« ¾r,₻\u0012³±\u001d¿ô\u0018\u007f#x§9\u001aÎ!C\u0016FÍ\u0004\u0082\u0011ÄP.%½iüjè\u00adªOÑ\u0004\u000fâ\u0014%¼\u0013\u001d\te\u001aÌ[/\u001fý\u0015Ú\u0089Ú\u0085üèÚ$ìÁ1¥\u001bø\u0095\u0096Ê°s\u0002\u0000R\u0005\t\u0087ÍÅ×\u0005s\u000e\u001cBW\u0006|\u008cà´0\u0018<\u0089%N\u0003¡0r\u0003Ü'RY\u0099:Äv'\u0093¬Ö«ú\u0090\u0097\u001d\"\u0005÷ßm®]av\u0014\u008eôs+\u0098$:º\u0003J±ß\u009c\u00adm\"vrXô\\x:\u009f\u0098\u0006D®Á3Az\u0005`\fÆ¦Í\u0006\u00021\u0006Î¤\u001c\u0005õ×Úq\n\u00063+\u0087Csï\bË Å9\u0001\u0084ëj\u0003¤\u0096N\u0006\u0091ç#o¦$\u0005teà(\u0011\u0006ùpò\u0094ÐY\u0006¨É\u0083\u001a¾\u0014\u00194¥\u0000\nö@áY¿,\u0019J\u0001M03Èç-Z\u00162ZÌÜ\u0004l[Hõ0îèçÚ.Q/\np\u0086)àÙ9:ºÇ\u0017yè\u008e)Lnïà[ê\u0019pÅ\u0085´0cÔ'¦\u008bPÖ\u001f\u0097\u0005ÎÙ\"z\u0004\u0086\u000b9%\u0005é\u009a\u0007\u008e\u0000\b¦~©ñ\u0015²èK\b\u009c}A\u0086\bÖ e\u0017\u008d\u009fÔÐèG?UÏ{\u00adÉ6[ru\u009cL\u0002)ñ\u008c®\u0004à\u009fÜÐ\u0005ì©y¬û\u0015°\u0012ÅzòU\u0014·¢\u00977è³-ÇÒ\u0084\u009a+\u0096ì\u0011Ë\u0091\u0094$\\\u0012ß\u0006Uá¥<M⃙0¢\u000b\b\u0016Uø\u000eùÚ\u000f[\u0007}\u0096º\u0093\u001dBù\u0006¥ïÑÞ\fß\t\u008c\u0082¿3V-JQó\u0007jV?I2\u009dw\u0003Û\u0095U\u0004@\u0007\u0017Ò\u0002+Õ\u0006â\u008dY5Éò\b{!\u0000Ù B\\\u0010\u0007\u007fªÁUÖ\u00ad·\u0006ù,J\"Â\u0014\n\u0001~§n'F\u0001s4l\u0007)\u008a\u000bQ\u008f-\u009c\f\u0084GõËÌ-¦*Z\u0088\u0004F\n;\u009d&\u0014G\u0086\r\u0003¤y\f\u000bÆ\u00044¢Ð|Îñ Ò\u008c\u0005\bjoÔà\u0005*ø\u001b\u0082¡\u0007¾©¸Ú7n¦\u0004èM\u000e\u0016\u0004\u0005V,(.\n,\u0085.\u0000\u0005¦\u001eåeüÙ\u009e§\u0081¬üó½\u0098Úg÷\u0090Ê²\u0014â/m4ç$·5\u008fb{\u000e±\u0083S\u0018ç½Ô\u0006\u0011\u0086k6\u0014Ú\u0005Ø\u009c§6G\u000f¬\u000bçÑ8\u0083Aû¦D\u0089\u0085\u0098dñ\u0007_\u0090\u008fD¦M#\u001d2\u0019g,ì\r &Þé\u0011è\u0085\u0010ê\u009f\u0091Ð8I\"K\u0097ª(þµ\u001b\u001cGo/^(©\u0001\u0014õ\u0080uP%\u0003\u0007&\u0011òÉ°Ðt\u0080¼>\u0098J®yÝë\u001f «\u0096U\u0003\u0092\u0089]ÔBî\u009dßx¸\u008fz#¼ ¹\u001bÖ\u008aYË÷2¢\"\u0084VEÈcWç)SØ\u0013;\u009bIt\u0083+\u0097Sõa\u001a\u0007'Ù\u0006mÂ/R\u0005nGÓ5\u009a\u0004F\u009c¹c\u0005p¬LrÜ\u0005\bd\\>\u000f\u0004K;\u0000M\u0003Z¦¢\tLn[äK\u009aHìX\u000b¿á\u009d\u009bdäºÓ\u0019\u0011\u0094\u0006\u0086\u0091ÕSV%\u001a#sÔXØâ\\\u00890ö\u009e\u0096vð\u008a%;\u0086E¼\u0091mxÆ\u0013\u009e\u0010\u0016H+\u000e'd©\u0087Çx6 è\\¢Ö\u0004u¼Vz\u0012\u008bN\u001a@\u0014çcÜûXIåÀÞ\u0082é~2\bC-wøã¶¨4\u000309¤\u0004$é\u0017X\nTÞ\rzrÄ«#af\u0006t·\t[y}\u0005ö+³\u0083\u000f\u0006KE?\u0018#º\u0004rý¢ì\u0006¸¥x\u0091#¼\u0006\u0090\u0089\u009c\u0085Q\u0096\b`?é·úþ\u0013\u008e\u000e÷û¢Üp^\u0087ì~¦\u0092Ùûï\u0011÷°\u00ad°{}%²\u0087*êùW\u0012Éæ\u20cf\n\u0086\u0013\u0000\rs\tf\u0084Öq\u0003DØY\u000b\u009ekäÒ¬G·>Íc\u009a\u0006U¢o\u000e/Ì\u000bý\u0003\u0085ÄV\u0083¿wd¯`\u0004 \u009fs^\t\u009e0¸\u008f@\u001eéãª\u0007\u008fO\u009e\u0006óõ>\u000e-,e\u001cx\u000f\u000bí©¿á½Aÿ\b cµ\u00adÒp¬\u0015\u0004úC§\u0085\u0007W\u008d\u0007§.b\u0091\u0013\u0018VºÐ=\u0011ê:¦î'}u\u0015\u000el\u0099\u0097⁽\tr\u001c%ùâP\u0088þW\u001a£;óÆ\u00adSPÑ\u001e8\u0012Pãðô¢Ù\u001aÌ\u0088ßïn\u000fñC\b:\u0014Ë4\u0091ãå\u00ad\t×¤ZÈ2± \u0080¸\u001fü,C`|tp\u0098mdùD©\u00170¼\u0002\u0000Ë\fÁu¨(\u0098El¼.\u0016å(\u007f\u008f\u008a\u001dsëJl¾wúmù\u001eWW_¤¤<o \b¡^i7Ä\u009ehuïßZî\u0006;ü\u001ed\u0003²Jr&(\u0083µFáiÝ³:µê\n\u0012r\u0097I(Ù¥\u0093\tÔ}\u0018M\u0092\u0012þ\u008d¥k»ÅÑ\u000b\u0014¨é\u0006\u007fX¾¬\\Å\u0004´-µ\\1\u0083H(\u0096\bàÒ\u001dþ\u001cüïÙ\u0015â%YÜ ÷\u00972\u000e»ë\u001b=\u0090¾ü\u0016Ü\tðà\u001díO-£!<<ç+É&íë\tìa=\u0006\u008d\u0096¶\u00167\u0003\u0004\"i\t÷Ú,r¥H\u0095¶ã\u0003Óò\f\u0005\u000bõW5~\n/às? ã/§óö\u0006;KíÎÂ\u0098\bHÏ\u0016ébpø£\u0006ä/\u008dab\u0011\r¾9ä>qëx©³Û8wÂ\u0011\u007f{~\u0088Ð0ó~\u0082cx\u0005\u0019\u008c o‗";
      int var20 = "æ\u009f\n\u0017±\u0092²\u009d¿B\nÊ\u0085\u0004ÁË\u0092\f\u0011W1\u0088ly\u0089:\u0089¢\u0088[\u009að{ù\u001a!\u0005ý\u0085¼\u0082\u0005\u00042µ7F\u0006¼\b\u0001\"î@\u0004¬k$ª\u0011 á\u009e«\u0012\u0010\u0087Ð±!q)Ïñ2y[\bz\u0094ªÂ\u0092P\u001e[\u0017Ò&\u001eiú'\u0010Ç\u0096AÏ¦zñ\u00adñ·)¶\u0083Ô\t\u0095\u000b\u009eN\t+\"Þ<\u0013¸\f¡\ré^\n¦>\u0013\f9\u001cÎ©\u0012]@\u008e¢¢É¢\u001a9T¶ï=ÔNîSO\u0005\u0089bHÌdEÂé\r\u001c\f¿©Ù>\u0090rÝ\u0014ÁB7ê@Kmãñ\u0088Ð\u00106\u0091'`9\u000f'\u008cÒ\bë¦æ\u00957\u0091\u0006\u00977·REm\u0006½\u0080Å\u0095z\u0085\u0006+MRÄ,T\u0017Ç\u0081LîOá¡\u0087oû\u00adTâ·\u00ad9×\rÊ¥£.Í\u0006\u0003òÎÉ\u0012J\u0006}ïîVP\u0006\u0003rnN\u0007¢æ\u0091ú§\u009aÖ\u0005`µ¶\u0015ª-Êóîg*¼F\u0097ùc[üûý4-\u0085-Æ\t%V¾¨ávÎ¬\u007f\u0083{É%\u008b©\u0083¡4(@·X\u0002[Ð\u0006Zèq¹È,\u0007Ù\tÖ7\u0014pÖ\bÈl\u0095;Z\u0002\u009c\u0091\u0016Å\u009aäð¸Û\u009eOZ¾éd\u0082XMYÕ1\u0006,í¦\bô\u0016ûá\rk\u0089\u009a\b«ÒMyÖ\u007f,¥\tw´\u009ffG\u0014Êwf\bú.gæ\u0093\u008c\u0084Û\u0006ëØ\u0016\u0092Á\u009e\u0003\u0089Éë\u0004\u000f#¿²CCµ.^¡\u000e\u0087÷jÿ\u0089Üa\u008ehuo\u0084Æðô\u0018n\r|Y_ï=Â\u001c7vA\u008e5¢Ä\u0011òtZMÑ¨þ6\u008f\u0080á\u0084\u0089Þqg:ÛÆ\u0003n\t¶\rÐQ\u0014Æ\tÖ\u008dôÖ9\u0012nQ\u0093\u0007rÕ+\u0095Y|\u20c7\b?{Ü2\u0096ï\u0006\u001f\nçÜïö\u009b\u0012\u008cwË\u0084\u0006#\u0090^¶-Í\u0006£\u0089ó\u009c&\u0085\u0005ò+²P87\u0002\u00812,\u00840\u0010\u0003\u00906Ê\u0012¢YÛ_\u008bYÚ¨\u0094X\u00ad\u0007\u0015K\u0007¦¦ëâÊâ\u0003$~ºÁÚñ5½<LìV\u009eÈûM\u001dÖÚ\u001a\u001a\u0015Èªu¬åtý\fÙæÝ\u001a\u008c Y7ZÀDÐ.\u0006,Ñî³Þº\u0004ä\t33\u0006\u009aÝßY{¤\u0003âáØ\tQ\u0019\u0004,al¯\u0017)\n\u008bú\u009cI]¿ÿ³QX\u001aý±Zf\u008cÄÝÉ\u000e\u0086\u008b¸!|2é#ßáW\u001aÉé\u009bÑÁ\u0005ìj\u009e\u007fA\b¬ß\u008a¦\\}_M\bQ\u0016¿elíf\u009e\u0004\u0013Ê4ô\u0005a\u008d^\u00ad\t\u0005\u0018Þ9\u0006Ç\u0007À6\u0092a-m\u0016\u0004ÅTNâ\u0013×eÍÁßô\n ÓZµä½ÝÉ\u008a\u0080^\u009b\u0004¥\u0092B:\u0003¦:v\u0004r¸\u0086D\n\u001bì\"0ß\u001c\u0007¯\u00adõ\t2Ö|~iÔ\u001d\u009a\u0092\u0006\u008fI\u0086x\tk\u0010g,ÒH8K3>\u0096Âcùéº\u001c_\u0003@\u0083& d¼\u0001|\u008f'°\u0018'¦®Ú\u009cÕ¹Ù\u009e,\t#\u0090X\u0082mÈQ\u0090-Ü\u0001?\u0003\u0006× \u001b2àÁ\u0004\n\"¨_5%\u0097\u009eV5ÑÓ?¦ì\u0094õ\u009c´`Ìmí¼\u0000\u00886\u009f¢¥\u0003{\u0081Sº\u0005\u0092b\fÌc\u0017nõ\u009d\u0012«sa\u009cÊ5\u0012Ã*ùñÓ\u0003Ö÷õG\u008aÃ\u00012Ú\u0001øÝ£P{äãñj°ÏR;\u009açÉ ~\u000b5ÁÒ\u0089\u00ad=ºIØDm\u001dA\u0080\u0003<\r\u001d\u0011\u008d\u0080\u0016r\u008aS`D\u0003\u000b\u0089\u009fîZ[Â<\u009a4ÉZaD7.9¼\u0004\u0017\u0002\u000b[\u0002\u0081^\u0006k\u009db\u0098+x\u0005j\rO,î\fí\u000fÈL\u008a\u0083ò^\u0094Õ\u001b\u0010\tQ®\u0004Úa²¯Ì)\u0010ÞËè¿\u0084\u0011ýV\u0011\u0096vgÎh\f\u009e\bÐÓ¦GmKf\u0092!N\u0013ÐJÀ'ê~¼¤\u001eÃ,\u0099¥÷5´\u0004Ý1ÂâÚ\u0010\u0088\u0089ô\u008a\u008a_Î\"\u000b\u0096\u0002\u0096íë·2ÂÕ\u0019V\u0015~Eô)´\u0099\u00adV\u0095Àã\u0013T\rÑ~Áë\u0098\u0099\u009e\u000e¶KÎRA/ºgùÂ?¶à»\u0005Tçë\u0088l\u0011£¤úy\u0091Dx\u0095(Ù\u008cl~lï\u001a‸\u0005«A7Ï³\u0006´\u0091<\u0091üw\u0004\u0092\t7\u0002\b\u0097f\u0095zË63\u0088\u0013ýaÍ0{³ïf`//sá:¦\u0094ús±\u0011ÂõÒ)\u009b@¶Ú\u0097`µ\u0001Wô!Ù9\u0006Ç%\u0089DÀE\nÙÓþ\\JKbÚ\u0001L\u0002{J\u0017(\u001a\u0096v@JÛ\u0002ÍÁÄê\u0001\u008e\u00ad-6\u0085Mñ\u0013%£\u0006/ s7 ±\u0005S\u00134ÿD\bÂ\u000e\r\u0085ø`3\u0096\u000e\u0085vÂÒ\u0096å\u0098¡3_\u0002¾ôt\u0005\u00ad\u0018É\u009c4\u0006é»·Ð\u0089[\u0004CÔÍÈ\u0004\u009f0 %\u0014í\u00950V©\u0093r~ðî6´Ð©\u0095»\u007f8¸\u0096\nâa\u008cCâÀT½\u0090V\u0006¤\u000b\u0091åÐè\b\u001d\u008b<[R\u0000\u000fa\u0004#(¬V\u0005\u0002¸<\u0088\u008a\u0006ã\u0007-G.¸\u0007î\u001f4øÀ5\u0098\u0007¨Ì\u0099/Û\u0080¬\nPdx\u0090Í§9à¢8\u0007øý\u0001\u001bÆx£\u0015Â\u0087AØòu¬4tí\u0007ê\u000f¼ÁS½,\u0085_\u0091DX£×\u0099îY&\\-Æ>\u001eF\u008e81\u0010²÷4±Ç\u009bQ\u0017ËP®ç¦L\u0083DÉ\u0092¨\fv6ëÅ\u0089\u008crÑRkâDøÌ³luò\u0084ïç\u0096\t×^=\u007f®!\u0094)\r>E[\u009a¼)µ\u001f\u0085G\u0096Í\u001f\t\u009f\u0089fh\u0018%\u0018â4\tµL\u001e?+\u0082²\u0081h\rLãûÌ» 1\u009d¶Ø_\u0018z\u000f\u0082öéÄW\u0093îwO¸1ÃÝc4\u0010oË¬Ï\r\u009c/\u0011\u009b^\u0093z²Ãío\fe%É\u0087K¤E\u0018X¼½â*Ðö~\u0088\u0098Ôäí\u008c\u0093\u0091\u009c5þQL\u0080ití(\u00034\u0082\u0089±Øµ\u0081\u001e[n<\"fd\b\fA\u0011)ä\f¨¾`z\u009fEP\u0086ÀÎ\u0091sE\u0088Ã\u009d\u0090:\u0092¼\u008d $V¤Î³\u0006ãVA\u0089ä\u0017ëT\u001bý\u009evèsI¼\u008d\u0012ãr(qc·Öm\rdã\u009böé&Ú×ù\u008f\u007fÃ BÚzîSÞËúø\u001f\u001dÌóf\u0007¾ÄÉ<ß\u009c\u0080\u000b÷\u00adÄ\u0011~9º ÄEt\u001f#À\u0001;R oô>\u009e\nÁE.wUbyAÞë\u000eÄ\u001dYÝ÷\u0018Õø\f\u0010¼gÖZB.ÆG¦\u00944#Fès\n\u001e¯Mº T\u0095ÅD7\u0010\u009eË½ïe¶\u0090¹\u0084\u008dÇWI)øËù\u0014K^\u000fá¾S·¨Ç\u0095þ<äÚ\u0091òæ¼\u0004pý\u0011\u008d(¿´Ö\u0099Ú¨sà\u000bDâ\u0085\u00ad\u007f}ÜÞ½Ô\u007f<\u001cÊâ\u0088Q¼ã\u0095À\u0016_»\u0010zçÁ\u001dba\b\u0080/\u000fõAó\u009cÓ\rtô \u009eúÔ2aÙ\u001bV\u0005\u0006\u0004ß\u0004;£\u0003Üð´\u0006¹âa@î÷\u0006Úß=nÿ§\u0005\u009cä½êY)End}N\r\u001d\u000fï&<\u0080F\u0090\\\u0096\u0003\u0096ÍC³Ò!S¬+|\u0007\u0015Ò\u008c43nÎÞDi«ã\"\u001f:~pË-§ã\u0083\u0007q>\u0015ê¢\u001b\u0005T¶oò·ïÇtØ±'\u009b\u0013ö¥\t#\u0015 \u000f=ç¦A₉(o\u008e²|\n\u0085°\u0082\u008eÚF\u0086ÿÂ7E\u009d\u0001í\u0081Kë\u000b\u0016\u001b\u0084\fDuÎmN\u0006¦\u0014HÒ\u009d\u001e¯\u0006¹¬r!ý\u00036\u008e.°®¬Ö=Ñ4Êuø\u0019\u0099\u0011\u000b§!§)*ðQ\u009eÅ_×\u00adK\u001f\u000fwNºöÒLÐ_Ãïü(\u009dÎùRoåû\u008d\u0000ê\u0080\tÆÖM\u0083}X´M¡\u0005ø°û\u0082\u0082\t+\u0082Å\fÁ)Þ\u0093w\u000bû\u0011\u000f¦no\u0006\u001d{Ó\u008a\u0004¶'|\u0091\u0003%~¨\u0005úQ]§¬\u0005WÁ\u0098$Ñ\b\u001eèVºQ\u0016Áá\u0006\u0001ïB· ò\u00067d°\u0090Ôí\u0005[6u\u001bN\u0006T\u0005Å)»´\u0006GÐ\u009d½8ç\u000e¹FEÔf%\u0086¹ð\\zÞûx\u000eÉëoÊ\u008c\n\u00936/§Zõ3ý\u0004\r¨0ò>ïÚMm»⁷=9í^÷´®`ÃnBûoß\u000bHF\u0014\u0015U\u0095\u0097P7\b\u0091\u000eâe\u0089èêÀ\u008a)r\u0004P0»³èbdÛO\u0002U\u000f\u0097\"?P÷ë©\u0006Vc\u009cÜW\"\u000f!CwÎ0üMJ«\u0094*Ï¹\u0010O\u0005ü\u0006ò&'\r\u0097aÜ,u\u0082Ã«çB\u0091.þ\u0004\u000fo¢À\u001a]¯\u001cìtÍ\u008d¹\u0080Ã\u001f\rXj\u0091\u0091Ox\u001e\u000b¹²`Qø÷\u000fßf\u009axà(\u009c\u0087OÞé5:ËÝ\u0006÷\rûÀ\u0093W\n\u0099\t\u001cëêØu\u0007\u009f¶\u0006iÞàA\u0092â/ \u0013AE=\u0000PÈ[h\r\u0018\u0007°\u008e\u0085³X\u0012Îñ®âû\\\u0091\u008c_\u000bZ\u0006À\nq¥qÁRºû×é/?=©]\bo«×Ñ\u001c!³$\u0006Pñ=SÁ¦\u0004®=YE\u0005TG°\u0017ó\u0004¡Ô è\u0002\u0084@\b}\u0097ÈD`ñFp\u00040\u0098\u0015¬\b\u009aEhõ\u0000\u0017Ô\u00005äe6\b\u001d*\\[ìi]r<¦óCj\u0002É?=Xh®%à¤êÏ\u00134\u0082Ù÷È¶à#¸\u0018\"Í\u009a¯åM§%ô¼Ð\u000f\u0080\u00070v.\u0080\u0093Õ?\u001bHÚXö\u0098Ô°¨\u0096ÖH{Çö\u009dVÜSHºé\u0088\u008b\u0081\u000e¨\u0006\u0016\u0086~\u008eb»G:ð¼·uT\u0002a7Û« ¾r,₻\u0012³±\u001d¿ô\u0018\u007f#x§9\u001aÎ!C\u0016FÍ\u0004\u0082\u0011ÄP.%½iüjè\u00adªOÑ\u0004\u000fâ\u0014%¼\u0013\u001d\te\u001aÌ[/\u001fý\u0015Ú\u0089Ú\u0085üèÚ$ìÁ1¥\u001bø\u0095\u0096Ê°s\u0002\u0000R\u0005\t\u0087ÍÅ×\u0005s\u000e\u001cBW\u0006|\u008cà´0\u0018<\u0089%N\u0003¡0r\u0003Ü'RY\u0099:Äv'\u0093¬Ö«ú\u0090\u0097\u001d\"\u0005÷ßm®]av\u0014\u008eôs+\u0098$:º\u0003J±ß\u009c\u00adm\"vrXô\\x:\u009f\u0098\u0006D®Á3Az\u0005`\fÆ¦Í\u0006\u00021\u0006Î¤\u001c\u0005õ×Úq\n\u00063+\u0087Csï\bË Å9\u0001\u0084ëj\u0003¤\u0096N\u0006\u0091ç#o¦$\u0005teà(\u0011\u0006ùpò\u0094ÐY\u0006¨É\u0083\u001a¾\u0014\u00194¥\u0000\nö@áY¿,\u0019J\u0001M03Èç-Z\u00162ZÌÜ\u0004l[Hõ0îèçÚ.Q/\np\u0086)àÙ9:ºÇ\u0017yè\u008e)Lnïà[ê\u0019pÅ\u0085´0cÔ'¦\u008bPÖ\u001f\u0097\u0005ÎÙ\"z\u0004\u0086\u000b9%\u0005é\u009a\u0007\u008e\u0000\b¦~©ñ\u0015²èK\b\u009c}A\u0086\bÖ e\u0017\u008d\u009fÔÐèG?UÏ{\u00adÉ6[ru\u009cL\u0002)ñ\u008c®\u0004à\u009fÜÐ\u0005ì©y¬û\u0015°\u0012ÅzòU\u0014·¢\u00977è³-ÇÒ\u0084\u009a+\u0096ì\u0011Ë\u0091\u0094$\\\u0012ß\u0006Uá¥<M⃙0¢\u000b\b\u0016Uø\u000eùÚ\u000f[\u0007}\u0096º\u0093\u001dBù\u0006¥ïÑÞ\fß\t\u008c\u0082¿3V-JQó\u0007jV?I2\u009dw\u0003Û\u0095U\u0004@\u0007\u0017Ò\u0002+Õ\u0006â\u008dY5Éò\b{!\u0000Ù B\\\u0010\u0007\u007fªÁUÖ\u00ad·\u0006ù,J\"Â\u0014\n\u0001~§n'F\u0001s4l\u0007)\u008a\u000bQ\u008f-\u009c\f\u0084GõËÌ-¦*Z\u0088\u0004F\n;\u009d&\u0014G\u0086\r\u0003¤y\f\u000bÆ\u00044¢Ð|Îñ Ò\u008c\u0005\bjoÔà\u0005*ø\u001b\u0082¡\u0007¾©¸Ú7n¦\u0004èM\u000e\u0016\u0004\u0005V,(.\n,\u0085.\u0000\u0005¦\u001eåeüÙ\u009e§\u0081¬üó½\u0098Úg÷\u0090Ê²\u0014â/m4ç$·5\u008fb{\u000e±\u0083S\u0018ç½Ô\u0006\u0011\u0086k6\u0014Ú\u0005Ø\u009c§6G\u000f¬\u000bçÑ8\u0083Aû¦D\u0089\u0085\u0098dñ\u0007_\u0090\u008fD¦M#\u001d2\u0019g,ì\r &Þé\u0011è\u0085\u0010ê\u009f\u0091Ð8I\"K\u0097ª(þµ\u001b\u001cGo/^(©\u0001\u0014õ\u0080uP%\u0003\u0007&\u0011òÉ°Ðt\u0080¼>\u0098J®yÝë\u001f «\u0096U\u0003\u0092\u0089]ÔBî\u009dßx¸\u008fz#¼ ¹\u001bÖ\u008aYË÷2¢\"\u0084VEÈcWç)SØ\u0013;\u009bIt\u0083+\u0097Sõa\u001a\u0007'Ù\u0006mÂ/R\u0005nGÓ5\u009a\u0004F\u009c¹c\u0005p¬LrÜ\u0005\bd\\>\u000f\u0004K;\u0000M\u0003Z¦¢\tLn[äK\u009aHìX\u000b¿á\u009d\u009bdäºÓ\u0019\u0011\u0094\u0006\u0086\u0091ÕSV%\u001a#sÔXØâ\\\u00890ö\u009e\u0096vð\u008a%;\u0086E¼\u0091mxÆ\u0013\u009e\u0010\u0016H+\u000e'd©\u0087Çx6 è\\¢Ö\u0004u¼Vz\u0012\u008bN\u001a@\u0014çcÜûXIåÀÞ\u0082é~2\bC-wøã¶¨4\u000309¤\u0004$é\u0017X\nTÞ\rzrÄ«#af\u0006t·\t[y}\u0005ö+³\u0083\u000f\u0006KE?\u0018#º\u0004rý¢ì\u0006¸¥x\u0091#¼\u0006\u0090\u0089\u009c\u0085Q\u0096\b`?é·úþ\u0013\u008e\u000e÷û¢Üp^\u0087ì~¦\u0092Ùûï\u0011÷°\u00ad°{}%²\u0087*êùW\u0012Éæ\u20cf\n\u0086\u0013\u0000\rs\tf\u0084Öq\u0003DØY\u000b\u009ekäÒ¬G·>Íc\u009a\u0006U¢o\u000e/Ì\u000bý\u0003\u0085ÄV\u0083¿wd¯`\u0004 \u009fs^\t\u009e0¸\u008f@\u001eéãª\u0007\u008fO\u009e\u0006óõ>\u000e-,e\u001cx\u000f\u000bí©¿á½Aÿ\b cµ\u00adÒp¬\u0015\u0004úC§\u0085\u0007W\u008d\u0007§.b\u0091\u0013\u0018VºÐ=\u0011ê:¦î'}u\u0015\u000el\u0099\u0097⁽\tr\u001c%ùâP\u0088þW\u001a£;óÆ\u00adSPÑ\u001e8\u0012Pãðô¢Ù\u001aÌ\u0088ßïn\u000fñC\b:\u0014Ë4\u0091ãå\u00ad\t×¤ZÈ2± \u0080¸\u001fü,C`|tp\u0098mdùD©\u00170¼\u0002\u0000Ë\fÁu¨(\u0098El¼.\u0016å(\u007f\u008f\u008a\u001dsëJl¾wúmù\u001eWW_¤¤<o \b¡^i7Ä\u009ehuïßZî\u0006;ü\u001ed\u0003²Jr&(\u0083µFáiÝ³:µê\n\u0012r\u0097I(Ù¥\u0093\tÔ}\u0018M\u0092\u0012þ\u008d¥k»ÅÑ\u000b\u0014¨é\u0006\u007fX¾¬\\Å\u0004´-µ\\1\u0083H(\u0096\bàÒ\u001dþ\u001cüïÙ\u0015â%YÜ ÷\u00972\u000e»ë\u001b=\u0090¾ü\u0016Ü\tðà\u001díO-£!<<ç+É&íë\tìa=\u0006\u008d\u0096¶\u00167\u0003\u0004\"i\t÷Ú,r¥H\u0095¶ã\u0003Óò\f\u0005\u000bõW5~\n/às? ã/§óö\u0006;KíÎÂ\u0098\bHÏ\u0016ébpø£\u0006ä/\u008dab\u0011\r¾9ä>qëx©³Û8wÂ\u0011\u007f{~\u0088Ð0ó~\u0082cx\u0005\u0019\u008c o‗"
         .length();
      char var17 = 2;
      int var26 = -1;

      label88:
      while (true) {
         int var10000 = 8;
         String var10001 = var18.substring(++var26, var26 + var17);
         byte var10002 = -1;

         while (true) {
            label83: {
               char[] var54 = var10001.toCharArray();
               int var10004 = var54.length;
               int var22 = 0;
               int var57 = var10000;
               var46 = var54;
               int var34 = var10004;
               int var66;
               char[] var74;
               int var10006;
               if (var10004 <= 1) {
                  var74 = var54;
                  var66 = var10000;
                  var10006 = var22;
               } else {
                  var57 = var10000;
                  var34 = var10004;
                  if (var10004 <= var22) {
                     break label83;
                  }

                  var74 = var54;
                  var66 = var10000;
                  var10006 = var22;
               }

               while (true) {
                  var74[var10006] = (char)(var74[var10006] ^ var66 ^ switch (var22 % 7) {
                     case 0 -> 59;
                     case 1 -> 112;
                     case 2 -> 68;
                     case 3 -> 12;
                     case 4 -> 107;
                     case 5 -> 101;
                     default -> 13;
                  });
                  var22++;
                  if (var57 == 0) {
                     var10006 = var57;
                     var74 = var46;
                     var66 = var57;
                  } else {
                     if (var34 <= var22) {
                        break;
                     }

                     var74 = var46;
                     var66 = var57;
                     var10006 = var22;
                  }
               }
            }

            String var59 = new String(var46).intern();
            switch (var10002) {
               case 0:
                  var21[var19++] = var59;
                  if ((var26 += var17) >= var20) {
                     IlIllllIlIllIllllI = var21;

                     long var8 = 9197165380619305520L;
                     long[] var14 = new long[162];
                     int var11 = 0;
                     String var12 = "\u0087ç\u001d\u009c~Û£¶#\u0003~Û4\u0093\u001f\u001a\u0098ìÆ\r_WÅF8¬«\u008a\tª\u0096èÖ\u0007þ6Î²ò\u007f\u0000úV6«Â¦_Ê5Ý\nÌ\u008dã\u0003/\u001c\u001eöº¦ö©ëh0x\u0085w\u0089 \u0092ÞXS¨lÑ\u00ad»\u00183\u0003¼\nÛ\u0007ÊlZ=ÝÆméÉ´¶\u001dDÍ*¶\u0088¶ÀbGã\u0092j¨ËEªÛÇàG\u009a\u0089b±é\u0096\u000b\u0080ÕÔç\"PÕ¤\u0007\r\u0081Â#\u0084k\u0080µ;\u008b\u009fñ]\u0013wv\u0007\u0085·Ñh\u008e\u0088=Z\u009fÄ¥Ü«£Qªª\u009cÜò^q4Õ\u009a¯k'\u0098øTaü?t\u0010Äç\u0095r=\u0012è®ºD\u009dé\u0017åß#_ß&\u0016\"\u009eÇ2å÷ã°\u0005/\"fË$8ä±~ßm¹kpÀ\u001a6\u000bAIýÎ¥Þ1\tÁàtoª[y ÚJ\u001cÊ\u001bB,©\u000f!vZòqÆ\u0091Nhí7'\u0010\u0092tãó*¤ªw&\u0013I0\u007fý\u0090è\u0089\u0001\u0087_¿ic¼\rÞÊ×\u0094.\u000eJ\u008c©ÿ\u0002D$\u0015\u001a±oMgy«\u009d\\¹,©/·£g\u0002WÔ%\u007f\u0080`\u0019`elM\u0086ÈâË5ùÈë£üj\u000eb²{±¤r\u009d}ÇþÔÖ\u001f\u008b÷¸\u0084\u0000á\u0099ÿ\u008b%Î9Nï\u009fè³d«_5\u0091ù_1\u0099¤\u0094\u0013\u0003Åã¸!SYp,Û±+Uõ«¶è\u0013 Ãfdþ÷^c\u0097\u0006ª®>\u0013b~U\u000fÞ`u\u0095\u0088£Cp\u0088xú\u0093\u0087\u0015¶3è\bõ\bgÅ\u0083\u0000ÀV\u0085Ù\u0005F\u000f.\u0080\u009f\u001bÅe*\u001dS\\ÂeÄÓm\u0083Õ^\u001d\nT\u0087\u0013ÉÔõr.êîM\u0014\u0082-è¤\u0085\u0007g5åb\u000e¤BKÒ¨aè@\u0006\u0086\u009e-C\u0010\u007f\u0087ÒªÈ1é¾ªlÜ\u001d\u0099²\u001e\u009e1üõiúEâ\u0000\u000b\b \u0006$s\u0007\u0013¬H\\\u008f \u0010£ñ¢\u00adûe¢.µ¨\u0095dâ\u001eí\u0095Õ\u00adª\u0092¹4°(ì\u009cC7Ê-\u001fL\u000e»\n©J\u000bø\u0082ò\u0099æ\u0006\u008f§Ë\u0085\u0017½¸'ºSr\u009d\u008d\u0082ÃlºQ{1TtxCÔ\u001c¡\u009e\t\u0096\n9\u0093ø\u0019\u008d¢íb\u0013Sv©Î}cYú8,\u008aOí\n[\u001bñ\u008fé¬QíÂqû,d\u0084èï~\u008c\bñC>\u0094~÷\u000e\u0080S.?Åoæ&Ä±xhV\u0002_ÌBÏ\u0016ó\u008ew\u0086Ò5\u0084\u009a¹å8íË¢M\u0082(iw¯µÓâ\b[¾\u000f\u0080çVðf·#\u0014¥ú\u009c\u0089\r÷º\u0017óÔ¡¶d\u0085\u008bX\u0001hU\u0086s-ÑÖ\u0089õ\u0085Gà\u001fM)ë\fp\u0087Ó?@\u009e\u001c¨\u0087Ðì1Jm=\u0012\u001dO{ÙÜæâÿÕÜ´\u0083æL+L&ßRé\u009c{\u000fÑ¦àI\u0098\u0097S\u009dazËYÈf_Sæ\\ày;Ö%$>\u0003õ<µ`Ó9\u008b\u00177\u0002\u009b»\\tKët~GU\u001d\u0094íäó>\u0092\u0012\u008a\u000b2\u009fE\bºÅI\u0090íOÒÍ\u0087\u009d]\u009bÆ¥\u007f\u001dôÔ\u0093ÄÍ\u0098¬\bÓAØ§.7/&úÀ²\u001fe_·¥\u008d\u0081ùwH{Ð\f\u0099s×ã+ãáË\u0089üæ%´å3§ü'\fì\u001b\u0010\u0084Üæ1tg\bÏÃÆ<U\\¾¡IYWÉøF\u0002¯_Ê\u0016pV\u009e\rþb\u0004' \u001fN÷lá\u008co\u0094jôpï\u0090ûr\u008c*(òÑ2\u001cV\u009càûÉÝÏ©ùã\u0093·LU×íZ\f\u008b¨\u0095qQê&\n×ò4\u00ad\u0007L\u008b\u001f3\u0004¹0\u0089Ï\u000f8äS\u0097Ô\u009b×C\u008e>³5\u009aE¤\u0019\u009c°êö¨\u0014{\u0003ø\u000eÑ\u0002®\b#ºÔ\u001dH-AãõyÒ°\u0089\tG(\\)Æ\u008e¡´´dtòh¹±îo\u0088æ\fD®ô\u009e+ô|\u0084xD|a}U\u001080\u0085*üjM>\u00051\b})Ä3ÇÒ\u0006UÓ÷0\rS\u00862Lµr#¥\u0098ÿ9\u0005\u001akpÊÐlW\u0006´ôøZïUÒ\u008c\b\u0095Á\u0001ÖÕ\u0010@?å¹\u008b*ê*iÌÿ!¶zÃöê\u00038\u0080Ø\"¬\u0014\u009ew\u0013(|?\u0007`_\u0017á¢j´·ä,\u001cÒ\u009b\u0080hAàêÕøáéèÈ%\u008dëz\u0016\u0004´6p¾eØyWi~\u008cõ\u001a\u008cC\u0091sæ8m\u001044ï>\u0012_\u0091ðØ¦3ÏA>ÙÉ÷\u0010Tº}½\u0091q¿";
                     int var13 = "\u0087ç\u001d\u009c~Û£¶#\u0003~Û4\u0093\u001f\u001a\u0098ìÆ\r_WÅF8¬«\u008a\tª\u0096èÖ\u0007þ6Î²ò\u007f\u0000úV6«Â¦_Ê5Ý\nÌ\u008dã\u0003/\u001c\u001eöº¦ö©ëh0x\u0085w\u0089 \u0092ÞXS¨lÑ\u00ad»\u00183\u0003¼\nÛ\u0007ÊlZ=ÝÆméÉ´¶\u001dDÍ*¶\u0088¶ÀbGã\u0092j¨ËEªÛÇàG\u009a\u0089b±é\u0096\u000b\u0080ÕÔç\"PÕ¤\u0007\r\u0081Â#\u0084k\u0080µ;\u008b\u009fñ]\u0013wv\u0007\u0085·Ñh\u008e\u0088=Z\u009fÄ¥Ü«£Qªª\u009cÜò^q4Õ\u009a¯k'\u0098øTaü?t\u0010Äç\u0095r=\u0012è®ºD\u009dé\u0017åß#_ß&\u0016\"\u009eÇ2å÷ã°\u0005/\"fË$8ä±~ßm¹kpÀ\u001a6\u000bAIýÎ¥Þ1\tÁàtoª[y ÚJ\u001cÊ\u001bB,©\u000f!vZòqÆ\u0091Nhí7'\u0010\u0092tãó*¤ªw&\u0013I0\u007fý\u0090è\u0089\u0001\u0087_¿ic¼\rÞÊ×\u0094.\u000eJ\u008c©ÿ\u0002D$\u0015\u001a±oMgy«\u009d\\¹,©/·£g\u0002WÔ%\u007f\u0080`\u0019`elM\u0086ÈâË5ùÈë£üj\u000eb²{±¤r\u009d}ÇþÔÖ\u001f\u008b÷¸\u0084\u0000á\u0099ÿ\u008b%Î9Nï\u009fè³d«_5\u0091ù_1\u0099¤\u0094\u0013\u0003Åã¸!SYp,Û±+Uõ«¶è\u0013 Ãfdþ÷^c\u0097\u0006ª®>\u0013b~U\u000fÞ`u\u0095\u0088£Cp\u0088xú\u0093\u0087\u0015¶3è\bõ\bgÅ\u0083\u0000ÀV\u0085Ù\u0005F\u000f.\u0080\u009f\u001bÅe*\u001dS\\ÂeÄÓm\u0083Õ^\u001d\nT\u0087\u0013ÉÔõr.êîM\u0014\u0082-è¤\u0085\u0007g5åb\u000e¤BKÒ¨aè@\u0006\u0086\u009e-C\u0010\u007f\u0087ÒªÈ1é¾ªlÜ\u001d\u0099²\u001e\u009e1üõiúEâ\u0000\u000b\b \u0006$s\u0007\u0013¬H\\\u008f \u0010£ñ¢\u00adûe¢.µ¨\u0095dâ\u001eí\u0095Õ\u00adª\u0092¹4°(ì\u009cC7Ê-\u001fL\u000e»\n©J\u000bø\u0082ò\u0099æ\u0006\u008f§Ë\u0085\u0017½¸'ºSr\u009d\u008d\u0082ÃlºQ{1TtxCÔ\u001c¡\u009e\t\u0096\n9\u0093ø\u0019\u008d¢íb\u0013Sv©Î}cYú8,\u008aOí\n[\u001bñ\u008fé¬QíÂqû,d\u0084èï~\u008c\bñC>\u0094~÷\u000e\u0080S.?Åoæ&Ä±xhV\u0002_ÌBÏ\u0016ó\u008ew\u0086Ò5\u0084\u009a¹å8íË¢M\u0082(iw¯µÓâ\b[¾\u000f\u0080çVðf·#\u0014¥ú\u009c\u0089\r÷º\u0017óÔ¡¶d\u0085\u008bX\u0001hU\u0086s-ÑÖ\u0089õ\u0085Gà\u001fM)ë\fp\u0087Ó?@\u009e\u001c¨\u0087Ðì1Jm=\u0012\u001dO{ÙÜæâÿÕÜ´\u0083æL+L&ßRé\u009c{\u000fÑ¦àI\u0098\u0097S\u009dazËYÈf_Sæ\\ày;Ö%$>\u0003õ<µ`Ó9\u008b\u00177\u0002\u009b»\\tKët~GU\u001d\u0094íäó>\u0092\u0012\u008a\u000b2\u009fE\bºÅI\u0090íOÒÍ\u0087\u009d]\u009bÆ¥\u007f\u001dôÔ\u0093ÄÍ\u0098¬\bÓAØ§.7/&úÀ²\u001fe_·¥\u008d\u0081ùwH{Ð\f\u0099s×ã+ãáË\u0089üæ%´å3§ü'\fì\u001b\u0010\u0084Üæ1tg\bÏÃÆ<U\\¾¡IYWÉøF\u0002¯_Ê\u0016pV\u009e\rþb\u0004' \u001fN÷lá\u008co\u0094jôpï\u0090ûr\u008c*(òÑ2\u001cV\u009càûÉÝÏ©ùã\u0093·LU×íZ\f\u008b¨\u0095qQê&\n×ò4\u00ad\u0007L\u008b\u001f3\u0004¹0\u0089Ï\u000f8äS\u0097Ô\u009b×C\u008e>³5\u009aE¤\u0019\u009c°êö¨\u0014{\u0003ø\u000eÑ\u0002®\b#ºÔ\u001dH-AãõyÒ°\u0089\tG(\\)Æ\u008e¡´´dtòh¹±îo\u0088æ\fD®ô\u009e+ô|\u0084xD|a}U\u001080\u0085*üjM>\u00051\b})Ä3ÇÒ\u0006UÓ÷0\rS\u00862Lµr#¥\u0098ÿ9\u0005\u001akpÊÐlW\u0006´ôøZïUÒ\u008c\b\u0095Á\u0001ÖÕ\u0010@?å¹\u008b*ê*iÌÿ!¶zÃöê\u00038\u0080Ø\"¬\u0014\u009ew\u0013(|?\u0007`_\u0017á¢j´·ä,\u001cÒ\u009b\u0080hAàêÕøáéèÈ%\u008dëz\u0016\u0004´6p¾eØyWi~\u008cõ\u001a\u008cC\u0091sæ8m\u001044ï>\u0012_\u0091ðØ¦3ÏA>ÙÉ÷\u0010Tº}½\u0091q¿"
                        .length();
                     int var10 = 0;
                     label62:
                     while (true) {
                        int var36 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var36, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var28 = var14;
                        int var37 = var11++;
                        long var50 = ((long)var15[0] & 255L) << 56
                           | ((long)var15[1] & 255L) << 48
                           | ((long)var15[2] & 255L) << 40
                           | ((long)var15[3] & 255L) << 32
                           | ((long)var15[4] & 255L) << 24
                           | ((long)var15[5] & 255L) << 16
                           | ((long)var15[6] & 255L) << 8
                           | (long)var15[7] & 255L;
                        byte var60 = -1;

                        while (true) {
                           long var71 = var50 ^ var8;
                           switch (var60) {
                              case 0:
                                 var28[var37] = var71;
                                 if (var10 >= var13) {
                                    arr7 = var14;
                                    arr8 = new Integer[162];
                                    intVal27 = 122;
                                    intVal25 = 450;
                                    intVal23 = 160;
                                    intVal29 = 207;
                                    intVal20 = 1280;
                                    intVal26 = 905;
                                    intVal24 = 490;
                                    intVal28 = 332;
                                    intVal21 = 780;
                                    intVal22 = 346;
                                    long var0 = 524899456928844103L;
                                    long[] var6 = new long[10];
                                    int var3 = 0;
                                    String var4 = "K\u0012!pC¥\u0001\bjÊµMoÎd\u0096±\u008aÈø©oð-@up\u0018S;\u0014`}Y@(h\u0097õ8\"læa½PàPø\u0010!Õ\u00ad·s¤=\u0084\u0080\u0007þÍ\u008cr";
                                    int var5 = "K\u0012!pC¥\u0001\bjÊµMoÎd\u0096±\u008aÈø©oð-@up\u0018S;\u0014`}Y@(h\u0097õ8\"læa½PàPø\u0010!Õ\u00ad·s¤=\u0084\u0080\u0007þÍ\u008cr"
                                       .length();
                                    int var2 = 0;
                                    label52:
                                    while (true) {
                                       int var39 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var39, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       long[] var29 = var6;
                                       int var40 = var3++;
                                       long var52 = ((long)var7[0] & 255L) << 56
                                          | ((long)var7[1] & 255L) << 48
                                          | ((long)var7[2] & 255L) << 40
                                          | ((long)var7[3] & 255L) << 32
                                          | ((long)var7[4] & 255L) << 24
                                          | ((long)var7[5] & 255L) << 16
                                          | ((long)var7[6] & 255L) << 8
                                          | (long)var7[7] & 255L;
                                       byte var62 = -1;

                                       while (true) {
                                          var71 = var52 ^ var0;
                                          switch (var62) {
                                             case 0:
                                                var29[var40] = var71;
                                                if (var2 >= var5) {
                                                   IlIlIlIlIIlllllIlI = var6;

                                                   arr5 = new int[][]{
                                                      {-12375521, -8895446, -6726343, -4224688, -2115974, -992608},
                                                      {-14211027, -12500920, -10592151, -8092534, -5461328, -3092526},
                                                      {-12174012, -5937837, -1354679, -13758, -11804737, -8855560},
                                                      {-14403298, -12428505, -11044041, -9067720, -4665244, -1643376},
                                                      {-12630189, -9405816, -7168595, -4668729, -2432025, -328965}
                                                   };
                                                   break label999;
                                                }
                                                break;
                                             default:
                                                var29[var40] = var71;
                                                if (var2 < var5) {
                                                   continue label52;
                                                }

                                                var4 = ".·\u001c\u009b÷'\u007f^2\u000e§áb_~\u008b";
                                                var5 = ".·\u001c\u009b÷'\u007f^2\u000e§áb_~\u008b".length();
                                                var2 = 0;
                                          }

                                          int var41 = var2;
                                          var2 += 8;
                                          var7 = var4.substring(var41, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                          var29 = var6;
                                          var40 = var3++;
                                          var52 = ((long)var7[0] & 255L) << 56
                                             | ((long)var7[1] & 255L) << 48
                                             | ((long)var7[2] & 255L) << 40
                                             | ((long)var7[3] & 255L) << 32
                                             | ((long)var7[4] & 255L) << 24
                                             | ((long)var7[5] & 255L) << 16
                                             | ((long)var7[6] & 255L) << 8
                                             | (long)var7[7] & 255L;
                                          var62 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var28[var37] = var71;
                                 if (var10 < var13) {
                                    continue label62;
                                 }

                                 var12 = "ð¼\n¹e)\u0003±\u009b!Uj)Fø°";
                                 var13 = "ð¼\n¹e)\u0003±\u009b!Uj)Fø°".length();
                                 var10 = 0;
                           }

                           int var38 = var10;
                           var10 += 8;
                           var15 = var12.substring(var38, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var28 = var14;
                           var37 = var11++;
                           var50 = ((long)var15[0] & 255L) << 56
                              | ((long)var15[1] & 255L) << 48
                              | ((long)var15[2] & 255L) << 40
                              | ((long)var15[3] & 255L) << 32
                              | ((long)var15[4] & 255L) << 24
                              | ((long)var15[5] & 255L) << 16
                              | ((long)var15[6] & 255L) << 8
                              | (long)var15[7] & 255L;
                           var60 = 0;
                        }
                     }
                  }

                  var17 = var18.charAt(var26);
                  break;
               default:
                  var21[var19++] = var59;
                  if ((var26 += var17) < var20) {
                     var17 = var18.charAt(var26);
                     continue label88;
                  }

                  var18 = "Î\u0012\n¬\u00190jy³7¾O3";
                  var20 = "Î\u0012\n¬\u00190jy³7¾O3".length();
                  var17 = 2;
                  var26 = -1;
            }

            var10000 = 69;
            var10001 = var18.substring(++var26, var26 + var17);
            var10002 = 0;
         }
      }
         }
   }

   private static Throwable fn18(Throwable var0) {
      return var0;
   }

   private static int fn16(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30666;
      if (arr8[var3] == null) {
         arr8[var3] = (int)(arr7[var3] ^ var1);
      }

      return arr8[var3];
   }
}
