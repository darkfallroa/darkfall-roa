// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hhm
implements Comparable {
    public int Type = 0;
    public String Name = null;

    public hhm(int n2, String string) {
        this.Type = n2;
        this.Name = string;
    }

    public final int compareTo(Object object) {
        assert (object instanceof hhm);
        hhm hhm2 = (hhm)object;
        if (this.Type < hhm2.Type) {
            return -1;
        }
        if (this.Type > hhm2.Type) {
            return 1;
        }
        return this.Name.compareTo(hhm2.Name);
    }
}

