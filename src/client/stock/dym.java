// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dym {
    private String Name = null;
    private String aaob = null;
    private int aaoc = 0;
    private dyo[] aaod = null;

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public String acj() {
        return this.aaob;
    }

    public void asw(String string) {
        this.aaob = string;
    }

    public int kem() {
        return this.aaoc;
    }

    public void cgk(int n) {
        this.aaoc = n;
    }

    public dyo[] ken() {
        return this.aaod;
    }

    public void aaa(dyo[] dyoArray) {
        this.aaod = dyoArray;
    }

    public String keo() {
        return dyq.cgn(this.aaoc);
    }

    public String toString() {
        assert (this.aaod != null);
        return "SFEnumeration: Name='" + this.Name + "' ClassName='" + this.aaob + "' ValueType='" + this.keo() + "' ItemCount=" + this.aaod.length;
    }
}

