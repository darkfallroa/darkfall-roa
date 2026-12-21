// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cph
implements Comparable {
    public int Type = 0;
    public String Name = null;

    public cph(int n, String string) {
        this.Type = n;
        this.Name = string;
    }

    public final int compareTo(Object object) {
        assert (object instanceof cph);
        cph cph2 = (cph)object;
        if (this.Type < cph2.Type) {
            return -1;
        }
        if (this.Type > cph2.Type) {
            return 1;
        }
        return this.Name.compareTo(cph2.Name);
    }
}

