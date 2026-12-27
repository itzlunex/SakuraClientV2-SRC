package sakura.module;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_2338.class_2339;
import sakura.core.Category;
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

public class WireframeWorld extends ModuleHelper58 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Mode", "Edges", "Edges", "Faces", "Both", "Points"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Radius", 7.0, 3.0, 16.0, 1.0));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Vertical Range", 6.0, 2.0, 16.0, 1.0, " b"));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Line Width", 0.02, 0.005, 0.08, 0.005));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Brightness", 0.8, 0.1, 1.0, 0.05));
   private final EventHelper3 field6 = this.fn1(new EventHelper3("Colors", "Height", "Solid", "Height", "Depth", "Theme"));
   private final ColorSetting field7 = this.fn1(new ColorSetting("Color", -12716545, false));
   private final ColorSetting field8 = this.fn1(new ColorSetting("Color 2", -49680, false));
   private final EventHelper2 field9 = this.fn1(new EventHelper2("Only Exposed", true));
   private final EventHelper2 field10 = this.fn1(new EventHelper2("Scan Pulse", true));
   private final NumberSetting field11 = this.fn1(new NumberSetting("Scan Speed", 7.0, 2.0, 20.0, 1.0, " b/s"));
   private final EventHelper2 field12 = this.fn1(new EventHelper2("Distance Fade", true));
   private final NumberSetting field13 = this.fn1(new NumberSetting("Max Lines", 4000.0, 500.0, 12000.0, 500.0));
   private float[] arr1 = new float[0];
   private int intVal1;
   private float[] arr2 = new float[0];
   private int intVal2;
   private int intVal3 = Integer.MIN_VALUE;
   private int intVal4;
   private int intVal5;
   private int intVal6;
   private long longVal1 = -1L;
   private int intVal7;
   private int intVal8;

   public WireframeWorld() {
      super("Wireframe World", "Neon terrain outlines around you", Category.field2, SubCategory.field38);
      this.field7.fn1(() -> this.field6.fn98("Solid"));
      this.field8.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field6.fn98("Theme");
         if (var1 != null) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.field11.fn1(this.field10::fn705);
   }

   @Override
   public String fn84() {
      return this.field1.fn724();
   }

   @Override
   public void fn76() {
      this.intVal3 = Integer.MIN_VALUE;
      this.intVal1 = 0;
      this.intVal2 = 0;
   }

   private void fn17(int var1) {
      int var33 = 0;
      Module[] var2;
      int var3;
      int var4;
      int var5;
      int var31;
      Module[] var10000 = Category.fn120();
      var3 = mcObj1.field_1724.method_31477();
      var4 = mcObj1.field_1724.method_31478();
      var5 = mcObj1.field_1724.method_31479();
      long var6 = mcObj1.field_1687.method_75260();
      var2 = var10000;
      var31 = var3;
      label344:
      if (var2 != null) {
         if (var3 == this.intVal3) {
            var31 = var4;
            if (var2 == null) {
               break label344;
            }

            if (var4 == this.intVal4) {
               var31 = var5;
               if (var2 == null) {
                  break label344;
               }

               if (var5 == this.intVal5) {
                  var31 = var1;
                  if (var2 == null) {
                     break label344;
                  }

                  if (var1 == this.intVal6) {
                     long var44;
                     var31 = (var44 = var6 - this.longVal1 - 8L) == 0L ? 0 : (var44 < 0L ? -1 : 1);
                     if (var2 == null) {
                        break label344;
                     }

                     if (var31 < 0) {
                        return;
                     }
                  }
               }
            }
         }

         this.intVal3 = var3;
         this.intVal4 = var4;
         this.intVal5 = var5;
         this.intVal6 = var1;
         this.longVal1 = var6;
         var31 = this.field3.fn719();
      }

      int var9;
      label348: {
         int var8 = var31;
         this.intVal7 = var4 - var8;
         this.intVal8 = var4 + var8;
         var9 = this.field13.fn719();
         var31 = this.arr1.length;
         int var10001 = var9 * 7;
         if (var2 != null) {
            if (var31 < var10001) {
               this.arr1 = new float[var9 * 7];
            }

            var31 = this.arr2.length;
            if (var2 == null) {
               break label348;
            }

            var10001 = var9 * 4;
         }

         if (var31 < var10001) {
            this.arr2 = new float[var9 * 4];
         }

         this.intVal1 = 0;
         this.intVal2 = 0;
         var31 = ((this.field1.fn98("Faces")) ? 1 : 0);
      }

      label319: {
         label350: {
            if (var2 != null) {
               if (var31 != 0) {
                  break label350;
               }

               var31 = ((this.field1.fn98("Points")) ? 1 : 0);
            }

            if (var2 == null) {
               break label319;
            }

            if (var31 == 0) {
               var31 = 1;
               break label319;
            }
         }

         var31 = 0;
      }

      int var10;
      var10 = var31;
      var33 = ((this.field1.fn98("Faces")) ? 1 : 0);
      label307:
      if (var2 != null) {
         if (var33 == 0) {
            var33 = ((this.field1.fn98("Both")) ? 1 : 0);
            if (var2 == null) {
               break label307;
            }

            if (var33 == 0) {
               var33 = 0;
               break label307;
            }
         }

         var33 = 1;
      }

      byte var11 = (byte)((byte)(var33));
      byte var12 = (byte)((this.field1.fn98("Points")) ? 1 : 0);
      class_2339 var13 = new class_2339();
      class_2339 var14 = new class_2339();
      int var15 = -var1;

      do {
         var31 = var15;
         int var43 = var1;

         label296:
         while (true) {
            if (var31 > var43) {
               return;
            }

            int var16 = -var1;

            while (true) {
               var31 = var16;

               label291:
               while (true) {
                  if (var31 > var1) {
                     break label296;
                  }

                  var31 = var15 * var15 + var16 * var16;
                  if (var2 != null) {
                     var43 = (var1 + 1) * (var1 + 1);
                     if (var2 == null) {
                        continue label296;
                     }

                     if (var31 > var43) {
                        break;
                     }

                     var31 = this.intVal7;
                  }

                  int var17 = var31;

                  while (true) {
                     if (var17 > this.intVal8) {
                        break label291;
                     }

                     var13.method_10103(var3 + var15, var17, var5 + var16);
                     class_2680 var18 = mcObj1.field_1687.method_8320(var13);
                     if (var2 != null) {
                        var31 = ((var18.method_26216()) ? 1 : 0);
                        if (var2 == null) {
                           break;
                        }

                        label285:
                        if (var31 != 0) {
                           int var19 = 0;
                           class_2350[] var20 = class_2350.values();
                           int var21 = var20.length;
                           int var22 = 0;

                           label282: {
                              while (var22 < var21) {
                                 class_2350 var23 = var20[var22];
                                 var14.method_10101(var13).method_10098(var23);
                                 if (var2 != null) {
                                    var31 = ((mcObj1.field_1687.method_8320(var14).method_26216()) ? 1 : 0);
                                    if (var2 == null) {
                                       break label282;
                                    }

                                    if (var31 == 0) {
                                       var19 = 1;
                                       if (var2 != null) {
                                          break;
                                       }
                                    }

                                    var22++;
                                 }

                                 if (var2 == null) {
                                    break;
                                 }
                              }

                              var31 = ((this.field9.fn705()) ? 1 : 0);
                           }

                           label267:
                           if (var2 != null) {
                              if (var31 != 0) {
                                 var31 = var19;
                                 if (var2 == null) {
                                    break label267;
                                 }

                                 if (var19 == 0) {
                                    break label285;
                                 }
                              }

                              var31 = var3 + var15;
                           }

                           int var27 = var31;
                           var21 = var5 + var16;
                           var31 = var12;
                           if (var2 != null) {
                              if (var12 != 0) {
                                 this.fn1(var27 + 0.5F, var17 + 1.0F, var21 + 0.5F);
                                 if (var2 != null) {
                                    break label285;
                                 }
                              }

                              var31 = ((mcObj1.field_1687.method_8320(var14.method_10101(var13).method_10098(class_2350.field_11036)).method_26216()) ? 1 : 0);
                           }

                           if (var2 != null) {
                              var31 = var31 == 0 ? 1 : 0;
                           }

                           var22 = var31;
                           var31 = ((mcObj1.field_1687.method_8320(var14.method_10101(var13).method_10098(class_2350.field_11043)).method_26216()) ? 1 : 0);
                           if (var2 != null) {
                              var31 = var31 == 0 ? 1 : 0;
                           }

                           int var30 = var31;
                           var31 = ((mcObj1.field_1687.method_8320(var14.method_10101(var13).method_10098(class_2350.field_11035)).method_26216()) ? 1 : 0);
                           if (var2 != null) {
                              var31 = var31 == 0 ? 1 : 0;
                           }

                           int var24 = var31;
                           var31 = ((mcObj1.field_1687.method_8320(var14.method_10101(var13).method_10098(class_2350.field_11034)).method_26216()) ? 1 : 0);
                           if (var2 != null) {
                              var31 = var31 == 0 ? 1 : 0;
                           }

                           int var25 = var31;
                           var31 = ((mcObj1.field_1687.method_8320(var14.method_10101(var13).method_10098(class_2350.field_11039)).method_26216()) ? 1 : 0);
                           if (var2 != null) {
                              var31 = var31 == 0 ? 1 : 0;
                           }

                           int var26 = var31;
                           var31 = var10;
                           label193:
                           if (var2 != null) {
                              label243:
                              if (var10 != 0) {
                                 var31 = var22;
                                 if (var2 != null) {
                                    if (var22 != 0) {
                                       this.fn1(var27, var17 + 1, var21, var27 + 1, var17 + 1, var21);
                                       this.fn1(var27 + 1, var17 + 1, var21, var27 + 1, var17 + 1, var21 + 1);
                                       this.fn1(var27 + 1, var17 + 1, var21 + 1, var27, var17 + 1, var21 + 1);
                                       this.fn1(var27, var17 + 1, var21 + 1, var27, var17 + 1, var21);
                                    }

                                    var31 = var30;
                                 }

                                 label240: {
                                    label239: {
                                       label363: {
                                          if (var2 != null) {
                                             if (var31 != 0) {
                                                break label363;
                                             }

                                             var31 = var26;
                                          }

                                          if (var2 == null) {
                                             break label240;
                                          }

                                          if (var31 == 0) {
                                             break label239;
                                          }
                                       }

                                       this.fn1(var27, var17, var21, var27, var17 + 1, var21);
                                    }

                                    var31 = var30;
                                 }

                                 label227: {
                                    label226: {
                                       label364: {
                                          if (var2 != null) {
                                             if (var31 != 0) {
                                                break label364;
                                             }

                                             var31 = var25;
                                          }

                                          if (var2 == null) {
                                             break label227;
                                          }

                                          if (var31 == 0) {
                                             break label226;
                                          }
                                       }

                                       this.fn1(var27 + 1, var17, var21, var27 + 1, var17 + 1, var21);
                                    }

                                    var31 = var24;
                                 }

                                 label214: {
                                    label213: {
                                       label365: {
                                          if (var2 != null) {
                                             if (var31 != 0) {
                                                break label365;
                                             }

                                             var31 = var25;
                                          }

                                          if (var2 == null) {
                                             break label214;
                                          }

                                          if (var31 == 0) {
                                             break label213;
                                          }
                                       }

                                       this.fn1(var27 + 1, var17, var21 + 1, var27 + 1, var17 + 1, var21 + 1);
                                    }

                                    var31 = var24;
                                 }

                                 label366: {
                                    if (var2 != null) {
                                       if (var31 != 0) {
                                          break label366;
                                       }

                                       var31 = var26;
                                    }

                                    if (var2 == null) {
                                       break label193;
                                    }

                                    if (var31 == 0) {
                                       break label243;
                                    }
                                 }

                                 this.fn1(var27, var17, var21 + 1, var27, var17 + 1, var21 + 1);
                              }

                              var31 = var11;
                           }

                           label188:
                           if (var2 != null) {
                              if (var31 != 0) {
                                 var31 = var22;
                                 if (var2 == null) {
                                    break label188;
                                 }

                                 if (var22 != 0) {
                                    this.fn1(var27 + 0.5F, var17 + 1.01F, var21 + 0.5F);
                                 }
                              }

                              var31 = this.intVal1;
                           }

                           if (var31 >= var9 - 8) {
                              return;
                           }
                        }

                        var17++;
                     }

                     if (var2 == null) {
                        break label291;
                     }
                  }
               }

               var16++;
               if (var2 == null) {
                  break label296;
               }
            }
         }

         var15++;
      } while (var2 != null);
   }

   private void fn1(float var1, float var2, float var3, float var4, float var5, float var6) {
      Module[] var10000 = Category.fn120();
      int var8 = this.intVal1 * 7;
      Module[] var7 = var10000;
      if (var7 != null) {
         if (var8 + 7 > this.arr1.length) {
            return;
         }

         this.arr1[var8] = var1;
         this.arr1[var8 + 1] = var2;
         this.arr1[var8 + 2] = var3;
         this.arr1[var8 + 3] = var4;
         this.arr1[var8 + 4] = var5;
         this.arr1[var8 + 5] = var6;
         this.arr1[var8 + 6] = (var2 + var5) * 0.5F;
      }

      this.intVal1++;
   }

   private void fn1(float var1, float var2, float var3) {
      Module[] var10000 = Category.fn120();
      int var5 = this.intVal2 * 4;
      Module[] var4 = var10000;
      if (var4 != null) {
         if (var5 + 4 > this.arr2.length) {
            return;
         }

         this.arr2[var5] = var1;
         this.arr2[var5 + 1] = var2;
         this.arr2[var5 + 2] = var3;
         this.arr2[var5 + 3] = var2;
      }

      this.intVal2++;
   }

   private int fn1(float var1, double var2, float var4, double var5, double var7) {
      Module[] var9;
      int var10;
      label117: {
         label102: {
            var9 = Category.fn120();
            int var10000 = ((UtilHelper3.fn28()) ? 1 : 0);
            if (var9 != null) {
               if (var10000 == 0) {
                  break label102;
               }

               var10000 = UtilHelper3.fn4((var1 - this.intVal7) / Math.max(1, this.intVal8 - this.intVal7));
            }

            var10 = var10000;
            if (var9 != null) {
               break label117;
            }
         }

         int var19;
         String var12 = this.field6.fn724();
         byte var13 = -1;
         var19 = var12.hashCode();
         label85:
         if (var9 != null) {
            switch (var19) {
               case -2137162425:
                  var19 = ((var12.equals("Height")) ? 1 : 0);
                  if (var9 == null) {
                     break label85;
                  }

                  if (var19 == 0) {
                     break;
                  }

                  var13 = 0;
                  if (var9 != null) {
                     break;
                  }
               case 65919651:
                  var19 = ((var12.equals("Depth")) ? 1 : 0);
                  if (var9 == null) {
                     break label85;
                  }

                  if (var19 != 0) {
                     var13 = 1;
                  }
            }

            var19 = var13;
         }
         float var11;
         var11 = switch (var19) {
            case 0 -> (var1 - this.intVal7) / Math.max(1, this.intVal8 - this.intVal7);
            case 1 -> (float)Math.min(1.0, var2 / var4);
            default -> 0.5F;
         };
         var12 = this.field6.fn724();
         var13 = -1;
         var19 = var12.hashCode();
         label69:
         if (var9 != null) {
            switch (var19) {
               case 80066187:
                  var19 = ((var12.equals("Solid")) ? 1 : 0);
                  if (var9 == null) {
                     break label69;
                  }

                  if (var19 == 0) {
                     break;
                  }

                  var13 = 0;
                  if (var9 != null) {
                     break;
                  }
               case 80774569:
                  var19 = ((var12.equals("Theme")) ? 1 : 0);
                  if (var9 == null) {
                     break label69;
                  }

                  if (var19 != 0) {
                     var13 = 1;
                  }
            }

            var19 = var13;
         }

         label63: {
            if (var9 != null) {
               switch (var19) {
                  case 0:
                     var19 = this.field7.fn722();
                     break label63;
                  case 1:
                     var19 = UtilHelper3_2.fn1(
                        SakuraBootstrap.fn625().fn648(), SakuraBootstrap.fn625().fn649(), (var1 - this.intVal7) / Math.max(1, this.intVal8 - this.intVal7)
                     );
                     break label63;
                  default:
                     var19 = this.field7.fn50(0.0F);
               }
            }

            var19 = UtilHelper3_2.fn1(var19, this.field8.fn50(0.5F), var11);
         }

         var10 = var19;
      }

      float var14 = this.field12.fn705() ? (float)Math.pow(Math.max(0.0, 1.0 - var2 / (var4 + 1.0F)), 1.2) : 1.0F;
      var14 *= this.field5.fn718();
      int var23 = ((this.field10.fn705()) ? 1 : 0);
      if (var9 != null) {
         if (var23 != 0) {
            double var17 = Math.abs(var2 - var5);
            var14 *= 0.4F + (float)Math.max(0.0, 1.0 - var17 / 1.5) * 1.6F;
            double var24;
            var23 = (var24 = var17 - 1.5) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
            if (var9 == null) {
               return var23;
            }

            if (var23 < 0) {
               var10 = UtilHelper3_2.fn1(var10, -1, (float)Math.max(0.0, 1.0 - var17 / 1.5) * 0.5F);
            }
         }

         var23 = UtilHelper3_2.fn2(var10, Math.min(1.0F, var14));
      }

      return var23;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      int var30 = 0;
      Module[] var3 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var3 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      if (var10000.field_1687 != null) {
         int var4 = this.field2.fn719();
         this.fn17(var4);
         double var5 = mcObj1.field_1724.method_23317();
         double var7 = mcObj1.field_1724.method_23318();
         double var9 = mcObj1.field_1724.method_23321();
         double var11 = UtilHelper1.fn19();
         float var13 = this.field4.fn718();
         double var14 = this.field10.fn705() ? var11 * this.field11.fn718() % (var4 + 3) : -999.0;
         int var16 = 0;

         int var10001;
         while (true) {
            if (var16 < this.intVal1) {
               int var17 = var16 * 7;
               double var18 = (this.arr1[var17] + this.arr1[var17 + 3]) * 0.5 - var5;
               double var20 = (this.arr1[var17 + 2] + this.arr1[var17 + 5]) * 0.5 - var9;
               double var22 = Math.sqrt(var18 * var18 + var20 * var20);
               int var24 = this.fn1(this.arr1[var17 + 6], var22, var4, var14, var11);
               if (var3 != null) {
                  var30 = var24 >>> 24;
                  var10001 = 6;
                  if (var3 == null) {
                     break;
                  }

                  if (var30 >= 6) {
                     WorldFxRenderer.fn2(
                        this.arr1[var17],
                        this.arr1[var17 + 1],
                        this.arr1[var17 + 2],
                        this.arr1[var17 + 3],
                        this.arr1[var17 + 4],
                        this.arr1[var17 + 5],
                        var13,
                        var24
                     );
                  }

                  var16++;
                  if (var3 != null) {
                     continue;
                  }

                  var16 = 0;
               } else {
                  if (var3 != null) {
                     continue;
                  }

                  var16 = 0;
               }
            } else {
               var16 = 0;
            }

            var30 = var16;
            var10001 = this.intVal2;
            break;
         }

         while (var30 < var10001) {
            int var25 = var16 * 4;
            double var26 = this.arr2[var25] - var5;
            double var27 = this.arr2[var25 + 2] - var9;
            double var28 = Math.sqrt(var26 * var26 + var27 * var27);
            int var29 = this.fn1(this.arr2[var25 + 3], var28, var4, var14, var11);
            if (var3 != null) {
               if (var29 >>> 24 >= 6) {
                  WorldFxRenderer.fn2(
                     this.field1.fn98("Points") ? NetEnum2.field2 : NetEnum2.field1,
                     this.arr2[var25],
                     this.arr2[var25 + 1],
                     this.arr2[var25 + 2],
                     this.field1.fn98("Points") ? 0.14F : 0.5F,
                     0.0F,
                     var29,
                     true
                  );
               }

               var16++;
            }

            if (var3 == null) {
               break;
            }

            var30 = var16;
            var10001 = this.intVal2;
         }
      }
   }
}
