// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class bir
extends cii {
    private int SkillType = 0;
    private float SkillLevel = 0.0f;
    private float oM = 0.0f;

    public bir() {
        super(SFStateObjectConstants$EventPropertyTypes.SKILL_REPRESENTATION);
        this.gUr = new hyr[3];
        this.gUr[0] = new hyr(this, 1);
        this.gUr[1] = new hyr(this, 4);
        this.gUr[2] = new hyr(this, 8);
    }

    public int gQ() {
        return this.SkillType;
    }

    public void au(int n2) {
        this.SkillType = n2;
    }

    public float NM() {
        return this.SkillLevel;
    }

    public void cq(float f2) {
        this.SkillLevel = f2;
    }

    public float mV() {
        return this.oM;
    }

    public void al(float f2) {
        this.oM = f2;
    }

    @Override
    public all cl(int n2) {
        hnu hnu2 = new hnu();
        hnu2.tj = this.aPj();
        if (this.ur(1) > n2 && !this.gUq) {
            hnu2.aGI = 1;
            hnu2.GUID = this.GUID;
            hnu2.oM = this.oM;
            hnu2.SkillType = this.SkillType;
            hnu2.SkillLevel = this.SkillLevel;
            return hnu2;
        }
        if (this.ur(8) > n2) {
            hnu2.aGI |= 8;
            hnu2.GUID = this.GUID;
            hnu2.oM = this.oM;
            hnu2.SkillLevel = this.SkillLevel;
        }
        if (this.ur(4) > n2 && this.gUq) {
            if (this.uu(n2)) {
                return null;
            }
            hnu2.aGI = 4;
            hnu2.GUID = this.GUID;
        }
        if (hnu2.GUID == null) {
            return null;
        }
        return hnu2;
    }

    public String getSkillName() {
        return hsj.bvK().getName(this.SkillType);
    }

    public String toString() {
        return "SFSkillRepresentationEventProperty: GUID=" + this.GUID + " SkillName='" + this.getSkillName() + "'";
    }
}

