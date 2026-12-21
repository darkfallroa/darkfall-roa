// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class aus
extends auw {
    public static final String grb = atg.class.getSimpleName();
    private int goe = 0;
    private int ggx = 0;
    private String edl;
    private String edm;
    private int gof;
    private int gog;

    public aus() {
        super(SFStateObjectConstants$EventPropertyTypes.DUEL_MEMBER);
        this.grj = new auy[4];
        this.grj[0] = new auy(this, 1);
        this.grj[1] = new auy(this, 2);
        this.grj[2] = new auy(this, 4);
        this.grj[3] = new auy(this, 8);
    }

    public int cau() {
        return this.goe;
    }

    public void als(int n) {
        this.goe = n;
    }

    public int getResourceType() {
        return this.ggx;
    }

    public void aai(int n) {
        this.ggx = n;
    }

    public String getFirstName() {
        return this.edl;
    }

    public void setFirstName(String string) {
        this.edl = string;
    }

    public String getLastName() {
        return this.edm;
    }

    public void setLastName(String string) {
        this.edm = string;
    }

    public int cav() {
        return this.gof;
    }

    public void alt(int n) {
        this.gof = n;
    }

    public int caw() {
        return this.gog;
    }

    public void alm(int n) {
        this.gog = n;
    }

    @Override
    public atj alf(int n) {
        atg atg2 = new atg();
        atg2.dhv = this.caz();
        atg2.goe = this.goe;
        if (this.alz(1) > n && !this.gri) {
            atg2.goz = 1;
            atg2.ggx = this.ggx;
            atg2.edl = this.edl;
            atg2.edm = this.edm;
            atg2.gof = this.gof;
            atg2.gog = this.gog;
        }
        if (this.alz(2) > n && !this.gri) {
            atg2.goz = 2;
            atg2.goe = this.goe;
            atg2.ggx = this.ggx;
            atg2.edl = this.edl;
            atg2.edm = this.edm;
            atg2.gof = this.gof;
            atg2.gog = this.gog;
        }
        if (this.alz(8) > n) {
            atg2.goz |= 8;
            atg2.gof = this.gof;
            atg2.gog = this.gog;
        }
        if (this.alz(4) > n && this.gri) {
            if (this.amd(n)) {
                return null;
            }
            atg2.goz = 4;
        }
        nhv.acv(grb, "getEventPropertyUpdate() EventType=" + atg2.goz + ", payload: " + String.valueOf(this));
        return atg2;
    }

    public String toString() {
        return "SFDuelMemberEventProperty{memberId=" + this.goe + ", resourceType=" + this.ggx + ", firstName='" + this.edl + "', lastName='" + this.edm + "', teamId=" + this.gof + ", status=" + this.gog + "}";
    }
}

