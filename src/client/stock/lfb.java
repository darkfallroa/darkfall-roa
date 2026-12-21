// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lfb
extends lez {
    public final npu bbsi;
    private final ndk bbsj = new lfc(this);
    private boolean Initialized;

    public lfb(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lfa lfa2, npu npu2, String string2) {
        this(kbr2, string, sFPoint, sFSize, lfa2, npu2, string2, null);
    }

    public lfb(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lfa lfa2, npu npu2, String string2, kdu kdu2) {
        super(kbr2, string, sFPoint, sFSize, lfa2, string2, kdu2);
        this.bbsi = npu2;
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
    public void lys() {
        boolean bl = this.ptk();
        bl = !bl;
        this.bbsi.bqe(bl);
    }

    protected void imx() {
        this.bgn(this.bbsi.sse());
    }

    private void bal(boolean bl) {
        this.bbsi.sqw().aaa(bl, this.bbsj);
    }
}

