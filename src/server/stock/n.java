// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class n {
    public int X = 0;
    public int Y = 0;
    public int D = 0;

    public n() {
    }

    public n(int n2, int n3, int n4) {
        this.X = n2;
        this.Y = n3;
        this.D = n4;
    }

    public n(n n2) {
        this.X = n2.X;
        this.Y = n2.Y;
        this.D = n2.D;
    }

    public int getX() {
        return this.X;
    }

    public void a(int n2) {
        this.X = n2;
    }

    public int getY() {
        return this.Y;
    }

    public void b(int n2) {
        this.Y = n2;
    }

    public int g() {
        return this.D;
    }

    public void c(int n2) {
        this.D = n2;
    }

    public String toString() {
        return null;
    }

    public boolean equals(Object object) {
        if (object instanceof n) {
            n n2 = (n)object;
            return n2.X == this.X && n2.Y == this.Y && n2.D == this.D;
        }
        return false;
    }
}

