package sakura.event;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class EventHelper2 extends EventHelper6<Boolean> {
   public EventHelper2(String var1, boolean var2) {
      super(var1, var2);
   }

   public boolean fn705() {
      return this.field1;
   }

   public void fn706() {
      boolean var1 = EventHelper6.fn727();
      boolean var10001 = this.field1;
      if (var1) {
         var10001 = !var10001;
      }

      this.fn4(var10001);
   }

   @Override
   public JsonElement fn145() {
      return new JsonPrimitive(this.field1);
   }

   @Override
   public void fn1(JsonElement var1) {
      if (var1.isJsonPrimitive()) {
         this.field1 = var1.getAsBoolean();
      }
   }
}
