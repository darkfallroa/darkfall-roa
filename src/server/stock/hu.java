// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hu {
    public int mL = 0;
    public double mM = 0.0;
    public double mN = 0.0;
    public boolean mO = false;
    final /* synthetic */ lxs mP;

    public hu(lxs lxs2) {
        this.mP = lxs2;
    }

    public String fx() {
        return lxs.a(this.mP).getName(this.mL);
    }

    public void reset() {
        this.mL = 0;
        this.mM = 0.0;
        this.mN = 0.0;
        this.mO = false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFActionTimer: ActionType=");
        stringBuilder.append(this.mL);
        stringBuilder.append(" ActionName='");
        stringBuilder.append(this.fx());
        stringBuilder.append("' TimerLength=");
        if (this.mM == -2.0 || this.mM == -3.0) {
            stringBuilder.append("INFINITE_LENGTH");
        } else if (this.mN > 0.0) {
            stringBuilder.append(this.mN);
            stringBuilder.append("' TimeOut=");
            stringBuilder.append(this.mM);
        }
        return stringBuilder.toString();
    }
}

