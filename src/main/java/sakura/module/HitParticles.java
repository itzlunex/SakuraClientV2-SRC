package sakura.module;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import org.joml.Quaternionf;
import sakura.core.Category;
import sakura.core.CoreHelper104;
import sakura.core.CoreHelper25;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.NumberSetting;
import sakura.event.StringListSetting;
import sakura.net.NetEnum1;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper1;
import sakura.util.UtilHelper3_2;

public class HitParticles extends ModuleHelper53 {
   public static final List<String> list1 = List.of(
      "Cubes 3D", "Pyramids 3D", "Diamonds 3D", "Stars", "Hearts", "Sparkles", "Moons", "Orbs", "Snowflakes", "Petals", "Butterflies"
   );
   private final StringListSetting field1 = this.fn1(new StringListSetting("Shapes", list1, "Cubes 3D", "Pyramids 3D", "Sparkles"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Count", 14.0, 1.0, 40.0, 1.0));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Size", 0.26, 0.05, 1.0, 0.01));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Lifetime", 1.4, 0.3, 4.0, 0.1, "s"));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Velocity", 1.0, 0.1, 3.0, 0.1));
   private final NumberSetting field6 = this.fn1(new NumberSetting("Gravity", 0.35, 0.0, 3.0, 0.05));
   private final EventHelper2 field7 = this.fn1(new EventHelper2("Collide", true));
   private final EventHelper2 field8 = this.fn1(new EventHelper2("Glow", true));
   private final NumberSetting field9 = this.fn1(new NumberSetting("Opacity", 1.0, 0.1, 1.0, 0.05));
   private final ColorSetting field10 = this.fn1(new ColorSetting("Color", -1, true));
   private final List<CoreHelper25> list2 = new ArrayList<>();
   private final Random field11 = new Random();

   public HitParticles() {
      super("Hit Particles", "3D cubes and stars on impact", Category.field1, SubCategory.field25);
   }

   private static NetEnum2 fn17(String var0) {
      int var10000;
      Module[] var1 = Category.fn120();
      byte var3 = -1;
      var10000 = var0.hashCode();
      label78:
      if (var1 != null) {
         switch (var10000) {
            case -2137389811:
               var10000 = ((var0.equals("Hearts")) ? 1 : 0);
               if (var1 == null) {
                  break label78;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 0;
               if (var1 != null) {
                  break;
               }
            case 2126137917:
               var10000 = ((var0.equals("Sparkles")) ? 1 : 0);
               if (var1 == null) {
                  break label78;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 1;
               if (var1 != null) {
                  break;
               }
            case 74528114:
               var10000 = ((var0.equals("Moons")) ? 1 : 0);
               if (var1 == null) {
                  break label78;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 2;
               if (var1 != null) {
                  break;
               }
            case 2466196:
               var10000 = ((var0.equals("Orbs")) ? 1 : 0);
               if (var1 == null) {
                  break label78;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 3;
               if (var1 != null) {
                  break;
               }
            case 1057836929:
               var10000 = ((var0.equals("Snowflakes")) ? 1 : 0);
               if (var1 == null) {
                  break label78;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 4;
               if (var1 != null) {
                  break;
               }
            case -1907807159:
               var10000 = ((var0.equals("Petals")) ? 1 : 0);
               if (var1 == null) {
                  break label78;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 5;
               if (var1 != null) {
                  break;
               }
            case -255898063:
               var10000 = ((var0.equals("Butterflies")) ? 1 : 0);
               if (var1 == null) {
                  break label78;
               }

               if (var10000 != 0) {
                  var3 = 6;
               }
         }

         var10000 = var3;
      }
      return switch (var10000) {
         case 0 -> NetEnum2.field4;
         case 1 -> NetEnum2.field12;
         case 2 -> NetEnum2.field5;
         case 3 -> NetEnum2.field2;
         case 4 -> NetEnum2.field7;
         case 5 -> NetEnum2.field8;
         case 6 -> NetEnum2.field15;
         default -> NetEnum2.field3;
      };
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void fn3(class_1297 var1) {
      Module[] var10000 = Category.fn120();
      List var3 = this.field1.fn702();
      Module[] var2 = var10000;
      if (!var3.isEmpty()) {
         float var4 = var1.method_17681();
         float var5 = var1.method_17682();
         int var6 = 0;

         while (var6 < this.field2.fn719()) {
            CoreHelper25 var7 = new CoreHelper25();
            String var8 = (String)var3.get(this.field11.nextInt(var3.size()));
            byte var10 = -1;
            if (var2 != null) {
               int var10001;
               var10001 = var8.hashCode();
               label49:
               if (var2 != null) {
                  switch (var10001) {
                     case 170314515:
                        var10001 = ((var8.equals("Cubes 3D")) ? 1 : 0);
                        if (var2 == null) {
                           break label49;
                        }

                        if (var10001 == 0) {
                           break;
                        }

                        var10 = 0;
                        if (var2 != null) {
                           break;
                        }
                     case -1612461458:
                        var10001 = ((var8.equals("Pyramids 3D")) ? 1 : 0);
                        if (var2 == null) {
                           break label49;
                        }

                        if (var10001 == 0) {
                           break;
                        }

                        var10 = 1;
                        if (var2 != null) {
                           break;
                        }
                     case -655637390:
                        var10001 = ((var8.equals("Diamonds 3D")) ? 1 : 0);
                        if (var2 == null) {
                           break label49;
                        }

                        if (var10001 != 0) {
                           var10 = 2;
                        }
                  }

                  var10001 = var10;
               }
               var7.field1 = switch (var10001) {
                  case 0 -> NetEnum1.OCTAHEDRON;
                  case 1 -> NetEnum1.TETRAHEDRON;
                  case 2 -> NetEnum1.CUBE;
                  default -> null;
               };
               ((CoreHelper104)var7).field1 = var7.field1 == null ? fn17(var8) : NetEnum2.field1;
               var7.doubleVal1 = var1.method_23317() + (this.field11.nextDouble() - 0.5) * var4;
               var7.doubleVal2 = var1.method_23318() + var5 * (0.3 + this.field11.nextDouble() * 0.6);
               var7.doubleVal3 = var1.method_23321() + (this.field11.nextDouble() - 0.5) * var4;
               double var9 = this.field5.fn724() * (1.2 + this.field11.nextDouble() * 2.4);
               double var11 = this.field11.nextDouble() * Math.PI * 2.0;
               var7.doubleVal4 = Math.cos(var11) * var9;
               var7.doubleVal6 = Math.sin(var11) * var9;
               var7.doubleVal5 = (0.8 + this.field11.nextDouble() * 1.8) * this.field5.fn724();
               var7.floatVal2 = this.field4.fn718() * (0.7F + this.field11.nextFloat() * 0.6F);
               var7.floatVal3 = this.field3.fn718() * (0.6F + this.field11.nextFloat() * 0.8F);
               var7.floatVal4 = this.field11.nextFloat() * 6.28F;
               var7.floatVal5 = (this.field11.nextFloat() - 0.5F) * 9.0F;
               var7.floatVal6 = this.field11.nextFloat();
               var7.field2.set(this.field11.nextFloat() - 0.5F, this.field11.nextFloat() - 0.5F, this.field11.nextFloat() - 0.5F).normalize();
               this.list2.add(var7);
               var6++;
               if (var2 == null) {
                  break;
               }
            } else {
               if (var2 == null) {
                  return;
               }
               break;
            }
         }

         while (this.list2.size() > Performance.fn118()) {
            this.list2.remove(0);
            if (var2 == null) {
               return;
            }
         }
      }
   }

   @Override
   public void fn76() {
      this.list2.clear();
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      Module[] var3;
      float var4;
      boolean var15;
      label68: {
         label71: {
            Module[] var10000 = Category.fn120();
            var4 = UtilHelper1.fn18();
            var3 = var10000;
            var15 = this.field8.fn705();
            if (var3 != null) {
               if (!var15) {
                  break label71;
               }

               var15 = Performance.fn81();
            }

            if (var3 == null) {
               break label68;
            }

            if (var15) {
               var15 = true;
               break label68;
            }
         }

         var15 = false;
      }

      boolean var5 = var15;
      float var6 = this.field9.fn718();
      Quaternionf var7 = new Quaternionf();
      Iterator var8 = this.list2.iterator();

      while (var8.hasNext()) {
         label73: {
            CoreHelper25 var9 = (CoreHelper25)var8.next();
            CoreHelper25 var16 = var9;
            if (var3 != null) {
               if (!var9.fn1(var4, this.field6.fn718() * 9.8F * 0.35F, this.field7.fn705())) {
                  var8.remove();
                  if (var3 != null) {
                     break label73;
                  }
               }

               var16 = var9;
            }

            float var10;
            float var11;
            int var12;
            label74: {
               var10 = var16.fn345() * var6;
               var11 = Math.min(1.0F, var9.floatVal1 / 0.1F);
               var12 = this.field10.fn50(var9.floatVal6);
               CoreHelper25 var17 = var9;
               if (var3 != null) {
                  if (var9.field1 == null) {
                     break label74;
                  }

                  var7.identity().rotateAxis(var9.floatVal4, var9.field2);
                  var17 = var9;
               }

               float var13 = var17.floatVal3 * var11;
               if (var3 != null) {
                  if (var5) {
                     WorldFxRenderer.fn2(
                        NetEnum2.field1, var9.doubleVal1, var9.doubleVal2, var9.doubleVal3, var13 * 2.6F, 0.0F, UtilHelper3_2.fn2(var12, var10 * 0.3F), true
                     );
                  }

                  WorldFxRenderer.fn1(
                     var9.field1,
                     var9.doubleVal1,
                     var9.doubleVal2,
                     var9.doubleVal3,
                     var13,
                     var7,
                     UtilHelper3_2.fn2(var12, var10 * 0.22F),
                     UtilHelper3_2.fn2(UtilHelper3_2.fn1(var12, -1, 0.5F), var10),
                     Math.max(0.025F, var13 * 0.14F)
                  );
               }

               if (var3 != null) {
                  break label73;
               }
            }

            int var14 = UtilHelper3_2.fn2(var12, var10);
            if (var5) {
               WorldFxRenderer.fn2(
                  NetEnum2.field1,
                  var9.doubleVal1,
                  var9.doubleVal2,
                  var9.doubleVal3,
                  var9.floatVal3 * 2.2F * var11,
                  0.0F,
                  UtilHelper3_2.fn2(var14, 0.35F),
                  true
               );
            }

            WorldFxRenderer.fn2(((CoreHelper104)var9).field1, var9.doubleVal1, var9.doubleVal2, var9.doubleVal3, var9.floatVal3 * var11, var9.floatVal4, var14, true);
         }

         if (var3 == null) {
            break;
         }
      }
   }
}
