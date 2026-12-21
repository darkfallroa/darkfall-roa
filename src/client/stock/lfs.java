// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFSize;

public class lfs {
    public final lfg bbus;
    public final kwy bbut;
    public final int bbuu;
    public final int bbuv;
    public final int bbuw;
    public final int bbux;
    public final SFSize bbuy;
    static final /* synthetic */ boolean bbuz;

    public lfs(lfg lfg2, kwy kwy2, int n, int n2, int n3, int n4, SFSize sFSize) {
        if (!bbuz && lfg2 == null) {
            throw new AssertionError();
        }
        if (!bbuz && kwy2 == null) {
            throw new AssertionError();
        }
        if (!bbuz && sFSize == null) {
            throw new AssertionError();
        }
        this.bbus = lfg2;
        this.bbut = kwy2;
        this.bbuu = n;
        this.bbuv = n2;
        this.bbuw = n3;
        this.bbux = n4;
        this.bbuy = sFSize;
    }

    public SFSize pvo() {
        return this.bbus.pvo();
    }

    public SFSize aaq(SFSize sFSize) {
        return new SFSize(this.bbuu + sFSize.W + this.bbuw, this.bbuv + sFSize.H + this.bbux);
    }

    static {
        bbuz = !lfr.class.desiredAssertionStatus();
    }
}

