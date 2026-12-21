// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import spenefett.gui.darkfall.SFDocumentOptionsGui$HideBackgroundWindow;
import spenefett.gui.darkfall.SFGuiDarkfall$ClutterizerSelector;
import spenefett.gui.darkfall.SFGuiDarkfall$CombatColor;
import spenefett.gui.darkfall.SFGuiDarkfall$TelegraphColor;
import spenefett.gui.darkfall.SFGuiDarkfall$TelegraphFillColor;

public class hoj
extends npb {
    public static final nqf amgl = new nqf(2.0, 10000.0);
    public static final nqn amgm = new nqn(SFGuiDarkfall$ClutterizerSelector.class);
    public static final nqf amgn = new nqf(0.001, 2.0);
    public static final nqn crfq = new nqn(SFGuiDarkfall$TelegraphColor.class);
    public static final nqn crfr = new nqn(SFGuiDarkfall$TelegraphFillColor.class);
    public static final nqn crfs = new nqn(SFGuiDarkfall$CombatColor.class);
    public static final nqf crft = new nqf(0.1, 1.0);
    public static final nqf amgo = new nqf(0.0, 2.0);
    public static final nqf amgp = new nqf(0.2, 5.0);
    public static final nqf amgq = new nqf(0.3, 1.0);
    public static final hoj amgr = new hoj();

    public hoj() {
        super(hoi.class, Arrays.asList(new npc(amgl, "AnimationSpeed", new nqe(2000.0)), new npc(amgm, "ClutterizerSelector", new nqm(amgm, SFGuiDarkfall$ClutterizerSelector.FADING)), new npc(amgn, "ClutteringDuration", new nqe(0.2f)), new npc(npx.bvgg, "ConfirmItemDrops", new npw(true)), new npc(npx.bvgg, "ShowTargetUseHints", new npw(true)), new npc(npx.bvgg, "ConfirmBatchMoveTrash", new npw(true)), new npc(npx.bvgg, "ConfirmItemDropOnGround", new npw(true)), new npc(npx.bvgg, "ConfirmPurchases", new npw(true)), new npc(npx.bvgg, "ConfirmDisableHitProtection", new npw(true)), new npc(npx.bvgg, "ConfirmRebindings", new npw(true)), new npc(amgo, "TooltipSpeed", new nqe(0.2)), new npc(amgp, "AutoTooltipDuration", new nqe(2.0)), new npc(npx.bvgg, "SelectedSkillAutoTooltip", new npw(true)), new npc(amgq, "ActiveWindowOpacity", new nqe(1.0)), new npc(amgq, "InactiveWindowOpacity", new nqe(0.8)), new npc(amgq, "GamemodeWindowOpacity", new nqe(0.8)), new npc(npx.bvgg, "IdentifyDistantTargets", new npw(false)), new npc(npx.bvgg, "ShowDescriptionWindow", new npw(true)), new npc(npx.bvgg, "ShowCompassWindow", new npw(true)), new npc(npx.bvgg, "CompassShowQuests", new npw(true)), new npc(npx.bvgg, "CompassShowPartyMembers", new npw(true)), new npc(npx.bvgg, "CompassShowPartyLeaders", new npw(true)), new npc(npx.bvgg, "CompassShowPartyWaypoint", new npw(true)), new npc(npx.bvgg, "CompassShowClanWaypoints", new npw(true)), new npc(npx.bvgg, "CompassShowAnnotations", new npw(true)), new npc(npx.bvgg, hoi.aab(SFDocumentOptionsGui$HideBackgroundWindow.Minimap), new npw(true)), new npc(npx.bvgg, hoi.aab(SFDocumentOptionsGui$HideBackgroundWindow.StatusBar), new npw(true)), new npc(npx.bvgg, hoi.aab(SFDocumentOptionsGui$HideBackgroundWindow.WeaponBar), new npw(true)), new npc(npx.bvgg, hoi.aab(SFDocumentOptionsGui$HideBackgroundWindow.Voice), new npw(true)), new npc(npx.bvgg, hoi.aab(SFDocumentOptionsGui$HideBackgroundWindow.PartyFrames), new npw(true)), new npc(npx.bvgg, hoi.aab(SFDocumentOptionsGui$HideBackgroundWindow.Chat), new npw(false)), new npc(npx.bvgg, hoi.aac(SFDocumentOptionsGui$HideBackgroundWindow.Minimap), new npw(false)), new npc(npx.bvgg, hoi.aac(SFDocumentOptionsGui$HideBackgroundWindow.StatusBar), new npw(false)), new npc(npx.bvgg, hoi.aac(SFDocumentOptionsGui$HideBackgroundWindow.WeaponBar), new npw(false)), new npc(npx.bvgg, hoi.aac(SFDocumentOptionsGui$HideBackgroundWindow.Voice), new npw(false)), new npc(npx.bvgg, hoi.aac(SFDocumentOptionsGui$HideBackgroundWindow.PartyFrames), new npw(false)), new npc(npx.bvgg, hoi.aac(SFDocumentOptionsGui$HideBackgroundWindow.Chat), new npw(false)), new npc(npx.bvgg, hoi.aab(SFDocumentOptionsGui$HideBackgroundWindow.Description), new npw(false)), new npc(npx.bvgg, hoi.aac(SFDocumentOptionsGui$HideBackgroundWindow.Description), new npw(false)), new npc(npx.bvgg, hoi.aab(SFDocumentOptionsGui$HideBackgroundWindow.MountStatusBar), new npw(false)), new npc(npx.bvgg, hoi.aac(SFDocumentOptionsGui$HideBackgroundWindow.MountStatusBar), new npw(false)), new npc(npx.bvgg, "CompassShowMarkerNames", new npw(true)), new npc(npx.bvgg, "PartyWaypointColumnApplied", new npw(false)), new npc(new nrd(100, 5000, 100), "CompassAnnotationMaxDistance", new nrc(1000)), new npc(hom.amil, "MinimapOptions", new hol()), new npc(hoo.amim, "WorldmapOptions", new hon()), new npc(hoq.amjc, "VitalStatsOptions", new hop()), new npc(hoq.amjc, "VitalStatsMountOptions", new hop()), new npc(hoq.amjc, "VitalStatsPartyOptions", new hop()), new npc(npx.bvgg, "DisplayFPS", new npw(true)), new npc(npx.bvgg, "DisplayPing", new npw(true)), new npc(npx.bvgg, "ShowTutorialNextTime", new npw(true)), new npc(npx.bvgg, "HotbarAutocollapse", new npw(false)), new npc(new nrd(2, 20, 1), "ItemCounterSize", new nrc(7)), new npc(npx.bvgg, "ItemCounterHorizontal", new npw(false)), new npc(npx.bvgg, "ShowBuffTimers", new npw(true)), new npc(npx.bvgg, "BuffTimerDisplayInSeconds", new npw(false)), new npc(npx.bvgg, "DurabilityInInventory", new npw(true)), new npc(npx.bvgg, "UseLegacyHealthBarParty", new npw(false)), new npc(npx.bvgg, "UseLegacyHealthBarTargeting", new npw(false)), new npc(npx.bvgg, "ShowTargetHealthPercent", new npw(true)), new npc(npx.bvgg, "UseOnScreenWaypoint", new npw(true)), new npc(npx.bvgg, "HidePaperdollCooldownRing", new npw(false)), new npc(npx.bvgg, "HideBuffsOutsideGUIMode", new npw(false)), new npc(npx.bvgg, "ShowPartyOverheadIcon", new npw(true)), new npc(npx.bvgg, "ShowClanOverheadIcon", new npw(true)), new npc(nrd.bvit, "LatestAnnouncement", new nrc(0)), new npc(nrd.bvit, "GuiDefaultsRevision", new nrc(0)), new npc(npx.bvgg, "ShowCombatNumbers", new npw(true)), new npc(nrw.bvke, "SeenTutorialTopics", new nrv("")), new npc(nrw.bvke, "HiddenAnnotations", new nrv("")), new npc(npx.bvgg, "HudBarsUnlocked", new npw(false)), new npc(npx.bvgg, "MobHealthBars", new npw(true)), new npc(npx.bvgg, "MobCastBars", new npw(true)), new npc(crfq, "TelegraphColor", new nqm(crfq, SFGuiDarkfall$TelegraphColor.RED)), new npc(crft, "TelegraphOutlineOpacity", new nqe(0.3)), new npc(crft, "TelegraphFillOpacity", new nqe(0.35)), new npc(crfr, "TelegraphFillColor", new nqm(crfr, SFGuiDarkfall$TelegraphFillColor.SAME_AS_OUTLINE)), new npc(npx.bvgg, "TutorialHotbarCleared", new npw(false)), new npc(crfs, "DamageNumberColor", new nqm(crfs, SFGuiDarkfall$CombatColor.DEFAULT)), new npc(crfs, "HealingNumberColor", new nqm(crfs, SFGuiDarkfall$CombatColor.DEFAULT)), new npc(crfs, "MobHealthBarColor", new nqm(crfs, SFGuiDarkfall$CombatColor.DEFAULT)), new npc(npx.bvgg, "ShowSoulCounter", new npw(true))));
    }

    @Override
    protected String mcv() {
        return "Gui Options";
    }
}

