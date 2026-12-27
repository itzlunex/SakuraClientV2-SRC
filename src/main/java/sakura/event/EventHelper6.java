package sakura.event;

import com.google.gson.JsonElement;
import java.util.function.BooleanSupplier;
import sakura.math.SakuraBootstrap;

public abstract class EventHelper6<T> {
   private final String str1;
   public T field1;
   public final T field2;
   private BooleanSupplier field3 = () -> true;
   private static boolean flag1;

   public EventHelper6(String var1, T var2) {
      this.str1 = var1;
      this.field1 = (T)var2;
      this.field2 = (T)var2;
   }

   public String fn723() {
      return this.str1;
   }

   public T fn724() {
      return this.field1;
   }

   public void fn4(T var1) {
      this.field1 = (T)var1;
      SakuraBootstrap.fn628();
   }

   public void fn704() {
      this.field1 = this.field2;
   }

   public boolean fn725() {
      return this.field3.getAsBoolean();
   }

   public EventHelper6<T> fn1(BooleanSupplier var1) {
      this.field3 = var1;
      return this;
   }

   public abstract JsonElement fn145();

   public abstract void fn1(JsonElement var1);

   public static void fn23(boolean var0) {
      flag1 = var0;
   }

   public static boolean fn727() {
      return flag1;
   }

   public static boolean fn728() {
      boolean var0 = fn727();
      return !var0;
   }

   static {
      if (fn728()) {
         fn23(true);
      }
   }
}
