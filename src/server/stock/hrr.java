// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hrr
extends hka {
    private final kxs ivC;
    private boolean Initialized;

    public hrr(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, kxs kxs2, SFColorRGBA sFColorRGBA, hcz hcz2) {
        super(hnf2, string, sFPoint, sFSize, kxs2.baf, 0.0, kxs2.kPm.size() - 1, false, hrr.a(kxs2.kPm, sFColorRGBA), 0.01f, hcz2);
        this.ivC = kxs2;
    }

    public final SFColorRGBA bul() {
        return this.aY(this.aci());
    }

    public final void R(SFColorRGBA sFColorRGBA) {
        this.aP(hrr.a(this.ivC.kPm, sFColorRGBA));
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    private SFColorRGBA aY(double d2) {
        int n2 = (int)d2;
        return (SFColorRGBA)this.ivC.kPm.get(n2);
    }

    private static float a(List list, SFColorRGBA sFColorRGBA) {
        int n2 = -1;
        float f2 = Float.MAX_VALUE;
        for (int i2 = 0; i2 < list.size(); ++i2) {
            float f3 = ((SFColorRGBA)list.get(i2)).distance(sFColorRGBA);
            if (!(f3 < f2)) continue;
            f2 = f3;
            n2 = i2;
        }
        return n2;
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

