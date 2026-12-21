// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ibo {
    public static final aej aP = xr.Xf;
    private final kki fq;
    public final inx iII = new inx("Root", byl.dpp);
    public final kbv iIJ = this.iII.bHL();
    private final bpt iIK = null;
    private final aps iIL = new eik(this);
    private final aps iIM = new eim(this);

    public ibo(kki kki2) {
        this.fq = kki2;
        this.d(true);
    }

    public void dispose() {
        this.d(false);
    }

    private void d(boolean bl2) {
        this.fq.dIH.a(bl2, ava.class, this.iIM);
        this.fq.dIH.a(bl2, fyf.class, this.iIL);
    }

    static /* synthetic */ bpt a(ibo ibo2) {
        return ibo2.iIK;
    }
}

