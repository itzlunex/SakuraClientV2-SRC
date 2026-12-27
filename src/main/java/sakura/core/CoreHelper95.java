package sakura.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.BeforeTranslucent;
import sakura.module.Ambience;
import sakura.module.Animations;
import sakura.module.Aurora;
import sakura.module.BlockWave;
import sakura.module.Bloom;
import sakura.module.BodyAura;
import sakura.module.BreakEffects;
import sakura.module.Camera;
import sakura.module.Caustics;
import sakura.module.Cinematic;
import sakura.module.Clouds;
import sakura.module.ColorGrading;
import sakura.module.CombatModule;
import sakura.module.Companion;
import sakura.module.Constellations;
import sakura.module.Crosshair;
import sakura.module.CustomSky;
import sakura.module.DamageNumbers;
import sakura.module.Embers;
import sakura.module.FOV;
import sakura.module.Fireworks;
import sakura.module.FlightFX;
import sakura.module.Footsteps;
import sakura.module.ForceField;
import sakura.module.GlassPlayer;
import sakura.module.Guardians;
import sakura.module.HaloHat;
import sakura.module.HandAura;
import sakura.module.HitLightning;
import sakura.module.HitMarker;
import sakura.module.HitParticles;
import sakura.module.Hotbar;
import sakura.module.InteractFX;
import sakura.module.ItemAura;
import sakura.module.JumpCircles;
import sakura.module.KillEffects;
import sakura.module.MagicCircle;
import sakura.module.Meteors;
import sakura.module.Module;
import sakura.module.ModuleRegistry;
import sakura.module.MoodCloud;
import sakura.module.NeonGrid;
import sakura.module.Overgrowth;
import sakura.module.Performance;
import sakura.module.ProjectileTrail;
import sakura.module.Removals;
import sakura.module.ReverseKB;
import sakura.module.Rift;
import sakura.module.ScreenEffects;
import sakura.module.Shaders;
import sakura.module.SkyLyrics;
import sakura.module.SwingTrail;
import sakura.module.Tail;
import sakura.module.TargetESP;
import sakura.module.TeleportFX;
import sakura.module.TextMaker;
import sakura.module.TotemEffects;
import sakura.module.Trails;
import sakura.module.TxTMaker;
import sakura.module.WaterFX;
import sakura.module.Wings;
import sakura.module.World;
import sakura.screen.RoseShaderRenderer;
import sakura.ui.ProfileSyncManager;

public final class CoreHelper95 {
   private final List<Module> list1 = new ArrayList<>();
   private final List<Module> list2 = Collections.unmodifiableList(this.list1);
   private static final List<Class<? extends Module>> list3 = List.of(
      TargetESP.class,
      HitParticles.class,
      KillEffects.class,
      JumpCircles.class,
      BlockWave.class,
      ProjectileTrail.class,
      Trails.class,
      HaloHat.class,
      DamageNumbers.class,
      TotemEffects.class,
      Ambience.class,
      CustomSky.class,
      Hotbar.class,
      HitMarker.class,
      WatermarkHud.class,
      ArrayListHud.class,
      SessionInfoHud.class,
      TargetHud.class,
      NotificationsHud.class,
      Animations.class
   );

   public CoreHelper95() {
      this.fn4(ModuleRegistry.fn195());
      this.fn4(ModuleRegistry.fn159());
      this.fn4(ModuleRegistry.fn171());
      this.fn4(ModuleRegistry.fn147());
      this.fn4(ModuleRegistry.fn207());
      this.fn4(ModuleRegistry.fn183());
      this.fn4(ModuleRegistry.fn231());
      this.fn4(ModuleRegistry.fn219());
      this.fn4(ModuleRegistry.fn243());
      this.fn4(ModuleRegistry.fn196());
      this.fn4(ModuleRegistry.fn160());
      this.fn4(ModuleRegistry.fn172());
      this.fn4(ModuleRegistry.fn148());
      this.fn4(ModuleRegistry.fn208());
      this.fn4(ModuleRegistry.fn184());
      this.fn4(ModuleRegistry.fn232());
      this.fn4(ModuleRegistry.fn220());
      this.fn4(ModuleRegistry.fn244());
      this.fn4(ModuleRegistry.fn197());
      this.fn4(ModuleRegistry.fn161());
      this.fn4(ModuleRegistry.fn173());
      this.fn4(ModuleRegistry.fn149());
      this.fn4(ModuleRegistry.fn209());
      this.fn4(ModuleRegistry.fn185());
      this.fn4(ModuleRegistry.fn233());
      this.fn4(ModuleRegistry.fn221());
      this.fn4(ModuleRegistry.fn245());
      this.fn4(ModuleRegistry.fn198());
      this.fn4(ModuleRegistry.fn162());
      this.fn4(ModuleRegistry.fn174());
      this.fn4(ModuleRegistry.fn150());
      this.fn4(ModuleRegistry.fn210());
      this.fn4(ModuleRegistry.fn186());
      this.fn4(ModuleRegistry.fn234());
      this.fn4(ModuleRegistry.fn222());
      this.fn4(ModuleRegistry.fn246());
      this.fn4(ModuleRegistry.fn199());
      this.fn4(ModuleRegistry.fn163());
      this.fn4(ModuleRegistry.fn175());
      this.fn4(ModuleRegistry.fn151());
      this.fn4(ModuleRegistry.fn211());
      this.fn4(ModuleRegistry.fn187());
      this.fn4(ModuleRegistry.fn235());
      this.fn4(ModuleRegistry.fn223());
      this.fn4(ModuleRegistry.fn247());
      this.fn4(ModuleRegistry.fn200());
      this.fn4(ModuleRegistry.fn164());
      this.fn4(ModuleRegistry.fn176());
      this.fn4(new GlassPlayer());
      this.fn4(new TxTMaker());
      this.fn4(ModuleRegistry.fn152());
      this.fn4(ModuleRegistry.fn212());
      this.fn4(ModuleRegistry.fn188());
      this.fn4(ModuleRegistry.fn236());
      this.fn4(ModuleRegistry.fn224());
      this.fn4(ModuleRegistry.fn248());
      this.fn4(ModuleRegistry.fn201());
      this.fn4(ModuleRegistry.fn165());
      this.fn4(new FOV());
      this.fn4(new HandAura());
      this.fn4(new SkyLyrics());
      this.fn4(new ReverseKB());
      this.fn4(ModuleRegistry.fn177());
      this.fn4(ModuleRegistry.fn153());
      this.fn4(ModuleRegistry.fn213());
      this.fn4(ModuleRegistry.fn189());
      this.fn4(ModuleRegistry.fn237());
      this.fn4(ModuleRegistry.fn225());
      this.fn4(ModuleRegistry.fn249());
      this.fn4(ModuleRegistry.fn202());
      this.fn4(ModuleRegistry.fn166());
      this.fn4(ModuleRegistry.fn178());
      this.fn4(ModuleRegistry.fn154());
      this.fn4(ModuleRegistry.fn214());
      this.fn4(ModuleRegistry.fn190());
      this.fn4(ModuleRegistry.fn238());
      this.fn4(ModuleRegistry.fn226());
      this.fn4(ModuleRegistry.fn250());
      this.fn4(ModuleRegistry.fn203());
      this.fn4(ModuleRegistry.fn167());
      this.fn4(ModuleRegistry.fn179());
      this.fn4(ModuleRegistry.fn155());
      this.fn4(ModuleRegistry.fn215());
      this.fn4(ModuleRegistry.fn191());
      this.fn4(ModuleRegistry.fn239());
      this.fn4(ModuleRegistry.fn227());
      this.fn4(ModuleRegistry.fn251());
      this.fn4(ModuleRegistry.fn204());
      this.fn4(ModuleRegistry.fn168());
      this.fn4(ModuleRegistry.fn180());
      this.fn4(ModuleRegistry.fn156());
      this.fn4(ModuleRegistry.fn216());
      this.fn4(ModuleRegistry.fn192());
      this.fn4(ModuleRegistry.fn240());
      this.fn4(ModuleRegistry.fn228());
      this.fn4(ModuleRegistry.fn252());
      this.fn4(ModuleRegistry.fn205());
      this.fn4(ModuleRegistry.fn169());
      this.fn4(ModuleRegistry.fn181());
      this.fn4(ModuleRegistry.fn157());
      this.fn4(ModuleRegistry.fn217());
      this.fn4(ModuleRegistry.fn193());
      this.fn4(ModuleRegistry.fn241());
      this.fn4(ModuleRegistry.fn229());
      this.fn4(ModuleRegistry.fn253());
      this.fn4(ModuleRegistry.fn206());
      this.fn4(ModuleRegistry.fn170());
      this.fn4(ModuleRegistry.fn182());
      this.fn4(ModuleRegistry.fn158());
      this.fn4(ModuleRegistry.fn218());
      this.fn4(ModuleRegistry.fn194());
      this.fn4(ModuleRegistry.fn242());
      this.fn4(ModuleRegistry.fn230());
      this.fn4(ModuleRegistry.fn254());
      ProfileSyncManager.fn3(this);
      CombatModule.fn2(this);
      this.fn4(new TextMaker());
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(var1, var2) -> var2.execute(() -> {
         Module[] var10000 = Category.fn120();
         Iterator var2x = this.list1.iterator();
         Module[] var1x = var10000;

         while (var2x.hasNext()) {
            Module var3 = (Module)var2x.next();
            boolean var6 = var3 instanceof Reach;
            if (var1x != null) {
               if (var6) {
                  Reach var4 = (Reach)var3;
                  var4.fn74();
               }

               var6 = var3 instanceof TriggerBot;
            }

            if (var1x != null) {
               if (var6) {
                  TriggerBot var5 = (TriggerBot)var3;
                  var5.fn316();
               }

               var6 = var3 instanceof CombatModule;
            }

            label41: {
               label52: {
                  if (var1x != null) {
                     if (!var6) {
                        break label41;
                     }

                     if (var1x == null) {
                        break label52;
                     }

                     var6 = var3.fn273();
                  }

                  if (!var6) {
                     break label41;
                  }

               }

               var3.fn1(false, false);
            }

            if (var1x == null) {
               break;
            }
         }
      }));
      WorldRenderEvents.BEFORE_TRANSLUCENT.register((BeforeTranslucent)var0 -> RoseShaderRenderer.fn456());
   }

   public void fn4(Module var1) {
      this.list1.add(var1);
   }

   public List<Module> fn328() {
      return this.list2;
   }

   public List<Module> fn1(Category var1) {
      Module[] _op10000 = Category.fn120();
      ArrayList var3 = new ArrayList();
      Module[] var2 = _op10000;

      for (Module var5 : this.list1) {
         if (var5.fn144() == var1) {
            var3.add(var5);
         }

         if (var2 == null) {
            break;
         }
      }

      return var3;
   }

   public <M extends Module> M fn1(Class<M> var1) {
      Class<M> var5 = null;
      Module[] _op10000 = Category.fn120();
      Iterator var3 = this.list1.iterator();
      Module[] var2 = _op10000;

      Module var10001;
      while (true) {
         if (var3.hasNext()) {
            Module var4 = (Module)var3.next();
            var5 = var1;
            var10001 = var4;
            if (var2 == null) {
               break;
            }

            if (var1.isInstance(var4)) {
               var5 = var1;
               var10001 = var4;
               break;
            }

            if (var2 != null) {
               continue;
            }
         }

         return null;
      }

      return (M)var5.cast(var10001);
   }

   public void fn329() {
      Module[] _op10000 = Category.fn120();
      Iterator var2 = list3.iterator();
      Module[] var1 = _op10000;

      while (var2.hasNext()) {
         label19: {
            Class var3 = (Class)var2.next();
            Module var4 = this.fn1(var3);
            Module var5 = var4;
            if (var1 != null) {
               if (var4 == null) {
                  break label19;
               }

               var5 = var4;
            }

            var5.fn1(true, false);
         }

         if (var1 == null) {
            break;
         }
      }
   }

   public void fn30(String var1) {
      CoreHelper95 var13 = null;
      Module[] var2;
      int var10000;
      var2 = Category.fn120();
      byte var5 = -1;
      var10000 = var1.hashCode();
      label108:
      if (var2 != null) {
         switch (var10000) {
            case 80618:
               var10000 = ((var1.equals("PvP")) ? 1 : 0);
               if (var2 == null) {
                  break label108;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 0;
               if (var2 != null) {
                  break;
               }
            case -692503587:
               var10000 = ((var1.equals("Cinematic")) ? 1 : 0);
               if (var2 == null) {
                  break label108;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 1;
               if (var2 != null) {
                  break;
               }
            case -1565776511:
               var10000 = ((var1.equals("Minimal")) ? 1 : 0);
               if (var2 == null) {
                  break label108;
               }

               if (var10000 != 0) {
                  var5 = 2;
               }
         }

         var10000 = var5;
      }

      List<Class<?>> var11 = null;
      label89: {
         if (var2 != null) {
            switch (var10000) {
               case 0:
                  var10000 = 30;
                  break;
               case 1:
                  var11 = List.of(
                     Ambience.class,
                     Aurora.class,
                     Meteors.class,
                     Clouds.class,
                     ColorGrading.class,
                     World.class,
                     Trails.class,
                     HaloHat.class,
                     Wings.class,
                     JumpCircles.class,
                     BlockWave.class,
                     KillEffects.class,
                     Camera.class,
                     NotificationsHud.class,
                     Performance.class,
                     CustomSky.class,
                     Footsteps.class,
                     ScreenEffects.class,
                     ScoreboardHud.class,
                     TotemEffects.class,
                     Companion.class,
                     BodyAura.class,
                     NeonGrid.class,
                     TeleportFX.class,
                     Cinematic.class,
                     MagicCircle.class,
                     Fireworks.class,
                     MoodCloud.class,
                     FlightFX.class,
                     Guardians.class,
                     ForceField.class,
                     Bloom.class,
                     Tail.class,
                     Constellations.class,
                     WaterFX.class,
                     InteractFX.class,
                     ItemAura.class,
                     Embers.class,
                     Rift.class,
                     Caustics.class,
                     Overgrowth.class,
                     Shaders.class
                  );
                  break label89;
               case 2:
                  var11 = List.of(WatermarkHud.class, NotificationsHud.class, Removals.class, TargetESP.class, HitParticles.class, Performance.class);
                  break label89;
               default:
                  var11 = new java.util.ArrayList<>(list3);
                  break label89;
            }
         }

         Class[] var12 = new Class[var10000];
         var12[0] = TargetHud.class;
         var12[1] = ComboHud.class;
         var12[2] = Crosshair.class;
         var12[3] = CompassHud.class;
         var12[4] = DurabilityHud.class;
         var12[5] = KillBannerHud.class;
         var12[6] = DeathPointHud.class;
         var12[7] = ArrayListHud.class;
         var12[8] = HotkeysHud.class;
         var12[9] = PotionsHud.class;
         var12[10] = ArmorHud.class;
         var12[11] = CoordinatesHud.class;
         var12[12] = SessionInfoHud.class;
         var12[13] = TargetESP.class;
         var12[14] = SwingTrail.class;
         var12[15] = ProjectileTrail.class;
         var12[16] = HitParticles.class;
         var12[17] = KillEffects.class;
         var12[18] = Animations.class;
         var12[19] = Removals.class;
         var12[20] = NotificationsHud.class;
         var12[21] = Performance.class;
         var12[22] = DamageNumbers.class;
         var12[23] = TotemEffects.class;
         var12[24] = HitMarker.class;
         var12[25] = Hotbar.class;
         var12[26] = BreakEffects.class;
         var12[27] = HitLightning.class;
         var12[28] = TeleportFX.class;
         var12[29] = FlightFX.class;
         var11 = List.of(var12);
      }

      List<Class<?>> var3;
      label84: {
         var3 = var11;
         if (var1.equals("Cinematic")) {
            var13 = this;
            if (var2 == null) {
               break label84;
            }

            ColorGrading var4 = this.fn1(ColorGrading.class);
            if (var4 != null) {
               var4.fn24("Cinematic");
            }
         }

         var13 = this;
      }

      Iterator var9 = var13.list1.iterator();

      label77:
      while (true) {
         boolean var14 = var9.hasNext();

         label75:
         while (var14) {
            label114: {
               Module var10 = (Module)var9.next();
               var14 = var10.fn78();
               if (var2 != null) {
                  if (!var14) {
                     break label114;
                  }

                  var14 = false;
               }

               boolean var6 = var14;

               for (Class<?> var8 : var3) {
                  var14 = var8.isInstance(var10);
                  if (var2 == null) {
                     continue label75;
                  }

                  label62: {
                     if (var2 != null) {
                        if (!var14) {
                           break label62;
                        }

                        var14 = true;
                     }

                     var6 = var14;
                     if (var2 != null) {
                        break;
                     }
                  }

                  if (var2 == null) {
                     break;
                  }
               }

               var10.fn1(var6, false);
            }

            if (var2 == null) {
               return;
            }
            continue label77;
         }

         return;
      }
   }

   public void fn330() {
      Module[] var10000 = Category.fn120();
      Iterator var2 = this.list1.iterator();
      Module[] var1 = var10000;

      while (true) {
         if (var2.hasNext()) {
            Module var3 = (Module)var2.next();
            var3.fn126();
            if (var1 == null) {
               break;
            }

            label30: {
               label40: {
                  boolean var4 = var3.fn78();
                  if (var1 != null) {
                     if (!var4) {
                        break label30;
                     }

                     if (var1 == null) {
                        break label40;
                     }

                     var4 = var3.fn273();
                  }

                  if (!var4) {
                     break label30;
                  }

               }

               var3.fn1(false, false);
            }

            if (var1 != null) {
               continue;
            }
         }

         this.fn329();
         break;
      }
   }
}
