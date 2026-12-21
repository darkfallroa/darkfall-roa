// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

final class axd
implements edp {
    public final bcs Ud;
    public final grk kr;
    static final /* synthetic */ boolean s;

    public axd(bcs bcs2, grk grk2) {
        this.Ud = bcs2;
        this.kr = grk2;
    }

    @Override
    public String getName() {
        return this.kr.fqV.bHg().h();
    }

    @Override
    public lzk kS() {
        return this.kr.fqV.kS();
    }

    @Override
    public void D(List list) {
    }

    public boolean a(axd axd2) {
        return this.kr.a(axd2.kr);
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof axd) {
            return this.a((axd)object);
        }
        if (!s) {
            throw new AssertionError();
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.kr.hashCode();
    }

    static {
        s = !xc.class.desiredAssertionStatus();
    }
}

