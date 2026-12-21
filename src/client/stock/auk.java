// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class auk
extends aui {
    private int gnv = 0;

    public auk() {
        super(SFStateObjectConstants$EventPropertyTypes.BLOCKING_ITEM_SINGLE);
        this.grj = new auy[3];
        this.grj[0] = new auy(this, 1);
        this.grj[1] = new auy(this, 2);
        this.grj[2] = new auy(this, 4);
    }

    public int cal() {
        return this.gnv;
    }

    public void all(int n) {
        this.gnv = n;
    }

    @Override
    public atj alf(int n) {
        if (!this.amd(n)) {
            return null;
        }
        atc atc2 = new atc();
        atc2.dhv = this.caz();
        if (this.alz(1) > n && !this.gri) {
            atc2.goz = 1;
            atc2.SkillType = this.SkillType;
            atc2.gnu = this.gnu;
            atc2.dhw = this.dhw;
            atc2.gnv = this.gnv;
            return atc2;
        }
        if (this.alz(2) > n && !this.gri) {
            atc2.goz = 2;
            atc2.SkillType = this.SkillType;
            atc2.gnu = this.gnu;
            atc2.dhw = this.dhw;
            atc2.gnv = this.gnv;
            return atc2;
        }
        if (this.alz(4) > n && this.gri && this.amd(n)) {
            return null;
        }
        nhv.aav(5, "SFBlockingItemSingleEventProperty", "getEventPropertyUpdate() Should never happen: " + this.toString());
        nhv.aav(5, "SFBlockingItemSingleEventProperty", "getEventPropertyUpdate() TimeSliceNumber=" + n);
        this.cbc();
        assert (false);
        return null;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFBlockingItemSingleEventProperty: SkillType='");
        stringBuilder.append(this.alj(this.SkillType));
        stringBuilder.append("' BlockingSkillType='");
        stringBuilder.append(this.alj(this.gnv));
        stringBuilder.append("' Timeout=");
        stringBuilder.append(this.dhw);
        return stringBuilder.toString();
    }
}

