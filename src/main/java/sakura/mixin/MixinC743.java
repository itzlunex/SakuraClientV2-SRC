package sakura.mixin;

import net.minecraft.class_10185;
import net.minecraft.class_241;
import net.minecraft.class_310;
import net.minecraft.class_743;
import net.minecraft.class_744;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sakura.SakuraClient;
import sakura.module.AntiWeb;
import sakura.module.ComboStrafeTargetStrafeBase;
import sakura.module.Freecam;
import sakura.ui.CombatTargetTracker;
import sakura.ui.UiHelper6;

@Mixin(
   value = {class_743.class},
   remap = false
)
public abstract class MixinC743 extends class_744 {
   @Inject(
      method = {"method_3129"},
      at = {@At("TAIL")}
   )
   private void fn4(CallbackInfo var1) {
      class_310 var2 = class_310.method_1551();
      if (Freecam.fn255()) {
         Freecam.fn1(this.field_54155);
         this.field_54155 = new class_10185(false, false, false, false, false, false, false);
         this.field_55868 = new class_241(0.0F, 0.0F);
      } else if (var2.field_1724 != null && var2.field_1687 != null && var2.field_1755 == null && var2.method_1569()) {
         boolean var3 = this.field_54155.comp_3163() || CombatTargetTracker.fn87(SakuraClient.str3);
         if (CombatTargetTracker.fn86(SakuraClient.str2) instanceof AntiWeb var4) {
            var3 |= var4.fn327();
         }

         float[] var11 = null;

         for (String var8 : new String[]{SakuraClient.str4, SakuraClient.str19}) {
            if (CombatTargetTracker.fn86(var8) instanceof ComboStrafeTargetStrafeBase var9) {
               var11 = var9.fn284();
               if (var11 != null) {
                  break;
               }
            }
         }

         boolean var13 = this.field_54155.comp_3159();
         boolean var14 = this.field_54155.comp_3160();
         boolean var15 = this.field_54155.comp_3161();
         boolean var16 = this.field_54155.comp_3162();
         if (var11 != null) {
            int[] var17 = UiHelper6.fn17(var11[0], var11[1]);
            var13 = var17[1] > 0;
            var14 = var17[1] < 0;
            var15 = var17[0] > 0;
            var16 = var17[0] < 0;
            this.field_55868 = new class_241((var15 ? 1.0F : 0.0F) - (var16 ? 1.0F : 0.0F), (var13 ? 1.0F : 0.0F) - (var14 ? 1.0F : 0.0F)).method_35581();
         }

         boolean var18 = !CombatTargetTracker.fn600() && this.field_54155.comp_3165();
         if (CombatTargetTracker.fn600()) {
            var2.field_1724.method_5728(false);
         }

         this.field_54155 = new class_10185(var13, var14, var15, var16, var3, this.field_54155.comp_3164(), var18);
      }
   }
}
