// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.components.NewWindowComponents.journal.quests.SFControllerJournalQuests;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kis
extends kgd {
    private final SFControllerJournalQuests aypd;
    private kjf aype;
    private kjd aypf;
    private lev aypg;
    private final SFGuiDarkfall ayph;
    private final int aypi = 250;
    private final SFSize aypj = new SFSize(250, 50);
    private final int aypk = 70;
    private SFPoint aypl = new SFPoint(250, 70);
    private lev aypm;
    private lev aypn;
    private laz aypo;
    private laz aypp;
    private kjj aypq;
    private kjk aypr;
    private kjh ayps;

    public kis(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.ayph = sFGuiDarkfall;
        this.aypd = new SFControllerJournalQuests(sFGuiDarkfall.mfz().aogb);
        this.abo(SFPoint.ZERO);
        SFSize sFSize2 = new SFSize(250, 100);
        SFPoint sFPoint = this.aype.ovm().newAdded(0, this.aype.ovu());
        this.aag(sFPoint, sFSize2);
        SFPoint sFPoint2 = new SFPoint(250, 0);
        SFSize sFSize3 = new SFSize(this.pgg(), 70);
        this.aaf(sFPoint2, sFSize3);
        this.aah(this.aypl, this.pgf());
    }

    private void aaf(SFPoint sFPoint, SFSize sFSize) {
        kjj kjj2 = new kjj(this.ayph, null, sFPoint, sFSize);
        this.aal(kjj2);
        kjj2.bew(true);
        this.aypq = kjj2;
        this.aypd.aaa(kjj2);
    }

    private SFSize pgf() {
        return new SFSize(this.pgg(), this.ovu() - 70);
    }

    private int pgg() {
        return this.ovt() - 250;
    }

    private void abo(SFPoint sFPoint) {
        this.aype = new kjf(this.ayph, "Quest factions list header", sFPoint, this.aypj);
        this.aype.aaa(this.ayph.awyn);
        this.aal(this.aype);
        this.aypd.aaa(this.aype);
    }

    private void aag(SFPoint sFPoint, SFSize sFSize) {
        this.aypg = new lev(this.ayph, null, sFPoint, sFSize, this.ayph.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.aypg.aaa(this.ayph.awyn);
        laz laz2 = new laz(this.ayph, null, SFPoint.ZERO, SFSize.btwg, this.ayph.axac);
        this.aypg.pvk().ouf().aaa(laz2);
        this.aypf = new kjd(this.ayph, null, SFPoint.ZERO, sFSize, laz2, this.aypg);
        laz2.aak(this.aypf.ovl());
        laz2.aal(this.aypf);
        this.aal(this.aypg);
        this.aypd.aaa(this.aypf);
    }

    private void aah(SFPoint sFPoint, SFSize sFSize) {
        this.aypm = this.aai(sFPoint, sFSize);
        this.aal(this.aypm);
        this.aypd.aaa(this.aypm);
        SFSize sFSize2 = sFSize.ajy(-25, -25);
        this.aypo = this.aaj(SFPoint.ZERO, sFSize2);
        this.aypm.pvk().ouf().aaa(this.aypo);
        this.aypr = new kjk(this.ayph, SFPoint.ZERO, sFSize2, this.aypo, this.aypd);
        this.aypo.aal(this.aypr);
        this.aypd.aaa(this.aypr);
        this.aypn = this.aai(sFPoint, sFSize);
        this.aal(this.aypn);
        this.aypd.aab(this.aypn);
        this.aypp = this.aaj(SFPoint.ZERO, sFSize2);
        this.aypn.pvk().ouf().aaa(this.aypp);
        this.ayps = new kjh(this.ayph, SFPoint.ZERO, sFSize2, this.aypp, this.aypd);
        this.aypn.bew(true);
        this.aypp.aal(this.ayps);
        this.aypd.aaa(this.ayps);
    }

    private lev aai(SFPoint sFPoint, SFSize sFSize) {
        return new lev(this.ayph, null, sFPoint, sFSize, this.ayph.axad, IViewport$ScrollbarUsage.IfNeeded, IViewport$ScrollbarUsage.Always);
    }

    private laz aaj(SFPoint sFPoint, SFSize sFSize) {
        return new laz(this.ayph, null, SFPoint.ZERO, sFSize, this.ayph.axac);
    }

    private void pgh() {
        SFSize sFSize = this.pgf();
        this.aypq.ddw(sFSize.W);
    }

    private void pgi() {
        int n = this.ovu() - this.aype.ovu();
        this.aypg.ddx(n);
    }

    @Override
    public void lzw() {
        super.lzw();
        this.wgd();
    }

    private void wgd() {
        this.pgh();
        this.pgi();
        SFSize sFSize = this.pgf();
        if (this.aypm != null) {
            this.aypm.aak(sFSize);
        }
        if (this.aypn != null) {
            this.aypn.aak(sFSize);
        }
        SFSize sFSize2 = sFSize.ajy(-25, -25);
        if (this.aypo != null) {
            this.aypo.aak(sFSize2);
        }
        if (this.aypr != null) {
            this.aypr.aak(sFSize2);
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        this.wgd();
        this.aypd.initialize();
    }

    @Override
    public void cne() {
        super.cne();
        this.aypd.abg();
    }
}

