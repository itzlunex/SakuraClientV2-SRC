package sakura.module;

import java.util.ArrayDeque;
import net.minecraft.class_1268;
import net.minecraft.class_243;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import net.minecraft.class_2824;
import net.minecraft.class_2828;
import net.minecraft.class_746;
import net.minecraft.class_2824.class_5908;
import sakura.core.Category;
import sakura.net.SubCategory;

public final class OneTickCombo extends CombatModule implements class_5908 {
   private final ArrayDeque<class_2596<?>> field1 = new ArrayDeque<>();
   private class_2535 mcObj1;
   private class_746 mcObj2;
   private int intVal1;
   private boolean flag1;
   private boolean flag2;
   private static final long longVal1;

   public OneTickCombo() {
      super("OneTickCombo", "Hold movement and attacks for ten ticks, then release them together in order.", Category.field8, SubCategory.field19);
   }

   public void method_34218() {
      this.flag2 = true;
   }

   public void method_34219(class_1268 var1) {
   }

   public void method_34220(class_1268 var1, class_243 var2) {
   }

   private boolean fn81() {
      OneTickCombo var2 = null;
      Module[] var1 = Category.fn120();
      class_746 var10000 = this.mcObj2;
      if (var1 != null) {
         if (this.mcObj2 == null) {
            return false;
         }

         var10000 = this.mcObj2;
      }

      label54: {
         if (var1 != null) {
            if (var10000 != fn305()) {
               return false;
            }

            var2 = this;
            if (var1 == null) {
               break label54;
            }

            var10000 = this.mcObj2;
         }

         if (!var10000.method_5805()) {
            return false;
         }

         var2 = this;
      }

      class_2535 var3 = var2.mcObj1;
      if (var1 != null) {
         if (var2.mcObj1 == null) {
            return false;
         }

         var3 = this.mcObj1;
      }

      if (var1 != null) {
         if (!var3.method_10758()) {
            return false;
         }

         var3 = this.mcObj2.field_3944.method_48296();
      }

      return var3 == this.mcObj1;
   }

   @Override
   public void fn73() {
      this.fn74();
      if (field2.fn273()) {
         this.flag1 = true;
         try {
            field2.fn1(false, false);
         } finally {
            this.flag1 = false;
         }
      }
   }

   public boolean fn1(class_2535 var1, class_2596<?> var2) {
      Module[] var3 = Category.fn120();
      boolean var10000 = this.fn273();
      if (var3 != null) {
         if (var10000) {
            if (var3 == null) {
               return this.flag1;
            }

            if (!this.flag1) {
               var10000 = Module.mcObj1.method_18854();
               if (var3 == null) {
                  return var10000;
               }

               label63:
               if (var10000) {
                  class_746 var5 = fn305();
                  if (var3 != null) {
                     if (var5 == null) {
                        break label63;
                     }

                     var5 = fn305();
                  }

                  var10000 = var5.method_5805();
                  if (var3 == null) {
                     return var10000;
                  }

                  if (var10000 && fn305().field_3944.method_48296() == var1) {
                     label49: {
                        label73: {
                           var10000 = var2 instanceof class_2824;
                           if (var3 != null) {
                              if (var10000) {
                                 class_2824 var4 = (class_2824)var2;
                                 this.flag2 = false;
                                 var4.method_34209(this);
                                 var10000 = this.flag2;
                                 if (var3 == null) {
                                    break label49;
                                 }

                                 if (!this.flag2) {
                                    return false;
                                 }
                                 break label73;
                              }

                              var10000 = var2 instanceof class_2828;
                           }

                           if (var3 == null) {
                              break label49;
                           }

                           if (!var10000) {
                              return false;
                           }
                        }

                        var10000 = this.fn81();
                     }

                     if (var3 != null) {
                        if (!var10000) {
                           this.fn74();
                           this.mcObj2 = fn305();
                           this.mcObj1 = var1;
                        }

                        this.field1.addLast(var2);
                        var10000 = true;
                     }

                     return var10000;
                  }
               }
            }
         }

         var10000 = false;
      }

      return var10000;
   }

   @Override
   public void fn75() {
      OneTickCombo var2 = null;
      Module[] var1 = Category.fn120();
      int var10000 = ((this.field1.isEmpty()) ? 1 : 0);
      if (var1 != null) {
         if (var10000 != 0) {
            return;
         }

         var10000 = ((this.fn81()) ? 1 : 0);
      }

      label35: {
         if (var1 != null) {
            if (var10000 == 0) {
               this.fn74();
               if (var1 != null) {
                  return;
               }
            }

            var2 = this;
            if (var1 == null) {
               break label35;
            }

            var10000 = ++this.intVal1;
         }

         if (var10000 < (int)longVal1) {
            return;
         }

         var2 = this;
      }

      var2.fn121();
   }

   private void fn74() {
      this.field1.clear();
      this.intVal1 = 0;
      this.mcObj1 = null;
      this.mcObj2 = null;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void fn121() {
      Module[] var10000 = Category.fn120();
      this.flag1 = true;
      Module[] var1 = var10000;
      boolean var5 = false /* VF: Semaphore variable */;

      label58: {
         try {
            var5 = true;
            if (var1 == null) {
               var5 = false;
               break label58;
            }

            if (!this.fn81()) {
               var5 = false;
            } else {
               label65: {
                  while (!this.field1.isEmpty()) {
                     class_2596 var2 = this.field1.removeFirst();
                     this.mcObj1.method_52906(var2, null, this.field1.isEmpty());
                     if (var1 == null) {
                        var5 = false;
                        return;
                     }

                     if (var1 == null) {
                        var5 = false;
                        break label65;
                     }
                  }

                  var5 = false;
               }
            }
         } finally {
            if (var5) {
               this.fn74();
               this.flag1 = false;
            }
         }

         this.fn74();
      }

      this.flag1 = false;
   }

   @Override
   public void fn76() {
      this.fn121();
   }

   static {
      long var0 = 7178402828024322210L;
      long var10002 = 8821732464516700328L ^ var0;
      byte var10001 = -1;
      longVal1 = var10002;
   }
}
