// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class iud
extends fui {
    private eec jhE = null;

    public iud() {
        super(SFStateObjectConstants$EventPropertyTypes.APPAREL_ITEM);
        this.gUr = new hyr[4];
        this.gUr[0] = new hyr(this, 1);
        this.gUr[1] = new hyr(this, 2);
        this.gUr[2] = new hyr(this, 4);
        this.gUr[3] = new hyr(this, 32);
    }

    public eec bKj() {
        return this.jhE;
    }

    public void b(eec eec2) {
        this.jhE = eec2;
    }

    @Override
    public all cl(int n2) {
        assert (this.jhE.aAV() == null);
        dnq dnq2 = new dnq();
        dnq2.tj = this.aPj();
        if (this.ur(1) > n2 && !this.gUq) {
            dnq2.aGI = 1;
            dnq2.exb = this.jhE.aAX();
            return dnq2;
        }
        if (this.ur(2) > n2 && !this.gUq) {
            dnq2.aGI |= 2;
            dnq2.exb = this.jhE;
        }
        if (this.ur(32) > n2) {
            dnq2.aGI |= 0x28;
            dnq2.exb = this.jhE;
        }
        if (this.ur(4) > n2 && this.gUq) {
            if (this.uu(n2)) {
                return null;
            }
            dnq2.aGI = 4;
            dnq2.exb = this.jhE;
        }
        if (dnq2.exb == null) {
            return null;
        }
        dnq2.exb = dnq2.exb.aAX();
        return dnq2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFApparelItemEventProperty: GUID=");
        stringBuilder.append(this.jhE.GUID);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(this.jhE.getResourceName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

