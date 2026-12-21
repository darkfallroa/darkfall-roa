// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class eau
extends eav {
    private int xsc = 0;
    private boolean aaws = false;
    private int aawt = 0;

    public int jah() {
        return this.xsc;
    }

    public void cbo(int n) {
        this.xsc = n;
    }

    public boolean kio() {
        return this.aaws;
    }

    public void avb(boolean bl) {
        this.aaws = bl;
    }

    public int kip() {
        return this.aawt;
    }

    public void chf(int n) {
        this.aawt = n;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" RepeatCount=");
        stringBuilder.append(this.xsc);
        stringBuilder.append(" InfiniteTimer=");
        stringBuilder.append(this.aaws);
        stringBuilder.append(" TimeoutCount=");
        stringBuilder.append(this.aawt);
        return stringBuilder.toString();
    }
}

