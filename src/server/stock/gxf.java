// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class gxf
extends hka {
    public final bk amN;
    private final hcz amO = new kbm(this);

    public gxf(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, gyk gyk2, bk bk2, boolean bl2) {
        super(hnf2, string, sFPoint, sFSize, gyk2, bk2.as().cCC, bk2.as().cCD, bl2, bk2.getValue(), bk2.as().cCE, null);
        this.amN = bk2;
    }

    @Override
    protected void A() {
        super.A();
        this.d(true);
        this.refresh();
    }

    @Override
    protected void B() {
        this.d(false);
        super.B();
    }

    @Override
    protected void lW() {
        super.lW();
        this.amN.l((int)this.aci());
    }

    protected void refresh() {
        this.aP(this.amN.getValue());
    }

    private void d(boolean bl2) {
        this.amN.gO().a(bl2, this.amO);
    }
}

