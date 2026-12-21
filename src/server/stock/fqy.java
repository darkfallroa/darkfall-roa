// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class fqy
extends age {
    public static final int ddR = 1;
    public static final int ddU = 2;
    public static final int cpc = 4;
    public static final int dII = 8;
    public static final int dIJ = 16;
    public static final int dIK = 32;
    public static final int dIL = 64;
    public static final int dIM = 128;
    public static final int ddZ = 256;
    public static final int dea = 512;
    private int gPA = 0;
    private SFVector3 DeltaPos = null;
    private jei DeltaRot = null;

    fqy() {
        this.cd(777);
    }

    public int aTc() {
        return this.gPA;
    }

    public void uh(int n2) {
        this.gPA = n2;
    }

    public SFVector3 getDeltaPos() {
        return this.DeltaPos;
    }

    public void setDeltaPos(SFVector3 sFVector3) {
        this.DeltaPos = sFVector3;
    }

    public jei getDeltaRot() {
        return this.DeltaRot;
    }

    public void setDeltaRot(jei jei2) {
        this.DeltaRot = jei2;
    }
}

