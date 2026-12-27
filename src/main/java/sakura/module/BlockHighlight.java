package sakura.module;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_239.class_240;
import sakura.core.Category;
import sakura.event.ColorSetting;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;
import sakura.net.WorldFxRenderer;
import sakura.util.UtilHelper3_2;

public class BlockHighlight extends ModuleHelper12 {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Mode", "Both", "Both", "Box", "Outline"));
   private final NumberSetting field2 = this.fn1(new NumberSetting("Opacity", 0.5, 0.05, 1.0, 0.05));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Edge Width", 0.03, 0.01, 0.15, 0.005));
   private final ColorSetting field4;
   private static final long longVal1;

   public BlockHighlight() {
      super("Block Highlight", "Highlight the block under your crosshair", Category.field1, SubCategory.field24);
      this.field4 = this.fn1(new ColorSetting("Color", (int)longVal1, true));
   }

   @Override
   public String fn84() {
      return this.field1.fn724();
   }

   @Override
   public void fn1(WorldRenderContext var1, float var2) {
      Module[] var10000 = Category.fn120();
      class_239 var5 = mcObj1.field_1765;
      Module[] var3 = var10000;
      class_239 var13 = var5;
      if (var3 != null) {
         if (!(var5 instanceof class_3965)) {
            return;
         }

         var13 = var5;
      }

      class_3965 var4 = (class_3965)var13;
      class_3965 var14 = var4;
      if (var3 != null) {
         if (var4.method_17783() == class_240.field_1333) {
            return;
         }

         var14 = var4;
      }

      class_2338 var12 = var14.method_17777();
      class_638 var15 = mcObj1.field_1687;
      if (var3 != null) {
         if (mcObj1.field_1687 == null) {
            return;
         }

         var15 = mcObj1.field_1687;
      }

      byte var16 = (byte)((var15.method_8320(var12).method_26215()) ? 1 : 0);
      if (var3 != null) {
         if (var16 != 0) {
            return;
         }

         var16 = (byte)((this.field1.fn98("Both")) ? 1 : 0);
      }

      label47:
      if (var3 != null) {
         if (var16 == 0) {
            var16 = (byte)((this.field1.fn98("Box")) ? 1 : 0);
            if (var3 == null) {
               break label47;
            }

            if (var16 == 0) {
               var16 = 0;
               break label47;
            }
         }

         var16 = 1;
      }

      byte var6 = var16;
      int var7 = this.field4.fn50(0.0F);
      float var8 = this.field2.fn718();
      int var17 = var6;
      if (var3 != null) {
         var17 = var6 != 0 ? UtilHelper3_2.fn2(UtilHelper3_2.fn3(var7, 0.25F), var8 * 0.6F) : 0;
      }

      int var9 = var17;
      int var18 = var6;
      if (var3 != null) {
         var18 = var6 != 0 ? UtilHelper3_2.fn2(var7, var8 * 0.45F) : 0;
      }

      int var10 = var18;
      int var11 = UtilHelper3_2.fn2(UtilHelper3_2.fn1(var7, -1, 0.45F), var8);
      WorldFxRenderer.fn1(
         var12.method_10263(),
         var12.method_10264(),
         var12.method_10260(),
         var12.method_10263() + 1,
         var12.method_10264() + 1,
         var12.method_10260() + 1,
         var9,
         var10,
         var11,
         this.field3.fn718()
      );
   }

   static {
      long var0 = 9192897462679993573L;
      long var10002 = 3323209185769345306L ^ var0;
      byte var10001 = -1;
      longVal1 = var10002;
   }
}
