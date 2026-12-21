// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class kyl
extends age {
    public static final int ddR = 1;
    public static final int ddU = 2;
    public static final int kPy = 4;
    public static final int kPz = 8;
    public static final int kPA = 16;
    public static final int kPB = 32;
    public static final int dQZ = 64;
    private int kPC = 0;
    private SFVector3 kPD = null;
    private jei kPE = null;
    private boolean Enabled = true;

    kyl() {
        this.cd(774);
    }

    public int cir() {
        return this.kPC;
    }

    public void Iy(int n2) {
        this.kPC = n2;
    }

    public boolean isEnabled() {
        return this.Enabled;
    }

    public void setEnabled(boolean bl2) {
        this.Enabled = bl2;
    }

    public SFVector3 cis() {
        return this.kPD;
    }

    public void cV(SFVector3 sFVector3) {
        this.kPD = sFVector3;
    }

    public jei cit() {
        return this.kPE;
    }

    public void W(jei jei2) {
        this.kPE = jei2;
    }
}

