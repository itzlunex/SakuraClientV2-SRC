package sakura.core;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import sakura.event.EventHelper6;
import sakura.module.Module;

public final class CoreHelper28 extends EventHelper6 {
   public CoreHelper28(String var1, String var2) {
      super(var1, var2);
   }

   @Override
   public JsonElement fn145() {
      Object var1 = this.fn724();
      return new JsonPrimitive(var1 == null ? "" : var1.toString());
   }

   @Override
   public void fn1(JsonElement var1) {
      Module[] var2 = Category.fn120();
      JsonElement var10000 = var1;
      if (var2 != null) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (var10000.isJsonPrimitive()) {
         this.fn4(var1.getAsString());
      }
   }
}
