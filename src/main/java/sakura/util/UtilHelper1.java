package sakura.util;

public final class UtilHelper1 {
   private static long longVal1 = System.nanoTime();
   private static float floatVal1 = 0.016666668F;
   private static double doubleVal1;
   private static long longVal2;

   private UtilHelper1() {
   }

   public static void fn16() {
      long var0 = System.nanoTime();
      floatVal1 = Math.min(0.1F, Math.max(1.0E-4F, (float)(var0 - longVal1) / 1.0E9F));
      longVal1 = var0;
      doubleVal1 = doubleVal1 + floatVal1;
      longVal2++;
   }

   public static long fn17() {
      return longVal2;
   }

   public static float fn18() {
      return floatVal1;
   }

   public static double fn19() {
      return doubleVal1;
   }

   public static float fn20() {
      return (float)(doubleVal1 % 100000.0);
   }
}
