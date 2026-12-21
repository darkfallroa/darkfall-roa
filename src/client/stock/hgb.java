// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hgb
extends hge {
    public static final int aknl = 1;
    public static final int aknm = 2;
    public static final int aknn = 3;
    private int akno = 0;
    private boolean mcy = true;
    private ngl mdj = null;
    private float mdk = 1.0f;

    hgb() {
        super(4099);
    }

    public int lrs() {
        return this.akno;
    }

    public void cvi(int n) {
        this.akno = n;
    }

    public boolean esi() {
        return this.mcy;
    }

    public void aiz(boolean bl) {
        this.mcy = bl;
    }

    public ngl esx() {
        return this.mdj;
    }

    public void aac(ngl ngl2) {
        this.mdj = ngl2;
    }

    public float esz() {
        return this.mdk;
    }

    public void aga(float f) {
        this.mdk = f;
    }
}

