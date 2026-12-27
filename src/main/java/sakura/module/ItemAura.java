package sakura.module;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1306;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import sakura.core.Category;
import sakura.core.CoreHelper104;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3;
import sakura.util.UtilHelper3_2;

public class ItemAura extends ModuleHelper4 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Style", "Runes", "Runes", "Sparkle", "Halo", "Flames", "Enchant"));
   private final EventHelper3 field2 = this.fn1(new EventHelper3("Show", "Damageable", "Always", "Holding", "Damageable"));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Size", 0.35, 0.1, 1.0, 0.01));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Radius", 0.32, 0.1, 1.0, 0.02));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Speed", 1.0, 0.1, 4.0, 0.1, "x"));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Particle Rate", 1.0, 0.1, 4.0, 0.1, "x"));
   private final EventHelper2 field7 = this.fn1(new EventHelper2("Off Hand Too", false));
   private final EventHelper2 field8 = this.fn1(new EventHelper2("Other Players", true));
   private final ColorSetting field9 = this.fn1(new ColorSetting("Color", -4608513, true));
   private final List<CoreHelper104> list1 = new ArrayList<>();
   private final Random field10 = new Random();

   public ItemAura() {
      super("Item Aura", "Runes and glow around the held item", Category.field1, SubCategory.field19);
   }

   @Override
   public String fn84() {
      return this.field1.fn724();
   }

   @Override
   public void fn76() {
      this.list1.clear();
   }

   private boolean fn1(class_1799 var1) {
      int var5 = 0;
      Module[] var2 = Category.fn120();
      Object var10000 = var1;
      if (var2 != null) {
         if (var1.method_7960()) {
            return false;
         }

         var10000 = this.field2.fn724();
      }

      String var3 = (String)var10000;
      byte var4 = -1;
      var5 = (byte)((byte)(var3.hashCode()));
      label42:
      if (var2 != null) {
         switch (var5) {
            case 1964277295:
               var5 = (byte)((var3.equals("Always")) ? 1 : 0);
               if (var2 == null) {
                  break label42;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 0;
               if (var2 != null) {
                  break;
               }
            case -1538552157:
               var5 = (byte)((var3.equals("Holding")) ? 1 : 0);
               if (var2 == null) {
                  break label42;
               }

               if (var5 != 0) {
                  var4 = 1;
               }
         }

         var5 = var4;
      }

      if (var2 != null) {
         switch (var5) {
            case 0:
            case 1:
               var5 = 1;
               break;
            default:
               var5 = (byte)((var1.method_7963()) ? 1 : 0);
         }
      }

      return (var5 != 0);
   }

   private class_243 fn1(class_1657 var1, float var2, boolean var3, boolean var4) {
      class_1657 var24 = null;
      Module[] var5;
      boolean var10000;
      label47: {
         var5 = Category.fn120();
         boolean var6 = var1.method_6068() == class_1306.field_6183;
         var10000 = var3;
         if (var5 != null) {
            if (!var3) {
               var10000 = var6;
               break label47;
            }

            var10000 = var6;
         }

         if (var5 != null) {
            var10000 = !var10000;
         }
      }

      boolean var7;
      label51: {
         var7 = var10000;
         if (var4) {
            var24 = var1;
            if (var5 == null) {
               break label51;
            }

            if (var1 == mcObj1.field_1724) {
               var24 = var1;
               break label51;
            }
         }

         float var8 = class_3532.method_17821(var2, var1.field_6220, var1.field_6283);
         double var9 = Math.toRadians(var8);
         double var11 = -Math.sin(var9);
         double var13 = Math.cos(var9);
         double var15 = -Math.cos(var9);
         double var17 = -Math.sin(var9);
         double var19 = var7 ? 1.0 : -1.0;
         class_243 var21 = var1.method_30950(var2);
         return new class_243(
            var21.field_1352 + var11 * 0.2 + var15 * 0.32 * var19,
            var21.field_1351 + var1.method_17682() * 0.62,
            var21.field_1350 + var13 * 0.2 + var17 * 0.32 * var19
         );
      }

      class_243 var22 = var24.method_5836(var2);
      class_243 var23 = var1.method_5828(var2);
      double var10 = Math.toRadians(var1.method_5705(var2));
      double var12 = -Math.cos(var10);
      double var14 = -Math.sin(var10);
      double var16 = var7 ? 1.0 : -1.0;
      return var22.method_1019(var23.method_1021(0.55)).method_1031(var12 * 0.32 * var16, -0.3, var14 * 0.32 * var16);
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      Module[] var3 = Category.fn120();
      class_310 var10000 = mcObj1;
      if (var3 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      if (var3 != null) {
         if (var10000.field_1687 == null) {
            return;
         }

         var10000 = mcObj1;
      }

      boolean var4 = var10000.field_1690.method_31044().method_31034();
      float var5 = UtilHelper1.fn18();
      this.fn1(mcObj1.field_1724, var2, var4, 0.0F);
      ItemAura var12 = this;
      if (var3 != null) {
         if (this.field8.fn705()) {
            int var6 = 0;

            for (class_1657 var8 : mcObj1.field_1687.method_18456()) {
               if (var3 == null) {
                  return;
               }

               label103: {
                  class_1657 var13 = var8;
                  if (var3 != null) {
                     if (var8 == mcObj1.field_1724) {
                        break label103;
                     }

                     var13 = var8;
                  }

                  int var14 = ((var13.method_5767()) ? 1 : 0);
                  if (var3 != null) {
                     if (var14 != 0) {
                        break label103;
                     }

                     double var16;
                     var14 = (var16 = var8.method_5858(mcObj1.field_1724) - 1600.0) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
                  }

                  if (var3 != null) {
                     if (var14 > 0) {
                        break label103;
                     }

                     this.fn1(var8, var2, false, (var6 + 1) * 0.3F);
                     var14 = ++var6;
                  }

                  if (var14 >= 8 && var3 != null) {
                     break;
                  }
               }

               if (var3 == null) {
                  break;
               }
            }
         }

         var12 = this;
      }

      Iterator var9 = var12.list1.iterator();

      while (var9.hasNext()) {
         label51: {
            CoreHelper104 var10 = (CoreHelper104)var9.next();
            int var15 = ((var10.fn1(var5, this.field1.fn98("Flames") ? -1.2F : -0.3F, false)) ? 1 : 0);
            if (var3 != null) {
               if (var15 == 0) {
                  var9.remove();
                  if (var3 != null) {
                     break label51;
                  }
               }

               var15 = UtilHelper3_2.fn2(UtilHelper3_2.fn1(this.field9.fn50(var10.floatVal6), -1, 0.4F), var10.fn345());
            }

            int var11 = var15;
            WorldFxRenderer.fn2(var10.field1, var10.doubleVal1, var10.doubleVal2, var10.doubleVal3, var10.floatVal3, var10.floatVal4, var11, true);
         }

         if (var3 == null) {
            break;
         }
      }
   }

   private void fn1(class_1657 var1, float var2, boolean var3, float var4) {
      Module[] var5 = Category.fn120();
      int var10000 = ((this.field7.fn705()) ? 1 : 0);
      if (var5 != null) {
         var10000 = var10000 != 0 ? 2 : 1;
      }

      int var6 = var10000;
      int var7 = 0;

      while (var7 < var6) {
         var10000 = var7;
         if (var5 != null) {
            var10000 = var7 == 1 ? 1 : 0;
         }

         int var8 = var10000;
         class_1799 var9 = var8 != 0 ? var1.method_6079() : var1.method_6047();
         if (var5 != null) {
            if (this.fn1(var9)) {
               class_243 var10 = this.fn1(var1, var2, (var8 != 0), var3);
               this.fn1(var10, var4 + var7 * 0.2F);
               this.fn2(var10, var2);
            }

            var7++;
         }

         if (var5 == null) {
            break;
         }
      }
   }

   private void fn1(class_243 var1, float var2) {
      int var25 = 0;
      Module[] var10000 = Category.fn120();
      float var4 = UtilHelper1.fn20() * this.field5.fn718() + var2 * 10.0F;
      float var5 = this.field4.fn718();
      float var6 = this.field3.fn718();
      Module[] var3 = var10000;
      int var24 = ((UtilHelper3.fn28()) ? 1 : 0);
      if (var3 != null) {
         var24 = var24 != 0 ? UtilHelper3.fn4(var2) : this.field9.fn50(var2);
      }

      int var7;
      int var8;
      var7 = var24;
      var8 = UtilHelper3_2.fn1(var7, -1, 0.5F);
      String var9 = this.field1.fn724();
      byte var10 = -1;
      var25 = (byte)((byte)(var9.hashCode()));
      label88:
      if (var3 != null) {
         switch (var25) {
            case 2241628:
               var25 = (byte)((var9.equals("Halo")) ? 1 : 0);
               if (var3 == null) {
                  break label88;
               }

               if (var25 == 0) {
                  break;
               }

               var10 = 0;
               if (var3 != null) {
                  break;
               }
            case 57074745:
               var25 = (byte)((var9.equals("Enchant")) ? 1 : 0);
               if (var3 == null) {
                  break label88;
               }

               if (var25 == 0) {
                  break;
               }

               var10 = 1;
               if (var3 != null) {
                  break;
               }
            case 79323225:
               var25 = (byte)((var9.equals("Runes")) ? 1 : 0);
               if (var3 == null) {
                  break label88;
               }

               if (var25 == 0) {
                  break;
               }

               var10 = 2;
               if (var3 != null) {
                  break;
               }
            case 2106778560:
               var25 = (byte)((var9.equals("Flames")) ? 1 : 0);
               if (var3 == null) {
                  break label88;
               }

               if (var25 != 0) {
                  var10 = 3;
               }
         }

         var25 = var10;
      }

      switch (var25) {
         case 0:
            WorldFxRenderer.fn1(var1.field_1352, var1.field_1351, var1.field_1350, var5, 0.05F, UtilHelper3_2.fn2(var8, 0.9F), NetEnum2.field1, var4);
            WorldFxRenderer.fn1(
               var1.field_1352, var1.field_1351, var1.field_1350, var5 * 1.3F, 0.02F, UtilHelper3_2.fn2(var7, 0.6F), NetEnum2.field2, -var4 * 0.7F
            );
            WorldFxRenderer.fn2(NetEnum2.field1, var1.field_1352, var1.field_1351, var1.field_1350, var6 * 2.2F, 0.0F, UtilHelper3_2.fn2(var7, 0.35F), true);
            if (var3 != null) {
               return;
            }
         case 1:
         case 2:
            byte var11 = 5;
            NetEnum2[] var12 = new NetEnum2[]{NetEnum2.field14, NetEnum2.field3, NetEnum2.field6, NetEnum2.field12, NetEnum2.field5};
            int var13 = 0;

            label59: {
               while (var13 < var11) {
                  double var14 = var4 + var13 * Math.PI * 2.0 / var11;
                  double var16 = var1.field_1351 + Math.sin(var4 * 1.3 + var13) * var5 * 0.4;
                  double var18 = var1.field_1352 + Math.cos(var14) * var5;
                  double var20 = var1.field_1350 + Math.sin(var14) * var5;
                  float var22 = 0.6F + 0.4F * (float)Math.sin(var4 * 3.0F + var13);
                  if (var3 == null) {
                     break label59;
                  }

                  int var26 = ((this.field1.fn98("Enchant")) ? 1 : 0);
                  if (var3 != null) {
                     var26 = var26 != 0 ? UtilHelper3_2.fn1(-4887553, var7, 0.4F) : var7;
                  }

                  int var23 = var26;
                  WorldFxRenderer.fn2(
                     var12[var13 % var12.length],
                     var18,
                     var16,
                     var20,
                     var6,
                     (float)(-var14),
                     UtilHelper3_2.fn2(UtilHelper3_2.fn1(var23, -1, 0.3F), var22),
                     true
                  );
                  var13++;
                  if (var3 == null) {
                     break;
                  }
               }

               WorldFxRenderer.fn2(NetEnum2.field1, var1.field_1352, var1.field_1351, var1.field_1350, var6 * 1.6F, 0.0F, UtilHelper3_2.fn2(var7, 0.3F), true);
            }

            if (var3 != null) {
               return;
            }
         case 3:
            WorldFxRenderer.fn2(NetEnum2.field1, var1.field_1352, var1.field_1351, var1.field_1350, var6 * 2.0F, 0.0F, UtilHelper3_2.fn2(var7, 0.4F), true);
            if (var3 != null) {
               return;
            }
      }

      WorldFxRenderer.fn2(NetEnum2.field1, var1.field_1352, var1.field_1351, var1.field_1350, var6 * 1.8F, 0.0F, UtilHelper3_2.fn2(var7, 0.4F), true);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void fn2(class_243 var1, float var2) {
      Module[] var3;
      int var17;
      String var6 = this.field1.fn724();
      Module[] var10000 = Category.fn120();
      byte var7 = -1;
      var3 = var10000;
      var17 = var6.hashCode();
      label123:
      if (var3 != null) {
         switch (var17) {
            case -347056906:
               var17 = ((var6.equals("Sparkle")) ? 1 : 0);
               if (var3 == null) {
                  break label123;
               }

               if (var17 == 0) {
                  break;
               }

               var7 = 0;
               if (var3 != null) {
                  break;
               }
            case 2106778560:
               var17 = ((var6.equals("Flames")) ? 1 : 0);
               if (var3 == null) {
                  break label123;
               }

               if (var17 == 0) {
                  break;
               }

               var7 = 1;
               if (var3 != null) {
                  break;
               }
            case 57074745:
               var17 = ((var6.equals("Enchant")) ? 1 : 0);
               if (var3 == null) {
                  break label123;
               }

               if (var17 != 0) {
                  var7 = 2;
               }
         }

         var17 = var7;
      }

      if (var3 != null) {
         switch (var17) {
            case 0:
               var17 = 20;
               break;
            case 1:
               var17 = 25;
               break;
            case 2:
               var17 = 12;
               break;
            default:
               var17 = 6;
         }
      }

      double var4 = var17 * this.field6.fn718();
      double var15 = var4 * Math.min(0.05F, UtilHelper1.fn18());
      var17 = (int)var15;
      double var22;
      int var10001 = (var22 = this.field10.nextDouble() - (var15 - (int)var15)) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
      if (var3 != null) {
         var10001 = var10001 < 0 ? 1 : 0;
      }

      int var8 = var17 + var10001;
      int var9 = 0;

      while (var9 < var8) {
         CoreHelper104 var10 = new CoreHelper104();
         String var11 = this.field1.fn724();
         byte var12 = -1;
         if (var3 != null) {
            var10001 = var11.hashCode();
            label85:
            if (var3 != null) {
               switch (var10001) {
                  case 2106778560:
                     var10001 = ((var11.equals("Flames")) ? 1 : 0);
                     if (var3 == null) {
                        break label85;
                     }

                     if (var10001 == 0) {
                        break;
                     }

                     var12 = 0;
                     if (var3 != null) {
                        break;
                     }
                  case 57074745:
                     var10001 = ((var11.equals("Enchant")) ? 1 : 0);
                     if (var3 == null) {
                        break label85;
                     }

                     if (var10001 != 0) {
                        var12 = 1;
                     }
               }

               var10001 = var12;
            }
            label131: {
               var10.field1 = switch (var10001) {
                  case 0 -> NetEnum2.field2;
                  case 1 -> NetEnum2.field14;
                  default -> NetEnum2.field12;
               };
               double var16 = this.field10.nextDouble() * Math.PI * 2.0;
               double var13 = this.field4.fn718() * (0.3 + this.field10.nextDouble() * 0.9);
               var10.doubleVal1 = var1.field_1352 + Math.cos(var16) * var13;
               var10.doubleVal2 = var1.field_1351 + (this.field10.nextDouble() - 0.5) * this.field4.fn718();
               var10.doubleVal3 = var1.field_1350 + Math.sin(var16) * var13;
               boolean var19 = this.field1.fn98("Enchant");
               if (var3 != null) {
                  if (var19) {
                     var10.doubleVal4 = (var1.field_1352 - var10.doubleVal1) * 2.0;
                     var10.doubleVal5 = (var1.field_1351 - var10.doubleVal2) * 2.0;
                     var10.doubleVal6 = (var1.field_1350 - var10.doubleVal3) * 2.0;
                     if (var3 != null) {
                        break label131;
                     }
                  }

                  var19 = this.field1.fn98("Flames");
               }

               if (var19) {
                  var10.doubleVal5 = 0.8 + this.field10.nextDouble();
                  if (var3 != null) {
                     break label131;
                  }
               }

               var10.doubleVal5 = 0.2 + this.field10.nextDouble() * 0.3;
            }

            var10.floatVal2 = 0.5F + this.field10.nextFloat() * 0.5F;
            var10.floatVal3 = this.field3.fn718() * (0.35F + this.field10.nextFloat() * 0.3F);
            var10.floatVal5 = (this.field10.nextFloat() - 0.5F) * 8.0F;
            var10.floatVal6 = this.field10.nextFloat();
            this.list1.add(var10);
            var9++;
            if (var3 == null) {
               break;
            }
         } else {
            if (var3 == null) {
               return;
            }
            break;
         }
      }

      while (this.list1.size() > Math.min(300, Performance.fn118())) {
         this.list1.remove(0);
         if (var3 == null) {
            return;
         }
      }
   }
}
