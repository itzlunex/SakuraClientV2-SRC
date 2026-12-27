package sakura.module;

import net.minecraft.class_332;
import net.minecraft.class_746;
import sakura.config.ConfigHelper1;
import sakura.core.Category;
import sakura.event.ColorSetting;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.NetEnum2;
import sakura.net.SubCategory;

public class Crosshair extends ModuleHelper18 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Style", "Cross", "Cross", "Dot", "Circle"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Size", 6.0, 2.0, 16.0, 0.5));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Gap", 3.0, 0.0, 10.0, 0.5));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Thickness", 2.0, 1.0, 5.0, 0.5));
   private final EventHelper2 field5 = this.fn1(new EventHelper2("Center Dot", true));
   private final EventHelper2 field6 = this.fn1(new EventHelper2("Outline", true));
   private final ColorSetting field7 = this.fn1(new ColorSetting("Color", -1, false));
   private static final long longVal1;

   public Crosshair() {
      super("Crosshair", "A custom crosshair at the center of the screen", Category.field4, SubCategory.field6);
   }

   public boolean fn81() {
      Module[] var1 = Category.fn120();
      boolean var10000 = this.fn273();
      if (var1 != null) {
         if (!var10000) {
            return false;
         }

         var10000 = CleanUI.fn81();
      }

      return var1 == null ? var10000 : !var10000;
   }

   @Override
   public boolean fn127() {
      return false;
   }

   @Override
   public String fn84() {
      return this.field1.fn724();
   }

   @Override
   public void fn1(class_332 var1, float var2) {
      int var17 = 0;
      Module[] var3 = Category.fn120();
      class_746 var10000 = mcObj1.field_1724;
      if (var3 != null) {
         if (mcObj1.field_1724 == null) {
            return;
         }

         var10000 = mcObj1.field_1724;
      }

      int var16 = ((var10000.method_7325()) ? 1 : 0);
      if (var3 != null) {
         if (var16 != 0) {
            return;
         }

         var16 = ((mcObj1.field_1690.method_31044().method_31034()) ? 1 : 0);
      }

      if (var3 != null) {
         if (var16 == 0) {
            return;
         }

         var16 = ((mcObj1.field_1705.method_53531().method_53536()) ? 1 : 0);
      }

      if (var3 != null) {
         if (var16 != 0) {
            return;
         }

         var16 = mcObj1.method_22683().method_4486();
      }

      float var4;
      float var5;
      int var6;
      var4 = var16 / 2.0F;
      var5 = mcObj1.method_22683().method_4502() / 2.0F;
      var6 = this.field7.fn722();
      String var7 = this.field1.fn724();
      byte var8 = -1;
      var17 = (byte)((byte)(var7.hashCode()));
      label44:
      if (var3 != null) {
         switch (var17) {
            case 68905:
               var17 = (byte)((var7.equals("Dot")) ? 1 : 0);
               if (var3 == null) {
                  break label44;
               }

               if (var17 == 0) {
                  break;
               }

               var8 = 0;
               if (var3 != null) {
                  break;
               }
            case 2018617584:
               var17 = (byte)((var7.equals("Circle")) ? 1 : 0);
               if (var3 == null) {
                  break label44;
               }

               if (var17 != 0) {
                  var8 = 1;
               }
         }

         var17 = var8;
      }

      switch (var17) {
         case 0:
            float var9 = Math.max(2.0F, this.field4.fn718());
            this.fn1(var1, var4 - var9 / 2.0F, var5 - var9 / 2.0F, var9, var9, var6);
            if (var3 != null) {
               break;
            }
         case 1:
            float var10 = (this.field3.fn718() + this.field2.fn718()) * 2.0F;
            ConfigHelper1.fn1(var1, NetEnum2.field10, var4 - var10 / 2.0F, var5 - var10 / 2.0F, var10, var6, false);
            if (!this.field5.fn705()) {
               break;
            }

            float var11 = Math.max(1.5F, this.field4.fn718() * 0.75F);
            this.fn1(var1, var4 - var11 / 2.0F, var5 - var11 / 2.0F, var11, var11, var6);
            if (var3 != null) {
               break;
            }
         default:
            float var15 = this.field2.fn718();
            float var12 = this.field3.fn718();
            float var13 = this.field4.fn718();
            this.fn1(var1, var4 - var12 - var15, var5 - var13 / 2.0F, var15, var13, var6);
            this.fn1(var1, var4 + var12, var5 - var13 / 2.0F, var15, var13, var6);
            this.fn1(var1, var4 - var13 / 2.0F, var5 - var12 - var15, var13, var15, var6);
            this.fn1(var1, var4 - var13 / 2.0F, var5 + var12, var13, var15, var6);
            if (this.field5.fn705()) {
               float var14 = Math.max(1.5F, var13 * 0.75F);
               this.fn1(var1, var4 - var14 / 2.0F, var5 - var14 / 2.0F, var14, var14, var6);
            }
      }
   }

   private void fn1(class_332 var1, float var2, float var3, float var4, float var5, int var6) {
      Module[] var7 = Category.fn120();
      if (var7 != null) {
         if (this.field6.fn705()) {
            ConfigHelper1.fn1(var1, var2 - 0.7F, var3 - 0.7F, var4 + 1.4F, var5 + 1.4F, 0.0F, (int)longVal1);
         }

         ConfigHelper1.fn1(var1, var2, var3, var4, var5, 0.0F, var6);
      }
   }

   static {
      long var0 = 2846119779279949305L;
      long var10002 = -4056675842024944135L ^ var0;
      byte var10001 = -1;
      longVal1 = var10002;
   }
}
