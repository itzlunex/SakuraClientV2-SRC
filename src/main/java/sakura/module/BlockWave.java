package sakura.module;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_2464;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3620;
import net.minecraft.class_746;
import net.minecraft.class_761;
import net.minecraft.class_2338.class_2339;
import org.joml.Quaternionf;
import sakura.core.Category;
import sakura.core.CoreHelper104;
import sakura.core.CoreHelper27;
import sakura.core.CoreHelper60;
import sakura.core.CoreHelper97;
import sakura.event.ColorSetting;
import sakura.event.EventHelper1;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.EventHelper4;
import sakura.event.EventHelper5;
import sakura.event.NumberSetting;
import sakura.event.StringListSetting;
import sakura.net.NetEnum1;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper2;
import sakura.util.UtilHelper3;
import sakura.util.UtilHelper3_2;
import sakura.util.UtilHelper5;
import sakura.util.UtilHelper6;

public class BlockWave extends ModuleHelper69 {
   private static final String[] arr1 = new String[]{
      "Ventura", "Ripple", "Earthquake", "Galaxy Spiral", "Crystal Star", "Hologram", "Tsunami", "Tetris", "Minimal", "Volcano", "Pillars", "Aftershock"
   };
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Preset", "Ventura", arr1));
   private final EventHelper5 field2 = this.fn1(new EventHelper5("Apply Preset", this::fn74));
   private final EventHelper5 field3 = this.fn1(new EventHelper5("Preview Wave", this::fn121));
   private final EventHelper1 field4 = this.fn1(new EventHelper1("Wave Key"));
   private final EventHelper4 field5 = this.fn1(new EventHelper4("Triggers"));
   private final StringListSetting field6 = this.field5
      .fn8(new StringListSetting("Events", List.of("Jump", "Land", "Hit", "Crit", "Kill", "Sneak", "Sprint", "Walk", "Idle"), "Jump", "Hit"));
   private final NumberSetting field7 = this.field5.fn8(new NumberSetting("Min Fall", 1.0, 0.0, 8.0, 0.5, " b"));
   private final EventHelper2 field8 = this.field5.fn8(new EventHelper2("Bigger On High Fall", true));
   private final NumberSetting field9;
   private final NumberSetting field10;
   private final NumberSetting field11;
   private final EventHelper2 field12;
   private final EventHelper4 field13;
   private final EventHelper3 field14;
   private final NumberSetting field15;
   private final NumberSetting field16;
   private final NumberSetting field17;
   private final NumberSetting field18;
   private final NumberSetting field19;
   private final NumberSetting field20;
   private final EventHelper2 field21;
   private final EventHelper2 field22;
   private final EventHelper4 field23;
   private final EventHelper3 field24;
   private final EventHelper3 field25;
   private final NumberSetting field26;
   private final NumberSetting field27;
   private final NumberSetting field28;
   private final NumberSetting field29;
   private final NumberSetting field30;
   private final EventHelper3 field31;
   private final NumberSetting field32;
   private final EventHelper4 field33;
   private final EventHelper3 field34;
   private final EventHelper2 field35;
   private final EventHelper3 field36;
   private final ColorSetting field37;
   private final ColorSetting field38;
   private final EventHelper2 field39;
   private final NumberSetting field40;
   private final NumberSetting field41;
   private final NumberSetting field42;
   private final EventHelper2 field43;
   private final EventHelper2 field44;
   private final EventHelper4 field45;
   private final EventHelper2 field46;
   private final EventHelper2 field47;
   private final NumberSetting field48;
   private final EventHelper2 field49;
   private final EventHelper2 field50;
   private final EventHelper3 field51;
   private final NumberSetting field52;
   private final EventHelper3 field53;
   private final NumberSetting field54;
   private final NumberSetting field55;
   private final List<CoreHelper27> list1;
   private final List<CoreHelper60> list2;
   private final Map<Integer, Boolean> map1;
   private final Map<Integer, Boolean> map2;
   private final Map<Integer, Boolean> map3;
   private final Random field56;
   private double doubleVal1;
   private double doubleVal2;
   private double doubleVal3;
   private double doubleVal4;
   private double doubleVal5;

   public BlockWave() {
      super("Block Wave", "Animated ground waves with presets, real blocks and detailed controls", Category.field1, SubCategory.field24);
      Module[] var10000 = Category.fn120();
      this.field9 = this.field5.fn8(new NumberSetting("Walk Every", 4.0, 1.0, 16.0, 0.5, " b"));
      this.field10 = this.field5.fn8(new NumberSetting("Idle Every", 2.5, 0.5, 10.0, 0.5, "s"));
      this.field11 = this.field5.fn8(new NumberSetting("Cooldown", 0.15, 0.0, 3.0, 0.05, "s"));
      this.field12 = this.field5.fn8(new EventHelper2("Other Players", false));
      this.field13 = this.fn1(new EventHelper4("Shape"));
      this.field14 = this.field13
         .fn8(new EventHelper3("Pattern", "Circle", "Circle", "Square", "Diamond", "Ring", "Cross", "Star", "Spiral", "Line", "Checker", "Random"));
      this.field15 = this.field13.fn8(new NumberSetting("Radius", 3.5, 1.0, 14.0, 0.5));
      this.field16 = this.field13.fn8(new NumberSetting("Ring Width", 1.5, 0.5, 6.0, 0.5));
      this.field17 = this.field13.fn8(new NumberSetting("Line Width", 1.0, 0.0, 4.0, 1.0));
      this.field18 = this.field13.fn8(new NumberSetting("Arms", 5.0, 1.0, 8.0, 1.0));
      this.field19 = this.field13.fn8(new NumberSetting("Block Size", 0.96, 0.2, 1.0, 0.02));
      Module[] var1 = var10000;
      this.field20 = this.field13.fn8(new NumberSetting("Height Variation", 0.0, 0.0, 1.0, 0.05));
      this.field21 = this.field13.fn8(new EventHelper2("Skip Center", false));
      this.field22 = this.field13.fn8(new EventHelper2("Follow Terrain", true));
      this.field23 = this.fn1(new EventHelper4("Animation"));
      this.field24 = this.field23
         .fn8(new EventHelper3("Motion", "Rise", "Rise", "Pop", "Bounce", "Elastic", "Float", "Launch", "Pillar", "Flip", "Spin", "Pulse"));
      this.field25 = this.field23.fn8(new EventHelper3("Exit", "Fade", "Fade", "Shrink", "Sink", "Burst"));
      this.field26 = this.field23.fn8(new NumberSetting("Height", 0.55, 0.05, 3.0, 0.05));
      this.field27 = this.field23.fn8(new NumberSetting("Wave Speed", 1.0, 0.2, 5.0, 0.1, "x"));
      this.field28 = this.field23.fn8(new NumberSetting("Block Time", 0.7, 0.15, 3.0, 0.05, "s"));
      this.field29 = this.field23.fn8(new NumberSetting("Randomness", 0.0, 0.0, 1.0, 0.05));
      this.field30 = this.field23.fn8(new NumberSetting("Edge Falloff", 0.45, 0.0, 1.0, 0.05));
      this.field31 = this.field23.fn8(new EventHelper3("Direction", "Outward", "Outward", "Inward", "All At Once"));
      this.field32 = this.field23.fn8(new NumberSetting("Repeats", 1.0, 1.0, 5.0, 1.0));
      this.field33 = this.fn1(new EventHelper4("Look"));
      this.field34 = this.field33.fn8(new EventHelper3("Style", "Glass", "Glass", "Solid", "Real Blocks", "Wireframe", "Neon", "Hologram"));
      this.field35 = this.field33.fn8(new EventHelper2("Glow Outline", true));
      this.field36 = this.field33.fn8(new EventHelper3("Colors", "Theme", "Theme", "Gradient", "Block", "Height", "Distance Rainbow", "Random"));
      this.field37 = this.field33.fn8(new ColorSetting("Color", -4608513, true));
      this.field38 = this.field33.fn8(new ColorSetting("Outer Color", -9447681, false));
      this.field39 = this.field33.fn8(new EventHelper2("Color Over Time", false));
      this.field40 = this.field33.fn8(new NumberSetting("Opacity", 0.55, 0.05, 1.0, 0.05));
      this.field41 = this.field33.fn8(new NumberSetting("Edge Width", 0.06, 0.0, 0.2, 0.01));
      this.field42 = this.field33.fn8(new NumberSetting("Top Brightness", 0.25, 0.0, 1.0, 0.05));
      this.field43 = this.field33.fn8(new EventHelper2("Top Glow", false));
      this.field44 = this.field33.fn8(new EventHelper2("Glass Shine", true));
      this.field45 = this.fn1(new EventHelper4("Extras"));
      this.field46 = this.field45.fn8(new EventHelper2("Shockwave Ring", true));
      this.field47 = this.field45.fn8(new EventHelper2("Center Flash", false));
      this.field48 = this.field45.fn8(new NumberSetting("Camera Shake", 0.0, 0.0, 1.0, 0.05));
      this.field49 = this.field45.fn8(new EventHelper2("Dust", false));
      this.field50 = this.field45.fn8(new EventHelper2("Particles", false));
      this.field51 = this.field45.fn8(new EventHelper3("Particle", "Sparkles", "Sparkles", "Stars", "Hearts", "Cubes", "Petals"));
      this.field52 = this.field45.fn8(new NumberSetting("Particle Chance", 0.35, 0.05, 1.0, 0.05));
      this.field53 = this.field45.fn8(new EventHelper3("Sound", "None", "None", "Chime", "Resonate", "Glass", "Bass", "Thump", "Pop"));
      this.field54 = this.field45.fn8(new NumberSetting("Volume", 0.5, 0.05, 1.0, 0.05));
      this.field55 = this.field45.fn8(new NumberSetting("Max Waves", 12.0, 1.0, 30.0, 1.0));
      this.list1 = new ArrayList<>();
      this.list2 = new ArrayList<>();
      this.map1 = new HashMap<>();
      this.map2 = new HashMap<>();
      this.map3 = new HashMap<>();
      this.field56 = new Random();
      this.doubleVal1 = -10.0;
      this.doubleVal3 = Double.NaN;
      this.field7.fn1(() -> this.field6.fn96("Land"));
      this.field8.fn1(() -> this.field6.fn96("Land"));
      this.field9.fn1(() -> this.field6.fn96("Walk"));
      this.field10.fn1(() -> this.field6.fn96("Idle"));
      this.field16.fn1(() -> this.field14.fn98("Ring"));
      this.field17.fn1(() -> {
         Module[] var1x = Category.fn120();
         boolean var10000x = this.field14.fn98("Cross");
         if (var1x != null) {
            if (!var10000x) {
               var10000x = this.field14.fn98("Line");
               if (var1x == null) {
                  return var10000x;
               }

               if (!var10000x) {
                  var10000x = this.field14.fn98("Star");
                  if (var1x == null) {
                     return var10000x;
                  }

                  if (!var10000x) {
                     return false;
                  }
               }
            }

            var10000x = true;
         }

         return var10000x;
      });
      this.field18.fn1(() -> {
         Module[] var1x = Category.fn120();
         boolean var10000x = this.field14.fn98("Spiral");
         if (var1x != null) {
            if (!var10000x) {
               var10000x = this.field14.fn98("Star");
               if (var1x == null) {
                  return var10000x;
               }

               if (!var10000x) {
                  return false;
               }
            }

            var10000x = true;
         }

         return var10000x;
      });
      this.field35.fn1(() -> this.field34.fn98("Real Blocks"));
      this.field38.fn1(() -> {
         Module[] var1x = Category.fn120();
         boolean var10000x = this.field36.fn98("Gradient");
         if (var1x != null) {
            if (!var10000x) {
               var10000x = this.field36.fn98("Height");
               if (var1x == null) {
                  return var10000x;
               }

               if (!var10000x) {
                  var10000x = this.field39.fn705();
                  if (var1x == null) {
                     return var10000x;
                  }

                  if (!var10000x) {
                     return false;
                  }
               }
            }

            var10000x = true;
         }

         return var10000x;
      });
      this.field40.fn1(() -> {
         Module[] var1x = Category.fn120();
         boolean var10000x = this.field34.fn98("Real Blocks");
         if (var1x != null) {
            var10000x = !var10000x;
         }

         return var10000x;
      });
      this.field42.fn1(() -> {
         Module[] var1x = Category.fn120();
         boolean var10000x = this.field34.fn98("Glass");
         if (var1x != null) {
            if (!var10000x) {
               var10000x = this.field34.fn98("Solid");
               if (var1x == null) {
                  return var10000x;
               }

               if (!var10000x) {
                  return false;
               }
            }

            var10000x = true;
         }

         return var10000x;
      });
      this.field51.fn1(this.field50::fn705);
      this.field52.fn1(this.field50::fn705);
      this.field54.fn1(() -> {
         Module[] var1x = Category.fn120();
         boolean var10000x = this.field53.fn98("None");
         if (var1x != null) {
            var10000x = !var10000x;
         }

         return var10000x;
      });
      this.field44.fn1(() -> {
         Module[] var1x = Category.fn120();
         boolean var10000x = this.field34.fn98("Glass");
         if (var1x != null) {
            if (!var10000x) {
               var10000x = this.field34.fn98("Solid");
               if (var1x == null) {
                  return var10000x;
               }

               if (!var10000x) {
                  return false;
               }
            }

            var10000x = true;
         }

         return var10000x;
      });
      UtilHelper2.fn1((Consumer<class_1309>)(var1x -> {
         BlockWave var3;
         label24: {
            Module[] var2 = Category.fn120();
            boolean var10000x = this.fn273();
            if (var2 != null) {
               if (!var10000x) {
                  return;
               }

               var3 = this;
               if (var2 == null) {
                  break label24;
               }

               var10000x = this.field6.fn96("Kill");
            }

            if (!var10000x) {
               return;
            }

            var3 = this;
         }

         var3.fn1(var1x.method_23317(), var1x.method_23318(), var1x.method_23321(), 1.4F, 0.0, 1.0, true);
      }));
      if (var1 == null) {
         Module.fn2(new int[3]);
      }
   }

   @Override
   public String fn84() {
      Module[] var1 = Category.fn120();
      Object var10000 = this.field34;
      if (var1 != null) {
         if (this.field34.fn98("Real Blocks")) {
            return "Real " + this.field14.fn724();
         }

         var10000 = this.field14.fn724();
      }

      return (String)var10000;
   }

   @Override
   public void fn76() {
      this.list1.clear();
      this.list2.clear();
      this.map1.clear();
      this.map2.clear();
      this.map3.clear();
   }

   private void fn74() {
      Module[] var1;
      int var4;
      this.field13.fn704();
      Module[] var10000 = Category.fn120();
      this.field23.fn704();
      this.field33.fn704();
      var1 = var10000;
      this.field45.fn704();
      String var2 = this.field1.fn724();
      byte var3 = -1;
      var4 = var2.hashCode();
      label125:
      if (var1 != null) {
         switch (var4) {
            case -1846959536:
               var4 = ((var2.equals("Ripple")) ? 1 : 0);
               if (var1 == null) {
                  break label125;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 0;
               if (var1 != null) {
                  break;
               }
            case -130454803:
               var4 = ((var2.equals("Earthquake")) ? 1 : 0);
               if (var1 == null) {
                  break label125;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 1;
               if (var1 != null) {
                  break;
               }
            case 993876481:
               var4 = ((var2.equals("Galaxy Spiral")) ? 1 : 0);
               if (var1 == null) {
                  break label125;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 2;
               if (var1 != null) {
                  break;
               }
            case 977587516:
               var4 = ((var2.equals("Crystal Star")) ? 1 : 0);
               if (var1 == null) {
                  break label125;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 3;
               if (var1 != null) {
                  break;
               }
            case -440373695:
               var4 = ((var2.equals("Hologram")) ? 1 : 0);
               if (var1 == null) {
                  break label125;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 4;
               if (var1 != null) {
                  break;
               }
            case 644675909:
               var4 = ((var2.equals("Tsunami")) ? 1 : 0);
               if (var1 == null) {
                  break label125;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 5;
               if (var1 != null) {
                  break;
               }
            case -1793274311:
               var4 = ((var2.equals("Tetris")) ? 1 : 0);
               if (var1 == null) {
                  break label125;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 6;
               if (var1 != null) {
                  break;
               }
            case -1565776511:
               var4 = ((var2.equals("Minimal")) ? 1 : 0);
               if (var1 == null) {
                  break label125;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 7;
               if (var1 != null) {
                  break;
               }
            case -1998439982:
               var4 = ((var2.equals("Volcano")) ? 1 : 0);
               if (var1 == null) {
                  break label125;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 8;
               if (var1 != null) {
                  break;
               }
            case 1094965865:
               var4 = ((var2.equals("Pillars")) ? 1 : 0);
               if (var1 == null) {
                  break label125;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 9;
               if (var1 != null) {
                  break;
               }
            case -740973978:
               var4 = ((var2.equals("Aftershock")) ? 1 : 0);
               if (var1 == null) {
                  break label125;
               }

               if (var4 != 0) {
                  var3 = 10;
               }
         }

         var4 = var3;
      }

      switch (var4) {
         case 0:
            this.field15.fn4(6.0);
            this.field26.fn4(0.3);
            this.field32.fn4(3.0);
            this.field27.fn4(1.4);
            this.field34.fn4("Neon");
            this.field36.fn4("Gradient");
            if (var1 != null) {
               break;
            }
         case 1:
            this.field14.fn4("Random");
            this.field24.fn4("Bounce");
            this.field34.fn4("Real Blocks");
            this.field15.fn4(4.5);
            this.field26.fn4(0.6);
            this.field20.fn4(0.5);
            this.field29.fn4(0.3);
            this.field53.fn4("Thump");
            this.field46.fn4(false);
            if (var1 != null) {
               break;
            }
         case 2:
            this.field14.fn4("Spiral");
            this.field24.fn4("Flip");
            this.field34.fn4("Neon");
            this.field36.fn4("Distance Rainbow");
            this.field15.fn4(6.0);
            this.field50.fn4(true);
            if (var1 != null) {
               break;
            }
         case 3:
            this.field14.fn4("Star");
            this.field24.fn4("Pop");
            this.field34.fn4("Glass");
            this.field36.fn4("Gradient");
            this.field26.fn4(1.2);
            this.field50.fn4(true);
            this.field51.fn4("Stars");
            this.field53.fn4("Chime");
            if (var1 != null) {
               break;
            }
         case 4:
            this.field14.fn4("Square");
            this.field24.fn4("Pulse");
            this.field34.fn4("Hologram");
            this.field15.fn4(5.0);
            this.field43.fn4(true);
            if (var1 != null) {
               break;
            }
         case 5:
            this.field14.fn4("Line");
            this.field24.fn4("Launch");
            this.field34.fn4("Solid");
            this.field36.fn4("Height");
            this.field15.fn4(5.0);
            this.field27.fn4(1.6);
            this.field17.fn4(2.0);
            if (var1 != null) {
               break;
            }
         case 6:
            this.field14.fn4("Checker");
            this.field24.fn4("Pop");
            this.field34.fn4("Solid");
            this.field36.fn4("Random");
            this.field19.fn4(0.9);
            this.field15.fn4(4.0);
            this.field53.fn4("Pop");
            if (var1 != null) {
               break;
            }
         case 7:
            this.field14.fn4("Ring");
            this.field34.fn4("Wireframe");
            this.field16.fn4(1.0);
            this.field26.fn4(0.3);
            this.field46.fn4(false);
            if (var1 != null) {
               break;
            }
         case 8:
            this.field24.fn4("Launch");
            this.field25.fn4("Burst");
            this.field34.fn4("Real Blocks");
            this.field31.fn4("Inward");
            this.field20.fn4(0.6);
            this.field36.fn4("Block");
            this.field50.fn4(true);
            this.field51.fn4("Cubes");
            this.field53.fn4("Resonate");
            if (var1 != null) {
               break;
            }
         case 9:
            this.field24.fn4("Pillar");
            this.field34.fn4("Glass");
            this.field36.fn4("Height");
            this.field14.fn4("Circle");
            this.field26.fn4(0.9);
            this.field20.fn4(0.7);
            this.field15.fn4(4.0);
            this.field43.fn4(true);
            if (var1 != null) {
               break;
            }
         case 10:
            this.field34.fn4("Real Blocks");
            this.field24.fn4("Bounce");
            this.field14.fn4("Circle");
            this.field15.fn4(6.0);
            this.field32.fn4(2.0);
            this.field26.fn4(0.45);
            this.field48.fn4(0.45);
            this.field49.fn4(true);
            this.field53.fn4("Thump");
      }

      this.fn121();
   }

   private void fn121() {
      Module[] var1 = Category.fn120();
      class_746 var10000 = mcObj1.field_1724;
      if (var1 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1.field_1724;
      }

      double var2 = Math.toRadians(var10000.method_36454());
      this.fn1(
         mcObj1.field_1724.method_23317(), mcObj1.field_1724.method_23318(), mcObj1.field_1724.method_23321(), 1.0F, -Math.sin(var2), Math.cos(var2), true
      );
   }

   @Override
   public void fn20(int var1) {
      Module[] var2 = Category.fn120();
      int var10000 = this.field4.fn701();
      if (var2 != null) {
         if (var10000 < 0) {
            return;
         }

         var10000 = var1;
      }

      if (var10000 == this.field4.fn701()) {
         this.fn121();
      }
   }

   @Override
   public void fn75() {
      BlockWave var28 = null;
      boolean var21 = false;
      java.util.List var30 = null;
      Boolean var23 = null;
      Boolean var25 = null;
      boolean var29 = false;
      Module[] var1 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var1 != null) {
         if (mcObj1.field_1687 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      if (var1 != null) {
         if (var10000.field_1724 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      for (class_1657 var3 : var10000.field_1687.method_18456()) {
         if (var1 == null) {
            return;
         }

         label291: {
            label271: {
               class_1657 var20 = var3;
               if (var1 != null) {
                  if (var3 != mcObj1.field_1724) {
                     var21 = this.field12.fn705();
                     if (var1 != null) {
                        if (!(var21 )) {
                           break label291;
                        }

                        double var31;
                        var21 = (((var31 = var3.method_5858(mcObj1.field_1724) - 2304.0) == 0.0 ? 0 : (var31 < 0.0 ? -1 : 1)) != 0);
                     }

                     if (var1 == null) {
                        break label271;
                     }

                     if (((var21 ? 1 : 0)) > 0) {
                        break label291;
                     }
                  }

                  var20 = var3;
               }

               var21 = var20.method_7325();
            }

            if (var1 != null) {
               if (var21 ) {
                  break label291;
               }

               var21 = var3.method_24828();
            }

            int var4;
            double var6;
            double var8;
            label252: {
               label293: {
                  var4 = ((var21) ? 1 : 0);
                  Boolean var5 = this.map1.put(var3.method_5628(), Boolean.valueOf(var4 != 0));
                  var6 = -Math.sin(Math.toRadians(var3.method_36454()));
                  var8 = Math.cos(Math.toRadians(var3.method_36454()));
                  Boolean var22 = var5;
                  if (var1 != null) {
                     if (var5 == null) {
                        break label293;
                     }

                     var22 = var5;
                  }

                  var23 = var22;
                  label245:
                  if (var1 != null) {
                     if (var23 ) {
                        var23 = ((var4) != 0);
                        if (var1 == null) {
                           break label245;
                        }

                        if (var4 == 0) {
                           double var32;
                           var23 = (((var32 = var3.method_18798().field_1351 - 0.1) == 0.0 ? 0 : (var32 < 0.0 ? -1 : 1)) != 0);
                           if (var1 == null) {
                              break label245;
                           }

                           if (((var23 ? 1 : 0)) > 0) {
                              var23 = this.field6.fn96("Jump");
                              if (var1 == null) {
                                 break label245;
                              }

                              if (var23 ) {
                                 this.fn1(var3.method_23317(), var3.method_23318(), var3.method_23321(), 1.0F, var6, var8, false);
                                 if (var1 != null) {
                                    break label293;
                                 }
                              }
                           }
                        }
                     }

                     var23 = var5;
                  }

                  if (var1 == null) {
                     break label252;
                  }

                  if (!(var23 )) {
                     var23 = ((var4) != 0);
                     if (var1 == null) {
                        break label252;
                     }

                     if (var4 != 0) {
                        var23 = this.field6.fn96("Land");
                        if (var1 == null) {
                           break label252;
                        }

                        if (var23 ) {
                           double var33;
                           var23 = (((var33 = var3.field_6017 - this.field7.fn718()) == 0.0 ? 0 : (var33 < 0.0 ? -1 : 1)) != 0);
                           if (var1 == null) {
                              break label252;
                           }

                           if (((var23 ? 1 : 0)) >= 0) {
                              float var10 = this.field8.fn705() ? (float)Math.max(0.8, Math.min(2.2, 0.7 + var3.field_6017 / 6.0)) : 1.0F;
                              this.fn1(var3.method_23317(), var3.method_23318(), var3.method_23321(), var10, var6, var8, false);
                           }
                        }
                     }
                  }
               }

               var23 = var3.method_5715();
            }

            label217: {
               label294: {
                  int var18 = ((((var23) ? 1 : 0)));
                  Boolean var11 = this.map2.put(var3.method_5628(), Boolean.valueOf(var18 != 0));
                  Boolean var24 = var11;
                  if (var1 != null) {
                     if (var11 == null) {
                        break label294;
                     }

                     var24 = var11;
                  }

                  var25 = var24;
                  if (var1 == null) {
                     break label217;
                  }

                  if (!(var25 )) {
                     var25 = ((var18) != 0);
                     if (var1 == null) {
                        break label217;
                     }

                     if (var18 != 0) {
                        var25 = ((var4) != 0);
                        if (var1 == null) {
                           break label217;
                        }

                        if (var4 != 0) {
                           var25 = this.field6.fn96("Sneak");
                           if (var1 == null) {
                              break label217;
                           }

                           if (var25 ) {
                              this.fn1(var3.method_23317(), var3.method_23318(), var3.method_23321(), 1.0F, var6, var8, false);
                           }
                        }
                     }
                  }
               }

               var25 = var3.method_5624();
            }

            int var12 = ((((var25) ? 1 : 0)));
            Boolean var13 = this.map3.put(var3.method_5628(), Boolean.valueOf(var12 != 0));
            Boolean var26 = var13;
            if (var1 != null) {
               if (var13 == null) {
                  break label291;
               }

               var26 = var13;
            }

            int var27 = ((((var26) ? 1 : 0)));
            if (var1 != null) {
               if (var27 != 0) {
                  break label291;
               }

               var27 = var12;
            }

            if (var1 != null) {
               if (var27 == 0) {
                  break label291;
               }

               var27 = var4;
            }

            label295: {
               if (var1 != null) {
                  if (var27 == 0) {
                     break label291;
                  }

                  var28 = this;
                  if (var1 == null) {
                     break label295;
                  }

                  var27 = ((this.field6.fn96("Sprint")) ? 1 : 0);
               }

               if (var27 == 0) {
                  break label291;
               }

               var28 = this;
            }

            var28.fn1(var3.method_23317(), var3.method_23318(), var3.method_23321(), 0.9F, var6, var8, false);
         }

         if (var1 == null) {
            break;
         }
      }

      label297: {
         double var14 = mcObj1.field_1724.method_23317();
         double var15 = mcObj1.field_1724.method_23321();
         var29 = Double.isNaN(this.doubleVal3);
         label165:
         if (var1 != null) {
            label163:
            if (!var29) {
               double var16;
               var16 = Math.hypot(var14 - this.doubleVal3, var15 - this.doubleVal4);
               double var34;
               var29 = (((var34 = var16 - 3.0) == 0.0 ? 0 : (var34 < 0.0 ? -1 : 1)) != 0);
               label160:
               if (var1 != null) {
                  if (((var29 ? 1 : 0)) < 0) {
                     var29 = mcObj1.field_1724.method_24828();
                     if (var1 == null) {
                        break label160;
                     }

                     if (var29) {
                        this.doubleVal2 += var16;
                     }
                  }

                  var29 = this.field6.fn96("Walk");
               }

               label152:
               if (var1 != null) {
                  if (var29) {
                     double var35;
                     var29 = (((var35 = this.doubleVal2 - this.field9.fn718()) == 0.0 ? 0 : (var35 < 0.0 ? -1 : 1)) != 0);
                     if (var1 == null) {
                        break label152;
                     }

                     if (((var29 ? 1 : 0)) >= 0) {
                        this.doubleVal2 = 0.0;
                        double var17 = -Math.sin(Math.toRadians(mcObj1.field_1724.method_36454()));
                        double var19 = Math.cos(Math.toRadians(mcObj1.field_1724.method_36454()));
                        this.fn1(var14, mcObj1.field_1724.method_23318(), var15, 0.8F, var17, var19, false);
                     }
                  }

                  double var36;
                  var29 = (((var36 = var16 - 0.01) == 0.0 ? 0 : (var36 < 0.0 ? -1 : 1)) != 0);
               }

               label302: {
                  if (var1 != null) {
                     if (((var29 ? 1 : 0)) >= 0) {
                        break label302;
                     }

                     var29 = mcObj1.field_1724.method_24828();
                  }

                  if (var1 != null) {
                     if (!var29) {
                        break label302;
                     }

                     this.doubleVal5 += 0.05;
                     var29 = this.field6.fn96("Idle");
                  }

                  if (var1 == null) {
                     break label165;
                  }

                  if (!var29) {
                     break label163;
                  }

                  double var37;
                  var29 = (((var37 = this.doubleVal5 - this.field10.fn718()) == 0.0 ? 0 : (var37 < 0.0 ? -1 : 1)) != 0);
                  if (var1 == null) {
                     break label165;
                  }

                  if (((var29 ? 1 : 0)) < 0) {
                     break label163;
                  }

                  this.doubleVal5 = 0.0;
                  this.fn1(var14, mcObj1.field_1724.method_23318(), var15, 0.9F, 0.0, 1.0, true);
                  if (var1 != null) {
                     break label163;
                  }
               }

               this.doubleVal5 = 0.0;
            }

            this.doubleVal3 = var14;
            this.doubleVal4 = var15;
            if (this.map1.size() <= 256) {
               return;
            }

            this.map1.clear();
            this.map2.clear();
            this.map3.clear();
            return;
         }

         if (this.map1.size() <= 256) {
            return;
         }

         this.map1.clear();
         this.map2.clear();
      }

      this.map3.clear();
   }

   @Override
   public void fn3(class_1297 var1) {
      BlockWave var12 = null;
      int var10 = 0;
      int var11 = 0;
      Module[] var2 = Category.fn120();
      class_746 var10000 = mcObj1.field_1724;
      if (var2 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1.field_1724;
      }

      label67: {
         label76: {
            double var13;
            var10 = (var13 = var10000.field_6017 - 0.0) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
            if (var2 != null) {
               if (var10 <= 0) {
                  break label76;
               }

               var10 = ((mcObj1.field_1724.method_24828()) ? 1 : 0);
            }

            if (var2 != null) {
               if (var10 != 0) {
                  break label76;
               }

               var10 = ((mcObj1.field_1724.method_6101()) ? 1 : 0);
            }

            if (var2 != null) {
               if (var10 != 0) {
                  break label76;
               }

               var10 = ((mcObj1.field_1724.method_5799()) ? 1 : 0);
            }

            if (var2 == null) {
               break label67;
            }

            if (var10 == 0) {
               var10 = 1;
               break label67;
            }
         }

         var10 = 0;
      }

      double var4;
      double var6;
      double var8;
      label77: {
         int var3 = var10;
         var4 = var1.method_23317() - mcObj1.field_1724.method_23317();
         var6 = var1.method_23321() - mcObj1.field_1724.method_23321();
         var8 = Math.max(1.0E-6, Math.hypot(var4, var6));
         var11 = var3;
         label45:
         if (var2 != null) {
            if (var3 != 0) {
               var11 = ((this.field6.fn96("Crit")) ? 1 : 0);
               if (var2 == null) {
                  break label45;
               }

               if (var11 != 0) {
                  this.fn1(var1.method_23317(), var1.method_23318(), var1.method_23321(), 1.3F, var4 / var8, var6 / var8, true);
                  if (var2 != null) {
                     return;
                  }
               }
            }

            var12 = this;
            if (var2 == null) {
               break label77;
            }

            var11 = ((this.field6.fn96("Hit")) ? 1 : 0);
         }

         if (var11 == 0) {
            return;
         }

         var12 = this;
      }

      var12.fn1(var1.method_23317(), var1.method_23318(), var1.method_23321(), 1.0F, var4 / var8, var6 / var8, false);
   }

   private float fn1(double var1, double var3, float var5, double var6, double var8, float var10) {
      Module[] var11;
      double var12;
      double var14;
      int var16;
      int var37;
      var12 = Math.abs(var1);
      var14 = Math.abs(var3);
      Module[] var10000 = Category.fn120();
      var16 = this.field17.fn719();
      String var17 = this.field14.fn724();
      var11 = var10000;
      int var18 = -1;
      var37 = var17.hashCode();
      label156:
      if (var11 != null) {
         switch (var37) {
            case -1810807491:
               var37 = ((var17.equals("Square")) ? 1 : 0);
               if (var11 == null) {
                  break label156;
               }

               if (var37 == 0) {
                  break;
               }

               var18 = 0;
               if (var11 != null) {
                  break;
               }
            case -975259340:
               var37 = ((var17.equals("Diamond")) ? 1 : 0);
               if (var11 == null) {
                  break label156;
               }

               if (var37 == 0) {
                  break;
               }

               var18 = 1;
               if (var11 != null) {
                  break;
               }
            case 2547280:
               var37 = ((var17.equals("Ring")) ? 1 : 0);
               if (var11 == null) {
                  break label156;
               }

               if (var37 == 0) {
                  break;
               }

               var18 = 2;
               if (var11 != null) {
                  break;
               }
            case 65382432:
               var37 = ((var17.equals("Cross")) ? 1 : 0);
               if (var11 == null) {
                  break label156;
               }

               if (var37 == 0) {
                  break;
               }

               var18 = 3;
               if (var11 != null) {
                  break;
               }
            case 2587250:
               var37 = ((var17.equals("Star")) ? 1 : 0);
               if (var11 == null) {
                  break label156;
               }

               if (var37 == 0) {
                  break;
               }

               var18 = 4;
               if (var11 != null) {
                  break;
               }
            case -1812072687:
               var37 = ((var17.equals("Spiral")) ? 1 : 0);
               if (var11 == null) {
                  break label156;
               }

               if (var37 == 0) {
                  break;
               }

               var18 = 5;
               if (var11 != null) {
                  break;
               }
            case 2368532:
               var37 = ((var17.equals("Line")) ? 1 : 0);
               if (var11 == null) {
                  break label156;
               }

               if (var37 == 0) {
                  break;
               }

               var18 = 6;
               if (var11 != null) {
                  break;
               }
            case -1854418717:
               var37 = ((var17.equals("Random")) ? 1 : 0);
               if (var11 == null) {
                  break label156;
               }

               if (var37 != 0) {
                  var18 = 7;
               }
         }

         var37 = var18;
      }

      switch (var37) {
         case 0:
            return (float)Math.max(var12, var14);
         case 1:
            float var19 = (float)(var12 + var14);
            float var44 = var19;
            float var47 = var10;
            if (var11 != null) {
               if (!(var19 <= var10)) {
                  return -1.0F;
               }

               var44 = var19;
               var47 = 0.75F;
            }

            return var44 * var47;
         case 2:
            float var43 = var5;
            if (var11 != null) {
               var43 = var5 >= var10 - this.field16.fn718() ? var5 : -1.0F;
            }

            return var43;
         case 3:
            double var41 = var12;
            double var46 = var16 + 0.5;
            if (var11 != null) {
               if (!(var12 <= var46)) {
                  var46 = var16 + 0.5;
                  if (var11 == null) {
                     return (float)Math.max(var14, var46);
                  }

                  if (!(var14 <= var46)) {
                     return -1.0F;
                  }
               }

               var41 = var12;
               var46 = var14;
            }

            return (float)Math.max(var41, var46);
         case 4:
            double var20 = Math.atan2(var3, var1);
            int var22 = this.field18.fn719();
            double var23 = (Math.PI * 2) / var22;
            double var25 = Math.abs((var20 % var23 + var23) % var23 - var23 / 2.0);
            double var27 = Math.sin(var23 / 2.0 - var25) * var5;
            return var27 <= var16 * 0.9 + 0.35 ? var5 : -1.0F;
         case 5:
            double var29 = Math.atan2(var3, var1) + Math.PI;
            double var31 = var29 / (Math.PI * 2) * this.field18.fn719() % 1.0;
            return (float)(var5 * 0.55 + var31 * var10 * 0.9);
         case 6:
            double var33 = var1 * var6 + var3 * var8;
            double var35 = Math.abs(-var1 * var8 + var3 * var6);
            double var48;
            var37 = (var48 = var33 - -0.5) == 0.0 ? 0 : (var48 < 0.0 ? -1 : 1);
            if (var11 != null) {
               if (var37 < 0) {
                  return -1.0F;
               }

               double var49;
               var37 = (var49 = var33 - var10 * 2.0F) == 0.0 ? 0 : (var49 < 0.0 ? -1 : 1);
            }

            if (var11 != null) {
               if (var37 > 0) {
                  return -1.0F;
               }

               double var10001 = var16 + 0.5;
               if (var11 == null) {
                  return (float)Math.max(var35, var10001);
               }

               double var50;
               var37 = (var50 = var35 - var10001) == 0.0 ? 0 : (var50 < 0.0 ? -1 : 1);
            }

            if (var37 <= 0) {
               return (float)Math.max(0.0, var33);
            }

            return -1.0F;
         case 7:
            return this.field56.nextFloat() * var10;
         default:
            return var5;
      }
   }

   private void fn1(double var1, double var3, double var5, float var7, double var8, double var10, boolean var12) {
      BlockWave var49 = null;
      Module[] var13 = Category.fn120();
      if (mcObj1.field_1687 != null) {
         double var14 = UtilHelper1.fn19();
         if (var13 != null) {
            if (!var12 && var14 - this.doubleVal1 < this.field11.fn718()) {
               return;
            }

            this.doubleVal1 = var14;
         }

         CoreHelper27 var16 = new CoreHelper27();
         var16.doubleVal1 = var14;
         var16.doubleVal2 = var1;
         var16.doubleVal3 = var3;
         var16.doubleVal4 = var5;
         var16.floatVal1 = var7;
         float var17 = this.field15.fn718() * (this.field14.fn98("Line") ? 1.0F : Math.min(1.6F, var7));
         int var18 = (byte)((this.field14.fn98("Line")) ? 1 : 0);
         int var19 = (int)Math.ceil(var18 != 0 ? var17 * 2.0F : var17) + 1;
         int var20 = (int)Math.floor(var1);
         int var21 = (int)Math.floor(var5);
         int var22 = (int)Math.floor(var3 + 0.01);
         class_2339 var23 = new class_2339();
         float var24 = 0.0F;
         int var25 = -var19;

         int var47;
         label262: {
            label261:
            while (true) {
               var47 = var25;

               label259:
               while (true) {
                  if (var47 > var19) {
                     break label261;
                  }

                  var47 = -var19;
                  if (var13 == null) {
                     break label262;
                  }

                  int var26 = var47;

                  label256:
                  while (true) {
                     var47 = var26;

                     label254:
                     while (true) {
                        if (var47 > var19) {
                           break label256;
                        }

                        double var27 = var20 + var25 + 0.5 - var1;
                        double var29 = var21 + var26 + 0.5 - var5;
                        float var31 = (float)Math.sqrt(var27 * var27 + var29 * var29);
                        var47 = var18;
                        if (var13 == null) {
                           continue label259;
                        }

                        label251: {
                           label276: {
                              label249:
                              if (var13 != null) {
                                 if (var18 == 0) {
                                    float var55;
                                    var47 = (var55 = var31 - var17) == 0.0F ? 0 : (var55 < 0.0F ? -1 : 1);
                                    if (var13 == null) {
                                       break label249;
                                    }

                                    if (var47 > 0) {
                                       break label276;
                                    }
                                 }

                                 var47 = ((this.field21.fn705()) ? 1 : 0);
                              }

                              label277: {
                                 label239:
                                 if (var13 != null) {
                                    if (var47 != 0) {
                                       float var56;
                                       var47 = (var56 = var31 - 1.2F) == 0.0F ? 0 : (var56 < 0.0F ? -1 : 1);
                                       if (var13 == null) {
                                          break label239;
                                       }

                                       if (var47 < 0) {
                                          break label276;
                                       }
                                    }

                                    var49 = this;
                                    if (var13 == null) {
                                       break label277;
                                    }

                                    var47 = ((this.field14.fn98("Checker")) ? 1 : 0);
                                 }

                                 if (var47 != 0 && (var20 + var25 + var21 + var26 & 1) != 0) {
                                    break label276;
                                 }

                                 var49 = this;
                              }

                              float var32 = var49.fn1(var27, var29, var31, var8, var10, var17);
                              if (var13 == null) {
                                 break label251;
                              }

                              label224:
                              if (!(var32 < 0.0F)) {
                                 double var33;
                                 class_2680 var35;
                                 label222: {
                                    var33 = Double.NaN;
                                    var35 = null;
                                    var47 = ((this.field22.fn705()) ? 1 : 0);
                                    if (var13 != null) {
                                       if (var47 != 0) {
                                          int var36 = 2;

                                          label215: {
                                             class_2680 var37;
                                             while (true) {
                                                if (var36 < -4) {
                                                   break label215;
                                                }

                                                var23.method_10103(var20 + var25, var22 + var36 - 1, var21 + var26);
                                                var37 = mcObj1.field_1687.method_8320(var23);
                                                class_2680 var38 = mcObj1.field_1687.method_8320(var23.method_10084());
                                                if (var13 != null) {
                                                   var47 = ((var37.method_26220(mcObj1.field_1687, var23).method_1110()) ? 1 : 0);
                                                   if (var13 == null) {
                                                      continue label254;
                                                   }

                                                   label211:
                                                   if (var47 == 0) {
                                                      var47 = ((var37.method_26216()) ? 1 : 0);
                                                      if (var13 != null) {
                                                         if (var47 == 0) {
                                                            break label211;
                                                         }

                                                         var47 = ((var38.method_26220(mcObj1.field_1687, var23.method_10084()).method_1110()) ? 1 : 0);
                                                      }

                                                      if (var13 == null) {
                                                         break;
                                                      }

                                                      if (var47 != 0) {
                                                         var47 = var22 + var36;
                                                         break;
                                                      }
                                                   }

                                                   var36--;
                                                }
                                             }

                                             var33 = var47;
                                             var35 = var37;
                                          }

                                          if (Double.isNaN(var33)) {
                                             break label224;
                                          }
                                          break label222;
                                       }

                                       var47 = var22;
                                    }

                                    var33 = var47;
                                    var23.method_10103(var20 + var25, var22 - 1, var21 + var26);
                                    var35 = mcObj1.field_1687.method_8320(var23);
                                 }

                                 CoreHelper97 var44;
                                 int var53;
                                 label191: {
                                    label283: {
                                       var44 = new CoreHelper97();
                                       var44.intVal1 = var20 + var25;
                                       var44.intVal2 = var21 + var26;
                                       var44.doubleVal1 = var33;
                                       var44.floatVal1 = var31;
                                       var44.floatVal3 = this.field56.nextFloat();
                                       var44.floatVal4 = this.field56.nextFloat();
                                       var44.floatVal2 = var32 + this.field29.fn718() * var44.floatVal3 * 2.5F;
                                       var23.method_10103(var44.intVal1, (int)var33 - 1, var44.intVal2);
                                       class_3620 var45 = var35.method_26205(mcObj1.field_1687, var23);
                                       class_3620 var10001 = var45;
                                       if (var13 != null) {
                                          if (var45 == null) {
                                             break label283;
                                          }

                                          var10001 = var45;
                                       }

                                       var53 = var10001.field_16011;
                                       if (var13 == null) {
                                          break label191;
                                       }

                                       if (var10001.field_16011 != 0) {
                                          var53 = 0xFF000000 | var45.field_16011;
                                          break label191;
                                       }
                                    }

                                    var53 = 0;
                                 }

                                 var44.intVal3 = var53;
                                 class_2680 var54 = var35;
                                 if (var13 != null) {
                                    var54 = var35.method_26217() == class_2464.field_11458 ? var35 : null;
                                 }

                                 var44.mcObj1 = var54;
                                 var44.intVal4 = class_761.method_23794(mcObj1.field_1687, var23.method_10084());
                                 double var46 = Math.max(1.0E-6, Math.hypot(var27, var29));
                                 var44.floatVal5 = (float)(var27 / var46);
                                 var44.floatVal6 = (float)(var29 / var46);
                                 var24 = Math.max(var24, var44.floatVal2);
                                 var16.list1.add(var44);
                              }
                           }

                           var26++;
                        }

                        if (var13 == null) {
                           break label256;
                        }
                        break;
                     }
                  }

                  var25++;
                  if (var13 == null) {
                     break label261;
                  }
                  break;
               }
            }

            var47 = ((var16.list1.isEmpty()) ? 1 : 0);
         }

         if (var13 != null) {
            if (var47 != 0) {
               return;
            }

            var16.floatVal2 = var24;
            var47 = ((this.field31.fn98("Inward")) ? 1 : 0);
         }

         label147: {
            label284: {
               if (var13 != null) {
                  if (var47 != 0) {
                     Iterator var41 = var16.list1.iterator();

                     while (true) {
                        if (!var41.hasNext()) {
                           break label284;
                        }

                        CoreHelper97 var43 = (CoreHelper97)var41.next();
                        var43.floatVal2 = var24 - var43.floatVal2;
                        if (var13 == null || var13 == null) {
                           break label284;
                        }
                     }
                  }

                  var47 = ((this.field31.fn98("All At Once")) ? 1 : 0);
               }

               if (var13 == null) {
                  break label147;
               }

               if (var47 != 0) {
                  for (CoreHelper97 var42 : var16.list1) {
                     var42.floatVal2 = this.field29.fn718() * var42.floatVal3 * 2.5F;
                     if (var13 == null) {
                        break label147;
                     }

                     if (var13 == null) {
                        break;
                     }
                  }
               }
            }

            this.list1.add(var16);
         }

         label157: {
            while (this.list1.size() > this.field55.fn719()) {
               this.list1.remove(0);
               if (var13 == null) {
                  break label157;
               }

               if (var13 == null) {
                  break;
               }
            }

            this.fn1(var1, var3, var5, var7);
         }

         if (this.field48.fn718() > 0.0F) {
            class_746 var52 = mcObj1.field_1724;
            if (var13 != null) {
               if (mcObj1.field_1724 == null) {
                  return;
               }

               var52 = mcObj1.field_1724;
            }

            if (var52.method_5649(var1, var3, var5) < 144.0) {
               UtilHelper6.fn11(this.field48.fn718() * var7 * 0.8F);
            }
         }
      }
   }

   private void fn1(double var1, double var3, double var5, float var7) {
      int var13;
      Module[] var10000 = Category.fn120();
      String var10 = this.field53.fn724();
      Module[] var8 = var10000;
      byte var11 = -1;
      var13 = var10.hashCode();
      label75:
      if (var8 != null) {
         switch (var13) {
            case 65078556:
               var13 = ((var10.equals("Chime")) ? 1 : 0);
               if (var8 == null) {
                  break label75;
               }

               if (var13 == 0) {
                  break;
               }

               var11 = 0;
               if (var8 != null) {
                  break;
               }
            case -276644909:
               var13 = ((var10.equals("Resonate")) ? 1 : 0);
               if (var8 == null) {
                  break label75;
               }

               if (var13 == 0) {
                  break;
               }

               var11 = 1;
               if (var8 != null) {
                  break;
               }
            case 68884316:
               var13 = ((var10.equals("Glass")) ? 1 : 0);
               if (var8 == null) {
                  break label75;
               }

               if (var13 == 0) {
                  break;
               }

               var11 = 2;
               if (var8 != null) {
                  break;
               }
            case 2063103:
               var13 = ((var10.equals("Bass")) ? 1 : 0);
               if (var8 == null) {
                  break label75;
               }

               if (var13 == 0) {
                  break;
               }

               var11 = 3;
               if (var8 != null) {
                  break;
               }
            case 80789956:
               var13 = ((var10.equals("Thump")) ? 1 : 0);
               if (var8 == null) {
                  break label75;
               }

               if (var13 == 0) {
                  break;
               }

               var11 = 4;
               if (var8 != null) {
                  break;
               }
            case 80433:
               var13 = ((var10.equals("Pop")) ? 1 : 0);
               if (var8 == null) {
                  break label75;
               }

               if (var13 != 0) {
                  var11 = 5;
               }
         }

         var13 = var11;
      }
      class_3414 var9 = switch (var13) {
         case 0 -> class_3417.field_26980;
         case 1 -> class_3417.field_43154;
         case 2 -> class_3417.field_14843;
         case 3 -> (class_3414)class_3417.field_14624.comp_349();
         case 4 -> class_3417.field_14928;
         case 5 -> class_3417.field_15197;
         default -> null;
      };
      if (var9 != null && mcObj1.field_1687 != null) {
         float var12 = (0.85F + this.field56.nextFloat() * 0.3F) / Math.max(0.7F, var7);
         mcObj1.field_1687.method_8486(var1, var3, var5, var9, class_3419.field_15248, this.field54.fn718(), var12, false);
      }
   }

   private float fn38(float var1) {
      Module[] var2;
      int var5;
      String var3 = this.field24.fn724();
      Module[] var10000 = Category.fn120();
      int var4 = -1;
      var2 = var10000;
      var5 = var3.hashCode();
      label114:
      if (var2 != null) {
         switch (var5) {
            case 80433:
               var5 = ((var3.equals("Pop")) ? 1 : 0);
               if (var2 == null) {
                  break label114;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 0;
               if (var2 != null) {
                  break;
               }
            case 1995629224:
               var5 = ((var3.equals("Bounce")) ? 1 : 0);
               if (var2 == null) {
                  break label114;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 1;
               if (var2 != null) {
                  break;
               }
            case -1684811:
               var5 = ((var3.equals("Elastic")) ? 1 : 0);
               if (var2 == null) {
                  break label114;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 2;
               if (var2 != null) {
                  break;
               }
            case 67973692:
               var5 = ((var3.equals("Float")) ? 1 : 0);
               if (var2 == null) {
                  break label114;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 3;
               if (var2 != null) {
                  break;
               }
            case -2025975853:
               var5 = ((var3.equals("Launch")) ? 1 : 0);
               if (var2 == null) {
                  break label114;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 4;
               if (var2 != null) {
                  break;
               }
            case -1904341174:
               var5 = ((var3.equals("Pillar")) ? 1 : 0);
               if (var2 == null) {
                  break label114;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 5;
               if (var2 != null) {
                  break;
               }
            case 77474681:
               var5 = ((var3.equals("Pulse")) ? 1 : 0);
               if (var2 == null) {
                  break label114;
               }

               if (var5 != 0) {
                  var4 = 6;
               }
         }

         var5 = var4;
      }

      if (var2 != null) {
         switch (var5) {
            case 0:
               if (var2 == null) {
                  return var1 - 0.3F;
               }

               float var13;
               var5 = (var13 = var1 - 0.3F) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1);
               break;
            case 1:
               return Math.abs((float)Math.sin(var1 * Math.PI * 3.0)) * (1.0F - var1);
            case 2:
               return (float)(1.0 - Math.exp(-7.0F * var1) * Math.cos(var1 * 18.0F)) * (1.0F - UtilHelper5.fn8(Math.max(0.0F, (var1 - 0.65F) / 0.35F)));
            case 3:
               float var11;
               var5 = (var11 = var1 - 0.2F) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
               if (var2 != null) {
                  if (var5 < 0) {
                     return UtilHelper5.fn7(var1 / 0.2F);
                  }

                  if (var2 == null) {
                     return var1 + 0.8F;
                  }

                  float var12;
                  var5 = (var12 = var1 - 0.8F) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
               }

               if (var5 > 0) {
                  return 1.0F - UtilHelper5.fn8((var1 - 0.8F) / 0.2F);
               }

               return 1.0F + 0.08F * (float)Math.sin(var1 * 18.0F);
            case 4:
               return UtilHelper5.fn7(var1) * 2.2F;
            case 5:
               return (float)Math.pow(Math.sin(var1 * Math.PI), 0.7) * 3.0F;
            case 6:
               return 0.12F;
            default:
               return (float)Math.sin(var1 * Math.PI);
         }
      }

      return var5 < 0 ? UtilHelper5.fn9(var1 / 0.3F) : 1.0F - UtilHelper5.fn8((var1 - 0.3F) / 0.7F);
   }

   private float fn39(float var1) {
      Module[] var2;
      float var3;
      float var4;
      int var7;
      Module[] var10000 = Category.fn120();
      var3 = (float)Math.sin(Math.min(1.0F, var1 * 1.4F) * Math.PI * 0.5);
      var2 = var10000;
      var4 = Math.max(0.0F, (var1 - 0.6F) / 0.4F);
      String var5 = this.field25.fn724();
      byte var6 = -1;
      var7 = var5.hashCode();
      label49:
      if (var2 != null) {
         switch (var7) {
            case -1819200983:
               var7 = ((var5.equals("Shrink")) ? 1 : 0);
               if (var2 == null) {
                  break label49;
               }

               if (var7 == 0) {
                  break;
               }

               var6 = 0;
               if (var2 != null) {
                  break;
               }
            case 2577075:
               var7 = ((var5.equals("Sink")) ? 1 : 0);
               if (var2 == null) {
                  break label49;
               }

               if (var7 == 0) {
                  break;
               }

               var6 = 1;
               if (var2 != null) {
                  break;
               }
            case 64551168:
               var7 = ((var5.equals("Burst")) ? 1 : 0);
               if (var2 == null) {
                  break label49;
               }

               if (var7 != 0) {
                  var6 = 2;
               }
         }

         var7 = var6;
      }

      if (var2 != null) {
         switch (var7) {
            case 0:
            case 1:
               return var3 * (1.0F - var4 * var4 * 0.6F);
            case 2:
               return var3;
            default:
               var7 = ((this.field24.fn98("Launch")) ? 1 : 0);
         }
      }

      return var7 != 0 ? Math.min(1.0F, var1 / 0.1F) * (1.0F - var1 * var1) : var3 * (1.0F - var4);
   }

   private int fn1(CoreHelper97 var1, float var2, float var3) {
      Module[] var4;
      float var5;
      int var9;
      Module[] var10000 = Category.fn120();
      var5 = this.field15.fn718();
      String var7 = this.field36.fn724();
      byte var8 = -1;
      var4 = var10000;
      var9 = var7.hashCode();
      label96:
      if (var4 != null) {
         switch (var9) {
            case 154295120:
               var9 = ((var7.equals("Gradient")) ? 1 : 0);
               if (var4 == null) {
                  break label96;
               }

               if (var9 == 0) {
                  break;
               }

               var8 = 0;
               if (var4 != null) {
                  break;
               }
            case 64279661:
               var9 = ((var7.equals("Block")) ? 1 : 0);
               if (var4 == null) {
                  break label96;
               }

               if (var9 == 0) {
                  break;
               }

               var8 = 1;
               if (var4 != null) {
                  break;
               }
            case -2137162425:
               var9 = ((var7.equals("Height")) ? 1 : 0);
               if (var4 == null) {
                  break label96;
               }

               if (var9 == 0) {
                  break;
               }

               var8 = 2;
               if (var4 != null) {
                  break;
               }
            case -987834229:
               var9 = ((var7.equals("Distance Rainbow")) ? 1 : 0);
               if (var4 == null) {
                  break label96;
               }

               if (var9 == 0) {
                  break;
               }

               var8 = 3;
               if (var4 != null) {
                  break;
               }
            case -1854418717:
               var9 = ((var7.equals("Random")) ? 1 : 0);
               if (var4 == null) {
                  break label96;
               }

               if (var9 != 0) {
                  var8 = 4;
               }
         }

         var9 = var8;
      }

      if (var4 != null) {
         switch (var9) {
            case 0:
               var9 = UtilHelper3_2.fn1(this.field37.fn50(0.0F), this.field38.fn50(0.5F), Math.min(1.0F, var1.floatVal1 / var5));
               break;
            case 1:
               var9 = var1.intVal3;
               label65:
               if (var4 != null) {
                  if (var1.intVal3 != 0) {
                     var9 = ((UtilHelper3.fn28()) ? 1 : 0);
                     if (var4 == null) {
                        break label65;
                     }

                     if (var9 == 0) {
                        var9 = UtilHelper3_2.fn3(var1.intVal3, 0.15F);
                        break label65;
                     }
                  }

                  var9 = this.field37.fn50(var1.floatVal1 * 0.08F);
               }
               break;
            case 2:
               var9 = UtilHelper3_2.fn1(this.field38.fn50(0.5F), this.field37.fn50(0.0F), Math.min(1.0F, var2));
               break;
            case 3:
               var9 = ((UtilHelper3.fn28()) ? 1 : 0);
               if (var4 != null) {
                  var9 = var9 != 0
                     ? UtilHelper3.fn4(var1.floatVal1 / var5 * 2.0F)
                     : UtilHelper3_2.fn1((float)((var1.floatVal1 / var5 * 0.8 + UtilHelper1.fn19() * 0.1) % 1.0), 0.65F, 1.0F, 255);
               }
               break;
            case 4:
               var9 = ((UtilHelper3.fn28()) ? 1 : 0);
               if (var4 != null) {
                  var9 = var9 != 0 ? UtilHelper3.fn4(var1.floatVal3 * 3.0F) : UtilHelper3_2.fn1(var1.floatVal3, 0.6F, 1.0F, 255);
               }
               break;
            default:
               var9 = this.field37.fn50(var1.floatVal1 * 0.08F);
         }
      }

      int var6 = var9;
      var9 = ((this.field39.fn705()) ? 1 : 0);
      if (var4 != null) {
         if (var9 != 0) {
            var6 = UtilHelper3_2.fn1(var6, this.field38.fn50(0.5F), var3);
         }

         var9 = var6;
      }

      return var9;
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      float var72 = 0.0F;
      Module[] var3;
      double var4;
      float var6;
      float var7;
      float var8;
      int var9;
      float var10;
      String var11;
      byte var12;
      byte var65;
      var4 = UtilHelper1.fn19();
      Module[] var10000 = Category.fn120();
      var6 = this.field28.fn718();
      var7 = 0.09F / this.field27.fn718();
      var3 = var10000;
      var8 = this.field40.fn718();
      var9 = this.field32.fn719();
      var10 = var6 * 0.55F;
      var11 = this.field34.fn724();
      var12 = (byte)((var11.equals("Real Blocks")) ? 1 : 0);
      var65 = (byte)((this.field24.fn98("Flip")) ? 1 : 0);
      label349:
      if (var3 != null) {
         if (var65 == 0) {
            var65 = (byte)((this.field24.fn98("Spin")) ? 1 : 0);
            if (var3 == null) {
               break label349;
            }

            if (var65 == 0) {
               var65 = 0;
               break label349;
            }
         }

         var65 = 1;
      }

      int var13 = var65;
      float var14 = this.field19.fn718();
      float var15 = this.field41.fn718();
      Quaternionf var16 = new Quaternionf();
      Iterator var17 = this.list1.iterator();

      label340:
      while (true) {
         int var66 = ((var17.hasNext()) ? 1 : 0);

         label337:
         while (var66 != 0) {
            CoreHelper27 var18 = (CoreHelper27)var17.next();
            double var19 = var4 - var18.doubleVal1;
            double var21 = var18.floatVal2 * var7 + var6 + (var9 - 1) * var10;
            if (var3 == null) {
               return;
            }

            label375: {
               label333: {
                  if (var3 != null) {
                     if (!(var19 > var21 + 0.1)) {
                        break label333;
                     }

                     var17.remove();
                  }

                  if (var3 != null) {
                     break label375;
                  }
               }

               float var23;
               float var24;
               var23 = this.field26.fn718() * var18.floatVal1;
               var24 = Math.max(1.0F, this.field15.fn718() * var18.floatVal1);
               var66 = ((this.field46.fn705()) ? 1 : 0);
               label324:
               if (var3 != null) {
                  if (var66 != 0) {
                     float var25 = (float)(var19 / var7);
                     float var78;
                     var66 = (var78 = var25 - (var24 + 1.5F)) == 0.0F ? 0 : (var78 < 0.0F ? -1 : 1);
                     if (var3 == null) {
                        break label324;
                     }

                     if (var66 < 0) {
                        var66 = ((this.field31.fn98("All At Once")) ? 1 : 0);
                        if (var3 == null) {
                           break label324;
                        }

                        if (var66 == 0) {
                           float var68 = 1.0F;
                           float var10001 = var25 / (var24 + 1.5F);
                           if (var3 != null) {
                              var68 = 1.0F - var10001;
                              var10001 = var12 != 0 ? 0.8F : var8;
                           }

                           float var26 = var68 * var10001;
                           int var27 = this.field37.fn50(var25 * 0.1F);
                           float var28 = this.field31.fn98("Inward") ? Math.max(0.2F, var18.floatVal2 - var25) : var25;
                           WorldFxRenderer.fn1(
                              var18.doubleVal2,
                              var18.doubleVal3 + 0.06,
                              var18.doubleVal4,
                              var28,
                              0.5F,
                              UtilHelper3_2.fn2(var27, var26 * 0.6F),
                              NetEnum2.field1,
                              0.0F
                           );
                           WorldFxRenderer.fn1(
                              var18.doubleVal2,
                              var18.doubleVal3 + 0.061,
                              var18.doubleVal4,
                              var28,
                              0.14F,
                              UtilHelper3_2.fn2(UtilHelper3_2.fn1(var27, -1, 0.5F), var26),
                              NetEnum2.field2,
                              0.0F
                           );
                        }
                     }
                  }

                  var66 = ((this.field47.fn705()) ? 1 : 0);
               }

               label314: {
                  if (var3 != null) {
                     if (var66 == 0) {
                        break label314;
                     }

                     double var79;
                     var66 = (var79 = var19 - 0.35) == 0.0 ? 0 : (var79 < 0.0 ? -1 : 1);
                  }

                  if (var66 < 0) {
                     float var55 = 1.0F - (float)(var19 / 0.35);
                     WorldFxRenderer.fn3(
                        NetEnum2.field1,
                        var18.doubleVal2,
                        var18.doubleVal3 + 0.05,
                        var18.doubleVal4,
                        2.5F + (float)var19 * 6.0F,
                        0.0F,
                        UtilHelper3_2.fn2(this.field37.fn50(0.0F), var55 * 0.7F),
                        true
                     );
                  }
               }

               Iterator var56 = var18.list1.iterator();

               label308:
               do {
                  var66 = ((var56.hasNext()) ? 1 : 0);

                  while (var66 != 0) {
                     CoreHelper97 var57 = (CoreHelper97)var56.next();
                     var66 = 0;
                     if (var3 == null) {
                        continue label337;
                     }

                     int var58 = 0;

                     while (true) {
                        if (var58 >= var9) {
                           continue label308;
                        }

                        float var59 = (float)((var19 - var57.floatVal2 * var7 - var58 * var10) / var6);
                        float var80;
                        var66 = (var80 = var59 - 0.0F) == 0.0F ? 0 : (var80 < 0.0F ? -1 : 1);
                        if (var3 == null) {
                           break;
                        }

                        label360: {
                           label299:
                           if (var3 != null) {
                              if (var66 > 0) {
                                 float var81;
                                 var66 = (var81 = var59 - 1.0F) == 0.0F ? 0 : (var81 < 0.0F ? -1 : 1);
                                 if (var3 == null) {
                                    break label299;
                                 }

                                 if (var66 < 0) {
                                    float var29;
                                    float var30;
                                    float var31;
                                    float var33;
                                    double var34;
                                    label293: {
                                       var29 = 1.0F - this.field30.fn718() * Math.min(1.0F, var57.floatVal1 / var24);
                                       var30 = 1.0F - this.field20.fn718() * var57.floatVal4;
                                       var31 = this.fn38(var59);
                                       float var32 = Math.max(0.0F, (var59 - 0.6F) / 0.4F);
                                       var33 = 1.0F;
                                       var34 = 0.0;
                                       boolean var70 = this.field25.fn98("Shrink");
                                       if (var3 != null) {
                                          if (var70) {
                                             var33 = 1.0F - UtilHelper5.fn8(var32);
                                             if (var3 != null) {
                                                break label293;
                                             }
                                          }

                                          var70 = this.field25.fn98("Sink");
                                       }

                                       if (var70) {
                                          var34 = UtilHelper5.fn8(var32) * (var23 * var30 + 1.0);
                                       }
                                    }

                                    float var36;
                                    float var37;
                                    int var38;
                                    var36 = (float)(0.04 + var23 * var31 * var29 * var30);
                                    var37 = this.fn39(var59) * var8 * var29;
                                    var38 = this.fn1(var57, var31, var59);
                                    var66 = ((this.field50.fn705()) ? 1 : 0);
                                    label285:
                                    if (var3 != null) {
                                       if (var66 != 0) {
                                          var66 = ((var57.flag1) ? 1 : 0);
                                          if (var3 == null) {
                                             break label285;
                                          }

                                          if (!var57.flag1) {
                                             float var82;
                                             var66 = (var82 = var59 - 0.45F) == 0.0F ? 0 : (var82 < 0.0F ? -1 : 1);
                                             if (var3 == null) {
                                                break label285;
                                             }

                                             if (var66 > 0) {
                                                var66 = var58;
                                                if (var3 == null) {
                                                   break label285;
                                                }

                                                if (var58 == 0) {
                                                   var57.flag1 = true;
                                                   float var83;
                                                   var66 = (var83 = var57.floatVal3 - this.field52.fn718()) == 0.0F ? 0 : (var83 < 0.0F ? -1 : 1);
                                                   if (var3 == null) {
                                                      break label285;
                                                   }

                                                   if (var66 < 0) {
                                                      this.fn1(var57, var57.doubleVal1 + var36, var38);
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       var66 = ((var11.equals("Hologram")) ? 1 : 0);
                                    }

                                    if (var3 != null) {
                                       if (var66 != 0) {
                                          var37 *= 0.7F + 0.3F * (float)Math.sin(var4 * 30.0 + var57.floatVal3 * 40.0F);
                                       }

                                       var66 = var12;
                                    }

                                    label363: {
                                       float var76;
                                       label364: {
                                          if (var3 != null) {
                                             if (var66 != 0) {
                                                this.fn1(var57, var59, var31, var36, var23, var29, var30, var33, var34, var14, var38, var16);
                                                if (var3 != null) {
                                                   break label363;
                                                }
                                             }

                                             var72 = var37;
                                             var76 = 0.01F;
                                             if (var3 == null) {
                                                break label364;
                                             }

                                             float var84;
                                             var66 = (var84 = var37 - 0.01F) == 0.0F ? 0 : (var84 < 0.0F ? -1 : 1);
                                          }

                                          if (var66 < 0) {
                                             break label363;
                                          }

                                          var72 = 1.0F - var14 * var33;
                                          var76 = 2.0F;
                                       }

                                       float var39 = var72 / var76;
                                       var66 = ((this.field24.fn98("Pulse")) ? 1 : 0);
                                       if (var3 != null) {
                                          if (var66 != 0) {
                                             float var40 = UtilHelper5.fn9(Math.min(1.0F, var59 * 2.0F)) * (1.0F - Math.max(0.0F, var59 - 0.5F) * 2.0F);
                                             var39 = (1.0F - var14 * var33 * Math.max(0.05F, var40)) / 2.0F;
                                          }

                                          var66 = var13;
                                       }

                                       label259: {
                                          label377: {
                                             label257: {
                                                if (var3 != null) {
                                                   if (var66 == 0) {
                                                      break label257;
                                                   }

                                                   var66 = var57.intVal1;
                                                }

                                                double var60 = var66 + 0.5;
                                                double var42 = var57.intVal2 + 0.5;
                                                double var44 = var57.doubleVal1
                                                   + 0.5 * var14
                                                   + var23 * var30 * (float)Math.sin(var59 * Math.PI) * var29
                                                   - var34;
                                                this.fn1(var16, var57, var59);
                                                this.fn1(var11, var60, var44, var42, var14 * var33, var16, var38, var37, var15);
                                                if (var3 != null) {
                                                   break label377;
                                                }
                                             }

                                             double var74 = var57.doubleVal1;
                                             double var77 = 0.002;
                                             if (var3 != null) {
                                                var74 = var57.doubleVal1 + 0.002;
                                                var77 = this.field24.fn98("Launch") ? var36 - 0.04 : 0.0;
                                             }

                                             double var61;
                                             double var62;
                                             var61 = var74 + var77 - var34;
                                             var62 = this.field24.fn98("Launch")
                                                ? var61 + var14 * 0.9 * var33
                                                : var61 + var36 * (this.field25.fn98("Shrink") ? Math.max(0.05F, var33) : 1.0F);
                                             this.fn1(
                                                var11,
                                                var57.intVal1 + var39,
                                                var61,
                                                var57.intVal2 + var39,
                                                var57.intVal1 + 1 - var39,
                                                var62,
                                                var57.intVal2 + 1 - var39,
                                                var38,
                                                var37,
                                                var15
                                             );
                                             var66 = ((this.field44.fn705()) ? 1 : 0);
                                             label234:
                                             if (var3 != null) {
                                                label244:
                                                if (var66 != 0) {
                                                   label369: {
                                                      var66 = ((var11.equals("Glass")) ? 1 : 0);
                                                      if (var3 != null) {
                                                         if (var66 != 0) {
                                                            break label369;
                                                         }

                                                         var66 = ((var11.equals("Solid")) ? 1 : 0);
                                                      }

                                                      if (var3 == null) {
                                                         break label234;
                                                      }

                                                      if (var66 == 0) {
                                                         break label244;
                                                      }
                                                   }

                                                   float var63 = (float)Math.max(
                                                      0.0, 1.0 - Math.abs(((var57.intVal1 + var57.intVal2) * 0.5 - var4 * 5.0) % 7.0 + 3.5) / 1.2
                                                   );
                                                   float var85;
                                                   var66 = (var85 = var63 - 0.01F) == 0.0F ? 0 : (var85 < 0.0F ? -1 : 1);
                                                   if (var3 == null) {
                                                      break label234;
                                                   }

                                                   if (var66 > 0) {
                                                      WorldFxRenderer.fn1(
                                                         var57.intVal1 + var39,
                                                         var62 - 0.001,
                                                         var57.intVal2 + var39,
                                                         var57.intVal1 + 1 - var39,
                                                         var62 + 0.001,
                                                         var57.intVal2 + 1 - var39,
                                                         UtilHelper3_2.fn2(-1, var63 * var37 * 0.55F),
                                                         0,
                                                         0,
                                                         0.0F
                                                      );
                                                   }
                                                }

                                                var66 = ((this.field24.fn98("Pillar")) ? 1 : 0);
                                             }

                                             if (var3 == null) {
                                                break label259;
                                             }

                                             if (var66 != 0) {
                                                float var86;
                                                var66 = (var86 = var15 - 0.0F) == 0.0F ? 0 : (var86 < 0.0F ? -1 : 1);
                                                if (var3 == null) {
                                                   break label259;
                                                }

                                                if (var66 > 0) {
                                                   int var64 = UtilHelper3_2.fn2(UtilHelper3_2.fn1(var38, -1, 0.45F), var37 * 0.7F);
                                                   double var45 = var61 + 1.0;

                                                   while (var45 < var62 - 0.05) {
                                                      double var47 = var57.intVal1 + var39;
                                                      double var49 = var57.intVal2 + var39;
                                                      double var51 = var57.intVal1 + 1 - var39;
                                                      double var53 = var57.intVal2 + 1 - var39;
                                                      WorldFxRenderer.fn2(var47, var45, var49, var51, var45, var49, var15 * 0.7F, var64);
                                                      WorldFxRenderer.fn2(var51, var45, var49, var51, var45, var53, var15 * 0.7F, var64);
                                                      WorldFxRenderer.fn2(var51, var45, var53, var47, var45, var53, var15 * 0.7F, var64);
                                                      WorldFxRenderer.fn2(var47, var45, var53, var47, var45, var49, var15 * 0.7F, var64);
                                                      var45++;
                                                      if (var3 == null) {
                                                         break label363;
                                                      }

                                                      if (var3 == null) {
                                                         break;
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          var66 = ((this.field43.fn705()) ? 1 : 0);
                                       }

                                       if (var66 != 0) {
                                          WorldFxRenderer.fn3(
                                             NetEnum2.field1,
                                             var57.intVal1 + 0.5,
                                             var57.doubleVal1 + var36 + 0.01 - var34,
                                             var57.intVal2 + 0.5,
                                             1.4F,
                                             0.0F,
                                             UtilHelper3_2.fn2(var38, var37 * 0.45F),
                                             true
                                          );
                                       }
                                    }

                                    if (var3 != null) {
                                       break label360;
                                    }
                                 }
                              }

                              var66 = var58;
                           }

                           if (var3 != null) {
                              if (var66 != var9 - 1) {
                                 break label360;
                              }

                              float var87;
                              var66 = (var87 = var59 - 1.0F) == 0.0F ? 0 : (var87 < 0.0F ? -1 : 1);
                           }

                           if (var3 != null) {
                              if (var66 < 0) {
                                 break label360;
                              }

                              var66 = ((var57.flag2) ? 1 : 0);
                           }

                           if (var3 != null) {
                              if (var66 != 0) {
                                 break label360;
                              }

                              var57.flag2 = true;
                              var66 = ((this.field25.fn98("Burst")) ? 1 : 0);
                           }

                           if (var3 != null) {
                              if (var66 != 0) {
                                 this.fn1(var57, this.fn1(var57, 0.0F, 1.0F));
                              }

                              var66 = ((this.field49.fn705()) ? 1 : 0);
                           }

                           if (var3 != null) {
                              if (var66 == 0) {
                                 break label360;
                              }

                              float var88;
                              var66 = (var88 = var57.floatVal4 - 0.55F) == 0.0F ? 0 : (var88 < 0.0F ? -1 : 1);
                           }

                           if (var66 < 0) {
                              this.fn1(var57);
                           }
                        }

                        var58++;
                        if (var3 == null) {
                           continue label308;
                        }
                     }
                  }
                  break;
               } while (var3 != null);
            }

            if (var3 != null) {
               continue label340;
            }
            break;
         }

         this.fn338();
         return;
      }
   }

   private void fn1(Quaternionf var1, CoreHelper97 var2, float var3) {
      label16: {
         Module[] var4 = Category.fn120();
         if (var4 != null) {
            if (!this.field24.fn98("Flip")) {
               break label16;
            }

            var1.identity().rotateAxis((float)(Math.PI * UtilHelper5.fn8(var3)), -var2.floatVal6, 0.0F, var2.floatVal5);
         }

         if (var4 != null) {
            return;
         }
      }

      var1.identity().rotateY((float)((Math.PI * 2) * UtilHelper5.fn8(var3))).rotateX((float)(var3 * Math.PI * 0.5));
   }

   private void fn1(
      CoreHelper97 var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      double var9,
      float var11,
      int var12,
      Quaternionf var13
   ) {
      Module[] var14 = Category.fn120();
      if (var1.mcObj1 != null) {
         double var15 = var4 - 0.04;
         if (var14 != null) {
            if (this.field24.fn98("Launch")) {
               var15 = var5 * var3 * var7;
            }

            var15 -= var9;
         }

         float var17 = var11 * var8;
         int var10000 = ((this.field24.fn98("Pulse")) ? 1 : 0);
         if (var14 != null) {
            if (var10000 != 0) {
               var17 *= 0.6F + 0.4F * UtilHelper5.fn9(Math.min(1.0F, var2 * 2.0F));
               var15 = 0.25 * Math.sin(var2 * Math.PI);
            }

            double var33;
            var10000 = (var33 = var15 - 0.015) == 0.0 ? 0 : (var33 < 0.0 ? -1 : 1);
         }

         label94:
         if (var14 != null) {
            if (var10000 < 0) {
               var10000 = ((this.field24.fn98("Flip")) ? 1 : 0);
               if (var14 == null) {
                  break label94;
               }

               if (var10000 == 0) {
                  var10000 = ((this.field24.fn98("Spin")) ? 1 : 0);
                  if (var14 == null) {
                     break label94;
                  }

                  if (var10000 == 0) {
                     return;
                  }
               }
            }

            var10000 = var1.intVal1;
         }

         double var18;
         double var20;
         double var22;
         Quaternionf var24;
         label82: {
            var18 = var10000 + 0.5;
            var20 = var1.intVal2 + 0.5;
            var22 = var1.doubleVal1 - var17 / 2.0 + var15;
            var24 = null;
            BlockWave var30 = this;
            label81:
            if (var14 != null) {
               if (!this.field24.fn98("Flip")) {
                  var30 = this;
                  if (var14 == null) {
                     break label81;
                  }

                  if (!this.field24.fn98("Spin")) {
                     break label82;
                  }
               }

               var30 = this;
            }

            var30.fn1(var13, var1, var2);
            var24 = var13;
            var22 = var1.doubleVal1 + 0.1 + var15;
         }

         label102: {
            WorldFxRenderer.fn1(var1.mcObj1, var18, var22, var20, var17, var24, var1.intVal4);
            boolean var31 = this.field24.fn98("Pillar");
            if (var14 != null) {
               if (var31 && var24 == null) {
                  double var25 = var22 - var17;

                  while (var25 > var1.doubleVal1 - var17 / 2.0 + 0.02) {
                     WorldFxRenderer.fn1(var1.mcObj1, var18, var25, var20, var17, null, var1.intVal4);
                     var25 -= var17;
                     if (var14 == null) {
                        return;
                     }

                     if (var14 == null) {
                        break;
                     }
                  }
               }

               BlockWave var32 = this;
               if (var14 == null) {
                  break label102;
               }

               var31 = this.field35.fn705();
            }

            if (!var31) {
               return;
            }
         }

         float var29;
         label50: {
            var29 = this.fn39(var2) * var6;
            int var26 = UtilHelper3_2.fn1(var12, -1, 0.4F);
            if (var24 == null) {
               double var27 = var17 / 2.0 + 0.004;
               WorldFxRenderer.fn1(
                  var18 - var27,
                  var22 - var27,
                  var20 - var27,
                  var18 + var27,
                  var22 + var27,
                  var20 + var27,
                  0,
                  0,
                  UtilHelper3_2.fn2(var26, var29),
                  Math.max(0.03F, this.field41.fn718())
               );
               if (var14 != null) {
                  break label50;
               }
            }

            WorldFxRenderer.fn1(
               NetEnum1.OCTAHEDRON, var18, var22, var20, var17 + 0.01F, var24, 0, UtilHelper3_2.fn2(var26, var29), Math.max(0.03F, this.field41.fn718())
            );
         }

         WorldFxRenderer.fn3(NetEnum2.field1, var18, var1.doubleVal1 + 0.02, var20, 1.6F, 0.0F, UtilHelper3_2.fn2(var12, var29 * 0.4F), true);
      }
   }

   private void fn1(String var1, double var2, double var4, double var6, double var8, double var10, double var12, int var14, float var15, float var16) {
      Module[] var17;
      int var18;
      int var24;
      var18 = UtilHelper3_2.fn1(var14, -1, 0.45F);
      Module[] var10000 = Category.fn120();
      byte var20 = -1;
      var17 = var10000;
      var24 = var1.hashCode();
      label72:
      if (var17 != null) {
         switch (var24) {
            case 80066187:
               var24 = ((var1.equals("Solid")) ? 1 : 0);
               if (var17 == null) {
                  break label72;
               }

               if (var24 == 0) {
                  break;
               }

               var20 = 0;
               if (var17 != null) {
                  break;
               }
            case 1062183912:
               var24 = ((var1.equals("Wireframe")) ? 1 : 0);
               if (var17 == null) {
                  break label72;
               }

               if (var24 == 0) {
                  break;
               }

               var20 = 1;
               if (var17 != null) {
                  break;
               }
            case 2424310:
               var24 = ((var1.equals("Neon")) ? 1 : 0);
               if (var17 == null) {
                  break label72;
               }

               if (var24 == 0) {
                  break;
               }

               var20 = 2;
               if (var17 != null) {
                  break;
               }
            case -440373695:
               var24 = ((var1.equals("Hologram")) ? 1 : 0);
               if (var17 == null) {
                  break label72;
               }

               if (var24 != 0) {
                  var20 = 3;
               }
         }

         var24 = var20;
      }

      switch (var24) {
         case 0:
            int var10006 = UtilHelper3_2.fn2(UtilHelper3_2.fn3(var14, this.field42.fn718()), Math.min(1.0F, var15 * 1.6F));
            int var10007 = UtilHelper3_2.fn2(UtilHelper3_2.fn4(var14, 0.25F), Math.min(1.0F, var15 * 1.5F));
            float var29;
            int var10008 = (var29 = var16 - 0.0F) == 0.0F ? 0 : (var29 < 0.0F ? -1 : 1);
            if (var17 != null) {
               var10008 = var10008 > 0 ? UtilHelper3_2.fn2(var18, var15) : 0;
            }

            WorldFxRenderer.fn1(var2, var4, var6, var8, var10, var12, var10006, var10007, var10008, var16);
            if (var17 != null) {
               break;
            }
         case 1:
            WorldFxRenderer.fn1(var2, var4, var6, var8, var10, var12, 0, 0, UtilHelper3_2.fn2(var18, Math.min(1.0F, var15 * 1.6F)), Math.max(0.03F, var16));
            if (var17 != null) {
               break;
            }
         case 2:
            WorldFxRenderer.fn1(
               var2,
               var4,
               var6,
               var8,
               var10,
               var12,
               UtilHelper3_2.fn2(var14, var15 * 0.25F),
               UtilHelper3_2.fn2(var14, var15 * 0.15F),
               UtilHelper3_2.fn2(var18, Math.min(1.0F, var15 * 1.8F)),
               Math.max(0.05F, var16 * 1.4F)
            );
            WorldFxRenderer.fn3(
               NetEnum2.field1, (var2 + var8) / 2.0, var10 + 0.01, (var6 + var12) / 2.0, 1.8F, 0.0F, UtilHelper3_2.fn2(var14, var15 * 0.35F), true
            );
            if (var17 != null) {
               break;
            }
         case 3:
            WorldFxRenderer.fn1(
               var2,
               var4,
               var6,
               var8,
               var10,
               var12,
               UtilHelper3_2.fn2(var14, var15 * 0.35F),
               UtilHelper3_2.fn2(var14, var15 * 0.28F),
               UtilHelper3_2.fn2(var18, var15),
               Math.max(0.02F, var16 * 0.6F)
            );
            double var21 = (var4 + var10) / 2.0;
            int var23 = UtilHelper3_2.fn2(var18, var15 * 0.7F);
            WorldFxRenderer.fn2(var2, var21, var6, var8, var21, var6, 0.02F, var23);
            WorldFxRenderer.fn2(var8, var21, var6, var8, var21, var12, 0.02F, var23);
            WorldFxRenderer.fn2(var8, var21, var12, var2, var21, var12, 0.02F, var23);
            WorldFxRenderer.fn2(var2, var21, var12, var2, var21, var6, 0.02F, var23);
            if (var17 != null) {
               break;
            }
         default:
            int var25 = UtilHelper3_2.fn2(UtilHelper3_2.fn3(var14, this.field42.fn718()), var15 * 0.75F);
            int var26 = UtilHelper3_2.fn2(var14, var15 * 0.55F);
            float var28;
            int var27 = (var28 = var16 - 0.0F) == 0.0F ? 0 : (var28 < 0.0F ? -1 : 1);
            if (var17 != null) {
               var27 = var27 > 0 ? UtilHelper3_2.fn2(var18, var15) : 0;
            }

            WorldFxRenderer.fn1(var2, var4, var6, var8, var10, var12, var25, var26, var27, var16);
      }
   }

   private void fn1(String var1, double var2, double var4, double var6, float var8, Quaternionf var9, int var10, float var11, float var12) {
      Module[] var13;
      int var14;
      int var18;
      var14 = UtilHelper3_2.fn1(var10, -1, 0.45F);
      Module[] var10000 = Category.fn120();
      byte var17 = -1;
      var13 = var10000;
      var18 = var1.hashCode();
      label51:
      if (var13 != null) {
         switch (var18) {
            case 80066187:
               var18 = ((var1.equals("Solid")) ? 1 : 0);
               if (var13 == null) {
                  break label51;
               }

               if (var18 == 0) {
                  break;
               }

               var17 = 0;
               if (var13 != null) {
                  break;
               }
            case 1062183912:
               var18 = ((var1.equals("Wireframe")) ? 1 : 0);
               if (var13 == null) {
                  break label51;
               }

               if (var18 == 0) {
                  break;
               }

               var17 = 1;
               if (var13 != null) {
                  break;
               }
            case 2424310:
               var18 = ((var1.equals("Neon")) ? 1 : 0);
               if (var13 == null) {
                  break label51;
               }

               if (var18 != 0) {
                  var17 = 2;
               }
         }

         var18 = var17;
      }

      label32: {
         if (var13 != null) {
            switch (var18) {
               case 0:
                  var18 = UtilHelper3_2.fn2(var10, Math.min(1.0F, var11 * 1.5F));
                  break label32;
               case 1:
                  var18 = 0;
                  break label32;
               case 2:
                  var18 = UtilHelper3_2.fn2(var10, var11 * 0.2F);
                  break label32;
               default:
                  var18 = var10;
            }
         }

         var18 = UtilHelper3_2.fn2(var18, var11 * 0.5F);
      }

      int var15 = var18;
      WorldFxRenderer.fn1(NetEnum1.OCTAHEDRON, var2, var4, var6, var8, var9, var15, UtilHelper3_2.fn2(var14, Math.min(1.0F, var11 * 1.4F)), Math.max(0.03F, var12));
      if (var1.equals("Neon")) {
         WorldFxRenderer.fn2(NetEnum2.field1, var2, var4, var6, var8 * 2.2F, 0.0F, UtilHelper3_2.fn2(var10, var11 * 0.35F), true);
      }
   }

   private void fn1(CoreHelper97 var1, double var2, int var4) {
      Module[] var5;
      CoreHelper60 var6;
      int var10001;
      var6 = new CoreHelper60();
      Module[] var10000 = Category.fn120();
      var6.flag1 = this.field51.fn98("Cubes");
      var5 = var10000;
      String var7 = this.field51.fn724();
      byte var8 = -1;
      var10001 = var7.hashCode();
      label50:
      if (var5 != null) {
         switch (var10001) {
            case 80204865:
               var10001 = ((var7.equals("Stars")) ? 1 : 0);
               if (var5 == null) {
                  break label50;
               }

               if (var10001 == 0) {
                  break;
               }

               var8 = 0;
               if (var5 != null) {
                  break;
               }
            case -2137389811:
               var10001 = ((var7.equals("Hearts")) ? 1 : 0);
               if (var5 == null) {
                  break label50;
               }

               if (var10001 == 0) {
                  break;
               }

               var8 = 1;
               if (var5 != null) {
                  break;
               }
            case -1907807159:
               var10001 = ((var7.equals("Petals")) ? 1 : 0);
               if (var5 == null) {
                  break label50;
               }

               if (var10001 != 0) {
                  var8 = 2;
               }
         }

         var10001 = var8;
      }
      ((CoreHelper104)var6).field1 = switch (var10001) {
         case 0 -> NetEnum2.field3;
         case 1 -> NetEnum2.field4;
         case 2 -> NetEnum2.field8;
         default -> NetEnum2.field12;
      };
      var6.doubleVal1 = var1.intVal1 + 0.5;
      var6.doubleVal2 = var2 + 0.1;
      var6.doubleVal3 = var1.intVal2 + 0.5;
      var6.doubleVal4 = var1.floatVal5 * 0.6 + (this.field56.nextDouble() - 0.5) * 0.4;
      var6.doubleVal5 = 2.0 + this.field56.nextDouble() * 2.0;
      var6.doubleVal6 = var1.floatVal6 * 0.6 + (this.field56.nextDouble() - 0.5) * 0.4;
      CoreHelper60 var9 = var6;
      float var11 = 0.8F + this.field56.nextFloat() * 0.5F;
      if (var5 != null) {
         var6.floatVal2 = var11;
         var9 = var6;
         var11 = var6.flag1 ? 0.14F : 0.2F;
      }

      var9.floatVal3 = var11;
      var6.floatVal5 = (this.field56.nextFloat() - 0.5F) * 8.0F;
      var6.intVal1 = var4;
      var6.field1.set(this.field56.nextFloat() - 0.5F, this.field56.nextFloat() - 0.5F, this.field56.nextFloat() - 0.5F).normalize();
      this.list2.add(var6);
      this.fn122();
   }

   private void fn1(CoreHelper97 var1, int var2) {
      Module[] var3;
      int var10000;
      label63: {
         label66: {
            var3 = Category.fn120();
            var10000 = ((this.field34.fn98("Real Blocks")) ? 1 : 0);
            if (var3 != null) {
               if (var10000 == 0) {
                  break label66;
               }

               var10000 = var1.intVal3;
            }

            if (var3 == null) {
               break label63;
            }

            if (var10000 != 0) {
               var10000 = 6;
               break label63;
            }
         }

         var10000 = 4;
      }

      int var4;
      label52: {
         label67: {
            var4 = var10000;
            var10000 = ((this.field34.fn98("Real Blocks")) ? 1 : 0);
            if (var3 != null) {
               if (var10000 == 0) {
                  break label67;
               }

               var10000 = var1.intVal3;
            }

            if (var3 != null) {
               if (var10000 == 0) {
                  break label67;
               }

               var10000 = ((UtilHelper3.fn28()) ? 1 : 0);
            }

            if (var3 == null) {
               break label52;
            }

            if (var10000 == 0) {
               var10000 = var1.intVal3;
               break label52;
            }
         }

         var10000 = var2;
      }

      int var5 = var10000;
      int var6 = 0;

      while (true) {
         if (var6 < var4) {
            CoreHelper60 var7 = new CoreHelper60();
            var7.flag1 = true;
            var7.doubleVal1 = var1.intVal1 + 0.25 + var6 % 2 * 0.5;
            var7.doubleVal2 = var1.doubleVal1 + 0.2 + var6 / 4 * 0.3;
            var7.doubleVal3 = var1.intVal2 + 0.25 + var6 / 2 % 2 * 0.5;
            var7.doubleVal4 = (var7.doubleVal1 - var1.intVal1 - 0.5) * 3.0 + var1.floatVal5;
            var7.doubleVal5 = 1.5 + this.field56.nextDouble() * 1.5;
            var7.doubleVal6 = (var7.doubleVal3 - var1.intVal2 - 0.5) * 3.0 + var1.floatVal6;
            var7.floatVal2 = 0.6F + this.field56.nextFloat() * 0.4F;
            var7.floatVal3 = 0.18F;
            var7.floatVal5 = (this.field56.nextFloat() - 0.5F) * 10.0F;
            var7.intVal1 = var5;
            var7.field1.set(this.field56.nextFloat() - 0.5F, this.field56.nextFloat() - 0.5F, this.field56.nextFloat() - 0.5F).normalize();
            this.list2.add(var7);
            var6++;
            if (var3 == null) {
               break;
            }

            if (var3 != null) {
               continue;
            }
         }

         this.fn122();
         break;
      }
   }

   private void fn1(CoreHelper97 var1) {
      Module[] var10000 = Category.fn120();
      int var3 = 0;
      Module[] var2 = var10000;

      while (true) {
         if (var3 < 3) {
            CoreHelper60 var4 = new CoreHelper60();
            var4.flag1 = false;
            ((CoreHelper104)var4).field1 = NetEnum2.field1;
            var4.doubleVal1 = var1.intVal1 + 0.2 + this.field56.nextDouble() * 0.6;
            var4.doubleVal2 = var1.doubleVal1 + 0.1;
            var4.doubleVal3 = var1.intVal2 + 0.2 + this.field56.nextDouble() * 0.6;
            var4.doubleVal4 = var1.floatVal5 * 0.6 + (this.field56.nextDouble() - 0.5) * 0.5;
            var4.doubleVal5 = 0.3 + this.field56.nextDouble() * 0.4;
            var4.doubleVal6 = var1.floatVal6 * 0.6 + (this.field56.nextDouble() - 0.5) * 0.5;
            var4.floatVal2 = 0.7F + this.field56.nextFloat() * 0.5F;
            var4.floatVal3 = 0.45F + this.field56.nextFloat() * 0.3F;
            if (var2 == null) {
               break;
            }

            int var10001 = var1.intVal3;
            if (var2 != null) {
               var10001 = var1.intVal3 != 0 ? UtilHelper3_2.fn1(var1.intVal3, -4673376, 0.6F) : -4673376;
            }

            var4.intVal1 = var10001;
            var4.flag2 = true;
            this.list2.add(var4);
            var3++;
            if (var2 != null) {
               continue;
            }
         }

         this.fn122();
         break;
      }
   }

   private void fn122() {
      Module[] var1 = Category.fn120();

      while (this.list2.size() > Performance.fn118()) {
         this.list2.remove(0);
         if (var1 == null) {
            break;
         }
      }
   }

   private void fn338() {
      CoreHelper60 var11 = null;
      Module[] var1;
      float var2;
      Quaternionf var3;
      float var9;
      label70: {
         Module[] var10000 = Category.fn120();
         var2 = UtilHelper1.fn18();
         var3 = new Quaternionf();
         var1 = var10000;
         BlockWave var8 = this;
         if (var1 != null) {
            if (this.field34.fn98("Real Blocks")) {
               var9 = 0.9F;
               break label70;
            }

            var8 = this;
         }

         var9 = var8.field40.fn718() * 1.4F;
      }

      float var4 = var9;
      Iterator var5 = this.list2.iterator();

      while (var5.hasNext()) {
         CoreHelper60 var6 = (CoreHelper60)var5.next();
         float var10002 = var6.flag2 ? -0.2F : 6.0F;
         boolean var10003 = var6.flag2;
         if (var1 != null) {
            var10003 = !var6.flag2;
         }

         label74: {
            label75: {
               boolean var10 = var6.fn1(var2, var10002, var10003);
               if (var1 != null) {
                  if (!var10) {
                     var5.remove();
                     if (var1 != null) {
                        break label74;
                     }
                  }

                  var11 = var6;
                  if (var1 == null) {
                     break label75;
                  }

                  var10 = var6.flag2;
               }

               if (var10) {
                  WorldFxRenderer.fn2(
                     NetEnum2.field1,
                     var6.doubleVal1,
                     var6.doubleVal2,
                     var6.doubleVal3,
                     var6.floatVal3 * (1.0F + var6.floatVal1),
                     0.0F,
                     UtilHelper3_2.fn2(var6.intVal1, var6.fn345() * 0.45F),
                     false
                  );
                  if (var1 != null) {
                     break label74;
                  }
               }

               var11 = var6;
            }

            float var7 = var11.fn345() * var4;
            CoreHelper60 var12 = var6;
            if (var1 != null) {
               if (var6.flag1) {
                  var3.identity().rotateAxis(var6.floatVal4, var6.field1);
                  WorldFxRenderer.fn1(
                     NetEnum1.OCTAHEDRON,
                     var6.doubleVal1,
                     var6.doubleVal2,
                     var6.doubleVal3,
                     var6.floatVal3,
                     var3,
                     UtilHelper3_2.fn2(var6.intVal1, var7 * 0.5F),
                     UtilHelper3_2.fn2(UtilHelper3_2.fn1(var6.intVal1, -1, 0.45F), Math.min(1.0F, var7)),
                     0.02F
                  );
                  if (var1 != null) {
                     break label74;
                  }
               }

               var12 = var6;
            }

            WorldFxRenderer.fn2(
               ((CoreHelper104)var12).field1,
               var6.doubleVal1,
               var6.doubleVal2,
               var6.doubleVal3,
               var6.floatVal3,
               var6.floatVal4,
               UtilHelper3_2.fn2(UtilHelper3_2.fn1(var6.intVal1, -1, 0.3F), Math.min(1.0F, var7)),
               true
            );
         }

         if (var1 == null) {
            break;
         }
      }
   }
}
