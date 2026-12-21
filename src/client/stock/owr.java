// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class owr
implements Comparable {
    public String Name;
    public int jrv;

    owr(ovg ovg2, String string, int n) {
        this.Name = string;
        this.jrv = n;
    }

    public int aaa(owr owr2) {
        return this.Name.compareTo(owr2.Name);
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aaa((owr)object);
    }
}

