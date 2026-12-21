// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;
import spenefett.util.SFGUID;

public class avv
extends auw {
    private int gpk = 0;
    private SFGUID eiy = null;
    private int dak = 0;
    private int ResourceType = 0;

    public avv() {
        super(SFStateObjectConstants$EventPropertyTypes.PARTY_MEMBER);
        this.grj = new auy[4];
        this.grj[0] = new auy(this, 1);
        this.grj[1] = new auy(this, 2);
        this.grj[2] = new auy(this, 4);
        this.grj[3] = new auy(this, 8);
    }

    public int cca() {
        return this.gpk;
    }

    public void aip(SFGUID sFGUID) {
        this.eiy = sFGUID;
    }

    public void amq(int n) {
        this.gpk = n;
    }

    public void afb(int n) {
        this.dak = n;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    @Override
    public atj alf(int n) {
        atr atr2 = new atr();
        atr2.dhv = this.caz();
        if (this.alz(1) > n && !this.gri) {
            atr2.goz = 1;
            atr2.gpk = this.gpk;
            atr2.eiy = this.eiy;
            atr2.dak = this.dak;
            atr2.ResourceType = this.ResourceType;
            return atr2;
        }
        if (this.alz(2) > n && !this.gri) {
            atr2.goz |= 2;
            atr2.gpk = this.gpk;
            atr2.eiy = this.eiy;
            atr2.dak = this.dak;
            atr2.ResourceType = this.ResourceType;
        }
        if (this.alz(8) > n) {
            atr2.goz |= 8;
            atr2.gpk = this.gpk;
            atr2.dak = this.dak;
        }
        if (this.alz(4) > n && this.gri) {
            if (this.amd(n)) {
                return null;
            }
            atr2.goz = 4;
            atr2.gpk = this.gpk;
        }
        if (atr2.gpk == 0) {
            return null;
        }
        return atr2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFPartyMemberEventProperty: MemberID=");
        stringBuilder.append(this.gpk);
        stringBuilder.append(" PlayerObjectGUID=");
        stringBuilder.append(this.eiy);
        stringBuilder.append(" Alignment=");
        stringBuilder.append(this.dak);
        return stringBuilder.toString();
    }
}

