package sakura.render;

import java.util.List;
import sakura.module.Module;
import sakura.util.LyricLine;
import sakura.util.SystemMediaBridge;
import sakura.util.UtilHelper9;

public final class RenderHelper5 {
   public final LyricsRenderEngine field1;
   public List<LyricLine> list1;
   public boolean flag1;
   public boolean flag2;
   public boolean flag3;
   public String str1;
   public String str2;

   public RenderHelper5(LyricsRenderEngine var1) {
      this.field1 = var1;
      this.list1 = List.of();
      this.str1 = "";
      this.str2 = "";
   }

   public long fn671() {
      return this.field1.field3.field2.fn32();
   }

   public void fn672() {
      UtilHelper9 var2 = SystemMediaBridge.fn38();
      Module[] var10000 = LyricsRenderEngine.fn693();
      this.list1 = this.field1.field3.field2.fn31();
      Module[] var1 = var10000;
      this.flag1 = var2.fn54();
      boolean var10001 = this.list1.isEmpty();
      if (var1 == null) {
         var10001 = !var10001;
      }

      this.flag2 = var10001;
      this.flag3 = var2.fn59();
      this.str1 = var2.fn61();
      this.str2 = var2.fn62();
   }
}
