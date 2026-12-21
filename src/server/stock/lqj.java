// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFGUID;

public abstract class lqj {
    protected static final xr bK = xr.Xf;
    protected final dow hLI;
    public final SFGUID abu;
    public final inm hWb;
    private final eys fnN = new eys();
    private final eys bki = new eys();
    private boolean bO;
    private fbg lrb;
    protected float oM;
    protected boolean lrc;
    public int lrd;

    public lqj(dow dow2, SFGUID sFGUID, inm inm2) {
        assert (inm2 != null);
        assert (sFGUID != null);
        this.hLI = dow2;
        this.abu = sFGUID;
        this.hWb = inm2;
        this.bO = true;
        this.k(true);
    }

    public final void dispose() {
        assert (this.bO);
        this.ah();
        assert (!this.bO);
    }

    public final boolean isConstructed() {
        return this.bO;
    }

    public final boolean c(fbg fbg2) {
        assert (this.bO);
        boolean bl2 = this.b(fbg2);
        if (bl2) {
            this.bLH();
        }
        return bl2;
    }

    protected final void bLH() {
        assert (this.bO);
        this.bki.aKM();
    }

    public final hbe aDl() {
        assert (this.bO);
        return this.kY();
    }

    public final glt aDk() {
        assert (this.bO);
        return this.Ir();
    }

    public final boolean isEnabled() {
        assert (this.bO);
        return this.lrc;
    }

    public final float mV() {
        assert (this.bO);
        return this.oM;
    }

    public final gtl[] cpj() {
        assert (this.bO);
        ArrayList arrayList = new ArrayList();
        this.G(arrayList);
        return arrayList.toArray(new gtl[arrayList.size()]);
    }

    public final fbg cpk() {
        assert (this.bO);
        return this.lrb;
    }

    public final gve aDt() {
        return this.fnN;
    }

    public final gve gO() {
        return this.bki;
    }

    public final boolean n(lqj lqj2) {
        if (!this.hWb.d(lqj2.hWb)) {
            return false;
        }
        return eoq.f(this.abu, lqj2.abu);
    }

    public abstract List getAttributes();

    public abstract hbe agg();

    public boolean equals(Object object) {
        if (object instanceof lqj) {
            return this.n((lqj)object);
        }
        assert (false);
        return false;
    }

    public int hashCode() {
        return this.abu.hashCode();
    }

    public String toString() {
        return null;
    }

    protected void ah() {
        assert (this.bO);
        this.fnN.aKM();
        this.k(false);
        this.bO = false;
    }

    protected abstract hbe kY();

    protected abstract glt Ir();

    protected boolean b(fbg fbg2) {
        float f2;
        boolean bl2;
        assert (fbg2.getGUID().equals(this.abu));
        assert (fbg2.aLV().getType() == this.hWb.Type);
        boolean bl3 = false;
        if (!eoq.f(fbg2, this.lrb)) {
            this.lrb = fbg2;
            bl3 = true;
        }
        if ((bl2 = fbg2.aLU()) != this.lrc) {
            this.lrc = bl2;
            bl3 = true;
        }
        if (!koz.E(this.oM, f2 = fbg2.mV())) {
            this.oM = f2;
            bl3 = true;
        }
        return bl3;
    }

    protected abstract void G(List var1);

    private void k(boolean bl2) {
        if (this.hLI != null) {
            this.hLI.a(bl2, this);
        }
    }
}

