// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFSize;

public class lfq {
    public final lfg bbuf;
    public final kwy bbug;
    public final int bbuh;
    public final int bbui;
    public final int bbuj;
    public final int bbuk;
    public final SFSize bbul;
    static final /* synthetic */ boolean bbum;

    public lfq(lfg lfg2, kwy kwy2, int n, int n2, int n3, int n4, SFSize sFSize) {
        if (!bbum && lfg2 == null) {
            throw new AssertionError();
        }
        if (!bbum && kwy2 == null) {
            throw new AssertionError();
        }
        if (!bbum && sFSize == null) {
            throw new AssertionError();
        }
        this.bbuf = lfg2;
        this.bbug = kwy2;
        this.bbuh = n;
        this.bbui = n2;
        this.bbuj = n3;
        this.bbuk = n4;
        this.bbul = sFSize;
    }

    public SFSize pvo() {
        return this.bbuf.pvo();
    }

    public SFSize aaq(SFSize sFSize) {
        return new SFSize(this.bbuh + sFSize.W + this.bbuj, this.bbui + sFSize.H + this.bbuk + 7);
    }

    static {
        bbum = !lfp.class.desiredAssertionStatus();
    }
}

