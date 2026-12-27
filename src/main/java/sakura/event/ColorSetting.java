package sakura.event;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import sakura.math.SakuraBootstrap;
import sakura.util.UtilHelper3;
import sakura.util.UtilHelper3_2;

public class ColorSetting extends EventHelper6<Integer> {
   private boolean flag1;
   private final boolean flag2;

   public ColorSetting(String var1, int var2, boolean var3) {
      super(var1, var2);
      this.flag1 = var3;
      this.flag2 = var3;
   }

   public boolean fn721() {
      return this.flag1;
   }

   public void fn22(boolean var1) {
      this.flag1 = var1;
      SakuraBootstrap.fn628();
   }

   public int fn50(float var1) {
      boolean var2 = EventHelper6.fn728();
      boolean var10000 = UtilHelper3.fn28();
      if (!var2) {
         if (var10000) {
            return UtilHelper3.fn1(var1, UtilHelper3_2.fn10(this.field1));
         }

         if (var2) {
            return this.field1;
         }

         var10000 = this.flag1;
      }

      return var10000 ? SakuraBootstrap.fn625().fn49(var1) : this.field1;
   }

   public int fn722() {
      return this.fn50(0.0F);
   }

   @Override
   public void fn704() {
      super.fn704();
      this.flag1 = this.flag2;
   }

   @Override
   public JsonElement fn145() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("argb", this.field1);
      var1.addProperty("theme", this.flag1);
      return var1;
   }

   @Override
   public void fn1(JsonElement var1) {
      boolean var2 = EventHelper6.fn728();
      JsonElement var10000 = var1;
      if (!var2) {
         if (!var1.isJsonObject()) {
            return;
         }

         var10000 = var1;
      }

      JsonObject var3 = var10000.getAsJsonObject();
      boolean var4 = var3.has("argb");
      if (!var2) {
         if (var4) {
            this.field1 = var3.get("argb").getAsInt();
         }

         var4 = var3.has("theme");
      }

      if (var4) {
         this.flag1 = var3.get("theme").getAsBoolean();
      }
   }
}
