// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class lln
extends age {
    public static final int ddR = 1;
    public static final int ddU = 2;
    public static final int ddZ = 4;
    public static final int dea = 8;
    public static final int pF = 16;
    private int lnr = 0;
    private boolean Active = false;
    private SFVector3 DeltaPos = null;
    private jei DeltaRot = null;

    lln() {
        this.cd(772);
    }

    public int cnn() {
        return this.lnr;
    }

    public void Lt(int n2) {
        this.lnr = n2;
    }

    public boolean isActive() {
        return this.Active;
    }

    public void setActive(boolean bl2) {
        this.Active = bl2;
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

