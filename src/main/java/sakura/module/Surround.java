package sakura.module;
import net.minecraft.class_310;

import java.util.Iterator;
import net.minecraft.class_1713;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2346;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2350.class_2353;
import sakura.core.Category;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;

public final class Surround extends CombatModule {
   public EventHelper2 field1 = this.fn1("Auto-disable", true);
   public EventHelper2 field2 = this.fn1("Repair", false);
   public EventHelper2 field3 = this.fn1("Center", true);
   public EventHelper2 field4 = this.fn1("Rotate", true);
   public NumberSetting field5 = this.fn1("Blocks per tick", 2.0, 1.0, 8.0, 1.0);
   public class_2338 mcObj1;

   public Surround() {
      super("Surround", "Build a reinforced enclosure with supports from your inventory.", Category.field6, SubCategory.field23);
   }

   @Override
   public void fn76() {
      this.mcObj1 = null;
      this.fn310();
   }

   public boolean fn1(class_2338 var1, int var2) {
      boolean var15 = false;
      Module[] var3 = Category.fn120();
      int var10000 = ((fn10(var1).method_45474()) ? 1 : 0);
      if (var3 != null) {
         if (var10000 != 0) {
            var10000 = ((fn305().method_56093(var1, 0.0)) ? 1 : 0);
            if (var3 == null) {
               return (var10000 != 0);
            }

            if (var10000 != 0) {
               class_2350[] var4 = class_2350.values();
               int var5 = var4.length;
               int var6 = 0;

               while (true) {
                  if (var6 < var5) {
                     class_2350 var7 = var4[var6];
                     class_2338 var8 = var1.method_10093(var7);
                     if (var3 != null) {
                        var10000 = ((fn10(var8).method_26212(class_310.method_1551().field_1687, var8)) ? 1 : 0);
                        if (var3 == null) {
                           break;
                        }

                        if (var10000 != 0) {
                           return fn1(fn1(var8, var7.method_10153()), this.field4.fn705());
                        }

                        var6++;
                     }

                     if (var3 != null) {
                        continue;
                     }
                  }

                  label119: {
                     class_2338 var14 = this.mcObj1;
                     if (var3 != null) {
                        if (this.mcObj1 == null) {
                           break label119;
                        }

                        var14 = var1;
                     }

                     var10000 = ((var14.equals(this.mcObj1.method_10086(2))) ? 1 : 0);
                     if (var3 == null) {
                        break;
                     }

                     if (var10000 != 0) {
                        Iterator var9 = class_2353.field_11062.iterator();

                        while (true) {
                           if (var9.hasNext()) {
                              class_2350 var10 = (class_2350)var9.next();
                              class_2338 var11 = var1.method_10093(var10);
                              class_2338 var12 = var11.method_10074();
                              var15 = fn10(var11).method_45474();
                              if (var3 == null) {
                                 break;
                              }

                              label122: {
                                 if (var3 != null) {
                                    if (!var15) {
                                       break label122;
                                    }

                                    var15 = fn10(var12).method_26212(class_310.method_1551().field_1687, var12);
                                 }

                                 if (var3 != null) {
                                    if (!var15) {
                                       break label122;
                                    }

                                    var15 = fn1(fn1(var12, class_2350.field_11036), this.field4.fn705());
                                 }

                                 if (var3 == null) {
                                    return var15;
                                 }

                                 if (var15) {
                                    return true;
                                 }
                              }

                              if (var3 != null) {
                                 continue;
                              }
                           }

                           var15 = false;
                           break;
                        }

                        return var15;
                     }
                  }

                  var10000 = var2;
                  break;
               }

               if (var3 != null) {
                  if (var10000 <= 0) {
                     return false;
                  }

                  var10000 = ((this.fn1(var1.method_10074(), var2 - 1)) ? 1 : 0);
               }

               if (var3 == null) {
                  return (var10000 != 0);
               }

               if (var10000 != 0) {
                  return true;
               }

               return false;
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void fn75() {
      float var38 = 0.0F;
      int var35 = 0;
      int var36 = 0;
      Module[] var1;
      byte var10000;
      label462: {
         label441: {
            var1 = Category.fn120();
            var10000 = (byte)((fn308()) ? 1 : 0);
            if (var1 != null) {
               if (var10000 == 0) {
                  break label441;
               }

               var10000 = (byte)((fn311()) ? 1 : 0);
            }

            if (var1 == null) {
               break label462;
            }

            if (var10000 == 0) {
               var10000 = (byte)((this.fn309()) ? 1 : 0);
               break label462;
            }
         }

         this.fn76();
         return;
      }

      if (var1 != null) {
         if (var10000 == 0) {
            return;
         }

         var10000 = -1;
      }

      int var2 = var10000;
      int var3 = fn306();
      boolean var14 = false /* VF: Semaphore variable */;

      label442: {
         label443: {
            label444: {
               label417: {
                  label416: {
                     try {
                        label348: {
                           var14 = true;
                           class_2338 var34 = this.mcObj1;
                           if (var1 != null) {
                              if (this.mcObj1 == null) {
                                 this.mcObj1 = fn305().method_24515();
                                 var35 = ((this.field3.fn705()) ? 1 : 0);
                                 if (var1 == null) {
                                    break label348;
                                 }

                                 if (var35 != 0) {
                                    class_243 var4 = this.mcObj1.method_61082();
                                    fn305().method_5814(var4.field_1352, fn305().method_23318(), var4.field_1350);
                                 }
                              }

                              var34 = this.mcObj1;
                           }

                           var35 = ((var34.equals(fn305().method_24515())) ? 1 : 0);
                        }

                        if (var1 != null) {
                           if (var35 == 0) {
                              this.fn1(false, true);
                              var14 = false;
                              break label442;
                           }

                           var35 = -1;
                        }

                        int var16 = var35;
                        float var5 = -1.0F;
                        int var6 = 0;

                        while (true) {
                           if (var6 < 36) {
                              class_1792 var8 = fn25(var6).method_7909();
                              label318:
                              if (var1 != null) {
                                 var36 = ((var8 instanceof class_1747) ? 1 : 0);
                                 if (var1 == null) {
                                    break;
                                 }

                                 if (var36 != 0) {
                                    class_1747 var7 = (class_1747)var8;
                                    class_2248 var18 = var7.method_7711();
                                    if (var1 == null) {
                                       break label318;
                                    }

                                    label331:
                                    if (!(var18 instanceof class_2346)) {
                                       class_2248 var37 = var18;
                                       if (var1 != null) {
                                          if (!var18.method_9564().method_26212(class_310.method_1551().field_1687, this.mcObj1)) {
                                             break label331;
                                          }

                                          var37 = var18;
                                       }

                                       label324: {
                                          if (var1 != null) {
                                             if (var37 == class_2246.field_10540) {
                                                var38 = Float.MAX_VALUE;
                                                break label324;
                                             }

                                             var37 = var18;
                                          }

                                          var38 = var37.method_9520();
                                       }

                                       float var9 = var38;
                                       if (var1 == null) {
                                          break label318;
                                       }

                                       if (var9 > var5) {
                                          var16 = var6;
                                          var5 = var9;
                                       }
                                    }
                                 }

                                 var6++;
                              }

                              if (var1 != null) {
                                 continue;
                              }
                           }

                           var6 = 1;
                           var36 = 0;
                           break;
                        }

                        int var17 = var36;
                        int var19 = 0;

                        label413:
                        while (true) {
                           var10000 = (byte)((byte)(var19));
                           byte var10001 = 3;

                           label410:
                           while (var10000 < var10001) {
                              if (var1 == null) {
                                 var14 = false;
                                 break label413;
                              }

                              for (class_2350 var10 : class_2353.field_11062) {
                                 var10000 = (byte)((byte)(var19));
                                 var10001 = 2;
                                 if (var1 == null) {
                                    continue label410;
                                 }

                                 label451: {
                                    if (var1 != null) {
                                       if (var19 == 2 && var10 != class_2350.field_11043) {
                                          break label451;
                                       }

                                       var10000 = (byte)((byte)(var19));
                                       var10001 = 2;
                                    }

                                    class_2338 var11 = var10000 == var10001 ? this.mcObj1.method_10086(2) : this.mcObj1.method_10086(var19).method_10093(var10);
                                    var10000 = (byte)((fn10(var11).method_45474()) ? 1 : 0);
                                    if (var1 != null) {
                                       if (var10000 == 0) {
                                          break label451;
                                       }

                                       var6 = 0;
                                       var10000 = (byte)((byte)(var16));
                                    }

                                    if (var1 != null) {
                                       if (var10000 < 0) {
                                          this.fn27("No solid blocks");
                                          var14 = false;
                                          break label443;
                                       }

                                       var10000 = (byte)((byte)(var16));
                                    }

                                    if (var1 != null) {
                                       if (var10000 >= 9) {
                                          class_310.method_1551().field_1761.method_2906(fn305().field_7498.field_7763, var16, var3, class_1713.field_7791, fn305());
                                          var2 = var16;
                                          var16 = var3;
                                       }

                                       fn26(var16);
                                       var10000 = (byte)((this.fn1(var11, 2)) ? 1 : 0);
                                    }

                                    if (var1 != null) {
                                       if (var10000 == 0) {
                                          break label451;
                                       }

                                       var10000 = (byte)((byte)(++var17));
                                    }

                                    if (var1 == null) {
                                       var14 = false;
                                       break label444;
                                    }

                                    if (var10000 >= this.field5.fn719()) {
                                       var14 = false;
                                       break label416;
                                    }
                                 }

                                 if (var1 == null) {
                                    break;
                                 }
                              }

                              var19++;
                              if (var1 != null) {
                                 continue label413;
                              }
                              break;
                           }

                           var10000 = (byte)((byte)(var6));
                           if (var1 == null) {
                              var14 = false;
                              break label417;
                           }

                           if (var6 != 0) {
                              var10000 = (byte)((this.field1.fn705()) ? 1 : 0);
                              if (var1 == null) {
                                 var14 = false;
                                 break label417;
                              }

                              if (var10000 != 0) {
                                 var10000 = (byte)((this.field2.fn705()) ? 1 : 0);
                                 if (var1 == null) {
                                    var14 = false;
                                    break label417;
                                 }

                                 if (var10000 == 0) {
                                    this.fn1(false, true);
                                    var14 = false;
                                 } else {
                                    var14 = false;
                                 }
                              } else {
                                 var14 = false;
                              }
                           } else {
                              var14 = false;
                           }
                           break;
                        }
                     } finally {
                        if (var14) {
                           if (var1 != null) {
                              if (var2 >= 0) {
                                 class_310.method_1551().field_1761.method_2906(fn305().field_7498.field_7763, var2, var3, class_1713.field_7791, fn305());
                              }

                              this.fn310();
                           }
                        }
                     }

                     var10000 = (byte)((byte)(var2));
                     break label417;
                  }

                  var10000 = (byte)((byte)(var2));
                  break label444;
               }

               if (var10000 >= 0) {
                  class_310.method_1551().field_1761.method_2906(fn305().field_7498.field_7763, var2, var3, class_1713.field_7791, fn305());
               }

               this.fn310();
               return;
            }

            if (var10000 >= 0) {
               class_310.method_1551().field_1761.method_2906(fn305().field_7498.field_7763, var2, var3, class_1713.field_7791, fn305());
            }

            this.fn310();
            return;
         }

         if (var1 != null) {
            if (var2 >= 0) {
               class_310.method_1551().field_1761.method_2906(fn305().field_7498.field_7763, var2, var3, class_1713.field_7791, fn305());
            }

            this.fn310();
         }

         return;
      }

      if (var1 != null) {
         if (var2 >= 0) {
            class_310.method_1551().field_1761.method_2906(fn305().field_7498.field_7763, var2, var3, class_1713.field_7791, fn305());
         }

         this.fn310();
      }
   }
}
