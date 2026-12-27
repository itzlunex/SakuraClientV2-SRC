package sakura.config;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1043;
import net.minecraft.class_2960;

public final class ConfigHelper3 {
   public class_2960 mcObj1;
   public class_1043 mcObj2;
   public int intVal1;
   public int intVal2;
   public float floatVal1;
   public float floatVal2;
   public float floatVal3;
   public final Map<Integer, ConfigHelper2> map1 = new HashMap<>();
   public ConfigHelper2 field1;

   public ConfigHelper2 fn61(int var1) {
      String[] var10000 = ConfigHelper1.fn620();
      ConfigHelper2 var3 = this.map1.get(var1);
      String[] var2 = var10000;
      ConfigHelper2 var4 = var3;
      if (var2 != null) {
         var4 = var3 != null ? var3 : this.field1;
      }

      return var4;
   }
}
