// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class auu
extends auw {
    public static final String grf = auu.class.getSimpleName();
    public int gof = -1;
    public int goh = -1;
    public String amo = "";
    public int goi = 0;

    public auu() {
        super(SFStateObjectConstants$EventPropertyTypes.DUEL_TEAM);
        this.grj = new auy[4];
        this.grj[0] = new auy(this, 1);
        this.grj[1] = new auy(this, 2);
        this.grj[2] = new auy(this, 4);
        this.grj[3] = new auy(this, 8);
    }

    public int cav() {
        return this.gof;
    }

    public void alt(int n) {
        this.gof = n;
    }

    public int cax() {
        return this.goh;
    }

    public void alw(int n) {
        this.goh = n;
    }

    public String getName() {
        return this.amo;
    }

    public void setName(String string) {
        this.amo = string;
    }

    public int getScore() {
        return this.goi;
    }

    public void alx(int n) {
        this.goi = n;
    }

    @Override
    public atj alf(int n) {
        ath ath2 = new ath();
        ath2.dhv = this.caz();
        ath2.gof = this.gof;
        if (this.alz(1) > n && !this.gri) {
            ath2.goz = 1;
            ath2.goh = this.goh;
            ath2.amo = this.amo;
            ath2.goi = this.goi;
        }
        if (this.alz(2) > n && !this.gri) {
            ath2.goz = 2;
            ath2.goh = this.goh;
            ath2.amo = this.amo;
            ath2.goi = this.goi;
        }
        if (this.alz(8) > n) {
            ath2.goz |= 8;
            ath2.goh = this.goh;
            ath2.amo = this.amo;
            ath2.goi = this.goi;
        }
        if (this.alz(4) > n && this.gri) {
            if (this.amd(n)) {
                return null;
            }
            ath2.goz = 4;
        }
        nhv.acv(grf, "getEventPropertyUpdate() EventType=" + ath2.goz + ", payload: " + String.valueOf(this));
        return ath2;
    }

    public String toString() {
        return super.toString();
    }
}

