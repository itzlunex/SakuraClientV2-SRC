package sakura.module;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1536;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_746;
import sakura.config.ConfigHelper1;
import sakura.core.Category;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.math.SakuraBootstrap;
import sakura.mixin.IC1536Accessor;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3_2;
import sakura.util.VulkanModCompat;

public class FishingFX extends ModuleHelper9 {
   public static FishingFX field1;
   private final EventHelper2 field2 = this.fn1(new EventHelper2("Bite Text", true));
   private final EventHelper2 field3 = this.fn1(new EventHelper2("Splash Ring", true));
   private final EventHelper2 field4 = this.fn1(new EventHelper2("Hook Glow", true));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Hook Marker", true));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Text Scale", 1.0, 0.5, 2.5, 0.05, "x"));
   private boolean flag1;
   private boolean flag2;
   private float floatVal1 = -100.0F;
   private float floatVal2 = -100.0F;
   private int intVal1;
   private int intVal2;

   public FishingFX() {
      super("Fishing FX", "Bite effects and a fish catch counter", Category.field1, SubCategory.field39);
      field1 = this;
   }

   @Override
   public String fn84() {
      return this.intVal2 + "/" + this.intVal1;
   }

   @Override
   public void fn76() {
      this.flag1 = false;
      this.flag2 = false;
   }

   public static void fn74() {
      Module[] var0 = Category.fn120();
      FishingFX var10000 = field1;
      if (var0 != null) {
         if (field1 == null) {
            return;
         }

         field1.intVal1 = 0;
         field1.intVal2 = 0;
         field1.flag1 = false;
         var10000 = field1;
      }

      var10000.flag2 = false;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void fn75() {
      FishingFX var11 = null;
      FishingFX var12 = null;
      int var10 = 0;
      boolean var8 = false;
      Module[] var1 = Category.fn120();
      if (var1 != null) {
         label114:
         if (mcObj1.field_1724 != null) {
            class_310 var10000 = mcObj1;
            if (var1 != null) {
               if (mcObj1.field_1687 == null) {
                  break label114;
               }

               var10000 = mcObj1;
            }

            label170: {
               label178: {
                  label179: {
                     label180: {
                        class_1536 var2 = var10000.field_1724.field_7513;
                        class_1536 var7 = var2;
                        if (var1 != null) {
                           if (var2 == null) {
                              break label180;
                           }

                           var7 = var2;
                        }

                        var8 = var7.method_31481();
                        if (var1 == null) {
                           break label179;
                        }

                        if (!var8) {
                           int var9 = ((this.flag1) ? 1 : 0);
                           if (var1 != null) {
                              if (!this.flag1) {
                                 this.intVal1++;
                                 this.flag1 = true;
                                 this.flag2 = false;
                              }

                              try {
                                 var9 = ((IC1536Accessor)var2).IlIIIllllllIllIlIl();
                              } catch (Throwable var5) {
                                 VulkanModCompat.fn3("fishing-accessor", "[Sakura] Fishing FX: could not read bite state through the accessor: " + var5);
                                 SakuraBootstrap.field1.error("FishingFx accessor error", var5);
                                 this.flag2 = false;
                                 return;
                              }
                           }

                           int var3;
                           try {
                              if (var1 != null) {
                                 var9 = var9 > 0 ? 1 : 0;
                              }

                              var3 = var9;
                           } catch (Throwable var6) {
                              VulkanModCompat.fn3("fishing-accessor", "[Sakura] Fishing FX: could not read bite state through the accessor: " + var6);
                              SakuraBootstrap.field1.error("FishingFx accessor error", var6);
                              this.flag2 = false;
                              return;
                           }

                           var10 = var3;
                           label151:
                           if (var1 != null) {
                              if (var3 != 0) {
                                 var10 = ((this.flag2) ? 1 : 0);
                                 if (var1 == null) {
                                    break label151;
                                 }

                                 if (!this.flag2) {
                                    this.floatVal1 = (float)UtilHelper1.fn19();
                                 }
                              }

                              var10 = var3;
                           }

                           label144: {
                              label143: {
                                 if (var1 != null) {
                                    if (var10 != 0) {
                                       break label143;
                                    }

                                    var11 = this;
                                    if (var1 == null) {
                                       break label144;
                                    }

                                    var10 = ((this.flag2) ? 1 : 0);
                                 }

                                 if (var10 != 0) {
                                    this.floatVal2 = (float)UtilHelper1.fn19();
                                 }
                              }

                              var11 = this;
                           }

                           var11.flag2 = (var3 != 0);
                           if (var1 != null) {
                              break label170;
                           }
                        }
                     }

                     var12 = this;
                     if (var1 == null) {
                        break label178;
                     }

                     var8 = this.flag1;
                  }

                  label129:
                  if (var8) {
                     label127: {
                        float var14;
                        int var13 = (var14 = (float)UtilHelper1.fn19() - this.floatVal2 - 4.0F) == 0.0F ? 0 : (var14 < 0.0F ? -1 : 1);
                        if (var1 != null) {
                           if (var13 < 0) {
                              break label127;
                           }

                           var12 = this;
                           if (var1 == null) {
                              break label178;
                           }

                           var13 = ((this.flag2) ? 1 : 0);
                        }

                        if (var13 == 0) {
                           break label129;
                        }
                     }

                     this.intVal2++;
                  }

                  this.flag1 = false;
                  var12 = this;
               }

               var12.flag2 = false;
            }

            if (var1 != null) {
               return;
            }
         }

         this.flag1 = false;
      }

      this.flag2 = false;
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      boolean var16 = false;
      Module[] var3 = Category.fn120();
      class_746 var10000 = mcObj1.field_1724;
      if (var3 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1.field_1724;
      }

      class_1536 var4 = var10000.field_7513;
      class_1536 var15 = var4;
      if (var3 != null) {
         if (var4 == null) {
            return;
         }

         var15 = var4;
      }

      double var5;
      double var7;
      double var9;
      var5 = var15.method_23317();
      var7 = var4.method_23318();
      var9 = var4.method_23321();
      var16 = this.field5.fn705();
      label36:
      if (var3 != null) {
         if (var16) {
            var16 = this.flag2;
            if (var3 == null) {
               break label36;
            }

            if (!this.flag2) {
               WorldFxRenderer.fn2(NetEnum2.field1, var5, var7 + 0.2, var9, 0.45F, 0.0F, UtilHelper3_2.fn2(-8519702, 0.35F), true);
            }
         }

         var16 = this.flag2;
      }

      if (var16) {
         float var11 = (float)UtilHelper1.fn19() - this.floatVal1;
         boolean var17 = this.field3.fn705();
         if (var3 != null) {
            if (var17) {
               float var12 = 0.3F + var11 * 1.4F;
               float var13 = Math.max(0.0F, 1.0F - var11 / 1.2F);
               WorldFxRenderer.fn1(var5, var7 + 0.08, var9, var12, 0.09F, UtilHelper3_2.fn2(-8519702, var13 * 0.9F), NetEnum2.field1, var11 * 0.6F);
               WorldFxRenderer.fn1(var5, var7 + 0.08, var9, var12 * 0.6F, 0.07F, UtilHelper3_2.fn2(-1, var13 * 0.7F), NetEnum2.field1, -var11 * 0.9F);
            }

            var17 = this.field4.fn705();
         }

         if (var17) {
            float var14 = 0.7F + 0.3F * (float)Math.sin(var11 * 25.0);
            WorldFxRenderer.fn2(NetEnum2.field1, var5, var7 + 0.25, var9, 0.9F * var14, 0.0F, UtilHelper3_2.fn2(-9907, 0.75F), true);
            WorldFxRenderer.fn2(NetEnum2.field3, var5, var7 + 0.3, var9, 0.35F * var14, var11 * 3.0F, UtilHelper3_2.fn2(-1, 0.9F), true);
         }
      }
   }

   @Override
   public void fn1(class_332 var1, float var2) {
      Module[] var3 = Category.fn120();
      if (this.field2.fn705() && mcObj1.field_1724 != null) {
         float var4;
         float var13;
         label40: {
            var4 = (float)UtilHelper1.fn19();
            FishingFX var10000 = this;
            if (var3 != null) {
               if (this.flag2) {
                  var13 = this.floatVal1;
                  break label40;
               }

               var10000 = this;
            }

            var13 = var10000.floatVal2;
         }

         float var5 = var13;
         float var6 = var4 - var5;
         float var7 = this.flag2 ? 60.0F : 1.5F;
         float var15;
         int var14 = (var15 = var6 - var7) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
         if (var3 != null) {
            if (var14 > 0) {
               return;
            }

            var14 = ((this.flag2) ? 1 : 0);
         }

         float var8 = var14 != 0 ? 1.0F : Math.max(0.0F, 1.0F - var6 / 1.5F);
         float var9 = this.flag2 ? 1.0F + 0.25F * (1.0F - Math.min(1.0F, var6 / 0.18F)) : 1.0F;
         float var10 = this.field6.fn718() * var9;
         float var11 = mcObj1.method_22683().method_4486();
         float var12 = mcObj1.method_22683().method_4502();
         var1.method_51448().pushMatrix();
         var1.method_51448().translate(var11 / 2.0F, var12 * 0.62F);
         var1.method_51448().scale(var10, var10);
         ConfigHelper1.fn48(var8);
         ConfigHelper1.fn3(var1, "BITE!", 0.7F, 0.7F, 16.0F, -1442840576, true);
         ConfigHelper1.fn3(var1, "BITE!", 0.0F, 0.0F, 16.0F, -9907, true);
         ConfigHelper1.fn619();
         var1.method_51448().popMatrix();
      }
   }

   private static Throwable fn10(Throwable var0) {
      return var0;
   }
}
