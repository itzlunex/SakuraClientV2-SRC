package sakura.module;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import sakura.core.Category;
import sakura.core.CoreHelper104;
import sakura.core.CoreRecord9;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3_2;

public class Trails extends ModuleHelper44 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Mode", "Comet", "Comet", "Ribbon", "Line", "Sparkle", "Dual"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Length", 0.8, 0.2, 4.0, 0.1, "s"));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Width", 0.45, 0.1, 1.5, 0.05));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Height", 0.25, 0.0, 2.0, 0.05));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Opacity", 0.9, 0.1, 1.0, 0.05));
   private final EventHelper2 field6 = this.fn1(new EventHelper2("Other Players", false));
   private final EventHelper2 field7 = this.fn1(new EventHelper2("Show In First Person", false));
   private final ColorSetting field8 = this.fn1(new ColorSetting("Color", -4608513, true));
   private final EventHelper3 field9 = this.fn1(new EventHelper3("Sparkle Sprite", "Sparkles", "Sparkles", "Stars", "Hearts", "Petals", "Notes"));
   private final List<CoreHelper104> list1 = new ArrayList<>();
   private final Map<UUID, ArrayDeque<CoreRecord9>> map1 = new HashMap<>();

   public Trails() {
      super("Trails", "A neon trail behind the player", Category.field1, SubCategory.field26);
   }

   @Override
   public String fn84() {
      return this.field1.fn724();
   }

   @Override
   public void fn76() {
      this.map1.clear();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      int var17 = 0;
      int var21 = 0;
      Module[] var3 = Category.fn120();
      if (mcObj1.field_1687 != null) {
         double var4 = UtilHelper1.fn19();
         double var6 = this.field2.fn724();

         label195: {
            for (class_1657 var9 : mcObj1.field_1687.method_18456()) {
               if (var3 == null) {
                  break label195;
               }

               label214: {
                  int var10;
                  ArrayDeque<CoreRecord9> var11 = null;
                  net.minecraft.class_1297 var16;
                  label190: {
                     label203: {
                        var10 = var9 == mcObj1.field_1724 ? 1 : 0;
                        int var10000 = var10;
                        if (var3 != null) {
                           if (var10 != 0) {
                              break label203;
                           }

                           var10000 = ((this.field6.fn705()) ? 1 : 0);
                        }

                        if (var3 != null) {
                           if (var10000 == 0) {
                              break label214;
                           }

                           var10000 = ((var9.method_5767()) ? 1 : 0);
                        }

                        if (var3 != null) {
                           if (var10000 != 0) {
                              break label214;
                           }

                           var16 = var9;
                           if (var3 == null) {
                              break label190;
                           }

                           double var22;
                           var10000 = (var22 = var9.method_5858(mcObj1.field_1724) - 9216.0) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
                        }

                        if (var10000 > 0) {
                           break label214;
                        }
                     }

                     var11 = this.map1.computeIfAbsent(var9.method_5667(), var0 -> new ArrayDeque<>());
                  }
                  class_243 var12;
                  label205: {
                     label168: {
                        label167: {
                           CoreRecord9 var13;
                           label166: {
                              var12 = var9.method_30950(var2);
                              var13 = (CoreRecord9)var11.peekLast();
                              if (var3 != null) {
                                 if (var13 != null) {
                                    double var23;
                                    var17 = (var23 = fn1(var13, var12) - 4.0E-4) == 0.0 ? 0 : (var23 < 0.0 ? -1 : 1);
                                    if (var3 == null) {
                                       break label167;
                                    }

                                    if (var17 <= 0) {
                                       break label166;
                                    }
                                 }

                                 var11.addLast(new CoreRecord9(var12.field_1352, var12.field_1351, var12.field_1350, var4));
                              }

                              if (var3 != null) {
                                 var17 = ((var11.isEmpty()) ? 1 : 0);
                                 break label168;
                              }
                           }

                           double var24;
                           var17 = (var24 = var4 - var13.doubleVal4() - 0.03) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
                        }

                        if (var3 != null) {
                           if (var17 > 0) {
                              var11.addLast(new CoreRecord9(var12.field_1352, var12.field_1351, var12.field_1350, var4));
                           }

                           var17 = ((var11.isEmpty()) ? 1 : 0);
                        }
                     }

                     label153:
                     while (true) {
                        int var18;
                        if (var17 == 0) {
                           double var25;
                           var18 = (var25 = var4 - ((CoreRecord9)var11.peekFirst()).doubleVal4() - var6) == 0.0 ? 0 : (var25 < 0.0 ? -1 : 1);
                           if (var3 != null && var3 != null) {
                              if (var18 > 0) {
                                 var11.removeFirst();
                                 if (var3 != null) {
                                    var17 = ((var11.isEmpty()) ? 1 : 0);
                                    continue;
                                 }
                              }

                              var18 = var11.size();
                           }
                        } else {
                           var18 = var11.size();
                        }

                        while (true) {
                           if (var18 <= 300) {
                              break label153;
                           }

                           var11.removeFirst();
                           if (var3 == null) {
                              break label205;
                           }

                           if (var3 == null) {
                              break label153;
                           }

                           var18 = var11.size();
                        }
                     }

                     label131: {
                        int var20 = var10;
                        if (var3 != null) {
                           if (var10 == 0) {
                              break label131;
                           }

                           var20 = mcObj1.field_1690.method_31044().method_31034() ? 1 : 0;
                        }

                        if (var20 != 0) {
                           if (var3 == null) {
                              break label205;
                           }

                           if (!this.field7.fn705()) {
                              break label214;
                           }
                        }
                     }
                  }

                  String var14 = this.field1.fn724();
                  int var15 = -1;
                  var21 = (byte)((byte)(var14.hashCode()));
                  label98:
                  if (var3 != null) {
                     switch (var21) {
                        case -1847389962:
                           var21 = (byte)((var14.equals("Ribbon")) ? 1 : 0);
                           if (var3 == null) {
                              break label98;
                           }

                           if (var21 == 0) {
                              break;
                           }

                           var15 = 0;
                           if (var3 != null) {
                              break;
                           }
                        case 2368532:
                           var21 = (byte)((var14.equals("Line")) ? 1 : 0);
                           if (var3 == null) {
                              break label98;
                           }

                           if (var21 == 0) {
                              break;
                           }

                           var15 = 1;
                           if (var3 != null) {
                              break;
                           }
                        case -347056906:
                           var21 = (byte)((var14.equals("Sparkle")) ? 1 : 0);
                           if (var3 == null) {
                              break label98;
                           }

                           if (var21 == 0) {
                              break;
                           }

                           var15 = 2;
                           if (var3 != null) {
                              break;
                           }
                        case 2141340:
                           var21 = (byte)((var14.equals("Dual")) ? 1 : 0);
                           if (var3 == null) {
                              break label98;
                           }

                           if (var21 != 0) {
                              var15 = 3;
                           }
                     }

                     var21 = var15;
                  }

                  switch (var21) {
                     case 0:
                        this.fn1(var11, var4, var6, var9.method_17682());
                        if (var3 != null) {
                           break;
                        }
                     case 1:
                        this.fn2(var11, var4, var6, var9.method_17682());
                        if (var3 != null) {
                           break;
                        }
                     case 2:
                        this.fn1(var11, var12, var4, var6);
                        if (var3 != null) {
                           break;
                        }
                     case 3:
                        this.fn3(var11, var12, var4, var6);
                        this.fn2(var11, var12, var4, var6);
                        if (var3 != null) {
                           break;
                        }
                     default:
                        this.fn3(var11, var12, var4, var6);
                  }
               }

               if (var3 == null) {
                  break;
               }
            }

            this.map1.entrySet().removeIf(var0 -> var0.getValue().isEmpty());
         }

         this.fn74();
      }
   }

   private void fn1(ArrayDeque<CoreRecord9> var1, class_243 var2, double var3, double var5) {
      int var15 = 0;
      Module[] var10000 = Category.fn120();
      CoreRecord9 var8 = (CoreRecord9)var1.peekLast();
      Module[] var7 = var10000;
      double var9 = var8 == null ? 1.0 : Math.hypot(var2.field_1352 - var8.doubleVal1(), var2.field_1350 - var8.doubleVal3());
      if (!(var9 < 0.02)) {
         String var12 = this.field9.fn724();
         byte var13 = -1;
         var15 = (byte)((byte)(var12.hashCode()));
         label49:
         if (var7 != null) {
            switch (var15) {
               case 80204865:
                  var15 = (byte)((var12.equals("Stars")) ? 1 : 0);
                  if (var7 == null) {
                     break label49;
                  }

                  if (var15 == 0) {
                     break;
                  }

                  var13 = 0;
                  if (var7 != null) {
                     break;
                  }
               case -2137389811:
                  var15 = (byte)((var12.equals("Hearts")) ? 1 : 0);
                  if (var7 == null) {
                     break label49;
                  }

                  if (var15 == 0) {
                     break;
                  }

                  var13 = 1;
                  if (var7 != null) {
                     break;
                  }
               case -1907807159:
                  var15 = (byte)((var12.equals("Petals")) ? 1 : 0);
                  if (var7 == null) {
                     break label49;
                  }

                  if (var15 == 0) {
                     break;
                  }

                  var13 = 2;
                  if (var7 != null) {
                     break;
                  }
               case 75456161:
                  var15 = (byte)((var12.equals("Notes")) ? 1 : 0);
                  if (var7 == null) {
                     break label49;
                  }

                  if (var15 != 0) {
                     var13 = 3;
                  }
            }

            var15 = var13;
         }
         NetEnum2 var11 = switch (var15) {
            case 0 -> NetEnum2.field3;
            case 1 -> NetEnum2.field4;
            case 2 -> NetEnum2.field8;
            case 3 -> NetEnum2.field5;
            default -> NetEnum2.field12;
         };
         CoreHelper104 var14 = new CoreHelper104();
         var14.field1 = var11;
         var14.doubleVal1 = var2.field_1352 + (Math.random() - 0.5) * 0.2;
         var14.doubleVal2 = var2.field_1351 + this.field4.fn724() + (Math.random() - 0.5) * 0.2;
         var14.doubleVal3 = var2.field_1350 + (Math.random() - 0.5) * 0.2;
         var14.doubleVal5 = 0.3 + Math.random() * 0.4;
         var14.doubleVal4 = (Math.random() - 0.5) * 0.3;
         var14.doubleVal6 = (Math.random() - 0.5) * 0.3;
         var14.floatVal2 = (float)Math.min(2.0, var5);
         var14.floatVal3 = this.field3.fn718() * (0.3F + (float)Math.random() * 0.3F);
         var14.floatVal5 = (float)(Math.random() - 0.5) * 6.0F;
         var14.floatVal6 = (float)Math.random();
         this.list1.add(var14);

         while (this.list1.size() > 400) {
            this.list1.remove(0);
            if (var7 == null) {
               break;
            }
         }
      }
   }

   private void fn74() {
      Module[] var10000 = Category.fn120();
      float var2 = UtilHelper1.fn18();
      Module[] var1 = var10000;
      Iterator var3 = this.list1.iterator();

      while (var3.hasNext()) {
         label21: {
            CoreHelper104 var4 = (CoreHelper104)var3.next();
            int var6 = ((var4.fn1(var2, -0.4F, false)) ? 1 : 0);
            if (var1 != null) {
               if (var6 == 0) {
                  var3.remove();
                  if (var1 != null) {
                     break label21;
                  }
               }

               var6 = UtilHelper3_2.fn2(UtilHelper3_2.fn1(this.field8.fn50(var4.floatVal6), -1, 0.35F), var4.fn345() * this.field5.fn718());
            }

            int var5 = var6;
            WorldFxRenderer.fn2(var4.field1, var4.doubleVal1, var4.doubleVal2, var4.doubleVal3, var4.floatVal3, var4.floatVal4, var5, true);
         }

         if (var1 == null) {
            break;
         }
      }
   }

   private static double fn1(CoreRecord9 var0, class_243 var1) {
      double var2 = var0.doubleVal1() - var1.field_1352;
      double var4 = var0.doubleVal2() - var1.field_1351;
      double var6 = var0.doubleVal3() - var1.field_1350;
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   private void fn2(ArrayDeque<CoreRecord9> var1, class_243 var2, double var3, double var5) {
      Module[] var10000 = Category.fn120();
      int var8 = var1.size() + 1;
      Module[] var7 = var10000;
      int var21 = var8;
      if (var7 != null) {
         if (var8 < 3) {
            return;
         }

         var21 = var8;
      }

      double[] var9 = new double[var21];
      double[] var10 = new double[var8];
      double[] var11 = new double[var8];
      float[] var12 = new float[var8];
      int[] var13 = new int[var8];
      int var14 = 0;
      float var15 = this.field3.fn718() * 0.4F;
      double var16 = this.field4.fn724() + 0.35;

      label22: {
         for (CoreRecord9 var19 : var1) {
            float var20 = Math.max(0.0F, 1.0F - (float)((var3 - var19.doubleVal4()) / var5));
            var9[var14] = var19.doubleVal1();
            var10[var14] = var19.doubleVal2() + var16;
            var11[var14] = var19.doubleVal3();
            var12[var14] = var15 * (0.2F + 0.8F * var20);
            var13[var14] = UtilHelper3_2.fn2(this.field8.fn50(0.5F + (1.0F - var20) * 0.3F), this.field5.fn718() * var20);
            var14++;
            if (var7 == null) {
               break label22;
            }

            if (var7 == null) {
               break;
            }
         }

         var9[var14] = var2.field_1352;
         var10[var14] = var2.field_1351 + var16;
         var11[var14] = var2.field_1350;
         var12[var14] = var15;
         var13[var14] = UtilHelper3_2.fn2(this.field8.fn50(0.5F), this.field5.fn718());
      }

      WorldFxRenderer.fn1(var9, var10, var11, var8, var12, var13, NetEnum2.field2);
   }

   private void fn3(ArrayDeque<CoreRecord9> var1, class_243 var2, double var3, double var5) {
      Module[] var10000 = Category.fn120();
      int var8 = var1.size() + 1;
      Module[] var7 = var10000;
      int var24 = var8;
      if (var7 != null) {
         if (var8 < 3) {
            return;
         }

         var24 = var8;
      }

      double[] var9 = new double[var24];
      double[] var10 = new double[var8];
      double[] var11 = new double[var8];
      float[] var12 = new float[var8];
      float[] var13 = new float[var8];
      int[] var14 = new int[var8];
      int[] var15 = new int[var8];
      int var16 = 0;
      float var17 = this.field3.fn718();
      float var18 = this.field5.fn718();
      double var19 = this.field4.fn724();

      label22: {
         for (CoreRecord9 var22 : var1) {
            float var23 = Math.max(0.0F, 1.0F - (float)((var3 - var22.doubleVal4()) / var5));
            this.fn1(
               var16, var22.doubleVal1(), var22.doubleVal2() + var19, var22.doubleVal3(), var23, var17, var18, var9, var10, var11, var12, var13, var14, var15
            );
            var16++;
            if (var7 == null) {
               break label22;
            }

            if (var7 == null) {
               break;
            }
         }

         this.fn1(var16, var2.field_1352, var2.field_1351 + var19, var2.field_1350, 1.0F, var17, var18, var9, var10, var11, var12, var13, var14, var15);
         WorldFxRenderer.fn1(var9, var10, var11, var8, var12, var14, NetEnum2.field1);
         WorldFxRenderer.fn1(var9, var10, var11, var8, var13, var15, NetEnum2.field2);
      }

      WorldFxRenderer.fn2(
         NetEnum2.field1,
         var2.field_1352,
         var2.field_1351 + var19,
         var2.field_1350,
         var17 * 2.4F,
         0.0F,
         UtilHelper3_2.fn2(this.field8.fn50(0.0F), 0.55F * var18),
         true
      );
   }

   private void fn1(
      int var1,
      double var2,
      double var4,
      double var6,
      float var8,
      float var9,
      float var10,
      double[] var11,
      double[] var12,
      double[] var13,
      float[] var14,
      float[] var15,
      int[] var16,
      int[] var17
   ) {
      var11[var1] = var2;
      var12[var1] = var4;
      var13[var1] = var6;
      float var18 = (float)Math.pow(var8, 0.7);
      int var19 = this.field8.fn50((1.0F - var8) * 0.5F);
      var14[var1] = var9 * 2.2F * (0.25F + 0.75F * var18);
      var15[var1] = var9 * (0.2F + 0.8F * var18);
      var16[var1] = UtilHelper3_2.fn2(var19, var10 * 0.75F * var8);
      var17[var1] = UtilHelper3_2.fn2(UtilHelper3_2.fn1(var19, -1, 0.55F), var10 * var8);
   }

   private void fn1(ArrayDeque<CoreRecord9> var1, double var2, double var4, float var6) {
      Module[] var7 = Category.fn120();
      if (var1.size() >= 2) {
         float var8 = this.field5.fn718() * 0.6F;
         double var9 = Math.min(Math.max(0.3, this.field4.fn724() * 4.0), (double)var6);
         Iterator var11 = var1.iterator();
         CoreRecord9 var12 = (CoreRecord9)var11.next();

         while (var11.hasNext()) {
            CoreRecord9 var13 = (CoreRecord9)var11.next();
            float var14 = Math.max(0.0F, 1.0F - (float)((var2 - var12.doubleVal4()) / var4));
            float var15 = Math.max(0.0F, 1.0F - (float)((var2 - var13.doubleVal4()) / var4));
            int var16 = this.field8.fn50(var14 * 0.6F);
            int var17 = this.field8.fn50(var15 * 0.6F);
            WorldFxRenderer.fn1(
               var12.doubleVal1(),
               var12.doubleVal2() + 0.02,
               var12.doubleVal3(),
               UtilHelper3_2.fn2(var16, var14 * var8),
               var13.doubleVal1(),
               var13.doubleVal2() + 0.02,
               var13.doubleVal3(),
               UtilHelper3_2.fn2(var17, var15 * var8),
               var13.doubleVal1(),
               var13.doubleVal2() + var9,
               var13.doubleVal3(),
               UtilHelper3_2.fn2(var17, var15 * var8 * 0.1F),
               var12.doubleVal1(),
               var12.doubleVal2() + var9,
               var12.doubleVal3(),
               UtilHelper3_2.fn2(var16, var14 * var8 * 0.1F),
               true
            );
            var12 = var13;
            if (var7 == null) {
               break;
            }
         }
      }
   }

   private void fn2(ArrayDeque<CoreRecord9> var1, double var2, double var4, float var6) {
      Module[] var10000 = Category.fn120();
      int var8 = var1.size();
      Module[] var7 = var10000;
      int var18 = var8;
      if (var7 != null) {
         if (var8 < 2) {
            return;
         }

         var18 = var8;
      }

      double[] var9 = new double[var18];
      double[] var10 = new double[var8];
      double[] var11 = new double[var8];
      float[] var12 = new float[var8];
      int[] var13 = new int[var8];
      int var14 = 0;

      for (CoreRecord9 var16 : var1) {
         float var17 = Math.max(0.0F, 1.0F - (float)((var2 - var16.doubleVal4()) / var4));
         var9[var14] = var16.doubleVal1();
         var10[var14] = var16.doubleVal2() + var6 * 0.5;
         var11[var14] = var16.doubleVal3();
         var12[var14] = this.field3.fn718() * 0.35F;
         var13[var14] = UtilHelper3_2.fn2(this.field8.fn50(var17 * 0.5F), var17 * this.field5.fn718());
         var14++;
         if (var7 == null) {
            return;
         }

         if (var7 == null) {
            break;
         }
      }

      WorldFxRenderer.fn1(var9, var10, var11, var8, var12, var13, NetEnum2.field2);
   }
}
