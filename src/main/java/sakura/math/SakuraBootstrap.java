/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents
 *  net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
 *  net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents
 *  net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement
 *  net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry
 *  net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements
 *  net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext
 *  net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents
 *  net.fabricmc.fabric.api.event.client.player.ClientPlayerBlockBreakEvents
 *  net.fabricmc.fabric.api.event.player.AttackEntityCallback
 *  net.fabricmc.fabric.api.event.player.UseBlockCallback
 *  net.minecraft.class_1263
 *  net.minecraft.class_1269
 *  net.minecraft.class_1747
 *  net.minecraft.class_2338
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_332
 *  net.minecraft.class_437
 *  net.minecraft.class_746
 *  net.minecraft.class_9779
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 */
package sakura.math;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.event.client.player.ClientPlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.class_1263;
import net.minecraft.class_1269;
import net.minecraft.class_1747;
import java.util.List;
import net.minecraft.class_2338;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_746;
import net.minecraft.class_9779;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import sakura.config.ConfigHelper1;
import sakura.core.CoreHelper95;
import sakura.core.NotificationsHud;
import sakura.core.ScoreboardHud;
import sakura.hud.HudHelper2;
import sakura.module.BreakEffects;
import sakura.module.Cinematic;
import sakura.module.CleanUI;
import sakura.module.ClickGUI;
import sakura.module.CombatModule;
import sakura.module.Crosshair;
import sakura.module.FishingFX;
import sakura.module.Hotbar;
import sakura.module.HudModule;
import sakura.module.InteractFX;
import sakura.module.Module;
import sakura.module.NeonGrid;
import sakura.module.Removals;
import sakura.module.SkyLyrics;
import sakura.net.ThemeManager;
import sakura.net.WorldFxRenderer;
import sakura.screen.ClassicClickGuiScreen;
import sakura.screen.GuiBlurController;
import sakura.screen.HudEditorScreen;
import sakura.util.SystemMediaBridge;
import sakura.util.UtilHelper2;

public final class SakuraBootstrap {
    public static final String str1;
    public static final Logger field1;
    private static CoreHelper95 field2;
    private static ThemeManager field3;
    private static HudHelper2 field4;
    private static boolean flag1;
    private static long longVal1;
    private static boolean flag2;
    private static boolean flag3;
    private static final String[] arr1 = new String[0];
    private static final String[] arr2 = new String[0];
    private static final long longVal2;

    private SakuraBootstrap() {
    }

    public static class_2960 fn91(String string) {
        return class_2960.method_60655((String)"sakura", (String)string);
    }

    public static CoreHelper95 fn624() {
        return field2;
    }

    public static ThemeManager fn625() {
        return field3;
    }

    public static ClickGUI fn626() {
        return field2.fn1(ClickGUI.class);
    }

    public static void fn627() {
        field2 = new CoreHelper95();
        field3 = new ThemeManager(field2.fn1(ClickGUI.class));
        field4 = new HudHelper2(field2);
        flag2 = true;
        field4.fn9();
        flag2 = false;
        flag1 = false;
        SakuraBootstrap.fn626().fn74();
        ClientTickEvents.START_CLIENT_TICK.register(class_3102 -> {
            block8: {
                class_310 class_3103;
                block7: {
                    boolean bl = SakuraBootstrap.fn633();
                    try {
                        try {
                            class_3103 = class_3102;
                            if (bl) break block7;
                            if (class_3103.field_1724 == null) break block8;
                        }
                        catch (RuntimeException runtimeException) {
                            throw SakuraBootstrap.fn5(runtimeException);
                        }
                        class_3103 = class_3102;
                    }
                    catch (RuntimeException runtimeException) {
                        throw SakuraBootstrap.fn5(runtimeException);
                    }
                }
                try {
                    if (class_3103.field_1687 != null) {
                        SakuraBootstrap.fn18(true);
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw SakuraBootstrap.fn5(runtimeException);
                }
            }
        });
        ClientTickEvents.END_CLIENT_TICK.register(class_3102 -> {
            block12: {
                int n;
                block13: {
                    class_310 class_3103;
                    boolean bl;
                    block11: {
                        bl = SakuraBootstrap.fn632();
                        try {
                            try {
                                class_3103 = class_3102;
                                if (!bl) break block11;
                                if (class_3103.field_1724 == null) break block12;
                            }
                            catch (RuntimeException runtimeException) {
                                throw SakuraBootstrap.fn5(runtimeException);
                            }
                            class_3103 = class_3102;
                        }
                        catch (RuntimeException runtimeException) {
                            throw SakuraBootstrap.fn5(runtimeException);
                        }
                    }
                    try {
                        try {
                            try {
                                if (class_3103.field_1687 == null) break block12;
                                UtilHelper2.fn21();
                                SakuraBootstrap.fn18(false);
                                n = ((flag1) ? 1 : 0);
                                if (!bl) break block13;
                            }
                            catch (RuntimeException runtimeException) {
                                throw SakuraBootstrap.fn5(runtimeException);
                            }
                            if (n == 0) break block12;
                        }
                        catch (RuntimeException runtimeException) {
                            throw SakuraBootstrap.fn5(runtimeException);
                        }
                        long l = System.currentTimeMillis() - longVal1 - SakuraBootstrap.fn630();
                        n = l == 0L ? 0 : (l < 0L ? -1 : 1);
                    }
                    catch (RuntimeException runtimeException) {
                        throw SakuraBootstrap.fn5(runtimeException);
                    }
                }
                if (n > 0) {
                    SakuraBootstrap.fn629();
                }
            }
        });
        WorldRenderEvents.END_MAIN.register(SakuraBootstrap::fn2);
        HudElementRegistry.addLast((class_2960)SakuraBootstrap.fn91("hud"), SakuraBootstrap::fn3);
        HudElementRegistry.addLast((class_2960)SakuraBootstrap.fn91("cinematic_top"), (class_3322, class_97792) -> Cinematic.fn1(class_3322, false));
        HudElementRegistry.attachElementAfter((class_2960)VanillaHudElements.SLEEP, (class_2960)SakuraBootstrap.fn91("cinematic"), (class_3322, class_97792) -> Cinematic.fn1(class_3322, true));
        HudElementRegistry.replaceElement((class_2960)VanillaHudElements.HOTBAR, hudElement -> (class_3322, class_97792) -> {
            block5: {
                boolean bl = SakuraBootstrap.fn632();
                try {
                    block4: {
                        try {
                            if (!Hotbar.fn81()) break block4;
                            Hotbar.field1.fn1(class_3322);
                            if (bl) break block5;
                        }
                        catch (RuntimeException runtimeException) {
                            throw SakuraBootstrap.fn5(runtimeException);
                        }
                    }
                    hudElement.render(class_3322, class_97792);
                }
                catch (RuntimeException runtimeException) {
                    throw SakuraBootstrap.fn5(runtimeException);
                }
            }
        });
        boolean bl = SakuraBootstrap.fn633();
        HudElementRegistry.replaceElement((class_2960)VanillaHudElements.BOSS_BAR, hudElement -> SakuraBootstrap.fn1(hudElement, "Boss Bar"));
        HudElementRegistry.replaceElement((class_2960)VanillaHudElements.SCOREBOARD, hudElement -> SakuraBootstrap.fn1(hudElement, "Scoreboard"));
        HudElementRegistry.replaceElement((class_2960)VanillaHudElements.CROSSHAIR, hudElement -> (arg_0, arg_1) -> SakuraBootstrap.fn1(hudElement, arg_0, arg_1));
        AttackEntityCallback.EVENT.register((class_16572, class_19372, class_12682, class_12972, class_39662) -> {
            boolean bl2 = SakuraBootstrap.fn632();
            if (class_19372.method_8608()) {
                UtilHelper2.fn1(class_12972);
                for (Module module : field2.fn328()) {
                    block7: {
                        Module module2;
                        block6: {
                            try {
                                try {
                                    module2 = module;
                                    if (!bl2) break block6;
                                    if (!module2.fn273()) break block7;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw SakuraBootstrap.fn5(runtimeException);
                                }
                                module2 = module;
                            }
                            catch (RuntimeException runtimeException) {
                                throw SakuraBootstrap.fn5(runtimeException);
                            }
                        }
                        module2.fn3(class_12972);
                    }
                    if (bl2) continue;
                }
            }
            return class_1269.field_5811;
        });
        UseBlockCallback.EVENT.register((class_16572, class_19372, class_12682, class_39652) -> {
            block6: {
                int n;
                class_2338 class_23382;
                block7: {
                    boolean bl3 = SakuraBootstrap.fn632();
                    try {
                        if (!class_19372.method_8608() || class_16572 != class_310.method_1551().field_1724) break block6;
                    }
                    catch (RuntimeException runtimeException) {
                        throw SakuraBootstrap.fn5(runtimeException);
                    }
                    class_23382 = class_39652.method_17777();
                    boolean bl2 = class_19372.method_8321(class_23382) instanceof class_1263;
                    int n2 = ((class_16572.method_5998(class_12682).method_7909() instanceof class_1747) ? 1 : 0);
                    try {
                        try {
                            InteractFX.fn1(class_23382, class_39652.method_17780(), bl2, n2 != 0);
                            n = n2;
                            if (!bl3) break block7;
                            if (n == 0) break block6;
                        }
                        catch (RuntimeException runtimeException) {
                            throw SakuraBootstrap.fn5(runtimeException);
                        }
                        n = class_23382.method_10263();
                    }
                    catch (RuntimeException runtimeException) {
                        throw SakuraBootstrap.fn5(runtimeException);
                    }
                }
                NeonGrid.fn1((double)n + 0.5, (double)class_23382.method_10260() + 0.5, 0.8f);
            }
            return class_1269.field_5811;
        });
        ClientPlayerBlockBreakEvents.AFTER.register((class_6382, class_7462, class_23382, class_26802) -> {
            class_746 class_7463;
            class_746 class_7464;
            block10: {
                block9: {
                    BreakEffects breakEffects = field2.fn1(BreakEffects.class);
                    boolean bl3 = SakuraBootstrap.fn632();
                    try {
                        try {
                            try {
                                if (breakEffects == null) break block9;
                                class_7464 = class_7462;
                                class_7463 = class_310.method_1551().field_1724;
                                if (!bl3) break block10;
                            }
                            catch (RuntimeException runtimeException) {
                                throw SakuraBootstrap.fn5(runtimeException);
                            }
                            if (class_7464 != class_7463) break block9;
                        }
                        catch (RuntimeException runtimeException) {
                            throw SakuraBootstrap.fn5(runtimeException);
                        }
                        breakEffects.fn3(class_23382, class_26802);
                    }
                    catch (RuntimeException runtimeException) {
                        throw SakuraBootstrap.fn5(runtimeException);
                    }
                }
                class_7464 = class_7462;
                class_7463 = class_310.method_1551().field_1724;
            }
            try {
                if (class_7464 == class_7463) {
                    NeonGrid.fn1((double)class_23382.method_10263() + 0.5, (double)class_23382.method_10260() + 0.5, 1.0f);
                }
            }
            catch (RuntimeException runtimeException) {
                throw SakuraBootstrap.fn5(runtimeException);
            }
        });
        ClientPlayConnectionEvents.JOIN.register((class_6342, packetSender, class_3102) -> {
            UtilHelper2.fn22();
            FishingFX.fn74();
        });
        ClientPlayConnectionEvents.DISCONNECT.register((class_6342, class_3102) -> class_3102.execute(() -> {
            UtilHelper2.fn22();
            FishingFX.fn74();
            SystemMediaBridge.fn5(false);
            SkyLyrics.fn74();
            ScoreboardHud.fn74();
        }));
        ClientLifecycleEvents.CLIENT_STOPPING.register(class_3102 -> {
            SystemMediaBridge.fn43();
            SakuraBootstrap.fn629();
        });
        boolean bl2 = bl;
        try {
            if (bl2) {
                Module.fn2(new int[5]);
            }
        }
        catch (RuntimeException runtimeException) {
            throw SakuraBootstrap.fn5(runtimeException);
        }
    }

    /*
     * Unable to fully structure code
     */
    private static void fn18(boolean var0) {
      java.util.Iterator<Module> var2_1 = null;
      boolean v0 = false;
      boolean var1_2 = false;
        var2_1 = SakuraBootstrap.field2.fn328().iterator();
        var1_2 = SakuraBootstrap.fn632();
        while (var2_1.hasNext()) {
            Module var3_3 = var2_1.next();
            if (var3_3.fn273() && CombatModule.fn3(var3_3) == var0) {
                try {
                    var3_3.fn75();
                }
                catch (RuntimeException var4_4) {
                    SakuraBootstrap.field1.error("Error ticking module {}", (Object)var3_3.fn269(), (Object)var4_4);
                }
            }
        }
    }

    private static HudElement fn1(HudElement hudElement, String string) {
        return (class_3322, class_97792) -> {
            try {
                if (!Removals.fn25(string)) {
                    hudElement.render(class_3322, class_97792);
                }
            }
            catch (RuntimeException runtimeException) {
                throw SakuraBootstrap.fn5(runtimeException);
            }
        };
    }

    /*
     * Unable to fully structure code
     */
    public static void fn63(int var0) {
      boolean v10 = false;
      int v4 = 0;
      int v5 = 0;
      boolean var1_2 = false;
      ClickGUI var3_3 = null;
      class_310 var2_1 = null;
      class_310 v0 = null;
        block39: {
            block42: {
                block41: {
                    block40: {
                        block38: {
                            var2_1 = class_310.method_1551();
                            var1_2 = SakuraBootstrap.fn633();
                            v0 = var2_1;
                            if (var1_2) break block38;
                            {
                                block45: {
                                    if (v0.field_1755 != null) break block39;
                                    break block45;
                                }
                                v0 = var2_1;
                            }
                        }
                        {
                            if (v0.field_1724 == null || var0 == -1) break block39;
                        }
                        var3_3 = SakuraBootstrap.fn626();
                        v4 = var0;
                        v5 = var3_3.fn275();
                        if (v4 == v5) {
                            var2_1.method_1507((class_437)new ClassicClickGuiScreen());
                            return;
                        }
                        if (var3_3.fn275() == -1 && var0 == (int)SakuraBootstrap.longVal2) {
                            var2_1.method_1507((class_437)new ClassicClickGuiScreen());
                            return;
                        }
                    }
                }
            }
            for (Module var5_5 : SakuraBootstrap.field2.fn328()) {
                if (var5_5.fn78() && var5_5.fn275() == var0) {
                    var5_5.fn274();
                }
                if (var5_5.fn273()) {
                    try {
                        var5_5.fn20(var0);
                    } catch (RuntimeException var6_6) {
                        SakuraBootstrap.field1.error("Error handling a key for module {}", (Object)var5_5.fn269(), (Object)var6_6);
                    }
                }
            }
        }
    }

    public static void fn16(Module module) {
        boolean bl = SakuraBootstrap.fn632();
        if (!flag2) {
            Module module2;
            block9: {
                block10: {
                    NotificationsHud notificationsHud = field2.fn1(NotificationsHud.class);
                    try {
                        try {
                            try {
                                try {
                                    module2 = notificationsHud;
                                    if (!bl) break block9;
                                    if (module2 == null) break block10;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw SakuraBootstrap.fn5(runtimeException);
                                }
                                module2 = notificationsHud;
                                if (!bl) break block9;
                            }
                            catch (RuntimeException runtimeException) {
                                throw SakuraBootstrap.fn5(runtimeException);
                            }
                            if (!module2.fn273()) break block10;
                        }
                        catch (RuntimeException runtimeException) {
                            throw SakuraBootstrap.fn5(runtimeException);
                        }
                        notificationsHud.fn1(module);
                    }
                    catch (RuntimeException runtimeException) {
                        throw SakuraBootstrap.fn5(runtimeException);
                    }
                }
                module2 = module;
            }
            ScoreboardHud.fn1(module2);
        }
    }

    public static void fn628() {
        block7: {
            boolean bl;
            block8: {
                block9: {
                    boolean bl2;
                    block6: {
                        bl2 = SakuraBootstrap.fn632();
                        try {
                            bl = flag2;
                            if (!bl2) break block6;
                            if (bl) break block7;
                        }
                        catch (RuntimeException runtimeException) {
                            throw SakuraBootstrap.fn5(runtimeException);
                        }
                        bl = flag1;
                    }
                    try {
                        try {
                            if (!bl2) break block8;
                            if (bl) break block9;
                        }
                        catch (RuntimeException runtimeException) {
                            throw SakuraBootstrap.fn5(runtimeException);
                        }
                        longVal1 = System.currentTimeMillis();
                    }
                    catch (RuntimeException runtimeException) {
                        throw SakuraBootstrap.fn5(runtimeException);
                    }
                }
                bl = true;
            }
            flag1 = bl;
        }
    }

    public static void fn629() {
        block3: {
            HudHelper2 hudHelper2;
            block2: {
                boolean bl = SakuraBootstrap.fn633();
                try {
                    hudHelper2 = field4;
                    if (bl) break block2;
                    if (hudHelper2 == null) break block3;
                }
                catch (RuntimeException runtimeException) {
                    throw SakuraBootstrap.fn5(runtimeException);
                }
                hudHelper2 = field4;
            }
            hudHelper2.fn11();
        }
        flag1 = false;
    }

    private static long fn630() {
        boolean bl = SakuraBootstrap.fn633();
        try {
            long l;
            block6: {
                block5: {
                    ClickGUI clickGUI;
                    block4: {
                        ClickGUI clickGUI2 = SakuraBootstrap.fn626();
                        try {
                            clickGUI = clickGUI2;
                            if (bl) break block4;
                            if (clickGUI == null) break block5;
                        }
                        catch (RuntimeException runtimeException) {
                            throw SakuraBootstrap.fn5(runtimeException);
                        }
                        clickGUI = clickGUI2;
                    }
                    l = (long)(clickGUI.field17.fn718() * 1000.0f);
                    break block6;
                }
                l = 2000L;
            }
            return l;
        }
        catch (RuntimeException runtimeException) {
            return 2000L;
        }
    }

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ void fn1(HudElement var0, class_332 var1_1, class_9779 var2_2) {
      boolean var3_4 = false;
      Crosshair var4_3 = null;
        block8: {
            block9: {
                var4_3 = SakuraBootstrap.field2.fn1(Crosshair.class);
                var3_4 = SakuraBootstrap.fn633();
                {
                    if (var4_3 != null && var4_3.fn81()) break block8;
                    var0.render(var1_1, var2_2);
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    private static /* synthetic */ void fn3(class_332 var0, class_9779 var1_1) {
      boolean v3 = false;
      boolean v7 = false;
      boolean var2_3 = false;
      boolean var5_5 = false;
      class_310 var3_2 = null;
      class_310 v0 = null;
      float var4_4 = 0.0f;
        block29: {
            block31: {
                block30: {
                    block28: {
                        var3_2 = class_310.method_1551();
                        var2_3 = SakuraBootstrap.fn633();
                        v0 = var3_2;
                        if (var2_3) break block28;
                        {
                            block36: {
                                if (v0.field_1724 == null) break block29;
                                break block36;
                            }
                            v0 = var3_2;
                        }
                    }
                    v3 = v0.field_1690.field_1842;
                    if (var2_3) break block30;
                    {
                        block37: {
                            if (v3) break block29;
                            break block37;
                        }
                        v3 = var3_2.field_1755 instanceof HudEditorScreen;
                    }
                }
                {
                    if (var2_3) break block31;
                    if (v3) break block29;
                }
                v3 = CleanUI.fn81();
            }
            if (v3) break block29;
            var4_4 = var1_1.method_60637(true);
            ConfigHelper1.floatVal1 = 1.0f;
            var5_5 = Cinematic.fn81();
            GuiBlurController.fn426();
            try {
                for (Module var7_7 : SakuraBootstrap.field2.fn328()) {
                    block33: {
                        block35: {
                            block34: {
                                block39: {
                                    block32: {
                                        if (var2_3) break block29;
                                        {
                                            block38: {
                                                v7 = var7_7.fn273();
                                                if (var2_3) break block32;
                                                break block38;
                                            }
                                            if (!v7) break block33;
                                        }
                                        v7 = var5_5;
                                    }
                                    if (var2_3) break block34;
                                    if (!var5_5) break block33;
                                    if (var7_7 instanceof HudModule) {
                                        try {
                                            var7_7.fn1(var0, var4_4);
                                        } catch (RuntimeException var8_8) {
                                            SakuraBootstrap.field1.error("Error rendering HUD module {}", (Object)var7_7.fn269(), (Object)var8_8);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (!var2_3) continue;
                    break;
                }
            }
            finally {
                GuiBlurController.fn427();
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    private static /* synthetic */ void fn2(WorldRenderContext var0) {
      boolean var1_2 = false;
      class_310 var2_1 = null;
      class_310 v0 = null;
      float var3_3 = 0.0f;
        block26: {
            block25: {
                var2_1 = class_310.method_1551();
                var1_2 = SakuraBootstrap.fn632();
                v0 = var2_1;
                if (!var1_2) break block25;
                {
                    block28: {
                        if (v0.field_1687 == null) break block26;
                        break block28;
                    }
                    v0 = var2_1;
                }
            }
            if (var2_1.field_1724 == null) break block26;
            try {
                var3_3 = var2_1.method_61966().method_60637(true);
                WorldFxRenderer.fn3(var0);
                for (Module var5_8 : SakuraBootstrap.field2.fn328()) {
                    block27: {
                        if (!var1_2) break block26;
                        {
                            if (!var5_8.fn273()) break block27;
                        }
                        try {
                            var5_8.fn1(var0, var3_3);
                        }
                        catch (RuntimeException var6_9) {
                            SakuraBootstrap.field1.error("Error rendering the world for module {}", (Object)var5_8.fn269(), (Object)var6_9);
                        }
                    }
                    if (var1_2) continue;
                    break;
                }
            }
            catch (Throwable var3_5) {
                SakuraBootstrap.field1.error("WorldFx initialization/render error; skipping frame", var3_5);
            }
            finally {
                try {
                    WorldFxRenderer.fn655();
                }
                catch (Throwable var3_4) {
                    SakuraBootstrap.field1.error("WorldFx cleanup error; skipping frame", var3_4);
                }
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        SakuraBootstrap.fn19(true);
        str1 = "sakura";
        longVal2 = 6421403521281884308L ^ 4203048450426864076L;
        field1 = LoggerFactory.getLogger("Sakura");
    }

    public static void fn19(boolean bl) {
        flag3 = bl;
    }

    public static boolean fn632() {
        return flag3;
    }

    public static boolean fn633() {
        boolean bl = SakuraBootstrap.fn632();
        return !bl;
    }

    private static RuntimeException fn5(RuntimeException runtimeException) {
        return runtimeException;
    }

    private static String fn27(int n, int n2) {
        int n3 = (n ^ 0xFFFF8AD5) & 0xFFFF;
        if (arr2[n3] == null) {
            int n4;
            char[] cArray = arr1[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 96;
                case 1 -> 233;
                case 2 -> 122;
                case 3 -> 88;
                case 4 -> 56;
                case 5 -> 156;
                case 6 -> 37;
                case 7 -> 133;
                case 8 -> 22;
                case 9 -> 177;
                case 10 -> 151;
                case 11 -> 108;
                case 12 -> 25;
                case 13 -> 10;
                case 14 -> 222;
                case 15 -> 207;
                case 16 -> 195;
                case 17 -> 12;
                case 18 -> 248;
                case 19 -> 250;
                case 20 -> 100;
                case 21 -> 83;
                case 22 -> 185;
                case 23 -> 110;
                case 24 -> 194;
                case 25 -> 221;
                case 26 -> 227;
                case 27 -> 153;
                case 28 -> 116;
                case 29 -> 36;
                case 30 -> 235;
                case 31 -> 162;
                case 32 -> 82;
                case 33 -> 161;
                case 34 -> 65;
                case 35 -> 75;
                case 36 -> 200;
                case 37 -> 47;
                case 38 -> 69;
                case 39 -> 54;
                case 40 -> 55;
                case 41 -> 94;
                case 42 -> 187;
                case 43 -> 31;
                case 44 -> 40;
                case 45 -> 80;
                case 46 -> 159;
                case 47 -> 118;
                case 48 -> 15;
                case 49 -> 219;
                case 50 -> 186;
                case 51 -> 59;
                case 52 -> 13;
                case 53 -> 136;
                case 54 -> 67;
                case 55 -> 126;
                case 56 -> 239;
                case 57 -> 158;
                case 58 -> 5;
                case 59 -> 20;
                case 60 -> 231;
                case 61 -> 74;
                case 62 -> 213;
                case 63 -> 86;
                case 64 -> 98;
                case 65 -> 21;
                case 66 -> 93;
                case 67 -> 106;
                case 68 -> 208;
                case 69 -> 142;
                case 70 -> 137;
                case 71 -> 28;
                case 72 -> 204;
                case 73 -> 169;
                case 74 -> 4;
                case 75 -> 62;
                case 76 -> 199;
                case 77 -> 167;
                case 78 -> 134;
                case 79 -> 178;
                case 80 -> 174;
                case 81 -> 217;
                case 82 -> 41;
                case 83 -> 11;
                case 84 -> 32;
                case 85 -> 188;
                case 86 -> 6;
                case 87 -> 179;
                case 88 -> 184;
                case 89 -> 249;
                case 90 -> 241;
                case 91 -> 85;
                case 92 -> 105;
                case 93 -> 211;
                case 94 -> 3;
                case 95 -> 181;
                case 96 -> 139;
                case 97 -> 16;
                case 98 -> 101;
                case 99 -> 132;
                case 100 -> 245;
                case 101 -> 72;
                case 102 -> 138;
                case 103 -> 48;
                case 104 -> 29;
                case 105 -> 35;
                case 106 -> 198;
                case 107 -> 2;
                case 108 -> 0;
                case 109 -> 95;
                case 110 -> 53;
                case 111 -> 238;
                case 112 -> 27;
                case 113 -> 252;
                case 114 -> 193;
                case 115 -> 119;
                case 116 -> 111;
                case 117 -> 160;
                case 118 -> 131;
                case 119 -> 45;
                case 120 -> 192;
                case 121 -> 89;
                case 122 -> 42;
                case 123 -> 123;
                case 124 -> 113;
                case 125 -> 210;
                case 126 -> 140;
                case 127 -> 127;
                case 128 -> 23;
                case 129 -> 228;
                case 130 -> 171;
                case 131 -> 97;
                case 132 -> 121;
                case 133 -> 246;
                case 134 -> 135;
                case 135 -> 130;
                case 136 -> 215;
                case 137 -> 114;
                case 138 -> 43;
                case 139 -> 150;
                case 140 -> 163;
                case 141 -> 30;
                case 142 -> 14;
                case 143 -> 145;
                case 144 -> 254;
                case 145 -> 216;
                case 146 -> 51;
                case 147 -> 49;
                case 148 -> 240;
                case 149 -> 52;
                case 150 -> 212;
                case 151 -> 9;
                case 152 -> 164;
                case 153 -> 125;
                case 154 -> 38;
                case 155 -> 155;
                case 156 -> 19;
                case 157 -> 57;
                case 158 -> 149;
                case 159 -> 191;
                case 160 -> 230;
                case 161 -> 102;
                case 162 -> 18;
                case 163 -> 115;
                case 164 -> 81;
                case 165 -> 255;
                case 166 -> 104;
                case 167 -> 226;
                case 168 -> 170;
                case 169 -> 141;
                case 170 -> 229;
                case 171 -> 79;
                case 172 -> 202;
                case 173 -> 203;
                case 174 -> 50;
                case 175 -> 223;
                case 176 -> 205;
                case 177 -> 201;
                case 178 -> 154;
                case 179 -> 91;
                case 180 -> 234;
                case 181 -> 144;
                case 182 -> 218;
                case 183 -> 232;
                case 184 -> 87;
                case 185 -> 189;
                case 186 -> 129;
                case 187 -> 33;
                case 188 -> 17;
                case 189 -> 236;
                case 190 -> 71;
                case 191 -> 124;
                case 192 -> 92;
                case 193 -> 103;
                case 194 -> 183;
                case 195 -> 172;
                case 196 -> 84;
                case 197 -> 143;
                case 198 -> 78;
                case 199 -> 197;
                case 200 -> 214;
                case 201 -> 44;
                case 202 -> 66;
                case 203 -> 206;
                case 204 -> 39;
                case 205 -> 147;
                case 206 -> 58;
                case 207 -> 120;
                case 208 -> 24;
                case 209 -> 128;
                case 210 -> 34;
                case 211 -> 196;
                case 212 -> 73;
                case 213 -> 224;
                case 214 -> 60;
                case 215 -> 146;
                case 216 -> 8;
                case 217 -> 76;
                case 218 -> 148;
                case 219 -> 173;
                case 220 -> 176;
                case 221 -> 70;
                case 222 -> 166;
                case 223 -> 225;
                case 224 -> 64;
                case 225 -> 247;
                case 226 -> 253;
                case 227 -> 107;
                case 228 -> 165;
                case 229 -> 244;
                case 230 -> 90;
                case 231 -> 152;
                case 232 -> 63;
                case 233 -> 237;
                case 234 -> 117;
                case 235 -> 175;
                case 236 -> 180;
                case 237 -> 1;
                case 238 -> 46;
                case 239 -> 220;
                case 240 -> 109;
                case 241 -> 251;
                case 242 -> 157;
                case 243 -> 182;
                case 244 -> 7;
                case 245 -> 168;
                case 246 -> 190;
                case 247 -> 61;
                case 248 -> 99;
                case 249 -> 112;
                case 250 -> 68;
                case 251 -> 26;
                case 252 -> 243;
                case 253 -> 209;
                case 254 -> 242;
                default -> 77;
            };
            int n6 = (n2 & 0xFF) - n5;
            if (n6 < 0) {
                n6 += 256;
            }
            if ((n4 = ((n2 & 0xFFFF) >>> 8) - n5) < 0) {
                n4 += 256;
            }
            int n7 = 0;
            while (n7 < cArray.length) {
                int n8 = n7 % 2;
                int n9 = n7;
                char[] cArray2 = cArray;
                char c = cArray[n9];
                if (n8 == 0) {
                    cArray2[n9] = (char)(c ^ n6);
                    n6 = ((n6 >>> 3 | n6 << 5) ^ cArray[n7]) & 0xFF;
                } else {
                    cArray2[n9] = (char)(c ^ n4);
                    n4 = ((n4 >>> 3 | n4 << 5) ^ cArray[n7]) & 0xFF;
                }
                ++n7;
            }
            SakuraBootstrap.arr2[n3] = new String(cArray).intern();
        }
        return arr2[n3];
    }
}

