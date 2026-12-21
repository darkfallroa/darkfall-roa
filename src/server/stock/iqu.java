// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

public class iqu
extends fui {
    private int SkillType = 0;
    private int[] dCQ = null;

    public iqu() {
        super(SFStateObjectConstants$EventPropertyTypes.SKILL_EXTENSION);
        this.gUr = new hyr[4];
        this.gUr[0] = new hyr(this, 1);
        this.gUr[1] = new hyr(this, 2);
        this.gUr[2] = new hyr(this, 4);
        this.gUr[3] = new hyr(this, 8);
    }

    public int gQ() {
        return this.SkillType;
    }

    public void au(int n2) {
        this.SkillType = n2;
    }

    public void W(int[] nArray) {
        this.dCQ = nArray;
    }

    @Override
    public all cl(int n2) {
        cgi cgi2 = new cgi();
        cgi2.tj = this.aPj();
        if (this.ur(1) > n2 && !this.gUq) {
            cgi2.aGI = 1;
            cgi2.SkillType = this.SkillType;
            cgi2.dCQ = this.dCQ;
            return cgi2;
        }
        if (this.ur(2) > n2 && !this.gUq) {
            cgi2.aGI |= 2;
            cgi2.SkillType = this.SkillType;
            cgi2.dCQ = this.dCQ;
        }
        if (this.ur(8) > n2) {
            cgi2.aGI |= 8;
            cgi2.SkillType = this.SkillType;
            cgi2.dCQ = this.dCQ;
        }
        if (this.ur(4) > n2 && this.gUq) {
            if (this.uu(n2)) {
                return null;
            }
            cgi2.aGI = 4;
            cgi2.SkillType = this.SkillType;
            cgi2.dCQ = this.dCQ;
        }
        if (cgi2.SkillType <= 0) {
            dkh.c(5, "SFSkillExtensionEventProperty", "getEventPropertyUpdate() SkillType is not set in propertyupdate.");
            dkh.c(5, "SFSkillExtensionEventProperty", "getEventPropertyUpdate() TimeSliceNumber=" + n2);
            this.BL();
            assert (false);
        }
        return cgi2;
    }

    public String getSkillName() {
        return hsj.bvK().getName(this.SkillType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillExtensionEventProperty: SkillType='");
        stringBuilder.append(this.getSkillName());
        stringBuilder.append("' ExtensionTypes='");
        stringBuilder.append((Object)SFSkillExtension$ExtensionType.getExtensionType(this.dCQ[0]));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

