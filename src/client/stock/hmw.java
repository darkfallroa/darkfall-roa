// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hmw
extends kpb {
    final llm alyk;
    private final lea alyl;
    private final lea alym;
    private final lfb alyn;
    private final lea alyo;
    private final lfb alyp;
    private final lfb crdz;
    private final lfb clvc;
    private final lea clvd;
    private final lea clve;
    private final lea alyq;
    private final lea alyr;
    private final lea alys;
    private final ndk alyt = new hmx(this);
    private final ndk alyu = new hmy(this);
    private final ndk clvf = new hmz(this);
    private final ndk alyv = new hna(this);
    private final ndk alyw = new rdx(this);
    private boolean Initialized;
    private final List alyx = ner.rzj();

    public hmw(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, llm llm2) {
        this(sFGuiDarkfall, string, sFPoint, n, sFGuiDarkfall.axau, llm2);
    }

    private hmw(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, kpe kpe2, llm llm2) {
        super((kbr)sFGuiDarkfall, string, sFPoint, new SFSize(n, 1000), kpe2);
        this.alyk = llm2;
        int n2 = 20;
        int n3 = 10;
        int n4 = 140;
        int n5 = this.ovt() - (kpe2.aznh.X * 2 + n4 + kpe2.azni.X);
        int n6 = kpe2.aznh.X;
        int n7 = kpe2.aznh.Y;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6, n7), new SFSize(n5, n2), this.lyt().awvu, nfb.bqnw.fjh());
        this.aal(sFComponentText);
        n6 = kpe2.aznh.X;
        this.alyl = this.aaa(sFGuiDarkfall, kpe2, "Slider for Mouse X Sensitivity", 250, n7 += n2 + n3, llm2.qfy(), 1, 0.1f, nfb.bqny);
        this.aal(this.alyl);
        n6 += n4 + kpe2.azni.X;
        n6 = kpe2.aznh.X;
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6, n7 += n2 + n3), new SFSize(n5, n2), this.lyt().awvu, nfb.bqnx.fjh());
        this.aal(sFComponentText);
        n6 = kpe2.aznh.X;
        this.alym = this.aaa(sFGuiDarkfall, kpe2, "Slider for Mouse Y Sensitivity", 250, n7 += n2 + n3, llm2.qfz(), 1, 0.1f, nfb.bqnz);
        this.aal(this.alym);
        n6 += n4 + kpe2.azni.X;
        n6 = kpe2.aznh.X;
        lfa lfa2 = this.lyt().awys;
        this.alyn = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n4 - lfa2.bbse.btyc.W, n7 += n2 + n3), new SFSize(lfa2.bbse.btyc.W + lfa2.bbsf + n5, n2), lfa2, llm2.qgb(), nfb.bqoa.fjh());
        this.aal(this.alyn);
        n6 += n4 + kpe2.azni.X;
        n6 = kpe2.aznh.X;
        this.alyo = new lea(this.axfv, null, new SFPoint(n6, n7 += n2 + n3), new SFSize(n4, n2), this.lyt().axca, llm2.qgc(), false, 5, 1.0E-5);
        this.aal(this.alyo);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n4 + kpe2.azni.X, n7), new SFSize(n5, n2), this.lyt().awvu, nfb.bqob.fjh());
        this.aal(sFComponentText);
        n6 = kpe2.aznh.X;
        this.alyp = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n4 - lfa2.bbse.btyc.W, n7 += n2 + n3), new SFSize(lfa2.bbse.btyc.W + lfa2.bbsf + n5, n2), lfa2, llm2.qga(), nfb.bqoc.fjh());
        this.aal(this.alyp);
        n6 = kpe2.aznh.X;
        this.crdz = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n4 - lfa2.bbse.btyc.W, n7 += n2 + n3), new SFSize(lfa2.bbse.btyc.W + lfa2.bbsf + n5, n2), lfa2, llm2.yqz(), nfb.cxkw.fjh());
        this.aal(this.crdz);
        n7 += n2 + n3;
        n6 = kpe2.aznh.X;
        n6 = kpe2.aznh.X;
        this.alyq = new lea(this.axfv, null, new SFPoint(n6, n7 += n2 + n3), new SFSize(n4, n2), this.lyt().axca, llm2.qgd(), false, 5, 1.0E-5);
        this.aal(this.alyq);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n4 + kpe2.azni.X, n7), new SFSize(n5, n2), this.lyt().awvu, nfb.bqod.fjh());
        this.aal(sFComponentText);
        n6 = kpe2.aznh.X;
        this.alyr = new lea(this.axfv, null, new SFPoint(n6, n7 += n2 + n3), new SFSize(n4, n2), this.lyt().axca, llm2.qge(), false, 5, 1.0E-5);
        this.aal(this.alyr);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n4 + kpe2.azni.X, n7), new SFSize(n5, n2), this.lyt().awvu, nfb.bqoe.fjh());
        this.aal(sFComponentText);
        n6 = kpe2.aznh.X;
        this.alys = new lea(this.axfv, null, new SFPoint(n6, n7 += n2 + n3), new SFSize(n4, n2), this.lyt().axca, llm2.qgf(), false, 5, 1.0E-5);
        this.aal(this.alys);
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6 += n4 + kpe2.azni.X, n7), new SFSize(n5, n2), this.lyt().awvu, nfb.bqof.fjh());
        this.aal(sFComponentText);
        n7 += n2;
        n6 = kpe2.aznh.X;
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6, n7 += n2 + n3), new SFSize(this.ovt() - kpe2.aznh.X * 2, n2), this.lyt().awvu, nfb.clwa.fjh());
        this.aal(sFComponentText);
        n6 = kpe2.aznh.X;
        this.clvc = new lfb(this.axfv, null, new SFPoint(n6, n7 += n2 + n3), new SFSize(this.ovt() - kpe2.aznh.X * 2, n2), lfa2, llm2.wik(), nfb.clwb.fjh());
        this.aal(this.clvc);
        n6 = kpe2.aznh.X;
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6, n7 += n2 + n3), new SFSize(this.ovt() - kpe2.aznh.X * 2, n2), this.lyt().awvu, nfb.clwc.fjh());
        this.aal(sFComponentText);
        n6 = kpe2.aznh.X;
        this.clvd = this.aaa(sFGuiDarkfall, kpe2, "Slider for Melee Sensitivity", 250, n7 += n2 + n3, llm2.wil(), 1, 0.1f, nfb.clwd);
        this.aal(this.clvd);
        n6 = kpe2.aznh.X;
        sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n6, n7 += n2 + n3), new SFSize(this.ovt() - kpe2.aznh.X * 2, n2), this.lyt().awvu, nfb.clwe.fjh());
        this.aal(sFComponentText);
        n6 = kpe2.aznh.X;
        this.clve = this.aaa(sFGuiDarkfall, kpe2, "Slider for First Person Sensitivity", 250, n7 += n2 + n3, llm2.wim(), 1, 0.1f, nfb.clwf);
        this.aal(this.clve);
        this.wif();
        this.ahm(n, (n7 += n2) + kpe2.aznh.Y);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
        this.psm();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        for (hnb hnb2 : this.alyx) {
            hnb2.mab();
        }
        this.alyx.clear();
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void lzv() {
        super.lzv();
        this.map();
    }

    private lea aaa(SFGuiDarkfall sFGuiDarkfall, kpe kpe2, String string, int n, int n2, nqc nqc2, int n3, float f, nhi nhi2) {
        lea lea2 = new lea(this.axfv, null, new SFPoint(kpe2.aznh.X, n2), new SFSize(n, 22), sFGuiDarkfall.axca, nqc2, false, n3, f);
        this.aal(lea2);
        int n4 = kpe2.aznh.X + n + kpe2.azni.X;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n4, n2), new SFSize(n + 50, 22), sFGuiDarkfall.awvu, "0");
        this.aal(sFComponentText);
        hnb hnb2 = new hnb(this, nqc2, sFComponentText, nhi2);
        hnb2.observeEvent();
        this.alyx.add(hnb2);
        return lea2;
    }

    private SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected void map() {
    }

    private void bal(boolean bl) {
        this.alyk.qfy().sqw().aaa(bl, this.alyt);
        this.alyk.qfz().sqw().aaa(bl, this.alyu);
        this.alyk.qgd().sqw().aaa(bl, this.alyv);
        this.alyk.qge().sqw().aaa(bl, this.alyw);
        this.alyk.wik().sqw().aaa(bl, this.clvf);
    }

    void wif() {
        boolean bl = this.alyk.wik().sse();
        if (this.clvd != null) {
            this.clvd.bga(!bl);
        }
        if (this.clve != null) {
            this.clve.bga(!bl);
        }
    }
}

