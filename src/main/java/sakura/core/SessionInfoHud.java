package sakura.core;

import java.util.Locale;
import net.minecraft.class_310;
import net.minecraft.class_332;
import sakura.config.ConfigHelper1;
import sakura.event.EventHelper2;
import sakura.module.Module;
import sakura.module.Streamer;
import sakura.net.SubCategory;
import sakura.screen.GuiBlurController;
import sakura.util.UtilHelper2;

public class SessionInfoHud extends CoreHelper70 {
   private final EventHelper2 field1 = this.fn1(new EventHelper2("Show Card", true));

   public SessionInfoHud() {
      super("Session Info", "Play time, kills, deaths and kill/death ratio", SubCategory.field18, 1.0F, 0.42F);
   }

   @Override
   public void fn1(class_332 var1, float var2, boolean var3) {
      String var23 = null;
      net.minecraft.class_642 var22 = null;
      Module[] var4;
      float var5;
      float var6;
      String var9;
      int var10;
      int var11;
      Locale var19;
      float var24;
      Object[] var10002;
      label76: {
         Module[] var10000 = Category.fn120();
         var5 = 150.0F;
         var4 = var10000;
         var6 = this.field1.fn705() ? 62.0F : 32.0F;
         fn1(var1, 0.0F, 0.0F, var5, var6);
         long var7 = UtilHelper2.fn25() / 1000L;
         var9 = var7 >= 3600L
            ? String.format(Locale.ROOT, "%d:%02d:%02d", var7 / 3600L, var7 / 60L % 60L, var7 % 60L)
            : String.format(Locale.ROOT, "%02d:%02d", var7 / 60L, var7 % 60L);
         var10 = UtilHelper2.fn23();
         var11 = UtilHelper2.fn24();
         var19 = Locale.ROOT;
         var10002 = new Object[1];
         int var10005 = var11;
         if (var4 != null) {
            if (var11 == 0) {
               var24 = var10;
               break label76;
            }

            var10005 = var10;
         }

         var24 = (float)var10005 / var11;
      }

      var10002[0] = var24;
      String var12 = String.format(var19, "%.2f", var10002);
      String[] var13 = new String[]{"Session Time", "Deaths", "Kills", "K/D"};
      String[] var14 = new String[]{var9, String.valueOf(var11), String.valueOf(var10), var12};
      float[] var15 = new float[]{7.0F, 58.0F, 88.0F, 116.0F};
      int var16 = 0;

      while (true) {
         if (var16 < 4) {
            ConfigHelper1.fn1(var1, var13[var16], var15[var16], 5.0F, 5.2F, -9803150, false);
            ConfigHelper1.fn1(var1, var14[var16], var15[var16], 12.0F, 10.0F, -1, true);
            var16++;
            if (var4 == null) {
               break;
            }

            if (var4 != null) {
               continue;
            }
         }

         SessionInfoHud var20 = this;
         if (var4 != null) {
            if (this.field1.fn705()) {
               float var18 = 30.0F;
               ConfigHelper1.fn1(var1, 5.0F, var18, var5 - 10.0F, 27.0F, 5.0F, 419430399);
               class_310 var21 = mcObj1;
               if (var4 != null) {
                  if (mcObj1.field_1724 != null) {
                     ConfigHelper1.fn1(var1, mcObj1.field_1724.method_52814(), 9.0F, var18 + 4.0F, 19.0F);
                  }

                  ConfigHelper1.fn1(var1, Streamer.fn28(mcObj1.method_1548().method_1676()), 33.0F, var18 + 5.0F, 7.2F, -1, true);
                  var21 = mcObj1;
               }

               label56: {
                  label55: {
                     label83: {
                        if (var4 != null) {
                           if (var21.method_1542()) {
                              break label83;
                           }

                           var21 = mcObj1;
                        }

                        var22 = var21.method_1558();
                        if (var4 == null) {
                           break label55;
                        }

                        if (var22 != null) {
                           var22 = mcObj1.method_1558();
                           break label55;
                        }
                     }

                     var23 = "Singleplayer";
                     break label56;
                  }

                  var23 = var22.field_3761;
               }

               String var17 = var23;
               ConfigHelper1.fn1(var1, ConfigHelper1.fn1(var17, var5 - 48.0F, 5.8F, false), 33.0F, var18 + 15.0F, 5.8F, GuiBlurController.fn44(0.0F), false);
            }

            this.floatVal6 = var5;
            var20 = this;
         }

         var20.floatVal7 = var6;
         break;
      }
   }
}
