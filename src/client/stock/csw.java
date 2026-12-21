// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class csw {
    public final SFGUID rej;
    public final int rek;

    public csw(SFGUID sFGUID, int n) {
        assert (sFGUID != null);
        assert (n > 0);
        this.rej = sFGUID;
        this.rek = n;
    }

    private csw() {
        this.rej = null;
        this.rek = 0;
    }

    public csw hbm() {
        return new csw(this.rej, this.rek);
    }

    public String getSkillName() {
        return SFGamelogicInfo.sbz().dww(this.rek);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillRelation: SkillGUID=");
        stringBuilder.append(this.rej);
        stringBuilder.append(" SkillType='");
        stringBuilder.append(this.getSkillName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

