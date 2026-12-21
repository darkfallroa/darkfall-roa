// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;
import spenefett.util.SFGamelogicInfo;

public class mur
extends mul {
    private int SkillType = -1;

    public int aod() {
        return this.SkillType;
    }

    public void aep(int n) {
        this.SkillType = n;
    }

    public String getSkillName() {
        return SFGamelogicInfo.sbz().dww(this.SkillType);
    }

    @Override
    public String cia() {
        return SFSkillFunctionConstants.anp(this.hig);
    }

    @Override
    public int compareTo(Object object) {
        if (object instanceof mur) {
            mur mur2 = (mur)object;
            if (mur2.aod() == this.SkillType) {
                if (this.hig < mur2.chz()) {
                    return -1;
                }
                if (this.hig > mur2.chz()) {
                    return 1;
                }
                return 0;
            }
            if (this.SkillType < mur2.aod()) {
                return -1;
            }
            return 1;
        }
        nhv.aav(5, "SFSkillFunctionCode", "compareTo() Object is not a SFSkillFunctionCode. It's a " + object.getClass().getName());
        assert (false);
        return -1;
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof mur) {
            mur mur2 = (mur)object;
            return mur2.aod() == this.SkillType && mur2.chz() == this.hig;
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillFunctionCode: Skill='");
        stringBuilder.append(this.getSkillName());
        stringBuilder.append("' SkillFunction='");
        stringBuilder.append(this.cia());
        stringBuilder.append("' '");
        stringBuilder.append(this.rqi());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

