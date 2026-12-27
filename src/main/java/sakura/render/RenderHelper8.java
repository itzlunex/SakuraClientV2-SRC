package sakura.render;

import net.minecraft.class_243;

public final class RenderHelper8 {
   public final RenderRecord2 field1;
   public class_243 mcObj1;
   public class_243 mcObj2;
   public class_243 mcObj3;
   public final long longVal1;
   public final double doubleVal1;
   public final int intVal1;
   public long longVal2;

   public RenderHelper8(RenderRecord2 var1, class_243 var2, class_243 var3, class_243 var4, long var5, double var7, int var9, double var10) {
      this.field1 = var1;
      this.mcObj1 = var2;
      this.mcObj2 = var3;
      this.mcObj3 = var4;
      this.longVal1 = var5;
      this.doubleVal1 = var7;
      this.intVal1 = var9;
      this.longVal2 = var5 + (long)(var10 * 1.0E9);
   }
}
