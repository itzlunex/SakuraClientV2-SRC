package sakura.ui;

import com.google.gson.JsonObject;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_437;
import sakura.config.ConfigHelper1;

public final class ConfigShareScreen extends SakuraModalScreen {
   private static final int intVal1 = 1500000;
   private final boolean flag1;
   private final String str1;
   private class_342 mcObj1;
   private JsonObject field1;
   private String str2;

   public ConfigShareScreen(class_437 var1, boolean var2, String var3) {
      super(var1);
      String[] var10000 = CombatTargetTracker.fn603();
      String[] var4 = var10000;
      this.flag1 = var2;
      this.str1 = var3;
      ConfigShareScreen var5 = this;
      String var10001 = var3;
      if (var4 != null) {
         var5 = this;
         var10001 = var2 ? "Share this code with another Sakura user." : "Paste a SAKURA1 code, then check the preview before applying.";
      }

      var5.str2 = var10001;
   }

   public void method_25426() {
      this.mcObj1 = (class_342)this.method_37063(new SakuraTextField(this.field_22793, 0, 0, 100, 24, class_2561.method_43470("Configuration code")));
      this.mcObj1.method_1880(1500000);
      String[] var10000 = CombatTargetTracker.fn603();
      this.mcObj1.method_1852(this.str1);
      this.mcObj1.method_1870(false);
      String[] var1 = var10000;
      ConfigShareScreen var2 = this;
      if (var1 != null) {
         if (this.flag1) {
            this.mcObj1.method_1888(false);
         }

         this.mcObj1.method_1863(var1x -> this.field1 = null);
         var2 = this;
      }

      var2.method_48265(this.mcObj1);
   }

   private void fn1(class_332 var1, String var2, int var3, int var4, float var5) {
      ConfigHelper1.fn1(var1, var2, (float)var3, (float)var4, var5, -1, false);
   }

   private void fn1(class_332 var1, String var2, int var3, int var4, int var5, int var6, int var7) {
      float var10001;
      float var10002;
      float var10003;
      float var10005;
      int var10006;
      label38: {
         label40: {
            String[] var10000 = CombatTargetTracker.fn603();
            var1.method_71048();
            String[] var8 = var10000;
            var10001 = var3;
            var10002 = var4;
            var10003 = var5;
            var10005 = this.fn47(6.0F);
            var10006 = var6;
            int var10007 = var3;
            if (var8 != null) {
               if (var6 < var3) {
                  break label40;
               }

               var10006 = var6;
               var10007 = var3 + var5;
            }

            if (var8 != null) {
               if (var10006 >= var10007) {
                  break label40;
               }

               var10006 = var7;
               var10007 = var4;
            }

            if (var8 != null) {
               if (var10006 < var10007) {
                  break label40;
               }

               var10006 = var7;
               if (var8 == null) {
                  break label38;
               }

               var10007 = var4 + 24;
            }

            if (var10006 < var10007) {
               var10006 = -14013904;
               break label38;
            }
         }

         var10006 = -14540249;
      }

      ConfigHelper1.fn1(var1, var10001, var10002, var10003, 24.0F, var10005, var10006);
      this.fn1(var1, var2, var3 + 8, var4 + 9, 7.0F);
   }

   @Override
   public void fn1(class_332 var1, int var2, int var3, float var4) {
      String[] var5 = CombatTargetTracker.fn603();
      this.fn1(
         var1,
         this.flag1 ? "Export Configuration" : "Import Configuration",
         this.flag1 ? "Share your Sakura modules and settings" : "Restore the same modules and settings from a code"
      );
      ConfigShareScreen var10000 = this;
      class_332 var10001 = var1;
      String var10002 = "Configuration code";
      if (var5 != null) {
         this.fn1(var1, "Configuration code", this.intVal1 + 16, this.intVal2 + 62, 7.0F);
         this.fn1(this.mcObj1, this.intVal1 + 16, this.intVal2 + 77, this.intVal3 - 112, var1, var2, var3);
         var10000 = this;
         var10001 = var1;
         var10002 = this.flag1 ? "Copy" : "Paste";
      }

      var10000.fn1(var10001, var10002, this.intVal1 + this.intVal3 - 88, this.intVal2 + 77, 72, var2, var3);
      var10000 = this;
      if (var5 != null) {
         if (!this.flag1) {
            this.fn1(var1, this.field1 == null ? "Preview" : "Apply Config", this.intVal1 + 16, this.intVal2 + 118, 110, var2, var3);
         }

         this.fn1(var1, "Back", this.intVal1 + this.intVal3 - 88, this.intVal2 + 118, 72, var2, var3);
         var10000 = this;
      }

      var10000.fn1(var1, ConfigHelper1.fn1(this.str2, this.intVal3 - 32, 6.5F, false), this.intVal1 + 16, this.intVal2 + 164, 6.5F);
   }

   private boolean fn1(class_11909 var1, int var2, int var3, int var4) {
      String[] var5 = CombatTargetTracker.fn603();
      double var6;
      int var10000 = (var6 = var1.comp_4798() - var2) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
      if (var5 != null) {
         if (var10000 < 0) {
            return false;
         }

         double var7;
         var10000 = (var7 = var1.comp_4798() - (var2 + var4)) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
      }

      if (var5 != null) {
         if (var10000 >= 0) {
            return false;
         }

         double var8;
         var10000 = (var8 = var1.comp_4799() - var3) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
      }

      if (var5 != null) {
         if (var10000 < 0) {
            return false;
         }

         double var9;
         var10000 = (var9 = var1.comp_4799() - (var3 + 24)) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
      }

      if (var5 == null) {
         return (var10000 != 0);
      } else {
         return (var10000 < 0);
      }
   }

   @Override
   public boolean fn1(class_11909 param1, boolean param2) {
      int var4 = this.intVal1 + this.intVal3 - 88;
      int var5 = this.intVal2 + 77;
      if (this.fn1(param1, var4, var5, 72)) {
         if (this.flag1) {
            this.field_22787.field_1774.method_1455(this.mcObj1.method_1882());
            this.str2 = "Code copied to clipboard";
         } else {
            String var6 = this.field_22787.field_1774.method_1460();
            if (var6.length() > 1500000) {
               this.str2 = "The code exceeds the input limit";
            } else {
               this.mcObj1.method_1852(var6);
            }
         }
         return true;
      }
      int var6 = this.intVal1 + this.intVal3 - 88;
      int var7 = this.intVal2 + 118;
      if (this.fn1(param1, var6, var7, 72)) {
         this.method_25419();
         return true;
      }
      if (!this.flag1 && this.fn1(param1, this.intVal1 + 16, var7, 110)) {
         if (this.field1 != null) {
            try {
               ConfigSerializer.fn9(this.field1);
               this.str2 = "Configuration imported; module states and settings restored";
               this.field1 = null;
            } catch (Exception var8) {
               this.str2 = "Import failed: " + var8.getMessage();
            }
         } else {
            String var8 = this.mcObj1.method_1882();
            this.str2 = "Validating configuration…";
            ProfileSyncManager.field1.execute(() -> this.fn88(var8));
         }
         return true;
      }
      return this.fn2(param1, param2);
   }

   @Override
   public void method_25419() {
      this.field_22787.method_1507(super.mcObj1);
   }

   @Override
   public boolean method_25421() {
      return false;
   }

   private void fn88(String var1) {
      try {
         JsonObject var2 = ConfigCodec.fn83(var1);
         this.field_22787.execute(() -> {
            this.field1 = var2;
            this.str2 = "Configuration validated; click Import again to apply";
         });
      } catch (Exception var3) {
         this.field_22787.execute(() -> {
            this.field1 = null;
            this.str2 = "Invalid code: " + var3.getMessage();
         });
      }
   }

   private static Exception fn16(Exception var0) {
      return var0;
   }
}
