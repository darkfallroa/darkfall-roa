// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class opr
implements Comparable {
    public String Filename;
    public mqm byff = null;

    opr() {
    }

    public int compareTo(Object object) {
        opr opr2 = (opr)object;
        if (this.byff == null || opr2.byff == null) {
            return -1;
        }
        if (this.byff.bmxs > opr2.byff.bmxs) {
            return 1;
        }
        if (this.byff.bmxs < opr2.byff.bmxs) {
            return -1;
        }
        return 0;
    }
}

