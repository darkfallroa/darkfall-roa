// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFSize;

public class duq {
    public final koc eGj;
    public final evp eqb;
    public final int eGk;
    public final int eGl;
    public final int eGm;
    public final int eGn;
    public final SFSize eGo;
    static final /* synthetic */ boolean s;

    public duq(koc koc2, evp evp2, int n2, int n3, int n4, int n5, SFSize sFSize) {
        if (!s && koc2 == null) {
            throw new AssertionError();
        }
        if (!s && evp2 == null) {
            throw new AssertionError();
        }
        if (!s && sFSize == null) {
            throw new AssertionError();
        }
        this.eGj = koc2;
        this.eqb = evp2;
        this.eGk = n2;
        this.eGl = n3;
        this.eGm = n4;
        this.eGn = n5;
        this.eGo = sFSize;
    }

    public SFSize avP() {
        return this.eGj.avP();
    }

    public SFSize d(SFSize sFSize) {
        return new SFSize(this.eGk + sFSize.W + this.eGm, this.eGl + sFSize.H + this.eGn);
    }

    static {
        s = !bua.class.desiredAssertionStatus();
    }
}

