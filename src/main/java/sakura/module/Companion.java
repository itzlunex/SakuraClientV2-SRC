package sakura.module;
import net.minecraft.class_310;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import org.joml.Quaternionf;
import sakura.core.Category;
import sakura.core.CoreHelper104;
import sakura.core.CoreRecord8;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.NetEnum1;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper2;
import sakura.util.UtilHelper3_2;

public class Companion extends ModuleHelper46 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Style", "Wisp", "Wisp", "Ghost", "Fairy", "Crystal", "Heart", "Moon", "Star"));
   private final EventHelper3 field2 = this.fn1(new EventHelper3("Position", "Right", "Right", "Left", "Above", "Front"));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Size", 0.35, 0.1, 1.2, 0.01));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Float Height", 0.3, -0.5, 1.5, 0.05));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Bounciness", 0.5, 0.0, 1.0, 0.05));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Follow Speed", 1.0, 0.3, 3.0, 0.1, "x"));
   private final EventHelper2 field7 = this.fn1(new EventHelper2("Orbit When Idle", true));
   private final NumberSetting field8 = this.fn1(new NumberSetting("Orbit Speed", 1.0, 0.2, 4.0, 0.1, "x"));
   private final EventHelper2 field9 = this.fn1(new EventHelper2("Fly To Target", true));
   private final EventHelper2 field10 = this.fn1(new EventHelper2("Celebrate Kills", true));
   private final EventHelper2 field11 = this.fn1(new EventHelper2("Trail", true));
   private final NumberSetting field12 = this.fn1(new NumberSetting("Trail Length", 0.6, 0.1, 2.0, 0.05, "s"));
   private final EventHelper2 field13 = this.fn1(new EventHelper2("Sparkle Dust", true));
   private final EventHelper2 field14 = this.fn1(new EventHelper2("Show In First Person", true));
   private final ColorSetting field15 = this.fn1(new ColorSetting("Color", -4608513, true));
   private class_243 mcObj1;
   private double doubleVal1;
   private double doubleVal2;
   private double doubleVal3;
   private double doubleVal4;
   private class_1297 mcObj2;
   private double doubleVal5 = -1.0;
   private double doubleVal6 = -1.0;
   private boolean flag1 = true;
   private final Deque<CoreRecord8> field16 = new ArrayDeque<>();
   private final List<CoreHelper104> list1 = new ArrayList<>();
   private final Random field17 = new Random();

   public Companion() {
      super("Companion", "A flying companion that follows you: a wisp, fairy, crystal and more", Category.field1, SubCategory.field25);
      this.field12.fn1(this.field11::fn705);
      this.field8.fn1(this.field7::fn705);
      UtilHelper2.fn1((Consumer<class_1309>)(var1 -> {
         Companion var3;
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

               var10000 = this.field10.fn705();
            }

            if (!var10000) {
               return;
            }

            var3 = this;
         }

         var3.doubleVal6 = UtilHelper1.fn19() + 1.6;
      }));
   }

   @Override
   public String fn84() {
      return this.field1.fn724();
   }

   @Override
   public void fn76() {
      this.mcObj1 = null;
      this.field16.clear();
      this.list1.clear();
   }

   @Override
   public void fn3(class_1297 var1) {
      Module[] var2 = Category.fn120();
      Companion var10000 = this;
      if (var2 != null) {
         if (!this.field9.fn705()) {
            return;
         }

         this.mcObj2 = var1;
         this.doubleVal5 = UtilHelper1.fn19() + 0.35;
         var10000 = this;
      }

      var10000.flag1 = false;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      int var39 = 0;
      int var49 = 0;
      Random var53 = null;
      Module[] var3 = Category.fn120();
      if (class_310.method_1551().field_1724 != null) {
         double var4;
         float var6;
         class_243 var7;
         float var8;
         double var11;
         double var13;
         double var15;
         double var17;
         label279: {
            label278: {
               var4 = UtilHelper1.fn19();
               var6 = Math.min(0.05F, UtilHelper1.fn18());
               var7 = class_310.method_1551().field_1724.method_30950(var2);
               var8 = class_310.method_1551().field_1724.method_17682();
               double var9 = Math.toRadians(class_3532.method_17821(var2, class_310.method_1551().field_1724.field_6220, class_310.method_1551().field_1724.field_6283));
               var11 = -Math.sin(var9);
               var13 = Math.cos(var9);
               var15 = -Math.cos(var9);
               var17 = -Math.sin(var9);
               class_243 var21 = class_310.method_1551().field_1724.method_18798();
               if (var3 != null) {
                  if (!(Math.hypot(var21.field_1352, var21.field_1350) < 0.02)) {
                     break label278;
                  }

                  this.doubleVal4 += var6;
               }

               if (var3 != null) {
                  break label279;
               }
            }

            this.doubleVal4 = 0.0;
         }

         double var22;
         int var10000;
         var22 = Math.sin(var4 * 2.2) * 0.1;
         String var30 = this.field2.fn724();
         byte var31 = -1;
         var10000 = var30.hashCode();
         label257:
         if (var3 != null) {
            switch (var10000) {
               case 2364455:
                  var10000 = ((var30.equals("Left")) ? 1 : 0);
                  if (var3 == null) {
                     break label257;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var31 = 0;
                  if (var3 != null) {
                     break;
                  }
               case 63058813:
                  var10000 = ((var30.equals("Above")) ? 1 : 0);
                  if (var3 == null) {
                     break label257;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var31 = 1;
                  if (var3 != null) {
                     break;
                  }
               case 68152841:
                  var10000 = ((var30.equals("Front")) ? 1 : 0);
                  if (var3 == null) {
                     break label257;
                  }

                  if (var10000 != 0) {
                     var31 = 2;
                  }
            }

            var10000 = var31;
         }

         double var24;
         double var26;
         double var28;
         switch (var10000) {
            case 0:
               var24 = var7.field_1352 - var15 * 0.75 - var11 * 0.35;
               var28 = var7.field_1350 - var17 * 0.75 - var13 * 0.35;
               var26 = var7.field_1351 + var8 * 0.9 + this.field4.fn718();
               if (var3 != null) {
                  break;
               }
            case 1:
               var24 = var7.field_1352 - var11 * 0.1;
               var28 = var7.field_1350 - var13 * 0.1;
               var26 = var7.field_1351 + var8 + 0.45 + this.field4.fn718();
               if (var3 != null) {
                  break;
               }
            case 2:
               var24 = var7.field_1352 + var11 * 1.1 + var15 * 0.4;
               var28 = var7.field_1350 + var13 * 1.1 + var17 * 0.4;
               var26 = var7.field_1351 + var8 * 0.75 + this.field4.fn718();
               if (var3 != null) {
                  break;
               }
            default:
               var24 = var7.field_1352 + var15 * 0.75 - var11 * 0.35;
               var28 = var7.field_1350 + var17 * 0.75 - var13 * 0.35;
               var26 = var7.field_1351 + var8 * 0.9 + this.field4.fn718();
         }

         var26 += var22;
         double var57;
         var10000 = (var57 = var4 - this.doubleVal6) == 0.0 ? 0 : (var57 < 0.0 ? -1 : 1);
         if (var3 != null) {
            var10000 = var10000 < 0 ? 1 : 0;
         }

         label243: {
            label287: {
               var39 = var10000;
               var10000 = var39;
               if (var3 != null) {
                  if (var39 == 0) {
                     var10000 = ((this.field7.fn705()) ? 1 : 0);
                     if (var3 == null) {
                        break label243;
                     }

                     if (var10000 == 0) {
                        break label287;
                     }

                     double var58;
                     var10000 = (var58 = this.doubleVal4 - 3.0) == 0.0 ? 0 : (var58 < 0.0 ? -1 : 1);
                     if (var3 == null) {
                        break label243;
                     }

                     if (var10000 <= 0) {
                        break label287;
                     }
                  }

                  var10000 = var39;
               }

               double var40 = var10000 != 0 ? 5.0 : 1.1 * this.field8.fn718();
               double var33 = var4 * var40;
               double var35 = var39 != 0 ? 0.7 : 0.95;
               var24 = var7.field_1352 + Math.cos(var33) * var35;
               var28 = var7.field_1350 + Math.sin(var33) * var35;
               double var47 = var7.field_1351 + var8 * 0.85 + 0.25;
               double var10001 = Math.sin(var4 * 1.4) * 0.18;
               if (var3 != null) {
                  var47 += var10001;
                  var10001 = var39 != 0 ? Math.sin(var33 * 2.0) * 0.3 : 0.0;
               }

               var26 = var47 + var10001;
            }

            double var59;
            var10000 = (var59 = var4 - this.doubleVal5) == 0.0 ? 0 : (var59 < 0.0 ? -1 : 1);
         }

         label228: {
            label227:
            if (var10000 < 0) {
               class_1297 var48 = this.mcObj2;
               if (var3 != null) {
                  if (this.mcObj2 == null) {
                     break label227;
                  }

                  var48 = this.mcObj2;
               }

               var49 = ((var48.method_5805()) ? 1 : 0);
               if (var3 == null) {
                  break label228;
               }

               if (var49 != 0) {
                  var49 = 1;
                  break label228;
               }
            }

            var49 = 0;
         }

         var31 = (byte)((byte)(var49));
         if (var31 != 0) {
            class_243 var32 = this.mcObj2.method_30950(var2);
            var24 = var32.field_1352;
            var26 = var32.field_1351 + this.mcObj2.method_17682() * 0.7;
            var28 = var32.field_1350;
         }

         label215: {
            label214: {
               Companion var50 = this;
               if (var3 != null) {
                  if (this.mcObj1 != null) {
                     double var60;
                     var10000 = (var60 = this.mcObj1.method_1028(var24, var26, var28) - 256.0) == 0.0 ? 0 : (var60 < 0.0 ? -1 : 1);
                     if (var3 == null) {
                        break label215;
                     }

                     if (var10000 <= 0) {
                        break label214;
                     }
                  }

                  this.mcObj1 = new class_243(var24, var26, var28);
                  this.doubleVal1 = this.doubleVal2 = this.doubleVal3 = 0.0;
                  var50 = this;
               }

               var50.field16.clear();
            }

            var10000 = var31;
         }

         if (var3 != null) {
            var10000 = var10000 != 0 ? 120 : 34;
         }

         double var42 = var10000 * this.field6.fn718();
         double var34 = 2.0 * Math.sqrt(var42) * (1.1 - this.field5.fn718() * 0.75);
         this.doubleVal1 = this.doubleVal1 + ((var24 - this.mcObj1.field_1352) * var42 - this.doubleVal1 * var34) * var6;
         this.doubleVal2 = this.doubleVal2 + ((var26 - this.mcObj1.field_1351) * var42 - this.doubleVal2 * var34) * var6;
         this.doubleVal3 = this.doubleVal3 + ((var28 - this.mcObj1.field_1350) * var42 - this.doubleVal3 * var34) * var6;
         this.mcObj1 = this.mcObj1.method_1031(this.doubleVal1 * var6, this.doubleVal2 * var6, this.doubleVal3 * var6);
         var10000 = var31;
         label202:
         if (var3 != null) {
            if (var31 != 0) {
               var10000 = ((this.flag1) ? 1 : 0);
               if (var3 == null) {
                  break label202;
               }

               if (!this.flag1) {
                  double var61;
                  var10000 = (var61 = this.mcObj1.method_1028(var24, var26, var28) - 0.5) == 0.0 ? 0 : (var61 < 0.0 ? -1 : 1);
                  if (var3 == null) {
                     break label202;
                  }

                  if (var10000 < 0) {
                     this.flag1 = true;
                     this.fn1(12, 3.5);
                  }
               }
            }

            var10000 = var39;
         }

         label192: {
            label191: {
               if (var3 != null) {
                  if (var10000 == 0) {
                     break label191;
                  }

                  var53 = this.field17;
                  if (var3 == null) {
                     break label192;
                  }

                  float var62;
                  var10000 = (var62 = this.field17.nextFloat() - 0.4F) == 0.0F ? 0 : (var62 < 0.0F ? -1 : 1);
               }

               if (var10000 < 0) {
                  this.fn1(1, 1.5);
               }
            }

            CoreRecord8 var53_c = this.field16.peekLast();
         }

         label292: {
            label293: {
               label294: {
                  CoreRecord8 var36 = this.field16.peekLast();
                  CoreRecord8 var54 = var36;
                  if (var3 != null) {
                     if (var36 == null) {
                        break label294;
                     }

                     var54 = var36;
                  }

                  double var63;
                  var10000 = (
                           var63 = Math.abs(var54.doubleVal1() - this.mcObj1.field_1352)
                              + Math.abs(var36.doubleVal2() - this.mcObj1.field_1351)
                              + Math.abs(var36.doubleVal3() - this.mcObj1.field_1350)
                              - 0.03
                        )
                        == 0.0
                     ? 0
                     : (var63 < 0.0 ? -1 : 1);
                  if (var3 == null) {
                     break label293;
                  }

                  if (var10000 <= 0) {
                     var10000 = ((this.field16.isEmpty()) ? 1 : 0);
                     break label293;
                  }
               }

               this.field16.addLast(new CoreRecord8(this.mcObj1.field_1352, this.mcObj1.field_1351, this.mcObj1.field_1350, var4));
               var10000 = ((this.field16.isEmpty()) ? 1 : 0);
            }

            while (var10000 == 0) {
               double var64;
               var10000 = (var64 = var4 - this.field16.peekFirst().doubleVal4() - this.field12.fn718()) == 0.0 ? 0 : (var64 < 0.0 ? -1 : 1);
               if (var3 == null || var3 == null) {
                  break label292;
               }

               if (var10000 <= 0) {
                  break;
               }

               this.field16.pollFirst();
               if (var3 == null) {
                  break;
               }

               var10000 = ((this.field16.isEmpty()) ? 1 : 0);
            }

            var10000 = ((this.field13.fn705()) ? 1 : 0);
         }

         label152:
         if (var3 != null) {
            if (var10000 != 0) {
               float var65;
               var10000 = (var65 = this.field17.nextFloat() - 0.25F) == 0.0F ? 0 : (var65 < 0.0F ? -1 : 1);
               if (var3 == null) {
                  break label152;
               }

               if (var10000 < 0) {
                  CoreHelper104 var37 = new CoreHelper104();
                  var37.field1 = NetEnum2.field12;
                  var37.doubleVal1 = this.mcObj1.field_1352 + (this.field17.nextDouble() - 0.5) * this.field3.fn718();
                  var37.doubleVal2 = this.mcObj1.field_1351 - this.field3.fn718() * 0.3;
                  var37.doubleVal3 = this.mcObj1.field_1350 + (this.field17.nextDouble() - 0.5) * this.field3.fn718();
                  var37.doubleVal5 = -0.2;
                  var37.floatVal2 = 0.8F + this.field17.nextFloat() * 0.5F;
                  var37.floatVal3 = this.field3.fn718() * (0.15F + this.field17.nextFloat() * 0.15F);
                  var37.floatVal6 = this.field17.nextFloat();
                  this.list1.add(var37);
               }
            }

            var10000 = ((this.field14.fn705()) ? 1 : 0);
         }

         label144:
         if (var3 != null) {
            if (var10000 == 0) {
               var10000 = ((class_310.method_1551().field_1690.method_31044().method_31034()) ? 1 : 0);
               if (var3 == null) {
                  break label144;
               }

               if (var10000 != 0) {
                  var10000 = 0;
                  break label144;
               }
            }

            var10000 = 1;
         }

         int var43 = var10000;
         if (var43 != 0) {
            this.fn22((float)var4);
         }

         this.fn32(var6);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void fn1(int var1, double var2) {
      Module[] var10000 = Category.fn120();
      int var5 = 0;
      Module[] var4 = var10000;

      while (var5 < var1) {
         CoreHelper104 var6 = new CoreHelper104();
         if (var4 != null) {
            var6.field1 = var5 % 3 == 0 ? NetEnum2.field3 : NetEnum2.field12;
            var6.doubleVal1 = this.mcObj1.field_1352;
            var6.doubleVal2 = this.mcObj1.field_1351;
            var6.doubleVal3 = this.mcObj1.field_1350;
            double var7 = this.field17.nextDouble() * Math.PI * 2.0;
            double var9 = (this.field17.nextDouble() - 0.5) * Math.PI;
            var6.doubleVal4 = Math.cos(var7) * Math.cos(var9) * var2;
            var6.doubleVal5 = Math.sin(var9) * var2 + 1.0;
            var6.doubleVal6 = Math.sin(var7) * Math.cos(var9) * var2;
            var6.floatVal2 = 0.6F + this.field17.nextFloat() * 0.5F;
            var6.floatVal3 = this.field3.fn718() * (0.3F + this.field17.nextFloat() * 0.3F);
            var6.floatVal5 = (this.field17.nextFloat() - 0.5F) * 8.0F;
            var6.floatVal6 = this.field17.nextFloat();
            this.list1.add(var6);
            var5++;
            if (var4 != null) {
               continue;
            }
         } else if (var4 == null) {
            return;
         }
         break;
      }

      while (this.list1.size() > 300) {
         this.list1.remove(0);
         if (var4 == null) {
            return;
         }
      }
   }

   private void fn22(float var1) {
      int var28 = 0;
      Module[] var2;
      float var3;
      int var4;
      int var5;
      Companion var27;
      Module[] var10000 = Category.fn120();
      var3 = this.field3.fn718();
      var4 = this.field15.fn50(0.0F);
      var5 = UtilHelper3_2.fn1(var4, -1, 0.55F);
      var2 = var10000;
      var27 = this;
      label116:
      if (var2 != null) {
         if (this.field11.fn705()) {
            var27 = this;
            if (var2 == null) {
               break label116;
            }

            label112:
            if (this.field16.size() > 1) {
               int var6 = this.field16.size();
               double[] var7 = new double[var6];
               double[] var8 = new double[var6];
               double[] var9 = new double[var6];
               float[] var10 = new float[var6];
               int[] var11 = new int[var6];
               int var12 = 0;

               for (CoreRecord8 var14 : this.field16) {
                  float var15 = (float)var12 / (var6 - 1);
                  var7[var12] = var14.doubleVal1();
                  var8[var12] = var14.doubleVal2();
                  var9[var12] = var14.doubleVal3();
                  var10[var12] = var3 * (0.15F + 0.85F * var15);
                  var11[var12] = UtilHelper3_2.fn2(this.field15.fn50(var15 * 0.5F), var15 * var15 * 0.8F);
                  var12++;
                  if (var2 == null) {
                     break label112;
                  }

                  if (var2 == null) {
                     break;
                  }
               }

               WorldFxRenderer.fn1(var7, var8, var9, var6, var10, var11, NetEnum2.field1);
            }
         }

         var27 = this;
      }

      double var20;
      double var21;
      double var22;
      var20 = var27.mcObj1.field_1352;
      var21 = this.mcObj1.field_1351;
      var22 = this.mcObj1.field_1350;
      String var23 = this.field1.fn724();
      byte var24 = -1;
      var28 = (byte)((byte)(var23.hashCode()));
      label98:
      if (var2 != null) {
         switch (var28) {
            case 68778607:
               var28 = (byte)((var23.equals("Ghost")) ? 1 : 0);
               if (var2 == null) {
                  break label98;
               }

               if (var28 == 0) {
                  break;
               }

               var24 = 0;
               if (var2 != null) {
                  break;
               }
            case 67640757:
               var28 = (byte)((var23.equals("Fairy")) ? 1 : 0);
               if (var2 == null) {
                  break label98;
               }

               if (var28 == 0) {
                  break;
               }

               var24 = 1;
               if (var2 != null) {
                  break;
               }
            case -1582753002:
               var28 = (byte)((var23.equals("Crystal")) ? 1 : 0);
               if (var2 == null) {
                  break label98;
               }

               if (var28 == 0) {
                  break;
               }

               var24 = 2;
               if (var2 != null) {
                  break;
               }
            case 69599270:
               var28 = (byte)((var23.equals("Heart")) ? 1 : 0);
               if (var2 == null) {
                  break label98;
               }

               if (var28 == 0) {
                  break;
               }

               var24 = 3;
               if (var2 != null) {
                  break;
               }
            case 2404129:
               var28 = (byte)((var23.equals("Moon")) ? 1 : 0);
               if (var2 == null) {
                  break label98;
               }

               if (var28 == 0) {
                  break;
               }

               var24 = 4;
               if (var2 != null) {
                  break;
               }
            case 2587250:
               var28 = (byte)((var23.equals("Star")) ? 1 : 0);
               if (var2 == null) {
                  break label98;
               }

               if (var28 != 0) {
                  var24 = 5;
               }
         }

         var28 = var24;
      }

      if (var2 != null) {
         switch (var28) {
            case 0:
               WorldFxRenderer.fn2(NetEnum2.field1, var20, var21, var22, var3 * 2.6F, 0.0F, UtilHelper3_2.fn2(var4, 0.4F), true);
               WorldFxRenderer.fn2(
                  NetEnum2.field11, var20, var21, var22, var3 * 1.6F, (float)Math.sin(var1 * 2.5) * 0.15F, UtilHelper3_2.fn2(var5, 0.95F), true
               );
               if (var2 != null) {
                  return;
               }
            case 1:
               float var25 = 0.6F + 0.4F * Math.abs((float)Math.sin(var1 * 16.0F));
               WorldFxRenderer.fn2(NetEnum2.field1, var20, var21, var22, var3 * 3.0F, 0.0F, UtilHelper3_2.fn2(var4, 0.45F), true);
               WorldFxRenderer.fn2(
                  NetEnum2.field15, var20, var21, var22, var3 * 2.2F * var25, (float)Math.sin(var1 * 1.5) * 0.2F, UtilHelper3_2.fn2(var4, 0.9F), true
               );
               WorldFxRenderer.fn2(NetEnum2.field2, var20, var21, var22, var3 * 0.6F, 0.0F, -1, true);
               if (var2 != null) {
                  return;
               }
            case 2:
               Quaternionf var26 = new Quaternionf().rotateY(var1 * 1.8F).rotateX(0.35F);
               WorldFxRenderer.fn2(NetEnum2.field1, var20, var21, var22, var3 * 3.0F, 0.0F, UtilHelper3_2.fn2(var4, 0.4F), true);
               WorldFxRenderer.fn1(NetEnum1.CUBE, var20, var21, var22, var3 * 1.3F, var26, UtilHelper3_2.fn2(var4, 0.45F), var5, var3 * 0.08F);
               WorldFxRenderer.fn1(var20, var21 - var3 * 0.9, var22, var3 * 1.1F, var3 * 0.25F, UtilHelper3_2.fn2(var4, 0.6F), NetEnum2.field1, var1);
               if (var2 != null) {
                  return;
               }
            case 3:
               float var16 = 1.0F + 0.18F * (float)Math.pow(Math.max(0.0, Math.sin(var1 * 5.0F)), 8.0);
               WorldFxRenderer.fn2(NetEnum2.field1, var20, var21, var22, var3 * 2.8F * var16, 0.0F, UtilHelper3_2.fn2(var4, 0.45F), true);
               WorldFxRenderer.fn2(NetEnum2.field4, var20, var21, var22, var3 * 1.4F * var16, 0.0F, var5, true);
               if (var2 != null) {
                  return;
               }
            case 4:
               WorldFxRenderer.fn2(NetEnum2.field1, var20, var21, var22, var3 * 3.0F, 0.0F, UtilHelper3_2.fn2(var4, 0.4F), true);
               WorldFxRenderer.fn2(NetEnum2.field5, var20, var21, var22, var3 * 1.5F, (float)Math.sin(var1) * 0.2F, var5, true);
               if (var2 != null) {
                  return;
               }
            case 5:
               WorldFxRenderer.fn2(NetEnum2.field1, var20, var21, var22, var3 * 3.0F, 0.0F, UtilHelper3_2.fn2(var4, 0.45F), true);
               WorldFxRenderer.fn2(NetEnum2.field3, var20, var21, var22, var3 * 1.5F, var1 * 0.8F, var5, true);
               if (var2 != null) {
                  return;
               }
            default:
               WorldFxRenderer.fn2(NetEnum2.field1, var20, var21, var22, var3 * 3.2F, 0.0F, UtilHelper3_2.fn2(var4, 0.5F), true);
               WorldFxRenderer.fn2(NetEnum2.field2, var20, var21, var22, var3 * 1.1F, 0.0F, var5, true);
               var28 = 0;
         }
      }

      int var17 = var28;

      while (var17 < 3) {
         double var18 = var1 * 4.0F + var17 * 2.094;
         WorldFxRenderer.fn2(
            NetEnum2.field2,
            var20 + Math.cos(var18) * var3 * 0.9,
            var21 + Math.sin(var18 * 1.3) * var3 * 0.3,
            var22 + Math.sin(var18) * var3 * 0.9,
            var3 * 0.25F,
            0.0F,
            UtilHelper3_2.fn2(var5, 0.9F),
            true
         );
         var17++;
         if (var2 == null) {
            break;
         }
      }
   }

   private void fn32(float var1) {
      Module[] var10000 = Category.fn120();
      Iterator var3 = this.list1.iterator();
      Module[] var2 = var10000;

      while (var3.hasNext()) {
         label21: {
            CoreHelper104 var4 = (CoreHelper104)var3.next();
            int var6 = ((var4.fn1(var1, 1.2F, false)) ? 1 : 0);
            if (var2 != null) {
               if (var6 == 0) {
                  var3.remove();
                  if (var2 != null) {
                     break label21;
                  }
               }

               var6 = UtilHelper3_2.fn2(UtilHelper3_2.fn1(this.field15.fn50(var4.floatVal6), -1, 0.35F), var4.fn345());
            }

            int var5 = var6;
            WorldFxRenderer.fn2(var4.field1, var4.doubleVal1, var4.doubleVal2, var4.doubleVal3, var4.floatVal3, var4.floatVal4, var5, true);
         }

         if (var2 == null) {
            break;
         }
      }
   }
}
