// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class hve
extends cxd {
    public static final int dsa = 1;
    public static final int dsb = 2;
    public static final int dsc = 4;
    public static final int dsd = 8;
    public static final int dse = 16;
    public static final int dsf = 32;
    public static final int dsg = 64;
    public static final int dsh = 128;
    private int iBz = 0;
    private SFVector3 dsj = new SFVector3();
    private SFVector3 Rotation = new SFVector3();
    private jei dsk = new jei();
    private float dsl = 0.0f;

    hve() {
        this.cd(1032);
    }

    public int byb() {
        return this.iBz;
    }

    public void AY(int n2) {
        this.iBz = n2;
    }

    public SFVector3 aaq() {
        return this.dsj;
    }

    public void ad(SFVector3 sFVector3) {
        this.dsj = sFVector3;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
    }

    public jei aar() {
        return this.dsk;
    }

    public void r(jei jei2) {
        this.dsk = jei2;
    }

    public float aas() {
        return this.dsl;
    }

    public void dq(float f2) {
        this.dsl = f2;
    }
}

