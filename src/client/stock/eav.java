// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class eav {
    private int Type = 0;
    private SFGUID GUID = null;
    private SFGUID eer = null;
    private double StartTime = 0.0;
    private double aawu = 0.0;
    private double shd = 0.0;

    public int getType() {
        return this.Type;
    }

    public void setType(int n) {
        this.Type = n;
    }

    public SFGUID getGUID() {
        return this.GUID;
    }

    public void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public double getStartTime() {
        return this.StartTime;
    }

    public void setStartTime(double d) {
        this.StartTime = d;
    }

    public double kiq() {
        return this.aawu;
    }

    public void age(double d) {
        this.aawu = d;
    }

    public double jak() {
        return this.shd;
    }

    public void ady(double d) {
        this.shd = d;
    }

    public String toString() {
        assert (this.Type > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": Type='");
        stringBuilder.append(eax.chg(this.Type));
        stringBuilder.append("' GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" ObjectGUID=");
        stringBuilder.append(this.eer);
        stringBuilder.append(" TimeOut=");
        stringBuilder.append(this.aawu);
        stringBuilder.append(" TimerLength=");
        stringBuilder.append(this.shd);
        return stringBuilder.toString();
    }
}

