// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentViewslit;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kwh
extends kub {
    private final kwl bano;
    private final SFComponentViewslit banp;
    protected final kwm banq;
    private final ndk banr = new kwi(this);
    private final ndn bans = new kwj(this);
    private final ndn bant = new kwk(this);
    boolean Initialized;
    private boolean cxbh = true;
    private int cxbi = 0;
    private kvo cxbj;

    public final int yqm() {
        return this.banq.ovt();
    }

    public final ndi yqn() {
        return this.banq.ouz();
    }

    public final List yqo() {
        ArrayList<kvo> arrayList = new ArrayList<kvo>();
        if (this.banq.psi() != null) {
            arrayList.add(this.banq.psi());
        }
        if (this.banp.ouf() instanceof kkk) {
            for (kvo kvo2 : ((kkk)this.banp.ouf()).yqb()) {
                arrayList.add(kvo2);
            }
        }
        return arrayList;
    }

    public final void cas(boolean bl) {
        this.aac(SFDimension.HORIZONTAL, 0, bl ? this.bano.baoc.W : 0);
        this.aac(SFDimension.HORIZONTAL, 2, bl ? this.bano.baoc.W : 0);
        this.aac(SFDimension.VERTICAL, 2, bl ? this.bano.baoc.H : 0);
        this.cxbh = bl;
        if (this.cxbj != null) {
            this.cxbj.bew(!bl);
        }
    }

    public kwh(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kwl kwl2, kwm kwm2) {
        super(kbr2, string, sFPoint, sFSize, new SFSize(3, 3), new SFPoint(1, 1));
        assert (kwl2 != null);
        assert (!kwm2.ouu());
        this.bano = kwl2;
        this.banq = kwm2;
        this.aac(SFDimension.HORIZONTAL, 0, this.bano.baoc.W);
        this.aac(SFDimension.HORIZONTAL, 2, this.bano.baoc.W);
        this.aac(SFDimension.VERTICAL, 0, this.banq.ovu());
        this.aac(SFDimension.VERTICAL, 2, this.bano.baoc.H);
        kvo kvo2 = new kvo(kbr2, null, SFPoint.ZERO, SFSize.btwg, this.bano.baod);
        this.aac(0, 0, kvo2);
        this.banp = new SFComponentViewslit(kbr2, null, SFPoint.ZERO, SFSize.btwg, this.bano.baob);
        this.aac(0, 1, this.banp);
        this.banq.abk(SFPoint.ZERO);
        this.banp.ouf().aaa(this.banq);
        kvo kvo3 = new kvo(kbr2, null, SFPoint.ZERO, SFSize.btwg, this.bano.baof);
        this.aac(0, 2, kvo3);
        kvo kvo4 = new kvo(kbr2, null, SFPoint.ZERO, SFSize.btwg, this.bano.baog);
        this.aac(1, 0, kvo4);
        this.aac(1, 1, this.pqd());
        kvo kvo5 = new kvo(kbr2, null, SFPoint.ZERO, SFSize.btwg, this.bano.baoh);
        this.aac(1, 2, kvo5);
        kvo kvo6 = new kvo(kbr2, null, SFPoint.ZERO, SFSize.btwg, this.bano.baoi);
        this.aac(2, 0, kvo6);
        kvo kvo7 = new kvo(kbr2, null, SFPoint.ZERO, SFSize.btwg, this.bano.baoj);
        this.aac(2, 1, kvo7);
        kvo kvo8 = new kvo(kbr2, null, SFPoint.ZERO, SFSize.btwg, this.bano.baok);
        this.aac(2, 2, kvo8);
    }

    public void aaa(kag kag2) {
        assert (kag2 != null);
        this.banq.aad(kag2);
        this.yqp();
    }

    private void yqp() {
        if (this.banp != null && this.banp.ouu()) {
            this.banp.yqt();
        }
    }

    public kag ppz() {
        return this.banq.pqg();
    }

    public void aaa(kag kag2, int n) {
        this.banq.aaa(kag2, n);
        this.yqp();
    }

    public void aab(kag kag2) {
        assert (kag2 != null);
        this.banq.aae(kag2);
        this.yqp();
    }

    public void frq(int n) {
        this.cxbi = n;
        this.yqq();
    }

    @Override
    public void lzw() {
        super.lzw();
        if (this.ouu()) {
            this.yqq();
        }
    }

    private void yqq() {
        int n = this.cxbi;
        if (this.banp != null) {
            this.banp.fru(n);
        }
        if (this.cxbj != null) {
            this.cxbj.ous();
        }
        this.cxbj = null;
        if (this.bano.baoe != null && this.banq != null && this.ovt() > 0) {
            int n2 = this.banq.ovu();
            int n3 = this.ovt();
            this.cxbj = new kvo(this.axfv, null, SFPoint.ZERO, new SFSize(n3, n2), this.bano.baoe);
            if (this.bano.baoe.btxx.W > 0 && this.bano.baoe.btxx.H > 0) {
                this.cxbj.abi((float)n3 / (float)this.bano.baoe.btxx.W, (float)n2 / (float)this.bano.baoe.btxx.H);
            }
            this.aal(this.cxbj);
            this.cxbj.ovy();
            this.cxbj.bew(!this.cxbh);
        }
    }

    public int yqr() {
        return this.banq == null ? 0 : this.banq.ovu();
    }

    public int yqs() {
        return this.banq == null ? 0 : this.banq.pqi();
    }

    public lfl frr(int n) {
        return this.banq == null ? null : this.banq.frt(n);
    }

    public SFComponent pqa() {
        assert (this.Initialized);
        return this.aij(1, 1);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.yqq();
        this.bal(true);
        this.pqc();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    protected void pqb() {
        this.pqc();
    }

    protected final void frs(int n) {
        lfl lfl2 = this.banq.frt(n);
        if (lfl2 == null || !this.Initialized || !this.banp.ouu()) {
            return;
        }
        jzs jzs2 = this.banp.ouf();
        if (jzs2 instanceof kkd) {
            ((kkd)jzs2).aaj(lfl2.ovv());
        }
    }

    private void pqc() {
        kag kag2 = this.banq.pqg();
        SFPoint sFPoint = this.ail(1, 1);
        SFSize sFSize = this.aik(1, 1);
        SFComponent sFComponent = kag2 == null ? this.pqd() : kag2.aaa(sFPoint, sFSize);
        this.aad(1, 1, sFComponent);
        this.aar(sFComponent);
        if (this.banq.pqh()) {
            sFComponent.owt();
        }
    }

    private SFComponent pqd() {
        kvo kvo2 = new kvo(this.axfv, null, SFPoint.ZERO, SFSize.btwg, this.bano.baol);
        return kvo2;
    }

    private void bal(boolean bl) {
        this.banq.pqe().aaa(bl, this.banr);
        this.aaa(bl, this.bans, 9, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, this.bant, 9, SFKeyModifier.SetOfShiftCtrl);
    }
}

