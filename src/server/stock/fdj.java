// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class fdj
extends fui {
    private bvk fXu = null;

    public fdj() {
        super(SFStateObjectConstants$EventPropertyTypes.SKILL_RELATION);
        this.gUr = new hyr[1];
        this.gUr[0] = new hyr(this, 1);
    }

    public bvk aNj() {
        return this.fXu;
    }

    public void c(bvk bvk2) {
        this.fXu = bvk2;
    }

    @Override
    public all cl(int n2) {
        assert (this.fXu != null);
        cww cww2 = new cww();
        cww2.tj = this.aPj();
        if (this.ur(1) > n2) {
            cww2.aGI = 1;
            cww2.efy = this.fXu.XE();
            return cww2;
        }
        if (cww2.efy == null) {
            return null;
        }
        cww2.efy = cww2.efy.XE();
        return cww2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillRelationEventProperty: Value=");
        stringBuilder.append(this.fXu);
        return stringBuilder.toString();
    }
}

