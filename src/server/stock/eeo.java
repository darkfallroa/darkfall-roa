// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class eeo {
    public int fgG = 0;
    public boolean egj = false;

    public boolean equals(Object object) {
        if (object instanceof eeo) {
            eeo eeo2 = (eeo)object;
            return eeo2.fgG == this.fgG;
        }
        return false;
    }

    public String toString() {
        assert (this.fgG > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFGamelogicFunctionRule: GamelogicFunction='");
        stringBuilder.append(kjo.Hq(this.fgG));
        stringBuilder.append("' ShowDebug=");
        stringBuilder.append(this.egj);
        return stringBuilder.toString();
    }
}

