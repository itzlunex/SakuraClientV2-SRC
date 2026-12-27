package sakura.module;

import java.util.Random;
import sakura.core.Category;
import sakura.core.CoreHelper35;
import sakura.event.EventHelper2;
import sakura.event.EventHelper3;
import sakura.event.NumberSetting;
import sakura.net.SubCategory;

public class AntiAim extends Module {
   private final EventHelper3 field1 = this.fn1(new EventHelper3("Yaw Mode", "Spin", "Static", "Spin", "Jitter", "Random Jitter"));
   private final EventHelper3 field2 = this.fn1(new EventHelper3("Direction", "Backward", "Backward", "Forward", "Left", "Right", "Custom"));
   private final NumberSetting field3 = this.fn1(new NumberSetting("Custom Yaw", 180.0, -180.0, 180.0, 1.0, "°"));
   private final NumberSetting field4 = this.fn1(new NumberSetting("Speed", 15.0, 1.0, 90.0, 1.0, "°/t"));
   private final NumberSetting field5 = this.fn1(new NumberSetting("Randomness", 0.5, 0.0, 1.0, 0.05));
   private final EventHelper3 field6 = this.fn1(new EventHelper3("Pitch Mode", "None", "None", "Down", "Up", "Jitter"));
   private final EventHelper2 field7 = this.fn1(new EventHelper2("Show in 3rd Person", true));
   private float floatVal1 = 0.0F;
   private float floatVal2 = 0.0F;
   private final Random field8 = new Random();
   private long longVal1 = 0L;
   private static AntiAim field9;

   public AntiAim() {
      super("Anti Aim", "Rotate your character independently of the camera", Category.field6, SubCategory.field19);
      field9 = this;
   }

   public static AntiAim fn318() {
      return field9;
   }

   @Override
   public void fn73() {
      this.floatVal1 = 0.0F;
      this.floatVal2 = 0.0F;
      this.longVal1 = System.currentTimeMillis();
   }

   @Override
   public void fn76() {
   }

   @Override
   public void fn75() {
      int var9 = 0;
      Module[] var1 = Category.fn120();
      AntiAim var10000 = this;
      if (var1 != null) {
         if (!this.fn273()) {
            return;
         }

         var10000 = this;
      }

      float var2;
      float var3;
      var2 = var10000.field4.fn718();
      var3 = this.field5.fn718();
      String var4 = this.field1.fn724();
      int var6 = -1;
      var9 = (byte)((byte)(var4.hashCode()));
      label40:
      if (var1 != null) {
         switch (var9) {
            case 2583650:
               var9 = (byte)((var4.equals("Spin")) ? 1 : 0);
               if (var1 == null) {
                  break label40;
               }

               if (var9 == 0) {
                  break;
               }

               var6 = 0;
               if (var1 != null) {
                  break;
               }
            case -2075869940:
               var9 = (byte)((var4.equals("Jitter")) ? 1 : 0);
               if (var1 == null) {
                  break label40;
               }

               if (var9 == 0) {
                  break;
               }

               var6 = 1;
               if (var1 != null) {
                  break;
               }
            case 1557470953:
               var9 = (byte)((var4.equals("Random Jitter")) ? 1 : 0);
               if (var1 == null) {
                  break label40;
               }

               if (var9 != 0) {
                  var6 = 2;
               }
         }

         var9 = var6;
      }

      switch (var9) {
         case 0:
            this.floatVal1 = (this.floatVal1 + var2) % 360.0F;
            if (var1 != null) {
               break;
            }
         case 1:
            float var7 = var2 * 2.0F;
            float var8 = var3 * (this.field8.nextFloat() * 2.0F - 1.0F) * 180.0F;
            this.floatVal2 = (this.field8.nextBoolean() ? var7 : -var7) + var8;
            if (var1 != null) {
               break;
            }
         case 2:
            this.floatVal2 = (this.field8.nextFloat() * 2.0F - 1.0F) * 180.0F * Math.max(0.1F, var3);
      }
   }

   @Override
   public String fn84() {
      return this.field1.fn724();
   }

   public float fn34(float var1) {
      int var6 = 0;
      Module[] var2 = Category.fn120();
      Object var10000 = this;
      if (var2 != null) {
         if (!this.fn273()) {
            return CoreHelper35.fn30(var1);
         }

         var10000 = this.field1.fn724();
      }

      String var3 = (String)var10000;
      int var5 = -1;
      var6 = (byte)((byte)(var3.hashCode()));
      label55:
      if (var2 != null) {
         switch (var6) {
            case -1808614770:
               var6 = (byte)((var3.equals("Static")) ? 1 : 0);
               if (var2 == null) {
                  break label55;
               }

               if (var6 == 0) {
                  break;
               }

               var5 = 0;
               if (var2 != null) {
                  break;
               }
            case 2583650:
               var6 = (byte)((var3.equals("Spin")) ? 1 : 0);
               if (var2 == null) {
                  break label55;
               }

               if (var6 == 0) {
                  break;
               }

               var5 = 1;
               if (var2 != null) {
                  break;
               }
            case -2075869940:
               var6 = (byte)((var3.equals("Jitter")) ? 1 : 0);
               if (var2 == null) {
                  break label55;
               }

               if (var6 == 0) {
                  break;
               }

               var5 = 2;
               if (var2 != null) {
                  break;
               }
            case 1557470953:
               var6 = (byte)((var3.equals("Random Jitter")) ? 1 : 0);
               if (var2 == null) {
                  break label55;
               }

               if (var6 != 0) {
                  var5 = 3;
               }
         }

         var6 = var5;
      }

      switch (var6) {
         case 0:
            return CoreHelper35.fn30(var1 + this.fn320());
         case 1:
            return CoreHelper35.fn30(var1 + this.floatVal1);
         case 2:
         case 3:
            return CoreHelper35.fn30(var1 + this.floatVal2);
         default:
            return CoreHelper35.fn30(var1);
      }
   }

   public float fn35(float var1) {
      int var7 = 0;
      Module[] var2 = Category.fn120();
      Object var10000 = this;
      if (var2 != null) {
         if (!this.fn273()) {
            return CoreHelper35.fn29(var1);
         }

         var10000 = this.field6.fn724();
      }

      float var4;
      String var3 = (String)var10000;
      var4 = this.field5.fn718();
      int var6 = -1;
      var7 = (byte)((byte)(var3.hashCode()));
      label47:
      if (var2 != null) {
         switch (var7) {
            case 2136258:
               var7 = (byte)((var3.equals("Down")) ? 1 : 0);
               if (var2 == null) {
                  break label47;
               }

               if (var7 == 0) {
                  break;
               }

               var6 = 0;
               if (var2 != null) {
                  break;
               }
            case 2747:
               var7 = (byte)((var3.equals("Up")) ? 1 : 0);
               if (var2 == null) {
                  break label47;
               }

               if (var7 == 0) {
                  break;
               }

               var6 = 1;
               if (var2 != null) {
                  break;
               }
            case -2075869940:
               var7 = (byte)((var3.equals("Jitter")) ? 1 : 0);
               if (var2 == null) {
                  break label47;
               }

               if (var7 != 0) {
                  var6 = 2;
               }
         }

         var7 = var6;
      }

      switch (var7) {
         case 0:
            return CoreHelper35.fn29(90.0F);
         case 1:
            return CoreHelper35.fn29(-90.0F);
         case 2:
            return CoreHelper35.fn29(var1 + (this.field8.nextFloat() * 2.0F - 1.0F) * 90.0F * Math.max(0.1F, var4));
         default:
            return CoreHelper35.fn29(var1);
      }
   }

   public float fn5(float var1, float var2) {
      Module[] var3 = Category.fn120();
      float var10000 = this.fn34(var1);
      AntiAim var10001 = this;
      if (var3 != null) {
         if (!this.field1.fn98("Spin")) {
            return var10000 - 0.0F;
         }

         var10001 = this;
      }

      return var10000 - var10001.field4.fn718() * (1.0F - var2);
   }

   public boolean fn319() {
      Module[] var1 = Category.fn120();
      boolean var10000 = this.fn273();
      if (var1 != null) {
         if (!var10000) {
            return false;
         }

         var10000 = this.field7.fn705();
      }

      return var1 == null ? var10000 : var10000;
   }

   private float fn320() {
      int var5;
      Module[] var10000 = Category.fn120();
      String var2 = this.field2.fn724();
      Module[] var1 = var10000;
      byte var4 = -1;
      var5 = var2.hashCode();
      label49:
      if (var1 != null) {
         switch (var5) {
            case -2108346365:
               var5 = ((var2.equals("Backward")) ? 1 : 0);
               if (var1 == null) {
                  break label49;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 0;
               if (var1 != null) {
                  break;
               }
            case 2364455:
               var5 = ((var2.equals("Left")) ? 1 : 0);
               if (var1 == null) {
                  break label49;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 1;
               if (var1 != null) {
                  break;
               }
            case 78959100:
               var5 = ((var2.equals("Right")) ? 1 : 0);
               if (var1 == null) {
                  break label49;
               }

               if (var5 == 0) {
                  break;
               }

               var4 = 2;
               if (var1 != null) {
                  break;
               }
            case 987507365:
               var5 = ((var2.equals("Forward")) ? 1 : 0);
               if (var1 == null) {
                  break label49;
               }

               if (var5 != 0) {
                  var4 = 3;
               }
         }

         var5 = var4;
      }

      switch (var5) {
         case 0:
            return 180.0F;
         case 1:
            return -90.0F;
         case 2:
            return 90.0F;
         case 3:
            return 0.0F;
         default:
            return this.field3.fn718();
      }
   }
}
