// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class agi {
    private String Name = null;
    private String Te = null;
    private int auY = 0;
    private lgh[] auZ = null;

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public String getClassName() {
        return this.Te;
    }

    public void setClassName(String string) {
        this.Te = string;
    }

    public int vp() {
        return this.auY;
    }

    public void dG(int n2) {
        this.auY = n2;
    }

    public lgh[] vq() {
        return this.auZ;
    }

    public void a(lgh[] lghArray) {
        this.auZ = lghArray;
    }

    public String vr() {
        return lsq.LL(this.auY);
    }

    public String toString() {
        assert (this.auZ != null);
        return "SFEnumeration: Name='" + this.Name + "' ClassName='" + this.Te + "' ValueType='" + this.vr() + "' ItemCount=" + this.auZ.length;
    }
}

