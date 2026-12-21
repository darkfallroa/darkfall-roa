// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class amp
extends bwb {
    public final jt aJa;
    private final hcz amO = new faa(this);
    private boolean Initialized;

    public amp(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, uz uz2, dfv dfv2, int n2, jt jt2) {
        this(hnf2, string, sFPoint, sFSize, uz2, dfv2, n2, jt2, new jkk(jt2.gM().hNl));
    }

    private amp(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, uz uz2, dfv dfv2, int n2, jt jt2, jkk jkk2) {
        super(hnf2, string, sFPoint, sFSize, uz2, dfv2, n2, (gyr)jkk2, null);
        this.aJa = jt2;
        this.aJK.qR(jt2.gL().ordinal());
        this.oY();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void zO() {
        super.zO();
        int n2 = this.aJK.aEY();
        Enum enum_ = ((Enum[])this.aJa.gM().hNl.getEnumConstants())[n2];
        this.aJa.a(enum_);
    }

    private final void oY() {
        int n2 = this.aJa.gL().ordinal();
        this.aJK.qR(n2);
    }

    private void d(boolean bl2) {
        this.aJa.gO().a(bl2, this.amO);
    }

    static /* synthetic */ void a(amp amp2) {
        amp2.oY();
    }
}

