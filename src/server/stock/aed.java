// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class aed
extends py {
    public final bk amN;
    private final hcz amO = new hhd(this);

    public aed(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, iio iio2, bk bk2) {
        super(hnf2, string, sFPoint, sFSize, iio2, bk2.as().cCC, bk2.as().cCD, bk2.getValue(), 0, bk2.as().cCE);
        this.amN = bk2;
    }

    @Override
    protected void A() {
        super.A();
        this.amN.gO().a(true, this.amO);
        this.refresh();
    }

    @Override
    protected void B() {
        this.amN.gO().a(false, this.amO);
        super.B();
    }

    @Override
    protected void lW() {
        super.lW();
        this.amN.l((int)this.lT().bpd());
    }

    protected void refresh() {
        this.lT().aO(this.amN.getValue());
    }
}

