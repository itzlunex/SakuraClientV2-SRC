/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.BlendFunction
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  com.mojang.blaze3d.pipeline.RenderPipeline$Builder
 *  com.mojang.blaze3d.pipeline.RenderPipeline$Snippet
 *  com.mojang.blaze3d.platform.DepthTestFunction
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.textures.FilterMode
 *  com.mojang.blaze3d.vertex.VertexFormat$class_5596
 *  net.minecraft.class_1044
 *  net.minecraft.class_10789
 *  net.minecraft.class_243
 *  net.minecraft.class_276
 *  net.minecraft.class_290
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_4587
 */
package sakura.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.font.TextLayout;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.DoubleUnaryOperator;
import java.util.function.Supplier;
import net.minecraft.class_1044;
import net.minecraft.class_10789;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import sakura.module.Module;
import sakura.render.LyricsFontManager;
import sakura.render.LyricsRenderEngine;
import sakura.render.RenderEnum4;
import sakura.render.RenderHelper11;
import sakura.render.RenderHelper12;
import sakura.render.RenderHelper13;
import sakura.render.RenderHelper3;
import sakura.render.RenderHelper4;
import sakura.render.RenderHelper6;
import sakura.render.RenderHelper9;
import sakura.render.RenderRecord2;
import sakura.render.SoundCloudArtworkCache;
import sakura.util.LrcParser;
import sakura.world.WorldHelper1;

public final class RenderHelper1
implements AutoCloseable {
    private static final int intVal1;
    public static final int intVal2;
    public static final double doubleVal1 = 192.0;
    private static final RenderPipeline field1;
    private static final RenderPipeline field2;
    private final Map<String, float[]> map1;
    private final Map<class_2960, float[]> map2;
    private final Map<String, float[]> map3;
    private final Map<class_2960, float[]> map4;
    private final Map<class_2960, int[]> map5;
    public double doubleVal2;
    public boolean flag1;
    public boolean flag2;
    private double doubleVal3;
    public long longVal1;
    private final SoundCloudArtworkCache field3;
    private final RenderHelper13 field4;
    private double doubleVal4;
    private final double[] arr1;
    private final double[] arr2;
    private final double[] arr3;
    public boolean flag3;
    public long longVal2;
    public String str1;
    private static long[] arr4;
    private static Integer[] arr5;

    public RenderHelper1() {
        Module[] moduleArray = LyricsRenderEngine.fn693();
        this.map1 = Collections.synchronizedMap(new RenderHelper12(this, 64, 0.75f, true));
        Module[] moduleArray2 = moduleArray;
        {
            this.map2 = new RenderHelper9(this, 64, 0.75f, true);
            this.map3 = Collections.synchronizedMap(new RenderHelper3(this, 64, 0.75f, true));
            this.map4 = new RenderHelper6(this, 64, 0.75f, true);
            this.map5 = new RenderHelper11(this, 64, 0.75f, true);
            this.doubleVal2 = 0.12;
            this.doubleVal3 = 2.0;
            this.field3 = new SoundCloudArtworkCache(32);
            this.field4 = new RenderHelper13(field1);
            this.doubleVal4 = -1.0;
            this.arr1 = new double[49];
            this.arr2 = new double[49];
            this.arr3 = new double[49];
            if (Module.fn277() == null) {
                LyricsRenderEngine.fn2(new Module[2]);
            }
        }
    }

    private static RenderPipeline fn20(boolean bl) {
        DepthTestFunction depthTestFunction;
        RenderPipeline.Builder builder;
        String string;
        RenderPipeline.Builder builder2;
        {
            builder2 = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]);
            String string2 = "skiddon-debug-v2";
            string = bl ? "pipeline/sky_lyrics_hq_background" : "pipeline/sky_lyrics_hq";
        }
        {
            builder = builder2.withLocation(class_2960.method_60655((String)"sakura", (String)string)).withVertexShader(class_2960.method_60655((String)"sakura", (String)"core/magic_sprite")).withFragmentShader(class_2960.method_60655((String)"sakura", (String)"core/lyric_text")).withUniform("MeshData", class_10789.field_60031).withSampler("SpriteSampler").withVertexFormat(class_290.field_1575, VertexFormat.class_5596.field_27379);
            depthTestFunction = bl ? DepthTestFunction.NO_DEPTH_TEST : DepthTestFunction.LEQUAL_DEPTH_TEST;
        }
        return builder.withDepthTestFunction(depthTestFunction).withDepthWrite(false).withCull(false).withBlend(BlendFunction.TRANSLUCENT).build();
    }

    public void fn30(double d) {
        block14: {
            double d2;
            double d3;
            Module[] moduleArray;
            block13: {
                d = Math.max(0.0, Math.min(1.0, d));
                moduleArray = LyricsRenderEngine.fn693();
                {
                    {
                        d3 = d;
                        d2 = this.doubleVal4;
                        if (moduleArray != null) break block13;
                        if (d3 == d2) break block14;
                    }
                    this.doubleVal4 = d;
                    d3 = d;
                    d2 = 1.4;
                }
            }
            double d4 = d3 * d2;
            for (int i = 0; i < 49; ++i) {
                double d5;
                block20: {
                    double d6;
                    double d7;
                    block18: {
                        double d8;
                        block19: {
                            double d9;
                            block17: {
                                double d10;
                                double d11;
                                block15: {
                                    block16: {
                                        double d12 = (double)i / 48.0 - 0.5;
                                        d8 = d12 * d4;
                                        {
                                            {
                                                d11 = d4;
                                                d10 = 0.001;
                                                if (moduleArray != null) break block15;
                                                if (!(d11 < d10)) break block16;
                                            }
                                            d9 = d12;
                                            break block17;
                                        }
                                    }
                                    d11 = Math.sin(d8);
                                    d10 = d4;
                                }
                                d9 = d11 / d10;
                            }
                            {
                                {
                                    this.arr1[i] = d9;
                                    d7 = d4;
                                    d6 = 0.001;
                                    if (moduleArray != null) break block18;
                                    if (!(d7 < d6)) break block19;
                                }
                                d5 = 0.0;
                                break block20;
                            }
                        }
                        d7 = 1.0 - Math.cos(d8);
                        d6 = d4;
                    }
                    d5 = d7 / d6;
                }
                this.arr3[i] = d5;
                this.arr2[i] = this.arr3[i] * 0.55;
                if (moduleArray == null) continue;
            }
        }
    }

    public RenderRecord2 fn1(String string, RenderEnum4 renderEnum4) {
        RenderRecord2 renderRecord2;
        block14: {
            RenderRecord2 renderRecord22;
            block15: {
                float[] fArray;
                Module[] moduleArray;
                block16: {
                    String string2;
                    block17: {
                        String string3;
                        String string4;
                        moduleArray = LyricsRenderEngine.fn693();
                        {
                            string4 = new Font(LyricsFontManager.fn1(renderEnum4), 0, 96).canDisplayUpTo(string) < 0 ? LyricsFontManager.fn1(renderEnum4) : "Dialog";
                        }
                        String string5 = string4;
                        {
                            string3 = this.flag1 ? "soft|" : "";
                        }
                        string2 = string3 + string5 + ":" + string;
                        boolean bl = this.flag1;
                        renderRecord22 = this.field3.fn1(string2, () -> this.fn1(string, string5, bl, string2));
                        {
                            renderRecord2 = renderRecord22;
                            if (moduleArray != null) break block14;
                            if (renderRecord2 == null) break block15;
                        }
                        float[] fArray2 = this.map1.get(string2);
                        {
                            {
                                fArray = fArray2;
                                if (moduleArray != null) break block16;
                                if (fArray == null) break block17;
                            }
                            this.map2.put(renderRecord22.mcObj1(), fArray2);
                        }
                    }
                    fArray = this.map3.get(string2);
                }
                float[] fArray3 = fArray;
                {
                    float[] fArray4;
                    {
                        fArray4 = fArray3;
                        if (moduleArray != null || fArray4 == null) break block15;
                    }
                    fArray4 = this.map4.put(renderRecord22.mcObj1(), fArray3);
                }
            }
            renderRecord2 = renderRecord22;
        }
        return renderRecord2;
    }

    public boolean fn1(RenderRecord2 renderRecord2) {
        boolean bl;
        block5: {
            block4: {
                Module[] moduleArray = LyricsRenderEngine.fn693();
                {
                    {
                        if (renderRecord2 == null) break block4;
                        bl = this.map4.containsKey(renderRecord2.mcObj1());
                        if (moduleArray != null) break block5;
                    }
                    if (!bl) break block4;
                }
                bl = true;
                break block5;
            }
            bl = false;
        }
        return bl;
    }

    public void fn658() {
        this.field3.fn665();
    }

    /*
     * Could not resolve type clashes
     * Unable to fully structure code
     */
    private BufferedImage fn1(String var1_1, String var2_2, boolean var3_3, String var4_4) {
      float var33_42 = 0.0f;
      float var35_44 = 0.0f;
      float var39_48 = 0.0f;
      double cfr_temp_0 = 0.0;
      java.awt.Paint v31 = null;
      int var14_15 = 0;
      float var20_24 = 0.0f;
      java.awt.font.LineMetrics var21_25 = null;
      java.awt.Shape var28_37 = null;
      java.awt.Shape var29_38 = null;
      float var32_41 = 0.0f;
      float var36_45 = 0.0F;
      float var37_46 = 0.0f;
      float var38_47 = 0.0f;
      Graphics2D v30 = null;
      int[] v36 = null;
      int v37 = 0;
      String v11 = null;
      String v15 = null;
      int var15_16 = 0;
      String var15_17 = null;
      Graphics2D var16_20 = null;
      float var22_26 = 0.0F;
      int[] var24_29 = null;
      String var25_30 = null;
      float var27_35 = 0.0f;
      int var26_33 = 0;
      float[] var26_34 = null;
      int var27_36 = 0;
      String[] var31_40 = null;
      boolean v13 = false;
      int v17 = 0;
      int v26 = 0;
      int v34 = 0;
      int v38 = 0;
      int v6 = 0;
      int v7 = 0;
      ArrayList<List<Integer>> var10_10 = null;
      ArrayList<Integer> var11_11 = null;
      String[] var12_12 = null;
      int var13_13 = 0;
      String var14_14 = null;
      BufferedImage var15_19 = null;
      ArrayList<Float> var17_21 = null;
      ArrayList<Float> var18_22 = null;
      int var19_23 = 0;
      float var23_27 = 0.0F;
      int var24_28 = 0;
      int var25_31 = 0;
      TextLayout var26_32 = null;
      java.util.List var30_39 = null;
      int var34_43 = 0;
      Module[] var5_6 = null;
      FontRenderContext var6_5 = null;
      Font var7_7 = null;
      ArrayList<String> var8_8 = null;
      String var9_9 = null;
        block90: {
            block89: {
                block86: {
                    block87: {
                        block82: {
                            block81: {
                                block79: {
                                    block80: {
                                        block77: {
                                            block78: {
                                                block69: {
                                                    var6_5 = new FontRenderContext(null, true, true);
                                                    var5_6 = LyricsRenderEngine.fn693();
                                                    var7_7 = new Font(var2_2, LyricsFontManager.fn95(var2_2) ? 0 : 1, 96);
                                                    var8_8 = new ArrayList<String>();
                                                    var9_9 = "";
                                                    var10_10 = new ArrayList<List<Integer>>();
                                                    var11_11 = new ArrayList<Integer>();
                                                    var12_12 = LrcParser.fn10(var1_1);
                                                    var13_13 = 0;
                                                    block50: while (true) {
                                                        v6 = var13_13;
                                                        block51: while (v6 < var12_12.length) {
                                                            block72: {
                                                                block76: {
                                                                    block75: {
                                                                        block73: {
                                                                            block74: {
                                                                                block70: {
                                                                                    var14_14 = var12_12[var13_13];
                                                                                    {
                                                                                        {
                                                                                            v7 = var14_14.length();
                                                                                            if (var5_6 != null) break block69;
                                                                                            if (var5_6 != null) break block70;
                                                                                        }
                                                                                        if (v7 <= 48) {
                                                                                            break block69;
                                                                                        }
                                                                                    }
                                                                                    for (var15_16 = 0; var15_16 < var14_14.length(); var15_16 += 32) {
                                                                                        block71: {
                                                                                            v6 = var9_9.isBlank() ? 1 : 0;
                                                                                            if (var5_6 != null) continue block51;
                                                                                            {
                                                                                                if (var5_6 != null) continue;
                                                                                                if (v6 != 0) break block71;
                                                                                            }
                                                                                            var8_8.add(var9_9);
                                                                                            var10_10.add(var11_11);
                                                                                            var9_9 = "";
                                                                                            var11_11 = new ArrayList<Integer>();
                                                                                        }
                                                                                        var8_8.add(var14_14.substring(var15_16, Math.min(var14_14.length(), var15_16 + 32)));
                                                                                        var10_10.add(List.of(Integer.valueOf(var13_13)));
                                                                                        if (var5_6 == null) continue;
                                                                                    }
                                                                                    {
                                                                                        {
                                                                                            if (var5_6 == null) break block72;
lbl59:


                                                                                            v11 = var9_9;
                                                                                            if (var5_6 != null) break block73;
                                                                                        }
                                                                                        v13 = v11.isBlank();
                                                                                    }
                                                                                }
                                                                                {
                                                                                    if (!v13) break block74;
                                                                                    v15 = var14_14;
                                                                                    break block75;
                                                                                }
                                                                            }
                                                                            v11 = var9_9;
                                                                        }
                                                                        v15 = v11 + " " + (String)var14_14;
                                                                    }
                                                                    var15_17 = v15;
                                                                    {
                                                                        {
                                                                            {
                                                                                v17 = var9_9.isBlank() ? 1 : 0;
                                                                                if (var5_6 != null) break block72;
                                                                                if (v17 != 0) break block76;
                                                                            }
                                                                            cfr_temp_0 = var7_7.getStringBounds(var15_17, var6_5).getWidth() - 1850.0;
                                                                            v17 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                            if (var5_6 != null) break block72;
                                                                        }
                                                                        if (v17 <= 0) break block76;
                                                                    }
                                                                    var8_8.add(var9_9);
                                                                    var10_10.add(var11_11 /* !! */ );
                                                                    var9_9 = var14_14;
                                                                    var11_11 /* !! */  = new ArrayList<Integer>(List.of(Integer.valueOf(var13_13)));
                                                                    if (var5_6 == null) break block72;
                                                                }
                                                                var9_9 = var15_17;
                                                                v17 = var11_11.add(var13_13) ? 1 : 0;
                                                            }
                                                            ++var13_13;
                                                            if (var5_6 == null) continue block50;
                                                        }
                                                        break;
                                                    }
                                                    v7 = var9_9.isBlank() ? 1 : 0;
                                                }
                                                {
                                                    {
                                                        if (var5_6 != null) break block77;
                                                        if (v7 != 0) break block78;
                                                    }
                                                    var8_8.add(var9_9);
                                                    var10_10.add(var11_11 /* !! */ );
                                                }
                                            }
                                            v7 = var8_8.isEmpty() ? 1 : 0;
                                        }
                                        {
                                            {
                                                if (var5_6 != null) break block79;
                                                if (v7 == 0) break block80;
                                            }
                                            var8_8.add(" ");
                                            var10_10.add(List.of());
                                        }
                                    }
                                    v7 = 1;
                                }
                                var13_13 = v7;
                                for (String var15_18 : var8_8) {
                                    var13_13 = Math.max(var13_13, (int)Math.ceil(var7_7.getStringBounds(var15_18, var6_5).getWidth()));
                                    {
                                        if (var5_6 == null) {
                                            if (var5_6 == null) continue;
                                            break;
                                        }
                                        break block81;
                                    }
                                }
                                var13_13 = Math.min(2048, var13_13 + 24);
                            }
                            var14_15 = Math.min(2048, var8_8.size() * 124 + 24);
                            var15_19 = new BufferedImage(var13_13 * 2, var14_15 * 2, 2);
                            var16_20 = var15_19.createGraphics();
                            var16_20.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                            var16_20.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
                            var16_20.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
                            var16_20.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                            var16_20.scale(2.0, 2.0);
                            var17_21 = new ArrayList<Float>();
                            var18_22 = new ArrayList<Float>();
                            var19_23 = RenderHelper1.fn23(12573, 4895658505618624378L);
                            var20_24 = var14_15;
                            var21_25 = var7_7.getLineMetrics("HXgy", var6_5);
                            var22_26 = var21_25.getAscent();
                            var23_27 = var21_25.getDescent();
                            var24_28 = 0;
                            block54: while (true) {
                                v26 = var24_28;
                                block55: while (v26 < var8_8.size()) {
                                    block85: {
                                        block84: {
                                            block83: {
                                                var25_30 = (String)var8_8.get(var24_28);
                                                var26_32 = new TextLayout(var25_30, var7_7, var6_5);
                                                var27_35 = ((float)var13_13 - var26_32.getAdvance()) * 0.5f;
                                                var28_37 = var26_32.getOutline(AffineTransform.getTranslateInstance(var27_35, var19_23 + 96));
                                                {
                                                    {
                                                        {
                                                            if (var5_6 != null) break block82;
                                                            if (var5_6 != null) break block83;
                                                        }
                                                        if (var3_3) break block84;
                                                    }
                                                    var16_20.setColor(new Color(58, 58, 58));
                                                    var16_20.setStroke(new BasicStroke(6.5f, 1, 1));
                                                }
                                            }
                                            var16_20.draw(var28_37);
                                        }
                                        {
                                            v30 = var16_20;
                                            v31 = var3_3 ? new GradientPaint(0.0f, (float)(var19_23 + 96) - var22_26 * 0.8f, Color.WHITE, 0.0f, (float)(var19_23 + 96) + var23_27 * 0.4f, new Color(214, 214, 222)) : new GradientPaint(0.0f, (float)(var19_23 + 96) - var22_26 * 0.8f, Color.WHITE, 0.0f, (float)(var19_23 + 96) + var23_27 * 0.4f, new Color(172, 172, 180));
                                        }
                                        v30.setPaint(v31);
                                        var16_20.fill(var28_37);
                                        var16_20.setColor(new Color(255, 255, 255, 70));
                                        var16_20.setStroke(new BasicStroke(1.6f));
                                        var29_38 = var16_20.getClip();
                                        var16_20.clip(var28_37);
                                        var16_20.translate(0.0, 2.2);
                                        var16_20.draw(var28_37);
                                        var16_20.translate(0.0, -2.2);
                                        var16_20.setClip(var29_38);
                                        WorldHelper1.fn1(var28_37, var17_21);
                                        var30_39 = (List)var10_10.get(var24_28);
                                        var31_40 = var25_30.split(" ");
                                        {
                                            if (var5_6 != null) continue block54;
                                            if (var31_40.length != var30_39.size()) break block85;
                                        }
                                        var32_41 = Math.min(7.0f, Math.max(2.0f, new TextLayout("a a", var7_7, var6_5).getAdvance() - new TextLayout("aa", var7_7, var6_5).getAdvance()) * 0.45f);
                                        var33_42 = var27_35;
                                        for (var34_43 = 0; var34_43 < var31_40.length; ++var34_43) {
                                            v26 = var31_40[var34_43].isEmpty() ? 1 : 0;
                                            if (var5_6 != null) continue block55;
                                            if (v26 != 0) continue;
                                            var35_44 = new TextLayout(var31_40[var34_43], var7_7, var6_5).getAdvance();
                                            if (var34_43 > 0) {
                                                var33_42 = var27_35 + new TextLayout(String.join((CharSequence)" ", Arrays.copyOfRange(var31_40, 0, var34_43)) + " ", var7_7, var6_5).getAdvance();
                                            }
                                            var36_45 = Math.max(0.0f, var33_42 - var32_41);
                                            var37_46 = Math.min((float)var13_13, var33_42 + var35_44 + var32_41);
                                            var38_47 = Math.max(0, var19_23 - 6);
                                            var39_48 = Math.min(var20_24, (float)(var19_23 + 124));
                                            var18_22.add(Float.valueOf(((Integer)var30_39.get(var34_43)).intValue()));
                                            var18_22.add(Float.valueOf(var36_45 / (float)var13_13));
                                            var18_22.add(Float.valueOf(var37_46 / (float)var13_13));
                                            var18_22.add(Float.valueOf(var38_47 / var20_24));
                                            var18_22.add(Float.valueOf(var39_48 / var20_24));
                                            if (var5_6 == null) continue;
                                        }
                                    }
                                    var19_23 += 124;
                                    ++var24_28;
                                    if (var5_6 == null) continue block54;
                                }
                                break;
                            }
                            var16_20.dispose();
                        }
                        var24_29 = var15_19.getRGB(0, 0, var15_19.getWidth(), var15_19.getHeight(), null, 0, var15_19.getWidth());
                        {
                            v34 = var3_3 ? 1 : 0;
                            if (var5_6 != null) break block86;
                            if (v34 == 0) break block87;
                        }
                        v34 = 0xFFFFFF;
                        break block86;
                    }
                    v34 = 0x3A3A3A;
                }
                var25_31 = v34;
                for (var26_33 = 0; var26_33 < var24_29.length; ++var26_33) {
                    block88: {
                        {
                            {
                                {
                                    v36 = var24_29;
                                    v37 = var26_33;
                                    if (var5_6 != null) break block88;
                                    v38 = v36[v37] >>> 24;
                                    if (var5_6 != null) break block89;
                                }
                                if (v38 != 0) continue;
                            }
                            v36 = var24_29;
                            v37 = var26_33;
                        }
                    }
                    v36[v37] = var25_31;
                    if (var5_6 == null) continue;
                }
                var15_19.setRGB(0, 0, var15_19.getWidth(), var15_19.getHeight(), var24_29, 0, var15_19.getWidth());
                this.map1.put(var4_4, WorldHelper1.fn1(var17_21, var13_13, var14_15));
                v38 = var18_22.size();
            }
            var26_34 = new float[v38];
            for (var27_36 = 0; var27_36 < var26_34.length; ++var27_36) {
                {
                    var26_34[var27_36] = ((Float)var18_22.get(var27_36)).floatValue();
                    if (var5_6 == null) {
                        if (var5_6 == null) continue;
                        break;
                    }
                    break block90;
                }
            }
            this.map3.put(var4_4, var26_34);
        }
        return var15_19;
    }

    public static int fn64(int n) {
        float[] fArray = Color.RGBtoHSB(n >> 16 & 0xFF, n >> 8 & 0xFF, n & 0xFF, null);
        return Color.HSBtoRGB(Math.max(0.72f, Math.min(0.84f, fArray[0])), Math.max(0.4f, fArray[1]), Math.max(0.25f, fArray[2])) & 0xFFFFFF;
    }

    public static int fn1(int n, int n2, double d) {
        int n3 = (int)((double)(n >> 16 & 0xFF) * (1.0 - d) + (double)(n2 >> 16 & 0xFF) * d);
        int n4 = (int)((double)(n >> 8 & 0xFF) * (1.0 - d) + (double)(n2 >> 8 & 0xFF) * d);
        int n5 = (int)((double)(n & 0xFF) * (1.0 - d) + (double)(n2 & 0xFF) * d);
        return n3 << 16 | n4 << 8 | n5;
    }

    private static int fn1(double d, double d2, int n, int n2, int n3, int n4, boolean bl) {
        int n5;
        double d3;
        block6: {
            block7: {
                Module[] moduleArray;
                block5: {
                    int n6;
                    block4: {
                        moduleArray = LyricsRenderEngine.fn693();
                        {
                            n6 = bl ? 1 : 0;
                            if (moduleArray != null) break block4;
                            if (n6 != 0) break block5;
                        }
                        n6 = n;
                    }
                    return n6;
                }
                d3 = (d * 0.8 + d2 * 0.035) % 3.0;
                {
                    double d4 = d3 - 0.0;
                    n5 = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                    if (moduleArray != null) break block6;
                    if (n5 >= 0) break block7;
                }
                d3 += 3.0;
            }
            n5 = (int)d3;
        }
        int d5 = n5;
        double d6 = d3 - (double)d5;
        d6 = d6 * d6 * (3.0 - 2.0 * d6);
        int[] nArray = new int[]{n2, n3, n4, n2};
        return RenderHelper1.fn1(n, RenderHelper1.fn1(nArray[d5], nArray[d5 + 1], d6), 0.4);
    }

    private int fn1(class_243 class_2432, float f, float f2, int n, double d) {
        return this.field4.fn15(class_2432.field_1352, class_2432.field_1351, class_2432.field_1350).fn10(f, f2).fn1(new Color(n >> 16 & 0xFF, n >> 8 & 0xFF, n & 0xFF, (int)(Math.max(0.0, Math.min(1.0, d)) * 255.0))).fn699();
    }

    private class_243 fn1(class_243 class_2432, class_243 class_2433, class_243 class_2434, class_243 class_2435, double d, double d2) {
        double d3 = d2 * 48.0;
        int n = Math.min(RenderHelper1.fn23(32175, 6492702614417359814L), (int)d3);
        double d4 = d3 - (double)n;
        return class_2432.method_1019(class_2433.method_1021(d * (this.arr1[n] + (this.arr1[n + 1] - this.arr1[n]) * d4))).method_1019(class_2434.method_1021(d * (this.arr2[n] + (this.arr2[n + 1] - this.arr2[n]) * d4))).method_1020(class_2435.method_1021(d * (this.arr3[n] + (this.arr3[n + 1] - this.arr3[n]) * d4)));
    }

    private void fn1(class_243 class_2432, class_243 class_2433, class_243 class_2434, double d, double d2, double d3, double d4, int n, int n2, double d5) {
        Module[] moduleArray;
        block6: {
            RenderHelper1 renderHelper1;
            block5: {
                moduleArray = LyricsRenderEngine.fn693();
                {
                    {
                        renderHelper1 = this;
                        if (moduleArray != null) break block5;
                        if (!(this.doubleVal4 < 0.0)) break block6;
                    }
                    renderHelper1 = this;
                }
            }
            this.fn30(0.55);
        }
        class_243 class_2435 = class_2433.method_1036(class_2434).method_1029();
        class_243 class_2436 = class_2434.method_1021(d2 * 0.5);
        int n3 = Math.max(1, (int)Math.ceil((d4 - d3) * 48.0));
        for (int i = 0; i < n3; ++i) {
            double d6 = (double)i / (double)n3;
            double d7 = (double)(i + 1) / (double)n3;
            double d8 = d3 + (d4 - d3) * d6;
            double d9 = d3 + (d4 - d3) * d7;
            class_243 class_2437 = this.fn1(class_2432, class_2433, class_2434, class_2435, d, d8);
            class_243 class_2438 = this.fn1(class_2432, class_2433, class_2434, class_2435, d, d9);
            this.field4.fn28(4, 6);
            int n4 = RenderHelper1.fn1(n, n2, d6);
            int n5 = RenderHelper1.fn1(n, n2, d7);
            int n6 = this.fn1(class_2437.method_1019(class_2436), (float)d8, 0.0f, n4, d5);
            int n7 = this.fn1(class_2437.method_1020(class_2436), (float)d8, 1.0f, n4, d5);
            int n8 = this.fn1(class_2438.method_1020(class_2436), (float)d9, 1.0f, n5, d5);
            int n9 = this.fn1(class_2438.method_1019(class_2436), (float)d9, 0.0f, n5, d5);
            this.field4.fn6(n6, n7, n8, n9);
            if (moduleArray == null) continue;
        }
    }

    private void fn1(class_4587 class_45872, RenderRecord2 renderRecord2) {
        RenderPipeline renderPipeline;
        RenderHelper4 renderHelper4;
        class_276 class_2762;
        class_1044 class_10442 = class_310.method_1551().method_1531().method_4619(renderRecord2.mcObj1());
        class_276 class_2763 = class_2762 = class_310.method_1551().method_1522();
        {
            renderHelper4 = RenderHelper4.fn667().fn1(class_2763.method_71639(), class_2762.method_71640());
            renderPipeline = this.flag3 ? field2 : field1;
        }
        renderHelper4.fn1(renderPipeline).fn1(this.field4, class_45872).fn1("SpriteSampler", class_10442.method_71659(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR)).fn668();
    }

    private void fn1(class_4587 class_45872, RenderRecord2 renderRecord2, class_243 class_2432, class_243 class_2433, class_243 class_2434, double d, double d2, double d3, double d4, int n) {
        block7: {
            float[] fArray = this.map2.get(renderRecord2.mcObj1());
            Module[] moduleArray = LyricsRenderEngine.fn693();
            {
                if (this.doubleVal2 <= 0.0 || fArray == null) break block7;
            }
            RenderRecord2 renderRecord22 = this.field3.fn1("glyph-solid-depth", () -> {
                BufferedImage bufferedImage = new BufferedImage(2, 2, 2);
                int n_l = 0;
                Module[] moduleArray_l = LyricsRenderEngine.fn693();
                while (n_l < 2) {
                    block5: {
                        for (int i = 0; i < 2; ++i) {
                            {
                                bufferedImage.setRGB(n_l, i, -1);
                                if (moduleArray_l == null) {
                                    if (moduleArray_l == null) continue;
                                    break;
                                }
                                break block5;
                            }
                        }
                        ++n_l;
                    }
                    if (moduleArray_l == null) continue;
                }
                return bufferedImage;
            });
            if (renderRecord22 != null) {
                class_243 class_2435 = class_2433.method_1036(class_2434).method_1029();
                class_243 class_2436 = class_2435.method_1021(-this.doubleVal2 * 2.4 * d3);
                this.field4.fn696();
                this.fn1(class_2432.method_1019(class_2436), class_2433, class_2434, d, d2, 0.0, 1.0, RenderHelper1.fn1(n, 1445157, 0.65), RenderHelper1.fn1(n, 1445157, 0.65), d4);
                this.fn1(class_45872, renderRecord2);
                this.field4.fn696();
                int n2 = 0;
                while (n2 + 3 < fArray.length) {
                    class_243 class_2437 = this.fn1(class_2432, class_2433, class_2434, class_2435, d, fArray[n2]).method_1019(class_2434.method_1021((0.5 - (double)fArray[n2 + 1]) * d2));
                    class_243 class_2438 = this.fn1(class_2432, class_2433, class_2434, class_2435, d, fArray[n2 + 2]).method_1019(class_2434.method_1021((0.5 - (double)fArray[n2 + 3]) * d2));
                    double d5 = fArray[n2 + 2] - fArray[n2];
                    double d6 = fArray[n2 + 3] - fArray[n2 + 1];
                    double d7 = Math.max(1.0E-6, Math.hypot(d5, d6));
                    int n3 = RenderHelper1.fn1(n, 1247777, Math.max(0.2, Math.min(0.75, 0.48 + (d5 * 0.2 + d6 * 0.25) / d7)));
                    this.field4.fn28(4, 6);
                    int n4 = this.fn1(class_2437, 0.5f, 0.5f, n3, d4);
                    int n5 = this.fn1(class_2438, 0.5f, 0.5f, n3, d4);
                    int n6 = this.fn1(class_2438.method_1019(class_2436), 0.5f, 0.5f, n3, d4);
                    int n7 = this.fn1(class_2437.method_1019(class_2436), 0.5f, 0.5f, n3, d4);
                    {
                        this.field4.fn6(n4, n5, n6, n7);
                        ++this.longVal1;
                        n2 += 4;
                        if (moduleArray == null) {
                            if (moduleArray == null) continue;
                            break;
                        }
                        break block7;
                    }
                }
                this.fn1(class_45872, renderRecord22);
            }
        }
    }

    /*
     * Loose catch block
     * Could not resolve type clashes
     */
    public void fn1(class_4587 class_45872, RenderRecord2 renderRecord2, class_243 class_2432, class_243 class_2433, class_243 class_2434, double d, double d2, double d3, int n, int n2, int n3, int n4, boolean bl, double d4, boolean n5, int n6, double d5) {
        block43: {
            double d6;
            Module[] moduleArray;
            block44: {
                block61: {
                    moduleArray = LyricsRenderEngine.fn693();
                    if (renderRecord2 == null) break block43;
                    double d7 = d3 - 0.003;
                    d6 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                    if (moduleArray != null) break block44;
                    break block61;
                }
                {
                    block62: {
                        if (d6 < 0) break block43;
                        break block62;
                    }
                    d6 = renderRecord2.intVal2();
                }
            }
            double d8 = (double)d6 / 192.0 * 2.4 * d;
            double d9 = (double)renderRecord2.intVal1() / 192.0 * 2.4 * d;
            class_243 class_2435 = class_2433.method_1036(class_2434).method_1029();
            try {
                RenderHelper1 renderHelper1;
                block54: {
                    int n7 = 0;
                    double d10;
                    block53: {
                        block52: {
                            block51: {
                                int n8;
                                block50: {
                                    block48: {
                                        block49: {
                                            block45: {
                                                double d11;
                                                block47: {
                                                    block46: {
                                                        {
                                                            this.fn1(class_45872, renderRecord2, class_2432, class_2433, class_2434, d9, d8, d, d3, n);
                                                            n8 = n5 ? 1 : 0;
                                                            if (moduleArray != null) break block45;
                                                            if (n8 == 0) break block46;
                                                        }
                                                        RenderRecord2 renderRecord22 = this.field3.fn1("rounded-panel", () -> {
                                                            BufferedImage bufferedImage = new BufferedImage(256, 128, 2);
                                                            Graphics2D graphics2D = bufferedImage.createGraphics();
                                                            graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                                                            graphics2D.setColor(Color.WHITE);
                                                            graphics2D.fillRoundRect(1, 1, 254, 126, 18, 18);
                                                            graphics2D.dispose();
                                                            return bufferedImage;
                                                        });
                                                        if (moduleArray != null) break block47;
                                                        {
                                                            block63: {
                                                                if (renderRecord22 == null) break block46;
                                                                break block63;
                                                            }
                                                            this.field4.fn696();
                                                            this.fn1(class_2432.method_1020(class_2435.method_1021(0.06)), class_2433, class_2434, d9 + 1.4 * d, d8 + 0.7 * d, 0.0, 1.0, n6, n6, d3 * d5);
                                                            this.fn1(class_45872, renderRecord22);
                                                        }
                                                    }
                                                    this.field4.fn696();
                                                }
                                                n8 = (d11 = d4 - 0.0) == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
                                            }
                                            {
                                                if (moduleArray != null) break block48;
                                                if (n8 <= 0) break block49;
                                            }
                                            for (int i = 3; i >= 1; --i) {
                                                d10 = 1.0 + (double)i * 0.018;
                                                {
                                                    this.fn1(class_2432.method_1020(class_2435.method_1021((double)i * 0.007)), class_2433, class_2434, d9 * d10, d8 * d10, 0.0, 1.0, n4, n4, d3 * d4 * 0.065);
                                                    if (moduleArray == null) {
                                                        if (moduleArray == null) continue;
                                                        break;
                                                    }
                                                    break block50;
                                                }
                                            }
                                        }
                                        n8 = this.flag1 ? 1 : 0;
                                    }
                                    if (moduleArray != null) break block51;
                                    {
                                        block64: {
                                            if (n8 == 0) break block50;
                                            break block64;
                                        }
                                        this.fn1(class_2432.method_1019(class_2434.method_1021(-0.045 * d)).method_1020(class_2435.method_1021(0.004)), class_2433, class_2434, d9, d8, 0.0, 1.0, n2, n2, d3 * 0.42);
                                        if (moduleArray == null) break block52;
                                    }
                                }
                                n7 = 0;
                                n8 = 0;
                            }
                            while (n7 < 8) {
                                d10 = (double)n7 * Math.PI / 4.0;
                                class_243 class_2436 = class_2432.method_1019(class_2433.method_1021(Math.cos(d10) * 0.035 * d)).method_1019(class_2434.method_1021(Math.sin(d10) * 0.035 * d));
                                {
                                    this.fn1(class_2436, class_2433, class_2434, d9, d8, 0.0, 1.0, 2691385, 2691385, d3 * 0.8);
                                    ++n7;
                                    if (moduleArray == null) {
                                        if (moduleArray == null) continue;
                                        break;
                                    }
                                    break block53;
                                }
                            }
                        }
                        n7 = 0;
                    }
                    while (n7 < 24) {
                        int n9;
                        int n10;
                        double d12;
                        double d13;
                        double d14;
                        double d15;
                        class_243 class_2437;
                        class_243 class_2438;
                        class_243 class_2439;
                        block57: {
                            double d16;
                            block58: {
                                block55: {
                                    block56: {
                                        block65: {
                                            d10 = (double)n7 / 24.0;
                                            d16 = (double)(n7 + 1) / 24.0;
                                            renderHelper1 = this;
                                            if (moduleArray != null) break block54;
                                            class_2439 = class_2432;
                                            class_2438 = class_2433;
                                            class_2437 = class_2434;
                                            d15 = d9;
                                            d14 = d8;
                                            d13 = d10;
                                            d12 = d16;
                                            n10 = this.flag1 ? 1 : 0;
                                            if (moduleArray != null) break block55;
                                            break block65;
                                        }
                                        {
                                            block66: {
                                                if (n10 == 0) break block56;
                                                break block66;
                                            }
                                            n10 = RenderHelper1.fn1(this.fn65(n), this.fn3(n, n4, bl), d10);
                                            break block55;
                                        }
                                    }
                                    n10 = RenderHelper1.fn1(d10, d2, n, n2, n3, n4, bl);
                                }
                                n9 = this.flag1 ? 1 : 0;
                                if (moduleArray != null) break block57;
                                {
                                    block67: {
                                        if (n9 == 0) break block58;
                                        break block67;
                                    }
                                    n9 = RenderHelper1.fn1(this.fn65(n), this.fn3(n, n4, bl), d16);
                                    break block57;
                                }
                            }
                            n9 = RenderHelper1.fn1(d16, d2, n, n2, n3, n4, bl);
                        }
                        this.fn1(class_2439, class_2438, class_2437, d15, d14, d13, d12, n10, n9, d3);
                        ++n7;
                        if (moduleArray == null) continue;
                    }
                    this.fn1(class_45872, renderRecord2);
                    renderHelper1 = this;
                }
                ++this.longVal2;
            }
            catch (RuntimeException runtimeException) {
                block59: {
                    RenderHelper1 renderHelper1;
                    block60: {
                        {
                            {
                                renderHelper1 = this;
                                if (moduleArray != null) break block59;
                                if (!this.field4.fn698()) break block60;
                            }
                            this.field4.fn697();
                        }
                    }
                    renderHelper1 = this;
                }
                this.str1 = runtimeException.getMessage();
            }
        }
    }

    private int fn65(int n) {
        int n2;
        block6: {
            int n3;
            block4: {
                block5: {
                    Module[] moduleArray = LyricsRenderEngine.fn693();
                    {
                        {
                            n3 = this.flag2 ? 1 : 0;
                            if (moduleArray != null) break block4;
                            if (n3 == 0) break block5;
                        }
                        n2 = n;
                        break block6;
                    }
                }
                n3 = n;
            }
            n2 = RenderHelper1.fn1(n3, 0xFFFFFF, 0.42);
        }
        return n2;
    }

    private int fn3(int n, int n2, boolean n3) {
        int n4;
        block10: {
            int n5;
            block11: {
                block12: {
                    Module[] moduleArray;
                    block8: {
                        block9: {
                            moduleArray = LyricsRenderEngine.fn693();
                            {
                                {
                                    n5 = n3 ? 1 : 0;
                                    if (moduleArray != null) break block8;
                                    if (n5 != 0) break block9;
                                }
                                n4 = this.fn65(n);
                                break block10;
                            }
                        }
                        n5 = this.flag2 ? 1 : 0;
                    }
                    {
                        {
                            if (moduleArray != null) break block11;
                            if (n5 == 0) break block12;
                        }
                        n4 = n2;
                        break block10;
                    }
                }
                n5 = n2;
            }
            n4 = RenderHelper1.fn1(n5, 0xFFFFFF, 0.86);
        }
        return n4;
    }

    private static class_243 fn1(class_243 class_2432, class_243 class_2433, double d, class_243 class_2434) {
        return class_2433.method_1019(class_2432.method_1020(class_2433).method_1021(d)).method_1019(class_2434);
    }

    private class_243 fn1(class_243 class_2432, class_243 class_2433, class_243 class_2434, class_243 class_2435, double d, double d2, double d3, double d4) {
        return this.fn1(class_2432, class_2433, class_2434, class_2435, d, d3).method_1019(class_2434.method_1021((0.5 - d4) * d2));
    }

    private void fn1(class_243 class_2432, class_243 class_2433, class_243 class_2434, class_243 class_2435, double d, double d2, float[] fArray, int n, class_243 class_2436, double d3, class_243 class_2437, DoubleUnaryOperator doubleUnaryOperator, double d4) {
        double d5;
        double d6;
        int n2;
        double d7;
        double d8;
        double d9;
        double d10;
        double d11;
        Module[] moduleArray;
        block19: {
            block20: {
                double d12;
                block17: {
                    block18: {
                        double d13;
                        block15: {
                            block16: {
                                moduleArray = LyricsRenderEngine.fn693();
                                {
                                    {
                                        d13 = this.doubleVal4;
                                        if (moduleArray != null) break block15;
                                        if (!(d13 < 0.0)) break block16;
                                    }
                                    this.fn30(0.55);
                                }
                            }
                            d13 = fArray[n + 1];
                        }
                        d11 = d13;
                        d10 = fArray[n + 2];
                        d9 = fArray[n + 3];
                        d8 = fArray[n + 4];
                        {
                            double d14 = this.doubleVal3 - 1.2;
                            d12 = d14 == 0.0 ? 0 : (d14 < 0.0 ? -1 : 1);
                            if (moduleArray != null) break block17;
                            if (d12 >= 0) break block18;
                        }
                        d12 = 1.0;
                        break block17;
                    }
                    d12 = 0.0;
                }
                d7 = d12;
                {
                    {
                        n2 = 1;
                        d6 = d10;
                        d5 = d11;
                        if (moduleArray != null) break block19;
                        d6 = d6 - d5;
                        if (d7 == 0) break block20;
                    }
                    d5 = 160.0;
                    break block19;
                }
            }
            d5 = 48.0;
        }
        int n3 = Math.max(n2, (int)Math.ceil(d6 * d5));
        for (int i = 0; i < n3; ++i) {
            double d15;
            double d16;
            double d17 = d11 + (d10 - d11) * (double)i / (double)n3;
            double d18 = d11 + (d10 - d11) * (double)(i + 1) / (double)n3;
            class_243 class_2438 = RenderHelper1.fn1(this.fn1(class_2432, class_2433, class_2434, class_2435, d, d2, d17, d9), class_2436, d3, class_2437);
            class_243 class_2439 = RenderHelper1.fn1(this.fn1(class_2432, class_2433, class_2434, class_2435, d, d2, d17, d8), class_2436, d3, class_2437);
            class_243 class_24310 = RenderHelper1.fn1(this.fn1(class_2432, class_2433, class_2434, class_2435, d, d2, d18, d8), class_2436, d3, class_2437);
            class_243 class_24311 = RenderHelper1.fn1(this.fn1(class_2432, class_2433, class_2434, class_2435, d, d2, d18, d9), class_2436, d3, class_2437);
            this.field4.fn28(4, 6);
            int n4 = (int)doubleUnaryOperator.applyAsDouble(d17);
            int n5 = (int)doubleUnaryOperator.applyAsDouble(d18);
            {
                d16 = d7 != 0 ? d4 * this.fn13(d17, d11, d10) : d4;
            }
            double d19 = d16;
            {
                d15 = d7 != 0 ? d4 * this.fn13(d18, d11, d10) : d4;
            }
            double d20 = d15;
            int n6 = this.fn1(class_2438, (float)d17, (float)d9, n4, d19);
            int n7 = this.fn1(class_2439, (float)d17, (float)d8, n4, d19);
            int n8 = this.fn1(class_24310, (float)d18, (float)d8, n5, d20);
            int n9 = this.fn1(class_24311, (float)d18, (float)d9, n5, d20);
            this.field4.fn6(n6, n7, n8, n9);
            if (moduleArray == null) continue;
        }
    }

    /*
     * WARNING - void declaration
     */
    private void fn1(class_4587 class_45872, RenderRecord2 renderRecord2, class_243 class_2432, class_243 class_2433, class_243 class_2434, class_243 class_2435, double d2, double d3, double d4, double d5, int n, float[] fArray, class_243[] class_243Array, double[] dArray, class_243[] class_243Array2, double[] dArray2) {
        class_243 var35_26 = null;
        class_243[] var37_28 = null;
        class_243[] var38_29 = null;
        double[] var39_30 = null;
        double[] var40_31 = null;
        double[] var41_32 = null;
        double[] var42_33 = null;
        double var48_41 = 0.0;
        double var50_44 = 0.0;
        block26: {
            RenderRecord2 renderRecord22;
            double d6;
            int n3;
            Module[] moduleArray;
            float[] fArray2;
            block28: {
                boolean var24_21 = false;
                float[] fArray3;
                block27: {
                    fArray2 = this.map2.get(renderRecord2.mcObj1());
                    moduleArray = LyricsRenderEngine.fn693();
                    {
                        {
                            if (this.doubleVal2 <= 0.0) break block26;
                            fArray3 = fArray2;
                            if (moduleArray != null) break block27;
                        }
                        if (fArray3 == null) break block26;
                    }
                    fArray3 = fArray;
                }
                n3 = fArray3.length / 5;
                boolean n4 = false;
                for (int renderRecord222 = 0; renderRecord222 < n3; ++renderRecord222) {
                    boolean bl = false;
                    block29: {
                        {
                            {
                                double d7 = dArray2[renderRecord222] - 0.01;
                                d6 = d7 == 0.0 ? 0 : (d7 > 0.0 ? 1 : -1);
                                if (moduleArray != null) break block28;
                                if (moduleArray != null) break block29;
                            }
                            if (d6 <= 0) continue;
                        }
                        bl = true;
                    }
                    var24_21 = bl;
                    if (moduleArray == null) continue;
                }
                d6 = var24_21 ? 1 : 0;
            }
            if (d6 != 0 && (renderRecord22 = this.field3.fn1("glyph-solid-depth", () -> {
                BufferedImage bufferedImage = new BufferedImage(2, 2, 2);
                Module[] mArr = LyricsRenderEngine.fn693();
                int ni = 0;
                while (ni < 2) {
                    block5: {
                        for (int i = 0; i < 2; ++i) {
                            {
                                bufferedImage.setRGB(ni, i, -1);
                                if (mArr == null) {
                                    if (mArr == null) continue;
                                    break;
                                }
                                break block5;
                            }
                        }
                        ++ni;
                    }
                    if (mArr == null) continue;
                }
                return bufferedImage;
            })) != null) {
                Object objectArray;
                class_243 class_2436;
                block30: {
                    class_2436 = class_2435.method_1021(-this.doubleVal2 * 2.4 * d4);
                    int n2 = RenderHelper1.fn1(n, 1445157, 0.65);
                    this.field4.fn696();
                    for (int nArray = 0; nArray < n3; ++nArray) {
                        {
                            {
                                objectArray = dArray2;
                                if (moduleArray != null) break block30;
                                if (!(dArray2[nArray] > 0.01)) continue;
                            }
                            this.fn1(class_2432.method_1019(class_2436), class_2433, class_2434, class_2435, d2, d3, fArray, nArray * 5, class_243Array[nArray].method_1019(class_2436), dArray[nArray], class_243Array2[nArray], d -> n2, d5 * dArray2[nArray]);
                            continue;
                        }
                    }
                    this.fn1(class_45872, renderRecord2);
                    objectArray = this.map5.computeIfAbsent(renderRecord2.mcObj1(), class_29602 -> {
                        int[] nArray = new int[fArray2.length / 4];
                        Module[] mArr2 = LyricsRenderEngine.fn693();
                        int idx2 = 0;
                        block16: while (true) {
                            int cmp = idx2 + 3;
                            block17: while (cmp < fArray2.length) {
                                float f = (fArray2[idx2] + fArray2[idx2 + 2]) * 0.5f;
                                float f2 = (fArray2[idx2 + 1] + fArray2[idx2 + 3]) * 0.5f;
                                int n4 = -1;
                                for (int i = 0; i < n3; ++i) {
                                    float f3 = 0.0f;
                                    block22: {
                                        block21: {
                                            block20: {
                                                block19: {
                                                    float f4 = f - fArray[i * 5 + 1];
                                                    cmp = f4 == 0.0f ? 0 : (f4 > 0.0f ? 1 : -1);
                                                    if (mArr2 != null) continue block17;
                                                    {
                                                        {
                                                            if (mArr2 != null) break block19;
                                                            if (cmp < 0) continue;
                                                        }
                                                        float f5 = f - fArray[i * 5 + 2];
                                                        f3 = f5 == 0.0f ? 0 : (f5 < 0.0f ? -1 : 1);
                                                    }
                                                }
                                                {
                                                    {
                                                        if (mArr2 != null) break block20;
                                                        if (f3 > 0) continue;
                                                    }
                                                    float f6 = f2 - fArray[i * 5 + 3];
                                                    f3 = f6 == 0.0f ? 0 : (f6 > 0.0f ? 1 : -1);
                                                }
                                            }
                                            {
                                                {
                                                    if (mArr2 != null) break block21;
                                                    if (f3 < 0) continue;
                                                }
                                                float f7 = f2 - fArray[i * 5 + 4];
                                                f3 = f7 == 0.0f ? 0 : (f7 < 0.0f ? -1 : 1);
                                            }
                                        }
                                        {
                                            if (mArr2 != null) break block22;
                                            if (f3 > 0) continue;
                                        }
                                        f3 = i;
                                    }
                                    n4 = (int)f3;
                                    {
                                        if (mArr2 == null) break;
                                        if (mArr2 == null) continue;
                                        break;
                                    }
                                }
                                nArray[idx2 / 4] = n4;
                                idx2 += 4;
                                if (mArr2 == null) continue block16;
                            }
                            break;
                        }
                        return nArray;
                    });
                }
                int[] nArray = (int[])objectArray;
                this.field4.fn696();
                int n4 = 0;
                while (n4 + 3 < fArray2.length) {
                    block33: {
                        block34: {
                            int n5;
                            block31: {
                                block32: {
                                    {
                                        {
                                            {
                                                if (moduleArray != null) break block26;
                                                n5 = n4 / 4;
                                                if (moduleArray != null) break block31;
                                            }
                                            if (n5 >= nArray.length) break block32;
                                        }
                                        n5 = nArray[n4 / 4];
                                        break block31;
                                    }
                                }
                                n5 = -1;
                            }
                            int n6 = n5;
                            {
                                {
                                    if (moduleArray != null) break block33;
                                    if (n6 < 0) break block34;
                                }
                                if (dArray2[n6] <= 0.01) break block34;
                            }
                            class_243 class_2437 = RenderHelper1.fn1(this.fn1(class_2432, class_2433, class_2434, class_2435, d2, d3, fArray2[n4], fArray2[n4 + 1]), class_243Array[n6], dArray[n6], class_243Array2[n6]);
                            class_243 class_2438 = RenderHelper1.fn1(this.fn1(class_2432, class_2433, class_2434, class_2435, d2, d3, fArray2[n4 + 2], fArray2[n4 + 3]), class_243Array[n6], dArray[n6], class_243Array2[n6]);
                            double d8 = fArray2[n4 + 2] - fArray2[n4];
                            double d9 = fArray2[n4 + 3] - fArray2[n4 + 1];
                            double d10 = Math.max(1.0E-6, Math.hypot(d8, d9));
                            int n7 = RenderHelper1.fn1(n, 1247777, Math.max(0.2, Math.min(0.75, 0.48 + (d8 * 0.2 + d9 * 0.25) / d10)));
                            double d11 = d5 * dArray2[n6];
                            this.field4.fn28(4, 6);
                            int n8 = this.fn1(class_2437, 0.5f, 0.5f, n7, d11);
                            int n9 = this.fn1(class_2438, 0.5f, 0.5f, n7, d11);
                            int n10 = this.fn1(class_2438.method_1019(class_2436), 0.5f, 0.5f, n7, d11);
                            int n11 = this.fn1(class_2437.method_1019(class_2436), 0.5f, 0.5f, n7, d11);
                            this.field4.fn6(n8, n9, n10, n11);
                            ++this.longVal1;
                        }
                        n4 += 4;
                    }
                    if (moduleArray == null) continue;
                }
                this.fn1(class_45872, renderRecord22);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    public void fn1(class_4587 var1_1, RenderRecord2 var2_2, class_243 var3_3, class_243 var4_4, class_243 var5_5, double var6_6, double var8_7, double var10_8, int var12_9, int var13_10, int var14_11, int var15_12, boolean var16_13, double var17_14, boolean var19_15, int var20_16, double var21_17, double[] var23_18, int var24_19, double var25_20, double var27_21) {
      double var48_41 = 0.0;
      double cfr_temp_0 = 0.0;
      double cfr_temp_1 = 0.0;
      double cfr_temp_2 = 0.0;
      double cfr_temp_3 = 0.0;
      double cfr_temp_4 = 0.0;
      double v25 = 0.0;
      double var50_44 = 0.0;
      double var47_48 = 0.0;
      int v24 = 0;
      int var36_27 = 0;
      double v15 = 0.0;
      double v18 = 0.0;
      float[] var30_23 = null;
      int var44_35 = 0;
      double var45_39 = 0.0;
      double var54_46 = 0.0;
      Object v0 = null;
      float[] v2 = null;
      int v12 = 0;
      double v16 = 0.0;
      double v19 = 0.0;
      double v21 = 0.0;
      double v27 = 0.0;
      double v28 = 0.0;
      double v30 = 0.0;
      int v35 = 0;
      int v38 = 0;
      int v43 = 0;
      double v46 = 0.0;
      RenderHelper1 v50 = null;
      double v8 = 0.0;
      Module[] var29_22 = null;
      double var31_24 = 0.0;
      double var33_25 = 0.0;
      class_243 var35_26 = null;
      class_243[] var37_28 = null;
      class_243[] var38_29 = null;
      double[] var39_30 = null;
      double[] var40_31 = null;
      double[] var41_32 = null;
      double[] var42_33 = null;
      double[] v23 = null;
      int var43_34 = 0;
      RenderRecord2 var44_36 = null;
      int var45_38 = 0;
      double var46_40 = 0.0;
      int var48_42 = 0;
      double var52_45 = 0.0;
      double var56_47 = 0.0;
        block78: {
            block79: {
                block108: {
                    block77: {
                        block106: {
                            block105: {
                                block76: {
                                    block74: {
                                        block75: {
                                            var29_22 = LyricsRenderEngine.fn693();
                                            v0 = var2_2;
                                            if (var29_22 != null) break block74;
                                            {
                                                block104: {
                                                    if (v0 != null) break block75;
                                                    break block104;
                                                }
                                                v2 = null;
                                                break block76;
                                            }
                                        }
                                        v0 = this.map4.get(var2_2.mcObj1());
                                    }
                                    v2 = (float[])v0;
                                }
                                var30_23 = v2;
                                if (var30_23 == null || var30_23.length < 5) {
                                    break block77;
                                }
                                if (var23_18 == null) {
                                    this.fn1(var1_1, var2_2, var3_3, var4_4, var5_5, var6_6, var8_7, var10_8, var12_9, var13_10, var14_11, var15_12, var16_13, var17_14, var19_15, var20_16, var21_17);
                                }
                            }
                            if (false) {
                    }
                    if (var29_22 == null) break block78;
lbl49:


                    cfr_temp_0 = var10_8 - 0.003;
                    v8 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                    if (var29_22 != null) break block79;
                }
                {
                    block109: {
                        if (v8 < 0) break block78;
                    }
                    v8 = var2_2.intVal2();
                }
            }
            var31_24 = (double)v8 / 192.0 * 2.4 * var6_6;
            var33_25 = (double)var2_2.intVal1() / 192.0 * 2.4 * var6_6;
            var35_26 = var4_4.method_1036(var5_5).method_1029();
            var36_27 = var30_23.length / 5;
            var37_28 = new class_243[var36_27];
            var38_29 = new class_243[var36_27];
            var39_30 = new double[var36_27];
            var40_31 = new double[var36_27];
            var41_32 = new double[var36_27];
            var42_33 = new double[var36_27];
            var43_34 = RenderHelper1.fn1(var15_12, 0xFFFFFF, 0.38);
            for (var44_35 = 0; var44_35 < var36_27; ++var44_35) {
                block88: {
                    block86: {
                        block87: {
                            block85: {
                                block83: {
                                    block84: {
                                        block82: {
                                            block81: {
                                                var45_38 = (int)var30_23[var44_35 * 5];
                                                v12 = (int)(var45_38);
                                                if (v12 >= 0 && var45_38 < var23_18.length) {
                                                    v16 = var23_18[var45_38];
                                                } else {
                                                    v16 = 1.0;
                                                }
                                        }
                                        var46_40 = v16;
                                        var48_41 = 1.0 - Math.pow(1.0 - var46_40, 3.0);
                                        var50_44 = var46_40 - 1.0;
                                        v18 = var46_40;
                                        v19 = 0.0;
                                        if (var29_22 == null && v18 <= v19) {
                                            v21 = 0.0;
                                            break block85;
                                        }
                                    }
                                    v18 = 1.0 + 2.4 * var50_44 * var50_44 * var50_44;
                                    v19 = 1.4 * var50_44 * var50_44;
                                }
                                v21 = v18 + v19;
                            }
                            var52_45 = v21;
                            {
                                v23 = var42_33;
                                v24 = var44_35;
                                v25 = var45_38 == var24_19 ? 1.0 : 0.0;
                            }
                            v23[v24] = v25;
                            var41_32[var44_35] = var48_41;
                            var40_31[var44_35] = var25_20 + (1.0 - var25_20) * var48_41;
                            var37_28[var44_35] = this.fn1(var3_3, var4_4, var5_5, var35_26, var33_25, var31_24, (double)(var30_23[var44_35 * 5 + 1] + var30_23[var44_35 * 5 + 2]) * 0.5, (double)(var30_23[var44_35 * 5 + 3] + var30_23[var44_35 * 5 + 4]) * 0.5);
                            v27 = var46_40;
                            v28 = 0.0;
                            if (var29_22 != null) break block86;
                            {
                                block112: {
                                    if (!(v27 <= v28)) break block87;
                                    break block112;
                                }
                                v30 = 1.0;
                                break block88;
                            }
                        }
                        v27 = 0.5;
                        v28 = 0.5 * var52_45;
                    }
                    v30 = v27 + v28;
                }
                var54_46 = v30;
                var39_30[var44_35] = (1.0 + (var54_46 - 1.0) * var27_21) * (1.0 + 0.07 * var42_33[var44_35] * Math.min(1.0, var27_21));
                var56_47 = (double)(var30_23[var44_35 * 5 + 4] - var30_23[var44_35 * 5 + 3]) * var31_24;
                var38_29[var44_35] = var5_5.method_1021(-(1.0 - var48_41) * var56_47 * 0.42 * var27_21 + var42_33[var44_35] * var56_47 * 0.04);
                if (var29_22 == null) continue;
            }
            try {
                block92: {
                    block89: {
                        block91: {
                            block90: {
                                this.fn1(var1_1, var2_2, var3_3, var4_4, var5_5, var35_26, var33_25, var31_24, var6_6, var10_8, var12_9, var30_23, var37_28, var39_30, var38_29, var41_32);
                                v12 = var19_15 ? 1 : 0;
lbl166:


                                {
                                    if (var29_22 != null) break block89;
                                    if (v12 == 0) break block90;
                                }
                                var44_36 = this.field3.fn1("rounded-panel", RenderHelper1::fn660);
                                if (var29_22 != null) break block91;
                                {
                                    block113: {
                                        if (var44_36 == null) break block90;
                                        break block113;
                                    }
                                    this.field4.fn696();
                                    this.fn1(var3_3.method_1020(var35_26.method_1021(0.06)), var4_4, var5_5, var33_25 + 1.4 * var6_6, var31_24 + 0.7 * var6_6, 0.0, 1.0, var20_16, var20_16, var10_8 * var21_17);
                                    this.fn1(var1_1, var44_36);
                                }
                            }
                            this.field4.fn696();
                        }
                        v12 = var44_35 = 0;
                    }
                    while (var44_35 < var36_27) {
                        block99: {
                            block98: {
                                block97: {
                                    block93: {
                                        block94: {
                                            block115: {
                                                block114: {
                                                    cfr_temp_1 = var17_14 - 0.0;
                                                    v35 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                                    if (var29_22 != null) break block92;
                                                    if (var29_22 != null) break block93;
                                                    break block114;
                                                }
                                                if (v35 <= 0) break block94;
                                                break block115;
                                            }
                                            {
                                                block116: {
                                                    cfr_temp_2 = var41_32[var44_35] - 0.01;
                                                    v38 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                                    if (var29_22 != null) break block93;
                                                    break block116;
                                                }
                                                if (v38 <= 0) break block94;
                                            }
                                            for (var45_38 = 3; var45_38 >= 1; --var45_38) {
                                                block95: {
                                                    block96: {
                                                        var46_40 = 1.0 + (double)var45_38 * (0.03 + 0.03 * var42_33[var44_35]);
                                                        cfr_temp_3 = var42_33[var44_35] - 0.0;
                                                        v38 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
                                                        if (var29_22 != null) break block93;
                                                        {
                                                            block117: {
                                                                if (var29_22 != null) break block95;
                                                                break block117;
                                                            }
                                                            if (v38 <= 0) break block96;
                                                        }
                                                        v43 = var43_34;
                                                        break block95;
                                                    }
                                                    v43 = var15_12;
                                                }
                                                int var48_42_f = v43;
                                                this.fn1(var3_3, var4_4, var5_5, var35_26, var33_25, var31_24, var30_23, var44_35 * 5, var37_28[var44_35], var39_30[var44_35] * var46_40, var38_29[var44_35].method_1020(var35_26.method_1021((double)var45_38 * 0.007)), d -> RenderHelper1.fn6(var48_42_f, d), var10_8 * var17_14 * (0.065 + 0.09 * var42_33[var44_35]) * var41_32[var44_35]);
                                                if (var29_22 == null) continue;
                                            }
                                        }
                                        v38 = (cfr_temp_4 = var40_31[var44_35] - 0.003) == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                                    }
                                    {
                                        if (var29_22 != null) break block97;
                                        if (v38 <= 0) break block98;
                                    }
                                    v38 = var45_38 = 0;
                                }
                                while (var45_38 < 8) {
                                    var46_40 = (double)var45_38 * 3.141592653589793 / 4.0;
                                    class_243 var48_43 = var38_29[var44_35].method_1019(var4_4.method_1021(Math.cos(var46_40) * 0.035 * var6_6)).method_1019(var5_5.method_1021(Math.sin(var46_40) * 0.035 * var6_6));
                                    {
                                        this.fn1(var3_3, var4_4, var5_5, var35_26, var33_25, var31_24, var30_23, var44_35 * 5, var37_28[var44_35], var39_30[var44_35], var48_43, RenderHelper1::fn32, var10_8 * 0.8 * var40_31[var44_35] * (0.35 + 0.65 * var41_32[var44_35]));
                                        ++var45_38;
                                        if (var29_22 == null) {
                                            if (var29_22 == null) continue;
                                            break;
                                        }
                                        break block99;
                                    }
                                }
                            }
                            ++var44_35;
                        }
                        if (var29_22 == null) continue;
                    }
                    v35 = var44_35 = 0;
                }
                while (var44_35 < var36_27) {
                    block101: {
                        block100: {
                            block118: {
                                if (var29_22 != null) break block78;
                                v46 = var40_31[var44_35];
                                if (var29_22 != null) break block100;
                                break block118;
                            }
                            {
                                block119: {
                                    if (v46 <= 0.003) break block101;
                                    break block119;
                                }
                                v46 = var41_32[var44_35];
                            }
                        }
                        double var45_39_f = v46;
                        double var47_48_f = var42_33[var44_35];
                        var fVar16_13 = var16_13;
                        var fVar43_34 = var43_34;
                        this.fn1(var3_3, var4_4, var5_5, var35_26, var33_25, var31_24, var30_23, var44_35 * 5, var37_28[var44_35], var39_30[var44_35], var38_29[var44_35], d -> RenderHelper1.fn1(var8_7, var12_9, var13_10, var14_11, var15_12, fVar16_13, var45_39_f, fVar43_34, var47_48_f, d), var10_8 * var40_31[var44_35]);
                    }
                    ++var44_35;
                    if (var29_22 == null) continue;
                }
                this.fn1(var1_1, var2_2);
                ++this.longVal2;
            }
            catch (RuntimeException var44_37) {
                block102: {
                    block103: {
                        {
                            {
                                v50 = this;
                                if (var29_22 != null) break block102;
                                if (!v50.field4.fn698()) break block103;
                            }
                            this.field4.fn697();
                        }
                    }
                    v50 = this;
                }
                v50.str1 = var44_37.getMessage();
            }
        }
    }
    }
    }
    }

    public float[] fn2(RenderRecord2 renderRecord2) {
        float[] fArray;
        block6: {
            Object object;
            block4: {
                block5: {
                    Module[] moduleArray = LyricsRenderEngine.fn693();
                    {
                        {
                            object = renderRecord2;
                            if (moduleArray != null) break block4;
                            if (object != null) break block5;
                        }
                        fArray = null;
                        break block6;
                    }
                }
                object = this.map4.get(renderRecord2.mcObj1());
            }
            fArray = (float[])object;
        }
        return fArray;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void fn1(class_4587 class_45872, RenderRecord2 renderRecord2, int n, int n2, class_243 class_2432, class_243 class_2433, class_243 class_2434, double d4, double d5, double d6, int n3, int n4, int n5, int n6, boolean bl, double d7, double d8, boolean bl2, double d9) {
        double d10;
        double d11;
        Module[] moduleArray;
        block95: {
            block97: {
                float f;
                float f2;
                int n7;
                int n8;
                double d12;
                class_243 class_2435;
                double d13;
                double d14;
                class_243 class_2436;
                float[] fArray;
                class_243 class_2437;
                double d15;
                double d16;
                block96: {
                    float f3;
                    float f4;
                    block81: {
                        RenderHelper1 renderHelper1;
                        block94: {
                            block93: {
                                double d17 = 0.0;
                                int n9;
                                double d18;
                                class_243 class_2438;
                                double d19;
                                block89: {
                                    double d20;
                                    block90: {
                                        block82: {
                                            double d21;
                                            block84: {
                                                block83: {
                                                    Object object;
                                                    float[] fArray2;
                                                    block80: {
                                                        double d22;
                                                        double d23;
                                                        int n10;
                                                        block79: {
                                                            double d24;
                                                            block78: {
                                                                double d25;
                                                                block77: {
                                                                    block76: {
                                                                        block101: {
                                                                            fArray2 = this.fn2(renderRecord2);
                                                                            moduleArray = LyricsRenderEngine.fn693();
                                                                            if (fArray2 == null) return;
                                                                            double d26 = d6 - 0.003;
                                                                            d25 = d26 == 0.0 ? 0 : (d26 < 0.0 ? -1 : 1);
                                                                            if (moduleArray != null) break block76;
                                                                            break block101;
                                                                        }
                                                                        {
                                                                            block102: {
                                                                                if (d25 < 0) return;
                                                                                break block102;
                                                                            }
                                                                            double d27 = d8 - 0.0;
                                                                            d25 = d27 == 0.0 ? 0 : (d27 < 0.0 ? -1 : 1);
                                                                        }
                                                                    }
                                                                    if (moduleArray != null) break block77;
                                                                    {
                                                                        block103: {
                                                                            if (d25 <= 0) return;
                                                                            break block103;
                                                                        }
                                                                        d25 = fArray2.length / 5;
                                                                    }
                                                                }
                                                                d24 = d25;
                                                                {
                                                                    n10 = n;
                                                                    if (moduleArray != null) break block78;
                                                                    if (n10 < 0) return;
                                                                }
                                                                n10 = n2;
                                                            }
                                                            d23 = d24;
                                                            if (moduleArray != null) break block79;
                                                            {
                                                                block104: {
                                                                    if (n10 >= d23) return;
                                                                    break block104;
                                                                }
                                                                n10 = n2;
                                                                d23 = n;
                                                            }
                                                        }
                                                        if (n10 < d23) return;
                                                        d11 = this.doubleVal4;
                                                        this.fn30(0.0);
                                                        d16 = (double)renderRecord2.intVal2() / 192.0 * 2.4 * d4;
                                                        d15 = (double)renderRecord2.intVal1() / 192.0 * 2.4 * d4;
                                                        class_2437 = class_2433.method_1036(class_2434).method_1029();
                                                        f4 = Float.MAX_VALUE;
                                                        f3 = 0.0f;
                                                        for (int i = n; i <= n2; ++i) {
                                                            f4 = Math.min(f4, fArray2[i * 5 + 3]);
                                                            f3 = Math.max(f3, fArray2[i * 5 + 4]);
                                                            if (moduleArray == null) continue;
                                                        }
                                                        fArray = new float[]{fArray2[n * 5], fArray2[n * 5 + 1], fArray2[n2 * 5 + 2], f4, f3};
                                                        double d28 = (double)(fArray[1] + fArray[2]) * 0.5;
                                                        double d29 = (double)(f4 + f3) * 0.5;
                                                        class_2436 = class_2432.method_1020(class_2433.method_1021((d28 - 0.5) * d15)).method_1020(class_2434.method_1021((0.5 - d29) * d16));
                                                        double d30 = Math.max(0.0, Math.min(1.0, d8));
                                                        double d31 = 1.0 - Math.pow(1.0 - d30, 3.0);
                                                        double d32 = d30 - 1.0;
                                                        double d33 = 1.0 + 2.4 * d32 * d32 * d32 + 1.4 * d32 * d32;
                                                        {
                                                            d22 = bl2 ? 1.0 : 0.0;
                                                        }
                                                        d14 = d22;
                                                        double d34 = 0.5 + 0.5 * d33;
                                                        d19 = (1.0 + (d34 - 1.0) * d9) * (1.0 + 0.07 * d14 * Math.min(1.0, d9));
                                                        class_2438 = class_2434.method_1021(-(1.0 - d31) * (double)(f3 - f4) * d16 * 0.42 * d9 + d14 * (double)(f3 - f4) * d16 * 0.04);
                                                        d18 = d6 * d31;
                                                        n9 = RenderHelper1.fn1(n6, 0xFFFFFF, 0.38);
                                                        object = this;
                                                        if (moduleArray != null) break block80;
                                                        {
                                                            block105: {
                                                                if (((RenderHelper1)object).flag1) break block81;
                                                                break block105;
                                                            }
                                                            object = this.map2.get(renderRecord2.mcObj1());
                                                        }
                                                    }
                                                    float[] fArray3 = (float[])object;
                                                    double d35 = this.doubleVal2 - 0.0;
                                                    d20 = d35 == 0.0 ? 0 : (d35 > 0.0 ? 1 : -1);
                                                    if (moduleArray != null) break block82;
                                                    {
                                                        block106: {
                                                            if (d20 <= 0) break block83;
                                                            break block106;
                                                        }
                                                        if (fArray3 == null) break block83;
                                                    }
                                                    RenderRecord2 renderRecord22 = this.field3.fn1("glyph-solid-depth", () -> {
                                                        BufferedImage bufferedImage = new BufferedImage(2, 2, 2);
                                                        int n_l = 0;
                                                        Module[] moduleArray_l = LyricsRenderEngine.fn693();
                                                        while (n_l < 2) {
                                                            block5: {
                                                                for (int i = 0; i < 2; ++i) {
                                                                    {
                                                                        bufferedImage.setRGB(n_l, i, -1);
                                                                        if (moduleArray_l == null) {
                                                                            if (moduleArray_l == null) continue;
                                                                            break;
                                                                        }
                                                                        break block5;
                                                                    }
                                                                }
                                                                ++n_l;
                                                            }
                                                            if (moduleArray_l == null) continue;
                                                        }
                                                        return bufferedImage;
                                                    });
                                                    {
                                                        if (moduleArray != null) break block84;
                                                        if (renderRecord22 == null) break block83;
                                                    }
                                                    class_243 class_2439 = class_2437.method_1021(-this.doubleVal2 * 2.4 * d4);
                                                    int n11 = RenderHelper1.fn1(n3, 1445157, 0.65);
                                                    this.field4.fn696();
                                                    this.fn1(class_2436.method_1019(class_2439), class_2433, class_2434, class_2437, d15, d16, fArray, 0, class_2432.method_1019(class_2439), d19, class_2438, d -> n11, d18);
                                                    this.fn1(class_45872, renderRecord2);
                                                    int[] nArray = this.fn1(renderRecord2, fArray3, fArray2);
                                                    this.field4.fn696();
                                                    int n12 = 0;
                                                    while (n12 + 3 < fArray3.length) {
                                                        block87: {
                                                            block88: {
                                                                int n13 = -1;
                                                                block85: {
                                                                    block86: {
                                                                        block107: {
                                                                            d20 = n12 / 4;
                                                                            if (moduleArray != null) break block82;
                                                                            if (moduleArray != null) break block85;
                                                                            break block107;
                                                                        }
                                                                        {
                                                                            block108: {
                                                                                if (d20 >= nArray.length) break block86;
                                                                                break block108;
                                                                            }
                                                                            n13 = nArray[n12 / 4];
                                                                            break block85;
                                                                        }
                                                                    }
                                                                    n13 = -1;
                                                                }
                                                                int var68_59 = n13;
                                                                if (moduleArray != null) break block87;
                                                                {
                                                                    block109: {
                                                                        if (var68_59 < n) break block88;
                                                                        break block109;
                                                                    }
                                                                    if (var68_59 > n2) break block88;
                                                                }
                                                                class_243 class_24310 = RenderHelper1.fn1(this.fn1(class_2436, class_2433, class_2434, class_2437, d15, d16, fArray3[n12], fArray3[n12 + 1]), class_2432, d19, class_2438);
                                                                class_243 class_24311 = RenderHelper1.fn1(this.fn1(class_2436, class_2433, class_2434, class_2437, d15, d16, fArray3[n12 + 2], fArray3[n12 + 3]), class_2432, d19, class_2438);
                                                                double d36 = fArray3[n12 + 2] - fArray3[n12];
                                                                double d37 = fArray3[n12 + 3] - fArray3[n12 + 1];
                                                                double d38 = Math.max(1.0E-6, Math.hypot(d36, d37));
                                                                int n14 = RenderHelper1.fn1(n3, 1247777, Math.max(0.2, Math.min(0.75, 0.48 + (d36 * 0.2 + d37 * 0.25) / d38)));
                                                                this.field4.fn28(4, 6);
                                                                int n15 = this.fn1(class_24310, 0.5f, 0.5f, n14, d18);
                                                                int n16 = this.fn1(class_24311, 0.5f, 0.5f, n14, d18);
                                                                int n17 = this.fn1(class_24311.method_1019(class_2439), 0.5f, 0.5f, n14, d18);
                                                                int n18 = this.fn1(class_24310.method_1019(class_2439), 0.5f, 0.5f, n14, d18);
                                                                this.field4.fn6(n15, n16, n17, n18);
                                                                ++this.longVal1;
                                                            }
                                                            n12 += 4;
                                                        }
                                                        if (moduleArray == null) continue;
                                                    }
                                                    this.fn1(class_45872, renderRecord22);
                                                }
                                                this.field4.fn696();
                                            }
                                            d20 = (d21 = d7 - 0.0) == 0.0 ? 0 : (d21 > 0.0 ? 1 : -1);
                                        }
                                        {
                                            if (moduleArray != null) break block89;
                                            if (d20 <= 0) break block90;
                                        }
                                        for (d17 = (double)3; d17 >= 1.0; --d17) {
                                            int n19 = 0;
                                            double d39;
                                            block91: {
                                                block92: {
                                                    d39 = 1.0 + (double)d17 * (0.03 + 0.03 * d14);
                                                    d20 = bl2 ? 1 : 0;
                                                    if (moduleArray != null) break block89;
                                                    {
                                                        block110: {
                                                            if (moduleArray != null) break block91;
                                                            break block110;
                                                        }
                                                        if (d20 == 0) break block92;
                                                    }
                                                    n19 = n9;
                                                    break block91;
                                                }
                                                n19 = n6;
                                            }
                                            int var66_55 = n19;
                                            this.fn1(class_2436, class_2433, class_2434, class_2437, d15, d16, fArray, 0, class_2432, d19 * d39, class_2438.method_1020(class_2437.method_1021((double)d17 * 0.007)), arg_0 -> RenderHelper1.fn4((int)var66_55, arg_0), d18 * d7 * (0.065 + 0.09 * d14));
                                            if (moduleArray == null) continue;
                                        }
                                    }
                                    d17 = 0.0;
                                    d20 = 0;
                                }
                                while (d17 < 8) {
                                    double d40 = (double)d17 * Math.PI / 4.0;
                                    class_243 class_24312 = class_2438.method_1019(class_2433.method_1021(Math.cos(d40) * 0.035 * d4)).method_1019(class_2434.method_1021(Math.sin(d40) * 0.035 * d4));
                                    {
                                        this.fn1(class_2436, class_2433, class_2434, class_2437, d15, d16, fArray, 0, class_2432, d19, class_24312, d -> 2691385.0, d18 * 0.8);
                                        ++d17;
                                        if (moduleArray == null) {
                                            if (moduleArray == null) continue;
                                            break;
                                        }
                                        break block93;
                                    }
                                }
                                {
                                    int finalN6 = n6;
                                    this.fn1(class_2436, class_2433, class_2434, class_2437, d15, d16, fArray, 0, class_2432, d19, class_2438, d3 -> {
                                        int n6_l = RenderHelper1.fn1(d3, d5, n3, n4, n5, finalN6, bl);
                                        return RenderHelper1.fn1(n6_l, n9, 0.45 * d14);
                                    }, d18);
                                    this.fn1(class_45872, renderRecord2);
                                    renderHelper1 = this;
                                    if (moduleArray != null) break block94;
                                    ++this.longVal2;
                                }
                            }
                            {
                                if (!(d11 >= 0.0)) return;
                                renderHelper1 = this;
                            }
                        }
                        this.fn30(d11);
                        return;
                    }
                    double d41 = (fArray[2] - fArray[1]) * (float)renderRecord2.intVal1();
                    this.doubleVal3 = Math.min(2.0, Math.max(0.0, d8) / Math.max(1.0, d41 / 650.0));
                    d13 = d6 * Math.min(1.0, Math.max(0.0, d8) * 3.0);
                    double d42 = 1.0 - Math.min(1.0, this.doubleVal3);
                    class_2435 = class_2434.method_1021(-d42 * d42 * (double)(f3 - f4) * d16 * 0.18 * d9 + d14 * (double)(f3 - f4) * d16 * 0.03);
                    d12 = 1.0 + 0.05 * d14;
                    n8 = this.fn65(n3);
                    n7 = this.fn3(n3, n6, bl);
                    f2 = fArray[1];
                    f = Math.max(1.0E-6f, fArray[2] - fArray[1]);
                    {
                        this.field4.fn696();
                        double d43 = d7 - 0.0;
                        d10 = d43 == 0.0 ? 0 : (d43 > 0.0 ? 1 : -1);
                        if (moduleArray != null) break block95;
                        if (d10 <= 0) break block96;
                    }
                    for (int i = 3; i >= 1; --i) {
                        {
                            this.fn1(class_2436, class_2433, class_2434, class_2437, d15, d16, fArray, 0, class_2432, d12 * (1.0 + (double)i * 0.04), class_2435.method_1020(class_2437.method_1021((double)i * 0.007)), d -> n5, d13 * d7 * (0.09 + 0.06 * d14));
                            if (moduleArray == null) {
                                if (moduleArray == null) continue;
                                break;
                            }
                            break block97;
                        }
                    }
                }
                this.fn1(class_2436, class_2433, class_2434, class_2437, d15, d16, fArray, 0, class_2432, d12, class_2435.method_1019(class_2434.method_1021(-0.045 * d4)).method_1020(class_2437.method_1021(0.004)), d -> n4, d13 * 0.42);
                this.fn1(class_2436, class_2433, class_2434, class_2437, d15, d16, fArray, 0, class_2432, d12, class_2435, d2 -> {
                    double d3 = Math.max(0.0, Math.min(1.0, (d2 - (double)f2) / (double)f));
                    return RenderHelper1.fn1(RenderHelper1.fn1(n8, n7, d3), 0xFFFFFF, 0.35 * d14);
                }, d13);
                this.fn1(class_45872, renderRecord2);
                ++this.longVal2;
                this.doubleVal3 = 2.0;
            }
            {
                if (moduleArray != null) return;
                double d44 = d11 - 0.0;
                d10 = d44 == 0.0 ? 0 : (d44 > 0.0 ? 1 : -1);
            }
        }
        try {
            if (d10 < 0) return;
            this.fn30(d11);
            return;
        }
        catch (RuntimeException runtimeException) {
            RenderHelper1 renderHelper1;
            block100: {
                int n20;
                block98: {
                    try {
                        block99: {
                            n20 = this.field4.fn698() ? 1 : 0;
                            if (moduleArray != null) break block98;
                            {
                                block111: {
                                    if (n20 == 0) break block99;
                                    break block111;
                                }
                                this.field4.fn697();
                            }
                        }
                        renderHelper1 = this;
                        if (moduleArray != null) break block100;
                        this.str1 = runtimeException.getMessage();
                    }
                    catch (Throwable throwable) {
                        {
                            if (!(d11 >= 0.0)) throw throwable;
                            this.fn30(d11);
                            throw throwable;
                        }
                    }
                    double d45 = d11 - 0.0;
                    n20 = d45 == 0.0 ? 0 : (d45 > 0.0 ? 1 : -1);
                }
                if (n20 < 0) return;
                renderHelper1 = this;
            }
            this.fn30(d11);
            return;
        }
    }

    private double fn13(double d, double d2, double d3) {
        double d4 = (d - d2) / Math.max(1.0E-6, d3 - d2);
        double d5 = 0.16;
        double d6 = (this.doubleVal3 * (1.0 + d5) - d4) / d5;
        d6 = Math.max(0.0, Math.min(1.0, d6));
        return d6 * d6 * (3.0 - 2.0 * d6);
    }

    private int[] fn1(RenderRecord2 renderRecord2, float[] fArray, float[] fArray2) {
        int n = fArray2.length / 5;
        return this.map5.computeIfAbsent(renderRecord2.mcObj1(), class_29602 -> {
            int[] nArray = new int[fArray.length / 4];
            Module[] moduleArray = LyricsRenderEngine.fn693();
            int n2 = 0;
            block16: while (true) {
                int n3 = n2 + 3;
                block17: while (n3 < fArray.length) {
                    float f = (fArray[n2] + fArray[n2 + 2]) * 0.5f;
                    float f2 = (fArray[n2 + 1] + fArray[n2 + 3]) * 0.5f;
                    int n4 = -1;
                    for (int i = 0; i < n; ++i) {
                        float f3 = 0.0f;
                        block22: {
                            block21: {
                                block20: {
                                    block19: {
                                        float f4 = f - fArray2[i * 5 + 1];
                                        n3 = f4 == 0.0f ? 0 : (f4 > 0.0f ? 1 : -1);
                                        if (moduleArray != null) continue block17;
                                        {
                                            {
                                                if (moduleArray != null) break block19;
                                                if (n3 < 0) continue;
                                            }
                                            float f5 = f - fArray2[i * 5 + 2];
                                            f3 = f5 == 0.0f ? 0 : (f5 < 0.0f ? -1 : 1);
                                        }
                                    }
                                    {
                                        {
                                            if (moduleArray != null) break block20;
                                            if (f3 > 0) continue;
                                        }
                                        float f6 = f2 - fArray2[i * 5 + 3];
                                        f3 = f6 == 0.0f ? 0 : (f6 > 0.0f ? 1 : -1);
                                    }
                                }
                                {
                                    {
                                        if (moduleArray != null) break block21;
                                        if (f3 < 0) continue;
                                    }
                                    float f7 = f2 - fArray2[i * 5 + 4];
                                    f3 = f7 == 0.0f ? 0 : (f7 < 0.0f ? -1 : 1);
                                }
                            }
                            {
                                if (moduleArray != null) break block22;
                                if (f3 > 0) continue;
                            }
                            f3 = i;
                        }
                        n4 = (int)f3;
                        {
                            if (moduleArray == null) break;
                            if (moduleArray == null) continue;
                            break;
                        }
                    }
                    nArray[n2 / 4] = n4;
                    n2 += 4;
                    if (moduleArray == null) continue block16;
                }
                break;
            }
            return nArray;
        });
    }

    @Override
    public void close() {
        this.field3.close();
        this.map2.clear();
        this.map1.clear();
        this.map4.clear();
        this.map3.clear();
        this.map5.clear();
    }

    private static /* synthetic */ double fn4(int n, double d) {
        return n;
    }

    private static /* synthetic */ double fn1(double d, int n, int n2, int n3, int n4, boolean bl, double d2, int n5, double d3, double d4) {
        int n6 = RenderHelper1.fn1(d4, d, n, n2, n3, n4, bl);
        n6 = RenderHelper1.fn1(RenderHelper1.fn1(n6, n2, 0.55), n6, d2);
        return RenderHelper1.fn1(n6, n5, 0.6 * d3);
    }

    private static /* synthetic */ double fn32(double d) {
        return 2691385.0;
    }

    private static /* synthetic */ double fn6(int n, double d) {
        return n;
    }

    private static /* synthetic */ BufferedImage fn660() {
        BufferedImage bufferedImage = new BufferedImage(256, 128, 2);
        Graphics2D graphics2D = bufferedImage.createGraphics();
        graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        graphics2D.setColor(Color.WHITE);
        graphics2D.fillRoundRect(1, 1, 254, 126, 18, 18);
        graphics2D.dispose();
        return bufferedImage;
    }

    /*
     * Unable to fully structure code
     */
    static {
        intVal2 = 2;
        intVal1 = 58;
        field1 = RenderHelper1.fn20(false);
        field2 = RenderHelper1.fn20(true);
    }

    private static RuntimeException fn6(RuntimeException runtimeException) {
        return runtimeException;
    }

    private static int fn23(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3E7B;
        if (arr5[n2] == null) {
            RenderHelper1.arr5[n2] = (int)(arr4[n2] ^ l);
        }
        return arr5[n2];
    }
}

