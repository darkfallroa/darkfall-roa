// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hkk
extends gh {
    private final hkf inI;
    private final att hM;
    private final dck cQT;
    private boolean Initialized;

    public static SFSize a(hnf hnf2, hkf hkf2, String string) {
        SFSize sFSize = hnf2.b(hkf2.eqb.axJ, string);
        int n2 = hkf2.ftk.ang.W + hkf2.inz + sFSize.W;
        int n3 = Math.max(hkf2.ftk.ang.H, sFSize.H);
        return new SFSize(n2, n3);
    }

    public hkk(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, hkf hkf2, String string2) {
        super(hnf2, string, sFPoint, sFSize, SFControlButton$Mode.Toggle, hkf2.Tm);
        assert (string2 != null);
        this.inI = hkf2;
        this.hM = new att(hnf2, (String)null, new SFPoint(0, (this.getHeight() - hkf2.ftk.ang.H) / 2), null, hkf2.ftk.qw(0));
        this.c(this.hM);
        int n2 = hkf2.ftk.ang.W + hkf2.inz;
        this.cQT = new dck(hnf2, null, new SFPoint(n2, 0), new SFSize(this.getWidth() - n2, this.getHeight()), hkf2.eqb, string2);
        this.c(this.cQT);
    }

    public void setText(String string) {
        assert (this.Initialized);
        this.cQT.D(string);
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
        int n2 = this.eL() ? 1 : 0;
        lzk lzk2 = this.inI.ftk.qw(n2);
        this.hM.b(lzk2);
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

