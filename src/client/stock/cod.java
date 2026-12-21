// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class cod {
    public static final int qkc = 0;
    public static final int qkd = 1;
    public static final int qke = 2;
    public static final int qkf = 3;
    private static final boolean qkg = false;
    public double dbh = 0.0;
    public boolean qkh = false;
    public boolean qki = false;
    public boolean qkj = false;
    public boolean qkk = true;
    public int qkl = 0;
    public int qkm = 0;
    public int[] qkn = null;

    public cod gpk() {
        cod cod2 = new cod();
        cod2.qkh = this.qkh;
        cod2.qki = this.qki;
        cod2.qkj = this.qkj;
        cod2.qkk = this.qkk;
        cod2.qkl = this.qkl;
        cod2.qkm = this.qkm;
        cod2.qkn = this.qkn;
        return cod2;
    }

    public boolean equals(Object object) {
        if (object instanceof cod) {
            return this.aaa((cod)object, true);
        }
        assert (false);
        return false;
    }

    public boolean aaa(cod cod2, boolean bl) {
        if (bl && this.qkh != cod2.qkh) {
            return false;
        }
        if (this.qki != cod2.qki) {
            return false;
        }
        if (this.qkj != cod2.qkj) {
            return false;
        }
        if (this.qkk != cod2.qkk) {
            return false;
        }
        return this.qkl == cod2.qkl;
    }

    public String gpl() {
        switch (this.qkl) {
            case 0: {
                return "No water contact";
            }
            case 1: {
                return "Touching water";
            }
            case 2: {
                return "On water surface";
            }
            case 3: {
                return "Submerged in water";
            }
        }
        return "Unknown";
    }

    public boolean gpm() {
        if (this.qkl == 0) {
            return false;
        }
        if (this.qkm <= 0) {
            return false;
        }
        return SFGamelogicInfo.seh().containsKey(this.qkm);
    }

    public boolean goc() {
        switch (this.qkl) {
            case 0: 
            case 1: {
                return false;
            }
            case 2: 
            case 3: {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFPhysicsState: ");
        stringBuilder.append(" Contact=");
        stringBuilder.append(this.qkh);
        stringBuilder.append(" Rest=");
        stringBuilder.append(this.qkj);
        stringBuilder.append(" Stable=");
        stringBuilder.append(this.qkk);
        stringBuilder.append(" WaterContactState='");
        stringBuilder.append(this.gpl());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

