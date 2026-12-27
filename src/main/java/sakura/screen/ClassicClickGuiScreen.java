package sakura.screen;

import java.awt.Color;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.Set;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1109;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_437;
import org.lwjgl.nanovg.NanoVG;
import sakura.core.CoreHelper28;
import sakura.event.ColorSetting;
import sakura.event.EventHelper1;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.EventHelper4;
import sakura.event.EventHelper5;
import sakura.event.EventHelper6;
import sakura.event.NumberSetting;
import sakura.event.RangeSetting;
import sakura.event.StringListSetting;
import sakura.hud.HudHelper2;
import sakura.math.SakuraBootstrap;
import sakura.module.ClickGUI;
import sakura.module.Module;
import sakura.module.ModuleApi3;
import sakura.module.ModuleHelper76;
import sakura.module.ModuleHelper84;
import sakura.module.ModuleHelper88;
import sakura.module.ModuleHelper89;
import sakura.module.ModuleRecord10;
import sakura.module.ModuleRecord2;
import sakura.module.ModuleRecord9;
import sakura.module.Profiles;
import sakura.module.TextMaker;
import sakura.module.TxTMaker;
import sakura.ui.ProfileSyncManager;
import sakura.util.KeyNameHelper;

public final class ClassicClickGuiScreen extends class_437 {
   public static final String[] arr1 = new String[]{"Combat", "Movement", "Player", "Render", "Misc", "Settings"};
   private final GlassBlurRenderer field1;
   private final NvgTextHelper field2;
   private ModuleHelper84 field3;
   private final ModuleHelper84 field4;
   private final float[] arr2;
   private final float[] arr3;
   private final float[] arr4;
   private final float[] arr5;
   private final List<List<Module>> list1;
   private final Set<Object> set1;
   private final Map<Object, Float> map1;
   private final Map<Object, Float> map2;
   private final List<ModuleRecord9> list2;
   private ModuleApi3 field5;
   private float floatVal1;
   private Object field6;
   private Object field7;
   private long longVal1;
   private long longVal2;
   private NumberSetting field8;
   private CoreHelper28 field9;
   private String str1;
   private float floatVal2;
   private float floatVal3;
   private float floatVal4;
   private float floatVal5;
   private float floatVal6;
   private float floatVal7;
   private float floatVal8;
   private float floatVal9;
   private float floatVal10;
   private float floatVal11;
   private float floatVal12;
   private float floatVal13;
   private float floatVal14;
   private float floatVal15;
   private float floatVal16;
   private float floatVal17;
   private float floatVal18;
   private float floatVal19;
   private float floatVal20;
   private float floatVal21;
   private float floatVal22;
   private float floatVal23;
   private float floatVal24;
   private float floatVal25;
   private float floatVal26;
   private float floatVal27;
   private float floatVal28;
   private float floatVal29;
   private int intVal1;
   private int intVal2;
   private int intVal3;
   private int intVal4;
   private int intVal5;
   private int intVal6;
   private boolean flag1;
   private boolean flag2;
   private boolean flag3;
   private long longVal3;
   private Module field10;
   private Object field11;
   private float floatVal30;
   private float floatVal31;
   private final ModuleHelper89[] arr6;
   private float floatVal32;
   private float floatVal33;
   private float floatVal34;
   private int intVal7;
   private final NvgPanelHelper field12;
   private final Map<Object, Float> map3;
   private ModuleHelper89 field13;
   private float floatVal35;
   private float floatVal36;
   private float floatVal37;
   private Module field14;
   private long longVal4;
   private String[] arr7;
   private static final Properties field15 = new Properties();
   private final ArrayDeque<Integer> field16;
   private static int intVal8;
   private static final long longVal5;

   private int fn34(int var1) {
      return 1;
   }

   private void fn346() {
      String var19 = null;
      float var23 = 0.0F;
      int var10000 = fn365();
      ClickGUI var2 = SakuraBootstrap.fn626();
      Module var3 = this.field10;
      int var1 = var10000;
      ClassicClickGuiScreen var16 = this;
      if (var1 == 0) {
         label87:
         if (!this.flag1 && var3 != null) {
            Object var17 = var2;
            if (var1 == 0) {
               if (!var2.field15.fn705()) {
                  break label87;
               }

               var17 = var3;
            }

            if (var17 != this.field14) {
               this.field14 = var3;
               this.longVal4 = System.nanoTime();
               String var4 = field15.getProperty(var3.fn269(), var3.fn270());
               ArrayList var5 = new ArrayList();
               String var6 = "";

               label130: {
                  for (String var10 : var4.split(" ")) {
                     var10000 = var6.length() + var10.length();
                     if (var1 != 0) {
                        break label130;
                     }

                     label126: {
                        label143: {
                           if (var1 == 0) {
                              if (var10000 > 34) {
                                 var5.add(var6);
                                 var6 = "";
                              }

                              var19 = var6;
                              if (var1 != 0) {
                                 break label143;
                              }

                              var10000 = ((var6.isEmpty()) ? 1 : 0);
                           }

                           if (var10000 != 0) {
                              var6 = var10;
                              break label126;
                           }

                           var19 = var6;
                        }

                        var6 = var19 + " " + var10;
                     }

                     if (var1 != 0) {
                        break;
                     }
                  }

                  var5.add(var6);
               }

               this.arr7 = ((List<String>)var5).toArray(String[]::new);
               if (var1 == 0) {
                  return;
               }
            }

            label145: {
               float var11 = Math.clamp(((float)(System.nanoTime() - this.longVal4) * 1.0E-9F - var2.field19.fn718()) * 7.0F, 0.0F, 1.0F);
               float var24;
               var10000 = (var24 = var11 - 0.0F) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1);
               if (var1 == 0) {
                  if (var10000 <= 0) {
                     break label145;
                  }

                  var10000 = this.arr7.length * 16 + 29;
               }

               float var12;
               float var13;
               label103: {
                  var12 = var10000;
                  var13 = Math.clamp(this.floatVal4 + 12.0F, 4.0F, this.floatVal7 - 272.0F);
                  float var22 = this.floatVal5 + 16.0F + var12;
                  float var10001 = this.floatVal8;
                  if (var1 == 0) {
                     if (var22 < this.floatVal8) {
                        var23 = this.floatVal5 + 16.0F;
                        break label103;
                     }

                     var22 = 4.0F;
                     var10001 = this.floatVal5 - var12 - 10.0F;
                  }

                  var23 = Math.max(var22, var10001);
               }

               float var14 = var23;
               NanoVG.nvgSave(this.longVal3);
               NanoVG.nvgGlobalAlpha(this.longVal3, var11 * this.floatVal10);
               int var10007 = ((this.flag2) ? 1 : 0);
               if (var1 == 0) {
                  var10007 = this.flag2 ? -1 : -16185072;
               }

               this.field2.fn1(var13, var14, 268.0F, var12, 11.0F, ModuleHelper84.fn3(this.intVal3, var10007, 0.95F) & 16777215 | -855638016);
               this.field2.fn1(var13 + 10.0F, var14 + 13.0F, var3.fn269(), 12.0F, this.intVal5, 246.0F, false);
               int var15 = 0;

               while (var15 < this.arr7.length) {
                  this.field2.fn1(var13 + 10.0F, var14 + 32.0F + var15 * 16, this.arr7[var15], 10.0F, this.intVal3, 246.0F, false);
                  var15++;
                  if (var1 != 0) {
                     break label145;
                  }

                  if (var1 != 0) {
                     break;
                  }
               }

               NanoVG.nvgRestore(this.longVal3);
            }

            if (var1 == 0) {
               return;
            }
         }

         var16 = this;
      }

      var16.field14 = null;
   }

   private void fn347() {
      int var5 = 0;
      int var1;
      Object var4;
      label112: {
         var1 = fn366();
         var4 = this;
         if (var1 != 0) {
            if (this.intVal6 >= 0) {
               var4 = arr1[this.intVal6];
               break label112;
            }

            var4 = this;
         }

         var4 = this.field10;
      }

      Object var2;
      var2 = var4;
      float var8;
      var5 = (var8 = this.floatVal2 - this.floatVal30) == 0.0F ? 0 : (var8 < 0.0F ? -1 : 1);
      label106:
      if (var1 != 0) {
         if (var5 == 0) {
            float var9;
            var5 = (var9 = this.floatVal3 - this.floatVal31) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
            if (var1 == 0) {
               break label106;
            }

            if (var5 == 0) {
               var5 = 0;
               break label106;
            }
         }

         var5 = 1;
      }

      int var3 = (int)(var5);
      if (var1 != 0) {
         label96: {
            label95:
            if (var2 != null && var2 != this.field11) {
               int var6 = var3;
               if (var1 != 0) {
                  if (var3 == 0) {
                     break label95;
                  }

                  var4 = this;
                  if (var1 == 0) {
                     break label96;
                  }

                  var6 = ((Float.isNaN(this.floatVal30)) ? 1 : 0);
               }

               if (var6 == 0) {
                  var4 = this;
                  if (var1 == 0) {
                     break label96;
                  }

                  if (this.field3.flag2) {
                     var4 = this;
                     if (var1 == 0) {
                        break label96;
                     }

                     if (!this.flag1) {
                        var4 = this;
                        if (var1 == 0) {
                           break label96;
                        }

                        if (this.field5 == null) {
                           var4 = this;
                           if (var1 == 0) {
                              break label96;
                           }

                           if (this.field_22787.method_1569()) {
                              this.field_22787.method_1483().method_4873(class_1109.method_4757((class_3414)class_3417.field_15015.comp_349(), 1.7F, 0.045F));
                           }
                        }
                     }
                  }
               }
            }

            this.field11 = var2;
            this.floatVal30 = this.floatVal2;
         }

         this.floatVal31 = this.floatVal3;
      }
   }

   private static float fn35(int var0) {
      int var1 = fn365();
      int var10000 = var0;
      if (var1 == 0) {
         if (var0 == 0) {
            return 1.0F;
         }

         var10000 = var0;
      }

      return var10000 != 4 ? 0.0F : 1.0F;
   }

   public ClassicClickGuiScreen() {
      super(class_2561.method_43470("Sakura"));
      List<Module> var6 = null;
      this.field1 = GlassBlurRenderer.field1;
      this.field2 = new NvgTextHelper();
      this.field3 = ModuleHelper84.fn451();
      int var10000 = fn366();
      this.field4 = ModuleHelper84.fn451();
      this.arr2 = new float[6];
      this.arr3 = new float[6];
      this.arr4 = new float[6];
      this.arr5 = new float[6];
      this.list1 = new ArrayList<>();
      this.set1 = new HashSet<>();
      this.map1 = new IdentityHashMap<>();
      this.map2 = new IdentityHashMap<>();
      this.list2 = new ArrayList<>();
      this.str1 = "";
      this.floatVal6 = 1.0F;
      this.intVal1 = -1;
      this.intVal2 = -1;
      this.floatVal30 = Float.NaN;
      this.arr6 = new ModuleHelper89[]{
         new ModuleHelper89(), new ModuleHelper89(), new ModuleHelper89(), new ModuleHelper89(), new ModuleHelper89(), new ModuleHelper89()
      };
      this.intVal7 = -1;
      this.field12 = new NvgPanelHelper();
      this.map3 = new IdentityHashMap<>();
      this.field16 = new ArrayDeque<>();
      int var1 = var10000;
      int var2 = 0;

      while (true) {
         if (var2 < 5) {
            if (var1 == 0) {
               break;
            }

            this.list1.add(new ArrayList<>());
            var2++;
            if (var1 != 0) {
               continue;
            }
         }

         var6 = SakuraBootstrap.fn624().fn328();
         break;
      }

      Iterator var4 = var6.iterator();

      while (true) {
         if (var4.hasNext()) {
            Module var3 = (Module)var4.next();
            this.list1.get(fn5(var3)).add(var3);
            if (var1 == 0) {
               break;
            }

            if (var1 != 0) {
               continue;
            }
         }

         var4 = this.list1.iterator();
         break;
      }

      while (true) {
         if (var4.hasNext()) {
            List var5 = (List)var4.next();
            var5.sort(Comparator.comparing(Module::fn269));
            if (var1 == 0) {
               break;
            }

            if (var1 != 0) {
               continue;
            }
         }

         boolean var7 = Boolean.getBoolean("sakura.checkRegistry");
         if (var1 != 0) {
            if (var7) {
               break;
            }

            var7 = FabricLoader.getInstance().isDevelopmentEnvironment();
         }

         if (!var7) {
            return;
         }
         break;
      }

      ModuleRegistryValidator.fn1(this.list1, SakuraBootstrap.fn624().fn328());
   }

   public static int fn5(Module var0) {
      int var1;
      int var10000;
      String var2 = var0.fn269();
      var1 = fn365();
      byte var4 = -1;
      var10000 = var2.hashCode();
      label93:
      if (var1 == 0) {
         switch (var10000) {
            case -1220415229:
               var10000 = ((var2.equals("BunnyHop")) ? 1 : 0);
               if (var1 != 0) {
                  break label93;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 0;
               if (var1 == 0) {
                  break;
               }
            case 80089127:
               var10000 = ((var2.equals("Speed")) ? 1 : 0);
               if (var1 != 0) {
                  break label93;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 1;
               if (var1 == 0) {
                  break;
               }
            case -2034524546:
               var10000 = ((var2.equals("Target Strafe")) ? 1 : 0);
               if (var1 != 0) {
                  break label93;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 2;
               if (var1 == 0) {
                  break;
               }
            case -1815905247:
               var10000 = ((var2.equals("Combo Strafe")) ? 1 : 0);
               if (var1 != 0) {
                  break label93;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 3;
               if (var1 == 0) {
                  break;
               }
            case -421296746:
               var10000 = ((var2.equals("Anti Web")) ? 1 : 0);
               if (var1 != 0) {
                  break label93;
               }

               if (var10000 != 0) {
                  var4 = 4;
               }
         }

         var10000 = var4;
      }

      if (var1 == 0) {
         switch (var10000) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
               return 1;
            default:
               var10000 = switch (var0.fn144()) { case field6 -> 1; case field3 -> 2; case field1 -> 3; case field2 -> 4; default -> 0; };
         }
      }

      if (var1 == 0) {
         switch (var10000) {
            case 1:
               var10000 = 0;
               break;
            case 2:
               var10000 = 2;
               break;
            case 3:
            case 4:
               var10000 = 3;
               break;
            default:
               var10000 = 4;
         }
      }

      return var10000;
   }

   public static void fn348() {
      GlassBlurRenderer.flag2 = true;
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25420(class_332 var1, int var2, int var3, float var4) {
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      this.floatVal2 = var2;
      this.floatVal3 = var3;
   }

   public void method_25432() {
      this.field3.fn452();
      SakuraBootstrap.fn629();
   }

   public void method_25419() {
      this.flag1 = true;
      this.intVal2 = -1;
   }

   private static float fn3(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   private float fn40(float var1) {
      return 1.0F - (float)Math.exp(-var1 * this.floatVal9);
   }

   private boolean fn1(float var1, float var2, float var3, float var4) {
      int var5 = fn366();
      float var6;
      int var10000 = (var6 = this.floatVal4 - var1) == 0.0F ? 0 : (var6 < 0.0F ? -1 : 1);
      if (var5 != 0) {
         if (var10000 < 0) {
            return false;
         }

         float var7;
         var10000 = (var7 = this.floatVal4 - (var1 + var3)) == 0.0F ? 0 : (var7 < 0.0F ? -1 : 1);
      }

      if (var5 != 0) {
         if (var10000 >= 0) {
            return false;
         }

         float var8;
         var10000 = (var8 = this.floatVal5 - var2) == 0.0F ? 0 : (var8 < 0.0F ? -1 : 1);
      }

      if (var5 != 0) {
         if (var10000 < 0) {
            return false;
         }

         float var9;
         var10000 = (var9 = this.floatVal5 - (var2 + var4)) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
      }

      if (var5 == 0) {
         return (var10000 != 0);
      } else {
         return (var10000 < 0);
      }
   }

   private void fn36(int var1) {
      this.field6 = this.field8 = null;
      int var10000 = fn366();
      this.field9 = null;
      int var2 = var10000;
      ClassicClickGuiScreen var12 = this;
      if (var2 != 0) {
         this.field5 = null;
         if (var1 >= 0) {
            ModuleHelper89 var3 = this.arr6[var1];
            boolean var10001 = var3.flag3;
            if (var2 != 0) {
               var10001 = !var3.flag3;
            }

            var3.flag3 = var10001;
            this.field16.remove(var1);
            boolean var13 = var3.flag3;
            if (var2 != 0) {
               if (var3.flag3) {
                  this.field16.addLast(var1);
               }

               var13 = var3.flag3;
            }

            label71: {
               if (var2 != 0) {
                  if (var13) {
                     ModuleHelper89[] var4 = this.arr6;
                     int var5 = var4.length;
                     int var6 = 0;

                     while (var6 < var5) {
                        ModuleHelper89 var7 = var4[var6];
                        var7.flag2 = false;
                        var6++;
                        if (var2 == 0) {
                           break label71;
                        }

                        if (var2 == 0) {
                           break;
                        }
                     }
                  }

                  var13 = var3.flag3;
               }

               if (var13) {
                  this.intVal7 = var1;
               }
            }

            if (var2 != 0) {
               return;
            }
         }

         var12 = this;
      }

      for (ModuleHelper89 var11 : var12.arr6) {
         var11.flag3 = false;
         if (var2 == 0) {
            break;
         }
      }
   }

   private void fn37(int var1) {
      float var4 = 0.0F;
      int var10000 = fn366();
      ModuleHelper89 var3 = this.arr6[var1];
      int var2 = var10000;
      this.intVal1 = var1;
      int var10001 = ((var3.flag3) ? 1 : 0);
      if (var2 != 0) {
         var10001 = var3.flag3 ? var1 : -1;
      }

      int var10002;
      label36: {
         label40: {
            this.intVal2 = var10001;
            this.floatVal11 = var3.floatVal10;
            this.floatVal35 = var3.floatVal4;
            this.floatVal20 = var3.floatVal7;
            this.floatVal21 = var3.floatVal8;
            this.floatVal22 = var3.floatVal9;
            this.floatVal12 = var3.floatVal11;
            this.floatVal13 = var3.floatVal12;
            this.floatVal29 = var3.floatVal15;
            this.floatVal14 = var3.floatVal13;
            var4 = this.floatVal20 + 14.0F;
            float var5;
            var10002 = (var5 = var3.floatVal4 - 250.0F) == 0.0F ? 0 : (var5 < 0.0F ? -1 : 1);
            if (var2 != 0) {
               if (var10002 <= 0) {
                  break label40;
               }

               var10002 = ((var3.flag1) ? 1 : 0);
            }

            if (var2 == 0) {
               break label36;
            }

            if (var10002 != 0) {
               var10002 = 260;
               break label36;
            }
         }

         var10002 = 0;
      }

      this.floatVal23 = var4 + var10002;
      this.floatVal24 = this.floatVal23 + 222.0F;
      this.floatVal26 = this.floatVal21 + 33.0F;
      this.floatVal27 = this.floatVal21 + this.floatVal22 - 10.0F;
      this.floatVal28 = this.floatVal27;
   }

   private void fn349() {
      float var19 = 0.0F;
      int var1;
      long var2;
      float var22;
      label109: {
         int var10000 = fn366();
         var2 = System.nanoTime();
         var1 = var10000;
         long var10002 = this.longVal2;
         long var10003 = 0L;
         if (var1 != 0) {
            if (this.longVal2 == 0L) {
               var22 = 0.016F;
               break label109;
            }

            var10002 = var2;
            var10003 = this.longVal2;
         }

         var22 = (float)(var10002 - var10003) * 1.0E-9F;
      }

      this.floatVal9 = Math.min(0.06F, var22) * this.field3.floatVal11;
      this.longVal2 = var2;
      int var4 = 0;
      float var5 = 200.0F;
      int var6 = 0;

      while (var6 < 6) {
         label113: {
            int var17;
            var17 = ((this.arr6[var6].flag3) ? 1 : 0);
            label98:
            if (var1 != 0) {
               if (!this.arr6[var6].flag3) {
                  float var24;
                  var17 = (var24 = this.arr6[var6].floatVal10 - 0.002F) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1);
                  if (var1 == 0) {
                     break label98;
                  }

                  if (var17 < 0) {
                     break label113;
                  }
               }

               var17 = this.fn34(var6);
            }

            label89: {
               int var7 = var17;
               var4 += var7;
               this.arr6[var6].floatVal4 = 250 * var7;
               var17 = var6;
               byte var10001 = 5;
               if (var1 != 0) {
                  if (var6 == 5) {
                     var19 = 350.0F;
                     break label89;
                  }

                  var17 = (this.list1.get(var6).size() + var7 - 1) / var7 * 26;
                  var10001 = 48;
               }

               var19 = var17 + var10001;
            }

            float var8 = var19;
            var5 = Math.max(var5, Math.max(var8, this.arr6[var6].floatVal15 + 48.0F));
         }

         var6++;
         if (var1 == 0) {
            break;
         }
      }

      float var13 = 110.0F + Math.max(0.0F, this.field3.floatVal10);
      float var14 = Math.max(370.0F, 530.0F + (this.field3.intVal5 == 0 ? 0.0F : var13));
      float var15 = Math.max(315.0F, 270.0F + (this.field3.intVal5 == 0 ? var13 : 20.0F));
      this.floatVal6 = Math.max(0.001F, Math.min(this.field3.floatVal8, Math.min(this.field_22789 / var14, this.field_22790 / var15)));
      this.floatVal7 = this.field_22789 / this.floatVal6;
      this.floatVal8 = this.field_22790 / this.floatVal6;
      this.floatVal4 = this.floatVal2 / this.floatVal6;
      ClassicClickGuiScreen var20 = this;
      float var21 = this.floatVal3;
      var22 = this.floatVal6;
      if (var1 != 0) {
         this.floatVal5 = this.floatVal3 / this.floatVal6;
         var20 = this;
         var21 = this.floatVal10;
         var22 = this.flag1 ? 0.0F : 1.0F;
      }

      var20.floatVal10 = fn3(var21, var22, this.fn40(19.0F));
      ModuleHelper89[] var9 = this.arr6;
      int var10 = var9.length;
      int var11 = 0;

      while (true) {
         if (var11 < var10) {
            ModuleHelper89 var12 = var9[var11];
            if (var1 == 0) {
               break;
            }

            var12.floatVal10 = fn3(var12.floatVal10, var12.flag3 ? 1.0F : 0.0F, this.fn40(21.0F));
            var12.floatVal11 = fn3(var12.floatVal11, var12.floatVal12, this.fn40(16.0F));
            var12.floatVal1 = fn3(var12.floatVal1, var12.floatVal2, this.fn40(16.0F));
            var12.floatVal13 = Math.max(0.0F, var12.floatVal13 - this.floatVal9 * 1.6F);
            var11++;
            if (var1 != 0) {
               continue;
            }
         }

         GuiBlurController.fn1(this.field3);
         break;
      }

      float var16 = this.fn40(16.0F);
      this.field4.intVal3 = ModuleHelper84.fn3(this.field4.intVal3, this.field3.intVal3, var16);
      this.field4.intVal4 = ModuleHelper84.fn3(this.field4.intVal4, this.field3.intVal4, var16);
      this.field4.floatVal4 = fn3(this.field4.floatVal4, this.field3.floatVal4, var16);
      this.field4.floatVal3 = fn3(this.field4.floatVal3, this.field3.floatVal3, var16);
      this.field4.floatVal5 = fn3(this.field4.floatVal5, this.field3.floatVal5, var16);
      this.field4.floatVal6 = fn3(this.field4.floatVal6, this.field3.floatVal6, var16);
      this.field4.floatVal2 = fn3(this.field4.floatVal2, this.field3.floatVal2, var16);
      this.field4.floatVal7 = fn3(this.field4.floatVal7, this.field3.floatVal7, var16);
      this.intVal5 = this.field4.intVal3;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void fn350() {
      ClassicClickGuiScreen var59 = null;
      ClassicClickGuiScreen var64 = null;
      float var39 = 0.0F;
      float var54 = 0.0F;
      float var55 = 0.0F;
      float var57 = 0.0F;
      float var60 = 0.0F;
      float var62 = 0.0F;
      int var63 = 0;
      float var67 = 0.0F;
      float var69 = 0.0F;
      float var72 = 0.0F;
      ModuleHelper89 var74 = null;
      int var77 = 0;
      int var80 = 0;
      int var1 = fn366();
      int var10000 = this.field3.intVal5;
      if (var1 != 0) {
         var10000 = this.field3.intVal5 != 0 ? 1 : 0;
      }

      int var2 = var10000;
      float var3 = Math.min(this.field3.floatVal9, (var2 != 0 ? this.floatVal8 - 12.0F : this.floatVal7 - 12.0F) / 302.0F);
      float var4 = 30.0F * var3;
      float var5 = 8.0F * var3;
      float var6 = 10.0F * var3 + var5 * 7.0F;
      float var7 = (var2 != 0 ? this.floatVal7 : this.floatVal8) - this.field3.floatVal10 - 23.0F * var3;
      var10000 = this.field3.intVal5;
      if (var1 != 0) {
         if (this.field3.intVal5 == 1) {
            var7 = this.floatVal7 - var7;
         }

         var10000 = var2;
      }

      float var8 = Math.abs((var10000 != 0 ? this.floatVal4 : this.floatVal5) - var7);
      float var9 = (var2 != 0 ? this.floatVal8 : this.floatVal7) / 2.0F;
      int var10 = 0;

      while (true) {
         if (var10 < 6) {
            var54 = var9 + (var10 - 2.5F) * (var4 + var5);
            if (var1 == 0) {
               break;
            }

            int var10001 = var10;
            if (var1 != 0) {
               var10001 = var10 == 5 ? 5 : -5;
            }

            float var11 = var54 + var10001 * var3;
            float var12 = (float)Math.hypot((var2 != 0 ? this.floatVal5 : this.floatVal4) - var11, var8 * 1.65F) / (2.5F * var4);
            float var13 = 0.55F * (float)Math.pow(Math.max(0.0F, 1.0F - var12 * var12), 3.0);
            float var14 = this.floatVal9;

            label648: {
               while (var14 > 0.0F) {
                  float var15 = Math.min(var14, 0.005F);
                  this.arr3[var10] = this.arr3[var10] + ((var13 - this.arr2[var10]) * 800.0F - this.arr3[var10] * 49.0F) * var15;
                  this.arr2[var10] = Math.clamp(this.arr2[var10] + var15 * this.arr3[var10], 0.0F, 0.55F);
                  var14 -= 0.005F;
                  if (var1 == 0) {
                     break label648;
                  }

                  if (var1 == 0) {
                     break;
                  }
               }

               var6 += var4 * (1.0F + this.arr2[var10]);
               var10++;
            }

            if (var1 != 0) {
               continue;
            }
         }

         var54 = var4 + 2.0F * var5;
         break;
      }

      float var29 = var54;
      float[] var30 = this.arr2;
      int var32 = var30.length;
      int var35 = 0;

      while (true) {
         if (var35 < var32) {
            float var37 = var30[var35];
            var55 = Math.max(var29, var4 * (1.0F + var37) + 2.0F * var5);
            if (var1 == 0) {
               break;
            }

            var29 = var55;
            var35++;
            if (var1 != 0) {
               continue;
            }
         }

         var55 = this.field3.floatVal10;
         break;
      }

      label659: {
         float var31 = Math.min(var55, (var2 != 0 ? this.floatVal7 - 270.0F : this.floatVal8 - 165.0F) - var29);
         var10000 = this.field3.intVal5;
         if (var1 != 0) {
            if (this.field3.intVal5 == 1) {
               var57 = var31 + var29 / 2.0F;
               break label659;
            }

            var10000 = var2;
         }

         var57 = (var10000 != 0 ? this.floatVal7 : this.floatVal8) - var31 - var29 / 2.0F;
      }

      float var33 = var57;
      float var76 = 1.0F - this.floatVal10;
      int var10002 = this.field3.intVal5;
      if (var1 != 0) {
         var10002 = this.field3.intVal5 == 1 ? -18 : 18;
      }

      float var34 = var33 + var76 * var10002;
      this.floatVal18 = var2 != 0 ? var29 : var6;
      this.floatVal19 = var2 != 0 ? var6 : var29;
      this.floatVal16 = var2 != 0 ? var34 - var29 / 2.0F : var9 - var6 / 2.0F;
      this.floatVal17 = var2 != 0 ? var9 - var6 / 2.0F : var34 - var29 / 2.0F;
      float var36 = var9 - var6 / 2.0F + var5;
      this.intVal6 = -1;
      int var38 = 0;

      label617: {
         label660: {
            while (true) {
               if (var38 < 6) {
                  var10000 = var38;
                  var77 = 5;
                  if (var1 == 0) {
                     break;
                  }

                  if (var38 == 5) {
                     var36 += 10.0F * var3;
                  }

                  float var40 = var4 * (1.0F + this.arr2[var38]);
                  this.arr4[var38] = var2 != 0 ? var34 : var36 + var40 / 2.0F;
                  this.arr5[var38] = var2 != 0 ? var36 + var40 / 2.0F : var34;
                  if (var1 != 0) {
                     if (this.fn1(this.arr4[var38] - var40 / 2.0F - var5 / 2.0F, this.arr5[var38] - var40 / 2.0F - var5 / 2.0F, var40 + var5, var40 + var5)) {
                        this.intVal6 = var38;
                     }

                     var36 += var40 + var5;
                     var38++;
                  }

                  if (var1 != 0) {
                     continue;
                  }
               }

               var59 = this;
               if (var1 == 0) {
                  break label660;
               }

               var10000 = this.field3.intVal5;
               var77 = 1;
               break;
            }

            if (var10000 != var77) {
               var60 = 10.0F;
               break label617;
            }

            var59 = this;
         }

         var60 = var59.floatVal16 + this.floatVal18 + 10.0F;
      }

      label598: {
         var39 = var60;
         ClassicClickGuiScreen var61 = this;
         if (var1 != 0) {
            if (this.field3.intVal5 == 2) {
               var62 = this.floatVal16 - 10.0F;
               break label598;
            }

            var61 = this;
         }

         var62 = var61.floatVal7 - 10.0F;
      }

      float var41 = var62;
      float var16 = var41 - var39;
      this.field16.removeIf(var1x -> {
         int var2x = fn366();
         boolean var10000x = this.arr6[var1x].flag3;
         if (var2x != 0) {
            var10000x = !var10000x;
         }

         return var10000x;
      });
      int var17 = 0;

      while (true) {
         if (var17 < 6) {
            var63 = ((this.arr6[var17].flag3) ? 1 : 0);
            if (var1 == 0) {
               break;
            }

            label664: {
               if (var1 != 0) {
                  if (!this.arr6[var17].flag3) {
                     break label664;
                  }

                  var63 = ((this.field16.contains(var17)) ? 1 : 0);
               }

               if (var1 != 0 && var63 == 0) {
                  this.field16.add(var17);
               }
            }

            var17++;
            if (var1 != 0) {
               continue;
            }
         }

         var17 = Math.max(1, Math.min(4, (int)((var16 + 10.0F) / 260.0F)));
         var63 = 0;
         break;
      }

      int var18 = var63;
      Iterator var19 = this.field16.iterator();

      label572: {
         label571:
         while (true) {
            if (var19.hasNext()) {
               int var20 = (Integer)var19.next();
               ModuleHelper89 var21 = this.arr6[var20];
               if (var1 != 0) {
                  var21.floatVal4 = var21.field1 != null && var17 > 1 ? 510.0F : 250.0F;
                  float var96;
                  int var78 = (var96 = var21.floatVal4 - 250.0F) == 0.0F ? 0 : (var96 < 0.0F ? -1 : 1);
                  if (var1 != 0) {
                     var78 = var78 > 0 ? 2 : 1;
                  }

                  var18 += var78;
                  if (var1 != 0) {
                     continue;
                  }
               } else {
                  float var97;
                  int var79 = (var97 = var21.floatVal4 - 250.0F) == 0.0F ? 0 : (var97 < 0.0F ? -1 : 1);
                  if (var1 != 0) {
                     var79 = var79 > 0 ? 2 : 1;
                  }

                  var18 -= var79;
                  var21.flag3 = false;
                  var21.floatVal10 = 0.0F;
                  if (var1 == 0) {
                     break;
                  }
               }
            }

            while (true) {
               label550: {
                  if (var18 <= var17) {
                     var64 = this;
                     if (var1 == 0) {
                        break label550;
                     }

                     var10000 = this.field16.size();
                     var80 = 3;
                     if (var1 == 0) {
                        break label572;
                     }

                     if (var10000 <= 3) {
                        break label571;
                     }
                  }

                  var64 = this;
               }

               ModuleHelper89 var42 = var64.arr6[this.field16.removeFirst()];
               float var98;
               int var81 = (var98 = var42.floatVal4 - 250.0F) == 0.0F ? 0 : (var98 < 0.0F ? -1 : 1);
               if (var1 != 0) {
                  var81 = var81 > 0 ? 2 : 1;
               }

               var18 -= var81;
               var42.flag3 = false;
               var42.floatVal10 = 0.0F;
               if (var1 == 0) {
                  break label571;
               }
            }
         }

         var10000 = var17;
         var80 = var18;
      }

      int var43 = var10000 - var80;
      ModuleHelper89[] var44 = this.arr6;
      int var46 = var44.length;
      int var22 = 0;

      while (var22 < var46) {
         ModuleHelper89 var23 = var44[var22];
         label530:
         if (var1 != 0) {
            label528:
            if (!var23.flag3) {
               float var99;
               var10000 = (var99 = var23.floatVal10 - 0.001F) == 0.0F ? 0 : (var99 < 0.0F ? -1 : 1);
               if (var1 != 0) {
                  if (var10000 <= 0) {
                     break label528;
                  }

                  var10000 = var43;
               }

               float var100;
               int var82 = (var100 = var23.floatVal4 - 250.0F) == 0.0F ? 0 : (var100 < 0.0F ? -1 : 1);
               if (var1 != 0) {
                  var82 = var82 > 0 ? 2 : 1;
               }

               var43 = var10000 - var82;
               if (var1 == 0) {
                  break label530;
               }

               if (var43 < 0) {
                  var23.floatVal10 = 0.0F;
               }
            }

            var22++;
         }

         if (var1 == 0) {
            break;
         }
      }

      float var45 = 0.0F;
      float var47 = 0.0F;
      var22 = 0;
      int var49 = 0;

      while (true) {
         if (var49 < 6) {
            ModuleHelper89 var24 = this.arr6[var49];
            var67 = var24.floatVal10;
            var76 = 0.002F;
            if (var1 == 0) {
               break;
            }

            label508: {
               label672: {
                  float var101;
                  var10000 = (var101 = var24.floatVal10 - 0.002F) == 0.0F ? 0 : (var101 < 0.0F ? -1 : 1);
                  label506:
                  if (var1 != 0) {
                     if (var10000 < 0) {
                        var10000 = ((var24.flag3) ? 1 : 0);
                        if (var1 == 0) {
                           break label506;
                        }

                        if (!var24.flag3) {
                           break label508;
                        }
                     }

                     var24.floatVal7 = var39 + var45;
                     var69 = var47 + this.arr4[var49];
                     if (var1 == 0) {
                        break label672;
                     }

                     var47 = var69;
                     var22++;
                     var10000 = this.intVal7;
                  }

                  if (var10000 == var49) {
                     this.floatVal33 = Math.clamp(this.floatVal33, var45 + var24.floatVal4 - var16, var45);
                  }

                  var69 = var45 + (var24.floatVal4 + 10.0F);
               }

               var45 = var69;
            }

            var49++;
            if (var1 != 0) {
               continue;
            }
         }

         label491: {
            this.intVal7 = -1;
            this.floatVal34 = Math.max(0.0F, var45 - 10.0F - var16);
            this.floatVal33 = Math.clamp(this.floatVal33, 0.0F, this.floatVal34);
            var76 = this.floatVal34;
            float var90 = 0.0F;
            if (var1 != 0) {
               if (this.floatVal34 == 0.0F) {
                  var76 = 0.0F;
                  break label491;
               }

               var76 = this.floatVal32;
               var90 = this.floatVal33;
            }

            var76 = fn3(var76, var90, this.fn40(18.0F));
         }

         this.floatVal32 = var76;
         var67 = var45;
         var76 = 10.0F;
         break;
      }

      float var51;
      float var50 = var67 - var76;
      var51 = 0.0F;
      var10000 = var22;
      label485:
      if (var1 != 0) {
         if (var22 > 0) {
            float var102;
            var10000 = (var102 = var50 - var16) == 0.0F ? 0 : (var102 < 0.0F ? -1 : 1);
            if (var1 == 0) {
               break label485;
            }

            if (var10000 <= 0) {
               label479: {
                  var10000 = var2;
                  if (var1 != 0) {
                     if (var2 == 0) {
                        var72 = Math.clamp(var47 / var22 - var39 - var50 * 0.5F, 0.0F, var16 - var50);
                        break label479;
                     }

                     var10000 = this.field3.intVal5;
                  }

                  var72 = var10000 == 1 ? 0.0F : var16 - var50;
               }

               var51 = var72;
            }
         }

         var10000 = var2;
      }

      float var25 = var10000 != 0 ? this.floatVal8 - 16.0F : this.floatVal17 - 20.0F;
      int var26 = 0;

      while (true) {
         if (var26 < 6) {
            ModuleHelper89 var27 = this.arr6[var26];
            if (var1 == 0) {
               break;
            }

            label465: {
               label675: {
                  float var103;
                  var10000 = (var103 = var27.floatVal10 - 0.002F) == 0.0F ? 0 : (var103 < 0.0F ? -1 : 1);
                  label463:
                  if (var1 != 0) {
                     if (var10000 < 0) {
                        var10000 = ((var27.flag3) ? 1 : 0);
                        if (var1 == 0) {
                           break label463;
                        }

                        if (!var27.flag3) {
                           break label675;
                        }
                     }

                     var27.floatVal7 = var27.floatVal7 + (var51 - this.floatVal32);
                     var10000 = var26;
                  }

                  float var28;
                  float var93;
                  label453: {
                     var28 = var10000 == 5 ? var25 : 44.0F + 26.0F * (float)Math.floor((var25 - 44.0F) / 26.0F);
                     var74 = var27;
                     var93 = var27.floatVal15;
                     float var10004 = 0.0F;
                     if (var1 != 0) {
                        if (var27.floatVal15 == 0.0F) {
                           var93 = var28;
                           break label453;
                        }

                        var93 = var27.floatVal15;
                        var10004 = 44.0F;
                     }

                     var93 += var10004;
                  }

                  label447: {
                     var76 = Math.min(var28, Math.max(98.0F, var93));
                     if (var1 != 0) {
                        var27.floatVal9 = var76;
                        var74 = var27;
                        if (var2 != 0) {
                           var76 = Math.clamp(this.arr5[var26] - var27.floatVal9 / 2.0F, 8.0F, this.floatVal8 - var27.floatVal9 - 8.0F);
                           break label447;
                        }

                        var76 = this.floatVal17 - var27.floatVal9;
                     }

                     var76 -= 10.0F;
                  }

                  var74.floatVal8 = var76;
                  if (var1 == 0) {
                     break label465;
                  }

                  if (var27.flag2 && var22 == 1) {
                     ModuleHelper89 var75 = var27;
                     var76 = var27.floatVal5;
                     float var91 = var39;
                     var93 = var39;
                     float var95 = var41 - var27.floatVal4;
                     if (var1 != 0) {
                        var27.floatVal7 = Math.clamp(var27.floatVal5, var39, Math.max(var39, var95));
                        var75 = var27;
                        var76 = var27.floatVal6;
                        var91 = 8.0F;
                        var93 = 8.0F;
                        var95 = var2 != 0 ? this.floatVal8 : this.floatVal17;
                     }

                     var75.floatVal8 = Math.clamp(var76, var91, Math.max(var93, var95 - var27.floatVal9 - 8.0F));
                  }
               }

               var26++;
            }

            if (var1 != 0) {
               continue;
            }
         }

         this.flag3 = this.field1.fn1(this.floatVal16, this.floatVal17, this.floatVal18, this.floatVal19, this.flag3);
         this.flag2 = ModuleHelper84.fn2(this.field3.intVal2, this.flag3);
         break;
      }

      ModuleRecord10 var52 = ModuleHelper84.arr1[this.field3.intVal2];
      int var89 = ((this.flag2) ? 1 : 0);
      if (var1 != 0) {
         var89 = this.flag2 ? var52.intVal3() : var52.intVal4();
      }

      this.intVal3 = var89;
      var10002 = ((this.flag2) ? 1 : 0);
      if (var1 != 0) {
         var10002 = this.flag2 ? -1 : -16777216;
      }

      this.intVal4 = ModuleHelper84.fn3(this.intVal3, var10002, this.field3.intVal2 == 5 ? 0.095F : 0.17F);
   }

   private ModuleRecord2 fn6(float var1, float var2) {
      return new ModuleRecord2(
         var1,
         this.field3.floatVal13,
         this.field4.floatVal6,
         this.field4.floatVal4,
         this.field4.floatVal3,
         this.field3.floatVal14,
         this.field4.floatVal5,
         this.field4.intVal4,
         this.field4.floatVal2,
         this.field3.intVal2 == 2 ? 1.0F : 0.0F,
         fn35(this.field3.intVal2),
         this.field3.floatVal15,
         ModuleHelper84.arr1[this.field3.intVal2].intVal5(),
         -1.0F,
         1.0F,
         var2
      );
   }

   public void fn351() {
      this.fn349();
      if (this.flag1 && this.floatVal10 < 0.025F) {
         this.field_22787.method_1507(null);
         return;
      }
      this.list2.clear();
      this.field10 = null;
      net.minecraft.class_276 var2 = this.field_22787.method_1522();
      if (var2.field_1482 < 32 || var2.field_1481 < 32) {
         return;
      }
      this.field1.fn1(var2, (float)var2.field_1482 / this.floatVal7, this.field3.intVal6);
      try {
         this.fn350();
         for (int var3 = 0; var3 < 6; var3++) {
            this.fn37(var3);
            if (!(this.floatVal11 < 0.002F) && !(this.floatVal20 + this.floatVal35 < 0.0F) && !(this.floatVal20 > this.floatVal7)) {
               this.field1.fn1(
                  fn3(this.arr4[var3] - 15.0F, this.floatVal20, this.floatVal11),
                  fn3(this.arr5[var3] - 15.0F, this.floatVal21, this.floatVal11),
                  fn3(30.0F, this.floatVal35, this.floatVal11),
                  fn3(30.0F, this.floatVal22, this.floatVal11),
                  this.fn6(fn3(15.0F, this.field4.floatVal7, this.floatVal11), this.floatVal10 * this.floatVal11),
                  this.flag2
               );
               if (var3 == 5 && this.floatVal11 > 0.98F) {
                  this.fn354();
               }
            }
         }

         this.field1.fn1(this.floatVal16, this.floatVal17, this.floatVal18, this.floatVal19, this.fn6(20.0F, this.floatVal10), this.flag2);

         if (this.field14 != null && this.arr7 != null && (double)(System.nanoTime() - this.longVal4) > (double)SakuraBootstrap.fn626().field19.fn718() * 1.0E9 && !this.flag1) {
            float var3 = (float)(this.arr7.length * 16 + 29);
            float var4 = Math.clamp(this.floatVal4 + 12.0F, 4.0F, this.floatVal7 - 272.0F);
            float var5 = this.floatVal5 + 16.0F + var3 < this.floatVal8 ? this.floatVal5 + 16.0F : Math.max(4.0F, this.floatVal5 - var3 - 10.0F);
            if (this.fn7(this.floatVal4, this.floatVal5) != null) {
               this.field1.fn1(var4, var5, 268.0F, var3, this.fn6(11.0F, this.floatVal10), this.flag2);
            }
         }

         this.longVal3 = this.field1.fn545();
         this.field2.longVal1 = this.longVal3;
         this.field2.flag1 = this.field3.intVal2 == 5 && !this.flag2;

         if (this.field3.flag3 && SakuraBootstrap.fn626().field13.fn705()) {
            this.field12.fn1(this, this.longVal3, this.floatVal7, this.floatVal8, this.floatVal9, this.floatVal10);
         }

         for (int var3 = 0; var3 < 6; var3++) {
            this.fn37(var3);
            if (!(this.floatVal11 < 0.78F) && !(this.floatVal20 + this.floatVal35 < 0.0F) && !(this.floatVal20 > this.floatVal7)) {
               org.lwjgl.nanovg.NanoVG.nvgSave(this.longVal3);
               org.lwjgl.nanovg.NanoVG.nvgGlobalAlpha(this.longVal3, this.floatVal10 * (this.floatVal11 - 0.78F) / 0.22F);
               org.lwjgl.nanovg.NanoVG.nvgTranslate(this.longVal3, (this.arr4[var3] - this.floatVal20) * (1.0F - this.floatVal11), (this.arr5[var3] - this.floatVal21) * (1.0F - this.floatVal11));
               org.lwjgl.nanovg.NanoVG.nvgTranslate(this.longVal3, this.floatVal20, this.floatVal21);
               org.lwjgl.nanovg.NanoVG.nvgScale(this.longVal3, this.floatVal11, this.floatVal11);
               org.lwjgl.nanovg.NanoVG.nvgTranslate(this.longVal3, -this.floatVal20, -this.floatVal21);
               this.fn353();
               org.lwjgl.nanovg.NanoVG.nvgRestore(this.longVal3);
            }
            ModuleHelper89 var4 = this.arr6[var3];
            var4.floatVal15 = this.floatVal29;
            var4.floatVal12 = this.floatVal13;
            var4.floatVal14 = this.floatVal15;
         }

         if (this.floatVal34 > 0.0F) {
            float var3 = this.floatVal7 - 32.0F;
            this.field2.fn1(16.0F + var3 * this.floatVal32 / (this.floatVal7 + this.floatVal34), this.floatVal8 - 6.0F, var3 * this.floatVal7 / (this.floatVal7 + this.floatVal34), 3.0F, 1.5F, this.intVal5);
         }

         this.fn352();
         this.fn346();
      } finally {
         this.field1.fn546();
      }
      this.fn347();
   }

   public float fn4(float var1, float var2, float var3) {
      float var10 = 0.0F;
      int var10000 = fn366();
      float var5 = fn2(var1, var2, this.floatVal16, this.floatVal17, this.floatVal18, this.floatVal19);
      int var4 = var10000;
      ModuleHelper89[] var6 = this.arr6;
      int var7 = var6.length;
      int var8 = 0;

      float var10001;
      while (true) {
         if (var8 < var7) {
            ModuleHelper89 var9 = var6[var8];
            if (var4 != 0) {
               var10 = var9.floatVal10;
               var10001 = 0.1F;
               if (var4 == 0) {
                  break;
               }

               if (var9.floatVal10 > 0.1F) {
                  var5 = Math.min(var5, fn2(var1, var2, var9.floatVal7, var9.floatVal8, var9.floatVal4, var9.floatVal9) + var3 * (1.0F - var9.floatVal10));
               }

               var8++;
            }

            if (var4 != 0) {
               continue;
            }
         }

         var10 = var5 / var3;
         var10001 = 0.0F;
         break;
      }

      return Math.clamp(var10, var10001, 1.0F);
   }

   private static float fn2(float var0, float var1, float var2, float var3, float var4, float var5) {
      return Math.max(Math.max(var2 - var0, var0 - var2 - var4), Math.max(var3 - var1, var1 - var3 - var5));
   }

   private void fn352() {
      boolean var12 = false;
      int var10000 = fn365();
      NanoVG.nvgGlobalAlpha(this.longVal3, this.floatVal10);
      int var1 = var10000;
      var10000 = this.field3.intVal5;
      if (var1 == 0) {
         var10000 = this.field3.intVal5 != 0 ? 1 : 0;
      }

      int var2 = var10000;
      var10000 = ((this.flag2) ? 1 : 0);
      if (var1 == 0) {
         var10000 = this.flag2 ? -15329241 : -328961;
      }

      int var3 = var10000;
      float var4 = Math.min(this.field3.floatVal9, (var2 != 0 ? this.floatVal8 - 12.0F : this.floatVal7 - 12.0F) / 302.0F);
      int var5 = 0;

      while (true) {
         if (var5 < 6) {
            label125: {
               float var6;
               label126: {
                  label127: {
                     var6 = var4 * (1.0F + this.arr2[var5]);
                     ClassicClickGuiScreen var10 = this;
                     if (var1 == 0) {
                        var10000 = this.intVal6;
                        if (var1 != 0) {
                           break;
                        }

                        if (this.intVal6 != var5) {
                           var12 = this.arr6[var5].flag3;
                           if (var1 != 0) {
                              break label126;
                           }

                           if (!this.arr6[var5].flag3) {
                              break label127;
                           }
                        }

                        var10 = this;
                     }

                     float var10001 = this.arr4[var5] - 15.0F * var6;
                     float var10002 = this.arr5[var5] - 15.0F * var6;
                     float var10003 = 30.0F * var6;
                     float var10004 = 30.0F * var6;
                     float var10005 = 11.0F * var6;
                     int var10006 = ((this.arr6[var5].flag3) ? 1 : 0);
                     if (var1 == 0) {
                        var10006 = this.arr6[var5].flag3 ? this.intVal5 : var3;
                     }

                     var10.field2.fn1(var10001, var10002, var10003, var10004, var10005, var10006 & 16777215 | 822083584);
                  }

                  this.field2.fn1(var5, this.arr4[var5], this.arr5[var5], 18.0F * var6, var3);
                  if (var1 != 0) {
                     break label125;
                  }

                  var12 = this.arr6[var5].flag3;
               }

               if (var12) {
                  this.field2.fn1(this.arr4[var5] - 1.7F, this.arr5[var5] + 13.0F * var6, 3.4F, 3.4F, 1.7F, this.intVal5);
               }

               var5++;
            }

            if (var1 == 0) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      float var7 = (var10000 != 0 ? this.arr5[5] : this.arr4[5]) - var4 * (24.0F + 15.0F * this.arr2[5]);
      this.field2
         .fn1(
            var2 != 0 ? this.arr4[5] - 10.0F : var7,
            var2 != 0 ? var7 : this.arr5[5] - 10.0F,
            var2 != 0 ? 20.0F : 1.0F,
            var2 != 0 ? 1.0F : 20.0F,
            0.5F,
            var3 & 16777215 | 1426063360
         );
   }

   private void fn353() {
      float var18 = 0.0F;
      int var1;
      label127: {
         int var10000 = fn365();
         this.field2.fn1(this.floatVal23, this.floatVal21 + 18.0F, arr1[this.intVal1], 13.0F, this.intVal3, 155.0F, false);
         var1 = var10000;
         ClassicClickGuiScreen var15 = this;
         if (var1 == 0) {
            if (this.intVal1 == 5) {
               this.field2.fn1(this.floatVal24, this.floatVal21 + 18.0F, "Reset", 11.0F, this.intVal3, 60.0F, true);
               this.list2.add(new ModuleRecord9(this.floatVal24 - 58.0F, this.floatVal21 + 5.0F, 64.0F, 24.0F, (var1x, var2x, var3x) -> {
                  this.field3 = new ModuleHelper84();
                  this.floatVal13 = 0.0F;
                  this.set1.clear();
                  ModuleHelper89[] var5x = this.arr6;
                  int var10000x = fn365();
                  int var6x = var5x.length;
                  int var7x = 0;
                  int var4x = var10000x;

                  while (var7x < var6x) {
                     ModuleHelper89 var8x = var5x[var7x];
                     var8x.field1 = null;
                     var7x++;
                     if (var4x != 0) {
                        break;
                     }
                  }
               }, false));
               if (var1 == 0) {
                  break label127;
               }
            }

            var15 = this;
         }

         var15.field2.fn1(this.floatVal24, this.floatVal21 + 18.0F, Integer.toString(this.list1.get(this.intVal1).size()), 11.0F, this.intVal4, 42.0F, true);
      }

      ClassicClickGuiScreen var19;
      label130: {
         label131: {
            label132: {
               label133: {
                  this.field2.fn1(this.floatVal20 + 14.0F, this.floatVal21 + 31.0F, this.floatVal35 - 28.0F, 0.6F, 0.0F, this.intVal3 & 16777215 | 855638016);
                  NanoVG.nvgSave(this.longVal3);
                  NanoVG.nvgScissor(this.longVal3, this.floatVal20 + 8.0F, this.floatVal26, this.floatVal35 - 16.0F, this.floatVal27 - this.floatVal26);
                  ModuleHelper89 var2 = this.arr6[this.intVal1];
                  float var20;
                  int var16 = (var20 = var2.floatVal4 - 250.0F) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
                  if (var1 == 0) {
                     if (var16 > 0 && var2.field1 != null) {
                        float var3 = this.floatVal23;
                        float var10001 = var2.floatVal7 + 14.0F;
                        int var10002 = ((var2.flag1) ? 1 : 0);
                        if (var1 == 0) {
                           var10002 = var2.flag1 ? 0 : 260;
                        }

                        this.floatVal23 = var10001 + var10002;
                        this.floatVal24 = this.floatVal23 + 222.0F;
                        this.field2
                           .fn1(var2.floatVal7 + 254.0F, this.floatVal21 + 10.0F, 1.0F, this.floatVal22 - 20.0F, 0.0F, this.intVal3 & 16777215 | 855638016);
                        NanoVG.nvgSave(this.longVal3);
                        NanoVG.nvgResetScissor(this.longVal3);
                        this.field2.fn1(this.floatVal23, this.floatVal21 + 18.0F, var2.field1.fn269(), 13.0F, this.intVal5, 188.0F, false);
                        this.field2.fn1(this.floatVal24, this.floatVal21 + 18.0F, "×", 15.0F, this.intVal3, 22.0F, true);
                        Module var4 = var2.field1;
                        this.list2
                           .add(
                              new ModuleRecord9(this.floatVal24 - 24.0F, this.floatVal21 + 4.0F, 30.0F, 26.0F, (var2x, var3x, var4x) -> this.fn1(var4), false)
                           );
                        NanoVG.nvgScissor(this.longVal3, this.floatVal23 - 6.0F, this.floatVal26, 234.0F, this.floatVal27 - this.floatVal26);
                        this.floatVal25 = this.floatVal26 - var2.floatVal1;
                        this.fn7(var4);
                        var2.floatVal3 = Math.max(0.0F, this.floatVal25 + var2.floatVal1 - this.floatVal27);
                        var2.floatVal2 = Math.clamp(var2.floatVal2, 0.0F, var2.floatVal3);
                        if (var1 == 0) {
                           if (var2.floatVal3 > 0.0F) {
                              float var5 = (this.floatVal27 - this.floatVal26)
                                 * (this.floatVal27 - this.floatVal26)
                                 / (this.floatVal27 - this.floatVal26 + var2.floatVal3);
                              this.field2
                                 .fn1(
                                    this.floatVal24 + 6.0F,
                                    this.floatVal26 + (this.floatVal27 - this.floatVal26 - var5) * Math.min(1.0F, var2.floatVal1 / var2.floatVal3),
                                    2.0F,
                                    var5,
                                    1.0F,
                                    this.intVal5
                                 );
                           }

                           NanoVG.nvgRestore(this.longVal3);
                           this.floatVal23 = var3;
                        }

                        this.floatVal24 = this.floatVal23 + 222.0F;
                     }

                     this.floatVal25 = this.floatVal26 - this.floatVal12;
                     var19 = this;
                     if (var1 != 0) {
                        break label133;
                     }

                     var16 = this.intVal1;
                  }

                  if (var16 == 5) {
                     this.fn355();
                     if (var1 == 0) {
                        break label132;
                     }
                  }
               }

               List var11 = this.list1.get(this.intVal1);
               int var13 = this.fn34(this.intVal1);
               int var14 = (var11.size() + var13 - 1) / var13;
               float var6 = this.floatVal25;
               float var7 = this.floatVal25;
               float var8 = this.floatVal23;
               int var9 = 0;

               while (var9 < var13) {
                  this.floatVal23 = var8 + 250 * var9;
                  this.floatVal24 = this.floatVal23 + 222.0F;
                  this.floatVal25 = var6;
                  var18 = var9 * var14;
                  if (var1 != 0) {
                     break label131;
                  }

                  int var10 = (int)(var18);

                  label102: {
                     while (var10 < Math.min(var11.size(), (var9 + 1) * var14)) {
                        this.fn6((Module)var11.get(var10));
                        var10++;
                        if (var1 != 0) {
                           break label102;
                        }

                        if (var1 != 0) {
                           break;
                        }
                     }

                     var7 = Math.max(var7, this.floatVal25);
                     var9++;
                  }

                  if (var1 != 0) {
                     break;
                  }
               }

               this.floatVal25 = var7;
               this.floatVal23 = var8;
               this.floatVal24 = this.floatVal23 + 222.0F;
            }

            this.floatVal29 = this.floatVal25 + this.floatVal12 - this.floatVal26;
            this.floatVal15 = Math.max(0.0F, this.floatVal29 - (this.floatVal27 - this.floatVal26));
            this.floatVal13 = Math.clamp(this.floatVal13, 0.0F, this.floatVal15);
            var19 = this;
            if (var1 != 0) {
               break label130;
            }

            float var21;
            var18 = (var21 = this.floatVal15 - 0.0F) == 0.0F ? 0 : (var21 < 0.0F ? -1 : 1);
         }

         if (var18 > 0) {
            var19 = this;
            if (var1 != 0) {
               break label130;
            }

            if (this.floatVal14 > 0.0F) {
               float var12 = Math.max(14.0F, (this.floatVal27 - this.floatVal26) * (this.floatVal27 - this.floatVal26) / this.floatVal29);
               this.field2
                  .fn1(
                     this.floatVal23 + 229.0F,
                     this.floatVal26 + (this.floatVal27 - this.floatVal26 - var12) * this.floatVal12 / this.floatVal15,
                     2.0F,
                     var12,
                     1.0F,
                     this.intVal3 & 16777215 | (int)(this.floatVal14 * 115.0F) << 24
                  );
            }
         }

         var19 = this;
      }

      NanoVG.nvgRestore(var19.longVal3);
   }

   private boolean fn41(float var1) {
      int var2 = fn366();
      float var3;
      int var10000 = (var3 = var1 + 13.0F - this.floatVal26) == 0.0F ? 0 : (var3 < 0.0F ? -1 : 1);
      if (var2 != 0) {
         if (var10000 <= 0) {
            return false;
         }

         float var4;
         var10000 = (var4 = var1 - 13.0F - this.floatVal28) == 0.0F ? 0 : (var4 < 0.0F ? -1 : 1);
      }

      if (var2 == 0) {
         return (var10000 != 0);
      } else {
         return (var10000 < 0);
      }
   }

   private void fn1(float var1, float var2, float var3, float var4, ModuleApi3 var5, boolean var6) {
      int var10000 = fn366();
      float var8 = Math.max(this.floatVal26, var2);
      float var9 = Math.min(this.floatVal28, var2 + var4);
      int var7 = var10000;
      if (var7 != 0 && var9 > var8) {
         this.list2.add(new ModuleRecord9(var1, var8, var3, var9 - var8, var5, var6));
      }
   }

   private void fn1(float var1, Runnable var2) {
      this.fn1(this.floatVal23 - 5.0F, var1 - 13.0F, 232.0F, 26.0F, (var1x, var2x, var3) -> var2.run(), false);
   }

   private void fn1(Object var1) {
      ModuleHelper89 var7 = null;
      int var2 = fn365();
      boolean var10000 = var1 instanceof Module;
      if (var2 == 0) {
         if (var10000) {
            Module var3;
            ModuleHelper89 var5;
            label77: {
               var3 = (Module)var1;
               int var4 = fn5(var3);
               var5 = this.arr6[var4];
               this.field16.remove(var4);
               this.field16.add(var4);
               Module var6 = var5.field1;
               if (var2 == 0) {
                  if (var5.field1 != null) {
                     this.set1.remove(var5.field1);
                     this.map2.remove(var5.field1);
                  }

                  var7 = var5;
                  if (var2 != 0) {
                     break label77;
                  }

                  var6 = var5.field1;
               }

               if (var6 == var3) {
                  var5.field1 = null;
                  return;
               }

               var5.field1 = var3;
               var7 = var5;
            }

            int var10001;
            label56: {
               label79: {
                  float var8;
                  var10001 = (var8 = var5.floatVal7 + 510.0F - (this.floatVal7 - 10.0F)) == 0.0F ? 0 : (var8 < 0.0F ? -1 : 1);
                  if (var2 == 0) {
                     if (var10001 <= 0) {
                        break label79;
                     }

                     float var9;
                     var10001 = (var9 = var5.floatVal7 - 260.0F) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
                  }

                  if (var2 != 0) {
                     break label56;
                  }

                  if (var10001 > 0) {
                     var10001 = 1;
                     break label56;
                  }
               }

               var10001 = 0;
            }

            var7.flag1 = (var10001 != 0);
            var5.floatVal1 = var5.floatVal2 = 0.0F;
            var5.flag2 = false;
            this.set1.add(var3);
            return;
         }

         var10000 = this.set1.remove(var1);
      }

      if (var2 == 0 && !var10000) {
         this.set1.add(var1);
      }
   }

   private float fn1(String var1, String var2, float var3) {
      int var4;
      float var5;
      ClassicClickGuiScreen var7;
      label53: {
         int var10000 = fn366();
         var5 = this.floatVal25 + 13.0F;
         this.floatVal25 += 26.0F;
         var4 = var10000;
         boolean var6 = this.fn41(var5);
         if (var4 != 0) {
            if (!var6) {
               return var5;
            }

            var7 = this;
            if (var4 == 0) {
               break label53;
            }

            var6 = this.fn1(this.floatVal23 - 5.0F, var5 - 13.0F, 232.0F, 26.0F);
         }

         if (var6) {
            this.field2.fn1(this.floatVal23 - 5.0F, var5 - 12.0F, 232.0F, 24.0F, 7.0F, this.intVal3 & 16777215 | 352321536);
         }

         var7 = this;
      }

      NvgTextHelper var8 = var7.field2;
      float var10001 = this.floatVal23 + var3;
      float var10002 = var5;
      String var10003 = var1;
      float var10004 = this.field3.floatVal12 - 1.0F;
      int var10005 = this.intVal3;
      float var10006 = 217.0F - var3;
      int var10007 = ((var2.isEmpty()) ? 1 : 0);
      if (var4 != 0) {
         var10007 = var10007 != 0 ? 0 : 93;
      }

      var10006 -= var10007;
      boolean var10 = false;
      if (var4 != 0) {
         var8.fn1(var10001, var5, var1, var10004, var10005, var10006, false);
         if (var2.isEmpty()) {
            return var5;
         }

         var8 = this.field2;
         var10001 = this.floatVal24;
         var10002 = var5;
         var10003 = var2;
         var10004 = this.field3.floatVal12 - 1.5F;
         var10005 = this.intVal4;
         var10006 = 92.0F;
         var10 = true;
      }

      var8.fn1(var10001, var10002, var10003, var10004, var10005, var10006, var10);
      return var5;
   }

   private void fn1(Object var1, float var2, boolean var3, Runnable var4) {
      ClassicClickGuiScreen var10007 = null;
      int var5 = fn366();
      ClassicClickGuiScreen var10000 = this;
      if (var5 != 0) {
         if (!this.fn41(var2)) {
            return;
         }

         var10000 = this;
      }

      float var6 = fn3(var10000.map1.getOrDefault(var1, var3 ? 1.0F : 0.0F), var3 ? 1.0F : 0.0F, this.fn40(23.0F));
      this.map1.put(var1, var6);
      float var10001 = this.floatVal24 - 30.0F;
      float var10002 = var2 - 9.0F;
      int var10006 = ((this.flag2) ? 1 : 0);
      if (var5 != 0) {
         var10006 = this.flag2 ? 1613904204 : 1392508927;
      }

      int var11;
      label76: {
         var10007 = this;
         label75:
         if (var5 != 0) {
            if (!this.flag2) {
               var10007 = this;
               if (var5 == 0) {
                  break label75;
               }

               if (this.field3.intVal2 != 1) {
                  var11 = ModuleHelper84.fn3(this.intVal5, -1, this.field3.intVal2 == 2 ? 0.82F : 0.36F);
                  break label76;
               }
            }

            var10007 = this;
         }

         var11 = var10007.intVal5;
      }

      label66: {
         this.field2.fn1(var10001, var10002, 30.0F, 18.0F, 9.0F, ModuleHelper84.fn3(var10006, var11, var6));
         var10001 = this.floatVal24 - 28.0F + 12.0F * var6;
         var10002 = var2 - 7.0F;
         var10006 = this.field3.intVal2;
         var11 = 2;
         if (var5 != 0) {
            if (this.field3.intVal2 != 2) {
               var10006 = -1;
               break label66;
            }

            var10006 = -1;
            var11 = -14079700;
         }

         var10006 = ModuleHelper84.fn3(var10006, var11, var6);
      }

      this.field2.fn1(var10001, var10002, 14.0F, 14.0F, 7.0F, var10006);
      this.fn1(this.floatVal24 - 36.0F, var2 - 13.0F, 41.0F, 26.0F, (var1x, var2x, var3x) -> var4.run(), false);
   }

   private void fn6(Module var1) {
      boolean var10 = false;
      float var6 = 0.0F;
      int var7 = 0;
      ClassicClickGuiScreen var11;
      label199: {
         float var3 = this.floatVal25 + 13.0F;
         int var10000 = fn366();
         this.floatVal25 += 26.0F;
         int var2 = var10000;
         int var5 = ((this.fn41(var3)) ? 1 : 0);
         if (var2 != 0) {
            label140:
            if (var5 != 0) {
               label191: {
                  label202: {
                     var6 = ((this.fn1(this.floatVal23 - 5.0F, var3 - 13.0F, 232.0F, 26.0F)) ? 1.0F : 0.0F);
                     if (var2 != 0) {
                        if (var6 == 0) {
                           break label202;
                        }

                        float var12;
                        var6 = (var12 = this.floatVal5 - this.floatVal26) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
                     }

                     if (var2 != 0) {
                        if (var6 < 0) {
                           break label202;
                        }

                        float var13;
                        var6 = (var13 = this.floatVal5 - this.floatVal28) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1);
                     }

                     if (var2 == 0) {
                        break label191;
                     }

                     if (var6 < 0) {
                        var6 = 1;
                        break label191;
                     }
                  }

                  var6 = 0;
               }

               int var4 = (int)(var6);
               var7 = var4;
               label175:
               if (var2 != 0) {
                  if (var4 != 0) {
                     float var14;
                     var7 = (var14 = this.floatVal11 - 0.95F) == 0.0F ? 0 : (var14 < 0.0F ? -1 : 1);
                     if (var2 == 0) {
                        break label175;
                     }

                     if (var7 > 0) {
                        var7 = this.intVal1;
                        if (var2 == 0) {
                           break label175;
                        }

                        if (this.intVal1 == this.intVal2) {
                           this.field10 = var1;
                        }
                     }
                  }

                  var7 = var4;
               }

               label165: {
                  label164: {
                     label163: {
                        if (var2 != 0) {
                           if (var7 != 0) {
                              break label163;
                           }

                           var11 = this;
                           if (var2 == 0) {
                              break label165;
                           }

                           var7 = ((this.set1.contains(var1)) ? 1 : 0);
                        }

                        if (var7 == 0) {
                           break label164;
                        }
                     }

                     this.field2.fn1(this.floatVal23 - 5.0F, var3 - 12.0F, 232.0F, 24.0F, 8.0F, this.intVal3 & 16777215 | 385875968);
                  }

                  var11 = this;
               }

               NvgTextHelper var9 = var11.field2;
               float var10001 = this.floatVal23;
               String var10003 = var1.fn269();
               float var10004 = this.field3.floatVal12;
               int var10005 = ((var1.fn273()) ? 1 : 0);
               if (var2 != 0) {
                  var10005 = var10005 != 0 ? this.intVal3 : this.intVal4;
               }

               label151: {
                  label204: {
                     var9.fn1(var10001, var3, var10003, var10004, var10005, 177.0F, false);
                     var10 = var1 instanceof Profiles;
                     if (var2 != 0) {
                        if (var10) {
                           this.field2.fn1(this.floatVal24 - 21.0F, var3, "Open", 11.0F, this.intVal5, 44.0F, true);
                           this.fn1(var3, ProfileSyncManager::fn573);
                           this.fn1(this.floatVal24 - 17.0F, var3 - 13.0F, 22.0F, 26.0F, (var2x, var3x, var4x) -> this.fn1(var1), false);
                           if (var2 != 0) {
                              break label204;
                           }
                        }

                        var10 = var1 instanceof TextMaker;
                     }

                     if (var2 != 0) {
                        if (var10) {
                           this.field2.fn1(this.floatVal24, var3, "Open", 11.0F, this.intVal5, 44.0F, true);
                           this.fn1(var3, () -> this.field_22787.method_1507(new ModuleHelper76(this, true)));
                           return;
                        }

                        var10 = var1 instanceof TxTMaker;
                     }

                     if (var2 == 0) {
                        break label151;
                     }

                     if (var10) {
                        this.field2.fn1(this.floatVal24, var3, "Open", 11.0F, this.intVal5, 44.0F, true);
                        this.fn1(var3, () -> this.field_22787.method_1507(new ModuleHelper88(this)));
                        return;
                     }
                  }

                  var10 = var1 instanceof Profiles;
               }

               if (var2 != 0) {
                  if (!var10) {
                     this.fn1(var3, () -> this.fn1(var1));
                  }

                  var10 = var1.fn78();
               }

               if (var10) {
                  this.fn1(var1, var3, var1.fn273(), var1::fn274);
                  if (var2 != 0) {
                     break label140;
                  }
               }

               this.field2.fn1(this.floatVal24, var3, this.set1.contains(var1) ? "−" : "+", 13.0F, this.intVal3, 24.0F, true);
            }

            var11 = this;
            if (var2 == 0) {
               break label199;
            }

            float var15;
            var5 = (var15 = this.arr6[this.intVal1].floatVal4 - 250.0F) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
         }

         if (var5 > 0) {
            return;
         }

         var11 = this;
      }

      var11.fn7(var1);
   }

   private void fn7(Module var1) {
      ClassicClickGuiScreen var15 = null;
      boolean var14 = false;
      int var2 = fn366();
      Object var10000 = this.set1;
      if (var2 != 0) {
         Module var10001;
         label128: {
            if (!this.set1.contains(var1)) {
               var10000 = this.map2;
               var10001 = var1;
               if (var2 == 0) {
                  break label128;
               }

               if (!this.map2.containsKey(var1)) {
                  return;
               }
            }

            var10000 = this.map2;
            var10001 = var1;
         }

         var10000 = ((Map<Module, Float>)var10000).getOrDefault(var10001, 0.0F);
      }

      float var3 = fn3((Float)var10000, this.set1.contains(var1) ? 1.0F : 0.0F, this.fn40(21.0F));
      float var13 = var3;
      if (var2 != 0) {
         label117: {
            if (var3 < 0.003F) {
               if (var2 == 0) {
                  break label117;
               }

               if (!this.set1.contains(var1)) {
                  this.map2.remove(var1);
                  if (var2 != 0) {
                     return;
                  }
               }
            }

            this.map2.put(var1, var3);
         }

         var13 = this.floatVal25;
      }

      float var4 = var13;
      int var5 = 2;
      Iterator var6 = var1.fn272().iterator();

      label134: {
         label135: {
            while (true) {
               if (var6.hasNext()) {
                  EventHelper6 var7 = (EventHelper6)var6.next();
                  var5 += this.fn2(var7);
                  if (var2 == 0) {
                     break;
                  }

                  if (var2 != 0) {
                     continue;
                  }
               }

               var14 = this.field3.flag1;
               if (var2 == 0) {
                  break label135;
               }

               if (this.field3.flag1) {
                  var5++;
               }

               this.floatVal28 = Math.min(this.floatVal27, var4 + 26 * var5 * var3);
               NanoVG.nvgSave(this.longVal3);
               NanoVG.nvgIntersectScissor(this.longVal3, this.floatVal23 - 6.0F, var4, 234.0F, 26 * var5 * var3);
               break;
            }

            var15 = this;
            if (var2 == 0) {
               break label134;
            }

            var14 = this.field3.flag1;
         }

         if (var14) {
            this.fn1(Objects.toString(var1.fn270(), ""), "", 6.0F);
         }

         var15 = this;
      }

      float var10 = var15.fn1("Keybind", this.field6 == var1 ? "Press key" : KeyNameHelper.fn9(var1.fn275()), 8.0F);
      this.fn1(var10, () -> this.field6 = var1);
      float var11 = this.fn1("Favourite", var1.fn276() ? "Yes" : "No", 8.0F);
      this.fn1(var11, () -> {
         int var1x = fn365();
         boolean var10001x = var1.fn276();
         if (var1x == 0) {
            var10001x = !var10001x;
         }

         var1.fn7(var10001x);
      });

      label90: {
         for (EventHelper6 var9 : var1.fn272()) {
            this.fn1(var9, 8.0F);
            if (var2 == 0) {
               break label90;
            }

            if (var2 == 0) {
               break;
            }
         }

         NanoVG.nvgRestore(this.longVal3);
         this.floatVal28 = this.floatVal27;
      }

      this.floatVal25 = var4 + (this.floatVal25 - var4) * var3;
   }

   private int fn2(EventHelper6<?> var1) {
      int var2 = fn365();
      int var10000 = ((var1.fn725()) ? 1 : 0);
      if (var2 == 0) {
         if (var10000 == 0) {
            return 0;
         }

         var10000 = ((var1 instanceof RangeSetting) ? 1 : 0);
      }

      if (var2 == 0) {
         if (var10000 != 0) {
            return 2;
         }

         var10000 = ((this.set1.contains(var1)) ? 1 : 0);
      }

      if (var2 == 0) {
         if (var10000 == 0) {
            return 1;
         }

         var10000 = ((var1 instanceof EventHelper4) ? 1 : 0);
      }

      if (var2 == 0) {
         if (var10000 != 0) {
            EventHelper4 var3 = (EventHelper4)var1;
            if (var2 == 0) {
               int var7 = 1;
               Iterator var8 = var3.fn709().iterator();

               while (true) {
                  if (var8.hasNext()) {
                     EventHelper6 var6 = (EventHelper6)var8.next();
                     var10000 = var7 + this.fn2(var6);
                     if (var2 != 0) {
                        break;
                     }

                     var7 = var10000;
                     if (var2 == 0) {
                        continue;
                     }
                  }

                  var10000 = var7;
                  break;
               }

               return var10000;
            }
         }

         var10000 = ((var1 instanceof EventHelper3) ? 1 : 0);
      }

      if (var2 == 0) {
         if (var10000 != 0) {
            EventHelper3 var4 = (EventHelper3)var1;
            return 1 + var4.fn707().size();
         }

         var10000 = ((var1 instanceof StringListSetting) ? 1 : 0);
      }

      if (var2 == 0) {
         if (var10000 != 0) {
            StringListSetting var5 = (StringListSetting)var1;
            return 1 + var5.fn315().size();
         }

         var10000 = ((var1 instanceof ColorSetting) ? 1 : 0);
      }

      if (var2 == 0) {
         var10000 = var10000 != 0 ? 6 : 1;
      }

      return var10000;
   }

   private void fn1(EventHelper6<?> var1, float var2) {
      long var32 = 0;
      int var3 = fn366();
      EventHelper6 var10000 = var1;
      if (var3 != 0) {
         if (!var1.fn725()) {
            return;
         }

         var10000 = var1;
      }

      String var4 = var10000.fn723();
      boolean var28 = var1 instanceof CoreHelper28;
      if (var3 != 0) {
         if (var28) {
            CoreHelper28 var5;
            String var15;
            String var33;
            label299: {
               var5 = (CoreHelper28)var1;
               var15 = Objects.toString(var5.fn724(), "");
               ClassicClickGuiScreen var10003 = this;
               if (var3 != 0) {
                  if (this.field9 != var5) {
                     var33 = var15;
                     break label299;
                  }

                  var10003 = this;
               }

               var33 = var10003.str1 + "|";
            }

            this.fn1(this.fn1(var4, var33, var2), () -> {
               this.field9 = var5;
               this.str1 = var15;
            });
            if (var3 != 0) {
               return;
            }
         }

         var28 = var1 instanceof EventHelper2;
      }

      if (var3 != 0) {
         if (var28) {
            EventHelper2 var6 = (EventHelper2)var1;
            float var19 = this.fn1(var4, " ", var2);
            this.fn1(var6, var19, var6.fn705(), var6::fn706);
            if (var3 != 0) {
               return;
            }
         }

         var28 = var1 instanceof NumberSetting;
      }

      if (var3 != 0) {
         if (var28) {
            NumberSetting var7;
            String var35;
            double var10002;
            label279: {
               var7 = (NumberSetting)var1;
               var10002 = var7.fn720();
               NumberSetting var34 = this.field8;
               if (var3 != 0) {
                  if (this.field8 == var7) {
                     var35 = this.str1 + "|";
                     break label279;
                  }

                  var34 = var7;
               }

               var35 = var34.fn717();
            }

            this.fn1(var4, var10002, var35, var7::fn37, var7);
            if (var3 != 0) {
               return;
            }
         }

         var28 = var1 instanceof RangeSetting;
      }

      if (var3 != 0) {
         if (var28) {
            RangeSetting var8 = (RangeSetting)var1;
            double var20 = var8.fn712();
            double var17 = var8.fn713() - var20;
            this.fn1(var4 + " min", (var8.fn714() - var20) / var17, var8.fn714() + "", var8::fn34, null);
            this.fn1(var4 + " max", (var8.fn715() - var20) / var17, var8.fn715() + "", var8::fn35, null);
            if (var3 != 0) {
               return;
            }
         }

         var28 = var1 instanceof EventHelper4;
      }

      if (var3 != 0) {
         if (var28) {
            EventHelper4 var9 = (EventHelper4)var1;
            this.fn1(this.fn1(var4, this.set1.contains(var1) ? "−" : "+", var2), () -> this.fn1(var1));
            if (!this.set1.contains(var1)) {
               return;
            }

            for (EventHelper6 var16 : var9.fn709()) {
               this.fn1(var16, Math.min(24.0F, var2 + 7.0F));
               if (var3 == 0) {
                  return;
               }

               if (var3 == 0) {
                  break;
               }
            }

            if (var3 != 0) {
               return;
            }
         }

         var28 = var1 instanceof EventHelper3;
      }

      if (var3 != 0) {
         if (var28) {
            EventHelper3 var10 = (EventHelper3)var1;
            float var22 = this.fn1(var4, " ", var2);
            boolean var29 = this.fn41(var22);
            if (var3 != 0) {
               if (var29) {
                  this.field2.fn1(this.floatVal24 - 14.0F, var22, var10.fn724(), this.field3.floatVal12 - 1.5F, this.intVal4, 78.0F, true);
                  this.field2.fn1(this.floatVal24 - 4.0F, var22, this.intVal4, this.set1.contains(var1));
               }

               this.fn1(var22, () -> this.fn1(var1));
               var29 = this.set1.contains(var1);
            }

            if (var29) {
               for (String var27 : var10.fn707()) {
                  if (var3 == 0) {
                     return;
                  }

                  this.fn1(this.fn1(var27, var10.fn98(var27) ? "Selected" : "", var2 + 7.0F), () -> {
                     int var10000x = fn366();
                     var10.fn4(var27);
                     int var4x = var10000x;
                     if (var4x != 0) {
                        if (var10 == SakuraBootstrap.fn626().field7) {
                           SakuraBootstrap.fn626().fn74();
                        }

                        this.fn1(var1);
                     }
                  });
                  if (var3 == 0) {
                     break;
                  }
               }
            }

            if (var3 != 0) {
               return;
            }
         }

         var28 = var1 instanceof StringListSetting;
      }

      if (var3 != 0) {
         if (var28) {
            StringListSetting var11 = (StringListSetting)var1;
            this.fn1(this.fn1(var4, var11.fn703(), var2), () -> this.fn1(var1));
            if (!this.set1.contains(var1)) {
               return;
            }

            for (String var26 : var11.fn315()) {
               if (var3 == 0) {
                  return;
               }

               this.fn1(this.fn1(var26, var11.fn96(var26) ? "On" : "Off", var2 + 7.0F), () -> var11.fn97(var26));
               if (var3 == 0) {
                  break;
               }
            }

            if (var3 != 0) {
               return;
            }
         }

         var28 = var1 instanceof EventHelper1;
      }

      if (var3 != 0) {
         if (var28) {
            EventHelper1 var12 = (EventHelper1)var1;
            this.fn1(this.fn1(var4, this.field6 == var12 ? "Press key" : KeyNameHelper.fn9(var12.fn701()), var2), () -> this.field6 = var12);
            if (var3 != 0) {
               return;
            }
         }

         var28 = var1 instanceof ColorSetting;
      }

      label320: {
         if (var3 != 0) {
            if (var28) {
               ColorSetting var13 = (ColorSetting)var1;
               this.fn1(var4, var13, var13.fn724(), var1x -> {
                  var13.fn22(false);
                  var13.fn4(var1x);
               });
               ClassicClickGuiScreen var30 = this;
               if (var3 != 0) {
                  if (!this.set1.contains(var13)) {
                     return;
                  }

                  var30 = this;
               }

               var30.fn1(this.fn1("Theme color", var13.fn721() ? "On" : "Off", var2), () -> {
                  int var1x = fn366();
                  boolean var10001 = var13.fn721();
                  if (var1x != 0) {
                     var10001 = !var10001;
                  }

                  var13.fn22(var10001);
               });
               if (var3 != 0) {
                  return;
               }
            }

            var10000 = var1;
            if (var3 == 0) {
               break label320;
            }

            var28 = var1 instanceof EventHelper5;
         }

         if (!var28) {
            return;
         }

         var10000 = var1;
      }

      EventHelper5 var14;
      label179: {
         var14 = (EventHelper5)var10000;
         if (this.field7 == var14) {
            long var36;
            var32 = (var36 = System.nanoTime() - this.longVal1) == 0L ? 0 : (var36 < 0L ? -1 : 1);
            if (var3 == 0) {
               break label179;
            }

            if (var32 < 0) {
               var32 = 1;
               break label179;
            }
         }

         var32 = 0;
      }

      int var24 = (int)var32;
      this.fn1(this.fn1(var4, var24 != 0 ? "Confirm" : "Run", var2), () -> {
         int var3x = fn366();
         EventHelper5 var10000x = var14;
         if (var3x != 0) {
            if (var14.fn710() && (var24 == 0)) {
               this.field7 = var14;
               this.longVal1 = System.nanoTime() + longVal5;
               if (var3x != 0) {
                  return;
               }
            }

            this.field7 = null;
            var10000x = var14;
         }

         var10000x.fn711();
      });
   }

   private void fn1(String var1, double var2, String var4, DoubleConsumer var5, NumberSetting var6) {
      int var10000 = fn365();
      float var8 = this.floatVal25 + 13.0F;
      this.floatVal25 += 26.0F;
      int var7 = var10000;
      ClassicClickGuiScreen var11 = this;
      if (var7 == 0) {
         if (!this.fn41(var8)) {
            return;
         }

         var11 = this;
      }

      float var9 = var11.floatVal23 + 99.0F;
      float var10 = 69.0F;
      this.field2.fn1(this.floatVal23 + 3.0F, var8, var1, this.field3.floatVal12 - 1.5F, this.intVal3, 90.0F, false);
      this.field2.fn1(this.floatVal24, var8, var4, this.field3.floatVal12 - 2.0F, this.intVal3, 48.0F, true);
      this.field2.fn1(var9, var8 - 2.0F, var10, 4.0F, 2.0F, this.intVal3 & 16777215 | 956301312);
      this.field2.fn1(var9, var8 - 2.0F, (float)var2 * var10, 4.0F, 2.0F, this.intVal5);
      float var10001 = var9 + (float)var2 * var10 - 5.0F;
      float var10002 = var8 - 5.0F;
      int var10006 = ((this.flag2) ? 1 : 0);
      if (var7 == 0) {
         var10006 = this.flag2 ? -13552053 : -1;
      }

      this.field2.fn1(var10001, var10002, 10.0F, 10.0F, 5.0F, var10006);
      this.fn1(var9 - 6.0F, var8 - 12.0F, var10 + 60.0F, 24.0F, (var5x, var6x, var7x) -> {
         int var8x = fn366();
         label42:
         if (var6 != null) {
            ClassicClickGuiScreen var9x;
            label40: {
               label45: {
                  int var10000x = ((var7x) ? 1 : 0);
                  if (var8x != 0) {
                     if (var7x) {
                        break label45;
                     }

                     float var10x;
                     var10000x = (var10x = var5x - (var9 + var10 + 7.0F)) == 0.0F ? 0 : (var10x < 0.0F ? -1 : 1);
                  }

                  if (var10000x <= 0) {
                     break label42;
                  }

                  var9x = this;
                  if (var8x == 0) {
                     break label40;
                  }

                  if (this.field5 != null) {
                     break label42;
                  }
               }

               this.field8 = var6;
               this.str1 = "";
               var9x = this;
            }

            var9x.field5 = null;
            if (var8x != 0) {
               return;
            }
         }

         var5.accept(Math.clamp((var5x - var9) / var10, 0.0F, 1.0F));
      }, true);
   }

   private void fn1(String var1, Object var2, int var3, IntConsumer var4) {
      float var16 = 0.0F;
      int var5;
      ClassicClickGuiScreen var13;
      label84: {
         int var10000 = fn366();
         float var6 = this.fn1(var1, " ", 4.0F);
         this.fn1(var6, () -> this.fn1(var2));
         var5 = var10000;
         boolean var12 = this.fn41(var6);
         if (var5 != 0) {
            if (var12) {
               this.field2.fn1(this.floatVal24 - 30.0F, var6 - 9.0F, 31.0F, 18.0F, 7.0F, this.intVal3 & 16777215 | 1140850688);
               this.field2.fn1(this.floatVal24 - 29.0F, var6 - 8.0F, 29.0F, 16.0F, 6.0F, var3);
            }

            var13 = this;
            if (var5 == 0) {
               break label84;
            }

            var12 = this.set1.contains(var2);
         }

         if (!var12) {
            return;
         }

         var13 = this;
      }

      float var7 = var13.floatVal25 + 4.0F;
      float var8 = this.floatVal23 + 6.0F;
      this.floatVal25 += 104.0F;
      float var17;
      int var14 = (var17 = var7 - this.floatVal28) == 0.0F ? 0 : (var17 < 0.0F ? -1 : 1);
      if (var5 != 0) {
         if (var14 > 0) {
            return;
         }

         float var18;
         var14 = (var18 = var7 + 98.0F - this.floatVal26) == 0.0F ? 0 : (var18 < 0.0F ? -1 : 1);
      }

      if (var5 != 0) {
         if (var14 < 0) {
            return;
         }

         var14 = var3 >> 16 & 0xFF;
      }

      float[] var9;
      label60: {
         var9 = Color.RGBtoHSB(var14, var3 >> 8 & 0xFF, var3 & 0xFF, null);
         float[] var15 = var9;
         byte var10001 = 1;
         if (var5 != 0) {
            if (var9[1] == 0.0F) {
               var16 = this.map3.getOrDefault(var2, 0.0F);
               break label60;
            }

            var15 = var9;
            var10001 = 0;
         }

         var16 = var15[var10001];
      }

      float var10 = var16;
      this.field2.fn1(var8, var7, 94.0F, 94.0F, -1, Color.HSBtoRGB(var10, 1.0F, 1.0F), false);
      this.field2.fn1(var8, var7, 94.0F, 94.0F, 0, -16777216, true);
      int var11 = 0;

      label53: {
         while (var11 < 6) {
            this.field2
               .fn1(
                  var8 + 105.0F,
                  var7 + var11 * 15.66667F,
                  30.0F,
                  15.75F,
                  Color.HSBtoRGB(var11 / 6.0F, 1.0F, 1.0F),
                  Color.HSBtoRGB((var11 + 1) / 6.0F, 1.0F, 1.0F),
                  true
               );
            var11++;
            if (var5 == 0) {
               break label53;
            }

            if (var5 == 0) {
               break;
            }
         }

         this.field2.fn1(var8 + 148.0F, var7, 54.0F, 94.0F, var3 | 0xFF000000, var3 & 16777215, true);
         this.field2.fn1(var8 + 94.0F * var9[1] - 3.0F, var7 + 94.0F * (1.0F - var9[2]) - 3.0F, 6.0F, 6.0F, 3.0F, -1);
         this.field2.fn1(var8 + 104.0F, var7 + 94.0F * var10 - 1.0F, 32.0F, 2.0F, 1.0F, -1);
         this.field2.fn1(var8 + 147.0F, var7 + 94.0F * (1.0F - (var3 >>> 24) / 255.0F) - 1.0F, 56.0F, 2.0F, 1.0F, -1);
         this.fn1(
            var8,
            var7,
            94.0F,
            94.0F,
            (var5x, var6x, var7x) -> var4.accept(
               var3 & 0xFF000000
                  | Color.HSBtoRGB(var10, Math.clamp((var5x - var8) / 94.0F, 0.0F, 1.0F), 1.0F - Math.clamp((var6x - var7) / 94.0F, 0.0F, 1.0F)) & 16777215
            ),
            true
         );
         this.fn1(var8 + 105.0F, var7, 30.0F, 94.0F, (var6x, var7x, var8x) -> {
            float var9x = Math.clamp((var7x - var7) / 94.0F, 0.0F, 1.0F);
            this.map3.put(var2, var9x);
            var4.accept(var3 & 0xFF000000 | Color.HSBtoRGB(var9x, var9[1], var9[2]) & 16777215);
         }, true);
      }

      this.fn1(
         var8 + 148.0F,
         var7,
         54.0F,
         94.0F,
         (var3x, var4x, var5x) -> var4.accept(var3 & 16777215 | Math.round(255.0F * (1.0F - Math.clamp((var4x - var7) / 94.0F, 0.0F, 1.0F))) << 24),
         true
      );
   }

   private void fn34(String var1) {
      int var2 = fn366();
      ClassicClickGuiScreen var10000 = this;
      float var10001 = this.floatVal25 + 13.0F;
      if (var2 != 0) {
         if (this.fn41(var10001)) {
            this.field2.fn1(this.floatVal23, this.floatVal25 + 13.0F, var1, 12.0F, this.intVal3, 200.0F, false);
         }

         var10000 = this;
         var10001 = this.floatVal25 + 26.0F;
      }

      var10000.floatVal25 = var10001;
   }

   private void fn354() {
      int var10000 = fn366();
      int var2 = 0;
      int var1 = var10000;

      while (var2 < ModuleHelper84.arr1.length) {
         float var3 = this.floatVal26 - this.floatVal12 + 28.0F + var2 / 2 * 28;
         if (var1 != 0) {
            if (!(var3 < this.floatVal26) && !(var3 + 24.0F > this.floatVal27)) {
               ModuleRecord10 var4 = this.field3.fn46(var2);
               this.field1
                  .fn1(
                     this.floatVal23 + var2 % 2 * 113,
                     var3,
                     108.0F,
                     24.0F,
                     new ModuleRecord2(
                        10.0F,
                        4.0F,
                        var4.floatVal2(),
                        var4.floatVal3(),
                        var4.floatVal4(),
                        0.03F,
                        var4.floatVal1(),
                        var2 == 6 && this.field3.intVal2 == 6 ? this.field3.intVal4 : var4.intVal1(),
                        this.field3.fn45(var2),
                        var2 == 2 ? 1.0F : 0.0F,
                        fn35(var2),
                        0.12F,
                        var4.intVal5(),
                        -1.0F,
                        1.0F,
                        this.floatVal10
                     ),
                     ModuleHelper84.fn2(var2, this.flag3)
                  );
            }

            var2++;
         }

         if (var1 == 0) {
            break;
         }
      }
   }

   private void fn1(String var1, float var2, float var3, float var4, DoubleConsumer var5) {
      this.fn1(
         var1, (var2 - var3) / (var4 - var3), Float.toString(Math.round(var2 * 100.0F) / 100.0F), var3x -> var5.accept(var3 + var3x * (var4 - var3)), null
      );
   }

   private void fn355() {
      ClassicClickGuiScreen var9 = null;
      this.fn34("Theme");
      int var10000 = fn366();
      int var2 = 0;
      int var1 = var10000;

      while (true) {
         if (var2 < ModuleHelper84.arr1.length) {
            int var3 = var2;
            float var4 = this.floatVal23 + var2 % 2 * 113;
            float var5 = this.floatVal25 + 14.0F + var2 / 2 * 28;
            label81:
            if (var1 != 0) {
               var9 = this;
               if (var1 == 0) {
                  break;
               }

               if (!(this.floatVal11 <= 0.98F)) {
                  ModuleRecord10 var6 = this.field3.fn46(var2);
                  if (var1 == 0) {
                     break label81;
                  }

                  label100:
                  if (!(var5 - 12.0F < this.floatVal26)) {
                     float var15;
                     var10000 = (var15 = var5 + 12.0F - this.floatVal27) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
                     if (var1 != 0) {
                        if (var10000 > 0) {
                           break label100;
                        }

                        var10000 = ((ModuleHelper84.fn2(var2, this.flag3)) ? 1 : 0);
                     }

                     if (var1 != 0) {
                        var10000 = var10000 != 0 ? var6.intVal3() : var6.intVal4();
                     }

                     int var7;
                     float var10001;
                     float var10002;
                     int var10006;
                     label92: {
                        label91: {
                           var7 = var10000;
                           var10001 = var4 + 8.0F;
                           var10002 = var5 - 4.0F;
                           var10006 = var2;
                           byte var10007 = 6;
                           if (var1 != 0) {
                              if (var2 != 6) {
                                 break label91;
                              }

                              var10006 = this.field3.intVal2;
                              if (var1 == 0) {
                                 break label92;
                              }

                              var10007 = 6;
                           }

                           if (var10006 == var10007) {
                              var10006 = this.field3.intVal3;
                              break label92;
                           }
                        }

                        var10006 = var6.intVal2();
                     }

                     this.field2.fn1(var10001, var10002, 8.0F, 8.0F, 4.0F, var10006);
                     this.field2.fn1(var4 + 22.0F, var5, var6.str1(), 10.5F, var7, 82.0F, false);
                     ClassicClickGuiScreen var11 = this;
                     if (var1 != 0) {
                        if (this.field3.intVal2 == var2) {
                           this.field2.fn1(var4 + 22.0F, var5 + 8.0F, 26.0F, 1.5F, 0.75F, var7);
                        }

                        var11 = this;
                     }

                     var11.fn1(var4, var5 - 12.0F, 108.0F, 24.0F, (var2x, var3x, var4x) -> this.field3.fn47(var3), false);
                  }
               }

               var2++;
            }

            if (var1 != 0) {
               continue;
            }
         }

         this.floatVal25 += 112.0F;
         this.fn1("Accent", "accent", this.field3.intVal3, var1x -> {
            this.field3.intVal2 = 6;
            this.field3.intVal3 = var1x | 0xFF000000;
         });
         this.fn1("Tint", "tint", this.field3.intVal4, var1x -> {
            this.field3.intVal2 = 6;
            this.field3.intVal4 = var1x;
         });
         this.fn34("Glass");
         this.fn1("Transparency", 1.0F - this.field3.floatVal2, 0.32F, 0.965F, var1x -> this.field3.floatVal2 = 1.0F - (float)var1x);
         this.fn1("Blur", this.field3.floatVal3, 0.0F, 1.0F, var1x -> this.field3.floatVal3 = (float)var1x);
         this.fn1("Blur passes", this.field3.intVal6, 2.0F, 4.0F, var1x -> this.field3.intVal6 = (int)Math.round(var1x));
         this.fn1("Refraction", this.field3.floatVal4, 0.0F, 2.0F, var1x -> this.field3.floatVal4 = (float)var1x);
         this.fn1("Reflection", this.field3.floatVal5, 0.0F, 1.5F, var1x -> this.field3.floatVal5 = (float)var1x);
         this.fn1("Thickness", this.field3.floatVal6, 2.0F, 20.0F, var1x -> this.field3.floatVal6 = (float)var1x);
         this.fn1("Bevel", this.field3.floatVal13, 2.0F, 12.0F, var1x -> this.field3.floatVal13 = (float)var1x);
         this.fn1("Dispersion", this.field3.floatVal14, 0.0F, 0.06F, var1x -> this.field3.floatVal14 = (float)var1x);
         this.fn1("Shadow", this.field3.floatVal15, 0.0F, 0.5F, var1x -> this.field3.floatVal15 = (float)var1x);
         this.fn34("Layout");
         var9 = this;
         break;
      }

      var9.fn1("Corner radius", this.field3.floatVal7, 6.0F, 24.0F, var1x -> this.field3.floatVal7 = (float)var1x);
      ClickGUI var8 = SakuraBootstrap.fn626();
      this.fn1("hints", this.fn1("Module tips", " ", 3.0F), var8.field15.fn705(), var8.field15::fn706);
      this.fn1("Tip delay", var8.field19.fn718(), 1.5F, 2.0F, var1x -> var8.field19.fn1(var1x));
      this.fn1("follow", this.fn1("Follow dock style", " ", 3.0F), var8.field18.fn705(), var8.field18::fn706);
      ClassicClickGuiScreen var12 = this;
      ClassicClickGuiScreen var13 = this;
      String var14 = "HUD Font";
      String var10003 = var8.field7.fn724();
      if (var1 != 0) {
         this.fn1(this.fn1("HUD Font", var10003, 3.0F), () -> {
            var8.field7.fn66(1);
            var8.fn74();
         });
         this.fn1("GUI scale", this.field3.floatVal8, 0.65F, 1.65F, var1x -> this.field3.floatVal8 = (float)var1x);
         this.fn1("Font size", this.field3.floatVal12, 10.0F, 14.0F, var1x -> this.field3.floatVal12 = (float)var1x);
         this.fn1("Dock size", this.field3.floatVal9, 0.7F, 1.35F, var1x -> this.field3.floatVal9 = (float)var1x);
         var12 = this;
         var13 = this;
         var14 = "Dock position";
         switch (this.field3.intVal5) {
            case 0:
               var10003 = "Bottom";
               break;
            case 1:
               var10003 = "Left";
               break;
            default:
               var10003 = "Right";
         }
      }

      var12.fn1(var13.fn1(var14, var10003, 3.0F), () -> this.field3.intVal5 = (this.field3.intVal5 + 1) % 3);
      this.fn1("Dock offset", this.field3.floatVal10, 4.0F, 70.0F, var1x -> this.field3.floatVal10 = (float)var1x);
      this.fn34("Behavior");
      this.fn1("weather", this.fn1("Petals and snow", " ", 3.0F), this.field3.flag3, () -> {
         int var1x = fn366();
         boolean var10001x = this.field3.flag3;
         if (var1x != 0) {
            var10001x = !this.field3.flag3;
         }

         this.field3.flag3 = var10001x;
      });
      this.fn1("hoverClicks", this.fn1("Hover clicks", " ", 3.0F), this.field3.flag2, () -> {
         int var1x = fn366();
         boolean var10001x = this.field3.flag2;
         if (var1x != 0) {
            var10001x = !this.field3.flag2;
         }

         this.field3.flag2 = var10001x;
      });
      this.fn1("Animation", this.field3.floatVal11, 0.4F, 2.0F, var1x -> this.field3.floatVal11 = (float)var1x);
      this.fn1("descriptions", this.fn1("Descriptions", " ", 3.0F), this.field3.flag1, () -> {
         int var1x = fn366();
         boolean var10001x = this.field3.flag1;
         if (var1x != 0) {
            var10001x = !this.field3.flag1;
         }

         this.field3.flag1 = var10001x;
      });
      this.fn34("Config");
      this.fn1(this.fn1("Save", "Now", 3.0F), () -> {
         this.field3.fn452();
         SakuraBootstrap.fn629();
      });
      this.fn1(this.fn1("Load", "From disk", 3.0F), () -> {
         this.field3 = ModuleHelper84.fn451();
         new HudHelper2(SakuraBootstrap.fn624()).fn9();
      });
      this.fn1(this.fn1("Config manager", "Open", 3.0F), ProfileSyncManager::fn573);
      this.fn1(this.fn1("HUD editor", "Open", 3.0F), () -> this.field_22787.method_1507(new HudEditorScreen(this)));
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      ClassicClickGuiScreen var15 = null;
      int var3;
      float var4;
      float var5;
      int var16;
      label271: {
         label253: {
            this.field14 = null;
            var16 = fn365();
            var4 = (float)var1.comp_4798() / this.floatVal6;
            var3 = var16;
            var5 = (float)var1.comp_4799() / this.floatVal6;
            var16 = ((this.flag1) ? 1 : 0);
            if (var3 == 0) {
               if (this.flag1) {
                  return true;
               }

               this.field6 = null;
               this.field8 = null;
               var15 = this;
               if (var3 != 0) {
                  break label253;
               }

               this.field9 = null;
               float var23;
               var16 = (var23 = var4 - this.floatVal16) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
            }

            label246:
            if (var16 >= 0) {
               float var24;
               var16 = (var24 = var4 - (this.floatVal16 + this.floatVal18)) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1);
               if (var3 == 0) {
                  if (var16 > 0) {
                     break label246;
                  }

                  float var25;
                  var16 = (var25 = var5 - this.floatVal17) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
               }

               if (var3 == 0) {
                  if (var16 < 0) {
                     break label246;
                  }

                  float var26;
                  var16 = (var26 = var5 - (this.floatVal17 + this.floatVal19)) == 0.0F ? 0 : (var26 < 0.0F ? -1 : 1);
               }

               if (var3 != 0) {
                  break label271;
               }

               if (var16 <= 0) {
                  var16 = 0;
                  break label271;
               }
            }

            var15 = this;
         }

         ModuleHelper89 var12 = var15.fn7(var4, var5);
         ModuleHelper89 var18 = var12;
         if (var3 == 0) {
            label221:
            if (var12 != null) {
               var16 = var1.method_74245();
               if (var3 == 0) {
                  if (var16 != 0) {
                     break label221;
                  }

                  float var27;
                  var16 = (var27 = var5 - (var12.floatVal8 + 30.0F)) == 0.0F ? 0 : (var27 < 0.0F ? -1 : 1);
               }

               if (var3 == 0) {
                  if (var16 >= 0) {
                     break label221;
                  }

                  float var28;
                  var16 = (var28 = var4 - (var12.floatVal7 + 178.0F)) == 0.0F ? 0 : (var28 < 0.0F ? -1 : 1);
               }

               if (var3 != 0) {
                  return (var16 != 0);
               }

               if (var16 < 0) {
                  this.field13 = var12;
                  this.floatVal36 = var4 - var12.floatVal7;
                  this.floatVal37 = var5 - var12.floatVal8;
                  return true;
               }
            }

            var18 = var12;
         }

         if (var3 == 0) {
            if (var18 == null) {
               return true;
            }

            var18 = var12;
         }

         float var29;
         var16 = (var29 = var18.floatVal10 - 0.91F) == 0.0F ? 0 : (var29 < 0.0F ? -1 : 1);
         if (var3 == 0) {
            if (var16 >= 0) {
               var16 = var1.method_74245();
               if (var3 != 0) {
                  return (var16 != 0);
               }

               if (var16 == 0) {
                  int var13 = this.list2.size() - 1;

                  while (true) {
                     label189:
                     if (var13 >= 0) {
                        ModuleRecord9 var8 = this.list2.get(var13);
                        if (var3 == 0) {
                           float var30;
                           var16 = (var30 = var4 - var8.floatVal1()) == 0.0F ? 0 : (var30 < 0.0F ? -1 : 1);
                           if (var3 != 0) {
                              break;
                           }

                           label183:
                           if (var16 >= 0) {
                              float var31;
                              var16 = (var31 = var4 - (var8.floatVal1() + var8.floatVal3())) == 0.0F ? 0 : (var31 < 0.0F ? -1 : 1);
                              if (var3 == 0) {
                                 if (var16 >= 0) {
                                    break label183;
                                 }

                                 float var32;
                                 var16 = (var32 = var5 - var8.floatVal2()) == 0.0F ? 0 : (var32 < 0.0F ? -1 : 1);
                              }

                              if (var3 == 0) {
                                 if (var16 < 0) {
                                    break label183;
                                 }

                                 float var33;
                                 var16 = (var33 = var5 - (var8.floatVal2() + var8.floatVal4())) == 0.0F ? 0 : (var33 < 0.0F ? -1 : 1);
                              }

                              if (var3 == 0) {
                                 if (var16 >= 0) {
                                    break label183;
                                 }

                                 var8.field1().fn3(var4, var5, var2);
                                 var16 = ((var8.flag1()) ? 1 : 0);
                              }

                              if (var3 != 0) {
                                 break;
                              }

                              if (var16 == 0) {
                                 break label189;
                              }

                              ClassicClickGuiScreen var22 = this;
                              if (var3 == 0) {
                                 if (this.field8 != null) {
                                    break label189;
                                 }

                                 this.field5 = var8.field1();
                                 var22 = this;
                              }

                              var22.floatVal1 = this.floatVal6;
                              if (var3 == 0) {
                                 break label189;
                              }
                           }

                           var13--;
                        }

                        if (var3 == 0) {
                           continue;
                        }
                     }

                     var16 = 1;
                     break;
                  }

                  return (var16 != 0);
               }
            }

            var16 = 1;
         }

         return (var16 != 0);
      }

      int var6 = var16;
      double var7 = Double.MAX_VALUE;
      int var9 = 0;

      while (true) {
         if (var9 < 6) {
            double var10 = Math.hypot(var4 - this.arr4[var9], var5 - this.arr5[var9]);
            if (var3 == 0) {
               double var34;
               var16 = (var34 = var10 - var7) == 0.0 ? 0 : (var34 < 0.0 ? -1 : 1);
               if (var3 != 0) {
                  break;
               }

               if (var16 < 0) {
                  var7 = var10;
                  var6 = var9;
               }

               var9++;
            }

            if (var3 == 0) {
               continue;
            }
         }

         this.fn36(var6);
         var16 = 1;
         break;
      }

      return (var16 != 0);
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      int var6 = fn366();
      ClassicClickGuiScreen var10000 = this;
      if (var6 != 0) {
         if (this.field13 != null) {
            this.field13.flag2 = true;
            this.field13.floatVal5 = (float)var1.comp_4798() / this.floatVal6 - this.floatVal36;
            this.field13.floatVal6 = (float)var1.comp_4799() / this.floatVal6 - this.floatVal37;
            return true;
         }

         var10000 = this;
      }

      ModuleApi3 var7 = var10000.field5;
      if (var6 != 0) {
         if (var10000.field5 == null) {
            return true;
         }

         var7 = this.field5;
      }

      var7.fn3((float)var1.comp_4798() / this.floatVal1, (float)var1.comp_4799() / this.floatVal1, false);
      return true;
   }

   public boolean method_25406(class_11909 var1) {
      this.field13 = null;
      this.field5 = null;
      return true;
   }

   private ModuleHelper89 fn7(float var1, float var2) {
      int var10000 = fn365();
      ModuleHelper89[] var4 = this.arr6;
      int var3 = var10000;
      int var5 = var4.length;
      int var6 = 0;

      while (var6 < var5) {
         ModuleHelper89 var7 = var4[var6];
         if (var3 == 0) {
            label53:
            if (var7.flag3) {
               float var9;
               var10000 = (var9 = var1 - var7.floatVal7) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
               if (var3 == 0) {
                  if (var10000 < 0) {
                     break label53;
                  }

                  float var10;
                  var10000 = (var10 = var1 - (var7.floatVal7 + var7.floatVal4)) == 0.0F ? 0 : (var10 < 0.0F ? -1 : 1);
               }

               if (var3 == 0) {
                  if (var10000 > 0) {
                     break label53;
                  }

                  float var11;
                  var10000 = (var11 = var2 - var7.floatVal8) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
               }

               if (var3 == 0) {
                  if (var10000 < 0) {
                     break label53;
                  }

                  float var12;
                  var10000 = (var12 = var2 - (var7.floatVal8 + var7.floatVal9)) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
               }

               if (var10000 <= 0) {
                  return var7;
               }
            }

            var6++;
         }

         if (var3 != 0) {
            break;
         }
      }

      return null;
   }

   public boolean method_25401(double var1, double var3, double var5, double var7) {
      int var9;
      ClassicClickGuiScreen var11;
      label65: {
         int var10000 = fn366();
         ModuleHelper89 var10 = this.fn7((float)var1 / this.floatVal6, (float)var3 / this.floatVal6);
         var9 = var10000;
         if (var5 == 0.0 && var10 != null) {
            var11 = this;
            if (var9 == 0) {
               break label65;
            }

            if (!this.field_22787.method_74187()) {
               ModuleHelper89 var12 = var10;
               if (var9 != 0) {
                  if (var10.floatVal4 > 250.0F) {
                     double var14;
                     int var13 = (var14 = var1 / this.floatVal6 - var10.floatVal7 - 255.0) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
                     if (var9 != 0) {
                        var13 = var13 < 0 ? 1 : 0;
                     }

                     if ((var13 != 0) == var10.flag1) {
                        var10.floatVal2 = Math.clamp(var10.floatVal2 - (float)var7 * 36.0F, 0.0F, var10.floatVal3);
                        return true;
                     }
                  }

                  var10.floatVal12 = Math.clamp(var10.floatVal12 - (float)var7 * 36.0F, 0.0F, var10.floatVal14);
                  var12 = var10;
               }

               var12.floatVal13 = 1.0F;
               if (var9 != 0) {
                  return true;
               }
            }
         }

         var11 = this;
      }

      double var10002 = var5;
      if (var9 != 0) {
         var10002 = var5 != 0.0 ? var5 : var7;
      }

      var11.floatVal33 = Math.clamp(this.floatVal33 - (float)var10002 * 82.0F, 0.0F, this.floatVal34);
      return true;
   }

   public boolean method_25404(class_11908 var1) {
      int var10000 = fn366();
      int var3 = var1.comp_4795();
      int var2 = var10000;
      ClassicClickGuiScreen var10 = this;
      if (var2 != 0) {
         if (this.field6 != null) {
            var10000 = var3;
            if (var2 != 0) {
               if (var3 != 256) {
                  label173: {
                     label172: {
                        var10000 = var3;
                        short var18 = 261;
                        if (var2 != 0) {
                           if (var3 == 261) {
                              break label172;
                           }

                           var10000 = var3;
                           if (var2 == 0) {
                              break label173;
                           }

                           var18 = 259;
                        }

                        if (var10000 != var18) {
                           var10000 = var3;
                           break label173;
                        }
                     }

                     var10000 = -1;
                  }

                  int var8 = var10000;
                  Object var6 = this.field6;
                  boolean var19 = var6 instanceof Module;
                  if (var2 != 0) {
                     if (var19) {
                        Module var5 = (Module)var6;
                        var5.fn24(var8);
                     }

                     var6 = this.field6;
                     var19 = var6 instanceof EventHelper1;
                  }

                  if (var2 == 0) {
                     return var19;
                  }

                  if (var19) {
                     EventHelper1 var9 = (EventHelper1)var6;
                     var9.fn4(var8);
                  }
               }

               this.field6 = null;
               var10000 = 1;
            }

            return (var10000 != 0);
         }

         var10 = this;
      }

      if (var2 != 0) {
         if (var10.field9 != null) {
            var10000 = var3;
            short var17 = 256;
            if (var2 != 0) {
               if (var3 == 256) {
                  this.field9 = null;
                  if (var2 != 0) {
                     return true;
                  }
               }

               var10000 = var3;
               var17 = 259;
            }

            if (var2 != 0) {
               label200: {
                  if (var10000 == var17) {
                     var10000 = ((this.str1.isEmpty()) ? 1 : 0);
                     if (var2 == 0) {
                        break label200;
                     }

                     if (var10000 == 0) {
                        this.str1 = this.str1.substring(0, this.str1.offsetByCodePoints(this.str1.length(), -1));
                        if (var2 != 0) {
                           return true;
                        }
                     }
                  }

                  var10000 = var3;
               }

               var17 = 257;
            }

            label191: {
               if (var2 != 0) {
                  if (var10000 == var17) {
                     break label191;
                  }

                  var10000 = var3;
                  if (var2 == 0) {
                     return (var3 != 0);
                  }

                  var17 = 335;
               }

               if (var10000 != var17) {
                  return true;
               }
            }

            this.field9.fn4(this.str1);
            this.field9 = null;
            return true;
         }

         var10 = this;
      }

      if (var10.field8 != null) {
         var10000 = var3;
         short var16 = 256;
         if (var2 != 0) {
            if (var3 == 256) {
               this.field8 = null;
               if (var2 != 0) {
                  return true;
               }
            }

            var10000 = var3;
            var16 = 259;
         }

         if (var2 != 0) {
            label234: {
               if (var10000 == var16) {
                  var10000 = ((this.str1.isEmpty()) ? 1 : 0);
                  if (var2 == 0) {
                     break label234;
                  }

                  if (var10000 == 0) {
                     this.str1 = this.str1.substring(0, this.str1.length() - 1);
                     if (var2 != 0) {
                        return true;
                     }
                  }
               }

               var10000 = var3;
            }

            var16 = 257;
         }

         label225: {
            if (var2 != 0) {
               if (var10000 == var16) {
                  break label225;
               }

               var10000 = var3;
               if (var2 == 0) {
                  return (var3 != 0);
               }

               var16 = 335;
            }

            if (var10000 != var16) {
               return true;
            }
         }

         try {
            this.field8.fn1(this.field8.fn38(Double.parseDouble(this.str1)));
         } catch (NumberFormatException var7) {
         }

         this.field8 = null;
         return true;
      } else {
         label266: {
            int var4 = SakuraBootstrap.fn626().fn275();
            var10000 = var3;
            int var10001 = 256;
            if (var2 != 0) {
               if (var3 == 256) {
                  break label266;
               }

               var10000 = var3;
               var10001 = var4;
            }

            if (var2 != 0) {
               var10001 = var10001 < 0 ? 344 : var4;
            }

            if (var10000 != var10001) {
               return true;
            }
         }

         this.method_25419();
         return true;
      }
   }

   public boolean method_25400(class_11905 var1) {
      int var2;
      ClassicClickGuiScreen var10000;
      var2 = fn366();
      var10000 = this;
      label68:
      if (var2 != 0) {
         label66:
         if (this.field9 != null) {
            int var3 = ((var1.method_74227()) ? 1 : 0);
            if (var2 != 0) {
               if (var3 == 0) {
                  break label66;
               }

               var10000 = this;
               if (var2 == 0) {
                  break label68;
               }

               var3 = this.str1.length();
            }

            if (var3 < 256) {
               this.str1 = this.str1 + var1.method_74226();
            }
         }

         var10000 = this;
      }

      if (var2 != 0) {
         if (var10000.field8 == null) {
            return true;
         }

         var10000 = this;
      }

      int var4 = var10000.str1.length();
      if (var2 == 0) {
         return (var4 != 0);
      } else {
         if (var4 < 14) {
            boolean var5 = var1.method_74226().matches("[0-9.\\-]");
            if (var2 == 0) {
               return var5;
            }

            if (var5) {
               this.str1 = this.str1 + var1.method_74226();
            }
         }

         return true;
      }
   }

   static {
      long var0 = 4028385281853771320L;
      long var10002 = 4028385284185700152L ^ var0;
      byte var10001 = -1;
      longVal5 = var10002;

      try (InputStream var17 = ClassicClickGuiScreen.class.getResourceAsStream("/assets/sakura/hints.properties")) {
         if (var17 != null) {
            field15.load(new InputStreamReader(var17, StandardCharsets.UTF_8));
         }
      } catch (Exception var22) {
         SakuraBootstrap.field1.warn("Hints unavailable", var22);
      }
   }

   public static void fn41(int var0) {
      intVal8 = var0;
   }

   public static int fn365() {
      return intVal8;
   }

   public static int fn366() {
      int var0 = fn365();
      return var0 == 0 ? 93 : 0;
   }

   private static Throwable fn12(Throwable var0) {
      return var0;
   }
}
