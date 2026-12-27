package sakura.core;

import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.module.Module;
import sakura.net.SubCategory;

public final class KillAura extends CoreHelper13 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Range", 4.0, 3.0, 6.0, 0.1));
   private final NumberSetting field2 = this.fn1(new NumberSetting("CPS", 10.0, 1.0, 20.0, 1.0));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Max Targets", 2.0, 1.0, 5.0, 1.0));
   private final EventHelper3 field4 = this.fn1(new EventHelper3("Target Mode", "Switch", "Single", "Switch", "Multi"));
   private final EventHelper3 field5 = this.fn1(new EventHelper3("Sort", "Distance", "Distance", "Health"));
   private final EventHelper3 field6 = this.fn1(new EventHelper3("Rotation", "Client", "Client", "Silent", "None"));
   private final NumberSetting field7 = this.fn1(new NumberSetting("FOV", 180.0, 30.0, 360.0, 10.0, "°"));
   private final EventHelper2 field8 = this.fn1(new EventHelper2("Players", true));
   private final EventHelper2 field9 = this.fn1(new EventHelper2("Mobs", true));
   private final EventHelper2 field10 = this.fn1(new EventHelper2("Invisible", false));
   private final EventHelper2 field11 = this.fn1(new EventHelper2("Visible Only", true));
   private final EventHelper2 field12 = this.fn1(new EventHelper2("Weapon Only", true));
   private long longVal1;
   private class_1297 mcObj1;

   public KillAura() {
      super("Kill Aura", "Attacks nearby targets with configurable rotations and CPS", SubCategory.field19);
   }

   @Override
   public void fn75() {
      Module[] var1 = Category.fn120();
      if (CoreHelper76.fn293() != null && CoreHelper76.fn294() != null) {
         label108: {
            boolean var10000 = this.field12.fn705();
            if (var1 != null) {
               if (!var10000) {
                  break label108;
               }

               var10000 = CoreHelper76.fn2(CoreHelper76.fn293().method_6047());
            }

            if (!var10000) {
               return;
            }
         }

         long var2 = System.currentTimeMillis();
         long var4 = (long)(1000.0 / Math.max(1.0, (double)this.field2.fn718()));
         if (var2 - this.longVal1 >= var4) {
            List var6 = CoreHelper76.fn1(
               this.field1.fn718(),
               this.field7.fn718(),
               this.field8.fn705(),
               this.field9.fn705(),
               this.field10.fn705(),
               this.field11.fn705(),
               this.field5.fn724().equals("Health"),
               (int)this.field3.fn718()
            );
            Object var11 = var6;
            if (var1 != null) {
               if (var6.isEmpty()) {
                  this.mcObj1 = null;
                  if (var1 != null) {
                     return;
                  }
               }

               this.longVal1 = var2;
               var11 = this.field4.fn724();
            }

            String var7;
            class_1297 var8;
            label114: {
               label92: {
                  var7 = (String)var11;
                  var11 = var7;
                  if (var1 != null) {
                     if (var7.equals("Single")) {
                        var11 = this.mcObj1;
                        if (var1 == null) {
                           break label92;
                        }

                        if (this.mcObj1 != null) {
                           var11 = this.mcObj1;
                           if (var1 == null) {
                              break label92;
                           }

                           if (this.mcObj1.method_5805()) {
                              var11 = this.mcObj1;
                              if (var1 == null) {
                                 break label92;
                              }

                              if (!this.mcObj1.method_31481()) {
                                 var11 = this.mcObj1;
                                 if (var1 == null) {
                                    break label92;
                                 }

                                 if (CoreHelper76.fn1(
                                    this.mcObj1, this.field8.fn705(), this.field9.fn705(), this.field10.fn705(), this.field11.fn705(), this.field1.fn718()
                                 )) {
                                    var8 = this.mcObj1;
                                    if (var1 != null) {
                                       break label114;
                                    }
                                 }
                              }
                           }
                        }
                     }

                     var11 = var6.get(0);
                  }

                  var11 = (class_1297)var11;
               }

               var8 = (class_1297)var11;
               this.mcObj1 = var7.equals("Single") ? var8 : null;
            }

            label72: {
               label115: {
                  boolean var14 = var7.equals("Multi");
                  if (var1 != null) {
                     if (var14) {
                        break label72;
                     }

                     var11 = CoreHelper76.fn293();
                     if (var1 == null) {
                        break label115;
                     }

                     var14 = CoreHelper76.fn1((class_1657)var11, 0.9F);
                  }

                  if (!var14) {
                     return;
                  }

                  this.fn4(var8);
                  var11 = var8;
               }

               CoreHelper76.fn5((class_1297)var11);
               if (var1 != null) {
                  return;
               }
            }

            for (class_1297 var10 : (Iterable<class_1297>)var6) {
               var11 = CoreHelper76.fn293();
               if (var1 != null) {
                  if (!CoreHelper76.fn1((class_1657)var11, 0.9F) && var1 != null) {
                     break;
                  }

                  this.fn4(var10);
                  var11 = var10;
               }

               CoreHelper76.fn5((class_1297)var11);
               if (var1 == null) {
                  break;
               }
            }
         }
      }
   }

   private void fn4(class_1297 var1) {
      Module[] var10000 = Category.fn120();
      String var3 = this.field6.fn724();
      Module[] var2 = var10000;
      if (!var3.equals("None")) {
         float[] var4;
         label17: {
            var4 = CoreHelper76.fn1(CoreHelper76.fn293(), var1, true);
            if (var2 != null) {
               if (!var3.equals("Silent")) {
                  break label17;
               }

               CoreHelper76.fn4(var4[0], var4[1]);
            }

            if (var2 != null) {
               return;
            }
         }

         CoreHelper76.fn2(CoreHelper76.fn293(), var4[0], var4[1], 0.5F);
      }
   }

   @Override
   public void fn73() {
      this.longVal1 = 0L;
      this.mcObj1 = null;
   }
}
