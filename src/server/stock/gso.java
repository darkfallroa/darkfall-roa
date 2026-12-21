// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

final class gso
implements edp {
    public final bcs Ud;
    public final gb hCJ;
    static final /* synthetic */ boolean s;

    public gso(bcs bcs2, gb gb2) {
        this.Ud = bcs2;
        this.hCJ = gb2;
    }

    @Override
    public String getName() {
        int n2 = (int)this.hCJ.fqV.EX();
        hbe hbe2 = eab.eXX.a(this.hCJ.fqV.aDl(), new gbt(n2));
        return hbe2.h();
    }

    @Override
    public lzk kS() {
        return this.hCJ.fqV.kS();
    }

    @Override
    public void D(List list) {
        this.Ud.a(null, this.hCJ.fqV, list);
    }

    public boolean a(gso gso2) {
        return this.hCJ.a(gso2.hCJ);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof gso) {
            return this.a((gso)object);
        }
        if (!s) {
            throw new AssertionError();
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.hCJ.hashCode();
    }

    static {
        s = !hyx.class.desiredAssertionStatus();
    }
}

