// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class azt {
    public static final int brK = 0;
    public static final int brL = 1;
    public static final int brM = 2;
    public static final int brN = 3;
    private static final boolean bX = false;
    public double hT = 0.0;
    public boolean brO = false;
    public boolean brP = false;
    public boolean brQ = false;
    public boolean brR = true;
    public int brS = 0;
    public int brT = 0;
    public int[] brU = null;

    public azt Hf() {
        azt azt2 = new azt();
        azt2.brO = this.brO;
        azt2.brP = this.brP;
        azt2.brQ = this.brQ;
        azt2.brR = this.brR;
        azt2.brS = this.brS;
        azt2.brT = this.brT;
        azt2.brU = this.brU;
        return azt2;
    }

    public boolean equals(Object object) {
        if (object instanceof azt) {
            return this.a((azt)object, true);
        }
        assert (false);
        return false;
    }

    public boolean a(azt azt2, boolean bl2) {
        if (bl2 && this.brO != azt2.brO) {
            return false;
        }
        if (this.brP != azt2.brP) {
            return false;
        }
        if (this.brQ != azt2.brQ) {
            return false;
        }
        if (this.brR != azt2.brR) {
            return false;
        }
        return this.brS == azt2.brS;
    }

    public String Hg() {
        switch (this.brS) {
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

    public boolean Hh() {
        if (this.brS == 0) {
            return false;
        }
        if (this.brT <= 0) {
            return false;
        }
        return hsj.bwH().containsKey(this.brT);
    }

    public boolean Hi() {
        switch (this.brS) {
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
        stringBuilder.append(this.brO);
        stringBuilder.append(" Rest=");
        stringBuilder.append(this.brQ);
        stringBuilder.append(" Stable=");
        stringBuilder.append(this.brR);
        stringBuilder.append(" WaterContactState='");
        stringBuilder.append(this.Hg());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

