// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.NewWindowComponents.journal.quests.SFControllerJournalQuests;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kjh
extends kay {
    private static final int ayrs = 8;
    private final kay ayrt;
    final SFControllerJournalQuests ayru;
    private arf ayrv;
    private final SFGuiDarkfall ayrw;
    private static SFColorRGBA ayrx = sjj.cwcx;
    private kwy ayry;
    private final int ayrz = 30;
    private int ashk = 5;
    private int aysa = 4;
    private kwy aysb;
    private int aysc;
    private kwy aysd;
    private kwy ayse;
    private kwy aysf;
    private kwy aysg;
    private SFComponentText aoqr = null;
    private lfp apru;
    private kvo aysh = null;
    private SFComponentText aysi = null;
    private List aysj = ner.rzj();
    private ndk aysk = new kji(this);

    public kjh(kbr kbr2, SFPoint sFPoint, SFSize sFSize, kay kay2, SFControllerJournalQuests sFControllerJournalQuests) {
        super(kbr2, null, sFPoint, sFSize);
        this.ayrt = kay2;
        this.ayru = sFControllerJournalQuests;
        this.ayrw = (SFGuiDarkfall)kbr2;
        this.ayry = this.ayrw.awyf;
        this.aysb = this.ayrw.awye;
        this.aysd = this.ayrw.awyg;
        this.ayse = this.ayrw.awyh;
        this.aysf = this.ayrw.awyi;
        this.aysg = this.ayrw.awyj;
    }

    public void aac(arf arf2) {
        this.ayrv = arf2;
        this.phd();
        if (this.aoqr == null) {
            this.phe();
        }
        this.aoqr.bdx(new nmc(arf2.gcs).fjh());
        this.aoqr.ddx(this.aoqr.pqq());
        this.aysh.ddx(this.aoqr.ovu() + this.ashk * 2);
        this.aysi.ddv(this.aysh.ovu() + this.ashk);
        this.aysi.bdx(arf2.gdd.fjh());
        this.aysi.ddx(this.aysi.pqq() * this.aysi.pqn());
        int n = this.aysi.ovo() + this.aysi.ovu() + this.ashk * 2;
        this.ddx(n);
        this.ahy(this.ashk, n);
        this.ayrt.ddx(this.ovu());
    }

    private void phd() {
        for (ivp ivp2 : this.aysj) {
            ivp2.ous();
        }
        this.aysj.clear();
    }

    private void phe() {
        int n = 0;
        this.aysh = this.abp(new SFPoint(0, n));
        this.aal(this.aysh);
        this.aoqr = this.abq(new SFPoint(this.ashk, n += this.ashk));
        this.aal(this.aoqr);
        this.aoqr.ddx(this.aoqr.pqq());
        this.apru = this.abr(new SFPoint(this.aoqr.ovn() + this.aoqr.ovt(), n));
        this.aal(this.apru);
        this.aysh.ddx(n += this.ashk);
        this.aysi = this.abs(new SFPoint(this.ashk, n += this.aysa + this.ashk));
        this.aal(this.aysi);
        this.bal(true);
    }

    @Override
    public void cne() {
        super.cne();
        this.bal(false);
    }

    private void bal(boolean bl) {
        if (this.apru != null) {
            this.apru.pti().aaa(bl, this.aysk);
        }
    }

    private kvo abp(SFPoint sFPoint) {
        kvo kvo2 = new kvo((kbr)this.ayrw, null, sFPoint, new SFSize(this.ovt(), 0), this.ayrw.annr.awhl);
        kvo2.abw(ayrx);
        return kvo2;
    }

    private SFComponentText abq(SFPoint sFPoint) {
        return new SFComponentText(this.ayrw, null, sFPoint, new SFSize(this.ovt() - (30 + this.ashk * 2), 0), this.aysb, "");
    }

    private lfp abr(SFPoint sFPoint) {
        return new lfp((kbr)this.ayrw, null, sFPoint, new SFSize(30, this.aoqr.ovu()), SFControlButton$Mode.Click, this.ayrw.awyx, "X");
    }

    private SFComponentText abs(SFPoint sFPoint) {
        return new SFComponentText(this.ayrw, null, sFPoint, new SFSize(this.ovt() - this.ashk * 2, 0), this.aysd, "");
    }

    private void ahy(int n, int n2) {
        SFComponent sFComponent;
        SFPoint sFPoint = new SFPoint(n, n2);
        SFSize sFSize = new SFSize(64, 64);
        SFSize sFSize2 = new SFSize(sFSize.W, sFSize.H);
        for (int i = 0; i < this.ayrv.gde.length; ++i) {
            sFComponent = new ivp(this.ayrw, sFPoint, sFSize2, sFSize, this.ayrv.gde[i], this.ayrv.gdf[i]);
            this.aal(sFComponent);
            this.aysj.add(sFComponent);
            sFPoint = sFPoint.newAdded(sFSize2.W + 8, 0);
        }
        n2 += sFSize2.H + this.ashk;
        if (this.ayrv.MeditationPoints > 0) {
            String string = nfb.bswc.aad(new nls(this.ayrv.MeditationPoints)).fjh();
            sFComponent = new SFComponentText(this.ayrw, null, new SFPoint(this.ashk, n2 + this.ashk), new SFSize(this.ovt() - this.ashk * 2, 20), this.ayrw.awwn, string);
            this.aal(sFComponent);
            n2 += sFComponent.ovu();
        }
        this.ddx(n2);
    }

    @Override
    public void mug() {
        this.ayrt.owt();
        super.mug();
    }
}

