// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class htz {
    private int Type = 0;
    private SFGUID GUID = null;
    private SFGUID bT = null;
    private double StartTime = 0.0;
    private double izD = 0.0;
    private double mN = 0.0;

    public int getType() {
        return this.Type;
    }

    public void setType(int n2) {
        this.Type = n2;
    }

    public SFGUID getGUID() {
        return this.GUID;
    }

    public void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public double getStartTime() {
        return this.StartTime;
    }

    public void setStartTime(double d2) {
        this.StartTime = d2;
    }

    public double bxl() {
        return this.izD;
    }

    public void aZ(double d2) {
        this.izD = d2;
    }

    public double bow() {
        return this.mN;
    }

    public void ad(double d2) {
        this.mN = d2;
    }

    public String toString() {
        assert (this.Type > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": Type='");
        stringBuilder.append(lyu.Md(this.Type));
        stringBuilder.append("' GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" ObjectGUID=");
        stringBuilder.append(this.bT);
        stringBuilder.append(" TimeOut=");
        stringBuilder.append(this.izD);
        stringBuilder.append(" TimerLength=");
        stringBuilder.append(this.mN);
        return stringBuilder.toString();
    }
}

