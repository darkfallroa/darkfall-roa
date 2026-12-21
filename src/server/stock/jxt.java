// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jxt {
    private static final int jTR = 0;
    public static final int jTS = 1;
    public static final int jTT = 2;
    public static final int jTU = 4;
    public static final int jTV = 3;
    public static final int jTW = 5;
    private int gdp = 0;
    private float jTX;
    private float jTY;
    private boolean jTZ = false;

    public int bVK() {
        assert (this.gdp != 0);
        return this.gdp;
    }

    public void FZ(int n2) {
        assert (this.gdp == 0) : n2;
        assert ((n2 & 1) != 0 || (n2 & 2) != 0 || (n2 & 4) != 0) : n2;
        this.gdp = n2;
    }

    public float bVL() {
        assert (this.gdp != 0);
        return this.jTX;
    }

    public void iT(float f2) {
        this.jTX = f2;
    }

    public float bVM() {
        assert (this.gdp != 0);
        return this.jTY;
    }

    public void iU(float f2) {
        this.jTY = f2;
    }

    protected void e(int n2, dsy dsy2) {
        boolean bl2;
        assert (this.gdp != 0);
        assert (dsy2.getDataType() == 2) : dsy2.getDataType();
        if (n2 != 2) {
            return;
        }
        float f2 = ((efr)dsy2).OX() - this.jTX;
        int n3 = 0;
        if (Math.abs(f2) < this.jTY) {
            n3 |= 1;
        }
        if (f2 < 0.0f + this.jTY) {
            n3 |= 2;
        }
        if (f2 > 0.0f - this.jTY) {
            n3 |= 4;
        }
        boolean bl3 = bl2 = (n3 & this.gdp) != 0;
        if (bl2 != this.jTZ) {
            this.jTZ = bl2;
        }
    }
}

