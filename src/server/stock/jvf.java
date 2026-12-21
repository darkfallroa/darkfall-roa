// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jvf
extends ebm
implements hbm {
    public static final int jSE = 0;
    public static final int jSF = 1;
    public static final int jSG = 2;
    private int bu = -1;
    private int ia = -1;
    private boolean gmm = false;
    private int jSH = -1;

    jvf() {
        super(10267);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public int getRequestType() {
        return this.ia;
    }

    public void cd(int n2) {
        this.ia = n2;
    }

    public boolean bVe() {
        return this.gmm;
    }

    public void np(boolean bl2) {
        this.gmm = bl2;
    }

    public int bVf() {
        return this.jSH;
    }

    public void FT(int n2) {
        this.jSH = n2;
    }
}

