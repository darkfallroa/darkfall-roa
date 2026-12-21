// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class auf
extends auw {
    private cov gqb = null;

    public auf() {
        super(SFStateObjectConstants$EventPropertyTypes.APPAREL_ITEM);
        this.grj = new auy[4];
        this.grj[0] = new auy(this, 1);
        this.grj[1] = new auy(this, 2);
        this.grj[2] = new auy(this, 4);
        this.grj[3] = new auy(this, 32);
    }

    public cov bzw() {
        return this.gqb;
    }

    public void aaa(cov cov2) {
        this.gqb = cov2;
    }

    @Override
    public atj alf(int n) {
        assert (this.gqb.gqg() == null);
        asy asy2 = new asy();
        asy2.dhv = this.caz();
        if (this.alz(1) > n && !this.gri) {
            asy2.goz = 1;
            asy2.gns = this.gqb.gqi();
            return asy2;
        }
        if (this.alz(2) > n && !this.gri) {
            asy2.goz |= 2;
            asy2.gns = this.gqb;
        }
        if (this.alz(32) > n) {
            asy2.goz |= 0x28;
            asy2.gns = this.gqb;
        }
        if (this.alz(4) > n && this.gri) {
            if (this.amd(n)) {
                return null;
            }
            asy2.goz = 4;
            asy2.gns = this.gqb;
        }
        if (asy2.gns == null) {
            return null;
        }
        asy2.gns = asy2.gns.gqi();
        return asy2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFApparelItemEventProperty: GUID=");
        stringBuilder.append(this.gqb.GUID);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(this.gqb.gqv());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

