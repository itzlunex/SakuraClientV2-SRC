package sakura.core;
import net.minecraft.class_310;

import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1743;
import net.minecraft.class_746;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.module.CombatModule;
import sakura.module.Module;
import sakura.net.SubCategory;
import sakura.ui.CombatTargetTracker;

public final class BreachSwap extends CoreHelper77 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Delay", 150.0, 0.0, 500.0, 10.0, "ms"));
   private final EventHelper2 field2 = this.fn1(new EventHelper2("Switch Back", true));
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Players Only", true));
   private int intVal1 = -1;
   private int intVal2 = -1;
   private int intVal3;
   private boolean flag1;
   private class_746 mcObj1;
   private static final long longVal1;

   public BreachSwap() {
      super("Breach Swap", "Swaps before a shield-breaking attack and restores the original hotbar slot", SubCategory.field19);
   }

   public boolean fn7(class_1297 var1) {
      Module[] var2 = Category.fn120();
      byte var10000 = (byte)((this.fn273()) ? 1 : 0);
      if (var2 != null) {
         if (var10000 != 0 && class_310.method_1551().field_1724 != null) {
            if (var2 == null) {
               return (this.intVal1 != 0);
            }

            label67:
            if (this.intVal1 < 0) {
               var10000 = (byte)((this.field3.fn705()) ? 1 : 0);
               if (var2 != null) {
                  if (var10000 != 0) {
                     var10000 = (byte)((var1 instanceof class_1657) ? 1 : 0);
                     if (var2 == null) {
                        return var10000 != 0;
                     }

                     if (var10000 == 0) {
                        break label67;
                     }
                  }

                  var10000 = (byte)((var1 instanceof class_1309) ? 1 : 0);
               }

               if (var2 == null) {
                  return (var10000 != 0);
               }

               if (var10000 != 0) {
                  class_1309 var3 = (class_1309)var1;
                  boolean var8 = var3.method_6039();
                  if (var2 == null) {
                     return var8;
                  }

                  if (var8) {
                     var8 = CoreHelper76.fn296();
                     if (var2 == null) {
                        return var8;
                     }

                     if (!var8) {
                        int var4 = 0;

                        while (true) {
                           if (var4 < (int)longVal1) {
                              var8 = class_310.method_1551().field_1724.method_31548().method_5438(var4).method_7909() instanceof class_1743;
                              if (var2 == null) {
                                 break;
                              }

                              if (var2 == null) {
                                 return var8;
                              }

                              if (var8) {
                                 this.mcObj1 = class_310.method_1551().field_1724;
                                 this.intVal1 = this.mcObj1.method_31548().method_67532();
                                 this.intVal2 = var4;
                                 CombatModule.fn26(var4);
                                 this.flag1 = true;
                                 return true;
                              }

                              var4++;
                              if (var2 != null) {
                                 continue;
                              }
                           }

                           var8 = false;
                           break;
                        }

                        return var8;
                     }
                  }
               }
            }
         }

         var10000 = 0;
      }

      return var10000 != 0;
   }

   public boolean fn81() {
      Module[] var1 = Category.fn120();
      BreachSwap var10000 = this;
      if (var1 != null) {
         if (!this.fn273()) {
            return false;
         }

         var10000 = this;
      }

      class_746 var2 = var10000.mcObj1;
      if (var1 != null) {
         if (var10000.mcObj1 == null) {
            return false;
         }

         var2 = this.mcObj1;
      }

      if (var1 != null) {
         if (var2 != class_310.method_1551().field_1724) {
            return false;
         }

         var2 = this.mcObj1;
      }

      int var3 = var2.method_31548().method_67532();
      if (var1 != null) {
         if (var3 != this.intVal2) {
            return false;
         }

         var3 = ((CoreHelper76.fn296()) ? 1 : 0);
      }

      if (var1 == null) {
         return (var3 != 0);
      } else {
         return (var3 != 0);
      }
   }

   public void fn74() {
      Module[] var1 = Category.fn120();
      BreachSwap var10000 = this;
      if (var1 != null) {
         if (this.mcObj1 == null) {
            return;
         }

         var10000 = this;
      }

      if (var1 != null) {
         if (var10000.intVal1 < 0) {
            return;
         }

         this.flag1 = false;
         var10000 = this;
      }

      var10000.intVal3 = this.mcObj1.field_6012 + Math.max(1, (int)Math.ceil(this.field1.fn718() / 50.0F));
   }

   @Override
   public void fn75() {
      BreachSwap var4 = null;
      Module[] var1;
      label54: {
         var1 = Category.fn120();
         BreachSwap var10000 = this;
         if (var1 != null) {
            if (this.mcObj1 == class_310.method_1551().field_1724 && class_310.method_1551().field_1724 != null) {
               break label54;
            }

            var10000 = this;
         }

         var10000.fn122();
         if (var1 != null) {
            return;
         }
      }

      int var2 = ((this.flag1) ? 1 : 0);
      if (var1 != null) {
         if (this.flag1) {
            BreachSwap var3 = this;
            if (var1 != null) {
               if (this.fn81() && CombatTargetTracker.fn593()) {
                  return;
               }

               var3 = this;
            }

            var3.fn121();
            if (var1 != null) {
               return;
            }
         }

         var2 = this.intVal1;
      }

      label58: {
         if (var1 != null) {
            if (var2 < 0) {
               return;
            }

            var4 = this;
            if (var1 == null) {
               break label58;
            }

            var2 = this.mcObj1.field_6012;
         }

         if (var2 < this.intVal3) {
            return;
         }

         var4 = this;
      }

      var4.fn121();
   }

   private void fn121() {
      BreachSwap var10000;
      Module[] var1 = Category.fn120();
      var10000 = this;
      label32:
      if (var1 != null) {
         if (this.field2.fn705()) {
            var10000 = this;
            if (var1 == null) {
               break label32;
            }

            if (this.mcObj1 == class_310.method_1551().field_1724) {
               var10000 = this;
               if (var1 == null) {
                  break label32;
               }

               if (this.mcObj1 != null) {
                  var10000 = this;
                  if (var1 == null) {
                     break label32;
                  }

                  if (this.intVal1 >= 0) {
                     var10000 = this;
                     if (var1 == null) {
                        break label32;
                     }

                     if (this.mcObj1.method_31548().method_67532() == this.intVal2) {
                        CombatModule.fn26(this.intVal1);
                     }
                  }
               }
            }
         }

         var10000 = this;
      }

      var10000.fn122();
   }

   private void fn122() {
      Module[] var1 = Category.fn120();
      BreachSwap var10000 = this;
      if (var1 != null) {
         if (this.flag1) {
            CombatTargetTracker.fn594();
         }

         this.flag1 = false;
         this.mcObj1 = null;
         this.intVal1 = -1;
         var10000 = this;
      }

      var10000.intVal2 = -1;
   }

   @Override
   public void fn3(class_1297 var1) {
   }

   @Override
   public void fn73() {
      this.fn122();
   }

   @Override
   public void fn76() {
      this.fn121();
   }

   static {
      long var0 = 1739615504365612769L;
      long var10002 = 5357195032480280296L ^ var0;
      byte var10001 = -1;
      longVal1 = var10002;
   }
}
