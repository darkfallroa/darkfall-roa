// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class bse {
    public int Type = 0;
    public double mrz = 0.0;
    public SFGUID hjk = null;
    public SFGUID TargetObjectGUID = null;
    public int hjl = 0;
    public int TargetResourceType = 0;
    public int hjo = -1;
    public boolean msa = false;

    public final bse exu() {
        bse bse2 = null;
        try {
            Class<?> clazz = this.getClass();
            bse2 = (bse)clazz.newInstance();
            this.aac(bse2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return bse2;
    }

    public final String exv() {
        return SFGamelogicInfo.sby().dww(this.hjl);
    }

    public final String exw() {
        return bsf.amb(this.Type);
    }

    public final String exx() {
        return SFGamelogicInfo.sby().dww(this.TargetResourceType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": Type='" + this.exw());
        stringBuilder.append("' CauseObjectGUID=");
        stringBuilder.append(this.hjk);
        stringBuilder.append(" TargetObjectGUID=");
        stringBuilder.append(this.TargetObjectGUID);
        stringBuilder.append(" CauseResourceType='");
        stringBuilder.append(this.exv());
        stringBuilder.append("' TargetResourceType='");
        stringBuilder.append(this.exx());
        stringBuilder.append("' EventTime=");
        stringBuilder.append(this.mrz);
        stringBuilder.append("' SessionID=");
        stringBuilder.append(this.hjo);
        return stringBuilder.toString();
    }

    protected void aac(bse bse2) {
        bse2.Type = this.Type;
        bse2.mrz = this.mrz;
        bse2.hjk = this.hjk;
        bse2.TargetObjectGUID = this.TargetObjectGUID;
        bse2.hjl = this.hjl;
        bse2.TargetResourceType = this.TargetResourceType;
        bse2.msa = this.msa;
        bse2.hjo = this.hjo;
    }
}

