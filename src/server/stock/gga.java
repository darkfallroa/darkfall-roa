// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gga
extends ebm {
    private int anl = 0;
    private int geo = 0;

    gga() {
        super(10247);
    }

    public int ux() {
        return this.anl;
    }

    public void dq(int n2) {
        this.anl = n2;
    }

    public int aPR() {
        return this.geo;
    }

    public void tq(int n2) {
        this.geo = n2;
    }
}

