// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class sfd {
    final int X;
    final int cvdx;
    final int W;
    final int H;

    sfd(int n, int n2, int n3, int n4) {
        this.X = n;
        this.cvdx = n2;
        this.W = n3;
        this.H = n4;
    }

    int ykm() {
        return this.X + this.W;
    }

    int ykn() {
        return this.cvdx + this.H;
    }

    int yko() {
        return this.X + this.W / 2;
    }

    int ykp() {
        return this.cvdx + this.H / 2;
    }

    boolean aaa(sfd sfd2, int n) {
        return this.X < sfd2.ykm() + n && sfd2.X < this.ykm() + n && this.cvdx < sfd2.ykn() + n && sfd2.cvdx < this.ykn() + n;
    }

    boolean aac(sfd sfd2) {
        return this.X >= sfd2.X && this.cvdx >= sfd2.cvdx && this.ykm() <= sfd2.ykm() && this.ykn() <= sfd2.ykn();
    }
}

