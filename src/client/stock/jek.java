// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jek
extends jgg {
    private final ndk atmn = new jel(this);
    private final ndk atmo = new jem(this);
    private final jpf atmp;
    private kvo atmq;
    private kvo atmr;
    jec atms;
    private lez atmt;
    public jet atmu;
    public jfu atmv;
    public jgk atmw;
    public jip atmx;
    public jjf atmy;
    public jhv atmz;
    private jgj atna;
    ndr atnb = new jen(this);

    public jek(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, ndk ndk2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.atmp = sFGuiDarkfall.mfz().aoft;
        this.atmq = new kvo((kbr)this.amkp, null, new SFPoint(0, 0), new SFSize(sFSize.W, 40), sFGuiDarkfall.awtk.awmg);
        this.aal(this.atmq);
        this.atmr = new kvo((kbr)this.amkp, null, new SFPoint(0, 39), new SFSize(sFSize.W + 2, sFSize.H), sFGuiDarkfall.awtk.awmg);
        this.aal(this.atmr);
        this.atmu = new jet(sFGuiDarkfall, null, new SFPoint(5, 47), new SFSize(400, sFSize.H - 40));
        this.aal(this.atmu);
        this.atmv = new jfu(sFGuiDarkfall, null, new SFPoint(this.atmu.ovt() + this.atmu.ovn() + 5, 47), new SFSize(sFSize.W - this.atmu.ovt() - 35, 705));
        this.aal(this.atmv);
        this.atmx = new jip(sFGuiDarkfall, null, new SFPoint(5, 47), new SFSize(sFSize.W - 35, sFSize.H - 40));
        this.aal(this.atmx);
        this.atmx.bew(true);
        this.atmy = new jjf(sFGuiDarkfall, null, new SFPoint(5, 0), new SFSize(sFSize.W, sFSize.H - 40));
        this.aal(this.atmy);
        this.atmy.bew(true);
        this.atmz = new jhv(sFGuiDarkfall, null, new SFPoint(5, 47), new SFSize(sFSize.W - 35, sFSize.H - 40));
        this.aal(this.atmz);
        this.atmz.bew(true);
        this.atmw = new jgk(sFGuiDarkfall, null, new SFPoint(0, 0), new SFSize(sFSize.W, 40));
        this.aal(this.atmw);
        int n = sFSize.H - 40;
        this.atms = new jec(sFGuiDarkfall, null, new SFPoint(this.atmv.ovn(), n - 45), new SFSize(this.atmv.ovt(), 38), null, null, ndk2);
        this.aal(this.atms);
        this.nua();
    }

    @Override
    public void lzw() {
        super.lzw();
    }

    @Override
    public SFSize aad(SFSize sFSize) {
        return super.aad(sFSize);
    }

    @Override
    public void cnd() {
        super.cnd();
    }

    @Override
    public void cne() {
        this.bal(false);
        super.cne();
    }

    public void aap(String string, boolean bl) {
        if (this.atna != null) {
            this.atna.ous();
            this.atna = null;
        }
        this.atna = new jgj(this, this.nvk(), null, new SFPoint(this.nvk().antn.atts.ovt() / 2 - 200, this.nvk().antn.atts.ovu() / 2 - 30), new SFSize(400, 60), string, bl);
        this.aal(this.atna);
    }

    public void ntz() {
        if (this.atna != null) {
            this.atna.ous();
            this.atna = null;
        }
    }

    @Override
    public boolean cww(int n) {
        super.cww(n);
        this.atmu.atob.dbi(n);
        this.atmv.atqn.dbi(n);
        this.atmv.atqo.dbi(n);
        this.atmx.cww(n);
        this.atmz.cww(n);
        return true;
    }

    private void naw() {
        SFSize sFSize = this.ovl();
        this.atmq.ddw(sFSize.W);
        this.atmr.ahm(sFSize.W + 2, sFSize.H);
        this.atmu.ddx(sFSize.H);
        this.atmv.abk(new SFPoint(this.atmu.ovt() + this.atmu.ovn() + 5, 47));
        this.atmv.aak(new SFSize(sFSize.W - this.atmu.ovt() - 35, 705));
        this.atmx.aak(new SFSize(sFSize.W - 35, sFSize.H - 40));
        this.atmy.aak(new SFSize(sFSize.W, sFSize.H - 40));
        this.atmw.aak(new SFSize(sFSize.W, 40));
        this.atms.abk(new SFPoint(this.atmv.ovn(), sFSize.H - 40));
        this.atms.aak(new SFSize(this.atmv.ovt(), 38));
    }

    private void nua() {
        jgm jgm2 = this.atmw.bbr(nfb.brnp.fjh());
        jgm2.aaa(this.atmu);
        jgm2.aaa(this.atmv);
        jgm2 = this.atmw.bbr(nfb.brns.fjh());
        jgm2.aaa(this.atmz);
        jgm2 = this.atmw.bbr(nfb.brnq.fjh());
        jgm2.aaa(this.atmx);
        jgm2 = this.atmw.bbr(nfb.brnr.fjh());
        jgm2.aaa(this.atmy);
        this.bal(true);
    }

    void nub() {
    }

    void nuc() {
        int n = this.atmp.omh().size();
        if (n > 0) {
            this.atmw.aaa(this.atmy, " (" + n + ")");
        } else {
            this.atmw.aaa(this.atmy, "");
        }
    }

    private void bal(boolean bl) {
        this.atmw.nvn().aaa(bl, this.atnb);
        this.atmp.olt().aaa(bl, this.atmo);
    }

    private SFGuiManagerDarkfall nud() {
        return this.nvk().mfz();
    }
}

