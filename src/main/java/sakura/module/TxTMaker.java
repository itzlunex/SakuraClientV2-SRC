package sakura.module;

import sakura.core.Category;
import sakura.net.SubCategory;

public final class TxTMaker extends Module {
   public TxTMaker() {
      super("TxT Maker", "Edit, preview and share block textures", Category.field5, SubCategory.field16);
   }

   @Override
   public boolean fn78() {
      return false;
   }
}
