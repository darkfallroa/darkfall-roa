// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cqt {
    public int que = 0;
    public boolean quf = false;

    public boolean equals(Object object) {
        if (object instanceof cqt) {
            cqt cqt2 = (cqt)object;
            return cqt2.que == this.que;
        }
        return false;
    }

    public String toString() {
        assert (this.que > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFGamelogicFunctionRule: GamelogicFunction='");
        stringBuilder.append(cqs.bhm(this.que));
        stringBuilder.append("' ShowDebug=");
        stringBuilder.append(this.quf);
        return stringBuilder.toString();
    }
}

