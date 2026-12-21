// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ifd
extends jqd {
    public float iNR;
    public float iNS;
    public boolean iNT;
    static final /* synthetic */ boolean s;
    final /* synthetic */ cat iNU;

    public ifd(cat cat2) {
        this.iNU = cat2;
        super(cat2);
        this.iNR = 0.0f;
        this.iNS = 0.0f;
        this.iNT = false;
    }

    public final boolean bCw() {
        if (!s && this.jNV == null) {
            throw new AssertionError();
        }
        if (!s && this.jNV.abk() == null) {
            throw new AssertionError();
        }
        return this.jNV.OX() == this.jNV.abo();
    }

    public final void hN(float f2) {
        this.iNR = -5.0f / (1.0f + 22.5f * f2 / 50.0f);
    }

    static {
        s = !cat.class.desiredAssertionStatus();
    }
}

