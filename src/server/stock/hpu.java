// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class hpu
extends kpm {
    private int dyO = 0;

    public hpu() {
        super(SFStateObjectConstants$EventPropertyTypes.BLOCKING_ITEM_SINGLE);
        this.gUr = new hyr[3];
        this.gUr[0] = new hyr(this, 1);
        this.gUr[1] = new hyr(this, 2);
        this.gUr[2] = new hyr(this, 4);
    }

    public int buc() {
        return this.dyO;
    }

    public void Ac(int n2) {
        this.dyO = n2;
    }

    @Override
    public all cl(int n2) {
        if (!this.uu(n2)) {
            return null;
        }
        ema ema2 = new ema();
        ema2.tj = this.aPj();
        if (this.ur(1) > n2 && !this.gUq) {
            ema2.aGI = 1;
            ema2.SkillType = this.SkillType;
            ema2.anS = this.anS;
            ema2.mM = this.mM;
            ema2.dyO = this.dyO;
            return ema2;
        }
        if (this.ur(2) > n2 && !this.gUq) {
            ema2.aGI = 2;
            ema2.SkillType = this.SkillType;
            ema2.anS = this.anS;
            ema2.mM = this.mM;
            ema2.dyO = this.dyO;
            return ema2;
        }
        if (this.ur(4) > n2 && this.gUq && this.uu(n2)) {
            return null;
        }
        dkh.c(5, "SFBlockingItemSingleEventProperty", "getEventPropertyUpdate() Should never happen: " + this.toString());
        dkh.c(5, "SFBlockingItemSingleEventProperty", "getEventPropertyUpdate() TimeSliceNumber=" + n2);
        this.BL();
        assert (false);
        return null;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFBlockingItemSingleEventProperty: SkillType='");
        stringBuilder.append(this.bU(this.SkillType));
        stringBuilder.append("' BlockingSkillType='");
        stringBuilder.append(this.bU(this.dyO));
        stringBuilder.append("' Timeout=");
        stringBuilder.append(this.mM);
        return stringBuilder.toString();
    }
}

