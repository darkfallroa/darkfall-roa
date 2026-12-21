// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class klw {
    public int kzT = 0;
    public int kzU = 0;
    public double StartTime = 0.0;
    public double kzV = 0.0;
    public double kzW = 0.0;
    public igd eta = null;

    public boolean equals(Object object) {
        if (object instanceof klw) {
            klw klw2 = (klw)object;
            return this.kzT == klw2.kzT;
        }
        assert (false);
        return false;
    }

    public final boolean btN() {
        return this.kzW == -2.0;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFModifierTimer: ModifierTimerID=");
        stringBuilder.append(this.kzT);
        stringBuilder.append(" NumberOfTicksLeft=");
        stringBuilder.append(this.kzU);
        stringBuilder.append(" StartTime=");
        stringBuilder.append(this.StartTime);
        stringBuilder.append(" TickIntervalLength=");
        stringBuilder.append(this.kzV);
        stringBuilder.append(" NextTickTime=");
        stringBuilder.append(this.kzW);
        stringBuilder.append(" ");
        stringBuilder.append(this.eta);
        return stringBuilder.toString();
    }
}

