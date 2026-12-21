// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bvk {
    public final SFGUID cZO;
    public final int SkillType;

    public bvk(SFGUID sFGUID, int n2) {
        assert (sFGUID != null);
        assert (n2 > 0);
        this.cZO = sFGUID;
        this.SkillType = n2;
    }

    private bvk() {
        this.cZO = null;
        this.SkillType = 0;
    }

    public bvk XE() {
        return new bvk(this.cZO, this.SkillType);
    }

    public String getSkillName() {
        return hsj.bvK().getName(this.SkillType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillRelation: SkillGUID=");
        stringBuilder.append(this.cZO);
        stringBuilder.append(" SkillType='");
        stringBuilder.append(this.getSkillName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

