/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  net.minecraft.class_11905
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 *  net.minecraft.class_2561
 *  net.minecraft.class_332
 *  net.minecraft.class_342
 *  net.minecraft.class_364
 *  net.minecraft.class_437
 */
package sakura.ui;

import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_364;
import net.minecraft.class_437;
import sakura.config.ConfigHelper1;
import sakura.hud.SafeFileStore;
import sakura.hud.SakuraPaths;
import sakura.math.SakuraBootstrap;
import sakura.module.Module;
import sakura.ui.CombatTargetTracker;
import sakura.ui.ConfigCodec;
import sakura.ui.ConfigSerializer;
import sakura.ui.ConfigShareScreen;
import sakura.ui.ProfileSyncManager;
import sakura.ui.SakuraModalScreen;
import sakura.ui.SakuraTextField;
import sakura.ui.UiApi1;
import sakura.ui.UiRecord1;
import sakura.util.UtilHelper3_2;

public final class UiHelper1
extends SakuraModalScreen {
    private static final int intVal1;
    private static final int intVal2;
    private class_342 mcObj1;
    private class_342 mcObj2;
    private List<String> list1 = List.of();
    private final List<UiRecord1> list2 = new ArrayList<UiRecord1>();
    private String str1;
    private String str2 = "Save a profile or share your current modules using Export Code.";
    private JsonObject field1;
    private Runnable field2;
    private String str3;
    private int intVal3;
    private long longVal1 = System.nanoTime();

    public UiHelper1(class_437 class_4372) {
        super(class_4372);
    }

    public void method_25426() {
        this.mcObj1 = (class_342)this.method_37063(new SakuraTextField(this.field_22793, 0, 0, 100, 20, (class_2561)class_2561.method_43470((String)"Search configurations")));
        String[] stringArray = CombatTargetTracker.fn603();
        this.mcObj1.method_1880(64);
        String[] stringArray2 = stringArray;
        this.mcObj1.method_1863(string -> {
            this.intVal3 = 0;
        });
        this.mcObj2 = (class_342)this.method_37063(new SakuraTextField(this.field_22793, 0, 0, 100, 20, (class_2561)class_2561.method_43470((String)"Configuration name")));
        this.mcObj2.method_1880(64);
        UiHelper1 uiHelper1 = this;
        if (stringArray2 != null) {
            if (uiHelper1.str1 != null) {
                this.mcObj2.method_1852(this.str1);
            }
            uiHelper1 = this;
        }
        uiHelper1.fn551();
    }

    private void fn551() {
        ProfileSyncManager.field1.execute(() -> {
            try {
                List<String> list = ConfigSerializer.fn582();
                this.field_22787.execute(() -> {
                    this.list1 = list;
                });
            }
            catch (Exception exception) {
                this.fn14(exception);
            }
        });
    }

    private void fn14(Exception exception) {
        SakuraBootstrap.field1.warn("Configuration operation failed: {}", (Object)exception.getMessage());
        this.field_22787.execute(() -> {
            this.str2 = "Error: " + exception.getMessage();
        });
    }

    private void fn1(UiApi1 uiApi1) {
        ProfileSyncManager.field1.execute(() -> {
            try {
                uiApi1.fn571();
                this.field_22787.execute(() -> {
                    this.fn551();
                    this.str2 = "Configuration operation completed";
                });
            }
            catch (Exception exception) {
                this.fn14(exception);
            }
        });
    }

    private void fn2(String string, Runnable runnable) {
        this.str3 = string;
        this.field2 = runnable;
    }

    private void fn1(class_332 class_3322, String string, float f, float f2, float f3, int n) {
        ConfigHelper1.fn1(class_3322, string, f, f2, f3, n, false);
    }

    /*
     * Unable to fully structure code
     */
    private void fn1(class_332 var1_1, String var2_2, int var3_3, int var4_4, int var5_5, Runnable var6_6, int var7_7, int var8_8) {
      int v0 = 0;
      int v1 = 0;
      int v2 = 0;
      int v3 = 0;
      int v4 = 0;
      int v6 = 0;
      int var10_10 = 0;
      String[] var9_9 = null;
        block8: {
            block7: {
                block6: {
                    block5: {
                        var9_9 = CombatTargetTracker.fn603();
                        v0 = var7_7;
                        v1 = var3_3;
                        if (var9_9 == null) break block5;
                        v0 = (var7_7 >= var3_3 && var7_7 < var3_3 + var5_5 && var8_8 >= var4_4 && var8_8 < var4_4 + 22) ? 1 : 0;
                    }
                }
            }
        }
        var10_10 = v0;
        v2 = var3_3;
        v3 = var4_4;
        v4 = var5_5;
        float v5 = this.fn47(6.0f);
        v6 = var10_10;
        if (var9_9 != null) {
            v6 = v6 != 0 ? -14013904 : -14540249;
        }
        ConfigHelper1.fn1(var1_1, v2, v3, v4, 22.0f, v5, v6);
        this.fn1(var1_1, var2_2, var3_3 + 8, var4_4 + 8, 6.4f, -1);
        this.list2.add(new UiRecord1(var3_3, var4_4, var5_5, 22, var6_6));
    }

    @Override
    public void fn1(class_332 class_3322, int n, int n2, float f) {
        block17: {
            UiHelper1 uiHelper1;
            int n3;
            block16: {
                int n4;
                int n5;
                int n6;
                int n7;
                int n8;
                String[] stringArray;
                block15: {
                    block14: {
                        this.list2.clear();
                        this.fn1(class_3322, "Configurations", "Save, load and share your Sakura settings");
                        int n9 = Math.max(140, Math.min(200, (this.intVal3 - 28) * 40 / 100));
                        stringArray = CombatTargetTracker.fn603();
                        n8 = this.intVal1 + n9 + 16;
                        n7 = this.intVal3 - n9 - 30;
                        ConfigHelper1.fn1(class_3322, this.intVal1 + n9 + 8, (float)(this.intVal2 + 42), 0.8f, (float)(this.intVal4 - 62), 0.0f, 0x12FFFFFF);
                        this.fn1(this.mcObj1, this.intVal1 + 12, this.intVal2 + 42, n9 - 10, class_3322, n, n2);
                        this.fn1(this.mcObj2, n8, this.intVal2 + 42, n7, class_3322, n, n2);
                        List<String> list = this.list1.stream().filter(string -> string.toLowerCase(Locale.ROOT).contains(this.mcObj1.method_1882().toLowerCase(Locale.ROOT))).toList();
                        int n10 = Math.max(1, (this.intVal4 - 110) / 24);
                        for (n6 = this.intVal3 = Math.max(0, Math.min(this.intVal3, Math.max(0, list.size() - n10))); n6 < Math.min(list.size(), this.intVal3 + n10); ++n6) {
                            String string2 = list.get(n6);
                            int n11 = this.intVal2 + 80 + (n6 - this.intVal3) * 24;
                            n3 = string2.equals(this.str1) ? 1 : 0;
                            if (stringArray != null) {
                                float f2 = this.intVal1 + 12;
                                float f3 = n11;
                                float f4 = n9 - 10;
                                float f5 = this.fn47(6.0f);
                                int n12 = n3;
                                if (stringArray != null) {
                                    n12 = n12 != 0 ? UtilHelper3_2.fn3(this.fn580(), 44) : -14540249;
                                }
                                ConfigHelper1.fn1(class_3322, f2, f3, f4, 22.0f, f5, n12);
                                String string3 = ConfigHelper1.fn1(string2, n9 - 24, 6.6f, false);
                                float f6 = this.intVal1 + 19;
                                float f7 = n11 + 8;
                                int n13 = n3;
                                if (stringArray != null) {
                                    n13 = n13 != 0 ? this.fn580() : -1;
                                }
                                this.fn1(class_3322, string3, f6, f7, 6.6f, n13);
                                this.list2.add(new UiRecord1(this.intVal1 + 12, n11, n9 - 10, 22, () -> {
                                    this.str1 = string2;
                                    this.mcObj2.method_1852(string2);
                                    this.field1 = null;
                                }));
                                if (stringArray != null) continue;
                                Module.fn2(new int[2]);
                                break;
                            }
                            break block14;
                        }
                        n5 = list.size();
                        n4 = n10;
                        if (stringArray == null) break block15;
                        if (n5 > n4) {
                            float f8 = this.intVal4 - 115;
                            float f9 = Math.max(12.0f, f8 * (float)n10 / (float)list.size());
                            float f10 = (float)this.intVal3 / (float)Math.max(1, list.size() - n10) * (f8 - f9);
                            ConfigHelper1.fn1(class_3322, this.intVal1 + n9 + 3, (float)(this.intVal2 + 80) + f10, 2.0f, f9, 1.0f, this.fn580());
                        }
                        n6 = (n7 - 8) / 2;
                    }
                    n5 = this.intVal2;
                    n4 = 80;
                }
                int n14 = n5 + n4;
                UiHelper1 uiHelper12 = this;
                class_332 class_3323 = class_3322;
                String string4 = "Save Config";
                if (stringArray != null) {
                    uiHelper12.fn1(class_3323, string4, n8, n14, n6, this::fn562, n, n2);
                    uiHelper12 = this;
                    class_3323 = class_3322;
                    string4 = this.field1 == null ? "Load Preview" : "Apply Preview";
                }
                uiHelper12.fn1(class_3323, string4, n8 + n6 + 8, n14, n6, () -> this.fn552(), n, n2);
                this.fn1(class_3322, "Rename", n8, n14 += 26, n6, () -> {
                    block3: {
                        String string;
                        block2: {
                            String[] stringArray_l = CombatTargetTracker.fn603();
                            string = this.str1;
                            if (stringArray_l == null) break block2;
                            if (string == null) break block3;
                            string = this.str1;
                        }
                        String string2 = string;
                        String string3 = this.mcObj2.method_1882();
                        this.fn1(() -> {
                            Path path;
                            SafeFileStore safeFileStore;
                            Path path2;
                            block4: {
                                block5: {
                                    path2 = ConfigSerializer.fn84(string3);
                                    String[] stringArray_l2 = CombatTargetTracker.fn603();
                                    try {
                                        try {
                                            safeFileStore = SakuraPaths.field2;
                                            path = path2;
                                            if (stringArray_l2 == null) break block4;
                                            if (!safeFileStore.fn10(path)) break block5;
                                        }
                                        catch (Exception exception) {
                                            throw UiHelper1.fn16(exception);
                                        }
                                        throw new IOException("A configuration with that name already exists");
                                    }
                                    catch (Exception exception) {
                                        throw UiHelper1.fn16(exception);
                                    }
                                }
                                safeFileStore = SakuraPaths.field2;
                                path = ConfigSerializer.fn84(string2);
                            }
                            safeFileStore.fn1(path, path2);
                        });
                    }
                }, n, n2);
                this.fn1(class_3322, "Delete", n8 + n6 + 8, n14, n6, () -> {
                    block3: {
                        String string;
                        block2: {
                            String[] stringArray_l = CombatTargetTracker.fn603();
                            string = this.str1;
                            if (stringArray_l == null) break block2;
                            if (string == null) break block3;
                            string = this.str1;
                        }
                        String string2 = string;
                        this.fn2("Delete " + string2 + "?", () -> this.fn1(() -> SakuraPaths.field2.fn9(ConfigSerializer.fn84(string2))));
                    }
                }, n, n2);
                this.fn1(class_3322, "Export Code", n8, n14 += 26, n6, () -> {
                    JsonObject jsonObject = ConfigSerializer.fn581();
                    ProfileSyncManager.field1.execute(() -> {
                        try {
                            String string = ConfigCodec.fn6(jsonObject);
                            this.field_22787.execute(() -> this.field_22787.method_1507((class_437)new ConfigShareScreen(this, true, string)));
                        }
                        catch (Exception exception) {
                            this.fn14(exception);
                        }
                    });
                }, n, n2);
                this.fn1(class_3322, "Import Code", n8 + n6 + 8, n14, n6, () -> this.field_22787.method_1507((class_437)new ConfigShareScreen(this, false, "")), n, n2);
                this.fn1(class_3322, "Reset to Default", n8, n14 += 26, n7, () -> this.fn2("Reset all module settings and keybinds?", () -> {
                    SakuraBootstrap.fn624().fn330();
                    SakuraBootstrap.fn628();
                    this.str2 = "Default settings restored";
                }), n, n2);
                this.fn1(class_3322, "Back", n8, n14 += 26, n7, this::method_25419, n, n2);
                String string5 = ConfigHelper1.fn1(this.str2, this.intVal3 - 32, 6.5f, false);
                this.fn1(class_3322, string5, this.intVal1 + 16, this.intVal2 + this.intVal4 - 10, 6.5f, -9803150);
                uiHelper1 = this;
                if (stringArray == null) break block16;
                if (uiHelper1.field2 == null) break block17;
                this.list2.clear();
                class_3322.method_25294(this.intVal1, this.intVal2, this.intVal1 + this.intVal3, this.intVal2 + this.intVal4, -266527451);
                uiHelper1 = this;
            }
            n3 = uiHelper1.intVal2 + this.intVal4 / 2 - 25;
            this.fn1(class_3322, this.str3, this.intVal1 + 24, n3, 8.0f, -1);
            this.fn1(class_3322, "Confirm", this.intVal1 + 24, n3 + 24, 100, () -> {
                Runnable runnable = this.field2;
                this.field2 = null;
                runnable.run();
            }, n, n2);
            this.fn1(class_3322, "Cancel", this.intVal1 + 132, n3 + 24, 100, () -> {
                this.field2 = null;
            }, n, n2);
        }
    }

    /*
     * Unable to fully structure code
     */
    private void fn552() {
      UiHelper1 v0 = null;
      String v3 = null;
      String var2_3 = null;
      String[] var1_1 = null;
        block14: {
            block15: {
                block13: {
                    var1_1 = CombatTargetTracker.fn603();
                    if (this.field1 != null) {
                        try {
                            ConfigSerializer.fn9(this.field1);
                            this.field1 = null;
                            this.str2 = "Configuration loaded";
                            break block14;
                        }
                        catch (Exception var2_2) {
                            this.fn14(var2_2);
                        }
                    }
                    if (false) {
                        v0 = this;
                    }
                }
                {
                    block16: {
                        {
                            {
                                v3 = v0.str1;
                                if (var1_1 == null) break block15;
                                if (v3 != null) break block16;
                            }
                            this.str2 = "Select a configuration first";
                            if (var1_1 != null) break block14;
                        }
                    }
                    v3 = this.str1;
                }
            }
            String finalVar2_3 = (String)v3;
            ProfileSyncManager.field1.execute(() -> this.fn72(finalVar2_3));
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean fn1(class_11909 var1_1, boolean var2_2) {
      UiHelper1 v0 = null;
      boolean v1 = false;
      boolean v2 = false;
      String[] var3_3 = null;
        block10: {
            var3_3 = CombatTargetTracker.fn603();
            v0 = this;
            if (var3_3 != null) {
                if (v0.field2 == null && v0.fn2(var1_1, var2_2)) {
                    return true;
                }
                v0 = this;
            }
            for (UiRecord1 var5_5 : List.copyOf(v0.list2)) {
                block12: {
                    block11: {
                        v1 = var5_5.fn9(var1_1.comp_4798(), var1_1.comp_4799());
                        if (var3_3 == null) break block10;
                        if (var3_3 == null) break block11;
                        if (!v1) break block12;
                        var5_5.field1().run();
                        v2 = true;
                    }
                    return v2;
                }
                if (var3_3 != null) continue;
            }
            v1 = false;
        }
        return v1;
    }

    @Override
    public boolean method_25401(double d, double d2, double d3, double d4) {
        this.intVal3 -= (int)Math.signum(d4) * 3;
        return true;
    }

    @Override
    public boolean method_25404(class_11908 class_119082) {
        String[] stringArray = CombatTargetTracker.fn603();
        UiHelper1 uiHelper1 = this;
        if (stringArray != null) {
            if (uiHelper1.field2 != null) {
                int n = class_119082.comp_4795();
                if (stringArray != null) {
                    if (n == 256) {
                        this.field2 = null;
                    }
                    n = 1;
                }
                return n != 0;
            }
            uiHelper1 = this;
        }
        return super.method_25404(class_119082);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean method_25400(class_11905 class_119052) {
        String[] stringArray = CombatTargetTracker.fn603();
        UiHelper1 uiHelper1 = this;
        if (stringArray != null) {
            if (uiHelper1.field2 != null) return true;
            uiHelper1 = this;
        }
        boolean bl = super.method_25400(class_119052);
        if (stringArray == null) return bl;
        if (!bl) return false;
        return true;
    }

    @Override
    public boolean method_25421() {
        return false;
    }

    private /* synthetic */ void fn72(String string) {
        try {
            JsonObject jsonObject = ConfigSerializer.fn14(ConfigSerializer.fn84(string));
            this.field_22787.execute(() -> {
                this.field1 = jsonObject;
                this.str2 = ConfigSerializer.fn8(jsonObject);
            });
        }
        catch (Exception exception) {
            this.fn14(exception);
        }
    }

    /*
     * Unable to fully structure code
     */
    private /* synthetic */ void fn562() {
      String var3_3 = null;
      Path var4_4 = null;
      String[] var1_2 = null;
      JsonObject var2_1 = null;
        block10: {
            var2_1 = ConfigSerializer.fn581();
            var1_2 = CombatTargetTracker.fn603();
            var3_3 = this.mcObj2.method_1882();
            try {
                Path finalVar4_4 = ConfigSerializer.fn84(var3_3);
                JsonObject finalVar2_1 = var2_1;
                Runnable var5_6 = () -> this.fn3(finalVar4_4, finalVar2_1);
                if (this.list1.contains(var3_3)) {
                    this.fn2("Overwrite " + var3_3 + "?", var5_6);
                } else {

                    var5_6.run();
                }
            }
            catch (Exception var4_5) {
                this.fn14(var4_5);
            }
        }
    }

    private /* synthetic */ void fn3(Path path, JsonObject jsonObject) {
        this.fn1(() -> ConfigSerializer.fn5(path, jsonObject));
    }

    private static Exception fn16(Exception exception) {
        return exception;
    }

    /*
     * Unable to fully structure code
     */
    static {
        intVal1 = 64;
        intVal2 = 22;
    }
}

