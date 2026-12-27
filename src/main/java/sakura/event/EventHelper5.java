package sakura.event;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;

public class EventHelper5 extends EventHelper6<Boolean> {
   private final Runnable field1;
   private final boolean flag1;

   public EventHelper5(String var1, Runnable var2) {
      this(var1, false, var2);
   }

   public EventHelper5(String var1, boolean var2, Runnable var3) {
      super(var1, false);
      this.field1 = var3;
      this.flag1 = var2;
   }

   public boolean fn710() {
      return this.flag1;
   }

   public void fn711() {
      this.field1.run();
   }

   @Override
   public void fn704() {
   }

   @Override
   public JsonElement fn145() {
      return JsonNull.INSTANCE;
   }

   @Override
   public void fn1(JsonElement var1) {
   }
}
