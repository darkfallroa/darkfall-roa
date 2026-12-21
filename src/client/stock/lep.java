// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lep
extends leg {
    public final nqs bbqz;
    private final ndk bbra = new leq(this);
    private boolean Initialized;

    public lep(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lem lem2, nqs nqs2, int n, float f) {
        super(kbr2, string, sFPoint, sFSize, lem2, nqs2.stb().bvhy, nqs2.stb().bvhz, nqs2.sta(), n, f);
        this.bbqz = nqs2;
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
        this.bbqz.ayr((float)this.pvh().oub());
    }

    protected void imx() {
        this.pvh().ahg(this.bbqz.sta());
    }

    private void bal(boolean bl) {
        this.bbqz.sqw().aaa(bl, this.bbra);
    }
}

