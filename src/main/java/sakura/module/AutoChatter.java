package sakura.module;

import sakura.core.Category;
import sakura.core.CoreHelper28;
import sakura.core.CoreHelper91;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.EventHelper5;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;

public class AutoChatter extends Module {
   private static AutoChatter field1;
   private final EventHelper2 field2 = this.fn1(new EventHelper2("On Hit", true));
   private final EventHelper3 field3 = this.fn1(
      new EventHelper3("Message", "Nice hit!", "Nice hit!", "Too easy.", "Sakura diff.", "Sit down.", "Get combo'd.", "Custom")
   );
   private final NumberSetting field4 = this.fn1(new NumberSetting("Cooldown", 350.0, 0.0, 5000.0, 50.0, "ms"));
   private final CoreHelper28 field5 = this.fn1(new CoreHelper28("Custom Message Value", "Nice hit!"));

   public AutoChatter() {
      super("Auto Chatter", "Send a selected or custom chat message when you hit another player", Category.field6, SubCategory.field19);
      this.fn1(new EventHelper5("Edit Custom Message", new CoreHelper91()));
      field1 = this;
   }

   public static AutoChatter fn264() {
      return field1;
   }

   public boolean fn265() {
      return this.field2.fn705();
   }

   public String fn266() {
      Module[] var1;
      String var6;
      label33: {
         Module[] var10000 = Category.fn120();
         Object var2 = this.field3.fn724();
         var1 = var10000;
         var6 = (String)var2;
         if (var1 != null) {
            if (var2 == null) {
               var6 = "Nice hit!";
               break label33;
            }

            var6 = (String)var2;
         }

         var6 = var6.toString();
      }

      String var3 = var6;
      var6 = "Custom";
      if (var1 != null) {
         if ("Custom".equalsIgnoreCase(var3)) {
            Object var4 = this.field5.fn724();
            var6 = (String)var4;
            if (var1 != null) {
               if (var4 == null) {
                  return "Nice hit!";
               }

               var6 = (String)var4;
            }

            return var6.toString();
         }

         var6 = var3;
      }

      return var6;
   }

   public static void fn26(String var0) {
      Module[] var10000 = Category.fn120();
      AutoChatter var2 = field1;
      Module[] var1 = var10000;
      if (var2 != null) {
         String var4 = var0;
         if (var1 != null) {
            if (var0 == null) {
               return;
            }

            var4 = var0.replace('\n', ' ').replace('\r', ' ').trim();
         }

         String var3;
         label36: {
            var3 = var4;
            String var5 = var3;
            if (var1 != null) {
               if (var3.length() <= 240) {
                  break label36;
               }

               var5 = var3;
            }

            int var10002 = ((Character.isHighSurrogate(var3.charAt(239))) ? 1 : 0);
            if (var1 != null) {
               var10002 = var10002 != 0 ? 239 : 240;
            }

            var3 = var5.substring(0, var10002);
         }

         var2.field5.fn4(var3);
      }
   }

   public long fn267() {
      return Math.max(0L, (long)Math.round(this.field4.fn718()));
   }

   public boolean fn268() {
      return this.fn273();
   }
}
