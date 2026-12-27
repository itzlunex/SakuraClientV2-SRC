package sakura.module;
import net.minecraft.class_310;

import net.minecraft.class_1268;
import net.minecraft.class_1750;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_2680;
import net.minecraft.class_304;
import net.minecraft.class_3965;
import net.minecraft.class_4969;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import sakura.core.Category;
import sakura.core.ScoreboardHud;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;

public final class AutoAnchor extends CombatModule {
   public NumberSetting field1 = this.fn1("Placement range", 4.5, 1.0, 6.0, 0.1);
   public NumberSetting field2 = this.fn1("Place delay", 1.0, 0.0, 20.0, 1.0);
   public NumberSetting field3 = this.fn1("Charge delay", 1.0, 0.0, 20.0, 1.0);
   public NumberSetting field4 = this.fn1("Swap delay", 1.0, 0.0, 20.0, 1.0);
   public NumberSetting field5 = this.fn1("Detonate delay", 1.0, 0.0, 20.0, 1.0);
   public EventHelper3 field6 = this.fn1("Swap mode", new String[]{"Hold", "Restore each step"});
   public EventHelper2 field7 = this.fn1("Rotate", true);
   public EventHelper2 field8 = this.fn1("Check hotbar first", true);
   public class_2338 mcObj1;
   public int intVal1;
   public int intVal2;
   public int intVal3;

   public AutoAnchor() {
      super("AutoAnchor", "Hold use to place, charge and detonate anchors. Delays in ticks.", Category.field6, SubCategory.field6);
   }

   @Override
   public void fn27(String var1) {
      class_304 var2 = class_310.method_1551().field_1690.field_1904;
      var2.method_23481(false);

      while (var2.method_1436()) {
      }

      this.fn1(false, false);
      ScoreboardHud.fn1(this.fn271(), this.fn269(), var1);
   }

   private class_3965 fn278() {
      Module[] var10000 = Category.fn120();
      double var2 = Math.min((double)this.field1.fn718(), fn305().method_55754());
      Module[] var1 = var10000;
      class_239 var6 = Module.mcObj1.field_1765;
      if (var1 != null) {
         if (Module.mcObj1.field_1765 == null) {
            return null;
         }

         var6 = Module.mcObj1.field_1765;
      }

      if (var1 != null) {
         if (var6.method_17783() != class_240.field_1332) {
            return null;
         }

         var6 = fn305().method_5745(var2, 1.0F, false);
      }

      class_239 var5 = var6;
      class_239 var7 = var5;
      if (var1 != null) {
         if (!(var5 instanceof class_3965)) {
            return null;
         }

         var7 = var5;
      }

      class_3965 var4 = (class_3965)var7;
      return var4.method_17783() == class_240.field_1332 && fn305().method_33571().method_1022(var4.method_17784()) <= var2 + 1.0E-6 ? var4 : null;
   }

   public void fn74() {
      this.intVal1 = this.intVal2 = this.intVal3 = 0;
      this.mcObj1 = null;
      this.fn310();
   }

   @Override
   public void fn76() {
      this.fn74();
   }

   public boolean fn1(class_1792 var1) {
      Module[] var10000 = Category.fn120();
      int var3 = fn6(var1);
      Module[] var2 = var10000;
      int var4 = var3;
      if (var2 != null) {
         if (var3 < 0) {
            this.fn27("Missing " + var1.method_63680().getString());
            return false;
         }

         fn26(var3);
         var4 = 1;
      }

      return (var4 != 0);
   }

   @Override
   public void fn75() {
      byte var10 = 0;
      int var14 = 0;
      class_3965 var21 = null;
      label439: {
         AutoAnchor var12;
         label379: {
            label440: {
               label376: {
                  Module[] var1 = Category.fn120();
                  label375:
                  if (fn311()) {
                     label373: {
                        class_2338 var10000_p = this.mcObj1;
                        if (var1 != null) {
                           if (this.mcObj1 == null) {
                              break label373;
                           }

                           var12 = this;
                           if (var1 == null) {
                              break label376;
                           }

                           var10000_p = this.mcObj1;
                        }

                        if ((Object)var10000_p != fn305()) {
                           break label375;
                        }
                     }

                     int var8 = ((class_310.method_1551().field_1687.method_27983().equals(class_1937.field_25180)) ? 1 : 0);
                     if (var1 != null) {
                        if (var8 != 0) {
                           this.fn27("Anchors set spawn here");
                           if (var1 != null) {
                              return;
                           }
                        }

                        var8 = ((this.fn309()) ? 1 : 0);
                     }

                     if (var1 != null) {
                        if (var8 == 0) {
                           return;
                        }

                        var8 = this.intVal2--;
                     }

                     if (var1 != null) {
                        if (var8 > 0) {
                           return;
                        }

                        var8 = this.intVal1;
                     }

                     label441: {
                        label417: {
                           if (var1 != null) {
                              if (var8 == 0) {
                                 class_3965 var2 = this.fn278();
                                 class_3965 var9 = var2;
                                 if (var1 != null) {
                                    if (var2 == null) {
                                       this.fn74();
                                       return;
                                    }

                                    var9 = var2;
                                 }

                                 byte var3;
                                 class_2338 var22;
                                 label351: {
                                    label350: {
                                       label349: {
                                          var3 = (byte)((fn10(var9.method_17777()).method_27852(class_2246.field_23152)) ? 1 : 0);
                                          byte var10001 = var3;
                                          if (var1 != null) {
                                             if (var3 != 0) {
                                                break label349;
                                             }

                                             var21 = var2;
                                             if (var1 == null) {
                                                break label350;
                                             }

                                             var10001 = (byte)((fn10(var2.method_17777()).method_45474()) ? 1 : 0);
                                          }

                                          if (var10001 == 0) {
                                             var22 = var2.method_17777().method_10093(var2.method_17780());
                                             break label351;
                                          }
                                       }

                                       var21 = var2;
                                    }

                                    var22 = var21.method_17777();
                                 }

                                 this.mcObj1 = var22;
                                 if (var1 == null) {
                                    return;
                                 }

                                 if (fn305().method_33571().method_1022(var2.method_17784()) > this.field1.fn718()) {
                                    break label417;
                                 }

                                 var10 = var3;
                                 label336:
                                 if (var1 != null) {
                                    if (var3 == 0) {
                                       var10 = (byte)((fn10(this.mcObj1).method_45474()) ? 1 : 0);
                                       if (var1 == null) {
                                          break label336;
                                       }

                                       if (var10 == 0) {
                                          break label417;
                                       }
                                    }

                                    var10 = (byte)((this.field8.fn705()) ? 1 : 0);
                                 }

                                 label310:
                                 if (var1 != null) {
                                    label327:
                                    if (var10 != 0) {
                                       var10 = (byte)((byte)(fn6(class_1802.field_8288)));
                                       if (var1 != null) {
                                          if (var10 < 0) {
                                             break label439;
                                          }

                                          var10 = var3;
                                       }

                                       label323:
                                       if (var1 != null) {
                                          if (var10 == 0) {
                                             var10 = (byte)((byte)(fn6(class_1802.field_23141)));
                                             if (var1 == null) {
                                                break label323;
                                             }

                                             if (var10 < 0) {
                                                break label439;
                                             }
                                          }

                                          var10 = var3;
                                       }

                                       if (var1 != null) {
                                          if (var10 != 0) {
                                             var10 = ((Integer)fn10(this.mcObj1).method_11654(class_4969.field_23153)).byteValue();
                                             if (var1 == null) {
                                                break label310;
                                             }

                                             if (var10 != 0) {
                                                break label327;
                                             }
                                          }

                                          var10 = (byte)((byte)(fn6(class_1802.field_8801)));
                                       }

                                       if (var1 == null) {
                                          break label310;
                                       }

                                       if (var10 < 0) {
                                          break label439;
                                       }
                                    }

                                    var10 = var3;
                                 }

                                 label304: {
                                    label395: {
                                       if (var1 != null) {
                                          if (var10 != 0) {
                                             break label395;
                                          }

                                          var10 = (byte)((this.fn1(class_1802.field_23141)) ? 1 : 0);
                                       }

                                       if (var10 == 0) {
                                          return;
                                       }

                                       class_1750 var4 = new class_1750(fn305(), class_1268.field_5808, fn25(fn306()), var2);
                                       boolean var11 = var4.method_7716();
                                       if (var1 != null) {
                                          if (!var11) {
                                             this.fn74();
                                             return;
                                          }

                                          this.mcObj1 = var4.method_8037();
                                          if (var1 == null) {
                                             break label304;
                                          }

                                          var11 = fn1(var2, this.field7.fn705());
                                       }

                                       if (!var11) {
                                          this.fn74();
                                          return;
                                       }
                                    }

                                    this.intVal1 = 1;
                                    this.intVal2 = Math.max(0, this.field2.fn719() - 1);
                                    this.intVal3 = 0;
                                 }

                                 if (var1 != null) {
                                    break label441;
                                 }
                              }

                              var12 = this;
                              if (var1 == null) {
                                 break label379;
                              }

                              double var24;
                              var8 = (var24 = this.mcObj1.method_46558().method_1022(fn305().method_33571()) - (this.field1.fn718() + 0.87)) == 0.0
                                 ? 0
                                 : (var24 < 0.0 ? -1 : 1);
                           }

                           label281:
                           if (var8 <= 0) {
                              var12 = this;
                              if (var1 != null) {
                                 if (++this.intVal3 > 20) {
                                    break label281;
                                 }

                                 var12 = this;
                              }

                              class_2680 var5;
                              var5 = fn10(var12.mcObj1);
                              var14 = this.intVal1;
                              label273:
                              if (var1 != null) {
                                 if (this.intVal1 == 4) {
                                    var14 = ((var5.method_27852(class_2246.field_23152)) ? 1 : 0);
                                    if (var1 == null) {
                                       break label273;
                                    }

                                    if (var14 == 0) {
                                       this.intVal1 = 0;
                                       this.mcObj1 = null;
                                       this.intVal3 = 0;
                                       return;
                                    }
                                 }

                                 var14 = ((var5.method_27852(class_2246.field_23152)) ? 1 : 0);
                              }

                              label398: {
                                 if (var1 != null) {
                                    if (var14 != 0) {
                                       class_3965 var6 = this.fn278();
                                       if (var1 == null) {
                                          return;
                                       }

                                       label256:
                                       if (var6 != null) {
                                          int var16 = ((this.mcObj1.equals(var6.method_17777())) ? 1 : 0);
                                          if (var1 != null) {
                                             if (var16 == 0) {
                                                break label256;
                                             }

                                             var16 = this.intVal1;
                                          }

                                          byte var23 = 4;
                                          if (var1 != null) {
                                             if (var16 == 4) {
                                                return;
                                             }

                                             var16 = this.intVal1;
                                             var23 = 1;
                                          }

                                          label421: {
                                             if (var1 != null) {
                                                if (var16 == var23) {
                                                   label405: {
                                                      int var17 = (Integer)var5.method_11654(class_4969.field_23153);
                                                      if (var1 != null) {
                                                         if (var17 != 0) {
                                                            break label405;
                                                         }

                                                         var17 = ((this.fn1(class_1802.field_8801)) ? 1 : 0);
                                                      }

                                                      if (var1 != null) {
                                                         if (var17 == 0) {
                                                            return;
                                                         }

                                                         var17 = ((fn1(var6, this.field7.fn705())) ? 1 : 0);
                                                      }

                                                      if (var17 == 0) {
                                                         this.fn74();
                                                         return;
                                                      }
                                                   }

                                                   this.intVal1 = 2;
                                                   this.intVal2 = Math.max(0, this.field3.fn719() - 1);
                                                   if (var1 != null) {
                                                      break label441;
                                                   }
                                                }

                                                var16 = this.intVal1;
                                                if (var1 == null) {
                                                   break label421;
                                                }

                                                var23 = 2;
                                             }

                                             if (var16 == var23) {
                                                label407: {
                                                   int var18 = (Integer)var5.method_11654(class_4969.field_23153);
                                                   if (var1 != null) {
                                                      if (var18 == 0) {
                                                         return;
                                                      }

                                                      var12 = this;
                                                      if (var1 == null) {
                                                         break label407;
                                                      }

                                                      var18 = ((this.fn1(class_1802.field_8288)) ? 1 : 0);
                                                   }

                                                   if (var18 == 0) {
                                                      return;
                                                   }

                                                   this.intVal1 = 3;
                                                   var12 = this;
                                                }

                                                var12.intVal2 = Math.max(0, this.field4.fn719() - 1);
                                                if (var1 != null) {
                                                   break label441;
                                                }
                                             }

                                             var16 = ((this.fn1(class_1802.field_8288)) ? 1 : 0);
                                          }

                                          if (var1 != null) {
                                             if (var16 == 0) {
                                                return;
                                             }

                                             var16 = (Integer)var5.method_11654(class_4969.field_23153);
                                          }

                                          if (var1 != null) {
                                             if (var16 == 0) {
                                                break label440;
                                             }

                                             var16 = ((fn1(var6, this.field7.fn705())) ? 1 : 0);
                                          }

                                          if (var16 == 0) {
                                             break label440;
                                          }

                                          this.intVal1 = 4;
                                          this.intVal3 = 0;
                                          this.intVal2 = Math.max(0, this.field5.fn719() - 1);
                                          break label441;
                                       }

                                       this.fn74();
                                       return;
                                    }

                                    var12 = this;
                                    if (var1 == null) {
                                       break label398;
                                    }

                                    var14 = this.intVal1;
                                 }

                                 if (var14 == 1) {
                                    return;
                                 }

                                 var12 = this;
                              }

                              var12.fn74();
                              return;
                           }

                           var12 = this;
                           break label379;
                        }

                        this.fn74();
                        return;
                     }

                     int var20 = ((this.field6.fn98("Restore each step")) ? 1 : 0);
                     if (var1 != null) {
                        if (var20 == 0) {
                           return;
                        }

                        var20 = this.intVal1;
                     }

                     if (var1 != null) {
                        if (var20 == 3) {
                           return;
                        }

                        var20 = this.intVal1;
                     }

                     fn26(var20);
                     if (var1 != null) {
                        return;
                     }
                  }

                  var12 = this;
               }

               var12.fn74();
               return;
            }

            this.fn74();
            return;
         }

         var12.fn74();
         return;
      }

      this.fn27("Check anchors, glowstone and totem");
   }
}
