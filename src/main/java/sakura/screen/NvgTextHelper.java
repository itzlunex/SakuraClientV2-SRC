package sakura.screen;

import org.lwjgl.nanovg.NVGColor;
import org.lwjgl.nanovg.NVGPaint;
import org.lwjgl.nanovg.NanoVG;

public final class NvgTextHelper {
   private final NVGColor field1 = NVGColor.create();
   private final NVGColor field2 = NVGColor.create();
   private final NVGPaint field3 = NVGPaint.create();
   public long longVal1;
   public boolean flag1;

   private static NVGColor fn1(NVGColor var0, int var1) {
      return var0.r((var1 >> 16 & 0xFF) / 255.0F).g((var1 >> 8 & 0xFF) / 255.0F).b((var1 & 0xFF) / 255.0F).a((var1 >>> 24) / 255.0F);
   }

   public void fn1(float var1, float var2, float var3, float var4, float var5, int var6) {
      int var7 = ClassicClickGuiScreen.fn366();
      float var8;
      int var10000 = (var8 = var3 - 0.0F) == 0.0F ? 0 : (var8 < 0.0F ? -1 : 1);
      if (var7 != 0) {
         if (var10000 <= 0) {
            return;
         }

         float var9;
         var10000 = (var9 = var4 - 0.0F) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
      }

      if (var10000 > 0) {
         NanoVG.nvgBeginPath(this.longVal1);
         NanoVG.nvgRoundedRect(this.longVal1, var1, var2, var3, var4, var5);
         NanoVG.nvgFillColor(this.longVal1, fn1(this.field1, var6));
         NanoVG.nvgFill(this.longVal1);
      }
   }

   public void fn1(float var1, float var2, float var3, float var4, int var5, int var6, boolean var7) {
      int var10000 = ClassicClickGuiScreen.fn366();
      NanoVG.nvgBeginPath(this.longVal1);
      int var8 = var10000;
      long var9 = this.longVal1;
      float var10001 = var1;
      float var10002 = var2;
      float var10003 = var3;
      float var10004 = var4;
      if (var8 != 0) {
         NanoVG.nvgRect(this.longVal1, var1, var2, var3, var4);
         var9 = this.longVal1;
         var10001 = var1;
         var10002 = var2;
         var10003 = var1;
         var10004 = var7 ? 0.0F : var3;
      }

      NanoVG.nvgLinearGradient(
         var9, var10001, var10002, var10003 + var10004, var2 + (var7 ? var4 : 0.0F), fn1(this.field1, var5), fn1(this.field2, var6), this.field3
      );
      NanoVG.nvgFillPaint(this.longVal1, this.field3);
      NanoVG.nvgFill(this.longVal1);
   }

   public void fn1(float var1, float var2, String var3, float var4, int var5, float var6, boolean var7) {
      NvgTextHelper var12 = null;
      int var10000 = ClassicClickGuiScreen.fn366();
      int var9 = 0;
      int var8 = var10000;

      while (true) {
         if (var9 < var3.length()) {
            var10000 = var3.charAt(var9);
            if (var8 == 0) {
               break;
            }

            if (var10000 >= 1024) {
               NvgTextureHelper.fn1(this.longVal1, var3, "Dialog", var4 * 1.16F, var1, var2, var6, var5, (var7 ));
               return;
            }

            var9++;
            if (var8 != 0) {
               continue;
            }
         }

         NanoVG.nvgFontFace(this.longVal1, var4 >= 12.0F ? "medium" : "body");
         NanoVG.nvgFontSize(this.longVal1, var4 * 1.16F);
         int var10002 = ((var7) ? 1 : 0);
         if (var8 != 0) {
            var10002 = var7 ? 4 : 1;
         }

         NanoVG.nvgTextAlign(this.longVal1, 16 | var10002);
         NanoVG.nvgFillColor(this.longVal1, fn1(this.field1, var5));
         float var13;
         var10000 = (var13 = NanoVG.nvgTextBounds(this.longVal1, 0.0F, 0.0F, var3, (float[])null) - var6) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1);
         break;
      }

      label78: {
         label62:
         if (var8 != 0) {
            if (var10000 > 0) {
               var9 = var3.length();

               while (var9 > 0) {
                  float var14;
                  var10000 = (var14 = NanoVG.nvgTextBounds(this.longVal1, 0.0F, 0.0F, var3.substring(0, var9) + "…", (float[])null) - var6) == 0.0F
                     ? 0
                     : (var14 < 0.0F ? -1 : 1);
                  if (var8 == 0) {
                     break label62;
                  }

                  if (var8 != 0) {
                     if (var10000 <= 0) {
                        break;
                     }

                     var10000 = var3.offsetByCodePoints(var9, -1);
                  }

                  var9 = var10000;
                  if (var8 == 0) {
                     break;
                  }
               }

               var3 = var3.substring(0, var9) + "…";
            }

            var12 = this;
            if (var8 == 0) {
               break label78;
            }

            var10000 = ((this.flag1) ? 1 : 0);
         }

         if (var10000 != 0) {
            NanoVG.nvgFillColor(this.longVal1, fn1(this.field1, -654311424));
            NanoVG.nvgFontBlur(this.longVal1, 1.5F);
            NanoVG.nvgText(this.longVal1, var1, var2 + 0.6F, var3);
            NanoVG.nvgFontBlur(this.longVal1, 0.0F);
            NanoVG.nvgFillColor(this.longVal1, fn1(this.field1, var5));
         }

         var12 = this;
      }

      NanoVG.nvgText(var12.longVal1, var1, var2, var3);
   }

   public void fn1(float var1, float var2, int var3, boolean var4) {
      float var5 = var4 ? -1.5F : 1.5F;
      NanoVG.nvgSave(this.longVal1);
      NanoVG.nvgStrokeWidth(this.longVal1, 1.4F);
      NanoVG.nvgLineCap(this.longVal1, 1);
      NanoVG.nvgLineJoin(this.longVal1, 1);
      NanoVG.nvgStrokeColor(this.longVal1, fn1(this.field1, var3));
      NanoVG.nvgBeginPath(this.longVal1);
      this.fn12(var1 - 3.0F, var2 - var5);
      this.fn13(var1, var2 + var5);
      this.fn13(var1 + 3.0F, var2 - var5);
      NanoVG.nvgStroke(this.longVal1);
      NanoVG.nvgRestore(this.longVal1);
   }

   public void fn1(int var1, float var2, float var3, float var4, int var5) {
      int var10000 = ClassicClickGuiScreen.fn365();
      NanoVG.nvgSave(this.longVal1);
      NanoVG.nvgTranslate(this.longVal1, var2 - var4 / 2.0F, var3 - var4 / 2.0F);
      int var6 = var10000;
      NanoVG.nvgScale(this.longVal1, var4 / 18.0F, var4 / 18.0F);
      NanoVG.nvgStrokeWidth(this.longVal1, 1.6F);
      NanoVG.nvgLineCap(this.longVal1, 1);
      NanoVG.nvgLineJoin(this.longVal1, 1);
      NanoVG.nvgStrokeColor(this.longVal1, fn1(this.field1, var5));
      NanoVG.nvgBeginPath(this.longVal1);
      if (var6 == 0) {
         switch (var1) {
            case 0:
               this.fn434();
               if (var6 == 0) {
                  break;
               }
            case 1:
               this.fn435();
               if (var6 == 0) {
                  break;
               }
            case 2:
               this.fn436();
               if (var6 == 0) {
                  break;
               }
            case 3:
               this.fn437();
               if (var6 == 0) {
                  break;
               }
            case 4:
               this.fn438();
               if (var6 == 0) {
                  break;
               }
            case 5:
               this.fn439();
         }

         NanoVG.nvgStroke(this.longVal1);
         NanoVG.nvgRestore(this.longVal1);
      }
   }

   private void fn12(float var1, float var2) {
      NanoVG.nvgMoveTo(this.longVal1, var1, var2);
   }

   private void fn13(float var1, float var2) {
      NanoVG.nvgLineTo(this.longVal1, var1, var2);
   }

   private void fn434() {
      this.fn12(16.0F, 16.0F);
      this.fn13(2.0F, 2.0F);
      this.fn13(5.0F, 2.0F);
      this.fn13(12.0F, 9.0F);
      this.fn12(10.0F, 15.0F);
      this.fn13(15.0F, 10.0F);
      this.fn12(2.0F, 16.0F);
      this.fn13(7.0F, 11.0F);
      this.fn12(3.0F, 10.0F);
      this.fn13(8.0F, 15.0F);
      this.fn12(11.0F, 5.0F);
      this.fn13(14.0F, 2.0F);
      this.fn13(16.0F, 2.0F);
      this.fn13(16.0F, 4.0F);
      this.fn13(13.0F, 7.0F);
   }

   private void fn435() {
      this.fn12(3.0F, 3.0F);
      this.fn13(9.0F, 9.0F);
      this.fn13(3.0F, 15.0F);
      this.fn12(10.0F, 3.0F);
      this.fn13(16.0F, 9.0F);
      this.fn13(10.0F, 15.0F);
   }

   private void fn436() {
      NanoVG.nvgCircle(this.longVal1, 9.0F, 5.0F, 3.3F);
      this.fn12(2.5F, 16.0F);
      NanoVG.nvgBezierTo(this.longVal1, 3.0F, 9.0F, 15.0F, 9.0F, 15.5F, 16.0F);
   }

   private void fn437() {
      this.fn12(1.0F, 9.0F);
      NanoVG.nvgBezierTo(this.longVal1, 5.0F, 1.0F, 13.0F, 1.0F, 17.0F, 9.0F);
      NanoVG.nvgBezierTo(this.longVal1, 13.0F, 17.0F, 5.0F, 17.0F, 1.0F, 9.0F);
      NanoVG.nvgCircle(this.longVal1, 9.0F, 9.0F, 2.4F);
   }

   private void fn438() {
      int var10000 = ClassicClickGuiScreen.fn365();
      int var2 = 0;
      int var1 = var10000;

      while (var2 < 4) {
         NanoVG.nvgRoundedRect(this.longVal1, 2.0F + var2 % 2 * 8.5F, 2.0F + var2 / 2 * 8.5F, 5.5F, 5.5F, 1.6F);
         var2++;
         if (var1 != 0) {
            break;
         }
      }
   }

   private void fn439() {
      double var10 = 0.0;
      NanoVG.nvgCircle(this.longVal1, 9.0F, 9.0F, 2.4F);
      int var10000 = ClassicClickGuiScreen.fn365();
      int var2 = 0;
      int var1 = var10000;

      while (true) {
         if (var2 < 32) {
            double var3 = var2 * Math.PI / 16.0;
            if (var1 != 0) {
               break;
            }

            label40: {
               label39: {
                  var10000 = var2 % 4;
                  byte var10001 = 1;
                  if (var1 == 0) {
                     if (var10000 == 1) {
                        break label39;
                     }

                     var10000 = var2 % 4;
                     var10001 = 2;
                  }

                  if (var10000 != var10001) {
                     var10 = 6.2;
                     break label40;
                  }
               }

               var10 = 7.9;
            }

            label31: {
               float var7;
               float var8;
               label30: {
                  double var5 = var10;
                  var7 = 9.0F + (float)(var5 * Math.cos(var3));
                  var8 = 9.0F + (float)(var5 * Math.sin(var3));
                  if (var1 == 0) {
                     if (var2 != 0) {
                        break label30;
                     }

                     this.fn12(var7, var8);
                  }

                  if (var1 == 0) {
                     break label31;
                  }
               }

               this.fn13(var7, var8);
            }

            var2++;
            if (var1 == 0) {
               continue;
            }
         }

         NanoVG.nvgClosePath(this.longVal1);
         break;
      }
   }
}
