package sakura.module;
import net.minecraft.class_310;

import java.util.Iterator;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_1893;
import net.minecraft.class_3489;
import net.minecraft.class_6880;
import sakura.core.Category;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;

public final class AutoLunge extends CombatModule {
   public NumberSetting field1 = this.fn1("Swap delay", 0.0, 0.0, 20.0, 1.0);
   public EventHelper3 field2 = this.fn1("Item pool", new String[]{"Any", "Blocks", "Tools", "Empty hand"});
   public EventHelper2 field3 = this.fn1("Randomize", true);
   public EventHelper2 field4 = this.fn1("Only when attacking", false);
   public int intVal1;
   public int intVal2;
   public int intVal3 = -1;
   public final int[] arr1 = new int[9];

   public static boolean fn1(class_1799 var0) {
      boolean var4 = false;
      Module[] var1 = Category.fn120();
      class_1799 var10000 = var0;
      if (var1 != null) {
         if (!var0.method_31573(class_3489.field_63257)) {
            return false;
         }

         var10000 = var0;
      }

      Iterator var2 = var10000.method_58657().method_57534().iterator();

      while (true) {
         if (var2.hasNext()) {
            class_6880 var3 = (class_6880)var2.next();
            var4 = var3.method_40225(class_1893.field_63420);
            if (var1 == null) {
               break;
            }

            if (var1 == null) {
               return var4;
            }

            if (var4) {
               return true;
            }

            if (var1 != null) {
               continue;
            }
         }

         var4 = false;
         break;
      }

      return var4;
   }

   public AutoLunge() {
      super("AutoLunge", "Cycle eligible hotbar slots and return to a Lunge spear.", Category.field8, SubCategory.field19);
   }

   @Override
   public void fn76() {
      this.fn310();
      this.intVal1 = this.intVal2 = 0;
      this.intVal3 = -1;
   }

   @Override
   public void fn75() {
      AutoLunge var11 = null;
      Module[] var1;
      int var10000;
      label258: {
         label257: {
            label262: {
               var1 = Category.fn120();
               var10000 = ((fn308()) ? 1 : 0);
               if (var1 != null) {
                  if (var10000 == 0) {
                     break label262;
                  }

                  var10000 = class_310.method_1551().method_1569() ? 1 : 0;
               }

               if (var1 != null) {
                  if (var10000 == 0) {
                     break label262;
                  }

                  var10000 = ((this.field4.fn705()) ? 1 : 0);
               }

               label245:
               if (var1 != null) {
                  if (var10000 != 0) {
                     var10000 = ((class_310.method_1551().field_1690.field_1886.method_1434()) ? 1 : 0);
                     if (var1 == null) {
                        break label245;
                     }

                     if (var10000 == 0) {
                        break label262;
                     }
                  }

                  var10000 = ((fn311()) ? 1 : 0);
               }

               if (var1 == null) {
                  break label258;
               }

               if (var10000 == 0) {
                  break label257;
               }
            }

            this.fn76();
            if (var1 != null) {
               return;
            }
         }

         var10000 = ((this.fn309()) ? 1 : 0);
      }

      if (var1 != null) {
         if (var10000 == 0) {
            return;
         }

         var10000 = this.intVal1--;
      }

      if (var1 != null) {
         if (var10000 > 0) {
            return;
         }

         var10000 = -1;
      }

      int var2 = var10000;
      int var3 = 0;
      int[] var4 = this.arr1;
      int var5 = 0;

      label218: {
         while (var5 < 9) {
            class_1799 var6 = fn25(var5);
            var10000 = ((fn1(var6)) ? 1 : 0);
            if (var1 == null) {
               break label218;
            }

            label264: {
               if (var1 != null) {
                  if (var10000 != 0) {
                     var10000 = var2;
                     label209:
                     if (var1 != null) {
                        if (var2 >= 0) {
                           var10000 = var5;
                           if (var1 == null) {
                              break label209;
                           }

                           if (var5 != this.intVal3) {
                              break label264;
                           }
                        }

                        var10000 = var5;
                     }

                     var2 = var10000;
                     if (var1 != null) {
                        break label264;
                     }
                  }

                  var10000 = ((fn305().method_7357().method_7904(var6)) ? 1 : 0);
               }

               if (var1 != null) {
                  if (var10000 != 0) {
                     break label264;
                  }

                  var10000 = ((this.field2.fn98("Empty hand")) ? 1 : 0);
               }

               label266: {
                  if (var1 != null) {
                     if (var10000 != 0) {
                        if (!var6.method_7960()) {
                           break label264;
                        }
                        break label266;
                     }

                     var10000 = ((var6.method_7960()) ? 1 : 0);
                  }

                  if (var1 != null) {
                     if (var10000 != 0) {
                        break label264;
                     }

                     var10000 = ((this.field2.fn98("Any")) ? 1 : 0);
                  }

                  if (var1 != null) {
                     if (var10000 != 0) {
                        break label266;
                     }

                     var10000 = ((this.field2.fn98("Blocks")) ? 1 : 0);
                  }

                  label180:
                  if (var1 != null) {
                     if (var10000 != 0) {
                        var10000 = ((var6.method_7909() instanceof class_1747) ? 1 : 0);
                        if (var1 == null) {
                           break label180;
                        }

                        if (var10000 != 0) {
                           break label266;
                        }
                     }

                     var10000 = ((this.field2.fn98("Tools")) ? 1 : 0);
                  }

                  if (var1 != null) {
                     if (var10000 == 0) {
                        break label264;
                     }

                     var10000 = ((var6.method_7963()) ? 1 : 0);
                  }

                  if (var10000 == 0) {
                     break label264;
                  }
               }

               var4[var3++] = var5;
            }

            var5++;
            if (var1 == null) {
               break;
            }
         }

         var10000 = this.intVal3;
      }

      label135:
      if (var1 != null) {
         if (var10000 < 0) {
            var10000 = var3;
            if (var1 == null) {
               break label135;
            }

            if (var3 > 1) {
               var5 = 0;

               while (var5 < var3) {
                  label146: {
                     int[] var10 = var4;
                     int var12 = var5;
                     if (var1 != null) {
                        var10000 = var4[var5];
                        if (var1 == null) {
                           break label135;
                        }

                        if (var10000 != fn306()) {
                           break label146;
                        }

                        var10 = var4;
                        var12 = var5;
                     }

                     var10[var12] = var4[--var3];
                     if (var1 != null) {
                        break;
                     }
                  }

                  var5++;
                  if (var1 == null) {
                     break;
                  }
               }
            }
         }

         var10000 = var2;
      }

      label130: {
         label278: {
            if (var1 != null) {
               if (var10000 < 0) {
                  break label278;
               }

               var10000 = var3;
            }

            if (var1 != null) {
               if (var10000 == 0) {
                  var11 = this;
                  if (var1 == null) {
                     break label130;
                  }

                  if (this.intVal3 < 0) {
                     break label278;
                  }
               }

               var10000 = this.intVal3;
            }

            label107:
            if (var1 != null) {
               if (var10000 < 0) {
                  int var14;
                  label112: {
                     var14 = ((this.field3.fn705()) ? 1 : 0);
                     if (var1 != null) {
                        if (var14 != 0) {
                           var14 = ThreadLocalRandom.current().nextInt(var3);
                           break label112;
                        }

                        var14 = this.intVal2++;
                     }

                     var14 = Math.floorMod(var14, var3);
                  }

                  fn26(var4[var14]);
                  this.intVal3 = var2;
                  var10000 = this.field1.fn719();
                  if (var1 == null) {
                     break label107;
                  }

                  if (var10000 > 0) {
                     this.intVal1 = Math.max(0, this.field1.fn719() - 1);
                     return;
                  }
               }

               var10000 = var2;
            }

            fn26(var10000);
            this.intVal3 = -1;
            this.intVal1 = Math.max(0, this.field1.fn719() - 1);
            if (var1 != null) {
               return;
            }
         }

         var11 = this;
      }

      var11.fn27("Need Lunge spear and eligible slot");
   }
}
