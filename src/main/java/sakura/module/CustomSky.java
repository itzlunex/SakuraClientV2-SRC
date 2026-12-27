package sakura.module;

import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_243;
import net.minecraft.class_638;
import org.joml.Vector4f;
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
import sakura.util.UtilHelper5;

public class CustomSky extends ModuleHelper31 {
   public static CustomSky field1;
   private final EventHelper3 field2 = this.fn1(
      new EventHelper3("Style", "Rose Veil", "Rose Veil", "Galaxy", "Sunset", "Deep Night", "Pastel", "Theme", "Custom")
   );
   private final ColorSetting field3 = this.fn1(new ColorSetting("Top Color", -16120288, false));
   private final ColorSetting field4 = this.fn1(new ColorSetting("Horizon Color", -10868102, false));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Stars", true));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Star Count", 800.0, 50.0, 2500.0, 50.0));
   private final NumberSetting field7 = this.fn1(new NumberSetting("Star Size", 1.0, 0.3, 3.0, 0.05, "x"));
   private final EventHelper2 field8 = this.fn1(new EventHelper2("Twinkle", true));
   private final EventHelper2 field9 = this.fn1(new EventHelper2("Milky Way", true));
   private final EventHelper2 field10 = this.fn1(new EventHelper2("Nebula", true));
   private final EventHelper2 field11 = this.fn1(new EventHelper2("Moon", true));
   private final EventHelper2 field12 = this.fn1(new EventHelper2("Rotate With Time", true));
   private final EventHelper2 field13 = this.fn1(new EventHelper2("Match Fog", true));
   private final EventHelper3 field14 = this.fn1(new EventHelper3("Visibility", "Always", "Always", "Night Only"));
   private final UtilHelper5 field15 = new UtilHelper5(1.0F, 1.5F);
   private float[] arr1 = new float[0];
   private float[] arr2 = new float[0];
   private float[] arr3 = new float[0];
   private int[] arr4 = new int[0];
   private int intVal1 = -1;
   private boolean flag1;
   private int intVal2 = -12969378;
   private float floatVal1;
   private static final float[][] arr5 = new float[8][];
   private static final float[] arr6 = fn1(0.35F, 0.55F, 0.76F);
   private static final float[] arr7 = fn1(fn1(arr6, new float[]{0.0F, 1.0F, 0.0F}));
   private static final float[] arr8 = fn1(arr6, arr7);
   public final NumberSetting field16 = this.fn1(new NumberSetting("Cloud flow", 1.0, 0.0, 3.0, 0.05));
   public final NumberSetting field17 = this.fn1(new NumberSetting("Rose light", 1.0, 0.2, 1.8, 0.05));
   public final NumberSetting field18 = this.fn1(new NumberSetting("Drifting lights", 0.75, 0.0, 1.0, 0.05));

   public float fn89() {
      Module[] var1 = Category.fn120();
      CustomSky var10000 = this;
      if (var1 != null) {
         if (!this.field5.fn705()) {
            return 0.0F;
         }

         var10000 = this;
      }

      return var10000.field6.fn718() / 800.0F;
   }

   public float fn90() {
      return this.field7.fn718();
   }

   public boolean fn91() {
      return this.field8.fn705();
   }

   public static boolean fn92() {
      Module[] var0;
      CustomSky var1;
      class_638 var6;
      label74: {
         Module[] var10000 = Category.fn120();
         var1 = field1;
         var0 = var10000;
         CustomSky var4 = var1;
         if (var0 != null) {
            if (var1 == null) {
               return false;
            }

            var4 = var1;
         }

         boolean var5 = var4.fn273();
         if (var0 == null) {
            return var5;
         }

         if (var5) {
            var6 = mcObj1.field_1687;
            if (var0 == null) {
               break label74;
            }

            if (mcObj1.field_1687 != null) {
               var6 = mcObj1.field_1687;
               break label74;
            }
         }

         return false;
      }

      long var2 = Math.floorMod(var6.method_8532(), 24000L);
      byte var7 = (byte)((var1.field14.fn98("Always")) ? 1 : 0);
      if (var0 != null) {
         if (var7 == 0) {
            long var8;
            int var10 = (var8 = var2 - 12600L) == 0L ? 0 : (var8 < 0L ? -1 : 1);
            if (var0 != null) {
               if (var10 <= 0) {
                  return false;
               }

               long var9;
               var10 = (var9 = var2 - 23400L) == 0L ? 0 : (var9 < 0L ? -1 : 1);
            }

            if (var0 == null) {
               return (var10 != 0);
            }

            if (var10 >= 0) {
               return false;
            }
         }

         var7 = 1;
      }

      return var7 != 0;
   }

   public CustomSky() {
      super("Custom Sky", "Galaxies, stars, the moon and custom sky colors", Category.field2, SubCategory.field28);
      field1 = this;
      this.field11.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field2.fn98("Rose Veil");
         if (var1 != null) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.field10.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field2.fn98("Rose Veil");
         if (var1 != null) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.field12.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field2.fn98("Rose Veil");
         if (var1 != null) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.field3.fn1(() -> this.field2.fn98("Custom"));
      this.field4.fn1(() -> this.field2.fn98("Custom"));
      this.field6.fn1(this.field5::fn705);
      this.field7.fn1(this.field5::fn705);
      this.field8.fn1(this.field5::fn705);
      this.field9.fn1(() -> {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field5.fn705();
         if (var1 != null) {
            if (!var10000) {
               return false;
            }

            var10000 = this.field2.fn98("Rose Veil");
         }

         return var1 == null ? var10000 : !var10000;
      });
   }

   @Override
   public String fn84() {
      return this.field2.fn724();
   }

   private static float[] fn1(float... var0) {
      float var1 = (float)Math.sqrt(var0[0] * var0[0] + var0[1] * var0[1] + var0[2] * var0[2]);
      return new float[]{var0[0] / var1, var0[1] / var1, var0[2] / var1};
   }

   private static float[] fn1(float[] var0, float[] var1) {
      return new float[]{var0[1] * var1[2] - var0[2] * var1[1], var0[2] * var1[0] - var0[0] * var1[2], var0[0] * var1[1] - var0[1] * var1[0]};
   }

   private void fn1(int var1, boolean var2) {
      float var22 = 0.0F;
      Random var4 = new Random(24301L);
      this.arr1 = new float[var1 * 3];
      this.arr2 = new float[var1];
      Module[] var10000 = Category.fn120();
      this.arr3 = new float[var1];
      this.arr4 = new int[var1];
      int var5 = 0;
      Module[] var3 = var10000;

      while (true) {
         if (var5 < var1) {
            if (var3 == null) {
               break;
            }

            float var14;
            float var15;
            float var16;
            label55: {
               label54: {
                  int var20 = ((var2) ? 1 : 0);
                  if (var3 != null) {
                     if (!var2) {
                        break label54;
                     }

                     var20 = var5 % 5;
                  }

                  if (var20 < 2) {
                     double var9 = var4.nextDouble() * Math.PI * 2.0;
                     double var11 = var4.nextGaussian() * 0.07;
                     var14 = (float)(arr7[0] * Math.cos(var9) + arr8[0] * Math.sin(var9) + arr6[0] * var11);
                     var15 = (float)(arr7[1] * Math.cos(var9) + arr8[1] * Math.sin(var9) + arr6[1] * var11);
                     var16 = (float)(arr7[2] * Math.cos(var9) + arr8[2] * Math.sin(var9) + arr6[2] * var11);
                     float var13 = (float)Math.sqrt(var14 * var14 + var15 * var15 + var16 * var16);
                     var14 /= var13;
                     var15 /= var13;
                     var16 /= var13;
                     if (var3 != null) {
                        break label55;
                     }
                  }
               }

               var15 = var4.nextFloat() * 2.0F - 1.0F;
               double var17 = var4.nextDouble() * Math.PI * 2.0;
               float var19 = (float)Math.sqrt(1.0F - var15 * var15);
               var14 = (float)Math.cos(var17) * var19;
               var16 = (float)Math.sin(var17) * var19;
            }

            float var21;
            label45: {
               this.arr1[var5 * 3] = var14;
               this.arr1[var5 * 3 + 1] = var15;
               this.arr1[var5 * 3 + 2] = var16;
               float var18 = var4.nextFloat();
               var21 = var18;
               float var10003 = 0.04F;
               if (var3 != null) {
                  if (var18 < 0.04F) {
                     var21 = 1.8F + var4.nextFloat() * 0.9F;
                     break label45;
                  }

                  var21 = 0.55F;
                  var10003 = var4.nextFloat() * 0.55F;
               }

               var21 += var10003;
            }

            label39: {
               this.arr2[var5] = var21;
               this.arr3[var5] = var4.nextFloat() * 6.28F;
               float var10 = var4.nextFloat();
               float var23;
               var22 = (var23 = var10 - 0.7F) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
               if (var3 != null) {
                  if (var22 < 0) {
                     var22 = -1;
                     break label39;
                  }

                  float var24;
                  var22 = (var24 = var10 - 0.85F) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1);
               }

               if (var3 != null) {
                  var22 = var22 < 0 ? -4664065 : -7504;
               }
            }

            this.arr4[var5] = (int)var22;
            var5++;
            if (var3 != null) {
               continue;
            }
         }

         this.intVal1 = var1;
         this.flag1 = (var2 );
         break;
      }
   }

   public boolean fn93() {
      Module[] var1 = Category.fn120();
      boolean var10000 = this.field2.fn98("Rose Veil");
      if (var1 != null) {
         if (var10000) {
            return false;
         }

         var10000 = this.field11.fn705();
      }

      return var1 == null ? var10000 : var10000;
   }

   public boolean fn94() {
      Module[] var1 = Category.fn120();
      boolean var10000 = this.field2.fn98("Rose Veil");
      if (var1 != null) {
         if (var10000) {
            return false;
         }

         var10000 = this.field12.fn705();
      }

      return var1 == null ? var10000 : var10000;
   }

   public boolean fn95() {
      Module[] var1 = Category.fn120();
      boolean var10000 = this.field2.fn98("Rose Veil");
      if (var1 != null) {
         if (!var10000) {
            var10000 = this.field10.fn705();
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
   }

   public boolean fn96() {
      Module[] var1 = Category.fn120();
      boolean var10000 = this.field2.fn98("Rose Veil");
      if (var1 != null) {
         if (var10000) {
            return false;
         }

         var10000 = this.field9.fn705();
      }

      return var1 == null ? var10000 : var10000;
   }

   public int fn19(int var1) {
      Module[] var2;
      int var5;
      Module[] var10000 = Category.fn120();
      String var3 = this.field2.fn724();
      var2 = var10000;
      byte var4 = -1;
      var5 = var3.hashCode();
      label182:
      if (var2 != null) {
         switch (var5) {
            case -1104543772:
               var5 = ((var3.equals("Deep Night")) ? 1 : 0);
               if (var2 == null) {
                  break label182;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 0;
               if (var2 != null) {
                  break;
               }
            case 2125565744:
               var5 = ((var3.equals("Galaxy")) ? 1 : 0);
               if (var2 == null) {
                  break label182;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 1;
               if (var2 != null) {
                  break;
               }
            case -1807305034:
               var5 = ((var3.equals("Sunset")) ? 1 : 0);
               if (var2 == null) {
                  break label182;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 2;
               if (var2 != null) {
                  break;
               }
            case -1911512999:
               var5 = ((var3.equals("Pastel")) ? 1 : 0);
               if (var2 == null) {
                  break label182;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 3;
               if (var2 != null) {
                  break;
               }
            case 80774569:
               var5 = ((var3.equals("Theme")) ? 1 : 0);
               if (var2 == null) {
                  break label182;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 4;
               if (var2 != null) {
                  break;
               }
            case 2029746065:
               var5 = ((var3.equals("Custom")) ? 1 : 0);
               if (var2 == null) {
                  break label182;
               }

               if (var5 != 0) {
                  var4 = 5;
               }
         }

         var5 = var4;
      }

      if (var2 != null) {
         switch (var5) {
            case 0:
               var5 = var1;
               if (var2 != null) {
                  if (var1 == 0) {
                     return 66325;
                  }

                  var5 = var1;
               }

               if (var2 != null) {
                  var5 = var5 == 1 ? 729694 : 4623871;
               }

               return var5;
            case 1:
               var5 = var1;
               if (var2 != null) {
                  if (var1 == 0) {
                     return 590625;
                  }

                  var5 = var1;
               }

               if (var2 != null) {
                  var5 = var5 == 1 ? 5645204 : 8576511;
               }

               return var5;
            case 2:
               var5 = var1;
               if (var2 != null) {
                  if (var1 == 0) {
                     return 2166339;
                  }

                  var5 = var1;
               }

               if (var2 != null) {
                  var5 = var5 == 1 ? 11741543 : 16751161;
               }

               return var5;
            case 3:
               var5 = var1;
               if (var2 != null) {
                  if (var1 == 0) {
                     return 4404583;
                  }

                  var5 = var1;
               }

               if (var2 != null) {
                  var5 = var5 == 1 ? 14324683 : 10480378;
               }

               return var5;
            case 4:
               var5 = var1;
               if (var2 != null) {
                  if (var1 == 0) {
                     return 591636;
                  }

                  var5 = var1;
               }

               if (var2 != null) {
                  var5 = var5 == 1 ? SakuraBootstrap.fn625().fn648() : SakuraBootstrap.fn625().fn649();
               }

               return var5;
            case 5:
               var5 = var1;
               if (var2 != null) {
                  if (var1 == 0) {
                     return this.field3.fn722();
                  }

                  var5 = var1;
               }

               byte var10001 = 1;
               if (var2 != null) {
                  if (var5 == 1) {
                     return this.field4.fn722();
                  }

                  var5 = this.field4.fn722();
                  var10001 = -1;
               }

               return UtilHelper3_2.fn1(var5, var10001, 0.55F);
            default:
               var5 = var1;
         }
      }

      if (var2 != null) {
         if (var5 == 0) {
            return 788757;
         }

         var5 = var1;
      }

      if (var2 != null) {
         var5 = var5 == 1 ? 2690851 : 16745110;
      }

      return var5;
   }

   private int[] fn97() {
      Module[] var1 = Category.fn120();
      int var10000 = ((UtilHelper3.fn28()) ? 1 : 0);
      if (var1 != null) {
         if (var10000 == 0) {
            String var2 = this.field2.fn724();
            byte var4 = -1;
            var10000 = var2.hashCode();
            label69:
            if (var1 != null) {
               switch (var10000) {
                  case -1807305034:
                     var10000 = ((var2.equals("Sunset")) ? 1 : 0);
                     if (var1 == null) {
                        break label69;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var4 = 0;
                     if (var1 != null) {
                        break;
                     }
                  case -1104543772:
                     var10000 = ((var2.equals("Deep Night")) ? 1 : 0);
                     if (var1 == null) {
                        break label69;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var4 = 1;
                     if (var1 != null) {
                        break;
                     }
                  case -1911512999:
                     var10000 = ((var2.equals("Pastel")) ? 1 : 0);
                     if (var1 == null) {
                        break label69;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var4 = 2;
                     if (var1 != null) {
                        break;
                     }
                  case 80774569:
                     var10000 = ((var2.equals("Theme")) ? 1 : 0);
                     if (var1 == null) {
                        break label69;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var4 = 3;
                     if (var1 != null) {
                        break;
                     }
                  case 2029746065:
                     var10000 = ((var2.equals("Custom")) ? 1 : 0);
                     if (var1 == null) {
                        break label69;
                     }

                     if (var10000 != 0) {
                        var4 = 4;
                     }
               }

               var10000 = var4;
            }

            if (var1 != null) {
               switch (var10000) {
                  case 0:
                     return new int[]{-14019552, -30116, -11916690, -15461830};
                  case 1:
                     return new int[]{-16645110, -15851972, -16512484, -16711160};
                  case 2:
                     return new int[]{-7701848, -14108, -5785345, -9532161};
                  case 3:
                     int var7 = SakuraBootstrap.fn625().fn648();
                     int var8 = SakuraBootstrap.fn625().fn649();
                     return new int[]{
                        UtilHelper3_2.fn4(var7, 0.85F), UtilHelper3_2.fn4(var7, 0.35F), UtilHelper3_2.fn4(var8, 0.7F), UtilHelper3_2.fn4(var8, 0.9F)
                     };
                  case 4:
                     int var5 = this.field3.fn722();
                     int var6 = this.field4.fn722();
                     return new int[]{UtilHelper3_2.fn4(var6, 0.7F), var6, UtilHelper3_2.fn1(var5, var6, 0.35F), var5};
                  default:
                     var10000 = 4;
               }
            }

            int[] var11 = new int[var10000];
            var11[0] = -16317169;
            var11[1] = -12969378;
            var11[2] = -15923162;
            var11[3] = -16514292;
            return var11;
         }

         var10000 = 4;
      }

      int[] var9 = new int[var10000];
      var9[0] = UtilHelper3_2.fn4(UtilHelper3.fn4(0.0F), 0.85F);
      var9[1] = UtilHelper3_2.fn4(UtilHelper3.fn4(0.0F), 0.3F);
      var9[2] = UtilHelper3_2.fn4(UtilHelper3.fn4(0.35F), 0.65F);
      var9[3] = UtilHelper3_2.fn4(UtilHelper3.fn4(0.6F), 0.88F);
      return var9;
   }

   private int[] fn98() {
      Module[] var1 = Category.fn120();
      int var10000 = ((UtilHelper3.fn28()) ? 1 : 0);
      if (var1 != null) {
         if (var10000 == 0) {
            String var2 = this.field2.fn724();
            byte var4 = -1;
            var10000 = var2.hashCode();
            label68:
            if (var1 != null) {
               switch (var10000) {
                  case -1807305034:
                     var10000 = ((var2.equals("Sunset")) ? 1 : 0);
                     if (var1 == null) {
                        break label68;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var4 = 0;
                     if (var1 != null) {
                        break;
                     }
                  case -1104543772:
                     var10000 = ((var2.equals("Deep Night")) ? 1 : 0);
                     if (var1 == null) {
                        break label68;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var4 = 1;
                     if (var1 != null) {
                        break;
                     }
                  case -1911512999:
                     var10000 = ((var2.equals("Pastel")) ? 1 : 0);
                     if (var1 == null) {
                        break label68;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var4 = 2;
                     if (var1 != null) {
                        break;
                     }
                  case 80774569:
                     var10000 = ((var2.equals("Theme")) ? 1 : 0);
                     if (var1 == null) {
                        break label68;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var4 = 3;
                     if (var1 != null) {
                        break;
                     }
                  case 2029746065:
                     var10000 = ((var2.equals("Custom")) ? 1 : 0);
                     if (var1 == null) {
                        break label68;
                     }

                     if (var10000 != 0) {
                        var4 = 4;
                     }
               }

               var10000 = var4;
            }

            if (var1 != null) {
               switch (var10000) {
                  case 0:
                     return new int[]{-34198, -4956929, -19620};
                  case 1:
                     return new int[]{-13673473, -14702337, -10732289};
                  case 2:
                     return new int[]{-1, -10516, -2693889};
                  case 3:
                  case 4:
                     return new int[]{
                        SakuraBootstrap.fn625().fn648(), SakuraBootstrap.fn625().fn649(), UtilHelper3_2.fn1(SakuraBootstrap.fn625().fn648(), -1, 0.3F)
                     };
                  default:
                     var10000 = 3;
               }
            }

            int[] var7 = new int[var10000];
            var7[0] = -45096;
            var7[1] = -8761345;
            var7[2] = -12612609;
            return var7;
         }

         var10000 = 3;
      }

      int[] var5 = new int[var10000];
      var5[0] = UtilHelper3.fn4(0.0F);
      var5[1] = UtilHelper3.fn4(0.4F);
      var5[2] = UtilHelper3.fn4(0.8F);
      return var5;
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      CustomSky var57 = null;
      int var51 = 0;
      UtilHelper5 var52 = null;
      int var54 = 0;
      float var55 = 0.0F;
      Module[] var3 = Category.fn120();
      class_638 var10000 = mcObj1.field_1687;
      if (var3 != null) {
         if (mcObj1.field_1687 != null) {
            this.floatVal1 = fn92() ? 1.0F : 0.0F;
            this.intVal2 = this.fn19(1);
            if (var3 != null) {
               return;
            }
         }

         var10000 = mcObj1.field_1687;
      }

      if (var3 != null) {
         if (var10000 == null) {
            return;
         }

         var10000 = mcObj1.field_1687;
      }

      long var4;
      label231: {
         label247: {
            var4 = Math.floorMod(var10000.method_8532(), 24000L);
            long var68;
            var51 = (var68 = var4 - 12600L) == 0L ? 0 : (var68 < 0L ? -1 : 1);
            if (var3 != null) {
               if (var51 <= 0) {
                  break label247;
               }

               long var69;
               var51 = (var69 = var4 - 23400L) == 0L ? 0 : (var69 < 0L ? -1 : 1);
            }

            if (var3 == null) {
               break label231;
            }

            if (var51 < 0) {
               var51 = 1;
               break label231;
            }
         }

         var51 = 0;
      }

      float var63;
      label220: {
         label219: {
            int var6 = var51;
            var52 = this.field15;
            int var10001 = ((this.field14.fn98("Always")) ? 1 : 0);
            if (var3 != null) {
               if (var10001 != 0) {
                  break label219;
               }

               var10001 = var6;
            }

            if (var10001 == 0) {
               var63 = 0.0F;
               break label220;
            }
         }

         var63 = 1.0F;
      }

      float var7 = var52.fn5(var63);
      this.floatVal1 = var7;
      float var53 = var7;
      if (var3 != null) {
         if (var7 < 0.01F) {
            return;
         }

         var53 = mcObj1.field_1773.method_32796();
      }

      float var9;
      class_243 var14;
      float var17;
      float var18;
      float var19;
      label205: {
         label248: {
            float var8 = var53;
            var9 = Math.min(var8 * 0.85F, Math.max(180.0F, mcObj1.field_1690.method_38521() * 16 * 1.2F));
            int[] var10 = this.fn97();
            this.intVal2 = var10[1];
            int var11 = Math.round(250.0F * var7);
            float[] var12 = new float[]{-var9 * 0.35F, -var9 * 0.03F, var9 * 0.02F, var9 * 0.3F, var9 * 0.95F};
            int[] var13 = new int[]{
               UtilHelper3_2.fn3(var10[0], var11),
               UtilHelper3_2.fn3(UtilHelper3_2.fn1(var10[0], var10[1], 0.6F), var11),
               UtilHelper3_2.fn3(var10[1], var11),
               UtilHelper3_2.fn3(var10[2], var11),
               UtilHelper3_2.fn3(var10[3], var11)
            };
            WorldFxRenderer.fn1(var9, var12, var13);
            var14 = WorldFxRenderer.fn657();
            double var15 = this.field12.fn705() ? var4 / 24000.0 * Math.PI * 2.0 : 0.7;
            var17 = (float)Math.cos(var15);
            var18 = (float)Math.sin(var15);
            var19 = UtilHelper1.fn20();
            var54 = ((this.field2.fn98("Pastel")) ? 1 : 0);
            if (var3 != null) {
               if (var54 == 0) {
                  break label248;
               }

               var54 = ((UtilHelper3.fn28()) ? 1 : 0);
            }

            if (var3 == null) {
               break label205;
            }

            if (var54 == 0) {
               var54 = 1;
               break label205;
            }
         }

         var54 = 0;
      }

      byte var20;
      var20 = (byte)((byte)(var54));
      var55 = ((this.field10.fn705()) ? 1.0F : 0.0F);
      label184:
      if (var3 != null) {
         if (var55 != 0) {
            int[] var21 = this.fn98();
            int var22 = 0;

            while (var22 < arr5.length) {
               float[] var23 = fn1(arr5[var22], var17, var18);
               if (var3 != null) {
                  float var70;
                  var55 = (var70 = var23[1] - -0.2F) == 0.0F ? 0 : (var70 < 0.0F ? -1 : 1);
                  if (var3 == null) {
                     break label184;
                  }

                  if (var55 >= 0) {
                     float var24 = UtilHelper5.fn10((var23[1] + 0.2F) / 0.35F);
                     int var25 = var21[var22 % var21.length];
                     float var26 = var9 * (0.5F + 0.15F * (float)Math.sin(var22 * 1.7));
                     double var64 = var14.field_1352 + var23[0] * var9 * 0.96;
                     double var10002 = var14.field_1351 + var23[1] * var9 * 0.96;
                     double var10003 = var14.field_1350 + var23[2] * var9 * 0.96;
                     float var10005 = var22;
                     float var10007 = 0.3F * var7;
                     float var10008 = var24;
                     if (var3 != null) {
                        var10007 *= var24;
                        var10008 = var20 != 0 ? 0.6F : 1.0F;
                     }

                     WorldFxRenderer.fn2(NetEnum2.field1, var64, var10002, var10003, var26, var10005, UtilHelper3_2.fn2(var25, var10007 * var10008), true);
                  }

                  var22++;
               }

               if (var3 == null) {
                  break;
               }
            }
         }

         var55 = ((this.field5.fn705()) ? 1.0F : 0.0F);
      }

      label134:
      if (var3 != null) {
         if (var55 != 0) {
            var55 = var20;
            if (var3 == null) {
               break label134;
            }

            if (var20 == 0) {
               int var39;
               label172: {
                  label171: {
                     label170: {
                        var39 = this.field6.fn719();
                        int var56 = var39;
                        int var65 = this.intVal1;
                        if (var3 != null) {
                           if (var39 != this.intVal1) {
                              break label170;
                           }

                           var57 = this;
                           if (var3 == null) {
                              break label171;
                           }

                           var56 = ((this.field9.fn705()) ? 1 : 0);
                           var65 = ((this.flag1) ? 1 : 0);
                        }

                        if (var56 == var65) {
                           break label172;
                        }
                     }

                     var57 = this;
                  }

                  var57.fn1(var39, this.field9.fn705());
               }

               float var41 = var9 * 0.012F * this.field7.fn718();
               boolean var43 = this.field8.fn705();
               byte var45 = (byte)((UtilHelper3.fn28()) ? 1 : 0);
               float[] var46 = new float[3];
               int var48 = 0;

               while (var48 < var39) {
                  float var27 = this.arr1[var48 * 3];
                  float var28 = this.arr1[var48 * 3 + 1];
                  float var29 = this.arr1[var48 * 3 + 2];
                  var46[0] = var27;
                  var46[1] = var28 * var17 - var29 * var18;
                  var46[2] = var28 * var18 + var29 * var17;
                  label156:
                  if (var3 != null) {
                     float var71;
                     var55 = (var71 = var46[1] - -0.08F) == 0.0F ? 0 : (var71 < 0.0F ? -1 : 1);
                     if (var3 == null) {
                        break label134;
                     }

                     if (var55 >= 0) {
                        float var30 = UtilHelper5.fn10((var46[1] + 0.08F) / 0.25F);
                        float var58 = var7;
                        var63 = var30;
                        if (var3 != null) {
                           var58 = var7 * var30;
                           var63 = var43 ? 0.55F + 0.45F * (float)Math.sin(var19 * (1.5F + this.arr2[var48]) + this.arr3[var48]) : 1.0F;
                        }

                        float var31 = var58 * var63;
                        if (var3 == null) {
                           break label156;
                        }

                        label151:
                        if (!(var31 < 0.02F)) {
                           int var59 = var45;
                           if (var3 != null) {
                              var59 = var45 != 0 ? UtilHelper3_2.fn1(this.arr4[var48], UtilHelper3.fn4(var48 * 0.003F), 0.5F) : this.arr4[var48];
                           }

                           int var32;
                           double var33;
                           double var35;
                           double var37;
                           label148: {
                              var32 = var59;
                              var33 = var14.field_1352 + var46[0] * var9 * 0.97;
                              var35 = var14.field_1351 + var46[1] * var9 * 0.97;
                              var37 = var14.field_1350 + var46[2] * var9 * 0.97;
                              if (var3 != null) {
                                 if (!(this.arr2[var48] > 1.5F)) {
                                    break label148;
                                 }

                                 WorldFxRenderer.fn2(
                                    NetEnum2.field12,
                                    var33,
                                    var35,
                                    var37,
                                    var41 * this.arr2[var48] * 2.2F,
                                    this.arr3[var48],
                                    UtilHelper3_2.fn2(var32, var31),
                                    true
                                 );
                              }

                              if (var3 != null) {
                                 break label151;
                              }
                           }

                           WorldFxRenderer.fn2(NetEnum2.field2, var33, var35, var37, var41 * this.arr2[var48], 0.0F, UtilHelper3_2.fn2(var32, var31), true);
                        }
                     }

                     var48++;
                  }

                  if (var3 == null) {
                     break;
                  }
               }
            }
         }

         var55 = ((this.field11.fn705()) ? 1.0F : 0.0F);
      }

      if (var3 != null) {
         if (var55 == 0) {
            return;
         }

         var55 = 3;
      }

      float[] var60 = new float[(int)var55];
      var60[0] = -0.45F;
      var60[1] = 0.62F;
      var60[2] = -0.64F;
      float[] var40 = fn1(fn1(var60), var17, var18);
      float var61 = var40[1];
      var63 = -0.1F;
      if (var3 != null) {
         if (!(var61 > -0.1F)) {
            return;
         }

         var61 = UtilHelper5.fn10((var40[1] + 0.1F) / 0.2F);
         var63 = var7;
      }

      float var42 = var61 * var63;
      double var44 = var14.field_1352 + var40[0] * var9 * 0.9;
      double var47 = var14.field_1351 + var40[1] * var9 * 0.9;
      double var49 = var14.field_1350 + var40[2] * var9 * 0.9;
      int var62 = ((UtilHelper3.fn28()) ? 1 : 0);
      if (var3 != null) {
         var62 = var62 != 0 ? UtilHelper3_2.fn1(-724506, UtilHelper3.fn4(0.2F), 0.35F) : -724506;
      }

      int var50 = var62;
      WorldFxRenderer.fn2(NetEnum2.field1, var44, var47, var49, var9 * 0.32F, 0.0F, UtilHelper3_2.fn2(var50, 0.22F * var42), true);
      WorldFxRenderer.fn2(NetEnum2.field5, var44, var47, var49, var9 * 0.1F, -0.35F, UtilHelper3_2.fn2(var50, var42), false);
   }

   private static float[] fn1(float[] var0, float var1, float var2) {
      return new float[]{var0[0], var0[1] * var1 - var0[2] * var2, var0[1] * var2 + var0[2] * var1};
   }

   public static void fn1(Vector4f var0) {
      Module[] var10000 = Category.fn120();
      CustomSky var2 = field1;
      Module[] var1 = var10000;
      CustomSky var5 = var2;
      if (var1 != null) {
         if (var2 == null) {
            return;
         }

         var5 = var2;
      }

      int var6 = ((var5.fn273()) ? 1 : 0);
      if (var1 != null) {
         if (var6 == 0) {
            return;
         }

         var6 = ((var2.field13.fn705()) ? 1 : 0);
      }

      if (var1 != null) {
         if (var6 == 0) {
            return;
         }

         float var7;
         var6 = (var7 = var2.floatVal1 - 0.01F) == 0.0F ? 0 : (var7 < 0.0F ? -1 : 1);
      }

      if (var1 != null) {
         if (var6 < 0) {
            return;
         }

         var6 = var2.intVal2;
      }

      int var3 = var6;
      float var4 = 0.85F * var2.floatVal1;
      var0.set(
         var0.x + (UtilHelper3_2.fn11(var3) / 255.0F - var0.x) * var4,
         var0.y + (UtilHelper3_2.fn12(var3) / 255.0F - var0.y) * var4,
         var0.z + (UtilHelper3_2.fn13(var3) / 255.0F - var0.z) * var4,
         var0.w
      );
   }

   static {
      for (int var23 = 0; var23 < arr5.length; var23++) {
         double var24 = (double)var23 / arr5.length * Math.PI * 2.0 + 0.4;
         float[] var26 = new float[3];

         for (int var27 = 0; var27 < 3; var27++) {
            var26[var27] = (float)(arr7[var27] * Math.cos(var24) + arr8[var27] * Math.sin(var24) + arr6[var27] * 0.06 * Math.sin(var23 * 2.3));
         }

         arr5[var23] = fn1(var26);
      }
   }
}
