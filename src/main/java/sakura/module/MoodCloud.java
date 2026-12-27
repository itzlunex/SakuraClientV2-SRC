package sakura.module;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_638;
import net.minecraft.class_746;
import sakura.core.Category;
import sakura.core.CoreHelper100;
import sakura.core.CoreHelper2;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.EventHelper4;
import sakura.event.NumberSetting;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper2;
import sakura.util.UtilHelper3;
import sakura.util.UtilHelper3_2;

public class MoodCloud extends ModuleHelper32 {
   private final EventHelper3 field1 = this.fn1(
      new EventHelper3("Weather", "Auto", "Auto", "Rain", "Snow", "Storm", "Hearts", "Stars", "Confetti", "Sunny", "Rainbow")
   );
   private final EventHelper4 field2 = this.fn1(new EventHelper4("Cloud"));
   private final NumberSetting field3 = this.field2.fn8(new NumberSetting("Size", 1.0, 0.4, 3.0, 0.05, "x"));
   private final NumberSetting field4 = this.field2.fn8(new NumberSetting("Height", 1.1, 0.4, 4.0, 0.05, " b"));
   private final NumberSetting field5 = this.field2.fn8(new NumberSetting("Puffiness", 9.0, 4.0, 20.0, 1.0));
   private final NumberSetting field6 = this.field2.fn8(new NumberSetting("Follow Speed", 1.0, 0.2, 4.0, 0.1, "x"));
   private final ColorSetting field7 = this.field2.fn8(new ColorSetting("Cloud Color", -854785, false));
   private final EventHelper2 field8 = this.field2.fn8(new EventHelper2("Dark In Storm", true));
   private final EventHelper2 field9 = this.field2.fn8(new EventHelper2("Show In First Person", false));
   private final EventHelper4 field10 = this.fn1(new EventHelper4("Drops"));
   private final NumberSetting field11 = this.field10.fn8(new NumberSetting("Rate", 1.0, 0.1, 4.0, 0.1, "x"));
   private final NumberSetting field12 = this.field10.fn8(new NumberSetting("Drop Size", 1.0, 0.3, 3.0, 0.05, "x"));
   private final ColorSetting field13 = this.field10.fn8(new ColorSetting("Rain Color", -7354113, false));
   private final EventHelper2 field14 = this.field10.fn8(new EventHelper2("Splashes", true));
   private final EventHelper2 field15 = this.field10.fn8(new EventHelper2("Thunder Sound", false));
   private final EventHelper2 field16 = this.fn1(new EventHelper2("Other Players", false));
   private final Map<Integer, CoreHelper2> map1 = new HashMap<>();
   private final List<CoreHelper100> list1 = new ArrayList<>();
   private final List<double[]> list2 = new ArrayList<>();
   private final Random field17 = new Random();
   private static long[] arr1;
   private static Integer[] arr2;

   public MoodCloud() {
      super("Mood Cloud", "A personal cloud with rain, snow, storms, hearts, rainbows or automatic moods", Category.field1, SubCategory.field29);
      this.field15.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field1.fn98("Storm");
         if (var1 != null) {
            if (!var10000) {
               var10000 = this.field1.fn98("Auto");
               if (var1 == null) {
                  return var10000;
               }

               if (!var10000) {
                  return false;
               }
            }

            var10000 = true;
         }

         return var10000;
      });
   }

   @Override
   public String fn84() {
      Module[] var1 = Category.fn120();
      Object var10000 = this.field1;
      if (var1 != null) {
         if (this.field1.fn98("Auto")) {
            if (var1 == null) {
               return "";
            }

            if (mcObj1.field_1724 != null) {
               return "Auto: " + this.fn4(mcObj1.field_1724);
            }
         }

         var10000 = this.field1.fn724();
      }

      return (String)var10000;
   }

   @Override
   public void fn76() {
      this.map1.clear();
      this.list1.clear();
      this.list2.clear();
   }

   private String fn4(class_1657 var1) {
      float var5 = 0.0F;
      Module[] var2 = Category.fn120();
      Object var10000 = this.field1;
      if (var2 != null) {
         if (this.field1.fn98("Auto")) {
            float var3 = var1.method_6032() / Math.max(1.0F, var1.method_6063());
            if (var3 < 0.3F) {
               return "Storm";
            }

            label57: {
               label65: {
                  var10000 = var1;
                  class_746 var10001 = mcObj1.field_1724;
                  if (var2 != null) {
                     if (var1 == mcObj1.field_1724 && UtilHelper2.fn1(false, 4000L, false) != null) {
                        return "Rain";
                     }

                     var10000 = var1;
                     if (var2 == null) {
                        break label65;
                     }

                     var10001 = mcObj1.field_1724;
                  }

                  if (var10000 == var10001) {
                     var5 = UtilHelper2.fn26();
                     if (var2 == null) {
                        break label57;
                     }

                     if (var5 >= 3) {
                        return "Stars";
                     }
                  }

                  var10000 = var1;
               }

               long var6;
               var5 = (var6 = ((class_1657)var10000).method_73183().method_8532() % 24000L - 13000L) == 0L ? 0 : (var6 < 0L ? -1 : 1);
            }

            if (var2 != null) {
               if (var5 > 0) {
                  long var7;
                  int var9 = (var7 = var1.method_73183().method_8532() % 24000L - 23000L) == 0L ? 0 : (var7 < 0L ? -1 : 1);
                  if (var2 == null) {
                     return var9 >= 0 ? "Sunny" : "Hearts";
                  }

                  if (var9 < 0) {
                     return "Snow";
                  }
               }

               float var8;
               var5 = (var8 = var3 - 0.99F) == 0.0F ? 0 : (var8 < 0.0F ? -1 : 1);
            }

            return var5 >= 0 ? "Sunny" : "Hearts";
         }

         var10000 = this.field1.fn724();
      }

      return (String)var10000;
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
         label75: {
            var4 = UtilHelper1.fn19();
            var6 = Math.min(0.05F, UtilHelper1.fn18());
            MoodCloud var10 = this;
            if (var3 != null) {
               if (!this.field9.fn705() && mcObj1.field_1690.method_31044().method_31034()) {
                  this.fn2(mcObj1.field_1724, var2, var6, var4);
                  if (var3 != null) {
                     break label75;
                  }
               }

               var10 = this;
            }

            var10.fn1(mcObj1.field_1724, var2, var6, var4, 0.0F);
         }

         boolean var11 = this.field16.fn705();
         label66:
         if (var3 != null) {
            if (var11) {
               int var7 = 0;

               for (class_1657 var9 : mcObj1.field_1687.method_18456()) {
                  if (var3 == null) {
                     break label66;
                  }

                  label87: {
                     class_1657 var12 = var9;
                     if (var3 != null) {
                        if (var9 == mcObj1.field_1724) {
                           break label87;
                        }

                        var12 = var9;
                     }

                     int var13 = ((var12.method_5767()) ? 1 : 0);
                     if (var3 != null) {
                        if (var13 != 0) {
                           break label87;
                        }

                        double var14;
                        var13 = (var14 = var9.method_5858(mcObj1.field_1724) - 1600.0) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
                     }

                     if (var3 != null) {
                        if (var13 > 0) {
                           break label87;
                        }

                        this.fn1(var9, var2, var6, var4, (var7 + 1) * 0.3F);
                        var13 = ++var7;
                     }

                     if (var13 >= 8 && var3 != null) {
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
               int var10000x = (var4x = var4 - var2x.doubleVal1 - 3.0) == 0.0 ? 0 : (var4x < 0.0 ? -1 : 1);
               if (var3x != null) {
                  var10000x = var10000x > 0 ? 1 : 0;
               }

               return var10000x != 0;
            });
         }

         this.fn1(var6, var4);
      }
   }

   private CoreHelper2 fn1(class_1657 var1, float var2, float var3, double var4) {
      CoreHelper2 var7;
      class_243 var8;
      CoreHelper2 var9;
      Module[] var10000 = Category.fn120();
      var7 = this.map1.computeIfAbsent(var1.method_5628(), var0 -> new CoreHelper2());
      var7.doubleVal1 = var4;
      Module[] var6 = var10000;
      var8 = var1.method_30950(var2).method_1031(0.0, var1.method_17682() + this.field4.fn718(), 0.0);
      var9 = var7;
      label20:
      if (var6 != null) {
         if (var7.mcObj1 != null) {
            var9 = var7;
            if (var6 == null) {
               break label20;
            }

            if (!(var7.mcObj1.method_1025(var8) > 100.0)) {
               var7.mcObj1 = var7.mcObj1.method_1019(var8.method_1020(var7.mcObj1).method_1021(1.0 - Math.exp(-5.0F * this.field6.fn718() * var3)));
               if (var6 != null) {
                  return var7;
               }
            }
         }

         var9 = var7;
      }

      var9.mcObj1 = var8;
      return var7;
   }

   private void fn2(class_1657 var1, float var2, float var3, double var4) {
      CoreHelper2 var6 = this.fn1(var1, var2, var3, var4);
      this.fn1(var1, var6, this.fn4(var1), var3, var4);
   }

   private void fn1(class_1657 var1, float var2, float var3, double var4, float var6) {
      Module[] var7;
      CoreHelper2 var8;
      String var9;
      label62: {
         Module[] var10000 = Category.fn120();
         var8 = this.fn1(var1, var2, var3, var4);
         var9 = this.fn4(var1);
         var7 = var10000;
         float var10 = this.field3.fn718();
         double var11 = var4 + var6 * 10.0F;
         boolean var15 = var9.equals("Sunny");
         if (var7 != null) {
            if (var15) {
               this.fn1(var8.mcObj1, var10, (float)var11);
               if (var7 != null) {
                  break label62;
               }
            }

            var15 = var9.equals("Rainbow");
         }

         if (var7 != null) {
            if (var15) {
               this.fn1(var8.mcObj1, var10, var1, var2);
               this.fn1(var8.mcObj1.method_1031(-0.9 * var10, -0.15, 0.0), var10 * 0.55F, var11, false, 0.0F);
               this.fn1(var8.mcObj1.method_1031(0.9 * var10, -0.15, 0.0), var10 * 0.55F, var11 + 3.0, false, 0.0F);
               if (var7 != null) {
                  break label62;
               }
            }

            var15 = var9.equals("Storm");
         }

         float var14;
         boolean var10004;
         label45: {
            label63: {
               boolean var13 = var15;
               var14 = var13 ? (float)Math.max(0.0, 1.0 - (var4 - var8.doubleVal2) / 0.25) : 0.0F;
               var10004 = var13;
               if (var7 != null) {
                  if (!var13) {
                     break label63;
                  }

                  var10004 = this.field8.fn705();
               }

               if (var7 == null) {
                  break label45;
               }

               if (var10004) {
                  var10004 = true;
                  break label45;
               }
            }

            var10004 = false;
         }

         this.fn1(var8.mcObj1, var10, var11, var10004, var14);
      }

      MoodCloud var16 = this;
      class_1657 var10001 = var1;
      CoreHelper2 var10002 = var8;
      if (var7 != null) {
         this.fn1(var1, var8, var9, var3, var4);
         if (!var9.equals("Storm")) {
            return;
         }

         var16 = this;
         var10001 = var1;
         var10002 = var8;
      }

      var16.fn1(var10001, var10002, var4);
   }

   private void fn1(class_243 var1, float var2, double var3, boolean var5, float var6) {
      Module[] var10000 = Category.fn120();
      int var8 = this.field5.fn719();
      Module[] var7 = var10000;
      int var9 = this.field7.fn722();
      int var20 = ((var5) ? 1 : 0);
      if (var7 != null) {
         if (var5) {
            var9 = UtilHelper3_2.fn1(var9, -12959918, 0.75F);
         }

         float var21;
         var20 = (var21 = var6 - 0.0F) == 0.0F ? 0 : (var21 < 0.0F ? -1 : 1);
      }

      label36: {
         if (var7 != null) {
            if (var20 <= 0) {
               break label36;
            }

            var20 = UtilHelper3_2.fn1(var9, -1, var6);
         }

         var9 = var20;
      }

      Random var10 = new Random(1234L);
      int var11 = 0;

      while (true) {
         if (var11 < var8) {
            double var12 = (var10.nextDouble() - 0.5) * 1.5 * var2;
            double var14 = (var10.nextDouble() - 0.5) * 0.8 * var2;
            double var16 = (var10.nextDouble() - 0.3) * 0.35 * var2 + Math.sin(var3 * 0.8 + var11) * 0.04;
            float var18 = (float)((0.7 + var10.nextDouble() * 0.6) * var2 * (1.0 + 0.05 * Math.sin(var3 * 1.3 + var11 * 2)));
            int var19 = UtilHelper3_2.fn6(var9, (float)(0.82 + 0.18 * (var16 / (0.35 * var2) + 0.3)));
            WorldFxRenderer.fn2(
               NetEnum2.field1,
               var1.field_1352 + var12,
               var1.field_1351 + var16,
               var1.field_1350 + var14,
               var18 * 1.7F,
               0.0F,
               UtilHelper3_2.fn2(var19, 0.9F),
               false
            );
            var11++;
            if (var7 == null) {
               break;
            }

            if (var7 != null) {
               continue;
            }
         }

         if (var6 > 0.0F) {
            WorldFxRenderer.fn2(
               NetEnum2.field1, var1.field_1352, var1.field_1351, var1.field_1350, 4.0F * var2, 0.0F, UtilHelper3_2.fn2(-1511169, var6 * 0.6F), true
            );
         }
         break;
      }
   }

   private void fn1(class_243 var1, float var2, float var3) {
      Module[] var4 = Category.fn120();
      int var10000 = ((UtilHelper3.fn28()) ? 1 : 0);
      if (var4 != null) {
         var10000 = var10000 != 0 ? UtilHelper3.fn4(0.0F) : -10166;
      }

      int var5 = var10000;
      WorldFxRenderer.fn2(NetEnum2.field1, var1.field_1352, var1.field_1351, var1.field_1350, 2.6F * var2, 0.0F, UtilHelper3_2.fn2(var5, 0.55F), true);
      WorldFxRenderer.fn2(NetEnum2.field2, var1.field_1352, var1.field_1351, var1.field_1350, 0.8F * var2, 0.0F, UtilHelper3_2.fn1(var5, -1, 0.4F), true);
      int var6 = 0;

      while (var6 < 12) {
         double var7 = var3 * 0.6 + var6 * Math.PI / 6.0;
         double var9 = 0.5 * var2;
         double var11 = (var6 % 2 == 0 ? 0.95 : 0.75) * var2;
         WorldFxRenderer.fn2(
            var1.field_1352 + Math.cos(var7) * var9,
            var1.field_1351 + Math.sin(var7) * var9,
            var1.field_1350,
            var1.field_1352 + Math.cos(var7) * var11,
            var1.field_1351 + Math.sin(var7) * var11,
            var1.field_1350,
            0.06F * var2,
            UtilHelper3_2.fn2(var5, 0.85F)
         );
         var6++;
         if (var4 == null) {
            break;
         }
      }
   }

   private void fn1(class_243 var1, float var2, class_1657 var3, float var4) {
      class_243 var6 = WorldFxRenderer.fn657();
      Module[] var10002 = Category.fn120();
      double var7 = var1.field_1352 - var6.field_1352;
      double var9 = var1.field_1350 - var6.field_1350;
      Module[] var5 = var10002;
      double var11 = Math.max(1.0E-6, Math.hypot(var7, var9));
      double var13 = -var9 / var11;
      double var15 = var7 / var11;
      int[] var10000 = new int[fn4(26714, 4992898856660534347L)];
      var10000[0] = -46518;
      var10000[1] = -26052;
      var10000[2] = -7350;
      var10000[3] = -10682518;
      var10000[4] = -11880193;
      var10000[5] = -9806593;
      var10000[6] = -3908353;
      int[] var17 = var10000;
      byte var18 = 24;
      int var19 = 0;

      while (var19 < var17.length) {
         double var20 = (1.0 - var19 * 0.07) * var2;
         double[] var22 = new double[var18 + 1];
         double[] var23 = new double[var18 + 1];
         double[] var24 = new double[var18 + 1];
         float[] var25 = new float[var18 + 1];
         var10000 = new int[var18 + 1];

         label35:
         while (true) {
            int[] var26 = var10000;
            int var27 = 0;

            while (var27 <= var18) {
               double var28 = Math.PI * var27 / var18;
               var22[var27] = var1.field_1352 + var13 * Math.cos(var28) * var20;
               var23[var27] = var1.field_1351 - 0.2 + Math.sin(var28) * var20;
               var24[var27] = var1.field_1350 + var15 * Math.cos(var28) * var20;
               var25[var27] = 0.09F * var2;
               var10000 = var26;
               if (var5 == null) {
                  continue label35;
               }

               int var31 = ((UtilHelper3.fn28()) ? 1 : 0);
               if (var5 != null) {
                  var31 = var31 != 0 ? UtilHelper3.fn4(var19 / 7.0F) : var17[var19];
               }

               var26[var27] = UtilHelper3_2.fn2(var31, 0.85F);
               var27++;
               if (var5 == null) {
                  break;
               }
            }

            WorldFxRenderer.fn1(var22, var23, var24, var18 + 1, var25, var26, NetEnum2.field2);
            var19++;
            if (var5 == null) {
               return;
            }
            break;
         }
      }
   }

   private void fn1(class_1657 var1, CoreHelper2 var2, double var3) {
      Module[] var5 = Category.fn120();
      double var10000 = var3 - var2.doubleVal2;
      double var10001 = 1.2;
      if (var5 != null) {
         label31:
         if (var10000 > 1.2) {
            float var17;
            int var15 = (var17 = this.field17.nextFloat() - 0.012F) == 0.0F ? 0 : (var17 < 0.0F ? -1 : 1);
            if (var5 != null) {
               if (var15 >= 0) {
                  break label31;
               }

               var2.doubleVal2 = var3;
               var2.longVal1 = this.field17.nextLong();
               var15 = ((this.field15.fn705()) ? 1 : 0);
            }

            label25:
            if (var15 != 0) {
               class_638 var16 = mcObj1.field_1687;
               if (var5 != null) {
                  if (mcObj1.field_1687 == null) {
                     break label25;
                  }

                  var16 = mcObj1.field_1687;
               }

               var16.method_8486(
                  var2.mcObj1.field_1352, var2.mcObj1.field_1351, var2.mcObj1.field_1350, class_3417.field_14865, class_3419.field_15252, 0.25F, 1.6F, false
               );
            }
         }

         var10000 = var3;
         var10001 = var2.doubleVal2;
      }

      double var6 = var10000 - var10001;
      if (var6 < 0.18) {
         Random var8 = new Random(var2.longVal1 + (long)(var3 * 25.0));
         double var9 = var2.mcObj1.field_1352 + (var8.nextDouble() - 0.5) * this.field3.fn718();
         double var11 = var2.mcObj1.field_1350 + (var8.nextDouble() - 0.5) * this.field3.fn718();
         double var13 = var1.method_23318();
         BodyAura.fn1(
            var2.mcObj1.field_1352, var2.mcObj1.field_1351 - 0.2, var2.mcObj1.field_1350, var9, var13, var11, -4204289, 0.8F * this.field3.fn718(), true
         );
         WorldFxRenderer.fn3(NetEnum2.field1, var9, var13 + 0.03, var11, 1.5F, 0.0F, UtilHelper3_2.fn2(-4204289, 0.6F), true);
      }
   }

   private void fn1(class_1657 var1, CoreHelper2 var2, String var3, float var4, double var5) {
      MoodCloud var16 = null;
      Module[] var7;
      int var10000;
      var7 = Category.fn120();
      var10000 = ((var3.equals("Sunny")) ? 1 : 0);
      label120:
      if (var7 != null) {
         if (var10000 == 0) {
            var10000 = ((var3.equals("Rainbow")) ? 1 : 0);
            if (var7 == null) {
               break label120;
            }

            if (var10000 == 0) {
               byte var11 = -1;
               var10000 = var3.hashCode();
               label97:
               if (var7 != null) {
                  switch (var10000) {
                     case 2539444:
                        var10000 = ((var3.equals("Rain")) ? 1 : 0);
                        if (var7 == null) {
                           break label97;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var11 = 0;
                        if (var7 != null) {
                           break;
                        }
                     case 80218313:
                        var10000 = ((var3.equals("Storm")) ? 1 : 0);
                        if (var7 == null) {
                           break label97;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var11 = 1;
                        if (var7 != null) {
                           break;
                        }
                     case 2581923:
                        var10000 = ((var3.equals("Snow")) ? 1 : 0);
                        if (var7 == null) {
                           break label97;
                        }

                        if (var10000 == 0) {
                           break;
                        }

                        var11 = 2;
                        if (var7 != null) {
                           break;
                        }
                     case -515601240:
                        var10000 = ((var3.equals("Confetti")) ? 1 : 0);
                        if (var7 == null) {
                           break label97;
                        }

                        if (var10000 != 0) {
                           var11 = 3;
                        }
                  }

                  var10000 = var11;
               }

               if (var7 != null) {
                  switch (var10000) {
                     case 0:
                     case 1:
                        var10000 = 45;
                        break;
                     case 2:
                        var10000 = 14;
                        break;
                     case 3:
                        var10000 = 20;
                        break;
                     default:
                        var10000 = 6;
                  }
               }

               double var8 = var10000 * this.field11.fn718() * this.field3.fn718();
               double var10 = var8 * var4;
               var10000 = (int)var10;
               double var17;
               int var10001 = (var17 = this.field17.nextDouble() - (var10 - (int)var10)) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
               if (var7 != null) {
                  var10001 = var10001 < 0 ? 1 : 0;
               }

               int var12 = var10000 + var10001;
               int var13 = 0;

               label88: {
                  while (var13 < var12) {
                     this.fn1(var1, var2, var3);
                     var13++;
                     if (var7 == null) {
                        break label88;
                     }

                     if (var7 == null) {
                        break;
                     }
                  }

                  while (this.list1.size() > Math.min(700, Performance.fn118() + 200)) {
                     this.list1.remove(0);
                     if (var7 == null) {
                        return;
                     }

                     if (var7 == null) {
                        break;
                     }
                  }
               }

               if (var7 != null) {
                  return;
               }
            }
         }

         var10000 = ((var3.equals("Sunny")) ? 1 : 0);
      }

      label131: {
         if (var7 != null) {
            if (var10000 == 0) {
               return;
            }

            var16 = this;
            if (var7 == null) {
               break label131;
            }

            float var18;
            var10000 = (var18 = this.field17.nextFloat() - var4 * 3.0F * this.field11.fn718()) == 0.0F ? 0 : (var18 < 0.0F ? -1 : 1);
         }

         if (var10000 >= 0) {
            return;
         }

         var16 = this;
      }

      var16.fn1(var1, var2, "Sparkle");
   }

   private void fn1(class_1657 var1, CoreHelper2 var2, String var3) {
      Module[] var4;
      CoreHelper100 var5;
      float var7;
      int var10;
      var5 = new CoreHelper100();
      var5.str1 = var3;
      Module[] var10000 = Category.fn120();
      float var6 = this.field3.fn718();
      var4 = var10000;
      var5.doubleVal1 = var2.mcObj1.field_1352 + (this.field17.nextDouble() - 0.5) * 1.3 * var6;
      var5.doubleVal2 = var2.mcObj1.field_1351 - 0.2;
      var5.doubleVal3 = var2.mcObj1.field_1350 + (this.field17.nextDouble() - 0.5) * 0.7 * var6;
      var5.doubleVal1 = var1.method_23318();
      var7 = this.field12.fn718();
      byte var9 = -1;
      var10 = var3.hashCode();
      label82:
      if (var4 != null) {
         switch (var10) {
            case 2581923:
               var10 = ((var3.equals("Snow")) ? 1 : 0);
               if (var4 == null) {
                  break label82;
               }

               if (var10 == 0) {
                  break;
               }

               var9 = 0;
               if (var4 != null) {
                  break;
               }
            case -2137389811:
               var10 = ((var3.equals("Hearts")) ? 1 : 0);
               if (var4 == null) {
                  break label82;
               }

               if (var10 == 0) {
                  break;
               }

               var9 = 1;
               if (var4 != null) {
                  break;
               }
            case 80204865:
               var10 = ((var3.equals("Stars")) ? 1 : 0);
               if (var4 == null) {
                  break label82;
               }

               if (var10 == 0) {
                  break;
               }

               var9 = 2;
               if (var4 != null) {
                  break;
               }
            case -515601240:
               var10 = ((var3.equals("Confetti")) ? 1 : 0);
               if (var4 == null) {
                  break label82;
               }

               if (var10 == 0) {
                  break;
               }

               var9 = 3;
               if (var4 != null) {
                  break;
               }
            case -347056906:
               var10 = ((var3.equals("Sparkle")) ? 1 : 0);
               if (var4 == null) {
                  break label82;
               }

               if (var10 != 0) {
                  var9 = 4;
               }
         }

         var10 = var9;
      }

      switch (var10) {
         case 0:
            var5.field1 = NetEnum2.field7;
            var5.doubleVal5 = -0.8;
            var5.floatVal3 = 0.1F * var7;
            var5.intVal1 = -1;
            var5.floatVal5 = (this.field17.nextFloat() - 0.5F) * 3.0F;
            if (var4 != null) {
               break;
            }
         case 1:
            var5.field1 = NetEnum2.field4;
            var5.doubleVal5 = -0.5;
            var5.floatVal3 = 0.14F * var7;
            int var10001 = ((UtilHelper3.fn28()) ? 1 : 0);
            if (var4 != null) {
               var10001 = var10001 != 0 ? UtilHelper3.fn4(this.field17.nextFloat()) : -36946;
            }

            var5.intVal1 = var10001;
            if (var4 != null) {
               break;
            }
         case 2:
            var5.field1 = NetEnum2.field3;
            var5.doubleVal5 = -0.7;
            var5.floatVal3 = 0.13F * var7;
            int var11 = ((UtilHelper3.fn28()) ? 1 : 0);
            if (var4 != null) {
               var11 = var11 != 0 ? UtilHelper3.fn4(this.field17.nextFloat()) : -8090;
            }

            var5.intVal1 = var11;
            var5.floatVal5 = (this.field17.nextFloat() - 0.5F) * 5.0F;
            if (var4 != null) {
               break;
            }
         case 3:
            var5.field1 = NetEnum2.field8;
            var5.doubleVal5 = -0.9;
            var5.doubleVal4 = (this.field17.nextDouble() - 0.5) * 0.8;
            var5.doubleVal6 = (this.field17.nextDouble() - 0.5) * 0.8;
            var5.floatVal3 = 0.1F * var7;
            var5.intVal1 = UtilHelper3_2.fn1(this.field17.nextFloat(), 0.7F, 1.0F, 255);
            var5.floatVal5 = (this.field17.nextFloat() - 0.5F) * 14.0F;
            if (var4 != null) {
               break;
            }
         case 4:
            var5.field1 = NetEnum2.field12;
            var5.doubleVal5 = -0.4;
            var5.floatVal3 = 0.09F * var7;
            var5.intVal1 = -5720;
            if (var4 != null) {
               break;
            }
         default:
            var5.field1 = NetEnum2.field2;
            var5.doubleVal5 = -7.0;
            var5.floatVal3 = 0.07F * var7;
            var5.intVal1 = this.field13.fn722();
      }

      var5.floatVal2 = 6.0F;
      var5.floatVal6 = this.field17.nextFloat();
      this.list1.add(var5);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Irreducible bytecode has more than 5 nodes in sequence and was not entirely decomposed
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void fn1(float var1, double var2) {
      int var15 = 0;
      float var16 = 0.0F;
      int var17 = 0;
      List<double[]> var20 = null;
      Module[] var10000 = Category.fn120();
      Iterator var5 = this.list1.iterator();
      Module[] var4 = var10000;

      label156: {
         label155:
         while (true) {
            label153:
            if (var5.hasNext()) {
               CoreHelper100 var6;
               label151: {
                  label150: {
                     var6 = (CoreHelper100)var5.next();
                     var6.floatVal1 += var1;
                     CoreHelper100 var14 = var6;
                     if (var4 != null) {
                        var15 = ((var6.str1.equals("Snow")) ? 1 : 0);
                        if (var4 == null) {
                           break label153;
                        }

                        if (var15 == 0) {
                           var14 = var6;
                           if (var4 != null) {
                              if (!var6.str1.equals("Hearts")) {
                                 var16 = ((var6.str1.equals("Confetti")) ? 1.0F : 0.0F);
                                 if (var4 == null) {
                                    break label151;
                                 }

                                 if (var16 == 0) {
                                    break label150;
                                 }

                                 var14 = var6;
                              } else {
                                 var14 = var6;
                              }
                           }
                        } else {
                           var14 = var6;
                        }
                     }

                     var14.doubleVal4 = var6.doubleVal4 + Math.sin(var6.floatVal1 * 2.5 + var6.floatVal6 * 6.0F) * var1 * 0.8;
                  }

                  var6.doubleVal1 = var6.doubleVal1 + var6.doubleVal4 * var1;
                  var6.doubleVal2 = var6.doubleVal2 + var6.doubleVal5 * var1;
                  var6.doubleVal3 = var6.doubleVal3 + var6.doubleVal6 * var1;
                  var6.floatVal4 = var6.floatVal4 + var6.floatVal5 * var1;
                  double var21;
                  var16 = (var21 = var6.doubleVal2 - (var6.doubleVal1 + 0.02)) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
               }

               label162: {
                  label127:
                  if (var4 != null) {
                     if (var16 > 0) {
                        float var22;
                        var16 = (var22 = var6.floatVal1 - var6.floatVal2) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
                        if (var4 == null) {
                           break label127;
                        }

                        if (var16 <= 0) {
                           label121: {
                              float var7;
                              var7 = Math.min(1.0F, var6.floatVal1 * 4.0F);
                              var17 = ((var6.str1.equals("Rain")) ? 1 : 0);
                              label120:
                              if (var4 != null) {
                                 if (var17 == 0) {
                                    var17 = ((var6.str1.equals("Storm")) ? 1 : 0);
                                    if (var4 == null) {
                                       break label120;
                                    }

                                    if (var17 == 0) {
                                       NetEnum2 var18 = var6.field1;
                                       double var10001 = var6.doubleVal1;
                                       double var10002 = var6.doubleVal2;
                                       double var10003 = var6.doubleVal3;
                                       float var10004 = var6.floatVal3;
                                       float var10005 = var6.floatVal4;
                                       int var10006 = UtilHelper3_2.fn2(var6.intVal1, var7);
                                       boolean var10007 = var6.str1.equals("Confetti");
                                       if (var4 != null) {
                                          var10007 = !var10007;
                                       }

                                       WorldFxRenderer.fn2(var18, var10001, var10002, var10003, var10004, var10005, var10006, var10007);
                                       if (var4 != null) {
                                          break label121;
                                       }
                                    }
                                 }

                                 var17 = 2;
                              }

                              double[] var19 = new double[var17];
                              var19[0] = var6.doubleVal1;
                              var19[1] = var6.doubleVal1;
                              double[] var8 = var19;
                              double[] var9 = new double[]{var6.doubleVal2 + 0.28 * this.field12.fn718(), var6.doubleVal2};
                              double[] var10 = new double[]{var6.doubleVal3, var6.doubleVal3};
                              WorldFxRenderer.fn1(
                                 var8,
                                 var9,
                                 var10,
                                 2,
                                 new float[]{0.01F, var6.floatVal3},
                                 new int[]{UtilHelper3_2.fn3(var6.intVal1, 0), UtilHelper3_2.fn2(var6.intVal1, 0.8F * var7)},
                                 NetEnum2.field2
                              );
                           }

                           if (var4 != null) {
                              break label162;
                           }
                        }
                     }

                     var16 = ((this.field14.fn705()) ? 1.0F : 0.0F);
                  }

                  label163: {
                     if (var4 != null) {
                        if (var16 == 0) {
                           break label163;
                        }

                        var16 = ((var6.str1.equals("Rain")) ? 1.0F : 0.0F);
                     }

                     label101:
                     if (var4 != null) {
                        if (var16 == 0) {
                           var16 = ((var6.str1.equals("Storm")) ? 1.0F : 0.0F);
                           if (var4 == null) {
                              break label101;
                           }

                           if (var16 == 0) {
                              break label163;
                           }
                        }

                        float var23;
                        var16 = (var23 = this.field17.nextFloat() - 0.6F) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
                     }

                     if (var4 != null) {
                        if (var16 < 0) {
                           this.list2.add(new double[]{var6.doubleVal1, var6.doubleVal1 + 0.02, var6.doubleVal3, var2});
                        }
                     }
                  }

                  var5.remove();
               }

               if (var4 != null) {
                  continue;
               }

               var15 = this.list2.size();
            } else {
               var15 = this.list2.size();
            }

            while (true) {
               if (var15 <= 120) {
                  break label155;
               }

               var20 = this.list2;
               if (var4 == null) {
                  break label156;
               }

               this.list2.remove(0);
               if (var4 == null) {
                  break label155;
               }

               var15 = this.list2.size();
            }
         }

         var20 = this.list2;
      }

      Iterator var11 = var20.iterator();

      while (var11.hasNext()) {
         label74: {
            double[] var12;
            float var13;
            label73: {
               var12 = (double[])var11.next();
               var13 = (float)((var2 - var12[3]) / 0.35);
               if (var4 != null) {
                  if (!(var13 >= 1.0F)) {
                     break label73;
                  }

                  var11.remove();
               }

               if (var4 != null) {
                  break label74;
               }
            }

            WorldFxRenderer.fn1(
               var12[0],
               var12[1],
               var12[2],
               0.05F + var13 * 0.22F,
               0.03F,
               UtilHelper3_2.fn2(this.field13.fn722(), (1.0F - var13) * 0.7F),
               NetEnum2.field2,
               0.0F
            );
         }

         if (var4 == null) {
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      long[] IlIIllIlIIllIllIIl = null;
      String[] IlIllllIlIllIllllI = null;
      char[] var46 = null;
      String[] var21 = new String[40];
      int var19 = 0;
      String var18 = "2\u0094¶)\u0010u\u0084\u0004a|õ\u001b\u0007{º\u009fì5Í \u0006\u008ePY\u0006ò\u008f\u0006\u0018¿\u008bû¨0\tø\b\u0014úÀr°ò\u0011\u0007\u0019\u008aúÅ\u0099t\u008f\u0004²\u0099¨P\u0005Ö\u0083*O\u009b\u0007\u0003M¹=ñk\u0082\u0005\u008a]¯\u0094ú\u0004Ý+E\u0006\b\u009a ¾Wñ4fê\r¡\u0005\"1¸i¸\u0092ÁªÙ=Ô\u0007àYh!È»ë\u0004)®\u0090Ö\r\u000b\u008f\u0007Ù\u0017Òkíp\u008d\u0091u\u0088\u0005Ê\u001f¦áî\u0005!¸È4\u001f\u0004ôOu\u007f\u0006ÿ\u0091\u007f+#\u009a\u0004e'up\n\u0099ëêéÙÝ\u0095\u0003y[MçãM\u008aEë\u001eñ\u0006Y\u001aI\u000b¬\nU\u0012\u0082ï½4\u0092·¿\u00144êàxpÕmô\u0014¡-`\u0085T\u001ff;ò\u0000ò\f\u0087ÎÃ\u001b\u0085\u008eR\u0012lk+ºt\u00928ð¿°è\n=B\u0013\u0089\u0004sJ\u0092\u0006´Ô\u0002^ä\u000bü\u001esàhçCH\tL\u0005\u00040\"ÂÛ\ndË¯(·®[nÙ\u0083\r_\u0087èLBO7ÿ¯\u001c\u000e\u008f~\u0014\u0002:¾â\u0095\u008c\u001d.` GÓ ¢A3¨k¦\u001e\b=\u0001Z\u008894ºo\u0005ü¢ok3\u0004bâù_\u0005ëÿ\u0082ýj\t0N\u0092Ãq¼ê¸Á\u0006F%}§\u008fV\u0005\u009f øï\u000e\u0005\u0091µÌ\u0089\u0096";
      int var20 = "2\u0094¶)\u0010u\u0084\u0004a|õ\u001b\u0007{º\u009fì5Í \u0006\u008ePY\u0006ò\u008f\u0006\u0018¿\u008bû¨0\tø\b\u0014úÀr°ò\u0011\u0007\u0019\u008aúÅ\u0099t\u008f\u0004²\u0099¨P\u0005Ö\u0083*O\u009b\u0007\u0003M¹=ñk\u0082\u0005\u008a]¯\u0094ú\u0004Ý+E\u0006\b\u009a ¾Wñ4fê\r¡\u0005\"1¸i¸\u0092ÁªÙ=Ô\u0007àYh!È»ë\u0004)®\u0090Ö\r\u000b\u008f\u0007Ù\u0017Òkíp\u008d\u0091u\u0088\u0005Ê\u001f¦áî\u0005!¸È4\u001f\u0004ôOu\u007f\u0006ÿ\u0091\u007f+#\u009a\u0004e'up\n\u0099ëêéÙÝ\u0095\u0003y[MçãM\u008aEë\u001eñ\u0006Y\u001aI\u000b¬\nU\u0012\u0082ï½4\u0092·¿\u00144êàxpÕmô\u0014¡-`\u0085T\u001ff;ò\u0000ò\f\u0087ÎÃ\u001b\u0085\u008eR\u0012lk+ºt\u00928ð¿°è\n=B\u0013\u0089\u0004sJ\u0092\u0006´Ô\u0002^ä\u000bü\u001esàhçCH\tL\u0005\u00040\"ÂÛ\ndË¯(·®[nÙ\u0083\r_\u0087èLBO7ÿ¯\u001c\u000e\u008f~\u0014\u0002:¾â\u0095\u008c\u001d.` GÓ ¢A3¨k¦\u001e\b=\u0001Z\u008894ºo\u0005ü¢ok3\u0004bâù_\u0005ëÿ\u0082ýj\t0N\u0092Ãq¼ê¸Á\u0006F%}§\u008fV\u0005\u009f øï\u000e\u0005\u0091µÌ\u0089\u0096"
         .length();
      char var17 = 7;
      int var26 = -1;

      label88:
      while (true) {
         int var10000 = 74;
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
                     case 0 -> 124;
                     case 1 -> 100;
                     case 2 -> 36;
                     case 3 -> 56;
                     case 4 -> 103;
                     case 5 -> 4;
                     default -> 10;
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

                     long var8 = 239685116844493242L;
                     long[] var14 = new long[33];
                     int var11 = 0;
                     String var12 = "\u000e\u009b@ÂJ\u008aaëÂ<V,Ú>Ð¢\u0006(Ç\u000e\u0006ì_Kæ\u0015\u0019\u001bg\u0081\u0018\u0099\u0082\u0007\u001evob\u0095®Þ7ï$\"!§h\r¤ÅJyÂMöH;q^ZoÈ\u0013\tx6ri¥\u001d\u0005tãfé¦:6$s\u0000\u0088ÆaÚª\u0093\u0084\u0001`Ì¤Qz¸U¤àÔ'·òîÅb±ßJx\\Þ`Ù\u0094!,èJ\u000e>_\u0090\u0005Âý|/µl½é\":ÐK\n\u009cWo|\u000eQ0u\u0083)pâ÷±çÆY\f#\u0097ùW5|!Þ\u00ad'°\u0007i©\u001a\u008d\u0082ïÚ¯ÅÑ\u0095N¦\u0098÷\u009fÀfh\u0006ôÕèåjX\u0019\u009d¶)WD\u0010)nê\u001a\u008d\u0002\u0013\u000b¬é¯æq²Ä¢\u0017£µåI¤TN¤á*\u009aÆUÿ\u001f\u008f+\u0080´hP\u0088í\u0011\u00897\u0098ñ5ë\u0018";
                     int var13 = "\u000e\u009b@ÂJ\u008aaëÂ<V,Ú>Ð¢\u0006(Ç\u000e\u0006ì_Kæ\u0015\u0019\u001bg\u0081\u0018\u0099\u0082\u0007\u001evob\u0095®Þ7ï$\"!§h\r¤ÅJyÂMöH;q^ZoÈ\u0013\tx6ri¥\u001d\u0005tãfé¦:6$s\u0000\u0088ÆaÚª\u0093\u0084\u0001`Ì¤Qz¸U¤àÔ'·òîÅb±ßJx\\Þ`Ù\u0094!,èJ\u000e>_\u0090\u0005Âý|/µl½é\":ÐK\n\u009cWo|\u000eQ0u\u0083)pâ÷±çÆY\f#\u0097ùW5|!Þ\u00ad'°\u0007i©\u001a\u008d\u0082ïÚ¯ÅÑ\u0095N¦\u0098÷\u009fÀfh\u0006ôÕèåjX\u0019\u009d¶)WD\u0010)nê\u001a\u008d\u0002\u0013\u000b¬é¯æq²Ä¢\u0017£µåI¤TN¤á*\u009aÆUÿ\u001f\u008f+\u0080´hP\u0088í\u0011\u00897\u0098ñ5ë\u0018"
                        .length();
                     int var10 = 0;

                     label62:
                     while (true) {
                        int var36 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var36, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var28 = var14;
                        int var37 = var11++;
                        long var50 = (var15[0] & 255L) << 56
                           | (var15[1] & 255L) << 48
                           | (var15[2] & 255L) << 40
                           | (var15[3] & 255L) << 32
                           | (var15[4] & 255L) << 24
                           | (var15[5] & 255L) << 16
                           | (var15[6] & 255L) << 8
                           | var15[7] & 255L;
                        byte var60 = -1;

                        while (true) {
                           long var71 = var50 ^ var8;
                           switch (var60) {
                              case 0:
                                 var28[var37] = var71;
                                 if (var10 >= var13) {
                                    arr1 = var14;
                                    arr2 = new Integer[33];
                                    long var0 = 7659549927909197788L;
                                    long[] var6 = new long[6];
                                    int var3 = 0;
                                    String var4 = "?õn\u0018é³\u0016I\u000e²GqÚ\u0006\u001b\r~c=ÁÁèW\u009cN«I1\u008e\rmì";
                                    int var5 = "?õn\u0018é³\u0016I\u000e²GqÚ\u0006\u001b\r~c=ÁÁèW\u009cN«I1\u008e\rmì".length();
                                    int var2 = 0;
                                    label52:
                                    while (true) {
                                       int var39 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var39, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       long[] var29 = var6;
                                       int var40 = var3++;
                                       long var52 = (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L;
                                       byte var62 = -1;

                                       while (true) {
                                          var71 = var52 ^ var0;
                                          switch (var62) {
                                             case 0:
                                                var29[var40] = var71;
                                                if (var2 >= var5) {
                                                   IlIIllIlIIllIllIIl = var6;

                                                   break label999;
                                                }
                                                break;
                                             default:
                                                var29[var40] = var71;
                                                if (var2 < var5) {
                                                   continue label52;
                                                }

                                                var4 = "&\u0019AU\u008c¯¦\u0081\u0012½¯!?épá";
                                                var5 = "&\u0019AU\u008c¯¦\u0081\u0012½¯!?épá".length();
                                                var2 = 0;
                                          }

                                          int var41 = var2;
                                          var2 += 8;
                                          var7 = var4.substring(var41, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                          var29 = var6;
                                          var40 = var3++;
                                          var52 = (var7[0] & 255L) << 56
                                             | (var7[1] & 255L) << 48
                                             | (var7[2] & 255L) << 40
                                             | (var7[3] & 255L) << 32
                                             | (var7[4] & 255L) << 24
                                             | (var7[5] & 255L) << 16
                                             | (var7[6] & 255L) << 8
                                             | var7[7] & 255L;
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

                                 var12 = "´I0´èÄ|'\f©\u0001Fôe'ç";
                                 var13 = "´I0´èÄ|'\f©\u0001Fôe'ç".length();
                                 var10 = 0;
                           }

                           int var38 = var10;
                           var10 += 8;
                           var15 = var12.substring(var38, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var28 = var14;
                           var37 = var11++;
                           var50 = (var15[0] & 255L) << 56
                              | (var15[1] & 255L) << 48
                              | (var15[2] & 255L) << 40
                              | (var15[3] & 255L) << 32
                              | (var15[4] & 255L) << 24
                              | (var15[5] & 255L) << 16
                              | (var15[6] & 255L) << 8
                              | var15[7] & 255L;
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

                  var18 = "eÍOI.\u0016+^¾\u0096Ò6\bø\b[ûä\bmÄ";
                  var20 = "eÍOI.\u0016+^¾\u0096Ò6\bø\b[ûä\bmÄ".length();
                  var17 = '\f';
                  var26 = -1;
            }

            var10000 = 102;
            var10001 = var18.substring(++var26, var26 + var17);
            var10002 = 0;
         }
      }
         }
   }

   private static int fn4(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27671;
      if (arr2[var3] == null) {
         arr2[var3] = (int)(arr1[var3] ^ var1);
      }

      return arr2[var3];
   }
}
