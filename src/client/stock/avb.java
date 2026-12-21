// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class avb
extends auw {
    private cpf grr = null;

    public avb() {
        super(SFStateObjectConstants$EventPropertyTypes.APPAREL_ITEM);
        this.grj = new auy[3];
        this.grj[0] = new auy(this, 1);
        this.grj[1] = new auy(this, 4);
        this.grj[2] = new auy(this, 8);
    }

    public cpf cbe() {
        return this.grr;
    }

    public void aaa(cpf cpf2) {
        this.grr = cpf2;
    }

    @Override
    public atj alf(int n) {
        atk atk2 = new atk();
        atk2.dhv = this.caz();
        if (this.alz(1) > n && !this.gri) {
            atk2.goz = 1;
            atk2.ResourceType = this.grr.ResourceType;
            return atk2;
        }
        if (this.alz(8) > n) {
            atk2.goz |= 8;
            atk2.ResourceType = this.grr.ResourceType;
        }
        if (this.alz(4) > n && this.gri) {
            if (this.amd(n)) {
                return null;
            }
            atk2.goz = 4;
            atk2.ResourceType = this.grr.ResourceType;
        }
        if (atk2.ResourceType == 0) {
            return null;
        }
        return atk2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFFeatureItemEventProperty: LayerType='");
        stringBuilder.append(this.grr.ciz());
        stringBuilder.append("' ResourceType='");
        stringBuilder.append(this.grr.gqv());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

