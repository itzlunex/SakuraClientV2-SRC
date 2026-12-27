package sakura.event;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class EventHelper1 extends EventHelper6<Integer> {
   public EventHelper1(String var1) {
      super(var1, -1);
   }

   public int fn701() {
      return this.field1;
   }

   @Override
   public JsonElement fn145() {
      return new JsonPrimitive(this.field1);
   }

   @Override
   public void fn1(JsonElement var1) {
      if (var1.isJsonPrimitive()) {
         this.field1 = var1.getAsInt();
      }
   }
}
