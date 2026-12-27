package sakura.core;

import net.minecraft.class_1268;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_746;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.module.CombatModule;
import sakura.module.Freecam;
import sakura.module.Module;
import sakura.net.SubCategory;
import sakura.ui.PearlChargeState;
import sakura.ui.UiEnum1;
import sakura.ui.UiEnum4;

public final class PearlWindCharge extends CoreHelper83 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Delay", 250.0, 50.0, 1000.0, 10.0, "ms"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Cooldown", 750.0, 250.0, 2000.0, 50.0, "ms"));
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Switch Back", true));
   private final PearlChargeState field4 = new PearlChargeState();
   private class_746 mcObj1;
   private class_1937 mcObj2;
   private int intVal1 = -1;
   private int intVal2 = -1;
   private long longVal1;
   private boolean flag1;
   private String str1 = "";

   public PearlWindCharge() {
      super("Pearl Wind Charge", "One key press: throw one pearl, then one wind charge, then turn off", SubCategory.field19);
   }

   @Override
   public void fn73() {
      this.flag1 = false;
      Module[] var10000 = Category.fn120();
      long var2 = System.nanoTime();
      Module[] var1 = var10000;
      label79:
      if (!Freecam.fn255()) {
         class_310 var4 = class_310.method_1551();
         if (var1 != null) {
            if (class_310.method_1551().field_1724 == null) {
               break label79;
            }

            var4 = class_310.method_1551();
         }

         if (var1 != null) {
            if (var4.field_1687 == null) {
               break label79;
            }

            var4 = class_310.method_1551();
         }

         if (var1 != null) {
            if (var4.field_1761 == null) {
               break label79;
            }

            var4 = class_310.method_1551();
         }

         if (var1 != null) {
            if (var4.field_1755 != null) {
               break label79;
            }

            var4 = class_310.method_1551();
         }

         int var5 = ((var4.method_1569()) ? 1 : 0);
         if (var1 != null) {
            if (var5 == 0) {
               break label79;
            }

            long var6;
            var5 = (var6 = this.longVal1 - 0L) == 0L ? 0 : (var6 < 0L ? -1 : 1);
         }

         label51:
         if (var1 != null) {
            if (var5 != 0) {
               long var7;
               var5 = (var7 = var2 - this.longVal1 - (long)(this.field2.fn718() * 1000000.0)) == 0L ? 0 : (var7 < 0L ? -1 : 1);
               if (var1 == null) {
                  break label51;
               }

               if (var5 < 0) {
                  this.fn19("Cooldown");
                  if (var1 != null) {
                     return;
                  }
               }
            }

            var5 = CoreHelper76.fn3(class_1802.field_8634);
         }

         label44: {
            if (var1 != null) {
               if (var5 < 0) {
                  break label44;
               }

               var5 = CoreHelper76.fn3(class_1802.field_49098);
            }

            if (var5 >= 0) {
               this.mcObj1 = class_310.method_1551().field_1724;
               this.mcObj2 = class_310.method_1551().field_1687;
               this.intVal1 = this.mcObj1.method_31548().method_67532();
               this.intVal2 = -1;
               this.longVal1 = var2;
               this.field4.fn1(var2, (long)(this.field1.fn718() * 1000000.0));
               this.str1 = "Preparing pearl";
               if (var1 != null) {
                  return;
               }
            }
         }

         this.fn19("Put pearls and wind charges in the hotbar");
         if (var1 != null) {
            return;
         }
      }

      this.fn19("Use the keybind while playing");
   }

   private void fn19(String var1) {
      this.str1 = var1;
      this.flag1 = true;
   }

   private void fn74() {
      PearlWindCharge var2;
      Module[] var10000 = Category.fn120();
      this.field4.fn579();
      Module[] var1 = var10000;
      var2 = this;
      label37:
      if (var1 != null) {
         if (this.field3.fn705()) {
            var2 = this;
            if (var1 == null) {
               break label37;
            }

            if (this.mcObj1 != null) {
               var2 = this;
               if (var1 == null) {
                  break label37;
               }

               if (this.mcObj1 == class_310.method_1551().field_1724) {
                  var2 = this;
                  if (var1 == null) {
                     break label37;
                  }

                  if (this.intVal1 >= 0) {
                     var2 = this;
                     if (var1 == null) {
                        break label37;
                     }

                     if (this.intVal2 >= 0) {
                        var2 = this;
                        if (var1 == null) {
                           break label37;
                        }

                        if (this.mcObj1.method_31548().method_67532() == this.intVal2) {
                           CombatModule.fn26(this.intVal1);
                        }
                     }
                  }
               }
            }
         }

         this.mcObj1 = null;
         this.mcObj2 = null;
         this.intVal1 = this.intVal2 = -1;
         var2 = this;
      }

      var2.flag1 = false;
   }

   private void fn20(String var1) {
      this.str1 = var1;
      this.fn74();
      this.fn1(false, false);
   }

   private boolean fn1(class_1792 var1) {
      Module[] var10000 = Category.fn120();
      int var3 = CoreHelper76.fn3(var1);
      Module[] var2 = var10000;
      int var4 = var3;
      if (var2 != null) {
         if (var3 < 0) {
            return false;
         }

         this.intVal2 = var3;
         CombatModule.fn26(var3);
         var4 = 1;
      }

      return (var4 != 0);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void fn121() {
      PearlWindCharge var12 = null;
      PearlWindCharge var16 = null;
      PearlWindCharge var9 = null;
      Module[] var1 = Category.fn120();
      int var10000 = ((this.fn273()) ? 1 : 0);
      if (var1 != null) {
         if (var10000 == 0) {
            return;
         }

         var10000 = ((this.flag1) ? 1 : 0);
      }

      if (var1 != null) {
         if (var10000 != 0) {
            this.fn20(this.str1);
            if (var1 != null) {
               return;
            }
         }

         var10000 = ((Freecam.fn255()) ? 1 : 0);
      }

      label190: {
         if (var10000 == 0) {
            var9 = this;
            if (var1 == null) {
               break label190;
            }

            if (this.mcObj1 != null) {
               var9 = this;
               if (var1 == null) {
                  break label190;
               }

               if (this.mcObj1 == class_310.method_1551().field_1724) {
                  var9 = this;
                  if (var1 == null) {
                     break label190;
                  }

                  label183:
                  if (this.mcObj2 == class_310.method_1551().field_1687) {
                     class_310 var10 = class_310.method_1551();
                     if (var1 != null) {
                        if (class_310.method_1551().field_1755 != null) {
                           break label183;
                        }

                        var10 = class_310.method_1551();
                     }

                     var10000 = ((var10.method_1569()) ? 1 : 0);
                     if (var1 != null) {
                        if (var10000 == 0) {
                           break label183;
                        }

                        var9 = this;
                        if (var1 == null) {
                           break label190;
                        }

                        var10000 = ((this.mcObj1.method_6115()) ? 1 : 0);
                     }

                     if (var10000 == 0) {
                        var12 = this;
                        label169:
                        if (var1 != null) {
                           if (this.intVal2 >= 0) {
                              var12 = this;
                              if (var1 == null) {
                                 break label169;
                              }

                              if (this.mcObj1.method_31548().method_67532() != this.intVal2) {
                                 this.fn20("Stopped: hotbar changed");
                                 if (var1 != null) {
                                    return;
                                 }
                              }
                           }

                           var12 = this;
                        }

                        label209: {
                           label160: {
                              class_1792 var3;
                              label210: {
                                 label158: {
                                    UiEnum4 var2 = var12.field4.fn577();
                                    var3 = var2 == UiEnum4.field6 ? class_1802.field_49098 : class_1802.field_8634;
                                    UiEnum4 var13 = var2;
                                    UiEnum4 var10001 = UiEnum4.field3;
                                    if (var1 != null) {
                                       if (var2 == UiEnum4.field3) {
                                          break label158;
                                       }

                                       var13 = var2;
                                       var10001 = UiEnum4.field6;
                                    }

                                    if (var13 != var10001) {
                                       break label210;
                                    }
                                 }

                                 var10000 = ((this.mcObj1.method_6047().method_31574(var3)) ? 1 : 0);
                                 if (var1 == null) {
                                    break label160;
                                 }

                                 if (var10000 == 0) {
                                    this.fn20("Required item is no longer held");
                                    if (var1 != null) {
                                       break label209;
                                    }
                                 }
                              }

                              var10000 = ((this.mcObj1.method_6047().method_31574(var3)) ? 1 : 0);
                           }

                           label147: {
                              label211: {
                                 if (var1 != null) {
                                    if (var10000 == 0) {
                                       break label211;
                                    }

                                    var10000 = ((this.mcObj1.method_7357().method_7904(this.mcObj1.method_6047())) ? 1 : 0);
                                 }

                                 if (var1 == null) {
                                    break label147;
                                 }

                                 if (var10000 == 0) {
                                    var10000 = ((true) ? 1 : 0);
                                    break label147;
                                 }
                              }

                              var10000 = ((false) ? 1 : 0);
                           }

                           label136: {
                              label212: {
                                 label213: {
                                    label214: {
                                       long var5;
                                       label132: {
                                          label215: {
                                             boolean var4 = (var10000 != 0);
                                             var5 = System.nanoTime();
                                             var10000 = switch (this.field4.fn1(var5, this.mcObj1.field_6012, var4)) { case field2 -> 1; case field3 -> 2; case field4 -> 3; case field5 -> 4; case field6 -> 5; case field7 -> 6; default -> 0; };
                                             if (var1 != null) {
                                                switch (var10000) {
                                                   case 1:
                                                      var16 = this;
                                                      if (var1 == null) {
                                                         break label215;
                                                      }

                                                      var10000 = ((this.fn1(class_1802.field_8634)) ? 1 : 0);
                                                      break;
                                                   case 2:
                                                      break label132;
                                                   case 3:
                                                      break label214;
                                                   case 4:
                                                      break label213;
                                                   case 5:
                                                      break label212;
                                                   case 6:
                                                      break label136;
                                                   default:
                                                      break label209;
                                                }
                                             }

                                             if (var10000 == 0) {
                                                this.fn20("No pearls");
                                                return;
                                             }

                                             var16 = this;
                                          }

                                          var16.str1 = "Pearl selected";
                                          if (var1 != null) {
                                             break label209;
                                          }
                                       }

                                       boolean var7 = CoreHelper76.fn1(class_1268.field_5808);
                                       this.field4.fn1(var7, var5);
                                       if (var1 != null) {
                                          if (!var7) {
                                             this.fn20("Pearl use was not accepted");
                                             return;
                                          }

                                          this.mcObj1.method_6104(class_1268.field_5808);
                                          this.str1 = "Pearl thrown";
                                       }

                                       if (var1 != null) {
                                          break label209;
                                       }
                                    }

                                    PearlWindCharge var17 = this;
                                    if (var1 != null) {
                                       if (!this.fn1(class_1802.field_49098)) {
                                          this.fn20("No wind charges");
                                          return;
                                       }

                                       var17 = this;
                                    }

                                    var17.str1 = "Wind charge selected";
                                    if (var1 != null) {
                                       break label209;
                                    }
                                 }

                                 boolean var8 = CoreHelper76.fn1(class_1268.field_5808);
                                 this.field4.fn1(var8, this.mcObj1.field_6012);
                                 if (var1 != null) {
                                    if (!var8) {
                                       this.fn20("Wind charge use was not accepted");
                                       return;
                                    }

                                    this.mcObj1.method_6104(class_1268.field_5808);
                                    this.str1 = "Wind charge thrown";
                                 }

                                 if (var1 != null) {
                                    break label209;
                                 }
                              }

                              this.fn20("Done");
                              if (var1 != null) {
                                 break label209;
                              }
                           }

                           this.fn20("Item cooldown timed out");
                        }

                        if (var1 != null) {
                           return;
                        }
                     }
                  }
               }
            }
         }

         var9 = this;
      }

      var9.fn20("Stopped");
   }

   @Override
   public void fn75() {
   }

   @Override
   public void fn76() {
      this.fn74();
   }

   @Override
   public String fn84() {
      return this.str1;
   }
}
