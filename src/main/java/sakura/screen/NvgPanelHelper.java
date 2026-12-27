package sakura.screen;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D.Float;
import java.awt.image.BufferedImage;
import java.nio.ByteBuffer;
import java.util.Random;
import org.lwjgl.nanovg.NVGPaint;
import org.lwjgl.nanovg.NanoVG;

public final class NvgPanelHelper {
   private static final int intVal1 = 96;
   private static final int intVal2 = 150;
   private static int intVal3;
   private static int intVal4;
   private final NVGPaint field1;
   private final float[] arr1;
   private float floatVal1;

   public NvgPanelHelper() {
      super();
      int var10000 = ClassicClickGuiScreen.fn365();
      int var1 = var10000;
      this.field1 = NVGPaint.create();
      this.arr1 = new float[1200];
      Random var2 = new Random();
      int var3 = 0;

      while (var3 < this.arr1.length) {
         this.arr1[var3] = var2.nextFloat();
         var3++;
         if (var1 != 0) {
            break;
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static int fn1(long var0, boolean var2) {
      int var10000 = ClassicClickGuiScreen.fn366();
      BufferedImage var4 = new BufferedImage(96, 96, 2);
      Graphics2D var5 = var4.createGraphics();
      int var3 = var10000;
      boolean var11 = false /* VF: Semaphore variable */;

      label115: {
         try {
            label119: {
               var11 = true;
               var5.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
               byte var21 = (byte)((var2) ? 1 : 0);
               if (var3 != 0) {
                  if (var2) {
                     Float var6 = new Float();
                     var6.moveTo(53.0F, 92.0F);
                     var6.curveTo(16.0F, 72.0F, 5.0F, 21.0F, 29.0F, 6.0F);
                     var6.curveTo(37.0F, 1.0F, 44.0F, 12.0F, 47.0F, 19.0F);
                     var6.curveTo(52.0F, 12.0F, 59.0F, 1.0F, 69.0F, 7.0F);
                     var6.curveTo(93.0F, 20.0F, 78.0F, 69.0F, 53.0F, 92.0F);
                     var5.setPaint(new GradientPaint(26.0F, 9.0F, new Color(255, 230, 242), 62.0F, 88.0F, new Color(232, 65, 123)));
                     var5.fill(var6);
                     var5.setClip(var6);
                     var5.setPaint(new GradientPaint(47.0F, 15.0F, new Color(255, 255, 255, 120), 58.0F, 87.0F, new Color(255, 139, 189, 12)));
                     Float var7 = new Float();
                     var7.moveTo(47.0F, 19.0F);
                     var7.quadTo(41.0F, 63.0F, 53.0F, 92.0F);
                     var7.lineTo(90.0F, 14.0F);
                     var7.closePath();
                     var5.fill(var7);
                     if (var3 != 0) {
                        var11 = false;
                        break label119;
                     }
                  }

                  var5.translate(48, 48);
                  var5.setColor(new Color(246, 251, 255));
                  var5.setStroke(new BasicStroke(6.0F, 1, 1));
                  var21 = 0;
               }

               int var13 = var21;

               while (var13 < 6) {
                  var5.drawLine(0, 0, 0, 42);
                  var5.drawLine(0, 22, 10, 32);
                  var5.drawLine(0, 22, -10, 32);
                  var5.rotate(Math.PI / 3);
                  var13++;
                  if (var3 == 0) {
                     var11 = false;
                     break label115;
                  }

                  if (var3 == 0) {
                     var11 = false;
                     break label119;
                  }
               }

               var11 = false;
            }
         } finally {
            if (var11) {
               var5.dispose();
            }
         }

         var5.dispose();
      }

      ByteBuffer var14 = ByteBuffer.allocateDirect(36864);
      int var15 = 0;

      while (true) {
         if (var15 < 96) {
            var10000 = 0;
            if (var3 == 0) {
               break;
            }

            int var8 = 0;

            label89: {
               while (var8 < 96) {
                  int var9 = var4.getRGB(var8, var15);
                  var14.put((byte)(var9 >> 16)).put((byte)(var9 >> 8)).put((byte)var9).put((byte)(var9 >>> 24));
                  var8++;
                  if (var3 == 0) {
                     break label89;
                  }

                  if (var3 == 0) {
                     break;
                  }
               }

               var15++;
            }

            if (var3 != 0) {
               continue;
            }
         }

         var10000 = NanoVG.nvgCreateImageRGBA(var0, 96, 96, 1, var14.flip());
         break;
      }

      return var10000;
   }

   public void fn1(ClassicClickGuiScreen var1, long var2, float var4, float var5, float var6, float var7) {
      long var24 = 0;
      int var8 = ClassicClickGuiScreen.fn365();
      int var10000 = intVal3;
      if (var8 == 0) {
         if (intVal3 == 0) {
            intVal3 = fn1(var2, true);
         }

         var10000 = intVal4;
      }

      if (var8 == 0) {
         if (var10000 == 0) {
            intVal4 = fn1(var2, false);
         }

         this.floatVal1 += var6;
         var10000 = Math.clamp((long)((int)(var4 * var5 / 6000.0F)), 72, 150);
      }

      int var9 = var10000;
      int var10 = 0;

      while (var10 < var9) {
         int var11 = var10 * 8;
         var10000 = var10 % 3;
         if (var8 == 0) {
            var10000 = var10000 == 0 ? 1 : 0;
         }

         int var12 = var10000;
         float var13 = 0.45F + this.arr1[var11 + 5] * 0.55F;
         float var14 = this.floatVal1 * (0.56F + this.arr1[var11 + 2] * 0.83F) + this.arr1[var11 + 3] * 25.0F;
         float var21 = this.arr1[var11] * (var5 + 42.0F);
         float var10001 = this.floatVal1;
         float var10002 = 14.0F + this.arr1[var11 + 4] * 24.0F;
         if (var8 == 0) {
            var10001 = this.floatVal1 * var10002;
            var10002 = var12 != 0 ? 1.0F : 0.64F;
         }

         float var15 = (var21 + var10001 * var10002 * var13) % (var5 + 42.0F) - 21.0F;
         float var16 = (float)Math.sin(var14) * 11.0F + (float)Math.sin(var14 * 0.37F) * 29.0F;
         float var17 = (this.arr1[var11 + 1] * (var4 + 42.0F) + var16 * var13 + var4 + 42.0F) % (var4 + 42.0F) - 21.0F;
         var10000 = var12;
         if (var8 == 0) {
            var10000 = var12 != 0 ? 19 : 10;
         }

         label91: {
            float var18;
            float var19;
            label92: {
               var18 = var10000 * var13;
               var19 = var7 * (var12 != 0 ? 0.64F : 0.49F) * (0.52F + 0.48F * this.arr1[var11 + 7]) * var1.fn4(var17, var15, var18);
               float var27;
               var10000 = (var27 = var19 - 0.01F) == 0.0F ? 0 : (var27 < 0.0F ? -1 : 1);
               if (var8 == 0) {
                  if (var10000 < 0) {
                     break label91;
                  }

                  NanoVG.nvgSave(var2);
                  NanoVG.nvgTranslate(var2, var17, var15);
                  var24 = var2;
                  var10001 = var14 * (this.arr1[var11 + 6] - 0.5F) * 2.0F;
                  if (var8 != 0) {
                     break label92;
                  }

                  NanoVG.nvgRotate(var2, var10001);
                  var10000 = var12;
               }

               if (var10000 != 0) {
                  NanoVG.nvgScale(var2, 0.19F + 0.81F * Math.abs((float)Math.cos(var14 * 0.84)), 1.0F);
               }

               var24 = var2;
               var10001 = -var18 / 2.0F;
            }

            var10002 = -var18 / 2.0F;
            int var10006 = var12;
            if (var8 == 0) {
               var10006 = var12 != 0 ? intVal3 : intVal4;
            }

            NanoVG.nvgImagePattern(var24, var10001, var10002, var18, var18, 0.0F, var10006, var19, this.field1);
            NanoVG.nvgBeginPath(var2);
            NanoVG.nvgRect(var2, -var18 / 2.0F, -var18 / 2.0F, var18, var18);
            NanoVG.nvgFillPaint(var2, this.field1);
            NanoVG.nvgFill(var2);
            NanoVG.nvgRestore(var2);
         }

         var10++;
         if (var8 != 0) {
            break;
         }
      }
   }
}
