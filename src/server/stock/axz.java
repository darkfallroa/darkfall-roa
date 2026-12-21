// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class axz
implements Comparable {
    private static final int bos = 2;
    private static final int bot = 1;
    private static final int bou = 4;
    private float bov;
    private byte bow;
    private byte box;
    private byte boy;
    private byte boz;
    float boA;
    final /* synthetic */ rr boB;

    axz(rr rr2, float f2, boolean bl2, boolean bl3) {
        this.boB = rr2;
        this.boA = f2;
        this.bov = f2;
        if (bl2) {
            this.bow = (byte)(this.bow | 1);
        }
        if (bl3) {
            this.bow = (byte)(this.bow | 2);
        }
        this.bR(false);
        this.Gg();
    }

    public int a(axz axz2) {
        if (this.equals(axz2)) {
            return 0;
        }
        return (int)Math.signum(axz2.boA - this.boA);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        axz axz2 = (axz)object;
        return Float.floatToIntBits(this.boA) == Float.floatToIntBits(axz2.boA);
    }

    public int hashCode() {
        int n2 = 31;
        int n3 = 1;
        n3 = 31 * n3 + Float.floatToIntBits(this.boA);
        return n3;
    }

    void a(int n2, byte by2) {
        switch (n2) {
            case 0: {
                this.box = by2;
                break;
            }
            case 1: {
                this.boy = by2;
                break;
            }
            case 2: {
                this.boz = by2;
            }
        }
    }

    boolean bI(float f2) {
        if (this.Gl()) {
            return false;
        }
        if (f2 >= this.boA) {
            float f3 = f2 - this.boA;
            if (f3 > this.boB.MM) {
                return false;
            }
            this.boA = f2;
        } else if (f2 < this.bov) {
            float f4 = this.bov - f2;
            if (f4 > this.boB.MM) {
                return false;
            }
            this.bov = f2;
        }
        return true;
    }

    void Gg() {
        this.boz = (byte)-1;
        this.boy = (byte)-1;
        this.box = (byte)-1;
    }

    float Gh() {
        return this.bov;
    }

    byte gv(int n2) {
        switch (n2) {
            case 0: {
                return this.box;
            }
            case 1: {
                return this.boy;
            }
            case 2: {
                return this.boz;
            }
        }
        return -1;
    }

    float Gi() {
        return this.boA;
    }

    boolean Gj() {
        if (this.box < 0) {
            return false;
        }
        if (this.boy < 0) {
            return false;
        }
        return this.boz >= 0;
    }

    boolean Gk() {
        return (this.bow & 2) == 2;
    }

    boolean Gl() {
        return (this.bow & 1) == 1;
    }

    boolean Gm() {
        return (this.bow & 4) == 4;
    }

    void bJ(float f2) {
        this.bov = f2;
    }

    void bK(float f2) {
        this.boA = f2;
    }

    void bR(boolean bl2) {
        this.bow = (byte)(this.bow | 4);
        if (!bl2) {
            this.bow = (byte)(this.bow ^ 4);
        }
    }
}

