package sakura.module;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_310;
import net.minecraft.class_332;
import sakura.core.Category;
import sakura.event.EventHelper6;
import sakura.math.SakuraBootstrap;
import sakura.net.SubCategory;
import sakura.util.UtilHelper5;

public abstract class Module {
   public static final class_310 mcObj1;
   private final String str1;
   private final String str2;
   private final Category field1;
   private final SubCategory field2;
   private final List<EventHelper6<?>> list1 = new ArrayList<>();
   private boolean flag1;
   private int intVal1 = -1;
   private boolean flag2;
   public final UtilHelper5 field3 = new UtilHelper5(0.0F, 14.0F);
   public final UtilHelper5 field4 = new UtilHelper5(0.0F, 12.0F);
   private static int[] arr1;
   private static final String str3;

   public Module(String var1, String var2, Category var3, SubCategory var4) {
      this.str1 = var1;
      this.str2 = var2;
      this.field1 = var3;
      this.field2 = var4;
   }

   public <S extends EventHelper6<?>> S fn1(S var1) {
      this.list1.add(var1);
      return (S)var1;
   }

   public String fn269() {
      return this.str1;
   }

   public String fn270() {
      return this.str2;
   }

   public Category fn144() {
      return this.field1;
   }

   public SubCategory fn271() {
      return this.field2;
   }

   public List<EventHelper6<?>> fn272() {
      return this.list1;
   }

   public boolean fn78() {
      return true;
   }

   public boolean fn127() {
      return this.fn78();
   }

   public boolean fn273() {
      return this.flag1;
   }

   public void fn274() {
      Module[] var1 = Category.fn120();

      Module var10000;
      boolean var10001;
      label22: {
         label21: {
            try {
               var10000 = this;
               var10001 = this.flag1;
               if (var1 == null) {
                  break label22;
               }

               if (!this.flag1) {
                  break label21;
               }
            } catch (RuntimeException var2) {
               throw fn3(var2);
            }

            var10001 = false;
            break label22;
         }

         var10001 = true;
      }

      var10000.fn1(var10001, true);
   }

   public void fn1(boolean param1, boolean param2) {
      if (!this.fn78() || this.flag1 == param1) {
         return;
      }
      this.flag1 = param1;
      try {
         if (param1) {
            this.fn73();
         } else {
            this.fn76();
         }
      } catch (RuntimeException var4) {
         if (param1) {
            this.flag1 = false;
            try {
               this.fn76();
            } catch (RuntimeException var5) {
               var4.addSuppressed(var5);
            }
         }
         SakuraBootstrap.field1.error(str3, this.str1, var4);
      }
      SakuraBootstrap.fn628();
      if (param2) {
         SakuraBootstrap.fn16(this);
      }
   }

   public int fn275() {
      return this.intVal1;
   }

   public void fn24(int var1) {
      this.intVal1 = var1;
      SakuraBootstrap.fn628();
   }

   public boolean fn276() {
      return this.flag2;
   }

   public void fn7(boolean var1) {
      this.flag2 = var1;
      SakuraBootstrap.fn628();
   }

   public String fn84() {
      return null;
   }

   public void fn126() {
      Module[] var10000 = Category.fn120();
      Iterator var2 = this.list1.iterator();
      Module[] var1 = var10000;

      while (true) {
         if (var2.hasNext()) {
            EventHelper6 var3 = (EventHelper6)var2.next();

            try {
               var3.fn704();
               if (var1 == null) {
                  break;
               }

               if (var1 != null) {
                  continue;
               }
            } catch (RuntimeException var4) {
               throw fn3(var4);
            }
         }

         this.intVal1 = -1;
         this.flag2 = false;
         SakuraBootstrap.fn628();
         break;
      }
   }

   public void fn73() {
   }

   public void fn76() {
   }

   public void fn75() {
   }

   public void fn1(WorldRenderContext var1, float var2) {
   }

   public void fn1(class_332 var1, float var2) {
   }

   public void fn3(class_1297 var1) {
   }

   public void fn20(int var1) {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      if (fn277() == null) {
         fn2(new int[4]);
      }

      char[] c = "&0Fn\u0002R\u001c\f%Sm\u0019\u001c\u000fC/[e\u0005\u001e\rC9I".toCharArray();
      int[] k = {80, 113, 7, 50, 67, 65, 91};
      for (int i = 0; i < c.length; i++) {
         c[i] = (char)(c[i] ^ 51 ^ k[i % 7]);
      }
      str3 = new String(c).intern();
      mcObj1 = class_310.method_1551();
   }

   public static void fn2(int[] var0) {
      arr1 = var0;
   }

   public static int[] fn277() {
      return arr1;
   }

   private static RuntimeException fn3(RuntimeException var0) {
      return var0;
   }
}
