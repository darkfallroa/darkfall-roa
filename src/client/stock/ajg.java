// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class ajg {
    final int edk;
    final String edl;
    final String edm;

    ajg(int n, String string, String string2) {
        this.edk = n;
        this.edl = string == null ? "" : string;
        this.edm = string2 == null ? "" : string2;
    }

    String bdl() {
        return (this.edl + " " + this.edm).trim();
    }
}

