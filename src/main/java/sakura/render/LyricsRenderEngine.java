package sakura.render;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_638;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import sakura.event.ColorSetting;
import sakura.module.Module;
import sakura.module.SkyLyrics;
import sakura.net.NetEnum2;
import sakura.net.WorldFxRenderer;
import sakura.screen.GuiBlurController;
import sakura.util.LrcParser;
import sakura.util.LyricLine;

public final class LyricsRenderEngine {
   private final IdentityHashMap<Object, Boolean> field1;
   public static LyricsRenderEngine field2;
   private final class_310 mcObj1;
   public final SkyLyrics field3;
   private final RenderHelper5 field4;
   private final ArrayList<RenderHelper2> field5;
   private int intVal1;
   private int intVal2;
   private List<int[]> list1;
   private RenderRecord2 field6;
   private final Random field7;
   private long longVal1;
   private long longVal2;
   private Object field8;
   private int intVal3;
   private int intVal4;
   private class_243 mcObj2;
   private class_243 mcObj3;
   private final ArrayDeque<RenderHelper8> field9;
   private String str1;
   private int intVal5;
   private long longVal3;
   private long longVal4;
   private RenderEnum4_2 field10;
   private RenderEnum3 field11;
   private class_243 mcObj4;
   private long longVal5;
   private int intVal6;
   private double doubleVal1;
   private double doubleVal2;
   private double doubleVal3;
   public String str2;
   private RenderHelper1 field12;
   private RenderRecord2 field13;
   private RenderRecord2 field14;
   private String str3;
   private long longVal6;
   private long longVal7;
   private class_243 mcObj5;
   private class_243 mcObj6;
   private Object field15;
   private double doubleVal4;
   private double doubleVal5;
   private boolean flag1;
   private double doubleVal6;
   public int intVal7;
   public String str4;
   public int intVal8;
   public long longVal8;
   public String str5;
   private double[][] arr1;
   private double doubleVal7;
   private double doubleVal8;
   private static Module[] arr2;

   private long fn1(RenderHelper5 var1) {
      long var3 = Math.max(0L, var1.fn671() + Integer.valueOf(this.field3.field38.fn719()).intValue());
      Module[] _op10000 = fn693();
      long var5 = System.nanoTime();
      Module[] var2 = _op10000;
      long var13 = this.longVal1;
      if (var2 == null) {
         if (this.longVal1 >= 0L && var1.flag3) {
            double var9;
            label20: {
               double var7 = Math.max(0.0, (var5 - this.longVal2) / 1000000.0);
               var9 = this.longVal1 + var7;
               double var11 = var3 - var9;
               double var14 = Math.abs(var11);
               double var10001 = 900.0;
               if (var2 == null) {
                  if (var14 > 900.0) {
                     var9 = var3;
                     if (var2 == null) {
                        break label20;
                     }
                  }

                  var14 = var9;
                  var10001 = var11 * (1.0 - Math.exp(-var7 / 400.0));
               }

               var9 = var14 + var10001;
            }

            this.longVal1 = Math.max(0L, Math.round(var9));
            this.longVal2 = var5;
            return this.longVal1;
         }

         this.longVal1 = var3;
         this.longVal2 = var5;
         var13 = var3;
      }

      return var13;
   }

   public int fn677() {
      return this.field5.size();
   }

   private boolean fn678() {
      Module[] var1 = fn693();
      boolean var10000_b = this.field3.field45.fn705();
      Object var10000 = null;
      if (var1 == null) {
         if (!var10000_b) {
            return false;
         }

         var10000 = this.field3.field46.fn724();
      }

      var10000 = RenderEnum1.valueOf((String)var10000);
      if (var1 == null) {
         if (var10000 != RenderEnum1.Sentence) {
            return false;
         }

         var10000 = this.field3.field7.fn724();
      }

      return RenderEnum4_2.valueOf((String)var10000) == RenderEnum4_2.SpawnAhead;
   }

   private String fn93(String var1) {
      Module[] var2 = fn693();
      boolean var10000 = this.fn678();
      if (var2 == null) {
         if (!var10000) {
            return var1;
         }

         var10000 = this.field3.field51.fn705();
      }

      return var10000 ? var1.toUpperCase(Locale.ROOT) : var1;
   }

   private void fn679() {
      Module[] _op10000 = fn693();
      class_243 var2 = RenderHelper10.fn3(this.mcObj1.field_1724);
      Module[] var1 = _op10000;
      LyricsRenderEngine var4 = this;
      if (var1 == null) {
         if (this.mcObj2 != null) {
            class_243 var5;
            label20: {
               class_243 var3 = var2.method_1020(this.mcObj2).method_1021(20.0);
               var5 = var3;
               if (var1 == null) {
                  if (var3.method_1027() > 14400.0) {
                     var5 = class_243.field_1353;
                     break label20;
                  }

                  var5 = this.mcObj3;
               }

               var5 = var5.method_35590(var3, 0.3);
            }

            this.mcObj3 = var5;
         }

         var4 = this;
      }

      var4.mcObj2 = var2;
   }

   public double fn680() {
      return this.mcObj3.method_1033();
   }

   public int fn681() {
      return this.field9.size();
   }

   public LyricsRenderEngine(SkyLyrics var1) {
      Module[] _op10000 = fn693();
      this.field1 = new IdentityHashMap<>();
      Module[] var2 = _op10000;
      this.mcObj1 = class_310.method_1551();
      this.field4 = new RenderHelper5(this);
      this.field3 = var1;
      this.field5 = new ArrayList<>();
      this.intVal1 = -1;
      this.list1 = List.of();
      this.field7 = new Random();
      this.longVal1 = -1L;
      this.intVal3 = -1;
      this.intVal4 = -1;
      this.mcObj3 = class_243.field_1353;
      this.field9 = new ArrayDeque<>();
      this.str1 = "";
      this.intVal5 = -1;
      this.str2 = "Waiting";
      this.str3 = "";
      this.str4 = "";
      this.intVal8 = -1;
      this.arr1 = new double[0][];
      field2 = this;
      if (var2 != null) {
         Module.fn2(new int[1]);
      }
   }

   public static int fn1(List<LyricLine> var0, long var1) {
      int var6 = 0;
      Module[] _op10000 = fn693();
      int var4 = -1;
      Module[] var3 = _op10000;
      int var5 = 0;

      while (true) {
         label32:
         if (var5 < var0.size()) {
            long var7;
            var6 = (var7 = ((LyricLine)var0.get(var5)).longVal1 - 0L) == 0L ? 0 : (var7 < 0L ? -1 : 1);
            if (var3 != null) {
               break;
            }

            if (var3 == null) {
               if (var6 < 0) {
                  return -1;
               }

               long var8;
               var6 = (var8 = ((LyricLine)var0.get(var5)).longVal1 - var1) == 0L ? 0 : (var8 < 0L ? -1 : 1);
            }

            if (var3 == null) {
               if (var6 > 0 && var3 == null) {
                  break label32;
               }

               var6 = var5++;
            }

            var4 = var6;
            if (var3 == null) {
               continue;
            }
         }

         var6 = var4;
         break;
      }

      return var6;
   }

   public class_243 fn682() {
      return this.mcObj6;
   }

   public long fn683() {
      Module[] var1 = fn693();
      RenderHelper1 var10000 = this.field12;
      if (var1 == null) {
         if (this.field12 == null) {
            return 0L;
         }

         var10000 = this.field12;
      }

      return var10000.longVal2;
   }

   public void fn684() {
      this.mcObj6 = null;
      this.mcObj5 = null;
      this.longVal5 = 0L;
      this.doubleVal6 = this.mcObj1.field_1773.method_19418().method_19330();
   }

   private class_243 fn685() {
      double var1 = Math.toRadians(this.mcObj1.field_1773.method_19418().method_19330());
      return RenderHelper10.fn3(this.mcObj1.field_1724)
         .method_1031(-Math.sin(var1) * this.field3.field15.fn724(), this.field3.field14.fn724(), Math.cos(var1) * this.field3.field15.fn724());
   }

   private boolean fn7(int var1, int var2, int var3) {
      Module[] _op10000 = fn693();
      class_2338 var5 = new class_2338(var1, var2, var3);
      Module[] var4 = _op10000;
      class_638 var7 = this.mcObj1.field_1687;
      if (var4 == null) {
         if (!this.mcObj1.field_1687.method_8393(var1 >> 4, var3 >> 4)) {
            return false;
         }

         var7 = this.mcObj1.field_1687;
      }

      class_265 var6 = var7.method_8320(var5).method_26220(this.mcObj1.field_1687, var5);
      int var8 = ((var6.method_1110()) ? 1 : 0);
      if (var4 == null) {
         if (var8 != 0) {
            return false;
         }

         double var9;
         var8 = (var9 = var6.method_1105(class_2351.field_11052) - 0.98) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
      }

      if (var4 == null) {
         if (var8 <= 0) {
            return false;
         }

         var8 = ((this.mcObj1.field_1687.method_8320(var5.method_10084()).method_26220(this.mcObj1.field_1687, var5.method_10084()).method_1110()) ? 1 : 0);
      }

      if (var4 == null) {
         if (var8 == 0) {
            return false;
         }

         var8 = ((this.mcObj1.field_1687.method_8320(var5.method_10086(2)).method_26220(this.mcObj1.field_1687, var5.method_10086(2)).method_1110()) ? 1 : 0);
      }

      if (var4 != null) {
         return (var8 != 0);
      } else {
         return (var8 != 0);
      }
   }

   private class_243 fn686() {
      int var11 = 0;
      Module[] var1 = fn693();
      LyricsRenderEngine var10000 = this;
      if (var1 == null) {
         label54:
         if (RenderEnum4_2.valueOf(this.field3.field7.fn724()) == RenderEnum4_2.World) {
            label68: {
               RenderEnum3 var9 = RenderEnum3.valueOf(this.field3.field8.fn724());
               RenderEnum3 var10001 = RenderEnum3.ArenaCenter;
               if (var1 == null) {
                  if (var9 == RenderEnum3.ArenaCenter) {
                     break label54;
                  }

                  var10000 = this;
                  if (var1 != null) {
                     break label68;
                  }

                  var9 = RenderEnum3.valueOf(this.field3.field8.fn724());
                  var10001 = RenderEnum3.Ahead;
               }

               if (var9 == var10001) {
                  this.str2 = "Manual centre";
                  this.longVal5 = 0L;
                  return new class_243(this.field3.field10.fn724(), this.field3.field11.fn724() + this.field3.field14.fn724(), this.field3.field12.fn724());
               }

               var10000 = this;
            }

            int var2 = var10000.mcObj1.field_1724.method_31477();
            int var3 = this.mcObj1.field_1724.method_31479();
            int var4 = this.mcObj1.field_1724.method_31478() - 1;
            int var5 = Math.max(this.mcObj1.field_1687.method_31607(), var4 - 96);

            while (true) {
               if (var4 > var5) {
                  var11 = ((this.fn7(var2, var4, var3)) ? 1 : 0);
                  if (var1 != null || var1 != null) {
                     break;
                  }

                  if (var11 == 0) {
                     var4--;
                     if (var1 == null) {
                        continue;
                     }
                  }
               }

               var11 = var4;
               break;
            }

            int var6 = var11;
            boolean[] var7 = new boolean[]{false};
            class_243 var8 = RenderHelper1_2.fn1(var2, var3, var4, Integer.valueOf(this.field3.field9.fn719()), (var3x, var4x) -> {
               Module[] var5x = fn693();
               boolean var10000x = this.mcObj1.field_1687.method_8393(var3x >> 4, var4x >> 4);
               if (var5x == null) {
                  if (!var10000x) {
                     var7[0] = true;
                     return false;
                  }

                  var10000x = this.fn7(var3x, var6, var4x);
               }

               return var10000x;
            });
            if (var7[0]) {
               var8 = null;
            }

            class_243 var12 = var8;
            if (var1 == null) {
               if (var8 != null) {
                  this.str2 = "Arena centre";
                  this.longVal5 = 0L;
                  return var8.method_1031(0.0, this.field3.field14.fn724(), 0.0);
               }

               this.str2 = "Arena bounds unavailable; using Ahead";
               this.longVal5 = System.nanoTime() + 2000000000L;
               var12 = this.fn685();
            }

            return var12;
         }

         this.str2 = "Ahead";
         this.longVal5 = 0L;
         var10000 = this;
      }

      return var10000.fn685();
   }

   private boolean fn1(Object var1, class_243 var2, class_243 var3) {
      Module[] _op10000 = fn693();
      Boolean var5 = this.field1.get(var1);
      Module[] var4 = _op10000;
      Boolean var6 = var5;
      if (var4 == null) {
         if (var5 == null) {
            var5 = this.mcObj1
                  .field_1687
                  .method_17742(new class_3959(var2, var3, class_3960.field_17558, class_242.field_1348, this.mcObj1.field_1724))
                  .method_17783()
               == class_240.field_1333;
            this.field1.put(var1, var5);
         }

         var6 = var5;
      }

      return var6;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void fn687() {
      int var22 = 0;
      String var31 = null;
      int var29 = 0;
      class_243 var24 = null;
      int var28 = 0;
      int var35 = 0;
      Module[] var1;
      LyricsRenderEngine var19;
      label321: {
         this.field4.fn672();
         Module[] _op10000 = fn693();
         this.field1.clear();
         var1 = _op10000;
         class_310 var18 = this.mcObj1;
         if (var1 == null) {
            if (this.mcObj1.field_1724 == null) {
               return;
            }

            var19 = this;
            if (var1 != null) {
               break label321;
            }

            var18 = this.mcObj1;
         }

         if (var18.field_1687 == null) {
            return;
         }

         var19 = this;
      }

      RenderHelper1 var20 = var19.field12;
      if (var1 == null) {
         if (var19.field12 == null) {
            this.field12 = new RenderHelper1();
         }

         this.field12.fn658();
         this.field12.fn30(this.field3.field22.fn724());
         var20 = this.field12;
      }

      double var34;
      label303: {
         var20.flag1 = RenderEnum2.valueOf(this.field3.field19.fn724()) == RenderEnum2.Soft;
         Object var10001 = this.field12;
         if (var1 == null) {
            if (this.field12.flag1) {
               var34 = 0.0;
               break label303;
            }

            var10001 = this.field3.field23.fn724();
         }

         var34 = (Double)var10001;
      }

      this.field12.doubleVal2 = var34;
      this.fn679();
      long var2 = System.nanoTime();
      Iterator var4 = this.field9.iterator();

      label323: {
         while (true) {
            label280:
            if (var4.hasNext()) {
               RenderHelper8 var5 = (RenderHelper8)var4.next();
               RenderHelper8 var21 = var5;
               if (var1 == null) {
                  var22 = var5.intVal1;
                  var35 = this.intVal8;
                  if (var1 != null) {
                     break;
                  }

                  if (var5.intVal1 != this.intVal8) {
                     if (var1 == null) {
                        continue;
                     }
                     break label280;
                  }

                  var21 = var5;
               }

               var21.longVal2 = Math.max(var5.longVal2, var2 + 800000000L);
               if (var1 == null) {
                  continue;
               }
            }

            this.field9.removeIf(var2x -> {
               Module[] var3 = fn693();
               long var4x;
               int var10000x = (var4x = var2 - var2x.longVal2) == 0L ? 0 : (var4x < 0L ? -1 : 1);
               if (var3 == null) {
                  var10000x = var10000x > 0 ? 1 : 0;
               }

               return var10000x != 0;
            });
            var22 = this.field9.size();
            var35 = this.field3.field35.fn719();
            break;
         }

         while (var22 > var35) {
            this.field9.removeFirst();
            if (var1 != null) {
               break label323;
            }

            if (var1 != null) {
               break;
            }

            var22 = this.field9.size();
            var35 = this.field3.field35.fn719();
         }

         this.field5.removeIf(var3 -> {
            Module[] var4x = fn693();
            double var5x;
            int var10000x = (var5x = var2 - var3.longVal1 - this.field3.field47.fn724() * 1.0E9) == 0.0 ? 0 : (var5x < 0.0 ? -1 : 1);
            if (var4x == null) {
               var10000x = var10000x > 0 ? 1 : 0;
            }

            return var10000x != 0;
         });
      }

      label296: {
         while (true) {
            if (this.field5.size() > 24) {
               this.field5.remove(0);
               if (var1 != null) {
                  break;
               }

               if (var1 == null) {
                  continue;
               }
            }

            var19 = this;
            if (var1 != null) {
               break label296;
            }

            if (this.field15 != this.mcObj1.field_1687) {
               this.field15 = this.mcObj1.field_1687;
               this.mcObj4 = null;
               this.mcObj2 = null;
               this.mcObj3 = class_243.field_1353;
               this.field9.clear();
               this.intVal5 = -1;
               this.field5.clear();
               this.intVal1 = -1;
               this.longVal1 = -1L;
               this.fn684();
            }
            break;
         }

         var19 = this;
      }

      label255: {
         label254: {
            label329: {
               class_243 var14 = var19.mcObj1.field_1724.method_73189();
               var24 = this.mcObj4;
               label252:
               if (var1 == null) {
                  label250: {
                     if (this.mcObj4 != null) {
                        var24 = this.mcObj4;
                        if (var1 != null) {
                           break label252;
                        }

                        if (this.mcObj4.method_1025(var14) > 576.0) {
                           var19 = this;
                           if (var1 != null) {
                              break label250;
                           }

                           if (RenderEnum4_2.valueOf(this.field3.field7.fn724()) == RenderEnum4_2.World) {
                              var19 = this;
                              if (var1 != null) {
                                 break label250;
                              }

                              if (RenderEnum3.valueOf(this.field3.field8.fn724()) == RenderEnum3.Manual) {
                                 this.fn684();
                              }
                           }
                        }
                     }

                     this.mcObj4 = var14;
                     var19 = this;
                  }

                  if (var1 != null) {
                     break label329;
                  }

                  var24 = var19.mcObj6;
               }

               if (var24 != null) {
                  var19 = this;
                  if (var1 != null) {
                     break label329;
                  }

                  if (this.field10 == RenderEnum4_2.valueOf(this.field3.field7.fn724())) {
                     var19 = this;
                     if (var1 != null) {
                        break label329;
                     }

                     if (this.field11 == RenderEnum3.valueOf(this.field3.field8.fn724())) {
                        var19 = this;
                        if (var1 != null) {
                           break label329;
                        }

                        if (this.intVal6 == Integer.valueOf(this.field3.field9.fn719())) {
                           var19 = this;
                           if (var1 != null) {
                              break label329;
                           }

                           if (this.doubleVal4 == this.field3.field14.fn724()) {
                              var19 = this;
                              if (var1 != null) {
                                 break label329;
                              }

                              if (this.doubleVal5 == this.field3.field15.fn724()) {
                                 var19 = this;
                                 if (var1 != null) {
                                    break label329;
                                 }

                                 if (this.doubleVal1 == this.field3.field10.fn724()) {
                                    var19 = this;
                                    if (var1 != null) {
                                       break label329;
                                    }

                                    if (this.doubleVal2 == this.field3.field11.fn724()) {
                                       var19 = this;
                                       if (var1 != null) {
                                          break label329;
                                       }

                                       if (this.doubleVal3 == this.field3.field12.fn724()) {
                                          var19 = this;
                                          if (var1 != null) {
                                             break label255;
                                          }

                                          if (this.longVal5 == 0L || System.nanoTime() < this.longVal5) {
                                             break label254;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               this.mcObj6 = this.fn686();
               this.field10 = RenderEnum4_2.valueOf(this.field3.field7.fn724());
               this.field11 = RenderEnum3.valueOf(this.field3.field8.fn724());
               this.intVal6 = Integer.valueOf(this.field3.field9.fn719());
               this.doubleVal4 = this.field3.field14.fn724();
               this.doubleVal5 = this.field3.field15.fn724();
               this.doubleVal1 = this.field3.field10.fn724();
               this.doubleVal2 = this.field3.field11.fn724();
               var19 = this;
            }

            var19.doubleVal3 = this.field3.field12.fn724();
         }

         var19 = this;
      }

      RenderHelper5 var15 = var19.field4;
      if (var15 != null) {
      }

      label199: {
         label332: {
            label333: {
               this.intVal8 = -1;
               var19 = this;
               if (var1 == null) {
                  this.str4 = "";
                  if (var15 != null) {
                     var28 = ((var15.flag1) ? 1 : 0);
                     if (var1 != null) {
                        break label333;
                     }

                     if (var15.flag1) {
                        var28 = ((var15.flag2) ? 1 : 0);
                        if (var1 != null) {
                           break label333;
                        }

                        if (var15.flag2) {
                           List var6;
                           label192: {
                              long var7;
                              long var9;
                              label191: {
                                 var6 = var15.list1;
                                 var7 = System.nanoTime();
                                 var9 = this.fn1(var15);
                                 String var11 = var15.str1
                                    + "\u0000"
                                    + var15.str2
                                    + "\u0000"
                                    + RenderEnum4.valueOf(this.field3.field20.fn724())
                                    + "\u0000"
                                    + RenderEnum4_2.valueOf(this.field3.field7.fn724());
                                 if (var1 == null) {
                                    if (var11.equals(this.str1)) {
                                       long var37;
                                       var29 = (var37 = this.longVal4 - 0L) == 0L ? 0 : (var37 < 0L ? -1 : 1);
                                       if (var1 != null) {
                                          break label192;
                                       }

                                       if (var29 == 0) {
                                          break label191;
                                       }

                                       long var30 = var9;
                                       long var36 = this.longVal3;
                                       if (var1 == null) {
                                          var30 = var9 - this.longVal3;
                                          var36 = var15.flag3 ? (var7 - this.longVal4) / 1000000L : 0L;
                                       }

                                       long var38;
                                       var29 = (var38 = Math.abs(var30 - var36) - 1800L) == 0L ? 0 : (var38 < 0L ? -1 : 1);
                                       if (var1 != null) {
                                          break label192;
                                       }

                                       if (var29 <= 0) {
                                          break label191;
                                       }
                                    }

                                    this.field9.clear();
                                    this.intVal5 = -1;
                                    this.field5.clear();
                                    this.intVal1 = -1;
                                 }

                                 this.str1 = var11;
                              }

                              this.longVal3 = var9;
                              this.longVal4 = var7;
                              var29 = fn1(var6, var9);
                           }

                           int var12 = var29;
                           var28 = var12;
                           if (var1 != null) {
                              break label333;
                           }

                           if (var12 >= 0) {
                              this.intVal8 = var12;
                              this.str4 = ((LyricLine)var6.get(var12)).str1;
                              int var13 = var12;

                              while (var13 < Math.min(var6.size(), var12 + 3)) {
                                 this.field12.fn1(this.fn93(((LyricLine)var6.get(var13)).str1), RenderEnum4.valueOf(this.field3.field20.fn724()));
                                 var13++;
                                 if (var1 != null) {
                                    break label332;
                                 }

                                 if (var1 != null) {
                                    break;
                                 }
                              }
                           }
                        }
                     }
                  }

                  var19 = this;
               }

               var31 = var19.str4;
               if (var1 != null) {
                  break label199;
               }

               var28 = ((var19.str4.isBlank()) ? 1 : 0);
            }

            if (var28 != 0) {
               var19 = this;
               if (var1 == null) {
                  if (!this.flag1) {
                     this.field14 = this.field13;
                     this.intVal4 = this.intVal3;
                     this.field13 = null;
                     this.intVal3 = -1;
                     this.longVal6 = System.nanoTime();
                     this.flag1 = true;
                  }

                  var19 = this;
               }

               var19.str3 = "";
               if (var1 == null) {
                  return;
               }
            }

            this.flag1 = false;
         }

         var31 = var15.str1 + "\u0000" + var15.str2 + "\u0000" + RenderEnum4.valueOf(this.field3.field20.fn724()) + "\u0000" + this.str4;
      }

      String var16 = var31;
      boolean var33 = this.fn678();
      if (var1 == null) {
         if (!var33) {
            this.fn688();
         }

         var33 = var16.equals(this.str3);
      }

      if (!var33) {
         RenderRecord2 var17 = this.field12.fn1(this.str4, RenderEnum4.valueOf(this.field3.field20.fn724()));
         if (var1 == null) {
            if (var17 == null) {
               return;
            }

            this.field14 = this.field13;
            this.intVal4 = this.intVal3;
            this.field13 = var17;
            this.intVal3 = this.intVal8;
            this.str3 = var16;
         }

         this.longVal6 = System.nanoTime();
      }
   }

   private void fn688() {
      int var25 = 0;
      long var21 = 0;
      double var24 = 0.0;
      class_243 var26 = null;
      Module[] var1 = fn693();
      LyricsRenderEngine var10000 = this;
      if (var1 == null) {
         if (RenderEnum4_2.valueOf(this.field3.field7.fn724()) != RenderEnum4_2.SpawnAhead) {
            return;
         }

         var10000 = this;
      }

      label123: {
         int var10001;
         var21 = var10000.intVal8;
         var10001 = this.intVal5;
         label113:
         if (var1 == null) {
            label111: {
               label110: {
                  if (var10000.intVal8 == this.intVal5) {
                     var21 = this.field3.field39.fn705() ? 1 : 0;
                     if (var1 != null) {
                        break label111;
                     }

                     if (var21 != 0) {
                        double var28;
                        var21 = (var28 = this.fn680() - 8.0) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1);
                        if (var1 != null) {
                           break label111;
                        }

                        if (var21 < 0) {
                           RenderHelper8 var2 = this.field9.peekLast();
                           var10000 = this;
                           if (var1 != null) {
                              break label110;
                           }

                           class_4184 var3 = this.mcObj1.field_1773.method_19418();
                           class_243 var4 = class_243.method_1030(var3.method_19329(), var3.method_19330());
                           if (var2 != null) {
                              var21 = var2.intVal1;
                              var10001 = this.intVal8;
                              if (var1 != null) {
                                 break label113;
                              }

                              if (var2.intVal1 == this.intVal8) {
                                 long var29;
                                 var21 = (var29 = System.nanoTime() - var2.longVal1 - 1000000000L) == 0L ? 0 : (var29 < 0L ? -1 : 1);
                                 if (var1 != null) {
                                    break label111;
                                 }

                                 if (var21 > 0) {
                                    double var30;
                                    var21 = (var30 = var4.method_1026(var2.mcObj1.method_1020(var3.method_71156()).method_1029()) - 0.42) == 0.0
                                       ? 0
                                       : (var30 < 0.0 ? -1 : 1);
                                    if (var1 != null) {
                                       break label111;
                                    }

                                    if (var21 < 0) {
                                       this.field9.removeIf(var1x -> {
                                          Module[] var2x = fn693();
                                          int var10000x = var1x.intVal1;
                                          if (var2x == null) {
                                             var10000x = var1x.intVal1 == this.intVal8 ? 1 : 0;
                                          }

                                          return var10000x != 0;
                                       });
                                       this.intVal5 = -1;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  var10000 = this;
               }

               var21 = var10000.intVal8;
            }

            if (var1 != null) {
               break label123;
            }

            var10001 = this.intVal5;
         }

         if (var21 == var10001) {
            return;
         }

         this.field9.removeIf(var1x -> {
            Module[] var2x = fn693();
            int var10000x = var1x.intVal1;
            if (var2x == null) {
               var10000x = var1x.intVal1 == this.intVal8 ? 1 : 0;
            }

            return var10000x != 0;
         });
      }

      RenderRecord2 var17 = this.field12.fn1(this.str4, RenderEnum4.valueOf(this.field3.field20.fn724()));
      if (var17 != null) {
         double var5;
         double var9;
         class_243 var19;
         label126: {
            class_243 var11;
            class_4184 var18;
            label127: {
               double var27;
               label78: {
                  label128: {
                     var18 = this.mcObj1.field_1773.method_19418();
                     var19 = class_243.method_1030(var18.method_19329(), var18.method_19330());
                     var5 = this.field3.field15.fn724();
                     double var7 = this.fn680();
                     boolean var23_b = this.field3.field40.fn705();
                     Object var23 = null;
                     if (var1 == null) {
                        if (!var23_b) {
                           break label128;
                        }

                        var5 = Math.min(
                           Math.max(this.field3.field15.fn724(), this.field3.field42.fn724()),
                           this.field3.field15.fn724() + Math.max(0.0, var7 - 2.0) * this.field3.field41.fn724()
                        );
                        var23 = this.field3.field43.fn724();
                     }

                     var9 = (Double)var23 * Math.max(0.0, Math.min(1.0, (var7 - 8.0) / 12.0));
                     var24 = var9;
                     var27 = 0.0;
                     if (var1 != null) {
                        break label78;
                     }

                     if (var9 > 0.0) {
                        var11 = var19.method_35590(this.mcObj3.method_1029(), var9);
                        double var31;
                        var25 = (var31 = var11.method_1027() - 1.0E-4) == 0.0 ? 0 : (var31 < 0.0 ? -1 : 1);
                        if (var1 != null) {
                           break label127;
                        }

                        if (var25 > 0) {
                           var19 = var11.method_1029();
                        }
                     }
                  }

                  var24 = var5;
                  var27 = this.field3.field15.fn724();
               }

               var9 = var24 / var27;
               var11 = new class_243(var19.field_1352, 0.0, var19.field_1350);
               var26 = var11;
               if (var1 != null) {
                  break label126;
               }

               double var32;
               var25 = (var32 = var11.method_1027() - 1.0E-4) == 0.0 ? 0 : (var32 < 0.0 ? -1 : 1);
            }

            if (var25 < 0) {
               var11 = class_243.method_1030(0.0F, var18.method_19330());
            }

            var11 = var11.method_1029();
            var26 = new class_243(var11.field_1350, 0.0, -var11.field_1352);
         }

         class_243 var12 = var26;
         class_243 var13 = RenderHelper10.fn3(this.mcObj1.field_1724)
            .method_1019(var19.method_1021(var5))
            .method_1031(0.0, this.field3.field14.fn724() * Math.sqrt(var9), 0.0)
            .method_1019(var12.method_1021((this.intVal8 % 3 - 1) * var5 * this.field3.field36.fn724()))
            .method_1031(0.0, this.intVal8 % 2 * 2 * this.field3.field16.fn724() * var9, 0.0);
         class_243 var14 = this.mcObj1.field_1773.method_19418().method_71156().method_1020(var13).method_1029();
         class_243 var15 = new class_243(var14.field_1350, 0.0, -var14.field_1352).method_1029();
         class_243 var16 = var14.method_1036(var15).method_1029();
         this.field9.addLast(new RenderHelper8(var17, var13, var15, var16, System.nanoTime(), var9, this.intVal8, this.field3.field34.fn724()));

         while (this.field9.size() > this.field3.field35.fn719()) {
            this.field9.removeFirst();
            if (var1 != null) {
               return;
            }

            if (var1 != null) {
               break;
            }
         }

         this.intVal5 = this.intVal8;
      }
   }

   private class_243 fn689() {
      boolean var10000 = false;
      class_4184 var2 = this.mcObj1.field_1773.method_19418();
      Module[] _op10000 = fn693();
      class_243 var3 = class_243.method_1030(var2.method_19329(), var2.method_19330());
      Module[] var1 = _op10000;
      boolean var10000_b = this.field3.field40.fn705();
      Object var10000_o = null;
      if (var1 == null) {
         if (!var10000_b) {
            return var3;
         }

         var10000_o = this.field3.field43.fn724();
      }

      double var4 = (Double)var10000_o * Math.max(0.0, Math.min(1.0, (this.fn680() - 8.0) / 12.0));
      if (var4 > 0.0) {
         class_243 var6 = var3.method_35590(this.mcObj3.method_1029(), var4);
         if (var1 != null) {
            return var6;
         }

         if (var6.method_1027() > 1.0E-4) {
            var3 = var6.method_1029();
         }
      }

      return var3;
   }

   private double fn690() {
      Object var10000 = null;
      Module[] _op10000 = fn693();
      double var2 = this.fn680();
      Module[] var1 = _op10000;
      var10000 = this.field3.field40;
      if (var1 == null) {
         if (this.field3.field40.fn705()) {
            return Math.min(
               Math.max(this.field3.field15.fn724(), this.field3.field42.fn724()),
               this.field3.field15.fn724() + Math.max(0.0, var2 - 2.0) * this.field3.field41.fn724()
            );
         }

         var10000 = this.field3.field15.fn724();
      }

      return (Double)var10000;
   }

   private static List<int[]> fn1(float[] var0, String var1) {
      int var10 = 0;
      int var11 = 0;
      String[] var3 = LrcParser.fn10(var1);
      Module[] _op10000 = fn693();
      int var4 = var0.length / 5;
      Module[] var2 = _op10000;
      ArrayList var5 = new ArrayList();
      int var6 = 0;

      while (var6 < var4) {
         label56: {
            int var10001;
            int var7 = (int)var0[var6 * 5];
            int var8 = var6;
            var10 = var6 + 1;
            var10001 = var4;
            label55:
            if (var2 == null) {
               if (var10 < var4) {
                  var11 = var7;
                  if (var2 != null) {
                     break label56;
                  }

                  if (var7 >= 0) {
                     var10 = var7;
                     var10001 = var3.length;
                     if (var2 != null) {
                        break label55;
                     }

                     if (var7 < var10001) {
                        var10 = fn94(var3[var7]);
                        var10001 = 3;
                        if (var2 != null) {
                           break label55;
                        }

                        if (var10 <= 3) {
                           double var12;
                           var11 = (var12 = Math.abs(var0[(var6 + 1) * 5 + 3] - var0[var6 * 5 + 3]) - 1.0E-4) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
                           if (var2 != null) {
                              break label56;
                           }

                           if (var11 < 0) {
                              int var9 = (int)var0[(var6 + 1) * 5];
                              var11 = var9;
                              if (var2 != null) {
                                 break label56;
                              }

                              if (var9 >= 0) {
                                 var10 = var9;
                                 var10001 = var3.length;
                                 if (var2 != null) {
                                    break label55;
                                 }

                                 if (var9 < var10001) {
                                    var10 = fn94(var3[var9]);
                                    var10001 = 8;
                                    if (var2 != null) {
                                       break label55;
                                    }

                                    if (var10 <= 8) {
                                       var8 = var6 + 1;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               var5.add(new int[]{var6, var8, var7, (int)var0[var8 * 5]});
               var10 = var8;
               var10001 = 1;
            }

            var11 = var10 + var10001;
         }

         var6 = var11;
         if (var2 != null) {
            break;
         }
      }

      return var5;
   }

   private static int fn94(String var0) {
      int var4 = 0;
      Module[] _op10000 = fn693();
      int var2 = 0;
      int var3 = 0;
      Module[] var1 = _op10000;

      while (true) {
         if (var3 < var0.length()) {
            var4 = ((Character.isLetterOrDigit(var0.charAt(var3))) ? 1 : 0);
            if (var1 != null) {
               break;
            }

            if (var4 != 0) {
               var2++;
            }

            var3++;
            if (var1 == null) {
               continue;
            }
         }

         var4 = var2;
         break;
      }

      return var4;
   }

   private void fn2(RenderHelper5 var1) {
      Module[] var2 = fn693();
      if (var1 != null && this.intVal8 >= 0) {
         List var3 = var1.list1;
         LyricsRenderEngine var10000 = this;
         if (var2 == null) {
            if (this.intVal8 >= var3.size()) {
               return;
            }

            var10000 = this;
         }

         String var4 = var10000.fn93(this.str4);
         RenderRecord2 var5 = this.field12.fn1(var4, RenderEnum4.valueOf(this.field3.field20.fn724()));
         float[] var6 = this.field12.fn2(var5);
         if (var5 != null) {
            float[] var13 = var6;
            if (var2 == null) {
               if (var6 == null) {
                  return;
               }

               var13 = var6;
            }

            if (var13.length >= 5) {
               long[] var7 = LrcParser.fn1(var3, this.intVal8);
               int var14 = var7.length;
               int var10001 = 2;
               if (var2 == null) {
                  if (var14 < 2) {
                     return;
                  }

                  var14 = this.intVal1;
                  var10001 = this.intVal8;
               }

               label70: {
                  label69: {
                     label93: {
                        if (var2 == null) {
                           if (var14 == var10001) {
                              var10000 = this;
                              if (var2 != null) {
                                 break label70;
                              }

                              if (this.field6 == var5) {
                                 break label69;
                              }
                           }

                           var10000 = this;
                           if (var2 != null) {
                              break label93;
                           }

                           var14 = this.intVal1;
                           var10001 = this.intVal8;
                        }

                        if (var14 != var10001) {
                           this.intVal2 = 0;
                        }

                        this.intVal1 = this.intVal8;
                        this.field6 = var5;
                        this.list1 = fn1(var6, var4);
                        var10000 = this;
                     }

                     var10000.fn1(var5, var6, var7);
                  }

                  var10000 = this;
               }

               long var17 = var10000.fn1(var1);
               double var20;
               var10001 = (var20 = this.fn680() - 8.0) == 0.0 ? 0 : (var20 < 0.0 ? -1 : 1);
               if (var2 == null) {
                  var10001 = var10001 > 0 ? Integer.valueOf(this.field3.field44.fn719()) : 0;
               }

               long var8 = var17 + var10001;

               while (this.intVal2 < this.list1.size()) {
                  int[] var10 = this.list1.get(this.intVal2);
                  int var11 = Math.max(0, Math.min(var7.length - 2, var10[2]));
                  long var21;
                  int var18 = (var21 = var8 - var7[var11]) == 0L ? 0 : (var21 < 0L ? -1 : 1);
                  if (var2 == null) {
                     if (var18 < 0 && var2 == null) {
                        break;
                     }

                     Math.max(0, Math.min(var7.length - 2, var10[3]));
                  }

                  this.fn1(var5, this.intVal2, var10);
                  this.intVal2++;
                  if (var2 != null) {
                     break;
                  }
               }
            }
         }
      }
   }

   private static double fn33(double var0) {
      Module[] _op10000 = fn693();
      var0 %= 360.0;
      Module[] var2 = _op10000;
      double var6;
      int var4 = (var6 = var0 - 180.0) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
      if (var2 == null) {
         if (var4 > 0) {
            var0 -= 360.0;
         }

         if (var2 != null) {
            return var0;
         }

         double var7;
         var4 = (var7 = var0 - -180.0) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
      }

      if (var4 < 0) {
         var0 += 360.0;
      }

      return var0;
   }

   private void fn1(RenderRecord2 var1, float[] var2, long[] var3) {
      double var79 = 0.0;
      double var83 = 0.0;
      double var81 = 0.0;
      double var86 = 0.0;
      class_243 var5 = this.fn689();
      this.doubleVal7 = Math.toDegrees(Math.atan2(-var5.field_1352, var5.field_1350));
      this.doubleVal8 = Math.max(-35.0, Math.min(35.0, -Math.toDegrees(Math.asin(Math.max(-1.0, Math.min(1.0, var5.field_1351))))));
      double var6 = this.fn690();
      double var8 = var6 / this.field3.field15.fn724();
      double var10 = ((Integer)this.mcObj1.field_1690.method_41808().method_41753()).intValue();
      double var12 = (double)this.mcObj1.method_22683().method_4489() / Math.max(1, this.mcObj1.method_22683().method_4506());
      double var14 = Math.toDegrees(Math.atan(Math.tan(Math.toRadians(var10 / 2.0)) * var12)) * 0.6 * this.field3.field48.fn724();
      double var16 = var10 / 2.0 * 0.5 * this.field3.field48.fn724();
      double var18 = Math.max(0.0, Math.min(1.0, (this.fn680() - 8.0) / 14.0));
      Module[] _op10000 = fn693();
      var14 *= 1.0 - 0.4 * var18;
      var16 *= 1.0 - 0.4 * var18;
      int var20 = this.list1.size();
      double[] var21 = new double[var20];
      double[] var22 = new double[var20];
      Module[] var4 = _op10000;
      double[] var23 = new double[var20];
      double var24 = this.field3.field50.fn724();
      double var26 = 0.0;
      int var28 = 0;

      while (var28 < var20) {
         int[] var29 = this.list1.get(var28);
         int var30 = Math.max(0, Math.min(var3.length - 2, var29[2]));
         int var31 = Math.max(0, Math.min(var3.length - 2, var29[3]));
         long var32 = var3[var31 + 1] - var3[var30];
         double var10003 = 1.0;
         double var10004 = (this.field7.nextDouble() * 2.0 - 1.0) * var24 * 0.5;
         if (var4 == null) {
            var10003 = 1.0 + var10004;
            var10004 = var32 > 650L ? 0.15 * var24 + 0.05 : 0.0;
         }

         var23[var28] = Math.max(0.5, var10003 + var10004);
         double var34 = 2.4 * this.field3.field16.fn724() * this.field3.field37.fn724() * var8 * var23[var28] / 192.0;
         var21[var28] = Math.toDegrees(Math.atan((var2[var29[1] * 5 + 2] - var2[var29[0] * 5 + 1]) * var1.intVal1() * var34 / var6));
         var22[var28] = Math.toDegrees(Math.atan((var2[var29[0] * 5 + 4] - var2[var29[0] * 5 + 3]) * var1.intVal2() * var34 * 0.75 / var6));
         var26 += var22[var28] / var20;
         var28++;
         if (var4 != null) {
            break;
         }
      }

      double var73 = 0.0;
      double var74 = 0.0;
      double var75 = 0.0;
      int var76 = 0;

      while (true) {
         if (var76 < var20) {
            var73 += (var21[var76] + var26 * 0.3) * (var22[var76] * 1.25);
            var74 = Math.max(var74, var21[var76]);
            var79 = Math.max(var75, var22[var76]);
            if (var4 != null) {
               break;
            }

            var75 = var79;
            var76++;
            if (var4 == null) {
               continue;
            }
         }

         var79 = 0.34 / Math.max(0.3, this.field3.field48.fn724());
         break;
      }

      double var36;
      double var38;
      int var40;
      label132: {
         double var77 = var79;
         var36 = Math.min(var14 * 1.2, Math.max(var74 * 1.25, Math.sqrt(var73 / var77 * 2.0)));
         var38 = Math.max(var75 * 1.8, var73 / var77 / Math.max(0.001, var36));
         var40 = RenderEnum2.valueOf(this.field3.field19.fn724()) == RenderEnum2.Soft ? 1 : 0;
         if (var4 == null) {
            if (var40 == 0) {
               break label132;
            }

            var36 = Math.min(var14 * 1.5, Math.max(var74 * 2.3, var36 * 1.8));
         }

         var38 = Math.max(var75 * 1.6, var38 * 0.6);
      }

      double var41 = (this.field7.nextDouble() * 2.0 - 1.0) * var14 * 0.22;
      double var43 = (this.intVal8 % 2 == 0 ? -0.3 : 0.1) * var16;
      this.arr1 = new double[var20][];
      ArrayList var45 = new ArrayList();
      int var46 = 0;

      while (var46 < var20) {
         label122: {
            int var80 = var20;
            if (var4 == null) {
               if (var20 <= 1) {
                  var81 = 0.5;
                  break label122;
               }

               var80 = var46;
            }

            var81 = (double)var80 / (var20 - 1);
         }

         double var47;
         int var49;
         label155: {
            var47 = var81;
            var49 = Math.max(1, (var20 + 1) / 2);
            int var82 = var40;
            if (var4 == null) {
               if (var40 == 0) {
                  var83 = (var47 - 0.5) * var36 * 0.55;
                  break label155;
               }

               var82 = var46 % 2;
            }

            var83 = (var82 == 0 ? -0.24 : 0.24) * var36;
         }

         double var50;
         double var85 = 0.0;
         label110: {
            var50 = var83;
            int var84 = var40;
            if (var4 == null) {
               if (var40 == 0) {
                  var85 = (var47 - 0.5) * var38 * 0.35;
                  break label110;
               }

               var84 = var46 / 2;
            }

            var85 = ((var84 + 0.5) / var49 - 0.5) * var38 * 0.8;
         }

         double var52 = var85;
         double var54 = -1.0E9;
         double var56 = 0.0;
         double var58 = 0.0;
         int var60 = 0;

         while (true) {
            if (var60 < 60) {
               double var61 = (this.field7.nextDouble() - 0.5) * Math.max(0.0, var36 - var21[var46]);
               double var63 = (this.field7.nextDouble() - 0.5) * Math.max(0.0, var38 - var22[var46]);
               if (var4 != null) {
                  break;
               }

               double var65 = var40 != 0 ? 14.0 : 10.0;
               Iterator var67 = var45.iterator();

               label98: {
                  while (true) {
                     if (var67.hasNext()) {
                        double[] var68 = (double[])var67.next();
                        var65 = Math.min(
                           var65,
                           Math.max(
                              Math.abs(var61 - var68[0]) / ((var21[var46] + var68[2]) / 2.0 + var26 * 0.3),
                              Math.abs(var63 - var68[1]) / ((var22[var46] + var68[3]) / 2.0 + var26 * 0.15)
                           )
                        );
                        if (var4 != null) {
                           break;
                        }

                        if (var4 == null) {
                           continue;
                        }
                     }

                     if (var40 != 0) {
                        var86 = 1.5;
                        break label98;
                     }
                     break;
                  }

                  var86 = 1.0;
               }

               double var78 = var86;
               double var69 = Math.min(var65, 1.4)
                  - var78 * 0.35 * Math.abs(var61 - var50) / Math.max(0.001, var36)
                  - var78 * 0.25 * Math.abs(var63 - var52) / Math.max(0.001, var38);
               if (var4 == null) {
                  if (var69 > var54) {
                     var54 = var69;
                     var56 = var61;
                     var58 = var63;
                  }

                  var60++;
               }

               if (var4 == null) {
                  continue;
               }
            }

            var45.add(new double[]{var56, var58, var21[var46], var22[var46]});
            break;
         }

         this.arr1[var46] = new double[]{
            var41 + var56,
            var43 + var58,
            var6 * (0.95 + this.field7.nextDouble() * 0.1),
            var23[var46],
            (this.field7.nextDouble() * 2.0 - 1.0) * this.field3.field49.fn724(),
            var8
         };
         var46++;
         if (var4 != null) {
            break;
         }
      }
   }

   private void fn1(RenderRecord2 var1, int var2, int[] var3) {
      Module[] var4 = fn693();
      int var10000 = var2;
      if (var4 == null) {
         if (var2 < 0) {
            return;
         }

         var10000 = var2;
      }

      if (var10000 < this.arr1.length) {
         double[] var19 = this.arr1[var2];
         if (var4 == null) {
            if (var19 == null) {
               return;
            }

            var19 = this.arr1[var2];
         }

         double[] var5 = var19;
         class_243 var6 = this.mcObj1.field_1773.method_19418().method_71156();
         class_243 var7 = var6.method_1019(class_243.method_1030((float)(this.doubleVal8 + var5[1]), (float)(this.doubleVal7 + var5[0])).method_1021(var5[2]));
         class_243 var8 = var6.method_1020(var7).method_1029();
         class_243 var9 = new class_243(var8.field_1350, 0.0, -var8.field_1352);
         class_243 var20 = var9;
         if (var4 == null) {
            if (var9.method_1027() < 1.0E-4) {
               var9 = new class_243(1.0, 0.0, 0.0);
            }

            var9 = var9.method_1029();
            var20 = var8.method_1036(var9).method_1029();
         }

         class_243 var10 = var20;
         double var11 = Math.toRadians(var5[4]);
         double var13 = Math.cos(var11);
         double var15 = Math.sin(var11);
         class_243 var17 = var9.method_1021(var13).method_1019(var10.method_1021(var15));
         class_243 var18 = var10.method_1021(var13).method_1020(var9.method_1021(var15));
         this.field5
            .add(
               new RenderHelper2(
                  var1,
                  var3[0],
                  var3[1],
                  var3[2],
                  var3[3],
                  this.intVal8,
                  var7,
                  var17,
                  var18,
                  System.nanoTime(),
                  this.field3.field16.fn724() * this.field3.field37.fn724() * var5[5] * var5[3]
               )
            );
      }
   }

   private void fn1(class_4587 var1, long var2, double var4, class_243 var6, double var7, int var9, int var10, int var11, int var12) {
      RenderHelper5 var29 = null;
      int var31 = 0;
      Module[] var13 = fn693();
      RenderHelper1 var10000 = this.field12;
      int var10001 = (this.field3.field18.fn705() ? 1 : 0);
      if (var13 == null) {
         var10001 = ((var10001 == 0) ? 1 : 0);
      }

      int var15;
      var10000.flag3 = (var10001 != 0);
      RenderHelper5 var14 = this.field4;
      var15 = -1;
      double var28 = 0.0;
      if (var13 == null) {
         if (var14 != null) {
            boolean var29_b = this.field3.field55.fn705();
            if (var29_b && this.intVal8 >= 0) {
               long[] var16 = LrcParser.fn1(var14.list1, this.intVal8);
               if (var16.length > 1) {
                  var15 = LrcParser.fn1(var16, this.fn1(var14));
               }
            }
         }

         var28 = this.field3.field47.fn724();
      }
      double var18 = Integer.valueOf(this.field3.field54.fn719()).intValue() / Math.max(0.1, this.field3.field32.fn724());
      Iterator var20 = this.field5.iterator();

      while (true) {
         if (var20.hasNext()) {
            RenderHelper2 var21 = (RenderHelper2)var20.next();
            double var22 = (var2 - var21.longVal1) / 1.0E9;
            double var24 = Math.max(0.0, Math.min(1.0, (var28 - var22) * this.field3.field32.fn724() / 0.6));
            if (var13 != null) {
               break;
            }

            label106: {
               double var33;
               int var30 = (var33 = var6.method_1025(var21.mcObj1) - 4.0) == 0.0 ? 0 : (var33 < 0.0 ? -1 : 1);
               if (var13 == null) {
                  if (var30 < 0) {
                     break label106;
                  }

                  var30 = (this.field3.field18.fn705() ? 1 : 0);
               }

               label80: {
                  if (var13 == null) {
                     if (var30 == 0) {
                        break label80;
                     }

                     var30 = ((this.fn1(var21, var6, var21.mcObj1)) ? 1 : 0);
                  }

                  if (var30 == 0) {
                     break label106;
                  }
               }

               class_243 var26;
               label73: {
                  label107: {
                     var26 = var21.mcObj1
                        .method_1031(
                           0.0,
                           this.field3.field31.fn705() ? Math.sin(var22 * this.field3.field32.fn724() * 1.1 + var21.intVal1) * 0.08 * var21.doubleVal1 : 0.0,
                           0.0
                        );
                     var31 = var21.intVal5;
                     var10001 = this.intVal8;
                     if (var13 == null) {
                        if (var21.intVal5 != this.intVal8) {
                           break label107;
                        }

                        var31 = var15;
                        var10001 = var21.intVal3;
                     }

                     if (var13 == null) {
                        if (var31 < var10001) {
                           break label107;
                        }

                        var31 = var15;
                        if (var13 != null) {
                           break label73;
                        }

                        var10001 = var21.intVal4;
                     }

                     if (var31 <= var10001) {
                        var31 = 1;
                        break label73;
                     }
                  }

                  var31 = 0;
               }

               int var27 = var31;
               this.field12
                  .fn1(
                     var1,
                     var21.field1,
                     var21.intVal1,
                     var21.intVal2,
                     var26,
                     var21.mcObj2,
                     var21.mcObj3,
                     var21.doubleVal1,
                     var4,
                     var24 * var7,
                     var9,
                     var10,
                     var11,
                     var12,
                     Boolean.valueOf(this.field3.field24.fn705()),
                     this.field3.field28.fn724(),
                     var22 * 1000.0 / var18,
                     (var27 != 0),
                     this.field3.field53.fn724()
                  );
            }

            if (var13 == null) {
               continue;
            }
         }

         this.str5 = this.field12.str1;
         this.longVal8++;
         break;
      }
   }

   private void fn1(class_4587 var1, long var2, double var4, class_243 var6, double var7, int var9, int var10, int var11, int var12, int var13) {
      LyricsRenderEngine var30 = null;
      Module[] var14 = fn693();
      RenderHelper1 var10000 = this.field12;
      boolean var10001 = Boolean.valueOf(this.field3.field18.fn705());
      if (var14 == null) {
         var10001 = !var10001;
      }

      var10000.flag3 = var10001;
      Iterator var15 = this.field9.iterator();

      while (true) {
         if (var15.hasNext()) {
            RenderHelper8 var16 = (RenderHelper8)var15.next();
            double var17 = (var2 - var16.longVal1) / 1.0E9;
            double var19 = (var16.longVal2 - var2) / 1.0E9;
            var30 = this;
            if (var14 != null) {
               break;
            }

            label60: {
               double var21 = this.field3.field31.fn705()
                  ? Math.min(1.0, var17 * this.field3.field32.fn724() / 0.09) * Math.min(1.0, Math.max(0.0, var19) * this.field3.field32.fn724() / 0.8)
                  : 1.0;
               double var32;
               int var31 = (var32 = var6.method_1025(var16.mcObj1) - 4.0) == 0.0 ? 0 : (var32 < 0.0 ? -1 : 1);
               if (var14 == null) {
                  if (var31 < 0) {
                     break label60;
                  }

                  var31 = (this.field3.field18.fn705() ? 1 : 0);
               }

               label48: {
                  if (var14 == null) {
                     if (var31 == 0) {
                        break label48;
                     }

                     var31 = ((this.fn1(var16, var6, var16.mcObj1)) ? 1 : 0);
                  }

                  if (var31 == 0) {
                     break label60;
                  }
               }

               class_243 var23 = var16.mcObj1
                  .method_1031(0.0, this.field3.field31.fn705() ? Math.sin(var17 * this.field3.field32.fn724() * 1.1) * 0.12 : 0.0, 0.0);
               double var24 = this.field3.field16.fn724() * this.field3.field37.fn724() * var16.doubleVal1;
               double var26 = var6.method_1022(var23)
                  * 2.0
                  * Math.tan(Math.toRadians(((Integer)this.mcObj1.field_1690.method_41808().method_41753()).intValue() / 2.0))
                  * this.mcObj1.method_22683().method_4489()
                  / this.mcObj1.method_22683().method_4506()
                  * 0.72;
               double var28 = var26 / (var16.field1.intVal1() / 192.0 * 2.4);
               this.fn1(
                  var1,
                  var16.field1,
                  var16.intVal1,
                  var23,
                  var16.mcObj2,
                  var16.mcObj3,
                  Math.min(var24, var28),
                  var4,
                  var21 * var7,
                  var9,
                  var10,
                  var11,
                  var12,
                  var13
               );
            }

            if (var14 == null) {
               continue;
            }
         }

         this.str5 = this.field12.str1;
         var30 = this;
         break;
      }

      var30.longVal8++;
   }

   public void fn2(class_4587 var1) {
      boolean var50 = false;
      int var28 = 0;
      var28 = 0;
      var28 = 0;
      boolean var47 = false;
      class_243 var56 = null;
      var28 = 0;
      var28 = 0;
      var28 = 0;
      Module[] var2;
      LyricsRenderEngine var41;
      label269: {
         Module[] _op10000 = fn693();
         SoundCloudArtworkCache.fn664();
         var2 = _op10000;
         class_310 var40 = this.mcObj1;
         if (var2 == null) {
            if (this.mcObj1.field_1724 == null) {
               return;
            }

            var41 = this;
            if (var2 != null) {
               break label269;
            }

            var40 = this.mcObj1;
         }

         if (var40.field_1687 == null) {
            return;
         }

         var41 = this;
      }

      if (var2 == null) {
         if (var41.field12 == null) {
            return;
         }

         var41 = this;
      }

      if (var2 == null) {
         if (var41.mcObj6 == null) {
            return;
         }

         var41 = this;
      }

      if (!RenderHelper10.fn21(var41.mcObj1.field_1690.field_1842)) {
         long var3;
         double var5;
         double var7;
         label272: {
            var3 = System.nanoTime();
            var5 = this.longVal7 == 0L ? 0.0 : Math.max(0.0, Math.min(0.1, (var3 - this.longVal7) / 1.0E9));
            this.longVal7 = var3;
            var7 = this.field3.field32.fn724();
            String var41_s = null;
            boolean var41_b = this.field3.field17.fn705();
            if (var2 == null) {
               if (!var41_b) {
                  break label272;
               }

               var41_s = this.field3.field7.fn724();
            }

            label273: {
               RenderEnum4_2 var41_e = RenderEnum4_2.valueOf(var41_s);
               if (var2 == null) {
                  if (var41_e != RenderEnum4_2.World) {
                     break label272;
                  }

                  var41 = this;
                  if (var2 != null) {
                     break label273;
                  }

                  var41_s = this.field3.field8.fn724();
               }

               if (RenderEnum3.valueOf(var41_s) != RenderEnum3.ArenaCenter) {
                  break label272;
               }

               var41 = this;
            }

            var41.mcObj6 = this.mcObj6.method_35590(this.fn685(), 1.0 - Math.exp(-var5 * var7 * 3.0));
         }

         double var9;
         class_243 var11;
         boolean var12;
         double var13;
         class_243 var19;
         double var57;
         label225: {
            label224: {
               var9 = var3 / 1.0E9 * var7;
               var11 = this.mcObj1.field_1773.method_19418().method_71156();
               var12 = RenderEnum4_2.valueOf(this.field3.field7.fn724()) == RenderEnum4_2.Skybox;
               var13 = 256.0;
               double var15 = Math.toRadians(this.doubleVal6);
               double var17 = Math.toRadians(this.field3.field13.fn724());
               var19 = var12
                  ? var11.method_1031(-Math.sin(var15) * Math.cos(var17) * var13, Math.sin(var17) * var13, Math.cos(var15) * Math.cos(var17) * var13)
                  : this.mcObj6;
               boolean var10002 = this.field3.field31.fn705();
               if (var2 == null) {
                  if (!var10002) {
                     break label224;
                  }

                  var10002 = var12;
               }

               if (!var10002) {
                  var57 = Math.sin(var9 * 0.65) * 0.22;
                  break label225;
               }
            }

            var57 = 0.0;
         }

         var19 = var19.method_1031(0.0, var57, 0.0);
         double var20 = this.field3.field16.fn724() * (var12 ? var13 / 48.0 : 1.0);
         RenderEnum4_2 var45 = RenderEnum4_2.valueOf(this.field3.field7.fn724());
         RenderEnum4_2 var10001 = RenderEnum4_2.SpawnAhead;
         if (var2 == null) {
            if (var45 != RenderEnum4_2.SpawnAhead) {
               if (var11.method_1025(var19) < 4.0) {
                  return;
               }
            }

            String var41_s2 = this.field3.field7.fn724();
            var45 = RenderEnum4_2.valueOf(var41_s2);
            var10001 = RenderEnum4_2.SpawnAhead;
         }

         label205:
         if (var45 != var10001) {
            var47 = var12;
            label203:
            if (var2 == null) {
               if (!var12) {
                  var47 = Boolean.valueOf(this.field3.field18.fn705());
                  if (var2 != null) {
                     break label203;
                  }

                  if (!var47) {
                     break label205;
                  }
               }

               var47 = this.fn1(this, var11, var19);
            }

            if (!var47) {
               return;
            }
         }

         label192: {
            class_243 var22 = var11.method_1020(var19).method_1029();
            if (!var12) {
               var56 = this.mcObj5;
               if (var2 != null) {
                  break label192;
               }

               if (this.mcObj5 != null) {
                  var56 = this.mcObj5.method_35590(var22, 1.0 - Math.exp(-var5 * var7 * 5.0)).method_1029();
                  break label192;
               }
            }

            var56 = var22;
         }

         this.mcObj5 = var56;
         class_243 var23 = new class_243(this.mcObj5.field_1350, 0.0, -this.mcObj5.field_1352).method_1029();
         class_243 var48 = var23;
         if (var2 == null) {
            if (var23.method_1027() < 0.01) {
               var23 = new class_243(1.0, 0.0, 0.0);
            }

            var48 = this.mcObj5.method_1036(var23).method_1029();
         }

         class_243 var24 = var48;
         double var25 = this.field3.field31.fn705() ? Math.min(1.0, (var3 - this.longVal6) / 3.2E8 * var7) : 1.0;
         var25 = var25 * var25 * (3.0 - 2.0 * var25);
         int[] var27 = this.fn691();
         var28 = var27[0];
         int var29 = var27[1];
         int var30 = var27[2];
         int var31 = var27[3];
         int var32 = var27[4];
         double var33 = (this.field3.field21.fn50(0.0F) >>> 24) / 255.0;
         this.intVal7 = var28;
         var41 = this;
         if (var2 == null) {
            if (RenderEnum4_2.valueOf(this.field3.field7.fn724()) == RenderEnum4_2.SpawnAhead) {
               label276: {
                  var50 = this.fn678();
                  label177:
                  if (var2 == null) {
                     if (var50) {
                        var50 = this.str4.isBlank();
                        if (var2 != null) {
                           break label177;
                        }

                        if (!var50) {
                           this.fn2(this.field4);
                        }
                     }

                     var41 = this;
                     if (var2 != null) {
                        break label276;
                     }

                     var50 = this.fn678();
                  }

                  if (var50) {
                     this.fn1(var1, var3, var9, var11, var33, var28, var29, var30, var31);
                     if (var2 == null) {
                        return;
                     }
                  }

                  var41 = this;
               }

               var41.fn1(var1, var3, var9, var11, var33, var28, var29, var30, var31, var32);
               if (var2 == null) {
                  return;
               }
            }

            this.field12.flag3 = var12;
            var41 = this;
         }

         label278: {
            label279: {
               RenderRecord2 var52 = var41.field14;
               if (var2 == null) {
                  if (var41.field14 != null && var25 < 1.0) {
                     this.fn1(var1, this.field14, this.intVal4, var19, var23, var24, var20, var9, (1.0 - var25) * var33, var28, var29, var30, var31, var32);
                  }

                  var41 = this;
                  if (var2 != null) {
                     break label279;
                  }

                  var52 = this.field13;
               }

               if (var52 == null) {
                  break label278;
               }

               var41 = this;
            }

            double var10006 = 1.0 - var25;
            double var10007 = 0.16;
            if (var2 == null) {
               var10006 *= 0.16;
               var10007 = var12 ? var13 / 48.0 : 1.0;
            }

            var41.fn1(
               var1,
               this.field13,
               this.intVal3,
               var19.method_1019(var24.method_1021(var10006 * var10007)),
               var23,
               var24,
               var20,
               var9,
               var25 * var33,
               var28,
               var29,
               var30,
               var31,
               var32
            );
         }

         if (var25 >= 1.0) {
            this.field14 = null;
         }

         this.str5 = this.field12.str1;
         var41 = this;
         if (var2 == null) {
            if (this.field13 == null) {
               return;
            }

            var41 = this;
         }

         if (var2 == null) {
            if (var41.str5 != null) {
               return;
            }

            this.longVal8++;
            var41 = this;
         }

         byte var55 = (byte)(var41.field3.field33.fn705() ? 1 : 0);
         if (var2 == null) {
            if (var55 == 0) {
               return;
            }

            var55 = 0;
         }

         int var35 = var55;

         while (var35 < 6) {
            double var36 = var35 * Math.PI / 3.0 + var9 * 0.08;
            fn1(
               var19.method_1019(var23.method_1021(Math.cos(var36) * 8.0 * var20)).method_1019(var24.method_1021(Math.sin(var36) * 2.8 * var20)),
               0.12 * var20,
               var9 * 0.1,
               var31,
               0.25 * var25,
               0.3
            );
            var35++;
            if (var2 != null) {
               break;
            }
         }
      }
   }

   private void fn1(
      class_4587 var1,
      RenderRecord2 var2,
      int var3,
      class_243 var4,
      class_243 var5,
      class_243 var6,
      double var7,
      double var9,
      double var11,
      int var13,
      int var14,
      int var15,
      int var16,
      int var17
   ) {
      Module[] var18;
      RenderHelper5 var24;
      label71: {
         var18 = fn693();
         LyricsRenderEngine var10000 = this;
         if (var18 == null) {
            if (!this.field3.field45.fn705()) {
               var24 = null;
               break label71;
            }

            var10000 = this;
         }

         var24 = var10000.field4;
      }

      RenderHelper5 var19;
      List var26 = null;
      RenderHelper1 var28 = null;
      label65: {
         var19 = var24;
         var24 = var19;
         if (var18 == null) {
            if (var19 == null) {
               var26 = null;
               break label65;
            }

            var24 = var19;
         }

         var26 = var24.list1;
      }

      List var20 = var26;
      if (var18 == null) {
         label57: {
            label56:
            if (var20 != null) {
               int var27 = var3;
               if (var18 == null) {
                  if (var3 < 0) {
                     break label56;
                  }

                  var27 = var3;
               }

               if (var18 == null) {
                  if (var27 >= var20.size()) {
                     break label56;
                  }

                  var28 = this.field12;
                  if (var18 != null) {
                     break label57;
                  }

                  var27 = ((this.field12.fn1(var2)) ? 1 : 0);
               }

               if (var27 != 0) {
                  long var21 = this.fn1(var19);
                  long[] var23 = LrcParser.fn1(var20, var3);
                  if (var18 != null) {
                     return;
                  }

                  if (var23.length > 1) {
                     RenderHelper1 var29 = this.field12;
                     boolean var10013 = Boolean.valueOf(this.field3.field24.fn705());
                     double var10014 = this.field3.field28.fn724();
                     boolean var10015 = Boolean.valueOf(this.field3.field29.fn705());
                     double var10017 = (this.field3.field30.fn50(0.0F) >>> 24) / 255.0;
                     double[] var10018 = LrcParser.fn1(
                        var23, var21, Integer.valueOf(this.field3.field54.fn719()).intValue() / Math.max(0.1, this.field3.field32.fn724())
                     );
                     int var10019 = ((this.field3.field55.fn705()) ? 1 : 0);
                     if (var18 == null) {
                        var10019 = var10019 != 0 ? LrcParser.fn1(var23, var21) : -1;
                     }

                     var29.fn1(
                        var1,
                        var2,
                        var4,
                        var5,
                        var6,
                        var7,
                        var9,
                        var11,
                        var13,
                        var14,
                        var15,
                        var16,
                        var10013,
                        var10014,
                        var10015,
                        var17,
                        var10017,
                        var10018,
                        var10019,
                        this.field3.field52.fn724(),
                        this.field3.field53.fn724()
                     );
                     return;
                  }
               }
            }

            var28 = this.field12;
         }

         var28.fn1(
            var1,
            var2,
            var4,
            var5,
            var6,
            var7,
            var9,
            var11,
            var13,
            var14,
            var15,
            var16,
            Boolean.valueOf(this.field3.field24.fn705()),
            this.field3.field28.fn724(),
            Boolean.valueOf(this.field3.field29.fn705()),
            var17,
            (this.field3.field30.fn50(0.0F) >>> 24) / 255.0
         );
      }
   }

   private int[] fn691() {
      int[] var6 = null;
      int[] var7 = null;
      Module[] _op10000 = fn693();
      SkyLyrics var2 = this.field3;
      Module[] var1 = _op10000;
      byte var3 = (byte)((var2.field6.fn705()) ? 1 : 0);
      int var5 = var3;
      if (var1 == null) {
         var5 = var3 != 0 ? GuiBlurController.fn44(0.0F) : var2.field21.fn50(0.0F);
      }

      int var4 = var5;
      int var10001 = var3;
      if (var1 == null) {
         var10001 = var3 == 0 ? 1 : 0;
      }

      int var8;
      byte var10002;
      label27: {
         this.field12.flag2 = (var10001 != 0);
         var6 = new int[]{var4 & 16777215, 0, 0, 0, 0};
         var7 = var6;
         var10002 = 1;
         ColorSetting var10003 = var2.field25;
         float var10004 = 0.0F;
         if (var1 == null) {
            var6[1] = var2.field25.fn50(0.0F) & 16777215;
            var7 = var6;
            var10002 = 2;
            if (var3 != 0) {
               var8 = GuiBlurController.fn44(0.5F);
               break label27;
            }

            var10003 = var2.field26;
            var10004 = 0.0F;
         }

         var8 = var10003.fn50(var10004);
      }

      var7[var10002] = var8 & 16777215;
      var6[3] = var2.field27.fn50(0.0F) & 16777215;
      var6[4] = var2.field30.fn50(0.0F) & 16777215;
      return var6;
   }

   public void fn692() {
      Module[] _op10000 = fn693();
      this.field9.clear();
      this.intVal5 = -1;
      this.field5.clear();
      this.intVal1 = -1;
      Module[] var1 = _op10000;
      this.field6 = null;
      this.list1 = List.of();
      this.longVal1 = -1L;
      this.str1 = "";
      this.longVal4 = 0L;
      LyricsRenderEngine var2 = this;
      if (var1 == null) {
         if (this.field12 != null) {
            this.field12.close();
         }

         this.field12 = null;
         this.field13 = this.field14 = null;
         this.intVal3 = this.intVal4 = -1;
         this.str4 = "";
         this.intVal8 = -1;
         this.str3 = "";
         this.field15 = null;
         this.mcObj6 = this.mcObj5 = null;
         this.longVal7 = 0L;
         this.flag1 = false;
         var2 = this;
      }

      var2.str5 = null;
   }

   private static void fn1(class_243 var0, double var1, double var3, int var5, double var6, double var8) {
      WorldFxRenderer.fn2(
         NetEnum2.field3, var0.field_1352, var0.field_1351, var0.field_1350, (float)var1, (float)var3, var5 & 16777215 | (int)(255.0 * var6) << 24, true
      );
   }

   public static void fn2(Module[] var0) {
      arr2 = var0;
   }

   public static Module[] fn693() {
      return arr2;
   }
}
