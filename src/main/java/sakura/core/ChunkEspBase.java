package sakura.core;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_310;
import net.minecraft.class_638;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.module.ModuleHelper50;

public abstract class ChunkEspBase<T> extends ModuleHelper50 {
   public final NumberSetting field1;
   private final NumberSetting field2;
   public final Map<Long, T> map1 = new LinkedHashMap<>();
   private final ArrayDeque<Long> field3 = new ArrayDeque<>();
   private final Set<Long> set1 = new HashSet<>();
   public class_1937 mcObj1;
   private CoreHelper44<T> field4;
   private int intVal1;
   private static final long longVal1;

   public ChunkEspBase(String var1, String var2) {
      this(var1, var2, true);
   }

   public ChunkEspBase(String var1, String var2, boolean var3) {
      super(var1, var2);
      NumberSetting var4 = new NumberSetting("Chunk Range", 12.0, 2.0, 24.0, 1.0);
      NumberSetting var5 = new NumberSetting("Scan Budget", 8192.0, 1024.0, 32768.0, 1024.0);
      this.field1 = var3 ? this.fn1(var4) : var4;
      this.field2 = var3 ? this.fn1(var5) : var5;
   }

   public int fn118() {
      return Math.min(24, Math.min(Math.round(this.field1.fn718()), class_310.method_1551().field_1690.method_38521() + 3));
   }

   public abstract T fn134();

   public abstract boolean fn2(class_2680 var1);

   public abstract void fn1(T var1, class_2338 var2, class_2680 var3);

   public void fn1(T var1, class_2818 var2, int var3, int var4) {
   }

   public boolean fn81() {
      return false;
   }

   public void fn1(long var1, T var3) {
      this.map1.put(var1, (T)var3);
   }

   public void fn74() {
   }

   public void fn121() {
   }

   public void fn122() {
      this.map1.clear();
      this.field3.clear();
      this.set1.clear();
      this.field4 = null;
      this.intVal1 = 0;
      this.fn74();
   }

   public void fn9(int var1, int var2) {
      Module[] var3 = Category.fn120();
      if (this.fn273()) {
         class_638 var10000 = class_310.method_1551().field_1687;
         if (var3 != null) {
            if (class_310.method_1551().field_1687 == null) {
               return;
            }

            var10000 = class_310.method_1551().field_1687;
         }

         int var6 = ((var10000.method_8393(var1, var2)) ? 1 : 0);
         if (var3 != null) {
            if (var6 == 0) {
               return;
            }

            var6 = var1;
         }

         long var4 = class_1923.method_8331(var6, var2);
         ChunkEspBase var7 = this;
         if (var3 != null) {
            if (!this.set1.add(var4)) {
               return;
            }

            var7 = this;
         }

         var7.field3.addLast(var4);
      }
   }

   public void fn3(class_2338 var1, class_2680 var2) {
      this.fn9(var1.method_10263() >> 4, var1.method_10260() >> 4);
   }

   private void fn338() {
      Module[] var10000 = Category.fn120();
      int var2 = this.fn118();
      int var3 = class_310.method_1551().field_1724.method_31476().field_9181;
      Module[] var1 = var10000;
      int var4 = class_310.method_1551().field_1724.method_31476().field_9180;
      this.map1.keySet().removeIf(var3x -> {
         Module[] var4x = Category.fn120();
         int var10000x = ((class_310.method_1551().field_1687.method_8393(class_1923.method_8325(var3x), class_1923.method_8332(var3x))) ? 1 : 0);
         if (var4x != null) {
            if (var10000x != 0) {
               var10000x = Math.abs(class_1923.method_8325(var3x) - var3);
               if (var4x == null) {
                  return var10000x != 0;
               }

               if (var10000x <= var2) {
                  var10000x = Math.abs(class_1923.method_8332(var3x) - var4);
                  if (var4x == null) {
                     return var10000x != 0;
                  }

                  if (var10000x <= var2) {
                     return false;
                  }
               }
            }

            var10000x = 1;
         }

         return var10000x != 0;
      });
      int var5 = 0;

      label50:
      while (true) {
         int var8 = var5;

         label48:
         while (var8 <= var2) {
            int var6 = -var5;

            label45:
            while (true) {
               int var9 = var6;
               int var10001 = var5;

               label43:
               while (true) {
                  if (var9 > var10001) {
                     break label45;
                  }

                  var8 = -var5;
                  if (var1 == null) {
                     continue label48;
                  }

                  int var7 = var8;

                  while (var7 <= var5) {
                     var9 = Math.max(Math.abs(var6), Math.abs(var7));
                     var10001 = var5;
                     if (var1 == null) {
                        continue label43;
                     }

                     if (var9 == var5) {
                        this.fn9(var3 + var6, var4 + var7);
                     }

                     var7++;
                     if (var1 == null) {
                        break;
                     }
                  }

                  var6++;
                  if (var1 == null) {
                     break label45;
                  }
                  break;
               }
            }

            var5++;
            if (var1 == null) {
               return;
            }
            continue label50;
         }

         return;
      }
   }

   public final void fn344() {
      int var25 = 0;
      CoreHelper44 var28 = null;
      Module[] var1 = Category.fn120();
      ChunkEspBase var10000 = this;
      if (var1 != null) {
         if (!this.fn273()) {
            return;
         }

         var10000 = this;
      }

      label174: {
         if (var1 != null) {
            if (var10000.mcObj1 == class_310.method_1551().field_1687) {
               break label174;
            }

            this.fn122();
            var10000 = this;
         }

         var10000.mcObj1 = class_310.method_1551().field_1687;
      }

      class_310 var18 = class_310.method_1551();
      if (var1 != null) {
         if (class_310.method_1551().field_1687 == null) {
            return;
         }

         var18 = class_310.method_1551();
      }

      if (var18.field_1724 != null) {
         label162: {
            var10000 = this;
            if (var1 != null) {
               if (this.intVal1++ % 100 != 0) {
                  break label162;
               }

               var10000 = this;
            }

            var10000.fn338();
         }

         long var2 = System.nanoTime() + longVal1;
         int var4 = Math.round(this.field2.fn718());

         while (var4 > 0 && System.nanoTime() < var2) {
            CoreHelper44 var21 = this.field4;
            if (var1 != null) {
               if (this.field4 == null) {
                  Long var5 = this.field3.pollFirst();
                  Long var22 = var5;
                  if (var1 != null) {
                     if (var5 == null && var1 != null) {
                        break;
                     }

                     this.set1.remove(var5);
                     var22 = var5;
                  }

                  int var6 = class_1923.method_8325(var22);
                  int var7 = class_1923.method_8332(var5);
                  if (!class_310.method_1551().field_1687.method_8393(var6, var7) && var1 != null) {
                     continue;
                  }

                  this.field4 = new CoreHelper44(this, var5, class_310.method_1551().field_1687.method_8497(var6, var7));
               }

               var21 = this.field4;
            }

            label151: {
               label150: {
                  int var14 = class_1923.method_8325(var21.longVal1);
                  int var15 = class_1923.method_8332(this.field4.longVal1);
                  if (class_310.method_1551().field_1687.method_8393(var14, var15)) {
                     var10000 = this;
                     if (var1 == null) {
                        break label150;
                     }

                     if (this.field4.mcObj1 == class_310.method_1551().field_1687.method_8497(var14, var15)) {
                        label145: {
                           label186: {
                              class_2826[] var16 = this.field4.mcObj1.method_12006();
                              int var24 = this.field4.intVal1;
                              if (var1 != null) {
                                 if (this.field4.intVal1 < var16.length) {
                                    label139: {
                                       label189: {
                                          class_2826 var8;
                                          var8 = var16[this.field4.intVal1];
                                          var25 = this.field4.intVal2;
                                          label137:
                                          if (var1 != null) {
                                             if (this.field4.intVal2 == 0) {
                                                class_2826 var26 = var8;
                                                if (var1 != null) {
                                                   if (var8 == null) {
                                                      break label189;
                                                   }

                                                   var26 = var8;
                                                }

                                                var25 = ((var26.method_38292()) ? 1 : 0);
                                                if (var1 != null) {
                                                   if (var25 != 0) {
                                                      break label189;
                                                   }

                                                   var25 = ((var8.method_19523(this::fn2)) ? 1 : 0);
                                                }

                                                if (var1 == null) {
                                                   break label137;
                                                }

                                                if (var25 == 0) {
                                                   break label189;
                                                }
                                             }

                                             var25 = this.field4.intVal2++;
                                          }

                                          label120: {
                                             label191: {
                                                int var9 = var25;
                                                int var10 = var9 & 15;
                                                int var11 = var9 >> 4 & 15;
                                                int var12 = var9 >> 8;
                                                class_2680 var13 = var8.method_12254(var10, var12, var11);
                                                int var27 = ((this.fn2(var13)) ? 1 : 0);
                                                if (var1 != null) {
                                                   if (var27 != 0) {
                                                      this.fn1(
                                                         this.field4.field1,
                                                         new class_2338(
                                                            (var14 << 4) + var10,
                                                            this.field4.mcObj1.method_31607() + (this.field4.intVal1 << 4) + var12,
                                                            (var15 << 4) + var11
                                                         ),
                                                         var13
                                                      );
                                                   }

                                                   var4--;
                                                   var28 = this.field4;
                                                   if (var1 == null) {
                                                      break label191;
                                                   }

                                                   var27 = this.field4.intVal2;
                                                }

                                                if (var27 != 4096) {
                                                   break label120;
                                                }

                                                this.field4.intVal2 = 0;
                                                var28 = this.field4;
                                             }

                                             var28.intVal1++;
                                          }

                                          if (var1 != null) {
                                             break label139;
                                          }
                                       }

                                       this.field4.intVal1++;
                                    }

                                    if (var1 != null) {
                                       break label145;
                                    }
                                 }

                                 var10000 = this;
                                 if (var1 == null) {
                                    break label186;
                                 }

                                 var24 = ((this.fn81()) ? 1 : 0);
                              }

                              if (var24 != 0) {
                                 var10000 = this;
                                 if (var1 == null) {
                                    break label186;
                                 }

                                 if (this.field4.intVal3 < 256) {
                                    int var17 = this.field4.intVal3++;
                                    this.fn1(this.field4.field1, this.field4.mcObj1, var17 & 15, var17 >> 4);
                                    var4--;
                                    if (var1 != null) {
                                       break label145;
                                    }
                                 }
                              }

                              this.fn1(this.field4.longVal1, this.field4.field1);
                              var10000 = this;
                           }

                           var10000.field4 = null;
                        }

                        if (var1 != null) {
                           break label151;
                        }
                     }
                  }

                  var10000 = this;
               }

               var10000.field4 = null;
            }

            if (var1 == null) {
               break;
            }
         }

         this.fn121();
      }
   }

   @Override
   public final void fn75() {
   }

   @Override
   public void fn73() {
      this.fn122();
      this.mcObj1 = null;
   }

   @Override
   public void fn76() {
      this.fn122();
      this.mcObj1 = null;
   }

   static {
      long var0 = 5512269750148878138L;
      long var10002 = 5512269750150876090L ^ var0;
      byte var10001 = -1;
      longVal1 = var10002;
   }
}
