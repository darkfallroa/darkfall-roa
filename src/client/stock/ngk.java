// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ngk {
    private int X = 0;
    private int Y = 0;

    public ngk() {
    }

    public ngk(int n, int n2) {
        this.X = n;
        this.Y = n2;
    }

    public ngk(ngk ngk2) {
        this.X = ngk2.X;
        this.Y = ngk2.Y;
    }

    public boolean aju(int n, int n2) {
        return this.X == n && this.Y == n2;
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

    public String toString() {
        return null;
    }

    public boolean equals(Object object) {
        if (object instanceof ngk) {
            ngk ngk2 = (ngk)object;
            return ngk2.X == this.X && ngk2.Y == this.Y;
        }
        return false;
    }

    public int hashCode() {
        return this.X * this.Y;
    }
}

