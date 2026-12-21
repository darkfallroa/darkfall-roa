// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class rpm {
    final int cplm;
    final int cpln;
    final int cplo;
    final int cplp;
    final long cplq;

    rpm(int n, int n2, int n3, int n4, long l) {
        this.cplm = n;
        this.cpln = n2;
        this.cplo = n3;
        this.cplp = n4;
        this.cplq = l;
    }

    boolean aaa(rpm rpm2) {
        return rpm2 != null && rpm2.cplm == this.cplm && rpm2.cplo == this.cplo && rpm2.cplp == this.cplp;
    }
}

