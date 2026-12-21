// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class awz
extends auw {
    private cqd hau = null;

    public awz() {
        super(SFStateObjectConstants$EventPropertyTypes.WEAPON_ITEM);
        this.grj = new auy[6];
        this.grj[0] = new auy(this, 1);
        this.grj[1] = new auy(this, 2);
        this.grj[2] = new auy(this, 4);
        this.grj[3] = new auy(this, 32);
        this.grj[4] = new auy(this, 2048);
        this.grj[5] = new auy(this, 4096);
    }

    public cqd cdf() {
        return this.hau;
    }

    public void aaa(cqd cqd2) {
        this.hau = cqd2;
    }

    @Override
    public atj alf(int n) {
        assert (this.hau.gqg() == null);
        atz atz2 = new atz();
        atz2.dhv = this.caz();
        if (this.alz(1) > n && !this.gri) {
            atz2.goz = 1;
            atz2.gpn = this.hau.gun();
            return atz2;
        }
        if (this.alz(2) > n && !this.gri) {
            atz2.goz |= 2;
            atz2.gpn = this.hau;
        }
        if (this.alz(32) > n) {
            atz2.goz |= 0x28;
            atz2.gpn = this.hau;
        }
        if (this.alz(2048) > n) {
            assert (this.hau.gph);
            atz2.goz |= 0x808;
            atz2.gpn = this.hau;
        }
        if (this.alz(4096) > n) {
            assert (!this.hau.gph);
            atz2.goz |= 0x1008;
            atz2.gpn = this.hau;
        }
        if (this.alz(4) > n && this.gri) {
            if (this.amd(n)) {
                return null;
            }
            atz2.goz = 4;
            atz2.gpn = this.hau;
        }
        if (atz2.gpn == null) {
            return null;
        }
        atz2.gpn = atz2.gpn.gun();
        return atz2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFWeaponItemEventProperty: ItemGUID=");
        stringBuilder.append(this.hau.GUID);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(this.hau.gqv());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

