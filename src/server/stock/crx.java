// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class crx
extends lnv {
    public static final int dYl = 1;
    public static final int dYm = 2;
    private int dYn = 0;
    private boolean Active = false;
    private boolean bhw = false;

    public crx() {
        super(11039);
    }

    public int ajf() {
        return this.dYn;
    }

    public void mi(int n2) {
        this.dYn = n2;
    }

    public boolean isActive() {
        return this.Active;
    }

    public void setActive(boolean bl2) {
        this.Active = bl2;
    }

    public boolean isLocked() {
        return this.bhw;
    }

    public void eO(boolean bl2) {
        this.bhw = bl2;
    }
}

