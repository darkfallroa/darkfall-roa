// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cfp {
    private cfo otd;
    private String ote;
    private int otf;

    public cfp(String string, int n) {
        this.ote = string;
        this.otf = n;
    }

    public String fuc() {
        return this.ote;
    }

    public int fud() {
        return this.otf;
    }

    public int hashCode() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + this.otf;
        n2 = 31 * n2 + (this.ote == null ? 0 : this.ote.hashCode());
        return n2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        cfp cfp2 = (cfp)object;
        if (this.otf != cfp2.otf) {
            return false;
        }
        return !(this.ote == null ? cfp2.ote != null : !this.ote.equals(cfp2.ote));
    }

    public String toString() {
        return ":Level: Filename = " + this.ote + ", LevelID = " + this.otf;
    }

    public cfo fue() {
        return this.otd;
    }

    public void aaa(cfo cfo2) {
        this.otd = cfo2;
    }
}

