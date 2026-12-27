package sakura.module;

import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1304;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import sakura.core.Category;
import sakura.core.CoreHelper104;
import sakura.core.CoreHelper33;
import sakura.core.CoreHelper62;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.EventHelper4;
import sakura.event.NumberSetting;
import sakura.math.SakuraBootstrap;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3;
import sakura.util.UtilHelper3_2;

public class Wings extends ModuleHelper28 {
   private final EventHelper3 field1 = this.fn1(
      new EventHelper3("Style", "Angel", "Angel", "Demon", "Dragon", "Fairy", "Butterfly", "Phoenix", "Energy", "Crystal", "Mech")
   );
   private final EventHelper4 field2 = this.fn1(new EventHelper4("Shape"));
   private final NumberSetting field3 = this.field2.fn8(new NumberSetting("Size", 1.1, 0.4, 3.0, 0.05, "x"));
   private final NumberSetting field4 = this.field2.fn8(new NumberSetting("Span", 1.0, 0.5, 2.0, 0.05, "x"));
   private final NumberSetting field5 = this.field2.fn8(new NumberSetting("Feather Length", 1.0, 0.5, 2.0, 0.05, "x"));
   private final EventHelper3 field6 = this.field2.fn8(new EventHelper3("Density", "Medium", "Low", "Medium", "High"));
   private final NumberSetting field7 = this.field2.fn8(new NumberSetting("Raise Angle", 18.0, -30.0, 70.0, 1.0, "°"));
   private final NumberSetting field8 = this.field2.fn8(new NumberSetting("Sweep", 28.0, 0.0, 75.0, 1.0, "°"));
   private final NumberSetting field9 = this.field2.fn8(new NumberSetting("Height Offset", 0.0, -0.6, 0.6, 0.02));
   private final NumberSetting field10 = this.field2.fn8(new NumberSetting("Back Offset", 0.0, -0.1, 0.5, 0.01));
   private final EventHelper4 field11 = this.fn1(new EventHelper4("Animation"));
   private final EventHelper3 field12 = this.field11.fn8(new EventHelper3("Flap Mode", "Auto", "Auto", "Always", "Hover", "Static"));
   private final NumberSetting field13 = this.field11.fn8(new NumberSetting("Flap Speed", 1.0, 0.2, 3.0, 0.05, "x"));
   private final NumberSetting field14 = this.field11.fn8(new NumberSetting("Flap Strength", 1.0, 0.0, 2.5, 0.05, "x"));
   private final EventHelper2 field15 = this.field11.fn8(new EventHelper2("Breathing", true));
   private final EventHelper2 field16 = this.field11.fn8(new EventHelper2("Fold When Idle", true));
   private final NumberSetting field17 = this.field11.fn8(new NumberSetting("Fold Delay", 1.5, 0.0, 10.0, 0.5, "s"));
   private final EventHelper2 field18 = this.field11.fn8(new EventHelper2("Glide When Falling", true));
   private final EventHelper2 field19 = this.field11.fn8(new EventHelper2("Jump Flap", true));
   private final EventHelper2 field20 = this.field11.fn8(new EventHelper2("Bank On Turn", true));
   private final EventHelper2 field21 = this.field11.fn8(new EventHelper2("Sprint Spread", true));
   private final EventHelper4 field22 = this.fn1(new EventHelper4("Look"));
   private final EventHelper3 field23 = this.field22.fn8(new EventHelper3("Palette", "Style", "Style", "Theme", "Custom"));
   private final ColorSetting field24 = this.field22.fn8(new ColorSetting("Color", -1, false));
   private final ColorSetting field25 = this.field22.fn8(new ColorSetting("Tip Color", -4608513, false));
   private final EventHelper3 field26 = this.field22.fn8(new EventHelper3("Material", "Solid", "Solid", "Glass", "Neon", "Hologram"));
   private final NumberSetting field27 = this.field22.fn8(new NumberSetting("Opacity", 0.95, 0.1, 1.0, 0.05));
   private final EventHelper2 field28 = this.field22.fn8(new EventHelper2("Shading", true));
   private final EventHelper2 field29 = this.field22.fn8(new EventHelper2("Edge Glow", false));
   private final EventHelper2 field30 = this.field22.fn8(new EventHelper2("Iridescent", false));
   private final EventHelper2 field31 = this.field22.fn8(new EventHelper2("Feather Details", true));
   private final EventHelper4 field32 = this.fn1(new EventHelper4("Effects"));
   private final EventHelper3 field33 = this.field32
      .fn8(new EventHelper3("Particles", "Auto", "None", "Auto", "Feathers", "Sparkles", "Embers", "Petals", "Snow"));
   private final NumberSetting field34 = this.field32.fn8(new NumberSetting("Particle Rate", 1.0, 0.1, 4.0, 0.1, "x"));
   private final EventHelper2 field35 = this.field32.fn8(new EventHelper2("Flap Burst", true));
   private final EventHelper2 field36 = this.field32.fn8(new EventHelper2("Tip Trails", false));
   private final NumberSetting field37 = this.field32.fn8(new NumberSetting("Trail Length", 0.4, 0.1, 1.5, 0.05, "s"));
   private final EventHelper2 field38 = this.field32.fn8(new EventHelper2("Back Glow", false));
   private final EventHelper2 field39 = this.fn1(new EventHelper2("Other Players", true));
   private final EventHelper2 field40 = this.fn1(new EventHelper2("Hide With Elytra", true));
   private final Map<Integer, CoreHelper33> map1 = new HashMap<>();
   private final List<CoreHelper104> list1 = new ArrayList<>();
   private final Random field41 = new Random();
   private int[] arr1 = new int[2];
   private float floatVal1;
   private String str1;
   private float floatVal2;

   public Wings() {
      super("Wings", "Wings with nine styles, flapping physics, folding, banking and effects", Category.field1, SubCategory.field26);
      this.field24.fn1(() -> this.field23.fn98("Custom"));
      this.field25.fn1(() -> this.field23.fn98("Custom"));
      this.field17.fn1(this.field16::fn705);
      this.field37.fn1(this.field36::fn705);
      this.field34.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field33.fn98("None");
         if (var1 != null) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.field31.fn1(() -> fn23(this.field1.fn724()));
   }

   @Override
   public String fn84() {
      return this.field1.fn724();
   }

   @Override
   public void fn76() {
      this.map1.clear();
      this.list1.clear();
   }

   private static boolean fn23(String var0) {
      Module[] var1 = Category.fn120();
      boolean var10000 = var0.equals("Demon");
      if (var1 != null) {
         if (var10000) {
            return false;
         }

         var10000 = var0.equals("Dragon");
      }

      if (var1 != null) {
         if (var10000) {
            return false;
         }

         var10000 = var0.equals("Fairy");
      }

      if (var1 != null) {
         if (var10000) {
            return false;
         }

         var10000 = var0.equals("Butterfly");
      }

      return var1 == null ? var10000 : !var10000;
   }

   private int[] fn23(float var1) {
      EventHelper3 var5 = null;
      Module[] var2 = Category.fn120();
      int var10000 = ((UtilHelper3.fn28()) ? 1 : 0);
      if (var2 != null) {
         if (var10000 != 0) {
            return new int[]{UtilHelper3.fn4(var1), UtilHelper3.fn4(var1 + 0.35F)};
         }

         var10000 = ((this.field23.fn98("Theme")) ? 1 : 0);
      }

      label121: {
         if (var2 != null) {
            if (var10000 != 0) {
               return new int[]{SakuraBootstrap.fn625().fn49(var1), SakuraBootstrap.fn625().fn649()};
            }

            if (var2 == null) {
               break label121;
            }

            var10000 = ((this.field23.fn98("Custom")) ? 1 : 0);
         }

         if (var10000 != 0) {
            return new int[]{this.field24.fn50(var1), this.field25.fn50(var1 + 0.5F)};
         }

      }

      String var3 = this.field1.fn724();
      int var4 = -1;
      var10000 = var3.hashCode();
      label110:
      if (var2 != null) {
         switch (var10000) {
            case 65916619:
               var10000 = ((var3.equals("Demon")) ? 1 : 0);
               if (var2 == null) {
                  break label110;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 0;
               if (var2 != null) {
                  break;
               }
            case 2055055923:
               var10000 = ((var3.equals("Dragon")) ? 1 : 0);
               if (var2 == null) {
                  break label110;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 1;
               if (var2 != null) {
                  break;
               }
            case 67640757:
               var10000 = ((var3.equals("Fairy")) ? 1 : 0);
               if (var2 == null) {
                  break label110;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 2;
               if (var2 != null) {
                  break;
               }
            case 2006435411:
               var10000 = ((var3.equals("Butterfly")) ? 1 : 0);
               if (var2 == null) {
                  break label110;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 3;
               if (var2 != null) {
                  break;
               }
            case 1068910959:
               var10000 = ((var3.equals("Phoenix")) ? 1 : 0);
               if (var2 == null) {
                  break label110;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 4;
               if (var2 != null) {
                  break;
               }
            case 2080120488:
               var10000 = ((var3.equals("Energy")) ? 1 : 0);
               if (var2 == null) {
                  break label110;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 5;
               if (var2 != null) {
                  break;
               }
            case -1582753002:
               var10000 = ((var3.equals("Crystal")) ? 1 : 0);
               if (var2 == null) {
                  break label110;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 6;
               if (var2 != null) {
                  break;
               }
            case 2394141:
               var10000 = ((var3.equals("Mech")) ? 1 : 0);
               if (var2 == null) {
                  break label110;
               }

               if (var10000 != 0) {
                  var4 = 7;
               }
         }

         var10000 = var4;
      }

      if (var2 != null) {
         switch (var10000) {
            case 0:
               return new int[]{-12972520, -5238226};
            case 1:
               return new int[]{-14666977, -10499218};
            case 2:
               return new int[]{-4328193, -16917};
            case 3:
               return new int[]{-26066, -14937068};
            case 4:
               return new int[]{-8090, -50670};
            case 5:
               return new int[]{SakuraBootstrap.fn625().fn648(), SakuraBootstrap.fn625().fn649()};
            case 6:
               return new int[]{-2492673, -8408321};
            case 7:
               return new int[]{-4932405, -11643546};
            default:
               var10000 = 2;
         }
      }

      int[] var7 = new int[var10000];
      var7[0] = -1;
      var7[1] = -2304257;
      return var7;
   }

   private String fn139() {
      int var4 = 0;
      Module[] var1 = Category.fn120();
      Object var10000 = this.field33;
      if (var1 != null) {
         if (!this.field33.fn98("Auto")) {
            return this.field33.fn724();
         }

         var10000 = this.field1.fn724();
      }

      String var2 = (String)var10000;
      byte var3 = -1;
      var4 = (byte)((byte)(var2.hashCode()));
      label65:
      if (var1 != null) {
         switch (var4) {
            case 63408097:
               var4 = (byte)((var2.equals("Angel")) ? 1 : 0);
               if (var1 == null) {
                  break label65;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 0;
               if (var1 != null) {
                  break;
               }
            case 1068910959:
               var4 = (byte)((var2.equals("Phoenix")) ? 1 : 0);
               if (var1 == null) {
                  break label65;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 1;
               if (var1 != null) {
                  break;
               }
            case 67640757:
               var4 = (byte)((var2.equals("Fairy")) ? 1 : 0);
               if (var1 == null) {
                  break label65;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 2;
               if (var1 != null) {
                  break;
               }
            case 2080120488:
               var4 = (byte)((var2.equals("Energy")) ? 1 : 0);
               if (var1 == null) {
                  break label65;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 3;
               if (var1 != null) {
                  break;
               }
            case -1582753002:
               var4 = (byte)((var2.equals("Crystal")) ? 1 : 0);
               if (var1 == null) {
                  break label65;
               }

               if (var4 != 0) {
                  var3 = 4;
               }
         }

         var4 = var3;
      }
      return switch (var4) {
         case 0 -> "Feathers";
         case 1 -> "Embers";
         case 2, 3, 4 -> "Sparkles";
         default -> "None";
      };
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      Module[] var3 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var3 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      if (var10000.field_1687 != null) {
         double var4;
         float var6;
         label83: {
            label82: {
               var4 = UtilHelper1.fn19();
               var6 = Math.min(0.05F, UtilHelper1.fn18());
               if (var3 != null) {
                  if (mcObj1.field_1690.method_31044().method_31034()) {
                     break label82;
                  }

                  this.fn1(mcObj1.field_1724, var2, var6, var4, 0.0F);
               }

               if (var3 != null) {
                  break label83;
               }
            }

            this.fn1(this.fn1(mcObj1.field_1724, var4), mcObj1.field_1724, var2, var6);
         }

         boolean var10 = this.field39.fn705();
         label73:
         if (var3 != null) {
            if (var10) {
               int var7 = 0;

               for (class_1657 var9 : mcObj1.field_1687.method_18456()) {
                  if (var3 == null) {
                     break label73;
                  }

                  label95: {
                     class_1657 var11 = var9;
                     if (var3 != null) {
                        if (var9 == mcObj1.field_1724) {
                           break label95;
                        }

                        var11 = var9;
                     }

                     int var12 = ((var11.method_5767()) ? 1 : 0);
                     if (var3 != null) {
                        if (var12 != 0) {
                           break label95;
                        }

                        var12 = ((var9.method_5805()) ? 1 : 0);
                     }

                     if (var3 != null) {
                        if (var12 == 0) {
                           break label95;
                        }

                        double var13;
                        var12 = (var13 = var9.method_5858(mcObj1.field_1724) - 2304.0) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
                     }

                     if (var3 != null) {
                        if (var12 > 0) {
                           break label95;
                        }

                        this.fn1(var9, var2, var6, var4, (var7 + 1) * 0.37F);
                        var12 = ++var7;
                     }

                     if (var12 >= 10 && var3 != null) {
                        break;
                     }
                  }

                  if (var3 == null) {
                     break;
                  }
               }
            }

            this.map1.values().removeIf(var2x -> {
               Module[] var3x = Category.fn120();
               double var4x;
               int var10000x = (var4x = var4 - var2x.doubleVal6 - 3.0) == 0.0 ? 0 : (var4x < 0.0 ? -1 : 1);
               if (var3x != null) {
                  var10000x = var10000x > 0 ? 1 : 0;
               }

               return var10000x != 0;
            });
         }

         this.fn22(var6);
      }
   }

   private CoreHelper33 fn1(class_1657 var1, double var2) {
      CoreHelper33 var4 = this.map1.computeIfAbsent(var1.method_5628(), var0 -> new CoreHelper33());
      var4.doubleVal6 = var2;
      return var4;
   }

   private void fn1(CoreHelper33 var1, class_1657 var2, float var3, float var4) {
      double var27 = 0.0;
      EventHelper2 var28 = null;
      double var31 = 0.0;
      double var32 = 0.0;
      Module[] var5;
      class_243 var6;
      double var7;
      byte var9;
      int var24;
      Module[] var10000 = Category.fn120();
      var6 = var2.method_18798();
      var7 = Math.hypot(var6.field_1352, var6.field_1350) * 20.0;
      var9 = (byte)((var2.method_24828()) ? 1 : 0);
      var5 = var10000;
      var24 = ((var2.method_6128()) ? 1 : 0);
      label215:
      if (var5 != null) {
         label202:
         if (var24 == 0) {
            label219: {
               var24 = ((this.field18.fn705()) ? 1 : 0);
               if (var5 != null) {
                  if (var24 == 0) {
                     break label219;
                  }

                  var24 = var9;
               }

               if (var5 != null) {
                  if (var24 != 0) {
                     break label219;
                  }

                  double var35;
                  var24 = (var35 = var6.field_1351 - -0.45) == 0.0 ? 0 : (var35 < 0.0 ? -1 : 1);
               }

               if (var5 == null) {
                  break label215;
               }

               if (var24 < 0) {
                  break label202;
               }
            }

            var24 = 0;
            break label215;
         }

         var24 = 1;
      }

      int var10;
      label195: {
         label194: {
            var10 = var24;
            var24 = var9;
            if (var5 != null) {
               if (var9 == 0) {
                  break label194;
               }

               double var36;
               var24 = (var36 = var7 - 0.4) == 0.0 ? 0 : (var36 < 0.0 ? -1 : 1);
            }

            if (var24 < 0) {
               var1.doubleVal5 += var4;
               if (var5 != null) {
                  break label195;
               }
            }
         }

         var1.doubleVal5 = 0.0;
      }

      label185: {
         label184: {
            var24 = ((this.field16.fn705()) ? 1 : 0);
            if (var5 != null) {
               if (var24 == 0) {
                  break label184;
               }

               var27 = var1.doubleVal5;
               if (var5 == null) {
                  break label185;
               }

               double var37;
               var24 = (var37 = var1.doubleVal5 - this.field17.fn718()) == 0.0 ? 0 : (var37 < 0.0 ? -1 : 1);
            }

            if (var24 > 0) {
               var27 = 1.0;
               break label185;
            }
         }

         var27 = 0.0;
      }

      double var11 = var27;
      double var10002 = var11 - var1.doubleVal1;
      double var10004 = var11;
      if (var5 != null) {
         var10004 = var11 > var1.doubleVal1 ? 2.2 : 6.0;
      }

      var1.doubleVal1 = var1.doubleVal1 + var10002 * (1.0 - Math.exp(-var10004 * var4));
      String var15 = null;
      label173:
      if (var5 != null) {
         if (this.field19.fn705()) {
            if (var5 == null) {
               break label173;
            }

            label169:
            if (var1.flag1) {
               var24 = var9;
               if (var5 != null) {
                  if (var9 != 0) {
                     break label169;
                  }

                  if (var5 == null) {
                     break label173;
                  }

                  double var38;
                  var24 = (var38 = var6.field_1351 - 0.1) == 0.0 ? 0 : (var38 < 0.0 ? -1 : 1);
               }

               if (var24 > 0) {
                  var1.doubleVal3 = 1.0;
                  var1.doubleVal1 = Math.min(var1.doubleVal1, 0.3);
               }
            }
         }

         var1.flag1 = (var9 != 0);
         var1.doubleVal3 = var1.doubleVal3 * Math.exp(-3.2 * var4);
         var15 = this.field12.fn724();
      }
      int var16 = -1;
      var24 = var15.hashCode();
      label158:
      if (var5 != null) {
         switch (var24) {
            case 1964277295:
               var24 = ((var15.equals("Always")) ? 1 : 0);
               if (var5 == null) {
                  break label158;
               }

               if (var24 == 0) {
                  break;
               }

               var16 = 0;
               if (var5 != null) {
                  break;
               }
            case 69916956:
               var24 = ((var15.equals("Hover")) ? 1 : 0);
               if (var5 == null) {
                  break label158;
               }

               if (var24 == 0) {
                  break;
               }

               var16 = 1;
               if (var5 != null) {
                  break;
               }
            case -1808614770:
               var24 = ((var15.equals("Static")) ? 1 : 0);
               if (var5 == null) {
                  break label158;
               }

               if (var24 != 0) {
                  var16 = 2;
               }
         }

         var24 = var16;
      }

      label224: {
         if (var5 != null) {
            switch (var24) {
               case 0:
                  var32 = 4.5;
                  break label224;
               case 1:
                  var32 = 9.0;
                  break label224;
               case 2:
                  var32 = 0.8;
                  break label224;
               default:
                  var24 = var10;
            }
         }

         if (var5 != null) {
            if (var24 != 0) {
               var32 = 1.2;
               break label224;
            }

            var24 = var9;
         }

         double var10001;
         label225: {
            if (var5 != null) {
               if (var24 == 0) {
                  var32 = 5.5;
                  break label224;
               }

               var31 = var7;
               var10001 = 0.5;
               if (var5 == null) {
                  break label225;
               }

               double var39;
               var24 = (var39 = var7 - 0.5) == 0.0 ? 0 : (var39 < 0.0 ? -1 : 1);
            }

            if (var24 <= 0) {
               var32 = 1.1;
               break label224;
            }

            var31 = 2.6;
            var10001 = Math.min(2.0, var7 * 0.25);
         }

         var32 = var31 + var10001;
      }

      double var13 = var32;
      if (this.field1.fn98("Fairy")) {
         var13 *= 2.6;
      }

      label117: {
         label227: {
            double var23 = Math.sin(var1.doubleVal2);
            var1.doubleVal2 = var1.doubleVal2 + var4 * var13 * this.field13.fn718() * Math.PI * 2.0;
            double var40;
            var24 = (var40 = var23 - 0.0) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
            if (var5 != null) {
               if (var24 <= 0) {
                  break label227;
               }

               double var41;
               var24 = (var41 = Math.sin(var1.doubleVal2) - 0.0) == 0.0 ? 0 : (var41 < 0.0 ? -1 : 1);
            }

            if (var5 == null) {
               break label117;
            }

            if (var24 <= 0) {
               var24 = 1;
               break label117;
            }
         }

         var24 = 0;
      }

      float var18;
      label106: {
         int var17 = var24;
         var1.flag2 = (var17 != 0);
         var18 = class_3532.method_17821(var3, var2.field_6220, var2.field_6283);
         CoreHelper33 var34 = var1;
         if (var5 != null) {
            if (!Float.isNaN(var1.floatVal1) && this.field20.fn705()) {
               double var19 = class_3532.method_15393(var18 - var1.floatVal1) / Math.max(0.001, (double)var4);
               double var21 = Math.max(-0.45, Math.min(0.45, var19 * 0.004));
               var1.doubleVal4 = var1.doubleVal4 + (var21 - var1.doubleVal4) * (1.0 - Math.exp(-6.0F * var4));
               if (var5 != null) {
                  break label106;
               }
            }

            var34 = var1;
         }

         var34.doubleVal4 = var1.doubleVal4 * Math.exp(-6.0F * var4);
      }

      var1.floatVal1 = var18;
   }

   private double[] fn1(CoreHelper33 var1, class_1657 var2) {
      double var18 = 0.0;
      double var19 = 0.0;
      int var20 = 0;
      Module[] var3;
      double var5;
      byte var7;
      int var16;
      Module[] var10000 = Category.fn120();
      class_243 var4 = var2.method_18798();
      var3 = var10000;
      var5 = Math.hypot(var4.field_1352, var4.field_1350) * 20.0;
      var7 = (byte)((var2.method_24828()) ? 1 : 0);
      var16 = ((var2.method_6128()) ? 1 : 0);
      label126:
      if (var3 != null) {
         label113:
         if (var16 == 0) {
            label130: {
               var16 = ((this.field18.fn705()) ? 1 : 0);
               if (var3 != null) {
                  if (var16 == 0) {
                     break label130;
                  }

                  var16 = var7;
               }

               if (var3 != null) {
                  if (var16 != 0) {
                     break label130;
                  }

                  double var22;
                  var16 = (var22 = var4.field_1351 - -0.45) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
               }

               if (var3 == null) {
                  break label126;
               }

               if (var16 < 0) {
                  break label113;
               }
            }

            var16 = 0;
            break label126;
         }

         var16 = 1;
      }

      int var8;
      var8 = var16;
      String var11 = this.field12.fn724();
      byte var12 = -1;
      var16 = var11.hashCode();
      label106:
      if (var3 != null) {
         switch (var16) {
            case 1964277295:
               var16 = ((var11.equals("Always")) ? 1 : 0);
               if (var3 == null) {
                  break label106;
               }

               if (var16 == 0) {
                  break;
               }

               var12 = 0;
               if (var3 != null) {
                  break;
               }
            case 69916956:
               var16 = ((var11.equals("Hover")) ? 1 : 0);
               if (var3 == null) {
                  break label106;
               }

               if (var16 == 0) {
                  break;
               }

               var12 = 1;
               if (var3 != null) {
                  break;
               }
            case -1808614770:
               var16 = ((var11.equals("Static")) ? 1 : 0);
               if (var3 == null) {
                  break label106;
               }

               if (var16 != 0) {
                  var12 = 2;
               }
         }

         var16 = var12;
      }

      label133: {
         if (var3 != null) {
            switch (var16) {
               case 0:
                  var19 = 0.45;
                  break label133;
               case 1:
                  var19 = 0.3;
                  break label133;
               case 2:
                  var19 = 0.0;
                  break label133;
               default:
                  var16 = var8;
            }
         }

         if (var3 != null) {
            if (var16 != 0) {
               var19 = 0.07;
               break label133;
            }

            var16 = var7;
         }

         double var10001;
         label134: {
            if (var3 != null) {
               if (var16 == 0) {
                  var19 = 0.55;
                  break label133;
               }

               var18 = var5;
               var10001 = 0.5;
               if (var3 == null) {
                  break label134;
               }

               double var23;
               var16 = (var23 = var5 - 0.5) == 0.0 ? 0 : (var23 < 0.0 ? -1 : 1);
            }

            if (var16 <= 0) {
               var19 = 0.03;
               break label133;
            }

            var18 = 0.16;
            var10001 = Math.min(0.2, var5 * 0.025);
         }

         var19 = var18 + var10001;
      }

      double var9 = var19 * this.field14.fn718();
      double var15 = Math.toRadians(this.field7.fn718());
      if (var8 != 0) {
         var15 -= 0.15;
      }

      double var13;
      var13 = Math.toRadians(this.field8.fn718());
      var20 = ((this.field21.fn705()) ? 1 : 0);
      label65:
      if (var3 != null) {
         if (var20 != 0) {
            var20 = ((var2.method_5624()) ? 1 : 0);
            if (var3 == null) {
               break label65;
            }

            if (var20 != 0) {
               var13 *= 0.6;
            }
         }

         var20 = 3;
      }

      double[] var21 = new double[var20];
      var21[0] = var9;
      var21[1] = var15;
      var21[2] = var13;
      return var21;
   }

   private void fn1(class_1657 var1, float var2, float var3, double var4, float var6) {
      int var59 = 0;
      Module[] var7 = Category.fn120();
      Wings var10000 = this;
      if (var7 != null) {
         if (this.field40.fn705()) {
            boolean var55 = var1.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833);
            if (var7 != null) {
               if (var55) {
                  return;
               }

               var55 = var1.method_6128();
            }

            if (var55) {
               return;
            }
         }

         var10000 = this;
      }

      CoreHelper33 var8 = var10000.fn1(var1, var4);
      this.fn1(var8, var1, var2, var3);
      double[] var9 = this.fn1(var8, var1);
      double var10 = var9[0];
      double var12 = var9[1];
      double var14 = var9[2];
      float var16 = (float)var4 + var6 * 10.0F;
      double var17 = this.field15.fn705() ? Math.sin(var16 * 1.3) * 0.04 : 0.0;
      double var19 = Math.sin(var8.doubleVal2) * var10 + var8.doubleVal3 * 0.55 * Math.sin(var8.doubleVal2 * 0.5 + 1.2) + var17;
      double var21 = Math.max(0.0, Math.min(1.0, var8.doubleVal1 - var8.doubleVal3 * 0.8));
      float var23 = class_3532.method_17821(var2, var1.field_6220, var1.field_6283);
      double var24 = Math.toRadians(var23);
      double var26 = Math.sin(var24);
      double var28 = -Math.cos(var24);
      double var30 = -Math.cos(var24);
      double var32 = -Math.sin(var24);
      class_243 var34 = var1.method_30950(var2);
      boolean var35 = var1.method_18276();
      double var36 = var34.field_1351 + var1.method_17682() * (var35 ? 0.72 : 0.76) + this.field9.fn718();
      double var56 = 0.14;
      double var10001 = this.field10.fn718();
      if (var7 != null) {
         var56 = 0.14 + var10001;
         var10001 = var35 ? 0.12 : 0.0;
      }

      double var38 = var56 + var10001;
      this.arr1 = this.fn23(var6);
      this.floatVal1 = this.field27.fn718();
      this.str1 = this.field26.fn724();
      String var40 = null;
      if (var7 != null) {
         if (this.field38.fn705()) {
            WorldFxRenderer.fn2(
               NetEnum2.field1,
               var34.field_1352 + var26 * (var38 + 0.1),
               var36 - 0.1,
               var34.field_1350 + var28 * (var38 + 0.1),
               1.6F * this.field3.fn718(),
               0.0F,
               UtilHelper3_2.fn2(this.arr1[0], 0.35F),
               true
            );
         }

         var40 = this.field1.fn724();
      }
      int var41 = 0;

      do {
         int var58 = var41;

         double[] var51;
         CoreHelper62 var54;
         label149: {
            label148:
            while (true) {
               if (var58 >= 2) {
                  return;
               }

               double var42 = var41 == 0 ? 1.0 : -1.0;
               double var44 = this.field20.fn705() ? var8.doubleVal4 * var42 : 0.0;
               double var46 = var12 + var19 + var44;
               double var48 = var14 * (1.0 - var21) + var21 * Math.toRadians(8.0);
               if (var7 != null) {
                  if (var40.equals("Butterfly")) {
                     double var50 = 0.5 + 0.5 * Math.sin(var8.doubleVal2);
                     var48 = Math.toRadians(12.0) + (1.0 - var50) * Math.toRadians(62.0) * Math.min(1.5, var10 * 3.0 + 0.3) + var21 * Math.toRadians(40.0);
                     var46 = var12 + var17 + var44;
                  }

                  var46 = var46 * (1.0 - var21) - 0.25 * var21;
               }

               var54 = this.fn1(
                  var34.field_1352 + var26 * var38 + var30 * var42 * 0.1,
                  var36,
                  var34.field_1350 + var28 * var38 + var32 * var42 * 0.1,
                  var30 * var42,
                  var32 * var42,
                  var26,
                  var28,
                  var46,
                  var48,
                  var42
               );
               byte var53 = -1;
               var59 = (byte)((byte)(var40.hashCode()));
               label113:
               if (var7 != null) {
                  switch (var59) {
                     case 65916619:
                        var59 = (byte)((var40.equals("Demon")) ? 1 : 0);
                        if (var7 == null) {
                           break label113;
                        }

                        if (var59 == 0) {
                           break;
                        }

                        var53 = 0;
                        if (var7 != null) {
                           break;
                        }
                     case 2055055923:
                        var59 = (byte)((var40.equals("Dragon")) ? 1 : 0);
                        if (var7 == null) {
                           break label113;
                        }

                        if (var59 == 0) {
                           break;
                        }

                        var53 = 1;
                        if (var7 != null) {
                           break;
                        }
                     case 67640757:
                        var59 = (byte)((var40.equals("Fairy")) ? 1 : 0);
                        if (var7 == null) {
                           break label113;
                        }

                        if (var59 == 0) {
                           break;
                        }

                        var53 = 2;
                        if (var7 != null) {
                           break;
                        }
                     case 2006435411:
                        var59 = (byte)((var40.equals("Butterfly")) ? 1 : 0);
                        if (var7 == null) {
                           break label113;
                        }

                        if (var59 != 0) {
                           var53 = 3;
                        }
                  }

                  var59 = var53;
               }
               var51 = switch (var59) {
                  case 0, 1 -> this.fn1(var54, var21, var40.equals("Dragon"), var16, var6);
                  case 2, 3 -> this.fn2(var54, var21, var40.equals("Butterfly"), var16, var6);
                  default -> this.fn1(var54, var21, var40, var16, var6);
               };
               if (var7 == null) {
                  break label149;
               }

               if (!this.field36.fn705()) {
                  break;
               }

               Deque var52 = var8.list1.get(var41);
               var52.addLast(new double[]{var51[0], var51[1], var51[2], var4});

               while (!var52.isEmpty()) {
                  double var62;
                  var58 = (var62 = var4 - ((double[])var52.peekFirst())[3] - this.field37.fn718()) == 0.0 ? 0 : (var62 < 0.0 ? -1 : 1);
                  if (var7 == null) {
                     continue label148;
                  }

                  if (var58 <= 0) {
                     break;
                  }

                  var52.pollFirst();
                  if (var7 == null) {
                     break;
                  }
               }

               this.fn1(var52, var4);
               break;
            }

            break;
         }

         this.fn1(var51, var54, var3, false);
         var41++;
      } while (var7 != null);
   }

   private CoreHelper62 fn1(
      double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17, double var19
   ) {
      double var21 = Math.cos(var17);
      double var23 = Math.sin(var17);
      double var25 = var7 * var21 + var11 * var23;
      double var27 = var9 * var21 + var13 * var23;
      double var29 = Math.cos(var15);
      double var31 = Math.sin(var15);
      CoreHelper62 var33 = new CoreHelper62();
      var33.doubleVal1 = var1;
      var33.doubleVal2 = var3;
      var33.doubleVal3 = var5;
      var33.doubleVal4 = var25 * var29;
      var33.doubleVal5 = var31;
      var33.doubleVal6 = var27 * var29;
      var33.doubleVal7 = -var25 * var31;
      var33.doubleVal8 = var29;
      var33.doubleVal9 = -var27 * var31;
      var33.doubleVal10 = var33.doubleVal5 * var33.doubleVal9 - var33.doubleVal6 * var33.doubleVal8;
      var33.doubleVal11 = var33.doubleVal6 * var33.doubleVal7 - var33.doubleVal4 * var33.doubleVal9;
      var33.doubleVal12 = var33.doubleVal4 * var33.doubleVal8 - var33.doubleVal5 * var33.doubleVal7;
      double var34 = Math.abs(var33.doubleVal10 * 0.3 + var33.doubleVal11 * 0.85 + var33.doubleVal12 * 0.42);
      this.floatVal2 = this.field28.fn705() ? (float)(0.55 + 0.45 * var34) : 1.0F;
      return var33;
   }

   private double[] fn1(CoreHelper62 var1, double var2, String var4, float var5, float var6) {
      float var51 = 0.0F;
      int var57 = 0;
      boolean var59 = false;
      int var62 = 0;
      double var64 = 0.0;
      double var66 = 0.0;
      double var67 = 0.0;
      float var70 = 0.0F;
      int var72 = 0;
      double[] var73 = null;
      Module[] var10000 = Category.fn120();
      double var8 = this.field3.fn718();
      Module[] var7 = var10000;
      double var10 = this.field4.fn718() * var8;
      double[][] var12 = new double[][]{{0.0, 0.0}, {0.32, 0.16}, {0.72, 0.26}, {1.1, 0.14}};
      double[][] var13 = new double[][]{{0.0, 0.0}, {0.14, -0.06}, {0.22, -0.34}, {0.2, -0.68}};
      double[][] var14 = new double[4][2];
      int var15 = 0;

      while (true) {
         if (var15 < 4) {
            var14[var15][0] = (var12[var15][0] + (var13[var15][0] - var12[var15][0]) * var2) * var10;
            double[] var10000_d = var14[var15];
            if (var7 == null) {
               break;
            }

            var10000_d[1] = (var12[var15][1] + (var13[var15][1] - var12[var15][1]) * var2) * var8;
            var15++;
            if (var7 != null) {
               continue;
            }
         }

         break;
      }

      String var16 = this.field6.fn724();
      byte var17 = -1;
      int var57_h = var16.hashCode();
      label284:
      if (var7 != null) {
         switch (var57_h) {
            case 76596:
               var57 = var16.equals("Low") ? 1 : 0;
               if (var7 == null) {
                  break label284;
               }

               if (var57 == 0) {
                  break;
               }

               var17 = 0;
               if (var7 != null) {
                  break;
               }
            case 2249154:
               var57 = var16.equals("High") ? 1 : 0;
               if (var7 == null) {
                  break label284;
               }

               if (var57 != 0) {
                  var17 = 1;
               }
         }

         var57 = var17;
      }

      if (var7 != null) {
         switch (var57) {
            case 0:
               var57 = 8;
               break;
            case 1:
               var57 = 17;
               break;
            default:
               var57 = 12;
         }
      }

      label269: {
         var15 = var57;
         int var58 = ((var4.equals("Mech")) ? 1 : 0);
         if (var7 != null) {
            if (var58 == 0) {
               break label269;
            }

            var58 = Math.max(6, var15 * 2 / 3);
         }

         var15 = var58;
      }

      label263: {
         label297: {
            var51 = (float)(this.field5.fn718() * var8);
            var59 = var4.equals("Energy");
            if (var7 != null) {
               if (var59) {
                  break label297;
               }

               var59 = var4.equals("Mech");
            }

            if (var7 == null) {
               break label263;
            }

            if (!var59) {
               var59 = true;
               break label263;
            }
         }

         var59 = false;
      }

      boolean var18 = var59;
      double[] var19 = null;
      int var20 = 0;

      label251:
      while (true) {
         int var60 = var20;
         int var10001 = ((var18) ? 1 : 0);

         label249:
         while (true) {
            if (var10001 != 0) {
               var10001 = (byte)3;
               if (var7 != null) {
               }
            } else {
               var10001 = (byte)1;
            }

            if (var60 >= var10001) {
               break label251;
            }

            label299: {
               int var61 = var20;
               if (var7 != null) {
                  if (var20 == 0) {
                     var62 = var15;
                     break label299;
                  }

                  var61 = var20;
               }

               var10001 = 1;
               if (var7 != null) {
                  if (var61 == 1) {
                     var62 = Math.max(4, var15 * 7 / 10);
                     break label299;
                  }

                  var61 = 3;
                  var10001 = var15 / 2;
               }

               var62 = Math.max(var61, var10001);
            }

            int var21;
            label235: {
               var21 = var62;
               int var63 = var20;
               if (var7 != null) {
                  if (var20 == 0) {
                     var64 = 1.0;
                     break label235;
                  }

                  var63 = var20;
               }

               var64 = var63 == 1 ? 0.9 : 0.78;
            }

            double var22;
            label229: {
               var22 = var64;
               int var65 = var20;
               if (var7 != null) {
                  if (var20 == 0) {
                     var66 = 1.0;
                     break label229;
                  }

                  var65 = var20;
               }

               var66 = var65 == 1 ? 0.5 : 0.28;
            }

            double var24 = var66;
            int var26 = 0;

            while (var26 < var21) {
               label219: {
                  var60 = var21;
                  if (var7 != null) {
                     var10001 = 1;
                     if (var7 == null) {
                        continue label249;
                     }

                     if (var21 == 1) {
                        var67 = 0.0;
                        break label219;
                     }

                     var60 = var26;
                  }

                  var67 = (double)var60 / (var21 - 1) * var22;
               }

               double var27 = var67;
               double var29 = var4.equals("Mech") ? Math.max(0.0, Math.min(1.0, var2 * 1.4 - var27 * 0.4)) : var2;
               double[] var31 = fn1(var14, var27);
               double var32 = Math.toRadians(-100.0 + 85.0 * Math.pow(var27, 1.4));
               double var34 = Math.toRadians(-95.0 + 8.0 * var27);
               double var68 = var32;
               double var76 = (var34 - var32) * var29;
               if (var7 != null) {
                  var68 = var32 + var76;
                  var76 = var20 > 0 ? Math.toRadians(4.0) : 0.0;
               }

               double var36 = var68 + var76;
               double var38 = 0.62 * (0.72 + 0.55 * Math.pow(var27, 1.6));
               double var40 = 0.75 * (0.8 + 0.2 * var27);
               double var42 = (var38 + (var40 - var38) * var29) * var51 * var24;
               if (var4.equals("Phoenix")) {
                  var42 *= 1.0 + 0.08 * Math.sin(var5 * 12.0F + var26 * 1.7);
               }

               double var44;
               label208: {
                  var44 = var31[1] + (var20 > 0 ? 0.02 * var20 * var8 : 0.0);
                  int var69 = var20;
                  if (var7 != null) {
                     if (var20 == 0) {
                        var70 = 0.88F;
                        break label208;
                     }

                     var69 = var20;
                  }

                  var70 = var69 == 1 ? 0.96F : 1.0F;
               }

               float var46 = var70;
               int var47 = this.arr1[0];
               int var48 = this.arr1[1];
               Wings var71 = this;
               if (var7 != null) {
                  if (this.field30.fn705()) {
                     float var49 = (float)Math.sin(var5 * 1.4 + var26 * 0.35 + var20) * 0.09F;
                     var47 = UtilHelper3_2.fn5(var47, var49);
                     var48 = UtilHelper3_2.fn5(var48, var49 + 0.05F);
                  }

                  var71 = this;
               }

               double var10002 = var31[0];
               double var10006 = 0.05;
               double var10007 = var8;
               if (var7 != null) {
                  var10006 = 0.05 * var8;
                  var10007 = var20 == 0 ? 1.0 : 1.2;
               }

               var10006 *= var10007;
               var10007 = 0.085;
               double var10008 = var8;
               if (var7 != null) {
                  var10007 = 0.085 * var8;
                  var10008 = var20 == 0 ? 1.0 : 1.25;
               }

               double[] var55 = var71.fn1(var1, var10002, var44, var36, var42, var10006, var10007 * var10008, var47, var48, var4, var46, var26, var5);
               if (var7 != null) {
                  if (var20 == 0 && var26 == var21 - 1) {
                     var19 = var55;
                  }

                  var26++;
               }

               if (var7 == null) {
                  break;
               }
            }

            var20++;
            if (var7 == null) {
               break label251;
            }
            break;
         }
      }

      var20 = 0;

      label185: {
         while (true) {
            if (var20 < 3) {
               double var53 = var14[var20][0];
               double var23 = var14[var20][1];
               double var25 = var14[var20 + 1][0];
               double var54 = var14[var20 + 1][1];
               var72 = ((this.str1.equals("Neon")) ? 1 : 0);
               if (var7 == null) {
                  break;
               }

               label179: {
                  label304: {
                     if (var7 != null) {
                        if (var72 != 0) {
                           break label304;
                        }

                        var72 = ((this.str1.equals("Hologram")) ? 1 : 0);
                     }

                     if (var7 != null) {
                        if (var72 != 0) {
                           break label304;
                        }

                        var72 = ((var4.equals("Energy")) ? 1 : 0);
                     }

                     if (var72 == 0) {
                        this.fn1(
                           var1,
                           var53,
                           var23,
                           var25,
                           var54,
                           0.035 * var8,
                           UtilHelper3_2.fn2(UtilHelper3_2.fn6(this.arr1[0], this.floatVal2 * 0.92F), this.floatVal1)
                        );
                        if (var7 != null) {
                           break label179;
                        }
                     }
                  }

                  WorldFxRenderer.fn2(
                     var1.fn3(var53, var23),
                     var1.fn4(var53, var23),
                     var1.fn5(var53, var23),
                     var1.fn3(var25, var54),
                     var1.fn4(var25, var54),
                     var1.fn5(var25, var54),
                     (float)(0.05 * var8),
                     UtilHelper3_2.fn2(UtilHelper3_2.fn1(this.arr1[0], -1, 0.5F), this.floatVal1)
                  );
               }

               var20++;
               if (var7 != null) {
                  continue;
               }
            }

            var73 = var19;
            if (var7 == null) {
               break label185;
            }

            if (var19 != null) {
               return var19;
            }

            var72 = 3;
            break;
         }

         var73 = new double[var72];
         var73[0] = var1.fn3(var14[3][0], var14[3][1]);
         var73[1] = var1.fn4(var14[3][0], var14[3][1]);
      }

      var73[2] = var1.fn5(var14[3][0], var14[3][1]);
      return var73;
   }

   private static double[] fn1(double[][] var0, double var1) {
      double var3 = var1 * 3.0;
      int var5 = Math.min(2, (int)Math.floor(var3));
      double var6 = var3 - var5;
      return new double[]{var0[var5][0] + (var0[var5 + 1][0] - var0[var5][0]) * var6, var0[var5][1] + (var0[var5 + 1][1] - var0[var5][1]) * var6};
   }

   private double[] fn1(
      CoreHelper62 var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      int var14,
      int var15,
      String var16,
      float var17,
      int var18,
      float var19
   ) {
      Module[] var20;
      double var25;
      double var27;
      double var29;
      double var31;
      double var33;
      double var35;
      double var37;
      double var39;
      double var41;
      double var43;
      double var45;
      double var47;
      float var49;
      float var50;
      boolean var51;
      float var52;
      int var88;
      double var21 = Math.cos(var6);
      double var23 = Math.sin(var6);
      var25 = var1.doubleVal4 * var21 + var1.doubleVal7 * var23;
      var27 = var1.doubleVal5 * var21 + var1.doubleVal8 * var23;
      var29 = var1.doubleVal6 * var21 + var1.doubleVal9 * var23;
      var31 = -var1.doubleVal4 * var23 + var1.doubleVal7 * var21;
      var33 = -var1.doubleVal5 * var23 + var1.doubleVal8 * var21;
      var35 = -var1.doubleVal6 * var23 + var1.doubleVal9 * var21;
      var37 = var1.fn3(var2, var4);
      Module[] var10000 = Category.fn120();
      var39 = var1.fn4(var2, var4);
      var41 = var1.fn5(var2, var4);
      var43 = var37 + var25 * var8;
      var45 = var39 + var27 * var8;
      var47 = var41 + var29 * var8;
      var49 = this.floatVal2 * var17;
      var20 = var10000;
      var50 = this.floatVal1;
      var51 = false;
      var52 = var50;
      String var53 = this.str1;
      int var54 = -1;
      var88 = var53.hashCode();
      label130:
      if (var20 != null) {
         switch (var88) {
            case 68884316:
               var88 = ((var53.equals("Glass")) ? 1 : 0);
               if (var20 == null) {
                  break label130;
               }

               if (var88 == 0) {
                  break;
               }

               var54 = 0;
               if (var20 != null) {
                  break;
               }
            case 2424310:
               var88 = ((var53.equals("Neon")) ? 1 : 0);
               if (var20 == null) {
                  break label130;
               }

               if (var88 == 0) {
                  break;
               }

               var54 = 1;
               if (var20 != null) {
                  break;
               }
            case -440373695:
               var88 = ((var53.equals("Hologram")) ? 1 : 0);
               if (var20 == null) {
                  break label130;
               }

               if (var88 != 0) {
                  var54 = 2;
               }
         }

         var88 = var54;
      }

      if (var20 != null) {
         switch (var88) {
            case 0:
               var52 = var50 * 0.45F;
               if (var20 != null) {
                  break;
               }
            case 1:
               var52 = var50 * 0.2F;
               if (var20 != null) {
                  break;
               }
            case 2:
               var52 = var50 * (0.35F + 0.25F * (float)Math.sin(var18 * 1.3 + var19 * 8.0F));
               var51 = true;
         }

         var88 = UtilHelper3_2.fn2(UtilHelper3_2.fn6(var14, var49), var52);
      }

      int var73 = var88;
      var54 = UtilHelper3_2.fn2(UtilHelper3_2.fn6(UtilHelper3_2.fn1(var14, var15, 0.55F), var49), var52);
      int var55 = UtilHelper3_2.fn2(UtilHelper3_2.fn6(var15, var49), var52);
      byte var89 = (byte)((var16.equals("Energy")) ? 1 : 0);
      if (var20 != null) {
         if (var89 == 0) {
            double var75 = var37 + var25 * var8 * 0.55;
            double var76 = var39 + var27 * var8 * 0.55;
            double var60 = var41 + var29 * var8 * 0.55;
            int var91 = ((var16.equals("Crystal")) ? 1 : 0);
            if (var20 != null) {
               if (var91 != 0) {
                  double var78 = var37 + var25 * var8 * 0.35;
                  double var80 = var39 + var27 * var8 * 0.35;
                  double var82 = var41 + var29 * var8 * 0.35;
                  double var83 = var12 * 1.1;
                  WorldFxRenderer.fn1(
                     var37,
                     var39,
                     var41,
                     var73,
                     var78 + var31 * var83,
                     var80 + var33 * var83,
                     var82 + var35 * var83,
                     var54,
                     var43,
                     var45,
                     var47,
                     var55,
                     var78 - var31 * var83,
                     var80 - var33 * var83,
                     var82 - var35 * var83,
                     var54,
                     var51
                  );
                  int var85 = UtilHelper3_2.fn2(UtilHelper3_2.fn1(var15, -1, 0.6F), var50 * 0.8F);
                  float var87 = (float)(0.012 * this.field3.fn718());
                  WorldFxRenderer.fn2(var37, var39, var41, var78 + var31 * var83, var80 + var33 * var83, var82 + var35 * var83, var87, var85);
                  WorldFxRenderer.fn2(var78 + var31 * var83, var80 + var33 * var83, var82 + var35 * var83, var43, var45, var47, var87, var85);
                  WorldFxRenderer.fn2(var43, var45, var47, var78 - var31 * var83, var80 - var33 * var83, var82 - var35 * var83, var87, var85);
                  WorldFxRenderer.fn2(var78 - var31 * var83, var80 - var33 * var83, var82 - var35 * var83, var37, var39, var41, var87, var85);
                  return new double[]{var43, var45, var47};
               }

               var91 = ((var16.equals("Mech")) ? 1 : 0);
            }

            if (var91 != 0) {
               double var77 = var12 * 0.95;
               WorldFxRenderer.fn1(
                  var37 + var31 * var77,
                  var39 + var33 * var77,
                  var41 + var35 * var77,
                  var73,
                  var37 - var31 * var77,
                  var39 - var33 * var77,
                  var41 - var35 * var77,
                  var73,
                  var43 - var31 * var77 * 0.75,
                  var45 - var33 * var77 * 0.75,
                  var47 - var35 * var77 * 0.75,
                  var55,
                  var43 + var31 * var77 * 0.75,
                  var45 + var33 * var77 * 0.75,
                  var47 + var35 * var77 * 0.75,
                  var55,
                  var51
               );
               var91 = ((UtilHelper3.fn28()) ? 1 : 0);
               if (var20 != null) {
                  var91 = var91 != 0 ? UtilHelper3.fn4(var18 * 0.1F) : SakuraBootstrap.fn625().fn648();
               }

               int var79 = var91;
               int var65 = UtilHelper3_2.fn2(var79, var50);
               float var81 = (float)(0.014 * this.field3.fn718());
               WorldFxRenderer.fn2(
                  var37 + var31 * var77,
                  var39 + var33 * var77,
                  var41 + var35 * var77,
                  var43 + var31 * var77 * 0.75,
                  var45 + var33 * var77 * 0.75,
                  var47 + var35 * var77 * 0.75,
                  var81,
                  var65
               );
               WorldFxRenderer.fn2(NetEnum2.field2, var37, var39, var41, (float)(0.09 * this.field3.fn718()), 0.0F, var65, true);
               return new double[]{var43, var45, var47};
            }

            WorldFxRenderer.fn1(
               var37 + var31 * var10,
               var39 + var33 * var10,
               var41 + var35 * var10,
               var73,
               var37 - var31 * var10,
               var39 - var33 * var10,
               var41 - var35 * var10,
               var73,
               var75 - var31 * var12,
               var76 - var33 * var12,
               var60 - var35 * var12,
               var54,
               var75 + var31 * var12,
               var76 + var33 * var12,
               var60 + var35 * var12,
               var54,
               var51
            );
            double var62 = var37 + var25 * var8 * 0.86;
            double var64 = var39 + var27 * var8 * 0.86;
            double var66 = var41 + var29 * var8 * 0.86;
            double var68 = var12 * 0.6;
            WorldFxRenderer.fn1(
               var75 + var31 * var12,
               var76 + var33 * var12,
               var60 + var35 * var12,
               var54,
               var75 - var31 * var12,
               var76 - var33 * var12,
               var60 - var35 * var12,
               var54,
               var62 - var31 * var68,
               var64 - var33 * var68,
               var66 - var35 * var68,
               var55,
               var62 + var31 * var68,
               var64 + var33 * var68,
               var66 + var35 * var68,
               var55,
               var51
            );
            WorldFxRenderer.fn1(
               var62 + var31 * var68,
               var64 + var33 * var68,
               var66 + var35 * var68,
               var55,
               var62 - var31 * var68,
               var64 - var33 * var68,
               var66 - var35 * var68,
               var55,
               var43,
               var45,
               var47,
               var55,
               var43,
               var45,
               var47,
               var55,
               var51
            );
            var91 = ((this.field31.fn705()) ? 1 : 0);
            label96:
            if (var20 != null) {
               if (var91 != 0) {
                  var91 = ((this.str1.equals("Solid")) ? 1 : 0);
                  if (var20 == null) {
                     break label96;
                  }

                  if (var91 != 0) {
                     int var70 = UtilHelper3_2.fn2(UtilHelper3_2.fn6(var14, var49 * 0.8F), var50 * 0.8F);
                     double var71 = 0.006 * this.field3.fn718();
                     WorldFxRenderer.fn1(
                        var37 + var31 * var71,
                        var39 + var33 * var71,
                        var41 + var35 * var71,
                        var70,
                        var37 - var31 * var71,
                        var39 - var33 * var71,
                        var41 - var35 * var71,
                        var70,
                        var62 - var31 * var71 * 0.5,
                        var64 - var33 * var71 * 0.5,
                        var66 - var35 * var71 * 0.5,
                        var70,
                        var62 + var31 * var71 * 0.5,
                        var64 + var33 * var71 * 0.5,
                        var66 + var35 * var71 * 0.5,
                        var70,
                        false
                     );
                  }
               }

               var91 = ((this.field29.fn705()) ? 1 : 0);
            }

            int var93 = 0;
            label89: {
               label136: {
                  label87:
                  if (var20 != null) {
                     if (var91 == 0) {
                        var91 = ((this.str1.equals("Neon")) ? 1 : 0);
                        if (var20 == null) {
                           break label87;
                        }

                        if (var91 == 0) {
                           var91 = ((this.str1.equals("Hologram")) ? 1 : 0);
                           if (var20 == null) {
                              break label87;
                           }

                           if (var91 == 0) {
                              var93 = this.str1.equals("Glass") ? 1 : 0;
                              if (var20 == null) {
                                 break label89;
                              }

                              if (var93 == 0) {
                                 break label136;
                              }
                           }
                        }
                     }

                     var91 = UtilHelper3_2.fn1(var15, -1, 0.45F);
                  }

                  int var84 = UtilHelper3_2.fn2(var91, var50 * (this.str1.equals("Glass") ? 0.45F : 0.9F));
                  float var86 = (float)((this.str1.equals("Neon") ? 0.018 : 0.011) * this.field3.fn718());
                  WorldFxRenderer.fn2(var75 + var31 * var12, var76 + var33 * var12, var60 + var35 * var12, var43, var45, var47, var86, var84);
                  WorldFxRenderer.fn2(var75 - var31 * var12, var76 - var33 * var12, var60 - var35 * var12, var43, var45, var47, var86, var84);
                  WorldFxRenderer.fn2(
                     var37 + var31 * var10,
                     var39 + var33 * var10,
                     var41 + var35 * var10,
                     var75 + var31 * var12,
                     var76 + var33 * var12,
                     var60 + var35 * var12,
                     var86,
                     var84
                  );
               }

               var93 = 3;
            }

            double[] var94 = new double[var93];
            var94[0] = var43;
            var94[1] = var45;
            var94[2] = var47;
            return var94;
         }

         var89 = 2;
      }

      double[] var90 = new double[var89];
      var90[0] = var37;
      var90[1] = var43;
      double[] var56 = var90;
      double[] var57 = new double[]{var39, var45};
      double[] var58 = new double[]{var41, var47};
      WorldFxRenderer.fn1(
         var56,
         var57,
         var58,
         2,
         new float[]{(float)(var12 * 3.2), (float)(var12 * 1.2)},
         new int[]{UtilHelper3_2.fn2(var14, var50 * 0.5F), UtilHelper3_2.fn2(var15, var50 * 0.35F)},
         NetEnum2.field1
      );
      WorldFxRenderer.fn1(
         var56,
         var57,
         var58,
         2,
         new float[]{(float)(var12 * 0.7), (float)(var12 * 0.25)},
         new int[]{UtilHelper3_2.fn2(UtilHelper3_2.fn1(var14, -1, 0.6F), var50), UtilHelper3_2.fn2(UtilHelper3_2.fn1(var15, -1, 0.5F), var50)},
         NetEnum2.field2
      );
      return new double[]{var43, var45, var47};
   }

   private void fn1(CoreHelper62 var1, double var2, double var4, double var6, double var8, double var10, int var12) {
      Module[] var10000 = Category.fn120();
      double var14 = var6 - var2;
      Module[] var13 = var10000;
      double var16 = var8 - var4;
      double var18 = Math.sqrt(var14 * var14 + var16 * var16);
      double var24 = var18;
      double var10001 = 1.0E-6;
      if (var13 != null) {
         if (var18 < 1.0E-6) {
            return;
         }

         var24 = -var16 / var18;
         var10001 = var10;
      }

      double var20 = var24 * var10001;
      double var22 = var14 / var18 * var10;
      WorldFxRenderer.fn1(
         var1.fn3(var2 + var20, var4 + var22),
         var1.fn4(var2 + var20, var4 + var22),
         var1.fn5(var2 + var20, var4 + var22),
         var12,
         var1.fn3(var2 - var20, var4 - var22),
         var1.fn4(var2 - var20, var4 - var22),
         var1.fn5(var2 - var20, var4 - var22),
         var12,
         var1.fn3(var6 - var20 * 0.7, var8 - var22 * 0.7),
         var1.fn4(var6 - var20 * 0.7, var8 - var22 * 0.7),
         var1.fn5(var6 - var20 * 0.7, var8 - var22 * 0.7),
         var12,
         var1.fn3(var6 + var20 * 0.7, var8 + var22 * 0.7),
         var1.fn4(var6 + var20 * 0.7, var8 + var22 * 0.7),
         var1.fn5(var6 + var20 * 0.7, var8 + var22 * 0.7),
         var12,
         false
      );
   }

   private void fn1(CoreHelper62 var1, double[] var2, double[] var3, double[] var4, int var5, int var6, int var7, boolean var8) {
      WorldFxRenderer.fn1(
         var1.fn3(var2[0], var2[1]),
         var1.fn4(var2[0], var2[1]),
         var1.fn5(var2[0], var2[1]),
         var5,
         var1.fn3(var3[0], var3[1]),
         var1.fn4(var3[0], var3[1]),
         var1.fn5(var3[0], var3[1]),
         var6,
         var1.fn3(var4[0], var4[1]),
         var1.fn4(var4[0], var4[1]),
         var1.fn5(var4[0], var4[1]),
         var7,
         var1.fn3(var4[0], var4[1]),
         var1.fn4(var4[0], var4[1]),
         var1.fn5(var4[0], var4[1]),
         var7,
         var8
      );
   }

   private double[] fn1(CoreHelper62 var1, double var2, boolean var4, float var5, float var6) {
      float var44 = 0.0F;
      boolean var55 = false;
      int var57 = 0;
      double[] var59 = null;
      boolean var60 = false;
      double[] var62 = null;
      double var8 = this.field3.fn718();
      double var10 = this.field4.fn718() * var8;
      double[][] var12 = new double[][]{{0.0, 0.0}, {0.35, 0.24}, {0.8, 0.34}};
      Module[] var10000 = Category.fn120();
      double[][] var13 = new double[][]{{0.0, 0.0}, {0.1, -0.04}, {0.15, -0.3}};
      double[][] var14 = new double[3][2];
      Module[] var7 = var10000;
      int var15 = 0;

      label162: {
         while (true) {
            if (var15 < 3) {
               var14[var15][0] = (var12[var15][0] + (var13[var15][0] - var12[var15][0]) * var2) * var10;
               var14[var15][1] = (var12[var15][1] + (var13[var15][1] - var12[var15][1]) * var2) * var8;
               var15++;
               if (var7 == null) {
                  break;
               }

               if (var7 != null) {
                  continue;
               }
            }

            var55 = var4;
            if (var7 == null) {
               break label162;
            }

            if (var4) {
               var55 = (5 != 0);
               break label162;
            }
            break;
         }

         var55 = (4 != 0);
      }

      byte var43 = (byte)((var55) ? 1 : 0);
      double[] var16 = new double[]{-18.0, -48.0, -78.0, -108.0, -132.0};
      double[] var17 = new double[]{1.0, 0.95, 0.85, 0.72, 0.6};
      double var56 = this.field5.fn718();
      double var10001 = var8;
      if (var7 != null) {
         var56 *= var8;
         var10001 = var4 ? 0.95 : 0.8;
      }

      double var18 = var56 * var10001;
      double[][] var20 = new double[var43][2];
      double[] var21 = var14[2];
      int var22 = 0;

      while (var22 < var43) {
         double var23 = Math.toRadians(var16[var22] + (-96 - var22 * 2 - var16[var22]) * var2);
         double var25 = var17[var22] * var18 * (1.0 - 0.5 * var2);
         var20[var22][0] = var21[0] + Math.cos(var23) * var25;
         var20[var22][1] = var21[1] + Math.sin(var23) * var25;
         var22++;
         if (var7 == null) {
            break;
         }
      }

      boolean var45;
      var44 = this.floatVal2;
      var45 = this.str1.equals("Hologram");
      String var46 = this.str1;
      int var26 = -1;
      var57 = var46.hashCode();
      label142:
      if (var7 != null) {
         switch (var57) {
            case 68884316:
               var57 = ((var46.equals("Glass")) ? 1 : 0);
               if (var7 == null) {
                  break label142;
               }

               if (var57 == 0) {
                  break;
               }

               var26 = 0;
               if (var7 != null) {
                  break;
               }
            case 2424310:
               var57 = ((var46.equals("Neon")) ? 1 : 0);
               if (var7 == null) {
                  break label142;
               }

               if (var57 == 0) {
                  break;
               }

               var26 = 1;
               if (var7 != null) {
                  break;
               }
            case -440373695:
               var57 = ((var46.equals("Hologram")) ? 1 : 0);
               if (var7 == null) {
                  break label142;
               }

               if (var57 != 0) {
                  var26 = 2;
               }
         }

         var57 = var26;
      }
      float var24 = switch (var57) {
         case 0 -> this.floatVal1 * 0.45F;
         case 1 -> this.floatVal1 * 0.22F;
         case 2 -> this.floatVal1 * 0.45F;
         default -> this.floatVal1 * 0.9F;
      };
      int var47 = this.arr1[1];
      var26 = this.arr1[0];
      int var27 = UtilHelper3_2.fn2(UtilHelper3_2.fn6(var47, var44 * 0.8F), var24);
      int var28 = UtilHelper3_2.fn2(UtilHelper3_2.fn6(UtilHelper3_2.fn1(var47, -16777216, 0.35F), var44), var24);
      int var29 = 0;

      while (true) {
         if (var29 < var43 - 1) {
            double[] var30 = var20[var29];
            double[] var31 = var20[var29 + 1];
            var59 = new double[]{
               (var30[0] + var31[0]) / 2.0 + (var21[0] - (var30[0] + var31[0]) / 2.0) * 0.24,
               (var30[1] + var31[1]) / 2.0 + (var21[1] - (var30[1] + var31[1]) / 2.0) * 0.24
            };
            if (var7 == null) {
               break;
            }

            double[] var32 = var59;
            this.fn1(var1, var21, var30, var32, var27, var28, var28, var45);
            this.fn1(var1, var21, var32, var31, var27, var28, var28, var45);
            var29++;
            if (var7 != null) {
               continue;
            }
         }

         var59 = new double[]{0.02 * var8, -0.62 * var8 * (1.0 - 0.3 * var2)};
         break;
      }

      double[] var49 = var59;
      double[] var50 = var20[var43 - 1];
      double[] var51 = new double[]{(var50[0] + var49[0]) / 2.0 + 0.05 * var8, (var50[1] + var49[1]) / 2.0 + 0.05 * var8};
      this.fn1(var1, var14[0], var21, var51, var27, var27, var28, var45);
      this.fn1(var1, var21, var50, var51, var27, var28, var28, var45);
      this.fn1(var1, var14[0], var51, var49, var27, var28, var28, var45);
      this.fn1(var1, var14[0], var14[1], var21, var27, var27, var27, var45);
      var60 = this.str1.equals("Neon");
      label114:
      if (var7 != null) {
         if (!var60) {
            var60 = this.str1.equals("Hologram");
            if (var7 == null) {
               break label114;
            }

            if (!var60) {
               var60 = this.field29.fn705();
               if (var7 == null) {
                  break label114;
               }

               if (!var60) {
                  var60 = false;
                  break label114;
               }
            }
         }

         var60 = true;
      }

      boolean var52 = var60;
      int var33 = UtilHelper3_2.fn2(UtilHelper3_2.fn6(var26, var44), this.floatVal1);
      int var34 = UtilHelper3_2.fn2(UtilHelper3_2.fn1(var47, -1, 0.4F), this.floatVal1);
      int var35 = 0;

      while (true) {
         if (var35 < 2) {
            this.fn1(var1, var14[var35], var14[var35 + 1], 0.04 * var8, var33, var52, var34);
            var35++;
            if (var7 == null) {
               break;
            }

            if (var7 != null) {
               continue;
            }
         }

         var35 = 0;
         break;
      }

      while (var35 < var43) {
         this.fn1(var1, var21, var20[var35], 0.022 * var8, var33, var52, var34);
         var35++;
         if (var7 == null) {
            break;
         }
      }

      label88: {
         label169: {
            double[] var53 = new double[]{var21[0] + 0.02 * var8, var21[1] + 0.16 * var8};
            double[] var36 = new double[]{var21[0] - 0.035 * var8, var21[1]};
            double[] var37 = new double[]{var21[0] + 0.05 * var8, var21[1] - 0.01 * var8};
            this.fn1(var1, var36, var37, var53, var33, var33, UtilHelper3_2.fn1(var33, -1, 0.3F), false);
            byte var61 = (byte)((var4) ? 1 : 0);
            if (var7 != null) {
               if (!var4) {
                  break label169;
               }

               var61 = 1;
            }

            int var38 = var61;

            while (var38 <= 4) {
               double[] var39 = fn2(var14, var38 / 5.0);
               double[] var40 = new double[]{var39[0] - 0.03 * var8, var39[1]};
               double[] var41 = new double[]{var39[0] + 0.03 * var8, var39[1]};
               var62 = new double[]{var39[0] + 0.01 * var8, var39[1] + 0.09 * var8};
               if (var7 == null) {
                  break label88;
               }

               double[] var42 = var62;
               this.fn1(var1, var40, var41, var42, var33, var33, UtilHelper3_2.fn1(var33, this.arr1[1], 0.5F), false);
               var38++;
               if (var7 == null) {
                  break;
               }
            }
         }

         var62 = var20[0];
      }

      double[] var54 = var62;
      return new double[]{var1.fn3(var54[0], var54[1]), var1.fn4(var54[0], var54[1]), var1.fn5(var54[0], var54[1])};
   }

   private static double[] fn2(double[][] var0, double var1) {
      double var3 = var1 * 2.0;
      int var5 = Math.min(1, (int)Math.floor(var3));
      double var6 = var3 - var5;
      return new double[]{var0[var5][0] + (var0[var5 + 1][0] - var0[var5][0]) * var6, var0[var5][1] + (var0[var5 + 1][1] - var0[var5][1]) * var6};
   }

   private void fn1(CoreHelper62 var1, double[] var2, double[] var3, double var4, int var6, boolean var7, int var8) {
      label16: {
         Module[] var9 = Category.fn120();
         if (var9 != null) {
            if (!var7) {
               break label16;
            }

            WorldFxRenderer.fn2(
               var1.fn3(var2[0], var2[1]),
               var1.fn4(var2[0], var2[1]),
               var1.fn5(var2[0], var2[1]),
               var1.fn3(var3[0], var3[1]),
               var1.fn4(var3[0], var3[1]),
               var1.fn5(var3[0], var3[1]),
               (float)(var4 * 1.6),
               var8
            );
         }

         if (var9 != null) {
            return;
         }
      }

      this.fn1(var1, var2[0], var2[1], var3[0], var3[1], var4, var6);
   }

   private double[] fn2(CoreHelper62 var1, double var2, boolean var4, float var5, float var6) {
      double var54 = 0.0;
      Module[] var7;
      double var8;
      double var10;
      double var12;
      byte var14;
      boolean var49;
      Module[] var10000 = Category.fn120();
      var8 = this.field3.fn718() * this.field4.fn718();
      var7 = var10000;
      var10 = (var4 ? 0.8 : 0.9) * var8 * (1.0 - 0.35 * var2) * this.field5.fn718();
      var12 = (var4 ? 0.6 : 0.7) * var8 * (1.0 - 0.35 * var2) * this.field5.fn718();
      var14 = 14;
      var49 = this.str1.equals("Hologram");
      label283:
      if (var7 != null) {
         if (!var49) {
            var49 = this.str1.equals("Neon");
            if (var7 == null) {
               break label283;
            }

            if (!var49) {
               var49 = (0 != 0);
               break label283;
            }
         }

         var49 = (1 != 0);
      }

      boolean var15;
      var15 = (var49 );
      String var17 = this.str1;
      int var18 = -1;
      int var49_h = var17.hashCode();
      label275:
      if (var7 != null) {
         switch (var49_h) {
            case 68884316:
               var49 = var17.equals("Glass");
               if (var7 == null) {
                  break label275;
               }

               if (!var49) {
                  break;
               }

               var18 = 0;
               if (var7 != null) {
                  break;
               }
            case 2424310:
               var49 = var17.equals("Neon");
               if (var7 == null) {
                  break label275;
               }

               if (!var49) {
                  break;
               }

               var18 = 1;
               if (var7 != null) {
                  break;
               }
            case -440373695:
               var49 = var17.equals("Hologram");
               if (var7 == null) {
                  break label275;
               }

               if (var49) {
                  var18 = 2;
               }
         }

      }
      float var16 = switch (var18) {
         case 0 -> this.floatVal1 * 0.4F;
         case 1 -> this.floatVal1 * 0.3F;
         case 2 -> this.floatVal1 * 0.4F;
         default -> this.floatVal1 * (var4 ? 0.95F : 0.6F);
      };
      double[] var36 = null;
      var18 = 0;

      while (var18 < 2) {
         var49 = (var18 != 0);
         if (var7 != null) {
            var49 = (var18 == 0);
         }

         int var19 = ((var49) ? 1 : 0);
         double var20 = var19 != 0 ? 4.0 : -82.0;
         double var22 = var19 != 0 ? 86.0 : -6.0;
         double var24 = var19 != 0 ? var10 : var12;
         double[][] var26 = new double[var14 + 1][2];
         int var27 = 0;

         while (true) {
            if (var27 <= var14) {
               double var28 = (double)var27 / var14;
               double var30 = Math.toRadians(var20 + (var22 - var20) * var28);
               var49 = var4;
               if (var7 == null) {
                  break;
               }

               double var32;
               label291: {
                  if (var7 != null) {
                     if (var4) {
                        double var58;
                        label242: {
                           var54 = var24;
                           var58 = Math.pow(Math.sin(Math.PI * var28), 0.55);
                           if (var7 != null) {
                              var54 = var24 * var58;
                              if (var19 != 0) {
                                 var58 = 0.75 + 0.25 * var28;
                                 break label242;
                              }

                              var58 = 1.0;
                           }

                           var58 -= 0.2 * var28;
                        }

                        var32 = var54 * var58;
                        if (var7 != null) {
                           break label291;
                        }
                     }

                     var49 = (var19 != 0);
                  }

                  double var34 = var49 ? 0.35 : 0.7;
                  var32 = var24 * Math.pow(Math.sin(Math.PI * var28), 0.8) * (0.6 + 0.4 * Math.exp(-Math.pow((var28 - var34) / 0.25, 2.0)));
               }

               var26[var27][0] = Math.cos(var30) * var32;
               var26[var27][1] = Math.sin(var30) * var32;
               var27++;
               if (var7 != null) {
                  continue;
               }
            }

            break;
         }

         double[] var55 = new double[2];
         var55[0] = 0.0;
         var55[1] = 0.0;
         double[] var38 = var55;
         int var39 = 0;

         while (true) {
            if (var39 < var14) {
               float var29 = (float)var39 / var14;
               int var44 = this.arr1[0];
               int var31 = this.arr1[1];
               var49 = this.field30.fn705();
               if (var7 == null) {
                  break;
               }

               label223: {
                  label222: {
                     label294: {
                        if (var7 != null) {
                           if (var49) {
                              break label294;
                           }

                           var49 = var4;
                        }

                        if (var7 == null) {
                           break label223;
                        }

                        if (var49) {
                           break label222;
                        }
                     }

                     float var46 = (float)Math.sin(var5 * 2.0F + var39 * 0.4 + var18 * 1.5) * 0.12F;
                     var44 = UtilHelper3_2.fn5(var44, var46);
                     var31 = UtilHelper3_2.fn5(var31, -var46);
                  }

                  var49 = var4;
               }

               if (var7 != null) {
               }

               int var47 = UtilHelper3_2.fn2(UtilHelper3_2.fn6(var49 ? var31 : var44, this.floatVal2 * 0.85F), var16);
               var49 = var4;
               if (var7 != null) {
               }

               int var33 = UtilHelper3_2.fn2(UtilHelper3_2.fn6(var4 ? var44 : var31, this.floatVal2), var16);
               if (var7 != null) {
                  if (var4) {
                     var47 = UtilHelper3_2.fn2(UtilHelper3_2.fn6(this.arr1[1], this.floatVal2), var16);
                     var33 = UtilHelper3_2.fn2(UtilHelper3_2.fn6(this.arr1[0], this.floatVal2), var16);
                  }

                  this.fn1(var1, var38, var26[var39], var26[var39 + 1], var47, var33, var33, var15);
                  var39++;
               }

               if (var7 != null) {
                  continue;
               }
            }

            var49 = var4;
            break;
         }

         label295: {
            label296: {
               label201:
               if (var7 != null) {
                  if (var49) {
                     var49 = this.str1.equals("Solid");
                     if (var7 == null) {
                        break label201;
                     }

                     if (var49) {
                        var39 = UtilHelper3_2.fn2(UtilHelper3_2.fn6(this.arr1[1], this.floatVal2), this.floatVal1);
                        int var42 = 0;

                        label187: {
                           while (var42 < var14) {
                              this.fn1(var1, var26[var42][0], var26[var42][1], var26[var42 + 1][0], var26[var42 + 1][1], 0.03 * var8, var39);
                              var42++;
                              if (var7 == null) {
                                 break label187;
                              }

                              if (var7 == null) {
                                 break;
                              }
                           }

                           var42 = 2;
                        }

                        while (var42 < var14 - 1) {
                           double var45 = var26[var42][0] * 0.9;
                           double var48 = var26[var42][1] * 0.9;
                           WorldFxRenderer.fn2(
                              NetEnum2.field2,
                              var1.fn3(var45, var48),
                              var1.fn4(var45, var48),
                              var1.fn5(var45, var48),
                              (float)(0.05 * var8),
                              0.0F,
                              UtilHelper3_2.fn2(-1, this.floatVal1 * 0.9F),
                              false
                           );
                           var42 = (byte)(var42 + 3);
                           if (var7 == null) {
                              break label296;
                           }

                           if (var7 == null) {
                              break;
                           }
                        }

                        if (var7 != null) {
                           break label296;
                        }
                     }
                  }

                  var39 = UtilHelper3_2.fn2(UtilHelper3_2.fn1(this.arr1[1], -1, 0.5F), this.floatVal1 * 0.85F);
                  var49 = (0 != 0);
               }

               int var43 = ((var49) ? 1 : 0);

               label165: {
                  while (var43 < var14) {
                     WorldFxRenderer.fn2(
                        var1.fn3(var26[var43][0], var26[var43][1]),
                        var1.fn4(var26[var43][0], var26[var43][1]),
                        var1.fn5(var26[var43][0], var26[var43][1]),
                        var1.fn3(var26[var43 + 1][0], var26[var43 + 1][1]),
                        var1.fn4(var26[var43 + 1][0], var26[var43 + 1][1]),
                        var1.fn5(var26[var43 + 1][0], var26[var43 + 1][1]),
                        (float)(0.012 * var8),
                        var39
                     );
                     var43++;
                     if (var7 == null) {
                        break label165;
                     }

                     if (var7 == null) {
                        break;
                     }
                  }

                  var43 = 3;
               }

               while (var43 < var14) {
                  WorldFxRenderer.fn2(
                     var1.fn3(0.0, 0.0),
                     var1.fn4(0.0, 0.0),
                     var1.fn5(0.0, 0.0),
                     var1.fn3(var26[var43][0] * 0.85, var26[var43][1] * 0.85),
                     var1.fn4(var26[var43][0] * 0.85, var26[var43][1] * 0.85),
                     var1.fn5(var26[var43][0] * 0.85, var26[var43][1] * 0.85),
                     (float)(0.006 * var8),
                     UtilHelper3_2.fn2(var39, 0.5F)
                  );
                  var43 = (byte)(var43 + 4);
                  if (var7 == null) {
                     break label295;
                  }

                  if (var7 == null) {
                     break;
                  }
               }
            }

            if (var19 != 0) {
               double[] var41 = var26[var14 / 2];
               var36 = new double[]{var1.fn3(var41[0], var41[1]), var1.fn4(var41[0], var41[1]), var1.fn5(var41[0], var41[1])};
            }

            var18++;
         }

         if (var7 == null) {
            break;
         }
      }

      return var36;
   }

   private void fn1(Deque<double[]> var1, double var2) {
      Module[] var10000 = Category.fn120();
      int var5 = var1.size();
      Module[] var4 = var10000;
      int var15 = var5;
      if (var4 != null) {
         if (var5 < 2) {
            return;
         }

         var15 = var5;
      }

      double[] var6 = new double[var15];
      double[] var7 = new double[var5];
      double[] var8 = new double[var5];
      float[] var9 = new float[var5];
      int[] var10 = new int[var5];
      int var11 = 0;

      for (double[] var13 : var1) {
         float var14 = (float)var11 / (var5 - 1);
         var6[var11] = var13[0];
         var7[var11] = var13[1];
         var8[var11] = var13[2];
         var9[var11] = (float)(0.12 * this.field3.fn718() * var14);
         var10[var11] = UtilHelper3_2.fn2(UtilHelper3_2.fn1(this.arr1[1], -1, 0.3F), var14 * var14 * 0.8F);
         var11++;
         if (var4 == null) {
            return;
         }

         if (var4 == null) {
            break;
         }
      }

      WorldFxRenderer.fn1(var6, var7, var8, var5, var9, var10, NetEnum2.field1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void fn1(double[] var1, CoreHelper62 var2, float var3, boolean var4) {
      double var22 = 0.0;
      Module[] var10000 = Category.fn120();
      String var6 = this.fn139();
      Module[] var5 = var10000;
      int var14 = ((var6.equals("None")) ? 1 : 0);
      if (var5 != null) {
         if (var14 != 0) {
            return;
         }

         var14 = ((Performance.fn81()) ? 1 : 0);
      }

      label140: {
         label139: {
            if (var5 != null) {
               if (var14 != 0) {
                  break label139;
               }

               if (var5 == null) {
                  break label140;
               }

               var14 = this.list1.size();
            }

            if (var14 > 80) {
               return;
            }
         }

      }

      double var7 = this.field34.fn718() * 6.0F * var3;
      int var16 = (int)var7;
      double var25;
      int var10001 = (var25 = this.field41.nextDouble() - (var7 - (int)var7)) == 0.0 ? 0 : (var25 < 0.0 ? -1 : 1);
      if (var5 != null) {
         var10001 = var10001 < 0 ? 1 : 0;
      }

      int var9 = var16 + var10001;
      byte var17 = (byte)((var4) ? 1 : 0);
      if (var5 != null) {
         if (var4) {
            var9 += 5;
         }

         var17 = 0;
      }

      int var10 = var17;

      while (var10 < var9) {
         CoreHelper104 var11 = new CoreHelper104();
         byte var13 = -1;
         if (var5 != null) {
            var10001 = var6.hashCode();
            label102:
            if (var5 != null) {
               switch (var10001) {
                  case -226414512:
                     var10001 = ((var6.equals("Feathers")) ? 1 : 0);
                     if (var5 == null) {
                        break label102;
                     }

                     if (var10001 == 0) {
                        break;
                     }

                     var13 = 0;
                     if (var5 != null) {
                        break;
                     }
                  case -1907807159:
                     var10001 = ((var6.equals("Petals")) ? 1 : 0);
                     if (var5 == null) {
                        break label102;
                     }

                     if (var10001 == 0) {
                        break;
                     }

                     var13 = 1;
                     if (var5 != null) {
                        break;
                     }
                  case 2079095436:
                     var10001 = ((var6.equals("Embers")) ? 1 : 0);
                     if (var5 == null) {
                        break label102;
                     }

                     if (var10001 == 0) {
                        break;
                     }

                     var13 = 2;
                     if (var5 != null) {
                        break;
                     }
                  case 2581923:
                     var10001 = ((var6.equals("Snow")) ? 1 : 0);
                     if (var5 == null) {
                        break label102;
                     }

                     if (var10001 != 0) {
                        var13 = 3;
                     }
               }

               var10001 = var13;
            }
            label93: {
               var11.field1 = switch (var10001) {
                  case 0, 1 -> NetEnum2.field8;
                  case 2 -> NetEnum2.field2;
                  case 3 -> NetEnum2.field7;
                  default -> NetEnum2.field12;
               };
               double var12 = 0.3 + this.field41.nextDouble() * 0.7;
               var11.doubleVal1 = var2.doubleVal1 + (var1[0] - var2.doubleVal1) * var12 + (this.field41.nextDouble() - 0.5) * 0.15;
               var11.doubleVal2 = var2.doubleVal2 + (var1[1] - var2.doubleVal2) * var12 + (this.field41.nextDouble() - 0.5) * 0.15;
               var11.doubleVal3 = var2.doubleVal3 + (var1[2] - var2.doubleVal3) * var12 + (this.field41.nextDouble() - 0.5) * 0.15;
               var11.doubleVal4 = (this.field41.nextDouble() - 0.5) * 0.4;
               byte var21 = (byte)((var6.equals("Embers")) ? 1 : 0);
               if (var5 != null) {
                  if (var21 != 0) {
                     var22 = 0.6 + this.field41.nextDouble();
                     break label93;
                  }

                  var21 = (byte)((var4) ? 1 : 0);
               }

               var22 = var21 != 0 ? -0.8 : -0.1;
            }

            var11.doubleVal5 = var22;
            CoreHelper104 var18 = var11;
            double var23 = (this.field41.nextDouble() - 0.5) * 0.4;
            if (var5 != null) {
               var11.doubleVal6 = var23;
               var11.floatVal2 = 0.9F + this.field41.nextFloat() * 0.9F;
               var18 = var11;
               var23 = var6.equals("Feathers") ? 0.16 : 0.1;
            }

            var18.floatVal3 = (float)(var23 * this.field3.fn718() * (0.7 + this.field41.nextDouble() * 0.6));
            var11.floatVal4 = this.field41.nextFloat() * 6.28F;
            float var24 = this.field41.nextFloat() - 0.5F;
            int var10002 = ((var6.equals("Feathers")) ? 1 : 0);
            if (var5 != null) {
               var10002 = var10002 != 0 ? 3 : 8;
            }

            var11.floatVal5 = var24 * var10002;
            var11.floatVal6 = this.field41.nextFloat();
            this.list1.add(var11);
            var10++;
            if (var5 == null) {
               break;
            }
         } else {
            if (var5 == null) {
               return;
            }
            break;
         }
      }

      while (this.list1.size() > Math.min(400, Performance.fn118())) {
         this.list1.remove(0);
         if (var5 == null) {
            return;
         }
      }
   }

   private void fn22(float var1) {
      float var11 = 0.0F;
      Module[] var10000 = Category.fn120();
      String var3 = this.fn139();
      int var4 = (byte)((var3.equals("Embers")) ? 1 : 0);
      Iterator var5 = this.list1.iterator();
      Module[] var2 = var10000;

      while (var5.hasNext()) {
         CoreHelper104 var6;
         float var13;
         label74: {
            var6 = (CoreHelper104)var5.next();
            int var10002 = var4;
            if (var2 != null) {
               if (var4 != 0) {
                  var13 = -0.6F;
                  break label74;
               }

               var10002 = (byte)((var3.equals("Feathers")) ? 1 : 0);
            }

            var13 = var10002 != 0 ? 0.5F : 0.9F;
         }

         label82: {
            int var10 = ((var6.fn1(var1, var13, false)) ? 1 : 0);
            if (var2 != null) {
               if (var10 == 0) {
                  var5.remove();
                  if (var2 != null) {
                     break label82;
                  }
               }

               var10 = ((var3.equals("Feathers")) ? 1 : 0);
            }

            if (var2 != null) {
               if (var10 != 0) {
                  var6.doubleVal4 = var6.doubleVal4 + Math.sin(var6.floatVal1 * 3.0F + var6.floatVal6 * 6.0F) * var1 * 0.8;
               }

               var10 = var4;
            }

            label83: {
               if (var2 != null) {
                  if (var10 != 0) {
                     var11 = UtilHelper3_2.fn1(this.arr1[1], -8090, var6.floatVal6);
                     break label83;
                  }

                  var10 = ((var3.equals("Feathers")) ? 1 : 0);
               }

               if (var2 != null) {
                  if (var10 != 0) {
                     var11 = UtilHelper3_2.fn1(this.arr1[0], -1, 0.5F);
                     break label83;
                  }

                  var10 = this.arr1[1];
               }

               var11 = UtilHelper3_2.fn1(var10, -1, 0.35F);
            }

            int var7 = (int)(var11);
            int var8 = UtilHelper3_2.fn2(var7, var6.fn345());
            boolean var12 = var3.equals("Feathers");
            if (var2 != null) {
               var12 = !var12;
            }

            boolean var9 = var12;
            if (var4 != 0) {
               WorldFxRenderer.fn2(
                  NetEnum2.field1, var6.doubleVal1, var6.doubleVal2, var6.doubleVal3, var6.floatVal3 * 3.0F, 0.0F, UtilHelper3_2.fn2(var8, 0.5F), true
               );
            }

            WorldFxRenderer.fn2(var6.field1, var6.doubleVal1, var6.doubleVal2, var6.doubleVal3, var6.floatVal3, var6.floatVal4, var8, var9);
         }

         if (var2 == null) {
            break;
         }
      }
   }
}
