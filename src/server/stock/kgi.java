// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class kgi
extends cjb {
    public static final int ddR = 1;
    public static final int cpc = 2;
    public static final int dII = 4;
    public static final int dIJ = 8;
    public static final int dIK = 16;
    public static final int dIL = 32;
    public static final int dIM = 64;
    public static final int ddZ = 128;
    public static final int dea = 256;
    public int fWo = 0;
    public int ekm = 0;
    public boolean fWp = false;
    public SFVector3 DeltaPos = null;
    public jei DeltaRot = null;

    kgi() {
        super(775);
    }

    public int cap() {
        return this.fWo;
    }

    public void sA(int n2) {
        this.fWo = n2;
    }

    public int caq() {
        return this.ekm;
    }

    public void sB(int n2) {
        this.ekm = n2;
    }

    public boolean isCollider() {
        return this.fWp;
    }

    public void setCollider(boolean bl2) {
        this.fWp = bl2;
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

