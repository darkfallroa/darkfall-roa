// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mbs
extends lnv
implements hbm {
    public static final int lHK = 0;
    public static final int lHL = 1;
    private int bu = -1;
    private int gdp = 0;
    private boolean lHM = false;

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public int bVK() {
        return this.gdp;
    }

    public void FZ(int n2) {
        this.gdp = n2;
    }

    public boolean cwd() {
        return this.lHM;
    }

    public void pY(boolean bl2) {
        this.lHM = bl2;
    }

    public mbs() {
        super(11114);
    }
}

