package sakura.module;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_243;
import net.minecraft.class_638;
import sakura.core.Category;
import sakura.core.CoreHelper36;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.event.RangeSetting;
import sakura.event.StringListSetting;
import sakura.math.SakuraBootstrap;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3;
import sakura.util.UtilHelper3_2;
import sakura.util.UtilHelper5;

public class Ambience extends ModuleHelper38 {
   private static final List<String> list1 = List.of(
      "Lanterns", "Ghosts", "Fireflies", "Stars", "Hearts", "Moons", "Swirls", "Snowflakes", "Petals", "Butterflies", "Bokeh", "Crystals", "Cubes", "Sparkles"
   );
   private final StringListSetting field1 = this.fn1(new StringListSetting("Mode", list1, "Lanterns", "Ghosts", "Fireflies", "Stars"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Count", 160.0, 10.0, 800.0, 10.0));
   private final RangeSetting field3 = this.fn1(new RangeSetting("Lifetime", 5.0, 11.0, 1.0, 25.0, 0.5, "s"));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Spawn Radius", 24.0, 6.0, 64.0, 1.0));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Scale", 0.35, 0.05, 1.5, 0.01));
   private final EventHelper3 field6 = this.fn1(new EventHelper3("Motion", "Float", "Float", "Rise", "Fall", "Wander"));
   private final NumberSetting field7 = this.fn1(new NumberSetting("Speed", 1.0, 0.1, 4.0, 0.1));
   private final EventHelper3 field8 = this.fn1(new EventHelper3("Color Mode", "Theme", "Theme", "Rainbow", "Custom", "White"));
   private final EventHelper3 field9 = this.fn1(new EventHelper3("Lantern Style", "Warm", "Warm", "Colored"));
   private final ColorSetting field10 = this.fn1(new ColorSetting("Custom Color", -11654, false));
   private final EventHelper2 field11 = this.fn1(new EventHelper2("Glow", true));
   private final EventHelper3 field12 = this.fn1(new EventHelper3("Visibility", "Always", "Always", "Night Only", "Day Only"));
   private final List<CoreHelper36> list2 = new ArrayList<>();
   private final Random field13 = new Random();

   public Ambience() {
      super("Ambience", "Lanterns, wisps, fireflies and ambient particles around you", Category.field2, SubCategory.field25);
      this.field10.fn1(() -> this.field8.fn98("Custom"));
      this.field9.fn1(() -> this.field1.fn96("Lanterns"));
   }

   @Override
   public void fn76() {
      this.list2.clear();
   }

   private NetEnum2 fn17(String var1) {
      int var5;
      Module[] var10000 = Category.fn120();
      byte var4 = -1;
      Module[] var2 = var10000;
      var5 = var1.hashCode();
      label132:
      if (var2 != null) {
         switch (var5) {
            case -1537399859:
               var5 = ((var1.equals("Lanterns")) ? 1 : 0);
               if (var2 == null) {
                  break label132;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 0;
               if (var2 != null) {
                  break;
               }
            case 2132136932:
               var5 = ((var1.equals("Ghosts")) ? 1 : 0);
               if (var2 == null) {
                  break label132;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 1;
               if (var2 != null) {
                  break;
               }
            case 1723967419:
               var5 = ((var1.equals("Fireflies")) ? 1 : 0);
               if (var2 == null) {
                  break label132;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 2;
               if (var2 != null) {
                  break;
               }
            case -2137389811:
               var5 = ((var1.equals("Hearts")) ? 1 : 0);
               if (var2 == null) {
                  break label132;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 3;
               if (var2 != null) {
                  break;
               }
            case 74528114:
               var5 = ((var1.equals("Moons")) ? 1 : 0);
               if (var2 == null) {
                  break label132;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 4;
               if (var2 != null) {
                  break;
               }
            case -1805607692:
               var5 = ((var1.equals("Swirls")) ? 1 : 0);
               if (var2 == null) {
                  break label132;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 5;
               if (var2 != null) {
                  break;
               }
            case 1057836929:
               var5 = ((var1.equals("Snowflakes")) ? 1 : 0);
               if (var2 == null) {
                  break label132;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 6;
               if (var2 != null) {
                  break;
               }
            case -1907807159:
               var5 = ((var1.equals("Petals")) ? 1 : 0);
               if (var2 == null) {
                  break label132;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 7;
               if (var2 != null) {
                  break;
               }
            case -255898063:
               var5 = ((var1.equals("Butterflies")) ? 1 : 0);
               if (var2 == null) {
                  break label132;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 8;
               if (var2 != null) {
                  break;
               }
            case 64365249:
               var5 = ((var1.equals("Bokeh")) ? 1 : 0);
               if (var2 == null) {
                  break label132;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 9;
               if (var2 != null) {
                  break;
               }
            case -1820702691:
               var5 = ((var1.equals("Crystals")) ? 1 : 0);
               if (var2 == null) {
                  break label132;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 10;
               if (var2 != null) {
                  break;
               }
            case 65458878:
               var5 = ((var1.equals("Cubes")) ? 1 : 0);
               if (var2 == null) {
                  break label132;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 11;
               if (var2 != null) {
                  break;
               }
            case 2126137917:
               var5 = ((var1.equals("Sparkles")) ? 1 : 0);
               if (var2 == null) {
                  break label132;
               }

               if (var5 != 0) {
                  var4 = 12;
               }
         }

         var5 = var4;
      }
      return switch (var5) {
         case 0 -> NetEnum2.field9;
         case 1 -> NetEnum2.field11;
         case 2 -> NetEnum2.field2;
         case 3 -> NetEnum2.field4;
         case 4 -> NetEnum2.field5;
         case 5 -> NetEnum2.field6;
         case 6 -> NetEnum2.field7;
         case 7 -> NetEnum2.field8;
         case 8 -> NetEnum2.field15;
         case 9 -> NetEnum2.field13;
         case 10 -> NetEnum2.field14;
         case 11 -> NetEnum2.field16;
         case 12 -> NetEnum2.field12;
         default -> NetEnum2.field3;
      };
   }

   private void fn1(CoreHelper36 var1, class_243 var2, boolean var3) {
      int var21 = 0;
      int var22 = 0;
      List var5 = this.field1.fn702();
      Module[] var10000 = Category.fn120();
      var1.str1 = (String)var5.get(this.field13.nextInt(var5.size()));
      var1.field1 = this.fn17(var1.str1);
      double var6 = this.field4.fn724();
      double var8 = this.field13.nextDouble() * Math.PI * 2.0;
      double var10 = Math.sqrt(this.field13.nextDouble()) * var6;
      var1.doubleVal1 = var2.field_1352 + Math.cos(var8) * var10;
      var1.doubleVal3 = var2.field_1350 + Math.sin(var8) * var10;
      Module[] var4 = var10000;
      var1.doubleVal2 = var2.field_1351 + (this.field13.nextDouble() * 1.1 - 0.35) * var6 * 0.55;
      CoreHelper36 var20 = var1;
      float var10001 = (float)this.field3.fn716();
      if (var4 != null) {
         var1.floatVal2 = var10001;
         var20 = var1;
         var10001 = var3 ? this.field13.nextFloat() * var1.floatVal2 : 0.0F;
      }

      double var12;
      double var14;
      var20.floatVal1 = var10001;
      var1.floatVal3 = this.field5.fn718() * (0.6F + this.field13.nextFloat() * 0.8F);
      var1.floatVal4 = this.field13.nextFloat() * 6.28F;
      var1.floatVal5 = (this.field13.nextFloat() - 0.5F) * 1.5F;
      var1.floatVal6 = this.field13.nextFloat() * 100.0F;
      var1.floatVal7 = this.field13.nextFloat();
      var12 = this.field7.fn724();
      var14 = 0.25 * var12;
      var1.doubleVal4 = (this.field13.nextDouble() - 0.5) * var14;
      var1.doubleVal6 = (this.field13.nextDouble() - 0.5) * var14;
      String var16 = this.field6.fn724();
      byte var17 = -1;
      var22 = (byte)((byte)(var16.hashCode()));
      label119:
      if (var4 != null) {
         switch (var22) {
            case 2547433:
               var22 = (byte)((var16.equals("Rise")) ? 1 : 0);
               if (var4 == null) {
                  break label119;
               }

               if (var22 == 0) {
                  break;
               }

               var17 = 0;
               if (var4 != null) {
                  break;
               }
            case 2182043:
               var22 = (byte)((var16.equals("Fall")) ? 1 : 0);
               if (var4 == null) {
                  break label119;
               }

               if (var22 == 0) {
                  break;
               }

               var17 = 1;
               if (var4 != null) {
                  break;
               }
            case -1711273267:
               var22 = (byte)((var16.equals("Wander")) ? 1 : 0);
               if (var4 == null) {
                  break label119;
               }

               if (var22 != 0) {
                  var17 = 2;
               }
         }

         var22 = var17;
      }
      var1.doubleVal5 = switch (var22) {
         case 0 -> 0.35 * var12;
         case 1 -> -0.45 * var12;
         case 2 -> (this.field13.nextDouble() - 0.5) * var14;
         default -> (this.field13.nextDouble() - 0.5) * 0.08 * var12;
      };
      var16 = var1.str1;
      var17 = -1;
      var21 = (byte)((byte)(var16.hashCode()));
      label99:
      if (var4 != null) {
         switch (var21) {
            case -1537399859:
               var21 = (byte)((var16.equals("Lanterns")) ? 1 : 0);
               if (var4 == null) {
                  break label99;
               }

               if (var21 == 0) {
                  break;
               }

               var17 = 0;
               if (var4 != null) {
                  break;
               }
            case 1057836929:
               var21 = (byte)((var16.equals("Snowflakes")) ? 1 : 0);
               if (var4 == null) {
                  break label99;
               }

               if (var21 == 0) {
                  break;
               }

               var17 = 1;
               if (var4 != null) {
                  break;
               }
            case -1907807159:
               var21 = (byte)((var16.equals("Petals")) ? 1 : 0);
               if (var4 == null) {
                  break label99;
               }

               if (var21 == 0) {
                  break;
               }

               var17 = 2;
               if (var4 != null) {
                  break;
               }
            case 2132136932:
               var21 = (byte)((var16.equals("Ghosts")) ? 1 : 0);
               if (var4 == null) {
                  break label99;
               }

               if (var21 == 0) {
                  break;
               }

               var17 = 3;
               if (var4 != null) {
                  break;
               }
            case 1723967419:
               var21 = (byte)((var16.equals("Fireflies")) ? 1 : 0);
               if (var4 == null) {
                  break label99;
               }

               if (var21 == 0) {
                  break;
               }

               var17 = 4;
               if (var4 != null) {
                  break;
               }
            case -255898063:
               var21 = (byte)((var16.equals("Butterflies")) ? 1 : 0);
               if (var4 == null) {
                  break label99;
               }

               if (var21 != 0) {
                  var17 = 5;
               }
         }

         var21 = var17;
      }

      switch (var21) {
         case 0:
            var1.doubleVal2 = var2.field_1351 + (this.field13.nextDouble() * 0.7 - 0.45) * var6 * 0.5;
            var1.doubleVal5 = (0.35 + this.field13.nextDouble() * 0.35) * var12;
            var1.doubleVal4 *= 0.4;
            var1.doubleVal6 *= 0.4;
            var1.floatVal3 *= 1.5F;
            var1.floatVal5 = 0.0F;
            var1.floatVal4 = 0.0F;
            if (var4 != null) {
               break;
            }
         case 1:
         case 2:
            var1.doubleVal5 = -(0.35 + this.field13.nextDouble() * 0.3) * var12;
            var1.floatVal5 = (this.field13.nextFloat() - 0.5F) * 2.5F;
            var1.doubleVal2 = var2.field_1351 + this.field13.nextDouble() * var6 * 0.6;
            if (var4 != null) {
               break;
            }
         case 3:
            var1.floatVal3 *= 1.3F;
            var1.floatVal5 = 0.0F;
            var1.floatVal4 = 0.0F;
            var1.doubleVal4 = (this.field13.nextDouble() - 0.5) * 0.8 * var12;
            var1.doubleVal6 = (this.field13.nextDouble() - 0.5) * 0.8 * var12;
            if (var4 != null) {
               break;
            }
         case 4:
            var1.floatVal3 *= 0.45F;
            var1.floatVal5 = 0.0F;
            if (var4 != null) {
               break;
            }
         case 5:
            var1.floatVal5 = 0.0F;
            var1.floatVal4 = 0.0F;
      }
   }

   private int fn1(CoreHelper36 var1) {
      Module[] var2 = Category.fn120();
      int var10000 = ((UtilHelper3.fn28()) ? 1 : 0);
      if (var2 != null) {
         if (var10000 == 0) {
            String var3 = this.field8.fn724();
            byte var4 = -1;
            var10000 = var3.hashCode();
            label49:
            if (var2 != null) {
               switch (var10000) {
                  case -1656737386:
                     var10000 = ((var3.equals("Rainbow")) ? 1 : 0);
                     if (var2 == null) {
                        break label49;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var4 = 0;
                     if (var2 != null) {
                        break;
                     }
                  case 2029746065:
                     var10000 = ((var3.equals("Custom")) ? 1 : 0);
                     if (var2 == null) {
                        break label49;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var4 = 1;
                     if (var2 != null) {
                        break;
                     }
                  case 83549193:
                     var10000 = ((var3.equals("White")) ? 1 : 0);
                     if (var2 == null) {
                        break label49;
                     }

                     if (var10000 != 0) {
                        var4 = 2;
                     }
               }

               var10000 = var4;
            }

            if (var2 != null) {
               switch (var10000) {
                  case 0:
                     var10000 = UtilHelper3_2.fn1(var1.floatVal7, 1.0F);
                     break;
                  case 1:
                     var10000 = this.field10.fn722();
                     break;
                  case 2:
                     var10000 = -1;
                     break;
                  default:
                     var10000 = SakuraBootstrap.fn625().fn49(var1.floatVal7);
               }
            }

            return var10000;
         }

         var10000 = UtilHelper3.fn4(var1.floatVal7);
      }

      return var10000;
   }

   private boolean fn81() {
      int var8 = 0;
      Module[] var10000 = Category.fn120();
      String var2 = this.field12.fn724();
      Module[] var1 = var10000;
      boolean var6 = var2.equalsIgnoreCase("Always");
      if (var1 != null) {
         label56:
         if (!var6) {
            class_638 var7 = mcObj1.field_1687;
            if (var1 != null) {
               if (mcObj1.field_1687 == null) {
                  break label56;
               }

               var7 = mcObj1.field_1687;
            }

            label46: {
               label63: {
                  long var3 = var7.method_8532() % 24000L;
                  long var10;
                  var8 = (var10 = var3 - 12600L) == 0L ? 0 : (var10 < 0L ? -1 : 1);
                  if (var1 != null) {
                     if (var8 < 0) {
                        break label63;
                     }

                     long var11;
                     var8 = (var11 = var3 - 23400L) == 0L ? 0 : (var11 < 0L ? -1 : 1);
                  }

                  if (var1 == null) {
                     break label46;
                  }

                  if (var8 <= 0) {
                     var8 = 1;
                     break label46;
                  }
               }

               var8 = 0;
            }

            int var5 = var8;
            int var9 = ((var2.equalsIgnoreCase("Night Only")) ? 1 : 0);
            if (var1 != null) {
               if (var9 != 0) {
                  return (var5 != 0);
               }

               var9 = var5;
            }

            if (var1 != null) {
               var9 = var9 == 0 ? 1 : 0;
            }

            return (var9 != 0);
         }

         var6 = true;
      }

      return var6;
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      Module[] var3 = Category.fn120();
      if (!this.field1.fn702().isEmpty() && mcObj1.field_1724 != null && this.fn81()) {
         class_243 var4 = mcObj1.field_1724.method_30950(var2);
         int var5 = Math.min(this.field2.fn719(), Performance.fn118());

         label118:
         while (true) {
            if (this.list2.size() < var5) {
               CoreHelper36 var6 = new CoreHelper36();
               this.fn1(var6, var4, true);
               this.list2.add(var6);
               if (var3 == null) {
                  break;
               }

               if (var3 != null) {
                  continue;
               }
            }

            while (true) {
               if (this.list2.size() <= var5) {
                  break label118;
               }

               this.list2.remove(this.list2.size() - 1);
               if (var3 == null) {
                  return;
               }

               if (var3 == null) {
                  break label118;
               }
            }
         }

         float var32 = UtilHelper1.fn18();
         float var7 = UtilHelper1.fn20();
         double var8 = this.field4.fn724();
         double var10 = var8 * 1.35;

         for (CoreHelper36 var13 : this.list2) {
            label100: {
               Ambience var34;
               label99: {
                  label128: {
                     var13.floatVal1 += var32;
                     double var14 = var13.doubleVal1 - var4.field_1352;
                     double var16 = var13.doubleVal3 - var4.field_1350;
                     double var18 = var13.doubleVal2 - var4.field_1351;
                     float var38;
                     int var10000 = (var38 = var13.floatVal1 - var13.floatVal2) == 0.0F ? 0 : (var38 < 0.0F ? -1 : 1);
                     if (var3 != null) {
                        if (var10000 >= 0) {
                           break label128;
                        }

                        double var39;
                        var10000 = (var39 = var14 * var14 + var16 * var16 - var10 * var10) == 0.0 ? 0 : (var39 < 0.0 ? -1 : 1);
                     }

                     if (var3 != null) {
                        if (var10000 > 0) {
                           break label128;
                        }

                        double var40;
                        var10000 = (var40 = Math.abs(var18) - var8 * 1.2) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
                     }

                     if (var3 != null) {
                        if (var10000 > 0) {
                           break label128;
                        }

                        var34 = this;
                        if (var3 == null) {
                           break label99;
                        }

                        var10000 = ((this.field1.fn96(var13.str1)) ? 1 : 0);
                     }

                     if (var10000 != 0) {
                        label81: {
                           double var20;
                           double var22;
                           double var24;
                           label131: {
                              var20 = Math.sin(var7 * 0.9 + var13.floatVal6) * 0.18 * this.field7.fn724();
                              var22 = Math.cos(var7 * 0.7 + var13.floatVal6 * 1.3) * 0.18 * this.field7.fn724();
                              var24 = 0.0;
                              boolean var35 = var13.str1.equals("Ghosts");
                              if (var3 != null) {
                                 if (var35) {
                                    var24 = Math.sin(var7 * 2.2 + var13.floatVal6) * 0.35;
                                    if (var3 != null) {
                                       break label131;
                                    }
                                 }

                                 var35 = var13.str1.equals("Butterflies");
                              }

                              if (var3 != null) {
                                 if (var35) {
                                    var24 = Math.sin(var7 * 5.0F + var13.floatVal6) * 0.6;
                                    if (var3 != null) {
                                       break label131;
                                    }
                                 }

                                 var35 = var13.str1.equals("Fireflies");
                              }

                              if (var35) {
                                 var20 *= 2.5;
                                 var22 *= 2.5;
                                 var24 = Math.sin(var7 * 1.7 + var13.floatVal6) * 0.25;
                              }
                           }

                           var13.doubleVal1 = var13.doubleVal1 + (var13.doubleVal4 + var20) * var32;
                           var13.doubleVal2 = var13.doubleVal2 + (var13.doubleVal5 + var24) * var32;
                           var13.doubleVal3 = var13.doubleVal3 + (var13.doubleVal6 + var22) * var32;
                           var13.floatVal4 = var13.floatVal4 + var13.floatVal5 * var32;
                        }

                        float var26 = var13.floatVal1 / var13.floatVal2;
                        float var27 = Math.min(1.0F, var26 / 0.15F) * Math.min(1.0F, (1.0F - var26) / 0.25F);
                        double var28 = Math.sqrt(var14 * var14 + var16 * var16);
                        double var37 = var28;
                        double var10001 = var8;
                        if (var3 != null) {
                           if (var28 > var8) {
                              var27 *= (float)Math.max(0.0, 1.0 - (var28 - var8) / (var10 - var8));
                           }

                           var37 = var13.doubleVal1;
                           var10001 = var13.doubleVal2;
                        }

                        double var30 = Math.sqrt(WorldFxRenderer.fn12(var37, var10001, var13.doubleVal3));
                        var27 *= UtilHelper5.fn10((float)((var30 - 1.2) / 2.5));
                        if (!(var27 <= 0.01F)) {
                           this.fn1(var13, var27, var7);
                        }

                        if (var3 != null) {
                           break label100;
                        }
                     }
                  }

                  var34 = this;
               }

               var34.fn1(var13, var4, false);
            }

            if (var3 == null) {
               break;
            }
         }
      }
   }

   private void fn1(CoreHelper36 var1, float var2, float var3) {
      NetEnum2 var27 = null;
      int var20 = 0;
      Module[] var4;
      int var10000;
      label177: {
         label180: {
            var4 = Category.fn120();
            var10000 = (byte)((this.field11.fn705()) ? 1 : 0);
            if (var4 != null) {
               if (var10000 == 0) {
                  break label180;
               }

               var10000 = (byte)((Performance.fn81()) ? 1 : 0);
            }

            if (var4 == null) {
               break label177;
            }

            if (var10000 != 0) {
               var10000 = 1;
               break label177;
            }
         }

         var10000 = 0;
      }

      int var5;
      int var6;
      var5 = (byte)var10000;
      var6 = this.fn1(var1);
      String var7 = var1.str1;
      byte var8 = -1;
      var10000 = (byte)((byte)(var7.hashCode()));
      label166:
      if (var4 != null) {
         switch (var10000) {
            case -1537399859:
               var10000 = (byte)((var7.equals("Lanterns")) ? 1 : 0);
               if (var4 == null) {
                  break label166;
               }

               if (var10000 == 0) {
                  break;
               }

               var8 = 0;
               if (var4 != null) {
                  break;
               }
            case 2132136932:
               var10000 = (byte)((var7.equals("Ghosts")) ? 1 : 0);
               if (var4 == null) {
                  break label166;
               }

               if (var10000 == 0) {
                  break;
               }

               var8 = 1;
               if (var4 != null) {
                  break;
               }
            case 1723967419:
               var10000 = (byte)((var7.equals("Fireflies")) ? 1 : 0);
               if (var4 == null) {
                  break label166;
               }

               if (var10000 == 0) {
                  break;
               }

               var8 = 2;
               if (var4 != null) {
                  break;
               }
            case -255898063:
               var10000 = (byte)((var7.equals("Butterflies")) ? 1 : 0);
               if (var4 == null) {
                  break label166;
               }

               if (var10000 != 0) {
                  var8 = 3;
               }
         }

         var10000 = var8;
      }

      if (var4 != null) {
         label139: {
            label185: {
               switch (var10000) {
                  case 0:
                     float var9;
                     float var10;
                     var9 = 0.85F + 0.15F * (float)Math.sin(var3 * 9.0F + var1.floatVal6) * (float)Math.sin(var3 * 5.3 + var1.floatVal6 * 2.0F);
                     var10 = (float)Math.sin(var3 * 0.8 + var1.floatVal6) * 0.08F;
                     var20 = ((UtilHelper3.fn28()) ? 1 : 0);
                     label131:
                     if (var4 != null) {
                        if (var20 == 0) {
                           var20 = ((this.field9.fn98("Colored")) ? 1 : 0);
                           if (var4 == null) {
                              break label131;
                           }

                           if (var20 == 0) {
                              var20 = 0;
                              break label131;
                           }
                        }

                        var20 = 1;
                     }

                     byte var11 = (byte)((byte)(var20));
                     var10000 = var11;
                     if (var4 != null) {
                        var10000 = (byte)((byte)(var11 != 0 ? var6 : -26052));
                     }

                     int var12 = var10000;
                     var10000 = var11;
                     if (var4 != null) {
                        var10000 = (byte)((byte)(var11 != 0 ? UtilHelper3_2.fn1(var12, -1, 0.45F) : -11654));
                     }

                     int var13 = var10000;
                     int var23 = var5;
                     if (var4 != null) {
                        if (var5 != 0) {
                           WorldFxRenderer.fn2(
                              NetEnum2.field1,
                              var1.doubleVal1,
                              var1.doubleVal2 - var1.floatVal3 * 0.12,
                              var1.doubleVal3,
                              var1.floatVal3 * 2.6F,
                              0.0F,
                              UtilHelper3_2.fn2(var12, var2 * 0.45F * var9),
                              true
                           );
                        }

                        var23 = var11;
                     }

                     NetEnum2 var24 = var23 != 0 ? NetEnum2.field17 : NetEnum2.field9;
                     int var10006 = var11;
                     if (var4 != null) {
                        var10006 = var11 != 0 ? UtilHelper3_2.fn1(var12, -1, 0.2F) : -1;
                     }

                     WorldFxRenderer.fn2(
                        var24, var1.doubleVal1, var1.doubleVal2, var1.doubleVal3, var1.floatVal3, var10, UtilHelper3_2.fn2(var10006, var2), false
                     );
                     WorldFxRenderer.fn2(
                        NetEnum2.field1,
                        var1.doubleVal1,
                        var1.doubleVal2 - var1.floatVal3 * 0.2,
                        var1.doubleVal3,
                        var1.floatVal3 * 0.7F,
                        0.0F,
                        UtilHelper3_2.fn2(var13, var2 * 0.8F * var9),
                        true
                     );
                     if (var4 != null) {
                        return;
                     }
                  case 1:
                     int var14 = UtilHelper3_2.fn1(var6, -1, 0.55F);
                     float var15 = (float)Math.sin(var3 * 1.8 + var1.floatVal6) * 0.12F;
                     if (var4 != null) {
                        if (var5 != 0) {
                           WorldFxRenderer.fn2(
                              NetEnum2.field1,
                              var1.doubleVal1,
                              var1.doubleVal2,
                              var1.doubleVal3,
                              var1.floatVal3 * 2.0F,
                              0.0F,
                              UtilHelper3_2.fn2(var6, var2 * 0.35F),
                              true
                           );
                        }

                        WorldFxRenderer.fn2(
                           NetEnum2.field11,
                           var1.doubleVal1,
                           var1.doubleVal2,
                           var1.doubleVal3,
                           var1.floatVal3,
                           var15,
                           UtilHelper3_2.fn2(var14, var2 * 0.9F),
                           true
                        );
                     }

                     if (var4 != null) {
                        return;
                     }
                  case 2:
                     break;
                  case 3:
                     break label185;
                  default:
                     break label139;
               }

               float var16;
               label121: {
                  var16 = 0.35F + 0.65F * (float)Math.max(0.0, Math.sin(var3 * 2.5 + var1.floatVal6));
                  var10000 = (byte)((UtilHelper3.fn28()) ? 1 : 0);
                  if (var4 != null) {
                     if (var10000 != 0) {
                        var10000 = (byte)((byte)(UtilHelper3_2.fn1(var6, -1, 0.2F)));
                        break label121;
                     }

                     var10000 = (byte)((byte)(var6));
                  }

                  var10000 = (byte)((byte)(UtilHelper3_2.fn1(var10000, -3168, 0.5F)));
               }

               int var17 = var10000;
               WorldFxRenderer.fn2(
                  NetEnum2.field1,
                  var1.doubleVal1,
                  var1.doubleVal2,
                  var1.doubleVal3,
                  var1.floatVal3 * 4.0F,
                  0.0F,
                  UtilHelper3_2.fn2(var17, var2 * var16 * 0.5F),
                  true
               );
               WorldFxRenderer.fn2(
                  NetEnum2.field2, var1.doubleVal1, var1.doubleVal2, var1.doubleVal3, var1.floatVal3, 0.0F, UtilHelper3_2.fn2(var17, var2 * var16), true
               );
               if (var4 != null) {
                  return;
               }
            }

            float var18 = 0.55F + 0.45F * Math.abs((float)Math.sin(var3 * 14.0F + var1.floatVal6));
            WorldFxRenderer.fn2(
               NetEnum2.field15,
               var1.doubleVal1,
               var1.doubleVal2,
               var1.doubleVal3,
               var1.floatVal3 * var18,
               (float)Math.sin(var3 + var1.floatVal6) * 0.3F,
               UtilHelper3_2.fn2(var6, var2),
               (var5 != 0)
            );
            if (var4 != null) {
               return;
            }
         }

         var10000 = var5;
      }

      label102: {
         if (var10000 != 0) {
            var27 = var1.field1;
            if (var4 == null) {
               break label102;
            }

            if (var1.field1 != NetEnum2.field13) {
               WorldFxRenderer.fn2(
                  NetEnum2.field1, var1.doubleVal1, var1.doubleVal2, var1.doubleVal3, var1.floatVal3 * 1.8F, 0.0F, UtilHelper3_2.fn2(var6, var2 * 0.3F), true
               );
            }
         }

         var27 = var1.field1;
      }

      WorldFxRenderer.fn2(
         var27,
         var1.doubleVal1,
         var1.doubleVal2,
         var1.doubleVal3,
         var1.floatVal3,
         var1.floatVal4,
         UtilHelper3_2.fn2(var6, var2 * (var1.field1 == NetEnum2.field13 ? 0.6F : 1.0F)),
         (var5 != 0)
      );
   }
}
