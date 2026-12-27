package sakura.event;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.List;

public class EventHelper3 extends EventHelper6<String> {
   private final List<String> list1;

   public EventHelper3(String var1, String var2, String... var3) {
      super(var1, var2);
      this.list1 = List.of(var3);
   }

   public List<String> fn707() {
      return this.list1;
   }

   public boolean fn98(String var1) {
      return this.field1.equalsIgnoreCase(var1);
   }

   public int fn708() {
      return Math.max(0, this.list1.indexOf(this.field1));
   }

   public void fn66(int var1) {
      int var2 = Math.floorMod(this.fn708() + var1, this.list1.size());
      this.fn4(this.list1.get(var2));
   }

   @Override
   public JsonElement fn145() {
      return new JsonPrimitive(this.field1);
   }

   @Override
   public void fn1(JsonElement var1) {
      boolean var2 = EventHelper6.fn728();
      JsonElement var10000 = var1;
      if (!var2) {
         if (!var1.isJsonPrimitive()) {
            return;
         }

         var10000 = var1;
      }

      String var3 = var10000.getAsString();

      for (String var5 : this.list1) {
         if (var5.equalsIgnoreCase(var3)) {
            this.field1 = var5;
         }

         if (var2) {
            break;
         }
      }
   }
}
