// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;
import spenefett.util.SFGUID;

public class vl
extends fui {
    private int TZ = 0;
    private SFGUID OB = null;
    private int kS = 0;
    private int ResourceType = 0;

    public vl() {
        super(SFStateObjectConstants$EventPropertyTypes.PARTY_MEMBER);
        this.gUr = new hyr[4];
        this.gUr[0] = new hyr(this, 1);
        this.gUr[1] = new hyr(this, 2);
        this.gUr[2] = new hyr(this, 4);
        this.gUr[3] = new hyr(this, 8);
    }

    public int ow() {
        return this.TZ;
    }

    public void ar(SFGUID sFGUID) {
        this.OB = sFGUID;
    }

    public void ck(int n2) {
        this.TZ = n2;
    }

    public void setAlignment(int n2) {
        this.kS = n2;
    }

    public void S(int n2) {
        this.ResourceType = n2;
    }

    @Override
    public all cl(int n2) {
        dng dng2 = new dng();
        dng2.tj = this.aPj();
        if (this.ur(1) > n2 && !this.gUq) {
            dng2.aGI = 1;
            dng2.TZ = this.TZ;
            dng2.OB = this.OB;
            dng2.kS = this.kS;
            dng2.ResourceType = this.ResourceType;
            return dng2;
        }
        if (this.ur(2) > n2 && !this.gUq) {
            dng2.aGI |= 2;
            dng2.TZ = this.TZ;
            dng2.OB = this.OB;
            dng2.kS = this.kS;
            dng2.ResourceType = this.ResourceType;
        }
        if (this.ur(8) > n2) {
            dng2.aGI |= 8;
            dng2.TZ = this.TZ;
            dng2.kS = this.kS;
        }
        if (this.ur(4) > n2 && this.gUq) {
            if (this.uu(n2)) {
                return null;
            }
            dng2.aGI = 4;
            dng2.TZ = this.TZ;
        }
        if (dng2.TZ == 0) {
            return null;
        }
        return dng2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFPartyMemberEventProperty: MemberID=");
        stringBuilder.append(this.TZ);
        stringBuilder.append(" PlayerObjectGUID=");
        stringBuilder.append(this.OB);
        stringBuilder.append(" Alignment=");
        stringBuilder.append(this.kS);
        return stringBuilder.toString();
    }
}

