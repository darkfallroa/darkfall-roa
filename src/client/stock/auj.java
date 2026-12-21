// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;

public class auj
extends aui {
    private int gnt = -1;
    private boolean gqe = false;

    public auj() {
        super(SFStateObjectConstants$EventPropertyTypes.BLOCKING_ITEM_GROUP);
        this.grj = new auy[3];
        this.grj[0] = new auy(this, 1);
        this.grj[1] = new auy(this, 2);
        this.grj[2] = new auy(this, 4);
    }

    public int cak() {
        return this.gnt;
    }

    public void alk(int n) {
        this.gnt = n;
    }

    public void aew(boolean bl) {
        this.gqe = bl;
    }

    @Override
    public atj alf(int n) {
        if (this.gqe && !this.amd(n)) {
            return null;
        }
        ata ata2 = new ata();
        ata2.dhv = this.caz();
        if (this.alz(1) > n && !this.gri) {
            ata2.goz = 1;
            ata2.SkillType = this.SkillType;
            ata2.gnu = this.gnu;
            ata2.dhw = this.dhw;
            ata2.gnt = this.gnt;
            return ata2;
        }
        if (this.alz(2) > n && !this.gri) {
            ata2.goz = 2;
            ata2.SkillType = this.SkillType;
            ata2.gnu = this.gnu;
            ata2.dhw = this.dhw;
            ata2.gnt = this.gnt;
            return ata2;
        }
        if (this.alz(4) > n && this.gri) {
            if (this.amd(n)) {
                return null;
            }
            if (!this.gqe) {
                ata2.goz = 4;
                ata2.SkillType = this.SkillType;
                ata2.gnt = this.gnt;
                return ata2;
            }
        }
        nhv.aav(5, "SFBlockingItemGroupEventProperty", "getEventPropertyUpdate() Should never happen: " + this.toString());
        nhv.aav(5, "SFBlockingItemGroupEventProperty", "getEventPropertyUpdate() TimeSliceNumber=" + n);
        this.cbc();
        assert (false);
        return null;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFBlockingItemGroupEventProperty: SkillType='");
        stringBuilder.append(this.alj(this.SkillType));
        stringBuilder.append("' BlockingGroupType='");
        stringBuilder.append((Object)SFSkillConstants$BlockingGroupTypes.getBlockingGroupType(this.gnt));
        stringBuilder.append("' Timeout=");
        stringBuilder.append(this.dhw);
        return stringBuilder.toString();
    }
}

