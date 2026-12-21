// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class gef
implements Comparable {
    public final int Type;
    public final String Name;

    public gef(int n2, String string) {
        this.Type = n2;
        this.Name = string;
    }

    public final int compareTo(Object object) {
        assert (object instanceof gef);
        gef gef2 = (gef)object;
        if (this.Type < gef2.Type) {
            return -1;
        }
        if (this.Type > gef2.Type) {
            return 1;
        }
        return this.Name.compareTo(gef2.Name);
    }
}

