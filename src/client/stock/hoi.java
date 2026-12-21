// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import java.util.Set;
import spenefett.gui.darkfall.SFDocumentOptionsGui$HideBackgroundWindow;

public class hoi
extends npa {
    public static final String amfa = "AnimationSpeed";
    public static final String amfb = "ClutterizerSelector";
    public static final String amfc = "ClutteringDuration";
    public static final String amfd = "ConfirmItemDrops";
    public static final String creo = "ShowTargetUseHints";
    public static final String amfe = "ConfirmBatchMoveTrash";
    public static final String amff = "ConfirmItemDropOnGround";
    public static final String amfg = "ConfirmPurchases";
    public static final String amfh = "ConfirmDisableHitProtection";
    public static final String amfi = "ConfirmRebindings";
    public static final String amfj = "TooltipSpeed";
    public static final String amfk = "AutoTooltipDuration";
    public static final String crep = "SelectedSkillAutoTooltip";
    public static final String amfl = "ActiveWindowOpacity";
    public static final String amfm = "InactiveWindowOpacity";
    public static final String amfn = "GamemodeWindowOpacity";
    public static final String amfo = "IdentifyDistantTargets";
    public static final String amfp = "ShowDescriptionWindow";
    public static final String amfq = "ShowCompassWindow";
    public static final String creq = "CompassShowQuests";
    public static final String crer = "CompassShowPartyMembers";
    public static final String cres = "CompassShowPartyLeaders";
    public static final String cret = "CompassShowPartyWaypoint";
    public static final String creu = "CompassShowClanWaypoints";
    public static final String crev = "CompassShowAnnotations";
    public static final String crew = "CompassShowMarkerNames";
    public static final String crex = "PartyWaypointColumnApplied";
    public static final String crey = "CompassAnnotationMaxDistance";
    public static final String amfr = "MinimapOptions";
    public static final String amfs = "WorldmapOptions";
    public static final String amft = "VitalStatsOptions";
    public static final String amfu = "VitalStatsMountOptions";
    public static final String cgxt = "VitalStatsPartyOptions";
    public static final String amfv = "ShowTutorialNextTime";
    private static final String amfw = "DisplayFPS";
    private static final String amfx = "DisplayPing";
    private static final String amfy = "ItemCounterSize";
    private static final String amfz = "ItemCounterHorizontal";
    public static final String amga = "HotbarAutocollapse";
    public static final String amgb = "ShowBuffTimers";
    public static final String crez = "MobHealthBars";
    public static final String crfa = "MobCastBars";
    public static final String crfb = "ShowSoulCounter";
    public static final String crfc = "TelegraphColor";
    public static final String crfd = "TelegraphOutlineOpacity";
    public static final String crfe = "TelegraphFillOpacity";
    public static final String crff = "TelegraphFillColor";
    public static final double crfg = 0.3;
    public static final double crfh = 0.35;
    public static final double crfi = 0.35;
    public static final double crfj = 0.7;
    public static final String crfk = "DamageNumberColor";
    public static final String crfl = "HealingNumberColor";
    public static final String crfm = "MobHealthBarColor";
    public static final String amgc = "BuffTimerDisplayInSeconds";
    public static final String amgd = "DurabilityInInventory";
    public static final String amge = "UseLegacyHealthBarParty";
    public static final String amgf = "UseLegacyHealthBarTargeting";
    public static final String clfn = "ShowTargetHealthPercent";
    public static final String amgg = "OpenCorpseWarningMessage";
    public static final String amgh = "UseOnScreenWaypoint";
    public static final String amgi = "HidePaperdollCooldownRing";
    public static final String cedr = "HideBuffsOutsideGUIMode";
    public static final String clqy = "ShowPartyOverheadIcon";
    public static final String clqz = "ShowClanOverheadIcon";
    public static final String ceds = "ShowCombatNumbers";
    public static final String cgxu = "HudBarsUnlocked";
    public static final String amgj = "LatestAnnouncement";
    public static final String crfn = "GuiDefaultsRevision";
    public static final String crfo = "TutorialHotbarCleared";
    public static final String amgk = "SeenTutorialTopics";
    public static final String crfp = "HiddenAnnotations";

    static String aab(SFDocumentOptionsGui$HideBackgroundWindow sFDocumentOptionsGui$HideBackgroundWindow) {
        return "HideBackground" + sFDocumentOptionsGui$HideBackgroundWindow.name();
    }

    static String aac(SFDocumentOptionsGui$HideBackgroundWindow sFDocumentOptionsGui$HideBackgroundWindow) {
        return "HideBackgroundAlways" + sFDocumentOptionsGui$HideBackgroundWindow.name();
    }

    public hoi() {
        super(hoj.amgr);
    }

    public final hol mcw() {
        return (hol)this.btz(amfr);
    }

    public final hon mcx() {
        return (hon)this.btz(amfs);
    }

    public final hop mcy() {
        return (hop)this.btz(amft);
    }

    public final hop mcz() {
        return (hop)this.btz(amfu);
    }

    public final hop vfe() {
        return (hop)this.btz(cgxt);
    }

    public final nqc mda() {
        return (nqc)this.btz(amfa);
    }

    public final npu mdb() {
        return (npu)this.btz(amfw);
    }

    public npu mdc() {
        return (npu)this.btz(amfx);
    }

    public final nqk mdd() {
        return (nqk)this.btz(amfb);
    }

    public final nqk xsl() {
        return (nqk)this.btz(crfc);
    }

    public final nqk xsm() {
        return (nqk)this.btz(crff);
    }

    public final nqc xsn() {
        return (nqc)this.btz(crfd);
    }

    public final nqc xso() {
        return (nqc)this.btz(crfe);
    }

    public final nqk xsp() {
        return (nqk)this.btz(crfk);
    }

    public final nqk xsq() {
        return (nqk)this.btz(crfl);
    }

    public final nqk xsr() {
        return (nqk)this.btz(crfm);
    }

    public final npu mde() {
        return (npu)this.btz(amgg);
    }

    public final nqc mdf() {
        return (nqc)this.btz(amfc);
    }

    public final npu xss() {
        return (npu)this.btz(crep);
    }

    public final npu xst() {
        return (npu)this.btz(creo);
    }

    public final npu mdg() {
        return (npu)this.btz(amfd);
    }

    public final npu mdh() {
        return (npu)this.btz(amfe);
    }

    public final npu mdi() {
        return (npu)this.btz(amff);
    }

    public final npu mdj() {
        return (npu)this.btz(amfg);
    }

    public final npu mdk() {
        return (npu)this.btz(amfh);
    }

    public final npu mdl() {
        return (npu)this.btz(amfi);
    }

    public final nqc mdm() {
        return (nqc)this.btz(amfj);
    }

    public final nqc mdn() {
        return (nqc)this.btz(amfk);
    }

    public final nqc mdo() {
        return (nqc)this.btz(amfl);
    }

    public final nqc mdp() {
        return (nqc)this.btz(amfm);
    }

    public final nqc mdq() {
        return (nqc)this.btz(amfn);
    }

    public final npu mdr() {
        return (npu)this.btz(amfo);
    }

    public final npu mds() {
        return (npu)this.btz(amfp);
    }

    public final npu xsu() {
        return (npu)this.btz(creq);
    }

    public final npu xsv() {
        return (npu)this.btz(crer);
    }

    public final npu xsw() {
        return (npu)this.btz(cres);
    }

    public final npu xsx() {
        return (npu)this.btz(cret);
    }

    public final npu xsy() {
        return (npu)this.btz(creu);
    }

    public final npu aad(SFDocumentOptionsGui$HideBackgroundWindow sFDocumentOptionsGui$HideBackgroundWindow) {
        return (npu)this.btz(hoi.aab(sFDocumentOptionsGui$HideBackgroundWindow));
    }

    public final npu aae(SFDocumentOptionsGui$HideBackgroundWindow sFDocumentOptionsGui$HideBackgroundWindow) {
        return (npu)this.btz(hoi.aac(sFDocumentOptionsGui$HideBackgroundWindow));
    }

    public final npu xsz() {
        return (npu)this.btz(crev);
    }

    public final npu xta() {
        return (npu)this.btz(crew);
    }

    public final npu xtb() {
        return (npu)this.btz(crex);
    }

    public final nra xtc() {
        return (nra)this.btz(crey);
    }

    public final npu mdt() {
        return (npu)this.btz(amfq);
    }

    public final npu mdu() {
        return (npu)this.btz(amfv);
    }

    public final npu xtd() {
        return (npu)this.btz(crfo);
    }

    public final npu mdv() {
        return (npu)this.btz(amga);
    }

    public final npu vff() {
        return (npu)this.btz(cgxu);
    }

    public final nra mdw() {
        return (nra)this.btz(amfy);
    }

    public final npu mdx() {
        return (npu)this.btz(amfz);
    }

    public final npu mdy() {
        return (npu)this.btz(amgb);
    }

    public final npu xte() {
        return (npu)this.btz(crez);
    }

    public final npu xtf() {
        return (npu)this.btz(crfa);
    }

    public final npu xtg() {
        return (npu)this.btz(crfb);
    }

    public final npu mdz() {
        return (npu)this.btz(amgc);
    }

    public final npu mea() {
        return (npu)this.btz(amgd);
    }

    public final npu meb() {
        return (npu)this.btz(amge);
    }

    public final npu mec() {
        return (npu)this.btz(amgf);
    }

    public final npu wex() {
        return (npu)this.btz(clfn);
    }

    public final nra med() {
        return (nra)this.btz(amgj);
    }

    public final nra xth() {
        return (nra)this.btz(crfn);
    }

    public final npu mee() {
        return (npu)this.btz(amgh);
    }

    public final npu mef() {
        return (npu)this.btz(amgi);
    }

    public final npu uvd() {
        return (npu)this.btz(cedr);
    }

    public final npu whi() {
        return (npu)this.btz(clqy);
    }

    public final npu whj() {
        return (npu)this.btz(clqz);
    }

    public final npu uve() {
        return (npu)this.btz(ceds);
    }

    public final nrt xti() {
        return (nrt)this.btz(crfp);
    }

    private nrt meg() {
        return (nrt)this.btz(amgk);
    }

    public final Set meh() {
        HashSet<String> hashSet = new HashSet<String>();
        String string = this.meg().suf();
        if (string != null) {
            for (String string2 : string.split(",")) {
                String string3 = string2.trim();
                if (string3.length() <= 0) continue;
                hashSet.add(string3);
            }
        }
        return hashSet;
    }

    public final boolean ayx(String string) {
        return string != null && this.meh().contains(string);
    }

    public final void ayy(String string) {
        if (string == null || string.length() == 0) {
            return;
        }
        Set set2 = this.meh();
        if (set2.add(string)) {
            this.meg().buc(hoi.aar(set2));
        }
    }

    public final void mei() {
        this.meg().buc("");
    }

    private static String aar(Set set2) {
        StringBuilder stringBuilder = new StringBuilder();
        for (String string : set2) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(",");
            }
            stringBuilder.append(string);
        }
        return stringBuilder.toString();
    }
}

