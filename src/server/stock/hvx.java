// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hvx {
    public String iCA = null;
    public boolean iCB = false;
    public boolean iCC = false;
    public boolean iCD = false;

    hvx() {
    }

    public boolean a(hvx hvx2) {
        if (this.iCB != hvx2.iCB) {
            return false;
        }
        if (this.iCC != hvx2.iCC) {
            return false;
        }
        if (this.iCD != hvx2.iCD) {
            return false;
        }
        if (this.iCC) {
            return this.iCA.equals(hvx2.iCA);
        }
        return this.iCA.equalsIgnoreCase(hvx2.iCA);
    }
}

