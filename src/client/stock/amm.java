// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class amm {
    public static final int fad = 1;
    public static final int fae = 2;
    public static final int faf = 3;
    public static final int fag = 4;
    public int ehv;
    public String fah;
    public int fai;

    public final boolean blb() {
        switch (this.ehv) {
            case 1: {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        switch (this.ehv) {
            case 1: {
                return "Account " + this.fah;
            }
            case 2: {
                return "Account Online " + this.fah;
            }
            case 3: {
                return "Character Name " + this.fah;
            }
            case 4: {
                return "Character ID " + this.fai;
            }
        }
        return "Unknown KeyType " + this.ehv;
    }
}

