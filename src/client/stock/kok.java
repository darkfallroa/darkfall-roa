// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kok
extends kay {
    private final ndk azke = new kol(this);
    public grh azkf;
    private jmy aofs;
    private boolean azkg = false;
    private kyo azkh;
    private kyo azki;
    private iuk ataw;
    private lft azkj;
    private int auyt;
    private boolean azkk = true;
    private Map azkl = ner.rzk();
    private deh hcs;
    private hsf azkm;
    private SFGuiDarkfall amkp;
    private LinkedList azjs = ner.rzo();
    kvo azkn;
    kyo azko;
    kyp azkp;
    kyp azkq;
    kyp azkr;

    public kok(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, grh grh2, int n, Map map2, hsf hsf2, deh deh2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.amkp = sFGuiDarkfall;
        this.azkp = sFGuiDarkfall.cwer;
        this.azkq = sFGuiDarkfall.cwes;
        this.azkr = sFGuiDarkfall.cwet;
        this.azkf = grh2;
        this.auyt = n;
        this.azkl = map2;
        this.azkm = hsf2;
        this.hcs = deh2;
        this.aofs = this.amkp.mfz().aofs;
        ium ium2 = new ium(sFGuiDarkfall.annr.amyh, sFGuiDarkfall.annr.crhd, sFGuiDarkfall.annr.amyj, sFGuiDarkfall.annr.amyv);
        this.ataw = new iuk(sFGuiDarkfall, null, new SFPoint(1, 14), new SFSize(280, 20), ium2, 0.0f, 100.0f, 0.0f, new nmc("crafting"));
        this.aal(this.ataw);
        int n2 = grh2.xep;
        hry hry2 = hry.cxk(n2);
        String string2 = hry2.miq().fjh();
        kvo kvo2 = new kvo((kbr)this.amkp, null, new SFPoint(50, 12), new SFSize(24, 24), sFGuiDarkfall.annr.crha);
        this.aal(kvo2);
        kvo kvo3 = new kvo((kbr)this.amkp, null, new SFPoint(50, 12), new SFSize(24, 24), hry2.fja());
        this.aal(kvo3);
        this.azko = new kyo(sFGuiDarkfall, null, new SFPoint(85, 0), new SFSize(200, 48), this.azkp, string2);
        this.aal(this.azko);
        this.azkh = new kyo(sFGuiDarkfall, null, new SFPoint(0, 0), new SFSize(50, 48), this.azkr, rne.fda(grh2.xeq) + 1 + " x");
        this.aal(this.azkh);
        this.azkn = new kvo((kbr)this.amkp, null, new SFPoint(0, 12), new SFSize(this.ovt() - 20, 24), sFGuiDarkfall.annr.crhb);
        this.aal(this.azkn);
        this.azkn.bew(true);
        this.azki = new kyo(sFGuiDarkfall, null, new SFPoint(85, 25), new SFSize(200, 12), this.azkq, string2);
        this.aal(this.azki);
        this.azki.bew(true);
        this.azkj = new lft((kbr)this.amkp, null, new SFPoint(this.ovt() - 32, 18), new SFSize(12, 12), SFControlButton$Mode.Click, sFGuiDarkfall.awyr, sFGuiDarkfall.annr.crhc);
        this.aal(this.azkj);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bdb(true);
    }

    @Override
    public void cne() {
        this.bdb(false);
        super.cne();
    }

    public void aan(double d, double d2, double d3) {
        double d4 = d2 - d;
        this.ataw.abh(0.0f, 1.0f);
        this.ataw.ahn(d4 > 0.0 ? (d3 - d) / d4 : 0.0);
    }

    public boolean pki() {
        return this.azkg;
    }

    public void bgb(boolean bl) {
        this.azkg = bl;
    }

    public boolean pkj() {
        return this.azkk;
    }

    public void bgc(boolean bl) {
        this.azkk = bl;
        if (!this.azkk) {
            this.azki.bdy("Not Enough Materials");
            this.azki.bew(false);
            this.azko.ddv(-6);
            this.azkn.bew(false);
        } else {
            this.azki.bew(true);
            this.azkn.bew(true);
            this.azko.ddv(0);
        }
    }

    public Map pkk() {
        return this.azkl;
    }

    public deh pkl() {
        return this.hcs;
    }

    public hsf pkm() {
        return this.azkm;
    }

    public void pkn() {
        this.aofs.aab(this);
    }

    private void bdb(boolean bl) {
        this.azkj.pti().aaa(bl, this.azke);
    }
}

