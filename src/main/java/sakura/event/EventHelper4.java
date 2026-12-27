package sakura.event;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class EventHelper4 extends EventHelper6<Boolean> {
   private final List<EventHelper6<?>> list1 = new ArrayList<>();

   public EventHelper4(String var1) {
      super(var1, true);
   }

   public <S extends EventHelper6<?>> S fn8(S var1) {
      this.list1.add(var1);
      return (S)var1;
   }

   public List<EventHelper6<?>> fn709() {
      return this.list1;
   }

   @Override
   public void fn704() {
      boolean var10000 = EventHelper6.fn728();
      Iterator var2 = this.list1.iterator();
      boolean var1 = var10000;

      while (var2.hasNext()) {
         EventHelper6 var3 = (EventHelper6)var2.next();
         var3.fn704();
         if (var1) {
            break;
         }
      }
   }

   @Override
   public JsonElement fn145() {
      JsonObject var6 = null;
      boolean var10000 = EventHelper6.fn727();
      JsonObject var2 = new JsonObject();
      boolean var1 = var10000;
      Iterator var3 = this.list1.iterator();

      while (true) {
         if (var3.hasNext()) {
            EventHelper6 var4 = (EventHelper6)var3.next();

            try {
               var6 = var2;
               if (!var1) {
                  break;
               }

               var2.add(var4.fn723(), var4.fn145());
               if (var1) {
                  continue;
               }
            } catch (RuntimeException var5) {
               throw fn8(var5);
            }
         }

         var6 = var2;
         break;
      }

      return var6;
   }

   @Override
   public void fn1(JsonElement param1) {
      if (!param1.isJsonObject()) {
         return;
      }
      JsonObject var3 = param1.getAsJsonObject();
      for (EventHelper6<?> var5 : this.list1) {
         try {
            if (var3.has(var5.fn723())) {
               var5.fn1(var3.get(var5.fn723()));
            }
         } catch (RuntimeException var6) {
         }
      }
   }

   private static RuntimeException fn8(RuntimeException var0) {
      return var0;
   }
}
