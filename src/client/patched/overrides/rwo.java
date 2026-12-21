// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class rwo
extends lay {
    static final int cslu = 640;
    static final int cslv = 14;
    static final int cslw = 64;
    static final int cslx = 196;
    static final int csly = 12;
    static final int cslz = 300;
    static final int csma = 272;
    static final int csmb = 52;
    static final int csmc = 240;
    static final int csmd = 34;
    static final int csme = 338;
    static final int csmf = 386;
    static final double csmg = 0.0;
    private static final double csmh = 6.0;
    private final SFGuiDarkfall csmi;
    private final lfp csmj;
    private final double csmk;
    private double csml = -1.0;
    private int csiy = -1;
    private final ndk csmm = new rwp(this);

    public rwo(SFGuiDarkfall sFGuiDarkfall) {
        super((kbr)((Object)sFGuiDarkfall), null, sFGuiDarkfall.axln.ovw().getPointToCenter(new SFSize(640, 386)), new SFSize(640, 386));
        this.csmi = sFGuiDarkfall;
        this.csmk = sFGuiDarkfall.axkj.ryj();
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        int n = sFPveMasteryConfig == null ? 120 : Math.round(sFPveMasteryConfig.getPvpSuppressionSeconds());
        String string = n / 60 + ":" + (n % 60 < 10 ? "0" : "") + n % 60;
        String string2 = n % 60 == 0 ? n / 60 + (n == 60 ? " minute" : " minutes") : n + " seconds";
        rvh rvh2 = new rvh(sFGuiDarkfall, (kay)this);
        rvh2.aql(640, 386);
        rvh2.aaa("The Slayer's Rule", 14, 12, 612, 24, sFGuiDarkfall.awtk.awip, rvh.csak, SFComponentText.ALIGNMENT_X.CENTER);
        rvh2.aaa("Read this before you fight other players.", 14, 36, 612, 18, sFGuiDarkfall.awtk.awim, rvh.csam, SFComponentText.ALIGNMENT_X.CENTER);
        int n2 = 14;
        int n3 = 326;
        rvh2.aab(n2, 64, 300, 196, rvh.csaj);
        rvh2.aaa(n2, 64, 300, 196, 1, rvh.csan);
        rvh2.aaa("AGAINST MONSTERS", n2, 74, 300, 20, sFGuiDarkfall.awtk.awin, rvh.csan, SFComponentText.ALIGNMENT_X.CENTER);
        rvh2.aae("gui/resources/slayer_talisman_fine.dds", n2 + 150 - 60, 104, 52);
        rvh2.aae("gui/resources/mastery_emblem_deadeye.dds", n2 + 150 + 8, 104, 52);
        rvh2.aaa("Your talismans and your mastery work at full power.", n2 + 16, 172, 268, sFGuiDarkfall.awtk.awin, rvh.csal);
        rvh2.aab(n3, 64, 300, 196, rvh.csaj);
        rvh2.aaa(n3, 64, 300, 196, 1, rvh.csao);
        rvh2.aaa("IN PvP COMBAT", n3, 74, 300, 20, sFGuiDarkfall.awtk.awin, rvh.csao, SFComponentText.ALIGNMENT_X.CENTER);
        rvh2.aae("gui/effects/ef_pvp_combat.dds", n3 + 150 - 60, 104, 52);
        rvh2.aaa(string, n3 + 150 + 4, 116, 80, 28, sFGuiDarkfall.awtk.awip, rvh.csao, SFComponentText.ALIGNMENT_X.LEFT);
        int n4 = rvh2.aaa("Hit a player, or get hit by one, and this icon shows for " + string2 + ".", n3 + 16, 166, 268, sFGuiDarkfall.awtk.awim, rvh.csam);
        rvh2.aaa("While it shows, your talisman and mastery bonuses are OFF - against players AND monsters.", n3 + 16, n4 + 4, 268, sFGuiDarkfall.awtk.awin, rvh.csal);
        rvh2.aab(14, 272, 612, 52, rvh.csaj);
        rvh2.aaa(14, 272, 612, 52, 1, rvh.csah);
        rvh2.aaa("Every new hit restarts the " + string2 + ". Your party and your own faction never start it.", 14, 278, 612, 18, sFGuiDarkfall.awtk.awim, rvh.csam, SFComponentText.ALIGNMENT_X.CENTER);
        rvh2.aaa("Talismans are for monsters. In a fight with players they do nothing.", 14, 298, 612, 20, sFGuiDarkfall.awtk.awin, rvh.csak, SFComponentText.ALIGNMENT_X.CENTER);
        this.csmj = new lfp((kbr)((Object)sFGuiDarkfall), null, new SFPoint(200, 338), new SFSize(240, 34), SFControlButton.Mode.Click, sFGuiDarkfall.awyx, "I understand");
        this.csmj.pti().aaa(true, (ndm)this.csmm);
        this.aal((SFComponent)this.csmj);
        this.csmj.bga(false);
    }

    void aej(double d) {
        if (this.csml >= 0.0) {
            if (d - this.csml >= 6.0) {
                this.csml = -1.0;
                this.csmj.setText("Try again");
                this.csmj.bga(false);
            }
            return;
        }
        int n = (int)Math.ceil(0.0 - (d - this.csmk));
        if (n == this.csiy) {
            return;
        }
        this.csiy = n;
        if (n > 0) {
            this.csmj.setText("I understand (" + n + ")");
            this.csmj.bga(true);
        } else {
            this.csmj.setText("I understand");
            this.csmj.bga(false);
        }
    }

    void xzf() {
        if (this.csml >= 0.0 || this.csmi.axkj.ryj() - this.csmk < 0.0) {
            return;
        }
        this.csml = this.csmi.axkj.ryj();
        this.csmj.setText("...");
        this.csmj.bga(true);
        this.csmi.mfz().aad("say !slayer_guide_lesson", null, "");
    }
}

