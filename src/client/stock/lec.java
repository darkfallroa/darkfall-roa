// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lec
extends ldp {
    public final nqs bbpn;
    private final ndk bbpo = new led(this);
    private boolean Initialized;

    public lec(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, ldx ldx2, nqs nqs2, boolean bl, int n, double d) {
        super(kbr2, string, sFPoint, sFSize, ldx2, nqs2.stb().bvhy, nqs2.stb().bvhz, bl, nqs2.sta(), d, null);
        assert (nfe.dwt(n));
        this.bbpn = nqs2;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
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
    protected void mtz() {
        super.mtz();
        this.bbpn.ayr((float)this.puv());
    }

    protected void imx() {
        this.aht(this.bbpn.sta());
    }

    private void bal(boolean bl) {
        this.bbpn.sqw().aaa(bl, this.bbpo);
    }
}

