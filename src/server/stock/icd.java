// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;

public class icd
extends kpm {
    private int aCF = -1;
    private boolean inN = false;

    public icd() {
        super(SFStateObjectConstants$EventPropertyTypes.BLOCKING_ITEM_GROUP);
        this.gUr = new hyr[3];
        this.gUr[0] = new hyr(this, 1);
        this.gUr[1] = new hyr(this, 2);
        this.gUr[2] = new hyr(this, 4);
    }

    public int bBk() {
        return this.aCF;
    }

    public void BF(int n2) {
        this.aCF = n2;
    }

    public void lQ(boolean bl2) {
        this.inN = bl2;
    }

    @Override
    public all cl(int n2) {
        if (this.inN && !this.uu(n2)) {
            return null;
        }
        ajf ajf2 = new ajf();
        ajf2.tj = this.aPj();
        if (this.ur(1) > n2 && !this.gUq) {
            ajf2.aGI = 1;
            ajf2.SkillType = this.SkillType;
            ajf2.anS = this.anS;
            ajf2.mM = this.mM;
            ajf2.aCF = this.aCF;
            return ajf2;
        }
        if (this.ur(2) > n2 && !this.gUq) {
            ajf2.aGI = 2;
            ajf2.SkillType = this.SkillType;
            ajf2.anS = this.anS;
            ajf2.mM = this.mM;
            ajf2.aCF = this.aCF;
            return ajf2;
        }
        if (this.ur(4) > n2 && this.gUq) {
            if (this.uu(n2)) {
                return null;
            }
            if (!this.inN) {
                ajf2.aGI = 4;
                ajf2.SkillType = this.SkillType;
                ajf2.aCF = this.aCF;
                return ajf2;
            }
        }
        dkh.c(5, "SFBlockingItemGroupEventProperty", "getEventPropertyUpdate() Should never happen: " + this.toString());
        dkh.c(5, "SFBlockingItemGroupEventProperty", "getEventPropertyUpdate() TimeSliceNumber=" + n2);
        this.BL();
        assert (false);
        return null;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFBlockingItemGroupEventProperty: SkillType='");
        stringBuilder.append(this.bU(this.SkillType));
        stringBuilder.append("' BlockingGroupType='");
        stringBuilder.append((Object)SFSkillConstants$BlockingGroupTypes.getBlockingGroupType(this.aCF));
        stringBuilder.append("' Timeout=");
        stringBuilder.append(this.mM);
        return stringBuilder.toString();
    }
}

