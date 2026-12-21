// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lhk
extends htz {
    private int bwu = 0;
    private boolean ljk = false;
    private int iLS = 0;

    public int bou() {
        return this.bwu;
    }

    public void yR(int n2) {
        this.bwu = n2;
    }

    public boolean clG() {
        return this.ljk;
    }

    public void oL(boolean bl2) {
        this.ljk = bl2;
    }

    public int clH() {
        return this.iLS;
    }

    public void KF(int n2) {
        this.iLS = n2;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" RepeatCount=");
        stringBuilder.append(this.bwu);
        stringBuilder.append(" InfiniteTimer=");
        stringBuilder.append(this.ljk);
        stringBuilder.append(" TimeoutCount=");
        stringBuilder.append(this.iLS);
        return stringBuilder.toString();
    }
}

