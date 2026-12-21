// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;

public class als {
    public float aHe = 0.0f;
    public float aHf = 0.0f;
    public int aHg = 1;
    public float aHh = 2.0f;
    public float aHi = 1.0f;
    public boolean aHj = false;
    public boolean aHk = true;
    private Set aHl;
    private Set aHm;

    public Set zp() {
        return this.aHl;
    }

    public void f(Set set) {
        if (this.aHm != null) {
            set.removeAll(this.aHm);
        }
        this.aHl = set;
    }

    public Set zq() {
        return this.aHm;
    }

    public void g(Set set) {
        if (this.aHl != null) {
            set.removeAll(this.aHl);
        }
        this.aHm = set;
    }
}

