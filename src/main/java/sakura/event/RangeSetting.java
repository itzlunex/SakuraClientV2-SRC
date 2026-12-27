package sakura.event;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.Locale;
import sakura.module.Module;

public class RangeSetting extends EventHelper6<double[]> {
   private final double doubleVal1;
   private final double doubleVal2;
   private final double doubleVal3;
   private final String str1;

   public RangeSetting(String var1, double var2, double var4, double var6, double var8, double var10, String var12) {
      super(var1, new double[]{var2, var4});
      this.doubleVal1 = var6;
      this.doubleVal2 = var8;
      this.doubleVal3 = var10;
      this.str1 = var12;
   }

   public double fn712() {
      return this.doubleVal1;
   }

   public double fn713() {
      return this.doubleVal2;
   }

   public double fn714() {
      return this.field1[0];
   }

   public double fn715() {
      return this.field1[1];
   }

   public double fn716() {
      return this.fn714() + Math.random() * (this.fn715() - this.fn714());
   }

   public void fn34(double var1) {
      boolean var10000 = EventHelper6.fn728();
      double var4 = this.fn36(this.doubleVal1 + (this.doubleVal2 - this.doubleVal1) * Math.max(0.0, Math.min(1.0, var1)));
      boolean var3 = var10000;
      this.fn4(new double[]{Math.min(var4, this.field1[1]), this.field1[1]});
      if (Module.fn277() == null) {
         EventHelper6.fn23(!var3);
      }
   }

   public void fn35(double var1) {
      boolean var10000 = EventHelper6.fn727();
      double var4 = this.fn36(this.doubleVal1 + (this.doubleVal2 - this.doubleVal1) * Math.max(0.0, Math.min(1.0, var1)));
      boolean var3 = var10000;
      this.fn4(new double[]{this.field1[0], Math.max(var4, this.field1[0])});
      if (!var3) {
         Module.fn2(new int[4]);
      }
   }

   private double fn36(double var1) {
      boolean var3 = EventHelper6.fn728();
      double var10000 = var1;
      if (!var3) {
         if (!Double.isFinite(var1)) {
            return this.doubleVal1;
         }

         var10000 = Math.round((var1 - this.doubleVal1) / this.doubleVal3) * this.doubleVal3 + this.doubleVal1;
      }

      double var4 = var10000;
      return Math.round(Math.max(this.doubleVal1, Math.min(this.doubleVal2, var4)) * 1000.0) / 1000.0;
   }

   public String fn717() {
      String var3;
      label17: {
         boolean var1 = EventHelper6.fn728();
         double var4;
         int var10000 = (var4 = this.doubleVal3 - 1.0) == 0.0 ? 0 : (var4 < 0.0 ? -1 : 1);
         if (!var1) {
            if (var10000 >= 0) {
               var3 = "%.0f";
               break label17;
            }

            double var5;
            var10000 = (var5 = this.doubleVal3 - 0.1) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
         }

         var3 = var10000 >= 0 ? "%.1f" : "%.2f";
      }

      String var2 = var3;
      return String.format(Locale.ROOT, var2 + " - " + var2, this.field1[0], this.field1[1]) + this.str1;
   }

   @Override
   public void fn704() {
      this.field1 = (double[])this.field2.clone();
   }

   @Override
   public JsonElement fn145() {
      JsonArray var1 = new JsonArray();
      var1.add(this.field1[0]);
      var1.add(this.field1[1]);
      return var1;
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

      int var7 = ((var10000.isJsonArray()) ? 1 : 0);
      if (!var2) {
         if (var7 == 0) {
            return;
         }

         var7 = var1.getAsJsonArray().size();
      }

      if (!var2) {
         if (var7 != 2) {
            return;
         }

         var7 = ((var1.getAsJsonArray().get(0).isJsonPrimitive()) ? 1 : 0);
      }

      if (!var2) {
         if (var7 == 0) {
            return;
         }

         var7 = ((var1.getAsJsonArray().get(1).isJsonPrimitive()) ? 1 : 0);
      }

      if (var7 != 0) {
         double var3 = this.fn36(var1.getAsJsonArray().get(0).getAsDouble());
         double var5 = this.fn36(var1.getAsJsonArray().get(1).getAsDouble());
         this.field1 = new double[]{Math.min(var3, var5), Math.max(var3, var5)};
      }
   }
}
