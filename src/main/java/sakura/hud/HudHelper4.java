package sakura.hud;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.Strictness;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.StringReader;
import java.math.BigDecimal;
import java.util.HashSet;

public final class HudHelper4 {
   public static JsonObject fn3(String var0) throws IOException {
      int var1 = SafeFileStore.fn14();

      try {
         JsonReader var2 = new JsonReader(new StringReader(var0));

         JsonObject var3;
         try {
            JsonElement var10000;
            label39: {
               var2.setStrictness(Strictness.STRICT);
               JsonElement var4 = fn1(var2, 0, new int[1]);
               if (var2.peek() == JsonToken.END_DOCUMENT) {
                  var10000 = var4;
                  if (var1 != 0) {
                     break label39;
                  }

                  if (var4.isJsonObject()) {
                     var10000 = var4;
                     break label39;
                  }
               }

               throw new IOException("Expected one JSON object");
            }

            var3 = var10000.getAsJsonObject();
         } catch (Throwable var7) {
            try {
               var2.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }

            throw var7;
         }

         var2.close();
         return var3;
      } catch (NumberFormatException | IllegalStateException var8) {
         throw new IOException("Invalid strict JSON", var8);
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static JsonElement fn1(JsonReader var0, int var1, int[] var2) throws IOException {
      JsonArray var11 = null;
      int var3;
      int var10000;
      label115: {
         var3 = SafeFileStore.fn14();
         var10000 = var1;
         int var10001 = 16;
         if (var3 == 0) {
            if (var1 > 16) {
               throw new IOException("JSON complexity limit exceeded");
            }

            var10000 = ++var2[0];
            if (var3 != 0) {
               break label115;
            }

            var10001 = 100000;
         }

         if (var10000 > var10001) {
            throw new IOException("JSON complexity limit exceeded");
         }

         var10000 = switch (var0.peek()) { case BEGIN_OBJECT -> 1; case BEGIN_ARRAY -> 2; case STRING -> 3; case NUMBER -> 4; case BOOLEAN -> 5; case NULL -> 6; default -> 0; };
      }

      switch (var10000) {
         case 1:
            var0.beginObject();
            JsonObject var4 = new JsonObject();
            HashSet var5 = new HashSet();

            while (true) {
               if (var0.hasNext()) {
                  String var10 = var0.nextName();
                  if (var3 != 0) {
                     break;
                  }

                  var10000 = var10.length();
                  if (var3 == 0) {
                     if (var10000 > 256) {
                        throw new IOException("Duplicate or oversized JSON key");
                     }

                     var10000 = ((var5.add(var10)) ? 1 : 0);
                  }

                  if (var10000 == 0) {
                     throw new IOException("Duplicate or oversized JSON key");
                  }

                  var4.add(var10, fn1(var0, var1 + 1, var2));
                  if (var3 == 0) {
                     continue;
                  }
               }

               var0.endObject();
               break;
            }

            return var4;
         case 2:
            var0.beginArray();
            JsonArray var6 = new JsonArray();

            while (true) {
               if (var0.hasNext()) {
                  var11 = var6;
                  if (var3 != 0) {
                     break;
                  }

                  if (var3 == 0) {
                     if (var6.size() >= 1024) {
                        throw new IOException("JSON array limit exceeded");
                     }

                     var11 = var6;
                  }

                  var11.add(fn1(var0, var1 + 1, var2));
                  if (var3 == 0) {
                     continue;
                  }
               }

               var0.endArray();
               var11 = var6;
               break;
            }

            return var11;
         case 3:
            String var7 = var0.nextString();
            if (var7.length() > 8192) {
               throw new IOException("JSON string limit exceeded");
            }

            return new JsonPrimitive(var7);
         case 4:
            String var8 = var0.nextString();
            if (var8.length() > 128) {
               throw new IOException("JSON number limit exceeded");
            } else {
               BigDecimal var9 = new BigDecimal(var8);
               if (!Double.isFinite(var9.doubleValue())) {
                  throw new IOException("Nonfinite JSON number");
               }

               return new JsonPrimitive(var9);
            }
         case 5:
            return new JsonPrimitive(var0.nextBoolean());
         case 6:
            var0.nextNull();
            return JsonNull.INSTANCE;
         default:
            throw new IOException("Invalid JSON token");
      }
   }

   private static Throwable fn2(Throwable var0) {
      return var0;
   }
}
