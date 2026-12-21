// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class qxo {
    public static final int cicz = 64;
    public static final int cida = 10;
    private final nip[] cidf = new nip[64];
    private int ciei = Integer.MIN_VALUE;

    public void aam(nip nip2) {
        if (nip2 == null) {
            return;
        }
        this.cidf[this.epq((int)nip2.btmc)] = nip2;
        if (nip2.btmc > this.ciei) {
            this.ciei = nip2.btmc;
        }
    }

    public nip ekx(int n) {
        if (this.ciei == Integer.MIN_VALUE) {
            return null;
        }
        nip nip2 = this.emj(n);
        if (nip2 != null) {
            return nip2;
        }
        if (n > this.ciei) {
            nip nip3 = this.emj(this.ciei);
            if (nip3 == null) {
                return null;
            }
            if (nip3.btmd || n - this.ciei <= 10) {
                return nip3;
            }
            return null;
        }
        nip nip4 = null;
        int n2 = 0;
        for (int i = n - 1; i >= n - 64 + 1; --i) {
            nip nip5 = this.emj(i);
            if (nip5 == null) continue;
            nip4 = nip5;
            n2 = i;
            break;
        }
        if (nip4 == null) {
            return null;
        }
        if (nip4.btmd) {
            return nip4;
        }
        nip nip6 = null;
        int n3 = 0;
        for (int i = n + 1; i <= this.ciei; ++i) {
            nip nip7 = this.emj(i);
            if (nip7 == null) continue;
            nip6 = nip7;
            n3 = i;
            break;
        }
        if (nip6 == null) {
            if (n - n2 <= 10) {
                return nip4;
            }
            return null;
        }
        float f = (float)(n - n2) / (float)(n3 - n2);
        int n4 = nip4.btme + (int)((float)(nip6.btme - nip4.btme) * f);
        int n5 = nip4.btmf + (int)((float)(nip6.btmf - nip4.btmf) * f);
        int n6 = nip4.btmg + (int)((float)(nip6.btmg - nip4.btmg) * f);
        nip nip8 = f < 0.5f ? nip4 : nip6;
        return new nip(n, n4, n5, n6, nip8.btmh, nip8.btmi, nip8.btmj, nip8.btmk, false);
    }

    public nip eme(int n) {
        nip nip2;
        int n2;
        nip nip3;
        nip nip4 = this.ekx(n);
        if (nip4 != null) {
            return nip4;
        }
        if (this.ciei == Integer.MIN_VALUE) {
            return null;
        }
        if (n > this.ciei && (nip3 = this.emj(this.ciei)) != null) {
            return nip3;
        }
        for (n2 = n; n2 > n - 64; --n2) {
            nip2 = this.emj(n2);
            if (nip2 == null) continue;
            return nip2;
        }
        for (n2 = n + 1; n2 <= this.ciei; ++n2) {
            nip2 = this.emj(n2);
            if (nip2 == null) continue;
            return nip2;
        }
        return this.emj(this.ciei);
    }

    public int vvs() {
        return this.ciei;
    }

    public nip vvt() {
        return this.ciei == Integer.MIN_VALUE ? null : this.emj(this.ciei);
    }

    public void clear() {
        for (int i = 0; i < 64; ++i) {
            this.cidf[i] = null;
        }
        this.ciei = Integer.MIN_VALUE;
    }

    private nip emj(int n) {
        nip nip2 = this.cidf[this.epq(n)];
        if (nip2 != null && nip2.btmc == n) {
            return nip2;
        }
        return null;
    }

    private int epq(int n) {
        int n2 = n % 64;
        return n2 < 0 ? n2 + 64 : n2;
    }
}

