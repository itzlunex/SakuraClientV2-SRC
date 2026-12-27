package sakura.core;

import com.mojang.brigadier.tree.RootCommandNode;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_634;
import sakura.event.NumberSetting;
import sakura.module.Module;

public final class Home extends CoreHelper21 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Home", 1.0, 1.0, 90.0, 1.0));
   private class_634 mcObj1;
   private final HomeManager field2 = new HomeManager();

   public Home() {
      super("Homereset", "One key press: delete and reset the selected home after 0.5 seconds");
   }

   @Override
   public void fn73() {
      Module[] var10000 = Category.fn120();
      this.mcObj1 = class_310.method_1551().method_1562();
      this.field2.fn262();
      Module[] var1 = var10000;
      if (this.mcObj1 != null) {
         class_310 var4 = class_310.method_1551();
         if (var1 != null) {
            if (class_310.method_1551().field_1724 == null) {
               return;
            }

            var4 = class_310.method_1551();
         }

         if (var4.field_1687 != null) {
            RootCommandNode var2 = this.mcObj1.method_2886().getRoot();
            if (var1 == null) {
               return;
            }

            if (var2.getChild("delhome") == null || var2.getChild("sethome") == null) {
               class_310.method_1551().field_1724.method_7353(class_2561.method_43470("Home reset needs both /delhome and /sethome on this server."), true);
               this.fn1(false, false);
               return;
            }

            String var3 = this.field2.fn1(this.mcObj1, this.field1.fn719(), System.nanoTime());
            if (var3 != null) {
               this.mcObj1.method_45730(var3);
            }
         }
      }
   }

   public void fn74() {
      Home var3;
      label52: {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.fn273();
         if (var1 != null) {
            if (!var10000) {
               return;
            }

            var3 = this;
            if (var1 == null) {
               break label52;
            }

            var10000 = this.field2.fn261();
         }

         if (var10000) {
            var3 = this;
            if (var1 == null) {
               break label52;
            }

            label40:
            if (this.mcObj1 == class_310.method_1551().method_1562()) {
               class_310 var4 = class_310.method_1551();
               if (var1 != null) {
                  if (class_310.method_1551().field_1724 == null) {
                     break label40;
                  }

                  var4 = class_310.method_1551();
               }

               if (var4.field_1687 != null) {
                  label32: {
                     String var2 = this.field2.fn1(class_310.method_1551().method_1562(), System.nanoTime());
                     if (var1 != null) {
                        if (var2 == null) {
                           break label32;
                        }

                        this.mcObj1.method_45730(var2);
                     }

                     this.fn1(false, false);
                  }

                  if (var1 != null) {
                     return;
                  }
               }
            }
         }

         var3 = this;
      }

      var3.fn1(false, false);
   }

   @Override
   public void fn75() {
   }

   @Override
   public void fn76() {
      this.mcObj1 = null;
      this.field2.fn262();
   }
}
