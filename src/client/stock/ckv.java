// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ckv {
    public final int pwc;
    public final int pwd;

    public ckv(int n, int n2) {
        this.pwc = n;
        this.pwd = n2;
    }

    public boolean equals(Object object) {
        if (object instanceof ckv) {
            ckv ckv2 = (ckv)object;
            if (this.pwc == ckv2.pwc && this.pwd == ckv2.pwd) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.pwc | this.pwd;
    }

    public String toString() {
        return "SFMissileInfoKey: SkillType=" + this.pwc + " ResourceType=" + this.pwd;
    }
}

