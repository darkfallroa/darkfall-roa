// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class ljq
extends fui {
    private kfq llQ = null;

    public ljq() {
        super(SFStateObjectConstants$EventPropertyTypes.WEAPON_ITEM);
        this.gUr = new hyr[6];
        this.gUr[0] = new hyr(this, 1);
        this.gUr[1] = new hyr(this, 2);
        this.gUr[2] = new hyr(this, 4);
        this.gUr[3] = new hyr(this, 32);
        this.gUr[4] = new hyr(this, 2048);
        this.gUr[5] = new hyr(this, 4096);
    }

    public kfq cmJ() {
        return this.llQ;
    }

    public void a(kfq kfq2) {
        this.llQ = kfq2;
    }

    @Override
    public all cl(int n2) {
        assert (this.llQ.aAV() == null);
        vp vp2 = new vp();
        vp2.tj = this.aPj();
        if (this.ur(1) > n2 && !this.gUq) {
            vp2.aGI = 1;
            vp2.Ub = this.llQ.bZs();
            return vp2;
        }
        if (this.ur(2) > n2 && !this.gUq) {
            vp2.aGI |= 2;
            vp2.Ub = this.llQ;
        }
        if (this.ur(32) > n2) {
            vp2.aGI |= 0x28;
            vp2.Ub = this.llQ;
        }
        if (this.ur(2048) > n2) {
            assert (this.llQ.cRu);
            vp2.aGI |= 0x808;
            vp2.Ub = this.llQ;
        }
        if (this.ur(4096) > n2) {
            assert (!this.llQ.cRu);
            vp2.aGI |= 0x1008;
            vp2.Ub = this.llQ;
        }
        if (this.ur(4) > n2 && this.gUq) {
            if (this.uu(n2)) {
                return null;
            }
            vp2.aGI = 4;
            vp2.Ub = this.llQ;
        }
        if (vp2.Ub == null) {
            return null;
        }
        vp2.Ub = vp2.Ub.bZs();
        return vp2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFWeaponItemEventProperty: ItemGUID=");
        stringBuilder.append(this.llQ.GUID);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(this.llQ.getResourceName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

