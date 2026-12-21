// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class erb
extends erv {
    public static final int afvk = 1;
    public static final int afvl = 2;
    public static final int afvm = 3;
    private int afvn = 0;
    private boolean Active = false;

    erb() {
        super(12811);
    }

    public int krf() {
        return this.afvn;
    }

    public void cjh(int n) {
        this.afvn = n;
    }

    public boolean isActive() {
        return this.Active;
    }

    public void setActive(boolean bl) {
        this.Active = bl;
    }
}

