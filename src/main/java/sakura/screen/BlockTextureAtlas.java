package sakura.screen;

import net.minecraft.class_776;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.class_1058;
import net.minecraft.class_1087;
import net.minecraft.class_10889;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_5611;
import net.minecraft.class_5819;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_777;
import org.joml.Matrix3f;
import org.joml.Vector3f;
import sakura.module.ModuleHelper86;
import sakura.module.ModuleRecord8;

public final class BlockTextureAtlas {
   public final List<class_777> list1 = new ArrayList<>();
   public final Map<class_2350, List<String>> map1 = new LinkedHashMap<>();
   public final List<String> list2 = new ArrayList<>();
   public static int intVal1;
   public static int intVal2;
   public final int[] arr1 = new int[144000];
   public final int[] arr2 = new int[144000];
   public final float[] arr3 = new float[144000];
   public float floatVal1 = 0.67F;
   public float floatVal2 = 0.46F;
   public float floatVal3 = 1.0F;
   public float floatVal4;
   public float floatVal5;
   public int intVal3;
   public boolean flag1 = true;
   public class_2680 mcObj1;
   private static long[] arr4;
   private static Integer[] arr5;
   private static long longVal1;

   public void fn441() {
      this.floatVal1 = 0.67F;
      this.floatVal2 = 0.46F;
      this.floatVal3 = 1.0F;
      this.floatVal4 = this.floatVal5 = 0.0F;
      this.flag1 = true;
   }

   public void fn5(class_2680 var1) {
      BlockTextureAtlas var12 = null;
      boolean var11 = false;
      this.mcObj1 = var1;
      int var10000 = ClassicClickGuiScreen.fn365();
      this.list1.clear();
      this.map1.clear();
      int var2 = var10000;
      this.list2.clear();
      class_1087 var3 = class_310.method_1551().method_1541().method_3349(this.mcObj1);
      Iterator var4 = var3.method_68512(class_5819.method_43049(longVal1)).iterator();

      label76: {
         label70:
         while (true) {
            if (var4.hasNext()) {
               class_10889 var10 = (class_10889)var4.next();

               label65:
               while (true) {
                  class_10889 var5 = var10;
                  var11 = false;
                  if (var2 != 0) {
                     break label70;
                  }

                  int var6 = 0;

                  while (true) {
                     if (var6 >= 7) {
                        break label65;
                     }

                     var10 = var5;
                     if (var2 != 0) {
                        break;
                     }

                     label60: {
                        for (class_777 var8 : var5.method_68509(var6 == 6 ? null : class_2350.values()[var6])) {
                           this.fn2(var8);
                           if (var2 != 0) {
                              break label60;
                           }

                           if (var2 != 0) {
                              break;
                           }
                        }

                        var6++;
                     }

                     if (var2 != 0) {
                        break label65;
                     }
                  }
               }

               if (var2 == 0) {
                  continue;
               }
            }

            var12 = this;
            if (var2 != 0) {
               break label76;
            }

            var11 = this.list2.isEmpty();
            break;
         }

         if (var11) {
            String var9 = var3.method_68511().method_45851().method_45816().toString();
            if (var2 != 0) {
               return;
            }

            if (TexturePackProject.fn45(var9)) {
               this.list2.add(var9);
            }
         }

         var12 = this;
      }

      var12.flag1 = true;
   }

   public static String fn1(class_777 var0) {
      return var0.comp_3724().method_45851().method_45816().toString();
   }

   private void fn2(class_777 var1) {
      int var2;
      String var3;
      List var6;
      label34: {
         int var10000 = ClassicClickGuiScreen.fn366();
         var3 = fn1(var1);
         var2 = var10000;
         boolean var5 = TexturePackProject.fn45(var3);
         if (var2 != 0) {
            if (!var5) {
               return;
            }

            this.list1.add(var1);
            var6 = this.list2;
            if (var2 == 0) {
               break label34;
            }

            var5 = this.list2.contains(var3);
         }

         if (!var5) {
            this.list2.add(var3);
         }

         var6 = this.map1.computeIfAbsent(var1.comp_3723(), var0 -> new ArrayList<>());
      }

      List var4 = var6;
      if (var2 != 0 && !var4.contains(var3)) {
         var4.add(var3);
      }
   }

   public class_777 fn16(float var1, float var2) {
      int var10000 = ClassicClickGuiScreen.fn366();
      int var4 = Math.clamp((long)((int)(var1 * 480.0F)), 0, 479) + Math.clamp((long)((int)(var2 * 300.0F)), 0, 299) * 480;
      int var3 = var10000;
      Object var5 = this.arr2;
      if (var3 != 0) {
         if (this.arr2[var4] == 0) {
            return null;
         }

         var5 = this.list1.get(this.arr2[var4] - 1);
      }

      return (class_777)var5;
   }

   public void fn1(Function<String, ModuleHelper86> var1) {
      float var25 = 0.0F;
      int var10000 = ClassicClickGuiScreen.fn365();
      Arrays.fill(this.arr1, 0);
      int var2 = var10000;
      Arrays.fill(this.arr2, 0);
      Arrays.fill(this.arr3, -Float.MAX_VALUE);
      Matrix3f var3 = new Matrix3f().rotateX(this.floatVal2).rotateY(this.floatVal1);
      class_310 var4 = class_310.method_1551();
      HashMap var5 = new HashMap();
      int var6 = 0;

      while (true) {
         if (var6 < this.list1.size()) {
            class_777 var7 = this.list1.get(var6);
            String var8 = fn1(var7);
            ModuleHelper86 var9 = (ModuleHelper86)var1.apply(var8);
            if (var2 != 0) {
               break;
            }

            label80: {
               if (var9 != null) {
                  class_1058 var10 = var7.comp_3724();
                  ModuleRecord8[] var11 = new ModuleRecord8[4];
                  int var12 = 0;

                  while (var12 < 4) {
                     Vector3f var13 = var3.transform(new Vector3f(var7.method_76648(var12)).sub(0.5F, 0.5F, 0.5F));
                     long var14 = var7.method_76649(var12);
                     float var16 = (class_5611.method_76641(var14) - var10.method_4594()) / (var10.method_4577() - var10.method_4594());
                     float var17 = (class_5611.method_76642(var14) - var10.method_4593()) / (var10.method_4575() - var10.method_4593());
                     var11[var12] = new ModuleRecord8(
                        240.0F + this.floatVal4 + var13.x * 161.0F * this.floatVal3,
                        150.0F + this.floatVal5 - var13.y * 161.0F * this.floatVal3,
                        var13.z,
                        var16,
                        var17
                     );
                     var12++;
                     if (var2 != 0) {
                        break label80;
                     }

                     if (var2 != 0) {
                        break;
                     }
                  }

                  net.minecraft.class_2350 var18 = null;
                  label69: {
                     var18 = var7.comp_3723();
                     class_638 var24 = var4.field_1687;
                     if (var2 == 0) {
                        if (var4.field_1687 == null) {
                           var25 = 1.0F;
                           break label69;
                        }

                        var24 = var4.field_1687;
                     }

                     var25 = var24.method_24852(var18, var7.comp_3725());
                  }

                  float var19 = var25;
                  float var21 = var3.transform(new Vector3f(var18.method_10148(), var18.method_10164(), var18.method_10165())).z;

                  var19 = switch (this.intVal3) {
                     case 1 -> Math.min(1.2F, var19 * 1.25F);
                     case 2 -> 0.52F * var19;
                     case 3 -> 0.65F + 0.35F * Math.abs(var21);
                     case 4 -> 1.0F;
                     default -> var19;
                  };
                  if (!var7.method_3360()) {
                     var10000 = -1;
                  } else {
                     class_2338 var29;
                     net.minecraft.class_324 var27 = var4.method_1505();
                     label60: {
                        class_746 var10003 = var4.field_1724;
                        if (var2 == 0) {
                           if (var4.field_1724 == null) {
                              var29 = class_2338.field_10980;
                              break label60;
                           }

                           var10003 = var4.field_1724;
                        }

                        var29 = var10003.method_24515();
                     }

                     var10000 = var27.method_1697(this.mcObj1, var4.field_1687, var29, var7.comp_3722());
                  }

                  int var15 = var10000;
                  int[] var22 = (int[])var5.computeIfAbsent(var8, var1x -> var9.fn460());
                  int var23 = 1;

                  while (var23 <= 2) {
                     this.fn1(var11[0], var11[var23], var11[var23 + 1], var22, var9.intVal1, var9.intVal2, var6 + 1, var15, var19);
                     var23++;
                     if (var2 != 0) {
                        break label80;
                     }

                     if (var2 != 0) {
                        break;
                     }
                  }
               }

               var6++;
            }

            if (var2 == 0) {
               continue;
            }
         }

         this.flag1 = false;
         break;
      }
   }

   private void fn1(ModuleRecord8 var1, ModuleRecord8 var2, ModuleRecord8 var3, int[] var4, int var5, int var6, int var7, int var8, float var9) {
      float var35 = 0.0F;
      int var10000 = ClassicClickGuiScreen.fn365();
      float var11 = (var2.floatVal1() - var1.floatVal1()) * (var3.floatVal2() - var1.floatVal2())
         - (var2.floatVal2() - var1.floatVal2()) * (var3.floatVal1() - var1.floatVal1());
      int var10 = var10000;
      float var38;
      var10000 = (var38 = Math.abs(var11) - 0.001F) == 0.0F ? 0 : (var38 < 0.0F ? -1 : 1);
      if (var10 == 0) {
         if (var10000 < 0) {
            return;
         }

         var10000 = Math.max(0, (int)Math.min(var1.floatVal1(), Math.min(var2.floatVal1(), var3.floatVal1())));
      }

      int var12 = var10000;
      int var13 = Math.min(479, (int)Math.max(var1.floatVal1(), Math.max(var2.floatVal1(), var3.floatVal1())));
      int var14 = Math.max(0, (int)Math.min(var1.floatVal2(), Math.min(var2.floatVal2(), var3.floatVal2())));
      int var15 = Math.min(fn13(32056, 3426677967551492151L), (int)Math.max(var1.floatVal2(), Math.max(var2.floatVal2(), var3.floatVal2())));
      float var16 = (var8 >> 16 & 0xFF) * var9 / 255.0F;
      float var17 = (var8 >> 8 & 0xFF) * var9 / 255.0F;
      float var18 = (var8 & 0xFF) * var9 / 255.0F;
      int var19 = var14;

      label80:
      while (true) {
         var10000 = var19;

         label78:
         while (var10000 <= var15) {
            int var20 = var12;

            while (var20 <= var13) {
               float var21 = var20 + 0.5F - var1.floatVal1();
               float var22 = var19 + 0.5F - var1.floatVal2();
               float var23 = (var21 * (var3.floatVal2() - var1.floatVal2()) - var22 * (var3.floatVal1() - var1.floatVal1())) / var11;
               float var24 = ((var2.floatVal1() - var1.floatVal1()) * var22 - (var2.floatVal2() - var1.floatVal2()) * var21) / var11;
               float var25 = 1.0F - var23 - var24;
               if (var10 == 0) {
                  double var39;
                  var10000 = (var39 = var23 - -1.0E-5) == 0.0 ? 0 : (var39 < 0.0 ? -1 : 1);
                  if (var10 != 0) {
                     continue label78;
                  }

                  label61:
                  if (var10000 >= 0) {
                     label88: {
                        double var40;
                        var10000 = (var40 = var24 - -1.0E-5) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
                        if (var10 == 0) {
                           if (var10000 < 0) {
                              break label61;
                           }

                           var35 = var25;
                           if (var10 != 0) {
                              break label88;
                           }

                           double var41;
                           var10000 = (var41 = var25 - -1.0E-5) == 0.0 ? 0 : (var41 < 0.0 ? -1 : 1);
                        }

                        if (var10000 < 0) {
                           break label61;
                        }

                        var35 = var25 * var1.floatVal3() + var23 * var2.floatVal3() + var24 * var3.floatVal3();
                     }

                     float var26 = var35;
                     int var27 = var20 + 480 * var19;
                     float var42;
                     var10000 = (var42 = var26 - (this.arr3[var27] - 1.0E-5F)) == 0.0F ? 0 : (var42 < 0.0F ? -1 : 1);
                     if (var10 == 0) {
                        if (var10000 < 0) {
                           break label61;
                        }

                        var10000 = Math.clamp((long)((int)((var25 * var1.floatVal4() + var23 * var2.floatVal4() + var24 * var3.floatVal4()) * var5)), 0, var5 - 1);
                     }

                     int var28 = var10000;
                     int var29 = Math.clamp((long)((int)((var25 * var1.floatVal5() + var23 * var2.floatVal5() + var24 * var3.floatVal5()) * var6)), 0, var6 - 1);
                     int var30 = var4[var28 + var29 * var5];
                     var10000 = var30 >>> 24;
                     if (var10 == 0) {
                        if (var10000 == 0) {
                           break label61;
                        }

                        var10000 = var30 & 0xFF000000
                           | Math.min(255, (int)((var30 >>> 16 & 0xFF) * var16)) << 16
                           | Math.min(255, (int)((var30 >>> 8 & 0xFF) * var17)) << 8
                           | Math.min(255, (int)((var30 & 0xFF) * var18));
                     }

                     int var31 = var10000;
                     this.arr1[var27] = TexturePackProject.fn6(this.arr1[var27], var31, 255);
                     this.arr3[var27] = var26;
                     this.arr2[var27] = var7;
                  }

                  var20++;
               }

               if (var10 != 0) {
                  break;
               }
            }

            var19++;
            if (var10 != 0) {
               return;
            }
            continue label80;
         }

         return;
      }
   }

   static {
      label999: {
      long var2 = 769430089252052976L;
      long[] var8 = new long[20];
      int var5 = 0;
      String var6 = "\u0011\u0085ÄÉcg2Ì\u008eèð»)xr\u0084´²UP~«Ìj\u0004ëXå\u0013gÁ2\u008c¨\u000bu\u0014:º\u0013\u0013\u007f\u0015kò?\u0095TD\u001c\u001dL\u00901ôã\u0095ª\\è\u00ad\u0010+\u0093|\u0097ã~íÓ\b\u0001£ZeiòÜÓmws\u0006¢^ä+Ñ \u0002«F*Íîì\u0094îXó^DäÔ4Ûz\u0006;\u0088\u0014«dtzünd\u0090Gÿ\u008b\u0018Pýl¥OßÙÁ1õ\u008d\u0006,ö®q^®\u008e«¯";
      int var7 = "\u0011\u0085ÄÉcg2Ì\u008eèð»)xr\u0084´²UP~«Ìj\u0004ëXå\u0013gÁ2\u008c¨\u000bu\u0014:º\u0013\u0013\u007f\u0015kò?\u0095TD\u001c\u001dL\u00901ôã\u0095ª\\è\u00ad\u0010+\u0093|\u0097ã~íÓ\b\u0001£ZeiòÜÓmws\u0006¢^ä+Ñ \u0002«F*Íîì\u0094îXó^DäÔ4Ûz\u0006;\u0088\u0014«dtzünd\u0090Gÿ\u008b\u0018Pýl¥OßÙÁ1õ\u008d\u0006,ö®q^®\u008e«¯"
         .length();
      int var4 = 0;
      label20:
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
                     arr4 = var8;
                     arr5 = new Integer[20];
                     intVal2 = 300;
                     intVal1 = 480;
                     long var0 = 8748945086130890697L;
                     var10002 = 8748945086130890723L ^ var0;
                     byte var13 = -1;
                     longVal1 = var10002;
                     break label999;
                  }
                  break;
               default:
                  var10000[var10001] = var17;
                  if (var4 < var7) {
                     continue label20;
                  }

                  var6 = "þ\u008bÆÚN¬vaô\u008ef\u0091\u008b$õO";
                  var7 = "þ\u008bÆÚN¬vaô\u008ef\u0091\u008b$õO".length();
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

   private static int fn13(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3332;
      if (arr5[var3] == null) {
         arr5[var3] = (int)(arr4[var3] ^ var1);
      }

      return arr5[var3];
   }
}
