// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class afh
implements Comparable {
    public int bgp = 0;
    public long bgq = 0L;
    public String ahu = "";

    public int aaa(afh afh2) {
        return afh2.bgp - this.bgp;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof afh)) {
            return false;
        }
        return this.bgp == ((afh)object).bgp;
    }

    public int hashCode() {
        return this.bgp;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aaa((afh)object);
    }
}

