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
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;
import sakura.core.Category;
import sakura.core.CoreHelper81;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3;
import sakura.util.UtilHelper3_2;

public class Fireflies extends ModuleHelper24 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Radius", 14.0, 4.0, 24.0, 1.0));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Density", 1.0, 0.1, 4.0, 0.1, "x"));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Size", 1.0, 0.3, 3.0, 0.05, "x"));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Lifetime", 5.0, 2.0, 10.0, 0.5, "s"));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Blink", true));
   private final EventHelper2 field6 = this.fn1(new EventHelper2("Glow Halo", true));
   private final EventHelper2 field7 = this.fn1(new EventHelper2("Night Only", true));
   private final EventHelper3 field8 = this.fn1(new EventHelper3("Colors", "Firefly", "Firefly", "Warm", "Moon", "Custom"));
   private final ColorSetting field9 = this.fn1(new ColorSetting("Color", -2687110, false));
   private double[] arr1 = new double[0];
   private int intVal1;
   private int intVal2 = Integer.MIN_VALUE;
   private int intVal3;
   private int intVal4;
   private int intVal5;
   private long longVal1 = -1L;
   private final List<CoreHelper81> list1 = new ArrayList<>();
   private final Random field10 = new Random();
   private static long[] arr2;
   private static Integer[] arr3;

   public Fireflies() {
      super("Fireflies", "Twinkling fireflies above meadows at night", Category.field2, SubCategory.field25);
      this.field9.fn1(() -> this.field8.fn98("Custom"));
   }

   @Override
   public void fn76() {
      this.intVal2 = Integer.MIN_VALUE;
      this.intVal1 = 0;
      this.list1.clear();
   }

   private static boolean fn81() {
      Module[] var0 = Category.fn120();
      class_638 var10000 = mcObj1.field_1687;
      if (var0 != null) {
         if (mcObj1.field_1687 == null) {
            return false;
         }

         var10000 = mcObj1.field_1687;
      }

      long var1 = var10000.method_8532() % 24000L;
      long var4;
      int var3 = (var4 = var1 - 13000L) == 0L ? 0 : (var4 < 0L ? -1 : 1);
      if (var0 != null) {
         if (var3 < 0) {
            return false;
         }

         long var5;
         var3 = (var5 = var1 - 23000L) == 0L ? 0 : (var5 < 0L ? -1 : 1);
      }

      if (var0 == null) {
         return (var3 != 0);
      } else {
         return (var3 <= 0);
      }
   }

   private void fn17(int var1) {
      int var21 = 0;
      Module[] var2;
      int var3;
      int var4;
      int var5;
      int var17;
      Module[] var10000 = Category.fn120();
      var3 = mcObj1.field_1724.method_31477();
      var2 = var10000;
      var4 = mcObj1.field_1724.method_31478();
      var5 = mcObj1.field_1724.method_31479();
      long var6 = mcObj1.field_1687.method_75260();
      var17 = var3;
      label183:
      if (var2 != null) {
         if (var3 == this.intVal2) {
            var17 = var4;
            if (var2 == null) {
               break label183;
            }

            if (var4 == this.intVal3) {
               var17 = var5;
               if (var2 == null) {
                  break label183;
               }

               if (var5 == this.intVal4) {
                  var17 = var1;
                  if (var2 == null) {
                     break label183;
                  }

                  if (var1 == this.intVal5) {
                     long var24;
                     var17 = (var24 = var6 - this.longVal1 - 20L) == 0L ? 0 : (var24 < 0L ? -1 : 1);
                     if (var2 == null) {
                        break label183;
                     }

                     if (var17 < 0) {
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
         var17 = fn4(8908, 8530935763617111643L);
      }

      int var8 = var17;
      var17 = this.arr1.length;
      int var10001 = var8 * 3;
      if (var2 != null) {
         if (var17 < var10001) {
            this.arr1 = new double[var8 * 3];
         }

         this.intVal1 = 0;
         var17 = var1;
         var10001 = 7;
      }

      int var9 = Math.min(var17, var10001);
      class_2339 var10 = new class_2339();
      int var11 = -var1;

      do {
         var17 = var11;
         var10001 = var1;

         label162:
         while (true) {
            if (var17 > var10001) {
               return;
            }

            int var12 = -var1;

            while (true) {
               var17 = var12;

               label157:
               while (true) {
                  if (var17 > var1) {
                     break label162;
                  }

                  var17 = var11 * var11 + var12 * var12;
                  if (var2 != null) {
                     var10001 = var1 * var1;
                     if (var2 == null) {
                        continue label162;
                     }

                     if (var17 > var10001) {
                        break;
                     }

                     var17 = -var9;
                  }

                  int var13 = var17;

                  while (true) {
                     if (var13 > var9) {
                        break label157;
                     }

                     var10.method_10103(var3 + var11, var4 + var13, var5 + var12);
                     class_2680 var14 = mcObj1.field_1687.method_8320(var10);
                     var17 = ((var14.method_26164(class_3481.field_15503)) ? 1 : 0);
                     if (var2 == null) {
                        break;
                     }

                     label193: {
                        int var15;
                        label199: {
                           if (var2 != null) {
                              if (var17 != 0) {
                                 var21 = ((mcObj1.field_1687.method_8320(var10.method_10084()).method_26216()) ? 1 : 0);
                                 label146:
                                 if (var2 != null) {
                                    if (var21 != 0) {
                                       var21 = ((mcObj1.field_1687.method_8320(var10.method_10074()).method_26216()) ? 1 : 0);
                                       if (var2 == null) {
                                          break label146;
                                       }

                                       if (var21 != 0) {
                                          var21 = 0;
                                          break label146;
                                       }
                                    }

                                    var21 = 1;
                                 }

                                 var15 = var21;
                                 if (var2 != null) {
                                    break label199;
                                 }
                              }

                              var17 = ((mcObj1.field_1687.method_8316(var10).method_15767(class_3486.field_15517)) ? 1 : 0);
                           }

                           label134:
                           if (var2 != null) {
                              if (var17 != 0) {
                                 var17 = ((mcObj1.field_1687.method_8320(var10.method_10084()).method_26215()) ? 1 : 0);
                                 if (var2 == null) {
                                    break label134;
                                 }

                                 if (var17 != 0) {
                                    var15 = 1;
                                    if (var2 != null) {
                                       break label199;
                                    }
                                 }
                              }

                              var17 = ((var14.method_27852(class_2246.field_10479)) ? 1 : 0);
                           }

                           label123:
                           if (var2 != null) {
                              if (var17 == 0) {
                                 var17 = ((var14.method_27852(class_2246.field_10214)) ? 1 : 0);
                                 if (var2 == null) {
                                    break label123;
                                 }

                                 if (var17 == 0) {
                                    var17 = ((var14.method_27852(class_2246.field_10112)) ? 1 : 0);
                                    if (var2 == null) {
                                       break label123;
                                    }

                                    if (var17 == 0) {
                                       break label193;
                                    }
                                 }
                              }

                              var17 = ((mcObj1.field_1687.method_8320(var10.method_10084()).method_26215()) ? 1 : 0);
                           }

                           if (var2 != null) {
                              if (var17 == 0 && var2 != null) {
                                 break label193;
                              }

                              var17 = 1;
                           }

                           var15 = var17;
                        }

                        var17 = var15;
                        if (var2 != null) {
                           if (var15 == 0) {
                              break label193;
                           }

                           var17 = this.intVal1 * 3;
                        }

                        int var16 = var17;
                        if (var2 != null) {
                           if (var16 + 3 > this.arr1.length) {
                              return;
                           }

                           this.arr1[var16] = var3 + var11 + 0.5;
                           this.arr1[var16 + 1] = var4 + var13 + 0.7;
                           this.arr1[var16 + 2] = var5 + var12 + 0.5;
                        }

                        this.intVal1++;
                     }

                     var13++;
                     if (var2 == null) {
                        break label157;
                     }
                  }
               }

               var12++;
               if (var2 == null) {
                  break label162;
               }
            }
         }

         var11++;
      } while (var2 != null);
   }

   private int fn19(float var1) {
      Module[] var2 = Category.fn120();
      int var10000 = ((UtilHelper3.fn28()) ? 1 : 0);
      if (var2 != null) {
         if (var10000 == 0) {
            String var3 = this.field8.fn724();
            byte var4 = -1;
            var10000 = var3.hashCode();
            label51:
            if (var2 != null) {
               switch (var10000) {
                  case 2688677:
                     var10000 = ((var3.equals("Warm")) ? 1 : 0);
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
                  case 2404129:
                     var10000 = ((var3.equals("Moon")) ? 1 : 0);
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
                     return UtilHelper3_2.fn1(-11654, -25267, var1);
                  case 1:
                     return UtilHelper3_2.fn1(-2689793, -7352065, var1);
                  case 2:
                     return this.field9.fn722();
                  default:
                     var10000 = -852048;
               }
            }

            return UtilHelper3_2.fn1(var10000, -4657075, var1);
         }

         var10000 = UtilHelper3.fn4(var1);
      }

      return var10000;
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      Fireflies var21 = null;
      List<CoreHelper81> var20 = null;
      Module[] var3 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var3 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      if (var10000.field_1687 != null) {
         Fireflies var18 = this;
         if (var3 != null) {
            label96:
            if (this.field7.fn705()) {
               label117: {
                  boolean var19 = fn81();
                  if (var3 != null) {
                     if (var19) {
                        break label96;
                     }

                     var20 = this.list1;
                     if (var3 == null) {
                        break label117;
                     }

                     var19 = this.list1.isEmpty();
                  }

                  if (var19) {
                     return;
                  }

                  var20 = this.list1;
               }

               var20.clear();
               if (var3 != null) {
                  return;
               }
            }

            var18 = this;
         }

         var18.fn17(this.field1.fn719());
         double var4 = UtilHelper1.fn19();
         float var6 = Math.min(0.1F, UtilHelper1.fn18());
         double var7 = 0.9 * this.field2.fn718() * var6;
         int var9 = 0;

         label87: {
            while (var9 < this.intVal1) {
               int var10 = var9 * 3;
               if (var3 != null) {
                  var21 = this;
                  if (var3 == null) {
                     break label87;
                  }

                  label79:
                  if (this.field10.nextDouble() < var7) {
                     Fireflies var22 = this;
                     if (var3 != null) {
                        if (this.list1.size() >= Math.min(400, Performance.fn118())) {
                           break label79;
                        }

                        var22 = this;
                     }

                     var22.fn4(this.arr1[var10], this.arr1[var10 + 1], this.arr1[var10 + 2]);
                  }

                  var9++;
               }

               if (var3 == null) {
                  break;
               }
            }

            var21 = this;
         }

         Iterator var15 = var21.list1.iterator();

         while (var15.hasNext()) {
            label123: {
               CoreHelper81 var16 = (CoreHelper81)var15.next();
               CoreHelper81 var23 = var16;
               if (var3 != null) {
                  if (!var16.fn1(var6, -0.05F, false)) {
                     var15.remove();
                     if (var3 != null) {
                        break label123;
                     }
                  }

                  var16.doubleVal4 = var16.doubleVal4 + Math.sin(var4 * 0.9 + var16.floatVal1 * 7.0) * var6 * 0.35;
                  var16.doubleVal6 = var16.doubleVal6 + Math.cos(var4 * 0.7 + var16.floatVal1 * 9.0) * var6 * 0.35;
                  var16.doubleVal5 = var16.doubleVal5 + Math.sin(var4 * 1.3 + var16.floatVal1 * 5.0) * var6 * 0.15;
                  var23 = var16;
               }

               float var11 = (float)Math.hypot(var23.doubleVal4, var16.doubleVal6);
               float var24 = var11;
               float var10001 = 0.6F;
               if (var3 != null) {
                  if (var11 > 0.6F) {
                     var16.doubleVal4 *= 0.6F / var11;
                     var16.doubleVal6 *= 0.6F / var11;
                  }

                  var24 = var16.fn345();
                  var10001 = 0.9F;
               }

               float var12 = var24 * var10001;
               float var13 = 1.0F;
               if (this.field5.fn705()) {
                  float var14 = (float)Math.sin(var16.floatVal1 * var16.floatVal2 + var16.floatVal1 * 6.28F);
                  var13 = 0.15F + 0.85F * var14 * var14;
               }

               float var17 = 0.8F + 0.2F * (float)Math.sin(var16.floatVal1 * 17.0 + var16.floatVal1 * 40.0);
               if (this.field6.fn705()) {
                  WorldFxRenderer.fn2(
                     NetEnum2.field1,
                     var16.doubleVal1,
                     var16.doubleVal2,
                     var16.doubleVal3,
                     var16.floatVal3 * 1.6F,
                     0.0F,
                     UtilHelper3_2.fn2(var16.intVal1, var12 * 0.45F * var13 * var17),
                     true
                  );
               }

               WorldFxRenderer.fn2(
                  NetEnum2.field2,
                  var16.doubleVal1,
                  var16.doubleVal2,
                  var16.doubleVal3,
                  var16.floatVal3 * 0.45F,
                  0.0F,
                  UtilHelper3_2.fn2(UtilHelper3_2.fn1(var16.intVal1, -1, 0.35F), var12 * var13 * var17),
                  true
               );
            }

            if (var3 == null) {
               break;
            }
         }
      }
   }

   private void fn4(double var1, double var3, double var5) {
      CoreHelper81 var7 = new CoreHelper81();
      var7.doubleVal1 = var1 + (this.field10.nextDouble() - 0.5) * 2.0;
      var7.doubleVal2 = var3 + this.field10.nextDouble() * 1.6;
      var7.doubleVal3 = var5 + (this.field10.nextDouble() - 0.5) * 2.0;
      var7.doubleVal4 = (this.field10.nextDouble() - 0.5) * 0.3;
      var7.doubleVal5 = (this.field10.nextDouble() - 0.5) * 0.15;
      var7.doubleVal6 = (this.field10.nextDouble() - 0.5) * 0.3;
      var7.floatVal2 = this.field4.fn718() * (0.7F + this.field10.nextFloat() * 0.6F);
      var7.floatVal3 = (0.05F + this.field10.nextFloat() * 0.05F) * this.field3.fn718();
      var7.floatVal1 = this.field10.nextFloat();
      var7.floatVal2 = 1.5F + this.field10.nextFloat() * 2.5F;
      var7.floatVal6 = this.field10.nextFloat();
      var7.intVal1 = this.fn19(this.field10.nextFloat());
      this.list1.add(var7);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      label999: {
      long[] IlIIllIlIIllIllIIl = null;
      String[] IlIllllIlIllIllllI = null;
      char[] var46 = null;
      String[] var21 = new String[19];
      int var19 = 0;
      String var18 = "\bk4\u001e\u0004[\u0090\u001a\u00ad\u0007\u0099vk'\u008dÝL\u0005\rü8C\u0002\u0007\u0086\bÖsª\u009bF\u0007õ\u0011¸Pgÿÿ\u0005\u0085\u0013\rÜ\u0018\n¦ÌÎæ\fÉôé_\u001d\tâÒZ(;ðd\u0000°\t\u0089·\u000b3éç¸K>\u0006ôh#³Ý×*TöÇzýÐ\u0010\u000f*\u0098ût÷o>Cþ¿ÂNä\u0015µ\u0000\u0002²´×\u00ad\\mGv\u0001rê(3\u001b\u0088\u001f.\u0004\u000fLÔú\u0004\u0083¼Éå\u0006 W¦\u0016\u008c\u0005\u0004k7\u001cY\b+\u0004<òs®9n";
      int var20 = "\bk4\u001e\u0004[\u0090\u001a\u00ad\u0007\u0099vk'\u008dÝL\u0005\rü8C\u0002\u0007\u0086\bÖsª\u009bF\u0007õ\u0011¸Pgÿÿ\u0005\u0085\u0013\rÜ\u0018\n¦ÌÎæ\fÉôé_\u001d\tâÒZ(;ðd\u0000°\t\u0089·\u000b3éç¸K>\u0006ôh#³Ý×*TöÇzýÐ\u0010\u000f*\u0098ût÷o>Cþ¿ÂNä\u0015µ\u0000\u0002²´×\u00ad\\mGv\u0001rê(3\u001b\u0088\u001f.\u0004\u000fLÔú\u0004\u0083¼Éå\u0006 W¦\u0016\u008c\u0005\u0004k7\u001cY\b+\u0004<òs®9n"
         .length();
      char var17 = 4;
      int var26 = -1;

      label88:
      while (true) {
         int var10000 = 65;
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
                     case 0 -> 29;
                     case 1 -> 66;
                     case 2 -> 48;
                     case 3 -> 114;
                     case 4 -> 69;
                     case 5 -> 119;
                     default -> 1;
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

                     long var8 = 7173256108262823318L;
                     long[] var14 = new long[12];
                     int var11 = 0;
                     String var12 = "~HXÆ\u000eEo\tº±Ù¼(ÂôTëØÄ¿ë-:ËÉè\\o\tÆíg\u0086aD\u0085\u0085\u0002d\u001d\u0015F×ó\u0013.\u008d\u0097\u009apªM£E*°\u001c\\8hã\u0003Á±®\u009eE\u008djQ+\u0089=´`8K\u00ad¢y";
                     int var13 = "~HXÆ\u000eEo\tº±Ù¼(ÂôTëØÄ¿ë-:ËÉè\\o\tÆíg\u0086aD\u0085\u0085\u0002d\u001d\u0015F×ó\u0013.\u008d\u0097\u009apªM£E*°\u001c\\8hã\u0003Á±®\u009eE\u008djQ+\u0089=´`8K\u00ad¢y"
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
                                    arr2 = var14;
                                    arr3 = new Integer[12];
                                    long var0 = 3347022187347338633L;
                                    long[] var6 = new long[5];
                                    int var3 = 0;
                                    String var4 = "Ø|È.ÆOx=\u0016\u000e**\u008fp\u000eG\b¸ê¬þ¿ÙÄ";
                                    int var5 = "Ø|È.ÆOx=\u0016\u000e**\u008fp\u000eG\b¸ê¬þ¿ÙÄ".length();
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

                                                var4 = "qc\u0000Ç¿N©\u0080\u0006\u008b\u0086Ó\u0012{\r\n";
                                                var5 = "qc\u0000Ç¿N©\u0080\u0006\u008b\u0086Ó\u0012{\r\n".length();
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

                                 var12 = "2»¨õÛÏøþ³-\u008f¿\u0017úÊ\u008d";
                                 var13 = "2»¨õÛÏøþ³-\u008f¿\u0017úÊ\u008d".length();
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

                  var18 = "{Ü\u008a\u008f\u0085õ\u0006ÕZ{ÔT>";
                  var20 = "{Ü\u008a\u008f\u0085õ\u0006ÕZ{ÔT>".length();
                  var17 = 6;
                  var26 = -1;
            }

            var10000 = 66;
            var10001 = var18.substring(++var26, var26 + var17);
            var10002 = 0;
         }
      }
         }
   }

   private static int fn4(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31900;
      if (arr3[var3] == null) {
         arr3[var3] = (int)(arr2[var3] ^ var1);
      }

      return arr3[var3];
   }
}
