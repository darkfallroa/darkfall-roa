// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;

public class ldw
extends lft {
    private final ldp bbos;
    private int bbot = -1;
    static final /* synthetic */ boolean bbou;

    public ldw(kbr kbr2, String string, SFPoint sFPoint, lcp lcp2, nki nki2, ldp ldp2) {
        super(kbr2, string, sFPoint, null, SFControlButton$Mode.Click, lcp2, nki2);
        this.bbos = ldp2;
    }

    @Override
    public void lyq() {
        super.lyq();
        this.pvf();
    }

    @Override
    public void lxz() {
        super.lxz();
        this.bbot = -1;
        if (this.oxe()) {
            this.oxd();
        }
    }

    @Override
    public void lxy() {
        super.lxy();
        if (this.bbot != -1 && this.axfv.pad()) {
            this.oyl();
        }
    }

    @Override
    public void mpr() {
        super.mpr();
        if (this.bbot != -1 && this.axfv.pad() && this.ovz()) {
            this.oyl();
        }
    }

    private void oyl() {
        int n = this.pve() ? this.bbot : this.bbos.pvd();
        this.bbos.dil(n);
    }

    private final boolean pve() {
        int n = this.ovk().distanceLengthSquared(this.ovw().getCenterPoint());
        return n > this.bbos.bbnx.bbpc.sju();
    }

    public void pvf() {
        if (!bbou && this.bbot != -1) {
            throw new AssertionError();
        }
        this.bbot = this.aae(this.bbos.bbnq);
        if (!bbou && this.bbot == -1) {
            throw new AssertionError();
        }
        this.oxc();
    }

    static {
        bbou = !ldp.class.desiredAssertionStatus();
    }
}

