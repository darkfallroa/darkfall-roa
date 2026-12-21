// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kzb
extends ixg {
    private boolean kQx = false;
    public static final boolean kQy = false;
    public static final float kQz = 10.0f;
    public static final float kQA = 0.0f;
    public static final float kQB = 10.0f;
    private float kQC = 10.0f;
    public static final float kQD = 0.1f;
    public static final float kQE = 0.0f;
    public static final float kQF = 1.0f;
    private float kQG = 0.1f;

    @Override
    public void a(itp itp2) {
        if (itp2.bJh().getValue() != this.ciN()) {
            this.oq(itp2.bJh().getValue());
        }
        if (itp2.bJi().getValue() != this.ciL()) {
            this.jL(itp2.bJi().getValue());
        }
        if (itp2.bJj().getValue() != this.ciM()) {
            this.jM(itp2.bJj().getValue());
        }
    }

    @Override
    public void b(itp itp2) {
        itp2.bJh().pi(this.ciN());
        itp2.bJi().ih(this.ciL());
        itp2.bJj().ih(this.ciM());
    }

    public float ciL() {
        return this.kQC;
    }

    public float jL(float f2) {
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > 10.0f) {
            f2 = 10.0f;
        }
        this.kQC = f2;
        return this.kQC;
    }

    public float ciM() {
        return this.kQG;
    }

    public float jM(float f2) {
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        this.kQG = f2;
        return this.kQG;
    }

    public boolean ciN() {
        return this.kQx;
    }

    public void oq(boolean bl2) {
        this.kQx = bl2;
    }
}

