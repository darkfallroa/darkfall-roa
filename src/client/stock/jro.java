// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jro
extends kub {
    private final ndk avsd = new jrp(this);
    private final ndk avse = new jrq(this);
    private final ndk cvxi = new sig(this);
    private final lev avsf;
    private final SFGuiDarkfall avsg;
    private final laz avsh;
    private boolean Initialized;
    private kdw apbi;
    private List avsi = ner.rzj();
    private List apbk = ner.rzj();
    private SFComponentText cvxj;

    jro(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, new SFSize(1, 2), SFPoint.ZERO);
        this.avsg = sFGuiDarkfall;
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFSize, sFGuiDarkfall.awtk.awmg);
        this.aal(kvo2);
        this.avsf = new lev((kbr)sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.axaf);
        this.aal(this.avsf);
        lbb lbb2 = new lbb(sFGuiDarkfall.annr.amod, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.avsh = new laz(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(sFSize.W - 45, sFSize.H), lbb2);
        this.avsf.pvk().ouf().aaa(this.avsh);
        this.oqz();
    }

    @Override
    public void cnd() {
        super.cnd();
        this.Initialized = true;
        this.bal(true);
        this.mrg();
    }

    @Override
    public void cne() {
        this.bal(false);
        this.Initialized = false;
        super.cne();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.mrg();
    }

    @Override
    public boolean cww(int n) {
        return this.avsf.ddz(n);
    }

    void oqz() {
        this.avsi = this.avsg.mfz().aogp.onh();
        if (!this.apbk.isEmpty()) {
            for (Object object : this.apbk) {
                ((SFComponent)object).ous();
            }
        }
        this.apbk.clear();
        int n = this.ynq();
        for (eag eag2 : this.avsi) {
            jrm jrm2 = new jrm(this.avsg, null, new SFPoint(0, n), new SFSize(355, 64), eag2, this.avse);
            this.avsh.aal(jrm2);
            this.apbk.add(jrm2);
            n += 66;
        }
        this.avsh.ahm(this.avsh.ovt(), Math.max(n, this.ovu()));
    }

    private int ynq() {
        boolean bl = rep.wmp();
        if (bl && this.cvxj == null) {
            int n = this.avsh.ovt() - 16;
            kwz kwz2 = new kwz(this.avsg.awtk.awin, jze.awlx, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true);
            this.cvxj = new SFComponentText(this.avsg, null, new SFPoint(8, 8), new SFSize(n, 24), kwz2, nfb.cxpu.fjh());
            this.cvxj.ddx(this.cvxj.pqn() * this.cvxj.pqq());
            this.avsh.aal(this.cvxj);
        } else if (!bl && this.cvxj != null) {
            this.cvxj.ous();
            this.cvxj = null;
        }
        return this.cvxj == null ? 0 : this.cvxj.ovo() + this.cvxj.ovu() + 8;
    }

    void mrg() {
        int n = this.ovu();
        this.avsf.ahm(this.ovt(), n);
    }

    private void bal(boolean bl) {
        this.avsf.pvk().ouf().otk().aaa(bl, this.avsd);
        this.avsg.mfz().aogp.ong().aaa(bl, this.avse);
        rcq.cljf.aaa(bl, this.cvxi);
    }
}

