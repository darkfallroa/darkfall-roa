// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lnl {
    public int agur = 0;
    public double dhw = 0.0;
    public double shd = 0.0;
    public boolean bdwi = false;
    final /* synthetic */ lnk bdwj;

    public lnl(lnk lnk2) {
        this.bdwj = lnk2;
    }

    public String qhr() {
        return this.bdwj.bdwg.dww(this.agur);
    }

    public void reset() {
        this.agur = 0;
        this.dhw = 0.0;
        this.shd = 0.0;
        this.bdwi = false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFActionTimer: ActionType=");
        stringBuilder.append(this.agur);
        stringBuilder.append(" ActionName='");
        stringBuilder.append(this.qhr());
        stringBuilder.append("' TimerLength=");
        if (this.dhw == -2.0 || this.dhw == -3.0) {
            stringBuilder.append("INFINITE_LENGTH");
        } else if (this.shd > 0.0) {
            stringBuilder.append(this.shd);
            stringBuilder.append("' TimeOut=");
            stringBuilder.append(this.dhw);
        }
        return stringBuilder.toString();
    }
}

