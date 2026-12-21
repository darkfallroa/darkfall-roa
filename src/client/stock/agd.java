// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class agd {
    public int cyr = 0;
    public int cys = 0;
    public double StartTime = 0.0;
    public double cyt = 0.0;
    public double cyu = 0.0;
    public baa cyv = null;

    public boolean equals(Object object) {
        if (object instanceof agd) {
            agd agd2 = (agd)object;
            return this.cyr == agd2.cyr;
        }
        assert (false);
        return false;
    }

    public final boolean apv() {
        return this.cyu == -2.0;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFModifierTimer: ModifierTimerID=");
        stringBuilder.append(this.cyr);
        stringBuilder.append(" NumberOfTicksLeft=");
        stringBuilder.append(this.cys);
        stringBuilder.append(" StartTime=");
        stringBuilder.append(this.StartTime);
        stringBuilder.append(" TickIntervalLength=");
        stringBuilder.append(this.cyt);
        stringBuilder.append(" NextTickTime=");
        stringBuilder.append(this.cyu);
        stringBuilder.append(" ");
        stringBuilder.append(this.cyv);
        return stringBuilder.toString();
    }
}

