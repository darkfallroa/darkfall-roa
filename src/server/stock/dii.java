// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dii {
    public static final int aoD = 1;
    public static final int esm = 2;
    public final int efk;

    public dii(int n2) {
        this.efk = n2;
    }

    public String toString() {
        switch (this.efk) {
            case 1: {
                return "Position";
            }
            case 2: {
                return "Rotation";
            }
        }
        return "" + this.efk;
    }
}

