// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class pbo
implements Comparable {
    private String Name;
    private boolean bzjq;

    public pbo() {
    }

    public pbo(String string, boolean bl) {
        this.Name = string;
        this.bzjq = bl;
    }

    public String toString() {
        Object object = "";
        if (this.bzjq) {
            object = (String)object + "(2points) ";
        }
        object = (String)object + this.Name;
        return object;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public boolean twb() {
        return this.bzjq;
    }

    public void bsa(boolean bl) {
        this.bzjq = bl;
    }

    public int compareTo(Object object) {
        assert (object instanceof pbo);
        return this.toString().compareTo(((pbo)object).toString());
    }
}

