// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class o {
    private int X = 0;
    private int Y = 0;

    public o() {
    }

    public o(int n2, int n3) {
        this.X = n2;
        this.Y = n3;
    }

    public o(o o2) {
        this.X = o2.X;
        this.Y = o2.Y;
    }

    public boolean equals(int n2, int n3) {
        return this.X == n2 && this.Y == n3;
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

    public String toString() {
        return null;
    }

    public boolean equals(Object object) {
        if (object instanceof o) {
            o o2 = (o)object;
            return o2.X == this.X && o2.Y == this.Y;
        }
        return false;
    }

    public int hashCode() {
        return this.X * this.Y;
    }
}

