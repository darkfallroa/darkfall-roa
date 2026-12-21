// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fta {
    public static final aej aP = xr.Xf;
    private final kki fq;
    private final eys gRz = new eys();
    private final aps gRA = new dlc(this);
    private boolean gRB;
    private dsy[] gRC;
    private aur gRD;
    private float gRE;
    private boolean gRF;

    public fta(kki kki2) {
        this.fq = kki2;
        this.d(true);
    }

    public void dispose() {
        this.d(false);
        assert (this.gRz.isEmpty());
    }

    public final gve aWi() {
        return this.gRz;
    }

    public final dsy[] aWj() {
        return this.gRC;
    }

    public final aur aWk() {
        return this.gRD;
    }

    public final boolean aWl() {
        return this.gRF;
    }

    public final float aWm() {
        return this.gRE;
    }

    public final boolean aWn() {
        return this.gRB;
    }

    private void d(boolean bl2) {
        this.fq.dIH.a(bl2, jlb.class, this.gRA);
    }

    static /* synthetic */ boolean a(fta fta2) {
        return fta2.gRB;
    }

    static /* synthetic */ boolean a(fta fta2, boolean bl2) {
        fta2.gRB = bl2;
        return fta2.gRB;
    }

    static /* synthetic */ dsy[] b(fta fta2) {
        return fta2.gRC;
    }

    static /* synthetic */ dsy[] a(fta fta2, dsy[] dsyArray) {
        fta2.gRC = dsyArray;
        return dsyArray;
    }

    static /* synthetic */ aur c(fta fta2) {
        return fta2.gRD;
    }

    static /* synthetic */ aur a(fta fta2, aur aur2) {
        fta2.gRD = aur2;
        return fta2.gRD;
    }

    static /* synthetic */ float d(fta fta2) {
        return fta2.gRE;
    }

    static /* synthetic */ float a(fta fta2, float f2) {
        fta2.gRE = f2;
        return fta2.gRE;
    }

    static /* synthetic */ boolean e(fta fta2) {
        return fta2.gRF;
    }

    static /* synthetic */ boolean b(fta fta2, boolean bl2) {
        fta2.gRF = bl2;
        return fta2.gRF;
    }

    static /* synthetic */ eys f(fta fta2) {
        return fta2.gRz;
    }
}

