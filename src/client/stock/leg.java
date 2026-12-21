// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class leg
extends koc {
    private final SFComponentBorder bbpu;
    private final kxb bbpv;
    private final kam bbpw;
    private final SFControlButton bbpx;
    private final SFControlButton bbpy;
    private final lem bbpz;
    final double bbqa;
    public final ndk bbqb = new leh(this);
    public final ndk bbqc = new lei(this);
    public final ndk bbqd = new lej(this);
    private final ndn bbqe = new lek(this);
    private final ndn bbqf = new lel(this);
    boolean Initialized;

    public leg(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lem lem2, double d, double d2, double d3, int n, double d4) {
        super(kbr2, string, sFPoint, sFSize, lem2.bbqo);
        assert (d <= d3);
        assert (d3 <= d2);
        assert (d4 > 0.0);
        this.bbpz = lem2;
        this.bbqa = d4;
        int n2 = this.bbpz.bbqs.btyc.W;
        this.bbpu = new SFComponentBorder(kbr2, null, SFPoint.ZERO, new SFSize(sFSize.W - n2, sFSize.H - 4), this.bbpz.bbqp);
        this.aal(this.bbpu);
        double d5 = Math.max(Math.abs(d2), Math.abs(d));
        int n3 = (int)Math.log10(d5) + 1;
        if (d < 0.0) {
            ++n3;
        }
        if (n > 0) {
            n3 += 1 + n;
        }
        this.bbpv = new kxb(kbr2, null, this.aaa((SFComponent)this.bbpu, this.bbpu.getClientRect().getLocation()), new SFSize(sFSize.W, this.bbpu.getClientRect().getSize().H - 20), this.bbpz.bbqq, ++n3, 100);
        this.aal(this.bbpv);
        this.aar(this.bbpv);
        this.bbpw = new kam(this.bbpv, d, d2, d3, n);
        this.bbpv.aaa(this.bbpw.oui());
        this.bbpx = new lft(kbr2, null, new SFPoint(sFSize.W - n2, 0), new SFSize(n2, sFSize.H / 2), SFControlButton$Mode.Keyboard, this.bbpz.bbqr, this.bbpz.bbqs);
        this.aal(this.bbpx);
        this.bbpy = new lft(kbr2, null, new SFPoint(sFSize.W - n2, sFSize.H / 2), new SFSize(n2, sFSize.H / 2 + 12), SFControlButton$Mode.Keyboard, this.bbpz.bbqr, this.bbpz.bbqt);
        this.aal(this.bbpy);
    }

    public final kac pvh() {
        return this.bbpw.ouj();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
        this.imx();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void pju() {
        this.imx();
        super.pju();
    }

    @Override
    public void lzy() {
        assert (this.Initialized);
        super.lzy();
        if (this.bbpv.ouu()) {
            this.bbpv.bgj(this.owp());
        }
        if (!this.owp() && this.bbpv.barz.mvr()) {
            this.bbpw.ouk();
        }
    }

    @Override
    public boolean cww(int n) {
        assert (this.Initialized);
        if (super.cww(n)) {
            return true;
        }
        if (!this.owp()) {
            return false;
        }
        this.ahw((double)n * this.bbqa);
        return true;
    }

    @Override
    public boolean aaa(int n, boolean bl, Set set2) {
        assert (this.Initialized);
        if (super.aaa(n, bl, set2)) {
            return true;
        }
        return this.bbpv.aab(n, bl, set2);
    }

    @Override
    public boolean cwx(int n) {
        assert (this.Initialized);
        if (super.cwx(n)) {
            return true;
        }
        return this.bbpv.ddy(n);
    }

    protected void pvi() {
        this.mtz();
    }

    protected void mtz() {
        this.imx();
    }

    private void imx() {
        double d = this.bbpw.ouj().oub();
        double d2 = this.bbpw.ouj().ouc();
        double d3 = this.bbpw.ouj().oud();
        boolean bl = this.bbpv.barz.mvr() || this.pjr();
        this.bbpx.bga(bl || d >= d3);
        this.bbpy.bga(bl || d <= d2);
    }

    void ahw(double d) {
        double d2;
        double d3;
        double d4 = this.bbpw.ouj().oub();
        double d5 = d4 + d;
        if (d5 < (d3 = this.bbpw.ouj().ouc())) {
            d5 = d3;
        }
        if (d5 > (d2 = this.bbpw.ouj().oud())) {
            d5 = d2;
        }
        if (!this.bbpw.ouj().ahg(d5)) {
            return;
        }
        this.bbpv.barz.mvn();
    }

    private void bal(boolean bl) {
        this.bbpw.ouj().oua().aaa(bl, this.bbqb);
        this.aaa(bl, this.bbqe, 38, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.bbqf, 40, SFKeyModifier.SetOfNone);
        this.bbpx.pti().aaa(bl, this.bbqc);
        this.bbpy.pti().aaa(bl, this.bbqd);
    }
}

