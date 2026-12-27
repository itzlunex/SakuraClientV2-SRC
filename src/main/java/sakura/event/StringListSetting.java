package sakura.event;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class StringListSetting extends EventHelper6<Set<String>> {
   private final List<String> list1;

   public StringListSetting(String var1, List<String> var2, String... var3) {
      super(var1, new LinkedHashSet<>(List.of(var3)));
      this.list1 = var2;
   }

   public List<String> fn315() {
      return this.list1;
   }

   public boolean fn96(String var1) {
      return this.field1.contains(var1);
   }

   public void fn97(String var1) {
      boolean var10000 = EventHelper6.fn727();
      LinkedHashSet var3 = new LinkedHashSet<>(this.field1);
      boolean var2 = var10000;
      if (var2) {
         if (!var3.remove(var1)) {
            var3.add(var1);
         }

         this.fn4(var3);
      }
   }

   public List<String> fn702() {
      boolean var10000 = EventHelper6.fn727();
      ArrayList var2 = new ArrayList();
      Iterator var3 = this.list1.iterator();
      boolean var1 = var10000;

      while (var3.hasNext()) {
         String var4 = (String)var3.next();
         if (var1 && this.field1.contains(var4)) {
            var2.add(var4);
         }

         if (!var1) {
            break;
         }
      }

      return var2;
   }

   public String fn703() {
      int var10000 = ((EventHelper6.fn727()) ? 1 : 0);
      int var2 = this.field1.size();
      boolean var1 = (var10000 != 0);
      var10000 = var2;
      if (var1) {
         if (var2 == 0) {
            return "None";
         }

         var10000 = var2;
      }

      if (var1) {
         if (var10000 == 1) {
            return this.field1.iterator().next();
         }

         var10000 = var2;
      }

      return var10000 + " selected";
   }

   @Override
   public void fn704() {
      this.field1 = new LinkedHashSet<>(this.field2);
   }

   @Override
   public JsonElement fn145() {
      JsonArray var5 = null;
      JsonArray var2 = new JsonArray();
      boolean var10000 = EventHelper6.fn728();
      Iterator var3 = this.fn702().iterator();
      boolean var1 = var10000;

      while (true) {
         if (var3.hasNext()) {
            String var4 = (String)var3.next();
            var5 = var2;
            if (var1) {
               break;
            }

            var2.add(var4);
            if (!var1) {
               continue;
            }
         }

         var5 = var2;
         break;
      }

      return var5;
   }

   @Override
   public void fn1(JsonElement var1) {
      boolean var2 = EventHelper6.fn727();
      if (var1.isJsonArray()) {
         LinkedHashSet var3 = new LinkedHashSet();
         Iterator var4 = var1.getAsJsonArray().iterator();

         StringListSetting var9;
         label47: {
            label46:
            while (true) {
               boolean var10000 = var4.hasNext();

               label44:
               while (true) {
                  if (!var10000) {
                     break label46;
                  }

                  JsonElement var5 = (JsonElement)var4.next();
                  String var6 = var5.getAsString();
                  var9 = this;
                  if (!var2) {
                     break label47;
                  }

                  for (String var8 : this.list1) {
                     var10000 = var8.equalsIgnoreCase(var6);
                     if (!var2) {
                        continue label44;
                     }

                     if (var2 && var10000) {
                        var3.add(var8);
                     }

                     if (!var2) {
                        break;
                     }
                  }

                  if (!var2) {
                     break label46;
                  }
                  break;
               }
            }

            var9 = this;
         }

         var9.field1 = var3;
      }
   }
}
