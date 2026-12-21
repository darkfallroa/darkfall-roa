// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class asa
implements Comparable {
    private String Name;
    private boolean aZp;

    public asa() {
    }

    public asa(String string, boolean bl2) {
        this.Name = string;
        this.aZp = bl2;
    }

    public String toString() {
        String string = "";
        if (this.aZp) {
            string = string + "(2points) ";
        }
        string = string + this.Name;
        return string;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public boolean CN() {
        return this.aZp;
    }

    public void by(boolean bl2) {
        this.aZp = bl2;
    }

    public int compareTo(Object object) {
        assert (object instanceof asa);
        return this.toString().compareTo(((asa)object).toString());
    }
}

