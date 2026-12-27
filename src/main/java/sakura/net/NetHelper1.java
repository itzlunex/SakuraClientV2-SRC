package sakura.net;

public final class NetHelper1 {
   private NetHelper1() {
   }

   public static int fn8(int var0, float var1) {
      return Math.round((var0 >>> 24) * var1) << 24 | var0 & 16777215;
   }
}
