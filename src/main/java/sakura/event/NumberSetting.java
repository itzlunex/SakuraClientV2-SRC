package sakura.event;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.Locale;

public class NumberSetting extends EventHelper6<Double> {
   private final double doubleVal1;
   private final double doubleVal2;
   private final double doubleVal3;
   private final String str1;

   public NumberSetting(String var1, double var2, double var4, double var6, double var8) {
      this(var1, var2, var4, var6, var8, "");
   }

   public NumberSetting(String var1, double var2, double var4, double var6, double var8, String var10) {
      super(var1, var2);
      this.doubleVal1 = var4;
      this.doubleVal2 = var6;
      this.doubleVal3 = var8;
      this.str1 = var10;
   }

   public double fn712() {
      return this.doubleVal1;
   }

   public double fn713() {
      return this.doubleVal2;
   }

   public void fn1(Double var1) {
      Double var10001 = null;
      double var3;
      label20: {
         boolean var2 = EventHelper6.fn728();
         var10001 = var1;
         label19:
         if (!var2) {
            if (var1 != null) {
               var10001 = var1;
               if (var2) {
                  break label19;
               }

               if (!var1.equals(this.field2)) {
                  var3 = this.fn38(var1);
                  break label20;
               }
            }

            var10001 = this.field2;
         }

         var3 = var10001;
      }

      super.fn4(var3);
   }

   public float fn718() {
      return this.field1.floatValue();
   }

   public int fn719() {
      return (int)Math.round(this.field1);
   }

   public void fn37(double var1) {
      var1 = Math.max(0.0, Math.min(1.0, var1));
      this.fn1(this.fn38(this.doubleVal1 + (this.doubleVal2 - this.doubleVal1) * var1));
   }

   public double fn720() {
      return (this.field1 - this.doubleVal1) / (this.doubleVal2 - this.doubleVal1);
   }

   public double fn38(double var1) {
      boolean var3 = EventHelper6.fn728();
      double var10000 = var1;
      if (!var3) {
         if (!Double.isFinite(var1)) {
            return this.field2;
         }

         var10000 = Math.round((var1 - this.doubleVal1) / this.doubleVal3) * this.doubleVal3 + this.doubleVal1;
      }

      double var4 = var10000;
      var4 = Math.max(this.doubleVal1, Math.min(this.doubleVal2, var4));
      return Math.round(var4 * 1000.0) / 1000.0;
   }

   public String fn717() {
      return this.fn39(this.field1) + this.str1;
   }

   public String fn39(double var1) {
      boolean var3 = EventHelper6.fn728();
      double var4;
      int var10000 = (var4 = this.doubleVal3 - 1.0) == 0.0 ? 0 : (var4 < 0.0 ? -1 : 1);
      if (!var3) {
         if (var10000 >= 0) {
            return String.valueOf(Math.round(var1));
         }

         double var5;
         var10000 = (var5 = this.doubleVal3 - 0.1) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
      }

      return var10000 >= 0 ? String.format(Locale.ROOT, "%.1f", var1) : String.format(Locale.ROOT, "%.2f", var1);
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
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      label41: {
         boolean var5 = var10000.isJsonPrimitive();
         if (!var2) {
            if (!var5) {
               return;
            }

            var5 = var1.getAsJsonPrimitive().isNumber();
         }

         if (!var5) {
            return;
         }

         var10000 = var1;
      }

      double var3 = var10000.getAsDouble();
      double var10001 = var3;
      if (!var2) {
         var10001 = Double.compare(var3, this.field2) == 0 ? this.field2 : this.fn38(var3);
      }

      this.field1 = var10001;
   }
}
