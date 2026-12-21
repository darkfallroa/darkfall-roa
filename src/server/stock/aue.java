// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public abstract class aue
extends bnr {
    private final cey bhO;
    private final gyr px;
    private final ArrayList bhP = new ArrayList();
    public final List bhQ = Collections.unmodifiableList(this.bhP);
    private boolean Initialized;

    public aue(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, cey cey2, gyr gyr2, kdi[] kdiArray) {
        this(hnf2, string, sFPoint, sFSize, cey2, gyr2, new jv(gyr2), kdiArray);
    }

    private aue(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, cey cey2, gyr gyr2, jv jv2, kdi[] kdiArray) {
        super(hnf2, string, sFPoint, sFSize, cey2.dBU, jv2, kdiArray);
        this.bhO = cey2;
        assert (kax.bz(this.bhO));
        this.px = gyr2;
    }

    public final gve Er() {
        return super.aqV();
    }

    public final int fW(int n2) {
        return this.Eu().yw(n2);
    }

    public final void C(int n2, int n3) {
        this.Eu().bt(n2, n3);
    }

    public final int Es() {
        return super.f(SFDimension.VERTICAL);
    }

    public final int Et() {
        return super.f(SFDimension.HORIZONTAL);
    }

    public final boolean fX(int n2) {
        return n2 == this.Es();
    }

    public final boolean e(int n2, Object object) {
        return this.px.c(n2, object);
    }

    public final void fY(int n2) {
        int n3 = this.bdJ().X;
        SFRectangle sFRectangle = new SFRectangle(n3, this.d(SFDimension.VERTICAL, n2), this.getWidth() - n3, this.a(SFDimension.VERTICAL, n2));
        this.l(sFRectangle);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.bE(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.bE(false);
        this.Initialized = false;
        super.B();
    }

    @Override
    protected void a(int n2, int n3, int n4, int n5) {
        eqi eqi2;
        int n6;
        int n7;
        assert (this.Initialized);
        assert (n3 >= 0 && n3 <= n5);
        assert (n2 >= 0 && n2 <= n4);
        int n8 = this.bhP.size();
        for (n7 = n6 = n4 - n2 + 1; n7 < n8; ++n7) {
            eqi2 = (eqi)this.bhP.get(n7);
            if (eqi2 == null) continue;
            eqi2.remove();
        }
        aue.a(this.bhP, n6);
        for (n7 = n8; n7 < n6; ++n7) {
            eqi2 = this.i(n7);
            this.bhP.set(n7, eqi2);
            if (eqi2 == null) continue;
            this.c(eqi2);
        }
        super.a(n2, n3, n4, n5);
    }

    protected abstract eqi i(int var1);

    private static void a(ArrayList arrayList, int n2) {
        while (arrayList.size() > n2) {
            arrayList.remove(arrayList.size() - 1);
        }
        while (arrayList.size() < n2) {
            arrayList.add(null);
        }
    }

    private hah Eu() {
        return (hah)this.e(SFDimension.HORIZONTAL);
    }

    private void bE(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

