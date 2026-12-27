package sakura.module;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1309;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_638;
import sakura.core.Category;
import sakura.core.CoreHelper87;
import sakura.core.CoreHelper94;
import sakura.event.ColorSetting;
import sakura.event.EventHelper1;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.EventHelper4;
import sakura.event.EventHelper5;
import sakura.event.NumberSetting;
import sakura.event.StringListSetting;
import sakura.math.SakuraBootstrap;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper2;
import sakura.util.UtilHelper3;
import sakura.util.UtilHelper3_2;

public class Fireworks extends ModuleHelper13 {
   private static final List<String> list1 = List.of("Sphere", "Ring", "Heart", "Star", "Willow", "Palm", "Crossette", "Spiral", "Double Ring");
   private final StringListSetting field1 = this.fn1(
      new StringListSetting("Triggers", List.of("Ambient", "Kill", "Level Up", "Join", "Key"), "Ambient", "Kill")
   );
   private final EventHelper1 field2 = this.fn1(new EventHelper1("Launch Key"));
   private final EventHelper5 field3 = this.fn1(new EventHelper5("Launch Show", () -> this.fn17(4)));
   private final EventHelper4 field4 = this.fn1(new EventHelper4("Ambient Show"));
   private final NumberSetting field5 = this.field4.fn8(new NumberSetting("Per Minute", 12.0, 1.0, 60.0, 1.0));
   private final EventHelper2 field6 = this.field4.fn8(new EventHelper2("Only At Night", true));
   private final NumberSetting field7 = this.field4.fn8(new NumberSetting("Distance", 28.0, 10.0, 120.0, 5.0, " b"));
   private final NumberSetting field8 = this.field4.fn8(new NumberSetting("Burst Height", 24.0, 10.0, 80.0, 2.0, " b"));
   private final EventHelper4 field9 = this.fn1(new EventHelper4("Look"));
   private final StringListSetting field10 = this.field9
      .fn8(new StringListSetting("Patterns", list1, "Sphere", "Ring", "Heart", "Willow", "Palm", "Crossette"));
   private final EventHelper3 field11 = this.field9.fn8(new EventHelper3("Colors", "Random", "Random", "Theme", "Rainbow", "Gold", "Custom"));
   private final ColorSetting field12 = this.field9.fn8(new ColorSetting("Color", -42358, false));
   private final ColorSetting field13 = this.field9.fn8(new ColorSetting("Second Color", -9447681, false));
   private final NumberSetting field14 = this.field9.fn8(new NumberSetting("Size", 1.0, 0.3, 3.0, 0.05, "x"));
   private final NumberSetting field15 = this.field9.fn8(new NumberSetting("Sparks", 60.0, 20.0, 200.0, 5.0));
   private final NumberSetting field16 = this.field9.fn8(new NumberSetting("Gravity", 1.0, 0.0, 3.0, 0.05, "x"));
   private final NumberSetting field17 = this.field9.fn8(new NumberSetting("Spark Life", 1.6, 0.5, 4.0, 0.1, "s"));
   private final EventHelper2 field18 = this.field9.fn8(new EventHelper2("Glitter", true));
   private final EventHelper2 field19 = this.field9.fn8(new EventHelper2("Trails", true));
   private final EventHelper2 field20 = this.field9.fn8(new EventHelper2("Sky Flash", true));
   private final EventHelper4 field21 = this.fn1(new EventHelper4("Sound"));
   private final EventHelper2 field22 = this.field21.fn8(new EventHelper2("Enabled", true));
   private final NumberSetting field23 = this.field21.fn8(new NumberSetting("Volume", 0.6, 0.05, 1.0, 0.05));
   private final List<CoreHelper87> list2 = new ArrayList<>();
   private final List<CoreHelper94> list3 = new ArrayList<>();
   private final List<double[]> list4 = new ArrayList<>();
   private final Random field24 = new Random();
   private double doubleVal1;
   private int intVal1 = -1;
   private boolean flag1;

   public Fireworks() {
      super("Fireworks", "Firework displays with nine patterns, night shows and event triggers", Category.field2, SubCategory.field25);
      this.field2.fn1(() -> this.field1.fn96("Key"));
      this.field12.fn1(() -> this.field11.fn98("Custom"));
      this.field13.fn1(() -> this.field11.fn98("Custom"));
      this.field23.fn1(this.field22::fn705);
      UtilHelper2.fn1((Consumer<class_1309>)(var1 -> {
         Fireworks var3;
         label24: {
            Module[] var2 = Category.fn120();
            boolean var10000 = this.fn273();
            if (var2 != null) {
               if (!var10000) {
                  return;
               }

               var3 = this;
               if (var2 == null) {
                  break label24;
               }

               var10000 = this.field1.fn96("Kill");
            }

            if (!var10000) {
               return;
            }

            var3 = this;
         }

         var3.fn1(var1.method_23317(), var1.method_23318() + 1.0, var1.method_23321(), 14 + this.field24.nextInt(6), null);
      }));
   }

   @Override
   public void fn73() {
      this.flag1 = false;
   }

   @Override
   public void fn76() {
      this.list2.clear();
      this.list3.clear();
      this.list4.clear();
      this.intVal1 = -1;
   }

   @Override
   public void fn20(int var1) {
      Module[] var2 = Category.fn120();
      int var10000 = ((this.field1.fn96("Key")) ? 1 : 0);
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
         this.fn17(3);
      }
   }

   private void fn17(int var1) {
      Module[] var2 = Category.fn120();
      if (mcObj1.field_1724 != null) {
         int var3 = 0;

         while (var3 < var1) {
            double var4 = this.field24.nextDouble() * Math.PI * 2.0;
            double var6 = this.field7.fn718() * (0.4 + this.field24.nextDouble() * 0.6);
            this.fn1(
               mcObj1.field_1724.method_23317() + Math.cos(var4) * var6,
               mcObj1.field_1724.method_23318(),
               mcObj1.field_1724.method_23321() + Math.sin(var4) * var6,
               this.field8.fn718() * (0.7F + this.field24.nextFloat() * 0.5F),
               null
            );
            var3++;
            if (var2 == null) {
               break;
            }
         }
      }
   }

   @Override
   public void fn75() {
      int var10 = 0;
      int var11 = 0;
      boolean var8 = false;
      int var9 = 0;
      Module[] var1 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var1 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      if (var10000.field_1687 != null) {
         double var2;
         var2 = UtilHelper1.fn19();
         var8 = this.field1.fn96("Join");
         label87:
         if (var1 != null) {
            if (var8) {
               var8 = this.flag1;
               if (var1 == null) {
                  break label87;
               }

               if (!this.flag1) {
                  this.flag1 = true;
                  this.fn17(5);
               }
            }

            var8 = (mcObj1.field_1724.field_7520 != 0);
         }

         int var4 = ((var8) ? 1 : 0);
         var9 = this.intVal1;
         label79:
         if (var1 != null) {
            if (this.intVal1 >= 0) {
               var9 = var4;
               if (var1 == null) {
                  break label79;
               }

               if (var4 > this.intVal1) {
                  var9 = ((this.field1.fn96("Level Up")) ? 1 : 0);
                  if (var1 == null) {
                     break label79;
                  }

                  if (var9 != 0) {
                     this.fn1(mcObj1.field_1724.method_23317(), mcObj1.field_1724.method_23318() + 1.0, mcObj1.field_1724.method_23321(), 12.0F, "Star");
                  }
               }
            }

            this.intVal1 = var4;
            var9 = ((this.field1.fn96("Ambient")) ? 1 : 0);
         }

         if (var9 != 0) {
            label68: {
               label101: {
                  long var5 = Math.floorMod(mcObj1.field_1687.method_8532(), 24000L);
                  long var12;
                  var10 = (var12 = var5 - 12600L) == 0L ? 0 : (var12 < 0L ? -1 : 1);
                  if (var1 != null) {
                     if (var10 <= 0) {
                        break label101;
                     }

                     long var13;
                     var10 = (var13 = var5 - 23400L) == 0L ? 0 : (var13 < 0L ? -1 : 1);
                  }

                  if (var1 == null) {
                     break label68;
                  }

                  if (var10 < 0) {
                     var10 = 1;
                     break label68;
                  }
               }

               var10 = 0;
            }

            int var7 = var10;
            var11 = ((this.field6.fn705()) ? 1 : 0);
            label57:
            if (var1 != null) {
               if (var11 != 0) {
                  var11 = var7;
                  if (var1 == null) {
                     break label57;
                  }

                  if (var7 == 0) {
                     return;
                  }
               }

               double var14;
               var11 = (var14 = var2 - this.doubleVal1) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
            }

            if (var11 >= 0) {
               this.doubleVal1 = var2 + 60.0 / this.field5.fn718() * (0.5 + this.field24.nextDouble());
               float var15;
               int var10002 = (var15 = this.field24.nextFloat() - 0.25F) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
               if (var1 != null) {
                  var10002 = var10002 < 0 ? 2 : 0;
               }

               this.fn17(1 + var10002);
            }
         }
      }
   }

   private int[] fn85() {
      Module[] var1 = Category.fn120();
      if (UtilHelper3.fn28()) {
         float var5 = this.field24.nextFloat();
         return new int[]{UtilHelper3.fn4(var5), UtilHelper3.fn4(var5 + 0.3F)};
      } else {
         int var10000;
         String var2 = this.field11.fn724();
         byte var3 = -1;
         var10000 = var2.hashCode();
         label59:
         if (var1 != null) {
            switch (var10000) {
               case 80774569:
                  var10000 = ((var2.equals("Theme")) ? 1 : 0);
                  if (var1 == null) {
                     break label59;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var3 = 0;
                  if (var1 != null) {
                     break;
                  }
               case -1656737386:
                  var10000 = ((var2.equals("Rainbow")) ? 1 : 0);
                  if (var1 == null) {
                     break label59;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var3 = 1;
                  if (var1 != null) {
                     break;
                  }
               case 2225280:
                  var10000 = ((var2.equals("Gold")) ? 1 : 0);
                  if (var1 == null) {
                     break label59;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var3 = 2;
                  if (var1 != null) {
                     break;
                  }
               case 2029746065:
                  var10000 = ((var2.equals("Custom")) ? 1 : 0);
                  if (var1 == null) {
                     break label59;
                  }

                  if (var10000 != 0) {
                     var3 = 3;
                  }
            }

            var10000 = var3;
         }

         if (var1 != null) {
            switch (var10000) {
               case 0:
                  var10000 = 2;
                  break;
               case 1:
                  float var6 = this.field24.nextFloat();
                  return new int[]{UtilHelper3_2.fn1(var6, 0.75F, 1.0F, 255), UtilHelper3_2.fn1((var6 + 0.33F) % 1.0F, 0.75F, 1.0F, 255)};
               case 2:
                  return new int[]{-11430, -3656};
               case 3:
                  return new int[]{this.field12.fn50(0.0F), this.field13.fn50(0.5F)};
               default:
                  float var4 = this.field24.nextFloat();
                  return new int[]{
                     UtilHelper3_2.fn1(var4, 0.7F, 1.0F, 255), UtilHelper3_2.fn1((var4 + 0.08F + this.field24.nextFloat() * 0.5F) % 1.0F, 0.65F, 1.0F, 255)
                  };
            }
         }

         int[] var7 = new int[var10000];
         var7[0] = SakuraBootstrap.fn625().fn648();
         var7[1] = SakuraBootstrap.fn625().fn649();
         return var7;
      }
   }

   private void fn1(double var1, double var3, double var5, float var7, String var8) {
      List var10 = this.field10.fn702();
      Module[] var10000 = Category.fn120();
      CoreHelper87 var11 = new CoreHelper87();
      var11.doubleVal1 = var1;
      var11.doubleVal2 = var3;
      var11.doubleVal3 = var5;
      var11.doubleVal5 = Math.sqrt(18.0F * var7) * 0.9;
      var11.doubleVal4 = (this.field24.nextDouble() - 0.5) * 1.5;
      Module[] var9 = var10000;
      var11.doubleVal6 = (this.field24.nextDouble() - 0.5) * 1.5;
      var11.floatVal2 = (float)(var11.doubleVal5 / 9.0) * 0.95F;
      String var10001 = var8;
      if (var9 != null) {
         if (var8 != null) {
            var10001 = var8;
         } else {
            label28: {
               if (var9 != null) {
                  if (var10.isEmpty()) {
                     var10001 = "Sphere";
                     break label28;
                  }

                  var10001 = (String)var10.get(this.field24.nextInt(var10.size()));
               }

               var10001 = var10001;
            }
         }
      }

      var11.str1 = var10001;
      int[] var12 = this.fn85();
      var11.intVal1 = var12[0];
      var11.intVal2 = var12[1];
      this.list2.add(var11);
      this.fn1(class_3417.field_14702, var1, var3, var5, 1.0F);

      while (this.list2.size() > 30) {
         this.list2.remove(0);
         if (var9 == null) {
            break;
         }
      }
   }

   private void fn1(class_3414 var1, double var2, double var4, double var6, float var8) {
      Module[] var9 = Category.fn120();
      if (this.field22.fn705()) {
         class_638 var10000 = mcObj1.field_1687;
         if (var9 != null) {
            if (mcObj1.field_1687 == null) {
               return;
            }

            var10000 = mcObj1.field_1687;
         }

         var10000.method_8486(
            var2, var4, var6, var1, class_3419.field_15256, this.field23.fn718() * 2.5F, var8 * (0.9F + this.field24.nextFloat() * 0.2F), false
         );
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void fn1(CoreHelper87 var1) {
      Fireworks var69 = null;
      boolean var68 = false;
      Module[] var2;
      int var3;
      double var5;
      double var13;
      double var15;
      int var66;
      var3 = this.field15.fn719();
      Module[] var10000 = Category.fn120();
      float var4 = this.field14.fn718();
      var2 = var10000;
      var5 = 9.0F * var4;
      double var7 = var1.doubleVal1 - mcObj1.field_1724.method_23317();
      double var9 = var1.doubleVal3 - mcObj1.field_1724.method_23321();
      double var11 = Math.max(1.0E-6, Math.hypot(var7, var9));
      var13 = -var9 / var11;
      var15 = var7 / var11;
      String var17 = var1.str1;
      byte var18 = -1;
      var66 = var17.hashCode();
      label333:
      if (var2 != null) {
         switch (var66) {
            case 2547280:
               var66 = ((var17.equals("Ring")) ? 1 : 0);
               if (var2 == null) {
                  break label333;
               }

               if (var66 == 0) {
                  break;
               }

               var18 = 0;
               if (var2 != null) {
                  break;
               }
            case -9063137:
               var66 = ((var17.equals("Double Ring")) ? 1 : 0);
               if (var2 == null) {
                  break label333;
               }

               if (var66 == 0) {
                  break;
               }

               var18 = 1;
               if (var2 != null) {
                  break;
               }
            case 69599270:
               var66 = ((var17.equals("Heart")) ? 1 : 0);
               if (var2 == null) {
                  break label333;
               }

               if (var66 == 0) {
                  break;
               }

               var18 = 2;
               if (var2 != null) {
                  break;
               }
            case 2587250:
               var66 = ((var17.equals("Star")) ? 1 : 0);
               if (var2 == null) {
                  break label333;
               }

               if (var66 == 0) {
                  break;
               }

               var18 = 3;
               if (var2 != null) {
                  break;
               }
            case -1703936678:
               var66 = ((var17.equals("Willow")) ? 1 : 0);
               if (var2 == null) {
                  break label333;
               }

               if (var66 == 0) {
                  break;
               }

               var18 = 4;
               if (var2 != null) {
                  break;
               }
            case 2479954:
               var66 = ((var17.equals("Palm")) ? 1 : 0);
               if (var2 == null) {
                  break label333;
               }

               if (var66 == 0) {
                  break;
               }

               var18 = 5;
               if (var2 != null) {
                  break;
               }
            case -893107328:
               var66 = ((var17.equals("Crossette")) ? 1 : 0);
               if (var2 == null) {
                  break label333;
               }

               if (var66 == 0) {
                  break;
               }

               var18 = 6;
               if (var2 != null) {
                  break;
               }
            case -1812072687:
               var66 = ((var17.equals("Spiral")) ? 1 : 0);
               if (var2 == null) {
                  break label333;
               }

               if (var66 != 0) {
                  var18 = 7;
               }
         }

         var66 = var18;
      }

      CoreHelper87 var10001;
      label289: {
         label343: {
            label344: {
               label345: {
                  if (var2 != null) {
                     label346: {
                        label347: {
                           label348: {
                              label349: {
                                 label350: {
                                    switch (var66) {
                                       case 0:
                                       case 1:
                                          var66 = ((var1.str1.equals("Double Ring")) ? 1 : 0);
                                          if (var2 != null) {
                                             var66 = var66 != 0 ? 2 : 1;
                                          }

                                          int var19 = var66;
                                          int var20 = 0;

                                          while (var20 < var19) {
                                             double var21 = this.field24.nextDouble() * Math.PI;
                                             double var23 = this.field24.nextDouble() * Math.PI;
                                             var68 = false;
                                             if (var2 == null) {
                                                break label344;
                                             }

                                             int var25 = 0;

                                             while (var25 < var3) {
                                                double var26 = var25 * Math.PI * 2.0 / var3;
                                                double var28 = Math.cos(var26);
                                                double var30 = Math.sin(var26) * Math.cos(var21);
                                                double var32 = Math.sin(var26) * Math.sin(var21);
                                                double var34 = var28 * Math.cos(var23) - var32 * Math.sin(var23);
                                                double var36 = var28 * Math.sin(var23) + var32 * Math.cos(var23);
                                                var69 = this;
                                                var10001 = var1;
                                                if (var2 == null) {
                                                   break label289;
                                                }

                                                double var10002 = var34 * var5;
                                                double var10003 = var30 * var5;
                                                double var10004 = var36 * var5;
                                                int var10005 = var20;
                                                if (var2 != null) {
                                                   var10005 = var20 == 0 ? var1.intVal1 : var1.intVal2;
                                                }

                                                this.fn1(var1, var10002, var10003, var10004, var10005, 1.0F, false);
                                                var25++;
                                                if (var2 == null) {
                                                   break;
                                                }
                                             }

                                             var20++;
                                             if (var2 == null) {
                                                break;
                                             }
                                          }

                                          if (var2 != null) {
                                             break label345;
                                          }
                                       case 2:
                                          int var38 = 0;

                                          while (var38 < var3) {
                                             double var40 = var38 * Math.PI * 2.0 / var3;
                                             double var47 = 16.0 * Math.pow(Math.sin(var40), 3.0) / 16.0;
                                             double var55 = (
                                                   13.0 * Math.cos(var40) - 5.0 * Math.cos(2.0 * var40) - 2.0 * Math.cos(3.0 * var40) - Math.cos(4.0 * var40)
                                                )
                                                / 16.0;
                                             this.fn1(var1, var13 * var47 * var5, var55 * var5 + 1.0, var15 * var47 * var5, var1.intVal1, 1.1F, false);
                                             var38++;
                                             if (var2 == null) {
                                                break label345;
                                             }

                                             if (var2 == null) {
                                                break;
                                             }
                                          }

                                          if (var2 != null) {
                                             break label345;
                                          }
                                       case 3:
                                          break;
                                       case 4:
                                          break label350;
                                       case 5:
                                          break label349;
                                       case 6:
                                          break label348;
                                       case 7:
                                          break label347;
                                       default:
                                          break label346;
                                    }

                                    byte var39 = 5;
                                    int var41 = 0;

                                    while (var41 < var3) {
                                       double var22 = (double)var41 / var3 * var39;
                                       int var24 = (int)var22;
                                       double var56 = var22 - var24;
                                       double var27 = var24 * Math.PI * 2.0 / var39 * 2.0 + (Math.PI / 2);
                                       double var29 = (var24 + 1) * Math.PI * 2.0 / var39 * 2.0 + (Math.PI / 2);
                                       double var31 = Math.cos(var27) + (Math.cos(var29) - Math.cos(var27)) * var56;
                                       double var33 = Math.sin(var27) + (Math.sin(var29) - Math.sin(var27)) * var56;
                                       var69 = this;
                                       var10001 = var1;
                                       if (var2 == null) {
                                          break label289;
                                       }

                                       double var73 = var13 * var31 * var5;
                                       double var76 = var33 * var5;
                                       double var79 = var15 * var31 * var5;
                                       int var82 = var41 % 2;
                                       if (var2 != null) {
                                          var82 = var82 == 0 ? var1.intVal1 : var1.intVal2;
                                       }

                                       this.fn1(var1, var73, var76, var79, var82, 1.0F, false);
                                       var41++;
                                       if (var2 == null) {
                                          break;
                                       }
                                    }

                                    if (var2 != null) {
                                       break label345;
                                    }
                                 }

                                 int var42 = 0;

                                 while (var42 < var3) {
                                    double[] var44 = fn6(var42, var3);
                                    CoreHelper94 var48 = this.fn1(
                                       var1, var44[0] * var5 * 0.6, var44[1] * var5 * 0.6, var44[2] * var5 * 0.6, -11430, 2.2F, false
                                    );
                                    var48.floatVal4 = 0.6F;
                                    var48.floatVal5 = 1.8F;
                                    var42++;
                                    if (var2 == null) {
                                       break label345;
                                    }

                                    if (var2 == null) {
                                       break;
                                    }
                                 }

                                 if (var2 != null) {
                                    break label345;
                                 }
                              }

                              byte var43 = 7;
                              int var45 = 0;

                              while (var45 < var43) {
                                 double var49 = var45 * Math.PI * 2.0 / var43;
                                 double var57 = 0.35 + this.field24.nextDouble() * 0.4;
                                 var68 = false;
                                 if (var2 == null) {
                                    break label344;
                                 }

                                 int var62 = 0;

                                 while (var62 < var3 / var43) {
                                    double var64 = var5 * (0.55 + (double)var62 / (var3 / var43) * 0.6);
                                    var69 = this;
                                    var10001 = var1;
                                    if (var2 == null) {
                                       break label289;
                                    }

                                    double var74 = Math.cos(var49) * Math.cos(var57) * var64;
                                    double var77 = Math.sin(var57) * var64;
                                    double var80 = Math.sin(var49) * Math.cos(var57) * var64;
                                    int var83 = var62 % 3;
                                    if (var2 != null) {
                                       var83 = var83 == 0 ? var1.intVal2 : var1.intVal1;
                                    }

                                    this.fn1(var1, var74, var77, var80, var83, 1.3F, false);
                                    var62++;
                                    if (var2 == null) {
                                       break;
                                    }
                                 }

                                 var45++;
                                 if (var2 == null) {
                                    break;
                                 }
                              }

                              if (var2 != null) {
                                 break label345;
                              }
                           }

                           int var46 = Math.max(8, var3 / 6);
                           int var50 = 0;

                           while (var50 < var46) {
                              double[] var52 = fn6(var50, var46);
                              CoreHelper94 var58 = this.fn1(
                                 var1, var52[0] * var5 * 0.8, var52[1] * var5 * 0.8, var52[2] * var5 * 0.8, var1.intVal1, 0.45F, true
                              );
                              var58.floatVal3 *= 1.4F;
                              var50++;
                              if (var2 == null) {
                                 break label345;
                              }

                              if (var2 == null) {
                                 break;
                              }
                           }

                           if (var2 != null) {
                              break label345;
                           }
                        }

                        byte var51 = 4;
                        int var53 = 0;

                        while (var53 < var3) {
                           double var59 = (double)var53 / var3;
                           double var63 = var59 * Math.PI * 2.0 * 2.0 + var53 % var51 * Math.PI * 2.0 / var51;
                           double var65 = var5 * (0.3 + var59 * 0.8);
                           this.fn1(
                              var1,
                              Math.cos(var63) * var65,
                              (var59 - 0.5) * var5 * 0.6,
                              Math.sin(var63) * var65,
                              UtilHelper3_2.fn1(var1.intVal1, var1.intVal2, (float)var59),
                              1.0F,
                              false
                           );
                           var53++;
                           if (var2 == null) {
                              break label345;
                           }

                           if (var2 == null) {
                              break;
                           }
                        }

                        if (var2 != null) {
                           break label345;
                        }
                     }

                     var66 = 0;
                  }

                  int var54 = var66;

                  while (var54 < var3) {
                     double[] var60 = fn6(var54, var3);
                     double var61 = var5 * (0.9 + this.field24.nextDouble() * 0.2);
                     var69 = this;
                     var10001 = var1;
                     if (var2 == null) {
                        break label289;
                     }

                     double var75 = var60[0] * var61;
                     double var78 = var60[1] * var61;
                     double var81 = var60[2] * var61;
                     int var84 = var54 % 3;
                     if (var2 != null) {
                        var84 = var84 == 0 ? var1.intVal2 : var1.intVal1;
                     }

                     this.fn1(var1, var75, var78, var81, var84, 1.0F, false);
                     var54++;
                     if (var2 == null) {
                        break;
                     }
                  }
               }

               var69 = this;
               if (var2 == null) {
                  break label343;
               }

               var68 = this.field20.fn705();
            }

            if (var68) {
               this.list4.add(new double[]{var1.doubleVal1, var1.doubleVal2, var1.doubleVal3, UtilHelper1.fn19(), var1.intVal1});
            }

            var69 = this;
         }

         var10001 = var1;
      }

      net.minecraft.class_3414 var72 = null;
      label158: {
         label157: {
            boolean var71 = var10001.str1.equals("Willow");
            if (var2 != null) {
               if (var71) {
                  break label157;
               }

               var71 = var1.str1.equals("Palm");
            }

            if (!var71) {
               var72 = class_3417.field_14917;
               break label158;
            }
         }

         var72 = class_3417.field_15188;
      }

      var69.fn1(var72, var1.doubleVal1, var1.doubleVal2, var1.doubleVal3, 1.0F);
      var66 = ((this.field18.fn705()) ? 1 : 0);
      if (var2 != null) {
         if (var66 != 0) {
            this.fn1(class_3417.field_14800, var1.doubleVal1, var1.doubleVal2, var1.doubleVal3, 1.0F);
         }

         var66 = this.list3.size();
      }

      while (var66 > Math.max(600, Performance.fn118() * 2)) {
         this.list3.remove(0);
         if (var2 == null) {
            break;
         }

         var66 = this.list3.size();
      }
   }

   private static double[] fn6(int var0, int var1) {
      double var2 = 1.0 - 2.0 * (var0 + 0.5) / var1;
      double var4 = Math.sqrt(1.0 - var2 * var2);
      double var6 = var0 * 2.399963;
      return new double[]{Math.cos(var6) * var4, var2, Math.sin(var6) * var4};
   }

   private CoreHelper94 fn1(CoreHelper87 var1, double var2, double var4, double var6, int var8, float var9, boolean var10) {
      CoreHelper94 var12;
      int var10001;
      label22: {
         label24: {
            var12 = new CoreHelper94();
            var12.doubleVal1 = var12.doubleVal7 = var1.doubleVal1;
            var12.doubleVal2 = var12.doubleVal8 = var1.doubleVal2;
            Module[] var10000 = Category.fn120();
            var12.doubleVal3 = var12.doubleVal9 = var1.doubleVal3;
            var12.doubleVal4 = var2;
            var12.doubleVal5 = var4;
            var12.doubleVal6 = var6;
            var12.floatVal2 = this.field17.fn718() * var9 * (0.8F + this.field24.nextFloat() * 0.4F);
            var12.floatVal3 = 0.75F * this.field14.fn718();
            var12.floatVal4 = 1.4F;
            var12.floatVal5 = 1.0F;
            var12.intVal1 = var8;
            var12.flag1 = var10;
            Module[] var11 = var10000;
            var10001 = ((this.field18.fn705()) ? 1 : 0);
            if (var11 != null) {
               if (var10001 == 0) {
                  break label24;
               }

               float var13;
               var10001 = (var13 = this.field24.nextFloat() - 0.5F) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1);
            }

            if (var11 == null) {
               break label22;
            }

            if (var10001 < 0) {
               var10001 = 1;
               break label22;
            }
         }

         var10001 = 0;
      }

      var12.flag2 = (var10001 != 0);
      this.list3.add(var12);
      return var12;
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      sakura.net.NetEnum2 var39 = null;
      float var37 = 0.0F;
      Module[] var3 = Category.fn120();
      if (mcObj1.field_1724 != null) {
         float var4 = Math.min(0.05F, UtilHelper1.fn18());
         double var5 = UtilHelper1.fn19();
         Iterator var7 = this.list2.iterator();

         while (var7.hasNext()) {
            CoreHelper87 var8 = (CoreHelper87)var7.next();
            var8.floatVal1 += var4;
            var8.doubleVal5 -= 9.0F * var4;
            var8.doubleVal1 = var8.doubleVal1 + var8.doubleVal4 * var4;
            var8.doubleVal2 = var8.doubleVal2 + var8.doubleVal5 * var4;
            var8.doubleVal3 = var8.doubleVal3 + var8.doubleVal6 * var4;
            if (var3 == null) {
               return;
            }

            label175: {
               float var41;
               int var10000 = (var41 = var8.floatVal1 - var8.floatVal2) == 0.0F ? 0 : (var41 < 0.0F ? -1 : 1);
               if (var3 != null) {
                  if (var10000 >= 0) {
                     this.fn1(var8);
                     var7.remove();
                     if (var3 != null) {
                        break label175;
                     }
                  }

                  WorldFxRenderer.fn2(
                     NetEnum2.field1,
                     var8.doubleVal1,
                     var8.doubleVal2,
                     var8.doubleVal3,
                     1.4F * this.field14.fn718(),
                     0.0F,
                     UtilHelper3_2.fn2(-14224, 0.7F),
                     true
                  );
                  WorldFxRenderer.fn2(NetEnum2.field2, var8.doubleVal1, var8.doubleVal2, var8.doubleVal3, 0.4F * this.field14.fn718(), 0.0F, -1, true);
                  var10000 = ((this.field19.fn705()) ? 1 : 0);
               }

               if (var3 != null) {
                  if (var10000 == 0) {
                     break label175;
                  }

                  var10000 = 2;
               }

               double[] var31 = new double[var10000];
               var31[0] = var8.doubleVal1 - var8.doubleVal4 * 0.12;
               var31[1] = var8.doubleVal1;
               double[] var9 = var31;
               double[] var10 = new double[]{var8.doubleVal2 - var8.doubleVal5 * 0.12, var8.doubleVal2};
               double[] var11 = new double[]{var8.doubleVal3 - var8.doubleVal6 * 0.12, var8.doubleVal3};
               WorldFxRenderer.fn1(var9, var10, var11, 2, new float[]{0.05F, 0.25F * this.field14.fn718()}, new int[]{16762992, -1325414288}, NetEnum2.field1);
            }

            if (var3 == null) {
               break;
            }
         }

         Iterator var23 = this.list4.iterator();

         while (var23.hasNext()) {
            double[] var24 = (double[])var23.next();
            float var26 = (float)((var5 - var24[3]) / 0.5);
            if (var3 == null) {
               return;
            }

            label143: {
               label142: {
                  if (var3 != null) {
                     if (!(var26 >= 1.0F)) {
                        break label142;
                     }

                     var23.remove();
                  }

                  if (var3 != null) {
                     break label143;
                  }
               }

               WorldFxRenderer.fn2(
                  NetEnum2.field1,
                  var24[0],
                  var24[1],
                  var24[2],
                  30.0F * this.field14.fn718(),
                  0.0F,
                  UtilHelper3_2.fn2((int)var24[4], (1.0F - var26) * 0.5F),
                  true
               );
            }

            if (var3 == null) {
               break;
            }
         }

         ArrayList var25 = new ArrayList();
         Iterator var27 = this.list3.iterator();
         float var28 = 3.1499999F * this.field16.fn718();

         while (var27.hasNext()) {
            label187: {
               CoreHelper94 var12 = (CoreHelper94)var27.next();
               var12.floatVal1 += var4;
               float var32 = var12.floatVal1;
               float var10001 = var12.floatVal2;
               if (var3 != null) {
                  float var42;
                  int var33 = (var42 = var12.floatVal1 - var12.floatVal2) == 0.0F ? 0 : (var42 < 0.0F ? -1 : 1);
                  if (var3 == null) {
                     return;
                  }

                  if (var33 >= 0) {
                     label117: {
                        label181: {
                           byte var34 = (byte)((var12.flag1) ? 1 : 0);
                           if (var3 != null) {
                              if (!var12.flag1) {
                                 break label181;
                              }

                              var34 = 0;
                           }

                           int var13 = var34;

                           while (var13 < 4) {
                              double var14 = var13 * Math.PI / 2.0 + this.field24.nextDouble() * 0.4;
                              CoreHelper94 var16 = new CoreHelper94();
                              var16.doubleVal1 = var16.doubleVal7 = var12.doubleVal1;
                              var16.doubleVal2 = var16.doubleVal8 = var12.doubleVal2;
                              var16.doubleVal3 = var16.doubleVal9 = var12.doubleVal3;
                              var16.doubleVal4 = Math.cos(var14) * 4.0 * this.field14.fn718();
                              var16.doubleVal5 = (this.field24.nextDouble() - 0.3) * 3.0;
                              var16.doubleVal6 = Math.sin(var14) * 4.0 * this.field14.fn718();
                              var16.floatVal2 = this.field17.fn718() * 0.6F;
                              var16.floatVal3 = var12.floatVal3 * 0.8F;
                              var16.floatVal4 = 1.4F;
                              var16.floatVal5 = 1.0F;
                              var16.intVal1 = UtilHelper3_2.fn1(var12.intVal1, -1, 0.3F);
                              var25.add(var16);
                              var13++;
                              if (var3 == null) {
                                 break label117;
                              }

                              if (var3 == null) {
                                 break;
                              }
                           }
                        }

                        var27.remove();
                     }

                     if (var3 != null) {
                        break label187;
                     }
                  }

                  var12.doubleVal7 = var12.doubleVal1;
                  var12.doubleVal8 = var12.doubleVal2;
                  var12.doubleVal9 = var12.doubleVal3;
                  var32 = -var12.floatVal4;
                  var10001 = var4;
               }

               float var15;
               label97: {
                  double var29 = Math.exp(var32 * var10001);
                  var12.doubleVal4 *= var29;
                  var12.doubleVal5 = var12.doubleVal5 * var29 - var28 * var12.floatVal5 * var4;
                  var12.doubleVal6 *= var29;
                  var12.doubleVal1 = var12.doubleVal1 + var12.doubleVal4 * var4;
                  var12.doubleVal2 = var12.doubleVal2 + var12.doubleVal5 * var4;
                  var12.doubleVal3 = var12.doubleVal3 + var12.doubleVal6 * var4;
                  var15 = var12.floatVal1 / var12.floatVal2;
                  var32 = var15;
                  var10001 = 0.7F;
                  if (var3 != null) {
                     if (var15 < 0.7F) {
                        var32 = 1.0F;
                        break label97;
                     }

                     var32 = 1.0F;
                     var10001 = (var15 - 0.7F) / 0.3F;
                  }

                  var32 -= var10001;
               }

               float var30;
               var30 = var32;
               var37 = ((var12.flag2) ? 1.0F : 0.0F);
               label90:
               if (var3 != null) {
                  if (var12.flag2) {
                     float var43;
                     var37 = (var43 = var15 - 0.5F) == 0.0F ? 0 : (var43 < 0.0F ? -1 : 1);
                     if (var3 == null) {
                        break label90;
                     }

                     if (var37 > 0) {
                        float var44;
                        var37 = (var44 = this.field24.nextFloat() - 0.5F) == 0.0F ? 0 : (var44 < 0.0F ? -1 : 1);
                        if (var3 == null) {
                           break label90;
                        }

                        if (var37 < 0) {
                           var30 *= 0.15F;
                        }
                     }
                  }

                  var37 = UtilHelper3_2.fn2(var12.intVal1, var30);
               }

               int var17;
               label80: {
                  label79: {
                     var17 = (int)(var37);
                     WorldFxRenderer.fn2(
                        NetEnum2.field1,
                        var12.doubleVal1,
                        var12.doubleVal2,
                        var12.doubleVal3,
                        var12.floatVal3 * 3.0F,
                        0.0F,
                        UtilHelper3_2.fn2(var17, 0.55F),
                        true
                     );
                     int var38 = ((var12.flag2) ? 1 : 0);
                     if (var3 != null) {
                        if (!var12.flag2) {
                           break label79;
                        }

                        float var45;
                        var38 = (var45 = var15 - 0.5F) == 0.0F ? 0 : (var45 < 0.0F ? -1 : 1);
                     }

                     if (var38 > 0) {
                        var39 = NetEnum2.field12;
                        break label80;
                     }
                  }

                  var39 = NetEnum2.field2;
               }

               WorldFxRenderer.fn2(
                  var39,
                  var12.doubleVal1,
                  var12.doubleVal2,
                  var12.doubleVal3,
                  var12.floatVal3 * 0.6F,
                  var12.floatVal1 * 3.0F,
                  UtilHelper3_2.fn2(UtilHelper3_2.fn1(var12.intVal1, -1, 0.5F), var30),
                  true
               );
               if (this.field19.fn705()) {
                  double var18 = 0.07;
                  double[] var20 = new double[]{var12.doubleVal1 - var12.doubleVal4 * var18, var12.doubleVal1};
                  double[] var21 = new double[]{var12.doubleVal2 - var12.doubleVal5 * var18, var12.doubleVal2};
                  double[] var22 = new double[]{var12.doubleVal3 - var12.doubleVal6 * var18, var12.doubleVal3};
                  WorldFxRenderer.fn1(
                     var20,
                     var21,
                     var22,
                     2,
                     new float[]{var12.floatVal3 * 0.1F, var12.floatVal3 * 0.5F},
                     new int[]{UtilHelper3_2.fn3(var12.intVal1, 0), UtilHelper3_2.fn2(var17, 0.7F)},
                     NetEnum2.field1
                  );
               }
            }

            if (var3 == null) {
               break;
            }
         }

         this.list3.addAll(var25);
      }
   }
}
