// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class eom
extends dzl {
    public int fus = Integer.MAX_VALUE;
    public int fut = Integer.MAX_VALUE;
    public int fuu = Integer.MAX_VALUE;
    public int fuv = Integer.MAX_VALUE;

    @Override
    public Object clone() {
        return super.clone();
    }

    public void qY(int n2) {
        if (this.fus < n2) {
            this.fus = n2;
        }
    }

    public void qZ(int n2) {
        if (this.fut < n2) {
            this.fut = n2;
        }
    }

    public void ra(int n2) {
        if (this.fuu < n2) {
            this.fuu = n2;
        }
    }

    public void rb(int n2) {
        if (this.fuv < n2) {
            this.fuv = n2;
        }
    }
}

