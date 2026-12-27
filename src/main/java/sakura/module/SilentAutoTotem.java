package sakura.module;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1041;
import net.minecraft.class_11908;
import net.minecraft.class_1703;
import net.minecraft.class_1735;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_490;
import net.minecraft.class_746;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;
import org.lwjgl.glfw.GLFW;
import sakura.core.Category;
import sakura.core.CoreHelper84;
import sakura.event.NumberSetting;
import sakura.mixin.IC304Accessor;
import sakura.mixin.IC465Accessor;
import sakura.net.SubCategory;
import sakura.ui.UiEnum3;
import sakura.ui.UiHelper3;

public final class SilentAutoTotem extends CoreHelper84 {
   private final NumberSetting field1 = this.fn1(new NumberSetting("Step Delay", 250.0, 150.0, 600.0, 25.0, "ms"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Cursor Time", 350.0, 200.0, 800.0, 25.0, "ms"));
   private final UiHelper3 field3 = new UiHelper3();
   private final double[] arr1 = new double[1];
   private final double[] arr2 = new double[1];
   private class_746 mcObj1;
   private class_1937 mcObj2;
   private class_490 mcObj3;
   private class_1735 mcObj4;
   private double doubleVal1;
   private double doubleVal2;
   private double doubleVal3;
   private double doubleVal4;
   private boolean flag1;
   private boolean flag2;
   private long longVal1;
   private String str1 = "";
   private static final long longVal2;

   public SilentAutoTotem() {
      super("Silent Auto Totem", "Uses paced inventory steps, a smooth cursor and the configured offhand key", SubCategory.field19);
   }

   private long fn21(float var1) {
      return (long)(var1 * 1000000.0 * ThreadLocalRandom.current().nextDouble(0.8, 1.2));
   }

   private boolean fn106() {
      Module[] _op10000 = Category.fn120();
      class_306 var2 = ((IC304Accessor)class_310.method_1551().field_1690.field_1831).IlllIIIIllllIIllll();
      Module[] var1 = _op10000;
      class_306 var3 = var2;
      if (var1 != null) {
         if (var2.method_1444() < 0) {
            return false;
         }

         var3 = var2;
      }

      return var3.method_1442() != class_307.field_1672;
   }

   private boolean fn107() {
      Module[] var1 = Category.fn120();
      class_1735 var10000 = this.mcObj4;
      if (var1 != null) {
         if (this.mcObj4 == null) {
            return false;
         }

         var10000 = this.mcObj4;
      }

      if (var1 != null) {
         if (var10000.field_7871 != this.mcObj1.method_31548()) {
            return false;
         }

         var10000 = this.mcObj4;
      }

      int var2 = var10000.method_34266();
      if (var1 != null) {
         if (var2 < 0) {
            return false;
         }

         var2 = this.mcObj4.method_34266();
      }

      if (var1 != null) {
         if (var2 >= 36) {
            return false;
         }

         var2 = ((this.mcObj4.method_7677().method_31574(class_1802.field_8288)) ? 1 : 0);
      }

      if (var1 == null) {
         return (var2 != 0);
      } else {
         return (var2 != 0);
      }
   }

   private void fn108() {
      GLFW.glfwGetCursorPos(class_310.method_1551().method_22683().method_4490(), this.arr1, this.arr2);
   }

   private boolean fn109() {
      Module[] var1 = Category.fn120();
      int var10000 = ((this.flag1) ? 1 : 0);
      if (var1 != null) {
         if (!this.flag1) {
            return false;
         }

         this.fn108();
         double var2;
         var10000 = (var2 = Math.hypot(this.arr1[0] - this.doubleVal3, this.arr2[0] - this.doubleVal4) - 12.0) == 0.0 ? 0 : (var2 < 0.0 ? -1 : 1);
      }

      if (var1 != null) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      return (var10000 != 0);
   }

   private boolean fn110() {
      Module[] var1 = Category.fn120();
      SilentAutoTotem var10000 = this;
      if (var1 != null) {
         if (!this.fn273()) {
            return false;
         }

         var10000 = this;
      }

      if (var1 != null) {
         if (var10000.mcObj1 != class_310.method_1551().field_1724) {
            return false;
         }

         var10000 = this;
      }

      if (var1 != null) {
         if (var10000.mcObj2 != class_310.method_1551().field_1687) {
            return false;
         }

         var10000 = this;
      }

      if (var10000.mcObj1 != null) {
         class_310 var2 = class_310.method_1551();
         if (var1 != null) {
            if (class_310.method_1551().field_1761 == null) {
               return false;
            }

            var2 = class_310.method_1551();
         }

         if (var2.method_1569()) {
            label77: {
               class_1703 var3 = this.mcObj1.field_7512;
               if (var1 != null) {
                  if (this.mcObj1.field_7512 != this.mcObj1.field_7498) {
                     return false;
                  }

                  var10000 = this;
                  if (var1 == null) {
                     break label77;
                  }

                  var3 = this.mcObj1.field_7512;
               }

               if (!var3.method_34255().method_7960()) {
                  return false;
               }
            }

            if (var1 != null) {
               if (this.mcObj3 == null) {
                  return class_310.method_1551().field_1755 == null;
               }

               if (class_310.method_1551().field_1755 == this.mcObj3) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private void fn1(boolean var1, String var2) {
      class_490 var10000 = null;
      class_490 var4 = this.mcObj3;
      this.field3.fn550();
      this.mcObj1 = null;
      this.mcObj2 = null;
      Module[] _op10000 = Category.fn120();
      this.mcObj4 = null;
      this.mcObj3 = null;
      Module[] var3 = _op10000;
      this.flag1 = false;
      this.flag2 = false;
      this.str1 = var2;
      this.longVal1 = System.nanoTime() + longVal2;
      if (var1) {
         class_310 var6 = Module.mcObj1;
         if (var3 != null) {
            if (var4 == null) {
               return;
            }

            class_437 var10000_s = class_310.method_1551().field_1755;
            if (var10000_s != var4) {
               return;
            }
         }

         class_746 var7 = var6.field_1724;
         if (var3 != null) {
            if (var6.field_1724 == null) {
               return;
            }

            var7 = class_310.method_1551().field_1724;
         }

         if (var7.field_7512.method_34255().method_7960()) {
            var4.method_25419();
         }
      }
   }

   public void fn111() {
      Module[] var1 = Category.fn120();
      SilentAutoTotem var10000 = this;
      if (var1 != null) {
         if (!this.field3.fn549()) {
            return;
         }

         var10000 = this;
      }

      class_437 var2 = this.mcObj3;
      if (var1 != null) {
         if (this.mcObj3 == null) {
            return;
         }

         var2 = class_310.method_1551().field_1755;
      }

      if (var2 == this.mcObj3) {
         if (var1 != null) {
            if (this.flag2) {
               return;
            }
         }

         this.fn1(false, "Stopped: manual input");
      }
   }

   public void fn112() {
      int var27 = 0;
      class_746 var30 = null;
      int var20 = 0;
      int var25 = 0;
      SilentAutoTotem var23;
      label509: {
         Module[] _op10000 = Category.fn120();
         long var2 = System.nanoTime();
         Module[] var1 = _op10000;
         boolean var16 = this.field3.fn549();
         if (var1 != null) {
            if (var16) {
               label479: {
                  boolean var17 = this.fn110();
                  if (var1 != null) {
                     if (!var17) {
                        this.fn1(false, "Stopped");
                        if (var1 != null) {
                           return;
                        }
                     }

                     var23 = this;
                     if (var1 == null) {
                        break label479;
                     }

                     var17 = this.fn109();
                  }

                  if (var17) {
                     this.fn1(false, "Stopped: mouse moved");
                     if (var1 != null) {
                        return;
                     }
                  }

                  var23 = this;
               }

               label463: {
                  label462: {
                     UiEnum3 var4 = var23.field3.fn548();
                     UiEnum3 var19 = var4;
                     UiEnum3 var10001 = UiEnum3.field6;
                     if (var1 != null) {
                        if (var4 == UiEnum3.field6) {
                           break label462;
                        }

                        var19 = var4;
                        var10001 = UiEnum3.field7;
                     }

                     if (var19 != var10001) {
                        var20 = 0;
                        break label463;
                     }
                  }

                  var20 = 1;
               }

               label454: {
                  label453: {
                     label481: {
                        byte var5 = (byte)((byte)(var20));
                        int var21 = var5;
                        if (var1 != null) {
                           if (var5 == 0) {
                              var23 = this;
                              if (var1 == null) {
                                 break label453;
                              }

                              if (!this.fn107()) {
                                 break label481;
                              }

                              var23 = this;
                              if (var1 == null) {
                                 break label453;
                              }

                              if (this.mcObj1.method_6079().method_31574(class_1802.field_8288)) {
                                 break label481;
                              }
                           }

                           var21 = switch (this.field3.fn2(var2, this.mcObj1.method_6079().method_31574(class_1802.field_8288))) { case field2 -> 1; case field3 -> 2; case field4 -> 3; case field5 -> 4; case field6 -> 5; case field7 -> 6; default -> 0; };
                        }

                        label441: {
                           switch (var21) {
                              case 1:
                                 this.mcObj3 = new class_490(this.mcObj1);
                                 class_310.method_1551().method_1507(this.mcObj3);
                                 if (var1 != null) {
                                    if (class_310.method_1551().field_1755 != this.mcObj3) {
                                       this.fn1(false, "Stopped");
                                       return;
                                    }

                                    this.str1 = "Inventory open";
                                 }

                                 if (var1 != null) {
                                    break label441;
                                 }
                              case 2:
                                 this.fn108();
                                 this.doubleVal1 = this.doubleVal3 = this.arr1[0];
                                 this.doubleVal2 = this.doubleVal4 = this.arr2[0];
                                 this.flag1 = true;
                                 this.str1 = "Moving to totem";
                                 if (var1 != null) {
                                    break label441;
                                 }
                              case 3:
                                 this.fn1(1.0);
                                 ((IC465Accessor)this.mcObj3).IlIIIIIIIIlllllIIl(this.mcObj4);
                                 this.str1 = "Totem selected";
                                 if (var1 != null) {
                                    break label441;
                                 }
                              case 4:
                                 var23 = this;
                                 if (var1 == null) {
                                    break label509;
                                 }

                                 if (!this.fn106()) {
                                    var23 = this;
                                    break label509;
                                 }

                                 class_306 var6;
                                 label435: {
                                    var6 = ((IC304Accessor)class_310.method_1551().field_1690.field_1831).IlllIIIIllllIIllll();
                                    class_306 var24 = var6;
                                    if (var1 != null) {
                                       if (var6.method_1442() != class_307.field_1668) {
                                          var25 = -1;
                                          break label435;
                                       }

                                       var24 = var6;
                                    }

                                    var25 = var24.method_1444();
                                 }

                                 int var7;
                                 label429: {
                                    var7 = var25;
                                    class_306 var26 = var6;
                                    if (var1 != null) {
                                       if (var6.method_1442() != class_307.field_1671) {
                                          var27 = GLFW.glfwGetKeyScancode(var7);
                                          break label429;
                                       }

                                       var26 = var6;
                                    }

                                    var27 = var26.method_1444();
                                 }

                                 int var8 = var27;
                                 ((IC465Accessor)this.mcObj3).IlIIIIIIIIlllllIIl(this.mcObj4);
                                 this.flag2 = true;

                                 try {
                                    this.mcObj3.method_25404(new class_11908(var7, var8, 0));
                                 } finally {
                                    this.flag2 = false;
                                 }

                                 this.str1 = "Equipping";
                                 if (var1 != null) {
                                    break label441;
                                 }
                              case 5:
                                 this.fn1(true, "Equipped");
                                 if (var1 != null) {
                                    break label441;
                                 }
                              case 6:
                                 break;
                              default:
                                 break label441;
                           }

                           this.fn1(true, "Inventory update timed out");
                        }

                        if (var1 != null) {
                           break label454;
                        }
                     }

                     var23 = this;
                  }

                  var23.fn1(true, "Inventory changed");
               }

               if (var1 != null) {
                  return;
               }
            }

            var16 = this.fn273();
         }

         if (var16) {
            class_310 var28 = class_310.method_1551();
            if (var1 != null) {
               if (class_310.method_1551().field_1724 == null) {
                  return;
               }

               var28 = class_310.method_1551();
            }

            if (var1 != null) {
               if (var28.field_1687 == null) {
                  return;
               }

               var28 = class_310.method_1551();
            }

            if (var1 != null) {
               if (var28.field_1761 == null) {
                  return;
               }

               var28 = class_310.method_1551();
            }

            if (var1 != null) {
               if (var28.field_1755 != null) {
                  return;
               }

               var28 = class_310.method_1551();
            }

            int var29 = ((var28.method_1569()) ? 1 : 0);
            if (var1 != null) {
               if (var29 == 0) {
                  return;
               }

               long var37;
               var29 = (var37 = var2 - this.longVal1) == 0L ? 0 : (var37 < 0L ? -1 : 1);
            }

            label485: {
               if (var1 != null) {
                  if (var29 < 0) {
                     return;
                  }

                  var30 = class_310.method_1551().field_1724;
                  if (var1 == null) {
                     break label485;
                  }

                  var29 = ((class_310.method_1551().field_1724.method_6079().method_31574(class_1802.field_8288)) ? 1 : 0);
               }

               if (var29 != 0) {
                  return;
               }

               var30 = class_310.method_1551().field_1724;
            }

            class_746 var12 = var30;
            class_1703 var31 = var12.field_7512;
            if (var1 != null) {
               if (var12.field_7512 != var12.field_7498) {
                  return;
               }

               var31 = var12.field_7512;
            }

            label354: {
               label487: {
                  boolean var32 = var31.method_34255().method_7960();
                  if (var1 != null) {
                     if (!var32) {
                        return;
                     }

                     var23 = this;
                     if (var1 == null) {
                        break label487;
                     }

                     var32 = this.fn106();
                  }

                  if (var32) {
                     break label354;
                  }

                  var23 = this;
               }

               var23.str1 = "Bind offhand to a keyboard key";
               if (var1 != null) {
                  return;
               }
            }

            class_1735 var13 = null;

            for (class_1735 var15 : var12.field_7498.field_7761) {
               if (var1 == null) {
                  return;
               }

               class_1735 var34 = var15;
               if (var1 != null) {
                  if (var15.field_7871 != var12.method_31548()) {
                     continue;
                  }

                  var34 = var15;
               }

               int var35 = var34.method_34266();
               if (var1 != null) {
                  if (var35 < 0) {
                     continue;
                  }

                  var35 = var15.method_34266();
               }

               class_1735 var36 = null;
               label490: {
                  if (var1 != null) {
                     if (var35 >= 36) {
                        continue;
                     }

                     var36 = var15;
                     if (var1 == null) {
                        break label490;
                     }

                     var35 = ((var15.method_7677().method_31574(class_1802.field_8288)) ? 1 : 0);
                  }

                  if (var35 == 0) {
                     continue;
                  }

                  var36 = var15;
               }

               var13 = var36;
               break;
            }

            if (var13 == null) {
               this.str1 = "No totems";
               if (var1 != null) {
                  return;
               }
            }

            this.mcObj1 = var12;
            this.mcObj2 = class_310.method_1551().field_1687;
            this.mcObj4 = var13;
            this.field3
               .fn1(
                  var2,
                  this.fn21(this.field1.fn718()),
                  this.fn21(this.field1.fn718()),
                  this.fn21(this.field2.fn718()),
                  this.fn21(this.field1.fn718()),
                  this.fn21(this.field1.fn718())
               );
            this.str1 = "Preparing inventory";
         }

         return;
      }

      var23.fn1(true, "Bind offhand to a keyboard key");
   }

   private void fn1(double var1) {
      Module[] var3 = Category.fn120();
      class_490 var10000 = this.mcObj3;
      if (var3 != null) {
         if (this.mcObj3 == null) {
            return;
         }

         var10000 = this.mcObj3;
      }

      IC465Accessor var4 = (IC465Accessor)var10000;
      class_1041 var5 = class_310.method_1551().method_22683();
      double var6 = (var4.IlllllIIlllIIllIll() + this.mcObj4.field_7873 + 8.0) * var5.method_4480() / var5.method_4486();
      double var8 = (var4.IlIIIllllllllIIIII() + this.mcObj4.field_7872 + 8.0) * var5.method_4507() / var5.method_4502();
      double var10 = var1 * var1 * (3.0 - 2.0 * var1);
      this.doubleVal3 = this.doubleVal1 + (var6 - this.doubleVal1) * var10;
      this.doubleVal4 = this.doubleVal2 + (var8 - this.doubleVal2) * var10;
      GLFW.glfwSetCursorPos(var5.method_4490(), this.doubleVal3, this.doubleVal4);
   }

   public void fn113() {
      SilentAutoTotem var2;
      label46: {
         Module[] var1 = Category.fn120();
         boolean var10000 = this.field3.fn549();
         if (var1 != null) {
            if (!var10000) {
               return;
            }

            var2 = this;
            if (var1 == null) {
               break label46;
            }

            var10000 = this.fn110();
         }

         if (var10000) {
            var2 = this;
            if (var1 == null) {
               break label46;
            }

            if (!this.fn109()) {
               var2 = this;
               if (var1 != null) {
                  if (this.field3.fn548() != UiEnum3.field4) {
                     return;
                  }

                  var2 = this;
               }

               if (var1 != null) {
                  if (!var2.flag1) {
                     return;
                  }

                  var2 = this;
               }

               var2.fn1(this.field3.fn5(System.nanoTime()));
               if (var1 != null) {
                  return;
               }
            }
         }

         var2 = this;
      }

      var2.fn1(false, "Stopped");
   }

   @Override
   public String fn84() {
      return this.str1;
   }

   @Override
   public void fn73() {
      this.longVal1 = 0L;
      this.str1 = "";
   }

   @Override
   public void fn76() {
      this.fn1(true, "");
   }

   static {
      long var0 = 6797878938077179466L;
      long var10002 = 6797878937933964362L ^ var0;
      byte var10001 = -1;
      longVal2 = var10002;
   }
}
