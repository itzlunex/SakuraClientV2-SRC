package sakura.module;
import net.minecraft.class_310;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_243;
import net.minecraft.class_746;
import sakura.core.Category;
import sakura.core.CoreHelper104;
import sakura.event.ColorSetting;
import sakura.event.EventHelper1;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.EventHelper4;
import sakura.event.NumberSetting;
import sakura.math.SakuraBootstrap;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper2;
import sakura.util.UtilHelper3;
import sakura.util.UtilHelper3_2;
import sakura.util.UtilHelper5;

public class MagicCircle extends ModuleHelper70 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Show When", "Sneak", "Always", "Sneak", "Idle", "Combat", "Charging", "Key"));
   private final EventHelper1 field2 = this.fn1(new EventHelper1("Toggle Key"));
   private final EventHelper3 field3 = this.fn1(new EventHelper3("Style", "Arcane", "Arcane", "Hex", "Celestial", "Tech", "Void", "Nature"));
   private final EventHelper4 field4 = this.fn1(new EventHelper4("Layers"));
   private final NumberSetting field5 = this.field4.fn8(new NumberSetting("Rings", 3.0, 1.0, 5.0, 1.0));
   private final EventHelper3 field6 = this.field4
      .fn8(new EventHelper3("Polygon", "Auto", "Auto", "None", "Triangle", "Square", "Pentagram", "Hexagram", "Octagram"));
   private final EventHelper2 field7 = this.field4.fn8(new EventHelper2("Runes", true));
   private final NumberSetting field8 = this.field4.fn8(new NumberSetting("Rune Count", 12.0, 4.0, 32.0, 1.0));
   private final EventHelper2 field9 = this.field4.fn8(new EventHelper2("Ticks", true));
   private final EventHelper2 field10 = this.field4.fn8(new EventHelper2("Inner Circle", true));
   private final EventHelper2 field11 = this.field4.fn8(new EventHelper2("Circle Above Head", false));
   private final EventHelper4 field12 = this.fn1(new EventHelper4("Motion"));
   private final NumberSetting field13 = this.field12.fn8(new NumberSetting("Rotation Speed", 1.0, 0.0, 5.0, 0.1, "x"));
   private final EventHelper2 field14 = this.field12.fn8(new EventHelper2("Counter Rotate", true));
   private final EventHelper2 field15 = this.field12.fn8(new EventHelper2("Pulse", true));
   private final EventHelper3 field16 = this.field12.fn8(new EventHelper3("Appear", "Draw", "Draw", "Expand", "Fade"));
   private final NumberSetting field17 = this.field12.fn8(new NumberSetting("Appear Time", 0.8, 0.1, 3.0, 0.05, "s"));
   private final EventHelper2 field18 = this.field12.fn8(new EventHelper2("Light Pillar", false));
   private final EventHelper2 field19 = this.field12.fn8(new EventHelper2("Rising Particles", true));
   private final NumberSetting field20 = this.field12.fn8(new NumberSetting("Particle Rate", 1.0, 0.1, 4.0, 0.1, "x"));
   private final EventHelper4 field21 = this.fn1(new EventHelper4("Look"));
   private final NumberSetting field22 = this.field21.fn8(new NumberSetting("Size", 1.6, 0.5, 5.0, 0.05));
   private final NumberSetting field23 = this.field21.fn8(new NumberSetting("Height", 0.03, 0.0, 1.5, 0.01));
   private final NumberSetting field24 = this.field21.fn8(new NumberSetting("Line Width", 1.0, 0.3, 3.0, 0.05, "x"));
   private final NumberSetting field25 = this.field21.fn8(new NumberSetting("Glow", 0.6, 0.0, 1.0, 0.05));
   private final NumberSetting field26 = this.field21.fn8(new NumberSetting("Opacity", 1.0, 0.1, 1.0, 0.05));
   private final EventHelper3 field27 = this.field21.fn8(new EventHelper3("Colors", "Style", "Style", "Theme", "Custom"));
   private final ColorSetting field28 = this.field21.fn8(new ColorSetting("Color", -4608513, true));
   private final ColorSetting field29 = this.field21.fn8(new ColorSetting("Second Color", -9447681, false));
   private final UtilHelper5 field30 = new UtilHelper5(0.0F, 6.0F);
   private double doubleVal1 = -10.0;
   private boolean flag1;
   private double doubleVal2;
   private class_243 mcObj1;
   private final List<CoreHelper104> list1 = new ArrayList<>();
   private final Random field31 = new Random();
   private static final long longVal1;

   public MagicCircle() {
      super("Magic Circle", "A rotating magic circle with runes beneath your feet", Category.field1, SubCategory.field27);
      this.field2.fn1(() -> this.field1.fn98("Key"));
      this.field8.fn1(this.field7::fn705);
      this.field17.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field16.fn98("Fade");
         if (var1 != null) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.field20.fn1(this.field19::fn705);
      this.field28.fn1(() -> this.field27.fn98("Custom"));
      this.field29.fn1(() -> this.field27.fn98("Custom"));
   }

   @Override
   public String fn84() {
      return this.field3.fn724();
   }

   @Override
   public void fn76() {
      this.list1.clear();
      this.mcObj1 = null;
      this.field30.fn6(0.0F);
   }

   @Override
   public void fn20(int var1) {
      Module[] var2 = Category.fn120();
      int var10000 = ((this.field1.fn98("Key")) ? 1 : 0);
      if (var2 != null) {
         if (var10000 == 0) {
            return;
         }

         var10000 = this.field2.fn701();
      }

      if (var2 != null) {
         if (var10000 < 0) {
            return;
         }

         var10000 = var1;
      }

      if (var10000 == this.field2.fn701()) {
         boolean var10001 = this.flag1;
         if (var2 != null) {
            var10001 = !this.flag1;
         }

         this.flag1 = var10001;
      }
   }

   private boolean fn81() {
      Module[] var1;
      class_746 var2;
      int var5;
      Module[] var10000 = Category.fn120();
      var2 = class_310.method_1551().field_1724;
      var1 = var10000;
      String var3 = this.field1.fn724();
      byte var4 = -1;
      var5 = var3.hashCode();
      label75:
      if (var1 != null) {
         switch (var5) {
            case 80029428:
               var5 = ((var3.equals("Sneak")) ? 1 : 0);
               if (var1 == null) {
                  break label75;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 0;
               if (var1 != null) {
                  break;
               }
            case 2274292:
               var5 = ((var3.equals("Idle")) ? 1 : 0);
               if (var1 == null) {
                  break label75;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 1;
               if (var1 != null) {
                  break;
               }
            case 2024008468:
               var5 = ((var3.equals("Combat")) ? 1 : 0);
               if (var1 == null) {
                  break label75;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 2;
               if (var1 != null) {
                  break;
               }
            case 1500759697:
               var5 = ((var3.equals("Charging")) ? 1 : 0);
               if (var1 == null) {
                  break label75;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 3;
               if (var1 != null) {
                  break;
               }
            case 75327:
               var5 = ((var3.equals("Key")) ? 1 : 0);
               if (var1 == null) {
                  break label75;
               }

               if (var5 != 0) {
                  var4 = 4;
               }
         }

         var5 = var4;
      }

      if (var1 != null) {
         switch (var5) {
            case 0:
               var5 = ((var2.method_5715()) ? 1 : 0);
               break;
            case 1:
               double var6;
               var5 = (var6 = this.doubleVal2 - 1.5) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
               if (var1 != null) {
                  var5 = var5 > 0 ? 1 : 0;
               }
               break;
            case 2:
               var5 = 0;
               if (var1 != null) {
                  var5 = UtilHelper2.fn1(false, longVal1, false) != null ? 1 : 0;
               }
               break;
            case 3:
               var5 = ((var2.method_6115()) ? 1 : 0);
               break;
            case 4:
               var5 = ((this.flag1) ? 1 : 0);
               break;
            default:
               var5 = 1;
         }
      }

      return (var5 != 0);
   }

   private int[] fn85() {
      Module[] var1 = Category.fn120();
      int var10000 = ((this.field27.fn98("Theme")) ? 1 : 0);
      if (var1 != null) {
         if (var10000 != 0) {
            return new int[]{SakuraBootstrap.fn625().fn648(), SakuraBootstrap.fn625().fn649()};
         }

         var10000 = ((this.field27.fn98("Custom")) ? 1 : 0);
      }

      label86:
      if (var1 != null) {
         if (var10000 == 0) {
            var10000 = ((UtilHelper3.fn28()) ? 1 : 0);
            if (var1 == null) {
               break label86;
            }

            if (var10000 == 0) {
               String var2 = this.field3.fn724();
               byte var3 = -1;
               var10000 = var2.hashCode();
               label78:
               if (var1 != null) {
                  switch (var10000) {
                     case 72443:
                        var10000 = ((var2.equals("Hex")) ? 1 : 0);
                        if (var1 == null) {
                           break label78;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var3 = 0;
                        if (var1 != null) {
                           break;
                        }
                     case -842721352:
                        var10000 = ((var2.equals("Celestial")) ? 1 : 0);
                        if (var1 == null) {
                           break label78;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var3 = 1;
                        if (var1 != null) {
                           break;
                        }
                     case 2602678:
                        var10000 = ((var2.equals("Tech")) ? 1 : 0);
                        if (var1 == null) {
                           break label78;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var3 = 2;
                        if (var1 != null) {
                           break;
                        }
                     case 2672052:
                        var10000 = ((var2.equals("Void")) ? 1 : 0);
                        if (var1 == null) {
                           break label78;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var3 = 3;
                        if (var1 != null) {
                           break;
                        }
                     case -1968740153:
                        var10000 = ((var2.equals("Nature")) ? 1 : 0);
                        if (var1 == null) {
                           break label78;
                        }

                        if (var10000 != 0) {
                           var3 = 4;
                        }
                  }

                  var10000 = var3;
               }

               if (var1 != null) {
                  switch (var10000) {
                     case 0:
                        return new int[]{-42358, -19620};
                     case 1:
                        return new int[]{-5720, -7358209};
                     case 2:
                        return new int[]{-12716545, -12747777};
                     case 3:
                        return new int[]{-5222913, -12972186};
                     case 4:
                        return new int[]{-7536774, -8090};
                     default:
                        var10000 = 2;
                  }
               }

               int[] var5 = new int[var10000];
               var5[0] = -4608513;
               var5[1] = -9447681;
               return var5;
            }
         }

         var10000 = 2;
      }

      int[] var6 = new int[var10000];
      var6[0] = this.field28.fn50(0.0F);
      var6[1] = this.field29.fn50(0.5F);
      return var6;
   }

   private int fn118() {
      Module[] var1;
      int var6;
      String var2 = this.field6.fn724();
      Module[] var10000 = Category.fn120();
      byte var3 = -1;
      var1 = var10000;
      var6 = var2.hashCode();
      label130:
      if (var1 != null) {
         switch (var6) {
            case 2433880:
               var6 = ((var2.equals("None")) ? 1 : 0);
               if (var1 == null) {
                  break label130;
               }

               if (var6 == 0) {
                  break;
               }

               var3 = 0;
               if (var1 != null) {
                  break;
               }
            case 1562406440:
               var6 = ((var2.equals("Triangle")) ? 1 : 0);
               if (var1 == null) {
                  break label130;
               }

               if (var6 == 0) {
                  break;
               }

               var3 = 1;
               if (var1 != null) {
                  break;
               }
            case -1810807491:
               var6 = ((var2.equals("Square")) ? 1 : 0);
               if (var1 == null) {
                  break label130;
               }

               if (var6 == 0) {
                  break;
               }

               var3 = 2;
               if (var1 != null) {
                  break;
               }
            case -677350275:
               var6 = ((var2.equals("Pentagram")) ? 1 : 0);
               if (var1 == null) {
                  break label130;
               }

               if (var6 == 0) {
                  break;
               }

               var3 = 3;
               if (var1 != null) {
                  break;
               }
            case -394855395:
               var6 = ((var2.equals("Hexagram")) ? 1 : 0);
               if (var1 == null) {
                  break label130;
               }

               if (var6 == 0) {
                  break;
               }

               var3 = 4;
               if (var1 != null) {
                  break;
               }
            case 1325358392:
               var6 = ((var2.equals("Octagram")) ? 1 : 0);
               if (var1 == null) {
                  break label130;
               }

               if (var6 != 0) {
                  var3 = 5;
               }
         }

         var6 = var3;
      }

      if (var1 != null) {
         switch (var6) {
            case 0:
               var6 = 0;
               break;
            case 1:
               var6 = 3;
               break;
            case 2:
               var6 = 4;
               break;
            case 3:
               var6 = 5;
               break;
            case 4:
               var6 = 6;
               break;
            case 5:
               var6 = 8;
               break;
            default:
               String var4 = this.field3.fn724();
               int var5 = -1;
               var6 = var4.hashCode();
               label72:
               if (var1 != null) {
                  switch (var6) {
                     case 72443:
                        var6 = ((var4.equals("Hex")) ? 1 : 0);
                        if (var1 == null) {
                           break label72;
                        }

                        if (var6 == 0) {
                           break;
                        }

                        var5 = 0;
                        if (var1 != null) {
                           break;
                        }
                     case -1968740153:
                        var6 = ((var4.equals("Nature")) ? 1 : 0);
                        if (var1 == null) {
                           break label72;
                        }

                        if (var6 == 0) {
                           break;
                        }

                        var5 = 1;
                        if (var1 != null) {
                           break;
                        }
                     case -842721352:
                        var6 = ((var4.equals("Celestial")) ? 1 : 0);
                        if (var1 == null) {
                           break label72;
                        }

                        if (var6 == 0) {
                           break;
                        }

                        var5 = 2;
                        if (var1 != null) {
                           break;
                        }
                     case 2602678:
                        var6 = ((var4.equals("Tech")) ? 1 : 0);
                        if (var1 == null) {
                           break label72;
                        }

                        if (var6 == 0) {
                           break;
                        }

                        var5 = 3;
                        if (var1 != null) {
                           break;
                        }
                     case 2672052:
                        var6 = ((var4.equals("Void")) ? 1 : 0);
                        if (var1 == null) {
                           break label72;
                        }

                        if (var6 != 0) {
                           var5 = 4;
                        }
                  }

                  var6 = var5;
               }

               if (var1 != null) {
                  switch (var6) {
                     case 0:
                     case 1:
                        var6 = 6;
                        break;
                     case 2:
                        var6 = 8;
                        break;
                     case 3:
                        var6 = 4;
                        break;
                     case 4:
                        var6 = 3;
                        break;
                     default:
                        var6 = 5;
                  }
               }
         }
      }

      return var6;
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      MagicCircle var17 = null;
      MagicCircle var22 = null;
      float var20 = 0.0F;
      Module[] var3 = Category.fn120();
      if (class_310.method_1551().field_1724 != null) {
         float var4;
         double var23;
         label130: {
            label129: {
               var4 = Math.min(0.05F, UtilHelper1.fn18());
               class_243 var5 = class_310.method_1551().field_1724.method_18798();
               double var24;
               int var10001 = (var24 = Math.hypot(var5.field_1352, var5.field_1350) - 0.02) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
               if (var3 != null) {
                  if (var10001 >= 0) {
                     break label129;
                  }

                  var10001 = ((class_310.method_1551().field_1724.method_24828()) ? 1 : 0);
               }

               if (var10001 != 0) {
                  var23 = this.doubleVal2 + var4;
                  break label130;
               }
            }

            var23 = 0.0;
         }

         int var6;
         double var7;
         UtilHelper5 var16;
         label121: {
            label120: {
               this.doubleVal2 = var23;
               var6 = (byte)((this.fn81()) ? 1 : 0);
               var7 = UtilHelper1.fn19();
               int var10000 = var6;
               if (var3 != null) {
                  if (var6 == 0) {
                     break label120;
                  }

                  var16 = this.field30;
                  if (var3 == null) {
                     break label121;
                  }

                  float var25;
                  var10000 = (var25 = this.field30.fn29() - 0.02F) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
               }

               if (var10000 < 0) {
                  this.doubleVal1 = var7;
               }
            }

            var16 = this.field30;
         }

         float var9;
         label110: {
            class_243 var10;
            var9 = var16.fn5(var6 != 0 ? 1.0F : 0.0F);
            var10 = class_310.method_1551().field_1724.method_30950(var2);
            var17 = this;
            label109:
            if (var3 != null) {
               if (this.mcObj1 != null) {
                  var17 = this;
                  if (var3 == null) {
                     break label109;
                  }

                  if (!(this.mcObj1.method_1025(var10) > 36.0)) {
                     double var11 = 1.0 - Math.exp(-14.0F * var4);
                     this.mcObj1 = this.mcObj1.method_1019(var10.method_1020(this.mcObj1).method_1021(var11));
                     if (var3 != null) {
                        break label110;
                     }
                  }
               }

               var17 = this;
            }

            var17.mcObj1 = var10;
         }

         label99: {
            label136: {
               float var26;
               int var18 = (var26 = var9 - 0.01F) == 0.0F ? 0 : (var26 < 0.0F ? -1 : 1);
               if (var3 != null) {
                  if (var18 <= 0) {
                     break label136;
                  }

                  var18 = ((this.field16.fn98("Fade")) ? 1 : 0);
               }

               float var12;
               float var13;
               label91: {
                  label90: {
                     float var15 = var18 != 0 ? 1.0F : (float)Math.min(1.0, (var7 - this.doubleVal1) / this.field17.fn718());
                     var12 = this.field16.fn98("Draw") ? UtilHelper5.fn7(var15) : 1.0F;
                     var13 = this.field16.fn98("Expand") ? UtilHelper5.fn9(var15) : 1.0F;
                     int var19 = var6;
                     if (var3 != null) {
                        if (var6 != 0) {
                           break label91;
                        }

                        var20 = 1.0F;
                        if (var3 == null) {
                           break label90;
                        }

                        var12 = 1.0F;
                        var19 = (byte)((this.field16.fn98("Expand")) ? 1 : 0);
                     }

                     var20 = var19 != 0 ? var9 : 1.0F;
                  }

                  var13 = var20;
               }

               float var14 = var9 * this.field26.fn718();
               this.fn1(
                  this.mcObj1.field_1352,
                  this.mcObj1.field_1351 + this.field23.fn718(),
                  this.mcObj1.field_1350,
                  this.field22.fn718() * var13,
                  var14,
                  var12,
                  (float)var7,
                  false
               );
               boolean var21 = this.field11.fn705();
               if (var3 != null) {
                  if (var21) {
                     this.fn1(
                        this.mcObj1.field_1352,
                        this.mcObj1.field_1351 + class_310.method_1551().field_1724.method_17682() + 0.6,
                        this.mcObj1.field_1350,
                        this.field22.fn718() * 0.55F * var13,
                        var14 * 0.85F,
                        var12,
                        (float)var7 * 1.4F,
                        true
                     );
                  }

                  var21 = this.field18.fn705();
               }

               if (var3 != null) {
                  if (var21) {
                     this.fn1(this.mcObj1, var14);
                  }

                  var22 = this;
                  if (var3 == null) {
                     break label99;
                  }

                  var21 = this.field19.fn705();
               }

               if (var21) {
                  this.fn1(this.mcObj1, var4, var9);
               }
            }

            var22 = this;
         }

         var22.fn22(var4);
      }
   }

   private void fn1(double var1, double var3, double var5, float var7, float var8, float var9, float var10, boolean var11) {
      sakura.net.NetEnum2 var69 = null;
      int var60 = 0;
      float var61 = 0.0F;
      int var63 = 0;
      int var64 = 0;
      int var66 = 0;
      NetEnum2[] var67 = null;
      int[] var13 = this.fn85();
      Module[] var10000 = Category.fn120();
      float var14 = 0.045F * this.field24.fn718() * Math.max(0.6F, var7 / 1.6F);
      Module[] var12 = var10000;
      float var15 = this.field13.fn718();
      float var16 = this.field15.fn705() ? 1.0F + 0.035F * (float)Math.sin(var10 * 2.2) : 1.0F;
      var7 *= var16;
      String var17 = this.field3.fn724();
      float var74;
      int var59 = (var74 = this.field25.fn718() - 0.0F) == 0.0F ? 0 : (var74 < 0.0F ? -1 : 1);
      if (var12 != null) {
         if (var59 > 0) {
            WorldFxRenderer.fn3(
               NetEnum2.field1, var1, var3 - 0.002, var5, var7 * 2.6F, 0.0F, UtilHelper3_2.fn2(var13[0], var8 * 0.35F * this.field25.fn718()), true
            );
         }

         var59 = this.field5.fn719();
      }

      int var18 = var59;
      int var19 = 0;

      while (true) {
         if (var19 < var18) {
            float var20 = var7 * (1.0F - var19 * 0.17F);
            var60 = ((this.field14.fn705()) ? 1 : 0);
            if (var12 == null) {
               break;
            }

            label295: {
               label294: {
                  if (var12 != null) {
                     if (var60 == 0) {
                        break label294;
                     }

                     var60 = var19 % 2;
                  }

                  if (var60 == 1) {
                     var61 = -1.0F;
                     break label295;
                  }
               }

               var61 = 1.0F;
            }

            float var22;
            float var72;
            int var62;
            int var10001;
            label286: {
               float var21 = var61;
               var22 = var10 * 0.4F * var15 * var21 * (1.0F + var19 * 0.25F);
               var62 = var13[0];
               var10001 = var13[1];
               int var10002 = var18;
               if (var12 != null) {
                  if (var18 == 1) {
                     var72 = 0.0F;
                     break label286;
                  }

                  var10002 = var19;
               }

               var72 = (float)var10002 / (var18 - 1);
            }

            int var23;
            label280: {
               label305: {
                  var23 = UtilHelper3_2.fn1(var62, var10001, var72);
                  var63 = ((var17.equals("Tech")) ? 1 : 0);
                  if (var12 != null) {
                     if (var63 == 0) {
                        break label305;
                     }

                     var63 = var19 % 2;
                  }

                  if (var12 == null) {
                     break label280;
                  }

                  if (var63 == 1) {
                     var63 = 1;
                     break label280;
                  }
               }

               var63 = 0;
            }

            int var24 = var63;
            this.fn1(var1, var3, var5, var20, var22, var9, var14 * (var19 == 0 ? 1.4F : 1.0F), UtilHelper3_2.fn2(var23, var8), (var24 != 0));
            if (var12 != null) {
               if (var19 == 0 && this.field25.fn718() > 0.0F) {
                  WorldFxRenderer.fn1(
                     var1, var3 + 0.001, var5, var20, var14 * 6.0F, UtilHelper3_2.fn2(var23, var8 * 0.25F * this.field25.fn718()), NetEnum2.field1, var22
                  );
               }

               var19++;
            }

            if (var12 != null) {
               continue;
            }
         }

         var19 = this.fn118();
         var60 = var19;
         break;
      }

      label265: {
         label306: {
            label263: {
               label262: {
                  int var71;
                  label307: {
                     if (var12 != null) {
                        if (var60 >= 3) {
                           float var35;
                           float var39;
                           label309: {
                              var35 = var7 * (1.0F - (var18 - 1) * 0.17F) * 0.98F;
                              var39 = -var10 * 0.3F * var15;
                              var64 = var19;
                              byte var70 = 5;
                              if (var12 != null) {
                                 if (var19 == 5) {
                                    var64 = 2;
                                    break label309;
                                 }

                                 var64 = var19;
                                 var70 = 6;
                              }

                              if (var12 != null) {
                                 if (var64 == var70) {
                                    var64 = 2;
                                    break label309;
                                 }

                                 var64 = var19;
                                 if (var12 == null) {
                                    break label309;
                                 }

                                 var70 = 8;
                              }

                              var64 = var64 == var70 ? 3 : 1;
                           }

                           int var42 = var64;
                           int var45 = UtilHelper3_2.fn2(UtilHelper3_2.fn1(var13[0], -1, 0.2F), var8);
                           int var65 = var19;
                           if (var12 != null) {
                              var65 = var19 == 6 ? 6 : var19;
                           }

                           int var48 = var65;
                           int var25 = (int)Math.ceil(var48 * var9);
                           int var26 = 0;

                           while (var26 < var25) {
                              var60 = var19;
                              var71 = 6;
                              if (var12 == null) {
                                 break label307;
                              }

                              double var28;
                              double var30;
                              label240: {
                                 if (var12 != null) {
                                    if (var19 == 6) {
                                       int var32 = var26 / 3;
                                       int var33 = var26 % 3;
                                       var28 = var39 + var32 * Math.PI / 3.0 + var33 * Math.PI * 2.0 / 3.0;
                                       var30 = var39 + var32 * Math.PI / 3.0 + (var33 + 1) * Math.PI * 2.0 / 3.0;
                                       if (var12 != null) {
                                          break label240;
                                       }
                                    }

                                    var60 = var26 + var42;
                                    var71 = var19;
                                 }

                                 int var58 = var60 % var71;
                                 var28 = var39 + var26 * Math.PI * 2.0 / var19;
                                 var30 = var39 + var58 * Math.PI * 2.0 / var19;
                              }

                              WorldFxRenderer.fn2(
                                 var1 + Math.cos(var28) * var35,
                                 var3 + 0.002,
                                 var5 + Math.sin(var28) * var35,
                                 var1 + Math.cos(var30) * var35,
                                 var3 + 0.002,
                                 var5 + Math.sin(var30) * var35,
                                 var14,
                                 var45
                              );
                              var26++;
                              if (var12 == null) {
                                 break;
                              }
                           }
                        }

                        var60 = ((this.field7.fn705()) ? 1 : 0);
                     }

                     if (var12 == null) {
                        break label263;
                     }

                     if (var60 == 0) {
                        break label262;
                     }

                     var60 = var18;
                     if (var12 == null) {
                        break label263;
                     }

                     var71 = 1;
                  }

                  if (var60 >= var71) {
                     int var36;
                     float var40;
                     float var43;
                     var36 = this.field8.fn719();
                     var40 = var7 * (var18 >= 2 ? 0.915F : 0.9F);
                     var43 = var10 * 0.4F * var15;
                     int var51 = -1;
                     var66 = var17.hashCode();
                     label202:
                     if (var12 != null) {
                        switch (var66) {
                           case -842721352:
                              var66 = ((var17.equals("Celestial")) ? 1 : 0);
                              if (var12 == null) {
                                 break label202;
                              }

                              if (var66 == 0) {
                                 break;
                              }

                              var51 = 0;
                              if (var12 != null) {
                                 break;
                              }
                           case -1968740153:
                              var66 = ((var17.equals("Nature")) ? 1 : 0);
                              if (var12 == null) {
                                 break label202;
                              }

                              if (var66 == 0) {
                                 break;
                              }

                              var51 = 1;
                              if (var12 != null) {
                                 break;
                              }
                           case 2672052:
                              var66 = ((var17.equals("Void")) ? 1 : 0);
                              if (var12 == null) {
                                 break label202;
                              }

                              if (var66 == 0) {
                                 break;
                              }

                              var51 = 2;
                              if (var12 != null) {
                                 break;
                              }
                           case 2602678:
                              var66 = ((var17.equals("Tech")) ? 1 : 0);
                              if (var12 == null) {
                                 break label202;
                              }

                              if (var66 != 0) {
                                 var51 = 3;
                              }
                        }

                        var66 = var51;
                     }

                     label194: {
                        if (var12 != null) {
                           switch (var66) {
                              case 0:
                                 var67 = new NetEnum2[]{NetEnum2.field3, NetEnum2.field5, NetEnum2.field12};
                                 break label194;
                              case 1:
                                 var67 = new NetEnum2[]{NetEnum2.field8, NetEnum2.field15, NetEnum2.field12};
                                 break label194;
                              case 2:
                                 var67 = new NetEnum2[]{NetEnum2.field6, NetEnum2.field11, NetEnum2.field14};
                                 break label194;
                              case 3:
                                 var67 = new NetEnum2[]{NetEnum2.field16, NetEnum2.field10, NetEnum2.field2};
                                 break label194;
                              default:
                                 var66 = 4;
                           }
                        }

                        var67 = new NetEnum2[var66];
                        var67[0] = NetEnum2.field14;
                        var67[1] = NetEnum2.field12;
                        var67[2] = NetEnum2.field3;
                        var67[3] = NetEnum2.field6;
                     }

                     NetEnum2[] var46 = var67;
                     int var49 = (int)Math.ceil(var36 * var9);
                     var51 = 0;

                     while (var51 < var49) {
                        double var54 = var43 + var51 * Math.PI * 2.0 / var36;
                        float var55 = 0.75F + 0.25F * (float)Math.sin(var10 * 3.0F + var51);
                        WorldFxRenderer.fn3(
                           var46[var51 % var46.length],
                           var1 + Math.cos(var54) * var40,
                           var3 + 0.003,
                           var5 + Math.sin(var54) * var40,
                           var7 * 0.1F,
                           (float)(-var54),
                           UtilHelper3_2.fn2(UtilHelper3_2.fn1(var13[1], -1, 0.35F), var8 * var55),
                           true
                        );
                        var51++;
                        if (var12 == null) {
                           break label306;
                        }

                        if (var12 == null) {
                           break;
                        }
                     }
                  }
               }

               var60 = ((this.field9.fn705()) ? 1 : 0);
            }

            if (var12 == null) {
               break label265;
            }

            if (var60 != 0) {
               byte var37 = 48;
               float var41 = -var10 * 0.2F * var15;
               int var44 = UtilHelper3_2.fn2(var13[1], var8 * 0.8F);
               int var47 = (int)Math.ceil(var37 * var9);
               int var50 = 0;

               while (var50 < var47) {
                  double var53 = var41 + var50 * Math.PI * 2.0 / var37;
                  var60 = var50 % 4;
                  if (var12 == null) {
                     break label265;
                  }

                  float var27 = (var60 == 0 ? 0.09F : 0.045F) * var7;
                  double var56 = var7 * 1.04;
                  double var57 = var56 + var27;
                  WorldFxRenderer.fn2(
                     var1 + Math.cos(var53) * var56,
                     var3 + 0.002,
                     var5 + Math.sin(var53) * var56,
                     var1 + Math.cos(var53) * var57,
                     var3 + 0.002,
                     var5 + Math.sin(var53) * var57,
                     var14 * 0.7F,
                     var44
                  );
                  var50++;
                  if (var12 == null) {
                     break;
                  }
               }
            }
         }

         var60 = ((this.field10.fn705()) ? 1 : 0);
      }

      if (var60 != 0) {
         float var38;
         label161: {
            var38 = var7 * 0.2F;
            this.fn1(var1, var3, var5, var38, var10 * var15, var9, var14, UtilHelper3_2.fn2(var13[1], var8), false);
            boolean var68 = this.field3.fn98("Celestial");
            if (var12 != null) {
               if (var68) {
                  var69 = NetEnum2.field5;
                  break label161;
               }

               var68 = this.field3.fn98("Void");
            }

            var69 = var68 ? NetEnum2.field6 : NetEnum2.field12;
         }

         double var73 = var3 + 0.004;
         float var10004 = var38 * 1.4F;
         float var10005 = var10 * var15;
         int var10006 = ((var11) ? 1 : 0);
         if (var12 != null) {
            var10006 = var11 ? -1 : 1;
         }

         WorldFxRenderer.fn3(var69, var1, var73, var5, var10004, var10005 * var10006, UtilHelper3_2.fn2(UtilHelper3_2.fn1(var13[0], -1, 0.4F), var8), true);
      }
   }

   private void fn1(double var1, double var3, double var5, float var7, float var8, float var9, float var10, int var11, boolean var12) {
      int var14 = Math.max(32, (int)(var7 * 28.0F));
      Module[] var10000 = Category.fn120();
      int var15 = (int)Math.ceil(var14 * var9);
      int var16 = 0;
      Module[] var13 = var10000;

      while (var16 < var15) {
         label23: {
            label22: {
               int var21 = ((var12) ? 1 : 0);
               if (var13 != null) {
                  if (!var12) {
                     break label22;
                  }

                  var21 = var16 % 4;
               }

               if (var21 == 3) {
                  break label23;
               }
            }

            double var17 = var8 + var16 * Math.PI * 2.0 / var14;
            double var19 = var8 + (var16 + 1) * Math.PI * 2.0 / var14;
            WorldFxRenderer.fn2(
               var1 + Math.cos(var17) * var7,
               var3 + 0.001,
               var5 + Math.sin(var17) * var7,
               var1 + Math.cos(var19) * var7,
               var3 + 0.001,
               var5 + Math.sin(var19) * var7,
               var10,
               var11
            );
         }

         var16++;
         if (var13 == null) {
            break;
         }
      }
   }

   private void fn1(class_243 var1, float var2) {
      Module[] var10000 = Category.fn120();
      int[] var4 = this.fn85();
      double var5 = this.field22.fn718() * 0.55;
      double var7 = var1.field_1351 + 7.0;
      Module[] var3 = var10000;
      double var9 = UtilHelper1.fn19();
      int var11 = 0;

      while (var11 < 2) {
         double var12 = var9 + var11 * Math.PI / 2.0;
         double var14 = Math.cos(var12) * var5;
         double var16 = Math.sin(var12) * var5;
         int var18 = UtilHelper3_2.fn2(var4[0], var2 * 0.45F);
         WorldFxRenderer.fn1(
            var1.field_1352 - var14,
            var1.field_1351,
            var1.field_1350 - var16,
            var18,
            var1.field_1352 + var14,
            var1.field_1351,
            var1.field_1350 + var16,
            var18,
            var1.field_1352 + var14,
            var7,
            var1.field_1350 + var16,
            UtilHelper3_2.fn3(var4[1], 0),
            var1.field_1352 - var14,
            var7,
            var1.field_1350 - var16,
            UtilHelper3_2.fn3(var4[1], 0),
            true
         );
         var11++;
         if (var3 == null) {
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void fn1(class_243 var1, float var2, float var3) {
      Module[] var10000 = Category.fn120();
      double var5 = 14.0F * this.field20.fn718() * var2 * var3 * this.field22.fn718() / 1.6;
      Module[] var4 = var10000;
      int var14 = (int)var5;
      double var15;
      int var10001 = (var15 = this.field31.nextDouble() - (var5 - (int)var5)) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
      if (var4 != null) {
         var10001 = var10001 < 0 ? 1 : 0;
      }

      int var7 = var14 + var10001;
      int var8 = 0;

      while (var8 < var7) {
         CoreHelper104 var9 = new CoreHelper104();
         double var10 = this.field31.nextDouble() * Math.PI * 2.0;
         double var12 = this.field22.fn718() * (0.2 + this.field31.nextDouble() * 0.8);
         if (var4 != null) {
            var9.field1 = this.field31.nextFloat() < 0.3F ? NetEnum2.field3 : NetEnum2.field12;
            var9.doubleVal1 = var1.field_1352 + Math.cos(var10) * var12;
            var9.doubleVal2 = var1.field_1351 + this.field23.fn718() + 0.05;
            var9.doubleVal3 = var1.field_1350 + Math.sin(var10) * var12;
            var9.doubleVal5 = 0.8 + this.field31.nextDouble() * 1.2;
            var9.floatVal2 = 0.8F + this.field31.nextFloat() * 0.8F;
            var9.floatVal3 = 0.08F + this.field31.nextFloat() * 0.08F;
            var9.floatVal5 = (this.field31.nextFloat() - 0.5F) * 5.0F;
            var9.floatVal6 = this.field31.nextFloat();
            this.list1.add(var9);
            var8++;
            if (var4 != null) {
               continue;
            }
         } else if (var4 == null) {
            return;
         }
         break;
      }

      while (this.list1.size() > Math.min(300, Performance.fn118())) {
         this.list1.remove(0);
         if (var4 == null) {
            return;
         }
      }
   }

   private void fn22(float var1) {
      int[] var3 = this.fn85();
      Module[] var10000 = Category.fn120();
      Iterator var4 = this.list1.iterator();
      Module[] var2 = var10000;

      while (var4.hasNext()) {
         label21: {
            CoreHelper104 var5 = (CoreHelper104)var4.next();
            int var7 = ((var5.fn1(var1, -0.3F, false)) ? 1 : 0);
            if (var2 != null) {
               if (var7 == 0) {
                  var4.remove();
                  if (var2 != null) {
                     break label21;
                  }
               }

               var7 = UtilHelper3_2.fn2(UtilHelper3_2.fn1(UtilHelper3_2.fn1(var3[0], var3[1], var5.floatVal6), -1, 0.3F), var5.fn345());
            }

            int var6 = var7;
            WorldFxRenderer.fn2(var5.field1, var5.doubleVal1, var5.doubleVal2, var5.doubleVal3, var5.floatVal3, var5.floatVal4, var6, true);
         }

         if (var2 == null) {
            break;
         }
      }
   }

   static {
      long var0 = 8746236694659248605L;
      long var10002 = 8746236694659251837L ^ var0;
      byte var10001 = -1;
      longVal1 = var10002;
   }
}
