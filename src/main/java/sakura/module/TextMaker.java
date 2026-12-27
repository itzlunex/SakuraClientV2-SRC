package sakura.module;

import sakura.core.Category;
import sakura.net.SubCategory;

public final class TextMaker extends Module {
   public TextMaker() {
      super("Text Maker", "Compose, preview and export styled text", Category.field5, SubCategory.field16);
   }

   @Override
   public boolean fn78() {
      return false;
   }
}
