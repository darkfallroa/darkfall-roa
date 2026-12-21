// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ngl {
    public int X = 0;
    public int Y = 0;
    public int btfs = 0;

    public ngl() {
    }

    public ngl(int n, int n2, int n3) {
        this.X = n;
        this.Y = n2;
        this.btfs = n3;
    }

    public ngl(ngl ngl2) {
        this.X = ngl2.X;
        this.Y = ngl2.Y;
        this.btfs = ngl2.btfs;
    }

    public int qdc() {
        return this.X;
    }

    public void dlh(int n) {
        this.X = n;
    }

    public int qdd() {
        return this.Y;
    }

    public void dli(int n) {
        this.Y = n;
    }

    public int sfn() {
        return this.btfs;
    }

    public void dxe(int n) {
        this.btfs = n;
    }

    public String toString() {
        return null;
    }

    public boolean equals(Object object) {
        if (object instanceof ngl) {
            ngl ngl2 = (ngl)object;
            return ngl2.X == this.X && ngl2.Y == this.Y && ngl2.btfs == this.btfs;
        }
        return false;
    }
}

