package sakura.module;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_742;
import net.minecraft.class_746;
import sakura.core.Category;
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

public class ForceField extends ModuleHelper73 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Style", "Hex Dome", "Hex Dome", "Sphere Grid", "Bubble", "Rings", "Cage"));
   private final EventHelper3 field2 = this.fn1(new EventHelper3("Show", "Always", "Always", "In Combat", "Low Health", "Sneak", "When Hit"));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Radius", 1.4, 0.8, 4.0, 0.05));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Height Scale", 1.1, 0.5, 2.0, 0.05, "x"));
   private final EventHelper3 field5 = this.fn1(new EventHelper3("Cover", "Dome", "Dome", "Full Sphere"));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Density", 1.0, 0.4, 2.0, 0.1, "x"));
   private final NumberSetting field7 = this.fn1(new NumberSetting("Line Width", 0.02, 0.005, 0.08, 0.005));
   private final NumberSetting field8 = this.fn1(new NumberSetting("Spin", 0.4, 0.0, 3.0, 0.05, "x"));
   private final NumberSetting field9 = this.fn1(new NumberSetting("Opacity", 0.7, 0.1, 1.0, 0.05));
   private final EventHelper4 field10 = this.fn1(new EventHelper4("Effects"));
   private final EventHelper2 field11 = this.field10.fn8(new EventHelper2("Faint Fill", true));
   private final EventHelper2 field12 = this.field10.fn8(new EventHelper2("Ripple On Hit", true));
   private final EventHelper2 field13 = this.field10.fn8(new EventHelper2("Pulse", true));
   private final EventHelper2 field14 = this.field10.fn8(new EventHelper2("Glow Nodes", true));
   private final EventHelper2 field15 = this.field10.fn8(new EventHelper2("Other Players", false));
   private final ColorSetting field16 = this.fn1(new ColorSetting("Color", -9447681, true));
   private final ColorSetting field17 = this.fn1(new ColorSetting("Impact Color", -1, false));
   private final List<double[]> list1 = new ArrayList<>();
   private int intVal1;
   private static long[] arr1;
   private static Integer[] arr2;
   private static long longVal1;

   public ForceField() {
      super("Force Field", "An energy shield that ripples when the player is hit", Category.field1, SubCategory.field23);
   }

   @Override
   public String fn84() {
      return this.field1.fn724();
   }

   @Override
   public void fn76() {
      this.list1.clear();
   }

   private boolean fn81() {
      Module[] var1;
      class_746 var2;
      int var5;
      Module[] var10000 = Category.fn120();
      var2 = mcObj1.field_1724;
      String var3 = this.field2.fn724();
      var1 = var10000;
      byte var4 = -1;
      var5 = var3.hashCode();
      label82:
      if (var1 != null) {
         switch (var5) {
            case -5225905:
               var5 = ((var3.equals("In Combat")) ? 1 : 0);
               if (var1 == null) {
                  break label82;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 0;
               if (var1 != null) {
                  break;
               }
            case 914811112:
               var5 = ((var3.equals("Low Health")) ? 1 : 0);
               if (var1 == null) {
                  break label82;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 1;
               if (var1 != null) {
                  break;
               }
            case 80029428:
               var5 = ((var3.equals("Sneak")) ? 1 : 0);
               if (var1 == null) {
                  break label82;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 2;
               if (var1 != null) {
                  break;
               }
            case 2105903533:
               var5 = ((var3.equals("When Hit")) ? 1 : 0);
               if (var1 == null) {
                  break label82;
               }

               if (var5 != 0) {
                  var4 = 3;
               }
         }

         var5 = var4;
      }

      if (var1 != null) {
         switch (var5) {
            case 0:
               var5 = 0;
               break;
            case 1:
               float var6;
               var5 = (var6 = var2.method_6032() - 8.0F) == 0.0F ? 0 : (var6 < 0.0F ? -1 : 1);
               if (var1 != null) {
                  var5 = var5 <= 0 ? 1 : 0;
               }

               return (var5 != 0);
            case 2:
               return var2.method_5715();
            case 3:
               var5 = var2.field_6235;
               if (var1 != null) {
                  if (var2.field_6235 <= 0) {
                     byte var8 = (byte)((this.list1.isEmpty()) ? 1 : 0);
                     if (var1 == null) {
                        return var8 != 0;
                     }

                     if (var8 != 0) {
                        return false;
                     }
                  }

                  var5 = 1;
               }

               return (var5 != 0);
            default:
               return true;
         }
      }

      if (var1 != null) {
         var5 = UtilHelper2.fn1(var5 != 0, longVal1, false) != null ? 1 : 0;
      }

      return (var5 != 0);
   }

   @Override
   public void fn75() {
      Module[] var1 = Category.fn120();
      class_746 var10000 = mcObj1.field_1724;
      if (var1 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1.field_1724;
      }

      int var2 = var10000.field_6235;
      boolean var9 = this.field12.fn705();
      if (var1 != null) {
         if (var9) {
            if (var1 == null) {
               return;
            }

            if (var2 > this.intVal1) {
               if (var1 == null) {
                  return;
               }

               if (var2 >= mcObj1.field_1724.field_6254 - 1) {
                  double var3 = mcObj1.field_1724.method_36454() + 180.0F + (Math.random() - 0.5) * 90.0;
                  double var5 = Math.toRadians(var3);
                  double var7 = Math.toRadians(20.0 + Math.random() * 40.0);
                  this.list1.add(new double[]{Math.cos(var7) * -Math.sin(var5), Math.sin(var7), Math.cos(var7) * Math.cos(var5), UtilHelper1.fn19()});
               }
            }
         }

         this.intVal1 = var2;
         this.list1.removeIf(var0 -> {
            Module[] var1x = Category.fn120();
            double var2x;
            int var10000x = (var2x = UtilHelper1.fn19() - var0[3] - 1.0) == 0.0 ? 0 : (var2x < 0.0 ? -1 : 1);
            if (var1x != null) {
               var10000x = var10000x > 0 ? 1 : 0;
            }

            return var10000x != 0;
         });
      }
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
         byte var7 = (byte)((this.fn81()) ? 1 : 0);
         if (var3 != null) {
            if (var7 != 0) {
               this.fn1(mcObj1.field_1724.method_30950(var2).method_1031(0.0, mcObj1.field_1724.method_17682() * 0.5, 0.0), 0.0F);
            }

            var7 = (byte)((this.field15.fn705()) ? 1 : 0);
         }

         if (var3 != null) {
            if (var7 == 0) {
               return;
            }

            var7 = 0;
         }

         int var4 = var7;

         for (class_742 var6 : mcObj1.field_1687.method_18456()) {
            label73: {
               class_742 var8 = var6;
               if (var3 != null) {
                  if (var6 == mcObj1.field_1724) {
                     break label73;
                  }

                  var8 = var6;
               }

               int var9 = ((var8.method_5767()) ? 1 : 0);
               if (var3 != null) {
                  if (var9 != 0) {
                     break label73;
                  }

                  double var10;
                  var9 = (var10 = var6.method_5858(mcObj1.field_1724) - 1296.0) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
               }

               if (var3 != null) {
                  if (var9 > 0) {
                     break label73;
                  }

                  this.fn1(var6.method_30950(var2).method_1031(0.0, var6.method_17682() * 0.5, 0.0), (var4 + 1) * 0.3F);
                  var9 = ++var4;
               }

               if (var9 >= 6 && var3 != null) {
                  break;
               }
            }

            if (var3 == null) {
               break;
            }
         }
      }
   }

   private float fn1(double var1, double var3, double var5, double var7) {
      float var21 = 0.0F;
      Module[] var10000 = Category.fn120();
      float var10 = 0.0F;
      Module[] var9 = var10000;
      Iterator var11 = this.list1.iterator();

      while (true) {
         if (var11.hasNext()) {
            double[] var12 = (double[])var11.next();
            double var13 = var7 - var12[3];
            double var15 = var1 * var12[0] + var3 * var12[1] + var5 * var12[2];
            double var17 = Math.acos(Math.max(-1.0, Math.min(1.0, var15)));
            double var19 = var13 * 6.0;
            var21 = var10 + (float)(Math.max(0.0, 1.0 - Math.abs(var17 - var19) / 0.6) * (1.0 - var13));
            if (var9 == null) {
               break;
            }

            var10 = var21;
            if (var9 != null) {
               continue;
            }
         }

         var21 = Math.min(1.5F, var10);
         break;
      }

      return var21;
   }

   private int fn2(int var1, float var2, float var3) {
      Module[] var4 = Category.fn120();
      float var6;
      int var10000 = (var6 = var2 - 0.05F) == 0.0F ? 0 : (var6 < 0.0F ? -1 : 1);
      if (var4 != null) {
         var10000 = var10000 > 0 ? UtilHelper3_2.fn1(var1, this.field17.fn722(), Math.min(1.0F, var2)) : var1;
      }

      int var5 = var10000;
      return UtilHelper3_2.fn2(var5, Math.min(1.0F, var3 * (0.55F + var2)));
   }

   private void fn1(class_243 var1, float var2) {
      int var33 = 0;
      double var4 = UtilHelper1.fn19();
      float var6 = this.field3.fn718();
      float var7 = this.field4.fn718();
      Module[] var10000 = Category.fn120();
      float var8 = this.field9.fn718();
      Module[] var3 = var10000;
      float var9 = this.field13.fn705() ? 1.0F + 0.03F * (float)Math.sin(var4 * 2.0) : 1.0F;
      var6 *= var9;
      float var10 = (float)var4 * this.field8.fn718();
      boolean var11 = this.field5.fn98("Full Sphere");
      int var32 = ((UtilHelper3.fn28()) ? 1 : 0);
      if (var3 != null) {
         var32 = var32 != 0 ? UtilHelper3.fn4(var2) : this.field16.fn50(var2);
      }

      int var12;
      float var13;
      int var14;
      int var15;
      double var16;
      var12 = var32;
      var13 = this.field7.fn718();
      var14 = Math.max(3, (int)(7.0F * this.field6.fn718()));
      var15 = Math.max(fn4(25450, 811020245806623602L), (int)(14.0F * this.field6.fn718()));
      var16 = var11 ? Math.PI : 1.7207963267948965;
      String var18 = this.field1.fn724();
      byte var19 = -1;
      var33 = (byte)((byte)(var18.hashCode()));
      label163:
      if (var3 != null) {
         switch (var33) {
            case -1699739719:
               var33 = (byte)((var18.equals("Sphere Grid")) ? 1 : 0);
               if (var3 == null) {
                  break label163;
               }

               if (var33 == 0) {
                  break;
               }

               var19 = 0;
               if (var3 != null) {
                  break;
               }
            case 2000593068:
               var33 = (byte)((var18.equals("Bubble")) ? 1 : 0);
               if (var3 == null) {
                  break label163;
               }

               if (var33 == 0) {
                  break;
               }

               var19 = 1;
               if (var3 != null) {
                  break;
               }
            case 78965795:
               var33 = (byte)((var18.equals("Rings")) ? 1 : 0);
               if (var3 == null) {
                  break label163;
               }

               if (var33 == 0) {
                  break;
               }

               var19 = 2;
               if (var3 != null) {
                  break;
               }
            case 2092508:
               var33 = (byte)((var18.equals("Cage")) ? 1 : 0);
               if (var3 == null) {
                  break label163;
               }

               if (var33 != 0) {
                  var19 = 3;
               }
         }

         var33 = var19;
      }

      label173: {
         label174: {
            label175: {
               label176: {
                  if (var3 != null) {
                     switch (var33) {
                        case 0:
                           var33 = 1;
                           break;
                        case 1:
                           break label176;
                        case 2:
                           break label175;
                        case 3:
                           break label174;
                        default:
                           break label173;
                     }
                  }

                  int var20 = var33;

                  label118: {
                     while (var20 <= var14) {
                        double var21 = var16 * var20 / (var14 + 1);
                        this.fn1(var1, var6, var7, var21, var10, var12, var8, var4, var13);
                        var20++;
                        if (var3 == null) {
                           break label118;
                        }

                        if (var3 == null) {
                           break;
                        }
                     }

                     var20 = 0;
                  }

                  while (var20 < var15) {
                     double var29 = var10 + var20 * Math.PI * 2.0 / var15;
                     this.fn1(var1, var6, var7, var29, var16, var12, var8, var4, var13);
                     var20++;
                     if (var3 == null) {
                        return;
                     }

                     if (var3 == null) {
                        break;
                     }
                  }

                  if (var3 != null) {
                     return;
                  }
               }

               byte var34 = (byte)((this.field11.fn705()) ? 1 : 0);
               if (var3 != null) {
                  if (var34 != 0) {
                     this.fn1(var1, var6, var7, var12, var8, var4, var11);
                  }

                  var34 = 1;
               }

               int var26 = var34;

               while (var26 <= Math.max(2, var14 / 2)) {
                  this.fn1(var1, var6, var7, var16 * var26 / (var14 / 2 + 1), var10, var12, var8 * 0.6F, var4, var13 * 0.6F);
                  var26++;
                  if (var3 == null) {
                     return;
                  }

                  if (var3 == null) {
                     break;
                  }
               }

               if (var3 != null) {
                  return;
               }
            }

            int var27 = 0;

            while (var27 < var14 + 2) {
               double var30 = var16 * (var27 + 0.5) / (var14 + 2);
               double var23 = var10 + var27 * 0.6;
               this.fn1(var1, var6, var7, var30, var23, var12, var8, var4, var13, var27);
               var27++;
               if (var3 == null) {
                  return;
               }

               if (var3 == null) {
                  break;
               }
            }

            if (var3 != null) {
               return;
            }
         }

         int var28 = 0;

         label88: {
            while (var28 < var15) {
               double var31 = var10 + var28 * Math.PI * 2.0 / var15;
               this.fn1(var1, var6, var7, var31, var16, var12, var8, var4, var13 * 1.3F);
               var28++;
               if (var3 == null) {
                  break label88;
               }

               if (var3 == null) {
                  break;
               }
            }

            this.fn1(var1, var6, var7, Math.PI / 2, var10, var12, var8, var4, var13 * 1.3F);
         }

         if (var3 != null) {
            return;
         }
      }

      this.fn1(var1, var6, var7, var10, var12, var8, var4, var13, var11, var14, var15);
   }

   private void fn1(class_243 var1, float var2, float var3, double var4, float var6, int var7, float var8, double var9, float var11) {
      byte var13 = 40;
      double var14 = Math.sin(var4) * var2;
      Module[] var10000 = Category.fn120();
      double var16 = Math.cos(var4) * var2 * var3;
      double[] var18 = new double[var13 + 1];
      double[] var19 = new double[var13 + 1];
      double[] var20 = new double[var13 + 1];
      Module[] var12 = var10000;
      float[] var21 = new float[var13 + 1];
      int[] var22 = new int[var13 + 1];
      int var23 = 0;

      while (true) {
         if (var23 <= var13) {
            double var24 = var6 + var23 * Math.PI * 2.0 / var13;
            double var26 = Math.sin(var4) * Math.cos(var24);
            double var28 = Math.cos(var4);
            double var30 = Math.sin(var4) * Math.sin(var24);
            float var32 = this.fn1(var26, var28, var30, var9);
            var18[var23] = var1.field_1352 + Math.cos(var24) * var14;
            var19[var23] = var1.field_1351 + var16 + var32 * 0.25;
            var20[var23] = var1.field_1350 + Math.sin(var24) * var14;
            var21[var23] = var11 * (1.0F + var32);
            var22[var23] = this.fn2(var7, var32, var8);
            var23++;
            if (var12 == null) {
               break;
            }

            if (var12 != null) {
               continue;
            }
         }

         WorldFxRenderer.fn1(var18, var19, var20, var13 + 1, var21, var22, NetEnum2.field2);
         break;
      }
   }

   private void fn1(class_243 var1, float var2, float var3, double var4, double var6, int var8, float var9, double var10, float var12, int var13) {
      byte var15 = 40;
      double var16 = Math.sin(var4) * var2;
      double var18 = Math.cos(var6);
      double var20 = Math.sin(var6) * 0.4;
      Module[] var10000 = Category.fn120();
      double[] var22 = new double[var15 + 1];
      Module[] var14 = var10000;
      double[] var23 = new double[var15 + 1];
      double[] var24 = new double[var15 + 1];
      float[] var25 = new float[var15 + 1];
      int[] var26 = new int[var15 + 1];
      int var27 = 0;

      while (true) {
         if (var27 <= var15) {
            double var28 = var27 * Math.PI * 2.0 / var15;
            double var30 = Math.cos(var28) * var16;
            double var32 = Math.sin(var28) * var16;
            double var34 = Math.cos(var4) * var2 * var3;
            var22[var27] = var1.field_1352 + var30 * var18 - var34 * var20;
            var23[var27] = var1.field_1351 + var34 * var18 + var30 * var20;
            var24[var27] = var1.field_1350 + var32;
            float var36 = this.fn1(Math.cos(var28), 0.0, Math.sin(var28), var10);
            var25[var27] = var12 * (1.0F + var36);
            var26[var27] = this.fn2(var8, var36, var9);
            var27++;
            if (var14 == null) {
               break;
            }

            if (var14 != null) {
               continue;
            }
         }

         WorldFxRenderer.fn1(var22, var23, var24, var15 + 1, var25, var26, NetEnum2.field2);
         break;
      }
   }

   private void fn1(class_243 var1, float var2, float var3, double var4, double var6, int var8, float var9, double var10, float var12) {
      Module[] var10000 = Category.fn120();
      byte var14 = 24;
      Module[] var13 = var10000;
      double var32 = var6;
      if (var13 != null) {
         var32 = var6 > 1.7707963267948965 ? 0.0 : 0.0;
      }

      double var15 = var32;
      double[] var17 = new double[var14 + 1];
      double[] var18 = new double[var14 + 1];
      double[] var19 = new double[var14 + 1];
      float[] var20 = new float[var14 + 1];
      int[] var21 = new int[var14 + 1];
      int var22 = 0;

      while (true) {
         if (var22 <= var14) {
            double var23 = var15 + (var6 - var15) * var22 / var14;
            double var25 = Math.sin(var23) * Math.cos(var4);
            double var27 = Math.cos(var23);
            double var29 = Math.sin(var23) * Math.sin(var4);
            float var31 = this.fn1(var25, var27, var29, var10);
            var17[var22] = var1.field_1352 + var25 * var2 * (1.0 + var31 * 0.15);
            var18[var22] = var1.field_1351 + var27 * var2 * var3 * (1.0 + var31 * 0.15);
            var19[var22] = var1.field_1350 + var29 * var2 * (1.0 + var31 * 0.15);
            var20[var22] = var12 * (1.0F + var31);
            var21[var22] = this.fn2(var8, var31, var9);
            var22++;
            if (var13 == null) {
               break;
            }

            if (var13 != null) {
               continue;
            }
         }

         WorldFxRenderer.fn1(var17, var18, var19, var14 + 1, var20, var21, NetEnum2.field2);
         break;
      }
   }

   private void fn1(class_243 var1, float var2, float var3, int var4, float var5, double var6, boolean var8) {
      byte var10 = 10;
      Module[] var10000 = Category.fn120();
      byte var11 = 20;
      Module[] var9 = var10000;
      double var12 = var8 ? Math.PI : 1.6707963267948966;
      int var14 = 0;

      label42:
      while (true) {
         int var31 = var14;

         label40:
         while (var31 < var10) {
            double var15 = var12 * var14 / var10;
            double var17 = var12 * (var14 + 1) / var10;
            int var19 = 0;

            while (var19 < var11) {
               double var20 = var19 * Math.PI * 2.0 / var11;
               double var22 = (var19 + 1) * Math.PI * 2.0 / var11;
               double[] var24 = this.fn1(var1, var2, var3, var15, var20);
               double[] var25 = this.fn1(var1, var2, var3, var15, var22);
               double[] var26 = this.fn1(var1, var2, var3, var17, var22);
               double[] var27 = this.fn1(var1, var2, var3, var17, var20);
               float var28 = this.fn1(
                  Math.sin((var15 + var17) / 2.0) * Math.cos((var20 + var22) / 2.0),
                  Math.cos((var15 + var17) / 2.0),
                  Math.sin((var15 + var17) / 2.0) * Math.sin((var20 + var22) / 2.0),
                  var6
               );
               float var29 = (float)Math.sin(var15) * 0.5F;
               float var32;
               var31 = (var32 = var28 - 0.05F) == 0.0F ? 0 : (var32 < 0.0F ? -1 : 1);
               if (var9 == null) {
                  continue label40;
               }

               if (var9 != null) {
                  var31 = var31 > 0 ? UtilHelper3_2.fn1(var4, this.field17.fn722(), Math.min(1.0F, var28)) : var4;
               }

               int var30 = UtilHelper3_2.fn2(var31, var5 * (0.06F + var29 * 0.12F + var28 * 0.3F));
               WorldFxRenderer.fn1(
                  var24[0],
                  var24[1],
                  var24[2],
                  var30,
                  var25[0],
                  var25[1],
                  var25[2],
                  var30,
                  var26[0],
                  var26[1],
                  var26[2],
                  var30,
                  var27[0],
                  var27[1],
                  var27[2],
                  var30,
                  true
               );
               var19++;
               if (var9 == null) {
                  break;
               }
            }

            var14++;
            if (var9 == null) {
               return;
            }
            continue label42;
         }

         return;
      }
   }

   private double[] fn1(class_243 var1, float var2, float var3, double var4, double var6) {
      return new double[]{
         var1.field_1352 + Math.sin(var4) * Math.cos(var6) * var2,
         var1.field_1351 + Math.cos(var4) * var2 * var3,
         var1.field_1350 + Math.sin(var4) * Math.sin(var6) * var2
      };
   }

   private void fn1(class_243 var1, float var2, float var3, float var4, int var5, float var6, double var7, float var9, boolean var10, int var11, int var12) {
      Module[] var13 = Category.fn120();
      double var14 = var10 ? Math.PI : 1.6907963267948967;
      int var16 = 0;

      label109:
      while (true) {
         int var10000 = var16;

         label107:
         while (var10000 < var11) {
            double var17 = var14 * (var16 + 0.5) / var11;
            double var19 = Math.sin(var17);
            int var21 = Math.max(4, (int)(var12 * var19));
            double var22 = (var16 % 2 == 0 ? 0.0 : Math.PI / var21) + var4;
            int var24 = 0;

            while (var24 < var21) {
               double var25 = var22 + var24 * Math.PI * 2.0 / var21;
               double var27 = var19 * Math.cos(var25);
               double var29 = Math.cos(var17);
               double var31 = var19 * Math.sin(var25);
               float var33 = this.fn1(var27, var29, var31, var7);
               double var34 = var1.field_1352 + var27 * var2;
               double var36 = var1.field_1351 + var29 * var2 * var3;
               double var38 = var1.field_1350 + var31 * var2;
               int var40 = this.fn2(var5, var33, var6);
               double[] var41 = new double[]{-Math.sin(var25), 0.0, Math.cos(var25)};
               double[] var42 = new double[]{-Math.cos(var17) * Math.cos(var25), Math.sin(var17), -Math.cos(var17) * Math.sin(var25)};
               double var43 = var2 * Math.PI / var21 * 0.62 * (1.0 + var33 * 0.3);
               double var45 = 0.0;
               double var47 = 0.0;
               double var49 = 0.0;
               var10000 = 0;
               if (var13 == null) {
                  continue label107;
               }

               int var51 = 0;

               while (true) {
                  if (var51 <= 6) {
                     double var52 = var51 * Math.PI / 3.0 + var4 * 0.5;
                     double var54 = Math.cos(var52) * var43;
                     double var56 = Math.sin(var52) * var43;
                     double var58 = var34 + var41[0] * var54 + var42[0] * var56;
                     double var60 = var36 + var41[1] * var54 + var42[1] * var56;
                     double var62 = var38 + var41[2] * var54 + var42[2] * var56;
                     if (var13 != null) {
                        var10000 = var51;
                        if (var13 == null) {
                           break;
                        }

                        if (var51 > 0) {
                           WorldFxRenderer.fn2(var45, var47, var49, var58, var60, var62, var9 * (1.0F + var33), var40);
                        }

                        var45 = var58;
                        var47 = var60;
                        var49 = var62;
                        var51++;
                     }

                     if (var13 != null) {
                        continue;
                     }
                  }

                  var10000 = ((this.field11.fn705()) ? 1 : 0);
                  break;
               }

               label91:
               if (var13 != null) {
                  label89:
                  if (var10000 != 0) {
                     float var67;
                     var10000 = (var67 = var33 - 0.05F) == 0.0F ? 0 : (var67 < 0.0F ? -1 : 1);
                     label87:
                     if (var13 != null) {
                        if (var10000 <= 0) {
                           var10000 = ((var10) ? 1 : 0);
                           if (var13 == null) {
                              break label87;
                           }

                           if (!var10) {
                              double var68;
                              var10000 = (var68 = var17 - 1.2) == 0.0 ? 0 : (var68 < 0.0 ? -1 : 1);
                              if (var13 == null) {
                                 break label91;
                              }

                              if (var10000 >= 0) {
                                 break label89;
                              }
                           }
                        }

                        float var69;
                        var10000 = (var69 = var33 - 0.05F) == 0.0F ? 0 : (var69 < 0.0F ? -1 : 1);
                     }

                     if (var13 != null) {
                        var10000 = var10000 > 0 ? UtilHelper3_2.fn1(var5, this.field17.fn722(), Math.min(1.0F, var33)) : var5;
                     }

                     var51 = UtilHelper3_2.fn2(var10000, var6 * (0.05F + var33 * 0.35F));
                     WorldFxRenderer.fn2(NetEnum2.field1, var34, var36, var38, (float)var43 * 2.2F, 0.0F, var51, true);
                  }

                  var10000 = ((this.field14.fn705()) ? 1 : 0);
               }

               label74: {
                  if (var13 != null) {
                     if (var10000 == 0) {
                        break label74;
                     }

                     float var70;
                     var10000 = (var70 = var33 - 0.15F) == 0.0F ? 0 : (var70 < 0.0F ? -1 : 1);
                  }

                  if (var10000 > 0) {
                     WorldFxRenderer.fn2(NetEnum2.field2, var34, var36, var38, (float)var43 * 0.6F, 0.0F, UtilHelper3_2.fn2(-1, Math.min(1.0F, var33)), true);
                  }
               }

               var24++;
               if (var13 == null) {
                  break;
               }
            }

            var16++;
            if (var13 == null) {
               return;
            }
            continue label109;
         }

         return;
      }
   }

   static {
      label999: {
      long var2 = 8270894984382787225L;
      long[] var8 = new long[8];
      int var5 = 0;
      String var6 = "3?9t\u0094\bR·Nù:\u0000¯ú^u\u0019Ñ\u009b@ºÏ%\u000b\u009a\u0013HÖ\nPêVW\u009b«jY_í\u009c!ZÖË\u0016F\u0005í";
      int var7 = "3?9t\u0094\bR·Nù:\u0000¯ú^u\u0019Ñ\u009b@ºÏ%\u000b\u009a\u0013HÖ\nPêVW\u009b«jY_í\u009c!ZÖË\u0016F\u0005í".length();
      int var4 = 0;
      label44:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var8;
         var10001 = var5++;
         long var10002 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var17 = var10002 ^ var2;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var17;
                  if (var4 >= var7) {
                     arr1 = var8;
                     arr2 = new Integer[8];
                     long var0 = 7443634624691368667L;
                     var10002 = 7443634624691371387L ^ var0;
                     byte var13 = -1;
                     longVal1 = var10002;
                     break label999;
                  }
                  break;
               default:
                  var10000[var10001] = var17;
                  if (var4 < var7) {
                     continue label44;
                  }

                  var6 = "&\u0080Ô\u0089\u0013÷5Ü\u008d,ºÚµ\u001d_4";
                  var7 = "&\u0080Ô\u0089\u0013÷5Ü\u008d,ºÚµ\u001d_4".length();
                  var4 = 0;
            }

            int var12 = var4;
            var4 += 8;
            var9 = var6.substring(var12, var4).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var8;
            var10001 = var5++;
            var10002 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var10003 = 0;
         }
      }
         }
   }

   private static int fn4(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18461;
      if (arr2[var3] == null) {
         arr2[var3] = (int)(arr1[var3] ^ var1);
      }

      return arr2[var3];
   }
}
