package sakura.ui;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import sakura.hud.HudHelper4;
import sakura.pvp.PvpHelper2;

public final class ConfigCodec {
   public static final int intVal1 = 1048576;
   public static final int intVal2 = 1500000;
   private static final Gson field1 = new Gson();

   private static String fn4(JsonObject var0) throws IOException {
      fn5(var0);
      byte[] var1 = field1.toJson(var0).getBytes(StandardCharsets.UTF_8);
      if (var1.length > 1048576) {
         throw new IOException("Configuration is too large");
      } else {
         ByteArrayOutputStream var2 = new ByteArrayOutputStream();

         try (GZIPOutputStream var3 = new GZIPOutputStream(var2)) {
            var3.write(var1);
         }

         return "SAKURA1:" + Base64.getUrlEncoder().withoutPadding().encodeToString(var2.toByteArray());
      }
   }

   private static JsonObject fn79(String var0) throws IOException {
      String[] var1 = CombatTargetTracker.fn603();
      String var10000 = var0;
      if (var1 != null) {
         if (var0 == null) {
            throw new IOException("Configuration code is too large");
         }

         var10000 = var0;
      }

      String var10001;
      label93: {
         int var11 = var10000.length();
         if (var1 != null) {
            if (var11 > 1500000) {
               throw new IOException("Configuration code is too large");
            }

            var0 = var0.strip();
            var10000 = var0;
            var10001 = "SAKURA1:";
            if (var1 == null) {
               break label93;
            }

            var11 = ((var0.startsWith("SAKURA1:")) ? 1 : 0);
         }

         if (var11 == 0) {
            throw new IOException("Unsupported configuration code version");
         }

         var10000 = var0;
         var10001 = "SAKURA1:";
      }

      String var2 = var10000.substring(var10001.length());
      if (!var2.matches("[A-Za-z0-9_-]+")) {
         throw new IOException("Invalid Base64 URL encoding");
      } else {
         try {
            byte[] var3 = Base64.getUrlDecoder().decode(var2);
            ByteArrayOutputStream var4 = new ByteArrayOutputStream();

            try (GZIPInputStream var5 = new GZIPInputStream(new ByteArrayInputStream(var3))) {
               byte[] var6 = new byte[8192];

               int var7;
               while ((var7 = var5.read(var6)) != -1) {
                  ByteArrayOutputStream var13 = var4;
                  if (var1 == null) {
                     return fn4(var4.toByteArray());
                  }

                  if (var1 != null) {
                     if (var4.size() + var7 > 1048576) {
                        throw new IOException("Decompressed configuration exceeds the limit");
                     }

                     var13 = var4;
                  }

                  var13.write(var6, 0, var7);
                  if (var1 == null) {
                     break;
                  }
               }
            }

            return fn4(var4.toByteArray());
         } catch (IllegalArgumentException var10) {
            throw new IOException("Invalid configuration encoding", var10);
         }
      }
   }

   private static JsonObject fn4(byte[] var0) throws IOException {
      String[] var1 = CombatTargetTracker.fn603();
      if (var0.length > 1048576) {
         throw new IOException("Configuration is too large");
      } else {
         try {
            String var2 = StandardCharsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(var0)).toString();
            fn80(var2);
            JsonObject var3 = HudHelper4.fn3(var2);
            JsonObject var10000 = var3;
            if (var1 != null) {
               if (!var3.isJsonObject()) {
                  throw new IOException("Expected a configuration object");
               }

               var10000 = var3.getAsJsonObject();
            }

            JsonObject var4 = var10000;
            fn5(var4);
            return var4;
         } catch (IllegalStateException | CharacterCodingException | JsonParseException var5) {
            throw new IOException("Invalid configuration JSON", var5);
         }
      }
   }

   private static void fn80(String var0) throws IOException {
      int var2 = 0;
      char var3 = 0;
      byte var4 = 0;
      char[] var5 = var0.toCharArray();
      int var6 = var5.length;
      String[] var10000 = CombatTargetTracker.fn603();
      int var7 = 0;
      String[] var1 = var10000;

      while (var7 < var6) {
         label130: {
            label147: {
               char var8 = var5[var7];
               int var9 = var3;
               if (var1 != null) {
                  if (var3 != 0) {
                     char var10 = (char)var4;
                     if (var1 != null) {
                        if (var4 != 0) {
                           var4 = 0;
                           if (var1 != null) {
                              break label147;
                           }
                        }

                        var10 = var8;
                     }

                     label140: {
                        byte var10001 = 92;
                        if (var1 != null) {
                           if (var10 == '\\') {
                              var4 = 1;
                              if (var1 != null) {
                                 break label147;
                              }
                           }

                           var10 = var8;
                           if (var1 == null) {
                              break label140;
                           }

                           var10001 = 34;
                        }

                        if (var10 != var10001) {
                           break label147;
                        }

                        var10 = 0;
                     }

                     var3 = var10;
                     if (var1 != null) {
                        break label147;
                     }
                  }

                  var9 = var8;
               }

               byte var12 = 34;
               if (var1 != null) {
                  if (var9 == 34) {
                     var3 = 1;
                     if (var1 != null) {
                        break label147;
                     }
                  }

                  var9 = var8;
                  var12 = 123;
               }

               if (var1 != null) {
                  label95:
                  if (var9 != var12) {
                     char var11 = var8;
                     var12 = 91;
                     if (var1 != null) {
                        if (var8 == '[') {
                           break label95;
                        }

                        var11 = var8;
                        var12 = 125;
                     }

                     label84: {
                        if (var1 != null) {
                           if (var11 == var12) {
                              break label84;
                           }

                           var11 = var8;
                           var12 = 93;
                        }

                        if (var11 != var12) {
                           break label147;
                        }
                     }

                     var2--;
                     break label147;
                  }

                  var2++;
                  if (var1 == null) {
                     break label130;
                  }

                  var9 = var2;
                  var12 = 16;
               }

               if (var9 > var12) {
                  throw new IOException("Configuration nesting exceeds the limit");
               }
            }

            var7++;
         }

         if (var1 == null) {
            break;
         }
      }
   }

   public static void fn5(JsonObject var0) throws IOException {
      JsonElement var12 = null;
      JsonObject var14 = null;
      JsonObject var15 = null;
      JsonObject var9 = null;
      String[] var1;
      int var10000;
      var1 = CombatTargetTracker.fn603();
      var10000 = ((var0.has("version")) ? 1 : 0);
      label281:
      if (var1 != null) {
         if (var10000 != 0) {
            var10000 = ((var0.get("version").isJsonPrimitive()) ? 1 : 0);
            if (var1 != null) {
               if (var10000 == 0) {
                  throw new IOException("Unsupported schema version");
               }

               var10000 = ((var0.getAsJsonPrimitive("version").isNumber()) ? 1 : 0);
            }

            if (var1 != null) {
               if (var10000 == 0) {
                  throw new IOException("Unsupported schema version");
               }

               double var17;
               var10000 = (var17 = var0.get("version").getAsDouble() - 1.0) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
            }

            if (var1 == null) {
               break label281;
            }

            if (var10000 != 0) {
               throw new IOException("Unsupported schema version");
            }
         }

         var10000 = ((var0.has("modules")) ? 1 : 0);
      }

      String var10001;
      label289: {
         if (var1 != null) {
            if (var10000 == 0) {
               throw new IOException("Missing modules object");
            }

            var9 = var0;
            var10001 = "modules";
            if (var1 == null) {
               break label289;
            }

            var10000 = ((var0.get("modules").isJsonObject()) ? 1 : 0);
         }

         if (var10000 == 0) {
            throw new IOException("Missing modules object");
         }

         var9 = var0;
         var10001 = "modules";
      }

      JsonObject var2 = var9.getAsJsonObject(var10001);
      JsonObject var10 = var2;
      if (var1 != null) {
         if (var2.size() > 512) {
            throw new IOException("Too many modules");
         }

         var10 = var2;
      }

      Iterator var3 = var10.entrySet().iterator();

      label291: {
         while (true) {
            if (var3.hasNext()) {
               Entry var4 = (Entry)var3.next();
               var10000 = ((String)var4.getKey()).length();
               if (var1 == null) {
                  break;
               }

               label294: {
                  if (var1 != null) {
                     if (var10000 > 128) {
                        throw new IOException("Invalid module record");
                     }

                     var12 = (JsonElement)var4.getValue();
                     if (var1 == null) {
                        break label294;
                     }

                     var10000 = ((var12.isJsonObject()) ? 1 : 0);
                  }

                  if (var10000 == 0) {
                     throw new IOException("Invalid module record");
                  }

                  var12 = (JsonElement)var4.getValue();
               }

               JsonObject var5 = var12.getAsJsonObject();

               label232: {
                  for (String var7 : List.of("enabled", "favourite")) {
                     var10000 = ((var5.has(var7)) ? 1 : 0);
                     if (var1 == null) {
                        break label232;
                     }

                     label297: {
                        if (var1 != null) {
                           if (var10000 == 0) {
                              break label297;
                           }

                           var10000 = ((var5.get(var7).isJsonPrimitive()) ? 1 : 0);
                        }

                        if (var1 != null) {
                           if (var10000 == 0) {
                              throw new IOException("Expected boolean " + var7);
                           }

                           var10000 = ((var5.getAsJsonPrimitive(var7).isBoolean()) ? 1 : 0);
                        }

                        if (var10000 == 0) {
                           throw new IOException("Expected boolean " + var7);
                        }
                     }

                     if (var1 == null) {
                        break;
                     }
                  }

                  var10000 = ((var5.has("key")) ? 1 : 0);
               }

               label215:
               if (var1 != null) {
                  if (var10000 != 0) {
                     JsonElement var8 = var5.get("key");
                     var10000 = ((var8.isJsonPrimitive()) ? 1 : 0);
                     if (var1 != null) {
                        if (var10000 == 0) {
                           throw new IOException("Invalid GLFW key binding");
                        }

                        var10000 = ((var8.getAsJsonPrimitive().isNumber()) ? 1 : 0);
                     }

                     if (var1 != null) {
                        if (var10000 == 0) {
                           throw new IOException("Invalid GLFW key binding");
                        }

                        double var18;
                        var10000 = (var18 = var8.getAsDouble() - var8.getAsInt()) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
                     }

                     if (var1 != null) {
                        if (var10000 != 0) {
                           throw new IOException("Invalid GLFW key binding");
                        }

                        var10000 = ((fn59(var8.getAsInt())) ? 1 : 0);
                     }

                     if (var1 == null) {
                        break label215;
                     }

                     if (var10000 == 0) {
                        throw new IOException("Invalid GLFW key binding");
                     }
                  }

                  var10000 = ((var5.has("settings")) ? 1 : 0);
               }

               label204: {
                  label300: {
                     label202:
                     if (var1 != null) {
                        if (var10000 != 0) {
                           var10000 = ((var5.get("settings").isJsonObject()) ? 1 : 0);
                           if (var1 != null) {
                              if (var10000 == 0) {
                                 throw new IOException("Invalid settings object");
                              }

                              var10000 = var5.getAsJsonObject("settings").size();
                           }

                           if (var1 == null) {
                              break label202;
                           }

                           if (var10000 > 256) {
                              throw new IOException("Invalid settings object");
                           }
                        }

                        var14 = var5;
                        var10001 = "pos";
                        if (var1 == null) {
                           break label300;
                        }

                        var10000 = ((var5.has("pos")) ? 1 : 0);
                     }

                     if (var10000 == 0) {
                        break label204;
                     }

                     var14 = var5;
                     var10001 = "pos";
                  }

                  fn1(var14.get(var10001), 2);
               }

               if (var1 != null) {
                  continue;
               }
            }

            var15 = var0;
            if (var1 == null) {
               break label291;
            }

            var10000 = ((var0.has("window")) ? 1 : 0);
            break;
         }

         if (var10000 != 0) {
            fn1(var0.get("window"), 4);
         }

         var15 = var0;
      }

      fn1(var15, 0, new int[]{0});
   }

   private static void fn1(JsonElement var0, int var1) throws IOException {
      java.util.List var5 = null;
      String[] var2 = CombatTargetTracker.fn603();
      int var10000 = ((var0.isJsonArray()) ? 1 : 0);
      if (var2 != null) {
         if (var10000 == 0) {
            throw new IOException("Invalid position");
         }

         var10000 = var0.getAsJsonArray().size();
      }

      label87: {
         int var10001 = 2;
         if (var2 != null) {
            if (var10000 < 2) {
               throw new IOException("Invalid position");
            }

            com.google.gson.JsonArray var5_arr = var0.getAsJsonArray();
            if (var2 == null) {
               break label87;
            }

            var10000 = var5_arr.size();
            var10001 = var1;
         }

         if (var10000 > var10001) {
            throw new IOException("Invalid position");
         }

         var5 = var0.getAsJsonArray().asList();
      }

      Iterator var3 = var5.iterator();

      while (true) {
         if (var3.hasNext()) {
            JsonElement var4 = (JsonElement)var3.next();
            var10000 = ((var4.isJsonPrimitive()) ? 1 : 0);
            if (var2 != null) {
               if (var10000 == 0) {
                  break;
               }

               var10000 = ((var4.getAsJsonPrimitive().isNumber()) ? 1 : 0);
            }

            if (var2 != null) {
               if (var10000 == 0) {
                  break;
               }

               var10000 = ((Double.isFinite(var4.getAsDouble())) ? 1 : 0);
            }

            if (var2 != null) {
               if (var10000 == 0) {
                  break;
               }

               double var7;
               var10000 = (var7 = Math.abs(var4.getAsDouble()) - 100000.0) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
            }

            if (var10000 > 0) {
               break;
            }

            if (var2 != null) {
               continue;
            }
         }

         return;
      }

      throw new IOException("Invalid position value");
   }

   private static void fn1(JsonElement var0, int var1, int[] var2) throws IOException {
      JsonElement var11 = null;
      String[] var3;
      int var10000;
      label164: {
         var3 = CombatTargetTracker.fn603();
         var10000 = var1;
         int var10001 = 16;
         if (var3 != null) {
            if (var1 > 16) {
               throw new IOException("Configuration complexity exceeds the limit");
            }

            var10000 = ++var2[0];
            if (var3 == null) {
               break label164;
            }

            var10001 = 100000;
         }

         if (var10000 > var10001) {
            throw new IOException("Configuration complexity exceeds the limit");
         }

         var10000 = ((var0.isJsonArray()) ? 1 : 0);
      }

      if (var3 != null) {
         if (var10000 != 0) {
            JsonArray var9 = var0.getAsJsonArray();
            if (var3 != null) {
               if (var9.size() > 1024) {
                  throw new IOException("Array is too large");
               }

               var9 = var0.getAsJsonArray();
            }

            for (JsonElement var5 : var9) {
               fn1(var5, var1 + 1, var2);
               if (var3 == null) {
                  return;
               }

               if (var3 == null) {
                  break;
               }
            }

            if (var3 != null) {
               return;
            }
         }

         var10000 = ((var0.isJsonObject()) ? 1 : 0);
      }

      label169: {
         if (var3 != null) {
            if (var10000 != 0) {
               for (Entry var8 : var0.getAsJsonObject().entrySet()) {
                  if (var3 == null) {
                     return;
                  }

                  String var10 = (String)var8.getKey();
                  if (var3 != null) {
                     if (var10.length() > 256) {
                        throw new IOException("Key is too long");
                     }

                     fn1((JsonElement)var8.getValue(), var1 + 1, var2);
                  }
                  if (var3 == null) {
                     break;
                  }
               }

               if (var3 != null) {
                  return;
               }
            }

            var11 = var0;
            if (var3 == null) {
               break label169;
            }

            var10000 = ((var0.isJsonPrimitive()) ? 1 : 0);
         }

         if (var10000 == 0) {
            return;
         }

         var11 = var0;
      }

      JsonPrimitive var7;
      var7 = var11.getAsJsonPrimitive();
      var10000 = ((var7.isString()) ? 1 : 0);
      label106:
      if (var3 != null) {
         if (var10000 != 0) {
            var10000 = var7.getAsString().length();
            if (var3 == null) {
               break label106;
            }

            if (var10000 > 8192) {
               throw new IOException("Value is too long");
            }
         }

         var10000 = ((var7.isNumber()) ? 1 : 0);
      }

      if (var3 != null) {
         if (var10000 == 0) {
            return;
         }

         var10000 = ((Double.isFinite(var7.getAsDouble())) ? 1 : 0);
      }

      if (var10000 == 0) {
         throw new IOException("Non-finite number");
      }
   }

   private static boolean fn59(int var0) {
      String[] var1 = CombatTargetTracker.fn603();
      int var10000 = var0;
      if (var1 != null) {
         label47:
         if (var0 != -1) {
            var10000 = var0;
            byte var10001 = 32;
            if (var1 != null) {
               if (var0 >= 32) {
                  if (var1 == null) {
                     return (var0 != 0);
                  }

                  if (var0 <= 348) {
                     break label47;
                  }
               }

               var10000 = var0;
               var10001 = -107;
            }

            if (var1 != null) {
               if (var10000 < var10001) {
                  return false;
               }

               var10000 = var0;
               if (var1 == null) {
                  return (var0 != 0);
               }

               var10001 = -100;
            }

            if (var10000 > var10001) {
               return false;
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public static boolean fn81(String var0) {
      return var0.toLowerCase(Locale.ROOT)
         .matches(
            ".*(password|passwd|secret|token|license|api.?key|account|machine.?id|hwid|uuid|session.?id|session.?token|session.?key|webhook|credential).*"
         );
   }

   public static String fn6(JsonObject var0) throws IOException {
      return PvpHelper2.fn1(var0);
   }

   public static JsonObject fn82(String var0) throws IOException {
      return PvpHelper2.fn1(var0);
   }

   public static JsonObject fn5(byte[] var0) throws IOException {
      return fn4(var0);
   }

   public static String fn7(JsonObject var0) throws IOException {
      return fn4(var0);
   }

   public static JsonObject fn83(String var0) throws IOException {
      return fn79(var0);
   }

   private static Throwable fn20(Throwable var0) {
      return var0;
   }
}
