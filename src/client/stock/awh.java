// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;
import spenefett.util.SFGamelogicInfo;

public class awh
extends avk {
    private int SkillType = 0;
    private float SkillLevel = 0.0f;
    private float gpi = 0.0f;

    public awh() {
        super(SFStateObjectConstants$EventPropertyTypes.SKILL_REPRESENTATION);
        this.grj = new auy[3];
        this.grj[0] = new auy(this, 1);
        this.grj[1] = new auy(this, 4);
        this.grj[2] = new auy(this, 8);
    }

    public int aod() {
        return this.SkillType;
    }

    public void aep(int n) {
        this.SkillType = n;
    }

    public float cce() {
        return this.SkillLevel;
    }

    public void abx(float f) {
        this.SkillLevel = f;
    }

    public float cbu() {
        return this.gpi;
    }

    public void abs(float f) {
        this.gpi = f;
    }

    @Override
    public atj alf(int n) {
        atw atw2 = new atw();
        atw2.dhv = this.caz();
        if (this.alz(1) > n && !this.gri) {
            atw2.goz = 1;
            atw2.GUID = this.GUID;
            atw2.gpi = this.gpi;
            atw2.SkillType = this.SkillType;
            atw2.SkillLevel = this.SkillLevel;
            return atw2;
        }
        if (this.alz(8) > n) {
            atw2.goz |= 8;
            atw2.GUID = this.GUID;
            atw2.gpi = this.gpi;
            atw2.SkillLevel = this.SkillLevel;
        }
        if (this.alz(4) > n && this.gri) {
            if (this.amd(n)) {
                return null;
            }
            atw2.goz = 4;
            atw2.GUID = this.GUID;
        }
        if (atw2.GUID == null) {
            return null;
        }
        return atw2;
    }

    public String getSkillName() {
        return SFGamelogicInfo.sbz().dww(this.SkillType);
    }

    public String toString() {
        return "SFSkillRepresentationEventProperty: GUID=" + String.valueOf(this.GUID) + " SkillName='" + this.getSkillName() + "'";
    }
}

