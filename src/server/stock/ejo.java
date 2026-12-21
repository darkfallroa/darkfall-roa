// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ejo
implements Comparable {
    public String Filename;
    public ejz foK = null;

    ejo() {
    }

    public int compareTo(Object object) {
        ejo ejo2 = (ejo)object;
        if (this.foK == null || ejo2.foK == null) {
            return -1;
        }
        if (this.foK.fpI > ejo2.foK.fpI) {
            return 1;
        }
        if (this.foK.fpI < ejo2.foK.fpI) {
            return -1;
        }
        return 0;
    }
}

