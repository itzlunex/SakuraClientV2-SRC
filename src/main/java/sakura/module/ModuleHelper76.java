/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  net.fabricmc.loader.api.FabricLoader
 *  net.minecraft.class_11905
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 *  net.minecraft.class_2561
 *  net.minecraft.class_332
 *  net.minecraft.class_437
 */
package sakura.module;

import com.google.gson.JsonObject;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import javax.imageio.ImageIO;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import sakura.hud.SakuraPaths;
import sakura.math.SakuraBootstrap;
import sakura.module.ModuleApi1;
import sakura.module.ModuleHelper84;
import sakura.module.ModuleRecord12;
import sakura.screen.ClassicClickGuiScreen;
import sakura.screen.GlassBlurRenderer;
import sakura.screen.NvgTextHelper;
import sakura.screen.NvgTextureHelper;
import sakura.ui.ConfigCodec;
import sakura.ui.ConfigSerializer;

public final class ModuleHelper76
extends class_437 {
    private final class_437 mcObj1;
    private boolean flag1;
    private int intVal1;
    private int intVal2 = 24;
    private int intVal3;
    private final String[] arr1 = new String[]{"SansSerif", "Serif", "Monospaced", "Dialog"};
    private final int[] arr2 = new int[]{-1, -26950, -8007681, -7213111, -9083, -3689985};
    private static String str1;
    private final ModuleHelper84 field1 = ModuleHelper84.fn451();
    private final NvgTextHelper field2 = new NvgTextHelper();
    private final GlassBlurRenderer field3 = GlassBlurRenderer.field1;
    private final List<ModuleRecord12> list1 = new ArrayList<ModuleRecord12>();
    private List<String> list2 = List.of();
    private String str2 = "";
    private String str3 = "";
    private String str4 = "";
    private String str5 = "Choose a profile or enter a new name";
    private String str6 = "";
    private int intVal4;
    private int intVal5;
    private int intVal6;
    private JsonObject field4;
    private ModuleApi1 field5;
    private float floatVal1 = 1.0f;
    private float floatVal2;
    private float floatVal3;
    private float floatVal4;
    private float floatVal5;
    private boolean flag2;
    private boolean flag3;
    private static String str7;
    private long longVal1 = System.nanoTime();
    private long longVal2;
    private final Map<String, Long> map1 = new HashMap<String, Long>();
    private final Map<String, String> map2 = new HashMap<String, String>();

    public ModuleHelper76(class_437 class_4372, boolean bl) {
        this(class_4372);
        this.flag1 = bl;
        this.str2 = str1;
        this.intVal4 = 2;
        this.str5 = "Paste or type text to preview";
    }

    private void fn386() throws Exception {
        int n;
        FontMetrics fontMetrics;
        Font font;
        block17: {
            block16: {
                int n2;
                block15: {
                    Font font2;
                    block14: {
                        block13: {
                            block12: {
                                n2 = ClassicClickGuiScreen.fn366();
                                try {
                                    ModuleHelper76 moduleHelper76;
                                    try {
                                        moduleHelper76 = this;
                                        if (n2 == 0) break block12;
                                        if (!this.str2.isBlank()) break block13;
                                    }
                                    catch (Exception exception) {
                                        throw ModuleHelper76.fn8(exception);
                                    }
                                    moduleHelper76 = this;
                                }
                                catch (Exception exception) {
                                    throw ModuleHelper76.fn8(exception);
                                }
                            }
                            this.str5 = "Enter text first";
                            return;
                        }
                        font = new Font(this.arr1[this.intVal1], 0, this.intVal2 * 4);
                        try {
                            try {
                                font2 = font;
                                if (n2 == 0) break block14;
                                if (font2.canDisplayUpTo(this.str2) < 0) break block15;
                            }
                            catch (Exception exception) {
                                throw ModuleHelper76.fn8(exception);
                            }
                            font2 = new Font("Dialog", 0, this.intVal2 * 4);
                        }
                        catch (Exception exception) {
                            throw ModuleHelper76.fn8(exception);
                        }
                    }
                    font = font2;
                }
                Graphics2D graphics2D = new BufferedImage(1, 1, 2).createGraphics();
                fontMetrics = graphics2D.getFontMetrics(font);
                graphics2D.dispose();
                n = fontMetrics.stringWidth(this.str2) + 48;
                try {
                    try {
                        if (n2 == 0) break block16;
                        if (n <= 16384) break block17;
                    }
                    catch (Exception exception) {
                        throw ModuleHelper76.fn8(exception);
                    }
                    this.str5 = "Shorten the line or choose a smaller size";
                }
                catch (Exception exception) {
                    throw ModuleHelper76.fn8(exception);
                }
            }
            return;
        }
        BufferedImage bufferedImage = new BufferedImage(n, fontMetrics.getHeight() + 48, 2);
        Graphics2D graphics2D = bufferedImage.createGraphics();
        graphics2D.setFont(font);
        graphics2D.setColor(new Color(this.arr2[this.intVal3], true));
        graphics2D.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        graphics2D.drawString(this.str2, 24, 24 + fontMetrics.getAscent());
        graphics2D.dispose();
        Path path = FabricLoader.getInstance().getGameDir().resolve("screenshots");
        Files.createDirectories(path, new FileAttribute[0]);
        Path path2 = path.resolve("Sakura-" + System.currentTimeMillis() + ".png");
        ImageIO.write((RenderedImage)bufferedImage, "png", path2.toFile());
        this.str5 = "Saved screenshots/" + String.valueOf(path2.getFileName());
    }

    /*
     * Unable to fully structure code
     */
    private void fn387() {
      ModuleHelper76 v2 = null;
      ModuleHelper76 v6 = null;
      long v1 = 0;
      String v3 = null;
      String v5 = null;
      int var2_2 = 0;
      int var3_3 = 0;
      int v0 = 0;
      String v10 = null;
      int v11 = 0;
      float v7 = 0.0F;
      float v8 = 0.0F;
      float v9 = 0.0F;
      int var1_1 = 0;
      float var4_4 = 0.0F;
        block7: {
            this.field2.fn1(22.0f, 27.0f, "Text Maker", 17.0f, -1, 280.0f, false);
            this.fn1(477.0f, 13.0f, 74.0f, "Back", false, this::method_25419);
            v0 = ClassicClickGuiScreen.fn366();
            this.field2.fn1(18.0f, 54.0f, 534.0f, 110.0f, 12.0f, 0x77000000);
            var1_1 = v0;
            this.field2.fn1(32.0f, 70.0f, "LIVE PREVIEW", 9.0f, this.intVal6, 250.0f, false);
            v1 = this.field2.longVal1;
            v2 = this;
            v3 = this.str2.isEmpty() ? "Aa" : this.str2;
            NvgTextureHelper.fn1(v1, v3, this.arr1[this.intVal1], this.intVal2, 32.0f, 115.0f, 502.0f, this.arr2[this.intVal3], false);
            v5 = this.str2.isEmpty() ? "Enter text" : this.str2;
            this.fn1(20.0f, 178.0f, 530.0f, v5 + (this.intVal4 == 2 ? " |" : ""), false, this::fn414);
            this.fn1(20.0f, 218.0f, 146.0f, this.arr1[this.intVal1], false, this::fn413);
            this.fn1(173.0f, 218.0f, 37.0f, "\u2212", false, this::fn412);
            this.field2.fn1(221.0f, 232.0f, this.intVal2 + " px", 11.0f, -1, 54.0f, false);
            this.fn1(275.0f, 218.0f, 37.0f, "+", false, this::fn411);
            for (var2_2 = 0; var2_2 < this.arr2.length; ++var2_2) {
                var3_3 = var2_2;
                var4_4 = 321 + var2_2 * 39;
                v6 = this;
                v7 = var4_4;
                v8 = 218.0f;
                v9 = 33.0f;
                v10 = "";
                v11 = this.intVal3;
                boolean v12 = false;
                if (var1_1 != 0) {
                    if (var1_1 != 0) {
                        v12 = v11 == var2_2;
                    }
                    int finalVar3_3 = var3_3;
                    v6.fn1(v7, v8, v9, v10, v12, () -> this.fn43(finalVar3_3));
                    this.field2.fn1(var4_4 + 8.0f, 224.0f, 17.0f, 16.0f, 6.0f, this.arr2[var2_2]);
                    if (var1_1 != 0) continue;
                }
                break block7;
            }
            this.fn1(20.0f, 266.0f, 96.0f, "Clear", false, this::fn410);
            this.fn1(123.0f, 266.0f, 96.0f, "Paste", false, this::fn409);
            this.fn1(226.0f, 266.0f, 138.0f, "Copy text", false, this::fn408);
            v6 = this;
            v7 = 371.0f;
            v8 = 266.0f;
            v9 = 179.0f;
            v10 = "Save PNG";
            v11 = 1;
        }
        v6.fn1(v7, v8, v9, v10, v11 != 0, this::fn386);
        this.field2.fn1(22.0f, 328.0f, this.str5, 11.0f, -1, 520.0f, false);
        ModuleHelper76.str1 = this.str2;
    }

    public ModuleHelper76(class_437 class_4372) {
        super((class_2561)class_2561.method_43470((String)"Configurations"));
        this.mcObj1 = class_4372;
    }

    public void method_25426() {
        block3: {
            ModuleHelper76 moduleHelper76;
            block2: {
                int n = ClassicClickGuiScreen.fn365();
                moduleHelper76 = this;
                if (n != 0) break block2;
                if (this.flag1) break block3;
                moduleHelper76 = this;
            }
            this.fn1(this::fn388);
        }
    }

    private void fn388() throws Exception {
        block7: {
            Comparator<String> comparator;
            List<String> list;
            block10: {
                block9: {
                    ModuleHelper76 moduleHelper76;
                    block8: {
                        int n = ClassicClickGuiScreen.fn366();
                        this.list2 = new ArrayList<String>(ConfigSerializer.fn582());
                        this.map1.clear();
                        int n2 = n;
                        this.map2.clear();
                        for (String string2 : this.list2) {
                            try {
                                Path path = ConfigSerializer.fn84(string2);
                                long l = Files.getLastModifiedTime(path, LinkOption.NOFOLLOW_LINKS).toMillis();
                                int n3 = ConfigSerializer.fn14(path).getAsJsonObject("modules").size();
                                this.map2.put(string2, new SimpleDateFormat("dd MMM HH:mm").format(new Date(l)) + "  \u00b7  " + n3 + " modules");
                                this.map1.put(string2, l);
                                if (n2 == 0) break block7;
                            }
                            catch (Exception exception) {
                                this.map2.put(string2, "Unreadable profile");
                            }
                            if (n2 != 0) continue;
                        }
                        try {
                            try {
                                list = this.list2;
                                moduleHelper76 = this;
                                if (n2 == 0) break block8;
                                if (!this.flag2) break block9;
                            }
                            catch (Exception exception) {
                                throw ModuleHelper76.fn8(exception);
                            }
                            moduleHelper76 = this;
                        }
                        catch (Exception exception) {
                            throw ModuleHelper76.fn8(exception);
                        }
                    }
                    comparator = Comparator.comparingLong((String string) -> this.map1.getOrDefault(string, 0L)).reversed();
                    break block10;
                }
                comparator = String.CASE_INSENSITIVE_ORDER;
            }
            list.sort(comparator);
        }
    }

    private void fn389() throws Exception {
        block16: {
            String string;
            block20: {
                String string2;
                int n;
                block19: {
                    String string3;
                    block17: {
                        block18: {
                            ModuleHelper76 moduleHelper76;
                            block14: {
                                n = ClassicClickGuiScreen.fn366();
                                try {
                                    block15: {
                                        try {
                                            try {
                                                moduleHelper76 = this;
                                                if (n == 0) break block14;
                                                if (this.field4 != null) break block15;
                                            }
                                            catch (Exception exception) {
                                                throw ModuleHelper76.fn8(exception);
                                            }
                                            this.str5 = "Choose a profile first";
                                            if (n != 0) break block16;
                                        }
                                        catch (Exception exception) {
                                            throw ModuleHelper76.fn8(exception);
                                        }
                                    }
                                    moduleHelper76 = this;
                                }
                                catch (Exception exception) {
                                    throw ModuleHelper76.fn8(exception);
                                }
                            }
                            try {
                                try {
                                    string3 = this.str4;
                                    if (n == 0) break block17;
                                    if (!string3.isEmpty()) break block18;
                                }
                                catch (Exception exception) {
                                    throw ModuleHelper76.fn8(exception);
                                }
                                string2 = "Imported";
                                break block19;
                            }
                            catch (Exception exception) {
                                throw ModuleHelper76.fn8(exception);
                            }
                        }
                        string3 = this.str4;
                    }
                    string2 = string3.substring(0, Math.min(20, this.str4.length()));
                }
                String string4 = string2;
                string = string4 + " copy";
                int n2 = 1;
                while (SakuraPaths.field2.fn10(ConfigSerializer.fn84(string))) {
                    string = string4 + " " + ++n2;
                    try {
                        if (n != 0) {
                            if (n != 0) continue;
                            break;
                        }
                        break block20;
                    }
                    catch (Exception exception) {
                        throw ModuleHelper76.fn8(exception);
                    }
                }
                ConfigSerializer.fn5(ConfigSerializer.fn84(string), this.field4);
                this.str3 = "";
                this.fn388();
                this.fn38(string);
            }
            this.str5 = "Created " + string;
        }
    }

    private void fn12(boolean bl) throws Exception {
        block8: {
            Path path;
            block7: {
                int n;
                block6: {
                    path = SakuraPaths.field1.resolve("sakura-transfer.json");
                    n = ClassicClickGuiScreen.fn365();
                    try {
                        try {
                            if (n != 0) break block6;
                            if (!bl) break block7;
                        }
                        catch (Exception exception) {
                            throw ModuleHelper76.fn8(exception);
                        }
                        this.fn1("Write current settings to config/sakura-transfer.json?", () -> {
                            SakuraPaths.fn2(path, ConfigSerializer.fn581());
                            this.str5 = "Exported config/sakura-transfer.json";
                        });
                    }
                    catch (Exception exception) {
                        throw ModuleHelper76.fn8(exception);
                    }
                }
                if (n == 0) break block8;
            }
            JsonObject jsonObject = SakuraPaths.fn5(path);
            this.str2 = "";
            this.str4 = "";
            this.field4 = jsonObject;
            this.str5 = "Imported preview from config/sakura-transfer.json";
        }
    }

    private void fn1(ModuleApi1 moduleApi1) {
        try {
            moduleApi1.fn415();
        }
        catch (Exception exception) {
            this.str5 = Objects.toString(exception.getMessage(), "Could not update profile");
        }
    }

    private void fn1(String string, ModuleApi1 moduleApi1) {
        this.str6 = string;
        this.field5 = moduleApi1;
        this.intVal4 = 0;
    }

    /*
     * Unable to fully structure code
     */
    private void fn390() throws Exception {
      Path var2_1 = null;
      ModuleApi1 var3_3 = null;
      int var1_2 = 0;
        block9: {
            block8: {
                Path finalVar2_1 = ConfigSerializer.fn84(this.str2.strip());
                var1_2 = ClassicClickGuiScreen.fn366();
                var3_3 = () -> this.fn11(finalVar2_1);
                if (SakuraPaths.field2.fn10(finalVar2_1)) {
                    this.fn1("Replace " + this.str2 + "?", var3_3);
                } else {
                    var3_3.fn415();
                }
            }
            if (false) {
            }
        }
    }

    private void fn391() throws Exception {
        block13: {
            block14: {
                ModuleHelper76 moduleHelper76;
                boolean bl;
                block11: {
                    Path path = ConfigSerializer.fn84(this.str2.strip());
                    int n = ClassicClickGuiScreen.fn366();
                    try {
                        try {
                            block12: {
                                try {
                                    try {
                                        bl = SakuraPaths.field2.fn10(path);
                                        if (n == 0) break block11;
                                        if (!bl) break block12;
                                    }
                                    catch (Exception exception) {
                                        throw ModuleHelper76.fn8(exception);
                                    }
                                    this.str5 = "That name already exists";
                                    if (n != 0) break block13;
                                }
                                catch (Exception exception) {
                                    throw ModuleHelper76.fn8(exception);
                                }
                            }
                            SakuraPaths.field2.fn1(ConfigSerializer.fn84(this.str4), path);
                            moduleHelper76 = this;
                            if (n == 0) break block14;
                        }
                        catch (Exception exception) {
                            throw ModuleHelper76.fn8(exception);
                        }
                        bl = this.str4.equals(str7);
                    }
                    catch (Exception exception) {
                        throw ModuleHelper76.fn8(exception);
                    }
                }
                try {
                    if (bl) {
                        str7 = this.str2.strip();
                    }
                }
                catch (Exception exception) {
                    throw ModuleHelper76.fn8(exception);
                }
                this.str4 = this.str2 = this.str2.strip();
                this.str3 = "";
                this.fn388();
                moduleHelper76 = this;
            }
            this.str5 = "Renamed to " + this.str2;
        }
    }

    private void fn38(String string) throws Exception {
        this.field4 = null;
        this.str4 = this.str2 = string;
        this.field4 = ConfigSerializer.fn14(ConfigSerializer.fn84(string));
        this.str5 = ConfigSerializer.fn8(this.field4);
    }

    private void clear() {
        this.str2 = "";
        this.str4 = "";
        this.field4 = null;
        this.str5 = "Enter a name to save the current settings";
        this.intVal4 = 2;
    }

    private void fn392() throws Exception {
        block12: {
            String string;
            block15: {
                ModuleHelper76 moduleHelper76;
                block13: {
                    block14: {
                        JsonObject jsonObject;
                        int n;
                        block10: {
                            n = ClassicClickGuiScreen.fn365();
                            try {
                                block11: {
                                    try {
                                        try {
                                            jsonObject = this.field4;
                                            if (n != 0) break block10;
                                            if (jsonObject != null) break block11;
                                        }
                                        catch (Exception exception) {
                                            throw ModuleHelper76.fn8(exception);
                                        }
                                        this.str5 = "Choose a profile or paste a code first";
                                        if (n == 0) break block12;
                                    }
                                    catch (Exception exception) {
                                        throw ModuleHelper76.fn8(exception);
                                    }
                                }
                                jsonObject = this.field4;
                            }
                            catch (Exception exception) {
                                throw ModuleHelper76.fn8(exception);
                            }
                        }
                        try {
                            try {
                                ConfigSerializer.fn9(jsonObject);
                                SakuraBootstrap.fn626().fn74();
                                SakuraBootstrap.fn629();
                                str7 = this.str4;
                                ModuleHelper76 moduleHelper762 = this;
                                moduleHelper76 = this;
                                if (n != 0) break block13;
                                if (!this.str4.isEmpty()) break block14;
                            }
                            catch (Exception exception) {
                                throw ModuleHelper76.fn8(exception);
                            }
                            string = "clipboard profile";
                            break block15;
                        }
                        catch (Exception exception) {
                            throw ModuleHelper76.fn8(exception);
                        }
                    }
                    moduleHelper76 = this;
                }
                string = this.str4;
            }
            this.str5 = "Applied " + string;
        }
    }

    public boolean method_25421() {
        return false;
    }

    public void method_25419() {
        block3: {
            block2: {
                int n = ClassicClickGuiScreen.fn366();
                ModuleHelper76 moduleHelper76 = this;
                if (n == 0) break block2;
                if (this.flag3) break block3;
                this.flag3 = true;
                moduleHelper76 = this;
            }
            this.longVal2 = System.nanoTime();
        }
    }

    public void method_25420(class_332 class_3322, int n, int n2, float f) {
    }

    public void method_25394(class_332 class_3322, int n, int n2, float f) {
        this.floatVal4 = (float)n / this.floatVal1 - this.floatVal2;
        this.floatVal5 = (float)n2 / this.floatVal1 - this.floatVal3;
    }

    /*
     * Exception decompiling
     */
    private void fn1(float var1_1, float var2_2, float var3_3, String var4_4, boolean var5_5, ModuleApi1 var6_6) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Statement already marked as first in another block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.markFirstStatementInBlock(Op03SimpleStatement.java:461)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Misc.markWholeBlock(Misc.java:251)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.considerAsSimpleIf(ConditionalRewriter.java:673)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.identifyNonjumpingConditionals(ConditionalRewriter.java:56)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:722)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Exception decompiling
     */
    public void fn393() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Statement already marked as first in another block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.markFirstStatementInBlock(Op03SimpleStatement.java:461)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Misc.markWholeBlock(Misc.java:251)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.considerAsSimpleIf(ConditionalRewriter.java:673)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.identifyNonjumpingConditionals(ConditionalRewriter.java:56)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:722)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public boolean method_25402(class_11909 class_119092, boolean bl) {
        int n;
        block5: {
            float f = (float)class_119092.comp_4798() / this.floatVal1 - this.floatVal2;
            float f2 = (float)class_119092.comp_4799() / this.floatVal1 - this.floatVal3;
            int n2 = ClassicClickGuiScreen.fn366();
            this.intVal4 = 0;
            for (ModuleRecord12 moduleRecord12 : this.list1) {
                block7: {
                    float f3;
                    f3 = 0;
                    block9: {
                        block8: {
                            block6: {
                                float f4 = f - moduleRecord12.floatVal1();
                                n = f4 == 0.0f ? 0 : (f4 > 0.0f ? 1 : -1);
                                if (n2 == 0) break block5;
                                if (n2 == 0) break block6;
                                if (n < 0) break block7;
                                float f5 = f - (moduleRecord12.floatVal1() + moduleRecord12.floatVal3());
                                f3 = f5 == 0.0f ? 0 : (f5 < 0.0f ? -1 : 1);
                            }
                            if (n2 == 0) break block8;
                            if (f3 >= 0) break block7;
                            float f6 = f2 - moduleRecord12.floatVal2();
                            f3 = f6 == 0.0f ? 0 : (f6 > 0.0f ? 1 : -1);
                        }
                        if (n2 == 0) break block9;
                        if (f3 < 0) break block7;
                        float f7 = f2 - (moduleRecord12.floatVal2() + 28.0f);
                        f3 = f7 == 0.0f ? 0 : (f7 < 0.0f ? -1 : 1);
                    }
                    if (f3 < 0) {
                        this.fn1(moduleRecord12.field1());
                        if (n2 != 0) break;
                    }
                }
                if (n2 != 0) continue;
            }
            n = 1;
        }
        return n != 0;
    }

    public boolean method_25401(double d, double d2, double d3, double d4) {
        int n;
        block6: {
            block5: {
                float f;
                ModuleHelper76 moduleHelper76;
                int n2;
                block4: {
                    n2 = ClassicClickGuiScreen.fn365();
                    moduleHelper76 = this;
                    if (n2 != 0) break block4;
                    if (this.field5 != null) break block5;
                    moduleHelper76 = this;
                }
                n = (f = this.floatVal4 - 15.0f) == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
                if (n2 != 0) break block6;
                if (n < 0) break block5;
                float f2 = this.floatVal4 - 223.0f;
                n = f2 == 0.0f ? 0 : (f2 < 0.0f ? -1 : 1);
                if (n2 != 0) break block6;
                if (n > 0) break block5;
                float f3 = this.floatVal5 - 54.0f;
                n = f3 == 0.0f ? 0 : (f3 > 0.0f ? 1 : -1);
                if (n2 != 0) break block6;
                if (n < 0) break block5;
                float f4 = this.floatVal5 - 302.0f;
                n = f4 == 0.0f ? 0 : (f4 < 0.0f ? -1 : 1);
                if (n2 != 0) break block6;
                if (n <= 0) {
                    this.intVal5 = (int)((double)this.intVal5 - Math.signum(d4));
                }
            }
            n = 1;
        }
        return n != 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    private String fn394() {
        String string;
        int n = ClassicClickGuiScreen.fn366();
        ModuleHelper76 moduleHelper76 = this;
        if (n != 0) {
            if (this.intVal4 == 1) {
                string = this.str3;
                return string;
            }
            moduleHelper76 = this;
        }
        string = this.str2;
        return string;
    }

    private void fn39(String string) {
        block6: {
            block4: {
                ModuleHelper76 moduleHelper76;
                block5: {
                    string = string.replace('\n', ' ').replace('\r', ' ');
                    int n = ClassicClickGuiScreen.fn366();
                    int n2 = this.flag1 ? 1 : 0;
                    if (n != 0) {
                        n2 = n2 != 0 ? 200 : 64;
                    }
                    string = string.substring(0, string.offsetByCodePoints(0, Math.min(n2, string.codePointCount(0, string.length()))));
                    moduleHelper76 = this;
                    if (n == 0) break block4;
                    if (this.intVal4 != 1) break block5;
                    this.str3 = string;
                    this.intVal5 = 0;
                    if (n != 0) break block6;
                }
                moduleHelper76 = this;
            }
            this.str2 = string;
        }
    }

    public boolean method_25400(class_11905 class_119052) {
        boolean bl;
        block4: {
            block5: {
                int n = ClassicClickGuiScreen.fn366();
                bl = this.intVal4 != 0;
                if (n == 0) break block4;
                if (!bl) break block5;
                bl = class_119052.method_74227();
                if (n == 0) break block4;
                if (bl) {
                    this.fn39(this.fn394() + class_119052.method_74226());
                }
            }
            bl = true;
        }
        return bl;
    }

    public boolean method_25404(class_11908 class_119082) {
        int n;
        block43: {
            block40: {
                int n2;
                block41: {
                    block42: {
                        ModuleHelper76 moduleHelper76;
                        block38: {
                            block39: {
                                block24: {
                                    int n3;
                                    block33: {
                                        block30: {
                                            int n4;
                                            block37: {
                                                int n5;
                                                int n6;
                                                int n7;
                                                block34: {
                                                    block36: {
                                                        block35: {
                                                            block31: {
                                                                block32: {
                                                                    int n8;
                                                                    block26: {
                                                                        block27: {
                                                                            ModuleHelper76 moduleHelper762;
                                                                            block28: {
                                                                                block29: {
                                                                                    block25: {
                                                                                        block23: {
                                                                                            block22: {
                                                                                                block18: {
                                                                                                    block19: {
                                                                                                        int n9;
                                                                                                        block20: {
                                                                                                            block21: {
                                                                                                                n7 = class_119082.comp_4795();
                                                                                                                n2 = ClassicClickGuiScreen.fn366();
                                                                                                                n3 = this.flag1 ? 1 : 0;
                                                                                                                if (n2 == 0) break block18;
                                                                                                                if (n3 == 0) break block19;
                                                                                                                n9 = n7;
                                                                                                                if (n2 == 0) break block20;
                                                                                                                if (n9 == 257) break block21;
                                                                                                                n3 = n7;
                                                                                                                n8 = 335;
                                                                                                                if (n2 == 0) break block22;
                                                                                                                if (n3 != n8) break block19;
                                                                                                            }
                                                                                                            this.fn1(this::fn386);
                                                                                                            n9 = 1;
                                                                                                        }
                                                                                                        return n9 != 0;
                                                                                                    }
                                                                                                    n3 = n7;
                                                                                                }
                                                                                                n8 = 257;
                                                                                            }
                                                                                            if (n2 == 0) break block23;
                                                                                            if (n3 == n8) break block24;
                                                                                            n3 = n7;
                                                                                            n8 = 335;
                                                                                        }
                                                                                        if (n2 == 0) break block25;
                                                                                        if (n3 == n8) break block24;
                                                                                        n3 = n7;
                                                                                        n8 = 256;
                                                                                    }
                                                                                    if (n2 == 0) break block26;
                                                                                    if (n3 != n8) break block27;
                                                                                    moduleHelper762 = this;
                                                                                    if (n2 == 0) break block28;
                                                                                    if (this.field5 == null) break block29;
                                                                                    this.field5 = null;
                                                                                    if (n2 != 0) break block30;
                                                                                }
                                                                                moduleHelper762 = this;
                                                                            }
                                                                            this.method_25419();
                                                                            if (n2 != 0) break block30;
                                                                        }
                                                                        n3 = n7;
                                                                        if (n2 == 0) break block31;
                                                                        n8 = 344;
                                                                    }
                                                                    if (n3 != n8) break block32;
                                                                    n3 = this.flag1 ? 1 : 0;
                                                                    if (n2 == 0) break block31;
                                                                    if (n3 != 0) break block32;
                                                                    this.method_25419();
                                                                    if (n2 != 0) break block30;
                                                                }
                                                                n3 = this.intVal4;
                                                            }
                                                            if (n2 == 0) break block33;
                                                            if (n3 == 0) break block30;
                                                            n6 = n7;
                                                            n5 = 259;
                                                            if (n2 == 0) break block34;
                                                            if (n6 != n5) break block35;
                                                            n6 = this.fn394().isEmpty() ? 1 : 0;
                                                            if (n2 == 0) break block36;
                                                            if (n6 == 0) {
                                                                this.fn39(this.fn394().substring(0, this.fn394().offsetByCodePoints(this.fn394().length(), -1)));
                                                            }
                                                        }
                                                        n6 = n7;
                                                    }
                                                    n5 = 257;
                                                }
                                                if (n2 != 0) {
                                                    if (n6 == n5) {
                                                        this.intVal4 = 0;
                                                    }
                                                    n6 = class_119082.comp_4797();
                                                    n5 = 10;
                                                }
                                                n3 = n6 & n5;
                                                if (n2 == 0) break block33;
                                                if (n3 == 0) break block30;
                                                n3 = n7;
                                                n4 = 65;
                                                if (n2 == 0) break block37;
                                                if (n3 == n4) {
                                                    this.fn39("");
                                                }
                                                n3 = n7;
                                                if (n2 == 0) break block33;
                                                n4 = 86;
                                            }
                                            if (n3 == n4) {
                                                this.fn39(this.field_22787.field_1774.method_1460().strip());
                                            }
                                        }
                                        n3 = 1;
                                    }
                                    return n3 != 0;
                                }
                                moduleHelper76 = this;
                                if (n2 == 0) break block38;
                                if (this.field5 == null) break block39;
                                ModuleApi1 moduleApi1 = this.field5;
                                this.field5 = null;
                                this.fn1(moduleApi1);
                                if (n2 != 0) break block40;
                            }
                            moduleHelper76 = this;
                        }
                        n = this.intVal4;
                        if (n2 == 0) break block41;
                        if (n != 2) break block42;
                        this.fn1(this::fn390);
                        if (n2 != 0) break block40;
                    }
                    n = this.intVal4;
                }
                if (n2 == 0) break block43;
                if (n == 0) {
                    this.fn1(this::fn392);
                }
            }
            this.intVal4 = 0;
            n = 1;
        }
        return n != 0;
    }

    private /* synthetic */ void fn395() throws Exception {
        ModuleApi1 moduleApi1 = this.field5;
        this.field5 = null;
        moduleApi1.fn415();
    }

    private /* synthetic */ void fn396() throws Exception {
        this.field5 = null;
    }

    private /* synthetic */ void fn397() throws Exception {
        this.fn1("Reset modules and keybinds?", () -> {
            SakuraBootstrap.fn624().fn330();
            SakuraBootstrap.fn628();
            this.str5 = "Restored defaults";
        });
    }

    private /* synthetic */ void fn399() throws Exception {
        JsonObject jsonObject = ConfigCodec.fn82(this.field_22787.field_1774.method_1460().strip());
        this.str2 = "";
        this.str4 = "";
        this.field4 = jsonObject;
        this.str5 = "Preview  /  " + ConfigSerializer.fn8(jsonObject);
    }

    private /* synthetic */ void fn400() throws Exception {
        this.field_22787.field_1774.method_1455(ConfigCodec.fn6(ConfigSerializer.fn581()));
        this.str5 = "Copied current settings";
    }

    private /* synthetic */ void fn401() throws Exception {
        block8: {
            ModuleHelper76 moduleHelper76;
            block6: {
                int n = ClassicClickGuiScreen.fn366();
                try {
                    block7: {
                        try {
                            try {
                                moduleHelper76 = this;
                                if (n == 0) break block6;
                                if (!this.str4.isEmpty()) break block7;
                            }
                            catch (Exception exception) {
                                throw ModuleHelper76.fn8(exception);
                            }
                            this.str5 = "Choose a profile first";
                            if (n != 0) break block8;
                        }
                        catch (Exception exception) {
                            throw ModuleHelper76.fn8(exception);
                        }
                    }
                    moduleHelper76 = this;
                }
                catch (Exception exception) {
                    throw ModuleHelper76.fn8(exception);
                }
            }
            this.fn1("Delete " + this.str4 + "?", () -> {
                block4: {
                    block5: {
                        int n = ClassicClickGuiScreen.fn365();
                        SakuraPaths.field2.fn9(ConfigSerializer.fn84(this.str4));
                        int n2 = n;
                        try {
                            try {
                                if (n2 != 0) break block4;
                                if (!this.str4.equals(str7)) break block5;
                            }
                            catch (Exception exception) {
                                throw ModuleHelper76.fn8(exception);
                            }
                            str7 = "";
                        }
                        catch (Exception exception) {
                            throw ModuleHelper76.fn8(exception);
                        }
                    }
                    this.clear();
                    this.fn388();
                }
                this.str5 = "Deleted profile";
            });
        }
    }

    private /* synthetic */ void fn403() throws Exception {
        this.intVal4 = 2;
    }

    private /* synthetic */ void fn40(String string) throws Exception {
        this.fn38(string);
    }

    private /* synthetic */ boolean fn41(String string) {
        return string.toLowerCase(Locale.ROOT).contains(this.str3.toLowerCase(Locale.ROOT));
    }

    private /* synthetic */ void fn404() throws Exception {
        this.intVal4 = 1;
    }

    private /* synthetic */ void fn405() throws Exception {
        this.fn12(true);
    }

    private /* synthetic */ void fn406() throws Exception {
        this.fn12(false);
    }

    private /* synthetic */ void fn407() throws Exception {
        boolean bl;
        block2: {
            block3: {
                int n = ClassicClickGuiScreen.fn365();
                try {
                    ModuleHelper76 moduleHelper76 = this;
                    bl = this.flag2;
                    if (n != 0) break block2;
                    if (bl) break block3;
                }
                catch (Exception exception) {
                    throw ModuleHelper76.fn8(exception);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        this.flag2 = bl;
        this.fn388();
    }

    private /* synthetic */ void fn11(Path path) throws Exception {
        ConfigSerializer.fn5(path, ConfigSerializer.fn581());
        this.str4 = this.str2 = this.str2.strip();
        this.field4 = ConfigSerializer.fn14(path);
        this.str3 = "";
        this.fn388();
        str7 = this.str4;
        this.str5 = "Saved " + this.str2;
    }

    private /* synthetic */ void fn408() throws Exception {
        this.field_22787.field_1774.method_1455(this.str2);
        this.str5 = "Copied";
    }

    private /* synthetic */ void fn409() throws Exception {
        this.fn39(this.field_22787.field_1774.method_1460());
        this.intVal4 = 2;
    }

    private /* synthetic */ void fn410() throws Exception {
        this.str2 = "";
        this.intVal4 = 2;
    }

    private /* synthetic */ void fn43(int n) throws Exception {
        this.intVal3 = n;
    }

    private /* synthetic */ void fn411() throws Exception {
        this.intVal2 = Math.min(48, this.intVal2 + 2);
    }

    private /* synthetic */ void fn412() throws Exception {
        this.intVal2 = Math.max(8, this.intVal2 - 2);
    }

    private /* synthetic */ void fn413() throws Exception {
        this.intVal1 = (this.intVal1 + 1) % this.arr1.length;
    }

    private /* synthetic */ void fn414() throws Exception {
        this.intVal4 = 2;
    }

    /*
     * Unable to fully structure code
     */
    static {
        str1 = "";
        str7 = "";
    }

    private static Exception fn8(Exception exception) {
        return exception;
    }
}

