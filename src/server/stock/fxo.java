// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fxo {
    public static final int gYJ = 1;
    public static final int gYK = 2;
    public static final int gYL = 3;
    public static final int gYM = 4;
    public int gYN;
    public String gYO;
    public int gYP;

    public final boolean aYn() {
        switch (this.gYN) {
            case 1: {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        switch (this.gYN) {
            case 1: {
                return "Account " + this.gYO;
            }
            case 2: {
                return "Account Online " + this.gYO;
            }
            case 3: {
                return "Character Name " + this.gYO;
            }
            case 4: {
                return "Character ID " + this.gYP;
            }
        }
        return "Unknown KeyType " + this.gYN;
    }
}

