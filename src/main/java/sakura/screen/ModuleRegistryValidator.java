package sakura.screen;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import sakura.core.CoreHelper28;
import sakura.event.ColorSetting;
import sakura.event.EventHelper1;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.EventHelper4;
import sakura.event.EventHelper5;
import sakura.event.EventHelper6;
import sakura.event.NumberSetting;
import sakura.event.RangeSetting;
import sakura.event.StringListSetting;
import sakura.math.SakuraBootstrap;
import sakura.module.Module;

public final class ModuleRegistryValidator {
   public static void fn1(List<List<Module>> var0, List<Module> var1) {
      int var10000 = ClassicClickGuiScreen.fn366();
      Set var3 = Collections.newSetFromMap(new IdentityHashMap());
      int var2 = var10000;
      int var4 = 0;
      Iterator var5 = var0.iterator();

      label60:
      while (true) {
         int var11 = ((var5.hasNext()) ? 1 : 0);

         label57:
         while (var11 != 0) {
            List var6 = (List)var5.next();
            if (var2 == 0) {
               throw new AssertionError("Registry mismatch");
            }

            label54:
            for (Module var8 : (Iterable<Module>)var6) {
               var11 = ((var3.add(var8)) ? 1 : 0);
               if (var2 == 0) {
                  continue label57;
               }

               if (var11 == 0) {
                  throw new AssertionError("Duplicate module " + var8.fn269());
               }

               Iterator var9 = var8.fn272().iterator();

               while (true) {
                  if (var9.hasNext()) {
                     EventHelper6 var10 = (EventHelper6)var9.next();
                     var4 += fn6(var10);
                     if (var2 == 0) {
                        break;
                     }

                     if (var2 != 0) {
                        continue;
                     }
                  }

                  if (var2 == 0) {
                     break label54;
                  }
                  break;
               }
            }

            if (var2 != 0) {
               continue label60;
            }
            break;
         }

         var11 = var3.size();
         if (var2 != 0) {
            if (var11 != var1.size()) {
               break;
            }

            var11 = ((var3.containsAll(var1)) ? 1 : 0);
         }

         if (var11 != 0) {
            SakuraBootstrap.field1
               .info("Glass registry checked {} modules, {} settings, groups {}", new Object[]{var3.size(), var4, var0.stream().map(List::size).toList()});
            return;
         }
         break;
      }

      throw new AssertionError("Registry mismatch");
   }

   private static int fn6(EventHelper6<?> var0) {
      int var10000 = ClassicClickGuiScreen.fn365();
      int var2 = 1;
      int var1 = var10000;
      byte var6 = (byte)((var0 instanceof EventHelper4) ? 1 : 0);
      if (var1 == 0) {
         if (var6 != 0) {
            EventHelper4 var3 = (EventHelper4)var0;

            for (EventHelper6 var5 : var3.fn709()) {
               var2 += fn6(var5);
               if (var1 != 0) {
                  return var2;
               }

               if (var1 != 0) {
                  break;
               }
            }

            if (var1 == 0) {
               return var2;
            }
         }

         var6 = (byte)((var0 instanceof NumberSetting) ? 1 : 0);
      }

      if (var1 != 0) {
         return var6;
      } else {
         if (var6 == 0) {
            var6 = (byte)((var0 instanceof EventHelper2) ? 1 : 0);
            if (var1 != 0) {
               return var6;
            }

            if (var6 == 0) {
               var6 = (byte)((var0 instanceof EventHelper3) ? 1 : 0);
               if (var1 != 0) {
                  return var6;
               }

               if (var6 == 0) {
                  var6 = (byte)((var0 instanceof StringListSetting) ? 1 : 0);
                  if (var1 != 0) {
                     return var6;
                  }

                  if (var6 == 0) {
                     var6 = (byte)((var0 instanceof RangeSetting) ? 1 : 0);
                     if (var1 != 0) {
                        return var6;
                     }

                     if (var6 == 0) {
                        var6 = (byte)((var0 instanceof ColorSetting) ? 1 : 0);
                        if (var1 != 0) {
                           return var6;
                        }

                        if (var6 == 0) {
                           var6 = (byte)((var0 instanceof EventHelper1) ? 1 : 0);
                           if (var1 != 0) {
                              return var6;
                           }

                           if (var6 == 0) {
                              var6 = (byte)((var0 instanceof CoreHelper28) ? 1 : 0);
                              if (var1 != 0) {
                                 return var6;
                              }

                              if (var6 == 0) {
                                 var6 = (byte)((var0 instanceof EventHelper5) ? 1 : 0);
                                 if (var1 != 0) {
                                    return var6;
                                 }

                                 if (var6 == 0) {
                                    throw new AssertionError(var0.getClass());
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         return var2;
      }
   }
}
