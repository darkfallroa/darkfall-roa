// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dpn {
    private int pxd = 0;
    private int pxe = 0;

    public dpn(int n, int n2) {
        this.pxd = n;
        this.pxe = n2;
    }

    public dpn(dpn dpn2) {
        this.pxd = dpn2.pxd;
        this.pxe = dpn2.pxe;
    }

    public int gnl() {
        return this.pxd;
    }

    public int gnm() {
        return this.pxe;
    }

    public dpn jfk() {
        return new dpn(this.pxd, this.pxe);
    }

    public boolean equals(Object object) {
        dpn dpn2;
        return object instanceof dpn && this.pxd == (dpn2 = (dpn)object).gnl() && this.pxe == dpn2.gnm();
    }

    public int hashCode() {
        return this.pxd | this.pxe;
    }

    public String toString() {
        return "SFBobberKey: MovementMode=" + this.pxd + " PostureMode=" + this.pxe;
    }
}

