// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class len
extends leg {
    public final nqc bbqv;
    private final ndk bbqw = new leo(this);
    private boolean Initialized;

    public len(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lem lem2, nqc nqc2, int n, double d) {
        super(kbr2, string, sFPoint, sFSize, lem2, nqc2.ssm().bvgt, nqc2.ssm().bvgu, nqc2.ssl(), n, d);
        this.bbqv = nqc2;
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
        this.bbqv.ajk(this.pvh().oub());
    }

    protected void imx() {
        this.pvh().ahg(this.bbqv.ssl());
    }

    private void bal(boolean bl) {
        this.bbqv.sqw().aaa(bl, this.bbqw);
    }
}

