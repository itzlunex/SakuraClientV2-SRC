package sakura.core;

import net.minecraft.class_1304;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_332;
import net.minecraft.class_746;
import sakura.config.ConfigHelper1;
import sakura.event.EventHelper2;
import sakura.module.Module;
import sakura.net.SubCategory;
import sakura.util.UtilHelper3_2;

public class ArmorHud extends CoreHelper50 {
   private static final class_1304[] arr1;
   private final EventHelper2 field1 = this.fn1(new EventHelper2("Show Bar", true));
   private final EventHelper2 field2 = this.fn1(new EventHelper2("Hide Empty", true));
   private static final long[] arr2;
   private static final Integer[] arr3;

   public ArmorHud() {
      super("Armor", "Armor and durability display", SubCategory.field23, 1.0F, 0.9F);
   }

   @Override
   public void fn1(class_332 var1, float var2, boolean var3) {
      Module[] var10000 = Category.fn120();
      float var5 = 17.0F;
      float var6 = 64.0F;
      float var7 = 0.0F;
      boolean var8 = this.fn81();
      Module[] var4 = var10000;
      class_1304[] var9 = arr1;
      int var10 = var9.length;
      int var11 = 0;

      while (true) {
         if (var11 < var10) {
            class_1304 var12 = var9[var11];
            if (var4 == null) {
               break;
            }

            class_1799 var23;
            label88: {
               class_746 var22 = mcObj1.field_1724;
               if (var4 != null) {
                  if (mcObj1.field_1724 == null) {
                     var23 = class_1799.field_8037;
                     break label88;
                  }

                  var22 = mcObj1.field_1724;
               }

               var23 = var22.method_6118(var12);
            }

            label98: {
               class_1799 var13;
               label99: {
                  var13 = var23;
                  boolean var24 = var13.method_7960();
                  if (var4 != null) {
                     if (!var24) {
                        break label99;
                     }

                     var24 = var3;
                  }

                  if (var4 != null) {
                     if (var24) {
                        var13 = new class_1799(
                           var12 == class_1304.field_6169
                              ? class_1802.field_8805
                              : (
                                 var12 == class_1304.field_6174
                                    ? class_1802.field_8058
                                    : (var12 == class_1304.field_6172 ? class_1802.field_8348 : class_1802.field_8285)
                              )
                        );
                        if (var4 != null) {
                           break label99;
                        }
                     }

                     var24 = this.field2.fn705();
                  }

                  if (var24 && var4 != null) {
                     break label98;
                  }
               }

               float var14;
               String var15;
               label68: {
                  label67: {
                     var14 = 1.0F;
                     int var25 = ((var13.method_7963()) ? 1 : 0);
                     if (var4 != null) {
                        if (var25 == 0) {
                           break label67;
                        }

                        var25 = var13.method_7936();
                     }

                     int var16 = var25;
                     int var17 = var16 - var13.method_7919();
                     var15 = var17 + "/" + var16;
                     var14 = (float)var17 / Math.max(1, var16);
                     if (var4 != null) {
                        break label68;
                     }
                  }

                  var15 = "∞";
               }

               label58: {
                  float var20 = ConfigHelper1.fn1(var15, 6.5F, false);
                  float var21 = var20 + 30.0F;
                  float var18 = var8 ? var6 - var21 : 0.0F;
                  fn1(var1, var18, var7, var21, var5 - 2.0F);
                  ConfigHelper1.fn1(var1, var13, var18 + 3.0F, var7 + 1.5F, 12.0F, false);
                  ConfigHelper1.fn2(var1, var15, var18 + 18.0F, var7 + 5.5F, 6.5F, -1, false);
                  int var19 = UtilHelper3_2.fn1(fn5(26515, 3359291519519660818L), -8519768, var14);
                  if (var4 != null) {
                     if (!this.field1.fn705()) {
                        break label58;
                     }

                     ConfigHelper1.fn1(var1, var18 + 18.0F, var7 + 10.0F, var20, 2.0F, 1.0F, -14540249);
                  }

                  ConfigHelper1.fn1(var1, var18 + 18.0F, var7 + 10.0F, Math.max(2.0F, var20 * var14), 2.0F, 1.0F, var19);
               }

               var7 += var5;
            }

            var11++;
            if (var4 != null) {
               continue;
            }
         }

         this.floatVal6 = var6;
         this.floatVal7 = Math.max(var5, var7);
         break;
      }
   }

   static {
      long var0 = 2420116391851509895L;
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = "ÅÞD¤qd\tÏe0°ö\u0081\u0014Øít\tp¨!nZ\u0003";
      int var5 = "ÅÞD¤qd\tÏe0°ö\u0081\u0014Øít\tp¨!nZ\u0003".length();
      int var2 = 0;
      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var10001 = var3++;
         long var10004 = (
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
         byte var10003 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      arr2 = var6;
      arr3 = new Integer[3];
      arr1 = new class_1304[]{class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166};
   }

   private static int fn5(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31873;
      if (arr3[var3] == null) {
         arr3[var3] = (int)(arr2[var3] ^ var1);
      }

      return arr3[var3];
   }
}
