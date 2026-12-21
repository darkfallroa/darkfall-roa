// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class kcj {
    public int Type = 0;
    public double kjk = 0.0;
    public SFGUID IW = null;
    public SFGUID TargetObjectGUID = null;
    public int NG = 0;
    public int TargetResourceType = 0;
    public int hQ = -1;

    public final kcj bWV() {
        kcj kcj2 = null;
        try {
            Class<?> clazz = this.getClass();
            kcj2 = (kcj)clazz.newInstance();
            this.d(kcj2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return kcj2;
    }

    public final String bWW() {
        return hsj.bvJ().getName(this.NG);
    }

    public final String getName() {
        return aid.dQ(this.Type);
    }

    public final String bWX() {
        return hsj.bvJ().getName(this.TargetResourceType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": Type='" + this.getName());
        stringBuilder.append("' CauseObjectGUID=");
        stringBuilder.append(this.IW);
        stringBuilder.append(" TargetObjectGUID=");
        stringBuilder.append(this.TargetObjectGUID);
        stringBuilder.append(" CauseResourceType='");
        stringBuilder.append(this.bWW());
        stringBuilder.append("' TargetResourceType='");
        stringBuilder.append(this.bWX());
        stringBuilder.append("' EventTime=");
        stringBuilder.append(this.kjk);
        stringBuilder.append("' SessionID=");
        stringBuilder.append(this.hQ);
        return stringBuilder.toString();
    }

    protected void d(kcj kcj2) {
        kcj2.Type = this.Type;
        kcj2.kjk = this.kjk;
        kcj2.IW = this.IW;
        kcj2.TargetObjectGUID = this.TargetObjectGUID;
        kcj2.NG = this.NG;
        kcj2.TargetResourceType = this.TargetResourceType;
        kcj2.hQ = this.hQ;
    }
}

