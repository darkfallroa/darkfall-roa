// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class avq
extends auw {
    private bab gsr = null;

    public avq() {
        super(SFStateObjectConstants$EventPropertyTypes.MODIFIER_INFO);
        this.grj = new auy[3];
        this.grj[0] = new auy(this, 1);
        this.grj[1] = new auy(this, 4);
        this.grj[2] = new auy(this, 8);
    }

    public bab cbz() {
        return this.gsr;
    }

    public void aac(bab bab2) {
        this.gsr = bab2;
    }

    public boolean equals(Object object) {
        assert (this.gsr != null);
        if (object instanceof avq) {
            avq avq2 = (avq)object;
            return avq2.cbz().equals(this.gsr);
        }
        return false;
    }

    @Override
    public atj alf(int n) {
        atq atq2 = new atq();
        atq2.dhv = this.caz();
        if (this.alz(1) > n && !this.gri) {
            atq2.goz = 1;
            atq2.gpj = this.gsr.cjk();
            return atq2;
        }
        if (this.alz(8) > n) {
            atq2.goz |= 8;
            atq2.gpj = this.gsr.cjk();
        }
        if (this.alz(4) > n && this.gri) {
            if (this.amd(n)) {
                return null;
            }
            atq2.goz = 4;
            atq2.gpj = this.gsr.cjk();
        }
        if (atq2.gpj == null) {
            return null;
        }
        return atq2;
    }

    public String toString() {
        return "SFModifierInfoEventProperty: " + String.valueOf(this.gsr);
    }
}

