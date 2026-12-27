package sakura.net;

public enum NetEnum2 {
   field1,
   field2,
   field3,
   field4,
   field5,
   field6,
   field7,
   field8,
   field9,
   field10,
   field11,
   field12,
   field13,
   field14,
   field15,
   field16,
   field17,
   field18;

   private static final int intVal1 = 4;
   private static final int intVal2 = 5;
   private static final float floatVal1 = 0.0014648438F;
   private static final float floatVal2 = 0.001171875F;

   public float fn640() {
      return this.ordinal() % 4 / 4.0F + 0.0014648438F;
   }

   public float fn641() {
      return this.ordinal() / 4 / 5.0F + 0.001171875F;
   }

   public float fn642() {
      return (this.ordinal() % 4 + 1) / 4.0F - 0.0014648438F;
   }

   public float fn643() {
      return (this.ordinal() / 4 + 1) / 5.0F - 0.001171875F;
   }

   // $VF: Could not properly define all variable types!
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
}
