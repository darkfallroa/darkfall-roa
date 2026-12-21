// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class dmf
extends zc {
    public static final int duK = 1;
    public static final int evW = 2;
    public static final int evX = 4;
    public static final int duN = 8;
    public static final int duO = 16;
    protected int evY = 0;
    protected SFVector3 duQ = null;
    protected SFVector3 duR = null;
    protected jei duS = null;
    protected boolean duT = true;
    protected boolean duU = false;
    protected boolean duV = true;
    protected boolean duW = false;

    dmf() {
        this.cd(3330);
    }

    public int arj() {
        return this.evY;
    }

    public void on(int n2) {
        this.evY = n2;
    }

    public SFVector3 aau() {
        return this.duQ;
    }

    public void ae(SFVector3 sFVector3) {
        this.duQ = sFVector3;
    }

    public SFVector3 uX() {
        return this.duR;
    }

    public void x(SFVector3 sFVector3) {
        this.duR = sFVector3;
    }

    public jei aav() {
        return this.duS;
    }

    public void s(jei jei2) {
        this.duS = jei2;
    }

    public boolean aaw() {
        return this.duT;
    }

    public void dZ(boolean bl2) {
        this.duT = bl2;
    }

    public boolean aax() {
        return this.duU;
    }

    public void ea(boolean bl2) {
        this.duU = bl2;
    }

    public boolean aay() {
        return this.duV;
    }

    public void eb(boolean bl2) {
        this.duV = bl2;
    }

    public boolean aaz() {
        return this.duW;
    }

    public void ec(boolean bl2) {
        this.duW = bl2;
    }
}

