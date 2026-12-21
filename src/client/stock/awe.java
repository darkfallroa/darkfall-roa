// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFGamelogicInfo;

public class awe
extends auw {
    private int SkillType = 0;
    private int[] gpl = null;

    public awe() {
        super(SFStateObjectConstants$EventPropertyTypes.SKILL_EXTENSION);
        this.grj = new auy[4];
        this.grj[0] = new auy(this, 1);
        this.grj[1] = new auy(this, 2);
        this.grj[2] = new auy(this, 4);
        this.grj[3] = new auy(this, 8);
    }

    public int aod() {
        return this.SkillType;
    }

    public void aep(int n) {
        this.SkillType = n;
    }

    public void aaj(int[] nArray) {
        this.gpl = nArray;
    }

    @Override
    public atj alf(int n) {
        atu atu2 = new atu();
        atu2.dhv = this.caz();
        if (this.alz(1) > n && !this.gri) {
            atu2.goz = 1;
            atu2.SkillType = this.SkillType;
            atu2.gpl = this.gpl;
            return atu2;
        }
        if (this.alz(2) > n && !this.gri) {
            atu2.goz |= 2;
            atu2.SkillType = this.SkillType;
            atu2.gpl = this.gpl;
        }
        if (this.alz(8) > n) {
            atu2.goz |= 8;
            atu2.SkillType = this.SkillType;
            atu2.gpl = this.gpl;
        }
        if (this.alz(4) > n && this.gri) {
            if (this.amd(n)) {
                return null;
            }
            atu2.goz = 4;
            atu2.SkillType = this.SkillType;
            atu2.gpl = this.gpl;
        }
        if (atu2.SkillType <= 0) {
            nhv.aav(5, "SFSkillExtensionEventProperty", "getEventPropertyUpdate() SkillType is not set in propertyupdate.");
            nhv.aav(5, "SFSkillExtensionEventProperty", "getEventPropertyUpdate() TimeSliceNumber=" + n);
            this.cbc();
            assert (false);
        }
        return atu2;
    }

    public String getSkillName() {
        return SFGamelogicInfo.sbz().dww(this.SkillType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillExtensionEventProperty: SkillType='");
        stringBuilder.append(this.getSkillName());
        stringBuilder.append("' ExtensionTypes='");
        stringBuilder.append((Object)SFSkillExtension$ExtensionType.getExtensionType(this.gpl[0]));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

