// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dtg
extends fhc {
    public static final int eDU = 1;
    public static final int eDV = 2;
    public static final int eDW = 3;
    private int eDX = 0;
    private boolean Active = false;

    dtg() {
        super(12810);
    }

    public int auT() {
        return this.eDX;
    }

    public void oM(int n2) {
        this.eDX = n2;
    }

    public boolean isActive() {
        return this.Active;
    }

    public void setActive(boolean bl2) {
        this.Active = bl2;
    }
}

