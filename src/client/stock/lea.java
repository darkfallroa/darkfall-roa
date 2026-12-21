// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lea
extends ldp {
    public final nqc bbpj;
    private final ndk bbpk = new leb(this);
    private boolean Initialized;

    public lea(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, ldx ldx2, nqc nqc2, boolean bl, int n, double d) {
        super(kbr2, string, sFPoint, sFSize, ldx2, nqc2.ssm().bvgt, nqc2.ssm().bvgu, bl, nqc2.ssl(), d, null);
        assert (nfe.dwt(n));
        this.bbpj = nqc2;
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
        this.bbpj.ajk(this.puv());
    }

    protected void imx() {
        this.aht(this.bbpj.ssl());
    }

    private void bal(boolean bl) {
        this.bbpj.sqw().aaa(bl, this.bbpk);
    }
}

