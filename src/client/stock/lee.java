// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lee
extends ldp {
    public final nra bbpr;
    private final ndk bbps = new lef(this);

    public lee(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, ldx ldx2, nra nra2, boolean bl) {
        super(kbr2, string, sFPoint, sFSize, ldx2, nra2.stj().bvio, nra2.stj().bvip, bl, nra2.sti(), nra2.stj().bviq, null);
        this.bbpr = nra2;
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
        this.imx();
    }

    @Override
    public void cne() {
        this.bal(false);
        super.cne();
    }

    @Override
    protected void mtz() {
        super.mtz();
        this.bbpr.eag((int)this.puv());
    }

    protected void imx() {
        this.aht(this.bbpr.sti());
    }

    private void bal(boolean bl) {
        this.bbpr.sqw().aaa(bl, this.bbps);
    }
}

