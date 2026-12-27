package sakura.module;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_761;
import net.minecraft.class_2338.class_2339;
import org.joml.Quaternionf;
import sakura.core.Category;
import sakura.core.CoreHelper99;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.NetEnum1;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3;
import sakura.util.UtilHelper3_2;
import sakura.util.UtilHelper5;

public class Bloom extends ModuleHelper42 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Plants", "Meadow", "Meadow", "Roses", "Tulips", "Grass", "Mushrooms", "Crystals", "Random"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Spacing", 0.7, 0.3, 2.0, 0.05, " b"));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Spread", 0.35, 0.0, 1.0, 0.05));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Per Step", 1.0, 1.0, 4.0, 1.0));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Size", 1.0, 0.4, 2.0, 0.05, "x"));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Lifetime", 3.5, 0.5, 12.0, 0.5, "s"));
   private final NumberSetting field7 = this.fn1(new NumberSetting("Grow Time", 0.4, 0.1, 2.0, 0.05, "s"));
   private final EventHelper2 field8 = this.fn1(new EventHelper2("Sway", true));
   private final EventHelper2 field9 = this.fn1(new EventHelper2("Glow", false));
   private final EventHelper2 field10 = this.fn1(new EventHelper2("Bloom Sparkle", true));
   private final EventHelper2 field11 = this.fn1(new EventHelper2("Other Players", false));
   private final ColorSetting field12 = this.fn1(new ColorSetting("Glow Color", -4608513, true));
   private final Deque<CoreHelper99> field13 = new ArrayDeque<>();
   private final Map<Integer, double[]> map1 = new HashMap<>();
   private final Random field14 = new Random();
   private static class_2248[] arr1;
   private static long[] arr2;
   private static Integer[] arr3;

   public Bloom() {
      super("Bloom", "Flowers bloom in your footsteps", Category.field1, SubCategory.field28);
      this.field12.fn1(this.field9::fn705);
   }

   @Override
   public String fn84() {
      return this.field1.fn724();
   }

   @Override
   public void fn76() {
      this.field13.clear();
      this.map1.clear();
   }

   private class_2680 fn285() {
      Module[] var1;
      int var4;
      Module[] var10000 = Category.fn120();
      String var2 = this.field1.fn724();
      var1 = var10000;
      byte var3 = -1;
      var4 = var2.hashCode();
      label101:
      if (var1 != null) {
         switch (var4) {
            case 79149284:
               var4 = ((var2.equals("Roses")) ? 1 : 0);
               if (var1 == null) {
                  break label101;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 0;
               if (var1 != null) {
                  break;
               }
            case -1778744735:
               var4 = ((var2.equals("Tulips")) ? 1 : 0);
               if (var1 == null) {
                  break label101;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 1;
               if (var1 != null) {
                  break;
               }
            case 69063062:
               var4 = ((var2.equals("Grass")) ? 1 : 0);
               if (var1 == null) {
                  break label101;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 2;
               if (var1 != null) {
                  break;
               }
            case -1914822917:
               var4 = ((var2.equals("Mushrooms")) ? 1 : 0);
               if (var1 == null) {
                  break label101;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 3;
               if (var1 != null) {
                  break;
               }
            case -1820702691:
               var4 = ((var2.equals("Crystals")) ? 1 : 0);
               if (var1 == null) {
                  break label101;
               }

               if (var4 == 0) {
                  break;
               }

               var3 = 4;
               if (var1 != null) {
                  break;
               }
            case -1854418717:
               var4 = ((var2.equals("Random")) ? 1 : 0);
               if (var1 == null) {
                  break label101;
               }

               if (var4 != 0) {
                  var3 = 5;
               }
         }

         var4 = var3;
      }

      if (var1 != null) {
         switch (var4) {
            case 0:
               switch (this.field14.nextInt(4)) {
                  case 0:
                     return class_2246.field_10449.method_9564();
                  case 1:
                     return class_2246.field_10270.method_9564();
                  case 2:
                     return class_2246.field_10315.method_9564();
                  default:
                     return class_2246.field_10430.method_9564();
               }
            case 1:
               switch (this.field14.nextInt(4)) {
                  case 0:
                     return class_2246.field_10270.method_9564();
                  case 1:
                     return class_2246.field_10048.method_9564();
                  case 2:
                     return class_2246.field_10156.method_9564();
                  default:
                     return class_2246.field_10315.method_9564();
               }
            case 2:
               switch (this.field14.nextInt(3)) {
                  case 0:
                     return class_2246.field_10479.method_9564();
                  case 1:
                     return class_2246.field_10112.method_9564();
                  default:
                     return class_2246.field_10479.method_9564();
               }
            case 3:
               switch (this.field14.nextInt(3)) {
                  case 0:
                     return class_2246.field_10559.method_9564();
                  case 1:
                     return class_2246.field_10251.method_9564();
                  default:
                     return class_2246.field_22114.method_9564();
               }
            case 4:
               return null;
            case 5:
               return arr1[this.field14.nextInt(arr1.length)].method_9564();
            default:
               var4 = this.field14.nextInt(8);
         }
      }
      return switch (var4) {
         case 0 -> class_2246.field_10182.method_9564();
         case 1 -> class_2246.field_10449.method_9564();
         case 2 -> class_2246.field_9995.method_9564();
         case 3 -> class_2246.field_10554.method_9564();
         case 4 -> class_2246.field_10573.method_9564();
         case 5 -> class_2246.field_10226.method_9564();
         case 6 -> class_2246.field_10086.method_9564();
         default -> class_2246.field_10479.method_9564();
      };
   }

   @Override
   public void fn75() {
      int var16 = 0;
      Module[] var1 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var1 != null) {
         if (mcObj1.field_1687 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      if (var1 != null) {
         if (var10000.field_1724 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      Iterator var2 = var10000.field_1687.method_18456().iterator();

      int var10001;
      label118: {
         while (true) {
            if (var2.hasNext()) {
               class_1657 var3 = (class_1657)var2.next();
               if (var1 == null) {
                  break;
               }

               label135: {
                  label111:
                  if (var1 != null) {
                     if (var3 != mcObj1.field_1724) {
                        int var14 = ((this.field11.fn705()) ? 1 : 0);
                        if (var1 != null) {
                           if (var14 == 0) {
                              break label135;
                           }

                           if (var1 == null) {
                              break label111;
                           }

                           double var17;
                           var14 = (var17 = var3.method_5858(mcObj1.field_1724) - 2304.0) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
                        }

                        if (var14 > 0) {
                           break label135;
                        }
                     }
                  }

                  double[] var4;
                  label101: {
                     var4 = this.map1.get(var3.method_5628());
                     if (var1 != null) {
                        if (var4 != null) {
                           break label101;
                        }

                        this.map1.put(var3.method_5628(), new double[]{var3.method_23317(), var3.method_23321()});
                     }

                     if (var1 != null) {
                        break label135;
                     }
                  }

                  double var5 = var3.method_23317() - var4[0];
                  double var7 = var3.method_23321() - var4[1];
                  double var9 = Math.hypot(var5, var7);
                  if (var1 != null) {
                     label84:
                     if (var3.method_24828()) {
                        int var15 = ((var3.method_7325()) ? 1 : 0);
                        if (var1 != null) {
                           if (var15 != 0) {
                              break label84;
                           }

                           double var18;
                           var15 = (var18 = var9 - 4.0) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
                        }

                        if (var1 != null) {
                           if (var15 > 0) {
                              break label84;
                           }

                           double var19;
                           var15 = (var19 = var9 - this.field2.fn718()) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
                        }

                        if (var1 != null) {
                           if (var15 < 0) {
                              break label135;
                           }

                           var4[0] = var3.method_23317();
                           var4[1] = var3.method_23321();
                           var15 = 0;
                        }

                        int var11 = var15;

                        while (var11 < this.field4.fn719()) {
                           this.fn4(
                              var3.method_23317() + (this.field14.nextDouble() - 0.5) * this.field3.fn718(),
                              var3.method_23318(),
                              var3.method_23321() + (this.field14.nextDouble() - 0.5) * this.field3.fn718()
                           );
                           var11++;
                           if (var1 == null) {
                              break label135;
                           }

                           if (var1 == null) {
                              break;
                           }
                        }

                        if (var1 != null) {
                           break label135;
                        }
                     }

                     var4[0] = var3.method_23317();
                  }

                  var4[1] = var3.method_23321();
               }

               if (var1 != null) {
                  continue;
               }
            }

            var16 = this.map1.size();
            var10001 = 64;
            if (var1 == null) {
               break label118;
            }

            if (var16 > 64) {
               this.map1.clear();
            }
            break;
         }

         var16 = 400;
         var10001 = Performance.fn118();
      }

      int var12 = Math.min(var16, var10001);

      while (this.field13.size() > var12) {
         this.field13.pollFirst();
         if (var1 == null) {
            break;
         }
      }
   }

   private void fn4(double var1, double var3, double var5) {
      int var25 = 0;
      CoreHelper99 var21 = null;
      CoreHelper99 var17 = null;
      CoreHelper99 var20 = null;
      Module[] var7 = Category.fn120();
      if (mcObj1.field_1687 != null) {
         class_2339 var8 = new class_2339();
         int var9 = (int)Math.floor(var1);
         int var10 = (int)Math.floor(var5);
         int var11 = (int)Math.floor(var3 + 0.01);
         double var12 = Double.NaN;
         int var14 = fn4(1149, 4458580348225453543L);
         int var15 = 1;

         int var10000;
         label78: {
            while (var15 >= -3) {
               var8.method_10103(var9, var11 + var15 - 1, var10);
               class_2680 var16 = mcObj1.field_1687.method_8320(var8);
               if (var7 != null) {
                  var10000 = ((var16.method_26216()) ? 1 : 0);
                  if (var7 == null) {
                     break label78;
                  }

                  label70:
                  if (var10000 != 0) {
                     var10000 = ((mcObj1.field_1687.method_8320(var8.method_10084()).method_26220(mcObj1.field_1687, var8.method_10084()).method_1110()) ? 1 : 0);
                     if (var7 != null) {
                        if (var10000 == 0) {
                           break label70;
                        }

                        var12 = var11 + var15;
                        var10000 = class_761.method_23794(mcObj1.field_1687, var8.method_10084());
                     }

                     var14 = var10000;
                     if (var7 != null) {
                        break;
                     }
                  }

                  var15--;
               }

               if (var7 == null) {
                  break;
               }
            }

            var10000 = ((Double.isNaN(var12)) ? 1 : 0);
         }

         if (var10000 == 0) {
            class_2680 var23;
            label56: {
               var17 = new CoreHelper99();
               var17.doubleVal1 = var1;
               var17.doubleVal2 = var12;
               var17.doubleVal3 = var5;
               var20 = var17;
               Bloom var10001 = this;
               if (var7 != null) {
                  var17.flag1 = this.field1.fn98("Crystals");
                  var20 = var17;
                  if (var17.flag1) {
                     var23 = null;
                     break label56;
                  }

                  var10001 = this;
               }

               var23 = var10001.fn285();
            }

            label50: {
               var20.mcObj1 = var23;
               var17.intVal1 = var14;
               var17.floatVal1 = (float)UtilHelper1.fn19();
               var21 = var17;
               Bloom var24 = this;
               if (var7 != null) {
                  var17.floatVal3 = this.field14.nextFloat() * 6.28F;
                  var21 = var17;
                  if (UtilHelper3.fn28()) {
                     var25 = UtilHelper3.fn4(this.field14.nextFloat());
                     break label50;
                  }

                  var24 = this;
               }

               var25 = var24.field12.fn50(this.field14.nextFloat());
            }

            var21.intVal2 = var25;
            this.field13.addLast(var17);
            byte var22 = (byte)((this.field10.fn705()) ? 1 : 0);
            if (var7 != null) {
               if (var22 == 0) {
                  return;
               }

               var22 = 0;
            }

            int var18 = var22;

            while (var18 < 3) {
               var18++;
               if (var7 == null) {
                  break;
               }
            }
         }
      }
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      float var23 = 0.0F;
      float var27 = 0.0F;
      Module[] var10000 = Category.fn120();
      double var4 = UtilHelper1.fn19();
      float var6 = this.field6.fn718();
      float var7 = this.field7.fn718();
      float var8 = this.field5.fn718();
      Quaternionf var9 = new Quaternionf();
      Module[] var3 = var10000;
      Iterator var10 = this.field13.iterator();

      label99:
      while (var10.hasNext()) {
         label104: {
            CoreHelper99 var11 = (CoreHelper99)var10.next();
            float var12 = (float)(var4 - var11.floatVal1);
            float var21 = var12;
            float var10001 = var6;
            if (var3 != null) {
               if (var12 > var6) {
                  var10.remove();
                  if (var3 != null) {
                     break label104;
                  }
               }

               var21 = 1.0F;
               var10001 = var12 / var7;
            }

            float var13;
            label89: {
               var13 = Math.min(var21, var10001);
               float var22 = var12;
               var10001 = var6 - 0.6F;
               if (var3 != null) {
                  if (!(var12 > var10001)) {
                     var23 = 1.0F;
                     break label89;
                  }

                  var22 = var6 - var12;
                  var10001 = 0.6F;
               }

               var23 = var22 / var10001;
            }

            float var14 = var23;
            float var15 = UtilHelper5.fn9(var13) * var14 * var8;
            float var30;
            int var24 = (var30 = var15 - 0.02F) == 0.0F ? 0 : (var30 < 0.0F ? -1 : 1);
            if (var3 != null) {
               if (var24 <= 0) {
                  break label104;
               }

               var24 = ((this.field8.fn705()) ? 1 : 0);
            }

            float var16 = var24 != 0 ? (float)Math.sin(var4 * 1.6 + var11.floatVal3) * 0.12F : 0.0F;
            CoreHelper99 var25 = var11;
            if (var3 != null) {
               if (var11.flag1) {
                  var9.identity().rotateY((float)var4 * 0.6F + var11.floatVal3).rotateX(0.3F);
                  WorldFxRenderer.fn1(
                     NetEnum1.CUBE,
                     var11.doubleVal1,
                     var11.doubleVal2 + var15 * 0.4,
                     var11.doubleVal3,
                     var15 * 0.5F,
                     var9,
                     UtilHelper3_2.fn2(var11.intVal2, 0.4F),
                     UtilHelper3_2.fn1(var11.intVal2, -1, 0.5F),
                     0.02F
                  );
                  WorldFxRenderer.fn2(
                     NetEnum2.field1,
                     var11.doubleVal1,
                     var11.doubleVal2 + var15 * 0.4,
                     var11.doubleVal3,
                     var15,
                     0.0F,
                     UtilHelper3_2.fn2(var11.intVal2, 0.4F),
                     true
                  );
                  if (var3 != null) {
                     break label104;
                  }
               }

               var9.identity().rotateZ(var16);
               var25 = var11;
            }

            WorldFxRenderer.fn1(
               var25.mcObj1, var11.doubleVal1, var11.doubleVal2 + var15 * 0.5, var11.doubleVal3, var15, var16 != 0.0F ? var9 : null, var11.intVal1
            );
            int var26 = ((this.field9.fn705()) ? 1 : 0);
            if (var3 != null) {
               if (var26 != 0) {
                  WorldFxRenderer.fn3(
                     NetEnum2.field1,
                     var11.doubleVal1,
                     var11.doubleVal2 + 0.02,
                     var11.doubleVal3,
                     var15 * 1.4F,
                     0.0F,
                     UtilHelper3_2.fn2(var11.intVal2, 0.3F * var14),
                     true
                  );
               }

               var26 = ((this.field10.fn705()) ? 1 : 0);
            }

            label105: {
               if (var3 != null) {
                  if (var26 == 0) {
                     break label104;
                  }

                  var27 = var13;
                  var10001 = 1.0F;
                  if (var3 == null) {
                     break label105;
                  }

                  float var31;
                  var26 = (var31 = var13 - 1.0F) == 0.0F ? 0 : (var31 < 0.0F ? -1 : 1);
               }

               if (var26 >= 0) {
                  break label104;
               }

               var27 = 1.0F;
               var10001 = var13;
            }

            float var17 = var27 - var10001;
            int var18 = 0;

            while (var18 < 3) {
               double var19 = var11.floatVal3 + var18 * 2.09 + var12 * 6.0F;
               WorldFxRenderer.fn2(
                  NetEnum2.field12,
                  var11.doubleVal1 + Math.cos(var19) * var15 * 0.5,
                  var11.doubleVal2 + var15 * (0.5 + var13 * 0.5),
                  var11.doubleVal3 + Math.sin(var19) * var15 * 0.5,
                  0.12F * var17,
                  (float)var19,
                  UtilHelper3_2.fn2(UtilHelper3_2.fn1(var11.intVal2, -1, 0.4F), var17),
                  true
               );
               var18++;
               if (var3 == null) {
                  continue label99;
               }

               if (var3 == null) {
                  break;
               }
            }
         }

         if (var3 == null) {
            break;
         }
      }
   }

   static {
      label999: {
      long var0 = 2117858683520536892L;
      long[] var6 = new long[17];
      int var3 = 0;
      String var4 = "§RÉÎ\u0090lÿ\u0001\u0090?\u0015}\u0004\u009f\u001eN~\u0011\u001c y\u008eXðy\u000b\u0085X\u0007¢p\u0084U{'\u0013\f\u008bÉåb\u0015õöcæF,ãtä\u000e)x.Hÿ\u0086\u0012ã\u0094ÆVoBÅVÃ1Ä,+³¦\u001aË\u0088u\u0019\u0092o&\u0017\u0093¼ï\u0096L\u008b3\u0015Ò\u000eù4 {C\u008b\u009a\fÌó0{Ê4mGÓ#ô&éä\u000fI-ä#";
      int var5 = "§RÉÎ\u0090lÿ\u0001\u0090?\u0015}\u0004\u009f\u001eN~\u0011\u001c y\u008eXðy\u000b\u0085X\u0007¢p\u0084U{'\u0013\f\u008bÉåb\u0015õöcæF,ãtä\u000e)x.Hÿ\u0086\u0012ã\u0094ÆVoBÅVÃ1Ä,+³¦\u001aË\u0088u\u0019\u0092o&\u0017\u0093¼ï\u0096L\u008b3\u0015Ò\u000eù4 {C\u008b\u009a\fÌó0{Ê4mGÓ#ô&éä\u000fI-ä#"
         .length();
      int var2 = 0;
      label44:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
         long var10002 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var13 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var13;
                  if (var2 >= var5) {
                     arr2 = var6;
                     arr3 = new Integer[17];
                     arr1 = new class_2248[]{
                        class_2246.field_10182,
                        class_2246.field_10449,
                        class_2246.field_10086,
                        class_2246.field_10226,
                        class_2246.field_10573,
                        class_2246.field_10270,
                        class_2246.field_10048,
                        class_2246.field_10156,
                        class_2246.field_10315,
                        class_2246.field_10554,
                        class_2246.field_9995,
                        class_2246.field_10548,
                        class_2246.field_10479,
                        class_2246.field_10559
                     };
                     break label999;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label44;
                  }

                  var4 = "ôx\u009cG¢oÉªâÙ\u000b\u0007*\u008eQ\u0000";
                  var5 = "ôx\u009cG¢oÉªâÙ\u000b\u0007*\u008eQ\u0000".length();
                  var2 = 0;
            }

            int var10 = var2;
            var2 += 8;
            var7 = var4.substring(var10, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
            var10002 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var10003 = 0;
         }
      }
         }
   }

   private static int fn4(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31122;
      if (arr3[var3] == null) {
         arr3[var3] = (int)(arr2[var3] ^ var1);
      }

      return arr3[var3];
   }
}
