// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class kun
extends age {
    public static final int ddR = 1;
    public static final int ddU = 2;
    public static final int ddZ = 4;
    public static final int dea = 8;
    private int kLc;
    private SFVector3 DeltaPos;
    private jei DeltaRot;

    kun() {
        this.cd(781);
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

    public int cgu() {
        return this.kLc;
    }

    public void Ij(int n2) {
        this.kLc = n2;
    }
}

