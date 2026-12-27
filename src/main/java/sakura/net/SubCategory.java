package sakura.net;

public enum SubCategory {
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
   field18,
   field19,
   field20,
   field21,
   field22,
   field23,
   field24,
   field25,
   field26,
   field27,
   field28,
   field29,
   field30,
   field31,
   field32,
   field33,
   field34,
   field35,
   field36,
   field37,
   field38,
   field39,
   field40,
   field41;

   public static final int intVal1 = 8;
   public static final int intVal2 = 5;
   private static int[] arr1;

   public float fn634() {
      return this.ordinal() % 8 / 8.0F + 9.765625E-4F;
   }

   public float fn635() {
      return this.ordinal() / 8 / 5.0F + 0.0015625F;
   }

   public float fn636() {
      return (this.ordinal() % 8 + 1) / 8.0F - 9.765625E-4F;
   }

   public float fn637() {
      return (this.ordinal() / 8 + 1) / 5.0F - 0.0015625F;
   }

   public static void fn3(int[] var0) {
      arr1 = var0;
   }

   public static int[] fn639() {
      return arr1;
   }
}
