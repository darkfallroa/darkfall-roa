// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;

public class bgh {
    public float jfu = 0.0f;
    public float jfv = 0.0f;
    public int jfw = 1;
    public float jfx = 2.0f;
    public float jfy = 1.0f;
    public boolean ipg = false;
    public boolean jfz = true;
    private Set jga;
    private Set jgb;

    public Set dnx() {
        return this.jga;
    }

    public void aak(Set set2) {
        if (this.jgb != null) {
            set2.removeAll(this.jgb);
        }
        this.jga = set2;
    }

    public Set dny() {
        return this.jgb;
    }

    public void aal(Set set2) {
        if (this.jga != null) {
            set2.removeAll(this.jga);
        }
        this.jgb = set2;
    }
}

