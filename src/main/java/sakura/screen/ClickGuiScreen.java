package sakura.screen;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.class_1109;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3417;
import net.minecraft.class_437;
import sakura.config.ConfigHelper1;
import sakura.core.Category;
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
import sakura.math.SakuraBootstrap;
import sakura.module.ClickGUI;
import sakura.module.Module;
import sakura.module.ModuleApi2;
import sakura.module.ModuleApi4;
import sakura.module.ModuleApi5;
import sakura.module.ModuleHelper78;
import sakura.module.ModuleHelper80;
import sakura.module.ModuleRecord11;
import sakura.module.ModuleRecord13;
import sakura.module.Profiles;
import sakura.module.Rainbow;
import sakura.net.NetRecord1;
import sakura.net.SubCategory;
import sakura.net.ThemeManager;
import sakura.ui.ProfileSyncManager;
import sakura.ui.SakuraModalScreen;
import sakura.util.KeyNameHelper;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3;
import sakura.util.UtilHelper3_2;
import sakura.util.UtilHelper5;

public class ClickGuiScreen extends class_437 {
   private static float floatVal1 = 430.0F;
   private static final float floatVal2 = 270.0F;
   private static final float floatVal3 = 42.0F;
   private static final float floatVal4 = 20.0F;
   private static final float floatVal5 = 22.0F;
   private static final float floatVal6 = 1.0E9F;
   private static float floatVal7;
   private static float floatVal8;
   private static float floatVal9;
   private static float floatVal10;
   private static ScreenEnum1 field1;
   private static Category field2;
   private static Map<String, Module> map1;
   private static Set<EventHelper4> set1;
   private final EventHelper5 field3 = new EventHelper5("Configurations", () -> ProfileSyncManager.fn573());
   private final EventHelper5 field4 = new EventHelper5("Open HUD Editor", () -> this.field_22787.method_1507(new HudEditorScreen(this)));
   private String str1 = "";
   private boolean flag1;
   private final ModuleHelper80 field5 = new ModuleHelper80(this);
   private final ModuleHelper80 field6 = new ModuleHelper80(this);
   private final ModuleHelper80 field7 = new ModuleHelper80(this);
   private final UtilHelper5 field8 = new UtilHelper5(0.0F, 11.0F);
   private boolean flag2;
   private Module field9;
   private EventHelper1 field10;
   public ModuleHelper78 field11;
   private ModuleApi2 field12;
   private final List<ModuleRecord11> list1 = new ArrayList<>();
   private final Map<Object, UtilHelper5> map2 = new HashMap<>();
   private float floatVal11;
   private float floatVal12;
   private float floatVal13;
   private float floatVal14;
   private float floatVal15;
   private float floatVal16;
   private float floatVal17 = 1.0F;
   private float floatVal18;
   private float floatVal19;
   private String str2;
   private float floatVal20;
   private float floatVal21;
   private int intVal1;
   private Object field13;
   private double doubleVal1;
   private String str3;
   private double doubleVal2;
   private static int[] arr1;
   private static long[] arr2;
   private static Integer[] arr3;

   public static float[] fn367() {
      return new float[]{floatVal7, floatVal8};
   }

   public static void fn8(float var0, float var1) {
      floatVal7 = var0;
      floatVal8 = var1;
   }

   public static float[] fn368() {
      return new float[]{floatVal9, floatVal10};
   }

   public static void fn9(float var0, float var1) {
      float var3 = 0.0F;
      int var2 = ClassicClickGuiScreen.fn366();
      int var10000 = ((Float.isNaN(var0)) ? 1 : 0);
      if (var2 != 0) {
         if (var10000 != 0) {
            return;
         }

         var10000 = ((Float.isNaN(var1)) ? 1 : 0);
      }

      if (var2 != 0) {
         if (var10000 != 0) {
            return;
         }

         float var4;
         var10000 = (var4 = var0 - 0.0F) == 0.0F ? 0 : (var4 < 0.0F ? -1 : 1);
      }

      float var10001;
      label41: {
         if (var2 != 0) {
            if (var10000 <= 0) {
               return;
            }

            var3 = var1;
            var10001 = 0.0F;
            if (var2 == 0) {
               break label41;
            }

            float var5;
            var10000 = (var5 = var1 - 0.0F) == 0.0F ? 0 : (var5 < 0.0F ? -1 : 1);
         }

         if (var10000 <= 0) {
            return;
         }

         floatVal9 = Math.max(430.0F, var0);
         var3 = 298.0F;
         var10001 = var1;
      }

      floatVal10 = Math.max(var3, var10001);
   }

   public static void fn35(String var0) {
      int var1;
      int var8;
      var8 = ClassicClickGuiScreen.fn366();
      String var2 = var0.toLowerCase(Locale.ROOT);
      byte var3 = -1;
      var1 = var8;
      var8 = var2.hashCode();
      label71:
      if (var1 != 0) {
         switch (var8) {
            case 1796717668:
               var8 = ((var2.equals("appearance")) ? 1 : 0);
               if (var1 == 0) {
                  break label71;
               }

               if (var8 == 0) {
                  break;
               }

               var3 = 0;
               if (var1 != 0) {
                  break;
               }
            case 586052842:
               var8 = ((var2.equals("favourites")) ? 1 : 0);
               if (var1 == 0) {
                  break label71;
               }

               if (var8 == 0) {
                  break;
               }

               var3 = 1;
               if (var1 != 0) {
                  break;
               }
            case -1609594047:
               var8 = ((var2.equals("enabled")) ? 1 : 0);
               if (var1 == 0) {
                  break label71;
               }

               if (var8 != 0) {
                  var3 = 2;
               }
         }

         var8 = var3;
      }

      switch (var8) {
         case 0:
            field1 = ScreenEnum1.field4;
            if (var1 != 0) {
               break;
            }
         case 1:
            field1 = ScreenEnum1.field2;
            if (var1 != 0) {
               break;
            }
         case 2:
            field1 = ScreenEnum1.field3;
            if (var1 != 0) {
               break;
            }
         default:
            Category var9 = null;
            for (Category var7 : Category.values()) {
               label43: {
                  var9 = var7;
                  label42:
                  if (var1 != 0) {
                     if (!var7.str1.equalsIgnoreCase(var0)) {
                        var9 = var7;
                        if (var1 == 0) {
                           break label42;
                        }

                        if (!var7.name().equalsIgnoreCase(var0)) {
                           break label43;
                        }
                     }

                     field1 = ScreenEnum1.field1;
                     var9 = var7;
                  }

                  field2 = var9;
               }

               if (var1 == 0) {
                  break;
               }
            }
      }
   }

   public static void fn11(Module var0) {
      field1 = ScreenEnum1.field1;
      field2 = var0.fn144();
      map1.put("cat:" + field2.name(), var0);
   }

   public static void fn12(Module var0) {
      int var10000 = ClassicClickGuiScreen.fn366();
      Iterator var2 = var0.fn272().iterator();
      int var1 = var10000;

      while (var2.hasNext()) {
         label19: {
            EventHelper6 var3 = (EventHelper6)var2.next();
            EventHelper6 var5 = var3;
            if (var1 != 0) {
               if (!(var3 instanceof EventHelper4)) {
                  break label19;
               }

               var5 = var3;
            }

            EventHelper4 var4 = (EventHelper4)var5;
            set1.add(var4);
         }

         if (var1 == 0) {
            break;
         }
      }
   }

   public ClickGuiScreen() {
      super(class_2561.method_43470("Sakura"));
   }

   private ClickGUI fn369() {
      return SakuraBootstrap.fn626();
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25420(class_332 var1, int var2, int var3, float var4) {
      label16: {
         int var5 = ClassicClickGuiScreen.fn365();
         ClickGuiScreen var10000 = this;
         if (var5 == 0) {
            if (!this.fn369().field12.fn705()) {
               break label16;
            }

            var10000 = this;
         }

         var10000.method_25420(var1, var2, var3, var4);
         if (var5 == 0) {
            return;
         }
      }

      var1.method_25296(0, 0, this.field_22789, this.field_22790, 1342177280, 1879048192);
   }

   public void method_25419() {
      int var1 = ClassicClickGuiScreen.fn366();
      ClickGuiScreen var10000 = this;
      if (var1 != 0) {
         if (this.field11 != null) {
            this.field11 = this.field11.field1;
            if (var1 != 0) {
               return;
            }
         }

         var10000 = this;
      }

      var10000.flag2 = true;
   }

   public float fn1(UtilHelper5 var1, float var2) {
      int var3 = ClassicClickGuiScreen.fn366();
      if (var3 != 0) {
         if (this.fn369().field13.fn705()) {
            return var1.fn5(var2);
         }

         var1.fn6(var2);
      }

      return var2;
   }

   private float fn1(Object var1, float var2, float var3) {
      return this.fn1(this.map2.computeIfAbsent(var1, var2x -> new UtilHelper5(var2, var3)), var2);
   }

   private float fn42(float var1) {
      return var1 * this.fn369().field10.fn718();
   }

   private int fn370() {
      return SakuraBootstrap.fn625().fn648();
   }

   private int fn371() {
      return SakuraBootstrap.fn625().fn649();
   }

   private boolean fn2(float var1, float var2, float var3, float var4) {
      int var5 = ClassicClickGuiScreen.fn366();
      ClickGuiScreen var10000 = this;
      if (var5 != 0) {
         if (this.field11 != null) {
            return false;
         }

         var10000 = this;
      }

      boolean var6 = ConfigHelper1.fn1(var10000.floatVal11, this.floatVal12, var1, var2, var3, var4);
      return var5 == 0 ? var6 : var6;
   }

   private boolean fn3(float var1, float var2, float var3, float var4, float var5, float var6) {
      int var7 = ClassicClickGuiScreen.fn365();
      int var10000 = ((this.fn2(var1, var2, var3, var4)) ? 1 : 0);
      if (var7 == 0) {
         if (var10000 == 0) {
            return false;
         }

         float var8;
         var10000 = (var8 = this.floatVal12 - var5) == 0.0F ? 0 : (var8 < 0.0F ? -1 : 1);
      }

      if (var7 == 0) {
         if (var10000 < 0) {
            return false;
         }

         float var9;
         var10000 = (var9 = this.floatVal12 - var6) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
      }

      if (var7 != 0) {
         return (var10000 != 0);
      } else {
         return (var10000 < 0);
      }
   }

   private void fn372() {
      int var1 = ClassicClickGuiScreen.fn365();
      ClickGuiScreen var10000 = this;
      if (var1 == 0) {
         if (!this.fn369().field14.fn705()) {
            return;
         }

         var10000 = this;
      }

      class_310 var2 = var10000.field_22787;
      if (var1 == 0) {
         if (var10000.field_22787 == null) {
            return;
         }

         var2 = this.field_22787;
      }

      var2.method_1483().method_4873(class_1109.method_47978(class_3417.field_15015, 1.6F));
   }

   private void fn1(String var1, float var2, float var3) {
      this.str2 = var1;
      this.floatVal20 = var2;
      this.floatVal21 = var3;
   }

   private void fn36(String var1) {
      this.str3 = var1;
      this.doubleVal2 = UtilHelper1.fn19() + 1.6;
   }

   private boolean fn3(Object var1) {
      int var2 = ClassicClickGuiScreen.fn365();
      if (this.field13 == var1) {
         double var3;
         int var10000 = (var3 = UtilHelper1.fn19() - this.doubleVal1) == 0.0 ? 0 : (var3 < 0.0 ? -1 : 1);
         if (var2 != 0) {
            return (var10000 != 0);
         }

         if (var10000 < 0) {
            return true;
         }
      }

      return false;
   }

   private void fn1(Object var1, Runnable var2) {
      int var3 = ClassicClickGuiScreen.fn366();
      ClickGuiScreen var10000 = this;
      Object var10001 = var1;
      if (var3 != 0) {
         if (this.fn3(var1)) {
            this.field13 = null;
            var2.run();
            if (var3 != 0) {
               return;
            }
         }

         var10000 = this;
         var10001 = var1;
      }

      var10000.field13 = var10001;
      this.doubleVal1 = UtilHelper1.fn19() + 3.0;
   }

   private ModuleApi4 fn373() {
      return (var1, var2, var3) -> {
         this.flag1 = false;
         float var4 = var1 - floatVal7;
         float var5 = var2 - floatVal8;
         this.field12 = (var2x, var3x) -> {
            floatVal7 = var2x - var4;
            floatVal8 = var3x - var5;
         };
      };
   }

   private static List<String> fn1(String var0, float var1, float var2, int var3) {
      ArrayList var16 = null;
      int var10000 = ClassicClickGuiScreen.fn365();
      ArrayList var5 = new ArrayList();
      int var4 = var10000;
      String var12 = var0;
      if (var4 == 0) {
         if (var0 == null) {
            return var5;
         }

         var12 = var0;
      }

      if (!var12.isEmpty()) {
         StringBuilder var6 = new StringBuilder();
         String[] var7 = var0.split(" ");
         int var8 = 0;

         while (true) {
            label107:
            if (var8 < var7.length) {
               String var15;
               label105: {
                  StringBuilder var13 = var6;
                  if (var4 == 0) {
                     var10000 = ((var6.isEmpty()) ? 1 : 0);
                     if (var4 != 0) {
                        break;
                     }

                     if (var10000 != 0) {
                        var15 = var7[var8];
                        break label105;
                     }

                     var13 = var6;
                  }

                  var15 = var13 + " " + var7[var8];
               }

               label124: {
                  label96: {
                     String var9 = var15;
                     if (var4 == 0) {
                        if (!(ConfigHelper1.fn1(var9, var2, false) <= var1)) {
                           if (var4 != 0) {
                              break label96;
                           }

                           if (!var6.isEmpty()) {
                              var5.add(var6.toString());
                              var6.setLength(0);
                              var6.append(var7[var8]);
                              if (var4 != 0) {
                                 break label124;
                              }

                              if (var5.size() != var3) {
                                 break label96;
                              }

                              if (var4 == 0) {
                                 break label107;
                              }
                           }
                        }

                        var6.setLength(0);
                     }

                     var6.append(var9);
                  }

                  var8++;
               }

               if (var4 == 0) {
                  continue;
               }
            }

            var10000 = var5.size();
            break;
         }

         label76: {
            label75: {
               int var10001 = var3;
               if (var4 == 0) {
                  label72: {
                     if (var10000 < var3) {
                        var10000 = ((var6.isEmpty()) ? 1 : 0);
                        if (var4 != 0) {
                           break label72;
                        }

                        if (var10000 == 0) {
                           var5.add(var6.toString());
                           if (var4 == 0) {
                              break label75;
                           }
                        }
                     }

                     var10000 = var5.size();
                  }

                  if (var4 != 0) {
                     break label76;
                  }

                  var10001 = var3;
               }

               if (var10000 == var10001) {
                  var10000 = var8;
                  if (var4 != 0) {
                     break label76;
                  }

                  if (var8 < var7.length) {
                     int var10 = var5.size() - 1;
                     var5.set(var10, ConfigHelper1.fn1((String)var5.get(var10) + " " + var6 + " ...", var1, var2, false));
                  }
               }
            }

            var10000 = 0;
         }

         int var11 = var10000;

         while (true) {
            if (var11 < var5.size()) {
               var16 = var5;
               if (var4 != 0) {
                  break;
               }

               var5.set(var11, ConfigHelper1.fn1((String)var5.get(var11), var1, var2, false));
               var11++;
               if (var4 == 0) {
                  continue;
               }
            }

            var16 = var5;
            break;
         }

         return var16;
      } else {
         return var5;
      }
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      ClickGuiScreen var13 = null;
      ClickGuiScreen var14 = null;
      int var5;
      float var6;
      int var10000;
      var5 = ClassicClickGuiScreen.fn365();
      var6 = this.fn1(this.field8, this.flag2 ? 0.0F : 1.0F);
      var10000 = ((this.flag2) ? 1 : 0);
      label69:
      if (var5 == 0) {
         if (this.flag2) {
            float var16;
            var10000 = (var16 = var6 - 0.03F) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
            if (var5 != 0) {
               break label69;
            }

            if (var10000 < 0) {
               SakuraBootstrap.fn629();
               super.method_25419();
               if (var5 == 0) {
                  return;
               }
            }
         }

         this.fn369().fn74();
         var10000 = this.field_22789;
      }

      label75: {
         label58: {
            label76: {
               float var7 = fn10(var10000, this.field_22790);
               this.floatVal17 = var7 * (0.95F + 0.05F * UtilHelper5.fn7(var6));
               float var8 = this.field_22789 / 2.0F;
               float var9 = this.field_22790 / 2.0F;
               this.floatVal13 = var8 - var8 / var7;
               this.floatVal14 = var8 + (this.field_22789 - var8) / var7;
               this.floatVal15 = var9 - var9 / var7;
               this.floatVal16 = var9 + (this.field_22790 - var9) / var7;
               this.floatVal18 = Math.min(floatVal9, this.floatVal14 - this.floatVal13 - 12.0F);
               this.floatVal19 = Math.min(floatVal10, this.floatVal16 - this.floatVal15 - 12.0F);
               boolean var12 = Float.isNaN(floatVal7);
               if (var5 == 0) {
                  if (var12) {
                     floatVal7 = var8 - this.floatVal18 / 2.0F;
                     floatVal8 = var9 - this.floatVal19 / 2.0F;
                  }

                  floatVal7 = Math.max(this.floatVal13 - this.floatVal18 + 80.0F, Math.min(this.floatVal14 - 80.0F, floatVal7));
                  floatVal8 = Math.max(this.floatVal15 + 4.0F, Math.min(this.floatVal16 - 40.0F, floatVal8));
                  this.floatVal11 = (var2 - var8) / this.floatVal17 + var8;
                  this.floatVal12 = (var3 - var9) / this.floatVal17 + var9;
                  this.list1.clear();
                  this.str2 = null;
                  var1.method_51448().pushMatrix();
                  var1.method_51448().translate(var8, var9);
                  var1.method_51448().scale(this.floatVal17, this.floatVal17);
                  var1.method_51448().translate(-var8, -var9);
                  floatVal1 = UtilHelper5.fn7(var6);
                  this.fn2(var1);
                  this.fn3(var1);
                  var13 = this;
                  if (var5 != 0) {
                     break label76;
                  }

                  var12 = this instanceof SakuraModalScreen;
               }

               if (!var12) {
                  break label58;
               }

               var13 = this;
            }

            ((SakuraModalScreen)var13).fn1(var1, floatVal7, floatVal8, this.floatVal18, this.floatVal19, this.floatVal11, this.floatVal12, this.floatVal17);
            if (var5 == 0) {
               break label75;
            }
         }

         label47: {
            if (field1 == ScreenEnum1.field4) {
               var14 = this;
               if (var5 != 0) {
                  break label47;
               }

               if (this.str1.isEmpty()) {
                  this.fn4(var1);
                  if (var5 == 0) {
                     break label75;
                  }
               }
            }

            var14 = this;
         }

         List var10 = var14.fn377();
         Module var11 = this.fn2(var10);
         this.fn1(var1, var10, var11);
         this.fn1(var1, var11);
      }

      this.fn5(var1);
      this.fn6(var1);
      ClickGuiScreen var15 = this;
      if (var5 == 0) {
         if (this.field11 != null) {
            this.field11.list1.clear();
            this.field11.fn8(var1);
         }

         var15 = this;
      }

      var15.fn7(var1);
      floatVal1 = 1.0F;
      var1.method_51448().popMatrix();
   }

   public static float fn10(int var0, int var1) {
      float var2 = Math.min((var1 - 16.0F) / 298.0F, (var0 - 16.0F) / 430.0F);
      return Math.max(0.3F, Math.min(SakuraBootstrap.fn626().field8.fn718(), var2));
   }

   private int fn374() {
      return Math.round(255.0F * this.fn369().field11.fn718());
   }

   private void fn2(class_332 var1) {
      ConfigHelper1.fn2(var1, floatVal7, floatVal8 + 6.0F, this.floatVal18, this.floatVal19, this.fn42(12.0F), 26.0F, -1879048192);
      ConfigHelper1.fn1(var1, floatVal7, floatVal8, this.floatVal18, this.floatVal19, this.fn42(12.0F), UtilHelper3_2.fn3(-183430892, this.fn374()));
      ConfigHelper1.fn1(var1, floatVal7, floatVal8, this.floatVal18, this.floatVal19, this.fn42(12.0F), 1.0F, 385875967);
   }

   private void fn3(class_332 var1) {
      int var2;
      float var3;
      float var4;
      label128: {
         var3 = floatVal7;
         var4 = floatVal8;
         int var5 = UtilHelper3_2.fn3(fn8(1215, 2918294786556166307L), this.fn374());
         int var10000 = ClassicClickGuiScreen.fn366();
         ConfigHelper1.fn1(var1, var3, var4, 42.0F, this.floatVal19, this.fn42(12.0F), var5);
         var2 = var10000;
         ConfigHelper1.fn1(var1, var3 + 42.0F - this.fn42(12.0F), var4, this.fn42(12.0F), this.floatVal19, 0.0F, var5);
         ConfigHelper1.fn1(var1, var3 + 42.0F, var4 + 10.0F, 0.8F, this.floatVal19 - 20.0F, 0.0F, 318767103);
         this.list1.add(new ModuleRecord11(var3, var4, 42.0F, this.floatVal19, -1.0E9F, 1.0E9F, this.fn373()));
         int var6 = this.fn370();
         ConfigHelper1.fn2(var1, var3 + 9.0F, var4 + 11.0F, 24.0F, 24.0F, this.fn42(7.0F), 8.0F, UtilHelper3_2.fn3(var6, 80));
         ConfigHelper1.fn2(var1, var3 + 9.0F, var4 + 10.0F, 24.0F, 24.0F, this.fn42(7.0F), var6, this.fn371());
         ConfigHelper1.fn1(var1, SubCategory.field1, var3 + 14.0F, var4 + 15.0F, 14.0F, -1);
         ClickGuiScreen var18 = this;
         if (var2 != 0) {
            if (!this.fn2(var3 + 9.0F, var4 + 10.0F, 24.0F, 24.0F)) {
               break label128;
            }

            var18 = this;
         }

         var18.fn1("Sakura", var3 + 42.0F + 4.0F, var4 + 22.0F);
      }

      float var7 = var4 + 46.0F;
      boolean var19 = this.str1.isEmpty();
      if (var2 != 0) {
         var19 = !var19;
      }

      boolean var8 = var19;
      Category[] var9 = Category.values();
      int var10 = var9.length;
      int var11 = 0;

      label121:
      while (true) {
         if (var11 < var10) {
            Category var20 = var9[var11];

            Category var12;
            int var13;
            label116:
            while (true) {
               var12 = var20;
               var13 = 0;
               if (var2 == 0) {
                  break label121;
               }

               Iterator var14 = SakuraBootstrap.fn624().fn328().iterator();

               while (true) {
                  if (!var14.hasNext()) {
                     break label116;
                  }

                  label134: {
                     Module var15 = (Module)var14.next();
                     Module var21 = var15;
                     if (var2 != 0) {
                        var20 = var15.fn144();
                        if (var2 == 0) {
                           break;
                        }

                        if (var20 != var12) {
                           break label134;
                        }

                        var21 = var15;
                     }

                     var19 = var21.fn78();
                     if (var2 != 0) {
                        if (!var19) {
                           break label134;
                        }

                        var19 = var15.fn273();
                     }

                     if (var19) {
                        var13++;
                     }
                  }

                  if (var2 == 0) {
                     break label116;
                  }
               }
            }

            this.intVal1 = var13;
            var finalVar12 = var12;
            this.fn1(var1, var3, var7, var12.field9, var12.str1, !var8 && field1 == ScreenEnum1.field1 && field2 == var12, () -> {
               field1 = ScreenEnum1.field1;
               field2 = finalVar12;
               this.fn375();
            });
            var7 += 20.0F;
            var11++;
            if (var2 != 0) {
               continue;
            }
         }

         ConfigHelper1.fn1(var1, var3 + 13.0F, var7 + 2.0F, 16.0F, 0.8F, 0.0F, 385875967);
         var7 += 8.0F;
         break;
      }

      this.fn1(var1, var3, var7, SubCategory.field8, "Favourites", !var8 && field1 == ScreenEnum1.field2, () -> {
         field1 = ScreenEnum1.field2;
         this.fn375();
      });
      var7 += 20.0F;
      this.fn1(var1, var3, var7, SubCategory.field34, "Enabled", !var8 && field1 == ScreenEnum1.field3, () -> {
         field1 = ScreenEnum1.field3;
         this.fn375();
      });
      float var17 = var4 + this.floatVal19 - 58.0F;
      if (var17 >= var7 + 26.0F) {
         this.fn1(var1, var3, var17, SubCategory.field11, "Appearance", !var8 && field1 == ScreenEnum1.field4, () -> {
            field1 = ScreenEnum1.field4;
            this.fn375();
         });
         this.fn1(var1, var3, var17 + 25.0F, SubCategory.field15, "HUD Editor", false, () -> this.field_22787.method_1507(new HudEditorScreen(this)));
         if (var2 != 0) {
            return;
         }
      }

      this.fn1(var1, var3, var7 + 26.0F, SubCategory.field11, "Appearance", !var8 && field1 == ScreenEnum1.field4, () -> {
         field1 = ScreenEnum1.field4;
         this.fn375();
      });
   }

   private void fn375() {
      this.str1 = "";
      this.flag1 = false;
      this.field5.fn433();
      this.field6.fn433();
      this.field7.fn433();
   }

   private void fn1(class_332 var1, float var2, float var3, SubCategory var4, String var5, boolean var6, Runnable var7) {
      int var8;
      float var9;
      float var10;
      float var11;
      byte var12;
      float var21;
      String var10001;
      label91: {
         int var10000 = ClassicClickGuiScreen.fn366();
         var9 = var2 + 8.0F;
         var10 = 26.0F;
         var8 = var10000;
         var11 = 20.0F;
         var12 = (byte)((this.fn2(var9, var3, var10, var11)) ? 1 : 0);
         var10001 = "rail:" + var5;
         byte var10002 = (byte)((var6) ? 1 : 0);
         if (var8 != 0) {
            if (var6) {
               var21 = 1.0F;
               break label91;
            }

            var10002 = var12;
         }

         var21 = var10002 != 0 ? 0.45F : 0.0F;
      }

      float var13 = this.fn1((Object)var10001, var21, 14.0F);
      int var14 = this.fn370();
      float var29;
      int var19 = (var29 = var13 - 0.01F) == 0.0F ? 0 : (var29 < 0.0F ? -1 : 1);
      if (var8 != 0) {
         if (var19 > 0) {
            int var27;
            float var10005;
            label81: {
               var10005 = this.fn42(7.0F);
               var27 = ((var6) ? 1 : 0);
               if (var8 != 0) {
                  if (var6) {
                     var27 = UtilHelper3_2.fn3(var14, Math.round(44.0F * var13));
                     break label81;
                  }

                  var27 = -14013904;
               }

               var27 = UtilHelper3_2.fn2(var27, var13);
            }

            ConfigHelper1.fn1(var1, var9, var3, var10, var11, var10005, var27);
         }

         var19 = ((var6) ? 1 : 0);
      }

      if (var19 != 0) {
         ConfigHelper1.fn1(var1, var2 + 2.0F, var3 + 7.0F, 2.2F, var11 - 14.0F, 1.1F, var14);
      }

      int var25;
      float var10003;
      label72: {
         var21 = var9 + var10 / 2.0F - 5.0F;
         var10003 = var3 + var11 / 2.0F - 5.0F;
         var25 = ((var6) ? 1 : 0);
         if (var8 != 0) {
            if (var6) {
               var25 = var14;
               break label72;
            }

            var25 = var12;
         }

         if (var8 != 0) {
            var25 = var25 != 0 ? -1 : -9803150;
         }
      }

      ConfigHelper1.fn1(var1, var4, var21, var10003, 10.0F, var25);
      var19 = this.intVal1;
      if (var8 != 0) {
         if (this.intVal1 > 0) {
            String var15 = String.valueOf(this.intVal1);
            float var16 = Math.max(7.0F, ConfigHelper1.fn1(var15, 4.6F, true) + 4.0F);
            float var17 = var9 + var10 - var16 + 2.0F;
            float var18 = var3 + 1.0F;
            int var28 = ((var6) ? 1 : 0);
            if (var8 != 0) {
               var28 = var6 ? var14 : -14013904;
            }

            ConfigHelper1.fn1(var1, var17, var18, var16, 7.0F, 3.5F, var28);
            var21 = var17 + var16 / 2.0F;
            var10003 = var18 + 3.5F;
            var25 = ((var6) ? 1 : 0);
            if (var8 != 0) {
               var25 = var6 ? -15724524 : -5855570;
            }

            ConfigHelper1.fn3(var1, var15, var21, var10003, 4.6F, var25, true);
         }

         this.intVal1 = 0;
         var19 = var12;
      }

      if (var8 != 0) {
         if (var19 != 0) {
            this.fn1(var5, var2 + 42.0F + 4.0F, var3 + var11 / 2.0F);
         }

         this.list1.add(new ModuleRecord11(var9, var3, var10, var11, -1.0E9F, 1.0E9F, (var2x, var3x, var4x) -> {
            this.fn372();
            var7.run();
         }));
      }
   }

   private float fn376() {
      return Math.max(150.0F, Math.min(220.0F, (this.floatVal18 - 42.0F) * 0.4F));
   }

   private List<Module> fn377() {
      int var10000 = ClassicClickGuiScreen.fn365();
      ArrayList var2 = new ArrayList();
      String var3 = this.str1.toLowerCase(Locale.ROOT).trim();
      Iterator var4 = SakuraBootstrap.fn624().fn328().iterator();
      int var1 = var10000;

      while (true) {
         if (var4.hasNext()) {
            Module var5 = (Module)var4.next();
            var10000 = ((var3.isEmpty()) ? 1 : 0);
            if (var1 != 0) {
               break;
            }

            int var6;
            label82: {
               if (var1 == 0) {
                  if (var10000 == 0) {
                     var6 = ((fn1(var5, var3)) ? 1 : 0);
                     if (var1 == 0) {
                        break label82;
                     }
                  }

                  var10000 = field1.ordinal();
               }

               if (var1 == 0) {
                  switch (var10000) {
                     case 1:
                        var10000 = ((var5.fn276()) ? 1 : 0);
                        break;
                     case 2:
                        var10000 = ((var5.fn78()) ? 1 : 0);
                        label68:
                        if (var1 == 0) {
                           if (var10000 != 0) {
                              var10000 = ((var5.fn273()) ? 1 : 0);
                              if (var1 != 0) {
                                 break label68;
                              }

                              if (var10000 != 0) {
                                 var10000 = 1;
                                 break label68;
                              }
                           }

                           var10000 = 0;
                        }
                        break;
                     default:
                        var10000 = var5.fn144() == field2 ? 1 : 0;
                  }
               }

               var6 = var10000;
            }

            if (var1 == 0 && var6 != 0) {
               var2.add(var5);
            }

            if (var1 == 0) {
               continue;
            }
         }

         var10000 = ((this.fn369().field16.fn98("A to Z")) ? 1 : 0);
         break;
      }

      if (var1 == 0) {
         if (var10000 != 0) {
            var2.sort(Comparator.comparing(Module::fn269));
            if (var1 == 0) {
               return var2;
            }
         }

         var10000 = ((this.fn369().field16.fn98("Enabled First")) ? 1 : 0);
      }

      if (var10000 != 0) {
         var2.sort(Comparator.comparing((Module var0) -> {
            int var1x = ClassicClickGuiScreen.fn365();
            boolean var10000x = var0.fn273();
            if (var1x == 0) {
               if (var10000x) {
                  return false;
               }

               var10000x = var0.fn78();
            }

            if (var1x != 0) {
               return var10000x;
            } else {
               return var10000x ? true : false;
            }
         }));
      }

      return var2;
   }

   private static boolean fn1(Module var0, String var1) {
      int var2 = ClassicClickGuiScreen.fn365();
      boolean var10000 = var0.fn269().toLowerCase(Locale.ROOT).contains(var1);
      if (var2 == 0) {
         if (var10000) {
            return true;
         }

         var10000 = var0.fn270().toLowerCase(Locale.ROOT).contains(var1);
      }

      if (var2 == 0) {
         if (var10000) {
            return true;
         }

         var10000 = var0.fn144().str1.toLowerCase(Locale.ROOT).contains(var1);
      }

      if (var2 != 0) {
         return var10000;
      } else {
         return !var10000 ? fn1(var0.fn272(), var1) : true;
      }
   }

   private static boolean fn1(List<EventHelper6<?>> var0, String var1) {
      boolean var6 = false;
      EventHelper6 var7 = null;
      int var10000 = ClassicClickGuiScreen.fn365();
      Iterator var3 = var0.iterator();
      int var2 = var10000;

      while (true) {
         if (var3.hasNext()) {
            EventHelper6 var4 = (EventHelper6)var3.next();
            var6 = var4.fn723().toLowerCase(Locale.ROOT).contains(var1);
            if (var2 != 0) {
               break;
            }

            label50: {
               label51: {
                  if (var2 == 0) {
                     if (var6) {
                        return true;
                     }

                     var7 = var4;
                     if (var2 != 0) {
                        break label51;
                     }

                     var6 = var4 instanceof EventHelper4;
                  }

                  if (!var6) {
                     break label50;
                  }

                  var7 = var4;
               }

               EventHelper4 var5 = (EventHelper4)var7;
               boolean var8 = fn1(var5.fn709(), var1);
               if (var2 != 0) {
                  return var8;
               }

               if (var8) {
                  return true;
               }
            }

            if (var2 == 0) {
               continue;
            }
         }

         var6 = false;
         break;
      }

      return var6;
   }

   private String fn378() {
      int var1 = ClassicClickGuiScreen.fn366();
      String var10000 = this.str1;
      if (var1 != 0) {
         if (this.str1.isEmpty()) {
            ScreenEnum1 var2 = field1;
            if (var1 != 0) {
               if (field1 == ScreenEnum1.field1) {
                  return "cat:" + field2.name();
               }

               var2 = field1;
            }

            return var2.name();
         }

         var10000 = "search";
      }

      return var10000;
   }

   private Module fn2(List<Module> var1) {
      int var10000 = ClassicClickGuiScreen.fn365();
      Module var3 = map1.get(this.fn378());
      int var2 = var10000;
      if (var3 != null) {
         boolean var4 = var1.contains(var3);
         if (var2 != 0) {
            return var4 ? null : (Module)var1.get(0);
         }

         if (var4) {
            return var3;
         }
      }

      if (var2 != 0) {
         return (Module)var1;
      } else {
         return var1.isEmpty() ? null : (Module)var1.get(0);
      }
   }

   private void fn13(Module var1) {
      int var2 = ClassicClickGuiScreen.fn366();
      Object var10000 = map1.get(this.fn378());
      if (var2 != 0) {
         if (var10000 == var1) {
            return;
         }

         map1.put(this.fn378(), var1);
      }

      this.field6.fn433();
   }

   private void fn1(class_332 var1, List<Module> var2, Module var3) {
      UtilHelper5 var25 = null;
      float var20 = 0.0F;
      class_332 var26 = null;
      float var28 = 0.0F;
      int var4;
      float var5;
      float var6;
      float var7;
      String var8;
      label152: {
         int var10000 = ClassicClickGuiScreen.fn366();
         var5 = floatVal7 + 42.0F;
         var6 = floatVal8;
         var7 = this.fn376();
         var4 = var10000;
         ConfigHelper1.fn1(var1, var5 + var7, var6 + 10.0F, 0.8F, this.floatVal19 - 20.0F, 0.0F, 318767103);
         this.fn2(var1, var5 + 10.0F, var6 + 10.0F, var7 - 20.0F, 20.0F);
         var10000 = ((this.str1.isEmpty()) ? 1 : 0);
         if (var4 != 0) {
            if (var10000 == 0) {
               var8 = "Search";
               if (var4 != 0) {
                  break label152;
               }
            }

            var10000 = field1.ordinal();
         }

         switch (var10000) {
            case 1:
               var8 = "Favourites";
               if (var4 != 0) {
                  break;
               }
            case 2:
               var8 = "Enabled";
               if (var4 != 0) {
                  break;
               }
            default:
               var8 = field2.str1;
         }
      }

      int var9 = 0;
      int var10 = 0;
      Iterator var11 = var2.iterator();

      int var22;
      while (true) {
         if (var11.hasNext()) {
            Module var12 = (Module)var11.next();
            var22 = ((var12.fn78()) ? 1 : 0);
            if (var4 == 0) {
               break;
            }

            label135: {
               if (var4 != 0) {
                  if (var22 == 0) {
                     break label135;
                  }

                  var10++;
                  var22 = ((var12.fn273()) ? 1 : 0);
               }

               if (var22 != 0) {
                  var9++;
               }
            }

            if (var4 != 0) {
               continue;
            }
         }

         ConfigHelper1.fn2(var1, var8, var5 + 12.0F, var6 + 43.0F, 8.6F, -1, true);
         var22 = var10;
         break;
      }

      if (var4 != 0) {
         if (var22 > 0) {
            ConfigHelper1.fn4(var1, var9 + " / " + var10, var5 + var7 - 12.0F, var6 + 43.0F, 6.0F, -9803150, false);
         }

         this.list1.add(new ModuleRecord11(var5, var6 + 33.0F, var7, 20.0F, -1.0E9F, 1.0E9F, this.fn373()));
         var22 = ((this.fn369().field15.fn705()) ? 1 : 0);
      }

      int var18 = var22;
      float var19 = var6 + 54.0F;
      float var23 = var6 + this.floatVal19;
      int var10001 = var18;
      if (var4 != 0) {
         var10001 = var18 != 0 ? 20 : 8;
      }

      float var13 = var23 - var10001;
      this.field5.floatVal3 = var13 - var19;
      this.field5.floatVal2 = var2.size() * 22.0F;
      float var14 = this.field5.fn432();
      ConfigHelper1.fn3(var1, var5 + 4.0F, var19, var7 - 8.0F, var13 - var19);
      float var15 = var19 - var14;
      Iterator var16 = var2.iterator();

      while (true) {
         if (var16.hasNext()) {
            Module var17 = (Module)var16.next();
            float var29;
            var22 = (var29 = var15 + 22.0F - (var19 - 2.0F)) == 0.0F ? 0 : (var29 < 0.0F ? -1 : 1);
            if (var4 == 0) {
               break;
            }

            label157: {
               label119: {
                  if (var4 != 0) {
                     if (var22 <= 0) {
                        break label119;
                     }

                     float var30;
                     var22 = (var30 = var15 - (var13 + 2.0F)) == 0.0F ? 0 : (var30 < 0.0F ? -1 : 1);
                  }

                  if (var22 < 0) {
                     this.fn1(var1, var17, var5 + 6.0F, var15, var7 - 12.0F, 20.0F, var17 == var3, var19, var13);
                     if (var4 != 0) {
                        break label157;
                     }
                  }
               }

               label113: {
                  label112: {
                     var25 = var17.field3;
                     boolean var27 = var17.fn273();
                     if (var4 != 0) {
                        if (var27) {
                           break label112;
                        }

                        var27 = var17.fn78();
                     }

                     if (var27) {
                        var28 = 0.0F;
                        break label113;
                     }
                  }

                  var28 = 1.0F;
               }

               var25.fn5(var28);
            }

            var15 += 22.0F;
            if (var4 != 0) {
               continue;
            }
         }

         var22 = ((var2.isEmpty()) ? 1 : 0);
         break;
      }

      label158: {
         if (var4 != 0) {
            label86:
            if (var22 != 0) {
               label91: {
                  var20 = var19 + (var13 - var19) / 2.0F;
                  if (var4 != 0) {
                     if (this.str1.isEmpty()) {
                        break label91;
                     }

                     ConfigHelper1.fn3(var1, "No results found", var5 + var7 / 2.0F, var20, 7.0F, -9803150, false);
                  }

                  if (var4 != 0) {
                     break label86;
                  }
               }

               if (field1 == ScreenEnum1.field2) {
                  ConfigHelper1.fn3(var1, "No favorites yet", var5 + var7 / 2.0F, var20 - 5.0F, 7.0F, -9803150, false);
                  ConfigHelper1.fn3(var1, "Click ★ next to a module", var5 + var7 / 2.0F, var20 + 5.0F, 6.0F, -9803150, false);
                  if (var4 != 0) {
                     break label86;
                  }
               }

               ConfigHelper1.fn3(var1, "No modules enabled", var5 + var7 / 2.0F, var20, 7.0F, -9803150, false);
            }

            var26 = var1;
            if (var4 == 0) {
               break label158;
            }

            ConfigHelper1.fn9(var1);
            this.fn1(var1, this.field5, var5 + var7 - 4.0F, var19, var13 - var19);
            var22 = var18;
         }

         if (var22 == 0) {
            return;
         }

         var26 = var1;
      }

      ConfigHelper1.fn2(
         var26, "Right-click to toggle  ·  Middle-click to bind  ·  ↑↓ Enter", var5 + 12.0F, var6 + this.floatVal19 - 11.0F, 5.4F, -9803150, false
      );
   }

   private void fn2(class_332 var1, float var2, float var3, float var4, float var5) {
      ClickGuiScreen var15 = null;
      int var6;
      int var8;
      float var10005;
      int var10006;
      label107: {
         label110: {
            int var10000 = ClassicClickGuiScreen.fn366();
            byte var7 = (byte)((this.fn2(var2, var3, var4, var5)) ? 1 : 0);
            var6 = var10000;
            var8 = this.fn370();
            var10005 = this.fn42(6.0F);
            var10006 = var7;
            if (var6 != 0) {
               if (var7 != 0) {
                  break label110;
               }

               var10006 = ((this.flag1) ? 1 : 0);
            }

            if (var6 == 0) {
               break label107;
            }

            if (var10006 == 0) {
               var10006 = -14540249;
               break label107;
            }
         }

         var10006 = -14013904;
      }

      ConfigHelper1.fn1(var1, var2, var3, var4, var5, var10005, var10006);
      if (this.flag1) {
         ConfigHelper1.fn1(var1, var2, var3, var4, var5, this.fn42(6.0F), 1.0F, UtilHelper3_2.fn3(var8, 160));
      }

      float var10002 = var2 + 7.0F;
      float var10003 = var3 + var5 / 2.0F - 4.0F;
      int var19 = ((this.flag1) ? 1 : 0);
      if (var6 != 0) {
         var19 = this.flag1 ? var8 : -9803150;
      }

      ConfigHelper1.fn1(var1, SubCategory.field9, var10002, var10003, 8.0F, var19);
      int var10001 = ((this.str1.isEmpty()) ? 1 : 0);
      if (var6 != 0) {
         var10001 = var10001 != 0 ? 26 : 38;
      }

      int var17;
      label92: {
         label111: {
            float var9 = var4 - var10001;
            String var14 = this.str1;
            if (var6 != 0) {
               label88: {
                  if (this.str1.isEmpty()) {
                     var15 = this;
                     if (var6 == 0) {
                        break label88;
                     }

                     if (!this.flag1) {
                        ConfigHelper1.fn2(var1, "Search modules or settings...", var2 + 20.0F, var3 + var5 / 2.0F, 6.4F, -9803150, false);
                        if (var6 != 0) {
                           break label111;
                        }
                     }
                  }

                  var15 = this;
               }

               var14 = var15.str1;
            }

            String var10 = var14;

            while (ConfigHelper1.fn1(var10, 6.6F, false) > var9) {
               String var16 = var10;
               if (var6 != 0) {
                  var17 = var10.length();
                  if (var6 == 0) {
                     break label92;
                  }

                  if (var17 <= 1) {
                     break;
                  }

                  var16 = var10.substring(1);
               }

               var10 = var16;
               if (var6 == 0) {
                  break;
               }
            }

            float var11 = ConfigHelper1.fn2(var1, var10, var2 + 20.0F, var3 + var5 / 2.0F, 6.6F, -1, false);
            var17 = ((this.flag1) ? 1 : 0);
            if (var6 == 0) {
               break label92;
            }

            if (this.flag1) {
               double var21;
               var17 = (var21 = UtilHelper1.fn19() % 1.0 - 0.55) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
               if (var6 == 0) {
                  break label92;
               }

               if (var17 < 0) {
                  ConfigHelper1.fn1(var1, var2 + 21.0F + var11, var3 + 6.0F, 0.8F, var5 - 12.0F, 0.0F, -1);
               }
            }
         }

         this.list1.add(new ModuleRecord11(var2, var3, var4, var5, -1.0E9F, 1.0E9F, (var1x, var2x, var3x) -> {
            int var4x = ClassicClickGuiScreen.fn365();
            if (var4x == 0) {
               if (var3x == 1) {
                  this.str1 = "";
               }

               this.flag1 = true;
            }
         }));
         var17 = ((this.str1.isEmpty()) ? 1 : 0);
      }

      if (var17 == 0) {
         float var12 = var2 + var4 - 14.0F;
         byte var13 = (byte)((this.fn2(var12 - 2.0F, var3, 14.0F, var5)) ? 1 : 0);
         var10003 = var3 + var5 / 2.0F - 3.5F;
         int var20 = var13;
         if (var6 != 0) {
            var20 = var13 != 0 ? -1 : -9803150;
         }

         ConfigHelper1.fn1(var1, SubCategory.field14, var12, var10003, 7.0F, var20);
         this.list1.add(new ModuleRecord11(var12 - 3.0F, var3, 16.0F, var5, -1.0E9F, 1.0E9F, (var1x, var2x, var3x) -> {
            this.fn372();
            this.str1 = "";
            this.field5.fn433();
         }));
      }
   }

   private void fn1(class_332 var1, Module var2, float var3, float var4, float var5, float var6, boolean var7, float var8, float var9) {
      UtilHelper5 var24 = null;
      float var26 = 0.0F;
      String var30 = null;
      boolean var32 = false;
      float var35 = 0.0F;
      int var10;
      float var39;
      String var10001;
      label180: {
         int var10000 = ClassicClickGuiScreen.fn365();
         byte var11 = (byte)((this.fn3(var3, var4, var5, var6, var8, var9)) ? 1 : 0);
         var10 = var10000;
         var10001 = "row:" + var2.fn269();
         byte var10002 = (byte)((var7) ? 1 : 0);
         if (var10 == 0) {
            if (var7) {
               var39 = 1.0F;
               break label180;
            }

            var10002 = var11;
         }

         var39 = var10002 != 0 ? 0.5F : 0.0F;
      }

      float var12 = this.fn1((Object)var10001, var39, 16.0F);
      float var46;
      int var23 = (var46 = var12 - 0.01F) == 0.0F ? 0 : (var46 < 0.0F ? -1 : 1);
      if (var10 == 0) {
         if (var23 > 0) {
            float var10005 = this.fn42(6.0F);
            int var10006 = ((var7) ? 1 : 0);
            if (var10 == 0) {
               var10006 = var7 ? -14671835 : -14540249;
            }

            ConfigHelper1.fn1(var1, var3, var4, var5, var6, var10005, UtilHelper3_2.fn2(var10006, Math.min(1.0F, var12)));
         }

         var23 = this.fn370();
      }

      int var13 = var23;
      if (var7) {
         ConfigHelper1.fn1(var1, var3, var4 + 5.0F, 2.2F, var6 - 10.0F, 1.1F, var13);
      }

      label171: {
         label170: {
            var24 = var2.field3;
            boolean var34 = var2.fn273();
            if (var10 == 0) {
               if (var34) {
                  break label170;
               }

               var34 = var2.fn78();
            }

            if (var34) {
               var35 = 0.0F;
               break label171;
            }
         }

         var35 = 1.0F;
      }

      float var14;
      label183: {
         var14 = var24.fn5(var35);
         boolean var25 = this.fn369().field13.fn705();
         if (var10 == 0) {
            if (var25) {
               break label183;
            }

            var25 = var2.fn273();
         }

         label156: {
            label155: {
               if (var10 == 0) {
                  if (var25) {
                     break label155;
                  }

                  var25 = var2.fn78();
               }

               if (var25) {
                  var26 = 0.0F;
                  break label156;
               }
            }

            var26 = 1.0F;
         }

         var14 = var26;
      }

      float var15 = var4 + var6 / 2.0F;
      SubCategory var36 = var2.fn271();
      var39 = var3 + 8.0F;
      float var10003 = var15 - 4.5F;
      int var43 = ((var2.fn78()) ? 1 : 0);
      if (var10 == 0) {
         var43 = var43 != 0 ? UtilHelper3_2.fn1(-9803150, var13, var14) : -5855570;
      }

      float var16;
      label146: {
         ConfigHelper1.fn1(var1, var36, var39, var10003, 9.0F, var43);
         var16 = var3 + var5 - 6.0F;
         if (var10 == 0) {
            if (var2.fn78()) {
               float var17 = 16.0F;
               float var18 = 9.0F;
               this.fn1(var1, var16 - var17, var15 - var18 / 2.0F, var17, var18, var14);
               float var19 = var16 - var17;
               this.list1.add(new ModuleRecord11(var19 - 3.0F, var4, var17 + 6.0F, var6, var8, var9, (var2x, var3x, var4x) -> {
                  this.fn372();
                  var2.fn274();
               }));
               var16 -= var17 + 6.0F;
               if (var10 == 0) {
                  break label146;
               }
            }

            ConfigHelper1.fn1(var1, SubCategory.field40, var16 - 8.0F, var15 - 4.0F, 8.0F, -9803150);
         }

         var16 -= 13.0F;
      }

      label184: {
         ClickGuiScreen var27 = this;
         if (var10 == 0) {
            if (!this.str1.isEmpty()) {
               var30 = var2.fn144().str1;
               break label184;
            }

            var27 = this;
         }

         Module var28 = var27.field9;
         if (var10 == 0) {
            if (var27.field9 == var2) {
               var30 = "...";
               break label184;
            }

            var28 = var2;
         }

         var23 = var28.fn275();
         if (var10 == 0) {
            if (var23 < 0) {
               var30 = null;
               break label184;
            }

            var23 = var2.fn275();
         }

         var30 = KeyNameHelper.fn9(var23);
      }

      label185: {
         String var20 = var30;
         String var31 = var20;
         if (var10 == 0) {
            if (var20 == null) {
               break label185;
            }

            var31 = var20;
         }

         float var21 = ConfigHelper1.fn1(var31, 5.4F, false);
         ConfigHelper1.fn4(var1, var20, var16, var15, 5.4F, this.field9 == var2 ? var13 : -9803150, false);
         var16 -= var21 + 5.0F;
      }

      var32 = var7;
      label117:
      if (var10 == 0) {
         if (!var7) {
            var32 = var2.fn273();
            if (var10 != 0) {
               break label117;
            }

            if (!var32) {
               var32 = var2.fn78();
               if (var10 != 0) {
                  break label117;
               }

               if (var32) {
                  var32 = (0 != 0);
                  break label117;
               }
            }
         }

         var32 = (1 != 0);
      }

      label106: {
         byte var22 = (byte)((var32) ? 1 : 0);
         var10001 = ConfigHelper1.fn1(var2.fn269(), var16 - (var3 + 22.0F), 7.0F, (var7 ));
         var39 = var3 + 22.0F;
         var43 = var22;
         if (var10 == 0) {
            if (var22 != 0) {
               var43 = -1;
               break label106;
            }

            var43 = -5855570;
         }

         var43 = UtilHelper3_2.fn1(var43, -1, var12 * 0.6F);
      }

      ConfigHelper1.fn2(var1, var10001, var39, var15, 7.0F, var43, (var7 ));
      List var33 = this.list1;
      int var38 = this.list1.size();
      int var42 = ((var2.fn78()) ? 1 : 0);
      if (var10 == 0) {
         var42 = var42 != 0 ? 1 : 0;
      }

      var33.add(var38 - var42, new ModuleRecord11(var3, var4, var5, var6, var8, var9, (var2x, var3x, var4x) -> {
         int var5x = ClassicClickGuiScreen.fn365();
         int var10000x = var4x;
         byte var10001x = 1;
         if (var5x == 0) {
            if (var4x == 1) {
               label29: {
                  Module var6x = var2;
                  if (var5x == 0) {
                     if (!var2.fn78()) {
                        break label29;
                     }

                     this.fn372();
                     var6x = var2;
                  }

                  var6x.fn274();
                  if (var5x == 0) {
                     return;
                  }
               }

               this.fn13(var2);
               if (var5x == 0) {
                  return;
               }
            }

            var10000x = var4x;
            var10001x = 2;
         }

         if (var10000x == var10001x) {
            this.fn13(var2);
            this.field9 = var2;
            if (var5x == 0) {
               return;
            }
         }

         this.fn372();
         this.fn13(var2);
      }));
   }

   private void fn1(class_332 var1, float var2, float var3, float var4, float var5, float var6) {
      int var10000 = ClassicClickGuiScreen.fn366();
      ConfigHelper1.fn1(var1, var2, var3, var4, var5, var5 / 2.0F, -14013904);
      int var7 = var10000;
      float var10 = var6;
      float var10001 = 0.01F;
      if (var7 != 0) {
         if (var6 > 0.01F) {
            ConfigHelper1.fn48(var6);
            ConfigHelper1.fn1(var1, var2, var3, var4, var5, var5 / 2.0F, this.fn370(), this.fn371());
            ConfigHelper1.fn619();
         }

         var10 = var5 / 2.0F;
         var10001 = 2.0F;
      }

      float var8 = var10 - var10001;
      float var9 = var2 + var5 / 2.0F + (var4 - var5) * UtilHelper5.fn8(var6);
      ConfigHelper1.fn3(var1, var9, var3 + var5 / 2.0F, var8, UtilHelper3_2.fn1(-9803150, -1, var6));
   }

   private void fn1(class_332 var1, ModuleHelper80 var2, float var3, float var4, float var5) {
      int var10000 = ClassicClickGuiScreen.fn365();
      float var7 = var2.floatVal2 - var2.floatVal3;
      int var6 = var10000;
      float var10 = var7;
      float var10001 = 0.5F;
      if (var6 == 0) {
         if (var7 <= 0.5F) {
            return;
         }

         var10 = 18.0F;
         var10001 = var5 * var2.floatVal3 / var2.floatVal2;
      }

      float var8 = Math.max(var10, var10001);
      float var9 = var4 + (var5 - var8) * UtilHelper5.fn10(var2.field1.fn29() / var7);
      ConfigHelper1.fn1(var1, var3, var9, 2.2F, var8, 1.1F, 822083583);
   }

   private void fn1(class_332 var1, Module var2) {
      String var39 = null;
      float var35 = 0.0F;
      String var37 = null;
      String var43 = null;
      class_332 var46 = null;
      float var4 = floatVal7 + 42.0F + this.fn376();
      float var5 = floatVal8;
      int var10000 = ClassicClickGuiScreen.fn366();
      float var6 = this.floatVal18 - 42.0F - this.fn376();
      float var7 = 14.0F;
      int var3 = var10000;
      ClickGuiScreen var33 = this;
      if (var3 != 0) {
         this.list1.add(0, new ModuleRecord11(var4, var5, var6, 12.0F, -1.0E9F, 1.0E9F, this.fn373()));
         if (var2 == null) {
            ConfigHelper1.fn3(var1, "Select a module from the list", var4 + var6 / 2.0F, var5 + this.floatVal19 / 2.0F, 7.0F, -9803150, false);
            if (var3 != 0) {
               return;
            }
         }

         var33 = this;
      }

      int var8;
      label157: {
         var8 = var33.fn370();
         Module var34 = var2;
         if (var3 != 0) {
            if (!var2.fn78()) {
               var35 = 1.0F;
               break label157;
            }

            var34 = var2;
         }

         var35 = var34.field3.fn29();
      }

      float var9 = var35;
      float var10 = var4 + var7;
      float var11 = var5 + 12.0F;
      ConfigHelper1.fn1(var1, var10, var11, 26.0F, 26.0F, this.fn42(8.0F), UtilHelper3_2.fn1(-14540249, UtilHelper3_2.fn3(var8, 56), var9));
      ConfigHelper1.fn1(var1, var2.fn271(), var10 + 7.0F, var11 + 7.0F, 12.0F, UtilHelper3_2.fn1(-9803150, var8, var9));
      float var12 = var10 + 34.0F;
      float var13 = var4 + var6 - var7;
      int var36 = ((var2.fn78()) ? 1 : 0);
      if (var3 != 0) {
         if (var36 != 0) {
            float var14 = 26.0F;
            float var15 = 14.0F;
            this.fn1(var1, var13 - var14, var11 + 6.0F, var14, var15, var9);
            this.list1.add(new ModuleRecord11(var13 - var14 - 3.0F, var11 + 3.0F, var14 + 6.0F, var15 + 6.0F, -1.0E9F, 1.0E9F, (var2x, var3x, var4x) -> {
               this.fn372();
               var2.fn274();
            }));
            var13 -= var14 + 8.0F;
         }

         ConfigHelper1.fn1(var1, ConfigHelper1.fn1(var2.fn269(), var13 - var12, 10.0F, true), var12, var11 + 1.0F, 10.0F, -1, true);
         var36 = ((var2.fn78()) ? 1 : 0);
      }

      label150: {
         if (var3 != 0) {
            if (var36 == 0) {
               var37 = "Settings";
               break label150;
            }

            var36 = ((var2.fn273()) ? 1 : 0);
         }

         var37 = (var36 != 0 ? "Enabled" : "Disabled");
      }

      String var28;
      label144: {
         var28 = var37;
         Module var38 = var2;
         if (var3 != 0) {
            if (!var2.fn273()) {
               var39 = null;
               break label144;
            }

            var38 = var2;
         }

         var39 = var38.fn84();
      }

      String var29;
      float var10003;
      int var10005;
      label138: {
         label167: {
            var29 = var39;
            var10003 = var11 + 15.0F;
            var10005 = ((var2.fn273()) ? 1 : 0);
            if (var3 != 0) {
               if (var10005 != 0) {
                  break label167;
               }

               var10005 = ((var2.fn78()) ? 1 : 0);
            }

            if (var3 == 0) {
               break label138;
            }

            if (var10005 != 0) {
               var10005 = -9803150;
               break label138;
            }
         }

         var10005 = var8;
      }

      label127: {
         float var16 = ConfigHelper1.fn1(var1, var28, var12, var10003, 6.0F, var10005, false);
         String var40 = var29;
         if (var3 != 0) {
            if (var29 == null) {
               break label127;
            }

            var40 = var29;
         }

         if (!var40.isEmpty()) {
            ConfigHelper1.fn1(
               var1, ConfigHelper1.fn1("·  " + var29, var13 - var12 - var16 - 4.0F, 6.0F, false), var12 + var16 + 4.0F, var11 + 15.0F, 6.0F, -9803150, false
            );
         }
      }

      float var17 = var11 + 34.0F;

      for (String var19 : fn1(var2.fn270(), var6 - var7 * 2.0F, 6.2F, 2)) {
         ConfigHelper1.fn1(var1, var19, var10, var17, 6.2F, -5855570, false);
         var17 += 9.0F;
         if (var3 == 0) {
            return;
         }

         if (var3 == 0) {
            break;
         }
      }

      float var30;
      label169: {
         var30 = var17 + 3.0F;
         Module var41 = this.field9;
         if (var3 != 0) {
            if (this.field9 == var2) {
               var43 = "Press a key...";
               break label169;
            }

            var41 = var2;
         }

         var36 = var41.fn275();
         if (var3 != 0) {
            if (var36 < 0) {
               var43 = "Assign a keybind";
               break label169;
            }

            var36 = var2.fn275();
         }

         var43 = KeyNameHelper.fn9(var36);
      }

      String var20 = var43;
      float var31 = var10 + (this.fn1(var1, var10, var30, SubCategory.field10, var20, this.field9 == var2, (var2x, var3x, var4x) -> {
         int var5x = ClassicClickGuiScreen.fn366();
         ClickGuiScreen var10000x = this;
         if (var5x != 0) {
            this.fn372();
            if (var4x == 1) {
               var2.fn24(-1);
               this.field9 = null;
               if (var5x != 0) {
                  return;
               }
            }

            var10000x = this;
         }

         var10000x.field9 = this.field9 == var2 ? null : var2;
      }) + 4.0F);
      var31 += this.fn1(var1, var31, var30, SubCategory.field8, var2.fn276() ? "Favorite" : "Add to favorites", var2.fn276(), (var2x, var3x, var4x) -> {
         int var10000x = ClassicClickGuiScreen.fn365();
         this.fn372();
         int var5x = var10000x;
         boolean var10001x = var2.fn276();
         if (var5x == 0) {
            var10001x = !var10001x;
         }

         var2.fn7(var10001x);
      }) + 4.0F;
      boolean var21 = this.fn3(var2);
      this.fn1(var1, var31, var30, SubCategory.field33, var21 ? "Are you sure?" : "Reset", var21, (var2x, var3x, var4x) -> {
         this.fn372();
         this.fn1(var2, () -> {
            var2.fn126();
            this.fn36("Defaults restored: " + var2.fn269());
         });
      });
      float var22 = var30 + 22.0F;
      ConfigHelper1.fn1(var1, var10, var22 - 5.0F, var6 - var7 * 2.0F, 0.7F, 0.0F, 318767103);
      byte var23 = (byte)((this.fn369().field15.fn705()) ? 1 : 0);
      float var44 = var5 + this.floatVal19;
      int var10001 = var23;
      if (var3 != 0) {
         var10001 = var23 != 0 ? 20 : 8;
      }

      label170: {
         float var24 = var44 - var10001;
         float var25 = var6 - var7 * 2.0F;
         List var26 = var2.fn272();
         this.field6.floatVal3 = var24 - var22;
         this.field6.floatVal2 = this.fn1(var26, var25) + 6.0F;
         float var27 = this.field6.fn432();
         ConfigHelper1.fn3(var1, var4 + 2.0F, var22, var6 - 4.0F, var24 - var22);
         float var47;
         var36 = (var47 = this.fn1(var26, var25) - 0.0F) == 0.0F ? 0 : (var47 < 0.0F ? -1 : 1);
         if (var3 != 0) {
            if (var36 <= 0) {
               ConfigHelper1.fn3(var1, "This module has no settings", var4 + var6 / 2.0F, var22 + 24.0F, 6.6F, -9803150, false);
            }

            this.fn1(var1, var26, var10, var22 + 2.0F - var27, var25, var22, var24, this.list1);
            var46 = var1;
            if (var3 == 0) {
               break label170;
            }

            ConfigHelper1.fn9(var1);
            this.fn1(var1, this.field6, var4 + var6 - 5.0F, var22, var24 - var22);
            var36 = var23;
         }

         if (var36 == 0) {
            return;
         }

         var46 = var1;
      }

      ConfigHelper1.fn2(var46, "Right-click a setting to reset it", var10, var5 + this.floatVal19 - 11.0F, 5.4F, -9803150, false);
   }

   private float fn1(class_332 var1, float var2, float var3, SubCategory var4, String var5, boolean var6, ModuleApi4 var7) {
      boolean var15 = false;
      boolean var16 = false;
      int var8;
      float var9;
      float var10;
      byte var11;
      int var12;
      float var10005;
      int var10006;
      label56: {
         var9 = ConfigHelper1.fn1(var5, 6.0F, false) + 22.0F;
         int var10000 = ClassicClickGuiScreen.fn366();
         var10 = 15.0F;
         var8 = var10000;
         var11 = (byte)((this.fn2(var2, var3, var9, var10)) ? 1 : 0);
         var12 = this.fn370();
         var10005 = this.fn42(5.0F);
         var10006 = ((var6) ? 1 : 0);
         if (var8 != 0) {
            if (var6) {
               var10006 = UtilHelper3_2.fn3(var12, 48);
               break label56;
            }

            var10006 = var11;
         }

         if (var8 != 0) {
            var10006 = var10006 != 0 ? -14013904 : -14540249;
         }
      }

      float var10002;
      float var10003;
      label50: {
         ConfigHelper1.fn1(var1, var2, var3, var9, var10, var10005, var10006);
         var10002 = var2 + 6.0F;
         var10003 = var3 + var10 / 2.0F - 3.5F;
         boolean var15_b = var6;
         if (var8 != 0) {
            if (var6) {
               var15_b = (var12 != 0);
               break label50;
            }

            var15_b = (var11 != 0);
         }

         int var15_c = var15_b ? -1 : -5855570;
      }

      int var15_c = var6 ? (var12 != 0 ? -1 : -5855570) : (var11 != 0 ? -1 : -5855570);
      int var16_c = (var6 || var11 != 0) ? -1 : -5855570;
      ConfigHelper1.fn1(var1, var4, var10002, var10003, 7.0F, var15_c);
      var10002 = var2 + 16.0F;
      var10003 = var3 + var10 / 2.0F;
      ConfigHelper1.fn2(var1, var5, var10002, var10003, 6.0F, var16_c, false);
      this.list1.add(new ModuleRecord11(var2, var3, var9, var10, -1.0E9F, 1.0E9F, var7));
      return var9;
   }

   private float fn1(List<EventHelper6<?>> var1, float var2) {
      int var10000 = ClassicClickGuiScreen.fn365();
      float var4 = 0.0F;
      int var3 = var10000;

      for (EventHelper6 var6 : var1) {
         if (var6.fn725()) {
            var4 += this.fn2(var6, var2);
         }

         if (var3 != 0) {
            break;
         }
      }

      return var4;
   }

   private float fn2(EventHelper6<?> var1, float var2) {
      int var3 = ClassicClickGuiScreen.fn365();
      int var10000 = ((var1 instanceof NumberSetting) ? 1 : 0);
      if (var3 == 0) {
         if (var10000 != 0) {
            return 28.0F;
         }

         var10000 = ((var1 instanceof RangeSetting) ? 1 : 0);
      }

      if (var3 == 0) {
         if (var10000 != 0) {
            return 28.0F;
         }

         var10000 = ((var1 instanceof EventHelper3) ? 1 : 0);
      }

      if (var3 == 0) {
         if (var10000 != 0) {
            EventHelper3 var4 = (EventHelper3)var1;
            var10000 = ((fn3(var4.fn707())) ? 1 : 0);
            if (var3 == 0) {
               if (var10000 == 0) {
                  return 20.0F;
               }

               var10000 = 16 + fn2(var4.fn707(), var2) * 16 + 4;
            }

            return var10000;
         }

         var10000 = ((var1 instanceof StringListSetting) ? 1 : 0);
      }

      if (var3 == 0) {
         if (var10000 != 0) {
            StringListSetting var5 = (StringListSetting)var1;
            var10000 = ((fn3(var5.fn315())) ? 1 : 0);
            if (var3 == 0) {
               if (var10000 == 0) {
                  return 20.0F;
               }

               var10000 = 16 + fn2(var5.fn315(), var2) * 16 + 4;
            }

            return var10000;
         }

         var10000 = ((var1 instanceof EventHelper4) ? 1 : 0);
      }

      if (var3 == 0) {
         if (var10000 != 0) {
            EventHelper4 var6 = (EventHelper4)var1;
            return 22.0F + (set1.contains(var6) ? this.fn1(var6.fn709(), var2 - 10.0F) + 4.0F : 0.0F);
         }

         var10000 = ((var1 instanceof EventHelper5) ? 1 : 0);
      }

      return (var10000 != 0) ? 24.0F : 20.0F;
   }

   private static boolean fn3(List<String> var0) {
      int var1 = ClassicClickGuiScreen.fn366();
      int var10000 = var0.size();
      if (var1 != 0) {
         var10000 = var10000 <= 16 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   private static float fn37(String var0) {
      return ConfigHelper1.fn1(var0, 6.2F, false) + 12.0F;
   }

   private static int fn2(List<String> var0, float var1) {
      float var8 = 0.0F;
      int var10000 = ClassicClickGuiScreen.fn366();
      float var3 = 0.0F;
      int var2 = var10000;
      int var4 = 1;
      Iterator var5 = var0.iterator();

      while (true) {
         if (var5.hasNext()) {
            float var10001;
            String var6 = (String)var5.next();
            float var7 = fn37(var6);
            var8 = var3;
            var10001 = 0.0F;
            label26:
            if (var2 != 0) {
               float var10;
               var10000 = (var10 = var3 - 0.0F) == 0.0F ? 0 : (var10 < 0.0F ? -1 : 1);
               if (var2 == 0) {
                  break;
               }

               if (var10000 > 0) {
                  var8 = var3 + var7;
                  var10001 = var1;
                  if (var2 == 0) {
                     break label26;
                  }

                  if (var8 > var1) {
                     var4++;
                     var3 = 0.0F;
                  }
               }

               var8 = var3;
               var10001 = var7 + 3.0F;
            }

            var3 = var8 + var10001;
            if (var2 != 0) {
               continue;
            }
         }

         var10000 = var4;
         break;
      }

      return var10000;
   }

   private void fn1(class_332 var1, List<EventHelper6<?>> var2, float var3, float var4, float var5, float var6, float var7, List<ModuleRecord11> var8) {
      float var14 = 0.0F;
      int var10000 = ClassicClickGuiScreen.fn365();
      float var10 = var4;
      int var9 = var10000;

      for (EventHelper6 var12 : var2) {
         if (var12.fn725()) {
            float var10001;
            float var13 = this.fn2(var12, var5);
            var14 = var10 + var13;
            var10001 = var6 - 2.0F;
            label25:
            if (var9 == 0) {
               if (var14 >= var10001) {
                  var14 = var10;
                  var10001 = var7 + 2.0F;
                  if (var9 != 0) {
                     break label25;
                  }

                  if (var10 <= var10001) {
                     this.fn1(var1, var12, var3, var10, var5, var13, var6, var7, var8);
                  }
               }

               var14 = var10;
               var10001 = var13;
            }

            var10 = var14 + var10001;
         }

         if (var9 != 0) {
            break;
         }
      }
   }

   private void fn7(EventHelper6<?> var1) {
      this.fn372();
      var1.fn704();
      SakuraBootstrap.fn628();
   }

   private void fn1(class_332 var1, EventHelper6<?> var2, float var3, float var4, float var5, float var6, float var7, float var8, List<ModuleRecord11> var9) {
      boolean var72 = false;
      String var81 = null;
      ColorSetting var22 = null;
      var22 = null;
      var22 = null;
      var22 = null;
      var22 = null;
      String var74 = null;
      String var77 = null;
      EventHelper6<?> var78 = null;
      byte var80 = 0;
      byte var95 = 0;
      var22 = null;
      var22 = null;
      var22 = null;
      var22 = null;
      var22 = null;
      int var10;
      byte var70;
      label397: {
         var10 = ClassicClickGuiScreen.fn365();
         ClickGuiScreen var10000 = this;
         if (var10 == 0) {
            if (this.field11 == null) {
               var70 = (byte)((this.fn3(var3, var4, var5, var6, var7, var8)) ? 1 : 0);
               break label397;
            }

            var10000 = this;
         }

         var70 = (byte)((ConfigHelper1.fn1(var10000.floatVal11, this.floatVal12, var3, var4, var5, var6)) ? 1 : 0);
      }

      byte var11 = (byte)var70;
      var70 = var11;
      if (var10 == 0) {
         var70 = (byte)((byte)(var11 != 0 ? -1 : -5855570));
      }

      int var12;
      int var13;
      float var14;
      var12 = var70;
      var13 = this.fn370();
      var14 = 6.6F;
      var72 = var2 instanceof EventHelper4;
      label390:
      if (var10 == 0) {
         if (!var72) {
            var72 = var2 instanceof EventHelper5;
            if (var10 != 0) {
               break label390;
            }

            if (!var72) {
               var9.add(new ModuleRecord11(var3, var4, var5, var6, var7, var8, (var2x, var3x, var4x) -> {
                  if (var4x == 1) {
                     this.fn7(var2);
                  }
               }));
            }
         }

         var72 = var2 instanceof EventHelper2;
      }

      if (var10 == 0) {
         if (var72) {
            EventHelper2 var15 = (EventHelper2)var2;
            float var26 = this.fn1(var15, var15.fn705() ? 1.0F : 0.0F, 14.0F);
            ConfigHelper1.fn2(var1, var15.fn723(), var3, var4 + var6 / 2.0F, var14, var12, false);
            this.fn1(var1, var3 + var5 - 18.0F, var4 + var6 / 2.0F - 5.0F, 18.0F, 10.0F, var26);
            var9.add(new ModuleRecord11(var3, var4, var5, var6, var7, var8, (var2x, var3x, var4x) -> {
               int var5x = ClassicClickGuiScreen.fn366();
               if (var5x != 0) {
                  if (var4x == 1) {
                     this.fn7(var15);
                     if (var5x != 0) {
                        return;
                     }
                  }

                  this.fn372();
               }

               var15.fn706();
            }));
            if (var10 == 0) {
               return;
            }
         }

         var72 = var2 instanceof NumberSetting;
      }

      if (var10 == 0) {
         if (var72) {
            NumberSetting var16 = (NumberSetting)var2;
            ConfigHelper1.fn2(var1, var16.fn723(), var3, var4 + 8.0F, var14, var12, false);
            ConfigHelper1.fn4(var1, var16.fn717(), var3 + var5, var4 + 8.0F, var14, -1, false);
            float var36 = var4 + 17.5F;
            float var27 = 3.5F;
            float var28 = this.fn1(var16, (float)var16.fn720(), 18.0F);
            ConfigHelper1.fn1(var1, var3, var36, var5, var27, var27 / 2.0F, -14013904);
            ConfigHelper1.fn1(var1, var3, var36, Math.max(var27, var5 * var28), var27, var27 / 2.0F, var13, this.fn371());
            float var29 = var3 + var5 * var28;
            boolean var30 = this.fn3(var3 - 3.0F, var4 + 11.0F, var5 + 6.0F, 14.0F, var7, var8);
            float var10002 = var36;
            float var10003 = var27 / 2.0F;
            if (var10 == 0) {
               var10002 = var36 + var10003;
               var10003 = var30 ? 5.0F : 4.2F;
            }

            ConfigHelper1.fn3(var1, var29, var10002, var10003, UtilHelper3_2.fn3(var13, 80));
            ConfigHelper1.fn3(var1, var29, var36 + var27 / 2.0F, 2.9F, -1);
            var9.add(new ModuleRecord11(var3 - 3.0F, var4 + 11.0F, var5 + 6.0F, 14.0F, var7, var8, (var4x, var5x, var6x) -> {
               label16: {
                  int var7x = ClassicClickGuiScreen.fn365();
                  if (var7x == 0) {
                     if (var6x != 1) {
                        break label16;
                     }

                     this.fn7(var16);
                  }

                  if (var7x == 0) {
                     return;
                  }
               }

               ModuleApi2 var8x = (var3xx, var4xx) -> var16.fn37((var3xx - var3) / var5);
               var8x.fn14(var4x, var5x);
               this.field12 = var8x;
            }));
            if (var10 == 0) {
               return;
            }
         }

         var72 = var2 instanceof RangeSetting;
      }

      if (var10 == 0) {
         if (var72) {
            RangeSetting var17 = (RangeSetting)var2;
            ConfigHelper1.fn2(var1, var17.fn723(), var3, var4 + 8.0F, var14, var12, false);
            ConfigHelper1.fn4(var1, var17.fn717(), var3 + var5, var4 + 8.0F, var14, -1, false);
            float var37 = var4 + 17.5F;
            float var44 = 3.5F;
            double var51 = var17.fn713() - var17.fn712();
            float var60 = (float)((var17.fn714() - var17.fn712()) / var51);
            float var31 = (float)((var17.fn715() - var17.fn712()) / var51);
            ConfigHelper1.fn1(var1, var3, var37, var5, var44, var44 / 2.0F, -14013904);
            ConfigHelper1.fn1(var1, var3 + var5 * var60, var37, Math.max(var44, var5 * (var31 - var60)), var44, var44 / 2.0F, var13, this.fn371());
            float[] var32 = new float[]{var60, var31};
            int var33 = var32.length;
            int var34 = 0;

            while (true) {
               if (var34 < var33) {
                  float var35 = var32[var34];
                  ConfigHelper1.fn3(var1, var3 + var5 * var35, var37 + var44 / 2.0F, 4.2F, UtilHelper3_2.fn3(var13, 80));
                  ConfigHelper1.fn3(var1, var3 + var5 * var35, var37 + var44 / 2.0F, 2.9F, -1);
                  var34++;
                  if (var10 != 0) {
                     break;
                  }

                  if (var10 == 0) {
                     continue;
                  }
               }

               var9.add(
                  new ModuleRecord11(
                     var3 - 3.0F,
                     var4 + 11.0F,
                     var5 + 6.0F,
                     14.0F,
                     var7,
                     var8,
                     (var6x, var7x, var8x) -> {
                        int var9x;
                        label29: {
                           var9x = ClassicClickGuiScreen.fn366();
                           if (var9x != 0) {
                              if (var8x != 1) {
                                 break label29;
                              }

                              this.fn7(var17);
                           }

                           if (var9x != 0) {
                              return;
                           }
                        }

                        float var10x = (var6x - var3) / var5;
                        float var13x;
                        int var10000x = (var13x = Math.abs(var10x - var60) - Math.abs(var10x - var31)) == 0.0F ? 0 : (var13x < 0.0F ? -1 : 1);
                        if (var9x != 0) {
                           var10000x = var10000x < 0 ? 1 : 0;
                        }

                        int var11x = var10000x;
                        ModuleApi2 var12x = var11x != 0
                           ? (var3xx, var4xx) -> var17.fn34((var3xx - var3) / var5)
                           : (var3xx, var4xx) -> var17.fn35((var3xx - var3) / var5);
                        var12x.fn14(var6x, var7x);
                        this.field12 = var12x;
                     }
                  )
               );
               break;
            }

            if (var10 == 0) {
               return;
            }
         }

         var72 = var2 instanceof EventHelper3;
      }

      label351:
      if (var10 == 0) {
         if (var72) {
            EventHelper3 var18 = (EventHelper3)var2;
            var72 = fn3(var18.fn707());
            if (var10 != 0) {
               break label351;
            }

            if (var72) {
               ConfigHelper1.fn2(var1, var18.fn723(), var3, var4 + 8.0F, var14, var12, false);
               this.fn1(var1, var18.fn707(), var18::fn98, var1x -> var18.fn4(var1x), var3, var4 + 16.0F, var5, var7, var8, var9, var2);
               if (var10 == 0) {
                  return;
               }
            }
         }

         var72 = var2 instanceof EventHelper3;
      }

      if (var10 == 0) {
         if (var72) {
            EventHelper3 var19 = (EventHelper3)var2;
            ConfigHelper1.fn2(var1, var19.fn723(), var3, var4 + var6 / 2.0F, var14, var12, false);
            float var38 = this.fn1(var1, var19.fn724(), var3 + var5, var4 + var6 / 2.0F, (var11 != 0));
            float var45 = var3 + var5 - var38;
            var9.add(new ModuleRecord11(var45, var4 + 2.0F, var38, var6 - 4.0F, var7, var8, (var6x, var7x, var8x) -> {
               int var9x = ClassicClickGuiScreen.fn365();
               if (var9x == 0) {
                  if (var8x == 1) {
                     this.fn7(var19);
                     if (var9x == 0) {
                        return;
                     }
                  }

                  this.fn372();
               }

               this.fn1(var45, var4 + var6, var38, var19.fn707(), var19::fn98, var2xx -> {
                  int var10000x = ClassicClickGuiScreen.fn366();
                  var19.fn4(var2xx);
                  int var3xx = var10000x;
                  ModuleHelper78 var10001x = this.field11;
                  if (var3xx != 0) {
                     var10001x = this.field11 != null ? this.field11.field1 : null;
                  }

                  this.field11 = var10001x;
               });
            }));
            if (var10 == 0) {
               return;
            }
         }

         var72 = var2 instanceof StringListSetting;
      }

      label335:
      if (var10 == 0) {
         if (var72) {
            StringListSetting var20 = (StringListSetting)var2;
            var72 = fn3(var20.fn315());
            if (var10 != 0) {
               break label335;
            }

            if (var72) {
               ConfigHelper1.fn2(var1, var20.fn723(), var3, var4 + 8.0F, var14, var12, false);
               ConfigHelper1.fn4(var1, var20.fn702().size() + " / " + var20.fn315().size(), var3 + var5, var4 + 8.0F, 5.6F, -9803150, false);
               this.fn1(var1, var20.fn315(), var20::fn96, var20::fn97, var3, var4 + 16.0F, var5, var7, var8, var9, var2);
               if (var10 == 0) {
                  return;
               }
            }
         }

         var72 = var2 instanceof StringListSetting;
      }

      if (var10 == 0) {
         if (var72) {
            StringListSetting var21 = (StringListSetting)var2;
            ConfigHelper1.fn2(var1, var21.fn723(), var3, var4 + var6 / 2.0F, var14, var12, false);
            float var39 = this.fn1(var1, var21.fn703(), var3 + var5, var4 + var6 / 2.0F, (var11 != 0));
            float var46 = var3 + var5 - var39;
            var9.add(new ModuleRecord11(var46, var4 + 2.0F, var39, var6 - 4.0F, var7, var8, (var6x, var7x, var8x) -> {
               this.fn372();
               this.fn1(var46, var4 + var6, var39, var21.fn315(), var21::fn96, var21::fn97);
            }));
            if (var10 == 0) {
               return;
            }
         }

         var72 = var2 instanceof ColorSetting;
      }

      if (var10 == 0) {
         if (var72) {

            float var52;
            label315: {
               var22 = (ColorSetting)var2;
               ConfigHelper1.fn2(var1, var22.fn723(), var3, var4 + var6 / 2.0F, var14, var12, false);
               float var40 = 22.0F;
               float var47 = 11.0F;
               var52 = var3 + var5 - var40;
               float var56 = var4 + var6 / 2.0F - var47 / 2.0F;
               ConfigHelper1.fn1(var1, var52, var56, var40, var47, this.fn42(4.0F), var22.fn50(0.0F), var22.fn50(0.5F));
               ConfigHelper1.fn1(var1, var52, var56, var40, var47, this.fn42(4.0F), 0.8F, 822083583);
               boolean var73 = UtilHelper3.fn28();
               if (var10 == 0) {
                  if (var73) {
                     var74 = "Rainbow";
                     break label315;
                  }

                  var73 = var22.fn721();
               }

               var74 = var73 ? "Theme" : null;
            }

            String var61 = var74;
            if (var10 == 0) {
               if (var61 != null) {
                  ConfigHelper1.fn4(var1, var61, var52 - 5.0F, var4 + var6 / 2.0F, 5.6F, -9803150, false);
               }

               var finalVar22 = var22;
               var9.add(new ModuleRecord11(var3, var4, var5, var6, var7, var8, (var5x, var6x, var7x) -> {
                  int var8x = ClassicClickGuiScreen.fn365();
                  if (var8x == 0) {
                     if (var7x == 1) {
                        this.fn7(finalVar22);
                        if (var8x == 0) {
                           return;
                        }
                     }

                     this.fn372();
                  }

                  this.fn1(finalVar22, var3, var3 + var5, var4);
               }));
            }

            if (var10 == 0) {
               return;
            }
         }

         var72 = var2 instanceof EventHelper4;
      }

      if (var10 == 0) {
         if (var72) {
            EventHelper4 var23;
            byte var41;
            float var48;
            byte var53;
            float var83;
            float var89;
            int var101;
            float var10001;
            float var10005;
            label300: {
               var23 = (EventHelper4)var2;
               var41 = (byte)((set1.contains(var23)) ? 1 : 0);
               var48 = 18.0F;
               var53 = (byte)((this.fn3(var3, var4 + 1.0F, var5, var48, var7, var8)) ? 1 : 0);
               var10001 = var3 - 4.0F;
               var83 = var4 + 1.0F;
               var89 = var5 + 8.0F;
               var10005 = this.fn42(6.0F);
               var101 = var53;
               if (var10 == 0) {
                  if (var53 != 0) {
                     var101 = -14013904;
                     break label300;
                  }

                  var101 = -14540249;
               }

               var101 = UtilHelper3_2.fn2(var101, 0.7F);
            }

            label294: {
               label404: {
                  ConfigHelper1.fn1(var1, var10001, var83, var89, var48, var10005, var101);
                  var81 = var23.fn723();
                  var83 = var3 + 2.0F;
                  var89 = var4 + 1.0F + var48 / 2.0F;
                  var95 = var41;
                  if (var10 == 0) {
                     if (var41 != 0) {
                        break label404;
                     }

                     var95 = var53;
                  }

                  if (var10 != 0) {
                     break label294;
                  }

                  if (var95 == 0) {
                     var95 = (byte)((byte)(-5855570));
                     break label294;
                  }
               }

               var95 = -1;
            }

            ConfigHelper1.fn2(var1, var81, var83, var89, 6.8F, var95, true);
            int var57 = 0;

            for (EventHelper6 var66 : var23.fn709()) {
               if (var10 != 0) {
                  return;
               }

               if (var66.fn725()) {
                  var57++;
               }

               if (var10 != 0) {
                  break;
               }
            }

            float var63 = var3 + var5 - 2.0F;
            SubCategory var82 = var41 != 0 ? SubCategory.field37 : SubCategory.field36;
            var83 = var63 - 7.0F;
            var89 = var4 + 1.0F + var48 / 2.0F - 3.5F;
            int var96 = var41;
            if (var10 == 0) {
               var96 = var41 != 0 ? var13 : -9803150;
            }

            label274: {
               ConfigHelper1.fn1(var1, var82, var83, var89, 7.0F, var96);
               float var75 = ConfigHelper1.fn4(var1, String.valueOf(var57), var63 - 11.0F, var4 + 1.0F + var48 / 2.0F, 5.6F, -9803150, false);
               if (var10 == 0) {
                  var9.add(new ModuleRecord11(var3 - 4.0F, var4 + 1.0F, var5 + 8.0F, var48, var7, var8, (var2x, var3x, var4x) -> {
                     int var10000x = ClassicClickGuiScreen.fn365();
                     this.fn372();
                     int var5x = var10000x;
                     var10000x = var4x;
                     if (var5x == 0) {
                        if (var4x == 1) {
                           var23.fn704();
                           SakuraBootstrap.fn628();
                           if (var5x == 0) {
                              return;
                           }
                        }

                        var10000x = ((set1.remove(var23)) ? 1 : 0);
                     }

                     if (var5x == 0 && var10000x == 0) {
                        set1.add(var23);
                     }
                  }));
                  if (var41 == 0) {
                     break label274;
                  }

                  var75 = var4 + 20.0F + 2.0F;
               }

               float var67 = var75;
               float var69 = this.fn1(var23.fn709(), var5 - 10.0F);
               ConfigHelper1.fn1(var1, var3 + 2.0F, var67, 1.0F, var69, 0.5F, UtilHelper3_2.fn3(var13, 80));
               this.fn1(var1, var23.fn709(), var3 + 10.0F, var67, var5 - 10.0F, var7, var8, var9);
            }

            if (var10 == 0) {
               return;
            }
         }

         var72 = var2 instanceof EventHelper1;
      }

      label406: {
         if (var10 == 0) {
            if (var72) {
               EventHelper1 var24;
               int var42;
               label409: {
                  var24 = (EventHelper1)var2;
                  ConfigHelper1.fn2(var1, var24.fn723(), var3, var4 + var6 / 2.0F, var14, var12, false);
                  var42 = this.field10 == var24 ? 1 : 0;
                  var70 = (byte)((byte)(var42));
                  if (var10 == 0) {
                     if (var42 != 0) {
                        var77 = "Press a key...";
                        break label409;
                     }

                     var70 = (byte)((byte)(var24.fn701()));
                  }

                  if (var10 == 0) {
                     if (var70 < 0) {
                        var77 = "None";
                        break label409;
                     }

                     var70 = (byte)((byte)(var24.fn701()));
                  }

                  var77 = KeyNameHelper.fn9(var70);
               }

               String var49;
               float var54;
               float var58;
               float var64;
               float var97;
               int var102;
               label246: {
                  var49 = var77;
                  var54 = ConfigHelper1.fn1(var49, 6.2F, false) + 20.0F;
                  var58 = var3 + var5 - var54;
                  var64 = var4 + var6 / 2.0F - 6.5F;
                  var97 = this.fn42(4.5F);
                  var102 = var42;
                  if (var10 == 0) {
                     if (var42 != 0) {
                        var102 = UtilHelper3_2.fn3(var13, 64);
                        break label246;
                     }

                     var102 = var11;
                  }

                  if (var10 == 0) {
                     var102 = var102 != 0 ? -14013904 : -14540249;
                  }
               }

               ConfigHelper1.fn1(var1, var58, var64, var54, 13.0F, var97, var102);
               float var86 = var58 + 5.0F;
               float var92 = var64 + 3.0F;
               int var98 = var42;
               if (var10 == 0) {
                  var98 = var42 != 0 ? var13 : -9803150;
               }

               ConfigHelper1.fn1(var1, SubCategory.field10, var86, var92, 7.0F, var98);
               var86 = var58 + 15.0F;
               var92 = var64 + 6.5F;
               int var99 = var42;
               if (var10 == 0) {
                  var99 = var42 != 0 ? var13 : -1;
               }

               ConfigHelper1.fn2(var1, var49, var86, var92, 6.2F, var99, false);
               var9.add(new ModuleRecord11(var3, var4, var5, var6, var7, var8, (var2x, var3x, var4x) -> {
                  int var5x = ClassicClickGuiScreen.fn366();
                  ClickGuiScreen var10000x = this;
                  if (var5x != 0) {
                     this.fn372();
                     if (var4x == 1) {
                        var24.fn4(-1);
                        this.field10 = null;
                        if (var5x != 0) {
                           return;
                        }
                     }

                     var10000x = this;
                  }

                  var10000x.field10 = this.field10 == var24 ? null : var24;
               }));
               if (var10 == 0) {
                  return;
               }
            }

            var78 = var2;
            if (var10 != 0) {
               break label406;
            }

            var72 = var2 instanceof EventHelper5;
         }

         if (!var72) {
            return;
         }

         var78 = var2;
      }

      EventHelper5 var25;
      byte var43;
      float var50;
      float var55;
      byte var59;
      label227: {
         var25 = (EventHelper5)var78;
         var43 = (byte)((this.fn3(var25)) ? 1 : 0);
         var50 = var4 + 3.0F;
         var55 = 18.0F;
         var59 = (byte)((this.fn3(var3, var50, var5, var55, var7, var8)) ? 1 : 0);
         var70 = var43;
         if (var10 == 0) {
            if (var43 != 0) {
               var70 = (byte)((byte)(1358912090));
               break label227;
            }

            var70 = var59;
         }

         if (var10 == 0) {
            var70 = (byte)((byte)(var70 != 0 ? -14013904 : -14540249));
         }
      }

      int var65 = var70;
      ConfigHelper1.fn1(var1, var3, var50, var5, var55, this.fn42(6.0F), var65);
      var80 = var59;
      label220:
      if (var10 == 0) {
         if (var59 != 0) {
            var80 = var43;
            if (var10 != 0) {
               break label220;
            }

            if (var43 == 0) {
               ConfigHelper1.fn1(var1, var3, var50, var5, var55, this.fn42(6.0F), 0.8F, UtilHelper3_2.fn3(var13, 112));
            }
         }

         var80 = var43;
      }

      String var68 = var80 != 0 ? "Click again to confirm" : var25.fn723();
      float var88 = var3 + var5 / 2.0F;
      float var94 = var50 + var55 / 2.0F;
      int var100 = var43;
      if (var10 == 0) {
         var100 = var43 != 0 ? -20304 : -1;
      }

      int var103 = var43;
      if (var10 == 0) {
         var103 = var43 == 0 ? 1 : 0;
      }

      ConfigHelper1.fn3(var1, var68, var88, var94, 6.6F, var100, (var103 != 0));
      var9.add(new ModuleRecord11(var3, var50, var5, var55, var7, var8, (var2x, var3x, var4x) -> {
         int var10000x = ClassicClickGuiScreen.fn365();
         this.fn372();
         int var5x = var10000x;
         EventHelper5 var6x = var25;
         if (var5x == 0) {
            if (var25.fn710()) {
               this.fn1(var25, var25::fn711);
               if (var5x == 0) {
                  return;
               }
            }

            var25.fn711();
            var6x = var25;
         }

         EventHelper5 var10001x = this.field3;
         if (var5x == 0) {
            if (var6x == this.field3) {
               return;
            }

            var6x = var25;
            var10001x = this.field4;
         }

         if (var6x != var10001x) {
            this.fn36(var25.fn723() + " ✓");
         }
      }));
   }

   private void fn1(
      class_332 var1,
      List<String> var2,
      Predicate<String> var3,
      Consumer<String> var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      List<ModuleRecord11> var10,
      EventHelper6<?> var11
   ) {
      int var13 = this.fn370();
      int var10000 = ClassicClickGuiScreen.fn366();
      float var14 = var5;
      float var15 = var6;
      Iterator var16 = var2.iterator();
      int var12 = var10000;

      while (var16.hasNext()) {
         String var17;
         float var18;
         var17 = (String)var16.next();
         var18 = fn37(var17);
         float var23;
         var10000 = (var23 = var14 - var5) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
         label61:
         if (var12 != 0) {
            if (var10000 > 0) {
               float var24;
               var10000 = (var24 = var14 + var18 - (var5 + var7)) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1);
               if (var12 == 0) {
                  break label61;
               }

               if (var10000 > 0) {
                  var14 = var5;
                  var15 += 16.0F;
               }
            }

            var10000 = ((var3.test(var17)) ? 1 : 0);
         }

         int var19;
         byte var20;
         float var10005;
         int var10006;
         label54: {
            var19 = var10000;
            var20 = (byte)((this.fn3(var14, var15, var18, 13.0F, var8, var9)) ? 1 : 0);
            var10005 = this.fn42(4.5F);
            var10006 = var19;
            if (var12 != 0) {
               if (var19 != 0) {
                  var10006 = UtilHelper3_2.fn3(var13, 52);
                  break label54;
               }

               var10006 = var20;
            }

            if (var12 != 0) {
               var10006 = var10006 != 0 ? -14013904 : -14540249;
            }
         }

         ConfigHelper1.fn1(var1, var14, var15, var18, 13.0F, var10005, var10006);
         if (var19 != 0) {
            ConfigHelper1.fn1(var1, var14, var15, var18, 13.0F, this.fn42(4.5F), 0.8F, UtilHelper3_2.fn3(var13, 128));
         }

         float var10002;
         float var10003;
         int var22 = 0;
         label47: {
            var10002 = var14 + var18 / 2.0F;
            var10003 = var15 + 6.5F;
            var22 = var19;
            if (var12 != 0) {
               if (var19 != 0) {
                  var22 = -1;
                  break label47;
               }

               var22 = var20;
            }

            if (var12 != 0) {
               var22 = var22 != 0 ? -1 : -5855570;
            }
         }

         ConfigHelper1.fn3(var1, var17, var10002, var10003, 6.2F, var22, false);
         var10.add(new ModuleRecord11(var14, var15, var18, 13.0F, var8, var9, (var4x, var5x, var6x) -> {
            int var7x = ClassicClickGuiScreen.fn366();
            if (var7x != 0) {
               if (var6x == 1) {
                  this.fn7(var11);
                  if (var7x != 0) {
                     return;
                  }
               }

               this.fn372();
            }

            var4.accept(var17);
         }));
         var14 += var18 + 3.0F;
         if (var12 == 0) {
            break;
         }
      }
   }

   private float fn1(class_332 var1, String var2, float var3, float var4, boolean var5) {
      var2 = ConfigHelper1.fn1(var2, 110.0F, 6.2F, false);
      int var10000 = ClassicClickGuiScreen.fn365();
      float var7 = ConfigHelper1.fn1(var2, 6.2F, false);
      float var8 = var7 + 20.0F;
      float var9 = var3 - var8;
      int var6 = var10000;
      float var10002 = var4 - 6.5F;
      float var10005 = this.fn42(4.5F);
      int var10006 = ((var5) ? 1 : 0);
      if (var6 == 0) {
         var10006 = var5 ? -14013904 : -14540249;
      }

      ConfigHelper1.fn1(var1, var9, var10002, var8, 13.0F, var10005, var10006);
      ConfigHelper1.fn2(var1, var2, var9 + 6.0F, var4, 6.2F, -1, false);
      ConfigHelper1.fn1(var1, SubCategory.field12, var3 - 10.0F, var4 - 3.0F, 6.0F, -9803150);
      return var8;
   }

   private void fn4(class_332 var1) {
      int var16x = 0;
      java.util.List var29 = null;
      List var18 = null;
      var18 = null;
      var18 = null;
      float var3 = floatVal7 + 42.0F + 14.0F;
      float var4 = floatVal8 + 12.0F;
      float var5 = this.floatVal18 - 42.0F - 28.0F;
      ConfigHelper1.fn1(var1, "Appearance", var3, var4, 10.5F, -1, true);
      ConfigHelper1.fn1(var1, "Theme, rainbow colors, menu appearance and profiles", var3, var4 + 14.0F, 6.0F, -9803150, false);
      this.list1.add(0, new ModuleRecord11(floatVal7 + 42.0F, floatVal8, this.floatVal18 - 42.0F, 34.0F, -1.0E9F, 1.0E9F, this.fn373()));
      int var10000 = ClassicClickGuiScreen.fn366();
      float var6 = var4 + 28.0F;
      int var2 = var10000;
      float var7 = floatVal8 + this.floatVal19 - 8.0F;
      float var8 = 10.0F;
      float var31;
      var10000 = (var31 = var5 - 330.0F) == 0.0F ? 0 : (var31 < 0.0F ? -1 : 1);
      if (var2 != 0) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      int var9 = var10000;
      float var10 = var9 != 0 ? (var5 - var8) / 2.0F : var5;
      ClickGUI var11 = this.fn369();
      final Rainbow var12 = SakuraBootstrap.fn624().fn1(Rainbow.class);
      Profiles var13 = SakuraBootstrap.fn624().fn1(Profiles.class);
      final ArrayList var14 = new ArrayList<>(List.of(var11.field5, var11.field6));
      if (var2 != 0 && var11.field1.fn98("Custom")) {
         var14.add(var11.field3);
         var14.add(var11.field4);
      }

      ModuleRecord13 var15;
      label46: {
         var15 = new ModuleRecord13("Theme", SubCategory.field11, new ModuleApi5() {
            @Override
            public float fn45(float var1) {
               return ClickGuiScreen.this.fn43(var1) * 22 + 4 + ClickGuiScreen.this.fn1(var14, var1);
            }

            @Override
            public void fn5(class_332 var1, float var2x, float var3x, float var4x, float var5x, float var6x) {
               ClickGuiScreen.this.fn2(var1, var2x, var3x, var4x, var5x, var6x);
               ClickGuiScreen.this.fn1(var1, var14, var2x, var3x + ClickGuiScreen.this.fn43(var4x) * 22 + 4.0F, var4x, var5x, var6x, ClickGuiScreen.this.list1);
            }
         });
         Rainbow var28 = var12;
         if (var2 != 0) {
            if (var12 == null) {
               var29 = List.of();
               break label46;
            }

            var28 = var12;
         }

         var29 = var28.fn272();
      }

      final List var16 = var29;
      ModuleRecord13 var17 = new ModuleRecord13("Rainbow", SubCategory.field25, new ModuleApi5() {
         @Override
         public float fn45(float var1) {
            int var2 = ClassicClickGuiScreen.fn366();
            Rainbow var10001 = var12;
            if (var2 != 0) {
               if (var12 == null) {
                  return 34.0F + 0.0F;
               }

               if (var2 == 0) {
                  return 34.0F + ClickGuiScreen.this.fn1(var16, var1);
               }

               var10001 = var12;
            }

            return var10001.fn273() ? 34.0F + ClickGuiScreen.this.fn1(var16, var1) : 34.0F + 0.0F;
         }

         @Override
         public void fn5(class_332 var1, float var2, float var3, float var4, float var5, float var6) {
            int var7 = ClassicClickGuiScreen.fn366();
            if (var12 != null) {
               int var8 = 32;
               float var9 = var4 / var8;
               int var10 = 0;

               Object var10000 = null;
               label63: {
                  while (var10 < var8) {
                     var10000 = this;
                     if (var7 == 0) {
                        break label63;
                     }

                     int var16x_l;
                     label59: {
                        int var15 = ((var12.fn273()) ? 1 : 0);
                        if (var7 != 0) {
                           if (var15 != 0) {
                              var16x_l = UtilHelper3.fn2((float)var10 / var8, 255);
                              break label59;
                           }

                           var15 = var10;
                        }

                        var16x_l = UtilHelper3_2.fn1((float)var15 / var8, 0.35F, 0.5F, 255);
                     }

                     int var11;
                     int var18 = 0;
                     label53: {
                        var11 = var16x_l;
                        int var17 = ((var12.fn273()) ? 1 : 0);
                        if (var7 != 0) {
                           if (var17 != 0) {
                              var18 = UtilHelper3.fn2((float)(var10 + 1) / var8, 255);
                              break label53;
                           }

                           var17 = var10 + 1;
                        }

                        var18 = UtilHelper3_2.fn1((float)var17 / var8, 0.35F, 0.5F, 255);
                     }

                     int var12x = var18;
                     ConfigHelper1.fn1(var1, var2 + var9 * var10, var3 + 1.0F, var9, 4.0F, 0.0F, var11, var12x);
                     var10++;
                     if (var7 == 0) {
                        break;
                     }
                  }

                  var10000 = this;
               }

               float var13 = ClickGuiScreen.this.fn1((Object)"rainbow-on", var12.fn273() ? 1.0F : 0.0F, 14.0F);
               byte var14 = (byte)((ClickGuiScreen.this.fn3(var2, var3 + 9.0F, var4, 22.0F, var5, var6)) ? 1 : 0);
               float var10003 = var3 + 16.0F;
               int var10005 = var14;
               if (var7 != 0) {
                  var10005 = var14 != 0 ? -1 : -5855570;
               }

               ConfigHelper1.fn2(var1, "Rainbow Mode", var2, var10003, 6.8F, var10005, true);
               ConfigHelper1.fn2(var1, "Continuously cycle all colors, including the sky", var2, var3 + 26.0F, 5.6F, -9803150, false);
               ClickGuiScreen.this.fn1(var1, var2 + var4 - 22.0F, var3 + 15.0F, 22.0F, 12.0F, var13);
               ClickGuiScreen.this.list1.add(new ModuleRecord11(var2, var3 + 9.0F, var4, 22.0F, var5, var6, (var2x, var3x, var4x) -> {
                  ClickGuiScreen.this.fn372();
                  var12.fn274();
               }));
               var10000 = this;
               if (var7 != 0) {
                  if (!var12.fn273()) {
                     return;
                  }

                  var10000 = this;
               }

               ClickGuiScreen.this.fn1(var1, var16, var2, var3 + 34.0F, var4, var5, var6, ClickGuiScreen.this.list1);
            }
         }
      });
      EventHelper6[] var30 = new EventHelper6[fn8(1052, 2657530369868005386L)];
      var30[0] = var11.field7;
      var30[1] = var11.field8;
      var30[2] = var11.field9;
      var30[3] = var11.field10;
      var30[4] = var11.field11;
      var30[5] = var11.field12;
      var30[6] = var11.field13;
      var30[7] = var11.field14;
      var30[8] = var11.field15;
      var30[9] = var11.field16;
      var30[10] = var11.field17;
      var18 = List.of(var30);
      ModuleRecord13 var19 = new ModuleRecord13("Interface", SubCategory.field5, this.fn4(var18));
      ArrayList var20 = new ArrayList();
      if (var2 != 0) {
         if (var13 != null) {
            var20.addAll(var13.fn272());
         }

         var20.add(this.field3);
         var20.add(this.field4);
      }

      ModuleRecord13 var21 = new ModuleRecord13("Profiles & Config", SubCategory.field24, this.fn4(var20));
      List var22 = var9 != 0 ? List.of(var15, var17) : List.of(var15, var17, var19, var21);
      List var23 = var9 != 0 ? List.of(var19, var21) : List.of();
      float var24 = this.fn1(var22, var10, var8);
      float var25 = this.fn1(var23, var10, var8);
      this.field7.floatVal3 = var7 - var6;
      this.field7.floatVal2 = Math.max(var24, var25);
      float var26 = this.field7.fn432();
      ConfigHelper1.fn3(var1, floatVal7 + 42.0F + 2.0F, var6, this.floatVal18 - 42.0F - 4.0F, var7 - var6);
      this.fn1(var1, var22, var3, var6 - var26, var10, var8, var6, var7);
      this.fn1(var1, var23, var3 + var10 + var8, var6 - var26, var10, var8, var6, var7);
      ConfigHelper1.fn9(var1);
      this.fn1(var1, this.field7, floatVal7 + this.floatVal18 - 5.0F, var6, var7 - var6);
   }

   private ModuleApi5 fn4(final List<EventHelper6<?>> var1) {
      return new ModuleApi5() {
         @Override
         public float fn45(float var1x) {
            return ClickGuiScreen.this.fn1(var1, var1x);
         }

         @Override
         public void fn5(class_332 var1x, float var2, float var3, float var4, float var5, float var6) {
            ClickGuiScreen.this.fn1(var1x, var1, var2, var3, var4, var5, var6, ClickGuiScreen.this.list1);
         }
      };
   }

   private float fn1(ModuleRecord13 var1, float var2) {
      return 28.0F + var1.field2().fn45(var2 - 20.0F) + 8.0F;
   }

   private float fn1(List<ModuleRecord13> var1, float var2, float var3) {
      float var8 = 0.0F;
      float var5 = 0.0F;
      int var10000 = ClassicClickGuiScreen.fn365();
      Iterator var6 = var1.iterator();
      int var4 = var10000;

      while (true) {
         if (var6.hasNext()) {
            ModuleRecord13 var7 = (ModuleRecord13)var6.next();
            var8 = var5 + (this.fn1(var7, var2) + var3);
            if (var4 != 0) {
               break;
            }

            var5 = var8;
            if (var4 == 0) {
               continue;
            }
         }

         var8 = Math.max(0.0F, var5 - var3);
         break;
      }

      return var8;
   }

   private void fn1(class_332 var1, List<ModuleRecord13> var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var14 = 0.0F;
      int var10000 = ClassicClickGuiScreen.fn365();
      float var10 = var4;
      Iterator var11 = var2.iterator();
      int var9 = var10000;

      while (var11.hasNext()) {
         float var10001;
         ModuleRecord13 var12 = (ModuleRecord13)var11.next();
         float var13 = this.fn1(var12, var5);
         var14 = var10 + var13;
         var10001 = var7;
         label23:
         if (var9 == 0) {
            if (var14 > var7) {
               var14 = var10;
               var10001 = var8;
               if (var9 != 0) {
                  break label23;
               }

               if (var10 < var8) {
                  ConfigHelper1.fn1(var1, var3, var10, var5, var13, this.fn42(10.0F), UtilHelper3_2.fn3(-15066594, this.fn374()));
                  ConfigHelper1.fn1(var1, var3, var10, var5, var13, this.fn42(10.0F), 0.8F, 285212671);
                  ConfigHelper1.fn1(var1, var12.field1(), var3 + 10.0F, var10 + 10.0F, 8.0F, this.fn370());
                  ConfigHelper1.fn1(var1, var12.str1(), var3 + 23.0F, var10 + 9.5F, 7.6F, -1, true);
                  var12.field2().fn5(var1, var3 + 10.0F, var10 + 26.0F, var5 - 20.0F, var7, var8);
               }
            }

            var14 = var10;
            var10001 = var13 + var6;
         }

         var10 = var14 + var10001;
         if (var9 != 0) {
            break;
         }
      }
   }

   private int fn43(float var1) {
      int var2 = Math.max(1, (int)((var1 + 5.0F) / 31.0F));
      return (ThemeManager.list1.size() + var2) / var2;
   }

   private void fn2(class_332 var1, float var2, float var3, float var4, float var5, float var6) {
      int var10000 = ClassicClickGuiScreen.fn365();
      int var8 = Math.max(1, (int)((var4 + 5.0F) / 31.0F));
      float var9 = (var4 - (var8 - 1) * 5) / var8;
      int var7 = var10000;
      ArrayList var10 = new ArrayList();
      Iterator var11 = ThemeManager.list1.iterator();

      while (true) {
         if (var11.hasNext()) {
            NetRecord1 var12 = (NetRecord1)var11.next();
            var10.add(var12.str1());
            if (var7 != 0) {
               break;
            }

            if (var7 == 0) {
               continue;
            }
         }

         var10.add("Custom");
         break;
      }

      int var19 = 0;

      while (var19 < var10.size()) {
         float var13;
         float var14;
         int var15;
         int var16;
         String var20;
         label50: {
            var20 = (String)var10.get(var19);
            var13 = var2 + var19 % var8 * (var9 + 5.0F);
            var14 = var3 + var19 / var8 * 22;
            var10000 = var19;
            if (var7 == 0) {
               if (var19 < ThemeManager.list1.size()) {
                  NetRecord1 var17 = ThemeManager.list1.get(var19);
                  var15 = var17.intVal1();
                  var16 = var17.intVal2();
                  if (var7 == 0) {
                     break label50;
                  }
               }

               var10000 = this.fn369().field3.fn724();
            }

            var15 = var10000;
            var16 = this.fn369().field4.fn724();
         }

         byte var21 = (byte)((this.fn369().field1.fn98(var20)) ? 1 : 0);
         byte var18 = (byte)((this.fn3(var13, var14, var9, 17.0F, var5, var6)) ? 1 : 0);
         var10000 = var21;
         if (var7 == 0) {
            if (var21 != 0) {
               ConfigHelper1.fn1(var1, var13 - 1.5F, var14 - 1.5F, var9 + 3.0F, 20.0F, this.fn42(6.5F), 1.2F, -1);
            }

            ConfigHelper1.fn1(var1, var13, var14, var9, 17.0F, this.fn42(5.0F), var15, var16);
            var10000 = var19;
         }

         if (var7 == 0) {
            if (var10000 == ThemeManager.list1.size()) {
               ConfigHelper1.fn1(var1, SubCategory.field16, var13 + var9 / 2.0F - 3.5F, var14 + 5.0F, 7.0F, -520093697);
            }

            var10000 = var18;
         }

         if (var7 == 0) {
            if (var10000 != 0) {
               this.fn1(var20, var13 + var9 / 2.0F, var14 - 9.0F);
            }

            this.list1.add(new ModuleRecord11(var13, var14, var9, 17.0F, var5, var6, (var2x, var3x, var4x) -> {
               this.fn372();
               this.fn369().field1.fn4(var20);
            }));
         }

         var19++;
         if (var7 != 0) {
            break;
         }
      }
   }

   private void fn5(class_332 var1) {
      ClickGuiScreen var11 = null;
      int var10 = 0;
      int var10000 = ClassicClickGuiScreen.fn365();
      float var3 = floatVal7 + this.floatVal18 - 11.0F;
      int var2 = var10000;
      float var4 = floatVal8 + this.floatVal19 - 11.0F;
      byte var5 = (byte)((this.fn2(var3 - 3.0F, var4 - 3.0F, 14.0F, 14.0F)) ? 1 : 0);
      var10000 = var5;
      if (var2 == 0) {
         var10000 = var5 != 0 ? -5855570 : 1090519039;
      }

      int var6 = var10000;
      int var7 = 0;

      label56: {
         while (true) {
            if (var7 < 3) {
               var10 = 0;
               if (var2 != 0) {
                  break;
               }

               int var8 = 0;

               label45: {
                  while (var8 <= var7) {
                     ConfigHelper1.fn3(var1, var3 + 6.0F - var8 * 3, var4 + 6.0F - (var7 - var8) * 3, 0.8F, var6);
                     var8++;
                     if (var2 != 0) {
                        break label45;
                     }

                     if (var2 != 0) {
                        break;
                     }
                  }

                  var7++;
               }

               if (var2 == 0) {
                  continue;
               }
            }

            var11 = this;
            if (var2 != 0) {
               break label56;
            }

            this.list1.add(new ModuleRecord11(var3 - 3.0F, var4 - 3.0F, 14.0F, 14.0F, -1.0E9F, 1.0E9F, (var1x, var2x, var3x) -> {
               label16: {
                  int var4x = ClassicClickGuiScreen.fn366();
                  if (var4x != 0) {
                     if (var3x != 1) {
                        break label16;
                     }

                     floatVal9 = 520.0F;
                     floatVal10 = 330.0F;
                     SakuraBootstrap.fn628();
                  }

                  if (var4x != 0) {
                     return;
                  }
               }

               float var5x = floatVal7 + this.floatVal18 - var1x;
               float var6x = floatVal8 + this.floatVal19 - var2x;
               this.field12 = (var3xx, var4xx) -> {
                  floatVal9 = Math.max(430.0F, Math.min(this.floatVal14 - floatVal7 - 4.0F, var3xx + var5x - floatVal7));
                  floatVal10 = Math.max(298.0F, Math.min(this.floatVal16 - floatVal8 - 4.0F, var4xx + var6x - floatVal8));
                  SakuraBootstrap.fn628();
               };
            }));
            var10 = var5;
            break;
         }

         if (var10 == 0) {
            return;
         }

         var11 = this;
      }

      var11.fn1("Resize (right-click to reset)", var3 + 14.0F, var4 + 4.0F);
   }

   private void fn6(class_332 var1) {
      int var2 = ClassicClickGuiScreen.fn365();
      ClickGuiScreen var10000 = this;
      if (var2 == 0) {
         if (this.str3 == null) {
            return;
         }

         var10000 = this;
      }

      double var3 = var10000.doubleVal2 - UtilHelper1.fn19();
      double var9 = var3;
      double var10001 = 0.0;
      if (var2 == 0) {
         if (var3 <= 0.0) {
            this.str3 = null;
            if (var2 == 0) {
               return;
            }
         }

         var9 = 1.0;
         var10001 = var3 / 0.3;
      }

      float var5 = (float)Math.min(var9, var10001);
      ConfigHelper1.fn48(var5);
      float var6 = ConfigHelper1.fn1(this.str3, 6.4F, false) + 24.0F;
      float var7 = floatVal7 + this.floatVal18 / 2.0F - var6 / 2.0F;
      float var8 = floatVal8 + this.floatVal19 - 30.0F;
      ConfigHelper1.fn2(var1, var7, var8 + 2.0F, var6, 18.0F, this.fn42(7.0F), 10.0F, Integer.MIN_VALUE);
      ConfigHelper1.fn1(var1, var7, var8, var6, 18.0F, this.fn42(7.0F), -15198181);
      ConfigHelper1.fn1(var1, var7, var8, var6, 18.0F, this.fn42(7.0F), 0.8F, UtilHelper3_2.fn3(this.fn370(), 128));
      ConfigHelper1.fn1(var1, SubCategory.field13, var7 + 7.0F, var8 + 5.5F, 7.0F, this.fn370());
      ConfigHelper1.fn2(var1, this.str3, var7 + 18.0F, var8 + 9.0F, 6.4F, -1, false);
      ConfigHelper1.fn619();
   }

   private void fn7(class_332 var1) {
      int var2 = ClassicClickGuiScreen.fn366();
      String var10000 = this.str2;
      if (var2 != 0) {
         if (this.str2 == null) {
            return;
         }

         var10000 = this.str2;
      }

      float var3 = ConfigHelper1.fn1(var10000, 6.2F, false) + 12.0F;
      float var4 = Math.min(this.floatVal20, this.floatVal14 - var3 - 4.0F);
      ConfigHelper1.fn2(var1, var4, this.floatVal21 - 7.0F, var3, 15.0F, this.fn42(5.0F), 8.0F, 1879048192);
      ConfigHelper1.fn1(var1, var4, this.floatVal21 - 7.5F, var3, 15.0F, this.fn42(5.0F), -15198181);
      ConfigHelper1.fn1(var1, var4, this.floatVal21 - 7.5F, var3, 15.0F, this.fn42(5.0F), 0.8F, 587202559);
      ConfigHelper1.fn2(var1, this.str2, var4 + 6.0F, this.floatVal21, 6.2F, -1, false);
   }

   private float[] fn3(float var1, float var2, float var3, float var4) {
      float var5 = 4.0F;
      float var6 = Math.max(this.floatVal13 + var5, Math.min(var1, this.floatVal14 - var3 - var5));
      float var7 = Math.max(this.floatVal15 + var5, Math.min(var2, this.floatVal16 - var4 - var5));
      return new float[]{var6, var7};
   }

   private float[] fn1(float var1, float var2, float var3, float var4, float var5) {
      int var10000 = ClassicClickGuiScreen.fn366();
      float var7 = var2 + 14.0F;
      int var6 = var10000;
      float var8 = var7 + var4;
      float var10001 = this.floatVal14 - 4.0F;
      if (var6 != 0) {
         if (!(var8 > var10001)) {
            return this.fn3(var7, var3 - 6.0F, var4, var5);
         }

         var8 = var1 - var4;
         var10001 = 14.0F;
      }

      var7 = var8 - var10001;
      return this.fn3(var7, var3 - 6.0F, var4, var5);
   }

   private void fn1(class_332 var1, ModuleHelper78 var2, float var3) {
      ConfigHelper1.fn2(var1, var2.floatVal1, var2.floatVal2 + 4.0F, var2.floatVal3, var2.floatVal4, var3, 16.0F, -1610612736);
      ConfigHelper1.fn1(var1, var2.floatVal1, var2.floatVal2, var2.floatVal3, var2.floatVal4, var3, -15198181);
      ConfigHelper1.fn1(var1, var2.floatVal1, var2.floatVal2, var2.floatVal3, var2.floatVal4, var3, 0.8F, 587202559);
   }

   private void fn1(final float var1, final float var2, final float var3, final List<String> var4, final Predicate<String> var5, final Consumer<String> var6) {
      float var13 = 0.0F;
      int var10000 = ClassicClickGuiScreen.fn365();
      float var8 = var3;
      int var7 = var10000;
      Iterator var9 = var4.iterator();

      while (true) {
         if (var9.hasNext()) {
            String var10 = (String)var9.next();
            var13 = Math.max(var8, ConfigHelper1.fn1(var10, 6.6F, false) + 28.0F);
            if (var7 != 0) {
               break;
            }

            var8 = var13;
            if (var7 == 0) {
               continue;
            }
         }

         var13 = var8;
         break;
      }

      final float var11 = var13;
      final float var12 = var4.size() * 15.0F + 6.0F;
      this.field11 = new ModuleHelper78(this) {
         @Override
         public void fn8(class_332 var1x) {
            int var10000x = ClassicClickGuiScreen.fn365();
            float[] var3x = ClickGuiScreen.this.fn3(var1 + var3 - var11, var2 + 2.0F, var11, var12);
            this.fn6(var3x[0], var3x[1], var11, var12);
            ClickGuiScreen.this.fn1(var1x, this, ClickGuiScreen.this.fn42(7.0F));
            float var4x = var3 + 3.0F;
            int var2x = var10000x;
            int var5x = ClickGuiScreen.this.fn370();

            for (String var7x : var4) {
               byte var8x = (byte)((var5.test(var7x)) ? 1 : 0);
               byte var9x = (byte)((ConfigHelper1.fn1(ClickGuiScreen.this.floatVal11, ClickGuiScreen.this.floatVal12, var1 + 3.0F, var4x, var11 - 6.0F, 15.0F)) ? 1 : 0);
               byte var10x = var9x;
               if (var2x == 0) {
                  if (var9x != 0) {
                     ConfigHelper1.fn1(var1x, var1 + 3.0F, var4x, var11 - 6.0F, 15.0F, ClickGuiScreen.this.fn42(5.0F), -14013904);
                  }

                  var10x = var8x;
               }

               if (var10x != 0) {
                  ConfigHelper1.fn1(var1x, SubCategory.field13, var1 + 8.0F, var4x + 7.5F - 3.5F, 7.0F, var5x);
               }

               float var10002 = var1 + 20.0F;
               float var10003 = var4x + 7.5F;
               int var10005 = var8x;
               if (var2x == 0) {
                  var10005 = var8x != 0 ? -1 : -5855570;
               }

               ConfigHelper1.fn2(var1x, var7x, var10002, var10003, 6.6F, var10005, (var8x != 0));
               this.list1.add(new ModuleRecord11(var1 + 3.0F, var4x, var11 - 6.0F, 15.0F, -1.0E9F, 1.0E9F, (var3xxx, var4xxx, var5xxx) -> {
                  ClickGuiScreen.this.fn372();
                  var6.accept(var7x);
               }));
               var4x += 15.0F;
               if (var2x != 0) {
                  break;
               }
            }
         }
      };
   }

   private void fn1(final ColorSetting var1, final float var2, final float var3, final float var4) {
      float var29 = 0.0F;
      float var30 = 0.0F;
      final float[] var5 = UtilHelper3_2.fn15(var1.fn724());
      final float[] var6 = new float[]{UtilHelper3_2.fn10(var1.fn724()) / 255.0F};
      this.field11 = new ModuleHelper78(this) {
         private static long[] arr3;
         private static Integer[] arr4;

         @Override
         public void fn8(class_332 var1x) {
            int var10000 = ClassicClickGuiScreen.fn366();
            float[] var3x = ClickGuiScreen.this.fn1(var2, var3, var4, 156.0F, 170.0F);
            this.fn6(var3x[0], var3x[1], 156.0F, 170.0F);
            ClickGuiScreen.this.fn1(var1x, this, ClickGuiScreen.this.fn42(9.0F));
            ConfigHelper1.fn1(var1x, var1.fn723(), var2 + 10.0F, var3 + 7.0F, 7.0F, -1, true);
            float var4x = var2 + 10.0F;
            int var2x = var10000;
            float var5x = var3 + 20.0F;
            float var6x = 120.0F;
            float var7 = 70.0F;
            int var8 = UtilHelper3_2.fn1(var5[0], 1.0F, 1.0F, 255);
            ConfigHelper1.fn1(var1x, var4x, var5x, var6x, var7, 4.0F, -1, var8);
            ConfigHelper1.fn2(var1x, var4x, var5x, var6x, var7, 4.0F, 0, -16777216);
            float var9 = var4x + var6x * var5[1];
            float var10 = var5x + var7 * (1.0F - var5[2]);
            ConfigHelper1.fn3(var1x, var9, var10, 3.5F, -1);
            ConfigHelper1.fn3(var1x, var9, var10, 2.3F, UtilHelper3_2.fn1(var5[0], var5[1], var5[2], 255));
            this.list1.add(new ModuleRecord11(var4x, var5x, var6x, var7, -1.0E9F, 1.0E9F, (var8x, var9x, var10x) -> {
               ModuleApi2 var11x = (var7xx, var8xx) -> {
                  var5[1] = UtilHelper5.fn10((var7xx - var4x) / var6x);
                  var5[2] = 1.0F - UtilHelper5.fn10((var8xx - var5x) / var7);
                  ClickGuiScreen.fn1(var1, var5, var6[0]);
               };
               var11x.fn14(var8x, var9x);
               ClickGuiScreen.this.field12 = var11x;
            }));
            float var11 = var4x + var6x + 6.0F;
            float var12 = 10.0F;
            int var13 = fn12(4972, 214319210169339365L);
            int var14 = 0;

            float var10001;
            float var10002;
            float var29_l = 0.0F;
            while (true) {
               if (var14 < var13) {
                  int var15 = UtilHelper3_2.fn1((float)var14 / var13, 1.0F, 1.0F, 255);
                  var29_l = (float)(var14 + 1) / var13;
                  var10001 = 1.0F;
                  var10002 = 1.0F;
                  if (var2x == 0) {
                     break;
                  }

                  int var16;
                  float var32;
                  float var10004;
                  label57: {
                     label56: {
                        var16 = UtilHelper3_2.fn1(var29, 1.0F, 1.0F, 255);
                        var10002 = var5x + var7 * var14 / var13;
                        var10004 = var7 / var13 + 0.5F;
                        int var10005 = var14;
                        if (var2x != 0) {
                           if (var14 == 0) {
                              break label56;
                           }

                           var10005 = var14;
                        }

                        if (var10005 != var13 - 1) {
                           var32 = 0.0F;
                           break label57;
                        }
                     }

                     var32 = 3.0F;
                  }

                  ConfigHelper1.fn2(var1x, var11, var10002, var12, var10004, var32, var15, var16);
                  var14++;
                  if (var2x != 0) {
                     continue;
                  }

                  Module.fn2(new int[2]);
               }

               var29_l = var5x;
               var10001 = var7;
               var10002 = var5[0];
               break;
            }

            float var24 = var29_l + var10001 * var10002;
            ConfigHelper1.fn1(var1x, var11 - 1.0F, var24 - 1.5F, var12 + 2.0F, 3.0F, 1.5F, -1);
            this.list1.add(new ModuleRecord11(var11 - 2.0F, var5x, var12 + 4.0F, var7, -1.0E9F, 1.0E9F, (var6xxx, var7x, var8x) -> {
               ModuleApi2 var9x = (var5xxxxx, var6xxxxx) -> {
                  var5[0] = UtilHelper5.fn10((var6xxxxx - var5x) / var7) * 0.999F;
                  ClickGuiScreen.fn1(var1, var5, var6[0]);
               };
               var9x.fn14(var6xxx, var7x);
               ClickGuiScreen.this.field12 = var9x;
            }));
            float var25 = var5x + var7 + 7.0F;
            float var26 = var6x + 16.0F;
            int var17 = UtilHelper3_2.fn1(var5[0], var5[1], var5[2], 255);
            ConfigHelper1.fn1(var1x, var4x, var25, var26, 7.0F, 3.5F, UtilHelper3_2.fn3(var17, 20), var17);
            ConfigHelper1.fn3(var1x, var4x + var26 * var6[0], var25 + 3.5F, 3.5F, -1);
            this.list1.add(new ModuleRecord11(var4x, var25 - 2.0F, var26, 11.0F, -1.0E9F, 1.0E9F, (var6xxx, var7x, var8x) -> {
               ModuleApi2 var9x = (var5xxxxx, var6xxxxx) -> {
                  var6[0] = UtilHelper5.fn10((var5xxxxx - var4x) / var26);
                  ClickGuiScreen.fn1(var1, var5, var6[0]);
               };
               var9x.fn14(var6xxx, var7x);
               ClickGuiScreen.this.field12 = var9x;
            }));
            float var18 = var25 + 13.0F;
            float var19 = (var26 - (ClickGuiScreen.arr1.length - 1) * 3) / ClickGuiScreen.arr1.length;
            int var20 = 0;
            float var30_l = 0.0F;

            while (true) {
               if (var20 < ClickGuiScreen.arr1.length) {
                  int var21 = ClickGuiScreen.arr1[var20];
                  var30_l = var4x + var20 * (var19 + 3.0F);
                  if (var2x == 0) {
                     break;
                  }

                  float var22 = var30_l;
                  ConfigHelper1.fn1(var1x, var22, var18, var19, var19, var19 / 2.0F, var21);
                  this.list1.add(new ModuleRecord11(var22, var18, var19, var19, -1.0E9F, 1.0E9F, (var5xxx, var6xxx, var7x) -> {
                     ClickGuiScreen.this.fn372();
                     float[] var8x = UtilHelper3_2.fn15(var21);
                     var5[0] = var8x[0];
                     var5[1] = var8x[1];
                     var5[2] = var8x[2];
                     ClickGuiScreen.fn1(var1, var5, var6[0]);
                  }));
                  var20++;
                  if (var2x != 0) {
                     continue;
                  }
               }

               var30_l = var18 + var19 + 6.0F;
               break;
            }

            float var27 = var30_l;
            float var28 = ClickGuiScreen.this.fn1((Object)("theme:" + System.identityHashCode(var1)), var1.fn721() ? 1.0F : 0.0F, 14.0F);
            ConfigHelper1.fn2(var1x, "Theme color", var4x, var27 + 6.0F, 6.4F, -5855570, false);
            ClickGuiScreen.this.fn1(var1x, var4x + var26 - 18.0F, var27 + 1.0F, 18.0F, 10.0F, var28);
            this.list1.add(new ModuleRecord11(var4x, var27, var26, 12.0F, -1.0E9F, 1.0E9F, (var2xxx, var3xxx, var4xxx) -> {
               int var10000x = ClassicClickGuiScreen.fn366();
               ClickGuiScreen.this.fn372();
               int var5xxx = var10000x;
               boolean var10001x = var1.fn721();
               if (var5xxx != 0) {
                  var10001x = !var10001x;
               }

               var1.fn22(var10001x);
            }));
            String var23 = String.format(Locale.ROOT, "#%06X", var1.fn724() & 16777215);
            ConfigHelper1.fn2(var1x, var23, var4x, var27 + 19.0F, 6.0F, -9803150, false);
            if (var2x != 0 && UtilHelper3.fn28()) {
               ConfigHelper1.fn4(var1x, "Overridden by Rainbow", var4x + var26, var27 + 19.0F, 5.6F, -9803150, false);
            }
         }

         static {
            label999: {
            long var0 = 5647178488251289611L;
            long[] var6x = new long[9];
            int var3x = 0;
            String var4x = "q}öVõ\u0084§8uÆi1\u0015\bG\u008e6Ä\u0015¾¸O\u0098>\u0011\u001eU\u001f\u009e·õVÁ\rBº*´oê\u0018;ýU Û6\u000e0=\u0086ÁõmLP";
            int var5x = "q}öVõ\u0084§8uÆi1\u0015\bG\u008e6Ä\u0015¾¸O\u0098>\u0011\u001eU\u001f\u009e·õVÁ\rBº*´oê\u0018;ýU Û6\u000e0=\u0086ÁõmLP".length();
            byte var2x = 0;

            label44:
            while (true) {
               int var10001 = var2x;
               var2x += 8;
               byte[] var7 = var4x.substring(var10001, var2x).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               long[] var10000 = var6x;
               var10001 = var3x++;
               long var10002 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var10003 = -1;

               while (true) {
                  long var13 = var10002 ^ var0;
                  switch (var10003) {
                     case 0:
                        var10000[var10001] = var13;
                        if (var2x >= var5x) {
                           arr3 = var6x;
                           arr4 = new Integer[9];
                           break label999;
                        }
                        break;
                     default:
                        var10000[var10001] = var13;
                        if (var2x < var5x) {
                           continue label44;
                        }

                        var4x = "ü\u0012~7\u0099Ý\u009dèTuÄ\u0087\u001dçØ/";
                        var5x = "ü\u0012~7\u0099Ý\u009dèTuÄ\u0087\u001dçØ/".length();
                        var2x = 0;
                  }

                  byte var10 = var2x;
                  var2x += 8;
                  var7 = var4x.substring(var10, var2x).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  var10000 = var6x;
                  var10001 = var3x++;
                  var10002 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var10003 = 0;
               }
            }
                     }
         }

         private static int fn12(int var0, long var1x) {
            int var3x = var0 ^ (int)(var1x & 32767L) ^ 7822;
            if (arr4[var3x] == null) {
               arr4[var3x] = (int)(arr3[var3x] ^ var1x);
            }

            return arr4[var3x];
         }
      };
   }

   private static void fn1(ColorSetting var0, float[] var1, float var2) {
      var0.fn22(false);
      var0.fn4(UtilHelper3_2.fn1(var1[0], var1[1], var1[2], Math.round(var2 * 255.0F)));
   }

   private float fn23(double var1) {
      return (float)((var1 - this.field_22789 / 2.0) / this.floatVal17 + this.field_22789 / 2.0);
   }

   private float fn24(double var1) {
      return (float)((var1 - this.field_22790 / 2.0) / this.floatVal17 + this.field_22790 / 2.0);
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      boolean var12 = false;
      int var10000 = ClassicClickGuiScreen.fn365();
      float var4 = this.fn23(var1.comp_4798());
      float var5 = this.fn24(var1.comp_4799());
      int var3 = var10000;
      int var6 = var1.method_74245();
      ClickGuiScreen var11 = this;
      if (var3 == 0) {
         if (this.field10 != null) {
            var10000 = var6;
            if (var3 == 0) {
               if (var6 == 1) {
                  this.field10.fn4(-1);
               }

               this.field10 = null;
               var10000 = 1;
            }

            return (var10000 != 0);
         }

         var11 = this;
      }

      if (var3 == 0) {
         if (var11.field9 != null) {
            var10000 = var6;
            if (var3 == 0) {
               if (var6 == 1) {
                  this.field9.fn24(-1);
               }

               this.field9 = null;
               var10000 = 1;
            }

            return (var10000 != 0);
         }

         var11 = this;
      }

      if (var3 == 0) {
         if (var11.field11 != null) {
            boolean var13 = this.field11.fn10(var4, var5);
            if (var3 == 0) {
               if (var13) {
                  int var9 = this.field11.list1.size() - 1;

                  while (true) {
                     if (var9 >= 0) {
                        ModuleRecord11 var10 = this.field11.list1.get(var9);
                        if (var3 == 0) {
                           var13 = var10.fn15(var4, var5);
                           if (var3 != 0) {
                              break;
                           }

                           if (var13) {
                              var10.field1().fn5(var4, var5, var6);
                              return true;
                           }

                           var9--;
                        }

                        if (var3 == 0) {
                           continue;
                        }
                     }

                     var13 = true;
                     break;
                  }

                  return var13;
               }

               this.field11 = this.field11.field1;
               var13 = true;
            }

            return var13;
         }

         this.flag1 = false;
         var11 = this;
      }

      int var7 = var11.list1.size() - 1;

      while (true) {
         if (var7 >= 0) {
            ModuleRecord11 var8 = this.list1.get(var7);
            if (var3 == 0) {
               var12 = var8.fn15(var4, var5);
               if (var3 != 0) {
                  break;
               }

               if (var12) {
                  var8.field1().fn5(var4, var5, var6);
                  return true;
               }

               var7--;
            }

            if (var3 == 0) {
               continue;
            }
         }

         var12 = super.method_25402(var1, var2);
         break;
      }

      return var12;
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      int var6 = ClassicClickGuiScreen.fn365();
      ClickGuiScreen var10000 = this;
      if (var6 == 0) {
         if (this.field12 != null) {
            this.field12.fn14(this.fn23(var1.comp_4798()), this.fn24(var1.comp_4799()));
            return true;
         }

         var10000 = this;
      }

      return var10000.method_25403(var1, var2, var4);
   }

   public boolean method_25406(class_11909 var1) {
      this.field12 = null;
      return super.method_25406(var1);
   }

   public boolean method_25401(double var1, double var3, double var5, double var7) {
      float var12 = 0.0F;
      int var9 = ClassicClickGuiScreen.fn365();
      ClickGuiScreen var10000 = this;
      if (var9 == 0) {
         if (this.field11 != null) {
            return true;
         }

         var10000 = this;
      }

      float var11;
      label31: {
         float var10 = var10000.fn23(var1);
         var11 = (float)var7 * 30.0F;
         if (field1 == ScreenEnum1.field4) {
            var12 = ((this.str1.isEmpty()) ? 1.0F : 0.0F);
            if (var9 != 0) {
               break label31;
            }

            if (var12 != 0) {
               this.field7.floatVal1 -= var11;
               if (var9 == 0) {
                  return true;
               }
            }
         }

         float var13;
         var12 = (var13 = var10 - (floatVal7 + 42.0F + this.fn376())) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1);
      }

      if (var12 < 0) {
         this.field5.floatVal1 -= var11;
         if (var9 == 0) {
            return true;
         }
      }

      this.field6.floatVal1 -= var11;
      return true;
   }

   private boolean fn42(int var1) {
      int var8 = 0;
      int var2;
      ClickGuiScreen var10000;
      label78: {
         var2 = ClassicClickGuiScreen.fn365();
         if (field1 == ScreenEnum1.field4) {
            var10000 = this;
            if (var2 != 0) {
               break label78;
            }

            if (this.str1.isEmpty()) {
               return false;
            }
         }

         var10000 = this;
      }

      List var3 = var10000.fn377();
      boolean var7 = var3.isEmpty();
      if (var2 == 0) {
         if (!var7) {
            int var10001;
            Module var4 = this.fn2(var3);
            int var5 = Math.max(0, var3.indexOf(var4));
            var8 = var1;
            var10001 = 264;
            label68:
            if (var2 == 0) {
               if (var1 != 264) {
                  var8 = var1;
                  var10001 = 265;
                  if (var2 != 0) {
                     break label68;
                  }

                  if (var1 != 265) {
                     label58: {
                        int var9 = var1;
                        short var11 = 257;
                        if (var2 == 0) {
                           if (var1 == 257) {
                              break label58;
                           }

                           var9 = var1;
                           if (var2 != 0) {
                              return (var1 != 0);
                           }

                           var11 = 32;
                        }

                        if (var9 != var11) {
                           return false;
                        }
                     }

                     Module var10 = var4;
                     if (var2 == 0) {
                        if (var4 == null) {
                           return false;
                        }

                        var10 = var4;
                     }

                     boolean var12 = var10.fn78();
                     if (var2 != 0) {
                        return var12;
                     }

                     if (var12) {
                        this.fn372();
                        var4.fn274();
                        return true;
                     }

                     return false;
                  }
               }

               var8 = var5;
               var10001 = var1;
            }

            if (var2 == 0) {
               var10001 = var10001 == 264 ? 1 : -1;
            }

            var5 = Math.floorMod(var8 + var10001, var3.size());
            this.fn13((Module)var3.get(var5));
            this.field5.fn11(var5 * 22.0F, (var5 + 1) * 22.0F);
            return true;
         }

         var7 = false;
      }

      return var7;
   }

   public boolean method_25404(class_11908 var1) {
      ClickGUI var8 = null;
      int var10000 = ClassicClickGuiScreen.fn365();
      int var3 = var1.comp_4795();
      int var2 = var10000;
      ClickGuiScreen var5 = this;
      if (var2 == 0) {
         if (this.field10 != null) {
            int var15;
            label115: {
               label200: {
                  var15 = var3;
                  short var10002 = 256;
                  if (var2 == 0) {
                     if (var3 == 256) {
                        break label200;
                     }

                     var15 = var3;
                     var10002 = 259;
                  }

                  if (var2 == 0) {
                     if (var15 == var10002) {
                        break label200;
                     }

                     var15 = var3;
                     if (var2 != 0) {
                        break label115;
                     }

                     var10002 = 261;
                  }

                  if (var15 != var10002) {
                     var15 = var3;
                     break label115;
                  }
               }

               var15 = -1;
            }

            this.field10.fn4(var15);
            this.field10 = null;
            return true;
         }

         var5 = this;
      }

      if (var2 == 0) {
         if (var5.field9 != null) {
            label133: {
               label202: {
                  var10000 = var3;
                  short var14 = 256;
                  if (var2 == 0) {
                     if (var3 == 256) {
                        break label202;
                     }

                     var10000 = var3;
                     var14 = 259;
                  }

                  if (var2 == 0) {
                     if (var10000 == var14) {
                        break label202;
                     }

                     var10000 = var3;
                     var14 = 261;
                  }

                  if (var10000 != var14) {
                     this.field9.fn24(var3);
                     if (var2 == 0) {
                        break label133;
                     }
                  }
               }

               this.field9.fn24(-1);
            }

            this.field9 = null;
            return true;
         }

         var5 = this;
      }

      label194: {
         label204: {
            label205: {
               short var13;
               label206: {
                  label190: {
                     label207: {
                        if (var2 == 0) {
                           if (var5.flag1) {
                              var10000 = var3;
                              var13 = 259;
                              if (var2 == 0) {
                                 if (var3 == 259) {
                                    boolean var11 = this.str1.isEmpty();
                                    if (var2 == 0) {
                                       if (!var11) {
                                          this.str1 = var1.method_74240() ? "" : this.str1.substring(0, this.str1.length() - 1);
                                          this.field5.fn433();
                                       }

                                       var11 = true;
                                    }

                                    return var11;
                                 }

                                 var10000 = var3;
                                 var13 = 256;
                              }

                              if (var2 == 0) {
                                 if (var10000 == var13) {
                                    this.flag1 = false;
                                    this.str1 = "";
                                    return true;
                                 }

                                 var10000 = var3;
                                 var13 = 257;
                              }

                              if (var2 == 0) {
                                 if (var10000 == var13) {
                                    this.flag1 = false;
                                    return true;
                                 }

                                 var10000 = var3;
                                 if (var2 != 0) {
                                    return (var3 != 0);
                                 }

                                 var13 = 264;
                              }

                              if (var10000 == var13) {
                                 return this.fn42(var3);
                              }

                              var10000 = var3;
                              var13 = 265;
                              if (var2 != 0) {
                                 break label206;
                              }

                              if (var3 == 265) {
                                 return this.fn42(var3);
                              }
                              break label207;
                           }

                           var5 = this;
                        }

                        if (var2 == 0) {
                           if (var5.field11 != null) {
                              break label207;
                           }

                           var5 = this;
                        }

                        var10000 = ((var5.fn42(var3)) ? 1 : 0);
                        if (var2 != 0) {
                           break label190;
                        }

                        if (var10000 != 0) {
                           return true;
                        }
                     }

                     var10000 = var3;
                  }

                  if (var2 != 0) {
                     break label205;
                  }

                  var13 = 70;
               }

               if (var10000 == var13) {
                  var10000 = ((var1.method_74240()) ? 1 : 0);
                  if (var2 != 0) {
                     break label205;
                  }

                  if (var10000 != 0) {
                     this.flag1 = true;
                     return true;
                  }
               }

               var8 = this.fn369();
               if (var2 != 0) {
                  break label204;
               }

               var10000 = var8.fn275();
            }

            if (var10000 < 0) {
               var10000 = 344;
               break label194;
            }

            var8 = this.fn369();
         }

         var10000 = var8.fn275();
      }

      int var4 = var10000;
      var10000 = var3;
      if (var2 == 0) {
         if (var3 == var4) {
            if (var2 != 0) {
               return this.flag1;
            }

            if (!this.flag1) {
               this.method_25419();
               return true;
            }
         }

         var10000 = ((super.method_25404(var1)) ? 1 : 0);
      }

      return (var10000 != 0);
   }

   public boolean method_25400(class_11905 var1) {
      boolean var5 = false;
      int var2 = ClassicClickGuiScreen.fn366();
      ClickGuiScreen var10000 = this;
      if (var2 != 0) {
         if (this.field9 != null) {
            return false;
         }

         var10000 = this;
      }

      if (var2 != 0) {
         if (var10000.field10 != null) {
            return false;
         }

         var10000 = this;
      }

      if (var10000.field11 == null) {
         boolean var4 = var1.method_74227();
         if (var2 == 0) {
            return var4;
         }

         if (var4) {
            String var3;
            var3 = var1.method_74226();
            var5 = this.flag1;
            label36:
            if (var2 != 0) {
               if (!this.flag1) {
                  var5 = var3.isBlank();
                  if (var2 == 0) {
                     break label36;
                  }

                  if (var5) {
                     return false;
                  }
               }

               this.flag1 = true;
               var5 = ((this.str1.length()) != 0);
            }

            if (var2 != 0) {
               if (((var5 ? 1 : 0)) < 32) {
                  this.str1 = this.str1 + var3;
                  this.field5.fn433();
               }

               var5 = (1 != 0);
            }

            return var5;
         }
      }

      return false;
   }

   static {
      long var0 = 7622867426510577567L;
      long[] var6 = new long[85];
      int var3 = 0;
      String var4 = "õÞð-¾Ñ¡DJF\u0092iÓ\u0019¯F§\u009f\u0016º&©éy\u0086¦åR\u0098ÀÃt 9DïQÔsÝÆ\u000f8\u001c\r*G8\u0010îÛ\u0097N¾\u009f[¢Þ\n\u0084\u0015áÆ¿_ôàm\u0012bd/ YaY¬Ôïµä£ÿj£JØ\u00932Â\u0083½$|Yºgv\u0082ÿq\u0089\u0011+XNÆÿq\u001fý©ÐÞºåaZ\u009bF¶V'ÝáÑ|Æ'!Ê\u008ciqÀ¤¯\u000b$1\rKø0êâ\u0007<û°ÒnïÈk\u0019\u009d4zQQôÊ\u009dz\u0006â§PyR½X~rz\u008b\u000e\u0007ª&\rÌâ³4s\u0094¸'~F*X\u007fá\u0010ã\u009a:Ü\u0006\n¢\u0090;XZ4Ì¡¼\u0091!\u0084¨ª´åv\u0087u\tH\u009dD?V&\u001c\u0019ÆqÄú6E¬`+f\u0006ôE\u000b`Ä\u001c=\u001fù\u0018\u0000\u0002\u008asü¶½ÊÁ7ú\r\u0005_G©\u0010dE»\u0014B±ú\u009b5Ü«\u009d\u0096Ý\u0006ñS¡ÖÛY\u009a\u00adQ,n\u0095\u0019@u7ºï¿®Ý]Â×ÊÄ&té4²ÓìÄ\u009f\u009e\u0007\u009aÁ\n}C\u008e\u0097§\u001e\u001f\u0012ó\u008a\u0010\u0086yÁ\n|z|\u0091{±aÁîpâã\u0017\u0097\u009a¥Á£\u0090.0n+¢n\u001e\u0095\u000b+.\f¯mDzâ;jÀ¥òÃ\u009e¨G¦WÔ\u0080\u001d,*irn1i\të²HÂ\u008d;ä\u000fè®2\u0086òc\u0004ý©\u009b\tü\u0013\u0088§Üµ~ÉV;!\u0006\u0002`Øv)6©\u0093\u001bõÿôS2\u00adÚë(\u0006`²F;\u00003\nþ7,\b=\u0006\u0013§Lºò\u008fí\u0092\u0017;*íßj>6©*á\u008a\u0003úE7\u0011q1\u0011ü÷\fØýj·\u001eê¥,ÄU{Ñj\u0002À'Úåe\u000f<\u0095iHö\u0019o9Ñ\tÊÃ]e\u0085Øû4\u009dc×Ç\"¢<H¬k:WöÌ\u0084kÎ\u0085T¾\u0091aÄýW»\\ù«eqÈËSmÛó\u0015Ô\u0098\u0016\u0013¥1:Æ¯uBü\u0096÷\u0086É\u007fKXû?¸-ÚB\u00133¨ÜÏ\u009d\u0096®ai|éu0?W\u0089C\u008f#k\u0084ÇÝ2aXq¼\u0084\u001d\u0089~¢=²ý)¸\u009fÁ¨!\u008367oö1ôUd².ýV\u0096\u008aìø\u0098dfËÎ(yï!âL\u0000";
      int var5 = "õÞð-¾Ñ¡DJF\u0092iÓ\u0019¯F§\u009f\u0016º&©éy\u0086¦åR\u0098ÀÃt 9DïQÔsÝÆ\u000f8\u001c\r*G8\u0010îÛ\u0097N¾\u009f[¢Þ\n\u0084\u0015áÆ¿_ôàm\u0012bd/ YaY¬Ôïµä£ÿj£JØ\u00932Â\u0083½$|Yºgv\u0082ÿq\u0089\u0011+XNÆÿq\u001fý©ÐÞºåaZ\u009bF¶V'ÝáÑ|Æ'!Ê\u008ciqÀ¤¯\u000b$1\rKø0êâ\u0007<û°ÒnïÈk\u0019\u009d4zQQôÊ\u009dz\u0006â§PyR½X~rz\u008b\u000e\u0007ª&\rÌâ³4s\u0094¸'~F*X\u007fá\u0010ã\u009a:Ü\u0006\n¢\u0090;XZ4Ì¡¼\u0091!\u0084¨ª´åv\u0087u\tH\u009dD?V&\u001c\u0019ÆqÄú6E¬`+f\u0006ôE\u000b`Ä\u001c=\u001fù\u0018\u0000\u0002\u008asü¶½ÊÁ7ú\r\u0005_G©\u0010dE»\u0014B±ú\u009b5Ü«\u009d\u0096Ý\u0006ñS¡ÖÛY\u009a\u00adQ,n\u0095\u0019@u7ºï¿®Ý]Â×ÊÄ&té4²ÓìÄ\u009f\u009e\u0007\u009aÁ\n}C\u008e\u0097§\u001e\u001f\u0012ó\u008a\u0010\u0086yÁ\n|z|\u0091{±aÁîpâã\u0017\u0097\u009a¥Á£\u0090.0n+¢n\u001e\u0095\u000b+.\f¯mDzâ;jÀ¥òÃ\u009e¨G¦WÔ\u0080\u001d,*irn1i\të²HÂ\u008d;ä\u000fè®2\u0086òc\u0004ý©\u009b\tü\u0013\u0088§Üµ~ÉV;!\u0006\u0002`Øv)6©\u0093\u001bõÿôS2\u00adÚë(\u0006`²F;\u00003\nþ7,\b=\u0006\u0013§Lºò\u008fí\u0092\u0017;*íßj>6©*á\u008a\u0003úE7\u0011q1\u0011ü÷\fØýj·\u001eê¥,ÄU{Ñj\u0002À'Úåe\u000f<\u0095iHö\u0019o9Ñ\tÊÃ]e\u0085Øû4\u009dc×Ç\"¢<H¬k:WöÌ\u0084kÎ\u0085T¾\u0091aÄýW»\\ù«eqÈËSmÛó\u0015Ô\u0098\u0016\u0013¥1:Æ¯uBü\u0096÷\u0086É\u007fKXû?¸-ÚB\u00133¨ÜÏ\u009d\u0096®ai|éu0?W\u0089C\u008f#k\u0084ÇÝ2aXq¼\u0084\u001d\u0089~¢=²ý)¸\u009fÁ¨!\u008367oö1ôUd².ýV\u0096\u008aìø\u0098dfËÎ(yï!âL\u0000"
         .length();
      int var2 = 0;
      label44:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
         long var10002 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var14 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var14;
                  if (var2 >= var5) {
                     arr2 = var6;
                     arr3 = new Integer[85];
                     floatVal7 = Float.NaN;
                     floatVal8 = Float.NaN;
                     floatVal9 = 520.0F;
                     floatVal10 = 330.0F;
                     field1 = ScreenEnum1.field1;
                     field2 = Category.field1;
                     map1 = new HashMap<>();
                     set1 = new HashSet<>();
                     int[] var9 = new int[fn8(14930, 944020955051376192L)];
                     var9[0] = -1;
                     var9[1] = -42386;
                     var9[2] = -26052;
                     var9[3] = -8090;
                     var9[4] = -8519768;
                     var9[5] = -9443329;
                     var9[6] = -9798401;
                     var9[7] = -5010689;
                     var9[8] = -29992;
                     arr1 = var9;
                     break label44;
                  }
                  break;
               default:
                  var10000[var10001] = var14;
                  if (var2 < var5) {
                     continue label44;
                  }

                  var4 = "\u008cÃÆ\u001b¢nÆÔs[í\t\u0013âÖ0";
                  var5 = "\u008cÃÆ\u001b¢nÆÔs[í\t\u0013âÖ0".length();
                  var2 = 0;
            }

            int var11 = var2;
            var2 += 8;
            var7 = var4.substring(var11, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
            var10002 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var10003 = 0;
         }
      }
   }

   private static int fn8(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1073;
      if (arr3[var3] == null) {
         arr3[var3] = (int)(arr2[var3] ^ var1);
      }

      return arr3[var3];
   }
}
