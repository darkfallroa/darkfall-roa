// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class awf
extends auw {
    private csw gyp = null;

    public awf() {
        super(SFStateObjectConstants$EventPropertyTypes.SKILL_RELATION);
        this.grj = new auy[1];
        this.grj[0] = new auy(this, 1);
    }

    public csw ccd() {
        return this.gyp;
    }

    public void aaa(csw csw2) {
        this.gyp = csw2;
    }

    @Override
    public atj alf(int n) {
        assert (this.gyp != null);
        atv atv2 = new atv();
        atv2.dhv = this.caz();
        if (this.alz(1) > n) {
            atv2.goz = 1;
            atv2.gpm = this.gyp.hbm();
            return atv2;
        }
        if (atv2.gpm == null) {
            return null;
        }
        atv2.gpm = atv2.gpm.hbm();
        return atv2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillRelationEventProperty: Value=");
        stringBuilder.append(this.gyp);
        return stringBuilder.toString();
    }
}

