// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class eyj
extends gh {
    private final kik fIp;
    private final att hM;
    private boolean Initialized;

    public eyj(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, kik kik2) {
        super(hnf2, string, sFPoint, sFSize != null ? sFSize : kik2.ksb.qw((int)0).ang, SFControlButton$Mode.Toggle, kik2.Tm);
        this.fIp = kik2;
        this.hM = new att(hnf2, (String)null, new SFPoint(0, 0), sFSize, kik2.ksb.qw(0));
        this.c(this.hM);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
        this.aKK();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void aKK() {
        super.aKK();
        eig eig2 = this.eD() ? this.fIp.ksc : this.fIp.ksb;
        int n2 = this.eL() ? 1 : 0;
        lzk lzk2 = eig2.qw(n2);
        this.hM.b(lzk2);
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

