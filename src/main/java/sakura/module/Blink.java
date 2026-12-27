package sakura.module;

import java.util.ArrayDeque;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_238;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import net.minecraft.class_2824;
import net.minecraft.class_2828;
import net.minecraft.class_746;
import sakura.core.Category;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;

public final class Blink extends CombatModule {
   public NumberSetting field1 = this.fn1("Max seconds", 3.0, 0.25, 15.0, 0.25);
   public NumberSetting field2 = this.fn1("Max packets", 80.0, 5.0, 500.0, 5.0);
   public EventHelper2 field3 = this.fn1("Auto-release", true);
   public EventHelper2 field4 = this.fn1("Release on attack", true);
   public EventHelper2 field5 = this.fn1("Position box", true);
   public final ArrayDeque<class_2596<?>> field6 = new ArrayDeque<>();
   public long longVal1;
   public class_2535 mcObj1;
   public boolean flag1;
   public class_238 mcObj2;

   public Blink() {
      super("Blink", "Buffer movement until released. Auto-release starts a new buffer at the limit.", Category.field3, SubCategory.field18);
   }

   @Override
   public void fn73() {
      label23: {
         Module[] var1 = Category.fn120();
         OneTickCombo var10000 = CombatModule.field5;
         if (var1 != null) {
            if (CombatModule.field5 == null) {
               break label23;
            }

            var10000 = CombatModule.field5;
         }

         if (var1 != null) {
            if (!var10000.fn273()) {
               break label23;
            }

            var10000 = CombatModule.field5;
         }

         var10000.fn1(false, false);
      }

      this.fn74();
   }

   public void fn74() {
      Module[] var1;
      class_238 var2;
      label25: {
         Module[] _op10000 = Category.fn120();
         this.longVal1 = System.nanoTime();
         var1 = _op10000;
         class_746 var10001 = fn305();
         if (var1 != null) {
            if (var10001 == null) {
               var2 = null;
               break label25;
            }

            var10001 = fn305();
         }

         var2 = var10001.method_5829();
      }

      class_2535 var4 = null;
      label19: {
         this.mcObj2 = var2;
         class_746 var3 = fn305();
         if (var1 != null) {
            if (var3 == null) {
               var4 = null;
               break label19;
            }

            var3 = fn305();
         }

         var4 = var3.field_3944.method_48296();
      }

      this.mcObj1 = var4;
   }

   public synchronized boolean fn1(class_2535 var1, class_2596<?> var2) {
      Module[] var3 = Category.fn120();
      int var10000 = ((this.fn273()) ? 1 : 0);
      if (var3 != null) {
         if (var10000 != 0) {
            if (var3 == null) {
               return this.flag1;
            }

            label56:
            if (!this.flag1 && var1 == this.mcObj1) {
               var10000 = Module.mcObj1.method_18854() ? 1 : 0;
               if (var3 != null) {
                  if (var10000 == 0) {
                     break label56;
                  }

                  var10000 = ((var2 instanceof class_2824) ? 1 : 0);
               }

               label43:
               if (var3 != null) {
                  if (var10000 != 0) {
                     var10000 = ((this.field4.fn705()) ? 1 : 0);
                     if (var3 == null) {
                        break label43;
                     }

                     if (var10000 != 0) {
                        this.fn1(false, true);
                        return false;
                     }
                  }

                  var10000 = ((var2 instanceof class_2828) ? 1 : 0);
               }

               if (var3 != null) {
                  if (var10000 == 0) {
                     return false;
                  }

                  this.field6.add(var2);
                  var10000 = this.field6.size();
               }

               if (var3 != null) {
                  if (var10000 >= this.field2.fn719()) {
                     this.fn121();
                  }

                  var10000 = 1;
               }

               return (var10000 != 0);
            }
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   public void fn121() {
      Module[] var1 = Category.fn120();
      Blink var10000 = this;
      if (var1 != null) {
         if (this.field3.fn705()) {
            this.fn122();
            this.fn74();
            if (var1 != null) {
               return;
            }
         }

         var10000 = this;
      }

      var10000.fn1(false, true);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public synchronized void fn122() {
      Module[] var10000 = Category.fn120();
      this.flag1 = true;
      Module[] var1 = var10000;
      boolean var4 = false /* VF: Semaphore variable */;

      label84: {
         try {
            var4 = true;
            if (var1 == null) {
               var4 = false;
               break label84;
            }

            if (this.mcObj1 != null) {
               if (var1 == null) {
                  var4 = false;
                  break label84;
               }

               label79:
               if (this.mcObj1.method_10758()) {
                  class_746 var17 = fn305();
                  if (var1 != null) {
                     if (var17 == null) {
                        var4 = false;
                        break label79;
                     }

                     var17 = fn305();
                  }

                  if (var17.field_3944.method_48296() != this.mcObj1) {
                     var4 = false;
                  } else {
                     label91: {
                        while (!this.field6.isEmpty()) {
                           this.mcObj1.method_10743(this.field6.remove());
                           if (var1 == null) {
                              var4 = false;
                              return;
                           }

                           if (var1 == null) {
                              var4 = false;
                              break label91;
                           }
                        }

                        var4 = false;
                     }
                  }
               } else {
                  var4 = false;
               }
            } else {
               var4 = false;
            }
         } finally {
            if (var4) {
               this.field6.clear();
               this.flag1 = false;
               this.mcObj2 = null;
               this.mcObj1 = null;
            }
         }

         this.field6.clear();
         this.flag1 = false;
         this.mcObj2 = null;
      }

      this.mcObj1 = null;
   }

   @Override
   public void fn75() {
      Blink var2;
      label41: {
         Module[] var1 = Category.fn120();
         label40:
         if (fn305() != null) {
            label38: {
               label45: {
                  class_2535 var10000 = this.mcObj1;
                  if (var1 != null) {
                     if (this.mcObj1 != null) {
                        var2 = this;
                        if (var1 == null) {
                           break label41;
                        }

                        if (this.mcObj1 != fn305().field_3944.method_48296()) {
                           break label40;
                        }
                     }

                     var2 = this;
                     if (var1 == null) {
                        break label45;
                     }

                     var10000 = this.mcObj1;
                  }

                  if (var10000 != null) {
                     break label38;
                  }

                  var2 = this;
               }

               var2.fn74();
            }

            if (!(System.nanoTime() - this.longVal1 >= this.field1.fn718() * 1.0E9)) {
               return;
            }

            this.fn121();
            if (var1 != null) {
               return;
            }
         }

         var2 = this;
      }

      var2.fn1(false, false);
   }

   @Override
   public void fn76() {
      this.fn122();
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      class_238 var3 = this.mcObj2;
      if (var3 != null && this.field5.fn705()) {
         WorldFxRenderer.fn1(
            var3.field_1323, var3.field_1322, var3.field_1321, var3.field_1320, var3.field_1325, var3.field_1324, 872393420, 1442818764, -855659828, 1.5F
         );
      }
   }
}
