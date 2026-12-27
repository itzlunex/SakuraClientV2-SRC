package sakura.util;

import java.net.http.HttpClient;
import java.time.Duration;

public class UtilHelper8 {
   public static final HttpClient field1;

   private UtilHelper8() {
   }

   static {
      long var2 = 5679923712353618619L;
      long var10002 = 5679923712353618623L ^ var2;
      byte var10001 = -1;
      long var0 = var10002;
      field1 = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(var0)).build();
   }
}
