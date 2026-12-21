// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kic {
    private jra cMs;
    private String krZ;
    private int ksa;

    public kic(String string, int n2) {
        this.krZ = string;
        this.ksa = n2;
    }

    public String cbi() {
        return this.krZ;
    }

    public int cbj() {
        return this.ksa;
    }

    public int hashCode() {
        int n2 = 31;
        int n3 = 1;
        n3 = 31 * n3 + this.ksa;
        n3 = 31 * n3 + (this.krZ == null ? 0 : this.krZ.hashCode());
        return n3;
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
        kic kic2 = (kic)object;
        if (this.ksa != kic2.ksa) {
            return false;
        }
        return !(this.krZ == null ? kic2.krZ != null : !this.krZ.equals(kic2.krZ));
    }

    public String toString() {
        return ":Level: Filename = " + this.krZ + ", LevelID = " + this.ksa;
    }

    public jra cbk() {
        return this.cMs;
    }

    public void a(jra jra2) {
        this.cMs = jra2;
    }
}

