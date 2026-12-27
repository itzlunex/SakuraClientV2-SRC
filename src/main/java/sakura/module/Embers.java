package sakura.module;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_2246;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3481;
import net.minecraft.class_3486;
import net.minecraft.class_2338.class_2339;
import sakura.core.Category;
import sakura.core.CoreHelper96;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.math.SakuraBootstrap;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3;
import sakura.util.UtilHelper3_2;

public class Embers extends ModuleHelper36 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Sources", "Heat & Light", "Lava & Fire", "Heat & Light", "Only Lava"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Radius", 12.0, 4.0, 24.0, 1.0));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Min Light", 8.0, 1.0, 15.0, 1.0));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Ember Rate", 1.0, 0.1, 4.0, 0.1, "x"));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Rise Speed", 1.0, 0.2, 3.0, 0.1, "x"));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Ember Life", 2.0, 0.5, 5.0, 0.1, "s"));
   private final NumberSetting field7 = this.fn1(new NumberSetting("Ember Size", 1.0, 0.3, 3.0, 0.05, "x"));
   private final EventHelper2 field8 = this.fn1(new EventHelper2("Source Glow", true));
   private final EventHelper2 field9 = this.fn1(new EventHelper2("Flicker", true));
   private final EventHelper2 field10 = this.fn1(new EventHelper2("Falling Ash", false));
   private final EventHelper2 field11 = this.fn1(new EventHelper2("Swirl", true));
   private final EventHelper3 field12 = this.fn1(new EventHelper3("Colors", "Fire", "Fire", "Soul", "Theme", "Custom"));
   private final ColorSetting field13 = this.fn1(new ColorSetting("Color", -34262, false));
   private double[] arr1 = new double[0];
   private int intVal1;
   private int intVal2 = Integer.MIN_VALUE;
   private int intVal3;
   private int intVal4;
   private int intVal5;
   private long longVal1 = -1L;
   private final List<CoreHelper96> list1 = new ArrayList<>();
   private final Random field14 = new Random();
   private static long[] arr2;
   private static Integer[] arr3;

   public Embers() {
      super("Embers", "Sparks and embers rising above heat sources", Category.field2, SubCategory.field25);
      this.field13.fn1(() -> this.field12.fn98("Custom"));
      this.field3.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field1.fn98("Only Lava");
         if (var1 != null) {
            var10000 = !var10000;
         }

         return var10000;
      });
   }

   @Override
   public void fn76() {
      this.intVal2 = Integer.MIN_VALUE;
      this.intVal1 = 0;
      this.list1.clear();
   }

   private void fn17(int var1) {
      boolean var28 = false;
      double[] var30 = null;
      Module[] var2;
      int var3;
      int var4;
      int var5;
      int var23;
      Module[] var10000 = Category.fn120();
      var3 = mcObj1.field_1724.method_31477();
      var4 = mcObj1.field_1724.method_31478();
      var2 = var10000;
      var5 = mcObj1.field_1724.method_31479();
      long var6 = mcObj1.field_1687.method_75260();
      var23 = var3;
      label192:
      if (var2 != null) {
         if (var3 == this.intVal2) {
            var23 = var4;
            if (var2 == null) {
               break label192;
            }

            if (var4 == this.intVal3) {
               var23 = var5;
               if (var2 == null) {
                  break label192;
               }

               if (var5 == this.intVal4) {
                  var23 = var1;
                  if (var2 == null) {
                     break label192;
                  }

                  if (var1 == this.intVal5) {
                     long var33;
                     var23 = (var33 = var6 - this.longVal1 - 15L) == 0L ? 0 : (var33 < 0L ? -1 : 1);
                     if (var2 == null) {
                        break label192;
                     }

                     if (var23 < 0) {
                        return;
                     }
                  }
               }
            }
         }

         this.intVal2 = var3;
         this.intVal3 = var4;
         this.intVal4 = var5;
         this.intVal5 = var1;
         this.longVal1 = var6;
         var23 = fn4(26279, 680373173017732585L);
      }

      int var8 = var23;
      var23 = this.arr1.length;
      int var10001 = var8 * 4;
      if (var2 != null) {
         if (var23 < var10001) {
            this.arr1 = new double[var8 * 4];
         }

         this.intVal1 = 0;
         var23 = var1;
         var10001 = 8;
      }

      int var9 = Math.min(var23, var10001);
      int var10 = this.field3.fn719();
      byte var11 = (byte)((this.field1.fn98("Lava & Fire")) ? 1 : 0);
      byte var12 = (byte)((this.field1.fn98("Only Lava")) ? 1 : 0);
      class_2339 var13 = new class_2339();
      int var14 = -var1;

      do {
         var23 = var14;
         var10001 = var1;

         label171:
         while (true) {
            if (var23 > var10001) {
               return;
            }

            int var15 = -var1;

            while (true) {
               var23 = var15;

               label166:
               while (true) {
                  if (var23 > var1) {
                     break label171;
                  }

                  var23 = var14 * var14 + var15 * var15;
                  if (var2 != null) {
                     var10001 = var1 * var1;
                     if (var2 == null) {
                        continue label171;
                     }

                     if (var23 > var10001) {
                        break;
                     }

                     var23 = -var9;
                  }

                  int var16 = var23;

                  while (true) {
                     if (var16 > var9) {
                        break label166;
                     }

                     var13.method_10103(var3 + var14, var4 + var16, var5 + var15);
                     class_2680 var17 = mcObj1.field_1687.method_8320(var13);
                     byte var18 = (byte)((mcObj1.field_1687.method_8316(var13).method_15767(class_3486.field_15518)) ? 1 : 0);
                     var23 = var18;
                     if (var2 == null) {
                        break;
                     }

                     label202: {
                        float var19;
                        label203: {
                           if (var2 != null) {
                              if (var18 != 0) {
                                 var19 = 1.0F;
                                 if (var2 != null) {
                                    break label203;
                                 }
                              }

                              var23 = var12;
                           }

                           if (var2 != null) {
                              if (var23 != 0 && var2 != null) {
                                 break label202;
                              }

                              var23 = var17.method_26213();
                           }

                           int var20 = var23;
                           var23 = var11;
                           if (var2 != null) {
                              if (var11 != 0) {
                                 var28 = var17.method_26164(class_3481.field_21952);
                                 label148:
                                 if (var2 != null) {
                                    if (!var28) {
                                       var28 = var17.method_27852(class_2246.field_17350);
                                       if (var2 == null) {
                                          break label148;
                                       }

                                       if (!var28) {
                                          var28 = var17.method_27852(class_2246.field_23860);
                                          if (var2 == null) {
                                             break label148;
                                          }

                                          if (!var28) {
                                             var28 = var17.method_27852(class_2246.field_10092);
                                             if (var2 == null) {
                                                break label148;
                                             }

                                             if (!var28) {
                                                var28 = false;
                                                break label148;
                                             }
                                          }
                                       }
                                    }

                                    var28 = true;
                                 }

                                 boolean var21 = var28;
                                 if (!var21 && var2 != null) {
                                    break label202;
                                 }

                                 var19 = 1.0F;
                                 if (var2 != null) {
                                    break label203;
                                 }
                              }

                              var23 = var20;
                           }

                           if (var2 != null) {
                              if (var23 < var10 && var2 != null) {
                                 break label202;
                              }

                              var23 = var20;
                           }

                           var19 = var23 / 15.0F;
                        }

                        var23 = ((mcObj1.field_1687.method_8320(var13.method_10084()).method_26216()) ? 1 : 0);
                        if (var2 != null) {
                           if (var23 != 0) {
                              break label202;
                           }

                           var23 = this.intVal1 * 4;
                        }

                        int var22;
                        double var10002;
                        double var10003;
                        label112: {
                           var22 = var23;
                           if (var2 != null) {
                              if (var22 + 4 > this.arr1.length) {
                                 return;
                              }

                              var30 = this.arr1;
                              var10001 = var22;
                              var10002 = var3 + var14;
                              var10003 = 0.5;
                              if (var2 == null) {
                                 break label112;
                              }

                              this.arr1[var22] = var10002 + 0.5;
                           }

                           var30 = this.arr1;
                           var10001 = var22 + 1;
                           var10002 = var4 + var16;
                           var10003 = var18 != 0 ? 0.9 : 1.0;
                        }

                        var30[var10001] = var10002 + var10003;
                        this.arr1[var22 + 2] = var5 + var15 + 0.5;
                        this.arr1[var22 + 3] = var19;
                        this.intVal1++;
                     }

                     var16++;
                     if (var2 == null) {
                        break label166;
                     }
                  }
               }

               var15++;
               if (var2 == null) {
                  break label171;
               }
            }
         }

         var14++;
      } while (var2 != null);
   }

   private int fn19(float var1) {
      Module[] var2 = Category.fn120();
      int var10000 = ((UtilHelper3.fn28()) ? 1 : 0);
      if (var2 != null) {
         if (var10000 == 0) {
            String var3 = this.field12.fn724();
            byte var4 = -1;
            var10000 = var3.hashCode();
            label51:
            if (var2 != null) {
               switch (var10000) {
                  case 2583059:
                     var10000 = ((var3.equals("Soul")) ? 1 : 0);
                     if (var2 == null) {
                        break label51;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var4 = 0;
                     if (var2 != null) {
                        break;
                     }
                  case 80774569:
                     var10000 = ((var3.equals("Theme")) ? 1 : 0);
                     if (var2 == null) {
                        break label51;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var4 = 1;
                     if (var2 != null) {
                        break;
                     }
                  case 2029746065:
                     var10000 = ((var3.equals("Custom")) ? 1 : 0);
                     if (var2 == null) {
                        break label51;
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
                     return UtilHelper3_2.fn1(-9441025, -13722113, var1);
                  case 1:
                     return SakuraBootstrap.fn625().fn648();
                  case 2:
                     return this.field13.fn722();
                  default:
                     var10000 = -8090;
               }
            }

            return UtilHelper3_2.fn1(var10000, -50670, var1);
         }

         var10000 = UtilHelper3.fn4(var1);
      }

      return var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      Embers var33 = null;
      float var32 = 0.0F;
      CoreHelper96 var35 = null;
      Module[] var3 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var3 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      if (var10000.field_1687 != null) {
         this.fn17(this.field2.fn719());
         double var4 = UtilHelper1.fn19();
         float var6 = UtilHelper1.fn18();
         double var7 = mcObj1.field_1724.method_23317();
         double var9 = mcObj1.field_1724.method_23321();
         double var11 = 3.0 * this.field4.fn718() * var6;
         int var13 = 0;

         label141: {
            while (true) {
               if (var13 < this.intVal1) {
                  int var14 = var13 * 4;
                  double var15 = this.arr1[var14];
                  double var17 = this.arr1[var14 + 1];
                  double var19 = this.arr1[var14 + 2];
                  float var21 = (float)this.arr1[var14 + 3];
                  float var22 = (float)Math.hypot(var15 - var7, var19 - var9);
                  float var23 = Math.max(0.0F, 1.0F - var22 / (this.field2.fn718() + 1.0F));
                  var32 = ((this.field8.fn705()) ? 1.0F : 0.0F);
                  if (var3 == null) {
                     break;
                  }

                  label144: {
                     if (var3 != null) {
                        if (var32 == 0) {
                           break label144;
                        }

                        float var37;
                        var32 = (var37 = var23 - 0.05F) == 0.0F ? 0 : (var37 < 0.0F ? -1 : 1);
                     }

                     if (var3 != null) {
                        if (var32 <= 0) {
                           break label144;
                        }

                        var32 = ((this.field9.fn705()) ? 1.0F : 0.0F);
                     }

                     float var24 = var32 != 0 ? 0.75F + 0.25F * (float)Math.sin(var4 * 12.0 + var13) : 1.0F;
                     WorldFxRenderer.fn2(
                        NetEnum2.field1,
                        var15,
                        var17 + 0.05,
                        var19,
                        1.1F * this.field7.fn718() * var21,
                        0.0F,
                        UtilHelper3_2.fn2(this.fn19(0.2F), 0.35F * var23 * var24),
                        true
                     );
                  }

                  double var31 = var11 * var21 * var23;
                  if (var3 != null) {
                     if (this.field14.nextDouble() < var31) {
                        this.fn1(var15, var17, var19, var21);
                     }

                     var13++;
                  }

                  if (var3 != null) {
                     continue;
                  }
               }

               var33 = this;
               if (var3 == null) {
                  break label141;
               }

               var32 = ((this.field10.fn705()) ? 1.0F : 0.0F);
               break;
            }

            if (var32 != 0) {
               var33 = this;
               if (var3 == null) {
                  break label141;
               }

               if (this.field14.nextFloat() < var6 * 6.0F * this.field4.fn718()) {
                  CoreHelper96 var26 = new CoreHelper96();
                  var26.flag1 = true;
                  var26.doubleVal1 = var7 + (this.field14.nextDouble() - 0.5) * this.field2.fn718();
                  var26.doubleVal2 = mcObj1.field_1724.method_23318() + 5.0 + this.field14.nextDouble() * 3.0;
                  var26.doubleVal3 = var9 + (this.field14.nextDouble() - 0.5) * this.field2.fn718();
                  var26.doubleVal5 = -0.5 - this.field14.nextDouble() * 0.5;
                  var26.floatVal2 = 4.0F;
                  var26.floatVal3 = 0.05F + this.field14.nextFloat() * 0.05F;
                  var26.intVal1 = -10858424;
                  this.list1.add(var26);
               }
            }

            var33 = this;
         }

         Iterator var27 = var33.list1.iterator();

         while (var27.hasNext()) {
            CoreHelper96 var28 = (CoreHelper96)var27.next();
            if (var3 != null) {
               label146: {
                  label147: {
                     boolean var34 = var28.fn1(var6, var28.flag1 ? -0.2F : -0.4F, false);
                     if (var3 != null) {
                        if (!var34) {
                           var27.remove();
                           if (var3 != null) {
                              break label146;
                           }
                        }

                        var35 = var28;
                        if (var3 == null) {
                           break label147;
                        }

                        var34 = var28.flag1;
                     }

                     if (!var34 && this.field11.fn705()) {
                        var28.doubleVal4 = var28.doubleVal4 + Math.sin(var28.floatVal1 * 4.0F + var28.floatVal6 * 6.0F) * var6 * 0.5;
                        var28.doubleVal6 = var28.doubleVal6 + Math.cos(var28.floatVal1 * 3.5 + var28.floatVal6 * 6.0F) * var6 * 0.5;
                     }

                     var35 = var28;
                  }

                  float var29 = var35.fn345();
                  int var36 = ((var28.flag1) ? 1 : 0);
                  if (var3 != null) {
                     if (var28.flag1) {
                        WorldFxRenderer.fn2(
                           NetEnum2.field8,
                           var28.doubleVal1,
                           var28.doubleVal2,
                           var28.doubleVal3,
                           var28.floatVal3,
                           var28.floatVal1 * 3.0F,
                           UtilHelper3_2.fn2(var28.intVal1, var29 * 0.8F),
                           false
                        );
                        if (var3 != null) {
                           break label146;
                        }
                     }

                     var36 = UtilHelper3_2.fn1(var28.intVal1, -12969462, var28.floatVal1 / var28.floatVal2);
                  }

                  int var16 = var36;
                  float var30 = this.field9.fn705() ? 0.6F + 0.4F * (float)Math.sin(var28.floatVal1 * 20.0F + var28.floatVal6 * 30.0F) : 1.0F;
                  WorldFxRenderer.fn2(
                     NetEnum2.field1,
                     var28.doubleVal1,
                     var28.doubleVal2,
                     var28.doubleVal3,
                     var28.floatVal3 * 2.4F,
                     0.0F,
                     UtilHelper3_2.fn2(var16, var29 * 0.5F * var30),
                     true
                  );
                  WorldFxRenderer.fn2(
                     NetEnum2.field2,
                     var28.doubleVal1,
                     var28.doubleVal2,
                     var28.doubleVal3,
                     var28.floatVal3 * 0.7F,
                     0.0F,
                     UtilHelper3_2.fn2(UtilHelper3_2.fn1(var16, -1, 0.4F), var29 * var30),
                     true
                  );
               }

               if (var3 == null) {
                  break;
               }
            } else {
               if (var3 == null) {
                  return;
               }
               break;
            }
         }

         while (this.list1.size() > Math.min(500, Performance.fn118())) {
            this.list1.remove(0);
            if (var3 == null) {
               return;
            }
         }
      }
   }

   private void fn1(double var1, double var3, double var5, float var7) {
      CoreHelper96 var8 = new CoreHelper96();
      var8.doubleVal1 = var1 + (this.field14.nextDouble() - 0.5) * 0.6;
      var8.doubleVal2 = var3;
      var8.doubleVal3 = var5 + (this.field14.nextDouble() - 0.5) * 0.6;
      var8.doubleVal4 = (this.field14.nextDouble() - 0.5) * 0.4;
      var8.doubleVal6 = (this.field14.nextDouble() - 0.5) * 0.4;
      var8.doubleVal5 = (1.2 + this.field14.nextDouble() * 1.6) * this.field5.fn718() * var7;
      var8.floatVal2 = this.field6.fn718() * (0.7F + this.field14.nextFloat() * 0.6F);
      var8.floatVal3 = (0.07F + this.field14.nextFloat() * 0.07F) * this.field7.fn718();
      var8.floatVal6 = this.field14.nextFloat();
      var8.intVal1 = this.fn19(this.field14.nextFloat() * 0.5F);
      this.list1.add(var8);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      long[] IlIIllIlIIllIllIIl = null;
      String[] IlIllllIlIllIllllI = null;
      char[] var43 = null;
      String[] var21 = new String[29];
      int var19 = 0;
      String var18 = "cÊÂÄ\u000b\u009aí²-c¯ÛÃ\u0084Ö\r\u0005Ä\u001bq×/\u0004×}T2\t\r\u001a9%Kß\u009fÚm\u0007\u0005O¾¥Â\u008c\u0097\u0006\u001aâmÄ\u009dÎ\n8\u008f>lWv\r\u0000\bÿ\u0004\u001dÑ½h+ÙÇ1H\u00ad' \nü: g<ô°pþ®\u001dù_\u0080*azkhüÇÊ2Dªí[BPQÞw\u0002\u0004®\t°Ï\u008e\u009f½\u0088A0¶\u0006\u009eS\u000es0µ\u000b\"^¥[\u0081a\u0087\u001a\u000fí|\u0006t\u0087\u0084ãO\u008a\u0004_mõÿ\nl_PòûÖ£\u0005\u0085Ó\u0005$î\u0086\u008aU\f[-\u0019¤ã)Ë\u0019\u0086Ó@(\n'=9¾Ö_\u0007<>ý\u0006wfû\u009dA#\u0006D\u0016\u0082Ñ\u008fÌ\u000bÇMæåÉ\u0084¥\u008cN\u0003ã\u000b§aD±\u00adØ%\nÜD&\u0005V\u008aß\u0000Å\fbÖ>Û\u0007ÆWä\u0015l2ß\u0007\u008d³\u0004H\u0002\u0002\u0087\ná\u0097áëÍõza^_";
      int var20 = "cÊÂÄ\u000b\u009aí²-c¯ÛÃ\u0084Ö\r\u0005Ä\u001bq×/\u0004×}T2\t\r\u001a9%Kß\u009fÚm\u0007\u0005O¾¥Â\u008c\u0097\u0006\u001aâmÄ\u009dÎ\n8\u008f>lWv\r\u0000\bÿ\u0004\u001dÑ½h+ÙÇ1H\u00ad' \nü: g<ô°pþ®\u001dù_\u0080*azkhüÇÊ2Dªí[BPQÞw\u0002\u0004®\t°Ï\u008e\u009f½\u0088A0¶\u0006\u009eS\u000es0µ\u000b\"^¥[\u0081a\u0087\u001a\u000fí|\u0006t\u0087\u0084ãO\u008a\u0004_mõÿ\nl_PòûÖ£\u0005\u0085Ó\u0005$î\u0086\u008aU\f[-\u0019¤ã)Ë\u0019\u0086Ó@(\n'=9¾Ö_\u0007<>ý\u0006wfû\u009dA#\u0006D\u0016\u0082Ñ\u008fÌ\u000bÇMæåÉ\u0084¥\u008cN\u0003ã\u000b§aD±\u00adØ%\nÜD&\u0005V\u008aß\u0000Å\fbÖ>Û\u0007ÆWä\u0015l2ß\u0007\u008d³\u0004H\u0002\u0002\u0087\ná\u0097áëÍõza^_"
         .length();
      char var17 = 4;
      int var25 = -1;

      label79:
      while (true) {
         int var10000 = 27;
         String var10001 = var18.substring(++var25, var25 + var17);
         byte var10002 = -1;

         while (true) {
            label74: {
               char[] var49 = var10001.toCharArray();
               int var10004 = var49.length;
               int var22 = 0;
               int var52 = var10000;
               var43 = var49;
               int var32 = var10004;
               int var60;
               char[] var67;
               int var10006;
               if (var10004 <= 1) {
                  var67 = var49;
                  var60 = var10000;
                  var10006 = var22;
               } else {
                  var52 = var10000;
                  var32 = var10004;
                  if (var10004 <= var22) {
                     break label74;
                  }

                  var67 = var49;
                  var60 = var10000;
                  var10006 = var22;
               }

               while (true) {
                  var67[var10006] = (char)(var67[var10006] ^ var60 ^ switch (var22 % 7) {
                     case 0 -> 105;
                     case 1 -> 103;
                     case 2 -> 7;
                     case 3 -> 40;
                     case 4 -> 53;
                     case 5 -> 28;
                     default -> 109;
                  });
                  var22++;
                  if (var52 == 0) {
                     var10006 = var52;
                     var67 = var43;
                     var60 = var52;
                  } else {
                     if (var32 <= var22) {
                        break;
                     }

                     var67 = var43;
                     var60 = var52;
                     var10006 = var22;
                  }
               }
            }

            String var54 = new String(var43).intern();
            switch (var10002) {
               case 0:
                  var21[var19++] = var54;
                  if ((var25 += var17) >= var20) {
                     IlIllllIlIllIllllI = var21;

                     long var8 = 897101056332576769L;
                     long[] var14 = new long[12];
                     int var11 = 0;
                     String var12 = "\b¡í\u0084\u00929Üx±\u0085£¡³SÁ\u008eHD#6\u001a±\u00adD\u001cÍõFîl\u001d¥\u009cB«ÿ×Ø\u0087&\",Ð\u008bõ¸Ùzh¹\u008clIýáãPÎ(ôÃßÂ*ü,Ø\u0097¥/\u008a¶\u0017¬bÝ\u0099\u009dÒÚ";
                     int var13 = "\b¡í\u0084\u00929Üx±\u0085£¡³SÁ\u008eHD#6\u001a±\u00adD\u001cÍõFîl\u001d¥\u009cB«ÿ×Ø\u0087&\",Ð\u008bõ¸Ùzh¹\u008clIýáãPÎ(ôÃßÂ*ü,Ø\u0097¥/\u008a¶\u0017¬bÝ\u0099\u009dÒÚ"
                        .length();
                     int var10 = 0;
                     label53:
                     while (true) {
                        int var34 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var34, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var27 = var14;
                        int var35 = var11++;
                        long var47 = (var15[0] & 255L) << 56
                           | (var15[1] & 255L) << 48
                           | (var15[2] & 255L) << 40
                           | (var15[3] & 255L) << 32
                           | (var15[4] & 255L) << 24
                           | (var15[5] & 255L) << 16
                           | (var15[6] & 255L) << 8
                           | var15[7] & 255L;
                        byte var55 = -1;

                        while (true) {
                           long var65 = var47 ^ var8;
                           switch (var55) {
                              case 0:
                                 var27[var35] = var65;
                                 if (var10 >= var13) {
                                    arr2 = var14;
                                    arr3 = new Integer[12];
                                    long var0 = 4311055628166700574L;
                                    long[] var6 = new long[2];
                                    int var3 = 0;
                                    String var4 = "\u0006¡±.üqf`úVj;Àøéí";
                                    int var5 = "\u0006¡±.üqf`úVj;Àøéí".length();
                                    int var2 = 0;
                                    do {
                                       int var37 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var37, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       int var38 = var3++;
                                       var65 = (
                                             (var7[0] & 255L) << 56
                                                | (var7[1] & 255L) << 48
                                                | (var7[2] & 255L) << 40
                                                | (var7[3] & 255L) << 32
                                                | (var7[4] & 255L) << 24
                                                | (var7[5] & 255L) << 16
                                                | (var7[6] & 255L) << 8
                                                | var7[7] & 255L
                                          )
                                          ^ var0;
                                       byte var57 = -1;
                                       var6[var38] = var65;
                                    } while (var2 < var5);

                                    IlIIllIlIIllIllIIl = var6;

                                    break label999;
                                 }
                                 break;
                              default:
                                 var27[var35] = var65;
                                 if (var10 < var13) {
                                    continue label53;
                                 }

                                 var12 = "\u0089kã\u008f\"\u0090èB,\u000f0Ù2#kI";
                                 var13 = "\u0089kã\u008f\"\u0090èB,\u000f0Ù2#kI".length();
                                 var10 = 0;
                           }

                           int var36 = var10;
                           var10 += 8;
                           var15 = var12.substring(var36, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var27 = var14;
                           var35 = var11++;
                           var47 = (var15[0] & 255L) << 56
                              | (var15[1] & 255L) << 48
                              | (var15[2] & 255L) << 40
                              | (var15[3] & 255L) << 32
                              | (var15[4] & 255L) << 24
                              | (var15[5] & 255L) << 16
                              | (var15[6] & 255L) << 8
                              | var15[7] & 255L;
                           var55 = 0;
                        }
                     }
                  }

                  var17 = var18.charAt(var25);
                  break;
               default:
                  var21[var19++] = var54;
                  if ((var25 += var17) < var20) {
                     var17 = var18.charAt(var25);
                     continue label79;
                  }

                  var18 = "ÿü¶\u008bw\t\u0010YzS\u00adæ\u0004Âm";
                  var20 = "ÿü¶\u008bw\t\u0010YzS\u00adæ\u0004Âm".length();
                  var17 = 5;
                  var25 = -1;
            }

            var10000 = 63;
            var10001 = var18.substring(++var25, var25 + var17);
            var10002 = 0;
         }
      }
         }
   }

   private static int fn4(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 846;
      if (arr3[var3] == null) {
         arr3[var3] = (int)(arr2[var3] ^ var1);
      }

      return arr3[var3];
   }
}
