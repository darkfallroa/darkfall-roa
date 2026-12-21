// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class qrx {
    private String Name;
    private int chiq;

    public qrx() {
    }

    public qrx(String string, int n) {
        this.Name = string;
        this.chiq = n;
    }

    public String getName() {
        return this.Name;
    }

    public int vhu() {
        return this.chiq;
    }

    public String toString() {
        return "SFNearbyPlayerInfoUtil{Name='" + this.Name + "', DistanceMeters=" + this.chiq + "}";
    }
}

