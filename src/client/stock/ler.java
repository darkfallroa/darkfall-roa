// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ler
extends leg {
    public final nra bbrd;
    private final ndk bbre = new les(this);

    public ler(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lem lem2, nra nra2) {
        super(kbr2, string, sFPoint, sFSize, lem2, nra2.stj().bvio, nra2.stj().bvip, nra2.sti(), 0, nra2.stj().bviq);
        this.bbrd = nra2;
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bbrd.sqw().aaa(true, this.bbre);
        this.imx();
    }

    @Override
    public void cne() {
        this.bbrd.sqw().aaa(false, this.bbre);
        super.cne();
    }

    @Override
    protected void mtz() {
        super.mtz();
        this.bbrd.eag((int)this.pvh().oub());
    }

    protected void imx() {
        this.pvh().ahg(this.bbrd.sti());
    }
}

